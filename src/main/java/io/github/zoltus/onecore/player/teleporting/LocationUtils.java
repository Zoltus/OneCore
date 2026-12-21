package io.github.zoltus.onecore.player.teleporting;

import io.github.zoltus.onecore.data.configuration.yamls.Config;
import io.papermc.lib.PaperLib;
import org.bukkit.GameMode;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;

import static io.github.zoltus.onecore.data.configuration.yamls.Lang.TP_NO_SAFE_LOCATIONS;

public class LocationUtils {

    private static final int SEARCH_RADIUS = 4;

    private static boolean isDamageBlock(Block b) {
        return switch (b.getType()) {
            case LAVA, LAVA_CAULDRON, END_PORTAL,
                 NETHER_PORTAL, FIRE, CAMPFIRE,
                 SOUL_FIRE, SOUL_CAMPFIRE, MAGMA_BLOCK, VOID_AIR,
                 CACTUS, SWEET_BERRY_BUSH, POWDER_SNOW, WITHER_ROSE -> true;
            default -> false;
        };
    }

    /**
     * Teleports the player to the closest safe location, taking their vehicle and leashed mobs along
     * if they have the permissions. Chunks are loaded async before the safe location is searched.
     */
    public static void teleportWMountSafeAsync(Player p, Location loc) {
        World world = loc.getWorld();
        if (world == null) {
            TP_NO_SAFE_LOCATIONS.send(p);
            return;
        }
        loadSearchArea(world, loc).thenRun(() -> {
            if (!p.isOnline()) {
                return;
            }
            Location safeLoc = getSafeLocation(p, loc);
            if (safeLoc == null) {
                TP_NO_SAFE_LOCATIONS.send(p);
                return;
            }
            //Removes falldamage. Incase paper doesnt.
            p.setFallDistance(0);

            final List<LivingEntity> leashedEntities = p.hasPermission(Config.TELEPORT_WITH_LEASH.asPermission())
                    ? getLeashedEntities(p)
                    : List.of();

            // Paper keeps passengers when teleporting an entity (also across worlds),
            // so the vehicle is teleported with the player still riding it.
            Entity vehicle = p.getVehicle();
            boolean withVehicle = vehicle != null
                    && vehicle.getVehicle() == null
                    && vehicle.getPassengers().size() == 1 // Don't take other players along
                    && p.hasPermission(Config.TELEPORT_WITH_VEHICLE.asPermission());
            Entity toTeleport = withVehicle ? vehicle : p;

            PaperLib.teleportAsync(toTeleport, safeLoc).thenCompose(success -> {
                // Spigot (and old Paper) can't teleport entities with passengers
                if (!success && withVehicle) {
                    return PaperLib.teleportAsync(p, safeLoc);
                }
                return CompletableFuture.completedFuture(success);
            }).thenAccept(success -> {
                if (!success) {
                    return;
                }
                toTeleport.setFallDistance(0);
                p.setFallDistance(0);
                for (LivingEntity leashed : leashedEntities) {
                    if (leashed.isValid() && leashed.teleport(safeLoc)) {
                        leashed.setLeashHolder(p);
                    }
                }
            });
        });
    }

    /**
     * Loads every chunk the safe location search can touch, so it won't load them sync.
     */
    private static CompletableFuture<Void> loadSearchArea(World world, Location loc) {
        int minChunkX = (loc.getBlockX() - SEARCH_RADIUS) >> 4;
        int maxChunkX = (loc.getBlockX() + SEARCH_RADIUS) >> 4;
        int minChunkZ = (loc.getBlockZ() - SEARCH_RADIUS) >> 4;
        int maxChunkZ = (loc.getBlockZ() + SEARCH_RADIUS) >> 4;
        List<CompletableFuture<?>> chunks = new ArrayList<>();
        for (int x = minChunkX; x <= maxChunkX; x++) {
            for (int z = minChunkZ; z <= maxChunkZ; z++) {
                chunks.add(PaperLib.getChunkAtAsync(world, x, z));
            }
        }
        return CompletableFuture.allOf(chunks.toArray(CompletableFuture[]::new));
    }

    private static List<LivingEntity> getLeashedEntities(Player p) {
        return p.getNearbyEntities(10, 10, 10).stream()
                .filter(entity -> entity instanceof LivingEntity leashed
                        && leashed.isLeashed()
                        && leashed.getLeashHolder().equals(p)
                )
                .map(entity -> (LivingEntity) entity)
                .toList();
    }


    //If player is on creative it will teleport to any loc
    public static Location getSafeLocation(Player p, Location loc) {
        return p.getGameMode() != GameMode.CREATIVE
                && p.getGameMode() != GameMode.SPECTATOR
                && !p.isInvulnerable() ? getSafeLoc(p, loc) : loc;
    }

    private static boolean isSafeLoc(Location feet, boolean needsGround) {
        World w = feet.getWorld();
        if (w == null || !w.getWorldBorder().isInside(feet)) {
            return false;
        }
        Block feetBlock = feet.getBlock();
        Block headBlock = feetBlock.getRelative(0, 1, 0);
        Block belowBlock = feetBlock.getRelative(0, -1, 0);
        boolean feetCheck = feetBlock.isPassable() && !isDamageBlock(feetBlock);
        boolean headCheck = headBlock.isPassable() && !isDamageBlock(headBlock);
        // Flyers dont need ground, but nobody should land on a damaging block. Water is fine to land in.
        boolean ground = !belowBlock.isPassable() || belowBlock.getType() == Material.WATER;
        boolean belowCheck = (!needsGround || ground) && !isDamageBlock(belowBlock);
        return feetCheck && headCheck && belowCheck;
    }

    //TODO if player is flying it teleports 1 too high
    private static Location getSafeLoc(Player p, Location start) {
        return findSafeLoc(start, SEARCH_RADIUS, !p.isFlying());
    }

    /**
     * @return start if it's safe, otherwise the closest safe location within the radius, or null
     */
    public static Location findSafeLoc(Location start, int radius, boolean needsGround) {
        if (isSafeLoc(start, needsGround)) {
            return start;
        }
        int startX = start.getBlockX();
        int startY = start.getBlockY();
        int startZ = start.getBlockZ();
        double closestDistance = Double.MAX_VALUE;
        Location closest = null;
        for (int x = startX - radius; x <= startX + radius; x++) {
            for (int y = startY - radius; y <= startY + radius; y++) {
                for (int z = startZ - radius; z <= startZ + radius; z++) {
                    // Center of the block
                    Location loc = new Location(start.getWorld(), x + 0.5, y, z + 0.5, start.getYaw(), start.getPitch());
                    double distance = start.distanceSquared(loc);
                    //Sets the location if its safe and changes it if new location is closer
                    if (distance < closestDistance && isSafeLoc(loc, needsGround)) {
                        closestDistance = distance;
                        closest = loc;
                    }
                }
            }
        }
        return closest;
    }
}

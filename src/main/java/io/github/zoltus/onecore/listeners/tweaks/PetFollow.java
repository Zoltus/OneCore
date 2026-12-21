package io.github.zoltus.onecore.listeners.tweaks;

import io.github.zoltus.onecore.data.configuration.yamls.Config;
import io.github.zoltus.onecore.player.teleporting.LocationUtils;
import io.papermc.lib.PaperLib;
import org.bukkit.Bukkit;
import org.bukkit.GameMode;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Parrot;
import org.bukkit.entity.Player;
import org.bukkit.entity.Sittable;
import org.bukkit.entity.Tameable;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityTeleportEvent;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.bukkit.plugin.Plugin;

import java.util.List;

/**
 * Keeps following pets with their owner. Vanilla pets only catch up while their chunk is ticking,
 * so fast travel or teleporting leaves them behind.
 */
public class PetFollow implements Listener {

    private final Plugin plugin;

    public PetFollow(Plugin plugin) {
        this.plugin = plugin;
        // Moves pets that fell behind while their chunk is still loaded. Checks the config itself for /onecore reload.
        Bukkit.getScheduler().runTaskTimer(plugin, () -> {
            if (!Config.PETS_FOLLOW_FIX.getBoolean()) return;
            double max = followDistance();
            for (World world : Bukkit.getWorlds()) {
                if (world.getPlayers().isEmpty()) continue;
                for (Tameable pet : world.getEntitiesByClass(Tameable.class)) {
                    Player owner = isFollowing(pet) ? Bukkit.getPlayer(PetProtection.owner(pet)) : null;
                    if (owner != null && owner.getWorld().equals(world)
                            && owner.getLocation().distanceSquared(pet.getLocation()) > max * max) {
                        teleportToOwner(pet, owner);
                    }
                }
            }
        }, 10, 10);
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onTeleport(PlayerTeleportEvent e) {
        bringPets(e.getPlayer(), e.getFrom(), e.getTo());
    }

    // Vehicles teleported with the player riding them don't fire PlayerTeleportEvent
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onVehicleTeleport(EntityTeleportEvent e) {
        for (Entity passenger : e.getEntity().getPassengers()) {
            if (passenger instanceof Player player) {
                bringPets(player, e.getFrom(), e.getTo());
            }
        }
    }

    private void bringPets(Player owner, Location from, Location to) {
        double max = followDistance();
        // Short teleports are handled by vanilla
        if (!Config.PETS_TELEPORT_WITH_OWNER.getBoolean() || to == null || from.getWorld() == null
                || (from.getWorld().equals(to.getWorld()) && from.distanceSquared(to) <= max * max)) {
            return;
        }
        List<Entity> pets = from.getWorld().getNearbyEntities(from, max, max, max).stream()
                .filter(pet -> isFollowing(pet) && owner.getUniqueId().equals(PetProtection.owner(pet)))
                .toList();
        if (!pets.isEmpty()) {
            // Wait a moment so the owner has arrived (portals take a few ticks)
            Bukkit.getScheduler().runTaskLater(plugin, () -> pets.forEach(pet -> teleportToOwner(pet, owner)), 5);
        }
    }

    private void teleportToOwner(Entity pet, Player owner) {
        if (!owner.isOnline() || owner.isDead() || owner.getGameMode() == GameMode.SPECTATOR
                || !pet.isValid() || !isFollowing(pet)) {
            return;
        }
        // Like vanilla, wait for a spot where the pet can stand (parrots can fly)
        Location spot = LocationUtils.findSafeLoc(owner.getLocation(), 2, !(pet instanceof Parrot));
        if (spot != null) {
            PaperLib.teleportAsync(pet, spot).thenAccept(success -> pet.setFallDistance(0));
        }
    }

    // Vanilla pets teleport to their owner at 12 blocks, so never go below that
    private double followDistance() {
        return Math.max(12, Config.PETS_FOLLOW_DISTANCE.getDouble());
    }

    /**
     * Pets that follow their owner: tamed, can sit but isn't (not horses, llamas...), and free to move.
     */
    private static boolean isFollowing(Entity entity) {
        return entity instanceof Sittable sittable && !sittable.isSitting()
                && PetProtection.owner(entity) != null
                && !((Tameable) entity).isLeashed()
                && !entity.isInsideVehicle()
                && entity.getPassengers().isEmpty();
    }
}

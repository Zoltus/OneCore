package io.github.zoltus.onecore.player.nbt;

import com.google.gson.Gson;
import com.google.gson.stream.JsonReader;
import de.tr7zw.changeme.nbtapi.*;
import de.tr7zw.changeme.nbtapi.iface.ReadWriteNBT;
import lombok.Getter;
import lombok.SneakyThrows;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.OfflinePlayer;
import org.bukkit.World;
import org.bukkit.inventory.ItemStack;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.*;

public class NBTPlayer {
    private final NBTFile nbt;
    @Getter
    private final NBTStats stats;
    private final World world;

    private final NBTCompound abilities;

    public NBTPlayer(UUID uuid) {
        this.nbt = getNBTFile(uuid);
        this.world = Bukkit.getWorlds().getFirst();
        if (nbt == null) {
            throw new NbtApiException("§cPlayers NBTFile not found!", null);
        } else {
            this.abilities = nbt.getCompound("abilities");
            //Loads stats from json file
            File statsFile = new File(getPlayerFolder("players/stats", "stats"), uuid + ".json");
            // Player can have a data file without a stats file
            if (!statsFile.exists()) {
                this.stats = null;
                return;
            }
            try (JsonReader reader = new JsonReader(new FileReader(statsFile))) {
                this.stats = new Gson().fromJson(reader, NBTStats.class);
            } catch (IOException e) {
                throw new NbtApiException("Error loading stats file!", e);
            }
        }
    }

    private NBTFile getNBTFile(UUID uuid) {
        File playerFile = new File(getPlayerFolder("players/data", "playerdata"), uuid + ".dat");
        if (!playerFile.exists()) {
            return null;
        }
        try {
            return new NBTFile(playerFile);
        } catch (IOException e) {
            throw new NbtApiException("Error loading player data!", e);
        }
    }

    // Minecraft 26.1 moved player files to the players folder
    private static File getPlayerFolder(String name, String oldName) {
        File levelFolder = Bukkit.getServer().getLevelDirectory().toFile();
        File folder = new File(levelFolder, name);
        return folder.isDirectory() ? folder : new File(levelFolder, oldName);
    }

    public NBTPlayer(OfflinePlayer player) {
        this(player.getUniqueId());
    }

    @SneakyThrows
    public void save() {
        try {
            nbt.save();
        } catch (IOException e) {
            throw new NbtApiException("Error when saving level data!", e);
        }
    }

    @SuppressWarnings("SameParameterValue")
    private Double getAttributeBase(String id) {
        for (ReadWriteNBT attribute : nbt.getCompoundList("attributes")) {
            if (attribute.getString("id").equals("minecraft:" + id)) {
                return attribute.getDouble("base");
            }
        }
        return null;
    }

    public double getMaxHealth() {
        Double base = getAttributeBase("max_health");
        return base == null ? 20 : base;
    }

    public void setWalkSpeed(float f) {
        abilities.setFloat("walkSpeed", f);
    }

    public void setFlySpeed(float f) {
        abilities.setFloat("flySpeed", f);
    }

    public boolean getFlying() {
        return abilities.getBoolean("flying");
    }

    public void setFlying(boolean bool) {
        abilities.setBoolean("flying", bool);
    }

    public boolean getMayfly() {
        return abilities.getBoolean("mayfly");
    }

    public void setMayfly(boolean bool) {
        abilities.setBoolean("mayfly", bool);
    }

    public int getplayerGameType() {
        return nbt.getInteger("playerGameType");
    }

    public boolean getInvulnerable() {
        return nbt.getBoolean("Invulnerable");
    }

    public void setInvulnerable(boolean bool) {
        nbt.setBoolean("Invulnerable", bool);
    }

    public Map<Integer, ItemStack> getInventory() {
        return getItems("Inventory");
    }

    /**
     * Updates the slots which have changed, other entries in the list are left untouched
     *
     * @param items     new items by slot, slots without item are emptied
     * @param inventory name of the nbt list
     * @param size      slot count, slots outside of this are ignored
     */
    public void setItems(Map<Integer, ItemStack> items, String inventory, int size) {
        Map<Integer, ItemStack> oldItems = getItems(inventory);
        Set<Integer> changedSlots = new HashSet<>();
        List<NBTContainer> newItems = new ArrayList<>();
        // Converts everything before editing the list, so nothing is removed if converting fails
        for (int slot = 0; slot < size; slot++) {
            ItemStack stack = items.get(slot);
            ItemStack oldStack = oldItems.get(slot);
            // Unreadable items are loaded as air, those shouldnt be removed
            boolean stillEmpty = stack == null && oldStack != null && oldStack.getType() == Material.AIR;
            if (stillEmpty || Objects.equals(stack, oldStack)) {
                continue;
            }
            changedSlots.add(slot);
            if (stack != null) {
                NBTContainer container = NBTItem.convertItemtoNBT(stack);
                container.setByte("Slot", (byte) slot);
                newItems.add(container);
            }
        }
        NBTCompoundList list = nbt.getCompoundList(inventory);
        for (int i = list.size() - 1; i >= 0; i--) {
            if (changedSlots.contains(list.get(i).getInteger("Slot"))) {
                list.remove(i);
            }
        }
        newItems.forEach(list::addCompound);
    }

    public void setInventoryItems(Map<Integer, ItemStack> items) {
        setItems(items, "Inventory", 36);
    }

    public Map<Integer, ItemStack> getEnderItems() {
        return getItems("EnderItems");
    }

    public void setEnderItems(Map<Integer, ItemStack> items) {
        setItems(items, "EnderItems", 27);
    }


    public Location getLocation() {
        NBTDoubleList doubleList = (NBTDoubleList) nbt.getDoubleList("Pos");
        float yaw = getYaw();
        float pitch = getPitch();
        World world = getWorld();
        double x = doubleList.get(0);
        double y = doubleList.get(1);
        double z = doubleList.get(2);
        return new Location(world, x, y, z, yaw, pitch);
    }

    /**
     * World from the Dimension tag, default world if its missing or not loaded
     */
    private World getWorld() {
        String dimension = nbt.getString("Dimension");
        NamespacedKey key = dimension == null || dimension.isEmpty() ? null : NamespacedKey.fromString(dimension);
        World dimensionWorld = key == null ? null : Bukkit.getWorld(key);
        return dimensionWorld == null ? world : dimensionWorld;
    }

    public float getYaw() {
        return nbt.getFloatList("Rotation").getFirst();
    }

    public float getPitch() {
        return nbt.getFloatList("Rotation").get(1);
    }

    private Map<Integer, ItemStack> getItems(String inventory) {
        Map<Integer, ItemStack> items = new HashMap<>();
        nbt.getCompoundList(inventory).forEach(slotNBT -> {
            int slot = slotNBT.getInteger("Slot");
            ItemStack stack = NBTItem.convertNBTtoItem((NBTCompound) slotNBT);
            items.put(slot, stack);
        });
        return items;
    }

    public void setLocation(Location loc) {
        // Moves the player to the locations world, the location itself isnt changed
        World target = loc.getWorld() == null ? world : loc.getWorld();
        nbt.setString("Dimension", target.getKey().toString());
        // CraftBukkit loads the world from these if present, so they have to match the dimension
        if (nbt.hasTag("WorldUUIDMost") && nbt.hasTag("WorldUUIDLeast")) {
            nbt.setLong("WorldUUIDMost", target.getUID().getMostSignificantBits());
            nbt.setLong("WorldUUIDLeast", target.getUID().getLeastSignificantBits());
        }
        NBTDoubleList pos = (NBTDoubleList) nbt.getDoubleList("Pos");
        NBTFloatList rotation = (NBTFloatList) nbt.getFloatList("Rotation");
        NBTDoubleList motion = (NBTDoubleList) nbt.getDoubleList("Motion");
        pos.clear();
        pos.addAll(List.of(loc.getX(), loc.getY(), loc.getZ()));
        rotation.clear();
        rotation.addAll(List.of(loc.getYaw(), loc.getPitch()));
        motion.clear();
        motion.addAll(List.of(0d, 0d, 0d));
    }

    public void setplayerGameType(int i) {
        nbt.setInteger("playerGameType", i);
    }

    public void setPreviousPlayerGameType(int i) {
        nbt.setInteger("previousPlayerGameType", i);
    }

    public void setSaturationLevel(float f) {
        nbt.setFloat("foodSaturationLevel", f);
    }

    public float getSaturationLevel() {
        return nbt.getFloat("foodSaturationLevel");
    }

    public void setFoodLevel(int i) {
        nbt.setInteger("foodLevel", i);
    }

    public float getFoodLevel() {
        return nbt.getFloat("foodLevel");
    }

    public void setHealth(float f) {
        nbt.setFloat("Health", f);
    }

    public void setExhaustionLevel(float f) {
        nbt.setFloat("foodExhaustionLevel", f);
    }

    public float getExhaustionLevel() {
        return nbt.getFloat("foodExhaustionLevel");
    }

    //Copilot create NBTPlayerException
    public static class NbtApiException extends RuntimeException {
        public NbtApiException(String message, Throwable cause) {
            super(message, cause);
        }
    }
}

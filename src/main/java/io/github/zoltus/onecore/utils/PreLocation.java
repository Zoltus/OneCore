package io.github.zoltus.onecore.utils;

import org.bukkit.Bukkit;
import org.bukkit.Location;

/**
 * PreLocation, Location without world, only world name
 * so it can be created before worlds are loaded
 */
public record PreLocation(String worldName, double x, double y, double z, float yaw, float pitch) {
    public PreLocation(Location loc) {
        this(loc.getWorld() == null ? null :
                        loc.getWorld().getName(),
                loc.getX(),
                loc.getY(),
                loc.getZ(),
                loc.getYaw(),
                loc.getPitch());
    }

    public Location toLocation() {
        return new Location(Bukkit.getWorld(worldName), x, y, z, yaw, pitch);
    }
}

package io.github.zoltus.onecore.data.configuration;

import com.google.common.io.Files;
import io.github.zoltus.onecore.OneCore;
import org.apache.commons.lang3.math.NumberUtils;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.InvalidConfigurationException;
import org.bukkit.configuration.file.YamlConfiguration;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URL;
import java.net.URLConnection;
import java.nio.charset.StandardCharsets;
import java.util.logging.Level;

public class OneYml extends YamlConfiguration {

    private final File file;
    // Name of the jars yml file where the default values are
    private final String defaultsName;
    private YamlConfiguration defaultVals;
    // False if the file on disk could not be read, saving would then overwrite the users config
    private boolean loaded;

    /**
     * @param name of the file
     * @param path of the file
     */
    public OneYml(String name, File path) {
        this(name, path, name);
    }

    /**
     * @param name         of the file
     * @param path         of the file
     * @param defaultsName name of the jars yml file where the default values are
     */
    public OneYml(String name, File path, String defaultsName) {
        this.file = new File(path, name);
        this.defaultsName = defaultsName;
        options().parseComments(true);
        options().copyDefaults(true);
        reload();
        save();
    }

    /**
     * Gets default value from jars yml file.
     *
     * @param path for value
     * @return value
     */
    public <T> T getOrDefault(String path) {
        T value = (T) get(path);
        T defaultVal = (T) defaultVals.get(path);
        if (value == null && defaultVal == null) {
            OneCore.getPlugin().getLogger().warning("§cMissing config: " + path);
        } else if (value == null) {
            OneCore.getPlugin().getLogger().warning("§cMissing config: " + path + " Using default: " + defaultVal);
        }
        return value == null ? defaultVal : value;
    }

    /**
     * Gets from user set value.
     *
     * @param path for value
     * @return value
     */
    public <T> T getOrDefault(String path, T def) {
        T value = (T) get(path);
        return value == null ? def : value;
    }

    public float getFloat(String path) {
        Object rawValue = getOrDefault(path);
        return switch (rawValue) {
            case Float f -> f;
            case Double d -> d.floatValue();
            case Integer i -> i.floatValue();
            case Long l -> l.floatValue();
            case String s -> NumberUtils.toFloat(s);
            default -> throw new IllegalArgumentException("Cannot convert " + rawValue.getClass() + " to float");
        };
    }

    /**
     * Reads locations as normal sections. As serialized objects they load as null if their world
     * isn't loaded yet, and the next save would delete them from the file.
     */
    @Override
    public void loadFromString(String contents) throws InvalidConfigurationException {
        super.loadFromString(contents.replaceAll("(?m)^\\h*['\"]?==['\"]?: *['\"]?org\\.bukkit\\.Location['\"]?\\h*\\R", ""));
    }

    /**
     * @return location, or null if it isn't set or its world isn't loaded
     */
    @Override
    public Location getLocation(String path) {
        ConfigurationSection section = getConfigurationSection(path);
        if (section == null) {
            return null;
        }
        try {
            Location location = Location.deserialize(section.getValues(false));
            return location.getWorld() == null ? null : location;
        } catch (IllegalArgumentException e) {
            return null; // World isn't loaded
        }
    }

    public void setLocation(String path, Location location) {
        set(path, location.serialize());
    }

    public String getFileName() {
        return file.getName();
    }

    //* Saves config to file, skipped if the file failed to load so a typo cant wipe it
    public void save() {
        if (!loaded) {
            Bukkit.getLogger().severe("Not saving " + file + " because it failed to load. Fix the file and reload.");
            return;
        }
        try {
            save(file);
        } catch (IOException e) {
            Bukkit.getLogger().log(Level.SEVERE, "Cannot save " + file, e);
        }
    }

    //* Reloads config from file
    public void reload() {
        loaded = false;
        //Sets defaults from source first, so they are used even if the file fails to load
        loadDefaults();
        try {
            Files.createParentDirs(file);
            //noinspection ResultOfMethodCallIgnored
            file.createNewFile();
            load(file);
            loaded = true;
            //Copies header, has to be after load because load replaces it
            if (defaultVals != null) {
                options().setHeader(defaultVals.options().getHeader());
            }
        } catch (IOException | InvalidConfigurationException ex) {
            Bukkit.getLogger().log(Level.SEVERE, "Cannot load " + file + ", using default values for missing settings", ex);
        }
    }

    private void loadDefaults() {
        try (InputStream defaultStream = getResource(defaultsName)) {
            if (defaultStream != null) {
                //todo switch to use Files.bufferedreader
                defaultVals = YamlConfiguration.loadConfiguration(new InputStreamReader(defaultStream, StandardCharsets.UTF_8));
                //Copies default values which havent been added yet & comments
                setDefaults(defaultVals);
            }
        } catch (IOException ex) {
            Bukkit.getLogger().log(Level.SEVERE, "Cannot load defaults for " + file, ex);
        }
    }

    //* Gets resource from classpath
    //why not plugin.saveresource
    private InputStream getResource(String filename) {
        try {
            URL url = getClass().getClassLoader().getResource(filename);
            if (url != null) {
                URLConnection connection = url.openConnection();
                connection.setUseCaches(false);
                return connection.getInputStream();
            }
        } catch (IOException ex) {
            Bukkit.getLogger().log(Level.SEVERE, "Could not get resource " + filename, ex);
        }
        return null;
    }
}


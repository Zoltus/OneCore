package io.github.zoltus.onecore.data.configuration;


import io.github.zoltus.onecore.OneCore;
import lombok.Getter;

import java.io.File;
import java.util.List;
import java.util.Locale;
import java.util.logging.Logger;

public enum Yamls {
    COMMANDS("commands.yml"),
    CONFIG("config.yml"),
    CONSOLE_FILTER("console_filter.yml"),
    // Has to be after CONFIG, the language is read from it
    LANG(loadLang(langFileName())),
    WARPS("warps.yml");

    private static final String DEFAULT_LANGUAGE = "en";

    // Only changes for LANG, when the language is changed and reloaded
    @Getter
    private volatile OneYml yml;

    Yamls(String fileName) {
        this(new OneYml(fileName, OneCore.getPlugin().getDataFolder()));
    }

    Yamls(OneYml yml) {
        this.yml = yml;
    }

    /**
     * Reloads all files. CONFIG is before LANG, so a changed language is applied too.
     */
    public static void reloadAll() {
        for (Yamls yaml : values()) {
            String langFile = yaml == LANG ? langFileName() : null;
            if (langFile != null && !langFile.equals(yaml.yml.getFileName())) {
                yaml.yml = loadLang(langFile);
            } else {
                yaml.yml.reload();
            }
        }
    }

    private static OneYml loadLang(String fileName) {
        OneCore plugin = OneCore.getPlugin();
        File folder = plugin.getDataFolder();
        // Creates all included files, so they can be used as a base for other languages
        for (String language : List.of("en", "fi")) {
            String bundled = toFileName(language);
            if (!new File(folder, bundled).exists()) {
                plugin.saveResource(bundled, false);
            }
        }
        // Languages added by the user use english for missing messages
        String defaults = isBundled(fileName) ? fileName : toFileName(DEFAULT_LANGUAGE);
        return new OneYml(fileName, folder, defaults);
    }

    /**
     * @return lang file of the language in config.yml, english if there is no file for it
     */
    private static String langFileName() {
        // Without a default parameter, it would be used over the default in the jars config.yml
        String language = CONFIG.yml.getString("Data.language").trim().toLowerCase(Locale.ROOT);
        String fileName = toFileName(language);
        // Only simple names, so the file is always in the plugins folder
        if (language.matches("[a-z0-9_-]+")
                && (isBundled(fileName) || new File(OneCore.getPlugin().getDataFolder(), fileName).exists())) {
            return fileName;
        }
        Logger logger = OneCore.getPlugin().getLogger();
        logger.warning("Language '" + language + "' not found (" + fileName + "), using " + toFileName(DEFAULT_LANGUAGE));
        return toFileName(DEFAULT_LANGUAGE);
    }

    private static String toFileName(String language) {
        return "lang_" + language + ".yml";
    }

    private static boolean isBundled(String fileName) {
        return Yamls.class.getClassLoader().getResource(fileName) != null;
    }
}
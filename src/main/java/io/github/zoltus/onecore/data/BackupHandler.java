package io.github.zoltus.onecore.data;


import io.github.zoltus.onecore.OneCore;
import io.github.zoltus.onecore.data.configuration.yamls.Config;
import io.github.zoltus.onecore.data.database.DatabaseException;
import org.apache.commons.compress.archivers.tar.TarArchiveEntry;
import org.apache.commons.compress.archivers.tar.TarArchiveOutputStream;
import org.apache.commons.compress.compressors.gzip.GzipCompressorOutputStream;
import org.apache.commons.io.FileUtils;
import org.apache.commons.io.filefilter.DirectoryFileFilter;
import org.apache.commons.io.filefilter.RegexFileFilter;
import org.bukkit.Bukkit;
import org.bukkit.scheduler.BukkitTask;

import java.io.*;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class BackupHandler {

    private final OneCore plugin;
    private final File dataFolder;
    private final File outputDirectory;
    private final File levelFolder;
    private int upTimeHours = 0;
    private final List<Integer> hours = List.of(4, 12, 24);
    // Backup name -> file or folder, replaced as a whole on reload since the backup task reads it async
    private volatile Map<String, File> backupFiles = Map.of();
    private BukkitTask backupTask;

    public BackupHandler(OneCore plugin) {
        this.plugin = plugin;
        //output directory
        this.dataFolder = plugin.getDataFolder();
        this.outputDirectory = new File(dataFolder, "backups");
        this.levelFolder = Bukkit.getServer().getLevelDirectory().toFile();
        //noinspection ResultOfMethodCallIgnored
        outputDirectory.mkdirs();
        reload();
    }

    /**
     * Reads which backups are enabled from config.yml.
     * The task keeps running after it has been started, so the 4h, 12h and 24h backups stay on schedule.
     */
    public void reload() {
        Map<String, File> files = new LinkedHashMap<>();
        if (Config.BACKUPS_STATS_ENABLED.getBoolean()) {
            files.put("stats", getPlayerFolder(levelFolder, "players/stats", "stats"));
        }
        if (Config.BACKUPS_DATABASE_ENABLED.getBoolean()) {
            files.put("database", new File(dataFolder, "database.db"));
        }
        if (Config.BACKUPS_PLAYERDATA_ENABLED.getBoolean()) {
            files.put("playerdata", getPlayerFolder(levelFolder, "players/data", "playerdata"));
        }
        this.backupFiles = files;
        //Starts backup task if there is any backup files.
        if (backupTask == null && !files.isEmpty()) {
            backupTask = startBackupTaskAsync();
        }
    }

    // Minecraft 26.1 moved player files to the players folder
    private static File getPlayerFolder(File levelFolder, String name, String oldName) {
        File folder = new File(levelFolder, name);
        return folder.isDirectory() ? folder : new File(levelFolder, oldName);
    }

    /**
     * Keeps one backup per interval, each is overwritten when its interval comes again.
     * For example stats-4h is replaced every 4 hours, stats-24h once a day.
     */
    private BukkitTask startBackupTaskAsync() {
        return Bukkit.getScheduler().runTaskTimerAsynchronously(plugin, () -> {
            List<String> suffixes = new ArrayList<>();
            if (upTimeHours == 0) {
                suffixes.add("startup");
            } else {
                hours.stream().filter(interval -> upTimeHours % interval == 0)
                        .forEach(interval -> suffixes.add(interval + "h"));
            }
            for (String suffix : suffixes) {
                backupFiles.forEach((fileName, file) -> {
                    String name = fileName + "-" + suffix;
                    try {
                        if (fileName.equals("database")) {
                            plugin.getDatabase().backup(new File(outputDirectory, name + ".db"));
                        } else if (file.isDirectory()) {
                            createTarGz(file, outputDirectory, name);
                        }
                    } catch (IOException | DatabaseException e) {
                        plugin.getLogger().warning("Backup failed! " + e.getMessage());
                    }
                });
            }
            upTimeHours++;
        }, 0, 72000); //Every hour
    }

    @SuppressWarnings("ResultOfMethodCallIgnored")
    private void createTarGz(File inputPath, File outputPath, String outputName) {
        outputPath.mkdirs();
        try (FileOutputStream fileOutputStream = new FileOutputStream(outputPath + "/" + outputName + ".tar.gz");
             BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(fileOutputStream);
             GzipCompressorOutputStream gzipOutputStream = new GzipCompressorOutputStream(bufferedOutputStream);
             TarArchiveOutputStream tarArchiveOutputStream = new TarArchiveOutputStream(gzipOutputStream)) {
            tarArchiveOutputStream.setBigNumberMode(TarArchiveOutputStream.BIGNUMBER_POSIX);
            tarArchiveOutputStream.setLongFileMode(TarArchiveOutputStream.LONGFILE_GNU);
            List<File> files = new ArrayList<>(FileUtils.listFiles(
                    inputPath,
                    new RegexFileFilter("^(.*?)"), //todo document
                    DirectoryFileFilter.DIRECTORY
            ));
            for (File currentFile : files) {
                String relativeFilePath = inputPath.toURI().relativize(
                        new File(currentFile.getAbsolutePath()).toURI()).getPath();
                // Read at once, size must match even if the server writes the file meanwhile
                byte[] data = Files.readAllBytes(currentFile.toPath());
                TarArchiveEntry tarEntry = new TarArchiveEntry(currentFile, relativeFilePath);
                tarEntry.setSize(data.length);
                tarArchiveOutputStream.putArchiveEntry(tarEntry);
                tarArchiveOutputStream.write(data);
                tarArchiveOutputStream.closeArchiveEntry();
            }
        } catch (IOException e) {
            plugin.getLogger().warning("Backup failed creating tar! " + e.getMessage());
        }
    }
}

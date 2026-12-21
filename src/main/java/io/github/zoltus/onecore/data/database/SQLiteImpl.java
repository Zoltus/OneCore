package io.github.zoltus.onecore.data.database;

import io.github.zoltus.onecore.OneCore;
import io.github.zoltus.onecore.data.configuration.yamls.Config;
import io.github.zoltus.onecore.economy.OneEconomy;
import io.github.zoltus.onecore.player.User;
import io.github.zoltus.onecore.utils.PreLocation;
import lombok.Getter;
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;
import org.bukkit.WeatherType;
import org.bukkit.scheduler.BukkitTask;
import org.sqlite.SQLiteConfig;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.sql.*;
import java.util.Map;
import java.util.UUID;

public class SQLiteImpl implements Database {

    @Getter
    private Connection connection;
    private final OneCore plugin;
    private BukkitTask autoSaveTask;
    private final SQLiteConfig config = new SQLiteConfig();

    private SQLiteImpl(OneCore plugin) {
        plugin.getLogger().info("Loading database...");
        this.plugin = plugin;
        this.config.setJournalMode(SQLiteConfig.JournalMode.WAL);
        this.config.setTempStore(SQLiteConfig.TempStore.MEMORY);
        this.config.setSynchronous(SQLiteConfig.SynchronousMode.NORMAL);
        this.config.setPragma(SQLiteConfig.Pragma.FOREIGN_KEYS, "1");
        this.connection = connection();
        createTables();
        initAutoSave();
    }

     public static Database init(OneCore plugin) {
        Database database = plugin.getDatabase();
        return database == null ? new SQLiteImpl(plugin) : database;
    }

    @Override
    public synchronized Connection connection() {
        try {
            String url = "jdbc:sqlite:" + plugin.getDataFolder() + "/database.db";
            return connection = connection == null
                    || connection.isClosed() ? DriverManager.getConnection(url, config.toProperties()) : connection;
        } catch (Exception e) {
            throw new DatabaseException("§4Database connection failed!\n §c" + e.getMessage());
        }
    }

    @Override
    public synchronized void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
            }
        } catch (SQLException e) {
            throw new DatabaseException("§4Error closing database connection!\n §c" + e.getMessage());
        }
    }

    @Override
    public synchronized void createTables() {
        // Shared connection, closed in closeConnection()
        //noinspection resource
        Connection con = connection();
        try (Statement stmt = con.createStatement()) {
            String players = """
                    CREATE TABLE IF NOT EXISTS players (
                        uuid       CHAR(36) NOT NULL UNIQUE,
                        tpenabled  BOOLEAN NOT NULL DEFAULT 1,
                        isvanished BOOLEAN NOT NULL DEFAULT 0,
                        isgod      BOOLEAN NOT NULL DEFAULT 0,
                        ptime      INTEGER,
                        pweather   VARCHAR(16),
                        name       VARCHAR(16)
                    );
                    """;
            String balances = """
                    CREATE TABLE IF NOT EXISTS balances (
                        uuid    CHAR(36) NOT NULL UNIQUE,
                        balance DOUBLE NOT NULL
                    );
                    """;
            String homes = """
                    CREATE TABLE IF NOT EXISTS homes (
                        uuid  CHAR(36) NOT NULL,
                        name  VARCHAR(16) NOT NULL,
                        world VARCHAR(255) NOT NULL,
                        x     DOUBLE NOT NULL,
                        y     DOUBLE NOT NULL,
                        z     DOUBLE NOT NULL,
                        yaw   FLOAT NOT NULL,
                        pitch FLOAT NOT NULL,
                            UNIQUE(uuid, name)
                    );
                    """;
            /*
            Players:
             id INTEGER PRIMARY KEY AUTOINCREMENT,
            Balances:
                player_id INTEGER PRIMARY KEY NOT NULL,
                 FOREIGN KEY (player_id) REFERENCES players(id)
                 ON DELETE RESTRICT
                 ON UPDATE CASCADE
            Homes:
                FOREIGN KEY (player_id) REFERENCES players(id)
                ON DELETE RESTRICT
                ON UPDATE CASCADE,
             */
            stmt.execute(players);
            stmt.execute(balances);
            stmt.execute(homes);
            // Columns added later, CREATE TABLE IF NOT EXISTS doesn't add them to old databases
            addColumnIfMissing(stmt, "players", "ptime", "INTEGER");
            addColumnIfMissing(stmt, "players", "pweather", "VARCHAR(16)");
            addColumnIfMissing(stmt, "players", "name", "VARCHAR(16)");
        } catch (SQLException e) {
            throw new DatabaseException("§4Database table creation failed!\n §c" + e.getMessage());
        }
    }

    private static void addColumnIfMissing(Statement stmt, String table, String column, String type) throws SQLException {
        try (ResultSet rs = stmt.executeQuery("PRAGMA table_info(" + table + ");")) {
            while (rs.next()) {
                if (rs.getString("name").equalsIgnoreCase(column)) {
                    return;
                }
            }
        }
        stmt.execute("ALTER TABLE " + table + " ADD COLUMN " + column + " " + type + ";");
    }

    /**
     * Starts the autosave, or restarts it with the current save-interval-minutes on reload.
     * Baltop is also refreshed after every save.
     */
    @Override
    public void initAutoSave() {
        if (autoSaveTask != null) {
            autoSaveTask.cancel();
        }
        long interval = Config.DB_SAVE_INTERVAL.getInt() * 20L * 60;
        autoSaveTask = Bukkit.getScheduler().runTaskTimerAsynchronously(plugin,
                () -> saveData(true), interval, interval);
    }

    @Override
    public void saveData(boolean async) {
        if (async) {
            Bukkit.getScheduler().runTaskAsynchronously(plugin, () -> saveData());
        } else {
            saveData();
        }
    }

      /**
     * Saves users which has been edited to database there has been changes on their data.
     * All methods using the shared connection are synchronized, so saves, loads and baltop
     * updates from different threads cant run at the same time.
     */
    public synchronized void saveData() {
        final String sqlPlayers = "INSERT OR REPLACE INTO players(uuid, tpenabled, isvanished, isgod, ptime, pweather, name) VALUES (?, ?, ?, ?, ?, ?, ?)";
        final String sqlClearHomes = "DELETE FROM homes WHERE uuid = ?;";
        final String sqlHomes = "INSERT OR REPLACE INTO homes(uuid, name, world, x, y, z, yaw, pitch) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        final String sqlBalances = "INSERT OR REPLACE INTO balances(uuid, balance) VALUES (?, ?)";
        // Shared connection, closed in closeConnection()
        //noinspection resource
        Connection con = connection();
        try (PreparedStatement playerStmt = con.prepareStatement(sqlPlayers)
             ; PreparedStatement clearStmt = con.prepareStatement(sqlClearHomes)
             ; PreparedStatement homeStmt = con.prepareStatement(sqlHomes)
             ; PreparedStatement balanceStmt = con.prepareStatement(sqlBalances)) {
            con.setAutoCommit(false);
            User.getUsers().forEach((_, user) -> {
                String uuid = user.getUniqueId().toString();
                try {
                    handleUserSettings(playerStmt, uuid, user);
                    handleBalance(balanceStmt, uuid, user);
                    handleHomes(clearStmt, homeStmt, uuid, user);
                } catch (SQLException e) {
                    throw new DatabaseException("§4Error saving players!\n §c" + e.getMessage());
                }
            });
            playerStmt.executeBatch();
            balanceStmt.executeBatch();
            clearStmt.executeBatch();
            homeStmt.executeBatch();
            con.commit();
        } catch (SQLException | DatabaseException e) {
            try {
                con.rollback();
            } catch (SQLException ignored) {
            }
            throw new DatabaseException("§4Error saving players!\n §c" + e.getMessage());
        } finally {
            try {
                con.setAutoCommit(true);
            } catch (SQLException ignored) {
            }
        }
        updateBalTop();
    }

    @Override
    public synchronized void loadData() {
        long l = System.currentTimeMillis();
        plugin.getLogger().info("Caching users");
        String sql = """
                SELECT players.uuid, tpenabled, isvanished, isgod, ptime, pweather, name, balances.balance
                    FROM players LEFT JOIN balances ON players.uuid = balances.uuid;""";
        //Homes needs to be separate, otherwise it would return duplicate data
        String sqlHomes = "SELECT * from homes;";
        // Shared connection, closed in closeConnection()
        //noinspection resource
        Connection con = connection();
        try (PreparedStatement playerStm = con.prepareStatement(sql)
             ; PreparedStatement homeStm = con.prepareStatement(sqlHomes)
             ; ResultSet rsPlayer = playerStm.executeQuery()
             ; ResultSet rshomes = homeStm.executeQuery()) {
            loadPlayerData(rsPlayer);
            //Gets all homes and sets them for players
            loadHomes(rshomes);
            //Loads baltop
            updateBalTop();
            plugin.getLogger().info("Finished caching " + User.getUsers().size()
                    + " users, took: " + (System.currentTimeMillis() - l) + "ms");
        } catch (SQLException e) {
            throw new DatabaseException("§4Error caching users: \n §c" + e.getMessage());
        }
    }

    /**
     * Loads balances to OneEconomy, used when OneEconomy is enabled with /onecore reload.
     * Same as loadData, players without a balance get 0.
     */
    @Override
    public synchronized void loadBalances() {
        String sql = """
                SELECT players.uuid, balances.balance
                    FROM players LEFT JOIN balances ON players.uuid = balances.uuid;""";
        // Shared connection, closed in closeConnection()
        //noinspection resource
        Connection con = connection();
        try (PreparedStatement stm = con.prepareStatement(sql)
             ; ResultSet rs = stm.executeQuery()) {
            while (rs.next()) {
                UUID uuid = UUID.fromString(rs.getString("uuid"));
                OneEconomy.getBalances().put(uuid, Math.max(0, rs.getDouble("balance")));
            }
        } catch (SQLException e) {
            throw new DatabaseException("§4Error loading balances: \n §c" + e.getMessage());
        }
        updateBalTop();
    }

    @Override
    public void updateBalTop() {
        if (plugin.getVault() instanceof OneEconomy) {
            OneEconomy.updateBalanceTop();
        }
    }

    /**
     * Writes a full copy of the database. Copying database.db isn't enough,
     * the latest saves can still be only in database.db-wal.
     */
    @Override
    public synchronized void backup(File target) throws IOException {
        // VACUUM INTO needs a new file, the old backup is replaced only after it succeeds
        File temp = new File(target.getPath() + ".tmp");
        Files.deleteIfExists(temp.toPath());
        // Shared connection, closed in closeConnection()
        //noinspection resource
        Connection con = connection();
        try (PreparedStatement stmt = con.prepareStatement("VACUUM INTO ?")) {
            stmt.setString(1, temp.getPath());
            stmt.execute();
        } catch (SQLException e) {
            throw new DatabaseException("§4Database backup failed!\n §c" + e.getMessage());
        }
        Files.move(temp.toPath(), target.toPath(), StandardCopyOption.REPLACE_EXISTING);
    }

    private static void handleUserSettings(PreparedStatement playerStmt, String uuid, User user) throws SQLException {
        playerStmt.setString(1, uuid);
        playerStmt.setBoolean(2, user.isHasTpEnabled());
        playerStmt.setBoolean(3, user.isVanished());
        playerStmt.setBoolean(4, user.isGod());
        playerStmt.setObject(5, user.getPlayerTime());
        playerStmt.setString(6, user.getPlayerWeather() == null ? null : user.getPlayerWeather().name());
        playerStmt.setString(7, user.getName());
        playerStmt.addBatch();
    }

    private void handleBalance(PreparedStatement balanceStmt, String uuid, User user) throws SQLException {
        // Only saves balances if OneEconomy is the active economy
        // Economy needs to be handled after player data is inserted
        if (plugin.getVault() instanceof OneEconomy) {
            balanceStmt.setString(1, uuid);
            balanceStmt.setDouble(2, user.getBalance());
            balanceStmt.addBatch();
        }
    }

    private static void handleHomes(PreparedStatement clearStmt, PreparedStatement homeStmt, String uuid, User user) throws SQLException {
        //Clear all user homes
        clearStmt.setString(1, uuid);
        clearStmt.addBatch();
        //Insert new homes
        for (Map.Entry<String, PreLocation> homeEntry : user.getHomes().entrySet()) {
            String name = homeEntry.getKey();
            PreLocation home = homeEntry.getValue();
            homeStmt.setString(1, user.getUniqueId().toString());
            homeStmt.setString(2, name);
            homeStmt.setString(3, home.worldName());
            homeStmt.setDouble(4, home.x());
            homeStmt.setDouble(5, home.y());
            homeStmt.setDouble(6, home.z());
            homeStmt.setFloat(7, home.yaw());
            homeStmt.setFloat(8, home.pitch());
            homeStmt.addBatch();
        }
    }

     private static void loadHomes(ResultSet rshomes) throws SQLException {
        while (rshomes.next()) {
            UUID uuid = UUID.fromString(rshomes.getString("uuid"));
            String homeName = rshomes.getString("name");
            String world = rshomes.getString("world");
            double x = rshomes.getDouble("x");
            double y = rshomes.getDouble("y");
            double z = rshomes.getDouble("z");
            float yaw = rshomes.getFloat("yaw");
            float pitch = rshomes.getFloat("pitch");
            PreLocation preLoc = new PreLocation(world, x, y, z, yaw, pitch);
            User user = User.of(uuid);
            user.setHome(homeName, preLoc);
        }
    }

    private void loadPlayerData(ResultSet rsPlayer) throws SQLException {
        while (rsPlayer.next()) {
            String uuid = rsPlayer.getString("uuid");
            OfflinePlayer offP = Bukkit.getOfflinePlayer(UUID.fromString(uuid));
            User newUser = new User(offP);
            double balance = rsPlayer.getDouble("balance");
            boolean isVanished = rsPlayer.getBoolean("isvanished");
            boolean hasTpEnabled = rsPlayer.getBoolean("tpenabled");
            boolean isGod = rsPlayer.getBoolean("isgod");
            newUser.setVanished(isVanished);
            // Balances in the database belong to OneEconomy, never write them to another economy plugin
            if (plugin.getVault() instanceof OneEconomy) {
                OneEconomy.getBalances().put(newUser.getUniqueId(), Math.max(0, balance));
            }
            newUser.setHasTpEnabled(hasTpEnabled);
            newUser.setGod(isGod);
            long playerTime = rsPlayer.getLong("ptime");
            newUser.setPlayerTime(rsPlayer.wasNull() ? null : playerTime);
            String playerWeather = rsPlayer.getString("pweather");
            newUser.setPlayerWeather(playerWeather == null ? null : WeatherType.valueOf(playerWeather));
            String name = rsPlayer.getString("name");
            // Databases from older versions don't have names, those are read from the player files once
            newUser.setName(name == null ? offP.getName() : name);
        }
    }
}

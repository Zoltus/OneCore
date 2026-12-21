package io.github.zoltus.onecore.player;

import io.github.zoltus.onecore.OneCore;
import io.github.zoltus.onecore.data.configuration.PlaceHolder;
import io.github.zoltus.onecore.data.configuration.yamls.Commands;
import io.github.zoltus.onecore.data.configuration.yamls.Config;
import io.github.zoltus.onecore.data.configuration.yamls.Lang;
import io.github.zoltus.onecore.economy.OneEconomy;
import io.github.zoltus.onecore.player.teleporting.DelayedTeleport;
import io.github.zoltus.onecore.player.teleporting.LocationUtils;
import io.github.zoltus.onecore.player.teleporting.Request;
import io.github.zoltus.onecore.utils.PreLocation;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import net.milkbowl.vault.economy.Economy;
import org.bukkit.Bukkit;
import org.bukkit.GameMode;
import org.bukkit.WeatherType;
import org.bukkit.Location;
import org.bukkit.OfflinePlayer;
import org.bukkit.entity.Player;
import org.bukkit.permissions.PermissionAttachmentInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Supplier;

import static io.github.zoltus.onecore.data.configuration.yamls.Commands.HOME_DEFAULT_NAME;
import static io.github.zoltus.onecore.data.configuration.yamls.Config.DEFAULT_HOME_AMOUNT;


@Data
public class User {

    @Getter
    private static final ConcurrentHashMap<UUID, User> users = new ConcurrentHashMap<>();
    private static OneCore plugin = OneCore.getPlugin();
    @Setter
    private static Economy economy = plugin.getVault();
    private final OfflinePlayer offP;
    @Getter
    @Setter
    private Location lastLocation;
    private final List<Request> requests = new ArrayList<>();

    private final UUID uniqueId;
    // Last known name, updated on login
    private String name;
    private ConcurrentHashMap<String, PreLocation> homes = new ConcurrentHashMap<>();
    private DelayedTeleport teleport;
    private boolean hasTpEnabled = true;
    private boolean isVanished = false;
    private boolean isGod = false;
    // Personal time & weather, null when following the world
    private Long playerTime;
    private WeatherType playerWeather;
    // Last player this user messaged or got a message from, target of /reply
    private UUID replyTarget;
    //private boolean isGod = false; todo god? or use mc?

    //todo onjoin set player object, on leave null? So then i could remove getPlayer() and isOnline() methods

    public User(OfflinePlayer offP) {
        this.offP = offP;
        this.uniqueId = offP.getUniqueId();
        //Default settings:
        users.put(uniqueId, this);
        //Bukkit.broadcastMessage("§cNew");
        //Sets balance to 0 if it doesnt exist, for toplist
        if (plugin.getVault() != null) {
            OneEconomy.getBalances().computeIfAbsent(uniqueId, k -> Config.START_MONEY.getDouble());
        }
    }

    /*
     OneUser -> visited -> map -> db -> new
     OneUser -> never -> null
     OneUser -> never -> new
     */

    @Nullable
    public static User of(OfflinePlayer offP) {
        return users.get(offP.getUniqueId());
    }

    @NotNull
    public static User of(Player p) {
        return users.get(p.getUniqueId());
    }

    @Nullable
    public static User of(UUID uuid) {
        return users.get(uuid);
    }

    /**
     * Finds user by full name, or by the beginning of the name if the player is online.
     * Only searches loaded users, Bukkit.getOfflinePlayer(name) could freeze the server with a web request.
     *
     * @return user, or null if the player has never visited the server
     */
    @Nullable
    public static User find(String name) {
        return users.values().stream()
                .filter(user -> name.equalsIgnoreCase(user.getName())
                        && (user.isOnline() || user.offP.hasPlayedBefore()))
                // If the name has had many owners, the online or latest one gets it
                .max(Comparator.comparing(User::isOnline).thenComparing(user -> user.offP.getLastPlayed()))
                .orElseGet(() -> {
                    Player online = Bukkit.getPlayer(name);
                    return online == null ? null : of(online);
                });
    }

    public boolean isOnline() {
        return offP.isOnline();
    }

    public Player getPlayer() {
        return offP.getPlayer();
    }

    public String getName() {
        return name == null ? offP.getName() : name;
    }

    public void teleport(Location loc) {
        teleport(() -> loc);
    }

    public void teleport(User target) {
        teleport(() -> {
            if (target.isOnline()) {
                return target.getPlayer().getLocation();
            }
            Lang.TP_TARGET_QUIT.rb(PlaceHolder.PLAYER_PH, target.getName()).send(this);
            return null;
        });
    }

    // The destination is read when the teleport happens, null cancels it
    private void teleport(Supplier<Location> destination) {
        if (!isOnline()) {
            return;
        }
        Player p = getPlayer();
        if (teleport != null) {
            teleport.cancel(Lang.TP_CANCELLED_BY_NEW_TELE);
        }
        if (p.hasPermission(Config.TELEPORT_CD_BYPASS.asPermission())
                || p.getGameMode() == GameMode.CREATIVE
                || p.getGameMode() == GameMode.SPECTATOR) {
            Location loc = destination.get();
            if (loc != null) {
                LocationUtils.teleportWMountSafeAsync(p, loc);
            }
        } else {
            teleport = new DelayedTeleport(this, destination);
        }
    }

    /*
     * Homes
     */

    /**
     * Gets player home
     *
     * @param home name
     * @return location of the home, or null if home is not found
     */
    @Nullable
    public PreLocation getHome(String home) {
        return homes.get(home.toLowerCase());
    }

    /**
     * Gets players default home, or any other home if the default one is not set
     *
     * @return location of the home, or null if player has no homes
     */
    @Nullable
    public PreLocation getDefaultHome() {
        PreLocation defaultHome = getHome(HOME_DEFAULT_NAME.get());
        return defaultHome != null ? defaultHome : homes.values().stream().findFirst().orElse(null);
    }

    /**
     * Sets player home to a location
     *
     * @param home name
     * @param loc  location
     */
    public void setHome(String home, Location loc) {
        setHome(home, new PreLocation(loc));
    }

    /**
     * Sets player home to a location
     *
     * @param loc location
     */
    public void setHome(String name, PreLocation loc) {
        homes.put(name.toLowerCase(), loc);
    }

    /**
     * Deletes player home
     *
     * @param home name
     */
    public void delHome(String home) {
        homes.remove(home.toLowerCase());
    }

    /**
     * Checks if player has home by name
     *
     * @param home name
     * @return true if player has home with specific name
     */
    public boolean hasHome(String home) {
        //todo needs to check also if home is "toDelete"
        return homes.containsKey(home.toLowerCase());
    }

    /**
     * Returns homes as array
     *
     * @return homes array
     */
    public String[] getHomeArray() {
        return homes.keySet().toArray(new String[0]);
    }

    public boolean hasFreeHomeSlot() {
        String perm = (Commands.SETHOME_AMOUNT_PERMISSION.asPermission() + ".").toLowerCase();
        Player player = getPlayer();
        if (player.hasPermission("*") || getPlayer().hasPermission(perm + "*")) {
            return true;
        }
        // Highest granted onecore.sethome.amount.<number>, other endings and negated permissions are ignored
        return player.getEffectivePermissions().stream()
                .filter(PermissionAttachmentInfo::getValue)
                .map(permission -> permission.getPermission().toLowerCase())
                .filter(permission -> permission.startsWith(perm))
                .map(permission -> permission.substring(perm.length()))
                .filter(amount -> amount.matches("\\d{1,9}"))
                .map(Integer::parseInt)
                .max(Integer::compareTo)
                .orElse(DEFAULT_HOME_AMOUNT.getInt()) > homes.size();
    }

    /*
     * Economy
     */

    /**
     * Get balance of the user.
     *
     * @return amount of the money
     */
    public double getBalance() {
        return economy == null ? 0 : economy.getBalance(offP);
    }

    /**
     * Sets money to user.
     *
     * @param amount of the money
     */
    public boolean setBalance(double amount) {
        if (economy != null && economy.withdrawPlayer(offP, getBalance()).transactionSuccess()) {
            return economy.depositPlayer(offP, amount).transactionSuccess();
        }
        return false;
    }

    /**
     * Adds money to user.
     *
     * @param amount of the money
     * @return e
     */
    public boolean deposit(double amount) {
        if (economy == null) {
            return false;
        }
        return economy.depositPlayer(offP, amount).transactionSuccess();
    }

    /**
     * Removes money from user.
     *
     * @param amount of the money
     * @return result
     */
    public boolean withdraw(double amount) {
        if (economy == null) {
            return false;
        }
        return economy.withdrawPlayer(offP, amount).transactionSuccess();
    }
}
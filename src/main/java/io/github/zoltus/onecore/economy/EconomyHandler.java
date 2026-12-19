package io.github.zoltus.onecore.economy;

import io.github.zoltus.onecore.OneCore;
import io.github.zoltus.onecore.data.configuration.yamls.Config;
import net.milkbowl.vault.economy.Economy;
import org.bukkit.plugin.RegisteredServiceProvider;
import org.bukkit.plugin.ServicePriority;

import java.util.logging.Level;

public class EconomyHandler {

    /**
     * Hooks the economy based on config.yml, used on startup and on /onecore reload.
     * A running OneEconomy is kept if it is still enabled, so its balances stay as they are.
     *
     * @return the hooked economy, or null if economy is disabled or Vault is missing
     */
    public static Economy hook(OneCore plugin) {
        boolean hookEnabled = Config.ECONOMY_HOOK.getBoolean();
        boolean useOneEconomy = hookEnabled && Config.ECONOMY_USE_ONEECONOMY.getBoolean();
        Economy current = plugin.getVault();
        if (current instanceof OneEconomy && useOneEconomy) {
            return current;
        }
        if (current instanceof OneEconomy oneEconomy) {
            // Balances are only saved while OneEconomy is hooked, so save them before removing it
            plugin.getDatabase().saveData(false);
            plugin.getServer().getServicesManager().unregister(Economy.class, oneEconomy);
            oneEconomy.close();
            plugin.getLogger().info("OneEconomy disabled.");
        }
        if (!hookEnabled) {
            return null;
        }
        plugin.getLogger().info("Hooking economy...");
        if (plugin.getServer().getPluginManager().getPlugin("Vault") == null) {
            plugin.getLogger().log(Level.WARNING, "Vault not found, Economy features disabled.");
            return null;
        }
        if (useOneEconomy) {
            plugin.getServer().getServicesManager().register(Economy.class, new OneEconomy(plugin), plugin, ServicePriority.Highest);
        }
        RegisteredServiceProvider<Economy> rsp = plugin.getServer().getServicesManager().getRegistration(Economy.class);
        if (rsp != null) {
            Economy vault = rsp.getProvider();
            plugin.getLogger().info("Economy hooked! (" + vault.getName() + ")");
            return vault;
        }
        return null;
    }

}

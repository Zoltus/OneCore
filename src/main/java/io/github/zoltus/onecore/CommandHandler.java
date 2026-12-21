package io.github.zoltus.onecore;

import dev.jorel.commandapi.CommandAPI;
import dev.jorel.commandapi.CommandAPIHandler;
import dev.jorel.commandapi.RegisteredCommand;
import io.github.zoltus.onecore.data.configuration.yamls.Config;
import io.github.zoltus.onecore.player.command.ICommand;
import io.github.zoltus.onecore.player.command.commands.admin.*;
import io.github.zoltus.onecore.player.command.commands.economy.Economy;
import io.github.zoltus.onecore.player.command.commands.regular.*;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;
import java.util.logging.Level;

@SuppressWarnings("InstantiationOfUtilityClass")
public class CommandHandler {

    //todo redo cmd classes & registering
    private static final List<Supplier<ICommand>> COMMANDS = List.of(
            Back::new, Broadcast::new, ClearChat::new,
            DelHome::new, DelWarp::new, Feed::new,
            Fly::new, Gamemode::new, God::new,
            Heal::new, Home::new, EnderChest::new,
            Invsee::new, KillAll::new, Msg::new,
            Ping::new, PlayTime::new, Reload::new,
            Repair::new, Reply::new, Seen::new,
            SetHome::new, SetMaxPlayers::new, SetSpawn::new, SetFirstJoinSpawn::new,
            SetWarp::new, SignEdit::new, Spawn::new, Speed::new,
            Tp::new, Tpa::new,
            Tpaccept::new, TpaHere::new, TpDeny::new,
            TpToggle::new, Time::new, PTime::new, Top::new,
            Vanish::new,
            Warp::new, Weather::new, PWeather::new
    );

    private final OneCore plugin;
    // Loaded commands, kept so their listeners & tasks can be removed on reload
    private final List<ICommand> loaded = new ArrayList<>();

    public static CommandHandler register(OneCore plugin) {
        CommandHandler handler = plugin.getCommandHandler();
        return handler == null ? new CommandHandler(plugin) : handler;
    }

    private CommandHandler(OneCore plugin) {
        this.plugin = plugin;
        registerAll();
    }

    private void registerAll() {
        plugin.getLogger().info("Registering commands...");
        //Register eco commands only if 1. Vault isnt null 2. Economy hook is enabled, 3. EconomyCMD is enabled
        if (plugin.getVault() != null
                && Config.ECONOMY_HOOK.getBoolean()
                && ICommand.isEnabled(Economy.class)) {
            load(new Economy());
        }
        //Registers the commands that are enabled
        for (Supplier<ICommand> supplier : COMMANDS) {
            ICommand cmd = supplier.get();
            if (ICommand.isEnabled(cmd.getClass())) {
                load(cmd);
            }
        }
    }

    private void load(ICommand command) {
        loaded.add(command);
        command.register();
    }

    /**
     * Re-registers all commands so labels, aliases, permissions, enabled and argument names
     * from commands.yml & lang.yml apply without a restart.
     */
    public void reload() {
        unregisterAll();
        registerAll();
    }

    /**
     * Unregisters all OneCore commands with their aliases, and removes their listeners & tasks.
     * Commands that OneCore replaced, like vanilla /time, only come back after a restart.
     */
    public void unregisterAll() {
        loaded.forEach(ICommand::unregister);
        loaded.clear();
        for (RegisteredCommand cmd : List.copyOf(CommandAPI.getRegisteredCommands())) {
            CommandAPI.unregister(cmd.commandName(), true);
            for (String alias : cmd.aliases()) {
                CommandAPI.unregister(alias, true);
            }
        }
        clearRegisteredCommands();
    }

    /**
     * CommandAPI keeps unregistered commands in its list, which would grow on every reload
     * and is used to check conflicts with new commands, so it is cleared.
     */
    private void clearRegisteredCommands() {
        try {
            Field field = CommandAPIHandler.class.getDeclaredField("registeredCommands");
            field.setAccessible(true);
            ((List<?>) field.get(CommandAPIHandler.getInstance())).clear();
        } catch (ReflectiveOperationException | RuntimeException e) {
            plugin.getLogger().log(Level.WARNING, "Could not clear CommandAPI's command list.", e);
        }
    }
}

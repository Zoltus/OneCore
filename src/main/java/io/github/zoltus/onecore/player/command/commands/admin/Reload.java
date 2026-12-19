package io.github.zoltus.onecore.player.command.commands.admin;

import io.github.zoltus.onecore.player.command.Command;
import io.github.zoltus.onecore.player.command.ICommand;
import org.bukkit.Bukkit;

import java.util.logging.Level;

import static io.github.zoltus.onecore.data.configuration.yamls.Commands.*;
import static io.github.zoltus.onecore.data.configuration.yamls.Lang.*;

public class Reload implements ICommand {

    @Override
    public void init() {
        //onecore reload
        new Command("onecore")
                .withAliases("oc")
                .then(multiLiteralArgument(RELOAD_LABEL, RELOAD_ALIASES)
                        .withPermission(RELOAD_PERMISSION.asPermission())
                        .executes((sender, args) -> {
                            Bukkit.getScheduler().runTask(plugin, () -> {
                                try {
                                    plugin.reload();
                                    RELOAD_RELOADED.send(sender);
                                } catch (Exception e) {
                                    plugin.getLogger().log(Level.SEVERE, "Reload failed!", e);
                                    RELOAD_FAILED.send(sender);
                                }
                            });
                        }))
                .override();
    }
}

package io.github.zoltus.onecore.player.command.commands.regular;

import dev.jorel.commandapi.arguments.Argument;
import dev.jorel.commandapi.arguments.StringArgument;
import io.github.zoltus.onecore.data.configuration.yamls.Commands;
import io.github.zoltus.onecore.data.configuration.yamls.Lang;
import io.github.zoltus.onecore.player.User;
import io.github.zoltus.onecore.player.command.Command;
import io.github.zoltus.onecore.player.command.ICommand;
import io.github.zoltus.onecore.player.command.arguments.OfflinePlayerArgument;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.OfflinePlayer;
import org.bukkit.entity.Player;

import static io.github.zoltus.onecore.data.configuration.PlaceHolder.HOME_PH;
import static io.github.zoltus.onecore.data.configuration.PlaceHolder.PLAYER_PH;

public class SetHome implements ICommand {

    //todo homelimit test
    //todo äö support, switch to textarg?
    @Override
    public void init() {
        //sethome <home>
        Argument<?> homeArg = new StringArgument(Lang.NODES_HOME_NAME.get())
                .executesPlayer((p, args) -> {
                    setHome(p, p, (String) args.get(0));
                });
        //sethome <player> <home>
        Argument<?> playerArg = new OfflinePlayerArgument()
                .withPermission(Commands.SETHOME_PERMISSION_OTHER.asPermission())
                .then(new StringArgument(Lang.NODES_HOME_NAME.get())
                        .executesPlayer((p, args) -> {
                            setHome(p, (OfflinePlayer) args.get(0), (String) args.get(1));
                        }));
        //sethome
        new Command(Commands.SETHOME_LABEL)
                .withPermission(Commands.SETHOME_PERMISSION)
                .withAliases(Commands.SETHOME_ALIASES)
                .executesPlayer((p, args) -> {
                    setHome(p, p, null);
                })
                .then(homeArg)
                .then(playerArg)
                .override();
    }

    /**
     * Sets home to the senders location, so it works for offline players too
     */
    private void setHome(Player sender, OfflinePlayer offP, String home) {
        User target = User.of(offP);
        if (target == null) {
            Lang.PLAYER_NEVER_VISITED_SERVER.send(sender);
        } else {
            Location loc = sender.getLocation();
            //Async because sethome scans permissions and if user has lot it could slow down the server.
            Bukkit.getScheduler().runTaskAsynchronously(plugin, () -> {
                boolean isSelf = sender.getName().equals(offP.getName());
                String finalHome = home == null ? Commands.HOME_DEFAULT_NAME.get() : home;

                if (!isSelf || target.hasHome(finalHome) || target.hasFreeHomeSlot()) {
                    target.setHome(finalHome, loc);
                    Lang.SETHOME_SET.rb(HOME_PH, finalHome).send(target);
                } else {
                    Lang.SETHOME_FULL_HOMES.send(target);
                    return;
                }
                if (!isSelf) {
                    Lang.SETHOME_OTHER.rb(PLAYER_PH, offP.getName()).rb(HOME_PH, finalHome).send(sender);
                }
            });
        }
    }
}

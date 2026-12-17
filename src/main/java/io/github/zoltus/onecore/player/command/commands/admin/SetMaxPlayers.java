package io.github.zoltus.onecore.player.command.commands.admin;

import dev.jorel.commandapi.arguments.IntegerArgument;
import io.github.zoltus.onecore.data.configuration.yamls.Commands;
import io.github.zoltus.onecore.data.configuration.yamls.Lang;
import io.github.zoltus.onecore.player.command.Command;
import io.github.zoltus.onecore.player.command.ICommand;
import org.bukkit.Bukkit;

import static io.github.zoltus.onecore.data.configuration.PlaceHolder.AMOUNT_PH;

public class SetMaxPlayers implements ICommand {

    @Override
    public void init() {
        //setmaxplayers <amount>
        new Command(Commands.SETMAXPLAYERS_LABEL)
                .withPermission(Commands.SETMAXPLAYERS_PERMISSION)
                .withAliases(Commands.SETMAXPLAYERS_ALIASES)
                .then(new IntegerArgument(Lang.NODES_AMOUNT.get(), 0)
                        .executes((sender, args) -> {
                            int maxPlayers = (int) args.get(0);
                            // Lasts until restart, server.properties is not changed
                            Bukkit.getServer().setMaxPlayers(maxPlayers);
                            Lang.SETMAXPLAYERS_SET.rb(AMOUNT_PH, maxPlayers).send(sender);
                        })).override();
    }
}

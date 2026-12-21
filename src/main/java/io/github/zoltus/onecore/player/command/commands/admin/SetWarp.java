package io.github.zoltus.onecore.player.command.commands.admin;

import dev.jorel.commandapi.arguments.Argument;
import dev.jorel.commandapi.arguments.LocationArgument;
import dev.jorel.commandapi.arguments.StringArgument;
import io.github.zoltus.onecore.data.configuration.OneYml;
import io.github.zoltus.onecore.data.configuration.Yamls;
import io.github.zoltus.onecore.data.configuration.yamls.Commands;
import io.github.zoltus.onecore.player.command.Command;
import io.github.zoltus.onecore.player.command.ICommand;
import org.bukkit.Location;
import org.bukkit.entity.Player;

import static io.github.zoltus.onecore.data.configuration.PlaceHolder.WARP_PH;
import static io.github.zoltus.onecore.data.configuration.yamls.Lang.NODES_LOCATION;
import static io.github.zoltus.onecore.data.configuration.yamls.Lang.NODES_WARP_NAME;
import static io.github.zoltus.onecore.data.configuration.yamls.Lang.SETWARP_SET;

public class SetWarp implements ICommand {

    @Override
    public void init() {
        //setwarp <warp> <location>
        Argument<?> arg1 = new LocationArgument(NODES_LOCATION.get())
                .executesPlayer((p, args) -> {
                    setWarp(p, (String) args.get(0), (Location) args.get(1));
                });
        //setwarp <warp>
        Argument<?> arg0 = new StringArgument(NODES_WARP_NAME.get())
                .executesPlayer((p, args) -> {
                    setWarp(p, (String) args.get(0), p.getLocation());
                });
        new Command(Commands.SETWARP_LABEL)
                .withPermission(Commands.SETWARP_PERMISSION)
                .withAliases(Commands.SETWARP_ALIASES)
                .then(arg0.then(arg1))
                .override();
    }

    private void setWarp(Player p, String warp, Location location) {
        OneYml warps = Yamls.WARPS.getYml();
        warps.setLocation(warp, location);
        warps.save();
        warps.reload();
        SETWARP_SET.rb(WARP_PH, warp).send(p);
    }
}

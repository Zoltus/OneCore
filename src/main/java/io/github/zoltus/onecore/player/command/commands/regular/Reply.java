package io.github.zoltus.onecore.player.command.commands.regular;

import dev.jorel.commandapi.arguments.Argument;
import dev.jorel.commandapi.arguments.ChatArgument;
import io.github.zoltus.onecore.data.configuration.yamls.Commands;
import io.github.zoltus.onecore.data.configuration.yamls.Lang;
import io.github.zoltus.onecore.player.User;
import io.github.zoltus.onecore.player.command.Command;
import io.github.zoltus.onecore.player.command.ICommand;
import net.kyori.adventure.chat.SignedMessage;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

import java.util.UUID;

import static io.github.zoltus.onecore.data.configuration.PlaceHolder.PLAYER_PH;

public class Reply implements ICommand {

    @Override
    public void init() {
        //reply <message>
        Argument<?> arg0 = new ChatArgument(Lang.NODES_MESSAGE.get())
                .executesPlayer((sender, args) -> {
                    UUID targetId = User.of(sender).getReplyTarget();
                    if (targetId == null) {
                        Lang.REPLY_NO_TARGET.send(sender);
                        return;
                    }
                    Player target = Bukkit.getPlayer(targetId);
                    if (target == null) {
                        Lang.REPLY_TARGET_OFFLINE
                                .rb(PLAYER_PH, Bukkit.getOfflinePlayer(targetId).getName())
                                .send(sender);
                        return;
                    }
                    Msg.send(sender, target, (SignedMessage) args.get(0));
                });
        //base
        new Command(Commands.REPLY_LABEL)
                .withPermission(Commands.REPLY_PERMISSION)
                .withAliases(Commands.REPLY_ALIASES)
                .then(arg0)
                .override();
    }
}

package io.github.zoltus.onecore.player.command.commands.regular;

import dev.jorel.commandapi.arguments.Argument;
import dev.jorel.commandapi.arguments.ChatArgument;
import io.github.zoltus.onecore.data.configuration.yamls.Commands;
import io.github.zoltus.onecore.data.configuration.yamls.Lang;
import io.github.zoltus.onecore.player.User;
import io.github.zoltus.onecore.player.command.Command;
import io.github.zoltus.onecore.player.command.ICommand;
import io.github.zoltus.onecore.player.command.arguments.PlayerArgument;
import io.github.zoltus.onecore.utils.ChatUtils;
import net.kyori.adventure.chat.SignedMessage;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;

import static io.github.zoltus.onecore.data.configuration.PlaceHolder.*;

public class Msg implements ICommand {

    @Override
    public void init() {
        //msg <player> <message>
        Argument<?> arg0 = new PlayerArgument();
        Argument<?> arg1 = new ChatArgument(Lang.NODES_MESSAGE.get())
                .executesPlayer((sender, args) -> {
                    send(sender, (Player) args.get(0), (SignedMessage) args.get(1));
                });
        //base
        new Command(Commands.MSG_LABEL)
                .withPermission(Commands.MSG_PERMISSION)
                .withAliases(Commands.MSG_ALIASES)
                .then(arg0.then(arg1))
                .override();
    }

    /**
     * Sends private message and sets players as each others /reply targets.
     */
    static void send(Player sender, Player target, SignedMessage signedMessage) {
        String senderName = sender.getName();
        String targetName = target.getName();
        String message = ChatUtils.toPlainText(signedMessage);
        message = ChatColor.translateAlternateColorCodes('&', message);
        Lang.MSG_SENT_MSG
                .rb(PLAYER_PH, targetName)
                .rb(PLAYER2_PH, senderName)
                .rb(MESSAGE_PH, message).send(sender);
        Lang.MSG_RECEIVED_MSG
                .rb(PLAYER_PH, senderName)
                .rb(PLAYER2_PH, targetName)
                .rb(MESSAGE_PH, message).send(target);
        User.of(sender).setReplyTarget(target.getUniqueId());
        User.of(target).setReplyTarget(sender.getUniqueId());
    }
}

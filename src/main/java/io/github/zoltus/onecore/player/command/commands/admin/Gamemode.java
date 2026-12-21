package io.github.zoltus.onecore.player.command.commands.admin;

import dev.jorel.commandapi.arguments.Argument;
import io.github.zoltus.onecore.player.command.Command;
import io.github.zoltus.onecore.player.command.ICommand;
import io.github.zoltus.onecore.player.command.arguments.GamemodeArgument;
import io.github.zoltus.onecore.player.command.arguments.OfflinePlayerArgument;
import io.github.zoltus.onecore.player.nbt.NBTPlayer;
import org.bukkit.GameMode;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import static io.github.zoltus.onecore.data.configuration.PlaceHolder.*;
import static io.github.zoltus.onecore.data.configuration.yamls.Commands.*;
import static io.github.zoltus.onecore.data.configuration.yamls.Lang.*;

public class Gamemode implements ICommand {

    @Override
    public void init() {
        //gamemode creative
        Argument<?> arg0 = new GamemodeArgument()
                .executesPlayer((player, args) -> {
                    GameMode gm = (GameMode) args.get(0);
                    String gmName = getGmName(gm);
                    if (hasModePermission(player, gm)) {
                        player.setGameMode(gm);
                        GAMEMODE_CHANGED.rb(MODE_PH, gmName).send(player);
                    }
                });
        //gamemode creative <player>
        Argument<?> arg1 = new OfflinePlayerArgument()
                .withPermission(GAMEMODE_PERMISSION_OTHER.asPermission())
                .executes((sender, args) -> {
                    GameMode gm = (GameMode) args.get(0);
                    if (hasModePermission(sender, gm)) {
                        handleTarget(sender, (OfflinePlayer) args.get(1), gm);
                    }
                });
        //gamemode
        new Command(GAMEMODE_LABEL)
                .withPermission(GAMEMODE_PERMISSION)
                .withAliases(GAMEMODE_ALIASES)
                .then(arg0.then(arg1))
                .override();
    }

    /**
     * Checks the permission for the gamemode, for example onecore.gamemode.creative
     * and tells the sender if its missing.
     */
    private boolean hasModePermission(CommandSender sender, GameMode gm) {
        String perm = GAMEMODE_PERMISSION.asPermission() + "." + gm.toString().toLowerCase();
        if (sender.hasPermission(perm)) {
            return true;
        }
        NO_PERMISSION.rb(PERM_PH, perm).send(sender);
        return false;
    }

    /**
     * Handle target gamemode command.
     *
     * @param sender    Command sender
     * @param offTarget Offline player
     * @param gm        Game mode
     */
    private void handleTarget(CommandSender sender, OfflinePlayer offTarget, GameMode gm) {
        Player target = offTarget.getPlayer();
        String gmName = getGmName(gm);
        if (target != null && target == sender) {
            target.setGameMode(gm);
            GAMEMODE_CHANGED.rb(MODE_PH, gmName).send(sender);
        } else {
            boolean gmChanged;
            //Change gamemodes
            if (target != null) {
                gmChanged = target.getGameMode() != gm;
                target.setGameMode(gm);
            } else {
                NBTPlayer nbtPlayer = new NBTPlayer(offTarget);
                int currentGamemode = nbtPlayer.getplayerGameType();
                int newGamemodeValue = gm.getValue();
                nbtPlayer.setPreviousPlayerGameType(currentGamemode);
                nbtPlayer.setplayerGameType(newGamemodeValue);
                gmChanged = (currentGamemode != newGamemodeValue);
                nbtPlayer.save();
            }
            if (gmChanged) {
                GAMEMODE_TARGETS_GAMEMODE_CHANGED
                        .rb(PLAYER_PH, offTarget.getName())
                        .rb(MODE_PH, gmName)
                        .send(sender);
            } else {
                GAMEMODE_TARGET_ALREADY_IN_GAMEMODE
                        .rb(MODE_PH, gmName)
                        .rb(PLAYER_PH, offTarget.getName())
                        .send(sender);
            }
        }
    }

    /**
     * @param gm Gamemode
     * @return Gamemode translation from config
     */
    private String getGmName(GameMode gm) {
        return switch (gm) {
            case SURVIVAL -> GAMEMODE_SURVIVAL.get();
            case CREATIVE -> GAMEMODE_CREATIVE.get();
            case ADVENTURE -> GAMEMODE_ADVENTURE.get();
            case SPECTATOR -> GAMEMODE_SPECTATOR.get();
        };
    }
}

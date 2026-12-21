package io.github.zoltus.onecore.player.command;

import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

public interface IArgument {

    // CommandAPI only shows suggestions that match the input, so they don't need to be filtered
    default String[] playerSuggestions() {
        return Bukkit.getOnlinePlayers().stream().map(Player::getName).toArray(String[]::new);
    }
}

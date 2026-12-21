package io.github.zoltus.onecore.player.command.arguments;

import dev.jorel.commandapi.arguments.ArgumentSuggestions;
import dev.jorel.commandapi.arguments.CustomArgument;
import dev.jorel.commandapi.arguments.StringArgument;
import io.github.zoltus.onecore.player.User;
import io.github.zoltus.onecore.player.command.IArgument;
import io.github.zoltus.onecore.data.configuration.LangBuilder;
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;
import org.bukkit.entity.Player;

import static io.github.zoltus.onecore.data.configuration.yamls.Lang.NODES_PLAYER;
import static io.github.zoltus.onecore.data.configuration.yamls.Lang.PLAYER_NEVER_VISITED_SERVER;

public class OfflinePlayerArgument extends CustomArgument<OfflinePlayer, String> implements IArgument {

    public OfflinePlayerArgument() {
        this("");
    }

    public OfflinePlayerArgument(String add) {
        super(new StringArgument(NODES_PLAYER.get() + add), info -> {
            // Finds online players also by the beginning of the name
            // For example /tp zo, will find zoltus if online.
            User user = User.find(info.input());
            if (user == null) {
                throw CustomArgumentException
                        .fromAdventureComponent(new LangBuilder(PLAYER_NEVER_VISITED_SERVER).buildComponent());
            }
            Player online = Bukkit.getPlayer(user.getUniqueId());
            return online == null ? user.getOffP() : online;
        });
        replaceSuggestions(ArgumentSuggestions
                .strings(info -> playerSuggestions()));
    }
}

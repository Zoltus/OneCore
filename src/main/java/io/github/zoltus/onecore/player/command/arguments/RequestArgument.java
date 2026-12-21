package io.github.zoltus.onecore.player.command.arguments;

import dev.jorel.commandapi.arguments.ArgumentSuggestions;
import dev.jorel.commandapi.arguments.EntitySelectorArgument;
import io.github.zoltus.onecore.player.User;
import io.github.zoltus.onecore.player.command.IArgument;
import org.bukkit.entity.Player;

public class RequestArgument extends EntitySelectorArgument.OnePlayer implements IArgument {
    public RequestArgument() {
        this("");
    }

    public RequestArgument(String add) {
        super(add);
        replaceSuggestions(ArgumentSuggestions
                .strings(info -> User.of((Player) info.sender()).getRequests().stream()
                        .map(request -> request.getSender().getName())
                        .toArray(String[]::new)));
    }
}

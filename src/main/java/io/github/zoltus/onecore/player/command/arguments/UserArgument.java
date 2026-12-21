package io.github.zoltus.onecore.player.command.arguments;

import dev.jorel.commandapi.arguments.ArgumentSuggestions;
import dev.jorel.commandapi.arguments.CustomArgument;
import dev.jorel.commandapi.arguments.StringArgument;
import io.github.zoltus.onecore.player.User;
import io.github.zoltus.onecore.player.command.IArgument;
import io.github.zoltus.onecore.data.configuration.LangBuilder;
import static io.github.zoltus.onecore.data.configuration.yamls.Lang.NODES_PLAYER;
import static io.github.zoltus.onecore.data.configuration.yamls.Lang.PLAYER_NEVER_VISITED_SERVER;

public class UserArgument extends CustomArgument<User, String> implements IArgument {

    public UserArgument() {
        this("");
    }

    public UserArgument(String add) {
        super(new StringArgument(NODES_PLAYER.get() + add), info -> {
            User user = User.find(info.input());
            if (user == null) {
                throw CustomArgumentException
                        .fromAdventureComponent(new LangBuilder(PLAYER_NEVER_VISITED_SERVER).buildComponent());
            }
            return user;
        });
        replaceSuggestions(ArgumentSuggestions
                .strings(info -> playerSuggestions()));
    }
}

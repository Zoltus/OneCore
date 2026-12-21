package io.github.zoltus.onecore.player.command.arguments;

import dev.jorel.commandapi.arguments.ArgumentSuggestions;
import dev.jorel.commandapi.arguments.CustomArgument;
import dev.jorel.commandapi.arguments.StringArgument;
import io.github.zoltus.onecore.player.User;
import io.github.zoltus.onecore.player.command.IArgument;
import io.github.zoltus.onecore.data.configuration.LangBuilder;

import static io.github.zoltus.onecore.data.configuration.yamls.Lang.NODES_HOME_NAME;
import static io.github.zoltus.onecore.data.configuration.yamls.Lang.PLAYER_NEVER_VISITED_SERVER;

public class HomeArg1 extends CustomArgument<String, String> implements IArgument {
    //home <player> <home> <--
    //Delhome <player> <home> <--
    //Returns String
    public HomeArg1() {
        super(new StringArgument(NODES_HOME_NAME.get()), info -> {
            if (User.find((String) info.previousArgs().get(0)) == null) {
                throw CustomArgumentException.fromAdventureComponent(new LangBuilder(PLAYER_NEVER_VISITED_SERVER).buildComponent());
            }
            return info.input();
        });
        replaceSuggestions(ArgumentSuggestions.strings(info -> {
            User target = User.find((String) info.previousArgs().get(0));
            return target == null ? new String[0] : target.getHomeArray();
        }));
    }
}

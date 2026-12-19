package io.github.zoltus.onecore.player.command.arguments;

import dev.jorel.commandapi.arguments.ArgumentSuggestions;
import dev.jorel.commandapi.arguments.CustomArgument;
import dev.jorel.commandapi.arguments.StringArgument;
import io.github.zoltus.onecore.data.configuration.yamls.Commands;
import io.github.zoltus.onecore.data.configuration.yamls.Lang;
import io.github.zoltus.onecore.player.command.IArgument;
import io.github.zoltus.onecore.player.command.commands.WeatherMode;
import io.github.zoltus.onecore.data.configuration.LangBuilder;
import org.apache.commons.lang3.ArrayUtils;

import java.util.stream.Stream;

public class WeatherArgument extends CustomArgument<WeatherInput, String> implements IArgument {

    public WeatherArgument(boolean isPlayerWeather) {
        this(isPlayerWeather, "");
    }

    public WeatherArgument(boolean isPlayerWeather, String add) {
        super(new StringArgument(Lang.NODES_WEATHER.get() + add), info -> {
            String input = info.input();
            WeatherMode weatherMode;
            if (isPlayerWeather && containsIgnoreCase(Commands.PWEATHER_RESET_ALIASES.getAsArray(), input)) {
                weatherMode = WeatherMode.NONE;
            } else if (containsIgnoreCase(Commands.WEATHER_RAIN_ALIASES.getAsArray(), input)) {
                weatherMode = WeatherMode.RAIN;
            } else if (containsIgnoreCase(Commands.WEATHER_CLEAR_ALIASES.getAsArray(), input)) {
                weatherMode = WeatherMode.CLEAR;
            } else if (!isPlayerWeather && containsIgnoreCase(Commands.WEATHER_STORM_ALIASES.getAsArray(), input)) {
                weatherMode = WeatherMode.STORM;
            } else {
                throw CustomArgumentException.fromAdventureComponent(new LangBuilder(Lang.WEATHER_INVALID_WEATHER).buildComponent());
            }
            return new WeatherInput(input, weatherMode);
        });
        replaceSuggestions(ArgumentSuggestions.strings(info -> {
            String[] allAliases = ArrayUtils.addAll(Commands.WEATHER_RAIN_ALIASES.getAsArray(), Commands.WEATHER_CLEAR_ALIASES.getAsArray());
            //Storm only for server weather, reset only for player weather
            if (!isPlayerWeather) {
                allAliases = ArrayUtils.addAll(allAliases, Commands.WEATHER_STORM_ALIASES.getAsArray());
            } else {
                allAliases = ArrayUtils.addAll(allAliases, Commands.PWEATHER_RESET_ALIASES.getAsArray());
            }
            return toSuggestion(info.currentArg(), allAliases);
        }));
    }

    private static boolean containsIgnoreCase(String[] aliases, String contains) {
        return Stream.of(aliases).anyMatch(s -> s.equalsIgnoreCase(contains));
    }
}

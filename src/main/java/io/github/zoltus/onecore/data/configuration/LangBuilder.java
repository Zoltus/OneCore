package io.github.zoltus.onecore.data.configuration;

import io.github.zoltus.onecore.data.configuration.yamls.Config;
import io.github.zoltus.onecore.data.configuration.yamls.Lang;
import io.github.zoltus.onecore.player.User;
import io.github.zoltus.onecore.utils.ChatUtils;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.TextComponent;
import net.kyori.adventure.text.minimessage.MiniMessage;
import net.kyori.adventure.text.minimessage.tag.resolver.Placeholder;
import net.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import net.md_5.bungee.api.ChatColor;
import org.bukkit.command.CommandSender;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class LangBuilder {

    private String baseLangEntry;
    private final Map<PlaceHolder, Object> replacements = new HashMap<>();

    private static final MiniMessage mm = MiniMessage.miniMessage();
    private static final LegacyComponentSerializer lcs = LegacyComponentSerializer.builder()
            .character('&') // Use the section symbol (§)
            // .formats(LEGACY_COLOR) //todo ?
            .useUnusualXRepeatedCharacterHexFormat()  // Enable BungeeCord's §x§R§R§G§G§B§B format //todo test
            .hexColors()    // Enable serialization of hex colors in the #RRGGBB format // todo test
            .build();

    //todo combine a bit
    public LangBuilder(IConfig baseLangEntry) {
        this.baseLangEntry = baseLangEntry.get();
        replacements.put(PlaceHolder.PREFIX_PH, Config.PREFIX.get());
    }

    public LangBuilder(String baseLangEntry) {
        this.baseLangEntry = baseLangEntry;
        replacements.put(PlaceHolder.PREFIX_PH, Config.PREFIX.get());
    }

    public LangBuilder rb(@NotNull PlaceHolder placeholder, @Nullable Object value) {
        replacements.put(placeholder, value);
        return this;
    }

    /**
     * Fills the placeholders. The prefix and config values are trusted and inserted as they are,
     * other values (player names, home names, messages...) are only added as MiniMessage
     * placeholders, so tags in them are shown as text instead of being parsed.
     *
     * @param resolvers gets a placeholder for each untrusted value
     */
    @NotNull
    private String buildTemplate(TagResolver.Builder resolvers) {
        String colorTemplate = Lang.VARIABLE_COLOR.get();
        StringBuilder sb = new StringBuilder(baseLangEntry);
        int tagIndex = 0;
        for (Map.Entry<PlaceHolder, Object> entry : replacements.entrySet()) {
            String placeholder = entry.getKey().getPlaceholder();
            Object value = entry.getValue();
            String valueStr = switch (value) {
                case IConfig config -> config.get();
                case Double number -> ChatUtils.formatNumber(number);
                case null, default -> Objects.toString(value, "");
            };
            String inserted;
            if (entry.getKey() == PlaceHolder.PREFIX_PH || value instanceof IConfig) {
                inserted = valueStr;
            } else {
                String tag = "onecore_value_" + tagIndex++;
                // Legacy colors in values like display names still work
                resolvers.resolver(Placeholder.component(tag, lcs.deserialize(valueStr.replace('§', '&'))));
                inserted = "<" + tag + ">";
            }
            // Create the final colored replacement value string
            String coloredValue = colorTemplate.replace("<variable>", inserted);
            // Replace placeholders
            int index = sb.indexOf(placeholder);
            while (index != -1) {
                sb.replace(index, index + placeholder.length(), coloredValue);
                index = sb.indexOf(placeholder, index + coloredValue.length());
            }
        }
        return sb.toString();
    }

    public void send(CommandSender... receivers) {
        Component builtComponent = buildComponent();
        // Paper's CommandSender is an adventure Audience, so no BukkitAudiences bridge is needed
        for (CommandSender receiver : receivers) {
            receiver.sendMessage(builtComponent);
        }
    }

    public void send(@NotNull User user) {
        if (user.isOnline()) {
            send(user.getPlayer());
        }
    }

    public String buildLegacyString() {
        baseLangEntry = baseLangEntry.replace("§", "&");
        Component component = buildComponent();
        String serialize = lcs.serialize(component);
        return ChatColor.translateAlternateColorCodes('&', serialize);
    }

    public Component buildComponent() {
        TagResolver.Builder resolvers = TagResolver.builder();
        TextComponent deserialize = lcs.deserialize(buildTemplate(resolvers));
        String format = mm.serialize(deserialize);
        String replace = format.replace("\\<", "<"); //Removes escapes \
        replace = replace.replace("§f", ""); // replace random &f which minimessage adds for no reason
        return mm.deserialize(replace, resolvers.build());
    }
}
package io.github.zoltus.onecore.utils;

import net.kyori.adventure.chat.SignedMessage;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import net.kyori.adventure.text.serializer.plain.PlainTextComponentSerializer;
import net.md_5.bungee.api.ChatColor;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;
import java.util.regex.Pattern;

public class ChatUtils {

    public static String formatNumber(double number) {
        return new DecimalFormat("0.0##", DecimalFormatSymbols.getInstance(Locale.ROOT)).format(number);
    }

    public static String toPlainText(SignedMessage message) {
        return message.unsignedContent() == null ? message.message()
                : PlainTextComponentSerializer.plainText().serialize(message.unsignedContent());
    }

    public static String toLegacyText(SignedMessage message) {
        return message.unsignedContent() == null ? message.message()
                : LegacyComponentSerializer.legacyAmpersand().serialize(message.unsignedContent());
    }

    // for detecting #8f8f8f
    private static final Pattern pattern = Pattern.compile("#\\p{XDigit}{6}");
    // for detecting §x§8§f§8§f§8§f
    private static final Pattern pattern2 = Pattern
            .compile("&x&\\p{XDigit}&\\p{XDigit}&\\p{XDigit}&\\p{XDigit}&\\p{XDigit}&\\p{XDigit}");


    /**
     * Converts §x§8§f§8§f§8§f to #8f8f8f
     *
     * @param message Message containing symbolized hex (§x§8§f§8§f§8§f)
     * @return returns converted message
     */
    public static String toNormal(String message) {
        message = message.replace("§", "&");
        return pattern2.matcher(message).replaceAll(match -> match.group()
                .replace("&", "")
                .replaceFirst("x", "#"));
    }

    /**
     * Converts #8f8f8f to §x§8§f§8§f§8§f
     *
     * @param message Message containing hex (#8f8f8f)
     * @return returns converted message
     */
    public static String toMineHex(String message) {
        String colored = pattern.matcher(message).replaceAll(match -> ChatColor.of(match.group()).toString());
        return ChatColor.translateAlternateColorCodes('&', colored);
    }
}

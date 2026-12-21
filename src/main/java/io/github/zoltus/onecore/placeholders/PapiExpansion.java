package io.github.zoltus.onecore.placeholders;

import io.github.zoltus.onecore.economy.OneEconomy;
import io.github.zoltus.onecore.utils.ChatUtils;
import me.clip.placeholderapi.expansion.PlaceholderExpansion;
import org.apache.commons.lang3.math.NumberUtils;
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;
import org.jetbrains.annotations.NotNull;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import static io.github.zoltus.onecore.data.configuration.yamls.Lang.SEEN_DATE_FORMAT;

public class PapiExpansion extends PlaceholderExpansion {

    @Override
    public @NotNull String getIdentifier() {
        return "onecore";
    }

    @Override
    public @NotNull String getAuthor() {
        return "Zoltus";
    }

    @Override
    public @NotNull String getVersion() {
        return "1.0.0";
    }

    public boolean persist() {
        return true; // This is required or else PlaceholderAPI will unregister the Expansion on reload
    }

    @Override
    public String onRequest(OfflinePlayer player, String params) {
        String[] split = params.split("_");
        String baltopName = "baltopname";
        String baltopBalance = "baltopbalance";
        String type = split[0];
        if (type.equals(baltopName) || type.equals(baltopBalance)) {
            //Defaults to baltop1
            int rank = split.length > 1 ? Math.max(NumberUtils.toInt(split[1]) - 1, 0) : 0;
            // Copy, baltop is sorted richest first and refreshed from another thread
            List<Map.Entry<UUID, Double>> top = new ArrayList<>(OneEconomy.getBalanceTop().entrySet());
            if (rank >= top.size()) {
                return type.equals(baltopName) ? "none" : "0.0";
            }
            Map.Entry<UUID, Double> entry = top.get(rank);
            if (type.equals(baltopName)) {
                String name = Bukkit.getOfflinePlayer(entry.getKey()).getName();
                return name == null ? "none" : name;
            }
            return ChatUtils.formatNumber(entry.getValue());
        } else if (type.equals("timeleft")) {
            long time = NumberUtils.toInt(split[1]);

            SimpleDateFormat dateFormat = new SimpleDateFormat(SEEN_DATE_FORMAT.get());
            String dateString = dateFormat.format(new Date(time));
           // SEEN_LAST_SEEN.send(sender, PLAYER_PH, oTarget.getName(), TIME_PH, dateString);

            return null;
        }
        return null;
    }
}

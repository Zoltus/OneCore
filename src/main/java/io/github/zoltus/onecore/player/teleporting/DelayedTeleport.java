package io.github.zoltus.onecore.player.teleporting;

import io.github.zoltus.onecore.OneCore;
import io.github.zoltus.onecore.data.configuration.yamls.Lang;
import io.github.zoltus.onecore.player.User;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.scheduler.BukkitTask;

import java.util.function.Supplier;

import static io.github.zoltus.onecore.data.configuration.PlaceHolder.*;
import static io.github.zoltus.onecore.data.configuration.yamls.Config.TELEPORT_DELAY;
import static io.github.zoltus.onecore.data.configuration.yamls.Lang.TP_STARTED;

public class DelayedTeleport {

    private static final OneCore plugin = OneCore.getPlugin();

    private final User user;
    //Read when the teleport happens, null cancels it
    private final Supplier<Location> destination;
    private final BukkitTask teleTask;

    public DelayedTeleport(User user, Supplier<Location> destination) {
        this.user = user;
        this.destination = destination;
        this.teleTask = start();
    }

    private BukkitTask start() {
        int delay = TELEPORT_DELAY.getInt();
        TP_STARTED.rb(SECONDS_PH, delay).send(user);
        return Bukkit.getScheduler().runTaskLater(plugin, () -> {
            Location loc = destination.get();
            //Checks if teleporter is still online.
            if (loc != null && user.isOnline()) {
                LocationUtils.teleportWMountSafeAsync(user.getPlayer(), loc);
            }
            user.setTeleport(null);
        }, 20L * delay);
    }

    public void cancel(Lang reason) {
        teleTask.cancel();
        if (reason != null) {
            reason.send(user);
            //Sets teleport to null so that the user can teleport again
            user.setTeleport(null);
        }
    }
}

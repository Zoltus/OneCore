package io.github.zoltus.onecore.listeners.tweaks;

import io.github.zoltus.onecore.data.configuration.yamls.Config;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerTeleportEvent;

public class TeleportVelocity implements Listener {
    /**
     * Stops taking Fall Damage when teleporting
     *
     * @param e Event
     */
    @EventHandler
    public void onTeleport(PlayerTeleportEvent e) {
        if (!Config.TELEPORT_VELOCITY_RESET.getBoolean()) {
            return;
        }
        Player p = e.getPlayer();
        PlayerTeleportEvent.TeleportCause cause = e.getCause();
        if ((cause == PlayerTeleportEvent.TeleportCause.PLUGIN
                || cause == PlayerTeleportEvent.TeleportCause.COMMAND)) {
            p.setVelocity(p.getVelocity().zero());
        }
    }
}

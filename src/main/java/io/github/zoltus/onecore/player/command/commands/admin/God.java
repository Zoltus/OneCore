package io.github.zoltus.onecore.player.command.commands.admin;

import dev.jorel.commandapi.arguments.Argument;
import io.github.zoltus.onecore.data.configuration.yamls.Commands;
import io.github.zoltus.onecore.player.User;
import io.github.zoltus.onecore.player.command.Command;
import io.github.zoltus.onecore.player.command.ICommand;
import io.github.zoltus.onecore.player.command.arguments.OfflinePlayerArgument;
import net.md_5.bungee.api.ChatMessageType;
import net.md_5.bungee.api.chat.TextComponent;
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitTask;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityCombustEvent;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.entity.FoodLevelChangeEvent;
import org.bukkit.event.entity.PotionSplashEvent;

import static io.github.zoltus.onecore.data.configuration.yamls.Lang.*;
import static io.github.zoltus.onecore.data.configuration.PlaceHolder.*;

public class God implements ICommand, Listener {

    private BukkitTask actionBarTask;

    @Override
    public void unregister() {
        if (actionBarTask != null) {
            actionBarTask.cancel();
        }
        ICommand.super.unregister();
    }
    @Override
    public void init() {
        //god <pelaaja>
        Argument<?> arg0 = new OfflinePlayerArgument()
                .withPermission(Commands.GOD_PERMISSION_OTHER.asPermission())
                .executes((sender, args) -> {
                    OfflinePlayer offP = (OfflinePlayer) args.get(0);
                    toggleGod(sender, User.of(offP));
                });
        //god
        new Command(Commands.GOD_LABEL)
                .withPermission(Commands.GOD_PERMISSION)
                .withAliases(Commands.GOD_ALIASES)
                .executesPlayer((p, args) -> {
                    toggleGod(p, User.of(p));
                }).then(arg0).override();

        //Refresh vanished players action bar every 2.5s same for godmode?
        //todo test pefomance? probs light anyways
        actionBarTask = Bukkit.getScheduler().runTaskTimerAsynchronously(plugin,
                () -> Bukkit.getOnlinePlayers().forEach(player -> {
                    User target = User.of(player);
                    if (target.isGod()) {
                        String actionbar = GOD_ACTION_BAR.get();
                        player.spigot().sendMessage(ChatMessageType.ACTION_BAR, new TextComponent(actionbar));
                    }
                }), 0, 50);
    }

    private void toggleGod(CommandSender sender, User target) {
        boolean result = !target.isGod();
        target.setGod(result);
        // Older versions used vanilla invulnerability for /god, clear it so it doesnt stay on
        if (!result && target.isOnline()) {
            target.getPlayer().setInvulnerable(false);
        }
        GOD_SELF.rb(MODE_PH, result).send(target);
        if (sender != target.getPlayer()) {
            GOD_OTHER.rb(PLAYER_PH, target.getName())
                    .rb(MODE_PH, result)
                    .send(sender);
        }
    }

    @EventHandler(priority = EventPriority.LOW, ignoreCancelled = true)
    public void onEntityDamage(EntityDamageEvent e) {
        if (e.getEntity() instanceof Player p && User.of(p).isGod()) {
            e.setCancelled(true);
        }
    }

    @EventHandler(priority = EventPriority.LOW, ignoreCancelled = true)
    public void onFoodLevelChange(final FoodLevelChangeEvent e) {
        if (e.getEntity() instanceof Player p && User.of(p).isGod()) {
            e.setCancelled(true);
        }
    }

    @EventHandler(priority = EventPriority.LOW, ignoreCancelled = true)
    public void onPotionSplashEvent(final PotionSplashEvent e) {
        for (final LivingEntity entity : e.getAffectedEntities()) {
            if (entity instanceof Player p && User.of(p).isGod()) {
                e.setIntensity(entity, 0d);
            }
        }
    }

    @EventHandler(priority = EventPriority.LOW, ignoreCancelled = true)
    public void onEntityCombust(final EntityCombustEvent e) {
        if (e.getEntity() instanceof Player p && User.of(p).isGod()) {
            e.setCancelled(true);
        }
    }
}


package io.github.zoltus.onecore.listeners.tweaks;

import io.github.zoltus.onecore.data.configuration.yamls.Config;
import org.bukkit.Bukkit;
import org.bukkit.World;
import org.bukkit.entity.AnimalTamer;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.entity.Projectile;
import org.bukkit.entity.Tameable;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityTargetLivingEntityEvent;
import org.bukkit.projectiles.ProjectileSource;

import java.util.UUID;

public class PetProtection implements Listener {

    /**
     * Stops tamed pets from attacking other players when pvp is off,
     * and stops players and their pets from hurting other players pets.
     */
    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onDamage(EntityDamageByEntityEvent e) {
        Entity victim = e.getEntity();
        Entity damager = e.getDamager();
        // Pet or its projectile hurting a player who isn't its owner
        UUID petOwner = petOwner(damager);
        if (petOwner == null && damager instanceof Projectile projectile
                && projectile.getShooter() instanceof Entity shooter) {
            petOwner = petOwner(shooter);
        }
        if (petOwner != null && victim instanceof Player player
                && !player.getUniqueId().equals(petOwner)
                && blockPetsAttackingPlayers(victim.getWorld())) {
            e.setCancelled(true);
            return;
        }
        // Player, their projectile or their pet hurting someone else's pet
        UUID victimOwner = petOwner(victim);
        if (victimOwner != null) {
            UUID attacker = responsiblePlayer(damager);
            if (attacker != null && !attacker.equals(victimOwner)
                    && blockHurtingPets(victim.getWorld(), attacker)) {
                e.setCancelled(true);
            }
        }
    }

    /**
     * Stops pets from targeting players/pets they wouldn't be allowed to hurt,
     * so they don't chase them around.
     */
    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onTarget(EntityTargetLivingEntityEvent e) {
        Entity target = e.getTarget();
        UUID owner = petOwner(e.getEntity());
        if (owner == null || target == null) {
            return;
        }
        if (target instanceof Player player) {
            if (!player.getUniqueId().equals(owner) && blockPetsAttackingPlayers(target.getWorld())) {
                e.setCancelled(true);
            }
            return;
        }
        UUID targetOwner = petOwner(target);
        if (targetOwner != null && !targetOwner.equals(owner)
                && blockHurtingPets(target.getWorld(), owner)) {
            e.setCancelled(true);
        }
    }

    private boolean blockPetsAttackingPlayers(World world) {
        return Config.PETS_NO_PLAYER_ATTACK_WITHOUT_PVP.getBoolean() && !world.getPVP();
    }

    private boolean blockHurtingPets(World world, UUID attacker) {
        if (!Config.PETS_PROTECT.getBoolean()) {
            return false;
        }
        if (Config.PETS_PROTECT_ONLY_WITHOUT_PVP.getBoolean() && world.getPVP()) {
            return false;
        }
        Player player = Bukkit.getPlayer(attacker);
        return player == null || !player.hasPermission(Config.PETS_PROTECT_BYPASS.asPermission());
    }

    /**
     * @return the owner of the entity if it's a tamed pet, otherwise null
     */
    private UUID petOwner(Entity entity) {
        if (entity instanceof Tameable tameable && tameable.isTamed()) {
            AnimalTamer owner = tameable.getOwner();
            return owner == null ? null : owner.getUniqueId();
        }
        return null;
    }

    /**
     * @return the player responsible for the damage: the player, the shooter of the projectile or the owner of the pet
     */
    private UUID responsiblePlayer(Entity damager) {
        if (damager instanceof Player player) {
            return player.getUniqueId();
        }
        if (damager instanceof Projectile projectile) {
            ProjectileSource shooter = projectile.getShooter();
            if (shooter instanceof Player player) {
                return player.getUniqueId();
            }
            if (shooter instanceof Entity entity) {
                return petOwner(entity);
            }
            return null;
        }
        return petOwner(damager);
    }
}

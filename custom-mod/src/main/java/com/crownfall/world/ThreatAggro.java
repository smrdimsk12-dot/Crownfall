package com.crownfall.world;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.event.entity.living.LivingDamageEvent;
import net.minecraftforge.event.entity.living.ShieldBlockEvent;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.eventbus.api.SubscribeEvent;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.WeakHashMap;

/**
 * Threat-based aggro for hostile mobs (playtest feedback 2026-12-04: a mob stayed locked on whoever hit it first,
 * so a second player could hit it from behind for free). Every hostile mob keeps a small threat table:
 * damage dealt to it adds threat, blocking its hits with a shield adds threat (so tanks hold aggro), and threat
 * fades over time. When another player's threat clearly beats the current target's, the mob turns to them,
 * at most once every {@link #SWITCH_COOLDOWN} ticks so it doesn't spin. Bosses keep their own target rules
 * otherwise; they only re-check their target when it becomes invalid, so this sits on top of them.
 */
public final class ThreatAggro {
    /** Threat a challenger needs over the current target's, as a ratio. */
    static final double SWITCH_RATIO = 1.25;
    static final int SWITCH_COOLDOWN = 60;
    /** Threat kept per second (halves in ~14 s). */
    static final double DECAY_PER_SECOND = 0.95;
    static final double BLOCK_THREAT = 1.0;

    private static final Map<Mob, Table> TABLES = new WeakHashMap<>();

    static final class Table {
        final Map<UUID, Double> threat = new HashMap<>();
        long lastUpdate;
        long lastSwitch = -SWITCH_COOLDOWN;

        void decay(long now) {
            if (now <= lastUpdate) return;
            double f = Math.pow(DECAY_PER_SECOND, (now - lastUpdate) / 20.0);
            threat.replaceAll((k, v) -> v * f);
            threat.values().removeIf(v -> v < 0.05);
            lastUpdate = now;
        }

        double get(UUID id) { return threat.getOrDefault(id, 0.0); }
    }

    private static boolean applies(LivingEntity e) {
        return e instanceof Mob && e instanceof Enemy && !e.level().isClientSide && e.isAlive();
    }

    private static boolean validPlayer(Player p) {
        return p.isAlive() && !p.isCreative() && !p.isSpectator();
    }

    /** Adds threat and maybe switches the mob's target. Public for GameTests. */
    public static void addThreat(Mob mob, Player player, double amount) {
        if (amount <= 0 || !validPlayer(player)) return;
        long now = mob.level().getGameTime();
        Table t = TABLES.computeIfAbsent(mob, m -> new Table());
        t.decay(now);
        double mine = t.threat.merge(player.getUUID(), amount, Double::sum);
        LivingEntity current = mob.getTarget();
        if (current == player || !(current instanceof Player cur) || !validPlayer(cur)) return;
        if (now - t.lastSwitch < SWITCH_COOLDOWN) return;
        if (mine > t.get(cur.getUUID()) * SWITCH_RATIO) {
            double range = mob.getAttributeValue(net.minecraft.world.entity.ai.attributes.Attributes.FOLLOW_RANGE);
            if (mob.distanceToSqr(player) > range * range) return;
            mob.setTarget(player);
            t.lastSwitch = now;
        }
    }

    @SubscribeEvent(priority = EventPriority.LOWEST)
    public void onDamage(LivingDamageEvent event) {
        if (!applies(event.getEntity())) return;
        if (event.getSource().getEntity() instanceof Player p) addThreat((Mob) event.getEntity(), p, event.getAmount());
    }

    @SubscribeEvent(priority = EventPriority.LOWEST)
    public void onShieldBlock(ShieldBlockEvent event) {
        if (event.isCanceled() || !(event.getEntity() instanceof Player p)) return;
        if (event.getDamageSource().getEntity() instanceof LivingEntity attacker && applies(attacker)) {
            addThreat((Mob) attacker, p, Math.max(BLOCK_THREAT, event.getBlockedDamage()));
        }
    }
}

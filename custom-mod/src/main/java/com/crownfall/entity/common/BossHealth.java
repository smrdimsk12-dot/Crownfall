package com.crownfall.entity.common;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.Attributes;

/**
 * Bosses own their health: only the party-size scaling (base value) may change it. Other mods in the pack
 * (Auto Leveling, Improved Mobs) add max-health modifiers to every mob when it spawns and don't heal it,
 * which made 0.5.0-alpha.1 bosses start their fight at ~15% health (KI-M36). Called when a fresh fight
 * starts: strip outside modifiers and heal to full.
 */
public final class BossHealth {
    private BossHealth() {}

    public static void freshStart(LivingEntity boss) {
        AttributeInstance max = boss.getAttribute(Attributes.MAX_HEALTH);
        if (max != null) max.removeModifiers();
        boss.setHealth(boss.getMaxHealth());
    }
}

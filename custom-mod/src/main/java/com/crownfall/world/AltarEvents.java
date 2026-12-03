package com.crownfall.world;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

/** Tells a boss altar its boss died (so it unseals the door and places the reward chest). */
public final class AltarEvents {
    @SubscribeEvent
    public void onDeath(LivingDeathEvent event) {
        LivingEntity e = event.getEntity();
        if (!(e.level() instanceof ServerLevel level) || !e.getPersistentData().contains(BossAltarBlockEntity.BOSS_TAG)) return;
        BlockPos pos = BlockPos.of(e.getPersistentData().getLong(BossAltarBlockEntity.BOSS_TAG));
        BlockEntity be = level.getBlockEntity(pos);
        if (be instanceof BossAltarBlockEntity altar && e.getUUID().equals(altar.currentBoss())) altar.onBossDied(level);
    }
}

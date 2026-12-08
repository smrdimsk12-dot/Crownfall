package com.crownfall.world;

import com.crownfall.Crownfall;
import com.crownfall.config.CrownfallConfig;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.level.saveddata.SavedData;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.ModList;

/**
 * Mob levels also grow with how much the players have fought (marko 2026-12-05): every N hostile kills by players
 * (server-wide) adds one level to Auto Leveling's global level bonus, through its own "/autoleveling level add" command.
 * Distance from spawn and days (0.2 levels per day, leveling_settings datapack) still apply on top.
 */
public final class KillScaling {
    public static final class Data extends SavedData {
        public long kills;
        public static Data load(CompoundTag t) { Data d = new Data(); d.kills = t.getLong("kills"); return d; }
        @Override public CompoundTag save(CompoundTag t) { t.putLong("kills", kills); return t; }
    }

    public static Data data(MinecraftServer server) {
        return server.overworld().getDataStorage().computeIfAbsent(Data::load, Data::new, "crownfall_kill_scaling");
    }

    /** True if this kill counts: a hostile mob killed by a real player. Public for GameTests. */
    public static boolean counts(LivingEntity dead, net.minecraft.world.damagesource.DamageSource src) {
        if (!(src.getEntity() instanceof ServerPlayer p) || p.isCreative() || p.isSpectator()) return false;
        return dead instanceof Enemy || dead.getType().getCategory() == MobCategory.MONSTER;
    }

    @SubscribeEvent
    public void onDeath(LivingDeathEvent event) {
        LivingEntity dead = event.getEntity();
        if (dead.level().isClientSide || !counts(dead, event.getSource())) return;
        int per = CrownfallConfig.COMMON.killsPerGlobalLevel.get();
        if (per <= 0 || !ModList.get().isLoaded("autoleveling") || EarlyScaling.inGrace(dead.level())) return;
        MinecraftServer server = dead.getServer();
        if (server == null) return;
        Data d = data(server);
        d.kills++;
        d.setDirty();
        if (d.kills % per == 0) {
            server.getCommands().performPrefixedCommand(
                    server.createCommandSourceStack().withSuppressedOutput().withPermission(4), "autoleveling level add 1");
            Crownfall.LOGGER.info("Kill scaling: {} hostile kills, global mob level bonus +1", d.kills);
        }
    }
}

package com.crownfall.world;

import com.crownfall.Crownfall;
import com.crownfall.config.CrownfallConfig;
import net.minecraft.ChatFormatting;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.EntityJoinLevelEvent;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.ModList;

import java.lang.reflect.Method;

/**
 * Overworld mob levels with a gentle start (marko 2026-12-08): every mob is level 1 for the first
 * {@code graceDays} in-game days, then distance scaling fades in over {@code rampDays} days, and days passed add
 * {@code overworldLevelsPerDay} each. So a player 10,000 blocks out on day 5 still meets level 1 mobs, and the far
 * lands only get hard once the realm has lived a while. Players get a warning when they walk into a much harder band.
 *
 * <p>Auto Leveling picks a level when a mob joins the world and keeps it in the mob's persistent data ("LEVEL").
 * This runs after it (lowest priority), replaces that level once, and has Auto Leveling re-apply its attribute
 * bonuses (it removes its old modifier first and heals to full). Other dimensions keep their tier levels.
 */
public final class EarlyScaling {
    private static final String DONE = "crownfall_early_lvl";
    private static final String BAND = "crownfall_far_band";
    private static final String GRACE_TOLD = "crownfall_grace_told";
    private static Method applyBonuses;
    private static Method globalGet;
    private static Method globalBonus;
    private static boolean reflectionFailed;

    /** In-game day, counted from 0 (the first day). */
    public static long day(Level level) {
        MinecraftServer server = level.getServer();
        Level ow = server != null ? server.overworld() : level;
        return ow.getDayTime() / 24000L;
    }

    /** How far distance scaling has faded in, 0..1. */
    public static double ramp(long day) {
        int grace = CrownfallConfig.COMMON.graceDays.get();
        int ramp = CrownfallConfig.COMMON.rampDays.get();
        if (day < grace) return 0;
        if (ramp <= 0) return 1;
        return Math.min(1.0, (day - grace + 1) / (double) ramp);
    }

    /** Level from distance and days, before the random and kill bonuses. Public for GameTests. */
    public static int baseLevel(long day, double distance) {
        int grace = CrownfallConfig.COMMON.graceDays.get();
        if (day < grace) return 1;
        double r = ramp(day);
        double lv = 1 + distance * CrownfallConfig.COMMON.overworldLevelsPerBlock.get() * r
                + (day - grace) * CrownfallConfig.COMMON.overworldLevelsPerDay.get();
        return (int) Math.min(CrownfallConfig.COMMON.overworldMaxLevel.get(), Math.floor(lv));
    }

    /** True while every overworld mob is level 1. */
    public static boolean inGrace(Level level) {
        return day(level) < CrownfallConfig.COMMON.graceDays.get();
    }

    @SubscribeEvent(priority = EventPriority.LOWEST)
    public void onJoin(EntityJoinLevelEvent event) {
        if (!(event.getEntity() instanceof LivingEntity mob) || mob instanceof Player) return;
        if (!(event.getLevel() instanceof ServerLevel level) || level.dimension() != Level.OVERWORLD) return;
        CompoundTag data = mob.getPersistentData();
        if (!data.contains("LEVEL") || data.getBoolean(DONE)) return;
        data.putBoolean(DONE, true);
        long day = day(level);
        double dist = Math.sqrt(mob.blockPosition().distSqr(level.getSharedSpawnPos()));
        int lv = baseLevel(day, dist);
        if (day >= CrownfallConfig.COMMON.graceDays.get()) {
            int rand = (int) Math.round(3 * ramp(day));
            if (rand > 0) lv += mob.getRandom().nextInt(rand + 1);
            lv = Math.min(lv, CrownfallConfig.COMMON.overworldMaxLevel.get());
            lv += globalBonus(level.getServer());
        }
        // Auto Leveling keeps the level minus 1 in LEVEL (starting level 1 = 0) and adds bonuses per point
        int old = data.getInt("LEVEL");
        int target = Math.max(0, lv - 1);
        if (old == target) return;
        data.putInt("LEVEL", target);
        reapply(mob);
    }

    /** Auto Leveling's global (kill scaling) bonus, or 0. */
    private static int globalBonus(MinecraftServer server) {
        if (server == null || !reflect()) return 0;
        try {
            return (int) globalBonus.invoke(globalGet.invoke(null, server));
        } catch (ReflectiveOperationException e) {
            return 0;
        }
    }

    private static void reapply(LivingEntity mob) {
        if (!reflect()) return;
        try {
            applyBonuses.invoke(null, mob);
        } catch (ReflectiveOperationException e) {
            Crownfall.LOGGER.warn("Early scaling: could not re-apply Auto Leveling bonuses", e);
        }
    }

    private static boolean reflect() {
        if (applyBonuses != null) return true;
        if (reflectionFailed || !ModList.get().isLoaded("autoleveling")) return false;
        try {
            Class<?> events = Class.forName("daripher.autoleveling.event.MobsLevelingEvents");
            applyBonuses = events.getDeclaredMethod("applyAttributeBonuses", LivingEntity.class);
            applyBonuses.setAccessible(true);
            Class<?> global = Class.forName("daripher.autoleveling.saveddata.GlobalLevelingData");
            globalGet = global.getMethod("get", MinecraftServer.class);
            globalBonus = global.getMethod("getLevelBonus");
            return true;
        } catch (ReflectiveOperationException e) {
            reflectionFailed = true;
            applyBonuses = null;
            Crownfall.LOGGER.warn("Early scaling: Auto Leveling internals not found; mob levels left to Auto Leveling", e);
            return false;
        }
    }

    /** Warnings: the grace ending, and walking into a much harder band (every 5 levels from level 10). */
    @SubscribeEvent
    public void onPlayerTick(TickEvent.PlayerTickEvent event) {
        if (event.phase != TickEvent.Phase.END || !(event.player instanceof ServerPlayer p) || p.tickCount % 40 != 0) return;
        if (!CrownfallConfig.COMMON.farWarnings.get() || p.level().dimension() != Level.OVERWORLD) return;
        CompoundTag data = p.getPersistentData();
        long day = day(p.level());
        int grace = CrownfallConfig.COMMON.graceDays.get();
        if (day >= grace && grace > 0 && !data.getBoolean(GRACE_TOLD)) {
            data.putBoolean(GRACE_TOLD, true);
            p.sendSystemMessage(Component.translatable("message.crownfall.scaling.grace_over").withStyle(ChatFormatting.GOLD));
        }
        double dist = Math.sqrt(p.blockPosition().distSqr(p.serverLevel().getSharedSpawnPos()));
        int lv = baseLevel(day, dist);
        int band = lv < 10 ? 0 : lv / 5;
        int last = data.getInt(BAND);
        if (band > last) {
            p.displayClientMessage(Component.translatable("message.crownfall.scaling.far", band * 5).withStyle(ChatFormatting.RED), true);
            p.sendSystemMessage(Component.translatable("message.crownfall.scaling.far", band * 5).withStyle(ChatFormatting.RED));
        } else if (day < grace && dist > 3000 && !data.getBoolean("crownfall_grace_far")) {
            data.putBoolean("crownfall_grace_far", true);
            p.sendSystemMessage(Component.translatable("message.crownfall.scaling.grace_far", grace).withStyle(ChatFormatting.YELLOW));
        }
        if (band != last) data.putInt(BAND, band);
    }
}

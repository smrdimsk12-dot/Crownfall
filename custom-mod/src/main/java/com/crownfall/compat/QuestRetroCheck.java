package com.crownfall.compat;

import com.crownfall.Crownfall;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.stats.Stats;
import net.minecraft.world.entity.EntityType;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.registries.ForgeRegistries;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Collection;
import java.util.List;

/**
 * Quests whose goal the player already reached before the quest unlocked complete as soon as it unlocks
 * (marko 2026-12-04: "no reward till it's unlocked, but when it unlocks make it complete").
 * FTB Quests already re-checks advancement and stat tasks every few ticks, but kill tasks only count kills
 * made while the quest is open, and non-consuming item tasks only look at the inventory when it changes.
 * Every 2 seconds, for each open (startable, unfinished) task of those two kinds, this fills kill tasks from
 * the vanilla "mobs killed" statistic (best online team member) and re-submits item tasks.
 * Tasks stuck at full progress (finished while their quest was locked) are completed too.
 * FTB Quests is an optional dependency, so everything goes through reflection and switches itself off on error.
 */
public final class QuestRetroCheck {
    private static final int INTERVAL = 40;
    private boolean broken;
    private boolean ready;
    private Field fileInstance, killEntity;
    private Class<?> killTaskClass, itemTaskClass;
    private Method getAllTasks, getOrCreateTeamData, getQuest, canStartTasks, isCompleted, getProgress,
            setProgress, getMaxProgress, consumesResources, submitTask, getOnlineMembers;

    private void init() throws ReflectiveOperationException {
        Class<?> file = Class.forName("dev.ftb.mods.ftbquests.quest.ServerQuestFile");
        Class<?> base = Class.forName("dev.ftb.mods.ftbquests.quest.BaseQuestFile");
        Class<?> task = Class.forName("dev.ftb.mods.ftbquests.quest.task.Task");
        Class<?> team = Class.forName("dev.ftb.mods.ftbquests.quest.TeamData");
        Class<?> quest = Class.forName("dev.ftb.mods.ftbquests.quest.Quest");
        Class<?> qobj = Class.forName("dev.ftb.mods.ftbquests.quest.QuestObject");
        killTaskClass = Class.forName("dev.ftb.mods.ftbquests.quest.task.KillTask");
        itemTaskClass = Class.forName("dev.ftb.mods.ftbquests.quest.task.ItemTask");
        fileInstance = file.getField("INSTANCE");
        killEntity = killTaskClass.getDeclaredField("entity");
        killEntity.setAccessible(true);
        getAllTasks = base.getMethod("getAllTasks");
        getOrCreateTeamData = base.getMethod("getOrCreateTeamData", net.minecraft.world.entity.Entity.class);
        getQuest = task.getMethod("getQuest");
        canStartTasks = team.getMethod("canStartTasks", quest);
        isCompleted = team.getMethod("isCompleted", qobj);
        getProgress = team.getMethod("getProgress", task);
        setProgress = team.getMethod("setProgress", task, long.class);
        getMaxProgress = task.getMethod("getMaxProgress");
        consumesResources = task.getMethod("consumesResources");
        submitTask = task.getMethod("submitTask", team, ServerPlayer.class);
        getOnlineMembers = team.getMethod("getOnlineMembers");
    }

    @SubscribeEvent
    public void onPlayerTick(TickEvent.PlayerTickEvent event) {
        if (broken || event.phase != TickEvent.Phase.END || !(event.player instanceof ServerPlayer player)) return;
        if ((player.tickCount + player.getId()) % INTERVAL != 0) return;
        try {
            if (!ready) { init(); ready = true; }
            check(player);
        } catch (ClassNotFoundException e) {
            broken = true; // FTB Quests not installed
        } catch (Throwable t) {
            broken = true;
            Crownfall.LOGGER.warn("Quest retro-check disabled: {}", t.toString());
        }
    }

    private void check(ServerPlayer player) throws ReflectiveOperationException {
        Object file = fileInstance.get(null);
        if (file == null) return;
        Object team = getOrCreateTeamData.invoke(file, player);
        if (team == null) return;
        for (Object task : (List<?>) getAllTasks.invoke(file)) {
            if ((boolean) isCompleted.invoke(team, task)) continue;
            if (!(boolean) canStartTasks.invoke(team, getQuest.invoke(task))) continue;
            // A task that reached full progress while its quest was still locked is never marked done by FTB Quests
            // (setProgress only completes it when the dependencies are done, and later updates see no change).
            // marko 2026-12-06: "The Cursed Order" sat at 10/10 for good. Re-set it so it completes now.
            long full = (long) getMaxProgress.invoke(task);
            if (full > 0 && (long) getProgress.invoke(team, task) >= full) {
                setProgress.invoke(team, task, 0L);
                setProgress.invoke(team, task, full);
                continue;
            }
            boolean kill = killTaskClass.isInstance(task);
            boolean item = !kill && itemTaskClass.isInstance(task) && !(boolean) consumesResources.invoke(task);
            if (!kill && !item) continue;
            if (item) {
                submitTask.invoke(task, team, player);
            } else {
                Object id = killEntity.get(task);
                if (!(id instanceof ResourceLocation rl)) continue;
                EntityType<?> type = ForgeRegistries.ENTITY_TYPES.getValue(rl);
                if (type == null) continue;
                long best = 0;
                for (Object m : (Collection<?>) getOnlineMembers.invoke(team)) {
                    if (m instanceof ServerPlayer sp) best = Math.max(best, sp.getStats().getValue(Stats.ENTITY_KILLED.get(type)));
                }
                long max = (long) getMaxProgress.invoke(task);
                long cur = (long) getProgress.invoke(team, task);
                if (Math.min(best, max) > cur) setProgress.invoke(team, task, Math.min(best, max));
            }
        }
    }
}

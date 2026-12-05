package com.crownfall.world;

import com.crownfall.Crownfall;
import com.crownfall.registry.ModEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.StructureTags;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.saveddata.SavedData;
import net.minecraft.world.level.storage.ServerLevelData;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.event.level.LevelEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

/**
 * Story start (design bible: "You wake in a burned village... Ser Aldric"). Playtest 2026-12-04: a village was
 * near spawn but easy to miss, and nothing pointed at Aldric. On world creation the overworld spawn moves to the
 * nearest village (within {@link #SEARCH_CHUNKS} chunks), and the first time a player joins, Ser Aldric is placed
 * at the world spawn. Older worlds get Aldric at their spawn on the next join. If no village is found, the
 * vanilla spawn stays.
 */
public final class StartVillage {
    static final int SEARCH_CHUNKS = 64;

    @SubscribeEvent
    public void onCreateSpawn(LevelEvent.CreateSpawnPosition event) {
        if (!(event.getLevel() instanceof ServerLevel level) || level.dimension() != Level.OVERWORLD) return;
        try {
            BlockPos village = level.findNearestMapStructure(StructureTags.VILLAGE, BlockPos.ZERO, SEARCH_CHUNKS, false);
            if (village == null) {
                Crownfall.LOGGER.info("Crownfall start: no village within {} chunks of 0,0; vanilla spawn kept", SEARCH_CHUNKS);
                return;
            }
            level.getChunk(village); // generate it so the surface is known
            BlockPos spawn = level.getHeightmapPos(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, village);
            ServerLevelData data = event.getSettings();
            data.setSpawn(spawn, 0.0f);
            event.setCanceled(true);
            Crownfall.LOGGER.info("Crownfall start: world spawn set to the village at {}", spawn.toShortString());
        } catch (RuntimeException e) {
            Crownfall.LOGGER.warn("Crownfall start: village search failed, vanilla spawn kept: {}", e.toString());
        }
    }

    @SubscribeEvent
    public void onLogin(PlayerEvent.PlayerLoggedInEvent event) {
        if (!(event.getEntity() instanceof ServerPlayer player)) return;
        ServerLevel overworld = player.server.overworld();
        State state = overworld.getDataStorage().computeIfAbsent(State::load, State::new, "crownfall_start");
        if (state.aldricPlaced) return;
        BlockPos spawn = overworld.getSharedSpawnPos();
        BlockPos at = overworld.getHeightmapPos(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, spawn.offset(2, 0, 2));
        Entity aldric = ModEntities.SER_ALDRIC.get().spawn(overworld, at, MobSpawnType.EVENT);
        if (aldric != null) {
            state.aldricPlaced = true;
            state.setDirty();
            Crownfall.LOGGER.info("Crownfall start: Ser Aldric placed at {}", at.toShortString());
        }
    }

    static final class State extends SavedData {
        boolean aldricPlaced;

        static State load(CompoundTag tag) {
            State s = new State();
            s.aldricPlaced = tag.getBoolean("AldricPlaced");
            return s;
        }

        @Override
        public CompoundTag save(CompoundTag tag) {
            tag.putBoolean("AldricPlaced", aldricPlaced);
            return tag;
        }
    }
}

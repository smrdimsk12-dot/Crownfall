package com.crownfall.entity.npc;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.level.Level;

import java.util.Set;

/**
 * Princess Elowen's spirit (elowen.md): a scene character made of light. She forms out of light when she
 * spawns ({@code appear}), then stands and rocks on her heels; right-click and she waves and speaks. The
 * ending scene drives her with {@link #setScene} ({@code run_to}, {@code hug}, {@code fade}). Draft lines.
 */
public class ElowenEntity extends NpcEntity {
    public static final int LINES = 5;
    private static final Set<String> LOOPS = Set.of("idle", "run_to");

    public ElowenEntity(EntityType<? extends PathfinderMob> type, Level level) {
        super(type, level, "elowen");
        setScene("appear", 60);
    }

    @Override public int lineCount() { return LINES; }
    @Override protected boolean wanders() { return false; }
    @Override protected String talkAnimation() { return "wave"; }
    @Override protected boolean sceneLoops(String scene) { return LOOPS.contains(scene); }
}

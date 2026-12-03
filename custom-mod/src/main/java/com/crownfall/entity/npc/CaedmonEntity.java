package com.crownfall.entity.npc;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.level.Level;

/**
 * Caedmon the Kind (the soft-light man inside the Hollow Emperor, hollow-emperor.md §5.3): an old, tired,
 * kind man made of light who holds his daughter at the end. His model has only {@code appear}, {@code embrace}
 * and {@code fade}; he stands in the last frame of {@code appear} until a scene says otherwise. Draft lines.
 */
public class CaedmonEntity extends NpcEntity {
    public static final int LINES = 5;

    public CaedmonEntity(EntityType<? extends PathfinderMob> type, Level level) {
        super(type, level, "caedmon");
        setScene("appear", 0);
    }

    @Override public int lineCount() { return LINES; }
    @Override protected boolean wanders() { return false; }
    @Override protected String talkAnimation() { return null; }
    @Override protected software.bernie.geckolib.core.animation.RawAnimation baseAnimation(boolean moving) { return anim("appear", false); }
}

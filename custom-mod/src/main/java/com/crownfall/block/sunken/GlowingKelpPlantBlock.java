package com.crownfall.block.sunken;

import com.crownfall.registry.SunkenBlocks;
import net.minecraft.world.level.block.GrowingPlantHeadBlock;
import net.minecraft.world.level.block.KelpPlantBlock;

/** The middle of a glowing kelp strand. */
public class GlowingKelpPlantBlock extends KelpPlantBlock {
    public GlowingKelpPlantBlock(Properties props) {
        super(props);
    }

    @Override protected GrowingPlantHeadBlock getHeadBlock() { return SunkenBlocks.GLOWING_KELP.get(); }
}

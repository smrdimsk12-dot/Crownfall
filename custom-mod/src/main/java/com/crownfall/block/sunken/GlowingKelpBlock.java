package com.crownfall.block.sunken;

import com.crownfall.registry.SunkenBlocks;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.KelpBlock;

/** The growing top of a glowing kelp strand: vanilla kelp, but its body is our glowing kelp plant. */
public class GlowingKelpBlock extends KelpBlock {
    public GlowingKelpBlock(Properties props) {
        super(props);
    }

    @Override protected Block getBodyBlock() { return SunkenBlocks.GLOWING_KELP_PLANT.get(); }
}

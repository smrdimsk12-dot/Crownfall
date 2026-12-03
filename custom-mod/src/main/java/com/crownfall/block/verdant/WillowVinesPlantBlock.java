package com.crownfall.block.verdant;

import com.crownfall.registry.VerdantBlocks;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.GrowingPlantBodyBlock;
import net.minecraft.world.level.block.GrowingPlantHeadBlock;
import net.minecraft.world.phys.shapes.VoxelShape;

/** The middle of a willow vine. */
public class WillowVinesPlantBlock extends GrowingPlantBodyBlock {
    private static final VoxelShape SHAPE = Block.box(1, 0, 1, 15, 16, 15);

    public WillowVinesPlantBlock(Properties props) {
        super(props, Direction.DOWN, SHAPE, false);
    }

    @Override protected GrowingPlantHeadBlock getHeadBlock() { return VerdantBlocks.WILLOW_VINES.get(); }
}

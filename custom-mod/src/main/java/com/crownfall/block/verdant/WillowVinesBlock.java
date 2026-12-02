package com.crownfall.block.verdant;

import com.crownfall.registry.VerdantBlocks;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.GrowingPlantHeadBlock;
import net.minecraft.world.level.block.NetherVines;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.VoxelShape;

/** The growing end of a willow vine: hangs down from leaves or stone like weeping vines. */
public class WillowVinesBlock extends GrowingPlantHeadBlock {
    private static final VoxelShape SHAPE = Block.box(4, 9, 4, 12, 16, 12);

    public WillowVinesBlock(Properties props) {
        super(props, Direction.DOWN, SHAPE, false, 0.1);
    }

    @Override protected int getBlocksToGrowWhenBonemealed(RandomSource random) { return NetherVines.getBlocksToGrowWhenBonemealed(random); }
    @Override protected boolean canGrowInto(BlockState state) { return NetherVines.isValidGrowthState(state); }
    @Override protected Block getBodyBlock() { return VerdantBlocks.WILLOW_VINES_PLANT.get(); }
}

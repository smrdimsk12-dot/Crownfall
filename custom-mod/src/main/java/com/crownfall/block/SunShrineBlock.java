package com.crownfall.block;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;

/**
 * The Oath shrine of the Church of the Sun: 2 blocks tall (the model reaches y 32), cursed texture
 * until the cathedral is cleansed. Taking an Oath here comes with the Oath system (Phase 4/5).
 */
public class SunShrineBlock extends PropBlock {
    public static final BooleanProperty CURSED = BooleanProperty.create("cursed");

    public SunShrineBlock(Properties properties) {
        super(properties, 1, 0, 1, 15, 24, 15); // collision 1.5 tall, like a fence, so nobody stands inside the sun disc
        registerDefaultState(defaultBlockState().setValue(CURSED, false));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(CURSED);
    }
}

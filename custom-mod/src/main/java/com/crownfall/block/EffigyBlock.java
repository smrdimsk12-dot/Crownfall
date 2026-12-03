package com.crownfall.block;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BedPart;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import org.jetbrains.annotations.Nullable;

/**
 * The knight's effigy: a stone tomb two blocks long, placed and broken like a bed. FACING points
 * from the foot to the head; the head half is where the player clicked.
 */
public class EffigyBlock extends PropBlock {
    public static final EnumProperty<BedPart> PART = BlockStateProperties.BED_PART;

    public EffigyBlock(Properties properties) {
        super(properties, 0, 0, 0, 16, 12, 16);
        registerDefaultState(defaultBlockState().setValue(PART, BedPart.HEAD));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(PART);
    }

    private static Direction towardOther(BlockState state) {
        Direction facing = state.getValue(FACING);
        return state.getValue(PART) == BedPart.HEAD ? facing.getOpposite() : facing;
    }

    @Nullable
    @Override
    public BlockState getStateForPlacement(BlockPlaceContext ctx) {
        Direction facing = ctx.getHorizontalDirection(); // the head lies away from the player
        BlockPos foot = ctx.getClickedPos().relative(facing.getOpposite());
        if (!ctx.getLevel().getBlockState(foot).canBeReplaced(ctx)) return null;
        return defaultBlockState().setValue(FACING, facing).setValue(PART, BedPart.HEAD);
    }

    @Override
    public void setPlacedBy(Level level, BlockPos pos, BlockState state, @Nullable LivingEntity placer, ItemStack stack) {
        super.setPlacedBy(level, pos, state, placer, stack);
        if (!level.isClientSide) {
            level.setBlock(pos.relative(towardOther(state)), state.setValue(PART, BedPart.FOOT), Block.UPDATE_ALL);
        }
    }

    @Override
    public BlockState updateShape(BlockState state, Direction dir, BlockState neighbor, LevelAccessor level, BlockPos pos, BlockPos neighborPos) {
        if (dir == towardOther(state) && !(neighbor.is(this) && neighbor.getValue(PART) != state.getValue(PART))) {
            return Blocks.AIR.defaultBlockState();
        }
        return super.updateShape(state, dir, neighbor, level, pos, neighborPos);
    }

    @Override
    public void playerWillDestroy(Level level, BlockPos pos, BlockState state, Player player) {
        // Only the head half drops the item (see the loot table), so creative breaking the foot doesn't duplicate it.
        super.playerWillDestroy(level, pos, state, player);
    }
}

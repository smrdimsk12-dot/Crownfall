package com.crownfall.world;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.PushReaction;

import javax.annotation.Nullable;

/**
 * Invisible, non-solid marker block put where a structure's {@code spawn:<boss>} marker was.  Its block entity
 * spawns the boss when a player comes within {@link BossAltarBlockEntity#TRIGGER_RANGE} blocks and no boss is alive.
 */
public final class BossAltarBlock extends BaseEntityBlock {
    public BossAltarBlock() {
        super(BlockBehaviour.Properties.of().noCollission().noOcclusion().strength(-1.0f, 3600000.0f).noLootTable()
                .pushReaction(PushReaction.IGNORE));
    }

    @Override
    public RenderShape getRenderShape(BlockState state) { return RenderShape.INVISIBLE; }

    @Nullable
    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) { return new BossAltarBlockEntity(pos, state); }

    @Nullable
    @Override
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> type) {
        if (level.isClientSide || type != WorldgenRegistries.BOSS_ALTAR_BE.get()) return null;
        return (lvl, pos, st, be) -> BossAltarBlockEntity.serverTick(lvl, pos, st, (BossAltarBlockEntity) be);
    }
}

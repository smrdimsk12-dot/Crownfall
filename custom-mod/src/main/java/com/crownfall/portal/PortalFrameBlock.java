package com.crownfall.portal;

import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;

/** The carved frame of a dimension portal: use the previous tier's key item on it to light the opening. */
public class PortalFrameBlock extends Block {
    private final PortalType type;

    public PortalFrameBlock(Properties props, PortalType type) {
        super(props);
        this.type = type;
    }

    public PortalType type() {
        return type;
    }

    @Override
    public InteractionResult use(BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit) {
        ItemStack held = player.getItemInHand(hand);
        if (!type.isKey(held)) {
            if (held.isEmpty() && hand == InteractionHand.MAIN_HAND && !level.isClientSide) {
                player.displayClientMessage(Component.translatable("message.crownfall.portal.mark", Component.translatable("item.crownfall." + type.keyItem.getPath())), true);
            }
            return InteractionResult.PASS;
        }
        if (level.isClientSide) return InteractionResult.SUCCESS;
        if (!type.carriesAll(player)) {
            player.displayClientMessage(Component.translatable("message.crownfall.portal.incomplete"), true);
            return InteractionResult.CONSUME;
        }
        PortalShape.Opening opening = PortalShape.find(level, pos, this);
        if (opening == null) {
            player.displayClientMessage(Component.translatable("message.crownfall.portal.no_opening"), true);
            return InteractionResult.CONSUME;
        }
        PortalShape.light(level, opening, type.portal.get());
        level.playSound(null, pos, SoundEvents.END_PORTAL_SPAWN, SoundSource.BLOCKS, 0.6f, 1.4f);
        return InteractionResult.CONSUME;
    }
}

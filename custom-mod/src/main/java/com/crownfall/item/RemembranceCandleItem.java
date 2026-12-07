package com.crownfall.item;

import com.crownfall.world.BossAltarBlockEntity;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;

import javax.annotation.Nullable;
import java.util.List;

/**
 * Lit on the altar of a boss that has already been beaten, it calls that boss back as an Echo (Ascension rematch,
 * design bible §2.2). Each player climbs the ranks per boss: Remembered, Haunting, Undying.
 */
public class RemembranceCandleItem extends Item {
    public RemembranceCandleItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult useOn(UseOnContext ctx) {
        Level level = ctx.getLevel();
        if (!(level.getBlockEntity(ctx.getClickedPos()) instanceof BossAltarBlockEntity altar)) return InteractionResult.PASS;
        if (!(level instanceof ServerLevel server) || ctx.getPlayer() == null) return InteractionResult.SUCCESS;
        Component answer = altar.startEcho(server, ctx.getPlayer());
        ctx.getPlayer().displayClientMessage(answer, true);
        if (altar.isEchoRunning() && !ctx.getPlayer().getAbilities().instabuild) ctx.getItemInHand().shrink(1);
        return InteractionResult.CONSUME;
    }

    @Override
    public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> tooltip, TooltipFlag flag) {
        tooltip.add(Component.translatable("item.crownfall.remembrance_candle.desc").withStyle(ChatFormatting.GRAY, ChatFormatting.ITALIC));
        tooltip.add(Component.translatable("item.crownfall.remembrance_candle.hint").withStyle(ChatFormatting.DARK_GRAY));
    }
}

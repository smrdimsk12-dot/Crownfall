package com.crownfall.item;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

import java.util.List;

/**
 * Key items and Keepsakes (design-bible.md rule 2). Right-click reads the memory in chat; the
 * Patchouli Chronicle page replaces this in Phase 8.
 */
public class StoryItem extends Item {
    private final String key;
    private final int memoryLines;

    public StoryItem(Properties properties, String key, int memoryLines) {
        super(properties.stacksTo(1).rarity(Rarity.UNCOMMON).fireResistant());
        this.key = key;
        this.memoryLines = memoryLines;
    }

    @Override
    public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> tooltip, TooltipFlag flag) {
        tooltip.add(Component.translatable(key + ".desc").withStyle(ChatFormatting.GRAY, ChatFormatting.ITALIC));
        if (memoryLines > 0) tooltip.add(Component.translatable("item.crownfall.read_hint").withStyle(ChatFormatting.DARK_GRAY));
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (memoryLines <= 0) return InteractionResultHolder.pass(stack);
        if (!level.isClientSide) {
            player.sendSystemMessage(Component.translatable(key + ".title").withStyle(ChatFormatting.GOLD));
            for (int i = 1; i <= memoryLines; i++) {
                player.sendSystemMessage(Component.translatable(key + ".memory." + i).withStyle(ChatFormatting.GRAY, ChatFormatting.ITALIC));
            }
        }
        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide);
    }
}

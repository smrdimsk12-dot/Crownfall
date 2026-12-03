package com.crownfall.item;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

import java.util.List;

/** A plain stackable item with a one-line description (coins, scrolls, crates, Ascension cores): the system behind it comes later. */
public class FlavourItem extends Item {
    private final String key;

    public FlavourItem(Properties properties, String key) {
        super(properties);
        this.key = key;
    }

    @Override
    public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> tooltip, TooltipFlag flag) {
        tooltip.add(Component.translatable(key + ".desc").withStyle(ChatFormatting.GRAY, ChatFormatting.ITALIC));
    }
}

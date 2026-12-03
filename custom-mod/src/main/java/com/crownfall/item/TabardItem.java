package com.crownfall.item;

import com.crownfall.Crownfall;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;
import top.theillusivec4.curios.api.SlotContext;
import top.theillusivec4.curios.api.type.capability.ICurioItem;

import java.util.List;

/**
 * A class tabard (races-and-classes.md §4): a cloth layer over any armor, worn in the Curios "body" slot.
 * Drawn by client.TabardCurioRenderer from textures/models/armor/tabard_&lt;class&gt;.png (body area of layer 1).
 */
public class TabardItem extends Item implements ICurioItem {
    private final String classId;

    public TabardItem(Properties properties, String classId) {
        super(properties.stacksTo(1));
        this.classId = classId;
    }

    public ResourceLocation texture() {
        return ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, "textures/models/armor/tabard_" + classId + ".png");
    }

    @Override
    public boolean canEquipFromUse(SlotContext slot, ItemStack stack) {
        return true;
    }

    @Override
    public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> tooltip, TooltipFlag flag) {
        tooltip.add(Component.translatable("item.crownfall.tabard.desc").withStyle(ChatFormatting.GRAY, ChatFormatting.ITALIC));
    }
}

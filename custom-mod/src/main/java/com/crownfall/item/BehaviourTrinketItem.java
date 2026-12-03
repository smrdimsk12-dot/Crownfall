package com.crownfall.item;

import net.minecraft.world.item.ItemStack;
import top.theillusivec4.curios.api.SlotContext;

import java.util.function.BiConsumer;

/** A trinket that does something every tick it is worn (the effect itself lives in the given handler). */
public class BehaviourTrinketItem extends TrinketItem {
    private final BiConsumer<SlotContext, ItemStack> onTick;
    private final BiConsumer<SlotContext, ItemStack> onUnequip;

    public BehaviourTrinketItem(Properties properties, String tooltipKey, BiConsumer<SlotContext, ItemStack> onTick,
                                BiConsumer<SlotContext, ItemStack> onUnequip, Bonus... bonuses) {
        super(properties, tooltipKey, bonuses);
        this.onTick = onTick;
        this.onUnequip = onUnequip;
    }

    @Override
    public void curioTick(SlotContext slot, ItemStack stack) {
        if (!slot.entity().level().isClientSide) onTick.accept(slot, stack);
    }

    @Override
    public void onUnequip(SlotContext slot, ItemStack newStack, ItemStack stack) {
        if (!slot.entity().level().isClientSide) onUnequip.accept(slot, stack);
    }
}

package com.crownfall.item;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import top.theillusivec4.curios.api.CuriosApi;

/** Small helpers for trinkets whose effects live in game events instead of attributes. */
public final class Trinkets {
    private Trinkets() {}

    /** True if the entity wears this trinket in any Curios slot. */
    public static boolean wears(LivingEntity entity, Item item) {
        return CuriosApi.getCuriosInventory(entity).map(h -> h.isEquipped(item)).orElse(false);
    }
}

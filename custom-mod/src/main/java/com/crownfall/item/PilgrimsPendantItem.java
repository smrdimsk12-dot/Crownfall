package com.crownfall.item;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import top.theillusivec4.curios.api.SlotContext;

/** Necklace: heals 1 HP every 4 s once you haven't been hurt for 10 s. */
public class PilgrimsPendantItem extends TrinketItem {
    public static final int OUT_OF_COMBAT_TICKS = 200;
    public static final int HEAL_INTERVAL = 80;

    public PilgrimsPendantItem(Properties properties) {
        super(properties, "item.crownfall.pilgrims_pendant.desc");
    }

    @Override
    public void curioTick(SlotContext slot, ItemStack stack) {
        LivingEntity wearer = slot.entity();
        if (wearer.level().isClientSide || wearer.tickCount % HEAL_INTERVAL != 0) return;
        if (wearer.getHealth() >= wearer.getMaxHealth() || wearer.isDeadOrDying()) return;
        int sinceHurt = wearer.tickCount - wearer.getLastHurtByMobTimestamp();
        if (wearer.getLastHurtByMobTimestamp() > 0 && sinceHurt < OUT_OF_COMBAT_TICKS) return;
        if (wearer.hurtTime > 0) return;
        wearer.heal(1.0f);
    }
}

package com.crownfall.item;

import com.crownfall.registry.ModItems;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SwordItem;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.event.entity.living.ShieldBlockEvent;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import top.theillusivec4.curios.api.SlotContext;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.WeakHashMap;

/**
 * Trinket effects that aren't plain attributes (t2-trinkets.md). Registered on the Forge bus.
 * Numbers are in docs/balance/trinkets.csv.
 */
public final class TrinketEffects {
    /** Sun Medallion: health restored when you block a hit with a shield, at most once a second. */
    public static final float SUN_MEDALLION_HEAL = 1.0f;
    /** Knight's Sword Belt: extra damage with swords. */
    public static final float SWORD_BELT_BONUS = 0.05f;
    /** Prayer Beads: harmful effects last this share of their normal time. */
    public static final double PRAYER_BEADS_DURATION = 0.7;
    /** Knight's Pennon: mount speed bonus. */
    public static final double PENNON_MOUNT_SPEED = 0.10;
    /** Vigil Ring: extra parry window (ticks) against Crownfall bosses. */
    public static final int VIGIL_RING_PARRY_TICKS = 4;

    private static final UUID PENNON_MODIFIER = UUID.fromString("6c1b0a52-63e3-4c55-9a52-3f3f2d1a7e11");
    private static final Set<MobEffectInstance> SHORTENED = Collections.newSetFromMap(new WeakHashMap<>());

    @SubscribeEvent
    public void onShieldBlock(ShieldBlockEvent event) {
        LivingEntity e = event.getEntity();
        if (e.level().isClientSide || event.getBlockedDamage() <= 0) return;
        if (!Trinkets.wears(e, ModItems.SUN_MEDALLION.get())) return;
        long now = e.level().getGameTime();
        long last = e.getPersistentData().getLong("crownfall_sun_medallion");
        if (now - last < 20) return;
        e.getPersistentData().putLong("crownfall_sun_medallion", now);
        e.heal(SUN_MEDALLION_HEAL);
    }

    @SubscribeEvent(priority = EventPriority.HIGH)
    public void onHurt(LivingHurtEvent event) {
        if (!(event.getSource().getDirectEntity() instanceof Player p)) return;
        ItemStack hand = p.getMainHandItem();
        if (hand.getItem() instanceof SwordItem && Trinkets.wears(p, ModItems.KNIGHTS_SWORD_BELT.get())) {
            event.setAmount(event.getAmount() * (1 + SWORD_BELT_BONUS));
        }
    }

    /** Prayer Beads tick: shorten each harmful effect once, when it first shows up. */
    public static void prayerBeadsTick(SlotContext slot, ItemStack stack) {
        LivingEntity e = slot.entity();
        if (e.tickCount % 5 != 0) return;
        List<MobEffectInstance> replace = new ArrayList<>();
        for (MobEffectInstance inst : e.getActiveEffects()) {
            if (inst.getEffect().getCategory() == MobEffectCategory.HARMFUL && !inst.isInfiniteDuration()
                    && inst.getDuration() > 40 && !SHORTENED.contains(inst)) {
                replace.add(inst);
            }
        }
        for (MobEffectInstance inst : replace) {
            MobEffectInstance shorter = new MobEffectInstance(inst.getEffect(), (int) (inst.getDuration() * PRAYER_BEADS_DURATION),
                    inst.getAmplifier(), inst.isAmbient(), inst.isVisible(), inst.showIcon());
            SHORTENED.add(shorter);
            e.removeEffect(inst.getEffect());
            e.addEffect(shorter);
        }
    }

    /** Knight's Pennon tick: the mount you ride is a little faster. */
    public static void pennonTick(SlotContext slot, ItemStack stack) {
        LivingEntity rider = slot.entity();
        Entity vehicle = rider.getVehicle();
        if (vehicle instanceof LivingEntity mount) {
            AttributeInstance speed = mount.getAttribute(Attributes.MOVEMENT_SPEED);
            if (speed != null && speed.getModifier(PENNON_MODIFIER) == null) {
                speed.addTransientModifier(new AttributeModifier(PENNON_MODIFIER, "crownfall knight's pennon", PENNON_MOUNT_SPEED,
                        AttributeModifier.Operation.MULTIPLY_TOTAL));
            }
            rider.getPersistentData().putInt("crownfall_pennon_mount", mount.getId());
        } else {
            pennonUnequip(slot, stack);
        }
    }

    /** Takes the Pennon's bonus off the last mount (dismounted or unequipped). */
    public static void pennonUnequip(SlotContext slot, ItemStack stack) {
        LivingEntity rider = slot.entity();
        if (!rider.getPersistentData().contains("crownfall_pennon_mount")) return;
        Entity last = rider.level().getEntity(rider.getPersistentData().getInt("crownfall_pennon_mount"));
        rider.getPersistentData().remove("crownfall_pennon_mount");
        if (last instanceof LivingEntity mount && mount.getAttribute(Attributes.MOVEMENT_SPEED) != null) {
            mount.getAttribute(Attributes.MOVEMENT_SPEED).removeModifier(PENNON_MODIFIER);
        }
    }

    public static void none(SlotContext slot, ItemStack stack) {}
}

package com.crownfall.item;

import com.crownfall.registry.EndgameItems;
import net.minecraft.core.NonNullList;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.entity.EntityTeleportEvent;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.event.entity.living.LivingKnockBackEvent;
import net.minecraftforge.event.entity.living.MobEffectEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.registries.ForgeRegistries;
import top.theillusivec4.curios.api.SlotContext;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.WeakHashMap;

/** The T7 and T8 trinket effects (t7-t8-trinkets.md). Registered on the Forge bus; numbers are in docs/balance/trinkets.csv. */
public final class EndgameEffects {
    /** Shard Rosary: +5 % damage for each different element you hit in the last 10 s. */
    public static final float ROSARY_PER_ELEMENT = 0.05f;
    public static final int ROSARY_WINDOW = 200;
    public static final String[] ELEMENTS = {"wood", "fire", "water", "stone", "sky"};
    /** Agnes' Thimble: potions you drink last 25 % longer. */
    public static final double THIMBLE_LONGER = 1.25;
    /** Eternium Band: armor and toughness for each grade of Ascension core you carry. */
    public static final double BAND_ARMOR_PER_GRADE = 1.0;
    public static final double BAND_TOUGHNESS_PER_GRADE = 0.5;
    /** Elowen's Ribbon: Regeneration after the respawn. */
    public static final int RIBBON_REGEN_TICKS = 200;
    private static final String RIBBON_FLAG = "crownfall_ribbon_pending";
    private static final UUID BAND_ARMOR = UUID.fromString("5d1c0b7a-2f4e-4a63-9c8d-1e2f3a4b5c6d");
    private static final UUID BAND_TOUGH = UUID.fromString("5d1c0b7a-2f4e-4a63-9c8d-1e2f3a4b5c6e");
    private static final Set<MobEffectInstance> LENGTHENED = Collections.newSetFromMap(new WeakHashMap<>());

    public static void none(SlotContext slot, ItemStack stack) {}

    // ---------------------------------------------------------------- Shard Rosary

    /** Which of the five shard elements a hit counts as (draft: from the weapon family and the damage type). */
    public static int element(DamageSource source, Player attacker, LivingEntity target) {
        String weapon = ForgeRegistries.ITEMS.getKey(attacker.getMainHandItem().getItem()).getPath();
        if (source.is(DamageTypeTags.IS_FIRE) || target.isOnFire() || weapon.contains("ember") || weapon.contains("forgefather")) return 1;
        if (weapon.contains("wildwood") || weapon.contains("thorn")) return 0;
        if (attacker.isInWaterOrRain() || target.isInWater() || weapon.contains("tide") || weapon.contains("trident")) return 2;
        if (source.is(DamageTypeTags.IS_LIGHTNING) || source.is(DamageTypeTags.IS_PROJECTILE) || weapon.contains("storm")) return 4;
        return 3;
    }

    /** Records the hit's element on the player and returns the damage multiplier. */
    public static float rosaryMultiplier(Player p, int element) {
        long now = p.level().getGameTime();
        var data = p.getPersistentData();
        data.putLong("crownfall_rosary_" + ELEMENTS[element], now);
        int distinct = 0;
        for (String e : ELEMENTS) {
            if (data.contains("crownfall_rosary_" + e) && now - data.getLong("crownfall_rosary_" + e) <= ROSARY_WINDOW) distinct++;
        }
        return 1 + ROSARY_PER_ELEMENT * distinct;
    }

    @SubscribeEvent
    public void onRosaryHit(LivingHurtEvent event) {
        if (!(event.getSource().getEntity() instanceof Player p) || p.level().isClientSide) return;
        if (!Trinkets.wears(p, EndgameItems.SHARD_ROSARY.get())) return;
        event.setAmount(event.getAmount() * rosaryMultiplier(p, element(event.getSource(), p, event.getEntity())));
    }

    // ---------------------------------------------------------------- Herald's Seal

    /** Ender pearls cost no damage (they never cost hunger in this pack). */
    @SubscribeEvent
    public void onPearl(EntityTeleportEvent.EnderPearl event) {
        if (Trinkets.wears(event.getPlayer(), EndgameItems.HERALDS_SEAL.get())) event.setAttackDamage(0);
    }

    // ---------------------------------------------------------------- Agnes' Thimble

    public static void thimbleTick(SlotContext slot, ItemStack stack) {
        LivingEntity e = slot.entity();
        if (e.tickCount % 5 != 0) return;
        List<MobEffectInstance> replace = new ArrayList<>();
        for (MobEffectInstance inst : e.getActiveEffects()) {
            if (inst.getEffect().getCategory() == MobEffectCategory.BENEFICIAL && !inst.isInfiniteDuration()
                    && inst.getDuration() > 40 && !LENGTHENED.contains(inst)) replace.add(inst);
        }
        for (MobEffectInstance inst : replace) {
            MobEffectInstance longer = new MobEffectInstance(inst.getEffect(), (int) (inst.getDuration() * THIMBLE_LONGER),
                    inst.getAmplifier(), inst.isAmbient(), inst.isVisible(), inst.showIcon());
            LENGTHENED.add(longer);
            e.removeEffect(inst.getEffect());
            e.addEffect(longer);
        }
    }

    // ---------------------------------------------------------------- Eternium Band

    /** How many different grades of Ascension core (1-5) are in the inventory. */
    public static int coreGrades(Player p) {
        int grades = 0;
        for (var core : EndgameItems.ASCENSION_CORES) {
            if (p.getInventory().countItem(core.get()) > 0) grades++;
        }
        return grades;
    }

    public static void bandTick(SlotContext slot, ItemStack stack) {
        if (!(slot.entity() instanceof Player p) || p.tickCount % 20 != 0) return;
        int grades = coreGrades(p);
        apply(p.getAttribute(Attributes.ARMOR), BAND_ARMOR, grades * BAND_ARMOR_PER_GRADE);
        apply(p.getAttribute(Attributes.ARMOR_TOUGHNESS), BAND_TOUGH, grades * BAND_TOUGHNESS_PER_GRADE);
    }

    public static void bandUnequip(SlotContext slot, ItemStack stack) {
        LivingEntity e = slot.entity();
        apply(e.getAttribute(Attributes.ARMOR), BAND_ARMOR, 0);
        apply(e.getAttribute(Attributes.ARMOR_TOUGHNESS), BAND_TOUGH, 0);
    }

    private static void apply(AttributeInstance attribute, UUID id, double amount) {
        if (attribute == null) return;
        AttributeModifier old = attribute.getModifier(id);
        if (old != null && old.getAmount() == amount) return;
        attribute.removeModifier(id);
        if (amount != 0) attribute.addTransientModifier(new AttributeModifier(id, "crownfall eternium band", amount, AttributeModifier.Operation.ADDITION));
    }

    // ---------------------------------------------------------------- Eclipse Pendant

    /** Darkness and blindness can't touch you. */
    @SubscribeEvent
    public void onEffectApplicable(MobEffectEvent.Applicable event) {
        var effect = event.getEffectInstance().getEffect();
        if ((effect == MobEffects.BLINDNESS || effect == MobEffects.DARKNESS) && Trinkets.wears(event.getEntity(), EndgameItems.ECLIPSE_PENDANT.get())) {
            event.setResult(Event.Result.DENY);
        }
    }

    // ---------------------------------------------------------------- Elowen's Ribbon

    @SubscribeEvent
    public void onDeath(LivingDeathEvent event) {
        if (event.getEntity() instanceof Player p && !p.level().isClientSide && Trinkets.wears(p, EndgameItems.ELOWENS_RIBBON.get())) {
            p.getPersistentData().putBoolean(RIBBON_FLAG, true);
        }
    }

    @SubscribeEvent
    public void onClone(PlayerEvent.Clone event) {
        if (event.isWasDeath() && event.getOriginal().getPersistentData().getBoolean(RIBBON_FLAG)) {
            event.getEntity().getPersistentData().putBoolean(RIBBON_FLAG, true);
        }
    }

    @SubscribeEvent
    public void onRespawn(PlayerEvent.PlayerRespawnEvent event) {
        Player p = event.getEntity();
        if (p.level().isClientSide || !p.getPersistentData().getBoolean(RIBBON_FLAG)) return;
        p.getPersistentData().remove(RIBBON_FLAG);
        p.setHealth(p.getMaxHealth());
        p.addEffect(new MobEffectInstance(MobEffects.REGENERATION, RIBBON_REGEN_TICKS, 1));
    }

    // ---------------------------------------------------------------- Colossus Heartstone

    /** Standing still: no knockback at all. */
    @SubscribeEvent
    public void onKnockback(LivingKnockBackEvent event) {
        if (!(event.getEntity() instanceof Player p) || !Trinkets.wears(p, EndgameItems.COLOSSUS_HEARTSTONE.get())) return;
        if (Math.abs(p.getX() - p.xo) + Math.abs(p.getZ() - p.zo) < 0.01) event.setCanceled(true);
    }
}

package com.crownfall.item;

import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.item.ArrowItem;
import net.minecraft.world.item.BowItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.Level;

/**
 * Squire's Steel shortbow: draws fully in {@link #FULL_DRAW_TICKS} ticks (vanilla bow: 20) but
 * hits a little softer ({@link #DAMAGE_MULTIPLIER}). Same DPS band as the T1 melee line.
 */
public class ShortbowItem extends BowItem {
    public static final int FULL_DRAW_TICKS = 14;
    public static final double DAMAGE_MULTIPLIER = 0.9;

    private final int drawTicks;
    private final double damageMultiplier;
    private final float velocity;

    public ShortbowItem(Properties properties) {
        this(properties, FULL_DRAW_TICKS, DAMAGE_MULTIPLIER, 2.7f);
    }

    /** Any Crownfall bow: full draw in drawTicks, arrow damage x damageMultiplier, launch speed velocity (vanilla 3.0). */
    public ShortbowItem(Properties properties, int drawTicks, double damageMultiplier, float velocity) {
        super(properties);
        this.drawTicks = drawTicks;
        this.damageMultiplier = damageMultiplier;
        this.velocity = velocity;
    }

    public int drawTicks() { return drawTicks; }

    public static float shortbowPower(int ticks) {
        return power(ticks, FULL_DRAW_TICKS);
    }

    public static float power(int ticks, int drawTicks) {
        float f = ticks / (float) drawTicks;
        f = (f * f + f * 2.0F) / 3.0F;
        return Math.min(f, 1.0F);
    }

    @Override
    public void releaseUsing(ItemStack bow, Level level, LivingEntity shooter, int timeLeft) {
        if (!(shooter instanceof Player player)) return;
        boolean infinite = player.getAbilities().instabuild || EnchantmentHelper.getItemEnchantmentLevel(Enchantments.INFINITY_ARROWS, bow) > 0;
        ItemStack ammo = player.getProjectile(bow);
        int charge = getUseDuration(bow) - timeLeft;
        charge = net.minecraftforge.event.ForgeEventFactory.onArrowLoose(bow, level, player, charge, !ammo.isEmpty() || infinite);
        if (charge < 0) return;
        if (ammo.isEmpty() && !infinite) return;
        if (ammo.isEmpty()) ammo = new ItemStack(Items.ARROW);

        float power = power(charge, drawTicks);
        if (power < 0.1) return;
        boolean noPickup = player.getAbilities().instabuild || (ammo.getItem() instanceof ArrowItem arrowItem && arrowItem.isInfinite(ammo, bow, player));
        if (!level.isClientSide) {
            ArrowItem arrowItem = (ArrowItem) (ammo.getItem() instanceof ArrowItem ? ammo.getItem() : Items.ARROW);
            AbstractArrow arrow = arrowItem.createArrow(level, ammo, player);
            arrow = customArrow(arrow);
            arrow.shootFromRotation(player, player.getXRot(), player.getYRot(), 0.0F, power * velocity, 1.0F);
            arrow.setBaseDamage(arrow.getBaseDamage() * damageMultiplier);
            if (power == 1.0F) arrow.setCritArrow(true);
            int powerLvl = EnchantmentHelper.getItemEnchantmentLevel(Enchantments.POWER_ARROWS, bow);
            if (powerLvl > 0) arrow.setBaseDamage(arrow.getBaseDamage() + powerLvl * 0.5D + 0.5D);
            int punch = EnchantmentHelper.getItemEnchantmentLevel(Enchantments.PUNCH_ARROWS, bow);
            if (punch > 0) arrow.setKnockback(punch);
            if (EnchantmentHelper.getItemEnchantmentLevel(Enchantments.FLAMING_ARROWS, bow) > 0) arrow.setSecondsOnFire(100);
            bow.hurtAndBreak(1, player, p -> p.broadcastBreakEvent(player.getUsedItemHand()));
            if (noPickup || player.getAbilities().instabuild && (ammo.is(Items.SPECTRAL_ARROW) || ammo.is(Items.TIPPED_ARROW))) {
                arrow.pickup = AbstractArrow.Pickup.CREATIVE_ONLY;
            }
            level.addFreshEntity(arrow);
        }
        level.playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.ARROW_SHOOT, SoundSource.PLAYERS,
                1.0F, 1.0F / (level.getRandom().nextFloat() * 0.4F + 1.2F) + power * 0.5F);
        if (!noPickup && !player.getAbilities().instabuild) {
            ammo.shrink(1);
            if (ammo.isEmpty()) player.getInventory().removeItem(ammo);
        }
        player.awardStat(Stats.ITEM_USED.get(this));
    }

    @Override
    public int getDefaultProjectileRange() {
        return 13;
    }
}

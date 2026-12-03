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

    /** Leafsong Ring: bows draw this much faster. */
    public static final double LEAFSONG_DRAW_BONUS = 0.10;
    /** Twilight Band: movement speed in forests. */
    public static final double TWILIGHT_FOREST_SPEED = 0.05;
    /** Starbloom Pendant and Heartwood Seed: 1 health every this many ticks. */
    public static final int STARBLOOM_REGEN_TICKS = 100;
    public static final int HEARTWOOD_REGEN_TICKS = 60;
    /** Ranger's Quiver Belt: chance an arrow comes back to the quiver. */
    public static final float QUIVER_SAVE_CHANCE = 0.10f;
    /** Glowcap Lantern Charm: light level of the glow around you. */
    public static final int LANTERN_LIGHT = 10;
    /** Thornmother's Embrace: health restored per hit. */
    public static final float EMBRACE_HEAL = 1.0f;
    public static final int HAMMER_FIRE_SECONDS = 4;
    public static final float EMBER_AMULET_BONUS = 0.10f;
    public static final int FORGEHEART_TICKS = 100, FORGEHEART_COOLDOWN = 600;
    public static final float COGWORK_SPEED = 0.10f;
    public static final float BEARD_CLASP_CHANCE = 0.08f;
    public static final float SMITHS_APRON_SAVE = 0.15f;
    /** Paladin's Vow: health given to you and every player within VOW_RADIUS when you kill an undead. */
    public static final float VOW_HEAL = 2.0f;
    public static final double VOW_RADIUS = 8.0;
    /** Sunlit Censer: undead within this radius are slowed. */
    public static final double CENSER_RADIUS = 6.0;
    /** Pearl of Breath: air is lost this much slower underwater (1 in 2 ticks given back). */
    public static final int PEARL_EVERY = 2;
    /** Rope-Knot Belt: knockback taken in water is multiplied by this. */
    public static final float ROPE_BELT_KNOCKBACK = 0.5f;
    /** Lightbringer: undead take this multiplier and burn. Whisper: hits from behind take this multiplier. */
    public static final float LIGHTBRINGER_UNDEAD = 1.5f;
    /** King's Grave Coin: the undead leave you be until you strike one; then they remember you for this long. */
    public static final int GRAVE_COIN_GRUDGE_TICKS = 600;
    /** Hound Tag: night vision while the light where you stand is below this. */
    public static final int HOUND_TAG_DARK = 5;
    private static final String GRAVE_COIN_GRUDGE = "crownfall_grave_coin_grudge";
    public static final float WHISPER_BACKSTAB = 1.5f;

    private static final UUID TWILIGHT_MODIFIER = UUID.fromString("0f2d6a8e-3b1c-4e7a-9d5f-7a1b2c3d4e5f");
    private static final String LANTERN_POS = "crownfall_lantern_pos";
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
        // Thornmother's Embrace drinks a little life from what it cuts.
        if (hand.is(ModItems.THORNMOTHERS_EMBRACE.get())) p.heal(EMBRACE_HEAL);
        // The Forgefather's Hammer sets what it hits alight.
        if (hand.is(ModItems.FORGEFATHERS_HAMMER.get())) event.getEntity().setSecondsOnFire(HAMMER_FIRE_SECONDS);
        // Ember Amulet: +10 % damage while you burn.
        if (p.isOnFire() && Trinkets.wears(p, ModItems.EMBER_AMULET.get())) event.setAmount(event.getAmount() * (1 + EMBER_AMULET_BONUS));
    }

    /** Forgeheart Signet: fire resistance for 5 s after you take fire damage (30 s cooldown). */
    @SubscribeEvent
    public void onFireHurt(LivingHurtEvent event) {
        if (!(event.getEntity() instanceof Player p) || p.level().isClientSide) return;
        if (!event.getSource().is(net.minecraft.tags.DamageTypeTags.IS_FIRE)) return;
        if (!Trinkets.wears(p, ModItems.FORGEHEART_SIGNET.get()) || p.getCooldowns().isOnCooldown(ModItems.FORGEHEART_SIGNET.get())) return;
        p.addEffect(new MobEffectInstance(net.minecraft.world.effect.MobEffects.FIRE_RESISTANCE, FORGEHEART_TICKS, 0, false, true));
        p.getCooldowns().addCooldown(ModItems.FORGEHEART_SIGNET.get(), FORGEHEART_COOLDOWN);
    }

    /** Cogwork Charm: +10 % mining speed. */
    @SubscribeEvent
    public void onBreakSpeed(net.minecraftforge.event.entity.player.PlayerEvent.BreakSpeed event) {
        if (Trinkets.wears(event.getEntity(), ModItems.COGWORK_CHARM.get())) event.setNewSpeed(event.getNewSpeed() * (1 + COGWORK_SPEED));
    }

    /** Beard Clasp: a small chance of double ore. Smith's Apron: tools wear 15 % slower. */
    @SubscribeEvent
    public void onBlockBreak(net.minecraftforge.event.level.BlockEvent.BreakEvent event) {
        Player p = event.getPlayer();
        if (!(event.getLevel() instanceof net.minecraft.server.level.ServerLevel level) || p.isCreative()) return;
        var state = event.getState();
        if (state.is(net.minecraftforge.common.Tags.Blocks.ORES) && Trinkets.wears(p, ModItems.BEARD_CLASP.get())
                && p.getRandom().nextFloat() < BEARD_CLASP_CHANCE && p.getMainHandItem().isCorrectToolForDrops(state)) {
            for (ItemStack drop : net.minecraft.world.level.block.Block.getDrops(state, level, event.getPos(), level.getBlockEntity(event.getPos()), p, p.getMainHandItem())) {
                net.minecraft.world.level.block.Block.popResource(level, event.getPos(), drop);
            }
        }
        sparedWear(p);
    }

    @SubscribeEvent
    public void onAttack(net.minecraftforge.event.entity.player.AttackEntityEvent event) {
        if (!event.getEntity().level().isClientSide) sparedWear(event.getEntity());
    }

    /** Smith's Apron: 15 % of the time the hit or dig costs the tool nothing (the point of wear is given back). */
    private static void sparedWear(Player p) {
        ItemStack tool = p.getMainHandItem();
        if (!tool.isDamageableItem() || !tool.isDamaged() || !Trinkets.wears(p, ModItems.SMITHS_APRON_BELT.get())) return;
        if (p.getRandom().nextFloat() < SMITHS_APRON_SAVE) tool.setDamageValue(tool.getDamageValue() - 1);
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

    // ------------------------------------------------------------------ T3 (elven)

    /** Leafsong Ring: a bow released after N ticks counts as N x 1.1. */
    @SubscribeEvent
    public void onArrowLoose(net.minecraftforge.event.entity.player.ArrowLooseEvent event) {
        if (event.hasAmmo() && Trinkets.wears(event.getEntity(), ModItems.LEAFSONG_RING.get())) {
            event.setCharge((int) Math.round(event.getCharge() * (1 + LEAFSONG_DRAW_BONUS)));
        }
    }

    /** Ranger's Quiver Belt: 10 % of fired arrows go straight back to the quiver (the shot one can't be picked up). */
    @SubscribeEvent
    public void onArrowJoin(net.minecraftforge.event.entity.EntityJoinLevelEvent event) {
        if (event.getLevel().isClientSide || event.loadedFromDisk()) return;
        if (!(event.getEntity() instanceof net.minecraft.world.entity.projectile.AbstractArrow arrow)) return;
        if (arrow.pickup != net.minecraft.world.entity.projectile.AbstractArrow.Pickup.ALLOWED) return;
        if (!(arrow.getOwner() instanceof Player p) || arrow.tickCount > 0) return;
        if (!Trinkets.wears(p, ModItems.RANGERS_QUIVER_BELT.get()) || p.getRandom().nextFloat() >= QUIVER_SAVE_CHANCE) return;
        ItemStack back;
        if (arrow instanceof net.minecraft.world.entity.projectile.SpectralArrow) back = new ItemStack(net.minecraft.world.item.Items.SPECTRAL_ARROW);
        else if (arrow instanceof net.minecraft.world.entity.projectile.Arrow a && a.getColor() == -1) back = new ItemStack(net.minecraft.world.item.Items.ARROW);
        else return; // tipped and modded arrows aren't refunded
        arrow.pickup = net.minecraft.world.entity.projectile.AbstractArrow.Pickup.CREATIVE_ONLY;
        if (!p.getInventory().add(back)) p.drop(back, false);
    }

    /** Twilight Band: +5 % movement speed while in a forest biome. */
    public static void twilightBandTick(SlotContext slot, ItemStack stack) {
        LivingEntity e = slot.entity();
        if (e.tickCount % 20 != 0) return;
        AttributeInstance speed = e.getAttribute(Attributes.MOVEMENT_SPEED);
        if (speed == null) return;
        boolean forest = e.level().getBiome(e.blockPosition()).is(net.minecraft.tags.BiomeTags.IS_FOREST);
        boolean has = speed.getModifier(TWILIGHT_MODIFIER) != null;
        if (forest && !has) {
            speed.addTransientModifier(new AttributeModifier(TWILIGHT_MODIFIER, "crownfall twilight band", TWILIGHT_FOREST_SPEED,
                    AttributeModifier.Operation.MULTIPLY_BASE));
        } else if (!forest && has) {
            speed.removeModifier(TWILIGHT_MODIFIER);
        }
    }

    public static void twilightBandUnequip(SlotContext slot, ItemStack stack) {
        AttributeInstance speed = slot.entity().getAttribute(Attributes.MOVEMENT_SPEED);
        if (speed != null) speed.removeModifier(TWILIGHT_MODIFIER);
    }

    /** Starbloom Pendant: 1 health every 5 s at night. */
    public static void starbloomTick(SlotContext slot, ItemStack stack) {
        LivingEntity e = slot.entity();
        if (e.tickCount % STARBLOOM_REGEN_TICKS == 0 && !e.level().isDay() && e.getHealth() < e.getMaxHealth()) e.heal(1.0f);
    }

    /** Heartwood Seed: 1 health every 3 s while standing on grass or moss. */
    public static void heartwoodTick(SlotContext slot, ItemStack stack) {
        LivingEntity e = slot.entity();
        if (e.tickCount % HEARTWOOD_REGEN_TICKS != 0 || e.getHealth() >= e.getMaxHealth() || !e.onGround()) return;
        var below = e.level().getBlockState(e.getOnPos());
        if (below.is(net.minecraft.world.level.block.Blocks.GRASS_BLOCK) || below.is(net.minecraft.world.level.block.Blocks.MOSS_BLOCK)
                || below.is(com.crownfall.registry.VerdantBlocks.GLOWCAP_MOSS.get())) {
            e.heal(1.0f);
        }
    }

    /**
     * Glowcap Lantern Charm: keeps an invisible light block (level 10) in the air at your head, moving it as
     * you walk. Only fills air, and takes the old light away first.
     */
    public static void lanternTick(SlotContext slot, ItemStack stack) {
        LivingEntity e = slot.entity();
        if (e.tickCount % 5 != 0) return;
        net.minecraft.core.BlockPos at = e.blockPosition().above();
        var data = e.getPersistentData();
        if (data.contains(LANTERN_POS)) {
            net.minecraft.core.BlockPos old = net.minecraft.core.BlockPos.of(data.getLong(LANTERN_POS));
            if (old.equals(at) && e.level().getBlockState(at).is(net.minecraft.world.level.block.Blocks.LIGHT)) return;
            clearLantern(e);
        }
        if (e.isSpectator() || !e.level().getBlockState(at).isAir()) return;
        e.level().setBlock(at, net.minecraft.world.level.block.Blocks.LIGHT.defaultBlockState()
                .setValue(net.minecraft.world.level.block.LightBlock.LEVEL, LANTERN_LIGHT), 3);
        data.putLong(LANTERN_POS, at.asLong());
    }

    public static void lanternUnequip(SlotContext slot, ItemStack stack) {
        clearLantern(slot.entity());
    }

    /** Removes the lantern's light block (also called when a player logs out or changes dimension). */
    public static void clearLantern(LivingEntity e) {
        var data = e.getPersistentData();
        if (!data.contains(LANTERN_POS)) return;
        net.minecraft.core.BlockPos old = net.minecraft.core.BlockPos.of(data.getLong(LANTERN_POS));
        data.remove(LANTERN_POS);
        if (e.level().isLoaded(old) && e.level().getBlockState(old).is(net.minecraft.world.level.block.Blocks.LIGHT)) {
            e.level().removeBlock(old, false);
        }
    }

    @SubscribeEvent
    public void onLogout(net.minecraftforge.event.entity.player.PlayerEvent.PlayerLoggedOutEvent event) {
        clearLantern(event.getEntity());
    }

    @SubscribeEvent
    public void onChangeDimension(net.minecraftforge.event.entity.EntityTravelToDimensionEvent event) {
        if (event.getEntity() instanceof LivingEntity l && !l.level().isClientSide) clearLantern(l);
    }

    // ---------------------------------------------------------------- T5

    /** Paladin's Vow: killing an undead heals you and the players around you a little. */
    @SubscribeEvent
    public void onUndeadKill(net.minecraftforge.event.entity.living.LivingDeathEvent event) {
        if (!(event.getSource().getEntity() instanceof Player p) || p.level().isClientSide) return;
        if (event.getEntity().getMobType() != net.minecraft.world.entity.MobType.UNDEAD || !Trinkets.wears(p, ModItems.PALADINS_VOW.get())) return;
        for (Player ally : p.level().getEntitiesOfClass(Player.class, p.getBoundingBox().inflate(VOW_RADIUS), Player::isAlive)) ally.heal(VOW_HEAL);
    }

    /** Sunlit Censer tick: undead near you are slowed. */
    public static void censerTick(SlotContext slot, ItemStack stack) {
        LivingEntity e = slot.entity();
        if (e.level().isClientSide || e.tickCount % 20 != 0) return;
        for (LivingEntity u : e.level().getEntitiesOfClass(LivingEntity.class, e.getBoundingBox().inflate(CENSER_RADIUS),
                u -> u.isAlive() && u.getMobType() == net.minecraft.world.entity.MobType.UNDEAD)) {
            u.addEffect(new MobEffectInstance(net.minecraft.world.effect.MobEffects.MOVEMENT_SLOWDOWN, 40, 0, false, true));
        }
    }

    /** Skyglass Feather tick: sneak while falling to drift down. */
    public static void featherTick(SlotContext slot, ItemStack stack) {
        LivingEntity e = slot.entity();
        if (e.level().isClientSide || !e.isShiftKeyDown() || e.onGround() || e.isInWater() || e.getDeltaMovement().y >= 0) return;
        e.addEffect(new MobEffectInstance(net.minecraft.world.effect.MobEffects.SLOW_FALLING, 10, 0, false, false));
    }

    /** Pearl of Breath tick: underwater, every other tick of lost air is given back. */
    public static void pearlTick(SlotContext slot, ItemStack stack) {
        LivingEntity e = slot.entity();
        if (e.level().isClientSide || e.tickCount % PEARL_EVERY != 0) return;
        if (e.isEyeInFluid(net.minecraft.tags.FluidTags.WATER) && e.getAirSupply() < e.getMaxAirSupply()) {
            e.setAirSupply(Math.min(e.getMaxAirSupply(), e.getAirSupply() + 1));
        }
    }

    /** Rope-Knot Belt: braced against the current, half the knockback in water. */
    @SubscribeEvent
    public void onKnockback(net.minecraftforge.event.entity.living.LivingKnockBackEvent event) {
        if (event.getEntity() instanceof Player p && p.isInWater() && Trinkets.wears(p, ModItems.ROPE_KNOT_BELT.get())) {
            event.setStrength(event.getStrength() * ROPE_BELT_KNOCKBACK);
        }
    }

    /** Lightbringer burns undead; Whisper bites deep from behind. */
    @SubscribeEvent
    public void onNamedHit(LivingHurtEvent event) {
        if (!(event.getSource().getDirectEntity() instanceof Player p) || p.level().isClientSide) return;
        LivingEntity target = event.getEntity();
        ItemStack hand = p.getMainHandItem();
        if (hand.is(ModItems.LIGHTBRINGER.get()) && target.getMobType() == net.minecraft.world.entity.MobType.UNDEAD) {
            event.setAmount(event.getAmount() * LIGHTBRINGER_UNDEAD);
            target.setSecondsOnFire(4);
        } else if (hand.is(ModItems.WHISPER.get())) {
            net.minecraft.world.phys.Vec3 facing = net.minecraft.world.phys.Vec3.directionFromRotation(0, target.getYRot());
            net.minecraft.world.phys.Vec3 to = p.position().subtract(target.position()).multiply(1, 0, 1);
            if (to.lengthSqr() > 1.0E-4 && to.normalize().dot(facing) < -0.3) event.setAmount(event.getAmount() * WHISPER_BACKSTAB);
        }
    }

    // ---------------------------------------------------------------- T6

    /** King's Grave Coin: an undead mob won't pick you as a target unless you've hit an undead lately. */
    @SubscribeEvent
    public void onUndeadTarget(net.minecraftforge.event.entity.living.LivingChangeTargetEvent event) {
        if (!(event.getNewTarget() instanceof Player p) || p.level().isClientSide) return;
        if (event.getEntity().getMobType() != net.minecraft.world.entity.MobType.UNDEAD || !Trinkets.wears(p, ModItems.KINGS_GRAVE_COIN.get())) return;
        if (event.getEntity().getType().is(com.crownfall.scaling.MobLevels.SCALING_EXEMPT)) return; // bosses are never fooled
        long grudge = p.getPersistentData().getLong(GRAVE_COIN_GRUDGE);
        if (p.level().getGameTime() >= grudge) event.setCanceled(true);
    }

    /** Striking an undead breaks the coin's peace for a while. */
    @SubscribeEvent
    public void onAttackUndead(LivingHurtEvent event) {
        if (!(event.getSource().getEntity() instanceof Player p) || p.level().isClientSide) return;
        if (event.getEntity().getMobType() == net.minecraft.world.entity.MobType.UNDEAD) {
            p.getPersistentData().putLong(GRAVE_COIN_GRUDGE, p.level().getGameTime() + GRAVE_COIN_GRUDGE_TICKS);
        }
    }

    /** Hound Tag tick: night vision while you stand in the dark. */
    public static void houndTagTick(SlotContext slot, ItemStack stack) {
        LivingEntity e = slot.entity();
        if (e.level().isClientSide || e.tickCount % 20 != 0) return;
        if (e.level().getMaxLocalRawBrightness(e.blockPosition()) < HOUND_TAG_DARK) {
            e.addEffect(new MobEffectInstance(net.minecraft.world.effect.MobEffects.NIGHT_VISION, 260, 0, true, false));
        }
    }

    // ---------------------------------------------------------------- T6, the Shattered Sky

    /** Harpy Bell: a little more jump. */
    public static final double HARPY_BELL_JUMP = 0.08;
    /** Storm-Glass Ring: chance a hit calls lightning on the target, its extra damage and the cooldown. */
    public static final float STORM_RING_CHANCE = 0.08f;
    public static final float STORM_RING_DAMAGE = 5.0f;
    public static final int STORM_RING_COOLDOWN = 40;
    /** Whale-Song Shell: slow falling for this long once a fall gets longer than WHALE_SHELL_FALL blocks. */
    public static final int WHALE_SHELL_TICKS = 60;
    public static final float WHALE_SHELL_FALL = 4.0f;
    private static final String WHALE_SHELL_USED = "crownfall_whale_shell_used";
    /** Windrunner Sash: speed while sprinting. */
    public static final double SASH_SPEED = 0.10;
    private static final UUID SASH_MODIFIER = UUID.fromString("2b7d3e61-5a0c-4f2e-8c1d-9e4f6a7b8c90");

    /** Harpy Bell: jump a little higher (runs on both sides, so the client's own jump is lifted too). */
    @SubscribeEvent
    public void onJump(net.minecraftforge.event.entity.living.LivingEvent.LivingJumpEvent event) {
        LivingEntity e = event.getEntity();
        if (e instanceof Player && Trinkets.wears(e, ModItems.HARPY_BELL.get())) {
            e.setDeltaMovement(e.getDeltaMovement().add(0, HARPY_BELL_JUMP, 0));
        }
    }

    /** Harpy Bell: the bell rings when you land from a jump or a fall. */
    @SubscribeEvent
    public void onLand(net.minecraftforge.event.entity.living.LivingFallEvent event) {
        LivingEntity e = event.getEntity();
        if (e.level().isClientSide || !(e instanceof Player) || event.getDistance() < 1.0f) return;
        if (Trinkets.wears(e, ModItems.HARPY_BELL.get())) {
            e.level().playSound(null, e.getX(), e.getY(), e.getZ(), com.crownfall.registry.ModSounds.SKY_HARPY_JINGLE.get(),
                    net.minecraft.sounds.SoundSource.PLAYERS, 0.6f, 1.2f + e.getRandom().nextFloat() * 0.2f);
        }
    }

    /** Storm-Glass Ring: a small chance that a hit you land calls a bolt of lightning down on the target. */
    @SubscribeEvent
    public void onStormRingHit(LivingHurtEvent event) {
        if (!(event.getSource().getDirectEntity() instanceof Player p) || !(p.level() instanceof net.minecraft.server.level.ServerLevel level)) return;
        if (!Trinkets.wears(p, ModItems.STORM_GLASS_RING.get()) || p.getCooldowns().isOnCooldown(ModItems.STORM_GLASS_RING.get())) return;
        if (p.getRandom().nextFloat() >= STORM_RING_CHANCE) return;
        LivingEntity target = event.getEntity();
        p.getCooldowns().addCooldown(ModItems.STORM_GLASS_RING.get(), STORM_RING_COOLDOWN);
        net.minecraft.world.entity.LightningBolt bolt = net.minecraft.world.entity.EntityType.LIGHTNING_BOLT.create(level);
        if (bolt != null) {
            bolt.moveTo(target.getX(), target.getY(), target.getZ());
            bolt.setVisualOnly(true); // the light and the sound; the damage is ours, so it never hurts the wearer
            level.addFreshEntity(bolt);
        }
        event.setAmount(event.getAmount() + STORM_RING_DAMAGE);
    }

    /** Whale-Song Shell tick: once a fall gets long, slow falling for 3 s (once per fall). */
    public static void whaleShellTick(SlotContext slot, ItemStack stack) {
        LivingEntity e = slot.entity();
        var data = e.getPersistentData();
        if (e.onGround() || e.isInWater() || e.isPassenger()) {
            data.remove(WHALE_SHELL_USED);
            return;
        }
        if (e.fallDistance > WHALE_SHELL_FALL && !data.getBoolean(WHALE_SHELL_USED)) {
            data.putBoolean(WHALE_SHELL_USED, true);
            e.addEffect(new MobEffectInstance(net.minecraft.world.effect.MobEffects.SLOW_FALLING, WHALE_SHELL_TICKS, 0, false, true));
        }
    }

    /** Windrunner Sash tick: +10 % speed while sprinting. */
    public static void sashTick(SlotContext slot, ItemStack stack) {
        LivingEntity e = slot.entity();
        AttributeInstance speed = e.getAttribute(Attributes.MOVEMENT_SPEED);
        if (speed == null) return;
        boolean has = speed.getModifier(SASH_MODIFIER) != null;
        if (e.isSprinting() && !has) {
            speed.addTransientModifier(new AttributeModifier(SASH_MODIFIER, "crownfall windrunner sash", SASH_SPEED, AttributeModifier.Operation.MULTIPLY_BASE));
        } else if (!e.isSprinting() && has) {
            speed.removeModifier(SASH_MODIFIER);
        }
    }

    public static void sashUnequip(SlotContext slot, ItemStack stack) {
        AttributeInstance speed = slot.entity().getAttribute(Attributes.MOVEMENT_SPEED);
        if (speed != null) speed.removeModifier(SASH_MODIFIER);
    }
}

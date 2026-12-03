package com.crownfall.entity.colossus;

import com.crownfall.Crownfall;
import com.crownfall.config.CrownfallConfig;
import com.crownfall.entity.common.ArenaBoss;
import com.crownfall.registry.ModSounds;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.BossEvent;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3f;
import software.bernie.geckolib.core.animation.AnimationState;
import software.bernie.geckolib.core.animation.RawAnimation;

import java.util.ArrayList;
import java.util.List;

/**
 * The Gilded Colossus, optional T5 boss in the Shattered Sky's Colossus Court (docs/art/specs/gilded-colossus.md).
 * A statue of welcome, built to guard a city that is gone; it only knows its order: let no one pass.
 *
 * <p>Its fight teaches <b>weak points</b>. Marble and gold let only a tenth of the damage through. Four skyglass
 * weak points take full damage (x1.5): the knee (reachable from the ground), the shoulder and the back (high up:
 * arrows, the perches round the court, or when it bends: its palm slam and a stagger bring them low), and, in
 * phase 2, the heart. A weak point that has taken its share cracks (the bone hides; the cracked paint shows) and
 * the statue staggers. When the three are cracked it tears its chest plate off and bares the heart (phase 2).
 *
 * <p>Arena rules as the other arena bosses. Everyone who fought gets the Colossus Heartstone. NBT
 * {@code Ascended:1b} gives the T7 rematch: the void-touched texture, more health, harder hits.
 */
public class GildedColossusEntity extends ArenaBoss {
    /** The weak points: where they sit on the statue in blocks (to the side, up from the plinth, forward). */
    public enum WeakPoint {
        KNEE(0.5, 1.9, 0.55, 1.3),
        SHOULDER(1.25, 5.8, 0.3, 1.4),
        BACK(0.0, 5.0, -0.7, 1.4),
        HEART(0.0, 5.0, 0.6, 1.6);

        public final double side, up, forward, tolerance;

        WeakPoint(double side, double up, double forward, double tolerance) {
            this.side = side;
            this.up = up;
            this.forward = forward;
            this.tolerance = tolerance;
        }

        public int bit() { return 1 << ordinal(); }
    }

    public static final ResourceLocation PERSONAL_LOOT = ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, "bosses/gilded_colossus");
    public static final int DEATH_TICKS = 120;      // death animation: 6.0 s
    public static final int OPEN_HAND_TICK = 80;    // 4.0 s: it holds out its open hand
    public static final double PALM_RADIUS = 3.0, PALM_REACH = 4.5, SPEAR_LENGTH = 10, STOMP_RADIUS = 7, SPIN_RADIUS = 7.5;
    /** While it bends (palm slam resting, stagger), its high weak points come this much lower. */
    public static final double BEND_DROP = 2.5;

    private static final EntityDataAccessor<Integer> DATA_CRACKED = SynchedEntityData.defineId(GildedColossusEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Boolean> DATA_ASCENDED = SynchedEntityData.defineId(GildedColossusEntity.class, EntityDataSerializers.BOOLEAN);
    private static final DustParticleOptions GOLD = new DustParticleOptions(new Vector3f(1.0f, 0.82f, 0.35f), 1.8f);    // Sunforged gold
    private static final DustParticleOptions SKY = new DustParticleOptions(new Vector3f(0.62f, 0.92f, 1.0f), 1.6f);     // skyglass

    private List<BlockPos> perches = new ArrayList<>();
    private final float[] wpDamage = new float[WeakPoint.values().length];
    private int slamCooldown = 20, thrustCooldown = 40, stompCooldown = 60, spinCooldown = 40;

    public GildedColossusEntity(EntityType<? extends Monster> type, Level level) {
        super(type, level, "gilded_colossus", BossEvent.BossBarColor.YELLOW);
        this.xpReward = 900;
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 2800.0)
                .add(Attributes.ARMOR, 14.0)
                .add(Attributes.ARMOR_TOUGHNESS, 8.0)
                .add(Attributes.ATTACK_DAMAGE, 16.0)
                .add(Attributes.MOVEMENT_SPEED, 0.17)
                .add(Attributes.FOLLOW_RANGE, 48.0)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1.0);
    }

    private static CrownfallConfig.Common cfg() { return CrownfallConfig.COMMON; }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(DATA_CRACKED, 0);
        entityData.define(DATA_ASCENDED, false);
    }

    @Override protected ArenaBoss.Action[] actions() { return GildedColossusAction.values(); }
    @Override protected double partyPerPlayer() { return cfg().colossusPartyPerPlayer.get(); }
    @Override protected int arenaRadius() { return cfg().colossusArenaRadius.get(); }
    @Override protected int wipeSeconds() { return cfg().colossusWipeResetSeconds.get(); }
    @Override protected ResourceLocation personalLoot() { return PERSONAL_LOOT; }

    @Override
    protected double baseHealth() {
        return cfg().colossusBaseHealth.get() * (isAscended() ? cfg().colossusAscendedHealthMultiplier.get() : 1.0);
    }

    @Override
    protected int bossLevel() {
        return isAscended() ? cfg().colossusAscendedLevel.get() : cfg().colossusLevel.get();
    }

    public GildedColossusAction action() { return (GildedColossusAction) getAction(); }
    public boolean isAscended() { return entityData.get(DATA_ASCENDED); }
    public boolean isCracked(WeakPoint wp) { return (entityData.get(DATA_CRACKED) & wp.bit()) != 0; }
    private void setCracked(WeakPoint wp, boolean cracked) {
        int bits = entityData.get(DATA_CRACKED);
        entityData.set(DATA_CRACKED, cracked ? bits | wp.bit() : bits & ~wp.bit());
    }

    public void setAscended(boolean ascended) {
        entityData.set(DATA_ASCENDED, ascended);
        if (initialized) setPartySize(partySize);
    }

    public String textureName() { return isAscended() ? "gilded_colossus_ascended" : "gilded_colossus"; }
    @Nullable public String glowTexture() {
        if (isDeadOrDying() && deathTime >= OPEN_HAND_TICK) return null; // the eyes go out
        return isAscended() ? "gilded_colossus_ascended_glow" : "gilded_colossus_glow";
    }

    /** What the renderer shows: the uncracked weak points, the chest plate until it is torn off. */
    public boolean shows(String bone) {
        return switch (bone) {
            case "weak_knee" -> !isCracked(WeakPoint.KNEE);
            case "weak_shoulder" -> !isCracked(WeakPoint.SHOULDER);
            case "weak_back" -> !isCracked(WeakPoint.BACK);
            case "chest_plate" -> getPhase() == 1;
            default -> true;
        };
    }

    @Override
    protected void ensureInitialized() {
        boolean first = !initialized;
        super.ensureInitialized();
        if (first) getAttribute(Attributes.ARMOR).setBaseValue(cfg().colossusArmor.get());
    }

    public void setArenaPoints(BlockPos center, List<BlockPos> perches) {
        setArenaCenter(center);
        this.perches = new ArrayList<>(perches);
    }

    public List<BlockPos> perches() {
        return arenaPoints("perch", perches, List::of);
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putBoolean("Ascended", isAscended());
        tag.putInt("Cracked", entityData.get(DATA_CRACKED));
        tag.putLongArray("Perches", pack(perches));
        for (WeakPoint wp : WeakPoint.values()) tag.putFloat("WeakPoint" + wp.ordinal(), wpDamage[wp.ordinal()]);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        entityData.set(DATA_ASCENDED, tag.getBoolean("Ascended"));
        super.readAdditionalSaveData(tag);
        entityData.set(DATA_CRACKED, tag.getInt("Cracked"));
        perches = unpack(tag.getLongArray("Perches"));
        for (WeakPoint wp : WeakPoint.values()) wpDamage[wp.ordinal()] = tag.getFloat("WeakPoint" + wp.ordinal());
    }

    private double dmg(double base) {
        return isAscended() ? base * 1.5 : base;
    }

    // ================================================================ weak points

    /** Whether it is bent low just now (the palm resting on the ground, a stagger). */
    public boolean isBent() {
        GildedColossusAction a = action();
        return (a == GildedColossusAction.PALM_SLAM && a.isOpen(actionTick)) || a == GildedColossusAction.CRACK_STAGGER;
    }

    /** The weak points that can be hit now: the three in phase 1, the heart in phase 2; cracked ones never. */
    public List<WeakPoint> openWeakPoints() {
        List<WeakPoint> out = new ArrayList<>();
        if (getPhase() == 1) {
            for (WeakPoint wp : new WeakPoint[]{WeakPoint.KNEE, WeakPoint.SHOULDER, WeakPoint.BACK}) if (!isCracked(wp)) out.add(wp);
        } else if (!isCracked(WeakPoint.HEART)) {
            out.add(WeakPoint.HEART);
        }
        return out;
    }

    /** Where a weak point is in the world. Sides are mirrored (either knee or shoulder counts). Public for GameTests. */
    public Vec3[] weakPointPositions(WeakPoint wp) {
        Vec3 fwd = forward();
        Vec3 side = new Vec3(-fwd.z, 0, fwd.x);
        double up = wp.up - (isBent() && wp.up > 3 ? BEND_DROP : 0);
        Vec3 base = position().add(0, up, 0).add(fwd.scale(wp.forward));
        if (wp.side == 0) return new Vec3[]{base};
        return new Vec3[]{base.add(side.scale(wp.side)), base.subtract(side.scale(wp.side))};
    }

    /** Which open weak point this hit lands on: an arrow by where it is, a blow by the attacker's line of sight. */
    @Nullable
    public WeakPoint weakPointHit(DamageSource source) {
        Entity direct = source.getDirectEntity();
        Entity attacker = source.getEntity();
        Vec3 from, dir;
        double reach;
        if (direct != null && direct != attacker) {
            from = direct.position().subtract(direct.getDeltaMovement());
            dir = direct.getDeltaMovement().lengthSqr() > 1.0E-4 ? direct.getDeltaMovement().normalize() : Vec3.ZERO;
            reach = direct.getDeltaMovement().length() + 1.5;
        } else if (attacker instanceof LivingEntity l) {
            from = l.getEyePosition();
            dir = l.getLookAngle();
            reach = 6.0;
        } else {
            return null;
        }
        WeakPoint best = null;
        double bestD = Double.MAX_VALUE;
        for (WeakPoint wp : openWeakPoints()) {
            for (Vec3 at : weakPointPositions(wp)) {
                double d = distanceToSegment(at, from, dir, reach);
                if (d <= wp.tolerance && d < bestD) {
                    bestD = d;
                    best = wp;
                }
            }
        }
        return best;
    }

    private static double distanceToSegment(Vec3 p, Vec3 from, Vec3 dir, double length) {
        if (dir.lengthSqr() < 1.0E-6) return p.distanceTo(from);
        double t = Math.max(0, Math.min(length, p.subtract(from).dot(dir)));
        return p.distanceTo(from.add(dir.scale(t)));
    }

    /** The share of max health a weak point holds before it cracks. */
    private float weakPointShare(WeakPoint wp) {
        return getMaxHealth() * (wp == WeakPoint.HEART ? 0.5f : 1f / 6f);
    }

    @Override
    protected float modifyDamage(DamageSource source, float amount) {
        WeakPoint wp = weakPointHit(source);
        if (wp == null) {
            if (level() instanceof ServerLevel sl && source.getEntity() instanceof Player) {
                Vec3 at = source.getSourcePosition() != null ? source.getSourcePosition() : position();
                sl.sendParticles(ParticleTypes.CRIT, at.x, Math.min(at.y + 1, getY() + 2), at.z, 4, 0.2, 0.2, 0.2, 0.1);
            }
            playSound(SoundEvents.STONE_HIT, 1.0f, 0.6f);
            return amount * cfg().colossusArmoredDamageTaken.get().floatValue();
        }
        float dealt = amount * cfg().colossusWeakPointMultiplier.get().floatValue();
        if (action().isOpen(actionTick)) dealt *= 1.15f;
        hitWeakPoint(wp, dealt);
        return dealt;
    }

    /** Damage to one weak point; cracks it when it has taken its share. Public for GameTests. */
    public void hitWeakPoint(WeakPoint wp, float amount) {
        if (level() instanceof ServerLevel sl) {
            Vec3 at = weakPointPositions(wp)[0];
            sl.sendParticles(SKY, at.x, at.y, at.z, 10, 0.3, 0.3, 0.3, 0);
        }
        wpDamage[wp.ordinal()] += amount;
        if (wpDamage[wp.ordinal()] < weakPointShare(wp) || isCracked(wp)) return;
        setCracked(wp, true);
        playSound(ModSounds.GILDED_COLOSSUS_CRACK.get(), 3.0f, 1.0f);
        if (wp == WeakPoint.HEART) return;
        say("boss.crownfall.gilded_colossus.cracked");
        if (openWeakPoints().isEmpty() && getPhase() == 1) {
            if (getHealth() > getMaxHealth() * 0.5f) setHealth(getMaxHealth() * 0.5f);
            startAction(GildedColossusAction.HEART_BARED);
        } else if (action() != GildedColossusAction.HEART_BARED) {
            startAction(GildedColossusAction.CRACK_STAGGER);
        }
    }

    @Override
    protected float phaseFloor() {
        return getPhase() == 1 ? 0.5f : 0f;
    }

    // ================================================================ the fight

    @Override
    protected void onEngage(ServerLevel level, boolean first) {
        if (!first) return;
        playSound(ModSounds.GILDED_COLOSSUS_HUM.get(), 3.0f, 0.8f);
        showTitle(ChatFormatting.GOLD);
        idleGap = 40;
    }

    @Override
    protected void onReset(ServerLevel level) {
        entityData.set(DATA_CRACKED, 0);
        java.util.Arrays.fill(wpDamage, 0);
        slamCooldown = 20;
        thrustCooldown = 40;
        stompCooldown = 60;
    }

    @Override
    protected void customServerAiStep() {
        super.customServerAiStep();
        if (slamCooldown > 0) slamCooldown--;
        if (thrustCooldown > 0) thrustCooldown--;
        if (stompCooldown > 0) stompCooldown--;
        if (spinCooldown > 0) spinCooldown--;
        if (!isIdle() || !isEngaged()) getNavigation().stop();
    }

    @Override
    protected void tickFight(ServerLevel level, List<Player> players) {
        if (tickCount % 20 == 0) {
            for (WeakPoint wp : openWeakPoints()) {
                for (Vec3 at : weakPointPositions(wp)) level.sendParticles(SKY, at.x, at.y, at.z, 2, 0.15, 0.15, 0.15, 0);
            }
            for (BlockPos p : perches()) level.sendParticles(GOLD, p.getX() + 0.5, p.getY() + 0.3, p.getZ() + 0.5, 2, 0.4, 0.05, 0.4, 0);
        }
    }

    @Override
    protected void chooseNext(ServerLevel level, LivingEntity target, double dist) {
        faceTarget(target);
        boolean heart = getPhase() == 2;
        boolean high = target.getY() > centre().getY() + 4;
        if (heart && spinCooldown <= 0 && dist < SPIN_RADIUS - 1) {
            startAction(GildedColossusAction.SPIN_SWEEP);
        } else if (stompCooldown <= 0 && dist < STOMP_RADIUS - 1 && !high) {
            startAction(GildedColossusAction.STOMP);
        } else if (slamCooldown <= 0 && dist < PALM_REACH + PALM_RADIUS - 1 && !high) {
            startAction(GildedColossusAction.PALM_SLAM);
        } else if (thrustCooldown <= 0 && dist < SPEAR_LENGTH - 1) {
            startAction(GildedColossusAction.SPEAR_THRUST);
        } else if (dist > 5) {
            getNavigation().moveTo(target, 1.0);
        }
    }

    @Override
    protected void tickAction(ServerLevel level, ArenaBoss.Action action, int t) {
        GildedColossusAction a = (GildedColossusAction) action;
        LivingEntity target = getTarget();
        int gap = getPhase() == 2 ? 10 : 16;
        switch (a) {
            case PALM_SLAM -> {
                if (target != null && t < 10) faceTarget(target);
                Vec3 spot = palmSpot();
                if (t >= 8 && t < a.hitTicks[0] && t % 3 == 0) markCircle(level, GOLD, spot, PALM_RADIUS);
                if (t == a.hitTicks[0]) palmSlam();
                if (t >= a.length) {
                    slamCooldown = 60;
                    endAction(gap);
                }
            }
            case SPEAR_THRUST -> {
                if (target != null && t < 12) faceTarget(target);
                if (t >= 8 && t < a.hitTicks[0] && t % 3 == 0) markBand(level, GOLD, SPEAR_LENGTH, 1.2);
                if (t == a.hitTicks[0]) spearThrust();
                if (t >= a.length) {
                    thrustCooldown = 50;
                    endAction(gap);
                }
            }
            case STOMP -> {
                if (t >= 6 && t < a.hitTicks[0] && t % 3 == 0) markCircle(level, GOLD, position(), STOMP_RADIUS);
                if (t == a.hitTicks[0]) stomp();
                if (t >= a.length) {
                    stompCooldown = 90;
                    endAction(gap);
                }
            }
            case CRACK_STAGGER -> {
                if (t >= a.length) endAction(gap);
            }
            case HEART_BARED -> {
                if (t == 1) say("boss.crownfall.gilded_colossus.heart");
                if (t == 40) level.sendParticles(SKY, getX(), getY() + 5, getZ(), 40, 0.6, 0.6, 0.6, 0.05);
                if (t >= a.length) {
                    setPhase(2);
                    spinCooldown = 20;
                    endAction(8);
                }
            }
            case SPIN_SWEEP -> {
                if (t >= 10 && t < a.hitTicks[0] && t % 3 == 0) markCircle(level, SKY, position(), SPIN_RADIUS);
                if (t == a.hitTicks[0]) spinSweep();
                if (t >= a.length) {
                    spinCooldown = 100;
                    endAction(gap);
                }
            }
            default -> endAction(0);
        }
    }

    // ---- attacks ----

    private Vec3 palmSpot() {
        return position().add(forward().scale(PALM_REACH));
    }

    /** The open hand slams the circle in front. Public for GameTests. */
    public int palmSlam() {
        Vec3 spot = palmSpot();
        if (level() instanceof ServerLevel sl) sl.sendParticles(ParticleTypes.EXPLOSION, spot.x, spot.y + 0.3, spot.z, 2, 1, 0, 1, 0);
        return hitCircle(spot, PALM_RADIUS, dmg(cfg().colossusPalmSlamDamage.get()), 0.8, false);
    }

    /** The spear: a long strip in front (it reaches up onto the perches too). Blockable. Public for GameTests. */
    public int spearThrust() {
        return hitBand(SPEAR_LENGTH, 1.2, dmg(cfg().colossusSpearThrustDamage.get()), 1.0, true);
    }

    /** The shockwave: everyone on the ground near it (jump it). Public for GameTests. */
    public int stomp() {
        if (level() instanceof ServerLevel sl) sl.sendParticles(ParticleTypes.CLOUD, getX(), getY() + 0.2, getZ(), 40, STOMP_RADIUS / 2, 0.1, STOMP_RADIUS / 2, 0.05);
        level().playSound(null, getX(), getY(), getZ(), SoundEvents.GENERIC_EXPLODE, SoundSource.HOSTILE, 1.5f, 0.6f);
        int hits = 0;
        for (LivingEntity e : victims(new AABB(position(), position()).inflate(STOMP_RADIUS + 1, 2.5, STOMP_RADIUS + 1))) {
            Vec3 to = new Vec3(e.getX() - getX(), 0, e.getZ() - getZ());
            if (to.length() - e.getBbWidth() / 2 > STOMP_RADIUS || !e.onGround()) continue;
            if (e.hurt(damageSources().mobAttack(this), (float) dmg(cfg().colossusStompDamage.get()))) {
                hits++;
                Vec3 push = to.lengthSqr() > 1.0E-4 ? to.normalize() : forward();
                e.knockback(0.8, -push.x, -push.z);
                e.setDeltaMovement(e.getDeltaMovement().add(0, 0.35, 0));
            }
        }
        return hits;
    }

    /** Phase 2: the whole statue turns with the spear level. Blockable. Public for GameTests. */
    public int spinSweep() {
        if (level() instanceof ServerLevel sl) sl.sendParticles(ParticleTypes.SWEEP_ATTACK, getX(), getY() + 1.5, getZ(), 12, SPIN_RADIUS / 2, 0.3, SPIN_RADIUS / 2, 0);
        return hitCircle(position(), SPIN_RADIUS, dmg(cfg().colossusSpinSweepDamage.get()), 1.5, true);
    }

    // ================================================================ death scene and loot

    @Override
    public void die(DamageSource source) {
        super.die(source);
        setCracked(WeakPoint.HEART, true);
    }

    @Override
    protected void tickDeath() {
        ++deathTime;
        setDeltaMovement(0, getDeltaMovement().y, 0);
        if (level().isClientSide) return;
        ServerLevel level = (ServerLevel) level();
        if (deathTime == OPEN_HAND_TICK) {
            say("boss.crownfall.gilded_colossus.last_words");
            tell("boss.crownfall.gilded_colossus.last_words", ChatFormatting.GRAY, ChatFormatting.ITALIC);
        }
        if (deathTime >= DEATH_TICKS && !isRemoved()) {
            level.sendParticles(SKY, getX(), getY() + 4, getZ(), 60, 1.0, 2.0, 1.0, 0.05);
            level.sendParticles(ParticleTypes.END_ROD, getX(), getY() + 4, getZ(), 20, 0.8, 1.5, 0.8, 0.02);
            givePersonalLoot();
            bossEvent.removeAllPlayers();
            remove(RemovalReason.KILLED);
        }
    }

    @Override protected SoundEvent getAmbientSound() { return null; }
    @Override protected SoundEvent getHurtSound(DamageSource source) { return SoundEvents.STONE_HIT; }
    @Override protected SoundEvent getDeathSound() { return null; }
    @Override protected void playStepSound(BlockPos pos, net.minecraft.world.level.block.state.BlockState state) {
        playSound(ModSounds.GILDED_COLOSSUS_STEP.get(), 0.8f, 0.7f);
    }

    // ================================================================ GeckoLib

    private static final RawAnimation IDLE = RawAnimation.begin().thenLoop("animation.gilded_colossus.idle");
    private static final RawAnimation WALK = RawAnimation.begin().thenLoop("animation.gilded_colossus.walk");
    private static final RawAnimation DEATH = RawAnimation.begin().thenPlayAndHold("animation.gilded_colossus.death");

    @Override
    protected RawAnimation baseAnimation(AnimationState<? extends ArenaBoss> state) {
        return state.isMoving() ? WALK : IDLE;
    }

    @Override
    protected RawAnimation deathAnimation() { return DEATH; }
}

package com.crownfall.entity.templar;

import com.crownfall.Crownfall;
import com.crownfall.entity.common.CrownfallMob;
import com.crownfall.entity.common.TimedAttack;
import com.crownfall.entity.common.TimedAttackGoal;
import com.crownfall.registry.ModSounds;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySelector;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.MobType;
import net.minecraft.world.entity.SpawnGroupData;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.animal.IronGolem;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;
import software.bernie.geckolib.core.animation.AnimationState;
import software.bernie.geckolib.core.animation.RawAnimation;

import java.util.List;

/**
 * The Cursed Templar (cursed-templar.md): an empty suit of armor moved by the Paladin's curse, and the
 * enemy that teaches the parry before his fight. Every swing glints first; a shield raised in time
 * staggers it (24 ticks, takes 1.5x damage). Shieldbearers block hits from the front, so hit them from
 * the side, after their swing, or with an axe. Halberdiers reach further but carry no shield.
 *
 * <p>States: a dormant pile (NBT {@code Dormant:1b}) that rises when a player comes within 6 blocks;
 * rising (2 s, can't be hurt); active; and collapsed. A killing blow has a 50 % chance (once) to only
 * collapse it: it pulls itself together 5 s later at half health, unless someone hits the pile first.
 */
public class CursedTemplarEntity extends CrownfallMob {
    public enum Variant { SHIELDBEARER, HALBERDIER }
    public enum State { ACTIVE, DORMANT, RISING, COLLAPSED }

    public static final TimedAttack CUT = TimedAttack.blockable("attack_cut", 20, 9, 1.6, 1.0, 0.3, 16);
    public static final TimedAttack SWEEP = TimedAttack.blockable("attack_sweep", 28, 15, 2.6, 1.1, 0.6, 20);
    public static final TimedAttack THRUST = TimedAttack.blockable("attack_thrust", 22, 11, 3.2, 1.0, 0.2, 18);
    public static final int RISE_TICKS = 40;
    public static final int COLLAPSE_TICKS = 100;
    public static final int STAGGER_TICKS = 24;
    public static final int BLOCK_TICKS = 16;
    public static final double WAKE_RANGE = 6;
    public static final float STAGGER_DAMAGE = 1.5f;

    private static final EntityDataAccessor<Integer> DATA_VARIANT = SynchedEntityData.defineId(CursedTemplarEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> DATA_STATE = SynchedEntityData.defineId(CursedTemplarEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Boolean> DATA_BLOCKING = SynchedEntityData.defineId(CursedTemplarEntity.class, EntityDataSerializers.BOOLEAN);

    private int stateTimer;
    private int staggerTicks;
    private int blockTicks;
    private boolean collapsedOnce;

    public CursedTemplarEntity(EntityType<? extends Monster> type, Level level) {
        super(type, level, "cursed_templar");
        xpReward = 10;
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 40)
                .add(Attributes.ATTACK_DAMAGE, 7)
                .add(Attributes.ARMOR, 8)
                .add(Attributes.MOVEMENT_SPEED, 0.23)
                .add(Attributes.KNOCKBACK_RESISTANCE, 0.4)
                .add(Attributes.FOLLOW_RANGE, 24);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(DATA_VARIANT, 0);
        entityData.define(DATA_STATE, 0);
        entityData.define(DATA_BLOCKING, false);
    }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(0, new FloatGoal(this));
        goalSelector.addGoal(2, new TimedAttackGoal(this, 1.0));
        goalSelector.addGoal(5, new WaterAvoidingRandomStrollGoal(this, 0.6));
        goalSelector.addGoal(6, new LookAtPlayerGoal(this, Player.class, 10.0f));
        goalSelector.addGoal(7, new RandomLookAroundGoal(this));
        targetSelector.addGoal(1, new HurtByTargetGoal(this, CursedTemplarEntity.class).setAlertOthers(CursedTemplarEntity.class));
        targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, true));
        targetSelector.addGoal(3, new NearestAttackableTargetGoal<>(this, IronGolem.class, true));
    }

    @Override
    public MobType getMobType() { return MobType.UNDEAD; }

    // ---------------------------------------------------------------- variant and state

    public Variant getVariant() { return Variant.values()[Math.floorMod(entityData.get(DATA_VARIANT), 2)]; }
    public void setVariant(Variant v) { entityData.set(DATA_VARIANT, v.ordinal()); }

    public State getState() { return State.values()[Math.floorMod(entityData.get(DATA_STATE), State.values().length)]; }

    private void setState(State s, int timer) {
        entityData.set(DATA_STATE, s.ordinal());
        stateTimer = timer;
    }

    public boolean isBlocking() { return entityData.get(DATA_BLOCKING); }
    public boolean isStaggered() { return staggerTicks > 0; }

    /** Lies down as a pile of armor until a player comes close. */
    public void makeDormant() {
        stopAttack();
        setState(State.DORMANT, 0);
    }

    public void rise() {
        setState(State.RISING, RISE_TICKS);
        triggerAnim("action", "rise");
    }

    @Override
    public SpawnGroupData finalizeSpawn(ServerLevelAccessor level, DifficultyInstance difficulty, MobSpawnType reason,
                                        @Nullable SpawnGroupData data, @Nullable CompoundTag tag) {
        setVariant(random.nextBoolean() ? Variant.SHIELDBEARER : Variant.HALBERDIER);
        return super.finalizeSpawn(level, difficulty, reason, data, tag);
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putString("Variant", getVariant() == Variant.HALBERDIER ? "halberdier" : "shieldbearer");
        tag.putBoolean("Dormant", getState() == State.DORMANT);
        tag.putBoolean("CollapsedOnce", collapsedOnce);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        if (tag.contains("Variant")) setVariant("halberdier".equals(tag.getString("Variant")) ? Variant.HALBERDIER : Variant.SHIELDBEARER);
        if (tag.getBoolean("Dormant")) makeDormant();
        collapsedOnce = tag.getBoolean("CollapsedOnce");
    }

    @Override
    protected ResourceLocation getDefaultLootTable() {
        return ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, "entities/cursed_templar");
    }

    // ---------------------------------------------------------------- the state machine

    @Override
    protected void customServerAiStep() {
        super.customServerAiStep();
        if (blockTicks > 0 && --blockTicks == 0) entityData.set(DATA_BLOCKING, false);
    }

    /** Dormant, rising, collapsed or staggered templars do nothing else (their goals don't run). */
    @Override
    protected boolean isImmobile() {
        return super.isImmobile() || getState() != State.ACTIVE || staggerTicks > 0;
    }

    @Override
    public void aiStep() {
        if (!level().isClientSide && isAlive()) tickState();
        super.aiStep();
    }

    private void tickState() {
        State s = getState();
        if (s != State.ACTIVE) {
            getNavigation().stop();
            setDeltaMovement(getDeltaMovement().multiply(0, 1, 0));
        }
        switch (s) {
            case DORMANT -> {
                Player p = level().getNearestPlayer(getX(), getY(), getZ(), WAKE_RANGE, EntitySelector.NO_CREATIVE_OR_SPECTATOR);
                if (p != null) {
                    rise();
                    setTarget(p);
                }
            }
            case RISING -> {
                if (--stateTimer <= 0) setState(State.ACTIVE, 0);
            }
            case COLLAPSED -> {
                if (--stateTimer <= 0) {
                    setHealth(getMaxHealth() / 2);
                    rise();
                }
            }
            case ACTIVE -> {
                if (staggerTicks > 0) {
                    staggerTicks--;
                    getNavigation().stop();
                }
            }
        }
    }

    @Override
    public boolean isPushable() { return getState() == State.ACTIVE && super.isPushable(); }

    // ---------------------------------------------------------------- taking hits

    @Override
    protected boolean playsHurtAnimation() { return getState() == State.ACTIVE && !isBlocking(); }

    @Override
    public boolean isInvulnerableTo(DamageSource source) {
        if (getState() == State.RISING && !source.is(DamageTypeTags.BYPASSES_INVULNERABILITY)) return true;
        return super.isInvulnerableTo(source);
    }

    @Override
    public boolean hurt(DamageSource source, float amount) {
        if (level().isClientSide || isInvulnerableTo(source)) return super.hurt(source, amount);
        switch (getState()) {
            case DORMANT -> {
                // Poking the pile wakes it; the first blow does nothing.
                rise();
                if (source.getEntity() instanceof LivingEntity l) setTarget(l);
                return false;
            }
            case COLLAPSED -> {
                // Any hit on the pile finishes it.
                invulnerableTime = 0;
                return super.hurt(source, getMaxHealth() * 10);
            }
            default -> {}
        }
        if (canBlock(source)) {
            Entity attacker = source.getEntity();
            if (attacker instanceof LivingEntity l && l.getMainHandItem().getItem() instanceof AxeItem) {
                stagger(); // an axe knocks the shield aside
            } else {
                level().playSound(null, getX(), getY(), getZ(), SoundEvents.SHIELD_BLOCK, SoundSource.HOSTILE, 1.0f, 0.9f);
                entityData.set(DATA_BLOCKING, true);
                blockTicks = BLOCK_TICKS;
                if (attacker instanceof LivingEntity l && l.distanceTo(this) < 3) l.knockback(0.4, getX() - l.getX(), getZ() - l.getZ());
                return false;
            }
        }
        if (isStaggered()) amount *= STAGGER_DAMAGE;
        return super.hurt(source, amount);
    }

    /** A shieldbearer, not mid-swing or staggered, stops hits coming at its front. */
    private boolean canBlock(DamageSource source) {
        if (getVariant() != Variant.SHIELDBEARER || isAttacking() || isStaggered() || getState() != State.ACTIVE) return false;
        if (source.is(DamageTypeTags.BYPASSES_ARMOR) || source.is(DamageTypeTags.BYPASSES_SHIELD)) return false;
        Vec3 from = source.getSourcePosition();
        if (from == null) return false;
        Vec3 view = getViewVector(1.0f);
        Vec3 to = new Vec3(from.x - getX(), 0, from.z - getZ());
        if (to.lengthSqr() < 1.0E-4) return false;
        return new Vec3(view.x, 0, view.z).normalize().dot(to.normalize()) > 0.35; // about 70 degrees each side
    }

    @Override
    protected void actuallyHurt(DamageSource source, float amount) {
        super.actuallyHurt(source, amount);
        if (getHealth() <= 0 && getState() == State.ACTIVE && !collapsedOnce && random.nextBoolean()) {
            collapsedOnce = true;
            setHealth(1);
            stopAttack();
            staggerTicks = 0;
            setState(State.COLLAPSED, COLLAPSE_TICKS);
            playSound(ModSounds.TEMPLAR_COLLAPSE.get(), 1.0f, 1.0f);
        }
    }

    /** Test hook: drops it into the collapsed pile as if a killing blow had landed. */
    public void testCollapse() {
        collapsedOnce = true;
        setHealth(1);
        stopAttack();
        setState(State.COLLAPSED, COLLAPSE_TICKS);
    }

    public void stagger() {
        stopAttack();
        staggerTicks = STAGGER_TICKS;
        entityData.set(DATA_BLOCKING, false);
        blockTicks = 0;
        getNavigation().stop();
        triggerAnim("action", "stagger");
    }

    @Override
    protected void onParried(LivingEntity target) {
        stagger();
    }

    // ---------------------------------------------------------------- attacks

    @Override
    protected @Nullable TimedAttack chooseAttack(LivingEntity target, double distance) {
        if (getVariant() == Variant.SHIELDBEARER) return distance <= CUT.reach() ? CUT : null;
        if (distance <= 2.0) return random.nextBoolean() ? SWEEP : THRUST;
        return distance <= THRUST.reach() ? THRUST : null;
    }

    @Override
    public void startAttack(TimedAttack a) {
        entityData.set(DATA_BLOCKING, false);
        blockTicks = 0;
        super.startAttack(a);
    }

    @Override
    protected List<TimedAttack> attacks() { return List.of(CUT, SWEEP, THRUST); }

    @Override
    protected List<String> extraAnimations() { return List.of("rise", "stagger"); }

    @Override
    protected int deathTicks() { return 40; }

    // ---------------------------------------------------------------- animation and sound

    @Override
    protected RawAnimation deathAnimation() { return hold("collapse"); }

    @Override
    protected RawAnimation baseAnimation(AnimationState<? extends CrownfallMob> state) {
        State s = getState();
        if (s != State.ACTIVE) return hold("collapse");
        if (isBlocking()) return loop("block");
        return state.isMoving() ? loop("walk") : loop("idle");
    }

    @Override protected SoundEvent getHurtSound(DamageSource source) { return SoundEvents.IRON_GOLEM_HURT; }
    @Override protected SoundEvent getDeathSound() { return null; } // the collapse animation plays it
    @Override protected SoundEvent getAmbientSound() { return null; } // the idle animation whispers
    @Override public float getVoicePitch() { return super.getVoicePitch() * 1.3f; }
}

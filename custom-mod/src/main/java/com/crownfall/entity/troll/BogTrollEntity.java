package com.crownfall.entity.troll;

import com.crownfall.Crownfall;
import com.crownfall.entity.common.CrownfallMob;
import com.crownfall.entity.common.TimedAttack;
import com.crownfall.entity.common.TimedAttackGoal;
import com.crownfall.entity.goblin.SlingStone;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.SpawnGroupData;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.npc.AbstractVillager;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import org.jetbrains.annotations.Nullable;
import software.bernie.geckolib.core.animation.AnimationState;
import software.bernie.geckolib.core.animation.RawAnimation;

import java.util.List;

/**
 * Bog trolls (bog-troll.md): slow, strong swamp brutes that smash up close and throw rocks from range.
 * They regenerate: 1 health every 2 s in a fight, fast while resting. Fire stops the regeneration for
 * 10 s, so burn them or finish them quickly. Armored trolls (scrap from fallen knights) hunt at night.
 */
public class BogTrollEntity extends CrownfallMob {
    public static final TimedAttack SMASH = TimedAttack.melee("attack_smash", 32, 18, 2.0, 1.0, 1.2, 16);
    public static final TimedAttack THROW = TimedAttack.melee("rock_throw", 36, 22, 16, 0.7, 0, 60);
    public static final int FIGHT_REGEN_TICKS = 40;
    public static final int REST_REGEN_TICKS = 10;
    public static final int FIRE_STOPS_REGEN_TICKS = 200;

    private static final EntityDataAccessor<Boolean> DATA_ARMORED = SynchedEntityData.defineId(BogTrollEntity.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Boolean> DATA_RESTING = SynchedEntityData.defineId(BogTrollEntity.class, EntityDataSerializers.BOOLEAN);
    private long burnedAt = -1000;
    private boolean roared;

    public BogTrollEntity(EntityType<? extends Monster> type, Level level) {
        super(type, level, "bog_troll");
        xpReward = 20;
        setMaxUpStep(1.0f);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 80)
                .add(Attributes.ATTACK_DAMAGE, 12)
                .add(Attributes.ARMOR, 4)
                .add(Attributes.KNOCKBACK_RESISTANCE, 0.8)
                .add(Attributes.MOVEMENT_SPEED, 0.25)
                .add(Attributes.FOLLOW_RANGE, 24);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(DATA_ARMORED, false);
        entityData.define(DATA_RESTING, false);
    }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(0, new FloatGoal(this));
        goalSelector.addGoal(2, new TimedAttackGoal(this, 1.1));
        goalSelector.addGoal(5, new WaterAvoidingRandomStrollGoal(this, 0.7));
        goalSelector.addGoal(6, new LookAtPlayerGoal(this, Player.class, 10.0f));
        goalSelector.addGoal(7, new RandomLookAroundGoal(this));
        targetSelector.addGoal(1, new HurtByTargetGoal(this));
        targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, true));
        targetSelector.addGoal(3, new NearestAttackableTargetGoal<>(this, AbstractVillager.class, false));
    }

    public boolean isArmored() { return entityData.get(DATA_ARMORED); }

    public void setArmored(boolean armored) {
        entityData.set(DATA_ARMORED, armored);
        getAttribute(Attributes.MAX_HEALTH).setBaseValue(armored ? 120 : 80);
        getAttribute(Attributes.ARMOR).setBaseValue(armored ? 10 : 4);
        setHealth(getMaxHealth());
    }

    @Override
    public SpawnGroupData finalizeSpawn(ServerLevelAccessor level, DifficultyInstance difficulty, MobSpawnType reason,
                                        @Nullable SpawnGroupData data, @Nullable CompoundTag tag) {
        setArmored(random.nextFloat() < 0.15f);
        return super.finalizeSpawn(level, difficulty, reason, data, tag);
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putBoolean("Armored", isArmored());
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        if (tag.contains("Armored")) {
            float hp = getHealth();
            setArmored(tag.getBoolean("Armored"));
            if (tag.contains("Health")) setHealth(hp);
        }
    }

    @Override
    protected ResourceLocation getDefaultLootTable() {
        return ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, isArmored() ? "entities/bog_troll_armored" : "entities/bog_troll");
    }

    // ---------------------------------------------------------------- regeneration

    public boolean regenerationBlocked() { return level().getGameTime() - burnedAt < FIRE_STOPS_REGEN_TICKS; }

    /** True while it sits and heals (no target, hurt): shows the regenerate animation. */
    public boolean isResting() { return entityData.get(DATA_RESTING); }

    @Override
    public boolean hurt(DamageSource source, float amount) {
        if (source.is(DamageTypeTags.IS_FIRE)) burnedAt = level().getGameTime();
        return super.hurt(source, amount);
    }

    @Override
    public void aiStep() {
        super.aiStep();
        if (level().isClientSide || !isAlive()) return;
        if (isOnFire()) burnedAt = level().getGameTime();
        entityData.set(DATA_RESTING, getTarget() == null && getHealth() < getMaxHealth() && !regenerationBlocked());
        if (!regenerationBlocked() && getHealth() < getMaxHealth()) {
            int every = getTarget() == null ? REST_REGEN_TICKS : FIGHT_REGEN_TICKS;
            if (tickCount % every == 0) heal(1.0f);
        }
        if (getTarget() == null) roared = false;
        else if (!roared && !isAttacking()) {
            roared = true;
            triggerAnim("action", "roar");
        }
    }

    // ---------------------------------------------------------------- attacks

    @Override
    protected @Nullable TimedAttack chooseAttack(LivingEntity target, double distance) {
        if (distance <= SMASH.reach()) return SMASH;
        if (distance >= 5 && distance <= THROW.reach() && random.nextInt(4) == 0) return THROW;
        return null;
    }

    @Override
    protected void onHit(TimedAttack a, LivingEntity target) {
        if (a == THROW) {
            SlingStone.throwAt(this, target, (float) (getAttributeValue(Attributes.ATTACK_DAMAGE) * a.damage()),
                    new ItemStack(Items.COBBLESTONE), 1.1f, 3.0f);
            return;
        }
        super.onHit(a, target);
    }

    @Override protected List<TimedAttack> attacks() { return List.of(SMASH, THROW); }
    @Override protected List<String> extraAnimations() { return List.of("roar"); }
    @Override protected int deathTicks() { return 40; }

    @Override
    protected RawAnimation baseAnimation(AnimationState<? extends CrownfallMob> state) {
        if (state.isMoving()) return isAggressive() ? loop("run_knuckle") : loop("walk");
        if (isResting()) return loop("regenerate");
        return loop("idle");
    }

    @Override protected SoundEvent getHurtSound(DamageSource source) { return null; }
    @Override protected SoundEvent getDeathSound() { return null; }
}

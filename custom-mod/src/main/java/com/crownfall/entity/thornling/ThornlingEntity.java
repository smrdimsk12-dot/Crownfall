package com.crownfall.entity.thornling;

import com.crownfall.Crownfall;
import com.crownfall.entity.common.CrownfallMob;
import com.crownfall.entity.common.TimedAttack;
import com.crownfall.entity.common.TimedAttackGoal;
import com.crownfall.entity.goblin.SlingStone;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntitySelector;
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
 * Thornlings (thornling.md): knee-high bramble creatures. Natural spawns start buried under the ground
 * and burst out when a player comes within 5 blocks; then they nip at legs and spit thorns from 4 to
 * 10 blocks. Blooming thornlings heal the thornlings around them every few seconds: kill them first.
 */
public class ThornlingEntity extends CrownfallMob {
    public static final TimedAttack BITE = TimedAttack.melee("attack_bite", 12, 6, 1.0, 1.0, 0, 6);
    public static final TimedAttack SPIT = TimedAttack.melee("spit", 20, 13, 10, 1.0, 0, 40);
    public static final int EMERGE_TICKS = 20;
    public static final double WAKE_RANGE = 5;
    public static final int HEAL_INTERVAL = 80;
    public static final float HEAL_AMOUNT = 4;
    public static final double HEAL_RADIUS = 6;

    private static final EntityDataAccessor<Boolean> DATA_BLOOM = SynchedEntityData.defineId(ThornlingEntity.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Boolean> DATA_BURIED = SynchedEntityData.defineId(ThornlingEntity.class, EntityDataSerializers.BOOLEAN);
    private int emergeTicks;
    private int healTimer = HEAL_INTERVAL;

    public ThornlingEntity(EntityType<? extends Monster> type, Level level) {
        super(type, level, "thornling");
        xpReward = 4;
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 10)
                .add(Attributes.ATTACK_DAMAGE, 3)
                .add(Attributes.MOVEMENT_SPEED, 0.32)
                .add(Attributes.FOLLOW_RANGE, 20);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(DATA_BLOOM, false);
        entityData.define(DATA_BURIED, false);
    }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(0, new FloatGoal(this));
        goalSelector.addGoal(2, new TimedAttackGoal(this, 1.2));
        goalSelector.addGoal(5, new WaterAvoidingRandomStrollGoal(this, 0.9));
        goalSelector.addGoal(6, new LookAtPlayerGoal(this, Player.class, 8.0f));
        goalSelector.addGoal(7, new RandomLookAroundGoal(this));
        targetSelector.addGoal(1, new HurtByTargetGoal(this, ThornlingEntity.class).setAlertOthers(ThornlingEntity.class));
        targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, true));
    }

    public boolean isBloom() { return entityData.get(DATA_BLOOM); }
    public void setBloom(boolean bloom) { entityData.set(DATA_BLOOM, bloom); }
    public boolean isBuried() { return entityData.get(DATA_BURIED); }
    public void setBuried(boolean buried) { entityData.set(DATA_BURIED, buried); }

    @Override
    public SpawnGroupData finalizeSpawn(ServerLevelAccessor level, DifficultyInstance difficulty, MobSpawnType reason,
                                        @Nullable SpawnGroupData data, @Nullable CompoundTag tag) {
        setBloom(random.nextFloat() < 0.2f);
        if (reason == MobSpawnType.NATURAL || reason == MobSpawnType.CHUNK_GENERATION) setBuried(true);
        return super.finalizeSpawn(level, difficulty, reason, data, tag);
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putBoolean("Bloom", isBloom());
        tag.putBoolean("Buried", isBuried());
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        setBloom(tag.getBoolean("Bloom"));
        setBuried(tag.getBoolean("Buried"));
    }

    @Override
    protected ResourceLocation getDefaultLootTable() {
        return ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, isBloom() ? "entities/thornling_bloom" : "entities/thornling");
    }

    // ---------------------------------------------------------------- buried and emerging

    public void emerge() {
        setBuried(false);
        emergeTicks = EMERGE_TICKS;
        triggerAnim("action", "emerge");
        if (level() instanceof ServerLevel sl) {
            sl.sendParticles(new net.minecraft.core.particles.BlockParticleOption(ParticleTypes.BLOCK, getBlockStateOn()),
                    getX(), getY() + 0.2, getZ(), 20, 0.3, 0.2, 0.3, 0.1);
        }
    }

    @Override
    protected boolean isImmobile() {
        return super.isImmobile() || isBuried() || emergeTicks > 0;
    }

    @Override
    public boolean isPushable() { return !isBuried() && super.isPushable(); }

    @Override
    public boolean isInvulnerableTo(DamageSource source) {
        if ((isBuried() || emergeTicks > 0) && !source.is(DamageTypeTags.BYPASSES_INVULNERABILITY)) return true;
        return super.isInvulnerableTo(source);
    }

    @Override
    public boolean removeWhenFarAway(double distance) {
        return !isBuried() && super.removeWhenFarAway(distance);
    }

    @Override
    public void aiStep() {
        super.aiStep();
        if (level().isClientSide || !isAlive()) return;
        if (isBuried()) {
            Player p = level().getNearestPlayer(getX(), getY(), getZ(), WAKE_RANGE, EntitySelector.NO_CREATIVE_OR_SPECTATOR);
            if (p != null) {
                emerge();
                setTarget(p);
            }
            return;
        }
        if (emergeTicks > 0) emergeTicks--;
        if (isBloom() && --healTimer <= 0) {
            healTimer = HEAL_INTERVAL;
            List<ThornlingEntity> hurt = level().getEntitiesOfClass(ThornlingEntity.class, getBoundingBox().inflate(HEAL_RADIUS),
                    t -> t.isAlive() && t.getHealth() < t.getMaxHealth());
            if (!hurt.isEmpty()) healPulse(hurt);
        }
    }

    /** A blooming thornling's pulse: heals every hurt thornling within 6 blocks (itself too). */
    public void healPulse(List<ThornlingEntity> targets) {
        triggerAnim("action", "heal_pulse");
        for (ThornlingEntity t : targets) {
            t.heal(HEAL_AMOUNT);
            if (level() instanceof ServerLevel sl) sl.sendParticles(ParticleTypes.HAPPY_VILLAGER, t.getX(), t.getY() + 0.6, t.getZ(), 5, 0.3, 0.3, 0.3, 0);
        }
    }

    // ---------------------------------------------------------------- attacks

    @Override
    protected @Nullable TimedAttack chooseAttack(LivingEntity target, double distance) {
        if (distance <= BITE.reach()) return BITE;
        if (distance >= 4 && distance <= SPIT.reach() && random.nextInt(3) == 0) return SPIT;
        return null;
    }

    @Override
    protected void onHit(TimedAttack a, LivingEntity target) {
        if (a == SPIT) {
            SlingStone.throwAt(this, target, (float) getAttributeValue(Attributes.ATTACK_DAMAGE), new ItemStack(Items.SWEET_BERRIES), 1.2f, 6.0f);
            return;
        }
        super.onHit(a, target);
    }

    @Override protected List<TimedAttack> attacks() { return List.of(BITE, SPIT); }
    @Override protected List<String> extraAnimations() { return List.of("emerge", "heal_pulse"); }
    @Override protected boolean playsHurtAnimation() { return !isBuried(); }
    @Override protected int deathTicks() { return 20; }

    @Override
    protected RawAnimation baseAnimation(AnimationState<? extends CrownfallMob> state) {
        if (isBuried()) return hold("burrow");
        return state.isMoving() ? loop("walk") : loop("idle");
    }

    @Override protected SoundEvent getHurtSound(DamageSource source) { return null; }
    @Override protected SoundEvent getDeathSound() { return net.minecraft.sounds.SoundEvents.AZALEA_LEAVES_BREAK; }
}

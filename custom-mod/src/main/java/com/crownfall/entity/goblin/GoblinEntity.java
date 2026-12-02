package com.crownfall.entity.goblin;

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
import net.minecraft.util.RandomSource;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.SpawnGroupData;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.ai.util.DefaultRandomPos;
import net.minecraft.world.entity.animal.IronGolem;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.npc.AbstractVillager;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;
import software.bernie.geckolib.core.animation.AnimationState;
import software.bernie.geckolib.core.animation.RawAnimation;

import java.util.EnumSet;
import java.util.List;

/**
 * Goblins (goblin.md): small, fast warband pests in three variants. Cutters run in and stab, slingers
 * keep 8 to 12 blocks away and throw stones, drummers stay back and drum the others into a frenzy
 * (Speed I and Strength I). Kill the drummer and the rest panic and run away screaming.
 */
public class GoblinEntity extends CrownfallMob {
    public enum Variant {
        CUTTER("cutter", 12, 3.0, 50), SLINGER("slinger", 10, 2.0, 30), DRUMMER("drummer", 14, 2.0, 20);

        public final String id;
        final double health;
        final double damage;
        final int weight;

        Variant(String id, double health, double damage, int weight) {
            this.id = id;
            this.health = health;
            this.damage = damage;
            this.weight = weight;
        }

        static Variant byId(String id) {
            for (Variant v : values()) if (v.id.equals(id)) return v;
            return CUTTER;
        }
    }

    public static final TimedAttack STAB = TimedAttack.melee("attack_stab", 14, 7, 1.2, 1.0, 0, 8);
    /** Reach here is the longest throw; the stone flies as a projectile. */
    public static final TimedAttack SLING = TimedAttack.melee("sling_throw", 28, 22, 14, 1.0, 0, 16);
    public static final int DRUM_INTERVAL = 40;
    public static final double DRUM_RADIUS = 10;
    public static final double PANIC_RADIUS = 16;
    public static final int PANIC_TICKS = 120;

    private static final EntityDataAccessor<Integer> DATA_VARIANT = SynchedEntityData.defineId(GoblinEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> DATA_PANIC = SynchedEntityData.defineId(GoblinEntity.class, EntityDataSerializers.INT);

    public GoblinEntity(EntityType<? extends Monster> type, Level level) {
        super(type, level, "goblin");
        xpReward = 4;
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 12)
                .add(Attributes.ATTACK_DAMAGE, 3)
                .add(Attributes.MOVEMENT_SPEED, 0.32)
                .add(Attributes.FOLLOW_RANGE, 24);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(DATA_VARIANT, 0);
        entityData.define(DATA_PANIC, 0);
    }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(0, new FloatGoal(this));
        goalSelector.addGoal(1, new PanicGoal());
        goalSelector.addGoal(2, new VariantAttackGoal(Variant.CUTTER, 1.2, 0, 0));
        goalSelector.addGoal(2, new VariantAttackGoal(Variant.SLINGER, 1.0, 8, 12));
        goalSelector.addGoal(2, new VariantAttackGoal(Variant.DRUMMER, 1.0, 6, 10));
        goalSelector.addGoal(5, new WaterAvoidingRandomStrollGoal(this, 0.9));
        goalSelector.addGoal(6, new LookAtPlayerGoal(this, Player.class, 8.0f));
        goalSelector.addGoal(7, new RandomLookAroundGoal(this));
        targetSelector.addGoal(1, new HurtByTargetGoal(this, GoblinEntity.class).setAlertOthers(GoblinEntity.class));
        targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, true));
        targetSelector.addGoal(3, new NearestAttackableTargetGoal<>(this, AbstractVillager.class, false));
        targetSelector.addGoal(4, new NearestAttackableTargetGoal<>(this, IronGolem.class, true));
    }

    // ---------------------------------------------------------------- variant

    public Variant getVariant() {
        return Variant.values()[Math.floorMod(entityData.get(DATA_VARIANT), Variant.values().length)];
    }

    public void setVariant(Variant v) {
        entityData.set(DATA_VARIANT, v.ordinal());
        getAttribute(Attributes.MAX_HEALTH).setBaseValue(v.health);
        getAttribute(Attributes.ATTACK_DAMAGE).setBaseValue(v.damage);
        setHealth(getMaxHealth());
    }

    public static Variant randomVariant(RandomSource random) {
        int total = 0;
        for (Variant v : Variant.values()) total += v.weight;
        int roll = random.nextInt(total);
        for (Variant v : Variant.values()) {
            if ((roll -= v.weight) < 0) return v;
        }
        return Variant.CUTTER;
    }

    @Override
    public SpawnGroupData finalizeSpawn(ServerLevelAccessor level, DifficultyInstance difficulty, MobSpawnType reason,
                                        @Nullable SpawnGroupData data, @Nullable CompoundTag tag) {
        SpawnGroupData result = super.finalizeSpawn(level, difficulty, reason, data, tag);
        // A pack gets at most one drummer: the first goblin of a natural group may be one, the rest are not.
        Variant v = randomVariant(random);
        if (data instanceof Pack pack) {
            if (v == Variant.DRUMMER) v = random.nextBoolean() ? Variant.CUTTER : Variant.SLINGER;
        } else {
            result = new Pack();
        }
        setVariant(v);
        return result;
    }

    private static final class Pack implements SpawnGroupData {}

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putString("Variant", getVariant().id);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        if (tag.contains("Variant")) {
            float health = getHealth();
            setVariant(Variant.byId(tag.getString("Variant")));
            if (tag.contains("Health")) setHealth(health);
        }
    }

    @Override
    protected ResourceLocation getDefaultLootTable() {
        return ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, "entities/goblin/" + getVariant().id);
    }

    // ---------------------------------------------------------------- panic and drums

    public boolean isPanicking() { return entityData.get(DATA_PANIC) > 0; }

    public void panic(int ticks) {
        entityData.set(DATA_PANIC, Math.max(entityData.get(DATA_PANIC), ticks));
        stopAttack();
    }

    @Override
    public void aiStep() {
        super.aiStep();
        if (level().isClientSide || !isAlive()) return;
        int panic = entityData.get(DATA_PANIC);
        if (panic > 0) entityData.set(DATA_PANIC, panic - 1);
        LivingEntity target = getTarget();
        if (getVariant() == Variant.DRUMMER && target != null && panic == 0 && tickCount % DRUM_INTERVAL == 0) drum();
        if (target != null && !isAttacking() && panic == 0 && distanceTo(target) > 6 && random.nextInt(240) == 0) triggerAnim("action", "taunt");
    }

    /** Speed I and Strength I for every goblin within 10 blocks (the drummer too). */
    public void drum() {
        for (GoblinEntity g : level().getEntitiesOfClass(GoblinEntity.class, getBoundingBox().inflate(DRUM_RADIUS), LivingEntity::isAlive)) {
            g.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, DRUM_INTERVAL + 20, 0, false, true));
            g.addEffect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, DRUM_INTERVAL + 20, 0, false, true));
        }
    }

    @Override
    public void die(DamageSource source) {
        super.die(source);
        if (!level().isClientSide && getVariant() == Variant.DRUMMER) {
            for (GoblinEntity g : level().getEntitiesOfClass(GoblinEntity.class, getBoundingBox().inflate(PANIC_RADIUS), e -> e != this && e.isAlive())) {
                g.panic(PANIC_TICKS);
                g.playSound(ModSounds.GOBLIN_SCREECH.get(), 1.0f, 1.3f);
            }
        }
    }

    // ---------------------------------------------------------------- attacks

    @Override
    protected @Nullable TimedAttack chooseAttack(LivingEntity target, double distance) {
        return switch (getVariant()) {
            case CUTTER -> distance <= STAB.reach() ? STAB : null;
            case SLINGER -> distance <= SLING.reach() ? SLING : null;
            case DRUMMER -> distance <= STAB.reach() ? STAB : null; // a drumstick poke when cornered
        };
    }

    @Override
    protected List<TimedAttack> attacks() { return List.of(STAB, SLING); }

    @Override
    protected List<String> extraAnimations() { return List.of("taunt"); }

    @Override
    protected void onHit(TimedAttack a, LivingEntity target) {
        if (a != SLING) {
            super.onHit(a, target);
            return;
        }
        SlingStone stone = new SlingStone(level(), this, (float) getAttributeValue(Attributes.ATTACK_DAMAGE) * 2);
        double dx = target.getX() - getX();
        double dz = target.getZ() - getZ();
        double dy = target.getY(0.4) - stone.getY();
        double flat = Math.sqrt(dx * dx + dz * dz);
        stone.shoot(dx, dy + flat * 0.12, dz, 1.3f, 5.0f);
        level().addFreshEntity(stone);
    }

    @Override
    protected int deathTicks() { return 20; }

    // ---------------------------------------------------------------- animation

    @Override
    protected RawAnimation baseAnimation(AnimationState<? extends CrownfallMob> state) {
        if (isPanicking()) return loop("flee_panic");
        if (getVariant() == Variant.DRUMMER && isAggressive() && !state.isMoving()) return loop("drum_beat");
        if (state.isMoving()) return isAggressive() ? loop("run") : loop("walk");
        return loop("idle");
    }

    @Override protected SoundEvent getAmbientSound() { return ModSounds.GOBLIN_GIGGLE.get(); }
    @Override protected SoundEvent getHurtSound(DamageSource source) { return null; } // the hurt animation screeches
    @Override protected SoundEvent getDeathSound() { return ModSounds.GOBLIN_SCREECH.get(); }
    @Override public float getVoicePitch() { return super.getVoicePitch() * 1.5f; }

    // ---------------------------------------------------------------- goals

    /** The chase-and-attack goal for one variant (each variant keeps its own distance). */
    private final class VariantAttackGoal extends TimedAttackGoal {
        private final Variant variant;

        VariantAttackGoal(Variant variant, double speed, double keepAway, double maxRange) {
            super(GoblinEntity.this, speed, keepAway, maxRange);
            this.variant = variant;
        }

        @Override
        public boolean canUse() {
            return getVariant() == variant && !isPanicking() && super.canUse();
        }

        @Override
        public boolean canContinueToUse() {
            return getVariant() == variant && !isPanicking() && super.canContinueToUse();
        }
    }

    /** Runs away from the nearest player (or anywhere) while the panic lasts. */
    private final class PanicGoal extends Goal {
        PanicGoal() { setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK)); }

        @Override public boolean canUse() { return isPanicking(); }

        @Override
        public void tick() {
            if (getNavigation().isInProgress() && random.nextInt(10) != 0) return;
            Player p = level().getNearestPlayer(GoblinEntity.this, 24);
            Vec3 to = p != null ? DefaultRandomPos.getPosAway(GoblinEntity.this, 12, 5, p.position())
                    : DefaultRandomPos.getPos(GoblinEntity.this, 10, 5);
            if (to != null) getNavigation().moveTo(to.x, to.y, to.z, 1.5);
        }

        @Override public void stop() { getNavigation().stop(); }
    }
}

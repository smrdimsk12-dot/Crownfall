package com.crownfall.entity.hollowhost;

import com.crownfall.Crownfall;
import com.crownfall.entity.common.CrownfallMob;
import com.crownfall.entity.common.TimedAttack;
import com.crownfall.entity.common.TimedAttackGoal;
import com.crownfall.registry.ModEntities;
import com.crownfall.registry.ModSounds;
import net.minecraft.core.BlockPos;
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
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.MobType;
import net.minecraft.world.entity.Pose;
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
import net.minecraft.world.level.storage.loot.BuiltInLootTables;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;
import software.bernie.geckolib.core.animation.AnimationState;
import software.bernie.geckolib.core.animation.RawAnimation;

import java.util.List;

/**
 * The Hollow Host (hollow-host.md): the Hollow Emperor's army, empty armor with a cold teal light inside. One
 * model, two variants with their own gear bones:
 * <ul>
 *   <li><b>Hollow Knight</b> (1.15x): the front line. A heavy cut (glints: parry it), an unblockable shield bash
 *       (roll), and a tower shield that stops hits from the front while it isn't swinging. Knights standing
 *       together plant their shields in a wall.</li>
 *   <li><b>Hollow Squire</b>: the second line. A long spear thrust from behind the knights (glints), and once per
 *       life it raises its lantern to call the Host: every soldier within 24 blocks joins in and, if few are near,
 *       one more knight climbs out of the ground.</li>
 * </ul>
 * Soldiers raised by a boss ({@link #summon}) salute first, drop nothing and fade when the fight ends.
 */
public class HollowSoldierEntity extends CrownfallMob {
    public enum Variant {
        KNIGHT("hollow_knight", 1.15f), SQUIRE("hollow_squire", 1.0f);

        public final String texture;
        public final float scale;

        Variant(String texture, float scale) {
            this.texture = texture;
            this.scale = scale;
        }
    }

    // Hit times from the animation table (hollow-host.md §7; 20 ticks = 1 s).
    public static final TimedAttack CUT = TimedAttack.blockable("attack_cut", 22, 10, 1.8, 1.0, 0.3, 14);
    public static final TimedAttack BASH = TimedAttack.melee("shield_bash", 20, 9, 1.4, 0.7, 1.2, 40);
    public static final TimedAttack THRUST = TimedAttack.blockable("attack_thrust", 20, 11, 3.4, 1.0, 0.2, 16);
    public static final TimedAttack LANTERN = TimedAttack.melee("raise_lantern", 40, 24, 32, 0, 0, 40);
    public static final int SALUTE_TICKS = 40;
    public static final int BLOCK_TICKS = 16;
    public static final int DEATH_TICKS = 32;
    public static final double CALL_RANGE = 24;
    /** A squire's lantern raises another knight only while fewer soldiers than this are near. */
    public static final int CALL_MAX_NEAR = 5;

    private static final EntityDataAccessor<Integer> DATA_VARIANT = SynchedEntityData.defineId(HollowSoldierEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Boolean> DATA_BLOCKING = SynchedEntityData.defineId(HollowSoldierEntity.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Boolean> DATA_FORMATION = SynchedEntityData.defineId(HollowSoldierEntity.class, EntityDataSerializers.BOOLEAN);

    private int blockTicks;
    private int saluteTicks;
    private boolean lanternUsed;
    private boolean summoned;

    public HollowSoldierEntity(EntityType<? extends Monster> type, Level level) {
        super(type, level, "hollow_soldier");
        xpReward = 15;
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 60)
                .add(Attributes.ATTACK_DAMAGE, 11)
                .add(Attributes.ARMOR, 12)
                .add(Attributes.ARMOR_TOUGHNESS, 4)
                .add(Attributes.MOVEMENT_SPEED, 0.24)
                .add(Attributes.KNOCKBACK_RESISTANCE, 0.6)
                .add(Attributes.FOLLOW_RANGE, 32);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(DATA_VARIANT, 0);
        entityData.define(DATA_BLOCKING, false);
        entityData.define(DATA_FORMATION, false);
    }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(0, new FloatGoal(this));
        goalSelector.addGoal(2, new TimedAttackGoal(this, 1.0));
        goalSelector.addGoal(5, new WaterAvoidingRandomStrollGoal(this, 0.6));
        goalSelector.addGoal(6, new LookAtPlayerGoal(this, Player.class, 12.0f));
        goalSelector.addGoal(7, new RandomLookAroundGoal(this));
        targetSelector.addGoal(1, new HurtByTargetGoal(this, HollowSoldierEntity.class).setAlertOthers(HollowSoldierEntity.class));
        targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, true));
        targetSelector.addGoal(3, new NearestAttackableTargetGoal<>(this, IronGolem.class, true));
    }

    @Override public MobType getMobType() { return MobType.UNDEAD; }

    // ---------------------------------------------------------------- variant

    public Variant getVariant() { return Variant.values()[Math.floorMod(entityData.get(DATA_VARIANT), 2)]; }
    public boolean isKnight() { return getVariant() == Variant.KNIGHT; }

    public void setVariant(Variant v) {
        applyVariant(v);
        setHealth(getMaxHealth());
    }

    private void applyVariant(Variant v) {
        entityData.set(DATA_VARIANT, v.ordinal());
        if (v == Variant.SQUIRE) {
            getAttribute(Attributes.MAX_HEALTH).setBaseValue(45);
            getAttribute(Attributes.ARMOR).setBaseValue(6);
            getAttribute(Attributes.ATTACK_DAMAGE).setBaseValue(10);
            getAttribute(Attributes.MOVEMENT_SPEED).setBaseValue(0.26);
        } else {
            getAttribute(Attributes.MAX_HEALTH).setBaseValue(60);
            getAttribute(Attributes.ARMOR).setBaseValue(12);
            getAttribute(Attributes.ATTACK_DAMAGE).setBaseValue(11);
            getAttribute(Attributes.MOVEMENT_SPEED).setBaseValue(0.24);
        }
        refreshDimensions();
    }

    @Override
    public void onSyncedDataUpdated(EntityDataAccessor<?> key) {
        super.onSyncedDataUpdated(key);
        if (DATA_VARIANT.equals(key)) refreshDimensions();
    }

    @Override
    public EntityDimensions getDimensions(Pose pose) {
        return super.getDimensions(pose).scale(getVariant().scale);
    }

    public String textureName() { return getVariant().texture; }
    @Nullable public String glowTexture() { return isDeadOrDying() ? null : getVariant().texture + "_glow"; } // the light goes out

    /** The gear bones each variant shows (hollow-host.md §1). */
    public boolean shows(String bone) {
        boolean knight = isKnight();
        return switch (bone) {
            case "great_helm", "pauldrons", "cape", "longsword", "tower_shield" -> knight;
            case "hood", "spear", "lantern" -> !knight;
            default -> true;
        };
    }

    public boolean isBlocking() { return entityData.get(DATA_BLOCKING); }
    public boolean inFormation() { return entityData.get(DATA_FORMATION); }
    public boolean isSaluting() { return saluteTicks > 0; }
    public boolean isSummoned() { return summoned; }
    public boolean lanternUsed() { return lanternUsed; }

    @Override
    public SpawnGroupData finalizeSpawn(ServerLevelAccessor level, DifficultyInstance difficulty, MobSpawnType reason,
                                        @Nullable SpawnGroupData data, @Nullable CompoundTag tag) {
        setVariant(random.nextFloat() < 0.6f ? Variant.KNIGHT : Variant.SQUIRE);
        return super.finalizeSpawn(level, difficulty, reason, data, tag);
    }

    /**
     * Raises a soldier for a boss (or a squire's lantern) at a spot. It salutes, then marches; it drops nothing
     * and stays until the fight is over. Returns null if it could not be placed.
     */
    @Nullable
    public static HollowSoldierEntity summon(ServerLevel level, BlockPos at, Variant variant, @Nullable LivingEntity target, boolean salute) {
        HollowSoldierEntity s = ModEntities.HOLLOW_SOLDIER.get().create(level);
        if (s == null) return null;
        s.moveTo(at.getX() + 0.5, at.getY(), at.getZ() + 0.5, level.random.nextFloat() * 360f, 0);
        s.finalizeSpawn(level, level.getCurrentDifficultyAt(at), MobSpawnType.MOB_SUMMONED, null, null);
        s.setVariant(variant);
        s.summoned = true;
        s.xpReward = 0;
        s.setPersistenceRequired();
        if (target != null) s.setTarget(target);
        if (salute) s.salute();
        level.addFreshEntity(s);
        level.sendParticles(ParticleTypes.SOUL, s.getX(), s.getY() + 0.3, s.getZ(), 14, 0.4, 0.2, 0.4, 0.02);
        return s;
    }

    /** Stands to attention and salutes (2 s) before it moves. */
    public void salute() {
        saluteTicks = SALUTE_TICKS;
        triggerAnim("action", "salute");
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putString("Variant", isKnight() ? "knight" : "squire");
        tag.putBoolean("Summoned", summoned);
        tag.putBoolean("LanternUsed", lanternUsed);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        if (tag.contains("Variant")) applyVariant("squire".equals(tag.getString("Variant")) ? Variant.SQUIRE : Variant.KNIGHT);
        summoned = tag.getBoolean("Summoned");
        lanternUsed = tag.getBoolean("LanternUsed");
    }

    @Override
    protected ResourceLocation getDefaultLootTable() {
        return summoned ? BuiltInLootTables.EMPTY : ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, "entities/hollow_soldier");
    }

    // ---------------------------------------------------------------- behaviour

    @Override
    protected boolean isImmobile() {
        return super.isImmobile() || saluteTicks > 0;
    }

    @Override
    protected void customServerAiStep() {
        super.customServerAiStep();
        if (saluteTicks > 0) {
            saluteTicks--;
            getNavigation().stop();
        }
        if (blockTicks > 0 && --blockTicks == 0) entityData.set(DATA_BLOCKING, false);
        if (tickCount % 10 == 0) entityData.set(DATA_FORMATION, isKnight() && wantsShieldWall());
    }

    /** Knights with a target close and another knight beside them plant their shields. */
    private boolean wantsShieldWall() {
        LivingEntity t = getTarget();
        if (t == null || isAttacking() || distanceTo(t) > 8 || distanceTo(t) < 2.5) return false;
        return !level().getEntitiesOfClass(HollowSoldierEntity.class, getBoundingBox().inflate(3),
                s -> s != this && s.isAlive() && s.isKnight()).isEmpty();
    }

    @Override
    protected boolean hasHurtAnimation() { return false; } // no flinch: they don't feel it

    @Override
    public boolean hurt(DamageSource source, float amount) {
        if (level().isClientSide || isInvulnerableTo(source)) return super.hurt(source, amount);
        if (source.getEntity() instanceof HollowSoldierEntity || source.getEntity() instanceof com.crownfall.entity.common.ArenaBoss) return false;
        if (canBlock(source)) {
            Entity attacker = source.getEntity();
            if (!(attacker instanceof LivingEntity l && l.getMainHandItem().getItem() instanceof AxeItem)) {
                level().playSound(null, getX(), getY(), getZ(), SoundEvents.SHIELD_BLOCK, SoundSource.HOSTILE, 1.0f, 0.8f);
                entityData.set(DATA_BLOCKING, true);
                blockTicks = BLOCK_TICKS;
                if (attacker instanceof LivingEntity l && l.distanceTo(this) < 3) l.knockback(0.4, getX() - l.getX(), getZ() - l.getZ());
                return false;
            }
        }
        return super.hurt(source, amount);
    }

    /** A knight not mid-swing stops hits coming at its front (an axe knocks the shield aside). */
    public boolean canBlock(DamageSource source) {
        if (!isKnight() || isAttacking() || isDeadOrDying()) return false;
        if (source.is(DamageTypeTags.BYPASSES_ARMOR) || source.is(DamageTypeTags.BYPASSES_SHIELD)) return false;
        Vec3 from = source.getSourcePosition();
        if (from == null) return false;
        Vec3 view = getViewVector(1.0f);
        Vec3 to = new Vec3(from.x - getX(), 0, from.z - getZ());
        if (to.lengthSqr() < 1.0E-4) return false;
        return new Vec3(view.x, 0, view.z).normalize().dot(to.normalize()) > 0.35;
    }

    @Override
    protected @Nullable TimedAttack chooseAttack(LivingEntity target, double distance) {
        if (isSaluting()) return null;
        if (isKnight()) {
            if (distance <= BASH.reach() && random.nextInt(4) == 0) return BASH;
            return distance <= CUT.reach() ? CUT : null;
        }
        if (!lanternUsed && !summoned && distance > 4 && distance < 14 && random.nextInt(3) == 0) return LANTERN;
        return distance <= THRUST.reach() ? THRUST : null;
    }

    @Override
    public void startAttack(TimedAttack a) {
        entityData.set(DATA_BLOCKING, false);
        blockTicks = 0;
        if (a == LANTERN) lanternUsed = true;
        super.startAttack(a);
    }

    @Override
    protected void onHit(TimedAttack a, LivingEntity target) {
        if (a == LANTERN) {
            callTheHost(target);
            return;
        }
        super.onHit(a, target);
    }

    /** The lantern call: every soldier near joins the fight, and if few are near another knight rises. Public for GameTests. */
    public int callTheHost(@Nullable LivingEntity target) {
        if (!(level() instanceof ServerLevel sl)) return 0;
        playSound(ModSounds.HOLLOW_SOLDIER_HUM.get(), 2.0f, 0.7f);
        sl.sendParticles(ParticleTypes.SOUL_FIRE_FLAME, getX(), getY() + 2.4, getZ(), 20, 0.3, 0.3, 0.3, 0.03);
        List<HollowSoldierEntity> near = sl.getEntitiesOfClass(HollowSoldierEntity.class, getBoundingBox().inflate(CALL_RANGE),
                s -> s != this && s.isAlive());
        for (HollowSoldierEntity s : near) if (target != null && s.getTarget() == null) s.setTarget(target);
        int raised = 0;
        if (near.size() + 1 < CALL_MAX_NEAR) {
            Vec3 back = getViewVector(1.0f).multiply(-2, 0, -2);
            BlockPos at = BlockPos.containing(position().add(back));
            if (summon(sl, at, Variant.KNIGHT, target, false) != null) raised++;
        }
        return raised;
    }

    @Override
    protected List<TimedAttack> attacks() { return List.of(CUT, BASH, THRUST, LANTERN); }

    @Override
    protected List<String> extraAnimations() { return List.of("salute"); }

    @Override
    protected int deathTicks() { return DEATH_TICKS; }

    @Override
    protected void tickDeath() {
        if (!level().isClientSide && deathTime == 20 && level() instanceof ServerLevel sl) {
            sl.sendParticles(ParticleTypes.SOUL, getX(), getY() + 1.6, getZ(), 6, 0.15, 0.3, 0.15, 0.04); // a teal wisp rises
        }
        super.tickDeath();
    }

    @Override
    protected RawAnimation baseAnimation(AnimationState<? extends CrownfallMob> state) {
        if (isKnight() && (isBlocking() || inFormation()) && !state.isMoving()) return hold("shield_wall");
        return state.isMoving() ? loop("march") : loop("idle");
    }

    @Override protected SoundEvent getHurtSound(DamageSource source) { return ModSounds.HOLLOW_SOLDIER_CLANK.get(); }
    @Override protected SoundEvent getDeathSound() { return null; } // the death animation fades out
    @Override protected SoundEvent getAmbientSound() { return null; } // the idle animation hums
}

package com.crownfall.entity.captain;

import com.crownfall.Crownfall;
import com.crownfall.entity.bandit.BanditEntity;
import com.crownfall.entity.common.CrownfallMob;
import com.crownfall.entity.common.TimedAttack;
import com.crownfall.entity.common.TimedAttackGoal;
import com.crownfall.registry.ModEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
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
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.animal.IronGolem;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.levelgen.Heightmap;
import org.jetbrains.annotations.Nullable;
import software.bernie.geckolib.core.animation.AnimationState;
import software.bernie.geckolib.core.animation.RawAnimation;
import net.minecraft.sounds.SoundEvents;

import java.util.List;

/**
 * The Bandit Captain (bandit-captain.md): a show-off leading 2 to 4 bandits on the road. A heavy
 * falchion (sword work: it glints and can be parried), a dirty kick that knocks a raised shield aside,
 * and a warhorn that gives every bandit within 16 blocks Speed I and Strength I for 10 s. It blows the
 * horn when a fight starts and again below half health. 8 % are Warlords: tougher, in red finery.
 */
public class BanditCaptainEntity extends CrownfallMob {
    public static final TimedAttack FALCHION = TimedAttack.blockable("attack_falchion", 20, 10, 1.6, 1.0, 0.3, 14);
    public static final TimedAttack KICK = TimedAttack.melee("attack_kick", 16, 8, 1.3, 0.6, 1.5, 20);
    /** The horn call: the "hit" is the moment the rally lands. */
    public static final TimedAttack HORN = TimedAttack.melee("horn_rally", 40, 20, 64, 0, 0, 10);
    public static final double RALLY_RADIUS = 16;
    public static final int RALLY_TICKS = 200;
    public static final float WARLORD_CHANCE = 0.08f;

    private static final EntityDataAccessor<Boolean> DATA_WARLORD = SynchedEntityData.defineId(BanditCaptainEntity.class, EntityDataSerializers.BOOLEAN);
    private int hornsBlown;

    public BanditCaptainEntity(EntityType<? extends Monster> type, Level level) {
        super(type, level, "bandit_captain");
        xpReward = 15;
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 45)
                .add(Attributes.ATTACK_DAMAGE, 6)
                .add(Attributes.ARMOR, 4)
                .add(Attributes.MOVEMENT_SPEED, 0.28)
                .add(Attributes.KNOCKBACK_RESISTANCE, 0.3)
                .add(Attributes.FOLLOW_RANGE, 32);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(DATA_WARLORD, false);
    }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(0, new FloatGoal(this));
        goalSelector.addGoal(2, new TimedAttackGoal(this, 1.1));
        goalSelector.addGoal(5, new WaterAvoidingRandomStrollGoal(this, 0.8));
        goalSelector.addGoal(6, new LookAtPlayerGoal(this, Player.class, 10.0f));
        goalSelector.addGoal(7, new RandomLookAroundGoal(this));
        targetSelector.addGoal(1, new HurtByTargetGoal(this, BanditEntity.class, BanditCaptainEntity.class)
                .setAlertOthers(BanditEntity.class, BanditCaptainEntity.class));
        targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, true));
        targetSelector.addGoal(3, new NearestAttackableTargetGoal<>(this, IronGolem.class, true));
    }

    // ---------------------------------------------------------------- warlord

    public boolean isWarlord() { return entityData.get(DATA_WARLORD); }

    public void setWarlord(boolean warlord) {
        entityData.set(DATA_WARLORD, warlord);
        getAttribute(Attributes.MAX_HEALTH).setBaseValue(warlord ? 70 : 45);
        getAttribute(Attributes.ATTACK_DAMAGE).setBaseValue(warlord ? 8 : 6);
        setHealth(getMaxHealth());
        xpReward = warlord ? 30 : 15;
    }

    @Override
    public SpawnGroupData finalizeSpawn(ServerLevelAccessor level, DifficultyInstance difficulty, MobSpawnType reason,
                                        @Nullable SpawnGroupData data, @Nullable CompoundTag tag) {
        SpawnGroupData result = super.finalizeSpawn(level, difficulty, reason, data, tag);
        setWarlord(random.nextFloat() < WARLORD_CHANCE);
        if (reason == MobSpawnType.NATURAL || reason == MobSpawnType.CHUNK_GENERATION) spawnEscort(level, difficulty, reason);
        return result;
    }

    /** A captain on the road never walks alone: 2 to 4 bandits (3 to 5 for a Warlord) around it. */
    private void spawnEscort(ServerLevelAccessor level, DifficultyInstance difficulty, MobSpawnType reason) {
        int count = 2 + random.nextInt(3) + (isWarlord() ? 1 : 0);
        for (int i = 0; i < count; i++) {
            BanditEntity b = ModEntities.BANDIT.get().create(level.getLevel());
            if (b == null) continue;
            int x = getBlockX() + random.nextInt(7) - 3;
            int z = getBlockZ() + random.nextInt(7) - 3;
            int y = level.getHeight(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, x, z);
            if (Math.abs(y - getBlockY()) > 4) continue;
            b.moveTo(x + 0.5, y, z + 0.5, random.nextFloat() * 360, 0);
            if (!level.noCollision(b)) continue;
            b.finalizeSpawn(level, difficulty, reason, null, null);
            b.setPersistenceRequired();
            level.addFreshEntityWithPassengers(b);
        }
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putBoolean("Warlord", isWarlord());
        tag.putInt("HornsBlown", hornsBlown);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        if (tag.contains("Warlord")) {
            float health = getHealth();
            setWarlord(tag.getBoolean("Warlord"));
            if (tag.contains("Health")) setHealth(health);
        }
        hornsBlown = tag.getInt("HornsBlown");
    }

    @Override
    protected ResourceLocation getDefaultLootTable() {
        return ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, isWarlord() ? "entities/bandit_captain_warlord" : "entities/bandit_captain");
    }

    // ---------------------------------------------------------------- attacks

    @Override
    protected @Nullable TimedAttack chooseAttack(LivingEntity target, double distance) {
        if (hornsBlown == 0 || (hornsBlown == 1 && getHealth() < getMaxHealth() / 2)) return HORN;
        if (distance > FALCHION.reach()) return null;
        // A raised shield invites the kick; otherwise the falchion, with the odd kick to keep players honest.
        if (distance <= KICK.reach() && (shieldUp(target) || random.nextInt(4) == 0)) return KICK;
        return FALCHION;
    }

    @Override
    public void startAttack(TimedAttack a) {
        if (a == HORN) hornsBlown++;
        super.startAttack(a);
    }

    @Override
    protected List<TimedAttack> attacks() { return List.of(FALCHION, KICK, HORN); }

    @Override
    protected List<String> extraAnimations() { return List.of("taunt"); }

    @Override
    protected void onHit(TimedAttack a, LivingEntity target) {
        if (a == HORN) {
            rally();
            return;
        }
        if (a == KICK && target instanceof Player p && shieldUp(p)
                && distanceTo(p) - getBbWidth() / 2 - p.getBbWidth() / 2 <= KICK.reach() + HIT_GRACE) {
            p.disableShield(true); // the boot knocks the shield aside, then the kick lands
        }
        super.onHit(a, target);
    }

    private static boolean shieldUp(LivingEntity e) {
        return e.isUsingItem() && e.getUseItem().canPerformAction(net.minecraftforge.common.ToolActions.SHIELD_BLOCK);
    }

    /** Speed I and Strength I for every bandit and captain within 16 blocks. */
    public void rally() {
        for (LivingEntity e : level().getEntitiesOfClass(LivingEntity.class, getBoundingBox().inflate(RALLY_RADIUS),
                e -> e.isAlive() && (e instanceof BanditEntity || e instanceof BanditCaptainEntity))) {
            e.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, RALLY_TICKS, 0));
            e.addEffect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, RALLY_TICKS, 0));
        }
    }

    @Override
    public boolean doHurtTarget(net.minecraft.world.entity.Entity target) {
        boolean hit = super.doHurtTarget(target);
        if (hit && target instanceof Player p && !p.isAlive()) triggerAnim("action", "taunt");
        return hit;
    }

    @Override
    public void aiStep() {
        super.aiStep();
        LivingEntity t = getTarget();
        if (!level().isClientSide && t != null && !isAttacking() && distanceTo(t) > 8 && random.nextInt(300) == 0) triggerAnim("action", "taunt");
    }

    @Override
    protected int deathTicks() { return 28; }

    @Override
    protected RawAnimation baseAnimation(AnimationState<? extends CrownfallMob> state) {
        if (state.isMoving()) return isAggressive() ? loop("run") : loop("walk");
        return loop("idle");
    }

    // Hurt and death sounds come from the animations' sound keyframes (entity.bandit_captain.hurt / .death).
    @Override protected SoundEvent getHurtSound(DamageSource source) { return null; }
    @Override protected SoundEvent getDeathSound() { return null; }
    @Override protected SoundEvent getAmbientSound() { return SoundEvents.PILLAGER_AMBIENT; }
}

package com.crownfall.entity.cultist;

import com.crownfall.Crownfall;
import com.crownfall.entity.common.CrownfallMob;
import com.crownfall.entity.common.TimedAttack;
import com.crownfall.entity.common.TimedAttackGoal;
import com.crownfall.entity.cryptlantern.CryptLanternEntity;
import com.crownfall.registry.ModEntities;
import com.crownfall.registry.ModSounds;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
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
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;
import software.bernie.geckolib.core.animation.AnimationState;
import software.bernie.geckolib.core.animation.RawAnimation;

import java.util.List;

/**
 * Hollow cultists (hollow-cultist.md): masked, faceless servants of the Hollow Crown. Acolytes keep their
 * distance and throw teal bolts, and run when you close in. Priests also curse you (weakness and slowness)
 * and call crypt lanterns to their side. With no one to fight, cultists set at their posts chant.
 */
public class HollowCultistEntity extends CrownfallMob {
    public static final TimedAttack BOLT = TimedAttack.melee("cast_bolt", 24, 14, 14, 0.9, 0, 30);
    public static final TimedAttack CURSE = TimedAttack.melee("cast_curse", 36, 22, 12, 0, 0, 160);
    public static final TimedAttack SUMMON = TimedAttack.melee("summon_wisps", 48, 32, 16, 0, 0, 400);
    /** Lanterns a priest can have out at once. */
    public static final int MAX_WISPS = 3;
    private static final EntityDataAccessor<Integer> DATA_VARIANT = SynchedEntityData.defineId(HollowCultistEntity.class, EntityDataSerializers.INT);

    public enum Variant { ACOLYTE, PRIEST }

    public HollowCultistEntity(EntityType<? extends Monster> type, Level level) {
        super(type, level, "hollow_cultist");
        xpReward = 14;
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 40)
                .add(Attributes.ATTACK_DAMAGE, 9)
                .add(Attributes.ARMOR, 4)
                .add(Attributes.MOVEMENT_SPEED, 0.25)
                .add(Attributes.FOLLOW_RANGE, 24);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(DATA_VARIANT, 0);
    }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(2, new TimedAttackGoal(this, 1.1, 6, 14));
        goalSelector.addGoal(5, new RandomStrollGoal(this, 0.6));
        goalSelector.addGoal(6, new LookAtPlayerGoal(this, Player.class, 10.0f));
        goalSelector.addGoal(7, new RandomLookAroundGoal(this));
        targetSelector.addGoal(1, new HurtByTargetGoal(this));
        targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, true));
    }

    public Variant getVariant() { return Variant.values()[Math.floorMod(entityData.get(DATA_VARIANT), 2)]; }
    public void setVariant(Variant v) { entityData.set(DATA_VARIANT, v.ordinal()); }
    public boolean isPriest() { return getVariant() == Variant.PRIEST; }
    public String textureName() { return isPriest() ? "hollow_priest" : "hollow_acolyte"; }

    /** An acolyte with a player within 5 blocks runs (it backs away from you). */
    public boolean isFleeing() {
        return !isPriest() && getTarget() != null && distanceTo(getTarget()) < 5 && !isAttacking();
    }

    @Override
    public SpawnGroupData finalizeSpawn(ServerLevelAccessor level, DifficultyInstance difficulty, MobSpawnType reason,
                                        @Nullable SpawnGroupData data, @Nullable CompoundTag tag) {
        setVariant(random.nextFloat() < 0.25f ? Variant.PRIEST : Variant.ACOLYTE);
        if (isPriest()) {
            getAttribute(Attributes.MAX_HEALTH).setBaseValue(56);
            setHealth(getMaxHealth());
        }
        if (reason == MobSpawnType.STRUCTURE) setPersistenceRequired(); // at their rituals
        return super.finalizeSpawn(level, difficulty, reason, data, tag);
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putString("Variant", isPriest() ? "priest" : "acolyte");
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        setVariant("priest".equals(tag.getString("Variant")) ? Variant.PRIEST : Variant.ACOLYTE);
    }

    @Override
    protected ResourceLocation getDefaultLootTable() {
        return ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, "entities/hollow_cultist/" + (isPriest() ? "priest" : "acolyte"));
    }

    @Override
    protected @Nullable TimedAttack chooseAttack(LivingEntity target, double distance) {
        if (!hasLineOfSight(target)) return null;
        if (isPriest()) {
            if (distance <= SUMMON.reach() && wispsNear() < MAX_WISPS && random.nextInt(3) == 0) return SUMMON;
            if (distance <= CURSE.reach() && !target.hasEffect(MobEffects.WEAKNESS) && random.nextInt(2) == 0) return CURSE;
        }
        return distance >= 2 && distance <= BOLT.reach() ? BOLT : null;
    }

    private int wispsNear() {
        return level().getEntitiesOfClass(CryptLanternEntity.class, getBoundingBox().inflate(16), LivingEntity::isAlive).size();
    }

    @Override
    protected void onHit(TimedAttack a, LivingEntity target) {
        if (!(level() instanceof ServerLevel sl)) return;
        if (a == SUMMON) {
            summonWisps(sl);
            return;
        }
        if (!hasLineOfSight(target)) return;
        if (a == CURSE) {
            target.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 160, 1), this);
            target.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 80, 0), this);
            sl.sendParticles(ParticleTypes.SCULK_SOUL, target.getX(), target.getY() + 1, target.getZ(), 12, 0.4, 0.6, 0.4, 0.02);
            return;
        }
        Vec3 from = getEyePosition();
        Vec3 step = target.getEyePosition().subtract(0, 0.3, 0).subtract(from);
        for (int i = 1; i <= 12; i++) {
            Vec3 at = from.add(step.scale(i / 12.0));
            sl.sendParticles(ParticleTypes.SOUL_FIRE_FLAME, at.x, at.y, at.z, 1, 0.02, 0.02, 0.02, 0);
        }
        target.hurt(damageSources().indirectMagic(this, this), (float) (getAttributeValue(Attributes.ATTACK_DAMAGE) * a.damage()));
    }

    /** Two crypt lanterns flicker up beside the priest. Public for GameTests. */
    public int summonWisps(ServerLevel level) {
        int n = 0;
        for (int i = 0; i < 2 && wispsNear() < MAX_WISPS; i++) {
            CryptLanternEntity w = ModEntities.CRYPT_LANTERN.get().create(level);
            if (w == null) break;
            double ang = random.nextDouble() * Math.PI * 2;
            w.moveTo(getX() + Math.cos(ang) * 2, getY() + 2, getZ() + Math.sin(ang) * 2, random.nextFloat() * 360, 0);
            w.finalizeSpawn(level, level.getCurrentDifficultyAt(blockPosition()), MobSpawnType.MOB_SUMMONED, null, null);
            w.setTarget(getTarget());
            level.addFreshEntity(w);
            level.sendParticles(ParticleTypes.SOUL, w.getX(), w.getY(), w.getZ(), 10, 0.2, 0.2, 0.2, 0.02);
            n++;
        }
        return n;
    }

    @Override protected List<TimedAttack> attacks() { return List.of(BOLT, CURSE, SUMMON); }
    @Override protected int deathTicks() { return 28; }
    @Override protected boolean hasHurtAnimation() { return false; }

    @Override
    protected RawAnimation baseAnimation(AnimationState<? extends CrownfallMob> state) {
        if (isFleeing() && state.isMoving()) return loop("flee");
        if (state.isMoving()) return loop("walk");
        return isPersistenceRequired() && getTarget() == null ? loop("chant") : loop("idle");
    }

    @Override protected SoundEvent getHurtSound(DamageSource source) { return ModSounds.HOLLOW_CULTIST_WHISPER.get(); }
    @Override protected SoundEvent getDeathSound() { return ModSounds.HOLLOW_CULTIST_FADE.get(); }
    @Override protected SoundEvent getAmbientSound() { return null; } // the idle animation whispers
}

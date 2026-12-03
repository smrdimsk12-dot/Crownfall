package com.crownfall.entity.emperor;

import com.crownfall.entity.CrownfallAnimations;
import com.crownfall.registry.ModEntities;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;
import software.bernie.geckolib.animatable.GeoEntity;
import software.bernie.geckolib.core.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.core.animation.AnimatableManager;
import software.bernie.geckolib.core.animation.AnimationController;
import software.bernie.geckolib.core.animation.RawAnimation;
import software.bernie.geckolib.core.object.PlayState;
import software.bernie.geckolib.util.GeckoLibUtil;

/**
 * A figure of soft light in the Hollow Emperor's death scene: <b>Caedmon</b> (hollow-emperor.md §5.3), the man
 * inside the armor, and <b>Elowen</b> (elowen.md), his daughter, let go by the Crown. Scene characters only: no
 * AI, can't be hurt, never saved; the Emperor's death scene moves them and plays their animations, and they
 * vanish after their {@code fade}.
 */
public class EndingSpiritEntity extends Mob implements GeoEntity {
    private static final EntityDataAccessor<Boolean> DATA_RUNNING = SynchedEntityData.defineId(EndingSpiritEntity.class, EntityDataSerializers.BOOLEAN);
    /** Removed on its own after this long, whatever happens to the scene. */
    public static final int MAX_LIFE = 900;
    public static final int FADE_TICKS = 60;

    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);
    private int life;
    private int fadeTicks = -1;
    @Nullable private Vec3 runTo;

    public EndingSpiritEntity(EntityType<? extends Mob> type, Level level) {
        super(type, level);
        setInvulnerable(true);
        setNoAi(true);
        setPersistenceRequired();
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes().add(Attributes.MAX_HEALTH, 20.0).add(Attributes.MOVEMENT_SPEED, 0.3);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(DATA_RUNNING, false);
    }

    public boolean isElowen() { return getType() == ModEntities.ELOWEN.get(); }
    public String modelName() { return isElowen() ? "elowen" : "caedmon"; }
    public boolean isRunning() { return entityData.get(DATA_RUNNING); }

    /** Plays one of its animations (appear, embrace, hug, wave, fade...). */
    public void play(String anim) {
        triggerAnim("action", anim);
    }

    /** Elowen runs to a point (her father) and stops there. */
    public void runTo(Vec3 at) {
        runTo = at;
        entityData.set(DATA_RUNNING, true);
    }

    /** Fades out (the fade animation, then gone). */
    public void fadeOut() {
        play("fade");
        fadeTicks = FADE_TICKS;
    }

    @Override
    public void tick() {
        super.tick();
        if (level().isClientSide) return;
        life++;
        if (runTo != null) {
            Vec3 to = runTo.subtract(position()).multiply(1, 0, 1);
            if (to.length() < 0.25) {
                runTo = null;
                entityData.set(DATA_RUNNING, false);
            } else {
                Vec3 step = to.length() > 0.28 ? to.normalize().scale(0.28) : to;
                float yaw = (float) (Math.atan2(to.z, to.x) * 180 / Math.PI) - 90f;
                setYRot(yaw);
                yBodyRot = yaw;
                yHeadRot = yaw;
                setPos(getX() + step.x, getY(), getZ() + step.z);
            }
        }
        if (fadeTicks > 0 && --fadeTicks == 0 || life > MAX_LIFE) {
            ((ServerLevel) level()).sendParticles(ParticleTypes.END_ROD, getX(), getY() + getBbHeight() / 2, getZ(), 30, 0.3, 0.6, 0.3, 0.03);
            discard();
        }
    }

    @Override public boolean hurt(DamageSource source, float amount) { return false; }
    @Override public boolean isPushable() { return false; }
    @Override protected void doPush(net.minecraft.world.entity.Entity e) {}
    @Override public boolean removeWhenFarAway(double distance) { return false; }
    @Override public boolean shouldBeSaved() { return false; }
    @Override public boolean canBeLeashed(net.minecraft.world.entity.player.Player player) { return false; }

    // ================================================================ GeckoLib

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
        String m = modelName();
        controllers.add(new AnimationController<EndingSpiritEntity>(this, "base", 4, state -> {
            if (!isElowen()) return PlayState.STOP; // Caedmon has no idle: he stands in his rest pose
            return state.setAndContinue(RawAnimation.begin().thenLoop("animation.elowen." + (isRunning() ? "run_to" : "idle")));
        }).setSoundKeyframeHandler(CrownfallAnimations::playKeyframeSound));
        AnimationController<EndingSpiritEntity> action = new AnimationController<>(this, "action", 4, state -> PlayState.STOP);
        action.triggerableAnim("appear", RawAnimation.begin().thenPlay("animation." + m + ".appear"));
        action.triggerableAnim("fade", RawAnimation.begin().thenPlayAndHold("animation." + m + ".fade"));
        if (isElowen()) {
            action.triggerableAnim("hug", RawAnimation.begin().thenPlayAndHold("animation.elowen.hug"));
            action.triggerableAnim("wave", RawAnimation.begin().thenPlay("animation.elowen.wave"));
        } else {
            action.triggerableAnim("embrace", RawAnimation.begin().thenPlayAndHold("animation.caedmon.embrace"));
        }
        action.setSoundKeyframeHandler(CrownfallAnimations::playKeyframeSound);
        controllers.add(action);
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return cache;
    }
}

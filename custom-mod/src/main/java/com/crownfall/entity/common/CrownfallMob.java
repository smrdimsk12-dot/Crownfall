package com.crownfall.entity.common;

import com.crownfall.entity.CrownfallAnimations;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;
import software.bernie.geckolib.animatable.GeoEntity;
import software.bernie.geckolib.core.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.core.animation.AnimatableManager;
import software.bernie.geckolib.core.animation.AnimationController;
import software.bernie.geckolib.core.animation.AnimationState;
import software.bernie.geckolib.core.animation.RawAnimation;
import software.bernie.geckolib.core.object.PlayState;
import software.bernie.geckolib.util.GeckoLibUtil;

import java.util.List;

/**
 * Base for Crownfall's GeckoLib monsters: attacks timed to their animations (damage lands at the hit
 * time, so a dodge in the wind-up works), an optional hurt flinch, a death animation that plays out
 * before the body is removed, and sound keyframes. Subclasses pick attacks and the looping animation.
 */
public abstract class CrownfallMob extends Monster implements GeoEntity {
    /** Extra reach allowed at the hit time, so a swing that started in range still connects. */
    public static final double HIT_GRACE = 0.6;

    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);
    private final String model;
    @Nullable private TimedAttack attack;
    private int attackTick = -1;
    private int attackCooldown;

    protected CrownfallMob(EntityType<? extends Monster> type, Level level, String model) {
        super(type, level);
        this.model = model;
    }

    protected RawAnimation loop(String name) { return RawAnimation.begin().thenLoop("animation." + model + "." + name); }
    protected RawAnimation hold(String name) { return RawAnimation.begin().thenPlayAndHold("animation." + model + "." + name); }

    // ---------------------------------------------------------------- attacks

    /** The attack to start now against this target, or null to keep moving. */
    @Nullable protected abstract TimedAttack chooseAttack(LivingEntity target, double distance);

    /** Every attack the mob can trigger (registered as triggerable animations). */
    protected abstract List<TimedAttack> attacks();

    /** Other one-shot animations the mob triggers by name (taunts, rises, horn calls). */
    protected List<String> extraAnimations() { return List.of(); }

    /** Lands one hit. The default is a melee hit on the target if it is still in reach and in sight. */
    protected void onHit(TimedAttack a, LivingEntity target) {
        double dist = distanceTo(target) - getBbWidth() / 2 - target.getBbWidth() / 2;
        if (dist > a.reach() + HIT_GRACE || !hasLineOfSight(target)) return;
        if (a.blockable() && Parry.tryParry(target, this, Parry.WINDOW)) {
            onParried(target);
            return;
        }
        float damage = (float) (getAttributeValue(Attributes.ATTACK_DAMAGE) * a.damage());
        if (target.hurt(damageSources().mobAttack(this), damage)) {
            if (a.knockback() > 0) target.knockback(a.knockback(), Math.sin(getYRot() * Math.PI / 180), -Math.cos(getYRot() * Math.PI / 180));
            doEnchantDamageEffects(this, target);
            setLastHurtMob(target);
        }
    }

    /** Called when a target parries one of this mob's blockable hits. */
    protected void onParried(LivingEntity target) {
        stopAttack();
    }

    public boolean isAttacking() { return attack != null; }
    @Nullable public TimedAttack currentAttack() { return attack; }
    public int attackTick() { return attackTick; }
    public boolean attackReady() { return attackCooldown <= 0 && attack == null; }

    public void startAttack(TimedAttack a) {
        attack = a;
        attackTick = 0;
        getNavigation().stop();
        triggerAnim("action", a.anim());
    }

    public void stopAttack() {
        if (attack != null) {
            attackCooldown = attack.cooldown();
            stopTriggeredAnimation("action", null);
        }
        attack = null;
        attackTick = -1;
    }

    /** Runs the current attack; called every tick by TimedAttackGoal. */
    public void tickAttack(@Nullable LivingEntity target) {
        if (attackCooldown > 0) attackCooldown--;
        if (attack == null) return;
        attackTick++;
        if (attack.glintsAt(attackTick)) Parry.glint(this);
        if (target != null && attack.hitsAt(attackTick)) onHit(attack, target);
        if (attack != null && attackTick >= attack.length()) {
            attackCooldown = attack.cooldown();
            attack = null;
            attackTick = -1;
        }
    }

    // ---------------------------------------------------------------- life and death

    /** Ticks the death animation plays before the body is removed. */
    protected abstract int deathTicks();

    /** True if this model has a "hurt" flinch animation. */
    protected boolean hasHurtAnimation() { return true; }

    /** False while the flinch would look wrong (a templar lying in a pile, a deer asleep). */
    protected boolean playsHurtAnimation() { return true; }

    @Override
    public boolean hurt(DamageSource source, float amount) {
        boolean hurt = super.hurt(source, amount);
        if (hurt && !level().isClientSide && isAlive() && hasHurtAnimation() && playsHurtAnimation()) triggerAnim("hurt", "hurt");
        return hurt;
    }

    @Override
    public void die(DamageSource source) {
        super.die(source);
        attack = null;
        if (!level().isClientSide) stopTriggeredAnimation("action", null);
    }

    @Override
    protected void tickDeath() {
        ++deathTime;
        if (deathTime >= deathTicks() && !level().isClientSide && !isRemoved()) {
            level().broadcastEntityEvent(this, (byte) 60); // puff of smoke
            remove(RemovalReason.KILLED);
        }
    }

    // ---------------------------------------------------------------- GeckoLib

    /** The looping animation for the base controller (idle, walk, run...), when alive. */
    protected abstract RawAnimation baseAnimation(AnimationState<? extends CrownfallMob> state);

    protected RawAnimation deathAnimation() { return hold("death"); }

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
        controllers.add(new AnimationController<CrownfallMob>(this, "base", 4, state ->
                state.setAndContinue(isDeadOrDying() ? deathAnimation() : baseAnimation(state)))
                .setSoundKeyframeHandler(CrownfallAnimations::playKeyframeSound));
        if (hasHurtAnimation()) {
            controllers.add(new AnimationController<>(this, "hurt", 0, state -> PlayState.STOP)
                    .triggerableAnim("hurt", RawAnimation.begin().thenPlay("animation." + model + ".hurt"))
                    .setSoundKeyframeHandler(CrownfallAnimations::playKeyframeSound));
        }
        AnimationController<CrownfallMob> action = new AnimationController<>(this, "action", 2, state -> PlayState.STOP);
        for (TimedAttack a : attacks()) action.triggerableAnim(a.anim(), RawAnimation.begin().thenPlay("animation." + model + "." + a.anim()));
        for (String extra : extraAnimations()) action.triggerableAnim(extra, RawAnimation.begin().thenPlay("animation." + model + "." + extra));
        action.setSoundKeyframeHandler(CrownfallAnimations::playKeyframeSound);
        controllers.add(action);
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return cache;
    }
}

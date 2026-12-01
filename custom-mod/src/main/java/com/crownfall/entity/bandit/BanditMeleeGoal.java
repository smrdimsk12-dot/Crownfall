package com.crownfall.entity.bandit;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.phys.Vec3;

import java.util.EnumSet;

/**
 * Melee for raiders, rogues and brutes. The attack animation starts, and damage lands at the
 * animation's hit time only if the target is still in reach: stepping or rolling away during the
 * wind-up dodges it. Rogues circle to one side of the target before closing in.
 */
public class BanditMeleeGoal extends Goal {
    /** Extra reach allowed at the hit time, so a hit that started in range still connects. */
    static final double HIT_GRACE = 0.6;
    private final BanditEntity bandit;
    private int attackTick = -1;
    private int cooldown;
    private int repath;
    private final int flankSide;

    public BanditMeleeGoal(BanditEntity bandit) {
        this.bandit = bandit;
        this.flankSide = bandit.getRandom().nextBoolean() ? 1 : -1;
        setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK));
    }

    @Override
    public boolean canUse() {
        LivingEntity t = bandit.getTarget();
        return t != null && t.isAlive() && bandit.getVariant() != BanditVariant.ARCHER;
    }

    @Override
    public boolean canContinueToUse() {
        return attackTick >= 0 || canUse();
    }

    @Override
    public void start() {
        bandit.setAggressive(true);
        repath = 0;
    }

    @Override
    public void stop() {
        bandit.setAggressive(false);
        bandit.getNavigation().stop();
        attackTick = -1;
    }

    @Override
    public boolean requiresUpdateEveryTick() {
        return true;
    }

    @Override
    public void tick() {
        LivingEntity target = bandit.getTarget();
        BanditVariant v = bandit.getVariant();
        if (cooldown > 0) cooldown--;
        if (target == null) {
            attackTick = -1;
            return;
        }
        bandit.getLookControl().setLookAt(target, 30, 30);
        double dist = bandit.distanceTo(target);

        if (attackTick >= 0) {
            attackTick++;
            if (attackTick == v.hitTick && dist <= v.reach + HIT_GRACE && bandit.hasLineOfSight(target)) {
                bandit.doHurtTarget(target);
            }
            if (attackTick >= v.attackLength) {
                attackTick = -1;
                cooldown = v.cooldown;
            }
            return;
        }

        if (dist <= v.reach && cooldown <= 0 && bandit.hasLineOfSight(target)) {
            bandit.getNavigation().stop();
            attackTick = 0;
            bandit.triggerAnim("action", v.attackAnim);
            return;
        }

        if (--repath <= 0) {
            repath = 5 + bandit.getRandom().nextInt(5);
            Vec3 goal = target.position();
            if (v == BanditVariant.ROGUE && dist > 4.0) {
                // flank: aim at a point beside the target
                Vec3 toTarget = target.position().subtract(bandit.position()).normalize();
                Vec3 side = new Vec3(-toTarget.z, 0, toTarget.x).scale(2.5 * flankSide);
                goal = goal.add(side);
            }
            bandit.getNavigation().moveTo(goal.x, goal.y, goal.z, 1.2);
        }
    }

    /** For GameTests: the current attack tick, or -1 when not attacking. */
    public int attackTick() {
        return attackTick;
    }
}

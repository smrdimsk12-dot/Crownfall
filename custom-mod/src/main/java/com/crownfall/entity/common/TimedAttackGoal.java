package com.crownfall.entity.common;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.util.DefaultRandomPos;
import net.minecraft.world.phys.Vec3;

import java.util.EnumSet;

/**
 * Chases the target and starts the mob's attacks. Ranged mobs (keepAway > 0) hold their distance:
 * they back off when the target gets closer than keepAway and close in past maxRange.
 */
public class TimedAttackGoal extends Goal {
    private final CrownfallMob mob;
    private final double speed;
    private final double keepAway;
    private final double maxRange;
    private int repath;

    public TimedAttackGoal(CrownfallMob mob, double speed) {
        this(mob, speed, 0, 0);
    }

    public TimedAttackGoal(CrownfallMob mob, double speed, double keepAway, double maxRange) {
        this.mob = mob;
        this.speed = speed;
        this.keepAway = keepAway;
        this.maxRange = maxRange;
        setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK));
    }

    @Override
    public boolean canUse() {
        LivingEntity t = mob.getTarget();
        return t != null && t.isAlive();
    }

    @Override
    public boolean canContinueToUse() {
        return mob.isAttacking() || canUse();
    }

    @Override public void start() { mob.setAggressive(true); repath = 0; }

    @Override
    public void stop() {
        mob.setAggressive(false);
        mob.getNavigation().stop();
    }

    @Override public boolean requiresUpdateEveryTick() { return true; }

    @Override
    public void tick() {
        LivingEntity target = mob.getTarget();
        mob.tickAttack(target);
        if (target == null) return;
        mob.getLookControl().setLookAt(target, 30, 30);
        if (mob.isAttacking()) return;
        double dist = mob.distanceTo(target) - mob.getBbWidth() / 2 - target.getBbWidth() / 2;
        if (mob.attackReady() && mob.hasLineOfSight(target)) {
            TimedAttack a = mob.chooseAttack(target, dist);
            if (a != null) {
                mob.startAttack(a);
                return;
            }
        }
        if (--repath > 0) return;
        repath = 6 + mob.getRandom().nextInt(5);
        if (keepAway > 0) {
            if (dist < keepAway) {
                Vec3 away = DefaultRandomPos.getPosAway(mob, 8, 4, target.position());
                if (away != null) mob.getNavigation().moveTo(away.x, away.y, away.z, speed * 1.2);
            } else if (dist > maxRange || !mob.hasLineOfSight(target)) {
                mob.getNavigation().moveTo(target, speed);
            } else {
                mob.getNavigation().stop();
            }
        } else {
            mob.getNavigation().moveTo(target, speed);
        }
    }
}

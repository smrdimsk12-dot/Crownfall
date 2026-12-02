package com.crownfall.entity.bandit;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.util.DefaultRandomPos;
import net.minecraft.world.phys.Vec3;

import java.util.EnumSet;

/**
 * Archer: keeps 6 to 14 blocks away, backs off when the player closes in, draws for 1.0 s
 * (bow_draw) and looses the arrow with bow_release.
 */
public class BanditBowGoal extends Goal {
    static final int DRAW_TICKS = 20;
    static final int COOLDOWN = 16;
    static final double MIN_RANGE = 6.0;
    static final double MAX_RANGE = 14.0;
    private final BanditEntity bandit;
    private int drawTicks;
    private int cooldown;
    private int unseen;
    private int repath;

    public BanditBowGoal(BanditEntity bandit) {
        this.bandit = bandit;
        setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK));
    }

    @Override
    public boolean canUse() {
        LivingEntity t = bandit.getTarget();
        return t != null && t.isAlive() && bandit.getVariant() == BanditVariant.ARCHER;
    }

    @Override
    public void start() {
        bandit.setAggressive(true);
    }

    @Override
    public void stop() {
        bandit.setAggressive(false);
        bandit.setDrawing(false);
        bandit.getNavigation().stop();
        drawTicks = 0;
    }

    @Override
    public boolean requiresUpdateEveryTick() {
        return true;
    }

    @Override
    public void tick() {
        LivingEntity target = bandit.getTarget();
        if (target == null) return;
        if (cooldown > 0) cooldown--;
        double dist = bandit.distanceTo(target);
        boolean seen = bandit.getSensing().hasLineOfSight(target);
        unseen = seen ? 0 : unseen + 1;
        bandit.getLookControl().setLookAt(target, 30, 30);

        if (--repath <= 0) {
            repath = 10;
            if (dist > MAX_RANGE || !seen) {
                bandit.getNavigation().moveTo(target, 1.0);
            } else if (dist < MIN_RANGE) {
                Vec3 away = DefaultRandomPos.getPosAway(bandit, 8, 4, target.position());
                if (away != null) bandit.getNavigation().moveTo(away.x, away.y, away.z, 1.2);
            } else {
                bandit.getNavigation().stop();
            }
        }

        if (bandit.isDrawing()) {
            if (unseen > 30) {
                bandit.setDrawing(false);
                drawTicks = 0;
                return;
            }
            if (++drawTicks >= DRAW_TICKS && seen) {
                bandit.performRangedAttack(target, 1.0f);
                bandit.triggerAnim("action", "bow_release");
                bandit.setDrawing(false);
                drawTicks = 0;
                cooldown = COOLDOWN;
            }
        } else if (seen && cooldown <= 0 && dist <= MAX_RANGE + 2) {
            bandit.setDrawing(true);
            drawTicks = 0;
        }
    }
}

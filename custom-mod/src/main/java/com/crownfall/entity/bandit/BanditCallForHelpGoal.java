package com.crownfall.entity.bandit;

import com.crownfall.config.CrownfallConfig;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.player.Player;

import java.util.EnumSet;
import java.util.List;

/**
 * The first bandit to spot a player stops, whistles (call_for_help, 1.2 s) and every bandit within
 * the call range that is not already fighting joins in at 0.3 s.
 */
public class BanditCallForHelpGoal extends Goal {
    static final int LENGTH = 24;
    static final int WHISTLE_TICK = 6;
    private final BanditEntity bandit;
    private int tick;

    public BanditCallForHelpGoal(BanditEntity bandit) {
        this.bandit = bandit;
        setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK));
    }

    @Override
    public boolean canUse() {
        LivingEntity target = bandit.getTarget();
        if (bandit.hasCalledForHelp || !(target instanceof Player) || !target.isAlive()) return false;
        // Only the first one: if a nearby bandit is already fighting this player, the alarm has been raised.
        for (BanditEntity other : nearby()) {
            if (other.getTarget() == target || other.hasCalledForHelp) {
                bandit.hasCalledForHelp = true;
                return false;
            }
        }
        return true;
    }

    private List<BanditEntity> nearby() {
        double r = CrownfallConfig.COMMON.banditCallForHelpRange.get();
        return bandit.level().getEntitiesOfClass(BanditEntity.class, bandit.getBoundingBox().inflate(r), b -> b != bandit && b.isAlive());
    }

    @Override
    public void start() {
        tick = 0;
        bandit.hasCalledForHelp = true;
        bandit.getNavigation().stop();
        bandit.triggerAnim("action", "call_for_help");
    }

    @Override
    public boolean canContinueToUse() {
        return tick < LENGTH && bandit.isAlive();
    }

    @Override
    public boolean requiresUpdateEveryTick() {
        return true;
    }

    @Override
    public void tick() {
        tick++;
        LivingEntity target = bandit.getTarget();
        if (target != null) bandit.getLookControl().setLookAt(target, 30, 30);
        if (tick == WHISTLE_TICK && target != null) {
            for (BanditEntity other : nearby()) {
                if (other.getTarget() == null) {
                    other.setTarget(target);
                    other.hasCalledForHelp = true;
                }
            }
        }
    }
}

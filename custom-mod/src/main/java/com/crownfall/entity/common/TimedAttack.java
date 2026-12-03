package com.crownfall.entity.common;

/**
 * One attack of a Crownfall mob, timed to its animation (20 ticks = 1 s).
 *
 * @param anim       the animation name after "animation.&lt;model&gt;." (also the triggerable key)
 * @param length     ticks until the mob may act again
 * @param hitTicks   ticks at which the hit lands (a ranged attack releases its projectile then)
 * @param reach      melee reach in blocks from the mob's edge (ranged: the most it shoots from)
 * @param damage     multiplier on the ATTACK_DAMAGE attribute
 * @param knockback  extra knockback on a hit
 * @param blockable  true for sword and shield work: a glint 3 ticks before each hit, and a shield raised in
 *                   time parries it (see Parry)
 * @param cooldown   ticks before this mob attacks again
 */
public record TimedAttack(String anim, int length, int[] hitTicks, double reach, double damage, double knockback,
                          boolean blockable, int cooldown) {
    public static TimedAttack melee(String anim, int length, int hit, double reach, double damage, double knockback, int cooldown) {
        return new TimedAttack(anim, length, new int[]{hit}, reach, damage, knockback, false, cooldown);
    }

    public static TimedAttack blockable(String anim, int length, int hit, double reach, double damage, double knockback, int cooldown) {
        return new TimedAttack(anim, length, new int[]{hit}, reach, damage, knockback, true, cooldown);
    }

    public boolean hitsAt(int tick) {
        for (int h : hitTicks) if (h == tick) return true;
        return false;
    }

    public boolean glintsAt(int tick) {
        if (!blockable) return false;
        for (int h : hitTicks) if (h - Parry.GLINT_LEAD == tick) return true;
        return false;
    }
}

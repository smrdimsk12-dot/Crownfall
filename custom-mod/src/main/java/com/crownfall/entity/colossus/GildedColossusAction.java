package com.crownfall.entity.colossus;

import com.crownfall.entity.common.ArenaBoss;

/**
 * Everything the Gilded Colossus can be doing. Lengths, hit ticks and punish windows from the animation table in
 * docs/art/specs/gilded-colossus.md §7 (20 ticks = 1 s). Every wind-up is at least 0.8 s: it is slow and huge.
 */
public enum GildedColossusAction implements ArenaBoss.Action {
    NONE(0, null, false, 0, 0),
    /** Hit 1.40 s: the open hand slams a marked circle in front. The hand rests 1.50-2.30 s (the shoulder dips). */
    PALM_SLAM(48, "palm_slam", false, 30, 46, 28),
    /** Hit 1.30 s: a long thrust down a marked strip (block it). Stuck 1.40-2.10 s. */
    SPEAR_THRUST(44, "spear_thrust", false, 28, 42, 26),
    /** Hit 1.20 s: a shockwave round it (jump it). It shudders 1.30-1.90 s. */
    STOMP(40, "stomp", false, 26, 38, 24),
    /** A weak point cracked: it lurches and buckles, open the whole time. */
    CRACK_STAGGER(40, "crack_stagger", false, 0, 40),
    /** The phase change: it tears off its own chest plate (can't be hurt). */
    HEART_BARED(60, "heart_bared", true, 0, 0),
    /** Phase 2. Hit 1.60 s: the whole statue turns with the spear level (block it). Dizzy 1.70-2.90 s. */
    SPIN_SWEEP(60, "spin_sweep", false, 34, 58, 32);

    public final int length;
    public final String anim;
    public final boolean invulnerable;
    public final int openFrom, openTo;
    public final int[] hitTicks;

    GildedColossusAction(int length, String anim, boolean invulnerable, int openFrom, int openTo, int... hitTicks) {
        this.length = length;
        this.anim = anim;
        this.invulnerable = invulnerable;
        this.openFrom = openFrom;
        this.openTo = openTo;
        this.hitTicks = hitTicks;
    }

    @Override public int length() { return length; }
    @Override public String anim() { return anim; }
    @Override public int[] hitTicks() { return hitTicks; }
    @Override public boolean invulnerable() { return invulnerable; }

    public boolean isOpen(int tick) { return openTo > 0 && tick >= openFrom && tick <= openTo; }
}

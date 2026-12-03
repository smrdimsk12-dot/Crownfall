package com.crownfall.entity.warlord;

import com.crownfall.entity.common.ArenaBoss;

/**
 * Everything the Siege Warlord can be doing. Lengths, hit ticks and punish windows from the animation table in
 * docs/art/specs/siege-warlord.md §7 (20 ticks = 1 s). Every wind-up is at least 0.7 s.
 */
public enum SiegeWarlordAction implements ArenaBoss.Action {
    NONE(0, null, false, 0, 0),
    /** At 1.00 s the horn sends a wave of his troops. Open 1.10-2.30 s. */
    BLOW_HORN(48, "blow_horn", false, 22, 46, 20),
    /** Hit 1.00 s: the hammer comes down in front like a ram (block it). Stuck 1.10-1.70 s. */
    RAM_SWING(36, "ram_swing", false, 22, 34, 20),
    /** Hit 1.40 s: a level ram blow down a marked strip that breaks the wall in front. Open 1.50-2.30 s. */
    WALL_BREAKER(48, "wall_breaker", false, 30, 46, 28),
    /** Hit 0.90 s: three fast steps shoulder-first down a marked strip. Open 1.00-1.50 s. */
    SHOULDER_CHARGE(32, "shoulder_charge", false, 20, 30, 18),
    /** He holds up the plumb line to find the weak spot in your wall: open the whole time; a wall breaker follows. */
    MEASURE_THE_WALL(60, "measure_the_wall", false, 0, 60),
    /** At 1.00 s his troops near him are rallied (stronger and faster). Open 1.10-1.90 s. */
    RALLY(40, "rally", false, 22, 38, 20);

    public final int length;
    public final String anim;
    public final boolean invulnerable;
    public final int openFrom, openTo;
    public final int[] hitTicks;

    SiegeWarlordAction(int length, String anim, boolean invulnerable, int openFrom, int openTo, int... hitTicks) {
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

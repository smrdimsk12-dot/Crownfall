package com.crownfall.entity.voidsovereign;

import com.crownfall.entity.common.ArenaBoss;

/**
 * Everything the Void Sovereign can be doing. Lengths, hit ticks and punish windows from the animation table in
 * docs/art/specs/void-sovereign.md §7 (20 ticks = 1 s). Every wind-up is at least 0.6 s.
 */
public enum VoidSovereignAction implements ArenaBoss.Action {
    NONE(0, null, false, 0, 0),
    /** Hit 0.95 s: the staff brought down in front like a herald's knock (glints: parry it). Open 1.05-1.50 s. */
    STAFF_STRIKE(32, "staff_strike", false, 21, 30, 19),
    /** Tablets fly at 0.90, 1.10, 1.30 and 1.50 s, each at a marked spot. Open 1.60-1.90 s. */
    TABLET_VOLLEY(40, "tablet_volley", false, 32, 38, 18, 22, 26, 30),
    /** He rings the bell and reads the next echo off the scroll at 1.20 s. Open 1.30-2.30 s. */
    PROCLAIM(48, "proclaim", false, 26, 46, 24),
    /** The four tablets gather in a wall in front of him: hits from the front are stopped (3 s). */
    TABLET_WALL(60, "tablet_wall", false, 0, 0),
    /** The phase change: a new page of the scroll (can't be hurt). */
    TURN_THE_PAGE(60, "turn_the_page", true, 0, 0);

    public final int length;
    public final String anim;
    public final boolean invulnerable;
    /** Punish window in ticks (from, to), 0 0 if none. */
    public final int openFrom, openTo;
    public final int[] hitTicks;

    VoidSovereignAction(int length, String anim, boolean invulnerable, int openFrom, int openTo, int... hitTicks) {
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

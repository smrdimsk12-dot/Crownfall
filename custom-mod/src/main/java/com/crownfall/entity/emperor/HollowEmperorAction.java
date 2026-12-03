package com.crownfall.entity.emperor;

import com.crownfall.entity.common.ArenaBoss;

/**
 * Everything the Hollow Emperor can be doing. Lengths, hit ticks and punish windows from the animation table in
 * docs/art/specs/hollow-emperor.md §7 (20 ticks = 1 s). Every attack winds up for at least 0.7 s.
 */
public enum HollowEmperorAction implements ArenaBoss.Action {
    NONE(0, null, 0, false, 0, 0),
    /** He rises from the throne (can't be hurt). */
    RISE(80, "rise", 0, true, 0, 0),
    /** Hit 1.20 s: a vertical cleave, a strip in front; the blade stuck 1.30-1.90 s. Phases 1 and 3. */
    ROYAL_CLEAVE(40, "royal_cleave", 13, false, 26, 38, 24),
    /** Hit 1.30 s: a flat sweep, a wide arc in front (glints: parry it). Phases 1 and 3. */
    SWEEP(44, "sweep", 13, false, 28, 42, 26),
    /** At 1.40 s the Hollow Host pours in at the host gates. Phase 1. */
    SUMMON_HOST(48, "summon_host", 1, false, 30, 46, 28),
    /** 1 to 2: the armor comes apart (can't be hurt). */
    HOLLOWING(100, "hollowing", 0, true, 0, 0),
    /** Pieces strike at 1.20, 1.60 and 2.00 s, each at a marked spot; open 2.10-2.90 s. Phase 2. */
    HOLLOW_STORM(60, "hollow_storm", 2, false, 42, 58, 24, 32, 40),
    /** The beam sweeps 60 degrees from 1.50 to 2.30 s; open 2.40-2.90 s. Phase 2. */
    ECLIPSE_BEAM(60, "eclipse_beam", 2, false, 48, 58, 30, 46),
    /** 2 to 3: the armor comes back together and cracks; the cracked texture at 4.5 s (can't be hurt). */
    REMEMBERING(120, "remembering", 0, true, 0, 0),
    /** Hit 1.10 s: a long one-handed thrust (glints: parry it); over-extended 1.20-1.70 s. Phase 3. */
    DESPERATE_THRUST(36, "desperate_thrust", 3, false, 24, 34, 22),
    /** He stops, a hand to his helm, and hears her voice: open the whole time. Phase 3. */
    FALTER(40, "falter", 3, false, 0, 40);

    public final int length;
    public final String anim;
    /** 0 = any (or a transition), 1/2/3 = that phase only, 13 = phases 1 and 3. */
    public final int phase;
    public final boolean invulnerable;
    public final int openFrom, openTo;
    public final int[] hitTicks;

    HollowEmperorAction(int length, String anim, int phase, boolean invulnerable, int openFrom, int openTo, int... hitTicks) {
        this.length = length;
        this.anim = anim;
        this.phase = phase;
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

package com.crownfall.entity.witchqueen;

import com.crownfall.entity.common.ArenaBoss;

/**
 * Everything the Witch-Queen can be doing. Lengths, hit ticks and punish windows from the animation table in
 * docs/art/specs/witch-queen.md §7 (20 ticks = 1 s). Every wind-up is at least 0.6 s.
 */
public enum WitchQueenAction implements ArenaBoss.Action {
    NONE(0, null, false, 0, 0),
    /** Hit 0.80 s: a hex bottle lands on a marked circle. Open 0.90-1.30 s. */
    HEX_THROW(28, "hex_throw", false, 18, 26, 16),
    /** Hit 1.10 s: the staff slams the mound and a ring of hex spreads outward (jump it). Open 1.20-1.90 s. */
    HEX_WAVE(40, "hex_wave", false, 24, 38, 22),
    /** Hit 0.95 s: a long low swing round her, for players who get too close (block it). Open 1.05-1.50 s. */
    STAFF_SWEEP(32, "staff_sweep", false, 21, 30, 19),
    /** She sinks into the bog (1.2 s, can't be hurt) and comes up at another mound. */
    SINK(24, "sink", true, 0, 0),
    /** She rises out of the new mound (1.4 s, can't be hurt). */
    RISE(28, "rise", true, 0, 0),
    /** The phase change: the bog takes over and the mud hand rises (can't be hurt). */
    BOG_WAKES(80, "bog_wakes", true, 0, 0),
    /** Hit 1.30 s: the mud hand slams down and closes on a marked spot. Open 1.40-2.10 s. */
    MUD_GRAB(44, "mud_grab", false, 28, 42, 26),
    /** At 1.10 s her coven rises: mire hags at the hag-spirit points. Open 1.20-1.90 s. */
    CALL_THE_COVEN(40, "call_the_coven", false, 24, 38, 22);

    public final int length;
    public final String anim;
    public final boolean invulnerable;
    public final int openFrom, openTo;
    public final int[] hitTicks;

    WitchQueenAction(int length, String anim, boolean invulnerable, int openFrom, int openTo, int... hitTicks) {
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

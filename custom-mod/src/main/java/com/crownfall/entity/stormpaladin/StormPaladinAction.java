package com.crownfall.entity.stormpaladin;

/**
 * Everything the Storm Paladin can be doing. Lengths and hit ticks come from the animation table in
 * docs/art/specs/storm-paladin.md §7 (20 ticks = 1 s). She is fast: every wind-up is still at least
 * 0.5 s, and every attack leaves a punish window.
 */
public enum StormPaladinAction {
    NONE(0, null, 0),
    /** Hit 0.70 s: a long lunge, the glaive straight out (a strip in front). */
    GLAIVE_THRUST(24, "glaive_thrust", 0, 14),
    /** Hits 0.80 and 1.00 s: she spins all the way round, the glaive at arm's length (a ring round her). */
    GLAIVE_SPIN(32, "glaive_spin", 0, 16, 20),
    /** Hit 0.80 s: an upward sweep from the floor that throws the player up. Phase 1 only. */
    RISING_CUT(28, "rising_cut", 1, 16),
    /** The phase change: she drives the glaive into the floor and it breaks into platforms at 2.8 s (can't be hurt). */
    BREAK_THE_SKY(80, "break_the_sky", 0, 56),
    /** She becomes lightning at 0.2 s and lands somewhere else at 0.55 s. Phase 2. */
    BOLT_DASH(16, "bolt_dash", 2, 4, 11),
    /** Strike 1.20 s: lightning on the platform the player stands on. Phase 2. */
    CALL_LIGHTNING(40, "call_lightning", 2, 24),
    /** Out of reach on a platform, she lowers the glaive and laughs: open the whole time. Phase 2. */
    HOVER_TAUNT(48, "hover_taunt", 2);

    public final int length;
    public final String anim;
    /** 0 = both phases, 1 = phase 1 only, 2 = phase 2 only. */
    public final int phase;
    public final int[] hitTicks;

    StormPaladinAction(int length, String anim, int phase, int... hitTicks) {
        this.length = length;
        this.anim = anim;
        this.phase = phase;
        this.hitTicks = hitTicks;
    }

    public static StormPaladinAction byOrdinal(int i) {
        StormPaladinAction[] v = values();
        return i >= 0 && i < v.length ? v[i] : NONE;
    }

    /** She takes no damage while the floor breaks (a story beat, not fighting). */
    public boolean invulnerable() {
        return this == BREAK_THE_SKY;
    }
}

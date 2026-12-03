package com.crownfall.entity.drownedking;

/**
 * Everything the Drowned King can be doing. Lengths and hit ticks come from the animation table in
 * docs/art/specs/drowned-king.md §7 (20 ticks = 1 s). Every wind-up is at least 0.6 s, and every attack
 * leaves him open for a punish window.
 */
public enum DrownedKingAction {
    NONE(0, null, false),
    /** No animation: the bell tolls and the title card shows. */
    INTRO(40, null, false),
    HALBERD_CHOP(36, "halberd_chop", false, 20),
    HALBERD_SWEEP(40, "halberd_sweep", false, 22),
    /** Hit 0.90 s: the hook catches and pulls the player in. */
    HOOK_PULL(32, "hook_pull", false, 18),
    /** He brings the sea in: the arena floods at 3.5 s. */
    CALL_THE_TIDE(100, "call_the_tide", false, 70),
    /** Hit 1.30 s: a wave rolls out across the arena. */
    WAVE_SLAM(44, "wave_slam", true, 26),
    /** Hit 1.00 s: the bell rings and drowned sailors rise. */
    RING_THE_BELL(40, "ring_the_bell", true, 20);

    public final int length;
    public final String anim;
    /** Phase 2 only. */
    public final boolean phase2;
    public final int[] hitTicks;

    DrownedKingAction(int length, String anim, boolean phase2, int... hitTicks) {
        this.length = length;
        this.anim = anim;
        this.phase2 = phase2;
        this.hitTicks = hitTicks;
    }

    public static DrownedKingAction byOrdinal(int i) {
        DrownedKingAction[] v = values();
        return i >= 0 && i < v.length ? v[i] : NONE;
    }

    /** He takes no damage while he calls the tide (a story beat, not fighting). */
    public boolean invulnerable() {
        return this == CALL_THE_TIDE;
    }
}

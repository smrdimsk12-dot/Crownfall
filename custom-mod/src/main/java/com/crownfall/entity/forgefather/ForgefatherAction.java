package com.crownfall.entity.forgefather;

/**
 * Everything the Forgefather can be doing. Lengths and hit ticks come from the animation table in
 * docs/art/specs/forgefather.md §7 (20 ticks = 1 s). He is huge, so every attack winds up for at
 * least 0.6 s and leaves him stuck for a punish window afterwards.
 */
public enum ForgefatherAction {
    NONE(0, null, false),
    /** No animation: he roars and the title card shows. */
    INTRO(40, null, false),
    /** Hit 1.20 s: the hammer lands and lava runs out along the channels. */
    HAMMER_SLAM(44, "hammer_slam", false, 24),
    ANVIL_PUNCH(32, "anvil_punch", false, 18),
    HAMMER_SWEEP(40, "hammer_sweep", false, 22),
    PHASE_TRANSITION(80, "phase_transition", false),
    /** Three slams, each a step further forward. */
    FORGE_QUAKE(60, "forge_quake", true, 28, 38, 48),
    /** He turns his back and blasts fire from the vents; his back is open 1.40–2.30 s. */
    BELLOWS_VENT(48, "bellows_vent", true, 24);

    public final int length;
    public final String anim;
    /** Phase 2 only. */
    public final boolean phase2;
    public final int[] hitTicks;

    ForgefatherAction(int length, String anim, boolean phase2, int... hitTicks) {
        this.length = length;
        this.anim = anim;
        this.phase2 = phase2;
        this.hitTicks = hitTicks;
    }

    public static ForgefatherAction byOrdinal(int i) {
        ForgefatherAction[] v = values();
        return i >= 0 && i < v.length ? v[i] : NONE;
    }

    /** He takes no damage while he overheats (a story beat, not fighting). */
    public boolean invulnerable() {
        return this == PHASE_TRANSITION;
    }
}

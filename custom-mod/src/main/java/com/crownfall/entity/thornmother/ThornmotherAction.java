package com.crownfall.entity.thornmother;

/**
 * Everything the Thornmother can be doing. Lengths and hit ticks come from the animation table in
 * docs/art/specs/thornmother.md §7 (20 ticks = 1 s). Her lesson is positioning: every attack's first
 * hit is at least 0.8 s in, and every area attack has a ground marker.
 */
public enum ThornmotherAction {
    NONE(0, null, false),
    INTRO(100, "intro", false),
    VINE_LASH(36, "vine_lash", false, 20),
    /** Markers at 0.3 s (tick 6), roots burst up at 1.2 s (tick 24). */
    ROOT_SPIKES(40, "root_spikes", false, 24),
    THORN_VOLLEY(48, "thorn_volley", false, 22, 28, 34),
    SUMMON_THORNLINGS(52, "summon_thornlings", false, 32),
    PHASE_TRANSITION(100, "phase_transition", false),
    LASH_COMBO(52, "lash_combo", true, 16, 28, 42),
    SEED_BURST(48, "seed_burst", true, 30);

    public final int length;
    public final String anim;
    /** Phase 2 only. */
    public final boolean phase2;
    public final int[] hitTicks;

    ThornmotherAction(int length, String anim, boolean phase2, int... hitTicks) {
        this.length = length;
        this.anim = anim;
        this.phase2 = phase2;
        this.hitTicks = hitTicks;
    }

    public static ThornmotherAction byOrdinal(int i) {
        ThornmotherAction[] v = values();
        return i >= 0 && i < v.length ? v[i] : NONE;
    }

    /** She takes no damage while these play (story beats, not fighting). */
    public boolean invulnerable() {
        return this == INTRO || this == PHASE_TRANSITION;
    }
}

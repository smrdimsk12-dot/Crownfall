package com.crownfall.entity.paladin;

/**
 * Everything the Fallen Paladin can be doing. Lengths, hit ticks and glint ticks come from the
 * animation table in docs/art/specs/fallen-paladin.md §7 (20 ticks = 1 s).
 *
 * <p>Telegraph rules for this boss: every blockable sword hit has a still "glint" pose exactly
 * 3 ticks (0.15 s) before it lands, the parry cue; its first hit is at least 9 ticks (0.45 s) in.
 * The unblockable beams and leap land at least 18 ticks (0.9 s) in, with red ground markers.
 */
public enum PaladinAction {
    NONE(0, null),
    INTRO(100, "intro"),
    CUT(24, "attack_cut", 11),
    THRUST(28, "attack_thrust", 14),
    /** Shield raised; the looping guard animation is driven by the base controller. Variable length. */
    GUARD(40, null),
    GUARD_BASH(18, "guard_bash", 9),
    COMBO(48, "attack_combo", 11, 21, 35),
    STAGGER(32, "stagger"),
    CAST_BEAMS(44, "cast_beams", 24),
    PHASE_TRANSITION(80, "phase_transition"),
    JUDGMENT_LEAP(48, "judgment_leap", 26);

    /** The glint (parry cue) comes this many ticks before each blockable hit. */
    public static final int GLINT_LEAD = 3;

    public final int length;
    public final String anim;
    public final int[] hitTicks;

    PaladinAction(int length, String anim, int... hitTicks) {
        this.length = length;
        this.anim = anim;
        this.hitTicks = hitTicks;
    }

    public static PaladinAction byOrdinal(int i) {
        PaladinAction[] v = values();
        return i >= 0 && i < v.length ? v[i] : NONE;
    }

    /** Sword and shield attacks: a shield blocks them, and a well-timed one parries them. */
    public boolean blockable() {
        return this == CUT || this == THRUST || this == GUARD_BASH || this == COMBO;
    }

    /** He takes no damage while these play (story beats, not fighting). */
    public boolean invulnerable() {
        return this == INTRO || this == PHASE_TRANSITION;
    }
}

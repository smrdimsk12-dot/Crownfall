package com.crownfall.entity.lord;

/**
 * Everything the Bandit Lord can be doing. Lengths and hit ticks come from the animation table in
 * docs/art/specs/bandit-lord.md §7 (20 ticks = 1 s). Every first hit is at least 12 ticks (0.6 s)
 * after the start: the telegraph rule for this boss.
 */
public enum LordAction {
    NONE(0, null),
    INTRO(80, "intro"),
    CLEAVE(32, "attack_cleave", 17),
    OVERHEAD(44, "attack_overhead", 21),
    SHIELD_BASH(22, "attack_shield_bash", 13),
    CALL_BANDITS(40, "call_bandits"),
    PHASE_TRANSITION(70, "phase_transition"),
    COMBO(52, "attack_combo", 14, 26, 40),
    CHARGE_WINDUP(20, "charge_windup"),
    /** Variable length; the looping charge_run animation is driven by the base controller. */
    CHARGE_RUN(40, null),
    CHARGE_CRASH(36, "charge_crash");

    public final int length;
    public final String anim;
    public final int[] hitTicks;

    LordAction(int length, String anim, int... hitTicks) {
        this.length = length;
        this.anim = anim;
        this.hitTicks = hitTicks;
    }

    public static LordAction byOrdinal(int i) {
        LordAction[] v = values();
        return i >= 0 && i < v.length ? v[i] : NONE;
    }

    /** The Lord takes no damage while these play (he is posing for the story, not fighting). */
    public boolean invulnerable() {
        return this == INTRO || this == PHASE_TRANSITION;
    }
}

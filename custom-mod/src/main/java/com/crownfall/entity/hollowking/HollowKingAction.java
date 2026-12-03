package com.crownfall.entity.hollowking;

/**
 * Everything the Hollow King can be doing. Lengths and hit ticks come from the animation table in
 * docs/art/specs/hollow-king.md §7 (20 ticks = 1 s). Every wind-up is at least 0.6 s, and every attack
 * leaves him open for a punish window.
 */
public enum HollowKingAction {
    NONE(0, null, false),
    /** He rises from his throne when the first player comes in (can't be hurt). */
    RISE(60, "rise", false),
    /** Hit 1.00 s: a straight downward cleave along a strip in front. */
    CLEAVE(36, "cleave", false, 20),
    /** Hit 0.80 s: the tower shield slams forward; it breaks a raised shield. */
    SHIELD_BASH(28, "shield_bash", false, 16),
    /** Hit 1.30 s: slate spikes rise in a ring round him. */
    STONE_STOMP(44, "stone_stomp", false, 26),
    /** He raises his shield: hits from the front are blocked while it's up. */
    GUARD(32, "guard", false),
    /** The phase change: he breathes out and every brazier goes dark at 2.4 s (can't be hurt). */
    DOUSE_THE_LIGHTS(80, "douse_the_lights", false, 48),
    /** Hit 1.10 s: crypt lanterns flicker up round the players. */
    CALL_LANTERNS(40, "call_lanterns", true, 22),
    /** A brazier was relit: the light hurts the Shard, he takes extra damage for 2 s. */
    STAGGER(40, "stagger", true);

    public final int length;
    public final String anim;
    /** Phase 2 only. */
    public final boolean phase2;
    public final int[] hitTicks;

    HollowKingAction(int length, String anim, boolean phase2, int... hitTicks) {
        this.length = length;
        this.anim = anim;
        this.phase2 = phase2;
        this.hitTicks = hitTicks;
    }

    public static HollowKingAction byOrdinal(int i) {
        HollowKingAction[] v = values();
        return i >= 0 && i < v.length ? v[i] : NONE;
    }

    /** He takes no damage while these play (story beats, not fighting). */
    public boolean invulnerable() {
        return this == RISE || this == DOUSE_THE_LIGHTS;
    }
}

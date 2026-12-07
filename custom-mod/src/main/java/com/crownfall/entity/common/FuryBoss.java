package com.crownfall.entity.common;

/**
 * A custom boss that takes part in {@link BossFury}: its last stand, arena hazards, multiplayer pressure and
 * enrage timer. Every Crownfall boss already has these two methods; implementing this is all it takes.
 */
public interface FuryBoss {
    /** True from the first hit (or the intro) until the fight is won or reset. */
    boolean isEngaged();

    /** Players the boss counted at the start of the fight (its health is scaled for them). */
    int getPartySize();
}

package com.crownfall.scaling;

/**
 * The three difficulty presets from docs/balance/scaling.csv (spec §8.2 and §13).
 * Values are the untested starting points from Phase 0; Phase 4 tunes them.
 */
public enum ScalingPreset {
    //            base levels per tier (index = tier 0..8)          distF cap  timeF cap rMin rMax elite hp/lvl  dmg/lvl armor/lvl party
    ADVENTURER(new int[]{1, 1, 1, 20, 32, 44, 56, 68, 82}, 1.5, 10, 0.5, 5, -2, 3, 3, 0.035, 0.020, 0.08, 0.30),
    CROWNFALL(new int[]{1, 1, 1, 22, 34, 46, 58, 70, 84}, 2.0, 14, 1.0, 8, -2, 3, 5, 0.045, 0.028, 0.12, 0.35),
    NIGHTMARE(new int[]{3, 3, 3, 26, 38, 50, 62, 74, 88}, 2.5, 18, 1.5, 12, -1, 4, 7, 0.055, 0.035, 0.15, 0.45);

    public final int[] baseLevelByTier;
    public final double distanceFactor;
    public final int distanceCap;
    public final double timeFactor;
    public final int timeCap;
    public final int randomMin;
    public final int randomMax;
    public final int eliteBonus;
    public final double hpPerLevel;
    public final double damagePerLevel;
    public final double armorPerLevel;
    public final double partyPerPlayer;

    ScalingPreset(int[] baseLevelByTier, double distanceFactor, int distanceCap, double timeFactor, int timeCap,
                  int randomMin, int randomMax, int eliteBonus, double hpPerLevel, double damagePerLevel,
                  double armorPerLevel, double partyPerPlayer) {
        this.baseLevelByTier = baseLevelByTier;
        this.distanceFactor = distanceFactor;
        this.distanceCap = distanceCap;
        this.timeFactor = timeFactor;
        this.timeCap = timeCap;
        this.randomMin = randomMin;
        this.randomMax = randomMax;
        this.eliteBonus = eliteBonus;
        this.hpPerLevel = hpPerLevel;
        this.damagePerLevel = damagePerLevel;
        this.armorPerLevel = armorPerLevel;
        this.partyPerPlayer = partyPerPlayer;
    }

    public int baseLevel(int tier) {
        return baseLevelByTier[Math.max(0, Math.min(baseLevelByTier.length - 1, tier))];
    }
}

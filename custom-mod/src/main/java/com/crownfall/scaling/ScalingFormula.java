package com.crownfall.scaling;

/**
 * The single scaling formula from spec §8.2. Pure functions, no Minecraft state, so the
 * GameTests can check them exactly.
 *
 * <pre>
 * mobLevel  = base(tier) + distanceFactor * (distance / 1000) [overworld only, capped]
 *           + timeFactor * (days / 10) [capped] + random(min..max) + eliteBonus
 * mobHP     = baseHP     * (1 + hpPerLevel * level) * partyMultiplier
 * mobDamage = baseDamage * (1 + damagePerLevel * level)
 * mobArmor  = baseArmor  + armorPerLevel * level
 * partyMultiplier = 1 + partyPerPlayer * (players - 1)   [bosses and elites only]
 * </pre>
 */
public final class ScalingFormula {
    private ScalingFormula() {}

    public static int level(ScalingPreset p, int tier, double distanceFromSpawn, boolean distanceCounts,
                            double worldDays, int randomRoll, boolean elite) {
        double distancePart = distanceCounts ? Math.min(p.distanceCap, p.distanceFactor * (distanceFromSpawn / 1000.0)) : 0;
        double timePart = Math.min(p.timeCap, p.timeFactor * (worldDays / 10.0));
        int level = p.baseLevel(tier) + (int) Math.floor(distancePart) + (int) Math.floor(timePart) + randomRoll
                + (elite ? p.eliteBonus : 0);
        return Math.max(1, level);
    }

    /** Clamp a level to a mob's band (for example Bandits: 4 to 14). */
    public static int clampToBand(int level, int min, int max) {
        return Math.max(min, Math.min(max, level));
    }

    public static double hpMultiplier(ScalingPreset p, int level) {
        return 1 + p.hpPerLevel * level;
    }

    public static double damageMultiplier(ScalingPreset p, int level) {
        return 1 + p.damagePerLevel * level;
    }

    public static double armorBonus(ScalingPreset p, int level) {
        return p.armorPerLevel * level;
    }

    public static double partyMultiplier(double perPlayer, int players) {
        return 1 + perPlayer * Math.max(0, players - 1);
    }
}

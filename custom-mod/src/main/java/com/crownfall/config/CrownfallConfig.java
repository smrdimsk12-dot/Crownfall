package com.crownfall.config;

import com.crownfall.scaling.ScalingPreset;
import net.minecraftforge.common.ForgeConfigSpec;
import org.apache.commons.lang3.tuple.Pair;

import java.util.List;

/**
 * Every number a balancer may want to tune. Values match docs/balance/*.csv.
 * COMMON is read on both sides at start-up (config/crownfall-common.toml); CLIENT holds display options.
 */
public final class CrownfallConfig {
    public static final Common COMMON;
    public static final ForgeConfigSpec COMMON_SPEC;
    public static final Client CLIENT;
    public static final ForgeConfigSpec CLIENT_SPEC;

    static {
        Pair<Common, ForgeConfigSpec> c = new ForgeConfigSpec.Builder().configure(Common::new);
        COMMON = c.getLeft();
        COMMON_SPEC = c.getRight();
        Pair<Client, ForgeConfigSpec> cl = new ForgeConfigSpec.Builder().configure(Client::new);
        CLIENT = cl.getLeft();
        CLIENT_SPEC = cl.getRight();
    }

    private CrownfallConfig() {}

    public static final class Common {
        // ---- scaling engine (spec §8.2) ----
        public final ForgeConfigSpec.BooleanValue scalingEnabled;
        public final ForgeConfigSpec.BooleanValue yieldToAutoLeveling;
        public final ForgeConfigSpec.EnumValue<ScalingPreset> preset;
        public final ForgeConfigSpec.ConfigValue<List<? extends String>> dimensionTiers;
        public final ForgeConfigSpec.ConfigValue<List<? extends String>> levelBands;
        public final ForgeConfigSpec.BooleanValue scaleAllMonsters;

        // ---- Bandits ----
        public final ForgeConfigSpec.DoubleValue banditHealthRaider;
        public final ForgeConfigSpec.DoubleValue banditHealthArcher;
        public final ForgeConfigSpec.DoubleValue banditHealthRogue;
        public final ForgeConfigSpec.DoubleValue banditHealthBrute;
        public final ForgeConfigSpec.DoubleValue banditCallForHelpRange;

        // ---- Bandit Lord (docs/balance/bosses.csv) ----
        public final ForgeConfigSpec.DoubleValue lordBaseHealth;
        public final ForgeConfigSpec.DoubleValue lordArmor;
        public final ForgeConfigSpec.DoubleValue lordCleaveDamage;
        public final ForgeConfigSpec.DoubleValue lordOverheadDamage;
        public final ForgeConfigSpec.DoubleValue lordShieldBashDamage;
        public final ForgeConfigSpec.DoubleValue lordComboDamage;
        public final ForgeConfigSpec.DoubleValue lordComboFinisherDamage;
        public final ForgeConfigSpec.DoubleValue lordChargeDamage;
        public final ForgeConfigSpec.DoubleValue lordPartyPerPlayer;
        public final ForgeConfigSpec.IntValue lordArenaRadius;
        public final ForgeConfigSpec.IntValue lordWipeResetSeconds;
        public final ForgeConfigSpec.IntValue lordCallBanditsCount;
        public final ForgeConfigSpec.DoubleValue lordStunnedDamageMultiplier;
        public final ForgeConfigSpec.IntValue lordLevel;

        Common(ForgeConfigSpec.Builder b) {
            b.comment("Crownfall mob scaling engine v1 (spec §8.2). Values per preset are in docs/balance/scaling.csv.").push("scaling");
            scalingEnabled = b.comment("Master switch for the level engine. When off, mobs keep their normal stats and show no level.")
                    .define("enabled", true);
            yieldToAutoLeveling = b.comment(
                    "If the Auto Leveling mod is installed, leave mob stats to it so no stat has two owners",
                    "(docs/research/scaling-mods-decision.md). Set to false only after Auto Leveling is removed or set to display-only.")
                    .define("yieldToAutoLeveling", true);
            preset = b.comment("Difficulty preset: ADVENTURER (easier), CROWNFALL (default) or NIGHTMARE.")
                    .defineEnum("preset", ScalingPreset.CROWNFALL);
            dimensionTiers = b.comment(
                    "Dimension tier table (progression.md). Format: dimension_id=tier (0..8). Unlisted dimensions use tier 1.",
                    "Only the Overworld adds the distance-from-spawn part of the formula.")
                    .defineListAllowEmpty(List.of("dimensionTiers"), () -> List.of(
                            "minecraft:overworld=1",
                            "twilightforest:twilight_forest=3",
                            "minecraft:the_nether=4",
                            "aether:the_aether=5",
                            "blue_skies:everbright=5",
                            "blue_skies:everdawn=5",
                            "undergarden:undergarden=6",
                            "deeperdarker:otherside=6",
                            "minecraft:the_end=7"), o -> o instanceof String s && s.contains("="));
            levelBands = b.comment("Per-mob level bands, clamped after the formula. Format: entity_id=min-max.")
                    .defineListAllowEmpty(List.of("levelBands"), () -> List.of("crownfall:bandit=4-14"),
                            o -> o instanceof String s && s.matches("[a-z0-9_.-]+:[a-z0-9_/.-]+=\\d+-\\d+"));
            scaleAllMonsters = b.comment("Scale every hostile mob (true) or only Crownfall's own mobs (false).")
                    .define("scaleAllMonsters", true);
            b.pop();

            b.comment("The Free Companies (bandits). Base stats at level 0; the scaling engine adds to them.").push("bandit");
            banditHealthRaider = b.defineInRange("healthRaider", 22.0, 1, 1000);
            banditHealthArcher = b.defineInRange("healthArcher", 18.0, 1, 1000);
            banditHealthRogue = b.defineInRange("healthRogue", 18.0, 1, 1000);
            banditHealthBrute = b.defineInRange("healthBrute", 34.0, 1, 1000);
            banditCallForHelpRange = b.comment("Blocks: bandits this close join the fight when one whistles.")
                    .defineInRange("callForHelpRange", 20.0, 0, 64);
            b.pop();

            b.comment("The Bandit Lord, T1 story boss (docs/balance/bosses.csv).").push("bandit_lord");
            lordBaseHealth = b.comment("Max health for one player. Party scaling multiplies this.")
                    .defineInRange("baseHealth", 500.0, 10, 100000);
            lordArmor = b.defineInRange("armor", 6.0, 0, 30);
            lordCleaveDamage = b.defineInRange("cleaveDamage", 9.0, 0, 1000);
            lordOverheadDamage = b.defineInRange("overheadDamage", 14.0, 0, 1000);
            lordShieldBashDamage = b.defineInRange("shieldBashDamage", 6.0, 0, 1000);
            lordComboDamage = b.defineInRange("comboDamage", 7.0, 0, 1000);
            lordComboFinisherDamage = b.defineInRange("comboFinisherDamage", 11.0, 0, 1000);
            lordChargeDamage = b.defineInRange("chargeDamage", 12.0, 0, 1000);
            lordPartyPerPlayer = b.comment("Max health multiplier per extra player in the arena: 1 + x * (players - 1).")
                    .defineInRange("partyPerPlayer", 0.35, 0, 5);
            lordArenaRadius = b.comment("Arena radius in blocks around the Lord's home point (his spawn).")
                    .defineInRange("arenaRadius", 16, 6, 64);
            lordWipeResetSeconds = b.comment("Seconds with no living player in the arena before the fight resets to full health.")
                    .defineInRange("wipeResetSeconds", 30, 1, 600);
            lordCallBanditsCount = b.comment("Bandits that answer his whistle at 75 % health (one more with 2+ players).")
                    .defineInRange("callBanditsCount", 2, 0, 8);
            lordStunnedDamageMultiplier = b.comment("Damage taken while dazed after crashing his charge into a wall.")
                    .defineInRange("stunnedDamageMultiplier", 1.5, 1, 5);
            lordLevel = b.comment("Level shown for the Lord (bosses have fixed tier stats, not scaled ones).")
                    .defineInRange("level", 15, 1, 100);
            b.pop();
        }
    }

    public static final class Client {
        public final ForgeConfigSpec.BooleanValue showMobLevels;
        public final ForgeConfigSpec.DoubleValue mobLevelRange;

        Client(ForgeConfigSpec.Builder b) {
            b.comment("Mob level HUD").push("hud");
            showMobLevels = b.comment("Show 'Lv N' above mobs that have a Crownfall level.").define("showMobLevels", true);
            mobLevelRange = b.comment("Only show levels for mobs within this many blocks.").defineInRange("mobLevelRange", 20.0, 2, 64);
            b.pop();
        }
    }
}

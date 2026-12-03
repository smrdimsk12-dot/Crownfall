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

        public final ForgeConfigSpec.DoubleValue paladinBaseHealth;
        public final ForgeConfigSpec.DoubleValue paladinArmor;
        public final ForgeConfigSpec.DoubleValue paladinCutDamage;
        public final ForgeConfigSpec.DoubleValue paladinThrustDamage;
        public final ForgeConfigSpec.DoubleValue paladinComboDamage;
        public final ForgeConfigSpec.DoubleValue paladinComboFinisherDamage;
        public final ForgeConfigSpec.DoubleValue paladinBashDamage;
        public final ForgeConfigSpec.DoubleValue paladinBeamDamage;
        public final ForgeConfigSpec.DoubleValue paladinLeapDamage;
        public final ForgeConfigSpec.IntValue paladinParryWindowTicks;
        public final ForgeConfigSpec.DoubleValue paladinStaggerDamageMultiplier;
        public final ForgeConfigSpec.DoubleValue paladinPartyPerPlayer;
        public final ForgeConfigSpec.IntValue paladinArenaRadius;
        public final ForgeConfigSpec.IntValue paladinWipeResetSeconds;
        public final ForgeConfigSpec.IntValue paladinLevel;
        public final ForgeConfigSpec.DoubleValue thornmotherBaseHealth;
        public final ForgeConfigSpec.DoubleValue thornmotherArmor;
        public final ForgeConfigSpec.DoubleValue thornmotherLashDamage;
        public final ForgeConfigSpec.DoubleValue thornmotherSpikeDamage;
        public final ForgeConfigSpec.DoubleValue thornmotherThornDamage;
        public final ForgeConfigSpec.DoubleValue thornmotherComboDamage;
        public final ForgeConfigSpec.DoubleValue thornmotherComboFinisherDamage;
        public final ForgeConfigSpec.DoubleValue thornmotherSeedBurstDamage;
        public final ForgeConfigSpec.DoubleValue thornmotherFireMultiplier;
        public final ForgeConfigSpec.IntValue thornmotherMaxThornlings;
        public final ForgeConfigSpec.DoubleValue thornmotherPartyPerPlayer;
        public final ForgeConfigSpec.IntValue thornmotherArenaRadius;
        public final ForgeConfigSpec.IntValue thornmotherWipeResetSeconds;
        public final ForgeConfigSpec.IntValue thornmotherLevel;
        public final ForgeConfigSpec.DoubleValue forgefatherBaseHealth;
        public final ForgeConfigSpec.DoubleValue forgefatherArmor;
        public final ForgeConfigSpec.DoubleValue forgefatherSlamDamage;
        public final ForgeConfigSpec.DoubleValue forgefatherPunchDamage;
        public final ForgeConfigSpec.DoubleValue forgefatherSweepDamage;
        public final ForgeConfigSpec.DoubleValue forgefatherQuakeDamage;
        public final ForgeConfigSpec.DoubleValue forgefatherVentDamage;
        public final ForgeConfigSpec.DoubleValue forgefatherEmberLineDamage;
        public final ForgeConfigSpec.DoubleValue forgefatherHeatAuraDamage;
        public final ForgeConfigSpec.DoubleValue forgefatherBackMultiplier;
        public final ForgeConfigSpec.DoubleValue forgefatherPartyPerPlayer;
        public final ForgeConfigSpec.IntValue forgefatherArenaRadius;
        public final ForgeConfigSpec.IntValue forgefatherWipeResetSeconds;
        public final ForgeConfigSpec.IntValue forgefatherLevel;

        public final ForgeConfigSpec.DoubleValue drownedKingBaseHealth;
        public final ForgeConfigSpec.DoubleValue drownedKingArmor;
        public final ForgeConfigSpec.DoubleValue drownedKingChopDamage;
        public final ForgeConfigSpec.DoubleValue drownedKingSweepDamage;
        public final ForgeConfigSpec.DoubleValue drownedKingHookDamage;
        public final ForgeConfigSpec.DoubleValue drownedKingWaveDamage;
        public final ForgeConfigSpec.DoubleValue drownedKingPartyPerPlayer;
        public final ForgeConfigSpec.IntValue drownedKingMaxSailors;
        public final ForgeConfigSpec.BooleanValue drownedKingFloods;
        public final ForgeConfigSpec.IntValue drownedKingArenaRadius;
        public final ForgeConfigSpec.IntValue drownedKingWipeResetSeconds;
        public final ForgeConfigSpec.IntValue drownedKingLevel;

        public final ForgeConfigSpec.DoubleValue hollowKingBaseHealth;
        public final ForgeConfigSpec.DoubleValue hollowKingArmor;
        public final ForgeConfigSpec.DoubleValue hollowKingCleaveDamage;
        public final ForgeConfigSpec.DoubleValue hollowKingBashDamage;
        public final ForgeConfigSpec.DoubleValue hollowKingStompDamage;
        public final ForgeConfigSpec.DoubleValue hollowKingStaggerMultiplier;
        public final ForgeConfigSpec.DoubleValue hollowKingPartyPerPlayer;
        public final ForgeConfigSpec.IntValue hollowKingMaxLanterns;
        public final ForgeConfigSpec.IntValue hollowKingArenaRadius;
        public final ForgeConfigSpec.IntValue hollowKingWipeResetSeconds;
        public final ForgeConfigSpec.IntValue hollowKingLevel;

        public final ForgeConfigSpec.DoubleValue stormPaladinBaseHealth;
        public final ForgeConfigSpec.DoubleValue stormPaladinArmor;
        public final ForgeConfigSpec.DoubleValue stormPaladinThrustDamage;
        public final ForgeConfigSpec.DoubleValue stormPaladinSpinDamage;
        public final ForgeConfigSpec.DoubleValue stormPaladinRisingCutDamage;
        public final ForgeConfigSpec.DoubleValue stormPaladinLightningDamage;
        public final ForgeConfigSpec.DoubleValue stormPaladinDashDamage;
        public final ForgeConfigSpec.DoubleValue stormPaladinWindPush;
        public final ForgeConfigSpec.DoubleValue stormPaladinPartyPerPlayer;
        public final ForgeConfigSpec.BooleanValue stormPaladinBreaksFloor;
        public final ForgeConfigSpec.IntValue stormPaladinArenaRadius;
        public final ForgeConfigSpec.IntValue stormPaladinWipeResetSeconds;
        public final ForgeConfigSpec.IntValue stormPaladinLevel;

        public final ForgeConfigSpec.DoubleValue voidSovereignBaseHealth;
        public final ForgeConfigSpec.DoubleValue voidSovereignArmor;
        public final ForgeConfigSpec.DoubleValue voidSovereignStaffDamage;
        public final ForgeConfigSpec.DoubleValue voidSovereignTabletDamage;
        public final ForgeConfigSpec.DoubleValue voidSovereignFireDamage;
        public final ForgeConfigSpec.DoubleValue voidSovereignVoidFloorDamage;
        public final ForgeConfigSpec.DoubleValue voidSovereignPartyPerPlayer;
        public final ForgeConfigSpec.IntValue voidSovereignMaxEchoes;
        public final ForgeConfigSpec.IntValue voidSovereignArenaRadius;
        public final ForgeConfigSpec.IntValue voidSovereignWipeResetSeconds;
        public final ForgeConfigSpec.IntValue voidSovereignLevel;

        public final ForgeConfigSpec.DoubleValue hollowEmperorBaseHealth;
        public final ForgeConfigSpec.DoubleValue hollowEmperorArmor;
        public final ForgeConfigSpec.DoubleValue hollowEmperorCleaveDamage;
        public final ForgeConfigSpec.DoubleValue hollowEmperorSweepDamage;
        public final ForgeConfigSpec.DoubleValue hollowEmperorThrustDamage;
        public final ForgeConfigSpec.DoubleValue hollowEmperorStormDamage;
        public final ForgeConfigSpec.DoubleValue hollowEmperorBeamDamage;
        public final ForgeConfigSpec.DoubleValue hollowEmperorHollowResist;
        public final ForgeConfigSpec.DoubleValue hollowEmperorPartyPerPlayer;
        public final ForgeConfigSpec.IntValue hollowEmperorMaxHost;
        public final ForgeConfigSpec.IntValue hollowEmperorArenaRadius;
        public final ForgeConfigSpec.IntValue hollowEmperorWipeResetSeconds;
        public final ForgeConfigSpec.IntValue hollowEmperorLevel;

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

            b.comment("The Fallen Paladin, T2 story boss. His fight teaches blocking and parrying (docs/balance/bosses.csv).").push("fallen_paladin");
            paladinBaseHealth = b.comment("Max health for one player. Party scaling multiplies this.")
                    .defineInRange("baseHealth", 900.0, 10, 100000);
            paladinArmor = b.defineInRange("armor", 10.0, 0, 30);
            paladinCutDamage = b.defineInRange("cutDamage", 12.0, 0, 1000);
            paladinThrustDamage = b.defineInRange("thrustDamage", 14.0, 0, 1000);
            paladinComboDamage = b.defineInRange("comboDamage", 10.0, 0, 1000);
            paladinComboFinisherDamage = b.defineInRange("comboFinisherDamage", 13.0, 0, 1000);
            paladinBashDamage = b.defineInRange("guardBashDamage", 8.0, 0, 1000);
            paladinBeamDamage = b.comment("Holy beams: magic damage, ignores armor and shields. Dodge the markers.")
                    .defineInRange("beamDamage", 10.0, 0, 1000);
            paladinLeapDamage = b.comment("Judgment leap landing (phase 2): breaks a raised shield, then hits.")
                    .defineInRange("leapDamage", 16.0, 0, 1000);
            paladinParryWindowTicks = b.comment("A shield raised this many ticks or fewer before a sword hit lands is a parry: no damage, and he staggers.")
                    .defineInRange("parryWindowTicks", 8, 0, 40);
            paladinStaggerDamageMultiplier = b.comment("Damage he takes while staggered.")
                    .defineInRange("staggerDamageMultiplier", 1.5, 1, 5);
            paladinPartyPerPlayer = b.comment("Max health multiplier per extra player in the arena: 1 + x * (players - 1).")
                    .defineInRange("partyPerPlayer", 0.35, 0, 5);
            paladinArenaRadius = b.comment("Arena radius in blocks around his home point (his spawn).")
                    .defineInRange("arenaRadius", 17, 6, 64);
            paladinWipeResetSeconds = b.comment("Seconds with no living player in the arena before the fight resets to full health.")
                    .defineInRange("wipeResetSeconds", 30, 1, 600);
            paladinLevel = b.comment("Level shown for the Paladin.")
                    .defineInRange("level", 25, 1, 100);
            b.pop();

            b.comment("The Thornmother, T3 story boss. Her fight teaches positioning and adds (docs/balance/bosses.csv).").push("thornmother");
            thornmotherBaseHealth = b.comment("Max health for one player. Party scaling multiplies this.")
                    .defineInRange("baseHealth", 1400.0, 1, 100000);
            thornmotherArmor = b.defineInRange("armor", 8.0, 0, 30);
            thornmotherLashDamage = b.comment("Vine lash: a wide sweep in front of her.").defineInRange("vineLashDamage", 14.0, 0, 1000);
            thornmotherSpikeDamage = b.comment("Root spikes under the red markers; they also throw you up.").defineInRange("rootSpikeDamage", 12.0, 0, 1000);
            thornmotherThornDamage = b.comment("Each of the three thorn arrows.").defineInRange("thornDamage", 7.0, 0, 1000);
            thornmotherComboDamage = b.comment("Lash combo, first two strikes (phase 2).").defineInRange("lashComboDamage", 10.0, 0, 1000);
            thornmotherComboFinisherDamage = b.comment("Lash combo, the overhead crack (phase 2).").defineInRange("lashComboFinisherDamage", 15.0, 0, 1000);
            thornmotherSeedBurstDamage = b.comment("Seed burst: the ring around her (phase 2).").defineInRange("seedBurstDamage", 12.0, 0, 1000);
            thornmotherFireMultiplier = b.comment("Damage multiplier for fire (dry old wood).").defineInRange("fireMultiplier", 1.5, 0, 10);
            thornmotherMaxThornlings = b.comment("Most thornlings she keeps alive at once (2 + players, up to this).").defineInRange("maxThornlings", 6, 0, 20);
            thornmotherPartyPerPlayer = b.comment("Max health multiplier per extra player in the arena: 1 + x * (players - 1).")
                    .defineInRange("partyHealthPerPlayer", 0.35, 0, 5);
            thornmotherArenaRadius = b.comment("Arena radius in blocks around her home point (her spawn).")
                    .defineInRange("arenaRadius", 20, 8, 64);
            thornmotherWipeResetSeconds = b.comment("Seconds with no living player in the arena before the fight resets to full health.")
                    .defineInRange("wipeResetSeconds", 30, 1, 600);
            thornmotherLevel = b.comment("Level shown for the Thornmother.")
                    .defineInRange("level", 35, 1, 100);
            b.pop();

            b.comment("The Forgefather, T4 story boss. His fight teaches reading the arena: lava runs where the hammer lands (docs/balance/bosses.csv).").push("forgefather");
            forgefatherBaseHealth = b.comment("Max health for one player. Party scaling multiplies this.")
                    .defineInRange("baseHealth", 2000.0, 1, 100000);
            forgefatherArmor = b.defineInRange("armor", 12.0, 0, 30);
            forgefatherSlamDamage = b.comment("Hammer slam: the circle where the hammer lands.").defineInRange("hammerSlamDamage", 18.0, 0, 1000);
            forgefatherPunchDamage = b.comment("Anvil punch: a strip straight in front of him.").defineInRange("anvilPunchDamage", 16.0, 0, 1000);
            forgefatherSweepDamage = b.comment("Hammer sweep: a wide arc in front of him.").defineInRange("hammerSweepDamage", 14.0, 0, 1000);
            forgefatherQuakeDamage = b.comment("Forge quake: each of the three slams (phase 2).").defineInRange("forgeQuakeDamage", 12.0, 0, 1000);
            forgefatherVentDamage = b.comment("Bellows vent: the fire cone from his back (phase 2); also 5 s of fire.").defineInRange("bellowsVentDamage", 14.0, 0, 1000);
            forgefatherEmberLineDamage = b.comment("Lava lines from the slams: damage every 0.5 s while you stand in one, plus 3 s of fire.")
                    .defineInRange("lavaLineDamage", 4.0, 0, 1000);
            forgefatherHeatAuraDamage = b.comment("Overheated (phase 2): damage per second to anyone within 3.5 blocks of him. 0 turns it off.")
                    .defineInRange("heatAuraDamage", 1.0, 0, 100);
            forgefatherBackMultiplier = b.comment("Damage multiplier for hits on his open back during the bellows vent.").defineInRange("openBackMultiplier", 1.5, 1, 10);
            forgefatherPartyPerPlayer = b.comment("Max health multiplier per extra player in the arena: 1 + x * (players - 1).")
                    .defineInRange("partyHealthPerPlayer", 0.35, 0, 5);
            forgefatherArenaRadius = b.comment("Arena radius in blocks around his home point (his spawn).")
                    .defineInRange("arenaRadius", 20, 8, 64);
            forgefatherWipeResetSeconds = b.comment("Seconds with no living player in the arena before the fight resets to full health.")
                    .defineInRange("wipeResetSeconds", 30, 1, 600);
            forgefatherLevel = b.comment("Level shown for the Forgefather.")
                    .defineInRange("level", 45, 1, 100);
            b.pop();

            b.comment("The Drowned King, T5 story boss. At half health he calls the tide and the fight moves into water (docs/balance/bosses.csv).").push("drownedKing");
            drownedKingBaseHealth = b.comment("Max health for one player. Party scaling multiplies this.")
                    .defineInRange("baseHealth", 2600.0, 1, 100000);
            drownedKingArmor = b.defineInRange("armor", 12.0, 0, 30);
            drownedKingChopDamage = b.comment("Halberd chop: a short strip in front of him.").defineInRange("halberdChopDamage", 18.0, 0, 1000);
            drownedKingSweepDamage = b.comment("Halberd sweep: a wide arc in front of him.").defineInRange("halberdSweepDamage", 14.0, 0, 1000);
            drownedKingHookDamage = b.comment("Hook pull: drags the target to him.").defineInRange("hookPullDamage", 10.0, 0, 1000);
            drownedKingWaveDamage = b.comment("Wave slam (phase 2): a long band of water in front of him.").defineInRange("waveSlamDamage", 14.0, 0, 1000);
            drownedKingPartyPerPlayer = b.comment("Max health multiplier per extra player in the arena: 1 + x * (players - 1).")
                    .defineInRange("partyHealthPerPlayer", 0.35, 0, 5);
            drownedKingMaxSailors = b.comment("Most drowned sailors the bell can have up at once (also capped at 2 + players).")
                    .defineInRange("maxSailors", 6, 0, 20);
            drownedKingFloods = b.comment("Whether calling the tide floods the arena with real water (drained when the fight ends).")
                    .define("floodsArena", true);
            drownedKingArenaRadius = b.comment("Arena radius in blocks around his home point (his spawn).")
                    .defineInRange("arenaRadius", 18, 8, 64);
            drownedKingWipeResetSeconds = b.comment("Seconds with no living player in the arena before the fight resets to full health.")
                    .defineInRange("wipeResetSeconds", 30, 1, 600);
            drownedKingLevel = b.comment("Level shown for the Drowned King.")
                    .defineInRange("level", 55, 1, 100);
            b.pop();

            b.comment("The Hollow King, T6 story boss. At half health he douses the lights; relighting a campfire makes him stagger (docs/balance/bosses.csv).").push("hollowKing");
            hollowKingBaseHealth = b.comment("Max health for one player. Party scaling multiplies this.")
                    .defineInRange("baseHealth", 3200.0, 1, 100000);
            hollowKingArmor = b.defineInRange("armor", 14.0, 0, 30);
            hollowKingCleaveDamage = b.comment("Cleave: a strip straight in front of him.").defineInRange("cleaveDamage", 20.0, 0, 1000);
            hollowKingBashDamage = b.comment("Shield bash: a short circle in front; it also breaks a raised shield.").defineInRange("shieldBashDamage", 14.0, 0, 1000);
            hollowKingStompDamage = b.comment("Stone stomp: slate spikes in a ring round him.").defineInRange("stoneStompDamage", 16.0, 0, 1000);
            hollowKingStaggerMultiplier = b.comment("Damage multiplier while he staggers from a relit brazier.").defineInRange("staggerMultiplier", 1.5, 1, 10);
            hollowKingPartyPerPlayer = b.comment("Max health multiplier per extra player in the arena: 1 + x * (players - 1).")
                    .defineInRange("partyHealthPerPlayer", 0.35, 0, 5);
            hollowKingMaxLanterns = b.comment("Most crypt lanterns he can have out at once (also capped at 2 + players).")
                    .defineInRange("maxLanterns", 6, 0, 20);
            hollowKingArenaRadius = b.comment("Arena radius in blocks around his home point (his throne).")
                    .defineInRange("arenaRadius", 20, 8, 64);
            hollowKingWipeResetSeconds = b.comment("Seconds with no living player in the arena before the fight resets to full health.")
                    .defineInRange("wipeResetSeconds", 30, 1, 600);
            hollowKingLevel = b.comment("Level shown for the Hollow King.")
                    .defineInRange("level", 65, 1, 100);
            b.pop();

            b.comment("The Storm Paladin, T6 story boss. At half health she breaks the floor into platforms and fights as the storm (docs/balance/bosses.csv).").push("stormPaladin");
            stormPaladinBaseHealth = b.comment("Max health for one player. Party scaling multiplies this.")
                    .defineInRange("baseHealth", 3000.0, 1, 100000);
            stormPaladinArmor = b.defineInRange("armor", 12.0, 0, 30);
            stormPaladinThrustDamage = b.comment("Glaive thrust: a strip in front of her.").defineInRange("glaiveThrustDamage", 18.0, 0, 1000);
            stormPaladinSpinDamage = b.comment("Glaive spin: a ring round her, hits twice.").defineInRange("glaiveSpinDamage", 13.0, 0, 1000);
            stormPaladinRisingCutDamage = b.comment("Rising cut: an arc in front that throws the player up.").defineInRange("risingCutDamage", 15.0, 0, 1000);
            stormPaladinLightningDamage = b.comment("Call lightning (phase 2): everyone on the struck platform.").defineInRange("lightningDamage", 16.0, 0, 1000);
            stormPaladinDashDamage = b.comment("Bolt dash (phase 2): the shock where she lands.").defineInRange("boltDashDamage", 8.0, 0, 1000);
            stormPaladinWindPush = b.comment("Phase 2 wind gust: how hard it pushes players sideways.").defineInRange("windPush", 0.6, 0, 5);
            stormPaladinPartyPerPlayer = b.comment("Max health multiplier per extra player in the arena: 1 + x * (players - 1).")
                    .defineInRange("partyHealthPerPlayer", 0.35, 0, 5);
            stormPaladinBreaksFloor = b.comment("Whether phase 2 really breaks the arena floor into platforms (mended when the fight ends).")
                    .define("breaksFloor", true);
            stormPaladinArenaRadius = b.comment("Arena radius in blocks around the arena centre (the arena:center marker, or her spawn).")
                    .defineInRange("arenaRadius", 18, 8, 64);
            stormPaladinWipeResetSeconds = b.comment("Seconds with no living player in the arena before the fight resets to full health.")
                    .defineInRange("wipeResetSeconds", 30, 1, 600);
            stormPaladinLevel = b.comment("Level shown for the Storm Paladin.")
                    .defineInRange("level", 68, 1, 100);
            b.pop();

            b.comment("The Void Sovereign, optional T7 boss in the outer End (Herald's Landing). Each page of his scroll calls up echoes of earlier lessons (docs/balance/bosses.csv).").push("voidSovereign");
            voidSovereignBaseHealth = b.comment("Max health for one player. Party scaling multiplies this.")
                    .defineInRange("baseHealth", 4200.0, 1, 100000);
            voidSovereignArmor = b.defineInRange("armor", 14.0, 0, 30);
            voidSovereignStaffDamage = b.comment("Staff strike: an arc in front of him (parry it).").defineInRange("staffStrikeDamage", 22.0, 0, 1000);
            voidSovereignTabletDamage = b.comment("Tablet volley: each of the four tablets where it lands.").defineInRange("tabletDamage", 14.0, 0, 1000);
            voidSovereignFireDamage = b.comment("Echo of fire: each marked circle when it erupts.").defineInRange("echoFireDamage", 16.0, 0, 1000);
            voidSovereignVoidFloorDamage = b.comment("Echo of the platforms: every half second on the floor while the void covers it.").defineInRange("voidFloorDamage", 6.0, 0, 1000);
            voidSovereignPartyPerPlayer = b.comment("Max health multiplier per extra player in the arena: 1 + x * (players - 1).")
                    .defineInRange("partyHealthPerPlayer", 0.35, 0, 5);
            voidSovereignMaxEchoes = b.comment("Most Hollow Host echoes (soldiers) he can have up at once.").defineInRange("maxEchoSoldiers", 6, 0, 20);
            voidSovereignArenaRadius = b.comment("Arena radius in blocks around the arena centre (the arena:center marker, or his spawn).")
                    .defineInRange("arenaRadius", 24, 8, 64);
            voidSovereignWipeResetSeconds = b.comment("Seconds with no living player in the arena before the fight resets to full health.")
                    .defineInRange("wipeResetSeconds", 30, 1, 600);
            voidSovereignLevel = b.comment("Level shown for the Void Sovereign.").defineInRange("level", 85, 1, 100);
            b.pop();

            b.comment("The Hollow Emperor, the T8 final boss in the Throne Realm (the Eclipse Throne). Three phases (docs/balance/bosses.csv).").push("hollowEmperor");
            hollowEmperorBaseHealth = b.comment("Max health for one player. Party scaling multiplies this.")
                    .defineInRange("baseHealth", 6000.0, 1, 100000);
            hollowEmperorArmor = b.defineInRange("armor", 16.0, 0, 30);
            hollowEmperorCleaveDamage = b.comment("Royal cleave: a strip straight in front of him.").defineInRange("royalCleaveDamage", 26.0, 0, 1000);
            hollowEmperorSweepDamage = b.comment("Sweep: a wide arc in front (parry it).").defineInRange("sweepDamage", 20.0, 0, 1000);
            hollowEmperorThrustDamage = b.comment("Desperate thrust (phase 3): a long strip in front (parry it).").defineInRange("desperateThrustDamage", 24.0, 0, 1000);
            hollowEmperorStormDamage = b.comment("Hollow storm (phase 2): each armor piece where it strikes.").defineInRange("hollowStormDamage", 18.0, 0, 1000);
            hollowEmperorBeamDamage = b.comment("Eclipse beam (phase 2): every quarter second in the beam.").defineInRange("eclipseBeamDamage", 7.0, 0, 1000);
            hollowEmperorHollowResist = b.comment("Phase 2: the share of damage the floating armor lets through outside his open windows.")
                    .defineInRange("hollowDamageTaken", 0.35, 0, 1);
            hollowEmperorPartyPerPlayer = b.comment("Max health multiplier per extra player in the arena: 1 + x * (players - 1).")
                    .defineInRange("partyHealthPerPlayer", 0.35, 0, 5);
            hollowEmperorMaxHost = b.comment("Most Hollow Host soldiers up at once in his fight.").defineInRange("maxHost", 8, 0, 30);
            hollowEmperorArenaRadius = b.comment("Arena radius in blocks around the arena centre (the arena:center marker, or his throne).")
                    .defineInRange("arenaRadius", 24, 8, 64);
            hollowEmperorWipeResetSeconds = b.comment("Seconds with no living player in the arena before the fight resets to full health.")
                    .defineInRange("wipeResetSeconds", 30, 1, 600);
            hollowEmperorLevel = b.comment("Level shown for the Hollow Emperor.").defineInRange("level", 95, 1, 100);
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

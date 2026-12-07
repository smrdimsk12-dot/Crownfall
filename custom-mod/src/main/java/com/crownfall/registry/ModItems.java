package com.crownfall.registry;

import com.crownfall.item.FlavourItem;

import com.crownfall.Crownfall;
import com.crownfall.item.BehaviourTrinketItem;
import com.crownfall.item.CrownfallShieldItem;
import com.crownfall.item.PilgrimsPendantItem;
import com.crownfall.item.ShortbowItem;
import com.crownfall.item.StoryItem;
import com.crownfall.item.TrinketEffects;
import com.crownfall.item.TrinketItem;
import com.crownfall.item.WaywatcherLanternItem;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.CrossbowItem;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SwordItem;
import net.minecraftforge.common.ForgeSpawnEggItem;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.List;

/**
 * Items. Weapon damage = 1 (hand) + tier bonus 2.5 + the number below; speed = 4 + the modifier below.
 * The numbers and DPS are in docs/balance/weapons.csv. Better Combat movesets live in
 * data/crownfall/weapon_attributes/.
 */
public final class ModItems {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, Crownfall.MOD_ID);

    // ---- Squire's Steel armor (T1) ----
    public static final RegistryObject<ArmorItem> SQUIRES_STEEL_HELMET = armor("squires_steel_helmet", ArmorItem.Type.HELMET);
    public static final RegistryObject<ArmorItem> SQUIRES_STEEL_CHESTPLATE = armor("squires_steel_chestplate", ArmorItem.Type.CHESTPLATE);
    public static final RegistryObject<ArmorItem> SQUIRES_STEEL_LEGGINGS = armor("squires_steel_leggings", ArmorItem.Type.LEGGINGS);
    public static final RegistryObject<ArmorItem> SQUIRES_STEEL_BOOTS = armor("squires_steel_boots", ArmorItem.Type.BOOTS);

    // ---- Squire's Steel weapons (T1) ----
    /** 8.5 damage, 1.2 speed, two-handed (Better Combat claymore). */
    public static final RegistryObject<SwordItem> SQUIRES_STEEL_LONGSWORD = sword("squires_steel_longsword", 5, -2.8f);
    /** 6.5 damage, 1.6 speed, one-handed (sword). */
    public static final RegistryObject<SwordItem> SQUIRES_STEEL_ARMING_SWORD = sword("squires_steel_arming_sword", 3, -2.4f);
    /** 7.5 damage, 1.2 speed, one-handed (mace). */
    public static final RegistryObject<SwordItem> SQUIRES_STEEL_MACE = sword("squires_steel_mace", 4, -2.8f);
    /** 6.5 damage, 1.4 speed, two-handed with long reach (spear). */
    public static final RegistryObject<SwordItem> SQUIRES_STEEL_SPEAR = sword("squires_steel_spear", 3, -2.6f);
    /** 4.5 damage, 2.2 speed, dual wield (dagger). */
    public static final RegistryObject<SwordItem> SQUIRES_STEEL_DAGGER = sword("squires_steel_dagger", 1, -1.8f);
    public static final RegistryObject<ShortbowItem> SQUIRES_STEEL_SHORTBOW = ITEMS.register("squires_steel_shortbow",
            () -> new ShortbowItem(new Item.Properties().durability(420)));

    // ---- T1 trinkets (Curios; slot from the item tag) and story items ----
    public static final RegistryObject<TrinketItem> COPPER_BAND = ITEMS.register("copper_band", () -> new TrinketItem(
            new Item.Properties(), "item.crownfall.copper_band.desc",
            new TrinketItem.Bonus(() -> Attributes.ARMOR, 1.0, AttributeModifier.Operation.ADDITION)));
    public static final RegistryObject<TrinketItem> BANDIT_SIGNET = ITEMS.register("bandit_signet", () -> new TrinketItem(
            new Item.Properties(), "item.crownfall.bandit_signet.desc",
            new TrinketItem.Bonus(() -> Attributes.ATTACK_SPEED, 0.05, AttributeModifier.Operation.MULTIPLY_BASE),
            new TrinketItem.Bonus(() -> Attributes.ARMOR, -1.0, AttributeModifier.Operation.ADDITION)));
    public static final RegistryObject<PilgrimsPendantItem> PILGRIMS_PENDANT = ITEMS.register("pilgrims_pendant",
            () -> new PilgrimsPendantItem(new Item.Properties()));
    public static final RegistryObject<TrinketItem> SQUIRES_BELT = ITEMS.register("squires_belt", () -> new TrinketItem(
            new Item.Properties(), "item.crownfall.squires_belt.desc",
            new TrinketItem.Bonus(() -> Attributes.KNOCKBACK_RESISTANCE, 0.1, AttributeModifier.Operation.ADDITION)));
    public static final RegistryObject<TrinketItem> LUCKY_HORSESHOE = ITEMS.register("lucky_horseshoe", () -> new TrinketItem(
            new Item.Properties(), "item.crownfall.lucky_horseshoe.desc",
            new TrinketItem.Bonus(() -> Attributes.LUCK, 1.0, AttributeModifier.Operation.ADDITION)));
    public static final RegistryObject<WaywatcherLanternItem> WAYWATCHER_LANTERN = ITEMS.register("waywatcher_lantern",
            () -> new WaywatcherLanternItem(new Item.Properties()));
    /** T1 gate item: "you've earned your spurs". Phase 4 gates T2 on it. */
    public static final RegistryObject<StoryItem> SQUIRES_SPURS = ITEMS.register("squires_spurs",
            () -> new StoryItem(new Item.Properties(), "item.crownfall.squires_spurs", 0));
    /** The Bandit Lord's Keepsake: a hand-carved wooden toy knight. */
    // ---- Echoes (0.6): Ascension rematches at a beaten boss's altar ----
    public static final RegistryObject<com.crownfall.item.RemembranceCandleItem> REMEMBRANCE_CANDLE = ITEMS.register("remembrance_candle",
            () -> new com.crownfall.item.RemembranceCandleItem(new Item.Properties().stacksTo(16).rarity(Rarity.RARE)));
    public static final RegistryObject<FlavourItem> ECHO_SHARD = ITEMS.register("echo_shard",
            () -> new FlavourItem(new Item.Properties().rarity(Rarity.RARE), "item.crownfall.echo_shard"));

    public static final RegistryObject<StoryItem> KEEPSAKE_BANDIT_LORD = ITEMS.register("keepsake_bandit_lord",
            () -> new StoryItem(new Item.Properties(), "item.crownfall.keepsake_bandit_lord", 4));

    /** T2 gate item: beating the Fallen Paladin. Phase 4 opens the Twilight Forest and the Verdant Reach on it. */
    public static final RegistryObject<StoryItem> KNIGHTS_SEAL = ITEMS.register("knights_seal",
            () -> new StoryItem(new Item.Properties().stacksTo(1).fireResistant(), "item.crownfall.knights_seal", 0));
    /** The Fallen Paladin's Keepsake: a worn prayer card with a pressed sunflower. */
    public static final RegistryObject<StoryItem> KEEPSAKE_FALLEN_PALADIN = ITEMS.register("keepsake_fallen_paladin",
            () -> new StoryItem(new Item.Properties(), "item.crownfall.keepsake_fallen_paladin", 4));

    // ---- Knightsteel (T2): armor, weapons (damage = 1 + 3.5 + n), crossbow and the Knight's kite shield ----
    public static final RegistryObject<ArmorItem> KNIGHTSTEEL_HELMET = armor("knightsteel_helmet", ModMaterials.KNIGHTSTEEL_ARMOR, ArmorItem.Type.HELMET);
    public static final RegistryObject<ArmorItem> KNIGHTSTEEL_CHESTPLATE = armor("knightsteel_chestplate", ModMaterials.KNIGHTSTEEL_ARMOR, ArmorItem.Type.CHESTPLATE);
    public static final RegistryObject<ArmorItem> KNIGHTSTEEL_LEGGINGS = armor("knightsteel_leggings", ModMaterials.KNIGHTSTEEL_ARMOR, ArmorItem.Type.LEGGINGS);
    public static final RegistryObject<ArmorItem> KNIGHTSTEEL_BOOTS = armor("knightsteel_boots", ModMaterials.KNIGHTSTEEL_ARMOR, ArmorItem.Type.BOOTS);
    /** 9.5 damage, 1.2 speed (claymore). */
    public static final RegistryObject<SwordItem> KNIGHTSTEEL_LONGSWORD = sword("knightsteel_longsword", ModMaterials.KNIGHTSTEEL_TIER, 5, -2.8f);
    /** 7.5 damage, 1.6 speed (sword): one hand, a shield in the other. */
    public static final RegistryObject<SwordItem> KNIGHTSTEEL_ARMING_SWORD = sword("knightsteel_arming_sword", ModMaterials.KNIGHTSTEEL_TIER, 3, -2.4f);
    /** 8.5 damage, 1.2 speed (mace). */
    public static final RegistryObject<SwordItem> KNIGHTSTEEL_MACE = sword("knightsteel_mace", ModMaterials.KNIGHTSTEEL_TIER, 4, -2.8f);
    /** 7.5 damage, 1.4 speed (spear). */
    public static final RegistryObject<SwordItem> KNIGHTSTEEL_SPEAR = sword("knightsteel_spear", ModMaterials.KNIGHTSTEEL_TIER, 3, -2.6f);
    /** 5.5 damage, 2.2 speed (dagger). */
    public static final RegistryObject<SwordItem> KNIGHTSTEEL_RONDEL = sword("knightsteel_rondel", ModMaterials.KNIGHTSTEEL_TIER, 1, -1.8f);
    /** Vanilla crossbow behaviour, 1.4x durability: knights don't shoot bows. */
    public static final RegistryObject<CrossbowItem> KNIGHTSTEEL_CROSSBOW = ITEMS.register("knightsteel_crossbow",
            () -> new CrossbowItem(new Item.Properties().durability(650)));
    /** The pack's first shield: vanilla blocking, 1.5x durability, repaired with diamonds. */
    public static final RegistryObject<CrownfallShieldItem> KNIGHTSTEEL_SHIELD = ITEMS.register("knightsteel_shield",
            () -> new CrownfallShieldItem(new Item.Properties().durability(500), "knightsteel_shield", () -> Ingredient.of(Items.DIAMOND)));

    // ---- named uniques (named-weapons.md): boss drops, one per player roll ----
    /** The Bandit Lord's Cleaver: 10.5 damage, 0.9 speed (heavy axe). */
    public static final RegistryObject<SwordItem> BANDIT_LORDS_CLEAVER = ITEMS.register("bandit_lords_cleaver",
            () -> new SwordItem(ModMaterials.SQUIRES_STEEL_TIER, 7, -3.1f, new Item.Properties().rarity(Rarity.RARE)));
    /** Oathkeeper, the Fallen Paladin's cleansed longsword: 11 damage, 1.25 speed (claymore). */
    public static final RegistryObject<SwordItem> OATHKEEPER = ITEMS.register("oathkeeper",
            () -> new SwordItem(ModMaterials.KNIGHTSTEEL_TIER, 6, -2.75f, new Item.Properties().rarity(Rarity.EPIC).fireResistant()));

    // ---- T2 trinkets (t2-trinkets.md) ----
    public static final RegistryObject<TrinketItem> KNIGHTS_SIGNET = ITEMS.register("knights_signet", () -> new TrinketItem(
            new Item.Properties(), "item.crownfall.knights_signet.desc",
            new TrinketItem.Bonus(() -> Attributes.ARMOR_TOUGHNESS, 2.0, AttributeModifier.Operation.ADDITION)));
    /** Effect lives in the bosses' parry check (TrinketEffects.VIGIL_RING_PARRY_TICKS). */
    public static final RegistryObject<TrinketItem> VIGIL_RING = ITEMS.register("vigil_ring", () -> new TrinketItem(
            new Item.Properties(), "item.crownfall.vigil_ring.desc"));
    /** Effect lives in TrinketEffects#onShieldBlock. */
    public static final RegistryObject<TrinketItem> SUN_MEDALLION = ITEMS.register("sun_medallion", () -> new TrinketItem(
            new Item.Properties(), "item.crownfall.sun_medallion.desc"));
    /** Effect lives in TrinketEffects#onHurt. */
    public static final RegistryObject<TrinketItem> KNIGHTS_SWORD_BELT = ITEMS.register("knights_sword_belt", () -> new TrinketItem(
            new Item.Properties(), "item.crownfall.knights_sword_belt.desc"));
    public static final RegistryObject<BehaviourTrinketItem> PRAYER_BEADS = ITEMS.register("prayer_beads", () -> new BehaviourTrinketItem(
            new Item.Properties(), "item.crownfall.prayer_beads.desc", TrinketEffects::prayerBeadsTick, TrinketEffects::none));
    public static final RegistryObject<BehaviourTrinketItem> KNIGHTS_PENNON = ITEMS.register("knights_pennon", () -> new BehaviourTrinketItem(
            new Item.Properties(), "item.crownfall.knights_pennon.desc", TrinketEffects::pennonTick, TrinketEffects::pennonUnequip));

    // ---- Wildwood (T3): armor, weapons (damage = 1 + 4 + n), longbow ----
    public static final RegistryObject<ArmorItem> WILDWOOD_HELMET = armor("wildwood_helmet", ModMaterials.WILDWOOD_ARMOR, ArmorItem.Type.HELMET);
    public static final RegistryObject<ArmorItem> WILDWOOD_CHESTPLATE = armor("wildwood_chestplate", ModMaterials.WILDWOOD_ARMOR, ArmorItem.Type.CHESTPLATE);
    public static final RegistryObject<ArmorItem> WILDWOOD_LEGGINGS = armor("wildwood_leggings", ModMaterials.WILDWOOD_ARMOR, ArmorItem.Type.LEGGINGS);
    public static final RegistryObject<ArmorItem> WILDWOOD_BOOTS = armor("wildwood_boots", ModMaterials.WILDWOOD_ARMOR, ArmorItem.Type.BOOTS);
    /** 10 damage, 1.2 speed (claymore). */
    public static final RegistryObject<SwordItem> WILDWOOD_LONGSWORD = sword("wildwood_longsword", ModMaterials.WILDWOOD_TIER, 5, -2.8f);
    /** 8 damage, 1.6 speed (sword). */
    public static final RegistryObject<SwordItem> WILDWOOD_LEAFBLADE = sword("wildwood_leafblade", ModMaterials.WILDWOOD_TIER, 3, -2.4f);
    /** 11 damage, 1.0 speed (axe; strips logs too). */
    public static final RegistryObject<net.minecraft.world.item.AxeItem> WILDWOOD_WAR_AXE = ITEMS.register("wildwood_war_axe",
            () -> new net.minecraft.world.item.AxeItem(ModMaterials.WILDWOOD_TIER, 6, -3.0f, new Item.Properties()));
    /** 10 damage, 1.0 speed (glaive, long reach from Better Combat). */
    public static final RegistryObject<SwordItem> WILDWOOD_GLAIVE = sword("wildwood_glaive", ModMaterials.WILDWOOD_TIER, 5, -3.0f);
    /** 6 damage, 2.2 speed (dagger). */
    public static final RegistryObject<SwordItem> WILDWOOD_FANG = sword("wildwood_fang", ModMaterials.WILDWOOD_TIER, 1, -1.8f);
    /** Slow, strong, fast arrows: full draw in 26 ticks, x1.25 damage, launch speed 3.4. */
    public static final RegistryObject<ShortbowItem> WILDWOOD_LONGBOW = ITEMS.register("wildwood_longbow",
            () -> new ShortbowItem(new Item.Properties().durability(640), 26, 1.25, 3.4f));
    /** Thornmother's Embrace: a scythe of living wood, 12 damage, 0.9 speed. Heals 1 on every hit (TrinketEffects#onEmbraceHit). */
    public static final RegistryObject<SwordItem> THORNMOTHERS_EMBRACE = ITEMS.register("thornmothers_embrace",
            () -> new SwordItem(ModMaterials.WILDWOOD_TIER, 7, -3.1f, new Item.Properties().rarity(Rarity.EPIC)));

    /** T3 gate item: beating the Thornmother. Phase 4 opens T4 on it. */
    /** The Thornmother's Keepsake: the carved wooden bird Elowen gave her. */
    public static final RegistryObject<StoryItem> KEEPSAKE_CARVED_BIRD = ITEMS.register("keepsake_carved_bird",
            () -> new StoryItem(new Item.Properties(), "item.crownfall.keepsake_carved_bird", 4));
    public static final RegistryObject<StoryItem> SHARD_OF_WOOD = ITEMS.register("shard_of_wood",
            () -> new StoryItem(new Item.Properties().stacksTo(1).fireResistant().rarity(Rarity.EPIC), "item.crownfall.shard_of_wood", 0));

    // ---- T3 trinkets (t3-t4-trinkets.md, elven) ----
    /** Effect lives in TrinketEffects#onArrowLoose. */
    public static final RegistryObject<TrinketItem> LEAFSONG_RING = ITEMS.register("leafsong_ring", () -> new TrinketItem(
            new Item.Properties(), "item.crownfall.leafsong_ring.desc"));
    public static final RegistryObject<BehaviourTrinketItem> TWILIGHT_BAND = ITEMS.register("twilight_band", () -> new BehaviourTrinketItem(
            new Item.Properties(), "item.crownfall.twilight_band.desc", TrinketEffects::twilightBandTick, TrinketEffects::twilightBandUnequip,
            new TrinketItem.Bonus(() -> Attributes.ARMOR, 1.0, AttributeModifier.Operation.ADDITION)));
    public static final RegistryObject<BehaviourTrinketItem> STARBLOOM_PENDANT = ITEMS.register("starbloom_pendant", () -> new BehaviourTrinketItem(
            new Item.Properties(), "item.crownfall.starbloom_pendant.desc", TrinketEffects::starbloomTick, TrinketEffects::none));
    /** Effect lives in TrinketEffects#onArrowJoin. */
    public static final RegistryObject<TrinketItem> RANGERS_QUIVER_BELT = ITEMS.register("rangers_quiver_belt", () -> new TrinketItem(
            new Item.Properties(), "item.crownfall.rangers_quiver_belt.desc"));
    public static final RegistryObject<BehaviourTrinketItem> GLOWCAP_LANTERN_CHARM = ITEMS.register("glowcap_lantern_charm", () -> new BehaviourTrinketItem(
            new Item.Properties(), "item.crownfall.glowcap_lantern_charm.desc", TrinketEffects::lanternTick, TrinketEffects::lanternUnequip));
    public static final RegistryObject<BehaviourTrinketItem> HEARTWOOD_SEED = ITEMS.register("heartwood_seed", () -> new BehaviourTrinketItem(
            new Item.Properties(), "item.crownfall.heartwood_seed.desc", TrinketEffects::heartwoodTick, TrinketEffects::none));

    // ---- T4: the Emberforge ----
    /** Placeholder icons until the tier-materials art arrives (KI-M16). */
    public static final RegistryObject<Item> RAW_EMBER_ORE = ITEMS.register("raw_ember_ore", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> EMBERFORGED_INGOT = ITEMS.register("emberforged_ingot", () -> new Item(new Item.Properties().fireResistant()));
    public static final RegistryObject<ArmorItem> EMBERFORGED_HELMET = armor("emberforged_helmet", ModMaterials.EMBERFORGED_ARMOR, ArmorItem.Type.HELMET);
    public static final RegistryObject<ArmorItem> EMBERFORGED_CHESTPLATE = armor("emberforged_chestplate", ModMaterials.EMBERFORGED_ARMOR, ArmorItem.Type.CHESTPLATE);
    public static final RegistryObject<ArmorItem> EMBERFORGED_LEGGINGS = armor("emberforged_leggings", ModMaterials.EMBERFORGED_ARMOR, ArmorItem.Type.LEGGINGS);
    public static final RegistryObject<ArmorItem> EMBERFORGED_BOOTS = armor("emberforged_boots", ModMaterials.EMBERFORGED_ARMOR, ArmorItem.Type.BOOTS);
    /** 10.5 damage, 1.2 speed (claymore). */
    public static final RegistryObject<SwordItem> EMBERFORGED_LONGSWORD = sword("emberforged_longsword", ModMaterials.EMBERFORGED_TIER, 5, -2.8f);
    /** 13.5 damage, 0.7 speed (hammer). */
    public static final RegistryObject<SwordItem> EMBERFORGED_WARHAMMER = sword("emberforged_warhammer", ModMaterials.EMBERFORGED_TIER, 8, -3.3f);
    /** 12.5 damage, 0.8 speed (double axe). */
    public static final RegistryObject<net.minecraft.world.item.AxeItem> EMBERFORGED_GREATAXE = ITEMS.register("emberforged_greataxe",
            () -> new net.minecraft.world.item.AxeItem(ModMaterials.EMBERFORGED_TIER, 7, -3.2f, new Item.Properties()));
    /** 10.5 damage, 1.1 speed (mace). */
    public static final RegistryObject<SwordItem> EMBERFORGED_MACE = sword("emberforged_mace", ModMaterials.EMBERFORGED_TIER, 5, -2.9f);
    public static final RegistryObject<CrossbowItem> EMBERFORGED_CROSSBOW = ITEMS.register("emberforged_crossbow",
            () -> new CrossbowItem(new Item.Properties().durability(800)));
    public static final RegistryObject<CrownfallShieldItem> EMBERFORGED_SHIELD = ITEMS.register("emberforged_shield",
            () -> new CrownfallShieldItem(new Item.Properties().durability(640).fireResistant(), "emberforged_shield",
                    () -> Ingredient.of(EMBERFORGED_INGOT.get())));
    /** Named unique (12 % from the Forgefather): 14.5 damage, 0.7 speed, and it sets what it hits alight. */
    public static final RegistryObject<SwordItem> FORGEFATHERS_HAMMER = ITEMS.register("forgefathers_hammer",
            () -> new SwordItem(ModMaterials.EMBERFORGED_TIER, 9, -3.3f, new Item.Properties().rarity(Rarity.EPIC).fireResistant()));
    /** T4 gate item: beating the Forgefather. Phase 4 opens T5 on it. */
    public static final RegistryObject<StoryItem> SHARD_OF_FIRE = ITEMS.register("shard_of_fire",
            () -> new StoryItem(new Item.Properties().stacksTo(1).fireResistant().rarity(Rarity.EPIC), "item.crownfall.shard_of_fire", 0));
    /** The Forgefather's Keepsake: the ring he never finished for his granddaughter. */
    public static final RegistryObject<StoryItem> KEEPSAKE_UNFINISHED_RING = ITEMS.register("keepsake_unfinished_ring",
            () -> new StoryItem(new Item.Properties(), "item.crownfall.keepsake_unfinished_ring", 4));

    // ---- T4 trinkets (t3-t4-trinkets.md, dwarven) ----
    public static final RegistryObject<TrinketItem> CLAN_RING = ITEMS.register("clan_ring", () -> new TrinketItem(
            new Item.Properties(), "item.crownfall.clan_ring.desc",
            new TrinketItem.Bonus(() -> Attributes.ARMOR_TOUGHNESS, 2.0, AttributeModifier.Operation.ADDITION)));
    /** Effects for these live in TrinketEffects (onHurt, onBreakSpeed, onBlockBreak, onAttack). */
    public static final RegistryObject<TrinketItem> FORGEHEART_SIGNET = ITEMS.register("forgeheart_signet", () -> new TrinketItem(
            new Item.Properties().fireResistant(), "item.crownfall.forgeheart_signet.desc"));
    public static final RegistryObject<TrinketItem> EMBER_AMULET = ITEMS.register("ember_amulet", () -> new TrinketItem(
            new Item.Properties().fireResistant(), "item.crownfall.ember_amulet.desc"));
    public static final RegistryObject<TrinketItem> SMITHS_APRON_BELT = ITEMS.register("smiths_apron_belt", () -> new TrinketItem(
            new Item.Properties(), "item.crownfall.smiths_apron_belt.desc"));
    public static final RegistryObject<TrinketItem> COGWORK_CHARM = ITEMS.register("cogwork_charm", () -> new TrinketItem(
            new Item.Properties(), "item.crownfall.cogwork_charm.desc"));
    public static final RegistryObject<TrinketItem> BEARD_CLASP = ITEMS.register("beard_clasp", () -> new TrinketItem(
            new Item.Properties(), "item.crownfall.beard_clasp.desc",
            new TrinketItem.Bonus(() -> Attributes.LUCK, 1.0, AttributeModifier.Operation.ADDITION)));

    // ---- T5: the Sunforged gold and the Sunken Kingdom ----
    public static final RegistryObject<Item> SUNFORGED_INGOT = ITEMS.register("sunforged_ingot", () -> new Item(new Item.Properties().fireResistant()));
    public static final RegistryObject<Item> SKYGLASS_SHARD = ITEMS.register("skyglass_shard", () -> new Item(new Item.Properties()));
    public static final RegistryObject<ArmorItem> SUNFORGED_HELMET = armor("sunforged_helmet", ModMaterials.SUNFORGED_ARMOR, ArmorItem.Type.HELMET);
    public static final RegistryObject<ArmorItem> SUNFORGED_CHESTPLATE = armor("sunforged_chestplate", ModMaterials.SUNFORGED_ARMOR, ArmorItem.Type.CHESTPLATE);
    public static final RegistryObject<ArmorItem> SUNFORGED_LEGGINGS = armor("sunforged_leggings", ModMaterials.SUNFORGED_ARMOR, ArmorItem.Type.LEGGINGS);
    public static final RegistryObject<ArmorItem> SUNFORGED_BOOTS = armor("sunforged_boots", ModMaterials.SUNFORGED_ARMOR, ArmorItem.Type.BOOTS);
    /** 11.5 damage, 1.2 speed (claymore). */
    public static final RegistryObject<SwordItem> SUNFORGED_LONGSWORD = sword("sunforged_longsword", ModMaterials.SUNFORGED_TIER, 5, -2.8f);
    /** 9.5 damage, 1.4 speed (spear, long reach from Better Combat). */
    public static final RegistryObject<SwordItem> SUNFORGED_SPEAR = sword("sunforged_spear", ModMaterials.SUNFORGED_TIER, 3, -2.6f);
    /** 11.5 damage, 1.1 speed (mace). */
    public static final RegistryObject<SwordItem> SUNFORGED_MACE = sword("sunforged_mace", ModMaterials.SUNFORGED_TIER, 5, -2.9f);
    /** 9.5 damage, 1.8 speed (sword). */
    public static final RegistryObject<SwordItem> SUNFORGED_SABRE = sword("sunforged_sabre", ModMaterials.SUNFORGED_TIER, 3, -2.2f);
    /** A recurve: full draw in 22 ticks, x1.3 damage, launch speed 3.4. */
    public static final RegistryObject<ShortbowItem> SUNFORGED_BOW = ITEMS.register("sunforged_bow",
            () -> new ShortbowItem(new Item.Properties().durability(900), 22, 1.3, 3.4f));
    public static final RegistryObject<CrownfallShieldItem> SUNFORGED_SHIELD = ITEMS.register("sunforged_shield",
            () -> new CrownfallShieldItem(new Item.Properties().durability(720), "sunforged_shield",
                    () -> Ingredient.of(SUNFORGED_INGOT.get())));
    /** Named unique (12 % from the Drowned King): a halberd, 14.5 damage, 0.8 speed. */
    public static final RegistryObject<SwordItem> TIDEBREAKER = ITEMS.register("tidebreaker",
            () -> new SwordItem(ModMaterials.SUNFORGED_TIER, 8, -3.2f, new Item.Properties().rarity(Rarity.EPIC)));
    /** Named unique (the Church of the Sun's relic): a holy mace, 12.5 damage, 1.1 speed; undead take x1.5 and burn (TrinketEffects#onNamedHit). */
    public static final RegistryObject<SwordItem> LIGHTBRINGER = ITEMS.register("lightbringer",
            () -> new SwordItem(ModMaterials.SUNFORGED_TIER, 6, -2.9f, new Item.Properties().rarity(Rarity.EPIC)));
    /** Named unique (the Bandit Captain's stash): a dagger, 8.5 damage, 2.4 speed; x1.5 from behind (TrinketEffects#onNamedHit). */
    public static final RegistryObject<SwordItem> WHISPER = ITEMS.register("whisper",
            () -> new SwordItem(ModMaterials.SUNFORGED_TIER, 2, -1.6f, new Item.Properties().rarity(Rarity.EPIC)));
    /** T5 gate item: beating the Drowned King. Phase 4 opens T6 on it. */
    public static final RegistryObject<StoryItem> SHARD_OF_WATER = ITEMS.register("shard_of_water",
            () -> new StoryItem(new Item.Properties().stacksTo(1).fireResistant().rarity(Rarity.EPIC), "item.crownfall.shard_of_water", 0));
    /** The Drowned King's Keepsake: his daughter's drawing of his ship. */
    public static final RegistryObject<StoryItem> KEEPSAKE_SHIP_DRAWING = ITEMS.register("keepsake_ship_drawing",
            () -> new StoryItem(new Item.Properties(), "item.crownfall.keepsake_ship_drawing", 4));

    // ---- T5 trinkets (t5-trinkets.md: holy and sea) ----
    public static final RegistryObject<TrinketItem> DAWNSTONE_RING = ITEMS.register("dawnstone_ring", () -> new TrinketItem(
            new Item.Properties(), "item.crownfall.dawnstone_ring.desc",
            new TrinketItem.Bonus(() -> Attributes.ARMOR, 2.0, AttributeModifier.Operation.ADDITION),
            new TrinketItem.Bonus(() -> Attributes.ARMOR_TOUGHNESS, 1.0, AttributeModifier.Operation.ADDITION)));
    /** Effects for these live in TrinketEffects (onUndeadKill, censerTick, featherTick, pearlTick, onKnockback). */
    public static final RegistryObject<TrinketItem> PALADINS_VOW = ITEMS.register("paladins_vow", () -> new TrinketItem(
            new Item.Properties(), "item.crownfall.paladins_vow.desc"));
    public static final RegistryObject<BehaviourTrinketItem> SUNLIT_CENSER = ITEMS.register("sunlit_censer", () -> new BehaviourTrinketItem(
            new Item.Properties(), "item.crownfall.sunlit_censer.desc", TrinketEffects::censerTick, TrinketEffects::none));
    public static final RegistryObject<BehaviourTrinketItem> SKYGLASS_FEATHER = ITEMS.register("skyglass_feather", () -> new BehaviourTrinketItem(
            new Item.Properties(), "item.crownfall.skyglass_feather.desc", TrinketEffects::featherTick, TrinketEffects::none));
    public static final RegistryObject<TrinketItem> HALCYON_SIGNET = ITEMS.register("halcyon_signet", () -> new TrinketItem(
            new Item.Properties(), "item.crownfall.halcyon_signet.desc",
            new TrinketItem.Bonus(() -> net.minecraftforge.common.ForgeMod.SWIM_SPEED.get(), 0.2, AttributeModifier.Operation.MULTIPLY_BASE)));
    public static final RegistryObject<com.crownfall.item.AdmiralsCompassItem> ADMIRALS_COMPASS = ITEMS.register("admirals_compass",
            () -> new com.crownfall.item.AdmiralsCompassItem(new Item.Properties(), "item.crownfall.admirals_compass.desc"));
    public static final RegistryObject<BehaviourTrinketItem> PEARL_OF_BREATH = ITEMS.register("pearl_of_breath", () -> new BehaviourTrinketItem(
            new Item.Properties(), "item.crownfall.pearl_of_breath.desc", TrinketEffects::pearlTick, TrinketEffects::none));
    public static final RegistryObject<TrinketItem> ROPE_KNOT_BELT = ITEMS.register("rope_knot_belt", () -> new TrinketItem(
            new Item.Properties(), "item.crownfall.rope_knot_belt.desc"));

    // ---- T6 Abyssal iron (abyssal-armor.md, abyssal-weapons.md) ----
    /** Placeholder icon until the designer's spec-93 icons arrive. */
    public static final RegistryObject<Item> ABYSSAL_INGOT = ITEMS.register("abyssal_ingot", () -> new Item(new Item.Properties().fireResistant()));
    public static final RegistryObject<ArmorItem> ABYSSAL_HELMET = armor("abyssal_helmet", ModMaterials.ABYSSAL_ARMOR, ArmorItem.Type.HELMET);
    public static final RegistryObject<ArmorItem> ABYSSAL_CHESTPLATE = armor("abyssal_chestplate", ModMaterials.ABYSSAL_ARMOR, ArmorItem.Type.CHESTPLATE);
    public static final RegistryObject<ArmorItem> ABYSSAL_LEGGINGS = armor("abyssal_leggings", ModMaterials.ABYSSAL_ARMOR, ArmorItem.Type.LEGGINGS);
    public static final RegistryObject<ArmorItem> ABYSSAL_BOOTS = armor("abyssal_boots", ModMaterials.ABYSSAL_ARMOR, ArmorItem.Type.BOOTS);
    /** 15 damage, 1.0 speed (claymore, two hands). */
    public static final RegistryObject<SwordItem> ABYSSAL_GREATSWORD = sword("abyssal_greatsword", ModMaterials.ABYSSAL_TIER, 8, -3.0f);
    /** 16 damage, 0.8 speed (halberd). */
    public static final RegistryObject<SwordItem> ABYSSAL_POLEAXE = sword("abyssal_poleaxe", ModMaterials.ABYSSAL_TIER, 9, -3.2f);
    /** 13 damage, 1.0 speed (one-handed axe). */
    public static final RegistryObject<net.minecraft.world.item.AxeItem> ABYSSAL_WARAXE = ITEMS.register("abyssal_waraxe",
            () -> new net.minecraft.world.item.AxeItem(ModMaterials.ABYSSAL_TIER, 6, -3.0f, new Item.Properties()));
    /** 9 damage, 2.4 speed (dagger). */
    public static final RegistryObject<SwordItem> ABYSSAL_DAGGER = sword("abyssal_dagger", ModMaterials.ABYSSAL_TIER, 2, -1.6f);
    public static final RegistryObject<CrossbowItem> ABYSSAL_CROSSBOW = ITEMS.register("abyssal_crossbow",
            () -> new CrossbowItem(new Item.Properties().durability(950)));
    public static final RegistryObject<CrownfallShieldItem> ABYSSAL_SHIELD = ITEMS.register("abyssal_shield",
            () -> new CrownfallShieldItem(new Item.Properties().durability(800), "abyssal_shield",
                    () -> Ingredient.of(ABYSSAL_INGOT.get())));

    /** T6 gate item: beating the Hollow King. Phase 4 opens T7 on it. */
    public static final RegistryObject<StoryItem> SHARD_OF_STONE = ITEMS.register("shard_of_stone",
            () -> new StoryItem(new Item.Properties().stacksTo(1).fireResistant().rarity(Rarity.EPIC), "item.crownfall.shard_of_stone", 0));
    /** The Hollow King's Keepsake: Aldric's old spur, kept for twenty years. */
    public static final RegistryObject<StoryItem> KEEPSAKE_OLD_SPUR = ITEMS.register("keepsake_old_spur",
            () -> new StoryItem(new Item.Properties(), "item.crownfall.keepsake_old_spur", 4));

    // ---- T6 trinkets, Necropolis half (t6-trinkets.md); the Shattered Sky four come with that batch ----
    public static final RegistryObject<TrinketItem> ABYSSAL_SIGNET = ITEMS.register("abyssal_signet", () -> new TrinketItem(
            new Item.Properties(), "item.crownfall.abyssal_signet.desc",
            new TrinketItem.Bonus(() -> Attributes.ARMOR, 2.0, AttributeModifier.Operation.ADDITION),
            new TrinketItem.Bonus(() -> Attributes.KNOCKBACK_RESISTANCE, 0.1, AttributeModifier.Operation.ADDITION)));
    /** Effects in TrinketEffects (onUndeadTarget, onAttackUndead, houndTagTick). */
    public static final RegistryObject<TrinketItem> KINGS_GRAVE_COIN = ITEMS.register("kings_grave_coin", () -> new TrinketItem(
            new Item.Properties(), "item.crownfall.kings_grave_coin.desc"));
    public static final RegistryObject<BehaviourTrinketItem> HOUND_TAG = ITEMS.register("hound_tag", () -> new BehaviourTrinketItem(
            new Item.Properties(), "item.crownfall.hound_tag.desc", TrinketEffects::houndTagTick, TrinketEffects::none));
    public static final RegistryObject<BehaviourTrinketItem> CRYPT_LANTERN_CHARM = ITEMS.register("crypt_lantern_charm", () -> new BehaviourTrinketItem(
            new Item.Properties(), "item.crownfall.crypt_lantern_charm.desc", TrinketEffects::lanternTick, TrinketEffects::lanternUnequip));

    // ---- T6 trinkets, Shattered Sky half (t6-trinkets.md); effects in TrinketEffects ----
    public static final RegistryObject<TrinketItem> HARPY_BELL = ITEMS.register("harpy_bell", () -> new TrinketItem(
            new Item.Properties(), "item.crownfall.harpy_bell.desc"));
    public static final RegistryObject<TrinketItem> STORM_GLASS_RING = ITEMS.register("storm_glass_ring", () -> new TrinketItem(
            new Item.Properties(), "item.crownfall.storm_glass_ring.desc"));
    public static final RegistryObject<BehaviourTrinketItem> WHALE_SONG_SHELL = ITEMS.register("whale_song_shell", () -> new BehaviourTrinketItem(
            new Item.Properties(), "item.crownfall.whale_song_shell.desc", TrinketEffects::whaleShellTick, TrinketEffects::none));
    public static final RegistryObject<BehaviourTrinketItem> WINDRUNNER_SASH = ITEMS.register("windrunner_sash", () -> new BehaviourTrinketItem(
            new Item.Properties(), "item.crownfall.windrunner_sash.desc", TrinketEffects::sashTick, TrinketEffects::sashUnequip));

    /** The Storm Paladin's gate item: the fifth shard. Phase 4 maps it to gate_6 like the Shard of Stone. */
    public static final RegistryObject<StoryItem> SHARD_OF_SKY = ITEMS.register("shard_of_sky",
            () -> new StoryItem(new Item.Properties().stacksTo(1).fireResistant().rarity(Rarity.EPIC), "item.crownfall.shard_of_sky", 0));
    /** The Storm Paladin's Keepsake: the faded blue ribbon Aldric tied round her arm. */
    public static final RegistryObject<StoryItem> KEEPSAKE_SQUIRES_RIBBON = ITEMS.register("keepsake_squires_ribbon",
            () -> new StoryItem(new Item.Properties(), "item.crownfall.keepsake_squires_ribbon", 4));

    public static final RegistryObject<net.minecraft.world.item.MobBucketItem> LANTERN_FISH_BUCKET = ITEMS.register("lantern_fish_bucket",
            () -> new net.minecraft.world.item.MobBucketItem(ModEntities.LANTERN_FISH, () -> net.minecraft.world.level.material.Fluids.WATER,
                    () -> net.minecraft.sounds.SoundEvents.BUCKET_EMPTY_FISH, new Item.Properties().stacksTo(1)));

    // ---- spawn eggs ----
    public static final RegistryObject<ForgeSpawnEggItem> BANDIT_SPAWN_EGG = ITEMS.register("bandit_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.BANDIT, 0x7A5232, 0xB02A2A, new Item.Properties()));
    public static final RegistryObject<ForgeSpawnEggItem> BANDIT_LORD_SPAWN_EGG = ITEMS.register("bandit_lord_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.BANDIT_LORD, 0x5B5E63, 0xB02A2A, new Item.Properties()));
    public static final RegistryObject<ForgeSpawnEggItem> GOBLIN_SPAWN_EGG = ITEMS.register("goblin_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.GOBLIN, 0x6B7A2E, 0xC9A43A, new Item.Properties()));
    public static final RegistryObject<ForgeSpawnEggItem> BANDIT_CAPTAIN_SPAWN_EGG = ITEMS.register("bandit_captain_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.BANDIT_CAPTAIN, 0x5A2E1E, 0xD4A93C, new Item.Properties()));
    public static final RegistryObject<ForgeSpawnEggItem> CURSED_TEMPLAR_SPAWN_EGG = ITEMS.register("cursed_templar_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.CURSED_TEMPLAR, 0x8C9BAA, 0x2F4A3A, new Item.Properties()));
    public static final RegistryObject<ForgeSpawnEggItem> FOREST_DEER_SPAWN_EGG = ITEMS.register("forest_deer_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.FOREST_DEER, 0x9A6B3F, 0xE8D8B8, new Item.Properties()));
    public static final RegistryObject<ForgeSpawnEggItem> GLOWMOTH_SPAWN_EGG = ITEMS.register("glowmoth_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.GLOWMOTH, 0x7A6A4A, 0xFFE38A, new Item.Properties()));
    public static final RegistryObject<ForgeSpawnEggItem> FALLEN_PALADIN_SPAWN_EGG = ITEMS.register("fallen_paladin_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.FALLEN_PALADIN, 0xA3AAB5, 0x2F5DA8, new Item.Properties()));

    public static final RegistryObject<ForgeSpawnEggItem> THORNLING_SPAWN_EGG = ITEMS.register("thornling_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.THORNLING, 0x4E6B2A, 0xB0413E, new Item.Properties()));
    public static final RegistryObject<ForgeSpawnEggItem> WILD_ELF_SPAWN_EGG = ITEMS.register("wild_elf_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.WILD_ELF, 0x3F6B4A, 0xD8C27A, new Item.Properties()));
    public static final RegistryObject<ForgeSpawnEggItem> TREANT_SPAWN_EGG = ITEMS.register("treant_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.TREANT, 0x5A4330, 0x5E8C3A, new Item.Properties()));
    public static final RegistryObject<ForgeSpawnEggItem> BOG_TROLL_SPAWN_EGG = ITEMS.register("bog_troll_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.BOG_TROLL, 0x4D5A3A, 0x8A7A5A, new Item.Properties()));
    public static final RegistryObject<ForgeSpawnEggItem> MIRE_HAG_SPAWN_EGG = ITEMS.register("mire_hag_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.MIRE_HAG, 0x3E4A36, 0x8BC34A, new Item.Properties()));
    public static final RegistryObject<ForgeSpawnEggItem> GREY_STAG_SPAWN_EGG = ITEMS.register("grey_stag_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.GREY_STAG, 0xB8C0C4, 0xDAEEF4, new Item.Properties()));
    public static final RegistryObject<ForgeSpawnEggItem> RIVER_OTTER_SPAWN_EGG = ITEMS.register("river_otter_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.RIVER_OTTER, 0x6B4A2E, 0xD9C3A0, new Item.Properties()));

    public static final RegistryObject<ForgeSpawnEggItem> THORNMOTHER_SPAWN_EGG = ITEMS.register("thornmother_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.THORNMOTHER, 0x4A3A28, 0xB0413E, new Item.Properties()));

    public static final RegistryObject<ForgeSpawnEggItem> DEEPFORGE_DWARF_SPAWN_EGG = ITEMS.register("deepforge_dwarf_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.DEEPFORGE_DWARF, 0x4A3326, 0xC98B3A, new Item.Properties()));
    public static final RegistryObject<ForgeSpawnEggItem> DWARVEN_AUTOMATON_SPAWN_EGG = ITEMS.register("dwarven_automaton_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.DWARVEN_AUTOMATON, 0x8C5A2B, 0xFF8A2A, new Item.Properties()));
    public static final RegistryObject<ForgeSpawnEggItem> EMBER_SALAMANDER_SPAWN_EGG = ITEMS.register("ember_salamander_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.EMBER_SALAMANDER, 0x2A1E1A, 0xFF6A1A, new Item.Properties()));

    public static final RegistryObject<ForgeSpawnEggItem> FORGEFATHER_SPAWN_EGG = ITEMS.register("forgefather_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.FORGEFATHER, 0x96642E, 0xFF7A1A, new Item.Properties()));

    public static final RegistryObject<ForgeSpawnEggItem> CORAL_KNIGHT_SPAWN_EGG = ITEMS.register("coral_knight_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.CORAL_KNIGHT, 0x287694, 0xEC8E7C, new Item.Properties()));
    public static final RegistryObject<ForgeSpawnEggItem> TIDE_WRAITH_SPAWN_EGG = ITEMS.register("tide_wraith_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.TIDE_WRAITH, 0xA48C3E, 0x66C8C0, new Item.Properties()));
    public static final RegistryObject<ForgeSpawnEggItem> LANTERN_FISH_SPAWN_EGG = ITEMS.register("lantern_fish_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.LANTERN_FISH, 0x3E98B4, 0xCAF4EE, new Item.Properties()));
    public static final RegistryObject<ForgeSpawnEggItem> DROWNED_KING_SPAWN_EGG = ITEMS.register("drowned_king_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.DROWNED_KING, 0x2C3E68, 0xD06660, new Item.Properties()));

    public static final RegistryObject<ForgeSpawnEggItem> HOLLOW_CULTIST_SPAWN_EGG = ITEMS.register("hollow_cultist_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.HOLLOW_CULTIST, 0x3E2450, 0xC8A04A, new Item.Properties()));
    public static final RegistryObject<ForgeSpawnEggItem> GRAVE_HOUND_SPAWN_EGG = ITEMS.register("grave_hound_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.GRAVE_HOUND, 0x3A3F48, 0x5ED8C8, new Item.Properties()));
    public static final RegistryObject<ForgeSpawnEggItem> CRYPT_LANTERN_SPAWN_EGG = ITEMS.register("crypt_lantern_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.CRYPT_LANTERN, 0x262A30, 0x5ED8C8, new Item.Properties()));
    public static final RegistryObject<ForgeSpawnEggItem> HOLLOW_KING_SPAWN_EGG = ITEMS.register("hollow_king_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.HOLLOW_KING, 0x4E5660, 0x5ED8C8, new Item.Properties()));

    public static final RegistryObject<ForgeSpawnEggItem> SKY_HARPY_SPAWN_EGG = ITEMS.register("sky_harpy_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.SKY_HARPY, 0x3C5684, 0xE0E6EE, new Item.Properties()));
    public static final RegistryObject<ForgeSpawnEggItem> STORM_ELEMENTAL_SPAWN_EGG = ITEMS.register("storm_elemental_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.STORM_ELEMENTAL, 0x444276, 0x9CB4F6, new Item.Properties()));
    public static final RegistryObject<ForgeSpawnEggItem> SKY_WHALE_SPAWN_EGG = ITEMS.register("sky_whale_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.SKY_WHALE, 0x7088A6, 0xF2E6A0, new Item.Properties()));
    public static final RegistryObject<ForgeSpawnEggItem> STORM_PALADIN_SPAWN_EGG = ITEMS.register("storm_paladin_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.STORM_PALADIN, 0x444276, 0x2F5DA8, new Item.Properties()));

    // ---- T7 and T8, the endgame ----
    public static final RegistryObject<ForgeSpawnEggItem> HOLLOW_SOLDIER_SPAWN_EGG = ITEMS.register("hollow_soldier_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.HOLLOW_SOLDIER, 0x24202E, 0x3FE0C5, new Item.Properties()));
    public static final RegistryObject<ForgeSpawnEggItem> VOID_SOVEREIGN_SPAWN_EGG = ITEMS.register("void_sovereign_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.VOID_SOVEREIGN, 0x44285A, 0xE8A028, new Item.Properties()));
    public static final RegistryObject<ForgeSpawnEggItem> HOLLOW_EMPEROR_SPAWN_EGG = ITEMS.register("hollow_emperor_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.HOLLOW_EMPEROR, 0x16141C, 0xFFC848, new Item.Properties()));

    /** The Crown's centre stone (story-items.md): from the dragon egg, or from the Void Sovereign. Phase 4 maps it to gate_7. */
    public static final RegistryObject<StoryItem> HEART_OF_THE_END = ITEMS.register("heart_of_the_end",
            () -> new StoryItem(new Item.Properties().stacksTo(1).fireResistant().rarity(Rarity.EPIC), "item.crownfall.heart_of_the_end", 0));
    /** The whole Crown, restored when the Hollow Emperor falls (hollow-emperor.md §7 death). The last item in the game. */
    public static final RegistryObject<StoryItem> CROWN_OF_DAWN = ITEMS.register("crown_of_dawn",
            () -> new StoryItem(new Item.Properties().stacksTo(1).fireResistant().rarity(Rarity.EPIC), "item.crownfall.crown_of_dawn", 4));

    // ---- the optional bosses ----
    public static final RegistryObject<ForgeSpawnEggItem> WITCH_QUEEN_SPAWN_EGG = ITEMS.register("witch_queen_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.WITCH_QUEEN, 0x5B4A32, 0x7CF05A, new Item.Properties()));
    public static final RegistryObject<ForgeSpawnEggItem> GILDED_COLOSSUS_SPAWN_EGG = ITEMS.register("gilded_colossus_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.GILDED_COLOSSUS, 0xDCE6F0, 0xE8B83A, new Item.Properties()));
    public static final RegistryObject<ForgeSpawnEggItem> SIEGE_WARLORD_SPAWN_EGG = ITEMS.register("siege_warlord_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.SIEGE_WARLORD, 0xA8322A, 0xD9A63A, new Item.Properties()));

    public static final RegistryObject<ForgeSpawnEggItem> GOBLIN_KING_SPAWN_EGG = ITEMS.register("goblin_king_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.GOBLIN_KING, 0x6E8C3A, 0xC8B68A, new Item.Properties()));
    public static final RegistryObject<ForgeSpawnEggItem> BELL_WARDEN_SPAWN_EGG = ITEMS.register("bell_warden_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.BELL_WARDEN, 0x5A4632, 0xD8AE5A, new Item.Properties()));
    public static final RegistryObject<ForgeSpawnEggItem> ASH_APPRENTICE_SPAWN_EGG = ITEMS.register("ash_apprentice_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.ASH_APPRENTICE, 0x3C3A3A, 0xFF7A1A, new Item.Properties()));
    public static final RegistryObject<ForgeSpawnEggItem> GRAVEWARDEN_SPAWN_EGG = ITEMS.register("gravewarden_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.GRAVEWARDEN, 0x4E5660, 0x3FE0C5, new Item.Properties()));

    // ---- the 0.6 lore bosses: the items that call them, and their Keepsakes ----
    public static final RegistryObject<com.crownfall.item.BossCallItem> GOBLIN_WAR_DRUM = ITEMS.register("goblin_war_drum",
            () -> new com.crownfall.item.BossCallItem(new Item.Properties().stacksTo(1).rarity(Rarity.UNCOMMON), ModEntities.GOBLIN_KING,
                    com.crownfall.item.BossCallItem::overworld, "item.crownfall.goblin_war_drum"));
    public static final RegistryObject<com.crownfall.item.BossCallItem> CRACKED_BELL_CLAPPER = ITEMS.register("cracked_bell_clapper",
            () -> new com.crownfall.item.BossCallItem(new Item.Properties().stacksTo(1).rarity(Rarity.UNCOMMON), ModEntities.BELL_WARDEN,
                    com.crownfall.item.BossCallItem::overworldNight, "item.crownfall.cracked_bell_clapper"));
    public static final RegistryObject<com.crownfall.item.BossCallItem> BRANNOCS_TONGS = ITEMS.register("brannocs_tongs",
            () -> new com.crownfall.item.BossCallItem(new Item.Properties().stacksTo(1).rarity(Rarity.RARE).fireResistant(), ModEntities.ASH_APPRENTICE,
                    com.crownfall.item.BossCallItem::hot, "item.crownfall.brannocs_tongs"));
    public static final RegistryObject<com.crownfall.item.BossCallItem> GRAVE_KEY = ITEMS.register("grave_key",
            () -> new com.crownfall.item.BossCallItem(new Item.Properties().stacksTo(1).rarity(Rarity.RARE), ModEntities.GRAVEWARDEN,
                    com.crownfall.item.BossCallItem::necropolis, "item.crownfall.grave_key"));
    public static final RegistryObject<StoryItem> KEEPSAKE_PAPER_CROWN = ITEMS.register("keepsake_paper_crown",
            () -> new StoryItem(new Item.Properties(), "item.crownfall.keepsake_paper_crown", 3));
    public static final RegistryObject<StoryItem> KEEPSAKE_BELL_RIBBON = ITEMS.register("keepsake_bell_ribbon",
            () -> new StoryItem(new Item.Properties(), "item.crownfall.keepsake_bell_ribbon", 3));
    public static final RegistryObject<StoryItem> KEEPSAKE_FIRST_NAIL = ITEMS.register("keepsake_first_nail",
            () -> new StoryItem(new Item.Properties(), "item.crownfall.keepsake_first_nail", 3));
    public static final RegistryObject<StoryItem> KEEPSAKE_GRAVEDIGGERS_LEDGER = ITEMS.register("keepsake_gravediggers_ledger",
            () -> new StoryItem(new Item.Properties(), "item.crownfall.keepsake_gravediggers_ledger", 3));

    public static List<RegistryObject<ForgeSpawnEggItem>> optionalBossSpawnEggs() {
        return List.of(WITCH_QUEEN_SPAWN_EGG, GILDED_COLOSSUS_SPAWN_EGG, SIEGE_WARLORD_SPAWN_EGG,
                GOBLIN_KING_SPAWN_EGG, BELL_WARDEN_SPAWN_EGG, ASH_APPRENTICE_SPAWN_EGG, GRAVEWARDEN_SPAWN_EGG);
    }

    public static List<RegistryObject<ForgeSpawnEggItem>> endgameSpawnEggs() {
        return List.of(HOLLOW_SOLDIER_SPAWN_EGG, VOID_SOVEREIGN_SPAWN_EGG, HOLLOW_EMPEROR_SPAWN_EGG);
    }

    public static List<RegistryObject<ForgeSpawnEggItem>> skySpawnEggs() {
        return List.of(SKY_HARPY_SPAWN_EGG, STORM_ELEMENTAL_SPAWN_EGG, SKY_WHALE_SPAWN_EGG, STORM_PALADIN_SPAWN_EGG);
    }

    public static List<RegistryObject<? extends Item>> skyTrinkets() {
        return List.of(HARPY_BELL, STORM_GLASS_RING, WHALE_SONG_SHELL, WINDRUNNER_SASH);
    }

    public static List<RegistryObject<ForgeSpawnEggItem>> t6SpawnEggs() {
        return List.of(HOLLOW_CULTIST_SPAWN_EGG, GRAVE_HOUND_SPAWN_EGG, CRYPT_LANTERN_SPAWN_EGG, HOLLOW_KING_SPAWN_EGG);
    }

    public static List<RegistryObject<ForgeSpawnEggItem>> t5SpawnEggs() {
        return List.of(CORAL_KNIGHT_SPAWN_EGG, TIDE_WRAITH_SPAWN_EGG, LANTERN_FISH_SPAWN_EGG, DROWNED_KING_SPAWN_EGG);
    }

    public static List<RegistryObject<ForgeSpawnEggItem>> t4SpawnEggs() {
        return List.of(DEEPFORGE_DWARF_SPAWN_EGG, DWARVEN_AUTOMATON_SPAWN_EGG, EMBER_SALAMANDER_SPAWN_EGG, FORGEFATHER_SPAWN_EGG);
    }

    public static List<RegistryObject<ForgeSpawnEggItem>> t3SpawnEggs() {
        return List.of(THORNLING_SPAWN_EGG, WILD_ELF_SPAWN_EGG, TREANT_SPAWN_EGG, BOG_TROLL_SPAWN_EGG, MIRE_HAG_SPAWN_EGG, GREY_STAG_SPAWN_EGG, RIVER_OTTER_SPAWN_EGG, THORNMOTHER_SPAWN_EGG);
    }

    public static List<RegistryObject<? extends Item>> squiresSteelWeapons() {
        return List.of(SQUIRES_STEEL_LONGSWORD, SQUIRES_STEEL_ARMING_SWORD, SQUIRES_STEEL_MACE, SQUIRES_STEEL_SPEAR,
                SQUIRES_STEEL_DAGGER, SQUIRES_STEEL_SHORTBOW);
    }

    public static List<RegistryObject<? extends Item>> squiresSteelArmor() {
        return List.of(SQUIRES_STEEL_HELMET, SQUIRES_STEEL_CHESTPLATE, SQUIRES_STEEL_LEGGINGS, SQUIRES_STEEL_BOOTS);
    }

    public static List<RegistryObject<? extends Item>> t1Trinkets() {
        return List.of(COPPER_BAND, BANDIT_SIGNET, PILGRIMS_PENDANT, SQUIRES_BELT, LUCKY_HORSESHOE, WAYWATCHER_LANTERN);
    }

    public static List<RegistryObject<? extends Item>> knightsteelArmor() {
        return List.of(KNIGHTSTEEL_HELMET, KNIGHTSTEEL_CHESTPLATE, KNIGHTSTEEL_LEGGINGS, KNIGHTSTEEL_BOOTS);
    }

    /** The five melee weapons (the crossbow and shield are listed apart). */
    public static List<RegistryObject<? extends Item>> knightsteelWeapons() {
        return List.of(KNIGHTSTEEL_LONGSWORD, KNIGHTSTEEL_ARMING_SWORD, KNIGHTSTEEL_MACE, KNIGHTSTEEL_SPEAR, KNIGHTSTEEL_RONDEL);
    }

    public static List<RegistryObject<? extends Item>> wildwoodArmor() {
        return List.of(WILDWOOD_HELMET, WILDWOOD_CHESTPLATE, WILDWOOD_LEGGINGS, WILDWOOD_BOOTS);
    }

    public static List<RegistryObject<? extends Item>> wildwoodWeapons() {
        return List.of(WILDWOOD_LONGSWORD, WILDWOOD_LEAFBLADE, WILDWOOD_WAR_AXE, WILDWOOD_GLAIVE, WILDWOOD_FANG);
    }

    public static List<RegistryObject<? extends Item>> emberforgedArmor() {
        return List.of(EMBERFORGED_HELMET, EMBERFORGED_CHESTPLATE, EMBERFORGED_LEGGINGS, EMBERFORGED_BOOTS);
    }

    public static List<RegistryObject<? extends Item>> emberforgedWeapons() {
        return List.of(EMBERFORGED_LONGSWORD, EMBERFORGED_WARHAMMER, EMBERFORGED_GREATAXE, EMBERFORGED_MACE);
    }

    public static List<RegistryObject<? extends Item>> abyssalArmor() {
        return List.of(ABYSSAL_HELMET, ABYSSAL_CHESTPLATE, ABYSSAL_LEGGINGS, ABYSSAL_BOOTS);
    }

    public static List<RegistryObject<? extends Item>> abyssalWeapons() {
        return List.of(ABYSSAL_GREATSWORD, ABYSSAL_POLEAXE, ABYSSAL_WARAXE, ABYSSAL_DAGGER);
    }

    public static List<RegistryObject<? extends Item>> t6Trinkets() {
        return List.of(ABYSSAL_SIGNET, KINGS_GRAVE_COIN, HOUND_TAG, CRYPT_LANTERN_CHARM);
    }

    public static List<RegistryObject<? extends Item>> sunforgedArmor() {
        return List.of(SUNFORGED_HELMET, SUNFORGED_CHESTPLATE, SUNFORGED_LEGGINGS, SUNFORGED_BOOTS);
    }

    public static List<RegistryObject<? extends Item>> sunforgedWeapons() {
        return List.of(SUNFORGED_LONGSWORD, SUNFORGED_SPEAR, SUNFORGED_MACE, SUNFORGED_SABRE);
    }

    public static List<RegistryObject<? extends Item>> t5Trinkets() {
        return List.of(DAWNSTONE_RING, PALADINS_VOW, SUNLIT_CENSER, SKYGLASS_FEATHER, HALCYON_SIGNET, ADMIRALS_COMPASS, PEARL_OF_BREATH, ROPE_KNOT_BELT);
    }

    public static List<RegistryObject<? extends Item>> t4Trinkets() {
        return List.of(CLAN_RING, FORGEHEART_SIGNET, EMBER_AMULET, SMITHS_APRON_BELT, COGWORK_CHARM, BEARD_CLASP);
    }

    public static List<RegistryObject<? extends Item>> t3Trinkets() {
        return List.of(LEAFSONG_RING, TWILIGHT_BAND, STARBLOOM_PENDANT, RANGERS_QUIVER_BELT, GLOWCAP_LANTERN_CHARM, HEARTWOOD_SEED);
    }

    public static List<RegistryObject<? extends Item>> t2Trinkets() {
        return List.of(KNIGHTS_SIGNET, VIGIL_RING, SUN_MEDALLION, KNIGHTS_SWORD_BELT, PRAYER_BEADS, KNIGHTS_PENNON);
    }

    static RegistryObject<ArmorItem> armor(String name, ArmorItem.Type type) {
        return armor(name, ModMaterials.SQUIRES_STEEL_ARMOR, type);
    }

    static RegistryObject<ArmorItem> armor(String name, ArmorMaterial material, ArmorItem.Type type) {
        return ITEMS.register(name, () -> new ArmorItem(material, type, new Item.Properties()));
    }

    static RegistryObject<SwordItem> sword(String name, int damage, float speed) {
        return sword(name, ModMaterials.SQUIRES_STEEL_TIER, damage, speed);
    }

    static RegistryObject<SwordItem> sword(String name, Tier tier, int damage, float speed) {
        return ITEMS.register(name, () -> new SwordItem(tier, damage, speed, new Item.Properties()));
    }

    private ModItems() {}
}

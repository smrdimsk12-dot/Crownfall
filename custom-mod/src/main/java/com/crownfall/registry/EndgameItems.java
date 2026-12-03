package com.crownfall.registry;

import com.crownfall.Crownfall;
import com.crownfall.item.BehaviourTrinketItem;
import com.crownfall.item.CrownfallShieldItem;
import com.crownfall.item.EndgameEffects;
import com.crownfall.item.FlavourItem;
import com.crownfall.item.ShortbowItem;
import com.crownfall.item.StoryItem;
import com.crownfall.item.TabardItem;
import com.crownfall.item.TrinketItem;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.BannerPatternItem;
import net.minecraft.world.item.CrossbowItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.block.entity.BannerPattern;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

import java.util.ArrayList;
import java.util.List;

/**
 * The late game and the loose ends: T7 Crownsteel, T8 Eternium, their trinkets, the Ascension cores and Throne Gate
 * pieces, the rest of the story items, coins and kingdom items, faction banner patterns, the class weapons and
 * the class tabards. Items go into {@link ModItems#ITEMS}; call {@link #init()} before that register joins the bus.
 */
public final class EndgameItems {
    private EndgameItems() {}

    public static void init() {}

    public static final DeferredRegister<BannerPattern> BANNER_PATTERNS = DeferredRegister.create(Registries.BANNER_PATTERN, Crownfall.MOD_ID);

    /** Items whose model is just their flat icon (item/generated). */
    public static final List<RegistryObject<? extends Item>> FLAT = new ArrayList<>();
    /** Flat weapon icons (item/handheld). */
    public static final List<RegistryObject<? extends Item>> HANDHELD = new ArrayList<>();

    private static <T extends Item> RegistryObject<T> flat(String name, java.util.function.Supplier<T> factory) {
        RegistryObject<T> o = ModItems.ITEMS.register(name, factory);
        FLAT.add(o);
        return o;
    }

    private static RegistryObject<SwordItem> handheld(String name, net.minecraft.world.item.Tier tier, int damage, float speed, Rarity rarity) {
        RegistryObject<SwordItem> o = ModItems.ITEMS.register(name, () -> new SwordItem(tier, damage, speed, new Item.Properties().rarity(rarity)));
        HANDHELD.add(o);
        return o;
    }

    // ================================================================ materials
    /** Textures exist (spec 93). Other helpers register the rest of the tier materials; de-duplicate these three if they do too. */
    public static final RegistryObject<Item> CROWNSTEEL_INGOT = flat("crownsteel_ingot", () -> new Item(new Item.Properties().fireResistant()));
    public static final RegistryObject<Item> ETERNIUM_INGOT = flat("eternium_ingot", () -> new Item(new Item.Properties().fireResistant().rarity(Rarity.RARE)));
    public static final RegistryObject<Item> ETERNIUM_DUST = flat("eternium_dust", () -> new Item(new Item.Properties().fireResistant()));

    // ================================================================ T7 Crownsteel
    public static final RegistryObject<ArmorItem> CROWNSTEEL_HELMET = ModItems.armor("crownsteel_helmet", ModMaterials.CROWNSTEEL_ARMOR, ArmorItem.Type.HELMET);
    public static final RegistryObject<ArmorItem> CROWNSTEEL_CHESTPLATE = ModItems.armor("crownsteel_chestplate", ModMaterials.CROWNSTEEL_ARMOR, ArmorItem.Type.CHESTPLATE);
    public static final RegistryObject<ArmorItem> CROWNSTEEL_LEGGINGS = ModItems.armor("crownsteel_leggings", ModMaterials.CROWNSTEEL_ARMOR, ArmorItem.Type.LEGGINGS);
    public static final RegistryObject<ArmorItem> CROWNSTEEL_BOOTS = ModItems.armor("crownsteel_boots", ModMaterials.CROWNSTEEL_ARMOR, ArmorItem.Type.BOOTS);
    /** Weapon damage = 1 + tier bonus 7 + n. 20 damage, 1.2 speed = 24 DPS (T7 budget ~24). Held model. */
    public static final RegistryObject<SwordItem> CROWNSTEEL_LONGSWORD = ModItems.sword("crownsteel_longsword", ModMaterials.CROWNSTEEL_TIER, 12, -2.8f);
    /** 12 damage, 2.0 speed = 24. */
    public static final RegistryObject<SwordItem> CROWNSTEEL_RAPIER = handheld("crownsteel_rapier", ModMaterials.CROWNSTEEL_TIER, 4, -2.0f, Rarity.COMMON);
    /** 22 damage, 1.1 speed = 24.2. */
    public static final RegistryObject<SwordItem> CROWNSTEEL_MACE = handheld("crownsteel_mace", ModMaterials.CROWNSTEEL_TIER, 14, -2.9f, Rarity.COMMON);
    /** 18 damage, 1.3 speed = 23.4, long reach from Better Combat. */
    public static final RegistryObject<SwordItem> CROWNSTEEL_SPEAR = handheld("crownsteel_spear", ModMaterials.CROWNSTEEL_TIER, 10, -2.7f, Rarity.COMMON);
    /** A royal longbow: full draw in 24 ticks, x1.5 damage, launch speed 3.6. */
    public static final RegistryObject<ShortbowItem> CROWNSTEEL_BOW = ModItems.ITEMS.register("crownsteel_bow",
            () -> new ShortbowItem(new Item.Properties().durability(1200), 24, 1.5, 3.6f));
    public static final RegistryObject<CrownfallShieldItem> CROWNSTEEL_SHIELD = ModItems.ITEMS.register("crownsteel_shield",
            () -> new CrownfallShieldItem(new Item.Properties().durability(900).fireResistant(), "crownsteel_shield",
                    () -> Ingredient.of(CROWNSTEEL_INGOT.get())));

    // ================================================================ T8 Eternium
    public static final RegistryObject<ArmorItem> ETERNIUM_HELMET = ModItems.armor("eternium_helmet", ModMaterials.ETERNIUM_ARMOR, ArmorItem.Type.HELMET);
    public static final RegistryObject<ArmorItem> ETERNIUM_CHESTPLATE = ModItems.armor("eternium_chestplate", ModMaterials.ETERNIUM_ARMOR, ArmorItem.Type.CHESTPLATE);
    public static final RegistryObject<ArmorItem> ETERNIUM_LEGGINGS = ModItems.armor("eternium_leggings", ModMaterials.ETERNIUM_ARMOR, ArmorItem.Type.LEGGINGS);
    public static final RegistryObject<ArmorItem> ETERNIUM_BOOTS = ModItems.armor("eternium_boots", ModMaterials.ETERNIUM_ARMOR, ArmorItem.Type.BOOTS);
    /** Damage = 1 + tier bonus 8 + n. 26 damage, 1.0 speed = 26 DPS (T8 budget 26). Held model. */
    public static final RegistryObject<SwordItem> ETERNIUM_GREATSWORD = ModItems.sword("eternium_greatsword", ModMaterials.ETERNIUM_TIER, 17, -3.0f);
    /** 16 damage, 1.6 speed = 25.6. */
    public static final RegistryObject<SwordItem> ETERNIUM_SWORD = handheld("eternium_sword", ModMaterials.ETERNIUM_TIER, 7, -2.4f, Rarity.COMMON);
    /** 24 damage, 1.1 speed = 26.4, long reach. */
    public static final RegistryObject<SwordItem> ETERNIUM_GLAIVE = handheld("eternium_glaive", ModMaterials.ETERNIUM_TIER, 15, -2.9f, Rarity.COMMON);
    /** 32 damage, 0.8 speed = 25.6. */
    public static final RegistryObject<SwordItem> ETERNIUM_HAMMER = handheld("eternium_hammer", ModMaterials.ETERNIUM_TIER, 23, -3.2f, Rarity.COMMON);
    public static final RegistryObject<CrossbowItem> ETERNIUM_CROSSBOW = ModItems.ITEMS.register("eternium_crossbow",
            () -> new CrossbowItem(new Item.Properties().durability(1100).fireResistant()));
    public static final RegistryObject<CrownfallShieldItem> ETERNIUM_SHIELD = ModItems.ITEMS.register("eternium_shield",
            () -> new CrownfallShieldItem(new Item.Properties().durability(1000).fireResistant(), "eternium_shield",
                    () -> Ingredient.of(ETERNIUM_INGOT.get())));

    // ================================================================ T7 and T8 trinkets (t7-t8-trinkets.md)
    /** Draft: "+2 to every stat point" has no stat system yet, so it is armor, toughness and luck. */
    public static final RegistryObject<TrinketItem> CROWNBEARERS_SIGNET = flat("crownbearers_signet", () -> new TrinketItem(
            new Item.Properties().rarity(Rarity.RARE), "item.crownfall.crownbearers_signet.desc",
            new TrinketItem.Bonus(() -> Attributes.ARMOR, 3.0, AttributeModifier.Operation.ADDITION),
            new TrinketItem.Bonus(() -> Attributes.ARMOR_TOUGHNESS, 1.0, AttributeModifier.Operation.ADDITION),
            new TrinketItem.Bonus(() -> Attributes.LUCK, 1.0, AttributeModifier.Operation.ADDITION)));
    public static final RegistryObject<TrinketItem> SHARD_ROSARY = flat("shard_rosary", () -> new TrinketItem(
            new Item.Properties().rarity(Rarity.RARE), "item.crownfall.shard_rosary.desc"));
    public static final RegistryObject<TrinketItem> HERALDS_SEAL = flat("heralds_seal", () -> new TrinketItem(
            new Item.Properties().rarity(Rarity.RARE), "item.crownfall.heralds_seal.desc"));
    public static final RegistryObject<BehaviourTrinketItem> AGNES_THIMBLE = flat("agnes_thimble", () -> new BehaviourTrinketItem(
            new Item.Properties().rarity(Rarity.RARE), "item.crownfall.agnes_thimble.desc", EndgameEffects::thimbleTick, EndgameEffects::none));
    public static final RegistryObject<BehaviourTrinketItem> ETERNIUM_BAND = flat("eternium_band", () -> new BehaviourTrinketItem(
            new Item.Properties().rarity(Rarity.EPIC).fireResistant(), "item.crownfall.eternium_band.desc", EndgameEffects::bandTick, EndgameEffects::bandUnequip,
            new TrinketItem.Bonus(() -> Attributes.ARMOR, 2.0, AttributeModifier.Operation.ADDITION),
            new TrinketItem.Bonus(() -> Attributes.ARMOR_TOUGHNESS, 1.0, AttributeModifier.Operation.ADDITION)));
    public static final RegistryObject<TrinketItem> ECLIPSE_PENDANT = flat("eclipse_pendant", () -> new TrinketItem(
            new Item.Properties().rarity(Rarity.EPIC).fireResistant(), "item.crownfall.eclipse_pendant.desc"));
    public static final RegistryObject<TrinketItem> ELOWENS_RIBBON = flat("elowens_ribbon", () -> new TrinketItem(
            new Item.Properties().rarity(Rarity.EPIC).fireResistant(), "item.crownfall.elowens_ribbon.desc"));
    public static final RegistryObject<TrinketItem> COLOSSUS_HEARTSTONE = flat("colossus_heartstone", () -> new TrinketItem(
            new Item.Properties().rarity(Rarity.EPIC).fireResistant(), "item.crownfall.colossus_heartstone.desc"));

    // ================================================================ endgame icons (endgame-icons.md)
    public static final List<RegistryObject<FlavourItem>> ASCENSION_CORES = new ArrayList<>();
    static {
        for (int i = 1; i <= 5; i++) {
            final int grade = i;
            ASCENSION_CORES.add(flat("ascension_core_" + i, () -> new FlavourItem(
                    new Item.Properties().fireResistant().rarity(grade >= 4 ? Rarity.EPIC : Rarity.RARE), "item.crownfall.ascension_core")));
        }
    }
    public static final RegistryObject<FlavourItem> THRONE_GATE_KEYSTONE = flat("throne_gate_keystone", () -> gatePiece("throne_gate_keystone"));
    public static final RegistryObject<FlavourItem> THRONE_GATE_ARCH = flat("throne_gate_arch", () -> gatePiece("throne_gate_arch"));
    public static final RegistryObject<FlavourItem> THRONE_GATE_SEAL = flat("throne_gate_seal", () -> gatePiece("throne_gate_seal"));
    public static final RegistryObject<FlavourItem> THRONE_GATE_HEART = flat("throne_gate_heart", () -> gatePiece("throne_gate_heart"));

    private static FlavourItem gatePiece(String name) {
        return new FlavourItem(new Item.Properties().stacksTo(1).fireResistant().rarity(Rarity.EPIC), "item.crownfall." + name);
    }

    // ================================================================ story items (story-items.md): the ones still missing
    public static final RegistryObject<StoryItem> HEART_OF_THE_END = flat("heart_of_the_end", () -> new StoryItem(
            new Item.Properties().stacksTo(1).fireResistant().rarity(Rarity.EPIC), "item.crownfall.heart_of_the_end", 0));
    public static final RegistryObject<StoryItem> CROWN_OF_DAWN = flat("crown_of_dawn", () -> new StoryItem(
            new Item.Properties().stacksTo(1).fireResistant().rarity(Rarity.EPIC), "item.crownfall.crown_of_dawn", 0));
    public static final List<String> OATHS = List.of("sun", "tide", "iron", "wild", "ember", "grave");
    public static final List<RegistryObject<StoryItem>> OATH_TOKENS = new ArrayList<>();
    static {
        for (String oath : OATHS) {
            OATH_TOKENS.add(flat("oath_token_" + oath, () -> new StoryItem(new Item.Properties().stacksTo(1).fireResistant(),
                    "item.crownfall.oath_token_" + oath, 0)));
        }
    }
    public static final RegistryObject<StoryItem> CHRONICLE_OF_THE_REALM = flat("chronicle_of_the_realm", () -> new StoryItem(
            new Item.Properties().stacksTo(1).fireResistant().rarity(Rarity.RARE), "item.crownfall.chronicle_of_the_realm", 3));

    // ================================================================ coins and kingdom (coins-and-kingdom.md)
    // Lightman's Currency is in the pack and owns real money: these four are decorative/quest items, never a price.
    public static final RegistryObject<FlavourItem> COPPER_COIN = flat("copper_coin", () -> new FlavourItem(new Item.Properties(), "item.crownfall.copper_coin"));
    public static final RegistryObject<FlavourItem> SILVER_COIN = flat("silver_coin", () -> new FlavourItem(new Item.Properties(), "item.crownfall.silver_coin"));
    public static final RegistryObject<FlavourItem> GOLD_COIN = flat("gold_coin", () -> new FlavourItem(new Item.Properties(), "item.crownfall.gold_coin"));
    public static final RegistryObject<FlavourItem> CROWN_COIN = flat("crown_coin", () -> new FlavourItem(new Item.Properties().rarity(Rarity.UNCOMMON), "item.crownfall.crown_coin"));
    public static final RegistryObject<FlavourItem> COIN_POUCH = flat("coin_pouch", () -> new FlavourItem(new Item.Properties().stacksTo(16), "item.crownfall.coin_pouch"));
    public static final RegistryObject<FlavourItem> REWARD_CRATE_COMMON = flat("reward_crate_common", () -> crate("common", Rarity.COMMON));
    public static final RegistryObject<FlavourItem> REWARD_CRATE_RARE = flat("reward_crate_rare", () -> crate("rare", Rarity.UNCOMMON));
    public static final RegistryObject<FlavourItem> REWARD_CRATE_EPIC = flat("reward_crate_epic", () -> crate("epic", Rarity.RARE));
    public static final RegistryObject<FlavourItem> REWARD_CRATE_LEGENDARY = flat("reward_crate_legendary", () -> crate("legendary", Rarity.EPIC));
    public static final RegistryObject<FlavourItem> SKILL_TOME = flat("skill_tome", () -> new FlavourItem(new Item.Properties().rarity(Rarity.RARE), "item.crownfall.skill_tome"));
    public static final RegistryObject<FlavourItem> RESPEC_SCROLL = flat("respec_scroll", () -> new FlavourItem(new Item.Properties().rarity(Rarity.UNCOMMON), "item.crownfall.respec_scroll"));
    public static final RegistryObject<FlavourItem> RECIPE_SCROLL = flat("recipe_scroll", () -> new FlavourItem(new Item.Properties().rarity(Rarity.UNCOMMON), "item.crownfall.recipe_scroll"));
    public static final RegistryObject<FlavourItem> DUNGEON_ATLAS = flat("dungeon_atlas", () -> new FlavourItem(new Item.Properties().stacksTo(1).rarity(Rarity.UNCOMMON), "item.crownfall.dungeon_atlas"));
    public static final RegistryObject<FlavourItem> BOUNTY_NOTICE = flat("bounty_notice", () -> new FlavourItem(new Item.Properties(), "item.crownfall.bounty_notice"));
    /** The claim banner as an item only for now: the placeable 16x32 block is a later job (needs a custom renderer). */
    public static final RegistryObject<FlavourItem> BANNER_OF_THE_REALM = flat("banner_of_the_realm_item", () -> new FlavourItem(
            new Item.Properties().stacksTo(1).rarity(Rarity.UNCOMMON), "item.crownfall.banner_of_the_realm"));

    private static FlavourItem crate(String grade, Rarity rarity) {
        return new FlavourItem(new Item.Properties().stacksTo(16).rarity(rarity), "item.crownfall.reward_crate");
    }

    public static final RegistryObject<net.minecraft.world.level.block.Block> BOUNTY_BOARD = ModBlocks.block("bounty_board",
            () -> new com.crownfall.block.PropBlock(net.minecraft.world.level.block.state.BlockBehaviour.Properties.of()
                    .mapColor(net.minecraft.world.level.material.MapColor.WOOD).strength(2.0f).sound(net.minecraft.world.level.block.SoundType.WOOD).noOcclusion(),
                    0, 0, 0, 16, 16, 16));

    // ================================================================ faction banner patterns
    public static final List<String> FACTIONS = List.of("crown_loyalist", "sylvan_court", "deepforge_clan", "church_of_the_sun", "free_company", "hollow_host");
    public static final List<RegistryObject<BannerPatternItem>> PATTERN_ITEMS = new ArrayList<>();
    static {
        for (String f : FACTIONS) {
            BANNER_PATTERNS.register(f, () -> new BannerPattern("cf_" + f));
            TagKey<BannerPattern> tag = TagKey.create(Registries.BANNER_PATTERN, ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, "pattern_item/" + f));
            PATTERN_ITEMS.add(ModItems.ITEMS.register(f + "_banner_pattern", () -> new BannerPatternItem(tag, new Item.Properties().stacksTo(1).rarity(Rarity.UNCOMMON))));
        }
    }

    // ================================================================ class weapons (races-and-classes.md §3), Knightsteel-level: the class quest gives them at T2
    public static final RegistryObject<SwordItem> KNIGHTS_OATH_BLADE = handheld("knights_oath_blade", ModMaterials.KNIGHTSTEEL_TIER, 3, -2.4f, Rarity.UNCOMMON);
    public static final RegistryObject<SwordItem> DAWN_MAUL = handheld("dawn_maul", ModMaterials.KNIGHTSTEEL_TIER, 8, -3.1f, Rarity.UNCOMMON);
    public static final RegistryObject<ShortbowItem> WAYFINDER_BOW = ModItems.ITEMS.register("wayfinder_bow",
            () -> new ShortbowItem(new Item.Properties().durability(650).rarity(Rarity.UNCOMMON), 20, 1.1, 3.0f));
    public static final RegistryObject<AxeItem> BLOODLESS_AXE = ModItems.ITEMS.register("bloodless_axe",
            () -> new AxeItem(ModMaterials.KNIGHTSTEEL_TIER, 7, -3.0f, new Item.Properties().rarity(Rarity.UNCOMMON)));
    public static final RegistryObject<SwordItem> QUIET_KNIFE = handheld("quiet_knife", ModMaterials.KNIGHTSTEEL_TIER, 1, -1.8f, Rarity.UNCOMMON);
    public static final RegistryObject<SwordItem> ARCANE_EDGE = handheld("arcane_edge", ModMaterials.KNIGHTSTEEL_TIER, 3, -2.6f, Rarity.UNCOMMON);
    public static final RegistryObject<SwordItem> LANTERN_MACE = handheld("lantern_mace", ModMaterials.KNIGHTSTEEL_TIER, 4, -2.8f, Rarity.UNCOMMON);
    public static final RegistryObject<SwordItem> BULWARK_HAMMER = handheld("bulwark_hammer", ModMaterials.KNIGHTSTEEL_TIER, 8, -3.2f, Rarity.UNCOMMON);
    public static final RegistryObject<SwordItem> PENNANT_LANCE = handheld("pennant_lance", ModMaterials.KNIGHTSTEEL_TIER, 3, -2.6f, Rarity.UNCOMMON);
    public static final RegistryObject<SwordItem> RUNED_SABER = handheld("runed_saber", ModMaterials.KNIGHTSTEEL_TIER, 2, -2.2f, Rarity.UNCOMMON);

    // ================================================================ class tabards (Curios "body" slot)
    public static final List<String> CLASSES = List.of("knight", "paladin", "ranger", "berserker", "rogue", "battlemage", "cleric", "warden", "lancer", "spellblade");
    public static final List<RegistryObject<TabardItem>> TABARDS = new ArrayList<>();
    static {
        for (String c : CLASSES) {
            TABARDS.add(ModItems.ITEMS.register("tabard_" + c, () -> new TabardItem(new Item.Properties().rarity(Rarity.UNCOMMON), c)));
        }
    }

    // ---- lists the datagen uses
    public static List<RegistryObject<ArmorItem>> crownsteelArmor() {
        return List.of(CROWNSTEEL_HELMET, CROWNSTEEL_CHESTPLATE, CROWNSTEEL_LEGGINGS, CROWNSTEEL_BOOTS);
    }

    public static List<RegistryObject<ArmorItem>> eterniumArmor() {
        return List.of(ETERNIUM_HELMET, ETERNIUM_CHESTPLATE, ETERNIUM_LEGGINGS, ETERNIUM_BOOTS);
    }

    public static List<RegistryObject<SwordItem>> crownsteelMelee() {
        return List.of(CROWNSTEEL_LONGSWORD, CROWNSTEEL_RAPIER, CROWNSTEEL_MACE, CROWNSTEEL_SPEAR);
    }

    public static List<RegistryObject<SwordItem>> eterniumMelee() {
        return List.of(ETERNIUM_GREATSWORD, ETERNIUM_SWORD, ETERNIUM_GLAIVE, ETERNIUM_HAMMER);
    }

    public static List<RegistryObject<SwordItem>> classMelee() {
        return List.of(KNIGHTS_OATH_BLADE, DAWN_MAUL, QUIET_KNIFE, ARCANE_EDGE, LANTERN_MACE, BULWARK_HAMMER, PENNANT_LANCE, RUNED_SABER);
    }

    public static List<RegistryObject<? extends Item>> t7Trinkets() {
        return List.of(CROWNBEARERS_SIGNET, SHARD_ROSARY, HERALDS_SEAL, AGNES_THIMBLE);
    }

    public static List<RegistryObject<? extends Item>> t8Trinkets() {
        return List.of(ETERNIUM_BAND, ECLIPSE_PENDANT, ELOWENS_RIBBON, COLOSSUS_HEARTSTONE);
    }
}

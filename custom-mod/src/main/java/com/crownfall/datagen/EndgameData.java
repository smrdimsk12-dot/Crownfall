package com.crownfall.datagen;

import com.crownfall.registry.EndgameItems;
import com.crownfall.registry.ModItems;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.recipes.FinishedRecipe;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.data.recipes.ShapelessRecipeBuilder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import net.minecraftforge.common.data.LanguageProvider;
import net.minecraftforge.registries.RegistryObject;

import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;

/** Datagen for EndgameItems (T7, T8, endgame, story, kingdom, class gear), kept apart from the older providers. */
final class EndgameData {
    private EndgameData() {}

    private static String id(RegistryObject<?> o) {
        return o.getId().getPath();
    }

    // ---------------------------------------------------------------- models
    static void models(ModItemModels m) {
        EndgameItems.crownsteelArmor().forEach(i -> m.basicItem(i.get()));
        EndgameItems.eterniumArmor().forEach(i -> m.basicItem(i.get()));
        EndgameItems.FLAT.forEach(i -> m.basicItem(i.get()));
        EndgameItems.PATTERN_ITEMS.forEach(i -> m.basicItem(i.get()));
        for (var w : EndgameItems.HANDHELD) {
            m.withExistingParent(id(w), m.mcLoc("item/handheld")).texture("layer0", m.modLoc("item/" + id(w)));
        }
        m.heldModel(id(EndgameItems.CROWNSTEEL_LONGSWORD));
        m.heldModel(id(EndgameItems.ETERNIUM_GREATSWORD));
        m.bow(id(EndgameItems.CROWNSTEEL_BOW));
        // The Wayfinder bow has no pulling frames yet: one flat bow icon.
        m.withExistingParent("wayfinder_bow", m.mcLoc("item/bow")).texture("layer0", m.modLoc("item/wayfinder_bow"));
        m.withExistingParent("bloodless_axe", m.mcLoc("item/handheld")).texture("layer0", m.modLoc("item/bloodless_axe"));
        m.crossbow(id(EndgameItems.ETERNIUM_CROSSBOW));
        m.shield(id(EndgameItems.CROWNSTEEL_SHIELD), "block/amethyst_block");
        m.shield(id(EndgameItems.ETERNIUM_SHIELD), "block/quartz_block_side");
        // Tabards have no icon art yet: borrow the leather tunic outline.
        for (var t : EndgameItems.TABARDS) m.withExistingParent(id(t), m.mcLoc("item/generated")).texture("layer0", m.mcLoc("item/leather_chestplate"));
    }

    // ---------------------------------------------------------------- tags
    static void tags(Function<TagKey<Item>, net.minecraft.data.tags.IntrinsicHolderTagsProvider.IntrinsicTagAppender<Item>> tag) {
        TagKey<Item> ring = curios("ring"), neck = curios("necklace"), belt = curios("belt"), charm = curios("charm");
        tag.apply(ring).add(EndgameItems.CROWNBEARERS_SIGNET.get(), EndgameItems.ETERNIUM_BAND.get());
        tag.apply(neck).add(EndgameItems.SHARD_ROSARY.get(), EndgameItems.ECLIPSE_PENDANT.get());
        tag.apply(charm).add(EndgameItems.HERALDS_SEAL.get(), EndgameItems.AGNES_THIMBLE.get(), EndgameItems.ELOWENS_RIBBON.get());
        tag.apply(belt).add(EndgameItems.COLOSSUS_HEARTSTONE.get());
        var body = tag.apply(curios("body"));
        EndgameItems.TABARDS.forEach(t -> body.add(t.get()));
        tag.apply(net.minecraftforge.common.Tags.Items.TOOLS_SHIELDS).add(EndgameItems.CROWNSTEEL_SHIELD.get(), EndgameItems.ETERNIUM_SHIELD.get());
        tag.apply(net.minecraftforge.common.Tags.Items.TOOLS_BOWS).add(EndgameItems.CROWNSTEEL_BOW.get(), EndgameItems.WAYFINDER_BOW.get());
        tag.apply(net.minecraftforge.common.Tags.Items.TOOLS_CROSSBOWS).add(EndgameItems.ETERNIUM_CROSSBOW.get());
        tag.apply(net.minecraft.tags.ItemTags.AXES).add(EndgameItems.BLOODLESS_AXE.get());
        var swords = tag.apply(net.minecraft.tags.ItemTags.SWORDS);
        EndgameItems.crownsteelMelee().forEach(i -> swords.add(i.get()));
        EndgameItems.eterniumMelee().forEach(i -> swords.add(i.get()));
        EndgameItems.classMelee().forEach(i -> swords.add(i.get()));
        tag.apply(net.minecraftforge.common.Tags.Items.INGOTS).add(EndgameItems.CROWNSTEEL_INGOT.get(), EndgameItems.ETERNIUM_INGOT.get());
        var trim = tag.apply(net.minecraft.tags.ItemTags.TRIMMABLE_ARMOR);
        EndgameItems.crownsteelArmor().forEach(i -> trim.add(i.get()));
        EndgameItems.eterniumArmor().forEach(i -> trim.add(i.get()));
    }

    private static TagKey<Item> curios(String slot) {
        return TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("curios", slot));
    }

    // ---------------------------------------------------------------- recipes
    static void recipes(Consumer<FinishedRecipe> out) {
        Item crown = EndgameItems.CROWNSTEEL_INGOT.get();
        Item etern = EndgameItems.ETERNIUM_INGOT.get();
        Item dust = EndgameItems.ETERNIUM_DUST.get();
        // Stand-ins until the End and Throne Realm raw materials exist.
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, crown).requires(ModItems.ABYSSAL_INGOT.get(), 2).requires(Items.GOLD_INGOT)
                .requires(Items.AMETHYST_SHARD).requires(Items.ENDER_PEARL).unlockedBy("has_abyssal_ingot", has(ModItems.ABYSSAL_INGOT.get())).save(out);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, etern).requires(crown).requires(dust, 3)
                .unlockedBy("has_eternium_dust", has(dust)).save(out);

        upgrade(out, EndgameItems.CROWNSTEEL_HELMET.get(), ModItems.ABYSSAL_HELMET.get(), crown, 3);
        upgrade(out, EndgameItems.CROWNSTEEL_CHESTPLATE.get(), ModItems.ABYSSAL_CHESTPLATE.get(), crown, 5);
        upgrade(out, EndgameItems.CROWNSTEEL_LEGGINGS.get(), ModItems.ABYSSAL_LEGGINGS.get(), crown, 4);
        upgrade(out, EndgameItems.CROWNSTEEL_BOOTS.get(), ModItems.ABYSSAL_BOOTS.get(), crown, 2);
        upgrade(out, EndgameItems.CROWNSTEEL_LONGSWORD.get(), ModItems.ABYSSAL_GREATSWORD.get(), crown, 3);
        upgrade(out, EndgameItems.CROWNSTEEL_RAPIER.get(), ModItems.ABYSSAL_DAGGER.get(), crown, 2);
        upgrade(out, EndgameItems.CROWNSTEEL_MACE.get(), ModItems.ABYSSAL_WARAXE.get(), crown, 3);
        upgrade(out, EndgameItems.CROWNSTEEL_SPEAR.get(), ModItems.ABYSSAL_POLEAXE.get(), crown, 3);
        upgrade(out, EndgameItems.CROWNSTEEL_BOW.get(), ModItems.SUNFORGED_BOW.get(), crown, 2);
        upgrade(out, EndgameItems.CROWNSTEEL_SHIELD.get(), ModItems.ABYSSAL_SHIELD.get(), crown, 3);

        upgrade(out, EndgameItems.ETERNIUM_HELMET.get(), EndgameItems.CROWNSTEEL_HELMET.get(), etern, 3);
        upgrade(out, EndgameItems.ETERNIUM_CHESTPLATE.get(), EndgameItems.CROWNSTEEL_CHESTPLATE.get(), etern, 5);
        upgrade(out, EndgameItems.ETERNIUM_LEGGINGS.get(), EndgameItems.CROWNSTEEL_LEGGINGS.get(), etern, 4);
        upgrade(out, EndgameItems.ETERNIUM_BOOTS.get(), EndgameItems.CROWNSTEEL_BOOTS.get(), etern, 2);
        upgrade(out, EndgameItems.ETERNIUM_GREATSWORD.get(), EndgameItems.CROWNSTEEL_LONGSWORD.get(), etern, 3);
        upgrade(out, EndgameItems.ETERNIUM_SWORD.get(), EndgameItems.CROWNSTEEL_RAPIER.get(), etern, 2);
        upgrade(out, EndgameItems.ETERNIUM_GLAIVE.get(), EndgameItems.CROWNSTEEL_SPEAR.get(), etern, 3);
        upgrade(out, EndgameItems.ETERNIUM_HAMMER.get(), EndgameItems.CROWNSTEEL_MACE.get(), etern, 3);
        upgrade(out, EndgameItems.ETERNIUM_CROSSBOW.get(), ModItems.ABYSSAL_CROSSBOW.get(), etern, 2);
        upgrade(out, EndgameItems.ETERNIUM_SHIELD.get(), EndgameItems.CROWNSTEEL_SHIELD.get(), etern, 3);

        // Trinkets: the signet is Crownsteel and the five shards' elements (the shards themselves stay story items, so stand-ins).
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, EndgameItems.CROWNBEARERS_SIGNET.get()).pattern(" A ").pattern("C C").pattern(" C ")
                .define('A', Items.AMETHYST_SHARD).define('C', crown).unlockedBy("has_crownsteel_ingot", has(crown)).save(out);
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, EndgameItems.ETERNIUM_BAND.get()).pattern(" A ").pattern("E E").pattern(" E ")
                .define('A', EndgameItems.ASCENSION_CORES.get(0).get()).define('E', etern).unlockedBy("has_eternium_ingot", has(etern)).save(out);
    }

    private static net.minecraft.advancements.critereon.InventoryChangeTrigger.TriggerInstance has(ItemLike item) {
        return net.minecraft.advancements.critereon.InventoryChangeTrigger.TriggerInstance.hasItems(item);
    }

    private static void upgrade(Consumer<FinishedRecipe> out, ItemLike result, ItemLike from, ItemLike ingot, int n) {
        ShapelessRecipeBuilder b = ShapelessRecipeBuilder.shapeless(RecipeCategory.COMBAT, result).requires(from);
        for (int i = 0; i < n; i++) b.requires(ingot);
        b.unlockedBy("has_" + net.minecraftforge.registries.ForgeRegistries.ITEMS.getKey(ingot.asItem()).getPath(), has(ingot)).save(out);
    }

    // ---------------------------------------------------------------- lang
    static void lang(LanguageProvider l) {
        l.add(EndgameItems.CROWNSTEEL_INGOT.get(), "Crownsteel Ingot");
        l.add(EndgameItems.ETERNIUM_INGOT.get(), "Eternium Ingot");
        l.add(EndgameItems.ETERNIUM_DUST.get(), "Eternium Dust");
        String[] pieces = {"Helm", "Breastplate", "Greaves", "Sabatons"};
        for (int i = 0; i < 4; i++) {
            l.add(EndgameItems.crownsteelArmor().get(i).get(), "Crownsteel " + pieces[i]);
            l.add(EndgameItems.eterniumArmor().get(i).get(), "Eternium " + pieces[i]);
        }
        l.add(EndgameItems.CROWNSTEEL_LONGSWORD.get(), "Crownsteel Longsword");
        l.add(EndgameItems.CROWNSTEEL_RAPIER.get(), "Crownsteel Rapier");
        l.add(EndgameItems.CROWNSTEEL_MACE.get(), "Crownsteel Mace");
        l.add(EndgameItems.CROWNSTEEL_SPEAR.get(), "Crownsteel Spear");
        l.add(EndgameItems.CROWNSTEEL_BOW.get(), "Crownsteel Longbow");
        l.add(EndgameItems.CROWNSTEEL_SHIELD.get(), "Crownbearer's Shield");
        l.add(EndgameItems.ETERNIUM_GREATSWORD.get(), "Eternium Greatsword");
        l.add(EndgameItems.ETERNIUM_SWORD.get(), "Eternium Sword");
        l.add(EndgameItems.ETERNIUM_GLAIVE.get(), "Eternium Glaive");
        l.add(EndgameItems.ETERNIUM_HAMMER.get(), "Eternium Warhammer");
        l.add(EndgameItems.ETERNIUM_CROSSBOW.get(), "Eternium Crossbow");
        l.add(EndgameItems.ETERNIUM_SHIELD.get(), "Legend's Shield");

        trinket(l, EndgameItems.CROWNBEARERS_SIGNET, "Crownbearer's Signet", "Royal purple, five gems in a row. +3 armor, +1 toughness, +1 luck.");
        trinket(l, EndgameItems.SHARD_ROSARY, "Shard Rosary", "Five beads, five elements. +5 % damage for each different element you hit in 10 seconds.");
        trinket(l, EndgameItems.HERALDS_SEAL, "Herald's Seal", "A wax seal pressed with a horn. Ender pearls cost you no damage.");
        trinket(l, EndgameItems.AGNES_THIMBLE, "Agnes' Thimble", "Worn brass on a green thread. Good potions last 25 % longer.");
        trinket(l, EndgameItems.ETERNIUM_BAND, "Eternium Band", "Pale as moonlight. Each grade of Ascension core in your pack adds armor and toughness.");
        trinket(l, EndgameItems.ECLIPSE_PENDANT, "Eclipse Pendant", "The sun, coming back. Darkness and blindness cannot touch you.");
        trinket(l, EndgameItems.ELOWENS_RIBBON, "Elowen's Ribbon", "Knitted white-gold, a little carved bird at the knot. If you fall, you rise again with full health.");
        trinket(l, EndgameItems.COLOSSUS_HEARTSTONE, "Colossus Heartstone", "Heavy gold in a linen sling. Nothing moves you while you stand your ground.");

        for (int i = 0; i < 5; i++) l.add(EndgameItems.ASCENSION_CORES.get(i).get(), "Ascension Core " + roman(i + 1));
        l.add("item.crownfall.ascension_core.desc", "A crystal that grows from a spark to a star. Strengthens Eternium (Ascension).");
        gate(l, EndgameItems.THRONE_GATE_KEYSTONE, "Throne Gate Keystone", "A wedge of throne stone with a five-point crown and an eclipsed crack.");
        gate(l, EndgameItems.THRONE_GATE_ARCH, "Throne Gate Arch", "Sun rays in throne gold along a curved stone.");
        gate(l, EndgameItems.THRONE_GATE_SEAL, "Throne Gate Seal", "An eclipsed sun in stone. It waits to be healed.");
        gate(l, EndgameItems.THRONE_GATE_HEART, "Throne Gate Heart", "A heart of throne gold, the five shards fitted in around it.");

        l.add(EndgameItems.HEART_OF_THE_END.get(), "Heart of the End");
        l.add("item.crownfall.heart_of_the_end.desc", "The Crown's centre stone, from the dragon's egg. The last piece.");
        l.add(EndgameItems.CROWN_OF_DAWN.get(), "Crown of Dawn");
        l.add("item.crownfall.crown_of_dawn.desc", "Whole again: five shards and a heart, reforged.");
        String[] oathNames = {"Sun", "Tide", "Iron", "Wild", "Ember", "Grave"};
        String[] oathDesc = {"Earned at the Sun shrine. A sun disc with eight rays.", "Earned at the Tide shrine. A wave curling over.",
                "Earned at the Iron shrine. A small kite shield.", "Earned at the Wild shrine. A three-leaf sprig.",
                "Earned at the Ember shrine. A flame.", "Earned at the Grave shrine. A crescent over a mound."};
        for (int i = 0; i < 6; i++) {
            l.add(EndgameItems.OATH_TOKENS.get(i).get(), "Oath Token of the " + oathNames[i]);
            l.add("item.crownfall.oath_token_" + EndgameItems.OATHS.get(i) + ".desc", oathDesc[i]);
        }
        l.add(EndgameItems.CHRONICLE_OF_THE_REALM.get(), "Chronicle of the Realm");
        l.add("item.crownfall.chronicle_of_the_realm.desc", "The lore book that fills as you play.");
        l.add("item.crownfall.chronicle_of_the_realm.title", "The Chronicle of the Realm");
        l.add("item.crownfall.chronicle_of_the_realm.memory.1", "A king swore a terrible oath to save his dying daughter, and the Crown took them both.");
        l.add("item.crownfall.chronicle_of_the_realm.memory.2", "It broke into five shards, and five good people became monsters.");
        l.add("item.crownfall.chronicle_of_the_realm.memory.3", "Someone has to carry them home. The pages are still filling.");

        coin(l, EndgameItems.COPPER_COIN, "Copper Coin", "A worn coin stamped with a wheat sheaf. A keepsake of the old kingdom, not money.");
        coin(l, EndgameItems.SILVER_COIN, "Silver Coin", "Stamped with a shield. Decorative: real money is Lightman's Currency.");
        coin(l, EndgameItems.GOLD_COIN, "Gold Coin", "Stamped with a sword. Decorative: real money is Lightman's Currency.");
        coin(l, EndgameItems.CROWN_COIN, "Crown Coin", "A heavy coin with a five-point crown and a purple rim. A quest token.");
        coin(l, EndgameItems.COIN_POUCH, "Coin Pouch", "A leather drawstring pouch with two coins peeking out.");
        l.add(EndgameItems.REWARD_CRATE_COMMON.get(), "Common Reward Crate");
        l.add(EndgameItems.REWARD_CRATE_RARE.get(), "Rare Reward Crate");
        l.add(EndgameItems.REWARD_CRATE_EPIC.get(), "Epic Reward Crate");
        l.add(EndgameItems.REWARD_CRATE_LEGENDARY.get(), "Legendary Reward Crate");
        l.add("item.crownfall.reward_crate.desc", "A quest reward. Opened by the quest book.");
        coin(l, EndgameItems.SKILL_TOME, "Skill Tome", "A thick book with a star on the cover: skill points.");
        coin(l, EndgameItems.RESPEC_SCROLL, "Respec Scroll", "A scroll with a circular arrow. Start your choices again.");
        coin(l, EndgameItems.RECIPE_SCROLL, "Recipe Scroll", "A scroll with a hammer mark and a wax seal.");
        coin(l, EndgameItems.DUNGEON_ATLAS, "Dungeon Atlas", "A folded map with a compass rose and a red X.");
        coin(l, EndgameItems.BOUNTY_NOTICE, "Bounty Notice", "A torn note with a pin. Wanted.");
        coin(l, EndgameItems.BANNER_OF_THE_REALM, "Banner of the Realm", "Raise it to found a kingdom. A faded blue banner with a gold crown.");
        l.add(com.crownfall.registry.EndgameItems.BOUNTY_BOARD.get(), "Bounty Board");

        String[] fn = {"Crown Loyalists", "Sylvan Courts", "Deepforge Clans", "Church of the Sun", "Free Companies", "Hollow Host"};
        for (int i = 0; i < 6; i++) {
            String f = EndgameItems.FACTIONS.get(i);
            l.add(EndgameItems.PATTERN_ITEMS.get(i).get(), "Banner Pattern");
            l.add("item.crownfall." + f + "_banner_pattern.desc", fn[i]);
        }

        l.add(EndgameItems.KNIGHTS_OATH_BLADE.get(), "Knight's Oath Blade");
        l.add(EndgameItems.DAWN_MAUL.get(), "Dawn Maul");
        l.add(EndgameItems.WAYFINDER_BOW.get(), "Wayfinder Bow");
        l.add(EndgameItems.BLOODLESS_AXE.get(), "Bloodless Axe");
        l.add(EndgameItems.QUIET_KNIFE.get(), "Quiet Knife");
        l.add(EndgameItems.ARCANE_EDGE.get(), "Arcane Edge");
        l.add(EndgameItems.LANTERN_MACE.get(), "Lantern Mace");
        l.add(EndgameItems.BULWARK_HAMMER.get(), "Bulwark Hammer");
        l.add(EndgameItems.PENNANT_LANCE.get(), "Pennant Lance");
        l.add(EndgameItems.RUNED_SABER.get(), "Runed Saber");
        for (var t : EndgameItems.TABARDS) {
            String c = id(t).substring("tabard_".length());
            l.add(t.get(), Character.toUpperCase(c.charAt(0)) + c.substring(1) + "'s Tabard");
        }
        l.add("item.crownfall.tabard.desc", "Worn over any armor, so your class shows at every tier.");
    }

    private static void trinket(LanguageProvider l, RegistryObject<? extends Item> o, String name, String desc) {
        l.add(o.get(), name);
        l.add("item.crownfall." + id(o) + ".desc", desc);
    }

    private static void gate(LanguageProvider l, RegistryObject<? extends Item> o, String name, String desc) {
        trinket(l, o, name, desc);
    }

    private static void coin(LanguageProvider l, RegistryObject<? extends Item> o, String name, String desc) {
        String key = id(o).equals("banner_of_the_realm_item") ? "banner_of_the_realm" : id(o);
        l.add(o.get(), name);
        l.add("item.crownfall." + key + ".desc", desc);
    }

    private static String roman(int i) {
        return List.of("I", "II", "III", "IV", "V").get(i - 1);
    }
}

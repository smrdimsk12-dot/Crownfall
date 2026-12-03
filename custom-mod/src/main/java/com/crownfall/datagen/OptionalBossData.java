package com.crownfall.datagen;

import com.crownfall.Crownfall;
import com.crownfall.entity.colossus.GildedColossusEntity;
import com.crownfall.entity.warlord.SiegeWarlordEntity;
import com.crownfall.entity.witchqueen.WitchQueenEntity;
import com.crownfall.registry.EndgameItems;
import com.crownfall.registry.ModEntities;
import com.crownfall.registry.ModItems;
import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.FrameType;
import net.minecraft.advancements.critereon.EntityPredicate;
import net.minecraft.advancements.critereon.KilledTrigger;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.EmptyLootItem;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceCondition;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.common.data.LanguageProvider;

import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.Consumer;

import static com.crownfall.registry.ModSounds.*;

/**
 * Datagen for the optional bosses (the Witch-Queen of the Mire, the Gilded Colossus, the Siege Warlord) and the
 * Kingdom Siege, kept apart from the older providers. Lines from the specs; the others are marked draft in
 * docs/decisions.md.
 */
final class OptionalBossData {
    private OptionalBossData() {}

    // ================================================================ loot (rolled once for every player who fought)

    private static LootPool.Builder one(Item item) {
        return LootPool.lootPool().setRolls(ConstantValue.exactly(1)).add(LootItem.lootTableItem(item));
    }

    private static LootPool.Builder some(Item item, int min, int max) {
        return LootPool.lootPool().setRolls(ConstantValue.exactly(1)).add(LootItem.lootTableItem(item)
                .apply(SetItemCountFunction.setCount(UniformGenerator.between(min, max))));
    }

    private static LootPool.Builder chance(Item item, float chance) {
        return LootPool.lootPool().setRolls(ConstantValue.exactly(1)).add(LootItem.lootTableItem(item)
                .when(LootItemRandomChanceCondition.randomChance(chance)));
    }

    private static LootPool.Builder anyOf(int emptyWeight, int weight, List<? extends net.minecraftforge.registries.RegistryObject<? extends Item>> items) {
        LootPool.Builder pool = LootPool.lootPool().setRolls(ConstantValue.exactly(1)).add(EmptyLootItem.emptyItem().setWeight(emptyWeight));
        items.forEach(i -> pool.add(LootItem.lootTableItem(i.get()).setWeight(weight)));
        return pool;
    }

    static void loot(BiConsumer<ResourceLocation, LootTable.Builder> out) {
        // The Witch-Queen: Agnes' thimble (left in her lair, t7-t8-trinkets.md) for everyone, the T3/T4 trinkets,
        // Wildwood gear and swamp valuables.
        LootPool.Builder wildwood = LootPool.lootPool().setRolls(ConstantValue.exactly(1)).add(EmptyLootItem.emptyItem().setWeight(60));
        ModItems.wildwoodWeapons().forEach(w -> wildwood.add(LootItem.lootTableItem(w.get()).setWeight(5)));
        ModItems.wildwoodArmor().forEach(a -> wildwood.add(LootItem.lootTableItem(a.get()).setWeight(3)));
        out.accept(WitchQueenEntity.PERSONAL_LOOT, LootTable.lootTable()
                .withPool(one(EndgameItems.AGNES_THIMBLE.get()))
                .withPool(anyOf(55, 6, concat(ModItems.t3Trinkets(), ModItems.t4Trinkets())))
                .withPool(wildwood)
                .withPool(some(Items.DIAMOND, 2, 4))
                .withPool(some(Items.EMERALD, 8, 14))
                .withPool(some(Items.EXPERIENCE_BOTTLE, 3, 6))
                .withPool(some(Items.GLOWSTONE_DUST, 4, 8))
                .withPool(some(Items.LILY_PAD, 1, 3)));

        // The Gilded Colossus: the Heartstone for everyone, the T5 trinkets, Sunforged gear, skyglass and gold.
        LootPool.Builder sunforged = LootPool.lootPool().setRolls(ConstantValue.exactly(1)).add(EmptyLootItem.emptyItem().setWeight(60));
        ModItems.sunforgedWeapons().forEach(w -> sunforged.add(LootItem.lootTableItem(w.get()).setWeight(5)));
        ModItems.sunforgedArmor().forEach(a -> sunforged.add(LootItem.lootTableItem(a.get()).setWeight(3)));
        out.accept(GildedColossusEntity.PERSONAL_LOOT, LootTable.lootTable()
                .withPool(one(EndgameItems.COLOSSUS_HEARTSTONE.get()))
                .withPool(anyOf(55, 6, ModItems.t5Trinkets()))
                .withPool(sunforged)
                .withPool(some(ModItems.SKYGLASS_SHARD.get(), 4, 8))
                .withPool(some(ModItems.SUNFORGED_INGOT.get(), 2, 4))
                .withPool(some(Items.GOLD_INGOT, 8, 16))
                .withPool(some(Items.DIAMOND, 3, 5))
                .withPool(some(Items.EMERALD, 10, 16)));

        // The Siege Warlord, Free Company (tiers 1-5): the war chest. Rolled twice from tier 3.
        LootPool.Builder squire = LootPool.lootPool().setRolls(ConstantValue.exactly(1)).add(EmptyLootItem.emptyItem().setWeight(75));
        ModItems.squiresSteelWeapons().forEach(w -> squire.add(LootItem.lootTableItem(w.get()).setWeight(5)));
        out.accept(SiegeWarlordEntity.PERSONAL_LOOT, LootTable.lootTable()
                .withPool(one(EndgameItems.REWARD_CRATE_COMMON.get()))
                .withPool(chance(EndgameItems.REWARD_CRATE_RARE.get(), 0.35f))
                .withPool(some(EndgameItems.GOLD_COIN.get(), 2, 6))
                .withPool(chance(EndgameItems.COIN_POUCH.get(), 0.4f))
                .withPool(some(Items.EMERALD, 4, 10))
                .withPool(some(Items.IRON_INGOT, 4, 8))
                .withPool(squire));
        // Hollow-bought (tiers 6-8): the Shard Rosary (t7-t8-trinkets.md: Siege Warlord loot) and the Emperor's pay.
        out.accept(SiegeWarlordEntity.HOLLOW_LOOT, LootTable.lootTable()
                .withPool(chance(EndgameItems.SHARD_ROSARY.get(), 0.5f))
                .withPool(one(EndgameItems.REWARD_CRATE_EPIC.get()))
                .withPool(some(EndgameItems.CROWN_COIN.get(), 1, 2))
                .withPool(some(Items.DIAMOND, 4, 8))
                .withPool(some(Items.EMERALD, 16, 24))
                .withPool(chance(Items.NETHERITE_SCRAP, 0.25f)));
    }

    @SafeVarargs
    private static List<net.minecraftforge.registries.RegistryObject<? extends Item>> concat(List<net.minecraftforge.registries.RegistryObject<? extends Item>>... lists) {
        List<net.minecraftforge.registries.RegistryObject<? extends Item>> out = new java.util.ArrayList<>();
        for (var l : lists) out.addAll(l);
        return out;
    }

    // ================================================================ advancements

    static void advancements(Advancement root, Consumer<Advancement> saver, ExistingFileHelper files) {
        boss(root, saver, files, "witch_queen", EndgameItems.AGNES_THIMBLE.get(), ModEntities.WITCH_QUEEN.get());
        boss(root, saver, files, "gilded_colossus", EndgameItems.COLOSSUS_HEARTSTONE.get(), ModEntities.GILDED_COLOSSUS.get());
        boss(root, saver, files, "siege_warlord", EndgameItems.BANNER_OF_THE_REALM.get(), ModEntities.SIEGE_WARLORD.get());
    }

    private static void boss(Advancement root, Consumer<Advancement> saver, ExistingFileHelper files, String id, Item icon,
                             net.minecraft.world.entity.EntityType<?> type) {
        Advancement.Builder.advancement().parent(root)
                .display(icon, Component.translatable("advancements.crownfall." + id + ".title"),
                        Component.translatable("advancements.crownfall." + id + ".description"), null, FrameType.CHALLENGE, true, true, false)
                .addCriterion("killed_" + id, KilledTrigger.TriggerInstance.playerKilledEntity(EntityPredicate.Builder.entity().of(type)))
                .save(saver, ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, id), files);
    }

    // ================================================================ sounds (borrowed vanilla sounds)

    static void sounds(ModSounds s) {
        s.borrow(WITCH_QUEEN_HUM, "entity.allay.ambient_without_item");
        s.borrow(WITCH_QUEEN_BUBBLE, "block.bubble_column.upwards_ambient");
        s.borrow(WITCH_QUEEN_CAST, "entity.witch.throw");
        s.borrow(WITCH_QUEEN_SHATTER, "entity.splash_potion.break");
        s.borrow(WITCH_QUEEN_SQUELCH, "block.mud.break");
        s.borrow(WITCH_QUEEN_SIGH, "entity.witch.hurt");
        s.borrow(WITCH_QUEEN_LAST_WORDS, "block.amethyst_block.chime");
        s.borrow(GILDED_COLOSSUS_STEP, "entity.iron_golem.step");
        s.borrow(GILDED_COLOSSUS_GRIND, "block.grindstone.use");
        s.borrow(GILDED_COLOSSUS_SLAM, "block.anvil.land");
        s.borrow(GILDED_COLOSSUS_CRACK, "block.glass.break");
        s.borrow(GILDED_COLOSSUS_HUM, "block.beacon.ambient");
        s.borrow(SIEGE_WARLORD_HORN, "event.raid.horn");
        s.borrow(SIEGE_WARLORD_SWING, "entity.player.attack.sweep");
        s.borrow(SIEGE_WARLORD_CRASH, "entity.zombie.break_wooden_door");
        s.borrow(SIEGE_WARLORD_LAUGH, "entity.vindicator.celebrate");
        s.borrow(SIEGE_WARLORD_ORDER, "entity.pillager.celebrate");
    }

    // ================================================================ lang

    static void lang(LanguageProvider l) {
        l.add(ModItems.WITCH_QUEEN_SPAWN_EGG.get(), "Witch-Queen Spawn Egg");
        l.add(ModEntities.WITCH_QUEEN.get(), "The Witch-Queen of the Mire");
        l.add("boss.crownfall.witch_queen.subtitle", "Mother Agnes Fenwick, Healer of the Marsh");
        l.add("boss.crownfall.witch_queen.hint", "Her hexes stack. Wash them off in the clean springs.");
        l.add("boss.crownfall.witch_queen.hexed", "Hexed %s/%s: wash it off in a clean spring");
        l.add("boss.crownfall.witch_queen.claimed", "The bog claims you!");
        l.add("boss.crownfall.witch_queen.bog_wakes", "\"Hush now. The bog will hold you, like it holds me.\"");
        l.add("boss.crownfall.witch_queen.last_words", "\"I only wanted them to stop coughing.\"");
        l.add("advancements.crownfall.witch_queen.title", "Hush Now");
        l.add("advancements.crownfall.witch_queen.description", "Let the Witch-Queen of the Mire rest, and keep her thimble");

        l.add(ModItems.GILDED_COLOSSUS_SPAWN_EGG.get(), "Gilded Colossus Spawn Egg");
        l.add(ModEntities.GILDED_COLOSSUS.get(), "The Gilded Colossus");
        l.add("boss.crownfall.gilded_colossus.subtitle", "Guardian of a City That Is Gone");
        l.add("boss.crownfall.gilded_colossus.hint", "Marble and gold shrug off your blows. Strike the glowing skyglass.");
        l.add("boss.crownfall.gilded_colossus.cracked", "A skyglass weak point cracks!");
        l.add("boss.crownfall.gilded_colossus.heart", "It tears off its own chest plate. The heart is bare.");
        l.add("boss.crownfall.gilded_colossus.last_words", "The statue kneels and holds out its open hand, as it was carved to: welcome, traveller.");
        l.add("advancements.crownfall.gilded_colossus.title", "Let Them Pass");
        l.add("advancements.crownfall.gilded_colossus.description", "Crack the Gilded Colossus's heart in the Shattered Sky");

        l.add(ModItems.SIEGE_WARLORD_SPAWN_EGG.get(), "Siege Warlord Spawn Egg");
        l.add(ModEntities.SIEGE_WARLORD.get(), "The Siege Warlord");
        l.add("boss.crownfall.siege_warlord.subtitle", "Captain Varrick Stone-Gate");
        l.add("boss.crownfall.siege_warlord.hint", "Beat his waves first: while his troops stand, he barely feels your blows.");
        l.add("boss.crownfall.siege_warlord.horn", "\"Companies! Forward!\"");
        l.add("boss.crownfall.siege_warlord.measure", "\"Hm. Let's see where you cut corners.\"");
        l.add("boss.crownfall.siege_warlord.steps_up", "\"Fine. I'll knock it down myself.\"");
        l.add("boss.crownfall.siege_warlord.shielded", "His troops cover him: beat the waves first");
        l.add("boss.crownfall.siege_warlord.last_words", "\"Good wall. Who taught you to build like that?\"");
        l.add("advancements.crownfall.siege_warlord.title", "Good Wall");
        l.add("advancements.crownfall.siege_warlord.description", "Break a Kingdom Siege by defeating the Siege Warlord");

        l.add("siege.crownfall.title", "Siege!");
        l.add("siege.crownfall.subtitle", "The Free Companies march on your walls");
        l.add("siege.crownfall.subtitle.hollow", "Hollow-bought companies march on your walls");
        l.add("siege.crownfall.wave", "Wave %s of %s");
        l.add("siege.crownfall.warlord_comes", "The Warlord comes to break your walls himself");
        l.add("siege.crownfall.won", "The Siege Is Broken");
        l.add("siege.crownfall.won.subtitle", "Your walls held");
        l.add("siege.crownfall.withdraw", "The Free Companies withdraw. They will be back.");
        l.add("siege.crownfall.bar.gathering", "Siege: the raiders gather");
        l.add("siege.crownfall.bar.wave", "Siege: wave %s of %s");
        l.add("siege.crownfall.bar.warlord", "Siege: the Warlord");

        for (String[] s : new String[][]{
                {"witch_queen.hum", "An old lullaby, hummed"}, {"witch_queen.bubble", "The bog bubbles"},
                {"witch_queen.cast", "Hex bottle thrown"}, {"witch_queen.shatter", "Hex bottle shatters"},
                {"witch_queen.squelch", "Mud squelches"}, {"witch_queen.sigh", "The Witch-Queen sighs"},
                {"witch_queen.last_words", "The Witch-Queen lets go"},
                {"gilded_colossus.step", "Stone grinds underfoot"}, {"gilded_colossus.grind", "Plinth grinds"},
                {"gilded_colossus.slam", "Colossus slams"}, {"gilded_colossus.crack", "Skyglass cracks"},
                {"gilded_colossus.hum", "Skyglass heart hums"},
                {"siege_warlord.horn", "War horn blows"}, {"siege_warlord.swing", "Siege hammer swings"},
                {"siege_warlord.crash", "Wall crashes"}, {"siege_warlord.laugh", "Warlord laughs"},
                {"siege_warlord.order", "Warlord shouts an order"}}) {
            l.add("subtitles.crownfall.entity." + s[0], s[1]);
        }
    }
}

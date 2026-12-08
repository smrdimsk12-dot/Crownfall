package com.crownfall.registry;

import com.crownfall.Crownfall;
import com.crownfall.entity.bandit.BanditEntity;
import com.crownfall.entity.lord.BanditLordEntity;
import com.crownfall.entity.paladin.FallenPaladinEntity;
import com.crownfall.entity.captain.BanditCaptainEntity;
import com.crownfall.entity.deer.ForestDeerEntity;
import com.crownfall.entity.glowmoth.GlowmothEntity;
import com.crownfall.entity.goblin.GoblinEntity;
import com.crownfall.entity.goblin.SlingStone;
import com.crownfall.entity.templar.CursedTemplarEntity;
import com.crownfall.entity.elf.WildElfEntity;
import com.crownfall.entity.hag.MireHagEntity;
import com.crownfall.entity.otter.RiverOtterEntity;
import com.crownfall.entity.stag.GreyStagEntity;
import com.crownfall.entity.thornling.ThornlingEntity;
import com.crownfall.entity.treant.TreantEntity;
import com.crownfall.entity.troll.BogTrollEntity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITIES = DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, Crownfall.MOD_ID);

    /** One entity type, four variants (raider, archer, rogue, brute). The brute's bigger box comes from getDimensions. */
    public static final RegistryObject<EntityType<BanditEntity>> BANDIT = ENTITIES.register("bandit",
            () -> EntityType.Builder.of(BanditEntity::new, MobCategory.MONSTER)
                    .sized(0.6f, 1.95f).clientTrackingRange(10).build("crownfall:bandit"));

    /** 1.5x a player: 1.2 x 2.9 blocks (bandit-lord.md §1). */
    public static final RegistryObject<EntityType<BanditLordEntity>> BANDIT_LORD = ENTITIES.register("bandit_lord",
            () -> EntityType.Builder.of(BanditLordEntity::new, MobCategory.MONSTER)
                    .sized(1.2f, 2.9f).fireImmune().clientTrackingRange(10).build("crownfall:bandit_lord"));

    /** 1.4x a player: 1.0 x 2.6 blocks (fallen-paladin.md §1). */
    public static final RegistryObject<EntityType<FallenPaladinEntity>> FALLEN_PALADIN = ENTITIES.register("fallen_paladin",
            () -> EntityType.Builder.of(FallenPaladinEntity::new, MobCategory.MONSTER)
                    .sized(1.0f, 2.6f).fireImmune().clientTrackingRange(10).build("crownfall:fallen_paladin"));

    /** Three variants (cutter, slinger, drummer), 0.6 x 1.2 blocks (goblin.md). */
    public static final RegistryObject<EntityType<GoblinEntity>> GOBLIN = ENTITIES.register("goblin",
            () -> EntityType.Builder.of(GoblinEntity::new, MobCategory.MONSTER)
                    .sized(0.6f, 1.2f).clientTrackingRange(8).build("crownfall:goblin"));

    public static final RegistryObject<EntityType<SlingStone>> SLING_STONE = ENTITIES.register("sling_stone",
            () -> EntityType.Builder.<SlingStone>of(SlingStone::new, MobCategory.MISC)
                    .sized(0.25f, 0.25f).clientTrackingRange(4).updateInterval(10).build("crownfall:sling_stone"));

    public static final RegistryObject<EntityType<BanditCaptainEntity>> BANDIT_CAPTAIN = ENTITIES.register("bandit_captain",
            () -> EntityType.Builder.of(BanditCaptainEntity::new, MobCategory.MONSTER)
                    .sized(0.6f, 1.95f).clientTrackingRange(10).build("crownfall:bandit_captain"));

    public static final RegistryObject<EntityType<CursedTemplarEntity>> CURSED_TEMPLAR = ENTITIES.register("cursed_templar",
            () -> EntityType.Builder.of(CursedTemplarEntity::new, MobCategory.MONSTER)
                    .sized(0.6f, 1.95f).clientTrackingRange(10).build("crownfall:cursed_templar"));

    public static final RegistryObject<EntityType<ForestDeerEntity>> FOREST_DEER = ENTITIES.register("forest_deer",
            () -> EntityType.Builder.of(ForestDeerEntity::new, MobCategory.CREATURE)
                    .sized(0.9f, 1.6f).clientTrackingRange(10).build("crownfall:forest_deer"));

    public static final RegistryObject<EntityType<GlowmothEntity>> GLOWMOTH = ENTITIES.register("glowmoth",
            () -> EntityType.Builder.of(GlowmothEntity::new, MobCategory.AMBIENT)
                    .sized(0.3f, 0.3f).clientTrackingRange(6).build("crownfall:glowmoth"));

    // ---------------------------------------------------------------- batch 2 (T3: Verdant Reach)

    public static final RegistryObject<EntityType<ThornlingEntity>> THORNLING = mob("thornling", ThornlingEntity::new, MobCategory.MONSTER, 0.6f, 0.9f);
    public static final RegistryObject<EntityType<WildElfEntity>> WILD_ELF = mob("wild_elf", WildElfEntity::new, MobCategory.MONSTER, 0.6f, 2.05f);
    public static final RegistryObject<EntityType<TreantEntity>> TREANT = mob("treant", TreantEntity::new, MobCategory.MONSTER, 1.6f, 3.4f);
    public static final RegistryObject<EntityType<BogTrollEntity>> BOG_TROLL = mob("bog_troll", BogTrollEntity::new, MobCategory.MONSTER, 1.4f, 2.6f);
    public static final RegistryObject<EntityType<MireHagEntity>> MIRE_HAG = mob("mire_hag", MireHagEntity::new, MobCategory.MONSTER, 0.6f, 1.9f);
    /** Neutral but a real fight: CREATURE so it spawns by day, like the deer it looks like. */
    public static final RegistryObject<EntityType<GreyStagEntity>> GREY_STAG = mob("grey_stag", GreyStagEntity::new, MobCategory.CREATURE, 1.6f, 2.9f);
    public static final RegistryObject<EntityType<RiverOtterEntity>> RIVER_OTTER = mob("river_otter", RiverOtterEntity::new, MobCategory.CREATURE, 0.6f, 0.4f);

    /** T3 story boss: 2.0 x 4.2 blocks (thornmother.md §1). */
    public static final RegistryObject<EntityType<com.crownfall.entity.thornmother.ThornmotherEntity>> THORNMOTHER = ENTITIES.register("thornmother",
            () -> EntityType.Builder.of(com.crownfall.entity.thornmother.ThornmotherEntity::new, MobCategory.MONSTER)
                    .sized(2.0f, 4.2f).clientTrackingRange(12).build("crownfall:thornmother"));

    // ---------------------------------------------------------------- batch 3 (T4: the Emberforge)

    /** Peaceful smiths and traders: MISC so they never count against the creature cap. */
    public static final RegistryObject<EntityType<com.crownfall.entity.dwarf.DeepforgeDwarfEntity>> DEEPFORGE_DWARF = mob("deepforge_dwarf",
            com.crownfall.entity.dwarf.DeepforgeDwarfEntity::new, MobCategory.MISC, 0.7f, 1.5f);
    public static final RegistryObject<EntityType<com.crownfall.entity.automaton.DwarvenAutomatonEntity>> DWARVEN_AUTOMATON = mob("dwarven_automaton",
            com.crownfall.entity.automaton.DwarvenAutomatonEntity::new, MobCategory.MONSTER, 1.0f, 1.6f);
    public static final RegistryObject<EntityType<com.crownfall.entity.salamander.EmberSalamanderEntity>> EMBER_SALAMANDER = ENTITIES.register("ember_salamander",
            () -> EntityType.Builder.of(com.crownfall.entity.salamander.EmberSalamanderEntity::new, MobCategory.MONSTER)
                    .sized(1.2f, 0.8f).fireImmune().clientTrackingRange(10).build("crownfall:ember_salamander"));

    /** T4 story boss: 3.0 x 4.8 blocks (forgefather.md §1). */
    public static final RegistryObject<EntityType<com.crownfall.entity.forgefather.ForgefatherEntity>> FORGEFATHER = ENTITIES.register("forgefather",
            () -> EntityType.Builder.of(com.crownfall.entity.forgefather.ForgefatherEntity::new, MobCategory.MONSTER)
                    .sized(3.0f, 4.8f).fireImmune().clientTrackingRange(12).build("crownfall:forgefather"));

    // ---------------------------------------------------------------- batch 4 (T5: the Sunken Kingdom)

    public static final RegistryObject<EntityType<com.crownfall.entity.coralknight.CoralKnightEntity>> CORAL_KNIGHT = mob("coral_knight",
            com.crownfall.entity.coralknight.CoralKnightEntity::new, MobCategory.MONSTER, 0.7f, 2.0f);
    public static final RegistryObject<EntityType<com.crownfall.entity.wraith.TideWraithEntity>> TIDE_WRAITH = mob("tide_wraith",
            com.crownfall.entity.wraith.TideWraithEntity::new, MobCategory.MONSTER, 0.8f, 1.9f);
    public static final RegistryObject<EntityType<com.crownfall.entity.lanternfish.LanternFishEntity>> LANTERN_FISH = mob("lantern_fish",
            com.crownfall.entity.lanternfish.LanternFishEntity::new, MobCategory.WATER_AMBIENT, 0.4f, 0.35f);
    /** T5 story boss: 2.2 x 4.4 blocks (drowned-king.md §1). */
    public static final RegistryObject<EntityType<com.crownfall.entity.drownedking.DrownedKingEntity>> DROWNED_KING = ENTITIES.register("drowned_king",
            () -> EntityType.Builder.of(com.crownfall.entity.drownedking.DrownedKingEntity::new, MobCategory.MONSTER)
                    .sized(2.2f, 4.4f).clientTrackingRange(12).build("crownfall:drowned_king"));

    // ---- T6, the Hollow Necropolis ----
    public static final RegistryObject<EntityType<com.crownfall.entity.cultist.HollowCultistEntity>> HOLLOW_CULTIST = mob("hollow_cultist",
            com.crownfall.entity.cultist.HollowCultistEntity::new, MobCategory.MONSTER, 0.6f, 1.95f);
    public static final RegistryObject<EntityType<com.crownfall.entity.hound.GraveHoundEntity>> GRAVE_HOUND = mob("grave_hound",
            com.crownfall.entity.hound.GraveHoundEntity::new, MobCategory.MONSTER, 1.0f, 1.3f);
    public static final RegistryObject<EntityType<com.crownfall.entity.cryptlantern.CryptLanternEntity>> CRYPT_LANTERN = mob("crypt_lantern",
            com.crownfall.entity.cryptlantern.CryptLanternEntity::new, MobCategory.MONSTER, 0.6f, 0.8f);
    /** T6 story boss: 2.4 x 4.4 blocks (hollow-king.md §1). */
    public static final RegistryObject<EntityType<com.crownfall.entity.hollowking.HollowKingEntity>> HOLLOW_KING = ENTITIES.register("hollow_king",
            () -> EntityType.Builder.of(com.crownfall.entity.hollowking.HollowKingEntity::new, MobCategory.MONSTER)
                    .sized(2.4f, 4.4f).fireImmune().clientTrackingRange(12).build("crownfall:hollow_king"));

    // ---- T6, the Shattered Sky ----
    /** 1.0 x 1.4 blocks (sky-harpy.md §1). */
    public static final RegistryObject<EntityType<com.crownfall.entity.harpy.SkyHarpyEntity>> SKY_HARPY = mob("sky_harpy",
            com.crownfall.entity.harpy.SkyHarpyEntity::new, MobCategory.MONSTER, 1.0f, 1.4f);
    /** 1.6 x 1.6 blocks (storm-elemental.md §1). */
    public static final RegistryObject<EntityType<com.crownfall.entity.stormelemental.StormElementalEntity>> STORM_ELEMENTAL = mob("storm_elemental",
            com.crownfall.entity.stormelemental.StormElementalEntity::new, MobCategory.MONSTER, 1.6f, 1.6f);
    /** About 8 blocks long and 3 tall: the box is the walkable middle of the back (sky-whale.md §1). A calf is half size. */
    public static final RegistryObject<EntityType<com.crownfall.entity.skywhale.SkyWhaleEntity>> SKY_WHALE = ENTITIES.register("sky_whale",
            () -> EntityType.Builder.of(com.crownfall.entity.skywhale.SkyWhaleEntity::new, MobCategory.CREATURE)
                    .sized(5.0f, 2.75f).clientTrackingRange(16).build("crownfall:sky_whale"));
    /** T6 story boss: 1.0 x 2.9 blocks, light and quick (storm-paladin.md §1). */
    public static final RegistryObject<EntityType<com.crownfall.entity.stormpaladin.StormPaladinEntity>> STORM_PALADIN = ENTITIES.register("storm_paladin",
            () -> EntityType.Builder.of(com.crownfall.entity.stormpaladin.StormPaladinEntity::new, MobCategory.MONSTER)
                    .sized(1.0f, 2.9f).fireImmune().clientTrackingRange(12).build("crownfall:storm_paladin"));

    // ---- T7 and T8, the endgame ----
    /** The Hollow Host (hollow-host.md): 0.7 x 2.2 blocks; a Hollow Knight is 1.15x (its own getDimensions). */
    public static final RegistryObject<EntityType<com.crownfall.entity.hollowhost.HollowSoldierEntity>> HOLLOW_SOLDIER = mob("hollow_soldier",
            com.crownfall.entity.hollowhost.HollowSoldierEntity::new, MobCategory.MONSTER, 0.7f, 2.2f);
    /** T7 optional boss: 1.8 x 4.0 blocks, floating (void-sovereign.md §1). */
    public static final RegistryObject<EntityType<com.crownfall.entity.voidsovereign.VoidSovereignEntity>> VOID_SOVEREIGN = ENTITIES.register("void_sovereign",
            () -> EntityType.Builder.of(com.crownfall.entity.voidsovereign.VoidSovereignEntity::new, MobCategory.MONSTER)
                    .sized(1.8f, 4.0f).fireImmune().clientTrackingRange(14).build("crownfall:void_sovereign"));
    /** T8 final boss: 2.6 x 4.9 blocks (hollow-emperor.md §1). */
    public static final RegistryObject<EntityType<com.crownfall.entity.emperor.HollowEmperorEntity>> HOLLOW_EMPEROR = ENTITIES.register("hollow_emperor",
            () -> EntityType.Builder.of(com.crownfall.entity.emperor.HollowEmperorEntity::new, MobCategory.MONSTER)
                    .sized(2.6f, 4.9f).fireImmune().clientTrackingRange(16).build("crownfall:hollow_emperor"));
    /** The Emperor's death scene: Caedmon, player-sized, made of light (hollow-emperor.md §5.3). */
    public static final RegistryObject<EntityType<com.crownfall.entity.emperor.EndingSpiritEntity>> CAEDMON = ENTITIES.register("caedmon",
            () -> EntityType.Builder.of(com.crownfall.entity.emperor.EndingSpiritEntity::new, MobCategory.MISC)
                    .sized(0.6f, 1.9f).fireImmune().clientTrackingRange(12).build("crownfall:caedmon"));
    /** The Emperor's death scene: Elowen, a child of 1.2 blocks (elowen.md §1). */
    public static final RegistryObject<EntityType<com.crownfall.entity.emperor.EndingSpiritEntity>> ELOWEN = ENTITIES.register("elowen",
            () -> EntityType.Builder.of(com.crownfall.entity.emperor.EndingSpiritEntity::new, MobCategory.MISC)
                    .sized(0.5f, 1.2f).fireImmune().clientTrackingRange(12).build("crownfall:elowen"));
    // ---------------------------------------------------------------- the optional bosses
    /** Optional T3/T4 boss: 3.0 x 3.8 blocks, never walks (witch-queen.md §1). */
    public static final RegistryObject<EntityType<com.crownfall.entity.witchqueen.WitchQueenEntity>> WITCH_QUEEN = ENTITIES.register("witch_queen",
            () -> EntityType.Builder.of(com.crownfall.entity.witchqueen.WitchQueenEntity::new, MobCategory.MONSTER)
                    .sized(3.0f, 3.8f).fireImmune().clientTrackingRange(12).build("crownfall:witch_queen"));
    /** Optional T5 boss (T7 Ascended): 4.0 x 7.8 blocks (gilded-colossus.md §1). */
    public static final RegistryObject<EntityType<com.crownfall.entity.colossus.GildedColossusEntity>> GILDED_COLOSSUS = ENTITIES.register("gilded_colossus",
            () -> EntityType.Builder.of(com.crownfall.entity.colossus.GildedColossusEntity::new, MobCategory.MONSTER)
                    .sized(4.0f, 7.8f).fireImmune().clientTrackingRange(16).build("crownfall:gilded_colossus"));
    /** The Kingdom Siege boss, any tier: 1.6 x 2.9 blocks (siege-warlord.md §1). */
    public static final RegistryObject<EntityType<com.crownfall.entity.warlord.SiegeWarlordEntity>> SIEGE_WARLORD = ENTITIES.register("siege_warlord",
            () -> EntityType.Builder.of(com.crownfall.entity.warlord.SiegeWarlordEntity::new, MobCategory.MONSTER)
                    .sized(1.6f, 2.9f).fireImmune().clientTrackingRange(12).build("crownfall:siege_warlord"));
    // ---------------------------------------------------------------- the 0.6 lore bosses (called with an item)
    public static final RegistryObject<EntityType<com.crownfall.entity.lore.GoblinKingEntity>> GOBLIN_KING = loreBoss("goblin_king", com.crownfall.entity.lore.GoblinKingEntity::new, 1.4f, 2.6f);
    public static final RegistryObject<EntityType<com.crownfall.entity.lore.BellWardenEntity>> BELL_WARDEN = loreBoss("bell_warden", com.crownfall.entity.lore.BellWardenEntity::new, 1.1f, 3.2f);
    public static final RegistryObject<EntityType<com.crownfall.entity.lore.AshApprenticeEntity>> ASH_APPRENTICE = loreBoss("ash_apprentice", com.crownfall.entity.lore.AshApprenticeEntity::new, 1.2f, 2.4f);
    public static final RegistryObject<EntityType<com.crownfall.entity.lore.GravewardenEntity>> GRAVEWARDEN = loreBoss("gravewarden", com.crownfall.entity.lore.GravewardenEntity::new, 1.2f, 3.6f);

    private static <T extends net.minecraft.world.entity.Entity> RegistryObject<EntityType<T>> loreBoss(String id, EntityType.EntityFactory<T> factory, float w, float h) {
        return ENTITIES.register(id, () -> EntityType.Builder.of(factory, MobCategory.MONSTER).sized(w, h).fireImmune().clientTrackingRange(12).build("crownfall:" + id));
    }
    // ---------------------------------------------------------------- NPCs and the cliff goat
    public static final RegistryObject<EntityType<com.crownfall.entity.npc.SerAldricEntity>> SER_ALDRIC = mob("ser_aldric", com.crownfall.entity.npc.SerAldricEntity::new, MobCategory.MISC, 0.6f, 2.0f);
    public static final RegistryObject<EntityType<com.crownfall.entity.npc.PilgrimMerchantEntity>> PILGRIM_MERCHANT = mob("pilgrim_merchant", com.crownfall.entity.npc.PilgrimMerchantEntity::new, MobCategory.CREATURE, 0.6f, 2.0f);
    public static final RegistryObject<EntityType<com.crownfall.entity.goat.CliffGoatEntity>> CLIFF_GOAT = mob("cliff_goat", com.crownfall.entity.goat.CliffGoatEntity::new, MobCategory.CREATURE, 0.9f, 1.3f);

    private static <T extends net.minecraft.world.entity.Entity> RegistryObject<EntityType<T>> mob(String id, EntityType.EntityFactory<T> factory,
                                                                                               MobCategory category, float w, float h) {
        return ENTITIES.register(id, () -> EntityType.Builder.of(factory, category).sized(w, h).clientTrackingRange(10).build("crownfall:" + id));
    }

    private ModEntities() {}
}

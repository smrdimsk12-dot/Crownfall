package com.crownfall;

import com.crownfall.command.CrownfallCommands;
import com.crownfall.config.CrownfallConfig;
import com.crownfall.entity.bandit.BanditEntity;
import com.crownfall.entity.lord.BanditLordEntity;
import com.crownfall.entity.paladin.FallenPaladinEntity;
import com.crownfall.network.CrownfallNetwork;
import com.crownfall.registry.ModBlocks;
import com.crownfall.registry.ModCreativeTabs;
import com.crownfall.registry.ModEntities;
import com.crownfall.registry.ModItems;
import com.crownfall.registry.ModSounds;
import com.crownfall.scaling.MobLevelEngine;
import com.mojang.logging.LogUtils;
import net.minecraft.world.entity.SpawnPlacements;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.event.entity.SpawnPlacementRegisterEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;

@Mod(Crownfall.MOD_ID)
public final class Crownfall {
    public static final String MOD_ID = "crownfall";
    public static final Logger LOGGER = LogUtils.getLogger();

    public Crownfall(FMLJavaModLoadingContext context) {
        IEventBus modBus = context.getModEventBus();
        context.registerConfig(ModConfig.Type.COMMON, CrownfallConfig.COMMON_SPEC);
        context.registerConfig(ModConfig.Type.CLIENT, CrownfallConfig.CLIENT_SPEC);

        ModBlocks.BLOCKS.register(modBus); // before the items: ModBlocks adds its block items to ModItems.ITEMS
        com.crownfall.registry.NpcItems.init(); // adds the NPC spawn eggs and the goat fleece to ModItems.ITEMS
        ModItems.ITEMS.register(modBus);
        com.crownfall.registry.EndgameItems.BANNER_PATTERNS.register(modBus);
        ModEntities.ENTITIES.register(modBus);
        ModSounds.SOUNDS.register(modBus);
        ModCreativeTabs.TABS.register(modBus);
        com.crownfall.world.WorldgenRegistries.register(modBus);

        modBus.addListener(this::commonSetup);
        modBus.addListener(this::registerAttributes);
        modBus.addListener(this::registerSpawnPlacements);

        MinecraftForge.EVENT_BUS.register(new MobLevelEngine());
        MinecraftForge.EVENT_BUS.register(new com.crownfall.item.TrinketEffects());
        MinecraftForge.EVENT_BUS.register(new com.crownfall.world.AltarEvents());
        MinecraftForge.EVENT_BUS.register(new com.crownfall.world.ThreatAggro());
        MinecraftForge.EVENT_BUS.register(new com.crownfall.compat.QuestRetroCheck());
        MinecraftForge.EVENT_BUS.register(new com.crownfall.world.StartVillage());
        MinecraftForge.EVENT_BUS.register(new com.crownfall.world.PickupControl());
        MinecraftForge.EVENT_BUS.register(new com.crownfall.world.DeathSlotRestore());
        MinecraftForge.EVENT_BUS.register(new com.crownfall.world.KillScaling());
        MinecraftForge.EVENT_BUS.register(new com.crownfall.world.EarlyScaling());
        MinecraftForge.EVENT_BUS.register(new com.crownfall.item.EndgameEffects());
        MinecraftForge.EVENT_BUS.addListener(CrownfallCommands::register);
        MinecraftForge.EVENT_BUS.addListener(com.crownfall.world.EndgameState::onLogin);
        MinecraftForge.EVENT_BUS.addListener(com.crownfall.world.KingdomSiege::onServerTick);
        MinecraftForge.EVENT_BUS.addListener(com.crownfall.world.KingdomSiege::onServerStopped);
    }

    private void commonSetup(FMLCommonSetupEvent event) {
        event.enqueueWork(CrownfallNetwork::register);
        event.enqueueWork(com.crownfall.registry.VerdantBlocks::registerPots);
    }

    private void registerAttributes(EntityAttributeCreationEvent event) {
        event.put(ModEntities.BANDIT.get(), BanditEntity.createAttributes().build());
        event.put(ModEntities.BANDIT_LORD.get(), BanditLordEntity.createAttributes().build());
        event.put(ModEntities.FALLEN_PALADIN.get(), FallenPaladinEntity.createAttributes().build());
        event.put(ModEntities.GOBLIN.get(), com.crownfall.entity.goblin.GoblinEntity.createAttributes().build());
        event.put(ModEntities.BANDIT_CAPTAIN.get(), com.crownfall.entity.captain.BanditCaptainEntity.createAttributes().build());
        event.put(ModEntities.CURSED_TEMPLAR.get(), com.crownfall.entity.templar.CursedTemplarEntity.createAttributes().build());
        event.put(ModEntities.FOREST_DEER.get(), com.crownfall.entity.deer.ForestDeerEntity.createAttributes().build());
        event.put(ModEntities.GLOWMOTH.get(), com.crownfall.entity.glowmoth.GlowmothEntity.createAttributes().build());
        event.put(ModEntities.THORNLING.get(), com.crownfall.entity.thornling.ThornlingEntity.createAttributes().build());
        event.put(ModEntities.WILD_ELF.get(), com.crownfall.entity.elf.WildElfEntity.createAttributes().build());
        event.put(ModEntities.TREANT.get(), com.crownfall.entity.treant.TreantEntity.createAttributes().build());
        event.put(ModEntities.BOG_TROLL.get(), com.crownfall.entity.troll.BogTrollEntity.createAttributes().build());
        event.put(ModEntities.MIRE_HAG.get(), com.crownfall.entity.hag.MireHagEntity.createAttributes().build());
        event.put(ModEntities.GREY_STAG.get(), com.crownfall.entity.stag.GreyStagEntity.createAttributes().build());
        event.put(ModEntities.THORNMOTHER.get(), com.crownfall.entity.thornmother.ThornmotherEntity.createAttributes().build());
        event.put(ModEntities.RIVER_OTTER.get(), com.crownfall.entity.otter.RiverOtterEntity.createAttributes().build());
        event.put(ModEntities.DEEPFORGE_DWARF.get(), com.crownfall.entity.dwarf.DeepforgeDwarfEntity.createAttributes().build());
        event.put(ModEntities.DWARVEN_AUTOMATON.get(), com.crownfall.entity.automaton.DwarvenAutomatonEntity.createAttributes().build());
        event.put(ModEntities.FORGEFATHER.get(), com.crownfall.entity.forgefather.ForgefatherEntity.createAttributes().build());
        event.put(ModEntities.EMBER_SALAMANDER.get(), com.crownfall.entity.salamander.EmberSalamanderEntity.createAttributes().build());
        event.put(ModEntities.CORAL_KNIGHT.get(), com.crownfall.entity.coralknight.CoralKnightEntity.createAttributes().build());
        event.put(ModEntities.TIDE_WRAITH.get(), com.crownfall.entity.wraith.TideWraithEntity.createAttributes().build());
        event.put(ModEntities.LANTERN_FISH.get(), com.crownfall.entity.lanternfish.LanternFishEntity.createAttributes().build());
        event.put(ModEntities.DROWNED_KING.get(), com.crownfall.entity.drownedking.DrownedKingEntity.createAttributes().build());
        event.put(ModEntities.HOLLOW_CULTIST.get(), com.crownfall.entity.cultist.HollowCultistEntity.createAttributes().build());
        event.put(ModEntities.GRAVE_HOUND.get(), com.crownfall.entity.hound.GraveHoundEntity.createAttributes().build());
        event.put(ModEntities.CRYPT_LANTERN.get(), com.crownfall.entity.cryptlantern.CryptLanternEntity.createAttributes().build());
        event.put(ModEntities.HOLLOW_KING.get(), com.crownfall.entity.hollowking.HollowKingEntity.createAttributes().build());
        event.put(ModEntities.SKY_HARPY.get(), com.crownfall.entity.harpy.SkyHarpyEntity.createAttributes().build());
        event.put(ModEntities.STORM_ELEMENTAL.get(), com.crownfall.entity.stormelemental.StormElementalEntity.createAttributes().build());
        event.put(ModEntities.SKY_WHALE.get(), com.crownfall.entity.skywhale.SkyWhaleEntity.createAttributes().build());
        event.put(ModEntities.STORM_PALADIN.get(), com.crownfall.entity.stormpaladin.StormPaladinEntity.createAttributes().build());
        event.put(ModEntities.HOLLOW_SOLDIER.get(), com.crownfall.entity.hollowhost.HollowSoldierEntity.createAttributes().build());
        event.put(ModEntities.VOID_SOVEREIGN.get(), com.crownfall.entity.voidsovereign.VoidSovereignEntity.createAttributes().build());
        event.put(ModEntities.HOLLOW_EMPEROR.get(), com.crownfall.entity.emperor.HollowEmperorEntity.createAttributes().build());
        event.put(ModEntities.CAEDMON.get(), com.crownfall.entity.emperor.EndingSpiritEntity.createAttributes().build());
        event.put(ModEntities.ELOWEN.get(), com.crownfall.entity.emperor.EndingSpiritEntity.createAttributes().build());
        event.put(ModEntities.SER_ALDRIC.get(), com.crownfall.entity.npc.NpcEntity.createAttributes().build());
        event.put(ModEntities.PILGRIM_MERCHANT.get(), com.crownfall.entity.npc.PilgrimMerchantEntity.createAttributes().build());
        event.put(ModEntities.CLIFF_GOAT.get(), com.crownfall.entity.goat.CliffGoatEntity.createAttributes().build());
        event.put(ModEntities.WITCH_QUEEN.get(), com.crownfall.entity.witchqueen.WitchQueenEntity.createAttributes().build());
        event.put(ModEntities.GILDED_COLOSSUS.get(), com.crownfall.entity.colossus.GildedColossusEntity.createAttributes().build());
        event.put(ModEntities.SIEGE_WARLORD.get(), com.crownfall.entity.warlord.SiegeWarlordEntity.createAttributes().build());
        event.put(ModEntities.GOBLIN_KING.get(), com.crownfall.entity.lore.GoblinKingEntity.createAttributes().build());
        event.put(ModEntities.BELL_WARDEN.get(), com.crownfall.entity.lore.BellWardenEntity.createAttributes().build());
        event.put(ModEntities.ASH_APPRENTICE.get(), com.crownfall.entity.lore.AshApprenticeEntity.createAttributes().build());
        event.put(ModEntities.GRAVEWARDEN.get(), com.crownfall.entity.lore.GravewardenEntity.createAttributes().build());
    }

    private void registerSpawnPlacements(SpawnPlacementRegisterEvent event) {
        event.register(ModEntities.BANDIT.get(), SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                Monster::checkMonsterSpawnRules, SpawnPlacementRegisterEvent.Operation.REPLACE);
        event.register(ModEntities.GOBLIN.get(), SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                Monster::checkMonsterSpawnRules, SpawnPlacementRegisterEvent.Operation.REPLACE);
        event.register(ModEntities.BANDIT_CAPTAIN.get(), SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                Monster::checkMonsterSpawnRules, SpawnPlacementRegisterEvent.Operation.REPLACE);
        event.register(ModEntities.CURSED_TEMPLAR.get(), SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                Monster::checkMonsterSpawnRules, SpawnPlacementRegisterEvent.Operation.REPLACE);
        event.register(ModEntities.FOREST_DEER.get(), SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                net.minecraft.world.entity.animal.Animal::checkAnimalSpawnRules, SpawnPlacementRegisterEvent.Operation.REPLACE);
        event.register(ModEntities.GLOWMOTH.get(), SpawnPlacements.Type.NO_RESTRICTIONS, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                com.crownfall.entity.glowmoth.GlowmothEntity::checkGlowmothSpawnRules, SpawnPlacementRegisterEvent.Operation.REPLACE);
        ground(event, ModEntities.THORNLING.get(), Monster::checkMonsterSpawnRules);
        ground(event, ModEntities.WILD_ELF.get(), Monster::checkAnyLightMonsterSpawnRules); // elves hunt by day too
        ground(event, ModEntities.TREANT.get(), Monster::checkAnyLightMonsterSpawnRules);
        ground(event, ModEntities.BOG_TROLL.get(), Monster::checkMonsterSpawnRules);
        ground(event, ModEntities.MIRE_HAG.get(), Monster::checkMonsterSpawnRules);
        ground(event, ModEntities.GREY_STAG.get(), com.crownfall.entity.stag.GreyStagEntity::checkStagSpawnRules);
        ground(event, ModEntities.RIVER_OTTER.get(), com.crownfall.entity.otter.RiverOtterEntity::checkOtterSpawnRules);
        ground(event, ModEntities.DWARVEN_AUTOMATON.get(), Monster::checkAnyLightMonsterSpawnRules); // dormant in lit halls too
        ground(event, ModEntities.EMBER_SALAMANDER.get(), com.crownfall.entity.salamander.EmberSalamanderEntity::checkSalamanderSpawnRules);
        event.register(ModEntities.CORAL_KNIGHT.get(), SpawnPlacements.Type.IN_WATER, Heightmap.Types.OCEAN_FLOOR,
                com.crownfall.entity.coralknight.CoralKnightEntity::checkCoralKnightSpawnRules, SpawnPlacementRegisterEvent.Operation.REPLACE);
        ground(event, ModEntities.TIDE_WRAITH.get(), Monster::checkMonsterSpawnRules);
        ground(event, ModEntities.HOLLOW_CULTIST.get(), Monster::checkMonsterSpawnRules);
        ground(event, ModEntities.GRAVE_HOUND.get(), Monster::checkMonsterSpawnRules);
        ground(event, ModEntities.CRYPT_LANTERN.get(), Monster::checkMonsterSpawnRules); // they drift over beaches and shallows at night
        // The Shattered Sky: harpies and elementals spawn on island (or, for now, peak) ground by day and night;
        // whales only in open air (biome tag crownfall:shattered_sky_mob_spawn_biomes, filled by the dimension).
        ground(event, ModEntities.SKY_HARPY.get(), Monster::checkAnyLightMonsterSpawnRules);
        ground(event, ModEntities.STORM_ELEMENTAL.get(), Monster::checkAnyLightMonsterSpawnRules);
        event.register(ModEntities.SKY_WHALE.get(), SpawnPlacements.Type.NO_RESTRICTIONS, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                com.crownfall.entity.skywhale.SkyWhaleEntity::checkWhaleSpawnRules, SpawnPlacementRegisterEvent.Operation.REPLACE);
        // The Hollow Host marches in the Throne Realm under its eternal eclipse, lit or not
        // (biome tag crownfall:throne_realm_mob_spawn_biomes, which includes #crownfall:is_throne_realm).
        ground(event, ModEntities.HOLLOW_SOLDIER.get(), Monster::checkAnyLightMonsterSpawnRules);
        event.register(ModEntities.LANTERN_FISH.get(), SpawnPlacements.Type.IN_WATER, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                net.minecraft.world.entity.animal.WaterAnimal::checkSurfaceWaterAnimalSpawnRules, SpawnPlacementRegisterEvent.Operation.REPLACE);
        ground(event, ModEntities.CLIFF_GOAT.get(), com.crownfall.entity.goat.CliffGoatEntity::checkGoatSpawnRules);
        ground(event, ModEntities.PILGRIM_MERCHANT.get(), net.minecraft.world.entity.Mob::checkMobSpawnRules); // by day or night, like the wandering trader
    }

    private static <T extends net.minecraft.world.entity.Entity> void ground(SpawnPlacementRegisterEvent event, net.minecraft.world.entity.EntityType<T> type,
                                                                             SpawnPlacements.SpawnPredicate<T> rule) {
        event.register(type, SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, rule, SpawnPlacementRegisterEvent.Operation.REPLACE);
    }
}

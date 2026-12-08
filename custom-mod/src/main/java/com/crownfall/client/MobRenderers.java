package com.crownfall.client;

import com.crownfall.entity.captain.BanditCaptainEntity;
import com.crownfall.entity.deer.ForestDeerEntity;
import com.crownfall.entity.glowmoth.GlowmothEntity;
import com.crownfall.entity.goblin.GoblinEntity;
import com.crownfall.entity.templar.CursedTemplarEntity;
import com.crownfall.entity.elf.WildElfEntity;
import com.crownfall.entity.hag.MireHagEntity;
import com.crownfall.entity.otter.RiverOtterEntity;
import com.crownfall.entity.stag.GreyStagEntity;
import com.crownfall.entity.thornling.ThornlingEntity;
import com.crownfall.entity.thornmother.ThornmotherAction;
import com.crownfall.entity.thornmother.ThornmotherEntity;
import com.crownfall.entity.treant.TreantEntity;
import com.crownfall.entity.troll.BogTrollEntity;
import com.crownfall.registry.ModEntities;
import net.minecraft.client.renderer.entity.ThrownItemRenderer;
import net.minecraftforge.client.event.EntityRenderersEvent;

import java.util.Set;

/** Renderers for the batch 1 mobs, all built from SimpleGeoModel and SimpleGeoRenderer. */
final class MobRenderers {
    private MobRenderers() {}

    private static final Set<String> GOBLIN_GEAR = Set.of("pot_helm", "weapon_knife", "lid_shield", "weapon_sling", "sling_pouch",
            "drum", "drumstick_right", "drumstick_left", "feather");

    /** The gear bones each goblin variant shows (goblin.md table). */
    static boolean goblinShows(GoblinEntity g, String bone) {
        return switch (g.getVariant()) {
            case CUTTER -> bone.equals("pot_helm") || bone.equals("weapon_knife") || bone.equals("lid_shield");
            case SLINGER -> bone.equals("weapon_sling") || bone.equals("sling_pouch");
            case DRUMMER -> bone.equals("drum") || bone.startsWith("drumstick") || bone.equals("feather");
        };
    }

    static boolean templarShows(CursedTemplarEntity t, String bone) {
        boolean shield = t.getVariant() == CursedTemplarEntity.Variant.SHIELDBEARER;
        return bone.equals("halberd") != shield;
    }

    static void register(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(ModEntities.GOBLIN.get(), ctx -> new SimpleGeoRenderer<>(ctx,
                new SimpleGeoModel<>("goblin", g -> "goblin_" + g.getVariant().id, GOBLIN_GEAR, MobRenderers::goblinShows, "head",
                        g -> !g.isAttacking()), 0.35f, g -> 1.0f, null));
        event.registerEntityRenderer(ModEntities.SLING_STONE.get(), ThrownItemRenderer::new);
        event.registerEntityRenderer(ModEntities.BANDIT_CAPTAIN.get(), ctx -> new SimpleGeoRenderer<BanditCaptainEntity>(ctx,
                new SimpleGeoModel<>("bandit_captain", c -> c.isWarlord() ? "bandit_captain_warlord" : "bandit_captain", "head"),
                0.5f, c -> 1.0f, null));
        event.registerEntityRenderer(ModEntities.CURSED_TEMPLAR.get(), ctx -> new SimpleGeoRenderer<>(ctx,
                new SimpleGeoModel<CursedTemplarEntity>("cursed_templar", t -> "cursed_templar", Set.of("sword", "shield", "halberd"),
                        MobRenderers::templarShows, "helm", t -> t.getState() == CursedTemplarEntity.State.ACTIVE && !t.isAttacking()),
                0.5f, t -> 1.0f, null));
        event.registerEntityRenderer(ModEntities.FOREST_DEER.get(), ctx -> new SimpleGeoRenderer<>(ctx,
                new SimpleGeoModel<ForestDeerEntity>("forest_deer", ForestDeerEntity::textureName, Set.of("antlers"),
                        (d, bone) -> d.isStag() && !d.isBaby(), "head", d -> !d.isGrazing() && !d.isSleeping()),
                0.6f, d -> d.isBaby() ? 0.6f : d.isStag() ? 1.1f : 1.0f, null));
        event.registerEntityRenderer(ModEntities.GLOWMOTH.get(), ctx -> new SimpleGeoRenderer<>(ctx,
                new SimpleGeoModel<GlowmothEntity>("glowmoth", GlowmothEntity::textureName, null),
                0.1f, m -> 1.0f, m -> m.textureName() + "_glow"));
        registerBatch2(event);
        registerBatch3(event);
        registerBatch4(event);
        registerBatch5(event);
        registerBatch6(event);
        registerEndgame(event);
    }

    private static final Set<String> HOST_GEAR = Set.of("great_helm", "hood", "pauldrons", "cape", "longsword", "spear", "lantern", "tower_shield");

    private static void registerEndgame(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(ModEntities.HOLLOW_SOLDIER.get(), ctx -> new SimpleGeoRenderer<>(ctx,
                new SimpleGeoModel<com.crownfall.entity.hollowhost.HollowSoldierEntity>("hollow_soldier",
                        com.crownfall.entity.hollowhost.HollowSoldierEntity::textureName, HOST_GEAR, (s, bone) -> s.shows(bone), "head",
                        s -> !s.isAttacking() && !s.isSaluting()),
                0.5f, s -> s.getVariant().scale, com.crownfall.entity.hollowhost.HollowSoldierEntity::glowTexture));
        event.registerEntityRenderer(ModEntities.VOID_SOVEREIGN.get(), ctx -> new SimpleGeoRenderer<>(ctx,
                new SimpleGeoModel<com.crownfall.entity.voidsovereign.VoidSovereignEntity>("void_sovereign",
                        com.crownfall.entity.voidsovereign.VoidSovereignEntity::textureName, Set.of(), (b, bone) -> true, "head",
                        b -> b.isEngaged() && b.isIdle()),
                0.0f, b -> 1.0f, com.crownfall.entity.voidsovereign.VoidSovereignEntity::glowTexture));
        event.registerEntityRenderer(ModEntities.HOLLOW_EMPEROR.get(), ctx -> new SimpleGeoRenderer<>(ctx,
                new SimpleGeoModel<com.crownfall.entity.emperor.HollowEmperorEntity>("hollow_emperor",
                        com.crownfall.entity.emperor.HollowEmperorEntity::textureName, Set.of(), (b, bone) -> true, "head",
                        b -> b.isEngaged() && b.isIdle() && b.getPhase() != 2),
                1.2f, b -> 1.0f, com.crownfall.entity.emperor.HollowEmperorEntity::glowTexture));
        event.registerEntityRenderer(ModEntities.CAEDMON.get(), ctx -> new SimpleGeoRenderer<>(ctx,
                new SimpleGeoModel<com.crownfall.entity.emperor.EndingSpiritEntity>("caedmon", e -> "caedmon", null),
                0.0f, e -> 1.0f, e -> "caedmon_glow"));
        event.registerEntityRenderer(ModEntities.ELOWEN.get(), ctx -> new SimpleGeoRenderer<>(ctx,
                new SimpleGeoModel<com.crownfall.entity.emperor.EndingSpiritEntity>("elowen", e -> "elowen", null),
                0.0f, e -> 1.0f, e -> "elowen_glow"));
        registerNpcs(event);
        registerOptionalBosses(event);
    }

    private static final Set<String> COLOSSUS_PARTS = Set.of("weak_knee", "weak_shoulder", "weak_back", "chest_plate");

    /** The Witch-Queen, the Gilded Colossus and the Siege Warlord. */
    private static void registerOptionalBosses(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(ModEntities.WITCH_QUEEN.get(), ctx -> new SimpleGeoRenderer<>(ctx,
                new SimpleGeoModel<com.crownfall.entity.witchqueen.WitchQueenEntity>("witch_queen", b -> "witch_queen",
                        Set.of("mud_hand"), (b, bone) -> b.showsMudHand(), "head", b -> b.isIdle() && b.getPhase() == 1),
                2.0f, b -> 1.0f, b -> "witch_queen_glow"));
        event.registerEntityRenderer(ModEntities.GILDED_COLOSSUS.get(), ctx -> new SimpleGeoRenderer<>(ctx,
                new SimpleGeoModel<com.crownfall.entity.colossus.GildedColossusEntity>("gilded_colossus",
                        com.crownfall.entity.colossus.GildedColossusEntity::textureName, COLOSSUS_PARTS, (b, bone) -> b.shows(bone), "head",
                        b -> b.isEngaged() && b.isIdle()),
                2.5f, b -> 1.0f, com.crownfall.entity.colossus.GildedColossusEntity::glowTexture));
        event.registerEntityRenderer(ModEntities.SIEGE_WARLORD.get(), ctx -> new SimpleGeoRenderer<>(ctx,
                new SimpleGeoModel<com.crownfall.entity.warlord.SiegeWarlordEntity>("siege_warlord",
                        com.crownfall.entity.warlord.SiegeWarlordEntity::textureName, Set.of("hollow_crest"), (b, bone) -> b.shows(bone), "head",
                        b -> b.isIdle()),
                1.0f, b -> 1.0f, com.crownfall.entity.warlord.SiegeWarlordEntity::glowTexture));
        registerLoreBosses(event);
    }

    /** The 0.6 lore bosses: stand-in models scaled up until the designer's art lands (each entity's STAND_IN). */
    private static void registerLoreBosses(EntityRenderersEvent.RegisterRenderers event) {
        String gk = com.crownfall.entity.lore.GoblinKingEntity.STAND_IN;
        event.registerEntityRenderer(ModEntities.GOBLIN_KING.get(), ctx -> new SimpleGeoRenderer<>(ctx,
                new SimpleGeoModel<com.crownfall.entity.lore.GoblinKingEntity>(gk != null ? gk : "goblin_king",
                        com.crownfall.entity.lore.LoreBoss::textureName, "head"),
                1.2f, b -> gk != null ? 2.2f : 1.0f, null));
        String bw = com.crownfall.entity.lore.BellWardenEntity.STAND_IN;
        event.registerEntityRenderer(ModEntities.BELL_WARDEN.get(), ctx -> new SimpleGeoRenderer<>(ctx,
                new SimpleGeoModel<com.crownfall.entity.lore.BellWardenEntity>(bw != null ? bw : "bell_warden",
                        com.crownfall.entity.lore.LoreBoss::textureName, "head"),
                1.0f, b -> bw != null ? 1.7f : 1.0f, b -> bw != null ? "hollow_priest_glow" : (b.isDeadOrDying() ? null : "bell_warden_glow")));
        String aa = com.crownfall.entity.lore.AshApprenticeEntity.STAND_IN;
        event.registerEntityRenderer(ModEntities.ASH_APPRENTICE.get(), ctx -> new SimpleGeoRenderer<>(ctx,
                new SimpleGeoModel<com.crownfall.entity.lore.AshApprenticeEntity>(aa != null ? aa : "ash_apprentice",
                        com.crownfall.entity.lore.LoreBoss::textureName, "head"),
                1.0f, b -> aa != null ? 1.7f : 1.0f, com.crownfall.entity.lore.AshApprenticeEntity::glowTexture));
        String gw = com.crownfall.entity.lore.GravewardenEntity.STAND_IN;
        event.registerEntityRenderer(ModEntities.GRAVEWARDEN.get(), ctx -> new SimpleGeoRenderer<>(ctx,
                new SimpleGeoModel<com.crownfall.entity.lore.GravewardenEntity>(gw != null ? gw : "gravewarden",
                        com.crownfall.entity.lore.LoreBoss::textureName, "head"),
                1.2f, b -> gw != null ? 1.8f : 1.0f, com.crownfall.entity.lore.GravewardenEntity::glowTexture));
    }

    /** Story characters, the pilgrim merchant and the cliff goat. */
    private static void registerNpcs(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(ModEntities.SER_ALDRIC.get(), ctx -> new SimpleGeoRenderer<>(ctx,
                new SimpleGeoModel<com.crownfall.entity.npc.SerAldricEntity>("ser_aldric", a -> "ser_aldric",
                        Set.of("drawn_sword", "spur_right"), (a, bone) -> false, "head", a -> a.getScene().isEmpty()),
                0.5f, a -> 1.0f, null));
        event.registerEntityRenderer(ModEntities.PILGRIM_MERCHANT.get(), ctx -> new SimpleGeoRenderer<>(ctx,
                new SimpleGeoModel<com.crownfall.entity.npc.PilgrimMerchantEntity>("traveller", com.crownfall.entity.npc.PilgrimMerchantEntity::textureName,
                        Set.of("pilgrim_hat", "pilgrim_staff", "sun_pendant", "backpack", "birdcage", "merchant_cap", "coin_purse"),
                        (t, bone) -> t.isPilgrim() == (bone.startsWith("pilgrim") || bone.equals("sun_pendant")), "head", t -> true),
                0.5f, t -> t.isBaby() ? 0.5f : 1.0f, null));
        event.registerEntityRenderer(ModEntities.CLIFF_GOAT.get(), ctx -> new SimpleGeoRenderer<>(ctx,
                new SimpleGeoModel<com.crownfall.entity.goat.CliffGoatEntity>("cliff_goat", com.crownfall.entity.goat.CliffGoatEntity::textureName,
                        Set.of("fleece"), (g, bone) -> !g.isSheared(), "head", g -> !g.isAggressive()),
                0.6f, g -> g.isBaby() ? 0.55f : 1.0f, null));
    }

    private static void registerBatch6(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(ModEntities.SKY_HARPY.get(), ctx -> new SimpleGeoRenderer<>(ctx,
                new SimpleGeoModel<com.crownfall.entity.harpy.SkyHarpyEntity>("sky_harpy", h -> "sky_harpy", Set.of(), (h, bone) -> true,
                        "head", h -> !h.isAttacking()),
                0.5f, h -> 1.0f, null));
        event.registerEntityRenderer(ModEntities.STORM_ELEMENTAL.get(), ctx -> new SimpleGeoRenderer<>(ctx,
                new SimpleGeoModel<com.crownfall.entity.stormelemental.StormElementalEntity>("storm_elemental", e -> "storm_elemental", null),
                0.0f, e -> 1.0f, e -> e.isDeadOrDying() ? null : "storm_elemental_glow"));
        event.registerEntityRenderer(ModEntities.SKY_WHALE.get(), ctx -> new SimpleGeoRenderer<>(ctx,
                new SimpleGeoModel<com.crownfall.entity.skywhale.SkyWhaleEntity>("sky_whale", w -> "sky_whale", null),
                0.0f, w -> w.isCalf() ? 0.5f : 1.0f, w -> "sky_whale_glow"));
        event.registerEntityRenderer(ModEntities.STORM_PALADIN.get(), ctx -> new SimpleGeoRenderer<>(ctx,
                new SimpleGeoModel<com.crownfall.entity.stormpaladin.StormPaladinEntity>("storm_paladin",
                        com.crownfall.entity.stormpaladin.StormPaladinEntity::textureName, Set.of("ribbon"),
                        (p, bone) -> p.showsRibbon(), "head",
                        p -> p.isEngaged() && p.getAction() == com.crownfall.entity.stormpaladin.StormPaladinAction.NONE),
                0.6f, p -> 1.0f, com.crownfall.entity.stormpaladin.StormPaladinEntity::glowTexture));
    }

    private static final Set<String> ELF_GEAR = Set.of("longbow", "arrow", "quiver", "leaf_blade_right", "leaf_blade_left");
    private static final Set<String> TROLL_ARMOR = Set.of("armor_helm", "armor_pauldron", "armor_plate");

    static boolean elfShows(WildElfEntity e, String bone) {
        boolean archer = e.getVariant() == WildElfEntity.Variant.ARCHER;
        return bone.startsWith("leaf_blade") != archer;
    }

    private static final Set<String> THORNMOTHER_SCENE = Set.of("blossoms", "keepsake_bird", "held_bird");

    static boolean thornmotherShows(ThornmotherEntity m, String bone) {
        return switch (bone) {
            case "blossoms" -> m.showsBlossoms();
            case "held_bird" -> m.holdsBird();
            default -> !m.holdsBird(); // keepsake_bird: in the knot-hole until she takes it out
        };
    }

    private static void registerBatch2(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(ModEntities.THORNMOTHER.get(), ctx -> new SimpleGeoRenderer<>(ctx,
                new SimpleGeoModel<ThornmotherEntity>("thornmother", m -> "thornmother", THORNMOTHER_SCENE, MobRenderers::thornmotherShows, "head",
                        m -> m.isEngaged() && (m.getAction() == ThornmotherAction.NONE || m.getAction() == ThornmotherAction.THORN_VOLLEY)),
                1.2f, m -> 1.0f, null));
        event.registerEntityRenderer(ModEntities.THORNLING.get(), ctx -> new SimpleGeoRenderer<>(ctx,
                new SimpleGeoModel<ThornlingEntity>("thornling", t -> t.isBloom() ? "thornling_bloom" : "thornling", Set.of("flowers"),
                        (t, bone) -> t.isBloom(), "head", t -> !t.isBuried() && !t.isAttacking()),
                0.35f, t -> 1.0f, null));
        event.registerEntityRenderer(ModEntities.WILD_ELF.get(), ctx -> new SimpleGeoRenderer<>(ctx,
                new SimpleGeoModel<WildElfEntity>("wild_elf", e -> e.getVariant() == WildElfEntity.Variant.DANCER ? "wild_elf_dancer" : "wild_elf_archer",
                        ELF_GEAR, MobRenderers::elfShows, "head", e -> !e.isAttacking()),
                0.45f, e -> 1.0f, null));
        event.registerEntityRenderer(ModEntities.TREANT.get(), ctx -> new SimpleGeoRenderer<>(ctx,
                new SimpleGeoModel<TreantEntity>("treant", t -> t.isAutumn() ? "treant_autumn" : "treant", Set.of(),
                        (t, bone) -> true, "face", t -> !t.isRising() && !t.isAttacking()),
                1.0f, t -> 1.0f, null));
        event.registerEntityRenderer(ModEntities.BOG_TROLL.get(), ctx -> new SimpleGeoRenderer<>(ctx,
                new SimpleGeoModel<BogTrollEntity>("bog_troll", t -> t.isArmored() ? "bog_troll_armored" : "bog_troll", TROLL_ARMOR,
                        (t, bone) -> t.isArmored(), "head", t -> !t.isAttacking() && !t.isResting()),
                0.9f, t -> 1.0f, null));
        event.registerEntityRenderer(ModEntities.MIRE_HAG.get(), ctx -> new SimpleGeoRenderer<>(ctx,
                new SimpleGeoModel<MireHagEntity>("mire_hag", h -> "mire_hag", Set.of(), (h, bone) -> true, "head",
                        h -> !h.isSinking() && !h.isAttacking()),
                0.45f, h -> 1.0f, null));
        event.registerEntityRenderer(ModEntities.GREY_STAG.get(), ctx -> new SimpleGeoRenderer<>(ctx,
                new SimpleGeoModel<GreyStagEntity>("grey_stag", s -> "grey_stag", Set.of(), (s, bone) -> true, "head",
                        s -> !s.isBeaten() && !s.isAttacking()),
                1.0f, s -> 1.8f, s -> "grey_stag_glow"));
        event.registerEntityRenderer(ModEntities.RIVER_OTTER.get(), ctx -> new SimpleGeoRenderer<>(ctx,
                new SimpleGeoModel<RiverOtterEntity>("river_otter", RiverOtterEntity::textureName, Set.of("pebble"),
                        (o, bone) -> o.hasPebble(), "head", o -> !o.isInWater()),
                0.3f, o -> o.isBaby() ? 0.6f : 1.0f, null));
    }

    private static final Set<String> FORGEFATHER_SCENE = Set.of("brannoc_hand", "ring");
    private static final Set<String> WARDEN_PARTS = Set.of("hammer_arm", "shield_arm", "chimney");
    private static final Set<String> BOLTER_PARTS = Set.of("bolt_arm", "hopper", "claw");
    private static final Set<String> SMITH_PARTS = Set.of("apron", "brannoc_hammer", "smith_tongs");
    private static final Set<String> TRADER_PARTS = Set.of("ore_pack", "miner_cap", "pickaxe");

    private static void registerBatch3(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(ModEntities.FORGEFATHER.get(), ctx -> new SimpleGeoRenderer<>(ctx,
                new SimpleGeoModel<com.crownfall.entity.forgefather.ForgefatherEntity>("forgefather", com.crownfall.entity.forgefather.ForgefatherEntity::textureName, FORGEFATHER_SCENE,
                        (f, bone) -> f.showsBrannocHand(), "head",
                        f -> f.isEngaged() && f.getAction() == com.crownfall.entity.forgefather.ForgefatherAction.NONE),
                1.6f, f -> 1.0f, com.crownfall.entity.forgefather.ForgefatherEntity::glowTexture));
        java.util.Set<String> automatonBones = new java.util.HashSet<>(WARDEN_PARTS);
        automatonBones.addAll(BOLTER_PARTS);
        event.registerEntityRenderer(ModEntities.DWARVEN_AUTOMATON.get(), ctx -> new SimpleGeoRenderer<>(ctx,
                new SimpleGeoModel<com.crownfall.entity.automaton.DwarvenAutomatonEntity>("dwarven_automaton",
                        com.crownfall.entity.automaton.DwarvenAutomatonEntity::textureName, automatonBones,
                        (a, bone) -> (a.getVariant() == com.crownfall.entity.automaton.DwarvenAutomatonEntity.Variant.BOLTER ? BOLTER_PARTS : WARDEN_PARTS).contains(bone),
                        "head", a -> !a.isDormant() && !a.isWaking() && !a.isAttacking()),
                0.6f, a -> 1.0f, a -> a.isDormant() ? null : a.textureName() + "_glow"));
        event.registerEntityRenderer(ModEntities.EMBER_SALAMANDER.get(), ctx -> new SimpleGeoRenderer<>(ctx,
                new SimpleGeoModel<com.crownfall.entity.salamander.EmberSalamanderEntity>("ember_salamander", s -> "ember_salamander", Set.of(),
                        (s, bone) -> true, "head", s -> !s.isAttacking()),
                0.6f, s -> 1.0f, s -> "ember_salamander_glow"));
        java.util.Set<String> dwarfBones = new java.util.HashSet<>(SMITH_PARTS);
        dwarfBones.addAll(TRADER_PARTS);
        event.registerEntityRenderer(ModEntities.DEEPFORGE_DWARF.get(), ctx -> new SimpleGeoRenderer<>(ctx,
                new SimpleGeoModel<com.crownfall.entity.dwarf.DeepforgeDwarfEntity>("deepforge_dwarf",
                        com.crownfall.entity.dwarf.DeepforgeDwarfEntity::textureName, dwarfBones,
                        (d, bone) -> (d.getVariant() == com.crownfall.entity.dwarf.DeepforgeDwarfEntity.Variant.TRADER ? TRADER_PARTS : SMITH_PARTS).contains(bone),
                        "head", d -> !d.isHiding()),
                0.4f, d -> 1.0f, d -> d.getVariant() == com.crownfall.entity.dwarf.DeepforgeDwarfEntity.Variant.TRADER ? "deepforge_trader_glow" : null));
    }

    private static final Set<String> ACOLYTE_PARTS = Set.of("censer_chain", "censer", "plain_mask");
    private static final Set<String> PRIEST_PARTS = Set.of("crown_mask", "staff", "mantle");

    private static void registerBatch5(EntityRenderersEvent.RegisterRenderers event) {
        java.util.Set<String> cultistBones = new java.util.HashSet<>(ACOLYTE_PARTS);
        cultistBones.addAll(PRIEST_PARTS);
        event.registerEntityRenderer(ModEntities.HOLLOW_CULTIST.get(), ctx -> new SimpleGeoRenderer<>(ctx,
                new SimpleGeoModel<com.crownfall.entity.cultist.HollowCultistEntity>("hollow_cultist",
                        com.crownfall.entity.cultist.HollowCultistEntity::textureName, cultistBones,
                        (c, bone) -> (c.isPriest() ? PRIEST_PARTS : ACOLYTE_PARTS).contains(bone),
                        "head", c -> !c.isAttacking()),
                0.5f, c -> 1.0f, c -> c.isDeadOrDying() ? null : c.textureName() + "_glow"));
        event.registerEntityRenderer(ModEntities.GRAVE_HOUND.get(), ctx -> new SimpleGeoRenderer<>(ctx,
                new SimpleGeoModel<com.crownfall.entity.hound.GraveHoundEntity>("grave_hound", h -> "grave_hound", Set.of(),
                        (h, bone) -> true, "head", h -> !h.isAttacking()),
                0.7f, h -> 1.0f, h -> h.isDeadOrDying() ? null : "grave_hound_glow"));
        event.registerEntityRenderer(ModEntities.CRYPT_LANTERN.get(), ctx -> new SimpleGeoRenderer<>(ctx,
                new SimpleGeoModel<com.crownfall.entity.cryptlantern.CryptLanternEntity>("crypt_lantern", l -> "crypt_lantern", null),
                0.3f, l -> 1.0f, l -> l.isDeadOrDying() ? null : "crypt_lantern_glow"));
        event.registerEntityRenderer(ModEntities.HOLLOW_KING.get(), ctx -> new SimpleGeoRenderer<>(ctx,
                new SimpleGeoModel<com.crownfall.entity.hollowking.HollowKingEntity>("hollow_king",
                        com.crownfall.entity.hollowking.HollowKingEntity::textureName, Set.of(), (k, bone) -> true, "head",
                        k -> k.isEngaged() && k.getAction() == com.crownfall.entity.hollowking.HollowKingAction.NONE),
                1.6f, k -> 1.0f, com.crownfall.entity.hollowking.HollowKingEntity::glowTexture));
    }

    private static final Set<String> SHELLGUARD_PARTS = Set.of("shell_shield", "cutlass");
    private static final Set<String> PIKEMAN_PARTS = Set.of("pike");
    private static final Set<String> DROWNED_KING_SCENE = Set.of("bottle", "drawing");

    private static void registerBatch4(EntityRenderersEvent.RegisterRenderers event) {
        java.util.Set<String> knightBones = new java.util.HashSet<>(SHELLGUARD_PARTS);
        knightBones.addAll(PIKEMAN_PARTS);
        event.registerEntityRenderer(ModEntities.CORAL_KNIGHT.get(), ctx -> new SimpleGeoRenderer<>(ctx,
                new SimpleGeoModel<com.crownfall.entity.coralknight.CoralKnightEntity>("coral_knight",
                        com.crownfall.entity.coralknight.CoralKnightEntity::textureName, knightBones,
                        (k, bone) -> (k.getVariant() == com.crownfall.entity.coralknight.CoralKnightEntity.Variant.PIKEMAN ? PIKEMAN_PARTS : SHELLGUARD_PARTS).contains(bone),
                        "head", k -> !k.isAttacking() && !k.isBlocking()),
                0.5f, k -> 1.0f, k -> k.textureName() + "_glow"));
        event.registerEntityRenderer(ModEntities.TIDE_WRAITH.get(), ctx -> new SimpleGeoRenderer<>(ctx,
                new SimpleGeoModel<com.crownfall.entity.wraith.TideWraithEntity>("tide_wraith", w -> "tide_wraith", Set.of(),
                        (w, bone) -> true, "head", w -> !w.isAttacking()),
                0.0f, w -> 1.0f, w -> "tide_wraith_glow"));
        event.registerEntityRenderer(ModEntities.LANTERN_FISH.get(), ctx -> new SimpleGeoRenderer<>(ctx,
                new SimpleGeoModel<com.crownfall.entity.lanternfish.LanternFishEntity>("lantern_fish",
                        com.crownfall.entity.lanternfish.LanternFishEntity::textureName, null),
                0.15f, f -> 1.0f, f -> f.textureName() + "_glow"));
        event.registerEntityRenderer(ModEntities.DROWNED_KING.get(), ctx -> new SimpleGeoRenderer<>(ctx,
                new SimpleGeoModel<com.crownfall.entity.drownedking.DrownedKingEntity>("drowned_king", com.crownfall.entity.drownedking.DrownedKingEntity::textureName, DROWNED_KING_SCENE,
                        (k, bone) -> "drawing".equals(bone) == k.holdsDrawing(), "head",
                        k -> k.isEngaged() && k.getAction() == com.crownfall.entity.drownedking.DrownedKingAction.NONE),
                1.4f, k -> 1.0f, k -> "drowned_king_glow"));
    }
}

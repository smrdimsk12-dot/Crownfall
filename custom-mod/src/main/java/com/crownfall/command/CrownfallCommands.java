package com.crownfall.command;

import com.crownfall.Crownfall;
import com.crownfall.entity.lord.BanditLordEntity;
import com.crownfall.entity.paladin.FallenPaladinEntity;
import com.crownfall.registry.ModEntities;
import com.mojang.brigadier.CommandDispatcher;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.event.RegisterCommandsEvent;

import java.util.Optional;

/**
 * Playtest commands, until the builders' NBT files arrive:
 * <ul>
 *   <li>/crownfall arena bandit_lord — builds the placeholder Lord's Hall around you and spawns the
 *       Bandit Lord at the north end (docs/art/specs/bandit-fort.md).</li>
 *   <li>/crownfall arena thornmother — builds a placeholder Heartwood Glade north of you and spawns
 *       the Thornmother at its heart (no structure yet).</li>
 *   <li>/crownfall arena forgefather — builds a placeholder Great Forge north of you and spawns the
 *       Forgefather at its heart (no structure yet).</li>
 *   <li>/crownfall arena drowned_king — builds a placeholder flagship deck north of you, walled so the
 *       tide stays in, and spawns the Drowned King at its heart (no structure yet).</li>
 *   <li>/crownfall arena hollow_king — builds a placeholder King's Crypt north of you (tomb slate floor,
 *       bone-brick pillars, lit campfire braziers, a throne) and seats the Hollow King on it.</li>
 *   <li>/crownfall arena storm_paladin — builds a placeholder sky platform north of you (31 across, 7 sections
 *       split by cyan seams, lightning rods round the edge, the builders' markers) and the Storm Paladin on its
 *       north wedge. {@code /crownfall arena storm_paladin spire} places the builders' spire_top.nbt instead.</li>
 *   <li>/crownfall arena void_sovereign — places the builders' Herald's Landing (heralds_landing/landing.nbt) north
 *       of you if the mod has it, else a placeholder end-stone floor with 8 platforms, and the Void Sovereign.</li>
 *   <li>/crownfall arena hollow_emperor — places the builders' Eclipse Throne (throne_realm/eclipse_throne.nbt)
 *       north of you if the mod has it, else a placeholder throne hall with six host gates, and seats the Emperor.</li>
 *   <li>/crownfall arena witch_queen — places the builders' Bog Heart (witch_lair/bog_heart.nbt) north of you, else a
 *       placeholder bog with four clean springs and five mounds, and the Witch-Queen on her mound.</li>
 *   <li>/crownfall arena gilded_colossus [ascended] — places the builders' Colossus Court (colossus_court/court.nbt)
 *       north of you, else a placeholder court with four perches, and the Gilded Colossus (Ascended: the T7 rematch).</li>
 *   <li>/crownfall arena siege_warlord [tier] — a placeholder walled yard round you and the Siege Warlord outside
 *       its north gate (tier 1-8; default: your gate stage + 1).</li>
 *   <li>/crownfall siege start [tier] | stop — starts a Kingdom Siege on your position now (waves, then the Warlord),
 *       or calls the running one off.</li>
 *   <li>/crownfall npc &lt;elowen|ser_aldric|caedmon|pilgrim|merchant|cliff_goat&gt; [scene] — spawns the story
 *       character (or pilgrim, merchant, cliff goat) two blocks in front of you; scenes force an animation.</li>
 *   <li>/crownfall arena fallen_paladin — builds the placeholder cathedral crossing around you and
 *       spawns the Fallen Paladin before the altar (docs/art/specs/ruined-cathedral.md).</li>
 * </ul>
 */
public final class CrownfallCommands {
    public static final ResourceLocation PLACEHOLDER_HALL = ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, "bandit_fort/lords_hall_placeholder");
    /** Where you stand in the template: just inside the south door, at floor level + 1. */
    public static final BlockPos PLAYER_OFFSET = new BlockPos(15, 1, 27);
    /** The Lord's home point in the template (north part of the hall). */
    public static final BlockPos LORD_OFFSET = new BlockPos(15, 1, 8);

    public static final ResourceLocation PLACEHOLDER_CROSSING = ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, "ruined_cathedral/crossing_placeholder");
    /** Just inside the crossing's south door. */
    public static final BlockPos CROSSING_PLAYER_OFFSET = new BlockPos(17, 1, 32);
    /** The Paladin's home point: before the altar at the north end. */
    public static final BlockPos PALADIN_OFFSET = new BlockPos(17, 1, 9);

    private CrownfallCommands() {}

    public static void register(RegisterCommandsEvent event) {
        CommandDispatcher<CommandSourceStack> d = event.getDispatcher();
        d.register(Commands.literal(Crownfall.MOD_ID)
                .requires(src -> src.hasPermission(2))
                .then(Commands.literal("arena").then(Commands.literal("bandit_lord").executes(ctx -> {
                    CommandSourceStack src = ctx.getSource();
                    ServerLevel level = src.getLevel();
                    BlockPos origin = BlockPos.containing(src.getPosition()).subtract(PLAYER_OFFSET);
                    BanditLordEntity lord = buildArena(level, origin);
                    if (lord == null) {
                        src.sendFailure(Component.literal("Placeholder hall template " + PLACEHOLDER_HALL + " is missing."));
                        return 0;
                    }
                    src.sendSuccess(() -> Component.literal("Placeholder Lord's Hall built. The Bandit Lord waits at the north end."), true);
                    return 1;
                })).then(Commands.literal("fallen_paladin").executes(ctx -> {
                    CommandSourceStack src = ctx.getSource();
                    ServerLevel level = src.getLevel();
                    BlockPos origin = BlockPos.containing(src.getPosition()).subtract(CROSSING_PLAYER_OFFSET);
                    FallenPaladinEntity paladin = buildCathedral(level, origin);
                    if (paladin == null) {
                        src.sendFailure(Component.literal("Placeholder crossing template " + PLACEHOLDER_CROSSING + " is missing."));
                        return 0;
                    }
                    src.sendSuccess(() -> Component.literal("Placeholder cathedral crossing built. The Fallen Paladin kneels before the altar."), true);
                    return 1;
                })).then(Commands.literal("thornmother").executes(ctx -> {
                    CommandSourceStack src = ctx.getSource();
                    BlockPos center = BlockPos.containing(src.getPosition()).offset(0, 0, -GLADE_PLAYER_DISTANCE);
                    if (buildGlade(src.getLevel(), center) == null) {
                        src.sendFailure(Component.literal("Could not spawn the Thornmother."));
                        return 0;
                    }
                    src.sendSuccess(() -> Component.literal("Placeholder Heartwood Glade built. The Thornmother sleeps at its heart, to the north."), true);
                    return 1;
                })).then(Commands.literal("forgefather").executes(ctx -> {
                    CommandSourceStack src = ctx.getSource();
                    BlockPos center = BlockPos.containing(src.getPosition()).offset(0, 0, -GLADE_PLAYER_DISTANCE);
                    if (buildGreatForge(src.getLevel(), center) == null) {
                        src.sendFailure(Component.literal("Could not spawn the Forgefather."));
                        return 0;
                    }
                    src.sendSuccess(() -> Component.literal("Placeholder Great Forge built. The Forgefather stands at its heart, to the north."), true);
                    return 1;
                })).then(Commands.literal("drowned_king").executes(ctx -> {
                    CommandSourceStack src = ctx.getSource();
                    BlockPos center = BlockPos.containing(src.getPosition()).offset(0, 0, -GLADE_PLAYER_DISTANCE);
                    if (buildFlagship(src.getLevel(), center) == null) {
                        src.sendFailure(Component.literal("Could not spawn the Drowned King."));
                        return 0;
                    }
                    src.sendSuccess(() -> Component.literal("Placeholder flagship deck built. The Drowned King waits at its heart, to the north. Step over the rail to start."), true);
                    return 1;
                })).then(Commands.literal("hollow_king").executes(ctx -> {
                    CommandSourceStack src = ctx.getSource();
                    BlockPos center = BlockPos.containing(src.getPosition()).offset(0, 0, -GLADE_PLAYER_DISTANCE);
                    if (buildKingsCrypt(src.getLevel(), center) == null) {
                        src.sendFailure(Component.literal("Could not spawn the Hollow King."));
                        return 0;
                    }
                    src.sendSuccess(() -> Component.literal("Placeholder King's Crypt built. The Hollow King sits on his throne to the north. Bring flint and steel."), true);
                    return 1;
                })).then(Commands.literal("storm_paladin").executes(ctx -> {
                    CommandSourceStack src = ctx.getSource();
                    BlockPos center = BlockPos.containing(src.getPosition()).offset(0, 0, -(STORM_FLOOR_RADIUS + 4));
                    if (buildSkyPlatform(src.getLevel(), center) == null) {
                        src.sendFailure(Component.literal("Could not spawn the Storm Paladin."));
                        return 0;
                    }
                    src.sendSuccess(() -> Component.literal("Placeholder sky platform built to the north. The Storm Paladin waits on the far wedge. Keep moving."), true);
                    return 1;
                }).then(Commands.literal("spire").executes(ctx -> {
                    CommandSourceStack src = ctx.getSource();
                    if (placeSpireTop(src.getLevel(), BlockPos.containing(src.getPosition())) == null) {
                        src.sendFailure(Component.literal("Could not place " + SPIRE_TOP + " or find its spawn:storm_paladin marker."));
                        return 0;
                    }
                    src.sendSuccess(() -> Component.literal("The builders' spire top placed around you. The Storm Paladin waits on the north wedge."), true);
                    return 1;
                }))).then(Commands.literal("void_sovereign").executes(ctx -> {
                    CommandSourceStack src = ctx.getSource();
                    var boss = buildHeraldsLanding(src.getLevel(), BlockPos.containing(src.getPosition()));
                    if (boss == null) {
                        src.sendFailure(Component.literal("Could not spawn the Void Sovereign."));
                        return 0;
                    }
                    src.sendSuccess(() -> Component.literal("Herald's Landing built to the north. The Void Sovereign waits at the far end. Climb the platforms when the void comes."), true);
                    return 1;
                })).then(Commands.literal("hollow_emperor").executes(ctx -> {
                    CommandSourceStack src = ctx.getSource();
                    var boss = buildEclipseThrone(src.getLevel(), BlockPos.containing(src.getPosition()));
                    if (boss == null) {
                        src.sendFailure(Component.literal("Could not spawn the Hollow Emperor."));
                        return 0;
                    }
                    src.sendSuccess(() -> Component.literal("The Eclipse Throne built to the north. The Hollow Emperor sits on his throne at the far end."), true);
                    return 1;
                })).then(Commands.literal("witch_queen").executes(ctx -> {
                    CommandSourceStack src = ctx.getSource();
                    if (buildBogHeart(src.getLevel(), BlockPos.containing(src.getPosition())) == null) {
                        src.sendFailure(Component.literal("Could not spawn the Witch-Queen."));
                        return 0;
                    }
                    src.sendSuccess(() -> Component.literal("The Bog Heart built to the north. The Witch-Queen waits on her mound. Wash her hexes off in the clean springs."), true);
                    return 1;
                })).then(Commands.literal("gilded_colossus").executes(ctx -> arenaColossus(ctx.getSource(), false))
                        .then(Commands.literal("ascended").executes(ctx -> arenaColossus(ctx.getSource(), true))))
                        .then(Commands.literal("siege_warlord").executes(ctx -> arenaWarlord(ctx.getSource(), -1))
                        .then(Commands.argument("tier", com.mojang.brigadier.arguments.IntegerArgumentType.integer(1, 8))
                                .executes(ctx -> arenaWarlord(ctx.getSource(), com.mojang.brigadier.arguments.IntegerArgumentType.getInteger(ctx, "tier"))))))
                .then(Commands.literal("siege")
                        .then(Commands.literal("start").executes(ctx -> siegeStart(ctx.getSource(), -1))
                                .then(Commands.argument("tier", com.mojang.brigadier.arguments.IntegerArgumentType.integer(1, 8))
                                        .executes(ctx -> siegeStart(ctx.getSource(), com.mojang.brigadier.arguments.IntegerArgumentType.getInteger(ctx, "tier")))))
                        .then(Commands.literal("stop").executes(ctx -> {
                            CommandSourceStack src = ctx.getSource();
                            net.minecraft.server.level.ServerPlayer p = src.getPlayerOrException();
                            if (!com.crownfall.world.KingdomSiege.stop(src.getServer(), p.getUUID())) {
                                src.sendFailure(Component.literal("No siege is running on you."));
                                return 0;
                            }
                            src.sendSuccess(() -> Component.literal("Siege stopped; the raiders withdraw."), true);
                            return 1;
                        })))
                .then(Commands.literal("npc").then(Commands.argument("name", com.mojang.brigadier.arguments.StringArgumentType.word())
                        .suggests((c, b) -> net.minecraft.commands.SharedSuggestionProvider.suggest(NPC_NAMES, b))
                        .executes(ctx -> spawnNpc(ctx.getSource(), com.mojang.brigadier.arguments.StringArgumentType.getString(ctx, "name"), ""))
                        .then(Commands.argument("scene", com.mojang.brigadier.arguments.StringArgumentType.word())
                                .suggests((c, b) -> net.minecraft.commands.SharedSuggestionProvider.suggest(
                                        java.util.List.of("appear", "idle", "run_to", "hug", "wave", "fade", "embrace"), b))
                                .executes(ctx -> spawnNpc(ctx.getSource(), com.mojang.brigadier.arguments.StringArgumentType.getString(ctx, "name"),
                                        com.mojang.brigadier.arguments.StringArgumentType.getString(ctx, "scene"))))))
                .then(Commands.literal("place").then(Commands.argument("build", com.mojang.brigadier.arguments.StringArgumentType.word())
                        .suggests((ctx, b) -> net.minecraft.commands.SharedSuggestionProvider.suggest(
                                ctx.getSource().registryAccess().registryOrThrow(net.minecraft.core.registries.Registries.STRUCTURE).keySet().stream()
                                        .filter(id -> id.getNamespace().equals(Crownfall.MOD_ID)).map(ResourceLocation::getPath), b))
                        .executes(ctx -> placeBuild(ctx.getSource(), com.mojang.brigadier.arguments.StringArgumentType.getString(ctx, "build"))))));
    }

    public static final java.util.List<String> NPC_NAMES = java.util.List.of("elowen", "ser_aldric", "caedmon", "pilgrim", "merchant", "cliff_goat");

    /** /crownfall npc &lt;name&gt; [scene]: spawns a story character in front of you (for testing). Scenes run on Elowen and Caedmon. */
    private static int spawnNpc(CommandSourceStack src, String name, String scene) {
        ServerLevel level = src.getLevel();
        net.minecraft.world.entity.Mob mob = switch (name) {
            case "elowen" -> ModEntities.ELOWEN.get().create(level);
            case "ser_aldric" -> ModEntities.SER_ALDRIC.get().create(level);
            case "caedmon" -> ModEntities.CAEDMON.get().create(level);
            case "pilgrim", "merchant", "pilgrim_merchant" -> ModEntities.PILGRIM_MERCHANT.get().create(level);
            case "cliff_goat" -> ModEntities.CLIFF_GOAT.get().create(level);
            default -> null;
        };
        if (mob == null) {
            src.sendFailure(Component.literal("Unknown name " + name + ". Try: " + String.join(", ", NPC_NAMES)));
            return 0;
        }
        Vec3 at = src.getPosition().add(Vec3.directionFromRotation(0, src.getRotation().y).scale(2));
        mob.moveTo(at.x, at.y, at.z, src.getRotation().y + 180, 0);
        mob.finalizeSpawn(level, level.getCurrentDifficultyAt(BlockPos.containing(at)), MobSpawnType.COMMAND, null, null);
        if (mob instanceof com.crownfall.entity.npc.PilgrimMerchantEntity t) t.setPilgrim(name.equals("pilgrim"));
        if (mob instanceof com.crownfall.entity.npc.NpcEntity npc && !scene.isEmpty()) npc.setScene(scene, 0);
        level.addFreshEntity(mob);
        src.sendSuccess(() -> Component.literal("Spawned " + name + (scene.isEmpty() ? "" : " (scene " + scene + ")") + "."), true);
        return 1;
    }

    /** Test-places a worldgen structure (crownfall:&lt;build&gt;) at the command source, like /place structure. */
    private static int placeBuild(CommandSourceStack src, String build) {
        BlockPos at = BlockPos.containing(src.getPosition());
        net.minecraft.world.level.levelgen.structure.BoundingBox bb = com.crownfall.world.StructurePlacer.place(src.getLevel(),
                ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, build), at);
        if (bb == null) {
            src.sendFailure(Component.literal("Could not place crownfall:" + build + " here (unknown structure or it does not fit)."));
            return 0;
        }
        src.sendSuccess(() -> Component.literal("Placed crownfall:" + build + " " + bb.getXSpan() + "x" + bb.getYSpan() + "x" + bb.getZSpan()
                + " from " + bb.minX() + " " + bb.minY() + " " + bb.minZ()), true);
        return 1;
    }

    /** Places the placeholder hall with its minimum corner at origin and spawns the Lord. Public for GameTests. */
    public static BanditLordEntity buildArena(ServerLevel level, BlockPos origin) {
        Optional<StructureTemplate> template = level.getStructureManager().get(PLACEHOLDER_HALL);
        if (template.isEmpty()) return null;
        template.get().placeInWorld(level, origin, origin, com.crownfall.world.FillChestsProcessor.settingsFor(level, PLACEHOLDER_HALL), level.random, 2);
        BanditLordEntity lord = ModEntities.BANDIT_LORD.get().create(level);
        if (lord == null) return null;
        BlockPos home = origin.offset(LORD_OFFSET);
        Vec3 at = Vec3.atBottomCenterOf(home);
        lord.moveTo(at.x, at.y, at.z, 0, 0); // yaw 0 = facing south, toward the door
        lord.setHome(home);
        lord.finalizeSpawn(level, level.getCurrentDifficultyAt(home), MobSpawnType.COMMAND, null, null);
        level.addFreshEntity(lord);
        return lord;
    }

    /** Places the placeholder crossing with its minimum corner at origin and spawns the Paladin. Public for GameTests. */
    public static FallenPaladinEntity buildCathedral(ServerLevel level, BlockPos origin) {
        Optional<StructureTemplate> template = level.getStructureManager().get(PLACEHOLDER_CROSSING);
        if (template.isEmpty()) return null;
        template.get().placeInWorld(level, origin, origin, com.crownfall.world.FillChestsProcessor.settingsFor(level, PLACEHOLDER_CROSSING), level.random, 2);
        FallenPaladinEntity paladin = ModEntities.FALLEN_PALADIN.get().create(level);
        if (paladin == null) return null;
        BlockPos home = origin.offset(PALADIN_OFFSET);
        Vec3 at = Vec3.atBottomCenterOf(home);
        paladin.moveTo(at.x, at.y, at.z, 0, 0); // facing south, toward the door
        paladin.setHome(home);
        paladin.finalizeSpawn(level, level.getCurrentDifficultyAt(home), MobSpawnType.COMMAND, null, null);
        level.addFreshEntity(paladin);
        return paladin;
    }

    /** The player stands this far south of the glade's heart. */
    public static final int GLADE_PLAYER_DISTANCE = 14;
    public static final int GLADE_RADIUS = 20;

    /**
     * A code-built stand-in for the Heartwood Glade (no structure yet): a mossy clearing of radius 20,
     * ringed by ancientwood trunks, with the Thornmother rooted at its heart. Public for GameTests.
     */
    public static com.crownfall.entity.thornmother.ThornmotherEntity buildGlade(ServerLevel level, BlockPos center) {
        net.minecraft.world.level.block.state.BlockState grass = net.minecraft.world.level.block.Blocks.GRASS_BLOCK.defaultBlockState();
        net.minecraft.world.level.block.state.BlockState moss = com.crownfall.registry.VerdantBlocks.GLOWCAP_MOSS.get().defaultBlockState();
        net.minecraft.world.level.block.state.BlockState log = com.crownfall.registry.VerdantBlocks.ANCIENTWOOD_LOG.get().defaultBlockState();
        net.minecraft.world.level.block.state.BlockState leaves = com.crownfall.registry.VerdantBlocks.ANCIENTWOOD_LEAVES.get().defaultBlockState()
                .setValue(net.minecraft.world.level.block.LeavesBlock.PERSISTENT, true);
        net.minecraft.world.level.block.state.BlockState air = net.minecraft.world.level.block.Blocks.AIR.defaultBlockState();
        int r = GLADE_RADIUS + 2;
        for (int dx = -r; dx <= r; dx++) {
            for (int dz = -r; dz <= r; dz++) {
                double d = Math.sqrt(dx * dx + dz * dz);
                if (d > r + 0.5) continue;
                BlockPos floor = center.offset(dx, -1, dz);
                boolean mossy = (Math.floorMod(dx * 7 + dz * 13, 11) == 0) || d < 3;
                level.setBlock(floor, mossy ? moss : grass, 2);
                level.setBlock(floor.below(), net.minecraft.world.level.block.Blocks.DIRT.defaultBlockState(), 2);
                for (int y = 0; y < 14; y++) level.setBlock(center.offset(dx, y, dz), air, 2);
            }
        }
        // A ring of old trunks with a little canopy: the edge of the glade.
        for (int i = 0; i < 18; i++) {
            if (i == 13 || i == 14) continue; // a gap to the south, where the player walks in
            double ang = i * Math.PI * 2 / 18;
            BlockPos base = center.offset((int) Math.round(Math.sin(ang) * (GLADE_RADIUS + 1)), 0, (int) Math.round(-Math.cos(ang) * (GLADE_RADIUS + 1)));
            for (int y = 0; y < 9; y++) level.setBlock(base.above(y), log, 2);
            for (int lx = -2; lx <= 2; lx++) for (int lz = -2; lz <= 2; lz++) for (int ly = 8; ly <= 10; ly++) {
                if (Math.abs(lx) + Math.abs(lz) + (ly - 8) > 3) continue;
                BlockPos p = base.offset(lx, ly, lz);
                if (level.getBlockState(p).isAir()) level.setBlock(p, leaves, 2);
            }
        }
        com.crownfall.entity.thornmother.ThornmotherEntity mother = ModEntities.THORNMOTHER.get().create(level);
        if (mother == null) return null;
        Vec3 at = Vec3.atBottomCenterOf(center);
        mother.moveTo(at.x, at.y, at.z, 0, 0); // yaw 0 = facing south, toward the way in
        mother.setHome(center);
        mother.finalizeSpawn(level, level.getCurrentDifficultyAt(center), MobSpawnType.COMMAND, null, null);
        level.addFreshEntity(mother);
        return mother;
    }

    /**
     * A code-built stand-in for the Great Forge (no structure yet): a basalt floor of radius 20 with
     * bronze-trimmed channel lines, ringed by basalt pillars, with the Forgefather at its heart. The lava
     * lines from his slams are drawn by the boss itself, so the floor holds no real lava. Public for GameTests.
     */
    public static com.crownfall.entity.forgefather.ForgefatherEntity buildGreatForge(ServerLevel level, BlockPos center) {
        net.minecraft.world.level.block.state.BlockState floor = com.crownfall.registry.EmberforgeBlocks.POLISHED_BASALT_FLOOR.get().defaultBlockState();
        net.minecraft.world.level.block.state.BlockState channel = com.crownfall.registry.EmberforgeBlocks.BRONZE_TRIM.get().defaultBlockState();
        net.minecraft.world.level.block.state.BlockState pillar = com.crownfall.registry.EmberforgeBlocks.BASALT_PILLAR.get().defaultBlockState();
        net.minecraft.world.level.block.state.BlockState air = net.minecraft.world.level.block.Blocks.AIR.defaultBlockState();
        int r = GLADE_RADIUS + 2;
        for (int dx = -r; dx <= r; dx++) {
            for (int dz = -r; dz <= r; dz++) {
                double d = Math.sqrt(dx * dx + dz * dz);
                if (d > r + 0.5) continue;
                boolean line = d > 3 && (dx == 0 || dz == 0 || Math.abs(dx) == Math.abs(dz));
                level.setBlock(center.offset(dx, -1, dz), line ? channel : floor, 2);
                level.setBlock(center.offset(dx, -2, dz), net.minecraft.world.level.block.Blocks.BASALT.defaultBlockState(), 2);
                for (int y = 0; y < 14; y++) level.setBlock(center.offset(dx, y, dz), air, 2);
            }
        }
        for (int i = 0; i < 16; i++) {
            if (i == 7 || i == 8 || i == 9) continue; // a gap to the south, where the player walks in
            double ang = i * Math.PI * 2 / 16;
            BlockPos base = center.offset((int) Math.round(Math.sin(ang) * (GLADE_RADIUS + 1)), 0, (int) Math.round(-Math.cos(ang) * (GLADE_RADIUS + 1)));
            for (int y = 0; y < 10; y++) level.setBlock(base.above(y), pillar, 2);
        }
        com.crownfall.entity.forgefather.ForgefatherEntity boss = ModEntities.FORGEFATHER.get().create(level);
        if (boss == null) return null;
        Vec3 at = Vec3.atBottomCenterOf(center);
        boss.moveTo(at.x, at.y, at.z, 0, 0); // yaw 0 = facing south, toward the way in
        boss.setHome(center);
        boss.finalizeSpawn(level, level.getCurrentDifficultyAt(center), MobSpawnType.COMMAND, null, null);
        level.addFreshEntity(boss);
        return boss;
    }

    /**
     * A code-built stand-in for the Drowned King's sunken flagship (no structure yet): a round deck of
     * drowned marble tiles with a plank cross for the masts, a one-block marble rail all round (it keeps
     * his tide in; step over it to enter) and coral-stone posts. Public for GameTests.
     */
    public static com.crownfall.entity.drownedking.DrownedKingEntity buildFlagship(ServerLevel level, BlockPos center) {
        net.minecraft.world.level.block.state.BlockState deck = com.crownfall.registry.SunkenBlocks.DROWNED_MARBLE_TILES.get().defaultBlockState();
        net.minecraft.world.level.block.state.BlockState planks = net.minecraft.world.level.block.Blocks.SPRUCE_PLANKS.defaultBlockState();
        net.minecraft.world.level.block.state.BlockState rail = com.crownfall.registry.SunkenBlocks.DROWNED_MARBLE_BRICKS.get().defaultBlockState();
        net.minecraft.world.level.block.state.BlockState post = com.crownfall.registry.SunkenBlocks.DROWNED_MARBLE_PILLAR.get().defaultBlockState();
        net.minecraft.world.level.block.state.BlockState air = net.minecraft.world.level.block.Blocks.AIR.defaultBlockState();
        int r = com.crownfall.config.CrownfallConfig.COMMON.drownedKingArenaRadius.get();
        int outer = r + 2;
        for (int dx = -outer; dx <= outer; dx++) {
            for (int dz = -outer; dz <= outer; dz++) {
                double d = Math.sqrt(dx * dx + dz * dz);
                if (d > outer + 0.5) continue;
                boolean cross = Math.abs(dx) <= 1 || Math.abs(dz) <= 1;
                level.setBlock(center.offset(dx, -1, dz), cross ? planks : deck, 2);
                level.setBlock(center.offset(dx, -2, dz), rail, 2);
                for (int y = 0; y < 12; y++) level.setBlock(center.offset(dx, y, dz), air, 2);
                if (d > r + 0.5) level.setBlock(center.offset(dx, 0, dz), rail, 2); // the rail ring holds the flood
            }
        }
        for (int i = 0; i < 12; i++) {
            double ang = i * Math.PI * 2 / 12;
            BlockPos base = center.offset((int) Math.round(Math.sin(ang) * (r + 2)), 1, (int) Math.round(-Math.cos(ang) * (r + 2)));
            for (int y = 0; y < 4; y++) level.setBlock(base.above(y), post, 2);
        }
        com.crownfall.entity.drownedking.DrownedKingEntity boss = ModEntities.DROWNED_KING.get().create(level);
        if (boss == null) return null;
        Vec3 at = Vec3.atBottomCenterOf(center);
        boss.moveTo(at.x, at.y, at.z, 0, 0); // yaw 0 = facing south, toward the way in
        boss.setHome(center);
        boss.finalizeSpawn(level, level.getCurrentDifficultyAt(center), MobSpawnType.COMMAND, null, null);
        level.addFreshEntity(boss);
        return boss;
    }

    /**
     * A code-built stand-in for the King's Crypt (no structure yet): a round tomb-slate floor, a ring of
     * bone-brick pillars, eight lit campfires on slate plinths (his braziers: he douses them, players relight
     * them) and a bone-brick throne at the north end where he sits. Public for GameTests.
     */
    public static com.crownfall.entity.hollowking.HollowKingEntity buildKingsCrypt(ServerLevel level, BlockPos center) {
        net.minecraft.world.level.block.state.BlockState floor = com.crownfall.registry.NecropolisBlocks.POLISHED_TOMB_SLATE.get().defaultBlockState();
        net.minecraft.world.level.block.state.BlockState tiles = com.crownfall.registry.NecropolisBlocks.TOMB_SLATE_TILES.get().defaultBlockState();
        net.minecraft.world.level.block.state.BlockState pillar = com.crownfall.registry.NecropolisBlocks.BONE_BRICK_PILLAR.get().defaultBlockState();
        net.minecraft.world.level.block.state.BlockState bone = com.crownfall.registry.NecropolisBlocks.BONE_BRICK.get().defaultBlockState();
        net.minecraft.world.level.block.state.BlockState plinth = com.crownfall.registry.NecropolisBlocks.CHISELED_TOMB_SLATE.get().defaultBlockState();
        net.minecraft.world.level.block.state.BlockState fire = net.minecraft.world.level.block.Blocks.CAMPFIRE.defaultBlockState();
        net.minecraft.world.level.block.state.BlockState air = net.minecraft.world.level.block.Blocks.AIR.defaultBlockState();
        int r = com.crownfall.config.CrownfallConfig.COMMON.hollowKingArenaRadius.get();
        int outer = r + 2;
        for (int dx = -outer; dx <= outer; dx++) {
            for (int dz = -outer; dz <= outer; dz++) {
                double d = Math.sqrt(dx * dx + dz * dz);
                if (d > outer + 0.5) continue;
                level.setBlock(center.offset(dx, -1, dz), (dx + dz) % 4 == 0 ? tiles : floor, 2);
                level.setBlock(center.offset(dx, -2, dz), tiles, 2);
                for (int y = 0; y < 12; y++) level.setBlock(center.offset(dx, y, dz), air, 2);
            }
        }
        for (int i = 0; i < 16; i++) {
            if (i == 7 || i == 8 || i == 9) continue; // the way in, to the south
            double ang = i * Math.PI * 2 / 16;
            BlockPos base = center.offset((int) Math.round(Math.sin(ang) * (r + 1)), 0, (int) Math.round(-Math.cos(ang) * (r + 1)));
            for (int y = 0; y < 8; y++) level.setBlock(base.above(y), pillar, 2);
        }
        for (int i = 0; i < 8; i++) {
            double ang = (i + 0.5) * Math.PI * 2 / 8;
            BlockPos base = center.offset((int) Math.round(Math.sin(ang) * (r - 6)), 0, (int) Math.round(-Math.cos(ang) * (r - 6)));
            level.setBlock(base, plinth, 2);
            level.setBlock(base.above(), fire, 3);
        }
        // The throne behind his seat: a bone-brick back and arms.
        for (int dx = -2; dx <= 2; dx++) {
            for (int y = 0; y < 5; y++) level.setBlock(center.offset(dx, y, -3), bone, 2);
        }
        for (int dz = -2; dz <= 0; dz++) {
            level.setBlock(center.offset(-2, 0, dz), bone, 2);
            level.setBlock(center.offset(2, 0, dz), bone, 2);
        }
        com.crownfall.entity.hollowking.HollowKingEntity boss = ModEntities.HOLLOW_KING.get().create(level);
        if (boss == null) return null;
        Vec3 at = Vec3.atBottomCenterOf(center);
        boss.moveTo(at.x, at.y, at.z, 0, 0); // yaw 0 = facing south, toward the way in
        boss.setHome(center);
        boss.finalizeSpawn(level, level.getCurrentDifficultyAt(center), MobSpawnType.COMMAND, null, null);
        level.addFreshEntity(boss);
        return boss;
    }

    // ---------------------------------------------------------------- the Storm Paladin

    /** Spec 72: the fight floor is 31 across. */
    public static final int STORM_FLOOR_RADIUS = 15;
    public static final ResourceLocation SPIRE_TOP = ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, "storm_citadel/spire_top");

    /**
     * A code-built stand-in for the Storm Citadel's spire top (storm-citadel.md §5 D): a flat round floor 31
     * across (sky marble stand-ins: calcite and quartz bricks), split into a round centre and six wedges by
     * seams of cyan glazed terracotta, a rim with a broken parapet, six lightning rods on quartz posts, and
     * the same Data-mode markers the builders place (platform:1-7 under the floor, arena:center,
     * spawn:storm_paladin on the north wedge, arena:door in the south gap). The ground below is cleared so the
     * gaps open onto a drop. Public for GameTests.
     */
    public static com.crownfall.entity.stormpaladin.StormPaladinEntity buildSkyPlatform(ServerLevel level, BlockPos center) {
        net.minecraft.world.level.block.state.BlockState marble = net.minecraft.world.level.block.Blocks.CALCITE.defaultBlockState();
        net.minecraft.world.level.block.state.BlockState bricks = net.minecraft.world.level.block.Blocks.QUARTZ_BRICKS.defaultBlockState();
        net.minecraft.world.level.block.state.BlockState seam = com.crownfall.entity.stormpaladin.StormArena.SEAM.defaultBlockState();
        net.minecraft.world.level.block.state.BlockState wall = net.minecraft.world.level.block.Blocks.DIORITE_WALL.defaultBlockState();
        net.minecraft.world.level.block.state.BlockState post = net.minecraft.world.level.block.Blocks.QUARTZ_PILLAR.defaultBlockState();
        net.minecraft.world.level.block.state.BlockState rod = net.minecraft.world.level.block.Blocks.LIGHTNING_ROD.defaultBlockState();
        net.minecraft.world.level.block.state.BlockState air = net.minecraft.world.level.block.Blocks.AIR.defaultBlockState();
        int r = STORM_FLOOR_RADIUS;
        for (int dx = -r - 3; dx <= r + 3; dx++) {
            for (int dz = -r - 3; dz <= r + 3; dz++) {
                double d = Math.sqrt(dx * dx + dz * dz);
                if (d > r + 2.5) continue;
                for (int y = -6; y <= 12; y++) level.setBlock(center.offset(dx, y, dz), air, 2);
                if (d <= r + 0.5) {
                    level.setBlock(center.offset(dx, -1, dz), isSeam(dx, dz) ? seam : ((dx + dz) % 2 == 0 ? marble : bricks), 2);
                    level.setBlock(center.offset(dx, -2, dz), marble, 2);
                } else {
                    level.setBlock(center.offset(dx, -1, dz), bricks, 2);
                    level.setBlock(center.offset(dx, -2, dz), bricks, 2);
                    boolean door = dz > 0 && Math.abs(dx) <= 1;
                    boolean broken = Math.floorMod(dx * 7 + dz * 3, 11) == 0;
                    if (d > r + 1.5 && !door && !broken) level.setBlock(center.offset(dx, 0, dz), wall, 3);
                }
            }
        }
        // Lightning rods on posts round the edge, one by each seam.
        for (int k = 0; k < 6; k++) {
            double a = Math.toRadians(30 + 60 * k);
            BlockPos base = center.offset((int) Math.round(Math.sin(a) * (r + 2)), 0, (int) Math.round(-Math.cos(a) * (r + 2)));
            for (int y = 0; y < 5; y++) level.setBlock(base.above(y), post, 2);
            level.setBlock(base.above(5), rod, 3);
        }
        // The builders' markers.
        placeMarker(level, center.below(2), "platform:1");
        for (int k = 0; k < 6; k++) {
            double a = Math.toRadians(60 * k);
            placeMarker(level, center.offset((int) Math.round(Math.sin(a) * 10), -2, (int) Math.round(-Math.cos(a) * 10)), "platform:" + (k + 2));
        }
        placeMarker(level, center, com.crownfall.entity.stormpaladin.StormArena.CENTER);
        BlockPos spawn = center.offset(0, 0, -10);
        placeMarker(level, spawn, com.crownfall.entity.stormpaladin.StormArena.SPAWN);
        placeMarker(level, center.offset(0, 0, r + 2), com.crownfall.entity.stormpaladin.StormArena.DOOR);
        return spawnStormPaladin(level, spawn, center);
    }

    /** True for a seam column: the ring round the centre section and six spokes between the wedges. */
    static boolean isSeam(int dx, int dz) {
        double d = Math.sqrt(dx * dx + dz * dz);
        if (d <= 4.5) return false;
        if (d <= 5.5) return true;
        double phi = Math.atan2(dx, -dz);
        for (int k = 0; k < 6; k++) {
            double s = Math.toRadians(30 + 60 * k);
            if (Math.cos(phi - s) > 0 && d * Math.abs(Math.sin(phi - s)) < 0.5) return true;
        }
        return false;
    }

    /** A Data-mode structure block with a marker name, as the builders place them. */
    public static void placeMarker(ServerLevel level, BlockPos pos, String name) {
        level.setBlock(pos, net.minecraft.world.level.block.Blocks.STRUCTURE_BLOCK.defaultBlockState()
                .setValue(net.minecraft.world.level.block.StructureBlock.MODE, net.minecraft.world.level.block.state.properties.StructureMode.DATA), 2);
        if (level.getBlockEntity(pos) instanceof net.minecraft.world.level.block.entity.StructureBlockEntity be) {
            be.setMode(net.minecraft.world.level.block.state.properties.StructureMode.DATA);
            be.setMetaData(name);
            be.setChanged();
        }
    }

    /** Places the builders' spire top with its arena:door just south of you and spawns her on spawn:storm_paladin. */
    public static com.crownfall.entity.stormpaladin.StormPaladinEntity placeSpireTop(ServerLevel level, BlockPos player) {
        Optional<StructureTemplate> template = level.getStructureManager().get(SPIRE_TOP);
        if (template.isEmpty()) return null;
        BlockPos origin = player.offset(-18, -19, -33);
        template.get().placeInWorld(level, origin, origin, com.crownfall.world.FillChestsProcessor.settingsFor(level, SPIRE_TOP), level.random, 2);
        BlockPos center = null, spawn = null;
        for (var m : com.crownfall.entity.stormpaladin.StormArena.findMarkers(level, origin.offset(18, 19, 18), 22, 6, 6)) {
            if (m.name().equals(com.crownfall.entity.stormpaladin.StormArena.CENTER)) center = m.pos();
            if (m.name().equals(com.crownfall.entity.stormpaladin.StormArena.SPAWN)) spawn = m.pos();
        }
        if (spawn == null) return null;
        return spawnStormPaladin(level, spawn, center != null ? center : spawn);
    }

    private static com.crownfall.entity.stormpaladin.StormPaladinEntity spawnStormPaladin(ServerLevel level, BlockPos spawn, BlockPos center) {
        com.crownfall.entity.stormpaladin.StormPaladinEntity boss = ModEntities.STORM_PALADIN.get().create(level);
        if (boss == null) return null;
        Vec3 at = Vec3.atBottomCenterOf(spawn);
        boss.moveTo(at.x, at.y, at.z, 0, 0); // yaw 0 = facing south, toward the way in
        boss.setHome(center);
        boss.finalizeSpawn(level, level.getCurrentDifficultyAt(center), MobSpawnType.COMMAND, null, null);
        level.addFreshEntity(boss);
        boss.scanArena(); // reads (and clears) the markers now, so none of them show
        return boss;
    }

    // ---------------------------------------------------------------- the endgame bosses

    public static final ResourceLocation HERALDS_LANDING = ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, "heralds_landing/landing");
    public static final ResourceLocation ECLIPSE_THRONE = ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, "throne_realm/eclipse_throne");
    public static final int ENDGAME_ARENA_RADIUS = 20;

    /** The builders' markers in a placed template, by name (numbered ones sorted), cleared so none shows. */
    private static java.util.Map<String, java.util.List<BlockPos>> takeMarkers(ServerLevel level, BlockPos center, int radius) {
        java.util.Map<String, java.util.List<BlockPos>> out = new java.util.HashMap<>();
        java.util.List<com.crownfall.entity.stormpaladin.StormArena.Marker> markers =
                new java.util.ArrayList<>(com.crownfall.entity.stormpaladin.StormArena.findMarkers(level, center, radius, 16, 24));
        markers.sort(java.util.Comparator.comparingInt(m -> {
            int c = m.name().lastIndexOf(':');
            try {
                return c < 0 ? 0 : Integer.parseInt(m.name().substring(c + 1).trim());
            } catch (NumberFormatException e) {
                return 0;
            }
        }));
        for (var m : markers) {
            String name = m.name();
            int c = name.lastIndexOf(':');
            if (c > 0 && name.substring(c + 1).trim().matches("\\d+")) name = name.substring(0, c);
            out.computeIfAbsent(name, k -> new java.util.ArrayList<>()).add(m.pos());
            net.minecraft.world.level.block.state.BlockState fill = net.minecraft.world.level.block.Blocks.AIR.defaultBlockState();
            if (!level.getBlockState(m.pos().above()).isAir()) {
                for (BlockPos n : new BlockPos[]{m.pos().north(), m.pos().south(), m.pos().east(), m.pos().west()}) {
                    var st = level.getBlockState(n);
                    if (!st.isAir() && !st.is(net.minecraft.world.level.block.Blocks.STRUCTURE_BLOCK) && st.isCollisionShapeFullBlock(level, n)) {
                        fill = st;
                        break;
                    }
                }
            }
            level.setBlock(m.pos(), fill, 3);
        }
        return out;
    }

    private static BlockPos first(java.util.Map<String, java.util.List<BlockPos>> m, String name, BlockPos fallback) {
        var l = m.get(name);
        return l == null || l.isEmpty() ? fallback : l.get(0);
    }

    /**
     * Herald's Landing: the builders' landing.nbt (arena:door just north of you) if the mod has it, else a
     * code-built stand-in: a round end-stone floor of radius 20 north of you, eight purpur platforms 4 up round
     * the edge (the platforms echo), four echo points round the middle and end-rod lamps. Public for GameTests.
     */
    public static com.crownfall.entity.voidsovereign.VoidSovereignEntity buildHeraldsLanding(ServerLevel level, BlockPos player) {
        Optional<StructureTemplate> template = level.getStructureManager().get(HERALDS_LANDING);
        if (template.isPresent()) {
            BlockPos origin = player.offset(-23, -9, -45);
            template.get().placeInWorld(level, origin, origin, com.crownfall.world.FillChestsProcessor.settingsFor(level, HERALDS_LANDING), level.random, 2);
            var m = takeMarkers(level, origin.offset(23, 9, 23), 26);
            BlockPos center = first(m, "arena:center", origin.offset(23, 9, 23));
            BlockPos spawn = first(m, "spawn:void_sovereign", center.offset(0, 0, -14));
            return spawnVoidSovereign(level, spawn, center, m.getOrDefault("spawn:echo", java.util.List.of()),
                    m.getOrDefault("platform", java.util.List.of()), m.getOrDefault("light:lamp", java.util.List.of()));
        }
        int r = ENDGAME_ARENA_RADIUS;
        BlockPos center = player.offset(0, 0, -(r + 4));
        var floor = net.minecraft.world.level.block.Blocks.END_STONE_BRICKS.defaultBlockState();
        var under = net.minecraft.world.level.block.Blocks.END_STONE.defaultBlockState();
        var purpur = net.minecraft.world.level.block.Blocks.PURPUR_BLOCK.defaultBlockState();
        var pillar = net.minecraft.world.level.block.Blocks.PURPUR_PILLAR.defaultBlockState();
        var rod = net.minecraft.world.level.block.Blocks.END_ROD.defaultBlockState();
        var air = net.minecraft.world.level.block.Blocks.AIR.defaultBlockState();
        for (int dx = -r - 2; dx <= r + 2; dx++) {
            for (int dz = -r - 2; dz <= r + 2; dz++) {
                double d = Math.sqrt(dx * dx + dz * dz);
                if (d > r + 1.5) continue;
                for (int y = 0; y <= 14; y++) level.setBlock(center.offset(dx, y, dz), air, 2);
                level.setBlock(center.offset(dx, -1, dz), (dx * dx + dz * dz) % 7 == 0 ? purpur : floor, 2);
                level.setBlock(center.offset(dx, -2, dz), under, 2);
            }
        }
        java.util.List<BlockPos> platforms = new java.util.ArrayList<>();
        for (int k = 0; k < 8; k++) {
            double a = Math.toRadians(22.5 + 45 * k);
            BlockPos base = center.offset((int) Math.round(Math.sin(a) * (r - 3)), 0, (int) Math.round(-Math.cos(a) * (r - 3)));
            for (int px = -1; px <= 1; px++) for (int pz = -1; pz <= 1; pz++) for (int y = 0; y < 4; y++) {
                level.setBlock(base.offset(px, y, pz), y == 3 ? purpur : pillar, 2);
            }
            platforms.add(base.above(4));
        }
        java.util.List<BlockPos> lamps = new java.util.ArrayList<>();
        for (int k = 0; k < 8; k++) {
            double a = Math.toRadians(45 * k);
            BlockPos base = center.offset((int) Math.round(Math.sin(a) * (r - 7)), 0, (int) Math.round(-Math.cos(a) * (r - 7)));
            level.setBlock(base, pillar, 2);
            level.setBlock(base.above(), rod, 3);
            lamps.add(base.above());
        }
        java.util.List<BlockPos> echoes = new java.util.ArrayList<>();
        for (int k = 0; k < 4; k++) {
            double a = Math.toRadians(45 + 90 * k);
            echoes.add(center.offset((int) Math.round(Math.sin(a) * 5.5), 0, (int) Math.round(-Math.cos(a) * 5.5)));
        }
        return spawnVoidSovereign(level, center.offset(0, 0, -12), center, echoes, platforms, lamps);
    }

    private static com.crownfall.entity.voidsovereign.VoidSovereignEntity spawnVoidSovereign(ServerLevel level, BlockPos spawn, BlockPos center,
            java.util.List<BlockPos> echoes, java.util.List<BlockPos> platforms, java.util.List<BlockPos> lamps) {
        var boss = ModEntities.VOID_SOVEREIGN.get().create(level);
        if (boss == null) return null;
        Vec3 at = Vec3.atBottomCenterOf(spawn);
        boss.moveTo(at.x, at.y, at.z, 0, 0); // facing south, toward the way in
        boss.setHome(spawn);
        boss.setArenaPoints(center, echoes, platforms, lamps);
        boss.finalizeSpawn(level, level.getCurrentDifficultyAt(spawn), MobSpawnType.COMMAND, null, null);
        level.addFreshEntity(boss);
        return boss;
    }

    /**
     * The Eclipse Throne: the builders' eclipse_throne.nbt (arena:door just north of you) if the mod has it,
     * else a code-built stand-in: a round blackstone hall of radius 20 north of you, gilded rings, six host gates
     * (crying obsidian arches) round the wall, soul braziers, and a gold throne at the north end where the
     * Emperor sits. Public for GameTests.
     */
    public static com.crownfall.entity.emperor.HollowEmperorEntity buildEclipseThrone(ServerLevel level, BlockPos player) {
        Optional<StructureTemplate> template = level.getStructureManager().get(ECLIPSE_THRONE);
        if (template.isPresent()) {
            BlockPos origin = player.offset(-23, -3, -47);
            template.get().placeInWorld(level, origin, origin, com.crownfall.world.FillChestsProcessor.settingsFor(level, ECLIPSE_THRONE), level.random, 2);
            var m = takeMarkers(level, origin.offset(23, 3, 23), 26);
            BlockPos center = first(m, "arena:center", origin.offset(23, 3, 23));
            BlockPos spawn = first(m, "spawn:hollow_emperor", center.offset(0, 3, -17));
            return spawnHollowEmperor(level, spawn, center, m.getOrDefault("host_gate", java.util.List.of()));
        }
        int r = ENDGAME_ARENA_RADIUS;
        BlockPos center = player.offset(0, 0, -(r + 3));
        var floor = net.minecraft.world.level.block.Blocks.POLISHED_BLACKSTONE_BRICKS.defaultBlockState();
        var gilded = net.minecraft.world.level.block.Blocks.GILDED_BLACKSTONE.defaultBlockState();
        var wall = net.minecraft.world.level.block.Blocks.BLACKSTONE.defaultBlockState();
        var arch = net.minecraft.world.level.block.Blocks.CRYING_OBSIDIAN.defaultBlockState();
        var gold = net.minecraft.world.level.block.Blocks.GOLD_BLOCK.defaultBlockState();
        var fire = net.minecraft.world.level.block.Blocks.SOUL_CAMPFIRE.defaultBlockState();
        var air = net.minecraft.world.level.block.Blocks.AIR.defaultBlockState();
        for (int dx = -r - 2; dx <= r + 2; dx++) {
            for (int dz = -r - 2; dz <= r + 2; dz++) {
                double d = Math.sqrt(dx * dx + dz * dz);
                if (d > r + 2.5) continue;
                for (int y = 0; y <= 14; y++) level.setBlock(center.offset(dx, y, dz), air, 2);
                boolean ring = Math.abs(d - 8) < 0.5 || Math.abs(d - 15) < 0.5;
                level.setBlock(center.offset(dx, -1, dz), ring ? gilded : floor, 2);
                level.setBlock(center.offset(dx, -2, dz), wall, 2);
                boolean door = dz > 0 && Math.abs(dx) <= 1;
                if (d > r + 1.5 && !door) for (int y = 0; y < 6; y++) level.setBlock(center.offset(dx, y, dz), wall, 2);
            }
        }
        java.util.List<BlockPos> gates = new java.util.ArrayList<>();
        for (int k = 0; k < 6; k++) {
            double a = Math.toRadians(30 + 60 * k);
            double sx = Math.sin(a), sz = -Math.cos(a);
            for (int w = -2; w <= 2; w++) {
                BlockPos col = center.offset((int) Math.round(sx * (r + 2) + Math.cos(a) * w), 0, (int) Math.round(sz * (r + 2) + Math.sin(a) * w));
                for (int y = 0; y < 5; y++) level.setBlock(col.above(y), Math.abs(w) == 2 || y == 4 ? arch : air, 2);
            }
            gates.add(center.offset((int) Math.round(sx * (r - 1)), 0, (int) Math.round(sz * (r - 1))));
        }
        for (int k = 0; k < 8; k++) {
            double a = Math.toRadians(22.5 + 45 * k);
            BlockPos base = center.offset((int) Math.round(Math.sin(a) * (r - 6)), 0, (int) Math.round(-Math.cos(a) * (r - 6)));
            level.setBlock(base, gilded, 2);
            level.setBlock(base.above(), fire, 3);
        }
        BlockPos throne = center.offset(0, 0, -17);
        for (int dx = -2; dx <= 2; dx++) for (int y = 0; y < 7; y++) level.setBlock(throne.offset(dx, y, -2), y == 6 && dx % 2 == 0 ? gold : gilded, 2);
        for (int dz = -1; dz <= 0; dz++) {
            level.setBlock(throne.offset(-2, 0, dz), gold, 2);
            level.setBlock(throne.offset(2, 0, dz), gold, 2);
        }
        return spawnHollowEmperor(level, throne, center, gates);
    }

    private static com.crownfall.entity.emperor.HollowEmperorEntity spawnHollowEmperor(ServerLevel level, BlockPos spawn, BlockPos center,
                                                                                       java.util.List<BlockPos> gates) {
        var boss = ModEntities.HOLLOW_EMPEROR.get().create(level);
        if (boss == null) return null;
        Vec3 at = Vec3.atBottomCenterOf(spawn);
        boss.moveTo(at.x, at.y, at.z, 0, 0); // seated, facing south down the hall
        boss.setHome(spawn);
        boss.setArenaPoints(center, gates);
        boss.finalizeSpawn(level, level.getCurrentDifficultyAt(spawn), MobSpawnType.COMMAND, null, null);
        level.addFreshEntity(boss);
        return boss;
    }

    // ---------------------------------------------------------------- the optional bosses

    public static final ResourceLocation BOG_HEART = ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, "witch_lair/bog_heart");
    public static final ResourceLocation COLOSSUS_COURT = ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, "colossus_court/court");

    private static int arenaColossus(CommandSourceStack src, boolean ascended) {
        if (buildColossusCourt(src.getLevel(), BlockPos.containing(src.getPosition()), ascended) == null) {
            src.sendFailure(Component.literal("Could not spawn the Gilded Colossus."));
            return 0;
        }
        src.sendSuccess(() -> Component.literal("The Colossus Court built to the north" + (ascended ? " (Ascended)" : "")
                + ". Strike the glowing skyglass; the perches reach its shoulder."), true);
        return 1;
    }

    private static int arenaWarlord(CommandSourceStack src, int tier) throws com.mojang.brigadier.exceptions.CommandSyntaxException {
        net.minecraft.server.level.ServerPlayer p = src.getPlayerOrException();
        int t = tier > 0 ? tier : com.crownfall.world.KingdomSiege.tierFor(p);
        if (buildSiegeYard(src.getLevel(), BlockPos.containing(src.getPosition()), t) == null) {
            src.sendFailure(Component.literal("Could not spawn the Siege Warlord."));
            return 0;
        }
        src.sendSuccess(() -> Component.literal("A walled yard built round you. The Siege Warlord (tier " + t + ") waits outside the north gate."), true);
        return 1;
    }

    private static int siegeStart(CommandSourceStack src, int tier) throws com.mojang.brigadier.exceptions.CommandSyntaxException {
        net.minecraft.server.level.ServerPlayer p = src.getPlayerOrException();
        int t = tier > 0 ? tier : com.crownfall.world.KingdomSiege.tierFor(p);
        if (com.crownfall.world.KingdomSiege.start(p, p.blockPosition(), t) == null) {
            src.sendFailure(Component.literal("No siege: one is already running on you, or the world is on Peaceful."));
            return 0;
        }
        src.sendSuccess(() -> Component.literal("Kingdom Siege (tier " + t + ") started on your position."), true);
        return 1;
    }

    /**
     * The Bog Heart: the builders' bog_heart.nbt (arena:door just north of you) if the mod has it, else a code-built
     * stand-in: a round mud floor of radius 20 north of you, four clean spring pools round the edge, five mud
     * mounds (one in the middle where she starts) and four hag-spirit points. Public for GameTests.
     */
    public static com.crownfall.entity.witchqueen.WitchQueenEntity buildBogHeart(ServerLevel level, BlockPos player) {
        Optional<StructureTemplate> template = level.getStructureManager().get(BOG_HEART);
        if (template.isPresent()) {
            BlockPos origin = player.offset(-22, -5, -46);
            template.get().placeInWorld(level, origin, origin, com.crownfall.world.FillChestsProcessor.settingsFor(level, BOG_HEART), level.random, 2);
            var m = takeMarkers(level, origin.offset(22, 9, 22), 26);
            BlockPos center = first(m, "arena:center", origin.offset(22, 9, 22));
            BlockPos spawn = first(m, "spawn:witch_queen", center);
            return spawnWitchQueen(level, spawn, center, m.getOrDefault("spring", java.util.List.of()), m.getOrDefault("mound", java.util.List.of()),
                    m.getOrDefault("spawn:hag_spirit", java.util.List.of()), m.getOrDefault("spawn:bog_troll", java.util.List.of()));
        }
        int r = 20;
        BlockPos center = player.offset(0, 0, -(r + 3));
        var mud = net.minecraft.world.level.block.Blocks.MUD.defaultBlockState();
        var grass = net.minecraft.world.level.block.Blocks.MOSS_BLOCK.defaultBlockState();
        var packed = net.minecraft.world.level.block.Blocks.PACKED_MUD.defaultBlockState();
        var roots = net.minecraft.world.level.block.Blocks.MUDDY_MANGROVE_ROOTS.defaultBlockState();
        var water = net.minecraft.world.level.block.Blocks.WATER.defaultBlockState();
        var quartz = net.minecraft.world.level.block.Blocks.SMOOTH_QUARTZ.defaultBlockState();
        var lily = net.minecraft.world.level.block.Blocks.LILY_PAD.defaultBlockState();
        var lantern = net.minecraft.world.level.block.Blocks.LANTERN.defaultBlockState();
        var fence = net.minecraft.world.level.block.Blocks.MANGROVE_FENCE.defaultBlockState();
        var air = net.minecraft.world.level.block.Blocks.AIR.defaultBlockState();
        for (int dx = -r - 2; dx <= r + 2; dx++) {
            for (int dz = -r - 2; dz <= r + 2; dz++) {
                double d = Math.sqrt(dx * dx + dz * dz);
                if (d > r + 1.5) continue;
                for (int y = 0; y <= 12; y++) level.setBlock(center.offset(dx, y, dz), air, 2);
                level.setBlock(center.offset(dx, -1, dz), (dx * 7 + dz * 3) % 5 == 0 ? grass : mud, 2);
                level.setBlock(center.offset(dx, -2, dz), mud, 2);
                if (d > r + 0.5) for (int y = 0; y < 3; y++) level.setBlock(center.offset(dx, y, dz), dz > 0 && Math.abs(dx) <= 1 ? air : roots, 2);
            }
        }
        java.util.List<BlockPos> springs = new java.util.ArrayList<>();
        for (int k = 0; k < 4; k++) {
            double a = Math.toRadians(90 * k);
            BlockPos s = center.offset((int) Math.round(Math.sin(a) * 15), 0, (int) Math.round(-Math.cos(a) * 15));
            for (int px = -2; px <= 2; px++) for (int pz = -2; pz <= 2; pz++) {
                boolean rim = Math.abs(px) == 2 || Math.abs(pz) == 2;
                level.setBlock(s.offset(px, -1, pz), rim ? quartz : water, 2);
                if (!rim) level.setBlock(s.offset(px, -2, pz), quartz, 2);
            }
            springs.add(s.below());
        }
        java.util.List<BlockPos> mounds = new java.util.ArrayList<>();
        mounds.add(center);
        for (int k = 0; k < 4; k++) {
            double a = Math.toRadians(45 + 90 * k);
            mounds.add(center.offset((int) Math.round(Math.sin(a) * 9), 0, (int) Math.round(-Math.cos(a) * 9)));
        }
        for (BlockPos mo : mounds) {
            for (int px = -2; px <= 2; px++) for (int pz = -2; pz <= 2; pz++) {
                if (Math.abs(px) + Math.abs(pz) > 3) continue;
                level.setBlock(mo.offset(px, 0, pz), Math.abs(px) + Math.abs(pz) <= 1 ? packed : mud, 2);
            }
        }
        java.util.List<BlockPos> stands = new java.util.ArrayList<>();
        for (BlockPos mo : mounds) stands.add(mo.above());
        java.util.List<BlockPos> hags = new java.util.ArrayList<>();
        for (int k = 0; k < 4; k++) {
            double a = Math.toRadians(45 + 90 * k);
            BlockPos h = center.offset((int) Math.round(Math.sin(a) * 15), 0, (int) Math.round(-Math.cos(a) * 15));
            hags.add(h);
            level.setBlock(h.offset(2, 0, 0), fence, 3);
            level.setBlock(h.offset(2, 1, 0), lantern, 3);
            level.setBlock(h.offset(0, -1, 2), water, 2);
            level.setBlock(h.offset(0, 0, 2), lily, 3);
        }
        return spawnWitchQueen(level, center.above(), center, springs, stands, hags, java.util.List.of());
    }

    private static com.crownfall.entity.witchqueen.WitchQueenEntity spawnWitchQueen(ServerLevel level, BlockPos spawn, BlockPos center,
            java.util.List<BlockPos> springs, java.util.List<BlockPos> mounds, java.util.List<BlockPos> hags, java.util.List<BlockPos> trolls) {
        var boss = ModEntities.WITCH_QUEEN.get().create(level);
        if (boss == null) return null;
        Vec3 at = Vec3.atBottomCenterOf(spawn);
        boss.moveTo(at.x, at.y, at.z, 0, 0); // facing south, toward the way in
        boss.setHome(spawn);
        boss.setArenaPoints(center, springs, mounds, hags, trolls);
        boss.finalizeSpawn(level, level.getCurrentDifficultyAt(spawn), MobSpawnType.COMMAND, null, null);
        level.addFreshEntity(boss);
        return boss;
    }

    /**
     * The Colossus Court: the builders' court.nbt (arena:door just north of you) if the mod has it, else a
     * code-built stand-in: a round sky-marble floor of radius 21 north of you with four perches (quartz towers
     * 7 up, ladders on the inside) and the Colossus in the middle. Public for GameTests.
     */
    public static com.crownfall.entity.colossus.GildedColossusEntity buildColossusCourt(ServerLevel level, BlockPos player, boolean ascended) {
        Optional<StructureTemplate> template = level.getStructureManager().get(COLOSSUS_COURT);
        if (template.isPresent()) {
            BlockPos origin = player.offset(-23, -13, -49);
            template.get().placeInWorld(level, origin, origin, com.crownfall.world.FillChestsProcessor.settingsFor(level, COLOSSUS_COURT), level.random, 2);
            var m = takeMarkers(level, origin.offset(23, 13, 23), 26);
            BlockPos center = first(m, "arena:center", origin.offset(23, 13, 23));
            BlockPos spawn = first(m, "spawn:gilded_colossus", center);
            return spawnColossus(level, spawn, center, m.getOrDefault("perch", java.util.List.of()), ascended);
        }
        int r = 21;
        BlockPos center = player.offset(0, 0, -(r + 3));
        var floor = net.minecraft.world.level.block.Blocks.SMOOTH_QUARTZ.defaultBlockState();
        var band = net.minecraft.world.level.block.Blocks.SMOOTH_SANDSTONE.defaultBlockState();
        var under = net.minecraft.world.level.block.Blocks.CALCITE.defaultBlockState();
        var tower = net.minecraft.world.level.block.Blocks.QUARTZ_BRICKS.defaultBlockState();
        var gold = net.minecraft.world.level.block.Blocks.GOLD_BLOCK.defaultBlockState();
        var air = net.minecraft.world.level.block.Blocks.AIR.defaultBlockState();
        for (int dx = -r - 2; dx <= r + 2; dx++) {
            for (int dz = -r - 2; dz <= r + 2; dz++) {
                double d = Math.sqrt(dx * dx + dz * dz);
                if (d > r + 1.5) continue;
                for (int y = 0; y <= 16; y++) level.setBlock(center.offset(dx, y, dz), air, 2);
                boolean ring = Math.abs(d - 7) < 0.5 || Math.abs(d - 14) < 0.5;
                level.setBlock(center.offset(dx, -1, dz), ring ? band : floor, 2);
                level.setBlock(center.offset(dx, -2, dz), under, 2);
                if (d > r + 0.5 && !(dz > 0 && Math.abs(dx) <= 1)) for (int y = 0; y < 2; y++) level.setBlock(center.offset(dx, y, dz), tower, 2);
            }
        }
        java.util.List<BlockPos> perches = new java.util.ArrayList<>();
        for (int k = 0; k < 4; k++) {
            int sx = k % 2 == 0 ? -11 : 11, sz = k < 2 ? -11 : 11;
            BlockPos base = center.offset(sx, 0, sz);
            for (int px = -1; px <= 1; px++) for (int pz = -1; pz <= 1; pz++) for (int y = 0; y < 7; y++) {
                level.setBlock(base.offset(px, y, pz), y == 6 && px == 0 && pz == 0 ? gold : tower, 2);
            }
            // a ladder up the side that faces the middle
            int lx = sx < 0 ? 2 : -2;
            var facing = sx < 0 ? net.minecraft.core.Direction.EAST : net.minecraft.core.Direction.WEST;
            for (int y = 0; y < 7; y++) {
                level.setBlock(base.offset(lx, y, 0), net.minecraft.world.level.block.Blocks.LADDER.defaultBlockState()
                        .setValue(net.minecraft.world.level.block.LadderBlock.FACING, facing), 3);
            }
            perches.add(base.above(7));
        }
        return spawnColossus(level, center, center, perches, ascended);
    }

    private static com.crownfall.entity.colossus.GildedColossusEntity spawnColossus(ServerLevel level, BlockPos spawn, BlockPos center,
            java.util.List<BlockPos> perches, boolean ascended) {
        var boss = ModEntities.GILDED_COLOSSUS.get().create(level);
        if (boss == null) return null;
        Vec3 at = Vec3.atBottomCenterOf(spawn);
        boss.moveTo(at.x, at.y, at.z, 0, 0); // facing south, toward the way in
        boss.setHome(spawn);
        boss.setArenaPoints(center, perches);
        boss.setAscended(ascended);
        boss.finalizeSpawn(level, level.getCurrentDifficultyAt(spawn), MobSpawnType.COMMAND, null, null);
        level.addFreshEntity(boss);
        return boss;
    }

    /**
     * A placeholder kingdom to besiege: a cleared grass yard of radius 28 round you with a cobblestone wall of
     * radius 10 (a gate to the north), and the Siege Warlord 22 blocks north, leashed round you. Public for GameTests.
     */
    public static com.crownfall.entity.warlord.SiegeWarlordEntity buildSiegeYard(ServerLevel level, BlockPos player, int tier) {
        int r = 28;
        var grass = net.minecraft.world.level.block.Blocks.GRASS_BLOCK.defaultBlockState();
        var dirt = net.minecraft.world.level.block.Blocks.DIRT.defaultBlockState();
        var wall = net.minecraft.world.level.block.Blocks.COBBLESTONE.defaultBlockState();
        var air = net.minecraft.world.level.block.Blocks.AIR.defaultBlockState();
        for (int dx = -r; dx <= r; dx++) {
            for (int dz = -r; dz <= r; dz++) {
                double d = Math.sqrt(dx * dx + dz * dz);
                if (d > r + 0.5) continue;
                for (int y = 0; y <= 10; y++) level.setBlock(player.offset(dx, y, dz), air, 2);
                level.setBlock(player.offset(dx, -1, dz), grass, 2);
                level.setBlock(player.offset(dx, -2, dz), dirt, 2);
                boolean gate = dz < 0 && Math.abs(dx) <= 1;
                if (Math.abs(d - 10) < 0.5 && !gate) for (int y = 0; y < 3; y++) level.setBlock(player.offset(dx, y, dz), wall, 2);
            }
        }
        return com.crownfall.world.KingdomSiege.spawnWarlordAt(level, player.offset(0, 0, -22), player, tier);
    }
}

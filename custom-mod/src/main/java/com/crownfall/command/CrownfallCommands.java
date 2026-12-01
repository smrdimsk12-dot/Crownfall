package com.crownfall.command;

import com.crownfall.Crownfall;
import com.crownfall.entity.lord.BanditLordEntity;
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
 * /crownfall arena bandit_lord — builds the placeholder Lord's Hall around you and spawns the Bandit Lord
 * at the north end. For playtests until the builders' Bandit Fort NBT files arrive (docs/art/specs/bandit-fort.md).
 */
public final class CrownfallCommands {
    public static final ResourceLocation PLACEHOLDER_HALL = ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, "bandit_fort/lords_hall_placeholder");
    /** Where you stand in the template: just inside the south door, at floor level + 1. */
    public static final BlockPos PLAYER_OFFSET = new BlockPos(15, 1, 27);
    /** The Lord's home point in the template (north part of the hall). */
    public static final BlockPos LORD_OFFSET = new BlockPos(15, 1, 8);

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
                }))));
    }

    /** Places the placeholder hall with its minimum corner at origin and spawns the Lord. Public for GameTests. */
    public static BanditLordEntity buildArena(ServerLevel level, BlockPos origin) {
        Optional<StructureTemplate> template = level.getStructureManager().get(PLACEHOLDER_HALL);
        if (template.isEmpty()) return null;
        template.get().placeInWorld(level, origin, origin, new StructurePlaceSettings(), level.random, 2);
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
}

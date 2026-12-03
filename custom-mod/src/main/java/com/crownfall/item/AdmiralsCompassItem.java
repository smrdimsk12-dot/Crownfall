package com.crownfall.item;

import com.crownfall.Crownfall;
import com.mojang.datafixers.util.Pair;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderSet;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.TagKey;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.levelgen.structure.Structure;

import java.util.Optional;

/**
 * The Admiral's Compass (t5-trinkets.md): worn as a charm, and held and used it points the way to the
 * nearest ship, ruin or village (the structure tag crownfall:admirals_compass_targets), with the
 * distance. Once every 10 seconds.
 */
public class AdmiralsCompassItem extends TrinketItem {
    public static final TagKey<Structure> TARGETS = TagKey.create(Registries.STRUCTURE,
            ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, "admirals_compass_targets"));
    public static final int COOLDOWN = 200;
    private static final String[] DIRECTIONS = {"south", "south-west", "west", "north-west", "north", "north-east", "east", "south-east"};

    public AdmiralsCompassItem(Properties properties, String tooltipKey) {
        super(properties, tooltipKey);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (!(level instanceof ServerLevel sl)) return InteractionResultHolder.success(stack);
        player.getCooldowns().addCooldown(this, COOLDOWN);
        Optional<HolderSet.Named<Structure>> set = sl.registryAccess().registryOrThrow(Registries.STRUCTURE).getTag(TARGETS);
        Pair<BlockPos, Holder<Structure>> found = set.isEmpty() ? null
                : sl.getChunkSource().getGenerator().findNearestMapStructure(sl, set.get(), player.blockPosition(), 64, false);
        if (found == null) {
            player.displayClientMessage(Component.translatable("item.crownfall.admirals_compass.nothing").withStyle(ChatFormatting.GRAY), true);
            return InteractionResultHolder.consume(stack);
        }
        BlockPos at = found.getFirst();
        double dx = at.getX() + 0.5 - player.getX(), dz = at.getZ() + 0.5 - player.getZ();
        int distance = (int) Math.sqrt(dx * dx + dz * dz);
        float yaw = (float) (Mth.atan2(dz, dx) * Mth.RAD_TO_DEG) - 90f; // Minecraft yaw: 0 = south
        String dir = DIRECTIONS[Math.floorMod(Math.round(yaw / 45f), 8)];
        String name = found.getSecond().unwrapKey().map(k -> k.location().getPath().replace('_', ' ')).orElse("?");
        player.displayClientMessage(Component.translatable("item.crownfall.admirals_compass.points",
                name, distance, Component.translatable("item.crownfall.admirals_compass." + dir)).withStyle(ChatFormatting.GOLD), true);
        return InteractionResultHolder.consume(stack);
    }
}

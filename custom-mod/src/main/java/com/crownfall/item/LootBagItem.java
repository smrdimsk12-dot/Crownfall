package com.crownfall.item;

import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;

import java.util.List;

/**
 * Adventurer's Pack (marko 2026-12-05, "like Cisco's adventure packs"): right-click to open; rolls loot table
 * crownfall:packs/&lt;grade&gt; and hands the items over. Packs come from mobs and chests (better far from spawn),
 * story bosses, the merchant and the first login (pack/kubejs/server_scripts/crownfall/loot.js).
 */
public class LootBagItem extends FlavourItem {
    private final ResourceLocation table;

    public LootBagItem(Properties properties, String key, ResourceLocation table) {
        super(properties, key);
        this.table = table;
    }

    public ResourceLocation table() { return table; }

    /** Rolls the pack's loot for this player. Public for GameTests. */
    public List<ItemStack> roll(ServerLevel level, net.minecraft.world.phys.Vec3 pos, @org.jetbrains.annotations.Nullable Player player) {
        LootParams params = new LootParams.Builder(level)
                .withParameter(LootContextParams.ORIGIN, pos)
                .withOptionalParameter(LootContextParams.THIS_ENTITY, player)
                .withLuck(player == null ? 0 : player.getLuck())
                .create(LootContextParamSets.CHEST);
        return level.getServer().getLootData().getLootTable(table).getRandomItems(params);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (!(player instanceof ServerPlayer sp)) return InteractionResultHolder.success(stack);
        for (ItemStack loot : roll(sp.serverLevel(), sp.position(), sp)) {
            if (!sp.getInventory().add(loot)) sp.drop(loot, false);
        }
        level.playSound(null, sp.blockPosition(), SoundEvents.BUNDLE_DROP_CONTENTS, SoundSource.PLAYERS, 1.0f, 1.0f);
        sp.displayClientMessage(Component.translatable("message.crownfall.pack_opened", stack.getHoverName()), true);
        if (!sp.getAbilities().instabuild) stack.shrink(1);
        return InteractionResultHolder.consume(stack);
    }
}

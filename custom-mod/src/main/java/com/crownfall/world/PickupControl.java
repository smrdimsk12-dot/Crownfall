package com.crownfall.world;

import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.entity.player.EntityItemPickupEvent;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.eventbus.api.SubscribeEvent;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Auto-pickup toggle (marko 2026-12-05). With auto-pickup off, walking over items only tops up stacks the
 * player already carries (never past the stack limit, never into a new slot); holding the "pick up" key picks
 * up everything as normal. State is per player, sent by the client keybinds, and resets to "on" on login.
 */
public final class PickupControl {
    private record Mode(boolean auto, boolean manual) {}
    private static final Map<UUID, Mode> MODES = new ConcurrentHashMap<>();

    public static void set(ServerPlayer player, boolean auto, boolean manual) {
        Mode old = MODES.put(player.getUUID(), new Mode(auto, manual));
        if (old == null || old.auto != auto) {
            player.displayClientMessage(Component.translatable(auto ? "message.crownfall.pickup.on" : "message.crownfall.pickup.off"), true);
        }
    }

    /** True when the player allows normal pickup right now. Public for GameTests. */
    public static boolean pickupAllowed(Player player) {
        Mode m = MODES.get(player.getUUID());
        return m == null || m.auto || m.manual;
    }

    /** How many of this stack fit into stacks the player already has (no empty slots). Public for GameTests. */
    public static int roomInExistingStacks(Inventory inv, ItemStack stack) {
        int room = 0;
        for (int i = 0; i < inv.items.size(); i++) {
            ItemStack s = inv.items.get(i);
            if (!s.isEmpty() && ItemStack.isSameItemSameTags(s, stack)) room += Math.max(0, Math.min(s.getMaxStackSize(), inv.getMaxStackSize()) - s.getCount());
        }
        ItemStack off = inv.offhand.get(0);
        if (!off.isEmpty() && ItemStack.isSameItemSameTags(off, stack)) room += Math.max(0, off.getMaxStackSize() - off.getCount());
        return room;
    }

    /** Puts as much of stack as fits into existing matching stacks; returns how many went in. Public for GameTests. */
    public static int topUp(Inventory inv, ItemStack stack) {
        int moved = 0;
        for (int i = 0; i < inv.items.size() && moved < stack.getCount(); i++) {
            ItemStack s = inv.items.get(i);
            if (s.isEmpty() || !ItemStack.isSameItemSameTags(s, stack)) continue;
            int add = Math.min(stack.getCount() - moved, Math.min(s.getMaxStackSize(), inv.getMaxStackSize()) - s.getCount());
            if (add > 0) { s.grow(add); moved += add; }
        }
        return moved;
    }

    @SubscribeEvent(priority = EventPriority.HIGH)
    public void onPickup(EntityItemPickupEvent event) {
        Player player = event.getEntity();
        if (player.level().isClientSide || pickupAllowed(player)) return;
        ItemEntity entity = event.getItem();
        ItemStack stack = entity.getItem();
        event.setCanceled(true);
        if (entity.hasPickUpDelay() || roomInExistingStacks(player.getInventory(), stack) <= 0) return;
        int moved = topUp(player.getInventory(), stack);
        if (moved <= 0) return;
        player.take(entity, moved);
        stack.shrink(moved);
        if (stack.isEmpty()) entity.discard(); else entity.setItem(stack);
        player.awardStat(net.minecraft.stats.Stats.ITEM_PICKED_UP.get(stack.getItem()), moved);
        player.getInventory().setChanged();
    }

    @SubscribeEvent
    public void onLogout(net.minecraftforge.event.entity.player.PlayerEvent.PlayerLoggedOutEvent event) {
        MODES.remove(event.getEntity().getUUID());
    }
}

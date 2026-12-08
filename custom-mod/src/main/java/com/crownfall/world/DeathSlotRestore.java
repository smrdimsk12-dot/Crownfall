package com.crownfall.world;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.EntityLeaveLevelEvent;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import top.theillusivec4.curios.api.CuriosApi;
import top.theillusivec4.curios.api.type.inventory.ICurioStacksHandler;
import top.theillusivec4.curios.api.type.inventory.IDynamicStackHandler;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Puts items back where they were after a player picks up their Extradimensional Vessel (marko 2026-12-05).
 * Enigmatic Legacy stores death drops as a flat list and hands them back with Inventory.add, so the hotbar is
 * scrambled and armor/rings end up in the bag. We snapshot the exact layout at death (main inventory, armor,
 * offhand, Curios slots) into the player's persisted data, and when the owner's vessel entity is discarded next
 * to them we move each item back to its slot, equip armor and Curios, and collect the vessel's overflow.
 */
public final class DeathSlotRestore {
    public static final String KEY = "crownfall_death_layout";
    private static final String RETRY = "crownfall_death_curio_retry";
    private static final ResourceLocation VESSEL_ENTITY = new ResourceLocation("enigmaticlegacy", "permanent_item_entity");
    private static final Set<UUID> PENDING = ConcurrentHashMap.newKeySet();

    // ---------------------------------------------------------------- snapshot

    /** Records where every item sits right now. Public for GameTests. */
    public static CompoundTag snapshot(Player player) {
        CompoundTag root = new CompoundTag();
        Inventory inv = player.getInventory();
        root.put("main", writeList(inv.items));
        root.put("armor", writeList(inv.armor));
        root.put("offhand", writeList(inv.offhand));
        CompoundTag curios = new CompoundTag();
        CuriosApi.getCuriosInventory(player).ifPresent(h -> {
            for (Map.Entry<String, ICurioStacksHandler> e : h.getCurios().entrySet()) {
                IDynamicStackHandler stacks = e.getValue().getStacks();
                ListTag list = new ListTag();
                for (int i = 0; i < stacks.getSlots(); i++) {
                    ItemStack s = stacks.getStackInSlot(i);
                    if (s.isEmpty()) continue;
                    CompoundTag t = s.save(new CompoundTag());
                    t.putInt("Slot", i);
                    list.add(t);
                }
                if (!list.isEmpty()) curios.put(e.getKey(), list);
            }
        });
        root.put("curios", curios);
        return root;
    }

    private static ListTag writeList(List<ItemStack> items) {
        ListTag list = new ListTag();
        for (int i = 0; i < items.size(); i++) {
            ItemStack s = items.get(i);
            if (s.isEmpty()) continue;
            CompoundTag t = s.save(new CompoundTag());
            t.putInt("Slot", i);
            list.add(t);
        }
        return list;
    }

    private static CompoundTag persisted(Player player) {
        CompoundTag data = player.getPersistentData();
        if (!data.contains(Player.PERSISTED_NBT_TAG, Tag.TAG_COMPOUND)) data.put(Player.PERSISTED_NBT_TAG, new CompoundTag());
        return data.getCompound(Player.PERSISTED_NBT_TAG);
    }

    @SubscribeEvent(priority = EventPriority.HIGHEST)
    public void onDeath(LivingDeathEvent event) {
        if (!(event.getEntity() instanceof ServerPlayer player)) return;
        if (player.level().getGameRules().getBoolean(net.minecraft.world.level.GameRules.RULE_KEEPINVENTORY)) return;
        CompoundTag snap = snapshot(player);
        // A second death before the first vessel was picked up: that vessel holds other items, so never refill
        // "missing" ones from this snapshot (they are in the other vessel).
        if (persisted(player).contains(KEY)) snap.putBoolean("NoRecover", true);
        persisted(player).put(KEY, snap);
    }

    // ---------------------------------------------------------------- trigger

    @SubscribeEvent
    public void onLeave(EntityLeaveLevelEvent event) {
        Entity e = event.getEntity();
        if (!(event.getLevel() instanceof ServerLevel level)) return;
        if (e.getRemovalReason() != Entity.RemovalReason.DISCARDED) return;
        if (!VESSEL_ENTITY.equals(BuiltInRegistries.ENTITY_TYPE.getKey(e.getType()))) return;
        for (ServerPlayer p : level.players()) {
            if (p.isAlive() && p.distanceToSqr(e) < 16 && persisted(p).contains(KEY)) PENDING.add(p.getUUID());
        }
    }

    @SubscribeEvent
    public void onTick(TickEvent.PlayerTickEvent event) {
        if (event.phase != TickEvent.Phase.END || !(event.player instanceof ServerPlayer p)) return;
        if (p.tickCount % 10 == 0) retryCurios(p);
        if (PENDING.isEmpty() || !PENDING.contains(p.getUUID())) return;
        // In creative the client owns the inventory and can overwrite slots we just moved: wait for survival.
        if (p.isCreative() || p.isSpectator()) return;
        PENDING.remove(p.getUUID());
        CompoundTag tag = persisted(p);
        if (!tag.contains(KEY)) return;
        CompoundTag snap = tag.getCompound(KEY);
        tag.remove(KEY);
        int placed = restore(p, snap, true);
        if (placed > 0) p.displayClientMessage(Component.translatable("message.crownfall.death_restore"), true);
    }

    /**
     * Curios slots that only exist once another curio is worn (an item that adds a charm slot) show up a tick or
     * two after that item is equipped. Items meant for them wait in the bag and are moved in here.
     */
    private static void retryCurios(ServerPlayer p) {
        CompoundTag tag = persisted(p);
        if (!tag.contains(RETRY, Tag.TAG_COMPOUND)) return;
        CompoundTag retry = tag.getCompound(RETRY);
        int tries = retry.getInt("Tries") + 1;
        ListTag list = retry.getList("Items", Tag.TAG_COMPOUND);
        ListTag left = new ListTag();
        CuriosApi.getCuriosInventory(p).ifPresent(h -> {
            for (int i = 0; i < list.size(); i++) {
                CompoundTag t = list.getCompound(i);
                ICurioStacksHandler handler = h.getCurios().get(t.getString("Id"));
                int slot = t.getInt("Slot");
                ItemStack want = ItemStack.of(t);
                if (handler == null || slot >= handler.getStacks().getSlots() || !handler.getStacks().getStackInSlot(slot).isEmpty()) {
                    left.add(t);
                    continue;
                }
                Inventory inv = p.getInventory();
                boolean moved = false;
                for (int j = 0; j < inv.items.size() && !moved; j++) {
                    ItemStack s = inv.items.get(j);
                    if (!s.isEmpty() && ItemStack.isSameItemSameTags(s, want)) {
                        handler.getStacks().setStackInSlot(slot, s.split(want.getCount()));
                        moved = true;
                    }
                }
                if (!moved) left.add(t); // not in the bag (yet); keep trying a few times
            }
        });
        if (left.isEmpty() || tries >= 10) tag.remove(RETRY);
        else { retry.put("Items", left); retry.putInt("Tries", tries); }
        p.getInventory().setChanged();
    }

    // ---------------------------------------------------------------- restore

    /**
     * Moves the player's items (and matching dropped items within 4 blocks if collectNearby) back into the slots
     * recorded in snap. Returns how many slots got their item back. Public for GameTests.
     */
    public static int restore(Player player, CompoundTag snap, boolean collectNearby) {
        Inventory inv = player.getInventory();
        List<ItemStack> pool = new ArrayList<>();
        int placed = 0;
        List<ItemEntity> nearby = List.of();
        ListTag deferred = new ListTag();
        try {
            for (List<ItemStack> list : List.of(inv.items, inv.armor, inv.offhand)) {
                for (int i = 0; i < list.size(); i++) {
                    if (!list.get(i).isEmpty()) { pool.add(list.get(i)); list.set(i, ItemStack.EMPTY); }
                }
            }
            nearby = collectNearby
                ? player.level().getEntitiesOfClass(ItemEntity.class, player.getBoundingBox().inflate(4), ie -> ie.isAlive() && !ie.getItem().isEmpty())
                : List.of();
            List<ItemStack> nearbyPool = new ArrayList<>();
            for (ItemEntity ie : nearby) nearbyPool.add(ie.getItem());

            // Armor first, then Curios, offhand, hotbar, rest of the bag.
            ListTag armor = snap.getList("armor", Tag.TAG_COMPOUND);
            for (int i = 0; i < armor.size(); i++) {
                CompoundTag t = armor.getCompound(i);
                int slot = t.getInt("Slot");
                if (slot < 0 || slot >= inv.armor.size() || !inv.armor.get(slot).isEmpty()) continue;
                ItemStack got = take(pool, nearbyPool, ItemStack.of(t));
                if (!got.isEmpty()) { inv.armor.set(slot, got); placed++; }
            }
            CompoundTag curios = snap.getCompound("curios");
            var curiosInv = CuriosApi.getCuriosInventory(player).resolve();
            if (curiosInv.isPresent()) {
                for (String id : curios.getAllKeys()) {
                    ListTag list = curios.getList(id, Tag.TAG_COMPOUND);
                    for (int i = 0; i < list.size(); i++) {
                        CompoundTag t = list.getCompound(i);
                        int slot = t.getInt("Slot");
                        // Look the handler up again each time: equipping one curio can add slots and rebuild handlers.
                        ICurioStacksHandler handler = curiosInv.get().getCurios().get(id);
                        IDynamicStackHandler stacks = handler == null ? null : handler.getStacks();
                        if (stacks == null || slot < 0 || slot >= stacks.getSlots()) {
                            CompoundTag d = t.copy();
                            d.putString("Id", id);
                            deferred.add(d); // slot not there yet (added by another curio): goes to the bag, moved in later
                            continue;
                        }
                        if (!stacks.getStackInSlot(slot).isEmpty()) continue;
                        ItemStack got = take(pool, nearbyPool, ItemStack.of(t));
                        if (got.isEmpty()) continue;
                        stacks.setStackInSlot(slot, got);
                        if (stacks.getStackInSlot(slot).isEmpty()) pool.add(got); // didn't stick: keep it
                        else placed++;
                    }
                }
            }
            ListTag off = snap.getList("offhand", Tag.TAG_COMPOUND);
            for (int i = 0; i < off.size() && inv.offhand.get(0).isEmpty(); i++) {
                ItemStack got = take(pool, nearbyPool, ItemStack.of(off.getCompound(i)));
                if (!got.isEmpty()) { inv.offhand.set(0, got); placed++; }
            }
            ListTag main = snap.getList("main", Tag.TAG_COMPOUND);
            for (int pass = 0; pass < 2; pass++) {
                for (int i = 0; i < main.size(); i++) {
                    CompoundTag t = main.getCompound(i);
                    int slot = t.getInt("Slot");
                    boolean hotbar = slot < Inventory.getSelectionSize();
                    if (hotbar != (pass == 0) || slot < 0 || slot >= inv.items.size() || !inv.items.get(slot).isEmpty()) continue;
                    ItemStack got = take(pool, nearbyPool, ItemStack.of(t));
                    if (!got.isEmpty()) { inv.items.set(slot, got); placed++; }
                }
            }
        } catch (RuntimeException e) {
            com.crownfall.Crownfall.LOGGER.error("Death slot restore failed part way; returning the rest to the inventory", e);
        } finally {
            // Whatever we could not match goes back in the first free slots; anything that doesn't fit drops at the feet.
            for (ItemStack s : pool) {
                if (!s.isEmpty() && !inv.add(s) && !s.isEmpty()) player.drop(s, false);
            }
            // Nearby stacks we took from shrank in place; remove the emptied entities.
            for (ItemEntity ie : nearby) {
                if (ie.getItem().isEmpty()) ie.discard();
                else ie.setItem(ie.getItem()); // resync a partly taken stack
            }
        }
        if (collectNearby && !snap.getBoolean("NoRecover")) recoverMissing(player, snap);
        if (!deferred.isEmpty() && collectNearby) {
            CompoundTag retry = new CompoundTag();
            retry.put("Items", deferred);
            persisted(player).put(RETRY, retry);
        }
        inv.setChanged();
        if (collectNearby) player.inventoryMenu.broadcastChanges(); // live call only; GameTest mock players have no channel
        return placed;
    }

    /**
     * Safety net (marko 2026-12-08: items vanished from the hotbar after picking up the vessel). Every item the
     * snapshot says the player died with must now be on them or on the ground nearby. Anything short is given back
     * from the snapshot. Items with Curse of Vanishing are meant to be gone and are skipped. Public for GameTests.
     */
    public static int recoverMissing(Player player, CompoundTag snap) {
        List<ItemStack> wanted = new ArrayList<>();
        for (String list : List.of("main", "armor", "offhand")) {
            ListTag l = snap.getList(list, Tag.TAG_COMPOUND);
            for (int i = 0; i < l.size(); i++) addTo(wanted, ItemStack.of(l.getCompound(i)));
        }
        CompoundTag curios = snap.getCompound("curios");
        for (String id : curios.getAllKeys()) {
            ListTag l = curios.getList(id, Tag.TAG_COMPOUND);
            for (int i = 0; i < l.size(); i++) addTo(wanted, ItemStack.of(l.getCompound(i)));
        }
        if (wanted.isEmpty()) return 0;
        List<ItemStack> have = new ArrayList<>();
        Inventory inv = player.getInventory();
        for (List<ItemStack> list : List.of(inv.items, inv.armor, inv.offhand)) for (ItemStack s : list) addTo(have, s);
        CuriosApi.getCuriosInventory(player).ifPresent(h -> {
            for (ICurioStacksHandler handler : h.getCurios().values()) {
                IDynamicStackHandler stacks = handler.getStacks();
                for (int i = 0; i < stacks.getSlots(); i++) addTo(have, stacks.getStackInSlot(i));
            }
        });
        for (ItemEntity ie : player.level().getEntitiesOfClass(ItemEntity.class, player.getBoundingBox().inflate(12), ItemEntity::isAlive)) {
            addTo(have, ie.getItem());
        }
        int given = 0;
        for (ItemStack w : wanted) {
            if (net.minecraft.world.item.enchantment.EnchantmentHelper.hasVanishingCurse(w)) continue;
            int got = 0;
            for (ItemStack h : have) if (ItemStack.isSameItemSameTags(h, w)) got += h.getCount();
            int missing = w.getCount() - got;
            while (missing > 0) {
                ItemStack back = w.copyWithCount(Math.min(missing, w.getMaxStackSize()));
                missing -= back.getCount();
                given += back.getCount();
                if (!inv.add(back) && !back.isEmpty()) player.drop(back, false);
            }
        }
        if (given > 0) com.crownfall.Crownfall.LOGGER.warn("Death slot restore: gave {} back to {} that went missing", given, player.getName().getString());
        return given;
    }

    /** Adds s to a list of totals, merging same item + same tags. */
    private static void addTo(List<ItemStack> totals, ItemStack s) {
        if (s.isEmpty()) return;
        for (ItemStack t : totals) {
            if (ItemStack.isSameItemSameTags(t, s)) { t.setCount(t.getCount() + s.getCount()); return; }
        }
        totals.add(s.copy());
    }

    /** Takes up to want.getCount() of the same item (same tags) from the pools; inventory pool first. */
    private static ItemStack take(List<ItemStack> pool, List<ItemStack> nearby, ItemStack want) {
        if (want.isEmpty()) return ItemStack.EMPTY;
        ItemStack out = ItemStack.EMPTY;
        for (List<ItemStack> source : List.of(pool, nearby)) {
            for (ItemStack s : source) {
                if (s.isEmpty() || !ItemStack.isSameItemSameTags(s, want)) continue;
                int need = want.getCount() - out.getCount();
                if (need <= 0) break;
                int n = Math.min(need, s.getCount());
                if (out.isEmpty()) { out = s.copyWithCount(n); } else { out.grow(n); }
                s.shrink(n);
            }
        }
        pool.removeIf(ItemStack::isEmpty);
        return out;
    }
}

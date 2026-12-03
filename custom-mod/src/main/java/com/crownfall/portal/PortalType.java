package com.crownfall.portal;

import com.crownfall.Crownfall;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.registries.ForgeRegistries;

import java.util.List;
import java.util.function.Supplier;

/**
 * One portal of the dimension ladder (dimension-portals.md): the frame block, the animated surface, the key item that
 * lights it and where its arrival hall is built on the far side.
 */
public final class PortalType {
    /** Where and how the arrival hall (a platform plus the return portal) is built in the target dimension. */
    public enum HubMode {
        /** On the ground at the world origin, open sky. */
        SURFACE,
        /** On the sea floor at the origin, sealed in a drowned-marble room (the sea stays out). */
        OCEAN_SHELL,
        /** At a fixed height in a sealed room (underground realms). */
        FIXED_SHELL,
        /** At a fixed height, open air (floating islands). */
        FIXED_OPEN
    }

    public final String name;
    public final ResourceKey<Level> dimension;
    public final ResourceLocation keyItem;
    /** Items that must also be somewhere in the lighter's inventory (the Throne Gate's five shards). */
    public final List<ResourceLocation> alsoCarried;
    public final HubMode hubMode;
    public final int fixedY;
    public final Supplier<Block> floor;
    public final Supplier<Block> light;
    public final ParticleOptions particle;
    public Supplier<? extends Block> frame;
    public Supplier<? extends Block> portal;

    public PortalType(String name, String dimension, String keyItem, List<String> alsoCarried, HubMode hubMode, int fixedY,
                      Supplier<Block> floor, Supplier<Block> light, ParticleOptions particle) {
        this.name = name;
        this.dimension = ResourceKey.create(Registries.DIMENSION, ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, dimension));
        this.keyItem = ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, keyItem);
        this.alsoCarried = alsoCarried.stream().map(s -> ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, s)).toList();
        this.hubMode = hubMode;
        this.fixedY = fixedY;
        this.floor = floor;
        this.light = light;
        this.particle = particle;
    }

    public boolean isKey(ItemStack stack) {
        return !stack.isEmpty() && keyItem.equals(ForgeRegistries.ITEMS.getKey(stack.getItem()));
    }

    /** True when the player carries every extra item the gate wants (empty list: always true). */
    public boolean carriesAll(Player player) {
        for (ResourceLocation id : alsoCarried) {
            boolean found = false;
            for (ItemStack s : player.getInventory().items) {
                if (id.equals(ForgeRegistries.ITEMS.getKey(s.getItem()))) { found = true; break; }
            }
            for (ItemStack s : player.getInventory().offhand) {
                if (id.equals(ForgeRegistries.ITEMS.getKey(s.getItem()))) { found = true; break; }
            }
            if (!found) return false;
        }
        return true;
    }
}

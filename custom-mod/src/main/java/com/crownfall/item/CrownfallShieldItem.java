package com.crownfall.item;

import com.crownfall.Crownfall;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ShieldItem;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraftforge.client.extensions.common.IClientItemExtensions;

import java.util.function.Consumer;
import java.util.function.Supplier;

/**
 * A vanilla-shaped shield with its own 64x64 texture (assets/crownfall/textures/entity/&lt;name&gt;.png,
 * the vanilla shield layout). Drawn by client.CrownfallShieldRenderer.
 */
public class CrownfallShieldItem extends ShieldItem {
    private final ResourceLocation texture;
    private final Supplier<Ingredient> repair;

    public CrownfallShieldItem(Properties properties, String name, Supplier<Ingredient> repair) {
        super(properties);
        this.texture = ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, "textures/entity/" + name + ".png");
        this.repair = repair;
    }

    public ResourceLocation texture() {
        return texture;
    }

    @Override
    public boolean isValidRepairItem(ItemStack stack, ItemStack repairWith) {
        return repair.get().test(repairWith) || super.isValidRepairItem(stack, repairWith);
    }

    @Override
    public void initializeClient(Consumer<IClientItemExtensions> consumer) {
        consumer.accept(new IClientItemExtensions() {
            @Override
            public net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer getCustomRenderer() {
                return com.crownfall.client.CrownfallShieldRenderer.get();
            }
        });
    }
}

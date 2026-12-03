package com.crownfall.item;

import com.google.common.collect.HashMultimap;
import com.google.common.collect.Multimap;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;
import top.theillusivec4.curios.api.SlotContext;
import top.theillusivec4.curios.api.type.capability.ICurioItem;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.function.Supplier;

/**
 * A Curios trinket with fixed attribute bonuses (t1-trinkets.md). The slot comes from the item tag
 * (curios:ring, necklace, belt, charm); numbers are in docs/balance/trinkets.csv.
 */
public class TrinketItem extends Item implements ICurioItem {
    public record Bonus(Supplier<Attribute> attribute, double amount, AttributeModifier.Operation operation) {}

    private final List<Bonus> bonuses = new ArrayList<>();
    private final String tooltipKey;

    public TrinketItem(Properties properties, String tooltipKey, Bonus... bonuses) {
        super(properties.stacksTo(1));
        this.tooltipKey = tooltipKey;
        this.bonuses.addAll(List.of(bonuses));
    }

    @Override
    public Multimap<Attribute, AttributeModifier> getAttributeModifiers(SlotContext slot, UUID uuid, ItemStack stack) {
        Multimap<Attribute, AttributeModifier> map = HashMultimap.create();
        int i = 0;
        for (Bonus b : bonuses) {
            // One stable UUID per slot (Curios supplies it) and bonus, so two rings stack and nothing duplicates.
            UUID id = new UUID(uuid.getMostSignificantBits(), uuid.getLeastSignificantBits() + i++);
            map.put(b.attribute().get(), new AttributeModifier(id, "crownfall trinket", b.amount(), b.operation()));
        }
        return map;
    }

    @Override
    public boolean canEquipFromUse(SlotContext slot, ItemStack stack) {
        return true;
    }

    public List<Bonus> bonuses() {
        return bonuses;
    }

    @Override
    public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> tooltip, TooltipFlag flag) {
        tooltip.add(Component.translatable(tooltipKey).withStyle(ChatFormatting.GRAY, ChatFormatting.ITALIC));
    }
}

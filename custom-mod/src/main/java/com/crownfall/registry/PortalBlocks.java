package com.crownfall.registry;

import com.crownfall.portal.DimensionPortalBlock;
import com.crownfall.portal.PortalFrameBlock;
import com.crownfall.portal.PortalType;
import com.crownfall.portal.PortalType.HubMode;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;

import java.util.ArrayList;
import java.util.List;

import static com.crownfall.registry.ModBlocks.block;
import static com.crownfall.registry.ModBlocks.blockNoItem;

/**
 * The six portals (dimension-portals.md, endgame-icons.md): a carved frame block and an animated surface each. The key items
 * are the previous tier's (Knight's Seal, Shard of Wood/Fire/Water); the Throne Gate wants the Heart of the End and all five shards.
 */
public final class PortalBlocks {
    private PortalBlocks() {}

    /** Forces class loading from ModBlocks so these register with the rest. */
    static void init() {}

    private static final List<PortalType> TYPES = new ArrayList<>();

    public static final PortalType VERDANT = type(new PortalType("verdant", "verdant_reach", "knights_seal", List.of(), HubMode.SURFACE, 0,
            () -> VerdantBlocks.ELVEN_MARBLE_BRICKS.get(), () -> Blocks.LANTERN, ParticleTypes.HAPPY_VILLAGER), "verdant_portal_frame", "verdant_portal");
    public static final PortalType EMBERFORGE = type(new PortalType("emberforge", "emberforge_highlands", "shard_of_wood", List.of(), HubMode.SURFACE, 0,
            () -> EmberforgeBlocks.BASALT_BRICKS.get(), () -> Blocks.LANTERN, ParticleTypes.FLAME), "emberforge_portal_frame", "emberforge_portal");
    public static final PortalType SUNKEN = type(new PortalType("sunken", "sunken_kingdom", "shard_of_fire", List.of(), HubMode.OCEAN_SHELL, 0,
            () -> SunkenBlocks.DROWNED_MARBLE_BRICKS.get(), () -> SunkenBlocks.SEA_GLASS.get(), ParticleTypes.BUBBLE), "sunken_portal_frame", "sunken_portal");
    public static final PortalType NECROPOLIS = type(new PortalType("necropolis", "hollow_necropolis", "shard_of_water", List.of(), HubMode.FIXED_SHELL, 40,
            () -> NecropolisBlocks.BONE_BRICK.get(), () -> NecropolisBlocks.CRYPT_LIGHT.get(), ParticleTypes.SOUL), "necropolis_portal_frame", "necropolis_portal");
    public static final PortalType SHATTERED_SKY = type(new PortalType("shattered_sky", "shattered_sky", "shard_of_water", List.of(), HubMode.FIXED_OPEN, 112,
            () -> SkyBlocks.SKY_MARBLE_BRICKS.get(), () -> Blocks.LANTERN, ParticleTypes.CLOUD), "shattered_sky_portal_frame", "shattered_sky_portal");
    public static final PortalType THRONE_GATE = type(new PortalType("throne_gate", "throne_realm", "heart_of_the_end",
            List.of("shard_of_wood", "shard_of_fire", "shard_of_water", "shard_of_stone", "shard_of_sky"), HubMode.SURFACE, 0,
            () -> ThroneBlocks.THRONE_STONE_BRICKS.get(), () -> ThroneBlocks.ECLIPSE_BRAZIER.get(), ParticleTypes.ENCHANT), "throne_gate_frame", "throne_gate_portal");

    private static PortalType type(PortalType t, String frameId, String portalId) {
        var frame = block(frameId, () -> new PortalFrameBlock(Properties.copy(Blocks.DEEPSLATE_BRICKS).mapColor(MapColor.COLOR_GRAY).strength(4.0f, 12.0f)
                .requiresCorrectToolForDrops().lightLevel(s -> 4), t));
        var portal = blockNoItem(portalId, () -> new DimensionPortalBlock(Properties.of().noCollission().strength(-1.0f).sound(SoundType.GLASS)
                .lightLevel(s -> 11).pushReaction(PushReaction.BLOCK).noLootTable(), t));
        t.frame = frame;
        t.portal = portal;
        TYPES.add(t);
        return t;
    }

    public static List<PortalType> all() {
        return TYPES;
    }
}

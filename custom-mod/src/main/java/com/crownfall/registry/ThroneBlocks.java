package com.crownfall.registry;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.CarpetBlock;
import net.minecraft.world.level.block.FlowerBlock;
import net.minecraft.world.level.block.LanternBlock;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;
import net.minecraft.world.level.material.MapColor;
import net.minecraftforge.registries.RegistryObject;

import java.util.List;

import static com.crownfall.registry.ModBlocks.block;

/** The Throne Realm's blocks (throne-realm-blocks.md): bruised throne stone, hollow obsidian, darkened gold, eclipse light. */
public final class ThroneBlocks {
    private ThroneBlocks() {}

    /** Forces class loading from ModBlocks so these register with the rest. */
    static void init() {}

    // ---- Throne stone ----
    public static final RegistryObject<Block> THRONE_STONE = block("throne_stone", () -> new Block(stone()));
    public static final RegistryObject<Block> THRONE_STONE_BRICKS = block("throne_stone_bricks", () -> new Block(stone()));
    /** Eclipse gold leaks out of the cracks. */
    public static final RegistryObject<Block> CRACKED_THRONE_STONE_BRICKS = block("cracked_throne_stone_bricks",
            () -> new Block(stone().lightLevel(s -> 5)));
    public static final RegistryObject<Block> CHISELED_THRONE_STONE = block("chiseled_throne_stone", () -> new Block(stone()));
    public static final RegistryObject<Block> ECLIPSE_THRONE_STONE = block("eclipse_throne_stone", () -> new Block(stone().lightLevel(s -> 8)));
    public static final RegistryObject<RotatedPillarBlock> THRONE_STONE_PILLAR = block("throne_stone_pillar", () -> new RotatedPillarBlock(stone()));

    // ---- Hollow obsidian ----
    public static final RegistryObject<Block> HOLLOW_OBSIDIAN = block("hollow_obsidian", () -> new Block(obsidian()));
    public static final RegistryObject<Block> POLISHED_HOLLOW_OBSIDIAN = block("polished_hollow_obsidian", () -> new Block(obsidian()));

    // ---- Throne gold ----
    public static final RegistryObject<Block> THRONE_GOLD_BLOCK = block("throne_gold_block",
            () -> new Block(stone().mapColor(MapColor.GOLD).sound(SoundType.METAL)));
    public static final RegistryObject<Block> THRONE_GOLD_TRIM = block("throne_gold_trim",
            () -> new Block(stone().mapColor(MapColor.GOLD).sound(SoundType.METAL)));

    // ---- Eclipse light ----
    public static final RegistryObject<Block> ECLIPSE_BRAZIER = block("eclipse_brazier",
            () -> new Block(stone().mapColor(MapColor.GOLD).sound(SoundType.METAL).lightLevel(s -> 15)));
    public static final RegistryObject<LanternBlock> ECLIPSE_LANTERN = block("eclipse_lantern",
            () -> new LanternBlock(Properties.copy(Blocks.LANTERN).mapColor(MapColor.GOLD).lightLevel(s -> 13)));

    // ---- Plants ----
    public static final RegistryObject<CarpetBlock> ASHEN_PETALS = block("ashen_petals",
            () -> new CarpetBlock(Properties.copy(Blocks.MOSS_CARPET).mapColor(MapColor.COLOR_PURPLE).sound(SoundType.PINK_PETALS)));
    public static final RegistryObject<FlowerBlock> OATH_THORN = block("oath_thorn",
            () -> new FlowerBlock(() -> net.minecraft.world.effect.MobEffects.WEAKNESS, 6,
                    Properties.copy(Blocks.LILY_OF_THE_VALLEY).mapColor(MapColor.COLOR_BLACK).lightLevel(s -> 3)));

    private static Properties stone() {
        return Properties.copy(Blocks.DEEPSLATE_BRICKS).mapColor(MapColor.COLOR_PURPLE).strength(3.0f, 9.0f).requiresCorrectToolForDrops();
    }

    private static Properties obsidian() {
        return Properties.copy(Blocks.OBSIDIAN).mapColor(MapColor.COLOR_BLACK).strength(8.0f, 600.0f);
    }

    /** Every Throne block that drops itself. */
    public static List<RegistryObject<? extends Block>> dropSelf() {
        return List.of(THRONE_STONE, THRONE_STONE_BRICKS, CRACKED_THRONE_STONE_BRICKS, CHISELED_THRONE_STONE, ECLIPSE_THRONE_STONE, THRONE_STONE_PILLAR,
                HOLLOW_OBSIDIAN, POLISHED_HOLLOW_OBSIDIAN, THRONE_GOLD_BLOCK, THRONE_GOLD_TRIM, ECLIPSE_BRAZIER, ECLIPSE_LANTERN, ASHEN_PETALS, OATH_THORN);
    }

    /** Every Throne block a pickaxe mines. */
    public static List<RegistryObject<? extends Block>> pickaxe() {
        return List.of(THRONE_STONE, THRONE_STONE_BRICKS, CRACKED_THRONE_STONE_BRICKS, CHISELED_THRONE_STONE, ECLIPSE_THRONE_STONE, THRONE_STONE_PILLAR,
                HOLLOW_OBSIDIAN, POLISHED_HOLLOW_OBSIDIAN, THRONE_GOLD_BLOCK, THRONE_GOLD_TRIM, ECLIPSE_BRAZIER);
    }
}

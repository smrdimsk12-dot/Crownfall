package com.crownfall.gametest;

import com.crownfall.Crownfall;
import com.crownfall.portal.PortalType;
import com.crownfall.registry.MaterialItems;
import com.crownfall.registry.ModItems;
import com.crownfall.registry.PortalBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.minecraftforge.gametest.GameTestHolder;
import net.minecraftforge.gametest.PrefixGameTestTemplate;

/** The dimension portals light with the previous tier's key item and not without it. */
@GameTestHolder(Crownfall.MOD_ID)
@PrefixGameTestTemplate(false)
public final class PortalGameTests {
    private static final String PLATFORM = "gametest_platform";
    private static final BlockPos FRAME_AT = new BlockPos(3, 2, 5);

    private PortalGameTests() {}

    /** A 4 wide, 5 tall frame in the x-y plane at z = 5; the opening is x 4..5, y 3..5. */
    private static void buildFrame(GameTestHelper h, PortalType t) {
        for (int x = 0; x < 4; x++) {
            for (int y = 0; y < 5; y++) {
                boolean border = x == 0 || x == 3 || y == 0 || y == 4;
                h.setBlock(FRAME_AT.offset(x, y, 0), border ? t.frame.get().defaultBlockState() : Blocks.AIR.defaultBlockState());
            }
        }
    }

    private static boolean lit(GameTestHelper h, PortalType t) {
        return h.getBlockState(new BlockPos(4, 3, 5)).is(t.portal.get()) && h.getBlockState(new BlockPos(5, 5, 5)).is(t.portal.get());
    }

    private static void use(GameTestHelper h, Player p, net.minecraft.world.item.Item item) {
        p.setItemInHand(InteractionHand.MAIN_HAND, new net.minecraft.world.item.ItemStack(item));
        h.useBlock(FRAME_AT, p);
    }

    @GameTest(template = PLATFORM)
    public static void verdantPortalNeedsTheKnightsSeal(GameTestHelper h) {
        PortalType t = PortalBlocks.VERDANT;
        buildFrame(h, t);
        Player p = h.makeMockPlayer();
        use(h, p, Items.STICK);
        h.assertTrue(!lit(h, t), "a stick does not light it");
        use(h, p, ModItems.SHARD_OF_WOOD.get());
        h.assertTrue(!lit(h, t), "the next tier's shard does not light the Verdant portal");
        use(h, p, ModItems.KNIGHTS_SEAL.get());
        h.assertTrue(lit(h, t), "the Knight's Seal lights it");
        h.succeed();
    }

    @GameTest(template = PLATFORM)
    public static void emberforgePortalNeedsTheShardOfWood(GameTestHelper h) {
        PortalType t = PortalBlocks.EMBERFORGE;
        buildFrame(h, t);
        Player p = h.makeMockPlayer();
        use(h, p, ModItems.KNIGHTS_SEAL.get());
        h.assertTrue(!lit(h, t), "the Knight's Seal does not light the Emberforge portal");
        use(h, p, ModItems.SHARD_OF_WOOD.get());
        h.assertTrue(lit(h, t), "the Shard of Wood lights it");
        h.succeed();
    }

    @GameTest(template = PLATFORM)
    public static void throneGateNeedsAllFiveShards(GameTestHelper h) {
        PortalType t = PortalBlocks.THRONE_GATE;
        buildFrame(h, t);
        Player p = h.makeMockPlayer();
        use(h, p, MaterialItems.HEART_OF_THE_END.get());
        h.assertTrue(!lit(h, t), "the Heart alone does not open the Throne Gate");
        p.getInventory().add(new net.minecraft.world.item.ItemStack(ModItems.SHARD_OF_WOOD.get()));
        p.getInventory().add(new net.minecraft.world.item.ItemStack(ModItems.SHARD_OF_FIRE.get()));
        p.getInventory().add(new net.minecraft.world.item.ItemStack(ModItems.SHARD_OF_WATER.get()));
        p.getInventory().add(new net.minecraft.world.item.ItemStack(ModItems.SHARD_OF_STONE.get()));
        use(h, p, MaterialItems.HEART_OF_THE_END.get());
        h.assertTrue(!lit(h, t), "four shards are not enough");
        p.getInventory().add(new net.minecraft.world.item.ItemStack(com.crownfall.registry.ModItems.SHARD_OF_SKY.get()));
        use(h, p, MaterialItems.HEART_OF_THE_END.get());
        h.assertTrue(lit(h, t), "all five shards and the Heart open it");
        h.succeed();
    }

    /** Every arrival hall can be built in its dimension (this also generates the dimension's chunks around the origin). */
    @GameTest(template = PLATFORM, timeoutTicks = 600)
    public static void arrivalHallsBuild(GameTestHelper h) {
        var server = h.getLevel().getServer();
        for (PortalType t : PortalBlocks.all()) {
            net.minecraft.server.level.ServerLevel level = server.getLevel(t.dimension);
            h.assertTrue(level != null, "dimension " + t.dimension.location() + " is loaded");
            BlockPos origin = com.crownfall.portal.PortalHub.ensure(level, t);
            h.assertTrue(level.getBlockState(origin.offset(0, 3, 0)).is(t.portal.get()), t.name + ": the return portal is lit");
            h.assertTrue(level.getBlockState(origin.offset(0, 1, 3)).isAir(), t.name + ": there is room to stand");
            h.assertTrue(level.getBlockState(origin.offset(0, 0, 3)).is(t.floor.get()), t.name + ": there is a floor");
        }
        h.succeed();
    }
}

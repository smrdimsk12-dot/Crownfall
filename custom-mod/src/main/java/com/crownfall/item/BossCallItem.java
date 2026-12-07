package com.crownfall.item;

import com.crownfall.entity.common.ArenaBoss;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

import javax.annotation.Nullable;
import java.util.List;
import java.util.function.BiPredicate;
import java.util.function.Supplier;

/**
 * Calls one of the 0.6 lore bosses: used on the ground in the right place, the boss arrives a few blocks away
 * and the arena is centred where it lands. Used up when the boss comes.
 */
public class BossCallItem extends Item {
    private final Supplier<? extends EntityType<? extends ArenaBoss>> boss;
    private final BiPredicate<ServerLevel, BlockPos> where;
    private final String key;

    public BossCallItem(Properties properties, Supplier<? extends EntityType<? extends ArenaBoss>> boss, BiPredicate<ServerLevel, BlockPos> where, String key) {
        super(properties);
        this.boss = boss;
        this.where = where;
        this.key = key;
    }

    public static boolean overworld(ServerLevel level, BlockPos pos) { return level.dimension() == Level.OVERWORLD; }
    public static boolean overworldNight(ServerLevel level, BlockPos pos) { return overworld(level, pos) && level.isNight(); }
    public static boolean hot(ServerLevel level, BlockPos pos) {
        return level.dimension() == Level.NETHER || level.dimension().location().getPath().equals("emberforge_highlands");
    }
    public static boolean necropolis(ServerLevel level, BlockPos pos) { return level.dimension().location().getPath().equals("hollow_necropolis"); }

    @Override
    public InteractionResult useOn(UseOnContext ctx) {
        if (!(ctx.getLevel() instanceof ServerLevel level) || ctx.getPlayer() == null) return InteractionResult.SUCCESS;
        Player player = ctx.getPlayer();
        BlockPos at = ctx.getClickedPos().above();
        ArenaBoss spawned = call(level, at, player);
        if (spawned != null && !player.getAbilities().instabuild) ctx.getItemInHand().shrink(1);
        return InteractionResult.CONSUME;
    }

    /** Calls the boss near {@code at}, or tells the player why not. Public for GameTests. */
    @Nullable
    public ArenaBoss call(ServerLevel level, BlockPos at, @Nullable Player player) {
        if (!where.test(level, at)) {
            if (player != null) player.displayClientMessage(Component.translatable(key + ".wrong_place").withStyle(ChatFormatting.GRAY), true);
            return null;
        }
        EntityType<? extends ArenaBoss> type = boss.get();
        if (!level.getEntities(type, new AABB(at).inflate(64), e -> e.isAlive()).isEmpty()) {
            if (player != null) player.displayClientMessage(Component.translatable("item.crownfall.boss_call.already").withStyle(ChatFormatting.GRAY), true);
            return null;
        }
        ArenaBoss b = type.create(level);
        if (b == null) return null;
        Vec3 look = player != null ? player.getLookAngle().multiply(1, 0, 1) : new Vec3(0, 0, 1);
        if (look.lengthSqr() < 0.01) look = new Vec3(0, 0, 1);
        look = look.normalize().scale(5);
        BlockPos spot = BlockPos.containing(at.getX() + 0.5 + look.x, at.getY(), at.getZ() + 0.5 + look.z);
        if (!level.getBlockState(spot).getCollisionShape(level, spot).isEmpty()) spot = at;
        b.moveTo(spot.getX() + 0.5, spot.getY(), spot.getZ() + 0.5, (float) Math.toDegrees(Math.atan2(-look.x, look.z)) + 180, 0);
        b.setHome(spot);
        b.setArenaCenter(at);
        b.finalizeSpawn(level, level.getCurrentDifficultyAt(spot), MobSpawnType.EVENT, null, null);
        level.addFreshEntity(b);
        level.playSound(null, at, SoundEvents.RAID_HORN.value(), SoundSource.HOSTILE, 2.0f, 0.8f);
        if (player != null) player.displayClientMessage(Component.translatable(key + ".called").withStyle(ChatFormatting.GOLD), true);
        return b;
    }

    @Override
    public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> tooltip, TooltipFlag flag) {
        tooltip.add(Component.translatable(key + ".desc").withStyle(ChatFormatting.GRAY, ChatFormatting.ITALIC));
        tooltip.add(Component.translatable(key + ".hint").withStyle(ChatFormatting.DARK_GRAY));
    }
}

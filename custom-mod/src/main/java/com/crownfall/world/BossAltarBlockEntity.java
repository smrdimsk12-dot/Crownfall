package com.crownfall.world;

import com.crownfall.Crownfall;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.LongTag;
import net.minecraft.nbt.Tag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.EntitySelector;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.registries.ForgeRegistries;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * Spawns {@code crownfall:<boss>} when a player is within {@link #TRIGGER_RANGE} blocks and no boss is alive, seals the
 * arena door while the fight runs (iron bars), re-arms when the boss vanishes without dying (wipe reset or despawn),
 * and when it dies unseals, places the reward chest and goes quiet for good.  An unknown boss id only logs once.
 */
public class BossAltarBlockEntity extends BlockEntity {
    public static final int TRIGGER_RANGE = 16;
    private static final int MISSING_TICKS = 200;
    public static final String BOSS_TAG = "crownfall_altar";

    private String boss = "";
    private String build = "";
    private float yaw;
    private boolean spent;
    private UUID bossId;
    private final List<BlockPos> sealed = new ArrayList<>();
    private int missing;
    private boolean warned;
    private boolean markersLooked;
    private BlockPos arenaCentre, arenaDoor;
    /** Rank of the Echo now fighting here (0 = none). */
    private int echoRank;

    public BossAltarBlockEntity(BlockPos pos, BlockState state) {
        super(WorldgenRegistries.BOSS_ALTAR_BE.get(), pos, state);
    }

    public void setup(String boss, String build, float yaw) {
        this.boss = boss;
        this.build = build;
        this.yaw = yaw;
        setChanged();
    }

    public String bossName() { return boss; }
    public boolean isSpent() { return spent; }
    public UUID currentBoss() { return bossId; }

    public static void serverTick(Level level, BlockPos pos, BlockState state, BossAltarBlockEntity be) {
        if (!(level instanceof ServerLevel server) || be.spent || be.boss.isEmpty() || server.getGameTime() % 10 != 0) return;
        be.tick(server);
    }

    void tick(ServerLevel level) {
        if (bossId != null) {
            Entity e = level.getEntity(bossId);
            if (e instanceof LivingEntity le && le.isAlive()) { missing = 0; return; }
            if (e != null) return; // dying: the death event finishes it
            if ((missing += 10) >= MISSING_TICKS) { // gone without a death: wipe reset or despawn, re-arm
                bossId = null;
                missing = 0;
                if (echoRank > 0) { // a failed Echo goes back to sleep; the real boss stays beaten
                    echoRank = 0;
                    spent = true;
                }
                unseal(level);
                setChanged();
            }
            return;
        }
        for (var p : level.players()) {
            if (!p.isSpectator() && wakesFor(level, p.getX(), p.getY(), p.getZ())) { trySpawn(level); return; }
        }
    }

    /**
     * True if a player standing here wakes the boss: within {@link #TRIGGER_RANGE} of the altar, or (big rooms such as
     * the cathedral crossing, whose door is 25 blocks from the altar) of the arena centre, or within 8 of its door, so
     * players never stand in an empty boss room (marko 2026-12-05). Public for GameTests.
     */
    public boolean wakesFor(ServerLevel level, double x, double y, double z) {
        if (near(worldPosition, x, y, z, TRIGGER_RANGE)) return true;
        if (!markersLooked) {
            markersLooked = true;
            arenaCentre = ArenaMarkers.first(level, worldPosition, "arena:center");
            arenaDoor = ArenaMarkers.first(level, worldPosition, "arena:door");
        }
        return (arenaCentre != null && near(arenaCentre, x, y, z, TRIGGER_RANGE)) || (arenaDoor != null && near(arenaDoor, x, y, z, 8));
    }

    private static boolean near(BlockPos p, double x, double y, double z, double r) {
        double dx = p.getX() + 0.5 - x, dy = p.getY() + 0.5 - y, dz = p.getZ() + 0.5 - z;
        return dx * dx + dy * dy + dz * dz <= r * r;
    }

    /** Spawns the boss now if it is not alive.  Returns it, or null (unknown boss id, already alive, spent). */
    public Mob trySpawn(ServerLevel level) {
        if (spent || bossId != null) return null;
        Mob mob = MarkerHandler.createMob(level, boss);
        if (mob == null) {
            if (!warned) {
                warned = true;
                Crownfall.LOGGER.warn("Boss altar at {}: no entity '{}' yet, nothing spawned", worldPosition, boss);
            }
            return null;
        }
        mob.moveTo(worldPosition.getX() + 0.5, worldPosition.getY(), worldPosition.getZ() + 0.5, yaw, 0);
        mob.setYHeadRot(yaw);
        mob.finalizeSpawn(level, level.getCurrentDifficultyAt(worldPosition), MobSpawnType.STRUCTURE, null, null);
        mob.setPersistenceRequired();
        mob.getPersistentData().putLong(BOSS_TAG, worldPosition.asLong());
        try {
            mob.getClass().getMethod("setHome", BlockPos.class).invoke(mob, worldPosition);
        } catch (ReflectiveOperationException ignored) {
            // not a Crownfall boss with a home point
        }
        level.addFreshEntity(mob);
        bossId = mob.getUUID();
        missing = 0;
        seal(level);
        setChanged();
        return mob;
    }

    // ------------------------------------------------------------------ Echoes

    public static final String ECHO_RECORD = "crownfall_echo_ranks";

    public boolean isEchoRunning() { return echoRank > 0 && bossId != null; }
    public int echoRank() { return echoRank; }

    /** The highest Echo rank this player has beaten for a boss (kept through death). */
    public static int echoRecord(net.minecraft.world.entity.player.Player p, String boss) {
        return p.getPersistentData().getCompound(net.minecraft.world.entity.player.Player.PERSISTED_NBT_TAG).getCompound(ECHO_RECORD).getInt(boss);
    }

    public static void setEchoRecord(net.minecraft.world.entity.player.Player p, String boss, int rank) {
        CompoundTag persisted = p.getPersistentData().getCompound(net.minecraft.world.entity.player.Player.PERSISTED_NBT_TAG);
        CompoundTag record = persisted.getCompound(ECHO_RECORD);
        record.putInt(boss, Math.max(rank, record.getInt(boss)));
        persisted.put(ECHO_RECORD, record);
        p.getPersistentData().put(net.minecraft.world.entity.player.Player.PERSISTED_NBT_TAG, persisted);
    }

    /** A Remembrance Candle lit on this altar: call the beaten boss back as an Echo of the player's next rank. */
    public net.minecraft.network.chat.Component startEcho(ServerLevel level, net.minecraft.world.entity.player.Player player) {
        if (!spent) return net.minecraft.network.chat.Component.translatable("boss.crownfall.echo.not_beaten");
        if (bossId != null) return net.minecraft.network.chat.Component.translatable("boss.crownfall.echo.busy");
        int rank = Math.min(com.crownfall.entity.common.BossFury.MAX_ECHO_RANK, echoRecord(player, boss) + 1);
        spent = false;
        echoRank = rank;
        Mob mob = trySpawn(level);
        if (mob == null) {
            spent = true;
            echoRank = 0;
            return net.minecraft.network.chat.Component.translatable("boss.crownfall.echo.busy");
        }
        com.crownfall.entity.common.BossFury.makeEcho(mob, rank);
        level.sendParticles(net.minecraft.core.particles.ParticleTypes.SOUL, worldPosition.getX() + 0.5, worldPosition.getY() + 1.2,
                worldPosition.getZ() + 0.5, 40, 0.6, 0.8, 0.6, 0.02);
        level.playSound(null, worldPosition, net.minecraft.sounds.SoundEvents.BELL_RESONATE, net.minecraft.sounds.SoundSource.HOSTILE, 1.5f, 0.6f);
        setChanged();
        return net.minecraft.network.chat.Component.translatable("boss.crownfall.echo.called",
                net.minecraft.network.chat.Component.translatable("boss.crownfall.echo.rank." + rank));
    }

    /** Echo won: every player near the altar climbs to this rank and gets Echo Shards. */
    private void rewardEcho(ServerLevel level) {
        int shards = echoRank * 2;
        for (var p : level.players()) {
            if (p.isSpectator() || p.distanceToSqr(worldPosition.getX() + 0.5, worldPosition.getY(), worldPosition.getZ() + 0.5) > 48 * 48) continue;
            setEchoRecord(p, boss, echoRank);
            net.minecraftforge.items.ItemHandlerHelper.giveItemToPlayer(p, new net.minecraft.world.item.ItemStack(com.crownfall.registry.ModItems.ECHO_SHARD.get(), shards));
            p.displayClientMessage(net.minecraft.network.chat.Component.translatable("boss.crownfall.echo.won",
                    net.minecraft.network.chat.Component.translatable("boss.crownfall.echo.rank." + echoRank)), false);
        }
    }

    /** Called from the death event of the boss this altar spawned. */
    public void onBossDied(ServerLevel level) {
        if (echoRank > 0) {
            rewardEcho(level);
            echoRank = 0;
        }
        spent = true;
        bossId = null;
        unseal(level);
        BlockPos chest = ArenaMarkers.first(level, worldPosition, "reward_chest");
        if (chest != null) {
            BlockPos centre = ArenaMarkers.first(level, worldPosition, "arena:center");
            MarkerHandler.placeRewardChest(level, chest, build, centre);
        }
        setChanged();
    }

    private void seal(ServerLevel level) {
        unseal(level);
        BlockPos door = ArenaMarkers.first(level, worldPosition, "arena:door");
        if (door == null) return;
        List<BlockPos> best = null;
        for (boolean alongX : new boolean[]{true, false}) {
            List<BlockPos> cells = opening(level, door, alongX);
            if (cells != null && (best == null || cells.size() < best.size())) best = cells;
        }
        if (best == null) return;
        for (BlockPos p : best) {
            if (level.getBlockState(p).isAir()) {
                level.setBlock(p, Blocks.IRON_BARS.defaultBlockState(), 3);
                sealed.add(p);
            }
        }
    }

    /** The air cells of the doorway through {@code door} along an axis: up to 7 wide and 8 tall, bounded by solid blocks. */
    private static List<BlockPos> opening(ServerLevel level, BlockPos door, boolean alongX) {
        int dx = alongX ? 1 : 0, dz = alongX ? 0 : 1;
        List<BlockPos> cells = new ArrayList<>();
        for (int sign : new int[]{1, -1}) {
            int i = sign == 1 ? 0 : 1;
            for (; i <= 4; i++) {
                BlockPos p = door.offset(sign * i * dx, 0, sign * i * dz);
                if (!level.getBlockState(p).getCollisionShape(level, p).isEmpty()) break;
                if (i == 4) return null; // open space, not a doorway
                for (int h = 0; h < 8; h++) {
                    BlockPos q = p.above(h);
                    if (!level.getBlockState(q).getCollisionShape(level, q).isEmpty()) break;
                    cells.add(q);
                }
            }
        }
        return cells.isEmpty() ? null : cells;
    }

    private void unseal(ServerLevel level) {
        for (BlockPos p : sealed) {
            if (level.getBlockState(p).is(Blocks.IRON_BARS)) level.setBlock(p, Blocks.AIR.defaultBlockState(), 3);
        }
        sealed.clear();
    }

    @Override
    protected void saveAdditional(CompoundTag tag) {
        super.saveAdditional(tag);
        tag.putString("Boss", boss);
        tag.putString("Build", build);
        tag.putFloat("Yaw", yaw);
        tag.putBoolean("Spent", spent);
        tag.putInt("EchoRank", echoRank);
        if (bossId != null) tag.putUUID("BossId", bossId);
        ListTag l = new ListTag();
        for (BlockPos p : sealed) l.add(LongTag.valueOf(p.asLong()));
        tag.put("Sealed", l);
    }

    @Override
    public void load(CompoundTag tag) {
        super.load(tag);
        boss = tag.getString("Boss");
        build = tag.getString("Build");
        yaw = tag.getFloat("Yaw");
        spent = tag.getBoolean("Spent");
        echoRank = tag.getInt("EchoRank");
        bossId = tag.hasUUID("BossId") ? tag.getUUID("BossId") : null;
        sealed.clear();
        for (Tag t : tag.getList("Sealed", Tag.TAG_LONG)) sealed.add(BlockPos.of(((LongTag) t).getAsLong()));
    }
}

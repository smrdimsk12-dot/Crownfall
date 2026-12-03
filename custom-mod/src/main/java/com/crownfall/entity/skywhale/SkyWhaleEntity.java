package com.crownfall.entity.skywhale;

import com.crownfall.Crownfall;
import com.crownfall.entity.CrownfallAnimations;
import com.crownfall.registry.ModItems;
import com.crownfall.registry.ModSounds;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.SpawnGroupData;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.items.ItemHandlerHelper;
import org.jetbrains.annotations.Nullable;
import software.bernie.geckolib.animatable.GeoEntity;
import software.bernie.geckolib.core.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.core.animation.AnimatableManager;
import software.bernie.geckolib.core.animation.AnimationController;
import software.bernie.geckolib.core.animation.RawAnimation;
import software.bernie.geckolib.core.object.PlayState;
import software.bernie.geckolib.util.GeckoLibUtil;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/**
 * Sky whales (sky-whale.md): the Shattered Sky's gentle giants. Never hostile. They drift in slow,
 * wide loops between the islands, turning gently (a few degrees a second), now and then sing or roll
 * lazily. Their back is solid: a player who lands on it rides along (up to four at once; sneak to get
 * off), and the whale greets them. A rider who stays long enough may be given a Whale-Song Shell.
 * A calf is the same model at half size.
 */
public class SkyWhaleEntity extends PathfinderMob implements GeoEntity {
    public static final double SPEED = 0.08;
    public static final float TURN_PER_TICK = 0.5f;
    public static final int MAX_RIDERS = 4;
    /** Every this many ticks a rider has ridden, a 1-in-SHELL_CHANCE chance the whale gives its shell. */
    public static final int SHELL_INTERVAL = 1200;
    public static final int SHELL_CHANCE = 8;

    private static final EntityDataAccessor<Boolean> DATA_CALF = SynchedEntityData.defineId(SkyWhaleEntity.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Boolean> DATA_SWIMMING = SynchedEntityData.defineId(SkyWhaleEntity.class, EntityDataSerializers.BOOLEAN);
    private static final RawAnimation SWIM = RawAnimation.begin().thenLoop("animation.sky_whale.swim");
    private static final RawAnimation FLOAT = RawAnimation.begin().thenLoop("animation.sky_whale.idle_float");

    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);
    @Nullable private Vec3 wanted;
    private int restTicks;
    private int turnAnimCooldown;
    private int actionCooldown = 200;
    private boolean shellGiven;
    private final Map<UUID, Integer> rideTicks = new HashMap<>();
    /** When each recent rider got off (game time), so stepping off the back doesn't put them straight back on. */
    private final Map<UUID, Long> leftAt = new HashMap<>();

    public SkyWhaleEntity(EntityType<? extends PathfinderMob> type, Level level) {
        super(type, level);
        setNoGravity(true);
        setPersistenceRequired();
        xpReward = 0;
    }

    public static AttributeSupplier.Builder createAttributes() {
        return PathfinderMob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 120)
                .add(Attributes.ARMOR, 4)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1.0)
                .add(Attributes.MOVEMENT_SPEED, SPEED)
                .add(Attributes.FLYING_SPEED, SPEED);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(DATA_CALF, false);
        entityData.define(DATA_SWIMMING, false);
    }

    /** True while it swims somewhere (false while it hangs in the air). Synced for the animation. */
    public boolean isDrifting() { return entityData.get(DATA_SWIMMING); }

    public boolean isCalf() { return entityData.get(DATA_CALF); }

    public void setCalf(boolean calf) {
        entityData.set(DATA_CALF, calf);
        refreshDimensions();
    }

    @Override
    public EntityDimensions getDimensions(Pose pose) {
        EntityDimensions d = super.getDimensions(pose);
        return isCalf() ? d.scale(0.5f) : d;
    }

    @Override
    public void onSyncedDataUpdated(EntityDataAccessor<?> key) {
        super.onSyncedDataUpdated(key);
        if (DATA_CALF.equals(key)) refreshDimensions();
    }

    @Override
    public SpawnGroupData finalizeSpawn(ServerLevelAccessor level, DifficultyInstance difficulty, MobSpawnType reason,
                                        @Nullable SpawnGroupData data, @Nullable CompoundTag tag) {
        if (reason == MobSpawnType.NATURAL && random.nextFloat() < 0.2f) setCalf(true);
        return super.finalizeSpawn(level, difficulty, reason, data, tag);
    }

    /** Spawns in open air only: the whole body must fit. */
    public static boolean checkWhaleSpawnRules(EntityType<SkyWhaleEntity> type, LevelAccessor level, MobSpawnType reason, BlockPos pos, RandomSource random) {
        AABB box = type.getDimensions().makeBoundingBox(pos.getX() + 0.5, pos.getY() + 4, pos.getZ() + 0.5).inflate(1);
        return level.noCollision(box) && level.getBlockState(pos.below()).isAir();
    }

    // ---------------------------------------------------------------- a gentle giant

    @Override public boolean removeWhenFarAway(double distance) { return false; }
    @Override public boolean isPushable() { return false; }
    @Override public boolean isPushedByFluid() { return false; }
    @Override public boolean canBeCollidedWith() { return isAlive(); } // the back is walkable
    @Override public boolean causeFallDamage(float distance, float multiplier, DamageSource source) { return false; }
    @Override protected void checkFallDamage(double y, boolean onGround, net.minecraft.world.level.block.state.BlockState state, BlockPos pos) {}
    @Override public boolean canBeLeashed(Player player) { return false; }

    @Override
    protected ResourceLocation getDefaultLootTable() {
        return ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, "entities/sky_whale");
    }

    // ---------------------------------------------------------------- riders

    @Override
    protected boolean canAddPassenger(Entity passenger) {
        return passenger instanceof Player && getPassengers().size() < MAX_RIDERS && !isCalf();
    }

    @Override public boolean shouldRiderSit() { return false; }
    @Override @Nullable public net.minecraft.world.entity.LivingEntity getControllingPassenger() { return null; }

    @Override
    public double getPassengersRidingOffset() {
        return getBbHeight();
    }

    @Override
    protected void positionRider(Entity passenger, MoveFunction move) {
        if (!hasPassenger(passenger)) return;
        int i = getPassengers().indexOf(passenger);
        // Riders stand in the garden, spread along the back: two in front, two behind.
        double along = (i < 2 ? 0.8 : -0.8);
        double side = (i % 2 == 0 ? 0.6 : -0.6);
        float yaw = getYRot() * Mth.DEG_TO_RAD;
        double fx = -Mth.sin(yaw), fz = Mth.cos(yaw);
        double x = getX() + fx * along - fz * side;
        double z = getZ() + fz * along + fx * side;
        move.accept(passenger, x, getY() + getPassengersRidingOffset(), z);
    }

    @Override
    public InteractionResult mobInteract(Player player, InteractionHand hand) {
        if (!level().isClientSide && canAddPassenger(player) && player.startRiding(this)) return InteractionResult.SUCCESS;
        return super.mobInteract(player, hand);
    }

    @Override
    protected void addPassenger(Entity passenger) {
        super.addPassenger(passenger);
        if (!level().isClientSide) triggerAnim("action", "greet");
    }

    @Override
    protected void removePassenger(Entity passenger) {
        super.removePassenger(passenger);
        rideTicks.remove(passenger.getUUID());
        leftAt.put(passenger.getUUID(), level().getGameTime());
    }

    /** A player who lands on the back rides along. Public for GameTests. */
    public int pickUpLandedPlayers() {
        if (isCalf()) return 0;
        AABB top = getBoundingBox().move(0, getBbHeight(), 0).setMaxY(getBoundingBox().maxY + 0.6).setMinY(getBoundingBox().maxY - 0.1);
        int n = 0;
        for (Player p : level().getEntitiesOfClass(Player.class, top, p -> p.isAlive() && !p.isSpectator() && !p.isPassenger() && !p.isShiftKeyDown()
                && level().getGameTime() - leftAt.getOrDefault(p.getUUID(), -1000L) > 100)) {
            if (canAddPassenger(p) && p.startRiding(this)) n++;
        }
        return n;
    }

    private void tickRiders() {
        for (Entity e : getPassengers()) {
            if (!(e instanceof Player p)) continue;
            int t = rideTicks.merge(p.getUUID(), 1, Integer::sum);
            if (!shellGiven && t % SHELL_INTERVAL == 0 && random.nextInt(SHELL_CHANCE) == 0) giveShell(p);
        }
    }

    /** The whale's rare gift to someone who rides it a while. Public for GameTests. */
    public void giveShell(Player p) {
        shellGiven = true;
        ItemHandlerHelper.giveItemToPlayer(p, new ItemStack(ModItems.WHALE_SONG_SHELL.get()));
        triggerAnim("action", "sing");
    }

    // ---------------------------------------------------------------- drifting

    @Override
    protected void customServerAiStep() {
        super.customServerAiStep();
        if (turnAnimCooldown > 0) turnAnimCooldown--;
        if (actionCooldown > 0) actionCooldown--;
        if (tickCount % 5 == 0) pickUpLandedPlayers();
        tickRiders();

        if (restTicks > 0) {
            restTicks--;
            setDeltaMovement(getDeltaMovement().scale(0.9));
        } else {
            if (wanted == null || position().distanceToSqr(wanted) < 9 || horizontalCollision || verticalCollision) pickDestination();
            if (wanted != null) swimToward(wanted);
        }
        entityData.set(DATA_SWIMMING, restTicks <= 0 && wanted != null);

        if (actionCooldown <= 0) {
            actionCooldown = 600 + random.nextInt(900);
            if (random.nextBoolean()) triggerAnim("action", "sing");
            else if (getPassengers().isEmpty()) triggerAnim("action", "roll"); // only with nobody on its back
        }
    }

    private void pickDestination() {
        for (int i = 0; i < 8; i++) {
            double ang = random.nextDouble() * Math.PI * 2;
            double dist = 20 + random.nextDouble() * 24;
            Vec3 to = position().add(Math.cos(ang) * dist, (random.nextDouble() - 0.5) * 8, Math.sin(ang) * dist);
            if (to.y < level().getMinBuildHeight() + 8 || to.y > level().getMaxBuildHeight() - 8) continue;
            if (!level().noCollision(this, getBoundingBox().move(to.subtract(position())).inflate(1))) continue;
            if (level().clip(new net.minecraft.world.level.ClipContext(position(), to, net.minecraft.world.level.ClipContext.Block.COLLIDER,
                    net.minecraft.world.level.ClipContext.Fluid.NONE, this)).getType() != net.minecraft.world.phys.HitResult.Type.MISS) continue;
            wanted = to;
            return;
        }
        wanted = null;
        restTicks = 100; // nowhere clear to go: hang in the air a while
    }

    /** Turns at most TURN_PER_TICK degrees a tick (10° a second: everything slow) and swims forward. */
    private void swimToward(Vec3 to) {
        double dx = to.x - getX(), dz = to.z - getZ();
        float target = (float) (Mth.atan2(dz, dx) * Mth.RAD_TO_DEG) - 90f;
        float diff = Mth.wrapDegrees(target - getYRot());
        if (Math.abs(diff) > 30 && turnAnimCooldown <= 0) {
            triggerAnim("action", "turn");
            turnAnimCooldown = 80;
        }
        float yaw = getYRot() + Mth.clamp(diff, -TURN_PER_TICK, TURN_PER_TICK);
        setYRot(yaw);
        yBodyRot = yaw;
        yHeadRot = yaw;
        double speed = SPEED * (isCalf() ? 1.2 : 1.0) * (Math.abs(diff) > 60 ? 0.4 : 1.0);
        double vy = Mth.clamp((to.y - getY()) * 0.02, -0.03, 0.03);
        float r = yaw * Mth.DEG_TO_RAD;
        setDeltaMovement(-Mth.sin(r) * speed, vy, Mth.cos(r) * speed);
    }

    @Override
    public void travel(Vec3 input) {
        if (isControlledByLocalInstance()) move(MoverType.SELF, getDeltaMovement()); // no gravity, no air drag: it glides
        calculateEntityAnimation(false);
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putBoolean("Calf", isCalf());
        tag.putBoolean("ShellGiven", shellGiven);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        setCalf(tag.getBoolean("Calf"));
        shellGiven = tag.getBoolean("ShellGiven");
    }

    @Override protected SoundEvent getAmbientSound() { return null; } // the animations breathe and sing
    @Override protected SoundEvent getHurtSound(DamageSource source) { return ModSounds.SKY_WHALE_BREATH.get(); }
    @Override protected SoundEvent getDeathSound() { return ModSounds.SKY_WHALE_SONG.get(); }
    @Override protected float getSoundVolume() { return 3.0f; }
    @Override public float getVoicePitch() { return isCalf() ? 1.3f : 0.8f; }

    // ---------------------------------------------------------------- GeckoLib

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
        controllers.add(new AnimationController<>(this, "base", 20, state ->
                state.setAndContinue(isDrifting() ? SWIM : FLOAT)).setSoundKeyframeHandler(CrownfallAnimations::playKeyframeSound));
        AnimationController<SkyWhaleEntity> action = new AnimationController<>(this, "action", 20, state -> PlayState.STOP);
        for (String a : List.of("turn", "sing", "roll", "greet")) {
            action.triggerableAnim(a, RawAnimation.begin().thenPlay("animation.sky_whale." + a));
        }
        action.setSoundKeyframeHandler(CrownfallAnimations::playKeyframeSound);
        controllers.add(action);
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return cache;
    }
}

package com.crownfall.entity.goat;

import com.crownfall.Crownfall;
import com.crownfall.entity.CrownfallAnimations;
import com.crownfall.registry.ModEntities;
import com.crownfall.registry.NpcItems;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.SpawnGroupData;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.BreedGoal;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.FollowParentGoal;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.PanicGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.TemptGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.common.IForgeShearable;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import software.bernie.geckolib.animatable.GeoEntity;
import software.bernie.geckolib.core.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.core.animation.Animation;
import software.bernie.geckolib.core.animation.AnimatableManager;
import software.bernie.geckolib.core.animation.AnimationController;
import software.bernie.geckolib.core.animation.RawAnimation;
import software.bernie.geckolib.core.object.PlayState;
import software.bernie.geckolib.util.GeckoLibUtil;

import java.util.EnumSet;
import java.util.List;

/**
 * Cliff goat (cliff-goat.md): a shaggy mountain goat that leaps between ledges. Neutral: it ignores you until
 * you hit it, then it lowers its head and charges (knockback, little damage). Shear it for Cliff goat fleece
 * (it regrows in about ten minutes) or milk it with a bucket. 15 % are the chestnut variant. Breeds with wheat.
 */
public class CliffGoatEntity extends Animal implements GeoEntity, IForgeShearable {
    public static final int REGROW_TICKS = 12000;
    private static final EntityDataAccessor<Boolean> DATA_BROWN = SynchedEntityData.defineId(CliffGoatEntity.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Boolean> DATA_SHEARED = SynchedEntityData.defineId(CliffGoatEntity.class, EntityDataSerializers.BOOLEAN);

    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);
    private int regrow;

    public CliffGoatEntity(EntityType<? extends Animal> type, Level level) {
        super(type, level);
        setMaxUpStep(1.0f);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Animal.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 14)
                .add(Attributes.MOVEMENT_SPEED, 0.22)
                .add(Attributes.ATTACK_DAMAGE, 2)
                .add(Attributes.ATTACK_KNOCKBACK, 1.5)
                .add(Attributes.FOLLOW_RANGE, 16);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(DATA_BROWN, false);
        entityData.define(DATA_SHEARED, false);
    }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(0, new FloatGoal(this));
        goalSelector.addGoal(1, new MeleeAttackGoal(this, 1.5, true));
        goalSelector.addGoal(2, new BreedGoal(this, 1.0));
        goalSelector.addGoal(3, new TemptGoal(this, 1.1, Ingredient.of(Items.WHEAT), false));
        goalSelector.addGoal(4, new FollowParentGoal(this, 1.1));
        goalSelector.addGoal(5, new LedgeLeapGoal());
        goalSelector.addGoal(6, new WaterAvoidingRandomStrollGoal(this, 0.9));
        goalSelector.addGoal(7, new LookAtPlayerGoal(this, Player.class, 6.0f));
        goalSelector.addGoal(8, new RandomLookAroundGoal(this));
        targetSelector.addGoal(1, new HurtByTargetGoal(this));
    }

    // ---------------------------------------------------------------- variants and fleece

    public boolean isBrown() { return entityData.get(DATA_BROWN); }
    public void setBrown(boolean brown) { entityData.set(DATA_BROWN, brown); }
    public boolean isSheared() { return entityData.get(DATA_SHEARED); }
    public void setSheared(boolean sheared) {
        entityData.set(DATA_SHEARED, sheared);
        regrow = sheared ? REGROW_TICKS : 0;
    }
    public String textureName() { return isBrown() ? "cliff_goat_brown" : "cliff_goat"; }

    @Override
    public SpawnGroupData finalizeSpawn(ServerLevelAccessor level, DifficultyInstance difficulty, MobSpawnType reason,
                                        @Nullable SpawnGroupData data, @Nullable CompoundTag tag) {
        setBrown(random.nextFloat() < 0.15f);
        if (data instanceof AgeableMobGroupData) return super.finalizeSpawn(level, difficulty, reason, data, tag);
        return super.finalizeSpawn(level, difficulty, reason, new AgeableMobGroupData(0.2f), tag);
    }

    @Override
    public boolean isShearable(@NotNull ItemStack item, Level level, BlockPos pos) {
        return isAlive() && !isSheared() && !isBaby();
    }

    @NotNull
    @Override
    public List<ItemStack> onSheared(@Nullable Player player, @NotNull ItemStack item, Level level, BlockPos pos, int fortune) {
        level.playSound(null, this, SoundEvents.SHEEP_SHEAR, player == null ? SoundSource.BLOCKS : SoundSource.PLAYERS, 1.0f, 1.0f);
        if (!level.isClientSide) {
            setSheared(true);
            triggerAnim("action", "sheared_shake");
        }
        return List.of(new ItemStack(NpcItems.CLIFF_GOAT_FLEECE.get(), 1 + random.nextInt(2) + (fortune > 0 ? 1 : 0)));
    }

    @Override
    public void aiStep() {
        super.aiStep();
        if (!level().isClientSide && regrow > 0 && --regrow == 0) entityData.set(DATA_SHEARED, false);
    }

    @Override
    public InteractionResult mobInteract(Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (stack.is(Items.BUCKET) && !isBaby()) {
            player.playSound(SoundEvents.GOAT_MILK, 1.0f, 1.0f);
            player.setItemInHand(hand, net.minecraft.world.item.ItemUtils.createFilledResult(stack, player, Items.MILK_BUCKET.getDefaultInstance()));
            return InteractionResult.sidedSuccess(level().isClientSide);
        }
        return super.mobInteract(player, hand);
    }

    // ---------------------------------------------------------------- combat

    @Override
    public boolean doHurtTarget(Entity target) {
        boolean hit = super.doHurtTarget(target);
        if (hit && !level().isClientSide) triggerAnim("action", "headbutt");
        return hit;
    }

    @Override public boolean isFood(ItemStack stack) { return stack.is(Items.WHEAT); }

    @Override
    public @Nullable AgeableMob getBreedOffspring(ServerLevel level, AgeableMob other) {
        CliffGoatEntity kid = ModEntities.CLIFF_GOAT.get().create(level);
        if (kid != null) kid.setBrown(other instanceof CliffGoatEntity o && (o.isBrown() || isBrown()) && random.nextBoolean());
        return kid;
    }

    @Override protected int calculateFallDamage(float distance, float multiplier) { return super.calculateFallDamage(distance, multiplier) - 10; }

    @Override
    protected ResourceLocation getDefaultLootTable() {
        return ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, "entities/cliff_goat");
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putBoolean("Brown", isBrown());
        tag.putBoolean("Sheared", isSheared());
        tag.putInt("Regrow", regrow);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        setBrown(tag.getBoolean("Brown"));
        entityData.set(DATA_SHEARED, tag.getBoolean("Sheared"));
        regrow = tag.getInt("Regrow");
    }

    // ---------------------------------------------------------------- death and sound

    @Override
    protected void tickDeath() {
        ++deathTime;
        if (deathTime >= 25 && !level().isClientSide && !isRemoved()) {
            level().broadcastEntityEvent(this, (byte) 60);
            remove(RemovalReason.KILLED);
        }
    }

    @Override protected SoundEvent getAmbientSound() { return com.crownfall.registry.ModSounds.CLIFF_GOAT_BLEAT.get(); }
    @Override protected SoundEvent getHurtSound(DamageSource source) { return SoundEvents.GOAT_HURT; }
    @Override protected SoundEvent getDeathSound() { return SoundEvents.GOAT_DEATH; }

    // ---------------------------------------------------------------- GeckoLib

    private static RawAnimation anim(String name, boolean loop) {
        String full = "animation.cliff_goat." + name;
        return loop ? RawAnimation.begin().thenLoop(full) : RawAnimation.begin().thenPlayAndHold(full);
    }

    private static RawAnimation once(String name) {
        return RawAnimation.begin().then("animation.cliff_goat." + name, Animation.LoopType.PLAY_ONCE);
    }

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
        controllers.add(new AnimationController<CliffGoatEntity>(this, "base", 5, state -> {
            if (isDeadOrDying()) return state.setAndContinue(anim("death", false));
            if (state.isMoving()) return state.setAndContinue(anim(isAggressive() ? "charge" : "walk", true));
            return state.setAndContinue(anim("idle", true));
        }).setSoundKeyframeHandler(CrownfallAnimations::playKeyframeSound));
        controllers.add(new AnimationController<CliffGoatEntity>(this, "action", 3, state -> PlayState.STOP)
                .triggerableAnim("leap", once("leap"))
                .triggerableAnim("headbutt", once("headbutt"))
                .triggerableAnim("bleat", once("bleat"))
                .triggerableAnim("sheared_shake", once("sheared_shake"))
                .setSoundKeyframeHandler(CrownfallAnimations::playKeyframeSound));
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() { return cache; }

    /** Mountain spawns: any solid ground that is open to the sky or dim, not only grass. */
    public static boolean checkGoatSpawnRules(EntityType<CliffGoatEntity> type, LevelAccessor level, MobSpawnType reason, BlockPos pos, RandomSource random) {
        if (reason == MobSpawnType.SPAWNER) return true;
        BlockPos below = pos.below();
        return level.getBlockState(below).isFaceSturdy(level, below, net.minecraft.core.Direction.UP) && level.getRawBrightness(pos, 0) > 8;
    }

    // ---------------------------------------------------------------- ledge leaping

    /** Now and then looks for a ledge up to 3 blocks up or 5 across and jumps to it. */
    private final class LedgeLeapGoal extends Goal {
        private BlockPos target;

        LedgeLeapGoal() { setFlags(EnumSet.of(Flag.JUMP, Flag.MOVE)); }

        @Override
        public boolean canUse() {
            if (!onGround() || isBaby() || isInWaterOrBubble() || getTarget() != null || random.nextInt(160) != 0) return false;
            target = findLedge();
            return target != null;
        }

        @Nullable
        private BlockPos findLedge() {
            for (int tries = 0; tries < 8; tries++) {
                int dx = random.nextInt(11) - 5, dz = random.nextInt(11) - 5, dy = random.nextInt(5) - 1;
                if (dx * dx + dz * dz < 4 || dx * dx + dz * dz > 25) continue;
                BlockPos p = blockPosition().offset(dx, dy, dz);
                if (level().getBlockState(p.below()).isFaceSturdy(level(), p.below(), net.minecraft.core.Direction.UP)
                        && level().getBlockState(p).getCollisionShape(level(), p).isEmpty()
                        && level().getBlockState(p.above()).getCollisionShape(level(), p.above()).isEmpty()) return p;
            }
            return null;
        }

        @Override
        public void start() {
            Vec3 to = Vec3.atBottomCenterOf(target).subtract(position());
            double flat = Math.sqrt(to.x * to.x + to.z * to.z);
            double vy = to.y > 0.5 ? 0.62 + 0.07 * to.y : 0.5;
            double ticks = Math.max(8, 2 * vy / 0.08);
            double h = Math.min(0.5, flat / ticks);
            Vec3 dir = flat < 1.0e-4 ? Vec3.ZERO : new Vec3(to.x / flat, 0, to.z / flat);
            lookAt(net.minecraft.commands.arguments.EntityAnchorArgument.Anchor.EYES, Vec3.atBottomCenterOf(target));
            setDeltaMovement(dir.x * h, vy, dir.z * h);
            hasImpulse = true;
            triggerAnim("action", "leap");
        }

        @Override public boolean canContinueToUse() { return false; }
    }
}

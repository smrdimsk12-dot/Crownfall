package com.crownfall.entity.npc;

import com.crownfall.Crownfall;
import com.crownfall.entity.CrownfallAnimations;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import software.bernie.geckolib.animatable.GeoEntity;
import software.bernie.geckolib.core.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.core.animation.AnimatableManager;
import software.bernie.geckolib.core.animation.AnimationController;
import software.bernie.geckolib.core.animation.RawAnimation;
import software.bernie.geckolib.core.object.PlayState;
import software.bernie.geckolib.util.GeckoLibUtil;

import java.util.List;

/**
 * Base for Crownfall's story characters (Ser Aldric, Caedmon, Elowen): never hostile, invulnerable, never
 * despawn. Right-click shows the next of their lines (translation keys {@code dialogue.crownfall.<id>.<n>},
 * numbered from 1) and plays a short talking animation. A "scene" is an animation the code forces for a
 * while (the ending: appear, run_to, hug, fade); commands and structures start them with {@link #setScene}.
 */
public abstract class NpcEntity extends PathfinderMob implements GeoEntity {
    private static final EntityDataAccessor<String> DATA_SCENE = SynchedEntityData.defineId(NpcEntity.class, EntityDataSerializers.STRING);

    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);
    private final String id;
    private int lineIndex;
    private int sceneTicks;

    protected NpcEntity(EntityType<? extends PathfinderMob> type, Level level, String id) {
        super(type, level);
        this.id = id;
        setInvulnerable(true);
        setPersistenceRequired();
    }

    public static AttributeSupplier.Builder createAttributes() {
        return PathfinderMob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 20)
                .add(Attributes.MOVEMENT_SPEED, 0.23)
                .add(Attributes.FOLLOW_RANGE, 16);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(DATA_SCENE, "");
    }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(0, new FloatGoal(this));
        goalSelector.addGoal(5, new LookAtPlayerGoal(this, Player.class, 8.0f));
        goalSelector.addGoal(6, new RandomLookAroundGoal(this));
        if (wanders()) goalSelector.addGoal(4, new WaterAvoidingRandomStrollGoal(this, 0.6));
    }

    /** False for characters that stand where the scene put them. */
    protected boolean wanders() { return true; }

    public String npcId() { return id; }

    // ---------------------------------------------------------------- dialogue

    /** How many lines this character has (dialogue.crownfall.&lt;id&gt;.1 ... .n). */
    public abstract int lineCount();

    /** The animation a right-click plays, or null for none. */
    protected String talkAnimation() { return "talk"; }

    /** The translation key of the next line, and moves on. */
    public String nextLineKey() {
        String key = lineKey(lineIndex % lineCount());
        lineIndex++;
        return key;
    }

    public String lineKey(int i) { return "dialogue." + Crownfall.MOD_ID + "." + id + "." + (i + 1); }

    /** Called once the player has been spoken to (quest hooks go here). */
    protected void onTalk(ServerPlayer player, int line) {}

    @Override
    public InteractionResult mobInteract(Player player, InteractionHand hand) {
        if (hand != InteractionHand.MAIN_HAND || !isAlive()) return InteractionResult.PASS;
        if (!level().isClientSide && player instanceof ServerPlayer sp) {
            int line = lineIndex % lineCount();
            sp.sendSystemMessage(Component.translatable("dialogue.crownfall.speaker", getName(), Component.translatable(nextLineKey())));
            getLookControl().setLookAt(player, 30, 30);
            String talk = talkAnimation();
            if (talk != null && getScene().isEmpty()) triggerAnim("action", "talk");
            onTalk(sp, line);
        }
        return InteractionResult.sidedSuccess(level().isClientSide);
    }

    // ---------------------------------------------------------------- scenes

    public String getScene() { return entityData.get(DATA_SCENE); }

    /** Forces an animation. {@code ticks} &lt;= 0 holds it until the next scene; {@code ""} returns to idle. */
    public void setScene(String name, int ticks) {
        entityData.set(DATA_SCENE, name);
        sceneTicks = ticks;
    }

    /** Scenes that loop instead of playing once and holding. */
    protected boolean sceneLoops(String scene) { return false; }

    @Override
    public void aiStep() {
        super.aiStep();
        if (!level().isClientSide && sceneTicks > 0 && --sceneTicks == 0) entityData.set(DATA_SCENE, "");
    }

    // ---------------------------------------------------------------- invulnerable, never removed

    @Override public boolean hurt(DamageSource source, float amount) {
        return source.is(net.minecraft.tags.DamageTypeTags.BYPASSES_INVULNERABILITY) && super.hurt(source, amount);
    }
    @Override public boolean removeWhenFarAway(double distance) { return false; }
    @Override public boolean canBeLeashed(Player player) { return false; }
    @Override public boolean isPushable() { return getScene().isEmpty(); }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putInt("Line", lineIndex);
        tag.putString("Scene", getScene());
        tag.putInt("SceneTicks", sceneTicks);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        lineIndex = tag.getInt("Line");
        entityData.set(DATA_SCENE, tag.getString("Scene"));
        sceneTicks = tag.getInt("SceneTicks");
    }

    // ---------------------------------------------------------------- GeckoLib

    protected RawAnimation anim(String name, boolean loop) {
        String full = "animation." + id + "." + name;
        return loop ? RawAnimation.begin().thenLoop(full) : RawAnimation.begin().thenPlayAndHold(full);
    }

    /** The animation when no scene runs; characters without an idle override this. */
    protected RawAnimation baseAnimation(boolean moving) {
        return anim(moving ? walkAnimation() : "idle", true);
    }

    protected String walkAnimation() { return "walk"; }

    /** Names of the animations this character can play as scenes or one-shots (for the action controller). */
    protected List<String> actions() { return List.of(); }

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
        controllers.add(new AnimationController<NpcEntity>(this, "base", 5, state -> {
            String scene = getScene();
            if (!scene.isEmpty()) return state.setAndContinue(anim(scene, sceneLoops(scene)));
            return state.setAndContinue(baseAnimation(state.isMoving()));
        }).setSoundKeyframeHandler(CrownfallAnimations::playKeyframeSound));
        AnimationController<NpcEntity> action = new AnimationController<NpcEntity>(this, "action", 3, state -> PlayState.STOP)
                .setSoundKeyframeHandler(CrownfallAnimations::playKeyframeSound);
        String talk = talkAnimation();
        if (talk != null) action.triggerableAnim("talk", RawAnimation.begin().then("animation." + id + "." + talk, software.bernie.geckolib.core.animation.Animation.LoopType.PLAY_ONCE));
        controllers.add(action);
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() { return cache; }
}

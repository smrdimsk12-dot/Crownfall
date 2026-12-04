package com.crownfall.entity.npc;

import com.crownfall.Crownfall;
import com.crownfall.registry.ModEntities;
import net.minecraft.advancements.Advancement;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

import java.util.EnumSet;
import java.util.UUID;

/**
 * Ser Aldric the Grey (ser-aldric.md): the old knight who walks the story with the player. Never hostile and
 * never hurt. Right-click for his lines (the first talk awards {@code crownfall:npc/met_aldric}, which FTB
 * Quests hooks onto); sneak and right-click asks him to follow you or to wait. His second spur
 * ({@code spur_right}) stays hidden until the Hollow King falls (the code shows it later), the drawn sword
 * until he fights in Act VI.
 */
public class SerAldricEntity extends NpcEntity {
    public static final int LINES = 8;
    public static final ResourceLocation MET = ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, "npc/met_aldric");

    private UUID followed;

    public SerAldricEntity(EntityType<? extends PathfinderMob> type, Level level) {
        super(type, level, "ser_aldric");
    }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(3, new FollowCompanionGoal());
        super.registerGoals();
    }

    @Override public int lineCount() { return LINES; }
    @Override protected boolean wanders() { return false; }

    public boolean isFollowing() { return followed != null; }

    @Override
    public InteractionResult mobInteract(Player player, InteractionHand hand) {
        if (hand == InteractionHand.MAIN_HAND && player.isSecondaryUseActive()) {
            if (!level().isClientSide) {
                boolean stop = player.getUUID().equals(followed);
                followed = stop ? null : player.getUUID();
                player.displayClientMessage(Component.translatable(stop ? "dialogue.crownfall.ser_aldric.wait" : "dialogue.crownfall.ser_aldric.follow"), true);
            }
            return InteractionResult.sidedSuccess(level().isClientSide);
        }
        return super.mobInteract(player, hand);
    }

    @Override
    protected void onTalk(ServerPlayer player, int line) {
        Advancement met = player.server.getAdvancements().getAdvancement(MET);
        if (met != null) player.getAdvancements().award(met, "met");
        // After his line, Aldric always says where to go next (playtest 2026-12-04: players felt lost).
        int gate = Math.max(0, Math.min(NEXT_STEPS, com.crownfall.world.KingdomSiege.gateStage(player)));
        player.sendSystemMessage(Component.translatable("dialogue.crownfall.ser_aldric.next",
                Component.translatable("dialogue.crownfall.ser_aldric.next." + gate)));
    }

    /** Next-step lines dialogue.crownfall.ser_aldric.next.0..8, by the highest gate the player has passed. */
    public static final int NEXT_STEPS = 8;

    @Override protected SoundEvent getAmbientSound() { return null; }
    @Override protected SoundEvent getHurtSound(net.minecraft.world.damagesource.DamageSource source) { return SoundEvents.VILLAGER_HURT; }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        if (followed != null) tag.putUUID("Following", followed);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        followed = tag.hasUUID("Following") ? tag.getUUID("Following") : null;
    }

    /** Walks after the player he was asked to follow; stands still otherwise. */
    private final class FollowCompanionGoal extends Goal {
        private Player target;

        FollowCompanionGoal() { setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK)); }

        @Override
        public boolean canUse() {
            if (followed == null || !getScene().isEmpty()) return false;
            target = level().getPlayerByUUID(followed);
            return target != null && distanceToSqr(target) > 9;
        }

        @Override public boolean canContinueToUse() { return target != null && target.isAlive() && distanceToSqr(target) > 4 && getScene().isEmpty(); }

        @Override public void tick() {
            getLookControl().setLookAt(target, 30, 30);
            if (distanceToSqr(target) > 900) {
                moveTo(target.getX(), target.getY(), target.getZ()); // lost: catch up
            } else {
                getNavigation().moveTo(target, 1.0);
            }
        }

        @Override public void stop() { getNavigation().stop(); target = null; }
    }
}

package com.crownfall.client;

import com.crownfall.Crownfall;
import com.crownfall.entity.paladin.FallenPaladinEntity;
import com.crownfall.entity.paladin.PaladinAction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import software.bernie.geckolib.constant.DataTickets;
import software.bernie.geckolib.core.animatable.model.CoreGeoBone;
import software.bernie.geckolib.core.animation.AnimationState;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.model.data.EntityModelData;

public class FallenPaladinModel extends GeoModel<FallenPaladinEntity> {
    private static final ResourceLocation MODEL = ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, "geo/fallen_paladin.geo.json");
    private static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, "textures/entity/fallen_paladin.png");
    /** Swapped in during the death scene, once the curse has lifted (fallen-paladin.md §7, death at 1.8 s). */
    private static final ResourceLocation TEXTURE_CLEANSED = ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, "textures/entity/fallen_paladin_cleansed.png");
    private static final ResourceLocation ANIMS = ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, "animations/fallen_paladin.animation.json");

    @Override public ResourceLocation getModelResource(FallenPaladinEntity paladin) { return MODEL; }
    @Override public ResourceLocation getTextureResource(FallenPaladinEntity paladin) { return paladin.isCleansed() ? TEXTURE_CLEANSED : TEXTURE; }
    @Override public ResourceLocation getAnimationResource(FallenPaladinEntity paladin) { return ANIMS; }

    @Override
    public void setCustomAnimations(FallenPaladinEntity paladin, long instanceId, AnimationState<FallenPaladinEntity> state) {
        super.setCustomAnimations(paladin, instanceId, state);
        CoreGeoBone head = getAnimationProcessor().getBone("head");
        EntityModelData data = state.getData(DataTickets.ENTITY_MODEL_DATA);
        PaladinAction action = paladin.getAction();
        boolean scripted = paladin.isDeadOrDying() || action == PaladinAction.INTRO || action == PaladinAction.PHASE_TRANSITION
                || action == PaladinAction.STAGGER;
        if (head != null && data != null && !scripted) {
            head.setRotX(head.getRotX() + data.headPitch() * Mth.DEG_TO_RAD);
            head.setRotY(head.getRotY() + data.netHeadYaw() * Mth.DEG_TO_RAD);
        }
    }
}

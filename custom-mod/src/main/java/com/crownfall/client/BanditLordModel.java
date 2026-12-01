package com.crownfall.client;

import com.crownfall.Crownfall;
import com.crownfall.entity.lord.BanditLordEntity;
import com.crownfall.entity.lord.LordAction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import software.bernie.geckolib.constant.DataTickets;
import software.bernie.geckolib.core.animatable.model.CoreGeoBone;
import software.bernie.geckolib.core.animation.AnimationState;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.model.data.EntityModelData;

public class BanditLordModel extends GeoModel<BanditLordEntity> {
    private static final ResourceLocation MODEL = ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, "geo/bandit_lord.geo.json");
    private static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, "textures/entity/bandit_lord.png");
    private static final ResourceLocation ANIMS = ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, "animations/bandit_lord.animation.json");

    @Override public ResourceLocation getModelResource(BanditLordEntity lord) { return MODEL; }
    @Override public ResourceLocation getTextureResource(BanditLordEntity lord) { return TEXTURE; }
    @Override public ResourceLocation getAnimationResource(BanditLordEntity lord) { return ANIMS; }

    @Override
    public void setCustomAnimations(BanditLordEntity lord, long instanceId, AnimationState<BanditLordEntity> state) {
        super.setCustomAnimations(lord, instanceId, state);
        CoreGeoBone buckler = getAnimationProcessor().getBone("buckler");
        if (buckler != null) buckler.setHidden(lord.getPhase() == 2); // thrown away in phase_transition
        CoreGeoBone head = getAnimationProcessor().getBone("head");
        EntityModelData data = state.getData(DataTickets.ENTITY_MODEL_DATA);
        LordAction action = lord.getAction();
        boolean scripted = lord.isDeadOrDying() || action == LordAction.INTRO || action == LordAction.PHASE_TRANSITION;
        if (head != null && data != null && !scripted) {
            head.setRotX(head.getRotX() + data.headPitch() * Mth.DEG_TO_RAD);
            head.setRotY(head.getRotY() + data.netHeadYaw() * Mth.DEG_TO_RAD);
        }
    }
}

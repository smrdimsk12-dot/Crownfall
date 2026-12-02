package com.crownfall.client;

import com.crownfall.Crownfall;
import com.crownfall.entity.bandit.BanditEntity;
import com.crownfall.entity.bandit.BanditVariant;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import software.bernie.geckolib.constant.DataTickets;
import software.bernie.geckolib.core.animatable.model.CoreGeoBone;
import software.bernie.geckolib.core.animation.AnimationState;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.model.data.EntityModelData;

import java.util.EnumMap;
import java.util.Map;
import java.util.Set;

/** One model, four textures; gear bones are shown per variant (bandit.md §1). */
public class BanditModel extends GeoModel<BanditEntity> {
    private static final ResourceLocation MODEL = ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, "geo/bandit.geo.json");
    private static final ResourceLocation ANIMS = ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, "animations/bandit.animation.json");
    private static final Map<BanditVariant, ResourceLocation> TEXTURES = new EnumMap<>(BanditVariant.class);
    static {
        for (BanditVariant v : BanditVariant.values()) {
            TEXTURES.put(v, ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, "textures/entity/bandit_" + v.id() + ".png"));
        }
    }

    static final String[] TOGGLED = {"hood", "scarf", "scarf_tail", "pouch", "quiver", "weapon_shortsword", "weapon_club",
            "weapon_dagger_right", "weapon_dagger_left", "weapon_bow", "arrow"};

    static Set<String> shown(BanditVariant v) {
        return switch (v) {
            case RAIDER -> Set.of("hood", "scarf", "pouch", "weapon_shortsword");
            case ARCHER -> Set.of("hood", "scarf", "quiver", "weapon_bow", "arrow");
            case ROGUE -> Set.of("hood", "scarf", "scarf_tail", "weapon_dagger_right", "weapon_dagger_left");
            case BRUTE -> Set.of("scarf", "pouch", "weapon_club");
        };
    }

    @Override
    public ResourceLocation getModelResource(BanditEntity bandit) {
        return MODEL;
    }

    @Override
    public ResourceLocation getTextureResource(BanditEntity bandit) {
        return TEXTURES.get(bandit.getVariant());
    }

    @Override
    public ResourceLocation getAnimationResource(BanditEntity bandit) {
        return ANIMS;
    }

    @Override
    public void setCustomAnimations(BanditEntity bandit, long instanceId, AnimationState<BanditEntity> state) {
        super.setCustomAnimations(bandit, instanceId, state);
        Set<String> shown = shown(bandit.getVariant());
        for (String name : TOGGLED) {
            CoreGeoBone bone = getAnimationProcessor().getBone(name);
            if (bone == null) continue;
            boolean visible = shown.contains(name) && (!name.equals("arrow") || bandit.isDrawing());
            bone.setHidden(!visible);
        }
        CoreGeoBone head = getAnimationProcessor().getBone("head");
        EntityModelData data = state.getData(DataTickets.ENTITY_MODEL_DATA);
        if (head != null && data != null && !bandit.isDeadOrDying()) {
            head.setRotX(head.getRotX() + data.headPitch() * Mth.DEG_TO_RAD);
            head.setRotY(head.getRotY() + data.netHeadYaw() * Mth.DEG_TO_RAD);
        }
    }
}

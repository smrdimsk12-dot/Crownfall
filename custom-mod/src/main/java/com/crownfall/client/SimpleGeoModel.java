package com.crownfall.client;

import com.crownfall.Crownfall;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import software.bernie.geckolib.constant.DataTickets;
import software.bernie.geckolib.core.animatable.GeoAnimatable;
import software.bernie.geckolib.core.animatable.model.CoreGeoBone;
import software.bernie.geckolib.core.animation.AnimationState;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.model.data.EntityModelData;

import java.util.Set;
import java.util.function.Function;
import java.util.function.Predicate;

/**
 * A GeoModel for one Crownfall model: geo/&lt;model&gt;.geo.json, animations/&lt;model&gt;.animation.json,
 * a texture picked per entity (variants), optional gear bones shown per entity, and a head bone that
 * looks at the target.
 */
public class SimpleGeoModel<T extends LivingEntity & GeoAnimatable> extends GeoModel<T> {
    private final ResourceLocation geo;
    private final ResourceLocation anims;
    private final Function<T, String> texture;
    private final Set<String> toggledBones;
    private final java.util.function.BiPredicate<T, String> boneShown;
    private final String headBone;
    private final Predicate<T> lookAround;

    public SimpleGeoModel(String model, Function<T, String> texture, String headBone) {
        this(model, texture, Set.of(), (e, b) -> true, headBone, e -> true);
    }

    public SimpleGeoModel(String model, Function<T, String> texture, Set<String> toggledBones,
                          java.util.function.BiPredicate<T, String> boneShown, String headBone, Predicate<T> lookAround) {
        this.geo = ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, "geo/" + model + ".geo.json");
        this.anims = ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, "animations/" + model + ".animation.json");
        this.texture = texture;
        this.toggledBones = toggledBones;
        this.boneShown = boneShown;
        this.headBone = headBone;
        this.lookAround = lookAround;
    }

    public static ResourceLocation entityTexture(String name) {
        return ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, "textures/entity/" + name + ".png");
    }

    @Override public ResourceLocation getModelResource(T e) { return geo; }
    @Override public ResourceLocation getTextureResource(T e) { return entityTexture(texture.apply(e)); }
    @Override public ResourceLocation getAnimationResource(T e) { return anims; }

    @Override
    public void setCustomAnimations(T e, long instanceId, AnimationState<T> state) {
        super.setCustomAnimations(e, instanceId, state);
        for (String bone : toggledBones) {
            CoreGeoBone b = getAnimationProcessor().getBone(bone);
            if (b != null) b.setHidden(!boneShown.test(e, bone));
        }
        if (headBone == null || e.isDeadOrDying() || !lookAround.test(e)) return;
        CoreGeoBone head = getAnimationProcessor().getBone(headBone);
        EntityModelData data = state.getData(DataTickets.ENTITY_MODEL_DATA);
        if (head != null && data != null) {
            head.setRotX(head.getRotX() + data.headPitch() * Mth.DEG_TO_RAD);
            head.setRotY(head.getRotY() + data.netHeadYaw() * Mth.DEG_TO_RAD);
        }
    }
}

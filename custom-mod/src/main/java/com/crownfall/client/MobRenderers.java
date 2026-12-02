package com.crownfall.client;

import com.crownfall.entity.captain.BanditCaptainEntity;
import com.crownfall.entity.deer.ForestDeerEntity;
import com.crownfall.entity.glowmoth.GlowmothEntity;
import com.crownfall.entity.goblin.GoblinEntity;
import com.crownfall.entity.templar.CursedTemplarEntity;
import com.crownfall.registry.ModEntities;
import net.minecraft.client.renderer.entity.ThrownItemRenderer;
import net.minecraftforge.client.event.EntityRenderersEvent;

import java.util.Set;

/** Renderers for the batch 1 mobs, all built from SimpleGeoModel and SimpleGeoRenderer. */
final class MobRenderers {
    private MobRenderers() {}

    private static final Set<String> GOBLIN_GEAR = Set.of("pot_helm", "weapon_knife", "lid_shield", "weapon_sling", "sling_pouch",
            "drum", "drumstick_right", "drumstick_left", "feather");

    /** The gear bones each goblin variant shows (goblin.md table). */
    static boolean goblinShows(GoblinEntity g, String bone) {
        return switch (g.getVariant()) {
            case CUTTER -> bone.equals("pot_helm") || bone.equals("weapon_knife") || bone.equals("lid_shield");
            case SLINGER -> bone.equals("weapon_sling") || bone.equals("sling_pouch");
            case DRUMMER -> bone.equals("drum") || bone.startsWith("drumstick") || bone.equals("feather");
        };
    }

    static boolean templarShows(CursedTemplarEntity t, String bone) {
        boolean shield = t.getVariant() == CursedTemplarEntity.Variant.SHIELDBEARER;
        return bone.equals("halberd") != shield;
    }

    static void register(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(ModEntities.GOBLIN.get(), ctx -> new SimpleGeoRenderer<>(ctx,
                new SimpleGeoModel<>("goblin", g -> "goblin_" + g.getVariant().id, GOBLIN_GEAR, MobRenderers::goblinShows, "head",
                        g -> !g.isAttacking()), 0.35f, g -> 1.0f, null));
        event.registerEntityRenderer(ModEntities.SLING_STONE.get(), ThrownItemRenderer::new);
        event.registerEntityRenderer(ModEntities.BANDIT_CAPTAIN.get(), ctx -> new SimpleGeoRenderer<BanditCaptainEntity>(ctx,
                new SimpleGeoModel<>("bandit_captain", c -> c.isWarlord() ? "bandit_captain_warlord" : "bandit_captain", "head"),
                0.5f, c -> 1.0f, null));
        event.registerEntityRenderer(ModEntities.CURSED_TEMPLAR.get(), ctx -> new SimpleGeoRenderer<>(ctx,
                new SimpleGeoModel<CursedTemplarEntity>("cursed_templar", t -> "cursed_templar", Set.of("sword", "shield", "halberd"),
                        MobRenderers::templarShows, "helm", t -> t.getState() == CursedTemplarEntity.State.ACTIVE && !t.isAttacking()),
                0.5f, t -> 1.0f, null));
        event.registerEntityRenderer(ModEntities.FOREST_DEER.get(), ctx -> new SimpleGeoRenderer<>(ctx,
                new SimpleGeoModel<ForestDeerEntity>("forest_deer", ForestDeerEntity::textureName, Set.of("antlers"),
                        (d, bone) -> d.isStag() && !d.isBaby(), "head", d -> !d.isGrazing() && !d.isSleeping()),
                0.6f, d -> d.isBaby() ? 0.6f : d.isStag() ? 1.1f : 1.0f, null));
        event.registerEntityRenderer(ModEntities.GLOWMOTH.get(), ctx -> new SimpleGeoRenderer<>(ctx,
                new SimpleGeoModel<GlowmothEntity>("glowmoth", GlowmothEntity::textureName, null),
                0.1f, m -> 1.0f, m -> m.textureName() + "_glow"));
    }
}

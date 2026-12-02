package com.crownfall.scaling;

import com.crownfall.Crownfall;
import com.crownfall.config.CrownfallConfig;
import com.crownfall.network.CrownfallNetwork;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraftforge.event.entity.EntityJoinLevelEvent;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.registries.ForgeRegistries;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/**
 * Scaling engine v1 (spec §6.7, §8.2). Gives every hostile mob a level when it first joins a world,
 * scales its health and armor with attribute modifiers, and scales the damage it deals in one place
 * (LivingHurtEvent), so melee, arrows and explosions all follow the same formula.
 */
public final class MobLevelEngine {
    public static final UUID HP_MODIFIER = UUID.fromString("6f1d8c34-6a4e-4d0e-9a51-1c7b1f0b8a01");
    public static final UUID ARMOR_MODIFIER = UUID.fromString("6f1d8c34-6a4e-4d0e-9a51-1c7b1f0b8a02");
    private static final String PARTY_TAG = "crownfall_party";
    private static boolean warnedAutoLeveling;

    /** True when this engine owns mob stats (not disabled and not yielding to Auto Leveling). */
    public static boolean isActive() {
        if (!CrownfallConfig.COMMON.scalingEnabled.get()) return false;
        if (CrownfallConfig.COMMON.yieldToAutoLeveling.get() && ModList.get().isLoaded("autoleveling")) {
            if (!warnedAutoLeveling) {
                warnedAutoLeveling = true;
                Crownfall.LOGGER.info("Auto Leveling is installed: Crownfall's scaling engine leaves mob stats to it (scaling.yieldToAutoLeveling).");
            }
            return false;
        }
        return true;
    }

    @SubscribeEvent(priority = EventPriority.LOW)
    public void onJoin(EntityJoinLevelEvent event) {
        if (event.getLevel().isClientSide || event.loadedFromDisk()) return;
        if (!(event.getEntity() instanceof Mob mob) || !(mob instanceof Enemy)) return;
        if (MobLevels.has(mob) || !isActive()) return;
        if (mob.getType().is(MobLevels.SCALING_EXEMPT)) return;
        ResourceLocation id = ForgeRegistries.ENTITY_TYPES.getKey(mob.getType());
        if (!CrownfallConfig.COMMON.scaleAllMonsters.get() && (id == null || !id.getNamespace().equals(Crownfall.MOD_ID))) return;
        apply(mob, (ServerLevel) event.getLevel());
    }

    /** Computes and applies a level. Public for GameTests. */
    public static int apply(Mob mob, ServerLevel level) {
        ScalingPreset p = CrownfallConfig.COMMON.preset.get();
        int tier = tierOf(level);
        boolean overworld = level.dimension() == Level.OVERWORLD;
        double distance = Math.sqrt(mob.blockPosition().distToCenterSqr(level.getSharedSpawnPos().getX(), mob.getY(), level.getSharedSpawnPos().getZ()));
        double days = level.getGameTime() / 24000.0;
        int roll = p.randomMin + mob.getRandom().nextInt(p.randomMax - p.randomMin + 1);
        boolean elite = mob.getType().is(MobLevels.ELITES);
        int mobLevel = ScalingFormula.level(p, tier, distance, overworld, days, roll, elite);

        int[] band = bandOf(mob);
        if (band != null) mobLevel = ScalingFormula.clampToBand(mobLevel, band[0], band[1]);

        int party = elite ? playersNear(mob, 32) : 1;
        applyStats(mob, p, mobLevel, party);
        return mobLevel;
    }

    public static void applyStats(Mob mob, ScalingPreset p, int mobLevel, int party) {
        mob.getPersistentData().putInt(MobLevels.TAG, mobLevel);
        mob.getPersistentData().putInt(PARTY_TAG, party);
        double hpMult = ScalingFormula.hpMultiplier(p, mobLevel) * ScalingFormula.partyMultiplier(p.partyPerPlayer, party);
        setModifier(mob.getAttribute(Attributes.MAX_HEALTH), HP_MODIFIER, "crownfall level health", hpMult - 1, AttributeModifier.Operation.MULTIPLY_TOTAL);
        setModifier(mob.getAttribute(Attributes.ARMOR), ARMOR_MODIFIER, "crownfall level armor", ScalingFormula.armorBonus(p, mobLevel), AttributeModifier.Operation.ADDITION);
        mob.setHealth(mob.getMaxHealth());
    }

    private static void setModifier(AttributeInstance inst, UUID uuid, String name, double amount, AttributeModifier.Operation op) {
        if (inst == null) return;
        inst.removeModifier(uuid);
        if (amount != 0) inst.addPermanentModifier(new AttributeModifier(uuid, name, amount, op));
    }

    /** Damage a levelled mob deals (melee, its arrows, its explosion) is multiplied here. */
    @SubscribeEvent(priority = EventPriority.HIGH)
    public void onHurt(LivingHurtEvent event) {
        Entity attacker = event.getSource().getEntity();
        if (attacker == null || attacker instanceof Player || !MobLevels.has(attacker)) return;
        if (!isActive() || attacker.getType().is(MobLevels.SCALING_EXEMPT)) return;
        ScalingPreset p = CrownfallConfig.COMMON.preset.get();
        event.setAmount((float) (event.getAmount() * ScalingFormula.damageMultiplier(p, MobLevels.get(attacker))));
    }

    @SubscribeEvent
    public void onStartTracking(PlayerEvent.StartTracking event) {
        if (event.getEntity() instanceof ServerPlayer sp && event.getTarget() instanceof LivingEntity target && MobLevels.has(target)) {
            CrownfallNetwork.sendLevel(sp, target, MobLevels.get(target));
        }
    }

    public static int tierOf(Level level) {
        String dim = level.dimension().location().toString();
        for (String entry : CrownfallConfig.COMMON.dimensionTiers.get()) {
            int eq = entry.indexOf('=');
            if (eq > 0 && entry.substring(0, eq).trim().equals(dim)) {
                try {
                    return Integer.parseInt(entry.substring(eq + 1).trim());
                } catch (NumberFormatException ignored) {
                    return 1;
                }
            }
        }
        return 1;
    }

    private static final Map<List<? extends String>, Map<String, int[]>> BAND_CACHE = new HashMap<>();

    static int[] bandOf(Entity entity) {
        ResourceLocation id = ForgeRegistries.ENTITY_TYPES.getKey(entity.getType());
        if (id == null) return null;
        List<? extends String> raw = CrownfallConfig.COMMON.levelBands.get();
        Map<String, int[]> bands = BAND_CACHE.computeIfAbsent(raw, MobLevelEngine::parseBands);
        return bands.get(id.toString());
    }

    private static Map<String, int[]> parseBands(List<? extends String> raw) {
        Map<String, int[]> out = new HashMap<>();
        for (String s : raw) {
            String[] kv = s.split("=");
            String[] mm = kv[1].split("-");
            out.put(kv[0], new int[]{Integer.parseInt(mm[0]), Integer.parseInt(mm[1])});
        }
        return out;
    }

    public static int playersNear(Entity e, double radius) {
        return Math.max(1, e.level().getEntitiesOfClass(Player.class, e.getBoundingBox().inflate(radius),
                pl -> pl.isAlive() && !pl.isSpectator()).size());
    }
}

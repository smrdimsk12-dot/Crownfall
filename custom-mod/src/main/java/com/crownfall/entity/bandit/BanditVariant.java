package com.crownfall.entity.bandit;

import java.util.Locale;

/**
 * The four Free Company variants (bandit.md §1). One model and animation file; the variant picks the
 * texture, the visible gear bones, the stats and the attack. Health comes from the config.
 * Attack timing in ticks matches the animation hit times (20 ticks = 1 s).
 */
public enum BanditVariant {
    //      weight scale  dmg  speed armor kbRes attackAnim       length hit cooldown reach
    RAIDER(40, 1.00f, 4.0, 0.26, 2.0, 0.0, "attack_slash", 18, 9, 14, 2.3),
    ARCHER(25, 1.00f, 2.0, 0.26, 1.0, 0.0, "attack_slash", 18, 9, 20, 2.3),
    ROGUE(20, 0.95f, 3.0, 0.31, 1.0, 0.0, "attack_stab", 12, 6, 8, 2.1),
    BRUTE(15, 1.20f, 7.0, 0.22, 4.0, 0.4, "attack_heavy", 26, 16, 24, 2.8);

    public final int weight;
    public final float scale;
    public final double damage;
    public final double speed;
    public final double armor;
    public final double knockbackResistance;
    public final String attackAnim;
    public final int attackLength;
    public final int hitTick;
    public final int cooldown;
    public final double reach;

    BanditVariant(int weight, float scale, double damage, double speed, double armor, double knockbackResistance,
                  String attackAnim, int attackLength, int hitTick, int cooldown, double reach) {
        this.weight = weight;
        this.scale = scale;
        this.damage = damage;
        this.speed = speed;
        this.armor = armor;
        this.knockbackResistance = knockbackResistance;
        this.attackAnim = attackAnim;
        this.attackLength = attackLength;
        this.hitTick = hitTick;
        this.cooldown = cooldown;
        this.reach = reach;
    }

    public String id() {
        return name().toLowerCase(Locale.ROOT);
    }

    public static BanditVariant byId(String id) {
        for (BanditVariant v : values()) if (v.id().equals(id)) return v;
        return RAIDER;
    }

    public static BanditVariant byOrdinal(int i) {
        BanditVariant[] v = values();
        return v[Math.floorMod(i, v.length)];
    }
}

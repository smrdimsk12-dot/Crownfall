#!/usr/bin/env python3
"""Crownfall Phase 4 tier audit (spec §4, §9, §10).

Reads the registry dump written by the dev-only `/crownfall_dump` command
(tools/kubejs-test/crownfall_dump.js) and:

1. gives every item a progression tier (T0-T8) from the rules below,
2. checks every weapon and armor piece against its tier budget
   (docs/balance/player_budget.csv) and decides keep / nerf / remove,
3. writes the balance sheets and the KubeJS data the pack runs on.

    python3 tools/tier-audit.py tools/out/server/kubejs/exports/crownfall_dump.json

Outputs (all generated, do not edit by hand; change the rules here instead):
  docs/balance/weapons.csv, armor.csv, item_tiers.csv
  pack/kubejs/server_scripts/crownfall/generated_item_tiers.js   (item tags crownfall:tier/N)
  pack/kubejs/startup_scripts/crownfall_generated_nerfs.js       (attribute caps)
  pack/config/item_obliterator.json5                             (removed items)
"""
import csv, json, math, re, sys
from collections import defaultdict
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
TOL = 1.15  # spec §9: more than +15 % over the tier budget is "above budget"

# ---------------------------------------------------------------- budgets
# Melee DPS = (1 + attack damage bonus) x (4 + attack speed bonus), i.e. the
# numbers the tooltip shows. Anchors: stone sword 8.0 (T0), iron sword 9.6 and
# Squire's Steel ~10.4 (T1), diamond 11.2 (T3, deliberately under budget so
# mod weapons have room), netherite 12.8 (T5).
WEAPON_DPS = {0: 8.0, 1: 10.4, 2: 12.0, 3: 13.6, 4: 15.5, 5: 17.6, 6: 20.0, 7: 23.0, 8: 26.0}
# Biggest single hit: DPS budget at attack speed 0.8 (slow heavy weapons).
WEAPON_HIT = {t: round(v / 0.8, 1) for t, v in WEAPON_DPS.items()}
# Full set (4 pieces). Leather 7, iron 15 / Squire's Steel 16 + 4 toughness,
# diamond 20 + 8, netherite 20 + 12.
ARMOR_SET = {0: 8, 1: 16, 2: 18, 3: 20, 4: 21, 5: 22, 6: 24, 7: 26, 8: 28}
TOUGH_SET = {0: 0, 1: 4, 2: 6, 3: 8, 4: 10, 5: 12, 6: 14, 7: 16, 8: 18}
SLOT_SHARE = {"HEAD": 0.15, "CHEST": 0.40, "LEGS": 0.30, "FEET": 0.15}
TIER_TITLES = ["Peasant", "Squire", "Knight", "Templar", "Champion", "Paladin", "Warlord", "Crownbearer", "Legend"]

# ---------------------------------------------------------------- tier rules
# 1. Items of mods whose content lives in a gated dimension take that
#    dimension's tier (progression.md §2). They can only leak out through other
#    mods' loot, trades or recipes, so the tag is the safety net.
NAMESPACE_TIER = {
    "twilightforest": 3, "the_bumblezone": 3,
    "nethers_exoticism": 4, "netherdepthsupgrade": 4, "nethersdelight": 4,
    "aether": 5, "aether_redux": 5, "deep_aether": 5, "ancient_aether": 5, "lost_aether_content": 5,
    "blue_skies": 5,
    "undergarden": 6, "deeperdarker": 6,
    "unusualend": 7, "ends_delight": 7,
}
# Items in those namespaces that players get at spawn or that are pure lore.
NAMESPACE_EXEMPT = {"blue_skies:blue_journal", "aether:book_of_lore"}

# 2. Exact items (vanilla and key materials of other mods).
EXACT_TIER = {
    # vanilla
    "minecraft:diamond": 3, "minecraft:diamond_block": 3, "minecraft:diamond_horse_armor": 3,
    "minecraft:netherite_scrap": 4, "minecraft:ancient_debris": 4, "minecraft:nether_star": 4,
    "minecraft:beacon": 4, "minecraft:wither_skeleton_skull": 4,
    "minecraft:netherite_ingot": 5, "minecraft:netherite_block": 5,
    "minecraft:netherite_upgrade_smithing_template": 5, "minecraft:enchanted_golden_apple": 5,
    "minecraft:echo_shard": 6, "minecraft:recovery_compass": 6,
    "minecraft:elytra": 7, "minecraft:shulker_shell": 7, "minecraft:end_crystal": 7,
    "minecraft:dragon_breath": 7, "minecraft:dragon_egg": 7, "minecraft:dragon_head": 7,
    "minecraft:totem_of_undying": 2,
    # Crownfall key items: a gate item is the tier it unlocks minus one
    "crownfall:squires_spurs": 1, "crownfall:knights_seal": 2,
}
# 3. Keywords in the item path (any mod). First match wins, so list specific first.
KEYWORD_TIER = [
    (r"netherite_scrap|netherite_nugget", 4),
    (r"netherite", 5),
    (r"diamond", 3),
    (r"dragon", 7),          # dragon-themed items come from the vanilla Ender Dragon (T7)
    (r"(^|_)warden(_|$)|sculk_?(sword|axe|armor)|resonarium", 6),
    (r"wither", 4),
]
# Keywords that only apply to gear (tools, weapons, armor).
GEAR_KEYWORD_TIER = [
    (r"obsidian", 3), (r"mithril", 3),
    (r"ignitium|monstrous|blazing|ember|molten|infernal|magma", 4),
    (r"chain|chainmail|iron|steel|bronze|copper|silver|gold", 1),
]
# 4. Boss-mod items by keyword (namespace, regex, tier). Cataclysm bosses
#    follow progression.md: Ignis/Netherite Monstrosity T4, Leviathan T5,
#    Harbinger/Remnant/Maledictus T6, Ender Guardian T7.
BOSS_ITEM_TIER = [
    ("cataclysm", r"void|ender|gauntlet_of_guard|guard", 7),
    ("cataclysm", r"harbinger|remnant|wither_assault|laser_gatling|meat_shredder|sandstorm|cursium|soul_render|annihilator|maledictus|ancient", 6),
    ("cataclysm", r"abyss|tidal|leviathan|coral|lacrima", 5),
    ("cataclysm", r".", 4),
    ("traveloptics", r"harbinger|void|ender", 7),
]
# 5. Removed outright (Item Obliterator): creative/debug items, and dragon
#    content the team rule forbids (known-issues KI-10) that isn't from the
#    vanilla dragon. Regexes start with "!" (Item Obliterator syntax).
REMOVE = [
    "blue_skies:debug_sword", "born_in_chaos_v1:supreme_measure", "enigmaticlegacy:the_judgement",
    "twilightforest:glass_sword",
    "!icarus:.*dragon.*",
    "enigmaticaddons:dragon_bow",
]
# Gear we never nerf (hand-balanced in our own mod).
NO_NERF_NS = {"crownfall"}

# ---------------------------------------------------------------- helpers
def attr(i, slot, name, op="ADDITION"):
    return sum(a["v"] for a in i.get("attrs", {}).get(slot, []) if a["a"] == name and a["op"] == op)

def has_attr(i, slot, name):
    return any(a["a"] == name for a in i.get("attrs", {}).get(slot, []))

def removed(item_id):
    for r in REMOVE:
        if r.startswith("!"):
            if re.fullmatch(r[1:], item_id):
                return True
        elif r == item_id:
            return True
    return False

def fixed_tier(item_id, gear):
    """Tier from rules 1-4 (the item's 'home' tier), or None."""
    ns, path = item_id.split(":", 1)
    hits = []
    if item_id in EXACT_TIER:
        return EXACT_TIER[item_id], "exact"
    if ns in NAMESPACE_TIER and item_id not in NAMESPACE_EXEMPT:
        hits.append((NAMESPACE_TIER[ns], "dimension mod " + ns))
    for bns, rx, t in BOSS_ITEM_TIER:
        if ns == bns and re.search(rx, path):
            hits.append((t, "boss item " + ns))
            break
    for rx, t in KEYWORD_TIER:
        if re.search(rx, path):
            hits.append((t, "keyword " + rx.split("|")[0]))
            break
    if gear and not hits:
        for rx, t in GEAR_KEYWORD_TIER:
            if re.search(rx, path):
                hits.append((t, "material " + re.search(rx, path).group(0)))
                break
    if not hits:
        return None, ""
    return max(hits)

def stat_tier(value, budget):
    for t in range(9):
        if value <= budget[t] * TOL + 1e-9:
            return t
    return 9  # above the top tier

def piece_tier(value, budget, share):
    for t in range(9):
        if value <= budget[t] * share * TOL + 1 + 1e-9:
            return t
    return 9

SLOT_WORDS = r"(helmet|helm|hat|hood|cap|crown|mask|chestplate|chest|tunic|robe|robes|cuirass|plate|leggings|legs|pants|greaves|boots|shoes|sabatons)"

def set_key(item_id):
    ns, path = item_id.split(":", 1)
    k = re.sub(r"(^|_)" + SLOT_WORDS + r"(_|$)", "_", path).strip("_")
    return ns + ":" + k

# ---------------------------------------------------------------- main
def main(dump_path):
    d = json.load(open(dump_path))
    items = d["items"]
    tiers = {}       # id -> (tier, reason)
    weapons, armors = [], []
    nerfs = {}       # id -> {"attack_damage": new_bonus, ...}
    for i in items:
        iid = i["id"]
        if iid.endswith("_spawn_egg"):
            continue
        mh_dmg = has_attr(i, "MAINHAND", "minecraft:generic.attack_damage")
        is_armor = bool(i.get("armor"))
        gear = mh_dmg or is_armor or bool(i.get("ranged"))
        ft, why = fixed_tier(iid, gear)
        if mh_dmg:
            dmg = 1 + attr(i, "MAINHAND", "minecraft:generic.attack_damage")
            spd = 4 + attr(i, "MAINHAND", "minecraft:generic.attack_speed")
            dps = dmg * spd
            # Tier by DPS; a single hit above that tier's cap is nerfed, not re-tiered.
            st = stat_tier(dps, WEAPON_DPS)
            tier, reason, action, note = tier_and_action(iid, ft, why, st, "melee stats")
            if stat_tier(dmg, WEAPON_HIT) > tier and action != "nerf" and iid.split(":")[0] not in NO_NERF_NS:
                action = "nerf"
            new_dmg = dmg
            if action == "nerf":
                cap_t = min(tier, 8)
                new_dmg = round(min(dmg, WEAPON_DPS[cap_t] / max(spd, 0.5), WEAPON_HIT[cap_t]), 2)
                nerfs.setdefault(iid, {})["attack_damage"] = round(new_dmg - 1, 2)
                note = f"damage {dmg:g} -> {new_dmg:g}"
            if removed(iid):
                action, note = "remove", "creative/debug or forbidden dragon item"
            weapons.append(dict(id=iid, source_mod=iid.split(":")[0], tier=f"T{min(tier,8)}", damage=round(dmg, 2),
                                attack_speed=round(spd, 2), dps=round(dps, 2), max_hit=round(dmg, 2),
                                budget_dps=WEAPON_DPS[min(tier, 8)],
                                pct_over_budget=pct(dps, WEAPON_DPS[min(tier, 8)]),
                                action=action, tier_reason=reason, notes=note))
            tiers[iid] = (min(tier, 8), reason)
        elif is_armor:
            slot = i.get("armorSlot", "CHEST")
            a = attr(i, slot, "minecraft:generic.armor")
            tg = attr(i, slot, "minecraft:generic.armor_toughness")
            kb = attr(i, slot, "minecraft:generic.knockback_resistance")
            extras = sorted({x["a"] for x in i["attrs"].get(slot, [])} - {
                "minecraft:generic.armor", "minecraft:generic.armor_toughness", "minecraft:generic.knockback_resistance"})
            armors.append(dict(id=iid, slot=slot, armor=a, toughness=tg, kb=kb, extras=extras, ft=ft, why=why))
        elif i.get("ranged"):
            rd = attr(i, "MAINHAND", "ranged_weapon:damage")
            tier = ft if ft is not None else (1 if rd <= 6 else 2)
            reason = why or "ranged default"
            action = "remove" if removed(iid) else "keep"
            weapons.append(dict(id=iid, source_mod=iid.split(":")[0], tier=f"T{tier}", damage=f"arrow {rd:g}",
                                attack_speed="", dps="", max_hit="", budget_dps="", pct_over_budget="",
                                action=action, tier_reason=reason, notes="ranged: tiered by material/mod; draw stats not audited"))
            tiers[iid] = (tier, reason)
        elif ft is not None:
            tiers[iid] = (ft, why)

    # Armor: judge whole sets (4 pieces) so per-slot rounding doesn't flag sets.
    sets = defaultdict(list)
    for a in armors:
        sets[set_key(a["id"])].append(a)
    armor_rows = []
    for key, pieces in sets.items():
        share = sum(SLOT_SHARE.get(p["slot"], 0.25) for p in pieces) or 1
        set_armor = sum(p["armor"] for p in pieces) / share   # scaled to a full set
        set_tough = sum(p["toughness"] for p in pieces) / share
        # Tier by armor points; toughness above that tier's budget is nerfed.
        if len(pieces) >= 4:
            st = stat_tier(set_armor, ARMOR_SET)
            st_t = stat_tier(set_tough, TOUGH_SET)
        else:
            # Lone pieces (hats, masks, odd sets): judge each piece against its
            # slot's share of the set budget, with 1 point of rounding slack.
            st = st_t = 0
            for p in pieces:
                sh = SLOT_SHARE.get(p["slot"], 0.25)
                st = max(st, piece_tier(p["armor"], ARMOR_SET, sh))
                st_t = max(st_t, piece_tier(p["toughness"], TOUGH_SET, sh))
        fts = [p["ft"] for p in pieces if p["ft"] is not None]
        ft = max(fts) if fts else None
        why = next((p["why"] for p in pieces if p["ft"] == ft), "")
        tier, reason, action, note = tier_and_action(pieces[0]["id"], ft, why, st, "armor stats")
        if st_t > tier and action != "nerf" and pieces[0]["id"].split(":")[0] not in NO_NERF_NS:
            action = "nerf"
        cap_t = min(tier, 8)
        fa = min(1.0, ARMOR_SET[cap_t] / set_armor) if set_armor else 1
        ftg = min(1.0, TOUGH_SET[cap_t] / set_tough) if set_tough else 1
        for p in pieces:
            pa, pt = p["armor"], p["toughness"]
            pnote = note
            pact = action
            if action == "nerf":
                if len(pieces) >= 4:
                    na, nt = round(pa * fa, 1), round(pt * ftg, 1)
                else:
                    sh = SLOT_SHARE.get(p["slot"], 0.25)
                    na = min(pa, round(ARMOR_SET[cap_t] * sh * TOL + 1, 1))
                    nt = min(pt, round(TOUGH_SET[cap_t] * sh * TOL + 1, 1))
                if na < pa or nt < pt:
                    nerfs.setdefault(p["id"], {}).update({"armor": na, "armor_toughness": nt})
                    pnote = f"set armor {set_armor:.1f} -> <= {ARMOR_SET[cap_t]}, toughness {set_tough:.1f} -> <= {TOUGH_SET[cap_t]}"
            if removed(p["id"]):
                pact, pnote = "remove", "forbidden dragon item"
            armor_rows.append(dict(id=p["id"], source_mod=p["id"].split(":")[0], tier=f"T{cap_t}", slot=p["slot"],
                                   armor=pa, toughness=pt, knockback_resist=p["kb"],
                                   extra_attributes=" ".join(p["extras"]), set_name=key,
                                   set_armor_full=round(set_armor, 1), set_toughness_full=round(set_tough, 1),
                                   budget_armor=ARMOR_SET[cap_t], budget_toughness=TOUGH_SET[cap_t],
                                   pct_over_budget=max(pct(set_armor, ARMOR_SET[cap_t]) or 0, pct(set_tough, TOUGH_SET[cap_t]) or 0),
                                   action=pact, tier_reason=reason, notes=pnote))
            tiers[p["id"]] = (cap_t, reason)

    write_outputs(items, tiers, weapons, armor_rows, nerfs)

def pct(v, b):
    if not b:
        return None if not v else 999
    return round((v / b - 1) * 100, 1)

def tier_and_action(iid, ft, why, st, stat_label):
    """Pick the item's tier and what to do about its stats.

    - Items with a home tier (rules 1-4) keep it; stats above that tier's
      budget +15 % get nerfed down to the budget.
    - Other items are re-tiered by their stats (the lowest tier whose budget
      fits), which gates them instead of weakening them.
    - Anything above the T8 budget is nerfed to T8.
    """
    ns = iid.split(":")[0]
    if ft is not None:
        if st > ft and ns not in NO_NERF_NS:
            return ft, why, "nerf", ""
        return ft, why, "keep", ""
    if st >= 9:
        return 8, stat_label, ("keep" if ns in NO_NERF_NS else "nerf"), ""
    return st, stat_label, ("re-tier" if st >= 2 else "keep"), ""

def write_csv(path, rows, fields):
    path.parent.mkdir(parents=True, exist_ok=True)
    with open(path, "w", newline="") as f:
        w = csv.DictWriter(f, fieldnames=fields, extrasaction="ignore")
        w.writeheader()
        for r in rows:
            w.writerow(r)

def write_outputs(items, tiers, weapons, armor_rows, nerfs):
    weapons.sort(key=lambda r: (r["tier"], r["id"]))
    armor_rows.sort(key=lambda r: (r["tier"], r["set_name"], r["slot"]))
    write_csv(ROOT / "docs/balance/weapons.csv", weapons,
              ["id", "source_mod", "tier", "damage", "attack_speed", "dps", "max_hit", "budget_dps",
               "pct_over_budget", "action", "tier_reason", "notes"])
    write_csv(ROOT / "docs/balance/armor.csv", armor_rows,
              ["id", "source_mod", "tier", "slot", "armor", "toughness", "knockback_resist", "extra_attributes",
               "set_name", "set_armor_full", "set_toughness_full", "budget_armor", "budget_toughness",
               "pct_over_budget", "action", "tier_reason", "notes"])
    rows = [dict(id=k, tier=f"T{t}", gate_stage=(f"crownfall:gate_{t-1}" if t >= 2 else ""), reason=r)
            for k, (t, r) in sorted(tiers.items()) if t >= 2]
    write_csv(ROOT / "docs/balance/item_tiers.csv", rows, ["id", "tier", "gate_stage", "reason"])

    by_tier = defaultdict(list)
    for k, (t, _) in tiers.items():
        if t >= 2 and not removed(k):
            by_tier[t].append(k)
    js = ["// GENERATED by tools/tier-audit.py from the registry dump. Do not edit; change the rules there.",
          "// Item tags crownfall:tier/N (N = 2..8). Items of tier N need stage crownfall:gate_(N-1);",
          "// see crownfall/gates.js. T0/T1 items are never gated.",
          "ServerEvents.tags('item', event => {"]
    for t in sorted(by_tier):
        ids = sorted(by_tier[t])
        js.append(f"  // T{t} {TIER_TITLES[t]}: {len(ids)} items")
        js.append(f"  event.add('crownfall:tier/{t}', [")
        for k in ids:
            js.append(f"    '{k}',")
        js.append("  ])")
    js.append("})")
    out = ROOT / "pack/kubejs/server_scripts/crownfall/generated_item_tiers.js"
    out.parent.mkdir(parents=True, exist_ok=True)
    out.write_text("\n".join(js) + "\n")

    nj = ["// GENERATED by tools/tier-audit.py. Attribute caps for gear above its tier budget",
          "// (docs/balance/weapons.csv and armor.csv, action = nerf). Applied by crownfall_gates_startup.js.",
          "global.CROWNFALL_NERFS = " + json.dumps(dict(sorted(nerfs.items())), indent=1)]
    (ROOT / "pack/kubejs/startup_scripts/crownfall_generated_nerfs.js").write_text("\n".join(nj) + "\n")

    explicit = [r for r in REMOVE]
    obl = (ROOT / "tools/item_obliterator.template.json5").read_text()
    obl = obl.replace('"__BLACKLIST__"', ",\n    ".join(json.dumps(r) for r in explicit))
    (ROOT / "pack/config/item_obliterator.json5").write_text(obl)

    n_by = {t: len(v) for t, v in sorted(by_tier.items())}
    print("gated items per tier:", n_by)
    print("weapons:", len(weapons), "armor pieces:", len(armor_rows), "nerfed items:", len(nerfs))
    for kind, rows_ in (("weapons", weapons), ("armor", armor_rows)):
        acts = defaultdict(int)
        for r in rows_:
            acts[r["action"]] += 1
        print(kind, dict(acts))

if __name__ == "__main__":
    main(sys.argv[1] if len(sys.argv) > 1 else ROOT / "tools/out/server/kubejs/exports/crownfall_dump.json")

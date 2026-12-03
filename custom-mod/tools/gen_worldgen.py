#!/usr/bin/env python3
"""Writes the worldgen JSON for the converted builds (template pools, processor lists, structures, structure
sets, biome tags, chest loot tables) from tools/builds_config.py.   python3 tools/gen_worldgen.py  (from custom-mod/)
Re-run after editing the config; output goes to src/main/resources/data/crownfall/."""
import json
import os
import sys

sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
from builds_config import BUILDS, OATH_SHRINES  # noqa: E402

DATA = os.path.join(os.path.dirname(os.path.abspath(__file__)), "..", "src", "main", "resources", "data", "crownfall")


def w(rel, obj):
    p = os.path.join(DATA, rel)
    os.makedirs(os.path.dirname(p), exist_ok=True)
    with open(p, "w") as f:
        json.dump(obj, f, indent=2)
        f.write("\n")


# ---- chest loot per tier -------------------------------------------------------------------------------------
def item(name, weight, lo=1, hi=1):
    e = {"type": "minecraft:item", "name": name, "weight": weight}
    if hi > 1:
        e["functions"] = [{"function": "minecraft:set_count", "count": {"type": "minecraft:uniform", "min": lo, "max": hi}}]
    return e


TIER_ITEMS = {
    1: [item("minecraft:bread", 12, 1, 4), item("minecraft:arrow", 10, 4, 12), item("minecraft:iron_nugget", 10, 2, 8),
        item("minecraft:coal", 8, 2, 6), item("minecraft:leather", 6, 1, 4), item("minecraft:string", 6, 2, 5),
        item("minecraft:torch", 6, 4, 12), item("crownfall:copper_band", 2), item("crownfall:bandit_signet", 1)],
    2: [item("minecraft:iron_ingot", 12, 1, 4), item("minecraft:gold_nugget", 8, 2, 8), item("minecraft:emerald", 5, 1, 2),
        item("minecraft:experience_bottle", 6, 1, 3), item("minecraft:golden_apple", 1), item("crownfall:pilgrims_pendant", 2),
        item("crownfall:lucky_horseshoe", 2), item("minecraft:arrow", 8, 6, 16)],
    3: [item("minecraft:iron_ingot", 10, 2, 5), item("minecraft:gold_ingot", 8, 1, 3), item("minecraft:emerald", 6, 1, 4),
        item("minecraft:diamond", 2), item("minecraft:ender_pearl", 3), item("crownfall:leafsong_ring", 1),
        item("crownfall:twilight_band", 1), item("minecraft:experience_bottle", 6, 2, 4)],
    4: [item("minecraft:gold_ingot", 8, 2, 5), item("minecraft:diamond", 4, 1, 2), item("crownfall:raw_ember_ore", 6, 2, 6),
        item("crownfall:emberforged_ingot", 3, 1, 2), item("minecraft:emerald", 6, 2, 5), item("minecraft:ender_pearl", 4, 1, 3)],
    5: [item("minecraft:diamond", 6, 1, 3), item("crownfall:sunforged_ingot", 3, 1, 2), item("crownfall:skyglass_shard", 3, 1, 3),
        item("minecraft:emerald", 6, 3, 6), item("minecraft:ender_pearl", 4, 1, 3), item("crownfall:pearl_of_breath", 1)],
    6: [item("minecraft:diamond", 6, 2, 4), item("crownfall:abyssal_ingot", 3, 1, 2), item("crownfall:skyglass_shard", 4, 1, 4),
        item("minecraft:emerald", 6, 3, 8), item("minecraft:netherite_scrap", 2), item("crownfall:kings_grave_coin", 2)],
    7: [item("minecraft:diamond", 6, 3, 6), item("minecraft:netherite_scrap", 4, 1, 2), item("minecraft:ender_pearl", 6, 2, 5),
        item("minecraft:emerald", 6, 4, 10), item("minecraft:enchanted_golden_apple", 1)],
    8: [item("minecraft:netherite_ingot", 3), item("minecraft:diamond", 6, 4, 8), item("minecraft:netherite_scrap", 5, 2, 4),
        item("minecraft:enchanted_golden_apple", 2), item("minecraft:emerald", 6, 6, 12)],
}


def chest_table(tier, rolls):
    return {"type": "minecraft:chest", "pools": [{"rolls": rolls, "entries": TIER_ITEMS[min(8, max(1, tier))]}]}


def pool_id(build, key):
    return "minecraft:empty" if key == "empty" else f"crownfall:{build}/{key}"


def gen_build(build, cfg):
    ns = f"crownfall:{build}"
    for key, elems in cfg["pools"].items():
        fb = cfg.get("fallbacks", {}).get(key)
        w(f"worldgen/template_pool/{build}/{key}.json", {
            "name": f"{ns}/{key}",
            "fallback": f"{ns}/{fb}" if fb else "minecraft:empty",
            "elements": [{"weight": wt, "element": {
                "element_type": "crownfall:marker_pool_element", "location": f"{ns}/{piece}",
                "processors": ns, "projection": "rigid"}} for piece, wt in elems]})
    w(f"worldgen/processor_list/{build}.json", {"processors": [
        {"processor_type": "crownfall:fill_chests", "loot_table": f"crownfall:chests/{build}"}]})
    tier = cfg["tier"]
    w(f"loot_tables/chests/{build}.json", chest_table(tier, {"type": "minecraft:uniform", "min": 2, "max": 4}))
    if cfg.get("boss") or build == "throne_realm":
        w(f"loot_tables/chests/{build}_reward.json", chest_table(tier + 1 if tier < 8 else 8, {"type": "minecraft:uniform", "min": 4, "max": 6}))
    s = {"type": "minecraft:jigsaw", "biomes": f"#crownfall:has_structure/{build}", "step": cfg["step"],
         "spawn_overrides": {}, "terrain_adaptation": cfg["adapt"], "start_pool": f"{ns}/{cfg['start']}",
         "size": min(7, cfg["size"]), "max_distance_from_center": cfg["max_dist"], "use_expansion_hack": False}
    if cfg["heightmap"]:
        s["start_height"] = {"absolute": -(cfg["ground_y"] + 1)}
        s["project_start_to_heightmap"] = cfg["heightmap"]
    else:
        s["start_height"] = {"absolute": cfg["start_y"]}
    w(f"worldgen/structure/{build}.json", s)
    if cfg.get("ring"):
        placement = {"type": "minecraft:concentric_rings", "distance": 0, "spread": 1, "count": 1,
                     "preferred_biomes": f"#crownfall:has_structure/{build}", "salt": cfg["salt"]}
    else:
        placement = {"type": "minecraft:random_spread", "spacing": cfg["spacing"], "separation": cfg["separation"],
                     "salt": cfg["salt"], "spread_type": "linear"}
    w(f"worldgen/structure_set/{build}.json", {"structures": [{"structure": ns, "weight": 1}], "placement": placement})
    values = cfg.get("biomes") or ["#" + cfg["biome_tag"]]
    w(f"tags/worldgen/biome/has_structure/{build}.json", {"replace": False, "values": values})


def gen_oath():
    structs = []
    for name, c in OATH_SHRINES.items():
        b = f"oath_shrine_{name}"
        ns = f"crownfall:{b}"
        w(f"worldgen/template_pool/oath_shrine/{name}.json", {
            "name": f"crownfall:oath_shrine/{name}", "fallback": "minecraft:empty",
            "elements": [{"weight": 1, "element": {"element_type": "crownfall:marker_pool_element",
                                                   "location": f"crownfall:oath_shrine/{name}",
                                                   "processors": "crownfall:oath_shrine", "projection": "rigid"}}]})
        w(f"worldgen/structure/{b}.json", {
            "type": "minecraft:jigsaw", "biomes": f"#crownfall:has_structure/{b}", "step": "surface_structures",
            "spawn_overrides": {}, "terrain_adaptation": "beard_thin", "start_pool": f"crownfall:oath_shrine/{name}",
            "size": 1, "max_distance_from_center": 48, "use_expansion_hack": False,
            "start_height": {"absolute": -(c["ground_y"] + 1)}, "project_start_to_heightmap": c["heightmap"]})
        w(f"tags/worldgen/biome/has_structure/{b}.json", {"replace": False, "values": c["biomes"]})
        structs.append({"structure": ns, "weight": 1})
    w("worldgen/processor_list/oath_shrine.json", {"processors": [
        {"processor_type": "crownfall:fill_chests", "loot_table": "crownfall:chests/oath_shrine"}]})
    w("loot_tables/chests/oath_shrine.json", chest_table(2, {"type": "minecraft:uniform", "min": 2, "max": 3}))
    w("worldgen/structure_set/oath_shrines.json", {"structures": structs, "placement": {
        "type": "minecraft:random_spread", "spacing": 30, "separation": 10, "salt": 1486020, "spread_type": "linear"}})


def main():
    for b, c in BUILDS.items():
        gen_build(b, c)
    gen_oath()
    # Dimension biome tags: empty here, the dimension helper's biomes merge into them (replace=false).
    for t in ("verdant_reach", "emberforge_highlands", "sunken_kingdom", "hollow_necropolis", "shattered_sky", "throne_realm"):
        w(f"tags/worldgen/biome/is_{t}.json", {"replace": False, "values": []})
    names = [f"crownfall:{b}" for b in BUILDS] + [f"crownfall:oath_shrine_{n}" for n in OATH_SHRINES]
    w("tags/worldgen/structure/explorers_compass_targets.json", {"replace": False, "values": names})
    w("tags/worldgen/structure/crownfall_dungeons.json", {"replace": False, "values": names})
    # Admiral's Compass: the underwater ones.
    p = os.path.join(DATA, "tags/worldgen/structure/admirals_compass_targets.json")
    d = json.load(open(p))
    for e in ("crownfall:drowned_throne", "crownfall:oath_shrine_tide"):
        if not any((v["id"] if isinstance(v, dict) else v) == e for v in d["values"]):
            d["values"].append({"id": e, "required": False})
    json.dump(d, open(p, "w"), indent=2)
    open(p, "a").write("\n")


if __name__ == "__main__":
    main()

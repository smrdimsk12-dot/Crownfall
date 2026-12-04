#!/usr/bin/env python3
"""Generate pack/config/ftbquests/quests/ (FTB Quests 2001.4.x, MC 1.20.1) from tools/quests/chapters/*.py.

Usage: python3 tools/quests/build_quests.py [--out DIR]
Ids are sha1(chapter|quest key) -> 16 uppercase hex chars, so regeneration is stable.
"""
import importlib.util, pathlib, sys, shutil
from collections import defaultdict

HERE = pathlib.Path(__file__).resolve().parent
sys.path.insert(0, str(HERE)); sys.path.insert(0, str(HERE / "chapters"))
from qdsl import hid  # noqa: E402
import tiers  # noqa: E402

ROOT = HERE.parent.parent
OUT = ROOT / "pack/config/ftbquests/quests"

# (file prefix order matters: it is the chapter-group order in the book)
GROUPS = [
    ("start", "Start Here", "minecraft:writable_book"),
    ("main", "Main Story: The Shattered Crown", "minecraft:golden_helmet"),
    ("dim", "Dimensions", "minecraft:ender_eye"),
    ("boss", "Boss Bounties", "minecraft:wither_skeleton_skull"),
    ("dungeon", "Dungeon Delving", "minecraft:chest"),
    ("race", "Race and Class", "minecraft:player_head"),
    ("skill", "Skills and Professions", "minecraft:anvil"),
    ("kingdom", "Kingdom", "minecraft:white_banner"),
    ("magic", "Magic", "minecraft:enchanted_book"),
    ("collect", "Collections and Tomes", "minecraft:writable_book"),
    ("repeat", "Repeatable Bounties", "minecraft:clock"),
]

# ---------- reward tables: (item, count, weight); every item is at or below the table's tier ----------
def C(k, n): return ({"copper": "lightmanscurrency:coin_copper", "silver": "lightmanscurrency:coin_iron",
                      "gold": "lightmanscurrency:coin_gold", "crown": "lightmanscurrency:coin_emerald"}[k], n)
TABLES = {
 0: [C("copper", 6), ("minecraft:bread", 6), ("minecraft:cooked_beef", 4), ("minecraft:torch", 16), ("minecraft:coal", 8), ("minecraft:arrow", 16), ("minecraft:leather", 4)],
 1: [C("copper", 12), C("silver", 1), ("minecraft:iron_ingot", 4), ("minecraft:cooked_porkchop", 6), ("minecraft:experience_bottle", 4), ("minecraft:arrow", 32)],
 2: [C("silver", 3), ("minecraft:gold_ingot", 3), ("minecraft:emerald", 2), ("minecraft:experience_bottle", 8), ("minecraft:golden_carrot", 8), ("minecraft:lapis_lazuli", 8)],
 3: [C("silver", 6), C("gold", 1), ("minecraft:diamond", 1), ("minecraft:experience_bottle", 12), ("minecraft:golden_apple", 1), ("minecraft:ender_pearl", 2)],
 4: [C("gold", 2), ("minecraft:netherite_scrap", 1), ("minecraft:blaze_rod", 3), ("minecraft:diamond", 2), ("minecraft:golden_apple", 2), ("minecraft:experience_bottle", 12)],
 5: [C("gold", 4), C("crown", 1), ("minecraft:netherite_ingot", 1), ("minecraft:diamond", 3), ("minecraft:experience_bottle", 16)],
 6: [C("gold", 6), C("crown", 2), ("minecraft:netherite_ingot", 1), ("minecraft:echo_shard", 2), ("minecraft:experience_bottle", 20)],
 7: [C("crown", 3), ("minecraft:ender_pearl", 4), ("minecraft:shulker_shell", 2), ("minecraft:experience_bottle", 24), ("minecraft:netherite_ingot", 2)],
 8: [C("crown", 5), ("minecraft:enchanted_golden_apple", 1), ("minecraft:netherite_ingot", 2), ("minecraft:experience_bottle", 32)],
}
TIER_NAMES = ["Peasant", "Squire", "Knight", "Templar", "Champion", "Paladin", "Warlord", "Crownbearer", "Legend"]

# chapter subtitles (shown under the chapter name)
CH_SUB = {
 "t0": "Tier 0, Peasant (level 1-5). Goal: the Bandit Lord at the Bandit Fort.",
 "t1": "Tier 1, Squire (level 5-15). Goal: the Fallen Paladin at the Ruined Cathedral.",
 "t2": "Tier 2, Knight (level 15-25). Goal: the Thornmother in the Verdant Reach.",
 "t3": "Tier 3, Templar (level 25-38). Goal: the Forgefather in the Emberforge Highlands.",
 "t4": "Tier 4, Champion (level 38-50). Goal: the Drowned King in the Sunken Kingdom.",
 "t5": "Tier 5, Paladin (level 50-62). Goal: the Hollow King in the Hollow Necropolis.",
 "t6": "Tier 6, Warlord (level 62-75). Goal: the Storm Paladin, then the Ender Dragon.",
 "t7": "Tier 7, Crownbearer (level 75-90). Goal: the Hollow Emperor in the Throne Realm.",
 "t8": "Tier 8, Legend (level 90-100). Goal: end the Hollow Emperor, then climb the Ascension.",
}
GROUP_SUB = {
 "dim": "Realms beyond the overworld. Each opens when you beat the previous tier's boss.",
 "boss": "Optional bounties for every boss. Prepare first, then hunt.",
 "dungeon": "Ruins, keeps and lairs worth the trip.",
 "race": "Your race and class perks, and how to earn their gear.",
 "skill": "Side skills: cooking, smithing, farming, fishing, brewing and building.",
 "kingdom": "Found a colony and raise an army.",
 "magic": "Spells, enchanting and the arcane arts.",
 "collect": "Collect tomes, relics and curiosities.",
 "repeat": "Repeatable work for steady coin.",
}

# ---------- SNBT writer ----------
class Raw(str): pass

def q(s):
    return '"' + s.replace("\\", "\\\\").replace('"', '\\"').replace("\n", "\\n") + '"'

def emit(v, ind=0):
    t = "\t" * ind
    if isinstance(v, Raw): return str(v)
    if isinstance(v, bool): return "true" if v else "false"
    if isinstance(v, str): return q(v)
    if isinstance(v, int): return str(v)
    if isinstance(v, float): return repr(v) + "d"
    if isinstance(v, tuple):
        tag, n = v
        return (f"{n}L" if tag == "L" else f"{n}f" if tag == "f" else f"{n}d")
    if isinstance(v, dict):
        if not v: return "{ }"
        return "{\n" + "".join(f"{t}\t{k}: {emit(x, ind + 1)}\n" for k, x in v.items()) + t + "}"
    if isinstance(v, list):
        if not v: return "[ ]"
        if all(isinstance(x, str) for x in v) and sum(len(x) for x in v) < 70:
            return "[" + ", ".join(q(x) for x in v) + "]"
        return "[\n" + "".join(f"{t}\t{emit(x, ind + 1)}\n" for x in v) + t + "]"
    raise TypeError(type(v))

def stack(item_id, n=1):
    return Raw('{id: %s, Count: %d}' % (q(item_id), n))

def signed(hexid):
    n = int(hexid, 16)
    return n - (1 << 64) if n >= (1 << 63) else n

# ---------- load ----------
def load_groups():
    out = []
    for gkey, gtitle, gicon in GROUPS:
        chapters = []
        for f in sorted((HERE / "chapters").glob(gkey + "_*.py")):
            spec = importlib.util.spec_from_file_location(f.stem, f)
            m = importlib.util.module_from_spec(spec); spec.loader.exec_module(m)
            chapters += m.CHAPTERS
        out.append((gkey, gtitle, gicon, chapters))
    tiers.apply_locks(out)   # lock rewards above the quest's tier behind a gate stage task
    return out

# ---------- layout ----------
def layout(ch, keymap):
    qs = ch["quests"]
    for i, qq in enumerate(qs):
        if qq.after is None:
            qq.after = [qs[i - 1].key] if i else []
    local = {qq.key: qq for qq in qs}
    depth = {}
    def d(qq, stack=()):
        if qq.key in depth: return depth[qq.key]
        if qq.key in stack: raise SystemExit("cycle at %s:%s" % (ch["key"], qq.key))
        ds = [d(local[a], stack + (qq.key,)) for a in qq.after if a in local]
        depth[qq.key] = (max(ds) + 1) if ds else 0
        return depth[qq.key]
    for qq in qs: d(qq)
    layers = defaultdict(list)
    for qq in qs: layers[depth[qq.key]].append(qq)
    x = 0.0
    MAXR = 7
    for dl in sorted(layers):
        L = layers[dl]
        cols = (len(L) + MAXR - 1) // MAXR
        per = (len(L) + cols - 1) // cols
        for c in range(cols):
            part = L[c * per:(c + 1) * per]
            for r, qq in enumerate(part):
                qq.x = x
                qq.y = (r - (len(part) - 1) / 2.0) * 1.5
            x += 1.5
        x += 0.0

def build(out=OUT):
    groups = load_groups()
    if out.exists(): shutil.rmtree(out)
    (out / "chapters").mkdir(parents=True); (out / "reward_tables").mkdir()
    tid = {t: hid("table", "crate_t%d" % t) for t in TABLES}
    tid.update({("b", t): hid("table", "boss_t%d" % t) for t in range(1, 9)})
    keymap = {}
    seen = set()
    for gkey, _, _, chs in groups:
        for ch in chs:
            for qq in ch["quests"]:
                i = hid("quest", ch["key"], qq.key)
                assert i not in seen, "id collision " + qq.key
                seen.add(i); keymap[(ch["key"], qq.key)] = i

    (out / "data.snbt").write_text(emit({
        "version": 13, "default_reward_team": False, "default_consume_items": False,
        "default_autoclaim_rewards": "disabled", "default_quest_shape": "square",
        "default_quest_disable_jei": False, "emergency_items_cooldown": 300, "drop_loot_crates": False,
        "loot_crate_no_drop": {"small": 600, "medium": 1200, "large": 2400},
        "disable_gui": False, "grid_scale": 0.5, "pause_game": False,
        "lock_message": "Not yet, adventurer. Finish the quests before this one.",
        "progression_mode": "flexible", "detection_delay": 20, "drop_book_on_death": False,
        "show_lock_icons": True, "hide_excluded_quests": False}) + "\n")

    (out / "chapter_groups.snbt").write_text(emit({"chapter_groups": [
        {"id": hid("group", g[0]), "title": g[1]} for g in groups]}) + "\n")

    tables = []
    for t, rows in TABLES.items():
        tables.append((tid[t], "Bounty Crate: %s" % TIER_NAMES[t], 1, rows, "crate_t%d" % t))
        if t >= 1:
            tables.append((tid[("b", t)], "Boss Cache: %s" % TIER_NAMES[t], 2, rows, "boss_t%d" % t))
    for n, (i, title, size, rows, fn) in enumerate(tables):
        d = {"id": i, "order_index": n, "title": title, "loot_size": size, "rewards": [
            {"item": Raw('{id: %s, Count: %d}' % (q(it), c)), "weight": ("f", float(2 if "coin" in it else 1))}
            for it, c in rows]}
        (out / "reward_tables" / f"{fn}.snbt").write_text(emit(d) + "\n")

    def table_long(name):
        if name.startswith("boss_t"): return signed(tid[("b", int(name[6:]))])
        return signed(tid[int(name[7:])])

    counts = {}
    order = 0
    for gkey, gtitle, gicon, chs in groups:
        counts[gkey] = 0
        for ch in chs:
            layout(ch, keymap)
            quests = []
            for qq in ch["quests"]:
                qid = keymap[(ch["key"], qq.key)]
                deps = []
                for a in qq.after:
                    if ":" in a:
                        c, k = a.split(":", 1)
                        if (c, k) not in keymap: raise SystemExit("bad dep %s in %s:%s" % (a, ch["key"], qq.key))
                        deps.append(keymap[(c, k)])
                    else:
                        if (ch["key"], a) not in keymap: raise SystemExit("bad dep %s in %s:%s" % (a, ch["key"], qq.key))
                        deps.append(keymap[(ch["key"], a)])
                d = {"title": qq.title}
                if qq.icon: d["icon"] = qq.icon
                d["x"] = round(qq.x, 2); d["y"] = round(qq.y, 2)
                if qq.shape: d["shape"] = qq.shape
                sub = qq.sub
                if sub is None and len(qq.text) >= 2 and len(qq.text[-1]) <= 60 and "&" not in qq.text[-1]:
                    sub = qq.text[-1]       # the objective line doubles as the subtitle
                if sub: d["subtitle"] = sub
                d["description"] = qq.text
                if deps: d["dependencies"] = deps
                if qq.optional: d["optional"] = True
                if qq.size: d["size"] = qq.size
                if qq.repeat: d["repeat_cooldown"] = qq.repeat
                d["id"] = qid
                tasks = []
                for n, t in enumerate(qq.tasks):
                    t = dict(t); tt = {"id": hid("task", qid, str(n))}
                    ty = t.pop("type"); tt["type"] = ty
                    if ty == "item":
                        tt["item"] = stack(t.pop("item"))
                    for k, v in t.items(): tt[k] = v
                    tasks.append(tt)
                d["tasks"] = tasks
                rewards = []
                for n, r in enumerate(qq.rewards):
                    r = dict(r); rr = {"id": hid("reward", qid, str(n))}
                    ty = r.pop("type"); rr["type"] = ty
                    if ty == "item":
                        rr["item"] = stack(r.pop("item"))
                        if r["count"] > 1: rr["count"] = r["count"]
                        r = {}
                    elif ty == "random":
                        rr["table_id"] = ("L", table_long(r.pop("table")))
                    for k, v in r.items(): rr[k] = v
                    rewards.append(rr)
                d["rewards"] = rewards
                quests.append(d)
                counts[gkey] += 1
            fn = f"{gkey}_{ch['key']}"
            cd = {"id": hid("chapter", ch["key"]), "group": hid("group", gkey), "order_index": order,
                  "filename": fn, "title": ch["title"], "icon": ch["icon"], "default_quest_shape": "",
                  "default_hide_dependency_lines": False}
            sub = ch["subtitle"] or CH_SUB.get(ch["key"]) or GROUP_SUB.get(gkey)
            if sub: cd["subtitle"] = sub if isinstance(sub, list) else [sub]
            cd["quests"] = quests
            (out / "chapters" / f"{fn}.snbt").write_text(emit(cd) + "\n")
            order += 1
    total = sum(counts.values())
    print("quests per group:", counts, "total", total)
    return counts

if __name__ == "__main__":
    o = OUT
    if "--out" in sys.argv: o = pathlib.Path(sys.argv[sys.argv.index("--out") + 1])
    build(o)

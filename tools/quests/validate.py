#!/usr/bin/env python3
"""Validate pack/config/ftbquests/quests/*.snbt. Exit 1 on errors.
Checks: SNBT parses (balanced brackets/quotes), ids unique, dependencies/table ids resolve,
item/entity/dimension namespaces belong to a mod in pack/mods, crownfall ids vs pending list, counts >= 450."""
import pathlib, re, sys, json
from collections import Counter, defaultdict

ROOT = pathlib.Path(__file__).resolve().parent.parent.parent
QDIR = ROOT / "pack/config/ftbquests/quests"
MODS = ROOT / "pack/mods"
PENDING = ROOT / "tools/quests/pending_ids.txt"

# namespace -> pw.toml slug(s) that provide it (None = built in)
NS = {
 "minecraft": None, "forge": None, "crownfall": "crownfall",
 "twilightforest": "the-twilight-forest", "aether": "aether",
 "deep_aether": "deep-aether", "blue_skies": "blue-skies", "deeperdarker": "deeperdarker", "undergarden": "the-undergarden",
 "cataclysm": "lendercataclysm", "mowziesmobs": "mowzies-mobs", "aquamirae": "aquamirae",
 "bosses_of_mass_destruction": "bosses-of-mass-destruction-forge", "the_bumblezone": "the-bumblezone-forge",
 "alexscaves": "alexs-caves", "minecolonies": "minecolonies", "recruits": "recruits", "farmersdelight": "farmers-delight",
 "irons_spellbooks": "irons-spells-n-spellbooks", "ars_nouveau": "ars-nouveau", "ars_elemental": "ars-elemental",
 "hexerei": "hexerei", "occultism": "occultism", "forbidden_arcanus": "forbidden-arcanus", "waystones": "waystones",
 "mcwdoors": "macaws-doors", "domum_ornamentum": "domum-ornamentum", "structurize": "structurize", "handcrafted": "handcrafted",
 "betterdungeons": "yungs-better-dungeons", "betterstrongholds": "yungs-better-strongholds",
 "betterdeserttemples": "yungs-better-desert-temples", "betterjungletemples": "yungs-better-jungle-temples",
 "bettermineshafts": "yungs-better-mineshafts-forge", "dungeons_arise": "when-dungeons-arise", "incendium": "incendium",
 "mns_moogs_nether_structures": "mns-moogs-nether-structures", "moogs_end_structures": "moogs-end-structures", "mns": "mns-moogs-nether-structures", "medievalend": "moogs-end-structures",
}

# ---- tiny SNBT parser ----
class P:
    def __init__(s, t): s.t, s.i = t, 0
    def ws(s):
        while s.i < len(s.t) and s.t[s.i] in " \t\r\n,": s.i += 1
    def val(s):
        s.ws(); c = s.t[s.i]
        if c == "{": return s.obj()
        if c == "[": return s.arr()
        if c == '"': return s.str()
        m = re.compile(r"[^\s,\]\}]+").match(s.t, s.i)
        if not m: raise ValueError("bad token at %d" % s.i)
        s.i = m.end(); return m.group()
    def str(s):
        s.i += 1; out = []
        while s.t[s.i] != '"':
            if s.t[s.i] == "\\": s.i += 1
            out.append(s.t[s.i]); s.i += 1
        s.i += 1; return "".join(out)
    def key(s):
        s.ws()
        if s.t[s.i] == '"': return s.str()
        m = re.compile(r"[A-Za-z0-9_.+-]+").match(s.t, s.i)
        if not m: raise ValueError("bad key at %d" % s.i)
        s.i = m.end(); return m.group()
    def obj(s):
        s.i += 1; d = {}
        while True:
            s.ws()
            if s.t[s.i] == "}": s.i += 1; return d
            k = s.key(); s.ws()
            if s.t[s.i] != ":": raise ValueError("expected : at %d" % s.i)
            s.i += 1; d[k] = s.val()
    def arr(s):
        s.i += 1; a = []
        while True:
            s.ws()
            if s.t[s.i] == "]": s.i += 1; return a
            a.append(s.val())

def parse(path):
    p = P(path.read_text()); v = p.val(); p.ws()
    if p.i != len(p.t): raise ValueError("trailing data")
    return v


def check_reward_tiers(errs):
    sys.path.insert(0, str(ROOT / "tools/quests")); sys.path.insert(0, str(ROOT / "tools/quests/chapters"))
    import build_quests as bq, tiers
    errs += tiers.violations(bq.load_groups())

def main():
    errs, warns = [], []
    ids = Counter(); where = {}
    def reg(i, w):
        ids[i] += 1; where.setdefault(i, w)
    pend = set(l.split()[0] for l in PENDING.read_text().splitlines() if l.strip() and not l.startswith("#")) if PENDING.exists() else set()
    try:
        data = parse(QDIR / "data.snbt")
        groups = parse(QDIR / "chapter_groups.snbt")["chapter_groups"]
    except Exception as e:
        print("FATAL", e); return 1
    gtitle = {g["id"]: g["title"] for g in groups}
    for g in groups: reg(g["id"], "group")
    tables = {}; tref = []
    for f in sorted((QDIR / "reward_tables").glob("*.snbt")):
        try: t = parse(f)
        except Exception as e: errs.append("%s: parse error %s" % (f.name, e)); continue
        tables[t["id"]] = f.name; reg(t["id"], f.name)
        for r in t["rewards"]: tref.append((f.name, "table", r["item"].get("id", "")))
    quest_ids = set(); deps = []; refs = []; counts = Counter(); per_chapter = {}
    for f in sorted((QDIR / "chapters").glob("*.snbt")):
        try: ch = parse(f)
        except Exception as e: errs.append("%s: parse error %s" % (f.name, e)); continue
        reg(ch["id"], f.name)
        if ch["group"] not in gtitle: errs.append("%s: unknown group" % f.name)
        per_chapter[f.name] = len(ch["quests"]); counts[gtitle.get(ch["group"], "?")] += len(ch["quests"])
        for q in ch["quests"]:
            reg(q["id"], f.name); quest_ids.add(q["id"])
            if not q.get("description"): errs.append("%s:%s no flavour text" % (f.name, q["id"]))
            if len(q.get("description", [])) > 12: errs.append("%s:%s >12 lines" % (f.name, q["id"]))
            for d in q.get("dependencies", []): deps.append((f.name, q["id"], d))
            for t in q["tasks"]:
                reg(t["id"], f.name)
                for k in ("item", "entity", "dimension", "structure", "biome"):
                    if k in t:
                        v = t[k]
                        if isinstance(v, dict): v = v.get("id", "")
                        refs.append((f.name, k, v))
            for r in q["rewards"]:
                reg(r["id"], f.name)
                if "item" in r:
                    refs.append((f.name, "reward", r["item"].get("id", "") if isinstance(r["item"], dict) else r["item"]))
                if r.get("type") == "random":
                    tid = int(r["table_id"].rstrip("L"))
                    hx = "%016X" % (tid & (2**64 - 1))
                    if hx not in tables: errs.append("%s: reward table %s missing" % (f.name, hx))
            if not q["tasks"] or not q["rewards"]: errs.append("%s:%s missing task or reward" % (f.name, q["id"]))
        ic = ch.get("icon")
        if isinstance(ic, str): refs.append((f.name, "icon", ic))
    refs += tref
    for f, q, d in deps:
        if d not in quest_ids: errs.append("%s:%s dependency %s missing" % (f, q, d))
    for i, n in ids.items():
        if n > 1: errs.append("duplicate id %s (%s)" % (i, where[i]))
        if not re.fullmatch(r"[0-9A-F]{16}", i): errs.append("bad id format %s" % i)
    unknown_ns = defaultdict(set); crown = set()
    slugs = {p.name[:-8] for p in MODS.glob("*.pw.toml")} | {p.name.split("-0")[0] for p in MODS.glob("crownfall*")}
    for f, k, v in refs:
        if not v or ":" not in v: errs.append("%s: bad %s id %r" % (f, k, v)); continue
        if v.startswith("#"):  # tag reference (e.g. #crownfall:any_village in kubejs/data); not a registry id
            if not (ROOT / "pack/kubejs/data" / v[1:].split(":")[0]).exists() and not v.startswith("#minecraft:"): errs.append("%s: tag %s has no kubejs data" % (f, v))
            continue
        ns = v.split(":")[0]
        if ns == "crownfall": crown.add(v); continue
        if ns not in NS: unknown_ns[ns].add(v)
        elif NS[ns] and NS[ns] not in slugs: unknown_ns[ns].add(v + " (mod %s not in pack)" % NS[ns])
    custom = ROOT / "custom-mod/src"
    lang = ""
    for p in custom.rglob("en_us.json"): lang += p.read_text()
    reg_src = "".join(p.read_text() for p in (custom / "main/java/com/crownfall").rglob("*.java"))
    # data-driven ids: dimensions and structures are JSON files, not Java registrations
    reg_src += " ".join(p.stem for sub in ("dimension", "worldgen/structure") for p in (custom / "main/resources/data/crownfall" / sub).glob("*.json"))
    unlisted = sorted(c for c in crown if c not in pend and c.split(":")[1].replace("_spawn_egg", "") not in reg_src and ("." + c.split(":")[1] + '"') not in lang)
    if "--write-pending" in sys.argv:
        kinds = {"dimension": "dimension (custom mod, being built)", "structure": "structure (custom mod worldgen)", "item": "item/entity (custom mod, being built)"}
        used = {}
        for f, k, v in refs:
            if v.startswith("crownfall:") and (v in pend or v in unlisted):
                used.setdefault(v, "dimension" if k == "dimension" else "structure" if k == "structure" else "item")
        keep = {l.split()[0]: l for l in PENDING.read_text().splitlines() if l.strip() and not l.startswith("#")} if PENDING.exists() else {}
        lines = ["# Crownfall ids used by the quest book that the custom mod does not define yet (generated by validate.py --write-pending).",
                 "# Remove a line once the id exists in custom-mod; validate.py flags any crownfall id that is in neither place."]
        for v in sorted(used): lines.append("%s  # %s" % (v, kinds[used[v]]))
        PENDING.write_text("\n".join(lines) + "\n"); print("wrote", len(used), "pending ids"); return 0
    for c in unlisted: errs.append("crownfall id not in mod and not in pending_ids.txt: " + c)
    if unknown_ns:
        for ns, v in sorted(unknown_ns.items()): errs.append("unknown namespace %s: %s" % (ns, sorted(v)[:3]))
    check_reward_tiers(errs)
    # FTB Quests reads ids with Long.parseLong(hex, 16): an id starting 8-F fails and is re-rolled on every load.
    bad = sorted(i for i in ids if isinstance(i, str) and len(i) == 16 and i[0] in "89ABCDEF")
    if bad: errs.append("%d object ids start with 8-F (FTB Quests can't parse them), e.g. %s" % (len(bad), bad[:3]))
    total = sum(counts.values())
    print("quests per group:"); [print("  %-36s %d" % kv) for kv in counts.items()]
    print("total quests:", total, "| chapters:", len(per_chapter), "| unique ids:", len(ids), "| pending crownfall ids used:", len([c for c in crown if c in pend]))
    if total < 450: errs.append("total %d < 450" % total)
    for e in errs[:80]: print("ERROR", e)
    print("%d error(s)" % len(errs))
    return 1 if errs else 0

if __name__ == "__main__":
    sys.exit(main())

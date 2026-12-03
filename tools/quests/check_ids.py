#!/usr/bin/env python3
"""Check every id the quest book uses against the live registries.

    python3 tools/quests/check_ids.py tools/out/server/kubejs/exports/crownfall_dump.json

The dump comes from the dev server's `crownfall_dump` command (tools/dev-server.sh,
tools/gate-test.sh). Checks items (tasks, rewards, chapter icons, reward tables),
entities, dimensions, structures, biomes and advancements. Item tags (#ns:tag)
and non-ASCII-free SNBT ids are skipped for tags only. Exit 1 if anything is missing.
"""
import json, re, sys, pathlib
sys.path.insert(0, str(pathlib.Path(__file__).resolve().parent))
import validate as V

d = json.load(open(sys.argv[1]))
reg = {"item": set(i["id"] for i in d["items"]), "entity": set(d["entities"]), "dimension": set(d["dimensions"]),
       "structure": set(d.get("structures", [])), "biome": set(d.get("biomes", [])),
       "advancement": set(d.get("advancements", []))}
used = {}  # (kind, id) -> where
def add(kind, v, where):
    if isinstance(v, dict): v = v.get("id", "")
    if v and not v.startswith("#"): used.setdefault((kind, v), where)

for f in sorted((V.QDIR / "chapters").glob("*.snbt")):
    ch = V.parse(f)
    if isinstance(ch.get("icon"), (str, dict)): add("item", ch["icon"], f.name)
    for q in ch["quests"]:
        if isinstance(q.get("icon"), (str, dict)): add("item", q["icon"], f.name)
        for t in q["tasks"]:
            for k in ("item", "entity", "dimension", "structure", "biome", "advancement"):
                if k in t: add(k, t[k], f.name)
        for r in q["rewards"]:
            if "item" in r: add("item", r["item"], f.name)
for f in sorted((V.QDIR / "reward_tables").glob("*.snbt")):
    for r in V.parse(f)["rewards"]:
        add("item", r["item"], f.name)
        if r.get("icon"): add("item", r["icon"], f.name)

missing = sorted((k, v, w) for (k, v), w in used.items() if v not in reg[k])
for k, v, w in missing: print("MISSING %-11s %-50s (%s)" % (k, v, w))
print("checked %d ids, %d missing" % (len(used), len(missing)))
sys.exit(1 if missing else 0)

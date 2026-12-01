#!/usr/bin/env python3
"""Sync docs/modlist.csv with the packwiz metadata after a batch.

    python3 tools/update-modlist.py <batch-name> <batch.csv> "<boot_tested text>"

For every pack/mods/*.pw.toml and pack/resourcepacks/*.pw.toml not yet recorded
in modlist.csv (matched by CurseForge project ID, then by name), the matching
row gets its CurseForge ID, file ID, jar, side, batch and boot-test result.
Mods with no row (pulled in as dependencies) get a new LIB row. Rows already
tested in an earlier batch keep their batch but get the new boot result.
"""
import csv, re, sys, tomllib
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
MODLIST = ROOT / "docs/modlist.csv"
batch, batch_csv, tested = sys.argv[1], Path(sys.argv[2]), sys.argv[3]


def norm(s):
    s = re.sub(r"\((forge|neoforge|forge/neoforge|fabric/forge)[^)]*\)", "", s, flags=re.I)
    s = re.sub(r"\[(forge)\]", "", s, flags=re.I)
    return re.sub(r"[^a-z0-9]", "", s.lower().replace("&", "and"))


rows = list(csv.DictReader(MODLIST.open(encoding="utf-8")))
fields = list(rows[0].keys())
by_id = {r["curseforge_id"]: r for r in rows if r["curseforge_id"]}
by_name = {norm(r["name"]): r for r in rows}

picks = {}
for p in csv.DictReader(batch_csv.open(encoding="utf-8")):
    picks[norm(p["name"])] = p
    picks[p["cf_slug"]] = p

metas = sorted((ROOT / "pack/mods").glob("*.pw.toml")) + sorted((ROOT / "pack/resourcepacks").glob("*.pw.toml"))
added, updated = [], []
for m in metas:
    t = tomllib.loads(m.read_text(encoding="utf-8"))
    cf = t.get("update", {}).get("curseforge", {})
    pid, fid = str(cf.get("project-id", "")), str(cf.get("file-id", ""))
    slug = m.name[: -len(".pw.toml")]
    row = by_id.get(pid)
    if row is None:
        row = by_name.get(norm(t["name"]))
        if row is None:
            p = picks.get(slug) or picks.get(norm(t["name"]))
            if p is not None:
                row = by_name.get(norm(p["name"]))
    if row is not None and row.get("added_in_batch") and row["file_id"] == fid:
        continue  # already recorded, unchanged
    new = row is None
    if new:
        row = {f: "" for f in fields}
        row.update(name=t["name"], category="lib", phase0_decision="LIB",
                   notes=f"Dependency pulled in by {batch}", status_1201_forge="available")
        rows.append(row)
        by_name[norm(t["name"])] = row
    p = picks.get(slug) or picks.get(norm(t["name"]))
    row.update(curseforge_id=pid, file_id=fid, version=t.get("filename", ""),
               side=t.get("side", "both"), boot_tested=tested, checked_on=tested.split()[-1])
    if not row.get("added_in_batch"):
        row["added_in_batch"] = batch
    if p is not None and not row.get("why_included"):
        row["why_included"] = p["why"]
    if new and p is not None:  # a batch pick with no Phase 0 row: not a library
        row.update(category=p["category"], phase0_decision="KEEP", notes=f"Picked in {batch}")
    by_id[pid] = row
    (added if new else updated).append(t["name"])

with MODLIST.open("w", newline="", encoding="utf-8") as f:
    w = csv.DictWriter(f, fieldnames=fields)
    w.writeheader()
    w.writerows(rows)
print(f"updated {len(updated)} rows, added {len(added)} dependency rows")
for n in added:
    print("  + dep:", n)

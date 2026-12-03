#!/usr/bin/env python3
"""No-dragons audit (spec §20, team rule: no dragon mods or added dragon content).

    python3 tools/dragon-audit.py tools/out/server/mods [--report out.md]

Reads every jar's en_us lang file and lists entity, item, block, spell and
effect entries whose key or English name contains "dragon" or "drake"/"wyvern"/
"wyrm", outside the minecraft namespace (the vanilla Ender Dragon is kept).
It only reads names, so a hit means "look at this", not "remove this mod".
Exit code 1 if any entity hits (a new dragon mob), else 0.
"""
import json, re, sys, zipfile
from pathlib import Path

WORDS = re.compile(r"dragon|drake|wyvern|wyrm", re.I)
# vanilla things that mods often reference or re-use
IGNORE = re.compile(r"ender_?dragon|dragon_?(egg|breath|head|fireball)|dragons?_?breath|mandrake|drakeling_?flower", re.I)
KINDS = ("entity.", "item.", "block.", "spell.", "effect.", "enchantment.")


def scan(jar):
    hits = []
    try:
        z = zipfile.ZipFile(jar)
    except zipfile.BadZipFile:
        return hits
    for n in z.namelist():
        if not re.fullmatch(r"assets/[^/]+/lang/en_us\.json", n):
            continue
        try:
            data = json.loads(z.read(n).decode("utf-8", "replace"))
        except Exception:
            continue
        for k, v in data.items():
            if not isinstance(v, str) or not k.startswith(KINDS):
                continue
            ns = k.split(".")[1] if k.count(".") >= 1 else ""
            if ns == "minecraft":
                continue
            text = f"{k} {v}"
            if WORDS.search(text) and not IGNORE.search(k):
                hits.append((k, v))
    return hits


def main():
    mods = Path(sys.argv[1])
    report = sys.argv[sys.argv.index("--report") + 1] if "--report" in sys.argv else None
    lines, entity_hit = ["# Dragon audit", ""], False
    for jar in sorted(mods.glob("*.jar")):
        hits = scan(jar)
        if not hits:
            continue
        lines.append(f"## {jar.name}")
        for k, v in hits[:40]:
            entity_hit |= k.startswith("entity.")
            lines.append(f"- `{k}` = {v}")
        if len(hits) > 40:
            lines.append(f"- … {len(hits) - 40} more")
        lines.append("")
    if len(lines) == 2:
        lines.append("No hits.")
    out = "\n".join(lines)
    print(out)
    if report:
        Path(report).write_text(out + "\n")
    sys.exit(1 if entity_hit else 0)


if __name__ == "__main__":
    main()

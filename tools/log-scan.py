#!/usr/bin/env python3
"""Crownfall log scanner (spec §16).

Reads a Minecraft Forge log (latest.log or debug.log) and:
  * lists every WARN/ERROR/FATAL line grouped by the logger (≈ the mod) that wrote it,
  * flags hard failures: mixin failures, missing dependencies, duplicate mods,
    missing registry entries, crash reports, server tick exceptions,
  * with --strict, also fails on any ERROR line not matched by the allowlist.

Usage:
  tools/log-scan.py path/to/latest.log [--report out.md] [--strict]
                    [--allowlist tools/log-allowlist.txt]

Exit code: 0 clean, 1 hard failures found (or unallowed ERRORs with --strict),
2 bad usage / file missing.
"""
import argparse
import re
import sys
from collections import defaultdict
from pathlib import Path

# [01Dec2026 14:00:00.123] [main/INFO] [net.minecraftforge.Foo/]: message
# [14:00:00] [Server thread/WARN] [ModernFix/]: message
LINE = re.compile(
    r"^\[(?P<time>[^\]]+)\] \[(?P<thread>[^\]]*)/(?P<level>TRACE|DEBUG|INFO|WARN|ERROR|FATAL)\]"
    r"(?: \[(?P<logger>[^\]]*)\])?: ?(?P<msg>.*)$"
)

HARD_FAILURES = [
    ("mixin failure", re.compile(r"Mixin apply (?:for mod \S+ )?failed|MixinApplyError|MixinTransformerError|ClassMetadataNotFoundException|InvalidMixinException|"
                                 r"Mixin transformation of \S+ failed|Critical injection failure", re.I)),
    ("missing dependency", re.compile(r"Missing or unsupported mandatory dependencies|"
                                      r"requires \S+ .*which is missing|ModResolutionException", re.I)),
    ("duplicate mod", re.compile(r"Found duplicate mods|DuplicateModsFoundException|Duplicate mod ?id", re.I)),
    ("missing registry entry", re.compile(r"Detected missing registry entries|Unidentified mapping|"
                                          r"missing registry|Registry entry .* (?:missing|not found)|"
                                          r"Unknown registry (?:key|element)", re.I)),
    ("crash", re.compile(r"This crash report has been saved to|Crash report saved to|"
                         r"Encountered an unexpected exception|Exception in server tick loop|"
                         r"Failed to start the minecraft server|Failed to load datapacks", re.I)),
    ("mod loading error", re.compile(r"Mod loading has failed|LoadingFailedException|"
                                     r"Failed to load mod|ModLoadingException", re.I)),
]


def mod_of(logger: str) -> str:
    """Best guess at which mod a logger belongs to."""
    if not logger:
        return "(no logger)"
    logger = logger.rstrip("/").split("/")[0]
    parts = logger.split(".")
    if len(parts) >= 3 and parts[0] in {"com", "net", "org", "dev", "io", "me", "de", "fr", "xyz", "team"}:
        return ".".join(parts[:3])
    return logger


def load_allowlist(path):
    pats = []
    if path and Path(path).is_file():
        for raw in Path(path).read_text(encoding="utf-8").splitlines():
            raw = raw.strip()
            if raw and not raw.startswith("#"):
                pats.append(re.compile(raw))
    return pats


def scan(text, allow):
    by_mod = defaultdict(lambda: {"WARN": [], "ERROR": [], "FATAL": []})
    hard = []
    unallowed_errors = []
    last_level, last_mod = None, None
    for n, line in enumerate(text.splitlines(), 1):
        m = LINE.match(line)
        if m:
            last_level, last_mod = m["level"], mod_of(m["logger"] or "")
            if last_level in ("WARN", "ERROR", "FATAL"):
                by_mod[last_mod][last_level].append((n, m["msg"]))
                if last_level in ("ERROR", "FATAL") and not any(p.search(line) for p in allow):
                    unallowed_errors.append((n, last_mod, m["msg"]))
        # stack-trace lines and multi-line messages are checked for hard failures too
        for kind, pat in HARD_FAILURES:
            if pat.search(line) and not any(p.search(line) for p in allow):
                hard.append((n, kind, line.strip()[:300]))
                break
    return by_mod, hard, unallowed_errors


def report(path, by_mod, hard, unallowed, strict):
    out = [f"# Log scan: `{path}`", ""]
    total = {lvl: sum(len(v[lvl]) for v in by_mod.values()) for lvl in ("FATAL", "ERROR", "WARN")}
    out.append(f"FATAL {total['FATAL']} · ERROR {total['ERROR']} · WARN {total['WARN']} · "
               f"hard failures {len(hard)}" + (f" · unallowed ERRORs {len(unallowed)}" if strict else ""))
    out.append("")
    if hard:
        out += ["## Hard failures", "", "| Line | Kind | Text |", "|---|---|---|"]
        out += [f"| {n} | {k} | `{t.replace('|', '/')}` |" for n, k, t in hard[:200]]
        out.append("")
    out += ["## WARN/ERROR by mod", "", "| Mod (logger) | FATAL | ERROR | WARN | First message |", "|---|---|---|---|---|"]
    rows = sorted(by_mod.items(), key=lambda kv: (-len(kv[1]["FATAL"]), -len(kv[1]["ERROR"]), -len(kv[1]["WARN"])))
    for mod, lv in rows:
        first = (lv["FATAL"] or lv["ERROR"] or lv["WARN"])[0][1][:140].replace("|", "/")
        out.append(f"| {mod} | {len(lv['FATAL'])} | {len(lv['ERROR'])} | {len(lv['WARN'])} | `{first}` |")
    out.append("")
    if strict and unallowed:
        out += ["## ERRORs not in the allowlist", "", "| Line | Mod | Message |", "|---|---|---|"]
        out += [f"| {n} | {mod} | `{msg[:200].replace('|', '/')}` |" for n, mod, msg in unallowed[:300]]
        out.append("")
    return "\n".join(out)


def main():
    ap = argparse.ArgumentParser(description=__doc__, formatter_class=argparse.RawDescriptionHelpFormatter)
    ap.add_argument("log")
    ap.add_argument("--report", help="write a Markdown report here")
    ap.add_argument("--strict", action="store_true", help="fail on any ERROR not in the allowlist")
    ap.add_argument("--allowlist", default=str(Path(__file__).with_name("log-allowlist.txt")))
    a = ap.parse_args()
    p = Path(a.log)
    if not p.is_file():
        print(f"log not found: {p}", file=sys.stderr)
        return 2
    text = p.read_text(encoding="utf-8", errors="replace")
    by_mod, hard, unallowed = scan(text, load_allowlist(a.allowlist))
    md = report(p, by_mod, hard, unallowed, a.strict)
    if a.report:
        Path(a.report).write_text(md + "\n", encoding="utf-8")
    print(md)
    failed = bool(hard) or (a.strict and bool(unallowed))
    print("\nRESULT:", "FAIL" if failed else "PASS")
    return 1 if failed else 0


if __name__ == "__main__":
    sys.exit(main())

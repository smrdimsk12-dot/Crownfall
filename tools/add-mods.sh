#!/usr/bin/env bash
# Adds every mod in a phase list to the packwiz pack, pinned to its newest
# 1.20.1 Forge file on CurseForge, and sets client-only mods to side = "client".
#
#   tools/add-mods.sh docs/phase1/phase1-mods.csv
#
# Needs: packwiz on PATH, network access to api.curseforge.com.
# Required dependencies are pulled in automatically (-y). Every failure is
# written to tools/out/add-failures.txt; the script exits non-zero if any.
set -uo pipefail
ROOT="$(cd "$(dirname "$0")/.." && pwd)"
LIST="${1:?usage: add-mods.sh <phase-list.csv>}"
OUT="$ROOT/tools/out"; mkdir -p "$OUT"
FAIL="$OUT/add-failures.txt"; : > "$FAIL"
PACKWIZ="${PACKWIZ:-packwiz}"

cd "$ROOT/pack"
# Columns: name,cf_slug,category,side,why[,cf_id]
# cf_id (CurseForge project ID) is used when set: packwiz's slug lookup can
# resolve to the wrong project (e.g. "project-mmo", "entityculling"), and the
# "why" text must not contain commas.
tail -n +2 "$ROOT/$LIST" | while IFS=, read -r name slug category side why cfid; do
  [ -z "$slug" ] && continue
  cfid="${cfid//[$'\r ']/}"
  echo "== $name ($slug${cfid:+ #$cfid})"
  if [ -n "$cfid" ]; then args=(--addon-id "$cfid"); else args=("$slug"); fi
  if ! "$PACKWIZ" curseforge add "${args[@]}" -y </dev/null >"$OUT/add-$slug.log" 2>&1; then
    echo "$name,$slug,add failed (see tools/out/add-$slug.log)" | tee -a "$FAIL"
    continue
  fi
  if [ "$side" = "client" ]; then
    # Find the metadata file: by project ID if known, else by slug (mods/ or resourcepacks/)
    meta=""
    if [ -n "$cfid" ]; then meta="$(grep -l "project-id = $cfid\$" mods/*.pw.toml resourcepacks/*.pw.toml 2>/dev/null | head -1)"; fi
    for d in mods resourcepacks; do [ -z "$meta" ] && [ -f "$d/$slug.pw.toml" ] && meta="$d/$slug.pw.toml"; done
    if [ -n "$meta" ]; then sed -i 's/^side = "both"/side = "client"/' "$meta"
    else echo "$name,$slug,added but no metadata file found: set side = client by hand" | tee -a "$FAIL"; fi
  fi
done
"$PACKWIZ" refresh >/dev/null
if [ -s "$FAIL" ]; then echo "Some mods failed, see $FAIL"; exit 1; fi
echo "All mods added."

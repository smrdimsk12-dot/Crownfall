#!/usr/bin/env bash
# Crownfall Phase 4 gate test (server side).
#
#   tools/gate-test.sh CROWNFALL_JAR
#
# Needs a server installed by `tools/boot-test.sh --keep` (tools/out/server).
# Starts a FRESH world with the pack's kubejs/ and config/, the crownfall jar
# and the dev-only scripts in tools/kubejs-test/, then runs
# `crownfall_gatetest run` (tools/kubejs-test/crownfall_gatetest.js) and
# `crownfall_dump` (post-cap stats for `tools/tier-audit.py --check`).
# Report: tools/out/gate-test-report.md. Exit 0 only if every check passed.
set -uo pipefail
ROOT="$(cd "$(dirname "$0")/.." && pwd)"
SRV="$ROOT/tools/out/server"
DEV="$ROOT/tools/dev-server.sh"
"$DEV" start "${1:-}" || { "$DEV" stop; echo "[gate-test] FAIL (server did not start)"; exit 1; }
mkdir -p "$SRV/kubejs/exports"
"$DEV" cmd "crownfall_gatetest run"
"$DEV" cmd "crownfall_dump"
for _ in $(seq 900); do  # loot rolls can take 10+ min on a slow box
  grep -q 'GATETEST-END' "$SRV/logs/latest.log" && grep -q 'crownfall-dump\]' "$SRV/logs/latest.log" && break
  sleep 2
done
"$DEV" stop
python3 -c "import json,sys; print(json.load(open(sys.argv[1]))['report'])" "$SRV/kubejs/exports/crownfall_gatetest.json" > "$ROOT/tools/out/gate-test-report.md" 2>/dev/null
grep -E 'GATETEST|ERROR.*(KubeJS|crownfall)' "$SRV/logs/latest.log" | cut -c1-400 | head -80
python3 "$ROOT/tools/tier-audit.py" --check "$SRV/kubejs/exports/crownfall_dump.json" || exit 1
grep -q 'GATETEST-END PASS' "$SRV/logs/latest.log" && { echo "[gate-test] PASS"; exit 0; }
echo "[gate-test] FAIL"; exit 1

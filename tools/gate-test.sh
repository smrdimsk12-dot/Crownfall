#!/usr/bin/env bash
# Crownfall Phase 4 gate test (server side).
#
#   tools/gate-test.sh [CROWNFALL_JAR]
#
# Needs a server installed by `tools/boot-test.sh --keep` (tools/out/server).
# 1. Copies the pack's kubejs/ and config/ over the test server, adds the
#    crownfall mod jar and the dev-only scripts in tools/kubejs-test/.
# 2. Starts a FRESH world, waits for "Done (", runs `crownfall_gatetest run`
#    (see tools/kubejs-test/crownfall_gatetest.js), then stops the server.
# 3. Copies the report to tools/out/gate-test-report.md and exits 0 only if
#    every check passed.
set -uo pipefail
ROOT="$(cd "$(dirname "$0")/.." && pwd)"
SRV="$ROOT/tools/out/server"
JAVA="${JAVA:-java}"
JAR="${1:-}"
[ -f "$SRV/run.sh" ] || { echo "run tools/boot-test.sh --keep first"; exit 2; }
cd "$SRV"
rm -rf kubejs/server_scripts kubejs/startup_scripts kubejs/data kubejs/exports
cp -r "$ROOT/pack/kubejs/." kubejs/
cp -r "$ROOT/pack/config/." config/
cp "$ROOT/tools/kubejs-test/"*.js kubejs/server_scripts/
rm -f mods/crownfall-*.jar
[ -n "$JAR" ] && cp "$JAR" mods/
sed -i 's/^level-name=.*/level-name=gate-test-world/' server.properties
rm -rf gate-test-world logs crash-reports
mkfifo console.in 2>/dev/null || true
( exec 3<>console.in; bash run.sh nogui <&3 ) > "$ROOT/tools/out/gate-server-stdout.log" 2>&1 &
PID=$!
exec 4>console.in
START=$(date +%s); RESULT=timeout
while kill -0 $PID 2>/dev/null; do
  grep -q 'Done (' logs/latest.log 2>/dev/null && { RESULT=done; break; }
  ls crash-reports/*.txt >/dev/null 2>&1 && { RESULT=crash; break; }
  grep -q "Failed to load datapacks\|Failed to start the minecraft server" logs/latest.log 2>/dev/null && { RESULT=datapack-fail; break; }
  [ $(( $(date +%s) - START )) -ge 900 ] && break
  sleep 2
done
echo "[gate-test] boot: $RESULT after $(( $(date +%s) - START ))s"
if [ "$RESULT" = done ]; then
  echo "crownfall_gatetest run" >&4
  for _ in $(seq 300); do grep -q 'GATETEST-END' logs/latest.log && break; sleep 2; done
fi
echo stop >&4
for _ in $(seq 60); do kill -0 $PID 2>/dev/null || break; sleep 1; done
kill_tree() { local c; for c in $(pgrep -P "$1"); do kill_tree "$c"; done; kill "$1" 2>/dev/null; }
kill_tree $PID; exec 4>&-; rm -f console.in
cp kubejs/exports/crownfall_gatetest.md "$ROOT/tools/out/gate-test-report.md" 2>/dev/null
grep -E 'GATETEST|crownfall-dump|ERROR.*(KubeJS|kubejs|lootjs|crownfall)' logs/latest.log | tail -60
grep -q 'GATETEST-END PASS' logs/latest.log && { echo "[gate-test] PASS"; exit 0; }
echo "[gate-test] FAIL"; exit 1

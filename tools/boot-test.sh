#!/usr/bin/env bash
# Crownfall dedicated-server boot test (spec §16).
#
#   tools/boot-test.sh [--keep] [--timeout SECONDS]
#
# 1. Serves pack/ locally with `packwiz serve`.
# 2. Installs the Forge server version named in pack/pack.toml into tools/out/server/.
# 3. Installs the pack's server-side mods with packwiz-installer (side = server).
# 4. Starts the server headless, waits for "Done (", then sends "stop".
# 5. Runs tools/log-scan.py --strict on logs/latest.log and fails on mixin errors,
#    missing dependencies, duplicate mod IDs, missing registry entries, crashes,
#    or any ERROR not in tools/log-allowlist.txt.
#
# Needs: Java 17, packwiz, python3, curl, and network access to
# maven.minecraftforge.net, Mojang's launcher/library hosts, github.com
# (packwiz-installer) and the CurseForge/Modrinth download hosts.
# CurseForge mods whose authors block third-party downloads are listed by
# packwiz-installer; put those jars in tools/manual-mods/ and re-run.
#
# Exit code: 0 PASS, 1 FAIL, 2 setup error.
set -uo pipefail
ROOT="$(cd "$(dirname "$0")/.." && pwd)"
OUT="$ROOT/tools/out"
SRV="$OUT/server"
TIMEOUT=900
KEEP=0
while [ $# -gt 0 ]; do
  case "$1" in
    --keep) KEEP=1 ;;
    --timeout) TIMEOUT="$2"; shift ;;
    *) echo "unknown option $1"; exit 2 ;;
  esac
  shift
done
PACKWIZ="${PACKWIZ:-packwiz}"
JAVA="${JAVA:-java}"
PORT="${PACK_PORT:-8089}"
MC="$(sed -n 's/^minecraft = "\(.*\)"/\1/p' "$ROOT/pack/pack.toml")"
FORGE="$(sed -n 's/^forge = "\(.*\)"/\1/p' "$ROOT/pack/pack.toml")"
INSTALLER_VER="${PACKWIZ_INSTALLER_BOOTSTRAP_VERSION:-v0.0.3}"
log() { echo "[boot-test] $*"; }
die() { log "SETUP ERROR: $*"; exit 2; }

"$JAVA" -version 2>&1 | grep -q 'version "17' || log "warning: Forge 47 targets Java 17; found: $("$JAVA" -version 2>&1 | head -1)"
command -v "$PACKWIZ" >/dev/null || die "packwiz not on PATH"
[ -n "$MC" ] && [ -n "$FORGE" ] || die "could not read versions from pack/pack.toml"

[ "$KEEP" = 1 ] || rm -rf "$SRV"
mkdir -p "$SRV"
cd "$SRV"

# 1. Forge server
if [ ! -f run.sh ]; then
  log "installing Forge $MC-$FORGE"
  url="https://maven.minecraftforge.net/net/minecraftforge/forge/$MC-$FORGE/forge-$MC-$FORGE-installer.jar"
  curl -fsSL -o forge-installer.jar "$url" || die "cannot download $url"
  "$JAVA" -jar forge-installer.jar --installServer > "$OUT/forge-install.log" 2>&1 || die "Forge install failed (tools/out/forge-install.log)"
  rm -f forge-installer.jar forge-installer.jar.log
fi

# 2. Pack contents (server side only)
log "serving pack on :$PORT"
# Mods whose authors opted out of third-party downloads can't be installed by
# packwiz-installer. They are listed in tools/server-test-skip.txt and left out
# of the server test (served from a copy of the pack with side = "client").
# Players get them through the CurseForge app; server hosts add them by hand.
TESTPACK="$OUT/pack-test"
rm -rf "$TESTPACK"; cp -r "$ROOT/pack" "$TESTPACK"
SKIPPED=0
if [ -f "$ROOT/tools/server-test-skip.txt" ]; then
  while read -r meta _; do
    case "$meta" in ''|'#'*) continue ;; esac
    [ -f "$TESTPACK/$meta" ] && sed -i 's/^side = "both"/side = "client"/' "$TESTPACK/$meta" && SKIPPED=$((SKIPPED + 1))
  done < "$ROOT/tools/server-test-skip.txt"
fi
log "left out of the server test (download opt-out): $SKIPPED"
( cd "$TESTPACK" && "$PACKWIZ" refresh >/dev/null && exec "$PACKWIZ" serve --port "$PORT" ) > "$OUT/packwiz-serve.log" 2>&1 &
SERVE_PID=$!
trap 'kill $SERVE_PID 2>/dev/null' EXIT
for _ in $(seq 30); do curl -fs "http://localhost:$PORT/pack.toml" >/dev/null && break; sleep 1; done
[ -f packwiz-installer-bootstrap.jar ] || curl -fsSL -o packwiz-installer-bootstrap.jar \
  "https://github.com/packwiz/packwiz-installer-bootstrap/releases/download/$INSTALLER_VER/packwiz-installer-bootstrap.jar" \
  || die "cannot download packwiz-installer-bootstrap"
# Fetch packwiz-installer directly: the bootstrap's self-update calls api.github.com,
# which is rate-limited or blocked in some CI/cloud networks.
[ -f packwiz-installer.jar ] || curl -fsSL -o packwiz-installer.jar \
  "https://github.com/packwiz/packwiz-installer/releases/latest/download/packwiz-installer.jar" \
  || die "cannot download packwiz-installer"
log "installing server-side mods"
"$JAVA" -jar packwiz-installer-bootstrap.jar --bootstrap-no-update -g -s server "http://localhost:$PORT/pack.toml" > "$OUT/packwiz-install.log" 2>&1 \
  || { log "packwiz-installer failed; manual downloads needed? see tools/out/packwiz-install.log"; grep -i -A40 'manual' "$OUT/packwiz-install.log" | head -60; exit 1; }
[ -d "$ROOT/tools/manual-mods" ] && cp -n "$ROOT/tools/manual-mods/"*.jar mods/ 2>/dev/null
log "mods installed: $(ls mods/*.jar 2>/dev/null | wc -l)"

# 3. Server settings for a throwaway test world
echo "eula=true" > eula.txt
cat > server.properties <<PROPS
online-mode=false
server-port=25599
level-name=boot-test-world
level-seed=crownfall
difficulty=hard
spawn-protection=0
max-players=4
view-distance=8
simulation-distance=8
PROPS
echo "-Xms4G -Xmx8G" > user_jvm_args.txt
rm -rf boot-test-world logs crash-reports

# 4. Boot
log "starting server (timeout ${TIMEOUT}s)"
START=$(date +%s)
mkfifo console.in 2>/dev/null || true
( exec 3<>console.in; bash run.sh nogui <&3 ) > "$OUT/server-stdout.log" 2>&1 &
SERVER_PID=$!
exec 4>console.in
RESULT=timeout
while kill -0 $SERVER_PID 2>/dev/null; do
  if grep -q 'Done (' logs/latest.log 2>/dev/null; then RESULT=done; break; fi
  if ls crash-reports/*.txt >/dev/null 2>&1; then RESULT=crash; break; fi
  # A broken datapack stops the server without a crash report, and stray
  # non-daemon threads keep the JVM alive, so catch it from the log.
  if grep -q "Failed to load datapacks\|Failed to start the minecraft server" logs/latest.log 2>/dev/null; then RESULT=datapack-fail; break; fi
  [ $(( $(date +%s) - START )) -ge "$TIMEOUT" ] && break
  sleep 2
done
BOOT_SECONDS=$(( $(date +%s) - START ))
[ "$RESULT" = timeout ] && ! kill -0 $SERVER_PID 2>/dev/null && RESULT=exited
log "boot result: $RESULT after ${BOOT_SECONDS}s"
# HOLD=<seconds> keeps a booted server running a little longer (to test
# scheduled startup scripts) before it is stopped.
if [ "$RESULT" = done ] && [ -n "${HOLD:-}" ]; then log "holding ${HOLD}s"; sleep "$HOLD"; fi
if kill -0 $SERVER_PID 2>/dev/null; then
  echo stop >&4
  for _ in $(seq 60); do kill -0 $SERVER_PID 2>/dev/null || break; sleep 1; done
  kill $SERVER_PID 2>/dev/null
fi
# After a crash the JVM (a grandchild of SERVER_PID) can linger and keep
# 4–8 GB of heap; kill the whole tree so repeated runs don't run out of memory.
kill_tree() { local c; for c in $(pgrep -P "$1"); do kill_tree "$c"; done; kill "$1" 2>/dev/null; }
kill_tree $SERVER_PID
exec 4>&-
rm -f console.in

# 5. Scan
REPORT="$OUT/boot-test-report.md"
SCAN=0
if [ -f logs/latest.log ]; then
  python3 "$ROOT/tools/log-scan.py" logs/latest.log --strict --report "$OUT/log-scan.md" > /dev/null || SCAN=1
else
  SCAN=1
fi
{
  echo "# Boot test $(date -u +%Y-%m-%dT%H:%MZ)"
  echo
  echo "- Minecraft $MC, Forge $FORGE, $(ls mods/*.jar 2>/dev/null | wc -l) server-side mod jars ($SKIPPED opt-out mods left out, see tools/server-test-skip.txt)"
  echo "- Boot result: **$RESULT** after ${BOOT_SECONDS}s"
  echo "- Log scan: $([ $SCAN = 0 ] && echo PASS || echo FAIL) (details in log-scan.md)"
  ls crash-reports/*.txt 2>/dev/null | sed 's/^/- Crash report: /'
} > "$REPORT"
cat "$REPORT"
[ -f "$OUT/log-scan.md" ] && head -40 "$OUT/log-scan.md"
if [ "$RESULT" = done ] && [ $SCAN = 0 ]; then log PASS; exit 0; fi
log FAIL; exit 1

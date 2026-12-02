#!/usr/bin/env bash
# Dev helper: a long-running test server for KubeJS work (not used by CI).
#   tools/dev-server.sh start [JAR]   fresh world, pack kubejs/config + tools/kubejs-test scripts
#   tools/dev-server.sh cmd "<command>"
#   tools/dev-server.sh sync          re-copy kubejs scripts (then: cmd reload)
#   tools/dev-server.sh stop
set -uo pipefail
ROOT="$(cd "$(dirname "$0")/.." && pwd)"
SRV="$ROOT/tools/out/server"
cd "$SRV" || exit 2
sync_scripts() {
  rm -rf kubejs/server_scripts kubejs/startup_scripts kubejs/data
  cp -r "$ROOT/pack/kubejs/." kubejs/
  cp "$ROOT/tools/kubejs-test/"*.js kubejs/server_scripts/
}
case "$1" in
  start)
    sync_scripts; cp -r "$ROOT/pack/config/." config/
    rm -f mods/crownfall-*.jar; [ -n "${2:-}" ] && cp "$2" mods/
    sed -i 's/^level-name=.*/level-name=gate-test-world/' server.properties
    # The gate test rolls every chest table in one tick; don't let the watchdog kill it.
    grep -q '^max-tick-time' server.properties && sed -i 's/^max-tick-time=.*/max-tick-time=-1/' server.properties || echo 'max-tick-time=-1' >> server.properties
    rm -rf gate-test-world logs crash-reports kubejs/exports; mkdir -p kubejs/exports; : > console.cmds
    nohup bash -c "tail -n0 -f console.cmds | bash run.sh nogui" > "$ROOT/tools/out/dev-server-stdout.log" 2>&1 &
    for _ in $(seq 450); do
      grep -q 'Done (' logs/latest.log 2>/dev/null && { echo "server up"; exit 0; }
      ls crash-reports/*.txt >/dev/null 2>&1 && { echo crash; exit 1; }
      grep -q "Failed to load datapacks\|Failed to start the minecraft server" logs/latest.log 2>/dev/null && { echo datapack-fail; exit 1; }
      sleep 2; done; echo timeout; exit 1 ;;
  cmd) echo "$2" >> console.cmds ;;
  sync) sync_scripts ;;
  stop) echo stop >> console.cmds; for _ in $(seq 60); do pgrep -f "@user_jvm_args" >/dev/null || break; sleep 1; done
        pkill -f "@user_jvm_args"; pkill -f "tail -n0 -f console.cmds"; echo stopped ;;
esac

# Known issues

| Date | Issue | Mod(s) | Status | Outcome |
|---|---|---|---|---|
| 2026-12-01 | Build machine cannot reach Modrinth/CurseForge directly (network policy). Research is done through a browser instead; packwiz downloads in Phase 1 need these hosts allowed | — | Open | Ask the team to allow api.modrinth.com, cdn.modrinth.com, www.curseforge.com, edge.forgecdn.net |
| 2026-12-01 | Phase 1 thread could not reach mod hosts or the Forge maven (the session started before the new cloud environment existed), so no mods are pinned or boot-tested yet | — | Open | A new session on the "acess" environment runs `tools/add-mods.sh` and `tools/boot-test.sh` |

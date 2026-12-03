# Phase 1: skeleton pack (~150 mods)

Spec §18. Goal: libraries, performance, core RPG, combat, JEI/Jade/maps, Lootr, FTB suite, KubeJS and Essential, booting clean.

## The list

`phase1-mods.csv` holds the **101 mods we pick directly** (100 + Iron's Spells, pulled forward), all taken from `docs/modlist.csv` rows marked KEEP or LIB (plus the OPTION picks below). Their required libraries are added automatically by packwiz, which should bring the pack to roughly 140–150 jars. Content mods (worldgen, structures, mobs, bosses, dimensions, magic, gear, food, building, kingdom) wait for Phase 2 batches of ≤25.

| Category | Mods | Notes |
|---|---|---|
| Libraries | 9 | More arrive as dependencies |
| Performance | 21 | Embeddium stack, ModernFix, FerriteCore, Canary, spark, Chunky … |
| Core RPG | 8 | Origins + Origins: Classes + Medieval Origins Revival, Project MMO, Passive Skill Trees, Game/Item Stages, XP Tome |
| Combat | 6 | Better Combat, Combat Roll, playerAnimator, Shoulder Surfing Reloaded, Shield Expansion, target dummy |
| UI | 16 | JEI, Jade, JER, Xaero's maps, tooltips, mob health bars … |
| QoL | 23 | Storage, Waystones, FTB Teams/Chunks/Ultimine, Corpse … |
| Loot + scripting | 6 | Lootr, KubeJS, LootJS, Almost Unified, Paxi, FTB Quests |
| Multiplayer | 1 | Essential |
| Atmosphere (client) | 10 | Sound Physics, AmbientSounds, Oculus, EMF/ETF … |

**OPTION picks made for Phase 1** (also in `docs/decisions.md`): Shoulder Surfing Reloaded over Better Third Person, Xaero's maps over JourneyMap, FTB Chunks over Open Parties and Claims, Sophisticated Storage without Iron Chests.

**Held back to Phase 2:** revive mod (PlayerRevive vs Hardcore Revival), Auto Leveling/Champions/In Control (scaling goes in with the mobs it scales), Simple Voice Chat (check against Essential first), FancyMenu (Phase 10), Small Ships, ParCool (balance test).

## How to build it

Everything comes from CurseForge (the team chose CurseForge-only distribution), so each mod is pinned to an exact CurseForge file ID.

```bash
go install github.com/packwiz/packwiz@latest        # or a release binary
tools/add-mods.sh docs/phase1/phase1-mods.csv       # pins every mod + its dependencies (fresh pack only)
JAVA=/path/to/java17 tools/boot-test.sh             # dedicated server boot + strict log scan
packwiz curseforge export                           # CurseForge zip (run inside pack/)
```

## Definition of done (spec §18) and where we are

| Item | Status |
|---|---|
| packwiz pack (`pack/pack.toml`, `index.toml`) | Done: Forge 47.4.29, 121 mod jars + 1 resource pack |
| `tools/boot-test.sh`, `tools/log-scan.py`, `tools/add-mods.sh` | Run for real on 2026-12-01 and fixed (see report) |
| Phase 1 mod list | Done (this folder); `cf_id` column pins projects packwiz can't find by slug |
| Mods pinned | Done, CurseForge only. MOR 6.6.0 and Icarus 2.13.2 are pinned on purpose: don't `packwiz update --all` |
| Dedicated server boots clean | **Done**: PASS on 2026-12-01 ([report](../playtests/2026-12-01-phase1-boot.md)) |
| Client boots < 3 min | **Launches** (marko, 2026-12-01, 0.1.1-alpha via CurseForge app); boot time not yet measured |
| 2-player Essential session | Needs humans |
| Git tag `v0.1` | Client launch timed by marko (~20 s). 2-player Essential session deferred by marko. Tag must be created on GitHub by marko (cloud sessions cannot push tags) |

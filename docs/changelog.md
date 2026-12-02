# Changelog

## Unreleased (Phase 0)
- 2026-12-01: Repository layout created per spec §3. Phase 0 research and design documents started.
- 2026-12-01: Phase 0 research delivered: cisco-analysis, mod-availability (339 mods checked against Modrinth/CurseForge), combat, scaling and worldgen decisions. Drafts of design-bible.md and progression.md. Balance sheet templates. modlist.csv skeleton.
- 2026-12-01: Team answers to §17 applied: vanilla Ender Dragon kept (Void Sovereign now optional), emotional "Pentarchy" story layer, art-team spec guide, CurseForge only, MIT code / ARR art.
- 2026-12-01: Design bible and progression approved by marko. Phase 0 complete.

## Unreleased (Phase 1)
- 2026-12-01: packwiz pack initialised (Minecraft 1.20.1, Forge 47.4.0 placeholder). Phase 1 mod list (100 mods + dependencies) in `docs/phase1/`. Tools: `add-mods.sh`, `boot-test.sh`, `log-scan.py`. No mods pinned yet.
- 2026-12-01: Phase 1 mods pinned from CurseForge: 121 jars (101 picks + 21 dependencies, Iron's Spells pulled forward) + Medieval Music resource pack. Forge 47.4.29. Dedicated server boot test PASS (Done in 19 s, strict log scan clean with 2 allowlisted MOR issues). Client not yet tested. Report: docs/playtests/2026-12-01-phase1-boot.md
- 2026-12-01: 0.1.1-alpha: Kotlin for Forge pinned to 4.12.0 (4.13.0 crashed the client at launch, KI-7).
- 2026-12-01: marko confirmed 0.1.1-alpha launches in the CurseForge app.
- 2026-12-01: Phase 1 client launch timed by marko: main menu in ~20 s. 2-player Essential session deferred by marko (still pending). PRs #1–#4 merged to main; `v0.1` tag to be created on GitHub by marko (cloud sessions can't push tags).

## Unreleased (Phase 2)
- 2026-12-01: Batches 1–9 added (see `docs/phase2/README.md`): worldgen, caves, Nether/End terrain, ~40 structure mods with Sparse Structures ×1.8, 9 dimensions (Aether + Deep Aether + Redux, Twilight Forest, Blue Skies, Deeper and Darker, Undergarden, Bumblezone, Alex's Caves biomes), boss mods, mob mods, scaling (Auto Leveling, Champions, Improved Mobs, In Control!), revive, gear and loot (Apotheosis, Epic Knights, Simply Swords…), Ars Nouveau magic, MineColonies + Villager Recruits, food, building. Every batch: server boot PASS + strict log scan. Pack 0.2.0-alpha.7 client launch on marko's PC PASS (main menu ~2 min, 307 mods).
- 2026-12-01: Configs: Sparse Structures spread 1.8, Apotheosis natural boss spawns off, In Control! empty areas.json, ModernFix dynamic DFU off (Structurize schematics).
- 2026-12-01: Batch 10 (research round 1, 0.2.0-alpha.10): 14 picks + GTBC's SpellLib, server boot PASS. Every Compat tried and removed (block count and load time).
- 2026-12-01: Batch 11 (research round 2, 0.2.0-alpha.11): 12 picks + CoFH Core, Modonomicon, SmartBrainLib, server boot PASS. Occultism's Dragon Familiar ritual removed by KubeJS (no-dragons rule).
- 2026-12-01: Batch 12 (research round 3, 0.2.0-alpha.12): 11 picks + Kambrik, Mysterious Mountain Lib, server boot PASS. Corn Delight chest loot fixed via KubeJS data.
- 2026-12-01: Batch 13 (research round 4, 0.2.0-alpha.13): 11 picks + Cobweb, CorgiLib, Data Anchor, server boot PASS. `boot-test.sh` now kills the whole server process tree after a crash.
- 2026-12-02: Batch 14 (research round 5, 0.2.0-alpha.14): 15 picks, server boot PASS. Pack at 394 mods: Phase 2 mod-count target reached. Rats' dragon upgrade removed by KubeJS.
- 2026-12-02: Batch 15 (0.2.0-alpha.15): Drippy Loading Screen and FancyMenu (+ Konkrete, Melody), client-only, for Designer Pack 5's loading screen and main menu.
- 2026-12-02: 0.2.0-alpha.16 configs (`docs/phase2/configs.md`): Auto Leveling per-dimension tiers to the §8.2 Crownfall preset, Improved Mobs stat scaling off (one owner per stat), Champions elite chance 4 %, blood moons 8 %/7 nights ×2.0, In Control! safe zone (no Mutant Monsters < 1,500 blocks, no hostile mod mobs < 300 blocks), Sparse Structures tiers for mega-dungeons and boss arenas.
- 2026-12-02: 0.2.0-alpha.17: custom Crownfall mod `crownfall-0.3.0-alpha.3.jar` (PR #8: Squire's Steel, Bandits, Bandit Lord, Fallen Paladin, scaling engine off while Auto Leveling is present) bundled in `pack/mods/` for playtests. Server boot PASS (Done 158 s). Replace with the merged build once PR #8 lands.
- 2026-12-02: 0.2.0-alpha.18: fixes the alpha.16 client crash (Neat pinned to 37 for Auto Leveling, KI-56) and cleans the main menu (Aether/Redux/Cumulus/Quark buttons and logo off, FancyMenu editor bar hidden, KI-57).
- 2026-12-02: 0.2.0-alpha.19: no PMMO level-up fireworks (KI-59); automatic background pre-generation of 512 blocks around spawn on new worlds (KI-58). `boot-test.sh` gains `HOLD=<s>` to keep the server up for scheduled scripts.
- 2026-12-01: Tools: `dragon-audit.py` (no-dragon check on lang files), `update-modlist.py`, `server-test-skip.txt` for download-opt-out mods; boot test now fails fast on datapack load errors.

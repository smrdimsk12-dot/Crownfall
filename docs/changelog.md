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

## Unreleased (Phase 3: custom mod MVP)
- 2026-12-01: `custom-mod/` builds `crownfall-0.3.0-alpha.1.jar` (Forge 47.4.29, GeckoLib 4.8.6). Squire's Steel armor + 6 weapons (Better Combat movesets; placeholder weapon icons), the Bandit (4 variants), the Bandit Lord (2 phases, intro, death scene, arena rules, party scaling, wipe reset, per-player loot, first-kill advancement), scaling engine v1 (yields to Auto Leveling while installed), "Lv N" mob HUD, placeholder Lord's Hall with `/crownfall arena bandit_lord`. Datagen for models, lang, loot, recipes, tags, sounds, advancements. 15 GameTests pass. Report: docs/playtests/2026-12-01-phase3-custom-mod.md
- 2026-12-02: 0.3.0-alpha.2: designer's Squire's Steel weapon icons and 3D held longsword/spear; six T1 trinkets as Curios items (Copper Band, Bandit Signet, Pilgrim's Pendant, Squire's Belt, Lucky Horseshoe, Waywatcher Lantern); Squire's Spurs and the Bandit Lord's Keepsake (wooden toy knight, readable memory) drop for every player who fought him. 17 GameTests pass.
- 2026-12-02: 0.3.0-alpha.3: **the Fallen Paladin**, T2 story boss (designer's model, both textures, 14 animations): sword work with a glint before every hit, parry and block rules, his own shield guard and bash, holy beams, phase 2 judgment leap, 7 s death scene with the curse lifting and the knighting. The Knight's Seal (T2 gate) and his Keepsake (prayer card) drop for every player who fought him. Placeholder cathedral crossing with `/crownfall arena fallen_paladin`. 25 GameTests pass.
- 2026-12-02: 0.3.0-alpha.4: **batch 1 of the approved art (T1–T2)**. Knightsteel armor, longsword, arming sword, mace, spear, rondel, crossbow and kite shield (blocks and parries like a vanilla shield); six T2 trinkets (Knight's Signet, Vigil Ring, Sun Medallion, Knight's Sword-Belt, Prayer Beads, Knight's Pennon in a new Curios back slot); the Bandit Lord's Cleaver and Oathkeeper as rare boss drops; cathedral props (sun shrine, candelabrum, reliquary, knight effigy, cracked great bell, sunglass and pane). New mobs on a shared timed-attack framework: **goblins** (cutter, slinger, drummer), the **Bandit Captain** (and 8 % Warlords), the **Cursed Templar** (parry teacher; collapses and rises), **forest deer** and **glowmoths**. 38 GameTests pass.

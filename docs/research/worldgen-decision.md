# Worldgen decision: biomes, terrain and structure spacing

> Phase 0 research, 2026-12-01. Spec §2.5 and §5.3. Availability from Modrinth (forge + 1.20.1) and CurseForge (1.20.1 + Forge filter), 2026-12-01. Details in `mod-availability.md`.

## 1. Goals

- **Bright and readable.** Big skies, clear landmarks, colourful biomes; no murky swamps everywhere.
- **One biome philosophy**, not three biome mods fighting for TerraBlender regions.
- **60–75 structure mods without spam.** Structures should feel like discoveries, spaced so you see one or two on the horizon, not five overlapping.
- **Performance budget**: worldgen is the main cause of lag when exploring new chunks (DawnCraft and Cisco reviews complain about it). Fewer, better worldgen mods + Chunky pregen for hosts.

## 2. Overworld: biomes and terrain

| Option | Mods | Verdict |
|---|---|---|
| **A. Terralith + Tectonic** | Terralith 2.5.4 (Stardust Labs), Tectonic 3.0.17 | **Chosen.** Datapack-style biomes made from vanilla blocks, so they need no extra block registries and fit every texture pack and shader. Tectonic gives dramatic mountains, deep valleys and rivers that sell the "fantasy kingdom" look. Tectonic is designed to run with Terralith |
| B. Biomes O' Plenty | BOP 19.0.0.96 | Rejected as the main set: many new blocks and woods, more registry weight, overlaps Terralith. Two biome mods would dilute both |
| C. Oh The Biomes We've Gone (BYG successor) | CurseForge only on 1.20.1 | Rejected: heaviest option, many exotic biomes that break the medieval tone |
| D. Regions Unexplored | F-0.5.6 | Kept as **TBD**: only if playtests say the world feels samey; would be configured down to a few biomes |

**Small biome additions** (each adds flavour, not a second philosophy): **Ecologics** (coconut beaches, flowering forests), **Whisperwoods** (spooky-but-fun forest mobs), **Atmospheric** (TBD: deserts/rainforests; only if they don't crowd Terralith).

## 3. Caves

- **YUNG's Better Caves** (2.0.7, Sep 2026): better cave shapes, lighting-friendly.
- **Galosphere** (amethyst/crystal caves, bright).
- **YUNG's Cave Biomes** and **Darker Depths**: TBD, add only if the underground feels empty. Alex's Caves is a strong new candidate (bright, unique cave biomes) but adds dimension-scale content; audit it for dragon-like mobs first.

## 4. Nether (T4)

| Mod | Role | Verdict |
|---|---|---|
| **Incendium** (5.3.5) | Nether biomes + big castles/fortresses | **Chosen** (bright-ish, dramatic, huge structures for T4) |
| **Nether Depths Upgrade** (3.1.5) | Lava ocean life | **Chosen** (small, no overlap) |
| **YUNG's Better Nether Fortresses** | Fortress overhaul | **Chosen** |
| Bygone Nether (1.3.2, last file 2023) | Biomes + fortress replacement | **Rejected**: overlaps Incendium and YUNG's fortresses; stale |

## 5. End (T7)

The vanilla Ender Dragon stays (team decision), so the main island must stay intact.

| Mod | Verdict |
|---|---|
| **Nullscape** | **Chosen**: dramatic outer-island terrain, vanilla blocks |
| **MES (Moog's End Structures)** + **Medieval Buildings [End Edition]** | **Chosen**: End structures that fit a medieval theme |
| **YUNG's Better End Island** | TBD: reworks the dragon fight's main island; fine now that the dragon is kept, test for balance |
| Unusual End / End's Phantasm / Endless Biomes | Pick **at most one** after a visual test (biome mods in the End can conflict with Nullscape's terrain) |
| End Remastered | TBD: replaces eyes of ender with collectible eyes from dungeons; could become part of the T7 gate, or clash with our own key items |

## 6. Structure spacing (the anti-spam plan)

With ~70 structure mods, default spacing would put a structure every few dozen blocks. The plan, in layers:

1. **Global multiplier: Sparse Structures** (3.0, MIT). Multiplies spacing/separation of every `structure_set` (vanilla and modded) by one factor. Start at **×1.8**, tune in Phase 2 structure tours. (Structure Essentials is the backup if Sparse Structures misbehaves with a specific mod.)
2. **Per-mod configs** for mods that have their own spacing settings (When Dungeons Arise, YUNG's, IDAS, Repurposed Structures, Dungeons Enhanced).
3. **Exclusion zones** in `structure_set` overrides (datapack via KubeJS/Paxi): big dungeons exclude each other and villages within a radius so mega-structures never overlap.
4. **Tier by distance**: big T2+ dungeons get a minimum distance from spawn (In Control!-style "safe radius" for structures too), so the first 1,000 blocks hold small ruins and villages, not a When Dungeons Arise fortress. This also fixes the "best gear 10 minutes in" problem from Cisco's.
5. **Remove weak duplicates**: if two mods add near-identical small ruins, disable one mod's set by datapack.
6. **Biome fit**: check each structure's biome tags against Terralith biomes (Terralith biomes use their own IDs; some mods only spawn in vanilla biome IDs and would never appear).
7. **Our own dungeons** (spec §6.6) get their own `structure_set`s with salts and exclusion zones so they never overlap mod structures.

**Testing:** a fixed test seed + a teleport tour list (`tools/structure-tour.txt`, Phase 2): visit 50 random points at 1k, 3k and 6k blocks; record structure density, overlaps and floating/buried structures.

## 7. Performance notes

- All chosen Overworld biome mods use vanilla blocks (no extra block-state memory).
- No Noisium (no 1.20.1 Forge port). Chunk generation speed comes from Chunky pregen (3,000–5,000 block radius for Essential hosts) and limiting mods that add expensive features.
- Each worldgen batch in Phase 2 gets a Spark profile while flying through new chunks.

## 8. Decision summary

| Area | Chosen | Maybe later | Rejected |
|---|---|---|---|
| Overworld biomes/terrain | Terralith, Tectonic, Ecologics, Whisperwoods | Regions Unexplored, Atmospheric | Biomes O' Plenty, Oh The Biomes We've Gone |
| Caves | YUNG's Better Caves, Galosphere | YUNG's Cave Biomes, Darker Depths, Alex's Caves | — |
| Nether | Incendium, Nether Depths Upgrade, YUNG's Fortresses | — | Bygone Nether |
| End | Nullscape, MES, Medieval Buildings End | YUNG's End Island, one of Unusual End / End's Phantasm / Endless Biomes, End Remastered | — |
| Spacing | Sparse Structures ×1.8 + per-mod configs + exclusion zones + distance tiers | Structure Essentials | Default spacing |

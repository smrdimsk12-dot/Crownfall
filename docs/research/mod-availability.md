# Mod availability for Minecraft 1.20.1 Forge

> Phase 0 research, checked **2026-12-01**. Spec §2.2. Every row was checked, not guessed:
> - **MR** = Modrinth API: `GET /v2/project/<slug>/version?loaders=["forge"]&game_versions=["1.20.1"]`. The version and date shown are the newest 1.20.1 Forge file.
> - **CF** = CurseForge search with the *1.20.1* and *Forge* filters (the mod must appear in the filtered results). CurseForge doesn't expose file versions without an API key, so CF rows have no version yet; Phase 1 pins exact file IDs with packwiz.
> - Licence comes from Modrinth's project metadata (ARR = All Rights Reserved). CF-only rows: licence to be read in Phase 1.

Machine-readable copy: `docs/modlist.csv` (columns from spec §5.1 plus `status_1201_forge`, `phase0_decision`, `checked_on`).

**Decision codes:** KEEP = planned for the pack · OPTION = pick one of a group · TBD = decide after testing/balance check · LIB = library/dependency · CUT = not used · DEV = dev only.

## Summary

- **339** mods checked: 323 available on 1.20.1 Forge, 11 not ported / not found, 2 replaced by a successor, 1 unclear, 2 on the avoid list.
- Phase 0 decisions: 215 KEEP, 23 LIB, 27 OPTION, 47 TBD, 26 CUT, 1 DEV.
- The current KEEP + LIB set is ~240 mods. Libraries pulled in as dependencies will add more; the rest of the ~500 target is filled in Phase 1–2 from new candidates, each checked the same way.

### Not ported to 1.20.1 Forge (or replaced)

| Mod | Status | Replacement / action |
|---|---|---|
| Origins: Accessibilities | not ported | Forge only up to 1.19.2 |
| Dimension Stages | not ported | Use KubeJS dimension gating (Re-Dimension Stages on CF is a possible alternative) |
| Level Up HP | not ported | Fabric 1.21 only |
| Bad Mobs | not ported | In Control! covers it |
| MC Story Mode Armors | unclear | Several unofficial mods; licensed-franchise theme (spec §15) |
| Upgraded Netherite | not ported | No 1.20.1 Forge + power creep |
| Dragon Enchants | not ported | No dragons; and no 1.20.1 Forge |
| Block Factory's Bosses | not found | No 1.20.1 Forge result on CurseForge |
| Atum 2 | not ported | No 1.20.1 Forge result |
| Oh The Biomes You'll Go | replaced | Renamed: Oh The Biomes We've Gone (CF) has 1.20.1 Forge; not chosen (see worldgen-decision.md) |
| Mo' Structures | not ported | Only NeoForge/Fabric 1.21; CF only has a loot addon on 1.20.1 |
| Rubidium | replaced | Replaced by Embeddium |
| Noisium | not ported | Forge port stops at 1.19.2 |
| Radon | not ported | Stops at 1.19.4; Embeddium covers it |

### Notable findings

- **Origins: Classes** is Fabric-only on Modrinth, but a Forge edition exists on CurseForge (`origins-classes-forge`). Phase A classes are safe.
- **The Twilight Forest, MineColonies (+ Structurize, BlockUI, Domum Ornamentum), FTB Quests/Teams/Chunks/Library/Ultimine** are CurseForge-only on Forge 1.20.1. Fine for a CurseForge-only pack.
- **Bosses of Mass Destruction** has a Forge port on CurseForge (`bosses-of-mass-destruction-forge`); the original is Fabric-only.
- **Friends & Foes, The Graveyard, Presence Footsteps, Falling Leaves, Visuality, Repurposed Structures, Sky Villages** all need their Forge editions (different project slugs from the Fabric originals).
- **Medieval Origins** → use **Medieval Origins Revival** (Forge 1.20.1, updated Jul 2026). **Undead Unleashed** → the *Continued* edition. **Illage and Spillage** → *Respillaged*.
- **Rubidium → Embeddium**, **Noisium and Radon**: no 1.20.1 Forge, **Starlight**: obsolete on 1.20+ (vanilla's light engine was rewritten in 1.20).
- **Oh The Biomes You'll Go** became **Oh The Biomes We've Gone** on 1.20.1 (not chosen, see `worldgen-decision.md`).
- **Mythic Mounts** has a Forge 1.20.1 edition, but dragon mounts are core content: **cut** under the no-added-dragons rule.
- **Stale but available** (last 1.20.1 Forge file before 2024): playerAnimator, Better Third Person, Mythic Mounts, Nether's Delight, Spice of Life: Apple Pie, Medieval Paintings, Fantasy's Furniture, AppleSkin, Controlling, FerriteCore, Construction Wand, Carry On, Stalwart Dungeons, The Lost Castle, Better With Minecolonies, Towns and Towers, YUNG's mods (stable, feature-complete), spark, AI Improvements. Stale is not broken: these get extra attention in boot tests.
- **Essential** (`essential` on Modrinth) has a Forge 1.20.1 build (1.5.2, Nov 2026). Its modpack inclusion terms still need reading before Phase 1 (spec §14).

## Full list by category

### Combat and movement

| Mod | Src | Slug | 1.20.1 Forge | Latest file | Date | Licence | Decision | Notes |
|---|---|---|---|---|---|---|---|---|
| Better Combat | MR | `better-combat` | available | 1.9.0+1.20.1-forge | 2025-12-02 | ARR | KEEP | Core combat (see combat-system-decision.md) |
| Combat Roll | MR | `combat-roll` | available | 1.3.3+1.20.1-forge | 2024-08-13 | GPL-3.0 | KEEP | Dodge roll |
| playerAnimator | MR | `playeranimator` | available | 1.0.2-rc1+1.20-forge | 2023-06-14 | MIT | LIB | Required by Better Combat; test with Essential emotes |
| Better Third Person | MR | `better-third-person` | available | 1.9.0 | 2023-09-25 | ARR | OPTION | Pick one: this or Shoulder Surfing Reloaded |
| Shoulder Surfing Reloaded | MR | `shoulder-surfing-reloaded` | available | 1.20.1-5.3.1+forge | 2026-11-10 | MIT | OPTION | Recommended over Better Third Person (actively maintained) |
| Shield Expansion | MR | `shield-expansion` | available | 1.3.7 | 2026-03-11 | Apache-2.0 | KEEP | Parry + shield stamina |
| Meet Your Fight | MR | `meet-your-fight` | available | 1.6.2 | 2026-09-23 | ARR | KEEP | Bosses |
| MmmMmmMmmMmm | MR | `mmmmmmmmmmmm` | available | 1.20-2.0.12-forge | 2026-04-21 | CC0-1.0 | KEEP | Target dummy for balance testing |
| ParCool! | MR | `parcool` | available | 1.20.1-4.0.2.0 | 2026-11-03 | LGPL-3.0 | TBD | Test balance vs bosses/anti-cheese |
| Immersive Melodies | MR | `immersive-melodies` | available | 0.8.5+1.20.1 | 2026-11-28 | GPL-3.0 | KEEP | Fun |
| Epic Fight | MR | `epic-fight` | available | 20.15.2-mc1.20.1-forge | 2026-11-02 | GPL-3.0+ | CUT | Rejected in favour of Better Combat |

### RPG: classes, races, leveling

| Mod | Src | Slug | 1.20.1 Forge | Latest file | Date | Licence | Decision | Notes |
|---|---|---|---|---|---|---|---|---|
| Passive Skill Trees | CF | `passive-skill-tree` | available |  |  | ARR? | KEEP | Default skill tree (one tree system only) |
| Origins (Forge) | MR | `origins` | available | 1.10.2+mc.1.20.1 | 2025-10-25 | MIT | KEEP | Phase A races |
| Origins: Classes (Forge) | CF | `origins-classes-forge` | available |  |  |  | KEEP | Phase A classes; Modrinth only has the Fabric original |
| Origins: Accessibilities | MR | `origins-accessibilities` | not ported |  |  |  | CUT | Forge only up to 1.19.2 |
| Strictly Origins | MR | `strictly-origins` | available | 3 | 2024-05-03 | ARR | TBD | Check content fits (no dragon origins) |
| Medieval Origins Revival | MR | `medieval-origins-revival` | available | Forge-6.7.9+1.20.1 | 2026-07-11 | MIT | KEEP | Replaces Medieval Origins; audit for dragon origins |
| Game Stages | MR | `game-stages` | available | 15.0.2 | 2024-10-07 | LGPL-2.1 | KEEP | Tier stages |
| Item Stages | MR | `item-stages` | available | 8.0.3 | 2024-03-26 | LGPL-2.1 | KEEP | Item gating |
| Dimension Stages | MR | `dimension-stages` | not ported |  |  |  | CUT | Use KubeJS dimension gating (Re-Dimension Stages on CF is a possible alternative) |
| XP Tome | MR | `xp-tome` | available | v2.2.1 | 2024-06-23 | MIT | KEEP |  |
| Iter RPG | CF | `iter-rpg` | available |  |  |  | TBD | Check overlap with Apotheosis/PMMO |
| Knight Quest [Reforged] | CF | `knight-quest-reforged` | available |  |  |  | TBD | Check balance vs our tier ladder |
| Knight Lib | MR | `knight-lib` | available | 2.1.0 | 2026-11-22 | GPL-3.0 | LIB | Library for Knight Quest |
| Project MMO | MR | `project-mmo` | available | 1.20.1-1.7.43 | 2026-09-19 | ARR | KEEP | Skills |
| Pufferfish's Skills | MR | `skills` | available | 0.19.2 | 2026-10-08 | Custom | OPTION | Alternative to Passive Skill Trees; pick one |
| Level Up HP | MR | `level-up-hp` | not ported |  |  |  | CUT | Fabric 1.21 only |

### Difficulty and scaling

| Mod | Src | Slug | 1.20.1 Forge | Latest file | Date | Licence | Decision | Notes |
|---|---|---|---|---|---|---|---|---|
| Auto Leveling | CF | `auto-leveling` | available |  |  |  | KEEP | Interim level engine (see scaling-mods-decision.md) |
| Majrusz's Progressive Difficulty | MR | `majruszs-progressive-difficulty` | available | 1.9.10 | 2024-04-26 | MIT | CUT | Second stat owner |
| AtomicStryker's Infernal Mobs | CF | `atomicstrykers-infernal-mobs` | available |  |  |  | CUT | Second elite system; Champions chosen |
| Progressive Bosses | MR | `progressive-bosses` | available | 4.3.12 | 2026-03-07 | MIT | CUT | Conflicts with fixed tier boss stats |
| Brutal Bosses | CF | `brutal-bosses-dungeon` | available |  |  |  | KEEP | Themed bosses |
| Bad Mobs | MR | `bad-mobs` | not ported |  |  |  | CUT | In Control! covers it |
| Champions-Unofficial | MR | `champions-unofficial` | available | 20.1.1.6-forge | 2026-09-06 | LGPL-3.0 | KEEP | Elite affixes |
| Improved Mobs | MR | `improved-mobs` | available | 1.20.1-1.13.7-forge | 2026-06-19 | ARR | KEEP | AI only; stat options off |
| In Control! | MR | `in-control` | available | 1.20-9.5.1 | 2026-10-25 | MIT | KEEP | Spawn rules |
| PlayerRevive | MR | `playerrevive` | available | 2.0.31 | 2025-01-03 | LGPL-2.1 | OPTION | Pick one revive mod |
| Hardcore Revival | MR | `hardcore-revival` | available | 20.1.19+forge-1.20.1 | 2026-09-08 | ARR | OPTION | Pick one revive mod |
| Corpse | MR | `corpse` | available | forge-1.20.1-1.0.23 | 2025-09-21 | ARR | KEEP | Graves |
| Enhanced AI | MR | `enhanced-ai` | available | 3.3.7.5 | 2026-09-22 | ARR | OPTION | Backup to Improved Mobs (AI) |

### Weapons, armor, gear, loot

| Mod | Src | Slug | 1.20.1 Forge | Latest file | Date | Licence | Decision | Notes |
|---|---|---|---|---|---|---|---|---|
| Apotheosis | MR | `apotheosis` | available | 7.4.8 | 2026-06-19 | ARR | KEEP | Central loot/affix system; random boss spawns off; tier-gated |
| Apothic Attributes | MR | `apothic-attributes` | available | 1.3.7 | 2026-06-19 | ARR | LIB | Apotheosis dependency |
| Apotheotic Additions | CF | `apotheotic-additions` | available |  |  |  | TBD | Balance check |
| Apothic Curios | CF | `apothic-curios` | available |  |  |  | TBD | Balance check |
| ApothSB | MR | `apothsb` | available | 1.0.3 | 2026-06-10 | MIT | TBD | Apotheosis x Sophisticated Backpacks compat |
| Simply Swords | MR | `simply-swords` | available | 1.70.2-1.20.1 | 2026-08-27 | Custom | KEEP |  |
| Immersive Armors | MR | `immersive-armors` | available | 1.7.3+1.20.1 | 2026-11-27 | GPL-3.0 | KEEP | Re-tier sets |
| MC Story Mode Armors | CF | `olivers-minecraft-story-mode-armors` | unclear |  |  |  | CUT | Several unofficial mods; licensed-franchise theme (spec §15) |
| Upgraded Netherite | MR | `upgraded-netherite` | not ported |  |  |  | CUT | No 1.20.1 Forge + power creep |
| Dreadsteel | CF | `dreadsteel` | available |  |  |  | CUT | Power creep; our T8 gear replaces it |
| Relics | MR | `relics-mod` | available | 0.8.0.13 | 2026-03-04 | ARR | KEEP |  |
| Rings of Ascension | MR | `rings-of-ascension` | available | 2.0.2 | 2024-03-08 | MIT | TBD |  |
| Majrusz's Accessories | MR | `majruszs-accessories` | available | 1.5.3 | 2024-04-26 | MIT | TBD | Stale since 2024 |
| Majrusz's Enchantments | MR | `majruszs-enchantments` | available | 1.10.8 | 2024-04-26 | MIT | TBD | Stale since 2024; overlap with Apotheosis enchants |
| Dragon Enchants | MR | `dragon-enchants` | not ported |  |  |  | CUT | No dragons; and no 1.20.1 Forge |
| Enigmatic Legacy | MR | `enigmatic-legacy` | available | 2.30.1 | 2024-08-05 | Custom | TBD | Heavy rebalancing needed |
| Enigmatic Addons | MR | `enigmatic-addons` | available | 1.2.7 | 2026-10-25 | ARR | TBD |  |
| Curios API | MR | `curios` | available | 5.14.1+1.20.1 | 2025-04-13 | LGPL-3.0 | LIB |  |
| Elytra Slot | MR | `elytra-slot` | available | 6.4.4+1.20.1 | 2024-10-03 | LGPL-3.0 | KEEP | Elytra gated to T7 |
| Transmog | MR | `transmog` | available | forge-1.3.0+1.20 | 2024-04-23 | MIT | KEEP |  |
| Celestisynth | MR | `celestisynth` | available | 1.20.1-1.3.4 | 2026-02-27 | MIT | TBD |  |
| Loot Integrations | CF | `loot-integrations` | available |  |  |  | KEEP | Plus per-mod addons |
| Lootr | MR | `lootr` | available | 0.7.35.94 | 2025-11-26 | ARR | KEEP | Per-player loot |
| Item Obliterator | MR | `item-obliterator` | available | 2.3.1 | 2024-06-27 | AGNYA | KEEP | Remove items |
| Epic Knights: Shields Armor and Weapons | MR | `epic-knights-shields-armor-and-weapons` | available | 10.15 | 2026-09-20 | ARR | KEEP | Medieval core |
| Spartan Weaponry | MR | `spartan-weaponry` | available | 1.20.1-3.2.1 | 2025-08-03 | Apache-2.0 | TBD | Overlaps Epic Knights |
| Spartan Shields | MR | `spartan-shields` | available | 1.20.1-3.1.1 | 2024-06-18 | Apache-2.0 | TBD |  |
| Marium's Soulslike Weaponry | MR | `mariums-soulslike-weaponry` | available | 1.4.10-1.20.1-forge | 2026-09-22 | CC0-1.0 | TBD | Audit for dragon content |
| Artifacts | MR | `artifacts` | available | 9.5.20 | 2026-11-23 | MIT | KEEP |  |
| Mythic Upgrades | MR | `mythic-upgrades` | available | 5.1.1 | 2026-09-28 | MIT | TBD | Balance check |
| Tetra | MR | `tetra` | available | 6.17.0 | 2026-08-03 | ARR | CUT | Conflicts with Apotheosis affixes + Better Combat |
| AttributeFix | MR | `attributefix` | available | 21.0.5 | 2026-02-12 | LGPL-2.1 | LIB |  |

### Magic

| Mod | Src | Slug | 1.20.1 Forge | Latest file | Date | Licence | Decision | Notes |
|---|---|---|---|---|---|---|---|---|
| Ars Nouveau | MR | `ars-nouveau` | available | 4.12.7 | 2025-06-23 | ARR | KEEP |  |
| Ars Elemental | CF | `ars-elemental` | available |  |  |  | KEEP |  |
| Ars Additions | MR | `ars-additions` | available | 1.6.7 | 2024-10-22 | LGPL-3.0 | KEEP |  |
| Too Many Glyphs | CF | `too-many-glyphs` | available |  |  |  | TBD |  |
| Ars Creo | MR | `ars-creo` | available | 4.3.0 | 2026-01-26 | ARR | CUT | Create compat; no Create by default |
| Iron's Spells 'n Spellbooks | MR | `irons-spells-n-spellbooks` | available | 1.20.1-3.16.4 | 2026-11-19 | ARR | KEEP | Disable dragon spells/items by config |
| Forbidden and Arcanus | MR | `forbidden-arcanus` | available | 1.20.1-2.2.6 | 2024-03-28 | ARR | TBD |  |
| Eccentric Tome | MR | `eccentric-tome` | available | 1.20.1 | 2025-01-10 | LGPL-3.0 | KEEP |  |
| Patchouli | MR | `patchouli` | available | 1.20.1-85-forge | 2026-03-08 | CC-BY-NC-SA-3.0 | LIB | Chronicle of the Realm |

### Mobs

| Mod | Src | Slug | 1.20.1 Forge | Latest file | Date | Licence | Decision | Notes |
|---|---|---|---|---|---|---|---|---|
| Alex's Mobs | MR | `alexs-mobs` | available | 1.22.9 | 2024-09-06 | GPL-3.0 | KEEP | Audit for dragon-like mobs |
| Mowzie's Mobs | MR | `mowzies-mobs` | available | 1.8.2 | 2026-04-02 | Custom | KEEP |  |
| Mutant Monsters | MR | `mutant-monsters` | available | v8.0.8-1.20.1-Forge | 2025-11-17 | AGPL-3.0 | KEEP |  |
| L_Ender's Cataclysm | MR | `l_enders-cataclysm` | available | 3.31 | 2026-06-14 | CC-BY-NC-ND-4.0 | KEEP | Bosses; audit for dragon content |
| Bosses of Mass Destruction | CF | `bosses-of-mass-destruction-forge` | available |  |  |  | KEEP | Forge port (original is Fabric) |
| Aquamirae | MR | `aquamirae` | available | 7.1.14 | 2026-09-19 | Custom | KEEP |  |
| Undead Unleashed | MR | `undead-unleashed` | available | 2.0.6 | 2026-08-28 | ARR | KEEP | "Continued" edition |
| Sons of Sins | MR | `sons-of-sins` | available | 2.2.1 | 2026-08-24 | ARR | TBD |  |
| Savage & Ravage | MR | `savage-and-ravage` | available | 6.0.1 | 2025-10-17 | Abnormals | KEEP |  |
| Mythic Mounts | CF | `mythic-mounts-forge` | available |  |  |  | CUT | Dragon mounts are core content; cut unless they can all be disabled |
| Goblin Traders | CF | `goblin-traders` | available |  |  |  | KEEP |  |
| Born in Chaos | MR | `borninchaos` | available | 1.7.5 | 2026-04-12 | ARR | KEEP |  |
| Enemy Expansion | CF | `enemy-expansion` | available |  |  |  | TBD |  |
| Friends&Foes | CF | `friends-and-foes-forge` | available |  |  |  | KEEP | Forge edition |
| Illager Invasion | MR | `illager-invasion` | available | v8.0.7-1.20.1-Forge | 2025-02-14 | MIT | OPTION | Pick one illager expansion |
| Illage and Spillage: Respillaged | MR | `illage-and-spillage-respillaged` | available | 1.2.8 | 2025-02-04 | ARR | OPTION | Pick one illager expansion |
| It Takes a Pillage | MR | `it-takes-a-pillage` | available | 1.0.3 | 2024-07-17 | MIT | KEEP |  |
| Rotten Creatures | MR | `rottencreatures` | available | 1.20.1-1.1.0 | 2025-03-23 | ARR | KEEP |  |
| The Graveyard (Forge) | CF | `the-graveyard-forge` | available |  |  |  | KEEP | Forge edition |
| Guard Villagers | MR | `guard-villagers` | available | 1.6.19 | 2026-08-23 | Custom | OPTION | Overlaps Villager Recruits |
| Ribbits | MR | `ribbits` | available | 3.0.5 | 2025-12-19 | LGPL-3.0 | KEEP |  |
| Naturalist | MR | `naturalist` | available | 2.0.9+1.20.1-forge | 2026-10-22 | Custom | KEEP |  |
| Kobolds | MR | `kobolds` | available | 2.12.0 | 2024-08-07 | MIT | TBD |  |

### Bosses

| Mod | Src | Slug | 1.20.1 Forge | Latest file | Date | Licence | Decision | Notes |
|---|---|---|---|---|---|---|---|---|
| Bosses'Rise | MR | `bossesrise` | available | 2.1.2 | 2026-05-21 | ARR | TBD |  |
| Block Factory's Bosses | CF | `-` | not found |  |  |  | CUT | No 1.20.1 Forge result on CurseForge |
| Gateways to Eternity | MR | `gateways-to-eternity` | available | 4.2.6 | 2026-06-19 | ARR | KEEP |  |

### Dimensions

| Mod | Src | Slug | 1.20.1 Forge | Latest file | Date | Licence | Decision | Notes |
|---|---|---|---|---|---|---|---|---|
| The Aether | MR | `aether` | available | 1.20.1-1.5.2 | 2025-01-28 | Custom | KEEP |  |
| Deep Aether | MR | `deep-aether` | available | 1.20.1-1.1.7 | 2025-08-02 | LGPL-3.0 | KEEP |  |
| The Aether: Redux | MR | `the-aether-redux` | available | 2.0.19-1.20.1 | 2025-05-29 | ARR | TBD | Only if stable with Deep Aether |
| The Twilight Forest | CF | `the-twilight-forest` | available |  |  |  | KEEP | CurseForge only on Forge |
| Blue Skies | MR | `blue-skies` | available | 1.3.31 | 2024-01-05 | ARR | KEEP | Reviewers reported friction in Cisco's; test |
| Deeper and Darker | MR | `deeperdarker` | available | 1.3.3-forge+1.20.1 | 2024-11-16 | AGPL-3.0 | KEEP |  |
| The Undergarden | MR | `the-undergarden` | available | 0.8.14 | 2024-03-14 | ARR | KEEP |  |
| The Bumblezone | CF | `the-bumblezone-forge` | available |  |  |  | TBD | Optional bright dimension |
| Atum 2 | CF | `-` | not ported |  |  |  | CUT | No 1.20.1 Forge result |

### Worldgen

| Mod | Src | Slug | 1.20.1 Forge | Latest file | Date | Licence | Decision | Notes |
|---|---|---|---|---|---|---|---|---|
| Oh The Biomes You'll Go | MR | `biomesyougo` | replaced |  |  |  | CUT | Renamed: Oh The Biomes We've Gone (CF) has 1.20.1 Forge; not chosen (see worldgen-decision.md) |
| TerraBlender | MR | `terrablender` | available | 3.0.1.11 | 2026-10-04 | LGPL-3.0 | LIB |  |
| Atmospheric | MR | `atmospheric` | available | 6.1.1 | 2025-04-06 | Abnormals | TBD |  |
| Ecologics | MR | `ecologics` | available | 2.2.7-Forge | 2026-07-01 | Multiple | KEEP |  |
| Whisperwoods | MR | `whisperwoods` | available | 1.20.1-2.1.2 | 2024-12-07 | CC-BY-NC-SA-4.0 | KEEP |  |
| Galosphere | MR | `galosphere` | available | 1.20.1-1.5.2 | 2026-06-07 | ARR | KEEP |  |
| Darker Depths | MR | `darker-depths` | available | 2.1.5-1.20.1 | 2026-08-06 | CC-BY-4.0 | TBD |  |
| Bygone Nether | MR | `bygone-nether` | available | 1.3.2-1.20.x | 2023-09-10 | MIT | OPTION | Nether set |
| Incendium | MR | `incendium` | available | 5.3.5 | 2024-05-17 | Stardust | OPTION | Nether set |
| End Remastered | MR | `endrem` | available | 5.3.3-R-1.20.1 | 2024-08-05 | LGPL-3.0 | TBD | Eyes conflict with our End gate; evaluate |
| Unusual End | MR | `unusual_end` | available | 2.3.1c | 2026-05-07 | GPL-3.0+ | OPTION | End set |
| End's Phantasm | MR | `ends-phantasm` | available | 1.4-forge | 2026-07-18 | AGNYA | OPTION | End set |
| Endless Biomes | MR | `endless-biomes` | available | 1.6.0 | 2024-08-31 | ARR | OPTION | End set |
| AeroBlender | MR | `aeroblender` | available | 1.20.1-1.0.1 | 2023-10-09 | LGPL-3.0 | LIB | Aether biome API |
| Terralith | MR | `terralith` | available | 2.5.4 | 2024-07-07 | Stardust | KEEP | Main biome set |
| Tectonic | MR | `tectonic` | available | 3.0.17 | 2025-11-08 | MIT | KEEP | Terrain |
| Regions Unexplored | MR | `regions-unexplored` | available | F-0.5.6+1.20.1 | 2024-07-23 | MIT | TBD | Second biome mod: only if needed |
| Biomes O' Plenty | MR | `biomes-o-plenty` | available | 19.0.0.96 | 2025-03-29 | ARR | CUT | One biome philosophy (Terralith) |
| Nether Depths Upgrade | MR | `nether-depths-upgrade` | available | 3.1.5-1.20 | 2024-05-13 | MIT | KEEP |  |
| Nullscape | MR | `nullscape` | available | 1.2.8 | 2024-09-26 | Stardust | OPTION | End set |
| YUNG's Better Caves | MR | `yungs-better-caves` | available | 1.20.1-Forge-2.0.7 | 2026-09-04 | LGPL-3.0 | KEEP |  |
| YUNG's Cave Biomes | MR | `yungs-cave-biomes` | available | 1.20.1-Forge-2.0.5 | 2025-06-02 | ARR | TBD |  |
| Biome Music | CF | `biome-music` | available |  |  |  | KEEP | Modrinth only has Fabric; CF has 1.20.1 Forge |

### Structures and dungeons

| Mod | Src | Slug | 1.20.1 Forge | Latest file | Date | Licence | Decision | Notes |
|---|---|---|---|---|---|---|---|---|
| When Dungeons Arise | MR | `when-dungeons-arise` | available | 2.1.58-1.20.x | 2025-06-07 | ARR | KEEP |  |
| When Dungeons Arise: Seven Seas | MR | `when-dungeons-arise-seven-seas` | available | 1.0.2 | 2024-01-19 | ARR | KEEP |  |
| YUNG's Better Dungeons | MR | `yungs-better-dungeons` | available | 1.20-Forge-4.0.4 | 2024-04-18 | LGPL-3.0 | KEEP |  |
| YUNG's Better Mineshafts | MR | `yungs-better-mineshafts` | available | 1.20-Forge-4.0.4 | 2023-09-25 | LGPL-3.0 | KEEP |  |
| YUNG's Better Strongholds | MR | `yungs-better-strongholds` | available | 1.20-Forge-4.0.3 | 2023-09-25 | LGPL-3.0 | KEEP |  |
| YUNG's Better Nether Fortresses | MR | `yungs-better-nether-fortresses` | available | 1.20-Forge-2.0.6 | 2024-03-18 | LGPL-3.0 | KEEP |  |
| YUNG's Better Desert Temples | MR | `yungs-better-desert-temples` | available | 1.20-Forge-3.0.3 | 2023-09-26 | LGPL-3.0 | KEEP |  |
| YUNG's Better Jungle Temples | MR | `yungs-better-jungle-temples` | available | 1.20-Forge-2.0.5 | 2024-05-10 | LGPL-3.0 | KEEP |  |
| YUNG's Better Ocean Monuments | MR | `yungs-better-ocean-monuments` | available | 1.20-Forge-3.0.4 | 2023-11-20 | LGPL-3.0 | KEEP |  |
| YUNG's Better Witch Huts | MR | `yungs-better-witch-huts` | available | 1.20-Forge-3.0.3 | 2023-09-26 | LGPL-3.0 | KEEP |  |
| YUNG's Better End Island | MR | `yungs-better-end-island` | available | 1.20-Forge-2.0.6 | 2024-03-19 | LGPL-3.0 | TBD | Must work with Void Sovereign replacing the dragon |
| YUNG's Bridges | MR | `yungs-bridges` | available | 1.20-Forge-4.0.3 | 2023-09-26 | LGPL-3.0 | KEEP |  |
| YUNG's Extras | MR | `yungs-extras` | available | 1.20-Forge-4.0.3 | 2023-09-26 | LGPL-3.0 | KEEP |  |
| YUNG's API | MR | `yungs-api` | available | 1.20-Forge-4.0.6 | 2024-09-30 | LGPL-3.0 | LIB |  |
| Integrated Dungeons and Structures | MR | `idas` | available | 1.13.0+1.20.1 | 2026-03-25 | ARR | KEEP |  |
| Integrated API | MR | `integrated-api` | available | 1.10.0 | 2026-11-25 | AGPL-3.0 | LIB |  |
| Dungeons Enhanced | MR | `dungeons-enhanced` | available | 5.4.3 | 2025-10-05 | ARR | KEEP |  |
| Dungeons Plus | MR | `dungeons-plus` | available | 1.5.0 | 2024-01-12 | ARR | KEEP |  |
| Dungeon Crawl | MR | `dungeoncrawl` | available | 2.3.15 | 2025-01-02 | GPL-3.0 | KEEP |  |
| Dungeons and Taverns | MR | `dungeons-and-taverns` | available | 3.0.3.f+mod | 2024-03-23 | ARR | KEEP |  |
| Explorify | MR | `explorify` | available | v1.6.6 | 2026-11-08 | ARR | KEEP |  |
| Repurposed Structures | CF | `repurposed-structures` | available |  |  |  | KEEP | Forge edition on CF |
| Towns and Towers | MR | `towns-and-towers` | available | 1.12 | 2023-12-03 | CC-BY-NC-SA-4.0 | KEEP |  |
| ChoiceTheorem's Overhauled Village | MR | `ct-overhaul-village` | available | 3.4.14 | 2025-04-24 | CC-BY-NC-ND-4.0 | KEEP |  |
| Structory | MR | `structory` | available | 1.3.5 | 2024-09-16 | Stardust | KEEP |  |
| Structory: Towers | MR | `structory-towers` | available | 1.0.7 | 2024-09-16 | Stardust | KEEP |  |
| MVS - Moog's Voyager Structures | MR | `moogs-voyager-structures` | available | 5.1.3 | 2026-09-25 | MIT | KEEP |  |
| MES - Moog's End Structures | MR | `mes-moogs-end-structures` | available | 2.1.0 | 2026-09-07 | LGPL-3.0 | KEEP |  |
| Stalwart Dungeons | MR | `stalwart-dungeons` | available | 1.2.8 | 2023-08-19 | MIT | TBD | Stale since 2023 |
| The Lost Castle | MR | `the-lost-castle` | available | 1.0.3 | 2023-06-28 | LGPL-3.0 | KEEP |  |
| Valhelsia Structures | MR | `valhelsia-structures` | available | 1.1.2 | 2024-03-19 | Custom | KEEP |  |
| Mo' Structures | CF | `-` | not ported |  |  |  | CUT | Only NeoForge/Fabric 1.21; CF only has a loot addon on 1.20.1 |
| Medieval Buildings | MR | `medieval-buildings` | available | 1.1.3 | 2025-11-22 | ARR | KEEP |  |
| Medieval Buildings [End Edition] | MR | `medieval-buildings-end-edition` | available | 1.0.1 | 2024-04-17 | ARR | KEEP |  |
| Wabi-Sabi Structures | MR | `wabi-sabi-structures` | available | 2.0.0 | 2024-04-19 | CC-BY-NC-SA-4.0 | TBD | Japanese theme: check fit |
| Towers of the Wild Modded | MR | `totw-modded` | available | 1.0.5 | 2024-04-11 | ARR | KEEP |  |
| Sky Villages [Forge] | CF | `sky-villages-forge` | available |  |  |  | TBD |  |
| Hopo Better Ruined Portals | MR | `hopo-better-ruined-portals` | available | 1.3.7c | 2026-02-15 | LGPL-3.0 | KEEP |  |
| Awesome Dungeon | MR | `awesome-dungeon` | available | 3.2.0 | 2025-03-03 | ARR | KEEP | Check Nether/End editions separately |
| Better Archeology | MR | `better-archeology` | available | 1.2.1-1.20.1 | 2024-09-04 | MIT | TBD |  |
| Sparse Structures | MR | `sparsestructures` | available | 3.0 | 2025-04-22 | MIT | KEEP | Global spacing (see worldgen-decision.md) |
| Structure Essentials | CF | `structure-essentials-forge-fabric` | available |  |  |  | OPTION | Alternative spacing tool |
| Explorer's Compass | MR | `explorers-compass` | available | 1.20.1-1.4.0-forge | 2026-04-08 | CC-BY-NC-SA-4.0 | KEEP |  |
| Nature's Compass | MR | `natures-compass` | available | 1.20.1-1.12.0-forge | 2026-04-08 | CC-BY-NC-SA-4.0 | KEEP |  |

### Kingdom, NPCs, villages

| Mod | Src | Slug | 1.20.1 Forge | Latest file | Date | Licence | Decision | Notes |
|---|---|---|---|---|---|---|---|---|
| MineColonies | CF | `minecolonies` | available |  |  |  | KEEP | CurseForge (Modrinth listing is old) |
| Structurize | CF | `structurize` | available |  |  |  | LIB |  |
| BlockUI | CF | `blockui` | available |  |  |  | LIB |  |
| Domum Ornamentum | CF | `domum-ornamentum` | available |  |  |  | LIB |  |
| Stylecolonies | CF | `stylecolonies` | available |  |  |  | KEEP |  |
| Better With Minecolonies | MR | `better-with-minecolonies` | available | 1.20-1.19.19 | 2023-12-17 | MIT | TBD | Stale since 2023 |
| Villager Recruits | MR | `villager-recruits` | available | 1.15.2 | 2026-06-29 | ARR | KEEP | Armies |
| Easy Villagers | MR | `easy-villagers` | available | forge-1.20.1-1.1.39 | 2025-11-09 | ARR | KEEP |  |
| More Villagers | MR | `more_villagers` | available | 2.5.8 | 2024-08-22 | ARR | TBD |  |
| Villager Names | MR | `villager-names-serilum` | available | 1.20.1-9.0 | 2026-11-08 | ARR | OPTION | Or TownTalk |
| TownTalk | CF | `towntalk` | available |  |  |  | OPTION |  |
| Raided | MR | `raided` | available | 0.1.6 | 2025-09-28 | MIT | KEEP |  |
| Human Companions | CF | `human-companions` | available |  |  |  | TBD | Overlaps Villager Recruits |
| Royal Variations | MR | `royalvariations` | available | 2.0.5 | 2026-10-30 | ARR | KEEP |  |
| Lightman's Currency | MR | `lightmans-currency` | available | 1.20.1-2.3.0.6 | 2026-10-03 | Apache-2.0 | KEEP | Economy |

### Food and farming

| Mod | Src | Slug | 1.20.1 Forge | Latest file | Date | Licence | Decision | Notes |
|---|---|---|---|---|---|---|---|---|
| Farmer's Delight | MR | `farmers-delight` | available | 1.20.1-1.3.4 | 2026-08-29 | MIT | KEEP |  |
| Farmer's Respite | MR | `farmers-respite` | available | 1.20.1-2.1 | 2026-06-13 | ARR | KEEP |  |
| Nether's Delight | MR | `nethers-delight` | available | 1.20.1-4.0 | 2023-09-04 | MIT | KEEP |  |
| Alex's Delight | CF | `alexs-delight` | available |  |  |  | KEEP |  |
| Brewin' And Chewin' | MR | `brewin-and-chewin` | available | 1.20.1-3.2.1 | 2025-02-26 | ARR | KEEP |  |
| Delightful | MR | `delightful` | available | 3.8.1-1.20.1 | 2026-06-06 | MIT | KEEP |  |
| Cultural Delights | MR | `cultural-delights` | available | 0.16.7 | 2026-05-22 | ARR | KEEP |  |
| End's Delight | MR | `ends-delight` | available | 2.6.1+forge.1.20.1 | 2026-08-18 | MIT | KEEP |  |
| [Let's Do] Vinery | MR | `lets-do-vinery` | available | 1.4.41 | 2025-09-05 | Custom | KEEP |  |
| [Let's Do] Bakery | CF | `lets-do-bakery` | available |  |  |  | TBD | "Legacy" edition on 1.20.1; check vs Farm&Charm editions |
| [Let's Do] Meadow | MR | `lets-do-meadow` | available | 1.3.25 | 2025-04-26 | Custom | KEEP |  |
| [Let's Do] Brewery | CF | `lets-do-brewery` | available |  |  |  | TBD | "Legacy" edition on 1.20.1 |
| Spice of Life: Apple Pie Edition | MR | `spice-of-life-apple-pie-edition` | available | 2.3.1 | 2023-06-19 | LGPL-2.1 | OPTION | Pick one Spice of Life |
| Spice of Life: Carrot Edition | CF | `spice-of-life-carrot-edition` | available |  |  |  | OPTION | Recommended (rewards variety with hearts, fits leveling) |
| Aquaculture 2 | MR | `aquaculture` | available | 2.5.7 | 2025-12-14 | ARR | KEEP |  |

### Building and decoration

| Mod | Src | Slug | 1.20.1 Forge | Latest file | Date | Licence | Decision | Notes |
|---|---|---|---|---|---|---|---|---|
| Macaw's Doors | MR | `macaws-doors` | available | 1.1.5 | 2026-02-13 | MIT | KEEP |  |
| Macaw's Windows | MR | `macaws-windows` | available | 2.4.2 | 2025-12-10 | ARR | KEEP |  |
| Macaw's Bridges | MR | `macaws-bridges` | available | 3.1.2 | 2026-02-15 | ARR | KEEP |  |
| Macaw's Roofs | MR | `macaws-roofs` | available | 2.3.2 | 2025-05-04 | ARR | KEEP |  |
| Macaw's Fences and Walls | MR | `macaws-fences-and-walls` | available | 1.2.1 | 2025-12-08 | MIT | KEEP |  |
| Macaw's Furniture | MR | `macaws-furniture` | available | 3.4.1 | 2025-11-24 | ARR | KEEP |  |
| Macaw's Lights and Lamps | MR | `macaws-lights-and-lamps` | available | 1.1.5 | 2025-12-07 | ARR | KEEP |  |
| Macaw's Paths and Pavings | MR | `macaws-paths-and-pavings` | available | 1.1.1 | 2025-09-24 | MIT | KEEP |  |
| Macaw's Stairs | CF | `macaws-stairs` | available |  |  |  | KEEP |  |
| Macaw's Trapdoors | MR | `macaws-trapdoors` | available | 1.1.5 | 2025-11-24 | MIT | KEEP |  |
| Chipped | MR | `chipped` | available | 3.0.7 | 2024-10-15 | ARR | OPTION | Pick one chiseling mod |
| Rechiseled | MR | `rechiseled` | available | 1.2.6-forge-mc1.20.1 | 2026-09-13 | ARR | OPTION | Pick one chiseling mod |
| Supplementaries | MR | `supplementaries` | available | 1.20-3.1.45-forge | 2026-11-15 | Custom | KEEP |  |
| Decorative Blocks | MR | `decorative-blocks` | available | 4.1.3+forge | 2024-02-08 | MIT | KEEP |  |
| Handcrafted | MR | `handcrafted` | available | 3.0.6 | 2024-02-18 | Custom | KEEP |  |
| Fantasy's Furniture | MR | `fantasy-furniture` | available | 9.0.0 | 2023-08-13 | ARR | KEEP |  |
| Twigs | MR | `twigs` | available | 1.20.1-3.1.1 | 2024-06-05 | ARR | KEEP |  |
| Quark | MR | `quark` | available | 1.20.1-4.0-462 | 2025-04-16 | CC-BY-NC-SA-3.0 | KEEP | Configure heavily |
| Dramatic Doors | MR | `dramatic-doors` | available | 1.20.1-3.3.3 | 2026-02-15 | MIT | KEEP |  |
| Medieval Paintings | MR | `medieval-paintings` | available | 7.0 | 2023-06-22 | MIT | KEEP |  |
| Immersive Paintings | MR | `immersive-paintings` | available | 0.6.13+1.20.1 | 2026-05-24 | GPL-3.0 | KEEP |  |
| Comforts | MR | `comforts` | available | 6.4.0+1.20.1 | 2024-07-05 | LGPL-3.0 | KEEP |  |
| Woodworks | MR | `woodworks` | available | 3.0.2 | 2025-02-02 | Abnormals | KEEP |  |
| Clayworks | MR | `clayworks` | available | 3.0.4 | 2025-03-19 | Abnormals | KEEP |  |

### Storage and QoL

| Mod | Src | Slug | 1.20.1 Forge | Latest file | Date | Licence | Decision | Notes |
|---|---|---|---|---|---|---|---|---|
| Sophisticated Backpacks | MR | `sophisticated-backpacks` | available | 1.20.1-3.26.22.2264 | 2026-11-22 | ARR | KEEP |  |
| Sophisticated Storage | MR | `sophisticated-storage` | available | 1.20.1-1.5.25.2254 | 2026-11-30 | ARR | KEEP |  |
| Tom's Simple Storage | CF | `toms-storage` | available |  |  |  | KEEP |  |
| Storage Drawers | MR | `storagedrawers` | available | 1.20.1-12.15.1 | 2026-09-28 | MIT | KEEP |  |
| Iron Chests | MR | `iron-chests` | available | 1.20.1-14.4.4 | 2023-12-09 | GPL-3.0 | TBD | Overlaps Sophisticated Storage |
| Iron Furnaces | MR | `iron-furnaces` | available | 4.1.8 | 2026-04-07 | Apache-2.0 | KEEP |  |
| Construction Wand | MR | `construction-wand` | available | 1.20.1-2.11 | 2023-08-05 | MIT | KEEP |  |
| Carry On | MR | `carry-on` | available | 2.1.2.7 | 2023-11-19 | LGPL-3.0 | KEEP | Blacklist spawners/boss blocks |
| Waystones | MR | `waystones` | available | 14.1.21+forge-1.20.1 | 2026-09-08 | ARR | KEEP | Costs + tier limits |
| FTB Teams | CF | `ftb-teams-forge` | available |  |  |  | KEEP |  |
| FTB Chunks | CF | `ftb-chunks-forge` | available |  |  |  | OPTION | Or Open Parties and Claims |
| Open Parties and Claims | MR | `open-parties-and-claims` | available | forge-1.20.1-0.34.1 | 2026-11-30 | LGPL-3.0 | OPTION | Or FTB Chunks |
| FTB Ultimine | CF | `ftb-ultimine-forge` | available |  |  |  | KEEP | Skill-gated |
| Polymorph | MR | `polymorph` | available | 0.49.11+1.20.1 | 2026-09-11 | LGPL-3.0 | KEEP |  |
| Mouse Tweaks | MR | `mouse-tweaks` | available | 1.20.1-2.25.1-forge | 2024-05-12 | BSD-3 | KEEP |  |
| Inventory Profiles Next | MR | `inventory-profiles-next` | available | forge-1.20.1-1.10.20 | 2026-02-02 | AGPL-3.0 | KEEP |  |
| AppleSkin | MR | `appleskin` | available | 2.5.1+mc1.20.1 | 2023-09-27 | Unlicense | KEEP |  |
| Clumps | MR | `clumps` | available | 12.0.0.4 | 2024-04-21 | MIT | KEEP |  |
| Controlling | MR | `controlling` | available | 12.0.2 | 2023-07-16 | MIT | KEEP |  |
| Searchables | MR | `searchables` | available | 1.0.3 | 2024-04-23 | MIT | LIB |  |
| Trash Slot | MR | `trash-slot` | available | 2.0.4 | 2026-11-17 | OUFL | KEEP |  |
| Small Ships | MR | `small-ships` | available | 2.0.2-forge-1.20.1 | 2026-10-16 | ARR | KEEP |  |
| Item Borders | MR | `item-borders` | available | 1.2.2 | 2024-11-14 | CC-BY-NC-ND-4.0 | KEEP |  |
| Better Advancements | MR | `better-advancements` | available | 0.6.0.73 | 2026-08-03 | Custom | KEEP |  |
| Default Options | MR | `default-options` | available | 18.0.5+forge-1.20.1 | 2026-06-20 | ARR | KEEP |  |

### UI, maps, tooltips

| Mod | Src | Slug | 1.20.1 Forge | Latest file | Date | Licence | Decision | Notes |
|---|---|---|---|---|---|---|---|---|
| Just Enough Items | MR | `jei` | available | 15.75.0.244 | 2026-11-29 | MIT | KEEP |  |
| Jade | MR | `jade` | available | 11.13.3+forge | 2026-07-21 | CC-BY-NC-SA-4.0 | KEEP |  |
| Just Enough Resources | MR | `just-enough-resources-jer` | available | 1.4.0.247 | 2024-01-24 | Custom | KEEP |  |
| Xaero's Minimap | MR | `xaeros-minimap` | available | forge-1.20.1-26.6.0 | 2026-10-05 | ARR | OPTION | Map family: Xaero's (recommended) or JourneyMap |
| Xaero's World Map | MR | `xaeros-world-map` | available | forge-1.20.1-1.47.0 | 2026-10-05 | ARR | OPTION |  |
| JourneyMap | MR | `journeymap` | available | 1.20.1-6.0.8+forge | 2026-11-22 | ARR | OPTION |  |
| Legendary Tooltips | MR | `legendary-tooltips` | available | 1.4.5 | 2023-07-24 | CC-BY-NC-ND-4.0 | KEEP |  |
| Enchantment Descriptions | MR | `enchantment-descriptions` | available | 17.1.21 | 2026-02-12 | LGPL-2.1 | KEEP |  |
| Traveler's Titles | MR | `travelers-titles` | available | 1.20-Forge-4.0.2 | 2024-01-28 | LGPL-3.0 | KEEP |  |
| Advancement Plaques | MR | `advancement-plaques` | available | 1.6.9 | 2025-02-12 | CC-BY-NC-ND-4.0 | KEEP |  |
| FancyMenu | MR | `fancymenu` | available | 3.11.0-1.20.1-forge | 2026-11-23 | Custom | KEEP |  |
| Catalogue | CF | `catalogue` | available |  |  |  | KEEP |  |
| Configured | CF | `configured` | available |  |  |  | KEEP |  |
| Better Ping Display | CF | `better-ping-display` | available |  |  |  | KEEP |  |
| Overflowing Bars | MR | `overflowing-bars` | available | v8.0.1-1.20.1-Forge | 2024-09-28 | MPL-2.0 | KEEP |  |
| Neat | MR | `neat` | available | 1.20.1-41-forge | 2024-10-23 | CC-BY-NC-SA-3.0 | KEEP | Mob HP bars + levels |
| Item Highlighter | MR | `item-highlighter` | available | 1.1.9 | 2023-12-26 | CC-BY-NC-ND-4.0 | KEEP |  |
| Toast Control | MR | `toast-control` | available | 8.0.3 | 2026-06-19 | ARR | KEEP |  |

### Audio and visuals

| Mod | Src | Slug | 1.20.1 Forge | Latest file | Date | Licence | Decision | Notes |
|---|---|---|---|---|---|---|---|---|
| Sound Physics Remastered | MR | `sound-physics-remastered` | available | forge-1.20.1-1.5.1 | 2025-09-25 | GPL-3.0 | KEEP |  |
| AmbientSounds | MR | `ambientsounds` | available | 6.3.11 | 2026-10-19 | LGPL-3.0 | KEEP |  |
| Presence Footsteps (Forge) | CF | `presence-footsteps-forge` | available |  |  |  | KEEP | Forge port |
| Medieval Music | CF | `medieval-music` | available |  |  |  | KEEP |  |
| Falling Leaves (Forge) | CF | `falling-leaves-forge` | available |  |  |  | KEEP | Forge port |
| Particle Rain | MR | `particle-rain` | available | v4.0.4+1.20.1-forge | 2026-11-19 | MIT | KEEP |  |
| Visuality: Reforged | CF | `visuality-reforged` | available |  |  |  | KEEP | Forge port |
| Dynamic Lights | MR | `dynamic-lights` | available | 1.9+mod | 2025-10-01 | Custom | TBD | Check Embeddium compatibility |
| Oculus | MR | `oculus` | available | 1.20.1-1.8.0 | 2024-12-24 | LGPL-3.0 | KEEP |  |
| Complementary Reimagined | MR | `complementary-reimagined` | available (shader) |  |  |  | KEEP | Shader pack; version-independent; ref only |
| Entity Model Features | MR | `entity-model-features` | available | 3.3.15-forge-1.20.1 | 2026-11-29 | LGPL-3.0 | KEEP |  |
| Entity Texture Features | MR | `entitytexturefeatures` | available | 7.2.8-forge-1.20.1 | 2026-11-29 | LGPL-3.0 | KEEP |  |

### Performance and fixes

| Mod | Src | Slug | 1.20.1 Forge | Latest file | Date | Licence | Decision | Notes |
|---|---|---|---|---|---|---|---|---|
| Embeddium | MR | `embeddium` | available | 0.3.31+mc1.20.1 | 2024-08-31 | LGPL-3.0 | KEEP | Renderer |
| Rubidium | MR | `rubidium` | replaced |  |  |  | CUT | Replaced by Embeddium |
| Embeddium (Rubidium) Extra | CF | `rubidium-extra` | available |  |  |  | KEEP |  |
| ModernFix | MR | `modernfix` | available | 5.28.9+mc1.20.1 | 2026-11-28 | LGPL-3.0 | KEEP |  |
| FerriteCore | MR | `ferrite-core` | available | 6.0.1 | 2023-10-22 | MIT | KEEP |  |
| ImmediatelyFast | MR | `immediatelyfast` | available | 1.5.5 | 2026-06-30 | LGPL-3.0 | KEEP |  |
| Entity Culling | MR | `entityculling` | available | 1.12.2 | 2026-11-22 | Custom | KEEP |  |
| Canary | MR | `canary` | available | mc1.20.1-0.3.3 | 2024-02-08 | LGPL-3.0 | KEEP |  |
| Saturn | MR | `saturn` | available | mc1.20.1-0.1.3 | 2024-02-09 | LGPL-3.0 | KEEP |  |
| Noisium | MR | `noisium-unofficial-forge-port` | not ported |  |  |  | CUT | Forge port stops at 1.19.2 |
| Radon | MR | `radon` | not ported |  |  |  | CUT | Stops at 1.19.4; Embeddium covers it |
| Starlight (Forge) | CF | `starlight-forge` | available (obsolete) |  |  |  | CUT | 1.20 vanilla light engine rewrite makes it unnecessary |
| AI Improvements | MR | `ai-improvements` | available | 0.5.2 | 2023-06-10 | ARR | KEEP |  |
| Let Me Despawn | MR | `lmd` | available | 1.26.11.1 | 2026-11-03 | LGPL-3.0 | KEEP |  |
| Fast Async World Save | CF | `fast-async-world-save-forge-fabric` | available |  |  |  | KEEP |  |
| Smooth Boot (Reloaded) | MR | `smooth-boot-reloaded` | available | mc1.20.1-0.0.4 | 2024-01-08 | MIT | KEEP |  |
| Memory Leak Fix | MR | `memoryleakfix` | available | v1.1.5 | 2024-01-06 | LGPL-2.1 | KEEP |  |
| BadOptimizations | MR | `badoptimizations` | available | 3.0.1 | 2026-11-28 | ISC | KEEP |  |
| Packet Fixer | MR | `packet-fixer` | available | 3.3.2 | 2026-04-04 | MIT | KEEP |  |
| Connectivity | CF | `connectivity` | available |  |  |  | KEEP |  |
| Chunky | MR | `chunky` | available | 1.3.146 | 2024-05-06 | GPL-3.0 | KEEP | Pregen for hosts |
| spark | MR | `spark` | available | 1.10.53-forge | 2023-09-05 | GPL-3.0 | KEEP |  |
| Crash Assistant | MR | `crash-assistant` | available | 1.11.12 | 2026-08-13 | Custom | KEEP |  |
| ServerCore | MR | `servercore` | available | 1.5.2+1.20.1 | 2024-11-22 | MIT | TBD | Server pack only; verify Forge build |
| Chunk Sending | CF | `chunk-sending-forge-fabric` | available |  |  |  | KEEP |  |
| Too Fast | MR | `too-fast` | available | 0.4.3.5 | 2024-05-25 | ARR | KEEP |  |

### Scripting and pack tools

| Mod | Src | Slug | 1.20.1 Forge | Latest file | Date | Licence | Decision | Notes |
|---|---|---|---|---|---|---|---|---|
| KubeJS | MR | `kubejs` | available | 2001.6.5-build.26+forge | 2026-05-01 | LGPL-3.0 | KEEP |  |
| Rhino | MR | `rhino` | available | 2001.2.3-build.10+forge | 2025-02-12 | MPL-2.0 | LIB |  |
| LootJS | MR | `lootjs` | available | 1.20.1-2.13.1+forge | 2026-01-30 | LGPL-3.0 | KEEP |  |
| ProbeJS | MR | `probejs` | available | 7.0.0 | 2024-06-18 | LGPL-2.1 | DEV | Dev only, not shipped |
| CraftTweaker | MR | `crafttweaker` | available | 14.0.60 | 2026-03-17 | MIT | TBD | Only if a mod requires it |
| Almost Unified | MR | `almostunified` | available | 1.20.1-0.11.0+forge | 2026-01-07 | ARR | KEEP |  |
| Paxi | MR | `paxi` | available | 1.20-Forge-4.0 | 2023-09-12 | LGPL-3.0 | KEEP |  |
| FTB Quests | CF | `ftb-quests-forge` | available |  |  |  | KEEP |  |
| FTB Library | CF | `ftb-library-forge` | available |  |  |  | LIB |  |

### Multiplayer

| Mod | Src | Slug | 1.20.1 Forge | Latest file | Date | Licence | Decision | Notes |
|---|---|---|---|---|---|---|---|---|
| Essential | MR | `essential` | available | 1.5.2 | 2026-11-02 | ARR | TBD | Verify modpack inclusion terms (spec §14) |
| Simple Voice Chat | MR | `simple-voice-chat` | available | forge-1.20.1-2.6.27 | 2026-10-28 | ARR | TBD | Check over Essential P2P |

### Libraries

| Mod | Src | Slug | 1.20.1 Forge | Latest file | Date | Licence | Decision | Notes |
|---|---|---|---|---|---|---|---|---|
| GeckoLib | MR | `geckolib` | available | 4.8.6 | 2026-11-27 | MIT | LIB |  |
| Architectury API | MR | `architectury-api` | available | 9.2.14+forge | 2024-02-26 | LGPL-3.0 | LIB |  |
| Balm | MR | `balm` | available | 7.3.44+forge-1.20.1 | 2026-09-25 | ARR | LIB |  |
| Citadel | MR | `citadel` | available | 2.6.3 | 2026-01-17 | LGPL-3.0 | LIB |  |
| Moonlight Lib | MR | `moonlight` | available | 1.20-2.16.39-forge | 2026-11-07 | Custom | LIB |  |
| Cloth Config API | MR | `cloth-config` | available | 11.1.136+forge | 2024-09-16 | LGPL-3.0 | LIB |  |
| Collective | MR | `collective` | available | 1.20.1-8.88 | 2026-11-22 | ARR | LIB |  |

### New candidates (not in spec)

| Mod | Src | Slug | 1.20.1 Forge | Latest file | Date | Licence | Decision | Notes |
|---|---|---|---|---|---|---|---|---|
| Alex's Caves | CF | `alexs-caves` | available |  |  |  | TBD | New candidate (not in spec); bright cave biomes; audit for dragon-like mobs |

### Avoid list

| Mod | Src | Slug | 1.20.1 Forge | Latest file | Date | Licence | Decision | Notes |
|---|---|---|---|---|---|---|---|---|
| Ice and Fire | CF | `-` | avoid |  |  |  | CUT | Dragons |
| Dragon Mounts / Dragon Survival | - | `-` | avoid |  |  |  | CUT | Dragons |

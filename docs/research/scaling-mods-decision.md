# Difficulty and scaling mods decision

> Phase 0 research, 2026-12-01. Spec §2.4 and §8. Goal: **one** scaling formula. No two mods may change the same mob stat.
> Availability checked on Modrinth (loader=forge, game_version=1.20.1) and the CurseForge search (1.20.1 + Forge filter) on 2026-12-01.

## 1. The rule

Every mob stat (HP, damage, armor, speed, elite chance) has **exactly one owner**. Cisco's Ultimate stacked Auto Leveling + Majrusz Progressive Difficulty + Infernal Mobs + Progressive Bosses + Brutal Bosses, and its reviewers describe the result as "numbers difficulty": damage sponges that one-shot you (see `cisco-analysis.md`). We will not repeat that.

## 2. Candidates

| Mod | 1.20.1 Forge? | What it changes | Overlaps with |
|---|---|---|---|
| **Auto Leveling** | Yes (CurseForge `auto-leveling`) | Mob level from distance / dimension / time; HP, damage, armor per level; level shown on nameplate | Majrusz PD, our scaling engine |
| **Majrusz's Progressive Difficulty** | Yes (1.9.10, Apr 2024) | Game stages (Normal/Expert/Master) after Nether/End; stat multipliers; extra mob effects | Auto Leveling, our gates |
| **Champions-Unofficial** | Yes (20.1.1.6, Sep 2026) | Elite mobs with tiers and affixes (Molten, Shielding, Vampiric…), fully configurable via data | Infernal Mobs, Apotheosis elites |
| **AtomicStryker's Infernal Mobs** | Yes (CurseForge, 1.20.1 Forge filter) | Random elite modifiers | Champions |
| **Apotheosis** (adventure module) | Yes (7.4.8, Jun 2026) | Random "boss" mobs with affixed gear; elite-like spawns | Champions, Brutal Bosses |
| **Progressive Bosses** | Yes (4.3.12, Mar 2026) | Wither/Ender Dragon/Elder Guardian get stronger with each kill | Our boss scaling, our Void Sovereign |
| **Brutal Bosses** | Yes (CurseForge `brutal-bosses-dungeon`) | Configurable custom bosses that spawn with chests/arenas | — (content, not stat scaling) |
| **Improved Mobs** | Yes (1.13.7, Jun 2026) | Smarter AI (break blocks, use items, ride, steal) **and** optional stat scaling | Stat part overlaps the level engine |
| **Enhanced AI** | Yes (3.3.7.5, Sep 2026) | Smarter AI per mob type | Improved Mobs (AI part) |
| **In Control!** | Yes (9.5.1, Oct 2026) | Spawn rules by biome, dimension, distance, light, etc. | — (rules, not stats) |
| Bad Mobs | **No** (no 1.20.1 Forge) | Spawn blocking | In Control! covers it |

## 3. Decision: who owns what

| Stat / job | Owner (Phase 1–2) | Owner (Phase 3+) | Notes |
|---|---|---|---|
| Mob level (distance, dimension tier, time, random) | **Auto Leveling**, configured to the formula in spec §8.2 | **Crownfall scaling engine** (custom mod) | Phase 3 switches the owner; Auto Leveling is then removed or set to "display only". The switch is one config flip, tested by A/B in a test world |
| HP / damage / armor per level | Auto Leveling | Crownfall engine | Values in `balance/scaling.csv` |
| Party multiplier (bosses/elites) | — (not supported) | Crownfall engine | `1 + 0.35 × (players − 1)` |
| Elite affixes | **Champions-Unofficial** | Champions-Unofficial | Affixes renamed/themed (*Molten*, *Warded*, *Vampiric*, *Swift*, *Reinforced*). Elite chance tied to mob level |
| Random affixed "boss" mobs | **Off** in Apotheosis | Off | Apotheosis stays for loot/affix gear/gems only. Its random boss spawns would be a second elite system |
| Themed named bosses | **Brutal Bosses** (content) | Brutal Bosses | Configured per biome/dimension; their stats come from our tier table, not a multiplier |
| Vanilla boss scaling | **Not used** (Progressive Bosses cut) | Crownfall engine | Ender Dragon (kept, T7 story boss), Wither and Warden get fixed tier stats |
| Smarter AI | **Improved Mobs**, stat scaling **disabled**, behaviours limited (no constant base griefing) | Same | Pick one AI mod. Enhanced AI is the backup if Improved Mobs causes problems |
| Spawn rules | **In Control!** | In Control! | Safe-ish spawn radius, no high-tier mobs near spawn, dangerous nights |

### Cut
- **Majrusz's Progressive Difficulty**: second stat owner, and its "Expert/Master after Nether/End" stages duplicate our tier ladder. Last updated Apr 2024.
- **Infernal Mobs**: second elite system (Champions wins: data-driven, maintained, tiered).
- **Progressive Bosses**: scales bosses by kill count, fights our fixed tier stats and our boss design. (Cisco's Dragonfyre changelog history around crash removals was flagged in the spec; not needed either way.)
- **Bad Mobs**: no 1.20.1 Forge version; In Control! covers it.

## 4. Formula (spec §8.2) and where the numbers live

```
mobLevel  = base(dimensionTier) + distanceFactor·(dist/1000) [capped] + timeFactor·(days/10) [capped] + rand(−2,+3) + eliteBonus
mobHP     = baseHP     · (1 + hpPerLevel·level)     · partyMultiplier
mobDamage = baseDamage · (1 + damagePerLevel·level)
mobArmor  = baseArmor  + armorPerLevel·level
```

Starting values for the three presets (Adventurer / Crownfall / Nightmare) are in `docs/balance/scaling.csv`. They are **untested starting points** to be tuned against the time-to-kill / time-to-die targets in `balance/player_budget.csv`.

Sanity check of the default preset at a few points (normal mob, solo):

| Where | Level | HP multiplier | Damage multiplier |
|---|---|---|---|
| Spawn, day 1 | ~1 | ×1.05 | ×1.03 |
| 3,000 blocks out, day 20 | ~1 + 6 + 2 = 9 | ×1.41 | ×1.25 |
| Nether (T4 base 34), day 40 | ~34 + 4 = 38 | ×2.71 | ×2.06 |
| End (T7 base 70), day 80 | ~70 + 8 = 78 | ×4.51 | ×3.18 |

Player power must grow at a matching rate (gear tiers, skills, Apotheosis affixes); Phase 4's balance pass checks this.

## 5. Things to verify in Phase 1
- Auto Leveling: does it support per-dimension base levels **and** a distance cap per dimension? If not, Crownfall engine moves earlier (Phase 3 MVP already includes "scaling engine v1").
- Auto Leveling + Champions: confirm Champions' tier bonus doesn't also multiply HP on top of Auto Leveling (set Champions' stat multipliers to 1.0 and give affixes behaviour, not raw HP).
- Improved Mobs: turn off its stat options; confirm block-breaking respects claims (FTB Chunks / OPaC).
- Apotheosis: confirm "random boss" spawns can be disabled while keeping affix loot.

## Sources
Modrinth API version queries (2026-12-01) for `auto-leveling-naming` (wrong match; Auto Leveling itself is CurseForge-only), `majruszs-progressive-difficulty`, `champions-unofficial`, `progressive-bosses`, `improved-mobs`, `enhanced-ai`, `in-control`, `bad-mobs`, `apotheosis`; CurseForge search with the 1.20.1 + Forge filter for Auto Leveling, Infernal Mobs and Brutal Bosses.

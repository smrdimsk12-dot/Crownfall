# Phase 2 configs: scaling, elites, blood moons, safe zone, structure spacing

Values follow the **Crownfall** column of `docs/balance/scaling.csv` (spec §8.2) and the one-owner rule in `docs/research/scaling-mods-decision.md`. Set on 2026-12-02 (pack 0.2.0-alpha.16). All are first-pass numbers for the playtests and soak test to tune.

## Who owns which stat

| Stat | Owner | Turned off elsewhere |
|---|---|---|
| Mob level, HP, damage, armor, speed | Auto Leveling | Improved Mobs stat increases set to 0 (it keeps its AI: equipment, door breaking, item stealing) |
| Elite affixes | Champions | Apotheosis natural bosses already off (batch 5) |
| Spawn rules | In Control! | — |

The Crownfall custom mod's scaling engine switches itself off while Auto Leveling is installed, so they never stack.

## Mob levels (Auto Leveling)

Per-dimension settings are data files in `pack/kubejs/data/<namespace>/leveling_settings/dimensions/<dimension>.json`; the global file is `pack/config/autoleveling-common.toml`.

| Dimension | Tier | Level range at start | Max level |
|---|---|---|---|
| Overworld | T0–T2 | 1–4, +2 per 1,000 blocks from spawn | 26 |
| Twilight Forest, Bumblezone, Maelstrom | T3 | 20–25 | 33 |
| Nether | T4 | 32–37 | 45 |
| Aether (incl. Deep Aether), Everbright | T5 | 44–49 | 57 |
| Everdawn, Otherside, Undergarden | T6 | 56–61 | 69 |
| End | T7 | 68–73 | 81 |
| Iron's Spells pocket dimension | — | 1 | 1 |

- Every dimension also gains +1 level per 10 in-game days (`levels_per_day` 0.1); the max level caps it (8 levels of time, 14 of distance).
- Per level: HP ×(1 + 0.045·L), damage and projectile/explosion damage ×(1 + 0.028·L), armor ×(1 + 0.06·L), speed +0.1 %/level.
- Approximations of the spec formula (Auto Leveling can't do these exactly): random range is 0..+5 above `base − 2`; armor is a multiplier instead of +0.12 per level (similar for a zombie's 2 base armor); one shared max level instead of separate distance and time caps; no +5 level bonus for elites. The Crownfall scaling engine (Phase 3) can do the exact formula if the playtests need it.

## Elites (Champions)

- `pack/defaultconfigs/champions-server.toml`: elite spawn chance 4 % (was 10 %). Champions in this version gives affixes and behaviour, not raw HP, so it doesn't stack with Auto Leveling.
- Not yet done: elite chance rising with mob level (spec), themed affix names (*Molten*, *Warded*, *Vampiric*, *Swift*, *Reinforced*).

## Smarter mobs (Improved Mobs)

`pack/config/improvedmobs/common.toml`: stat increases off (see above); mobs may break glass panes, wooden doors and fence gates (no full glass, no chests or other block entities); breaker chance 20 %, item-stealer chance 10 %.

## Blood moons (Enhanced Celestials)

Overrides in `pack/kubejs/data/enhancedcelestials/enhancedcelestials/lunar/event/`:

| Event | Chance per night | Min nights between | Monster spawns |
|---|---|---|---|
| Blood moon | 8 % (was 10 %) | 7 (was 4) | ×2.0 (was ×2.25) |
| Super blood moon | 3 % on full moons (was 5 %) | 30 (was 20) | ×3.0 (was ×4.5) |

Harvest, blue and super moons keep their defaults.

## Safe zone around spawn (In Control!)

`pack/config/incontrol/spawn.json`:
- No Mutant Monsters within 1,500 blocks of world spawn.
- No Born in Chaos, Rotten Creatures, Grimoire of Gaia, Mowzie's, Kobolds or Graveyard natural spawns within 300 blocks of world spawn. Vanilla night mobs still spawn, so nights stay dangerous.

## Structure spacing (Sparse Structures)

`pack/config/sparsestructures.json5`: global ×1.8 (batch 1), plus custom factors for big end-game structures so they rarely appear in the first ~1,000 blocks: When Dungeons Arise major structures ×2.6, Cataclysm boss arenas ×3.0 (Burning Arena and Soul Blacksmith ×2.4), Mowzie's Frostmaw and Wrought Chambers ×2.2. Sparse Structures can't set a hard minimum distance from spawn; that needs the structure tour to check, and the custom mod if a hard rule is wanted.

## Still to check in game

Mob levels on nameplates and in Jade at spawn, 1k and 3k blocks and in the Nether; a blood moon (`/enhancedcelestials setLunarEvent enhancedcelestials:blood_moon`); the structure tour on the test seed.

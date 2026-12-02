# `crownfall` — Crownfall's own Forge mod

Minecraft 1.20.1, Forge 47.4.29, Java 17, ForgeGradle 6 + Parchment mappings, GeckoLib 4.8.6, Curios 5.14.1 (required), Better Combat 1.9.0 (data files only). Mod ID `crownfall`, package `com.crownfall`. Licence: MIT for code, All Rights Reserved for art (owned by marko's team).

## What is in it (Phase 3, 0.3.0-alpha.5)

| Feature | Where | Status |
|---|---|---|
| **Squire's Steel armor** (T1, vanilla armor layers, designer's textures) | `registry/ModItems`, `registry/ModMaterials` | Done |
| **Squire's Steel weapons**: longsword, arming sword, mace, spear, dagger, shortbow, each with a Better Combat moveset | `data/crownfall/weapon_attributes/` | Done, designer's icons; longsword and spear use 3D models in hand |
| **T1 trinkets** (Curios): Copper Band, Bandit Signet, Pilgrim's Pendant, Squire's Belt, Lucky Horseshoe, Waywatcher Lantern | `item/TrinketItem` + `curios:*` item tags | Done |
| **Squire's Spurs** (T1 gate item) and the **Bandit Lord's Keepsake** (wooden toy knight, use it to read the memory) | `item/StoryItem` | Done; the Spurs gate nothing until Phase 4 |
| **Bandit** (4 variants: raider, archer, rogue, brute; 11 animations) | `entity/bandit/` | Done |
| **The Bandit Lord** (2 phases, 15 animations, intro, death scene) | `entity/lord/` | Done, needs a human playtest |
| **The Fallen Paladin** (T2 story boss, 2 phases, 14 animations, teaches blocking and parrying) | `entity/paladin/` | Done, needs a human playtest |
| **Knight's Seal** (T2 gate item) and the **Fallen Paladin's Keepsake** (worn prayer card) | `item/StoryItem` | Done; the Phase 4 gates key on `crownfall:knights_seal` |
| **Scaling engine v1** (spec §8.2 formula, 3 presets) | `scaling/` | Done |
| **Mob level HUD** ("Lv N" above mobs) | `client/MobLevelHud` | Done |
| **Bandit Fort** | placeholder Lord's Hall + `/crownfall arena bandit_lord` | Placeholder until the builders' NBT arrives |
| **Ruined Cathedral** | placeholder crossing + `/crownfall arena fallen_paladin` | Placeholder until the builders' NBT arrives |
| **Knightsteel** (T2): armor, longsword, arming sword, mace, spear, rondel, crossbow, kite shield | `registry/ModItems`, `item/CrownfallShieldItem` | Done, designer's art |
| **T2 trinkets**: Knight's Signet, Vigil Ring (+4 parry ticks), Sun Medallion, Knight's Sword-Belt, Prayer Beads, Knight's Pennon (back slot) | `item/TrinketEffects` | Done |
| **Named weapons**: Bandit Lord's Cleaver (12 % from the Lord), Oathkeeper (12 % from the Paladin) | `registry/ModItems` | Done |
| **Cathedral props**: sun shrine, candelabrum, reliquary, knight effigy, cracked great bell, sunglass + pane | `block/`, `registry/ModBlocks` | Done |
| **Goblins** (cutter, slinger, drummer), **Bandit Captain** (+ Warlord), **Cursed Templar**, **forest deer**, **glowmoths** | `entity/goblin`, `captain`, `templar`, `deer`, `glowmoth` on `entity/common` | Done, need a playtest |
| GameTests (38) | `gametest/CrownfallGameTests`, `gametest/MobGameTests` | All pass |

## Build, test, data

Needs JDK 17 (`JAVA_HOME`). From this folder:

| Command | Does |
|---|---|
| `./gradlew build` | Builds `build/libs/crownfall-<version>.jar` (the jar that goes in the pack) |
| `./gradlew runGameTestServer` | Starts a headless server, runs every GameTest, exits non-zero if one fails (~1 min after setup) |
| `./gradlew runData` | Regenerates `src/generated/resources` (item models, lang, loot tables, recipes, tags, sounds.json, advancements). Commit the result |
| `./gradlew runClient` | Dev client with GeckoLib and Curios (add other mods to `run/mods` by hand) |
| `python3 tools/make_placeholder_structures.py` | Rewrites the placeholder `.nbt` files (Lord's Hall, cathedral crossing, GameTest platform) |

## For the art team: where files go

Drop exports exactly where the specs say; nothing else needs changing:

- `src/main/resources/assets/crownfall/geo/*.geo.json`, `animations/*.animation.json`, `textures/entity/*.png`
- Item icons: `textures/item/<item_id>.png`; 3D held models: `models/item/<item_id>_held.json` (the coder wires them in `datagen/ModItemModels`).
- Sounds: today every `crownfall:entity.*` sound borrows a vanilla sound (`datagen/ModSounds`). Put `.ogg` files in `assets/crownfall/sounds/` and point the event at them.
- Bandit Fort: builders' `.nbt` pieces go in `src/main/resources/data/crownfall/structures/bandit_fort/` (names in `docs/art/specs/bandit-fort.md`); the jigsaw worldgen gets wired when they arrive.

## How the Bandit Lord works (for testers and balancers)

- **Arena:** his home point is where he spawned; radius 16 (config). He walks back if he strays, teleports home if he's pulled 24+ blocks away or stuck in a wall, and takes **no damage from players outside the arena** or from projectiles shot from more than 24 blocks.
- **Intro** (4 s, invulnerable) when the first player enters; title card at 1 s.
- **Phase 1 (100–50 %)**: cleave (hit 0.85 s, wide arc), overhead slam (hit 1.05 s, line, blade stuck until 2.0 s), shield bash when you hug him. At 75 % he whistles: 2 bandits (3 with 2+ players) join.
- **Phase transition** at 50 % (3.5 s, invulnerable): throws the buckler away.
- **Phase 2**: three-hit combo, faster overhead (×1.25), and a charge. If the charge ends in a wall or pillar he's **dazed for 1.8 s and takes ×1.5 damage**.
- **Telegraphs:** red dust on the ground shows where each hit lands; he stops turning ~0.2 s before the hit, so a late sidestep or roll works.
- **Anti-cheese:** immune to fall, wall, drowning, cactus; can't be leashed, ridden or pushed; knocks out pillars (dirt, cobble, planks, logs, stone…) under a player who climbs out of reach for 3 s (respects `mobGriefing`).
- **Party scaling:** max HP = 500 × (1 + 0.35 × (players − 1)); it grows when more players walk in, never shrinks mid-fight.
- **Wipe reset:** 30 s with no living player in the arena → full health, phase 1, adds removed, intro plays again.
- **Death:** 6 s scene (kneels, takes off his helmet, last line as an action-bar subtitle at 4.4 s), then **every player who hit him gets their own loot roll** (`loot_tables/bosses/bandit_lord.json`) straight into their inventory. Advancement `crownfall:bandit_lord`.

## How the Fallen Paladin works (for testers and balancers)

His fight teaches **blocking and parrying**. Every sword attack can be blocked with a shield, and each hit has a **glint** (a flash on the blade and a chime) exactly 0.15 s before it lands.

- **Arena, leash, wipe reset, party scaling, no damage from outside, invulnerable story beats, loot per player:** the same rules as the Bandit Lord. Radius 17, HP 900 × (1 + 0.35 × (players − 1)), armor 10, toughness 4. Bosses are exempt from scaling; he shows Lv 25.
- **Intro** (5 s, invulnerable): kneeling in prayer, then a salute. Title card at 2 s; when it ends, a one-line hint: *watch his blade, raise your shield when it flashes.*
- **Sword work (both phases):** cut (hit 0.55 s, arc), thrust (hit 0.7 s, long reach), three-cut combo (hits 0.55 / 1.05 / 1.75 s).
- **Parry:** a shield raised (facing him) **8 ticks or less** before a hit lands (config `parryWindowTicks`) takes no damage and **staggers** him for 1.6 s. Blocking the combo's **last** cut with a held shield also staggers him. While staggered he takes **×1.5 damage**.
- **Block:** a shield held longer blocks the usual vanilla way (no damage, shield durability).
- **His guard:** when hit from the front he may raise his kite shield (1.5–2.7 s). It stops hits and arrows from the front; hitting it earns a **shield bash** (also blockable/parryable). **An axe breaks his guard and staggers him.** Hits from behind get through.
- **Holy beams** (both phases, unblockable, magic damage): red circles under every player that follow you for 0.5 s, then lock; the beams land at 1.2 s. One per player in phase 1, three in phase 2. He casts them more often at range, and always if you climb out of reach.
- **Phase transition** at 50 % (4 s, invulnerable): the curse flares.
- **Judgment leap** (phase 2, unblockable): red ring where you stood, he lands at 1.3 s. The landing **knocks raised shields aside** (like an axe) and then hits everyone within 3.5 blocks.
- **Death:** 7 s scene. The curse bursts off him at 1.6 s and the texture swaps to the cleansed one at 1.8 s; he opens his visor and speaks at 3.8 s, knights the player at 5 s (second line), then fades in light. **Every player who fought gets their own roll** (`loot_tables/bosses/fallen_paladin.json`): always the **Knight's Seal** and his **Keepsake**, plus gold, emeralds, 40 % a diamond and a 40 % T1 trinket. Advancement `crownfall:fallen_paladin`.
- All numbers are in `config/crownfall-common.toml` under `[fallen_paladin]` and in `docs/balance/bosses.csv`.

## How the batch 1 mobs work (for testers)

- **Shared framework** (`entity/common`): every attack is a `TimedAttack` whose damage lands at the animation's hit time, so dodging the wind-up works. Sword work (Captain's falchion, all Templar swings) glints 3 ticks before the hit and can be parried like the Paladin's: shield raised, facing the attacker, at most 8 ticks before the hit (Vigil Ring: 12).
- **Goblins**: cutters rush and stab; slingers keep 8–12 blocks away; drummers stay back and give goblins within 10 blocks Speed I and Strength I every 2 s. Kill the drummer and every goblin within 16 blocks panics and runs for 6 s.
- **Bandit Captain**: blows the warhorn when the fight starts and again below half health (bandits within 16 get Speed I and Strength I for 10 s). Raising a shield in front of him invites the kick, which knocks the shield aside. Natural spawns bring 2–4 bandits.
- **Cursed Templar**: shieldbearers block hits from the front (hit the side or back, hit right after their swing, or use an axe to stagger them). A parry staggers a templar for 24 ticks and it takes 1.5× damage meanwhile. Half the time a killing blow only collapses it; it rises at half health 5 s later unless you hit the pile.
- **Forest deer**: look up at 16 blocks, bolt at 8 (sneak to get within 3). Graze by day, sleep at night, breed with wheat. **Glowmoths** flutter at night and land to rest.

## Scaling engine

`mobLevel = base(tier) + distance part (Overworld only, capped) + time part (capped) + random + elite bonus`, then HP × `(1 + hpPerLevel × level)`, armor + `armorPerLevel × level`, damage dealt × `(1 + damagePerLevel × level)` (applied in one place, so melee, arrows and explosions all scale). Values: `docs/balance/scaling.csv`; preset and dimension tiers in `config/crownfall-common.toml`.

- **Auto Leveling is in the Phase 2 pack.** So no stat has two owners, the engine switches itself off when Auto Leveling is installed (`scaling.yieldToAutoLeveling = true`). Removing Auto Leveling (or setting that option to false) hands mob stats to this engine.
- Bosses (`#crownfall:scaling_exempt`: Bandit Lord, Fallen Paladin, Ender Dragon, Wither, Warden, Elder Guardian) keep fixed tier stats.
- Bandits are clamped to their level band 4–14 (`scaling.levelBands`).

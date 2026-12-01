# Crownfall — Design Bible

> Status: **v1.0, approved by marko on 2026-12-01.** This is the Phase 0 Definition of Done item together with `progression.md`.
> Everything marked *(working)* is a placeholder name the team can change.

---

## 1. The pitch

**A bright, adventurous, brutally hard medieval fantasy RPG.** You pick a race and a class, level up dozens of skills, raid themed dungeons across 12+ dimensions, kill handcrafted bosses for legendary gear, and rebuild a fallen kingdom, while the world scales up to crush you.

Three words for every decision: **Heroic. Readable. Punishing.**

- **Heroic:** you are rising from peasant to legend. Every tier gives you a new title, a better-looking set of armor and a bigger enemy.
- **Readable:** bright skies, clear silhouettes, telegraphed attacks, a quest book that always tells you what's next. Darkness is a mood, never a wall.
- **Punishing:** the world scales with you and a little faster than you. Mistakes cost you. But every death should teach something.

### What we are NOT

- Not grimdark. No gore, no torture, no despair-for-its-own-sake. Even the Hollow Necropolis glows.
- Not a tech pack. No machines, pipes or power grids. A few Create-style mechanisms only if the team asks for them as decoration.
- **No dragon content added.** No dragon mods, and no dragons as mobs, mounts, bosses, items, spells, races or structures from any mod or from us. The one exception is vanilla's **Ender Dragon**, which the team chose to keep as the T7 End boss.
- Not a "kitchen sink". Every mod has a job on the tier ladder or it is cut.

---

## 2. The world and its story: *The Shattered Crown* (working)

### 2.1 Premise

For a thousand years the realm of **Aldermere** *(working)* was held together by the **Crown of Dawn**, a crown forged from the five elements of the world: wood, fire, water, stone and sky. Whoever wore it and swore an honest oath could keep the realm in balance.

Its last true bearer was **King Caedmon the Kind**. He was loved, and he loved back: his kingdom, his five sworn companions (the **Pentarchy**), and above all his daughter, **Princess Elowen**.

When Elowen fell ill with a sickness no healer could touch, Caedmon knelt before the Crown and swore the one oath a bearer must never swear: *"Take anything. Take everything. Just let her live."*

The Crown kept its word. It took everything. Elowen's heart kept beating, but her soul was drawn into the Crown to keep it beating. And Caedmon was hollowed out: his kindness, his memories, his name. What remained was a crowned suit of armor with nothing inside but the oath. That is **the Hollow Emperor**. He shattered the Crown so no one could ever undo the bargain and take his daughter from him again.

The five **Crown Shards** fled into five realms that had been sealed for ages. Each of the Pentarchy followed their king into the dark out of love and loyalty, swore to guard one shard, and was slowly twisted by it. The kingdom fell. Its knights scattered. Castles became ruins and bandit forts.

**You** wake in a burned village as a nobody, a **Peasant**. An old knight-errant, **Ser Aldric the Grey** *(working)*, gives you a rusty blade and a promise: "Earn your spurs and I'll show you where the shards went." He doesn't tell you yet that he was Caedmon's sworn shield, the one member of the Pentarchy who refused to follow him, and that he has spent twenty years trying to forgive himself for it.

### 2.1a The emotional core ("lore that makes us cry")

The team asked for a story that hits hard. The rules for that:

1. **Every villain was a good person who loved someone.** No boss is evil for its own sake. Each Pentarch boss has a name, a past and a reason.
2. **Every boss gets a last moment of clarity.** On death, the corruption lifts for a few seconds. One spoken line (subtitle), then a **Keepsake** drops: a small personal item (a ring, a child's drawing, a letter). Reading a Keepsake unlocks a page in the Chronicle with the memory behind it.
3. **Aldric grows on you.** He is funny, tired and kind in the early quests. You learn his guilt piece by piece. He does not survive the story.
4. **The ending costs something.** Reforging the Crown means letting Elowen's soul go free. The player makes that choice.
5. **Show, don't lecture.** Max three lines of quest text. The heavy moments come from items, places and short lines, not walls of text.

### 2.1b The Pentarchy (the five tragic guardians)

| Shard | Pentarch *(working names)* | Who they were | What the shard made them | Their last words (draft) | Keepsake |
|---|---|---|---|---|---|
| Wood | **Lady Maelis of the Sylvan Court** → *The Thornmother* | The elven ranger who taught Elowen to climb trees and name every bird | Her love of the forest became a need to hold it so tightly it can't breathe | "Tell her... the starlings came back this year." | A carved wooden bird |
| Fire | **Brannoc Deepforge** → *Forgefather* | The dwarven smith who forged the Crown itself, and blames himself for everything | He welded himself into his own war-golem so he could guard his mistake forever | "I made it too well. That was always my problem." | A tiny unfinished ring sized for a child |
| Water | **Admiral Corwen Tidesworn** → *The Drowned King* | The king's admiral, Elowen's godfather, who promised to bring her to see the sea | He drowned his own capital to keep a promise to a girl who would never come | "The tide's turning. She'd have loved the tide." | A child's drawing of a ship |
| Stone | **Ser Hollin the Steadfast** → *The Hollow King* | Aldric's best friend and brother-in-arms | He let the shard hollow him the same way it hollowed Caedmon, so his king wouldn't be alone | "Aldric. You came. You always came, in the end." | Aldric's old knight's spur, which Hollin kept |
| Sky | **Dame Seraphine Vale** → *The Storm Paladin* | Aldric's former squire, who idolised him and followed the king when he refused | She became the storm to prove she was stronger than the man who abandoned her | "I wanted you to be proud of me. That's all it ever was." | Her squire's ribbon |

The early bosses (the **Bandit Lord**, the **Fallen Paladin**) are smaller-scale tragedies with the same rule: the Bandit Lord was a knight who turned to banditry to feed his village; the Fallen Paladin dies thanking you for breaking his curse.

### 2.2 The arc (one act per tier)

| Act | Tier | Story beat |
|---|---|---|
| Prologue | T0 Peasant | The burned village. Learn to survive the first nights. Choose your race and your calling (class). Meet Ser Aldric. |
| I | T1 Squire | Bandits have taken the old toll fort on the King's Road. Defeat **the Bandit Lord** and take back the road. Earn your Squire's oath. |
| II | T2 Knight | A ruined cathedral holds the last order of knights, now fallen. Break the curse on **the Fallen Paladin**, who dies thanking you and names you Knight. He reveals the first Shard lies beyond the **Twilight** and in **the Verdant Reach**. |
| III | T3 Templar | Into the Twilight Forest and the Verdant Reach, an ancient forest kingdom of the elves. **The Thornmother**, once the forest's protector, now strangles it. Recover the **Shard of Wood**. The Nether gate opens. |
| IV | T4 Champion | Through the Nether to **the Emberforge Highlands**, the dwarves' lost mountain kingdom. Their war-golem **Forgefather** has gone mad guarding the **Shard of Fire**. |
| V | T5 Paladin | Up to the sky realms (Aether, Everbright, Everdawn) and down to **the Sunken Kingdom**, where **the Drowned King** rules a flooded capital with the **Shard of Water**. |
| VI | T6 Warlord | Below everything: the Deep Dark, the Undergarden, and **the Hollow Necropolis**, tomb of all the kings who swore false oaths. **The Hollow King** (Ser Hollin, Aldric's best friend) guards the **Shard of Stone**. Aldric insists on coming. High above, **the Shattered Sky** holds the ruins of the old sky empire and **the Storm Paladin** (Aldric's old squire). |
| VII | T7 Crownbearer | Take the **Shard of Sky**. Go to the End and slay **the Ender Dragon**, the ancient beast that guards the void, to claim the **Heart of the End** (from the dragon egg). Optional: face **the Void Sovereign**, the Emperor's herald, who waits in the outer End islands. Reforge the Crown. It is whole but silent: you hear a girl's voice inside it. |
| VIII | T8 Legend | Assemble the **Throne Gate**. Aldric holds the gate open against the Hollow Host so you can get through, and doesn't follow. Storm **the Throne Realm** and face **the Hollow Emperor**. In his final phase you see Caedmon for a moment. To end it you must release Elowen's soul from the Crown, and you choose to. Caedmon remembers his name, holds his daughter one last time, and both are gone. The Crown is yours: wear it, or set it on the head of your own kingdom. Then **Ascension** begins. |

Running alongside: **rebuild your kingdom.** From a camp, to a village (MineColonies), to a walled town with an army (Villager Recruits), defended from Siege events led by **the Siege Warlord**.

### 2.3 Factions *(working; reputation system is optional in the custom mod's Phase 2)*

| Faction | Who they are | Where | Tone |
|---|---|---|---|
| **The Crown Loyalists** | Remnant knights and towns that want the kingdom back | Overworld villages, Knight Order Keeps | Hopeful, honourable |
| **The Sylvan Courts** | Wood elves of the Verdant Reach. Some hostile ("Wild Elves") since the Thornmother's fall | Verdant Reach, Overworld forests | Proud, ancient, playful |
| **The Deepforge Clans** | Dwarves exiled from the Emberforge Highlands | Collapsed mines, Emberforge | Gruff, loyal, love a good hammer |
| **The Church of the Sun** | Clerics and paladins, keepers of the Oath shrines | Cathedrals, shrines | Warm, strict |
| **The Free Companies** | Bandits and mercenaries; some can be bargained with | Bandit Forts, Siege Camps | Roguish |
| **The Hollow Host** | The Emperor's undead knights and cultists | Necropolis, Throne Realm, invasions | The villains |

### 2.4 Lore delivery

- **Quest text** (FTB Quests): 1–3 lines per quest, from Ser Aldric's voice in the main story.
- **The Chronicle of the Realm** (Patchouli book): unlocks pages as you progress: history, bestiary, Oaths, dimensions.
- **Notes in dungeons:** short readable written books placed by loot tables in our dungeons.
- **Boss intro lines:** one title card + one spoken line (subtitle) per boss.
- Rule: **never a wall of text.** If it can't be said in three lines, it goes in the Chronicle.

### 2.5 Writing tone

Light, heroic, a bit of humour. Think "classic adventure storybook", not "bleak epic". Example quest text:

> **Rusty, but it'll do.** Ser Aldric hands you a blade that has clearly been used as a shovel. "Kill three of anything that tries to kill you first. Then we talk."

---

## 3. Art direction

### 3.1 Overall look

- **Bright and saturated, not neon.** Vanilla-plus colours, slightly richer. Blue skies, warm sunlight, colourful banners.
- **Readable silhouettes.** Every mob and boss must be recognisable from 20 blocks away by shape alone.
- **Tier = look.** You can tell a player's tier from across a field: dull iron and leather (T1) → bright steel with heraldry (T2) → elven green-silver (T3) → glowing ember orange (T4) → gold and sky-blue (T5) → dark iron with teal crypt-light (T6) → crown-gold and royal purple (T7) → white-gold with prismatic accents (T8).
- **Resolution:** 16×16 textures for blocks and items, matching vanilla. Entity textures at vanilla density. No HD packs.

### 3.2 Tier colour palette

| Tier | Material *(working)* | Primary | Accent | Feel |
|---|---|---|---|---|
| T1 | Squire's Steel | Dull grey `#8A8D91` | Leather brown `#7A5232` | Humble, practical |
| T2 | Knightsteel | Polished steel `#C9CED6` | Heraldic blue `#2F5DA8` | Proud, knightly |
| T3 | Wildwood-Bound / Twilight Silver | Moss green `#4E8A3E` | Silver `#D8E3E8` | Ancient, natural |
| T4 | Emberforged Steel | Dark steel `#3C3A3A` | Ember orange `#FF7A1A` (glow) | Heat, power |
| T5 | Sunforged Gold / Skyglass | Gold `#E9B949` | Sky cyan `#7FD8F2` | Radiant, holy |
| T6 | Abyssal Iron | Deep iron `#2A2E3A` | Crypt-teal `#3FE0C5` (glow) | Grave, eerie but colourful |
| T7 | Crownsteel | Royal purple `#5A2E8A` | Crown gold `#F2C94C` | Regal |
| T8 | Eternium | Pale white-gold `#F5EBD0` | Prismatic shimmer | Legendary |

### 3.3 Dimension looks (custom dimensions)

| Dimension | Sky / fog | Signature blocks | Light |
|---|---|---|---|
| The Verdant Reach | Pale green-gold sky, light mist | Giant ancientwood logs, glowcap moss, elven marble | Sun shafts through canopy |
| The Emberforge Highlands | Warm orange sky, ash particles | Basalt brick, ember ore, dwarven bronze | Lava rivers, forge glow |
| The Sunken Kingdom | Bright turquoise, clear water, high visibility | Coral stone, sea-glass, drowned marble | Sunlit shallows, glowing kelp |
| The Hollow Necropolis | Deep indigo, never black | Bone-brick, tomb slate, crypt-light lanterns | Teal crypt-lights everywhere |
| The Shattered Sky | Storm-violet sky with golden breaks | Cloudstone, broken gilded masonry, skyglass | Lightning flashes, sun breaks |
| The Throne Realm | Bruised purple-gold, eclipse sun | Hollow obsidian, throne-gold | Eclipse glow, braziers |

### 3.4 UI

- A **medieval UI resource pack**: parchment, wood and iron frames. Either our own (preferred, original) or a licensed one.
- Main menu via FancyMenu: a painted castle on a hill at sunrise, the Crownfall logo (a crown split into five pieces).
- Logo direction *(team to decide)*: a gold crown cracked into five shards, each shard tinted in one dimension colour.

### 3.5 Audio

- Medieval music (lutes, recorders, choirs) in the Overworld, per-dimension music tracks for custom dimensions, boss music per custom boss.
- All custom sounds and music must be original or properly licensed (credited in `docs/credits.md`).

### 3.6 What the team needs to make (art budget)

The agent writes code, data, scripts, quests and placeholder art. Final art needs humans or licensed packs:

| Asset | Count (est.) | Tool |
|---|---|---|
| Boss models + animations | 12+ | Blockbench (GeckoLib plugin) |
| Mob models + animations | 20+ | Blockbench (GeckoLib plugin) |
| Weapon textures (+ some 3D models) | 60+ | Pixel art editor / Blockbench |
| Armor sets (textures; GeckoLib for showpiece sets) | 20+ sets | Pixel art editor / Blockbench |
| Trinkets | 40+ | Pixel art editor |
| Blocks for 6 dimensions | ~150 | Pixel art editor |
| Dungeon builds (NBT) | 30+ types × 3–5 variants | Creative world + structure blocks |
| Logo, menu art, quest chapter icons | ~30 | Any |

---

## 4. Gameplay pillars

1. **The Ladder.** Nine tiers (T0–T8). Each has a material, a gate boss, a key item, and a title. Nothing from a higher tier works early. See `progression.md`.
2. **Grow constantly.** Player level 1–100 (+Ascension), 15+ skills (Project MMO), a passive skill tree, race + class (Origins), and Oaths. Something levels up every few minutes early on.
3. **Fight well.** Better Combat movesets and Combat Roll dodges. Bosses telegraph every big hit. Gear and preparation matter more than grinding.
4. **Explore far.** 12+ dimensions, hundreds of mod structures (spaced, tiered loot) plus 30+ custom dungeon types with puzzles and keys.
5. **Build a kingdom.** Colonies, armies, sieges. Your kingdom is the hub you return to between expeditions.
6. **Play together.** Essential P2P hosting, party-scaled bosses, per-player loot, shared quests, revives.

### 4.1 The core loop

```
Explore → find a dungeon/structure → fight scaled mobs → loot tier materials
   ↑                                                          ↓
Rebuild kingdom ← quest rewards & coins ← craft/upgrade gear, level skills
   ↓
Face the tier's gate boss → unlock next tier/dimension → world scales up
```

### 4.2 Difficulty promise ("suffering, but fair")

- Players should always feel slightly under-powered for the next step, then strong after preparing.
- No unavoidable one-shots below T6. Every big attack has a wind-up animation, a sound and a ground marker.
- Death costs you: your items go into a grave (Corpse), you lose some XP, you walk back. It never deletes your progress (except in the optional Nightmare permadeath preset).

---

## 5. Races and classes (Phase A: Origins)

### 5.1 Races *(working, balanced in `balance/classes.csv`)*

| Race | Perks | Drawback |
|---|---|---|
| Human | +1 skill point per 10 levels; faster reputation | No special senses |
| Wood Elf | Bow draw speed, no fall damage from leaves, night vision in forests | −2 armor cap on heavy armor |
| Dwarf | Mining speed, smithing XP, sees ores nearby occasionally | Slower movement, can't use longbows well |
| Orc (Half-Orc) | +Strength, intimidate (mobs flee at low HP) | Hunger drains faster, worse trader prices |
| Halfling | +Luck, small hitbox, stealth | Lower max HP |
| Merfolk | Water breathing, swim speed | Weak and slow out of water in hot biomes |
| Sun-touched (Celestial) | Holy damage bonus, regen in sunlight | Takes more damage from undead/dark |
| Stoneborn | Knockback immunity, natural armor | Can't swim, sinks |
| Fae-kin | Short blink-step, magic power | Fragile, iron weapons burn |
| Beastkin | Sprint speed, scent tracking | Can't wear helmets |

### 5.2 Classes

Knight, Paladin, Ranger, Berserker, Rogue, Battlemage, Cleric, Warden (tank), Lancer (mounted), Spellblade. Each has 2–3 perks, 1 drawback, a class armor set and a class weapon from its class quest line.

### 5.3 Oaths (our "divine blessings")

Shrines in the world. Complete a shrine's trial to swear one Oath at a time: *Oath of the Sun* (holy, healing), *Oath of the Tide* (water, mobility), *Oath of Iron* (defence), *Oath of the Wild* (nature, regen), *Oath of the Ember* (fire, damage), *Oath of the Grave* (lifesteal, but less healing). Each has a perk and a drawback and levels up with use.

---

## 6. Content rules (apply to every mod and every custom item)

1. **No added dragons.** Search registries, lang files, loot tables, advancements, quests and spells for "dragon", "wyvern" and "drake". Remove, rename or cut everything except vanilla's Ender Dragon (and its egg/breath).
2. **Fits a tier.** Every item belongs to a tier and fits that tier's stat budget (±15%).
3. **Fits the theme.** Medieval fantasy. No guns, no sci-fi, no modern tech, no copyrighted characters.
4. **Original.** Nothing copied from Cisco's packs or any other pack: no configs, quests, scripts, art or text.
5. **Multiplayer-safe.** Server-authoritative, per-player loot, party scaling.
6. **Lang files.** Every string in `en_us.json`, never hardcoded.

---

## 7. Team decisions (§17 questions, answered by marko on 2026-12-01)

1. Name: **Crownfall**. Logo: crown split into five shards; must look hand-crafted, not generic AI art.
2. Vanilla Ender Dragon: **kept** as the T7 End boss. "No dragons" means no dragon mods or added dragon content. The Void Sovereign becomes an optional End boss.
3. Twilight Forest Hydra: **kept.**
4. Combat: **Better Combat + Combat Roll.**
5. Leveling: **Project MMO + Passive Skill Trees.**
6. Kingdom: **MineColonies + Villager Recruits.**
7. Thirst/temperature: **only in the Nightmare preset.**
8. Art and builds: **marko and a few friends**, following our written specs (first modpack for the team, so specs are step-by-step).
9. Distribution: **CurseForge only.**
10. Licence: **MIT for code, All Rights Reserved for art**, owned by the team that made it.
11. Story: **"The Shattered Crown" approved**, with deep, emotional lore (see §2.1a).
12. Release: **closed alpha for friends first.**

Also from the team: **many custom mobs, creatures and bosses** so the world feels alive and challenging (see §8).

## 8. A living world: custom creatures

Beyond the 12 custom bosses, the custom mod adds creatures in three groups so every biome and dimension has its own life:

| Group | Examples *(working)* | Purpose |
|---|---|---|
| **Hostile factions** (with leaders, patrols and camps) | Bandits (archer, brute, rogue, captain), Hollow Host (undead knights, hollow squires, cultists), Wild Elves, Goblin warbands, Bog trolls, Mire hags | Fights with personality: groups that flank, retreat, call for help |
| **Dimension natives** | Thornlings and treants (Verdant Reach), dwarven automatons and ember salamanders (Emberforge), tide-wraiths and coral knights (Sunken Kingdom), crypt-lanterns and bone hounds (Necropolis), sky harpies and storm elementals (Shattered Sky) | Each dimension feels like a place, not a palette swap |
| **Ambient and neutral life** | Glowmoths, cliff goats, forest deer herds, river otters, sky whales drifting in the Shattered Sky, lantern-fish in the Sunken Kingdom, wandering merchants and pilgrims | The world feels alive between fights; some are tameable or give materials |
| **Wandering mini-bosses** | The Grey Stag (forest spirit), a bandit warlord on patrol, an armored troll that hunts at night | Rare encounters you remember and tell your friends about |

Every creature gets a level band, a loot table, spawn rules and its own sounds, and none is a dragon or dragon-like.

## 9. Guide for the art team (first-modpack friendly)

The team (marko and friends) will make models, textures and builds. Each asset gets its own short spec sheet before anyone starts. A spec sheet has:

1. **What it is** and where it appears (one sentence + tier + dimension).
2. **Reference board**: colour palette from §3.2, silhouette notes, 2–3 mood references described in words (no copying other games' art).
3. **Technical limits**: texture size (16×16 items/blocks; entity texture size given per mob), max cubes for the model, which animations are needed (idle, walk, attack wind-up, attack, hurt, death, plus boss-specific ones).
4. **File names and folders** exactly as the code expects (`assets/crownfall/geo/<name>.geo.json`, `animations/<name>.animation.json`, `textures/entity/<name>.png`).
5. **A checklist** to tick before handing it over.

Tools: **Blockbench** (free) with the **GeckoLib Animation Utils** plugin for mobs, bosses and showpiece armor; any pixel-art editor (Aseprite, LibreSprite, or Blockbench's own paint tools) for textures; a creative world with structure blocks for dungeon builds. The first spec sheets (Bandit Lord, Bandit Fort, Squire's Steel set) come in Phase 3.

---

## Sign-off

| Team member | Approved? | Date | Notes |
|---|---|---|---|
| marko | Yes | 2026-12-01 | Approved in the project thread |

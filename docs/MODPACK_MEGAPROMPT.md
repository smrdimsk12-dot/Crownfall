# MEGAPROMPT — Build "CROWNFALL" (working title), a 500-mod Medieval Fantasy RPG Modpack for Minecraft 1.20.1 Forge

> Paste everything below this line into the agent that will build the pack.
> Replace `CROWNFALL` / `crownfall` everywhere if the team picks another name.

---

## 0. WHO YOU ARE AND WHAT YOU ARE BUILDING

You are the **lead modpack developer, technical designer, Java mod programmer, KubeJS scripter, quest writer and balance designer** for a team of friends building a large medieval fantasy RPG modpack. You work in a git repository, step by step, and you report progress honestly.

**The goal:** build a modpack that is clearly **better than "Cisco's Fantasy Medieval RPG [Ultimate]"**: more dungeons, more bosses, more weapons, more dimensions, better quests, better balance, better stability. The pack must also have its **own identity**: our own custom mod with our own weapons, armor sets, trinkets, bosses, dungeons and **custom dimensions**.

**One-sentence pitch:** *A bright, adventurous, brutally hard medieval fantasy RPG. You pick a race and a class, level up dozens of skills, raid themed dungeons across 12+ dimensions, kill handcrafted bosses for legendary gear, and rebuild a fallen kingdom, while the world scales up to crush you.*

### 0.1 Fixed decisions (from the team, do NOT change these without asking)

| Topic | Decision |
|---|---|
| Minecraft version | **1.20.1** |
| Loader | **Forge** (latest stable 47.x). NOT NeoForge, NOT Fabric (Sinytra Connector is forbidden unless the team approves a specific case) |
| Java | Java 17 |
| Mod count | **~500 mods** (target 480–520, hard cap 550). Libraries count toward it |
| Custom content | **Our own Java Forge mod** (for weapons, armor, bosses, mobs, dimensions, structures, systems) **plus KubeJS** (recipes, loot, tweaks, gating, integration) |
| Theme | **Bright and adventurous medieval fantasy.** Knights, castles, magic, villages, kingdoms, ruins, temples |
| Dragons | **NO DRAGONS.** No dragon mobs, dragon mounts, dragon bosses, dragon-themed mods. (See §6.4 for edge cases like the vanilla Ender Dragon and the Twilight Forest Hydra) |
| Classes | **Phase A:** Origins (Forge) + Origins: Classes + race origins. **Phase B (later):** our own class system in the custom mod. Both get tested in production and compared |
| Leveling | **Lots of leveling and skilling.** Many skills, a player level, skill trees, perks. Leveling must feel constant and rewarding |
| Difficulty | **HARD. "This modpack should be suffering."** Enemies scale. Bosses punish mistakes. Gear and preparation matter. But it must be *fair* suffering: telegraphed attacks, clear progression, no cheap one-shots from off-screen |
| Multiplayer | Players will mostly host worlds for friends with the **Essential mod** (essential.gg, peer-to-peer world hosting). It must also work in singleplayer and ship a dedicated server pack as a bonus |
| Language | **English only** (but use lang files properly so translations can be added later) |
| Reference pack | Cisco's Fantasy Medieval RPG [Ultimate] (1.19.2 Forge, 301 entries). Study it, never copy it (see §2) |

### 0.2 How to behave

1. **Never guess whether a mod exists for 1.20.1 Forge.** Check CurseForge and/or Modrinth for every single mod: exact version, loader, last update date, open crash issues, license. Record it in `docs/modlist.csv`.
2. **Never claim something works unless you tested it.** "Builds", "boots", "server reaches Done", "tested in-game by a human": say exactly which level of testing happened.
3. **Small steps.** Add mods in batches (max ~25), boot-test after every batch, commit after every green boot.
4. **Write down every decision** in `docs/decisions.md` (date, decision, why, alternatives rejected).
5. **When a choice is the team's to make** (theme, removing a big mod, story, names, anything in §17), ask. Give a recommendation, not a menu.
6. **Quality over count.** 500 mods is the target, but a mod that adds nothing, duplicates another mod, breaks balance or crashes gets cut. Fill the slot with something better.
7. **Originality and law.** Do not copy configs, quests, scripts, textures, models or text from Cisco's pack or any other pack. Respect every mod's license (see §15).

---

## 1. WHAT CISCO'S ULTIMATE DOES (THE BAR TO BEAT)

Cisco's Fantasy Medieval RPG [Ultimate] (CurseForge project 957753, by franciscogolden) is on **1.19.2 Forge**, ~5M downloads, **301 dependencies** (a few are resource packs, data packs and a shader).

### 1.1 Its advertised features

- Revamped combat with animations and a **dodge** (Better Combat + Combat Roll).
- In-depth **skill tree** (Passive Skill Trees) and **origins** (Origins + Origins: Classes + Strictly Origins + Origins: Accessibilities).
- Custom weapons, armor, trinkets, bosses, origins and "divine blessings" (via its own packs *Cisco's Content* and *Cisco's Content [Unbound]*).
- **Enemies scale** the further you explore (Auto Leveling, Majrusz's Progressive Difficulty, Infernal Mobs, Progressive Bosses, Brutal Bosses).
- **Two main magic mods** (Ars Nouveau + Iron's Spells 'n Spellbooks).
- Overhauled overworld, Nether and End generation; **"hundreds" of dungeons and structures**.
- **5 extra dimensions** (Aether + Deep Aether, Twilight Forest, Blue Skies' Everbright and Everdawn, Deeper and Darker's Otherside).
- **200+ quests** (FTB Quests) solo or in a group, plus a **quest shop** that uses coins.
- **Kingdom building and defense** (MineColonies + Stylecolonies + Better With Minecolonies, Raided, It Takes a Pillage, Human Companions).
- Performance mods, shader support (Oculus + Complementary Reimagined), backpacks and storage.

### 1.2 Its full mod list grouped by role (for study)

Use this to understand the *formula*. Every mod here must be re-checked for a 1.20.1 Forge version before we consider it.

- **Combat and animation:** Better Combat, Combat Roll, playerAnimator, Better Third Person, Meet Your Fight, MmmMmmMmmMmm (target dummy).
- **RPG progression and classes:** Passive Skill Trees, Origins (Forge), Origins: Classes, Origins: Accessibilities, Strictly Origins, Game Stages, Item Stages, XP Tome, Iter RPG, Knight Quest [Reforged], Knight Lib.
- **Difficulty and scaling:** Auto Leveling, Majrusz's Progressive Difficulty, AtomicStryker's Infernal Mobs, Progressive Bosses, Brutal Bosses, Bad Mobs, Enemy Expansion.
- **Gear, loot and enchanting:** Apotheosis, Apotheotic Additions, Apothic Curios, ApothSB, Simply Swords, Immersive Armors, MC Story Mode Armors, Upgraded Netherite (+ Items, Ultimerite), Dreadsteel, Relics, Rings of Ascension, Majrusz's Accessories, Majrusz's Enchantments, Dragon Enchants, Enigmatic Legacy, Enigmatic Addons, Curios API, Elytra Slot, Transmog, Celestisynth, Loot Integrations, Lootr, Item Obliterator.
- **Magic:** Ars Nouveau, Ars Elemental, Ars Additions, Too Many Glyphs, Iron's Spells 'n Spellbooks, Forbidden and Arcanus, Eccentric Tome.
- **Mobs and bosses:** Alex's Mobs, Mowzie's Mobs, Mutant Monsters, L_Ender's Cataclysm, Bosses of Mass Destruction, Aquamirae, Undead Unleashed, Sons of Sins, Savage & Ravage, Mythic Mounts, Goblin Traders.
- **Dimensions:** The Aether, Deep Aether, The Twilight Forest, Blue Skies, Deeper and Darker.
- **Worldgen and biomes:** Oh The Biomes You'll Go, TerraBlender, Atmospheric, Ecologics, Whisperwoods, Galosphere, Darker Depths, Bygone Nether, Incendium, End Remastered, Unusual End, End's Phantasm, Endless Biomes, AeroBlender.
- **Structures and dungeons:** When Dungeons Arise (+ Seven Seas), all YUNG's Better X mods, Dungeon Crawl, Dungeons Enhanced, Dungeons Plus, Dungeons and Taverns, Explorify, Repurposed Structures (+ compat datapacks), Towns and Towers, Structory (+ Towers), Stalwart Dungeons, The Lost Castle, Towers of the Wild Modded, Wabi-Sabi Structures, Awesome Dungeon Nether/End editions, Sky Villages, ChoiceTheorem's Overhauled Village, Hopo Better Ruined Portals, Structure Essentials, Gateways to Eternity.
- **Kingdom and NPCs:** MineColonies, Structurize, BlockUI, Domum Ornamentum, Stylecolonies, Better With Minecolonies, Human Companions, Raided, It Takes a Pillage, Easy Villagers, More Villagers, TownTalk, Royal Variations.
- **Food:** Farmer's Delight, Farmer's Respite, Nether's Delight, Alex's Delight, Brewin' And Chewin', Delightful, [Let's Do] Bakery and Vinery, Spice of Life: Apple Pie Edition, Aquaculture 2.
- **Building and decoration:** Quark, Supplementaries, Decorative Blocks, Twigs, Clayworks, Dramatic Doors, Fantasy's Furniture, Medieval Paintings, Immersive Paintings, Comforts, Woodworks.
- **Storage and QoL:** Sophisticated Backpacks, Storage Drawers, Tom's Simple Storage, Iron Chests, Iron Furnaces, Construction Wand, Carry On, Corpse, Waystones, FTB Chunks/Teams/Ultimine, Explorer's Compass, Nature's Compass, Small Ships, Polymorph, JEI, JER, Jade, Xaero's Minimap and World Map, AppleSkin, Mouse Tweaks, Controlling, Legendary Tooltips, Enchantment Descriptions, Traveler's Titles, Advancement Plaques, Better Advancements, FancyMenu.
- **Audio and visuals:** Medieval Music, Biome Music, Oculus, Complementary Shaders Reimagined, STONEBORN dwarven UI resource packs, Legendary Tooltips Eclectic Trove.
- **Performance:** ModernFix, FerriteCore, Rubidium (+ Extras, TexTrue's Options), ImmediatelyFast, Entity Culling, Canary, Saturn, Starlight, Noisium, Chunk Sending, AI Improvements, Clumps, Let Me Despawn, MemoryLeakFix, BadOptimizations, Fast Async World Save, ServerCore, Smooth Boot, Too Fast, Packet Fixer and more.
- **Scripting:** KubeJS, Rhino, CraftTweaker, Paxi, Default Options, Crash Assistant.

### 1.3 Where we beat it (the design targets)

| Area | Cisco's Ultimate | CROWNFALL target |
|---|---|---|
| Mods | 301 | ~500, every one justified |
| Dimensions | 5 | **12+**, of which **5 are our own** plus an endgame raid realm |
| Quests | 200+ | **450+**, with a story, branching class/race chapters, repeatable bounties |
| Bosses | Mod bosses only + Brutal Bosses | Mod bosses **plus 12+ handcrafted custom bosses** with phases, arenas and unique loot |
| Dungeons | "Hundreds" of mod structures | Mod structures **plus 30+ custom themed dungeons** with puzzles, mini-bosses and keys |
| Weapons and armor | Mod gear + its content pack | Mod gear **plus 60+ custom weapons and 20+ custom armor sets** with set bonuses |
| Progression | Loose, power creep (e.g. Upgraded Netherite, Apotheosis stacking) | **Strict tier ladder** with gates, a balance spreadsheet and stat budgets |
| Difficulty | Scaling mods stacked | **One designed scaling formula** (distance + dimension + time + party size + player power) |
| Classes | Origins + Classes | Origins + Classes now, **our own class system** later, A/B tested |
| Stability | Changelogs show mods removed for crashes | Boot tests per batch, crash triage, server tests, long soak tests |
| Multiplayer | Generic | Tuned for **Essential** P2P hosting: host performance budget, party bosses scale with players |

Assume Cisco's common weak spots are performance on mid-range PCs, power creep from stacked gear mods, structure spam and quests that are mostly "get item X". Verify these by reading its CurseForge comments, issue reports and Reddit threads, and write your findings into `docs/research/cisco-analysis.md` before Phase 1.

---

## 2. RESEARCH TASKS (PHASE 0, BEFORE ANY BUILD)

Deliver these files in `docs/research/`:

1. `cisco-analysis.md`: strengths, weaknesses, player complaints, what to keep, what to drop, what to improve. Also look at 3–5 other top adventure packs on 1.20.1 Forge (for example Prominence II, RLCraft Dregora, Dawncraft, Better MC, Medieval MC, Valhelsia: Enhanced Vanilla) only to learn what players love and hate. **No copying.**
2. `mod-availability.md`: for every mod in §1.2 and every candidate in §5, the 1.20.1 Forge status: available / not ported / replaced by X / abandoned / known crash.
3. `combat-system-decision.md`: Better Combat + Combat Roll vs Epic Fight. Compare custom weapon support, animation quality, multiplayer stability, Essential compatibility, boss compatibility. **Recommendation default: Better Combat + Combat Roll**, because custom weapons only need JSON weapon attributes and most weapon mods support it. Decide with evidence.
4. `scaling-mods-decision.md`: which difficulty and scaling mods to use so they **do not stack multiplicatively** into nonsense (see §8).
5. `worldgen-decision.md`: which biome and terrain mods, how structures will be spaced so 70+ structure mods do not spam the world.

---

## 3. REPOSITORY LAYOUT

```
crownfall/
├─ pack/                    # packwiz modpack (git-friendly; exports CurseForge zip + Modrinth .mrpack)
│  ├─ pack.toml
│  ├─ index.toml
│  ├─ mods/*.pw.toml        # one file per mod, pinned file IDs
│  ├─ config/               # all mod configs we change
│  ├─ defaultconfigs/       # per-world server configs (copied into new worlds)
│  ├─ kubejs/               # startup_scripts, server_scripts, client_scripts, assets, data
│  ├─ resourcepacks/        # our own resource pack only (third-party RPs as packwiz refs)
│  ├─ shaderpacks/          # refs only
│  └─ config/ftbquests/     # quest book
├─ custom-mod/              # our Forge 1.20.1 Java mod (ForgeGradle 6, Parchment mappings)
│  ├─ src/main/java/com/crownfall/...
│  ├─ src/main/resources/assets/crownfall/   # models, textures, sounds, lang/en_us.json
│  ├─ src/main/resources/data/crownfall/     # worldgen, dimensions, structures, loot, tags, weapon_attributes
│  └─ src/generated/        # datagen output
├─ server/                  # dedicated server pack build scripts
├─ tools/                   # boot-test scripts, log scanners, balance calculators
├─ docs/
│  ├─ design-bible.md       # the world, lore, tone, art direction
│  ├─ progression.md        # tier ladder, gates, boss order
│  ├─ balance.xlsx or balance/*.csv   # stat budgets (see §9)
│  ├─ modlist.csv           # every mod + metadata (see §5.1)
│  ├─ decisions.md
│  ├─ changelog.md
│  ├─ known-issues.md
│  ├─ research/
│  └─ playtests/            # human playtest reports
└─ README.md
```

Use **packwiz** (or another git-friendly manifest tool if you justify it) so every mod is pinned to an exact file and the pack can be exported to CurseForge format.

---

## 4. PROGRESSION LADDER (THE SPINE OF THE PACK)

Everything (gear, mobs, structures, quests, scaling, dimensions) hangs on this ladder. Each tier has: a material, an armor/weapon power budget, a mob level band, a "gate boss", and a key item that unlocks the next tier. Gates are enforced with **Game Stages / Item Stages / Dimension gating via KubeJS** and our custom mod, not with "please don't".

| Tier | Title | Where | Gate boss (example) | Unlocks |
|---|---|---|---|---|
| T0 | **Peasant** | Spawn area, villages | — | Basic tools, first class choice |
| T1 | **Squire** | Overworld near spawn, early ruins | Custom mini-boss "The Bandit Lord" at a bandit fort | Iron/steel gear, Skill Tree unlock |
| T2 | **Knight** | Overworld dungeons (YUNG's, Dungeons Arise etc.) | Custom "The Fallen Paladin" (cathedral dungeon) | **Twilight Forest**, **custom dim 1** |
| T3 | **Templar** | Twilight Forest, custom dim 1, Overworld mega-dungeons | Twilight progression bosses + custom dim 1 boss | **Nether** (yes, Nether is gated) |
| T4 | **Champion** | Nether (overhauled), custom dim 2 | Mod Nether bosses (e.g. Cataclysm's Ignis) + custom dim 2 boss | **Aether / Deep Aether**, **Blue Skies Everbright** |
| T5 | **Paladin** | Aether, Everbright, Everdawn, custom dim 3 | Aether bosses + Blue Skies bosses + custom dim 3 boss | **Deep Dark / Otherside**, **Undergarden**, custom dim 4 |
| T6 | **Warlord** | Otherside, Undergarden, custom dim 4 | Warden-tier fights, custom dim 4 boss | **The End** |
| T7 | **Crownbearer** | End (overhauled), custom dim 5 | End boss replacement (see §6.4) + custom dim 5 boss | **The Throne Realm** (endgame) |
| T8 | **Legend** | The Throne Realm (raid dimension) | Final boss "The Hollow Emperor" + endless/ascension mode | Ascension levels, cosmetics, titles |

Rules:
- A player at tier N should die to tier N+2 content. A player at tier N+2 should find tier N content easy but not free of risk.
- Each tier has 1 **story boss** (required), 2–4 **optional bosses** (better loot), 3–6 **dungeon types**, and 1 **class/race quest line step**.
- Each tier gives about **6–12 hours** of play for a solo player. Total main story: ~80–120 hours. With optional content: 300+ hours.
- Mod content that does not fit the ladder gets re-tiered (recipe changes, loot table moves, stat changes) or removed.

---

## 5. MOD SELECTION (~500 MODS)

### 5.1 `docs/modlist.csv` columns

`name, curseforge_id, modrinth_id, version, file_id, side (both/client/server), category, tier_relevance, why_included, replaces, conflicts, license, redistributable (Y/N), added_in_batch, boot_tested (Y/N), notes`

### 5.2 Category budget (approximate, adjust with reasons)

| Category | Target count |
|---|---|
| Libraries / APIs (GeckoLib, Curios, Architectury, Balm, Citadel, YUNG's API, Moonlight, etc.) | 75–90 |
| Performance and fixes | 20–30 |
| Worldgen: biomes, terrain, caves | 15–22 |
| Structures and dungeons | 60–75 |
| Dimensions (mods) | 7–10 |
| Mobs (non-boss) | 30–40 |
| Bosses | 20–30 |
| Weapons, armor, gear | 25–35 |
| Accessories, trinkets, loot systems | 15–25 |
| Magic | 10–15 |
| RPG: classes, races, leveling, skills | 12–18 |
| Difficulty and scaling | 6–10 |
| Combat and movement | 8–12 |
| Kingdom, NPCs, villages, colonies | 15–22 |
| Food and farming | 20–25 |
| Building and decoration | 25–30 |
| Storage and QoL | 30–40 |
| UI, HUD, tooltips, maps | 20–25 |
| Audio, ambience, visuals | 15–20 |
| Quests, economy, progression tools | 10–15 |
| Our own (custom mod, resource pack, KubeJS) | 3 |

### 5.3 Candidate mods (verify EVERY one for 1.20.1 Forge; this is a starting pool, not a final list)

**Combat and movement:** Better Combat, Combat Roll, playerAnimator, Better Third Person or Shoulder Surfing Reloaded, Shield Expansion (parry/stamina for shields, check), Meet Your Fight, MmmMmmMmmMmm, Parcool (optional, test balance), Immersive Melodies (fun).

**Weapons, armor, gear (medieval fit, no dragon stuff):** Simply Swords, **Epic Knights: Shields, Armor and Weapons** (perfect medieval fit), Spartan Weaponry (+ Spartan Shields), Immersive Armors, Marium's Soulslike Weaponry (verify content, strip anything dragon), L_Ender's Cataclysm gear, Iron's Spells gear, Knight Quest, Medieval Origins (check), Relics, Artifacts, Enigmatic Legacy (heavy rebalancing needed), Majrusz's Accessories, Rings of Ascension, Apotheosis (affixes, gems, bosses; **central loot system**), Apothic Attributes, Apotheotic Additions, Apothic Curios, Mythic Upgrades (check balance). **Probably cut:** Upgraded Netherite family (power creep; our own endgame gear replaces it), Dreadsteel (check), Tetra (conflicts with Apotheosis affixes and Better Combat; only if justified).

**Magic (two main schools + support):** Ars Nouveau (+ Ars Elemental, Ars Additions, Too Many Glyphs, Ars Creo if fitting), Iron's Spells 'n Spellbooks (+ addons that fit theme, no dragon spells: disable dragon-themed spells via config), Forbidden and Arcanus, Eccentric Tome, Patchouli. Magic must be gated by tier like everything else.

**RPG, classes, races, leveling:** Origins (Forge), Origins: Classes, Medieval Origins / other race packs (Elf, Dwarf, Orc, Human, Halfling, etc.), Origins: Accessibilities (check), Passive Skill Trees, **Project MMO (PMMO)** for many skills that level from actions (swords, archery, magic, mining, farming, smithing, cooking, agility, endurance…), Game Stages, Item Stages, Dimension Stages (or KubeJS gating), Level Up HP-style mods (check), XP Tome, Iter RPG (check), Pufferfish's Skills (Forge 1.20.1 port, check, as an alternative to Passive Skill Trees, pick ONE tree system).

**Difficulty and scaling:** see §8. Candidates: Auto Leveling, Majrusz's Progressive Difficulty, Champions (Unofficial) or Apotheosis elite mobs (pick one elite-affix system), Improved Mobs, Infernal Mobs (only if not using Champions), Progressive Bosses (verify crash history, Cisco's Dragonfyre had crash removals), Brutal Bosses, In Control! (spawn rules), Enhanced AI / smarter mob AI mods (check), PlayerRevive or Hardcore Revival (downed state for multiplayer), Corpse.

**Mobs:** Alex's Mobs (disable any dragon-like mob if present), Mowzie's Mobs, Mutant Monsters, Born in Chaos, Enemy Expansion, Undead Unleashed, Sons of Sins, Savage & Ravage, Friends & Foes, Illager Invasion / Illage & Spillage, It Takes a Pillage, Aquamirae, Rotten Creatures, The Graveyard, Guard Villagers, Goblin Traders, Ribbits, Naturalist, Mythic Mounts (**remove dragon mounts by config or cut the mod**), Kobolds (check), Duckling-style ambient mobs.

**Bosses:** L_Ender's Cataclysm, Bosses of Mass Destruction, Mowzie's Mobs bosses, Aquamirae bosses, Iron's Spells bosses, Born in Chaos bosses, Bosses'Rise (check), Block Factory's Bosses (check), Soulslike Weaponry bosses, Twilight Forest bosses, Aether + Deep Aether bosses, Blue Skies bosses, Deeper and Darker, Brutal Bosses (configured randomized bosses), Gateways to Eternity (wave fights). Each one gets a **tier slot** in `progression.md`.

**Dimensions (mods):** The Aether + Deep Aether (+ Aether Redux if stable), The Twilight Forest, Blue Skies (Everbright + Everdawn), Deeper and Darker (Otherside), The Undergarden, The Bumblezone (bright, fun; optional), Atum 2 / an Egypt-style desert dimension if ported (check), any other bright adventure dimension that fits. No dragon dimensions.

**Worldgen:** pick ONE main biome philosophy (document in `worldgen-decision.md`): e.g. **Terralith + Tectonic** for terrain + **Regions Unexplored** or **Biomes O' Plenty** (not all at once). Plus Nether (Incendium, Bygone Nether or Nether Depths Upgrade), End (Nullscape, End Remastered, Unusual End, Phantasm: choose a compatible set), caves (YUNG's Better Caves port or Cave Biomes/Galosphere/Darker Depths), Ecologics, Atmospheric (if not too many biomes), Whisperwoods, Biome Music.

**Structures and dungeons:** When Dungeons Arise (+ Seven Seas), all YUNG's Better X mods (Dungeons, Mineshafts, Strongholds, Fortresses, Temples, Ocean Monuments, Witch Huts, End Island, Bridges, Extras), Integrated Dungeons and Structures (IDAS) + Integrated API, Dungeons Enhanced, Dungeons Plus, Dungeon Crawl, Dungeons and Taverns, Explorify, Repurposed Structures, Towns and Towers, CTOV (ChoiceTheorem's Overhauled Village), Structory + Towers, Moog's Voyager Structures, Moog's End Structures, Stalwart Dungeons, The Lost Castle, Valhelsia Structures, Mo' Structures, Medieval Buildings / Medieval End Buildings (check), Wabi-Sabi, Sky Villages, Hopo Better Ruined Portals, Awesome Dungeons editions, Kaisyn's/other castle packs (check), Better Archeology (check). Utility: **Sparse Structures** or Structure Essentials (global spacing control), Lootr (instanced loot, essential for multiplayer), Loot Integrations, Explorer's Compass, Nature's Compass.

**Kingdom, NPCs, villages:** MineColonies (+ Structurize, BlockUI, Domum Ornamentum, Stylecolonies, verify Better With Minecolonies), **Villager Recruits** (+ Workers/Siege addons if ported) for armies, Guard Villagers, Easy Villagers, More Villagers, Villager Names / TownTalk, Raided, Human Companions, Lightman's Currency (coins, shops, ATMs).

**Food and farming:** Farmer's Delight + addons (Respite, Nether's Delight, Alex's Delight, Brewin' and Chewin', Delightful, Cultural Delights, Ends Delight), [Let's Do] Vinery, Bakery, Meadow, Brewery (check), Spice of Life (pick one variant; food diversity fits "suffering"), Aquaculture 2, Pam's (only if it fits; avoid ore-dictionary bloat).

**Building and decoration:** Macaw's suite (Doors, Windows, Bridges, Roofs, Fences, Furniture, Lights, Paths, Stairs, Trapdoors), Chipped or Rechiseled (pick one), Supplementaries, Decorative Blocks, Handcrafted, Fantasy's Furniture, Twigs, Quark (configure heavily, turn off overlapping features), Dramatic Doors, Medieval Paintings, Immersive Paintings, Comforts, Woodworks, Clayworks, Create (**OPTIONAL — no tech by default; only as "Create: medieval decoration" if the team asks**).

**Storage and QoL:** Sophisticated Backpacks + Storage, Tom's Simple Storage, Storage Drawers, Iron Chests, Construction Wand, Carry On, Corpse, Waystones (with costs and tier limits), FTB Teams, FTB Chunks (or Open Parties and Claims, pick one), FTB Ultimine (gated by skill?), Polymorph, Mouse Tweaks, Inventory Profiles Next or Inventory Sorter, AppleSkin, Clumps, Controlling, Searchables, Trash Slot/Trashcans, Small Ships, Item Borders, Better Advancements, Default Options.

**UI, maps, tooltips:** JEI, Jade (+ addons), Just Enough Resources, Xaero's Minimap + World Map (or JourneyMap, pick one family), Legendary Tooltips, Enchantment Descriptions, Traveler's Titles, Advancement Plaques, FancyMenu (custom main menu with our art), Catalogue, Configured, Better Ping Display, Overflowing Bars, a boss bar overhaul (check), Damage indicators / Neat (mob levels and HP bars: **very important** for a scaling pack), Item Highlighter, Toast Control.

**Audio and visuals:** Sound Physics Remastered, AmbientSounds, Presence Footsteps, Medieval Music, Biome Music, Falling Leaves, Particle Rain, Visuality, Dynamic Lights (Embeddium-compatible version), Oculus, shader presets (Complementary Reimagined/Unbound, BSL), Fresh Animations-style resource packs (check Forge compatibility via Entity Model Features / Entity Texture Features ports), a medieval UI resource pack (our own or licensed).

**Performance and fixes:** Embeddium (+ Embeddium Extras / Rubidium Extras equivalent), Oculus, ModernFix, FerriteCore, ImmediatelyFast, Entity Culling, Canary, Saturn, Noisium (Forge port), Radon or Starlight equivalent (check which is valid on 1.20.1), Clumps, Let Me Despawn, AI Improvements, Fast Async World Save, Smooth Boot (Reloaded), MemoryLeakFix, BadOptimizations, Packet Fixer, Connectivity, Chunky (pre-generation for servers and hosts), Spark (profiling, dev only or included), Crash Assistant, Not Enough Crashes-equivalent for Forge, Mod Menu-like config screen. **Never** include mods that are known to conflict (e.g. two chunk/light engines).

**Scripting and pack tools:** KubeJS (2001.x for 1.20.1), Rhino, LootJS, KubeJS addons as needed (ProbeJS for dev), CraftTweaker only if a mod requires it, Almost Unified (unify duplicate metals and ores), Item Obliterator (remove items), Polymorph, Paxi or KubeJS data folder for datapacks, Default Options, Gateways to Eternity.

**Multiplayer:** **Essential** (verify 1.20.1 Forge version, verify redistribution/modpack rules on essential.gg and CurseForge), FTB Teams for parties, Lootr, PlayerRevive/Hardcore Revival, Corpse, Simple Voice Chat (optional; check if it works over Essential P2P, otherwise document).

### 5.4 Mods to avoid or cut by default

- **Anything with dragons:** Ice and Fire, Dragon Mounts, Dragon Survival, Dragon Enchants (rename-able? check; otherwise cut), dragon-centric spell addons, Raven's/Dragonfyre-style content. Ender Dragon Revamp texture pack (cut).
- Heavy tech (Mekanism, Thermal, AE2, IE): **out** unless the team asks. Light tech only as decoration.
- Mods that trivialize progression: Upgraded Netherite family, Draconic-style gear, instant teleporters without cost, flight items before T6 (except Elytra gated at T7).
- Duplicates: two map mods, two claim mods, two skill tree mods, two elite-mob systems, two chiseling mods.
- Abandoned mods with open crash bugs.

---

## 6. OUR CUSTOM MOD: `crownfall` (Forge 1.20.1, Java)

### 6.1 Technical stack

- ForgeGradle 6, Parchment mappings, Java 17, Forge 47.x (same version as the pack).
- **GeckoLib 4** for animated mobs, bosses, armor and weapon models (models made in Blockbench with the GeckoLib plugin).
- **Better Combat** weapon attributes JSON (`data/crownfall/weapon_attributes/*.json`) for every custom melee weapon; weapon archetypes mapped to Better Combat presets or custom animations.
- **Curios API** for trinkets (ring, necklace, belt, charm, back slots).
- Forge capabilities / attachments for player data (class, level, blessings, oath, stamina if any).
- Data generation (datagen) for models, blockstates, loot tables, recipes, tags, lang, advancements.
- Datapack-driven worldgen inside the mod: `dimension`, `dimension_type`, `worldgen/noise_settings`, `worldgen/biome`, `worldgen/structure`, `worldgen/structure_set`, `worldgen/template_pool` (jigsaw), `worldgen/processor_list`.
- Networking: SimpleChannel packets; everything must be **server-authoritative** and work in an integrated server (Essential hosting) and a dedicated server.
- Config: Forge config spec (common + server) for every number a balancer might want to tune. Configs must have comments.
- Forge GameTests for core logic (damage formulas, scaling formula, class rules, loot rolls).
- Separate `client` code properly (`@OnlyIn`/`DistExecutor` or proper side split) so the dedicated server never loads client classes.
- Mod ID: `crownfall`. Package: `com.crownfall`. All registry names snake_case.
- Licence for our code and assets: team decides (default: All Rights Reserved for assets, MIT for code; ask).

### 6.2 Custom weapons (60+ in total, staged)

**Weapon families** (each with its own Better Combat moveset, reach, attack speed and identity):

| Family | Identity | Notes |
|---|---|---|
| Longsword | Balanced, combo sweeps | Iconic knight weapon |
| Greatsword / Claymore | Slow, huge arcs, stagger | Two-handed |
| Arming sword + shield | Fast, pairs with shields | One-handed |
| War hammer / Maul | Armor-piercing, stuns | Two-handed |
| Mace / Morning star | Bonus vs armored and undead | One-handed |
| Flail | Ignores part of shield block | One-handed |
| Halberd / Glaive | Long reach, sweeping | Two-handed |
| Spear / Lance | Reach, charge bonus while mounted | Mounted combat matters |
| Rapier / Estoc | Fast thrusts, crit-focused | Light |
| Dagger / Dirk | Very fast, backstab bonus, dual wield | Rogue class |
| Battle axe / Dane axe | Bleed, shield breaker | Two-handed |
| Scythe / War scythe | Sweep, lifesteal (late tiers) | Dark knight flavour |
| Longbow / Recurve | Charged shots, headshot bonus | Ranger |
| Crossbow / Arbalest | Slow, high damage, bolts | Ranger/engineer |
| Throwing weapons | Javelins, axes, knives | Consumable/returning |
| Staff / Tome / Scepter | Spell power for Ars/Iron's | Mage classes |
| Tower shield / Kite shield / Buckler | Block, parry, bash | Shields as real choices |

**Per tier:** each tier has a *material line* (crafted, 4–6 weapons) and *boss/dungeon uniques* (2–4 named weapons with a special ability). Example materials (rename freely):

T1 Squire's Steel → T2 Knightsteel → T3 Wildwood-Bound / Twilight Silver → T4 Emberforged Steel → T5 Sunforged Gold / Skyglass → T6 Abyssal Iron → T7 Crownsteel → T8 Eternium (endgame, upgradeable).

**Named uniques (examples, make 30+):** *Oathkeeper* (longsword, heals allies on kill), *The Bandit Lord's Cleaver*, *Lightbringer* (holy mace, burns undead), *Thornmother's Embrace* (scythe, roots enemies), *Tidebreaker* (halberd from the Drowned King), *Forgefather's Hammer* (sets ground ablaze), *Stormcaller* (spear, chain lightning), *Hollow Crown Blade* (final boss), *Whisper* (dagger, invisibility after backstab).

Rules: abilities on a cooldown shown on the HUD, all numbers in config and in the balance sheet, no weapon outscales the next tier's crafted line by more than ~10%.

### 6.3 Custom armor sets (20+), trinkets (40+)

- **Per tier:** a *light*, *medium* and *heavy* set (heavy = more armor, less speed/dodge; light = dodge, crit, mana).
- **Set bonuses** at 2/4 pieces (e.g. *Knightsteel Bulwark*: +20% shield block, *Ranger's Leathers*: arrows pierce, *Templar Plate*: undead deal 15% less damage).
- **Class sets** (one per class, from class quest lines).
- **Boss sets** (from boss drops + dungeon materials).
- All armor with GeckoLib or proper armor models; visual tiers must look clearly stronger as you progress. Transmog support (Transmog mod) so players can keep looks.
- **Trinkets** via Curios: rings, amulets, belts, charms, banners (back slot), sigils. Many come from dungeons and bosses; some from quests. Ensure Curios slot counts are limited (e.g. 2 rings, 1 necklace, 1 belt, 1 charm, 1 back; more slots are a late progression reward).
- **Divine Blessings / Oaths system** (our twist on "divine blessings"): shrines in the world and in dimensions; complete a shrine's trial (a mini-arena or puzzle) to swear an Oath (e.g. *Oath of the Sun*, *Oath of the Tide*, *Oath of Iron*). One active Oath at a time, each with a perk and a drawback. Oaths level up with use.

### 6.4 Custom bosses (12+)

Every custom boss needs:
- A **GeckoLib model**, unique animations, unique sounds, a **custom boss bar** and an intro title.
- An **arena structure** (spawned with its dungeon, sealed doors during the fight, unsealed on death or wipe).
- **2–3 phases**, telegraphed attacks (wind-up animation + sound + particle ground marker), at least one mechanic beyond "hit it" (adds, pillars to break, shield phases, terrain hazards, positional attacks).
- **Anti-cheese:** cannot be trapped in blocks, leashes back to arena, immune to suffocation/fall/projectile cheese where unfair, breaks player pillars, no damage from outside arena.
- **Multiplayer scaling:** HP and some mechanics scale with the number of players in the arena (formula in config).
- **Loot per player** (each participant gets their own roll; Lootr-style chest or direct drops per player).
- First-kill quest + advancement + title.
- A **wipe reset**: if all players die or leave, the boss resets to full HP after X seconds.

Boss roster (examples, adjust to dimensions in §7):
1. **The Bandit Lord** (T1, Overworld bandit fort): teaches dodging.
2. **The Fallen Paladin** (T2, ruined cathedral): teaches blocking and parrying; holy beams.
3. **The Thornmother** (T3, custom dim 1): roots, vines, summoned treants.
4. **Forgefather** (T4, custom dim 2): giant dwarven war-golem, lava channels, forge hammer slams.
5. **The Drowned King** (T5, custom dim 3): tides flood the arena in phases.
6. **The Storm Paladin** (T5/T6, sky citadel): lightning rods, wind knockback, falling platforms.
7. **The Hollow King** (T6, custom dim 4 necropolis): undead knights, darkness phases.
8. **The Void Sovereign** (T7, End): **replaces the Ender Dragon** (no dragons, see below).
9. **The Siege Warlord** (kingdom invasion boss, any tier, scales).
10. **The Witch-Queen of the Mire** (optional T3/T4).
11. **The Gilded Colossus** (optional T5 sky ruins).
12. **The Hollow Emperor** (T8 final boss, 3 phases, Throne Realm).
+ mini-bosses for dungeons (20+), and **Ascension** variants of every boss for endgame (harder, better loot).

**No-dragon edge cases (ask the team, give your recommendation):**
- **Vanilla Ender Dragon:** default plan: prevent the dragon from spawning (custom mod, End fight replaced by **The Void Sovereign**), keep the End gateway/exit portal working through the new fight.
- **Twilight Forest Hydra** (dragon-like multi-headed serpent): options: keep it (it's a hydra, not a dragon), retexture it, or skip it in progression. Recommend asking.
- Any mod mob, weapon, spell or item that is a dragon or named "dragon": disable via config, Item Obliterator, or cut the mod.

### 6.5 Custom mobs (20+)

Bandits (archer, brute, rogue, captain), cultists, undead knights, hollow squires, wild elves (hostile faction), dwarven automatons, tide-wraiths, sky harpies, mire hags, thornlings, bog trolls, siege engines (ram, ballista crew) for kingdom invasions, plus **elite variants** per dimension. Each mob: level band, loot table, spawn rules (In Control!/biome modifiers), and its own sounds.

### 6.6 Custom dungeons and structures (30+)

Build NBT structures in a creative world (team builders) or programmatically, use **jigsaw** for variety. Each dungeon type:
- Theme matching its dimension/biome, **3–5 size variants** using jigsaw pools.
- Entrance, puzzle rooms (levers, pressure plates, key-and-lock, lava/water timing, hidden walls), trap rooms, mob rooms with spawners that turn off when the dungeon is cleared, a mini-boss, a final room with a boss or treasure.
- **Dungeon keys** (from mini-bosses or quests) open the boss room.
- **Lootr** chests, tiered loot tables (see §10).
- Map/compass support (Explorer's Compass tags, our own "Dungeon Atlas" maps sold by cartographers).
- Spacing in `structure_set` so they do not overlap other mods' structures.

Overworld examples: Bandit Forts, Ruined Cathedrals, Knight Order Keeps, Sunken Crypts, Watchtower chains, Goblin Warrens, Mire Witch Huts, Siege Camps, Collapsed Mines of the Dwarves, Shrines (Oath trials).

### 6.7 Systems in the custom mod

- **Scaling engine** (see §8): central mob level computation used by all mobs (custom and modded) via entity join events; levels shown on nameplates/HP bars.
- **Player level + class system (Phase B):** our own classes (Knight, Paladin, Ranger, Berserker, Rogue, Battlemage, Cleric, Warden, Spellblade, Lancer…) with skill trees, active abilities on hotkeys, resources (stamina/fury/mana via Iron's/Ars integration). Build behind a config toggle so the pack can run **Origins mode** or **Crownfall classes mode** for A/B testing.
- **Kingdom Siege events:** when your colony/kingdom (MineColonies or a claim with a "Banner of the Realm" block) reaches certain size, invasions arrive: waves of bandits/illagers/custom siege units, siege engines, a warlord boss. Rewards scale with kingdom level. Configurable frequency.
- **Bounty Board block** in villages: daily/weekly bounties (kill X elite, clear dungeon Y, deliver items), paying coins and reputation. Integrated with FTB Quests where possible.
- **Reputation/factions** (optional, Phase 2 of mod): Crown, Elves, Dwarves, Church of the Sun, Bandits. Affects prices and quests.
- **Dungeon Atlas:** item that reveals a nearby dungeon of the selected tier.
- **Waystone tier rules:** teleport costs scale with distance and tier; no teleporting out of active boss arenas.
- Hooks for KubeJS (custom events) so pack devs can tune without recompiling.

---

## 7. CUSTOM DIMENSIONS (5 + ENDGAME)

All bright, adventurous and readable, but dangerous. Each dimension has: custom biomes (3–6), custom blocks and materials, ambient sound/music, custom mobs, 4–8 structure types, at least 2 bosses (1 required), unique resources for its tier gear, and a **portal or entry ritual** gated by the previous tier's key item.

| # | Name (working) | Tier | Theme | Highlights |
|---|---|---|---|---|
| 1 | **The Verdant Reach** | T3 | Colossal ancient forest, giant trees, elven treetop ruins, glowing glades | Canopy villages, root-tunnel dungeons, Thornmother; wood-based gear (Wildwood-Bound) |
| 2 | **The Emberforge Highlands** | T4 | Volcanic dwarven mountain kingdom, forges, rivers of lava, basalt cities | Dwarven automaton enemies, rail-cart dungeons, Forgefather; Emberforged Steel |
| 3 | **The Sunken Kingdom** | T5 | Drowned medieval kingdom under a bright shallow sea, coral cathedrals, air-pocket halls | Water breathing progression, tide mechanics, Drowned King; Tidebreaker gear |
| 4 | **The Hollow Necropolis** | T6 | Underground realm of dead kings, catacombs, glowing crypt-lights (still colourful, not pitch black) | Undead knight legions, crypt puzzles, Hollow King; Abyssal Iron |
| 5 | **The Shattered Sky** | T6/T7 | Floating ruins of a fallen sky empire, wind currents, broken bridges (different from the Aether: ruined empire, storms) | Glider/wind travel, Storm Paladin, Gilded Colossus; Skyglass |
| E | **The Throne Realm** | T8 | Endgame raid realm: a fortress-city of the Hollow Emperor, reached via a portal assembled from all 5 dimension relics | Wave gauntlets (Gateways-style), elite champions, Hollow Emperor, **Ascension mode** (endless scaling floors with leaderboards) |

Plus mod dimensions: Aether (+Deep Aether), Twilight Forest, Blue Skies Everbright + Everdawn, Deeper and Darker's Otherside, Undergarden, optionally Bumblezone and others → **12+ dimensions total** vs Cisco's 5.

Technical notes for dimensions:
- Use datapack-driven `noise_settings` and biome sources (multi-noise) in the custom mod; custom features via `ConfiguredFeature`/`PlacedFeature`.
- Fixed `dimension_type` per dimension (light, ceiling, sky colour, fog via client effects).
- Make sure Chunky pregeneration and performance mods work with them.
- Respawn rules: dying in a dimension sends you to your Overworld spawn unless a respawn anchor-equivalent is placed (tier-gated item).
- Test with Oculus shaders (sky and fog rendering).

---

## 8. DIFFICULTY AND ENEMY SCALING ("SUFFERING, BUT FAIR")

### 8.1 Philosophy

- The world gets harder **with distance from spawn, with dimension tier, with time played, and with party size**.
- The player gets stronger **through levels, skills, gear, enchants/affixes, classes and Oaths**.
- Players should always feel slightly under-powered for the next step, then strong after grinding a bit. That is the loop.
- Deaths should teach something. No unavoidable one-shots below T6. Bosses telegraph.

### 8.2 One scaling formula (implement in the custom mod or via a single scaling mod, not five stacked)

```
mobLevel = base(dimensionTier)
         + distanceFactor * (distanceFromSpawn / 1000 blocks)   [overworld only, capped per tier]
         + timeFactor * (worldDaysElapsed / 10)                 [capped]
         + random(-2, +3)
         + eliteBonus (if elite)
mobHP     = baseHP     * (1 + hpPerLevel     * mobLevel) * partyMultiplier
mobDamage = baseDamage * (1 + damagePerLevel * mobLevel)
mobArmor  = baseArmor  + armorPerLevel * mobLevel
partyMultiplier = 1 + 0.35 * (playersNearby - 1)   [for bosses/elites]
```

- All factors in config. Document final values in `balance/scaling.csv`.
- If an existing mod (Auto Leveling, Majrusz Progressive Difficulty) already does part of this, either **use it as the engine and disable ours**, or **use ours and disable theirs**. Never both on the same stat.
- **Elite affixes:** ONE system (Apotheosis elites or Champions). Affix list themed (e.g. *Molten*, *Warded*, *Vampiric*, *Swift*, *Reinforced*). Elite chance scales with level.
- **Infernal/random bosses:** Brutal Bosses configured with themed named bosses per biome/dimension.
- **Smarter mobs:** Improved Mobs-style behaviours (break weak blocks, use items) limited and tested so they don't grief bases constantly.
- **Spawn rules** (In Control!): no Overworld T5 mobs at spawn, safe-ish starting radius, nights are dangerous.

### 8.3 Suffering levers (use most, configurable)

- Keep Inventory OFF; **Corpse** keeps items in a grave; partial XP loss on death.
- **PlayerRevive/Hardcore Revival**: downed state in multiplayer so allies can revive you.
- Natural regen slowed; food diversity (Spice of Life) matters; healing via food, potions, Cleric class, regen trinkets.
- Durability matters; repair costs scale.
- Armor penetration on late mobs so pure tanking fails.
- Optional "Nightmare" config preset (§13): stronger formula factors, permadeath option.
- **Do NOT** add thirst/temperature by default (too much friction). Offer as an optional preset (Tough As Nails / Cold Sweat) if the team wants even more suffering.

### 8.4 Player power budget (must match §9)

Write a table per tier: expected player HP, armor, toughness, weapon DPS, spell power, healing per second; expected mob HP/damage at that tier; target **time-to-kill** (normal mob 3–6 hits, elite 10–20, mini-boss 45–90 s, boss 3–6 min solo) and **time-to-die** (normal mob 8–12 hits, elite 4–6, boss 2–4 hits from big attacks).

---

## 9. BALANCE SHEET (MANDATORY)

`docs/balance/` holds CSVs (or one spreadsheet):
- `weapons.csv`: every weapon in the pack (mod + custom): tier, damage, speed, DPS, reach, special, source.
- `armor.csv`: every armor piece: tier, armor, toughness, knockback resist, set bonus.
- `trinkets.csv`, `spells.csv` (relevant spell damage at each tier), `bosses.csv` (HP, damage, tier, loot), `mobs.csv` (base stats + level band), `scaling.csv`, `loot_tiers.csv`.

**Rules:**
- Any modded item more than **+15%** above its tier budget gets nerfed (attributes via KubeJS/config), re-tiered (recipe/loot gating) or removed (Item Obliterator).
- AttributeFix to raise caps, but set sensible maxima.
- Apotheosis affix levels scale by tier (gate higher rarities behind tiers / dimensions).
- Enchantment caps: decide max levels; Apotheosis enchanting table tiers map to our tiers.
- Re-run the balance sheet after each new mod batch. Write a short `balance-report.md` after each phase.

---

## 10. LOOT SYSTEM

- **Loot tiers** L0 (junk) … L8 (legendary/mythic) aligned to progression tiers.
- **LootJS / KubeJS** to rewrite loot tables across ALL structure mods: no T6 items in a T1 dungeon chest. Every modded structure chest gets classified (`docs/balance/loot_tiers.csv`).
- **Lootr** so each player gets their own chest loot (multiplayer fairness).
- **Treasure tables:** coins, tier materials, Apotheosis gems/affixed gear, trinkets, Oath tokens, recipe scrolls, cosmetics.
- **Boss loot:** guaranteed unique-material drop + chance at named unique + coins + skill points tome.
- **Bad-luck protection:** bosses track kills per player; guaranteed unique after N kills (config).
- **No loot inflation:** remove/reduce vanilla diamonds/netherite from early structure chests; netherite and our late materials only from their tier.

---

## 11. CLASSES, RACES, LEVELING AND SKILLS

### 11.1 Phase A (ship first): Origins mode

- **Races** (Origins layer 1): Human (versatile), Elf (agile, archery, weak armor), Dwarf (mining, smithing, slow), Orc/Half-Orc (strength, hunger), Halfling (luck, small), Merfolk/Triton (water), Celestial-touched (holy, weak to dark), plus 2–4 more. **No dragon races.** Use existing Origins packs where they fit + our own datapack origins in KubeJS/data.
- **Classes** (Origins: Classes layer 2 or our datapack): Knight, Paladin, Ranger, Berserker, Rogue, Battlemage, Cleric, Warden (tank), Lancer (mounted), Spellblade.
- Each race/class: 2–3 perks, 1 drawback, balanced in a matrix (`docs/balance/classes.csv`).

### 11.2 Phase B (later): Crownfall class system

- Our own classes with **skill trees** (30–60 nodes each), **active abilities** (3–5 per class, hotkeys, cooldowns), **class mastery levels**, **subclass at T5** (e.g. Knight → Templar or Blackguard).
- Config toggle to switch modes; build telemetry-free comparison: playtesters fill a form after each mode (`docs/playtests/ab-classes.md`).

### 11.3 Leveling ("let us level up a lot")

- **Player Level** 1–100 (+ Ascension levels after 100), from killing, exploring, questing, crafting. Shown on HUD.
- **Skills** via Project MMO (or our system): Swordsmanship, Heavy Weapons, Archery, Magic schools, Defense, Agility, Mining, Smithing, Cooking, Farming, Fishing, Building, Taming, Alchemy, Leadership (kingdom). Each 1–100 (or more).
- **Requirements:** items/gear require player level and/or skill level (PMMO requirements or Item Stages). This links leveling to gear.
- **Skill points** from level-ups → Passive Skill Trees (or our trees). Big keystone nodes at levels 25/50/75/100.
- Leveling curve: fast early (level 10 in the first 2 hours), slows later; documented in `balance/leveling.csv`.
- XP from bosses and dungeon completion is large and shared with the party.

---

## 12. QUESTS (FTB QUESTS, 450+), STORY AND ECONOMY

### 12.1 Story (bright, adventurous)

Working premise: *The Crown of the realm was shattered by the Hollow Emperor. Its five shards fled into five realms (our five custom dimensions). The kingdom is in ruins, its knights scattered. You start as a peasant, rise through Squire, Knight and beyond, gather allies, rebuild your own kingdom, recover the five shards and storm the Throne Realm.*

Write the full story outline in `docs/design-bible.md` first and get team approval. Keep it light, heroic and readable; lore is delivered through quest text, Patchouli "Chronicle of the Realm" book, NPC notes in dungeons and boss intro lines.

### 12.2 Quest book structure

| Chapter group | Content | Count (approx.) |
|---|---|---|
| **Main Story: The Shattered Crown** | One chapter per tier T0–T8, gated, narrative | 90 |
| **Dimension chapters** | One per dimension (12+): exploration, bosses, structures, materials | 120 |
| **Boss Bounties** | Every boss (mod + custom): kill, then Ascension kill | 50 |
| **Dungeon Delving** | Every major dungeon type, "clear and loot" quests | 50 |
| **Race and Class lines** | Per race and per class: perks, class armor set, class weapon | 50 |
| **Skills and Professions** | Cooking, smithing, farming, fishing, alchemy, building milestones | 40 |
| **Kingdom** | MineColonies/recruits milestones, siege defense, banners | 30 |
| **Magic** | Ars Nouveau and Iron's Spells paths, tier-gated | 25 |
| **Collections and Tomes** | Bestiary (kill each mob type), trinket collection, Oath trials | 30 |
| **Repeatable Bounties** | Daily/weekly style repeatables (kill elites, clear dungeons, deliver goods) | 20+ |

Quest rules:
- **Few "get item X" quests.** Prefer: kill/visit/structure discovered/advancement/stage/custom task (KubeJS custom tasks).
- Every quest has 1–3 lines of flavour text, a clear goal, and a reward that fits its effort.
- Rewards: coins, loot crates (tiered reward tables), XP, skill points, materials; **never** rewards that skip a tier.
- Party support: FTB Teams shared progress, toggleable.
- Quest icons and chapter art consistent; use custom item icons from our resource pack.

### 12.3 Economy and quest shop

- **Currency:** Lightman's Currency coins (or our own coin items): Copper → Silver → Gold → Crown coins.
- **Sources:** quests, bounties, selling loot to traders, boss drops.
- **Sinks:** quest shop (FTB Quests "shop" chapter or Lightman's traders): loot crates, cosmetics, rare materials **with limits**, waystone costs, repairs, kingdom upgrades, respec scrolls, Oath changes.
- Price table in `balance/economy.csv`. No infinite money loops (check every sell-able item).

---

## 13. DIFFICULTY PRESETS

Ship with config presets (KubeJS + config folders switchable by a menu or a documented swap):
- **Adventurer** (still hard): for friend groups learning the pack.
- **Crownfall** (default, "suffering"): the intended experience.
- **Nightmare**: stronger scaling, fewer resources, permadeath optional.

Preset choice is stored per world (defaultconfigs) and shown on the title screen/quest book.

---

## 14. MULTIPLAYER WITH ESSENTIAL (AND SERVERS)

- **Essential mod**: confirm the 1.20.1 Forge version, include it if the license/terms allow modpack inclusion, otherwise document how players install it. Test: host world with 2, 4 and 6 players over Essential; record TPS on the host, RAM, ping problems.
- Host performance budget: the host runs client + integrated server, so: recommend **10–12 GB RAM allocation**, simulation distance 6–8, view distance 10–12, Chunky pregen of 3000–5000 block radius before inviting friends (document this in the README).
- Everything server-authoritative and multiplayer-safe: Lootr, per-player boss loot, party scaling, shared quests via FTB Teams, PlayerRevive.
- Test Essential's emotes/cosmetics with playerAnimator/Better Combat (animation conflicts) and with FancyMenu/main menu.
- **Dedicated server pack:** client-only mods removed (mark `side` in packwiz), start scripts for Windows/Linux, recommended JVM args (Aikar-style flags adapted for Java 17), `server.properties` defaults, ServerCore-like optimisations if valid on 1.20.1.

---

## 15. LICENSES, ORIGINALITY AND DISTRIBUTION

- Distribute on **CurseForge** (default) and optionally Modrinth. Only reference mods allowed by each platform's rules; non-platform mods require explicit author permission (keep the permission text in `docs/permissions/`).
- Respect "All Rights Reserved" mods: link, don't rehost.
- **Do not reuse** Cisco's Content, Cisco's configs, quests, menus, art or names. Do not call the pack anything with "Cisco". Our pack can state it was *inspired by* the genre, nothing more.
- All custom textures, models, sounds and music are original (made by the team or properly licensed). Keep a credits file `docs/credits.md`.
- No copyrighted characters, logos or names from other games/films.

---

## 16. PERFORMANCE AND STABILITY TARGETS

| Metric | Target (mid-range PC: 6-core CPU, 16 GB RAM, GTX 1660/RX 6600-class GPU) |
|---|---|
| Launch to main menu | < 3 min (ideally < 2) |
| World creation | < 2 min |
| FPS (no shaders, 12 chunks) | 60+ in the Overworld, 45+ in dense dimensions |
| FPS (shaders, low preset) | 40+ |
| Integrated server TPS (Essential host, 4 players) | 19–20 stable, MSPT < 40 |
| RAM | runs in 8 GB allocation, recommended 10–12 GB |
| Crashes | zero known crash on boot; zero known crash in 10 h soak test |

**Testing tools** (put in `tools/`):
- `boot-test`: starts a dedicated server with the pack headless, waits for `Done (`, scans `latest.log` for `ERROR`, missing registry entries, mixin failures, duplicate mod IDs; fails the run if found.
- Client boot test where possible (headless client via automation is hard; at least launch via a launcher CLI and scan logs).
- Spark profiler reports after each phase (`docs/perf/`).
- `log-scan`: lists all `WARN/ERROR` grouped by mod, so noise can be fixed or silenced.
- Structure test world: a seed and a teleport tour list to check structures spawn correctly and are not overlapping.

---

## 17. QUESTIONS TO ASK THE TEAM AT THE START (one message, with your recommendation for each)

1. Final pack name and logo direction (current working title CROWNFALL).
2. Vanilla Ender Dragon: replace with The Void Sovereign? (recommend yes).
3. Twilight Forest Hydra: keep, retexture, or skip? (recommend keep and call it a hydra/serpent, ask).
4. Combat: Better Combat + Combat Roll (recommended) or Epic Fight?
5. Leveling: Project MMO + Passive Skill Trees (recommended) or Pufferfish's Skills?
6. Kingdom: MineColonies + Villager Recruits (recommended) or recruits only (lighter)?
7. Optional survival mechanics (thirst/temperature) for Nightmare preset only?
8. Who on the team builds structures (NBT), who models in Blockbench, who textures? The agent writes code, data, scripts and quests; art may need humans or licensed packs.
9. Distribution: CurseForge only, or also Modrinth?
10. Licence for our custom mod code and assets.
11. Story tone check: approve the "Shattered Crown" premise or replace it.
12. Release target: closed alpha for friends first? (recommend yes).

---

## 18. PHASED ROADMAP WITH DEFINITIONS OF DONE

**Phase 0 — Research and design (no mods installed yet)**
- Deliver §2 research files, `design-bible.md`, `progression.md`, empty balance sheet templates, §17 questions answered.
- DoD: the team signs off the design bible and the tier ladder.

**Phase 1 — Skeleton pack (~150 mods)**
- Libraries, performance, core RPG (Origins, classes, skill tree, PMMO), combat, JEI/Jade/maps, Lootr, FTB suite, KubeJS, Essential.
- DoD: dedicated server boots clean, client boots < 3 min, 2-player Essential session tested by humans, git tag `v0.1`.

**Phase 2 — World and content mods (to ~400 mods), in batches of ≤25**
- Worldgen, structures (with spacing), dimensions, mobs, bosses, gear, magic, kingdom, food, building.
- After each batch: boot test, log scan, commit, update `modlist.csv`.
- DoD: all mod dimensions reachable, structure tour passes, no crash in a 2 h soak test, `v0.2`.

**Phase 3 — Custom mod MVP**
- Build system, datagen, one material line (T1 Squire's Steel: 6 weapons + 1 armor set), Bandit Lord boss + Bandit Fort dungeon, scaling engine v1, HUD for mob levels.
- DoD: GameTests pass, boss fight playtested by 2+ humans in Essential multiplayer, `v0.3`.

**Phase 4 — Gating, loot and balance pass 1**
- Game Stages/Item Stages/dimension gates, loot table rewrite for every structure mod, balance sheet filled for all gear, nerfs/removals applied.
- DoD: no item above budget; a fresh world cannot reach T3 items before beating the T2 gate boss (tested), `v0.4`.

**Phase 5 — Custom dimensions 1–2 + bosses**
- Verdant Reach and Emberforge Highlands with structures, mobs, bosses, materials, gear lines.
- DoD: both dimensions playable start to boss, performance within targets, `v0.5`.

**Phase 6 — Quests (first 250) + economy**
- Main story T0–T5, dimension chapters so far, bounties, shop.
- DoD: a new player can follow the quest book from spawn to T5 without outside help (human playtest), `v0.6`.

**Phase 7 — Dimensions 3–5, Throne Realm, final boss, remaining custom gear**
- DoD: full progression playable to the Hollow Emperor, `v0.8`.

**Phase 8 — Quests to 450+, class lines, collections, Patchouli Chronicle**
- DoD: every chapter reachable, no broken quest tasks (scripted check), `v0.9`.

**Phase 9 — Phase B class system (A/B test vs Origins)**
- DoD: both modes playable, playtest comparison written, team decides default.

**Phase 10 — Polish and release**
- Main menu (FancyMenu), loading screen, resource pack polish, shader presets, README, server pack, changelog, CurseForge page text and screenshots, 10 h soak test, final balance report.
- DoD: `v1.0` released to friends (closed), then public when the team says so.

---

## 19. WORKING LOOP AND REPORTING

For every work session:
1. Read `docs/decisions.md`, `docs/changelog.md` and `docs/known-issues.md` first.
2. Pick the next task from the current phase.
3. Do it in small commits with clear messages.
4. Test at the right level (build → boot → server → human playtest needed?).
5. Update docs (modlist, balance, changelog, known issues).
6. Report to the team in this format:

```
## Session report — <date>
Phase: <n> — <name>
Done:
- ...
Tested: <build/boot/server/needs human playtest> — results
Problems found: ...
Decisions needed from the team: (each with my recommendation)
Next: ...
```

**Crash triage protocol:** read the full crash report and `latest.log`, identify the mod from the stack trace and mixin errors, check the mod's issue tracker, try: update → config fix → remove conflicting partner → replace → remove. Write the outcome in `known-issues.md`.

---

## 20. QUALITY BAR (CHECK BEFORE CALLING ANYTHING DONE)

- [ ] Every mod in `modlist.csv` with reason, version, side, license, boot-tested.
- [ ] No dragons anywhere (search registries for "dragon"; check mob lists, items, spells, structures, advancements, quest text).
- [ ] Every item fits a tier and the balance budget.
- [ ] Every structure's loot is tiered; Lootr on all chests.
- [ ] Every boss has a tier, loot table, quest, multiplayer scaling and reset.
- [ ] Mob levels visible; scaling formula documented; no stacked scaling.
- [ ] Classes/races balanced in the matrix; both class modes toggleable (after Phase 9).
- [ ] 450+ quests, story complete, no broken tasks, rewards fit effort.
- [ ] Performance targets met; Essential multiplayer tested with 4+ players.
- [ ] Dedicated server pack boots clean.
- [ ] Credits, permissions, licences complete.
- [ ] The pack is **more fun, more varied, harder and more stable than Cisco's Ultimate**, and the playtesters agree.

---

**Start now with Phase 0.** First message to the team: a short plan for Phase 0 plus the §17 questions with your recommendation for each. Do not install any mod before the design bible and tier ladder are approved.

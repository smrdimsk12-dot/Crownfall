# Crownfall — Progression Ladder

> Status: **v1.0, approved by marko on 2026-12-01.**
> This is the spine of the pack (spec §4). Gear, mobs, structures, quests, scaling and dimensions all hang on it.
> Mod bosses below are slotted provisionally. Each mod's 1.20.1 Forge status is in `research/mod-availability.md`; anything not available gets its slot reassigned.

---

## 1. The ladder at a glance

| Tier | Title | Player level | Mob level band | Material *(working)* | Story (gate) boss | Key item → unlocks |
|---|---|---|---|---|---|---|
| T0 | **Peasant** | 1–5 | 1–5 | Wood, stone, copper, leather | — | — |
| T1 | **Squire** | 5–15 | 4–14 | Iron → **Squire's Steel** | **The Bandit Lord** (Bandit Fort) | *Squire's Spurs* → steel gear, Passive Skill Tree unlock, Waystones |
| T2 | **Knight** | 15–25 | 12–24 | **Knightsteel** | **The Fallen Paladin** (Ruined Cathedral) | *Knight's Seal* → Twilight Forest, Verdant Reach |
| T3 | **Templar** | 25–38 | 22–36 | Twilight Silver / **Wildwood-Bound**, diamond | TF progression bosses (to the Hydra/Knight Phantoms) + **The Thornmother** | *Shard of Wood* → Nether |
| T4 | **Champion** | 38–50 | 34–48 | **Emberforged Steel**, netherite scrap | Cataclysm's **Ignis** + **Forgefather** | *Shard of Fire* → Aether, Deep Aether, Everbright |
| T5 | **Paladin** | 50–62 | 46–60 | **Sunforged Gold / Skyglass**, netherite | Aether bosses, Blue Skies bosses + **The Drowned King** | *Shard of Water* → Deep Dark/Otherside, Undergarden, Necropolis, Everdawn |
| T6 | **Warlord** | 62–75 | 58–72 | **Abyssal Iron** | Warden-tier fights + **The Hollow King**, **The Storm Paladin** | *Shard of Stone* → The End, Shattered Sky (deep) |
| T7 | **Crownbearer** | 75–90 | 70–86 | **Crownsteel** | **The Ender Dragon** (vanilla, stats set to T7) | *Shard of Sky* + *Heart of the End* (from the dragon egg) → Throne Gate |
| T8 | **Legend** | 90–100 (+Ascension) | 84–100+ | **Eternium** (upgradeable) | **The Hollow Emperor** | Ascension levels, cosmetics, titles |

### Ladder rules (spec §4)

- A player at tier N **dies to tier N+2** content. A player at tier N+2 finds tier N easy but not risk-free.
- Each tier: 1 story boss (required), 2–4 optional bosses, 3–6 dungeon types, 1 class/race quest line step.
- Each tier: **6–12 hours** solo. Main story ~80–120 h. Everything ~300+ h.
- Content that does not fit is re-tiered (recipes, loot tables, stats) or removed.

---

## 2. How gates are enforced

No gate relies on "please don't". Every gate uses one or more of:

| Mechanism | What it gates | Tool |
|---|---|---|
| **Game Stages** | Player has reached tier N (`crownfall:tier_n`) | Granted by the gate boss kill / key item use (custom mod or KubeJS) |
| **Item gating** | Higher-tier items can't be crafted, equipped or used | KubeJS recipe gating + PMMO requirements (+ Item Stages if available on 1.20.1) |
| **Dimension gating** | Portals refuse travel without the stage | KubeJS `EntityTravelToDimension` cancel / custom mod; portal frames need key item |
| **Loot gating** | No tier N+1 materials in tier N chests | LootJS rewrite per structure (see `balance/loot_tiers.csv`) |
| **Mob gating** | No T5 mobs near spawn | In Control! spawn rules + scaling formula base per dimension |
| **Skill gating** | Weapon/armor requires skill level | Project MMO requirements |
| **Enchant gating** | Apotheosis table tiers and affix rarities map to our tiers | Apotheosis config + KubeJS |

**Dimension unlock order (the 12+ dimensions):**

```
Overworld (T0–T2)
 ├─ T2 → Twilight Forest ─┐
 └─ T2 → Verdant Reach ───┴─ T3 → Nether
                                 └─ T4 → Emberforge Highlands
                                          └─ T4 → Aether + Deep Aether, Blue Skies Everbright
                                                   └─ T5 → Sunken Kingdom, Everdawn
                                                            └─ T5 → Otherside (Deeper & Darker), Undergarden, Hollow Necropolis
                                                                     └─ T6 → Shattered Sky
                                                                              └─ T6 → The End
                                                                                       └─ T7 → Throne Realm
Optional, side branch: Bumblezone (T3+, if included)
```

---

## 3. Tier-by-tier detail

### T0 — Peasant (spawn, villages)
- **Goal:** survive the first nights, pick race + class, meet Ser Aldric.
- **Mob band:** 1–5. Vanilla mobs + light mod mobs. Safe-ish spawn radius (~500 blocks) via In Control!.
- **Dungeons:** small ruins, abandoned camps, vanilla-plus village structures.
- **Unlocks:** basic tools, first class choice, kingdom camp (Banner of the Realm).
- **Quests:** Prologue chapter (~10 main quests), tutorial for dodge, skills, quest book.

### T1 — Squire (Overworld near spawn, early ruins)
- **Story boss:** **The Bandit Lord** (Bandit Fort). Teaches dodging.
- **Optional bosses (provisional):** Mowzie's Ferrous Wroughtnaut, a Brutal Bosses themed "Bandit Captain", Goblin King-style mini-boss from our Goblin Warrens.
- **Dungeons (3–6):** Bandit Forts, Watchtower chains, Goblin Warrens, YUNG's Better Dungeons/Mineshafts, small Dungeons and Taverns sites.
- **Gear:** Squire's Steel line (light/medium/heavy set; longsword, arming sword, mace, spear, dagger, shortbow).
- **Unlocks:** Passive Skill Tree, Waystones (with costs), first Curios ring slot.

### T2 — Knight (Overworld dungeons)
- **Story boss:** **The Fallen Paladin** (Ruined Cathedral). Teaches blocking and parrying.
- **Optional bosses:** Mowzie's Frostmaw, Cataclysm's Netherite Monstrosity is **not** here (T4); Aquamirae's Captain Cornelia (ocean), Born in Chaos mini-bosses, Knight Order Keep champion.
- **Dungeons:** When Dungeons Arise (small/medium), YUNG's Strongholds, Dungeons Enhanced, Knight Order Keeps, Sunken Crypts, Mire Witch Huts.
- **Gear:** Knightsteel line; Apotheosis affix rarity up to *Uncommon*.
- **Unlocks:** Twilight Forest portal (needs *Knight's Seal*), Verdant Reach entry ritual.

### T3 — Templar (Twilight Forest, Verdant Reach, Overworld mega-dungeons)
- **Story boss:** **The Thornmother** (Verdant Reach) + TF progression to the Hydra.
- **Optional bosses:** TF Naga, Lich, Minoshroom, Hydra, Knight Phantoms; **The Witch-Queen of the Mire**; Mowzie's Barako; Bosses of Mass Destruction's Night Lich (TBD if ported).
- **Dungeons:** TF structures, Verdant Reach root-tunnels and canopy ruins, When Dungeons Arise large, IDAS, mega-dungeons.
- **Gear:** Twilight Silver / Wildwood-Bound; diamond allowed from T3; Ars Nouveau and Iron's Spells tier 2 spells.
- **Unlocks:** Nether.

### T4 — Champion (Nether, Emberforge Highlands)
- **Story boss:** **Forgefather**, plus Cataclysm's **Ignis**.
- **Optional bosses:** Wither (vanilla, buffed), Cataclysm Netherite Monstrosity, YUNG's/Bygone Nether fortress champions, BOMD Obsidilith (if ported).
- **Dungeons:** Emberforge rail-cart dungeons, basalt cities, Nether fortress overhauls, Incendium-style castles.
- **Gear:** Emberforged Steel; netherite scrap allowed, netherite ingots locked to T5.
- **Unlocks:** Aether + Deep Aether, Blue Skies Everbright.

### T5 — Paladin (Aether, Everbright, Everdawn, Sunken Kingdom)
- **Story boss:** **The Drowned King**.
- **Optional bosses:** Aether Slider, Valkyrie Queen, Sun Spirit; Deep Aether bosses; Blue Skies Summoner/Alchemist/Starlit Crusher/Arachnarch; **The Gilded Colossus**; Cataclysm Leviathan (sea, if fits).
- **Dungeons:** Aether dungeons, Blue Skies dungeons, coral cathedrals, air-pocket halls.
- **Gear:** Sunforged Gold / Skyglass; netherite ingots unlocked; Apotheosis *Epic*.
- **Unlocks:** Otherside, Undergarden, Hollow Necropolis, Everdawn.

### T6 — Warlord (Otherside, Undergarden, Necropolis, Shattered Sky)
- **Story boss:** **The Hollow King** (Necropolis) and **The Storm Paladin** (Shattered Sky).
- **Optional bosses:** Warden (buffed), Undergarden Forgotten Guardian, Deeper and Darker's Stalker, Cataclysm Ancient Remnant / Harbinger.
- **Gear:** Abyssal Iron; elytra still locked.
- **Unlocks:** The End.

### T7 — Crownbearer (End, Shattered Sky deep)
- **Story boss:** **The Ender Dragon** (vanilla, kept by team decision; HP/damage set to the T7 budget via our scaling engine; the fight itself is unchanged).
- **Optional bosses:** **The Void Sovereign** (custom, outer End islands), Cataclysm Ender Guardian, BOMD Void Blossom (Forge port available), Shattered Sky's Gilded Colossus Ascended.
- **Gear:** Crownsteel; **Elytra unlocked here**; Apotheosis *Mythic*.
- **Unlocks:** Throne Gate (needs all five shards + *Heart of the End*, crafted from the dragon egg).

### T8 — Legend (Throne Realm)
- **Story boss:** **The Hollow Emperor** (3 phases).
- **Endgame:** Ascension floors (endless scaling), Ascension variants of every custom boss, cosmetics, titles, leaderboards.
- **Gear:** Eternium (upgradeable with Ascension cores).

---

## 4. Custom boss order (12+)

| # | Boss | Tier | Where | Required? | Teaches |
|---|---|---|---|---|---|
| 1 | The Bandit Lord | T1 | Bandit Fort (Overworld) | Story | Dodging |
| 2 | The Fallen Paladin | T2 | Ruined Cathedral | Story | Blocking, parrying |
| 3 | The Thornmother | T3 | Verdant Reach | Story | Positioning, adds |
| 4 | The Witch-Queen of the Mire | T3/T4 | Overworld swamps | Optional | Cleansing debuffs |
| 5 | Forgefather | T4 | Emberforge Highlands | Story | Terrain hazards |
| 6 | The Drowned King | T5 | Sunken Kingdom | Story | Phase changes (tides) |
| 7 | The Gilded Colossus | T5 | Shattered Sky outer ruins | Optional | Weak-point targeting |
| 8 | The Storm Paladin | T5/T6 | Shattered Sky citadel | Story | Platforming under pressure |
| 9 | The Hollow King | T6 | Hollow Necropolis | Story | Darkness phases, add control |
| 10 | The Void Sovereign | T7 | Outer End islands | Optional (the Ender Dragon is the T7 story boss) | Everything together |
| 11 | The Siege Warlord | Any (scales) | Your kingdom | Event | Defence, army use |
| 12 | The Hollow Emperor | T8 | Throne Realm | Final | Mastery |

Plus 20+ dungeon mini-bosses and an Ascension variant of every custom boss.

---

## 5. Time budget (solo)

| Tier | Target hours | Running total |
|---|---|---|
| T0 | 2–3 | 3 |
| T1 | 6–8 | 11 |
| T2 | 8–10 | 21 |
| T3 | 10–12 | 33 |
| T4 | 10–12 | 45 |
| T5 | 12–14 | 59 |
| T6 | 12–14 | 73 |
| T7 | 10–12 | 85 |
| T8 | 10–15 | ~100 |

Main story ~80–120 h. With optional bosses, dimensions, kingdom, collections: 300+ h.

---

## Sign-off

| Team member | Approved? | Date | Notes |
|---|---|---|---|
| marko | Yes | 2026-12-01 | Approved in the project thread |

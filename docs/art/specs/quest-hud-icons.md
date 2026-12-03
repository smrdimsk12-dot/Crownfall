# Spec: Quest book and HUD icons (32 icons and 3 HUD pieces)

> Asset #39. The **quest book** (FTB Quests) is how players find their way through the whole pack: 450 quests in chapters. Each chapter gets an icon, and each tier gets a **tier badge** used in quests, the level display and the docs. Plus three small **HUD** pieces our mod draws on screen: the boss health bar, an ability slot and the player level badge.
> Read the Art guide first, especially §3.1 (the tier palette). Pure pixel art.

## 1. What it is

| Group | Count | Size | Used for |
|---|---|---|---|
| **Tier badges** T0–T8 | 9 | 32 × 32 | The Main Story chapters (one per tier), quest rewards, the level-up message |
| **Realm icons** | 6 | 32 × 32 | The dimension chapters for our six realms |
| **Chapter group icons** | 8 | 32 × 32 | The other quest chapter groups |
| **Small versions** of the tier badges | 9 | 16 × 16 | Next to text and in tooltips (redrawn by hand, not scaled) |
| **HUD pieces** | 3 | various | Drawn by our mod on the game screen |

**Why 32 × 32:** the quest book shows chapter icons bigger than items, so they get twice the pixels. Same style rules as item icons: 1-px ramp-1 outline, lit from the top-left, transparent background.

## 2. Tier badges

Every badge is a **heater shield** (a knight's shield: flat top, curved sides to a point), 24 wide × 28 tall, centred, in the **tier's colours** (Art guide §3.1), with the tier's symbol in the middle. The **frame of the shield gets finer** with each tier, so the nine in a row show a climb from rags to legend.

| Badge | File | Shield | Symbol | Frame |
|---|---|---|---|---|
| T0 Peasant | `tier_0.png` | Plain **wood** (carved wood ramps), no paint | A **pitchfork** | None, a crack in the wood |
| T1 Squire | `tier_1.png` | Squire steel, a leather-brown band | A **spur** (as on the Squire's Spurs) | 1-px leather rim |
| T2 Knight | `tier_2.png` | Heraldic blue | A white **crown** (like the Knightsteel shield) | 1-px Knightsteel rim |
| T3 Templar | `tier_3.png` | Moss green | A silver **leaf** | 1-px Twilight silver rim with a leaf at the top |
| T4 Champion | `tier_4.png` | Dark steel (Emberforged ramps, Spec 47) | An ember-orange **hammer** | 2-px rim with rivets |
| T5 Paladin | `tier_5.png` | Gold (sunforged, new in a later pack: use brass ramp 3–5 for now) | A **sun** | 2-px rim, sky-cyan dots |
| T6 Warlord | `tier_6.png` | Deep iron | A crypt-teal **tower** | 2-px rim with spikes at the top corners |
| T7 Crownbearer | `tier_7.png` | Royal purple | A gold **crown** with five points (the Crown of Dawn, Spec 30) | 2-px gold rim, a gem at the top |
| T8 Legend | `tier_8.png` | Pale white-gold | **Five tiny shards** in a ring (the shard colours) | 2-px rim with **rays** around the whole shield (1-px lines in white-gold) |

For T5–T8 the tier colours don't have full ramps yet. Use these until their packs come:

| Ramp | 1 | 2 | 3 | 4 | 5 |
|---|---|---|---|---|---|
| Deep iron (T6, temporary) | `#14161E` | `#1E222C` | `#2A2E3A` | `#3E4454` | `#586072` |
| Crypt teal (T6, temporary) | `#14504A` | `#1E7A6E` | `#2EA894` | `#3FE0C5` | `#9AF2E2` |
| Royal purple (T7, temporary) | `#2A1440` | `#40205E` | `#5A2E8A` | `#7A4AAE` | `#A07ACC` |
| Crown gold (T7, temporary) | `#7A5A14` | `#A8801E` | `#D2A632` | `#F2C94C` | `#FAE49A` |
| White-gold (T8, temporary) | `#A8987A` | `#C8B894` | `#E2D4B2` | `#F5EBD0` | `#FCF8EC` |

## 3. Realm icons

A **round seal** (26 × 26 circle) with a landscape inside, like a tiny window onto the realm, and a 2-px frame in the realm's metal.

| File | Realm | Inside the circle | Frame |
|---|---|---|---|
| `realm_verdant_reach.png` | The Verdant Reach | A giant tree with glowcap dots, green-gold sky | Twilight silver |
| `realm_emberforge.png` | The Emberforge Highlands | Dark mountains with a lava river, orange sky | Dwarven bronze (Spec 46) |
| `realm_sunken_kingdom.png` | The Sunken Kingdom | Turquoise water, the tops of two towers, a sun | Sea-glass (tide blue ramp 4–5) |
| `realm_necropolis.png` | The Hollow Necropolis | A crypt doorway with teal lights, indigo sky (never black) | Deep iron |
| `realm_shattered_sky.png` | The Shattered Sky | Floating islands, storm-violet sky with a golden break | Brass |
| `realm_throne.png` | The Throne Realm | A dark throne under an **eclipse** (a dark disc with a gold ring) | Crown gold |

## 4. Chapter group icons

Simple objects, 26 × 26 inside the 32 × 32, each on a small **parchment disc** (parchment ramps 3–4, 28 across) so they look like one set.

| File | Chapter group | Object |
|---|---|---|
| `chapter_bosses.png` | Boss Bounties | A **wanted poster** with a **crowned helmet** silhouette on it |
| `chapter_dungeons.png` | Dungeon Delving | A **torch** in front of a stone archway |
| `chapter_race_class.png` | Race and Class | Two **crossed paths** of a signpost, one arrow green (elf), one bronze (dwarf) |
| `chapter_skills.png` | Skills and Professions | A **hammer and a pickaxe** crossed over an anvil |
| `chapter_kingdom.png` | Kingdom | A **banner** (heraldic blue, white crown) on a pole over a small house |
| `chapter_magic.png` | Magic | An open **spellbook** with a small blue spark |
| `chapter_collections.png` | Collections and Tomes | A **stack of three books** with a bookmark |
| `chapter_bounties.png` | Repeatable Bounties | A **notice board** with three pinned notes |

## 5. HUD pieces

Our mod draws these on screen; you only make the pictures. All pixel art at 1× (the game scales them with the GUI scale).

| File | Size | What it is | Paint |
|---|---|---|---|
| `boss_bar.png` | 256 × 32 | The **boss health bar** for our story bosses (replaces the plain vanilla bar). The sheet has three parts, stacked: the **frame** (y 0–11), the **fill** (y 12–17) and the **empty fill** (y 18–23) | **Frame:** 204 × 12, dark wood with iron rivets, brass end caps with a small crown on the left one. Inside opening 200 × 6. **Fill:** 200 × 6, **bandit red** ramps 2–4 (it's health), a ramp-5 line on top; looks right when cut at any length. **Empty fill:** 200 × 6, frame wood ramp 1. The rest of the sheet transparent. |
| `ability_slot.png` | 22 × 22 | A frame for the **weapon ability** cooldown (shown next to the hotbar) | Like a hotbar slot (Spec 38) with a **brass** frame; the middle transparent (the game draws the icon and the cooldown sweep) |
| `level_badge.png` | 30 × 12 | Behind the **player level** number on the HUD | A small **parchment banner** with forked ends, frame wood outline; the middle 20 px calm (the number goes there) |

## 6. Files to deliver

Folder `quest_hud_icons`: the 9 `tier_*.png` (32 × 32), the 9 small badges `tier_*_small.png` (16 × 16), the 6 `realm_*.png`, the 8 `chapter_*.png`, `boss_bar.png`, `ability_slot.png`, `level_badge.png`. Plus a review sheet `quest_icons_review.png`: the 9 badges in a row, the realms in a row, the chapters in a row, all at 4× size.

## 7. Done when

- [ ] The nine tier badges in a row read as a climb (frames get finer, colours follow the tier palette)
- [ ] Realm seals and chapter icons each read as one set
- [ ] The small badges are redrawn by hand at 16 × 16, not scaled
- [ ] HUD pieces at the exact sizes; the boss bar fill looks right when cut short
- [ ] Ramp colours only (including the temporary T5–T8 ramps); no horns, skulls or dragons

# Spec: The Bandit Fort (T1 dungeon, build plans)

> Asset #5. For the **builders**: no Blockbench, just a creative world and structure blocks. It's the home of the Bandit (spec 2) and the arena of the Bandit Lord (spec 3), so read those two specs' "What it is" sections first for the mood.
> Read `../art-guide.md` §1–2 first (style and hard rules apply to builds too).

## 1. What it is

An **old royal toll fort on the King's Road**, built by the Crown to guard travellers, now taken over by the Free Companies. The player fights in through the gate, clears the courtyard camp and the towers, then faces the Bandit Lord in the old fort hall. It's the T1 story dungeon (Act I) and the first big dungeon most players see, so it must be **readable, fun to fight through, and tell the story with blocks**.

**The story in the build:** the stone parts are old, proud royal work (cut stone, arches, faded blue crown banners). Everything the bandits added is rough wood, red cloth and stolen goods tied on top. Wherever possible, show **red bandit banners hung over the old blue crown banners**. Nothing gory: this is a camp of hungry outlaws, not a horror lair.

- **Tier:** T1. **Where:** Overworld plains, meadows and forest edges, along roads.
- **Built from 5 pieces** that the game snaps together. Each piece is saved as its own structure file (`.nbt`).
- **Vanilla blocks only** for this version, so the build never breaks when mods change.

## 2. Site plan (top view, north up)

```
                          N
        ┌───────────────────────────────────┐
        │        E  LORD'S HALL (arena)      │  31 × 31
        │            throne at the back       │
        └─────────────────┬─────────────────┘
                     (door 3 wide)
  ┌─────┐  ┌──────────────┴──────────────┐
  │  C  │  │                              │  ┌─────────────┐
  │tower├──┤     B  COURTYARD CAMP        ├──┤ D BARRACKS  │
  └─────┘  │     33 × 33, palisade walls  │  │  13 × 9     │
  ┌─────┐  │     tents, campfire, cart    │  └─────────────┘
  │  C  ├──┤                              │
  │tower│  └──────────────┬──────────────┘
  └─────┘           (gate 3 wide)
               ┌──────────┴──────────┐
               │  A  GATEHOUSE       │  15 × 13
               └──────────┬──────────┘
                     King's Road
                          S
```

The player arrives from the south on the road, passes the gatehouse, crosses the courtyard and enters the hall in the north. The towers stand at the courtyard's west side (two of them, one of each tower variant), the barracks on the east side.

## 3. The pieces

Sizes are **width (east–west) × depth (north–south) × height above ground**. Every piece also has **3 layers of foundation below the floor** (stone/cobblestone), so the saved height is 3 more than listed.

| Piece | Structure name | Size (W×D×H) | Connection points |
|---|---|---|---|
| A Gatehouse | `crownfall:bandit_fort/gatehouse` | 15 × 13 × 14 | South face (road out), north face (into courtyard) |
| B Courtyard | `crownfall:bandit_fort/courtyard` | 33 × 33 × 10 | South (gatehouse), north (hall), east (barracks), west ×2 (towers) |
| C Watchtower, intact | `crownfall:bandit_fort/tower_intact` | 7 × 7 × 18 | One face (to courtyard) |
| C Watchtower, ruined | `crownfall:bandit_fort/tower_ruined` | 7 × 7 × 18 | One face (to courtyard) |
| D Barracks | `crownfall:bandit_fort/barracks` | 13 × 9 × 8 | West face (to courtyard) |
| E Lord's Hall | `crownfall:bandit_fort/lords_hall` | 31 × 31 × 16 | South face (to courtyard) |

All pieces fit inside a structure block's 48 × 48 × 48 limit.

## 4. Block palette

| Use | Blocks |
|---|---|
| Old royal stone (gatehouse, hall, tower bases) | Stone bricks, cracked and mossy stone bricks (mix about 60/25/15), chiseled stone bricks for trims, stone brick stairs/slabs/walls, polished andesite floors |
| Bandit additions | Spruce logs and planks, stripped spruce, spruce fences and trapdoors, dark oak for beams, scaffolding, chains, hay bales |
| Cloth | **Red wool and red banners = bandits.** **Blue banners with a simple crown pattern = the old kingdom** (faded: use light-blue/blue only on the stone parts). Brown and white wool for tents |
| Camp clutter | Barrels, chests, crafting tables, smoker, campfire (lit), lanterns, cauldron, composter, lectern, flower pots, item frames left empty |
| Ground | Dirt path, coarse dirt, gravel, packed mud, grass at the edges |
| Light | Lanterns (hanging on chains), wall torches, campfires, the open sky |

**Not allowed:** lava, fire blocks, skulls/heads, cobwebs everywhere (one or two in corners is fine), soul lanterns (too spooky for T1), gold blocks, any dragon head, any spawners (the code spawns bandits).

**Light rule:** every walkable floor block has **light level 11 or more** (press F3 and look at "Light" while standing on it; or put a light block per room). Bright fort, no surprise spawns, readable fights.

## 5. Markers (how the code knows what goes where)

The code fills in mobs, loot and connections. You place **markers**:

| Marker | How to place | Meaning |
|---|---|---|
| **Connection** | One **magenta glazed terracotta** block in the floor at the centre of each doorway that leads to another piece, with its **arrow pointing out** of the piece | The coder replaces these with jigsaw blocks that snap pieces together |
| **Mob spawn** | A **structure block in Data mode** standing where the mob should appear; type the name in its "Custom Data Tag Name" box | `spawn:bandit_raider`, `spawn:bandit_archer`, `spawn:bandit_rogue`, `spawn:bandit_brute`, `spawn:bandit_lord`, `spawn:reinforcement` |
| **Arena** | Same, Data mode | `arena:door` (in the hall's doorway, the code seals it during the fight), `arena:center` (middle of the fight floor), `reward_chest` (where the per-player boss chest appears) |
| **Loot chest** | A normal **empty chest** | The code fills it per player (Lootr). Don't put items in it |

Data-mode structure blocks are removed by the code when the fort generates, so they never show in game.

## 6. Piece by piece

### A. Gatehouse (15 × 13 × 14)

- **Shape:** a square stone-brick gate tower with two short side towers (3 × 3 each, at the front corners, 2 blocks taller than the middle). Battlements (stone brick walls on top) with a walkway.
- **The gate:** a 3-wide × 4-tall arched passage through the middle, north to south. The road (dirt path and gravel) runs through it. A **raised portcullis**: a row of iron bars across the top of the arch, plus chains.
- **Toll room:** on the west side of the passage, a 4 × 5 room with a table (spruce trapdoors), a lectern (the writer adds a toll ledger book later), barrels of "collected tolls", one **loot chest**.
- **Story detail:** on the south (outward) face, above the arch: an old **blue crown banner** with a **red bandit banner hung over it**, slightly lower so both are visible.
- **Bandit additions:** a spruce lean-to roof over the walkway, a hay-bale barricade, a wooden ladder to the top.
- **Markers:** connection south (road centre, outside the arch) and north (inside the arch, courtyard side). `spawn:bandit_archer` × 2 on the battlements, `spawn:bandit_raider` × 1 in the passage.

### B. Courtyard camp (33 × 33 × 10)

- **Walls:** a **palisade** of upright spruce logs, 5 tall, with spruce fences on top as sharpened points. On the inside of the south wall, a walkway at height 3 (spruce slabs on log posts) so archers can stand on it.
- **Openings (3 wide):** south (gatehouse), north (hall), east (barracks), and two in the west wall for the towers (towers attach outside the wall).
- **Ground:** a dirt-path track from the south gate to the north door; the rest coarse dirt, gravel and packed mud, grass at the edges.
- **Contents:**
  - A **central campfire** ring (lit campfire, logs to sit on). The smoke is visible from far away: it's the fort's landmark.
  - **3 tents**, 5 × 5 each: spruce fence frame, red and brown wool roofs, a bedroll (a red bed) inside.
  - A **stolen merchant cart**: spruce planks and trapdoors on 4 "wheels" (spruce trapdoors standing up), loaded with barrels, a **loot chest**.
  - A **pile of stolen goods** against the east wall: barrels, crates (chests), hay. One **loot chest**.
  - A **training yard** corner: 2 dummies (fence post, a hay bale body, a barrel as the head), weapon rack on the wall (spruce trapdoors + tripwire hooks).
- **Fighting space:** keep a clear circle of at least 9 blocks across around the campfire area with no clutter, so groups of bandits can be fought without getting stuck.
- **Markers:** 5 connection markers (one per opening). `spawn:bandit_raider` × 4 spread around the camp, `spawn:bandit_brute` × 1 by the campfire, `spawn:bandit_rogue` × 2 in the shadow of the tents, `spawn:bandit_archer` × 1 on the south walkway.

### C. Watchtowers (7 × 7 × 18, two variants)

**Intact:**
- Stone-brick base 6 blocks tall (old royal work), then a spruce timber upper part to height 15, a **lookout platform** at 15 with a fence railing, and a peaked spruce roof above it.
- A ladder inside from the ground to the platform, a trapdoor at the top.
- A red bandit banner hanging from the platform on the courtyard side.
- Markers: connection at the doorway (ground floor, facing the courtyard); `spawn:bandit_archer` × 1 on the platform; one **loot chest** on the platform.

**Ruined:**
- Same base, but the upper timber is **half collapsed** on the side facing away from the courtyard: missing planks, a broken corner. The bandits have patched it with **scaffolding** and chains.
- The ladder still reaches the platform; the platform has a gap the player can see through.
- Same markers as the intact tower.

### D. Barracks (13 × 9 × 8)

- A longhouse: stone-brick lower wall 2 high, spruce upper walls, a dark oak beam roof with a smoke hole.
- Inside: **6 red beds** in two rows, a long table with flower pots as "bowls", a cauldron, barrels, a smoker.
- **Story detail:** a lectern by the Lord's bed at the end (the writer adds a letter from his village later).
- Markers: connection on the west doorway; `spawn:bandit_rogue` × 2 inside; one **loot chest** at the foot of the Lord's bed.

### E. The Lord's Hall: the boss arena (31 × 31 × 16)

This piece has **gameplay rules**, not just looks. The Bandit Lord is 3 blocks tall, swings a cleaver overhead and charges into walls and pillars (see spec 3, §7).

**Hard rules (the fight breaks without them):**

1. **Walls 2 blocks thick** all round (stone bricks), leaving an **inner floor of 27 × 27**.
2. **The fight floor is perfectly flat:** one level, full blocks only. No slabs, stairs, carpets, flower pots, holes or 1-block steps anywhere the player might roll. (Rolling into a slab edge stops a dodge and gets the player killed.)
3. **Clear height at least 10 blocks** above the fight floor (beams start at 11 or higher).
4. **Four pillars**, 3 × 3, solid stone brick from floor to ceiling. Centres at inner-floor coordinates **(7, 7), (19, 7), (7, 19), (19, 19)** counting from the inner south-west corner as (0, 0). These are what the Lord crashes into during his charge.
5. **One entrance**: a 3-wide × 4-tall doorway in the centre of the south wall, with `arena:door` in it. No other way in or out, no windows below height 6 (players must not shoot from outside).
6. **No light sources on the fight floor.** Light comes from the sky, wall torches every 4 blocks, and lanterns hanging from the beams.

**Look:**
- The roof is **partly collapsed**: the middle 9 × 9 is open to the sky (bright, readable), with broken dark oak beams around the hole.
- **The throne** against the north wall: a dais 7 wide × 3 deep × 1 high **outside the fight floor** (it takes the last 3 rows of the inner floor; the flat fight floor is the 27 × 24 in front of it). On it, a chair (stairs with trapdoor arms) surrounded by a **hoard of stolen goods**: barrels, chests, hay, a cart wheel.
- **The story wall** behind the throne: two **old blue crown banners** with **red bandit banners hung over them**, and between them an **item frame** left empty (the coder puts the Lord's old knight's shield in it).
- Old royal details on the stone: chiseled stone bricks in a band at height 4, arches over the doorway.
- Wall alcoves 1 block deep (above the floor, so they don't change the flat floor) with weapon racks and barrels.

**Markers:** connection at the doorway (outside, south); `arena:door` in the doorway; `arena:center` at inner (13, 12); `spawn:bandit_lord` at inner (13, 20), in front of the throne facing south; `spawn:reinforcement` × 3 along the east and west walls behind the pillars (where the bandits he whistles for appear); `reward_chest` beside the throne.

## 7. How to build and save (step by step)

1. **Make a building world:** Creative, **Superflat**, cheats on. Then type:
   `/gamerule doDaylightCycle false`, `/gamerule doMobSpawning false`, `/gamerule doWeatherCycle false`, `/time set noon`.
2. Get the tools: `/give @s structure_block` and `/give @s structure_void`.
3. **Build each piece on its own**, with space between them. Dig down 3 layers for the foundation first.
4. **Structure void vs air:** inside the piece's box, any **air** block will *delete* terrain when the fort spawns (good inside rooms, so caves and dirt don't fill them). Where the terrain should stay as it is (corners of the box outside the building, the space around the towers' roofs), fill with **structure void** blocks.
5. **Place the markers** (§5).
6. **Save:** place a structure block just outside the piece's south-west-bottom corner, set it to **Save**, type the structure name from §3 (e.g. `crownfall:bandit_fort/gatehouse`), set the **relative position** so the box starts at the piece's corner (usually 1, 0, 1), and the **size** to the piece's size **plus 3 in height** for the foundation. Turn on **Show bounding box** and check it wraps exactly the piece. **Include entities: OFF.** Press **SAVE**.
7. The file appears in `.minecraft/saves/<your world>/generated/crownfall/structures/bandit_fort/<name>.nbt`.
8. **Screenshots:** for each piece, one from straight above and two from the corners, plus one of the hall from the doorway.

## 8. Files to deliver

| File | Folder |
|---|---|
| `gatehouse.nbt`, `courtyard.nbt`, `tower_intact.nbt`, `tower_ruined.nbt`, `barracks.nbt`, `lords_hall.nbt` | `custom-mod/src/main/resources/data/crownfall/structures/bandit_fort/` |
| Screenshots | `art/concepts/bandit_fort/` |
| The building world (zipped), optional but handy | `art/builds/bandit_fort_world.zip` |

## 9. Concept prompt (optional, for the look)

> Overhead concept illustration of a medieval stone toll fort on a country road that has been taken over by bandits: an old royal stone gatehouse with a raised portcullis, a wooden palisade courtyard with red and brown tents, a campfire with rising smoke, a stolen merchant cart full of barrels, two watchtowers (one half collapsed and patched with scaffolding), a wooden longhouse barracks, and at the back a large stone hall with a partly collapsed roof. Old blue crown banners on the stone with red bandit banners hung over them. Bright sunny storybook fantasy style, green meadows around, blocky voxel look. No skulls, no blood, no dragons, no text.

## 10. Done when

- [ ] Six `.nbt` files with the exact structure names from §3, each within its size (+3 foundation) and under 48 × 48 × 48
- [ ] Every doorway between pieces has a connection marker with its arrow pointing out
- [ ] All spawn, arena and reward markers from §6 placed and named exactly
- [ ] Loot chests empty; no spawners, lava, skulls or modded blocks
- [ ] Hall: flat 27 × 24 fight floor, clear height ≥ 10, 4 pillars at the right spots, one 3 × 4 door, no floor lights
- [ ] Light level ≥ 11 on every walkable block
- [ ] Red-over-blue banners at the gatehouse and behind the throne
- [ ] Screenshots saved; art guide §8 file checklist ticked

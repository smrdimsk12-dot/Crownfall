# Spec: The Heartwood Glade (T3 boss arena, build plans)

> Asset #33. For the **builders**: the heart of the Verdant Reach, where the Thornmother (Spec 18) stands rooted. A **single big arena piece** plus an **approach path** and a **shrine of memories**: smaller than the Ruined Cathedral, but it has to be the most beautiful place in the pack, slowly being strangled.
> Read the Art guide §1–2. The markers and save steps are the **same as the Bandit Fort and the Ruined Cathedral** (repeated in short in §5 and §7). Needs the blocks and plants from Specs 31 and 32: until the coder sends a build with them, build with the **stand-ins** in §4.

## 1. What it is

The Heartwood is the oldest tree in the world: a **colossal ancientwood tree** in a round clearing, where the elves of the Sylvan Court held their courts. Lady Maelis guarded it. Now she is the Thornmother, rooted at its foot, and **her thorns are strangling the glade** from the centre outward.

**The story in the build:** the glade was a place of light (marble terraces, flowers, sun shafts through the canopy). Now **thorn red vines** creep out from the centre over everything, the flowers near the centre are dead, the great tree's leaves are turning brown on one side. The **edges are still beautiful** and the corruption is **worst at the centre**: the same idea as the Cathedral's curse. When the player wins, the code turns many thorn blocks into flowers (so put thorns where flowers could grow).

- **Tier:** T3. **Where:** the centre of the Verdant Reach (the coder places it once).
- **Built from 3 pieces** (3 `.nbt` files).

## 2. Site plan (top view, north up)

```
                          N
                 ┌─────────────────┐
                 │ D  SHRINE OF    │   15 × 13 (behind the great tree, north)
                 │    MEMORIES     │
                 └────────┬────────┘
                          │ a root tunnel 3 wide under the tree
           ┌──────────────┴──────────────┐
           │                             │
           │       C  THE GLADE          │   47 × 47 (the arena, round inside)
           │   the great tree at north,  │
           │   the Thornmother at centre │
           │                             │
           └──────────────┬──────────────┘
                          │ an archway 5 wide
                 ┌────────┴────────┐
                 │ B  THE ELVEN    │   13 × 31 (approach from the south)
                 │    STAIR        │
                 └────────┬────────┘
                          S  (the forest)
```

| Piece | Structure name | Size (W×D×H) | Connection points |
|---|---|---|---|
| B Elven stair | `crownfall:heartwood_glade/elven_stair` | 13 × 31 × 16 | South (the forest), north (the glade) |
| C The Glade | `crownfall:heartwood_glade/glade` | 47 × 47 × 48 | South (the stair), north (the root tunnel to the shrine) |
| D Shrine of memories | `crownfall:heartwood_glade/shrine` | 15 × 13 × 12 | South (the root tunnel) |

Sizes include **3 layers of foundation** under the ground for B and D. **The glade is exactly 47 × 47 × 48**, inside the 48 limit: its foundation is 2 layers, the tree reaches the top.

## 3. Block palette

| Use | Blocks |
|---|---|
| **Elven marble** (the old court) | Spec 31's elven marble set; **stand-in:** calcite, polished diorite, quartz bricks, chiseled quartz, quartz pillars |
| **Ancientwood** (the great tree, roots, bridges) | Spec 31's ancientwood logs and planks; **stand-in:** dark oak logs and planks, stripped spruce for the wood inside |
| **Leaves** | Spec 32's ancientwood leaves; **stand-in:** azalea leaves (and **flowering azalea** for golden patches). **Dying side:** spruce leaves with some **brown-ish** mangrove roots in them |
| **Moss and plants** | Glowcap moss and carpet, starblooms, glowcap mushrooms, silverferns, willow vines (Spec 32); **stand-in:** moss block and carpet, lily of the valley, small mushrooms (red **and** brown), large ferns, **cave vines without berries** (not weeping vines: they're Nether-red) |
| **The corruption (thorns)** | **Mangrove roots** (the thorn tangles), **rooted dirt** and **coarse dirt** (dead ground), **dead bushes** (dead flowers), **crimson roots** in small clusters (thorn red sprouts), **red mushroom blocks** sparingly as thorn knots on the tree |
| **Water** | A clear stream and a small pool (water sources, **lily pads**, sea pickles in the pool for soft light) |
| **Light** | Sun through the canopy; **glow lichen** on the tree and walls; shroomlights hidden in the canopy (inside leaves); **froglights (verdant)** hidden in marble planters |

**Not allowed:** lava, fire, skulls, spawners, cobwebs, gold blocks, red banners, any dragon shapes, **iron bars or chains** (the elves never used iron), soul blocks.

**Light rule:** light level **11 or more** on every walkable block. Under the great tree it's easy to make it too dark: check.

## 4. Markers and stand-ins

Same markers as the fort and cathedral:

| Marker | How | Meaning |
|---|---|---|
| **Connection** | **Magenta glazed terracotta** in the floor at the centre of each opening to another piece, arrow pointing out | Jigsaw connection |
| **Mob spawn** | Structure block in **Data mode**, name typed in | `spawn:thornmother`, `spawn:thornling`, `spawn:wild_elf_archer`, `spawn:treant` |
| **Arena** | Data mode | `arena:door`, `arena:center`, `reward_chest` |
| **Loot chest** | An empty **chest** | Filled by the code |
| **Thorn bloom spot** | Data mode `bloom` on a block of mangrove roots or dead bush | Where the code puts a flower after the fight (put about 20) |

**Until Spec 31/32 blocks exist**, build with the stand-ins in §3 and **write down** in a text file which stand-in means what (for example "calcite = elven marble"). The coder replaces them with a processor. Use each stand-in **only** for its one meaning.

## 5. Piece by piece

### B. The Elven Stair (13 × 31 × 16)

- A **wide marble stair** climbing 10 blocks over its length, through the forest toward the glade: stairs 7 wide, landings every 4 steps.
- **Marble arches** over the stair every 8 blocks (pillar each side, a curved top), **ancientwood** bridges where the stair crosses a small stream.
- Both sides: forest floor (moss, ferns, starblooms, glowcaps), still **healthy** here. The thorns only appear on the last landing.
- **Two elven statues** on plinths at the top landing (built from marble blocks: a cloaked elf, 4 tall, holding a bow, one with its head broken off).
- **Markers:** connection south (the bottom step) and north (the top landing). `spawn:wild_elf_archer` × 2 on the arches (on top), `spawn:treant` × 1 by the stream (it rises from the ground: the code handles that). 1 loot chest under the bridge.

### C. The Glade: the boss arena (47 × 47 × 48)

**Hard rules (the fight breaks without them):**

1. **A round fight floor 33 blocks across**, centred in the piece (centre at x 23, z 23 from the piece's south-west corner = the `arena:center`). Round = draw the circle with a circle generator (search "pixel circle generator", size 33).
2. **The fight floor is flat** inside the circle: full blocks only, **no** slabs, stairs, carpets, holes, trees, water or tall plants on it. **Short grass, moss carpet and flowers count as "on it":** none inside the circle. Paint it with block colour instead: moss block, rooted dirt and coarse dirt (the corruption), marble paths.
3. **Clear height at least 20** above the floor everywhere inside the circle (her whip reaches 6 blocks up and the code shoots roots out of the ground).
4. **The centre 9 × 9** is where she stands rooted: leave it **open and flat** (the code places her). Paint it with **rooted dirt** and **coarse dirt** only.
5. **No cover inside the circle.** She shoots roots at the player's feet: hiding behind something must not work. The only cover is outside the circle.
6. **One entrance** from the stair: an **archway 5 wide × 6 tall** in the south (`arena:door` in it). During the fight the code closes it with a wall of thorns. The **root tunnel** to the shrine (north) stays **blocked by thorn roots** until she's beaten (build the tunnel opening **closed** with mangrove roots, 3 wide; the code clears it).
7. **No light sources inside the circle** (light from the sky and the edges).

**The look:**

- **The great tree** stands at the **north edge**, outside the circle: its **trunk 7 × 7** (dark oak logs, the bark side out), 30 blocks tall, **huge roots** (2–3 wide) spreading out over the edge of the circle **but stopping at it** (rule 2), and a **canopy** 30+ across covering the north half of the glade and reaching y 47. The south half is open to the sky: sun shafts. **The dying side:** the east half of the canopy has spruce-leaf (brown) patches and bare branches.
- **Marble terraces** round the circle, outside it: a ring 3–4 wide, 1–2 blocks higher than the floor, with **marble pillars** (6 of them, some broken), planters with flowers and glowcaps, and steps down into the circle every 90°. On the north, the terraces climb into the tree's roots.
- **The stream** runs round the outside of the terraces (west side, from the tree to the south arch) and into a **small pool** on the south-west with lily pads.
- **The corruption, centre to edge:** inside the circle, the floor is **60 % rooted dirt and coarse dirt at the centre**, fading to **10 % at the edge** (the rest moss block and marble). **Thorn tangles** (mangrove roots) climb the pillars and the tree trunk on the **east** side (the dying side), **dead bushes** in the planters near the centre, **healthy** flowers and glowcaps on the far west terraces. Never all one colour: always streaks and patches.
- **Thorn bloom spots** (`bloom`): 20 of them, on mangrove roots and dead bushes, spread over the terraces and the tree.

**Markers:** connection south (outside the archway) and north (the tunnel opening, outside the roots). `arena:door` in the archway. `arena:center` at the centre of the circle. `spawn:thornmother` at the centre, facing **south** (toward the player coming in). `spawn:thornling` × 4 on the terraces (east, west, and two at the north roots). `reward_chest` in the roots of the great tree, at the north edge of the circle, **outside** it.

### D. The Shrine of Memories (15 × 13 × 12)

The quiet room behind the tree, reached through the root tunnel after the fight. The emotional ending of Act III.

- A **small round marble chamber** half grown into by the tree's roots, a skylight in the roof (a 3 × 3 hole, glass-less) with willow vines hanging round it, and the sun falling on the middle.
- In the middle, **a low marble table** with **Elowen's things** (the coder adds the item frames: just leave the table): build the table 3 × 2 from polished marble slabs.
- On the walls, **six small alcoves**, each with a candle (yellow), a flower pot with a starbloom (stand-in: a pot with an azure bluet), and **one empty alcove** for the Keepsake.
- A **child's climbing rope**: a column of **cave vines** hanging from a root over a small marble step, and **carved notches** in the root (stripped dark oak logs) where a child once climbed. Maelis taught Elowen to climb here.
- Everything here is **healthy**: no thorns, no dead plants. It's the one place the corruption never reached.
- **Markers:** connection south (the tunnel). **No mobs.** 1 normal loot chest behind the table (the `reward_chest` is in the glade).

## 6. How to build and save

Same as the fort and cathedral (Spec 5 §7):

1. Creative superflat world, `/gamerule doDaylightCycle false`, `doMobSpawning false`, `doWeatherCycle false`, `/time set noon`.
2. `/give @s structure_block` and `/give @s structure_void`.
3. Build each piece on its own; dig the foundation first (2 layers for the glade, 3 for the others).
4. Air inside rooms and above the fight floor (clears terrain and trees); **structure void** outside the glade's round edge in the corners of the 47 × 47 box, so the forest around stays.
5. Markers and stand-ins (§4).
6. Save each piece in **Save** mode, name from §2, **Include entities: OFF**.
7. Files appear in `.minecraft/saves/<world>/generated/crownfall/structures/heartwood_glade/`.
8. **Screenshots:** each piece from above and from two corners; the glade **from the archway** (the first view the player gets), and the shrine from its door.

## 7. Files to deliver

| File | Folder |
|---|---|
| `elven_stair.nbt`, `glade.nbt`, `shrine.nbt` | `custom-mod/src/main/resources/data/crownfall/structures/heartwood_glade/` |
| The stand-in list (`heartwood_glade_standins.txt`) and the screenshots | `art/review/` |

## 8. Done when

- [ ] Hard rules 1–7 checked in game: a flat round floor 33 across, no cover or plants on it, clear height 20, centre 9 × 9 open
- [ ] Corruption worst at the centre and the east, fading to healthy at the west edge; 20 `bloom` spots
- [ ] The great tree reads from the archway as the oldest tree in the world
- [ ] The shrine is untouched and quiet, with the climbing root and the empty alcove
- [ ] Light 11+ everywhere walkable; nothing on the not-allowed list; 3 files named as in §2 and saved in the right folder

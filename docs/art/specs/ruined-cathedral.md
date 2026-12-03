# Spec: The Ruined Cathedral (T2 dungeon, build plans)

> Asset #13. For the **builders**: the home of the Cursed Templars (Spec 10) and the arena of the Fallen Paladin (Spec 8). Bigger than the Bandit Fort, and the first build that goes **underground** (a crypt). Read the Paladin and Templar specs' "What it is" sections for the mood.
> Read the Art guide §1–2 (style, hard rules). The marker system and the save steps are the **same as the Bandit Fort** (repeated in short here).

## 1. What it is

A great cathedral of the **Church of the Sun** on a hill above a small town, abandoned twenty years ago when the curse came. Its last knight, the Fallen Paladin, stayed inside to hold the curse in. The player climbs the hill in Act II, fights through the nave full of risen armor, and finds him kneeling before the altar under the broken dome.

**The story in the build:** this was a **beautiful, bright** place: white stone, blue and gold-yellow glass, sun motifs everywhere. Now it's cracked, overgrown and stained dark where the curse spread, **worst near the altar and fading toward the doors**. The contrast is the point: beauty, slowly darkened. Never pitch black, never gory.

- **Tier:** T2. **Where:** Overworld hills and plateaus near towns.
- **Built from 8 pieces** (8 `.nbt` files), vanilla blocks plus **stand-in blocks** for the 6 props in Spec 14 (the code swaps them).

## 2. Site plan (top view, north up)

```
                         N
              ┌─────────────────────┐
              │  E  CROSSING        │   35 × 35   (boss arena, open dome)
     ┌──────┐ │     altar at north  │ ┌──────┐
     │ F    │ │                     │ │ F    │
     │chapel├─┤                     ├─┤chapel│   11 × 11 each (2 variants)
     └──────┘ └─────────┬───────────┘ └──────┘
                        │ door 3 wide (arena door)
                 ┌──────┴──────┐
                 │  D  NAVE    │    23 × 39
                 │  pews,      │
                 │  armor piles│──┐
                 │             │  │ G  BELL TOWER 9 × 9 (east side of the nave)
                 └──────┬──────┘──┘
                        │ door 5 wide
                 ┌──────┴──────┐
                 │  C  WEST    │    23 × 11 (the great front: rose window, doors)
                 │  FRONT      │
                 └──────┬──────┘
                        │
                 ┌──────┴──────┐
                 │ B GRAVEYARD │    25 × 19 (lychgate, graves, path)
                 └──────┬──────┘
                        │ path from the town
                        S
       (H  CRYPT 21 × 21, underground, reached by stairs from the nave's west end)
```

The player comes up from the south, through the graveyard, in through the great doors, down the nave, and into the crossing. The crypt is optional loot under the nave. The bell tower is a side climb for loot and a view.

## 3. The pieces

Sizes are **width (east–west) × depth (north–south) × height above ground**, plus **3 layers of foundation** below (so the saved height is 3 more). The crypt is saved from its own floor.

| Piece | Structure name | Size (W×D×H) | Connection points |
|---|---|---|---|
| B Graveyard | `crownfall:ruined_cathedral/graveyard` | 25 × 19 × 8 | South (path from town), north (west front) |
| C West front | `crownfall:ruined_cathedral/west_front` | 23 × 11 × 30 | South (graveyard), north (nave) |
| D Nave | `crownfall:ruined_cathedral/nave` | 23 × 39 × 26 | South (west front), north (crossing), east (bell tower), floor stairs (crypt) |
| E Crossing (arena) | `crownfall:ruined_cathedral/crossing` | 35 × 35 × 32 | South (nave), east and west (chapels) |
| F Chapel, intact | `crownfall:ruined_cathedral/chapel_intact` | 11 × 11 × 14 | One face (to the crossing) |
| F Chapel, collapsed | `crownfall:ruined_cathedral/chapel_collapsed` | 11 × 11 × 14 | One face (to the crossing) |
| G Bell tower | `crownfall:ruined_cathedral/bell_tower` | 9 × 9 × 40 | West face (to the nave) |
| H Crypt | `crownfall:ruined_cathedral/crypt` | 21 × 21 × 8 | Top stairs (to the nave) |

All pieces fit inside the 48 × 48 × 48 structure block limit (the bell tower is 43 tall with its foundation: that's the tallest).

## 4. Block palette

| Use | Blocks |
|---|---|
| **Holy stone** (the original cathedral) | **Calcite** and **smooth quartz** for walls (mix about 70/30), **quartz bricks** and **chiseled quartz** for trims and columns, **quartz pillars** for columns, **polished diorite** floors with a **sandstone** sun inlay |
| **Cracks and age** | **Cracked stone bricks** and **cobblestone** patches replacing some calcite (about 10 %), **mossy cobblestone** near the ground, **vines** and **glow lichen** on the outside walls |
| **The curse** (darkening toward the altar) | **Deepslate tiles**, **cracked deepslate tiles**, **tuff** and **blackstone** replacing holy stone in streaks, like veins: about 5 % near the doors, 15 % in the nave's north half, 30 % around the altar. **Never** a solid black area: always veins and patches |
| **Glass** | **Yellow** and **light blue stained glass panes** in the windows (a sun pattern where you can), some panes missing (broken windows) |
| **Wood** | **Dark oak** (pews, doors, beams, the bell frame), **spruce** for scaffolding the townsfolk once put up |
| **Cloth** | **Blue banners with a yellow sun** (Church of the Sun) and **blue banners with a white crown** (the kingdom), torn ones lying on the floor as carpets. **No red banners** here (that's the bandits) |
| **Metal** | **Chains**, **iron bars** (screens), **lanterns** (not soul lanterns), **no lightning rods** (they're a stand-in, see §5) |
| **Nature** | Grass, ferns, **flowering azalea** and **moss carpet** creeping in through the broken roof, a small tree growing in the nave |

**Not allowed:** lava, fire, skulls/heads, spawners, soul fire or soul lanterns, cobwebs everywhere (a few in corners only), gold blocks, any dragon shapes, red banners.

**Light rule:** light level **11 or more** on every walkable block, like the fort.

## 5. Markers and stand-ins

Same markers as the Bandit Fort:

| Marker | How | Meaning |
|---|---|---|
| **Connection** | **Magenta glazed terracotta** in the floor at the centre of each doorway to another piece, arrow pointing out | The coder makes jigsaw connections |
| **Mob spawn** | Structure block in **Data mode**, name typed in | `spawn:cursed_templar_shield`, `spawn:cursed_templar_halberd`, `spawn:fallen_paladin`, `spawn:pilgrim_ghost` (a harmless story NPC the code may add later) |
| **Arena** | Data mode | `arena:door`, `arena:center`, `reward_chest` |
| **Loot chest** | An empty **chest** | Filled per player by the code |
| **Templar pile** | Data-mode block named `spawn:cursed_templar_shield` or `..._halberd` placed **on the floor** | The code spawns the Templar **lying collapsed** there; it rises when the player gets close. **Don't build armor piles yourself**: the mob is the pile |

**Stand-in blocks for the props** (Spec 14). Place these vanilla blocks where a prop goes; the code replaces them with the real prop. Don't use these blocks anywhere else in the cathedral:

| Prop | Stand-in block | Facing |
|---|---|---|
| Sun shrine (the Oath shrine) | **Lodestone** | Place it, then put a **magenta wool** block behind it to show which way its back faces (the code removes the wool) |
| Candelabrum | **Lightning rod** | Upright |
| Reliquary | **Fletching table** | Front faces the way you place it |
| Knight's effigy (2 blocks long) | **White bed** | The pillow end is the head |
| Cracked great bell | **Vanilla bell** (hanging from the ceiling) | |
| Sunglass window | **Yellow stained glass pane** | Normal pane |

## 6. Piece by piece

### B. Graveyard (25 × 19 × 8)

- A **low stone wall** (cobblestone walls, mossy) round a sloping field of grass and coarse dirt.
- A **lychgate** (roofed gateway) on the south side: 5 wide, dark oak posts and a small pitched roof of dark oak stairs.
- **14 graves**: a headstone (a chiseled stone brick or a stone brick wall block with a button on it) and a grass mound. Two newer **knight's graves** with a sword stuck in them: an **iron bar** for the blade with a **stone button** on top as the guard.
- A gravel **path** straight up the middle to the north.
- An old **pilgrim's well** (cobblestone ring, a bucket on a chain) in the south-east corner.
- **Markers:** connection south (path) and north (path). `spawn:cursed_templar_halberd` × 1 (a lone guard near the lychgate). One loot chest in a tool shed (3 × 3 dark oak lean-to) in the north-west corner.

### C. West front (23 × 11 × 30)

- **The facade**, the first big "wow": a tall gable wall of calcite and quartz with **two corner towers** (5 × 5, flat tops with battlements, height 24) and the gable peak at height 30.
- **Great doors:** a 5-wide × 7-tall pointed arch in the middle with dark oak doors, **one door fallen** (lying flat as dark oak trapdoors on the floor).
- **The rose window:** a round window about 9 across above the doors (height 13 to 21), yellow and light-blue glass in a **sun pattern** (a yellow centre, blue rays), with **a quarter of it smashed** (missing panes).
- Statues of knights in niches either side of the doors: armor stands in **iron armor** with **no heads** (the heads broke off), on chiseled quartz plinths.
- Inside, a small **narthex** (entrance hall) 21 × 5 with holy-water basins (**cauldrons** with water) by the doors.
- **Markers:** connection south (outside the doors) and north (into the nave).

### D. Nave (23 × 39 × 26)

- **Shape:** a long hall, inner width 19, with **two rows of columns** (quartz pillars, 2 × 2, every 6 blocks) splitting it into a **centre aisle (9 wide)** and two **side aisles (4 wide)**. Pointed arches between the columns. Clerestory windows high up (sunglass stand-ins in some, broken in others).
- **Roof:** a pitched dark oak roof with **three big holes** where beams fell. Light pours in. Moss carpet and azalea under the holes.
- **Pews:** rows of dark oak stair pews in the centre aisle (2 rows of 3 pews each side of a 3-wide middle walkway), many **knocked over** (stairs on their side as slabs or trapdoors), some burned dark (dark oak to blackstone slabs).
- **A tree** growing through the floor in the south-west side aisle (a small oak or azalea tree, roots as rooted dirt).
- **Effigy tombs** in the side aisles: 3 (white bed stand-ins on a quartz slab base, see §5).
- **Candelabra**: 8 along the columns (lightning rod stand-ins).
- **The curse:** veins of deepslate tiles and tuff creeping along the floor from the north door, thickest at the north end.
- **Crypt stairs:** in the west side aisle's south end, a 3-wide staircase going down 8 blocks behind an iron-bar gate (open).
- **Bell tower door:** in the east wall, near the south end, a 3-wide door.
- **Markers:** connection south (from the west front), north (the 3-wide door to the crossing), east (bell tower), and at the bottom of the crypt stairs (pointing down, marking where the crypt joins). **Templars:** `spawn:cursed_templar_shield` × 4 and `spawn:cursed_templar_halberd` × 2, on the floor in the centre and side aisles between the pews, as fallen knights. 2 loot chests (one under a fallen beam, one in a side-aisle alcove). `spawn:pilgrim_ghost` × 1 kneeling at the front pew.

### E. The Crossing: the boss arena (35 × 35 × 32)

The Fallen Paladin's arena. Gameplay rules first.

**Hard rules (the fight breaks without them):**

1. **Walls 3 blocks thick** (the big crossing piers), leaving an **inner floor of 29 × 29**.
2. **The fight floor is perfectly flat**, **29 × 25** (the south 25 rows of the inner floor). Full blocks only: no slabs, stairs, carpets, holes, pews or rubble on it. (Rolling and blocking need clean footing, and his leap lands anywhere.)
3. **Clear height at least 16** above the fight floor everywhere (he leaps; the beams fall from above).
4. **The dome is open:** the middle **13 × 13** of the roof is a broken hole open to the sky. The holy beams come down through it, so **nothing solid above the middle 13 × 13**, all the way up.
5. **Four piers in the corners**, 3 × 3, solid from floor to roof, centred at inner coordinates **(4, 4), (24, 4), (4, 20), (24, 20)** (inner south-west corner = (0, 0)). They give cover and frame the space; the centre stays open.
6. **One entrance:** the 3-wide × 5-tall door in the middle of the south wall, `arena:door` in it. The chapel doors (east and west) are **closed by iron bars** during the fight: put the chapel connection markers **outside** the iron bars, and the code opens them after the fight.
7. **No light sources on the fight floor.** Light from the sky, wall lanterns every 4 blocks at height 4+, candelabra on the altar dais.

**Look:**

- **The altar dais** on the north side, **outside the fight floor**: it takes the north 4 rows of the inner floor, 3 steps up (quartz stairs), 11 wide. On it the **Sun shrine** (lodestone stand-in, back to the wall), 2 candelabra, and a **torn blue sun banner** hanging behind.
- **The curse is strongest here:** deepslate and blackstone veins over 30 % of the walls and the dais, **radiating from the shrine**. The floor of the fight area: polished diorite with a big **sandstone sun inlay** in the centre (11 across), cracked through by a vein of deepslate tiles (keep it flat!).
- **The dome:** the remaining ring of roof around the hole is quartz with chiseled quartz ribs; broken rib ends stick out over the hole. Chains hang from the ribs (no lanterns on them).
- **Four great windows** high in the walls (east, west, north above the dais), sunglass stand-ins, mostly broken.
- Rubble (cobblestone, calcite chunks) piled in the **corners behind the piers**, never on the fight floor.

**Markers:** connection south (outside the door), east and west (outside the chapel bars). `arena:door` in the south door. `arena:center` at inner (14, 12). `spawn:fallen_paladin` at inner (14, 23), at the foot of the dais steps, **facing north toward the shrine** (he starts kneeling in prayer). `reward_chest` on the dais beside the shrine.

### F. Side chapels (11 × 11 × 14, two variants)

- **Intact:** a small vaulted chapel, a **reliquary** (fletching table stand-in) on a quartz altar, 2 candelabra, sunglass window, a **knight's effigy** (bed stand-in) in the middle, blue sun banners. A **loot chest** at the altar.
- **Collapsed:** the same room with the roof caved in on one side: rubble slope (calcite, cobblestone, gravel), the effigy cracked (no bed, just the quartz base with a broken stone slab), the window blown out, vines and a small azalea. A **loot chest** half-buried in the rubble (reachable).
- **Markers:** one connection on the side facing the crossing. `spawn:cursed_templar_shield` × 1 in each.

### G. Bell tower (9 × 9 × 40)

- A tall square tower of calcite and stone, **stairs spiralling up inside** (quartz stairs and dark oak landings every 8 blocks).
- **Half way up** (height 20): a landing with a broken floor (a 3 × 3 hole) and scaffolding the townsfolk put up.
- **Top (height 32–40):** the belfry: open arches on all four sides, a dark oak bell frame, and the **cracked great bell** (vanilla bell stand-in) hanging from it. A view over the whole cathedral and town.
- **Markers:** connection west (to the nave). `spawn:cursed_templar_halberd` × 1 on the halfway landing. One loot chest in the belfry.

### H. Crypt (21 × 21 × 8, underground)

- Low vaulted halls of **tuff bricks** and **polished deepslate** (older and darker than the cathedral, but lit warm), stone floor.
- **A cross of corridors** (3 wide) with **burial niches** in the walls (1 × 2 alcoves, each with a stone slab and a lit **candle** in blue or yellow; no skeletons).
- In the centre, a small chamber with **the Founder's tomb**: an effigy (bed stand-in) on a large chiseled quartz base, 4 candelabra, and a **reliquary** at its head.
- Water drips: a few **dripstone** and a small puddle (water source in a 1-block hole, not on a walkway).
- **Markers:** the connection at the top of the stairs (pointing up into the nave piece). `spawn:cursed_templar_shield` × 2 in the corridors. 2 loot chests (one in the Founder's chamber, one in a niche).

## 7. How to build and save

Same as the Bandit Fort (Spec 5 §7). In short:

1. Creative superflat world, `/gamerule doDaylightCycle false`, `doMobSpawning false`, `doWeatherCycle false`, `/time set noon`.
2. `/give @s structure_block` and `/give @s structure_void`.
3. Build each piece on its own. Dig 3 layers of foundation first. **The crypt:** build it underground with its ceiling 1 block below the nave's floor level, and save it on its own.
4. **Air vs structure void:** air inside rooms (clears terrain), structure void where the terrain should stay (outside the walls, inside the box).
5. Place markers and stand-ins (§5).
6. Save each piece with a structure block in **Save** mode, name from §3, size = piece size **+3 height**, **Include entities: OFF**. (Headless armor stands in the west front are entities: the coder will add them, so leave them out of the saved file, and **take a screenshot** of where they go.)
7. Files appear in `.minecraft/saves/<world>/generated/crownfall/structures/ruined_cathedral/`.
8. **Screenshots:** each piece from above and two corners; the crossing from the door; the west front from the graveyard.

## 8. Files to deliver

| File | Folder |
|---|---|
| `graveyard.nbt`, `west_front.nbt`, `nave.nbt`, `crossing.nbt`, `chapel_intact.nbt`, `chapel_collapsed.nbt`, `bell_tower.nbt`, `crypt.nbt` | `custom-mod/src/main/resources/data/crownfall/structures/ruined_cathedral/` |
| Screenshots | `art/concepts/ruined_cathedral/` |
| The building world (zipped), optional | `art/builds/ruined_cathedral_world.zip` |

## 9. Concept prompt (optional, for the look)

> Concept illustration of a great white stone cathedral of a sun religion on a green hill above a small medieval town, abandoned and slowly cursed: tall white walls and towers, a huge round rose window with a yellow sun and blue rays, a quarter of it smashed, a broken dome open to the sky with sunlight pouring in, collapsed roof beams, moss and flowering bushes growing inside, dark grey-black veins of corruption spreading over the white stone like cracks, thickest near the altar. A graveyard with a roofed gate in front, a tall bell tower with a cracked bell. Bright storybook fantasy style, sunny, beautiful and sad, blocky voxel look. No skulls, no blood, no dragons, no text.

## 10. Done when

- [ ] Eight `.nbt` files with the exact names from §3, each within its size (+3 foundation) and under 48 × 48 × 48
- [ ] Connection markers in every doorway, arrows pointing out; crypt joined at the nave's stairs
- [ ] All spawn, arena and reward markers from §6 placed and named exactly; Templar markers on the floor, no hand-built armor piles
- [ ] Stand-in blocks only where props go (§5), and used nowhere else
- [ ] Crossing: flat 29 × 25 fight floor, clear height ≥ 16, open 13 × 13 dome, 4 corner piers, one door, no floor lights
- [ ] The curse gets darker toward the altar, as veins, never solid black
- [ ] Light ≥ 11 on every walkable block; no spawners, lava, skulls, soul lanterns, red banners
- [ ] Screenshots saved; art guide §8 checklist ticked

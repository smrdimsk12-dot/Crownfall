# Spec: The Storm Citadel (T6 Shattered Sky dungeon and the Storm Paladin's arena, build plans)

> Asset #72. For the **builders**: the highest ruin of the old sky empire, floating in the Shattered Sky, and the Storm Paladin's arena (Spec 71). Four pieces going **up**: floating stepping islands, a broken aqueduct, the citadel's windy courtyard, and the spire top where the floor breaks apart. The first build that's **all about jumping**.
> Read the Art guide §1–2, the Storm Paladin spec's "What it is", and the Drowned Throne (Spec 51) for a build with a moving arena. Needs the blocks from Spec 76: until the coder sends a build with them, build with the **stand-ins** in §4.

## 1. What it is

Before the realm, a **sky empire** built cities on floating islands: white marble, gold domes, aqueducts carrying water from cloud to cloud. It fell long ago and broke into pieces. The **Storm Citadel** is its last tower, and Seraphine made it hers: a storm circles it forever.

**The story in the build:** **beauty, blown apart.** Elegant white marble and gold, but everything **cracked, tilted and drifting**: arches with no walls, stairs to nowhere, statues missing their heads (cleanly broken off, nothing gory). And one human thing on the spire: Seraphine's **training post**, a battered wooden dummy wearing an old squire's tabard, hacked a thousand times.

- **Tier:** T6. **Where:** the Shattered Sky dimension (floating islands over an endless sky).
- **Four pieces**, one `.nbt` each. Each piece is a **cluster of floating islands**: there's no ground, so everything outside the islands is **air** (not structure void: the sky must stay clear).

## 2. Site plan (side view: the player climbs up and north)

```
                                                        D  THE SPIRE TOP (arena)  37 × 37
                                                    ____/
                                 C  THE COURTYARD  ___/     33 × 33
                    ___________/
     B  BROKEN AQUEDUCT  ___/       13 × 45
  __/
 A  SKY STEPS    21 × 33 (a stair of floating islands)
```

## 3. The pieces

Sizes are W (east–west) × D (north–south) × H.

| Piece | Structure name | Size (W×D×H) | Connections |
|---|---|---|---|
| A Sky steps | `crownfall:storm_citadel/sky_steps` | 21 × 33 × 30 | South (low, the arrival island), north (high) |
| B Broken aqueduct | `crownfall:storm_citadel/aqueduct` | 13 × 45 × 20 | South, north |
| C The courtyard | `crownfall:storm_citadel/courtyard` | 33 × 33 × 24 | South, north (the spire stair) |
| D The spire top | `crownfall:storm_citadel/spire_top` | 37 × 37 × 30 | South |

All inside the 48 × 48 × 48 structure block limit.

### Block palette

| Use | Blocks (or stand-in) |
|---|---|
| **Islands** (the rock under the ruins) | **Cloudstone** (pale grey-blue rock: stand-in **tuff**), **sky moss** on the tops (stand-in **moss block**), hanging **roots** and **vines** under them |
| **Buildings** | **Sky marble** (stand-in **calcite**), **sky marble bricks** (stand-in **quartz bricks**), **gilded sky bricks** (stand-in **smooth sandstone**, used for trim only), **polished** and **chiseled** quartz |
| **Domes and windows** | **Storm glass** (stand-in **light blue stained glass**) and panes; dome frames of **quartz pillar** |
| **Water** | The aqueduct's channel: **water** (a thin stream), spilling off the broken ends as waterfalls |
| **Light** | **Lanterns**, **sea lanterns** set in the floors (sky-lights), **end rods** as lightning rods on the spire |
| **Colour** | **Light blue** and **white** banners, torn; **gold** only as the gilded-brick stand-in |

**Not allowed:** skulls, spawners, soul fire, red banners, gold blocks, dragon shapes, **wings on statues** (the statues are knights and sky-folk with cloaks, no wings).

**Light rule:** light **10 or more** on every walkable block.

**The jumping rule (most important):** a beginner must be able to make **every** jump. The biggest gap is **3 blocks across on the same level**, or **2 across and 1 up**. Never both further and higher. Every landing is at least **2 × 2**. Where a fall would be long, put a **safety island** 4–6 blocks below (with a ladder or a stair back up).

## 4. Markers and stand-ins

| Marker | How | Meaning |
|---|---|---|
| Connection | **Magenta glazed terracotta** at the centre of each island edge that leads to another piece, arrow pointing out | Jigsaw connection |
| Mob spawn | Structure block in **Data mode** | `spawn:storm_paladin`, `spawn:sky_harpy`, `spawn:storm_elemental` |
| Arena | Data mode | `arena:door`, `arena:center`, `reward_chest` |
| Platform | Data mode `platform:1` to `platform:7` at the centre of each floor section of the spire top (§5 D) | The code moves these sections in phase 2 |
| Seam | **Cyan glazed terracotta** | The cracks between the platforms: the code removes these blocks in phase 2 |
| Wind | Data mode `wind` | Where the code blows the player sideways (courtyard) |
| Loot chest | An empty **chest** | Filled by the code |

**Until Spec 76's blocks exist**, build with the stand-ins in §3 and write down which means what in `storm_citadel_standins.txt`. Use each stand-in **only** for its one meaning.

## 5. Piece by piece

### A. Sky steps (21 × 33 × 30)

- An **arrival island** at the south (9 × 9, low) with a broken **gate arch** (sky marble, 5 wide) and a torn light-blue banner.
- Then a **stair of floating islands** climbing north and up: **9 small islands** (2 × 2 to 4 × 4 tops, each with a lumpy cloudstone bottom 2–4 deep and roots hanging), each a jump from the last (follow the jumping rule).
- On some islands, a **piece of the old city**: a fallen column, a bench, a dry fountain, a headless statue of a sky-citizen in a long cloak.
- A **safety island** 5 below the middle of the stair, with a ladder back up.
- **Markers:** connections south (the arrival island) and north (the last island). `spawn:sky_harpy` × 2 (on two islands' columns). 1 loot chest on the safety island.

### B. Broken aqueduct (13 × 45 × 20)

- A long **aqueduct bridge** of sky marble arches (each arch 5 wide, 8 tall), with a **water channel** 1 wide along the top and a **walkway** 2 wide beside it.
- It's broken in **3 places**: gaps of 2 and 3 blocks (the jumping rule), the water **spilling** off each broken end as a waterfall into the sky.
- One section **tilted** 1 block down (stairs) as if it's sagging.
- Halfway, a small **pump house** (5 × 5, a storm glass dome) where the player can rest.
- **Markers:** connections south and north. `spawn:storm_elemental` × 1 (over the longest gap), `spawn:sky_harpy` × 2 (on the arches). 1 loot chest in the pump house.

### C. The courtyard (33 × 33 × 24)

- The citadel's **courtyard**: a big island with a square courtyard 21 × 21 in sky marble, ringed by a **colonnade** (half the columns fallen).
- **Harpy nests** on the colonnade roof: big round nests of hay and **sticks** (spruce fences and trapdoors), with **shiny things** the harpies stole (lanterns, a bell, a golden-looking pot).
- In the middle, a **wind well**: a round opening in the floor (3 across, with a low wall) where the storm's wind blows up: `wind` marker in it.
- **The garden**: one corner with planters of sky moss and white flowers (lilies of the valley, oxeye daisies): someone used to look after it.
- On the north side, the **spire stair**: a spiral stair 3 wide going up the outside of a broken tower to the north edge (the connection to D).
- **Markers:** connections south and north. `spawn:sky_harpy` × 3 (the nests), `spawn:storm_elemental` × 1 (over the wind well). 2 loot chests (one in a nest, one in the garden shed).

### D. The spire top (37 × 37 × 30): the arena

1. **The tower's broken top**, a round platform **31 across** at the top of the piece, on a column of ruined tower below (the spire stair arrives at the south edge).
2. **The fight floor:** the round platform is **flat** (full blocks: sky marble tiles), split into **7 sections**: a round centre (9 across) and **6 wedges** round it, like a cut pie. Each section has a `platform:N` marker in its middle (the centre is `platform:1`). The **seams** between the sections are lines of **cyan glazed terracotta** 1 wide, in the floor, flush (the code removes them in phase 2 and moves the wedges apart and up and down).
3. **Lightning rods:** 6 tall **end rods** on marble posts (5 tall) round the edge, one per wedge, outside the fight floor's edge (the code strikes them).
4. **No walls**: a low parapet (1 block of sky marble walls) round the edge, broken in places. The sky all round.
5. **Seraphine's training post**: on the north edge, outside the floor, a battered **wooden dummy** (a fence post, a hay bale body, a target block head) wearing a **squire's tabard** (a blue banner hung on it) and covered in cuts (just the idea: a few stripped logs and trapdoors around its base like chips). Beside it a weapon rack (item frames: screenshot) and a bucket.
6. **The entrance**: the top of the spire stair on the south edge, with an arch 3 wide: `arena:door` in it (the code closes it with a wall of wind).
7. **The fair rule:** in phase 2 the code moves the wedges at most **2 blocks** apart and **2 blocks** up or down: build nothing on the wedges that would block a jump (no posts or decorations on the fight floor at all).

**Markers:** connection south. `arena:door` in the arch, `arena:center` on the centre section, `spawn:storm_paladin` on the north wedge facing south, `platform:1` to `platform:7`. `reward_chest` behind the training post.

## 6. How to build and save

1. Creative world in **the void** (a superflat world with the "the void" preset), `/gamerule doDaylightCycle false`, `doMobSpawning false`, `doWeatherCycle false`, `/time set noon`.
2. `/give @s structure_block`.
3. Build each piece on its own, high up (y 150 or more).
4. Air everywhere outside the islands. **No structure void** in this build: the sky must stay empty.
5. Markers and stand-ins (§4).
6. **Test every jump** in survival mode. If you miss one twice, make it easier.
7. Save each piece in **Save** mode, name from §3, **Include entities: OFF**.
8. Files appear in `.minecraft/saves/<world>/generated/crownfall/structures/storm_citadel/`.
9. **Screenshots:** each piece from the side (so the islands and gaps show), the courtyard from above, the spire top from above with the seams visible, the training post.

## 7. Files to deliver

| File | Folder |
|---|---|
| `sky_steps.nbt`, `aqueduct.nbt`, `courtyard.nbt`, `spire_top.nbt` | `custom-mod/src/main/resources/data/crownfall/structures/storm_citadel/` |
| `storm_citadel_standins.txt` and the screenshots | `art/review/` |

## 8. Done when

- [ ] Every jump passes the jumping rule (tested in survival); safety islands under the long falls
- [ ] The spire top is flat, 31 across, in 7 sections with cyan seams and the `platform` markers; nothing built on the fight floor
- [ ] Elegant white and gold, broken and drifting; no wings on statues; light 10+ everywhere walkable
- [ ] The training post with the squire's tabard is there
- [ ] 4 files named as in §3; nothing on the not-allowed list

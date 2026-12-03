# Spec: The Hollow Necropolis (T6 dungeon and the Hollow King's arena, build plans)

> Asset #67. For the **builders**: the tomb of every king who swore a false oath, deep under the world, and the Hollow King's arena (Spec 66). Four pieces: a long descent, a hall of tombs, a bridge of lanterns over a chasm, and the King's Crypt. It's the **darkest** place in the pack, and it still has to **glow**: deep indigo and teal, never black.
> Read the Art guide §1–2, the Hollow King spec's "What it is", and the Ruined Cathedral (Spec 13) for how a big arena build works. Needs the blocks from Spec 70: until the coder sends a build with them, build with the **stand-ins** in §4.

## 1. What it is

A city of tombs carved under the Deep Dark. Every king in the old realm who broke an oath was buried here, each under a **statue of himself** looking proud. Then the Hollow Host moved in, and Ser Hollin sat down on the throne at the bottom to guard them all.

**The story in the build:** **pride, buried.** Big proud statues of kings with **cracked faces**, grand stairs going down into the dark, gold leaf flaking off the walls. Teal **crypt-lights** everywhere (the dead's own light), cobwebs, dust. And at the very bottom one honest thing: **Hollin's old camp-bed**, a soldier's cot set up behind the throne, never used.

- **Tier:** T6. **Where:** the Deep Dark layer of the Overworld (deepslate, near ancient cities), reached through a sealed door.
- **Four pieces**, one `.nbt` each. The pieces go **down**: each one starts lower than the last.

## 2. Site plan (side view, the player goes down and north)

```
  S (surface tunnel)
   \  A  THE DESCENT        17 × 41, 30 down
    \___________
                \   B  HALL OF FALSE KINGS     31 × 45
                 \____________________________
                                               \  C  LANTERN BRIDGE   13 × 41 over a chasm
                                                \______________
                                                                \   D  THE KING'S CRYPT (arena)  41 × 41
```

## 3. The pieces

Sizes are W (east–west) × D (north–south) × H. **No foundation** this time: the pieces are underground, so fill **all the space round the rooms with deepslate** up to the edge of the box (the code places them inside the rock).

| Piece | Structure name | Size (W×D×H) | Connections |
|---|---|---|---|
| A The Descent | `crownfall:necropolis/descent` | 17 × 41 × 34 | Top south (the sealed door), bottom north |
| B Hall of False Kings | `crownfall:necropolis/hall_of_kings` | 31 × 45 × 22 | South, north |
| C Lantern Bridge | `crownfall:necropolis/lantern_bridge` | 13 × 41 × 40 | South, north |
| D The King's Crypt | `crownfall:necropolis/kings_crypt` | 41 × 41 × 26 | South |

All inside the 48 × 48 × 48 structure block limit.

### Block palette

| Use | Blocks (or stand-in) |
|---|---|
| **Walls and floors** | **Bone-brick** (ivory stone: stand-in **end stone bricks**), **tomb slate** (stand-in **deepslate tiles**), **polished deepslate**, **deepslate bricks** |
| **Trim** | **Chiseled** tomb slate (stand-in **chiseled deepslate**), **dull gold leaf** (stand-in **yellow terracotta**, used in thin lines only), **dark oak** for doors |
| **Light** | **Crypt-lights** (stand-in **sea lanterns**), **crypt-light lanterns** on chains (stand-in **lanterns**: the coder recolours them teal), **candles** (white, in groups), **braziers** in the arena (stand-in **campfires**, lit) |
| **Statues** | Built of **polished andesite**, **stone** and **stone brick** stairs and walls, faces of **chiseled stone**; crowns of **yellow terracotta** with a missing point |
| **Decay** | **Cobwebs** (a few), **cracked deepslate bricks**, **gravel** and **suspicious gravel** piles, **sculk** patches at the edges (it's the Deep Dark) |
| **Colour** | **Purple** and **blue** banners, faded (the old realm's colours), **amethyst clusters** in cracks for sparkle |

**Not allowed:** skulls, bones, bone blocks, spawners, soul fire, red banners, gold blocks (use the yellow terracotta stand-in), dragon shapes, **anything gory**. The statues' faces are cracked, never horrible.

**Light rule:** light **8 or more** on every walkable block (it's T6 and creepy, but it glows). In the King's Crypt, light **10 or more** with the braziers lit (the code puts them out in phase 2: that's the point).

## 4. Markers and stand-ins

| Marker | How | Meaning |
|---|---|---|
| Connection | **Magenta glazed terracotta** in the floor at the centre of each opening, arrow pointing out | Jigsaw connection |
| Mob spawn | Structure block in **Data mode** | `spawn:hollow_king`, `spawn:hollow_knight`, `spawn:hollow_squire`, `spawn:crypt_lantern`, `spawn:grave_hound` |
| Arena | Data mode | `arena:door`, `arena:center`, `reward_chest` |
| Throne | Data mode `throne` on the throne's seat block | Where the code seats the Hollow King before the fight |
| Brazier | Data mode `light:brazier` on the block **under** each arena campfire | The code puts them out and the player relights them |
| Sealed door | **Iron bars** | The code removes them (the top of A, and the exit behind the throne) |
| Loot chest | An empty **chest** | Filled by the code |

**Until Spec 70's blocks exist**, build with the stand-ins in §3 and write down which stand-in means what (for example "end stone bricks = bone-brick") in `necropolis_standins.txt`. Use each stand-in **only** for its one meaning.

## 5. Piece by piece

### A. The Descent (17 × 41 × 34)

- A **grand staircase** going straight down north, 7 wide, between tall walls of bone-brick, **30 blocks down** over the 41 blocks of length, with **3 landings** (5 deep each).
- At the top (south), a **sealed door**: a big arch 5 wide × 7 tall closed with **iron bars** (the code opens it when the player has the Shard of Water).
- On each landing, two **statues of kneeling knights** (3 tall) facing the stair, their swords point-down, and a **crypt-light** hanging over them.
- Along the walls, every 4 blocks, a **niche** with a stone urn (a decorated pot) and a candle.
- The ceiling high and **vaulted** (stairs upside down), dark slate with gold-leaf lines.
- **Markers:** connection at the top (south) and bottom (north). `spawn:hollow_squire` × 2 on the second landing, `spawn:grave_hound` × 2 on the third. 1 loot chest in a niche on the first landing.

### B. Hall of False Kings (31 × 45 × 22)

- A long **gallery** 15 wide down the middle, with **8 tombs** in alcoves along the sides (4 a side, each 5 × 5).
- Each tomb: a **stone sarcophagus** (a 3 × 1 × 1 box of polished deepslate with a slab lid) and behind it a **statue of the king** (5 tall: robes, a crown with one point missing, a **cracked face**: one face block replaced with a cracked one). Each statue holds something different: a sword, a scroll, a scale, a goblet, a key, a book, an orb, nothing (empty hands). The **eighth tomb is empty**, its statue missing, a dusty space waiting (for Caedmon).
- Down the middle a **runner** of purple carpet, torn in places, and **crypt-light** pillars every 6 blocks.
- The ceiling 16 high with **hanging lanterns on long chains**.
- **Markers:** connections south and north. `spawn:hollow_knight` × 2 (standing guard at the north end, either side of the door), `spawn:hollow_squire` × 2 (among the tombs), `spawn:crypt_lantern` × 2 (high up). 2 loot chests (in two tombs, behind the sarcophagi).

### C. Lantern Bridge (13 × 41 × 40)

- A **chasm** that goes down out of sight (the piece's bottom is the bottom of the void: fill the lowest 4 layers with **deepslate** and **sculk**, so it's dark but not empty).
- Over it, a **narrow stone bridge** 3 wide, 41 long, with **no railings**, at the top of the piece (y 30 from the bottom). It **sags** 1 block in the middle (stairs and slabs).
- Hanging over the chasm on chains from the ceiling: **lanterns** (crypt-light lanterns) every 4 blocks either side of the bridge, at different heights, so the bridge is lit from all round and the depth below glows teal in places (crypt-lights on ledges far below).
- Halfway, a small **round landing** (5 across) with a statue of a **knight holding a lantern up**, to rest.
- **Markers:** connections south and north. `spawn:crypt_lantern` × 4 (over the chasm, either side of the bridge), `spawn:grave_hound` × 1 on the landing. No chests.
- **Fair rule:** the bridge is always 3 wide; the crypt-lanterns are pushed by the code to stay **off** the bridge.

### D. The King's Crypt (41 × 41 × 26): the arena

1. **A round crypt** 35 across inside, with a **domed ceiling** 22 high, built of bone-brick with tomb-slate ribs.
2. **The fight floor:** a flat circle **29 across**, polished deepslate with a big inlaid **compass star** of bone-brick (8 points) and a ring of tomb-slate at its edge. **Completely flat** (full blocks).
3. **Six braziers** round the edge of the floor, evenly spaced, each a **campfire** on a 1-block bone-brick plinth with a `light:brazier` marker under it. The player must be able to reach and relight every one (no plinth higher than 1 block).
4. **The throne** on the north side, **outside the fight floor**, on a dais 3 steps up, 9 wide: a huge **stone throne** (7 wide, 9 tall: stairs and walls of tomb slate, a high back with a low stone crown carved at the top), the `throne` marker on its seat. Either side, a **statue** of a knight (Hollin's old order) with its shield.
5. **Behind the throne**, through a low arch, **Hollin's cot**: a small soldier's corner 5 × 4, a **plain bed** (a white bed), a lantern, a stool, a folded blue cloak (blue carpet), a **lectern with a book** (his letters), everything neat. Then the exit, sealed with **iron bars** (the code opens it after the fight).
6. **The entrance** in the south, an arch 5 wide × 7 tall: `arena:door` in it (the code seals it with iron bars during the fight).
7. Round the walls, above head height, **niches** with crypt-lights and urns; between them **faded purple banners**.

**Markers:** connection south. `arena:door` in the entrance, `arena:center` at the centre of the floor. `spawn:hollow_king` on the `throne` (he starts seated: the marker on the seat is enough). `reward_chest` beside Hollin's cot.

## 6. How to build and save

1. Creative superflat world, `/gamerule doDaylightCycle false`, `doMobSpawning false`, `/time set midnight` (to judge the light).
2. `/give @s structure_block`. No structure void needed: every piece is solid rock round the rooms.
3. Build each piece on its own, inside a deepslate block the size of the piece.
4. Markers and stand-ins (§4).
5. Check the light with F3 (or a light-level mod): 8+ walkable, 10+ in the crypt.
6. Save each piece in **Save** mode, name from §3, **Include entities: OFF**.
7. Files appear in `.minecraft/saves/<world>/generated/crownfall/structures/necropolis/`.
8. **Screenshots:** the Descent from the top; the Hall from its south door; the bridge from the south end; the crypt from the entrance and from the throne; Hollin's cot.

## 7. Files to deliver

| File | Folder |
|---|---|
| `descent.nbt`, `hall_of_kings.nbt`, `lantern_bridge.nbt`, `kings_crypt.nbt` | `custom-mod/src/main/resources/data/crownfall/structures/necropolis/` |
| `necropolis_standins.txt` and the screenshots | `art/review/` |

## 8. Done when

- [ ] It's dark, grand and sad, and it **glows**: teal crypt-lights, never pitch black; light as in §3
- [ ] The eight kings' statues with cracked faces, the eighth tomb empty
- [ ] The bridge is 3 wide all the way; the crypt floor flat, 29 across, six reachable braziers
- [ ] Hollin's cot behind the throne, neat and plain
- [ ] Nothing on the not-allowed list (no bones or skulls anywhere); 4 files named as in §3

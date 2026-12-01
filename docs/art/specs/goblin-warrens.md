# Spec: The Goblin Warrens (T1 dungeon, build plans)

> Asset #34. For the **builders**: the underground home of the Goblins (Spec 9). Unlike the fort and the cathedral, the Warrens are **random**: the game snaps tunnels and rooms together in a different layout every time, like LEGO. So the pieces are small, and **every doorway must be exactly the same size** (§3). Funny and messy, not scary.
> Read the Art guide §1–2. Markers and save steps as in the Bandit Fort (repeated in short in §5 and §7).

## 1. What it is

Goblins dig into the side of a hill under T1 country, and fill the tunnels with **everything they've stolen**: pots, pans, cart wheels, a scarecrow, a church bell, a whole wardrobe. They light it with stolen lanterns and candles, sleep in piles of straw, and grow mushrooms. It's a **junk-shop maze**: the player should laugh at what they find, and then get swarmed.

- **Tier:** T1. **Where:** under hills in the Overworld; the entrance is a hole in a hillside.
- **Built from 14 small pieces** (14 `.nbt` files). The game picks and joins them: a typical warren is 8–15 pieces.
- **Light:** goblins see in the dark, but the player doesn't. Light level **9 or more** on every walkable block (a bit darker than the fort: it's a cave, but never pitch black).

## 2. How random pieces work (read this first)

1. Every piece has **doorways** where other pieces can join. The game picks a piece that has a matching doorway and lines them up.
2. That only works if **every doorway is the same**: **3 wide × 4 tall**, its floor at the **piece's floor level**, in the **middle** of a side.
3. Each doorway gets a **connection marker** (magenta glazed terracotta, in the floor in the middle of the doorway, the arrow pointing **out** of the piece). The coder sets up the joins from those.
4. A doorway that doesn't get a piece joined to it is filled in by the game, so leave the doorway **open** (air) in your build.
5. **Don't build anything outside the piece's box**, and keep 1 block of the box free round the outside of the tunnel walls (so two pieces don't overlap).

## 3. The pieces

All sizes are W × D × H **without** foundation (these are underground: no foundation needed). Every doorway 3 wide × 4 tall.

| # | Piece | Structure name | Size (W×D×H) | Doorways |
|---|---|---|---|---|
| 1 | **Entrance** | `crownfall:goblin_warrens/entrance` | 13 × 15 × 12 | One hole in the hill (south, at the top), one tunnel doorway (north, at the bottom) |
| 2 | Tunnel, straight | `.../tunnel_straight` | 7 × 9 × 6 | South, north |
| 3 | Tunnel, bend | `.../tunnel_bend` | 7 × 7 × 6 | South, east |
| 4 | Tunnel, T-junction | `.../tunnel_t` | 9 × 7 × 6 | South, east, west |
| 5 | Tunnel, crossroads | `.../tunnel_cross` | 9 × 9 × 6 | All four |
| 6 | Tunnel, slope down | `.../tunnel_slope` | 7 × 13 × 10 | South (top), north (4 blocks lower) |
| 7 | Dead end with a trap | `.../dead_end` | 7 × 7 × 6 | South |
| 8 | Sleeping den | `.../den` | 13 × 13 × 7 | South, north |
| 9 | Mushroom farm | `.../mushroom_farm` | 15 × 11 × 8 | South, east |
| 10 | Kitchen | `.../kitchen` | 13 × 11 × 7 | South, west |
| 11 | Junk hoard | `.../junk_hoard` | 15 × 15 × 10 | South, east, west |
| 12 | Lookout well | `.../lookout_well` | 9 × 9 × 14 | South (at the bottom) |
| 13 | Drummers' stage | `.../drum_stage` | 15 × 13 × 9 | South, north |
| 14 | **The Big Heap** (the final room) | `.../big_heap` | 29 × 29 × 16 | South only |

The coder makes sure the Entrance comes first and the Big Heap last.

## 4. Block palette

| Use | Blocks |
|---|---|
| **Tunnels** | Dug through **dirt**, **coarse dirt**, **rooted dirt** and **stone** (mix, natural-looking), floors of packed **mud**, **dirt path** and **gravel** |
| **Goblin supports** | **Spruce** and **stripped spruce** logs and fences as wonky props, **not straight**: lean them, mix heights, nail on bits of **planks** |
| **Stolen stuff (the fun part)** | **Barrels**, **composters**, **cauldrons**, **decorated pots**, **flower pots** (empty), **bells**, **lecterns**, **looms**, **grindstones**, **anvils** (chipped), **cart wheels** (**daylight detectors** stood on their side), **armor stands** (screenshot only, see §7), **beds** (all colours, mismatched), **carpets** (mismatched), **banners** (village colours, **never** red bandit banners), **paintings** on walls, a **jukebox** |
| **Light** | **Lanterns** hung on fences and chains, **candles** in clusters (all colours), **jack o'lanterns** (stolen pumpkins), a few **torches** jammed in the walls. Never soul lanterns |
| **Mushrooms** | **Brown and red mushroom blocks**, **mushroom stems**, small mushrooms, **mycelium** in the farm |
| **Goblin mess** | **Hay bales** (beds), **scaffolding**, **cobwebs** (a few in corners), **dead bushes** and **brown carpet** for mess (no bones: keep it friendly) |

**Not allowed:** lava, fire on the floor, skulls/heads, spawners, bones, soul blocks, gold blocks, dragon shapes, red banners.

## 5. Markers

| Marker | How | Meaning |
|---|---|---|
| **Connection** | Magenta glazed terracotta in the floor, middle of each doorway, arrow pointing out | Where pieces join |
| **Mob spawn** | Structure block in **Data mode** | `spawn:goblin_cutter`, `spawn:goblin_slinger`, `spawn:goblin_drummer` |
| **Arena** | Data mode | `arena:door`, `arena:center`, `reward_chest` (the Big Heap only) |
| **Loot chest** | An empty **chest** | Filled by the code |
| **Trap** | Data mode `trap:net` or `trap:pot` | The code drops a net (slowness) or a pot on the player's head (a little damage and a funny sound) |

## 6. Piece by piece

### 1. Entrance (13 × 15 × 12)

- A **hole in a hillside**: the top 6 blocks of the piece are the hill (grass, dirt, stone, a bush), with a **round hole** 3 wide × 4 tall in the south face, framed by **wonky spruce logs** and a **stolen door** leaning beside it (a door block, open).
- A sign of goblins outside: a **washing line** (fences with **white and coloured carpets** hanging off them as laundry), a pile of stolen **pumpkins**.
- Inside, a **slope down** (dirt path and coarse dirt steps, full blocks and slabs) 6 blocks to the tunnel doorway at the bottom, north side.
- **Markers:** connection south (outside the hole, at the hill's foot) and north (the bottom doorway). `spawn:goblin_slinger` × 1 (a lookout on a ledge inside).

### 2–6. Tunnels

- Rough round-ish tunnels, **3 wide × 4 tall inside** (the doorway size), walls 2 thick (dirt, stone, rooted dirt mix), floors mud and dirt path.
- **Spruce props** every 4 blocks (two posts and a beam), some leaning.
- Junk on the walls: a **painting**, a **lantern** on a fence, a **flower pot**, an **item frame** (empty).
- Each tunnel piece gets **one funny detail**: a scarecrow (a fence post, a hay bale body, a carved pumpkin head) in the straight; a **sign** pointing two ways in the T-junction ("<- THIS WAY", "THAT WAY ->"); a **bell** hung from a beam at the crossroads; a **mine cart rail** going nowhere in the slope.
- **Markers:** the connections. `spawn:goblin_cutter` × 1 in the straight and the crossroads.

### 7. Dead end with a trap (7 × 7 × 6)

- A short tunnel ending in a **pile of shiny junk** (a cauldron, a bell, an anvil) and **a chest** on top. It's bait: a `trap:pot` above the chest and `trap:net` in front.
- **Markers:** connection south. 1 loot chest (real loot: it's bait, but fair).

### 8. Sleeping den (13 × 13 × 7)

- A round room with **nests**: piles of **hay bales** and mismatched **carpets** and **beds**, a stolen wardrobe (**barrels** stacked 2 high with a **trapdoor** door).
- Candles everywhere. A **jukebox** on a barrel.
- **Markers:** connections. `spawn:goblin_cutter` × 2 (asleep: the code makes them wake when the player comes close), 1 loot chest under a nest.

### 9. Mushroom farm (15 × 11 × 8)

- A long low cave with a floor of **mycelium**, small **mushrooms**, two **giant mushrooms** (brown and red, 5 tall) and a **water** channel (1 wide, 1 deep, along one wall).
- Goblin farming tools: **composters**, a **hoe** in an item frame, **buckets** (cauldron), a wheelbarrow (a **cauldron** on two **daylight detectors** as wheels).
- **Markers:** connections. `spawn:goblin_slinger` × 1 on a mushroom top.

### 10. Kitchen (13 × 11 × 7)

- A **smoker**, a **campfire** (unlit: no fire!) with a **cauldron** over it, a **long table** (spruce slabs on fences) with **stolen plates** (white carpets) and **cakes** (half-eaten: use the block states).
- A **pantry** of barrels and stacked **hay**; hanging **lanterns**.
- **Markers:** connections. `spawn:goblin_cutter` × 2 at the table, 1 loot chest in the pantry.

### 11. Junk hoard (15 × 15 × 10)

- A tall cave **piled high** with stolen stuff in heaps (2–5 blocks high): **barrels, composters, looms, grindstones, a bell, anvils, lecterns, decorated pots, chests** (only 2 are real loot chests: the rest are **barrels**), with **paths** winding between the heaps.
- A **wobbly scaffolding tower** in the middle with a lantern on top.
- **Markers:** connections. `spawn:goblin_slinger` × 2 on top of heaps, `spawn:goblin_cutter` × 1, 2 loot chests hidden in the heaps (reachable).

### 12. Lookout well (9 × 9 × 14)

- A round shaft going **up** to the surface (open at the top: the goblins' chimney and lookout), a **ladder** and **scaffolding** to climb it, a **lantern** on a chain as the well's bucket.
- At the bottom, a tiny room with a **rope bed** (white bed) and a stolen **telescope** (a **lightning rod** on its side on a fence).
- **Markers:** connection south (bottom). `spawn:goblin_slinger` × 1 halfway up, 1 loot chest at the top on a ledge.

### 13. Drummers' stage (15 × 13 × 9)

- A cave with a **raised stage** (spruce planks, 1 high) at the east side, **drums** (note blocks and barrels on their side), stolen **banners** hung behind like a backdrop, and **benches** (spruce stairs) facing it.
- **Markers:** connections. `spawn:goblin_drummer` × 1 on the stage, `spawn:goblin_cutter` × 2 on the benches. Kill the drummer first: the stage is the goblins' "heart".

### 14. The Big Heap (29 × 29 × 16): the final room

The goblins' treasure cave, where the whole warband piles in. It works like an arena: the doors close and goblins pour in from holes in the walls.

**Hard rules:**

1. **A flat fight floor 21 × 21** in the middle: full blocks only, no slabs, carpets, heaps or holes on it (dirt path, mud, coarse dirt).
2. **Clear height at least 8** above the fight floor.
3. **Six goblin holes** in the walls round the floor, 3 wide × 3 tall, 2 blocks deep (dead ends): the goblins come out of these. A `spawn:` marker in each.
4. **One entrance** (south doorway), `arena:door` in it.
5. **Light 9+** on the fight floor: lanterns on chains hanging from the ceiling, candle clusters on the heaps round the edge.

**Look:** the floor surrounded by **the biggest junk heaps yet** (up to 8 high) round the walls, and in the north, on top of the biggest heap, **the goblins' throne**: a stolen **church pew** (spruce stairs) with a **cauldron** "crown" (on its top) and a **bell** hanging over it. The `reward_chest` sits on the throne heap. Stolen village banners hang from the ceiling everywhere.

**Markers:** connection south. `arena:door` in the doorway, `arena:center` in the middle of the floor. In the six holes: `spawn:goblin_cutter` × 3, `spawn:goblin_slinger` × 2, `spawn:goblin_drummer` × 1. `reward_chest` on the throne heap. A **free spot 5 × 5** in front of the throne heap (on the fight floor's north edge): data mode `spawn:goblin_boss`, for a goblin chief the coder may add later.

## 7. How to build and save

1. Creative superflat world, `/gamerule doDaylightCycle false`, `doMobSpawning false`. These pieces are **underground**, so build each one inside a big solid block of **stone** you place first, and you'll see the walls as they'll be in game.
2. `/give @s structure_block` and `/give @s structure_void`.
3. **Air** inside the tunnels and rooms; the solid walls (2 thick) in the piece; **structure void** outside the walls inside the box (corners), so the hill's own rock stays.
4. **Check every doorway** with a 3 × 4 frame of glass you lay against it: exactly the same size, floor at the piece's floor level, middle of the side.
5. Save each piece in **Save** mode, name from §3, **Include entities: OFF** (paintings and item frames are entities: screenshot where they go, and the coder adds them).
6. Files appear in `.minecraft/saves/<world>/generated/crownfall/structures/goblin_warrens/`.
7. **Screenshots:** each piece from above (with the ceiling removed in a copy, or in spectator mode) and from the doorway.

## 8. Files to deliver

| File | Folder |
|---|---|
| The 14 `.nbt` files, named as in §3 | `custom-mod/src/main/resources/data/crownfall/structures/goblin_warrens/` |
| The screenshots | `art/review/` |

## 9. Done when

- [ ] Every doorway exactly 3 wide × 4 tall, centred, at floor level, with a connection marker pointing out
- [ ] Nothing built outside the box; walls 2 thick; structure void outside them
- [ ] Every piece has at least one funny stolen-junk detail
- [ ] The Big Heap's hard rules 1–5 checked in game
- [ ] Light 9+ everywhere walkable; nothing on the not-allowed list; 14 files named and saved as in §3

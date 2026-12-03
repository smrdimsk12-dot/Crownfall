# Spec: The Great Forge (T4 boss arena, build plans)

> Asset #43. For the **builders**: Forgefather's arena in the heart of the Emberforge Highlands, the dwarves' greatest forge hall. **Three pieces**: the Hall of Ancestors (the approach), the Great Forge (the arena) and Brannoc's Workshop (the quiet room after the fight). Like the Heartwood Glade (Spec 33), but made of stone, bronze and fire.
> Read the Art guide §1–2 and the Forgefather spec's "What it is" (Spec 42). Markers and saving as in the Bandit Fort, the Cathedral and the Glade.

## 1. What it is

The Great Forge is a **colossal hall carved inside a mountain**, where the dwarves of the Deepforge Clans once made their finest work. The Crown of Dawn was forged here. Rivers of lava run in stone channels across the floor to heat the anvils. Brannoc stayed when the others left. Now the forge has gone wild: the channels overflow when he strikes.

**The story in the build:** this was a place of **pride and craft**: huge statues of dwarven ancestors, beautiful bronze work, clan banners, tools hung neatly in rows. Now it's dark with soot, tools are scattered, banners scorched, and the lava has broken out of its channels in places. **Brannoc's workshop** at the back is the only place still neat: the place where he made the Crown, and where he started the ring he never finished.

- **Tier:** T4. **Where:** inside a mountain in the Emberforge Highlands (the coder places it).
- **Built from 3 pieces.** Until the Emberforge blocks (Spec 46) exist in the game, build with the **stand-ins** in §3.

## 2. Site plan

```
                     N
            ┌─────────────────┐
            │ D  BRANNOC'S    │   15 × 13 (behind the arena; opens after the fight)
            │    WORKSHOP     │
            └────────┬────────┘
                     │ a bronze door 3 wide, sealed during the fight
     ┌───────────────┴───────────────┐
     │                               │
     │      C  THE GREAT FORGE       │   45 × 45 (the arena)
     │   the great anvil and the     │
     │   lava channels               │
     │                               │
     └───────────────┬───────────────┘
                     │ a great gate 5 wide
            ┌────────┴────────┐
            │ B  HALL OF      │   15 × 35 (approach, statues)
            │    ANCESTORS    │
            └────────┬────────┘
                     S
```

| Piece | Structure name | Size (W×D×H) | Connection points |
|---|---|---|---|
| B Hall of Ancestors | `crownfall:great_forge/hall_of_ancestors` | 15 × 35 × 20 | South (the mountain tunnel), north (the arena) |
| C The Great Forge | `crownfall:great_forge/forge` | 45 × 45 × 40 | South (the hall), north (the workshop) |
| D Brannoc's Workshop | `crownfall:great_forge/workshop` | 15 × 13 × 10 | South (the arena) |

All underground: no foundation. Walls are **rock**: build each piece inside a solid block of stone (as in the Goblin Warrens, Spec 34), and use **structure void** outside the walls.

## 3. Block palette

| Use | Blocks (stand-ins until Spec 46 exists) |
|---|---|
| **Basalt stone** (the mountain and the dwarves' main building stone) | **Polished basalt**, **basalt**, **smooth basalt**, **polished blackstone bricks**; stand-in for Spec 46's basalt bricks: **polished blackstone bricks** |
| **Dwarven bronze** (trim, doors, pillars' rings, statues' details) | Stand-in: **cut copper** (and **waxed** cut copper, so it doesn't turn green), **copper blocks**, **lightning rods** as bronze spikes |
| **Ember ore** | Stand-in: **magma blocks**, sparingly, in the walls as glowing veins |
| **Floors** | **Polished blackstone**, **chiseled polished blackstone** for patterns |
| **Fire and light** | **Lava** (only in the channels and falls, see §4), **campfires**, **lanterns**, **shroomlights** behind bronze grilles, **magma blocks** |
| **Craft** | **Anvils**, **smithing tables**, **blast furnaces**, **grindstones**, **chains**, **barrels**, **cauldrons** (with lava in some) |
| **Cloth** | **Banners**: dwarven clan colours: **orange and black**, **brown and orange**, with simple patterns (no gold, no red bandit banners) |

**Not allowed:** gold blocks, gilded blackstone, nether gold ore, soul blocks, skulls, dragon shapes, red banners, iron bars as decoration in the arena (they're a marker there, see §4).

**Light rule:** light **11 or more** everywhere walkable. Lava gives a lot of light; check the corners.

## 4. Markers and stand-ins

The usual markers (connection, `spawn:*`, `arena:door`, `arena:center`, `reward_chest`, loot chests), plus two new ones for this arena:

| Marker | How | Meaning |
|---|---|---|
| **Lava channel** | The **floor of each empty channel** built from **black glazed terracotta** | The code turns these blocks into lava when Forgefather slams, then back. **Never put real lava in the channels.** |
| **Sealed door** | **Iron bars** filling a doorway | The code removes them after the fight (the workshop door) |
| Mob spawns | Data mode | `spawn:forgefather`, `spawn:dwarven_automaton`, `spawn:ember_salamander` |

## 5. Piece by piece

### B. The Hall of Ancestors (15 × 35 × 20)

- A tall straight hall, 9 wide inside, with a **barrel-vaulted ceiling** (stairs and slabs forming a curve) at height 16.
- **Six ancestor statues** (three each side) in niches: dwarves 8 blocks tall, built from basalt and polished blackstone, with **bronze** (copper) beards, belts and hammers. Each holds something different: a hammer, an axe, a pick, tongs, a scroll, a lantern. The **last one on the left has a blank face**, chiselled off: it was a statue of Brannoc himself, and he couldn't bear to look at it.
- A **lava river** runs in a channel along the east wall (real lava here, 1 wide, 2 deep, behind a 1-block wall of polished basalt so the player can't fall in), lighting the hall orange.
- The floor: polished blackstone with a **chiseled path** up the middle.
- **Markers:** connection south and north. `spawn:dwarven_automaton` × 2 (guards between the statues), `spawn:ember_salamander` × 1 by the lava. 1 loot chest behind the blank-faced statue.

### C. The Great Forge: the boss arena (45 × 45 × 40)

**Hard rules:**

1. **A square fight floor 33 × 33**, centred. Flat, full blocks only.
2. **Clear height 24+** above the floor everywhere (his hammer goes high).
3. **Lava channels:** a pattern of **empty channels** (1 wide, 1 deep) cut into the floor, their floors of black glazed terracotta (§4):
   - **Four** channels running straight from the centre to the middle of each wall (a **cross**).
   - **One ring** channel round the centre at a radius of **8** (a square ring 17 × 17 is fine).
   - That splits the floor into **8 safe islands** plus the centre. Every island must be at least **5 × 5** of solid floor.
   - **No bridges:** the player jumps over the channels (they're 1 wide).
4. **The great anvil** sits in the **centre**: a raised platform **5 × 5**, 1 block high (polished basalt), with a big anvil (3 anvils side by side and a smithing table) on it. **It's where he stands at the start**: `spawn:forgefather` on the platform, facing south. The platform is **not** cover (it's 1 high).
5. **No other cover** on the fight floor. Pillars only outside it.
6. **One entrance** (south, 5 wide × 7 tall), `arena:door` in it; the code closes it. The **workshop door** (north, 3 × 4) sealed with **iron bars** (§4).
7. **Lava falls** may pour down the walls **outside the floor**, into a moat 2 wide between the floor and the walls (real lava, but **below** the floor level by 2 blocks with a 1-block-high basalt kerb along the floor's edge so nobody falls in by accident).

**The look:**

- **Four great forges** in the corners outside the floor: huge blast furnaces built from basalt bricks and bronze, 5 × 5 (they fit in the corners between the moat and the walls), with chimneys going up into the dark ceiling, their mouths glowing (magma and campfires).
- **Bronze pillars** (copper blocks with cut-copper rings) along the walls, 3 × 3, every 8 blocks, holding up a **vaulted ceiling** at height 30–38.
- **Chains** hanging from the ceiling with **giant hooks** (lightning rods upside down) and an unfinished **bronze statue** (a huge dwarven helm, 5 × 5, hanging from chains above the north edge).
- **Tool racks** on the walls (item frames for the coder: screenshot where), **scorched banners**, scattered anvils and cauldrons outside the floor.
- On the north wall above the workshop door: a **giant carved crown** (the Crown of Dawn, 9 wide, in polished basalt with bronze points): the dwarves were proud they made it.

**Markers:** connection south and north (the north one **outside** the iron bars). `arena:door` in the south entrance, `arena:center` on the anvil platform. `spawn:forgefather` on the platform facing south. `reward_chest` in front of the workshop door, outside the floor.

### D. Brannoc's Workshop (15 × 13 × 10)

- A **small, neat, warm** room: the one place untouched. Polished basalt and dark oak, a small forge (campfire under a bronze hood), a **workbench** (smithing table) with tools laid out in a perfect row.
- On the workbench, **the mould of the Crown**: build it as a ring of 5 **chiseled polished blackstone** blocks with **candles** in each (the five points). Empty.
- A **shelf** with tiny things he made over the years (flower pots, candles, a **small bell**, a **lantern**).
- A **child's stool** (a single oak slab on fences) next to the workbench. Elowen sat there and watched him work.
- **Markers:** connection south. No mobs. 1 loot chest under the workbench.

## 6. How to build and save

As in the Goblin Warrens (Spec 34 §7) for underground pieces: build inside a solid block of stone, air inside, structure void outside the walls, save each piece with a structure block (**Include entities: OFF**; screenshot the item frames). Files appear in `.minecraft/saves/<world>/generated/crownfall/structures/great_forge/`. Screenshots: each piece from above (spectator mode), the arena **from the entrance**, the workshop from its door.

## 7. Files to deliver

| File | Folder |
|---|---|
| `hall_of_ancestors.nbt`, `forge.nbt`, `workshop.nbt` | `custom-mod/src/main/resources/data/crownfall/structures/great_forge/` |
| A stand-in list (`great_forge_standins.txt`) and the screenshots | `art/review/` |

## 8. Done when

- [ ] Fight floor 33 × 33, flat, clear height 24+; channels in a cross and a ring, floors of black glazed terracotta, no real lava in them; 8 islands at least 5 × 5
- [ ] Real lava only in the falls and the moat, below the floor and behind a kerb
- [ ] The workshop sealed with iron bars; neat and warm, with the crown mould and the stool
- [ ] Light 11+; nothing on the not-allowed list; 3 files named as in §2

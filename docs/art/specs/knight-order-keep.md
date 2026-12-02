# Spec: Knight Order Keep (T3 Crown Loyalist hub, build plans)

> Asset #61. For the **builders**: a **friendly** place for once. The Knight Order Keeps are where the last Crown Loyalists hold out: knights, squires and townsfolk who still believe the kingdom can come back. The player can rest, trade, take quests, and **duel the Keep Champion** in the tourney yard. Five pieces.
> Read the Art guide §1–2. Markers and saving are the **same as the Bandit Fort** (Spec 5), repeated in short in §4 and §6.

## 1. What it is

After the bandit camps, the goblin warrens and the cursed cathedral, the Keep should feel like **coming home**. It's an old castle of the Order of the Dawn, half-repaired by people who have very little but won't give up: fresh mortar next to old cracks, new blue banners being sewn, scaffolding on a tower, a kitchen garden in the bailey.

**The story in the build:** **hope, made by hand.** Everything new is a bit rough (spruce scaffolds, patched roofs, home-made banners), everything old is proud royal stone. And one quiet place: the **Wall of Names**, where the Order chalks up the knights it has lost.

- **Tier:** T3 (also seen from T2 onward on the map). **Where:** Overworld plains, meadows, and hills near villages.
- **Hostile mobs: none**, except the Keep Champion during a duel (and he never kills: the code ends the duel at low health).
- **Five pieces**, one `.nbt` each.

## 2. Site plan (top view, north up)

```
                         N
          ┌──────────────────────────┐
          │  D  GREAT HALL           │  25 × 19
          └────────────┬─────────────┘
                       │
 ┌────────┐  ┌─────────┴──────────────┐  ┌────────────────────┐
 │ E      │  │                        │  │                    │
 │ TOWER  ├──┤   B  BAILEY            ├──┤  C  TOURNEY YARD   │
 │ 11×11  │  │   35 × 35              │  │  31 × 21 (arena)   │
 └────────┘  │                        │  │                    │
             └─────────┬──────────────┘  └────────────────────┘
                 ┌─────┴─────┐
                 │ A GATE    │  15 × 13
                 └─────┬─────┘
                       S (road)
```

## 3. The pieces

Sizes are W (east–west) × D (north–south) × H above ground, plus **3 layers of foundation** below (stone and cobblestone).

| Piece | Structure name | Size (W×D×H) | Connections |
|---|---|---|---|
| A Gatehouse | `crownfall:knight_keep/gatehouse` | 15 × 13 × 16 | South (road), north (bailey) |
| B Bailey | `crownfall:knight_keep/bailey` | 35 × 35 × 12 | South (gate), north (hall), east (tourney yard), west (tower) |
| C Tourney yard | `crownfall:knight_keep/tourney_yard` | 31 × 21 × 10 | West (bailey) |
| D Great hall | `crownfall:knight_keep/great_hall` | 25 × 19 × 18 | South (bailey) |
| E Tower | `crownfall:knight_keep/tower` | 11 × 11 × 28 | East (bailey) |

All inside the 48 × 48 × 48 structure block limit.

### Block palette

| Use | Blocks |
|---|---|
| **Old royal stone** | **Stone bricks**, **chiseled stone bricks**, **polished andesite** trim, a few **cracked** and **mossy** stone bricks (about 1 in 10: old, not ruined) |
| **New repairs** | **Smooth stone** patches (fresh mortar), **spruce** planks, logs and fences for scaffolds, hoardings and roofs, **dark oak** beams |
| **Roofs** | **Deepslate tile** stairs and slabs (the old roofs), **spruce** stairs on the patched parts |
| **Floors** | Stone bricks outside, **spruce planks** and **polished andesite** inside, **gravel** paths and **coarse dirt** in the yards |
| **Colour** | **Blue banners** with a white or yellow sun (the Order of the Dawn: make the pattern with a loom, a yellow circle on blue), **blue** and **white wool** and carpets, **hay bales**, **barrels**, **flower pots** with cornflowers |
| **Light** | **Lanterns** (hanging and on posts), **campfires** (lit, in the yard and the kitchen), **candles** (white and yellow) |

**Not allowed:** red banners (that's the bandits), skulls, spawners, soul fire, gold blocks, dragon shapes, **anything broken on purpose**. Light **12 or more** on every walkable block (it's a hub: no mob may spawn inside).

## 4. Markers

| Marker | How | Meaning |
|---|---|---|
| Connection | **Magenta glazed terracotta** in the floor at the centre of each opening, arrow pointing out | Jigsaw connection |
| Mob or NPC spawn | Structure block in **Data mode**, name typed in | `spawn:loyalist_knight`, `spawn:loyalist_squire`, `spawn:keep_champion`, `spawn:villager` |
| Arena | Data mode | `arena:door` (the tourney yard gate), `arena:center` |
| Duel start | Data mode `duel:player` | Where the player stands when the duel starts |
| Quest board | Data mode `quest_board` on a **spruce sign** block on a wall | The code puts the quest board here |
| Loot chest | An empty **chest** | Filled by the code (only 2 in the whole Keep: it's a friendly place, not a dungeon) |
| Bed | Real **blue beds** | The player may sleep here (the code allows it) |

## 5. Piece by piece

### A. Gatehouse (15 × 13 × 16)

- Two square towers (5 × 5) either side of a **gate 3 wide × 5 tall**, with the old **portcullis** drawn up (iron bars in the top 2 rows of the arch).
- A **wooden hoarding** (a covered spruce walkway) on top between the towers: new work, slightly crooked.
- Over the gate a big **blue sun banner**, new and bright, hung over a **carved crown** in the stone (chiseled stone bricks in a crown shape, 5 wide).
- A **guard's nook** inside the arch: a stool (stairs), a lantern, a mug (flower pot), a half-eaten loaf on a barrel (a **cake** with slices gone is fine).
- **Markers:** connection south and north. `spawn:loyalist_knight` × 2 (one each side of the gate, facing the road).

### B. Bailey (35 × 35 × 12)

The keep's courtyard, inside a **curtain wall** (3 thick, 8 tall, walkway on top with battlements).

- **A training ground** (west half): 3 **straw dummies** (a fence post, a hay bale body, a **target block** for the head), a **weapon rack** (armor stands are not allowed in the save, so use item frames on a spruce wall: screenshot them), a sand ring 7 across.
- **A smithy** (north-east corner, 7 × 5, open on one side): anvil, grindstone, smithing table, a blast furnace, a **lit campfire** as the forge fire under a stone hood.
- **Stables** (south-east, 9 × 5): 3 stalls with hay and water troughs (cauldrons), horse spawn is the code's job.
- **A kitchen garden** (south-west, 7 × 7): farmland with crops, a scarecrow, a well (water, 3 × 3 with a roof).
- **The Wall of Names** (on the inside of the west wall, by the tower door): a smooth stone wall 9 wide × 4 tall with **signs** in rows (leave them **blank**: the coder writes the names), white candles and **flowers** in pots at its foot (cornflowers and lilies of the valley), one **blue banner** folded on a lectern (a lectern with no book).
- **Scaffolding** on one corner of the curtain wall where it's being repaired: spruce poles, a pulley (a fence and a chain), a stack of stone bricks waiting.
- **Markers:** 4 connections. `spawn:loyalist_squire` × 3 (2 at the dummies, 1 at the smithy), `spawn:villager` × 3 (garden, well, stables), `quest_board` by the gate's inner wall.

### C. Tourney yard (31 × 21 × 10): the duel arena

- A **jousting list** turned into a duelling ground: a **flat sand floor 21 × 13** in the middle (sand on top, full blocks, **nothing on it**), fenced with a low **spruce fence** on stone.
- **Stands** on the north and south sides: 3 rows of spruce stairs, blue and white wool canopies on posts. Benches only: no spectators in the save (the code fills them on duel days).
- A **judges' box** in the middle of the north stand with a blue sun banner and two chairs.
- **The gate** from the bailey on the west, 3 wide: `arena:door` in it (the code closes it with a fence gate during the duel).
- At the east end, opposite the gate: the **champion's corner**: a small tent (blue and white wool), a weapon rack (item frames: screenshot), a bench, a bucket of water (a cauldron).
- **Fight rule:** the sand floor is **completely flat** and at least **21 × 13**. No carpets, slabs or posts on it.
- **Markers:** connection west. `arena:door` in the gate, `arena:center` in the middle of the sand, `spawn:keep_champion` at the east end of the sand facing west, `duel:player` at the west end facing east. `reward_chest` in the champion's tent (outside the sand).

### D. Great hall (25 × 19 × 18)

- A tall hall with a **timber roof** (dark oak beams) and big arched windows (glass panes) on both sides.
- A **long table** down the middle (spruce slabs on fences) with benches, mugs and bread; a **high table** on a 1-block dais at the north end with the Order's chairs.
- Over the high table: the **Order's banner**, the biggest in the build (a 3-wide row of blue sun banners), and below it a **stand for the Crown** that is **empty**: a polished andesite pedestal with a **velvet cushion** (a purple carpet on top) and nothing on it. The player will remember it later.
- A big **fireplace** in the east wall (a lit campfire under a stone hood, hidden behind a fence row).
- Side rooms: a **chapel corner** with a small sun shrine (the **lodestone** stand-in with magenta wool behind it, as in the Ruined Cathedral), and a **bunk room** with 6 blue beds.
- **Markers:** connection south. `spawn:loyalist_knight` × 2 (at the high table: the Order's Marshal and her second), `spawn:villager` × 2 (the kitchen end). 1 loot chest in the bunk room.

### E. Tower (11 × 11 × 28)

- A round-ish tower (octagon, 11 across), the **tallest thing** in the build, so players see the Keep from far away.
- Inside: a spiral stair (spruce stairs round a stone core), 4 floors: an **armoury** (empty racks: item frames, screenshot), a **map room** (a **cartography table** and a **lectern** with a book), a **bedroom**, and the **roof** with battlements and a **blue sun flag** (banners on a fence pole, 4 high).
- A **signal brazier** on the roof (a lit campfire on a stone block in an iron bars cage).
- **Scaffolding** on the outside of the top floor: the repairs are still going on.
- **Markers:** connection east. `spawn:loyalist_knight` × 1 on the roof (a lookout). 1 loot chest in the armoury.

## 6. How to build and save

1. Creative superflat world, `/gamerule doDaylightCycle false`, `doMobSpawning false`, `doWeatherCycle false`, `/time set noon`.
2. `/give @s structure_block` and `/give @s structure_void`.
3. Build each piece on its own; dig the 3-layer foundation first.
4. Air inside the rooms and yards, **structure void** outside the walls where the ground should stay.
5. Markers as in §4.
6. Save each piece in **Save** mode, name from §3, **Include entities: OFF** (item frames: screenshot their spots).
7. Files appear in `.minecraft/saves/<world>/generated/crownfall/structures/knight_keep/`.
8. **Screenshots:** each piece from above and from two corners; the Keep from the road (the first view); the Wall of Names; the empty Crown stand; the tourney yard from the judges' box.

## 7. Files to deliver

| File | Folder |
|---|---|
| `gatehouse.nbt`, `bailey.nbt`, `tourney_yard.nbt`, `great_hall.nbt`, `tower.nbt` | `custom-mod/src/main/resources/data/crownfall/structures/knight_keep/` |
| The screenshots | `art/review/` |

## 8. Done when

- [ ] It feels **friendly and hopeful**: old royal stone, rough new repairs, blue banners, no red
- [ ] The tourney yard's sand floor is flat, at least 21 × 13, nothing on it
- [ ] The Wall of Names and the empty Crown stand are in, and quiet
- [ ] Light 12+ everywhere walkable; nothing on the not-allowed list
- [ ] 5 files named as in §3; screenshots in `art/review/`

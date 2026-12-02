# Spec: Emberforge building blocks (16 block textures)

> Asset #46. The materials of the dwarves' mountain kingdom: **basalt bricks**, **dwarven bronze**, **ember ore** and the cooled **forge slag**. Builders need them for the Great Forge (Spec 43) and the dwarven halls later. Same rules as the Verdant Reach blocks: **read Spec 31 §2** (block textures must tile, be quieter than items, no outline).
> Read the Art guide first. Uses the Emberforge ramps (Spec 42).

## 1. What it is

The design bible: *"The Emberforge Highlands: basalt brick, ember ore, dwarven bronze. Lava rivers, forge glow."*

| Material | What it is | Feel |
|---|---|---|
| **Basalt bricks** | The dark volcanic stone the dwarves cut their halls from: big square blocks, precisely cut | Heavy, exact, proud |
| **Dwarven bronze** | Their favourite metal: doors, trims, plates, pillars | Warm, rich, crafted |
| **Ember ore** | Ore with glowing orange veins: the T4 material | Hot, valuable |
| **Forge slag** | Cooled, glassy waste from the forges, piled outside | Rough, dark, glittery |

**The dwarven style rule:** dwarves love **straight lines, right angles and knots**. Everything is **square and symmetrical**, unlike the elves' curves. Decorations are **square knots** (the clan knot from Spec 42) and **stepped patterns** (zig-zags, stepped pyramids).

## 2. New ramp

| Ramp | 1 | 2 | 3 | 4 | 5 |
|---|---|---|---|---|---|
| Slag glass | `#14121A` | `#22202C` | `#34303E` | `#4C4658` | `#7A6E86` |

## 3. Concept prompt

> Texture reference sheet of fantasy building materials from a dwarven mountain kingdom, flat square tiles: big precisely cut dark basalt bricks; smaller basalt tiles; a carved basalt panel with a square interlaced knot; a basalt pillar with stepped bands; warm polished bronze plates with rivets; bronze plates with green tarnish; a bronze grille; dark rock with glowing orange ember veins; rough dark glassy slag. Square, symmetrical, crafted, storybook fantasy, pixel-art friendly, seamless tiles. No text.

Save picks in `art/concepts/emberforge_blocks/`.

## 4. Every texture

All 16×16, in `assets/textures/block/` (`assets/` = `custom-mod/src/main/resources/assets/crownfall/`). Test every one on a 3×3 tile grid.

### 4.1 Basalt (7)

| File | Paint |
|---|---|
| `basalt_bricks.png` | **Big bricks**: 2 rows of 16 × 8 bricks offset by 8 (so each brick spans the whole width, the joins staggered). Basalt ramps 2–4, a crisp ramp-1 mortar line, a ramp-4 line on each brick's top edge (precise cut). Calm. |
| `cracked_basalt_bricks.png` | The bricks with 2 cracks, one glowing faintly (ember ramp 2 inside the crack, no glow texture). |
| `basalt_tiles.png` | **Small square tiles** 4 × 4 in a perfect grid, ramp 3 with ramp-2 joins, every other tile a shade darker (a checker). |
| `chiseled_basalt.png` | A carved panel: a 1-px border, and the **clan knot** (8×8 square interlaced knot) in the middle in ramp 4 with ramp-1 shadow lines. |
| `basalt_pillar.png` | Pillar side: smooth basalt with **stepped bands** (a ramp-4 band 2 px tall at the top and bottom, each with a stepped zig-zag). Tiles top to bottom. |
| `basalt_pillar_top.png` | A square top with a smaller square inset and a dot in the centre. |
| `polished_basalt_floor.png` | A big polished slab: ramp 3–4 with a faint diagonal sheen (2 ramp-5 pixels) and a 1-px border. |

### 4.2 Dwarven bronze (6)

| File | Paint |
|---|---|
| `bronze_block.png` | **Bronze plate**: 4 plates (8 × 8) with **rivets** in the corners (1 px, ramp 5 above ramp 1), bronze ramps 3–4, a ramp-5 edge on the top-left of each plate. |
| `tarnished_bronze_block.png` | The same with **verdigris** (Spec 7's old-copper green) creeping in from the edges and joins (about 30 %). |
| `bronze_grille.png` | A grille: 1-px bronze bars every 3 px both ways, the holes **fully transparent** (it's used as a window, see-through). |
| `bronze_trim.png` | A strip for edges: a bronze band with a **stepped zig-zag** pattern (ramp 2 and 4), basalt above and below. |
| `bronze_door_top.png`, `bronze_door_bottom.png` | A heavy dwarven door, in two halves: bronze frame, basalt-dark panels with the clan knot on the top half, a big round **knocker** ring on the bottom half. No transparent pixels. |

### 4.3 Ember ore and slag (3)

| File | Paint |
|---|---|
| `ember_ore.png` | Basalt (ramps 2–3) with **veins** of ember (ramps 3–5) running through it like cracks, 3–4 branching lines with a few bright knots (ramp 5). The veins should continue across the edges so a wall of ore looks like one big seam. |
| `ember_ore_glow.png` | **Only the veins** (same pixels, ember 4–5), everything else transparent. The coder may use it to make the veins glow in the dark (an emissive layer). |
| `forge_slag.png` | Rough lumpy slag: slag glass ramps 1–4 in round blobs, a few **glassy glints** (ramp 5, 1 px), a tiny ember fleck or two. |

That's **16 files**.

## 5. Test and review

1. A 3×3 tile test of every texture on one sheet.
2. A mock-up or in-game wall: a **dwarven gate** 7 wide × 6 tall: basalt bricks, two pillars, bronze trim across the top, a chiseled knot panel above the door, the bronze door in the middle, a bronze grille window either side, ember ore in the rock around it. And one with **forge slag** piled at the bottom.
3. Next to the Verdant Reach wall (Spec 31): two kingdoms that clearly don't look alike (curves vs right angles).

## 6. Files to deliver

| File | Folder |
|---|---|
| The 16 textures in §4, named exactly | `assets/textures/block/` |
| `emberforge_blocks_tiles.png` and the wall screenshots | `art/review/` |

## 7. Done when

- [ ] Every texture tiles without seams; the ore veins run across the edges
- [ ] Square, symmetrical, dwarven: knots and stepped patterns, no curves
- [ ] The grille holes fully transparent; the ore glow layer only on the veins
- [ ] Ramp colours only; no half-transparent pixels; 16 files named as in §4; art guide §8 checklist ticked

# Spec: Verdant Reach building blocks (17 block textures)

> Asset #31. The first **block textures**: the materials of the elves' ancient forest kingdom. Builders need them for the Heartwood Glade (Spec 33) and the elven ruins later. Pure pixel art, 16×16, but **blocks are painted differently from items and mobs** (§2): read that section first.
> Read the Art guide first. Uses ancientwood bark, moss, willow leaf and Twilight silver (Specs 17, 18, 20) and two new ramps.

## 1. What it is

The design bible: *"The Verdant Reach: giant ancientwood logs, glowcap moss, elven marble. Sun shafts through the canopy."* Three materials:

| Material | What it is | Feel |
|---|---|---|
| **Ancientwood** | The Reach's giant trees. Dark, deeply grooved bark, warm golden-brown wood inside. The elves built with it. | Old, warm, huge |
| **Elven marble** | A pale green-white stone the elves carved their halls from, with soft green veins. | Graceful, calm, a little worn |
| **Glowcap moss** | A thick moss with tiny cyan-glowing mushroom caps. Grows over everything in the Reach. | Magical, soft |

## 2. How block textures are different

1. **They must tile.** Every texture is repeated across a wall, so the right edge must continue into the left edge, and the top into the bottom. Test every one on a 3×3 grid (§6) before you hand it in. If you see a grid or a repeating "blob", fix it.
2. **Quieter than items.** Use mostly ramps 2–4. Ramp 1 and 5 only for small accents (a deep groove, one highlight). A wall of busy blocks is unreadable.
3. **No outline**, no lighting from one side: Minecraft shades the block faces itself. Paint them as if lit evenly from the front (a slight top-left bias in each detail is fine).
4. **Match vanilla's level of detail.** Put a vanilla oak log and stone bricks next to yours: yours should look like they belong in the same game, just in a new style.
5. **Leaves** may have **fully transparent** pixels (holes), never half-transparent.

## 3. New ramps

| Ramp | 1 darkest | 2 shadow | 3 base | 4 light | 5 highlight |
|---|---|---|---|---|---|
| Elven marble | `#7A867C` | `#A0AC9E` | `#C4CEBE` | `#DEE5D6` | `#F0F4EA` |
| Heartwood (the wood inside ancientwood) | `#5A3E1E` | `#7E5A2C` | `#A27A3E` | `#C29A56` | `#DCBC78` |

## 4. Concept prompt

> Texture reference sheet of fantasy building materials from an ancient elven forest, flat square tiles: dark deeply grooved ancient tree bark; the cut end of a giant log with golden-brown growth rings; warm golden-brown wooden planks with flowing grain; pale green-white marble with soft green veins as smooth blocks, carved bricks, a carved panel with a leaf pattern and a column; thick green moss with tiny glowing cyan mushroom caps. Calm and natural, storybook fantasy, pixel-art friendly, seamless tiles. No text.

Save picks in `art/concepts/verdant_blocks/`. (Image generators are bad at tiling: use the concepts for colour and mood only.)

## 5. Every texture

All 16×16, in `assets/textures/block/` (`assets/` = `custom-mod/src/main/resources/assets/crownfall/`).

### 5.1 Ancientwood (8 textures)

| File | Paint |
|---|---|
| `ancientwood_log.png` | The bark side. **Deep vertical grooves**: 4 ridges across the 16 px, each 2–3 px wide (bark ramps 3–4) with ramp-1/2 grooves between them that **wander** left and right by 1 px as they go down (not straight lines). A few horizontal cracks across the ridges. 2–3 tiny **moss** pixels in grooves. Tiles top to bottom. |
| `ancientwood_log_top.png` | The cut end: a 1-px bark ring round the edge (ramps 1–2), then **growth rings** in heartwood ramps 2–4, **many and close** (it's ancient): 5–6 rings, slightly off-centre, a ramp-1 dot at the heart, and one crack from the centre to the edge. |
| `stripped_ancientwood_log.png` | Bark removed: heartwood ramps 3–4 with long vertical grain lines (ramp 2), smooth. |
| `stripped_ancientwood_log_top.png` | Like the log top without the bark ring (heartwood to the edge). |
| `ancientwood_planks.png` | 4 planks, each 4 px tall, horizontal, heartwood ramps 2–4. **Flowing grain**: curving ramp-2 lines (not straight, like water), one knot per two planks. A ramp-1 line between planks. Joins staggered like vanilla. |
| `ancientwood_door_top.png`, `ancientwood_door_bottom.png` | An elven door: planks running up, a **leaf-shaped window** in the top half (transparent pixels in a leaf shape, 4×6) with a Twilight silver frame, a silver **leaf handle** on the bottom half's right at y 2–3 (of the bottom). Curling silver hinges on the left. |
| `ancientwood_trapdoor.png` | Planks in a square with a silver leaf in the middle and 4 small transparent holes round it. |

### 5.2 Elven marble (8 textures)

The elves carved curves and leaves everywhere. **Veins:** soft green lines (willow leaf ramp 4, never darker) running diagonally, 1 px, broken and branching like leaf veins.

| File | Paint |
|---|---|
| `elven_marble.png` | The raw stone: elven marble ramps 3–4 with 2 soft veins crossing it. Calm, mostly flat. |
| `polished_elven_marble.png` | Smoother: ramps 4–5, one thin vein, a 1-px ramp-3 border round the edge (so a floor shows its tiles). |
| `elven_marble_bricks.png` | **Rounded long bricks**: 2 rows of 8×8 bricks offset by 4, each brick's corners **rounded** (corner pixel ramp 2), ramp-2 mortar lines. One brick with a vein. |
| `cracked_elven_marble_bricks.png` | The bricks with 2 cracks (ramp 1–2) and one corner chipped off. |
| `mossy_elven_marble_bricks.png` | The bricks with **moss** creeping from the top and bottom edges (moss ramps 2–4) and 2 glowcap pixels (glowcap ramp 4) in the moss. |
| `chiseled_elven_marble.png` | A carved panel: a 1-px border, and inside a **leaf in relief**: a willow-shaped leaf diagonal across the middle with a midrib, carved in (leaf in ramp 4–5, its shadow side ramp 2). |
| `elven_marble_pillar.png` | The column side: **fluting** (4 vertical grooves, ramp 2 next to ramp 5), with a **twisting vine** carved round it (willow leaf ramp 4 line crossing diagonally). Tiles top to bottom. |
| `elven_marble_pillar_top.png` | A round column top: a circle of ramp 4 with ramp-2 grooves round the edge and a small carved leaf rosette in the middle. |

### 5.3 Glowcap moss (1 texture)

| File | Paint |
|---|---|
| `glowcap_moss.png` | Thick moss (moss ramps 2–4) in soft clumps (round blobs of ramp 4 with ramp 2 between), and **5–6 tiny glowcap mushroom caps** scattered: each 1–2 px, glowcap ramps 4–5 with a ramp-5 top. Used for the moss block and the moss carpet (the coder uses the same texture). The caps should be spread so they **don't line up** when the texture repeats. |

The game makes glowcap moss give off a little light (the coder does that). There's **no glow texture** for blocks: paint the caps bright.

## 6. Test and review

1. In Blockbench (or any pixel editor), make a **3×3 tile test** for every texture: put 9 copies in a 48×48 grid. No visible seams, no grid lines, no repeating blob.
2. In game (the coder sends a test build), or as a mock-up: a small **elven ruin wall** 5 wide × 4 tall: marble bricks, a pillar on each side, a chiseled panel in the middle, mossy bricks at the bottom, an ancientwood log as the lintel, planks floor, glowcap moss carpet growing on the floor. Screenshot.
3. Put it next to a vanilla wall of stone bricks and oak: same level of detail.

## 7. Files to deliver

| File | Folder |
|---|---|
| The 17 textures in §5, named exactly | `assets/textures/block/` |
| `verdant_blocks_tiles.png` (all the 3×3 tile tests on one sheet) and the wall screenshot | `art/review/` |

## 8. Done when

- [ ] Every texture tiles without seams (3×3 tests on the sheet)
- [ ] Ancientwood reads as old and huge; marble as pale, carved and elven; the moss as magical
- [ ] Quieter than item textures, the same detail level as vanilla
- [ ] Every colour from the ramps (two new ones); no half-transparent pixels; door and trapdoor holes fully transparent; 17 files named as in §5; art guide §8 checklist ticked

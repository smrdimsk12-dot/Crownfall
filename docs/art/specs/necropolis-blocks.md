# Spec: Hollow Necropolis blocks (16 textures)

> Asset #70. The materials of the tomb city: **bone-brick** (pale ivory stone), **tomb slate**, the teal **crypt-light**, **gold leaf** and the **grave moss** that grows in the dark. Same rules as the other block packs: **read Spec 31 §2** (tile, quieter than items, no outline) and Spec 32 §2 (cross plants).
> Read the Art guide first. Uses the ramps from the Hollow King spec (Spec 66: tomb slate, bone-brick) and crypt teal. These replace the stand-ins in the Necropolis build (Spec 67).

## 1. What it is

The design bible: *"The Hollow Necropolis: deep indigo, never black. Bone-brick, tomb slate, crypt-light lanterns. Teal crypt-lights everywhere."*

| Material | What it is | Feel |
|---|---|---|
| **Bone-brick** | A pale **ivory stone** the old kings used for their tombs (it only looks like old bone from a distance: up close it's clearly cut stone, with no bones in it) | Proud, cold, dusty |
| **Tomb slate** | Dark blue-grey slate for floors, roofs and ribs | Heavy, quiet |
| **Crypt-light** | A block of glowing teal crystal set in a slate frame: the dead's light | Soft, eerie, beautiful |
| **Gold leaf** | Thin gold on slate, flaking off: the kings' vanity | Faded glory |
| **Grave moss** | A pale blue-green moss and small glowing flowers that grow in the Necropolis | The only living thing down here |

**The Necropolis style rule:** the kings loved **themselves**: crowns, laurels and long straight lines. Decorate with **crowns, laurel leaves and tall narrow panels**, all a bit cracked. Never skulls, bones or anything gory.

## 2. Ramps

No new ramps: tomb slate and bone-brick are in Spec 66. Crypt teal for the lights, dull gold (Spec 40) for the gold leaf, deep stone for the darkest corners. Grave moss uses moss (Spec 18) ramps 2–3 blended with spirit glow 2–3.

## 3. Concept prompt

> Texture reference sheet of fantasy building materials from a grand royal tomb city deep underground, flat square tiles: pale ivory cut stone bricks, dusty and cracked; a carved ivory panel with a crown and laurel leaves; dark blue-grey slate tiles; a slate panel with flaking gold leaf lines; a glowing teal crystal block in a dark slate frame; a pale blue-green moss with tiny glowing flowers. Cold, grand, sad, glowing teal, storybook fantasy, pixel-art friendly, seamless tiles. No skulls, no bones, no text.

Save picks in `art/concepts/necropolis_blocks/`.

## 4. Every texture

All 16×16, in `assets/textures/block/`. Test every block on a 3×3 tile grid.

### 4.1 Bone-brick (6)

| File | Paint |
|---|---|
| `bone_brick.png` | **Ivory stone bricks**: 2 rows of 8 × 8 long bricks, offset 4, bone-brick ramps 3–4, **ramp-2 mortar**, a faint **dust** speckle (ramp 5 dots) on the tops of the bricks, one small crack (ramp 1). |
| `cracked_bone_brick.png` | The same with **3 cracks** and one corner chipped (ramp 2 shadow in the chip). |
| `chiseled_bone_brick.png` | A carved panel: a 1-px border (ramp 2) and in the middle a **crown** (5 px wide, 3 points) over a **laurel wreath** (two curved branches of 1-px leaves, ramp 2 and 4). |
| `bone_brick_pillar.png` | Column side: **tall narrow fluting** (3 vertical grooves, ramp 2, with a ramp-5 edge on the lit side). Tiles top to bottom. |
| `bone_brick_pillar_top.png` | A round top with a laurel ring. |
| `polished_bone_brick.png` | Smooth ivory slabs (4 tiles of 8 × 8), ramps 3–5, a fine 1-px joint, a little polish shine (ramp 5 diagonal, 3 px) on each tile. |

### 4.2 Tomb slate (5)

| File | Paint |
|---|---|
| `tomb_slate.png` | Raw slate: tomb slate ramps 2–4 in **thin horizontal layers** (the grain of slate), a few flakes (ramp 5 single pixels). |
| `tomb_slate_tiles.png` | Roof-like **overlapping tiles** (4 per row, 4 rows, each tile's bottom edge ramp 1 shadow), for roofs and floors. |
| `polished_tomb_slate.png` | A smooth floor slab: ramps 3–4, a 1-px ramp-1 border, a faint diagonal reflection (ramp 5). |
| `chiseled_tomb_slate.png` | A tall narrow panel: a 1-px border and a **long thin crown-topped arch** in the middle (ramp 2 inset, ramp 4 edge). |
| `gilded_tomb_slate.png` | Polished slate with **gold leaf** lines: a thin 1-px gold border and a laurel line across the middle (dull gold ramps 3–5), **flaking**: about a third of the gold missing (the slate showing through in gaps). |

### 4.3 Crypt-light (3)

| File | Paint |
|---|---|
| `crypt_light.png` | A square **teal crystal** (crypt teal ramps 2–5, facets: a ramp-5 diamond in the middle, ramp 3–4 triangles round it) in a **2-px tomb slate frame** with a tiny crown on each side of the frame. The coder makes it light 15. |
| `crypt_light_glow.png` | Only the crystal (the frame transparent). |
| `crypt_lantern_block.png` | The **hanging lantern** as a block (like vanilla's lantern: look at vanilla's `lantern.png` for the layout): a deep iron frame with a teal flame inside (crypt teal 3–5). |

### 4.4 Grave moss (2)

Cross plants: paint them standing on the bottom edge, centred, background fully transparent.

| File | Paint |
|---|---|
| `grave_moss.png` | A **carpet-like** moss that covers the floor (like vanilla's moss carpet, tiling): soft clumps of moss ramps 2–3 mixed with spirit glow 2–3 (pale blue-green), no gaps. |
| `grave_bloom.png` | A cross plant: a short pale stem (spirit glow 2) with **three tiny bell-shaped flowers** hanging (crypt teal 4–5, 2×2 each), drooping like snowdrops. The flowers glow (the coder adds a little light). |

That's **16 files**.

## 5. Test and review

1. A 3×3 tile test sheet of every block.
2. A mock-up wall at **night** (or with the daylight off) **7 wide × 7 tall**: bone-brick (some cracked), two fluted pillars, a chiseled crown panel over a door, a gilded slate band across, a tomb-slate tile roof edge, two crypt-lights, grave moss and grave blooms on the floor. Screenshot it in the dark: it must glow and read, never be black.
3. Next to the Sunken Kingdom and Emberforge walls: four kingdoms that don't look alike.

## 6. Files to deliver

| File | Folder |
|---|---|
| The 16 textures in §4, named exactly | `assets/textures/block/` |
| `necropolis_blocks_tiles.png` and the wall screenshots | `art/review/` |

## 7. Done when

- [ ] Bone-brick is clearly **cut stone** (no bones anywhere); crowns and laurels, a bit cracked
- [ ] The crypt-light glows and the wall reads in the dark
- [ ] Every texture tiles on the 3×3 grid; every colour from the ramps; no half-transparent pixels; 16 files named as in §4

# Spec: Shattered Sky blocks (16 textures)

> Asset #76. The materials of the fallen sky empire: **sky marble**, its **gilded** trim, **storm glass**, the floating islands' **cloudstone**, and the **sky moss** and **windflowers** that grow on them. Same rules as the other block packs: **read Spec 31 §2** (tile, quieter than items, no outline) and Spec 32 §2 (cross plants).
> Read the Art guide first. These replace the stand-ins in the Storm Citadel build (Spec 72).

## 1. What it is

The design bible's Shattered Sky: *"the ruins of the old sky empire"*, floating islands over an endless sky.

| Material | What it is | Feel |
|---|---|---|
| **Sky marble** | A white marble with a **pale blue** tint and soft blue veins: the empire's building stone | Elegant, airy, light |
| **Gilded sky bricks** | Sky marble with **gold inlay**: the empire's pride, used for trim | Rich, a bit worn |
| **Storm glass** | Pale blue glass with frozen **lightning** in it: the empire's windows and domes | Bright, crackling |
| **Cloudstone** | The pale grey-blue **rock** the islands are made of, light and full of tiny air holes | Soft, lumpy, floaty |
| **Sky moss, windflowers** | The moss on the islands' tops and a little white flower that always leans with the wind | Fresh, alive |

**The sky style rule:** the sky-folk loved **circles, spirals and the wind**: decorate with **spirals**, **swirls** and **round medallions**, all long and light. Never feathers or wings (they're not angels).

## 2. New ramps

| Ramp | 1 darkest | 2 shadow | 3 base | 4 light | 5 highlight |
|---|---|---|---|---|---|
| Sky marble | `#7A8CA2` | `#9EAEC2` | `#C2CEDC` | `#DEE6EE` | `#F2F6FA` |
| Cloudstone | `#5C6676` | `#7A8494` | `#98A2B0` | `#B6BEC9` | `#D2D8E0` |

Gold inlay uses **Sunforged gold** (Spec 56) ramps 2–4 (the sky empire was rich: this is the only place outside T5 gear where real gold is allowed). Storm glass uses **sky pale** (Spec 30) and **lightning** (Spec 71).

## 3. Concept prompt

> Texture reference sheet of fantasy building materials from a fallen floating sky empire, flat square tiles: white marble with a pale blue tint and soft blue veins; long marble bricks; a carved marble medallion with a spiral; a marble column with a swirling wind pattern; marble with thin gold inlay lines forming spirals, a little worn; pale blue glass with a frozen lightning crack inside; pale grey-blue lumpy rock full of tiny air holes; fresh green moss; a small white flower leaning in the wind. Elegant, airy, bright, storybook fantasy, pixel-art friendly, seamless tiles. No feathers, no wings, no text.

Save picks in `art/concepts/shattered_sky_blocks/`.

## 4. Every texture

All 16×16, in `assets/textures/block/`. Test every block on a 3×3 tile grid.

### 4.1 Sky marble (7)

| File | Paint |
|---|---|
| `sky_marble.png` | Raw marble: sky marble ramps 3–4, **soft blue veins** (sky pale 3) in long gentle curves, a few ramp-5 patches. |
| `sky_marble_bricks.png` | **Long thin bricks** (4 rows of 16 × 4, offset 8 on alternate rows), ramp-2 mortar, each brick with a ramp-5 top edge (light from above). |
| `cracked_sky_marble_bricks.png` | The same with 3 cracks and one brick chipped. |
| `chiseled_sky_marble.png` | A round **medallion**: a 1-px ring (ramp 2) with a **spiral** inside it (ramp 2 line with a ramp-5 edge), the corners plain. |
| `sky_marble_pillar.png` | Column side: a **swirling wind** pattern (two 1-px lines spiralling round the column, ramp 2 and ramp 5 side by side). Tiles top to bottom. |
| `sky_marble_pillar_top.png` | A round top with a small spiral in the middle. |
| `sky_marble_tiles.png` | A floor of **round-cornered square tiles** (4 × 4 of 4 px), alternating ramp 3 and ramp 4, with a tiny spiral (3 px) on every other tile. |

### 4.2 Gilded (1)

| File | Paint |
|---|---|
| `gilded_sky_bricks.png` | Sky marble bricks with **gold inlay** in the mortar lines (Sunforged gold 2–4 instead of the ramp-2 mortar), and a gold **spiral** in the middle of the block; a few gold pixels missing (worn: the marble showing through). |

### 4.3 Storm glass (3)

| File | Paint |
|---|---|
| `storm_glass.png` | A full glass block, **not see-through**: sky pale ramps 3–5, with a **frozen lightning crack** running across it (a 1-px zigzag of lightning ramp 4–5, branching once), a 1-px sky pale 2 frame. The coder makes it give off a little light. |
| `storm_glass_pane.png` | A **see-through** pane: a 1-px frame (sky pale 2) and the middle **fully transparent** except a thin lightning zigzag (lightning 4) running corner to corner. |
| `storm_glass_pane_top.png` | The pane's thin edge: a 2-px strip down the middle in sky pale 3–4 (vanilla's `glass_pane_top.png` layout), the rest transparent. |

### 4.4 Cloudstone (3)

| File | Paint |
|---|---|
| `cloudstone.png` | Lumpy rock: cloudstone ramps 2–4 in soft round lumps, full of **tiny air holes** (single ramp-1 pixels, about 12), a few ramp-5 highlights on the lumps. |
| `cloudstone_bricks.png` | Cloudstone cut into **rounded** blocks (4 of 8 × 8), soft corners, the holes still showing. |
| `mossy_cloudstone.png` | The top of an island: cloudstone with **sky moss** spilling over the top third (moss ramps 2–4, wavy bottom edge), for the side of the top block. |

### 4.5 Plants (2)

Cross plants: paint them standing on the bottom edge, centred, background fully transparent.

| File | Paint |
|---|---|
| `sky_moss.png` | A **carpet** (like vanilla's moss carpet, tiling): soft fresh moss, moss ramps 3–4 with **light blue-green tips** (vine green 4–5), no gaps. |
| `windflower.png` | A cross plant: a thin stem (vine green 3) **bent to the right** as if in the wind, with a small **white flower** (linen 4–5, 4 petals, a pale gold centre: Sunforged gold 4) at the top, and two thin leaves streaming right. |

That's **16 files**.

## 5. Test and review

1. A 3×3 tile test sheet of every block.
2. A mock-up of a **floating island with a ruin** on it, about 9 wide: a cloudstone island (mossy on top, sky moss carpet, windflowers), on it a broken arch of sky marble bricks with gilded trim, a pillar, a medallion, a storm glass window in what's left of a wall, a tile floor. Screenshot it against the sky.
3. Next to the Necropolis wall: the two halves of Act VI (the bright sky and the dark deep) look like opposites.

## 6. Files to deliver

| File | Folder |
|---|---|
| The 16 textures in §4, named exactly | `assets/textures/block/` |
| `shattered_sky_blocks_tiles.png` and the island screenshots | `art/review/` |

## 7. Done when

- [ ] White-blue marble, gold inlay used sparingly, storm glass with frozen lightning, lumpy cloudstone with air holes
- [ ] Spirals and swirls, no feathers or wings
- [ ] Every texture tiles on the 3×3 grid; every colour from the ramps; no half-transparent pixels; 16 files named as in §4

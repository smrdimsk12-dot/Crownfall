# Spec: Sunforged armor set (T5)

> Asset #56. The T5 armor: **the paladin's armor**, white-gold plate forged in sunlight with **skyglass** set into it. Same two-layer layout as all the tier armors (Specs 1, 11, 27, 47).
> Read the Art guide first. **T5 is the first tier allowed to use real gold** (Art guide §3.1: "a T1 thing never uses T5 gold"). That makes gold special: use it with care, not everywhere.

## 1. What it is

The **Paladin's** armor (T5): after the Emberforge, the player climbs to the sky realms and dives to the Sunken Kingdom. Sunforged armor is made with the Church of the Sun's blessing: gold-trimmed **white enamel plate** with **skyglass** crystals that catch the light. It's the **brightest** armor in the game: after T4's dark heat, T5 is **light**.

- **Tier:** T5 Paladin. **Pieces:** helmet, chestplate, leggings, boots.
- **Model type:** vanilla armor layers (64×32, two files).

## 2. Design

**Silhouette words:** radiant, noble, sunburst (no wings: in this pack only birds have wings). The shapes are rounded and elegant, with **sun rays** fanning from the key points.

| Piece | What it looks like |
|---|---|
| **Helmet** | A **rounded great helm** in white enamel with a **sunburst crest**: a fan of 7 short gold rays rising from the top, a **cross-shaped visor** edged in gold, a **skyglass** crystal set in the brow. |
| **Chestplate** | A **white enamel breastplate** with gold edges, a big **sun disc** in the centre (gold with 8 rays, a skyglass centre), round **pauldrons** with gold sunray edges, a **white tabard** with a gold sun hem showing below. |
| **Leggings** | White plate thighs with gold edges, **round knee cops** each with a small skyglass gem, a white tabard skirt. |
| **Boots** | White plate sabatons with gold toe caps and a small sun on the ankle. |

**Colours:**

| Use | Ramp | Roughly how much |
|---|---|---|
| Plates (white enamel) | Holy stone (Spec 14) ramps 3–5 | 50 % |
| Trim, rays, sun disc | Sunforged gold (new) | 25 % |
| Gems | Skyglass (new) | 5 % |
| Tabard | Linen ramps 4–5 | 15 % |
| Straps, joints | Leather ramps 2–3 | 5 % |

### New ramps

| Ramp | 1 darkest | 2 shadow | 3 base | 4 light | 5 highlight |
|---|---|---|---|---|---|
| Sunforged gold (T5) | `#7A5414` | `#AE7E22` | `#D4A436` | `#E9B949` | `#F6DE8C` |
| Skyglass (T5) | `#2E7E9A` | `#48A6C2` | `#64C2DC` | `#7FD8F2` | `#C2F0FC` |

**The T5 look rule:** T2 had a shine line, T3 wood grain, T4 glowing seams. **T5 has rays:** every gold edge has a **ray pattern**: short 1-px lines of gold ramp 5 pointing outward every 2 px, like light spilling off the plate. Each **skyglass** gem has one ramp-5 sparkle pixel in its top-left corner.

**Don't:** wings, halos, angels, glow textures (vanilla armor can't glow: the brightness is painted), dragons, skulls.

## 3. Concept prompt

> Concept art sheet of a radiant holy paladin plate armor, front and back views on a standing figure: white enamel plates with gold edges and short sunray patterns along every edge, a rounded great helm with a fan of seven short gold rays as a crest, a cross-shaped visor edged in gold and a pale sky-cyan crystal set in the brow, a big gold sun disc with eight rays and a sky-cyan crystal centre on the breastplate, round shoulder plates with gold sunray edges, a white tabard with a gold sun hem, round knee cops each with a small sky-cyan gem, white plate boots with gold toe caps. Bright, noble, holy. Bright storybook fantasy colours, simple blocky shapes that could be made from cubes, plain light background. No wings, no halo, no glow effects, no skulls, no dragons, no text.

Save picks in `art/concepts/sunforged_armor/`.

## 4. Files to make

| File | Size | Path |
|---|---|---|
| `sunforged_layer_1.png`, `sunforged_layer_2.png` | 64×32 | `assets/textures/models/armor/` |
| `sunforged_helmet.png`, `sunforged_chestplate.png`, `sunforged_leggings.png`, `sunforged_boots.png` | 16×16 | `assets/textures/item/` |
| `sunforged_armor_preview.bbmodel` | | `art/blockbench/` |

## 5. Texture layout

**Same areas as Squire's Steel (Spec 1 §5)**, with the UV guide images at the end of this pack. Copy your Emberforged preview model and load the new textures.

### Layer 1 (`sunforged_layer_1.png`)

| Area (x, y) | Used by | Paint |
|---|---|---|
| Head, x 0–31, y 0–15 | Helmet | **Front face** (x 8–15, y 8–15): white enamel with a **cross-shaped visor**: a horizontal slit on y 11 (x 9–14) and a vertical one on x 11–12 (y 11–14), both ramp 1 (holy stone 1), **edged in gold** (1 px); a **skyglass** gem 2×1 on y 9 at x 11–12 with the sparkle. **Top** (x 8–15, y 0–7): white enamel, a gold strip front to back down the middle. **R, L, back**: white plates, gold rims with ray patterns on the bottom edges. |
| Helmet shell, x 32–63, y 0–15 | Helmet | **The sunburst crest:** on the shell's **front face** (x 40–47, y 8–15), **7 short gold rays** fanning up from the top edge: the middle one 4 px tall, the others 3, 3, 2, 2, 1, 1 going outward (gold ramps 3–5, ramp 5 tips). On the top face, a gold base strip (x 42–45) where the rays sit. Everything else transparent. |
| Body, x 16–39, y 16–31 | Chestplate | **Front** (x 20–27, y 20–31): white enamel; the **sun disc** centred on y 22–26, x 21–26: a gold circle 4×4 (x 22–25, y 23–26) with a **skyglass centre** 2×2, and **8 rays** (1-px gold lines) out to the edge of a 6×6 area; gold edges with rays on the plate's sides; the **tabard** on y 28–31 (linen 4–5) with a **gold sun hem** on y 31. **Back**: white plate with a smaller sun (3×3) between the shoulders, the tabard. **Sides**: plate edges with rays. **Top**: white with gold edge. |
| Arms, x 40–55, y 16–31 | Chestplate | **Round pauldrons** on the top 5 rows (y 20–24): white enamel, a **gold rim with rays** on the bottom edge (y 24, rays pointing down). Rows y 25–28: white plate, a gold band on y 26. Rows y 29–31: gauntlet: white with gold knuckles (y 31). **Top** (x 44–47, y 16–19): white with a gold sun dot. **Bottom**: leather. |
| Legs, x 0–15, y 16–31 | Boots | **Bottom 5 rows** (y 27–31): white plate sabatons, a **small gold sun** (3×3) on the outer face on y 28–30, **gold toe cap** on the front face (x 4–7) on y 30–31. Rows above transparent. **Bottom** (x 8–11, y 16–19): leather sole. |

### Layer 2 (`sunforged_layer_2.png`)

| Area | Used by | Paint |
|---|---|---|
| Body, x 16–39, y 16–31 | Leggings (waist) | Bottom 3 rows (y 29–31): a **gold belt** with a sun buckle (2×2 skyglass) at the front centre. Above transparent. |
| Legs, x 0–15, y 16–31 | Leggings | Rows y 20–25: **white plate thighs** on the front and outer faces with gold edges (rays on the bottom edge), white tabard cloth (linen) on the inner and back faces. Rows y 26–27: the **round knee cop** on the front face (x 4–7): white with a gold rim and a **skyglass gem** (2×1) in the middle. Rows y 28–31: white plate greaves, a gold band on y 30. **Top**: linen. |

## 6. Item icons (16×16)

| Icon | Shape | Must show |
|---|---|---|
| `sunforged_helmet` | Rounded helm 10×10 with the rays rising above it to 13 px | The 7 gold rays, the cross visor, the skyglass brow gem |
| `sunforged_chestplate` | T-shape 12×12, round pauldrons to 15 px | The gold sun disc with the skyglass centre, white plate, gold rays on the edges |
| `sunforged_leggings` | Waist 10 px, legs 4 px wide each | The gold belt, white thighs, the knee gems |
| `sunforged_boots` | Two boots 5×6, toes left | White plate, gold toe caps, the little sun |

## 7. Done when

- [ ] Both layers paint every visible face; transparent elsewhere
- [ ] It reads as **radiant white and gold with sky-blue gems**: rays on the gold edges, one sparkle per gem; no wings or halos
- [ ] Laid next to the four earlier tiers (Squire's Steel, Knightsteel, Wildwood, Emberforged), the five look clearly different and **T5 is the brightest** (screenshot of the five previews)
- [ ] Four icons readable at real size; all six PNGs named and placed as in §4; art guide §8 checklist ticked

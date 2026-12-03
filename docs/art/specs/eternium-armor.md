# Spec: Eternium armor set (T8)

> Asset #88. The **last armor in the game**: the Legend's armor, pale **white-gold** with a **prismatic shimmer** on every edge, like light through a prism. Same two-layer layout as every tier armor.
> Read the Art guide first, and lay all seven earlier tiers beside you. T8 must look **legendary**, but calm: the player has nothing left to prove.

## 1. What it is

The **Legend's** armor (T8): forged in the Throne Realm after the Crown is whole, from **Eternium**, a metal that is **pale as moonlight and shimmers with every colour at its edges**. It gets stronger with **Ascension cores** (the code adds stats; the look stays the same, with an optional overlay, §5.3).

- **Tier:** T8 Legend. **Pieces:** helmet, chestplate, leggings, boots.
- **Model type:** vanilla armor layers (64×32, two files) plus one optional overlay.

## 2. Design

**Silhouette words:** clean, light, elegant, almost simple. After seven tiers of more and more detail, **T8 is calm**: smooth plates, few lines, and that shimmer.

| Piece | What it looks like |
|---|---|
| **Helmet** | A smooth, rounded **close helm** with a single **T-shaped visor**, a thin **crest** like a ribbon of light (a narrow 1-px fin, prismatic). |
| **Chestplate** | **Smooth white-gold plate** with very few lines, a **small star** in the centre (eight points, prismatic), elegant pauldrons that **sweep up** at the edges. A **white cloak** on the back. |
| **Leggings** | Smooth plate thighs, slim knee cops with a tiny star each, a white tasset. |
| **Boots** | Smooth sabatons, pointed toes, a tiny star on the ankle. |

**Colours:**

| Use | Ramp | Roughly how much |
|---|---|---|
| Plates | **White-gold** ramps 2–5 (now official) | 70 % |
| Prismatic edges | **Prism** (new: a set of 5 pale colours used in order, not as shades) | 5 % |
| Cloak, padding | Linen 4–5 and white-gold 5 | 20 % |
| Joints | Twilight silver (Spec 27) 2–3 | 5 % |

### New colour set

| Prism | 1 rose | 2 peach | 3 mint | 4 sky | 5 lilac |
|---|---|---|---|---|---|
| Prism (T8) | `#F2B8C6` | `#F6D2A8` | `#BFEAD0` | `#B8DCF4` | `#D6C4F2` |

**The T8 look rule:** **prismatic edges.** Every plate's **outer edge** is drawn with the five prism colours **in order** (rose, peach, mint, sky, lilac, then rose again), **1 px each**, all the way round, like a thin rainbow. Nothing else is coloured: the plates stay pale white-gold. Every star has **8 points** and a **prismatic centre pixel** that is a different prism colour on each piece (helmet rose, chest mint, legs sky, boots lilac).

**Don't:** heavy detail (T8 is calm), skulls, wings, halos, dragons, bright saturated rainbows (the prism colours are pale), glow textures.

## 3. Concept prompt

> Concept art sheet of a legendary pale knight's armor, front and back views on a standing figure: smooth elegant plates of pale moonlight white-gold with very few lines, every plate's edge shimmering with a thin pale rainbow of rose, peach, mint, sky blue and lilac like light through a prism. A smooth rounded close helm with a single T-shaped visor and a thin crest like a ribbon of light, a small eight-pointed star on the chest, elegant shoulder plates sweeping up at the edges, a white cloak on the back, slim knee plates with tiny stars, pointed boots. Calm, legendary, peaceful. Soft bright storybook fantasy colours, simple blocky shapes that could be made from cubes, plain light background. No wings, no halo, no skulls, no dragons, no text.

Save picks in `art/concepts/eternium_armor/`.

## 4. Files to make

| File | Size | Path |
|---|---|---|
| `eternium_layer_1.png`, `eternium_layer_2.png` | 64×32 | `assets/textures/models/armor/` |
| `eternium_layer_1_ascended.png` (optional overlay, §5.3) | 64×32 | `assets/textures/models/armor/` |
| `eternium_helmet.png`, `eternium_chestplate.png`, `eternium_leggings.png`, `eternium_boots.png` | 16×16 | `assets/textures/item/` |
| `eternium_armor_preview.bbmodel` | | `art/blockbench/` |

## 5. Texture layout

**Same areas as Squire's Steel (Spec 1 §5)**, with the UV guide images at the end of this pack.

### 5.1 Layer 1 (`eternium_layer_1.png`)

| Area (x, y) | Used by | Paint |
|---|---|---|
| Head, x 0–31, y 0–15 | Helmet | **Front face** (x 8–15, y 8–15): smooth white-gold, the **T visor** (a horizontal slit on y 11, x 9–14, and a vertical one on x 11–12, y 12–14) in twilight silver 1, a prismatic edge round the face's outline. **Top**: smooth, the **crest** as a 1-px line front to back down the middle in the prism colours in order. **R, L, back**: smooth, prismatic bottom edge. |
| Helmet shell, x 32–63, y 0–15 | Helmet | Only the crest's continuation on the shell's top face (x 43, y 0–7, prism colours). Everything else transparent. |
| Body, x 16–39, y 16–31 | Chestplate | **Front**: smooth white-gold, the **8-point star** (5×5, white-gold 5 with a mint centre pixel) centred on y 23–27; a prismatic edge on the plate's outline. **Back**: the **white cloak** (linen 4–5, long soft folds). **Sides, top**: smooth, prismatic edges. |
| Arms, x 40–55, y 16–31 | Chestplate | **Pauldrons** on y 20–24, the top edge **sweeping up** (the corner pixels one row higher), prismatic edges. Rows y 25–31: smooth vambraces and gauntlets, a prismatic line on y 31. |
| Legs, x 0–15, y 16–31 | Boots | **Bottom 5 rows**: smooth sabatons, a **tiny star** (3×3) on the outer face with a lilac centre, prismatic bottom edge. Rows above transparent. |

### 5.2 Layer 2 (`eternium_layer_2.png`)

| Area | Used by | Paint |
|---|---|---|
| Body, bottom 3 rows | Leggings (waist) | A slim white-gold belt with a prismatic edge. |
| Legs | Leggings | Smooth thighs on y 20–24 (a white tasset on the front: linen 5), **slim knee cops** on y 25–27 with a tiny star (sky centre), smooth greaves on y 28–31, prismatic edges. |

### 5.3 The Ascended overlay (optional)

`eternium_layer_1_ascended.png`: the **same as layer 1**, but every prismatic edge **twice as wide** (2 px: each colour 2 px long) and the stars with a prismatic ring. The code uses it when the armor has 5 or more Ascension cores. If you're short on time, skip it: the code can live without it.

## 6. Item icons (16×16)

| Icon | Shape | Must show |
|---|---|---|
| `eternium_helmet` | A rounded close helm 10×11 | The T visor, the thin prism crest, the prismatic edge |
| `eternium_chestplate` | T-shape 12×12, sweeping pauldrons | The star, smooth pale plate, the rainbow edge |
| `eternium_leggings` | Waist 10 px, legs 4 px wide | Smooth, the knee stars, the edge |
| `eternium_boots` | Two boots 5×6, pointed toes left | The tiny stars, the edge |

## 7. Done when

- [ ] Both layers paint every visible face; transparent elsewhere
- [ ] It reads as **pale, calm and legendary**: smooth white-gold, a thin pale rainbow on every edge in the right order
- [ ] Laid next to all seven earlier tiers, the eight look clearly different and **T8 looks like the end of the road** (screenshot of all eight previews)
- [ ] Four icons readable at real size; files named and placed as in §4; art guide §8 checklist ticked

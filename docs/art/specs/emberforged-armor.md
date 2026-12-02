# Spec: Emberforged Steel armor set (T4)

> Asset #47. The T4 armor: **dark steel forged in dwarven fire**, with ember-orange heat glowing in its seams. Same two-layer layout as Squire's Steel, Knightsteel and Wildwood-Bound (Specs 1, 11, 27), so it's pixel art again.
> Read the Art guide first. Uses the Emberforge ramps (Spec 42) and the new Emberforged steel ramp below.

## 1. What it is

The **Champion's** armor (T4): the player takes ember ore from the Highlands to the dwarves' forges and makes armor that's **still hot inside**. After T3's green, grown armor, T4 is **dark, heavy and powerful**, with heat showing through.

- **Tier:** T4 Champion. **Pieces:** helmet, chestplate, leggings, boots.
- **Model type:** vanilla armor layers (64×32, two files). (Vanilla armor can't have a glow texture, so the heat is **painted bright**; a GeckoLib showpiece version may come later.)

## 2. Design

**Silhouette words:** heavy, square, dwarf-made, hot. Every plate thick and square-edged.

| Piece | What it looks like |
|---|---|
| **Helmet** | A **dwarven great helm**, flat-topped and square, a **horizontal visor** with **two narrow eye slits glowing ember**, a **bronze crest** along the top in a stepped shape (three steps), riveted cheek plates. |
| **Chestplate** | A massive square **breastplate** of dark steel in **horizontal bands** (like a dwarven gate), the **seams between bands glowing ember**, a **bronze clan knot** in the centre of the chest, square **pauldrons** in three overlapping layers with bronze edges. A wide **belt** of bronze plates. |
| **Leggings** | Banded **tassets** (hanging plates) over the thighs, **square knee plates** with a glowing seam, dark mail between. |
| **Boots** | Thick **square sabatons** like forge bases, bronze toe caps, a glowing seam at the ankle. |

**Colours:**

| Use | Ramp | Roughly how much |
|---|---|---|
| Plates | Emberforged steel (new) | 55 % |
| Trim, crest, knot, belt | Dwarven bronze | 20 % |
| Heat seams, eye slits | Ember | 10 % |
| Mail, joints | Basalt | 10 % |
| Leather straps | Leather ramps 1–2 | 5 % |

### New ramp

| Ramp | 1 darkest | 2 shadow | 3 base | 4 light | 5 highlight |
|---|---|---|---|---|---|
| Emberforged steel (T4) | `#1A1918` | `#2A2827` | `#3C3A3A` | `#575352` | `#78726E` |

**The T4 look rule:** T2 had a shine line on every plate, T3 had wood grain. **T4 has heat:** every seam between plates is a 1-px **ember** line (ramp 3, with a ramp-4 pixel every 3–4 px), and the plate pixels **right next to a seam** are warmed (one pixel of ember ramp 1 instead of steel ramp 2). The steel itself has **no** shine pixel: it's dark and matt. Bronze gets the shine (one ramp-5 pixel per piece).

**Don't:** horns (dwarven helmets in other games have them: ours never), skulls, dragons, flames painted on the plates (the heat is only in the seams), gold.

## 3. Concept prompt

> Concept art sheet of a heavy dwarven-made plate armor forged in fire, front and back views on a standing figure: dark matt steel plates in thick square horizontal bands, the seams between the plates glowing ember orange as if still hot, a flat-topped square great helm with a horizontal visor and two narrow glowing eye slits and a stepped bronze crest on top, a bronze square interlaced knot emblem in the centre of the chest, square three-layered shoulder plates with bronze edges, a wide belt of bronze plates, banded hanging thigh plates, square knee plates, thick square boots with bronze toe caps. Powerful, heavy, crafted. Bright storybook fantasy colours, simple blocky shapes that could be made from cubes, plain light background. No horns, no skulls, no flames painted on the armor, no gold, no dragons, no text.

Save picks in `art/concepts/emberforged_armor/`.

## 4. Files to make

| File | Size | Path |
|---|---|---|
| `emberforged_layer_1.png`, `emberforged_layer_2.png` | 64×32 | `assets/textures/models/armor/` |
| `emberforged_helmet.png`, `emberforged_chestplate.png`, `emberforged_leggings.png`, `emberforged_boots.png` | 16×16 | `assets/textures/item/` |
| `emberforged_armor_preview.bbmodel` | | `art/blockbench/` |

## 5. Texture layout

**Same areas as Squire's Steel (Spec 1 §5)**, with the UV guide images at the end of this pack. Copy your Wildwood preview model and load the new textures.

### Layer 1 (`emberforged_layer_1.png`)

| Area (x, y) | Used by | Paint |
|---|---|---|
| Head, x 0–31, y 0–15 | Helmet | **Front face** (x 8–15, y 8–15): the **visor**: steel, with a **horizontal slit** on y 11 across x 9–14 in basalt ramp 1 and **two eye pixels** at x 10 and x 13 in ember ramp 5 (with ember 3 either side); rivets (bronze ramp 5) on y 9 at x 8 and x 15; breathing holes (ramp 1) in 2 rows of 3 on y 13–14. **Top** (x 8–15, y 0–7): flat steel in 2 bands with a glowing seam between them. **R, L, back**: square plates with a horizontal seam on y 12; riveted cheek plates on the sides. |
| Helmet shell, x 32–63, y 0–15 | Helmet | **The stepped crest:** on the top face (x 40–47, y 0–7), a bronze strip 2 px wide down the middle (x 43–44) running front to back; on the **front face** of the shell (x 40–47, y 8–15) the crest's front end as a **3-step shape** (bronze, rising 1, 2, 3 px from the top edge, centred); on the back face the same steps. Everything else transparent. |
| Body, x 16–39, y 16–31 | Chestplate | **Front** (x 20–27, y 20–31): **4 horizontal bands** (y 20–22, 23–25, 26–27, 28–29), each band dark steel with a **glowing seam** below it; the **clan knot** 4×4 in bronze centred on y 22–25 (x 22–25), drawn over two bands; the **belt** on y 30–31: bronze plates (2 px wide each) with ramp-1 gaps. **Back**: the same bands without the knot, a bronze plate across the shoulders (y 20). **Sides**: bands and seams. **Top**: steel with a bronze edge at the front. |
| Arms, x 40–55, y 16–31 | Chestplate | **Pauldrons** on the top 6 rows (y 20–25) of all side faces: **3 layers**, each 2 px tall, overlapping downward, each with a bronze bottom edge and a glowing seam under it. Rows y 26–28: basalt mail (a 1-px checker of basalt 2 and 3). Rows y 29–31: a steel **vambrace** with a glowing seam on y 29. **Top** (x 44–47, y 16–19): steel with a bronze rim. **Bottom**: basalt. |
| Legs, x 0–15, y 16–31 | Boots | **Bottom 5 rows** (y 27–31): square sabatons: steel, a **glowing seam** on y 27 (ankle), the front face (x 4–7) **bronze toe cap** on y 30–31. Rows above transparent. **Bottom** (x 8–11, y 16–19): basalt ramp 1–2 sole. |

### Layer 2 (`emberforged_layer_2.png`)

| Area | Used by | Paint |
|---|---|---|
| Body, x 16–39, y 16–31 | Leggings (waist) | Bottom 3 rows (y 29–31): a **bronze plate belt** all the way round, a buckle 2×2 at the front centre. Above transparent. |
| Legs, x 0–15, y 16–31 | Leggings | Rows y 20–25: **banded tassets** on the front and outer faces (3 bands of 2 rows, glowing seams between), basalt mail on the inner and back faces. Rows y 26–27: the **square knee plate** on the front face (x 4–7): steel with a bronze rim and a **glowing cross seam** in its middle. Rows y 28–31: basalt mail with a leather strap on y 29. **Top**: basalt. |

## 6. Item icons (16×16)

| Icon | Shape | Must show |
|---|---|---|
| `emberforged_helmet` | Square great helm 10×10, centred | The flat top, the stepped bronze crest, the horizontal visor with **two glowing eye pixels** |
| `emberforged_chestplate` | Square T-shape 12×12 with layered pauldrons to 15 px | The horizontal bands with glowing seams, the bronze knot, the bronze belt |
| `emberforged_leggings` | Waist 10 px, legs 4 px wide each | Bronze belt, banded tassets, the knee plates with glowing seams |
| `emberforged_boots` | Two square boots 5×6, toes left | Dark steel, bronze toe caps, a glowing seam at the ankle |

## 7. Done when

- [ ] Both layers paint every visible face; transparent elsewhere
- [ ] It reads as **dark, heavy, dwarf-made steel with heat in the seams**; no shine on the steel, no flames, no horns
- [ ] Laid next to Squire's Steel, Knightsteel and Wildwood, the four tiers look clearly different (screenshot of the four previews side by side)
- [ ] Four icons readable at real size; all six PNGs named and placed as in §4; art guide §8 checklist ticked

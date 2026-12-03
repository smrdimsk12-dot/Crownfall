# Spec: Wildwood-Bound armor set (T3)

> Asset #27. The T3 armor: **living wood and leaves bound with silver**, made from the Verdant Reach's materials. Same two-layer layout as Squire's Steel and Knightsteel (Specs 1 and 11), so it's pure pixel art again.
> Read the Art guide first. Uses the Verdant Reach ramps (Spec 17), moss and willow leaf (Spec 18) and Twilight silver (Spec 20).

## 1. What it is

The **Templar's** armor (T3): after the Knight's Seal the player goes into the Verdant Reach and the Twilight Forest. Wildwood-Bound is grown, not forged: elven craft of **ancientwood plates** that still grow leaves, bound with **Twilight silver** wire and fittings. It's a big change of feel from T2's shining plate: **natural, ancient, green**.

- **Tier:** T3 Templar. **Pieces:** helmet, chestplate, leggings, boots.
- **Model type:** vanilla armor layers (64×32, two files).

## 2. Design

**Silhouette words:** ancient, grown, leafy, silver-bound.

| Piece | What it looks like |
|---|---|
| **Helmet** | A close-fitting cap of **curved ancientwood plates** like overlapping bark, an open face with a **silver brow band**, a **crest of three small living leaves** at the back, cheek guards of bark. |
| **Chestplate** | A breastplate of **ancientwood plates** in a curved, organic shape (like the grain of a tree), bound with **silver wire** in knot patterns, **moss** at the joints, leaf-shaped **shoulder plates** (pauldrons like big overlapping leaves). A vine belt with a silver leaf buckle. |
| **Leggings** | Wooden thigh plates, **silver-bound knee guards** shaped like seed pods, vine-green cloth between. |
| **Boots** | Bark-plated boots with **root-like** toe caps, silver bands at the ankle. |

**Colours:**

| Use | Ramp | Roughly how much |
|---|---|---|
| Wood plates | Ancientwood bark (ramps 2–5: the plates are polished, lighter than raw bark) | 45 % |
| Leaves, pauldrons | Willow leaf + vine green | 20 % |
| Bindings, brow band, buckles | Twilight silver | 15 % |
| Moss at joints | Moss | 10 % |
| Cloth | Vine green | 10 % |

**The T3 look rule:** where T2 had a straight shine line on every plate, T3 plates show **wood grain**: curving ramp-2 lines following the plate's shape, with a ramp-5 highlight only on the top curve. **Silver** gets the shine instead (one ramp-5 pixel per fitting).

**Don't:** glowing runes, gold, gems, thorns (that's the Thornmother's corruption, not elven craft), skulls.

## 3. Concept prompt

> Concept art sheet of an ancient elven armor grown from living wood, front and back views on a standing figure: curved polished wooden plates like overlapping bark with flowing wood grain, bound with fine silver wire in knot patterns, moss at the joints, large leaf-shaped shoulder plates, a close wooden helmet with a silver brow band and three small living leaves as a crest, a vine belt with a silver leaf buckle, wooden thigh plates, seed-pod-shaped knee guards bound in silver, bark boots with root-like toe caps and silver ankle bands. Natural, noble, ancient. Bright storybook fantasy colours, simple blocky shapes that could be made from cubes, plain light background. No thorns, no gold, no gems, no glowing runes, no dragons, no text.

Save picks in `art/concepts/wildwood_armor/`.

## 4. Files to make

| File | Size | Path |
|---|---|---|
| `wildwood_layer_1.png`, `wildwood_layer_2.png` | 64×32 | `assets/textures/models/armor/` |
| `wildwood_helmet.png`, `wildwood_chestplate.png`, `wildwood_leggings.png`, `wildwood_boots.png` | 16×16 | `assets/textures/item/` |
| `wildwood_armor_preview.bbmodel` | | `art/blockbench/` |

## 5. Texture layout

**Same areas as Squire's Steel (Spec 1 §5)**, with the UV guide images at the end of this pack. Copy your Knightsteel preview model and load the new textures.

### Layer 1 (`wildwood_layer_1.png`)

| Area (x, y) | Used by | Paint |
|---|---|---|
| Head, x 0–31, y 0–15 | Helmet | **Front face** (x 8–15, y 8–15): **open face**, transparent from y 11 to y 15 across columns x 10–13; the **silver brow band** on y 9 (ramp 4 with a ramp-5 pixel in the middle); wooden plates on y 8 above it; **bark cheek guards** on columns x 8–9 and x 14–15 from y 10 to y 14. **Top** (x 8–15, y 0–7): overlapping curved plates (3 bands front to back, each with a grain line). **R, L, back**: plates curving down, the back face with a moss line on y 14. |
| Helmet shell, x 32–63, y 0–15 | Helmet | **The leaf crest:** on the shell's top face (x 40–47, y 0–7), three leaf shapes 2 px wide fanning from the back centre (x 42–45, y 4–7), willow leaf ramps 3–5; continue them 2 px down the shell's **back face** (x 57–62, y 8–9). A silver pixel where they meet. Everything else transparent. |
| Body, x 16–39, y 16–31 | Chestplate | **Front** (x 20–27, y 20–31): the breastplate as **two big curved plates** (left and right, meeting in a silver seam down x 23–24), wood grain curving outward; **silver knotwork** across y 22 (a zig-zag of ramp-4 pixels); **moss** along the bottom edge of the plates (y 27); **vine belt** on y 28–29 with a 2×2 **silver leaf buckle** at x 23–24. Bottom rows y 30–31: vine-green cloth. **Back**: one big plate with grain, silver binding in an X, the belt. **Sides**: plate edges and moss. **Top**: plate, silver edge at the front. |
| Arms, x 40–55, y 16–31 | Chestplate | **Leaf pauldron** on the top 5 rows (y 20–24) of all side faces: one big leaf per face (willow leaf ramps 2–5, a ramp-2 midrib, the tip pointing down and out). Rows y 25–28: vine-green sleeve with a **silver armband** on y 26. Rows y 29–31: bark bracer with grain. **Top** (x 44–47, y 16–19): leaf. **Bottom**: bark. |
| Legs, x 0–15, y 16–31 | Boots | **Bottom 6 rows** (y 26–31): bark boot plates with grain; **silver ankle band** on y 27; the front face (x 4–7) **root toe cap**: 3 root-like ridges on y 29–31 (bark ramps 3–5). Rows above transparent. **Bottom** (x 8–11, y 16–19): bark ramp 1–2 sole. |

### Layer 2 (`wildwood_layer_2.png`)

| Area | Used by | Paint |
|---|---|---|
| Body, x 16–39, y 16–31 | Leggings (waist) | Bottom 3 rows (y 29–31): a **vine belt** with leaves tucked in, all the way round. Above transparent. |
| Legs, x 0–15, y 16–31 | Leggings | Rows y 20–24: **wooden thigh plates** with grain on the front and outer faces, vine cloth on the inner and back faces. Rows y 25–27: the **seed-pod knee guard** on the front face (x 4–7): an oval (corner pixels cloth) in bark ramps 3–5 with a **silver band** across its middle (y 26). Rows y 28–31: vine-green cloth with a moss patch. **Top**: vine cloth. |

## 6. Item icons (16×16)

| Icon | Shape | Must show |
|---|---|---|
| `wildwood_helmet` | Rounded cap 10×9, centred | Overlapping bark plates, the silver brow band, three leaves rising at the back to the top-right |
| `wildwood_chestplate` | T-shape 10×12 with leaf pauldrons out to 14–15 px | Two curved wood plates, silver seam and knotwork, the big leaf shoulders |
| `wildwood_leggings` | Waist 10 px, legs 4 px wide each | Wood thigh plates, silver-banded seed-pod knees, vine belt with leaves |
| `wildwood_boots` | Two boots 5×7, toes left | Bark with grain, silver ankle band, root toe caps |

## 7. Done when

- [ ] Both layers paint every visible face; transparent elsewhere; the helmet face is open
- [ ] It reads as **grown wood bound with silver**: wood grain on the plates, silver with a shine pixel, leaves and moss, no thorns
- [ ] Laid next to Squire's Steel and Knightsteel, the three tiers look clearly different (screenshot of all three previews side by side)
- [ ] Four icons readable at real size; all six PNGs named and placed as in §4; art guide §8 checklist ticked

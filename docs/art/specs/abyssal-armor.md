# Spec: Abyssal Iron armor set (T6)

> Asset #77. The T6 armor: **the Warlord's armor**, forged from iron dug out of the Deep Dark, where the metal drinks up light and gives it back as a cold teal glow. Same two-layer layout as all the tier armors (Specs 1, 11, 27, 47, 56).
> Read the Art guide first, and lay your Sunforged layers (Spec 56) beside you: after T5's bright white and gold, T6 is **deep and dark, but never black**.

## 1. What it is

The **Warlord's** armor (T6): the player has beaten four Pentarchs and goes down into the Deep Dark and the Necropolis. **Abyssal Iron** is mined there: a heavy dark blue-grey metal that takes a **teal light** in its seams. Smiths make it into **layered plates** (lamellar: rows of overlapping plates laced together), heavy and flexible. It's the armor of someone who's walked into the dark and come back.

- **Tier:** T6 Warlord. **Pieces:** helmet, chestplate, leggings, boots.
- **Model type:** vanilla armor layers (64×32, two files).

## 2. Design

**Silhouette words:** heavy, layered, angular, a high collar. Not spiky, not skulls: **stern**.

| Piece | What it looks like |
|---|---|
| **Helmet** | A **closed great helm** made of overlapping plates (horizontal bands), a **high collar** (a bevor) up to the eyes, a narrow **eye slit** with teal light, and a **low ridge crest** (a straight fin front to back, not a crown). |
| **Chestplate** | **Lamellar** rows of overlapping plates across the chest and back, each row's bottom edge lit **teal** from below; a solid **breastplate** in the middle with a **teal stone** (a round crypt-light crystal) set in it; layered **pauldrons** (3 overlapping plates each, stepping down); a **dark teal cloak** clasp at the shoulders (the cloak is on the back of the body only). |
| **Leggings** | Lamellar **tassets** (hip plates) over the thighs, plated knees with a small teal stone each, layered greaves. |
| **Boots** | Heavy layered sabatons, square toes, a teal stone on the ankle. |

**Colours:**

| Use | Ramp | Roughly how much |
|---|---|---|
| Plates | **Abyssal iron** (the Deep iron ramp, now official) ramps 2–5 | 55 % |
| Teal underlights, stones | Crypt teal ramps 3–5 | 10 % |
| Lacing, straps | Leather ramps 1–2, and hollow steel 2 for the lacing cords | 10 % |
| Cloak, padding | Abyssal cloth (new) | 20 % |
| Rivets, trim | Squire steel 4–5 | 5 % |

### New ramp

| Ramp | 1 darkest | 2 shadow | 3 base | 4 light | 5 highlight |
|---|---|---|---|---|---|
| Abyssal cloth (dark teal) | `#0E2026` | `#163038` | `#20444E` | `#2E5C66` | `#427882` |

The **Deep iron** ramp from Pack 5 (`#14161E` … `#586072`) is now the official **Abyssal iron** ramp: use it exactly.

**The T6 look rule:** T2 had a shine line, T3 wood grain, T4 glowing seams, T5 rays. **T6 has layers:** plates overlap in **rows**, and the bottom edge of every row has a **1-px teal underlight** (crypt teal ramp 3, with a ramp-4 pixel every 4 px), as if light is leaking from inside. Every teal stone is **round** (a 2×2 with a ramp-5 pixel top-left).

**Don't:** skulls, bones, spikes, horns, wings, glow textures (vanilla armor can't glow: the teal is painted), dragons.

## 3. Concept prompt

> Concept art sheet of a heavy dark knight's lamellar plate armor, front and back views on a standing figure: dark blue-grey iron in overlapping rows of plates laced together, the bottom edge of every row lit by a thin cold teal glow as if light leaks from inside, a closed great helm made of horizontal overlapping bands with a high collar up to the eyes, a narrow eye slit glowing teal and a low straight ridge crest, a solid breastplate with a round glowing teal crystal set in the middle, layered stepped shoulder plates, a dark teal cloak on the back, lamellar hip plates over the thighs, plated knees each with a small teal crystal, heavy layered square-toed boots. Stern, heavy, deep, eerie but colourful. Bright storybook fantasy colours, simple blocky shapes that could be made from cubes, plain light background. No skulls, no bones, no spikes, no horns, no wings, no dragons, no text.

Save picks in `art/concepts/abyssal_armor/`.

## 4. Files to make

| File | Size | Path |
|---|---|---|
| `abyssal_layer_1.png`, `abyssal_layer_2.png` | 64×32 | `assets/textures/models/armor/` |
| `abyssal_helmet.png`, `abyssal_chestplate.png`, `abyssal_leggings.png`, `abyssal_boots.png` | 16×16 | `assets/textures/item/` |
| `abyssal_armor_preview.bbmodel` | | `art/blockbench/` |

## 5. Texture layout

**Same areas as Squire's Steel (Spec 1 §5)**, with the UV guide images at the end of this pack. Copy your Sunforged preview model and load the new textures.

### Layer 1 (`abyssal_layer_1.png`)

| Area (x, y) | Used by | Paint |
|---|---|---|
| Head, x 0–31, y 0–15 | Helmet | **Front face** (x 8–15, y 8–15): **horizontal bands** of plate (4 bands of 2 rows each, each band's bottom row darker with the teal underlight pixels), the **eye slit** on y 10 (x 9–14) in crypt teal 4–5 inside an abyssal iron 1 frame; the **high collar** (the bevor) is the bottom 3 rows (y 13–15), a solid plate with 2 rivets. **Top** (x 8–15, y 0–7): plate, the **ridge crest** as a 2-px line down the middle (abyssal iron 5 with a ramp-1 shadow beside it). **R, L, back**: banded, teal underlights on each band. |
| Helmet shell, x 32–63, y 0–15 | Helmet | **The ridge crest** on the shell's **top face** (x 40–47, y 0–7): a 2-px-wide fin down the middle (x 43–44), front to back, abyssal iron 3–5. On the shell's **front face** (x 40–47, y 8–15) only the crest's front end (x 43–44, y 8–9). Everything else transparent. |
| Body, x 16–39, y 16–31 | Chestplate | **Front** (x 20–27, y 20–31): **lamellar rows** (each 2 rows tall) at the top and bottom, a solid **breastplate** in the middle (y 22–27) with the **round teal stone** (2×2) at x 23–24, y 24–25, the stone ringed with a 1-px squire steel 4 bezel. Lacing (hollow steel 2 dots) between the rows. **Back**: lamellar rows, the **cloak** (abyssal cloth 2–4, vertical folds) covering x 32–39, y 21–31. **Sides**: lamellar. **Top**: plate, the cloak's clasps (2 squire steel pixels). |
| Arms, x 40–55, y 16–31 | Chestplate | **Layered pauldrons** on the top 6 rows (y 20–25): **3 overlapping plates** stepping down (each 2 rows, each a little wider, the teal underlight on each). Rows y 26–28: lamellar. Rows y 29–31: a **gauntlet** with plated knuckles (y 31). **Top** (x 44–47, y 16–19): the top plate, a rivet. **Bottom**: leather. |
| Legs, x 0–15, y 16–31 | Boots | **Bottom 5 rows** (y 27–31): layered **sabatons** (2 bands), the **teal stone** (2×2) on the outer face on y 28–29, square **toe** plates on the front face (x 4–7) on y 30–31. Rows above transparent. **Bottom** (x 8–11, y 16–19): leather sole. |

### Layer 2 (`abyssal_layer_2.png`)

| Area | Used by | Paint |
|---|---|---|
| Body, x 16–39, y 16–31 | Leggings (waist) | Bottom 3 rows (y 29–31): a **heavy belt** (leather 1–2) with a square abyssal iron buckle. Above transparent. |
| Legs, x 0–15, y 16–31 | Leggings | Rows y 20–24: **lamellar tassets** over the thighs on the front and outer faces (rows of plates, teal underlights), **abyssal cloth padding** on the inner and back faces. Rows y 25–27: the **knee cop** on the front face (x 4–7): a round plate with a **teal stone** (2×2) in the middle. Rows y 28–31: layered greaves (2 bands). **Top**: abyssal cloth. |

## 6. Item icons (16×16)

| Icon | Shape | Must show |
|---|---|---|
| `abyssal_helmet` | A tall closed helm 10×12 with the ridge crest on top | The bands, the teal eye slit, the high collar |
| `abyssal_chestplate` | T-shape 12×12, the layered pauldrons to 15 px | The round teal stone, the lamellar rows with teal underlights |
| `abyssal_leggings` | Waist 10 px, legs 4 px wide each | The belt, the tassets, the knee stones |
| `abyssal_boots` | Two boots 5×6, toes left | The bands, the square toes, the ankle stone |

## 7. Done when

- [ ] Both layers paint every visible face; transparent elsewhere
- [ ] It reads as **deep, dark and layered with cold teal light**: underlights on every row, round teal stones; never black (the darkest pixels are abyssal iron 1, not pure black)
- [ ] Laid next to the five earlier tiers (Squire's Steel, Knightsteel, Wildwood, Emberforged, Sunforged), the six look clearly different (screenshot of the six previews)
- [ ] Four icons readable at real size; all six PNGs named and placed as in §4; art guide §8 checklist ticked

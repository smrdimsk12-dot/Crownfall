# Spec: Crownsteel armor set (T7)

> Asset #86. The T7 armor: **the Crownbearer's armor**, royal purple steel with gold **filigree**, made after the player reforges the Crown. Same two-layer layout as every tier armor (Specs 1, 11, 27, 47, 56, 77).
> Read the Art guide first. T7 is the **royal** tier: purple and gold are allowed here and nowhere lower.

## 1. What it is

The **Crownbearer's** armor (T7): the player has gathered all five shards. **Crownsteel** is steel folded with a sliver of each shard's element, and it comes out **deep royal purple** with a gold sheen. It's the armor of someone the realm could follow: a **king's** armor, but not the Emperor's (that one is black-violet and dark; this one is **bright purple and warm gold**).

- **Tier:** T7 Crownbearer. **Pieces:** helmet, chestplate, leggings, boots.
- **Model type:** vanilla armor layers (64×32, two files).

## 2. Design

**Silhouette words:** regal, upright, a crown-shaped crest, a cape-like back. Proud, not cruel.

| Piece | What it looks like |
|---|---|
| **Helmet** | An open **sallet** with a raised visor (the face shows: a ruler doesn't hide), and a **low crown crest**: five small gold points round the top, **all whole** (the reforged Crown's echo), a small gem of each shard's colour in the five points. |
| **Chestplate** | A smooth **royal purple breastplate** with gold **filigree** curling over it, the **reforged Crown** as a badge in the centre (a small gold crown with five coloured gems), round pauldrons with gold edges, a short **purple and gold cape** on the back of the body. |
| **Leggings** | Purple plate thighs with filigree, gold knee cops, a purple tasset skirt with a gold hem. |
| **Boots** | Purple plate sabatons with gold toe caps and a filigree curl on the ankle. |

**Colours:**

| Use | Ramp | Roughly how much |
|---|---|---|
| Plates | **Royal purple** ramps 2–5 (now official) | 55 % |
| Filigree, trim, crown | **Crown gold** ramps 2–5 (now official) | 25 % |
| Shard gems (5 colours) | Vine green (wood), ember (fire), sea-glass (water), tomb slate 4 (stone), skyglass (sky): one pixel each | 2 % |
| Cape lining, padding | Linen 4–5 | 13 % |
| Straps | Leather 2–3 | 5 % |

**The T7 look rule:** T2 shine line, T3 wood grain, T4 glowing seams, T5 rays, T6 layers. **T7 has filigree:** every gold edge sends out **thin curling lines** (1-px crown gold 4, ending in a ramp-5 curl) across the purple, like a king's engraving. Wherever five things can go, **five gems** in the shard colours, always in the same order: wood, fire, water, stone, sky (left to right).

**Don't:** skulls, wings, halos, dragons, black-violet (that's the Emperor), glow textures.

## 3. Concept prompt

> Concept art sheet of a regal royal knight's plate armor, front and back views on a standing figure: smooth bright royal purple plates with warm gold filigree curling across them, an open sallet helm with a raised visor and a low crest of five small gold crown points each with a small gem (green, orange, sea-green, grey, sky blue), a breastplate with a small gold crown badge set with the same five gems, round shoulder plates with gold edges, a short purple and gold cape on the back, purple plate thighs with gold knee cops and a purple skirt with a gold hem, purple plate boots with gold toe caps. Proud, kind, kingly. Bright storybook fantasy colours, simple blocky shapes that could be made from cubes, plain light background. No wings, no halo, no skulls, no dragons, no text.

Save picks in `art/concepts/crownsteel_armor/`.

## 4. Files to make

| File | Size | Path |
|---|---|---|
| `crownsteel_layer_1.png`, `crownsteel_layer_2.png` | 64×32 | `assets/textures/models/armor/` |
| `crownsteel_helmet.png`, `crownsteel_chestplate.png`, `crownsteel_leggings.png`, `crownsteel_boots.png` | 16×16 | `assets/textures/item/` |
| `crownsteel_armor_preview.bbmodel` | | `art/blockbench/` |

## 5. Texture layout

**Same areas as Squire's Steel (Spec 1 §5)**, with the UV guide images at the end of this pack. Copy your Abyssal preview model and load the new textures.

### Layer 1 (`crownsteel_layer_1.png`)

| Area (x, y) | Used by | Paint |
|---|---|---|
| Head, x 0–31, y 0–15 | Helmet | **Front face** (x 8–15, y 8–15): the sallet's brim on y 8–9 (purple with a gold edge), the **raised visor** shown as a gold-edged band on y 8–10, then the **face opening** on y 11–15 (x 9–14) **transparent** (the player's face shows), the cheek guards at x 8 and x 15 purple. **Top** (x 8–15, y 0–7): purple with filigree. **R, L, back**: purple, a gold band on the bottom row with filigree rising from it. |
| Helmet shell, x 32–63, y 0–15 | Helmet | **The crown crest:** on the shell's front, back and side faces, **five small gold points** standing up from the top edge (2 px tall, 1 px wide, ramp 3–5, the tip ramp 5) with **one gem pixel** under each point, in the order wood, fire, water, stone, sky round the head (front centre = water). Everything else transparent. |
| Body, x 16–39, y 16–31 | Chestplate | **Front** (x 20–27, y 20–31): royal purple breastplate (ramps 2–4, a soft ramp-5 curve on the chest), the **crown badge** centred on y 22–25: a gold crown 4×3 with the five gem pixels in a row under it; **filigree** curling out from the badge and from the gold edges; a gold belt line on y 30. **Back**: the **cape** (purple ramps 2–4 with a gold hem on y 31, linen lining showing at the edges). **Sides**: purple with filigree. **Top**: purple, gold edge. |
| Arms, x 40–55, y 16–31 | Chestplate | **Round pauldrons** on y 20–24 with a gold rim and filigree on y 24. Rows y 25–28: purple plate, a gold band on y 26. Rows y 29–31: purple gauntlet with gold knuckles. **Top**: purple with a gold dot. **Bottom**: leather. |
| Legs, x 0–15, y 16–31 | Boots | **Bottom 5 rows** (y 27–31): purple sabatons, **gold toe caps** on the front face (x 4–7) on y 30–31, a **filigree curl** on the outer face on y 28–29. Rows above transparent. **Bottom**: leather. |

### Layer 2 (`crownsteel_layer_2.png`)

| Area | Used by | Paint |
|---|---|---|
| Body, x 16–39, y 16–31 | Leggings (waist) | Bottom 3 rows (y 29–31): a gold belt with a small crown buckle. Above transparent. |
| Legs, x 0–15, y 16–31 | Leggings | Rows y 20–24: purple plate thighs (front and outer) with filigree, a purple **tasset** with a gold hem on the front (y 20–22). Inner and back faces: linen padding. Rows y 25–27: **gold knee cop** on the front face (x 4–7). Rows y 28–31: purple greaves, a gold band on y 30. **Top**: linen. |

## 6. Item icons (16×16)

| Icon | Shape | Must show |
|---|---|---|
| `crownsteel_helmet` | An open sallet 11×10 with the five crown points above | The open face, the gold crown points with gem pixels |
| `crownsteel_chestplate` | T-shape 12×12, round pauldrons to 15 px | The crown badge with five gems, filigree, a hint of the cape |
| `crownsteel_leggings` | Waist 10 px, legs 4 px wide each | The gold belt and knee cops, filigree |
| `crownsteel_boots` | Two boots 5×6, toes left | Purple, gold toe caps, the curl |

## 7. Done when

- [ ] Both layers paint every visible face; transparent elsewhere (and the helmet's face opening transparent)
- [ ] It reads as **royal purple and warm gold with filigree**, clearly different from the Emperor's black-violet
- [ ] The five shard gems always in the same order
- [ ] Laid next to the six earlier tiers, the seven look clearly different (screenshot)
- [ ] Four icons readable at real size; all six PNGs named and placed as in §4; art guide §8 checklist ticked

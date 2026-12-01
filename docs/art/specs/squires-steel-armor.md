# Spec: Squire's Steel armor set (T1)

> Asset #1 of the first three. Start here: it is pure pixel art (no modelling), and it teaches the palette, shading and UV layouts you need for the mobs.
> Read `../art-guide.md` first.

## 1. What it is

The armor a new **Squire** earns in Act I, right before facing the Bandit Lord. The first armor in the pack that is **better than iron**, but still humble: a padded cloth jacket with a few steel plates strapped on, the kind of kit a knight hands to a teenager. It must look clearly *cheaper* than the T2 Knightsteel that comes next (shiny steel and blue heraldry), and clearly *better made* than vanilla iron.

- **Tier:** T1 Squire. **Where:** crafted after the first quests; worn for the whole Bandit Fort chapter.
- **Pieces:** helmet, chestplate, leggings, boots.
- **Model type:** vanilla-style armor (two flat textures wrapped on the player model). No GeckoLib for this set: T1 armor should look like it belongs next to vanilla gear, it works with armor trims and the Transmog mod, and it is the easiest possible first asset. 3D GeckoLib armor is saved for showpiece sets later (T4 and up).

## 2. Design

**Silhouette words:** padded, strapped, practical, a squire's first kit.

| Piece | What it looks like |
|---|---|
| **Helmet** | A rounded steel skull cap with a **nose guard** (nasal) coming down over the nose, worn over a **padded linen coif** that covers the ears and the back of the neck. Face fully visible apart from the nose guard. A brass rivet on each side of the brow band. |
| **Chestplate** | A **quilted gambeson** (padded linen jacket, vertical stitched lines) with a **steel breastplate** over the upper chest, held by two **leather straps** crossing at the back. A brown leather belt with a brass buckle at the waist. Sleeves are padded linen with **small steel shoulder plates** (spaulders) on top. |
| **Leggings** | Padded linen trousers with **steel knee plates** (round, 4 px) and a leather strap below each knee. The waistband is leather. |
| **Boots** | Brown leather boots up to mid-shin, a **steel toe cap** and a turned-down cuff at the top. |

**Colours** (ramps from art guide §3.2):

| Use | Ramp | Roughly how much |
|---|---|---|
| Steel plates (helmet, breastplate, spaulders, knee plates, toe caps) | Squire steel | 40 % |
| Gambeson and coif | Linen | 35 % |
| Straps, belt, boots | Leather | 20 % |
| Rivets, buckle | Brass | 5 % |

Keep the steel **dull**: ramp 5 (`#D9DBDD`) only as a one-pixel highlight line along the top edge of each plate. Shiny steel is T2's look.

**Don't:** heraldry or coloured tabards (T2), gold (T5), spikes, skulls, anything dragon-shaped.

## 3. Concept prompts

Use these to get a reference picture before painting. Don't paint over the AI image; it's only for the look.

**Image generator:**

> Concept art sheet of a young medieval squire's armor, front view and back view, full body character standing in a neutral pose. Rounded steel skull cap with a nose guard over a padded linen coif, quilted off-white linen gambeson with vertical stitching, small dull steel breastplate held by crossed brown leather straps, small steel shoulder plates, brown leather belt with brass buckle, padded linen trousers with round steel knee plates, brown leather boots with steel toe caps. Humble, practical, slightly worn but clean. Bright storybook fantasy lighting, plain light background. Simple shapes, readable silhouette, blocky low-poly style that could be made from cubes. No dragons, no gold, no heraldry, no text.

**Tripo3D (text to 3D):**

> Blocky cube-based medieval squire in padded linen gambeson, dull steel nose-guard helmet over a linen coif, small steel breastplate with crossed leather straps, steel shoulder plates, steel knee plates, brown leather boots with steel toe caps, T-pose, Minecraft-like proportions (head 8 units, body 8x12x4, arms and legs 4x12x4), plain colours, no dragons, no gold.

Take front, side and back screenshots of the Tripo3D result and keep them in `art/concepts/squires_steel_armor/`.

## 4. Files to make

| File | Size | Path |
|---|---|---|
| `squires_steel_layer_1.png` | 64×32 | `custom-mod/src/main/resources/assets/crownfall/textures/models/armor/` |
| `squires_steel_layer_2.png` | 64×32 | same folder |
| `squires_steel_helmet.png` | 16×16 | `custom-mod/src/main/resources/assets/crownfall/textures/item/` |
| `squires_steel_chestplate.png` | 16×16 | same folder |
| `squires_steel_leggings.png` | 16×16 | same folder |
| `squires_steel_boots.png` | 16×16 | same folder |

## 5. Texture layout (the two armor layers)

Minecraft draws armor as slightly bigger boxes around the player's head, body, arms and legs. **Layer 1** is used by the helmet, chestplate and boots. **Layer 2** is used by the leggings. The layout is fixed by the game: every area must be painted exactly where the UV guide shows it.

UV guides (open them as a layer under your painting, then hide or delete that layer before saving):

- `docs/art/templates/armor_layer_1_uv_guide_64x32.png` (real size) and `..._large.png` (labelled, 16× bigger)
- `docs/art/templates/armor_layer_2_uv_guide_64x32.png` and `..._large.png`

![Layer 1 UV guide](../templates/armor_layer_1_uv_guide_large.png)

Each part is a box unfolded like a paper cut-out: **top** and **bottom** in the first row, then **R** (the character's right side), **front**, **L** (left side) and **back** in the second row. R/L are the character's own sides.

### Layer 1 (`squires_steel_layer_1.png`)

| Area (x, y in pixels) | Box | Used by | Paint |
|---|---|---|---|
| Head, x 0–31, y 0–15 | 8×8×8 at 0,0 | Helmet | **Front face** (x 8–15, y 8–15): mostly **transparent** so the face shows. Paint the brow band on the top 2 rows (y 8–9), the coif down both side columns (x 8 and x 15) and a 2-px-wide **nose guard** in the middle columns (x 11–12) from y 10 down to y 13. **Top** (x 8–15, y 0–7): the steel cap, a highlight ridge front-to-back down the middle. **R, L, back** (y 8–15): steel cap on the top 3 rows, linen coif on the rows below (stitch lines every 2 px), the coif hangs to the bottom edge. One brass rivet pixel on R and L at row y 9. **Bottom** (x 16–23, y 0–7): transparent. |
| Helmet shell, x 32–63, y 0–15 | 8×8×8 at 32,0, drawn 0.5 px outside the head | Helmet | Mostly **transparent**. Use it for depth: repeat the **nose guard** (x 43–44, y 10–13) and the **brow band** (row y 8 on front, R, L and back) so they stick out from the face. Everything else transparent. |
| Body, x 16–39, y 16–31 | 8×12×4 at 16,16 | Chestplate | **Front** (x 20–27, y 20–31): gambeson with vertical stitch lines every 2 px; **steel breastplate** over rows y 20–25 (with a 1-px highlight on the top edge and a ramp-2 shadow on the bottom edge); **belt** on rows y 29–30 with a 2×2 brass buckle in the middle. **Back** (x 32–39, y 20–31): gambeson with the two **leather straps** crossing in an X from the shoulders to the belt, belt continues. **Sides** R (x 16–19) / L (x 28–31): gambeson, belt continues. **Top** (x 20–27, y 16–19): linen with a 1-px steel edge at the front. **Bottom**: leather. |
| Arms, x 40–55, y 16–31 | 4×12×4 at 40,16 (both arms share it, mirrored) | Chestplate | **Shoulder plate** on the top 4 rows of every side face (y 20–23) in steel, with a 1-px brass rivet on the outer side (R face, x 40–43). Below: padded linen sleeve with horizontal quilting every 3 px. Bottom 1 row (y 31): leather cuff. **Top** (x 44–47, y 16–19): steel. **Bottom** (x 48–51, y 16–19): linen. |
| Legs, x 0–15, y 16–31 | 4×12×4 at 0,16 (both legs, mirrored) | Boots | Only the **bottom 5 rows** (y 27–31) are painted: leather boot with a 1-row turned-down cuff (y 27, ramp 4) and the **steel toe cap** on the front face only (x 4–7, y 30–31). Rows y 20–26 **transparent**. **Bottom** (x 8–11, y 16–19): dark leather sole (ramp 1–2). **Top** (x 4–7, y 16–19): transparent. |

### Layer 2 (`squires_steel_layer_2.png`)

| Area | Box | Used by | Paint |
|---|---|---|---|
| Body, x 16–39, y 16–31 | 8×12×4 at 16,16 | Leggings (waist) | Only the **bottom 3 rows** (y 29–31) on front, sides and back: leather waistband with 1-px brass rivets every 3 px. Everything above **transparent** (the chestplate covers it). |
| Legs, x 0–15, y 16–31 | 4×12×4 at 0,16 (both legs) | Leggings | Padded linen with vertical stitching on all four side faces. **Knee plate** on the front face (x 4–7) on rows y 22–25: a round steel plate (corner pixels left as linen so it reads round), with a 1-px leather strap on row y 26 wrapping all the way around (front, sides, back). **Top** (x 4–7, y 16–19): linen. Bottom (x 8–11): linen. |

Tip: paint the **front** faces first and check them on a model, then do sides and back. Most players see your armor from behind (third person) and from the front (other players), so the back matters as much as the front.

### How to preview it (before the mod exists)

The mod code that loads this set isn't written yet, so preview in Blockbench:

1. *File → New → Generic Model*, **Box UV on**, texture size 64×32.
2. Add four cubes with these sizes, UV offsets and Inflate values (1 unit = 1 pixel):

   | Cube | Size | Position (from) | UV offset | Inflate |
   |---|---|---|---|---|
   | head | 8×8×8 | −4, 24, −4 | 0, 0 | 1.0 |
   | helmet_shell | 8×8×8 | −4, 24, −4 | 32, 0 | 1.5 |
   | body | 8×12×4 | −4, 12, −2 | 16, 16 | 1.0 |
   | arm (×2, second with Mirror UV) | 4×12×4 | ±4 to ±8, 12, −2 | 40, 16 | 1.0 |
   | leg (×2, second with Mirror UV) | 4×12×4 | 0 to ±4, 0, −2 | 0, 16 | 1.0 |

3. Load `squires_steel_layer_1.png` as the texture. Spin the model and check every face. For layer 2, change the leg and body cubes' Inflate to 0.5 and load layer 2.

## 6. Item icons (16×16)

Inventory icons in the style of vanilla's armor icons: front view, a 1-px dark outline (ramp 1 of the main material, never black), lit from the top-left, transparent background. They must be recognisable as "the helmet with the nose guard", "the padded jacket with a breastplate" and so on.

| Icon | Shape (inside the 16×16) | Must show |
|---|---|---|
| `squires_steel_helmet` | Dome about 10 px wide × 7 px tall in the upper middle, coif flaps hanging 3 px lower on both sides | The nose guard (2 px wide) dropping from the brow, the linen coif under the steel |
| `squires_steel_chestplate` | T-shape: jacket 10 px wide × 12 px tall with short sleeves out to 14 px | Linen body, steel breastplate on the upper half, brown belt with brass buckle |
| `squires_steel_leggings` | Waistband 10 px wide, two legs 4 px wide each, 13 px tall | Linen with stitch lines, round steel knee plates, leather waistband |
| `squires_steel_boots` | Two boots side by side, each 5 px wide × 7 px tall, toes pointing left | Leather with the cuff, steel toe caps |

## 7. Done when

- [ ] Both layers paint every visible face; transparent everywhere else (no stray pixels on the face of the helmet)
- [ ] Looks humbler than T2 (no shiny steel, no heraldry), but clearly better than vanilla iron
- [ ] Previewed in Blockbench from all sides, front and back both look finished
- [ ] Four 16×16 icons, readable at real size (zoom out to 100 % and check)
- [ ] All six PNGs named and placed as in §4; concept images saved; art guide §8 checklist ticked

Later (not now): the **light** set (*Squire's Leathers*) and **heavy** set (*Squire's Mail*) reuse this exact layout with different paint.

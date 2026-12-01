# Spec: Knightsteel armor set (T2)

> Asset #11. Pixel art again: the same two-layer layout you used for Squire's Steel (Spec 1), now for the **T2 knight's armor**. The jump from T1 to T2 must be obvious at a glance: from patched linen and dull plates to **full shining plate and heraldic blue**.
> Read the Art guide first. Uses the Knightsteel and heraldic blue ramps (Spec 8).

## 1. What it is

The armor of a **Knight of the Crown**: the player makes it in Act II after beating the Bandit Lord, and wears it into the Ruined Cathedral. It's the first armor that makes the player look like a hero.

- **Tier:** T2 Knight. **Pieces:** helmet, chestplate, leggings, boots.
- **Model type:** vanilla-style armor layers (64×32, two files), same as Squire's Steel. No GeckoLib.

## 2. Design

**Silhouette words:** proud, polished, heraldic. Full plate, a knight on a banner.

| Piece | What it looks like |
|---|---|
| **Helmet** | A rounded **armet** with a **T-shaped face opening** (eyes and nose/mouth line visible), a raised **comb ridge** running front to back along the top, and a **short blue plume** at the back of the comb. Cheek plates down both sides. |
| **Chestplate** | Full **breastplate and backplate** in Knightsteel, worn under a **heraldic blue surcoat** that's split at the front (the breastplate shows in a 4-px-wide band down the middle). On the chest a small **crown** emblem (linen points, brass band). **Round pauldrons** on the shoulders with 1-px brass trim, **plate vambraces** on the forearms, gauntlets at the wrist. Brown sword belt with a brass buckle. |
| **Leggings** | Plate **cuisses** (thighs) and **round knee cops** with a little fan wing on the outside, the surcoat's blue skirt hem showing at the top. Mail between the plates. |
| **Boots** | Plate **sabatons** (pointed, segmented steel feet) and greaves up to mid-shin. |

**Colours:**

| Use | Ramp | Roughly how much |
|---|---|---|
| Plates | Knightsteel | 55 % |
| Surcoat, plume | Heraldic blue | 25 % |
| Crown emblem | Linen ramps 4–5 | 3 % |
| Belt, straps | Leather | 7 % |
| Trim, rivets, buckle | Brass | 5 % |
| Mail (gaps) | Knightsteel ramps 2–3 in a ring pattern | 5 % |

**The T2 shine rule:** every plate gets a **ramp-5 shine line** along its top-left edge and a ramp-2 shadow line along its bottom-right edge. That shine is what says "T2" next to the dull T1 set. Big plate areas stay **calm**: flat ramp 3 with the shine and shadow lines, no noise.

**Don't:** gold (brass only), gems, glowing runes, spikes, dragon crests. No tarnish: this is the clean, proud version (the Cursed Templars show what happens to it).

## 3. Concept prompts

**Image generator:**

> Concept art sheet of a proud young medieval knight's full plate armor, front and back views, standing in a neutral pose. Polished silver plate armor with a cool blue tint, rounded armet helmet with a T-shaped face opening, a comb ridge and a short blue plume, round shoulder plates with thin brass trim, a heraldic blue surcoat split at the front with a small white crown emblem on the chest, brown sword belt with a brass buckle, plate thighs with round knee plates, segmented pointed steel boots. Heroic, clean, bright storybook fantasy lighting, plain light background, simple blocky shapes that could be made from cubes. No gold, no gems, no dragons, no text.

**Tripo3D:**

> Blocky cube-based knight in full shining plate armor, Minecraft proportions (head 8 units, body 8x12x4, arms and legs 4x12x4), armet helmet with T-shaped face opening and short blue plume, round pauldrons, blue surcoat with white crown, plate legs with round knee plates, pointed steel sabatons, T-pose, plain colours.

Save picks in `art/concepts/knightsteel_armor/`.

## 4. Files to make

| File | Size | Path |
|---|---|---|
| `knightsteel_layer_1.png` | 64×32 | `assets/textures/models/armor/` |
| `knightsteel_layer_2.png` | 64×32 | same folder |
| `knightsteel_helmet.png`, `knightsteel_chestplate.png`, `knightsteel_leggings.png`, `knightsteel_boots.png` | 16×16 each | `assets/textures/item/` |
| `knightsteel_armor_preview.bbmodel` | | `art/blockbench/` |

## 5. Texture layout

**Exactly the same areas as Squire's Steel** (Spec 1 §5). Use the same UV guide images under your painting (they're at the end of this pack too), and the same preview model in Blockbench (Generic Model, Box UV, 64×32; you can open your `squires_steel_armor_preview.bbmodel`, *Save As* `knightsteel_armor_preview.bbmodel` and load the new textures).

### Layer 1 (`knightsteel_layer_1.png`)

| Area (x, y) | Box | Used by | Paint |
|---|---|---|---|
| Head, x 0–31, y 0–15 | 8×8×8 at 0,0 | Helmet | **Front face** (x 8–15, y 8–15): a **T-shaped opening, transparent**: the eye bar across rows y 10–11 (columns x 9–14) and the mouth slot down columns x 11–12 from y 12 to y 15. Everything else on the front is plate: brow band on rows y 8–9 with a shine line on y 8, cheek plates on x 8–10 and x 13–15. **Top** (x 8–15, y 0–7): plate with the **comb ridge** down the middle (columns x 11–12): ramp 5 on x 11, ramp 2 on x 12. **R, L, back** (y 8–15): plate; cheek plates' edges on R and L with brass rivets at y 10; a 1-px ramp-2 line where the cheek plate meets the skull. **Bottom**: transparent. |
| Helmet shell, x 32–63, y 0–15 | 8×8×8 at 32,0 (drawn 0.5 px outside) | Helmet | **Plume:** on the shell's top face (x 40–47, y 0–7) paint a **2-px-wide blue stripe** on columns x 43–44 from y 4 to y 7 (the back half), and on the **back face** (x 56–63, y 8–15) columns x 59–60 from y 8 to y 10. Repeat the **comb ridge** on the top face (x 43–44, y 0–3, plate). Everything else transparent. |
| Body, x 16–39, y 16–31 | 8×12×4 at 16,16 | Chestplate | **Front** (x 20–27, y 20–31): the surcoat in blue on columns x 20–21 and x 26–27, the **breastplate showing in the middle** (x 22–25) from y 20 to y 28 with a shine line on x 22. The **crown emblem** sits on the breastplate band: 2×2 at x 23–24, y 22–23, the top row two linen points, the bottom row brass. **Belt** on y 29 (leather, 2×1 brass buckle at x 23–24). Surcoat hem y 30–31 blue with a ramp-4 edge. **Back** (x 32–39): surcoat blue all over with a centre split line (ramp 1) from y 27 down; belt on y 29. **Sides** R (x 16–19) / L (x 28–31): surcoat blue, belt continues. **Top** (x 20–27, y 16–19): plate (shoulders) with a shine line at the front. |
| Arms, x 40–55, y 16–31 | 4×12×4 at 40,16 | Chestplate | **Pauldron** on the top 4 rows of every side (y 20–23): rounded plate (shine on top, ramp 2 underneath), **brass trim** on y 23. Rows y 24–26: **mail** (ring pattern: alternate ramp 2 and ramp 3 pixels, ramp 4 dots). Rows y 27–30: **vambrace** plate with a shine line. Row y 31: gauntlet cuff (plate ramp 2 with a brass rivet on the outer face). **Top** (x 44–47, y 16–19): plate. **Bottom** (x 48–51): plate ramp 2 (gauntlet). |
| Legs, x 0–15, y 16–31 | 4×12×4 at 0,16 | Boots | **Bottom 6 rows only** (y 26–31): plate greave on y 26–28 (shine on y 26), **sabaton** on y 29–31: three steel segments (a ramp-2 line on y 29 and y 30) with the toe pointed on the front face (x 4–7: the outer two pixels of y 31 ramp 2, the inner two ramp 4). Rows y 20–25 transparent. **Bottom** (x 8–11, y 16–19): ramp 1–2 sole. |

### Layer 2 (`knightsteel_layer_2.png`)

| Area | Box | Used by | Paint |
|---|---|---|---|
| Body, x 16–39, y 16–31 | 8×12×4 at 16,16 | Leggings (waist) | Bottom 3 rows (y 29–31): mail skirt (ring pattern) with a blue hem line on y 31. Everything above transparent. |
| Legs, x 0–15, y 16–31 | 4×12×4 at 0,16 | Leggings | **Top 2 rows** (y 20–21): blue surcoat hem showing on all four faces. Rows y 22–25: plate **cuisse** (shine on y 22). Rows y 26–28: **knee cop** on the front face (x 4–7): round plate (corners mail so it reads round) with a ramp-5 dot in the centre; on the **outer side face** a 2×3 fan wing (plate, ramp 4 with ramp 2 lines). Rows y 26–31 on the other faces: mail. **Top** (x 4–7, y 16–19): blue. Bottom: mail. |

Paint the front first, check on the preview model, then sides and back. Look at it next to your Squire's Steel preview: the difference should be obvious from across the room.

## 6. Item icons (16×16)

Same style as the Squire's Steel icons (front view, ramp-1 outline of the main material, lit from the top-left, transparent background). The shine line on each plate makes them sparkle in the inventory.

| Icon | Shape | Must show |
|---|---|---|
| `knightsteel_helmet` | Rounded helm 10 px wide × 10 px tall, centred | The **T opening** (transparent or ramp 1), the comb ridge highlight, a 2-px blue plume curling off the back to the top-right |
| `knightsteel_chestplate` | T-shape 10 × 12 with round pauldrons out to 14 px | Blue surcoat split over a shining breastplate, the small crown, brass pauldron trim |
| `knightsteel_leggings` | Waist 10 px, legs 4 px wide each, 13 px tall | Blue hem at the top, shining plate thighs, round knee cops with the fan wing |
| `knightsteel_boots` | Two sabatons side by side, 5×7 each, toes pointing left | Segmented pointed plate feet |

## 7. Done when

- [ ] Both layers paint every visible face; transparent everywhere else (the helmet's T opening shows the face)
- [ ] Next to Squire's Steel it looks clearly **T2**: shine lines, heraldic blue, full plate
- [ ] Previewed from all sides in Blockbench (screenshots front and back included)
- [ ] Four icons readable at real size
- [ ] All six PNGs named and placed as in §4; concepts saved; art guide §8 checklist ticked

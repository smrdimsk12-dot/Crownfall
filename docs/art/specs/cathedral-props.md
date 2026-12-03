# Spec: Cathedral props (6 decorative blocks)

> Asset #14. Six **static block models** for the Ruined Cathedral (Spec 13): no bones, no animation. They teach the **Java Block/Item** format properly (you used it for the held weapons) and make the cathedral feel special instead of "vanilla blocks in a big room". The builders place vanilla stand-ins; the code swaps in these.
> Read the Art guide first. Colours: Knightsteel, brass, linen, heraldic blue, cursed tarnish, candle flame, plus the new **holy stone** ramp below.

## 1. What they are

| # | Block ID | Size | What it's for |
|---|---|---|---|
| 1 | `sun_shrine` (+ `sun_shrine_cursed` texture) | 1 × 2 blocks tall | The **Oath shrine** of the Church of the Sun: the player kneels here to take an Oath (the code handles it). The cursed texture is used in the cathedral until the Paladin dies, then the code swaps it to the clean one |
| 2 | `candelabrum` | 1 block, about 1.9 tall | Tall standing candle holder; gives light (level 12) |
| 3 | `reliquary` | Smaller than a block | A little house-shaped casket for holy relics; decorative (the loot is in chests) |
| 4 | `knight_effigy_head` + `knight_effigy_foot` | 2 blocks long (two models, like a bed) | A stone knight lying on his tomb |
| 5 | `great_bell_cracked` | 1 block, hanging | The cathedral's big bell, cracked |
| 6 | `sunglass` + `sunglass_pane` | Glass block and pane | Yellow-and-blue stained glass with a sun motif |

### New ramp

| Ramp | 1 darkest | 2 shadow | 3 base | 4 light | 5 highlight |
|---|---|---|---|---|---|
| Holy stone (white calcite) | `#8E8A80` | `#B3AEA3` | `#D2CDC1` | `#E6E2D8` | `#F4F1EA` |

## 2. How to make a Java block model

1. *File → New → **Java Block/Item***. Name it as the Block ID.
2. Build the cubes from the tables. Java block models live in a 16 × 16 × 16 block space; they may go from **−16 to 32** on any axis, but **keep everything inside the block's footprint** (0..16 on X and Z) unless the table says otherwise. Rotations: Java models only allow **one axis per cube** and only **−45, −22.5, 0, 22.5, 45°**.
3. *Textures → Create Texture → Template*, resolution 16 (1 pixel per unit). Paint.
4. *File → Export → Export Block/Item Model* → `<id>.json`; save the texture as `<id>.png`; save the project as `<id>.bbmodel`.
5. In the **Display** tab, set **gui** to rotation 30, 225, 0 and scale 0.625 (the standard block-in-inventory view) and **ground** scale 0.25. Leave the rest at the defaults.

The model faces **north**: its "front" is the −Z side, like everything else.

## 3. Concept prompt (one sheet)

> Prop concept sheet for a ruined white cathedral of a sun religion, six objects on a plain light background: a waist-high white stone shrine with a large brass sun disc on top and a kneeling step in front; a tall iron candelabrum with three lit candles; a small house-shaped reliquary casket of brass and blue enamel; a stone tomb with a carved knight lying on top, hands folded on a sword; a large cracked bronze-brass church bell on a wooden yoke; a stained glass panel with a yellow sun and light-blue rays. Clean, holy, a little worn. Bright storybook fantasy style, blocky shapes that could be made from cubes. No skulls, no dragons, no text.

Save picks in `art/concepts/cathedral_props/`.

## 4. Files to make

| File | Folder (`assets/` = `custom-mod/src/main/resources/assets/crownfall/`) |
|---|---|
| `sun_shrine.json`, `candelabrum.json`, `reliquary.json`, `knight_effigy_head.json`, `knight_effigy_foot.json`, `great_bell_cracked.json` | `assets/models/block/` |
| `sun_shrine.png`, `sun_shrine_cursed.png`, `candelabrum.png`, `reliquary.png`, `knight_effigy.png` (shared by both halves), `great_bell_cracked.png` | `assets/textures/block/` |
| `sunglass.png`, `sunglass_pane_top.png` (16×16 each) | `assets/textures/block/` |
| `.bbmodel` for each model | `art/blockbench/` |

The coder writes the blockstate files and the pane models (vanilla pane templates); you make the textures.

## 5. The props

### 5.1 Sun shrine (2 blocks tall)

The model is one block whose cubes go up to y 32 (the code makes the block 2 tall).

| Cube | Size (W×H×D) | From → To | Notes |
|---|---|---|---|
| base | 14×4×14 | 1, 0, 1 → 15, 4, 15 | Holy stone plinth, a moulding line (ramp 2) on the top edge |
| step | 12×2×4 | 2, 0, −3 → 14, 2, 1 | The **kneeling step** in front (sticks out 3 px past the block: allowed, it's low) |
| pillar | 8×16×8 | 4, 4, 4 → 12, 20, 12 | Holy stone column; a carved **sun** (linen ramps on holy stone) on the front face |
| capital | 12×3×12 | 2, 20, 2 → 14, 23, 14 | Wider top, chiseled pattern |
| sun_disc | 12×11×1 | 2, 21, 7.5 → 14, 32, 8.5 | **Brass sun**, standing upright facing front. Paint a round disc with rays; outer corners transparent. Its top (y 32) is the top of the model |
| sun_back_brace | 2×6×2 | 7, 23, 8.5 → 9, 29, 10.5 | Holds the disc up from behind |

**Clean texture:** holy stone, bright brass sun with ramp-5 rays, a blue cloth runner (heraldic blue) hanging down the front of the base. **Cursed texture (same layout):** tarnish veins from the sun down the pillar; the brass sun **half tarnished** (right half), the cloth faded and ash-stained, cracks in the stone (ramp 1 lines).

### 5.2 Candelabrum (about 1.9 blocks tall)

| Cube | Size | From → To | Notes |
|---|---|---|---|
| foot | 8×1×8 | 4, 0, 4 → 12, 1, 12 | Iron (Knightsteel ramps 1–3, not polished) |
| foot_cross_x | 12×1×2 | 2, 0, 7 → 14, 1, 9 | Tripod feel |
| foot_cross_z | 2×1×12 | 7, 0, 2 → 9, 1, 14 | |
| stem | 2×18×2 | 7, 1, 7 → 9, 19, 9 | Iron with two brass rings painted at y 6 and 12 |
| arms | 12×1×2 | 2, 19, 7 → 14, 20, 9 | Cross arm |
| cup_l / cup_c / cup_r | 3×2×3 each | 2, 20, 6.5 / 6.5, 20, 6.5 / 11, 20, 6.5 (+3, +2, +3) | Brass cups at both ends and the middle |
| candle_l / candle_c / candle_r | 2×4×2 / 2×6×2 / 2×4×2 | centred in each cup, starting at y 22 | Linen ramps 4–5 (wax), drips in ramp 3 |
| flame ×3 | 1×2×1 | on top of each candle | Candle flame ramp (5 in the centre) |

Ends up about 30 px tall with the flames. Paint melted wax running down the cups.

### 5.3 Reliquary (12 × 10 × 8 px)

| Cube | Size | From → To | Notes |
|---|---|---|---|
| feet ×4 | 2×1×2 | at the four corners of 2..14 × 4..12 | Brass |
| box | 12×6×8 | 2, 1, 4 → 14, 7, 12 | **Heraldic blue enamel** panels framed in brass, a tiny sun on the front |
| roof_l | 12×3×5 | 2, 7, 4 → 14, 10, 9, rotated −22.5° on X | Pitched lid (like a little house) |
| roof_r | 12×3×5 | 2, 7, 7 → 14, 10, 12, rotated 22.5° on X | |
| ridge | 12×1×1 | 2, 10, 7.5 → 14, 11, 8.5 | Brass ridge with 3 tiny knobs painted |

### 5.4 Knight's effigy (2 blocks long)

Two models, like a bed: **head** (the half with the knight's head, at the north end) and **foot**. Both share `knight_effigy.png`. The coder places them as one 2-block object.

**Tomb base** (both halves): holy stone, 16 × 8 × 16, `0, 0, 0 → 16, 8, 16`, with carved arches on the sides (ramp 2 lines) and a moulding on the top edge.

**The knight** (lying on his back, head to the north, in holy stone with a slight Knightsteel tint so he reads as "stone armor"):

| Half | Cube | Size | From → To | Notes |
|---|---|---|---|---|
| head | pillow | 10×2×5 | 3, 8, 1 → 13, 10, 6 | Stone cushion with tassels painted |
| head | head | 6×5×6 | 5, 8, 1 → 11, 13, 7 | Helmeted head, face up, eyes closed (painted) |
| head | chest | 10×4×9 | 3, 8, 7 → 13, 12, 16 | Breastplate; **hands folded** on the sword's hilt painted on top |
| head | sword_hilt | 6×1×2 | 5, 12, 11 → 11, 13, 13 | Guard across the chest |
| foot | legs | 8×3×12 | 4, 8, 0 → 12, 11, 12 | Plate legs side by side |
| foot | sword_blade | 2×1×12 | 7, 11, 0 → 9, 12, 12 | Lies down the middle of the legs |
| foot | feet | 8×4×3 | 4, 8, 12 → 12, 12, 15 | Sabatons pointing up |
| foot | hound | 6×4×2 | 5, 8, 15 → 11, 12, 16 | A small **dog** at his feet (loyalty), painted on the cube |

Paint the whole knight in holy stone with ramp-2 carved lines for the armor plates, and a few cracks.

### 5.5 Cracked great bell

Hangs from the block above (the model's top is y 16, the bell hangs down to y 1).

| Cube | Size | From → To | Notes |
|---|---|---|---|
| yoke | 14×2×4 | 1, 14, 6 → 15, 16, 10 | Dark oak beam (leather ramps 1–3) |
| crown | 4×2×4 | 6, 12, 6 → 10, 14, 10 | Brass loop |
| shoulder | 8×3×8 | 4, 9, 4 → 12, 12, 12 | Top of the bell |
| waist | 10×5×10 | 3, 4, 3 → 13, 9, 13 | |
| lip | 12×3×12 | 2, 1, 2 → 14, 4, 14 | Flared bottom |
| clapper | 2×4×2 | 7, 0, 7 → 9, 4, 9 | Iron, hanging just below the lip |

Paint: **brass** (darker, ramps 1–4: old bronze), a band of sun motifs round the waist, a **crack** (ramp 1, 1 px) running from the lip up the front to the shoulder, with a chip missing at the lip (transparent notch on the lip's front face).

### 5.6 Sunglass (block and pane)

`sunglass.png` (16×16): a stained-glass panel: a **yellow sun** in the centre (5×5 disc, candle flame ramps 3–5 for glow-like colour), **light-blue rays** (heraldic blue ramps 4–5) radiating to the edges, **lead lines** (Knightsteel ramp 1) 1 px between the glass pieces, a 1-px lead frame round the edge. Glass pixels are fully opaque colours (Minecraft draws stained glass with its own translucency from the alpha channel: make the glass pixels **alpha 160**, the lead lines **alpha 255**. This is the **one exception** to the "no half-transparent pixels" rule, and only for this glass).

`sunglass_pane_top.png` (16×16): the pane's edge: a 2-px-wide strip in the middle (columns 7–8) of lead (Knightsteel ramp 1, alpha 255), the rest fully transparent.

## 6. Done when

- [ ] Six models exported as Java block models, every cube inside −16..32, rotations only on one axis and only in 22.5° steps
- [ ] Sun shrine has both textures (clean and cursed) on the same layout; kneeling step reads clearly
- [ ] Candelabrum flames use the candle flame ramp; it reads as tall and thin
- [ ] Effigy halves line up as one tomb when placed side by side (test in Blockbench by placing the foot model 16 px south of the head)
- [ ] Bell crack and chip visible from the floor
- [ ] Sunglass: alpha 160 glass, alpha 255 lead (the only half-transparent pixels allowed)
- [ ] Files named and placed as in §4; concepts saved; art guide §8 checklist ticked

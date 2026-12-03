# Spec: Sunforged weapons and the paladin's shield (T5)

> Asset #57. The T5 weapon line to match the Sunforged armor: **white-gold steel with skyglass**, sun rays on every guard. Icons, 4 bow frames, a shield texture, and two 3D held models (the longsword and the spear), like Specs 12 and 48.
> Read the Art guide first. Use the Pack 3 fix list's Display numbers for upright held models, and the shield UV guide at the end of this pack.

## 1. What it is

| # | Item ID | Family | In hand | Better Combat preset (coder confirms) |
|---|---|---|---|---|
| 1 | `sunforged_longsword` | Longsword (two hands) | **3D model** | `bettercombat:claymore` |
| 2 | `sunforged_spear` | Spear | **3D model** | `bettercombat:spear` |
| 3 | `sunforged_mace` | Sun mace | Flat icon | `bettercombat:mace` |
| 4 | `sunforged_sabre` | One-handed sabre | Flat icon | `bettercombat:sword` |
| 5 | `sunforged_bow` | Recurve bow | Flat icon, 4 frames | (vanilla bow) |
| 6 | `sunforged_shield` | Round paladin's shield | Shield texture (64×64) | (vanilla shield) |

## 2. The family look

1. **Blades and heads** in **bright steel** (Knightsteel ramps 3–5, Spec 8) with a **gold edge-line** along the spine, very bright: a ramp-5 line the full length of every blade.
2. **Guards, pommels, collars** in **Sunforged gold** with **ray patterns** (Spec 56's rule: short ramp-5 lines pointing outward every 2 px).
3. **The T5 family mark:** a **skyglass gem** (2×1 on icons, with its sparkle) set in every guard, pommel or head.
4. **Grips** in white leather (linen ramps 3–4) wrapped with gold wire.
5. Shapes are **elegant and symmetrical**: guards shaped like a **sunrise** (a half disc with rays), pommels round like a sun.

**Don't:** wings, halos, glow textures, flames, dragons, skulls.

## 3. Concept prompt

> Weapon concept sheet of holy paladin weapons, six items on a plain light background: a two-handed longsword with a bright steel blade with a gold line down the spine, a gold guard shaped like a rising sun with rays and a pale sky-cyan crystal in the middle, a round gold sun pommel, a white leather grip wrapped in gold wire; a spear with a long leaf-shaped steel head and a gold sun collar with a cyan crystal; a mace with a round gold head shaped like a sun with flanges as rays; a slim curved sabre with a gold sun guard; an elegant white and gold recurve bow with cyan crystals at the tips; a round white shield with a gold sunburst and a cyan crystal boss. Radiant, noble, bright storybook fantasy style, flat readable shapes, pixel-art friendly. No wings, no halos, no glow effects, no flames, no skulls, no dragons, no text.

Save picks in `art/concepts/sunforged_weapons/`.

## 4. Files to make

`assets/` = `custom-mod/src/main/resources/assets/crownfall/`

| File | Size | Folder |
|---|---|---|
| `sunforged_longsword.png`, `sunforged_spear.png`, `sunforged_mace.png`, `sunforged_sabre.png` | 16×16 | `assets/textures/item/` |
| `sunforged_bow.png`, `..._pulling_0.png`, `..._pulling_1.png`, `..._pulling_2.png` | 16×16 | `assets/textures/item/` |
| `sunforged_shield.png` | 64×64 | `assets/textures/entity/` |
| `sunforged_shield_icon.png` (for the review sheet only) | 16×16 | `art/concepts/sunforged_weapons/` |
| `sunforged_longsword_held.json` + `.png`, `sunforged_spear_held.json` + `.png` | model + texture | `assets/models/item/`, `assets/textures/item/` |
| `.bbmodel` for both held models and the shield preview | | `art/blockbench/` |

## 5. The 16×16 icons

Diagonal from bottom-left (grip) to top-right, 1-px ramp-1 outline of each material, lit from the top-left, transparent background.

| Icon | Layout | Must read as |
|---|---|---|
| **Longsword** | Round sun pommel 2×2 at (1,13)–(2,14), a **3-px grip** (white with gold wire), a **sunrise guard** 7 px across the diagonal around (5,10) with 3 tiny rays and the skyglass gem in the middle, the blade 2 px wide to (14,1) with the gold spine line and a ramp-5 edge | The brightest longsword yet |
| **Spear** | Shaft from (1,15) to (10,6), white wood (holy stone ramps 3–4) with gold bands; a **gold collar** with the gem; a long **leaf-shaped head** 3 px wide to (15,0) | Long and noble |
| **Mace** | Grip from (2,13) to (7,8) with a round pommel; a **round gold head** 5×5 with **8 short flanges** like sun rays, the gem in the centre | A sun on a stick, in a good way |
| **Sabre** | Pommel at (3,12), a 2-px grip, a gold **sun guard** (a small half disc), a **gently curved** blade 2 px wide to (13,2) | Light and fast |
| **Bow** | A **recurve** bow (the tips curl outward) from (2,1) to (14,13), white limbs with **gold ray** patterns, a **skyglass gem** at each tip and at the grip; string on the right | Elegant |
| **Shield icon** | Round 12×12: white field, a gold **sunburst** (rays to the rim), the gem as the boss, a gold rim | For the review sheet |

### Bow frames

Same as the earlier bows: `standby`, `pulling_0` (string back 1 px, arrow at the grip), `pulling_1` (2 px), `pulling_2` (3 px, limbs bent 1 px more). Arrow: white shaft, gold head, white fletching. Identical in all four except the string, arrow and bend.

## 6. The shield (`sunforged_shield.png`, 64×64)

Same fixed layout as the Knightsteel shield (Spec 12 §7): use the shield UV guide at the end of this pack.

| Area | Paint |
|---|---|
| **Front** x 1–12, y 1–22 | A **round paladin's shield** faked on the rectangle: a white field (holy stone 4–5) in a circle as big as fits (12 wide), the corners outside the circle painted **dark blue** (heraldic blue ramp 1) as shadow, like the Knightsteel kite point. A gold **sunburst**: 12 rays from the centre to the rim, the **skyglass boss** (3×3) in the centre, a gold rim with rays. The tall shape means the circle sits in the middle (y 6–17) and the top and bottom are a gold **cross-strap** running through it vertically. |
| **Back** x 14–25, y 1–22 | White leather padding with two gold-buckled straps. |
| **Edges** | Gold. |
| **Handle** x 26–41, y 0–11 | White leather with gold wire. |

Make the preview model as in Spec 12 (`sunforged_shield_preview.bbmodel`).

## 7. The two 3D held models

Java Block/Item models, upright along Y, centred on X = 8, Z = 8, inside −16..32.

### 7.1 Longsword (32 px)

| Cube | Size (W×H×D) | From → To | Notes |
|---|---|---|---|
| pommel | 2×2×2 | 7, 0, 7 → 9, 2, 9 | Gold sun, inflate 0.25 |
| grip | 2×7×2 | 7, 2, 7 → 9, 9, 9 | White leather, gold wire |
| guard | 10×1×2 | 3, 9, 7 → 13, 10, 9 | Gold |
| sunrise | 4×2×1 | 6, 10, 6.5 → 10, 12, 7.5 | The half-sun on the guard's front, rays painted, the gem in it |
| blade | 2×20×1 | 7, 10, 7.5 → 9, 30, 8.5 | Bright steel, the gold spine line, ramp-5 edges |
| tip | 1×2×1 | 7.5, 30, 7.5 → 8.5, 32, 8.5 | |

Grip point: y = 5.

### 7.2 Spear (44 px)

| Cube | Size (W×H×D) | From → To | Notes |
|---|---|---|---|
| butt_cap | 2×2×2 | 7, −12, 7 → 9, −10, 9 | Gold sun cap |
| shaft | 2×30×2 | 7, −10, 7 → 9, 20, 9 | White wood, gold bands at y 0, 6, 12 |
| collar | 3×2×3 | 6.5, 20, 6.5 → 9.5, 22, 9.5 | Gold, the gem on the front |
| rays | 6×1×1 | 5, 22, 7.5 → 11, 23, 8.5 | Small gold rays either side |
| head | 3×8×1 | 6.5, 23, 7.5 → 9.5, 31, 8.5 | Leaf blade |
| tip | 1×1×1 | 7.5, 31, 7.5 → 8.5, 32, 8.5 | |

Grip point: y = 3. Use the **Pack 3 fix list's Display numbers** for both.

## 8. Done when

- [ ] Six items read as one family: bright steel, gold with rays, a skyglass gem on each
- [ ] Laid out under the T1–T4 rows, each tier reads at a glance (review sheet with all five rows)
- [ ] Bow: 4 frames identical except the string, arrow and bend; the shield checked on the preview model
- [ ] Both held models upright, inside −16..32, with the corrected Display numbers (screenshots)
- [ ] Every colour from the ramps; no half-transparent pixels; files named and placed as in §4; art guide §8 checklist ticked

# Spec: Crownsteel weapons and the Crownbearer's shield (T7)

> Asset #87. The T7 weapon line to match the Crownsteel armor (Spec 86): **royal purple steel with gold filigree and the five shard gems**. Icons, 4 bow frames, a shield texture, and one 3D held model (the longsword).
> Read the Art guide first. Use the Pack 3 fix list's Display numbers for the held model, and the shield UV guide at the end of this pack. **Glow is allowed** on the held model's gems only.

## 1. What it is

| # | Item ID | Family | In hand | Better Combat preset (coder confirms) |
|---|---|---|---|---|
| 1 | `crownsteel_longsword` | Longsword (two hands) | **3D model** | `bettercombat:claymore` |
| 2 | `crownsteel_rapier` | Rapier | Flat icon | `bettercombat:rapier` |
| 3 | `crownsteel_mace` | Flanged mace | Flat icon | `bettercombat:mace` |
| 4 | `crownsteel_spear` | Spear | Flat icon | `bettercombat:spear` |
| 5 | `crownsteel_bow` | Longbow | Flat icon, 4 frames | (vanilla bow) |
| 6 | `crownsteel_shield` | Heater shield | Shield texture (64×64) | (vanilla shield) |

## 2. The family look

1. **Blades and heads** in **royal purple** steel (ramps 3–5), a **gold edge** (crown gold 5) the full length.
2. **Guards, pommels, collars** in **crown gold** with **filigree** curls (Spec 86's rule).
3. **The T7 family mark:** the **five shard gems** in a row (wood, fire, water, stone, sky: 1 px each on icons) on every guard, collar or grip.
4. **Grips** in purple leather (royal purple 1–2) with gold wire.
5. Shapes **classic and noble**: straight blades, crown-shaped guards (a bar with small points).

**Don't:** skulls, wings, halos, black-violet, dragons.

## 3. Concept prompt

> Weapon concept sheet of regal royal weapons, six items on a plain light background: a two-handed longsword with a royal purple blade with a gold edge, a gold crown-shaped guard with five small gems in a row (green, orange, sea-green, grey, sky blue), gold filigree, a purple leather grip with gold wire; a slim rapier with a gold swept hilt; a flanged mace with a gold head; a spear with a purple leaf blade and a gold collar; an elegant purple longbow with gold tips; a heater shield of royal purple with a gold crown set with five gems and gold filigree. Kingly, proud, bright storybook fantasy style, flat readable shapes, pixel-art friendly. No skulls, no wings, no halos, no dragons, no text.

Save picks in `art/concepts/crownsteel_weapons/`.

## 4. Files to make

| File | Size | Folder |
|---|---|---|
| `crownsteel_longsword.png`, `crownsteel_rapier.png`, `crownsteel_mace.png`, `crownsteel_spear.png` | 16×16 | `assets/textures/item/` |
| `crownsteel_bow.png`, `..._pulling_0.png`, `..._pulling_1.png`, `..._pulling_2.png` | 16×16 | `assets/textures/item/` |
| `crownsteel_shield.png` | 64×64 | `assets/textures/entity/` |
| `crownsteel_shield_icon.png` (review sheet only) | 16×16 | `art/concepts/crownsteel_weapons/` |
| `crownsteel_longsword_held.json` + `.png` + `_glow.png` | model + textures | `assets/models/item/`, `assets/textures/item/` |
| `.bbmodel` for the held model and the shield preview | | `art/blockbench/` |

## 5. The 16×16 icons

Diagonal from bottom-left (grip) to top-right, 1-px ramp-1 outline, lit from the top-left, transparent background.

| Icon | Layout | Must read as |
|---|---|---|
| **Longsword** | A round gold pommel at (1,14), a **3-px grip**, a **crown guard** 7 px across the diagonal around (5,10) with the 5 gem pixels along it, the blade 2 px wide to (14,1) with the gold edge and a filigree curl near the guard | A king's sword |
| **Rapier** | A **swept hilt** (a gold curl round the hand) at (3,12), a **1-px blade** to (14,1) with a gold edge pixel line | Light and elegant |
| **Mace** | Grip from (2,13) to (7,8), a **flanged gold head** 5×5 (flanges like crown points), the gems in its middle | Heavy and royal |
| **Spear** | Shaft from (1,15) to (10,6), purple with gold bands; a **gold collar** with the gems; a **purple leaf blade** 3 px wide to (15,0) | Long and proud |
| **Bow** | A tall **longbow** from (2,1) to (14,13), purple limbs with gold filigree, gold tips, the gems at the grip; string on the right | Royal |
| **Shield icon** | A heater shield 11×13: purple field, a gold **crown** with five gems, filigree, a gold rim | For the review sheet |

### Bow frames

`standby`, `pulling_0` (string back 1 px, arrow at the grip), `pulling_1` (2 px), `pulling_2` (3 px, limbs bent 1 px more). Arrow: purple shaft, gold head, white fletching. Identical in all four except the string, arrow and bend.

## 6. The shield (`crownsteel_shield.png`, 64×64)

Same fixed layout as the Knightsteel shield (Spec 12 §7): use the shield UV guide at the end of this pack.

| Area | Paint |
|---|---|
| **Front** x 1–12, y 1–22 | A **heater shield** (straight top, curving to a point at the bottom; the corners outside painted royal purple 1 as shadow). Royal purple field, a gold **crown** in the upper middle (y 6–10) with the **five gems**, **filigree** curling down from it, a gold rim. |
| **Back** x 14–25, y 1–22 | Purple leather padding, two gold-buckled straps. |
| **Edges** | Crown gold. |
| **Handle** x 26–41, y 0–11 | Purple leather with gold wire. |

Make the preview model as in Spec 12 (`crownsteel_shield_preview.bbmodel`).

## 7. The 3D held model: Longsword (32 px)

Java Block/Item model, upright along Y, centred on X = 8, Z = 8, inside −16..32.

| Cube | Size (W×H×D) | From → To | Notes |
|---|---|---|---|
| pommel | 2×2×2 | 7, 0, 7 → 9, 2, 9 | Gold, inflate 0.25 |
| grip | 2×7×2 | 7, 2, 7 → 9, 9, 9 | Purple leather, gold wire |
| guard | 10×1×2 | 3, 9, 7 → 13, 10, 9 | Gold bar |
| crown | 6×2×1 | 5, 10, 6.5 → 11, 12, 7.5 | The crown points on the guard's front, the five gems painted |
| blade | 2×20×1 | 7, 10, 7.5 → 9, 30, 8.5 | Purple steel, gold edges, filigree near the guard |
| tip | 1×2×1 | 7.5, 30, 7.5 → 8.5, 32, 8.5 | |

**Glow** (`crownsteel_longsword_held_glow.png`): the five gems only. Grip point: y = 5. Use the **Pack 3 fix list's Display numbers**.

## 8. Done when

- [ ] Six items read as one family: purple steel, gold filigree, five gems in the same order
- [ ] Under the T1–T6 rows, each tier reads at a glance (review sheet with all seven rows)
- [ ] Bow: 4 frames identical except the string, arrow and bend; the shield checked on the preview model
- [ ] The held model upright, inside −16..32, with the corrected Display numbers; glow only on the gems
- [ ] Every colour from the ramps; no half-transparent pixels; files named and placed as in §4; art guide §8 checklist ticked

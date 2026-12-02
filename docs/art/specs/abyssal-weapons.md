# Spec: Abyssal Iron weapons and the Warlord's shield (T6)

> Asset #78. The T6 weapon line to match the Abyssal Iron armor: **dark layered iron with teal light leaking from the seams**, long stern shapes. Icons, 6 crossbow frames, a shield texture, and two 3D held models (the greatsword and the poleaxe), like Specs 48 and 57.
> Read the Art guide first. Use the Pack 3 fix list's Display numbers for upright held models, and the shield UV guide at the end of this pack. **Glow textures are allowed** on the two held models (T6).

## 1. What it is

| # | Item ID | Family | In hand | Better Combat preset (coder confirms) |
|---|---|---|---|---|
| 1 | `abyssal_greatsword` | Greatsword (two hands) | **3D model** | `bettercombat:claymore` |
| 2 | `abyssal_poleaxe` | Poleaxe (an axe blade, a hammer back and a spike on a long haft) | **3D model** | `bettercombat:halberd` |
| 3 | `abyssal_waraxe` | One-handed axe | Flat icon | `bettercombat:axe` |
| 4 | `abyssal_dagger` | Long dagger | Flat icon | `bettercombat:dagger` |
| 5 | `abyssal_crossbow` | Heavy crossbow | Flat icon, 6 frames | (vanilla crossbow) |
| 6 | `abyssal_shield` | Tall heater shield | Shield texture (64×64) | (vanilla shield) |

## 2. The family look

1. **Blades and heads** in **abyssal iron** ramps 2–5, **layered**: a blade is drawn as a dark core (ramps 2–3) with a **bright edge** (ramp 5), and a **1-px teal seam** (crypt teal 3–4) between the core and the edge, the whole length.
2. **Guards, collars, pommels** are **stepped** (2–3 overlapping plates, like the armor's pauldrons), never round.
3. **The T6 family mark:** a **round teal stone** (2×2 on icons, crypt teal 3–5 with a ramp-5 pixel top-left) in every guard, collar or pommel.
4. **Grips** in abyssal cloth (Spec 77) wrapped with dark leather.
5. Shapes are **long and stern**: straight lines, sharp angles, no curls.

**Don't:** skulls, bones, spikes for decoration (a poleaxe's spike is fine), wings, horns, flames, dragons. **Glow** only on the held models, and only the seams and stones.

## 3. Concept prompt

> Weapon concept sheet of heavy dark knight's weapons from the deep, six items on a plain light background: a two-handed greatsword with a long dark blue-grey iron blade with a bright edge and a thin cold teal glowing seam between the dark core and the edge, a stepped layered guard with a round glowing teal stone in the middle, a stepped pommel, a dark teal cloth-wrapped grip; a poleaxe on a long dark haft with a broad axe blade, a square hammer back and a top spike, the same teal seam and a teal stone in its collar; a one-handed war axe; a long dagger; a heavy crossbow with a dark layered iron bow and a teal stone; a tall heater shield of dark iron in overlapping bands with teal light along each band's edge and a round teal stone boss. Stern, heavy, deep, eerie but colourful, bright storybook fantasy style, flat readable shapes, pixel-art friendly. No skulls, no bones, no horns, no wings, no flames, no runes, no dragons, no text.

Save picks in `art/concepts/abyssal_weapons/`.

## 4. Files to make

`assets/` = `custom-mod/src/main/resources/assets/crownfall/`

| File | Size | Folder |
|---|---|---|
| `abyssal_greatsword.png`, `abyssal_poleaxe.png`, `abyssal_waraxe.png`, `abyssal_dagger.png` | 16×16 | `assets/textures/item/` |
| `abyssal_crossbow_standby.png`, `..._pulling_0.png`, `..._pulling_1.png`, `..._pulling_2.png`, `..._arrow.png`, `..._firework.png` | 16×16 | `assets/textures/item/` |
| `abyssal_shield.png` | 64×64 | `assets/textures/entity/` |
| `abyssal_shield_icon.png` (for the review sheet only) | 16×16 | `art/concepts/abyssal_weapons/` |
| `abyssal_greatsword_held.json` + `.png` + `_glow.png`, `abyssal_poleaxe_held.json` + `.png` + `_glow.png` | model + textures | `assets/models/item/`, `assets/textures/item/` |
| `.bbmodel` for both held models and the shield preview | | `art/blockbench/` |

## 5. The 16×16 icons

Diagonal from bottom-left (grip) to top-right, 1-px ramp-1 outline of each material, lit from the top-left, transparent background.

| Icon | Layout | Must read as |
|---|---|---|
| **Greatsword** | A stepped pommel 2×2 at (0,14)–(1,15) with the teal stone, a **4-px grip**, a **stepped guard** 7 px across the diagonal around (5,10), the blade **3 px wide** to (15,0): dark core, teal seam, bright edge | Long, heavy, dark |
| **Poleaxe** | The haft from (1,15) to (10,6), dark with leather wraps; a **stepped collar** with the teal stone; at the top a **broad axe blade** (5 px) to the right, a **square hammer back** (2×2) to the left, a spike to (15,0) | A knight's poleaxe |
| **War axe** | Haft from (3,14) to (10,7), a **broad bearded blade** 6 px tall on the right at the top, the teal seam along its edge, the stone in the socket | Heavy one-hander |
| **Dagger** | Small: a stepped pommel at (4,12), a 2-px grip, a small stepped guard, a straight **2-px blade** to (12,3) with the seam | Long and sharp |
| **Shield icon** | A **heater shield** 11×13: dark iron in 3 overlapping bands with teal edges, the round teal stone boss, a squire steel 4 rim | For the review sheet |

### Crossbow frames

Like the Emberforged crossbow (Spec 48): an **abyssal iron stock** in bands with a dark leather grip, a **layered iron bow** (2 px thick) with the teal seam along it and a **teal stone** where the bow meets the stock, the string hollow steel 3. Frames `standby`, `pulling_0` (1 px back), `pulling_1` (2 px), `pulling_2` (3 px, the bow bent 1 px more), `arrow` (a heavy bolt: dark shaft, square iron head with a teal seam, abyssal cloth fletching), `firework`. Identical in all six except the string, the bend and the load.

## 6. The shield (`abyssal_shield.png`, 64×64)

Same fixed layout as the Knightsteel shield (Spec 12 §7): use the shield UV guide at the end of this pack.

| Area | Paint |
|---|---|
| **Front** x 1–12, y 1–22 | A **tall heater shield**: straight top, sides curving to a point at the bottom (the corners outside the shape painted **abyssal cloth ramp 1** as shadow, like the Knightsteel kite point). Dark iron in **4 overlapping horizontal bands**, each band's bottom edge with the teal underlight; a **round teal stone** boss (3×3) in the middle (y 9–11); a 1-px squire steel 4 rim with rivets every 3 px. |
| **Back** x 14–25, y 1–22 | Abyssal cloth padding with two dark leather straps, iron buckles. |
| **Edges** | Abyssal iron 3. |
| **Handle** x 26–41, y 0–11 | Dark leather wrapped with abyssal cloth. |

Make the preview model as in Spec 12 (`abyssal_shield_preview.bbmodel`).

## 7. The two 3D held models

Java Block/Item models, upright along Y, centred on X = 8, Z = 8, inside −16..32.

### 7.1 Greatsword (36 px)

| Cube | Size (W×H×D) | From → To | Notes |
|---|---|---|---|
| pommel | 3×2×3 | 6.5, −4, 6.5 → 9.5, −2, 9.5 | Stepped (paint), the teal stone on the front |
| grip | 2×9×2 | 7, −2, 7 → 9, 7, 9 | Abyssal cloth, leather wraps |
| guard_low | 10×1×2 | 3, 7, 7 → 13, 8, 9 | The lower guard plate |
| guard_high | 6×1×2 | 5, 8, 7 → 11, 9, 9 | The stepped upper plate, the teal stone (2×2 painted) in the middle |
| blade | 3×22×1 | 6.5, 9, 7.5 → 9.5, 31, 8.5 | Dark core, teal seams, bright edges |
| tip | 1×1×1 | 7.5, 31, 7.5 → 8.5, 32, 8.5 | |

**Glow** (`abyssal_greatsword_held_glow.png`): the two teal seams on the blade and the stones. Grip point: y = 2.

### 7.2 Poleaxe (44 px)

| Cube | Size (W×H×D) | From → To | Notes |
|---|---|---|---|
| butt | 2×2×2 | 7, −12, 7 → 9, −10, 9 | Iron cap |
| haft | 2×34×2 | 7, −10, 7 → 9, 24, 9 | Dark wood (deep stone 2–3), leather wraps at y −2..6 |
| collar | 3×2×3 | 6.5, 20, 6.5 → 9.5, 22, 9.5 | Stepped, the teal stone on the front |
| axe_blade | 5×7×1 | 9, 21, 7.5 → 14, 28, 8.5 | Broad, to the right: dark core, teal seam, bright edge on the outer side |
| hammer | 3×3×3 | 4, 23, 6.5 → 7, 26, 9.5 | Square hammer back to the left |
| spike | 1×8×1 | 7.5, 24, 7.5 → 8.5, 32, 8.5 | Top spike, teal seam up the middle |

**Glow** (`abyssal_poleaxe_held_glow.png`): the teal seams on the blade and spike, the stone. Grip point: y = 3. Use the **Pack 3 fix list's Display numbers** for both models.

## 8. Done when

- [ ] Six items read as one family: dark layered iron, a teal seam on every edge, a round teal stone on each, stepped guards and collars
- [ ] Laid out under the T1–T5 rows, each tier reads at a glance (review sheet with all six rows)
- [ ] Crossbow: 6 frames, identical except the string, bend and load; the shield checked on the preview model
- [ ] Both held models upright, inside −16..32, with the corrected Display numbers; glow only on the seams and stones (screenshots)
- [ ] Every colour from the ramps; no half-transparent pixels; files named and placed as in §4; art guide §8 checklist ticked

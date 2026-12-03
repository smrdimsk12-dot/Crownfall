# Spec: Emberforged weapons, the dwarven shield and Forgefather's Hammer (T4)

> Asset #48. The T4 weapon line to match the Emberforged armor: **dark steel heads with glowing seams on bronze-bound hafts**, square dwarven shapes. Icons, 6 crossbow frames, a shield texture, and two 3D held models (the warhammer and the named **Forgefather's Hammer**), like Specs 12, 28 and 29.
> Read the Art guide first. Use the Pack 3 fix list's Display numbers for upright held models, and the shield UV guide at the end of this pack.

## 1. What it is

| # | Item ID | Family | In hand | Better Combat preset (coder confirms) |
|---|---|---|---|---|
| 1 | `emberforged_longsword` | Longsword (two hands) | Flat icon | `bettercombat:claymore` |
| 2 | `emberforged_warhammer` | Warhammer (two hands) | **3D model** | `bettercombat:hammer` |
| 3 | `emberforged_greataxe` | Double-bladed greataxe | Flat icon | `bettercombat:double_axe` |
| 4 | `emberforged_mace` | Flanged mace | Flat icon | `bettercombat:mace` |
| 5 | `emberforged_crossbow` | Heavy crossbow | Flat icon, 6 frames | (vanilla crossbow) |
| 6 | `emberforged_shield` | Square dwarven shield | Shield texture (64×64) | (vanilla shield) |
| 7 | `forgefathers_hammer` | **Named unique** (drops from Forgefather) | **3D model** | `bettercombat:hammer` |

## 2. The family look

1. **Heads and blades in Emberforged steel** (Spec 47's ramp), dark and matt, with **glowing seams**: the line where the edge was welded on is a 1-px ember line (ramp 3–4). The cutting edge itself one ramp lighter (steel ramp 4).
2. **Hafts and grips** in basalt-dark wood (frame wood ramps 1–3) bound with **bronze bands**.
3. **The T4 family mark:** a **bronze clan knot** (the square knot from Spec 42, 3×3 on icons) on every weapon: on the guard, the head's side, or the shield's boss.
4. Shapes are **square and heavy**: square guards, square pommels, flat faces, stepped edges. No curves except where an axe edge needs one.

**Don't:** flames painted on the blades, horns, skulls, gold, gems, runes.

## 3. Concept prompt

> Weapon concept sheet of heavy dwarven weapons forged in fire, seven items on a plain light background: a two-handed longsword with a dark matt steel blade, a glowing orange weld line down the blade, a square bronze guard and square pommel; a big warhammer with a square dark steel head and a long bronze-banded haft; a double-bladed greataxe; a flanged mace; a heavy crossbow with a dark steel bow and bronze-bound stock; a square dwarven shield with a bronze rim and a square knot emblem; and a giant ornate forge hammer with a bronze head engraved with a square interlaced knot and glowing orange striking faces. Square, heavy, crafted, bright storybook fantasy style, flat readable shapes, pixel-art friendly. No flames painted on blades, no horns, no skulls, no gold, no gems, no runes, no dragons, no text.

Save picks in `art/concepts/emberforged_weapons/`.

## 4. Files to make

`assets/` = `custom-mod/src/main/resources/assets/crownfall/`

| File | Size | Folder |
|---|---|---|
| `emberforged_longsword.png`, `emberforged_warhammer.png`, `emberforged_greataxe.png`, `emberforged_mace.png`, `forgefathers_hammer.png` | 16×16 | `assets/textures/item/` |
| `emberforged_shield_icon.png` (for the review sheet only) | 16×16 | `art/concepts/emberforged_weapons/` |
| `emberforged_crossbow_standby.png`, `..._pulling_0.png`, `..._pulling_1.png`, `..._pulling_2.png`, `..._arrow.png`, `..._firework.png` | 16×16 | `assets/textures/item/` |
| `emberforged_shield.png` | 64×64 | `assets/textures/entity/` |
| `emberforged_warhammer_held.json` + `.png`, `forgefathers_hammer_held.json` + `.png` | model + texture | `assets/models/item/`, `assets/textures/item/` |
| `.bbmodel` for both held models and the shield preview | | `art/blockbench/` |

## 5. The 16×16 icons

Diagonal from bottom-left (grip) to top-right, 1-px ramp-1 outline of each material, lit from the top-left, transparent background.

| Icon | Layout | Must read as |
|---|---|---|
| **Longsword** | Square pommel 2×2 at (1,13)–(2,14), a **3-px grip** with bronze bands, a **square guard** 6 px across the diagonal at (5,10) with the knot in its middle, a **straight blade** 2 px wide to the tip at (14,1), the **glowing weld line** down its middle | Heavier and darker than every longsword before it |
| **Warhammer** | Haft from (2,13) to (10,5), bronze bands every 3 px; a **square head** 5×5 at the top-right, one flat face and one **stepped spike**, the knot on its side, glowing seams where the faces meet | A hammer you could build a castle with |
| **Greataxe** | Haft from (2,13) to (11,4); **two blades** either side of the top, each 4×6, edges facing out, a glowing weld line on each, a square spike on top | Double, heavy, symmetrical |
| **Mace** | Grip from (2,13) to (7,8), a square pommel; a head 5×5 of **6 flanges** (square fins), glowing seams between the flanges | A dwarven mace, not a spiked ball |
| **Forgefather's Hammer** | Like the warhammer but **bigger** (the head 6×7), **bronze**, with the **clan knot** large on the face (3×3 → 4×4 if it fits), the **striking faces glowing** (ember 4–5 on the two end columns), a chain wrapped on the haft | Unmistakably his: the boss's hammer in your hands |
| **Shield icon** | Square 11×12 centred: dark steel field, bronze rim, the knot in the centre, a glowing seam across the middle | For the review sheet |

### Crossbow frames

Like the Knightsteel crossbow (Spec 12): a **basalt-dark stock** with bronze bands, a **dark steel bow** (thicker: 2 px) with glowing weld points at the ends, the string iron. Frames `standby`, `pulling_0` (1 px back), `pulling_1` (2 px), `pulling_2` (3 px, the bow bent 1 px more), `arrow` (a heavy bolt: wood shaft, square dark steel head, bronze fletching), `firework`. Identical in all six except the string, the bend and the load.

## 6. The shield (`emberforged_shield.png`, 64×64)

Same fixed layout as the Knightsteel shield (Spec 12 §7): use the shield UV guide at the end of this pack.

| Area | Paint |
|---|---|
| **Front** x 1–12, y 1–22 | A **square dwarven shield** (no kite point: the shape is the whole rectangle). Dark steel field in **3 horizontal bands** with glowing seams; a **bronze boss** in the middle (4×4, square) with the clan knot; a 1-px **bronze rim** with rivets every 3 px. |
| **Back** x 14–25, y 1–22 | Dark steel with two **leather straps** across and a bronze plate between them. |
| **Edges** | Bronze rim. |
| **Handle** x 26–41, y 0–11 | Leather wrap, bronze rivets. |

Make the preview model as in Spec 12 (`emberforged_shield_preview.bbmodel`).

## 7. The two 3D held models

Java Block/Item models, upright along Y, centred on X = 8, Z = 8, inside −16..32.

### 7.1 Warhammer (36 px)

| Cube | Size (W×H×D) | From → To | Notes |
|---|---|---|---|
| pommel | 2×2×2 | 7, −4, 7 → 9, −2, 9 | Square bronze cap |
| haft | 2×28×2 | 7, −2, 7 → 9, 26, 9 | Dark wood, bronze bands every 6 px, a leather grip at y 0–8 |
| collar | 3×2×3 | 6.5, 24, 6.5 → 9.5, 26, 9.5 | Bronze |
| head | 6×6×4 | 5, 26, 6 → 11, 32, 10 | Dark steel, glowing seams on the edges, the knot on both big faces |
| face | 1×4×4 | 11, 27, 6 → 12, 31, 10 | The flat striking face (worn bright) |
| spike | 3×2×2 | 2, 28, 7 → 5, 30, 9 | The back spike, stepped (paint the step) |

Grip point: y = 3.

### 7.2 Forgefather's Hammer (40 px, the head 14 wide)

| Cube | Size (W×H×D) | From → To | Notes |
|---|---|---|---|
| pommel | 3×3×3 | 6.5, −8, 6.5 → 9.5, −5, 9.5 | Bronze, a ring for a chain |
| haft | 2×30×2 | 7, −5, 7 → 9, 25, 9 | Basalt-dark, bronze bands, **a chain wrapped** round it (paint) at y 10–16 |
| collar | 4×2×4 | 6, 23, 6 → 10, 25, 10 | Bronze |
| head | 14×7×6 | 1, 25, 5 → 15, 32, 11 | Bronze, the **big clan knot** on both big faces (6×6) |
| face_r | 1×5×5 | 15, 26, 5.5 → 16, 31, 10.5 | Striking face: glowing ember (paint ember 3–5) |
| face_l | 1×5×5 | 0, 26, 5.5 → 1, 31, 10.5 | Striking face: glowing |

Grip point: y = 2. Use the **Pack 3 fix list's Display numbers** for both models.

## 8. Done when

- [ ] Seven items read as one family: dark matt steel, glowing weld seams, bronze bands, a knot on each
- [ ] Laid out under the T1, T2 and T3 rows, each tier reads at a glance (review sheet with all four rows)
- [ ] Crossbow: 6 frames, identical except the string, bend and load; the shield checked on the preview model
- [ ] Forgefather's Hammer recognisable as the boss's hammer (lay it next to a screenshot of him)
- [ ] Both held models upright, inside −16..32, with the corrected Display numbers (screenshots)
- [ ] Every colour from the ramps; no half-transparent pixels; files named and placed as in §4; art guide §8 checklist ticked

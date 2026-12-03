# Spec: Eternium weapons and the Legend's shield (T8)

> Asset #89. The last weapon line, matching the Eternium armor (Spec 88): **pale white-gold with a thin prismatic edge**. Icons, 4 crossbow frames, a shield texture, and one 3D held model (the greatsword).
> Read the Art guide first. Use the Pack 3 fix list's Display numbers for the held model, and the shield UV guide at the end of this pack. **Glow is allowed** on the held model's star only.

## 1. What it is

| # | Item ID | Family | In hand | Better Combat preset (coder confirms) |
|---|---|---|---|---|
| 1 | `eternium_greatsword` | Greatsword (two hands) | **3D model** | `bettercombat:claymore` |
| 2 | `eternium_sword` | One-hand sword | Flat icon | `bettercombat:sword` |
| 3 | `eternium_glaive` | Glaive | Flat icon | `bettercombat:glaive` |
| 4 | `eternium_hammer` | Warhammer | Flat icon | `bettercombat:hammer` |
| 5 | `eternium_crossbow` | Crossbow | Flat icon, 4 frames | (vanilla crossbow) |
| 6 | `eternium_shield` | Round shield | Shield texture (64×64) | (vanilla shield) |

## 2. The family look

1. **Blades and heads** in **white-gold** (ramps 3–5), smooth, almost no lines.
2. **Every outer edge** is the **prism** line: rose, peach, mint, sky, lilac, in order, 1 px each, then repeat (Spec 88's rule).
3. **The T8 family mark:** a small **eight-point star** (3×3 on icons, white-gold 5 with a prism centre pixel) on every guard, collar or head.
4. **Grips** in white linen (linen 4–5) with twilight-silver bands.
5. Shapes **simple and calm**: long clean lines, no spikes, no hooks.

**Don't:** skulls, wings, halos, dragons, bright saturated rainbows, heavy detail.

## 3. Concept prompt

> Weapon concept sheet of legendary calm weapons, six items on a plain light background: a long two-handed greatsword of pale moonlight white-gold with a thin pale rainbow edge (rose, peach, mint, sky blue, lilac), a simple straight guard with a small eight-pointed star in the middle, a white linen grip; a one-handed sword; a glaive with a long curved pale blade; a warhammer with a smooth square head and a star on each face; a slim pale crossbow; a round shield of white-gold with a large eight-pointed star and a thin pale rainbow rim. Peaceful, legendary, very clean shapes, bright storybook fantasy style, pixel-art friendly. No skulls, no wings, no halos, no dragons, no text.

Save picks in `art/concepts/eternium_weapons/`.

## 4. Files to make

| File | Size | Folder |
|---|---|---|
| `eternium_greatsword.png`, `eternium_sword.png`, `eternium_glaive.png`, `eternium_hammer.png` | 16×16 | `assets/textures/item/` |
| `eternium_crossbow_standby.png`, `..._pulling_0.png`, `..._pulling_1.png`, `..._pulling_2.png`, `eternium_crossbow_arrow.png` | 16×16 | `assets/textures/item/` |
| `eternium_shield.png` | 64×64 | `assets/textures/entity/` |
| `eternium_shield_icon.png` (review sheet only) | 16×16 | `art/concepts/eternium_weapons/` |
| `eternium_greatsword_held.json` + `.png` + `_glow.png` | model + textures | `assets/models/item/`, `assets/textures/item/` |
| `.bbmodel` for the held model and the shield preview | | `art/blockbench/` |

## 5. The 16×16 icons

Diagonal from bottom-left (grip) to top-right, 1-px outline in white-gold 1, lit from the top-left, transparent background. On icons the prism edge runs only along the **upper-right side** of a blade (the lit edge), so it stays readable.

| Icon | Layout | Must read as |
|---|---|---|
| **Greatsword** | Pommel at (1,14), a **4-px linen grip**, a straight guard 6 px across the diagonal at (5,10) with the star in the middle, a blade **3 px wide** to (15,0) with the prism edge | The last sword |
| **Sword** | Pommel at (3,12), a 2-px grip, a small guard with the star, a 2-px blade to (14,1), prism edge | Clean and light |
| **Glaive** | Shaft from (1,15) to (9,7) in linen with silver bands, a **curved blade** 4 px wide sweeping to (15,0), prism on its curved edge, the star at the collar | Long and graceful |
| **Hammer** | Grip from (2,13) to (8,7), a **smooth square head** 6×4 across the top, the star on its face, prism on the head's outline | Heavy but calm |
| **Crossbow** | Stock from (2,13) to (11,4), a **bow arm** 12 px across the top-right corner, white-gold with prism tips, the star on the stock | Royal and precise |
| **Shield icon** | A round shield 12×12: white-gold field, a large star, a prism rim | For the review sheet |

### Crossbow frames

`pulling_0` (string back 1 px), `pulling_1` (2 px), `pulling_2` (3 px, the arms bent 1 px more). `standby` has a straight string, `arrow` shows a loaded bolt (white-gold shaft, a mint head pixel). Identical in all five except the string, bolt and bend.

## 6. The shield (`eternium_shield.png`, 64×64)

Same fixed layout as the Knightsteel shield (Spec 12 §7): use the shield UV guide at the end of this pack.

| Area | Paint |
|---|---|
| **Front** x 1–12, y 1–22 | A **round shield** look: the corners outside the circle in white-gold 1 as shadow. White-gold field (ramps 3–5, a soft highlight top-left), a large **eight-point star** in the middle (7×7, white-gold 5, a rose centre pixel), the **prism rim** all the way round in order. |
| **Back** x 14–25, y 1–22 | Linen padding, two twilight-silver straps. |
| **Edges** | White-gold 4, one prism pixel every 4 px. |
| **Handle** x 26–41, y 0–11 | Linen with silver bands. |

Make the preview model as in Spec 12 (`eternium_shield_preview.bbmodel`).

## 7. The 3D held model: Greatsword (32 px)

Java Block/Item model, upright along Y, centred on X = 8, Z = 8, inside −16..32.

| Cube | Size (W×H×D) | From → To | Notes |
|---|---|---|---|
| pommel | 2×2×2 | 7, 0, 7 → 9, 2, 9 | White-gold, a sky pixel on each face |
| grip | 2×8×2 | 7, 2, 7 → 9, 10, 9 | Linen, silver bands |
| guard | 8×1×2 | 4, 10, 7 → 12, 11, 9 | White-gold, prism on the ends |
| star | 3×3×1 | 6.5, 10.5, 6.5 → 9.5, 13.5, 7.5 | The star on the guard's front, centre pixel mint |
| blade | 3×18×1 | 6.5, 11, 7.5 → 9.5, 29, 8.5 | White-gold, prism on both long edges |
| tip | 1×3×1 | 7.5, 29, 7.5 → 8.5, 32, 8.5 | Prism (lilac) tip |

**Glow** (`eternium_greatsword_held_glow.png`): the star only. Grip point: y = 6. Use the **Pack 3 fix list's Display numbers**.

## 8. Done when

- [ ] Six items read as one family: pale white-gold, the prism edge in the right order, the star
- [ ] Under the T1–T7 rows, each tier reads at a glance (review sheet with all eight rows); T8 is the calmest row
- [ ] Crossbow: 5 frames identical except the string, bolt and bend; the shield checked on the preview model
- [ ] The held model upright, inside −16..32, with the corrected Display numbers; glow only on the star
- [ ] Every colour from the ramps; no half-transparent pixels; files named and placed as in §4; art guide §8 checklist ticked

# Spec: Wildwood-Bound weapons (T3, 6 weapons)

> Asset #28. The T3 weapon line to match the Wildwood-Bound armor: **Twilight silver blades on living-wood hilts**, elven shapes. Icons, a 4-frame longbow, and two 3D held models (longsword and glaive), like Specs 4 and 12.
> Read the Art guide first. Use the Pack 3 fix list's Display numbers for upright held models.

## 1. What it is

| # | Item ID | Family | In hand | Better Combat preset (coder confirms) |
|---|---|---|---|---|
| 1 | `wildwood_longsword` | Longsword (two hands) | **3D model** | `bettercombat:claymore` |
| 2 | `wildwood_leafblade` | Leaf-bladed sword | Flat icon | `bettercombat:sword` |
| 3 | `wildwood_war_axe` | War axe | Flat icon | `bettercombat:axe` |
| 4 | `wildwood_glaive` | Glaive (a blade on a long pole) | **3D model** | `bettercombat:glaive` |
| 5 | `wildwood_fang` | Curved dagger | Flat icon | `bettercombat:dagger` |
| 6 | `wildwood_longbow` | Longbow | Flat icon, 4 frames | (vanilla bow) |

## 2. The family look

1. **Blades in Twilight silver** (Spec 20's ramp) with a ramp-5 edge and a **leaf-vein fuller** (a ramp-2 line down the middle that branches like a leaf's veins near the base).
2. **Living-wood hilts and hafts** (ancientwood bark ramps 3–5, polished) with **wood grain**.
3. **The T3 family mark:** a **small living leaf** (willow leaf ramp 3–5, 2 px) sprouting from the guard or the top of the grip on every weapon.
4. Guards shaped like **curling roots or branches**, pommels like **seed pods** (oval, bark with a silver band).
5. Shapes are **curved and elven**: blades taper like leaves, edges sweep.

**Don't:** thorns (that's the corruption), gold, gems, glowing runes.

## 3. Concept prompt

> Weapon concept sheet of elven weapons made of living wood and pale silver, six items on a plain light background: a two-handed longsword with a leaf-shaped silver blade, a guard of curling roots and a seed-pod pommel; a one-handed sword with a leaf-shaped blade; a war axe with a crescent silver head on a wooden haft; a glaive with a long curved silver blade on a tall wooden pole; a curved silver dagger like a fang; a tall elegant wooden longbow with leaf carvings. Each has a small living green leaf sprouting from the hilt. Silver blades with a leaf-vein pattern, polished wood with flowing grain. Natural and noble, bright storybook fantasy style, flat readable shapes, pixel-art friendly. No thorns, no gold, no gems, no runes, no dragons, no text.

Save picks in `art/concepts/wildwood_weapons/`.

## 4. Files to make

`assets/` = `custom-mod/src/main/resources/assets/crownfall/`

| File | Size | Folder |
|---|---|---|
| `wildwood_longsword.png`, `wildwood_leafblade.png`, `wildwood_war_axe.png`, `wildwood_glaive.png`, `wildwood_fang.png` | 16×16 | `assets/textures/item/` |
| `wildwood_longbow.png`, `..._pulling_0.png`, `..._pulling_1.png`, `..._pulling_2.png` | 16×16 | `assets/textures/item/` |
| `wildwood_longsword_held.json` + `.png`, `wildwood_glaive_held.json` + `.png` | model + texture | `assets/models/item/`, `assets/textures/item/` |
| `.bbmodel` for both held models | | `art/blockbench/` |

## 5. The 16×16 icons

Diagonal from bottom-left (grip) to top-right (tip), 1-px ramp-1 outline of each material, lit from the top-left, transparent background.

| Icon | Layout | Must read as |
|---|---|---|
| **Longsword** | Seed-pod pommel 2×2 at (1,13)–(2,14), **3-px grip** (wood), a **root guard** 6 px across the diagonal around (5,10) curling at both ends, a leaf sprouting from the guard's top-left, a **leaf-shaped blade** 2–3 px wide (widest a third of the way up) to the tip at (14,1) | Longer and more organic than the T2 longsword |
| **Leafblade** | Pommel at (2,12), grip 2 px, guard 4 px, a **leaf-shaped blade** 3 px at its widest, tapering to (13,2) | Like a big silver leaf |
| **War axe** | Haft from (2,13) to (11,4), wood with grain; a **crescent axe head** 5×6 at the top-right, silver, the edge facing down-right; a leaf on the haft below the head | A beautiful axe, not a woodcutter's |
| **Glaive** | Pole 1 px across the full diagonal from (0,15); a **long curved blade** 2 px wide, the last 5 px of the diagonal, curving slightly to the right; a silver collar and a leaf where the blade meets the pole | Long, with a sweeping blade |
| **Fang** | Small: seed pommel at (5,10), grip 2 px, a **curved blade** 1–2 px wide curving to (11,4) like a fang | Small and curved |
| **Longbow** | Taller than the shortbow: limbs from (2,1) to (14,13) with a gentle curve, **leaf carvings** (leaf pixels at both tips), the grip wrapped in vine; string on the right | An elegant long bow |

### Longbow frames

Same as Spec 4's shortbow: `standby`, `pulling_0` (string back 1 px, arrow at the grip), `pulling_1` (2 px), `pulling_2` (3 px, limbs bent 1 px more). Arrow: wooden shaft, **silver leaf-shaped head**, green fletching (willow leaf). The bow identical in all four except the string, arrow and bend.

## 6. The two 3D held models

Java Block/Item models, upright along Y, centred on X = 8, Z = 8.

### 6.1 Longsword (32 px)

| Cube | Size (W×H×D) | From → To | Notes |
|---|---|---|---|
| pommel | 2×3×2 | 7, 0, 7 → 9, 3, 9 | Seed pod, silver band painted |
| grip | 2×6×2 | 7, 3, 7 → 9, 9, 9 | Polished wood, vine wrap |
| guard_root_r | 4×1×2 | 3, 9, 7 → 7, 10, 9 | Root guard, cube rotated 22.5° on Z so it curls up |
| guard_root_l | 4×1×2 | 9, 9, 7 → 13, 10, 9 | Rotated −22.5° on Z |
| leaf | 2×2×0 | 8, 10, 6.5 → 10, 12, 6.5 | A flat plane: the living leaf on the guard's front |
| blade_lower | 2×10×1 | 7, 10, 7.5 → 9, 20, 8.5 | |
| blade_upper | 3×8×1 | 6.5, 20, 7.5 → 9.5, 28, 8.5 | Widest part (leaf shape) |
| tip | 1×4×1 | 7.5, 28, 7.5 → 8.5, 32, 8.5 | |

Grip point: y = 6.

### 6.2 Glaive (44 px)

| Cube | Size (W×H×D) | From → To | Notes |
|---|---|---|---|
| butt | 2×2×2 | 7, −12, 7 → 9, −10, 9 | Seed-pod end cap |
| pole | 2×32×2 | 7, −10, 7 → 9, 22, 9 | Wood with grain, vine-wrapped at y 0–6 |
| collar | 2×1×2 | 7, 22, 7 → 9, 23, 9 | Silver, inflate 0.25 |
| leaf | 2×2×0 | 9, 22, 8 → 11, 24, 8 | Living leaf |
| blade_base | 2×5×1 | 7, 23, 7.5 → 9, 28, 8.5 | |
| blade_mid | 3×4×1 | 7.5, 28, 7.5 → 10.5, 32, 8.5 | The blade curves to one side: rotated 22.5° on Z |

Grip point: y = 3. Use the **Pack 3 fix list's Display numbers** for both.

## 7. Done when

- [ ] Six weapons read as one family: silver leaf-vein blades, polished wood with grain, a living leaf on each
- [ ] Laid out under the T1 and T2 rows, each tier reads at a glance (review sheet with all three rows)
- [ ] Longbow: 4 frames, identical except the string, arrow and bend
- [ ] Longsword and glaive held models upright, inside −16..32, with the corrected Display numbers (screenshots included)
- [ ] Every colour from the ramps; no half-transparent pixels; files named and placed as in §4; art guide §8 checklist ticked

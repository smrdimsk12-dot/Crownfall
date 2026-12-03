# Spec: Knightsteel weapons and the Knight's shield (T2, 6 weapons + 1 shield)

> Asset #12. The T2 weapon line, matching the Knightsteel armor, plus the pack's **first shield** (the T2 fights are all about blocking). Mostly pixel art, two small 3D held models like Spec 4, a 6-frame crossbow, and a shield texture on a fixed layout.
> Read the Art guide first. Use the corrected Display numbers from the Pack 3 fix list for the 3D models.

## 1. What it is

| # | Item ID | Family | In hand | Better Combat preset (coder confirms) |
|---|---|---|---|---|
| 1 | `knightsteel_longsword` | Longsword (two hands) | **3D model** | `bettercombat:claymore` |
| 2 | `knightsteel_arming_sword` | Arming sword (one hand + shield) | Flat icon | `bettercombat:sword` |
| 3 | `knightsteel_mace` | Flanged mace | Flat icon | `bettercombat:mace` |
| 4 | `knightsteel_spear` | Winged spear (two hands) | **3D model** | `bettercombat:spear` |
| 5 | `knightsteel_rondel` | Rondel dagger | Flat icon | `bettercombat:dagger` |
| 6 | `knightsteel_crossbow` | Crossbow | Flat icon, **6 frames** | (vanilla crossbow) |
| 7 | `knightsteel_shield` | Kite shield | Vanilla shield model, custom texture | (vanilla shield; the coder adds the renderer) |

The T2 line replaces the shortbow with a **crossbow**: knights don't shoot bows.

## 2. The family look

1. **Polished Knightsteel** with a **ramp-5 shine line** along every blade's top edge (T1 had dull steel).
2. **Blue leather grips** (heraldic blue ramps 1–3) with a 1-px **brass** wrap line every 2 px.
3. **The T2 family mark:** a **brass wheel pommel** (round, 2×2 in icons) on swords and the dagger, a brass end cap on the mace and spear.
4. Guards with **small round disc ends** (2×2 in icons).
5. Clean and proud: no nicks, no rust. Still no gold, no gems.

**Don't:** gold, gems, glowing runes, serrated blades, dragon or skull shapes.

## 3. Concept prompt

> Weapon concept sheet for a proud medieval knight, seven items laid out on a plain light background: a two-handed longsword with a straight cross guard ending in small round discs, an arming sword, a flanged mace with brass ribs, a winged spear with two small side lugs below the blade, a slim rondel dagger with disc guard and disc pommel, a steel crossbow with a blue-painted wooden stock, and a tall kite shield painted heraldic blue with a white crown. Polished silver-blue steel with a bright edge highlight, blue leather grips with thin brass wraps, round brass pommels. Heroic and clean, bright storybook fantasy style, flat readable shapes, pixel-art friendly. No gold, no gems, no runes, no dragons, no text.

Save picks in `art/concepts/knightsteel_weapons/`.

## 4. Files to make

`assets/` = `custom-mod/src/main/resources/assets/crownfall/`

| File | Size | Folder |
|---|---|---|
| `knightsteel_longsword.png`, `knightsteel_arming_sword.png`, `knightsteel_mace.png`, `knightsteel_spear.png`, `knightsteel_rondel.png` | 16×16 each | `assets/textures/item/` |
| `knightsteel_crossbow_standby.png`, `..._pulling_0.png`, `..._pulling_1.png`, `..._pulling_2.png`, `..._arrow.png`, `..._firework.png` | 16×16 each | `assets/textures/item/` |
| `knightsteel_longsword_held.json` + `.png`, `knightsteel_spear_held.json` + `.png` | model + texture | `assets/models/item/` and `assets/textures/item/` |
| `knightsteel_shield.png` | **64×64** | `assets/textures/entity/` |
| `knightsteel_shield_icon.png` (for the review sheet only) | 16×16 | `art/concepts/knightsteel_weapons/` |
| `.bbmodel` sources for both held models | | `art/blockbench/` |

## 5. The 16×16 icons

Same conventions as Spec 4: diagonal from bottom-left (grip) to top-right (tip), 1-px outline in ramp 1 of the material, lit from the top-left, transparent background. Pixel (0,0) is top-left.

| Icon | Layout | Must read as |
|---|---|---|
| **Longsword** | Brass wheel pommel 2×2 at (1,13)–(2,14), grip **3 px** blue with brass wrap, guard 6 px across the diagonal around (4,11) with 2×2 discs at both ends, blade 2 px wide to the tip at (14,1) with a ramp-5 line on its upper edge | Longer and brighter than the Squire's Steel longsword |
| **Arming sword** | Pommel at (2,12), grip 2 px, guard 5 px around (5,10) with disc ends, blade to (13,2) | Shorter than the longsword by 1 px each way |
| **Mace** | Handle 1–2 px from (2,13) to (8,7), blue grip on the bottom 3 px; head 6×6 at the top-right with **6 flanges** (alternate ramp 4 tops and ramp 2 sides) and **brass ribs** between them; brass end cap | Heavier and more "made" than the T1 mace |
| **Spear** | Shaft 1 px across the full diagonal from (0,15), brass collar, two small **wings** (1×2 lugs) just below the head, leaf head 3×5 to (15,0) | Long, with the wings as the new detail |
| **Rondel** | Slim: disc pommel 2×2 at (5,10), grip 2 px, disc guard 2×2, **needle blade** 1 px wide to (11,4) | Thin and pointed, a "finishing" dagger |
| **Shield icon** | Kite shape 10×14 centred: blue field, white crown in the upper half, steel rim, the point at the bottom | Not used in game (the game draws shields from the 64×64 texture), but needed for the review sheet |

### Crossbow frames

Vanilla needs six textures. Layout like a vanilla crossbow (stock from bottom-left to top-right, bow arms across the top-right end), but with a **blue-painted stock** and **steel arms**.

| File | Shows |
|---|---|
| `..._standby` | String forward (relaxed), no bolt |
| `..._pulling_0` | String pulled back 1 px |
| `..._pulling_1` | Pulled back 2 px |
| `..._pulling_2` | Pulled back 3 px, arms bent 1 px more |
| `..._arrow` | Fully drawn (like pulling_2) with a **bolt** loaded: 1-px wooden shaft, steel head, linen fletching |
| `..._firework` | Fully drawn with a **firework rocket** loaded: a red tube (bandit red ramp) with a cream cap |

Keep the stock and arms identical in all six; only the string, arm bend and load change.

## 6. The two 3D held models

Like Spec 4 §6: Java Block/Item models, built upright along Y, centred on X = 8, Z = 8.

### 6.1 Longsword (32 px)

| Cube | Size (W×H×D) | From → To | Notes |
|---|---|---|---|
| pommel | 2×2×2 | 7, 0, 7 → 9, 2, 9 | Brass wheel, inflate 0.25 |
| grip | 2×7×2 | 7, 2, 7 → 9, 9, 9 | Blue leather, brass wrap lines |
| guard | 10×1×2 | 3, 9, 7 → 13, 10, 9 | Straight guard |
| guard_disc_r | 1×2×2 | 2, 8.5, 7 → 3, 10.5, 9 | Disc end |
| guard_disc_l | 1×2×2 | 13, 8.5, 7 → 14, 10.5, 9 | Disc end |
| blade | 2×20×1 | 7, 10, 7.5 → 9, 30, 8.5 | Shine line on both edges, ramp-2 fuller down the middle |
| tip | 1×2×1 | 7.5, 30, 7.5 → 8.5, 32, 8.5 | |

Grip point: y = 5.

### 6.2 Spear (44 px)

| Cube | Size (W×H×D) | From → To | Notes |
|---|---|---|---|
| butt_cap | 2×2×2 | 7, −12, 7 → 9, −10, 9 | Brass end cap |
| shaft | 2×30×2 | 7, −10, 7 → 9, 20, 9 | Wood (leather ramps 3–4), blue leather binding at y 0–5 |
| collar | 2×1×2 | 7, 20, 7 → 9, 21, 9 | Brass, inflate 0.25 |
| wings | 6×1×1 | 5, 21, 7.5 → 11, 22, 8.5 | Two lugs sticking out sideways |
| socket | 2×3×2 | 7, 22, 7 → 9, 25, 9 | Steel, inflate 0.25 |
| head | 3×6×1 | 6.5, 25, 7.5 → 9.5, 31, 8.5 | Leaf blade |
| tip | 1×1×1 | 7.5, 31, 7.5 → 8.5, 32, 8.5 | |

Grip point: y = 3. Use the **Pack 3 fix list's Display numbers** for both models.

## 7. The shield texture (`knightsteel_shield.png`, 64×64)

Minecraft draws every shield with the **same fixed model**, so this texture has a fixed layout. Use the shield UV guide at the end of this pack (`shield_uv_guide_64x64.png` under your painting).

| Area | Box UV | Paint |
|---|---|---|
| **Front** x 1–12, y 1–22 | the face the enemy sees | Heraldic blue field. A **white crown** (linen ramps 4–5) in the upper half: 6 px wide, 4 px tall (3 points and a band, brass band row). A **1-px Knightsteel rim** all round with a ramp-5 shine on the top and left edges. **Kite shape:** the shield is drawn solid (no transparency possible), so fake the point: paint the **bottom 6 rows' outer corners** as a diagonal rim line (Knightsteel ramp 1–2) narrowing to a 4-px point at the bottom, and fill outside that line with a dark blue (heraldic blue ramp 1) so it reads as shadow. |
| **Back** x 14–25, y 1–22 | the face the player sees when holding it | Wood planks (leather ramps 3–4, vertical plank lines every 3 px) with **two leather straps** across (rows y 8–9 and y 15–16), brass rivets at the strap ends. |
| **Edges** R x 0, L x 13, top x 1–12 y 0, bottom x 13–24 y 0 | 1 px | Knightsteel rim. |
| **Handle** x 26–41, y 0–11 | the grip | Leather (ramps 2–3) wrapped, a brass rivet at each end. |

Everything else in the 64×64 stays transparent. To check it in Blockbench, make a preview: *File → New → Generic Model*, Box UV, texture size 64×64, and two cubes: **plate** 12×22×1 with UV offset 0,0 and **handle** 2×6×6 with UV offset 26,0 (behind the middle of the plate). Load the texture and spin it. Save it as `art/blockbench/knightsteel_shield_preview.bbmodel`.

## 8. Done when

- [ ] Seven items read as one family: polished steel with shine lines, blue grips with brass wraps, brass wheel pommels
- [ ] Clearly a step up from the Squire's Steel line when laid side by side (review sheet: T1 row above T2 row)
- [ ] Crossbow: 6 frames, identical except the string, arm bend and load
- [ ] Longsword and spear 3D models with the corrected Display numbers (screenshots included)
- [ ] Shield texture on the fixed 64×64 layout: front, back, edges, handle; the crown reads on a held shield in third person
- [ ] Every colour from the ramps; no half-transparent pixels; files named and placed as in §4; art guide §8 checklist ticked

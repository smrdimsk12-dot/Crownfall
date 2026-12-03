# Spec: Three more named weapons: Tidebreaker, Lightbringer and Whisper

> Asset #58. Three more **named uniques**, after Spec 29's Cleaver, Oathkeeper and Thornmother's Embrace. Same rules: each is a **character**, recognisable at once, with **one story detail** that reads at 16×16. Icons for all three, 3D held models for the two big ones.
> Read the Art guide first and Spec 29 §1 (the rules for uniques). Use the Pack 3 fix list's Display numbers for the held models. Unlike Spec 29, these are T5: **glow textures are allowed** on the held models where noted.

## 1. What it is

| # | Item ID | Name | Where it comes from | Type | Better Combat preset (coder confirms) |
|---|---|---|---|---|---|
| 1 | `tidebreaker` | **Tidebreaker** | The Drowned King (T5) | Halberd | `bettercombat:halberd` |
| 2 | `lightbringer` | **Lightbringer** | The Church of the Sun's last relic, from a T5 quest line | Holy mace | `bettercombat:mace` |
| 3 | `whisper` | **Whisper** | A hidden T4–T5 bandit hideout (the Bandit Captain's stash) | Dagger | `bettercombat:dagger` |

## 2. The three weapons

### 2.1 Tidebreaker

The Drowned King's halberd (Spec 50), sized for a player: a **ship's-timber shaft** wrapped in rope, a curved **sea-glass blade shaped like a breaking wave**, a top spike, and a **little ship's bell** under the blade.

**Story detail:** the **bell**. On the icon: 2 brass pixels under the blade. It's the bell from Port Halcyon's harbour, the one that rang when ships came home.

Colours: carved wood (shaft), linen (rope), sea-glass (blade, foam in ramp 5), brass (bell, verdigris spots).

### 2.2 Lightbringer

The holy mace of the **first paladin** of the Church of the Sun: a white-gold mace whose head is a **sun with its rays as flanges**, a **skyglass** heart, and a **white silk ribbon** tied under the head.

**Story detail:** the **ribbon** with **three tiny knots** in it: every paladin who carried it tied one knot. The player's will be the fourth (the coder may add a fourth knot when it levels up: paint a second icon `lightbringer_4.png` with four knots).

Colours: Sunforged gold, holy stone (white), skyglass, linen 5 (ribbon).

### 2.3 Whisper

A slim **black dagger**, almost invisible in the dark: a narrow blade of **dark smoky steel** (rogue cloth ramps), a grip wrapped in dark cloth, **no guard** at all, and a tiny **owl** carved in the pommel.

**Story detail:** the **owl pommel** (a 2×2 face with two pale eyes on the icon). Owls hunt in silence.

Colours: rogue cloth (blade and grip), hollow steel (the edge, Spec 40), linen 4 (the owl's eyes).

## 3. Concept prompt

> Weapon concept sheet of three unique fantasy weapons on a plain light background, side views: first, a halberd with a ship's-timber shaft wrapped in rope, a curved pale sea-glass blade shaped like a breaking wave with foam at its curl, a top spike and a small brass ship's bell hanging under the blade; second, a holy mace with a white and gold head shaped like a sun whose rays are the flanges, a pale sky-cyan crystal heart, and a white silk ribbon with three small knots tied under the head; third, a slim black dagger of dark smoky steel with no guard, a dark cloth-wrapped grip and a tiny carved owl face on the pommel with two pale eyes. Bright storybook fantasy style, flat readable shapes, pixel-art friendly. No skulls, no flames, no runes, no dragons, no text.

Save picks in `art/concepts/named_weapons/` (with Spec 29's).

## 4. Files to make

| File | Size | Folder |
|---|---|---|
| `tidebreaker.png`, `lightbringer.png`, `lightbringer_4.png`, `whisper.png` | 16×16 | `assets/textures/item/` |
| `tidebreaker_held.json` + `.png` + `_glow.png`, `lightbringer_held.json` + `.png` + `_glow.png` | model + textures | `assets/models/item/`, `assets/textures/item/` |
| `.bbmodel` for both held models | | `art/blockbench/` |

## 5. The 16×16 icons

Diagonal from bottom-left (grip) to top-right, 1-px ramp-1 outline of each material, lit from the top-left, transparent background.

| Icon | Layout | Must read as |
|---|---|---|
| **Tidebreaker** | The shaft 1 px from (0,15) to (11,4), rope wraps every 3 px; at the top the **wave blade**: a curved shape 4 px wide sweeping to the right from (10,1) to (15,6), curling over at the top like a wave (a 2-px curl of ramp-5 foam), the spike to (13,0); the **bell** (2 brass pixels) just under the blade on the shaft | The Drowned King's halberd |
| **Lightbringer** | Grip from (2,13) to (7,8) (white with gold wire), a round pommel; the **sun head** 6×6 at the top right: a gold disc with **8 short ray-flanges** and a skyglass centre (2×2); the **ribbon** (linen 5, 1 px wide) hanging from under the head with **3 knots** (1-px bumps), fluttering left | A holy relic |
| **Lightbringer (4 knots)** | The same with a fourth knot | |
| **Whisper** | Small and slim: the owl pommel 2×2 at (4,11) with 2 pale eye pixels, a 2-px dark grip, **no guard**, a **narrow straight blade** 1 px wide (2 at the base) to (12,3), a hollow-steel edge line | Small, dark, quiet |

## 6. The two 3D held models

Java Block/Item models, upright along Y, centred on X = 8, Z = 8, inside −16..32.

### 6.1 Tidebreaker (44 px)

| Cube | Size (W×H×D) | From → To | Rotation | Notes |
|---|---|---|---|---|
| butt | 2×2×2 | 7, −12, 7 → 9, −10, 9 | none | Brass cap |
| shaft | 2×34×2 | 7, −10, 7 → 9, 24, 9 | none | Ship's timber, rope wraps at y 0–6 and 18–20 |
| bell | 2×2×2 | 9, 20, 7 → 11, 22, 9 | none | The little bell, hanging off the right side |
| blade_low | 5×4×1 | 9, 22, 7.5 → 14, 26, 8.5 | none | The wave's base, going right |
| blade_curl | 4×4×1 | 11, 26, 7.5 → 15, 30, 8.5 | Z 22.5° (pivot 11, 26, 8) | The curl rising and turning over |
| foam | 3×2×1 | 9, 29, 7.5 → 12, 31, 8.5 | none | The foam crest (paint ramp 5) |
| spike | 1×8×1 | 7.5, 24, 7.5 → 8.5, 32, 8.5 | none | Top spike |

**Glow** (`tidebreaker_held_glow.png`): only the blade's edge and the foam pixels (sea-glass 4–5). Grip point: y = 3.

### 6.2 Lightbringer (24 px)

| Cube | Size (W×H×D) | From → To | Notes |
|---|---|---|---|
| pommel | 2×2×2 | 7, 0, 7 → 9, 2, 9 | Gold sun, inflate 0.25 |
| grip | 2×10×2 | 7, 2, 7 → 9, 12, 9 | White leather, gold wire |
| collar | 3×2×3 | 6.5, 12, 6.5 → 9.5, 14, 9.5 | Gold; the ribbon tied here (paint) |
| ribbon | 1×8×0 | 9.5, 6, 8 → 10.5, 14, 8 | A flat plane hanging down, the 3 knots painted |
| head | 5×5×5 | 5.5, 14, 5.5 → 10.5, 19, 10.5 | The sun's core, the skyglass heart painted on all faces |
| flange_x | 9×3×1 | 3.5, 15, 7.5 → 12.5, 18, 8.5 | Rays across |
| flange_z | 1×3×9 | 7.5, 15, 3.5 → 8.5, 18, 12.5 | Rays front to back |
| flange_top | 1×4×1 | 7.5, 19, 7.5 → 8.5, 23, 8.5 | The top ray |

**Glow** (`lightbringer_held_glow.png`): the skyglass heart and the ray tips (skyglass 5, gold 5). Grip point: y = 5. Use the **Pack 3 fix list's Display numbers** for both models.

## 7. Done when

- [ ] Tidebreaker is recognisably the Drowned King's halberd (lay it next to his screenshot); Lightbringer reads as a holy relic; Whisper as a quiet, dark dagger
- [ ] The story details show at 16×16: the bell, the ribbon with its knots, the owl
- [ ] Both held models inside −16..32 with the corrected Display numbers; glow only where listed
- [ ] Every colour from the ramps; no half-transparent pixels; files named and placed as in §4; art guide §8 checklist ticked

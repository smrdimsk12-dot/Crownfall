# Spec: Tide-Wraith (T5 Sunken Kingdom mob)

> Asset #52. The spirits of Port Halcyon's sailors, still looking for the way home: hooded figures whose bodies end in a **swirling column of sea water** instead of legs. They drift through the drowned streets, throw bolts of water and try to **drag the player down**. A floating model with no legs: a good change from walkers.
> Read the Art guide first, and Spec 50 for the Sunken Kingdom ramps. Glow allowed (T5).

## 1. What it is

- **Tier:** T5. **Where:** the Sunken Kingdom: drowned streets, the Avenue of Bells, shipwrecks; at night on Overworld coasts near the Sunken Kingdom's portal.
- **Size in game:** **2 blocks** tall, floating 0.5 blocks off the floor. Hitbox 0.8 × 1.9.
- **Textures:** `tide_wraith.png` + `tide_wraith_glow.png` (64×64). One variant.

**Mood:** sad and spooky but **colourful** (turquoise, sea-glass, an old yellow oilskin), never a skeleton or a corpse. They're lost, not evil.

## 2. Design

**Silhouette words:** hooded, drifting, tapering. A sailor's hooded coat that fades into a spinning water tail. From 15 blocks: **a hooded shape with two cyan eyes, floating, its bottom half a swirl of water**.

| Part | Look |
|---|---|
| Hood | A **sailor's oilskin hood** (faded mustard yellow), deep, with darkness inside and **two sea-glass eyes**. Water drips from the hood's edge. |
| Body | The oilskin **coat** to the waist, buttoned, a rope belt, a little **coil of rope** over one shoulder. |
| Arms | Long sleeves; the **hands are water** (sea-glass, a shape of a hand made of water). |
| Lower body | Instead of legs, a **column of swirling water** tapering to a point, in three segments that turn, with a ring of foam where it meets the coat. |
| Lantern | A small **ship's lantern** in the left hand, its flame **sea-glass** blue-green (they guide each other). |

New ramp (the oilskin):

| Ramp | 1 | 2 | 3 | 4 | 5 |
|---|---|---|---|---|---|
| Oilskin (faded) | `#5A4A1E` | `#7E6A2C` | `#A48C3E` | `#C4AC58` | `#DCC87E` |

Water: sea-glass ramps 1–4 (Spec 50), foam: sea-glass ramp 5 and linen 5.

## 3. Concept prompt

> Concept art of a sad ghostly drowned sailor spirit, front, side and back views: a deep faded mustard-yellow oilskin sailor's hood with only darkness inside and two glowing pale cyan eyes, an oilskin coat to the waist with a rope belt and a coil of rope over one shoulder, long sleeves ending in hands made of water, and instead of legs a spinning column of turquoise sea water tapering to a point with a ring of white foam at the waist, holding a small ship's lantern with a blue-green flame. Floating, drifting, lost. Spooky but colourful, bright storybook fantasy style, blocky shapes that could be made from cubes, plain light background. No skull, no skeleton, no rotting flesh, no tentacles, no dragons, no text.

Save picks in `art/concepts/tide_wraith/`.

## 4. Files to make

| File | Folder |
|---|---|
| `tide_wraith.bbmodel` | `art/blockbench/` |
| `tide_wraith.geo.json` | `assets/geo/` |
| `tide_wraith.animation.json` | `assets/animations/` |
| `tide_wraith.png`, `tide_wraith_glow.png` (64×64) | `assets/textures/entity/` |

## 5. Model

### 5.1 Bone hierarchy

```
root                       pivot 0, 0, 0
└── body                   pivot 0, 16, 0       (bobs)
    ├── swirl_1            pivot 0, 16, 0       (the water column, top; spins)
    │   └── swirl_2        pivot 0, 11, 0
    │       └── swirl_3    pivot 0, 6, 0
    ├── head               pivot 0, 28, 0       (the code turns this)
    ├── right_arm          pivot R5, 26, 0
    │   └── right_hand     pivot R6, 17, 0
    └── left_arm           pivot L5, 26, 0
        └── left_hand      pivot L6, 17, 0
            └── lantern    pivot L6, 16, -1     (swings)
```

### 5.2 Cubes

| Bone | Cube | Size (W×H×D) | From → To | Inflate | Notes |
|---|---|---|---|---|---|
| body | coat | 8×12×4 | −4..4, 16..28, −2..2 | 0.5 | Oilskin, buttons, rope belt at the bottom |
| body | foam | 9×2×5 | −4.5..4.5, 15..17, −2.5..2.5 | 0.5 | The foam ring at the waist |
| swirl_1 | water | 6×5×4 | −3..3, 11..16, −2..2 | 0.25 | |
| swirl_2 | water | 4×5×3 | −2..2, 6..11, −1.5..1.5 | 0.25 | |
| swirl_3 | water | 2×6×2 | −1..1, 0..6, −1..1 | 0 | The point |
| head | dark | 6×7×6 | −3..3, 28..35, −3..3 | 0 | The dark inside with 2 eyes |
| head | hood | 8×9×8 | −4..4, 28..37, −4..4 | 0.5 | Front face transparent in the middle 6×6 |
| head | hood_brim | 9×1×3 | −4.5..4.5, 35..36, −6..−3 | 0.25 | The oilskin hat's front brim |
| body | rope | 2×6×2 | L2..L4, 22..28, −1..1 | 0.25 | Coil over the left shoulder (paint loops) |
| arms | sleeve | 4×10×4 | R4..R8 / L4..L8, 16..26, −2..2 | 0.25 | Mirror UV |
| hands | hand | 3×3×3 | R4.5..R7.5 / L4.5..L7.5, 13..16, −1.5..1.5 | 0 | Water hands |
| lantern | lantern | 3×4×3 | L4.5..L7.5, 8..12, −2.5..0.5 | 0 | Hanging below the hand on a 1-px handle (paint) |

About **14 cubes** (budget 60). **Rest pose:** floating upright, arms down, the lantern hanging from the left hand, the water column straight down. The point of `swirl_3` is at y 0 (the code floats the whole mob 8 px up).

## 6. Texture (64×64)

| Part | Paint |
|---|---|
| Hood and coat | Oilskin ramps 1–4, shiny wet lines (ramp 5, 1 px) on the top curves, dark seams. Drips (sea-glass 3, 1×2) along the hood edge. Brass buttons (verdigris). |
| Inside the hood | Admiral navy ramp 1 (dark blue, never black), **eyes** 2×1 each, sea-glass ramp 4–5. |
| Water (swirl, hands) | Sea-glass ramps 1–4 in **diagonal stripes** that spiral (each segment's stripes offset so they look like they turn), foam pixels (ramp 5) on the edges. |
| Foam ring | Linen 5 and sea-glass 5 bubbles. |
| Rope | Linen ramps 2–4 loops. |
| Lantern | Brass (verdigris on the edges), the flame sea-glass 4–5. |

**Glow** (`_glow.png`): the eyes, the lantern flame, and every **third stripe** of the water (sea-glass 3–4) so the swirl shimmers in the dark. About 60–80 px.

## 7. Animations

File: `tide_wraith.animation.json`. Names start with `animation.tide_wraith.`.

| Name | Length | Loop | Hit / cast time | Priority |
|---|---|---|---|---|
| `idle` | 3.0 s | Loop | — | A |
| `drift` (its walk) | 2.0 s | Loop | — | A |
| `water_bolt` | 1.2 s | Play once | 0.70 (the bolt leaves) | A |
| `drag_under` | 2.0 s | Play once | 0.80 (grabs the player) | A |
| `death` | 1.6 s | Play once (the code removes it at the end) | — | A |
| `lantern_call` | 2.4 s | Play once | 1.40 (calls other wraiths) | B |
| `lost` | 4.0 s | Loop | — | B |

Sounds: `crownfall:entity.tide_wraith.moan` (soft, sad), `.splash`, `.gurgle`, `.chime`.

**`idle`** (loop 3.0 s): **bobbing** (`body` up 1 px at 1.5, down at 3.0, smooth), the **swirl spins**: `swirl_1` rotates 120° on Y over 3.0 s, `swirl_2` 240°, `swirl_3` 360° (so the loop ends where it started: one full turn on the tip). The lantern swings ±8°. The head looks slowly left and right (±20°).

**`drift`** (loop 2.0 s): moving through water: `body` 15° forward, the swirl trailing back (`swirl_1` 15° back, `swirl_2` 15° more, `swirl_3` 15° more) and still spinning, arms trailing 20° back.

**`water_bolt`** (once 1.2 s, at 0.70): the right hand pulled back to the shoulder (`right_arm` 70° back and up) at 0.40, the water hand **swells** (scale `right_hand` to 1.4 at 0.60), thrown forward (`right_arm` 90° forward, hand back to 1.0) at 0.70. Sound: splash at 0.70.

**`drag_under`** (once 2.0 s, grab at 0.80): **lunges** forward (`root` forward 4 px, `body` 30° forward) with both water hands out (arms 90° forward) at 0.80, then **pulls down**: `body` 40° forward and down, arms 30° down, `root` down 4 px at 1.4 (the code pulls the player under). Back by 2.0.

**`lantern_call`** (once 2.4 s, at 1.40): lifts the lantern high (`left_arm` 160° up) at 0.80, swings it in a slow circle (the lantern ±25°) to 1.40. Sound: chime at 1.40. Back by 2.4.

**`lost`** (loop 4.0 s, when no player is near): searching: turns slowly (`root` 45° right on Y by 2.0 and back by 4.0, so the loop ends where it started), the lantern held up and forward (`left_arm` 70° forward), the head looking down left and right. Sound: moan at 1.0.

**`death`** (once 1.6 s): it **comes apart into water**: the swirl spins fast (two full turns), the head bows 30°, the arms drop, and everything **sinks and shrinks**: scale `body` to 0.2 and move `root` down 6 px by 1.6. The code turns it into a splash.

## 8. Done when

- [ ] Bone names exactly as in §5.1 (the code uses `head`, `lantern`)
- [ ] It reads as a **lost sailor's spirit**: yellow oilskin, dark hood with cyan eyes, a water tail; no skull or skeleton
- [ ] The swirl spins smoothly and loops without a jump
- [ ] Glow only in the eyes, the lantern and some water stripes
- [ ] All A, then B animations; files named and placed as in §4; concepts saved; art guide §8 checklist ticked

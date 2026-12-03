# Spec: River Otter (ambient animal, tameable)

> Asset #25. A small, playful river animal: the cutest thing in the pack. A long low body, a thick tail, and animations for **swimming on its back** and **juggling a pebble**. A quick, fun job, and good practice for a long flexible body (a spine split into segments).
> Read the Art guide first.

## 1. What it is

River otters live along Overworld rivers and lakes. They swim, float on their backs, slide down muddy banks and play with pebbles. The player can **tame** one with fish; a tamed otter follows you and sometimes brings you a fish or a shiny pebble.

- **Tier:** ambient. **Where:** Overworld rivers, lakes and the Verdant Reach streams.
- **Size in game:** about **0.4 blocks** tall, 1 block long with the tail. Hitbox 0.6 × 0.4.
- **One model, two textures:** `river_otter.png` (brown) and `river_otter_pale.png` (rare cream-coloured one). 64×32.

## 2. Design

**Silhouette words:** long, low, sleek, playful. A sausage with a thick tapering tail and a round head.

| Part | Look |
|---|---|
| Head | Round and flat, small round ears, a **wide whiskered muzzle** in a paler colour, shiny black eyes, a dark button nose. |
| Body | Long and low, split into a **chest** and a **hips** segment so it can bend. Glossy wet-looking fur. |
| Tail | Thick at the base, tapering, in two segments. |
| Legs | Four short legs with webbed paws. |

### New ramps

| Ramp | 1 darkest | 2 shadow | 3 base | 4 light | 5 highlight |
|---|---|---|---|---|---|
| Otter fur | `#2E1E14` | `#4A3020` | `#6A4630` | `#8C6444` | `#B08A62` |
| Otter cream | `#8A7458` | `#AE9878` | `#CCB896` | `#E2D2B4` | `#F2E8D4` |

## 3. Concept prompt

> Concept art of a cute river otter, side, top and front views: a long low sleek body with glossy brown fur, a round flat head with small ears, a wide pale whiskered muzzle, shiny black eyes, a thick tapering tail, short legs with webbed paws. Also shown floating on its back holding a pebble on its belly. Playful and adorable, bright storybook fantasy style, simple blocky shapes. No text.

Save picks in `art/concepts/river_otter/`.

## 4. Files to make

| File | Folder |
|---|---|
| `river_otter.bbmodel` | `art/blockbench/` |
| `river_otter.geo.json` | `assets/geo/` |
| `river_otter.animation.json` | `assets/animations/` |
| `river_otter.png`, `river_otter_pale.png` (64×32) | `assets/textures/entity/` |

## 5. Model

### 5.1 Bone hierarchy

```
root                      pivot 0, 0, 0
├── chest                 pivot 0, 4, -1      (front body; the code doesn't turn it)
│   ├── head              pivot 0, 5, -5      (the code turns this to look around)
│   │   └── pebble        pivot 0, 4, -8      (hidden except in play animations)
│   ├── front_right_leg   pivot R1.5, 3, -3
│   └── front_left_leg    pivot L1.5, 3, -3
└── hips                  pivot 0, 4, 2       (back body; bends against the chest)
    ├── back_right_leg    pivot R1.5, 3, 4
    ├── back_left_leg     pivot L1.5, 3, 4
    └── tail_base         pivot 0, 4, 6
        └── tail_tip      pivot 0, 3.5, 10
```

### 5.2 Cubes

| Bone | Cube | Size (W×H×D) | From → To | Notes |
|---|---|---|---|---|
| chest | chest | 4×4×5 | −2..2, 2..6, −5..0 | Fur on top, cream throat and belly |
| head | head | 4×3×4 | −2..2, 4..7, −9..−5 | Round flat head |
| head | muzzle | 2×2×1 | −1..1, 4..6, −10..−9 | Pale whiskered muzzle, dark nose on top |
| head | ear_r, ear_l | 1×1×1 | R1..R2 / L1..L2, 7..8, −6..−5 | Small round ears |
| pebble | pebble | 1×1×1 | −0.5..0.5, 3.5..4.5, −10.5..−9.5 | A grey pebble in its mouth or paws |
| hips | hips | 4×4×6 | −2..2, 2..6, 0..6 | |
| front legs | leg | 1×3×1 | R1..R2 / L1..L2, 0..3, −4..−3 | Webbed paw painted at the bottom |
| back legs | leg | 2×3×2 | R0.5..R2.5 / L0.5..L2.5, 0..3, 3..5 | A bit bigger |
| tail_base | tail | 2×2×4 | −1..1, 3..5, 6..10 | Thick |
| tail_tip | tail | 1×1×4 | −0.5..0.5, 3..4, 10..14 | Tapering |

**About 12 cubes.**

**Rest pose:** standing on all four legs, body level, tail straight out behind.

## 6. Texture (64×32, two files)

| Part | Paint |
|---|---|
| fur | Otter fur ramps 2–4, **glossy**: a 1-px ramp-5 shine line along the top of the chest, hips and head (wet fur). Pale variant: otter cream ramps 2–4 with the shine in ramp 5. |
| throat / belly | Otter cream ramps 3–5 (both variants, the pale one a shade lighter). |
| head | **Eyes** 1×1 ramp-1 with a linen-5 glint, set wide. Muzzle cream with **whisker dots** (ramp 2) and a 2×1 ramp-1 nose on top. Ears fur with a cream inner pixel. |
| paws | Darker fur (ramp 1–2), webbing ramp 2. |
| tail | Fur, darker toward the tip. |
| pebble | Squire steel ramps 2–4, a ramp-5 shine pixel. |

## 7. Animations

File: `river_otter.animation.json`. Names start with `animation.river_otter.`.

| Name | Length | Loop | Priority |
|---|---|---|---|
| `idle` | 3.0 s | Loop | A |
| `walk` | 0.6 s | Loop | A |
| `swim` | 1.0 s | Loop | A |
| `float_back` | 3.0 s | Loop | A |
| `play_pebble` | 2.4 s | Play once | B |
| `sit_up` | 2.0 s | Play once | B |
| `slide` | 0.8 s | Loop | B |
| `death` | 0.8 s | Hold on last frame | B |

Sounds: `crownfall:entity.river_otter.chirp`, `.splash`, `.squeak`.

**`idle`** (loop 3.0 s): `head` looks around (15° right at 0.8, 15° left at 1.8), `tail_tip` curls 15° at 1.2, `chest` up 0.5 px at 1.5. Sound: chirp at 2.0.

**`walk`** (loop 0.6 s): a bounding lope. Front legs together ±30° and back legs together ±30°, opposite each other; the spine **arches**: `chest` 10° down and `hips` 10° down at 0.15 (back humped), flat at 0.45. `root` up 1 px at 0.15. Tail follows 0.1 s late.

**`swim`** (loop 1.0 s, in water): the body **undulates** like a wave.
| Time | Pose |
|---|---|
| 0.0 | `chest` 10° nose-up, `hips` 10° down, `tail_base` 15° up, `tail_tip` 15° down. Legs paddling back 30°. |
| 0.5 | The opposite: `chest` 10° down, `hips` 10° up, `tail_base` 15° down, `tail_tip` 15° up. Legs forward 20°. |
| 1.0 | Same as 0.0. |

**`float_back`** (loop 3.0 s): floating on its back, paws on its belly.
| Time | Pose |
|---|---|
| 0.0 | `root` rotated **180° on Z** (belly up), front legs folded 90° over the chest, `head` 20° up (looking at its tummy), tail straight. |
| 1.5 | Bob: `root` up 0.5 px, `tail_tip` 10° up, back legs paddle 15°. |
| 3.0 | Same as 0.0. |

**`play_pebble`** (once 2.4 s, from `float_back`; the code shows `pebble`): juggles a pebble on its belly.
| Time | Pose |
|---|---|
| 0.0 | `float_back` pose, `pebble` moved to the chest (down 2 px, back 4 px). |
| 0.4 | Front paws flick up 40°: `pebble` jumps up 4 px. |
| 0.7 | `pebble` back on the chest, paws catch it. |
| 1.1 / 1.4 | Again. |
| 1.8 / 2.1 | Again, higher (6 px), `head` follows it. Sound: squeak at 2.1. |
| 2.4 | `float_back` pose. |

**`sit_up`** (once 2.0 s): stands up on its back legs to look around, like a meerkat. `chest` 70° nose-up and `hips` 20° up (sitting on the hips), front paws tucked 90°, `head` 60° down relative (level), turns 20° right at 0.8 and left at 1.2, back down at 2.0.

**`slide`** (loop 0.8 s): sliding down a muddy bank on its belly: legs all back 80° (flat along the body), `head` 10° up, a 2° wiggle each half second.

**`death`** (hold, 0.8 s): rolls onto its side (`root` 90° on Z), legs 20° out, `head` 10° down. Hold.

## 8. Done when

- [ ] Bone names exactly as in §5.1 (the code uses `head`, `pebble`)
- [ ] The body bends between `chest` and `hips`; `swim` undulates smoothly through to the tail tip
- [ ] Glossy wet-fur shine line; two textures on the same layout
- [ ] Looks adorable at 10 blocks
- [ ] All A, then B animations; files named and placed as in §4; concepts saved; art guide §8 checklist ticked

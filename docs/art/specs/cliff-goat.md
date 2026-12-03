# Spec: Cliff Goat (ambient animal)

> Asset #63. A shaggy mountain goat that lives on the cliffs and peaks, leaping from ledge to ledge. Friendly unless you annoy it (then it **headbutts** you off the edge). It can be **sheared** for its long fleece and **milked**. A good job for practising a **fleece layer** that hides when sheared, and a big **leap** animation.
> Read the Art guide first. **Horns are fine here:** these are a real animal's natural horns. Keep them clearly goat-like (ridged, curling back), never sharp and demonic.

## 1. What it is

Cliff goats live high on the mountains: stony peaks, jagged peaks, meadows near the snow line, and the Emberforge Highlands' cool upper slopes. Herds of 2–5 graze on the ledges and **leap** up and down cliffs that the player has to climb. They make the mountains feel alive and show the player that there's a way up.

- **Neutral:** it ignores the player, but if you hit it, or stand still in front of it for too long, it lowers its head and **charges** (knockback, little damage).
- **Shearing** gives Cliff goat fleece (a crafting material for warm clothes on the Nightmare preset). **Milking** with a bucket works like a cow.
- **Tier:** ambient. **Size in game:** about **1.3 blocks** tall at the horns, 1.2 long. Hitbox 0.9 × 1.3.
- **One model, two textures:** `cliff_goat.png` (snow white with grey) and `cliff_goat_brown.png` (rare, chestnut brown with a cream belly). Both **64×64**.
- **Not a vanilla goat:** bigger, shaggier, with **long fleece** to the knees, a **beard**, and big **curled** horns (not the vanilla straight ones).

## 2. Design

**Silhouette words:** sturdy, shaggy, sure-footed. A barrel body under a long skirt of fleece, short strong legs, a proud head with curled horns.

| Part | Look |
|---|---|
| Head | Long narrow face, a **long beard**, calm golden eyes with a **horizontal pupil** (a 2×1 dark bar on the eye: it's the goat look), small ears sticking out sideways. |
| Horns | Thick at the base, ridged, **curling back and out** in a half spiral. Two cubes each. |
| Body | A barrel body with a **hump of fleece** on the shoulders. |
| Fleece | A separate shaggy layer hanging from the back and sides **down to the knees**, with a fringe at the bottom edge. Hidden when sheared, showing a short coat underneath. |
| Legs | Short and strong, dark **cloven hooves**. |
| Tail | A short upright tuft. |

### New ramps

| Ramp | 1 darkest | 2 shadow | 3 base | 4 light | 5 highlight |
|---|---|---|---|---|---|
| Goat fleece | `#7C7A74` | `#A6A39A` | `#C9C6BC` | `#E2DFD6` | `#F6F4EE` |
| Goat horn | `#3E3428` | `#5E5040` | `#7E6E58` | `#A09078` | `#C4B69E` |

The brown goat uses the **Deer coat** ramp (Spec 6). Hooves: deep stone ramps 1–2. Eyes: candle flame ramp 4 with a ramp-1 pupil bar.

## 3. Concept prompt

> Concept art of a shaggy mountain goat, side, front and back views: a sturdy barrel body under a long white fleece hanging to the knees with a fringe at the bottom, a hump of fleece on the shoulders, short strong legs with dark cloven hooves, a long narrow face with a long beard, golden eyes with horizontal pupils, small sideways ears, and thick ridged horns curling back and out in a half spiral. Also shown mid-leap between two rocks, and shorn (short coat). Calm, proud, a bit funny. Bright storybook fantasy style, simple blocky shapes that could be made from cubes, plain light background. No text.

Save picks in `art/concepts/cliff_goat/`.

## 4. Files to make

| File | Folder |
|---|---|
| `cliff_goat.bbmodel` | `art/blockbench/` |
| `cliff_goat.geo.json` | `assets/geo/` |
| `cliff_goat.animation.json` | `assets/animations/` |
| `cliff_goat.png`, `cliff_goat_brown.png` (64×64, same layout) | `assets/textures/entity/` |

## 5. Model

### 5.1 Bone hierarchy

```
root                       pivot 0, 0, 0
├── body                   pivot 0, 12, 0
│   ├── fleece             pivot 0, 18, 0      (the code hides this when sheared)
│   ├── tail               pivot 0, 17, 8
│   └── neck               pivot 0, 16, -6
│       └── head           pivot 0, 21, -8     (the code turns this to look around)
│           ├── jaw        pivot 0, 19, -10    (chewing)
│           ├── beard      pivot 0, 18, -12
│           ├── horn_right pivot R2, 25, -7
│           └── horn_left  pivot L2, 25, -7
├── front_right_leg        pivot R2.5, 10, -5
├── front_left_leg         pivot L2.5, 10, -5
├── back_right_leg         pivot R2.5, 10, 5
└── back_left_leg          pivot L2.5, 10, 5
```

### 5.2 Cubes

| Bone | Cube | Size (W×H×D) | From → To | Inflate | Notes |
|---|---|---|---|---|---|
| body | barrel | 8×8×14 | −4..4, 10..18, −7..7 | 0 | The short coat (what shows when sheared) |
| fleece | back | 10×4×16 | −5..5, 17..21, −8..8 | 0 | The thick fleece on top, a **hump** painted on the front half |
| fleece | skirt_right | 1×8×16 | R4..R5, 9..17, −8..8 | 0.25 | Hangs down the side to the knees, fringe at the bottom |
| fleece | skirt_left | 1×8×16 | L4..L5, 9..17, −8..8 | 0.25 | Mirror UV |
| fleece | hump | 8×3×6 | −4..4, 20..23, −7..−1 | 0 | Shoulder hump |
| tail | tuft | 2×3×1 | −1..1, 17..20, 7..8 | 0 | Points up |
| neck | neck | 4×6×4 | −2..2, 14..20, −10..−6 | 0.25 | Angled 30° forward (rotate the bone) |
| head | skull | 4×5×6 | −2..2, 19..24, −13..−7 | 0 | Long narrow face, eyes on the sides |
| head | ear_right, ear_left | 3×1×2 | R2..R5 / L2..L5, 22..23, −9..−7 | 0 | Sideways |
| jaw | jaw | 3×1×4 | −1.5..1.5, 18..19, −13..−9 | 0 | |
| beard | beard | 2×5×1 | −1..1, 14..19, −12..−11 | 0 | Long beard |
| horn_right | horn_base | 2×4×2 | R1..R3, 24..28, −8..−6 | 0.25 | Rotated 30° back |
| horn_right | horn_curl | 2×2×4 | R2..R4, 26..28, −6..−2 | 0 | Rotated 22.5° out and 22.5° down: the curl turning back |
| horn_left | (mirror) | | | | Mirror UV |
| legs | leg | 3×10×3 | R1..R4 / L1..L4, 0..10, ±(3.5..6.5) | 0 | Hooves painted on the bottom 2 rows |

**About 17 cubes.**

**Rest pose:** standing on all four legs, head level, looking forward.

## 6. Texture (64×64, two files)

| Part | White | Brown |
|---|---|---|
| fleece | Goat fleece ramps 2–5, long **downward strands** (1-px lines of ramp 2 every 2 px), the hump brighter (ramp 5 tips); the skirt's bottom 2 rows a **ragged fringe** (alternate ramp-3 and transparent pixels). | Deer coat ramps 2–5, the same strands. |
| barrel (short coat) | Goat fleece ramps 2–3, short, no strands: a slightly patchy shorn look. | Deer coat 2–3. Belly: fleece ramps 4–5 (cream). |
| head | Fleece 3–4, a **grey muzzle** (fleece ramp 1–2), eyes golden with a horizontal pupil bar, pink-grey inner ears (skin A ramp 3). | Chestnut with a cream muzzle stripe down the nose. |
| beard | Fleece 4–5, strands. | Cream. |
| horns | Goat horn ramps 1–5, **ridges** across every 2 px (ramp 2 lines), lighter at the tips. | Same. |
| legs | Fleece 3, **dark hooves** (deep stone 1–2) on the bottom 2 rows, a split line (ramp 1) down the front. | Chestnut, same hooves. |

## 7. Animations

File: `cliff_goat.animation.json`. Names start with `animation.cliff_goat.`.

| Name | Length | Loop | Priority |
|---|---|---|---|
| `idle` | 4.0 s | Loop | A |
| `walk` | 1.0 s | Loop | A |
| `graze` | 2.0 s | Loop | A |
| `leap` | 0.8 s | Play once | A |
| `charge` | 0.5 s | Loop | A |
| `headbutt` | 0.6 s | Play once | A |
| `bleat` | 1.0 s | Play once | B |
| `sheared_shake` | 1.2 s | Play once | B |
| `death` | 1.0 s | Hold on last frame | B |

Sounds: `crownfall:entity.cliff_goat.bleat`, `.leap`, `.ram`, `.hoof` (a click on stone).

**`idle`** (loop 4.0 s): chews (`jaw` down 1 px and back every 0.5 s), the `beard` sways 5° with the chewing, `head` turns 20° right at 1.5 and back at 2.5, an ear flick (`head` 3° roll) at 3.2, `tail` flicks 15° at 3.6.

**`walk`** (loop 1.0 s): a careful, sure-footed walk: diagonal legs together ±20° (front right with back left), `body` rocks ±2° side to side, `head` bobs 3°. The `fleece` skirt swings ±4° 0.1 s late. Sound: hoof at 0.25 and 0.75.

**`graze`** (loop 2.0 s): `neck` 60° down, `head` 20° down (muzzle on the ground), a tug at 0.6 (`head` back 10°) and 1.4, `jaw` chewing.

**`leap`** (once 0.8 s; the code moves the goat up to 3 blocks up or 5 across):
| Time | Pose |
|---|---|
| 0.0 | Crouch: `root` down 2 px, back legs 30° forward under the body, front legs 10° back, `neck` 10° down. |
| 0.15 | **Push off:** back legs 50° back (straight out), front legs 60° forward (reaching), `body` 20° nose-up, `fleece` lags 8°. Sound: leap. |
| 0.45 | In the air: legs tucked (front 80° back under the chest, back 60° forward), `body` level, `fleece` 10° up (floating), `tail` up. |
| 0.65 | Landing: front legs 30° forward (reaching down), `body` 15° nose-down. |
| 0.8 | Lands: `root` down 1 px, `fleece` swings down 6°. Sound: hoof. |

**`charge`** (loop 0.5 s): a fast run with the head down: `neck` 30° down, `head` 30° down (horns forward), legs ±40°, `root` bobs 1 px each step.

**`headbutt`** (once 0.6 s): `neck` and `head` pull back 20° at 0.15, then **drive forward** 50° down at 0.3 (the hit: the code knocks back the player at 0.3), recover by 0.6. Sound: ram at 0.3.

**`bleat`** (once 1.0 s): `head` 30° up, `jaw` open 25° from 0.2 to 0.7 with a wobble (±5°), `beard` swings. Sound: bleat at 0.2.

**`sheared_shake`** (once 1.2 s, the code plays it right after shearing, with `fleece` hidden): a dog-style shake: `body` rolls ±15° fast (6 times), `head` rolls the opposite way, then `head` looks down at itself (20° down, 30° right) as if surprised.

**`death`** (hold, 1.0 s): the legs fold (front 70° back, back 70° forward), `root` down 6 px, then tips over on its side (`root` 90° on Z at 0.8), `head` down. Hold.

## 8. Done when

- [ ] Bone names exactly as in §5.1 (the code uses `head`, `fleece`, `jaw`)
- [ ] Sheared (fleece hidden) still looks finished: the short coat is painted
- [ ] The horns read as **curled animal horns**, with ridges; not demonic
- [ ] `leap` has a clear crouch, push and landing; it looks good in slow motion
- [ ] Two textures on the same layout; all A, then B animations; files named and placed as in §4; concepts saved; art guide §8 checklist ticked

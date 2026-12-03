# Spec: Forest deer (ambient animal, 3 variants)

> Asset #6. The first **four-legged** model and the first creature that isn't a fighter. It teaches leg chains (thigh + shin on four legs), a gait where diagonal legs move together, and calm, natural movement.
> Read `../art-guide.md` first (inflate steps and key-pose rules apply).

## 1. What it is

The design bible asks for a world that feels **alive between fights**. Herds of deer grazing at forest edges are the first piece of that: the player sees them in the first hour, they bolt when you get close, and a stag might stand its ground for a second before running. Later, the rare **Grey Stag** wandering mini-boss reuses this model at a bigger size with a new texture.

- **Tier:** T0–T2 Overworld ambient life. **Where:** forests, meadows and forest edges, in herds of 3 to 6.
- **Behaviour (code):** neutral. Grazes, wanders, flees from players within about 10 blocks. Drops venison and hide.
- **One model, three textures:** stag (with antlers), doe, fawn. The code hides the `antlers` bone on the doe and fawn, and draws the fawn at 0.6× size.
- **Size in game:** about 1.2 blocks at the shoulder, 1.8 blocks to the top of the head (stag antlers to 2.25). Hitbox 0.9 × 1.6 blocks.

| Variant | Texture | Antlers | Code scale |
|---|---|---|---|
| Stag | `forest_deer_stag.png` | Shown | 1.1 |
| Doe | `forest_deer_doe.png` | Hidden | 1.0 |
| Fawn | `forest_deer_fawn.png` | Hidden | 0.6 |

## 2. Design

**Silhouette words:** slender, long-legged, alert. A long neck held high, big ears, a short white-flagged tail. The stag's antlers are the biggest shape and must read from 30 blocks.

- Warm tawny coat, cream belly and throat, a **white underside of the tail** (it flashes when the deer runs: the herd's warning signal), dark hooves and nose, big dark eyes with one highlight pixel.
- **Stag:** a slightly darker neck ruff, antlers with 3 points per side (simple and chunky, not a tangle).
- **Doe:** lighter and smaller-looking (same model, lighter paint).
- **Fawn:** the doe's coat plus **cream spots** along the back and sides.

New ramps for this asset (add them to your palette):

| Ramp | 1 darkest | 2 shadow | 3 base | 4 light | 5 highlight |
|---|---|---|---|---|---|
| Deer coat | `#4A2E1C` | `#6E4529` | `#9A6338` | `#B98250` | `#D4A46E` |
| Deer cream | `#8C7656` | `#B39C76` | `#D8C49C` | `#E8D8B4` | `#F4EAD0` |
| Antler | `#5C4A36` | `#7E6A50` | `#A08C6C` | `#C2AE8C` | `#DCCCAC` |

Hooves and nose use leather ramps 1–2. The eyes use leather ramp 1 with a deer-cream ramp 5 highlight.

**Don't:** glowing eyes, extra-long fantasy antlers, anything reptile-like. This is a normal, pretty animal.

## 3. Concept prompts

**Image generator:**

> Nature concept sheet of a small family of forest deer in a sunny meadow at the edge of a forest: a stag with simple three-point antlers, a doe and a spotted fawn, side view and front view. Warm tawny coats, cream bellies, white tail undersides, big dark eyes, slender legs. Calm and gentle, bright storybook style, clear readable silhouettes, blocky low-poly shapes that could be built from cubes. Plain light background. No text.

**Tripo3D (text to 3D):**

> Blocky cube-built stag in Minecraft-like proportions: box body 6 wide 7 tall 16 long, thin two-part legs, long upright neck, box head with a short snout, two tall ears, chunky three-point antlers, short tail, standing pose, plain warm brown colours.

Save picks in `art/concepts/forest_deer/`.

## 4. Files to make

| File | Folder (`assets/` = `custom-mod/src/main/resources/assets/crownfall/`) |
|---|---|
| `forest_deer.bbmodel` | `art/blockbench/` |
| `forest_deer.geo.json` | `assets/geo/` |
| `forest_deer.animation.json` | `assets/animations/` |
| `forest_deer_stag.png`, `forest_deer_doe.png`, `forest_deer_fawn.png` (same layout) | `assets/textures/entity/` |

Model identifier: `forest_deer`. Texture: **64×64** (use the Box UV template; it should fit).

## 5. Model

Read the tables like the Bandit spec: pixels, Y up from the hooves, **Z negative = front** (the head end), `R1..R4` = 1 to 4 units out on the deer's **right**. Build right legs and right ear and antler first, then mirror.

### 5.1 Bone hierarchy

```
root                          pivot 0, 0, 0
├── body                      pivot 0, 16, 0        (the whole trunk; tilts when running)
│   ├── neck                  pivot 0, 18, -7       (base of the neck; bends down to graze)
│   │   └── head              pivot 0, 26, -7       (the code turns this to look around)
│   │       ├── right_ear     pivot R2, 28, -8
│   │       ├── left_ear      pivot L2, 28, -8
│   │       └── antlers       pivot 0, 29, -8.5     (stag only)
│   └── tail                  pivot 0, 18, 8.5
├── front_right_leg           pivot R1.5, 14, -5.5  (shoulder)
│   └── front_right_shin      pivot R1.5, 8, -5.5   (knee)
├── front_left_leg / front_left_shin   (mirrored)
├── back_right_leg            pivot R1.5, 14, 5.5   (hip)
│   └── back_right_shin       pivot R1.5, 8, 5.5    (hock)
└── back_left_leg / back_left_shin     (mirrored)
```

The legs hang from `root`, not `body`, so the body can bob and tilt without the hooves leaving the ground.

### 5.2 Cubes

| Bone | Cube | Size (W×H×D) | From → To | Inflate | Notes |
|---|---|---|---|---|---|
| body | trunk | 6×7×16 | −3..3, 12..19, −8..8 | 0 | Coat on top and sides, cream belly underneath |
| body | chest | 6×4×3 | −3..3, 13..17, −9..−6 | 0.25 | Rounder chest under the neck; cream throat patch |
| neck | neck | 4×9×4 | −2..2, 17..26, −9..−5 | 0 | Rest pose: straight up |
| neck | ruff | 4×5×4 | −2..2, 19..24, −9..−5 | 0.5 | Stag's darker neck ruff (paint it coat-coloured on doe/fawn) |
| head | skull | 4×4×6 | −2..2, 25..29, −13..−7 | 0 | Eyes on the sides, 2 px from the front |
| head | snout | 3×3×3 | −1.5..1.5, 25..28, −16..−13 | 0 | Dark nose on the front face |
| right_ear | ear | 2×4×1 | R1..R3, 28..32, −8.5..−7.5 | 0 | Bone rotated 30° outward; inner face cream |
| left_ear | ear | mirrored | L1..L3 | | Mirror UV |
| antlers | right_beam | 1×7×1 | R1..R2, 29..36, −9..−8 | 0 | Leans 22.5° outward (cube rotation) |
| antlers | right_brow_tine | 1×1×3 | R1..R2, 31..32, −12..−9 | 0 | Points forward |
| antlers | right_top_tine | 1×3×1 | R2..R3, 34..37, −9..−8 | 0 | Leans 22.5° outward |
| antlers | left_* | mirrored | L… | | Mirror UV |
| tail | tail | 2×4×1 | −1..1, 14..18, 8..9 | 0 | Back face coat, **front (inner) face and bottom white** |
| front_right_leg | upper | 3×6×3 | R0..R3, 8..14, −7..−4 | 0 | |
| front_right_shin | shin | 2×8×2 | R0.5..R2.5, 0..8, −6.5..−4.5 | 0 | Bottom 2 rows = dark hoof |
| back_right_leg | thigh | 3×6×4 | R0..R3, 8..14, 3.5..7.5 | 0 | A bit thicker than the front leg |
| back_right_shin | shin | 2×8×2 | R0.5..R2.5, 0..8, 4.5..6.5 | 0 | Bottom 2 rows = dark hoof |
| left legs | (same 4 cubes) | mirrored | L… | | Mirror UV |

About **24 cubes** (budget 70).

**Rest pose:** standing square on all four hooves, neck straight up, head level, ears out at 30°, tail down.

## 6. Texture (64×64, three files, same layout)

| Part | Paint |
|---|---|
| trunk, chest | Coat ramp on top and sides, darkening to ramp 2 along the spine. Belly (bottom face) and the lower 2 rows of the sides cream. Chest front cream (throat patch). Fawn: 2-px cream spots in two rows along each side and one row along the back, spaced 3 px apart. |
| neck, ruff | Coat; cream strip down the front face. Stag ruff: coat ramp 1–2 with ramp 3 streaks (shaggy). Doe/fawn: paint the ruff the same as the neck so it just looks like a thicker neck. |
| skull, snout | Coat, lighter (ramp 4) on the forehead. Eyes: 2×2 on each side (leather ramp 1, one deer-cream 5 highlight pixel). Cream ring around each eye (1 px). Nose: snout front face, leather ramps 1–2. Cream chin. |
| ears | Coat outside, cream inside with a ramp-2 coat edge. |
| antlers | Antler ramp, lighter at the tips (ramp 5 on the last pixel). |
| tail | Coat on the back, **white (deer cream ramp 5) underneath and on the inner face**. |
| legs | Coat, getting darker toward the bottom (ramp 2 on the shins). Hooves: bottom 2 rows of each shin, leather ramp 1–2, the bottom face too. |

## 7. Animations

File: `forest_deer.animation.json`, names start with `animation.forest_deer.`. **Key poses only** (keyframes at the listed times), smooth interpolation, every loop seamless and in place.

| Name | Length | Loop | Used when | Priority |
|---|---|---|---|---|
| `idle` | 4.0 s | Loop | Standing | A |
| `graze` | 3.0 s | Loop | Eating grass | A |
| `walk` | 1.2 s | Loop | Wandering | A |
| `run` | 0.5 s | Loop | Fleeing | A |
| `death` | 1.4 s | Hold on last frame | Killed | A |
| `alert` | 1.0 s | Hold on last frame | Notices the player (just before fleeing) | B |
| `hurt` | 0.3 s | Play once | Hit | B |
| `sleep` | 4.0 s | Loop | At night | B |
| `stag_challenge` | 1.6 s | Play once | Stag only, when a player comes very close | B |

Gait basics (walk and run): a deer's **diagonal pairs** move together: front-right with back-left, front-left with back-right. Shins bend when a leg swings forward (knee lifts) and straighten as the hoof lands.

**`idle`** (loop 4.0 s)
| Time | Pose |
|---|---|
| 0.0 | Rest pose. |
| 1.0 | `right_ear` flicks 25° back, then returns by 1.2. |
| 2.0 | Breathe: `body` up 0.5 px. `head` turns 10° to one side. |
| 2.6 | `tail` flicks up 30°, back down by 2.8. |
| 3.2 | `left_ear` flicks 25° back, returns by 3.4. `head` back to centre. |
| 4.0 | Same as 0.0. |

**`graze`** (loop 3.0 s)
| Time | Pose |
|---|---|
| 0.0 | Head down: `neck` **95° forward-down** (aim for 90–100°, never more), `head` **25° further down** relative to the neck so the face points at the grass with the eyes above the snout. `body` tipped 8° nose-down, `front_right_leg` 12° forward and `front_left_leg` 8° back (legs spread to reach). Snout bottom at y 0 to 3 (grass hides the gap). **Check from the side: the head must be right side up, never upside down under the chest.** |
| 0.6 | Chew: `head` 4° up. |
| 0.9 | `head` back down (bite). |
| 1.5 | Chew again (4° up), `right_ear` flicks. |
| 1.8 | Bite. |
| 2.4 | Takes one step: `front_right_leg` 15° forward and back by 2.7. |
| 3.0 | Same as 0.0. |

**`walk`** (loop 1.2 s, in place)
| Time | Pose |
|---|---|
| 0.0 | `front_right_leg` 20° forward with `front_right_shin` 0°; `back_left_leg` 20° forward. `front_left_leg` 20° back with `front_left_shin` 30° bent; `back_right_leg` 20° back with `back_right_shin` 25° bent (hoof lifting). `neck` bobs 3° forward. |
| 0.3 | Passing: all legs near 0°, the lifted pair's shins bent 35°. `body` up 0.5 px. |
| 0.6 | Mirror of 0.0 (the other diagonal pair forward). `neck` 3° forward. |
| 0.9 | Passing, mirrored. `body` up 0.5 px. |
| 1.2 | Same as 0.0. |

**`run`** (loop 0.5 s, in place): a bounding gallop, the deer seems to fly.
| Time | Pose |
|---|---|
| 0.0 | **Gathered:** both front legs 30° back, both back legs 40° forward (all four hooves under the body), shins bent 20°. `body` tilts 10° nose-down. `tail` straight up 70° (the white flag). |
| 0.15 | **Push off:** back legs 35° back (driving), front legs swinging forward. `body` level, up 1 px. |
| 0.3 | **Stretched (in the air):** front legs 45° forward reaching, back legs 45° back, shins straight. `body` 8° nose-up, up 2 px. `neck` 15° forward. |
| 0.4 | **Landing:** front legs 15° forward, shins bent 15°. `body` 5° nose-down, back to 0 px. |
| 0.5 | Same as 0.0. |
Ears stay pressed 40° back for the whole run.

**`death`** (hold 1.4 s)
| Time | Pose |
|---|---|
| 0.0 | Current pose. |
| 0.4 | Front legs buckle: front shins 90° bent, `root` down 4 px at the front (tilt `body` 15° nose-down), `neck` 30° down. |
| 1.0 | Rolls onto its right side: `root` rotated 90° to the right (it pivots at the hooves' centre), legs stretched 10° out, `neck` and `head` resting on the ground. |
| 1.4 | Hold. |

**`alert`** (hold last frame, 1.0 s)
| Time | Pose |
|---|---|
| 0.0 | Current pose (often `graze`). |
| 0.3 | `neck` snaps up straight, `head` level and turned toward the player, both ears forward (rotated 20° forward). |
| 0.6 | `tail` up 45° (white showing). A front hoof stamps: `front_right_leg` 20° forward and back down by 0.8. |
| 1.0 | Frozen, staring. Hold. |

**`hurt`** (once 0.3 s): `body` jolts 10° away from the hit (to the left), `head` 15° up, ears back 40° at 0.08; back to the start pose by 0.3.

**`sleep`** (loop 4.0 s)
| Time | Pose |
|---|---|
| 0.0 | **Lying down:** `root` down 6 px. All four legs folded under: upper legs 80° back (front) or 80° forward (back), shins bent 150° so they lie flat under the body. `neck` 50° back to the left, `head` resting along the side of the body (rotated 70°). Ears flat back 50°. |
| 2.0 | Breathe: `body` up 0.5 px. |
| 4.0 | Same as 0.0. |
Check from the side that no hoof pokes through the ground and the body rests on y = 0.

**`stag_challenge`** (once 1.6 s; stag only)
| Time | Pose |
|---|---|
| 0.0 | Rest. |
| 0.4 | Head lowered, antlers forward: `neck` 45° forward-down, `head` 30° down. Ears back. |
| 0.6 | Stamp: `front_right_leg` 25° forward, slams down by 0.7. |
| 0.9 | Shake of the antlers: `head` twists 15° left. |
| 1.1 | 15° right. |
| 1.6 | Back to rest (then the code makes him flee). |

## 8. Done when

- [ ] Bone names as in §5.1 (the code uses `head`, `antlers`, the four leg chains, `tail`)
- [ ] Legs hang from `root`; hooves stay on y = 0 in `idle`, `walk` and `graze`
- [ ] Diagonal pairs move together in `walk`; `run` reads as a bound with the white tail up
- [ ] Three textures in one layout; fawn spots; white tail underside on all three
- [ ] Key poses only, exact names/lengths/loop modes; loops seamless and in place
- [ ] Files named and placed as in §4; concept saved

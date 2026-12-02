# Spec: Sky Harpy (T6 Shattered Sky mob)

> Asset #74. A big, noisy, **thieving storm-bird** of the Shattered Sky: a raptor the size of a person, with a crest of storm-blue feathers and a love of anything shiny. It dives at the player, tries to **snatch** something, and flies off laughing. A medium job: a bird body with **two-part wings** that fold and spread.
> Read the Art guide first. **Wings are fine:** this is a bird (the art guide's no-wings rule is about reptiles, armor and people). It's a bird all over: **no human face or arms**, whatever the old stories say about harpies.

## 1. What it is

The sky empire kept great **messenger birds**. When the empire fell they went wild, bred, and got bigger and bolder. Now flocks of sky harpies nest in the Storm Citadel's ruins, and they **steal**: lanterns, bells, cups, anything that glints. Their nests are full of treasure (Spec 72's courtyard).

- **Hostile**, flying, in pairs or threes. They circle, **dive** (a strike with the talons), and sometimes **snatch** an item from the player (the code takes a random item from the hotbar and drops it in the nest; the player gets it back by killing the harpy or searching the nest).
- **Tier:** T6. **Where:** the Shattered Sky (Spec 72), the high mountains of the Overworld at T6+.
- **Size in game:** about **1.5 blocks** tall perched, **3 blocks** wingspan. Hitbox 1.0 × 1.4.
- **Texture:** `sky_harpy.png` (64×64).

## 2. Design

**Silhouette words:** big, hunched, hook-beaked, crested. Perched, it's an **upright raptor** with a big chest, folded wings and a long tail. Flying, it's **a big bird with wide fingered wings**.

| Part | Look |
|---|---|
| Head | A **raptor's head**: a big **hooked beak** (pale gold-grey), sharp bright **yellow eyes** with a dark brow ridge, and a tall **crest** of storm-blue feathers that rises when it's angry. |
| Body | A big chest, **white-grey breast** with dark bars, **storm-blue back**. A ruff of feathers round the neck. |
| Wings | Long, broad, **storm-blue** on top with **white tips** and dark bars, the flight feathers spread like fingers at the ends. Each wing in two parts (inner and outer) so it can fold. |
| Tail | A long fan of barred feathers. |
| Legs | Feathered "trousers" to the ankle, **yellow scaly feet** with dark **talons**. |
| Detail | A **stolen trinket** tied round one leg: a little brass bell on a scrap of ribbon (it took it, it likes the sound). |

**Colours:** harpy feather (new) for the back and wings, storm hair (Spec 71) for the breast, candle flame ramp 3–4 for the eyes and feet, barnacle (Spec 50) ramps 3–5 for the beak, brass for the bell.

### New ramps

| Ramp | 1 darkest | 2 shadow | 3 base | 4 light | 5 highlight |
|---|---|---|---|---|---|
| Harpy feather (storm blue) | `#1C2A44` | `#2A3E62` | `#3C5684` | `#5674A4` | `#7E98C2` |

## 3. Concept prompt

> Creature concept art of a giant thieving storm bird, a raptor the size of a person, perched view and flying view (wings spread, from above and below): a big hooked pale gold-grey beak, sharp bright yellow eyes under a dark brow ridge, a tall crest of storm-blue feathers, a big white-grey barred chest with a feather ruff round the neck, a storm-blue back, long broad storm-blue wings with white tips, dark bars and fingered flight feathers, a long barred fan tail, feathered legs and yellow scaly feet with dark talons, a little brass bell tied to one leg on a scrap of ribbon. Bold, noisy, mischievous. Bright storybook fantasy colours, clear silhouette, blocky shapes that could be made from cubes, plain light background. No human face, no human arms, no skulls, no dragons, no text.

Save picks in `art/concepts/sky_harpy/`.

## 4. Files to make

| File | Folder |
|---|---|
| `sky_harpy.bbmodel` | `art/blockbench/` |
| `sky_harpy.geo.json` | `assets/geo/` |
| `sky_harpy.animation.json` | `assets/animations/` |
| `sky_harpy.png` (64×64) | `assets/textures/entity/` |

## 5. Model

### 5.1 Bone hierarchy

```
root                        pivot 0, 0, 0
├── right_leg               pivot R2, 10, 0
│   └── bell                pivot R2, 5, -1
├── left_leg                pivot L2, 10, 0
└── body                    pivot 0, 10, 0      (perched: tilted 30° back, upright)
    ├── neck                pivot 0, 20, -3
    │   └── head            pivot 0, 23, -4     (the code turns this)
    │       ├── beak        pivot 0, 23, -8
    │       └── crest       pivot 0, 27, -3     (rises when angry)
    ├── right_wing          pivot R4, 19, -1    (the shoulder)
    │   └── right_wing_tip  pivot R16, 19, -1   (the wrist)
    ├── left_wing           pivot L4, 19, -1
    │   └── left_wing_tip   pivot L16, 19, -1
    └── tail                pivot 0, 10, 5
```

### 5.2 Cubes

The wings are modelled **spread** (the flying shape) and **folded** in the rest pose by rotating the bones.

| Bone | Cube | Size (W×H×D) | From → To | Notes |
|---|---|---|---|---|
| body | chest | 8×11×8 | −4..4, 9..20, −5..3 | Barred breast at the front |
| body | back | 7×8×4 | −3.5..3.5, 10..18, 3..7 | |
| neck | ruff | 7×4×6 | −3.5..3.5, 19..23, −5..1 | Feather ruff |
| head | head | 5×5×6 | −2.5..2.5, 22..27, −7..−1 | |
| beak | upper | 3×3×3 | −1.5..1.5, 22..25, −10..−7 | Hooked: add a 1×1×1 hook at the front bottom (y 21..22, z −10..−9) |
| crest | feathers | 1×4×5 | −0.5..0.5, 26..30, −4..1 | A fan of feathers; bone rotated 30° back at rest |
| right_wing / left_wing | inner | 12×1×9 | R4..R16 / L4..L16, 18..19, −4..5 | The inner wing, flat |
| right_wing_tip / left_wing_tip | outer | 12×1×8 | R16..R28 / L16..L28, 18..19, −3..5 | The outer wing; paint the **fingered** feathers at the end (transparent gaps between 4 long feathers) |
| tail | fan | 7×1×10 | −3.5..3.5, 9..10, 5..15 | A flat fan, barred |
| legs | leg | 2×10×2 | R1..R3 / L1..L3, 0..10, −1..1 | Feathered to y 4, then scaly |
| legs | talons | 3×1×4 | R0.5..R3.5 / L0.5..L3.5, 0..1, −3..1 | Toes and dark talons |
| bell | bell | 1×2×1 | R1.5..R2.5, 4..6, −2..−1 | Brass bell on a ribbon |

**About 16 cubes.**

**Rest pose (perched):** `body` tilted 30° back (upright), the wings **folded** along the sides (each `wing` bone rotated so the inner wing hangs down along the body: 80° down and 10° back; each `wing_tip` folded 160° back along the inner wing), the tail pointing down (bone 50° down), the crest laid back.

## 6. Texture (64×64)

| Part | Paint |
|---|---|
| Back, wings top | Harpy feather ramps 2–4 in **feather rows** (overlapping scallops, ramp 2 edges), **white tips** (storm hair 4–5) on the flight feathers, **dark bars** (harpy feather 1) across the wings every 3 px. |
| Wings underside | Storm hair ramps 3–4 with harpy feather 2 bars: paler underneath (players see it from below when it flies over). |
| Breast | Storm hair ramps 3–5 with **dark bars** (harpy feather 2), the ruff fluffy (ramp 5 tips). |
| Head | Harpy feather 3 on top, white-grey cheeks, a **dark brow ridge** (ramp 1) over the eyes. **Eyes** 1×1 candle flame 4 with a ramp-1 pupil and a linen-5 glint: fierce. |
| Beak | Barnacle ramps 3–5, the hook darker (ramp 2), a nostril pixel. |
| Crest | Harpy feather 3–5, the tips lightning ramp 4 (not glowing: just bright). |
| Legs | Feather trousers (storm hair 3), scaly feet candle flame 3–4 with ramp-2 scale lines, **talons** deep stone 1–2. |
| Tail | Barred like the wings, white tip band. |
| Bell | Brass 3–5 on a faded red ribbon (bandit red 3). |

## 7. Animations

File: `sky_harpy.animation.json`. Names start with `animation.sky_harpy.`.

| Name | Length | Loop | Hit time | Priority |
|---|---|---|---|---|
| `perch` | 3.0 s | Loop | — | A |
| `fly` | 0.8 s | Loop | — | A |
| `glide` | 2.0 s | Loop | — | A |
| `dive` | 1.4 s | Play once | 0.90 (the talons strike) | A |
| `snatch` | 1.2 s | Play once | 0.70 (grabs the item) | A |
| `take_off` | 0.8 s | Play once | — | A |
| `death` | 1.6 s | Hold on last frame | — | A |
| `screech` | 1.4 s | Play once | — | B |
| `preen` | 3.0 s | Play once | — | B |

Sounds: `crownfall:entity.sky_harpy.screech`, `.cackle` (a laughing call), `.flap`, `.whoosh`, `.jingle` (the bell).

**`perch`** (loop 3.0 s): sitting upright on a perch: `head` jerks round in quick bird moves (30° right at 0.5, held, 20° left at 1.4, held, back at 2.2: **snap**, don't slide: each turn takes 0.05 s), the tail flicks down 10° at 1.8, the wings shift (5°) at 2.6. Sound: jingle at 1.8.

**`fly`** (loop 0.8 s): `body` level (0°), the wings **beat**: at 0.0 both wings up (60° up, the tips 20° up), at 0.4 down (40° down, the tips 15° down: the tips lag 0.05 s), back up by 0.8. The tail spread (scale X 1.2), the legs tucked back (60° back). `root` bobs 1 px with the beats. Sound: flap at 0.4.

**`glide`** (loop 2.0 s): wings **spread flat** (0°), the tips 10° up (fingers spread), a slow bank: `body` rolls 10° right (0.0–1.0) and 10° left (1.0–2.0), the tail twisting the other way. `head` looks down at the player.

**`dive`** (once 1.4 s, strike at 0.90): 0.0–0.5 the wings **fold back** halfway (40° back, tips 60° back), `body` 50° nose-down: diving; **0.75** pulls up: wings flare wide (60° forward and up), `body` 20° nose-up, the legs **thrust forward** (80° forward) with the talons open; **0.90** strike; 0.9–1.4 beats away (`fly` pose by 1.4). Sound: whoosh at 0.3, screech at 0.75.

**`snatch`** (once 1.2 s, grab at 0.70): like a short dive: 0.4 swoops in low (`body` 30° nose-down), **0.70** the right foot grabs forward (right leg 90° forward, the talons closed), 0.70–1.2 flaps hard away (fast `fly` beats, `body` 20° nose-up). The code shows the stolen item in the talons. Sound: cackle at 0.9.

**`take_off`** (once 0.8 s): from `perch`: crouches (`root` down 2 px, `body` 10° more back) at 0.2, the wings snap open (to 60° up) at 0.3, one big downbeat (40° down) at 0.5 with a jump (`root` up 4 px), into `fly` by 0.8. Sound: flap at 0.5.

**`death`** (hold, 1.6 s): a crumpled fall: the wings fold in (80° down), `body` rolls 90° on Z and tumbles (rotates 180° on X by 1.0), `root` down to the ground by 1.2, lies on its side, one wing half open (40° up). Hold. Feathers are the code's job.

**`screech`** (once 1.4 s): the **crest rises** (crest bone 30° forward, up from laid back) at 0.2, the wings half open (40° out) at 0.3, `head` thrust forward (neck 20° forward) and tilted 10° up, the `beak` bone tilted 15° down (the beak gapes open), held to 1.0, then everything settles. Sound: screech at 0.3.

**`preen`** (once 3.0 s, idle variant): turns its head right round to the right wing (`head` 120° right, 30° down) at 0.4, nibbles (small 5° head bobs at 0.6, 0.8, 1.0, 1.2), shakes all over (`body` ±5° fast, 1.6–2.0, the wings 10° out), settles. Sound: jingle at 1.8.

## 8. Done when

- [ ] Bone names exactly as in §5.1 (the code uses `head`, `crest`, the four wing bones, `tail`)
- [ ] It's a **bird**: no human face or arms; reads from 30 blocks both perched and flying
- [ ] The wings fold neatly in `perch` and spread to 3 blocks in `glide`; the tips lag behind the beats
- [ ] The bell on its leg; the crest rises in `screech`
- [ ] All A, then B animations; files named and placed as in §4; concepts saved; art guide §8 checklist ticked

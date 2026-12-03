# Spec: The Void Sovereign (T7 optional boss)

> Asset #83. The **Hollow Emperor's herald**, waiting on the outer End islands: a tall floating figure in a royal herald's robes with **a starry void where his face should be**, carrying the Emperor's banner. An optional boss, but the hardest one before the end: its fight is **everything together**. A floating body (no legs to animate) with lots of floating parts.
> Read the Art guide first, the Hollow Emperor (Spec 84: whose voice this is) and the Hollow Host (Spec 40). **Glow textures are allowed** (T7). **No wings, no halo.**

## 1. What it is

**Lord Ostrin** was the **Royal Herald**: the man who read the king's words aloud to the kingdom. On the day of the bargain he read the king's oath to the people, and the oath took him too. Now he has **no face and no voice of his own**: only the Emperor's proclamations, echoing out of the void inside his hood. He waits at the edge of the world to announce the Emperor to anyone who comes.

His fight is **everything together**: he calls up **echoes** of earlier lessons one after another (a dodge pattern, a block pattern, adds, hazards, weak points, darkness, platforms) by reading them off his **proclamation scroll**. Each phase is a new page.

**His story (show it in the art):** his **herald's tabard** still shows the **old royal sun** (the Crown of Dawn's sign), **not** the Hollow Crown: he never changed it. And on his belt is a **little bell**, the town-crier's hand bell he rang before every announcement. When he dies, the void in his hood clears to a plain, tired face, he rings the bell once, and says: *"Hear ye. The king is... the king is gone. Go home."*

- **Tier:** T7 optional. **Where:** the outer End islands (his arena build comes in a later builders pack).
- **Size in game:** about **4 blocks** tall (64 px) **floating** 1 block off the ground. Hitbox 1.8 × 4.0.
- **Three phases** (each a page of the scroll): 100–66 %, 66–33 %, 33–0 %.
- **Textures:** `void_sovereign.png` (128×128), `void_sovereign_glow.png`, `void_sovereign_ostrin.png` (his face at death, same layout).

## 2. Design

**Silhouette words:** tall, narrow, floating, ceremonial. From 40 blocks: **a tall robed figure with no legs, a deep hood, a tall banner-staff and a scroll unrolling down to the ground**.

| Part | Look |
|---|---|
| Hood | A deep **herald's hood** with a gold-edged rim; inside, **no face**: a **starry void** (end violet with tiny white stars), with two faint **gold points** for eyes. |
| Body | A long **herald's tabard** over a robe, the **old royal sun** on the chest (gold on faded blue), long sleeves; the robe **ends in tatters** that fade into the void (no legs). |
| Hands | Long gloved hands. |
| Staff | A tall **herald's staff** with the **Emperor's banner** (purple with the Hollow Crown) hanging from a crossbar. |
| Scroll | A long **proclamation scroll** unrolling from his left hand down to the ground, words drawn as lines (no real letters). |
| Floating parts | **Four tablets** (stone slabs with the royal sun carved) floating round him; he uses them as shields and missiles. |
| Bell | A brass hand bell on his belt. |

**Colours:** end violet for the void and the robe's shadow, faded crown blue and royal purple for the tabard and robe, crown gold for the trim, linen for the scroll, deep stone for the tablets, eclipse gold (Spec 84) for the eyes (glow).

## 3. Concept prompt

> Character concept art of a tall floating faceless royal herald boss at the edge of the void, front, side and back views. A deep herald's hood with a gold rim and no face inside, only a starry violet void with two faint gold points for eyes. A long herald's tabard showing an old royal sun in gold on faded blue over a purple robe with long sleeves, the robe ending in tatters that fade into the void with no legs. Long gloved hands, a tall herald's staff with a purple banner showing a crown with an empty hole, a long proclamation scroll unrolling from his left hand to the ground, a small brass hand bell on his belt, four stone tablets carved with a sun floating around him. Ceremonial, eerie, lonely. Bright storybook fantasy colours, violet and gold, clear readable silhouette, blocky shapes that could be built from cubes, plain light background. No wings, no halo, no skulls, no tentacles, no dragons, no text.

Save picks in `art/concepts/void_sovereign/`.

## 4. Files to make

| File | Folder |
|---|---|
| `void_sovereign.bbmodel` | `art/blockbench/` |
| `void_sovereign.geo.json` | `assets/geo/` |
| `void_sovereign.animation.json` | `assets/animations/` |
| `void_sovereign.png`, `void_sovereign_glow.png`, `void_sovereign_ostrin.png` (128×128) | `assets/textures/entity/` |

## 5. Model

### 5.1 Bone hierarchy

```
root                        pivot 0, 0, 0
└── body                    pivot 0, 30, 0      (floats; bobs)
    ├── robe                pivot 0, 30, 0      (the long robe; sways)
    │   └── robe_tatters    pivot 0, 14, 0
    ├── bell                pivot L5, 30, -3
    ├── head                pivot 0, 52, 0      (the hood; the code turns it)
    │   └── void_face       pivot 0, 56, -4     (the plane inside the hood)
    ├── right_upper_arm     pivot R7, 50, 0
    │   └── right_forearm   pivot R8, 42, 0
    │       └── staff       pivot R8, 34, -1
    │           └── banner  pivot R8, 66, -1
    ├── left_upper_arm      pivot L7, 50, 0
    │   └── left_forearm    pivot L8, 42, 0
    │       └── scroll      pivot L8, 34, -2
    ├── tablet_1            pivot R16, 44, -6   (the floating tablets orbit)
    ├── tablet_2            pivot L16, 44, -6
    ├── tablet_3            pivot R16, 40, 8
    └── tablet_4            pivot L16, 40, 8
```

### 5.2 Cubes

| Bone | Cube | Size (W×H×D) | From → To | Notes |
|---|---|---|---|---|
| body | torso | 12×18×7 | −6..6, 34..52, −3.5..3.5 | The tabard front with the sun |
| robe | robe | 14×20×9 | −7..7, 14..34, −4.5..4.5 | Long |
| robe_tatters | tatters | 12×12×7 | −6..6, 2..14, −3.5..3.5 | Ragged, fading (transparent notches) |
| bell | bell | 2×3×2 | L4..L6, 27..30, −4..−2 | Brass |
| head | hood | 10×11×10 | −5..5, 51..62, −5..5 | Deep hood, the front open |
| void_face | face | 7×7×0 | −3.5..3.5, 53..60, −4.1..−4.1 | The starry void with two gold eyes; swapped to Ostrin's face at death |
| arms | sleeve | 5×10×5 | R6..R11 / L6..L11, 42..52, −2.5..2.5 | Wide sleeves |
| forearms | forearm | 4×9×4 | R6.5..R10.5 / L6.5..L10.5, 33..42, −2..2 | Gloved hands at the bottom |
| staff | shaft | 1×56×1 | R8..R9, 10..66, −2..−1 | Tall |
| banner | crossbar | 10×1×1 | R3.5..R13.5, 66..67, −2..−1 | |
| banner | flag | 9×14×0 | R4..R13, 52..66, −1.5..−1.5 | Purple, the Hollow Crown |
| scroll | roll | 2×2×4 | L7..L9, 32..34, −4..0 | The rolled top in his hand |
| scroll | sheet | 3×32×0 | L6.5..L9.5, 2..34, −2..−2 | Unrolling to the ground, lines of writing |
| tablets 1–4 | tablet | 6×8×1 | centred on each pivot | Stone slabs with a carved sun |

**About 20 cubes.**

**Rest pose:** floating upright, the staff planted (the banner high), the scroll hanging from the left hand, the tablets either side.

## 6. Texture (128×128)

| Part | Paint |
|---|---|
| Void face | End violet ramps 1–3 with **tiny stars** (linen 5 single pixels, about 12), two **gold eyes** (eclipse gold 4–5, 1×1 each, glow). |
| Hood | Royal purple ramps 1–3, the rim crown gold 3–5. Inside the hood's opening: end violet 1. |
| Tabard | Faded crown blue ramps 2–4, the **old royal sun** (crown gold 3–5, a circle with rays) in the middle, gold trim. |
| Robe | Royal purple ramps 1–4, folds, fading at the tatters into end violet 1–2 with dithered gaps. |
| Gloves | Leather 1–2. |
| Staff and banner | Staff dark wood with gold bands; the flag royal purple with the **Hollow Crown** (dull gold, the empty hole). |
| Scroll | Linen 3–5, **lines of writing** (hollow steel 2 dashes, no real letters), a red wax seal at the top. |
| Tablets | Deep stone 2–4, a carved **sun** (ramp 1 inset), chipped. |
| Bell | Brass 3–5. |

**Glow:** the eyes, the stars. **Ostrin texture** (`_ostrin.png`, same layout): the `void_face` area painted as a **plain, tired man's face** (skin A, short grey hair at the edges, kind eyes), no stars; everything else the same. No glow for it.

## 7. Animations

File: `void_sovereign.animation.json`. Names start with `animation.void_sovereign.`. Hit times exact. **Wind-ups at least 0.6 s.**

| Name | Length | Loop | Hit times | Punish window | Priority |
|---|---|---|---|---|---|
| `idle` | 3.0 s | Loop | — | — | A |
| `glide` | 2.0 s | Loop | — | — | A |
| `proclaim` | 2.4 s | Play once | 1.20 (the code starts the next "echo") | 1.30–2.30 | A |
| `tablet_volley` | 2.0 s | Play once | 0.90, 1.10, 1.30, 1.50 (each tablet flies) | 1.60–1.90 | A |
| `staff_strike` | 1.6 s | Play once | 0.95 | 1.05–1.50 | A |
| `tablet_wall` | 2.0 s | Loop | — (blocks from the front) | — | A |
| `turn_the_page` (phase change) | 3.0 s | Play once | — (can't be hurt) | — | B |
| `death` | 8.0 s | Hold on last frame | — | — | A |

Sounds: `crownfall:entity.void_sovereign.proclaim` (an echoing voice, the coder adds lines), `.bell`, `.whoosh`, `.page`, `.last_words`.

**`idle`** (loop 3.0 s): floats and **bobs** (`body` up 1 px at 1.5), the robe tatters sway (±5°, slow), the tablets orbit slowly (each moves round its pivot in a 2-px circle), the scroll sways 3°, the banner stirs.

**`glide`** (loop 2.0 s): leans forward 15°, the robe streaming back 20°, the tablets trailing.

**`proclaim`** (once 2.4 s, at 1.20): rings the **bell** with the left hand (the scroll held under the arm; the `bell` moved to the hand at 0.4, rung at 0.6 and 0.8: ±20°), then lifts the scroll and reads (`left_upper_arm` 70° forward, `head` 15° down) at 1.0; at **1.20** the code starts the echo. Sound: bell at 0.6, proclaim at 1.2.

**`tablet_volley`** (once 2.0 s): points the staff (right arm 90° forward) at 0.6; the tablets fly at the player one by one (each forward 30 px at its hit time, back by 1.9). Sound: whoosh at each.

**`staff_strike`** (once 1.6 s, hit 0.95): the staff raised (right arm 150° up) at 0.7, **0.95** brought down in front like a herald's knock (right arm 50° forward).

**`tablet_wall`** (loop 2.0 s): the four tablets gather in front of him in a 2×2 wall (each moves to the front: z −10, at heights 36 and 46), slowly pulsing forward 1 px.

**`turn_the_page`** (once 3.0 s): he unrolls the scroll further (`scroll` bone 10° down, the sheet scale Y 1.2), `head` tilts, the robe flares (tatters 30° out), the tablets spin once (360° on Y). Sound: page at 1.0.

**`death`** (hold, 8.0 s): **the void clears.** The code swaps to the Ostrin texture at 3.0 and plays the last line at 5.0.

| Time | Pose |
|---|---|
| 0.0 | The tablets **fall** (each drops 40 px by 1.0 and lies flat). |
| 1.00 | He sinks to the ground (`root` down 16 px: the tatters touch the floor), the staff and banner lean and fall (the `staff` bone tips 90° by 2.0). |
| 3.00 | Ostrin's face (the code). `head` lifts 10°. |
| 4.00 | He takes the bell (left hand, the scroll drops) and rings it **once** (±20° at 4.5). |
| 5.00 | The last line. |
| 8.0 | Hold. |

## 8. Done when

- [ ] Bone names exactly as in §5.1 (the code uses `head`, `void_face`, `bell`, `staff`, `scroll`, `tablet_1` to `tablet_4`)
- [ ] The silhouette: the tall hood, the banner-staff and the long scroll from 40 blocks; no legs, no wings, no halo, no tentacles
- [ ] The **old royal sun** on his tabard (not the Hollow Crown); the bell; the Ostrin face texture
- [ ] Wind-ups at least 0.6 s; hit times exact
- [ ] All A, then B animations; files named and placed as in §4; concepts saved; art guide §8 checklist ticked

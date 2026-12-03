# Spec: The Gilded Colossus (T5 optional boss, with a T7 Ascended texture)

> Asset #81. A **giant gold-and-marble statue** of the sky empire that still guards its broken ruins: slow, huge, and nearly unbreakable except at its **glowing weak points**. Its fight teaches **weak-point targeting**. The biggest creature in the pack after the Sky Whale, but a simple body: a statue doesn't need much acting. It also gets an **Ascended** texture for its T7 rematch.
> Read the Art guide first, the Shattered Sky blocks (Spec 76: it's made of the same materials) and the Storm Citadel (Spec 72). **Glow textures are allowed.**

## 1. What it is

The sky empire built **colossi** to guard its cities: statues of their heroes, 8 blocks tall, moved by a **skyglass heart**. When the empire fell, one kept guarding the outer ruins. It doesn't know the city is gone. It only knows its order: *let no one pass*.

Its fight **teaches weak points**: its marble and gold shrug off most damage. Four **skyglass weak points** glow on its body (the **left knee**, the **right shoulder**, the **back** and, once its chest plate falls off, the **heart**). Hitting a weak point cracks it; when all are cracked, it falls.

**Its story (show it in the art):** the statue shows a **sky-folk hero holding out an open hand**, as if welcoming people. It was a statue of **welcome**. Now that open hand is the one it swats players with.

- **Tier:** T5 optional (and a T7 Ascended version). **Where:** the Shattered Sky's outer ruins (its arena build comes in a later builders pack).
- **Size in game:** about **8 blocks** tall (128 px). Hitbox 4.0 × 7.8. Slow.
- **Two phases:** phase 1 (100 % to 50 %) **the guardian**: three weak points; phase 2 (50 % to 0 %) **the heart**: the chest plate falls off and the heart is exposed.
- **Textures:** `gilded_colossus.png` (256×256), `gilded_colossus_glow.png`, `gilded_colossus_ascended.png` and `gilded_colossus_ascended_glow.png` (same layout).

## 2. Design

**Silhouette words:** colossal, noble, cracked. From 60 blocks: **a giant statue of a cloaked hero with one arm held out, open-handed, and one holding a long spear**.

| Part | Look |
|---|---|
| Head | A calm, noble **marble face** (the sky-folk hero) with blank statue eyes that glow **skyglass**, short marble curls, a **gold laurel** round the head. |
| Body | A **marble cloak** draped over one shoulder (carved folds), **gold armor** under it (a cuirass with a **sun** of spirals), and a **chest plate** over the heart that falls off in phase 2. |
| Arms | The **left arm** held out, **open hand** (welcome); the **right** holding a long **marble spear** with a gold head. |
| Legs | Thick marble legs, gold greaves, sandals; standing on a **round plinth** (part of the model: it moves with it). |
| Weak points | Round **skyglass crystals** set into the gold at the left knee, the right shoulder and the middle of the back, each 4×4, with gold rims. The **heart**: a big skyglass crystal (8×8) under the chest plate. |
| Damage | Cracks, chips, **moss** in the folds, a small bird's nest on one shoulder. |

**Colours:** sky marble (Spec 76) for the marble, Sunforged gold (Spec 56) for the gold, skyglass (Spec 56) for the weak points (glow), moss.

**Ascended texture (T7):** the same statue **corrupted by the void**: the marble turned **dark violet** (end violet ramps), the gold turned **crown gold** darkened, the weak points **royal purple** glowing, cracks with violet light. Use it only as a recolour: the same layout, the same cracks.

## 3. Concept prompt

> Creature concept art of a colossal living statue guardian of a fallen sky empire, front, side and back views: a giant noble hero statue of pale blue-white marble and gold, a calm face with blank glowing pale cyan statue eyes, short marble curls and a gold laurel wreath, a carved marble cloak draped over one shoulder, gold armor underneath with a sun made of spirals, a separate chest plate over its heart. The left arm held out with an open welcoming hand, the right holding a long marble spear with a gold head. Thick marble legs with gold greaves, standing on a round plinth. Round glowing pale cyan crystals set in gold rims at the left knee, the right shoulder and the middle of the back. Cracks, chips, moss in the folds, a small bird's nest on one shoulder. Majestic, ancient, a little sad. Bright storybook fantasy colours, blocky shapes that could be built from cubes, plain light background. No wings, no halo, no skulls, no dragons, no text.

Save picks in `art/concepts/gilded_colossus/`.

## 4. Files to make

| File | Folder |
|---|---|
| `gilded_colossus.bbmodel` | `art/blockbench/` |
| `gilded_colossus.geo.json` | `assets/geo/` |
| `gilded_colossus.animation.json` | `assets/animations/` |
| `gilded_colossus.png`, `gilded_colossus_glow.png`, `gilded_colossus_ascended.png`, `gilded_colossus_ascended_glow.png` (256×256) | `assets/textures/entity/` |

## 5. Model

### 5.1 Bone hierarchy

```
root                          pivot 0, 0, 0
├── plinth                    pivot 0, 0, 0       (moves with it: it slides on it)
├── right_thigh               pivot R8, 56, 0
│   └── right_shin            pivot R8, 30, -1
├── left_thigh                pivot L8, 56, 0
│   └── left_shin             pivot L8, 30, -1
│       └── weak_knee         pivot L8, 30, -9    (the code hides it when cracked; a cracked version is painted under it)
└── body                      pivot 0, 56, 0
    ├── cloak                 pivot L4, 92, 6
    ├── chest_plate           pivot 0, 80, -10    (falls off in phase 2)
    ├── heart                 pivot 0, 80, -9
    ├── weak_back             pivot 0, 80, 10
    ├── head                  pivot 0, 96, 0      (the code turns this)
    ├── right_upper_arm       pivot R18, 92, 0
    │   ├── weak_shoulder     pivot R18, 96, 0
    │   └── right_forearm     pivot R19, 74, 0
    │       └── spear         pivot R19, 58, -1
    └── left_upper_arm        pivot L18, 92, 0
        └── left_forearm      pivot L19, 74, 0
            └── left_hand     pivot L19, 58, 0
```

### 5.2 Cubes

| Bone | Cube | Size (W×H×D) | From → To | Notes |
|---|---|---|---|---|
| plinth | plinth | 40×6×40 | −20..20, 0..6, −20..20 | Round-ish: add 4 corner cubes to make an octagon. Marble, a gold band |
| right_thigh | thigh | 13×26×13 | R1.5..R14.5, 30..56, −6.5..6.5 | Marble |
| right_shin | shin | 12×24×12 | R2..R14, 6..30, −7..5 | Gold greave front |
| right_shin | foot | 12×4×6 | R2..R14, 6..10, −13..−7 | Sandal |
| left legs | (same 3 cubes) | mirrored | | Mirror UV |
| weak_knee | crystal | 5×5×2 | L5.5..L10.5, 28..33, −10..−8 | Skyglass in a gold rim |
| body | torso | 30×36×18 | −15..15, 56..92, −9..9 | Gold cuirass, the spiral sun |
| chest_plate | plate | 16×16×2 | −8..8, 72..88, −11..−9 | Gold, with the spiral sun |
| heart | crystal | 9×9×1 | −4.5..4.5, 75.5..84.5, −9.5..−8.5 | Under the plate |
| weak_back | crystal | 5×5×2 | −2.5..2.5, 77.5..82.5, 9..11 | |
| cloak | cloak | 20×44×3 | R6..L14, 46..92, 9..12 | Marble folds over the left shoulder and down the back |
| head | head | 16×18×16 | −8..8, 92..110, −8..8 | The noble face; laurel painted, plus a 17×2×17 gold band (inflate 0) for the laurel |
| right_upper_arm | arm | 10×18×10 | R15..R25, 74..92, −5..5 | |
| weak_shoulder | crystal | 5×5×2 | R17.5..R22.5, 90..95, −6..−4 | On the front of the shoulder |
| right_forearm | forearm | 10×18×10 | R15..R25, 56..74, −5..5 | The hand at the bottom |
| spear | shaft | 3×110×3 | R18..R21, 4..114, −3..0 | Marble, **upright** at rest |
| spear | head | 3×14×7 | R18..R21, 114..128, −5..2 | Gold leaf blade |
| left arm | (same 2 cubes) | mirrored | | |
| left_hand | hand | 10×4×12 | L15..L25, 54..58, −10..2 | The **open hand**, palm up; fingers painted |

**About 30 cubes** (budget 160). Add detail cubes: cloak folds, the bird's nest on the right shoulder (4×2×4), moss clumps.

**Rest pose:** standing on the plinth, the left arm held out forward and a little to the side (`left_upper_arm` 70° forward, 20° out), palm up; the spear upright in the right hand.

## 6. Texture (256×256)

| Part | Paint |
|---|---|
| Marble | Sky marble ramps 2–5, carved folds on the cloak (long ramp 2 lines with ramp 5 edges), **cracks** (ramp 1) and **chips** (a ramp 2 shadow and a ramp 4 broken edge), **moss** (moss 2–3) in the deepest folds. |
| Gold | Sunforged gold ramps 2–5, **spirals** (Spec 76's style), worn bright on the edges. |
| Face | Marble, calm, noble; the **eyes** blank and glowing (skyglass 4–5). |
| Weak points | Skyglass ramps 2–5, facets, a ramp-5 sparkle, a gold rim. Paint a **cracked** version of each weak point (skyglass with ramp-1 cracks, dimmer) in a free area of the texture (**delivered** cracked offsets, the same in both textures: knee 90,60; shoulder 80,67; back 94,67; heart 80,74): the code swaps the UV when each one cracks. Say where in your hand-off note. |
| Nest | Sticks (leather 2), a few white eggs (linen 5). |

**Glow:** the eyes and the weak points (the uncracked ones; the cracked ones glow less: only 1–2 pixels). **Ascended** textures: as §2.

## 7. Animations

File: `gilded_colossus.animation.json`. Names start with `animation.gilded_colossus.`. Hit times exact. **Every attack has a wind-up of at least 0.8 s** (it's slow and huge).

| Name | Length | Loop | Hit times | Punish window | Phase | Priority |
|---|---|---|---|---|---|---|
| `idle` | 4.0 s | Loop | — | — | 1 and 2 | A |
| `walk` | 3.0 s | Loop | — | — | 1 and 2 | A |
| `palm_slam` | 2.4 s | Play once | 1.40 | 1.50–2.30 | 1 and 2 | A |
| `spear_thrust` | 2.2 s | Play once | 1.30 | 1.40–2.10 | 1 and 2 | A |
| `stomp` | 2.0 s | Play once | 1.20 (shockwave) | 1.30–1.90 | 1 and 2 | A |
| `crack_stagger` | 2.0 s | Play once | — | 0.00–2.00 (open) | 1 and 2 (a weak point cracks) | A |
| `death` | 6.0 s | Hold on last frame | — | — | 2 | A |
| `heart_bared` (phase change) | 3.0 s | Play once | — (can't be hurt) | — | 1 → 2 | B |
| `spin_sweep` | 3.0 s | Play once | 1.60 | 1.70–2.90 | 2 | B |

Sounds: `crownfall:entity.gilded_colossus.step` (stone), `.grind`, `.slam`, `.crack`, `.hum` (the heart).

**`idle`** (loop 4.0 s): almost still: a slow **grinding** turn of the head (10° left at 1.5, back at 3.0), the welcoming hand open. Sound: hum at 0.0.

**`walk`** (loop 3.0 s): the statue **slides on its plinth** (the legs don't walk: the code moves it); `body` sways ±3°, the plinth grinds (`root` shakes 0.5 px at 0.0 and 1.5). Sound: grind at 0.0.

**`palm_slam`** (once 2.4 s, hit 1.40): the open left hand lifts high (left arm 150° up) by 1.0, holds, **1.40** slams flat on the ground in front (left arm 50° forward and down, `body` 20° forward); the hand rests on the ground 1.50–2.30 (players can climb on and hit the shoulder).

**`spear_thrust`** (once 2.2 s, hit 1.30): the spear drawn back (right arm 30° back, `body` 20° right) by 1.0, **1.30** a long thrust forward (right arm 90° forward); stuck 1.40–2.10.

**`stomp`** (once 2.0 s, hit 1.20): lifts the right leg off the plinth (thigh 40° forward) by 0.9, **1.20** stamps (the code makes a shockwave); `body` shudders 1.30–1.90.

**`crack_stagger`** (once 2.0 s): a weak point cracks (the code swaps it): the body lurches toward that side (`body` 15°), one knee buckles (the left shin 20° back), it slowly straightens by 2.0. Sound: crack at 0.0.

**`heart_bared`** (once 3.0 s): it grips its own chest plate with the left hand (left arm 80° forward and 60° in) at 1.0, **tears it off** at 2.0 (the `chest_plate` bone moves forward 10 px and falls to the ground, rotated 90°, by 2.6), the heart blazing. Sound: crack at 2.0, hum at 2.2.

**`spin_sweep`** (once 3.0 s, hit 1.60): the spear held level and the whole statue **turns** on its plinth (`body` 360° on Y from 1.0 to 2.4); dizzy 1.70–2.90.

**`death`** (hold, 6.0 s): the heart **cracks** (the code), it drops the spear (falls flat by 1.5), kneels (`root` down 20 px, both thighs 60° forward) by 3.0, and **holds out its open hand** one last time (left arm 70° forward, palm up) toward the player at 4.0, `head` bowed 15°. Hold. The code turns the eyes off.

## 8. Done when

- [ ] Bone names exactly as in §5.1 (the code uses `head`, the four weak-point bones, `chest_plate`, `heart`, `spear`, `left_hand`)
- [ ] It reads as a **welcoming statue**, even mid-fight: the open hand; no wings or halo
- [ ] The weak points glow and stand out from 30 blocks; their cracked versions are painted
- [ ] The Ascended textures on the same layout
- [ ] Every attack's wind-up at least 0.8 s; hit times exact
- [ ] All A, then B animations; files named and placed as in §4; concepts saved; art guide §8 checklist ticked

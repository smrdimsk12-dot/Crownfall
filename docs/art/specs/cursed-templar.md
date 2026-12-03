# Spec: Cursed Templar (T2 cathedral mob, 2 variants)

> Asset #10. The regular enemy of the **Ruined Cathedral**: the Fallen Paladin's brothers-in-arms, now **empty suits of armor moved by the curse**. Player-sized, so it's quicker than a boss, and it reuses the Paladin's look and colours. New trick: it **falls apart into a pile** when it dies and **pulls itself together** when it rises.
> Read the Art guide first. Uses the Knightsteel, heraldic blue and cursed tarnish ramps from Spec 8.

## 1. What it is

When the curse came, the knights of the Paladin's order died holding the cathedral. Their bodies are long gone; their **armor still stands guard**. In the cathedral, piles of old armor lie in the aisles. When the player walks past, some of them **rise**. They fight like trained knights: they block with shields and strike in rhythm, so they're practice for the Paladin's parry lesson.

- **Tier:** T2. **Where:** the Ruined Cathedral (Spec 13), and later the Hollow Host camps.
- **Size in game:** a player's size: **2 blocks** tall (32 px), hitbox 0.6 × 1.95.
- **One model, two variants** (one texture, gear bones toggled by the code):

| Variant | Shown gear bones | Fights with |
|---|---|---|
| Shieldbearer | `sword`, `shield` | Arming sword and a small heater shield. Blocks from the front: hit it from the side or wait for its strike |
| Halberdier | `halberd` | A halberd: long sweeping hits and a thrust. No shield, longer reach |

- **Texture:** one `cursed_templar.png`, **64×64**. (Both variants wear the same armor.)

## 2. Design

**Silhouette words:** upright, empty, haunted, disciplined. From 20 blocks you must see: **a knight with nothing inside the helmet**.

| Part | Look |
|---|---|
| Helm | A simple **bucket helm** (smaller and plainer than the Paladin's great helm), eye slit and breathing holes. Through the slit: **only darkness** (tarnish ramp 1), with **two dull ash pixels** where eyes would be. No glow. |
| Torso | Plate breastplate over a heraldic blue surcoat with a small pale sun, **tarnish veins** like the Paladin's but heavier: these men lost. |
| Gaps | Where the armor pieces meet (neck, waist, elbows, knees) there's **nothing**: paint those faces tarnish ramp 1 with a few ash-grey wisps (tarnish ramp 4). That's what sells "empty". |
| Arms and legs | Plate pieces with dark gaps at the elbows and knees. |
| Shield | A small **heater shield** (flat top, pointed bottom), blue with a pale sun, half tarnished. |
| Halberd | A long pole (wood) with an axe blade, a spike on top and a hook on the back, tarnished steel. |

**Colours:** Knightsteel (tarnished: mostly ramps 1–4, ramp 5 only on edges the curse hasn't reached), heraldic blue (faded one step), cursed tarnish (a lot), linen for the sun.

**Don't:** bones or skeletons inside, glowing eyes, ghost faces, blood. **Empty** is scarier and fits the "show, don't tell" rule.

## 3. Concept prompts

**Image generator:**

> Concept art of an empty suit of medieval knight's armor moving on its own, haunted by a slow curse, front and back views, two versions: one with an arming sword and a small blue heater shield with a pale sun, one with a long halberd. Simple bucket helmet with an eye slit showing only darkness and two dull grey points of light, polished silver-blue plate armor spotted and veined with black-green tarnish, a faded heraldic blue surcoat with a small pale sun, dark empty gaps at the neck, elbows, waist and knees where no body is. Sad and eerie but colourful, storybook fantasy style, clear silhouette, blocky shapes that could be made from cubes, plain light background. No skeletons, no glowing eyes, no blood, no dragons, no text.

**Tripo3D:**

> Blocky cube-based empty knight armor, Minecraft player proportions (head 8x8x8, body 8x12x4, arms and legs 4x12x4), bucket helmet with eye slit, breastplate, surcoat, plate arms and legs with gaps at the joints, arming sword and small heater shield, standing pose, plain colours.

Save picks in `art/concepts/cursed_templar/`.

## 4. Files to make

| File | Folder |
|---|---|
| `cursed_templar.bbmodel` | `art/blockbench/` |
| `cursed_templar.geo.json` | `assets/geo/` |
| `cursed_templar.animation.json` | `assets/animations/` |
| `cursed_templar.png` (64×64) | `assets/textures/entity/` |

## 5. Model

Pixels, Y up, Z negative = front, R/L = the character's sides. Player proportions, like the Bandit.

**Important for the collapse:** every armor piece is its **own bone** so it can fall separately. The arms are split at the elbow and the legs at the knee.

### 5.1 Bone hierarchy

```
root                          pivot 0, 0, 0
├── right_thigh               pivot R2, 12, 0
│   └── right_shin            pivot R2, 6, 0
├── left_thigh                pivot L2, 12, 0
│   └── left_shin             pivot L2, 6, 0
└── body                      pivot 0, 12, 0
    ├── fauld                 pivot 0, 12, 0       (the plate skirt at the waist)
    ├── helm                  pivot 0, 24, 0       (the code turns this to look at the player)
    ├── right_upper_arm       pivot R5, 22, 0
    │   └── right_forearm     pivot R6, 17, 0      (elbow)
    │       ├── sword         pivot R6, 13, 0      (grip)
    │       └── halberd       pivot R6, 13, 0
    └── left_upper_arm        pivot L5, 22, 0
        └── left_forearm      pivot L6, 17, 0
            └── shield        pivot L6, 14, -3     (grip behind the shield)
```

### 5.2 Cubes

| Bone | Cube | Size (W×H×D) | From → To | Inflate | Notes |
|---|---|---|---|---|---|
| right_thigh | cuisse | 4×6×4 | R0..R4, 6..12, −2..2 | 0.25 | Plate; bottom face is a dark gap |
| right_shin | greave | 4×6×4 | R0..R4, 0..6, −2..2 | 0.25 | Plate with a knee cop on the front top |
| right_shin | sabaton | 4×2×5 | R0..R4, 0..2, −3..2 | 0.5 | Pointed toe |
| left_thigh / left_shin | (same 3 cubes) | mirrored | L0..L4 | | Mirror UV |
| body | breastplate | 8×12×4 | −4..4, 12..24, −2..2 | 0.25 | Top face: dark gap (the empty neck) |
| body | surcoat | 8×10×4 | −4..4, 12..22, −2..2 | 0.5 | Blue cloth over the plate, sun on the front |
| fauld | skirt | 8×3×4 | −4..4, 9..12, −2..2 | 0.75 | Plate skirt over the hips |
| helm | helm | 8×9×8 | −4..4, 24..33, −4..4 | 0.25 | Bucket helm; the bottom face is the dark empty neck |
| right_upper_arm | rerebrace | 4×5×4 | R4..R8, 17..22, −2..2 | 0.25 | |
| right_upper_arm | pauldron | 5×3×5 | R4..R9, 21..24, −2.5..2.5 | 0.25 | Small round pauldron |
| right_forearm | vambrace | 4×6×4 | R4..R8, 11..17, −2..2 | 0.25 | Gauntlet painted on the bottom 3 rows |
| left_upper_arm / left_forearm | (same 3 cubes) | mirrored | L4..L9 | | Mirror UV |
| sword | grip | 1×1×3 | R5.5..R6.5, 12.5..13.5, −1..2 | 0 | Points forward |
| sword | guard | 5×1×1 | R3.5..R8.5, 12.5..13.5, −2..−1 | 0 | Cross guard |
| sword | blade | 1×2×11 | R5.5..R6.5, 12..14, −13..−2 | 0 | |
| halberd | pole | 1×1×30 | R5.5..R6.5, 12.5..13.5, −18..12 | 0 | Held in the middle; 18 px forward, 12 px back |
| halberd | axe | 1×6×4 | R5.5..R6.5, 10..16, −18..−14 | 0 | Axe blade on the right side of the tip (paint a curve) |
| halberd | spike | 1×1×4 | R5.5..R6.5, 12.5..13.5, −22..−18 | 0 | |
| halberd | hook | 1×2×2 | R5.5..R6.5, 14..16, −16..−14 | 0 | Back hook (top) |
| shield | shield | 8×9×1 | L2..L10, 10..19, −4..−3 | 0 | Heater shield in front of the hand, facing forward; paint the bottom 3 rows as a point |

That's about **28 cubes** (budget 60).

**Rest pose:** standing at attention, arms down, sword forward out of the fist, shield in front of the left hand facing forward (follow the **upright rule** from the Pack 3 fix list: the shield stays within 15° of upright in every pose). The halberd lies along the Z axis in rest pose (point forward).

## 6. Texture (`cursed_templar.png`, 64×64)

| Part | Paint |
|---|---|
| helm | Knightsteel, tarnished from the bottom up (veins reaching the eye slit). **Eye slit** 6×1 at row 3 of the front: tarnish ramp 1 with **two ash pixels** (tarnish ramp 5). Breathing holes below: 2 rows of 3 dots. **Bottom face** (the neck opening): tarnish ramp 1 with 2–3 tarnish ramp 4 wisps. |
| breastplate | Plate, a ramp-5 edge only on the top-left; heavy tarnish veins from the centre outward. **Top face**: dark empty neck with wisps. |
| surcoat | Faded heraldic blue (ramps 1–4), a **small pale sun** (5×5, linen) on the front, ash stains at the bottom. Back: a torn hole showing dark (tarnish 1). |
| fauld | Plate bands (3 rows), tarnished edges. |
| arms | Rerebrace and vambrace plates; **the faces that meet at the elbow are dark gaps** (tarnish 1). Gauntlets on the bottom rows of the vambrace. Pauldrons with a 1-px brass rivet. |
| legs | Cuisses, greaves with round knee cops, sabatons. **Gaps at the knee** dark. |
| sword | Knightsteel blade with tarnish near the guard, blue leather grip. |
| halberd | Pole wood (leather ramps 3–4), iron bands every 6 px; head tarnished steel with a bright edge line on the axe. |
| shield | Blue field, pale sun, steel rim; tarnish eating the bottom half. Back: wood with a strap. |

## 7. Animations

File: `cursed_templar.animation.json`. Names start with `animation.cursed_templar.`.

Like the Paladin, every **blockable** strike has a still **glint pose 0.15 s before the hit** (the code flashes the blade). First hit at least **0.40 s** after the start.

| Name | Length | Loop | Hit times | Glint | Variant | Priority |
|---|---|---|---|---|---|---|
| `idle` | 2.4 s | Loop | — | — | Both | A |
| `walk` | 1.1 s | Loop | — | — | Both | A |
| `attack_cut` | 1.0 s | Play once | 0.45 | 0.30 | Shieldbearer | A |
| `attack_sweep` | 1.4 s | Play once | 0.75 | 0.60 | Halberdier | A |
| `collapse` (death) | 1.2 s | Hold on last frame | — | — | Both | A |
| `rise` | 2.0 s | Play once | — | — | Both | A |
| `block` | 0.8 s | Loop | — | — | Shieldbearer | B |
| `attack_thrust` | 1.1 s | Play once | 0.55 | 0.40 | Halberdier | B |
| `stagger` | 1.2 s | Play once | — | — | Both | B |
| `hurt` | 0.3 s | Play once | — | — | Both | B |

Sounds: `crownfall:entity.cursed_templar.clank` (footstep), `.swing`, `.glint`, `.shield_up`, `.collapse`, `.rise`, `.whisper`.

### Keyframes

**`idle`** (loop 2.4 s): stiff and still, a guard at his post. The only life is the helm.
| Time | Pose |
|---|---|
| 0.0 | Standing at attention. Sword forward, shield in front. |
| 0.8 | `helm` turns 20° right, **slowly** (an empty helm looking around is creepy). |
| 1.6 | `helm` turns 20° left. Sound: whisper at 1.2. |
| 2.4 | Same as 0.0. |

**`walk`** (loop 1.1 s, in place): measured march; the shins lag a little because nothing holds them tight.
| Time | Pose |
|---|---|
| 0.0 | `right_thigh` 25° forward, `left_thigh` 25° back with `left_shin` 15° back. Arms ±10° (shield arm steady). Sound: clank. |
| 0.30 | Pass: thighs 0°, `right_shin` 20° back. |
| 0.55 | Mirror of 0.0. Sound: clank. |
| 0.85 | Pass, mirrored. |
| 1.1 | Same as 0.0. |

**`attack_cut`** (once 1.0 s, hit 0.45, glint 0.30)
| Time | Pose |
|---|---|
| 0.0 | Idle. |
| 0.20 | **Wind-up:** `right_upper_arm` 140° up, `right_forearm` 30° bent back, `body` twisted 20° right. Shield up: `left_upper_arm` 40° forward, `shield` 40° back (upright). |
| 0.30 | **Glint pose:** held still. Sound: glint. |
| 0.45 | **Cut (linear):** `right_upper_arm` 40° forward, `right_forearm` straight, `body` 20° left. Sound: swing at 0.40. |
| 0.60 | Follow-through. |
| 1.0 | Idle. |

**`attack_sweep`** (once 1.4 s, hit 0.75, glint 0.60): a wide flat halberd sweep. Block it or roll under the timing.
| Time | Pose |
|---|---|
| 0.0 | Idle, both hands on the pole (`left_upper_arm` 30° forward and 30° in so the left hand reaches the pole). |
| 0.45 | **Wind-up:** `body` twisted 50° right, both arms swung far right, the halberd level at waist height pointing back-right. `right_thigh` 15° back. |
| 0.60 | **Glint pose:** held still. Sound: glint. |
| 0.75 | **Sweep (linear):** `body` twisted 45° left, the blade passes in front of him at waist height. Sound: swing at 0.70. |
| 0.95 | Follow-through, halberd pointing left-back. |
| 1.4 | Idle. |

**`attack_thrust`** (once 1.1 s, hit 0.55, glint 0.40)
| Time | Pose |
|---|---|
| 0.0 | Idle (two-handed). |
| 0.25 | **Wind-up:** pulls the halberd back 6 px (both arms 20° back), `body` twisted 15° right. |
| 0.40 | **Glint pose.** Sound: glint. |
| 0.55 | **Thrust (linear):** arms 80° forward, halberd 8 px forward, `left_thigh` 25° forward (lunge), `root` 2 px forward. |
| 0.70 | Hold. |
| 1.1 | Idle. |

**`block`** (loop 0.8 s): shield raised, advancing slowly.
| Time | Pose |
|---|---|
| 0.0 | `left_upper_arm` 45° forward, 20° in, `shield` 45° back and up 3 px (covers the chest and the bottom of the helm). Sword cocked back over the shield (`right_upper_arm` 100° up, forearm 60° bent). `body` 10° forward. Sound: shield_up (first loop only, the code handles it). |
| 0.4 | `body` up 0.5 px, `helm` 3° down (watching over the rim). |
| 0.8 | Same as 0.0. |

**`stagger`** (once 1.2 s): it was parried. The armor pieces **rattle loose for a moment**.
| Time | Pose |
|---|---|
| 0.0 | Current pose. |
| 0.10 | Thrown back: `body` 20° back, arms 40° out, `helm` 15° back. **Pieces separate:** `helm` up 1 px, both forearms out 1 px, `fauld` down 1 px. Sound: clank. |
| 0.40 | Pieces snap back together (position 0). `body` sways 10° left. |
| 0.80 | Sways 8° right. |
| 1.2 | Idle. |

**`hurt`** (once 0.3 s)
| Time | Pose |
|---|---|
| 0.0 | Current pose. |
| 0.08 | `body` 10° back, `helm` 10° back and up 0.5 px (it rattles). |
| 0.3 | Back. |

**`collapse`** (death, hold last frame, 1.2 s): the curse lets go and the armor falls into a pile.
| Time | Pose |
|---|---|
| 0.0 | Idle. |
| 0.15 | A jolt: all pieces out 1 px from the centre (the curse leaving). Weapons start to drop out of the hands. Sound: collapse at 0.15. |
| 0.40 | **Falls apart:** `helm` drops straight down 18 px and tips 40° forward. `body` drops 9 px and tips 30° back. Arms fall: upper arms rotate 80° out, forearms 60° further, all dropped to the floor. Thighs splay 40° out, `root` down so the shins lie on the floor. |
| 0.60 | Bounce: `helm` up 1 px and rolls 20° to the side. |
| 0.80 | Settle: everything lying on the floor (y ≥ 0, nothing sinking). The helm comes to rest on its side next to the breastplate. Sword and shield flat on the floor beside the pile. |
| 1.2 | Hold. (The code leaves the pile for a few seconds before fading it.) |

**`rise`** (once 2.0 s): the same pile **pulling itself together**. Start exactly from the last frame of `collapse`.
| Time | Pose |
|---|---|
| 0.0 | The collapsed pile (copy the last keyframe of `collapse`). |
| 0.40 | The pieces twitch: `helm` rocks 10° and back, gauntlets twitch 10°. Sound: rise at 0.3. |
| 0.80 | Legs pull in under it and the body rises to kneeling (`root` down 4 px, `right_thigh` 0°, `right_shin` 90° back, `left_thigh` about 70° forward, `left_shin` 70° back; check from the side that the right shin and the left sabaton touch y = 0), the arms still hanging loose. |
| 1.20 | **The helm floats up** from the floor and settles onto the body (back to its pivot), facing down. |
| 1.60 | Stands up (`root` 0, legs 0°). Arms swing up and the weapons rise into the hands (sword and shield back to rest). |
| 1.80 | `helm` lifts to look at the player. |
| 2.0 | Idle. |

## 8. Done when

- [ ] Bone names exactly as in §5.1 (the code toggles `sword`, `shield`, `halberd`)
- [ ] It reads as **empty armor**: dark gaps at the neck, elbows, waist and knees, nothing inside the slit but two dull ash pixels
- [ ] `collapse` ends with every piece on the floor (nothing floating or sinking); `rise` starts from exactly that pose
- [ ] Every blockable strike has its still glint pose 0.15 s before the hit
- [ ] The shield follows the upright rule
- [ ] All A animations, then B; files exported and named as in §4; concepts saved; art guide §8 checklist ticked

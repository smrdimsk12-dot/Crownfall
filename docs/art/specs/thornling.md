# Spec: Thornling (T3 Verdant Reach mob, 2 variants)

> Asset #17. The common enemy of **the Verdant Reach**, our first custom dimension, and the Thornmother's little helpers. A knee-high bramble creature that **burrows** and **pops out of the ground**. New tricks: an animation that starts **underground**, and a ranged spit.
> Read the Art guide first. This spec adds the **Verdant Reach ramps** the Thornmother uses too.

## 1. What it is

When the Thornmother's grief started strangling the forest, the brambles came alive. Thornlings are bundles of thorny vine with a seed-pod head, about as tall as a player's knee. They hide **under the moss**, burst out around the player, nip at their legs, and spit thorns from a distance. Alone they're weak; in a pack they make the player keep moving (the Thornmother's lesson is **positioning**).

- **Tier:** T3. **Where:** the Verdant Reach (glades, root tunnels), and the Thornmother's arena (she summons them).
- **Size in game:** about **0.9 blocks** tall (14 px), hitbox 0.6 × 0.9. Quick and jumpy.
- **One model, two textures:**

| Variant | Texture | Difference |
|---|---|---|
| Thornling | `thornling.png` | Green and brown bramble, red-brown thorns |
| Blooming thornling | `thornling_bloom.png` | Same, with small pink-white **flowers** on the back (the code makes it heal nearby thornlings: kill it first) |

## 2. Design

**Silhouette words:** spiky, scrappy, hunched, round head. From 15 blocks you must see: **a round pod head on a thorny little body**.

| Part | Look |
|---|---|
| Head | A **seed pod**: round, split down the front into a **mouth** that opens sideways like two halves (the `pod_left` and `pod_right` bones). Inside: a ring of small thorn teeth and a dark throat. Two **glowcap eyes** on top (bright cyan pixels: paint them bright, no glow texture). A sprout of 2 leaves on top. |
| Body | A bundle of **twisted vines** (paint the twist as diagonal lines), with **thorns** sticking out of the back and shoulders. |
| Arms | Two long whippy vine arms ending in **3-thorn claws**. |
| Legs | Two short root-legs splaying into **root feet** (3 root toes each). |
| Back | A ridge of 3 big thorns (the silhouette). Blooming: flowers between the thorns. |

### New ramps (Verdant Reach)

| Ramp | 1 darkest | 2 shadow | 3 base | 4 light | 5 highlight |
|---|---|---|---|---|---|
| Ancientwood bark | `#3A2A1C` | `#55402A` | `#725838` | `#91744C` | `#B09468` |
| Vine green | `#1F3A1A` | `#2E5426` | `#437035` | `#5E8E48` | `#82AE62` |
| Thorn red | `#4A2018` | `#6B3022` | `#8C4430` | `#AD5E44` | `#C87E62` |
| Glowcap (bright colour, not a glow texture) | `#2E5C5A` | `#3F8A84` | `#5CB8AA` | `#86D8C8` | `#B6F0E2` |
| Blossom | `#9A5A6E` | `#C07A8E` | `#E0A2B2` | `#F0C6D0` | `#FAE6EA` |

The glowcap ramp is the same colours as the Reach glowmoth's glow (Spec 16), used here as normal paint.

**Don't:** horror faces, gore, eyeballs, insect parts. They're mischievous forest gremlins grown out of brambles, a bit like angry hedgehogs.

## 3. Concept prompt

> Concept art of a small angry bramble creature from an ancient magical forest, front, side and back views: a round seed-pod head that splits open sideways into a mouth ringed with tiny thorns, two bright cyan glowing-cap eyes on top, a sprout of two leaves, a hunched body of twisted green and brown vines with red-brown thorns sticking out of the back, long whippy vine arms ending in three-thorn claws, short root legs with root toes. A second version with small pink-white flowers growing between the back thorns. Mischievous, scrappy, not scary. Bright storybook fantasy colours, chunky blocky shapes, plain light background. No gore, no eyeballs, no dragons, no text.

**Tripo3D:**

> Blocky cube-based small bramble creature about 14 units tall, round pod head 6x6x6 split at the front, short body of vines with three big thorns on the back, long thin vine arms with three-thorn claws, short root legs with root toes, standing hunched, plain colours.

Save picks in `art/concepts/thornling/`.

## 4. Files to make

| File | Folder |
|---|---|
| `thornling.bbmodel` | `art/blockbench/` |
| `thornling.geo.json` | `assets/geo/` |
| `thornling.animation.json` | `assets/animations/` |
| `thornling.png`, `thornling_bloom.png` (64×32 or 64×64, same layout) | `assets/textures/entity/` |

## 5. Model

### 5.1 Bone hierarchy

```
root                        pivot 0, 0, 0
├── right_leg               pivot R1.5, 4, 0
├── left_leg                pivot L1.5, 4, 0
└── body                    pivot 0, 4, 0
    ├── back_thorns         pivot 0, 8, 2
    ├── flowers             pivot 0, 9, 2        (blooming variant only)
    ├── head                pivot 0, 8, -1       (the code turns this to look at the player)
    │   ├── pod_right       pivot R3, 10, -4     (hinge at its outer back corner; swings open sideways like a door)
    │   ├── pod_left        pivot L3, 10, -4
    │   └── sprout          pivot 0, 14, -1
    ├── right_arm           pivot R2.5, 7, 0
    │   └── right_claw      pivot R3, 1, 0
    └── left_arm            pivot L2.5, 7, 0
        └── left_claw       pivot L3, 1, 0
```

### 5.2 Cubes

| Bone | Cube | Size (W×H×D) | From → To | Inflate | Notes |
|---|---|---|---|---|---|
| right_leg | leg | 2×4×2 | R0.5..R2.5, 0..4, −1..1 | 0 | Root leg |
| right_leg | foot | 3×1×4 | R0..R3, 0..1, −2.5..1.5 | 0 | Root toes painted |
| left_leg | (same) | mirrored | | | Mirror UV |
| body | torso | 5×5×4 | −2.5..2.5, 4..9, −2..2 | 0 | Twisted vines |
| body | torso_wrap | 5×5×4 | −2.5..2.5, 4..9, −2..2 | 0.25 | Loose vine layer, transparent gaps |
| back_thorns | thorn_1 | 1×3×1 | −0.5..0.5, 9..12, 1..2 | 0 | Bone tilted 20° back; the three thorns fan out (−20°, 0°, 20° on Z) |
| back_thorns | thorn_2, thorn_3 | 1×3×1 | R1..R2 / L1..L2, 8..11, 1..2 | 0 | |
| flowers | flower ×3 | 2×1×2 | between the thorns, y 9..10 | 0 | Blooming only |
| head | core | 6×5×6 | −3..3, 8..13, −4..2 | 0 | The pod's back half and top; the front face is the dark throat |
| pod_right | half | 3×5×3 | R0..R3, 8..13, −7..−4 | 0 | Front right half of the pod; the inner face has thorn teeth |
| pod_left | half | mirrored | L0..L3 | | **Own UV** (not mirrored) so the seam can be painted off-centre |
| sprout | leaves | 4×3×0 | −2..2, 13..16, −1..−1 | 0 | Flat plane, two leaves, tilted 15° back |
| right_arm | arm | 1×6×1 | R2.5..R3.5, 1..7, −0.5..0.5 | 0 | Whippy vine |
| right_claw | claw | 3×2×1 | R2..R5, −1..1, −0.5..0.5 | 0 | Three thorns pointing down |
| left_arm / left_claw | (same) | mirrored | | | Mirror UV |

**About 18 cubes** (budget 35).

**Rest pose:** standing hunched (body upright, head forward), arms hanging so the claws are at about y 0–1, pod closed.

## 6. Texture

| Part | Paint |
|---|---|
| legs / feet | Ancientwood bark ramps 2–4, root toes as 3 lines on the foot top. |
| torso | Vine green with **diagonal twist lines** (ramp 2) every 2 px; bark-coloured patches; small thorns as single thorn-red pixels. |
| torso_wrap | Separate vines (2 px wide, vine green 3–4) crossing diagonally; everything between them **transparent**. |
| back_thorns | Thorn red ramps 2–4, ramp-5 tip pixel. |
| head core | Pod skin: vine green ramps 3–5 with darker seam lines running front to back (like a seed husk). **Front face** (throat): bark ramp 1. **Eyes:** two 2×1 glowcap ramp-4/5 pixels on the top front edge, a ramp-1 pupil pixel in each. |
| pod halves | Outside: pod skin. **Inner faces:** thorn-red ramp 2 with a row of **linen-ramp-4 thorn teeth** along the edge. |
| sprout | Two leaves, vine green 4–5, a ramp-2 midrib. |
| arms / claws | Vine green, claws thorn red with ramp-5 tips. |
| flowers (bloom) | Blossom ramps 3–5, a glowcap-4 centre pixel. Paint the blooming texture's sprout as a flower bud too. |

## 7. Animations

File: `thornling.animation.json`. Names start with `animation.thornling.`.

| Name | Length | Loop | Hit time | Priority |
|---|---|---|---|---|
| `idle` | 2.0 s | Loop | — | A |
| `walk` | 0.7 s | Loop | — | A |
| `attack_bite` | 0.6 s | Play once | 0.30 | A |
| `emerge` | 1.0 s | Play once | — | A |
| `death` | 1.0 s | Hold on last frame | — | A |
| `burrow` | 0.8 s | Hold on last frame | — | B |
| `spit` | 1.0 s | Play once | 0.65 (thorn leaves) | B |
| `hurt` | 0.3 s | Play once | — | B |
| `heal_pulse` | 1.6 s | Play once | 1.0 (heal) | B (blooming only) |

**Underground start rule:** `emerge` starts with the whole model **below ground** (`root` down 14 px) and ends standing. `burrow` is the reverse. The code hides the model while it's underground and adds dirt particles.

Sounds: `crownfall:entity.thornling.rustle`, `.snap`, `.spit`, `.burrow`, `.emerge`, `.squeak`.

### Keyframes

**`idle`** (loop 2.0 s)
| Time | Pose |
|---|---|
| 0.0 | Hunched: `body` 10° forward, arms hanging. Pod closed. |
| 0.5 | `head` tilts 15° right (curious). `sprout` sways 10°. |
| 1.0 | Pod opens 10° (a breath): `pod_right` and `pod_left` swing out 10° on Y. Back thorns rise 5°. Sound: rustle at 1.0. |
| 1.5 | `head` tilts 15° left, pod closes. |
| 2.0 | Same as 0.0. |

**`walk`** (loop 0.7 s): scuttling, the head bobs.
| Time | Pose |
|---|---|
| 0.0 | Legs ±35°. Arms swing ±30° opposite. `body` 15° forward. `head` down 1 px. |
| 0.15 | Legs pass, `root` up 1 px. |
| 0.35 | Mirror. `head` down 1 px. |
| 0.5 | Legs pass, `root` up 1 px. |
| 0.7 | Same as 0.0. |

**`attack_bite`** (once 0.6 s, hit 0.30): a lunge at the legs.
| Time | Pose |
|---|---|
| 0.0 | Idle pose. |
| 0.15 | **Wind-up:** crouch (`root` down 1 px, legs 25° forward), **pod wide open** (both halves 50° out), `body` 10° back. Sound: rustle. |
| 0.30 | **Bite (linear):** `root` 3 px forward and up 1 px (a hop), `body` 25° forward, pod **snaps shut**. Sound: snap. |
| 0.45 | Land, hold. |
| 0.6 | Idle pose. |

**`spit`** (once 1.0 s, thorn leaves at 0.65)
| Time | Pose |
|---|---|
| 0.0 | Idle pose. |
| 0.35 | `body` 20° back, `head` 25° up, pod 20° open, back thorns flatten 20°. Arms 30° out (bracing). |
| 0.55 | Hold, pod closes (gathering). |
| 0.65 | **Spit (linear):** `head` snaps 20° forward and down, pod 40° open, `body` 15° forward. Sound: spit. |
| 1.0 | Idle pose. |

**`emerge`** (once 1.0 s): bursting out of the moss.
| Time | Pose |
|---|---|
| 0.0 | `root` down **14 px** (fully underground), `body` 30° back, arms 160° up (reaching up). Sound: emerge at 0.1. |
| 0.30 | `root` down 8 px: the head and arms are out. Pod 30° open. |
| 0.55 | `root` up 2 px (a hop out of the hole), legs tucked 40° forward. |
| 0.75 | Lands: `root` 0, legs 0°, `body` 15° forward. Pod snaps shut. Back thorns flare 15° (a shake, like a wet dog). |
| 1.0 | Idle pose. |

**`burrow`** (hold last frame, 0.8 s): the reverse: dives head first.
| Time | Pose |
|---|---|
| 0.0 | Idle pose. |
| 0.20 | Crouch, arms forward 60°, `head` down 20°. Sound: burrow. |
| 0.50 | `root` down 8 px, `body` 40° forward (diving). |
| 0.8 | `root` down 14 px (gone). Hold. |

**`hurt`** (once 0.3 s)
| Time | Pose |
|---|---|
| 0.0 | Current pose. |
| 0.08 | `body` 15° back, pod 20° open, back thorns flare 20°, arms out 25°. Sound: squeak. |
| 0.3 | Back. |

**`heal_pulse`** (once 1.6 s, heal at 1.0; blooming variant)
| Time | Pose |
|---|---|
| 0.0 | Idle pose. |
| 0.5 | Arms 120° up and out, `head` 20° up, `flowers` scale 1.3 (open wide). |
| 1.0 | **Pulse:** `body` down 1 px and back up, flowers back to 1.0 (the code sends a ring of pollen). |
| 1.6 | Idle pose. |

**`death`** (hold last frame, 1.0 s): it wilts.
| Time | Pose |
|---|---|
| 0.0 | Idle pose. |
| 0.20 | Pod pops open 40°, arms up 30°, `head` 15° up. |
| 0.60 | Collapses forward: `root` down 2 px, `body` 60° forward, arms 20° down, legs 30° back. |
| 0.80 | Wilts: back thorns droop 40° back, `sprout` 50° down, pod halves 60° open and limp. |
| 1.0 | Hold. The code turns it into a pile of leaves and fades it. |

## 8. Done when

- [ ] Bone names exactly as in §5.1 (the code uses `head`, `pod_right`, `pod_left`, `flowers`)
- [ ] Reads at 15 blocks: round pod head, thorny back
- [ ] Two textures on the same layout; the blooming one is easy to spot (flowers on the back)
- [ ] `emerge` starts 14 px underground and `burrow` ends there; the pod opens and closes cleanly
- [ ] All A, then B animations; exact names, lengths, loop modes and hit times
- [ ] Files named and placed as in §4; concepts saved; art guide §8 checklist ticked

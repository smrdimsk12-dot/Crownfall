# Spec: Treant (T3 Verdant Reach heavy mob)

> Asset #21. A walking tree: the Verdant Reach's heavy hitter and the Thornmother's big summon. Slow, huge, easy to read, hard to kill. The first **big non-boss** mob, and good practice for heavy, weighty animation.
> Read the Art guide first. Uses the Verdant Reach ramps (Spec 17) and moss and willow leaf (Spec 18).

## 1. What it is

Ancient trees woken by the Thornmother's grief. Treants guard the oldest groves, and the Thornmother pulls them out of the ground in her fight (phase 2). They move slowly and hit hard: **every attack has a long, obvious wind-up**, so the lesson is **don't stand in front of it**.

- **Tier:** T3 (heavy). **Where:** the Verdant Reach old groves; summoned by the Thornmother.
- **Size in game:** about **3.5 blocks** tall (56 px), hitbox 1.6 × 3.4.
- **One model, two textures:** `treant.png` (green summer leaves) and `treant_autumn.png` (orange-red leaves, a rarer older treant with more health). 128×128, same layout.

## 2. Design

**Silhouette words:** tall, heavy, ancient, leaf-crowned. From 30 blocks you must see: **a tree that stands on two stumpy legs and has long arms**.

| Part | Look |
|---|---|
| Body | A **thick trunk** (it's both the body and the head), slightly hunched, bark deeply ridged. |
| Face | **In the bark** of the upper trunk: two **knot-hole eyes** with glowcap-coloured light deep inside (paint, no glow texture), a mossy brow, a long split in the bark as a mouth. Old, calm, sad, not evil. |
| Crown | A big **canopy of leaves** on top (made of 3 overlapping leaf cubes with transparent ragged edges), some branches sticking out. |
| Arms | Two **long branch arms** hanging nearly to the ground, ending in **twig-claw hands** (3 thick twigs). |
| Legs | Two short, thick **root-stump legs** with root toes spreading on the ground. |
| Details | Moss on the shoulders, **shelf fungus** on the trunk (glowcap colour), a **bird's nest** in the canopy (a tiny detail the player might notice), vines hanging from the arms. |

**Colours:** ancientwood bark, moss, willow leaf (summer canopy), vine green, glowcap (eyes, fungus). Autumn canopy uses the new ramp:

| Ramp | 1 darkest | 2 shadow | 3 base | 4 light | 5 highlight |
|---|---|---|---|---|---|
| Autumn leaf | `#6B2A14` | `#94401C` | `#B85E26` | `#D88236` | `#EEAA52` |

## 3. Concept prompt

> Concept art of an ancient walking tree giant from a magical forest, front, side and back views: a thick hunched trunk with deeply ridged bark, a calm sad face in the bark with two deep knot-hole eyes glowing soft cyan and a long split for a mouth, a big leafy canopy on top with a small bird's nest in it, two long branch arms reaching nearly to the ground ending in three thick twig fingers, two short stumpy root legs with spreading root toes, moss on the shoulders and pale cyan shelf mushrooms growing on the trunk, vines hanging from the arms. A second version with orange-red autumn leaves. Majestic and sad, bright storybook fantasy colours, chunky blocky shapes that could be made from cubes, plain light background. No horror face, no dragons, no text.

Save picks in `art/concepts/treant/`.

## 4. Files to make

| File | Folder |
|---|---|
| `treant.bbmodel` | `art/blockbench/` |
| `treant.geo.json` | `assets/geo/` |
| `treant.animation.json` | `assets/animations/` |
| `treant.png`, `treant_autumn.png` (128×128) | `assets/textures/entity/` |

## 5. Model

### 5.1 Bone hierarchy

```
root                          pivot 0, 0, 0
├── right_leg                 pivot R5, 14, 0
├── left_leg                  pivot L5, 14, 0
└── trunk                     pivot 0, 14, 0      (waist: leans and twists)
    ├── face                  pivot 0, 36, -6     (the brow and mouth; the code turns the trunk's top to look)
    │   └── jaw               pivot 0, 33, -6     (the bark mouth opens)
    ├── canopy                pivot 0, 44, 0
    │   ├── canopy_left       pivot L6, 46, 0
    │   ├── canopy_right      pivot R6, 46, 0
    │   └── nest              pivot R3, 52, -2
    ├── right_arm             pivot R10, 38, 0    (shoulder)
    │   └── right_forearm     pivot R12, 24, 0    (elbow)
    │       └── right_hand    pivot R12, 10, 0
    └── left_arm              pivot L10, 38, 0
        └── left_forearm      pivot L12, 24, 0
            └── left_hand     pivot L12, 10, 0
```

### 5.2 Cubes

| Bone | Cube | Size (W×H×D) | From → To | Inflate | Notes |
|---|---|---|---|---|---|
| right_leg | stump | 7×14×8 | R1.5..R8.5, 0..14, −4..4 | 0 | Thick root-stump |
| right_leg | toes | 9×2×11 | R0.5..R9.5, 0..2, −6..5 | 0 | Roots spreading on the ground; transparent gaps between root toes |
| left_leg | (same 2) | mirrored | | | Mirror UV |
| trunk | lower | 16×14×12 | −8..8, 14..28, −6..6 | 0 | Widest part |
| trunk | upper | 14×16×11 | −7..7, 28..44, −6..5 | 0 | The face is on the front |
| trunk | shoulders | 20×4×10 | −10..10, 36..40, −5..5 | 0 | Shoulder branch stubs |
| trunk | fungus_1, fungus_2 | 4×1×3 | on the front-right and back-left of the lower trunk | 0 | Shelf fungus |
| face | brow | 12×2×2 | −6..6, 39..41, −8..−6 | 0 | Mossy ridge over the eyes |
| jaw | mouth | 8×3×1 | −4..4, 31..34, −7..−6 | 0 | Bark lip that drops open |
| canopy | main | 22×10×18 | −11..11, 44..54, −9..9 | 0.5 | Leaves, ragged edges |
| canopy_left | lobe | 10×7×12 | L6..L16, 46..53, −6..6 | 0 | Hangs lower on the left |
| canopy_right | lobe | 10×6×12 | R6..R16, 47..53, −6..6 | 0 | |
| nest | nest | 3×2×3 | R2..R5, 52..54, −3..0 | 0 | A tiny bird's nest, 2 linen eggs painted |
| right_arm | upper | 5×14×5 | R9.5..R14.5, 24..38, −2.5..2.5 | 0 | Branch |
| right_forearm | lower | 4×14×4 | R10..R14, 10..24, −2..2 | 0 | Vines hang from it (paint + 1 vine cube 1×8×1) |
| right_hand | twigs | 6×6×5 | R9..R15, 4..10, −3..2 | 0 | Three thick twig fingers (paint gaps transparent) |
| left arm, forearm, hand | (same) | mirrored | | | **Own UV**: different moss and vines |

**About 30 cubes** (budget 80).

**Rest pose:** standing hunched (trunk upright, the canopy on top), arms hanging, the twig hands at about y 4–10, legs straight.

## 6. Texture (128×128, two files)

| Part | Paint |
|---|---|
| bark (trunk, legs, arms) | **Deep vertical ridges**: ramp 1 grooves every 3 px, ramp 3–4 ridges between them, wavy. Knots as rings. Moss (moss ramps 3–5) on all top faces and the shoulders. |
| face | **Two knot-hole eyes**: 3×3 dark rings (bark ramp 1) with a **2×1 glowcap-4 light** deep inside each. The brow mossy. The mouth: a ramp-1 split in the bark; inside the jaw cube's back face dark. Lines around the eyes like old wrinkles. |
| fungus | Glowcap ramps 3–5 shelves, ramp 2 underside. |
| canopy | Summer: **willow leaf ramps 2–5** in leaf clusters (3×3 blobs, lighter on top), **transparent gaps** on all the edges so it reads as leaves, a few branches (bark) poking out. Autumn: the autumn leaf ramp, with a few bare branches. |
| nest | Bark twigs, 2 tiny linen eggs. |
| hands | Twig fingers in bark ramps 2–4 with ramp-5 tips. |
| vines | Vine green hanging strands on the forearms. |

## 7. Animations

File: `treant.animation.json`. Names start with `animation.treant.`.

**Telegraph rule:** every attack's first hit is at least **0.9 s** after the start. Slow and readable.

| Name | Length | Loop | Hit time | Priority |
|---|---|---|---|---|
| `idle` | 4.0 s | Loop | — | A |
| `walk` | 2.0 s | Loop | — | A |
| `attack_slam` | 2.2 s | Play once | 1.20 | A |
| `attack_sweep` | 2.0 s | Play once | 1.10 | A |
| `death` | 2.4 s | Hold on last frame | — | A |
| `rise` | 2.6 s | Play once | — | B |
| `roar` | 1.8 s | Play once | — | B |
| `hurt` | 0.4 s | Play once | — | B |

Sounds: `crownfall:entity.treant.creak`, `.step`, `.groan`, `.slam`, `.swish`, `.crack`, `.fall`.

### Keyframes

**`idle`** (loop 4.0 s): swaying like a tree in a breeze.
| Time | Pose |
|---|---|
| 0.0 | Rest pose. |
| 1.0 | `trunk` 3° left, canopy lobes 4° right (lagging). Arms swing 3°. |
| 2.0 | `trunk` up 0.5 px (breath), `jaw` 5° open. Sound: creak. |
| 3.0 | `trunk` 3° right, lobes 4° left. A bird in the nest: `nest` wiggles 5°. |
| 4.0 | Same as 0.0. |

**`walk`** (loop 2.0 s, in place): heavy, ground-shaking steps.
| Time | Pose |
|---|---|
| 0.0 | `right_leg` 20° forward, `left_leg` 15° back. `trunk` 4° toward the right leg (the weight shifts). Arms swing ±10° opposite. |
| 0.5 | Contact: `root` down 1.5 px. Sound: step (the code shakes the camera a little). |
| 1.0 | Mirror: `left_leg` 20° forward. |
| 1.5 | Contact: `root` down 1.5 px. Sound: step. |
| 2.0 | Same as 0.0. |
Throughout: the canopy and lobes bounce 2° on each contact, 0.1 s late.

**`attack_slam`** (once 2.2 s, hit 1.20): both arms overhead, then down.
| Time | Pose |
|---|---|
| 0.0 | Idle. |
| 0.80 | **Wind-up:** both arms raised high (`right_arm` and `left_arm` 165° up, forearms 20° back), hands together above the canopy, `trunk` arched 10° back. Sound: groan at 0.4. |
| 1.05 | Hold, a 2° tremble. |
| 1.20 | **Slam (linear):** arms 70° forward, forearms straight, hands hitting the ground in front (below y 0 is fine for the hands), `trunk` 30° forward, `root` down 2 px. Sound: slam. |
| 1.30 → 1.80 | Stuck: hands in the ground. Punish window. |
| 2.2 | Idle. |

**`attack_sweep`** (once 2.0 s, hit 1.10): a wide sideways swipe with the right arm.
| Time | Pose |
|---|---|
| 0.0 | Idle. |
| 0.80 | **Wind-up:** `trunk` twisted 45° right, `right_arm` swung back and out (70° back, 50° out), the hand low. |
| 1.10 | **Sweep (linear):** `trunk` twisted 40° left, `right_arm` across the front to 50° in, at knee height. Sound: swish at 1.0. |
| 1.30 | Follow-through. |
| 2.0 | Idle. |

**`rise`** (once 2.6 s): pulled out of the ground when the Thornmother summons it. Starts **underground** (`root` down 30 px).
| Time | Pose |
|---|---|
| 0.0 | `root` down 30 px, arms 160° up (only the hands and canopy above ground). Sound: crack at 0.2. |
| 1.00 | `root` down 14 px: the trunk is out, arms pushing on the ground (70° forward). |
| 1.80 | `root` 0, legs stepping out (right leg 30° forward), `trunk` 15° forward. |
| 2.20 | Stands, shakes the canopy (lobes ±8°). |
| 2.6 | Idle. |

**`roar`** (once 1.8 s): `trunk` arches 15° back, arms spread 60° out, `jaw` 30° open at 0.6–1.2. Sound: groan at 0.6. Back to idle at 1.8.

**`hurt`** (once 0.4 s): `trunk` 6° back, canopy lobes 10° the other way, leaves (code particles). Back at 0.4.

**`death`** (hold, 2.4 s): **topples like a felled tree**.
| Time | Pose |
|---|---|
| 0.0 | Idle. |
| 0.40 | Groans: `jaw` 25° open, `trunk` 5° back. Sound: groan. |
| 0.80 | Leans back, legs fixed: `root` rotated 15° backward (pivots at the feet). Sound: crack. |
| 1.60 | **Falls** (ease in: slow then fast): `root` rotated 85° backward. Arms trail upward 30°. |
| 1.80 | Hits the ground: `root` 90°, a bounce of 1 px. Canopy lobes flop 15°. Sound: fall. |
| 2.4 | Hold. The code turns it into a fallen log that fades. |

## 8. Done when

- [ ] Bone names exactly as in §5.1 (the code uses `trunk`, `canopy`, `jaw`, the arms and hands)
- [ ] Reads at 30 blocks as a walking tree: canopy, long arms, stumpy legs
- [ ] The face is calm and sad, not a horror face; knot-hole eyes with cyan light painted inside
- [ ] Every attack's hit at least 0.9 s after the start; `rise` starts 30 px underground
- [ ] Two textures on the same layout (summer and autumn)
- [ ] All A, then B animations; files named and placed as in §4; concepts saved; art guide §8 checklist ticked

# Spec: Goblin (T1 warband mob, 3 variants)

> Asset #9. A small, quick, funny-nasty mob for the **Goblin Warrens** dungeon. Smaller and simpler than the Bandit, with a big head and long arms: a good model to practise **character and personality** in poses.
> Read the Art guide first. Same rules as the Bandit: one model, several textures, gear bones the code shows or hides.

## 1. What it is

Goblins live in the **Goblin Warrens**, tunnels under T1 hills. They're cowards alone and brave in a crowd: they flank, throw stones, and run away when their drummer dies. They steal everything shiny, so their gear is junk from human villages: a pot for a helmet, a pan lid for a shield, a kitchen knife.

- **Tier:** T1. **Where:** Goblin Warrens (underground, Overworld), small raiding parties at night near villages.
- **Size in game:** about **1.2 blocks** tall (19 px without a helmet), hitbox 0.6 × 1.2 blocks. Fast.
- **One model, three textures, gear bones toggled by the code:**

| Variant | Texture | Shown gear bones | Role |
|---|---|---|---|
| Cutter | `goblin_cutter.png` | `pot_helm`, `weapon_knife`, `lid_shield` | Melee, runs in and stabs |
| Slinger | `goblin_slinger.png` | `weapon_sling` | Ranged, throws stones from 8–12 blocks |
| Drummer | `goblin_drummer.png` | `drum`, `drumstick_right`, `drumstick_left`, `feather` | Support: drumming speeds up nearby goblins. Kill it first |

## 2. Design

**Silhouette words:** hunched, big-headed, long-armed, sneaky. From 20 blocks you must see: **the huge sideways ears and the big head on a small body**.

| Part | Look |
|---|---|
| Head | Big for the body, pushed forward (hunched). Wide mouth with a jaw that can drop open, a long pointy nose, small bright eyes under heavy brows, two **huge ears** sticking out sideways and a bit back. |
| Body | Small round belly, skinny shoulders, a rope belt with a scrap of cloth hanging in front (loincloth over short ragged trousers). |
| Arms | **Long and thin**, hands reach the knees. Big knuckly hands. |
| Legs | Short, bent, with long flat feet. |
| Cutter | A dented **cooking pot** as a helmet (handle sticking out the back), a kitchen knife, a **pan lid** as a shield. |
| Slinger | A leather sling and a pouch of stones on the belt. A rag tied round the head. |
| Drummer | A small hide drum on its back (strap across the chest), two bone drumsticks, a single bright **bird feather** stuck in its hair (the "chief's" sign). Face paint stripes. |

**Colours:** new goblin skin and goblin cloth ramps (below), leather, rust and squire steel (for the junk metal), linen for rags, bandit red only for the drummer's face paint.

### New ramps

| Ramp | 1 darkest | 2 shadow | 3 base | 4 light | 5 highlight |
|---|---|---|---|---|---|
| Goblin skin | `#2F3A1E` | `#48572B` | `#66783A` | `#86984F` | `#A8B86C` |
| Goblin cloth (mustard) | `#4A3A14` | `#6E5620` | `#94762E` | `#B8963E` | `#D4B45A` |

**Don't:** fangs dripping, gore, skulls on sticks, warts everywhere. They're mischievous pests, not horror monsters: the player should grin when one runs away screaming.

## 3. Concept prompts

**Image generator:**

> Character concept sheet of three small mischievous fantasy goblins, front and back views: hunched olive-green goblins with oversized heads, huge pointed ears sticking out sideways, long pointy noses, small bright eyes, long thin arms reaching the knees, short bent legs with long flat feet, ragged mustard-yellow trousers and rope belts. One wears a dented cooking pot as a helmet and holds a kitchen knife and a pan lid as a shield. One has a leather sling and a rag tied round its head. One carries a small hide drum on its back with bone drumsticks and has a single bright feather in its hair and red face-paint stripes. Funny, sneaky, not scary. Bright storybook fantasy colours, chunky blocky shapes that could be made from cubes, plain light background. No gore, no skulls, no dragons, no text.

**Tripo3D (text to 3D):**

> Blocky cube-based small goblin, Minecraft-like, big box head 8x7x7 pushed forward, huge flat ears sticking out sideways, long nose, small box body 6x6x4, long thin arms reaching the knees, short legs with long flat feet, cooking-pot helmet, kitchen knife in the right hand, pan lid shield on the left arm, standing pose, plain colours.

Save picks in `art/concepts/goblin/`.

## 4. Files to make

| File | Folder |
|---|---|
| `goblin.bbmodel` | `art/blockbench/` |
| `goblin.geo.json` | `assets/geo/` |
| `goblin.animation.json` | `assets/animations/` |
| `goblin_cutter.png`, `goblin_slinger.png`, `goblin_drummer.png` (64×64, same layout) | `assets/textures/entity/` |

`assets/` = `custom-mod/src/main/resources/assets/crownfall/`. Model identifier: `goblin`.

## 5. Model

Pixels, Y up from the feet, Z negative = front, `R`/`L` = the character's right/left. Build the right side, mirror to the left.

### 5.1 Bone hierarchy

```
root                          pivot 0, 0, 0
├── right_leg                 pivot R1.5, 6, 0     (hip)
├── left_leg                  pivot L1.5, 6, 0
└── body                      pivot 0, 6, 0        (waist)
    ├── loincloth             pivot 0, 7, -2       (swings)
    ├── drum                  pivot 0, 9, 2        (drummer only)
    ├── head                  pivot 0, 12, -1      (neck; the code turns this to look at the player)
    │   ├── jaw               pivot 0, 13, -1      (hinge; drops open)
    │   ├── right_ear         pivot R4, 16, -1
    │   ├── left_ear          pivot L4, 16, -1
    │   ├── pot_helm          pivot 0, 18, -1      (cutter only)
    │   └── feather           pivot R2, 19, 0      (drummer only)
    ├── right_arm             pivot R4, 11, 0      (shoulder)
    │   └── right_hand        pivot R4, 2, 0
    │       ├── weapon_knife
    │       ├── weapon_sling
    │       │   └── sling_pouch   pivot R4, -4, 0  (swings round when spinning)
    │       └── drumstick_right
    └── left_arm              pivot L4, 11, 0
        └── left_hand         pivot L4, 2, 0
            ├── lid_shield    pivot L5, 4, 0
            └── drumstick_left
```

### 5.2 Cubes

| Bone | Cube | Size (W×H×D) | From → To | Inflate | Notes |
|---|---|---|---|---|---|
| right_leg | leg | 3×6×3 | R0..R3, 0..6, −1..2 | 0 | Short, ragged trouser leg |
| right_leg | foot | 3×1×5 | R0..R3, 0..1, −3..2 | 0.25 | Long flat foot, 2 px past the knee line |
| left_leg | (same 2 cubes) | mirrored | L0..L3 | | Mirror UV |
| body | torso | 6×6×4 | −3..3, 6..12, −2..2 | 0 | Skinny chest |
| body | belly | 6×3×1 | −3..3, 6..9, −3..−2 | 0 | Round belly |
| body | belt | 6×1×4 | −3..3, 6..7, −2..2 | 0.25 | Rope |
| loincloth | flap | 4×4×1 | −2..2, 3..7, −3.5..−2.5 | 0 | Ragged bottom edge |
| drum | drum | 6×6×3 | −3..3, 6..12, 2..5 | 0 | Hide drum on the back, skin side facing back |
| head | head | 8×7×7 | −4..4, 12..19, −5..2 | 0 | Pushed forward of the neck: that's the hunch |
| head | nose | 2×3×2 | −1..1, 13..16, −7..−5 | 0 | Long, pointing forward and a bit down |
| head | brow | 8×1×1 | −4..4, 16..17, −6..−5 | 0 | Heavy brow ridge |
| jaw | jaw | 6×2×5 | −3..3, 11..13, −5..0 | 0 | Under the front of the head; its front face is the mouth and chin |
| right_ear | ear | 6×4×1 | R4..R10, 14..18, −1..0 | 0 | Bone rotated 20° back (Y) and 10° up (Z) |
| left_ear | ear | mirrored | L4..L10 | | Mirror UV |
| pot_helm | pot | 8×3×7 | −4..4, 18..21, −5..2 | 0.5 | Dented cooking pot |
| pot_helm | handle | 1×1×3 | −0.5..0.5, 19..20, 2..5 | 0 | Sticks out the back |
| feather | feather | 1×6×2 | R1.5..R2.5, 19..25, −1..1 | 0 | Bone tilted 15° back |
| right_arm | arm | 2×9×2 | R3..R5, 2..11, −1..1 | 0 | Long and thin |
| right_arm | hand | 2×2×2 | R3..R5, 0..2, −1..1 | 0.5 | Big knuckly hand: the bottom reaches the knee |
| left_arm | (same 2 cubes) | mirrored | L3..L5 | | Mirror UV |
| weapon_knife | handle | 1×1×2 | R3.5..R4.5, 0.5..1.5, −1..1 | 0 | Wood |
| weapon_knife | blade | 1×2×5 | R3.5..R4.5, 0..2, −6..−1 | 0 | Points forward; kitchen knife, broad at the base |
| weapon_sling | cord | 1×5×1 | R3.5..R4.5, −4..1, −0.5..0.5 | 0 | Hangs from the fist |
| sling_pouch | pouch | 2×2×1 | R3..R5, −6..−4, −0.5..0.5 | 0 | A stone painted in it |
| drumstick_right | stick | 1×1×6 | R3.5..R4.5, 0.5..1.5, −6..0 | 0 | Bone, knobbed end painted |
| drumstick_left | stick | mirrored | L3.5..L4.5 | | |
| lid_shield | lid | 1×5×5 | L5..L6, 1..6, −2.5..2.5 | 0 | Pan lid on the outside of the forearm, facing out |
| lid_shield | knob | 1×1×1 | L6..L7, 3..4, −0.5..0.5 | 0 | |

About **26 cubes** (budget 50). Add a few if you like: a stolen spoon on the belt, a patch, a pouch.

**Rest pose:** standing hunched (the head forward is built into the cubes), arms hanging, knees straight. Weapons point forward out of the fist. Ears out sideways.

## 6. Texture (64×64, three files, same layout)

Paint the cutter first, *Save As* the other two, then repaint.

| Part | Paint |
|---|---|
| head | Goblin skin, ramp 4 on top, ramp 2 under the chin. **Eyes:** 1×1 bright pixels (linen ramp 5 with a ramp-1 pupil next to it) under the brow; a 1-px ramp-1 line above each eye (sly look). Wrinkles at the eye corners. Sparse dark hair tufts on the top. |
| nose | Skin ramps 3–4, a ramp-2 nostril pixel each side. |
| jaw | Mouth on the front face: a ramp-1 line with **2 small linen teeth** poking up (crooked). Chin skin. |
| ears | Skin, the inside face 1 shade darker with a ramp-1 line; a **notch** torn out of the top edge of one ear (transparent pixel). Drummer: a brass ring in the right ear. |
| torso / belly | Bare skin, a ramp-2 line under the ribs. A rag vest (linen, torn) on the cutter; bare on the slinger; drum strap across the chest on the drummer (leather, diagonal). |
| belt / loincloth | Rope (linen ramps 2–3, twisted pattern every 2 px). Loincloth goblin cloth with a ragged bottom row. |
| legs / feet | Goblin cloth trousers to the knee, patched (one patch a different shade); bare skin below; long feet with 3 toe lines (ramp 2), dirty soles (ramp 1–2). |
| arms / hands | Skin, knuckles ramp 4 dots, nails linen ramp 4. A leather wrist wrap on the cutter. |
| pot_helm | Squire steel with **rust** patches (rust ramp) and 2 dents. |
| knife | Steel blade with rust spots, wooden handle (leather ramp 4). |
| sling | Leather cord, pouch leather with a grey stone (squire steel ramps 2–3). |
| drum | Hide face linen ramps 3–4 with a painted **red handprint**, side leather with zig-zag lacing. Drumsticks bone (linen ramps 4–5). |
| feather | Heraldic-style bright: bandit red tip, linen base. |
| lid_shield | Squire steel, a ring of ramp-2 around the edge, a burned black-brown patch (leather ramp 1) from the fire. |
| Drummer face | Two bandit-red stripes across each cheek. |

## 7. Animations

File: `goblin.animation.json`. All names start with `animation.goblin.`.

| Name | Length | Loop | Hit time | Used by | Priority |
|---|---|---|---|---|---|
| `idle` | 2.0 s | Loop | — | All | A |
| `walk` | 0.8 s | Loop | — | All | A |
| `attack_stab` | 0.7 s | Play once | 0.35 | Cutter | A |
| `sling_throw` | 1.4 s | Play once | 1.10 (stone leaves) | Slinger | A |
| `death` | 1.0 s | Hold on last frame | — | All | A |
| `run` | 0.4 s | Loop | — | All | B |
| `drum_beat` | 1.6 s | Loop | — | Drummer | B |
| `hurt` | 0.3 s | Play once | — | All | B |
| `taunt` | 1.4 s | Play once | — | All | B |
| `flee_panic` | 0.4 s | Loop | — | All (when the drummer dies) | B |

Sounds: `crownfall:entity.goblin.giggle`, `.stab`, `.sling_whirl`, `.sling_release`, `.drum`, `.screech`, `.footstep`.

### Keyframes

**`idle`** (loop 2.0 s): never quite still.
| Time | Pose |
|---|---|
| 0.0 | Knees bent: both legs 10° forward, `root` down 0.5 px. `body` 8° forward. Arms hanging 5° forward. Ears 0°. |
| 0.5 | `head` turns 15° right (looking around), `right_ear` twitches 10° up. |
| 1.0 | `body` up 0.5 px (breath). `head` back to 0°. |
| 1.5 | `head` turns 15° left, `left_ear` twitches 10° up. `jaw` drops 5° (muttering). |
| 2.0 | Same as 0.0. |

**`walk`** (loop 0.8 s, in place): quick, bouncy, shoulders rolling.
| Time | Pose |
|---|---|
| 0.0 | `right_leg` 30° forward, `left_leg` 30° back. Arms swing opposite ±25°. `body` 10° forward and rolls 5° toward the forward leg. Ears 5° back. |
| 0.2 | Legs pass, `root` up 1 px (bounce). |
| 0.4 | Mirror of 0.0. |
| 0.6 | Legs pass, `root` up 1 px. Ears flap 8° back. |
| 0.8 | Same as 0.0. |

**`run`** (loop 0.4 s): head low, arms back like a sprinter, ears flat.
| Time | Pose |
|---|---|
| 0.0 | `body` 30° forward (whole loop). Legs ±45°. Both arms 40° back (trailing, weapons pointing back). Ears 30° back. |
| 0.1 | Legs pass, `root` up 1 px. |
| 0.2 | Mirror. |
| 0.3 | Legs pass, `root` up 1 px. |
| 0.4 | Same as 0.0. |

**`attack_stab`** (once 0.7 s, hit 0.35)
| Time | Pose |
|---|---|
| 0.0 | Idle pose. |
| 0.20 | **Wind-up:** crouch: `root` down 1.5 px, legs 20° forward, `right_arm` pulled back 40°, `body` twisted 20° right, `lid_shield` arm 40° forward. Ears back 15°. |
| 0.35 | **Lunge (linear):** `right_arm` 90° forward, `body` 20° forward and twisted 15° left, `root` 2 px forward and up 1 px (a little hop), `jaw` drops 15° (shriek). Sound: stab at 0.30. |
| 0.50 | Hold. |
| 0.7 | Idle pose. |

**`sling_throw`** (once 1.4 s, stone leaves at 1.10)
| Time | Pose |
|---|---|
| 0.0 | Idle pose. |
| 0.20 | `right_arm` raised 150° (overhead), `sling_pouch` hanging down from the fist. Sound: sling_whirl at 0.2. |
| 0.20 → 1.00 | **Spin:** `right_hand` rotates around the Y axis: 0° at 0.20, 360° at 0.60, 720° at 1.00 (**linear**). `sling_pouch` flies outward: rotated 70° away from the hand while spinning. `body` leans 5° back. `head` stays on the target. |
| 1.10 | **Release (linear from 1.00):** `right_arm` snaps to 60° forward, `body` 15° forward, `sling_pouch` flips forward and drops. Sound: sling_release. |
| 1.4 | Idle pose. |

**`drum_beat`** (loop 1.6 s): four beats per loop, the drum on its back swung round to the front by turning `drum` 180° on Y at the start of the loop (keep it there the whole loop).
| Time | Pose |
|---|---|
| 0.0 | `drum` turned to the front at belly height (rotate 180° Y, move 6 px forward). Both arms 60° forward, sticks up. `head` 10° up (proud). |
| 0.2 | **Beat 1:** `right_arm` down to 40° (linear), stick hits the drum. Sound: drum. `root` down 0.5 px. |
| 0.4 | **Beat 2:** `left_arm` down (linear), right up. Sound: drum. |
| 0.6 | Both sticks up, `head` tilts 10° right, a hop: `root` up 1 px. |
| 0.8 | **Beat 3:** right. Sound: drum. |
| 1.0 | **Beat 4:** left. Sound: drum. |
| 1.2 | Both up, `head` tilts 10° left, `jaw` open 15° (chant). |
| 1.6 | Same as 0.0. |

**`hurt`** (once 0.3 s)
| Time | Pose |
|---|---|
| 0.0 | Current pose. |
| 0.08 | `body` 15° back, `head` 10° back, ears flat 30° back, arms up 30° (flinch), `jaw` 10° open. Sound: screech. |
| 0.3 | Back to the starting pose. |

**`death`** (hold last frame, 1.0 s): comical but quick.
| Time | Pose |
|---|---|
| 0.0 | Idle pose. |
| 0.15 | Jumps up in shock: `root` up 2 px, arms out 60°, ears straight up (40°), `jaw` open 20°. |
| 0.45 | Falls on its back: `root` rotated 90° backward, `root` back to y 0. |
| 0.60 | Bounce: `root` up 1 px. Legs kick up 30°. |
| 0.80 | Settles: legs 10°, arms out 70°, `head` turned 30° to one side, `jaw` 15° open. Weapons fall 60° out of the hands. |
| 1.0 | Hold. |

**`taunt`** (once 1.4 s): it waggles its ears at the player, then turns round and wiggles.
| Time | Pose |
|---|---|
| 0.0 | Idle pose. |
| 0.2 | Both hands to the ears (arms 150° up and 40° in), `jaw` open 20°. Sound: giggle at 0.2. |
| 0.4 | Ears flap 25° forward (linear), `root` up 1 px. |
| 0.6 | Ears 25° back, `root` down. |
| 0.8 | Ears forward, up. |
| 1.0 | Ears back, down. Turns its back and **wiggles**: `body` 20° Y twist each way at 1.0 and 1.2. |
| 1.4 | Idle pose. |

**`flee_panic`** (loop 0.4 s): like `run` but arms flailing over its head.
| Time | Pose |
|---|---|
| 0.0 | `body` 20° forward, legs ±45°, both arms 160° up, ears flat back 40°, `jaw` 20° open. |
| 0.1 | Legs pass, arms wave 20° out. `root` up 1 px. |
| 0.2 | Mirror legs, arms 20° in. |
| 0.3 | Legs pass, arms out. |
| 0.4 | Same as 0.0. |

## 8. Done when

- [ ] Bone names exactly as in §5.1 (the code toggles `pot_helm`, `feather`, `drum`, `weapon_knife`, `weapon_sling`, `drumstick_right`, `drumstick_left`, `lid_shield`)
- [ ] Silhouette reads at 20 blocks: big ears, big head, small body
- [ ] Three textures with the same layout; you can tell the variants apart from 10 blocks
- [ ] Funny and sneaky, not scary or gross
- [ ] All A animations, then B, with exact names, lengths, loop modes and hit times; walk, run and flee loop seamlessly
- [ ] Files exported and named as in §4; concepts saved; art guide §8 checklist ticked

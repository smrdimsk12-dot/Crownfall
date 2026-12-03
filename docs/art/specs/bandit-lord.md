# Spec: The Bandit Lord (T1 story boss)

> Asset #3 of the first three. The first boss of the story and the biggest model so far. Do the Bandit first: this spec reuses everything you learned there.
> Read `../art-guide.md` first.

## 1. What it is

**The Bandit Lord** holds the old toll fort on the King's Road (Act I). He is the gate boss of T1: beating him earns the *Squire's Spurs* and opens the next tier. His fight **teaches dodging**: every attack is big, slow to start and easy to read, so a new player learns to watch the wind-up and roll away.

**His story (show it in the art, never in text):** he was a **knight of the Crown**. When the kingdom fell, nobody came to help his starving village, so he took to the road and robbed travellers to feed them. He still wears his old knight's armor, now dented and rusty, with the Crown's sign scratched off his breastplate and the bandits' red sash tied over it. He's grey, tired and huge. When he dies, he takes off his helmet, kneels, and for a moment looks like the man he used to be.

- **Tier:** T1 story boss. **Where:** the Bandit Fort arena (Overworld).
- **Size in game:** about **1.5× a player**, **2.9 blocks tall** (47 px), hitbox 1.2 × 2.9 blocks.
- **Two phases:** phase 1 (100 % to 50 % health) with **cleaver and buckler**; phase 2 (50 % to 0 %) he throws the buckler away and fights **two-handed**, faster and angrier.
- **Texture:** one texture, `bandit_lord.png`, **128×128**.

## 2. Design

**Silhouette words:** huge, broad-shouldered, top-heavy, a battered old knight with a giant cleaver. From 20 blocks you must see: **the plumed helmet, the wide fur mantle and the enormous cleaver**.

| Part | Look |
|---|---|
| Helmet | Old knight's open-faced helmet, dented, rust streaks. A **ragged faded-red plume** along the top (his old knight's crest). The face shows through: tired eyes, a grey beard below. |
| Head (under the helmet) | Weathered face, **grey hair**, deep-set tired eyes, a scar on one cheek. Only fully seen in the death scene, so make it human and sad, not monstrous. |
| Mantle | A wide **wolf-fur mantle** over the shoulders, shaggy edges. |
| Torso | Chain mail under a **dented steel breastplate**. On the breastplate: a small faded **Crown sign, scratched through**. A **red sash** (the bandit colour) runs from the right shoulder to the left hip over everything. |
| Tabard | The remains of his knight's tabard in **faded crown blue**, torn at the bottom, hanging front and back from the belt. |
| Arms | Chain sleeves, leather bracers, steel gauntlet hands. **Mismatched shoulders:** the right pauldron is his old steel one, the left is a scavenged leather one. |
| Legs | Steel greaves and knee plates on the shins, leather boots. |
| The cleaver | A **giant butcher's cleaver** as a war blade: a broad rectangular blade (1 block long), chipped edge, rust stain near the spine, leather-wrapped handle with a brass pommel ring. |
| The buckler | A small round wooden shield with a steel rim, its old knight's crest painted over with a **red X**. Strapped to the outside of the left forearm. Phase 1 only. |

**Colours** (ramps from art guide §3.2): squire steel (darkened, with rust), rust, fur, faded crown blue, bandit red, leather, brass (only the pommel ring), hair grey, skin A or B. No bright T2 blue, no gold.

**Don't:** horns, skulls, glowing eyes, demonic anything, gore, dragon shapes on the shield or helmet. He's a fallen good man, not a monster.

## 3. Concept prompts

**Image generator:**

> Character concept art of a giant medieval bandit lord who was once a noble knight, full body front view and back view. Huge broad-shouldered old warrior with grey hair and a grey beard, tired sad eyes, dented rusty open-faced knight's helmet with a ragged faded red plume, wide wolf-fur mantle over the shoulders, chain mail under a dented steel breastplate with a small crown emblem scratched out, a red sash tied diagonally across the chest, a torn faded blue knight's tabard hanging from the belt, one steel shoulder plate and one leather shoulder plate, steel greaves, leather boots. He holds an enormous chipped butcher's cleaver as a weapon and has a small round wooden buckler with a red X painted over an old crest on his left forearm. Bright storybook fantasy colours, heroic proportions, clear readable silhouette, blocky low-poly shapes that could be built from cubes, plain light background. No horns, no skulls, no blood, no dragons, no text.

**Tripo3D (text to 3D):**

> Blocky cube-based giant medieval bandit lord, 1.5 times the size of a Minecraft player, chunky proportions (head 8x8x8, torso 12x16x8, arms and legs 6x18x6), dented open-faced knight helmet with red plume, grey beard, wolf-fur mantle, rusty steel breastplate with red diagonal sash, torn faded blue tabard front and back, steel shoulder plate on the right and leather on the left, giant rectangular cleaver in the right hand, small round buckler on the left forearm, T-pose, plain colours, no dragons, no horns.

Save picks in `art/concepts/bandit_lord/`.

## 4. Files to make

| File | Folder (`assets/` = `custom-mod/src/main/resources/assets/crownfall/`) |
|---|---|
| `bandit_lord.bbmodel` | `art/blockbench/` |
| `bandit_lord.geo.json` | `assets/geo/` |
| `bandit_lord.animation.json` | `assets/animations/` |
| `bandit_lord.png` (128×128) | `assets/textures/entity/` |

Model identifier in Blockbench: `bandit_lord`.

## 5. Model

Read the tables the same way as in the Bandit spec: pixels, Y up from the feet, **Z negative = front**, `R6..R12` = 6 to 12 units out on the character's **right**; build the right side, mirror to the left.

New in this model: **the legs have knees.** Each leg is two bones (`right_leg` = thigh, `right_shin` = shin) so the Lord can kneel in the phase change and the death scene.

### 5.1 Bone hierarchy

```
root                        pivot 0, 0, 0
├── right_leg               pivot R3, 18, 0      (hip)
│   └── right_shin          pivot R3, 9, 0       (knee)
├── left_leg                pivot L3, 18, 0
│   └── left_shin           pivot L3, 9, 0
├── tabard_front            pivot 0, 18, -5      (cloth: swings)
├── tabard_back             pivot 0, 18, 5
└── body                    pivot 0, 18, 0       (waist)
    ├── mantle              pivot 0, 34, 0
    ├── head                pivot 0, 34, 0       (neck; the code turns this to look at the player)
    │   ├── helmet          pivot 0, 36, 0       (comes off in the death scene)
    │   │   └── plume       pivot 0, 43, 0
    │   └── beard           pivot 0, 36, -4
    ├── right_arm           pivot R9, 32, 0      (shoulder)
    │   ├── right_pauldron  pivot R9, 32, 0
    │   └── right_hand      pivot R9, 15, 0
    │       └── cleaver     pivot R9, 15, -1     (the grip)
    └── left_arm            pivot L9, 32, 0
        ├── left_pauldron   pivot L9, 32, 0
        └── left_hand       pivot L9, 15, 0
            └── buckler     pivot L13, 22, 0     (the code hides it in phase 2)
```

The tabards hang from `root`, not `body`, so they don't twist with the upper body: that makes the cloth look heavy.

### 5.2 Cubes

| Bone | Cube | Size (W×H×D) | From → To | Inflate | Notes |
|---|---|---|---|---|---|
| right_leg | thigh | 6×9×6 | R0..R6, 9..18, −3..3 | 0 | Chain/leather |
| right_shin | shin | 6×9×6 | R0..R6, 0..9, −3..3 | 0 | Steel greave |
| right_shin | boot | 6×6×6 | R0..R6, 0..6, −3..3 | 0.5 | Leather boot over the shin |
| right_shin | knee_plate | 4×4×1 | R1..R5, 7..11, −4..−3 | 0 | Round steel knee plate on the front |
| left_leg / left_shin | (same 4 cubes) | mirrored | L0..L6 | | Mirror UV |
| tabard_front | cloth | 8×13×1 | −4..4, 5..18, −6..−5 | 0 | Torn bottom edge (transparent notches) |
| tabard_back | cloth | 8×13×1 | −4..4, 5..18, 5..6 | 0 | |
| body | torso | 12×16×8 | −6..6, 18..34, −4..4 | 0 | Chain mail |
| body | breastplate | 10×8×1 | −5..5, 25..33, −5..−4 | 0 | Dented steel, scratched Crown sign |
| body | belt | 14×3×10 | −7..7, 18..21, −5..5 | 0 | Leather, steel buckle, pouches painted on |
| mantle | fur | 16×4×11 | −8..8, 30..34, −5..6 | 0 | Shaggy edges (transparent pixels on the bottom row of the sides) |
| head | head | 8×8×8 | −4..4, 34..42, −4..4 | 0 | Face, grey hair |
| beard | beard | 6×4×1 | −3..3, 32..36, −5..−4 | 0 | Hangs from the chin onto the mantle |
| helmet | helmet | 10×7×10 | −5..5, 36..43, −5..5 | 0 | Front face has a transparent face window (§6) |
| plume | plume | 2×4×9 | −1..1, 43..47, −4..5 | 0 | Ragged faded red crest |
| right_arm | arm | 6×18×6 | R6..R12, 14..32, −3..3 | 0 | |
| right_arm | bracer | 6×6×6 | R6..R12, 14..20, −3..3 | 0.5 | Leather bracer + gauntlet |
| right_pauldron | pauldron | 8×6×8 | R5..R13, 29..35, −4..4 | 0 | Steel |
| left_arm, left_pauldron | (same 3 cubes) | mirrored | L5..L13 | | **Own UV, not mirrored**: the left pauldron is leather |
| cleaver | handle | 2×2×12 | R8..R10, 14..16, −8..4 | 0 | Points forward out of the fist; 4 px stick out behind it |
| cleaver | blade | 1×10×16 | R8.5..R9.5, 6..16, −24..−8 | 0 | Spine on top in line with the handle, edge at the bottom |
| buckler | shield | 2×10×10 | L12..L14, 17..27, −5..5 | 0 | On the outside of the forearm, facing out |
| buckler | boss | 1×4×4 | L14..L15, 20..24, −2..2 | 0 | Steel centre knob |

That's **about 26 cubes** (budget 150). You're welcome to add up to ~60 detail cubes: rivets on the belt, a second pouch, a broken chain on the belt, straps on the mantle, a notch block on the cleaver's spine. Keep them inside the bones above.

**Rest pose:** standing straight, legs 4° apart, arms down, cleaver pointing forward out of the right fist, buckler on the left forearm. The plume's top (y 47) is the highest point.

## 6. Texture (`bandit_lord.png`, 128×128)

Create it with the Box UV template (art guide §6.4) once the cubes are final. Give the left arm and left pauldron their **own** UV area (not mirrored) so the leather pauldron and the buckler strap can be painted.

| Part | Paint |
|---|---|
| head | Skin A or B, weathered: ramp 2 lines under the eyes and on the forehead. **Grey hair** (hair grey ramp) on the top, sides and back, swept back. Eyes 2 px, tired (lids half down: a ramp-2 row above each eye). A 1-px scar across the right cheek. |
| beard | Hair grey ramp, darker under the chin, a few ramp-5 strands. |
| helmet | Darkened squire steel (ramps 1–4, skip 5) with **rust streaks** running down from the rivets. 3 dents (a ramp-2 pixel with a ramp-4 pixel above it). **Front face: a transparent window 6 px wide (columns 2–7 of the 10) from the bottom edge up 4 rows**, so the eyes, nose and beard show. A brow ridge 1 px above the window. |
| plume | Bandit red ramp, ragged: the top edge alternates ramp-4 pixels and transparent pixels. |
| mantle | Fur ramp: tufts as 2-px vertical streaks in ramp 4 on ramp 3. Bottom row of every side face alternates fur and transparent (shaggy). |
| torso | Chain mail: alternating ramp-2 and ramp-3 pixels in rows, ramp-4 dots for ring highlights. The **red sash** (2 px wide, bandit red) runs diagonally on the front from the right shoulder to the left hip and continues on the back. |
| breastplate | Dented steel with rust at the edges. In the centre a **5×3 px Crown sign** (a crown shape in faded linen ramp) with a 1-px ramp-1 scratch line through it. The red sash crosses it. |
| belt | Leather, a steel buckle (3×2) in front, two pouches painted on the sides. |
| tabards | Faded crown blue, a pale linen-ramp crown motif on the front tabard, the bottom 2 rows torn (transparent notches every 2–3 px). |
| arms | Upper arm chain mail, bracer leather, the bottom 3 rows a steel gauntlet hand. |
| right_pauldron | Steel with rust, 2 rivets. |
| left_pauldron | **Scavenged leather** (leather ramp) with crude stitches: the mismatch tells the story. |
| thighs / shins / boots | Thighs leather over chain; shins steel greaves; boots leather with a turned cuff; knee plates steel. |
| cleaver | Blade: steel ramp, ramp-5 1-px edge highlight along the cutting edge, **3 chips** in the edge (transparent 1×1 notches on the bottom row of the side faces), a rust stain (rust ramp) near the spine. Handle: leather wrap (diagonal ramp-2 lines every 2 px), a brass pommel ring at the back end. |
| buckler | Wood (leather ramp), steel rim (1 px all round), a **red X** painted over a faded crest. Boss: steel. |

## 7. Animations

File: `bandit_lord.animation.json`. All names start with `animation.bandit_lord.`.

**Telegraph rule for this boss:** from the start of an attack to its first hit is **at least 0.6 s**, with a clear wind-up pose the player can learn (follow-up hits in a combo can come faster). The hit time is when the code deals damage; the punish window is when the player can safely hit back. The code also draws a red ground marker during each wind-up.

| Name | Length | Loop | Hit times | Punish window | Phase | Priority |
|---|---|---|---|---|---|---|
| `idle` | 3.0 s | Loop | — | — | 1 | A |
| `walk` | 1.4 s | Loop | — | — | 1 | A |
| `attack_cleave` | 1.6 s | Play once | 0.85 | 1.0–1.6 | 1 | A |
| `attack_overhead` | 2.2 s | Play once | 1.05 | 1.05–2.0 (blade stuck) | 1 and 2 | A |
| `death` | 6.0 s | Hold on last frame | — | — | — | A |
| `intro` | 4.0 s | Play once | — | — | start | B |
| `attack_shield_bash` | 1.1 s | Play once | 0.65 | 0.8–1.1 | 1 | B |
| `call_bandits` | 2.0 s | Play once | — | whole animation | 1 (at 75 %) | B |
| `phase_transition` | 3.5 s | Play once | — | — (he can't be hurt) | 1 → 2 | B |
| `idle_phase2` | 2.0 s | Loop | — | — | 2 | C |
| `walk_phase2` | 1.1 s | Loop | — | — | 2 | C |
| `attack_combo` | 2.6 s | Play once | 0.70, 1.30, 2.00 | 2.0–2.6 | 2 | C |
| `charge_windup` | 1.0 s | Play once | — | — | 2 | C |
| `charge_run` | 0.5 s | Loop | (while running) | — | 2 | C |
| `charge_crash` | 1.8 s | Play once | — | whole animation (dazed) | 2 | C |

**Priority A** = a playable first fight. **B** = the full phase 1 and the story moments. **C** = phase 2. Hand over A first so the coder can start; then B, then C.

Sounds (optional keyframes; names the code will register): `crownfall:entity.bandit_lord.windup`, `.swing`, `.impact`, `.shield_bash`, `.whistle`, `.roar`, `.scrape`, `.crash`, `.cleaver_drop`.

### Keyframes

Angles are from the rest pose. Smooth interpolation unless the row says linear. "Phase-2 stance" is the first keyframe of `idle_phase2`.

**`idle`** (loop 3.0 s)
| Time | Pose |
|---|---|
| 0.0 | Wide stance: legs 6° apart. `body` 3° forward. `right_arm` 15° forward (cleaver low and ready), `left_arm` 20° forward and 10° in (buckler up). `head` 5° down (glaring). |
| 1.5 | Breathe in: `body` up 0.5 px, `mantle` up 0.5 px, pauldrons rise 3°, `head` up 2°. Tabards swing 3° back. |
| 3.0 | Same as 0.0. |

**`walk`** (loop 1.4 s, in place, heavy stomp)
| Time | Pose |
|---|---|
| 0.0 | Contact: `right_leg` 25° forward, `left_leg` 25° back with `left_shin` 15° bent back. `root` down 1 px. `body` sways 3° toward the right leg. Sound: footstep. |
| 0.35 | Passing: legs at 0°, `right_shin` 25° bent (the back foot lifts), `root` up 0.5 px. `tabard_front` 10° back. |
| 0.7 | Contact, mirrored (left leg forward). `root` down 1 px. Footstep. |
| 1.05 | Passing, mirrored. `tabard_front` 10° forward. |
| 1.4 | Same as 0.0. |
Throughout: `right_arm` swings ±8° (the cleaver is heavy), `left_arm` ±15° opposite to the legs.

**`attack_cleave`** (once 1.6 s, hit 0.85): a flat sweep at waist height. Dodge: roll back or through.
| Time | Pose |
|---|---|
| 0.0 | Idle pose. |
| 0.60 | **Wind-up:** `body` twisted 45° to the right, `right_arm` swung back 80° and out 60° (cleaver held far back and flat: `cleaver` rotated 90° so the edge faces forward), `left_arm` 40° forward (buckler pointing at the player), `left_leg` 15° forward, `root` down 1 px. Sound: windup at 0.6. |
| 0.75 | Hold the wind-up with a 2° tremble (the "now dodge" beat). |
| 0.85 | **Strike (linear from 0.75):** `body` twisted 40° to the left, `right_arm` swept across the front to 60° inward, cleaver flat at waist height. Sound: swing at 0.78. |
| 1.00 | Follow-through: `body` 50° left, arm 80° inward. Punish window starts. |
| 1.6 | Back to idle pose. |

**`attack_overhead`** (once 2.2 s, hit 1.05): the big slam. The blade sticks in the ground: the best punish window in the fight. In phase 2 the code plays it 1.25× faster, and the left hand should look fine on the handle at either speed.
| Time | Pose |
|---|---|
| 0.0 | Idle pose. |
| 0.40 | `right_arm` rising, 90° forward. Sound: windup. |
| 0.90 | **Wind-up top:** `right_arm` straight up (175°), cleaver pointing backwards, `body` arched 15° back, `root` up 1 px (on his toes), `left_arm` 30° forward. Rise slowly from 0.4 to 0.9: the slow rise is the tell. |
| 1.05 | **Slam (linear from 0.90):** `right_arm` 60° forward, `body` 30° forward, `root` down 2 px, the blade's edge 3 px into the ground. Sound: impact (the code adds dust and screen shake). |
| 1.30 | Stuck: a 3° tug back on `right_arm` and `body`. |
| 1.55 | Another 3° tug, bigger effort (`body` up 1 px). |
| 2.00 | Pulls free: `right_arm` up to 30° forward, `body` upright. |
| 2.2 | Idle pose. |

**`death`** (hold last frame, 6.0 s): his last moment of clarity. Slow and quiet.
| Time | Pose |
|---|---|
| 0.0 | Idle pose (or phase-2 stance; the code blends it). |
| 0.40 | Staggers: `body` 15° back, `head` 10° up, arms 20° out. |
| 0.90 | The cleaver slips: the `cleaver` bone falls out of the hand, turning until it lies flat on the ground in front of him (about 14 px down). Sound: cleaver_drop at 1.0. |
| 1.60 | **Kneels on the right knee:** `root` down **5 px**, `right_leg` 0°, `right_shin` 90° back (lying on the ground), `left_leg` **about 67° forward**, `left_shin` **67° back** (so the shin stands upright and the boot is flat on the ground). `body` 10° forward, `head` 20° down, arms hanging. Why not 9 px: the legs are 6 px thick and the knee pivot sits in the middle, so the lying shin reaches 3 px below the knee; dropping 9 px sinks it into the floor. Check from the side that the right shin and the left boot touch y = 0 and don't go below it. |
| 2.20 | `left_arm` rises to the helmet (about 160° forward, hand at the head). |
| 3.00 | Lifts the helmet: `helmet` moves up 3 px. |
| 3.80 | Lowers the helmet with the hand: `left_arm` back down to 40° forward, `helmet` moving down and forward with it. |
| 4.40 | The helmet is set on the ground beside his left foot (about 25 px down and 6 px forward from where it started, tilted 10°). `head` lifts and looks **up 15°**: we see his grey hair and his face. (His last line appears as a subtitle here.) |
| 5.20 | `head` bows 25° down, `body` 5° forward, shoulders drop (arms 5° in). |
| 6.0 | Hold. The code fades him out with particles and drops the loot and his Keepsake. |

**`intro`** (once 4.0 s): plays when the player enters the arena (the title card appears at 1.0).
| Time | Pose |
|---|---|
| 0.0 | Standing, `head` bowed 20° (waiting). |
| 0.60 | `head` lifts to look at the player. |
| 1.20 → 1.80 | Raises the cleaver high (`right_arm` 170° up, `body` 10° back). |
| 2.00 | Slams it into the ground in front of him (`right_arm` 70° forward, `body` 20° forward, `root` down 1 px). Sound: impact. |
| 2.80 | Pulls it free. |
| 3.20 | Points the cleaver at the player (`right_arm` 90° forward). |
| 3.60 | Bangs the buckler on his chest once (`left_arm` 60° forward and 40° in, then back out). |
| 4.0 | Idle pose. |

**`attack_shield_bash`** (once 1.1 s, hit 0.65): short range, used when the player hugs him.
| Time | Pose |
|---|---|
| 0.0 | Idle pose. |
| 0.50 | **Wind-up:** `left_arm` pulled back 30° and in toward the chest (buckler facing forward), `body` twisted 25° left, `right_leg` 15° back. Sound: windup at 0.2. |
| 0.65 | **Bash (linear):** `left_arm` punched 85° forward, `body` twisted 25° right, `root` 2 px forward. Sound: shield_bash. |
| 0.80 | Hold. |
| 1.1 | Idle pose. |

**`call_bandits`** (once 2.0 s): at 75 % health he whistles and 2–3 bandits join (the code spawns them at 1.4).
| Time | Pose |
|---|---|
| 0.0 | Idle pose. |
| 0.50 | `left_arm` 140° forward and 30° in (fingers to the mouth), `head` 15° up. |
| 0.60 | Sound: whistle. |
| 1.10 | Hold. |
| 1.40 | Raises the cleaver as a signal (`right_arm` 170° up), `head` turns 30° toward the fort walls. |
| 2.0 | Idle pose. |

**`phase_transition`** (once 3.5 s): at 50 % health. The code makes him invulnerable while it plays.
| Time | Pose |
|---|---|
| 0.0 | Idle pose. |
| 0.50 | Staggers back: `body` 15° back, `root` 1 px back, arms out 20°. |
| 1.20 | Drops to the right knee (same kneel as `death` at 1.6), `head` 25° down. |
| 1.60 | Looks at the buckler (`head` turns 30° to the left, `left_arm` 60° forward). |
| 2.00 | Rips it off and throws it: `buckler` flies outward 20 px and down to the ground, spinning 180°. (The code hides it after this animation.) |
| 2.80 | Stands back up; `left_arm` swings over to grip the cleaver handle below the right hand: both arms 50° forward, `left_arm` 30° inward. |
| 3.10 | **Roar:** `head` 20° up, `body` arched 10° back, arms 10° out, `mantle` up 1 px. Sound: roar at 2.9. |
| 3.5 | Phase-2 stance. |

**`idle_phase2`** (loop 2.0 s)
| Time | Pose |
|---|---|
| 0.0 | **Phase-2 stance:** `right_leg` 10° back, `left_leg` 10° forward, `body` 8° forward, both hands on the cleaver held diagonally in front (`right_arm` 50° forward and 15° in, `left_arm` 50° forward and 30° in), `head` 5° down. |
| 1.0 | Faster, angrier breathing: `body` up 0.5 px, `mantle` up 0.5 px, arms 3° up. |
| 2.0 | Same as 0.0. |

**`walk_phase2`** (loop 1.1 s, in place): like `walk` at 0.0 / 0.3 / 0.55 / 0.85 / 1.1, but `body` stays 8° forward and **both arms keep the two-handed grip** (they only move ±5° together).

**`attack_combo`** (once 2.6 s, hits 0.70, 1.30, 2.00): three swings, the third is the big one.
| Time | Pose |
|---|---|
| 0.0 | Phase-2 stance. |
| 0.50 | **Wind-up 1:** cleaver over the right shoulder (arms 150° up), `body` twisted 30° right. Sound: windup at 0.3. |
| 0.70 | **Strike 1 (linear):** diagonal down to the left, arms 50° forward, `body` 30° left. Sound: swing at 0.65. |
| 0.95 | **Wind-up 2:** cleaver swung up over the left shoulder. |
| 1.30 | **Strike 2 (linear):** back-hand diagonal down to the right, `body` 30° right. Sound: swing at 1.25. |
| 1.65 | **Wind-up 3 (the long one):** both arms straight up (175°), `body` arched 15° back, `root` up 1 px. |
| 2.00 | **Strike 3 (linear):** overhead slam, arms 60° forward, `body` 30° forward, `root` down 2 px, blade into the ground. Sound: impact. |
| 2.6 | Back to phase-2 stance (pulling the blade free on the way). |

**`charge_windup`** (once 1.0 s): like a bull pawing the ground.
| Time | Pose |
|---|---|
| 0.0 | Phase-2 stance. |
| 0.20 | `right_leg` scrapes back 30° (`right_shin` 20° bent). Sound: scrape. |
| 0.40 | `right_leg` forward to 0°. |
| 0.60 | Scrapes back again. Sound: scrape. |
| 1.0 | **Charge pose:** `body` 30° forward, `head` 10° down (glaring up), cleaver pulled back to the right hip (both arms 30° back), `root` down 1.5 px. |

**`charge_run`** (loop 0.5 s, in place): the charge pose at full sprint.
| Time | Pose |
|---|---|
| 0.0 | Charge pose, `right_leg` 55° forward, `left_leg` 55° back with `left_shin` 40° bent. Tabards and `mantle` streaming 20° back. |
| 0.10 | Legs pass, `root` down 1.5 px. |
| 0.25 | Mirrored. |
| 0.35 | Legs pass, `root` down 1.5 px. |
| 0.5 | Same as 0.0. |

**`charge_crash`** (once 1.8 s): if he hits a wall or pillar he stuns himself. The player's big chance.
| Time | Pose |
|---|---|
| 0.0 | Charge pose. |
| 0.10 | **Impact:** `body` snaps 20° back, `head` 25° back, arms fly 40° out. Sound: crash. |
| 0.40 | Stagger: `root` down 2 px, `body` sways 10° left. |
| 0.80 | Sways 10° right. |
| 0.8 → 1.4 | Dazed: `head` wobbles ±10° side to side (3 wobbles). |
| 1.8 | Phase-2 stance. |

## 8. Done when

- [ ] Bone names exactly as in §5.1 (the code uses `head`, `helmet`, `cleaver`, `buckler`, the leg and shin bones)
- [ ] Knees work: the kneel pose in `death` and `phase_transition` looks grounded, not floating or sunk
- [ ] Silhouette reads at 20 blocks: plume, mantle, cleaver
- [ ] The story details are visible: scratched Crown sign, red sash over the old armor, mismatched pauldrons, faded blue tabard
- [ ] His face under the helmet is painted and looks human and tired
- [ ] All A animations (then B, then C) with exact names, lengths, loop modes and hit times; every first hit at least 0.6 s after the attack starts
- [ ] Files exported and named as in §4; concept images saved; art guide §8 checklist ticked

# Spec: Bog Troll (T2–T3 swamp mob and night-hunting mini-boss)

> Asset #22. A big, hunched, mossy troll from the swamps. Two versions: the common **bog troll** and the rare **armored troll** wandering mini-boss "that hunts at night" from the design bible. New trick: **knuckle-walking** (it runs on its hands and feet like a gorilla).
> Read the Art guide first.

## 1. What it is

Bog trolls live in swamps and mires (where the Witch-Queen of the Mire rules later). They're slow-witted and strong, throw rocks, and **regenerate** unless you finish them quickly. The armored troll is an old one that has hammered scrap armor from fallen knights onto itself and hunts players at night.

- **Tier:** T2–T3. **Where:** Overworld swamps and mangroves; the armored troll wanders any T2+ area at night.
- **Size in game:** about **3 blocks** tall standing (48 px), but it stands hunched at about 2.6. Hitbox 1.4 × 2.6.
- **One model, two textures, toggled armor:**

| Variant | Texture | Shown bones |
|---|---|---|
| Bog troll | `bog_troll.png` | — |
| Armored troll | `bog_troll_armored.png` | `armor_helm`, `armor_pauldron`, `armor_plate` |

## 2. Design

**Silhouette words:** hunched, huge-shouldered, long-armed, mossy. From 30 blocks you must see: **massive shoulders, a small head low between them, and knuckles near the ground**.

| Part | Look |
|---|---|
| Head | Small for the body, low and forward; a big **underbite** with two tusks pointing up, a wide flat nose, small sleepy-mean eyes, long drooping ears. Swamp grass and moss growing on top like hair. |
| Body | Huge shoulders and chest, a round belly, **moss and swamp weed** growing on its back and shoulders, a few **mushrooms** on its back. |
| Arms | Very long and thick, huge hands (knuckles drag). Carries a **club**: a gnarled log with a rock tied on. |
| Legs | Short, thick, bowed, big flat feet. |
| Clothing | A ragged loincloth of hide and reeds. |
| Armored troll | Scrap armor: a **dented knight's great helm** too small for its head (perched on top), one huge **pauldron** made of a shield, and a **breastplate** made of a cart's iron rim and plates, tied on with rope. Scars. |

**Colours:** new troll skin and swamp ramps below, moss, leather (hide), squire steel and rust (scrap armor), linen (tusks).

| Ramp | 1 darkest | 2 shadow | 3 base | 4 light | 5 highlight |
|---|---|---|---|---|---|
| Troll skin | `#2C3A34` | `#3E5248` | `#566E60` | `#728C7A` | `#94AA98` |
| Swamp mud | `#2A2418` | `#3E3422` | `#54482E` | `#6E5E3E` | `#8A7852` |

**Don't:** gore, skulls on its belt, human bones. It's a big dumb dangerous animal-person, a bit sad and funny when it sits to heal.

## 3. Concept prompt

> Concept art of a big hunched swamp troll, front, side and back views: huge shoulders and chest, a small head low between the shoulders with an underbite and two upward tusks, a wide flat nose, small eyes, long drooping ears, grey-green skin, moss and swamp grass growing on its head, back and shoulders with a few mushrooms, very long thick arms with huge hands, short bowed legs with big flat feet, a ragged hide loincloth, holding a gnarled log club with a rock tied to the end. A second version wearing scrap armor: a dented knight's helmet too small for its head, a big shoulder plate made from an old shield, an iron breastplate made from a cart wheel rim tied on with rope. Dangerous but a bit goofy, bright storybook fantasy colours, chunky blocky shapes, plain light background. No gore, no skulls, no bones, no dragons, no text.

Save picks in `art/concepts/bog_troll/`.

## 4. Files to make

| File | Folder |
|---|---|
| `bog_troll.bbmodel` | `art/blockbench/` |
| `bog_troll.geo.json` | `assets/geo/` |
| `bog_troll.animation.json` | `assets/animations/` |
| `bog_troll.png`, `bog_troll_armored.png` (128×128, same layout) | `assets/textures/entity/` |

## 5. Model

### 5.1 Bone hierarchy

```
root                          pivot 0, 0, 0
├── right_leg                 pivot R4, 14, 0
├── left_leg                  pivot L4, 14, 0
├── loincloth                 pivot 0, 15, -5
└── body                      pivot 0, 14, 0      (waist)
    ├── chest                 pivot 0, 24, 0      (bends forward: the hunch)
    │   ├── armor_plate       pivot 0, 30, -6
    │   ├── back_moss         pivot 0, 36, 5
    │   ├── head              pivot 0, 34, -6     (low and forward; the code turns it)
    │   │   ├── jaw           pivot 0, 34, -8
    │   │   ├── right_ear     pivot R4, 38, -6
    │   │   ├── left_ear      pivot L4, 38, -6
    │   │   └── armor_helm    pivot 0, 40, -6
    │   ├── right_arm         pivot R11, 36, 0
    │   │   ├── armor_pauldron  pivot R11, 36, 0
    │   │   └── right_forearm pivot R13, 22, 0
    │   │       └── right_hand  pivot R13, 8, 0
    │   │           └── club
    │   └── left_arm          pivot L11, 36, 0
    │       └── left_forearm  pivot L13, 22, 0
    │           └── left_hand pivot L13, 8, 0
```

### 5.2 Cubes

| Bone | Cube | Size (W×H×D) | From → To | Inflate | Notes |
|---|---|---|---|---|---|
| right_leg | leg | 7×12×7 | R1..R8, 2..14, −3.5..3.5 | 0 | Short and thick; bone tilted 5° out (bowed) |
| right_leg | foot | 8×2×10 | R0.5..R8.5, 0..2, −6..4 | 0 | Big flat foot |
| left_leg | (same 2) | mirrored | | | Mirror UV |
| loincloth | flap | 10×7×1 | −5..5, 8..15, −6..−5 | 0 | Ragged hide and reeds |
| body | belly | 16×10×12 | −8..8, 14..24, −6..6 | 0 | Round belly |
| chest | chest | 20×14×13 | −10..10, 24..38, −6..7 | 0 | Huge; the bone is tilted 20° forward in the rest pose (the hunch) |
| back_moss | moss | 16×4×8 | −8..8, 36..40, 0..8 | 0.5 | Moss mound with mushrooms painted |
| head | head | 8×7×8 | −4..4, 32..39, −13..−5 | 0 | Small, low and forward |
| head | nose | 4×3×2 | −2..2, 34..37, −15..−13 | 0 | Wide flat nose |
| jaw | jaw | 9×3×8 | −4.5..4.5, 30..33, −14..−6 | 0 | Underbite: sticks out 1 px past the head |
| jaw | tusk_r, tusk_l | 1×3×1 | R2..R3 / L2..L3, 33..36, −14..−13 | 0 | Tusks pointing up out of the jaw |
| right_ear | ear | 4×3×1 | R4..R8, 35..38, −8..−7 | 0 | Drooping: bone tilted 30° down |
| left_ear | ear | mirrored | | | |
| right_arm | upper | 7×14×7 | R9.5..R16.5, 22..36, −3.5..3.5 | 0 | Huge |
| right_forearm | lower | 6×14×6 | R10..R16, 8..22, −3..3 | 0 | |
| right_hand | hand | 7×6×7 | R9.5..R16.5, 2..8, −3.5..3.5 | 0 | Huge; knuckles at the bottom front |
| left arm / forearm / hand | (same 3) | mirrored | | | Mirror UV |
| club | handle | 3×3×10 | R11.5..R14.5, 3.5..6.5, −10..0 | 0 | Gnarled log, points forward out of the fist |
| club | head | 6×6×8 | R10..R16, 2..8, −18..−10 | 0 | Thicker end with a **rock** tied on (paint) |
| armor_helm | helm | 7×5×7 | −3.5..3.5, 39..44, −12.5..−5.5 | 0.25 | A knight's helm **too small**, perched on top, tilted 10° |
| armor_pauldron | shield | 10×2×10 | R9..R19, 35..37, −5..5 | 0 | An old round shield strapped on as a shoulder plate, tilted 20° out |
| armor_plate | plate | 14×10×1 | −7..7, 25..35, −7..−6 | 0.25 | Iron cart rim and plates tied on with rope |

**About 30 cubes** (budget 70).

**Rest pose:** hunched (the chest tilted 20° forward, built into the bone), arms hanging so the knuckles are just above the ground, club pointing forward.

## 6. Texture (128×128, two files)

| Part | Paint |
|---|---|
| skin | Troll skin ramps, rough: ramp 2 and 4 blotches, warts as single ramp-4 pixels with a ramp-2 underside (a few, not everywhere). Belly a shade lighter. Knuckles callused (ramp 5). |
| head | Small eyes (2×1, swamp mud ramp 4 irises, heavy ramp-1 lids), wide nostrils, **swamp grass and moss** growing on the top (vine green and moss, ragged). Ears with a notch. |
| jaw / tusks | Lower lip ramp 2, **tusks** linen ramps 3–5 with a ramp-2 tip stain. |
| back_moss | Moss mound with **3 mushrooms** (thorn red caps with linen spots) and a sprig of swamp reeds. |
| loincloth | Hide (leather ramps 2–4) and reeds (willow leaf ramp 3–4), muddy bottom edge (swamp mud). |
| legs / feet | Skin, **mud** up to the shins (swamp mud ramps 2–4), toenails linen ramp 3. |
| club | Gnarled wood (bark ramps), knots, a grey **rock** tied on with rope (linen ramp 2–3 bands). |
| armored: helm | Squire steel with **rust**, dented, a visor slit, a broken plume stub. |
| armored: pauldron | An old round shield: faded heraldic blue, a crown half scraped off, steel rim, rope straps. |
| armored: plate | An iron **cart-wheel rim** (squire steel ramps 1–3) bent round the chest, a couple of plates and **rope** lashings. Scars on the armored troll's arms (ramp 2 lines). |

## 7. Animations

File: `bog_troll.animation.json`. Names start with `animation.bog_troll.`.

**Telegraph rule:** first hit at least **0.7 s** after the start.

| Name | Length | Loop | Hit time | Priority |
|---|---|---|---|---|
| `idle` | 3.0 s | Loop | — | A |
| `walk` | 1.6 s | Loop | — | A |
| `attack_smash` | 1.6 s | Play once | 0.90 | A |
| `rock_throw` | 1.8 s | Play once | 1.10 (rock leaves) | A |
| `death` | 2.0 s | Hold on last frame | — | A |
| `run_knuckle` | 0.8 s | Loop | — | B |
| `regenerate` | 3.0 s | Loop | — | B |
| `roar` | 1.6 s | Play once | — | B |
| `hurt` | 0.4 s | Play once | — | B |

Sounds: `crownfall:entity.bog_troll.grunt`, `.step`, `.smash`, `.throw`, `.roar`, `.snore`, `.hurt`, `.death`.

### Keyframes

**`idle`** (loop 3.0 s)
| Time | Pose |
|---|---|
| 0.0 | Rest pose (hunched), `jaw` 5° open (mouth breathing). |
| 1.0 | `chest` up 1 px (big breath), arms swing 3° out. |
| 1.8 | Scratches its belly: `left_arm` 40° forward and 30° in, the hand on the belly, wiggles ±5° to 2.4. Sound: grunt at 1.8. |
| 3.0 | Same as 0.0. |

**`walk`** (loop 1.6 s): a heavy, rolling waddle.
| Time | Pose |
|---|---|
| 0.0 | `right_leg` 20° forward, `left_leg` 20° back. `body` rolls 6° toward the right leg. Arms swing ±12° opposite, knuckles brushing the ground. |
| 0.4 | Contact: `root` down 1 px. Sound: step. |
| 0.8 | Mirror. |
| 1.2 | Contact. Sound: step. |
| 1.6 | Same as 0.0. |

**`run_knuckle`** (loop 0.8 s): on all fours like a gorilla.
| Time | Pose |
|---|---|
| 0.0 | `chest` 45° more forward, arms 40° forward with the hands planted (y 0), legs 20° back. `head` up 20° (looking ahead). |
| 0.2 | Arms swing back (20° back) as the body vaults forward between them: `root` up 2 px, legs 30° forward. |
| 0.4 | Legs land, hands reaching forward again (arms 50° forward). `root` down 1 px. Sound: step. |
| 0.6 | Hands plant. |
| 0.8 | Same as 0.0. |

**`attack_smash`** (once 1.6 s, hit 0.90)
| Time | Pose |
|---|---|
| 0.0 | Idle. |
| 0.65 | **Wind-up:** `right_arm` raised 160° (club high over its head), `chest` arched 10° back (less hunched), `left_arm` 30° out. Sound: grunt at 0.3. |
| 0.80 | Hold, tremble 2°. |
| 0.90 | **Smash (linear):** `right_arm` 60° forward, club into the ground, `chest` 35° forward, `root` down 2 px. Sound: smash. |
| 1.00 → 1.30 | Stuck, pulling the club out. |
| 1.6 | Idle. |

**`rock_throw`** (once 1.8 s, rock leaves at 1.10): it tears a rock out of the ground and throws it (the code spawns the rock in the left hand at 0.5).
| Time | Pose |
|---|---|
| 0.0 | Idle. |
| 0.50 | Bends down, `left_hand` to the ground (`left_arm` 60° forward, `chest` 40° forward), grabs. |
| 0.85 | **Wind-up:** `left_arm` 170° up and back, the rock behind its head, `chest` arched 15° back, `right_leg` 15° back. |
| 1.10 | **Throw (linear):** `left_arm` 80° forward, `chest` 30° forward. Sound: throw. |
| 1.8 | Idle. |

**`regenerate`** (loop 3.0 s): it sits down to heal (the code plays this when it's low on health and alone).
| Time | Pose |
|---|---|
| 0.0 | Sitting: `root` down 12 px, legs 80° forward (sticking out in front), `chest` 10° forward, arms resting on the knees. `head` 10° down, eyes painted half-shut (no change needed). |
| 1.5 | `chest` up 1.5 px (deep breath), `jaw` 15° open. Sound: snore at 1.5. |
| 3.0 | Same as 0.0. |

**`roar`** (once 1.6 s): `chest` arches back to upright, arms spread 70° out, `head` 25° up, `jaw` 35° open from 0.4 to 1.0. Sound: roar at 0.4. The armored troll also beats its chest: both hands to the plate at 1.1 and 1.3.

**`hurt`** (once 0.4 s): `chest` 8° back, `head` 15° back, `jaw` 20° open. Back at 0.4.

**`death`** (hold, 2.0 s)
| Time | Pose |
|---|---|
| 0.0 | Idle. |
| 0.40 | Drops the club (it falls flat in front). Sways back: `chest` upright. |
| 0.90 | Slumps down: `root` down 8 px, legs 80° back (its short legs fold under it), `chest` 20° forward. Check from the side that the feet stay on y 0. |
| 1.50 | Topples forward onto its face: `root` rotated 80° forward (pivot at the feet), arms 30° out. Sound: death at 1.5. |
| 2.0 | Hold. The armored troll's helm rolls off: `armor_helm` 6 px forward and down, rotated 90°. |

## 8. Done when

- [ ] Bone names exactly as in §5.1 (the code toggles `armor_helm`, `armor_pauldron`, `armor_plate` and uses `head`, `club`)
- [ ] Reads at 30 blocks: huge shoulders, small low head, long arms
- [ ] Two textures on the same layout; the armored troll's scrap armor is clearly made of knight's leftovers
- [ ] `run_knuckle` uses the hands as feet and loops cleanly; `regenerate` sits it on the ground
- [ ] All A, then B animations; files named and placed as in §4; concepts saved; art guide §8 checklist ticked

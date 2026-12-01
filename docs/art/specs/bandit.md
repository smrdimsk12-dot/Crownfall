# Spec: Bandit (T1 mob, 4 variants)

> Asset #2 of the first three. Your first GeckoLib model: human-sized, so you can learn bones, pivots and animation on familiar proportions.
> Read `../art-guide.md` first.

## 1. What it is

The **Free Companies** are bandits and mercenaries who took over the old forts on the King's Road after the kingdom fell. They are the first enemy *faction* the player meets: they fight in groups, the archers hang back, the rogues flank, one whistles for help. They are not evil monsters; they're hungry people in patched clothes with a red scarf as their sign.

- **Tier:** T1 (mob level band 4 to 14). **Where:** Overworld, Bandit Forts, Watchtowers, ambush camps on roads.
- **One model, one animation file, four textures.** All four variants share the same cubes and bones; the code shows or hides gear bones and picks a texture per variant.
- **Size in game:** like a player (hitbox 0.6 × 1.95 blocks). The brute is the same model drawn 1.2× bigger by the code.

| Variant | Texture | Role | Gear bones shown | Weapon bones | Code scale |
|---|---|---|---|---|---|
| **Raider** | `bandit_raider.png` | Basic melee | `hood`, `scarf`, `pouch` | `weapon_shortsword` (or `weapon_club`) | 1.0 |
| **Archer** | `bandit_archer.png` | Ranged, keeps distance | `hood`, `scarf`, `quiver` | `weapon_bow`, `arrow` (only while drawing) | 1.0 |
| **Rogue** | `bandit_rogue.png` | Fast flanker, two daggers | `hood`, `scarf`, `scarf_tail` | `weapon_dagger_right`, `weapon_dagger_left` | 0.95 |
| **Brute** | `bandit_brute.png` | Slow, tanky, big club | `scarf` (worn as a neck kerchief), `pouch` | `weapon_club` | 1.2 |

(The **Bandit Captain** mini-boss gets its own spec later.)

## 2. Design

**Silhouette words:** hooded, scarf-masked, patched, wiry. The **pointed hood** and the **red scarf over the lower face** are the faction's signature: a player must recognise "bandit" from the hood shape alone at 20 blocks.

| Variant | Look |
|---|---|
| Raider | Brown leather jerkin over a linen shirt, patched trousers, red scarf over nose and mouth, brown hood. A short sword with a nicked blade. |
| Archer | **Green hood** and green-brown clothes (forest camouflage), red scarf, quiver of arrows over the back, simple wooden longbow. |
| Rogue | **Dark grey-blue clothes** (rogue cloth ramp), dark hood, red scarf with a long **tail fluttering behind**, two daggers. Leaner look: paint narrower highlights. |
| Brute | No hood: shaved head with a short beard and a scar across the eyebrow, red scarf tied around the neck, **bare muscular arms** (skin), a heavy leather vest with iron studs, big wooden club bound with iron bands (no spikes). |

**Colours:** leather, linen, bandit red, hood green, rogue cloth and skin ramps from the art guide §3.2. Use a different skin ramp for each variant (raider skin A, archer skin B, rogue skin C, brute skin A or B). The **red scarf** (bandit red ramp) is on every variant; it's the faction colour, so no other part of a bandit is that red.

**Don't:** skulls, gore, blood stains, dragons, gold, or anything that makes them look demonic. They are people.

## 3. Concept prompts

**Image generator:**

> Character concept sheet for a medieval fantasy bandit faction, four characters standing side by side in front view: a hooded raider with a brown leather jerkin and short sword, a hooded archer in green with a longbow and quiver, a lean rogue in dark grey-blue with two daggers and a long red scarf tail, and a big bald brute with a short beard, bare arms, studded leather vest and a heavy wooden club. All four wear a red scarf over the lower face or around the neck as a gang sign. Patched, practical clothes, hungry and scrappy rather than evil. Bright storybook fantasy colours, clear silhouettes, blocky low-poly shapes that could be built from cubes, plain light background. No skulls, no blood, no dragons, no text.

**Tripo3D (text to 3D), one variant at a time:**

> Blocky cube-based medieval bandit in Minecraft-like proportions (head 8x8x8, body 8x12x4, arms and legs 4x12x4), pointed brown hood, red scarf covering nose and mouth, brown leather jerkin over a linen shirt, belt with a pouch, patched trousers, leather boots, holding a short sword, T-pose, plain colours, no dragons.

Swap the middle part for the archer, rogue and brute descriptions above. Save picks in `art/concepts/bandit/`.

## 4. Files to make

| File | Folder (`assets/` = `custom-mod/src/main/resources/assets/crownfall/`) |
|---|---|
| `bandit.bbmodel` | `art/blockbench/` |
| `bandit.geo.json` | `assets/geo/` |
| `bandit.animation.json` | `assets/animations/` |
| `bandit_raider.png`, `bandit_archer.png`, `bandit_rogue.png`, `bandit_brute.png` | `assets/textures/entity/` |

Model identifier in Blockbench: `bandit`.

## 5. Model

### 5.1 How to read the tables

- Units are pixels (1/16 block). **Y** is up from the feet. **Z: negative = front** (the side the bandit faces).
- **R / L:** `R4..R8` means "from 4 to 8 units out on the character's **right** side". Build the right side first, then mirror it to the left with the same numbers (duplicate, flip, tick Mirror UV).
- Positions are the cube's "From" and "To" corners. Sizes are whole numbers (Box UV). A few positions end in .5 so a 1-px-thick weapon sits centred in the hand; that is fine.

### 5.2 Bone hierarchy

```
root                      pivot 0, 0, 0
├── right_leg             pivot R2, 12, 0
├── left_leg              pivot L2, 12, 0
└── body                  pivot 0, 12, 0        (the waist: leans and twists)
    ├── pouch             pivot 0, 13, 3
    ├── quiver            pivot 0, 18, 3        (rotated 22.5° on Z, never animated)
    ├── head              pivot 0, 24, 0        (the code turns this to look at the player)
    │   ├── hood          pivot 0, 24, 0
    │   ├── scarf         pivot 0, 24, 0
    │   └── scarf_tail    pivot 0, 26, 5
    ├── right_arm         pivot R5, 22, 0
    │   └── right_hand    pivot R6, 13, 0       (no cubes of its own; weapons live here)
    │       ├── weapon_shortsword
    │       ├── weapon_club
    │       ├── weapon_dagger_right
    │       └── arrow
    └── left_arm          pivot L5, 22, 0
        └── left_hand     pivot L6, 13, 0
            ├── weapon_bow
            │   ├── bow_upper      pivot L6, 13.5, -1
            │   ├── bow_lower      pivot L6, 13.5, 1
            │   └── bow_string     pivot L6, 13, 0
            └── weapon_dagger_left
```

Weapon bones have their pivot at the hand pivot (R6/L6, 13, 0) unless shown otherwise.

### 5.3 Cubes

| Bone | Cube | Size (W×H×D) | From → To | Inflate | Notes |
|---|---|---|---|---|---|
| right_leg | leg | 4×12×4 | R0..R4, 0..12, −2..2 | 0 | |
| right_leg | boot | 4×5×4 | R0..R4, 0..5, −2..2 | 0.25 | Boot shaft, sits over the leg |
| left_leg | leg, boot | same, mirrored | L0..L4 | | Mirror UV, shares the right leg's texture area |
| body | torso | 8×12×4 | −4..4, 12..24, −2..2 | 0 | Shirt |
| body | jerkin | 8×12×4 | −4..4, 12..24, −2..2 | 0.25 | Vest/jerkin layer over the shirt |
| body | belt | 8×2×4 | −4..4, 12..14, −2..2 | 0.5 | |
| pouch | pouch | 4×3×2 | −2..2, 11..14, 2..4 | 0 | Hangs at the back of the belt |
| quiver | quiver | 4×11×3 | −2..2, 12..23, 2..5 | 0 | Bone rotated 22.5° on Z so it leans over the right shoulder |
| quiver | fletching | 2×3×1 | −1..1, 23..26, 3..4 | 0 | Arrow feathers sticking out |
| head | head | 8×8×8 | −4..4, 24..32, −4..4 | 0 | Face |
| hood | hood | 8×8×8 | −4..4, 24..32, −4..4 | 0.5 | Front face mostly open (transparent) around the eyes |
| hood | hood_tip | 4×3×2 | −2..2, 26..29, 4..6 | 0 | The pointed back of the hood: the silhouette! |
| scarf | scarf | 8×3×8 | −4..4, 24..27, −4..4 | 0.75 | Covers mouth and nose (bottom 3 rows of the face) |
| scarf_tail | tail | 2×6×1 | −1..1, 20..26, 5..6 | 0 | Hangs down the back of the neck, flutters |
| right_arm | arm | 4×12×4 | R4..R8, 12..24, −2..2 | 0 | |
| right_arm | sleeve | 4×12×4 | R4..R8, 12..24, −2..2 | 0.25 | |
| left_arm | arm, sleeve | same, mirrored | L4..L8 | | Mirror UV |
| weapon_shortsword | grip | 1×1×4 | R5.5..R6.5, 12.5..13.5, −2..2 | 0 | Points forward out of the fist |
| weapon_shortsword | crossguard | 1×4×1 | R5.5..R6.5, 11..15, −3..−2 | 0 | |
| weapon_shortsword | blade | 1×2×10 | R5.5..R6.5, 12..14, −13..−3 | 0 | Paint 1–2 nicks in the edge |
| weapon_club | handle | 2×2×6 | R5..R7, 12..14, −4..2 | 0 | |
| weapon_club | club_head | 3×3×6 | R4.5..R7.5, 11.5..14.5, −10..−4 | 0 | Wood with iron bands (painted) |
| weapon_dagger_right | grip | 1×1×2 | R5.5..R6.5, 12.5..13.5, −1..1 | 0 | |
| weapon_dagger_right | guard | 1×3×1 | R5.5..R6.5, 11.5..14.5, −2..−1 | 0 | |
| weapon_dagger_right | blade | 1×2×5 | R5.5..R6.5, 12..14, −7..−2 | 0 | |
| weapon_dagger_left | (3 cubes) | same, mirrored | L5.5..L6.5 | | Mirror UV |
| arrow | shaft | 1×1×12 | R5.5..R6.5, 12.5..13.5, −10..2 | 0 | Shown only while the archer draws |
| weapon_bow | grip | 1×3×2 | L5.5..L6.5, 11.5..14.5, −1..1 | 0 | Leather-wrapped |
| bow_upper | limb | 1×1×8 | L5.5..L6.5, 13..14, −9..−1 | 0 | Bone rotated so the tip bends 22.5° toward the target side |
| bow_lower | limb | 1×1×8 | L5.5..L6.5, 13..14, 1..9 | 0 | Mirror of the upper limb |
| bow_string | string | 1×1×18 | L5.5..L6.5, 15..16, −9..9 | 0 | Runs tip to tip on the archer's side of the bow; pulled back in `bow_draw` |

**Rest pose:** arms hang straight down, weapons point forward out of the fist (like a held item in vanilla). The bow lies along the Z axis in rest pose; when the arm is raised forward in `bow_draw` it becomes upright.

About **35 to 40 cubes** in total (budget 70). You can add up to ~20 small detail cubes (a second pouch, a patch on the knee, a rolled-down hood edge) as long as they sit in the bones above and don't change bone names.

## 6. Texture

Make it after the cubes are final (art guide §6.4). Expected size: **128×64** (Blockbench picks it; use 128×128 if it doesn't fit). **All four variant textures use the identical layout**: paint `bandit_raider.png` first, then *Save As* the other three and repaint.

What to paint on each part (variant notes after the slash):

| Part | Paint |
|---|---|
| head | Face: skin ramp; eyes are 2 px each, ramp-1 dark with a 1-px ramp-5 glint; eyebrows 1 px. Only the eyes and brows really show between hood and scarf, so make them expressive (slightly angry, tired). Brute: shaved scalp (skin ramp 4 with ramp 3 stubble dots), scar (ramp 2 line through the right brow), short beard on the bottom rows. |
| hood, hood_tip | Brown leather/cloth (raider) / hood green (archer) / rogue cloth (rogue) / brute: hidden, paint brown anyway. **Front face transparent** in a 6×3 window over the eyes (x of the head's front face cols 1–6, rows 3–5); the rest of the hood front frames the face. Fold lines 1 px darker on the sides. |
| scarf | Bandit red. A 1-px darker fold line across the middle. Knot on the back face (2×2 ramp 2). |
| scarf_tail | Bandit red, frayed bottom edge (alternate transparent pixels on the last row). |
| torso (shirt) | Linen, a laced collar V at the top front (2 px). |
| jerkin | Raider: leather with 2 patches in a different leather shade and visible stitches. Archer: green-brown leather. Rogue: rogue cloth with a diagonal strap across the chest. Brute: leather vest with **iron studs** (squire steel ramp 4 dots in a grid every 3 px), open at the arms. |
| belt | Leather, a small iron buckle (steel ramp). |
| pouch | Leather with a flap; 1 brass coin pixel peeking out (the only "gold" a bandit gets is brass). |
| quiver, fletching | Leather quiver, feathers in white-grey linen ramp with one red feather. |
| arm (skin) / sleeve | Raider/archer/rogue: sleeve covers the arm (linen or variant cloth), leather bracer on the bottom 4 rows. **Brute: sleeve transparent**, arm is bare skin with a leather bracer on the bottom 3 rows. |
| leg / boot | Patched trousers (raider linen-brown, archer green-brown, rogue dark, brute brown); boots in leather with a lighter cuff row. |
| weapons | Short sword: steel ramp blade, 1-px ramp-5 edge highlight, 2 nicks (ramp 2 notch). Club: wood (leather ramp works as wood) with two squire-steel bands. Daggers: steel blade, leather grip. Bow: wood (leather ramp), linen string. Arrow: wood shaft, steel tip. |

## 7. Animations

File: `bandit.animation.json`. All names start with `animation.bandit.`. Hit time = when the code deals damage.

| Name | Length | Loop | Hit time | Used by | Priority |
|---|---|---|---|---|---|
| `idle` | 2.4 s | Loop | — | All | A |
| `walk` | 1.0 s | Loop | — | All | A |
| `run` | 0.6 s | Loop | — | All (chasing, fleeing) | B |
| `attack_slash` | 0.9 s | Play once | 0.45 s | Raider | A |
| `attack_heavy` | 1.3 s | Play once | 0.80 s | Brute | B |
| `attack_stab` | 0.6 s | Play once | 0.30 s | Rogue | B |
| `bow_draw` | 1.0 s | Hold on last frame | — | Archer | A |
| `bow_release` | 0.35 s | Play once | 0.05 s (arrow leaves) | Archer | A |
| `hurt` | 0.3 s | Play once | — | All | B |
| `death` | 1.2 s | Hold on last frame | — | All | A |
| `call_for_help` | 1.2 s | Play once | — | All (first to spot the player) | B |

Priority **A** = needed for the first in-game test. Do all A animations first, then B.

### Keyframes

Angles are from the rest pose. "Forward" = toward the front (−Z). Use smooth interpolation unless the row says linear.

**`idle`** (loop 2.4 s)
| Time | Pose |
|---|---|
| 0.0 | Rest pose, but knees soft: both legs 3° forward, body leans 2° forward. Arms 4° out to the sides. |
| 1.2 | Breathe in: `body` up 0.5 px, arms 7° out, `head` tilts 3° to one side. `scarf_tail` swings 6° back. |
| 2.4 | Same as 0.0 (copy the first keyframe). |

**`walk`** (loop 1.0 s, in place)
| Time | Pose |
|---|---|
| 0.0 | `right_leg` 30° forward, `left_leg` 30° back. `left_arm` 25° forward, `right_arm` 12° back (smaller swing so the weapon doesn't flail). `body` twists 3° toward the forward leg. |
| 0.25 | Legs pass each other (0°). `root` down 0.5 px. |
| 0.5 | Mirror of 0.0: `left_leg` 30° forward, `right_leg` 30° back, arms swapped. |
| 0.75 | Legs pass, `root` down 0.5 px. `scarf_tail` 10° back. |
| 1.0 | Same as 0.0. |

**`run`** (loop 0.6 s, in place)
| Time | Pose |
|---|---|
| 0.0 | `body` leans 12° forward (keep it all the way through). Legs ±50°, arms ±45° opposite to legs. `scarf_tail` 35° back. |
| 0.15 | Legs pass, `root` down 1 px. |
| 0.3 | Mirror of 0.0. `scarf_tail` 25° back (flutter). |
| 0.45 | Legs pass, `root` down 1 px. |
| 0.6 | Same as 0.0. |

**`attack_slash`** (once 0.9 s, hit 0.45)
| Time | Pose |
|---|---|
| 0.0 | Rest. |
| 0.30 | **Wind-up:** `right_arm` raised up and back (about 150° back, 20° out), `body` twisted 20° to the right, `left_arm` 20° forward for balance, `right_leg` 10° back. |
| 0.45 | **Strike (linear from 0.30):** `right_arm` swung down across the body to 40° forward and 25° inward, `body` twisted 25° to the left. Weapon passes through the target here. Sound: `crownfall:entity.bandit.swing` at 0.35. |
| 0.65 | Follow-through held, arm slightly lower (30° forward). |
| 0.9 | Back to rest. |

**`attack_heavy`** (once 1.3 s, hit 0.80; brute)
| Time | Pose |
|---|---|
| 0.0 | Rest. |
| 0.55 | **Wind-up:** both arms raised high overhead (170° back), `left_hand` meets the club handle, `body` leans 10° back, `root` up 1 px (on tiptoes). |
| 0.70 | Hold, small 2° shake (the warning beat). |
| 0.80 | **Slam (linear):** arms down to 60° forward, `body` leans 25° forward, `root` down 1.5 px. |
| 1.05 | Hold the slam (club in the ground). |
| 1.3 | Back to rest. |

**`attack_stab`** (once 0.6 s, hit 0.30; rogue)
| Time | Pose |
|---|---|
| 0.0 | Rest, `left_arm` 20° forward (off-hand dagger ready). |
| 0.20 | **Wind-up:** `right_arm` pulled back 35°, `body` twisted 15° right, `right_leg` 15° back. |
| 0.30 | **Thrust (linear):** `right_arm` 85° forward (straight at the target), `body` twisted 15° left and leaning 10° forward, `left_arm` 20° back. |
| 0.6 | Back to rest. |

**`bow_draw`** (hold last frame, 1.0 s; archer)
| Time | Pose |
|---|---|
| 0.0 | Rest. |
| 0.30 | `left_arm` raised 90° forward (pointing at the target), bow upright. `right_arm` raised 90° forward and 20° inward so its hand meets the string. `body` turned 25° so the left shoulder points at the target. `head` stays toward the target. |
| 1.0 | **Fully drawn:** `right_arm` pulled back to 75° forward and 35° inward (hand at the chin). `bow_string` pulled back 4 px toward the archer, `bow_upper` and `bow_lower` bend 8° more. Hold. |

**`bow_release`** (once 0.35 s; archer)
| Time | Pose |
|---|---|
| 0.0 | Exactly the last frame of `bow_draw`. |
| 0.05 | **Release (linear):** `bow_string` and limbs snap back to rest, `right_arm` flicks 15° back. Sound: `crownfall:entity.bandit.bow_release`. |
| 0.35 | Arms lowered to 40° forward (ready for the next draw). |

**`hurt`** (once 0.3 s)
| Time | Pose |
|---|---|
| 0.0 | Current pose. |
| 0.08 | `body` bends 10° back and twists 5°, `head` 10° back, arms 10° out. |
| 0.3 | Back to the starting pose. |

**`death`** (hold last frame, 1.2 s)
| Time | Pose |
|---|---|
| 0.0 | Rest. |
| 0.25 | Knees buckle: `root` down 2 px, `body` 15° back, arms 30° out, `head` 15° back. |
| 0.45 | Weapons slip: weapon bones rotate 60° down out of the hand. |
| 1.0 | Fallen on the back: `root` rotated 90° backward (it pivots at the feet), arms spread 40°, one knee bent (`right_leg` 30° forward). |
| 1.2 | Hold. The code removes the body at 1.2 s with a puff of dust. |

**`call_for_help`** (once 1.2 s)
| Time | Pose |
|---|---|
| 0.0 | Rest. |
| 0.30 | `left_arm` raised 130° forward and 30° inward (fingers to the mouth under the scarf), `head` 10° up, `body` 5° back. Sound: `crownfall:entity.bandit.whistle` at 0.3. |
| 0.9 | Hold with a small 2° tremble. `right_arm` points forward 70° at the player ("there!") from 0.6. |
| 1.2 | Back to rest. |

## 8. Done when

- [ ] Bone names exactly as in §5.2 (the code toggles `hood`, `scarf`, `scarf_tail`, `pouch`, `quiver`, `weapon_*`, `arrow`)
- [ ] Pivots at the joints; arms swing from the shoulder, legs from the hip
- [ ] Four textures with the same layout; the red scarf on all of them; the hood shape readable from 20 blocks
- [ ] All A-priority animations done (then B), names/lengths/loop modes exactly as in §7
- [ ] Walk and run are in place and loop seamlessly
- [ ] Files exported and named as in §4; concept images saved; art guide §8 checklist ticked

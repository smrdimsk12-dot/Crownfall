# Spec: Coral Knight (T5 Sunken Kingdom mob, 2 variants)

> Asset #53. The drowned city's **harbour guard**, still at their posts after the sea came in. Their armor has grown over with **living coral**, and they carry **scallop-shell shields** and **boarding pikes**. Player-sized knights on the Cursed Templar's body plan (Spec 10), but proud and colourful: coral pink and orange on old steel, a sea-blue tabard.
> Read the Art guide first, and Spec 50 for the Sunken Kingdom ramps. Glow allowed (T5).

## 1. What it is

- **Tier:** T5. **Where:** the Sunken Kingdom: gates, the Avenue of Bells, the drowned barracks; they walk on the sea floor (they don't swim).
- **Size in game:** player-sized, **2 blocks**. Hitbox 0.7 × 2.0.
- **One model, two textures, toggled gear:**

| Variant | Texture | Shown gear bones | Role |
|---|---|---|---|
| **Shellguard** | `coral_knight_shellguard.png` + `_glow.png` | `shell_shield`, `cutlass` | Blocks with a big scallop shield, slashes with a cutlass |
| **Pikeman** | `coral_knight_pikeman.png` + `_glow.png` | `pike` | Long reach: thrusts and sweeps with a boarding pike |

**Mood:** like the Drowned King: drowned, but **not rotten**. Honour and duty, still.

## 2. Design

**Silhouette words:** knightly, crusted, lopsided (coral grows where it wants). From 15 blocks: **a knight with a coral crest growing out of one side of the helmet and a big shell shield**.

| Part | Look |
|---|---|
| Helmet | An open **sallet** (a rounded helmet with a long tail at the back) with a **branch of coral** growing out of one side like a plume. Inside: a drowned face (drowned skin), calm, eyes glowing **sea-glass**. |
| Body | A **breastplate** with coral and **barnacles** growing on the right shoulder and down the side, a **sea-blue tabard** with the city's badge (a **white ship**), a leather belt. |
| Arms and legs | Steel plates, coral crusting the joints on one side, sea boots. |
| Shellguard | A big **scallop-shell shield** (ribbed, fan-shaped, pink-cream) on the left arm and a **cutlass** (curved short sword) in the right. |
| Pikeman | A long **boarding pike** with a hooked head and a rope wrap. |

New ramp (the tabard):

| Ramp | 1 | 2 | 3 | 4 | 5 |
|---|---|---|---|---|---|
| Sea blue (Port Halcyon) | `#123A4E` | `#1C5670` | `#287694` | `#3E98B4` | `#6CBCD0` |

Also: coral, barnacle, drowned skin, sea-glass (Spec 50), squire steel (the old plates), leather.

## 3. Concept prompt

> Concept art of a drowned harbour guard knight from a sunken medieval city, front and back views, two versions: an open rounded sallet helmet with a branch of pink and orange coral growing out of one side like a plume, a calm pale blue-grey drowned face with glowing pale cyan eyes, an old steel breastplate with coral and barnacles growing over the right shoulder and down one side, a sea-blue tabard with a white ship badge, steel plates and sea boots. Version one holds a big fan-shaped ribbed scallop shell as a shield and a curved cutlass; version two holds a long boarding pike with a hooked head. Proud, dutiful, colourful, bright storybook fantasy style, blocky shapes that could be made from cubes, plain light background. No skull, no rot, no gore, no tentacles, no dragons, no text.

Save picks in `art/concepts/coral_knight/`.

## 4. Files to make

| File | Folder |
|---|---|
| `coral_knight.bbmodel` | `art/blockbench/` |
| `coral_knight.geo.json` | `assets/geo/` |
| `coral_knight.animation.json` | `assets/animations/` |
| `coral_knight_shellguard.png`, `coral_knight_shellguard_glow.png`, `coral_knight_pikeman.png`, `coral_knight_pikeman_glow.png` (64×64, same layout) | `assets/textures/entity/` |

## 5. Model

**Start from a copy of your Cursed Templar** (split arms and legs). Change the helm, add the coral, and swap the weapons:

### 5.1 Bone hierarchy

```
root                          pivot 0, 0, 0
├── right_thigh               pivot R2, 12, 0
│   └── right_shin            pivot R2, 6, 0
├── left_thigh                pivot L2, 12, 0
│   └── left_shin             pivot L2, 6, 0
└── body                      pivot 0, 12, 0
    ├── tabard                pivot 0, 12, -2.5    (swings slowly: water)
    ├── coral_growth          pivot R4, 22, 0      (the coral on the shoulder)
    ├── head                  pivot 0, 24, 0       (the code turns this)
    │   └── coral_plume       pivot R3, 31, 0      (sways)
    ├── right_upper_arm       pivot R5, 22, 0
    │   └── right_forearm     pivot R6, 17, 0
    │       ├── cutlass       pivot R6, 13, 0      (Shellguard; grip)
    │       └── pike          pivot R6, 13, 0      (Pikeman; grip)
    └── left_upper_arm        pivot L5, 22, 0
        └── left_forearm      pivot L6, 17, 0
            └── shell_shield  pivot L6, 14, -3     (Shellguard; grip behind)
```

### 5.2 Cubes

Legs, body and arms **as the Cursed Templar** (Spec 10 §5.2). New and changed cubes:

| Bone | Cube | Size (W×H×D) | From → To | Inflate | Notes |
|---|---|---|---|---|---|
| head | face | 8×8×8 | −4..4, 24..32, −4..4 | 0 | The drowned face |
| head | sallet | 8×5×8 | −4..4, 28..33, −4..4 | 0.5 | The rounded helmet top (covers the top half) |
| head | sallet_tail | 6×2×4 | −3..3, 27..29, 4..8 | 0.25 | The long tail at the back, tilted 15° down |
| coral_plume | branch | 1×7×1 | R3..R4, 31..38, −0.5..0.5 | 0 | Tilted 20° out; add 2 side twigs (1×2×1) |
| coral_growth | lump | 4×5×5 | R3..R7, 18..23, −2.5..2.5 | 0.5 | Coral and barnacles on the right shoulder |
| coral_growth | lump_2 | 2×4×3 | R3.5..R5.5, 13..17, −1.5..1.5 | 0.25 | Down the side |
| tabard | tabard | 6×10×1 | −3..3, 8..18, −2.75..−1.75 | 0 | Front, the ship badge |
| cutlass | grip | 1×1×3 | R5.5..R6.5, 12.5..13.5, −1..2 | 0 | |
| cutlass | guard | 1×3×1 | R5.5..R6.5, 12..15, −2..−1 | 0 | A shell-shaped hand guard (paint) |
| cutlass | blade | 1×2×10 | R5.5..R6.5, 12..14, −12..−2 | 0 | Curved: paint the curve, the tip 1 px up |
| pike | shaft | 1×1×34 | R5.5..R6.5, 12.5..13.5, −22..12 | 0 | Held in the middle, 22 forward |
| pike | head | 1×3×5 | R5.5..R6.5, 11.5..14.5, −27..−22 | 0 | Point |
| pike | hook | 1×3×1 | R5.5..R6.5, 14.5..17.5, −24..−23 | 0 | The boarding hook, curving back |
| shell_shield | shell | 10×10×1 | L1..L11, 9..19, −4..−3 | 0 | **Scallop**: a fan shape (paint the top corners transparent in a curve), ribs from the bottom hinge; in front of the hand, facing forward |
| shell_shield | hinge | 4×2×2 | L4..L8, 8..10, −4.5..−2.5 | 0 | The shell's hinge "ears" at the bottom |

About **30 cubes** (budget 60).

**Rest pose:** at attention, the shell shield in front of the left hand facing forward (**upright rule**), the cutlass pointing forward, the pike along Z point forward.

## 6. Textures (64×64)

| Part | Paint |
|---|---|
| Face | Drowned skin ramps 2–4, calm, a short beard on the Pikeman's texture, **eyes** sea-glass 4–5. |
| Sallet and plates | Squire steel ramps 2–4, **dull and spotted** (barnacle ramp 3 specks), a ramp-5 edge only on the top-left. |
| Coral | Coral ramps 2–5: branching, polyp dots (ramp 5). The lumps: coral and **barnacles** (barnacle ramps, round 2×2 with a ramp-1 dot) mixed. |
| Tabard | Sea blue ramps 1–4, the **white ship** badge (5×4, linen 5: a hull, a sail), a frayed hem. |
| Shell | Coral ramps 4–5 and linen 4–5 (pink-cream), **ribs** fanning from the hinge (ramp 3 lines), a ramp-5 edge on the top curve. |
| Cutlass | Steel blade with a ramp-5 edge on the curve, the shell guard brass (verdigris). |
| Pike | Ship's timber shaft (carved wood ramps), rope wrap (linen 2–3), steel head and hook. |

**Glow** (`_glow.png`): the eyes and the tips of the coral polyps (coral ramp 5 dots and sea-glass), about 20–30 px.

## 7. Animations

File: `coral_knight.animation.json`. Names start with `animation.coral_knight.`. **Underwater feel:** everything a little slower and floatier than the Templar (the tabard and coral plume drift). Blockable strikes have a **glint 0.15 s before the hit**.

| Name | Length | Loop | Hit times | Glint | Variant | Priority |
|---|---|---|---|---|---|---|
| `idle` | 3.0 s | Loop | — | — | Both | A |
| `walk` | 1.4 s | Loop | — | — | Both | A |
| `cutlass_slash` | 1.0 s | Play once | 0.50 | 0.35 | Shellguard | A |
| `shell_block` | 0.4 s, hold | Hold on last frame | — | — | Shellguard | A |
| `pike_thrust` | 1.1 s | Play once | 0.60 | 0.45 | Pikeman | A |
| `death` | 1.8 s | Hold on last frame | — | — | Both | A |
| `pike_hook` | 1.4 s | Play once | 0.70 (pulls the player in) | — | Pikeman | B |
| `salute` | 2.0 s | Play once | — | — | Both | B |
| `stand_guard` | 4.0 s | Loop | — | — | Both | B |

Sounds: `crownfall:entity.coral_knight.step` (muffled), `.clank`, `.bubbles`, `.salute`.

**`idle`** (loop 3.0 s): standing straight, the tabard drifting ±5° and the coral plume swaying ±8° (slow, out of step), `body` up 0.5 px at 1.5 (bubbles rising: sound at 1.5).

**`walk`** (loop 1.4 s): a slow, steady seabed march: thighs ±20°, shins bending 15°, the tabard trailing 8° back, the shield held steady and upright.

**`cutlass_slash`** (once 1.0 s, hit 0.50, glint 0.35): the cutlass raised over the right shoulder (`right_upper_arm` 130° up) by 0.30, held still (glint 0.35), a diagonal cut down to the left (`right_upper_arm` 40° forward and 30° in, `body` twisted 20° left) at 0.50; back by 1.0.

**`shell_block`** (0.4 s, hold): `left_upper_arm` 50° forward with the shell counter-rotated upright, `body` 5° forward. Hold.

**`pike_thrust`** (once 1.1 s, hit 0.60, glint 0.45): the pike drawn back (both arms 20° back, `body` twisted 15° right) by 0.40, held (glint 0.45), a long thrust (arms 60° forward, `body` 15° forward, the right leg lunging 30°) at 0.60; back by 1.1.

**`pike_hook`** (once 1.4 s, at 0.70): the pike thrust forward and **up** (arms 80° forward) at 0.50, then **yanked back and down** (arms 30° forward, `body` 10° back) at 0.70 (the code pulls the player in); back by 1.4.

**`salute`** (once 2.0 s): weapon raised before the face (`right_upper_arm` 90° forward, `right_forearm` 90° up), head 10° down at 0.6; hold to 1.4; back. (The coder decides when it plays, for example to a player who carries the Shard of Water.)

**`stand_guard`** (loop 4.0 s): at a post: the pike planted upright beside them (Pikeman: `right_upper_arm` 15° forward, the pike rotated upright), or the shield grounded (Shellguard: `left_upper_arm` 10° forward); the head turns slowly 25° left at 1.0, back at 2.0, 25° right at 3.0, back at 4.0.

**`death`** (hold 1.8 s): kneels slowly (thighs 80° forward, shins 90° back, `root` down 6 px by 1.0), plants the weapon (the pike or cutlass point down in front) and **bows the head** 30° at 1.4, like a knight resting. The code fades the glow. Hold.

## 8. Done when

- [ ] Bone names exactly as in §5.1 (the code toggles `shell_shield`, `cutlass`, `pike` and uses `head`)
- [ ] Clearly different from the Cursed Templar and the Hollow Knight: coral, the shell shield, the sea-blue tabard, a calm drowned face
- [ ] Drowned but not rotten; no skulls or tentacles
- [ ] The shell shield upright in every animation; the underwater drift on the tabard and plume
- [ ] All A, then B animations; files named and placed as in §4; concepts saved; art guide §8 checklist ticked

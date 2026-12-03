# Spec: The Hollow Host: Hollow Knight and Hollow Squire

> Asset #40. The **villains' army**: the Hollow Emperor's undead knights and the squires who followed them. They guard the Necropolis and the Throne Realm and march on the player's kingdom in invasions (T6–T8). **One model, two textures, toggled gear**, built on the Cursed Templar's body plan (Spec 10), so open your `cursed_templar.bbmodel` for reference.
> Read the Art guide first. **Glow textures are allowed** (T6+), and these get one.

## 1. What it is

When the Emperor was hollowed out, his oath spread to the knights who kept serving him: their armor kept marching after there was nothing left inside but a **cold teal light** where a person used to be. They are **an army**: they march in step, hold formation, and never speak.

**Don't mix them up with the Cursed Templar** (Spec 10). The Templar is sad, silver-blue, tarnished, alone. The Hollow Host is **dark, disciplined and many**: black-violet steel, the Emperor's purple and dull gold, and teal light leaking out of every gap.

| Variant | Texture | Shown gear bones | Role | Size (code scales) |
|---|---|---|---|---|
| **Hollow Knight** | `hollow_knight.png` + `hollow_knight_glow.png` | `great_helm`, `pauldrons`, `cape`, `longsword`, `tower_shield` | Front line: big shield, heavy cuts | 1.15× (about 2.3 blocks) |
| **Hollow Squire** | `hollow_squire.png` + `hollow_squire_glow.png` | `hood`, `spear`, `lantern` | Second line: spear thrusts from behind the knights, carries a lantern | 1.0× |

- **Tier:** T6–T8 (Necropolis, Throne Realm, kingdom invasions from T6).
- **Texture size:** 64×64 each.

## 2. Design

**Silhouette words:** tall, square, disciplined. From 20 blocks you must see **a dark armored line with teal eyes and a wall of tower shields**.

| Part | Knight | Squire |
|---|---|---|
| Head | A **great helm** with a **crown-shaped crest** (five short points along the top, the middle one broken off: the Emperor's broken crown) and a cross-shaped eye slit with teal light inside | A **mail hood** (no helmet) open at the face: inside, darkness and two teal points |
| Body | Black-violet **plate** with dull gold trim, a **purple tabard** with the **Hollow Crown** badge (a crown with an empty hole where its jewel should be) | A padded gambeson (dark purple) over mail, a smaller tabard |
| Shoulders | Big square **pauldrons** with gold edges | None |
| Back | A long torn **purple cape** | None |
| Weapons | A longsword (right) and a **tower shield** (left, tall and rectangular, the Hollow Crown on it) | A **spear** (two hands) and a **lantern** on the belt with a teal flame |
| The light | Teal light inside the eye slit and leaking from the **gaps** at the neck, elbows, waist and knees | The same, plus the lantern |

### New ramps

| Ramp | 1 darkest | 2 shadow | 3 base | 4 light | 5 highlight |
|---|---|---|---|---|---|
| Hollow steel (black-violet) | `#16141C` | `#24202E` | `#363044` | `#4C445E` | `#6A6080` |
| Emperor purple (faded) | `#2A1630` | `#40224A` | `#583266` | `#744686` | `#9464A6` |
| Dull gold | `#5A4A22` | `#7A6630` | `#9A8442` | `#B8A05A` | `#D2BC7C` |
| Crypt teal (glow) | `#14504A` | `#1E7A6E` | `#2EA894` | `#3FE0C5` | `#9AF2E2` |

## 3. Concept prompt

> Concept art of an army of hollow undead knights serving a fallen emperor, front and back views, two kinds: a tall knight in square black-violet plate armor with dull gold trim, a great helm with a crest of five short crown points (the middle one broken) and a cross-shaped eye slit glowing cold teal, a faded purple tabard with a crown badge that has an empty hole in its centre, big square shoulder plates, a long torn purple cape, a longsword and a tall rectangular tower shield; and a squire in a dark purple padded coat over chain mail and a mail hood with only darkness and two teal points of light inside, holding a spear, a lantern with a teal flame on the belt. Teal light leaks from the gaps at the neck, elbows and knees where there is no body. Eerie but colourful, disciplined, storybook fantasy style, blocky shapes that could be made from cubes, plain light background. No skeletons, no skulls, no blood, no horns, no dragons, no text.

Save picks in `art/concepts/hollow_host/`.

## 4. Files to make

| File | Folder |
|---|---|
| `hollow_soldier.bbmodel` | `art/blockbench/` |
| `hollow_soldier.geo.json` | `assets/geo/` |
| `hollow_soldier.animation.json` | `assets/animations/` |
| `hollow_knight.png`, `hollow_knight_glow.png`, `hollow_squire.png`, `hollow_squire_glow.png` (64×64, same layout) | `assets/textures/entity/` |

## 5. Model

Pixels, Y up, Z negative = front. **Start from a copy of your Cursed Templar** (same split arms and legs) and change it as below.

### 5.1 Bone hierarchy

```
root                          pivot 0, 0, 0
├── right_thigh               pivot R2, 12, 0
│   └── right_shin            pivot R2, 6, 0
├── left_thigh                pivot L2, 12, 0
│   └── left_shin             pivot L2, 6, 0
└── body                      pivot 0, 12, 0
    ├── fauld                 pivot 0, 12, 0
    ├── cape                  pivot 0, 24, 2.5     (knight; swings)
    ├── lantern               pivot L4, 12, -1     (squire; on the belt, swings)
    ├── head                  pivot 0, 24, 0       (the code turns this)
    │   ├── great_helm        pivot 0, 24, 0       (knight)
    │   └── hood              pivot 0, 24, 0       (squire)
    ├── pauldrons             pivot 0, 22, 0       (knight)
    ├── right_upper_arm       pivot R5, 22, 0
    │   └── right_forearm     pivot R6, 17, 0
    │       ├── longsword     pivot R6, 13, 0      (knight; grip)
    │       └── spear         pivot R6, 13, 0      (squire; grip)
    └── left_upper_arm        pivot L5, 22, 0
        └── left_forearm      pivot L6, 17, 0
            └── tower_shield  pivot L6, 14, -3     (knight; grip behind the shield)
```

### 5.2 Cubes

Legs, body, fauld and arms: **as the Cursed Templar** (Spec 10 §5.2), same sizes and positions. New and changed cubes:

| Bone | Cube | Size (W×H×D) | From → To | Inflate | Notes |
|---|---|---|---|---|---|
| head | skull_dark | 6×7×6 | −3..3, 24..31, −3..3 | 0 | The **dark inside** (no face): painted dark with 2 teal eye pixels on the front; seen through the hood and the eye slit |
| great_helm | helm | 8×9×8 | −4..4, 24..33, −4..4 | 0.25 | Square great helm, cross-shaped eye slit |
| great_helm | crest | 8×2×1 | −4..4, 33..35, −0.5..0.5 | 0 | The five crown points (paint them; the middle one broken) |
| hood | hood | 8×9×8 | −4..4, 23..32, −4..4 | 0.5 | Mail hood; the **front face transparent** in the middle 4×5 (the open face) |
| hood | mantle | 10×2×6 | −5..5, 22..24, −3..3 | 0.5 | Mail over the shoulders |
| pauldrons | right | 6×4×6 | R3..R9, 20..24, −3..3 | 0.25 | Square, gold edge |
| pauldrons | left | 6×4×6 | L3..L9, 20..24, −3..3 | 0.25 | Mirror UV |
| cape | cape | 9×20×1 | −4.5..4.5, 4..24, 2.5..3.5 | 0 | Long, torn at the bottom (transparent notches) |
| lantern | frame | 3×4×3 | L2.5..L5.5, 7..11, −2.5..0.5 | 0 | Iron frame, the teal flame painted inside |
| lantern | handle | 1×2×1 | L3.5..L4.5, 11..13, −1.5..−0.5 | 0 | |
| longsword | grip | 1×1×4 | R5.5..R6.5, 12.5..13.5, −1..3 | 0 | |
| longsword | guard | 6×1×1 | R3..R9, 12.5..13.5, −2..−1 | 0 | |
| longsword | blade | 1×2×16 | R5.5..R6.5, 12..14, −18..−2 | 0 | Hollow steel, teal fuller (glow) |
| spear | shaft | 1×1×34 | R5.5..R6.5, 12.5..13.5, −22..12 | 0 | Held in the middle: 22 forward, 12 back |
| spear | head | 1×4×5 | R5.5..R6.5, 11..15, −27..−22 | 0 | Leaf-shaped point |
| spear | pennant | 1×4×4 | R5.5..R6.5, 13.5..17.5, −22..−18 | 0 | A small purple flag under the head |
| tower_shield | shield | 9×16×1 | L1.5..L10.5, 8..24, −4..−3 | 0 | Tall rectangle in front of the hand, facing forward; the Hollow Crown painted on it |

About **34 cubes** (budget 60).

**Rest pose:** at attention, legs together, arms down, sword forward, the tower shield in front of the left hand facing forward (**upright rule** from the Pack 3 fix list). The spear lies along Z, point forward.

## 6. Textures (64×64)

| Part | Knight | Squire |
|---|---|---|
| Armor plates | Hollow steel ramps 2–4, a ramp-5 edge only on the top-left; **dull gold** trim (1 px) along every plate edge | Mail (hollow steel 2–3 in a 1-px checker) under a dark purple gambeson (emperor purple 1–3) with stitched lines |
| Tabard | Emperor purple, the **Hollow Crown** badge (7×6: dull gold crown, an **empty hole** in its centre in hollow steel ramp 1) | A smaller tabard, the badge 5×4 |
| Helm / hood | The great helm with a cross-shaped eye slit (ramp 1); the **crest's** five points dull gold, the middle one a stump | Mail hood, the open face dark |
| The dark inside | **Hollow steel ramp 1** everywhere there's no body (neck, gaps at the elbows, knees and waist, the inside of the hood) with **teal wisps** (crypt teal 3–4, 2–3 px) | Same |
| Cape | Emperor purple, torn into 3 tails, a dull gold hem | — |
| Weapons | Sword: hollow steel, a **teal fuller** line. Shield: emperor purple field, the Hollow Crown in dull gold, hollow steel rim | Spear: dark wood (frame wood ramps), hollow steel head, a purple pennant. Lantern: iron with a teal flame |

**Glow textures** (`_glow.png`, same layout): **only** the eye pixels, the teal wisps in the gaps, the sword's fuller and the lantern flame, in crypt teal ramps 4–5. About 40–60 pixels for the knight, 30–40 for the squire. Everything else transparent.

## 7. Animations

File: `hollow_soldier.animation.json`. Names start with `animation.hollow_soldier.`. Like the Templar, every **blockable** strike has a **glint pose 0.15 s before the hit**. First hit at least **0.40 s** after the start.

| Name | Length | Loop | Hit times | Glint | Variant | Priority |
|---|---|---|---|---|---|---|
| `idle` | 3.0 s | Loop | — | — | Both | A |
| `march` | 1.0 s | Loop | — | — | Both | A |
| `attack_cut` | 1.1 s | Play once | 0.50 | 0.35 | Knight | A |
| `shield_wall` | 0.6 s in, then hold | Hold on last frame | — | — | Knight | A |
| `attack_thrust` | 1.0 s | Play once | 0.55 | 0.40 | Squire | A |
| `death` | 1.6 s | Hold on last frame | — | — | Both | A |
| `shield_bash` | 1.0 s | Play once | 0.45 | — (unblockable: no glint) | Knight | B |
| `raise_lantern` | 2.0 s | Play once | 1.20 (the code calls more soldiers) | — | Squire | B |
| `salute` | 2.0 s | Play once | — | — | Both | B |

Sounds: `crownfall:entity.hollow_soldier.step` (heavy, in step), `.clank`, `.hum` (a low cold hum), `.fade`.

**`idle`** (loop 3.0 s): perfectly still at attention, which is what makes them creepy. Only `head` turns 10° to one side at 1.0 and back at 2.0, the `cape` sways 3°, the lantern swings 5°. Sound: hum at 0.5.

**`march`** (loop 1.0 s): a **parade march**, stiff and in step: thighs ±25° with the shins **straight** (no knee bend: they don't walk like people), arms ±10° stiff, `body` doesn't bob at all. The cape swings ±6° 0.1 s late. Sound: step at 0.0 and 0.5.

**`attack_cut`** (once 1.1 s, hit 0.50, glint 0.35): `right_upper_arm` up and back (140° up) at 0.35 and **holds still** (glint), a straight downward cut to 30° forward at 0.50, `body` 10° forward; back by 1.1. The shield stays upright in front.

**`shield_wall`** (0.6 s, hold): the knight plants the shield: `left_upper_arm` 50° forward with the shield counter-rotated upright (upright rule), `body` 5° forward, right leg 15° back. Hold. (The code plays it when knights line up.)

**`attack_thrust`** (once 1.0 s, hit 0.55, glint 0.40): the squire draws the spear back (both arms pulled 20° back, `body` twisted 15° right) at 0.40 and holds (glint), then a **long thrust**: arms 60° forward, `body` 15° forward, right leg lunging 30° forward at 0.55; back by 1.0.

**`death`** (hold 1.6 s): **the light goes out.** 0.0: a jolt (`body` 5° back). 0.4: the head drops 30°. 0.8: the knees give (thighs 40° forward, shins 80° back, `root` down 5 px). 1.2: falls forward onto the shield or the spear (`body` 60° forward, `root` down 9 px). The code turns off the glow texture and lets a teal wisp rise. Hold.

**`shield_bash`** (once 1.0 s, hit 0.45): a quick shove: `left_upper_arm` 70° forward (shield still upright), `body` 15° forward, the left leg steps 25° forward at 0.45. No glint: the player must roll.

**`raise_lantern`** (once 2.0 s, at 1.20): the squire lifts the lantern high: rotate the `lantern` bone up with the left arm (`left_upper_arm` 150° up, the lantern 140° to stay hanging down) at 1.0, hold to 1.6, back at 2.0.

**`salute`** (once 2.0 s): the sword (or spear) raised in front of the face: `right_upper_arm` 90° forward, `right_forearm` 90° up at 0.6, `head` 10° down; hold to 1.4; back at 2.0. (Used before boss fights, in formation: very eerie.)

## 8. Done when

- [ ] Bone names exactly as in §5.1 (the code toggles `great_helm`, `hood`, `pauldrons`, `cape`, `longsword`, `spear`, `lantern`, `tower_shield`)
- [ ] Clearly different from the Cursed Templar at 20 blocks: dark, purple and dull gold, teal light, tower shields
- [ ] Glow textures with only the eyes, gaps, fuller and lantern; no skulls, no skeletons, no bones showing
- [ ] Shield upright in every animation; the march stiff and in step
- [ ] All A, then B animations; files named and placed as in §4; concepts saved; art guide §8 checklist ticked

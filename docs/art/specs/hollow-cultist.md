# Spec: Hollow Cultist (caster, 2 variants)

> Asset #41. The **living** followers of the Hollow Emperor: people who believe that giving up your memories and your name is the way to stop hurting. They hide in the Necropolis, lead rituals in Overworld ruins, and march with the Hollow Host. **Casters**: they hang back, throw teal bolts, curse the player and call hollow wisps. Player-sized, so it's a quick model on the Bandit's body (Spec 2).
> Read the Art guide first. Glow textures allowed (T6+).

## 1. What it is

- **Tier:** T5–T8 (first seen in late-T5 Overworld ruins, then the Necropolis and the Throne Realm).
- **Size in game:** player-sized, **2 blocks**. Hitbox 0.6 × 1.95.
- **One model, two textures, toggled gear:**

| Variant | Texture | Shown gear bones | Role |
|---|---|---|---|
| **Acolyte** | `hollow_acolyte.png` + `_glow.png` | `censer`, `plain_mask` | Throws teal bolts, swings a smoking censer |
| **Hollow Priest** | `hollow_priest.png` + `_glow.png` | `crown_mask`, `staff`, `mantle` | Leads: curses the player, calls hollow wisps |

## 2. Design

**Silhouette words:** tall hood, long robe, a mask with no face. From 15 blocks: **a hooded figure in purple with a blank gold mask and a teal light**.

| Part | Acolyte | Priest |
|---|---|---|
| Head | A deep **hood**, inside it a **plain mask**: smooth, dull gold, no mouth, two narrow eye slits (teal light behind them) | The same hood with a taller point, the mask with a **crown carved on the forehead** whose centre jewel is a hole |
| Body | A long **robe** (emperor purple) to the ground, a rope belt with paper tags (their old names, written and crossed out) | A heavier robe with a **mantle** (a short cape over the shoulders) in dull gold, embroidered with the Hollow Crown |
| Hands | Pale grey gloves | Same |
| Gear | A **censer** on a chain (a little lantern-ball swinging, teal smoke) | A **staff** topped with a **hollow crown** ring (empty in the middle), a teal light floating inside the ring |

**No faces are ever shown** (the mask is the point: they gave up their faces). No skulls, no bones, no blood.

Colours: emperor purple, dull gold, hollow steel (Spec 40), linen (paper tags, ramp 4–5), skin-free grey for the gloves (squire steel ramps 3–4), crypt teal (glow).

## 3. Concept prompt

> Concept art of two cultists of a fallen emperor, front and back views: tall hooded figures in long faded purple robes to the ground, each face hidden behind a smooth dull-gold mask with no mouth and two narrow eye slits with cold teal light behind them, rope belts hung with little paper tags. The first swings a small round censer on a chain trailing teal smoke. The second wears a dull gold short cape embroidered with a crown that has an empty hole in its centre, a mask with a crown carved on the forehead, and holds a tall staff topped with a hollow crown-shaped ring with a teal light floating inside. Eerie but colourful, storybook fantasy style, blocky shapes that could be made from cubes, plain light background. No skulls, no bones, no blood, no horns, no dragons, no text.

Save picks in `art/concepts/hollow_cultist/`.

## 4. Files to make

| File | Folder |
|---|---|
| `hollow_cultist.bbmodel` | `art/blockbench/` |
| `hollow_cultist.geo.json` | `assets/geo/` |
| `hollow_cultist.animation.json` | `assets/animations/` |
| `hollow_acolyte.png`, `hollow_acolyte_glow.png`, `hollow_priest.png`, `hollow_priest_glow.png` (64×64, same layout) | `assets/textures/entity/` |

## 5. Model

### 5.1 Bone hierarchy

```
root                       pivot 0, 0, 0
├── right_leg              pivot R2, 12, 0
├── left_leg               pivot L2, 12, 0
├── robe                   pivot 0, 12, 0       (the skirt of the robe; swings)
└── body                   pivot 0, 12, 0
    ├── mantle             pivot 0, 24, 0       (priest)
    ├── head               pivot 0, 24, 0       (the code turns this)
    │   ├── plain_mask     pivot 0, 28, -4      (acolyte)
    │   └── crown_mask     pivot 0, 28, -4      (priest)
    ├── right_arm          pivot R5, 22, 0
    │   └── right_hand     pivot R6, 13, 0
    │       └── staff                           (priest)
    └── left_arm           pivot L5, 22, 0
        └── left_hand      pivot L6, 13, 0
            └── censer_chain   pivot L6, 12, -1   (acolyte; swings)
                └── censer     pivot L6, 6, -1
```

### 5.2 Cubes

| Bone | Cube | Size (W×H×D) | From → To | Inflate | Notes |
|---|---|---|---|---|---|
| legs | leg | 4×12×4 | R0..R4 / L0..L4, 0..12, −2..2 | 0 | Hidden by the robe; paint dark |
| robe | skirt | 8×12×4 | −4..4, 0..12, −2..2 | 1.0 | To the ground, wide |
| body | torso | 8×12×4 | −4..4, 12..24, −2..2 | 0.5 | |
| head | head | 8×8×8 | −4..4, 24..32, −4..4 | 0 | The **inside** of the hood: dark |
| head | hood | 8×9×8 | −4..4, 24..33, −4..4 | 0.75 | The front face transparent in the middle 6×6 |
| head | hood_point | 4×3×4 | −2..2, 33..36, −1..3 | 0.5 | Tilted 20° back |
| plain_mask | mask | 6×6×1 | −3..3, 25..31, −4.5..−3.5 | 0 | Flat, inside the hood opening |
| crown_mask | mask | 6×7×1 | −3..3, 25..32, −4.5..−3.5 | 0 | The crown carved on the top rows |
| mantle | mantle | 10×6×6 | −5..5, 18..24, −3..3 | 0.5 | Short cape |
| arms | sleeve | 4×12×4 | R4..R8 / L4..L8, 12..24, −2..2 | 0.5 | Wide sleeves, hands painted at the bottom; mirror UV |
| staff | shaft | 1×34×1 | R5.5..R6.5, −2..32, −2.5..−1.5 | 0 | Held upright |
| staff | ring | 6×6×1 | R3..R9, 32..38, −2.5..−1.5 | 0 | A ring: paint the middle 4×4 transparent |
| staff | light | 2×2×2 | R5..R7, 34..36, −3..−1 | 0 | The teal light inside the ring |
| censer_chain | chain | 1×6×1 | L5.5..L6.5, 6..12, −1.5..−0.5 | 0 | |
| censer | ball | 3×3×3 | L4.5..L7.5, 3..6, −2.5..0.5 | 0 | Pierced holes painted, teal inside |

About **20 cubes** (budget 60).

**Rest pose:** standing, arms down, the staff upright in the right hand (priest), the censer hanging from the left hand (acolyte).

## 6. Textures (64×64)

| Part | Paint |
|---|---|
| Hood and robe | Emperor purple ramps 1–4, folds as long vertical ramp-2 lines, the hem ragged. The **inside of the hood** hollow steel ramp 1. |
| Masks | Dull gold ramps 2–5, smooth (a ramp-5 shine line down the left side), **eye slits** 2×1 each in ramp 1 with teal behind. The priest's crown: five points carved (ramp 2 lines), the centre jewel a **hole** (ramp 1). |
| Belt and tags | Rope (linen ramp 2–3), **paper tags** (linen 4–5, 2×3 each) with tiny ink scribbles crossed out. |
| Mantle | Dull gold with the Hollow Crown badge on the back (7×6). |
| Gloves | Grey, no skin anywhere. |
| Staff | Hollow steel shaft with dull gold bands; the ring dull gold. |
| Censer | Hollow steel, pierced with teal holes. |

**Glow** (`_glow.png`): only the eye slits (behind the mask), the staff's light, the censer holes and 2–3 smoke wisps painted above the censer, crypt teal ramps 4–5. About 20–30 pixels.

## 7. Animations

File: `hollow_cultist.animation.json`. Names start with `animation.hollow_cultist.`.

| Name | Length | Loop | Hit / cast time | Variant | Priority |
|---|---|---|---|---|---|
| `idle` | 3.0 s | Loop | — | Both | A |
| `walk` | 1.4 s | Loop | — | Both | A |
| `cast_bolt` | 1.2 s | Play once | 0.70 (the bolt leaves) | Both | A |
| `death` | 1.4 s | Hold on last frame | — | Both | A |
| `cast_curse` | 1.8 s | Play once | 1.10 | Priest | B |
| `summon_wisps` | 2.4 s | Play once | 1.60 | Priest | B |
| `chant` | 4.0 s | Loop | — | Both (rituals) | B |
| `flee` | 0.8 s | Loop | — | Acolyte | B |

Sounds: `crownfall:entity.hollow_cultist.whisper`, `.chant`, `.cast`, `.fade`.

**`idle`** (loop 3.0 s): head tilted 10° to one side, slowly to the other at 1.5 (eerie, birdlike). The censer swings ±15° (acolyte). Sound: whisper at 2.0.

**`walk`** (loop 1.4 s): a slow **glide**: legs ±15° (under the robe), the `robe` swaying ±4°, arms still, hands together in front (both arms 30° forward and 20° in). `root` doesn't bob.

**`cast_bolt`** (once 1.2 s, bolt at 0.70): the free hand pulls back to the shoulder (`left_arm` 60° back and up) at 0.40, then **thrusts forward** palm out (`left_arm` 90° forward) at 0.70, `body` 10° forward. The priest uses the staff hand: `right_arm` points the staff forward (80° forward) at 0.70. Sound: cast at 0.65.

**`cast_curse`** (once 1.8 s, at 1.10): the priest raises the staff high (`right_arm` 160° up) at 0.6, the head tips back 20°, holds; **slams** the staff butt down (`right_arm` 30° forward) at 1.10, `body` 15° forward. Back at 1.8.

**`summon_wisps`** (once 2.4 s, at 1.60): both arms rise out to the sides (100° out) at 0.8, palms up, the head lifts 15°; a slow tremble (±2°) to 1.6; arms sweep down to the sides at 1.6 (the code spawns the wisps). Back by 2.4.

**`chant`** (loop 4.0 s): kneeling (legs 90° back, `root` down 6 px), hands together (arms 60° forward, 35° in), the head bowing 15° at 0.0 and 2.0 and lifting at 1.0 and 3.0. Sound: chant at 0.0.

**`flee`** (loop 0.8 s): the acolyte runs away: legs ±40°, the robe swinging ±10°, `body` 15° forward, one arm (`right_arm`) up over the head, the censer flailing ±40°.

**`death`** (hold 1.4 s): the cultist sinks to its knees (legs 90° back, `root` down 6 px at 0.6), the head drops 30°, then **the mask falls off** (move `plain_mask` / `crown_mask` 8 px down and 4 px forward, rotated 80° on X, at 1.0 to 1.4: it lands face-up on the ground). Behind it: only darkness under the hood. The code turns off the glow. Hold.

## 8. Done when

- [ ] Bone names exactly as in §5.1 (the code toggles `plain_mask`, `crown_mask`, `mantle`, `staff`, `censer_chain`)
- [ ] No face ever shows (mask, then darkness); no skulls or bones
- [ ] Glow only in the eyes, the staff light, the censer and its smoke
- [ ] The two variants read differently at 15 blocks (censer vs tall staff and gold mantle)
- [ ] All A, then B animations; files named and placed as in §4; concepts saved; art guide §8 checklist ticked

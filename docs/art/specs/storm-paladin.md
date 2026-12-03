# Spec: The Storm Paladin (T6 story boss, the fifth Pentarch)

> Asset #71. The **Pentarch of Sky**: Dame Seraphine Vale, Aldric's old squire, now a knight made of storm on top of a broken citadel in the sky. She's **smaller and faster** than the other Pentarchs: a human-sized duellist with a glaive who **dashes as lightning** between floating platforms. Her fight is about **moving under pressure**.
> Read the Art guide first, the Drowned King spec (Spec 50) for how a Pentarch spec works, and Ser Aldric (Spec 65): she was his squire, and they must look like they belong to the same story. **Glow textures are allowed** (T6). **No wings, no halo.**

## 1. What it is

**Dame Seraphine Vale** was Aldric's squire. She idolised him. When Aldric refused the king's bargain and walked away, she **followed the king instead**, and took the **Shard of Sky** to prove she was stronger than the man who'd abandoned her. It made her the storm: always moving, never resting, never satisfied.

Her fight **teaches moving under pressure**. In phase 1 she duels the player on the citadel's top, fast and precise. In phase 2 she **breaks the floor** (the code splits the arena into floating platforms) and dashes between them as a bolt of lightning, striking the platform the player stands on: the player has to keep jumping.

**Her story (show it in the art):** round her left upper arm, over the armor, is tied a **faded blue ribbon**: the twin of the one on Aldric's sword hilt. He tied it there the day he made her his squire. She's never taken it off, even as the storm. When she dies the storm clears, she unties it, and holds it out to Aldric. Her last line: *"I wanted you to be proud of me. That's all it ever was."*

- **Tier:** T6 story boss. **Where:** the Storm Citadel (Spec 72), the highest ruin in the Shattered Sky.
- **Size in game:** about **3 blocks** tall (48 px). Hitbox 1.0 × 2.9. Light and quick.
- **Two phases:** phase 1 (100 % to 50 %) **the duel**; phase 2 (50 % to 0 %) **the storm**.
- **Textures:** `storm_paladin.png` (128×128), `storm_paladin_glow.png`, and `storm_paladin_calm.png` (the death version, see §6).

## 2. Design

**Silhouette words:** tall, slim, fast, sharp, wind-blown. From 40 blocks: **a slim knight with a long glaive and a long cape and hair streaming sideways in a wind that never stops**.

| Part | Look |
|---|---|
| Head | An open-faced **sallet helm** with a high **crest like a lightning bolt** (a zigzag fin, 3 steps). Under it a young woman's face, about 35, fierce and tired, **white-blue eyes** that crackle. Long **white hair** (it was brown; the storm bleached it) streaming out behind the helm. |
| Body | Slim **storm plate**: steel gone **blue-violet** like a thundercloud, edged in white, with **lightning veins** running across the plates (glowing). A short **tabard** in heraldic blue (Aldric's old colour) with a **sun** on it, half covered by a **storm-grey cape** that's always blowing. |
| Arms | Long pointed **pauldrons**, swept back. The **blue ribbon** tied round the left upper arm, its tails blowing. Gauntlets with sharp knuckles. |
| Weapon | A **glaive**: a long spear with a curved **single-edged blade** (like a long knife on a pole), the blade's edge lined with lightning, a ring of **skyglass** at the collar. |
| Legs | Long, slim, armored, **knees**; pointed sabatons. |
| Motion | Everything that can blow **blows to one side** (her left: the wind comes from her right): hair, cape, ribbon tails, tabard. |

**Colours:** storm violet (new) for the plate, white edges (holy stone 4–5), lightning (new, glow), heraldic blue for the tabard and ribbon (faded), travel grey (Spec 65) for the cape, skin A, skyglass (Spec 56).

### New ramps

| Ramp | 1 darkest | 2 shadow | 3 base | 4 light | 5 highlight |
|---|---|---|---|---|---|
| Storm violet | `#1E1C3A` | `#2E2C56` | `#444276` | `#5E5E96` | `#8484B8` |
| Lightning (glow) | `#4A62C8` | `#6E8AE6` | `#9CB4F6` | `#C8DAFC` | `#F2F6FE` |
| Storm hair (white-blue) | `#8C96A8` | `#AAB4C4` | `#C8D0DC` | `#E0E6EE` | `#F4F7FA` |

## 3. Concept prompt

> Character concept art of a tragic storm knight woman boss, full body front view and back view. A tall slim fierce woman about thirty-five in sleek thundercloud blue-violet plate armor with white edges and glowing pale blue lightning veins running across the plates, an open-faced sallet helm with a high zigzag lightning-bolt crest, long white hair streaming sideways in a strong wind, crackling white-blue eyes, long swept-back pointed shoulder plates, a short faded blue tabard with a small sun on it, a storm-grey cape blowing to one side, and a faded blue ribbon tied round her left upper arm with its tails blowing. She holds a long glaive: a pole with a curved single-edged blade lined with lightning and a ring of pale cyan crystal at the collar. Fast, proud, sad. Bright storybook fantasy colours, dramatic wind, clear readable silhouette, blocky low-poly shapes that could be built from cubes, plain light background. No wings, no halo, no angels, no skulls, no dragons, no text.

> (Tripo3D) Blocky cube-based slim armored woman knight about 48 units tall: legs 4x20x4 with knees, torso 8x14x5, head 7x7x7 in an open helm with a zigzag crest, long hair blowing sideways, long pointed shoulder plates, a cape blowing to one side, a long glaive 60 units long in the right hand, T-pose, plain colours, no wings, no halo.

Save picks in `art/concepts/storm_paladin/`.

## 4. Files to make

| File | Folder |
|---|---|
| `storm_paladin.bbmodel` | `art/blockbench/` |
| `storm_paladin.geo.json` | `assets/geo/` |
| `storm_paladin.animation.json` | `assets/animations/` |
| `storm_paladin.png`, `storm_paladin_glow.png`, `storm_paladin_calm.png` (128×128, same layout) | `assets/textures/entity/` |

## 5. Model

Pixels, Y up, Z negative = front, R/L = her right and left.

### 5.1 Bone hierarchy

```
root                          pivot 0, 0, 0
├── right_thigh               pivot R2.5, 22, 0
│   └── right_shin            pivot R2.5, 11, -0.5
├── left_thigh                pivot L2.5, 22, 0
│   └── left_shin             pivot L2.5, 11, -0.5
└── body                      pivot 0, 22, 0
    ├── tabard                pivot 0, 22, -3     (blows)
    ├── cape                  pivot 0, 36, 3      (blows)
    │   └── cape_end          pivot 0, 24, 3.5    (blows more, 0.1 s late)
    ├── head                  pivot 0, 36, 0      (the code turns this)
    │   ├── crest             pivot 0, 43, 0
    │   └── hair              pivot 0, 41, 3.5    (streams)
    │       └── hair_end      pivot L2, 37, 8
    ├── right_upper_arm       pivot R5.5, 35, 0
    │   └── right_forearm     pivot R6, 28, 0
    │       └── glaive        pivot R6, 21, -1    (grip)
    └── left_upper_arm        pivot L5.5, 35, 0
        ├── ribbon            pivot L7, 32, 0     (tied round the arm; the tails blow)
        └── left_forearm      pivot L6, 28, 0
```

### 5.2 Cubes

| Bone | Cube | Size (W×H×D) | From → To | Inflate | Notes |
|---|---|---|---|---|---|
| right_thigh | thigh | 4×11×4 | R0.5..R4.5, 11..22, −2..2 | 0 | |
| right_shin | greave | 4×11×4 | R0.5..R4.5, 0..11, −2.5..1.5 | 0.25 | Knee cop painted at the top |
| right_shin | sabaton | 4×2×3 | R0.5..R4.5, 0..2, −5.5..−2.5 | 0 | Pointed toe |
| left legs | (same 3 cubes) | mirrored | L0.5..L4.5 | | Mirror UV |
| body | torso | 9×14×5 | −4.5..4.5, 22..36, −2.5..2.5 | 0 | Slim, the breastplate shaped |
| body | fauld | 10×3×6 | −5..5, 20..23, −3..3 | 0.25 | |
| tabard | tabard | 7×10×1 | −3.5..3.5, 12..22, −3.5..−2.5 | 0 | The sun on the front |
| cape | cape | 9×12×1 | −4.5..4.5, 24..36, 2.5..3.5 | 0 | |
| cape_end | cape_end | 9×10×1 | −4.5..4.5, 14..24, 3..4 | 0 | Ragged end |
| head | head | 7×7×7 | −3.5..3.5, 36..43, −3.5..3.5 | 0 | Her face in the open front |
| head | helm | 8×5×8 | −4..4, 39..44, −4..4 | 0.25 | Sallet, open face, a tail at the back (paint) |
| crest | crest_1 | 1×3×4 | −0.5..0.5, 44..47, −2..2 | 0 | The zigzag crest in 3 steps: |
| crest | crest_2 | 1×3×3 | −0.5..0.5, 46..49, 1..4 | 0 | each step offset back |
| crest | crest_3 | 1×3×2 | −0.5..0.5, 48..51, 3..5 | 0 | (the bolt), the top at y 51 |
| hair | hair | 6×5×4 | −3..3, 37..42, 3.5..7.5 | 0 | Streaming back; bone rotated 30° to her left |
| hair_end | hair_end | 4×4×5 | −2..2, 36..40, 7.5..12.5 | 0 | Thinner, further |
| right_upper_arm | pauldron | 5×4×6 | R4.5..R9.5, 32..36, −3..3 | 0.25 | Pointed, swept back: add a 2×2×3 point behind |
| right_upper_arm | arm | 3×7×3 | R5..R8, 28..35, −1.5..1.5 | 0 | |
| right_forearm | vambrace | 3×8×3 | R5..R8, 20..28, −1.5..1.5 | 0.25 | Gauntlet at the bottom |
| left arm | (same 3 cubes) | mirrored | L4.5..L9.5 | | Mirror UV |
| ribbon | knot | 4×1×4 | L4.5..L8.5, 31..32, −2..2 | 0.25 | Round the arm |
| ribbon | tails | 1×5×0 | L8.5..L9.5, 27..32, 0..0 | 0 | A flat plane: the two tails, blowing |
| glaive | shaft | 1×56×1 | R6..R7, −14..42, −1.5..−0.5 | 0 | Long, **upright at rest** |
| glaive | collar | 2×2×2 | R5.5..R7.5, 42..44, −2..0 | 0 | Skyglass ring |
| glaive | blade | 1×12×3 | R6..R7, 44..56, −3..0 | 0 | Curved single edge (paint the curve; the back straight), lightning on the edge |
| glaive | butt | 1×2×1 | R6..R7, −16..−14, −1.5..−0.5 | 0 | |

**About 32 cubes** (budget 120). Add up to ~30 detail cubes: plate edges, a belt with a sword-knot, the sun badge on the tabard as a 3×3×0 plate, small lightning-shaped spikes on the knee cops. Keep them inside the bones above.

**Rest pose:** standing straight, feet a little apart, the glaive upright in her right hand beside her (the blade above her head), the left hand on her hip. The hair, cape, ribbon tails and tabard blown **to her left** (the bones rotated 20–30° that way).

## 6. Texture (`storm_paladin.png`, 128×128)

| Part | Paint |
|---|---|
| Face | Skin A ramps 2–4, a **fierce, tired** face: strong brows, a set jaw, a small scar on the chin. **Eyes** 2×1 lightning ramp 4–5 (glow). |
| Hair | Storm hair ramps 1–5, long **streaming strands** (1-px lines of ramp 2/4 running back). |
| Plate | Storm violet ramps 1–4 with **white edges** (holy stone 4–5) on every plate, and **lightning veins**: thin 1-px zigzag lines of lightning ramps 3–5 across the breastplate, the pauldrons and the greaves (about 8 veins in all, branching). |
| Helm and crest | Storm violet with a white rim; the crest **lightning** ramps 2–5 (bright, glowing). |
| Tabard | Heraldic blue ramps 2–4, **faded** (ramp 4 patches), a small **sun** (linen 4–5) on the front, frayed hem. |
| Cape | Travel grey ramps 1–4, storm-dark, a ragged end. |
| Ribbon | Heraldic blue ramps 3–5, faded, one tail frayed: **exactly like Spec 30's Keepsake** and the ribbon on Aldric's sword. |
| Glaive | Shaft storm violet with white bands; the collar skyglass 3–5 with a sparkle; the blade steel (squire steel 3–5) with a lightning ramp-4–5 edge. |

**Glow** (`_glow.png`): the eyes, the lightning veins, the crest, the blade's edge, the skyglass collar. About 150–200 px.

**Calm texture** (`storm_paladin_calm.png`, same layout): the texture the code swaps in at death when the storm leaves her: the **lightning veins gone** (plain plate, scratched where they were), the plate **steel grey** (squire steel ramps 2–4, not violet), the eyes **brown** (leather 3 with a glint), and the hair **brown streaked with white** (leather ramps 2–4 with hair grey 4 streaks). Everything else the same. No glow texture for the calm version.

## 7. Animations

File: `storm_paladin.animation.json`. Names start with `animation.storm_paladin.`. Hit times are exact. **Every attack has a wind-up of at least 0.5 s** (she's fast: 0.5 s is her minimum, still readable).

| Name | Length | Loop | Hit times | Punish window | Phase | Priority |
|---|---|---|---|---|---|---|
| `idle` | 2.0 s | Loop | — | — | 1 and 2 | A |
| `run` | 0.6 s | Loop | — | — | 1 | A |
| `glaive_thrust` | 1.2 s | Play once | 0.70 | 0.80–1.10 | 1 and 2 | A |
| `glaive_spin` | 1.6 s | Play once | 0.80, 1.00 (two hits as it goes round) | 1.10–1.50 | 1 and 2 | A |
| `rising_cut` | 1.4 s | Play once | 0.80 (knocks the player up) | 0.90–1.30 | 1 | A |
| `death` | 10.0 s | Hold on last frame | — | — | 2 | A |
| `break_the_sky` (phase change) | 4.0 s | Play once | — (can't be hurt) | — | 1 → 2 | B |
| `bolt_dash` | 0.8 s | Play once | — | — | 2 | B |
| `call_lightning` | 2.0 s | Play once | 1.20 (the code strikes the player's platform) | 1.30–1.90 | 2 | B |
| `hover_taunt` | 2.4 s | Play once | — | 0.00–2.40 (open) | 2 | B |

Sounds: `crownfall:entity.storm_paladin.step`, `.swing`, `.thunder`, `.crack`, `.wind`, `.laugh` (short, bitter), `.last_words`.

**`idle`** (loop 2.0 s): **never still**: weight shifting from foot to foot (`root` 0.5 px left at 0.5, right at 1.5), the glaive twirled a quarter turn in her fingers at 1.0 (`glaive` 90° on Y and back by 1.3), the hair, cape and ribbon tails **flapping** in the wind (±8°, fast, out of step: hair at 0.0, cape at 0.1, ribbon at 0.2). `head` follows the player.

**`run`** (loop 0.6 s): a fast sprint, leaning forward 15°, legs ±40° with the shins bending 40°, the glaive held low and back in the right hand like a lance, the left arm pumping ±30°. The cape streams straight back (60° up).

**`glaive_thrust`** (once 1.2 s, hit 0.70): 0.50 drawn back: both hands on the shaft (`left_upper_arm` 60° forward and 30° in), `body` 30° right, the blade pointing at the player low, the back knee bent 20°; **0.70** a long **lunge**: `root` forward 6 px, the front leg 40° forward, the glaive thrust straight out (both arms 90° forward); 0.80–1.10 over-extended; back by 1.2. Sound: swing at 0.65.

**`glaive_spin`** (once 1.6 s, hits 0.80, 1.00): 0.50 the glaive held across her body, `body` 40° left (wound up); **0.80** spins **all the way round** (`body` rotates 360° on Y from 0.6 to 1.1), the glaive held out level at arm's length (both arms 90° out); hits at 0.80 and 1.00; 1.10–1.50 dizzy (she stumbles 1 px, `head` shakes 5°). Sound: swing at 0.75, 0.95.

**`rising_cut`** (once 1.4 s, hit 0.80): 0.55 crouched low (`root` down 4 px, knees bent 40°), the blade near the floor behind her (right arm 30° back); **0.80** an upward **sweep** from the floor to over her head (right arm 170° up, `body` straight, `root` up 2 px: she rises onto her toes). The code throws the player up. 0.90–1.30 she's open, arms high. Sound: crack at 0.8.

**`break_the_sky`** (once 4.0 s, can't be hurt): **she breaks the floor.**

| Time | Pose |
|---|---|
| 0.0 | Staggered: one knee down (`root` down 5 px), the glaive planted. |
| 1.00 | Rises, angry: stands, `head` 20° up. The wind **doubles**: the hair, cape and ribbon tails blow to 60° (all to her left). Sound: wind at 1.0. |
| 2.00 | Raises the glaive straight up over her head with both hands (`right_upper_arm` 170° up, `left_upper_arm` 160° up), up on her toes. |
| 2.60 | **Drives it down** into the floor in front of her (both arms 60° forward, `body` 20° forward, knees bent 25°). Sound: thunder at 2.6. The code cracks the arena into platforms at 2.8. |
| 4.0 | `idle` pose. |

**`bolt_dash`** (once 0.8 s): she becomes lightning: 0.0–0.2 crouch (`root` down 3 px), 0.2 **gone** (the whole model scaled to 0.1 by 0.25: the code shows a bolt of lightning and moves her), 0.55 back (scale 1 by 0.65) landing in a crouch, 0.8 standing. Sound: crack at 0.2 and 0.55.

**`call_lightning`** (once 2.0 s, strike at 1.20): she points the glaive at the sky (`right_upper_arm` 170° up) at 0.5, the left hand points at the player's platform (`left_upper_arm` 90° forward) at 0.8, holds; **1.20** the glaive sweeps down to point at the platform too (right arm 90° forward). The code strikes. Open 1.30–1.90. Sound: thunder at 1.2.

**`hover_taunt`** (once 2.4 s, open the whole time): on a platform out of reach, she **lowers the glaive** and looks at the player (or at Aldric): `head` tilted 10°, the left hand on her hip, a short bitter laugh at 0.6 (`body` shakes ±2°). At 1.6 she touches the **ribbon** on her arm with her right hand (`right_upper_arm` 40° forward and 60° in) without looking at it, then pulls the hand away fast at 2.0. Sound: laugh at 0.6.

**`death`** (hold, 10.0 s): **the storm clears.** The code stops the wind at 1.5, swaps to `storm_paladin_calm.png` and turns off the glow at 3.0, and plays the last line at 7.6.

| Time | Pose |
|---|---|
| 0.0 | `hover_taunt` start pose. The glaive slips from her hand (the `glaive` bone falls, rotated 90° to lie flat at 1.0). |
| 1.50 | The wind **stops**: the hair, cape, ribbon tails and tabard **fall straight down** (all those bones back to 0°) over 0.6 s. It's the first time they've been still. |
| 2.50 | She sinks to her knees (`root` down 10 px; both thighs 80° forward, shins 90° back), sitting back on her heels, hands in her lap. |
| 3.00 | The calm texture (the code). `head` 20° down. |
| 4.50 | Her right hand goes to the **ribbon** on her left arm and **unties it** (`right_upper_arm` 40° forward, 60° in; small pulls at 4.8 and 5.1). At 5.4 the code hides the `ribbon` bone from her arm and shows the ribbon item in her hand. |
| 6.20 | She holds it out in front of her, both hands cupped (both arms 60° forward), `head` lifts to look at someone (Aldric). |
| 7.60 | The last line. A small smile (paint nothing extra: the calm texture's face is already softer, mouth relaxed). |
| 10.0 | Hold. The code drops the Shard of Sky and the ribbon (her Keepsake). |

## 8. Done when

- [ ] Bone names exactly as in §5.1 (the code uses `head`, `hair`, `cape`, `ribbon`, `glaive`, `tabard`)
- [ ] The silhouette: the lightning crest, the long glaive and the streaming hair and cape readable from 40 blocks; **no wings, no halo**
- [ ] The wind always blows to her left until `death`, when everything falls still
- [ ] The ribbon matches Aldric's and Spec 30's Keepsake; the calm texture delivered
- [ ] Every attack's wind-up at least 0.5 s; hit times exact
- [ ] All A, then B animations; files named and placed as in §4; concepts saved; art guide §8 checklist ticked

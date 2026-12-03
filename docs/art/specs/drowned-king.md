# Spec: The Drowned King (T5 story boss, the third Pentarch)

> Asset #50. The **Pentarch of Water**: a giant drowned admiral in coral-crusted armor who rules a flooded capital under a bright, shallow sea. Same size of job as the Thornmother and Forgefather (Specs 18 and 42): knees, a big weapon, two phases, a death scene. His fight is about **water rising**.
> Read the Art guide first, and the Thornmother spec for how a Pentarch spec works. **Glow textures are allowed** (T5).

## 1. What it is

**Admiral Corwen Tidesworn** was the king's admiral and **Princess Elowen's godfather**. He promised to take her to see the sea when she was well. When the Crown shattered he took the **Shard of Water**, and it made his promise into a curse: he **drowned his own capital**, Port Halcyon, to bring the sea to her, and now waits on his sunken flagship for a girl who will never come.

His fight **teaches moving in water**: the arena **floods in steps**. In phase 1 the deck is dry and he fights with his halberd; in phase 2 **the tide comes in** (the code raises the water) and he moves through it like a fish, pulling the player under with waves.

**His story (show it in the art):** at his belt hangs a **glass bottle with a rolled paper inside**: a **child's drawing of a ship** (his Keepsake), kept dry for all these years. He never lets it get wet. At death he takes it out and looks at it. His last line: *"The tide's turning. She'd have loved the tide."*

- **Tier:** T5 story boss. **Where:** the Drowned Throne (Spec 51), on his sunken flagship in the middle of the drowned capital.
- **Size in game:** about **4.5 blocks** tall (72 px, the crown included). Hitbox 2.2 × 4.4.
- **Two phases:** phase 1 (100 % to 50 %) **on the deck**; phase 2 (50 % to 0 %) **the tide**: the arena floods to waist height, he swims and summons waves.
- **Textures:** `drowned_king.png` (256×256), `drowned_king_glow.png`.

## 2. Design

**Silhouette words:** tall, broad, barnacled, regal and sad. From 40 blocks: **a giant in a long admiral's coat with a crown of coral, holding a great halberd**.

| Part | Look |
|---|---|
| Head | A big old sailor's face, **pale blue-grey drowned skin**, a long **white beard** drifting as if underwater, kind tired eyes glowing **sea-glass** pale cyan. A **crown of branching coral** (pink and orange) grown onto an old admiral's bicorne hat. |
| Body | A long **admiral's greatcoat** (faded navy, tattered tails to the knees) over a **breastplate** crusted with **barnacles** and little shells, a **sash** of faded gold, brass buttons gone green. Seaweed hangs from his shoulders. |
| Belt | A broad belt with a **glass bottle** (the drawing rolled up inside, a cork with wax) hanging on the left hip, and a coiled rope. |
| Arms | Big, armored to the elbow with coral-crusted vambraces; the left hand bare (drowned skin). |
| Weapon | **Tidebreaker**: a great **halberd** with a curved **sea-glass blade** shaped like a breaking wave, on a ship's-timber shaft wrapped in rope, a ship's bell hanging at the base of the blade. |
| Legs | Tall sea boots with turned-down tops, coral growing on the toes, **knees**. |
| Details | A **starfish** on one shoulder, small fish (painted) swimming in his beard. Gentle, not scary: barnacles yes, rot no. |

### New ramps (the Sunken Kingdom colours)

| Ramp | 1 darkest | 2 shadow | 3 base | 4 light | 5 highlight |
|---|---|---|---|---|---|
| Drowned skin | `#4E6670` | `#6A8490` | `#8AA2AC` | `#AAC0C8` | `#CCDCE2` |
| Admiral navy (faded) | `#141E36` | `#1E2C4E` | `#2C3E68` | `#42588A` | `#647CAA` |
| Coral | `#7A2E34` | `#A8444A` | `#D06660` | `#EC8E7C` | `#F8BCA6` |
| Sea-glass (glow) | `#2E7A78` | `#44A4A0` | `#66C8C0` | `#94E2DA` | `#CAF4EE` |
| Barnacle | `#5E5A52` | `#7E7A70` | `#A09A8E` | `#BEB8AC` | `#DCD6CA` |

## 3. Concept prompt

> Character concept art of a tragic giant drowned sea admiral king, full body front view and back view. A huge broad old sailor with pale blue-grey drowned skin, a long white beard drifting as if underwater with tiny fish in it, kind tired eyes glowing pale sea-glass cyan, an old admiral's bicorne hat overgrown with a crown of branching pink and orange coral, a long tattered faded navy admiral's greatcoat to the knees, a breastplate crusted with barnacles and small shells, a faded gold sash, green-tarnished brass buttons, seaweed hanging from the shoulders, a starfish on one shoulder, a glass bottle with a rolled child's drawing inside hanging from his belt, tall sea boots with coral on the toes. He holds a great halberd with a curved sea-glass blade shaped like a breaking wave and a small ship's bell under the blade. Sad, regal, gentle. Bright storybook fantasy colours, sunlit underwater light, clear readable silhouette, blocky low-poly shapes that could be built from cubes, plain light background. No skulls, no rot, no gore, no tentacles, no dragons, no sea serpents, no text.

> (Tripo3D) Blocky cube-based giant drowned admiral about 72 units tall: legs 7x26x7 with knees and tall boots, torso 16x22x9 with a breastplate, a long coat skirt to the knees, head 9x9x9 with a long beard, a bicorne hat with coral branches, big arms, a great halberd in the right hand, a bottle on the left hip, T-pose, plain colours, no tentacles, no dragons.

Save picks in `art/concepts/drowned_king/`.

## 4. Files to make

| File | Folder |
|---|---|
| `drowned_king.bbmodel` | `art/blockbench/` |
| `drowned_king.geo.json` | `assets/geo/` |
| `drowned_king.animation.json` | `assets/animations/` |
| `drowned_king.png`, `drowned_king_glow.png` (256×256) | `assets/textures/entity/` |

## 5. Model

Pixels, Y up, Z negative = front, R/L = his right and left.

### 5.1 Bone hierarchy

```
root                          pivot 0, 0, 0
├── right_thigh               pivot R4.5, 28, 0
│   └── right_shin            pivot R4.5, 14, -1
├── left_thigh                pivot L4.5, 28, 0
│   └── left_shin             pivot L4.5, 14, -1
└── body                      pivot 0, 28, 0
    ├── coat_tail_l           pivot L4, 28, 4      (swing)
    ├── coat_tail_r           pivot R4, 28, 4
    ├── coat_front            pivot 0, 28, -5      (the front skirt, swings)
    ├── bottle                pivot L8, 28, -2     (hangs; the code hides it at death)
    ├── head                  pivot 0, 50, -1      (the code turns this)
    │   ├── beard             pivot 0, 52, -6      (drifts)
    │   └── hat               pivot 0, 59, 0
    │       └── coral_crown   pivot 0, 63, 0
    ├── right_upper_arm       pivot R10, 48, 0
    │   └── right_forearm     pivot R11, 38, 0
    │       └── halberd       pivot R11, 27, -1    (grip)
    └── left_upper_arm        pivot L10, 48, 0
        └── left_forearm      pivot L11, 38, 0
            └── left_hand     pivot L11, 28, 0
                └── drawing   pivot L11, 27, -2    (hidden until death)
```

### 5.2 Cubes

| Bone | Cube | Size (W×H×D) | From → To | Inflate | Notes |
|---|---|---|---|---|---|
| right_thigh | thigh | 7×14×7 | R1..R8, 14..28, −3.5..3.5 | 0 | Breeches |
| right_shin | boot | 7×14×7 | R1..R8, 0..14, −4.5..2.5 | 0.25 | Tall sea boot, turned-down top painted |
| right_shin | toe | 7×3×3 | R1..R8, 0..3, −7.5..−4.5 | 0 | Coral on the toe |
| left_thigh / left_shin | (same 3 cubes) | mirrored | L1..L8 | | Mirror UV |
| body | torso | 16×22×9 | −8..8, 28..50, −4.5..4.5 | 0 | Breastplate front, coat back |
| body | breastplate | 14×12×2 | −7..7, 36..48, −6..−4 | 0 | Barnacles painted |
| body | belt | 17×3×10 | −8.5..8.5, 28..31, −5..5 | 0 | |
| body | collar | 18×4×10 | −9..9, 48..52, −5..5 | 0.25 | High coat collar |
| coat_front | skirt | 16×12×1 | −8..8, 16..28, −5.5..−4.5 | 0 | Split in the middle (paint a gap) |
| coat_tail_l / coat_tail_r | tail | 8×16×1 | L0..L8 / R0..R8, 12..28, 4.5..5.5 | 0 | Tattered ends (transparent notches) |
| bottle | bottle | 3×5×3 | L7.5..L10.5, 23..28, −3.5..−0.5 | 0 | Glass (see-through edges painted), the paper roll inside, a wax cork |
| head | head | 9×9×9 | −4.5..4.5, 50..59, −5.5..3.5 | 0 | |
| beard | beard | 9×10×3 | −4.5..4.5, 42..52, −8.5..−5.5 | 0 | Long, drifting |
| hat | bicorne | 14×4×6 | −7..7, 58..62, −3..3 | 0.25 | Worn side to side |
| hat | peak | 6×3×5 | −3..3, 62..65, −2.5..2.5 | 0 | |
| coral_crown | branch_1..5 | 1×4..7×1 each | spread along the hat top, y 62..72 | 0 | Five coral branches, the middle tallest (72); some forked: add a 1×2×1 side twig on three |
| right_upper_arm | pauldron | 7×5×8 | R7..R14, 44..49, −4..4 | 0.25 | Coat shoulder with seaweed, the starfish on the right |
| right_upper_arm | arm | 6×10×6 | R8..R14, 38..48, −3..3 | 0 | Coat sleeve |
| right_forearm | vambrace | 6×11×6 | R8..R14, 27..38, −3..3 | 0.25 | Coral-crusted, the hand at the bottom |
| halberd | shaft | 2×60×2 | R10..R12, −4..56, −2..0 | 0 | Ship's timber, rope wrap at the grip (y 22..32). **Rest pose: upright** |
| halberd | blade | 2×14×10 | R10..R12, 46..60, −11..−1 | 0 | The wave-shaped sea-glass blade, toward the front |
| halberd | spike | 2×6×2 | R10..R12, 56..62, −2..0 | 0 | Top point |
| halberd | bell | 3×3×3 | R9.5..R12.5, 42..45, −4..−1 | 0 | Little ship's bell under the blade |
| left_upper_arm / left_forearm | (same 3 cubes) | mirrored | L8..L14 | | No starfish; the left hand bare skin (paint) |
| drawing | paper | 1×4×4 | L10.5..L11.5, 25..29, −6..−2 | 0 | The unrolled drawing, held up; hidden until death |

**About 40 cubes** (budget 200). Add up to ~80 detail cubes: barnacle clusters (1×1×1), shells on the coat, seaweed strands (1×6×0 planes), a coiled rope on the belt, buttons, a spyglass on the belt. Keep them inside the bones above.

**Rest pose:** standing tall, the halberd upright in the right hand beside him (the blade at head height facing forward), the left hand resting on the bottle at his hip (`left_upper_arm` 10° forward, `left_forearm` 30° in).

## 6. Texture (`drowned_king.png`, 256×256)

| Part | Paint |
|---|---|
| Skin | Drowned skin ramps 2–4, never green or rotten: pale and calm. Kind face: heavy brows, smile lines, a big nose. **Eyes** 2×1 sea-glass ramp 4–5 (glow). |
| Beard | Linen ramps 3–5, long wavy strands (ramp 3 lines), 3 **tiny fish** (2×1, coral and sea-glass) swimming in it. |
| Hat and crown | The bicorne in admiral navy with a faded gold edge (dull gold, Spec 40), green-tarnished brass cockade (verdigris). The coral branches in coral ramps 2–5, lighter at the tips, small round polyps (ramp 5 dots). |
| Coat | Admiral navy ramps 1–4, long fold lines, **faded gold** braid on the cuffs and collar, brass buttons turned **verdigris**, tattered tails, small shells and **barnacle** clusters (barnacle ramps, round 2×2 with a ramp-1 dot) along the hem. |
| Breastplate | Squire steel ramps 2–4 almost hidden under barnacles and shells, a faded crown emblem. |
| Sash | Faded gold diagonal, a knot on the right hip. |
| Seaweed | Vine green ramps 2–4 strands hanging from the shoulders and the belt. |
| Starfish | Coral ramps 3–5, 5 arms, dotted. |
| Halberd | Shaft ship's timber (carved wood ramps 2–4) with rope (linen 2–3); the **blade** sea-glass ramps 2–5 shaped like a breaking wave (a curl at the top, foam pixels in ramp 5); the bell brass. |
| Bottle | Sea-glass ramps 3–5 at the edges (glass), the inside showing the **paper roll** (linen 4–5) with a hint of a red sail; a red wax cork. |
| Drawing | The child's drawing: the same as Spec 30's `keepsake_ship_drawing`: a wobbly ship with a red sail, blue waves, a yellow sun. |

**Glow** (`_glow.png`): the eyes, the halberd blade's edge and foam pixels, the coral polyps' tips, and the tiny fish, sea-glass and coral ramp 4–5. About 120–180 px.

## 7. Animations

File: `drowned_king.animation.json`. Names start with `animation.drowned_king.`. Hit times are exact (the code sends waves and damage at those times). **Every attack has a wind-up of at least 0.6 s.**

| Name | Length | Loop | Hit times | Punish window | Phase | Priority |
|---|---|---|---|---|---|---|
| `idle` | 3.0 s | Loop | — | — | 1 | A |
| `walk` | 1.6 s | Loop | — | — | 1 | A |
| `halberd_chop` | 1.8 s | Play once | 1.00 | 1.10–1.70 | 1 and 2 | A |
| `halberd_sweep` | 2.0 s | Play once | 1.10 | 1.20–1.90 | 1 and 2 | A |
| `hook_pull` | 1.6 s | Play once | 0.90 (the hook catches) | 1.00–1.50 | 1 and 2 | A |
| `death` | 9.0 s | Hold on last frame | — | — | 2 | A |
| `call_the_tide` (phase change) | 5.0 s | Play once | — (can't be hurt) | — | 1 → 2 | B |
| `idle_tide` | 2.4 s | Loop | — | — | 2 | B |
| `swim` | 1.2 s | Loop | — | — | 2 | B |
| `wave_slam` | 2.2 s | Play once | 1.30 (a wave rolls across the arena) | 1.40–2.10 | 2 | B |
| `ring_the_bell` | 2.0 s | Play once | 1.00 (drowned sailors rise: the code spawns them) | 1.10–1.90 | 2 | B |

Sounds: `crownfall:entity.drowned_king.step`, `.bubbles`, `.swing`, `.bell`, `.wave`, `.groan` (a deep ship's-timber groan), `.last_words`.

**`idle`** (loop 3.0 s): **slow, underwater-feeling**: the beard and coat tails **drift** (beard ±5°, tails ±6° out of step, all slow sine-like curves), `body` breathes (up 0.5 px at 1.5). The left hand pats the bottle at 2.0 (left forearm 10° in and back). The coral crown sways 2°. Sound: bubbles at 1.0.

**`walk`** (loop 1.6 s): heavy, slow steps like walking on a seabed: thighs ±20°, shins bending 20° on the lifted leg, `body` swaying ±3°, the coat front and tails swinging ±8° **0.2 s late** (water drag), the halberd used like a walking staff (planted at 0.0 and 0.8: `right_upper_arm` 10° forward).

**`halberd_chop`** (once 1.8 s, hit 1.00): 0.70: both hands on the shaft, raised high over the right shoulder (`right_upper_arm` 160° up, `left_upper_arm` 140° up and 30° in), `body` 15° back. Hold to 0.80. 1.00: an overhead **chop** straight down in front (arms 50° forward, the blade on the ground at about z −30), `body` 20° forward, knees bent 15°. 1.10–1.70: the blade stuck in the deck, he pulls (2° shake). Back by 1.8. Sound: swing at 0.9.

**`halberd_sweep`** (once 2.0 s, hit 1.10): a wide flat swing at knee height: 0.70 the halberd held out to his right and back (`body` twisted 45° right), 1.10 swept round to his left (`body` twisted 40° left), the blade low. He's carried round by its weight (punish). Back by 2.0.

**`hook_pull`** (once 1.6 s, hook at 0.90): he hooks the player with the back of the blade and pulls them in: 0.50 the halberd thrust forward and low (both arms 80° forward), 0.90 **yanked back** (arms 30° forward, `body` 10° back, the halberd's blade swept toward him). Back by 1.6.

**`call_the_tide`** (once 5.0 s, can't be hurt): **he brings the sea in.**

| Time | Pose |
|---|---|
| 0.0 | Staggered: `body` 10° back. |
| 1.00 | Plants the halberd upright beside him with both hands (`right_upper_arm` 40° forward, `left_upper_arm` 40° forward and 30° in), head bowed 20°. |
| 2.00 | Raises both arms wide (100° out to the sides), the halberd lifted high in the right, head thrown back 25°: **calling the tide**. The beard and coat tails rise (`beard` 30° up, tails 40° up: the water lifts them). Sound: groan at 2.0, wave at 2.5. |
| 3.50 | Hold. The code floods the arena. |
| 5.0 | `idle_tide` pose. |

**`idle_tide`** (loop 2.4 s, in water): **floating**: `root` up 4 px and bobbing ±1 px, the legs drifting (thighs ±10°, slow), the coat and beard floating up (beard 20° up, tails 30° up), the halberd held across the body in both hands.

**`swim`** (loop 1.2 s): he **glides** like a big fish: `body` 70° forward (horizontal), the legs kicking ±20° together, the left arm sweeping back (±40°), the halberd held along his body pointing forward, the coat tails streaming back (60° up behind). The code moves him.

**`wave_slam`** (once 2.2 s, hit 1.30): he **slams the water**: 0.80 rises out of the water (`root` up 6 px), both arms high with the halberd overhead, `body` arched 15° back; hold to 1.00; 1.30 crashes down (`root` down to 0, arms 60° forward, `body` 25° forward). The code sends a wave. Stuck 1.40–2.10.

**`ring_the_bell`** (once 2.0 s, at 1.00): he shakes the halberd so the **bell rings**: the halberd held upright in front (right arm 60° forward), shaken in three quick 10° twists at 0.6, 0.8 and 1.0. The head bowed. Sound: bell at 0.6, 0.8, 1.0.

**`death`** (hold, 9.0 s): **the tide goes out.** The code hides `bottle` and shows `drawing` at 4.4, lowers the water from 0.0 to 3.0 and plays the last line at 6.6.

| Time | Pose |
|---|---|
| 0.0 | `idle_tide` pose. The halberd slips from his hand (the `halberd` bone falls, rotated 90° to lie flat at 1.0). |
| 1.50 | He sinks to his knees as the water drains (`root` down to 0 then down 10 px; right thigh 80° forward, shin 100° back; left leg kneeling). The beard and coat fall back down (beard 0°, tails 0°). |
| 3.00 | Sits back on his heels (`body` 5° back), heavy. |
| 3.60 | His left hand goes to the **bottle**: `left_upper_arm` 20° forward, `left_forearm` 40° in, the hand on the bottle. |
| 4.40 | **He takes out the drawing:** the code hides `bottle` and shows `drawing`. `left_upper_arm` 60° forward, `left_forearm` 60° up: holding the drawing up in front of his face. `head` 10° down toward it. |
| 6.60 | A tiny smile: no bone for it. Paint a second version of his mouth area (a smile, 6×2) in a free area of the texture; the code swaps it. **Delivered:** the 6×2 smile is at x 248–253, y 254–255; the mouth it replaces starts at x 148, y 15. The last line plays. |
| 9.0 | Hold. The code drops the Shard of Water and the drawing (his Keepsake). |

## 8. Done when

- [ ] Bone names exactly as in §5.1 (the code uses `head`, `beard`, `hat`, `coral_crown`, `bottle`, `drawing`, `halberd`, the coat bones)
- [ ] The silhouette: the coral crown, the long coat and the halberd readable from 40 blocks
- [ ] Drowned but **not** rotten or scary: pale, kind, barnacled; no tentacles, no sea serpents
- [ ] The bottle and the drawing visible and matching Spec 30's Keepsake; the smile patch delivered
- [ ] Every attack's wind-up at least 0.6 s; hit times exact; the water animations drift slowly
- [ ] All A, then B animations; files named and placed as in §4; concepts saved; art guide §8 checklist ticked

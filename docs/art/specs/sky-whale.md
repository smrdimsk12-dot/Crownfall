# Spec: Sky Whale (ambient giant of the Shattered Sky)

> Asset #75. A **whale that swims through the sky**: huge, slow and gentle, with a little **garden growing on its back**. They drift past the Shattered Sky's islands in pods and sing. The biggest model in the pack, but one of the simplest: few bones, slow loops. The job is **scale and calm**.
> Read the Art guide first. **Glow textures are allowed** (the soft spots on its sides).

## 1. What it is

Nobody knows if the sky whales came before the sky empire or after. The sky-folk thought they were lucky, and built their cities where the whales passed. Now they're the Shattered Sky's **gentle giants**: they never attack, they swim in slow circles round the islands, and their **song** is the first thing the player hears there.

**On their backs**: moss, grass and a few small trees grow in the dust they've collected over hundreds of years. A player can **land on one** (the code makes the back walkable) and ride it for a while: a moment of rest in a hard dimension.

- **Ambient**, never hostile. Pods of 1–3 adults and sometimes a **calf** (the same model at half size: the code scales it).
- **Tier:** ambient (T6 dimension). **Where:** the Shattered Sky, drifting between the islands.
- **Size in game:** about **8 blocks long** (128 px), 3 blocks tall, 9 blocks across the fins. The back garden is about 3 × 4 blocks.
- **Textures:** `sky_whale.png` (128×128), `sky_whale_glow.png`.

## 2. Design

**Silhouette words:** long, round-bellied, slow, peaceful. A **humpback-like** whale shape: a big rounded head, long **fins** like wings (but they're fins: broad, rounded, no feathers), a deep belly with **grooves**, a tapering tail with a wide fluke.

| Part | Look |
|---|---|
| Head | A big rounded head with a **gentle eye** set low near the mouth corner (small, dark, kind), a long mouth line, little **bumps** on the top of the head. |
| Body | Deep and long, pale **sky-blue-grey** on top, **cloud-white** underneath with long **throat grooves**. Along its sides, rows of soft **glowing spots** (pale gold, like stars). |
| Fins | Two very long **pectoral fins** (a third of its length each), white with blue edges, bumpy front edges. |
| Tail | Tapering, a wide **fluke** with a notch in the middle. |
| Garden | On its back: a lumpy patch of **moss and grass** with small **flowers**, two little **trees** (each a trunk and a round leafy top) and a few hanging **vines** over its sides. |
| Barnacles | A few small **cloudstone barnacles** (pale rocks) on the head and fins. |

**Colours:** sky whale (new) for the body, storm hair (Spec 71) for the belly, moss and vine green for the garden, moth glow (Spec 16) for the spots (glow), cloudstone (Spec 76) for the barnacles.

### New ramps

| Ramp | 1 darkest | 2 shadow | 3 base | 4 light | 5 highlight |
|---|---|---|---|---|---|
| Sky whale | `#3E5068` | `#566C88` | `#7088A6` | `#90A8C2` | `#B4C8DA` |

## 3. Concept prompt

> Creature concept art of a gentle giant whale that swims through the sky, side view, top view and front view: a big humpback-like whale with a rounded bumpy head, a small kind dark eye low near the mouth corner, a long mouth line, pale sky blue-grey on top and cloud white underneath with long throat grooves, rows of soft glowing pale gold spots along its sides like stars, two very long white pectoral fins with blue edges, a tapering tail with a wide notched fluke, a few small pale rock barnacles on its head and fins. On its back a small lumpy garden of moss and grass with little flowers, two small round trees and vines hanging over its sides. Floating peacefully among clouds. Calm, gentle, majestic. Bright storybook fantasy colours, blocky shapes that could be made from cubes, plain light background. No wings, no feathers, no teeth, no dragons, no text.

Save picks in `art/concepts/sky_whale/`.

## 4. Files to make

| File | Folder |
|---|---|
| `sky_whale.bbmodel` | `art/blockbench/` |
| `sky_whale.geo.json` | `assets/geo/` |
| `sky_whale.animation.json` | `assets/animations/` |
| `sky_whale.png`, `sky_whale_glow.png` (128×128) | `assets/textures/entity/` |

## 5. Model

Big, so the units get big: everything still 16 px per block. Z negative = the head.

### 5.1 Bone hierarchy

```
root                       pivot 0, 0, 0
└── body                   pivot 0, 24, 0       (the middle; it pitches and rolls)
    ├── head               pivot 0, 24, -24     (nods a little)
    │   └── jaw            pivot 0, 16, -40     (opens a little to sing)
    ├── fin_right          pivot R14, 16, -20   (the long fins)
    ├── fin_left           pivot L14, 16, -20
    ├── garden             pivot 0, 40, 4       (on the back; sways a little)
    └── tail               pivot 0, 24, 24
        └── tail_end       pivot 0, 24, 48
            └── fluke      pivot 0, 24, 64
```

### 5.2 Cubes

| Bone | Cube | Size (W×H×D) | From → To | Notes |
|---|---|---|---|---|
| body | trunk | 28×28×48 | −14..14, 10..38, −24..24 | The big middle; belly grooves painted underneath |
| body | belly | 24×4×40 | −12..12, 6..10, −20..20 | The deep belly |
| body | hump | 16×4×16 | −8..8, 38..42, −4..12 | The back rises where the garden sits |
| head | skull | 26×24×24 | −13..13, 12..36, −48..−24 | Rounded: chamfer the corners with 3 smaller edge cubes if you like (optional) |
| head | brow_bumps | 14×2×16 | −7..7, 36..38, −44..−28 | The bumps (paint) |
| jaw | jaw | 24×6×22 | −12..12, 8..14, −48..−26 | The lower jaw, grooved underneath |
| fin_right / fin_left | fin | 44×2×12 | R12..R56 / L12..L56, 14..16, −24..−12 | Long; bumpy front edge (paint), a cloudstone barnacle cube 2×2×2 on each |
| tail | tail | 20×20×24 | −10..10, 14..34, 24..48 | Tapering (the tail_end is smaller) |
| tail_end | tail_end | 12×12×16 | −6..6, 18..30, 48..64 | |
| fluke | fluke | 40×2×16 | −20..20, 23..25, 64..80 | Wide, notched in the middle at the back (transparent notch) |
| garden | turf | 20×4×28 | −10..10, 40..44, −10..18 | Lumpy moss and grass on top (paint lumps; add 3–4 small 4×2×4 lumps) |
| garden | tree_1 / tree_2 | trunk 2×6×2 + top 8×6×8 | at (L5, 44, 0) and (R6, 44, 10) | Two little trees: a trunk with a round leafy top each |
| garden | vines | 1×10×0 planes | hanging over the sides at y 32..42 | 4 strips, 2 each side |

**About 22 cubes.** (Big cubes are fine; a texture of 128×128 covers them at 1 px = 1 unit only if the UV fits: if Box UV doesn't fit on 128×128, raise it to **256×256** and say so in your hand-off note.)

**Rest pose:** level, the fins out flat and a little down (10°), the tail straight, the jaw closed.

## 6. Texture (`sky_whale.png`, 128×128)

| Part | Paint |
|---|---|
| Top and sides | Sky whale ramps 2–4, **soft mottling** (big patches of ramps 3/4), lighter toward the belly. |
| Belly and throat | Storm hair ramps 3–5, **long grooves** front to back (1-px lines of ramp 2 every 3 px) from the jaw to the middle of the belly. |
| Spots | Rows of **soft spots** along both sides (2×2, moth glow ramp 4–5, about 20 a side), in two wavy lines, a few single-pixel ones. |
| Head | The bumps (small round 2×2 knobs, sky whale 4 with a ramp-2 base), the **eye**: 2×2, dark (deep stone 1) with a linen-5 glint, set low near the mouth's corner; a long mouth line (ramp 1). |
| Fins | Storm hair 4–5 with sky whale 3 edges, the front edge **bumpy** (a row of ramp-5 knobs). |
| Fluke | Sky whale on top, storm hair underneath, a darker trailing edge. |
| Garden | Moss ramps 2–4 and vine green 3–4 in lumps, small **flowers** (single pixels of blossom (Spec 17, the Thornling), moth glow 4 and linen 5), the trees: carved wood trunks, round leafy tops (vine green 2–4). Vines: vine green 2–3 strands with a few leaves. |
| Barnacles | Cloudstone 3–5, round, a ramp-2 centre. |

**Glow** (`_glow.png`): only the **spots**. About 90 px.

## 7. Animations

File: `sky_whale.animation.json`. Names start with `animation.sky_whale.`. **Everything slow.** Nothing in this model moves faster than 10° per second.

| Name | Length | Loop | Priority |
|---|---|---|---|
| `swim` | 6.0 s | Loop | A |
| `idle_float` | 8.0 s | Loop | A |
| `turn` | 4.0 s | Play once | A |
| `sing` | 6.0 s | Play once | A |
| `roll` | 8.0 s | Play once | B |
| `greet` | 4.0 s | Play once | B |

Sounds: `crownfall:entity.sky_whale.song` (long, low and lovely: the coder picks it), `.breath`, `.swoosh`.

**`swim`** (loop 6.0 s): a slow **up-and-down** tail beat, like a real whale: `tail` 8° up at 0.0, 8° down at 3.0, back at 6.0; `tail_end` follows 0.5 s late (10°), `fluke` 1.0 s late (12°). The `body` pitches the other way, gently (2°). The fins sweep slowly (±8°, forward at 1.5, back at 4.5). The `garden` bone sways 1°.

**`idle_float`** (loop 8.0 s): hanging still in the air: a very slow tail beat (±4°), the fins out wide and slowly moving (±5°), the whole body **rising and sinking** 2 px (up at 4.0). Sound: breath at 6.0.

**`turn`** (once 4.0 s): a slow bank: `body` rolls 15° toward the turn by 2.0 (the code turns it), the inside fin down 20°, the outside fin up 15°, the tail curving 10° (on Y) toward the turn; back to level by 4.0.

**`sing`** (once 6.0 s): the whale **sings**: `head` up 6° and the `jaw` open 6° from 1.0 to 4.5, the throat **swells** (the `body` scale Y 1.04 at 2.5), the fins curl down 15° (like it's hugging the song), the tail still. Sound: song at 1.0.

**`roll`** (once 8.0 s): a lazy **roll** onto its side and back, to show its belly to the sun: `body` rolls 60° by 4.0 (the garden tilts with it: the code holds riders on), holds to 5.0, back by 8.0. Only when no player is standing on its back (the code checks).

**`greet`** (once 4.0 s, when a player lands on its back): a slow **look back**: `head` turns 10° toward the player's side, the eye side, at 1.5, a small fin wave (the near fin up 20° at 2.0, down at 3.0), the tail gives one big gentle beat (12° up at 2.5). Sound: breath at 2.0.

## 8. Done when

- [ ] Bone names exactly as in §5.1 (the code uses `body`, `head`, `jaw`, `garden`, the fins and the tail bones)
- [ ] It reads as a **whale**: long fins, grooved belly, notched fluke; no wings, no feathers, no teeth
- [ ] The garden on its back has moss, flowers, two little trees and hanging vines; the back is flat enough to stand on
- [ ] Everything moves slowly; the tail beats up and down, not side to side
- [ ] All A, then B animations; files named and placed as in §4; concepts saved; art guide §8 checklist ticked

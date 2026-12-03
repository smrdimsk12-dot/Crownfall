# Spec: Grave Hound (T6 Necropolis mob)

> Asset #69. The **war-dogs of the buried kings**: big hunting hounds whose bodies are gone, but whose **armor and loyalty** are still here. A body of soft teal mist inside a dog's old iron barding. Pack hunters: they bay, circle, pounce and **fade into mist** to reappear behind you. A medium job: a four-legged body like the Grey Stag (Spec 24), and a mist body that's mostly glow.
> Read the Art guide first. **Glow textures are allowed** (T6). **No bones:** in the design bible these were "bone hounds"; they are **mist and armor**, not skeletons.

## 1. What it is

The old kings went hunting with great **armored hounds**, and when a king was buried his hounds were buried at his feet. In the Necropolis they still guard their masters: **a dog's armor, filled with light**. They're loyal to the dead kings, not to the Hollow Host, and they hunt anyone who disturbs the tombs.

**A soft touch (show it in the art):** each hound's collar still has its **name tag**, a little brass plate. And if the player beats the Hollow King, the hounds they meet afterwards **don't attack**: they sit, wag (a mist tail), and fade (the code plays `farewell`).

- **Hostile** in packs of 2–3. They circle at a distance, bay to call each other, **pounce**, and **phase** (fade to mist, reappear 4–6 blocks away).
- **Tier:** T6. **Where:** the Necropolis (Spec 67), the Deep Dark.
- **Size in game:** **1.3 blocks** at the shoulder, 2 blocks long with the tail. Hitbox 1.0 × 1.3.
- **Textures:** `grave_hound.png` (64×64), `grave_hound_glow.png`.

## 2. Design

**Silhouette words:** big, deep-chested, long-legged, armored. A **mastiff-wolfhound** shape: a heavy chest, a narrow waist, long legs, a long head, a thin tail.

| Part | Look |
|---|---|
| Head | A long hound's head made of **teal mist**, with pale bright **eyes**, a soft glowing muzzle. On it, an old iron **chanfron** (the face-armor of a war-dog: a plate down the nose with eye holes and a little crest). |
| Neck | A thick **riveted collar** with a small brass **name tag**. |
| Body | Mist body under an iron **back plate** (the barding: a saddle-shaped plate over the shoulders and back), with a faded purple **cloth** hanging from it on each side, embroidered with a small crown. |
| Legs | Long mist legs, the **lower legs fading** (more transparent toward the paws: painted, using lighter teal and gaps), iron **greaves** on the front legs. |
| Tail | A long thin **mist tail**, wispy at the end. |

**Colours:** crypt teal (glow) for the mist body, spirit glow for the eyes, deep iron for the armor, emperor purple (faded, Spec 40) for the cloth, brass for the tag.

## 3. Concept prompt

> Concept art of a spectral armored war hound, side, front and back views: a big deep-chested long-legged hunting hound whose body is made of soft glowing teal mist, wearing old dark iron dog armor: a face plate down the long nose with eye holes and a small crest, a thick riveted collar with a little brass name tag, a saddle-shaped iron back plate over the shoulders, a faded purple cloth hanging from it on each side with a small crown embroidered, iron greaves on the front legs. Pale bright eyes, a softly glowing muzzle, the lower legs fading into mist, a long wispy mist tail. Loyal and eerie, not monstrous. Glowing teal, storybook fantasy style, blocky shapes that could be made from cubes, plain light background. No skeletons, no bones, no skulls, no blood, no dragons, no text.

Save picks in `art/concepts/grave_hound/`.

## 4. Files to make

| File | Folder |
|---|---|
| `grave_hound.bbmodel` | `art/blockbench/` |
| `grave_hound.geo.json` | `assets/geo/` |
| `grave_hound.animation.json` | `assets/animations/` |
| `grave_hound.png`, `grave_hound_glow.png` (64×64) | `assets/textures/entity/` |

## 5. Model

### 5.1 Bone hierarchy

```
root                       pivot 0, 0, 0
├── body                   pivot 0, 16, 0
│   ├── barding            pivot 0, 21, -2
│   ├── tail               pivot 0, 19, 10
│   │   └── tail_tip       pivot 0, 17, 16
│   └── neck               pivot 0, 19, -8
│       └── head           pivot 0, 22, -11     (the code turns this)
│           └── jaw        pivot 0, 20, -14
├── front_right_leg        pivot R3, 15, -6
├── front_left_leg         pivot L3, 15, -6
├── back_right_leg         pivot R3, 15, 7
└── back_left_leg          pivot L3, 15, 7
```

### 5.2 Cubes

| Bone | Cube | Size (W×H×D) | From → To | Inflate | Notes |
|---|---|---|---|---|---|
| body | chest | 8×9×9 | −4..4, 12..21, −9..0 | 0 | Deep chest |
| body | waist | 6×6×10 | −3..3, 14..20, 0..10 | 0 | Narrower, tucked up |
| barding | back_plate | 10×3×12 | −5..5, 20..23, −9..3 | 0 | Saddle-shaped iron plate |
| barding | cloth_r, cloth_l | 1×6×10 | R5..R6 / L5..L6, 14..20, −8..2 | 0 | Faded purple cloth, tattered bottom |
| neck | neck | 5×6×5 | −2.5..2.5, 17..23, −12..−7 | 0.25 | Rotated 30° up (the bone) |
| neck | collar | 6×2×6 | −3..3, 18..20, −11..−5 | 0.25 | Riveted; the name tag painted on the front |
| head | skull | 6×6×7 | −3..3, 20..26, −16..−9 | 0 | The mist head |
| head | muzzle | 4×3×5 | −2..2, 20..23, −21..−16 | 0 | Long hound muzzle |
| head | chanfron | 4×2×9 | −2..2, 25..27, −20..−11 | 0 | The iron nose plate over the top of the head; eye holes painted |
| head | crest | 1×3×4 | −0.5..0.5, 27..30, −14..−10 | 0 | A small iron crest |
| head | ear_r, ear_l | 2×3×1 | R1.5..R3.5 / L1.5..L3.5, 26..29, −10..−9 | 0 | Folded hound ears (mist) |
| jaw | jaw | 4×1×5 | −2..2, 19..20, −21..−16 | 0 | |
| legs | leg | 3×15×3 | R1.5..R4.5 / L1.5..L4.5, 0..15; front legs z −7.5..−4.5, back legs z 5.5..8.5 | 0 | Long; the bottom 5 rows fading |
| front legs | greave | 3×5×3 | same x and z as the front legs, y 6..11 | 0.25 | Iron |
| tail | tail | 2×2×7 | −1..1, 18..20, 9..16 | 0 | Rotated 20° up |
| tail_tip | wisp | 1×1×6 | −0.5..0.5, 17..18, 16..22 | 0 | Wispy end |

**About 20 cubes.**

**Rest pose:** standing on all four legs, head level, tail low.

## 6. Texture (64×64)

| Part | Paint |
|---|---|
| Mist body | Crypt teal ramps 2–4 in **soft swirls** (curved bands of ramps 2/3/4), brightest on the chest and head; the **lower legs and tail tip** broken up with **transparent pixels** (about half, in a dither pattern near the paws: a solid pixel next to a gap), so they fade. No hard outlines on the mist. |
| Eyes | Spirit glow 4–5, a 1-px ramp-5 pupil glint. Visible through the chanfron's eye holes. |
| Muzzle | Crypt teal 4–5 (glowing), a darker nose (ramp 2). |
| Armor | Deep iron ramps 1–4, old and dented, rivets ramp 5, a faded crown engraved on the crest (dull gold 2). |
| Collar and tag | Deep iron with brass rivets; the **name tag** a 2×1 brass plate (brass 3–5) on the front. |
| Cloth | Emperor purple (faded) ramps 2–4, a tiny crown embroidered in dull gold, tattered edges. |

**Glow** (`_glow.png`): the whole mist body, the eyes and the muzzle (every teal pixel). Not the armor or the cloth.

## 7. Animations

File: `grave_hound.animation.json`. Names start with `animation.grave_hound.`.

| Name | Length | Loop | Hit time | Priority |
|---|---|---|---|---|
| `idle` | 3.0 s | Loop | — | A |
| `walk` | 1.0 s | Loop | — | A |
| `run` | 0.5 s | Loop | — | A |
| `bite` | 0.8 s | Play once | 0.45 | A |
| `pounce` | 1.2 s | Play once | 0.75 (lands) | A |
| `phase_out` | 0.8 s | Play once | — | A |
| `phase_in` | 0.6 s | Play once | — | A |
| `death` | 1.6 s | Hold on last frame | — | A |
| `bay` | 2.0 s | Play once | — | B |
| `farewell` | 3.0 s | Play once, hold | — | B |

Sounds: `crownfall:entity.grave_hound.growl`, `.bay` (a long hollow howl), `.bite`, `.whoosh`, `.whine`.

**`idle`** (loop 3.0 s): watchful: `head` low and still (neck 10° down), ears twitch (2° at 1.0), the tail sways slowly (±10°), `body` breathes (up 0.5 px at 1.5). The tail tip trails 0.2 s behind the tail. Sound: growl at 2.0.

**`walk`** (loop 1.0 s): a long, smooth hound's walk: diagonal legs together ±20°, `head` level, the cloth swinging ±3°.

**`run`** (loop 0.5 s): a **gallop**: front legs together ±45°, back legs together ±45° opposite, `body` pitching ±6° (nose down when the front legs reach), the neck stretched forward (20° down), the tail straight back.

**`bite`** (once 0.8 s, hit 0.45): 0.25 the head pulled back (neck 15° up), `jaw` open 35°; **0.45** a lunge (`body` forward 3 px, neck 20° down), the jaw snaps shut; back by 0.8. Sound: bite at 0.45.

**`pounce`** (once 1.2 s, lands 0.75):

| Time | Pose |
|---|---|
| 0.0 | Crouch: `root` down 3 px, back legs 30° forward, `head` low, tail low. |
| 0.30 | Leaps: back legs 60° back, front legs 70° forward (reaching), `body` 20° nose-up, `jaw` open 30°. |
| 0.55 | In the air, `body` level, the legs reaching. |
| 0.75 | Lands on the player: front legs 30° forward, `body` 15° nose-down, `jaw` shut. |
| 1.2 | Back to `idle`. |

**`phase_out`** (once 0.8 s): turns to mist: the body **shrinks into the armor** (the mist cubes scale to 0.3 by 0.6) and the armor drops (`barding` and the head's armor cubes sink 3 px) while the whole thing scales to 0 by 0.8. The code makes it invisible and moves it. Sound: whoosh at 0.2.

**`phase_in`** (once 0.6 s): the reverse: from scale 0 to 1.0 by 0.4, in a crouch (`root` down 2 px), then up by 0.6.

**`death`** (hold, 1.6 s): the hound stumbles (front legs fold 60°, `body` 15° nose-down) at 0.4, lies down (`root` down 8 px, legs folded) by 0.8, lays its head on its paws (neck 30° down) by 1.2, and the mist **fades** (the mist cubes scale to 0.5): the armor stays where it lies. Hold. The code removes the mist. Sound: whine at 0.4.

**`bay`** (once 2.0 s): the head thrown back (neck 50° up, `head` 20° up), `jaw` open 30° from 0.3 to 1.6, a wobble (head ±3°), the tail up. Sound: bay at 0.3.

**`farewell`** (once 3.0 s, holds): after the Hollow King is beaten. The hound **sits** (back legs folded under, `body` 30° nose-up, `root` down 4 px) by 0.6, looks at the player (head tilted 10°: a dog's question), **wags** (tail ±25°, fast, from 1.0 to 2.2), then lowers its head (neck 20° down) by 3.0. Hold. The code fades it out.

## 8. Done when

- [ ] Bone names exactly as in §5.1 (the code uses `head`, `jaw`, `barding`, `tail`)
- [ ] It reads as a **dog** first (long head, deep chest, long legs) and a ghost second; **no bones or skulls** anywhere
- [ ] The mist fades at the paws and tail tip with solid and transparent pixels, never half-transparent ones
- [ ] The name tag and the crown cloth are there; `farewell` is gentle
- [ ] All A, then B animations; files named and placed as in §4; concepts saved; art guide §8 checklist ticked

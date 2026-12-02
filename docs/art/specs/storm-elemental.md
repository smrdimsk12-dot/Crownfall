# Spec: Storm Elemental (T6 Shattered Sky mob)

> Asset #73. A small **thundercloud that's angry**: a puffy storm cloud with a crackling lightning core and two **chunks of floating rock** it uses as fists. It drifts over gaps and tries to blow the player off the islands. A medium job: no legs, a body made of puffs, and lots of floating parts.
> Read the Art guide first. **Glow textures are allowed** (T6).

## 1. What it is

When the sky empire fell, its **weather-wardens** (spirits that kept the clouds where they were told) went wild. Seraphine's storm made them stronger. Now they drift round the Storm Citadel, grabbing loose rocks from the islands and hurling them, and **gusting** anyone who stands near an edge.

- **Hostile**, flying, slow. Keeps over gaps and edges. Attacks: **gust** (a push away: the code knocks the player back), **zap** (a short lightning bolt), **rock slam** (swings a rock fist when the player is close).
- **Tier:** T6. **Where:** the Shattered Sky (Spec 72), always near edges.
- **Size in game:** about **2 blocks** across and 1.8 tall. Hitbox 1.6 × 1.6.
- **Textures:** `storm_elemental.png` (64×64), `storm_elemental_glow.png`.

## 2. Design

**Silhouette words:** puffy, round, dark-bellied, crackling. A **cumulus cloud** shape (round puffs on top, flat dark bottom) with two rocks floating either side like hands.

| Part | Look |
|---|---|
| Cloud body | 5 round **puffs** (one big middle, two sides, one top, one back), pale grey-white on top, **dark slate-blue underneath** (a thundercloud's belly). |
| Core | In the middle of the front, a **gap in the cloud** where you can see the **lightning core**: a bright crackling ball. |
| Face | Two **narrow angry eyes** of light in the cloud just above the core, and **no mouth**. |
| Fists | Two **chunks of cloudstone** (the islands' rock) with a bit of moss and a root, floating either side, **orbiting** a little. |
| Rain | A few lines of **rain** under the belly (thin planes). |

**Colours:** sky pale (Spec 30) and storm hair (Spec 71) for the cloud tops, storm violet (Spec 71) for the belly, lightning (glow) for the core and eyes, cloudstone (Spec 76) for the rocks.

## 3. Concept prompt

> Concept art of a small angry storm cloud elemental creature, front, side and back views: a puffy cumulus cloud body made of five round puffs, pale grey-white on top and dark slate-blue underneath like a thundercloud, a gap in the front where a bright crackling lightning ball core shows, two narrow angry glowing eyes above it and no mouth, two chunks of pale grey-blue rock with a little moss and a dangling root floating either side like fists, a few lines of rain falling from its belly. Grumpy and wild rather than evil. Bright storybook fantasy colours, glowing pale blue lightning, blocky shapes that could be made from cubes, plain light background. No faces with teeth, no skulls, no dragons, no text.

Save picks in `art/concepts/storm_elemental/`.

## 4. Files to make

| File | Folder |
|---|---|
| `storm_elemental.bbmodel` | `art/blockbench/` |
| `storm_elemental.geo.json` | `assets/geo/` |
| `storm_elemental.animation.json` | `assets/animations/` |
| `storm_elemental.png`, `storm_elemental_glow.png` (64×64) | `assets/textures/entity/` |

## 5. Model

### 5.1 Bone hierarchy

```
root                   pivot 0, 0, 0
└── cloud              pivot 0, 18, 0      (the whole body; bobs)
    ├── puff_top       pivot 0, 26, 0      (each puff swells on its own)
    ├── puff_right     pivot R8, 18, 0
    ├── puff_left      pivot L8, 18, 0
    ├── puff_back      pivot 0, 20, 6
    ├── core           pivot 0, 17, -6     (crackles)
    ├── eyes           pivot 0, 22, -8
    ├── rain           pivot 0, 10, 0
    ├── fist_right     pivot R16, 16, 0    (orbits)
    └── fist_left      pivot L16, 16, 0
```

### 5.2 Cubes

| Bone | Cube | Size (W×H×D) | From → To | Notes |
|---|---|---|---|---|
| cloud | middle | 16×12×14 | −8..8, 12..24, −7..7 | The big middle puff, flat bottom |
| puff_top | puff | 10×7×10 | −5..5, 23..30, −5..5 | |
| puff_right / puff_left | puff | 8×9×10 | R6..R14 / L6..L14, 12..21, −5..5 | Mirror UV |
| puff_back | puff | 12×10×6 | −6..6, 14..24, 5..11 | |
| core | ball | 4×4×2 | −2..2, 15..19, −8..−6 | The lightning ball in the front gap |
| eyes | eyes | 8×2×0 | −4..4, 21..23, −7.1..−7.1 | A flat plane on the front: two narrow slanted eyes |
| rain | strands | 10×6×0 | −5..5, 4..10, 0..0 | A flat plane of rain lines (and a second one turned 90°: two crossed planes) |
| fist_right / fist_left | rock | 5×5×5 | R13.5..R18.5 / L13.5..L18.5, 13.5..18.5, −2.5..2.5 | Cloudstone chunk, moss on top |
| fist_right / fist_left | root | 1×3×1 | R16..R17 / L15..L16, 10.5..13.5, −0.5..0.5 | A dangling root |

**About 11 cubes.**

**Rest pose:** floating, the fists either side at the cloud's middle height, the eyes narrowed.

## 6. Texture (64×64)

| Part | Paint |
|---|---|
| Cloud tops | Storm hair and sky pale ramps 3–5, **soft round shapes** (curved bands of ramps 3/4/5, brightest on top), no hard outline. |
| Belly | Storm violet ramps 1–3 on the bottom faces and the lower third of the side faces, blended up into the grey (a 2-row dithered band of solid pixels, no half-transparent ones). |
| Core | Lightning ramps 2–5: a bright ball (ramp 5 centre) with **2–3 zigzag sparks** reaching into the cloud round the gap (ramp 3–4). The cloud round the gap darker (storm violet 2). |
| Eyes | Lightning ramp 4–5, narrow, slanted inward (angry). |
| Rain | Sky pale 4 single-pixel dashes, 2 px long, on transparent. |
| Fists | Cloudstone ramps 2–4 (Spec 76), lumpy, a moss top (moss ramp 3), the root leather 2. |

**Glow** (`_glow.png`): the core and its sparks, the eyes. About 40 px.

## 7. Animations

File: `storm_elemental.animation.json`. Names start with `animation.storm_elemental.`.

| Name | Length | Loop | Hit time | Priority |
|---|---|---|---|---|
| `idle` | 2.4 s | Loop | — | A |
| `drift` | 2.0 s | Loop | — | A |
| `gust` | 1.6 s | Play once | 1.00 (the push) | A |
| `zap` | 1.2 s | Play once | 0.70 (the bolt) | A |
| `rock_slam` | 1.4 s | Play once | 0.85 | A |
| `hurt` | 0.4 s | Play once | — | A |
| `death` | 1.6 s | Hold on last frame | — | A |
| `rumble` | 2.0 s | Play once | — | B |

Sounds: `crownfall:entity.storm_elemental.rumble`, `.gust`, `.zap`, `.thud`, `.rain`.

**`idle`** (loop 2.4 s): `cloud` **bobs** (up 1 px at 1.2), each puff **swells** a little out of step (scale 1.05: top at 0.4, right at 0.8, left at 1.2, back at 1.6), the fists **orbit** gently (each moves forward 2 px and back 2 px in a slow circle, opposite to each other), the core flickers (scale 0.9 at 0.6 and 1.8), the rain falls (the `rain` bone slides down 2 px and snaps back, every 0.3 s).

**`drift`** (loop 2.0 s): leans the way it moves (`cloud` 10° forward), the back puff stretched (scale Z 1.2), the fists trailing behind (back 3 px).

**`gust`** (once 1.6 s, push at 1.00): **breathes in**: 0.0–0.8 every puff swells (scale 1.2), the eyes widen (scale Y 2), the fists pulled back (back 4 px); **1.00** it blows: the puffs shrink fast (scale 0.9 by 1.1), the cloud lurches back 3 px. The code pushes the player. Sound: gust at 1.0.

**`zap`** (once 1.2 s, bolt at 0.70): the core **charges**: scale 1.5 by 0.6, the cloud darkens (the puffs scale 0.95), the eyes narrow (scale Y 0.5); **0.70** the core flashes (scale 2.0 for 0.05 s) and the code fires the bolt; back by 1.2. Sound: zap at 0.7.

**`rock_slam`** (once 1.4 s, hit 0.85): the right fist rises high over the cloud (up 10 px, over the top by 0.6), holds; **0.85** slams down in front (down 14 px, forward 8 px); back to its place by 1.4. Sound: thud at 0.85.

**`hurt`** (once 0.4 s): the cloud squashes (scale Y 0.85) and puffs out again, the core flickers out (scale 0.5) and back.

**`death`** (hold, 1.6 s): **it rains itself out**: the rain doubles (scale Y 2), the puffs shrink one after another (top at 0.2, right at 0.4, left at 0.6, back at 0.8, middle at 1.0, each to scale 0), the core fizzles (scale 0 by 0.8), the eyes close (scale Y 0); the fists **drop** (down 20 px by 1.4, they fall like rocks). Hold. Sound: rain at 0.0.

**`rumble`** (once 2.0 s, an idle variant): a long grumble: the cloud shakes (±1 px, fast, 0.0–1.2), the core flickers three times, the eyes narrow. Sound: rumble at 0.0.

## 8. Done when

- [ ] Bone names exactly as in §5.1 (the code uses `cloud`, `core`, `fist_right`, `fist_left`)
- [ ] It reads as a **cloud** with rock fists from 20 blocks: pale top, dark belly, bright core
- [ ] Soft cloud shapes without half-transparent pixels; glow only on the core, sparks and eyes
- [ ] All A, then B animations; files named and placed as in §4; concepts saved; art guide §8 checklist ticked

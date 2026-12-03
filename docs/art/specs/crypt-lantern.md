# Spec: Crypt-lantern (T6 Necropolis mob)

> Asset #68. A small floating **lantern with a spirit inside**: the Necropolis's own lights, come alive. They drift in the dark, shoot little bolts of teal light, and gang up in the Hollow King's phase 2. A quick job: few cubes, simple animations, but the **glow** has to be good.
> Read the Art guide first. **Glow textures are allowed** (T6).

## 1. What it is

When the kings were buried, each grave got a lantern so they wouldn't lie in the dark. Over the centuries the lanterns' flames **woke up**: tiny spirits of light, lonely and grumpy, that hate anything warm and alive coming into their quiet. They aren't evil: they're **lights that forgot what they were for**.

- **Hostile**, flying, ranged. They keep 6–10 blocks away, circle, and shoot **teal light bolts**. In a group they **flare** together to blind the player for a moment.
- **Tier:** T6. **Where:** the Necropolis (Spec 67), the Deep Dark, and the Hollow King's phase 2.
- **Size in game:** **1 block** tall with the chain. Hitbox 0.6 × 0.8.
- **Textures:** `crypt_lantern.png` (64×32), `crypt_lantern_glow.png`.

## 2. Design

**Silhouette words:** small, hanging, swinging. A **lantern on a short broken chain**, floating with nothing holding it up, a little flame-creature inside with **two big eyes**.

| Part | Look |
|---|---|
| Lantern | An old **iron grave-lantern**: a square cage with a pointed cap and a ring on top, glass panes (some cracked, one missing), a little base with four feet. |
| Chain | A short **broken chain** hanging from the ring (3 links), swinging. |
| Spirit | Inside, a **teal flame** with a round body and **two big pale eyes** (no mouth). It can lean out of the missing pane to shoot. |
| Wisps | Two small **flame wisps** floating either side like little hands. |

**Colours:** deep iron (T6) for the lantern, crypt teal (glow) for the flame, spirit glow (Spec 24) for the eyes.

## 3. Concept prompt

> Concept art of a small floating haunted grave lantern creature, front, side and back views: an old square iron lantern with a pointed cap and a ring on top, glass panes with one cracked and one missing, four little feet, a short broken chain hanging from the ring, floating in the air with nothing holding it. Inside, a round teal flame spirit with two big pale eyes and no mouth, leaning out of the missing pane, and two little teal flame wisps floating either side like hands. Grumpy and lonely rather than evil. Eerie but colourful, glowing teal, storybook fantasy style, blocky shapes that could be made from cubes, plain light background. No skulls, no faces with teeth, no dragons, no text.

Save picks in `art/concepts/crypt_lantern/`.

## 4. Files to make

| File | Folder |
|---|---|
| `crypt_lantern.bbmodel` | `art/blockbench/` |
| `crypt_lantern.geo.json` | `assets/geo/` |
| `crypt_lantern.animation.json` | `assets/animations/` |
| `crypt_lantern.png`, `crypt_lantern_glow.png` (64×32) | `assets/textures/entity/` |

## 5. Model

### 5.1 Bone hierarchy

```
root                  pivot 0, 0, 0
└── lantern           pivot 0, 12, 0      (swings like a pendulum from the ring)
    ├── chain         pivot 0, 14, 0      (swings)
    ├── spirit        pivot 0, 6, 0       (the flame inside; moves on its own)
    │   └── eyes      pivot 0, 7, -2
    ├── wisp_right    pivot R5, 6, 0
    └── wisp_left     pivot L5, 6, 0
```

### 5.2 Cubes

| Bone | Cube | Size (W×H×D) | From → To | Notes |
|---|---|---|---|---|
| lantern | base | 6×1×6 | −3..3, 2..3, −3..3 | Iron, four 1-px feet painted at the corners |
| lantern | cage | 6×6×6 | −3..3, 3..9, −3..3 | The glass and iron bars: paint the panes as **see-through** frames (the pane pixels transparent, the bars solid); the front pane **missing** |
| lantern | cap | 4×2×4 | −2..2, 9..11, −2..2 | Pointed cap |
| lantern | ring | 2×2×1 | −1..1, 11..13, −0.5..0.5 | |
| chain | links | 1×4×1 | −0.5..0.5, 13..17, −0.5..0.5 | Broken at the top (paint an open link) |
| spirit | flame | 3×4×3 | −1.5..1.5, 4..8, −1.5..1.5 | The round teal body inside the cage |
| spirit | tip | 1×2×1 | −0.5..0.5, 8..10, −0.5..0.5 | The flame's tip |
| eyes | eyes | 3×1×0 | −1.5..1.5, 6.5..7.5, −1.6..−1.6 | A flat plane on the flame's front: two pale eyes |
| wisp_right / wisp_left | wisp | 1×2×1 | R4.5..R5.5 / L4.5..L5.5, 5..7, −0.5..0.5 | Little flames |

**9 cubes.** The cage must show the spirit inside: check from all sides.

**Rest pose:** hanging straight, the spirit in the middle of the cage, the wisps either side.

## 6. Texture (64×32)

| Part | Paint |
|---|---|
| Iron | Deep iron ramps 1–4, rusted joints (rust 2), rivets ramp 5. |
| Glass | Only the edges of the panes: 1-px crypt teal 2 lines on the bars' inner sides (light catching the glass); one pane **cracked** (a ramp-4 zigzag). |
| Spirit | Crypt teal ramps 2–5, brightest in the middle, a ramp-5 tip. |
| Eyes | Spirit glow ramp 4–5, round (2×2 looking, painted as 1×1 with a soft ramp-3 edge), wide apart. |
| Wisps | Crypt teal 3–5. |
| Chain | Deep iron 2–4. |

**Glow** (`_glow.png`): the spirit, its eyes, the wisps, the glass edge lines. About 40 px.

## 7. Animations

File: `crypt_lantern.animation.json`. Names start with `animation.crypt_lantern.`.

| Name | Length | Loop | Hit time | Priority |
|---|---|---|---|---|
| `idle` | 2.4 s | Loop | — | A |
| `fly` | 1.2 s | Loop | — | A |
| `bolt` | 1.2 s | Play once | 0.70 (the bolt leaves) | A |
| `flare` | 1.6 s | Play once | 1.00 (the blinding flash) | A |
| `hurt` | 0.4 s | Play once | — | A |
| `death` | 1.4 s | Hold on last frame | — | A |
| `sulk` | 3.0 s | Play once | — | B |

Sounds: `crownfall:entity.crypt_lantern.creak`, `.whoosh`, `.zap`, `.flare`, `.fizzle`.

**`idle`** (loop 2.4 s): the lantern **swings** gently like it hangs from an invisible hook: `lantern` ±6° on X (0.0 → 1.2 → 2.4), the chain swinging the other way 0.2 s late (±10°). The spirit **bobs** inside (up 0.5 px at 0.6, down at 1.8) and looks round (`eyes` move 0.5 px left at 1.0, right at 2.0). The wisps circle slowly (each up and down 1 px out of step). Sound: creak at 1.2.

**`fly`** (loop 1.2 s): leans into the direction it moves (`lantern` 15° forward), the chain streaming back (40°), the wisps trailing behind (moved back 2 px).

**`bolt`** (once 1.2 s, bolt at 0.70): the spirit **leans out** of the missing front pane: 0.0–0.5 `spirit` moves forward 2 px and grows (scale 1.2 at 0.5), the wisps pull in close to it; **0.70** a flick forward (the `spirit` forward 3 px, then snapping back to the middle by 0.9). The lantern kicks back 10° at 0.70 (recoil). Sound: zap at 0.7.

**`flare`** (once 1.6 s, flash at 1.00): the spirit swells to fill the cage (scale 1.6 by 0.8, the eyes squeezed shut: `eyes` scale Y 0.2), the wisps fly in and vanish inside (scale 0 at 0.8); **1.00** a flash (the code makes the light): the spirit scale 2.0 for 0.1 s, then back to 1.0 by 1.3; the wisps reappear by 1.6. Sound: flare at 1.0.

**`hurt`** (once 0.4 s): the lantern **jerks** 20° back and swings back, the spirit flickers (scale 0.7 at 0.1, 1.0 at 0.3).

**`death`** (hold, 1.4 s): the flame **goes out**: the spirit shrinks (scale 0 by 0.8) with a last look round (`eyes` 0.5 px left, right), the wisps fade (scale 0 by 0.6); at 0.8 the lantern **drops** (`root` down 10 px by 1.2) and tips over (`lantern` 90° on Z). Hold. Sound: fizzle at 0.4.

**`sulk`** (once 3.0 s, an idle variant when no player is near): the spirit **sinks** to the bottom of the cage (down 2 px), the wisps droop (down 2 px), the lantern swings to a stop (±2°), and it sighs (the spirit up 0.5 px at 2.0, down at 2.6).

## 8. Done when

- [ ] Bone names exactly as in §5.1 (the code uses `lantern`, `spirit`, `eyes`)
- [ ] The spirit is visible inside the cage from every side; the missing front pane reads
- [ ] It looks grumpy and lonely, not evil; glow only on the spirit, wisps, eyes and glass edges
- [ ] All A, then B animations; files named and placed as in §4; concepts saved; art guide §8 checklist ticked

# Spec: Glowmoth (ambient flying creature, 2 variants)

> Asset #16. A tiny moth that drifts around flowers at night and fills the Verdant Reach's glades with soft light. The smallest model so far and the **first flyer**: it teaches wing flapping and the **glow texture**.
> Read the Art guide first.

## 1. What it is

The design bible wants a world that's alive between fights. Glowmoths are the night version of the deer: little lights drifting over meadows in the Overworld, and **swarms** of them in the Verdant Reach (T3, the first custom dimension). They're harmless; they scatter when you run through them, and they settle on flowers to rest.

- **Tier:** ambient (Overworld meadows at night, the Verdant Reach always). **Behaviour (code):** flies in loose groups of 3 to 8, rests on flowers, flees from fast movement. Can be caught in a bottle (later).
- **Size in game:** about **0.4 blocks** wide with wings open (7 px wingspan), hitbox 0.3 × 0.3.
- **Two textures, same model:**

| Variant | Texture + glow | Where |
|---|---|---|
| Meadow glowmoth | `glowmoth_meadow.png` + `glowmoth_meadow_glow.png` | Overworld: warm pale-gold light |
| Reach glowmoth | `glowmoth_reach.png` + `glowmoth_reach_glow.png` | Verdant Reach: cool cyan-green light |

### The glow texture (new)

The Art guide says glow textures are for T4+ gear. **Glowmoths are the exception**: their glow is what they are. A `_glow.png` has the **same layout** as the main texture; pixels painted on it **shine in the dark** (the code draws them fullbright), everything else on it is **transparent**. Paint only the **wing spots** and the **abdomen tip** on it: about **10 to 14 glowing pixels in total**. No other glow anywhere in this pack.

## 2. Design

**Silhouette words:** soft, round, fluttery. Two big rounded wings and a fuzzy body.

| Part | Look |
|---|---|
| Body | A fuzzy round thorax and a short tapered abdomen with a **glowing tip**. |
| Head | Small, two big dark eyes, two **feathery antennae** curving up and out. |
| Wings | **Two pairs**: big rounded front wings and smaller back wings. Soft dusty colours with **two glowing eye-spots** on each front wing. |
| Legs | Not modelled (painted under the body). |

### New ramps

| Ramp | 1 darkest | 2 shadow | 3 base | 4 light | 5 highlight |
|---|---|---|---|---|---|
| Moth dust (meadow) | `#5C4E3A` | `#7E6C50` | `#A38E6A` | `#C4AE88` | `#E0CCA8` |
| Moth dust (reach) | `#2E4440` | `#3F5E58` | `#587C74` | `#7A9E94` | `#A2C2B8` |
| Moth glow (meadow) | `#C49A3C` | `#DDB452` | `#F0CC6C` | `#FAE096` | `#FFF2C8` |
| Glowcap glow (reach) | `#2E5C5A` | `#3F8A84` | `#5CB8AA` | `#86D8C8` | `#B6F0E2` |

## 3. Concept prompt

> Concept art of a tiny glowing fantasy moth, top view and side view: a round fuzzy body, big dark eyes, feathery antennae, two pairs of soft rounded wings with dusty pale-brown colours and two glowing golden eye-spots on each front wing, a glowing tail tip. A second version in cool teal-green with cyan glowing spots. Cute and calm, soft night lighting, bright storybook fantasy style, simple blocky shapes. No text.

Save picks in `art/concepts/glowmoth/`.

## 4. Files to make

| File | Folder |
|---|---|
| `glowmoth.bbmodel` | `art/blockbench/` |
| `glowmoth.geo.json` | `assets/geo/` |
| `glowmoth.animation.json` | `assets/animations/` |
| `glowmoth_meadow.png`, `glowmoth_meadow_glow.png`, `glowmoth_reach.png`, `glowmoth_reach_glow.png` (32×32 each, same layout) | `assets/textures/entity/` |

## 5. Model

Pixels, Y up, Z negative = front (where the head points). The moth is built **flying level**, wings spread flat, in the middle of the model space at about y 4 (the code lifts it into the air).

### 5.1 Bone hierarchy

```
root                       pivot 0, 0, 0
└── body                   pivot 0, 4, 0       (bobs while flying)
    ├── head               pivot 0, 4, -1.5
    │   ├── right_antenna  pivot R0.5, 5, -2.5
    │   └── left_antenna   pivot L0.5, 5, -2.5
    ├── right_forewing     pivot R1, 4.5, -0.5  (wing root: flaps around Z)
    ├── left_forewing      pivot L1, 4.5, -0.5
    ├── right_hindwing     pivot R1, 4.5, 1
    └── left_hindwing      pivot L1, 4.5, 1
```

### 5.2 Cubes

| Bone | Cube | Size (W×H×D) | From → To | Inflate | Notes |
|---|---|---|---|---|---|
| body | thorax | 2×2×3 | −1..1, 3..5, −1.5..1.5 | 0.25 | Fuzzy |
| body | abdomen | 2×2×3 | −1..1, 3..5, 1.5..4.5 | 0 | Glowing tip on the back face |
| head | head | 2×2×1 | −1..1, 3..5, −2.5..−1.5 | 0 | Two eye pixels on the front |
| right_antenna | antenna | 1×3×0 | R0..R1, 5..8, −2.5..−2.5 | 0 | A **flat plane** (depth 0): Blockbench allows 0-thick cubes for feathers; paint the feather shape, transparent around it. Bone tilted 25° forward and 20° out |
| left_antenna | antenna | mirrored | | | Mirror UV |
| right_forewing | wing | 4×0×4 | R1..R5, 4.5..4.5, −2.5..1.5 | 0 | **Flat plane**, rounded by transparent corner pixels |
| right_hindwing | wing | 3×0×3 | R1..R4, 4.5..4.5, 1..4 | 0 | Flat plane |
| left wings | (same) | mirrored | L1..L5 / L1..L4 | | Mirror UV |

**About 9 cubes.** Flat planes (one size = 0) are fine for wings and antennae; give them **double-sided** faces (in Blockbench, the face's "Cull" off is automatic for GeckoLib; just paint both the top and bottom face areas the template gives you).

**Rest pose:** flying level, wings spread flat, antennae up.

## 6. Texture (32×32, two sets)

| Part | Main texture | Glow texture |
|---|---|---|
| thorax | Moth dust ramps 3–5, fuzzy: alternate ramp 4 and 5 pixels | — |
| abdomen | Dust ramps 2–3 with ramp-1 stripe rings; the **back face (tip)** 2 px of glow colour | The same 2 px tip in **glow ramp 4–5** |
| head | Dust ramp 2, **two eyes**: ramp-1 pixels with a single ramp-5 dot | — |
| antennae | Feather shape: a 1-px stem with side barbs, dust ramp 4 | — |
| forewings (top) | Dust ramps 3–4 with a ramp-2 edge band; **two round eye-spots** (2×2 each) near the outer edge in glow ramp 3 with a ramp-1 ring | The two eye-spots in **glow ramps 4–5** |
| forewings (bottom) | Paler (dust ramps 4–5), spots fainter | The spots again (they glow from below too) |
| hindwings | Dust ramps 3–4, one small 1×1 spot | The spot |

## 7. Animations

File: `glowmoth.animation.json`. Names start with `animation.glowmoth.`.

| Name | Length | Loop | Used when | Priority |
|---|---|---|---|---|
| `fly` | 0.3 s | Loop | Flying | A |
| `hover` | 0.6 s | Loop | Hovering in place, near flowers | A |
| `rest` | 3.0 s | Loop | Sitting on a flower | A |
| `takeoff` | 0.4 s | Play once | Startled from rest | B |
| `death` | 0.8 s | Hold on last frame | Killed | B |

**`fly`** (loop 0.3 s): fast flaps. Wings rotate around Z at their roots; right wings positive, left negative (mirror).
| Time | Pose |
|---|---|
| 0.0 | Wings **up**: forewings 60° up, hindwings 50° up. `body` down 0.5 px. |
| 0.15 | Wings **down** (linear): forewings 30° down, hindwings 25° down. `body` up 0.5 px. Hindwings lag by **0.05 s** (put their keys at 0.05 and 0.20 instead). |
| 0.3 | Same as 0.0. |

**`hover`** (loop 0.6 s): slower, the body bobs and tilts.
| Time | Pose |
|---|---|
| 0.0 | Wings 45° up. `body` 10° nose-up. Antennae 0°. |
| 0.3 | Wings 20° down. `body` up 1 px. Antennae 8° back. |
| 0.6 | Same as 0.0. |

**`rest`** (loop 3.0 s): sitting with wings closed up over the back like a tent, opening slowly once.
| Time | Pose |
|---|---|
| 0.0 | `body` down to y 0 (sitting on the flower: `root` down 4 px). Wings folded: forewings 80° up and 30° back (Y), hindwings tucked under them. |
| 1.2 | Wings open slowly to 10° up (showing the spots). |
| 1.8 | Hold open. Antennae twitch 10°. |
| 2.4 | Close again. |
| 3.0 | Same as 0.0. |

**`takeoff`** (once 0.4 s)
| Time | Pose |
|---|---|
| 0.0 | `rest` pose. |
| 0.1 | Wings snap open and down 30°. `root` up 1 px. |
| 0.2 | Wings up 60°. `root` up 3 px. |
| 0.4 | `fly` first pose at full height (`root` 0). |

**`death`** (hold, 0.8 s)
| Time | Pose |
|---|---|
| 0.0 | `fly` pose. |
| 0.3 | Wings fold up 80°, `body` rolls 90° onto its side, `root` down 2 px. |
| 0.8 | `root` down 4 px (on the ground), hold. The code fades the glow out. |

## 8. Done when

- [ ] 9 cubes or so, wings and antennae as flat planes painted on both sides
- [ ] Two texture sets, each with a matching `_glow.png` that has **only 10–14 glowing pixels** (spots and tail), everything else transparent
- [ ] `fly` and `hover` loop smoothly; hindwings lag a little behind the forewings
- [ ] Looks cute and calm, readable as "a little light with wings" at 10 blocks
- [ ] Files named and placed as in §4; concepts saved; art guide §8 checklist ticked

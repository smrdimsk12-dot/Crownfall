# Spec: The Grey Stag (wandering mini-boss, a forest spirit)

> Asset #24. A rare, ancient silver stag that wanders the forests at dawn and dusk. It **reuses your forest deer model** (Spec 6) with bigger antlers, a new texture, a glow texture and five new animations, so it's a quick win for a memorable creature.
> Read the Art guide first, and have your `forest_deer.bbmodel` open.

## 1. What it is

The design bible's "forest spirit" mini-boss: players should tell their friends they saw it. It's **neutral**: it stands and watches you, and only fights if attacked. In a fight it charges, rears and stamps, and calls spectral deer. When beaten it **doesn't die**: it bows its head and fades away, leaving an antler behind.

- **Tier:** wandering mini-boss (T2–T3). **Where:** Overworld forests and the Verdant Reach edges, at dawn and dusk, rarely.
- **Size in game:** the deer model at **1.8×** (the code scales it): about 4 blocks to the antler tips. Hitbox 1.6 × 2.9.
- **Files:** a **copy** of the deer model with bigger antlers, plus new textures and its own animation file.

## 2. Design

**Silhouette words:** ancient, silver, crowned. From 40 blocks you must see: **a huge pale stag with a crown of antlers**.

| Part | Look |
|---|---|
| Coat | **Silver-grey**, almost white on the back, darker grey legs, a long shaggy **white mane** on the neck. Old scars healed pale. |
| Antlers | **Huge**: 6 points per side, spreading wide like a crown, pale bone-white with **moss and tiny white flowers** growing on them, and the very tips softly glowing. |
| Eyes | Calm, dark, wise. |
| Details | Small vines and leaves tangled in the mane, a ribbon of moss along the spine. |

### New ramps

| Ramp | 1 darkest | 2 shadow | 3 base | 4 light | 5 highlight |
|---|---|---|---|---|---|
| Spirit coat (silver) | `#5E626A` | `#80858C` | `#A4A9AF` | `#C8CCD0` | `#E8EBEE` |
| Spirit glow | `#7C9AA8` | `#9CBAC6` | `#BCD6E0` | `#DAEEF4` | `#F2FAFC` |

### Glow texture

Like the Glowmoth, the Grey Stag gets a `_glow.png` because the glow is what it is. Paint **only the antler tips** (the last pixel of each of the 12 points) and **a 1-px line down the centre of the forehead**, about **16 glowing pixels**, in the spirit glow ramp 4–5. Everything else transparent.

## 3. Concept prompt

> Concept art of an ancient majestic silver stag, a forest spirit, side and front views: a huge pale silver-grey deer, almost white on the back, a long shaggy white mane with vines and leaves tangled in it, enormous spreading antlers with six points per side like a crown, pale as bone, with moss and tiny white flowers growing on them and softly glowing tips, calm wise dark eyes, healed pale scars. Dawn light, mist, majestic and gentle. Bright storybook fantasy style, blocky shapes that could be made from cubes. No dragons, no text.

Save picks in `art/concepts/grey_stag/`.

## 4. Files to make

| File | Folder |
|---|---|
| `grey_stag.bbmodel` (start as a copy of `forest_deer.bbmodel`) | `art/blockbench/` |
| `grey_stag.geo.json` | `assets/geo/` |
| `grey_stag.animation.json` | `assets/animations/` |
| `grey_stag.png`, `grey_stag_glow.png` (64×64; Blockbench may need 128×64 for the new antler cubes, use whatever the template gives) | `assets/textures/entity/` |

## 5. Model changes (from the deer)

1. Open `forest_deer.bbmodel`, *File → Save As* `grey_stag.bbmodel`, and change the model identifier to `grey_stag`.
2. **Keep every bone and every cube** of the deer, with the same names and pivots. The deer's animations are a starting point (you'll copy `idle`, `walk`, `run`, `alert` and `hurt`).
3. **Add a mane:** a new cube on `neck`: 2×9×2 at −1..1, 17..26, −5..−3, inflate 0.5 (shaggy, painted with ragged edges on the back face).
4. **Replace the antlers** (delete the deer's antler cubes, keep the `antlers` bone) with this bigger set. Build the right side, mirror for the left:

| Cube | Size (W×H×D) | From → To | Cube rotation | Notes |
|---|---|---|---|---|
| right_beam | 1×10×1 | R1..R2, 29..39, −9..−8 | Z −22.5° (leans out) | The main beam |
| right_beam_upper | 1×6×1 | R4..R5, 37..43, −9..−8 | Z −45° | Continues the curve outward |
| right_brow_tine | 1×1×4 | R1..R2, 31..32, −13..−9 | none | Points forward |
| right_bez_tine | 1×1×3 | R2..R3, 34..35, −12..−9 | none | Second forward point |
| right_mid_tine | 1×4×1 | R3..R4, 36..40, −10..−9 | Z −22.5° | Up |
| right_crown_1 | 1×3×1 | R6..R7, 41..44, −9..−8 | none | Top crown point |
| right_crown_2 | 1×3×1 | R7..R8, 39..42, −8..−7 | Z −22.5° | Outer crown point |
| right_flowers | 2×1×2 | R3..R5, 38..39, −10..−8 | none | A clump of moss and white flowers |

That's **6 points per side** (brow, bez, mid, the beam tip and two crown points). If a point clashes with another, nudge it 1 px.

5. Make the texture template (art guide §6.4) once the cubes are final; repaint everything with the spirit ramps.

## 6. Texture

| Part | Paint |
|---|---|
| trunk | Spirit coat ramps 4–5 on the back, 3 on the sides, the belly ramp 5 (near white). **Healed scars**: 3 short ramp-5 lines on the right flank. A **moss ribbon** (moss ramps 3–4) along the spine. |
| neck, mane | Coat on the neck; the **mane** in linen ramps 4–5 (white) with 2 leaves (willow leaf) and a vine tangled in. |
| head | Coat ramp 4, darker grey around the eyes and the snout (ramp 2), dark nose (ramp 1), **eyes**: 1×2 ramp-1 with a single spirit glow ramp-5 glint. |
| ears | Coat, inner face ramp 5. |
| antlers | Linen ramps 3–5 (bone-pale), ramp 2 rings at the base, **moss** on the beams, the flower clumps white (linen 5) with yellow centres (candle flame 4). Tips: ramp 5. |
| legs | Coat ramps 2–3 (darker), hooves rogue cloth ramp 1–2. |
| tail | Coat on the back, white underneath. |
| glow | Only the 12 antler tips and the forehead line (see §2). |

## 7. Animations

File: `grey_stag.animation.json`. Names start with `animation.grey_stag.`. Copy the deer's `idle`, `walk`, `run`, `alert` and `hurt` into this file (rename them `animation.grey_stag.*`; they work unchanged because the bones are the same). New ones:

| Name | Length | Loop | Hit time | Priority |
|---|---|---|---|---|
| `idle`, `walk`, `run`, `alert`, `hurt` | (as the deer) | | | A (copied) |
| `charge` | 1.6 s | Play once | 1.10 (impact) | A |
| `rear_stomp` | 1.8 s | Play once | 1.20 (hooves land) | A |
| `fade` (its "death") | 3.0 s | Hold on last frame | — | A |
| `call_spirits` | 2.4 s | Play once | 1.60 (spirit deer appear) | B |
| `bow` (greets a player who doesn't attack) | 2.0 s | Play once | — | B |

Sounds: `crownfall:entity.grey_stag.bellow`, `.snort`, `.charge`, `.stomp`, `.chime` (a soft bell-like sound for the spirits), `.fade`.

**`charge`** (once 1.6 s, impact 1.10): head down, antlers forward. The code moves it; animate in place.
| Time | Pose |
|---|---|
| 0.0 | `alert` pose (head high). |
| 0.40 | **Wind-up:** paws the ground: `front_right_leg` scrapes back 30° and forward twice (0.2 and 0.4). Sound: snort at 0.2. |
| 0.80 | **Lowers the antlers:** `neck` 60° forward-down, `head` 20° up relative (antlers pointing forward), `body` 5° nose-down. Back legs bent (thighs 20° forward, shins 30° back): ready to spring. |
| 0.80 → 1.10 | **Gallop** (two strides of the deer's `run` leg poses squeezed into 0.3 s). Sound: charge at 0.85. |
| 1.10 | **Impact:** `neck` snaps 10° up, `head` tosses 15° up, `body` 5° back. |
| 1.6 | `alert` pose. |

**`rear_stomp`** (once 1.8 s, hooves land at 1.20): rears up on the back legs and crashes down.
| Time | Pose |
|---|---|
| 0.0 | `alert` pose. |
| 0.70 | **Rears:** `body` 45° nose-up (pivot near the back hips: also move `body` back 2 px so the hind legs stay under it), front legs lifted and folded (upper 60° forward, shins 90° back), `neck` 20° back, `head` 10° up. Sound: bellow at 0.5. |
| 1.00 | Hold at the top, front hooves kicking (±15°). |
| 1.20 | **Stomp (linear):** `body` back to level, front legs straight down (hooves at y 0), `root` down 1 px. Sound: stomp (the code sends a shockwave). |
| 1.8 | `alert` pose. |

**`call_spirits`** (once 2.4 s, spirits at 1.60)
| Time | Pose |
|---|---|
| 0.0 | `alert` pose. |
| 0.60 | Raises its head high: `neck` 20° back, `head` 30° up (antlers back over the spine). |
| 1.00 → 1.60 | **Bellows:** `head` holds, `body` up 0.5 px, a 1° tremble. Sound: bellow at 1.0, chime at 1.5. |
| 2.4 | `alert` pose. |

**`bow`** (once 2.0 s): a slow, gentle greeting.
| Time | Pose |
|---|---|
| 0.0 | Idle. |
| 0.80 | `neck` 40° forward-down, `head` 20° down (antlers lowered toward the player), `front_right_leg` 20° forward with the shin 30° back (a little curtsey). |
| 1.40 | Hold. |
| 2.0 | Idle. |

**`fade`** (hold, 3.0 s): beaten, it bows and fades (the code fades it out and drops an antler).
| Time | Pose |
|---|---|
| 0.0 | `alert` pose. |
| 0.80 | Lowers itself: front legs fold (upper 10° back, shins 90° back: kneeling on its front knees), `body` 15° nose-down, `root` down 4 px. |
| 1.60 | `neck` 45° forward-down, `head` 10° down: a deep bow. Sound: fade at 1.6. |
| 3.0 | Hold. |

## 8. Done when

- [ ] All the deer's bones kept with the same names (the copied animations still work)
- [ ] The new antlers have 6 points per side and read as a crown from 40 blocks
- [ ] The glow texture has only the 12 antler tips and the forehead line (about 16 pixels)
- [ ] Silver, ancient and gentle; it bows, it doesn't die
- [ ] All A, then B animations; files named and placed as in §4; concepts saved; art guide §8 checklist ticked

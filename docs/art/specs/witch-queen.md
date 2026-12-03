# Spec: The Witch-Queen of the Mire (T3/T4 optional boss)

> Asset #80. The queen of the Mire Hags (Spec 23): a giant swamp witch who **grew into the bog**. Her lower half is a mound of roots, mud and lily pads; her upper half an old healer in a crown of reeds. Her fight teaches **cleansing debuffs**. An optional boss, but a big job: no legs, a huge body, a long reach.
> Read the Art guide first, the Mire Hag spec (her coven), the Bog Troll (Spec 22: her guards) and the Mire Witch Huts (Spec 60). **Glow textures are allowed** for the hex lights (she's a T3/T4 boss, and the hex-green glow is her whole look).

## 1. What it is

**Mother Agnes Fenwick** was the **marsh healer** of the swamp villages, the one the Mire Hags learned from. When a fever came, she couldn't save the children of her village. She went into the deepest bog and **made a bargain with the mire itself**: it gave her power over sickness, but only to **give** it, never to take it away. She's been in the bog ever since, and the bog has grown into her.

Her fight **teaches cleansing**: every attack puts a **hex** on the player (slowness, weakness, poison, blindness). The arena has **clean springs** (the code) where the player washes hexes off. She tries to keep them away from the springs.

**Her story (show it in the art):** in her crown of reeds there's a **little cloth doll** tucked in like a flower: a child's, from the village. When she dies she sinks into the bog holding it, and says: *"I only wanted them to stop coughing."*

- **Tier:** T3/T4 optional boss. **Where:** the heart of the great swamps, in her lair (its build comes in a later builders pack).
- **Size in game:** about **4 blocks** tall (64 px): the mound 2 blocks, the witch on top 2 more. Hitbox 3.0 × 3.8. **She doesn't walk**: she **sinks** and **rises** somewhere else.
- **Two phases:** phase 1 (100 % to 50 %) **the queen**: hexes from range; phase 2 (50 % to 0 %) **the bog**: she sinks, the mound rises as a huge **mud hand** that grabs, and hag-spirits rise.
- **Textures:** `witch_queen.png` (256×256), `witch_queen_glow.png`.

## 2. Design

**Silhouette words:** a tall thin old woman growing out of a big round mound. From 30 blocks: **a crooked witch on a hill of roots and mud, with long arms and a crown of reeds**.

| Part | Look |
|---|---|
| Head | A **long, kind old face**, gone grey-green, deep lines, sad tired eyes glowing **hex green**, long **grey hair** full of moss and duckweed. A **crown of reeds and cattails** with tiny green candle flames on the tips, and the **cloth doll** tucked in the front. |
| Body | A thin **healer's dress** (once white, now swamp-stained), a **healer's apron** with pockets full of herb bundles and little bottles, a shawl of **moss**. |
| Arms | **Very long**, thin, with knobbly fingers, **roots** growing from the elbows and twining round the forearms. |
| Mound | Her lower body is a **bog mound**: a big lumpy hill of **mud and roots**, **lily pads** and **mushrooms** on it, little **hex-bottles** stuck in it like candles, roots dragging behind. |
| Staff | A **healer's staff**: a crooked branch with a **lantern** of green hex-fire hanging from the top and **bundles of herbs** tied on. |

**Colours:** swamp mud (Spec 22) for the mound, troll skin and hex green (Spec 23) for her skin tint and the glow, hair grey, linen (stained) for the dress, moss and willow leaf for the moss and reeds.

## 3. Concept prompt

> Character concept art of a giant swamp witch queen boss, front, side and back views. An old tall thin woman healer whose lower body has grown into a big lumpy bog mound of mud and roots with lily pads, mushrooms and small glass bottles stuck in it like candles. A long kind tired face gone grey-green, sad eyes glowing hex green, long grey hair full of moss, a crown of reeds and cattails with tiny green flames on the tips and a little cloth doll tucked into the front. A swamp-stained healer's dress and an apron with pockets full of herb bundles and bottles, a moss shawl, very long thin arms with knobbly fingers and roots twining round them, a crooked branch staff with a green fire lantern and herb bundles tied on. Sad, eerie, motherly. Bright storybook fantasy colours, swampy greens and browns with glowing green, clear readable silhouette, blocky shapes that could be built from cubes, plain light background. No skulls, no bones, no pointed witch hat, no warts, no dragons, no text.

Save picks in `art/concepts/witch_queen/`.

## 4. Files to make

| File | Folder |
|---|---|
| `witch_queen.bbmodel` | `art/blockbench/` |
| `witch_queen.geo.json` | `assets/geo/` |
| `witch_queen.animation.json` | `assets/animations/` |
| `witch_queen.png`, `witch_queen_glow.png` (256×256) | `assets/textures/entity/` |

## 5. Model

### 5.1 Bone hierarchy

```
root                        pivot 0, 0, 0
└── mound                   pivot 0, 0, 0        (sinks and rises)
    ├── roots_back          pivot 0, 4, 12       (drag behind)
    ├── mud_hand            pivot R12, 4, -6     (hidden in phase 1; the giant grabbing hand)
    └── witch               pivot 0, 30, 0       (her upper body; leans)
        ├── apron           pivot 0, 30, -4
        ├── head            pivot 0, 50, -1      (the code turns this)
        │   ├── hair        pivot 0, 54, 3
        │   └── crown       pivot 0, 58, 0
        │       └── doll    pivot 0, 58, -5
        ├── right_upper_arm pivot R6, 48, 0
        │   └── right_forearm pivot R7, 38, 0
        │       └── staff   pivot R7, 27, -1
        └── left_upper_arm  pivot L6, 48, 0
            └── left_forearm  pivot L7, 38, 0
```

### 5.2 Cubes

| Bone | Cube | Size (W×H×D) | From → To | Notes |
|---|---|---|---|---|
| mound | base | 36×14×32 | −18..18, 0..14, −16..16 | The wide bottom of the mound |
| mound | middle | 26×10×24 | −13..13, 14..24, −12..12 | |
| mound | top | 16×8×16 | −8..8, 24..32, −8..8 | Where she grows out of it |
| mound | lumps | 6×4×6 to 10×6×10 ×5 | round the sides | Lumps, with lily pads (flat 4×0×4 planes) and mushrooms (2×3×2) |
| mound | bottles | 1×3×1 ×6 | stuck in the top and sides | Hex-bottles |
| roots_back | roots | 3×3×14 ×3 | trailing back from the mound's back, y 0..3 | |
| mud_hand | palm | 14×6×14 | R5..R19, 4..10, −13..1 | A giant hand of mud and roots |
| mud_hand | fingers | 3×12×3 ×4 | rising from the palm's front edge | Long, knobbly; the thumb 3×8×3 on the side |
| witch | torso | 10×18×6 | −5..5, 30..48, −3..3 | Thin |
| witch | shawl | 12×5×8 | −6..6, 44..49, −4..4 | Moss |
| apron | apron | 9×12×1 | −4.5..4.5, 28..40, −4..−3 | Pockets with herbs and bottles (paint, plus 2 small bottle cubes) |
| head | head | 8×10×8 | −4..4, 49..59, −5..3 | A long face |
| hair | hair | 9×12×3 | −4.5..4.5, 42..54, 3..6 | Long, mossy |
| crown | reeds | 1×6×1 ×7 | round the head, y 58..64 | Reeds and cattails (some with a 1×2×1 brown cattail head), a tiny flame cube 1×1×1 on 4 of them |
| doll | doll | 2×4×1 | −1..1, 58..62, −6..−5 | The cloth doll |
| right_upper_arm | arm | 3×12×3 | R5..R8, 36..48, −1.5..1.5 | Long and thin |
| right_forearm | forearm | 3×14×3 | R5..R8, 22..36, −1.5..1.5 | Roots twining (paint plus 2 root cubes 1×4×1) |
| right_forearm | hand | 4×5×2 | R4.5..R8.5, 17..22, −1..1 | Knobbly fingers (paint) |
| staff | branch | 2×44×2 | R6..R8, 2..46, −2..0 | Crooked: add a 2×6×2 kink cube rotated 22.5° near the top |
| staff | lantern | 3×4×3 | R5.5..R8.5, 40..44, −4..−1 | Green hex-fire inside |
| left arm | (same 3 cubes) | mirrored | L5..L8 | |

**About 45 cubes** (budget 160).

**Rest pose:** the witch upright on her mound, leaning 10° forward, the staff in her right hand planted on the mound, the left hand open and low (as if offering something).

## 6. Texture (`witch_queen.png`, 256×256)

| Part | Paint |
|---|---|
| Face | Troll skin ramps 3–5 blended with skin A 3 (grey-green, not monstrous), **kind** deep lines, sad tired eyes (hex green 4–5, glow). No warts, no hooked nose: she was a gentle healer. |
| Hair | Hair grey ramps 2–4 with **moss** (moss 2–3) and **duckweed** (vine green 4 dots). |
| Crown | Reeds willow leaf 2–3, cattails leather 2, the tiny **flames** hex green 4–5 (glow). The **doll**: a rag doll of patched linen (linen 3–4) with button eyes (leather 1) and yarn hair (bandit red 3). |
| Dress | Linen ramps 2–3, **stained** with swamp mud (ramp 2 patches rising from the bottom), a faded embroidered **leaf** on the collar. |
| Apron | Linen 3 with **pockets** stuffed with herb bundles (vine green, blossom), little bottles (sea-glass and hex green). |
| Arms | Troll skin / skin blend, **roots** (leather 1–2) twining round the forearms. |
| Mound | Swamp mud ramps 1–4, lumpy, **roots** crossing it (leather 1–2), **lily pads** (vine green 3–4 with a notch), **mushrooms** (leather 4 caps with linen 5 spots), the **bottles** (hex green 3–5 inside a glass rim). |
| Mud hand | Swamp mud with roots, darker in the palm, moss on the knuckles. |
| Staff | Carved wood (dark: ramps 1–3), herb bundles, the lantern brass with **hex green fire** (glow). |

**Glow** (`_glow.png`): the eyes, the crown's flames, the bottles, the lantern fire. About 120 px.

## 7. Animations

File: `witch_queen.animation.json`. Names start with `animation.witch_queen.`. Hit times are exact. **Every attack has a wind-up of at least 0.6 s.**

| Name | Length | Loop | Hit times | Punish window | Phase | Priority |
|---|---|---|---|---|---|---|
| `idle` | 3.0 s | Loop | — | — | 1 | A |
| `sink` | 1.2 s | Play once | — | — | 1 and 2 | A |
| `rise` | 1.4 s | Play once | — | — | 1 and 2 | A |
| `hex_throw` | 1.4 s | Play once | 0.80 (a hex bottle flies) | 0.90–1.30 | 1 and 2 | A |
| `hex_wave` | 2.0 s | Play once | 1.10 (a ring of hex spreads) | 1.20–1.90 | 1 | A |
| `staff_sweep` | 1.6 s | Play once | 0.95 | 1.05–1.50 | 1 and 2 | A |
| `death` | 8.0 s | Hold on last frame | — | — | 2 | A |
| `bog_wakes` (phase change) | 4.0 s | Play once | — (can't be hurt) | — | 1 → 2 | B |
| `mud_grab` | 2.2 s | Play once | 1.30 (the hand closes) | 1.40–2.10 | 2 | B |
| `call_the_coven` | 2.0 s | Play once | 1.10 (the code spawns hag-spirits) | 1.20–1.90 | 2 | B |

Sounds: `crownfall:entity.witch_queen.hum` (an old lullaby, hummed), `.bubble`, `.cast`, `.shatter`, `.squelch`, `.sigh`, `.last_words`.

**`idle`** (loop 3.0 s): she **rocks** gently (`witch` ±4° forward and back, like rocking a cradle), the hair and reeds sway, the lantern swings 5°, the mound **bubbles** (a lump swells: scale 1.05 at 1.5). Sound: hum at 0.0.

**`sink`** (once 1.2 s): the whole `mound` **sinks** into the ground (`mound` down 40 px by 1.0), the witch going last, arms up. The code moves her. Sound: squelch at 0.2.

**`rise`** (once 1.4 s): the reverse: up from 40 px down to 0 by 1.0, the witch first, shaking off mud (`witch` ±5° at 1.2).

**`hex_throw`** (once 1.4 s, hit 0.80): the left hand pulls a bottle from her apron (`left_upper_arm` 30° forward and 40° in at 0.3), 0.6 drawn back over her shoulder (left arm 150° up), **0.80** thrown (left arm 60° forward). Sound: cast at 0.8.

**`hex_wave`** (once 2.0 s, hit 1.10): the staff raised high (right arm 160° up), the lantern flaring (scale 1.3) at 0.8, **1.10** the staff slammed down onto the mound (right arm 60° forward, `witch` 20° forward): the code sends a ring of hex. Sound: shatter at 1.1.

**`staff_sweep`** (once 1.6 s, hit 0.95): a long low swing of the staff round her (`witch` twisted 50° right at 0.7, swept 60° left at 0.95), for players who get too close.

**`bog_wakes`** (once 4.0 s): **the bog takes over.** 1.0 she cries out (`head` back 30°, arms out). 2.0 the witch sinks **into** the mound (`witch` down 20 px: only her head and shoulders showing). 3.0 the code shows `mud_hand`: it **rises** out of the mound's side (from 20 px down, fingers curling open). 4.0 hold. Sound: squelch at 2.0, bubble at 3.0.

**`mud_grab`** (once 2.2 s, hit 1.30): the mud hand rears up (palm up 10 px, back 20°) at 0.9, **1.30** slams down and **closes** (the fingers curl 80°) on the player's spot; stuck in the ground 1.40–2.10.

**`call_the_coven`** (once 2.0 s, at 1.10): her head and arms rise from the mound (`witch` up 10 px), arms wide, she **hums** loudly (`head` 20° up); 1.10 the code raises hag-spirits. Sound: hum at 0.5.

**`death`** (hold, 8.0 s): **she lets go.** The code hides `mud_hand` at 1.0 and plays the last line at 5.0.

| Time | Pose |
|---|---|
| 0.0 | `call_the_coven` pose. |
| 1.00 | The mud hand crumbles (the code hides it), the witch rises fully out of the mound (`witch` up to 0). |
| 2.50 | She reaches up to her crown and takes out the **doll** (`left_upper_arm` 150° up; the `doll` bone follows the hand down to her chest by 3.5). |
| 3.50 | Holds the doll to her chest with both hands (both arms 50° forward, 40° in), `head` bowed 20°. The staff falls (the `staff` bone drops flat). |
| 5.00 | The last line. |
| 5.50 | The mound **sinks slowly** (`mound` down 50 px by 8.0), carrying her down, holding the doll, `head` lifting 10° at the end. |
| 8.0 | Hold (gone). The code leaves the doll on the water and a clean spring where she was. |

## 8. Done when

- [ ] Bone names exactly as in §5.1 (the code uses `head`, `mound`, `witch`, `mud_hand`, `staff`, `doll`)
- [ ] She reads as a **sad old healer**, not a cartoon witch: no pointed hat, no warts, no hooked nose
- [ ] The mound is lumpy with lily pads, mushrooms and bottles; the mud hand rises cleanly in phase 2
- [ ] The doll is visible in the crown from 10 blocks; glow only on the eyes, flames, bottles and lantern
- [ ] Every attack's wind-up at least 0.6 s; hit times exact
- [ ] All A, then B animations; files named and placed as in §4; concepts saved; art guide §8 checklist ticked

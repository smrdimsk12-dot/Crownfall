# Spec: Elowen (the princess's spirit, for the ending)

> Asset #85. **The girl the whole story is about.** Princess Elowen, Caedmon's daughter, whose soul has been inside the Crown for twenty years. She appears **once**, at the very end, made of soft light. A small model with only a few animations, but it's the last thing players see: make every pixel count.
> Read the Art guide first, the Hollow Emperor spec (Spec 84, §5.3 and the death scene) and the Keepsakes in Spec 30: every Pentarch's Keepsake was something of hers or for her.

## 1. What it is

Elowen was about **ten** when she fell ill. Everyone loved her: Maelis taught her to climb trees and name birds (the Thornmother's carved bird), Brannoc made her a ring she never got (Forgefather's ring), Corwen promised her the sea (the Drowned King's ship drawing), Hollin and Seraphine guarded her door. When the player reforges the Crown and beats the Emperor, the Crown lets her go. She appears in front of her father, made of light, and **hugs him**. Then they're both gone.

- **Role:** a scene character (no fighting, no health). The code spawns her in the Hollow Emperor's death scene and in the Chronicle's last page (a still picture: a screenshot of her `idle` pose).
- **Size in game:** **1.2 blocks** tall (20 px): a child.
- **Textures:** `elowen.png` (64×64), `elowen_glow.png`.

## 2. Design

**Silhouette words:** small, light, bright, a little untidy. A **child in a nightgown**, barefoot, hair loose, made of light.

| Part | Look |
|---|---|
| Head | A round child's face, **big eyes**, freckles, a gap-toothed smile (one front tooth missing: she's ten). Long **messy hair** with a few **leaves** and a **feather** stuck in it (she climbed trees). |
| Body | A simple long **nightgown** (she was ill in bed), a **shawl** round her shoulders. |
| Hands | Small; in her right hand a **carved wooden bird** (the Thornmother's Keepsake, Spec 30). |
| Feet | Bare. |
| Light | All of her is **soft white-gold light**, a little brighter at the edges, with **small specks of light** drifting off her (painted on a separate plane). |

**Colours:** white-gold (Spec 88, now official T8) for the nightgown and the light, skin A ramps 3–5 (lightened), **Elowen's hair** (new), vine green 3 for the leaves, carved wood for the bird.

### New ramp

| Ramp | 1 darkest | 2 shadow | 3 base | 4 light | 5 highlight |
|---|---|---|---|---|---|
| Elowen's hair (light chestnut) | `#7A5438` | `#9A6E4C` | `#BA8C64` | `#D4AA80` | `#EAC8A2` |

## 3. Concept prompt

> Character concept art of a ten-year-old princess's spirit made of soft glowing white-gold light, front, side and back views: a small girl in a simple long nightgown with a shawl round her shoulders, barefoot, long messy light chestnut hair with a couple of leaves and a small feather caught in it, a round face with big eyes, freckles and a gap-toothed smile (one front tooth missing), holding a small carved wooden bird in her right hand. Small specks of light drifting off her. Warm, innocent, a little mischievous, heartbreaking. Bright storybook fantasy style, blocky shapes that could be made from cubes, plain light background. No wings, no halo, no crown, no text.

Save picks in `art/concepts/elowen/`.

## 4. Files to make

| File | Folder |
|---|---|
| `elowen.bbmodel` | `art/blockbench/` |
| `elowen.geo.json` | `assets/geo/` |
| `elowen.animation.json` | `assets/animations/` |
| `elowen.png`, `elowen_glow.png` (64×64) | `assets/textures/entity/` |

## 5. Model

Child proportions: a big head, a short body.

### 5.1 Bone hierarchy

```
root                    pivot 0, 0, 0
├── right_leg           pivot R1, 7, 0
├── left_leg            pivot L1, 7, 0
└── body                pivot 0, 7, 0
    ├── gown            pivot 0, 7, 0      (the skirt; sways)
    ├── shawl           pivot 0, 14, 0
    ├── specks          pivot 0, 10, 0     (drifting light)
    ├── head            pivot 0, 14, 0     (the code turns this)
    │   └── hair        pivot 0, 20, 2
    ├── right_arm       pivot R3, 14, 0
    │   └── bird        pivot R3.5, 8, -1
    └── left_arm        pivot L3, 14, 0
```

### 5.2 Cubes

| Bone | Cube | Size (W×H×D) | From → To | Inflate | Notes |
|---|---|---|---|---|---|
| legs | leg | 2×7×2 | R0..R2 / L0..L2, 0..7, −1..1 | 0 | Bare feet at the bottom |
| body | torso | 6×7×3 | −3..3, 7..14, −1.5..1.5 | 0 | |
| gown | skirt | 6×7×3 | −3..3, 1..8, −1.5..1.5 | 0.5 | To the ankles |
| shawl | shawl | 7×3×4 | −3.5..3.5, 11..14, −2..2 | 0.25 | |
| head | head | 7×7×7 | −3.5..3.5, 14..21, −3.5..3.5 | 0 | Big, round face painted |
| hair | hair | 7×6×2 | −3.5..3.5, 14..20, 3..5 | 0.25 | Long at the back; a leaf and a feather painted |
| arms | arm | 2×7×2 | R3..R5 / L3..L5, 7..14, −1..1 | 0 | |
| bird | bird | 2×2×3 | R3..R5, 6..8, −3..0 | 0 | The carved bird (Spec 30's Keepsake) |
| specks | specks | 10×14×0 | −5..5, 2..16, 0..0 | 0 | A flat plane of light specks (and a second one crossed at 90°) |

**About 12 cubes.**

**Rest pose:** standing, feet together, the bird held in both hands at her chest (both arms 50° forward and 30° in).

## 6. Texture (64×64)

| Part | Paint |
|---|---|
| Face | Skin A ramps 3–5, **freckles** (6–8 ramp-3 dots over the nose), **big eyes** 2×2 (faded crown blue 3 with a linen-5 glint), a gap-toothed smile (a 3×1 mouth with one dark gap pixel). Rosy cheeks (skin A 4 with a bandit red 4 dot). |
| Hair | Elowen's hair ramps 2–5, **messy**: strands going different ways, a **leaf** (vine green 3–4, 2×1) and a small **feather** (linen 4) caught in it. |
| Nightgown | White-gold ramps 2–5, simple folds, a little lace at the collar (linen 5 dots). |
| Shawl | White-gold 3–4 with a knitted pattern (ramp 2 dots in rows). |
| Feet and hands | Skin A 4–5. |
| Bird | Carved wood ramps 2–4: **the same bird** as the Thornmother's Keepsake icon. |
| Specks | Single pixels of white-gold 5 and eclipse gold 5 on transparent. |
| Edges | Every outer edge of the gown and hair **one shade brighter** (she's light). |

**Glow** (`_glow.png`): the whole figure **except the eyes and the bird** (her light glows; the bird is real wood, and her eyes stay clear). The specks glow too.

## 7. Animations

File: `elowen.animation.json`. Names start with `animation.elowen.`. Gentle and slow, except one.

| Name | Length | Loop | Priority |
|---|---|---|---|
| `appear` | 3.0 s | Play once | A |
| `idle` | 3.0 s | Loop | A |
| `run_to` | 0.6 s | Loop | A |
| `hug` | 5.0 s | Play once, holds | A |
| `wave` | 2.0 s | Play once | A |
| `fade` | 3.0 s | Play once, holds | A |

Sounds: `crownfall:entity.elowen.laugh` (a small happy laugh), `.chime`.

**`appear`** (once 3.0 s): she **forms out of light**: `root` scale 0 → 1.0 from 0.0 to 1.5, the specks spinning slowly (rotate 180° on Y over 3 s); at 1.5 she opens her eyes (no bone: just the pose: `head` lifts 10°), at 2.2 looks round (`head` 20° left, 20° right), at 2.8 sees her father: `head` stops, a little gasp (`body` up 0.5 px). Sound: chime at 0.0.

**`idle`** (loop 3.0 s): a small child standing still: rocks on her heels (`body` 3° back at 1.0, forward at 2.0), the gown sways 3°, the specks drift (the `specks` bone up 2 px over the loop, snapping back), the bird held at her chest.

**`run_to`** (loop 0.6 s): the one fast animation: she **runs** to her father: legs ±40°, arms out to the sides (60° out, holding the bird), the hair and gown streaming back 20°, `root` bobbing 1 px. Sound: laugh (first loop).

**`hug`** (once 5.0 s, holds): she throws her arms round him (both arms 120° up and 40° in: round his neck, he's kneeling), `head` turned 30° to the side and resting (20° down), up on her toes (`root` up 1 px). At 2.5 her right hand puts the **bird** on his shoulder (the right arm 20° more in). Hold from 3.0.

**`wave`** (once 2.0 s): turns to the **player** (`head` toward them: the code turns it), and waves with her left hand (`left_arm` 150° up, waving ±20° at 0.6, 1.0, 1.4), a big gap-toothed smile (just the pose: `head` tilted 10°). Sound: laugh at 0.6.

**`fade`** (once 3.0 s, holds): she takes her father's hand (the code places Caedmon beside her: `right_arm` 30° out and down), looks up at him (`head` 30° up, turned 20°), and fades (`root` scale 1.0 → 0 from 1.5 to 3.0; the specks spread out: scale 2.0). Hold.

## 8. Done when

- [ ] Bone names exactly as in §5.1 (the code uses `head`, `bird`, `specks`)
- [ ] She reads as a **real child**, not an angel: freckles, a missing tooth, messy hair with a leaf; no wings, halo or crown
- [ ] The bird matches the Thornmother's Keepsake (Spec 30)
- [ ] The glow covers her light but not her eyes or the bird
- [ ] All animations; files named and placed as in §4; concepts saved; art guide §8 checklist ticked

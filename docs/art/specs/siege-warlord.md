# Spec: The Siege Warlord (event boss, any tier)

> Asset #82. The boss of the **siege events**: when the player's kingdom grows, raiders come, and the Siege Warlord leads them. A huge mercenary general with a **war banner on his back**, a **siege hammer** and a **war horn**. He fights at every tier (the code scales him), so he gets **two looks**: a Free Company warlord (T1–T5) and, from T6, the same man **taken by the Hollow Host**.
> Read the Art guide first, the Bandit Lord (Spec 3) and Bandit Captain (Spec 19: the Free Companies' look), and the Hollow Host (Spec 40: the late look).

## 1. What it is

**Captain Varrick Stone-Gate** was the best siege engineer the old realm had: he built the walls of half its towns. When the realm fell, nobody paid him, so he started selling the other half of what he knew: **how to break walls**. Now he leads the Free Companies' sieges against anyone who builds something worth taking. Later, the Hollow Emperor buys him too, and the Host's teal light gets into his armor.

His fight **teaches defence and using your army** (MineColonies guards and Villager Recruits): he stays behind his troops, blows the horn to send waves, and only steps up to the wall himself when the waves are beaten.

**His story (show it in the art):** hanging from his belt is a **builder's plumb line** (a brass weight on a string), the tool he used to build straight walls. He still uses it to find the weak spot in yours. When he's beaten he drops it and says: *"Good wall. Who taught you to build like that?"*

- **Tier:** any (scales). **Where:** at the player's kingdom, during siege events.
- **Size in game:** about **3 blocks** tall (48 px), very broad. Hitbox 1.6 × 2.9.
- **Textures and gear (one model):**

| Look | Texture | Shown gear bones |
|---|---|---|
| **Free Company** (T1–T5) | `siege_warlord.png` | `war_banner`, `hammer`, `horn`, `plumb_line` |
| **Hollow-bought** (T6+) | `siege_warlord_hollow.png` + `siege_warlord_hollow_glow.png` | the same, plus `hollow_crest` |

## 2. Design

**Silhouette words:** huge, square, a walking fortress. From 30 blocks: **a giant broad man with a tall banner rising from his back and a huge hammer on his shoulder**.

| Part | Look |
|---|---|
| Head | A **square open helm** (a bascinet with a raised visor), a broad scarred face, a short beard in **two braids**, a heavy jaw, clever narrow eyes. |
| Body | Heavy **mismatched plate** (pieces from different armies, painted in Free Company red and mustard stripes), a **leather apron** like a mason's, a thick belt with tools (a chisel, a mallet, the **plumb line**). |
| Back | A **war banner** on a tall pole strapped to his back: Free Company red with a **broken wall** emblem (a wall with a gap). |
| Arms | Huge pauldrons, a big **war horn** (a curved ox horn bound in brass) hanging at his side. |
| Weapon | A **siege hammer**: a long haft with a big square head like a ram (iron-bound oak), a spike on the back. |
| Hollow-bought look | The same, but the plate turned **hollow steel**, the red faded to **emperor purple**, the banner showing the **Hollow Crown**, a **teal light** in his eyes and the armor's gaps, and a small **crown-shaped crest** on his helm (`hollow_crest`). |

**Colours:** Free Company: bandit red, goblin cloth (mustard), squire steel, leather, skin B. Hollow: hollow steel, emperor purple, dull gold, crypt teal (glow).

## 3. Concept prompt

> Character concept art of a huge mercenary siege general, front and back views, two versions side by side. First: a giant broad man in heavy mismatched plate armor painted with red and mustard stripes, a square open bascinet helm with the visor raised, a broad scarred face with a short beard in two braids and clever narrow eyes, a mason's leather apron, a belt with a chisel, a mallet and a brass plumb line on a string, huge shoulder plates, a curved ox-horn war horn bound in brass at his side, a tall red war banner with a broken-wall emblem on a pole strapped to his back, and a long siege hammer with a big square iron-bound ram head over his shoulder. Second: the same man taken by an undead emperor: the armor black-violet, the red faded to purple, the banner showing a crown with an empty hole, cold teal light in his eyes and the armor's gaps, a small crown-shaped crest on his helm. Tough, clever, a professional. Bright storybook fantasy colours, blocky shapes that could be built from cubes, plain light background. No skulls, no horns on the helmet, no dragons, no text.

Save picks in `art/concepts/siege_warlord/`.

## 4. Files to make

| File | Folder |
|---|---|
| `siege_warlord.bbmodel` | `art/blockbench/` |
| `siege_warlord.geo.json` | `assets/geo/` |
| `siege_warlord.animation.json` | `assets/animations/` |
| `siege_warlord.png`, `siege_warlord_hollow.png`, `siege_warlord_hollow_glow.png` (128×128, same layout) | `assets/textures/entity/` |

## 5. Model

Pixels, Y up, Z negative = front.

### 5.1 Bone hierarchy

```
root                       pivot 0, 0, 0
├── right_thigh            pivot R4, 20, 0
│   └── right_shin         pivot R4, 10, -0.5
├── left_thigh             pivot L4, 20, 0
│   └── left_shin          pivot L4, 10, -0.5
└── body                   pivot 0, 20, 0
    ├── apron              pivot 0, 20, -4
    ├── plumb_line         pivot L6, 20, -3    (swings)
    ├── war_banner         pivot 0, 34, 5      (the pole and flag; the flag sways)
    │   └── flag           pivot 0, 50, 5
    ├── horn               pivot R8, 22, 0
    ├── head               pivot 0, 36, 0      (the code turns this)
    │   └── hollow_crest   pivot 0, 45, 0
    ├── right_upper_arm    pivot R9, 34, 0
    │   └── right_forearm  pivot R10, 26, 0
    │       └── hammer     pivot R10, 18, -1
    └── left_upper_arm     pivot L9, 34, 0
        └── left_forearm   pivot L10, 26, 0
```

### 5.2 Cubes

| Bone | Cube | Size (W×H×D) | From → To | Inflate | Notes |
|---|---|---|---|---|---|
| thighs | thigh | 6×10×6 | R1..R7 / L1..L7, 10..20, −3..3 | 0 | |
| shins | greave | 6×10×6 | R1..R7 / L1..L7, 0..10, −3.5..2.5 | 0.25 | Big boots |
| body | torso | 16×16×9 | −8..8, 20..36, −4.5..4.5 | 0 | Broad, mismatched plates |
| body | belt | 17×3×10 | −8.5..8.5, 19..22, −5..5 | 0 | Tools painted, plus a chisel cube 1×3×1 |
| apron | apron | 12×10×1 | −6..6, 10..20, −5.5..−4.5 | 0 | Mason's leather |
| plumb_line | string | 0×5×0 | L6, 15..20, −3 | 0 | A thin plane |
| plumb_line | weight | 1×2×1 | L5.5..L6.5, 13..15, −3.5..−2.5 | 0 | Brass |
| war_banner | pole | 1×30×1 | −0.5..0.5, 24..54, 5..6 | 0 | Strapped to his back |
| flag | flag | 10×12×0 | −10..0, 40..52, 5.5..5.5 | 0 | Hangs to his left from the top, a swallow-tail end |
| horn | horn | 3×3×7 | R8..R11, 20..23, −3..4 | 0 | Curved: rotated 22.5° |
| head | head | 9×9×9 | −4.5..4.5, 36..45, −4.5..4.5 | 0 | |
| head | helm | 10×6×10 | −5..5, 40..46, −5..5 | 0.25 | Open bascinet; the raised visor 6×2×2 on top at the front |
| hollow_crest | crest | 5×2×1 | −2.5..2.5, 46..48, −1..0 | 0 | 3 small crown points |
| arms | pauldron | 7×5×8 | R7..R14 / L7..L14, 31..36, −4..4 | 0.25 | Huge |
| arms | arm | 5×8×5 | R8..R13 / L8..L13, 26..34, −2.5..2.5 | 0 | |
| forearms | forearm | 5×8×5 | R8..R13 / L8..L13, 18..26, −2.5..2.5 | 0.25 | Gauntlets |
| hammer | haft | 2×34×2 | R9.5..R11.5, 4..38, −2..0 | 0 | **Over his shoulder at rest** (the bone rotated 60° back) |
| hammer | head | 7×7×10 | R7..R14, 36..43, −6..4 | 0 | Iron-bound oak ram head, a spike on the back (2×2×3) |

**About 25 cubes** (budget 80).

**Rest pose:** standing wide, the hammer resting on his right shoulder, the left hand resting on his belt by the **plumb line** (`left_upper_arm` 20° forward, 20° in).

## 6. Texture (128×128)

| Part | Free Company | Hollow-bought |
|---|---|---|
| Face | Skin B, scars, a braided beard (leather 3), clever eyes. | Greyer skin (skin B 2–3), the eyes **teal** (crypt teal 4–5, glow). |
| Plate | **Mismatched**: squire steel and Knightsteel pieces, painted with **red and mustard stripes** (bandit red, goblin cloth), dented. | Hollow steel, the stripes faded to **emperor purple** and dull gold, teal light in the gaps. |
| Apron and belt | Leather, the tools: a chisel, a mallet, the **plumb line** (brass). | The same: he kept his tools. |
| Banner | Bandit red, a **broken wall** (linen 4 bricks with a gap). | Emperor purple, the **Hollow Crown** (dull gold). |
| Horn | Ox horn (linen 3–4 to leather 2 at the tip), brass bands. | The same. |
| Hammer | Carved wood (dark) haft, iron bands (squire steel 2–3) on the head. | The same, teal light in the cracks. |

**Glow** (hollow texture only): the eyes and the teal in the gaps.

## 7. Animations

File: `siege_warlord.animation.json`. Names start with `animation.siege_warlord.`. Hit times exact. **Wind-ups at least 0.7 s.**

| Name | Length | Loop | Hit times | Punish window | Priority |
|---|---|---|---|---|---|
| `idle` | 3.0 s | Loop | — | — | A |
| `walk` | 1.4 s | Loop | — | — | A |
| `blow_horn` | 2.4 s | Play once | 1.00 (the code sends a wave) | 1.10–2.30 | A |
| `ram_swing` | 1.8 s | Play once | 1.00 | 1.10–1.70 | A |
| `wall_breaker` | 2.4 s | Play once | 1.40 (breaks blocks in front: the code) | 1.50–2.30 | A |
| `shoulder_charge` | 1.6 s | Play once | 0.90 | 1.00–1.50 | A |
| `death` | 5.0 s | Hold on last frame | — | — | A |
| `measure_the_wall` | 3.0 s | Play once | — | 0.00–3.00 (open) | B |
| `rally` | 2.0 s | Play once | 1.00 (buffs his troops) | 1.10–1.90 | B |

Sounds: `crownfall:entity.siege_warlord.horn`, `.swing`, `.crash`, `.laugh`, `.order` (a shouted order).

**`idle`** (loop 3.0 s): watching the walls: weight shifts, the hammer bounces on his shoulder at 1.5, the flag sways ±8°, the plumb line swings ±10°.

**`walk`** (loop 1.4 s): a heavy confident march: legs ±22°, the hammer on the shoulder, the banner pole swaying ±4°, the flag 0.2 s late.

**`blow_horn`** (once 2.4 s, at 1.00): lifts the horn to his mouth with the right hand (the hammer leaned on the shoulder; `right_upper_arm` 100° forward and up, the `horn` bone moved to the hand by 0.8), `head` 15° up, **1.00–2.0** blows (`body` swells: scale 1.03), lowers it by 2.4. Sound: horn at 1.0.

**`ram_swing`** (once 1.8 s, hit 1.00): the hammer swung off the shoulder high (both hands, 160° up) at 0.7, **1.00** brought down in front like a ram; stuck 1.10–1.70.

**`wall_breaker`** (once 2.4 s, hit 1.40): a huge horizontal **ram blow**: the hammer held level at his right side, drawn back (`body` 40° right) at 1.0, **1.40** driven straight forward (both arms 90° forward, a step); the code breaks blocks. Open 1.50–2.30.

**`shoulder_charge`** (once 1.6 s, hit 0.90): crouches, then charges shoulder-first (`body` 30° forward, the left pauldron forward), 3 fast steps; the code moves him.

**`measure_the_wall`** (once 3.0 s, open the whole time): he lowers the hammer, takes the **plumb line** from his belt and holds it up at arm's length (`left_upper_arm` 90° forward), one eye shut (`head` tilted 10°), squinting at the player's wall; the weight swings and settles. He nods at 2.4. Sound: laugh at 2.4.

**`rally`** (once 2.0 s, at 1.00): raises the hammer high in one hand (right arm 170° up), `head` back, shouting. Sound: order at 0.9.

**`death`** (hold, 5.0 s): drops to one knee (`root` down 6 px) leaning on the hammer, looks up at the player's wall (`head` 20° up), takes out the **plumb line** and lets it hang from his fingers (left arm 70° forward) at 2.5, then **drops it** at 3.5 (the `plumb_line` bone falls to the ground). Hold. The code plays the last line at 3.0.

## 8. Done when

- [ ] Bone names exactly as in §5.1 (the code toggles `war_banner`, `hammer`, `horn`, `plumb_line`, `hollow_crest`)
- [ ] Two looks on one layout; the Hollow-bought one is clearly the same man
- [ ] The plumb line visible on his belt from 10 blocks
- [ ] Wind-ups at least 0.7 s; hit times exact
- [ ] All A, then B animations; files named and placed as in §4; concepts saved; art guide §8 checklist ticked

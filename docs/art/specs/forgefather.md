# Spec: Forgefather (T4 story boss, the second Pentarch)

> Asset #42. The **Pentarch of Fire**: a giant dwarven war-golem of bronze and basalt with a furnace for a heart, and inside it, welded in, the old smith who forged the Crown. The biggest model so far after the Thornmother. Do it after the Ember Salamander and the Automaton (Specs 44–45): you'll know the Emberforge colours by then.
> Read the Art guide first, and look at your Thornmother (Spec 18): same scale of job, same 256×256 texture. **Glow textures are allowed** (T4), and this boss is mostly about its glow.

## 1. What it is

**Brannoc Deepforge** was the greatest smith of the dwarves. He forged the **Crown of Dawn** itself. When it shattered he blamed himself, took the **Shard of Fire** and did the most dwarven thing imaginable: he **welded himself into his own war-golem** so that he could guard his mistake forever. Now he is **Forgefather**: a walking forge, mad with heat and guilt, deep in the Emberforge Highlands.

His fight **teaches reading the arena**: his hammer slams send **lava along channels** in the floor, so the player must keep moving to safe ground. In phase 2 he **overheats**: plates open, vents blaze, and he gets faster and wilder.

**His story (show it in the art):** in the middle of his chest, behind a **bronze grille**, you can see a small, old **dwarf's face and white beard**, eyes closed, lit by the furnace. That's Brannoc. When he dies, the grille opens and his hand reaches out with his Keepsake: **a tiny unfinished ring sized for a child** (Elowen's). His last line: *"I made it too well. That was always my problem."*

- **Tier:** T4 story boss. **Where:** the Great Forge (Spec 43), the heart of the Emberforge Highlands.
- **Size in game:** about **5 blocks** tall (80 px). Hitbox 3.0 × 4.8.
- **Two phases:** phase 1 (100 % to 50 %) **forging**: hammer and anvil-fist; phase 2 (50 % to 0 %) **overheated**: the chest plates and back vents open, faster, the hammer glows.
- **Textures:** `forgefather.png` (256×256), `forgefather_glow.png` (phase 1 glow), `forgefather_overheat_glow.png` (phase 2 glow: the code swaps them).

## 2. Design

**Silhouette words:** massive, short-legged, top-heavy, a walking forge. From 40 blocks you must see: **the chimney on his back puffing smoke, the huge hammer, and the glowing grille in his chest**.

| Part | Look |
|---|---|
| Body | A huge barrel chest of **dwarven bronze** plates riveted over **basalt**, like a forge building on legs. In the middle of the chest a **round grille** (bronze bars) with the furnace glowing behind it, and Brannoc's face in the glow. |
| Head | Small for the body, set low and forward: a **dwarven helm-furnace**: a bronze dome with a **visor slit** blazing ember orange, and a huge **beard of bronze chains and iron bars** hanging from it to the chest (dwarves: always the beard). |
| Back | A tall **chimney stack** between the shoulders, smoke rising, and **vents** (louvres) down the back that open in phase 2. |
| Right arm | Long and heavy, holds **the hammer**: a basalt haft as long as he is tall and a giant bronze head with **hammer marks** and a dwarven **clan knot** engraved (no runes). |
| Left arm | The forearm ends in an **anvil**: a real anvil fused on as a fist and a shield. |
| Legs | Short and thick, **knees** (thighs and shins), big flat bronze feet like forge bases. |
| Details | Rivets everywhere, cooling cracks with ember glow, chains, a leather smith's apron (scorched) hanging from the waist in front. |

### New ramps (the Emberforge colours)

| Ramp | 1 darkest | 2 shadow | 3 base | 4 light | 5 highlight |
|---|---|---|---|---|---|
| Dwarven bronze | `#4A2E14` | `#6E4620` | `#96642E` | `#BC8840` | `#DCB064` |
| Basalt | `#1E1C1E` | `#2E2B2E` | `#403C40` | `#565156` | `#6E686C` |
| Ember (glow and lava) | `#7A2A08` | `#B4440E` | `#E8661A` | `#FF7A1A` | `#FFC070` |
| Dwarf skin (Brannoc) | `#6A4430` | `#8E5E42` | `#B47E5A` | `#D29E78` | `#E8C09C` |

Brannoc's beard: linen ramps 4–5 (white).

## 3. Concept prompt

> Character concept art of a giant dwarven war-golem boss, full body front, side and back views: a massive top-heavy walking forge made of riveted bronze plates over dark basalt, short thick legs with big flat feet, a small low domed bronze helm with a blazing orange visor slit and a huge beard made of bronze chains and iron bars, a tall chimney stack on its back puffing smoke, louvred vents down its back, a round bronze grille in the centre of its chest with a furnace glowing behind it and the small face of an old white-bearded dwarf visible inside with eyes closed, a scorched leather smith's apron, the right hand holding an enormous bronze forge hammer on a long dark stone haft, the left forearm ending in a real anvil used as a fist and shield, glowing orange cooling cracks. Powerful, tragic, warm firelight. Bright storybook fantasy colours, blocky low-poly shapes that could be built from cubes, plain light background. No horns, no skulls, no dragons, no runes, no text.

> (Tripo3D) Blocky cube-based giant dwarven forge golem about 80 units tall: short thick legs 12x24x12 with knees, barrel torso 32x28x20 with a round grille in the chest, small domed helm 14x12x14 low and forward with a visor slit, a beard of chains, a chimney 6x16x6 on the back, long heavy arms, a huge hammer in the right hand, an anvil as the left fist, T-pose, plain colours, no horns, no dragons.

Save picks in `art/concepts/forgefather/`.

## 4. Files to make

| File | Folder |
|---|---|
| `forgefather.bbmodel` | `art/blockbench/` |
| `forgefather.geo.json` | `assets/geo/` |
| `forgefather.animation.json` | `assets/animations/` |
| `forgefather.png`, `forgefather_glow.png`, `forgefather_overheat_glow.png` (256×256, same layout) | `assets/textures/entity/` |

## 5. Model

Pixels, Y up, Z negative = front, R/L = his right and left.

### 5.1 Bone hierarchy

```
root                          pivot 0, 0, 0
├── right_thigh               pivot R9, 24, 0
│   └── right_shin            pivot R9, 12, -1
├── left_thigh                pivot L9, 24, 0
│   └── left_shin             pivot L9, 12, -1
└── body                      pivot 0, 24, 0
    ├── apron                 pivot 0, 26, -10.5   (swings)
    ├── grille                pivot R6, 40, -11    (the chest grille door: hinged on his right side; opens at death)
    ├── brannoc               pivot 0, 38, -8      (the dwarf inside: face, beard, one hand)
    │   └── brannoc_hand      pivot L3, 34, -8
    │       └── ring          pivot L3, 33, -10    (hidden until death)
    ├── chest_plate_r         pivot R10, 48, -10   (phase 2: swings open)
    ├── chest_plate_l         pivot L10, 48, -10
    ├── vents                 pivot 0, 44, 10      (phase 2: louvres open)
    ├── chimney               pivot 0, 52, 6
    ├── head                  pivot 0, 50, -8      (the code turns this a little)
    │   └── beard             pivot 0, 50, -14
    ├── right_upper_arm       pivot R20, 48, 0
    │   └── right_forearm     pivot R22, 32, 0     (elbow)
    │       └── hammer        pivot R22, 14, -1    (grip)
    └── left_upper_arm        pivot L20, 48, 0
        └── left_forearm      pivot L22, 32, 0
            └── anvil         pivot L22, 16, 0
```

### 5.2 Cubes

| Bone | Cube | Size (W×H×D) | From → To | Inflate | Notes |
|---|---|---|---|---|---|
| right_thigh | thigh | 12×12×12 | R3..R15, 12..24, −6..6 | 0 | Basalt with bronze plates |
| right_shin | shin | 12×12×12 | R3..R15, 0..12, −7..5 | 0 | Bronze greave, knee cop painted |
| right_shin | foot | 14×4×18 | R2..R16, 0..4, −12..6 | 0 | Big flat forge-base foot |
| left_thigh / left_shin | (same 3 cubes) | mirrored | L3..L15 | | Mirror UV |
| body | waist | 26×6×18 | −13..13, 24..30, −9..9 | 0 | Basalt belt with a bronze buckle |
| body | torso | 32×22×20 | −16..16, 30..52, −10..10 | 0 | The barrel chest |
| body | collar | 26×4×18 | −13..13, 52..56, −9..9 | 0 | Bronze ring the head sits in |
| apron | apron | 16×14×1 | −8..8, 12..26, −10.5..−9.5 | 0 | Scorched leather, frayed bottom |
| grille | grille | 12×12×1 | −6..6, 34..46, −11..−10 | 0 | Bronze bars: paint the gaps transparent so the furnace shows |
| brannoc | face | 6×6×2 | −3..3, 38..44, −9..−7 | 0 | Brannoc's face, eyes closed, inside the furnace |
| brannoc | beard | 6×5×1 | −3..3, 34..39, −9.5..−8.5 | 0 | White beard |
| brannoc | furnace | 12×12×2 | −6..6, 34..46, −8..−6 | 0 | The glow behind him (glow texture) |
| brannoc_hand | hand | 2×2×3 | L2..L4, 33..35, −9..−6 | 0 | Hidden until death |
| ring | ring | 1×1×1 | L2.5..L3.5, 32.5..33.5, −10.5..−9.5 | 0 | The unfinished ring: brass, a gap painted |
| chest_plate_r | plate | 10×12×2 | R0.5..R10.5, 36..48, −12..−10 | 0 | Bronze plate over the right chest |
| chest_plate_l | plate | 10×12×2 | L0.5..L10.5, 36..48, −12..−10 | 0 | Over the left chest (the grille is between them) |
| vents | louvres | 20×12×2 | −10..10, 32..44, 10..12 | 0 | Back vents (closed: paint slats; the code swaps the glow) |
| chimney | stack | 6×16×6 | −3..3, 52..68, 4..10 | 0 | Bronze bands, soot at the top |
| chimney | cap | 8×2×8 | −4..4, 68..70, 3..11 | 0 | |
| head | helm | 14×12×14 | −7..7, 50..62, −15..−1 | 0 | Domed: paint the top corners as a curve; visor slit glowing |
| head | dome | 10×3×10 | −5..5, 62..65, −13..−3 | 0 | |
| beard | beard | 12×14×3 | −6..6, 38..52, −17..−14 | 0 | Bronze chains and iron bars hanging |
| right_upper_arm | shoulder | 14×10×14 | R13..R27, 42..52, −7..7 | 0.5 | Huge bronze pauldron |
| right_upper_arm | arm | 10×14×10 | R17..R27, 32..46, −5..5 | 0 | |
| right_forearm | forearm | 12×18×12 | R16..R28, 14..32, −6..6 | 0 | Gauntlet, the hand at the bottom |
| hammer | haft | 4×44×4 | R20..R24, −2..42, −3..1 | 0 | Basalt, bronze bands. **Rest pose: held upright**, head up |
| hammer | head | 20×14×16 | R12..R32, 42..56, −9..7 | 0 | Bronze, the clan knot engraved on the faces |
| left_upper_arm / left_forearm | (same 3 cubes) | mirrored | L13..L28 | | Mirror UV |
| anvil | anvil | 14×12×24 | L15..L29, 4..16, −16..8 | 0 | Points forward like a fist; the horn at the front painted |
| anvil | anvil_base | 10×4×12 | L17..L27, 16..20, −8..4 | 0 | Where it's fused to the wrist |

That's **about 34 cubes** (budget 200). Add up to ~80 detail cubes: rivets (1×1×1, lots), chains on the waist, a second band on the chimney, pipes from the back to the arms, tongs on the belt, bigger knee cops. Keep them inside the bones above.

**Rest pose:** standing, legs apart, the hammer upright in the right hand beside him (head at shoulder height), the anvil-fist hanging forward. The chimney cap (y 70) is the highest point except the hammer head (y 56) when raised.

## 6. Texture (`forgefather.png`, 256×256)

| Part | Paint |
|---|---|
| Bronze plates | Dwarven bronze ramps 2–5, **rivets** (1-px ramp-5 dot with ramp-1 below) along every edge, **hammer marks** (small ramp-4 dents), a few **cooling cracks** (1-px ember ramp 3 lines with ramp 1 edges). |
| Basalt | Basalt ramps 1–4 in rough blocks, ember cracks between some blocks. |
| Helm | Bronze dome, the **visor slit** 10×2 in ember ramp 4–5 (glow), soot (basalt 2) above it. |
| Beard | Chains (bronze 3–4 links in a pattern of 2×3 rings) and iron bars (squire steel 2–4), longer in the middle. |
| Grille and Brannoc | Bronze bars, the gaps showing the **furnace** (ember 3–5). Brannoc's face: dwarf skin with a big nose, **eyes closed**, heavy brows, the white beard; lit from below (the lightest pixels at the bottom of his face). |
| Chimney | Bronze with soot, the top ramp 1 black-ish (basalt 1), a glowing rim (ember 3). |
| Vents | Slats (bronze 2 and 4 stripes) with ember showing between them. |
| Apron | Leather ramps 1–3 with scorched holes painted as dark spots (basalt 1) with an ember-2 ring round each. |
| Hammer | Haft basalt with bronze bands; the head bronze, the **clan knot** (a square interlaced knot, 8×8, bronze ramp 2 lines) on both big faces, the striking faces worn bright (ramp 5). |
| Anvil | Dark iron (basalt 2–4) with a bright worn top face (squire steel 4–5), the horn, a bronze band where it joins the wrist. |
| Ring | Brass ramp 4–5, 1 px. |

### Glow textures (same layout)

| File | What glows (ember ramps 3–5) | About |
|---|---|---|
| `forgefather_glow.png` (phase 1) | The visor slit, the furnace behind the grille (Brannoc's face **not** glowing, only the fire around him), the cooling cracks, the chimney rim | 150–250 px |
| `forgefather_overheat_glow.png` (phase 2) | Everything in phase 1 **plus**: the vents' gaps, the **inside of the open chest plates** (paint the plates' inner faces as glowing metal), the hammer head's striking faces and the clan knot, more cracks on the arms and legs | 400–600 px |

## 7. Animations

File: `forgefather.animation.json`. Names start with `animation.forgefather.`. Hit times are exact: the code sends lava, shockwaves and damage at those times. **Every attack has a clear wind-up of at least 0.6 s** (he's huge: the player must see it coming).

| Name | Length | Loop | Hit times | Punish window | Phase | Priority |
|---|---|---|---|---|---|---|
| `idle` | 3.0 s | Loop | — | — | 1 | A |
| `walk` | 2.0 s | Loop | — | — | 1 and 2 | A |
| `hammer_slam` | 2.2 s | Play once | 1.20 (lava runs along the channels) | 1.30–2.10 | 1 and 2 | A |
| `anvil_punch` | 1.6 s | Play once | 0.90 | 1.00–1.50 | 1 and 2 | A |
| `hammer_sweep` | 2.0 s | Play once | 1.10 | 1.20–1.90 | 1 and 2 | A |
| `death` | 9.0 s | Hold on last frame | — | — | 2 | A |
| `phase_transition` | 4.0 s | Play once | — (can't be hurt) | — | 1 → 2 | B |
| `idle_overheat` | 1.5 s | Loop | — | — | 2 | B |
| `forge_quake` | 3.0 s | Play once | 1.40, 1.90, 2.40 (three slams) | 2.50–3.00 | 2 | B |
| `bellows_vent` | 2.4 s | Play once | 1.20 (fire blast from the back vents and chimney) | 1.40–2.30 | 2 | B |

Sounds: `crownfall:entity.forgefather.clank` (steps), `.bellows`, `.slam`, `.hiss` (steam), `.roar` (a furnace roar), `.anvil` (a ringing anvil), `.cool` (a long cooling hiss), `.last_words`.

**`idle`** (loop 3.0 s): breathing like a bellows: `body` up 0.5 px and the chest plates out 0.5° at 1.5; the `chimney` puffs (the code adds smoke; nudge the cap up 0.5 px at 0.5 and 2.0). The `head` turns 10° to one side at 1.0, back at 2.5. The hammer rests upright. Sound: bellows at 1.5.

**`walk`** (loop 2.0 s): slow, heavy, **the ground should feel it**: thighs ±18°, shins bending 15° on the lifted leg, `body` swaying ±4° side to side (weight from foot to foot), `root` down 1 px at each footfall (0.5 and 1.5), the apron and beard swinging ±5° 0.1 s late. The hammer carried on the shoulder (`right_upper_arm` 30° up, `right_forearm` 100° up, the hammer 20° back). Sound: clank at 0.5 and 1.5.

**`hammer_slam`** (once 2.2 s, hit 1.20)

| Time | Pose |
|---|---|
| 0.0 | Idle. |
| 0.40 | Takes the hammer in both hands: `left_upper_arm` 40° in, the anvil next to the haft. |
| 0.90 | **Wind-up:** both arms raised high behind his head (`right_upper_arm` 170° up, `right_forearm` 30° back), the hammer head behind him, `body` 15° back, `head` 10° up. Hold to 1.00. Sound: bellows at 0.6. |
| 1.20 | **Slam (linear from 1.00):** arms 60° forward, the hammer head **on the ground** in front of him (y 0 at about z −40), `body` 25° forward, `root` down 2 px, knees bent 15°. Sound: slam. |
| 1.30–2.10 | Stuck: the hammer stays on the ground, he pulls at it (a 2° shake at 1.6). **Punish window.** |
| 2.2 | Back to idle. |

**`anvil_punch`** (once 1.6 s, hit 0.90): `left_upper_arm` pulled back 50° at 0.50, `body` twisted 25° left (wind-up, hold 0.5–0.65); a straight punch forward (`left_upper_arm` 80° forward, `left_forearm` straight) at 0.90, `body` twisted 20° right, the left leg steps 20° forward. Sound: anvil at 0.9. Back by 1.6.

**`hammer_sweep`** (once 2.0 s, hit 1.10): a wide flat swing around his front. 0.70: the hammer held out to his right and back (`right_upper_arm` 90° out, 40° back), `body` twisted 40° right. 1.10: swept round to his left (`right_upper_arm` 90° out to the front-left, `body` twisted 40° left), the hammer head at knee height. 1.20–1.90: carried round by the weight, he stumbles a step (punish). Back by 2.0.

**`phase_transition`** (once 4.0 s, he can't be hurt): **he overheats.**

| Time | Pose |
|---|---|
| 0.0 | Staggered: `body` 10° back, the hammer dropped head-down beside him. |
| 0.80 | Bends forward, hands on his knees (`body` 30° forward, arms 40° forward and down), `head` 20° down. The chest **trembles** (±1°). Sound: hiss. |
| 2.00 | **Bursts open:** `body` straightens and arches back 15°, both `chest_plate_*` swing **open 80°** outward like doors (hinged on their outer edges), the `vents` slats open (rotate the louvres 60° on X), the head thrown back 20°. The code swaps to the overheat glow. Sound: roar at 2.0. |
| 3.00 | Picks up the hammer (`right_upper_arm` 60° forward, down to it, then up). |
| 4.0 | `idle_overheat` pose. |

**`idle_overheat`** (loop 1.5 s): **restless and fast**: like `idle` at double speed, plates open, a constant 1° tremble on the `body`, the hammer held ready in both hands (diagonal across the body), the head jerking 10° side to side at 0.3 and 0.9.

**`forge_quake`** (once 3.0 s, hits 1.40, 1.90, 2.40): three overhead slams in a row, each one **stepping forward**, each faster. Use `hammer_slam`'s pose for each (wind-up 1.00, 1.60, 2.10; slams at the hit times). After the third, he's stuck (2.50–3.00 punish).

**`bellows_vent`** (once 2.4 s, hit 1.20): he **turns his back** to the player and blasts fire from the vents and chimney. 0.60: `body` 120° turned (the root turns 120° on Y), `body` 20° forward (vents pointing at the player), arms braced on his knees. 1.20: a jolt back 5° (the blast). Hold 1.2–1.4. Turns back by 2.4. (The player can hit his back during 1.40–2.30.)

**`death`** (hold, 9.0 s): **he cools down, and Brannoc says goodbye.** The code shows `brannoc_hand` and `ring` at 6.0, fades the glow over 0.0–4.0 and plays the last line at 7.2.

| Time | Pose |
|---|---|
| 0.0 | `idle_overheat` pose. The hammer falls (the hammer bone rotated 90° to lie on the ground at 0.8). |
| 1.50 | Sinks to one knee: right thigh 80° forward, right shin 100° back, left leg kneeling (thigh 10° forward, shin 90° back), `root` down 10 px. Sound: cool (long). |
| 3.00 | Both hands on the ground in front (arms 70° forward, 30° down), `body` 35° forward, `head` hanging 30°. The chest plates close slowly (back to 0° by 4.0). |
| 4.50 | Still. Only the chimney's last smoke. |
| 5.20 | **The grille opens:** `grille` swings 100° open on its hinge (to his right). |
| 6.00 | **Brannoc's hand reaches out** through the opening: the code shows `brannoc_hand` and `ring`; animate `brannoc_hand` moving 4 px forward (out of the chest) and turning palm up, the ring on it. |
| 7.20 | Brannoc's **eyes open**: there's no bone for this. Paint a second version of his face's front (6×6) with the **eyes open** of `forgefather.png`; the code swaps it in. **Delivered:** the 6×6 patch is at x 248–253, y 248–253; the closed face front it replaces is at x 106–111, y 44–49. The last line plays. |
| 9.0 | Hold. The code drops the Shard of Fire and the ring (his Keepsake). |

## 8. Done when

- [ ] Bone names exactly as in §5.1 (the code uses `grille`, `brannoc`, `brannoc_hand`, `ring`, `chest_plate_r`, `chest_plate_l`, `vents`, `chimney`, `head`, `hammer`, `anvil`)
- [ ] The silhouette: the chimney, the hammer and the glowing grille readable from 40 blocks
- [ ] Brannoc's face visible behind the grille, eyes closed (and the eyes-open patch delivered)
- [ ] Two glow textures; phase 2 clearly hotter
- [ ] Every attack's wind-up at least 0.6 s; hit times exact; punish windows as listed
- [ ] All A, then B animations; files named and placed as in §4; concepts saved; art guide §8 checklist ticked

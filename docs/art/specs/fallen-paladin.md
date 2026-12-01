# Spec: The Fallen Paladin (T2 story boss)

> Asset #8. The second story boss, and the first **T2** asset: polished steel and heraldic blue instead of rust and leather. Do it after the Bandit Lord: it uses the same body plan (knees, a weapon bone, a shield bone) so most of what you built there carries over.
> Read `../art-guide.md` first. Inflate steps, key poses and the 20 fps grid rules all apply.

## 1. What it is

**The Fallen Paladin** is the last knight of a holy order, waiting in a **ruined cathedral** (Act II). Beating him earns the *Knight's Seal* and opens T2's big doors (the Twilight Forest and the Verdant Reach). His fight **teaches blocking and parrying**: his sword attacks are fast and hard to dodge, but every one can be blocked with a shield, and each has a clear **glint pose** just before the hit so the player learns to time a parry.

**His story (show it in the art, never in text):** he was the proudest knight of the **Church of the Sun**. When the Crown shattered, a curse came with it, and he stayed in his cathedral to hold it in so it wouldn't spread to the town below. It ate him slowly: his shining armor is **tarnished black** where the curse spreads from a **cracked sun** on his chest. He's not evil. He's been fighting the curse alone for twenty years and he's losing. When he dies the curse lifts, the steel shines again, he opens his visor, and he **knights the player** with his last strength.

- **Tier:** T2 story boss. **Where:** the Ruined Cathedral nave (Overworld).
- **Size in game:** about **1.4× a player**, **2.75 blocks tall** to the top of the crest (44 px), hitbox 1.0 × 2.6 blocks.
- **Two phases:** phase 1 (100 % to 50 %): sword and kite shield, mostly blockable sword work and one holy beam spell. Phase 2 (50 % to 0 %): the curse flares, he adds an unblockable **judgment leap** and casts beams more often. He keeps the shield in both phases (he's a shield fighter: that's the lesson).
- **Textures:** **two** with the same layout: `fallen_paladin.png` (cursed, used for the whole fight) and `fallen_paladin_cleansed.png` (the curse gone; the code swaps to it during the death scene). Both **128×128**.

## 2. Design

**Silhouette words:** tall, upright, noble, a knight-saint gone dark. From 20 blocks you must see: **the sunburst crest on the great helm, the long kite shield and the torn cape**.

| Part | Look |
|---|---|
| Great helm | A closed **flat-topped great helm** with a **horizontal eye slit** and a cross of breathing holes below it. The **visor** (front plate) is its own bone: it swings up in the death scene. On top, a **sunburst crest**: a fan of brass rays. Cursed: two rays snapped off. |
| Face (under the visor) | An old, noble face: short white beard, a calm worn-out look. Seen only when the visor lifts in the death scene, so paint it with care. |
| Torso | **Polished plate breastplate** (Knightsteel) over a heraldic-blue arming coat. In the centre a **brass sun emblem, cracked**: the curse spreads out from the crack as black-green tarnish veins across the steel. |
| Pauldrons | Big rounded plate pauldrons, both matching (he's a proper knight, unlike the Bandit Lord). A thin brass trim line on the edges. |
| Tabard | **Heraldic blue** front tabard with a pale **sun** on it. Its bottom third is faded and ash-stained by the curse. |
| Cape | A long **blue cape** hanging from the shoulders to the back of the knees, **torn into three tails** at the bottom. Inside lining linen. |
| Arms | Plate vambraces, mail at the elbows, plate gauntlets. |
| Legs | Plate cuisses (thighs), round knee plates, plate greaves, steel sabatons. |
| The sword | **A knight's longsword** with a straight cross guard with sun-disc ends, blue leather grip, brass sun pommel. Cursed: the blade is tarnished near the guard, bright at the tip. |
| The kite shield | A **tall kite shield** (pointed at the bottom), heraldic blue field, a big **brass sun** in the centre, a steel rim. Cursed: the sun is half eaten by black tarnish. |

**Colours** (ramps below and art guide §3.2): Knightsteel, heraldic blue, brass, linen (cape lining, beard), skin A, hair white (use the hair grey ramp's 3–5 only), and **cursed tarnish** for the curse. No gold (T5), no glow texture (T4+). The "holy beams" are particles the coder adds; you don't model them.

### New ramps (add them to the art guide's §3.2 list)

| Ramp | 1 darkest | 2 shadow | 3 base | 4 light | 5 highlight |
|---|---|---|---|---|---|
| Knightsteel (T2) | `#4C525C` | `#7A818C` | `#A3AAB5` | `#C9CED6` | `#EEF1F5` |
| Heraldic blue (T2) | `#142A52` | `#1F3F7A` | `#2F5DA8` | `#4A7CC4` | `#7AA3DA` |
| Cursed tarnish | `#1B1D1A` | `#2A2E28` | `#3E443A` | `#58604F` | `#757E69` |

**Knightsteel vs. Squire steel:** Knightsteel is lighter and cooler (a blue tint) and uses ramp 5 for a proper **shine line** along every plate edge. That shine is what says "T2" at a glance.

**Don't:** horns, skulls, demon wings, glowing red eyes, gore, dragon shapes. The curse is **tarnish and cracks**, not monster parts. He's a hero who's been rotting from the inside.

## 3. Concept prompts

**Image generator:**

> Character concept art of a tall noble holy knight who has been slowly cursed, full body front view and back view. Polished silver plate armor with a cool blue tint, a closed flat-topped great helm with a horizontal eye slit and a brass sunburst crest on top with two rays broken off, big rounded matching shoulder plates with brass trim, a cracked brass sun emblem in the centre of the breastplate with black-green tarnish spreading out from the crack across the armor like veins, a heraldic blue tabard with a pale sun on it, faded and ash-stained at the bottom, a long blue cape torn into three tails, a knight's longsword with sun-disc guard ends, a tall blue kite shield with a large brass sun half eaten by black tarnish. Sad, dignified, upright. Bright storybook fantasy colours, heroic proportions, clear readable silhouette, blocky low-poly shapes that could be built from cubes, plain light background. No horns, no skulls, no glowing eyes, no blood, no dragons, no text.

**Image generator (the cleansed version, for the death scene texture):**

> The same holy knight with the curse lifted: shining polished silver plate with a cool blue tint, the brass sun emblem on the breastplate whole and bright, clean heraldic blue tabard and cape, the visor of the great helm raised to show an old noble face with a short white beard and calm tired eyes. Same pose, same proportions, plain light background. No text.

**Tripo3D (text to 3D):**

> Blocky cube-based tall holy knight boss, 1.4 times the size of a Minecraft player, chunky proportions (head 8x8x8, torso 12x12x6, arms and legs 6x16x6), flat-topped great helm with eye slit and a sunburst fan crest, rounded shoulder plates, breastplate with a sun emblem, blue tabard, long blue cape with torn tails, longsword in the right hand pointing forward, tall kite shield on the left forearm, T-pose, plain colours, no horns, no dragons.

Save picks in `art/concepts/fallen_paladin/` (cursed and cleansed).

## 4. Files to make

| File | Folder (`assets/` = `custom-mod/src/main/resources/assets/crownfall/`) |
|---|---|
| `fallen_paladin.bbmodel` | `art/blockbench/` |
| `fallen_paladin.geo.json` | `assets/geo/` |
| `fallen_paladin.animation.json` | `assets/animations/` |
| `fallen_paladin.png` (128×128, cursed) | `assets/textures/entity/` |
| `fallen_paladin_cleansed.png` (128×128, same layout) | `assets/textures/entity/` |

Model identifier in Blockbench: `fallen_paladin`. Paint the cleansed texture first (it's the "true" knight), then duplicate the file and paint the curse over it: the layouts are then guaranteed to match.

## 5. Model

Read the tables the same way as the Bandit Lord spec: pixels, Y up from the feet, **Z negative = front**, `R6..R12` = 6 to 12 units out on the character's **right**. Build the right side, mirror to the left (except the shield arm, see the notes).

### 5.1 Bone hierarchy

```
root                        pivot 0, 0, 0
├── right_leg               pivot R3, 18, 0      (hip)
│   └── right_shin          pivot R3, 9, 0       (knee)
├── left_leg                pivot L3, 18, 0
│   └── left_shin           pivot L3, 9, 0
├── tabard                  pivot 0, 18, -4      (cloth: swings)
└── body                    pivot 0, 18, 0       (waist)
    ├── cape                pivot 0, 30, 4       (from the shoulders)
    │   ├── cape_tail_left  pivot L4, 12, 4
    │   ├── cape_tail_mid   pivot 0, 12, 4
    │   └── cape_tail_right pivot R4, 12, 4
    ├── head                pivot 0, 30, 0       (neck; the code turns this to look at the player)
    │   └── helmet          pivot 0, 30, 0
    │       ├── visor       pivot 0, 37, 0       (hinge at the sides; swings up in the death scene)
    │       └── crest       pivot 0, 39, 0
    ├── right_arm           pivot R9, 30, 0      (shoulder)
    │   ├── right_pauldron  pivot R9, 30, 0
    │   └── right_hand      pivot R9, 15, 0
    │       └── sword       pivot R9, 15, -1     (the grip)
    └── left_arm            pivot L9, 30, 0
        ├── left_pauldron   pivot L9, 30, 0
        └── left_hand       pivot L9, 15, 0
            └── shield      pivot L10, 18, -5    (the grip behind the shield)
```

The tabard hangs from `root` (heavy cloth, like the Lord's). The cape hangs from `body` so it follows his turns, and its **three tails are their own bones** so they can flutter and trail in the leap.

### 5.2 Cubes

| Bone | Cube | Size (W×H×D) | From → To | Inflate | Notes |
|---|---|---|---|---|---|
| right_leg | cuisse | 6×9×6 | R0..R6, 9..18, −3..3 | 0 | Plate thigh |
| right_shin | greave | 6×9×6 | R0..R6, 0..9, −3..3 | 0 | Plate greave |
| right_shin | sabaton | 6×3×8 | R0..R6, 0..3, −5..3 | 0.25 | Steel foot, 2 px longer at the front |
| right_shin | knee_plate | 4×4×1 | R1..R5, 7..11, −4..−3 | 0 | Round, brass rivet in the centre |
| left_leg / left_shin | (same 4 cubes) | mirrored | L0..L6 | | Mirror UV |
| tabard | cloth | 8×12×1 | −4..4, 6..18, −5..−4 | 0 | Sun on the front; ash-stained bottom (cursed) |
| body | torso | 12×12×6 | −6..6, 18..30, −3..3 | 0 | Blue arming coat, mail at the sides |
| body | breastplate | 10×9×1 | −5..5, 20..29, −4..−3 | 0.25 | The cracked sun emblem lives here |
| body | belt | 13×2×8 | −6.5..6.5, 18..20, −4..4 | 0 | Leather sword belt, brass buckle |
| cape | cape | 12×18×1 | −6..6, 12..30, 3..4 | 0 | Blue outside, linen lining inside |
| cape_tail_left | tail | 4×5×1 | L2..L6, 7..12, 3..4 | 0 | Ragged bottom edge (transparent notches) |
| cape_tail_mid | tail | 4×6×1 | −2..2, 6..12, 3..4 | 0 | The longest tail |
| cape_tail_right | tail | 4×4×1 | R2..R6, 8..12, 3..4 | 0 | The shortest: torn higher |
| head | head | 8×8×8 | −4..4, 30..38, −4..4 | 0 | Face, white beard (hidden by the helm until the death scene) |
| helmet | helm | 10×9×10 | −5..5, 30..39, −5..5 | 0 | **No front face**: make the front face transparent; the visor covers it |
| visor | visor | 10×6×1 | −5..5, 31..37, −6..−5 | 0 | Eye slit and breathing holes painted (§6). Hinge pivot at the top of the visor |
| crest | crest | 1×5×9 | −0.5..0.5, 39..44, −4.5..4.5 | 0 | A fan of brass rays: paint rays, make the gaps transparent |
| right_arm | arm | 6×16×6 | R6..R12, 14..30, −3..3 | 0 | Mail upper arm, plate vambrace |
| right_arm | gauntlet | 6×5×6 | R6..R12, 14..19, −3..3 | 0.25 | Plate gauntlet |
| right_pauldron | pauldron | 8×6×8 | R5..R13, 27..33, −4..4 | 0.5 | Rounded plate, brass trim (paint the edges) |
| left_arm, left_pauldron | (same 3 cubes) | mirrored | L5..L13 | | Mirror UV is fine here: both shoulders match |
| sword | grip | 2×2×7 | R8..R10, 14..16, −5..2 | 0 | Points forward out of the fist, 2 px stick out behind |
| sword | pommel | 2×2×2 | R8..R10, 14..16, 2..4 | 0.25 | Brass sun disc |
| sword | guard | 8×2×1 | R5..R13, 14..16, −6..−5 | 0 | Cross guard, sun-disc ends (paint) |
| sword | blade | 1×2×22 | R8.5..R9.5, 14..16, −28..−6 | 0 | Points forward; edge highlights on top and bottom |
| shield | board | 12×19×2 | L4..L16, 10..29, −7..−5 | 0 | Kite shield **in front of the left hand, facing forward** (its outer face is the −Z face). Covers him from the knee to the chest in the rest pose |
| shield | point | 6×4×2 | L7..L13, 6..10, −7..−5 | 0 | The kite's pointed bottom (paint a V, outer corners transparent) |
| shield | rim_top | 12×1×2 | L4..L16, 29..30, −7..−5 | 0.25 | Steel rim |
| shield | boss | 4×4×1 | L8..L12, 18..22, −8..−7 | 0 | Brass centre of the sun |

That's **about 30 cubes** (budget 150). Add up to ~50 detail cubes if you want: rivets on the pauldrons, a second belt strap, a scabbard on the left hip, the two snapped crest rays as stubs. Keep them inside the bones above.

**Rest pose:** standing straight, legs 4° apart, arms down, sword pointing forward out of the right fist, shield hanging in front of the left hand and facing forward, visor closed. The crest's top (y 44) is the highest point.

## 6. Texture (`fallen_paladin_cleansed.png` first, then `fallen_paladin.png`; 128×128 each)

Create the Box UV template (art guide §6.4) once the cubes are final.

### 6.1 Cleansed (the true knight)

| Part | Paint |
|---|---|
| helm | Knightsteel. A ramp-5 shine line down the front-left edge and along the top. 2 rivets per side. |
| visor | Knightsteel. A **horizontal eye slit** 8 px wide × 1 px tall at row 2 (ramp 1, it's dark inside). Below it a small cross of 5 breathing holes (ramp 1). Brass trim on the bottom row. |
| crest | Brass rays: 5 rays fanning from the back to the front, ramps 3–5, gaps transparent. |
| head | Skin A, old: ramp-2 lines at the eyes. **Short white beard** and white hair (hair grey ramps 3–5). Calm eyes, lids slightly lowered. |
| breastplate | Knightsteel, shine line on the top edge. In the centre the **brass sun**: a 5×5 disc with 8 one-pixel rays (fits in 7×7). Whole and bright. |
| torso | Heraldic blue arming coat; mail (Knightsteel ramps 2–3 rows) at the sides. |
| pauldrons | Knightsteel, rounded look: ramp 5 on the top-left, ramp 2 underneath. 1-px **brass trim** on the bottom edge. |
| arms / gauntlets | Mail upper arm, plate vambrace, plate gauntlet with ramp-1 finger lines. |
| belt | Leather, brass buckle. |
| tabard | Heraldic blue, a **pale sun** (linen ramps 3–5) in the centre of the front. Brass 1-px border at the bottom. |
| cape | Outside heraldic blue, a ramp-4 fold line every 3 px. Inside linen. Tails: bottom edges ragged even when cleansed (it's old cloth). |
| legs | Knightsteel plates, shine lines, brass rivet on each knee plate. |
| sword | Blade Knightsteel with a ramp-5 edge line and a ramp-2 fuller down the middle. Guard Knightsteel with **brass sun discs** at the ends. Grip blue leather (heraldic blue ramps 1–2). Pommel brass. |
| shield | Heraldic blue field, a **big brass sun** (a 7×7 disc with 1-px rays, 11×11 in all) centred on the outer face around the boss, a 1-px Knightsteel rim. The inside face: wood (leather ramps 3–4) with two leather straps. |

### 6.2 Cursed (duplicate the cleansed file, then paint over)

The curse spreads from the **crack in the sun on his chest**. Paint it like slow tarnish on silver, not like fire or magic.

| Part | Change |
|---|---|
| breastplate | A 1-px **crack** (ramp 1 tarnish) through the sun from top-right to bottom-left. **Tarnish veins** (tarnish ramps 2–3) branch out from the crack across the plate, thick near the sun, 1 px at the ends. |
| torso, pauldrons, arms | Veins continue onto the arms and up the neck, **fewer and thinner the further from the chest**: the hands and feet stay clean. The ramp-5 shine lines are **gone** wherever tarnish reaches. |
| helm / visor | Tarnish creeping up from the neck to the bottom of the visor. In the eye slit, **two ash pixels** (tarnish ramp 5) where the eyes are: dull, no glow. |
| crest | **Two rays snapped off** (paint them transparent). The rest tarnished at the base. |
| tabard | Bottom third faded and ash-stained (tarnish ramps 2–4 blotches). |
| cape | Darker overall (shift blue one ramp step down), tails more ragged (2 extra notches each). |
| sword | Tarnished from the guard to halfway up; the tip half stays bright. |
| shield | The sun is **half eaten**: the right half of the brass disc is tarnish ramps 1–3. |
| head (face) | Paler (skin A ramps 3–5 only), dark rings under the eyes (ramp 2). It's only seen if the visor opens, but the death scene swaps to the cleansed texture before that. Paint it anyway so it's never empty. |

## 7. Animations

File: `fallen_paladin.animation.json`. All names start with `animation.fallen_paladin.`.

**Telegraph rules for this boss:**

1. **Blockable sword attacks** (cut, thrust, combo, shield bash) are faster than the Bandit Lord's: first hit **at least 0.45 s** after the start. Every one has a **glint pose exactly 0.15 s before each hit**: the sword is still for that beat while the code flashes a glint on the blade. That beat is the parry cue. Make the glint pose a clear, still keyframe.
2. **Unblockable attacks** (holy beams, judgment leap) are slow: first impact **at least 0.9 s** after the start, with the code's red ground marker. These must be dodged.

| Name | Length | Loop | Hit times | Glint (parry cue) | Punish window | Phase | Priority |
|---|---|---|---|---|---|---|---|
| `idle` | 3.0 s | Loop | — | — | — | 1 | A |
| `walk` | 1.3 s | Loop | — | — | — | 1 and 2 | A |
| `attack_cut` | 1.2 s | Play once | 0.55 | 0.40 | 0.7–1.2 | 1 and 2 | A |
| `attack_thrust` | 1.4 s | Play once | 0.70 | 0.55 | 0.85–1.4 | 1 and 2 | A |
| `guard` | 1.0 s | Loop | — | — | — (shield up, he blocks your hits) | 1 and 2 | A |
| `stagger` | 1.6 s | Play once | — | — | whole animation | 1 and 2 | A |
| `death` | 7.0 s | Hold on last frame | — | — | — | — | A |
| `intro` | 5.0 s | Play once | — | — | — | start | B |
| `guard_bash` | 0.9 s | Play once | 0.45 | 0.30 | 0.6–0.9 | 1 and 2 | B |
| `attack_combo` | 2.4 s | Play once | 0.55, 1.05, 1.75 | 0.40, 0.90, 1.60 | 1.9–2.4 | 1 and 2 | B |
| `cast_beams` | 2.2 s | Play once | 1.20 (beams land) | — | 1.3–2.2 | 1 and 2 | B |
| `phase_transition` | 4.0 s | Play once | — | — | — (he can't be hurt) | 1 → 2 | C |
| `idle_phase2` | 2.0 s | Loop | — | — | — | 2 | C |
| `judgment_leap` | 2.4 s | Play once | 1.30 (landing) | — | 1.5–2.4 | 2 | C |

**Priority A** = a playable first fight that already teaches block and parry. **B** = the full phase 1 and the story moments. **C** = phase 2. Hand over A first, then B, then C.

**How the lesson works (so the poses make sense):** he walks in, uses `attack_cut` and `attack_thrust`, and raises his shield (`guard`) when the player attacks. Hitting his raised shield gets you a `guard_bash`. If the player **parries** a hit (blocks in the glint window) or blocks the last hit of `attack_combo`, he plays `stagger`: that's the big punish. So `stagger` is the reward pose for good blocking; make it feel great.

Sounds (optional keyframes; names the code will register): `crownfall:entity.fallen_paladin.windup`, `.swing`, `.glint`, `.thrust`, `.shield_up`, `.shield_bash`, `.stagger`, `.chant`, `.leap`, `.slam`, `.armor_step`, `.curse_flare`, `.visor`.

### Holding the shield (applies to every animation)

The shield is strapped to his left forearm and held by the grip, like a real kite shield. **In every pose it stays within 15° of upright and faces forward** (turning in across his body is fine; tipping flat is not).

- When `left_arm` rotates forward by some angle, **rotate `shield` back by about the same angle** on X. Example: `left_arm` 50° forward → `shield` 50° back, and it stands upright again.
- Let the shield follow the arm's **inward or outward** turn, so it angles across his body.
- The shield never goes through his body, legs or the sword. Check from the top view.

| Animation and moment | `left_arm` | `shield` | Notes |
|---|---|---|---|
| `idle`, `walk` | 25° forward, 15° in | 25° back | Across the front of his body |
| `guard` | 50° forward, 25° in | 50° back, up 4 px | Rim at the eye slit |
| `guard_bash` wind-up (0.20) | 30° forward, 35° in | 30° back | Pulled in to the chest |
| `guard_bash` hit (0.45) | 85° forward | 60° back | Punched out, face tipped 25° up |
| `cast_beams` (0.40–1.30) | 20° forward, 20° out | 20° back, down 6 px | Point resting on the ground (y = 0) |
| `death`, `phase_transition` kneel | 0° | 0° | Hangs at his side, point on the ground |
| everything else | as written | about minus the arm's forward angle | Upright, facing forward |

### Keyframes

Angles are from the rest pose. Smooth interpolation unless the row says linear. "Guard pose" is the first keyframe of `guard`. "Phase-2 stance" is the first keyframe of `idle_phase2`.

**`idle`** (loop 3.0 s): upright and still, a knight at his post. Less movement than the Bandit Lord.
| Time | Pose |
|---|---|
| 0.0 | Legs 4° apart. `body` upright. `right_arm` 20° forward (sword pointing forward and down at about 20°), `left_arm` 25° forward and 15° in (shield across the front of his body). `head` 0°. Cape tails 0°. |
| 1.5 | Slow breath: `body` up 0.5 px, pauldrons rise 2°. Cape tails swing 4° back (a draft through the ruined nave). `head` turns 5° to the right (keeping watch). |
| 3.0 | Same as 0.0. |

**`walk`** (loop 1.3 s, in place, measured and heavy)
| Time | Pose |
|---|---|
| 0.0 | Contact: `right_leg` 22° forward, `left_leg` 22° back with `left_shin` 12° bent back. `root` down 1 px. Sound: armor_step. |
| 0.35 | Passing: legs at 0°, `right_shin` 20° bent, `root` up 0.5 px. `tabard` 8° back. |
| 0.65 | Contact, mirrored. `root` down 1 px. Sound: armor_step. |
| 1.0 | Passing, mirrored. `tabard` 8° forward. |
| 1.3 | Same as 0.0. |
Throughout: the shield arm stays in its idle position (±3° only: he never drops his guard), `right_arm` swings ±10°. Cape tails trail 8° back with a ±4° flutter, each tail offset by 0.1 s.

**`attack_cut`** (once 1.2 s, hit 0.55, glint 0.40): a fast diagonal cut from his right shoulder. Block it or parry it.
| Time | Pose |
|---|---|
| 0.0 | Idle pose. |
| 0.30 | **Wind-up:** sword raised over the right shoulder: `right_arm` 150° up and 20° out, `body` twisted 25° right, `left_arm` shield forward 40°. Sound: windup at 0.15. |
| 0.40 | **Glint pose:** exactly the wind-up, held still (add a key at 0.40 identical to 0.30). Sound: glint at 0.40. |
| 0.55 | **Cut (linear from 0.40):** diagonal down to the left: `right_arm` 40° forward and 30° in, `body` twisted 25° left, `root` down 1 px. Sound: swing at 0.50. |
| 0.70 | Follow-through: arm 50° in, sword low on his left. Punish window starts. |
| 1.2 | Idle pose. |

**`attack_thrust`** (once 1.4 s, hit 0.70, glint 0.55): a long lunge. The reach surprises; the glint warns.
| Time | Pose |
|---|---|
| 0.0 | Idle pose. |
| 0.40 | **Wind-up:** `right_arm` pulled back 40° (sword level, pointing forward, held at the hip), `body` twisted 20° right, `right_leg` 20° back, shield 50° forward. |
| 0.55 | **Glint pose:** held still. Sound: glint. |
| 0.70 | **Thrust (linear):** `right_arm` 90° forward (straight), `body` twisted 15° left and 15° forward, `left_leg` 30° forward with `left_shin` 20° back (lunge), `root` 3 px forward and 1.5 px down. Sound: thrust at 0.65. |
| 0.85 | Hold the lunge. Punish window starts. |
| 1.4 | Idle pose (pulls back). |

**`guard`** (loop 1.0 s): shield raised, he walks or waits behind it.
| Time | Pose |
|---|---|
| 0.0 | **Guard pose:** `left_arm` 50° forward and 25° in, `shield` counter-rotated 50° back so it stands upright, and moved up 4 px so its rim reaches the eye slit (shield covers his chest and helm, only the crest and eye slit peek over), `right_arm` 30° back (sword cocked behind the shield), `body` 10° forward, `root` down 1 px, `right_leg` 10° back. Sound: shield_up (only on the first loop; the coder handles it). |
| 0.5 | `body` up 0.5 px, shield 2° down: he's watching over the rim. |
| 1.0 | Same as 0.0. |

**`stagger`** (once 1.6 s): the player parried him. The reward for good blocking.
| Time | Pose |
|---|---|
| 0.0 | Whatever pose he was in (the code blends from it). |
| 0.10 | **Knocked off balance:** `right_arm` thrown 60° back and 40° out (sword flung wide), `body` 20° back, `head` 15° up, shield drops to 10° forward, `root` 1.5 px back. Sound: stagger. |
| 0.40 | Reels: `left_leg` 20° back to catch himself, `body` sways 8° left. |
| 0.80 | Sways 8° right, `head` 10° down (shaking it off). |
| 1.20 | Recovering: sword coming back in front (`right_arm` 10° forward), shield 30° forward. |
| 1.6 | Idle pose. |

**`death`** (hold last frame, 7.0 s): the curse lifts and he knights the player. Slow, quiet, warm. The code swaps to the cleansed texture at **1.8**.
| Time | Pose |
|---|---|
| 0.0 | Idle pose (or phase-2 stance; the code blends it). |
| 0.40 | Staggers: `body` 15° back, `head` 10° up, the shield arm drops to his side (`left_arm` 0°). |
| 1.00 | Turns the sword **point down** and plants it in the ground in front of him: `right_arm` 60° forward, `sword` rotated 90° down so the blade points at the floor, the tip 3 px into the ground. |
| 1.60 | **Kneels on the right knee**, leaning on the sword: `root` down **5 px**, `right_leg` 0°, `right_shin` 90° back, `left_leg` about 67° forward, `left_shin` 67° back (same kneel as the Bandit Lord; check from the side that the right shin and the left boot touch y = 0). Both hands on the pommel: `right_arm` 45° forward, `left_arm` 45° forward and 35° in. `head` 30° down. Sound: curse_flare at 1.6 (the code bursts the curse off him as particles and swaps the texture at 1.8). |
| 2.40 | Still. Breathing: `body` up 0.5 px. |
| 3.00 | `left_arm` rises to the helm (about 150° forward). |
| 3.40 | **Opens the visor:** `visor` swings up 80° (rotate around X on its hinge). We see his old face. Sound: visor at 3.4. |
| 3.80 | `left_arm` back to the pommel. `head` lifts and looks **up 15° at the player**. (His last line appears as a subtitle here.) |
| 4.60 | **The knighting:** he lifts the sword out of the ground with his right hand and holds it **flat, out to his right side**, blade level toward the player: `right_arm` 80° forward and 40° out, `sword` turned so the flat faces up. |
| 5.20 | Touches the blade down 10° (onto the player's shoulder, in the player's imagination), then up again at 5.6. |
| 6.20 | Lowers the sword to lie across his knee (`right_arm` 30° forward, sword level). `head` bows 20° down, `body` 5° forward. |
| 7.0 | Hold. The code fades him out with light particles and drops the loot and the *Knight's Seal*. |

**`intro`** (once 5.0 s): the player enters the nave; he's kneeling in prayer before the altar (the title card appears at 2.0).
| Time | Pose |
|---|---|
| 0.0 | Kneeling (the death kneel), sword planted point-down in front, both hands on the pommel, `head` 25° down. |
| 1.00 | `head` lifts slowly to look at the player. |
| 1.80 | Pulls the sword out of the ground and **stands** (back to legs at 0°, `root` 0). |
| 2.60 | Raises the sword in a salute: hilt at the helm's eye slit, blade straight up (`right_arm` 120° up and 30° in). |
| 3.40 | Hold the salute. |
| 4.00 | Sweeps the sword down and out to his right (`right_arm` 30° forward and 30° out). Brings the shield across his body. |
| 4.40 | A single step forward: `right_leg` 15° forward. Sound: armor_step. |
| 5.0 | Idle pose. |

**`guard_bash`** (once 0.9 s, hit 0.45, glint 0.30): the player hit his raised shield; he shoves back.
| Time | Pose |
|---|---|
| 0.0 | Guard pose. |
| 0.20 | **Wind-up:** shield pulled in tight to the chest (`left_arm` 50° forward, 35° in), `body` twisted 20° left. |
| 0.30 | **Glint pose:** held still. (The glint is on the shield rim this time.) Sound: glint. |
| 0.45 | **Bash (linear):** `left_arm` punched 85° forward, `body` twisted 15° right, `root` 2 px forward. Sound: shield_bash. |
| 0.60 | Hold. |
| 0.9 | Guard pose. |

**`attack_combo`** (once 2.4 s, hits 0.55, 1.05, 1.75, glints 0.40, 0.90, 1.60): three cuts. **Blocking the third one staggers him.**
| Time | Pose |
|---|---|
| 0.0 | Idle pose. |
| 0.30 | **Wind-up 1:** sword over the right shoulder (same as `attack_cut` wind-up). Sound: windup at 0.15. |
| 0.40 | Glint 1 (held still). |
| 0.55 | **Cut 1 (linear):** diagonal down to the left. Sound: swing at 0.50. |
| 0.80 | **Wind-up 2:** sword swung up over the left shoulder, `body` twisted 25° left. |
| 0.90 | Glint 2. |
| 1.05 | **Cut 2 (linear):** back-hand diagonal down to the right, `body` 25° right. Sound: swing at 1.00. |
| 1.40 | **Wind-up 3:** sword straight up (`right_arm` 170°), `body` 10° back, shield out to the side (`left_arm` 30° out) for balance. |
| 1.60 | Glint 3. |
| 1.75 | **Cut 3 (linear):** straight down, `right_arm` 50° forward, `body` 20° forward, `root` down 1.5 px. Sound: swing at 1.70. |
| 1.90 | Follow-through. Punish window starts (if it wasn't blocked). |
| 2.4 | Idle pose. |

**`cast_beams`** (once 2.2 s, beams land at 1.20): he raises the sword to the broken roof and light spears down on the player. Unblockable: dodge the red markers.
| Time | Pose |
|---|---|
| 0.0 | Idle pose. |
| 0.40 | Plants the shield on the ground beside him (`left_arm` 20° forward and 20° out, shield's point touching y = 0). |
| 0.80 | **Raises the sword** straight up with the point to the sky: `right_arm` 175° up, `head` 25° up, `body` 10° back, `root` up 1 px. Sound: chant at 0.5. |
| 1.10 | Holds it up, a 2° tremble (the beams are about to land). |
| 1.20 | **Brings it down (linear)** to point at the player: `right_arm` 90° forward, `head` level. The code drops the beams now. |
| 1.30 | Hold. Punish window starts: he's still pointing. |
| 2.2 | Idle pose (picks the shield back up). |

**`phase_transition`** (once 4.0 s): at 50 % health the curse flares. The code makes him invulnerable while it plays.
| Time | Pose |
|---|---|
| 0.0 | Idle pose. |
| 0.40 | Clutches his chest: `left_arm` (shield and all) 60° forward and 45° in, the sword arm drops, `body` 20° forward, `head` 15° down. Sound: curse_flare at 0.4. |
| 1.20 | Drops to the right knee (the death kneel), `body` 25° forward, `head` 30° down. Cape tails lift 15° (the curse wind). |
| 2.00 | **Fights it:** `head` snaps up 20°, `body` arched 10° back, `right_arm` 30° out, sword shaking (±3° over 2.0–2.6). |
| 2.80 | Loses: `head` drops, then he **stands**, slower and darker, sword dragging (`right_arm` 15° forward, tip touching the ground). |
| 3.40 | Raises the sword and shield together into the **phase-2 stance**. |
| 4.0 | Phase-2 stance. |

**`idle_phase2`** (loop 2.0 s): the curse is winning. Tenser, hunched, the cape restless.
| Time | Pose |
|---|---|
| 0.0 | **Phase-2 stance:** `body` 10° forward, `head` 8° down (glaring up through the slit), `right_arm` 40° forward and 10° out (sword held high and ready, pointing at the player), `left_arm` 60° forward (shield higher than in phase 1), `right_leg` 12° back, `left_leg` 8° forward. |
| 0.5 | A twitch: `head` tilts 6° right, `right_arm` 3° up. |
| 1.0 | `body` up 0.5 px, cape tails 10° back. |
| 1.5 | Twitch the other way: `head` 6° left. |
| 2.0 | Same as 0.0. |

**`judgment_leap`** (once 2.4 s, landing 1.30): he crouches, leaps high and slams the sword down where the player was. Unblockable: dodge the marker. The code moves the entity through the air; animate it **in place**, the jump is only in the body pose.
| Time | Pose |
|---|---|
| 0.0 | Phase-2 stance. |
| 0.50 | **Crouch:** `root` down 3 px, both thighs 35° forward with shins 50° back (knees bent), `body` 25° forward, sword drawn back low to the right (`right_arm` 40° back), shield tucked in. Sound: windup at 0.2. |
| 0.90 | **Launch:** legs straight (0°), `root` back to 0, `body` arched 15° back, sword raised straight up in one hand (`right_arm` 170° up), shield out to the side for balance. Cape tails stream 30° down. Sound: leap at 0.9. |
| 1.10 | **Top of the jump:** legs tucked (thighs 40° forward, shins 60° back), sword still up. |
| 1.30 | **Slam (linear from 1.10):** legs out to the landing (thighs 20° forward, shins 20° back), `root` down 3 px, `right_arm` 50° forward with the blade 3 px into the ground, `body` 30° forward. Cape tails flick 30° up. Sound: slam (the code adds the shockwave and beams in a ring). |
| 1.50 | Stuck in the landing, sword in the ground. Punish window starts. |
| 2.00 | Pulls the sword free, starts to rise. |
| 2.4 | Phase-2 stance. |

## 8. Done when

- [ ] Bone names exactly as in §5.1 (the code uses `head`, `helmet`, `visor`, `crest`, `sword`, `shield`, the leg and shin bones, the three cape tails)
- [ ] Silhouette reads at 20 blocks: sunburst crest, tall kite shield, torn cape
- [ ] Two textures with the **same layout**: cleansed (shining Knightsteel, whole sun) and cursed (tarnish veins spreading from the cracked sun, shine lines gone where it reaches, two snapped crest rays)
- [ ] It reads as **T2**: lighter, cooler steel with shine lines, heraldic blue. No gold, no glow texture
- [ ] His face under the visor is painted and looks old, noble and at peace
- [ ] Every blockable attack has a still **glint pose exactly 0.15 s before each hit**, and its first hit at least 0.45 s after the start; the beams and the leap land at least 0.9 s after the start
- [ ] The kneel in `intro`, `phase_transition` and `death` looks grounded, not floating or sunk
- [ ] All A animations (then B, then C) with exact names, lengths, loop modes and hit times
- [ ] Files exported and named as in §4; concept images (cursed + cleansed) saved; art guide §8 checklist ticked

# Spec: Bandit Captain (T1 elite and patrol leader)

> Asset #19. The leader of bandit patrols on the roads and the "warlord on patrol" mini-boss from the design bible. A player-sized model like the Bandit (Spec 2), but **flashier**: a long coat, a feathered hat, a warhorn. Good practice for **cloth that swings** (coat tails).
> Read the Art guide first. Reuses the Bandit's colour ramps.

## 1. What it is

Bandit Captains lead groups of 3–5 bandits along the King's Road, and one rides at the head of the rare **Bandit Warlord patrol**. They're tougher than a bandit, blow a **warhorn** to rally their men, and fight with a heavy falchion and a dirty kick. Where the Bandit Lord is a tragic fallen knight, the Captain is a **show-off**: stolen finery, a big hat, a grin.

- **Tier:** T1 elite. **Where:** roads and bandit camps in T1 areas; the Bandit Fort courtyard (1 per fort).
- **Size in game:** player-sized, **2 blocks** tall (32 px, 35 with the hat feather), hitbox 0.6 × 1.95.
- **One model, two textures:** `bandit_captain.png` (red coat) and `bandit_captain_warlord.png` (the rare warlord: black coat, more stolen jewellery, a scar). Both 64×64, same layout.

## 2. Design

**Silhouette words:** swaggering, broad-hatted, long-coated. From 20 blocks you must see: **the wide feathered hat and the coat tails**.

| Part | Look |
|---|---|
| Hat | A **wide-brimmed felt hat** turned up on one side, with a long **red feather** (stolen from a noble). |
| Face | Grinning, a trimmed moustache and pointed beard, one gold-looking (brass) tooth, a scar on the warlord. |
| Coat | A **long bandit-red coat** to the knees, open at the front, with brass buttons, worn over a stolen **brigandine** (studded leather armor). Coat tails split at the back and swing. |
| Belt | Wide leather belt, a big brass buckle, a **warhorn** on a strap at the left hip. |
| Arms | Coat sleeves with turned-back cuffs, leather gloves. |
| Legs | Dark trousers, tall **riding boots** with folded tops. |
| Weapon | A **falchion** (a broad, curved single-edged sword) in the right hand. |

**Colours:** bandit red (coat), leather, brass (buttons, buckle, horn fittings: never gold), rogue cloth (trousers), squire steel (falchion), skin A/B/C, linen (shirt), the warlord's coat in rogue cloth with bandit-red lining.

## 3. Concept prompts

**Image generator:**

> Character concept of a swaggering medieval bandit captain, front and back views: wide-brimmed felt hat turned up on one side with a long red feather, grinning face with a trimmed moustache and pointed beard, a long red coat to the knees with brass buttons and turned-back cuffs, open over studded leather armor, a wide leather belt with a big brass buckle, a curved warhorn on a strap at his hip, dark trousers, tall folded riding boots, a broad curved falchion in his right hand. Confident, roguish, a show-off. Bright storybook fantasy colours, blocky shapes that could be made from cubes, plain light background. No skulls, no blood, no dragons, no text.

Save picks in `art/concepts/bandit_captain/`.

## 4. Files to make

| File | Folder |
|---|---|
| `bandit_captain.bbmodel` | `art/blockbench/` |
| `bandit_captain.geo.json` | `assets/geo/` |
| `bandit_captain.animation.json` | `assets/animations/` |
| `bandit_captain.png`, `bandit_captain_warlord.png` (64×64) | `assets/textures/entity/` |

## 5. Model

Same proportions and pivots as the Bandit (Spec 2 §5): head 8×8×8, body 8×12×4, arms and legs 4×12×4.

### 5.1 Bone hierarchy

```
root                       pivot 0, 0, 0
├── right_leg              pivot R2, 12, 0
├── left_leg               pivot L2, 12, 0
├── coat_tail_right        pivot R2, 12, 2      (from root, so it swings independently)
├── coat_tail_left         pivot L2, 12, 2
├── coat_front_right       pivot R2, 12, -2
├── coat_front_left        pivot L2, 12, -2
└── body                   pivot 0, 12, 0
    ├── horn               pivot L4, 13, 0
    ├── head               pivot 0, 24, 0
    │   └── hat            pivot 0, 32, 0
    │       └── feather    pivot R3, 33, 2
    ├── right_arm          pivot R5, 22, 0
    │   └── right_hand     pivot R6, 13, 0
    │       └── falchion
    └── left_arm           pivot L5, 22, 0
        └── left_hand      pivot L6, 13, 0
```

### 5.2 Cubes

| Bone | Cube | Size (W×H×D) | From → To | Inflate | Notes |
|---|---|---|---|---|---|
| right_leg | leg | 4×12×4 | R0..R4, 0..12, −2..2 | 0 | Trousers |
| right_leg | boot | 4×7×4 | R0..R4, 0..7, −2..2 | 0.25 | Tall riding boot |
| right_leg | boot_top | 4×2×4 | R0..R4, 6..8, −2..2 | 0.5 | Folded-down top |
| left_leg | (same 3) | mirrored | | | Mirror UV |
| body | torso | 8×12×4 | −4..4, 12..24, −2..2 | 0 | Shirt and brigandine |
| body | coat | 8×12×4 | −4..4, 12..24, −2..2 | 0.5 | Coat over everything; front face open in the middle (transparent 2 columns) |
| body | collar | 8×2×4 | −4..4, 22..24, −2..2 | 0.75 | Turned-up collar |
| body | belt | 8×2×4 | −4..4, 12..14, −2..2 | 0.75 | Wide belt, big buckle |
| coat_tail_right / left | tail | 4×9×1 | R0..R4 / L0..L4, 3..12, 2.5..3.5 | 0 | Back coat tails, hang to the knee |
| coat_front_right / left | flap | 3×8×1 | R1..R4 / L1..L4, 4..12, −3.5..−2.5 | 0 | Front coat flaps (open in the middle) |
| horn | horn | 2×2×6 | L4..L6, 11..13, −3..3 | 0 | Curved warhorn; bone rotated 15° on X |
| head | head | 8×8×8 | −4..4, 24..32, −4..4 | 0 | |
| head | beard | 2×3×1 | −1..1, 22..25, −5..−4 | 0 | Pointed beard |
| hat | crown | 6×4×6 | −3..3, 32..36, −3..3 | 0.25 | Felt crown |
| hat | brim | 12×1×12 | −6..6, 31..32, −6..6 | 0 | Wide brim; the bone is tilted 15° up on the right side (Z) |
| feather | feather | 1×2×10 | R2.5..R3.5, 33..35, 2..12 | 0 | Long feather sweeping back, tilted 20° up |
| right_arm | arm | 4×12×4 | R4..R8, 12..24, −2..2 | 0.25 | Coat sleeve |
| right_arm | cuff | 4×3×4 | R4..R8, 12..15, −2..2 | 0.5 | Turned-back cuff |
| left_arm | (same 2) | mirrored | | | Mirror UV |
| falchion | grip | 1×1×3 | R5.5..R6.5, 12.5..13.5, −1..2 | 0 | |
| falchion | guard | 1×3×1 | R5.5..R6.5, 11.5..14.5, −2..−1 | 0 | |
| falchion | blade | 1×3×10 | R5.5..R6.5, 11.5..14.5, −12..−2 | 0 | Broad; paint the curved back edge with transparent pixels on the top row toward the tip |

**About 28 cubes** (budget 60).

**Rest pose:** standing tall, chest out, arms down, falchion forward.

## 6. Texture (64×64, two files)

| Part | Paint |
|---|---|
| head | Skin, a **grin** (a ramp-1 mouth line with a **brass tooth** pixel and 2 linen teeth), moustache (leather ramp 1–2) curling up at the ends, eyebrows raised. Warlord: a scar (ramp 2) running down through the left eyebrow to the cheek. |
| hat | Felt in leather ramps 1–3, a bandit-red band, the turned-up side showing the underside 1 shade darker. |
| feather | Bandit red ramps 3–5 with a linen quill line down the middle. Warlord: linen-white feather. |
| coat | Bandit red ramps 2–4, **brass buttons** (2 columns of 4 single pixels down the open front edges), cuffs 1 shade lighter, a ramp-1 seam down the back. Warlord: rogue cloth with bandit-red cuffs and lining. |
| torso (brigandine) | Leather with **brass studs** in a grid every 2 px (rivet pixels), visible down the open front. |
| belt | Leather, big 3×2 brass buckle. |
| coat tails / flaps | Coat colour outside, darker lining inside, ragged hem (1–2 transparent notches). |
| horn | Linen ramps 3–4 (pale horn), brass rim and mouthpiece, leather strap. |
| legs / boots | Rogue cloth trousers; boots leather ramps 2–4 with the folded top ramp 4. |
| falchion | Squire steel, a ramp-5 edge line on the cutting (bottom) edge, a nick, leather grip. Warlord: a brass guard. |

## 7. Animations

File: `bandit_captain.animation.json`. Names start with `animation.bandit_captain.`.

| Name | Length | Loop | Hit time | Priority |
|---|---|---|---|---|
| `idle` | 3.0 s | Loop | — | A |
| `walk` | 1.0 s | Loop | — | A |
| `attack_falchion` | 1.0 s | Play once | 0.50 | A |
| `horn_rally` | 2.0 s | Play once | 1.00 (bandits get the buff) | A |
| `death` | 1.4 s | Hold on last frame | — | A |
| `run` | 0.6 s | Loop | — | B |
| `attack_kick` | 0.8 s | Play once | 0.40 | B |
| `hurt` | 0.3 s | Play once | — | B |
| `taunt` | 1.6 s | Play once | — | B |

Sounds: `crownfall:entity.bandit_captain.horn`, `.swing`, `.kick`, `.laugh`, `.hurt`, `.death`.

**Cloth rule:** in every animation the coat tails and flaps **lag 0.1 s behind** the body's motion and swing opposite to it (when he lunges forward, the tails swing back).

### Keyframes

**`idle`** (loop 3.0 s)
| Time | Pose |
|---|---|
| 0.0 | Weight on the left leg: `left_leg` 3° out, `body` 3° right (hip cocked). `right_arm` 10° forward (falchion low), `left_arm` resting on the hip (40° out, 30° back). `head` 5° up (proud). |
| 1.5 | `body` up 0.5 px. `head` turns 15° to look around. `feather` sways 8°. Coat tails 4° back. |
| 3.0 | Same as 0.0. |

**`walk`** (loop 1.0 s): a confident stride, like the Bandit's walk with **bigger arm swing** (±20°) and the coat tails swinging ±10° opposite the legs, 0.1 s late.

**`run`** (loop 0.6 s): like the Bandit's run; the left hand holds the hat on (`left_arm` 160° up, 30° in), coat tails stream 40° back.

**`attack_falchion`** (once 1.0 s, hit 0.50)
| Time | Pose |
|---|---|
| 0.0 | Idle. |
| 0.30 | **Wind-up:** `right_arm` 150° up and back, `body` twisted 25° right, `left_arm` 30° forward. |
| 0.50 | **Chop (linear):** `right_arm` 40° forward and 30° in, `body` twisted 25° left, `root` down 1 px. Sound: swing at 0.45. Coat flaps swing 15° forward at 0.60 (lagging). |
| 0.70 | Follow-through. |
| 1.0 | Idle. |

**`attack_kick`** (once 0.8 s, hit 0.40): a boot to the chest that knocks the player back.
| Time | Pose |
|---|---|
| 0.0 | Idle. |
| 0.25 | **Wind-up:** `right_leg` 60° forward with the knee lifted (the leg rotated forward, `root` down 1 px), `body` 15° back, arms 30° out for balance. |
| 0.40 | **Kick (linear):** `right_leg` 90° forward (straight out), `body` 20° back. Sound: kick. |
| 0.55 | Hold. |
| 0.8 | Idle. |

**`horn_rally`** (once 2.0 s, buff at 1.00)
| Time | Pose |
|---|---|
| 0.0 | Idle. |
| 0.30 | `left_arm` grabs the horn: 60° forward and 40° in; the `horn` bone moves up to the mouth (up 9 px, forward 3 px, rotated to point up and forward 30°). |
| 0.60 | Horn at the lips, `head` 20° up, `body` arched 10° back, `right_arm` raises the falchion 160° up. |
| 0.70 → 1.40 | **Blast:** `body` shakes ±1° and `head` holds. Sound: horn at 0.70. |
| 1.60 | Lowers the horn back to the hip (the `horn` bone back to its rest place). |
| 2.0 | Idle. |

**`taunt`** (once 1.6 s): tips his hat with a grin.
| Time | Pose |
|---|---|
| 0.0 | Idle. |
| 0.40 | `left_arm` 150° up to the hat brim, `body` 10° forward (a mock bow), `right_arm` sweeps the falchion out to the side (60° out). |
| 0.80 | `hat` lifts 2 px and tilts 20° forward. Sound: laugh at 0.8. |
| 1.20 | `hat` back on, `left_arm` down. |
| 1.6 | Idle. |

**`hurt`** (once 0.3 s): like the Bandit's; the hat tilts 10° and the feather flips 20°.

**`death`** (hold, 1.4 s)
| Time | Pose |
|---|---|
| 0.0 | Idle. |
| 0.30 | Staggers back, `body` 15° back, the falchion slips (60° down out of the hand). |
| 0.60 | **The hat falls off:** `hat` drops 8 px and back 6 px, rolling 90° (it lands brim-down behind him). |
| 1.00 | Falls on his back (`root` rotated 90° backward), arms spread, coat tails spread on the ground. |
| 1.4 | Hold. |

## 8. Done when

- [ ] Bone names exactly as in §5.1 (the code uses `head`, `hat`, `horn`, `falchion`)
- [ ] Silhouette reads at 20 blocks: wide feathered hat, long coat tails
- [ ] Coat tails and flaps lag behind the body in every animation
- [ ] Two textures on the same layout; the warlord looks rarer and meaner, but no gold (brass only)
- [ ] All A, then B animations; files named and placed as in §4; concepts saved; art guide §8 checklist ticked

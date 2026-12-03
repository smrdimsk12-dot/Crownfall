# Spec: Ember Salamander (T4 lava creature)

> Asset #45. A big, fast **lizard** that lives in the lava rivers of the Emberforge Highlands. It swims in lava, crawls up walls, and spits globs of fire. A low, long body with four splayed legs and a **spine split into segments** like the River Otter (Spec 25), so you already know the trick.
> Read the Art guide first, and Spec 42 for the Emberforge ramps. Glow allowed (T4).
> **Careful with the hard rule:** it is a **salamander** (an amphibian: smooth skin, round blunt head, no scales, no horns, **no wings**, no spikes on its back). It must never look like a small dragon. If someone could call it a drake, it's wrong.

## 1. What it is

- **Tier:** T4. **Where:** lava rivers, lava lakes and forge halls in the Emberforge Highlands.
- **Size in game:** **0.8 blocks** tall, **2.5 blocks** long with the tail. Hitbox 1.2 × 0.8.
- **Textures:** `ember_salamander.png` + `ember_salamander_glow.png` (64×64). One variant.

## 2. Design

**Silhouette words:** long, low, smooth, wiggly. A newt the size of a pony. From 15 blocks: **a long dark lizard shape with glowing orange spots, wriggling like a newt**.

| Part | Look |
|---|---|
| Head | **Round and blunt**, wide like a frog's or a newt's, a wide gentle mouth line, **small round eyes** on top (ember glow). No horns, no frills, no teeth showing. |
| Body | Long and smooth, in a **chest** and a **hips** segment, **smooth damp skin** in basalt-dark with **bright orange spots** (like a fire salamander) that glow. A soft cream-orange belly. |
| Legs | Four short **splayed** legs (elbows out to the sides), four round-tipped toes. |
| Tail | Long, flattened side to side (a swimming tail), in two segments, **spots** continuing to the tip, which glows. |

### New ramp

| Ramp | 1 | 2 | 3 | 4 | 5 |
|---|---|---|---|---|---|
| Salamander belly | `#8A4A22` | `#B46A34` | `#D88C4C` | `#ECAE70` | `#F8D29C` |

Skin: basalt ramps 1–4. Spots: ember ramps 3–5.

## 3. Concept prompt

> Concept art of a giant fire salamander, an amphibian the size of a pony, side, top and front views: a long low smooth-skinned body, dark charcoal skin with bright glowing orange spots like a real fire salamander, a round blunt wide head like a newt with small round glowing eyes on top and a wide gentle mouth, four short splayed legs with round-tipped toes, a long flattened swimming tail with spots to the glowing tip, a soft orange belly. Also shown swimming in lava. Cute but dangerous, bright storybook fantasy colours, blocky shapes that could be made from cubes. No scales, no horns, no wings, no spikes, no frills, no teeth, not a dragon, no text.

Save picks in `art/concepts/ember_salamander/`.

## 4. Files to make

| File | Folder |
|---|---|
| `ember_salamander.bbmodel` | `art/blockbench/` |
| `ember_salamander.geo.json` | `assets/geo/` |
| `ember_salamander.animation.json` | `assets/animations/` |
| `ember_salamander.png`, `ember_salamander_glow.png` (64×64) | `assets/textures/entity/` |

## 5. Model

### 5.1 Bone hierarchy

```
root                       pivot 0, 0, 0
├── chest                  pivot 0, 6, -2
│   ├── head               pivot 0, 7, -10      (the code turns this)
│   │   └── jaw            pivot 0, 5, -11      (opens to spit)
│   ├── front_right_leg    pivot R5, 5, -6
│   └── front_left_leg     pivot L5, 5, -6
└── hips                   pivot 0, 6, -2
    ├── back_right_leg     pivot R5, 5, 6
    ├── back_left_leg      pivot L5, 5, 6
    └── tail_base          pivot 0, 6, 10
        └── tail_tip       pivot 0, 6, 20
```

### 5.2 Cubes

| Bone | Cube | Size (W×H×D) | From → To | Notes |
|---|---|---|---|---|
| chest | chest | 8×6×10 | −4..4, 3..9, −12..−2 | |
| head | head | 10×5×9 | −5..5, 4..9, −20..−11 | Wide and flat; the top half |
| head | eyes | 6×2×2 | −3..3, 9..11, −16..−14 | Two bumps on top (paint the eyes on the ends) |
| jaw | jaw | 10×2×9 | −5..5, 3..5, −20..−11 | The bottom half of the mouth |
| hips | hips | 8×6×12 | −4..4, 3..9, −2..10 | |
| front legs | upper | 4×2×2 | R4..R8 / L4..L8, 4..6, −7..−5 | **Sideways** (splayed) |
| front legs | lower | 2×5×2 | R7..R9 / L7..L9, 0..5, −7..−5 | Down to the ground; toes painted |
| back legs | upper | 4×2×3 | R4..R8 / L4..L8, 4..6, 4.5..7.5 | |
| back legs | lower | 2×5×3 | R7..R9 / L7..L9, 0..5, 4.5..7.5 | |
| tail_base | tail | 5×4×10 | −2.5..2.5, 4..8, 10..20 | |
| tail_tip | tail | 2×3×12 | −1..1, 4.5..7.5, 20..32 | Flattened: narrow and tall |

About **14 cubes**. Longer than 32 px: that's fine for a mob (Z −20..32 stays inside −48..48; check Blockbench's warning).

**Rest pose:** standing low, belly 3 px off the ground, legs splayed, tail straight back.

## 6. Texture (64×64)

| Part | Paint |
|---|---|
| Skin | Basalt ramps 2–4, **smooth** (no scale pattern): big soft areas with a ramp-4 sheen line along the top of the head, chest and hips (it's damp). |
| Spots | Round **ember spots** (2×2 to 3×3, ember 3–5 with a ramp-5 centre) in two rough rows down the back and onto the tail, and one on each cheek. Not in a perfect pattern. |
| Belly | Salamander belly ramps 2–4. |
| Head | Eyes on the bumps: ember ramp 5 with a basalt-1 pupil (round). The mouth a long ramp-1 line with a soft smile. |
| Toes | Round, a shade lighter. |
| Tail tip | The last 4 px glowing ember. |

**Glow** (`_glow.png`): the spots, the eyes and the tail tip, ember ramps 4–5. About 50–70 px.

## 7. Animations

File: `ember_salamander.animation.json`. Names start with `animation.ember_salamander.`.

| Name | Length | Loop | Hit time | Priority |
|---|---|---|---|---|
| `idle` | 3.0 s | Loop | — | A |
| `walk` | 0.8 s | Loop | — | A |
| `swim` | 1.2 s | Loop | — | A |
| `spit` | 1.2 s | Play once | 0.70 (the fire glob leaves) | A |
| `bite` | 0.8 s | Play once | 0.45 | A |
| `death` | 1.2 s | Hold on last frame | — | A |
| `wall_climb` | 0.8 s | Loop | — | B |
| `bask` | 4.0 s | Loop | — | B |

Sounds: `crownfall:entity.ember_salamander.gulp`, `.hiss`, `.spit`, `.sizzle`.

**`idle`** (loop 3.0 s): the throat pulses (jaw down 0.3 px at 0.5 and 1.0, a newt's breathing), `head` turns 15° at 1.5, `tail_tip` curls 15° at 2.0. Sound: gulp at 0.5.

**`walk`** (loop 0.8 s): a **lizard wriggle**: diagonal legs move together (front right with back left), ±30°; the body **S-curves**: `chest` 12° right while `hips` 12° left at 0.0, the opposite at 0.4; the tail follows 0.1 s late (`tail_base` 15°, `tail_tip` 20° the other way).

**`swim`** (loop 1.2 s, in lava): legs folded back along the body (80° back), the whole body **waves side to side**: `chest` ±10°, `hips` ∓15°, `tail_base` ±20°, `tail_tip` ∓25°, each 0.1 s later than the one before. The head stays still and level (only the eyes above the lava).

**`spit`** (once 1.2 s, at 0.70): `head` rears up 25° and the `jaw` opens 30° at 0.50 (`chest` up 10°), holds; **lunges** the head forward 20° down at 0.70 (spit), the jaw snaps shut at 0.85. Sound: spit at 0.70.

**`bite`** (once 0.8 s, hit 0.45): a quick dart forward: `root` forward 3 px, `head` 10° down, the jaw opens 25° at 0.30 and snaps at 0.45.

**`wall_climb`** (loop 0.8 s): the walk on a wall: the code turns the whole model; animate the walk with the legs spread wider (±40°) and the body pressed 1 px closer.

**`bask`** (loop 4.0 s): lying flat with the eyes half shut: `root` down 2 px, legs splayed out flat (60° out), the head on the ground; slow breathing (the chest up 0.3 px at 2.0).

**`death`** (hold 1.2 s): it rolls onto its back (`root` rotated 180° on Z over 0.8 s, and `root` up 6 px so the back rests on the ground), legs curl up 60°, the tail flops. The code fades the glow. Hold.

## 8. Done when

- [ ] It reads as a **salamander or newt**, never a dragon: smooth skin, round blunt head, no scales, horns, wings, spikes or teeth
- [ ] Bone names exactly as in §5.1 (the code uses `head`, `jaw`)
- [ ] The swim waves smoothly from the chest to the tail tip
- [ ] Glow only in the spots, eyes and tail tip
- [ ] All A, then B animations; files named and placed as in §4; concepts saved; art guide §8 checklist ticked

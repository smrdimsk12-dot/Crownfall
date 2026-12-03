# Spec: Lantern-fish (ambient sea creature)

> Asset #54. Small round fish that swim in **schools** through the Sunken Kingdom, each carrying a **glowing lure** on a stalk over its head like a tiny lantern. At night (and in the deep streets) they're the main light. Harmless, cute, and a nice small model after the big ones.
> Read the Art guide first, and Spec 50 for the sea-glass ramp. Glow allowed (T5 realm).

## 1. What it is

- **Tier:** ambient. **Where:** the Sunken Kingdom, in schools of 4–8. The player can catch one in a bucket and keep it (a living light in an aquarium).
- **Size in game:** **0.4 blocks** long (about 7 px), a little taller than wide. Hitbox 0.4 × 0.35.
- **Textures:** three colour variants on one layout (32×32): `lantern_fish_teal.png`, `lantern_fish_coral.png`, `lantern_fish_gold.png`, each with its own `_glow.png`.

## 2. Design

**Silhouette words:** round, big-eyed, bobbing. A plump fish with a lamp on a fishing rod on its head. **Cute**, not a deep-sea monster: **no teeth**, a small smiling mouth.

| Part | Look |
|---|---|
| Body | **Round and plump**, a little flattened side to side, big **round eyes** (dark with a bright glint), a small smiling mouth. |
| Lure | A thin **stalk** growing from the forehead, bending forward, with a **round glowing bulb** on the end (the "lantern"). |
| Fins | A fan **tail**, two small side fins, a little ridge fin on top. |

| Variant | Body | Lure glow |
|---|---|---|
| Teal (common) | Sea blue (Spec 53) ramps 2–4, a lighter belly | Sea-glass 4–5 |
| Coral (common) | Coral ramps 2–4, cream belly | Candle flame 4–5 (warm) |
| Gold (rare) | Brass ramps 3–5 with darker stripes | Linen 5 / candle flame 5 (white-gold) |

## 3. Concept prompt

> Concept art of a tiny cute lantern-fish, side, front and top views, three colour versions (teal, coral pink, rare gold): a round plump fish slightly flattened side to side, big round shiny eyes, a small smiling mouth with no teeth, a fan tail, small side fins, and a thin stalk growing from its forehead bending forward with a round glowing bulb at the end like a little lantern. Also shown in a school of six swimming through a sunlit drowned street. Adorable, bright storybook fantasy style, simple blocky shapes. No teeth, no scary deep-sea monster, no text.

Save picks in `art/concepts/lantern_fish/`.

## 4. Files to make

| File | Folder |
|---|---|
| `lantern_fish.bbmodel` | `art/blockbench/` |
| `lantern_fish.geo.json` | `assets/geo/` |
| `lantern_fish.animation.json` | `assets/animations/` |
| `lantern_fish_teal.png`, `lantern_fish_coral.png`, `lantern_fish_gold.png` and their three `_glow.png` files (32×32) | `assets/textures/entity/` |

## 5. Model

### 5.1 Bone hierarchy

```
root                  pivot 0, 0, 0
└── body              pivot 0, 3, 0
    ├── lure_stalk    pivot 0, 5.5, -2     (bends)
    │   └── lure      pivot 0, 7.5, -4
    ├── tail          pivot 0, 3, 2.5      (swishes)
    ├── fin_right     pivot R1.5, 2.5, -0.5
    └── fin_left      pivot L1.5, 2.5, -0.5
```

### 5.2 Cubes

| Bone | Cube | Size (W×H×D) | From → To | Notes |
|---|---|---|---|---|
| body | body | 3×4×5 | −1.5..1.5, 1..5, −2.5..2.5 | Round: paint the corners darker so it reads round |
| body | top_fin | 0×2×3 | 0..0, 5..7, −0.5..2.5 | A flat plane (0 wide) |
| lure_stalk | stalk | 0×3×2 | 0..0, 5..8, −3..−1 | A flat plane, curved line painted |
| lure | bulb | 1×1×1 | −0.5..0.5, 7..8, −4.5..−3.5 | The glowing bulb |
| tail | tail | 0×4×3 | 0..0, 1..5, 2.5..5.5 | Flat fan |
| fin_right / fin_left | fin | 1×1×2 | R1.5..R2.5 / L1.5..L2.5, 2..3, −1..1 | |

**6 cubes.** Flat planes (0 wide) are fine for fins: paint both sides.

**Rest pose:** swimming level, the lure stalk curving up and forward, the tail straight back.

## 6. Textures (32×32)

| Part | Paint |
|---|---|
| Body | The variant's colour ramps 2–4, darker on top, a lighter belly (ramp 4–5), smooth (no scales), with 1–2 soft ramp-4 spots. |
| Eyes | 2×2: ramp 1 with a **linen-5 glint** in the top corner. Big. |
| Mouth | A 2×1 ramp-1 line with an upturned corner (smile). |
| Fins and tail | The body colour ramp 3, with ramp-4 ray lines. |
| Stalk | Ramp 2 thin line. |
| Bulb | The variant's glow colour, ramp 5 centre. |

**Glow** (one per variant: `lantern_fish_teal_glow.png`, `_coral_glow.png`, `_gold_glow.png`): only the bulb (all faces) and a 1-px glint in each eye, in that variant's glow colour.

## 7. Animations

File: `lantern_fish.animation.json`. Names start with `animation.lantern_fish.`.

| Name | Length | Loop | Priority |
|---|---|---|---|
| `swim` | 0.8 s | Loop | A |
| `idle` (hovering) | 2.0 s | Loop | A |
| `flop` (on land) | 0.6 s | Loop | A |
| `dart` (scared) | 0.4 s | Loop | B |

Sounds: `crownfall:entity.lantern_fish.blub`, `.flop`.

**`swim`** (loop 0.8 s): `tail` ±30°, `body` ±6° the other way (a fish's wiggle), the fins paddling ±20°, the **lure bobbing** (`lure_stalk` 10° down at 0.2, 10° up at 0.6: it lags behind the swimming).

**`idle`** (loop 2.0 s): hovering in place: `body` up 0.5 px at 1.0, the fins paddling slowly ±15°, the tail ±10°, the lure swaying ±8° side to side. Sound: blub at 1.5.

**`flop`** (loop 0.6 s, out of water): lying on its side (`root` 90° on Z), the body bending ±20° (the tail flapping ±40°), the lure flopping. Sound: flop at 0.0.

**`dart`** (loop 0.4 s, scared): `swim` at double speed with the lure pressed back (`lure_stalk` 40° back).

## 8. Done when

- [ ] Cute: round, big-eyed, smiling, no teeth
- [ ] Bone names as in §5.1; three variant textures on one layout, each with a glow texture
- [ ] The lure bobs and lags behind the swim
- [ ] All A, then B animations; files named and placed as in §4; concepts saved; art guide §8 checklist ticked

# Spec: Kell the Ash-Apprentice (T4 optional boss)

> Asset #99 (Pack 10). Brannoc's apprentice: a **young dwarf turned half to ash and cinder**, still in his apprentice's apron, with a smith's hammer and a pair of bellows. The **sad little brother** of the Forgefather fight. Glow allowed (T4).
> Read the Art guide, the Forgefather (Spec 42) and the Deepforge Dwarf spec first: same people, same workshop, same Emberforge ramps.

## 1. What it is

When Brannoc sealed himself inside the Great Forge, his apprentice **Kell sat down outside the door to wait**. For twenty years he never let the coals go out: he wanted his master to come home to a warm forge. The heat got into him. Now his beard is ash, his skin is cracked cinder with ember light underneath, and he guards the forge from everyone. If you killed the Forgefather and carry **his tongs**, Kell will come for them.

- **Tier:** T4 optional boss. **Called with:** Brannoc's Tongs (the Forgefather drops them), used on the ground in the Nether or the Emberforge Highlands.
- **Size in game:** about **2.4 blocks** tall (38 px), stocky; hitbox 1.2 × 2.4. A big dwarf, still younger-looking than Brannoc.
- **Two phases:** phase 1 smith fighting; phase 2 (50 %) he **stokes himself** like a forge: the glow goes white-hot, he moves fast.
- **Textures:** `ash_apprentice.png` (128×128), `ash_apprentice_glow.png`, and `ash_apprentice_stoked_glow.png` (phase 2, brighter).

## 2. Design

**Silhouette words:** stocky, aproned, smoking. From 30 blocks: **a broad dwarf with a smoking ash-grey beard, a leather apron, a big hammer and bellows on his back**.

| Part | Look |
|---|---|
| Head | Young dwarf face (no wrinkles), but the skin is **grey cracked ash** with **ember light in the cracks** (glow). A short **ash beard** that crumbles at the tips (transparent pixels + smoke particles from code). Eyes: two ember dots (glow). A soot-black **apprentice's cap**. |
| Body | Broad, a **leather apprentice's apron** over a dark work shirt with rolled sleeves, a belt of **tools** (small hammer, file, a pouch of nails). |
| Back | A pair of **forge bellows** strapped on like a backpack (wood and leather, a brass nozzle pointing over his right shoulder). |
| Arms | Thick forearms, the ash cracks brightest on the hands. Right hand: a **smith's hammer** (big square head, Emberforge bronze). Left hand: a **quench flask** on his belt he grabs to throw. |
| Legs | Short, heavy boots with iron toe caps. |

**Colours:** Soot, Basalt (his ash skin: use basalt ramps 2–4 for skin), Ember (glow), Leather (apron), Dwarven bronze (hammer), Carved wood (bellows), Copper.

**Don't:** make him a fire elemental or a demon. He's **a young man who waited too long**: keep the dwarf face readable and kind.

## 3. Concept prompt

> Character concept art of a young dwarf blacksmith apprentice boss turned half to ash, front, side and back views. A broad stocky dwarf with grey cracked ash skin with glowing orange ember light in the cracks, a short ash-grey beard crumbling at the tips, a soot-black cap, kind young sad eyes glowing like embers, a leather apprentice's apron over a dark work shirt with rolled sleeves, a tool belt with a small hammer, a file and a pouch of nails, heavy boots with iron toe caps, a pair of wooden forge bellows strapped to his back like a backpack with a brass nozzle over his right shoulder, a big square bronze smith's hammer in his right hand. Warm, sad, glowing. Bright storybook fantasy colours, clear readable silhouette, blocky shapes that could be built from cubes, plain light background. No horns, no skulls, no gore, no dragons, no text.

Save picks in `art/concepts/ash_apprentice/`.

## 4. Files to make

| File | Folder |
|---|---|
| `ash_apprentice.bbmodel` | `art/blockbench/` |
| `ash_apprentice.geo.json` | `assets/geo/` |
| `ash_apprentice.animation.json` | `assets/animations/` |
| `ash_apprentice.png`, `ash_apprentice_glow.png`, `ash_apprentice_stoked_glow.png` (128×128) | `assets/textures/entity/` |

## 5. Model

### 5.1 Bone hierarchy

```
root                          pivot 0, 0, 0
├── right_leg                 pivot R3, 12, 0
├── left_leg                  pivot L3, 12, 0
└── body                      pivot 0, 12, 0
    ├── apron                 pivot 0, 22, -4      (swings)
    ├── bellows               pivot 0, 26, 5
    │   └── bellows_top       pivot 0, 30, 7       (opens and closes)
    ├── head                  pivot 0, 28, 0
    │   ├── cap
    │   └── beard             pivot 0, 27, -4
    ├── right_arm             pivot R7, 26, 0
    │   └── right_forearm     pivot R8, 19, 0
    │       └── hammer
    └── left_arm              pivot L7, 26, 0
        └── left_forearm      pivot L8, 19, 0
            └── flask         (shown while throwing)
```

The code uses `head`. Keep `bellows`, `hammer`, `flask` named exactly.

### 5.2 Cubes (guide, about 28 cubes, budget 60)

| Bone | Cube | Size | Notes |
|---|---|---|---|
| legs | 5×12×5, boots inflate 0.25 | | Iron toe caps 5×2×2 |
| body | torso 14×14×9 | | Broad |
| apron | 12×14×1 | | Front only |
| bellows | 8×10×4 + nozzle 2×2×6 | | Two boards and leather between |
| head | 9×9×9 | | Cap inflate 0.5 |
| beard | 7×6×2 | | Ragged bottom edge |
| arms | 5×8×5 upper, 5×8×5 forearm | | Hands 5×4×5 |
| hammer | handle 2×16×2, head 6×5×5 | | |
| flask | 2×3×2 | | |

## 6. Texture (128×128 + 2 glow maps)

| Part | Paint |
|---|---|
| Skin | Basalt ramps 2–4 (ash grey), a network of 1-px **cracks**: ramp 1 in the colour map, **ember ramps 3–4 in the glow map** (5 in the stoked glow map). Hands most cracked. |
| Eyes | 2×1 ember ramp 4–5 (glow). |
| Beard | Soot ramps 3–5 (light grey ash), crumbling tips with transparent pixels. |
| Apron | Leather ramps 2–4, scorch marks, a brass buckle. |
| Shirt | Soot ramps 1–2. |
| Bellows | Carved wood boards, leather folds, brass nozzle. |
| Hammer | Dwarven bronze head with a hot edge (ember 3 glow on the striking face), wood handle. |

## 7. Animations

File: `ash_apprentice.animation.json`. Names start with `animation.ash_apprentice.`. Exact lengths and hit times.

| Name | Length | Loop | Hit time | Open | Phase | Priority |
|---|---|---|---|---|---|---|
| `idle` | 3.0 s | Loop | — | — | both | A |
| `walk` | 1.0 s | Loop | — | — | both | A |
| `hammer_combo` | 1.8 s | Once | 0.70 and 1.30 (two swings) | 1.40–1.80 | both | A |
| `overhead_smash` | 2.0 s | Once | 1.30 (a line of fire in front) | 1.40–2.00 | both | A |
| `bellows_blast` | 2.2 s | Once | fire from 1.00 to 1.70 | 1.70–2.20 | both | A |
| `quench_throw` | 1.5 s | Once | 0.90 (flask leaves; lands at 1.30) | — | both | A |
| `death` | 6.0 s | Hold | 4.0 (last line) | — | — | A |
| `stoke` | 3.0 s | Once | — (can't be hurt) | — | 1 → 2 | B |
| `ember_dash` | 1.4 s | Once | 0.80 (dashes 8 blocks) | 0.90–1.40 | 2 | B |

**`hammer_combo`:** 0.4 wind-up right; **0.7** a forehand swing; 1.0 wind-up back; **1.3** a backhand swing; 1.4–1.8 off balance.

**`overhead_smash`:** 0.6 the hammer raised over his head with both hands, leaning back; **1.3** down onto the anvil-that-isn't-there in front (body 40° forward); 1.4–2.0 stuck, shaking his hands (it stung).

**`bellows_blast`:** 0.3 swings the bellows nozzle round under his right arm; 0.6 grips the handles; **1.0–1.7** pumps 4 times (bellows_top opens and closes; the code blows fire in a cone); 2.2 swings it back.

**`quench_throw`:** 0.3 grabs the flask from his belt (`flask` visible), 0.6 wind-up, **0.9** throws overhand; 1.5 idle.

**`stoke`:** 0.5 he plants his feet and takes a huge breath (body up 1 px, chest out); 1.2 pumps the bellows into his **own chest**; 2.0 throws his head back (the code swaps to the stoked glow); 3.0 idle, faster breathing.

**`ember_dash`:** 0.0–0.7 crouches low, hammer back; **0.8** launches forward (the code moves him); 0.9–1.4 skids to a stop.

**`death` (6.0 s):** 0.5 drops the hammer; 1.5 sits down heavily; 2.5 takes the **crooked nail** from his apron pocket and turns it in his fingers; **4.0** the last line: *"He's gone, then? ...Then I can let the coals go out."*; 5.0 the glow dies (the code fades it); hold. The code drops his Keepsake.

## 8. Icons

In **Spec 101**: **Brannoc's Tongs** and the **Crooked Nail** (Keepsake).

## 9. Done when

- [ ] Bone names exactly as in §5.1
- [ ] Clearly a young dwarf (kind face) made of ash with ember cracks; three textures delivered
- [ ] Every length and hit time exact
- [ ] Files named and placed as in §4; art guide §8 checklist ticked

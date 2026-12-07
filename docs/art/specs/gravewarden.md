# Spec: The Gravewarden, Old Wenn (T6 optional boss)

> Asset #100 (Pack 10). The **Necropolis gravedigger**: a huge, hunched, patient old man in a gravedigger's coat, with a spade as tall as he is and a coffin on his back. He **buries the living**. Glow allowed (T6, crypt teal).
> Read the Art guide, the Hollow King (Spec 66) and the Necropolis blocks first: same place, same ramps (tomb slate, bone-brick, crypt teal).

## 1. What it is

**Old Wenn** dug a grave for every king who swore a false oath, and wrote each name in his ledger. He dug every one of them a good, deep grave anyway. When the Hollow came, it told him: *"No one leaves the Necropolis."* He was a simple man. He thought it meant him too, and everyone else. Now he buries anyone who walks in, very gently and very firmly.

- **Tier:** T6 optional boss. **Called with:** a Grave-Key (Hollow priests drop it), turned in the ground of the Hollow Necropolis.
- **Size in game:** about **3.6 blocks** tall (58 px) hunched; hitbox 1.2 × 3.6.
- **Two phases:** phase 1 spade work and burials; phase 2 (50 %) he **opens the graves**: grave hounds come out, he buries faster and throws two coffins.
- **Textures:** `gravewarden.png` (256×256), `gravewarden_glow.png`.

## 2. Design

**Silhouette words:** huge, hunched, spade, coffin. From 40 blocks: **a giant hunched old man in a long coat and wide hat leaning on a huge spade, a coffin strapped to his back, a lantern on his belt**.

| Part | Look |
|---|---|
| Head | A big **wide-brimmed hat** (tomb slate felt), under it a long sad old face, grey stubble, **teal light in his eyes** (glow, soft: he's half Hollow). A long grey ponytail. |
| Body | Hunched forward 25°. A long heavy **gravedigger's coat** (abyssal dark teal cloth), patched, the pockets full of **little wooden grave markers**. A thick scarf. |
| Back | A plain **pine coffin** strapped on with leather belts (his own: it has **"WENN"** carved on the lid, 3-px letters). |
| Belt | A **crypt lantern** (teal glow) and his **ledger** on a cord. |
| Arms | Very long arms, huge hands in **work gloves**. The **spade**: as tall as he is, an old iron blade with a teal-glowing edge, a T-handle. |
| Legs | Long legs with big muddy boots; the coat hides the knees. |

**Colours:** Tomb slate, Bone-brick (ivory), Abyssal cloth (dark teal), Crypt teal (glow), Leather, Carved wood (coffin, pale pine), Skin C (grey-tinted), Rust (the spade).

**Don't:** make him a skeleton, a ghoul or a reaper (no hooded scythe). He's an **old working man**: tired, polite, terrifying only because he never stops.

## 3. Concept prompt

> Character concept art of a giant old gravedigger boss, front, side and back views. A huge hunched old man in a long patched dark teal gravedigger's coat with pockets full of small wooden grave markers, a thick scarf, a wide-brimmed slate-grey hat, a long sad grey-stubbled face with soft glowing teal eyes and a long grey ponytail, huge work gloves, big muddy boots, a plain pale pine coffin strapped to his back with leather belts with the name WENN carved on it, a glowing teal crypt lantern and a small ledger book hanging from his belt, leaning on a spade as tall as he is with a teal-glowing edge. Patient, tired, eerie but colourful. Storybook fantasy style, clear readable silhouette, blocky shapes that could be built from cubes, plain light background. No skulls, no skeletons, no scythe, no gore, no dragons, no text other than the carved name.

Save picks in `art/concepts/gravewarden/`.

## 4. Files to make

| File | Folder |
|---|---|
| `gravewarden.bbmodel` | `art/blockbench/` |
| `gravewarden.geo.json` | `assets/geo/` |
| `gravewarden.animation.json` | `assets/animations/` |
| `gravewarden.png`, `gravewarden_glow.png` (256×256) | `assets/textures/entity/` |

## 5. Model

### 5.1 Bone hierarchy

```
root                          pivot 0, 0, 0
├── right_leg                 pivot R3, 22, 0
│   └── right_shin            pivot R3, 11, 0
├── left_leg                  pivot L3, 22, 0
│   └── left_shin             pivot L3, 11, 0
├── coat_skirt                pivot 0, 22, 0      (swings)
└── body                      pivot 0, 22, 0      (hunched 25° forward at rest)
    ├── coffin                pivot 0, 40, 6
    ├── lantern               pivot L5, 22, -3    (hangs straight down: counter-rotate)
    ├── ledger                pivot R5, 22, -3
    ├── head                  pivot 0, 44, -3
    │   └── hat               pivot 0, 50, -3
    ├── right_arm             pivot R7, 42, 0
    │   └── right_forearm     pivot R8, 30, 0
    │       └── spade
    └── left_arm              pivot L7, 42, 0
        └── left_forearm      pivot L8, 30, 0
```

The code uses `head`. Keep `coffin`, `spade`, `lantern` exactly (the coffin throw hides `coffin` and the code throws a copy).

### 5.2 Cubes (guide, about 34 cubes, budget 80)

| Bone | Cube | Size | Notes |
|---|---|---|---|
| legs / shins | 6×11×6 each | | Boots inflate 0.5 |
| coat_skirt | 16×18×12 | | Long coat to the shins |
| body | torso 16×20×10 | | Hunched |
| coffin | 12×24×5 (+ lid 12×24×1 inflate) | | Tapered top: add a 10×4×5 cube |
| head | 10×10×10 | | |
| hat | brim 18×1×18, crown 10×5×10 | | |
| arms | 5×12×5 upper, 5×12×5 forearm, hands 6×5×6 | | Long |
| spade | shaft 2×44×2, blade 8×10×2, T-handle 8×2×2 | | As tall as him |
| lantern, ledger | 3×4×3, 3×4×1 | | |

## 6. Texture (256×256 + glow)

| Part | Paint |
|---|---|
| Face | Skin C with a grey tint (tomb slate 4 in the shadows), stubble dots, **eyes crypt teal 4–5 (glow)**. |
| Hat | Tomb slate ramps 1–4, a dented crown, a band of rope. |
| Coat | Abyssal cloth ramps, three patches (linen, leather, bone-brick canvas), the pockets with **little wooden markers** sticking out (carved wood ramps). |
| Coffin | Pale pine (carved wood 3–5), dark nail heads, leather straps, **WENN** carved (ramp 2 letters). |
| Spade | Rusty iron blade (rust ramps), the edge a 1-px line of **crypt teal (glow)**, wood shaft. |
| Lantern | Iron cage, teal flame (glow). |

## 7. Animations

File: `gravewarden.animation.json`. Names start with `animation.gravewarden.`. Exact lengths and hit times.

| Name | Length | Loop | Hit time | Open | Phase | Priority |
|---|---|---|---|---|---|---|
| `idle` | 3.0 s | Loop | — | — | both | A |
| `walk` | 2.0 s | Loop | — | — | both | A |
| `spade_sweep` | 1.6 s | Once | 1.00 (a wide sweep) | 1.10–1.50 | both | A |
| `spade_slam` | 1.8 s | Once | 1.20 (blade down in front) | 1.30–1.80 (blade stuck) | both | A |
| `bury_grab` | 2.5 s | Once | 1.10 (he grabs a player and pushes them into the ground) | 1.20–2.40 | both | A |
| `coffin_throw` | 2.2 s | Once | 1.20 (the coffin leaves his back; lands 1.80) | 1.30–2.20 | both | A |
| `death` | 7.0 s | Hold | 4.5 (last line) | — | — | A |
| `open_the_graves` | 2.5 s | Once | — (can't be hurt) | — | 1 → 2 | B |

**`idle`:** leaning on the spade with both hands on the T-handle, chin on his hands, breathing slowly; at 2.0 he looks left and right slowly.

**`spade_sweep`:** 0.5 the spade drawn back low on the right; **1.0** a long flat sweep across the front (130°); 1.1–1.5 the spade's weight carries him round.

**`spade_slam`:** 0.6 the spade raised high, blade down; **1.2** driven into the floor in front like digging (body 40° forward, right foot on the blade's shoulder); 1.3–1.8 he works it out of the ground.

**`bury_grab`:** 0.4 reaches forward with the left hand, 0.8 the hand closes (grab pose); **1.1** pushes down firmly (left arm 80° down, body 30° forward), as if planting something; 1.2–2.4 pats the ground twice with the spade (1.6, 2.0), polite, satisfied.

**`coffin_throw`:** 0.4 reaches back over his shoulder with both hands; 0.8 lifts the coffin overhead (coffin bone moves up and over); **1.2** throws it forward (the code hides `coffin` here and throws its own); 1.3–2.2 empty-handed, the coffin bone reappears at 2.2 (a new one: he has plenty).

**`open_the_graves`:** 0.5 strikes the spade on the ground three times (0.5, 0.9, 1.3); 1.6 raises the lantern high in the left hand; 2.5 back.

**`death` (7.0 s):** 0.5 leans on the spade, it holds him up; 2.0 sinks to his knees; 3.0 takes off the hat and holds it to his chest; **4.5** the last line: *"Dig me a good one, will you? Deep... and facing the sun."*; 5.5 lies back against his own coffin; hold. The code drops his Keepsake (the ledger).

## 8. Icons

In **Spec 101**: the **Grave-Key** and the **Gravedigger's Ledger** (Keepsake).

## 9. Done when

- [ ] Bone names exactly as in §5.1; the lantern always hangs straight down
- [ ] Reads as an old gravedigger (hat, coat, spade, coffin) from 40 blocks; not a reaper or skeleton
- [ ] Every length and hit time exact; glow only on eyes, spade edge and lantern
- [ ] Files named and placed as in §4; art guide §8 checklist ticked

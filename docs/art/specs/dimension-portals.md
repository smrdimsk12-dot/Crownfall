# Spec: Dimension portals and the eclipse sun

> Asset #95. Each custom dimension is entered through a **portal** gated by the previous tier's key item. This spec gives each one a **frame block** and an **animated portal surface**, in the same way as the Throne Gate portal (Spec 92), plus the **eclipse sun** that hangs over the Throne Realm.
> Read the Art guide first, and open your Throne Gate portal file: same format, same frame count.

## 1. What it is

| # | Dimension | Tier | Key item (Spec 30) | Frame material | Portal colours |
|---|---|---|---|---|---|
| 1 | The Verdant Reach | T3 | Knight's Seal | Ancientwood with glowcap moss (Spec 31) | Glowcap 2–5 and vine green 3–4, drifting leaves |
| 2 | The Emberforge Highlands | T4 | Shard of Wood | Basalt bricks with bronze bands (Spec 46) | Ember 2–5, rising sparks |
| 3 | The Sunken Kingdom | T5 | Shard of Fire | Coral stone with sea-glass (Spec 55) | Tide blue 2–5 and sea-glass 4–5, rising bubbles |
| 4 | The Hollow Necropolis | T6 | Shard of Water | Bone-brick with tomb slate (Spec 70) | Crypt teal 2–5 over tomb slate 1–2, slow mist |
| 5 | The Shattered Sky | T6 | Shard of Water | Sky marble with gold inlay (Spec 76) | Sky pale 3–5 and lightning 4–5, swirling wind |

The coder decides whether a dimension uses the portal or an entry ritual; paint all five anyway.

## 2. Frame blocks (16×16, `assets/textures/block/`)

For each dimension: `<dim>_portal_frame.png` (side) and `<dim>_portal_frame_top.png`. The frame is a **carved** version of the dimension's best stone: a 2-px border in its darker ramp, and in the middle the **key item's symbol** carved small (a seal, a leaf shard, a flame, a wave, a stone) so the player knows what opens it. Dims: `verdant`, `emberforge`, `sunken`, `necropolis`, `shattered_sky`.

## 3. Portal surfaces (animated)

`<dim>_portal.png`: **16×16 per frame, 16 frames stacked** (16×256) plus a `.png.mcmeta` with `"frametime": 2`, like vanilla's nether portal. Each must loop with no jump (frame 16 leads back to frame 1).

| Portal | Motion |
|---|---|
| Verdant | A slow green **swirl**, 3 small leaves drifting down across it |
| Emberforge | Orange **heat waves** rising, sparks floating up and fading out |
| Sunken | Blue **ripples** moving outward from the centre, bubbles rising |
| Necropolis | Teal **mist** rolling sideways, two faint lantern lights drifting |
| Shattered Sky | Pale **wind spirals** turning, one lightning flicker on frames 6–7 |

Rules: **no half-transparent pixels** (the game makes portals see-through itself). Every frame uses only its portal colours.

## 4. The eclipse sun (Throne Realm)

`assets/textures/environment/eclipse_sun.png`, **32×32** (vanilla's sun size): a **dark disc** (hollow steel 1–2, 16 px across) with a 2-px **ring of eclipse gold** 3–5 round it, and short rays (eclipse gold 2–3) fading out to the edges with solid and transparent pixels side by side. The rest transparent. It hangs still in the sky and never sets. After the Emperor is beaten, the code swaps it for `eclipse_sun_healed.png`: the same layout, the disc's right half cleared to **white-gold** 4–5 (the same healing as Spec 90's eclipse pendant).

## 5. Concept prompt

> Concept sheet of five magical portals in carved stone frames on a plain light background: a mossy ancient wood frame with a swirling green portal and drifting leaves; a black basalt frame with bronze bands and a glowing orange heat-wave portal with sparks; a coral stone frame with a rippling blue water portal and bubbles; an ivory stone and dark slate frame with a teal misty portal; a white marble frame with gold inlay and a pale blue wind-spiral portal with a lightning flicker. Also an eclipsed sun: a dark disc with a ring of warm gold light. Bright storybook fantasy style, pixel-art friendly. No skulls, no dragons, no text.

Save picks in `art/concepts/dimension_portals/`.

## 6. Files to make

| Files | Size | Folder |
|---|---|---|
| 10 frame textures (side + top × 5) | 16×16 | `assets/textures/block/` |
| 5 portal surfaces + 5 `.mcmeta` | 16×256 | `assets/textures/block/` |
| `eclipse_sun.png`, `eclipse_sun_healed.png` | 32×32 | `assets/textures/environment/` |
| A short screen recording or 3 screenshots of each portal playing in game | | `art/concepts/dimension_portals/` |

## 7. Done when

- [ ] Each portal reads as its dimension from across a room, and loops with no jump
- [ ] Each frame shows its key item's symbol
- [ ] The eclipse sun matches the Throne Realm blocks and the Emperor's chest eclipse
- [ ] Every colour from the ramps; no half-transparent pixels; files named as in §6; art guide §8 checklist ticked

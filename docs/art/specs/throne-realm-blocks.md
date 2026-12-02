# Spec: Throne Realm blocks (16 textures)

> Asset #91. The materials of the **last realm**: Caedmon's old capital, pulled out of the world when he swore his oath, now hanging under a **frozen eclipse**. Bruised purple stone, **hollow obsidian**, **throne gold** gone dark, and the **eclipse light** that leaks through every crack. Same rules as the other block packs: **read Spec 31 §2** (tile, quieter than items, no outline) and Spec 32 §2 (cross plants).
> Read the Art guide first. These are used by the Eclipse Throne arena (a later builders pack) and the Throne Realm's worldgen.

## 1. What it is

The Throne Realm is the old capital, frozen in the moment of the oath. It was a **beautiful, kind city**: you should still see that under the bruises.

| Material | What it is | Feel |
|---|---|---|
| **Throne stone** | The capital's building stone, once warm cream, now **bruised purple-grey** by the eclipse | Proud but sick |
| **Hollow obsidian** | Black-violet glassy rock that grows where the oath's emptiness touched the ground | Cold, empty, smooth |
| **Throne gold** | The capital's gold trim, **darkened** (crown gold gone dull), still showing the five-point crown | Faded glory |
| **Eclipse light** | The gold light that leaks from cracks and braziers (glow) | Warm, the only warm thing |
| **Ashen petals, oath-thorn** | Grey-violet petals that fall from nowhere, and a small black thorn plant | Quiet, sad |

**The throne style rule:** the capital loved **the crown and the sun**: decorate with **five-point crowns**, **sun rays** and **round arches**. In the Realm, every sun is **eclipsed** (a dark disc with a gold ring). Wherever it's cracked, **eclipse gold** light shows through.

## 2. New ramps

| Ramp | 1 darkest | 2 shadow | 3 base | 4 light | 5 highlight |
|---|---|---|---|---|---|
| Throne stone (bruised) | `#3A3040` | `#56485C` | `#76687A` | `#988A98` | `#BCB0B8` |
| Throne gold (darkened) | `#4A3418` | `#6E4E22` | `#94702E` | `#B89040` | `#D8B260` |

Hollow obsidian uses **Hollow steel** (black-violet) ramps 1–3 with **End violet** 4 for its glassy shine. Light uses **Eclipse gold** (Spec 84, glow). **Royal purple** (Spec 86) is allowed for the banners only.

## 3. Concept prompt

> Texture reference sheet of fantasy building materials from a fallen royal capital under a frozen eclipse, flat square tiles: cream stone bruised to a purple-grey, cut into large bricks; the same with cracks leaking warm gold light; a carved stone panel with a five-pointed crown; a carved eclipsed sun (a dark disc with a gold ring and rays); a stone column with a sun-ray pattern; black-violet glassy obsidian with a faint purple shine; dark old gold trim with a crown pattern; a gold brazier glowing warm; a royal purple banner with a gold crown; grey-violet falling petals; a small black thorny plant. Proud, sad, bruised purple and gold, storybook fantasy, pixel-art friendly, seamless tiles. No skulls, no bones, no dragons, no text.

Save picks in `art/concepts/throne_realm_blocks/`.

## 4. Every texture

All 16×16, in `assets/textures/block/`. Test every block on a 3×3 tile grid. Files with `_glow` are glow layers: paint only the light, everything else fully transparent.

### 4.1 Throne stone (7)

| File | Paint |
|---|---|
| `throne_stone.png` | Raw stone: throne stone ramps 3–4, soft **bruise** patches (ramp 2, round, blurred into ramp 3 with a dither), a few ramp-5 specks of the old cream. |
| `throne_stone_bricks.png` | **Large bricks** (2 rows of 16 × 8, offset 8), ramp-2 mortar, a ramp-5 top edge on each brick. |
| `cracked_throne_stone_bricks.png` | The same with 2 cracks (ramp 1) that **leak eclipse gold** (a 1-px eclipse gold 3–4 line inside each crack). |
| `cracked_throne_stone_bricks_glow.png` | Glow layer: only the gold in the cracks. |
| `chiseled_throne_stone.png` | A **five-point crown** carved in the middle (ramp 2 shadow line, ramp 5 edge), a round arch frame round it. |
| `eclipse_throne_stone.png` | An **eclipsed sun** carved in the middle: a dark disc (hollow steel 2, 6×6) with a 1-px **eclipse gold** ring and 8 short rays (ramp 2) round it. The ring glows (`eclipse_throne_stone_glow.png`). |
| `throne_stone_pillar.png` + `_top.png` | Column side: **sun rays** running up in long lines (ramp 2 and ramp 5 side by side), tiles top to bottom. Top: a round top with a small eclipse in the middle. |

### 4.2 Hollow obsidian (2)

| File | Paint |
|---|---|
| `hollow_obsidian.png` | Smooth glassy rock: hollow steel 1–3 in big flat facets, **one long End violet 4 shine** across the top-left facet, two thin violet 3 lines. No holes, no bubbles: it's **empty**, that's the point. |
| `polished_hollow_obsidian.png` | Cut into a clean **square tile** with a 1-px hollow steel 1 frame and a faint violet 4 corner shine. |

### 4.3 Throne gold (2)

| File | Paint |
|---|---|
| `throne_gold_block.png` | A **block of darkened gold**: throne gold ramps 2–4, a **row of five small crown points** (ramp 5 tips) across the middle, worn patches (ramp 2). |
| `throne_gold_trim.png` | A trim band for edges: throne stone on the top and bottom thirds, a **gold band** across the middle with a running **sun-ray** pattern (ramp 3 and 5). |

### 4.4 Light and banner (3)

| File | Paint |
|---|---|
| `eclipse_brazier.png` + `_top.png` + `_glow.png` | A short **gold brazier** block (like vanilla's campfire, but a solid bowl): throne gold sides with a crown band; the top a bowl of **eclipse fire** (eclipse gold 3–5, a dark centre pixel: even the fire is eclipsed). Glow: the fire and the top rim only. Marker `light:brazier` blocks use it. |
| `crown_banner.png` | A 16×16 banner texture (the coder maps it on a banner): **royal purple** 2–4, a gold **crown** (crown gold 3–5) in the upper middle, a torn bottom edge (three ragged points, transparent below). |
| `eclipse_lantern.png` | A lantern like vanilla's (same layout as `lantern.png`): a throne gold frame, eclipse gold light inside (glow: `eclipse_lantern_glow.png`). |

### 4.5 Plants (2)

Cross plants: paint them standing on the bottom edge, centred, background fully transparent.

| File | Paint |
|---|---|
| `ashen_petals.png` | A **carpet** (like vanilla's pink petals): scattered **grey-violet petals** (throne stone 4–5 with an End violet 3 edge), 3 px each, about 10, with gaps. Sad, not dead. |
| `oath_thorn.png` | A cross plant: a small **black thorny stem** (hollow steel 1–2) bent in a hook, three thorns, and at the tip **one tiny gold bud** (eclipse gold 4, glow: `oath_thorn_glow.png`). It's the oath: empty, with one last bit of warmth. |

## 5. Files to make

16 textures as listed in §4 (counting each `_top` as part of its block), plus 6 glow layers, all in `assets/textures/block/`. A test scene: build a 9×9 courtyard from them in Blockbench or in a creative world, screenshot it at night with the braziers lit, and save it in `art/concepts/throne_realm_blocks/`.

## 6. Done when

- [ ] Every block tiles on a 3×3 grid with no seams
- [ ] It reads as **a beautiful capital that has been bruised**, not as a dark evil castle: the old cream still shows in the specks, the crowns and suns are proud
- [ ] Eclipse gold is the only warm light; glow layers hold only the light
- [ ] Every colour from the ramps; no half-transparent pixels; files named as in §4; art guide §8 checklist ticked

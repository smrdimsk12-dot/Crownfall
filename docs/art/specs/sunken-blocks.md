# Spec: Sunken Kingdom blocks and plants (18 textures)

> Asset #55. The materials of drowned Port Halcyon: **drowned marble**, **coral stone**, **sea-glass**, and the sea's own plants (**glowing kelp**, **sea anemones**, **barnacle crust**). Same rules as the other block packs: **read Spec 31 §2** (tile, quieter than items, no outline) and Spec 32 §2 (cross plants).
> Read the Art guide first. Uses the Sunken Kingdom ramps (Spec 50) and sea blue (Spec 53).

## 1. What it is

The design bible: *"The Sunken Kingdom: bright turquoise, clear water. Coral stone, sea-glass, drowned marble. Sunlit shallows, glowing kelp."*

| Material | What it is | Feel |
|---|---|---|
| **Drowned marble** | The city's white-blue marble, now **softened by the sea**: rounded edges, barnacle crust in the corners | Bright, gentle, a little worn |
| **Coral stone** | Coral that grew so thick it turned to stone: pink-orange, full of little holes | Warm, organic |
| **Sea-glass** | Glass the sea polished smooth and frosted, in pale cyan: the city's windows and the Drowned King's dome | Soft, glowing |
| **Glowing kelp, anemones, barnacles** | The plants and creatures on everything | Alive, bright |

**The Halcyon style rule:** the city was **cheerful and nautical**: rope patterns, wave scrolls and **stars** (sailors navigate by them). Use **rope twists** and **wave curls** as decoration, never anything spiky.

## 2. New ramp

| Ramp | 1 | 2 | 3 | 4 | 5 |
|---|---|---|---|---|---|
| Drowned marble | `#6A8288` | `#8CA4AA` | `#B0C6CA` | `#D0E0E2` | `#EAF4F4` |

## 3. Concept prompt

> Texture reference sheet of fantasy building materials from a beautiful drowned seaside city, flat square tiles: pale blue-white marble softened by the sea with rounded edges; marble bricks with barnacles in the corners; a carved marble panel with a wave scroll and a star; a marble column with a twisted rope pattern; pink-orange coral stone full of small holes; frosted pale cyan sea-glass; glowing kelp strands; colourful sea anemones; a crust of barnacles. Bright, gentle, nautical, storybook fantasy, pixel-art friendly, seamless tiles. No text.

Save picks in `art/concepts/sunken_blocks/`.

## 4. Every texture

All 16×16, in `assets/textures/block/` (`assets/` = `custom-mod/src/main/resources/assets/crownfall/`). Test every block on a 3×3 tile grid.

### 4.1 Drowned marble (7)

| File | Paint |
|---|---|
| `drowned_marble.png` | Raw marble: drowned marble ramps 3–4, soft **sea-blue veins** (sea blue ramp 4, Spec 53) running in gentle waves, a few ramp-5 smooth patches (polished by water). |
| `drowned_marble_bricks.png` | Long bricks (2 rows of 8 × 8, offset 4) with **rounded** corners (worn by the sea: the corner pixel ramp 2 and the next one ramp 3), ramp-2 mortar. |
| `barnacled_drowned_marble_bricks.png` | The bricks with **barnacle crust** (barnacle ramps 2–4, round 2×2 clusters with a ramp-1 dot) in the mortar lines and corners, about 25 %. |
| `chiseled_drowned_marble.png` | A carved panel: a 1-px **rope-twist** border (ramp 2 and 4 alternating diagonals) and in the middle a **wave scroll** curling round a small **star** (5 points, ramp 5). |
| `drowned_marble_pillar.png` | Column side: smooth marble with a **rope pattern** spiralling round it (a twisted rope: ramp 2 and 4 diagonal stripes, 2 px wide). Tiles top to bottom. |
| `drowned_marble_pillar_top.png` | A round top: a circle with a rope border and a star in the middle. |
| `drowned_marble_tiles.png` | A floor of small square tiles in a **checker** of marble ramp 4 and **sea blue** ramp 3 (the harbour's plaza floor), soft worn edges. |

### 4.2 Coral stone (3)

| File | Paint |
|---|---|
| `coral_stone.png` | Coral ramps 2–4, **full of little holes** (1–2 px pits in ramp 1–2), lumpy, polyp dots (ramp 5) here and there. |
| `coral_stone_bricks.png` | Coral stone cut into rough bricks (irregular, rounded), the holes still showing. |
| `polished_coral_stone.png` | Smooth: coral ramps 3–4 with soft swirls (ramp 5 lines), a 1-px border. |

### 4.3 Sea-glass (3)

| File | Paint |
|---|---|
| `sea_glass.png` | A **frosted** glass block: sea-glass ramps 3–5, **not see-through** (no transparent pixels: it's frosted), soft lighter patches like light coming through, a 1-px ramp-2 frame. The coder makes it give off a little light. |
| `sea_glass_pane.png` | A **see-through** pane for windows and the dome: a 1-px frame (sea-glass ramp 2) and the middle **fully transparent** except a few frosted spots (ramp 4–5, in 3–4 small clusters) so it reads as glass. |
| `sea_glass_pane_top.png` | The pane's thin edge: a 2-px-wide strip down the middle in sea-glass ramp 3–4 (look at vanilla's `glass_pane_top.png` for the layout), the rest transparent. |

### 4.4 Plants and crust (5)

Cross plants: paint them standing on the bottom edge, centred, background fully transparent.

| File | Paint |
|---|---|
| `glowing_kelp.png` | The **top end** of a kelp strand (like vanilla's kelp, a separate texture): a wavy stem (vine green ramp 3) with long leaves, and **glowing pods** (2×2 round, sea-glass 4–5) every 4 px. |
| `glowing_kelp_plant.png` | The **middle** part: the same stem and leaves, the pods, **tiles top to bottom**. |
| `glowing_kelp_glow.png` | **Only the pods** of both kelp textures (paint them in one 16×16 with the pods of the middle part; the coder uses it for both). |
| `sea_anemone.png` | A cross plant: a short stalk (coral ramp 2) with a **crown of tentacles** fanning up and out (8–10 thin 1-px tentacles, coral ramps 3–5, the tips ramp 5). Cute and soft (round tips). |
| `barnacle_crust.png` | A **carpet-like** layer that grows on any surface (like glow lichen): mostly **transparent**, with clusters of barnacles (barnacle ramps, round 2×2 and 3×3, each with a ramp-1 centre dot) spread over about 40 % of the square. |

That's **18 files**.

## 5. Test and review

1. A 3×3 tile test sheet of every block.
2. A mock-up or in-game wall **underwater** (the colours look bluer underwater: check it there): a **house front** of the drowned city 7 wide × 6 tall: marble bricks (some barnacled), a door with a chiseled panel over it, two pillars, a sea-glass pane window, a coral stone base, barnacle crust on the walls, kelp and anemones in front.
3. Next to the Verdant Reach and Emberforge walls: three kingdoms that don't look alike (curves and leaves; squares and knots; waves, rope and stars).

## 6. Files to deliver

| File | Folder |
|---|---|
| The 18 textures in §4, named exactly | `assets/textures/block/` |
| `sunken_blocks_tiles.png` and the underwater wall screenshots | `art/review/` |

## 7. Done when

- [ ] Every block tiles without seams; the kelp middle tiles top to bottom
- [ ] Nautical and gentle (rope, waves, stars; rounded, worn edges), clearly different from the other two kingdoms
- [ ] Sea-glass block frosted (no transparency), the pane see-through; plants on fully transparent backgrounds
- [ ] Ramp colours only; no half-transparent pixels; 18 files named as in §4; art guide §8 checklist ticked

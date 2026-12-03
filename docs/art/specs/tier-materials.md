# Spec: Tier materials and ores

> Asset #93. The **raw materials** every tier's gear is crafted from: one ingot (or crystal) per tier, a few raw ores, and four ore blocks for the custom dimensions. Pure 16×16 pixel art. The recipes and loot tables need these, and they are the most-looted items in the game, so they must read instantly.
> Read the Art guide first, and lay the tier armor icons (Specs 1, 11, 27, 47, 56, 77, 86, 88) beside you: **each material uses its own armor's ramp**.

## 1. What it is

| # | Item ID | Tier | What it is | Ramp |
|---|---|---|---|---|
| 1 | `squires_steel_ingot` | T1 | Plain steel bar, a little uneven | Squire steel 2–5 |
| 2 | `knightsteel_ingot` | T2 | Bright polished bar, the **T2 shine line** | Knightsteel 2–5 |
| 3 | `twilight_silver_ingot` | T3 | Silver bar with a **wood-grain** swirl (the T3 rule) | Twilight silver 2–5, vine green 3 |
| 4 | `heartwood_plank_bundle` | T3 | Three short heartwood planks tied with a vine (Wildwood-Bound's wood) | Heartwood 2–5, vine green 3–4 |
| 5 | `raw_ember_ore` | T4 | A lump of black rock with orange veins | Basalt 2–4, ember 3–4 |
| 6 | `emberforged_ingot` | T4 | Dark steel bar with a **glowing seam** down the middle (the T4 rule) | Emberforged steel 2–5, ember 4–5 |
| 7 | `sunforged_ingot` | T5 | A gold bar with **3 short rays** on its top face (the T5 rule) | Sunforged gold 2–5 |
| 8 | `skyglass_shard` | T5 | A pointed pale-cyan crystal, 3 facets | Skyglass 2–5 |
| 9 | `raw_abyssal_iron` | T6 | A dark lump with **teal flecks** | Abyssal iron 1–4, crypt teal 4 |
| 10 | `abyssal_ingot` | T6 | A dark bar in **two layers** (the T6 rule), a teal underline | Abyssal iron 2–5, crypt teal 3–4 |
| 11 | `crownsteel_ingot` | T7 | A purple bar with a **gold filigree curl** and the **five gem pixels** in order on its face | Royal purple 2–5, crown gold 3–5 |
| 12 | `eternium_ingot` | T8 | A smooth pale bar, the **prism** edge on its top outline | White-gold 2–5, prism |
| 13 | `eternium_dust` | T8 | A small pile of pale sparkling dust (dropped by the Emperor and Ascension floors) | White-gold 3–5, 3 prism specks |
| 14 | `lantern_fish_bucket` | T5 | A vanilla-style **water bucket** (copy vanilla's bucket outline) with a small **teal lantern-fish** inside, its bulb a 1-px glint above the water (Spec 54) | Squire steel 2–5, tide blue 3–4, sea-glass 4–5 |

**Ingot shape (all bars):** the vanilla-ingot angle, a trapezoid about 12×6 seen from above-left, a lighter top face, a darker front face, a 1-px ramp-1 outline. **Same outline for every bar** (copy your T1 bar and repaint), so a row of them reads as one ladder.

## 2. Ore blocks (16×16, `assets/textures/block/`)

Each one is the dimension's own stone (Specs 46, 55, 70, 76) with the ore set into it. Tile-test on 3×3. Ore spots are **4–6 small clusters**, never one big blob, and they must not form stripes when tiled.

| File | Stone | Ore |
|---|---|---|
| `ember_ore.png` (+ `_glow.png`) | Basalt (Spec 46) | Orange **veins** of ember 3–5; glow layer = the veins |
| `sea_glass_ore.png` | Drowned marble (Spec 55) | Rounded **sea-glass pebbles** (sea-glass 3–5) |
| `abyssal_iron_ore.png` (+ `_glow.png`) | Tomb slate (Spec 70) | Dark iron chunks (abyssal iron 2–4) with **teal flecks** (crypt teal 4, glow) |
| `skyglass_ore.png` | Cloudstone (Spec 76) | Pointed **skyglass crystals** (skyglass 3–5) poking out of the holes |

Plus a storage block for each ingot (`<ingot>_block.png`, 8 files for items 1, 2, 3, 6, 7, 10, 11, 12): a 2×2 grid of the bar's top face, the tier's rule repeated once in the middle. Keep them quieter than the items.

And two **raw ore blocks** like vanilla's raw iron block: `raw_ember_ore_block.png` (lumps of basalt with ember veins packed together) and `raw_abyssal_iron_block.png` (dark lumps with teal flecks). A storage block for skyglass, `skyglass_block.png`: packed crystals, the same facets as item 8.

## 3. Concept prompt

> Item concept sheet on a plain light background: eight metal ingots in a row from humble to legendary, all the same shape: plain grey steel, bright polished steel with a shine line, silver with a wood-grain swirl, dark steel with a glowing orange seam, gold with three small sun rays, dark iron with a teal line, royal purple with a gold filigree curl and five tiny coloured gems, pale white-gold with a thin pastel rainbow edge. Also a pale cyan crystal shard, a bundle of three planks tied with a vine, a lump of black rock with orange veins, a dark rock with teal flecks, a small pile of pale sparkling dust. Bright storybook fantasy style, pixel-art friendly. No text.

Save picks in `art/concepts/tier_materials/`.

## 4. Files to make

| Files | Size | Folder |
|---|---|---|
| The 14 items in §1 | 16×16 | `assets/textures/item/` |
| 4 ore blocks (+ 2 glow layers), 8 ingot blocks, 2 raw ore blocks, the skyglass block | 16×16 | `assets/textures/block/` |
| Review sheet `materials_sheet.png` (×8): the 8 bars in tier order, then the rest | | `art/concepts/tier_materials/` |

## 5. Done when

- [ ] The eight bars share one outline and read as a ladder from T1 to T8 at 1×
- [ ] Each material matches its armor's colours and look rule
- [ ] Ore blocks tile with no stripes; storage blocks are quieter than the items
- [ ] Every colour from the ramps; no half-transparent pixels; files named as in §4; art guide §8 checklist ticked

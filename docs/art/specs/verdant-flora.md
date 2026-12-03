# Spec: Verdant Reach plants (leaves, flowers, mushrooms, vines)

> Asset #32. The living things that make the Reach feel magical: **ancientwood leaves and sapling**, the **starbloom** flower, the **glowcap mushroom** (small and giant), **willow vines** and the **silverfern**. Mostly flat "cross" plants (two crossed planes, like vanilla flowers), plus three giant-mushroom block textures. Do it after Spec 31.
> Read the Art guide first, and §2 of Spec 31 (how block textures are different).

## 1. What it is

| # | Plant | How it's drawn in game | Textures |
|---|---|---|---|
| 1 | **Ancientwood leaves** | A full leaf block (like oak leaves) | `ancientwood_leaves.png` |
| 2 | **Ancientwood sapling** | Cross plant | `ancientwood_sapling.png` |
| 3 | **Starbloom** | Cross plant (a flower; also goes in pots) | `starbloom.png` |
| 4 | **Glowcap mushroom** | Cross plant (small, gives off light) | `glowcap_mushroom.png` |
| 5 | **Giant glowcap** | Blocks, like vanilla huge mushrooms | `glowcap_cap_block.png`, `glowcap_stem.png`, `glowcap_inside.png` |
| 6 | **Willow vines** | Hanging cross plant, two parts (like cave vines) | `willow_vines.png` (the end), `willow_vines_plant.png` (the middle part) |
| 7 | **Silverfern** | Two-block-tall cross plant (like a large fern) | `silverfern_top.png`, `silverfern_bottom.png` |

That's **11 textures**, all 16×16, in `assets/textures/block/`.

## 2. Rules for cross plants

1. A cross plant is drawn as **two crossing flat planes**, so the texture is seen **from the side**. Paint the plant standing up, its base at the **bottom edge** (y 15), the background **fully transparent**.
2. Keep the plant **centred** (it's seen from every angle) and use most of the height: a flower about 10–12 px tall, a sapling about 13.
3. Lit from the top: the top of each leaf or petal lighter.
4. No half-transparent pixels. No glow textures (the coder makes the glowcap and starbloom give off light: paint them bright).

## 3. Concept prompt

> Botanical concept sheet of magical plants from an ancient elven forest, side views on a plain light background: a small glowing cyan mushroom with a round cap and a pale stem; a giant version the size of a tree; a delicate star-shaped flower with five pale silver-white petals and a soft cyan centre; long hanging willow-like vines with small narrow leaves; a tall fern with silvery-green fronds; a sapling of an ancient tree with three leaves; a branch of dense leaves, green with a few golden ones. Gentle, magical, storybook fantasy, pixel-art friendly. No text.

Save picks in `art/concepts/verdant_flora/`.

## 4. Every texture

| File | Paint |
|---|---|
| `ancientwood_leaves.png` | A dense leaf block, **tiles**: clusters of small willow-shaped leaves (willow leaf ramps 2–4, a ramp-5 tip on the top-lit leaves), about **10 % golden leaves** (autumn leaf ramp 4, from Spec 21) scattered, and 8–12 **fully transparent** pixels as holes between clusters. The game does **not** tint these leaves: the colours you paint are the colours in game. |
| `ancientwood_sapling.png` | A short ancientwood trunk (bark ramps 3–4, 2 px wide, 7 px tall) with 3 branches, each ending in a cluster of 3–4 willow leaves. One leaf golden. |
| `starbloom.png` | A slim stem (vine green ramp 3) with 2 narrow leaves, and on top a **five-pointed star flower** 7 px across: petals in Twilight silver ramps 4–5 (silver-white), the **centre glowcap ramp 4–5** (2×2). Lean the flower head a little toward the viewer: make the petals of the lower half shorter. |
| `glowcap_mushroom.png` | Two mushrooms, one big and one small, side by side: pale stems (elven marble ramps 4–5), **round caps** in glowcap ramps 3–5 with a ramp-5 top and 2–3 dark spots (glowcap ramp 2). The big one about 8 px tall. |
| `glowcap_cap_block.png` | The **outside** of the giant mushroom cap (used on every outside face of a cap block). Glowcap ramps 3–4, with **pale spots** (ramp 5, 2×2 to 3×3, 4–5 of them) placed so they don't line up when tiled. Tiles. |
| `glowcap_stem.png` | The giant mushroom's **stem**: elven marble ramps 3–5 (pale), soft vertical ridges, a faint cyan tint at the top (2 glowcap ramp-4 pixels). Tiles. |
| `glowcap_inside.png` | The **inside** of the cap (seen from below): **gills** as radiating lines, glowcap ramps 2–3. Tiles. |
| `willow_vines_plant.png` | The **middle** of a hanging vine: 2–3 thin strands (vine green ramp 3) hanging straight down with small narrow leaves (willow leaf ramps 3–4) every 2–3 px. Tiles **top to bottom** (strands continue from the top edge to the bottom edge in the same columns). |
| `willow_vines.png` | The **end** of a vine: the same strands, joining at the top, getting shorter, ending in **leaf tips** at different heights (ends at y 8–13). |
| `silverfern_bottom.png` | The lower half of a tall fern: 4–5 **fronds** rising from the base, each a curving stem with small paired leaflets, **silvery green** (willow leaf ramps 3–4 with Twilight silver ramp-4 tips). Fronds continue off the **top edge**. |
| `silverfern_top.png` | The upper half: the fronds continuing from the bottom edge and **curling over** at the top (the tips arch outward and down, like fiddleheads). |

## 5. Test and review

1. A **review sheet** at 8×: all 11 textures.
2. A mock-up or in-game screenshot of a **small glade**: glowcap moss floor (Spec 31), 4 starblooms, 3 glowcap mushrooms, 2 silverferns, a sapling, a giant glowcap (5 tall, cap 5×5) and willow vines hanging 4 blocks from an ancientwood branch with leaves. At **night** too: it should look magical.

## 6. Files to deliver

| File | Folder |
|---|---|
| The 11 textures in §4, named exactly | `assets/textures/block/` |
| `verdant_flora_review.png`, the glade screenshots (day and night) | `art/review/` |

## 7. Done when

- [ ] Leaves, cap, stem and inside tile without seams; the vine middle tiles top to bottom; the fern halves join
- [ ] Cross plants stand on the bottom edge, centred, background fully transparent
- [ ] The glade looks magical at night (bright glowcap and starbloom paint)
- [ ] Every colour from the ramps; no half-transparent pixels; 11 files named as in §4; art guide §8 checklist ticked

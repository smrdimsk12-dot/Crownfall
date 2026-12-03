# Spec: Endgame icons, title badges and the Throne Gate (T8)

> Asset #92. The **last art job** in the plan: the items and badges of the endgame. **Ascension cores** (the T8 upgrade item), the **Throne Gate** pieces and its portal, and nine **title badges** (one per tier, shown in the Chronicle and next to names). Mostly 16×16 pixel art, plus one portal texture.
> Read the Art guide first, and the Quest and HUD icons spec (the realm icons) for the badge frame style.

## 1. What it is

From the story (Act VIII): the player **assembles the Throne Gate** to reach the Throne Realm. After the Emperor, **Ascension** begins: endless floors, Ascension variants of every boss, and **Ascension cores** that make Eternium stronger.

| # | Item / texture ID | What it is |
|---|---|---|
| 1–5 | `ascension_core_1` … `ascension_core_5` | Ascension cores, five grades (the code stacks them in Eternium) |
| 6–9 | `throne_gate_keystone`, `throne_gate_arch`, `throne_gate_seal`, `throne_gate_heart` | The four Throne Gate pieces the player assembles |
| 10 | `throne_gate_portal` | The animated portal surface (16×16 frames) |
| 11–19 | `title_peasant` … `title_legend` | Nine title badges, T0 to T8 |
| 20 | `title_ascended` | The Ascended badge (with a number drawn by the code) |

## 2. The family look

1. **Ascension cores:** a **pale crystal** (white-gold and prism) that grows from a **small spark** to a **full star**. Grade 1 is plain, grade 5 is the brightest. Never a skull, eye or heart.
2. **Throne Gate pieces:** **throne stone** and **throne gold** (Spec 91), each with one **eclipse** mark that will "heal" when the gate is whole.
3. **Title badges:** a round **medallion** (12×12) in **one fixed frame**, each tier's own material inside and its own symbol. Read at 16×16 and at 8×8 (the code draws them small next to names).
4. Glint pixels: cores white-gold 5, gate pieces eclipse gold 5, badges ramp 5 of the tier's metal.

## 3. Concept prompt

> Item concept sheet on a plain light background: five pale glowing crystals growing from a tiny spark to a bright eight-pointed star, white-gold with a thin pastel rainbow edge (rose, peach, mint, sky, lilac); four pieces of a stone and gold gate (a keystone with a crown, an arch piece with sun rays, a round seal with an eclipsed sun, a gold heart-shaped core with an eclipse); a swirling portal of dark violet and warm eclipse gold light; a row of nine round medallion badges from humble to legendary: a wooden one with a wheat sheaf, an iron one with a squire's shield, a steel one with a sword, a wood-and-vine one with a cross, a glowing ember one with a hammer, a gold one with a sun, a dark teal one with a tower, a purple-and-gold one with a crown, a pale white-gold one with an eight-pointed star. Bright storybook fantasy style, simple readable shapes, pixel-art friendly. No skulls, no wings, no halos, no dragons, no text.

Save picks in `art/concepts/endgame_icons/`.

## 4. Ascension cores (5 icons)

All 16×16, centred, a 1-px white-gold 1 outline.

| Icon | Must show |
|---|---|
| `ascension_core_1` | A small **rough crystal** (5×7), white-gold 3–4, one prism pixel (rose), a spark (1 white-gold 5 pixel) inside |
| `ascension_core_2` | The same crystal 6×8, two prism pixels (rose, peach), the spark now a plus shape (3×3) |
| `ascension_core_3` | 7×9, cut faces (a ramp-5 facet line), three prism pixels (to mint), a small 4-point star inside |
| `ascension_core_4` | 8×10, smooth faces, four prism pixels (to sky), a 5×5 **8-point star** inside |
| `ascension_core_5` | 9×11, the full **prism edge** all round in order, a bright 8-point star filling the middle, 4 tiny sparkle pixels outside it |

Each grade must be **clearly bigger and brighter** than the one before, laid in a row.

## 5. Throne Gate (4 pieces + portal)

| Icon | Must show |
|---|---|
| `throne_gate_keystone` | A wedge-shaped **keystone** (10×10, throne stone) with a small **five-point crown** carved on its face (throne gold), one eclipse gold crack |
| `throne_gate_arch` | A curved **arch piece** (12×8, throne stone) with **sun rays** in throne gold along it |
| `throne_gate_seal` | A round stone **seal** (10×10) with an **eclipsed sun** in the middle (a dark disc, an eclipse gold ring) |
| `throne_gate_heart` | A **gold heart-shaped core** (9×9, throne gold 2–5) with a small eclipse on it and **five gem pixels** in the shard order round it: the five shards fitted in |

`throne_gate_portal.png` (in `assets/textures/block/`): an **animated** portal surface like vanilla's nether portal: **16×16 per frame, 16 frames stacked** (16×256 PNG) plus a `.mcmeta` with `frametime 2`. Paint a slow **spiral** of hollow steel 2–3 and End violet 3–4 turning clockwise, with **eclipse gold** 3–5 sparks drifting toward the centre; the centre is a dark disc with a gold ring (the eclipse) that stays still. Frame 16 must lead smoothly back to frame 1.

## 6. Title badges (10 icons)

Every badge uses **the same frame**: a round medallion 12×12, a 1-px rim in the tier's metal ramp 2 with a ramp-4 top-left highlight, the inside in the tier's material, the symbol centred (about 6×6), simple enough to read at 8×8.

| Icon | Tier | Material | Symbol |
|---|---|---|---|
| `title_peasant` | T0 Peasant | Plain wood | A **wheat sheaf** |
| `title_squire` | T1 Squire | Squire's Steel (Spec 1) | A small **kite shield** |
| `title_knight` | T2 Knight | Knightsteel (Spec 11) | An upright **sword** |
| `title_templar` | T3 Templar | Wildwood (Spec 27) | A **leaf** cross |
| `title_champion` | T4 Champion | Emberforged (Spec 47), a glow pixel allowed | A **hammer** with a spark |
| `title_paladin` | T5 Paladin | Sunforged (Spec 56) | A **sun** with rays |
| `title_warlord` | T6 Warlord | Abyssal (Spec 77) | A **tower** with a teal window |
| `title_crownbearer` | T7 Crownbearer | Crownsteel (Spec 86) | A **crown** with five gem pixels |
| `title_legend` | T8 Legend | Eternium (Spec 88) | An **8-point star**, a prism rim |
| `title_ascended` | Ascension | Eternium, the rim **twice as wide** in prism | The 8-point star with **a small gap at the bottom** where the code draws the Ascension number |

## 7. Files to make

| Files | Size | Folder |
|---|---|---|
| 5 cores, 4 gate pieces, 10 badges (IDs in §4–§6) | 16×16 | `assets/textures/item/` (badges in `assets/textures/gui/titles/`) |
| `throne_gate_portal.png` + `.png.mcmeta` | 16×256 | `assets/textures/block/` |
| Review sheet `endgame_sheet.png` (×8): the cores in a row, the gate pieces, the ten badges in a row | | `art/concepts/endgame_icons/` |

## 8. Done when

- [ ] The five cores grow clearly from spark to star, left to right
- [ ] The ten badges share one frame and read at 8×8 (check with a zoomed-out screenshot); each tier's badge matches its armor
- [ ] The gate heart has the five gems in order; the portal loops without a jump
- [ ] Every colour from the ramps; no half-transparent pixels; files named and placed as in §7; art guide §8 checklist ticked

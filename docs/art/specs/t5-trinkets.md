# Spec: T5 trinkets (8 icons)

> Asset #59. Eight 16×16 icons for the **Paladin** tier: four **holy** trinkets from the Church of the Sun and the sky realms, and four **sea** trinkets from the Sunken Kingdom. A quick pixel-art job between the bigger models.
> Read the Art guide first, and lay your T1–T4 trinket sheets next to these: T5 should be the brightest row.

## 1. What it is

| # | Item ID | Slot | Where it comes from | What it does (draft) |
|---|---|---|---|---|
| 1 | `dawnstone_ring` | Ring | Crafted (Sunforged gold + skyglass) | +2 armor, +1 armor toughness |
| 2 | `paladins_vow` | Necklace | Church of the Sun quest | Heal nearby allies a little when you kill an undead |
| 3 | `sunlit_censer` | Charm | Sky realm shrines | Undead near you are slowed |
| 4 | `skyglass_feather` | Charm | Sky realm loot | Slow falling while sneaking in the air |
| 5 | `halcyon_signet` | Ring | Drowned barracks loot | +20 % swim speed |
| 6 | `admirals_compass` | Charm | The Drowned Throne loot | Points to the nearest structure you haven't explored |
| 7 | `pearl_of_breath` | Necklace | Lantern-fish schools (rare) | Longer breath underwater |
| 8 | `rope_knot_belt` | Belt | Crafted (rope + sea-glass) | Knockback resistance in water |

## 2. The family look

1. **Holy (1–4):** Sunforged gold and white (holy stone), skyglass gems with their sparkle pixel, **ray patterns** on the gold (Spec 56's rule). Clean and symmetrical.
2. **Sea (5–8):** sea-glass, verdigris brass, rope, pearls (linen 4–5 with a sea-glass 5 sparkle), **wave and star** motifs (Spec 55's Halcyon style).
3. Every one has **one sparkle pixel** (ramp 5): T5 is the tier of light.
4. Size rules as always: inside about 12×12 (rings smaller), centred, 1-px ramp-1 outline of the main material.

## 3. Concept prompt

> Item concept sheet, eight small fantasy trinkets on a plain light background: a gold ring with a pale sky-cyan crystal and tiny sun rays; a white and gold pendant shaped like a sun on a fine chain; a small gold censer with a cyan crystal; a feather made of pale sky-cyan glass; a sea-glass signet ring with a little ship; an old brass compass with a star rose, green with age; a single pearl on a cord; a belt of knotted rope with a sea-glass buckle. Radiant and nautical, bright storybook fantasy style, simple shapes, pixel-art friendly. No skulls, no runes, no dragons, no text.

Save picks in `art/concepts/t5_trinkets/`.

## 4. The icons

| Icon | Must show |
|---|---|
| `dawnstone_ring` | A gold ring, a **skyglass** stone (2×2) with tiny gold rays round it |
| `paladins_vow` | A **sun pendant** (white enamel disc, gold rays, skyglass centre) on a fine gold chain drawn as a curve |
| `sunlit_censer` | A small round **gold censer** on a short chain, a skyglass window, 2 pale smoke pixels (holy stone 5) above |
| `skyglass_feather` | A long **feather** of skyglass ramps 2–5, a gold quill tip |
| `halcyon_signet` | A **sea-glass** signet ring, a tiny **white ship** on its face (Spec 53's badge, 3×2) |
| `admirals_compass` | A round **brass** compass (verdigris on the edges), a **star rose** inside, the needle coral red |
| `pearl_of_breath` | One **pearl** (3×3, with the sparkle) on a thin cord loop, a tiny bubble beside it |
| `rope_knot_belt` | A coil of **knotted rope** (linen ramps 2–4) with a **sea-glass** buckle |

## 5. Files to make

All 16×16 PNG, transparent background, in `assets/textures/item/`: the 8 item IDs in §1.

Plus a review sheet `t5_trinkets_sheet.png` (×8): five rows, **T1 to T5** (earlier sheets on top), in `art/concepts/t5_trinkets/`.

## 6. Done when

- [ ] T5 is the brightest row; holy (gold, white, skyglass) and sea (sea-glass, brass, rope, pearl) read as two halves of one tier
- [ ] One sparkle pixel on each
- [ ] Every colour from the ramps; no half-transparent pixels; 8 files named as in §1; art guide §8 checklist ticked

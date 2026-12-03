# Spec: T7 and T8 trinkets (8 icons)

> Asset #90. The last eight trinket icons: four **royal** ones for the Crownbearer (T7) and four **legendary** ones for the Legend (T8). A quick pixel-art job.
> Read the Art guide first, and lay your T1–T6 trinket sheets next to these.

## 1. What it is

| # | Item ID | Tier | Slot | Where it comes from | What it does (draft) |
|---|---|---|---|---|---|
| 1 | `crownbearers_signet` | T7 | Ring | Crafted (Crownsteel + all five shard dusts) | +2 to every stat point |
| 2 | `shard_rosary` | T7 | Necklace | Siege Warlord loot | +5 % damage for each different element you hit in 10 s |
| 3 | `heralds_seal` | T7 | Charm | Void Sovereign drop | Ender pearls cost no hunger and no damage |
| 4 | `agnes_thimble` | T7 | Charm | Left in the Witch-Queen's lair after she is beaten | Potions last 25 % longer |
| 5 | `eternium_band` | T8 | Ring | Crafted (Eternium + an Ascension core) | +1 to every stat for each Ascension core worn |
| 6 | `eclipse_pendant` | T8 | Necklace | The Hollow Emperor's drop | Darkness and blindness can't touch you |
| 7 | `elowens_ribbon` | T8 | Charm | Given by Elowen at the end | Respawn with full health and 10 s of Regeneration |
| 8 | `colossus_heartstone` | T8 | Belt | Gilded Colossus drop | Knockback immunity while standing still |

## 2. The family look

1. **T7 (1–4):** royal purple and crown gold, **filigree** curls, and the **five shard gems** (wood, fire, water, stone, sky) wherever five fit (Spec 86's rule). Proud and warm.
2. **T8 (5–8):** white-gold, the **prism** edge (rose, peach, mint, sky, lilac in order), a tiny **eight-point star** (Spec 88's rule). Calm and pale.
3. Every one has **one glint pixel**: crown gold 5 for T7, white-gold 5 for T8.
4. Size rules as always: inside about 12×12 (rings smaller), centred, 1-px ramp-1 outline of the main material.

## 3. Concept prompt

> Item concept sheet, eight small fantasy trinkets on a plain light background: a gold signet ring with a purple face and five tiny coloured gems in a row (green, orange, sea-green, grey, sky blue); a string of five round coloured beads with a small gold crown charm; a heavy purple wax seal with a gold herald's horn pressed into it on a cord; a worn brass sewing thimble on a green thread; a pale white-gold ring with a thin pastel rainbow edge; a pendant of a gold sun ring around a dark disc, healing into light on one side; a short pale knitted ribbon tied in a bow with a tiny carved wooden bird charm; a smooth gold stone heart in a pale sling. Half proud purple and gold, half pale and calm with soft pastel shimmer, bright storybook fantasy style, simple shapes, pixel-art friendly. No skulls, no wings, no halos, no dragons, no text.

Save picks in `art/concepts/t7_t8_trinkets/`.

## 4. The icons

| Icon | Must show |
|---|---|
| `crownbearers_signet` | A **crown gold** band, a flat **royal purple** face (4×3) with the **five gem pixels** in a row, one filigree curl on the shoulder |
| `shard_rosary` | A loop of **five round beads** (2×2 each) in the shard colours in order, joined by gold links, a tiny **gold crown** charm (3×2) hanging at the bottom |
| `heralds_seal` | A round **wax seal** (6×6, royal purple 2–4, a lumpy edge) with a gold **horn** pressed into it, hanging from a short cord (Spec 83's herald) |
| `agnes_thimble` | A small worn **brass thimble** (5×5, dotted top), a loop of **green thread** round it, a dent on one side. Kind, not scary (Spec 80) |
| `eternium_band` | A thin **white-gold** ring, the **prism** colours running round its outer edge, a 1-px star glint on top |
| `eclipse_pendant` | A round pendant (7×7): an **eclipse gold** ring round a **dark disc**, the disc's right half cleared to white-gold (the sun coming back), on a white-gold chain |
| `elowens_ribbon` | A short **ribbon** of her shawl's knitted white-gold (white-gold 3–4, Spec 85) tied in a bow, a tiny carved-wood **bird** charm (3×2, her bird) at the knot |
| `colossus_heartstone` | A smooth **gold heart-shaped stone** (6×6, Sunforged gold with a skyglass heart pixel, Spec 81) in a pale linen sling with a white-gold buckle, one prism pixel on the buckle |

## 5. Files to make

All 16×16 PNG, transparent background, in `assets/textures/item/`: the 8 item IDs in §1.

Plus a review sheet `t7_t8_trinkets_sheet.png` (×8): eight rows, **T1 to T8** (earlier sheets on top), in `art/concepts/t7_t8_trinkets/`.

## 6. Done when

- [ ] T7 (purple, gold, five gems) and T8 (pale, prism, star) read as two clearly different tiers
- [ ] The five gems always in the same order; the prism colours always in the same order
- [ ] One glint pixel on each; the thimble, the ribbon and the healing eclipse tell their little stories
- [ ] Every colour from the ramps; no half-transparent pixels; 8 files named as in §1; art guide §8 checklist ticked

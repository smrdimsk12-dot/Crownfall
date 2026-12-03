# Spec: T6 trinkets (8 icons)

> Asset #79. Eight 16×16 icons for the **Warlord** tier: four **deep** trinkets from the Necropolis and the Deep Dark, and four **sky** trinkets from the Shattered Sky. A quick pixel-art job to end the pack.
> Read the Art guide first, and lay your T1–T5 trinket sheets next to these.

## 1. What it is

| # | Item ID | Slot | Where it comes from | What it does (draft) |
|---|---|---|---|---|
| 1 | `abyssal_signet` | Ring | Crafted (Abyssal iron + a crypt-light crystal) | +2 armor, +1 knockback resistance |
| 2 | `kings_grave_coin` | Necklace | Hall of False Kings loot | The undead ignore you until you attack |
| 3 | `hound_tag` | Charm | Rarely dropped by Grave Hounds after the Hollow King is beaten | Night vision in the dark (light under 5) |
| 4 | `crypt_lantern_charm` | Charm | Crypt-lantern drop | A little light follows you |
| 5 | `harpy_bell` | Charm | A Sky Harpy's nest | Jump a little higher; the bell rings when you land |
| 6 | `storm_glass_ring` | Ring | Crafted (storm glass + Sunforged gold) | A small chance to call lightning on what you hit |
| 7 | `whale_song_shell` | Necklace | Rarely given by a Sky Whale when you ride it | Slow falling for 3 s after a long fall starts |
| 8 | `windrunner_sash` | Belt | Storm Citadel loot | +10 % speed while sprinting |

## 2. The family look

1. **Deep (1–4):** abyssal iron, tomb slate, bone-brick ivory and **crypt teal** light; the **round teal stone** (Spec 77's rule: 2×2 with a ramp-5 pixel top-left). Heavy and stern, but each one with a small sad detail.
2. **Sky (5–8):** sky marble white, storm glass, harpy feather blue, **lightning** pale blue; **spirals and swirls** (Spec 76's rule). Light and airy.
3. Every one has **one glint pixel**: crypt teal 5 for the deep ones, lightning 5 for the sky ones.
4. Size rules as always: inside about 12×12 (rings smaller), centred, 1-px ramp-1 outline of the main material.

## 3. Concept prompt

> Item concept sheet, eight small fantasy trinkets on a plain light background: a heavy dark iron signet ring with a round glowing teal stone; an old coin on a chain showing a crowned king's face with a crack through it; a small brass dog's name tag on a riveted collar ring; a tiny iron lantern charm with a teal flame inside; a little brass bell on a scrap of blue ribbon with a storm-blue feather; a ring of pale blue glass with a frozen lightning crack inside and a gold band; a pearly spiral seashell on a cord, pale blue; a sash of pale blue and white cloth with a spiral clasp. Half deep and eerie with teal light, half bright and airy, bright storybook fantasy style, simple shapes, pixel-art friendly. No skulls, no bones, no runes, no dragons, no text.

Save picks in `art/concepts/t6_trinkets/`.

## 4. The icons

| Icon | Must show |
|---|---|
| `abyssal_signet` | A heavy **abyssal iron** ring, stepped shoulders, the **round teal stone** (2×2) on top |
| `kings_grave_coin` | A round **coin** (6×6, dull gold) with a tiny crowned profile and a **crack** through it, on a short dark chain loop |
| `hound_tag` | A small **brass name tag** (4×3) hanging from a ring of riveted abyssal iron (a piece of the collar), a teal glint |
| `crypt_lantern_charm` | A tiny **iron lantern** (5×7) with a teal flame inside and **two pale eye pixels** in the flame, a small chain loop on top |
| `harpy_bell` | A little **brass bell** on a scrap of faded red ribbon (Spec 74's bell) with a **storm-blue feather** tied beside it |
| `storm_glass_ring` | A **Sunforged gold** band with a **storm glass** stone (3×2) showing a 1-px lightning zigzag |
| `whale_song_shell` | A **spiral shell** (6×6, sky whale and storm hair ramps, a spiral line) on a thin cord loop |
| `windrunner_sash` | A folded **sash** of pale blue and white cloth (sky pale and storm hair) with a round **spiral clasp** (sky marble) |

## 5. Files to make

All 16×16 PNG, transparent background, in `assets/textures/item/`: the 8 item IDs in §1.

Plus a review sheet `t6_trinkets_sheet.png` (×8): six rows, **T1 to T6** (earlier sheets on top), in `art/concepts/t6_trinkets/`.

## 6. Done when

- [ ] Deep (iron, slate, teal) and sky (white, glass, blue, lightning) read as two halves of one tier
- [ ] One glint pixel on each; the hound tag and the cracked coin tell their little stories
- [ ] Every colour from the ramps; no half-transparent pixels; 8 files named as in §1; art guide §8 checklist ticked

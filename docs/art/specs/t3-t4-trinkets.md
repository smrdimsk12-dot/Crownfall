# Spec: T3 and T4 trinkets (12 icons)

> Asset #49. Twelve 16×16 icons: six **elven** trinkets for T3 and six **dwarven** trinkets for T4. Like Specs 7 and 15, two tiers at once. A quick pixel-art job between the bigger models.
> Read the Art guide first, and lay your T1 and T2 trinket sheets next to these: each tier's row should look **finer** than the one before, and T3 and T4 should look like two different peoples made them.

## 1. What it is

### T3: elven trinkets (the Sylvan Courts)

| # | Item ID | Slot | Where it comes from | What it does (draft) |
|---|---|---|---|---|
| 1 | `leafsong_ring` | Ring | Wild Elf drop (rare) | +10 % bow draw speed |
| 2 | `twilight_band` | Ring | Crafted (Twilight silver) | +1 armor, +5 % movement speed in forests |
| 3 | `starbloom_pendant` | Necklace | Verdant Reach flower meadows | Slow regen at night |
| 4 | `rangers_quiver_belt` | Belt | Crafted (ancientwood + leather) | 10 % chance not to use an arrow |
| 5 | `glowcap_lantern_charm` | Charm | Thornling drop | Lights the area around you a little (dynamic light) |
| 6 | `heartwood_seed` | Charm | Heartwood Glade loot | Regrows lost health slowly while standing on grass |

### T4: dwarven trinkets (the Deepforge Clans)

| # | Item ID | Slot | Where it comes from | What it does (draft) |
|---|---|---|---|---|
| 7 | `clan_ring` | Ring | Crafted (bronze + ember ore) | +2 armor toughness |
| 8 | `forgeheart_signet` | Ring | Great Forge loot | Fire resistance for 5 s after taking fire damage (cooldown) |
| 9 | `ember_amulet` | Necklace | Ember Salamander drop | +10 % damage while on fire |
| 10 | `smiths_apron_belt` | Belt | Crafted | Tools and weapons lose durability 15 % slower |
| 11 | `cogwork_charm` | Charm | Dwarven Automaton drop | +10 % mining speed |
| 12 | `beard_clasp` | Charm | Dwarven halls loot | +1 luck, and a small chance of double ore (dwarves are lucky with ore) |

## 2. The family looks

### T3 elven (made by hand from living things)

1. Materials: **Twilight silver** (Spec 20) wire and fittings, **ancientwood** (polished), **willow leaves**, **glowcap**, **starbloom**. No gold, no gems: a drop of **glowcap colour** works as a "stone".
2. **Curved and delicate:** wire curls, leaf shapes, nothing square.
3. **One living leaf** on each (2 px, willow leaf 3–5), like the T3 weapons.
4. Objects inside about **12×12** (rings smaller), centred, 1-px ramp-1 outline of the main material.

### T4 dwarven (made at a forge)

1. Materials: **dwarven bronze**, **Emberforged steel**, **ember** (a glowing bead counts as the "stone"), basalt, leather.
2. **Square and heavy:** square links, stepped edges, the **clan knot**.
3. **One ember pixel** (ember ramp 5) on each: the T4 spark, like the T2 shine pixel.
4. Same size rules.

## 3. Concept prompt

> Item concept sheet, twelve small fantasy trinkets on a plain light background. Six elven: a ring of twisted pale silver wire shaped like a leaf; a slim silver band with a tiny leaf; a pendant of a five-pointed silvery-white flower with a cyan centre on a fine chain; a belt with a small wooden quiver of arrows and silver fittings; a little lantern made from a glowing cyan mushroom cap; a large seed with a sprouting leaf in a silver cage. Six dwarven: a square heavy bronze ring with a knot pattern; a signet ring with a glowing orange stone in dark steel; an amulet of bronze holding a glowing ember bead; a leather smith's apron belt with tools; a charm made of small bronze gears; a bronze clasp for a dwarf's beard with a knot pattern. Bright storybook fantasy style, simple shapes, pixel-art friendly. No gold, no gems except the glowing bead, no runes, no skulls, no dragons, no text.

Save picks in `art/concepts/t3_t4_trinkets/`.

## 4. The icons

| Icon | Must show |
|---|---|
| `leafsong_ring` | A ring of **twisted silver wire** (2 strands) shaped into a leaf where the stone would be |
| `twilight_band` | A **slim silver band**, a tiny leaf engraved, the ramp-5 shine |
| `starbloom_pendant` | The **starbloom** (Spec 32), 6 px across, silver-white petals and a glowcap centre, on a fine silver chain drawn as a curve |
| `rangers_quiver_belt` | A belt (leather) coiled in a loop, a **small ancientwood quiver** with 3 arrow ends, silver fittings |
| `glowcap_lantern_charm` | A **glowcap mushroom cap** (glowcap 3–5) hung like a lantern from a silver loop, with a bright centre |
| `heartwood_seed` | A **big seed** (heartwood ramps, Spec 31) in a small **silver cage**, a leaf sprouting out the top |
| `clan_ring` | A **square** heavy bronze ring, the **clan knot** on its face (3×3) |
| `forgeheart_signet` | A dark steel signet with a **glowing ember stone** (2×2, ember 4–5) in a square bronze setting |
| `ember_amulet` | A bronze **square frame** holding a round **ember bead** (3×3), on a chain of square links |
| `smiths_apron_belt` | A scorched **leather apron** folded, with a **tiny hammer and tongs** tucked in its belt |
| `cogwork_charm` | **Two small gears** (bronze, teeth as single pixels) interlocked on a ring, one ember pixel at the hub |
| `beard_clasp` | A **bronze bead clasp** (a tube 4×6 with a stepped pattern) on a lock of **braided beard** (linen ramps 3–5, white-grey) |

## 5. Files to make

All 16×16 PNG, transparent background, in `assets/textures/item/`: the 12 item IDs from §1 (`leafsong_ring.png` … `beard_clasp.png`).

Plus a review sheet `t3_t4_trinkets_sheet.png` (×8): four rows, **T1, T2, T3, T4** (your earlier sheets on top), in `art/concepts/t3_t4_trinkets/`.

## 6. Done when

- [ ] Each tier's row looks finer than the one above; T3 (curved, silver, leaves) and T4 (square, bronze, ember) clearly different
- [ ] A living leaf on every T3 trinket, an ember pixel on every T4 one
- [ ] Every colour from the ramps; no half-transparent pixels; no gold or real gems; 12 files named as in §1; art guide §8 checklist ticked

# Spec: The Knight's Seal, T2 trinkets and the Fallen Paladin's Keepsake (8 icons)

> Asset #15. Eight 16×16 icons, like Spec 7, one tier up. A quick job to do between the Templar and the Thornmother.
> Read the Art guide first, and look at your T1 trinkets: these should sit next to them and look **finer**.

## 1. What it is

| # | Item ID | Slot / kind | Where it comes from | What it does (draft) |
|---|---|---|---|---|
| 1 | `knights_signet` | Ring | Crafted after joining the knights | +2 armor toughness |
| 2 | `vigil_ring` | Ring | Cathedral loot | Slightly longer block/parry window |
| 3 | `sun_medallion` | Necklace | The Sun shrine, after cleansing it | Heals a little when you block a hit |
| 4 | `knights_sword_belt` | Belt | Crafted (Knightsteel + leather) | +5 % attack damage with swords |
| 5 | `prayer_beads` | Charm | Cathedral crypt | Shorter debuffs from curses and poisons |
| 6 | `knights_pennon` | Back | Knight quest line | +10 % movement speed while mounted |
| 7 | `knights_seal` | **Key item** | Beating the Fallen Paladin | Opens the Twilight Forest and the Verdant Reach |
| 8 | `keepsake_fallen_paladin` | **Keepsake** | Dropped when the Paladin dies | His Chronicle page |

**About the Keepsake:** our working choice is **a worn prayer card with a pressed sunflower**, the first card he was given as a novice and kept in his gauntlet for fifty years. As with the Bandit Lord's toy knight, if the story team changes it, only icon 8 changes.

## 2. The family look

T2 trinkets are **made by craftsmen**, not by hand on the road:

1. Materials: **Knightsteel** (polished, with a ramp-5 shine pixel), **brass**, **heraldic blue** enamel or leather, linen. Still **no gold, no real gems**. A blue enamel "stone" is fine.
2. Same size rule as T1: objects inside about **12×12** (rings smaller), centred, 1-px outline in ramp 1 of the main material.
3. **One shine pixel** (ramp 5) on every metal piece, top-left: that's the T2 sparkle.
4. One story detail each, as before.

## 3. Concept prompt

> Item concept sheet, eight small medieval knightly items on a plain light background: a polished silver signet ring with a crown seal, a slim silver ring with a tiny sun, a round brass sun medallion on a blue ribbon, a blue leather sword belt with brass plaques, a string of wooden prayer beads with a small brass sun, a small swallow-tailed blue pennon on a short lance tip, a red wax seal with a crown pressed into it hanging from a blue ribbon, and a worn little prayer card with a pressed yellow sunflower. Finely made, proud, a little worn. Bright storybook fantasy style, flat readable shapes, pixel-art friendly. No gold, no gems, no glowing magic, no dragons, no text.

Save picks in `art/concepts/t2_trinkets/`.

## 4. Files to make

All 16×16 PNG, transparent background, in `assets/textures/item/`:
`knights_signet.png`, `vigil_ring.png`, `sun_medallion.png`, `knights_sword_belt.png`, `prayer_beads.png`, `knights_pennon.png`, `knights_seal.png`, `keepsake_fallen_paladin.png`.
Plus a review sheet `t2_trinkets_sheet.png` (all 8 in a row, ×8) in `art/concepts/t2_trinkets/`, with your **T1 sheet's row above it** so we can compare.

Paint all eight in one 128×16 canvas, then export each cell.

## 5. The icons

Pixel (0,0) is the top-left corner.

| Icon | Size and placement | Layout | Story detail | Must read as |
|---|---|---|---|---|
| **1. Knight's signet** | 9×9, centred (3,4 → 11,12) | A Knightsteel band (2 px at the bottom, 3 at the top) with a **flat oval bezel** 5×3 on top at (5,4)–(9,6), engraved with a tiny **crown** (3 points, ramp 2 lines on ramp 4) | A shine pixel at the bezel's top-left | A proud knight's ring, cleaner than the bandit signet |
| **2. Vigil ring** | 8×8, centred (4,4 → 11,11) | A **slim** Knightsteel band (1–2 px) with a tiny **3×3 brass sun** set on the top | The band has a 1-px **blue enamel line** running round it | Delicate, holy |
| **3. Sun medallion** | 12×13 (2,1 → 13,13) | A **blue ribbon** hanging in a V from the top corners down to (7,7). Below, a **brass sun medallion**: a 7×7 disc at (4,7)–(10,13) with a 3×3 Knightsteel centre (the sun's face) and 8 short rays | A ribbon **knot** under the medallion | A church medal, brighter than the T1 pendant |
| **4. Knight's sword belt** | 14×10 (1,3 → 14,12) | A loose loop of **blue leather** belt (2 px), three **square brass plaques** along it, a brass buckle at the front, and a **sword frog** (a hanging leather loop) on the right | One plaque has a tiny crown, the other two plain | Smart and military |
| **5. Prayer beads** | 12×12 (2,2 → 13,13) | A **loop of 11 round beads** (2×2 each, carved wood: the pale carved-wood ramp from Spec 7) with 1-px linen string between them, a **small brass sun** (3×3) hanging from the bottom | One bead **cracked** (a ramp-1 pixel line) | Simple, worn smooth by fingers |
| **6. Knight's pennon** | 14×12 (1,2 → 14,13) | A short **lance tip** (Knightsteel, diagonal from (1,13) to (5,9)) with a **swallow-tailed pennon** (heraldic blue, two tails pointing right) flying from it; a white **crown** (linen) on the flag | The flag ripples: a ramp-2 fold line across it | A knight's flag, it should look like it's moving |
| **7. Knight's Seal** | 12×13 (2,1 → 13,13) | A **round wax seal** 8×8 (bandit red ramps 2–4: it's wax, not the bandit faction) at the bottom-centre with a **crown** pressed into it (ramp 2 lines), hanging from **two blue ribbon tails** that come down from the top | Wax drips at the seal's edge (1–2 irregular pixels) | Official and earned. The cleanest icon of the set: it's the T2 reward |
| **8. Paladin's Keepsake (prayer card)** | 10×13 (3,1 → 12,13) | A small **card** (linen ramps 3–5), slightly tilted (draw it as a parallelogram leaning 1 px right per 4 rows), with a **pressed sunflower** on it: a 4×4 flower head (candle flame ramps 2–4) with a ramp-1 centre and a 1-px stem (hood green ramp) | The card is **worn soft**: corners rounded (corner pixels transparent), a fold line across the middle (ramp 2), one corner **stained darker** (linen ramp 2) where his gauntlet held it for fifty years | Small and fragile. **This is the saddest icon in T2; take your time** |

## 6. Done when

- [ ] Eight icons, transparent backgrounds, centred, about 12×12 or less
- [ ] Next to the T1 row they look finer: polished metal with one shine pixel, blue and brass, no gold, no gems
- [ ] The Knight's Seal looks like a reward; the prayer card looks fragile and loved
- [ ] Every colour from the ramps; no half-transparent pixels
- [ ] Files named and placed as in §4; the two-row review sheet saved; art guide §8 checklist ticked

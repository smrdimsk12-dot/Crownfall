# Spec: T1 trinkets, the Squire's Spurs and the Bandit Lord's Keepsake (8 icons)

> Asset #7. Pure pixel art again, like the weapons: eight 16×16 item icons, no models, no animations. A quick, satisfying job between two big models.
> Read `../art-guide.md` first. Same humble T1 look as the Squire's Steel set.

## 1. What it is

At T1 the player unlocks their **first trinket slot** (Curios: rings, necklace, belt, charm, back). These are the first trinkets they can find, plus two **story items** from the Bandit Lord.

| # | Item ID | Slot / kind | Where it comes from | What it does (draft, the coder balances it) |
|---|---|---|---|---|
| 1 | `copper_band` | Ring | Crafted (copper) | +1 armor. The "my first ring" ring |
| 2 | `bandit_signet` | Ring | Bandit drop (rare) | +5 % attack speed, −1 armor. Bandit swagger |
| 3 | `pilgrims_pendant` | Necklace | Wayside shrines, travelling pilgrims | Slow regen while out of combat |
| 4 | `squires_belt` | Belt | Crafted (leather + Squire's Steel) | +10 % knockback resistance |
| 5 | `lucky_horseshoe` | Charm | Bandit Fort loot chests, stables | +1 luck |
| 6 | `waywatcher_lantern` | Charm | Watchtower loot chests | Night vision in caves for a short time after lighting (code) |
| 7 | `squires_spurs` | **Key item** (not a trinket) | Beating the Bandit Lord | Opens T2: you've "earned your spurs" (Ser Aldric's promise) |
| 8 | `keepsake_bandit_lord` | **Keepsake** (story item) | Dropped when the Bandit Lord dies | Reading it unlocks his page in the Chronicle |

**About the Keepsake:** the design bible says every boss drops a small personal item. For the Bandit Lord we're using **a hand-carved wooden toy knight**, a toy he carved for a child of the village he robbed to feed. It's the working choice: if the story team changes the object, we'll send a one-line replacement and only icon 8 changes.

**Not in this job:** how trinkets look *on* the player. Curios shows nothing on the body by default; worn models are only for showpiece sets later (T4+).

## 2. The family look

T1 trinkets are **cheap, handmade and personal**. Someone wore these on the road.

1. Materials: copper, brass, iron (squire steel ramp), leather, linen cord, wood. **No gold, no gems** (a dull painted stone is fine), no glow.
2. Each icon is **centred and smaller than a weapon**: the object fits inside about **12×12 px** with transparent space around it (rings smaller still), so a row of trinkets in the Curios screen reads as small precious things.
3. Outline: 1 px of ramp 1 of the object's own material (never black). Light from the top-left, as always.
4. One **story detail** per icon (a dent, a knot, a scratch, a name) so each one feels owned.

### New ramps (add them to the art guide's §3.2 list)

| Ramp | 1 darkest | 2 shadow | 3 base | 4 light | 5 highlight |
|---|---|---|---|---|---|
| Copper | `#4A2418` | `#7A3E24` | `#A85A34` | `#CC7E4E` | `#E8A878` |
| Verdigris (old copper green) | `#1E3B36` | `#2F5A50` | `#46806F` | `#66A38E` | `#8EC4AE` |
| Carved wood (pale) | `#5C4128` | `#7E5B39` | `#A3794D` | `#C49A68` | `#DDBB8C` |
| Candle flame | `#8A4A14` | `#C46E1E` | `#E89A30` | `#F7C45A` | `#FDE6A0` |

The flame ramp is the one bright exception in T1: only for the lantern's flame, 6 px at most.

## 3. Concept prompt

**Image generator (one sheet for all eight):**

> Item concept sheet, eight small medieval trinkets laid out in two rows on a plain light background: a plain copper ring with a dent, a heavy brass signet ring with a dull red stone, a small brass sun pendant on a knotted linen cord, a leather belt with a square brass buckle and a small pouch, an old iron horseshoe tied with a red ribbon, a small iron hand lantern with a candle inside, a pair of plain steel riding spurs on leather straps, and a hand-carved wooden toy knight with a painted blue tabard. Humble, handmade, worn, personal. Bright storybook fantasy style, flat readable shapes, pixel-art friendly. No gold, no gems, no glowing magic, no dragons, no text.

Save picks in `art/concepts/t1_trinkets/`. Tripo3D isn't needed for this job.

## 4. Files to make

`assets/` = `custom-mod/src/main/resources/assets/crownfall/`. All 16×16 PNG, transparent background.

| File | Folder |
|---|---|
| `copper_band.png` | `assets/textures/item/` |
| `bandit_signet.png` | `assets/textures/item/` |
| `pilgrims_pendant.png` | `assets/textures/item/` |
| `squires_belt.png` | `assets/textures/item/` |
| `lucky_horseshoe.png` | `assets/textures/item/` |
| `waywatcher_lantern.png` | `assets/textures/item/` |
| `squires_spurs.png` | `assets/textures/item/` |
| `keepsake_bandit_lord.png` | `assets/textures/item/` |
| `t1_trinkets_sheet.png` (all 8 side by side, scaled ×8, for review only) | `art/concepts/t1_trinkets/` |

You can paint in Blockbench (*New → Java Block/Item*, then paint the texture flat) or in LibreSprite/Aseprite. Make all eight in **one 128×16 canvas** (eight 16×16 cells) so they match, then export each cell as its own file.

## 5. The icons

Pixel (0,0) is the top-left corner. Sizes are the object's bounding box inside the 16×16.

| Icon | Size and placement | Layout | Story detail | Must read as |
|---|---|---|---|---|
| **1. Copper band** | 8×8, centred (4,4 → 11,11) | A ring seen slightly from above: an oval band 2 px thick, outer edge ramp 1, top-left of the band ramp 4–5, bottom-right ramp 2. The hole in the middle is transparent | One **dent**: at the bottom-right, the band is pushed in 1 px (ramp 2 pixel with a ramp 4 pixel above it), and 2 **verdigris** pixels on the inside of the band where it's gone green | A plain, cheap ring |
| **2. Bandit signet** | 9×9, centred (3,4 → 11,12) | A thicker brass band (3 px at the top, 2 px at the bottom) with a **3×3 square stone** set on the top of the band at (6,4)–(8,6), bandit red ramps 2–4 with one ramp-5 glint pixel at its top-left | The stone's setting has a ramp-1 **scratch** across it, and the band has a crude red X of 3 pixels scratched on the front (bandit mark) | A heavy, flashy, stolen-looking ring |
| **3. Pilgrim's pendant** | 12×13 (2,1 → 13,13) | A linen cord hangs in a **V** from the top corners (2,1) and (13,1) down to (7,8). Below it a **round brass sun**: a 5×5 disc at (5,8)–(9,12) with 8 one-pixel rays around it (4 straight, 4 diagonal) | A **knot** in the cord on the left side (2×2 lump, linen ramp 2) where it was tied back together | A simple holy token, not jewellery |
| **4. Squire's belt** | 14×10 (1,3 → 14,12) | A leather belt **coiled in a loose loop**: a band 2 px thick curving from the left round to the right. At the front a **square brass buckle** 4×4 with a 1-px steel prong across it. A small leather **pouch** 4×4 hanging from the bottom-right of the loop, with a 1-px flap line | Three **punched holes** (ramp 1 pixels) in the belt end, the last one stretched to 2 px (worn from use) | A working belt, the squire's set |
| **5. Lucky horseshoe** | 10×12 (3,2 → 12,13) | A **U shape, open end up** (the lucky way: it holds the luck in), 2 px thick, iron (squire steel ramps 1–4, some rust ramp pixels on the bottom). 6 nail holes (ramp 1), 3 on each arm | A **red ribbon** (bandit red ramps 3–4) tied in a bow at the top of the left arm, with two 3-px tails hanging down | Old iron for luck, someone's charm |
| **6. Waywatcher lantern** | 9×14 (4,1 → 12,14) | A small square hand lantern: a **ring handle** on top, 5 px wide and 2 px tall at (6,1)–(10,2), steel, a **pointed cap** 7 px wide, a **frame** 7×7 with steel corner posts and 2 window panes (ramp-4 steel bars), a base 7×2. Inside, a **candle** (linen) with a flame of **4–6 px** from the candle flame ramp (ramp 5 in the centre) | One **cracked pane**: a 1-px ramp-1 diagonal crack line on the right pane | A traveller's lantern, warm light |
| **7. Squire's Spurs** | 12×9 (2,4 → 13,12) | **One spur, seen from the side**, nothing else: a **U-shaped steel heel band** 2 px thick opening to the left (from (2,4) round to (2,11)), a **neck** 3 px long sticking out to the right from the middle of the U, and a **rowel**: a 5×5 star wheel at the end of the neck (centre pixel brass, 4 steel spokes). One short **leather strap** (2 px, 3 px long) hanging from the bottom end of the band | The brass centre of the rowel is the only brass pixel (the family mark) | Earned, plain and proud. **Simple first: if a pixel doesn't help the shape at 1× size, remove it** |
| **8. Bandit Lord's Keepsake (wooden toy knight)** | 8×13, centred (4,2 → 11,14) | A **small carved toy knight**, front view, stiff pose: a round head 4×4 (pale wood) with a 1-px painted visor line, a body 6×5 with a **painted blue tabard** (faded crown blue ramps 2–4) and a tiny **linen crown** (3 px) on it, legs as one 4×3 block split by a ramp-1 line, a 1×6 **wooden sword** on its right side. Knife-cut facets: every edge has a ramp-4 highlight on the top-left, ramp 2 on the bottom-right | The paint is **worn off** on the crown and one shoulder (bare wood pixels show through), as if a child played with it for years. And a **carved name**: 2 ramp-1 pixels on the base, too small to read, but there | Lovingly made by big rough hands. **This is the saddest icon in T1; take your time** |

**Detail budget:** these are tiny. If a detail doesn't read at 1× size in the inventory, drop it; the outline and the main shape matter most.

## 6. Done when

- [ ] Eight 16×16 icons, transparent backgrounds, objects centred and smaller than a weapon (about 12×12 or less)
- [ ] The six trinkets read as cheap, handmade and personal: no gold, no gems, no glow (the lantern's flame is the only bright pixels)
- [ ] Each icon has its story detail and still reads at real size in the inventory
- [ ] The spurs look like a reward; the toy knight looks handmade and loved
- [ ] Every colour from the ramps (including the four new ones above); no pure black/white; no half-transparent pixels
- [ ] Files named and placed as in §4; review sheet saved; art guide §8 checklist ticked

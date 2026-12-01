# Spec: Squire's Steel weapons (T1, 6 weapons)

> Asset #4. Mostly pixel art (like the armor), plus two small 3D item models. No animations: Better Combat animates the player, you only make the weapons.
> Read `../art-guide.md` first. Matches the Squire's Steel armor (spec 1): same ramps, same humble look.

## 1. What it is

The first crafted weapon line, made in Act I alongside the Squire's Steel armor. Each weapon is a different **Better Combat family** with its own moveset, so the player can try a weapon style before committing.

| # | Item ID | Family | Hands | In hand | Better Combat preset (coder confirms) |
|---|---|---|---|---|---|
| 1 | `squires_steel_longsword` | Longsword | Two | **3D model** | `bettercombat:claymore` |
| 2 | `squires_steel_arming_sword` | Arming sword | One (+ shield) | Flat icon | `bettercombat:sword` |
| 3 | `squires_steel_mace` | Mace | One | Flat icon | `bettercombat:mace` |
| 4 | `squires_steel_spear` | Spear | Two | **3D model** | `bettercombat:spear` |
| 5 | `squires_steel_dagger` | Dagger | One (dual wield) | Flat icon | `bettercombat:dagger` |
| 6 | `squires_steel_shortbow` | Shortbow | Two | Flat icon, 4 frames | (vanilla bow, not Better Combat) |

"Flat icon" means the 16×16 texture is also what you hold, like vanilla swords (Minecraft gives it a pixel-thick edge). The longsword and spear get **3D cube models** for the hand because their length is what tells the player their reach; their inventory icon is still a 16×16 picture.

## 2. The family look (all six)

Squire's Steel weapons must be recognisable as a **set**, the same way the armor is:

1. **Dull steel** (squire steel ramp), with ramp 5 only as a 1-px edge highlight. No shine.
2. **Brown leather grip** with **crossed binding** (an X pattern of ramp-2 pixels on ramp-3 leather).
3. **A brass collar**: one row of brass pixels where the grip meets the head or guard. This is the family mark: every weapon has it.
4. **Round disc pommel** in steel (on the swords and dagger), a round end cap on the mace and spear.
5. Practical, slightly worn: at most one small nick per blade. No gems, no gold, no engravings (those are T2+).

| Ramp | Used for |
|---|---|
| Squire steel | Blades, mace head, spear head, pommels, guards |
| Leather | Grips, bow wrap, spear shaft binding |
| Brass | The collar ring on every weapon, bow nocks |
| Linen | Bow string |
| Leather (lighter ramps 3–5) | Wood of the bow and spear shaft |

**Don't:** gold, gems, glowing runes, dragon heads on pommels or guards, serrated "evil" blades.

## 3. Concept prompt

**Image generator (one sheet for all six):**

> Weapon concept sheet for a young medieval squire, six weapons laid out side by side on a plain light background: a two-handed longsword with a simple straight cross guard, an arming sword, a flanged mace, a leaf-bladed spear with a wooden shaft, a short dagger, and a small wooden shortbow. Dull practical steel, brown leather grips wrapped with crossed binding, a small brass ring where each grip meets the blade or head, round disc pommels. Humble, well made, slightly worn. Bright storybook fantasy style, clear flat shapes, readable silhouettes, pixel-art friendly. No gold, no gems, no runes, no dragons, no text.

Tripo3D is useful here only for the two 3D models (longsword, spear): ask for "blocky cube-built" versions and screenshot the side view. Save concepts in `art/concepts/squires_steel_weapons/`.

## 4. Files to make

`assets/` = `custom-mod/src/main/resources/assets/crownfall/`

| File | Size | Folder |
|---|---|---|
| `squires_steel_longsword.png` (icon) | 16×16 | `assets/textures/item/` |
| `squires_steel_arming_sword.png` | 16×16 | `assets/textures/item/` |
| `squires_steel_mace.png` | 16×16 | `assets/textures/item/` |
| `squires_steel_spear.png` (icon) | 16×16 | `assets/textures/item/` |
| `squires_steel_dagger.png` | 16×16 | `assets/textures/item/` |
| `squires_steel_shortbow.png`, `..._pulling_0.png`, `..._pulling_1.png`, `..._pulling_2.png` | 16×16 each | `assets/textures/item/` |
| `squires_steel_longsword_held.json` + `squires_steel_longsword_held.png` | model + texture | `assets/models/item/` and `assets/textures/item/` |
| `squires_steel_spear_held.json` + `squires_steel_spear_held.png` | model + texture | `assets/models/item/` and `assets/textures/item/` |
| `squires_steel_longsword_held.bbmodel`, `squires_steel_spear_held.bbmodel` | source | `art/blockbench/` |

The coder writes the small item JSON files that tie icon and held model together; you only make the files above.

## 5. The 16×16 icons

Vanilla convention for all of them: the weapon lies **diagonally from bottom-left (grip) to top-right (tip)**, outlined with 1 px of ramp 1 of its material (never black), lit from the top-left, transparent background. Pixel (0,0) is the top-left corner.

| Icon | Layout in the 16×16 | Must read as |
|---|---|---|
| **Longsword** | Uses the whole diagonal: pommel at (1,14), grip 3 px long, guard 5 px wide across the diagonal around (4,11), blade 2 px wide running to the tip at (14,1) | Long blade, long two-hand grip |
| **Arming sword** | Pommel at (2,13), grip 2 px, guard 4 px wide around (4,11), blade 2 px wide to (13,2) | Shorter than the longsword: the tip stops 1 px earlier on both axes |
| **Mace** | Handle 1–2 px wide from (2,13) to (8,7); a **flanged head** about 6×6 px at the top-right (flanges = 4 short ridges sticking out, ramp 4 tops, ramp 2 sides) | A club with fins, not a ball |
| **Spear** | Shaft 1 px wide across the full diagonal from (0,15), a **leaf-shaped head** 3 px wide × 5 px long at the top-right ending at (15,0), brass collar at the base of the head | Long and thin; the head is small |
| **Dagger** | Short: pommel at (5,10), grip 2 px, small guard 3 px, blade 1–2 px wide to (11,4). Leave lots of empty space | Small and quick |
| **Shortbow** | Like a vanilla bow's layout (limbs curving from top-left to bottom-right, string on the right side) but **shorter and more curved**: limb tips at about (3,2) and (13,12). Brass nock pixels at both tips, leather wrap in the middle | A small curved bow, different from vanilla's |

### Shortbow pulling frames

Four textures, the same bow in each, only the string and arrow change:

| File | String | Arrow |
|---|---|---|
| `squires_steel_shortbow` | Straight, resting | None |
| `..._pulling_0` | Pulled back 1 px at the middle | Arrow visible, tip at the grip |
| `..._pulling_1` | Pulled back 2 px | Arrow pulled back with it |
| `..._pulling_2` | Pulled back 3 px, limbs bent 1 px more | Arrow fully drawn |

Arrow: 1-px shaft in leather ramp 4, a 2-px steel tip, 2 fletching pixels in linen. Keep the bow pixels identical in all four frames except where the limbs bend.

## 6. The two 3D held models

Both are **Java item models** made in Blockbench (they're static: no bones or animation).

1. *File → New → **Java Block/Item***. Name: `squires_steel_longsword_held` (or `squires_steel_spear_held`).
2. Build the cubes from the table below. Java item models must stay inside **−16 to 32** on every axis; these do.
3. *Textures → Create Texture → Template*, resolution 16. Blockbench picks the size (expect 32×32); it keeps 1 pixel per unit for you.
4. Paint with the family look.
5. Set the hand positions in the **Display** tab (§6.3).
6. *File → Export → Export Block/Item Model* → `<name>.json`; save the texture as `<name>.png`; save the project as `<name>.bbmodel`.

Units are pixels. The weapon stands **upright along Y**, centred on X = 8, Z = 8 (the middle of the item space).

### 6.1 Longsword (30 px ≈ 1.9 blocks)

| Cube | Size (W×H×D) | From → To | Notes |
|---|---|---|---|
| pommel | 2×2×2 | 7, 0, 7 → 9, 2, 9 | Round disc, steel |
| grip | 2×7×2 | 7, 2, 7 → 9, 9, 9 | Leather, crossed binding. 7 px = room for two hands |
| collar | 2×1×2 | 7, 9, 7 → 9, 10, 9 | Brass family ring |
| guard | 8×1×2 | 4, 10, 7 → 12, 11, 9 | Straight steel cross guard |
| blade | 2×19×1 | 7, 11, 7.5 → 9, 30, 8.5 | 1 px thick. Paint a ramp-2 fuller line down the middle of both flat sides |
| tip | 1×2×1 | 7.5, 30, 7.5 → 8.5, 32, 8.5 | |

**Grip point:** the hands hold it around y = 5.

### 6.2 Spear (42 px ≈ 2.6 blocks)

| Cube | Size (W×H×D) | From → To | Notes |
|---|---|---|---|
| butt_cap | 2×2×2 | 7, −10, 7 → 9, −8, 9 | Steel end cap |
| shaft | 2×28×2 | 7, −8, 7 → 9, 20, 9 | Wood (light leather ramps), a leather binding band at y 2–6 where the hands go |
| collar | 2×1×2 | 7, 20, 7 → 9, 21, 9 | Brass family ring (inflate 0.25 so it stands out) |
| socket | 2×3×2 | 7, 21, 7 → 9, 24, 9 | Steel socket, inflate 0.25 |
| head | 3×6×1 | 6.5, 24, 7.5 → 9.5, 30, 8.5 | Leaf blade: paint the outer corners of the top and bottom rows transparent so it reads leaf-shaped |
| tip | 1×2×1 | 7.5, 30, 7.5 → 8.5, 32, 8.5 | |

**Grip point:** the hands hold it around y = 4 (on the binding band).

### 6.3 Display (how it sits in the hand)

In the Display tab, set these slots, then nudge **translation** until the grip point sits in the fist. Check with the preview model in each slot.

**Why these numbers (corrected in Pack 3):** vanilla's "handheld" values (0, −90, 55) are made for a **flat icon whose blade runs diagonally**. Our 3D models stand **upright**, so those values tip the blade down and backwards. The values below are vanilla's, turned by the 45° difference, so the blade points **forward and up** like a vanilla sword in third person.

| Slot | Rotation | Translation | Scale |
|---|---|---|---|
| thirdperson_righthand | 0, −90, 10 | 0, 4, 0.5 | 0.85 |
| thirdperson_lefthand | 0, 90, −10 | 0, 4, 0.5 | 0.85 |
| firstperson_righthand | 0, −90, −20 | 1.13, 3.2, 1.13 | 0.68 |
| firstperson_lefthand | 0, 90, 20 | 1.13, 3.2, 1.13 | 0.68 |
| ground | 0, 0, 0 | 0, 2, 0 | 0.5 |
| fixed (item frame) | 0, 0, −45 | 0, 0, 0 | 0.5 |
| gui (inventory, only if the coder ever uses the 3D model there) | 0, 0, −45 | 0, 0, 0 | 0.5 |

How to check: in third person the tip must point **forward and up**, about where a vanilla iron sword points. If the tip points backwards, flip the sign of the last rotation number (Z) on that slot. Left-hand slots are always the right-hand values with the Y and Z rotation signs flipped.

Because these weapons are long, the grip point is not the middle of the model: nudge translation (usually less than 3 px) so the **grip point**, not the middle of the weapon, sits in the fist. Take a screenshot of third-person right hand and first-person right hand and include them with the delivery.

## 7. Notes for the coder (Better Combat)

These go in `data/crownfall/weapon_attributes/<item>.json`; the art doesn't depend on them, but the art should *feel* like them.

| Weapon | Preset | Reach feel | Art consequence |
|---|---|---|---|
| Longsword | claymore (two-handed sweeps) | Long | Long grip so both hands fit; 3D model length sells the reach |
| Arming sword | sword | Normal | Compact, pairs with a shield in the off hand |
| Mace | mace | Short | Heavy-looking head; reads "armor breaker" |
| Spear | spear (thrusts) | Longest | Long thin silhouette; small head |
| Dagger | dagger (fast, dual wield) | Shortest | Small, must look fine in both hands at once |
| Shortbow | vanilla bow | Ranged | 4 frames; works with any arrows |

Preset names are Better Combat's built-in weapon presets; confirm each exists in the pinned Better Combat version before use, and fall back to the nearest one if not.

## 8. Done when

- [ ] Six weapons read as one family: dull steel, crossed leather grips, brass collar on every one
- [ ] Icons readable at real size; longsword clearly longer than arming sword; dagger clearly smallest
- [ ] Bow: 4 frames, identical apart from the string, arrow and limb bend
- [ ] Longsword and spear 3D models inside −16..32, 1 px per unit, display set so the grip point is in the fist (screenshots included)
- [ ] Every colour from the ramps; no pure black/white; no half-transparent pixels
- [ ] Files named and placed as in §4; concepts saved; art guide §8 checklist ticked

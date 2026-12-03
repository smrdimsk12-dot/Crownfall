# Spec: Three named weapons (unique boss drops)

> Asset #29. The first **named uniques**: one-of-a-kind weapons that drop from story bosses. Each one tells its boss's story in a single object. An icon and a 3D held model each, like the longswords in Specs 4, 12 and 28.
> Read the Art guide first. Use the Pack 3 fix list's Display numbers for all three held models.

## 1. What it is

| # | Item ID | Name | Drops from | Type | Better Combat preset (coder confirms) |
|---|---|---|---|---|---|
| 1 | `bandit_lords_cleaver` | **The Bandit Lord's Cleaver** | Bandit Lord (T1) | Huge two-handed cleaver | `bettercombat:heavy_axe` |
| 2 | `oathkeeper` | **Oathkeeper** | Fallen Paladin (T2) | Knight's longsword, cleansed | `bettercombat:claymore` |
| 3 | `thornmothers_embrace` | **Thornmother's Embrace** | Thornmother (T3) | Scythe of living wood | `bettercombat:scythe` |

**Uniques look different from tier gear.** A tier weapon is one of a family; a unique is a *character*. Rules:

1. **It's the boss's own weapon** (or what it was before the curse). Someone who fought the boss must recognise it at once.
2. **One story detail** on each, painted so it reads at 16×16 (listed per weapon below).
3. **No glow** (glow is T4+ only), no gems, no runes. They are special because of their shape and story, not effects. The game adds a coloured item name.

## 2. The three weapons

### 2.1 The Bandit Lord's Cleaver

The giant butcher's cleaver from Spec 3, **sized for a player**: still too big, which is the joke and the point. A broad rectangular blade, a chipped edge, rust near the spine, a leather-wrapped handle and a brass pommel ring.

**Story detail:** a **scratched-out crown** on the flat of the blade near the spine (the same crown he scratched off his breastplate): a 3-px crown shape in steel ramp 4 with a ramp-1 scratch across it. He was a knight once.

Colours: squire steel (blade), rust (stains, the chips), leather (handle), brass (ring).

### 2.2 Oathkeeper

The Fallen Paladin's longsword (Spec 8), **cleansed**: the tarnish is gone and the sword is as it was the day he swore his oath. A straight knight's longsword, a cross guard with **sun-disc ends**, a **blue leather grip**, a brass sun pommel.

**Story detail:** a **brass sun disc set in the centre of the guard** (3×3 on the icon, a small cube on the model) with **one ray missing**, like the broken rays on his helmet crest. The curse is gone but the scar stays.

Colours: Knightsteel (blade, very bright, a ramp-5 shine line the full length), heraldic blue (grip), brass (guard discs, sun, pommel). **No tarnish at all**: the point is that it's clean.

### 2.3 Thornmother's Embrace

A **scythe grown, not made**: a long ancientwood snath (the scythe's pole) that curves like a branch, a **vine** spiralling up it, and a blade that is **one huge curved thorn** polished smooth. Where the blade meets the wood, a cluster of **blossoms** (the ones that bloomed on her crown when she died). Thorns are allowed here: it's hers.

**Story detail:** the **blossoms** at the blade's base: 3 pink pixels on the icon, a small flower cube on the model. Corruption ended in flowers.

Colours: ancientwood bark (snath), vine green (vine), thorn red ramps 2–5 (the blade, polished: a ramp-5 line along the inner edge), blossom (flowers), willow leaf (2 leaves on the snath).

## 3. Concept prompt

> Weapon concept sheet of three unique fantasy weapons on a plain light background, side views: first, a huge battered butcher's cleaver used as a war blade, broad rectangular chipped steel blade with rust near the spine and a small crown emblem scratched out on the flat, a leather-wrapped handle and a brass ring pommel; second, a noble knight's longsword, bright polished steel blade, a straight cross guard with sun-disc ends and a brass sun disc in the middle with one ray missing, a blue leather grip and a brass sun pommel; third, a scythe grown from living wood, a curving wooden pole with a green vine spiralling up it, the blade one huge curved polished red-brown thorn, a cluster of pink blossoms where the blade meets the wood. Bright storybook fantasy style, flat readable shapes, pixel-art friendly. No glow, no gems, no runes, no skulls, no dragons, no text.

Save picks in `art/concepts/named_weapons/`.

## 4. Files to make

`assets/` = `custom-mod/src/main/resources/assets/crownfall/`

| File | Size | Folder |
|---|---|---|
| `bandit_lords_cleaver.png`, `oathkeeper.png`, `thornmothers_embrace.png` | 16×16 | `assets/textures/item/` |
| `bandit_lords_cleaver_held.json` + `.png`, `oathkeeper_held.json` + `.png`, `thornmothers_embrace_held.json` + `.png` | model + texture | `assets/models/item/`, `assets/textures/item/` |
| `.bbmodel` for the three held models | | `art/blockbench/` |

## 5. The 16×16 icons

Diagonal from bottom-left (grip) to top-right, 1-px ramp-1 outline of each material, lit from the top-left, transparent background.

| Icon | Layout | Must read as |
|---|---|---|
| **Cleaver** | Brass ring pommel at (1,14), handle 4 px (leather, 2 wrap stripes) up to (4,11). The **blade** is a big slab: a parallelogram from the handle's top along the diagonal to (13,2), 5 px wide, the **spine** on the top-left side and the **edge** on the bottom-right with 2 **chips** (1-px notches). Rust pixels along the spine. The scratched crown near the spine at about (7,6). | Heavier than anything else in the game so far |
| **Oathkeeper** | Like the Knightsteel longsword after the Pack 4 fix (3-px grip, pommel 2×2 at (1,13)–(2,14), tip at (14,1)), but the guard is **7 px** with sun-disc ends (2×2 brass blobs) and the **3×3 brass sun** at the guard's centre with one corner pixel missing (the missing ray). The blade's top-left edge all ramp 5. | A brighter, nobler cousin of the Knightsteel longsword |
| **Thornmother's Embrace** | The snath from (1,15) to (11,3), 1 px wide with a **bend** (it kinks 1 px at the middle like a branch), vine-green pixels spiralling every 3 px. At the top, the **thorn blade** curves from (11,3) out to the **left** and down, ending in a point at about (3,4): 2 px thick at the base, 1 px at the tip. 3 blossom pixels at (11,3)–(12,4), 2 leaf pixels lower on the snath. | A scythe, and alive |

## 6. The three 3D held models

Java Block/Item models, upright along Y, centred on X = 8, Z = 8, everything inside −16..32 on every axis.

### 6.1 The Bandit Lord's Cleaver (32 px)

| Cube | Size (W×H×D) | From → To | Notes |
|---|---|---|---|
| ring | 2×2×1 | 7, 0, 7.5 → 9, 2, 8.5 | Brass pommel ring (paint the hole dark) |
| handle | 2×10×2 | 7, 2, 7 → 9, 12, 9 | Leather wrap |
| collar | 2×1×2 | 7, 12, 7 → 9, 13, 9 | Steel, inflate 0.25 |
| blade | 8×18×1 | 7, 13, 7.5 → 15, 31, 8.5 | The slab. The **spine** is the x 7 side (in line with the handle); the edge is x 15. Paint chips on the edge, rust on the spine, the scratched crown near the top |
| spine_notch | 1×2×1 | 7, 29, 7.5 → 8, 31, 8.5 | Make it look **cut out**: paint it ramp 1 so the spine has a notch near the top |

Grip point: y = 6. The blade sticks out to **one side** (east) of the handle, like a real cleaver. That's correct.

### 6.2 Oathkeeper (32 px)

Copy your Knightsteel longsword (Spec 12 §6.1) and change it:

| Cube | Size (W×H×D) | From → To | Notes |
|---|---|---|---|
| pommel | 2×2×2 | 7, 0, 7 → 9, 2, 9 | Brass sun disc, inflate 0.25 |
| grip | 2×7×2 | 7, 2, 7 → 9, 9, 9 | Blue leather, brass wrap lines |
| guard | 10×1×2 | 3, 9, 7 → 13, 10, 9 | Brass |
| guard_disc_r | 1×2×2 | 2, 8.5, 7 → 3, 10.5, 9 | Sun-disc end |
| guard_disc_l | 1×2×2 | 13, 8.5, 7 → 14, 10.5, 9 | Sun-disc end |
| sun | 3×3×1 | 6.5, 8.5, 6.5 → 9.5, 11.5, 7.5 | **The sun in the guard's centre**, on its front face; paint the rays, one missing |
| blade | 2×20×1 | 7, 10, 7.5 → 9, 30, 8.5 | Knightsteel, a shine line on both edges, the ramp-2 fuller |
| tip | 1×2×1 | 7.5, 30, 7.5 → 8.5, 32, 8.5 | |

Grip point: y = 5.

### 6.3 Thornmother's Embrace (44 px tall, 22 px wide)

| Cube | Size (W×H×D) | From → To | Rotation | Notes |
|---|---|---|---|---|
| root_end | 2×2×2 | 7, −12, 7 → 9, −10, 9 | none | A knot of roots as the butt |
| snath_lower | 2×20×2 | 7, −10, 7 → 9, 10, 9 | none | Wood, the vine painted spiralling round |
| snath_upper | 2×18×2 | 7, 10, 7 → 9, 28, 9 | Z 5° (pivot 8, 10, 8) | The branch bends a little |
| hand_grip | 3×2×2 | 9, 6, 7 → 12, 8, 9 | none | The scythe's side handle (a short branch) |
| blossoms | 3×2×3 | 6.5, 27, 6.5 → 9.5, 29, 9.5 | none | Pink flower cluster, inflate 0.25 |
| blade_base | 6×3×1 | 1, 26, 7.5 → 7, 29, 8.5 | none | The thick base of the thorn, going **west** from the top of the snath |
| blade_mid | 6×2×1 | −5, 25, 7.5 → 1, 27, 8.5 | Z 22.5° (pivot 1, 26, 8) | Curving down |
| blade_tip | 4×1×1 | −9, 22, 7.5 → −5, 23, 8.5 | Z 45° (pivot −5, 23, 8) | The point, curving down more |

If the tip cubes don't meet neatly after rotation, nudge them 1 px: the blade must look like **one continuous curve**. Grip point: y = 3. Everything stays inside −16..32.

## 7. Done when

- [ ] Each weapon is recognisable as its boss's weapon (lay each icon next to a screenshot of its boss)
- [ ] The three story details show at 16×16: the scratched crown, the sun with a missing ray, the blossoms
- [ ] No glow, no gems, no runes; Oathkeeper has no tarnish
- [ ] Three held models inside −16..32, with the corrected Display numbers (screenshots in hand and in an item frame)
- [ ] Every colour from the ramps; no half-transparent pixels; files named and placed as in §4; art guide §8 checklist ticked

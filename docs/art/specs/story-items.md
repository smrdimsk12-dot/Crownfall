# Spec: Story items (19 icons)

> Asset #30. The items the whole story turns on: the **five Crown shards**, the **Heart of the End**, the **Crown of Dawn**, the **five Keepsakes**, the six **Oath tokens** and the **Chronicle** book. All 16×16 icons, pure pixel art, no models. A good job for a day when you don't want to open Blockbench.
> Read the Art guide first.

**The story in four lines:** the realm was held together by the **Crown of Dawn**, made of five elements. To save his dying daughter Elowen, the old king swore a terrible oath; the Crown took her soul and his, and he shattered it. Its five **shards** made five good people, the **Pentarchs**, into tragic monsters. The player defeats them one by one, and as each dies it is itself again for a moment and drops a **Keepsake**: a small thing that meant everything to it.

## 1. What it is

| Group | Items | What they are in the game |
|---|---|---|
| **Crown shards** (5) | `shard_of_wood`, `shard_of_fire`, `shard_of_water`, `shard_of_stone`, `shard_of_sky` | Each Pentarch (story boss) guards one. Getting one ends an act and opens the next tier. The player puts all five together at the end. |
| **Heart of the End** (1) | `heart_of_the_end` | Comes from the dragon egg. The last piece. |
| **Crown of Dawn** (1) | `crown_of_dawn` | The whole Crown, reforged at the very end. |
| **Keepsakes** (5) | `keepsake_carved_bird`, `keepsake_unfinished_ring`, `keepsake_ship_drawing`, `keepsake_old_spur`, `keepsake_squires_ribbon` | Small personal items the Pentarchs drop in their last moment of clarity. Reading one opens a page of the Chronicle. **These are the emotional heart of the pack.** |
| **Oath tokens** (6) | `oath_token_sun`, `oath_token_tide`, `oath_token_iron`, `oath_token_wild`, `oath_token_ember`, `oath_token_grave` | Earned at shrines; also shown in the Oath menu. |
| **Chronicle** (1) | `chronicle_of_the_realm` | The lore book that fills up as you play. |

That's **19 icons**.

## 2. The family rules

### 2.1 Crown shards: one broken crown

The five shards are **pieces of the same crown**. Each shard is the **same basic shape** (a piece of the crown's gold-brass **band** along the bottom with **one tall point** rising from it, broken off with jagged edges on both sides), and each has a **crystal of its element** set into the point.

- The band: brass ramps 2–5, 3 px tall, with a ramp-5 shine on the top edge. The broken ends are jagged (1-px steps).
- The point: a tall triangle above the band, filled with the element's crystal.
- Each shard's point is a **different shape** (so all five fit together as one crown, see §2.2), but the band is always the same height.
- Lay the five side by side on the review sheet: they should look like they **belong together**.

| Shard | Crystal | Ramps | Inside the crystal |
|---|---|---|---|
| Wood | Green crystal | Willow leaf 2–5 | A tiny 3-px leaf vein in ramp 5 |
| Fire | Orange-gold crystal | Candle flame 1–5 | A flame shape: ramp 5 core, ramp 3 edge |
| Water | Deep blue crystal | **Tide blue** (new, below) | A 1-px wave line across the middle |
| Stone | Dark grey-violet crystal | **Deep stone** (new) | A crack line (ramp 1) and a ramp-5 sparkle |
| Sky | Pale blue-white crystal | **Sky pale** (new) | A tiny 3-px cloud swirl |

### 2.2 How the shards fit (for the Crown icon)

On the `crown_of_dawn` icon the five points sit in a row on one band: Stone and Sky on the outside (short points), Fire and Water next in (taller), **Wood in the middle** (tallest), and the **Heart of the End** set in the band below the middle point. Plan the five shard shapes so the crown icon is the same shapes put together.

### 2.3 Keepsakes: small, worn, loved

Every Keepsake is **small on the icon** (it fills about 10×10, not the whole 16×16), **worn** (no shiny new things) and in **soft, warm colours**. They should feel like something you'd find in a dead grandparent's drawer. No glow, no sparkle pixels.

### 2.4 Oath tokens: six coins of one design

Every Oath token is a **round brass token** (12×12, a 1-px ramp-1 rim, ramp-5 shine on the top-left) with the Oath's **symbol embossed** in the middle in its own colour. Same token, six symbols.

## 3. New ramps

| Ramp | 1 darkest | 2 shadow | 3 base | 4 light | 5 highlight |
|---|---|---|---|---|---|
| Tide blue | `#14384A` | `#1E5470` | `#2E7896` | `#4E9CB8` | `#86C4D8` |
| Deep stone | `#2A2830` | `#3E3B46` | `#57535F` | `#74707C` | `#96929C` |
| Sky pale | `#5C7A9A` | `#7E9CBC` | `#A4C0DA` | `#C8DCEE` | `#E8F2FA` |
| End violet | `#2A1838` | `#44285A` | `#643C80` | `#8A5AA6` | `#B286CC` |

## 4. Every icon

### 4.1 Crown shards and the Crown

| Icon | Must show |
|---|---|
| `shard_of_wood` | The band across the bottom (y 11–13), jagged at both ends; the **tallest point** rising to y 1, the willow-leaf crystal inside with a leaf vein. A tiny tendril (vine green, 2 px) curling off one broken end. |
| `shard_of_fire` | Band; a point to y 3, the flame crystal. One ember pixel (candle flame 5) floating above it. |
| `shard_of_water` | Band; a point to y 3, tide blue crystal with a wave line. One drop pixel below the band. |
| `shard_of_stone` | Band; a short, **wide** point (to y 5, 6 px wide at its base), deep stone crystal with a crack. |
| `shard_of_sky` | Band; a short, **thin** point (to y 5) leaning a little outward, sky pale crystal with a cloud swirl. |
| `heart_of_the_end` | Not a shard: a **round gem** 8×8 in end violet with a ramp-5 sparkle, held in a small brass setting (prongs at four corners). It's the Crown's centre stone. |
| `crown_of_dawn` | The **whole crown**, 16 px wide, slightly from above: one continuous brass band with the five points (§2.2), the heart in the band's centre. All five crystals. This is the last item in the game, so make it the most beautiful icon you've drawn. |

### 4.2 Keepsakes

| Icon | Whose | Must show |
|---|---|---|
| `keepsake_carved_bird` | The Thornmother | The same **carved wooden bird** as on her model (Spec 18): pale carved wood, knife facets, a 1-px dark eye, a little round body and a tail. Sitting, side view, facing left. |
| `keepsake_unfinished_ring` | Forgefather | A **tiny ring** sized for a child: a brass circle 6×6 with a ramp-1 hole, **one side unfinished** (a gap of 1 px with rough, ramp-2 edges). A tiny hammer mark. |
| `keepsake_ship_drawing` | The Drowned King | A **child's drawing on paper**: a slightly crumpled sheet (linen ramps 3–5) with a corner folded, and on it a **wobbly ship** in crayon colours (a brown hull, a red sail, blue waves as a zig-zag) and a **yellow sun** in the corner. Draw it badly on purpose: a child made it. |
| `keepsake_old_spur` | The Hollow King | An **old knight's spur**: a U-shaped steel band (squire steel ramps 2–4, worn, a rust pixel) with a small **star rowel** (the spiky wheel) at the back. A scrap of blue leather strap. |
| `keepsake_squires_ribbon` | The Storm Paladin | A **faded blue ribbon** tied in a bow (heraldic blue ramps 3–5, faded), the two tails hanging down, one frayed. |

### 4.3 Oath tokens

| Icon | Symbol (embossed in the middle, 6×6) | Symbol colour |
|---|---|---|
| `oath_token_sun` | A sun disc with 8 rays | Candle flame 4–5 |
| `oath_token_tide` | A wave curling over | Tide blue 3–5 |
| `oath_token_iron` | A small kite shield | Knightsteel 3–5 |
| `oath_token_wild` | A three-leaf sprig | Willow leaf 3–5 |
| `oath_token_ember` | A flame | Copper 3–5 |
| `oath_token_grave` | A crescent moon over a short line (a grave mound) | Deep stone 3–5 |

### 4.4 The Chronicle

`chronicle_of_the_realm`: a thick old **book** seen from the front at a slight angle, 11×13: a **heraldic blue leather cover** with brass corner fittings, a brass **crown** stamped on the cover (3 points), a **ribbon bookmark** (bandit red) hanging out of the bottom, and the pages' edges (linen) showing on the right.

## 5. Files to make

| File | Size | Folder |
|---|---|---|
| The 19 icons, named exactly as the item IDs in §1, `.png` | 16×16 | `assets/textures/item/` |
| `story_items_review.png`: all 19 at **8× size** on one sheet, in the groups of §1 | | `art/review/` |

## 6. Done when

- [ ] The five shards read as pieces of the **same** crown; put together they make the `crown_of_dawn` icon
- [ ] Each Keepsake is small, worn and warm, and matches its story (the bird matches the Thornmother's model)
- [ ] The six Oath tokens are the same token with different symbols
- [ ] Every colour from the ramps (including the four new ones); no half-transparent pixels; no glow; 19 files named as in §1; art guide §8 checklist ticked

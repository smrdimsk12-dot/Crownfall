# Spec: Deepforge Dwarves (friendly NPCs: smith and trader)

> Asset #64. The **last free dwarves** of the Emberforge Highlands, the Deepforge clan, Brannoc's people (Spec 39, the Forgefather). Two friendly NPCs sharing **one model**: a **smith** who upgrades the player's gear, and a **trader** (a miner with a pack of ores). Short, wide, bearded, and the warmest people in a harsh land. Like the Pilgrim and Merchant (Spec 26), the challenge is **personality through idle poses**.
> Read the Art guide first, and Spec 39 §1 for the story.

## 1. What it is

When Brannoc welded himself into Forgefather, the Deepforge clan lost their greatest smith and their halls. A few dwarves still live in **camps at the edge of the Highlands**, in small stone shelters out of the heat, waiting for someone to free their old master. They're gruff on the surface and kind underneath: they feed the player, mend their gear, and tell stories about Brannoc "before".

- **Deepforge Smith:** works at an anvil. Repairs and **upgrades** gear (the code links it to the T4 smithing). Carries **Brannoc's old hammer** on her back: too big for her, she never uses it, she's keeping it for him.
- **Deepforge Trader:** a miner with a big ore pack and a pickaxe. Sells ores, coal, maps of the Highlands, and the rare Emberforge blocks.
- Both: **neutral**, never fight; they **hide** (crouch and cover their heads) when monsters come near.
- **Tier:** T4. **Where:** Emberforge Highlands camps, and near the Great Forge's entrance after Forgefather is beaten.
- **Size in game:** **1.5 blocks** tall (24 px), as wide as a player. Hitbox 0.7 × 1.5.
- **One model, two textures, toggled gear:**

| Variant | Texture | Shown gear bones |
|---|---|---|
| Smith | `deepforge_smith.png` | `apron`, `brannoc_hammer`, `smith_tongs` |
| Trader | `deepforge_trader.png` | `ore_pack`, `miner_cap`, `pickaxe` |

## 2. Design

**Silhouette words:** short, wide, solid, warm. Like a stone that grew a beard. Big hands, big boots, a **huge beard**.

| Variant | Look |
|---|---|
| **Smith** | A broad dwarf woman with **braided red-brown hair** and a **braided beard** (dwarves: always the beard, women too) tied with **bronze rings**, a thick **leather apron** with burn marks over a rolled-up shirt, heavy gloves, soot on her face. On her back on a strap, **Brannoc's hammer**: an old bronze forge hammer with a worn grip, too big for her. Tongs in one hand. |
| **Trader** | An older dwarf man with a **grey beard to his belt**, tucked into his belt, a **miner's cap** with a little **candle lantern** on the front, a padded jacket, a **pickaxe** over his shoulder, and a big **pack of ore lumps** (copper, iron, gold-coloured, a glowing ember crystal) on his back. A **tin whistle** tucked in his beard. |

**Colours:** Dwarf skin (Spec 39's ramp, used for both: the dwarves share it), hair: auburn (new) and hair grey, leather, linen, dwarven bronze, basalt, ember (only for the glowing ore pixel and the cap's candle flame: candle flame ramp).

### New ramps

| Ramp | 1 darkest | 2 shadow | 3 base | 4 light | 5 highlight |
|---|---|---|---|---|---|
| Auburn hair | `#3E1C10` | `#62301A` | `#8A4626` | `#AE6238` | `#CC8452` |
| Soot | `#1E1C1C` | `#2E2A2A` | `#403A38` | `#58504C` | `#726864` |

## 3. Concept prompt

> Character concept sheet of two friendly fantasy dwarves, front and back views. First, a short broad dwarf woman blacksmith with braided red-brown hair and a braided beard tied with bronze rings, soot on her cheeks, a thick scorched leather apron over a rolled-up linen shirt, heavy leather gloves, iron tongs in one hand, and an old oversized bronze forge hammer strapped across her back. Second, an old dwarf miner with a long grey beard tucked into his belt, a leather miner's cap with a small candle lantern on the front, a padded brown jacket, a pickaxe over his shoulder, and a big backpack full of ore lumps of copper, iron and one softly glowing orange crystal, a tin whistle tucked in his beard. Short and wide with big hands and boots, warm and gruff, bright storybook fantasy colours, blocky shapes, plain light background. No horns, no skulls, no pipes, no text.

Save picks in `art/concepts/deepforge_dwarves/`.

## 4. Files to make

| File | Folder |
|---|---|
| `deepforge_dwarf.bbmodel` | `art/blockbench/` |
| `deepforge_dwarf.geo.json` | `assets/geo/` |
| `deepforge_dwarf.animation.json` | `assets/animations/` |
| `deepforge_smith.png`, `deepforge_trader.png` (64×64, same layout), `deepforge_trader_glow.png` | `assets/textures/entity/` |

## 5. Model

Dwarf proportions: **short legs** (6 px), a **wide torso** (10 px wide), a big head, long strong arms. Everything is about 3/4 of a player in height but just as wide.

### 5.1 Bone hierarchy

```
root                       pivot 0, 0, 0
├── right_leg              pivot R2.5, 6, 0
├── left_leg               pivot L2.5, 6, 0
└── body                   pivot 0, 6, 0
    ├── apron              pivot 0, 14, -3      (smith; swings)
    ├── brannoc_hammer     pivot 0, 14, 3       (smith; on her back)
    ├── ore_pack           pivot 0, 13, 3       (trader)
    ├── head               pivot 0, 16, 0
    │   ├── beard          pivot 0, 14, -3.5    (swings)
    │   └── miner_cap      pivot 0, 24, 0       (trader)
    ├── right_arm          pivot R6, 15, 0
    │   └── right_hand     pivot R6.5, 6, 0
    │       └── pickaxe    (trader, on the shoulder at rest)
    └── left_arm           pivot L6, 15, 0
        └── left_hand      pivot L6.5, 6, 0
            └── smith_tongs (smith)
```

### 5.2 Cubes

| Bone | Cube | Size (W×H×D) | From → To | Inflate | Notes |
|---|---|---|---|---|---|
| legs | leg | 4×6×5 | R0.5..R4.5 / L0.5..L4.5, 0..6, −2.5..2.5 | 0 | Big boots painted on the bottom 3 rows; mirror UV |
| body | torso | 10×10×6 | −5..5, 6..16, −3..3 | 0 | Wide and solid |
| body | belt | 10×2×6 | −5..5, 6..8, −3..3 | 0.25 | A thick belt with a bronze buckle |
| apron | apron | 8×11×1 | −4..4, 3..14, −4..−3 | 0 | Down to the knees |
| brannoc_hammer | haft | 1×14×1 | −0.5..0.5, 6..20, 3..4 | 0 | Rotated 35° on Z: across her back, the head over her right shoulder |
| brannoc_hammer | hammer_head | 5×3×3 | −2.5..2.5, 19..22, 2..5 | 0 | Bronze, a ridge painted round it |
| ore_pack | pack | 8×9×5 | −4..4, 8..17, 3..8 | 0 | Leather sack |
| ore_pack | ore_top | 6×3×4 | −3..3, 17..20, 3.5..7.5 | 0 | Ore lumps piled out of the top (paint each lump) |
| ore_pack | ore_crystal | 2×3×2 | L1..L3, 18..21, 5..7 | 0 | The **glowing ember crystal** (see §6) |
| head | head | 8×8×8 | −4..4, 16..24, −4..4 | 0 | Big head |
| head | nose | 2×2×1 | −1..1, 18..20, −5..−4 | 0 | A big round nose |
| head | brows | 8×1×1 | −4..4, 21..22, −4.5..−4 | 0 | Bushy eyebrows |
| beard | beard | 8×8×2 | −4..4, 8..16, −5..−3 | 0 | From the cheeks to the belt (smith: braided; trader: long, tucked into the belt) |
| beard | moustache | 6×2×1 | −3..3, 16..18, −5..−4 | 0 | |
| miner_cap | cap | 8×3×8 | −4..4, 23..26, −4..4 | 0.5 | Leather |
| miner_cap | candle | 2×3×2 | −1..1, 23..26, −5.5..−3.5 | 0 | The little lantern on the front (brass frame, a candle flame inside) |
| arms | arm | 4×10×4 | R5..R9 / L5..L9, 6..16, −2..2 | 0 | Long, strong, big hands painted on the bottom 3 rows; mirror UV |
| pickaxe | handle | 1×12×1 | R6.5..R7.5, 4..16, −0.5..0.5 | 0 | |
| pickaxe | pick_head | 1×1×7 | R6.5..R7.5, 15..16, −3.5..3.5 | 0 | Iron, slightly curved (paint) |
| smith_tongs | tongs | 1×1×8 | L6.5..L7.5, 5..6, −8..0 | 0 | Iron tongs pointing forward |

**About 23 cubes** (budget 60).

**Rest pose:** standing square, feet apart, arms a little out from the wide body (5°). The trader's pickaxe rests on his right shoulder (`right_arm` 30° forward and up, the pick over the shoulder behind his head).

## 6. Texture (64×64, two files)

| Part | Smith | Trader |
|---|---|---|
| head | Dwarf skin, **soot smudges** on the cheeks and forehead (soot ramps 2–3), kind dark eyes (2×1, ramp 1 with a linen-5 glint), a broad smile under the beard. **Auburn hair** in two **braids** (painted down the back of the head). | Dwarf skin with **wrinkles** (ramp 2 lines at the eyes), a ruddy nose (skin ramp 4 with a ramp-3 dot), grey hair, kind squinting eyes. |
| beard | Auburn, **braided**: a zigzag pattern (ramps 2/4) down the middle, two **bronze rings** (dwarven bronze 3–5) near the end. | Hair grey, long straight strands, tucked in the belt (the bottom rows hidden behind the belt colour), a **tin whistle** (squire steel 3–5) peeking out. |
| torso | A rolled-up **linen shirt** (linen 3–4), the forearms bare with soot. | A **padded jacket** (leather 2–3 with quilting lines, ramp 1), brass buttons. |
| apron | Thick leather (leather 1–3), **burn marks** (soot ramp 1 holes with an ember-3 edge pixel), a pocket with a file sticking out. | (hidden) |
| belt | Leather, a **bronze buckle** with an anvil shape. | Leather, a bronze buckle, a pouch. |
| legs | Brown trousers, **heavy boots** (leather 1–2, bronze toe caps). | Same, muddier. |
| gear | **Brannoc's hammer**: dwarven bronze 2–5, worn shiny at the grip, a **tiny engraved ring** pattern on its head (the same ring as Forgefather's Keepsake: 3 px, bronze 5). Tongs: Knightsteel ramps 1–3. | **Ore pack**: leather sack, lumps of copper (Spec 7's copper ramp), iron (squire steel 2–4), a gold-coloured lump (dull gold), coal (soot). The **ember crystal**: ember ramps 3–5. Pickaxe: carved wood handle, squire steel head. Cap: leather, the candle lantern brass with a candle flame (candle flame ramp). |

**Glow:** one small glow texture for the **trader only**, `deepforge_trader_glow.png` (64×64, same layout): just the **ember crystal** and the **cap's candle flame**. Everything else transparent. The smith has no glow texture.

## 7. Animations

File: `deepforge_dwarf.animation.json`. Names start with `animation.deepforge_dwarf.`.

| Name | Length | Loop | Used by | Priority |
|---|---|---|---|---|
| `idle` | 3.0 s | Loop | Both | A |
| `walk` | 0.8 s | Loop | Both | A |
| `greet` | 1.6 s | Play once | Both | A |
| `hide` | 1.0 s | Loop | Both (monsters near) | A |
| `hammer` | 1.2 s | Loop | Smith (at the anvil) | B |
| `upgrade_done` | 2.0 s | Play once | Smith (the upgrade screen finishes) | B |
| `show_ore` | 2.0 s | Play once | Trader (trade screen opens) | B |
| `whistle` | 3.0 s | Play once | Trader (idle variant) | B |
| `remember` | 4.0 s | Play once | Smith (idle variant, rare) | B |

Sounds: `crownfall:entity.deepforge_dwarf.greet` (a gruff "Hm!"), `.laugh`, `.whistle`, `.clang`.

**`idle`** (loop 3.0 s): a solid, rocking stance. `body` rocks ±2° side to side, the `beard` sways 3° 0.1 s late. Smith: hands on hips (both arms 20° out, 30° bent back), a nod at 2.0. Trader: shifts the pack (`ore_pack` jiggles 2° at 1.5), scratches his beard (`left_arm` up 60° to the chin at 2.2, back at 2.8).

**`walk`** (loop 0.8 s): a short-legged **stomp**: legs ±30°, arms ±20° (long arms swinging), `body` rolls ±4° with each step (a waddle), `root` bobs 1 px. The beard and apron swing 0.1 s late.

**`greet`** (once 1.6 s): Smith: raises a fist (`right_arm` 150° up) and grins (no face bone: just the pose), `head` tilts 10°. Trader: lifts the cap (`left_arm` up, `miner_cap` up 2 px at 0.5, back at 1.1) with a nod. Sound: greet at 0.2.

**`hide`** (loop 1.0 s): crouches (`root` down 3 px, legs bent 40°), both arms over the head (150° up and 40° in, hands on top), `head` 20° down; a small tremble (`body` ±1° every 0.25 s).

**`hammer`** (loop 1.2 s, at an anvil block in front of her): the tongs hold the work (`left_arm` 50° forward, steady). She strikes with a **small hammer** that the code puts in her right hand as a held item (never Brannoc's hammer: she never uses it). `right_arm` up 140° at 0.0, **down** to 40° at 0.3 (the strike), back up by 0.9. `body` leans 5° into the strike. Sound: clang at 0.3.

**`upgrade_done`** (once 2.0 s): holds the finished piece up to look at it (`left_arm` 120° up, `head` 20° up) at 0.6, a satisfied nod at 1.2, then offers it forward (both arms 70° forward) at 1.6. Sound: laugh at 1.2.

**`show_ore`** (once 2.0 s): swings the `ore_pack` round to the front (rotated 180° on Y and 6 px forward at 0.6), pulls out a lump with the right hand (`right_arm` 80° forward and 30° up at 1.0), holds it up to the light at 1.4.

**`whistle`** (once 3.0 s): pulls the tin whistle out (`right_arm` up to the mouth, 120° up and 40° in, at 0.4), plays (fingers: `right_hand` wiggles ±5° every 0.2 s), `head` sways ±5° to the tune, puts it back at 2.6. Sound: whistle at 0.5.

**`remember`** (once 4.0 s, rare): she stops, reaches back and **touches Brannoc's hammer** on her back (`right_arm` 160° up and back, the hand on the hammer head) at 0.8, `head` 15° down, still, for 2 s; a slow breath (`body` up 0.5 px at 2.0); lets go at 3.4 and goes back to `idle`. No sound. This is the quiet story moment: keep it gentle.

## 8. Done when

- [ ] Bone names exactly as in §5.1 (the code toggles `apron`, `brannoc_hammer`, `smith_tongs`, `ore_pack`, `miner_cap`, `pickaxe`)
- [ ] Short, wide and solid: clearly dwarves next to a player; two very different silhouettes (hammer on the back vs ore pack and cap)
- [ ] Brannoc's hammer has the tiny ring on its head; the `remember` animation is gentle
- [ ] The trader's glow texture shows only the crystal and the candle; the smith has none
- [ ] Friendly faces; they read as safe at a glance
- [ ] All A, then B animations; files named and placed as in §4; concepts saved; art guide §8 checklist ticked

# Spec: Wandering Pilgrim and Travelling Merchant (neutral NPCs)

> Asset #26. Two friendly travellers on the roads, sharing **one model**: the pilgrim (who walks to the Sun shrines and gives small quests and lore) and the merchant (who carries his whole shop in a **huge backpack**). They make the roads feel alive. Simple animations; the challenge is **personality through idle poses**.
> Read the Art guide first.

## 1. What it is

- **Wandering Pilgrim:** a traveller of the Church of the Sun walking from shrine to shrine. Gives the player a blessing, short lore lines, and small "carry this letter" quests. Kneels to pray at shrines.
- **Travelling Merchant:** a cheerful trader with an enormous backpack hung with pots, pans and lanterns. Sells odds and ends and rare maps.
- Both: **neutral**, never fight; they flee from monsters.
- **Tier:** any (T0–T3 roads). **Size in game:** player-sized, **2 blocks** (32 px; the merchant's backpack reaches 40 px).
- **One model, two textures, toggled gear:**

| Variant | Texture | Shown gear bones |
|---|---|---|
| Pilgrim | `traveller_pilgrim.png` | `pilgrim_hat`, `pilgrim_staff`, `sun_pendant` |
| Merchant | `traveller_merchant.png` | `backpack`, `merchant_cap`, `coin_purse` |

## 2. Design

| Variant | Look |
|---|---|
| **Pilgrim** | An older traveller in a long **undyed linen robe** with a blue Sun sash, a wide **pilgrim's hat** with a **scallop shell badge** on the turned-up front, a tall walking **staff** with a gourd water bottle tied near the top, a brass sun pendant, sandals, a kind weathered face with a grey beard. |
| **Merchant** | A round, cheerful trader in a **mustard and red patchwork coat** (goblin cloth and bandit red ramps), a floppy **cap** with a feather, a big friendly moustache, a jingling **coin purse** at the belt, and a **huge backpack** taller than his head: pots, a pan, a rolled rug, a lantern and a birdcage tied on. |

**Colours:** linen, heraldic blue (sash), brass, leather, goblin cloth (mustard), bandit red (patches), skin A/B/C, hair grey.

## 3. Concept prompt

> Character concept sheet of two friendly medieval travellers, front and back views. First, an old pilgrim in a long undyed linen robe with a blue sash, a wide-brimmed pilgrim's hat with a scallop shell badge, a tall wooden walking staff with a gourd water bottle tied on, a small brass sun pendant, sandals, a kind weathered face with a grey beard. Second, a round cheerful travelling merchant in a mustard and red patchwork coat, a floppy cap with a feather, a big friendly moustache, a coin purse on his belt, and an enormous backpack taller than his head with pots, a frying pan, a rolled rug, a lantern and a little birdcage tied to it. Warm and welcoming, bright storybook fantasy colours, blocky shapes, plain light background. No text.

Save picks in `art/concepts/travellers/`.

## 4. Files to make

| File | Folder |
|---|---|
| `traveller.bbmodel` | `art/blockbench/` |
| `traveller.geo.json` | `assets/geo/` |
| `traveller.animation.json` | `assets/animations/` |
| `traveller_pilgrim.png`, `traveller_merchant.png` (64×64, same layout) | `assets/textures/entity/` |

## 5. Model

Player proportions (like the Bandit). A **robe** layer over the legs for both (the merchant's coat is long too).

### 5.1 Bone hierarchy

```
root                       pivot 0, 0, 0
├── right_leg              pivot R2, 12, 0
├── left_leg               pivot L2, 12, 0
├── robe                   pivot 0, 12, 0       (long robe or coat skirt; swings)
└── body                   pivot 0, 12, 0
    ├── backpack           pivot 0, 22, 2       (merchant)
    │   └── birdcage       pivot R4, 34, 6      (swings)
    ├── coin_purse         pivot L3, 12, -2     (merchant)
    ├── sun_pendant        pivot 0, 22, -2.5    (pilgrim)
    ├── head               pivot 0, 24, 0
    │   ├── pilgrim_hat    pivot 0, 32, 0
    │   └── merchant_cap   pivot 0, 32, 0
    ├── right_arm          pivot R5, 22, 0
    │   └── right_hand     pivot R6, 13, 0
    │       └── pilgrim_staff
    └── left_arm           pivot L5, 22, 0
        └── left_hand      pivot L6, 13, 0
```

### 5.2 Cubes

| Bone | Cube | Size (W×H×D) | From → To | Inflate | Notes |
|---|---|---|---|---|---|
| legs | leg | 4×12×4 | R0..R4 / L0..L4, 0..12, −2..2 | 0 | Mirror UV |
| robe | skirt | 8×10×4 | −4..4, 2..12, −2..2 | 0.75 | Robe or coat skirt to the shins |
| body | torso | 8×12×4 | −4..4, 12..24, −2..2 | 0.25 | |
| body | belt | 8×2×4 | −4..4, 12..14, −2..2 | 0.5 | Sash (pilgrim) or belt (merchant) |
| backpack | pack | 8×14×6 | −4..4, 14..28, 2..8 | 0 | Huge; tied-on gear cubes below |
| backpack | rug | 10×3×3 | −5..5, 28..31, 3..6 | 0 | Rolled rug on top |
| backpack | pot | 4×3×4 | L3..L7, 18..21, 3..7 | 0 | Pot hanging on the left side |
| backpack | pan | 1×5×5 | R4..R5, 19..24, 3..8 | 0 | Frying pan on the right |
| backpack | lantern | 2×3×2 | −1..1, 31..34, 4..6 | 0 | On top of the rug |
| birdcage | cage | 3×4×3 | R3..R6, 30..34, 5..8 | 0 | A little bird painted inside |
| coin_purse | purse | 2×3×1 | L2..L4, 10..13, −3..−2 | 0 | |
| sun_pendant | pendant | 2×2×1 | −1..1, 19..21, −3..−2 | 0 | Brass sun |
| head | head | 8×8×8 | −4..4, 24..32, −4..4 | 0 | |
| head | beard / moustache | 6×3×1 | −3..3, 23..26, −5..−4 | 0 | Pilgrim beard / merchant moustache (paint) |
| pilgrim_hat | crown | 7×3×7 | −3.5..3.5, 31..34, −3.5..3.5 | 0.25 | |
| pilgrim_hat | brim | 14×1×14 | −7..7, 31..32, −7..7 | 0 | Wide; bone tilted 10° up at the front |
| merchant_cap | cap | 8×3×8 | −4..4, 31..34, −4..4 | 0.5 | Floppy: the top flops to the right (cube rotated 22.5° on Z) |
| merchant_cap | feather | 1×5×1 | R3..R4, 33..38, 0..1 | 0 | |
| arms | arm | 4×12×4 | R4..R8 / L4..L8, 12..24, −2..2 | 0.25 | Wide sleeves; mirror UV |
| pilgrim_staff | staff | 1×30×1 | R5.5..R6.5, −2..28, −2.5..−1.5 | 0 | Tall walking staff, held upright in front of the hand |
| pilgrim_staff | gourd | 2×3×2 | R5..R7, 22..25, −3..−1 | 0 | Water gourd tied on |

**About 26 cubes** (budget 60).

**Rest pose:** standing, arms down, the staff upright in the right hand.

## 6. Texture (64×64, two files)

| Part | Pilgrim | Merchant |
|---|---|---|
| head | Skin A or C, a kind weathered face (smile lines), grey hair and a **grey beard** (hair grey). | Skin A, round rosy cheeks (skin ramp 4 with a ramp-3 dot), a **big brown moustache** curling up, a wide smile. |
| torso / robe | **Undyed linen robe** (linen ramps 2–4) with patches, a **heraldic blue sash** across the chest to the hip, frayed hem. | **Patchwork coat**: squares of goblin cloth mustard and bandit red, stitched (ramp-1 dashes), brass buttons. |
| arms | Linen sleeves, rolled up, skin hands. | Coat sleeves with red cuffs. |
| legs | Linen trousers, **sandals** (leather straps on skin feet). | Brown trousers, leather boots. |
| hat / cap | Felt hat (leather ramps 3–4), a **scallop shell badge** (linen 4–5) on the turned-up front. | Floppy red cap, a mustard feather. |
| gear | Staff: pale wood (carved wood ramp), a gourd (goblin cloth ramps 3–4). Brass sun pendant. | Backpack: leather with straps, a striped rug (bandit red and linen), a **copper pot** (Spec 7's copper ramp), an iron pan, a brass lantern, a birdcage with a tiny **yellow bird** (candle flame ramp 4). Coin purse: leather with a brass coin pixel peeking out. |

## 7. Animations

File: `traveller.animation.json`. Names start with `animation.traveller.`.

| Name | Length | Loop | Used by | Priority |
|---|---|---|---|---|
| `idle` | 3.0 s | Loop | Both | A |
| `walk` | 1.2 s | Loop | Both | A |
| `greet` | 1.6 s | Play once | Both (when a player comes near) | A |
| `flee` | 0.6 s | Loop | Both | A |
| `pray` | 3.0 s | Loop | Pilgrim (at a shrine) | B |
| `bless` | 2.0 s | Play once | Pilgrim (gives a blessing) | B |
| `show_wares` | 2.0 s | Play once | Merchant (trade screen opens) | B |
| `count_coins` | 2.4 s | Loop | Merchant (idle variant) | B |

Sounds: `crownfall:entity.traveller.greet`, `.hum`, `.jingle` (pots and coins), `.gasp`.

**`idle`** (loop 3.0 s): Pilgrim leans on the staff (`body` 5° right, `right_arm` 15° forward), looks around slowly. Merchant shifts the pack's weight (`body` 3° forward, a shrug at 1.5: arms up 1 px, `backpack` jiggles 3°, the birdcage swings 8°). Sound: hum at 1.0.

**`walk`** (loop 1.2 s): a steady traveller's walk: legs ±25°, arms ±12°, the `robe` swinging ±5° 0.1 s late. Pilgrim: the staff planted every other step (`right_arm` 20° forward at 0.0, lifted to 35° at 0.6). Merchant: `body` 5° forward under the pack's weight, the `backpack` bouncing 1 px on each step, the birdcage swinging ±10°. Sound: jingle at 0.3 and 0.9 (merchant).

**`greet`** (once 1.6 s): Pilgrim raises an open hand (`left_arm` 150° up) and bows his head 15°. Merchant **sweeps off his cap** (`left_arm` up to the cap at 0.4, the `merchant_cap` lifted 2 px and swept out to the side at 0.8, back on at 1.3) with a little bow (`body` 15° forward). Sound: greet at 0.3.

**`flee`** (loop 0.6 s): a panicked run: legs ±45°, arms flailing up (both 120° up ±20°), `body` 10° forward; the merchant's pack bounces 2 px and the pots swing wildly. Sound: gasp (first loop).

**`pray`** (loop 3.0 s): kneels (no knees: `root` down 6 px and legs 90° back so he sits on his heels), hands together in front (both arms 60° forward and 35° in), `head` 20° down; at 1.5 `head` lifts 5° and the hands rise 5°. The staff lies on the ground beside him (rotated 90° to lie flat).

**`bless`** (once 2.0 s): raises the staff high (`right_arm` 160° up), the other hand over the player (`left_arm` 90° forward, palm down) at 0.6; holds to 1.4; back at 2.0.

**`show_wares`** (once 2.0 s): swings the backpack round to the front (`backpack` rotated 180° on Y and moved 8 px forward at 0.6), opens his arms wide (both 70° out) at 1.0, then back at 2.0.

**`count_coins`** (loop 2.4 s): holds the purse in the left hand (`left_arm` 60° forward), picks coins out with the right (`right_arm` 60° forward and 20° in, tapping down 5° at 0.4, 0.8, 1.2), nods `head` 5° with each tap. Sound: jingle at 0.4.

## 8. Done when

- [ ] Bone names exactly as in §5.1 (the code toggles `pilgrim_hat`, `pilgrim_staff`, `sun_pendant`, `backpack`, `merchant_cap`, `coin_purse`)
- [ ] Two very different silhouettes from one model: tall hat and staff vs huge backpack
- [ ] Friendly faces; they read as safe at a glance
- [ ] All A, then B animations; files named and placed as in §4; concepts saved; art guide §8 checklist ticked

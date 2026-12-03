# Spec: Ser Aldric the Grey (the player's companion)

> Asset #65. The most important character in the pack after the player: the old knight who finds you in the burned village and walks the whole story with you. He gives the quests, he fights beside you in Act VI, and he holds the Throne Gate at the end so you can get through. Player-sized, one model, **lots of small acting** animations. Take your time on his face: players will look at it more than any boss.
> Read the Art guide first, and the Pilgrim and Merchant spec (Spec 26) for how NPC idle poses carry personality.

## 1. What it is

**Ser Aldric the Grey** was the Hollow Emperor's **sworn shield** twenty years ago, and the one member of the Pentarchy who **refused** to follow the king into his bargain. He's spent twenty years wandering and trying to forgive himself. He's **funny, tired and kind**, he calls the player "lad" or "lass", and he never talks about the past unless you push.

**His story (show it in the art):**
- His armor is **good royal plate, very old**: the crown emblem on his chest has been **scratched out** on purpose (he couldn't bear to wear it, couldn't bear to throw it away).
- His left boot has a **spur**; the right one is **missing**: Hollin, his best friend (the Hollow King, Spec 66), kept the other one. When you beat the Hollow King, the spur drops as the Keepsake, and Aldric's boots match again.
- A **faded blue ribbon** is tied round the hilt of his sword: Seraphine's (Spec 71) twin, from the day he knighted her.

- **Role:** NPC, never hostile. Follows the player in story quests, fights beside them in Act VI (the code makes him a helper with his own health; he kneels when "beaten" and gets up after the fight).
- **Size in game:** player-sized, **2 blocks** (32 px). A big man: a little broader than a player.
- **Texture:** `ser_aldric.png` (64×64). **One** extra bone variant: the second spur (`spur_right`), hidden until the code shows it after Act VI.

## 2. Design

**Silhouette words:** tall, broad, stooped a little, grey. From 20 blocks: **an old knight in a long grey travelling cloak with the hood down, a big sword on his hip and a walking stick**.

| Part | Look |
|---|---|
| Head | A **weathered old face**, about 60: a broken nose, deep smile lines, a short **grey beard** and long grey hair tied back, bushy brows, kind **grey-blue eyes**. One small **scar** across the left eyebrow. |
| Body | Old **royal plate** over a padded gambeson, dented and patched, the **crown on the breastplate scratched out** (deep scratches across it). A **long grey cloak** with the hood down, frayed at the hem. |
| Arms | Plate pauldrons and vambraces, **bare hands** (big, scarred knuckles), a leather bracer on the left. |
| Legs | Plate greaves over gambeson trousers, worn leather boots with **one spur** (left). |
| Gear | A **longsword** in a plain leather scabbard on his left hip (the blue ribbon tied round the hilt), a **walking stick** of rough ash wood in his left hand, a small **pack** (bedroll, a dented pot) on his back. |

**Colours:** Squire steel ramps 2–4 for the old plate (not shiny), faded crown blue for the gambeson showing at the joints, a grey cloak (hair grey ramps 2–4), leather, skin A, hair grey (hair and beard), heraldic blue 3–5 (faded) for the ribbon.

### New ramps

| Ramp | 1 darkest | 2 shadow | 3 base | 4 light | 5 highlight |
|---|---|---|---|---|---|
| Travel grey (cloak) | `#3A3A3C` | `#545456` | `#707072` | `#8E8E8E` | `#AEADAB` |

## 3. Concept prompt

> Character concept sheet of an old knight-errant, front, side and back views: a tall broad man about sixty with a weathered kind face, a broken nose, deep smile lines, a short grey beard, long grey hair tied back, bushy brows and a small scar over the left eyebrow. He wears old dented royal plate armor over a faded blue padded gambeson; the crown emblem on his breastplate has been deliberately scratched out. A long frayed grey travelling cloak with the hood down, plate pauldrons, bare big scarred hands, worn leather boots with a single spur on the left boot only. A plain longsword on his left hip with a faded blue ribbon tied round the hilt, a rough ash walking stick in his left hand, a small pack with a bedroll and a dented pot. Tired, funny, kind, a little sad. Bright storybook fantasy colours, simple blocky shapes that could be built from cubes, plain light background. No skulls, no dragons, no text.

Save picks in `art/concepts/ser_aldric/`.

## 4. Files to make

| File | Folder |
|---|---|
| `ser_aldric.bbmodel` | `art/blockbench/` |
| `ser_aldric.geo.json` | `assets/geo/` |
| `ser_aldric.animation.json` | `assets/animations/` |
| `ser_aldric.png` (64×64) | `assets/textures/entity/` |

## 5. Model

Player proportions (like the Bandit, Spec 2), a little broader in the shoulders.

### 5.1 Bone hierarchy

```
root                       pivot 0, 0, 0
├── right_leg              pivot R2, 12, 0
│   └── spur_right         pivot R2, 1, 2.5     (hidden until the code shows it)
├── left_leg               pivot L2, 12, 0
│   └── spur_left          pivot L2, 1, 2.5
└── body                   pivot 0, 12, 0
    ├── cloak              pivot 0, 24, 2.5     (swings)
    ├── pack               pivot 0, 22, 2.5
    ├── scabbard           pivot L4, 13, -1     (the sword at rest)
    │   └── sheathed_sword pivot L4, 13, -1     (hidden when he draws it)
    ├── head               pivot 0, 24, 0       (the code turns this)
    ├── right_arm          pivot R5, 22, 0
    │   └── right_hand     pivot R6, 13, 0
    │       └── drawn_sword (hidden until he fights)
    └── left_arm           pivot L5, 22, 0
        └── left_hand      pivot L6, 13, 0
            └── walking_stick
```

### 5.2 Cubes

| Bone | Cube | Size (W×H×D) | From → To | Inflate | Notes |
|---|---|---|---|---|---|
| legs | leg | 4×12×4 | R0..R4 / L0..L4, 0..12, −2..2 | 0 | Greaves over the boot tops; mirror UV |
| spur_left / spur_right | spur | 1×1×2 | L1.5..L2.5 / R1.5..R2.5, 0.5..1.5, 2..4 | 0 | A steel spur with a tiny star rowel (paint) |
| body | torso | 8×12×4 | −4..4, 12..24, −2..2 | 0.5 | Plate over gambeson (a little broader than a player) |
| body | belt | 8×2×4 | −4..4, 12..14, −2..2 | 0.75 | |
| cloak | cloak | 9×20×1 | −4.5..4.5, 4..24, 2.5..3.5 | 0 | Long, frayed hem (transparent notches at the bottom) |
| cloak | hood | 8×3×3 | −4..4, 22..25, 2..5 | 0 | The hood down, bunched at the back of the neck |
| pack | bedroll | 8×3×3 | −4..4, 20..23, 3.5..6.5 | 0 | Rolled blanket on top |
| pack | pot | 3×3×3 | L1..L4, 15..18, 3.5..6.5 | 0 | A dented pot tied on |
| scabbard | scabbard | 1×12×2 | L4..L5, 2..14, −2..0 | 0 | Rotated 22.5° (tip back) |
| sheathed_sword | hilt | 1×5×1 | L4..L5, 14..19, −1.5..−0.5 | 0 | The grip and pommel sticking up; the **blue ribbon** painted round it |
| sheathed_sword | guard | 3×1×1 | L3..L6, 14..15, −1.5..−0.5 | 0 | |
| head | head | 8×8×8 | −4..4, 24..32, −4..4 | 0 | |
| head | hair_tail | 2×4×1 | −1..1, 22..26, 4..5 | 0 | The hair tied back |
| arms | pauldron | 5×3×5 | R4..R9 / L4..L9, 21..24, −2.5..2.5 | 0.25 | Old plate; mirror UV |
| arms | arm | 4×12×4 | R4..R8 / L4..L8, 12..24, −2..2 | 0 | Vambraces, bare hands at the bottom |
| walking_stick | stick | 1×18×1 | L5.5..L6.5, −2..16, −2.5..−1.5 | 0 | Rough ash, a knot painted halfway |
| drawn_sword | grip | 1×4×1 | R5.5..R6.5, 11..15, −1.5..−0.5 | 0 | |
| drawn_sword | guard | 1×1×4 | R5.5..R6.5, 11..12, −3..1 | 0 | |
| drawn_sword | blade | 1×1×14 | R5.5..R6.5, 11..12, −17..−3 | 0 | Pointing forward when the arm is raised 50°; old steel, notched edge |

**About 22 cubes.**

**Rest pose:** standing a little stooped (`body` 3° forward), weight on the stick in his left hand, the sword sheathed. The drawn sword hidden, `spur_right` hidden.

## 6. Texture (`ser_aldric.png`, 64×64)

| Part | Paint |
|---|---|
| Face | Skin A ramps 2–4, **weathered**: smile lines at the eyes (ramp 2 dashes), a broken nose (a 1-px kink, ramp 2 shadow on one side), the **scar** over the left brow (a ramp-4 line). Eyes 1×1 grey-blue (faded crown blue 3) with a linen-5 glint, under bushy grey brows (hair grey 4). |
| Hair and beard | Hair grey ramps 2–5: the hair combed back and tied, a short trimmed beard with a darker moustache (ramp 2). |
| Plate | Squire steel ramps 2–4, **dull** (no bright shine line: it's old), dents (ramp 2 crescents with a ramp-4 edge), a patch riveted on the left side. **The scratched-out crown**: the crown emblem on the chest (squire steel 4, 5 wide) with **3 deep diagonal scratches** through it (ramp 1 lines with ramp-5 edge pixels). |
| Gambeson | Faded crown blue ramps 2–4 showing at the waist, the elbows and the knees, quilted lines. |
| Cloak | **Travel grey** ramps 1–4, heavy folds, the hem darker and frayed, mud stains (swamp mud ramp 2) at the bottom. |
| Hands | Skin A, scarred knuckles (ramp 2 dots), a leather bracer on the left. |
| Boots | Leather ramps 1–3, worn; the spur squire steel 3–5. |
| Sword | Scabbard leather, hilt wrapped leather, pommel steel, the **ribbon** heraldic blue 3–5 (faded, one tail frayed: the same ribbon as the Storm Paladin's Keepsake, Spec 30). Drawn blade: squire steel 3–5, one notch in the edge. |
| Stick and pack | Carved wood (pale) ramps 2–4 for the stick; the bedroll linen 2–4 with a red stripe (bandit red 3); the pot copper, dented. |

## 7. Animations

File: `ser_aldric.animation.json`. Names start with `animation.ser_aldric.`.

| Name | Length | Loop | Used | Priority |
|---|---|---|---|---|
| `idle` | 4.0 s | Loop | Standing about | A |
| `walk` | 1.2 s | Loop | Following the player | A |
| `talk` | 2.0 s | Loop | While a quest dialogue is open | A |
| `draw_sword` | 0.8 s | Play once | Before a fight | A |
| `fight_idle` | 1.6 s | Loop | Sword drawn | A |
| `slash` | 1.0 s | Play once, hit 0.45 | Fighting beside the player | A |
| `kneel_beaten` | 1.2 s | Play once, holds on the last frame | His health runs out in a fight (he isn't dead) | A |
| `sheathe` | 0.8 s | Play once | After a fight | B |
| `laugh` | 1.6 s | Play once | A quest line marked funny | B |
| `sit_by_fire` | 4.0 s | Loop | At camp (the code seats him by a campfire) | B |
| `point` | 1.4 s | Play once | "That way" in quests | B |
| `knight_the_player` | 4.0 s | Play once | The tier-up ceremonies (T1 Squire, T2 Knight...) | B |
| `remember` | 5.0 s | Play once | Rare idle, after Act V | B |

Sounds: `crownfall:entity.ser_aldric.hm` (a tired "hm"), `.laugh`, `.sigh`, `.swing`, `.grunt`.

**`idle`** (loop 4.0 s): leans on the stick, `body` 3° forward. Shifts his weight at 1.5 (`root` 0.5 px right, `body` 2° roll), rubs his lower back with the right hand at 2.5 (`right_arm` 40° back and 30° in) with a sigh, looks round (`head` 20° left at 3.2, back at 3.8). The cloak sways 2°. Sound: sigh at 2.5.

**`walk`** (loop 1.2 s): a steady old soldier's walk, a little stiff: legs ±22°, the right arm ±12°, the stick planted every other step (left arm 15° forward at 0.0, lifted at 0.6). The cloak swings ±6° 0.1 s late.

**`talk`** (loop 2.0 s): he talks with his free hand: `right_arm` comes up 40° forward at 0.3 (an open hand), a small gesture out (20° out) at 0.9, down at 1.6; `head` tilts 5° at 1.0 and nods at 1.6. Sound: hm at 0.0 (first loop only).

**`draw_sword`** (once 0.8 s): the code hides `sheathed_sword` and shows `drawn_sword` at 0.35. The stick drops (the code hides it). 0.0–0.35: `right_arm` reaches across to the hilt on his left hip (60° forward, 40° in); 0.35: draws it up and out (`right_arm` 120° up, then down to 50° forward at 0.8, the blade pointing forward). `body` turns 15° left.

**`fight_idle`** (loop 1.6 s): a knight's guard: feet apart (legs 10° out), `body` 10° forward and 15° turned, the sword held forward in the right hand (`right_arm` 50° forward), the left fist up for balance (`left_arm` 30° forward). Breathes (body up 0.5 px at 0.8).

**`slash`** (once 1.0 s, hit 0.45): 0.25 the sword back over the right shoulder (`right_arm` 140° up, `body` 20° right), **0.45** a big diagonal cut across (`right_arm` 40° forward, `body` 25° left), recover by 1.0. Sound: swing at 0.4.

**`kneel_beaten`** (once 1.2 s, holds): drops to one knee (`root` down 5 px, `right_leg` 90° forward, `left_leg` 90° back), the sword planted point-down in front of him (`right_arm` 40° forward), `head` 20° down, the left hand on his knee. Hold. He's winded, not dying.

**`sheathe`** (once 0.8 s): the reverse of `draw_sword`; `sheathed_sword` shown and `drawn_sword` hidden at 0.5; the stick returns at 0.8. A small satisfied nod at 0.7.

**`laugh`** (once 1.6 s): a big warm laugh: `head` 20° back at 0.2, `body` shakes (±2° at 0.2, 0.4, 0.6), the right hand slaps his thigh at 0.5 (`right_arm` 20° forward, down 2 px), wipes an eye at 1.2 (`right_arm` up to the face). Sound: laugh at 0.2.

**`sit_by_fire`** (loop 4.0 s): sitting on the ground (`root` down 8 px, legs 80° forward, `body` 5° back), the cloak spread behind, the stick across his knees. Pokes the fire with the stick at 1.0 (`left_arm` 50° forward, down 10° and back), stares into it (`head` 15° down), rubs his hands (both arms 50° forward, 20° in, a ±5° rub) at 2.5.

**`point`** (once 1.4 s): turns his head (`head` 30°, the code turns it toward the target), raises the right arm straight out (90°) at 0.4, holds to 1.0, a nod at 0.8.

**`knight_the_player`** (once 4.0 s): the tier-up ceremony. 0.0–0.8 draws the sword (as `draw_sword`). 1.2 holds it upright before his face in both hands (salute: both arms 60° forward and 40° in, the blade vertical). 2.0 lowers it to the player's right shoulder (`right_arm` 70° out to the side, `body` 10° right), 2.6 lifts it over and touches the left shoulder (`right_arm` 70° forward, `body` 10° left), 3.4 steps back and salutes again. **Slow and proud.** The code plays the tier title at 3.4.

**`remember`** (once 5.0 s, rare, after Act V): he stops, takes the sheathed sword's hilt in his right hand (`right_arm` 30° forward, 40° in), and looks down at **the ribbon** (`head` 25° down, 10° left) for 3 s, thumb moving on it (the hand rocks ±3° at 1.5 and 2.5). Lets go at 4.2, a small sigh, `head` up. No other movement. This is the quiet story moment: keep it gentle.

## 8. Done when

- [ ] Bone names exactly as in §5.1 (the code uses `head`, `spur_right`, `sheathed_sword`, `drawn_sword`, `walking_stick`, `cloak`)
- [ ] The face is the best face in the pack: old, warm, a bit sad; reads at 5 blocks
- [ ] The scratched-out crown, the single spur and the blue ribbon on the hilt are all visible up close
- [ ] He never looks threatening, even with the sword drawn
- [ ] All A, then B animations; files named and placed as in §4; concepts saved; art guide §8 checklist ticked

# Spec: The Hollow Emperor (T8 final boss)

> Asset #84. **The last boss of the story**: King Caedmon the Kind, hollowed out by his own oath, now a giant crowned suit of armor on the throne of the Throne Realm. Three phases: **the Emperor**, **the Hollow**, and **Caedmon**. The biggest model job in the pack, and the one that has to make players cry.
> Read the Art guide first, the Pentarch specs (50, 66, 71) for how a story boss works, the Hollow Host (Spec 40: his army) and Elowen (Spec 85: she's part of his death scene). **Glow textures are allowed** (T8).

## 1. What it is

**King Caedmon the Kind** wore the **Crown of Dawn**. When his daughter **Elowen** fell ill, he swore the one oath a bearer must never swear: *"Take anything. Take everything. Just let her live."* The Crown took Elowen's soul to keep her heart beating, and took everything from Caedmon: his kindness, his memories, his name. What's left is **the Hollow Emperor**: a crowned suit of armor with nothing inside but the oath. He shattered the Crown so nobody could ever undo the bargain and take his daughter from him.

The player has reforged the Crown and comes to end it. **The fight teaches mastery**: every lesson so far (dodging, blocking, positioning, hazards, phases, weak points, darkness, platforms) in one fight.

**His story (show it in the art):**
- His armor is **the most beautiful in the game**, gone wrong: royal purple and gold, the Crown of Dawn's **sun** on his chest **turned dark** (an eclipse: a black-violet disc with a gold ring of light round it).
- He wears the **Hollow Crown**: the Crown of Dawn's empty band, its five points broken off (the five shards), a hole in the front where its jewel was.
- On his left gauntlet, tied round the wrist, is a **child's bracelet** of braided thread with one wooden bead: Elowen made it for him. He has forgotten why he wears it, and has never taken it off.
- In **phase 3** the armor cracks open and inside, made of soft light, is **Caedmon**: an old, tired, kind man.

- **Tier:** T8 final boss. **Where:** the Throne Realm, the Eclipse Throne (its arena build comes in a later builders pack).
- **Size in game:** about **5 blocks** tall (80 px, the crown included). Hitbox 2.6 × 4.9.
- **Three phases:** phase 1 (100 % to 60 %) **the Emperor**: a greatsword and the Hollow Host; phase 2 (60 % to 25 %) **the Hollow**: the armor comes apart and fights as floating pieces round an empty middle; phase 3 (25 % to 0 %) **Caedmon**: the armor pulls back together, cracked, and the light of the man inside shows through.
- **Textures:** `hollow_emperor.png` (256×256), `hollow_emperor_glow.png`, `hollow_emperor_cracked.png` (phase 3, same layout), `hollow_emperor_cracked_glow.png`, and the **Caedmon** model's texture (§5.3).

## 2. Design

**Silhouette words:** tall, regal, crowned, terrible, sad. From 50 blocks: **a giant king in a long purple cape with a broken crown and a huge greatsword**.

| Part | Look |
|---|---|
| Head | A tall **royal great helm** with a long face-plate shaped like a calm king's face (a mask: closed eyes, a straight nose, a short beard in metal), the eye slits glowing **eclipse gold**. On it the **Hollow Crown** (see above). |
| Body | Ornate **royal plate** in hollow steel (black-violet) with **crown gold** filigree, the **eclipse sun** on the chest, a high collar. A long **royal cape** (royal purple, ermine-white trim in linen 5 with black flecks), torn at the bottom. |
| Arms | Huge layered pauldrons shaped like the sun's rays (but dark), long gauntlets; **Elowen's bracelet** on the left wrist. |
| Weapon | **Oathbreaker**: a huge **greatsword**, the blade dark with a gold edge, the guard a **gold crown**, the pommel an **eclipse disc**. |
| Legs | Long, armored, **knees**, a tasset skirt of plates. |
| Gaps | Inside every gap: **nothing** (dark violet void, hollow steel 1), with **eclipse gold** light at the edges. In phase 3 the gaps fill with **soft white-gold light** (the man inside). |

**Colours:** hollow steel (Spec 40) for the plate, **crown gold** (now official) for the filigree, **royal purple** (now official) for the cape, emperor purple (faded) for the tabard, linen 5 for the ermine, **eclipse gold** (new, glow) for the light, white-gold (Spec 88's T8 ramp) for Caedmon's light.

### New ramp

| Ramp | 1 darkest | 2 shadow | 3 base | 4 light | 5 highlight |
|---|---|---|---|---|---|
| Eclipse gold (glow) | `#8A4A10` | `#C07018` | `#E8A028` | `#FFC848` | `#FFE8A8` |

The Pack 5 **temporary** ramps **Royal purple (T7)** and **Crown gold (T7)** are now official: use them exactly.

## 3. Concept prompt

> Character concept art of the tragic final boss, a giant hollow emperor, full body front view and back view. A tall regal suit of ornate black-violet royal plate armor with crown-gold filigree and nothing inside, a tall great helm with a calm metal king's face-mask with closed eyes and a metal beard, eye slits glowing eclipse gold, wearing an empty crown band whose five points are broken off and a hole in the front where its jewel was. On the chest a dark eclipsed sun: a black-violet disc with a ring of gold light. Huge dark shoulder plates shaped like sun rays, a long torn royal purple cape with white ermine trim, a small child's braided thread bracelet with one wooden bead on the left wrist. A huge greatsword with a dark blade, a gold edge, a crown-shaped gold guard and an eclipse disc pommel. Gold light leaks from the gaps at the neck, elbows and knees where there is only darkness inside. Majestic, terrible, deeply sad. Bright storybook fantasy colours, bruised purple and gold, clear readable silhouette, blocky low-poly shapes that could be built from cubes, plain light background. No skulls, no bones, no horns, no wings, no halo, no dragons, no text.

> (Tripo3D) Blocky cube-based giant royal armored emperor about 80 units tall: legs 8x30x8 with knees, torso 20x24x11, a tall helm 11x14x11 with a face-mask and a broken crown band, huge layered shoulder plates, a long cape, a huge greatsword 70 units long in the right hand, T-pose, plain colours, no wings, no halo, no skulls.

Save picks in `art/concepts/hollow_emperor/`.

## 4. Files to make

| File | Folder |
|---|---|
| `hollow_emperor.bbmodel`, `caedmon.bbmodel` | `art/blockbench/` |
| `hollow_emperor.geo.json`, `caedmon.geo.json` | `assets/geo/` |
| `hollow_emperor.animation.json`, `caedmon.animation.json` | `assets/animations/` |
| `hollow_emperor.png`, `hollow_emperor_glow.png`, `hollow_emperor_cracked.png`, `hollow_emperor_cracked_glow.png` (256×256), `caedmon.png`, `caedmon_glow.png` (64×64) | `assets/textures/entity/` |

## 5. Model

Pixels, Y up, Z negative = front, R/L = his right and left.

### 5.1 Bone hierarchy

Every big piece of armor has **its own bone** directly under `body` (or the limb it rides on), because in phase 2 the code and the animations pull them apart.

```
root                          pivot 0, 0, 0
├── right_thigh               pivot R5, 32, 0
│   └── right_shin            pivot R5, 16, -1
├── left_thigh                pivot L5, 32, 0
│   └── left_shin             pivot L5, 16, -1
└── body                      pivot 0, 32, 0
    ├── tassets               pivot 0, 32, 0       (the plate skirt)
    ├── breastplate           pivot 0, 44, -6      (comes off in phase 2)
    ├── eclipse               pivot 0, 46, -7      (the sun disc on the chest)
    ├── backplate             pivot 0, 44, 6
    ├── cape                  pivot 0, 56, 6
    │   └── cape_end          pivot 0, 30, 7
    ├── head                  pivot 0, 56, 0       (the code turns this)
    │   ├── mask              pivot 0, 61, -6      (the face-plate; comes off in phase 3)
    │   └── crown             pivot 0, 70, 0
    ├── right_pauldron        pivot R11, 54, 0
    ├── left_pauldron         pivot L11, 54, 0
    ├── right_upper_arm       pivot R12, 52, 0
    │   └── right_forearm     pivot R13, 41, 0
    │       └── sword         pivot R13, 30, -1    (grip)
    └── left_upper_arm        pivot L12, 52, 0
        └── left_forearm      pivot L13, 41, 0
            └── bracelet      pivot L13, 32, 0
```

### 5.2 Cubes

| Bone | Cube | Size (W×H×D) | From → To | Inflate | Notes |
|---|---|---|---|---|---|
| right_thigh | thigh | 8×16×8 | R1..R9, 16..32, −4..4 | 0 | |
| right_shin | greave | 8×16×8 | R1..R9, 0..16, −5..3 | 0.25 | Knee cop painted at the top |
| right_shin | sabaton | 8×3×5 | R1..R9, 0..3, −10..−5 | 0 | Pointed |
| left legs | (same 3 cubes) | mirrored | L1..L9 | | Mirror UV |
| body | core | 18×24×10 | −9..9, 32..56, −5..5 | 0 | The **inside**: painted as the hollow (dark void, gold light at the edges). Seen in phase 2 when the plates come off |
| tassets | skirt | 20×10×12 | −10..10, 24..34, −6..6 | 0.25 | Plates over the hips, filigree |
| breastplate | plate | 18×16×2 | −9..9, 38..54, −7..−5 | 0 | The ornate front plate |
| eclipse | disc | 8×8×1 | −4..4, 42..50, −8..−7 | 0 | Black-violet disc, gold ring |
| backplate | plate | 18×18×2 | −9..9, 36..54, 5..7 | 0 | |
| cape | cape | 20×26×1 | −10..10, 30..56, 7..8 | 0 | Ermine at the shoulders |
| cape_end | cape_end | 20×24×1 | −10..10, 6..30, 7.5..8.5 | 0 | Torn bottom |
| head | helm | 11×14×11 | −5.5..5.5, 56..70, −5.5..5.5 | 0 | |
| mask | face | 9×10×1 | −4.5..4.5, 58..68, −6.5..−5.5 | 0 | The calm king's face in metal |
| mask | beard | 5×4×1 | −2.5..2.5, 55..59, −7..−6 | 0 | |
| crown | band | 13×3×13 | −6.5..6.5, 69..72, −6.5..6.5 | 0 | The empty Crown's band, the front hole painted |
| crown | stumps | 2×2×1 each ×5 | spread round the band, y 72..74 | 0 | The five broken points (jagged tops painted) |
| right_pauldron / left_pauldron | layer_1..3 | 10×3×12, 9×3×11, 8×3×10 | stepping down from y 57 to 48, R8..R18 / L8..L18 | 0 | Three layers like dark rays (paint gold ray lines) |
| right_upper_arm | arm | 7×11×7 | R9..R16, 41..52, −3.5..3.5 | 0 | |
| right_forearm | gauntlet | 7×11×7 | R9..R16, 30..41, −3.5..3.5 | 0.25 | |
| sword | grip | 2×8×2 | R12..R14, 26..34, −2..0 | 0 | |
| sword | guard | 2×4×14 | R12..R14, 34..38, −8..6 | 0 | A gold crown shape (paint the points) |
| sword | blade | 2×36×6 | R12..R14, 38..74, −4..2 | 0 | **Upright at rest** |
| sword | pommel | 3×3×3 | R11.5..R14.5, 23..26, −2.5..0.5 | 0 | The eclipse disc |
| left arm | (same 2 cubes) | mirrored | L9..L16 | | |
| bracelet | band | 8×1×8 | L8.5..L16.5, 32..33, −4..4 | 0 | Braided thread (paint), one wooden bead 1×1×1 on the front |

**About 50 cubes** (budget 220). Add up to ~80 detail cubes: filigree, rivets, the ermine tufts, layered gauntlet plates, the cape clasp, gold chains between the pauldrons and the breastplate. Keep them inside the bones above.

**Rest pose:** standing tall, the greatsword point-down in front of him, both hands on the crossguard (both upper arms 40° forward and 25° in), the cape hanging straight.

### 5.3 Caedmon (a second, small model)

In the death scene the code spawns **Caedmon** in the middle of the broken armor: an old man made of **soft light**, player-sized.

| Bone | Cube | Size | Notes |
|---|---|---|---|
| root › body | torso | 8×12×4 | A simple long robe (white-gold light) |
| body › robe | skirt | 8×10×4, inflate 0.75 | To the ankles |
| body › head | head | 8×8×8 | An old kind face: a long white beard, tired eyes, a small smile; **no crown** |
| body › right_arm / left_arm | arm | 4×12×4 | Wide sleeves |

Texture `caedmon.png` (64×64): white-gold ramps 2–5 for the robe, skin A for the face and hands **lightened** (ramps 3–5 only), hair grey 4–5 for the hair and beard. **Glow**: everything except the eyes (the whole figure glows softly). Animations in `caedmon.animation.json`: `appear` (2.0 s: rises from kneeling, `head` lifts), `embrace` (4.0 s, holds: kneels to child height, arms forward and round, `head` 20° down: he's holding Elowen, Spec 85), `fade` (3.0 s, holds: stands, looks up 15°, a nod; the code fades him out).

## 6. Texture (`hollow_emperor.png`, 256×256)

| Part | Paint |
|---|---|
| Plate | Hollow steel ramps 1–4 with **crown gold filigree**: thin 1-px curling lines (ramps 3–5) along every edge and in panels, like the most expensive armor ever made. |
| Eclipse | A black-violet disc (hollow steel 1) with a **ring** of eclipse gold 3–5 round it, rays (dark, hollow steel 2) fanning out across the breastplate. |
| Mask | Hollow steel with gold highlights, a **calm face**: closed eyes (gold slits, eclipse gold 4), a straight nose, a short metal beard. Serene and empty. |
| Crown | Crown gold ramps 2–5, the five **broken stumps** jagged (ramp 5 broken edges), the front **hole** (a 3×3 dark gap with a gold rim). |
| Cape | Royal purple ramps 1–4, heavy folds, **ermine** trim (linen 5 with 1-px hollow steel 1 flecks) at the shoulders, torn at the bottom. |
| Inside (core, gaps) | Hollow steel 1 (the void), with eclipse gold 2–4 at the edges, fading inward with dithered solid pixels. |
| Sword | Blade hollow steel 2–3, a **gold edge** (crown gold 5), a faint eclipse gold line down the fuller; the guard crown gold; the pommel an eclipse disc. |
| Bracelet | Braided thread in **three colours** (bandit red 3, faded crown blue 4, linen 4: a child's choice), a wooden bead (carved wood 3). Small, plain, **the only soft thing on him**. |

**Glow** (`_glow.png`): the eye slits, the eclipse ring, the gold at the edges of the gaps, the sword's fuller line. About 250–350 px.

**Cracked texture** (`hollow_emperor_cracked.png`, phase 3, same layout): the plate **cracked all over** (ramp-1 crack lines), and the **gaps and cracks full of white-gold light** (white-gold ramps 3–5) instead of the void. The eclipse disc **cracked**, light showing through. The mask's eyes **open**. **Cracked glow** (`_cracked_glow.png`): every crack and gap's white-gold light.

## 7. Animations

File: `hollow_emperor.animation.json`. Names start with `animation.hollow_emperor.`. Hit times are exact. **Every attack has a wind-up of at least 0.7 s** (he's huge: the player must see it coming).

| Name | Length | Loop | Hit times | Punish window | Phase | Priority |
|---|---|---|---|---|---|---|
| `idle_throne` | 4.0 s | Loop | — | — | Before | A |
| `rise` | 4.0 s | Play once | — (can't be hurt) | — | Start | A |
| `idle` | 3.0 s | Loop | — | — | 1 and 3 | A |
| `walk` | 2.0 s | Loop | — | — | 1 and 3 | A |
| `royal_cleave` | 2.0 s | Play once | 1.20 | 1.30–1.90 | 1 and 3 | A |
| `sweep` | 2.2 s | Play once | 1.30 | 1.40–2.10 | 1 and 3 | A |
| `summon_host` | 2.4 s | Play once | 1.40 (the Hollow Host rise) | 1.50–2.30 | 1 | A |
| `death` | 16.0 s | Hold on last frame | — | — | 3 | A |
| `hollowing` (1 → 2) | 5.0 s | Play once | — (can't be hurt) | — | 1 → 2 | B |
| `hollow_idle` | 3.0 s | Loop | — | — | 2 | B |
| `hollow_storm` | 3.0 s | Play once | 1.20, 1.60, 2.00 (pieces strike) | 2.10–2.90 | 2 | B |
| `eclipse_beam` | 3.0 s | Play once | 1.50–2.30 (a sweeping beam) | 2.40–2.90 | 2 | B |
| `remembering` (2 → 3) | 6.0 s | Play once | — (can't be hurt) | — | 2 → 3 | B |
| `desperate_thrust` | 1.8 s | Play once | 1.10 | 1.20–1.70 | 3 | B |
| `falter` | 2.0 s | Play once | — | 0.00–2.00 (open) | 3 | B |

Sounds: `crownfall:entity.hollow_emperor.step`, `.armor`, `.swing`, `.host`, `.hum` (a deep choir note), `.break`, `.beam`, `.heartbeat`, `.last_words`.

**`idle_throne`** (loop 4.0 s): seated (the code places him on the throne): `root` down 14 px, thighs 90° forward, shins 90° down, the sword point-down between his knees, both hands on the guard, `head` bowed 10°. Still: only the cape stirs 2° and the left hand's thumb rubs the bracelet (`left_forearm` rocks 2° at 2.0).

**`rise`** (once 4.0 s): 1.0 `head` lifts; 2.0 he stands (`root` up to 0 by 3.0) pushing on the sword; 3.4 lifts the sword to rest pose; the cape falls straight. Sound: armor at 2.0, hum at 3.0.

**`idle`** (loop 3.0 s): **regal and still**: the sword held point-down in front, both hands on the guard; `body` breathes (up 0.5 px at 1.5), the cape stirs 3°.

**`walk`** (loop 2.0 s): slow, heavy, majestic: thighs ±16°, shins bend 15°, `root` drops 1 px at each step, the sword carried in the right hand point-down beside him, the cape swinging ±5° 0.2 s late.

**`royal_cleave`** (once 2.0 s, hit 1.20): 0.90 the sword raised high over his head with both hands (both upper arms 170° up), `body` 10° back; hold to 1.00; **1.20** a straight vertical cleave down in front, the blade on the floor (arms 50° forward, `body` 25° forward, knees 15°); stuck 1.30–1.90.

**`sweep`** (once 2.2 s, hit 1.30): 1.00 wound up: the sword held out to his right and behind (`body` twisted 50° right, the sword level at waist height); **1.30** a full flat sweep across to his left (`body` 50° left); carried round by the weight 1.40–2.10.

**`summon_host`** (once 2.4 s, at 1.40): drives the sword point-down into the floor (both arms 60° forward) at 0.9, raises his left hand open (`left_upper_arm` 150° up) at 1.2, closes it into a fist at **1.40** (the code raises the Hollow Host); open to 2.3. Sound: host at 1.4.

**`hollowing`** (once 5.0 s): **the armor comes apart.** 0.0 staggered (`body` 10° back). 1.0 the sword stuck in the floor, he lets go. 2.0 arms out wide (both 90° out), `head` back 20°. 2.5–4.0 every armor bone **drifts out** from the middle: `breastplate` forward 10 px, `backplate` back 10 px, the pauldrons out 8 px each side and up 4 px, `head` up 8 px, the `tassets` down 4 px, `crown` up 4 more px, all slowly turning 10–20° on different axes. The `core` (the void) shows. The legs stay standing. Sound: break at 2.5.

**`hollow_idle`** (loop 3.0 s): the pieces **orbit** round the empty middle: each armor bone moves in a slow circle (2–3 px) out of step with the others, the `crown` turning slowly on Y (60° over the loop), the arms hanging loose from the floating pauldrons.

**`hollow_storm`** (once 3.0 s, hits 1.20, 1.60, 2.00): the pieces **fly at the player** one by one: the right pauldron forward 30 px at 1.20 and back by 1.6, the left at 1.60, the breastplate at 2.00; open while they're all back at 2.1–2.9.

**`eclipse_beam`** (once 3.0 s, beam 1.50–2.30): the `eclipse` disc floats forward 8 px and turns to face the player (0.0–1.0), glows (scale 1.3 at 1.4), and the code fires a beam from it 1.50–2.30 while the `body` turns 60° left to right (sweeping). Open 2.4–2.9 (the disc dims, scale 0.8).

**`remembering`** (once 6.0 s): **the armor comes back together, and cracks.** 0.0–2.0 every piece drifts back to its place (the reverse of `hollowing`). 2.5 he stands, the sword in hand, then **freezes**: `head` turns down to look at his **left wrist** (head 40° down, 20° left), the left arm lifting the bracelet to his face (`left_upper_arm` 70° forward, `left_forearm` 90° up) at 3.5. 4.5 the code swaps to the **cracked** textures. 5.0 he staggers 1 step back. Sound: heartbeat at 3.5, break at 4.5.

**`desperate_thrust`** (once 1.8 s, hit 1.10): phase 3 is **desperate, not regal**: 0.80 the sword drawn back at his side with one hand (`right_upper_arm` 40° back, `body` 30° right), 1.10 a long straight thrust (right arm 90° forward, a big step, `body` 20° forward); over-extended 1.20–1.70.

**`falter`** (once 2.0 s, open the whole time): he stops mid-step, the sword drops to point-down, his left hand goes to his helm (`left_upper_arm` 130° up, the hand on the mask) as if his head hurts; `body` 10° forward. The code plays a whisper of Elowen's voice.

**`death`** (hold, 16.0 s): **the ending.** The code drops the sword at 0.5, spawns **Caedmon** (§5.3) at 6.0 and **Elowen** (Spec 85) at 8.0, plays the last line at 11.0, and fades both at 14.0.

| Time | Pose |
|---|---|
| 0.0 | `falter` pose. |
| 0.50 | The sword falls (the `sword` bone drops and lies flat by 1.2). |
| 2.00 | He sinks to both knees (`root` down 12 px, thighs 80° forward, shins 90° back), `body` upright. |
| 3.50 | His hands go to his mask (both upper arms 120° up, forearms bent in) and **lift it off**: the `mask` bone moves forward 6 px and down 20 px by 5.0 (into his hands, then lowered to his lap). Behind it: white-gold light (painted on the `head` cube's front under the mask). |
| 6.00 | Caedmon appears (the code) in front of the armor. The armor stays kneeling, still: `head` 10° down. |
| 8.00 | Elowen appears (the code). |
| 16.0 | Hold. The armor stays kneeling, empty, forever. The code drops the Crown of Dawn (whole, restored). |

**Last line (draft, for the coder):** *"Elowen... you're here. I remember now. I remember your name."*

## 8. Done when

- [ ] Bone names exactly as in §5.1 (the code uses `head`, `mask`, `crown`, `eclipse`, `sword`, `bracelet`, `core` and every armor piece bone)
- [ ] The silhouette: the broken crown, the cape and the huge greatsword from 50 blocks
- [ ] The armor comes apart cleanly in `hollowing` (each piece on its own bone) and shows the hollow core
- [ ] The bracelet is small, plain and visible; the cracked textures fill the gaps with white-gold light
- [ ] Caedmon's small model with its three animations; no skulls, horns, wings or halo anywhere
- [ ] Every attack's wind-up at least 0.7 s; hit times exact
- [ ] All A, then B animations; files named and placed as in §4; concepts saved; art guide §8 checklist ticked

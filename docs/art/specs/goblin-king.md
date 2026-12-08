# Spec: Grubnak, the Goblin King (T1 optional boss)

> Asset #97 (Pack 10, the boss update). A **fat, proud, ridiculous and secretly sweet** goblin king, three times the size of his goblins, in a crown folded from a royal tax notice. The pack's first **comic** boss, with a sad little heart under it.
> Read the Art guide and the Goblin spec (Spec 9) first: he uses the goblin ramps and must clearly be the same people, just big.

## 1. What it is

When the Crown's grain stopped coming, the goblins started raiding. **Grubnak became king because nobody else would feed the little ones.** He can't read: his crown is a **royal tax notice** folded into a paper crown, the wax seal on the front ("he liked the seal"). He loves his soup pots, his heap of junk, and his goblins, in that order (he'd say the other order).

- **Tier:** T1 optional boss. **Called with:** the Goblin War Drum (goblin drummers drop it), used on the ground in the Overworld.
- **Size in game:** about **2.6 blocks** tall (42 px), very wide: hitbox 1.4 × 2.6. Short legs, a huge belly, long arms.
- **Two phases:** phase 1 (100–50 %) club, belly slam, junk throws, war drum; phase 2 (50–0 %) **tantrum**, then he **rolls** like a boulder and throws twice as much junk.
- **Textures:** `goblin_king.png` (128×128). No glow.

## 2. Design

**Silhouette words:** round, crowned, club-dragging. From 30 blocks: **a big round goblin with a tall pointed paper crown, a cooking-pot drum on his back and a club made from a table leg**.

| Part | Look |
|---|---|
| Head | Goblin face (Spec 9) but older and fatter: big ears drooping a little, a wide frog grin with two **gold teeth**, bushy grey eyebrows, a **long drooping moustache**. Small proud eyes. |
| Crown | The **paper crown**: tall, five folded points, cream parchment with tiny unreadable writing (lines of 1-px dots), a big **red wax seal** on the front, a little crooked. |
| Body | Huge round belly in a **mustard tunic** that doesn't close (belly showing, goblin skin), a **cape made from a royal banner** (faded crown blue, the crown emblem upside down: he hung it wrong), a belt with **spoons, a ladle and a soup bowl** hanging from it. |
| Back | A **cooking-pot war drum** (copper pot with goat hide stretched over it) strapped to his back. |
| Arms | Long, reaching his knees. Right hand: a **club made from a table leg** with nails in it. Left hand: free (for slams, drumming and throwing). Leather bracers. |
| Legs | Short and bowed, big bare goblin feet with long toes. |

**Colours:** Goblin skin, Goblin cloth (mustard), Faded crown blue (the banner cape), Linen (paper crown), Bandit red (wax seal), Copper (the pot), Carved wood (the club), Squire steel (nails, spoons).

**Don't:** make him scary or gross (no slime, no rotten teeth, no bones). He's a **storybook king**: silly, proud, then sad.

## 3. Concept prompt

> Character concept art of a fat goblin king boss, front, side and back views. A big round green goblin with a huge belly, short bowed legs and long arms, a wide proud grin with two gold teeth, a long drooping grey moustache and big floppy ears. He wears a tall pointed crown folded from a cream parchment tax notice with tiny writing and a big red wax seal, a mustard tunic too small for his belly, a cape made from a faded blue royal banner hung upside down, a belt with spoons, a ladle and a soup bowl hanging from it, and a copper cooking pot war drum with goat hide strapped to his back. He drags a club made from a wooden table leg with nails in it. Funny, proud and a little sad. Bright storybook fantasy colours, clear readable silhouette, blocky shapes that could be built from cubes, plain light background. No bones, no skulls, no gore, no dragons, no text.

Save picks in `art/concepts/goblin_king/`.

## 4. Files to make

| File | Folder |
|---|---|
| `goblin_king.bbmodel` | `art/blockbench/` |
| `goblin_king.geo.json` | `assets/geo/` |
| `goblin_king.animation.json` | `assets/animations/` |
| `goblin_king.png` (128×128) | `assets/textures/entity/` |

## 5. Model

### 5.1 Bone hierarchy

```
root                         pivot 0, 0, 0
├── right_leg                pivot R4, 9, 0
├── left_leg                 pivot L4, 9, 0
└── body                     pivot 0, 9, 0
    ├── belly                pivot 0, 14, -3      (wobbles)
    ├── belt_things          pivot 0, 12, -6      (spoons, ladle, bowl: swing)
    ├── cape                 pivot 0, 30, 5
    ├── drum                 pivot 0, 24, 7
    ├── head                 pivot 0, 30, -1
    │   ├── crown            pivot 0, 38, -1
    │   ├── right_ear        pivot R5, 35, -1
    │   ├── left_ear         pivot L5, 35, -1
    │   └── moustache        pivot 0, 32, -6
    ├── right_arm            pivot R10, 28, 0
    │   └── right_forearm    pivot R11, 18, 0
    │       └── club
    └── left_arm             pivot L10, 28, 0
        └── left_forearm     pivot L11, 18, 0
```

The code only needs `head` (it turns toward the player). Keep the other names: the death scene and future code use `crown` and `drum`.

### 5.2 Cubes (guide, about 34 cubes, budget 60)

| Bone | Cube | Size (W×H×D) | Notes |
|---|---|---|---|
| legs | leg + foot | 5×9×5, foot 6×2×8 | Short, bowed (rotate 8° out) |
| body | torso | 18×16×13 | Wide; the tunic |
| belly | belly | 16×12×4 | In front of the torso, skin showing in the middle |
| head | head | 12×10×10 | Wide face |
| ears | ear | 6×4×1 | Drooping 20° |
| moustache | moustache | 10×2×1 | Two long tips hanging down |
| crown | crown | 10×8×10 | Five points: 2×3×1 cubes on top, paper texture |
| cape | cape | 18×20×1 | Hangs to his calves |
| drum | pot + hide | 10×8×10, hide 10×1×10 | On his back, tilted 15° |
| arms | upper / forearm | 5×10×5 each | Long, hands 6×5×6 |
| club | leg + head | 2×18×2, head 4×6×4 | Nails = 1×1×1 cubes or paint |
| belt_things | spoon / ladle / bowl | small cubes | 3–4 pieces |

**Rest pose:** standing proud, belly out, the club resting on his right shoulder.

## 6. Texture (`goblin_king.png`, 128×128)

| Part | Paint |
|---|---|
| Face | Goblin skin ramps 2–4, warts allowed only as 1-px freckles (ramp 2), the grin ramp 1 with 2 gold teeth (brass ramp 4–5), eyebrows and moustache hair grey ramps 3–5. |
| Paper crown | Linen ramps 3–5, rows of 1-px dot "writing" in leather ramp 2, the fold lines ramp 2, a 3×3 **wax seal** in bandit red ramps 2–4 with a pressed crown shape. |
| Tunic | Goblin cloth mustard ramps 2–4, patched (two linen squares), soup stains (leather ramp 3 splodges). |
| Cape | Faded crown blue, the crown emblem (dull gold) **upside down**, frayed bottom edge. |
| Drum | Copper ramps 2–5 with a verdigris patch, the hide linen ramp 3 with two drumstick marks. |
| Club | Carved wood, a carved table-leg pattern (rings), 4 nail heads (squire steel 4). |

## 7. Animations

File: `goblin_king.animation.json`. Names start with `animation.goblin_king.`. **Lengths and hit times are exact: the code times the damage to them.**

| Name | Length | Loop | Hit time | Open (he can be punished) | Phase | Priority |
|---|---|---|---|---|---|---|
| `idle` | 3.0 s | Loop | — | — | both | A |
| `walk` | 1.2 s | Loop | — | — | both | A |
| `club_sweep` | 1.5 s | Once | 0.90 | 1.00–1.40 | both | A |
| `belly_slam` | 2.0 s | Once | 1.30 | 1.40–2.00 (getting up) | both | A |
| `throw_junk` | 1.7 s | Once | 1.00 (junk leaves the hand) | — | both | A |
| `drum_call` | 2.0 s | Once | 1.20 (goblins arrive) | whole time | both | A |
| `death` | 5.0 s | Hold | 3.0 (last line) | — | — | A |
| `tantrum` | 2.0 s | Once | — (can't be hurt) | — | 1 → 2 | B |
| `roll` | 2.6 s | Once | 0.70–1.70 rolling | 1.80–2.60 (dizzy) | 2 | B |

Sounds (borrowed for now): `crownfall:entity.goblin_king.laugh`, `.grunt`, `.drum`, `.slam`, `.whine`.

**`club_sweep`:** 0.0 club on shoulder; 0.6 wind-up, the club swung back over his right shoulder, body twisted 30° right; **0.9** a wide flat sweep across the front (club 120° across, body 30° left); 1.0–1.4 the club drags on the floor, he's off balance.

**`belly_slam`:** 0.0 idle; 0.6 he bends his knees and jumps (root up 6 px by 1.0); **1.3** he lands **belly first** (root down, body 80° forward, flat on the floor: a belly flop); 1.4–2.0 he pushes himself back up, legs kicking (the punish window).

**`throw_junk`:** 0.3 reaches back to the belt and grabs a handful (left arm 40° back); 0.7 wind-up overhead; **1.0** throws (left arm 80° forward); 1.7 back to idle.

**`drum_call`:** 0.2 swings the pot drum round to his belly (drum bone rotates 180° round the body, or slides round); 0.4–1.4 beats it with the club and the left fist alternately (4 beats: 0.4, 0.65, 0.9, 1.15); 1.2 big final beat; 2.0 drum back.

**`tantrum`:** stamps his feet (legs up and down fast, 6 stamps), fists in the air, the crown nearly falls off (crown bone tilts 25° and back), **0.9** he grabs the crown and pushes it back on; 2.0 angry idle.

**`roll`:** 0.0–0.6 he tucks into a ball (head down, arms round knees, root down 4 px); **0.7–1.7** rolls forward (the body bone spins forward 2 full turns; the code moves him); 1.8 he sits up **dizzy** (head circling 15°, eyes: the code adds stars particles); 2.6 back up.

**`death` (5.0 s, hold):** 0.0 he sways; 1.0 sits down hard on his bottom; 2.0 takes off the **paper crown** with both hands and looks at it; **3.0** the last line: *"Grubnak... fed them. Grubnak was a good king. Yes?"*; 4.0 lies back, the crown resting on his belly; hold. The code drops the paper crown (his Keepsake).

## 8. Keepsake and call item icons

These two icons are in **Spec 101** (all the boss update icons): the **Goblin War Drum** and the **Paper Crown**.

## 9. Done when

- [ ] Bone names exactly as in §5.1 (the code uses `head`; keep `crown` and `drum`)
- [ ] Clearly a goblin (Spec 9 ramps and face), clearly a king (crown, cape), clearly funny and not scary
- [ ] Every animation length and hit time exact; the belly slam and the roll end in a clear "open" pose
- [ ] Files named and placed as in §4; concepts saved; art guide §8 checklist ticked

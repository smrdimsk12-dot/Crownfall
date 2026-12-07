# Spec: Brother Osric, the Bell-Warden (T2 optional boss)

> Asset #98 (Pack 10). A tall gaunt **monk with a broken cathedral bell chained to his back**. He rang the bell for the sick princess every hour for three years, and when the curse came he could not stop. His fight is about **sound**: jump the toll, strike the bell.
> Read the Art guide, the Fallen Paladin (Spec 8) and the Cathedral props (Spec 14) first: he belongs to the same cathedral.

## 1. What it is

Brother Osric was the bell-ringer of the great cathedral. When Princess Elowen fell ill she sent a **blue ribbon** down from her sickroom: "So you don't lose count, Brother." He tied it to the bell rope and rang every hour, day and night, for three years. The day she fell silent he kept ringing; if he stopped, it would be his fault. When the curse took the cathedral, **the bell fell from the tower and he chained it to his own back** so he could keep ringing.

- **Tier:** T2 optional boss. **Called with:** the Cracked Bell Clapper (Cursed Templars drop it), struck on the ground in the Overworld **at night**.
- **Size in game:** about **3.2 blocks** tall (52 px) with the bell; hitbox 1.1 × 3.2. Thin and tall, stooped under the bell.
- **Two phases:** phase 1 the chain is still hooked to a broken beam above him (he fights in a circle); phase 2 he **tears the chain free** and kneels to keep a **vigil**.
- **Textures:** `bell_warden.png` (128×128), `bell_warden_glow.png` (the cracks in the bell glow pale gold: T2 is allowed a small glow for this one boss).

## 2. Design

**Silhouette words:** gaunt, hooded, bell-backed. From 30 blocks: **a tall thin hooded monk bent under a huge bronze bell, a chain hanging from it**.

| Part | Look |
|---|---|
| Head | A long gaunt face under a deep **brown cowl**, hollow cheeks, tired kind eyes (holy stone ramp 5 pupils: no glow), a thin grey beard. Bandages over his **ears** (he's half deaf from the bell). |
| Body | A long **brown monk's habit** with a rope belt, the hem ragged and scorched, a **stole** in heraldic blue and gold over his shoulders. |
| Back | The **bell**: bronze, as wide as his shoulders, cracked down one side (the crack glows faint gold), held on with **iron chains** crossed over his chest. A **bell rope** hangs from it with the **blue ribbon** braided into the end. |
| Chain | One long chain from the bell's crown, in phase 1 going up out of frame (the code doesn't need it: make it a bone `chain` that hangs 20 px up; phase 2 it hangs loose and he swings it). |
| Arms | Long thin arms, big knuckly hands, rope-burned (bandaged palms). He fights with the **bell's clapper** in his right hand like a mace. |
| Feet | Bare, long. |

**Colours:** Leather / Linen for the habit and bandages (brown habit: leather ramps 2–4), Faded crown blue + Dull gold for the stole, Brass and Copper for the bell (old bronze), Rust for the chain, Holy stone for the bell's inside, Skin C.

**Don't:** make him a monster or a skeleton. He's a **gentle man who can't stop**.

## 3. Concept prompt

> Character concept art of a tragic bell-ringer monk boss, front, side and back views. A very tall thin stooped old monk in a long brown hooded habit with a rope belt and a scorched ragged hem, a faded blue and gold stole, bandages over his ears and on his palms, a gaunt kind tired face with a thin grey beard. A huge cracked bronze cathedral bell is chained to his back with iron chains crossed over his chest, the crack glowing faint gold, a long chain rising from the bell's top, and a bell rope with a little blue ribbon braided into its end. He holds the bell's heavy iron clapper like a mace. Sad, gentle, eerie but colourful. Bright storybook fantasy colours, clear readable silhouette, blocky shapes that could be built from cubes, plain light background. No skulls, no bones, no gore, no dragons, no text.

Save picks in `art/concepts/bell_warden/`.

## 4. Files to make

| File | Folder |
|---|---|
| `bell_warden.bbmodel` | `art/blockbench/` |
| `bell_warden.geo.json` | `assets/geo/` |
| `bell_warden.animation.json` | `assets/animations/` |
| `bell_warden.png`, `bell_warden_glow.png` (128×128) | `assets/textures/entity/` |

## 5. Model

### 5.1 Bone hierarchy

```
root                          pivot 0, 0, 0
├── right_leg                 pivot R2.5, 18, 0
│   └── right_shin            pivot R2.5, 9, 0
├── left_leg                  pivot L2.5, 18, 0
│   └── left_shin             pivot L2.5, 9, 0
├── habit_skirt               pivot 0, 18, 0       (swings)
└── body                      pivot 0, 18, 0       (stooped 15° forward at rest)
    ├── stole                 pivot 0, 36, -2
    ├── bell                  pivot 0, 34, 5
    │   ├── bell_crack        (glow cubes)
    │   ├── chain             pivot 0, 46, 5
    │   └── bell_rope         pivot 0, 26, 9
    │       └── ribbon        pivot 0, 18, 9
    ├── head                  pivot 0, 38, -2
    │   └── cowl              pivot 0, 38, -2
    ├── right_arm             pivot R5, 36, 0
    │   └── right_forearm     pivot R5, 26, 0
    │       └── clapper
    └── left_arm              pivot L5, 36, 0
        └── left_forearm      pivot L5, 26, 0
```

Knees (`*_shin`) are needed: he **kneels** for the vigil. The code uses `head`; keep `bell`, `chain`, `clapper` named exactly.

### 5.2 Cubes (guide, about 30 cubes, budget 60)

| Bone | Cube | Size | Notes |
|---|---|---|---|
| legs / shins | 4×9×4 each | | Mostly under the habit |
| habit_skirt | 10×16×8 | | Long, ragged hem |
| body | torso 9×18×6 | | Thin |
| bell | bell 16×18×16 tapering (3 stacked cubes 12, 14, 16 wide) | | The mouth faces down-back |
| chain | 2×20×2 | | Hangs up from the bell crown |
| bell_rope + ribbon | 1×10×1, ribbon 2×4×0 plane | | Blue ribbon tied at the end |
| head / cowl | 7×8×7, cowl inflate 0.75 | | Deep hood |
| arms | 3×10×3 each, hands 4×4×4 | | Long, thin |
| clapper | 3×14×3 with a 5×5×5 ball end | | Iron |

**Rest pose:** stooped under the bell, the clapper hanging from his right hand, the left hand holding the rope.

## 6. Texture (128×128 + glow)

| Part | Paint |
|---|---|
| Face | Skin C ramps 2–4, deep shadows under the cheekbones, thin grey beard, **white bandages** (linen 4–5) over the ears. |
| Habit | Leather ramps 2–4 (warm brown), rope belt linen 3, the hem scorched (soot, ramps 1–2) and ragged. |
| Stole | Faded crown blue with a dull gold border and a small sun emblem. |
| Bell | Old bronze (brass ramps 1–4 + verdigris spots), a **crack** down the left side 2 px wide: holy stone 5 in the colour map, **pale gold in the glow map** (candle flame ramp 4–5). Raised letters round the rim (1-px dots). |
| Chains | Rust ramps 2–4. |
| Ribbon | Heraldic blue (Spec 8 ramp), a bright 1-px highlight. |

## 7. Animations

File: `bell_warden.animation.json`. Names start with `animation.bell_warden.`. Exact lengths and hit times.

| Name | Length | Loop | Hit time | Open | Phase | Priority |
|---|---|---|---|---|---|---|
| `idle` | 3.0 s | Loop | — | — | both | A |
| `walk` | 1.6 s | Loop | — | — | both | A |
| `bell_slam` | 1.8 s | Once | 1.10 (the clapper and bell come down in front) | 1.20–1.70 | both | A |
| `chain_whip` | 1.2 s | Once | 0.70 (the chain lashes forward, then drags back) | — | both | A |
| `toll` | 2.4 s | Once | 1.50 (and 2.20 in phase 2) | — | both | A |
| `death` | 6.0 s | Hold | 4.0 (last line) | — | — | A |
| `unchain` | 2.5 s | Once | — (can't be hurt) | — | 1 → 2 | B |
| `vigil` | 1.0 s | **Loop** | — (the code plays it for 5.5 s) | hits on the bell count | 2 | B |
| `vigil_broken` | 2.5 s | Once | — | whole time | 2 | B |

**`bell_slam`:** 0.5 he raises the clapper high and leans back so the bell swings up behind him; **1.1** he heaves forward, the clapper and the bell's weight come down in front (body 45° forward); 1.2–1.7 stuck bent over, the bell rocking.

**`chain_whip`:** 0.3 grabs the chain with the left hand, swings it back; **0.7** whips it straight forward (chain bone points forward, stretched 2x if you can scale it, or rotated flat); 0.9–1.2 pulls it back (he drags players in).

**`toll`:** 0.4 he straightens up as tall as he can, arms out; 1.2 throws his shoulders back hard; **1.5** the bell swings and **rings** (bell bone swings 40° back and forward), head thrown back; phase 2 repeats the swing at **2.2**.

**`unchain`:** 0.5 grabs the chain overhead with both hands; 1.5 pulls down with all his weight (knees bent); 1.8 the chain snaps and falls loose (chain bone drops and swings); 2.5 he stands with the chain in his left hand.

**`vigil` (loop 1.0 s):** **kneeling** (both shins on the floor, body upright, head bowed), hands together on the bell rope, pulling it every 1.0 s (arms down 20° at 0.5 and back). The bell rocks 10° each pull. His back (the bell) faces where he was facing: players must get behind him to hit it.

**`vigil_broken`:** 0.0 the bell is struck hard: he jerks forward, hands to his ears; 0.6 falls onto his hands; 1.5 shakes his head; 2.5 starts getting up.

**`death` (6.0 s):** 0.5 kneels; 1.5 lets go of the rope; 2.5 lifts the ribbon end and looks at it; **4.0** the last line: *"Has it been an hour? ...No. I can rest now. Thank you."*; 5.0 lies down on his side, the bell resting against the ground; hold. The code drops his Keepsake (the bell-rope tassel).

## 8. Icons

In **Spec 101**: the **Cracked Bell Clapper** and the **Bell-Rope Tassel** (Keepsake).

## 9. Done when

- [ ] Bone names exactly as in §5.1; knees work for the vigil kneel
- [ ] The bell reads from 30 blocks; the blue ribbon visible close up
- [ ] Every length and hit time exact; `vigil` is a clean 1.0 s loop
- [ ] Glow only on the bell crack; files named and placed as in §4; art guide §8 checklist ticked

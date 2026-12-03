# Spec: The Hollow King (T6 story boss, the fourth Pentarch)

> Asset #66. The **Pentarch of Stone**: Ser Hollin, Aldric's best friend, now a giant suit of hollow armor slowly turning to stone on a throne in the deepest crypt of the Necropolis. Same size of job as the Drowned King (Spec 50): knees, a big sword and shield, two phases, a death scene. His fight is about **light and darkness**.
> Read the Art guide first, the Drowned King spec for how a Pentarch spec works, and the Hollow Host spec (Spec 40): he's their king, but he must not look like a big Hollow Knight. **Glow textures are allowed** (T6).

## 1. What it is

**Ser Hollin the Steadfast** was Aldric's brother-in-arms. When the king made his bargain and Aldric refused, Hollin stayed, **so his king wouldn't be alone**. He took the **Shard of Stone**, and it hollowed him the same way the Crown hollowed Caedmon: what's left is a huge suit of armor that **never moves from its post**, slowly turning to stone, guarding the tombs of every king who swore a false oath.

His fight **teaches light and darkness**. In phase 1 he fights with sword and shield in a lit crypt. In phase 2 he **puts out the lights** (the code douses the braziers): the room goes dark except for his teal glow and the lanterns he calls; the player relights braziers to make him stagger.

**His story (show it in the art):** round his neck on a chain hangs **one old knight's spur**: Aldric's, the one missing from Aldric's boot (Spec 65). He's kept it for twenty years. When he dies, the teal light in his helm forms, for a moment, **the face of a tired man smiling**, and he holds the spur out. His last line: *"Aldric. You came. You always came, in the end."*

- **Tier:** T6 story boss. **Where:** the Hollow Necropolis (Spec 67), in the King's Crypt.
- **Size in game:** about **4.5 blocks** tall standing (72 px, the crown included). Hitbox 2.4 × 4.4. He **starts seated** on his throne (the code places him on it).
- **Two phases:** phase 1 (100 % to 50 %) **the lit crypt**; phase 2 (50 % to 0 %) **the dark**.
- **Textures:** `hollow_king.png` (256×256), `hollow_king_glow.png`, plus a **face patch** for the death scene (see §6).

## 2. Design

**Silhouette words:** massive, square, still, turning to stone. From 40 blocks: **a giant knight with a tall rectangular shield, a broad sword, and a low stone crown, standing like a statue**.

| Part | Look |
|---|---|
| Head | A tall **barrel helm**, old royal pattern, with a **low crown of rough slate** grown onto it (four blunt points: stone, not gold). A cross-shaped visor: inside, **teal light** and nothing else. |
| Body | Big **old royal plate** (the same pattern as Aldric's: they were knighted together), the **crown emblem on the chest intact** (Hollin never scratched his out). The plate is **turning to stone** from the feet up: the boots and greaves are already **grey slate** with cracks of teal light; the chest still steel. A heavy grey-blue **surcoat** in tatters. |
| Neck | The **spur** on a thin chain, resting on the breastplate. |
| Arms | Huge pauldrons; the left arm holds a **tower shield** (taller than a man, slate-grey, a faded royal sun on it, the edges crumbling); the right a **broad sword** (wide blade, simple cross guard, a stone-crusted hilt). |
| Legs | Thick, **knees**, the slate creeping up past the knees with small **crystals** of teal stone (the Shard's work) along the cracks. |
| Gaps | No body inside: **teal light** at the neck, elbows, knees and visor, like the Hollow Host, but softer and **steady** (they flicker, he doesn't: he's steadfast). |

**Colours:** Squire steel ramps 2–4 (old steel), **tomb slate** (new) for the stone parts, crypt teal (glow) for the light, faded crown blue for the surcoat, dull gold (Spec 40) only for the chest emblem.

### New ramps

| Ramp | 1 darkest | 2 shadow | 3 base | 4 light | 5 highlight |
|---|---|---|---|---|---|
| Tomb slate | `#262A30` | `#383E46` | `#4E5660` | `#68727C` | `#8A949E` |
| Bone-brick (ivory stone) | `#6E6656` | `#948A74` | `#B8AE96` | `#D4CCB6` | `#ECE6D6` |

(Bone-brick is the Necropolis's pale stone, used in Specs 67 and 70. It's **ivory stone**, never real bones.)

## 3. Concept prompt

> Character concept art of a tragic giant hollow knight king, full body front view and back view. A massive square suit of old royal plate armor with no body inside, only a steady cold teal light glowing at the neck, elbows, knees and through a cross-shaped visor in a tall barrel helm. A low crown of rough grey slate with four blunt points grown onto the helm. The armor is slowly turning to grey stone from the feet up: the boots and greaves are cracked slate with teal light in the cracks and small teal crystals, the chest still old steel with an intact royal crown emblem in faded gold. A tattered grey-blue surcoat, huge shoulder plates, a single old knight's spur hanging on a thin chain round the neck. A tall rectangular slate-grey tower shield with a faded sun emblem and crumbling edges in the left hand, a broad simple sword with a stone-crusted hilt in the right. Still, loyal, sad, like a statue. Eerie but colourful, storybook fantasy style, clear readable silhouette, blocky low-poly shapes that could be built from cubes, plain light background. No skeletons, no skulls, no blood, no horns, no dragons, no text.

> (Tripo3D) Blocky cube-based giant hollow armored knight about 72 units tall: legs 8x26x8 with knees, torso 18x22x10, a tall barrel helm 10x12x10 with a low stone crown, big square shoulder plates, a tall tower shield 4x40x20 on the left arm, a broad sword in the right hand, T-pose, plain colours, no skulls, no dragons.

Save picks in `art/concepts/hollow_king/`.

## 4. Files to make

| File | Folder |
|---|---|
| `hollow_king.bbmodel` | `art/blockbench/` |
| `hollow_king.geo.json` | `assets/geo/` |
| `hollow_king.animation.json` | `assets/animations/` |
| `hollow_king.png`, `hollow_king_glow.png` (256×256) | `assets/textures/entity/` |

## 5. Model

Pixels, Y up, Z negative = front, R/L = his right and left.

### 5.1 Bone hierarchy

```
root                          pivot 0, 0, 0
├── right_thigh               pivot R5, 28, 0
│   └── right_shin            pivot R5, 14, -1
├── left_thigh                pivot L5, 28, 0
│   └── left_shin             pivot L5, 14, -1
└── body                      pivot 0, 28, 0
    ├── surcoat_front         pivot 0, 28, -5      (swings)
    ├── surcoat_back          pivot 0, 28, 5
    ├── spur_chain            pivot 0, 50, -5      (hangs; swings a little)
    │   └── spur              pivot 0, 43, -6      (the Keepsake)
    ├── head                  pivot 0, 50, 0       (the code turns this)
    │   ├── visor_light       pivot 0, 55, -5      (the teal light plane in the visor)
    │   └── crown             pivot 0, 62, 0
    ├── right_upper_arm       pivot R11, 48, 0
    │   └── right_forearm     pivot R12, 38, 0
    │       └── sword         pivot R12, 27, -1    (grip)
    └── left_upper_arm        pivot L11, 48, 0
        └── left_forearm      pivot L12, 38, 0
            └── shield        pivot L14, 32, 0     (on the forearm)
```

### 5.2 Cubes

| Bone | Cube | Size (W×H×D) | From → To | Inflate | Notes |
|---|---|---|---|---|---|
| right_thigh | thigh | 8×14×8 | R1..R9, 14..28, −4..4 | 0 | Cuisse, slate creeping up from the knee |
| right_shin | greave | 8×14×8 | R1..R9, 0..14, −5..3 | 0.25 | Slate, cracked |
| right_shin | sabaton | 8×3×4 | R1..R9, 0..3, −9..−5 | 0 | Stone toe |
| right_shin | knee_cop | 6×4×2 | R2..R8, 12..16, −6..−4 | 0 | A rounded knee plate |
| left legs | (same 4 cubes) | mirrored | L1..L9 | | Mirror UV |
| body | torso | 18×22×10 | −9..9, 28..50, −5..5 | 0 | Plate, the crown emblem on the front |
| body | fauld | 18×4×11 | −9..9, 26..30, −5.5..5.5 | 0.25 | The skirt of plates over the hips |
| body | gorget | 12×3×10 | −6..6, 50..53, −5..5 | 0 | Neck plate; the teal gap above it is painted on the head's bottom |
| surcoat_front | front | 14×14×1 | −7..7, 14..28, −6..−5 | 0 | Tattered bottom edge |
| surcoat_back | back | 16×18×1 | −8..8, 10..28, 5..6 | 0 | Longer, tattered |
| spur_chain | chain | 1×7×1 | −0.5..0.5, 43..50, −6..−5 | 0 | A thin chain (paint links) |
| spur | spur | 3×2×1 | −1.5..1.5, 41..43, −6.5..−5.5 | 0 | The U-shaped spur with its star rowel, matching Aldric's |
| head | helm | 10×12×10 | −5..5, 50..62, −5..5 | 0 | Barrel helm, the visor cross on the front |
| visor_light | light | 6×6×0 | −3..3, 53..59, −5.1..−5.1 | 0 | A flat plane just inside the visor: the teal light (and the face at death) |
| crown | band | 11×2×11 | −5.5..5.5, 61..63, −5.5..5.5 | 0 | Rough slate band |
| crown | point_1..4 | 2×3×1 each | at the front, back and sides of the band, y 63..66 | 0 | Four blunt stone points; the front one 4 tall (to y 67) |
| right_upper_arm | pauldron | 9×7×11 | R7..R16, 43..50, −5.5..5.5 | 0.25 | Huge, rounded |
| right_upper_arm | arm | 7×10×7 | R8..R15, 38..48, −3.5..3.5 | 0 | Rerebrace |
| right_forearm | vambrace | 7×11×7 | R8..R15, 27..38, −3.5..3.5 | 0.25 | The gauntlet at the bottom |
| sword | grip | 2×6×2 | R11..R13, 24..30, −2..0 | 0 | Stone-crusted |
| sword | guard | 2×2×10 | R11..R13, 30..32, −6..4 | 0 | Simple cross guard |
| sword | blade | 2×30×5 | R11..R13, 32..62, −3.5..1.5 | 0 | Broad, **upright at rest** (along the arm, pointing up) |
| sword | pommel | 3×3×3 | R10.5..R13.5, 21..24, −2.5..0.5 | 0 | |
| left_upper_arm / left_forearm | (same 3 cubes) | mirrored | L8..L16 | | Mirror UV |
| shield | board | 4×40×20 | L15..L19, 12..52, −10..10 | 0 | Tower shield, **upright, facing out to his left at rest**; the face is the outer (x L19) side |
| shield | boss | 1×6×6 | L19..L20, 29..35, −3..3 | 0 | The faded sun's centre |

**About 45 cubes** (budget 200). Add up to ~80 detail cubes: rivets, cracks (1-px inset strips on the slate parts), **teal crystals** on the legs (1×2×1 to 2×3×2, about 12), chips missing from the shield's edge, straps on the shield's back, a broken chain link on the surcoat's belt. Keep them inside the bones above.

**Shield rule:** the shield stays within **15° of upright** in every pose and faces out or forward (the Pack 3 rule). Counter-rotate the `shield` bone when the forearm moves.

**Rest pose (standing):** feet apart, the sword upright in front of him (point up, along the arm), the shield on his left planted on the ground beside him. **Seated pose** (`idle_throne`, §7): see below.

## 6. Texture (`hollow_king.png`, 256×256)

| Part | Paint |
|---|---|
| Plate (chest, arms, helm) | Squire steel ramps 2–4, **old and dull**, with dents and long scratches; the **royal crown emblem** on the chest in dull gold 2–4, intact, carefully kept. Rivets ramp 5. |
| Stone (legs up to mid-thigh, the crown, the shield's edges, the sword's hilt) | Tomb slate ramps 1–5, **cracked**: 1-px crack lines (ramp 1) with **teal** (crypt teal 3–4) in the deepest ones. Where stone meets steel, a ragged border (the stone creeping). |
| Gaps | Crypt teal ramps 2–5 at the neck, elbows, knees and inside the visor: soft, steady light, brightest at the centre. |
| Surcoat | Faded crown blue ramps 1–3, heavy, **tattered**, a faded sun on the front (linen 2), stone dust on the hem (tomb slate 4). |
| Shield | Tomb slate face, a **faded royal sun** (dull gold 2–3, half worn away), crumbling edges (transparent notches), leather straps on the back. |
| Sword | Squire steel 3–5 blade with a **notched edge** and a ramp-5 line, the hilt crusted in slate. |
| Spur and chain | Squire steel 2–4, worn shiny where he's held it, a tiny star rowel, a scrap of **blue leather strap** (heraldic blue 2). Exactly like Aldric's left spur. |
| Crystals | Crypt teal 3–5 with a ramp-5 sparkle. |
| **Face patch** | In a free 6×6 area of the texture (**delivered** at x 248–253, y 248–253 of both the base and glow textures; it replaces the visor front at x 244, y 37), paint the **visor light's death version**: a faint face made of teal light (crypt teal 3–5 on transparent): two closed-then-open eyes, a tired smile, a short beard. Put it on the `visor_light` plane's UV layout but in a separate spot, and say where in your hand-off note; the code swaps it at death. |

**Glow** (`_glow.png`): every teal pixel: the gaps, the visor, the cracks, the crystals; and the face patch. About 200–300 px.

## 7. Animations

File: `hollow_king.animation.json`. Names start with `animation.hollow_king.`. Hit times are exact. **Every attack has a wind-up of at least 0.6 s.**

| Name | Length | Loop | Hit times | Punish window | Phase | Priority |
|---|---|---|---|---|---|---|
| `idle_throne` | 4.0 s | Loop | — | — | Before the fight | A |
| `rise` | 3.0 s | Play once | — (can't be hurt) | — | Fight start | A |
| `idle` | 3.0 s | Loop | — | — | 1 | A |
| `walk` | 2.0 s | Loop | — | — | 1 and 2 | A |
| `cleave` | 1.8 s | Play once | 1.00 | 1.10–1.70 | 1 and 2 | A |
| `shield_bash` | 1.4 s | Play once | 0.80 | 0.90–1.30 | 1 and 2 | A |
| `guard` | 1.6 s | Loop | — (blocks from the front) | — | 1 and 2 | A |
| `stone_stomp` | 2.2 s | Play once | 1.30 (stone spikes rise round him) | 1.40–2.10 | 1 and 2 | A |
| `death` | 10.0 s | Hold on last frame | — | — | 2 | A |
| `douse_the_lights` (phase change) | 4.0 s | Play once | — (can't be hurt) | — | 1 → 2 | B |
| `stalk` | 2.4 s | Loop | — | — | 2 | B |
| `call_lanterns` | 2.0 s | Play once | 1.10 (the code spawns crypt-lanterns) | 1.20–1.90 | 2 | B |
| `stagger` | 2.0 s | Play once | — | 0.00–2.00 (open) | 2 (a brazier is relit) | B |

Sounds: `crownfall:entity.hollow_king.step` (stone on stone), `.armor`, `.swing`, `.bash`, `.stomp`, `.douse` (a long breath that puts out fires), `.hum` (low, steady), `.last_words`.

**`idle_throne`** (loop 4.0 s): **seated** on his throne (the code places him; the throne is part of the build): `root` down 12 px, thighs 90° forward, shins 90° down, the sword planted point-down between his knees with both hands on the pommel (both upper arms 50° forward and 25° in, forearms 30° down), the shield leaning against the throne on his left (the `shield` bone moved out 4 px, rotated 10°). **Almost still:** the `visor_light` brightens and dims slowly (the code can do this; animate a 0.5-px `head` nod at 2.0 only). Sound: hum at 0.0.

**`rise`** (once 3.0 s, can't be hurt): 0.0 seated; 0.8 `head` lifts 15° (he notices the player); 1.6 he pushes up on the sword (`root` up to 0 by 2.4, thighs back to 0°, `body` 15° forward then straight), stone dust (no particles needed: the code adds them); 2.4 lifts the sword from the floor to rest pose and takes the shield (left arm out to the shield, `shield` bone back to its place by 2.8). Sound: armor at 1.6.

**`idle`** (loop 3.0 s): **steady, a guard at his post.** Very little movement: `body` breathes (up 0.5 px at 1.5) even though he has no lungs (habit), the surcoat sways 2°, the spur swings 3° on its chain. `head` follows the player (code).

**`walk`** (loop 2.0 s): slow, **heavy** steps, stone feet: thighs ±18°, shins bending 15° on the lifted leg, `root` drops 1 px at each footfall (0.5 and 1.5), the shield held in front (`left_upper_arm` 30° forward), the sword at his side. Sound: step at 0.5 and 1.5.

**`cleave`** (once 1.8 s, hit 1.00): 0.70 the sword raised high over his right shoulder (`right_upper_arm` 160° up, `body` 10° back and 15° right), the shield held across; hold to 0.80; **1.00** a straight downward cleave in front (`right_upper_arm` 50° forward, `body` 20° forward, knees bent 10°), the blade on the floor; 1.10–1.70 the blade stuck in the stone, he pulls it out (2° shakes). Back by 1.8. Sound: swing at 0.9.

**`shield_bash`** (once 1.4 s, hit 0.80): 0.50 the shield drawn back (`left_upper_arm` 20° back, `body` 25° left), **0.80** slammed forward (`left_upper_arm` 70° forward, `body` 20° right, a step forward with the left leg 20°); the shield stays upright (counter-rotate). Recover by 1.4. Sound: bash at 0.8.

**`guard`** (loop 1.6 s): the shield raised in front, covering him from knee to helm (`left_upper_arm` 60° forward, 20° in), the sword ready over it (`right_upper_arm` 100° up, the blade pointing forward over the shield's top), `body` 10° forward, knees bent 10°. A slow 0.5-px push forward at 0.8. The code makes him block from the front.

**`stone_stomp`** (once 2.2 s, hit 1.30): 0.80 lifts his right leg high (thigh 70° forward, shin 60° back), `body` 10° back, both arms out for balance; hold to 1.00; **1.30** stamps down (thigh 0°, `root` down 3 px, `body` 15° forward). The code raises a ring of slate spikes round him. Stuck 1.40–2.10 (his foot is stuck in the cracked floor: a 2° shake). Sound: stomp at 1.3.

**`douse_the_lights`** (once 4.0 s, can't be hurt): **he puts the room out.**

| Time | Pose |
|---|---|
| 0.0 | Staggered: `body` 10° back, the shield lowered. |
| 1.00 | Plants the sword point-down in front of him with both hands on the pommel (like the throne pose, standing), head bowed 20°. |
| 2.00 | Lifts his head and **breathes out**: `head` 15° up, `body` 5° back, the visor light brightens (the code). The surcoat and spur swing back 20° (a wind blowing out from him). Sound: douse at 2.0. The code puts out every brazier at 2.4. |
| 3.00 | Pulls the sword out and takes guard. |
| 4.0 | `stalk` pose. |

**`stalk`** (loop 2.4 s, phase 2): in the dark he moves **slowly and silently**, hunting by sound: `body` 15° forward, the shield low and to the side, the sword held back and low (`right_upper_arm` 20° back), `head` turning slowly left 30° (0.0–1.2) and right 30° (1.2–2.4), long careful steps (thighs ±15°). Sound: none (the hum only).

**`call_lanterns`** (once 2.0 s, at 1.10): lifts the sword overhead with the point up (`right_upper_arm` 170° up), `head` up 20°; at 1.10 the code spawns the crypt-lanterns round the walls. Holds to 1.9 (open to attack). Sound: hum (louder) at 1.1.

**`stagger`** (once 2.0 s, open the whole time): a brazier has been relit and the light hurts the Shard: `body` 20° back, the shield arm up across the helm as if shielding his eyes (`left_upper_arm` 120° up and 40° in), the sword arm hanging, one step back (left thigh 20° back), recovering slowly by 2.0.

**`death`** (hold, 10.0 s): **the light comes back.** The code relights every brazier at 0.0, swaps the visor light to the face patch at 5.0, and plays the last line at 7.4.

| Time | Pose |
|---|---|
| 0.0 | `stagger` pose. The sword drops from his hand (the `sword` bone falls, rotated 90° to lie flat at 1.0). |
| 1.50 | He sinks to one knee (`root` down 8 px; right thigh 80° forward, shin 90° back; left knee down), the shield still upright beside him: he leans on it (`left_upper_arm` 20° out). |
| 3.00 | Lets go of the shield (it stays standing: the `shield` bone holds its place). His right hand goes to the **spur** on his chest (`right_upper_arm` 40° forward and 40° in, `right_forearm` 60° up). |
| 4.20 | Takes the spur off the chain (`spur` moves with the hand: give `spur` keyframes to follow the hand, out 6 px and up 4 px by 4.6) and **holds it out** in front (`right_upper_arm` 70° forward, the hand open). |
| 5.00 | The **visor light** shows the face patch (the code). `head` lifts 10°: he's looking at someone the player can't see (Aldric, if he's there). |
| 7.40 | The last line. `head` tilts 5° (a nod). |
| 10.0 | Hold. The code drops the Shard of Stone and the spur (his Keepsake), and turns the whole armor to stone. |

## 8. Done when

- [ ] Bone names exactly as in §5.1 (the code uses `head`, `visor_light`, `crown`, `spur_chain`, `spur`, `sword`, `shield`)
- [ ] The silhouette: the stone crown, the tower shield and the broad sword readable from 40 blocks; he doesn't look like a big Hollow Knight (grey and blue steel turning to stone, not black-violet and purple)
- [ ] The stone creeps up from the feet; teal light only in the gaps and cracks, steady
- [ ] The spur is clearly the same as Aldric's (Spec 65) and Spec 30's Keepsake; the face patch delivered
- [ ] The shield within 15° of upright in every pose; every attack's wind-up at least 0.6 s; hit times exact
- [ ] All A, then B animations; files named and placed as in §4; concepts saved; art guide §8 checklist ticked

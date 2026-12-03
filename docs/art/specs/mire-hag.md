# Spec: Mire Hag (T3 swamp caster mob)

> Asset #23. A swamp witch of the Witch-Queen's coven: the pack's first **spellcaster** mob. She throws hex bottles that put debuffs on you (the Witch-Queen's lesson is **cleansing debuffs**), and she **sinks into the mud** to vanish and reappear. A hunched humanoid with a staff and a lot of swinging cloth.
> Read the Art guide first. Uses the bog troll's swamp mud ramp (Spec 22).

## 1. What it is

Once they were herb-women and healers of the marsh villages. When the Witch-Queen of the Mire rose, they followed her for the power to save their sick, and the bog took their kindness. They stay **at range**, hex the player, and vanish into the mud when cornered.

- **Tier:** T3. **Where:** swamps and mire witch huts; the Witch-Queen's domain.
- **Size in game:** **1.9 blocks** tall hunched (30 px; 34 with the staff), hitbox 0.6 × 1.9.
- **One model, one texture** `mire_hag.png` (64×64).

## 2. Design

**Silhouette words:** hunched, shawled, long-fingered, lantern-staffed. From 20 blocks you must see: **a hunched shape under a big shawl, holding a crooked staff with a hanging lantern**.

| Part | Look |
|---|---|
| Head | An old woman's face under a **hood of moss and sackcloth**: long nose, deep-set eyes with a **sickly yellow-green** glint (paint, no glow), long grey-green hair hanging in tangles, a few **reed charms** tied in it. Sad and stern rather than monstrous. |
| Body | Bent forward, wrapped in a **big ragged shawl** of moss and sackcloth, layered skirts with a muddy hem, a **belt of bottles** (little hex potions). |
| Arms | Long and thin, **long fingers**, bracelets of bone-white river shells (not bones). |
| Staff | A **crooked staff** of bog oak with a **little iron lantern** hanging from its hooked top, holding a sickly green candle (paint). |
| Feet | Bare, muddy, long toes (barely visible under the skirt). |

**Colours:** swamp mud, moss, linen (sackcloth, faded), troll skin is too green for her; use **Skin C** darkened with **moss** shadows, hair grey ramp, and the new hex ramp below for her eyes, the candle and the potions.

| Ramp | 1 darkest | 2 shadow | 3 base | 4 light | 5 highlight |
|---|---|---|---|---|---|
| Hex green | `#3A4214` | `#5A661C` | `#7E8C26` | `#A6B43A` | `#CCD866` |

**Don't:** warts-and-green-skin cartoon witch, a pointy hat, skulls, a cauldron of bones, gore. She's a grieving healer gone wrong.

## 3. Concept prompt

> Concept art of an old swamp witch, front, side and back views: a bent hunched figure under a big ragged shawl and hood of moss and sackcloth, a long-nosed stern old face with deep-set eyes glinting sickly yellow-green, tangled grey-green hair with little reed charms tied in it, layered muddy skirts, a belt of small glass potion bottles, long thin arms with long fingers and river-shell bracelets, a crooked bog-oak staff with a small iron lantern hanging from its hooked top holding a green-flamed candle. Sad, eerie, but colourful. Bright storybook fantasy colours, blocky shapes that could be made from cubes, plain light background. No pointy hat, no skulls, no bones, no gore, no dragons, no text.

Save picks in `art/concepts/mire_hag/`.

## 4. Files to make

| File | Folder |
|---|---|
| `mire_hag.bbmodel` | `art/blockbench/` |
| `mire_hag.geo.json` | `assets/geo/` |
| `mire_hag.animation.json` | `assets/animations/` |
| `mire_hag.png` (64×64) | `assets/textures/entity/` |

## 5. Model

### 5.1 Bone hierarchy

```
root                        pivot 0, 0, 0
├── right_leg               pivot R2, 10, 0
├── left_leg                pivot L2, 10, 0
├── skirt                   pivot 0, 12, 0       (swings)
└── body                    pivot 0, 12, 0       (bent forward 20° in the rest pose)
    ├── potion_belt         pivot 0, 12, -2
    ├── shawl               pivot 0, 24, 0
    │   └── shawl_tail      pivot 0, 18, 3
    ├── head                pivot 0, 24, -2
    │   ├── hood            pivot 0, 24, -2
    │   └── hair            pivot 0, 26, -5
    ├── right_arm           pivot R4.5, 22, 0
    │   └── right_hand      pivot R5, 10, 0
    │       └── staff
    │           └── lantern pivot R5, 33, -3   (swings from the staff's hook)
    └── left_arm            pivot L4.5, 22, 0
        └── left_hand       pivot L5, 10, 0
            └── hex_bottle  (shown while throwing)
```

### 5.2 Cubes

| Bone | Cube | Size (W×H×D) | From → To | Inflate | Notes |
|---|---|---|---|---|---|
| right_leg | leg | 3×10×3 | R0.5..R3.5, 0..10, −1.5..1.5 | 0 | Mostly hidden by the skirt |
| left_leg | leg | mirrored | | | |
| skirt | skirt | 9×10×7 | −4.5..4.5, 2..12, −3.5..3.5 | 0 | Layered, muddy hem (transparent notches) |
| skirt | over_skirt | 9×6×7 | −4.5..4.5, 6..12, −3.5..3.5 | 0.5 | Second layer |
| body | torso | 7×12×5 | −3.5..3.5, 12..24, −2.5..2.5 | 0 | |
| potion_belt | belt | 8×2×6 | −4..4, 12..14, −3..3 | 0.25 | 4 bottle cubes 1×2×1 hanging from it |
| shawl | shawl | 11×8×8 | −5.5..5.5, 17..25, −4..4 | 0.5 | Big ragged shawl over the shoulders |
| shawl_tail | tail | 8×7×1 | −4..4, 11..18, 4..5 | 0 | Hangs down the back, ragged point |
| head | head | 7×7×7 | −3.5..3.5, 24..31, −5..2 | 0 | Forward of the neck (hunched) |
| head | nose | 1×3×2 | −0.5..0.5, 25..28, −7..−5 | 0 | Long nose |
| hood | hood | 7×7×7 | −3.5..3.5, 24..31, −5..2 | 0.75 | Open at the front around the face |
| hair | strands | 7×6×1 | −3.5..3.5, 20..26, −5.5..−4.5 | 0 | Tangled hair hanging in front of the shoulders, gaps transparent |
| right_arm | arm | 2×12×2 | R3.5..R5.5, 10..22, −1..1 | 0 | Thin |
| right_arm | sleeve | 3×6×3 | R3..R6, 16..22, −1.5..1.5 | 0.25 | Wide ragged sleeve |
| right_hand | fingers | 2×3×2 | R4..R6, 7..10, −1..1 | 0 | Long fingers (paint) |
| left_arm, left_hand | (same 3) | mirrored | | | Mirror UV |
| staff | pole | 1×28×1 | R4.5..R5.5, −2..26, −1.5..−0.5 | 0 | Bog oak, held upright in front of the hand |
| staff | hook | 1×1×4 | R4.5..R5.5, 33..34, −4.5..−0.5 | 0 | The hooked top bending forward |
| staff | neck | 1×7×1 | R4.5..R5.5, 26..33, −1.5..−0.5 | 0 | |
| lantern | cage | 3×4×3 | R3.5..R6.5, 28..32, −4.5..−1.5 | 0 | Hangs from the hook on a 1-px chain (paint on a 1×1×1 cube above it) |
| hex_bottle | bottle | 2×3×2 | L4..L6, 7..10, −2..0 | 0 | Shown while throwing |

**About 26 cubes** (budget 50).

**Rest pose:** bent forward (the `body` bone tilted 20°), the staff held upright in the right hand, the lantern hanging straight down from the hook.

## 6. Texture (64×64)

| Part | Paint |
|---|---|
| head | Skin C ramps 2–4 with moss-green shadows (moss ramp 2) under the eyes and cheekbones. **Eyes** 2×1: hex green ramp 4 with a ramp-5 glint, heavy brows (hair grey 2). A stern thin mouth. Wrinkles at the eyes. |
| hood / shawl | **Sackcloth** (linen ramps 1–3, a woven pattern of alternating pixels) with **moss** growing on the top and shoulders (moss ramps 3–5), ragged edges with transparent notches. |
| hair | Hair grey ramps 2–4 with green tints (moss 2), 2 **reed charms** (willow leaf ramp 3, tied with linen). |
| torso | Dark sackcloth bodice laced with string. |
| skirt | Layered: under-skirt swamp mud 2–3, over-skirt faded linen; the **hem muddy** (swamp mud ramps 3–4 up 3 rows). |
| belt / bottles | Leather belt, **little bottles** in hex green ramps 3–5 with linen corks. |
| arms | Skin C, long fingers (1-px lines), **shell bracelets** (linen ramps 4–5 single pixels). |
| staff | Bog oak (bark ramps 1–2), twisted, a reed charm tied near the top. |
| lantern | Rusty iron cage (rust ramps), inside a **candle with a hex-green flame** (hex ramps 4–5). |
| hex_bottle | Hex green glass, linen cork, a string tied round the neck. |

## 7. Animations

File: `mire_hag.animation.json`. Names start with `animation.mire_hag.`.

| Name | Length | Loop | Hit time | Priority |
|---|---|---|---|---|
| `idle` | 3.0 s | Loop | — | A |
| `walk` | 1.4 s | Loop | — | A |
| `throw_hex` | 1.2 s | Play once | 0.75 (bottle leaves) | A |
| `sink` | 1.2 s | Hold on last frame | — | A |
| `emerge` | 1.2 s | Play once | — | A |
| `death` | 1.6 s | Hold on last frame | — | A |
| `cast_curse` | 2.0 s | Play once | 1.30 (the curse lands) | B |
| `hurt` | 0.3 s | Play once | — | B |
| `cackle` | 1.4 s | Play once | — | B |

Sounds: `crownfall:entity.mire_hag.mutter`, `.throw`, `.glass`, `.sink`, `.emerge`, `.chant`, `.cackle`, `.hurt`, `.death`.

**Lantern rule:** the `lantern` always hangs **straight down**: when the staff tilts, counter-rotate the lantern so it keeps hanging, and let it **swing ±10° for 0.3 s after** every quick move.

### Keyframes

**`idle`** (loop 3.0 s)
| Time | Pose |
|---|---|
| 0.0 | Rest pose. The free left hand hovers over the potion belt (`left_arm` 20° forward, 20° in). |
| 1.0 | `head` turns 15° right, mutters: `head` bobs 3° twice (1.0 and 1.2). Sound: mutter at 1.0. |
| 2.0 | Leans on the staff: `body` 5° right, `root` down 0.5 px. Lantern swings 6°. |
| 3.0 | Same as 0.0. |

**`walk`** (loop 1.4 s): a hobbling shuffle, planting the staff every other step.
| Time | Pose |
|---|---|
| 0.0 | `right_leg` 15° forward, `left_leg` 15° back. The staff planted forward (`right_arm` 20° forward). `skirt` 5° back. |
| 0.35 | Pass, `root` up 0.5 px. |
| 0.7 | Mirror legs; the staff lifted and swung forward (`right_arm` 35° forward). |
| 1.05 | Pass. Lantern swings 8°. |
| 1.4 | Same as 0.0. |

**`throw_hex`** (once 1.2 s, bottle leaves at 0.75): the code shows `hex_bottle` at 0.2 and hides it at 0.75.
| Time | Pose |
|---|---|
| 0.0 | Idle. |
| 0.20 | Plucks a bottle from the belt: `left_arm` 30° forward and 30° in (hand at the belt). |
| 0.55 | **Wind-up:** `left_arm` 160° up and back (overhand), `body` 10° back (straightening a little), `head` up 10°. |
| 0.75 | **Throw (linear):** `left_arm` 70° forward, `body` 25° forward. Sound: throw at 0.7. |
| 1.2 | Idle. |

**`cast_curse`** (once 2.0 s, curse lands at 1.30)
| Time | Pose |
|---|---|
| 0.0 | Idle. |
| 0.50 | Raises the staff high (`right_arm` 150° up), the lantern swinging, `left_arm` reaching toward the player with fingers spread (90° forward). Sound: chant at 0.5. |
| 1.10 | Hold, a 2° tremble, `head` 15° up. |
| 1.30 | **Strikes the staff down** into the mud (linear): `right_arm` 30° forward, `body` 30° forward. The code drops the curse on the player. |
| 2.0 | Idle. |

**`sink`** (hold, 1.2 s): she sinks into the mud to vanish (the code hides her after this).
| Time | Pose |
|---|---|
| 0.0 | Idle. |
| 0.30 | Pulls the shawl round her: arms 40° forward and 40° in, `head` 20° down. Sound: sink at 0.3. |
| 1.0 | `root` down 30 px (sunk below the ground), slowly, a 5° spin on Y. |
| 1.2 | Hold. |

**`emerge`** (once 1.2 s): the reverse: starts with `root` down 30 px and rises, the shawl opening at 1.0, back to idle at 1.2. Sound: emerge at 0.1.

**`cackle`** (once 1.4 s): `body` straightens 10°, `head` 20° up, shoulders shake (`body` ±2° every 0.1 s from 0.3 to 1.0). Sound: cackle at 0.3.

**`hurt`** (once 0.3 s): `body` 10° back, `head` 10° back, the lantern swings 15°. Back at 0.3.

**`death`** (hold, 1.6 s): the curse leaves her.
| Time | Pose |
|---|---|
| 0.0 | Idle. |
| 0.40 | Drops the staff (it tips 80° forward and falls), `body` straightens fully (0°), `head` 15° up: for a moment she stands tall, like the healer she was. |
| 1.00 | Sinks to the ground: `root` down 8 px, `body` 30° forward, arms 20° out. |
| 1.6 | Hold. The code turns her into a puff of swamp flowers. |

## 8. Done when

- [ ] Bone names exactly as in §5.1 (the code uses `head`, `staff`, `lantern`, `hex_bottle`)
- [ ] Reads at 20 blocks: hunched shawl, crooked staff with a hanging lantern
- [ ] Not a cartoon witch: no pointy hat, no warts and green skin
- [ ] The lantern always hangs down and swings after quick moves
- [ ] `sink` ends 30 px underground and `emerge` starts there
- [ ] All A, then B animations; files named and placed as in §4; concepts saved; art guide §8 checklist ticked

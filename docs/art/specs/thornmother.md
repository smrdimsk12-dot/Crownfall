# Spec: The Thornmother (T3 story boss, first of the Pentarchy)

> Asset #18. The biggest model so far and the **first Pentarch**, one of the five tragic guardians at the heart of the story. Do it **last** in this pack, after the Thornling (her helpers) and with the Fallen Paladin's lessons fresh. Take your time: this is the boss people will remember.
> Read the Art guide first. Uses the Verdant Reach ramps from Spec 17 plus the new ones below.

## 1. What it is

**Lady Maelis of the Sylvan Court** was the elven ranger who taught Princess Elowen to climb trees and name every bird. When the Crown shattered, she took the **Shard of Wood** to protect her forest. The shard turned her love into a grip: she holds the forest **so tightly it can't breathe**. Now she is **the Thornmother**: half elf, half ancient tree, **rooted** in the heart of the Verdant Reach, strangling everything she meant to save.

Her fight **teaches positioning and dealing with adds**: roots erupt where you stand, vines sweep wide arcs, and thornlings pour out of the ground. In phase 2 she **tears herself out of the earth** and walks on her roots.

**Her story (show it in the art):** under the thorns she's still a graceful elven ranger: a sad, beautiful face, a ranger's bow grown into her left arm, a **carved wooden bird** tucked in a knot-hole over her heart (her Keepsake: Elowen gave it to her). Her crown is a tangle of thorn branches; at death it **blossoms**.

- **Tier:** T3 story boss, Pentarch of Wood. **Where:** the Heartwood Glade, the centre of the Verdant Reach.
- **Size in game:** about **4.5 blocks** tall standing (72 px to the top of the crown), about 4 blocks while rooted. Hitbox 2.0 × 4.2.
- **Two phases:** phase 1 (100 % to 50 %) **rooted** in the centre, she doesn't move; phase 2 (50 % to 0 %) **uprooted**, walking on four great roots.
- **Texture:** one `thornmother.png`, **256×256** (a giant: the Art guide allows 256 for giants).

## 2. Design

**Silhouette words:** tall, tragic, tangled, a dryad-queen with a crown of thorns. From 30 blocks you must see: **the thorn crown, the long trailing vine hair, and the roots spreading from her waist**.

| Part | Look |
|---|---|
| Head | An **elven woman's face**: long, fine features, high cheekbones, **closed or half-closed sad eyes** with glowcap-coloured irises, long pointed ears. Skin is pale green-gold, turning to **bark** at the temples, jaw and neck (bark creeping over her). |
| Crown | Three **thorn branches** growing up from her head like a crown, with twigs and thorns, bark-coloured with red thorns. At death, **blossoms** open on them. |
| Hair | Long hair made of **hanging vines and willow leaves**, falling down her back to her waist, two strands at the front over her shoulders. |
| Torso | Slender. A **bodice of bark plates** like armor, with **moss** at the edges. Over her heart, a **knot-hole** with the **carved wooden bird** sitting in it (small, visible if you look). |
| Shoulders | **Bark pauldrons** with small fungus caps (glowcap colour) growing on them. |
| Right arm | Elven arm (bark-wrapped) whose hand has become a **long thorny vine whip** that trails on the ground. |
| Left arm | Holds a **living bow** grown out of her forearm: branches for limbs, a vine for the string, leaves at the tips. She was a ranger. |
| Lower body | A **skirt of bark and hanging roots** from the waist, and under it **four great roots** that spread into the ground (phase 1) or carry her like legs (phase 2). |

**Colours:** ancientwood bark, vine green, thorn red, glowcap, blossom (Spec 17), and the new elf skin and moss ramps below. **No gold** (her "gold" look comes from the elf skin ramp's light tones), no glow texture.

### New ramps

| Ramp | 1 darkest | 2 shadow | 3 base | 4 light | 5 highlight |
|---|---|---|---|---|---|
| Elf skin (green-gold) | `#5A5A30` | `#7E7E45` | `#A3A262` | `#C2C084` | `#DCDAA8` |
| Moss | `#2A3C1A` | `#3E5626` | `#557336` | `#70904A` | `#8EAE62` |
| Willow leaf | `#3C4A22` | `#566A30` | `#728A40` | `#92A858` | `#B4C47A` |

**Don't:** horns, skulls, a monstrous mouth, glowing red eyes, gore, insect legs (the roots are roots, not spider legs: keep them knobbly, bark-textured, tapering, with root hairs), dragon shapes. She is **sad and beautiful**, not a horror.

## 3. Concept prompts

**Image generator:**

> Character concept art of a tragic elven forest queen fused with an ancient tree, full body front view and back view. A tall graceful elven woman with a sad beautiful face, half-closed eyes with pale cyan irises, long pointed ears, pale green-gold skin turning into bark at her temples and jaw, a crown of three thorny branches growing from her head, long hair made of hanging vines and willow leaves falling to her waist, a bodice of bark plates edged with moss, bark shoulder plates with small glowing cyan mushroom caps, a small carved wooden bird sitting in a knot-hole over her heart. Her right hand becomes a long thorny vine whip trailing on the ground; her left forearm grows a living bow of branches with a vine string and leaves. From her waist, a skirt of bark and hanging roots, and four great knobbly roots spreading into the ground. Bright storybook fantasy colours, sunlight through leaves, clear readable silhouette, blocky low-poly shapes that could be built from cubes, plain light background. No horns, no skulls, no gore, no insect legs, no dragons, no text.

**Image generator (the death moment, for mood):**

> The same elven tree queen in her last moment: the thorns withering, white and pink blossoms opening on her branch crown, her face peaceful, holding out a small carved wooden bird in her open hand, starlings flying up around her. Soft golden light, sad and beautiful. No text.

**Tripo3D:**

> Blocky cube-based giant elven tree woman about 72 units tall, head 8x9x8 with long pointed ears and a crown of three thorny branches, slender torso 10x14x6 with bark plates, long vine hair down the back, right arm ending in a long thorny vine whip, left arm with a branch bow, a bark skirt at the waist, standing on four thick knobbly roots like legs, plain colours, no horns, no dragons.

Save picks in `art/concepts/thornmother/`.

## 4. Files to make

| File | Folder |
|---|---|
| `thornmother.bbmodel` | `art/blockbench/` |
| `thornmother.geo.json` | `assets/geo/` |
| `thornmother.animation.json` | `assets/animations/` |
| `thornmother.png` (256×256) | `assets/textures/entity/` |

## 5. Model

Pixels, Y up from the ground, Z negative = front, R/L = her right/left. Build the right side, mirror to the left (except the arms: they're different).

**The rest pose is phase 2 (standing on her roots).** Phase 1's rooted pose is made in the animations by lowering her and spreading the roots.

### 5.1 Bone hierarchy

```
root                            pivot 0, 0, 0
├── root_fr                     pivot R5, 18, -4    (front-right root, "hip")
│   └── root_fr_tip             pivot (end of root_fr)
├── root_fl                     pivot L5, 18, -4
│   └── root_fl_tip
├── root_br                     pivot R5, 18, 4
│   └── root_br_tip
├── root_bl                     pivot L5, 18, 4
│   └── root_bl_tip
├── skirt                       pivot 0, 36, 0      (bark skirt and hanging roots; sways)
└── body                        pivot 0, 36, 0      (waist)
    ├── keepsake_bird           pivot 0, 44, -3     (in the knot-hole; the code hides it in the death scene)
    ├── hair_back               pivot 0, 56, 4
    │   └── hair_back_tip       pivot 0, 44, 5
    ├── hair_right              pivot R4, 55, -2
    ├── hair_left               pivot L4, 55, -2
    ├── head                    pivot 0, 50, 0      (the code turns this to look at the player)
    │   └── crown               pivot 0, 59, 0
    │       ├── branch_center   pivot 0, 59, 1
    │       ├── branch_right    pivot R2, 58, 0
    │       ├── branch_left     pivot L2, 58, 0
    │       └── blossoms        pivot 0, 64, 0      (hidden by the code until the death scene)
    ├── right_arm               pivot R7, 49, 0     (shoulder)
    │   └── right_forearm       pivot R7, 38, 0     (elbow)
    │       ├── held_bird       pivot R7, 26, -2    (hidden until the death scene)
    │       └── whip_1          pivot R7, 25, 0     (the vine whip, three segments)
    │           └── whip_2      pivot R7, 15, 0
    │               └── whip_3  pivot R7, 5, 0
    └── left_arm                pivot L7, 49, 0
        └── left_forearm        pivot L7, 38, 0
            └── bow             pivot L7, 27, 0     (grip)
                ├── bow_upper   pivot L7, 27.5, -1
                ├── bow_lower   pivot L7, 27.5, 1
                └── bow_string  pivot L7, 27, 0
```

### 5.2 Cubes

| Bone | Cube | Size (W×H×D) | From → To | Inflate | Notes |
|---|---|---|---|---|---|
| root_fr | upper | 4×12×4 | R3..R7, 6..18, −6..−2 | 0 | Thick root, bark |
| root_fr | knot | 5×3×5 | R2.5..R7.5, 14..17, −6.5..−1.5 | 0 | Knobbly joint near the hip |
| root_fr_tip | tip | 3×8×3 | R3.5..R6.5, −2..6, −5.5..−2.5 | 0 | Tapering; root hairs painted at the end |
| root_fl / root_br / root_bl (+ tips) | (same 3 cubes) | mirrored / moved to z 2..6 for the back roots | | | Mirror UV is fine |
| skirt | skirt | 14×20×10 | −7..7, 16..36, −5..5 | 0 | Bark, hanging roots painted on the bottom 6 rows with transparent gaps |
| skirt | fringe | 14×6×10 | −7..7, 14..20, −5..5 | 0.5 | Loose hanging roots and moss, mostly transparent |
| body | torso | 10×14×6 | −5..5, 36..50, −3..3 | 0 | Bark bodice, knot-hole over the heart (left side of her chest: her left = L) |
| body | waist_moss | 11×3×7 | −5.5..5.5, 35..38, −3.5..3.5 | 0.25 | Moss belt |
| keepsake_bird | bird | 2×2×3 | L1..L3, 43..45, −5..−2 | 0 | Tiny carved bird, sticks out of the knot-hole 2 px |
| head | head | 8×9×8 | −4..4, 50..59, −4..4 | 0 | Face, ears painted on the sides plus the ear cubes |
| head | ear_right | 4×2×1 | R4..R8, 54..56, 0..1 | 0 | Long pointed ear, cube tilted 20° up on Z |
| head | ear_left | mirrored | L4..L8 | | |
| head | nose | 2×2×1 | −1..1, 53..55, −5..−4 | 0 | Fine, straight |
| crown | band | 9×2×9 | −4.5..4.5, 58..60, −4.5..4.5 | 0 | Twisted twig circlet |
| branch_center | branch | 2×10×2 | −1..1, 59..69, 0..2 | 0 | Bone tilted 15° back |
| branch_center | twig | 4×1×1 | −1..3, 65..66, 1..2 | 0 | Side twig |
| branch_right | branch | 2×9×2 | R2..R4, 58..67, −1..1 | 0 | Bone tilted 25° out (Z) |
| branch_right | twig | 1×4×1 | R4..R5, 62..66, −0.5..0.5 | 0 | |
| branch_left | (same 2 cubes) | mirrored | | | |
| blossoms | flower ×5 | 2×2×2 | on the branch tips and twigs (place by eye) | 0 | Blossom ramp, hidden until death |
| hair_back | hair | 9×12×2 | −4.5..4.5, 44..56, 4..6 | 0 | Vines and willow leaves; ragged edges |
| hair_back_tip | hair | 8×12×2 | −4..4, 32..44, 5..7 | 0 | Swings separately, longest strands reach y 32 |
| hair_right | strand | 2×14×2 | R3..R5, 41..55, −4..−2 | 0 | Front strand over the shoulder |
| hair_left | strand | mirrored | | | |
| right_arm | upper | 4×11×4 | R5..R9, 38..49, −2..2 | 0 | Bark-wrapped arm |
| right_arm | pauldron | 6×4×7 | R4..R10, 46..50, −3.5..3.5 | 0.25 | Bark plate, 2 fungus caps on top |
| right_arm | fungus | 3×1×3 | R6..R9, 50..51, −1.5..1.5 | 0 | Glowcap-coloured cap |
| right_forearm | forearm | 4×10×4 | R5..R9, 28..38, −2..2 | 0 | |
| right_forearm | hand | 4×3×4 | R5..R9, 25..28, −2..2 | 0.25 | Fingers wrapped in vines; the whip grows out of it |
| held_bird | bird | 2×2×3 | R6..R8, 24..26, −4..−1 | 0 | Same as `keepsake_bird`, in her palm |
| whip_1 | vine | 2×10×2 | R6..R8, 15..25, −1..1 | 0 | Thorny vine |
| whip_2 | vine | 2×10×2 | R6..R8, 5..15, −1..1 | 0 | |
| whip_3 | vine | 1×6×1 | R6.5..R7.5, −1..5, −0.5..0.5 | 0 | Thin tip, a leaf at the end painted |
| left_arm | upper, pauldron, fungus | (as right) | mirrored | | **Own UV**: different moss and fungus pattern |
| left_forearm | forearm, hand | (as right) | mirrored | | Own UV: the bow grows out of the outer side |
| bow | grip | 2×4×2 | L6..L8, 25..29, −1..1 | 0 | Bark grip fused to the hand |
| bow_upper | limb | 1×1×14 | L6.5..L7.5, 27..28, −15..−1 | 0 | Branch, leaves at the tip; bone bent 20° toward the string side |
| bow_lower | limb | 1×1×14 | L6.5..L7.5, 27..28, 1..15 | 0 | Mirror of the upper |
| bow_string | string | 1×1×30 | L6.5..L7.5, 29..30, −15..15 | 0 | A thin vine |

**About 50 cubes** (budget 200). You're welcome to add up to ~80 detail cubes: more twigs, thorns on the whip (1×1×2 spikes), mushrooms on the roots, extra hanging roots on the skirt, leaves in the hair. Keep them inside the bones above.

**Roots in the rest pose:** build the roots straight first (the table), then rotate the bones: each `root_*` **35° outward** (front roots also 20° forward, back roots 20° back), each `*_tip` **35° back inward** so it points straight down. **Check from the front and side that every tip ends at y 0** (adjust by a few degrees if not). That's the phase-2 standing pose.

## 6. Texture (`thornmother.png`, 256×256)

Create the Box UV template once the cubes are final. Give the left arm its own UV (moss and bow differ).

| Part | Paint |
|---|---|
| head | Elf skin ramps 3–5 on the face; **bark creeping** in from the temples, jaw line and neck (ancientwood bark ramps 2–4 in irregular patches with a ramp-1 edge line). **Eyes:** 3×1 each, half-closed (a ramp-2 lid row above), irises glowcap ramp 4 with a ramp-1 pupil pixel. Fine eyebrows (vine green ramp 2). A thin straight nose (ramp 4 highlight, ramp 2 shadow). Lips ramp 2, sad: the corners 1 px lower. A single **tear track** of moss green from one eye. |
| ears | Elf skin, the inner face ramp 2, bark tips. |
| crown band, branches | Bark ramps 1–4 with **thorns** (thorn red single pixels and 1×2 spikes), twig ends ramp 5. |
| blossoms | Blossom ramps 3–5, a glowcap-4 centre pixel each. |
| hair | Vines (vine green 2–4) hanging in vertical strands, **willow leaves** (willow leaf ramps 3–5, 1×2 slanted pixels) along them, ragged bottom edges with transparent gaps. A few tiny blossom-ramp buds. |
| torso | **Bark bodice plates** (bark 2–4) with ramp-1 seams, **moss** (moss ramps 3–5) along the plate edges. The **knot-hole** over her heart: a 4×4 ring of bark ramp 1–2 on the front face at her left chest, dark inside. |
| keepsake_bird / held_bird | **Pale carved wood** (Spec 7's carved wood ramp), knife facets (ramp 4 top-left, ramp 2 bottom-right), a 1-px dark eye. Lovingly made. |
| waist_moss | Moss ramps with a few glowcap-ramp mushroom pixels. |
| pauldrons | Bark plates, moss edges; **fungus caps** in glowcap ramps 3–5 with ramp-2 gills underneath. |
| arms | Elf skin shows on the inside of the arms; bark wraps spiral round the outside (diagonal bands). |
| hands | Elf skin fingers (long, 1-px lines) wrapped in vines. |
| whip | Vine green with **thorns** every 2–3 px (thorn red), the tip a small leaf (willow leaf ramp). |
| bow | Branch limbs (bark), leaves at both tips, grip bark fused into the forearm (no seam), **string** a thin vine (vine green 4). |
| skirt / fringe | Bark ramps 1–3, vertical; **hanging roots** (bark 3–4 lines) with transparent gaps between them in the bottom rows; moss patches. |
| roots | Knobbly bark (bark ramps 1–4), **knots** as rings, small mushrooms (glowcap) and moss on the upper sides, **root hairs** at the tips (1-px bark-4 lines on transparent). |

## 7. Animations

File: `thornmother.animation.json`. All names start with `animation.thornmother.`.

**Telegraph rule for this boss:** her lesson is **positioning**, so most attacks hit **areas**, not you directly. Every attack's first hit is **at least 0.8 s** after the start, and every area attack has a ground marker from the code. The punish window is when the player can safely hit back.

| Name | Length | Loop | Hit times | Punish window | Phase | Priority |
|---|---|---|---|---|---|---|
| `idle_rooted` | 4.0 s | Loop | — | — | 1 | A |
| `vine_lash` | 1.8 s | Play once | 1.00 | 1.2–1.8 | 1 and 2 | A |
| `root_spikes` | 2.0 s | Play once | 1.20 (spikes erupt) | 1.3–2.0 (arms in the ground) | 1 and 2 | A |
| `death` | 8.0 s | Hold on last frame | — | — | — | A |
| `intro` | 5.0 s | Play once | — | — | start | B |
| `thorn_volley` | 2.4 s | Play once | 1.10, 1.40, 1.70 (arrows leave) | 1.9–2.4 | 1 and 2 | B |
| `summon_thornlings` | 2.6 s | Play once | 1.60 (they emerge) | whole animation | 1 and 2 | B |
| `phase_transition` | 5.0 s | Play once | — | — (she can't be hurt) | 1 → 2 | B |
| `idle_phase2` | 2.0 s | Loop | — | — | 2 | C |
| `walk_phase2` | 1.6 s | Loop | — | — | 2 | C |
| `lash_combo` | 2.6 s | Play once | 0.80, 1.40, 2.10 | 2.2–2.6 | 2 | C |
| `seed_burst` | 2.4 s | Play once | 1.50 (ring of seeds bursts) | 1.7–2.4 | 2 | C |

**Priority A** = a playable phase 1. **B** = the full phase 1 and the story moments. **C** = phase 2.

Sounds: `crownfall:entity.thornmother.creak`, `.lash`, `.rumble`, `.spikes`, `.bow_draw`, `.thorn_shot`, `.call` (a sad, bird-like call), `.uproot`, `.roar`, `.root_step`, `.seed_burst`, `.sigh`, `.starlings`.

### Keyframes

Angles are from the rest pose (phase 2 standing). **"Rooted pose"** is the first keyframe of `idle_rooted`; **"phase-2 stance"** is the first keyframe of `idle_phase2`.

**`idle_rooted`** (loop 4.0 s): swaying like a tree in the wind. Slow.
| Time | Pose |
|---|---|
| 0.0 | **Rooted pose:** `root` down **8 px**. Roots spread flat: each `root_*` **70° outward**, tips **20° further down** (they go into the ground: below y 0 is fine for the tips here). `skirt` rests on the ground. `body` upright, `head` 10° down (grieving). Arms: `right_arm` 15° out, whip lying on the ground in a curve (`whip_1` 30° forward, `whip_2` 30° more, `whip_3` 20° more); `left_arm` 20° forward, bow held low. |
| 1.0 | Sway right: `body` 4° right (Z), `hair_back_tip` 8° left (lagging), crown branches 3° left. |
| 2.0 | `body` up 0.5 px (breath), `head` up 4°. Sound: creak at 2.0. |
| 3.0 | Sway left: `body` 4° left, hair 8° right. |
| 4.0 | Same as 0.0. |

**`vine_lash`** (once 1.8 s, hit 1.00): a huge flat sweep with the whip around her front. Dodge: move out of the arc, or jump/roll through the timing.
| Time | Pose |
|---|---|
| 0.0 | Rooted pose (or phase-2 stance; the code blends). |
| 0.60 | **Wind-up:** `body` twisted **50° right**, `right_arm` swung back and out (80° back, 60° out), the whip **trailing behind** her on the right (`whip_1` 40° back, `whip_2` 30° back, `whip_3` 30° back). `head` turned to the player. Sound: creak at 0.3. |
| 0.85 | Hold the wind-up, whip tip lifting 20° (the tell). |
| 1.00 | **Lash (linear from 0.85):** `body` twisted **50° left**, `right_arm` swept across the front to 70° inward, the whip **flat at knee height** in a wide arc; segments trail: `whip_1` 20° behind the arm, `whip_2` 40°, `whip_3` 50° (it cracks last). Sound: lash at 0.95. |
| 1.20 | Follow-through: the whip wraps round to her left, segments settling. |
| 1.8 | Back to the starting pose. |

**`root_spikes`** (once 2.0 s, spikes at 1.20): she plunges her hands into the earth and roots burst up under the player (the code places markers at 0.3 and spawns the spikes at 1.2).
| Time | Pose |
|---|---|
| 0.0 | Rooted pose. |
| 0.30 | Both arms rise high: arms 160° up, `head` 20° up, `body` arched 10° back. Crown branches spread 10°. Sound: rumble at 0.3. |
| 0.90 | Hold high, a 2° tremble (the tell). |
| 1.20 | **Plunge (linear from 0.90):** `body` 35° forward, both arms down to 30° forward and **into the ground** (hands below y 0 is fine), `head` 20° down. The whip slaps the ground. Sound: spikes at 1.20. |
| 1.30 → 1.80 | Held, arms in the ground. Hair falls forward (`hair_right` and `hair_left` 30° forward). |
| 2.0 | Pulls out, back to the rooted pose. |

**`thorn_volley`** (once 2.4 s, arrows at 1.10, 1.40, 1.70): three quick thorn arrows from her living bow. The code fires one at each hit time.
| Time | Pose |
|---|---|
| 0.0 | Rooted pose. |
| 0.40 | **Draw:** `left_arm` raised 90° forward (pointing at the player, the bow upright), `right_arm` 90° forward and 20° in (hand at the string), `body` turned 25° so her left shoulder faces the player. Sound: bow_draw at 0.4. |
| 0.95 | Fully drawn: `right_arm` pulled back to 70° forward, 35° in, `bow_string` 5 px back, limbs bend 8° more. |
| 1.10 | **Shot 1 (linear):** string snaps forward, `right_arm` flicks 15° back. Sound: thorn_shot. |
| 1.25 | Redraw (string back 4 px, quick). |
| 1.40 | **Shot 2.** Sound: thorn_shot. |
| 1.55 | Redraw. |
| 1.70 | **Shot 3.** Sound: thorn_shot. |
| 1.90 | Bow lowered to 40° forward. |
| 2.4 | Rooted pose. |

**`summon_thornlings`** (once 2.6 s, they emerge at 1.60): she calls the forest's children.
| Time | Pose |
|---|---|
| 0.0 | Rooted pose. |
| 0.50 | Arms spread wide (both 90° out), palms down, `head` 15° up, eyes toward the canopy. Hair lifts 15° (a wind). Sound: call at 0.5. |
| 1.20 | Arms sweep slowly down toward the ground (60° out, 20° forward). Roots **pulse**: each root tip up 1 px and back, one after another (0.1 s apart). |
| 1.60 | Hands open over the ground (`body` 10° forward). The code makes thornlings emerge now. |
| 2.6 | Rooted pose. |

**`intro`** (once 5.0 s): the player walks into the glade. She's asleep, grown into the earth.
| Time | Pose |
|---|---|
| 0.0 | **Dormant:** the rooted pose, but `body` slumped 30° forward, `head` 40° down, arms hanging limp to the ground, hair hanging over her face. Like a dead tree. |
| 1.00 | A creak: `head` twitches 5°. Sound: creak at 1.0. |
| 2.00 | She **rises slowly**: `body` up to 0°, `head` lifting to 0°, arms coming up to the rooted pose. Hair falls back from her face. |
| 3.00 | Looks at the player (`head` 10° down at them). The title card appears (code). |
| 3.60 | Lifts the bow (left arm 60° forward), lets the whip uncoil on the ground (whip segments straightening out from 0° to 20° one after another). |
| 4.40 | Crown branches spread 10°, `body` arches 5° back. Sound: call at 4.4. |
| 5.0 | Rooted pose. |

**`phase_transition`** (once 5.0 s): at 50 % health she **tears herself out of the ground**. The code makes her invulnerable while it plays.
| Time | Pose |
|---|---|
| 0.0 | Rooted pose. |
| 0.50 | Cries out: `head` 25° up, arms 120° up and out, `body` arched 15° back. Sound: roar at 0.5. |
| 1.20 | Grips: arms come down, hands on the skirt, `body` 20° forward, straining. The ground cracks (code particles). |
| 2.00 | **First root pulls free:** `root_fr` lifts from 70° out to 40° out, its tip comes up out of the ground (tip from 20° down to 0°). `root` up 2 px. Sound: uproot at 2.0. |
| 2.50 | `root_fl` frees itself the same way. `root` up 2 px more. |
| 3.00 | Back roots free together. `root` up to 0 (standing on all four roots: the rest pose). |
| 3.60 | A stagger as she finds her balance: `body` sways 8° right, then left at 4.0. |
| 4.40 | Raises her head, glares at the player, the whip rises off the ground (`whip_1` 40° forward). Sound: roar at 4.4. |
| 5.0 | Phase-2 stance. |

**`idle_phase2`** (loop 2.0 s): restless on her roots.
| Time | Pose |
|---|---|
| 0.0 | **Phase-2 stance:** standing on the four roots (rest pose roots), `root` 0, `body` 10° forward, `head` 5° down, whip held up and curling (`whip_1` 30° forward, `whip_2` 20°, `whip_3` 20°), bow arm 40° forward. |
| 0.5 | `root_fr` and `root_bl` lift their tips 10° (shifting weight). |
| 1.0 | `body` up 0.5 px, hair sways 6°. |
| 1.5 | `root_fl` and `root_br` lift 10°. |
| 2.0 | Same as 0.0. |

**`walk_phase2`** (loop 1.6 s, in place): she walks on her four roots in a **diagonal-pair gait** (like the deer): front-right with back-left, then front-left with back-right. Heavy, creaking.
| Time | Pose |
|---|---|
| 0.0 | `root_fr` and `root_bl` **lifted and swinging forward**: upper 20° forward and 10° up from the rest angle, tip 30° back (curled). `root_fl` and `root_br` planted. `body` 3° toward the planted side. |
| 0.4 | `root_fr` and `root_bl` **plant** (back to the rest angles, tips at y 0). `root` down 1 px. Sound: root_step at 0.4. |
| 0.8 | `root_fl` and `root_br` lifted and swinging forward. `body` 3° the other way. |
| 1.2 | They plant. `root` down 1 px. Sound: root_step at 1.2. |
| 1.6 | Same as 0.0. |
Throughout: `skirt` sways ±4°, hair ±6° lagging 0.2 s, whip tip ±10°.

**`lash_combo`** (once 2.6 s, hits 0.80, 1.40, 2.10): three whip strikes, the last one overhead.
| Time | Pose |
|---|---|
| 0.0 | Phase-2 stance. |
| 0.50 | **Wind-up 1:** `body` 40° right, whip trailing back-right. Sound: creak. |
| 0.80 | **Lash 1 (linear):** flat sweep to the left (as `vine_lash` at 1.00). Sound: lash. |
| 1.15 | **Wind-up 2:** the whip swings back round behind her to the left (backhand), `body` 40° left. |
| 1.40 | **Lash 2 (linear):** backhand sweep to the right. Sound: lash. |
| 1.80 | **Wind-up 3:** `right_arm` straight up (170°), the whip **hanging back over her head** (segments 60° back), `body` arched 10° back. |
| 2.10 | **Lash 3 (linear):** overhead crack straight down in front of her: `right_arm` 60° forward, `body` 25° forward, whip segments slam flat on the ground in a line. Sound: lash and spikes. |
| 2.6 | Phase-2 stance. |

**`seed_burst`** (once 2.4 s, burst at 1.50): she curls in and bursts a ring of seed-pods around her. Get away from her.
| Time | Pose |
|---|---|
| 0.0 | Phase-2 stance. |
| 0.40 | Curls in: arms crossed over her chest (both 60° forward and 50° in), `body` 25° forward, `head` 30° down, hair falling round her. Roots draw in (each 15° inward). `root` down 2 px. Sound: rumble at 0.4. |
| 1.20 | Tighter: a 2° tremble; crown branches spread 15°. |
| 1.50 | **Burst (linear from 1.20):** arms fling out wide (90° out), `body` arched 15° back, `head` 20° up, roots kick outward 20°, hair flies up 30°. Sound: seed_burst. |
| 1.70 | Hold the burst pose. Punish window. |
| 2.4 | Phase-2 stance. |

**`death`** (hold last frame, 8.0 s): her last moment of clarity. Slow and gentle. The code shows `blossoms` and `held_bird` and hides `keepsake_bird` at the times below.
| Time | Pose |
|---|---|
| 0.0 | Phase-2 stance (or the rooted pose; the code blends). |
| 0.50 | Shudders: `body` 10° back, `head` 15° up, arms 20° out. The whip goes limp (segments droop 30°). Sound: sigh at 0.5. |
| 1.50 | **Sinks:** roots spread out flat again (the rooted pose angles), `root` down 8 px, slowly. The whip lies on the ground. The bow arm lowers to her side. |
| 2.50 | The thorns soften: crown branches droop 10°, `body` 10° forward. |
| 3.00 | **Blossoms:** the code shows the `blossoms` bone; animate its **scale from 0.2 at 3.00 to 1.0 at 3.80** so the flowers open. Hair sways gently 6°. |
| 3.80 | `head` lifts and looks at the player, peaceful (no frown). Her **right hand** goes to her heart: `right_arm` 70° forward and 45° in, hand at the knot-hole. |
| 4.40 | She takes the bird: at **4.40** the code hides `keepsake_bird` and shows `held_bird`. Her hand comes away from her chest a little (`right_arm` 60° forward, 30° in). |
| 5.20 | **Holds out the bird** to the player: `right_arm` 80° forward, palm up, `head` 10° down toward it. (Her last line appears as a subtitle here: "Tell her... the starlings came back this year.") |
| 6.40 | Hold. A gentle, warm gesture: `head` tilts 8° to the side. Sound: starlings at 6.4 (the code sends a flock of birds up from the glade). |
| 7.20 | `head` bows 15°, `body` 5° forward. Crown branches 5° further down. |
| 8.0 | Hold. The code fades her into leaves and drops the loot, the **Shard of Wood** and the carved bird (her Keepsake). |

## 8. Done when

- [ ] Bone names exactly as in §5.1 (the code uses `head`, `crown`, `blossoms`, `keepsake_bird`, `held_bird`, the whip segments, the bow bones, the four roots and their tips)
- [ ] Silhouette reads at 30 blocks: thorn crown, long vine hair, roots spreading from the waist
- [ ] Her face is beautiful and sad, not monstrous; bark creeping over elf skin; the carved bird visible in the knot-hole
- [ ] Rest pose (phase 2) stands with every root tip on y 0; the rooted pose spreads the roots flat with `root` down 8 px
- [ ] `phase_transition` pulls the roots out one by one and ends in the phase-2 stance
- [ ] The death scene: blossoms open, she takes the bird from her heart and holds it out
- [ ] Every attack's first hit at least 0.8 s after the start; all A, then B, then C animations with exact names, lengths, loop modes and hit times
- [ ] Files exported and named as in §4; concepts saved; art guide §8 checklist ticked

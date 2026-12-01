# Spec: Wild Elf (T3 Verdant Reach mob, 2 variants)

> Asset #20. Elves of the Sylvan Court who went wild when the Thornmother fell. Tall, slim and fast: the first **agile humanoid** in the pack, with a backflip and a leap. Like the Bandit, one model with toggled gear.
> Read the Art guide first. Uses the Verdant Reach ramps (Spec 17) and the elf skin ramp (Spec 18).

## 1. What it is

The wood elves served Lady Maelis. When she became the Thornmother, some of them followed her into madness: they paint their faces with sap, wear leaves and bark, and shoot anything that walks into the forest. They're proud and graceful, not savage. They **keep their distance**, leap away when you close in, and fight in pairs (an archer and a blade-dancer).

- **Tier:** T3. **Where:** the Verdant Reach, and Overworld old-growth forests near Reach portals.
- **Size in game:** **2.1 blocks** tall (34 px), slim. Hitbox 0.6 × 2.05.
- **One model, two textures, toggled gear:**

| Variant | Texture | Gear bones | Fights with |
|---|---|---|---|
| Wild elf archer | `wild_elf_archer.png` | `longbow`, `arrow`, `quiver` | Longbow, keeps 12+ blocks away, leaps back when you get close |
| Wild elf blade-dancer | `wild_elf_dancer.png` | `leaf_blade_right`, `leaf_blade_left` | Two curved leaf-shaped blades, fast spinning slashes |

## 2. Design

**Silhouette words:** tall, slim, graceful, leaf-crowned. From 20 blocks you must see: **long pointed ears, a tall slim body and long legs**.

| Part | Look |
|---|---|
| Head | Narrow elven face, long **pointed ears** angled back, sharp eyes (glowcap irises), **sap war-paint** (dark green stripes across the eyes). Long hair tied back in a tail with leaves woven in. |
| Body | Slim, a **leaf-and-bark armor** vest (overlapping leaves like scales), a moss sash. |
| Arms | Long and thin, bark bracers, bare elf-skin upper arms with sap tattoos. |
| Legs | Long, wrapped in green cloth, bark greaves, soft leather boots. |
| Archer | A tall **longbow** of pale wood with leaf carvings, a bark quiver on the back. |
| Blade-dancer | Two curved **leaf blades** (blades shaped like long leaves, pale silver-green: Twilight Silver later) and a short cape of leaves. |

**Colours:** elf skin, vine green, willow leaf, moss, ancientwood bark, glowcap (eyes and a few charm beads), thorn red (a few berries in the hair), and **T3 silver** for the blades. New ramp:

| Ramp | 1 darkest | 2 shadow | 3 base | 4 light | 5 highlight |
|---|---|---|---|---|---|
| Twilight silver (T3) | `#6E7C84` | `#95A3AA` | `#B8C6CC` | `#D8E3E8` | `#F0F6F8` |

**Don't:** pointed teeth, red glowing eyes, skulls, tribal clichés like bone necklaces. They're a proud ancient people gone wild with grief.

## 3. Concept prompt

> Character concept of two wild wood elves from an ancient magical forest, front and back views: tall and slim with long legs, long pointed ears angled back, narrow proud faces with dark green sap war-paint across the eyes and pale cyan eyes, long hair tied back with leaves woven in, armor made of overlapping leaves and bark plates, moss sashes, bark bracers and greaves, soft leather boots. One holds a tall pale wooden longbow carved with leaves and carries a bark quiver; the other holds two curved silver-green blades shaped like long leaves and wears a short cape of leaves. Graceful, dangerous, sad. Bright storybook fantasy colours, blocky shapes that could be made from cubes, plain light background. No skulls, no gore, no dragons, no text.

Save picks in `art/concepts/wild_elf/`.

## 4. Files to make

| File | Folder |
|---|---|
| `wild_elf.bbmodel` | `art/blockbench/` |
| `wild_elf.geo.json` | `assets/geo/` |
| `wild_elf.animation.json` | `assets/animations/` |
| `wild_elf_archer.png`, `wild_elf_dancer.png` (64×64, same layout) | `assets/textures/entity/` |

## 5. Model

Like the Bandit, but **taller and slimmer**: legs 14 px, body 12 px, head 8 px; arms and legs 3 px thick.

### 5.1 Bone hierarchy

```
root                        pivot 0, 0, 0
├── right_leg               pivot R1.5, 14, 0
├── left_leg                pivot L1.5, 14, 0
└── body                    pivot 0, 14, 0
    ├── quiver              pivot 0, 22, 2.5     (archer; tilted 20° on Z)
    ├── leaf_cape           pivot 0, 25, 2       (dancer)
    ├── head                pivot 0, 26, 0
    │   ├── right_ear       pivot R3.5, 30, 0
    │   ├── left_ear        pivot L3.5, 30, 0
    │   └── hair_tail       pivot 0, 31, 3.5
    ├── right_arm           pivot R4.5, 25, 0
    │   └── right_hand      pivot R5, 13, 0
    │       ├── arrow
    │       └── leaf_blade_right
    └── left_arm            pivot L4.5, 25, 0
        └── left_hand       pivot L5, 13, 0
            ├── longbow
            │   ├── bow_upper    pivot L5, 13.5, -1
            │   ├── bow_lower    pivot L5, 13.5, 1
            │   └── bow_string   pivot L5, 13, 0
            └── leaf_blade_left
```

### 5.2 Cubes

| Bone | Cube | Size (W×H×D) | From → To | Inflate | Notes |
|---|---|---|---|---|---|
| right_leg | leg | 3×14×3 | R0..R3, 0..14, −1.5..1.5 | 0 | Wrapped cloth |
| right_leg | greave | 3×6×3 | R0..R3, 1..7, −1.5..1.5 | 0.25 | Bark greave |
| left_leg | (same 2) | mirrored | | | Mirror UV |
| body | torso | 7×12×4 | −3.5..3.5, 14..26, −2..2 | 0 | Leaf-scale vest |
| body | sash | 7×2×4 | −3.5..3.5, 14..16, −2..2 | 0.5 | Moss sash, the knot hangs at the left hip (paint) |
| quiver | quiver | 3×10×3 | −1.5..1.5, 17..27, 2..5 | 0 | Bark, arrows sticking out (paint fletching on the top) |
| leaf_cape | cape | 7×8×1 | −3.5..3.5, 17..25, 2..3 | 0 | Overlapping leaves; ragged leaf-shaped bottom edge |
| head | head | 7×8×7 | −3.5..3.5, 26..34, −3.5..3.5 | 0 | Narrow face |
| right_ear | ear | 4×2×1 | R3.5..R7.5, 29..31, 0..1 | 0 | Long, pointed; bone tilted 20° up and 25° back |
| left_ear | ear | mirrored | | | |
| hair_tail | tail | 2×7×2 | −1..1, 24..31, 3.5..5.5 | 0 | Hangs down the back, swings |
| right_arm | arm | 3×12×3 | R3.5..R6.5, 13..25, −1.5..1.5 | 0 | |
| right_arm | bracer | 3×5×3 | R3.5..R6.5, 13..18, −1.5..1.5 | 0.25 | Bark |
| left_arm | (same 2) | mirrored | | | Mirror UV |
| arrow | shaft | 1×1×14 | R4.5..R5.5, 12.5..13.5, −12..2 | 0 | Shown while drawing |
| longbow | grip | 1×3×2 | L4.5..L5.5, 11.5..14.5, −1..1 | 0 | |
| bow_upper | limb | 1×1×11 | L4.5..L5.5, 13..14, −12..−1 | 0 | Taller than the bandit's bow; leaf carving painted |
| bow_lower | limb | 1×1×11 | L4.5..L5.5, 13..14, 1..12 | 0 | |
| bow_string | string | 1×1×24 | L4.5..L5.5, 15..16, −12..12 | 0 | |
| leaf_blade_right | grip | 1×1×3 | R4.5..R5.5, 12.5..13.5, −1..2 | 0 | Wrapped vine grip |
| leaf_blade_right | blade | 1×3×10 | R4.5..R5.5, 11.5..14.5, −11..−1 | 0 | Leaf shape: transparent corners make it narrow at the base and tip, widest in the middle |
| leaf_blade_left | (same 2) | mirrored | | | Mirror UV |

**About 26 cubes** (budget 60).

**Rest pose:** standing straight, arms down, blades forward, bow along the Z axis (it turns upright when the arm rises, like the Bandit's).

## 6. Texture (64×64, two files)

| Part | Paint |
|---|---|
| head | Elf skin ramps 3–5, narrow features. **Eyes** 2×1 each: glowcap ramp 4 with a ramp-1 pupil. **Sap war-paint:** a vine-green ramp-2 stripe across both eyes (3 rows tall), with two thin lines down the cheeks. Hair: archer dark brown (bark ramps 1–2), dancer pale silver-blond (linen ramps 3–5); 2–3 willow-leaf pixels woven in, a thorn-red berry. |
| ears | Elf skin, inner face ramp 2, a glowcap bead on one ear tip. |
| torso | **Leaf scales**: rows of overlapping leaf shapes (willow leaf ramps 2–4, each leaf 2×2 with a ramp-5 tip pixel), bark plates on the shoulders. |
| sash | Moss ramps with a knot on the left hip. |
| arms | Upper arms bare elf skin with **sap tattoos** (vine green ramp 2 spirals); bracers bark. |
| legs | Vine-green cloth wraps (diagonal lines every 2 px), bark greaves, leather boots (soft, ramp 2–3). |
| hair_tail | Hair colour with leaves. |
| quiver | Bark with a leaf carving, fletching linen and willow-green. |
| leaf_cape | Overlapping big leaves (willow leaf 3–5), veins ramp 2. |
| bow | Pale carved wood (Spec 7's carved wood ramp), a carved leaf pattern, vine string. |
| leaf blades | **Twilight silver** ramps 2–5, a leaf vein line (ramp 2) down the middle, ramp-5 edge highlights; vine-wrapped grips. |

## 7. Animations

File: `wild_elf.animation.json`. Names start with `animation.wild_elf.`.

| Name | Length | Loop | Hit time | Variant | Priority |
|---|---|---|---|---|---|
| `idle` | 2.4 s | Loop | — | Both | A |
| `walk` | 1.0 s | Loop | — | Both | A |
| `bow_draw` | 0.9 s | Hold on last frame | — | Archer | A |
| `bow_release` | 0.3 s | Play once | 0.05 | Archer | A |
| `attack_twin_slash` | 1.0 s | Play once | 0.35, 0.60 | Dancer | A |
| `death` | 1.4 s | Hold on last frame | — | Both | A |
| `run` | 0.5 s | Loop | — | Both | B |
| `leap_back` | 0.8 s | Play once | — | Both | B |
| `attack_spin` | 1.2 s | Play once | 0.70 | Dancer | B |
| `hurt` | 0.3 s | Play once | — | Both | B |

Sounds: `crownfall:entity.wild_elf.call`, `.bow_draw`, `.bow_release`, `.slash`, `.leap`, `.hurt`, `.death`.

### Keyframes

**`idle`** (loop 2.4 s): alert, light on the feet.
| Time | Pose |
|---|---|
| 0.0 | Weight forward on the balls of the feet: legs 5° apart, `body` 5° forward. Arms 10° forward. Ears 0°. |
| 0.6 | `head` turns 20° right, `right_ear` flicks 10° (listening). |
| 1.2 | `body` up 0.5 px, `hair_tail` 8° back. |
| 1.8 | `head` turns 20° left, `left_ear` flicks. |
| 2.4 | Same as 0.0. |

**`walk`** (loop 1.0 s): long, silent strides: legs ±30°, arms ±15°, `body` upright, `hair_tail` swings ±8° lagging 0.1 s. Contact at 0.0 and 0.5, passing at 0.25 and 0.75.

**`run`** (loop 0.5 s): legs ±55°, `body` 15° forward, arms ±40°, ears 20° back, `hair_tail` 40° back. Contact at 0.0 and 0.25, passing keys at **0.10 and 0.35** (on the 20 fps grid).

**`bow_draw`** (hold, 0.9 s) and **`bow_release`** (0.3 s): like the Bandit archer's (Spec 2 §7) but faster and cleaner: fully drawn at **0.9**, string back 5 px, the `right_hand` at the cheek (`right_arm` 80° forward, 40° in). Release at 0.05 with the string snapping back and `right_arm` flicking 20° back.

**`attack_twin_slash`** (once 1.0 s, hits 0.35 and 0.60)
| Time | Pose |
|---|---|
| 0.0 | Idle, blades low. |
| 0.20 | **Wind-up:** both arms crossed high in front (`right_arm` 140° up and 30° in, `left_arm` 140° up and 30° in), `body` 10° back. |
| 0.35 | **Slash 1 (linear):** `right_arm` sweeps down and out to the right (40° forward, 30° out). Sound: slash at 0.30. |
| 0.60 | **Slash 2 (linear):** `left_arm` sweeps down and out to the left. `body` twisted 15° left. Sound: slash at 0.55. |
| 0.80 | Both blades out to the sides, a graceful pose. |
| 1.0 | Idle. |

**`attack_spin`** (once 1.2 s, hit 0.70): a whirling spin with both blades out.
| Time | Pose |
|---|---|
| 0.0 | Idle. |
| 0.40 | **Wind-up:** crouch (`root` down 1.5 px, legs 20° forward), both arms swept to the right (90° out to the right side), `body` twisted 60° right. |
| 0.70 | **Spin (linear):** `root` rotated **360° on Y** from 0.40 to 0.90 (linear), arms straight out to the sides (90° out), `root` up 1 px. Sound: slash at 0.65. |
| 0.90 | Spin done, `root` 0. |
| 1.2 | Idle. |

**`leap_back`** (once 0.8 s): a backflip away from the player. The code moves the entity back 5 blocks; animate in place.
| Time | Pose |
|---|---|
| 0.0 | Idle. |
| 0.15 | Crouch: `root` down 2 px, legs 35° forward, arms back 40°. Sound: leap at 0.15. |
| 0.40 | **Flip:** `root` up 4 px and rotated **180° backward** (X), legs tucked 60°, arms out. |
| 0.60 | `root` rotated **360°** (upright again), up 1 px, legs reaching down. |
| 0.70 | Lands: `root` down 1.5 px, legs 20° forward, one hand to the ground (`left_arm` 30° forward and down). |
| 0.8 | Idle. |

**`hurt`** (once 0.3 s): `body` 12° back, ears flat 20° back, arms 15° out; back at 0.3.

**`death`** (hold, 1.4 s): graceful even in death.
| Time | Pose |
|---|---|
| 0.0 | Idle. |
| 0.30 | Staggers and sinks: `root` down 3 px, legs 30° forward, `body` 20° forward, weapons dropping out of the hands. |
| 0.80 | Reaches up toward the canopy with the right hand (`right_arm` 150° up), `head` 20° up. |
| 1.20 | Falls to the side: `root` rotated 90° sideways, arm falling. |
| 1.4 | Hold. The code turns the body into falling leaves. |

## 8. Done when

- [ ] Bone names exactly as in §5.1 (the code toggles `longbow`, `arrow`, `quiver`, `leaf_blade_right`, `leaf_blade_left`, `leaf_cape`)
- [ ] Reads at 20 blocks: long ears, tall slim body
- [ ] Two textures on the same layout; the blades use the new Twilight silver ramp
- [ ] `leap_back` lands cleanly on the 20 fps grid; `run` passing keys at 0.10 and 0.35
- [ ] All A, then B animations; files named and placed as in §4; concepts saved; art guide §8 checklist ticked

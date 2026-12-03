# Spec: Dwarven Automaton (T4 mob, 2 variants)

> Asset #44. The dwarves' clockwork guards, still patrolling the Emberforge Highlands centuries after their makers left. **Not evil**: they just follow their last order ("let no one in"). Stocky bronze machines with a furnace belly and a little glowing eye. A good model for **mechanical** animation: stiff, precise, with pistons and gears.
> Read the Art guide first, and use the Emberforge ramps from the Forgefather spec (Spec 42). Glow allowed (T4).

## 1. What it is

- **Tier:** T4. **Where:** the Emberforge Highlands: halls, mines, rail-cart dungeons, the Great Forge.
- **Size in game:** **1.6 blocks** tall (26 px), wide and heavy. Hitbox 1.0 × 1.6. Slow but hits hard.
- **One model, two textures, toggled gear:**

| Variant | Texture | Shown gear bones | Role |
|---|---|---|---|
| **Warden** | `automaton_warden.png` + `_glow.png` | `hammer_arm`, `shield_arm` | Melee: blocks with its shield arm, then hammers |
| **Bolter** | `automaton_bolter.png` + `_glow.png` | `bolt_arm`, `hopper` | Ranged: fires bronze bolts from a crossbow arm, reloads from a hopper on its back |

## 2. Design

**Silhouette words:** squat, round-bellied, bronze, a walking kettle with arms. From 15 blocks: **a bronze barrel on short legs with one glowing eye and a chimney pipe**.

| Part | Look |
|---|---|
| Body | A **round-bellied barrel** of dwarven bronze plates with a **furnace door** in the belly (a small grille glowing orange). |
| Head | Small, sunk into the shoulders: a **bronze dome** with **one round eye** (a lens, glowing ember) and a **beard** of bronze plates (they made the machines in their own image). |
| Back | A short **chimney pipe** puffing steam; the Bolter has a **hopper** of bolts instead. |
| Arms | Pistons and gears at the elbows. **Warden:** right arm ends in a **hammer** (the hand is the hammer head), left arm a **round shield plate**. **Bolter:** right arm a **crossbow** (a bronze bow across the forearm), left arm a simple three-finger claw. |
| Legs | Short and thick, **no knees** (they waddle on hip joints), round feet with three toes. |

Colours: dwarven bronze (body), basalt (joints, dark parts), ember (glow), squire steel ramps 2–4 (the iron gears and pistons), a little **verdigris** (Spec 7's old-copper green) in the seams: they're old.

## 3. Concept prompt

> Concept art of a dwarven clockwork guardian robot from a medieval fantasy world, front, side and back views, two versions: a squat round-bellied bronze body like a barrel with a glowing furnace door in the belly, a small domed bronze head sunk into the shoulders with one round glowing orange eye lens and a beard made of bronze plates, a short chimney pipe on the back puffing steam, iron pistons and gears at the elbows, short thick legs with round three-toed feet. Version one has a hammer for a right hand and a round shield plate for a left arm; version two has a crossbow built along its right forearm, a three-fingered claw for a left hand and a hopper of bolts on its back. Old green tarnish in the seams. Charming and sturdy medieval craft (not steampunk), bright storybook fantasy colours, blocky shapes that could be made from cubes, plain light background. No guns, no modern machines, no horns, no dragons, no text.

Save picks in `art/concepts/dwarven_automaton/`.

## 4. Files to make

| File | Folder |
|---|---|
| `dwarven_automaton.bbmodel` | `art/blockbench/` |
| `dwarven_automaton.geo.json` | `assets/geo/` |
| `dwarven_automaton.animation.json` | `assets/animations/` |
| `automaton_warden.png`, `automaton_warden_glow.png`, `automaton_bolter.png`, `automaton_bolter_glow.png` (64×64, same layout) | `assets/textures/entity/` |

## 5. Model

### 5.1 Bone hierarchy

```
root                       pivot 0, 0, 0
├── right_leg              pivot R3, 8, 0
├── left_leg               pivot L3, 8, 0
└── body                   pivot 0, 8, 0
    ├── furnace_door       pivot R3, 12, -6     (hinged; opens in `vent`)
    ├── chimney            pivot 0, 22, 4       (Warden)
    ├── hopper             pivot 0, 22, 4       (Bolter)
    ├── head               pivot 0, 22, -1      (the code turns this)
    ├── right_arm          pivot R7, 20, 0
    │   └── right_forearm  pivot R8, 14, 0      (elbow piston)
    │       ├── hammer_arm                      (Warden)
    │       └── bolt_arm                        (Bolter)
    └── left_arm           pivot L7, 20, 0
        └── left_forearm   pivot L8, 14, 0
            ├── shield_arm                      (Warden)
            └── claw                            (Bolter; always shown on the Bolter's texture, hidden on the Warden)
```

### 5.2 Cubes

| Bone | Cube | Size (W×H×D) | From → To | Inflate | Notes |
|---|---|---|---|---|---|
| legs | leg | 4×6×4 | R1..R5 / L1..L5, 2..8, −2..2 | 0 | Mirror UV |
| legs | foot | 5×2×6 | R0.5..R5.5 / L0.5..L5.5, 0..2, −4..2 | 0 | Three toes painted |
| body | belly | 12×14×11 | −6..6, 8..22, −5.5..5.5 | 0.5 | The barrel |
| body | collar | 10×2×9 | −5..5, 22..24, −4.5..4.5 | 0 | |
| furnace_door | door | 6×5×1 | −3..3, 10..15, −6.5..−5.5 | 0 | The grille |
| head | dome | 6×5×6 | −3..3, 22..27, −4..2 | 0 | Sunk into the collar |
| head | eye | 2×2×1 | −1..1, 24..26, −4.5..−3.5 | 0 | The lens |
| head | beard | 6×4×1 | −3..3, 19..23, −5.5..−4.5 | 0 | Bronze plates |
| chimney | pipe | 2×6×2 | −1..1, 22..28, 3..5 | 0 | |
| hopper | hopper | 6×5×4 | −3..3, 22..27, 2..6 | 0 | Bolt ends sticking out the top (paint) |
| arms | upper | 3×6×3 | R6..R9 / L6..L9, 14..20, −1.5..1.5 | 0 | Iron, gears painted on the sides |
| forearms | forearm | 4×6×4 | R6..R10 / L6..L10, 8..14, −2..2 | 0 | Bronze, a piston line painted |
| hammer_arm | hammer | 6×4×6 | R5..R11, 4..8, −3..3 | 0 | The hand is the hammer head |
| shield_arm | shield | 9×9×1 | L4..L13, 6..15, −4..−3 | 0 | Round shield plate (paint the corners transparent), in front of the arm facing forward |
| bolt_arm | stock | 2×2×8 | R7..R9, 8..10, −8..0 | 0 | Points forward |
| bolt_arm | bow | 10×1×1 | R3..R13, 9..10, −8..−7 | 0 | |
| claw | claw | 3×3×3 | L6.5..L9.5, 5..8, −1.5..1.5 | 0 | Three fingers painted |

About **22 cubes** (budget 60).

**Rest pose:** standing, arms slightly forward (bent 20° at the elbow), the shield facing forward (upright rule from the Pack 3 fix list), the crossbow pointing forward.

## 6. Textures (64×64)

| Part | Paint |
|---|---|
| Body | Bronze plates (ramps 2–4) with **rivets**, **verdigris** in the seams (2–3 px patches), a **maker's mark** on the back (a small anvil shape). Belly: the grille glowing orange between bars. |
| Head | Bronze dome, the **lens** ember ramp 3–5 (a ring with a bright centre), the beard plates in rows. |
| Joints | Basalt and iron (squire steel 2–3), **gears** painted as rings with teeth on the arms' side faces. |
| Warden | The hammer bronze, worn bright on the striking face; the shield with a **clan knot** (Spec 42's knot, 5×5). |
| Bolter | The crossbow: bronze bow, iron string; the hopper full of bolt ends (wood dots with bronze tips). |

**Glow** (`_glow.png`): the lens, the furnace grille's gaps and (Warden) the chimney rim, ember ramp 4–5. About 20–30 px.

## 7. Animations

File: `dwarven_automaton.animation.json`. Names start with `animation.dwarven_automaton.`. **Mechanical:** use **linear** easing and short holds; they move in steps, not smoothly. Blockable hits have a glint 0.15 s before.

| Name | Length | Loop | Hit times | Glint | Variant | Priority |
|---|---|---|---|---|---|---|
| `idle` | 2.0 s | Loop | — | — | Both | A |
| `walk` | 1.2 s | Loop | — | — | Both | A |
| `hammer_strike` | 1.2 s | Play once | 0.60 | 0.45 | Warden | A |
| `shield_brace` | 0.4 s, hold | Hold on last frame | — | — | Warden | A |
| `fire_bolt` | 1.4 s | Play once | 0.80 (the bolt leaves) | — | Bolter | A |
| `death` | 2.0 s | Hold on last frame | — | — | Both | A |
| `vent` | 1.6 s | Play once | 0.80 (steam blast around it) | — | Both | B |
| `wake_up` | 2.4 s | Play once | — | — | Both (starts dormant) | B |

Sounds: `crownfall:entity.dwarven_automaton.tick` (clockwork), `.step`, `.hiss`, `.clunk`, `.whir`.

**`idle`** (loop 2.0 s): ticking: the `head` turns in **steps** (15° right at 0.5, back at 1.0, 15° left at 1.5, back at 2.0, each turn over 0.1 s, linear). The chimney puffs (pipe up 0.5 px at 0.0 and 1.0). Sound: tick at 0.0 and 1.0.

**`walk`** (loop 1.2 s): a **waddle**: legs ±20° (no knees), `body` rocking ±8° side to side on each step (over the standing leg), arms swinging ±10° stiff. Sound: step at 0.3 and 0.9.

**`hammer_strike`** (once 1.2 s, hit 0.60, glint 0.45): `right_arm` raised 140° up in two steps (0.15 and 0.30, a piston "clunk" between), holds (glint 0.45), slams down 50° forward at 0.60 (linear, fast), `body` 15° forward. Back by 1.2 in steps.

**`shield_brace`** (0.4 s, hold): `left_arm` 50° forward with the shield counter-rotated upright, `body` 10° forward, legs braced (±10° apart). Hold.

**`fire_bolt`** (once 1.4 s, bolt at 0.80): raises the crossbow (right arm 80° forward) at 0.30; the hopper ticks (a 0.5-px jolt) at 0.50 (loading); aims (holds still) 0.50–0.80; fires at 0.80 (a 5° recoil back over 0.05 s). Back by 1.4.

**`vent`** (once 1.6 s, at 0.80): the furnace door opens (`furnace_door` 90° on its hinge) at 0.5, the body crouches 1 px, then a **jolt** at 0.80 (the code blasts steam), door shut at 1.4.

**`wake_up`** (once 2.4 s): it starts **slumped** (`head` 40° down, arms hanging 10° back, `body` 10° forward, `root` down 1 px). At 0.6 the eye lights (no bone: the code turns on the glow). 1.0: the head lifts in two steps. 1.6: the arms lift to the rest pose with a whir. 2.4: rest pose.

**`death`** (hold 2.0 s): it winds down like a clock: everything slows; the head droops in 3 steps (0.4, 0.8, 1.2), the arms drop, then it **topples backwards** onto its bottom (`root` down 3 px, `body` 30° back, legs 40° forward) at 1.6, the furnace door swinging open. The code turns off the glow. Hold.

## 8. Done when

- [ ] Bone names exactly as in §5.1 (the code toggles `hammer_arm`, `shield_arm`, `bolt_arm`, `claw`, `chimney`, `hopper` and uses `head`, `furnace_door`)
- [ ] Reads as a dwarven machine (bronze, beard, clan knot), not modern or steampunk; no guns
- [ ] Mechanical movement (stepped, linear); the shield upright
- [ ] All A, then B animations; files named and placed as in §4; concepts saved; art guide §8 checklist ticked

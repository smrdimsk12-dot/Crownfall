# Fixes from the Pack 2 review (do these first)

> Great work on Pack 2: the Fallen Paladin, the deer, the trinkets and the first weapon icons are in the repo. These five fixes are small. Do them before starting the new assets, and deliver them together as one folder or .zip called `pack3_fixes`.

| # | Asset | What's wrong | Fix | Files to re-export |
|---|---|---|---|---|
| 1 | Fallen Paladin: **shield size** | The kite shield is too small (2×14×8). The 7-px sun barely fits on its 8-px face, and it doesn't read as a big knightly shield from a distance | Make it **12 × 19 px** with a **6 × 4** point, a 1-px rim and a 4×4 brass boss (table below). Repaint the sun bigger | `.bbmodel`, `.geo.json`, both textures |
| 2 | Fallen Paladin: **how he holds it** | The shield sits on the outside of the forearm facing sideways, and the animations twist it at odd angles to make it face the player (e.g. 101°, 20°, 67° in `guard`). That was a mistake in our spec, not yours | Move it **in front of the left hand, facing forward**, held by the grip. Then follow the **upright rule**: in every pose the shield stays within 15° of upright and faces forward. When the arm swings forward, rotate the shield back by the same angle. New pose table below | `.bbmodel`, `.geo.json`, `.animation.json` |
| 3 | Forest deer: **graze** | `neck` at 140° turns the head upside down under the chest | `neck` **90–100°** forward-down, `head` 25° further down, `body` tipped 8° nose-down, front legs spread (12° forward and 8° back). It's fine if the snout stops 1–3 px above the ground: the grass hides it. From the side, the head must be **right side up** | `.bbmodel`, `.animation.json` |
| 4 | Squire's Spurs icon | Too busy: at real size it reads as a grey scribble | Simplify to **one spur, seen from the side**: U-shaped heel band, short neck, a 5×5 star rowel with a brass centre, one short strap. Layout below | `squires_spurs.png` |
| 5 | Longsword: **icon grip** and **held model angle** | (a) The icon's grip is 1 px; (b) the 3D longsword and spear point down in third person because our spec gave you the flat-icon display numbers | (a) Grip **3 px long**, pommel at **(1,14)**, as in Spec 4. (b) Use the new Display numbers below for **both** the longsword and the spear | `squires_steel_longsword.png`, both `_held.json` files |

## Fix 1 and 2: the new shield

### Bone and cubes

The `shield` bone stays a child of `left_hand`, with a new pivot at the grip:

```
└── left_hand        pivot L9, 15, 0
    └── shield       pivot L10, 18, -5    (the grip behind the shield)
```

| Cube | Size (W×H×D) | From → To | Inflate | Notes |
|---|---|---|---|---|
| board | 12×19×2 | L4..L16, 10..29, −7..−5 | 0 | Outer face is the **−Z face** (it faces forward). Covers him from the knee to the chest in the rest pose |
| point | 6×4×2 | L7..L13, 6..10, −7..−5 | 0 | The kite's pointed bottom: paint a V, outer corners transparent |
| rim_top | 12×1×2 | L4..L16, 29..30, −7..−5 | 0.25 | Steel rim |
| boss | 4×4×1 | L8..L12, 18..22, −8..−7 | 0 | Brass centre of the sun |

**Paint:** heraldic blue field, a **big brass sun** centred on the boss (a 7×7 disc with 1-px rays, 11×11 in all), a 1-px Knightsteel rim all round. Cursed texture: the right half of the sun is tarnish ramps 1–3. Inside face: wood (leather ramps 3–4) with two leather straps.

### The upright rule and the poses

- When `left_arm` rotates **forward** by some angle, rotate `shield` **back** by about the same angle on X. Example: `left_arm` 50° forward → `shield` 50° back, so it's upright again.
- Let the shield follow the arm's **inward or outward** turn so it angles across his body.
- It never goes through his body, legs or the sword. Check from the top view.

| Animation and moment | `left_arm` | `shield` | Notes |
|---|---|---|---|
| `idle`, `walk` | 25° forward, 15° in | 25° back | Across the front of his body |
| `guard` | 50° forward, 25° in | 50° back, up 4 px | Rim at the eye slit; only the crest and the slit show over it |
| `guard_bash` wind-up (0.20) | 30° forward, 35° in | 30° back | Pulled in to the chest |
| `guard_bash` hit (0.45) | 85° forward | 60° back | Punched out, face tipped 25° up |
| `cast_beams` (0.40–1.30) | 20° forward, 20° out | 20° back, down 6 px | Point resting on the ground (y = 0) |
| `death`, `phase_transition` (kneeling) | 0° | 0° | Hangs at his side, point on the ground |
| every other pose | as in Spec 8 | about minus the arm's forward angle | Upright, facing forward |

Remove the old compound shield rotations (like 101°, 20°, 67°) and the extra shield position offsets. With the shield in front of the hand they're not needed.

## Fix 3: deer graze, the new first keyframe

| Time | Pose |
|---|---|
| 0.0 | `neck` 95° forward-down (90–100°, never more), `head` 25° further down relative to the neck (face toward the grass, eyes above the snout), `body` tipped 8° nose-down, `front_right_leg` 12° forward, `front_left_leg` 8° back. Snout bottom at y 0 to 3. |

The chew, bite and step keys at 0.6–2.4 s stay as they are; just keep them relative to this new head-down pose. Loop closes at 3.0 with the same pose as 0.0.

## Fix 4: the simpler spurs

Size 12×9, from (2,4) to (13,12):

1. **Heel band:** a U shape, 2 px thick, opening to the left, from (2,4) round to (2,11). Squire steel, ramp 4 on top, ramp 2 underneath, ramp-1 outline.
2. **Neck:** 3 px long, 1–2 px thick, sticking out to the right from the middle of the U.
3. **Rowel:** a 5×5 star wheel at the end of the neck: 4 steel spokes and a **brass centre pixel** (the only brass, the family mark).
4. **Strap:** one leather strap, 2 px wide and 3 px long, hanging from the bottom end of the band.

That's all. If a pixel doesn't help the shape at 1× size, remove it.

## Fix 5: longsword and spear display numbers

Our first numbers were vanilla's "handheld" values, which are made for a flat icon whose blade runs diagonally. Your models stand upright, so the blade tipped down and backwards. These are the same values turned by the 45° difference:

| Slot | Rotation | Translation | Scale |
|---|---|---|---|
| thirdperson_righthand | 0, −90, 10 | 0, 4, 0.5 | 0.85 |
| thirdperson_lefthand | 0, 90, −10 | 0, 4, 0.5 | 0.85 |
| firstperson_righthand | 0, −90, −20 | 1.13, 3.2, 1.13 | 0.68 |
| firstperson_lefthand | 0, 90, 20 | 1.13, 3.2, 1.13 | 0.68 |
| ground | 0, 0, 0 | 0, 2, 0 | 0.5 |
| fixed (item frame) | 0, 0, −45 | 0, 0, 0 | 0.5 |

**Check:** in third person the tip must point **forward and up**, about where a vanilla iron sword points. If it points backwards, flip the sign of the Z rotation on that slot. Left-hand slots are always the right-hand values with Y and Z flipped. Then nudge translation (usually less than 3 px) so the grip point sits in the fist. Include third-person and first-person screenshots.

## Done when

- [ ] The Paladin's shield is 12×19 with the point, rim and boss, faces forward, and is upright in every pose; the big sun reads from 20 blocks
- [ ] The deer grazes with its head right side up and its neck at 90–100°
- [ ] The spurs icon is one simple spur and reads at real size
- [ ] The longsword icon has a 3-px grip with the pommel at (1,14)
- [ ] The longsword and spear point forward and up in third person (screenshots included)

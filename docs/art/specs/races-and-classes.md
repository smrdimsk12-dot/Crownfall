# Spec: Races and classes (icons, class weapons, class tabards)

> Asset #96. Everything the **race and class choice** and the **class quest lines** need: 10 race icons, 10 class icons, 10 class weapons (flat icons) and 10 **class tabards** (a cloth layer worn over any armor, so the class shows at every tier). Pixel art only, no models.
> Read the Art guide first, and the design bible's races and classes (§5, summarised below). Open the armor layer 1 UV guide at the end of this pack for the tabards.

## 1. Race icons (10)

16×16, `assets/textures/gui/origins/race_<id>.png`. A **face in a round frame** (12×12 circle, a 1-px frame-wood rim), the head and shoulders only, facing a little right, so all ten read as a set on the choice screen. Use the Skin A/B/C ramps across the set, so the races don't all look alike.

| ID | Race | Face shows |
|---|---|---|
| `human` | Human | Short brown hair, a plain tunic collar, a friendly face |
| `wood_elf` | Wood Elf | Long pointed ears, elf skin, a leaf in the hair |
| `dwarf` | Dwarf | A big **braided beard** (auburn), a bronze ring in it |
| `half_orc` | Half-Orc | Green-grey skin (goblin skin 3–4, darker than a goblin), two small lower tusks, a top-knot |
| `halfling` | Halfling | Round cheeks, curly hair, a small face (smaller head in the frame) |
| `merfolk` | Merfolk | Tide-blue skin tint, small fin ears, a shell at the collar |
| `sun_touched` | Sun-touched | Warm skin, **golden eyes**, a thin gold mark on the forehead (no halo) |
| `stoneborn` | Stoneborn | Skin of **grey stone** (deep stone 3–5) with a crack, small crystal pixels |
| `fae_kin` | Fae-kin | Pale skin, big eyes, lilac hair (end violet 4–5), 3 sparkle pixels |
| `beastkin` | Beastkin | A furry face with **animal ears** on top (fur ramp), a wide nose |

## 2. Class icons (10)

16×16, `assets/textures/gui/origins/class_<id>.png`. The **same round frame**, inside it the class's **symbol** on a coloured field. The field colour is also the class colour for its tabard (§4).

| ID | Class | Symbol | Field |
|---|---|---|---|
| `knight` | Knight | A **kite shield** | Heraldic blue |
| `paladin` | Paladin | A **sun** over a hammer | Sunforged gold 3 |
| `ranger` | Ranger | A **bow and arrow** | Hood green |
| `berserker` | Berserker | Two **crossed axes** | Bandit red |
| `rogue` | Rogue | A **dagger** and a mask | Rogue cloth |
| `battlemage` | Battlemage | A **staff crossed with a sword** | End violet 3 |
| `cleric` | Cleric | An **open book** with a light pixel | Holy stone 4 |
| `warden` | Warden | A **tower shield** with a wall pattern | Deep stone 3 |
| `lancer` | Lancer | A **lance** with a pennant, a horseshoe | Brass 3 |
| `spellblade` | Spellblade | A **sword with a glowing rune line** along the blade | Glowcap 3 |

## 3. Class weapons (10)

16×16 flat icons in `assets/textures/item/`, the usual diagonal from bottom-left. Each is a **plain, good weapon** in the class colour (the class quest gives it at T2; the code scales its stats with tier). No tier look rule: they're the class's own.

| Item ID | Class | Weapon |
|---|---|---|
| `knights_oath_blade` | Knight | An arming sword, a blue grip, a small shield-shaped pommel |
| `dawn_maul` | Paladin | A short two-hand maul, the head stamped with a sun |
| `wayfinder_bow` | Ranger | A recurve bow, green-wrapped grip, a feather on one tip |
| `bloodless_axe` | Berserker | A broad bearded axe, a red-wrapped haft (name is a joke: it's always clean) |
| `quiet_knife` | Rogue | A slim curved dagger, a dark grip, a single glint |
| `arcane_edge` | Battlemage | A staff with a short blade on top, a violet crystal at the joint |
| `lantern_mace` | Cleric | A mace whose head is a little **lantern** (candle flame inside) |
| `bulwark_hammer` | Warden | A heavy square hammer, stone-grey, iron bands |
| `pennant_lance` | Lancer | A long lance with a brass hand-guard and a brass pennant |
| `runed_saber` | Spellblade | A curved sword with a **glowcap rune line** down the blade |

## 4. Class tabards (10)

Each class wears a **tabard** (a cloth layer over any armor, through a Curios slot). One 64×32 texture per class, `assets/textures/models/armor/tabard_<class>.png`, using **only the body area of armor layer 1** (x 16–39, y 16–31, the UV guide's body part); everything else transparent.

- **Front** (x 20–27, y 20–31): the cloth in the class colour (§2 field, ramps 2–4), the class **symbol** (6×6) in the middle on y 22–27, a 1-px trim on the edges (linen 4 or brass 4), a **ragged bottom** on y 31 (every other pixel cut away).
- **Back** (x 32–39, y 20–31): plain cloth with the trim.
- **Sides and top:** a 1-px cloth strap on the shoulders (top), the sides transparent (armor shows through).

Because it sits over armor, the tabard is drawn a little **outside** the body (the code inflates it): keep it simple and flat.

## 5. Concept prompt

> Character icon sheet on a plain light background: ten small round portrait icons of fantasy races (a human, a wood elf, a bearded dwarf, a green-grey half-orc with small tusks, a curly-haired halfling, a blue-skinned merfolk with fin ears, a golden-eyed sun-touched human, a grey stone person with a crack, a lilac-haired fae with big eyes, a furry beast-person with animal ears); ten round class emblems (a blue kite shield, a gold sun over a hammer, a green bow, red crossed axes, a dagger and mask, a violet staff and sword, an open book with light, a grey tower shield, a lance with a pennant, a sword with a glowing teal line); ten matching weapons; ten simple cloth tabards with the same emblems. Bright storybook fantasy style, pixel-art friendly. No skulls, no dragons, no halos, no text.

Save picks in `art/concepts/races_and_classes/`.

## 6. Files to make

| Files | Size | Folder |
|---|---|---|
| 10 race icons, 10 class icons | 16×16 | `assets/textures/gui/origins/` |
| 10 class weapons | 16×16 | `assets/textures/item/` |
| 10 tabards | 64×32 | `assets/textures/models/armor/` |
| Review sheet `races_classes_sheet.png` (×8), and one screenshot of a tabard worn over T1, T4 and T8 armor | | `art/concepts/races_and_classes/` |

## 7. Done when

- [ ] All 20 icons share one round frame and read at 1× on the choice screen
- [ ] Each class's icon, weapon and tabard use the same colour and symbol
- [ ] The tabards sit over every tier's armor without hiding its look (screenshot)
- [ ] Every colour from the ramps; no half-transparent pixels; files named as in §6; art guide §8 checklist ticked

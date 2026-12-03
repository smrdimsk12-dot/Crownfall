# Spec: Oath shrines (six small trial builds) and five shrine textures

> Asset #62. For the **builders**, plus a small texture job for the **designer**. The six **Oaths** (design bible §5.3) are sworn at shrines scattered through the world: one shrine per Oath, each with a short **trial** the player must pass first. Six small builds and five new textures for the shrine block.
> Read the Art guide §1–2, and the Cathedral props spec (Spec 14 §5.1, the Sun shrine). Markers and saving as in the earlier builds.

## 1. What it is

| Oath | Perk (draft) | Where the shrine stands | The trial |
|---|---|---|---|
| **Sun** | Holy, healing | Plains and meadows, on a hilltop | **Hold the light:** keep the shrine's flame lit through one night while undead come |
| **Tide** | Water, mobility | Beaches and warm oceans, half underwater | **The swim:** swim through 6 rings of sea-glass under the water before your breath runs out |
| **Iron** | Defence | Stony peaks and mountain passes | **Stand your ground:** stay inside a circle for 60 seconds while armored skeletons shoot and charge |
| **Wild** | Nature, regen | Old-growth forests and the Verdant Reach edge | **The climb:** climb from the roots to the top of a giant tree without touching the ground |
| **Ember** | Fire, damage | Badlands, by surface lava lakes | **The walk:** cross a lava pool on stepping stones that sink one by one |
| **Grave** | Lifesteal, less healing | Dark forests and old graveyards | **Face yourself:** beat your own shade (a dark copy of the player) in a small crypt |

Each shrine is **one small piece**: a shrine platform with the shrine block, and the trial area right next to it. They're **quiet, sacred places**: old, simple, a bit lonely, but cared for: there's always a fresh offering at the foot of the shrine (flowers, a candle, a coin).

- **Tier:** any (the player finds them from T1 onward; the code limits the Oaths by level).
- **No hostile mobs** in the save: trial mobs come from markers when the trial starts.

## 2. The pieces

| Shrine | Structure name | Size (W×D×H) | Ground below |
|---|---|---|---|
| Sun | `crownfall:oath_shrine/sun` | 17 × 17 × 10 | 3 layers |
| Tide | `crownfall:oath_shrine/tide` | 21 × 21 × 14 | The whole lagoon (see below) |
| Iron | `crownfall:oath_shrine/iron` | 17 × 17 × 10 | 3 layers |
| Wild | `crownfall:oath_shrine/wild` | 15 × 15 × 34 | 3 layers |
| Ember | `crownfall:oath_shrine/ember` | 19 × 15 × 8 | 3 layers |
| Grave | `crownfall:oath_shrine/grave` | 15 × 19 × 12 | 6 layers (the crypt goes down) |

**No connections**: each is a single piece. Put one **magenta glazed terracotta** at the piece's centre on the ground level (the coder uses it to sit the piece on the terrain), as in the Mire Witch Huts.

## 3. Shared parts and markers

**The shrine block:** a **lodestone** stand-in with a **magenta wool** block behind it to show which way its back faces (the code removes the wool and puts the real shrine block, Spec 14's model, with this Oath's texture). Every shrine stands on a **3-step platform** (the step in front is where the player kneels), facing the way the player arrives.

**The offering:** at the shrine's foot, one small offering that fits the Oath (listed per shrine).

| Marker | How | Meaning |
|---|---|---|
| Shrine | Lodestone + magenta wool behind | The Oath shrine |
| Trial start | Data mode `trial:start` | Where the player stands when the trial begins |
| Trial goal | Data mode `trial:goal` | The end point (Wild, Ember) |
| Ring | Data mode `trial:ring` | One of the Tide rings (6, numbered: `trial:ring_1` to `trial:ring_6`) |
| Sinking stone | Data mode `trial:sink` | Under each Ember stepping stone |
| Circle | Data mode `trial:circle` | The centre of the Iron circle |
| Trial mob spawn | Data mode | `spawn:trial_undead` (Sun), `spawn:trial_skeleton` (Iron), `spawn:oath_shade` (Grave) |
| Flame | Data mode `trial:flame` | The Sun shrine's brazier |

**Light rule:** light **10 or more** on every walkable block, except the Grave crypt (**7 or more**: dim on purpose; the trial mob comes from a marker, so no natural spawns can sneak in, but check).

**Not allowed:** skulls, spawners, soul fire or soul lanterns (also not in the Grave shrine: use normal candles and lanterns), red banners, gold blocks, dragon shapes.

## 4. Shrine by shrine

### 4.1 Sun shrine (17 × 17 × 10)

- A round **hilltop terrace** of **smooth quartz** and **white concrete**, 13 across, with a low wall (quartz slabs) and 8 short **pillars** (quartz pillar, 3 tall) round the edge with a **lantern** on each.
- The shrine on the north side, facing south, with an **unlit brazier** in front of it (a **campfire**, unlit, on a quartz block: `trial:flame`; the code lights it).
- **Offering:** **dandelions** in two flower pots, and a **white candle**.
- **Trial:** the player defends the brazier for one night. `trial:start` in front of the brazier; `spawn:trial_undead` × 4 on the edge of the terrace (N, E, S, W, just inside the wall).
- A **blue sun banner** on the shrine's back wall.

### 4.2 Tide shrine (21 × 21 × 14)

- A **little lagoon** ringed by sand and sea-grass, with the shrine on a **stone islet** in the middle (prismarine bricks and Spec 55's **drowned marble** stand-in: **diorite**, as in the Sunken Kingdom builds).
- Under the islet the lagoon is **8 deep** (dig it), and the trial ring course spirals down and back up: **6 rings**, each a **3 × 3 ring of sea lanterns and prismarine** (open in the middle) standing upright in the water, one after the other. The last ring comes up by the shrine.
- Sea-grass, kelp, coral fans and **sea pickles** on the floor (sea pickles give light).
- **Offering:** a **sea pickle** on a dry block beside the shrine, and a **white candle**.
- **Trial:** `trial:start` on the islet's south edge; `trial:ring_1` to `trial:ring_6` in the middle of each ring (in the water, in order).
- Save the water as it is: the piece includes the lagoon, so no structure void inside it; void only on the land corners.

### 4.3 Iron shrine (17 × 17 × 10)

- A **mountain-pass shrine**: a square courtyard of **stone bricks** and **polished andesite**, cut into the rock (the back half built into a cliff of stone and andesite).
- The shrine in a deep niche in the cliff face, flanked by two **iron statues**: a knight shape built of **iron blocks** and **chains** (a 1 × 3 body, chain arms, an **iron trapdoor** shield): simple, no armor stands.
- **The circle** in the middle: a ring of **chiseled stone bricks** 5 across, flat inside.
- **Offering:** a **chain** hanging over the shrine and a **lantern** at its foot.
- **Trial:** `trial:circle` in the middle of the ring; `trial:start` the same spot. `spawn:trial_skeleton` × 3 on ledges round the courtyard (2 blocks up the cliff, east, west, north).
- **Fight rule:** the courtyard floor is flat (full blocks): the player needs to see the shots coming.

### 4.4 Wild shrine (15 × 15 × 34)

- A **giant old tree** (a trunk 3 × 3 of **oak logs**, a crown of **oak leaves** and **azalea leaves** 13 across at the top), the shrine **at its top** on a platform of **moss blocks** and roots in the branches.
- At the foot: roots (rooted dirt, **hanging roots**), moss and ferns, a little pool, and `trial:start` on a root by the trunk.
- **The climb:** a route up the tree using branches (logs sideways), **vines**, **big dripleaf** steps, a **scaffold of roots** (mangrove roots), and two short **jumps** between branches. **Never more than 2 blocks** between holds (a beginner can do it). **No ladders.** If the player falls, they land in the leaves below or the pool, not on stone.
- **Offering:** a **flowering azalea** in a pot and a **sweet berry bush**.
- **Trial:** `trial:goal` on the platform in front of the shrine.
- Glow berries (cave vines) hanging from the branches for light.

### 4.5 Ember shrine (19 × 15 × 8)

- A shrine of **basalt**, **polished blackstone** and **Spec 43's dwarven bronze stand-in** (**cut copper**, as in the Great Forge), at the east end of a **lava pool 11 long and 5 wide**.
- **The walk:** 7 **stepping stones** across the lava, 1 block each, 1 block apart (**polished basalt**); under each stone, in the lava, a `trial:sink` marker (the code sinks them one by one behind the player).
- `trial:start` at the west end of the pool, `trial:goal` on the shrine's platform.
- **Safety:** the lava is only **1 deep**, over **basalt**, with a ledge of basalt along both long sides 1 block below the stones' level, so a player who falls can climb out (it hurts, but it's not certain death).
- **Offering:** a **lit candle** (orange) on the step, and a **campfire** (lit) on each side of the shrine.

### 4.6 Grave shrine (15 × 19 × 12)

- Above ground: a small, overgrown **graveyard** behind a low **mossy cobblestone** wall: 6 graves (a **mossy stone brick wall** block as the headstone, a **coarse dirt** mound, flowers), **dead bushes**, a **spruce** gate, a crooked iron **lantern** post. Calm and sad, **not** scary.
- In the middle a **stair** going down (stone bricks, 6 deep) into the **crypt**: a vaulted room 11 × 9 (**deepslate bricks**, **polished deepslate**, a few **cobwebs** in the corners), the shrine at the far end with **white candles** all round it.
- **Offering:** **lily of the valley** in pots, and a **white candle**.
- **Trial:** the player's own shade appears in front of the shrine. `trial:start` at the foot of the stair; `spawn:oath_shade` in the middle of the crypt facing the stair.
- **Fight rule:** the crypt floor is flat (full blocks) and clear, at least 9 × 7.

## 5. The five new shrine textures (for the designer)

Spec 14 made the **Sun** shrine model and its `sun_shrine.png`. The other five Oaths use **the same model** with a new texture each: the plinth and pillar in the Oath's stone, and the **disc** on top painted as the Oath's emblem.

| File (same layout as `sun_shrine.png`) | Stone (plinth, pillar) | The disc's emblem | Cloth runner |
|---|---|---|---|
| `tide_shrine.png` | Drowned marble (Spec 55) | A **sea-glass wave** curling inside a ring (sea-glass ramps, foam ramp 5) | Sea blue (Spec 53) |
| `iron_shrine.png` | Grey stone with Knightsteel ramps 1–3 (dark iron) bands | A **shield** with a round boss, riveted rim (Knightsteel ramps) | Heraldic blue |
| `wild_shrine.png` | Grey stone with moss patches (moss ramp) | A **tree** in a ring, roots and branches touching the rim (carved wood and vine green ramps) | Vine green |
| `ember_shrine.png` | Basalt (Spec 42) | A **flame** inside a bronze ring (dwarven bronze, ember ramps 3–5 for the flame) | Ember ramps 2–3 (deep red-orange) |
| `grave_shrine.png` | Deepslate grey | A **closed eye** with a teardrop, in a pale stone ring (holy stone 2–4, crypt teal 3 for the tear: no glow) | Linen ramps 2–3 (faded) |

Same rules as Spec 14: 1 px = 1 texel, the disc's outer corners transparent, lit from the top-left. **No cursed versions** this time.

## 6. How to build and save

1. Creative superflat world, `/gamerule doDaylightCycle false`, `doMobSpawning false`, `doWeatherCycle false`, `/time set noon`.
2. `/give @s structure_block` and `/give @s structure_void`.
3. Build each shrine on its own; dig the ground layers first.
4. Air above the platforms and trial areas, **structure void** in the corners outside each build so the land around stays.
5. Markers as in §3.
6. Save each in **Save** mode, name from §2, **Include entities: OFF**.
7. Files appear in `.minecraft/saves/<world>/generated/crownfall/structures/oath_shrine/`.
8. **Screenshots:** each shrine from the way the player arrives, and from above; the Wild climb route from below; the Tide rings from underwater.

## 7. Files to deliver

| File | Folder |
|---|---|
| `sun.nbt`, `tide.nbt`, `iron.nbt`, `wild.nbt`, `ember.nbt`, `grave.nbt` | `custom-mod/src/main/resources/data/crownfall/structures/oath_shrine/` |
| `tide_shrine.png`, `iron_shrine.png`, `wild_shrine.png`, `ember_shrine.png`, `grave_shrine.png` | `assets/textures/block/` |
| The screenshots | `art/review/` |

## 8. Done when

- [ ] Six shrines, each clearly **its Oath** at a glance (white sun, sea, iron, tree, fire, grave), quiet and cared for, with an offering
- [ ] Every trial can be done by a beginner: the Wild climb never needs more than a 2-block jump, the Ember walk has a way out, the Tide rings fit in one breath with the trial's bonus (about 30 blocks of swimming in all)
- [ ] Light as in §3; nothing on the not-allowed list
- [ ] 6 files and 5 textures named as in §7

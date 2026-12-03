# Spec: The Drowned Throne (T5 boss arena, build plans)

> Asset #51. For the **builders**: the Drowned King's arena, on his **sunken flagship** in the middle of the drowned capital, under a great **air-pocket dome** of sea-glass. **Three pieces**: the Avenue of Bells (the underwater approach), the Drowned Throne (the arena) and the Little Cabin (the quiet room after the fight). The first build that's **under the sea**.
> Read the Art guide §1–2 and the Drowned King spec's "What it is" (Spec 50). Markers and saving as in the earlier builds. Until the Sunken Kingdom blocks (Spec 55) exist, use the **stand-ins** in §3.

## 1. What it is

Port Halcyon was the kingdom's great harbour city, white marble and bright flags. Corwen drowned it. Now it lies under a **bright, shallow, turquoise sea**: sunlight in long beams, coral growing over the houses, fish in the streets. In the middle of the old harbour, his flagship **the Halcyon** sits upright on the sea floor under a dome of sea-glass he raised to keep a pocket of air: **the deck is dry**, waiting for a guest.

**The story in the build:** it was a **happy** city (colourful flags, painted boats, flower boxes). The sea took it **gently**: everything is still there, just underwater and grown over with coral. It's beautiful, not a horror. The flagship is **decorated for a visitor**: bunting strung from the masts, a small chair beside the big throne, a table set for two. Nobody ever came.

- **Tier:** T5. **Where:** the centre of the Sunken Kingdom (the coder places it).
- **Built from 3 pieces.**

## 2. Site plan

```
                     N
            ┌─────────────────┐
            │ D  THE LITTLE   │   11 × 9 (inside the ship's stern cabin; opens after the fight)
            │    CABIN        │
            └────────┬────────┘
     ┌───────────────┴───────────────┐
     │   C  THE DROWNED THRONE       │   47 × 47 × 40 (the dome, the ship, the arena)
     │   the flagship's deck under   │
     │   an air dome                 │
     └───────────────┬───────────────┘
                     │ a water gate 5 wide (the air pocket starts here)
            ┌────────┴────────┐
            │ B  AVENUE OF    │   15 × 39 (underwater street)
            │    BELLS        │
            └────────┬────────┘
                     S
```

| Piece | Structure name | Size (W×D×H) | Connection points |
|---|---|---|---|
| B Avenue of Bells | `crownfall:drowned_throne/avenue` | 15 × 39 × 18 | South (the sea floor), north (the dome gate) |
| C The Drowned Throne | `crownfall:drowned_throne/throne` | 47 × 47 × 40 | South (the avenue), north (the cabin) |
| D The Little Cabin | `crownfall:drowned_throne/cabin` | 11 × 9 × 7 | South (the ship's stern door) |

Built **on the sea floor**, 3 layers of foundation (sand and gravel).

## 3. Block palette

| Use | Blocks (stand-ins until Spec 55 exists) |
|---|---|
| **Drowned marble** (the city) | Stand-in: **diorite** and **polished diorite**, **calcite**; for marble bricks: **quartz bricks** |
| **Coral stone** | Stand-in: **live coral blocks** (all colours: they stay alive underwater), **coral fans** and **coral** plants |
| **Sea-glass** (the dome, windows) | Stand-in: **light blue stained glass** and **cyan stained glass**, a few **white** panes |
| **The ship** | **Dark oak** (hull), **spruce** (deck planks), **stripped oak** (masts), **white wool** and **light grey wool** (sails, furled), **chains**, **lanterns** |
| **Sea floor** | **Sand**, **gravel**, **clay**, **seagrass**, **tall seagrass**, **kelp**, **sea pickles** (light) |
| **Decoration** | **Banners** (blue with a white crown; light blue with a white ship), **bells**, **flower pots** (with dead bushes underwater, flowers on the dry deck), **barrels**, **candles** (on the dry deck only) |

**Not allowed:** skulls, spawners, soul blocks, gold blocks, magma blocks (they bubble), conduits (they're too strong), prismarine (it's the vanilla ocean monument: keep it out so ours feels different), dragon or sea-serpent shapes, red banners.

**Light rule:** light **11 or more** on every walkable block **inside the dome**. Underwater, light with **sea pickles** (in groups of 4) and **pearlescent froglights** hidden in the coral (no sea lanterns: they're prismarine).

## 4. Markers

The usual markers, plus:

| Marker | How | Meaning |
|---|---|---|
| **Tide level** | Data-mode structure block named `tide_level` placed **at the height the water will rise to** (4 blocks above the deck), anywhere inside the dome | In phase 2 the code fills the dome with water up to this height |
| **Air pocket** | Everything inside the dome is **air** in your build (the code keeps it dry until phase 2) | |
| Mob spawns | Data mode | `spawn:drowned_king`, `spawn:tide_wraith`, `spawn:coral_knight`, `spawn:lantern_fish` |

## 5. Piece by piece

### B. The Avenue of Bells (15 × 39 × 18)

- An **underwater street** of the old city: marble house fronts on both sides (2–3 storeys, flat roofs, arched windows, flower boxes with dead bushes, coral growing out of the windows), the street paved in marble with sand drifted over it.
- **Bell posts:** every 8 blocks a marble post with a **bell** hanging from it (the city rang them for ships coming home). The bells ring when the player passes (the code).
- **Light beams:** the street is open to the sea above: no roof. Coral and kelp gardens in the side streets.
- At the north end, the **water gate**: a big marble arch 5 wide × 7 tall where the dome begins; through it the player sees the ship.
- **Markers:** connection south and north. `spawn:tide_wraith` × 2 floating over the street, `spawn:coral_knight` × 1 standing guard at the gate, `spawn:lantern_fish` × 3 in the side streets. 2 loot chests (in a house, in a sunken rowing boat).

### C. The Drowned Throne: the arena (47 × 47 × 40)

**Hard rules:**

1. **The dome:** a dome of sea-glass (stand-in glass), **41 across** at its base and **26 high** inside, standing on a marble ring wall 4 high. **Watertight**: no gaps anywhere below the tide level (the code fills it with water to `tide_level` and it must not leak). Above the tide level gaps are fine (it's air either way).
2. **The fight floor is the ship's deck**: the flagship lies in the middle of the dome, its **deck 13 wide** and **31 long** (north to south), **flat** (spruce planks, full blocks: no slabs, stairs, carpets or holes on the deck's fight area), **2 blocks above the dome floor**.
3. The fight area is the **deck from the bow to the mainmast's back**: the **front 25 blocks** of the deck. The stern castle (the raised back part, 6 long) is **outside** the fight area.
4. **Masts:** **one mainmast** (2 × 2, stripped oak) at the back of the fight area and a **foremast** near the bow; **nothing else stands on the fight area** (no barrels, no cannons, no railings across it). Railings only along the deck's **edges**.
5. **Clear height 16+** above the deck everywhere (rigging only above that).
6. **The dome floor around the ship** (the sea floor inside the dome) is the **second fight area** in phase 2: when the water rises, the player can swim off the deck. Keep it **sand and gravel, flat-ish** (1-block bumps at most), no deep holes.
7. **One entrance**: the water gate (south), `arena:door` in it; **a gangplank** from the gate to the deck's bow (3 wide, sloped with slabs is fine: it's not on the fight area).

**The look:**

- **The Halcyon:** a big three-decker built from dark oak (the hull, with painted **light blue** and **white** stripes: use wool or concrete rows), a carved **figurehead** at the bow (a woman holding up a **star**: a few quartz blocks, with a **lantern** as the star), the **furled sails** hanging from the masts' yards (white wool), **bunting**: strings of small banners between the masts (all colours).
- **The stern castle** (outside the fight area): his **throne** on top: a big chair of dark oak and coral (3 wide), and **beside it, a small chair** (one block, oak stairs with a cushion: a carpet on top). A small **table set for two** in front of them (a fence with a pressure plate as the table, two flower pots as cups).
- **Under the dome**, the drowned harbour: the tops of marble houses sticking up out of the sand at the edges, coral gardens, kelp, an old **lighthouse** on the north-east side (8 tall, its top inside the air).
- **Sunbeams:** the dome's top is **clear glass** (white panes) so light pours down onto the deck.

**Markers:** connection south (outside the water gate) and north (the stern cabin door, see D). `arena:door` in the water gate, `arena:center` on the deck at the middle of the fight area. `spawn:drowned_king` on the deck facing **south**, 5 blocks in front of the mainmast. `tide_level` 4 blocks above the deck. `reward_chest` on the stern castle beside the throne.

### D. The Little Cabin (11 × 9 × 7)

The cabin he made ready for Elowen, in the stern of the ship, under the throne. It opens after the fight: put **iron bars** across the cabin door, and the code removes them.

- A **small bright cabin**: oak panelling, a big **stern window** of sea-glass looking out at the fish and the coral (the best view in the game).
- A **child's hammock** (white wool between two fences), a **toy chest** (a chest: a loot chest, the toys inside are the loot), **toy boats** on a shelf (small boats: use **oak slabs** and **white banners** on fences), a little **writing desk** with a candle.
- On the wall, **drawings** pinned up (item frames with paper for the coder: screenshot where).
- **Completely dry and clean**: the only place the sea never touched.
- **Markers:** connection south (the door). No mobs. The toy chest is a normal loot chest.

## 6. How to build and save (underwater)

1. A creative world with a **flat ocean**: make a superflat world with the preset `minecraft:bedrock,3*minecraft:stone,52*minecraft:sand,8*minecraft:water;minecraft:warm_ocean` (the coder can send you this line ready to paste). Or build in any warm ocean.
2. Build each piece **on the sea floor**. Inside the dome: **air** (clear the water with sponges or WorldEdit `//replace water air` inside the dome). Outside the dome and over the avenue: **water** stays water.
3. Saving: in the structure block, the water inside your box is saved too. **Outside the buildings, use structure void** so the game's own sea stays when it places the piece. Inside the dome: **air** (it clears the sea there).
4. **Check the dome is watertight**: pour a bucket of water on the deck in survival mode, wait, and make sure no water leaks out through the dome or in from outside.
5. Save each piece (**Include entities: OFF**; screenshot the item frames). Files appear in `.minecraft/saves/<world>/generated/crownfall/structures/drowned_throne/`.
6. **Screenshots:** each piece from above and two corners; the ship **from the water gate** (the first view); the cabin's stern window.

## 7. Files to deliver

| File | Folder |
|---|---|
| `avenue.nbt`, `throne.nbt`, `cabin.nbt` | `custom-mod/src/main/resources/data/crownfall/structures/drowned_throne/` |
| A stand-in list (`drowned_throne_standins.txt`) and the screenshots | `art/review/` |

## 8. Done when

- [ ] Dome 41 across, watertight below the tide level; air inside, water outside
- [ ] Deck 13 × 31, flat; the fight area (front 25 blocks) has only the two masts on it; clear height 16+
- [ ] The dome floor flat-ish for the phase 2 swim; `tide_level` placed 4 above the deck
- [ ] The ship decorated for a visitor (bunting, the small chair, the table for two); the cabin dry, bright and sealed with iron bars
- [ ] Light 11+ inside the dome; nothing on the not-allowed list; 3 files named as in §2

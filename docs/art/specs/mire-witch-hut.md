# Spec: Mire Witch Huts (T3 swamp dungeon, build plans)

> Asset #60. For the **builders**: the homes of the Mire Hags (Spec 23) and Bog Trolls (Spec 22) in the swamps. **Three small variants**, each a single piece the game scatters through swamps: a quick, fun build after the big arenas. Creepy-cosy: crooked, overgrown, full of jars and herbs.
> Read the Art guide §1–2 and the Mire Hag spec's "What it is". Markers and saving as in the earlier builds.

## 1. What it is

The Mire Hags were once **herb-women and healers** of the marsh villages. Their huts still show it: drying herbs, jars of remedies, patched quilts, a little garden. But the bog has crept in: green candles, hex bottles, mud on the floor, and a troll asleep under the porch.

**The story in the build:** each hut has **one sign of who she used to be**: a cradle, a stack of letters, a child's drawing on the wall, a healer's sign over the door. The player should feel sad as well as spooked.

- **Tier:** T3. **Where:** swamps and mangrove swamps in the Overworld.
- **Three variants**, one `.nbt` each. All stand on **stilts** over the water or mud.

## 2. The variants

| Variant | Structure name | Size (W×D×H) | What it is |
|---|---|---|---|
| A Stilt hut | `crownfall:mire_witch_hut/stilt_hut` | 13 × 13 × 14 | One hag's home on stilts over the water, with a porch and a herb garden raft |
| B Twin huts | `crownfall:mire_witch_hut/twin_huts` | 21 × 15 × 14 | Two huts joined by a rope bridge, a troll's den under one |
| C Coven ring | `crownfall:mire_witch_hut/coven_ring` | 25 × 25 × 12 | Three tiny huts round a **cauldron clearing** where the hags meet: a small fight area |

Sizes include **4 layers below** the water line for the stilts (dig them into the mud).

## 3. Block palette

| Use | Blocks |
|---|---|
| **Walls** | **Mangrove planks** and **mangrove logs**, **spruce planks** patches, **mud bricks** for the chimney and the lower walls |
| **Roofs** | **Mangrove** and **spruce stairs** in a steep, **sagging** pitch (uneven: one side lower), **moss carpet** and **moss blocks** on the roof, **hanging roots** under the eaves |
| **Stilts** | **Mangrove roots**, **mangrove logs**, **stripped mangrove** |
| **Ground** | **Mud**, **packed mud**, **muddy mangrove roots**, **water**, **lily pads**, **dripleaf** (big and small) |
| **Inside** | **Cauldrons** (with water, and one with "potion": the coder can tint it), **brewing stands**, **barrels**, **composters**, **flower pots** with herbs (ferns, mushrooms, azure bluets, cornflowers), **candles** (green and lime: the hex flame; white ones in the "old life" corner), **bookshelves** (half empty), **lecterns**, **cobwebs** (a few in corners), **hanging lanterns** |
| **Herbs** | **Dried kelp blocks** hung as herb bundles, **hay** for bedding, **spore blossoms** under the roof, **glow berries** (cave vines) hanging |

**Not allowed:** skulls, spawners, soul fire or soul lanterns, red banners, gold blocks, dragon shapes, **pointed witch hats** (armor stands with hats: no).

**Light rule:** light **10 or more** on every walkable block (swamps are dark; it's a T3 creepy place, but never pitch black).

## 4. Markers

| Marker | Meaning |
|---|---|
| Connection | **None**: each hut is a single piece. Instead place **one magenta glazed terracotta** at the piece's **centre on the ground level** (the coder uses it to sink the stilts to the right depth) |
| `spawn:mire_hag` | A hag (inside, or by the cauldron) |
| `spawn:bog_troll` | A troll (asleep under a porch or in the den) |
| `spawn:bog_troll_armored` | Only in C, one, as the coven's guard |
| `arena:center` | Only in C: the middle of the clearing |
| Loot chest | Empty **chests** (or **barrels** marked with a **sign** saying `loot` on the inside wall above them, for the coder) |

## 5. Variant by variant

### A. Stilt hut (13 × 13 × 14)

- A one-room hut, **7 × 7** inside, raised **4 blocks** on mangrove-root stilts over the water.
- A **crooked porch** on the south side (3 deep) with a rocking chair (stairs), a **ladder** down to a small **jetty** and a rowing boat (an oak boat entity: screenshot it, the coder adds it).
- Inside: a hearth with a mud-brick **chimney** (a campfire, **unlit**), a **cauldron**, a **bed** in a nook with a patched quilt (a bed, mixed carpets on the floor), shelves of jars (flower pots, decorated pots), herbs hanging from the beams.
- **Her old life:** a **healer's sign** over the door (a blank **sign** with a **flower pot** of fern on top: the herb-woman's mark), and in the corner a **cradle** (a **composter** with a **white carpet** on top as a little crib) with a rag doll beside it (a **white candle** next to a small flower pot as a tiny figure; the coder may add an item frame there: screenshot the spot).
- Behind the hut: a **herb garden raft** (5 × 5 floating platform of mangrove planks on the water) with flower pots and a scarecrow.
- **Markers:** `spawn:mire_hag` × 1 inside, `spawn:bog_troll` × 1 asleep under the porch (on the mud below). 1 loot chest by the bed.

### B. Twin huts (21 × 15 × 14)

- **Two small huts** (5 × 5 inside each) on stilts, 7 blocks apart, joined by a sagging **rope bridge** (fences, chains and slabs: it dips 1 block in the middle).
- The east hut: a **potion workshop** (brewing stands, cauldrons, a lectern, racks of bottles).
- The west hut: sleeping, a **stack of unsent letters** on a desk (a lectern with a book, and paper: put **white carpets** as papers on the desk), a portrait (a painting: screenshot).
- **Under the west hut**, in the mud between the stilts: a **troll's den**: a **hay** nest, a big chewed **mangrove log** lying on its side, and a stack of stolen **pumpkins**. No bones.
- **Markers:** `spawn:mire_hag` × 2 (one per hut), `spawn:bog_troll` × 1 in the den. 2 loot chests (one per hut).

### C. Coven ring (25 × 25 × 12)

- A **round clearing** 15 across on firm ground (mud and moss block) in the middle of the swamp, ringed by dead mangrove trees and **three tiny huts** (3 × 3 inside each) on short stilts at the edge, facing the middle.
- In the centre, a **big cauldron**: 3 cauldrons in a row with a ring of **mud bricks** round them (2 high), green candles on the bricks, **hanging lanterns** on fence posts.
- **Fight rule:** the clearing's floor is **flat** (full blocks, no carpets or slabs) except the cauldron ring in the middle (5 × 5): the hags circle the cauldron and throw hexes; the player needs room to run.
- **Her old life**, here: on the clearing's edge, a **little grave** with flowers (a mossy stone brick wall block with a flower pot on top, fresh **poppies** round it): someone the coven couldn't save.
- **Markers:** `spawn:mire_hag` × 3 (one at each hut door), `spawn:bog_troll_armored` × 1 by the cauldron, `arena:center` in the cauldron ring. 3 loot chests (one in each tiny hut).

## 6. How to build and save

1. A creative **swamp**: make a superflat world with the swamp biome, or build in a real swamp and clear it.
2. Dig the stilts **4 blocks into the mud**; the water level is the 5th layer up.
3. Save each variant on its own with a structure block, **Include entities: OFF** (boats, paintings, item frames: screenshot them). Use **structure void** around the hut so the swamp's own trees and water stay.
4. Files appear in `.minecraft/saves/<world>/generated/crownfall/structures/mire_witch_hut/`.
5. **Screenshots:** each hut from outside at dusk (the candles in the windows), and inside.

## 7. Files to deliver

| File | Folder |
|---|---|
| `stilt_hut.nbt`, `twin_huts.nbt`, `coven_ring.nbt` | `custom-mod/src/main/resources/data/crownfall/structures/mire_witch_hut/` |
| The screenshots | `art/review/` |

## 8. Done when

- [ ] Three variants on stilts, crooked and overgrown; each with one sign of the healer she used to be
- [ ] The coven ring's clearing is flat with room to run
- [ ] Light 10+ everywhere walkable; nothing on the not-allowed list (no pointed hats, no skulls or bones)
- [ ] 3 files named as in §2

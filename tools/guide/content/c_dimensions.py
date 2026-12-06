from dsl import category, entry

category("dimensions", "Dimensions and Portals", "minecraft:ender_eye",
         "Every realm, what unlocks it and how to build and light each portal.", 5)

entry("dimensions", "overview", "The realms", "minecraft:ender_eye", """
Crownfall has more than a dozen dimensions. Each one is **sealed** until you beat the right story boss. Without it, a portal will not let you through: "The way is sealed. Defeat <boss> first."

- **Gate 2** (Fallen Paladin): Twilight Forest, Verdant Reach, Bumblezone.
- **Gate 3** (Thornmother): Nether, Emberforge Highlands.
- **Gate 4** (Forgefather): Aether, Everbright, Sunken Kingdom.

---

- **Gate 5** (Drowned King): Everdawn, Otherside, Undergarden, Hollow Necropolis, Shattered Sky.
- **Gate 6** (Hollow King or Storm Paladin): the End.
- **Gate 7** (Dragon or Void Sovereign): the Throne Realm.

---

**Mob levels differ per dimension.** Overworld mobs start at level 1 and rise with distance (cap 26). The others start higher: Twilight Forest 20, Nether 32, Aether and Everbright 44, Undergarden, Everdawn and Otherside 56, the End 68. They add 0-5 more at random. See [[combat/scaling|Mob scaling]].

Details for each portal follow in this chapter.
""", sort=0)

entry("dimensions", "crownfall_portals", "Our portals: how to build one", "crownfall:squires_spurs", """
Six of the realms use **Crownfall portals**: Verdant Reach, Emberforge Highlands, Sunken Kingdom, Hollow Necropolis, Shattered Sky and the Throne Gate.

**1. Craft frame blocks.** Put 8 **ring blocks** around 1 **core block** in the crafting grid. You get 2 frames. Each portal has its own recipe: see its entry.

**2. Build the frame** around an empty opening at least 2 wide and 3 tall (up to 21). Corners are not needed: the smallest frame is **10 blocks**.

---

**3. Light it.** Right-click any frame block with the portal's **key item**. The key is **not used up**.

**4. Step in.** You arrive in a small hall in the other realm. The return portal is there too: remember where it is.

---

If it will not light:
- The opening must be empty and closed by frame blocks all round.
- You need the gate (the boss) first.
- Right-click a frame with an empty hand: it tells you which key it wants.

The frame can also be crafted from the realm's own blocks: its stone around a token of it. Both recipes work.
""", sort=1)

entry("dimensions", "verdant", "Verdant Reach", "minecraft:moss_block", """
**Gate:** 2 (Fallen Paladin). **Key:** Knight's Seal.

**Frame recipe:** 8 mossy stone bricks around 1 moss block.

An ancient elven forest kingdom of root-tunnels and canopy ruins. The Thornmother waits at its heart.

Tier: T3.

Return: step through the portal in the arrival hall.
""", sort=2)

entry("dimensions", "emberforge", "Emberforge Highlands", "minecraft:copper_block", """
**Gate:** 3 (Thornmother). **Key:** Shard of Wood.

**Frame recipe:** 8 polished blackstone bricks around 1 copper block.

The dwarves' lost mountain kingdom: basalt cities, rail-cart dungeons and lava. The Forgefather guards the Shard of Fire.

Tier: T4. Bring fire resistance and plenty of water.
""", sort=3)

entry("dimensions", "sunken", "Sunken Kingdom", "minecraft:sea_lantern", """
**Gate:** 4 (Forgefather). **Key:** Shard of Fire.

**Frame recipe:** 8 prismarine bricks around 1 sea lantern.

A drowned capital under the sea. You arrive in a sealed marble hall on the sea floor, so the water stays out. The Drowned King rules the flagship.

Tier: T5. Bring water breathing and a trident or good ranged weapon.
""", sort=4)

entry("dimensions", "necropolis", "Hollow Necropolis", "minecraft:bone_block", """
**Gate:** 5 (Drowned King). **Key:** Shard of Water.

**Frame recipe:** 8 bone blocks around 1 deepslate tiles.

The tomb of every king who swore a false oath. It is deep underground, in the dark. The Hollow King sits in his crypt.

Tier: T6. Bring torches, night vision and flint and steel.
""", sort=5)

entry("dimensions", "shattered_sky", "Shattered Sky", "minecraft:quartz_bricks", """
**Gate:** 5 (Drowned King). **Key:** Shard of Water.

**Frame recipe:** 8 quartz bricks around 1 gold block.

Floating islands and the ruins of an old sky empire. Open air at high altitude: do not fall.

Home to the Storm Paladin, the Gilded Colossus and harpies and storm elementals.

Tier: T5-T6. Bring slow falling and blocks to bridge.
""", sort=6)

entry("dimensions", "throne_gate", "The Throne Gate", "minecraft:end_stone_bricks", """
**Gate:** 7 (Ender Dragon or Void Sovereign). **Key:** Heart of the End.

**Also needed:** you must carry **all five shards** (Wood, Fire, Water, Stone, Sky) when you light it.

**Frame recipe:** 8 end stone bricks around 1 gold block.

---

It leads to the **Throne Realm**, the Hollow Emperor's seat. Open the way with a full party and your best gear.

If you try with a shard missing: "The gate stays dark. It wants the Heart of the End and all five Shards about you."

See [[bosses/hollow_emperor|The Hollow Emperor]].
""", sort=7)

entry("dimensions", "other_portals", "Other realms and portals", "minecraft:obsidian", """
These realms use their own mod's portal. Gates still apply.

**Nether** (gate 3): a normal obsidian portal.

**Twilight Forest** (gate 2): dig a 2x2 pool of still water in dirt or grass. Plant a flower or mushroom on every block around it. Throw a **diamond** into the water.

---

**Aether** (gate 4): build a glowstone frame (4 wide, 5 tall) in the Overworld. Light it with a **water bucket**.

**Undergarden** (gate 5): craft a **Catalyst**, build a Nether-shaped frame of stone bricks, deepslate bricks or Undergarden bricks, and right-click the inside with it.

---

**Everbright and Everdawn** (Blue Skies, gates 4 and 5): frame of **Turquoise Stone Bricks** (Everbright) or **Lunar Stone Bricks** (Everdawn). Light it with a Zeal Lighter from the Gatekeeper.

**Otherside** (gate 5): a reinforced deepslate frame, lit with a **Heart of the Deep** from a Warden. Keep your coordinates.

**Bumblezone** (gate 2): throw an Ender Pearl at a beehive or bee nest.

**The End** (gate 6): the vanilla stronghold portal.

Those mod rituals come from the mods' own docs. If one does not work, search JEI.
""", sort=8)

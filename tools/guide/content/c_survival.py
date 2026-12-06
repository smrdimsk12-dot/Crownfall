from dsl import category, entry

category("survival", "Survival and Kingdom", "minecraft:totem_of_undying",
         "Death, items, travel, storage and building your kingdom.", 8)

entry("survival", "death", "Death and the vessel", "minecraft:totem_of_undying", """
When you die your things are **not lost**. An **Extradimensional Vessel** (from Enigmatic Legacy) appears where you fell and holds your items.

- **Only you can open it.** Other players cannot take your things.
- **Your XP.** The vessel keeps **half** of your experience.
- **Your layout.** When you take your items back, they return to the **same slots**: hotbar, armour, off-hand and Curios.

---

**What to do**
1. Note your coordinates (press F3) when you die.
2. Go back to where you fell. Heal and gear up first if you can.
3. Walk up to the vessel and collect it.

Your Ascend level and points are **not** lost on death.

---

**If you die in a dangerous place** (lava, deep water, void), the vessel may be hard to reach. Take a friend, a bucket and spare gear.

Tip: leave a Waystone near your base so you can return fast: [[survival/travel|Travel and storage]].
""", sort=0)

entry("survival", "pickup", "Item pickup control", "minecraft:hopper", """
With so many mobs and drops, items can flood your bags. Crownfall has a pickup switch.

- Press {k:key.crownfall.pickup_toggle} to **turn auto-pickup on or off**.
- When it is **off**, items only top up stacks you already carry. Everything else stays on the ground.
- Hold {k:key.crownfall.pickup_manual} to pick up anything you look at, whatever the switch says.

---

Backpacks are **not** topped up while auto-pickup is off.

Use this in a loot room: switch off, pick only the best by hand.
""", sort=1)

entry("survival", "travel", "Travel and storage", "minecraft:lodestone", """
**Waystones.** Right-click a waystone to attune to it. Open any attuned waystone to teleport to another. You find them in villages and ruins, and can craft your own. Place one at home and one at every dungeon.

**Backpacks.** Sophisticated Backpacks add wearable storage with upgrades. Craft a leather backpack, then add more slots and upgrades.

---

**Maps.** Xaero's minimap shows the area around you. Open the world map to see where you have been. Set **waypoints**.

**Atlas.** The Dungeon Atlas (merchant) and Map Atlases help carry maps.

**Land claims.** FTB Chunks lets you claim chunks so other players cannot grief you.

---

**Beds.** Sleeping sets your spawn. Do it often.

**Ultimine.** FTB Ultimine lets you mine whole veins at once.

**JEI.** Hover any item and press R for how it is made, U for what it is used in.
""", sort=2)

entry("survival", "kingdom", "Your kingdom", "minecraft:white_banner", """
Crownfall asks you to rebuild a fallen kingdom, from a camp to a walled town with an army.

- **MineColonies** lets you found a colony with workers who build, farm, mine and guard. Start with a Supply Camp or Supply Ship, then place the Town Hall.
- **Villager Recruits** lets you hire soldiers, archers and others to defend it.

---

The **Kingdom** quest chapter guides you through it.

**Sieges.** Once you own a colony, your kingdom is worth attacking. About every 7 days (after day 10), at nightfall and while you are within 96 blocks of your colony centre, waves of bandits gather and march on your colony. After three waves comes the **Siege Warlord**: [[bosses/siege_warlord|Siege Warlord]].

---

- Sieges grow with your tier.
- If nobody defends, they withdraw after 15 minutes.
- They never happen on Peaceful.

Ops can start one: /crownfall siege start. See [[admin/commands|Commands]].
""", sort=3)

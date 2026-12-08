from dsl import category, entry

category("gear", "Gear and Loot", "crownfall:knightsteel_chestplate",
         "Armour and weapon tiers, trinkets, loot, Adventurer's Packs and the merchant.", 7)

entry("gear", "tiers", "Gear tiers", "crownfall:knightsteel_chestplate", """
Each tier has its own gear line, and it is balanced against its tier's mobs.

- **T0**: wood, stone, copper, leather.
- **T1 Squire's Steel**: arming sword, dagger, longsword, mace, spear and shortbow. Plain iron still works.
- **T2 Knightsteel**: arming sword, longsword, mace, rondel, spear, crossbow, shield.
- **T3 Wildwood-Bound**: leafblade, longsword, glaive, war axe, fang, longbow. Diamond belongs here too.

---

- **T4 Emberforged Steel**: longsword, mace, greataxe, warhammer, crossbow, shield.
- **T5 Sunforged Gold and Skyglass**: longsword, mace, sabre, spear, bow, shield.
- **T6 Abyssal Iron**: dagger, greatsword, poleaxe, war axe, crossbow, shield.
- **T7 Crownsteel**: longsword, mace, rapier, spear, bow, shield. Elytra belongs here.
- **T8 Eternium**: sword, greatsword, glaive, hammer, crossbow, shield. The best in the pack.

Every line has a full armour set: helmet, chestplate, leggings and boots.

---

**Not locked.** You can wear and use any gear at any time: tiers only guide what is balanced for you.

**Budgets.** Weapons and armour from other mods are re-tiered to fit. Gear far above its tier is capped.

Crownfall armour has 2.5x durability.

How to get materials: [[gear/materials|Materials and ores]].
""", sort=0)

entry("gear", "materials", "Materials and ores", "crownfall:emberforged_ingot", """
Each tier has an ingot. Hover an item in JEI and press R for its exact recipe.

- **Squire's Steel, Knightsteel**: look up the recipe in JEI.
- **Twilight Silver, Wildwood**: from the Twilight Forest and the Verdant Reach.
- **Emberforged**: blast **raw ember ore** or ember ore in a blast furnace. Found in the Emberforge Highlands.

---

- **Sunforged**: from the Aether and the Sunken Kingdom; skyglass shards come from the sky.
- **Abyssal Iron**: blast raw abyssal iron or abyssal iron ore. Found deep underground.
- **Crownsteel and Eternium**: endgame. Eternium dust is the upgrade material.

Each ingot also crafts into a storage block, and back.

---

**Smithing and repair.** An anvil repairs gear. Blacksmiths and the Smithing profession improve the result.

**Money.** The currency is the **emerald**. Coins in the pack are keepsakes only.
""", sort=1)

entry("gear", "trinkets", "Trinkets and Curios", "crownfall:bandit_signet", """
Trinkets are worn in **Curios** slots, shown on the left of your inventory screen. They give small bonuses: damage, speed, luck, resistance, health.

- Rings, belts, charms, signets, necklaces and a body slot for **tabards**.
- Every tier has its own trinkets. Higher tier means stronger.
- Sources: boss drops, dungeon chests, the Pilgrim Merchant and quests.

---

Examples: Copper Band, Lucky Horseshoe, Pilgrim's Pendant, Waywatcher Lantern (from the merchant), the Bandit Signet, the Knight's Signet and the Forgeheart Signet.

---

**Keepsakes.** Bosses drop a keepsake with a memory behind it. They are story items you keep.

**Enigmatic Legacy** adds relics and amulets, among them the vessel that keeps your items safe on death: [[survival/death|Death and the vessel]].
""", sort=2)

entry("gear", "packs", "Adventurer's Packs", "crownfall:reward_crate_common", """
Packs are reward bags. Right-click to open. Inside: food, gems, supplies and enchanted gear.

- **Adventurer's Pack** (common)
- **Veteran's Pack** (rare)
- **Hero's Pack** (epic)
- **Royal Pack** (legendary)

---

**Where they come from**
- You start with one Adventurer's Pack.
- Killed hostile mobs and opened chests may drop one. The farther from spawn, the better the grade and the higher the chance.
- Every story boss gives one to each nearby player: Veteran's for the first two, Hero's for the next three, then Royal.
- The Pilgrim Merchant sells Adventurer's Packs (8 emeralds) and sometimes Veteran's.

---

Quests also reward packs.

""", sort=3)

entry("gear", "loot", "Loot and chests", "minecraft:chest", """
Chests are filled per player (Lootr). Your loot is yours, and a friend can open the same chest for their own.

**Distance matters.** The farther from spawn a chest or a mob is, the better its loot. Near spawn it is basic. Far away you find enchanted gear, gems and packs.

---

**Dungeons.** Every dungeon has a tier. Higher tier dungeons have better chests, and the **last chest** of a hard dungeon (the top of the Infested Temple, the bottom of a Dungeon Crawl, a treasure room) holds a big reward: a pack, enchanted gear and valuables. Look for **boss altars** at their ends.

**Apotheosis** adds affixes: random bonuses on gear. Look at tooltip colours: rarer gear has more affixes. Its table and gems reward exploring.

---

**Items from other mods** are re-tiered. A powerful modded sword may be capped to fit its tier.

**Emeralds** are the only money. You find them in chests, quests and kills.
""", sort=4)

entry("gear", "merchant", "The Pilgrim Merchant", "minecraft:emerald", """
A wandering merchant (he turns up like a wandering trader) sells for **emeralds**. His stock changes.

He sells:
- Adventurer's Packs (always) and Veteran's Packs
- A Dungeon Atlas
- Recipe Scrolls, Skill Tomes and Respec Scrolls
- Trinkets such as the Copper Band, Lucky Horseshoe and Pilgrim's Pendant
- Bread and arrows

---

Villagers also trade. A **Merchant** class and the **Bartering** profession lower prices: [[skills/professions|Professions]].

**Ser Aldric** and the pilgrims will mention places worth a visit.
""", sort=5)

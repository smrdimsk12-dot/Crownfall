from dsl import category, entry

category("origins", "Races and Classes", "origins:orb_of_origin",
         "Your race (what you are) and your class (what you do). Choose before you wander far.", 1)

entry("origins", "choosing", "Choosing race and class", "origins:orb_of_origin", """
When you first join a world, two choices appear one after the other: your **race** and your **class**.

- **Race** changes your body: strengths, weaknesses and special powers.
- **Class** is your profession: perks for mining, smithing, archery, trading and so on.

Take your time. Read each description. Click an arrow to see the next option, then confirm.

---

**Seeing your choice again.** Press {k:key.origins.view_origin} to open the Origins screen. It lists the powers you have.

**Active powers.** Some races have a power you trigger. Use {k:key.origins.primary_active} (and {k:key.origins.secondary_active} if you bind it).

**Changing your mind.** An Orb of Origin changes the choice, but is not easy to get. Ask an op for help if you made a mistake: ops can use the Origins commands.

---

Races: [[origins/races|all races]]. Classes: [[origins/classes|all classes]].

Some quests in the Race and Class chapter reward gear that suits your choice.
""", sort=0)

entry("origins", "races", "Races", "minecraft:player_head", """
**Beastfolk and spirits**
- **Alfiq**: cat folk. Bonus when fighting unarmed, quick and agile. Carnivores. Weaker defence.
- **Arachnae**: spider folk. Poison, crowd control, wall climbing. Hunger and weak armour.
- **Banshee**: flight, support and phasing, but fragile. Read its description first.
- **Fae**: tiny winged spirits that hover and cast. Mobs like them. Weak defence.
- **Pixie**: tiny, flies uniquely, odd. Very low defence.

---

**Peoples of the realm**
- **Dwarf**: short miners. Strong underground, burn in the sun, cannot swim.
- **Goblin**: small. Better gold gear, more luck and speed, less health.
- **Ogre**: huge and tough with axe bonuses. Hungry and slow.
- **Wood Elf**: fast archers and stealthy. Weak in melee.
- **High Elf**: strong magic and special abilities. Pick an element (arcane, fire or frost). Weak against physical hits.
- **Moon Elf**: dagger damage, dextrous, does not need sleep.

---

**Creatures of myth**
- **Gorgon**: poison and crowd control, but fears water.
- **Siren**: water-based and a good utility pick. Weak on land and in fire.
- **Valkyrie**: winged healer, weak to undead.
- **Yeti**: big, tanky and icy. Suffers from heat.
- **Incubus**: strong in the Nether, weak in the Overworld and hurt by water.

---

**Undead (hard modes)**
- **Plague Victim**: withering touch. Difficult.
- **Revenant**: summons, illagers are friendly to you. Complex. Some quests that need sleeping do not suit this race.

The original Origins races (like Human) may also be on the list.
""", sort=1)

entry("origins", "classes", "Classes", "minecraft:iron_pickaxe", """
Your class gives a few perks and a drawback. None of them locks you out of anything: any class can use any gear.

- **Warrior**: stronger attacks, less shield slowdown.
- **Archer**: better arrows, no bow slowdown.
- **Rogue**: stealth and ambush attacks.
- **Cleric**: channels magic, helps with potions.
- **Beastmaster**: tamed animals are stronger.
- **Blacksmith**: efficient repairs, and the tools and armour it crafts come out better.

---

- **Miner**: dig faster, no mining exhaustion.
- **Lumberjack**: fells whole trees.
- **Farmer**: more crops, better bone meal.
- **Rancher**: more from animals, twin breeding.
- **Cook**: better food from cooking.
- **Merchant**: better trades.
- **Explorer**: finds landmarks and wandering loot.
- **Nitwit**: no perks. A joke class. Skip it.

---

**Tabards.** Each class has a cosmetic **tabard**, worn in its own Curios body slot.

The "Race and Class" quest chapter has a line for every race and class.
""", sort=2)

from dsl import category, entry

category("skills", "Levels and Skills", "minecraft:experience_bottle",
         "Your level, stat points, masteries, professions and the passive skill tree.", 2)

entry("skills", "levels", "Levels and stat points", "minecraft:experience_bottle", """
Crownfall uses **Ascend** for growth. Press {k:key.ascend.open} to open it.

- Your **level** goes from 1 to **100**.
- Every level gives **1 skill point**.
- Kills and mining fill an EXP pool and level you up automatically. Vanilla XP is untouched, so enchanting works as normal.

---

**Three pages** (tabs at the top):
- **Attributes**: press + and - to plan points, then **Confirm**. **Clear** throws the plan away.
- **Stats**: every derived stat.
- **Overview**: level, cost of the next level, unspent and refundable points, deaths.

The curve is steep: cheap early, brutal late (about 41,000 EXP for the last level).

---

**Who gets EXP.** On a shared kill, EXP is split by damage dealt, not by the last hit. Tamed pets credit their owner.

**Outlevelled kills pay less.** Mobs more than about 10 levels below you give tapering EXP. Bosses are exempt.

**Death.** You keep your level and points when you die.
""", sort=0)

entry("skills", "attributes", "The six attributes", "minecraft:golden_apple", """
Each attribute holds up to 100 points. One point gives:

- **Constitution**: +0.5 max health, +0.25 armour, +0.25 magic protection, longer breath, +0.5% poison resistance.
- **Strength**: +2% attack damage, a little knockback resistance, +0.5% melee crit damage, +4% mining speed.
- **Dexterity**: +1% attack speed, +2% draw speed, +2% ranged damage, +0.5% ranged crit damage.

---

- **Intelligence**: +0.5% EXP gain, +0.5% wither resistance.
- **Luck**: +0.5% melee and ranged crit chance, +0.25% evasion (a dodged hit does no damage at all), a little vanilla luck.
- **Focus**: +1% health regeneration, +0.2% heal amplification, +0.2% lifesteal, +0.5% fire, freeze and lightning resistance.

---

**A safe start.** Put early points in Constitution so you survive, then in your weapon stat: Strength for melee, Dexterity for bows.

Hover any row to see exactly what the next point buys.

Spells use their own spell power: see [[combat/magic|Magic]].

Ascend raises vanilla caps, so armour and health can go far beyond vanilla limits.
""", sort=1)

entry("skills", "masteries", "Weapon masteries", "minecraft:diamond_sword", """
Masteries level from what you do with a weapon:

- **Melee**: damage dealt with swords and axes.
- **Ranged**: damage dealt with bows, crossbows and tridents.
- **Strength**: damage dealt bare-handed or with anything that is not a weapon.

Open them from the tabs beside your inventory (or from the Ascend screen).

---

Each mastery has two parts:
- **A tree.** Spend mastery points on nodes. **Double-click** a node to take it. Drag to move, scroll to zoom. Some nodes shut off others: a warning tells you which.
- **Passives.** Behaviours that unlock as the track levels. Click one for details, double-click to switch it. A passive only works while you hold the matching kind of weapon.

---

**Item leveling.** Weapons and tools improve the more you use them. The tooltip shows "Item Level 3 / 10" and the progress. A fully trained item says so.

**Titles.** Doing a lot of one thing earns titles such as Blademaster, Deadeye or Lumberjack.
""", sort=2)

entry("skills", "professions", "Professions", "minecraft:iron_pickaxe", """
Everyday activities train their own tracks, each with a bonus:

- **Mining**: mining speed, ore yield.
- **Woodcutting**: chop speed, log yield.
- **Farming**: crop yield, growth rate.
- **Fishing**: bite rate, treasure chance.
- **Cooking**: cooking speed, saturation.

---

- **Smithing**: anvil and smithing-table work, repair quality, gear durability.
- **Alchemy**: potion duration and potency.
- **Bartering**: villager trade prices, restock speed.
- **Agility**: sprinting, swimming and climbing; movement speed, fall damage.

A banner shows "<Skill> Lv N" when one levels, and you get points to spend on that track.

---

Your class perks stack with these. A Miner who digs trains Mining and gets the class bonus too.

The quest chapter **Skills and Professions** rewards you for training each one.
""", sort=3)

entry("skills", "ascension", "Beyond level 100", "minecraft:nether_star", """
At level 100 your extra EXP is not wasted. It rolls into **Ascension levels**, and each one pays an **Ascension point**.

You spend them in the **Ascend tree**, a large web of nodes: Might, Precision, Vitality, Insight, Fortune and deeper nodes behind them. A node can be reached from more than one side.

---

The first ascension gives an advancement and opens a new tab beside your inventory. It pulses when you can afford a node.

Ascension is also the endgame goal of the story: see [[progression/ladder|The ladder]].
""", sort=4)

entry("skills", "passive_tree", "Passive Skill Tree", "minecraft:enchanted_golden_apple", """
A second, separate tree: the **Passive Skill Tree**. Press {k:key.display_skill_tree} to open it.

You spend passive points on nodes that add stats and special effects. Choose a direction and follow it. Hover a node to see its effect before you click.

---

If this key opens the Origins screen instead, two keys share a letter. Open Options > Controls and rebind one.

**Ascend vs the Passive Tree.** Ascend is your level, attributes, masteries and professions. The Passive Tree is a separate web of bonuses.
""", sort=5)

entry("skills", "respec", "Respeccing", "minecraft:grindstone", """
Crownfall lets you **refund points**, so you can experiment.

The Ascend overview lists your **refundable points**. Refund and respend as you like.

Check the mastery and passive-tree screens for their own refund or reset controls.

---

**Ops**: use /ascend refund <player> to refund, /ascend level add|set to move a level, /ascend points add and /ascend query. See [[admin/commands|Commands]].
""", sort=6)

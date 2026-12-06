from dsl import category, entry

category("start", "Start Here", "minecraft:compass",
         "Welcome, controls, the quest book and playing with friends. New players read this first.", 0)

entry("start", "welcome", "Welcome to Crownfall", "minecraft:compass", """
**Crownfall** is a hard medieval fantasy RPG. You pick a race and a class, level up, raid dungeons across many dimensions, beat handmade bosses and win back a broken kingdom.

The realm of Aldermere fell when its king hollowed out his own heart for the Crown of Dawn. Five shards of that crown lie sealed in five realms, each held by a guardian who once loved the king.

---

**How this book is laid out**

Every icon on the first page is a chapter. Click one, then click an entry.

- [[start/first_hour|Your first hour]]: do this first
- [[start/controls|Controls]]: every key you need
- [[progression/ladder|The ladder]]: what to beat, in order
- [[bosses/overview|Bosses]]: where they are and how to win

Lost the book? Craft it again (see [[admin/commands|Commands]]).
""", sort=0)

entry("start", "first_hour", "Your first hour", "minecraft:oak_sapling", """
1. **Pick your race and class.** A selection screen opens the first time you join. Choose well: see [[origins/choosing|Races and classes]].

2. **Find Ser Aldric.** The world starts you in the nearest village, and Ser Aldric the Grey stands near the spawn point. Talk to him. He points you at your first goal.

---

3. **Open your starter pack.** You were given an ==Adventurer's Pack== at first login. Right-click it for a first kit. See [[gear/packs|Adventurer's Packs]].

4. **Open the quest book** with {k:key.ftbquests.quests} and start the "Start Here" chapter. It tells you what to do next, step by step.

---

5. **Survive the first nights.** Mobs scale with distance and time: see [[combat/scaling|Mob scaling]]. Stay near the village at first.

6. **Spend your points.** Every level gives a skill point. Press {k:key.ascend.open} to spend them: [[skills/levels|Levels and points]].

7. Your first big goal: beat the **Bandit Lord**. [[bosses/bandit_lord|Details here]].
""", sort=1)

entry("start", "controls", "Controls", "minecraft:lever", """
Defaults are shown for your current bindings. Change any of them in Options > Controls.

- Ascend (levels, stats, masteries): {k:key.ascend.open}
- Passive Skill Tree: {k:key.display_skill_tree}
- Quest book: {k:key.ftbquests.quests}
- Combat roll: {k:keybinds.combatroll.roll}
- Origin power 1: {k:key.origins.primary_active}
- Origin power 2: {k:key.origins.secondary_active}
- View your origin: {k:key.origins.view_origin}

---

- Toggle auto-pickup: {k:key.crownfall.pickup_toggle}
- Pick up manually (hold): {k:key.crownfall.pickup_manual}

- Cast selected spell: {k:key.irons_spellbooks.spellbook_cast}
- Spell wheel (hold): {k:key.irons_spellbooks.spell_wheel}

---

**Key clashes.** Some mods pick the same default letter. Combat roll and spell casting both start on R. If a key does the wrong thing, open Options > Controls, look for red conflicts and rebind one of them. Casters should move one of the two.

Dodging and rolling are covered in [[combat/basics|Combat basics]].
""", sort=2)

entry("start", "quests", "The quest book", "ftbquests:book", """
Press {k:key.ftbquests.quests} to open the quest book. It has hundreds of quests in chapter groups:

- **Main Story**: the path from peasant to legend, one chapter per tier. Begin with "Start Here" and "Your Path".
- **Dimensions**: one chapter per realm.
- **Boss Bounties** and **Dungeon Delving**
- **Race and Class**, **Skills and Professions**, **Magic**
- **Kingdom**, **Collections and Tomes**, **Repeatable Bounties**

---

Each tier has a "Prepare" quest that tells you what gear and level you should have before the boss.

Rewards are XP, emeralds and Adventurer's Packs. Money in Crownfall is **emeralds only**.

Quests you already completed before they unlocked finish on their own when they unlock, and give their reward then.

If a quest will not complete, tell the pack team with what you did. Quest bugs are fixed in new versions.
""", sort=3)

entry("start", "multiplayer", "Playing with friends", "minecraft:player_head", """
Crownfall uses **Essential** for multiplayer. Open your world, then use Essential's invite button in the pause menu to invite friends to your single-player world. No server needed.

**Everyone must run the same Crownfall version.** A friend on an older version will crash or see missing items.

The host's render distance sets how far the server simulates. If the host has low render distance, friends cannot see far.

---

**Bosses scale with players.** Each extra player adds +35% boss health. Every player who fought gets the key item and loot.

**Teams.** FTB Teams shares quest progress. Create a team from the quest book or the FTB menu so your party completes quests together.

**Chunks.** FTB Chunks lets you claim land so strangers cannot break your build.

Death rules are per player: see [[survival/death|Death and the vessel]].
""", sort=4)

entry("start", "difficulty", "How hard is it?", "minecraft:iron_sword", """
Very. The pack is balanced so that a player at one tier struggles badly against content two tiers above.

- Mobs carry gear, ride phantoms and block with shields.
- Mob **levels** rise with distance from spawn, time and kills: [[combat/scaling|Mob scaling]].
- Bosses are real fights with phases, not damage sponges.

---

**Surviving the early game**

- Do not run far from spawn in your first hours.
- Roll ({k:keybinds.combatroll.roll}) away from big hits. Do not stand and trade.
- Eat. Keep a shield or bow ready.
- Carry spare food and a bed: sleeping resets your spawn.
- Open Adventurer's Packs when you are short of gear.

You level quickly early on. Something should level up every few minutes.
""", sort=5)

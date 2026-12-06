from dsl import category, entry

category("progression", "Story and Progression", "crownfall:squires_spurs",
         "The eight tiers, how gates work and what the story is about.", 3)

entry("progression", "ladder", "The ladder of tiers", "crownfall:squires_spurs", """
Crownfall is a ladder of eight tiers. Each ends with a **gate boss**. Beat it and the next realms open.

- **T0 Peasant** (level 1-5): village, first nights.
- **T1 Squire** (5-15): Bandit Lord.
- **T2 Knight** (15-25): Fallen Paladin.
- **T3 Templar** (25-38): Thornmother.

---

- **T4 Champion** (38-50): Forgefather.
- **T5 Paladin** (50-62): Drowned King.
- **T6 Warlord** (62-75): Hollow King or Storm Paladin.
- **T7 Crownbearer** (75-90): the Ender Dragon (or the Void Sovereign).
- **T8 Legend** (90-100): the Hollow Emperor, then Ascension.

---

**The rule of the ladder.** A player at tier N should die to tier N+2 content. Content two tiers below you is easy but not free.

Each tier takes 6 to 12 hours solo. The main story is about 100 hours; everything is over 300.

Levels are a guide: your gear and skill matter as much. Compare mob levels with yours: [[combat/scaling|Mob scaling]].
""", sort=0)

entry("progression", "gates", "Gates and key items", "crownfall:knights_seal", """
Dimensions are locked behind story bosses. Beating a boss gives a **key item** to everyone near when it falls (64 blocks) and opens the next gate.

- **Bandit Lord**: Squire's Spurs, gate 1.
- **Fallen Paladin**: Knight's Seal, gate 2.
- **Thornmother**: Shard of Wood, gate 3.
- **Forgefather** (or Cataclysm's Ignis): Shard of Fire, gate 4.

---

- **Drowned King**: Shard of Water, gate 5.
- **Hollow King** or **Storm Paladin**: Shard of Stone / Shard of Sky, gate 6.
- **Ender Dragon** or **Void Sovereign**: Heart of the End, gate 7.
- **Hollow Emperor**: gate 8, the story ends.

---

**In order.** A gate only opens if you already have the one before. Killing a late boss early skips nothing.

**Gear is not locked.** You can carry and use any item. Only dimensions stay sealed. Try to enter early and you see "The way is sealed. Defeat <boss> first."

The key items also light portals: see [[dimensions/crownfall_portals|Crownfall portals]].

Ops can grant gates: [[admin/commands|Commands]].
""", sort=1)

entry("progression", "lore", "The Shattered Crown", "crownfall:crown_of_dawn", """
For a thousand years the realm of Aldermere was held together by the **Crown of Dawn**, forged from the five elements: wood, fire, water, stone and sky.

Its last bearer was **King Caedmon the Kind**, loved by his people and by his five sworn companions, the Pentarchy. Most of all he loved his daughter.

---

When she fell ill, he swore the one oath no bearer may swear. The Crown kept its word, and took everything.

The Crown shattered into five shards, which fled into five sealed realms. The Pentarchy followed their king into the dark, each swearing to guard one shard. The kingdom fell. Castles became ruins and bandit forts.

---

**You** wake in a burned village with nothing. An old knight, **Ser Aldric the Grey**, gives you a rusty blade and a promise: earn your spurs and he will show you where the shards went.

Every guardian you meet was once a good person who loved someone. When a boss falls, listen: you may hear one last true word, and find a keepsake that remembers them.

The full story waits in the world. Do not read ahead.
""", sort=2)

entry("progression", "endgame", "Endgame and Ascension", "crownfall:heart_of_the_end", """
Once you hold the Heart of the End and all five shards, you can open the **Throne Gate**. It leads to the Throne Realm and the Hollow Emperor: see [[bosses/hollow_emperor|The Hollow Emperor]].

When he falls, the story ends, and you can reforge the **Crown of Dawn**.

---

**After the story**
- Ascend levels past 100: [[skills/ascension|Beyond level 100]].
- Eternium gear, the best in the pack: [[gear/tiers|Gear tiers]].
- Optional bosses and Siege events keep scaling with you.
- Repeatable bounties give a daily and weekly goal.
""", sort=3)

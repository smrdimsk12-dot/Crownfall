from dsl import category, entry

category("admin", "Commands and Help", "minecraft:command_block",
         "Useful commands, performance settings and fixes for common problems.", 9)

entry("admin", "commands", "Commands", "minecraft:command_block", """
**For everyone**
- /chronicle: gives you this book if you do not have it. You can also craft it: a book and an emerald.

**For ops and the host** (cheats on, or permission level 2)

**Gates**
- /crownfall gate give <player> <n>: grants gates 1 to n.
- /crownfall gate take <player> <n>: removes gates n to 8.
- /crownfall gate list <player>: shows a player's gate.

---

**Bosses and places**
- /crownfall arena <boss>: builds a test arena and spawns the boss. Example: bandit_lord, fallen_paladin, thornmother, forgefather, drowned_king, hollow_king, storm_paladin, void_sovereign, hollow_emperor, witch_queen, gilded_colossus.
- /crownfall siege start (or stop): starts or ends a siege on you.
- /crownfall npc <name>: spawns a story character.
- /locate structure crownfall:<name>: finds a structure.

---

**Levels** (Ascend)
- /ascend level add <player> <n>
- /ascend points add <player> <n>
- /ascend query <player>
- /ascend refund <player>

**Origins**
- /origin set <player> origins:origin <race>
- /origin gui <player>

**Other**
- /patchouli open <player> crownfall:guide: opens this book.
- Use /gamemode and /give as normal.

Do not use /gamestage with a Crownfall gate: it cannot read the colon in the name. Use /crownfall gate instead.
""", sort=0)

entry("admin", "performance", "Performance and settings", "minecraft:clock", """
Crownfall is a big pack. These settings keep it smooth.

- **Memory: 8 GB** (8192 MB) in the CurseForge app. More than 10 GB is worse, not better.
- **Render distance 10 to 12**, simulation distance 6. These are the defaults.
- Lower particles or turn off shaders if you hit lag.

---

- **Java 17** is required. Do not use a newer Java.
- Do not run more than one world at a time. Close the first world fully before opening another, or Xaero's map crashes.

**Joining takes long?** JEI builds its recipe list on first join: it can take a few minutes on a slow PC. This is normal.

**Lag spikes?** Use /spark tps and /spark profiler to find the cause.

---

**Pregenerating.** For a smoother world, run it once on purpose and leave the world idle: /chunky radius 1500 then /chunky start.

**Playing with friends:** everybody uses the **same version** of the pack, and the host picks a render distance that suits their PC.
""", sort=1)

entry("admin", "troubleshooting", "Troubleshooting", "minecraft:barrier", """
**A key does nothing or opens the wrong screen.** Two keys share a letter. Options > Controls, look for red conflicts, rebind.

**A quest will not complete.** Check its description for what it wants. If it truly does not complete, report it with the quest name.

**Crash on join or a friend cannot join.** Make sure both of you run the same pack version.

---

**Out of memory.** Give the game 8 GB and lower render distance.

**Chest will not open (Failed to create screen).** Restart the game. If it keeps happening, report it.

**Reporting a crash.** Upload the log to mclo.gs and send the link, plus what you did just before.

---

**Starting again.** Your Ascend progress is tied to the world. A new world is a new character.

""", sort=2)

entry("admin", "credits", "About the pack", "minecraft:book", """
**Crownfall** is made by marko and friends, who built the models, structures and story.

The pack uses mods by many authors, all credited in the pack's credits file. Our own mod adds the bosses, gear, dimensions and the systems that tie it together.

---

Our code is MIT licensed. Our art is all rights reserved.

Thank you for playing the alpha. Tell the team what was fun, what was unfair and what broke.
""", sort=3)

from dsl import category, entry

category("bosses", "Bosses", "crownfall:crown_of_dawn",
         "Every boss: where to find it, what it does, how to beat it and what it drops.", 4)

entry("bosses", "overview", "How boss fights work", "minecraft:wither_skeleton_skull", """
Bosses live in **structures** (forts, cathedrals, crypts). A boss wakes when you walk into its arena, and the doors and arena rules are part of the fight.

- **Phases.** Most bosses change at half health.
- **Telegraphs.** Every big attack has a wind-up of at least 0.6 s. A red ground marker shows where it lands. Learn it, then roll ({k:keybinds.combatroll.roll}).
- **Scaling.** Each extra player adds +35% boss health.

---

- **Rewards.** Everyone near gets the key item and loot. Many bosses also drop a **keepsake**: a small personal item with a memory behind it.
- **A reset.** If everyone dies or leaves, the boss resets after about 30 seconds.
- **Bosses do not level up** with distance or time, and they are never auto-scaled.

Find structures with the quest book's map rewards or an Explorer's Compass: [[bosses/finding|Finding boss arenas]].

Bring food, a shield and an escape. Go in with a party for the later tiers.
""", sort=0)

entry("bosses", "finding", "Finding boss arenas", "minecraft:filled_map", """
Our structures are rare and spread out. To find them:

- **Quest rewards.** Many quests give a map to the nearest structure of that kind.
- **Explorer's Compass** locates structures. Our structures are listed by default.
- **Nature's Compass** finds biomes.
- **Villagers and Ser Aldric** hint at the next place.

---

- **Maps and waypoints.** Xaero's minimap and world map mark where you have been. Add a waypoint at every structure you find.

**Structures by boss**
- Bandit Fort: Bandit Lord
- Ruined Cathedral: Fallen Paladin
- Heartwood Glade: Thornmother
- Great Forge: Forgefather
- Sunken flagship: Drowned King

---

- King's Crypt in the Necropolis: Hollow King
- Storm Citadel: Storm Paladin
- Herald's Landing (End): Void Sovereign
- Eclipse Throne: Hollow Emperor
- Bog Heart: Witch-Queen
- Colossus Court: Gilded Colossus

Ops can use /locate structure crownfall:<name>.
""", sort=1)

entry("bosses", "bandit_lord", "T1: The Bandit Lord", "crownfall:squires_spurs", """
**Where:** the Bandit Fort (Overworld), Lord's Hall.
**Level:** 15. **Health:** 500. **Phases:** 2.

He was a knight of the Crown who took to the road to feed his starving village. He teaches you to **dodge**.

---

**Fight**
- Every attack is slow and big. Watch the wind-up, then roll.
- His overhead slam sticks the cleaver in the ground: the best moment to hit back.
- At half health he throws his buckler away and fights two-handed, faster.

**Prepare:** Squire's Steel armour, a shield or a bow, food.

---

**Drops:** iron and emeralds, a chance for a Squire's Steel weapon and armour piece, a keepsake, the **Squire's Spurs** (gate 1) and a Veteran's Pack.

Next: [[bosses/fallen_paladin|The Fallen Paladin]].
""", sort=2)

entry("bosses", "fallen_paladin", "T2: The Fallen Paladin", "crownfall:knights_seal", """
**Where:** the Ruined Cathedral (Overworld), the crossing.
**Level:** 25. **Health:** 900. **Phases:** 2.

A knight cursed to keep watch. His fight teaches **blocking and parrying**.

---

**Fight**
- **Parry:** raise your shield up to 8 ticks before a hit lands. He is staggered and takes x1.5 damage.
- His leap breaks shields: do not block it, move.
- Light beams (10 magic damage), combos and a shield bash.

---

**Prepare:** Knightsteel or good iron armour, a shield, level 15+.

**Drops:** the **Knight's Seal** (gate 2), a keepsake, gold, emeralds, a chance for diamond and a trinket. Opens Twilight Forest and the Verdant Reach.

Next: [[bosses/thornmother|The Thornmother]].
""", sort=3)

entry("bosses", "thornmother", "T3: The Thornmother", "crownfall:shard_of_wood", """
**Where:** Heartwood Glade. **Level:** 35. **Health:** 1400. **Phases:** 2.

Once the forest's protector, now she strangles it. This fight teaches **positioning and handling adds**.

**Fight**
- Lash and thorn attacks, a seed burst, and a three-part thorn volley.
- She summons thornlings: up to 2 + players, at most 6. Kill them or they swarm you.

---

- **Fire hurts her:** she takes x1.5 fire damage. Bring fire arrows or flame weapons.

**Drops:** the **Shard of Wood** (gate 3), a keepsake (a carved bird), diamonds, emeralds, an ancientwood sapling and gear.

Opens the Nether and Emberforge. Next: [[bosses/forgefather|Forgefather]].
""", sort=4)

entry("bosses", "forgefather", "T4: The Forgefather", "crownfall:shard_of_fire", """
**Where:** the Great Forge. **Level:** 45. **Health:** 2000. **Phases:** 2.

A smith who welded himself into his own war-golem. The fight teaches **terrain hazards**.

**Fight**
- Hammer slam (18) leaves **lava lines**. Step aside quickly.
- Punch, sweep, a three-part quake and a vent that sets you ablaze.

---

- In phase 2 he gives off a heat aura: stay beyond 3.5 blocks or take burn damage.
- He is immune to fire. His **back is open**: hits there deal x1.5.
- Bring fire resistance potions.

**Drops:** the **Shard of Fire** (gate 4), a keepsake (an unfinished ring), Emberforged ingots, diamonds and emeralds.

Opens the Aether and the Sunken Kingdom.
""", sort=5)

entry("bosses", "drowned_king", "T5: The Drowned King", "crownfall:shard_of_water", """
**Where:** the Sunken flagship. **Level:** 55. **Health:** 2600. **Phases:** 2.

An admiral who drowned his own capital to keep a promise. The fight teaches **phase changes**.

**Fight**
- Halberd chop (18), sweep, a chain hook that pulls you in, and a wave with a 3 s breath window.
- In phase 2 the deck **floods one block deep**. Plan your dodges for water.
- Sailors join in: up to 2 + players, at most 6.

---

He cannot drown, so do not wait for the water to hurt him.

**Drops:** the **Shard of Water** (gate 5), a keepsake (a ship drawing), Sunforged ingots, diamonds, emeralds and a chance for a Heart of the Sea.

Opens Everdawn, the Otherside, the Undergarden, the Necropolis and the Shattered Sky.
""", sort=6)

entry("bosses", "hollow_king", "T6: The Hollow King", "crownfall:shard_of_stone", """
**Where:** the King's Crypt in the Hollow Necropolis. **Level:** 65. **Health:** 3200. **Phases:** 2.

Ser Hollin hollowed himself out so his king would not be alone. The fight is about **darkness and adds**.

**Fight**
- Cleave (20), a shield-breaking bash (14), a stomp ring and a guard that blocks the front.
- Phase 2: he **douses the campfires**. Relight a brazier with flint and steel to stagger him for 2 s (x1.5 damage).
- Lanterns: up to 2 + players, at most 6.

---

Bring flint and steel, torches and night vision. He is immune to fire.

**Drops:** the **Shard of Stone** (gate 6), a keepsake (an old spur), Abyssal ingots, diamonds, echo shards.

Next: the Storm Paladin, or on to the End.
""", sort=7)

entry("bosses", "storm_paladin", "T6: The Storm Paladin", "crownfall:shard_of_sky", """
**Where:** the Storm Citadel in the Shattered Sky. **Phases:** 2.

Dame Seraphine, a squire who became the storm to prove her worth. She is smaller and faster than other guardians. The fight teaches **moving under pressure**.

**Fight**
- Phase 1 is a fast duel on the citadel's top.
- Phase 2: she breaks the floor into floating platforms, dashes between them as a bolt and calls lightning down on your platform. Keep moving, and do not fall.

**Drops:** the **Shard of Sky** (a second gate 6 key), a keepsake (a squire's ribbon), skyglass and gear.

The Hollow King and the Storm Paladin each give gate 6: either one lets you into the End.
""", sort=8)

entry("bosses", "void_sovereign", "T7: The Void Sovereign", "crownfall:heart_of_the_end", """
**Where:** Herald's Landing, outer End islands. **Level:** 85. **Health:** 4200. **Phases:** 3. **Optional.**

The Emperor's herald. The fight uses everything you have learned.

**Fight**
- Staff strike (22, can be parried), four tablets (14 each), a fire echo and a void floor that does 6 damage per half-second.
- Climb the platforms when the void comes.
- Echo soldiers appear, up to 6. In his open windows he takes x1.25 damage.

---

**Drops:** the **Heart of the End** (a second gate 7 key), ender pearls, diamonds, netherite scrap and emeralds.

Alternatively the vanilla **Ender Dragon** (stats set to T7) gives gate 7.
""", sort=9)

entry("bosses", "hollow_emperor", "T8: The Hollow Emperor", "crownfall:crown_of_dawn", """
**Where:** the Eclipse Throne in the Throne Realm. **Level:** 95. **Health:** 6000. **Phases:** 3.

King Caedmon, hollowed out. The final fight.

**Fight**
- Royal cleave (26), a parryable sweep (20) and thrust (24), a three-part storm (18) and a beam (7 per quarter second).
- In phase 2 he takes only 35% damage outside his open windows, and x1.5 inside. Hit during the windows.
- The Hollow Host joins: up to 8 soldiers.

---

Bring a full party at T7 or T8 gear.

**Drops:** the **Crown of Dawn**, netherite ingots, diamonds, emeralds. Grants gate 8: the story is over.

See [[progression/endgame|Endgame and Ascension]].
""", sort=10)

entry("bosses", "witch_queen", "Optional: Witch-Queen", "minecraft:witch_spawn_egg", """
**Where:** the Bog Heart in swamp lairs. **Level:** 40. **Health:** 1700.

An optional boss of the mire. She teaches **cleansing debuffs**.

- Hex bottles (8) and a hex wave (7) you can jump over.
- Staff sweep (12): block it. Mud grab (15) roots you for 1.5 s.
- After five hexes on you, every further hex does 12 magic damage. Wash them off in the clean springs of the arena.
- Her coven: up to 4 helpers.

**Drops:** Agnes' thimble, diamonds, emeralds, a chance for a trinket and Wildwood gear.
""", sort=11)

entry("bosses", "gilded_colossus", "Optional: Gilded Colossus", "crownfall:skyglass_shard", """
**Where:** Colossus Court in the Shattered Sky. **Level:** 55 (82 Ascended). **Health:** 2800.

A huge golden guardian. The fight teaches **weak points**.

- His body takes 10% damage. His **weak points** (knee, shoulder, back) take x1.5.
- Each weak point cracks open at 1/6 of his health.
- Palm slam (18), thrust (16, block), stomp (12, jump) and a spin (16, block).

**Drops:** the Colossus Heartstone, skyglass, Sunforged ingots, gold, diamonds and a chance for a T5 trinket.

The **Ascended** version is a tougher fight at T7.
""", sort=12)

entry("bosses", "siege_warlord", "Event: Siege Warlord", "crownfall:siege_warlord_spawn_egg", """
He attacks your **kingdom**, not a structure. Sieges scale with your tier: from 450 health at tier 1 to 4800 at tier 8.

- His troops (up to 8) protect him: he takes only 30% damage while they stand. Kill the troops first.
- His ram swing breaks walls up to hardness 3.
- Defend with walls, towers and recruits: [[survival/kingdom|Kingdom]].

**Drops:** a reward crate, emeralds and iron. Double at tier 3 and above.

Ops start one with /crownfall siege start.
""", sort=13)

entry("bosses", "fury", "Boss Fury: how bosses fight back", "minecraft:blaze_powder", """
Every Crownfall boss has three more tricks on top of its own moves.

- **Ground hazards.** From phase 2 (from the start for tier 4 and up) the boss marks the ground with coloured dust. The circle **turns white** just before it goes off: get out. A circle appears under **every player**, so parties face more of them.
- **The shockwave.** A ring of dust rolls out from the boss. **Jump** it.

---

- **Last stand.** At 30% health the boss says something it means, shoves everyone back, shrugs off hits for 2 seconds, then hits 25% harder and moves faster. Some call for help.
- **Enrage.** A fight that drags on too long (5 minutes at tier 1, up to 12 at tier 8) makes the boss hit 40% harder and throw hazards twice as often.
- **No sniping.** Standing far back earns you an extra circle aimed where you are going.
""", sort=1)

entry("bosses", "echoes", "Echoes: fight them again", "minecraft:white_candle", """
A beaten boss can come back as an **Echo**.

Craft a **Remembrance Candle** (a candle, an amethyst shard and 4 emeralds) and use it on the **altar** where you beat the boss. Its Echo rises, tougher than before.

- **Ranks:** Remembered, Haunting, Undying. Beating one rank unlocks the next, per player.
- Echoes take less damage (1.6x, 2.4x, 3.5x health), hit harder and use hazards from the first second.

---

**Rewards:** the boss's loot again, the arena chest again, and **Echo Shards** (2 per rank). If the Echo wins, it fades and the altar sleeps until the next candle.

Bosses without an altar (the Siege Warlord and the four called bosses) have no Echo yet.
""", sort=2)

entry("bosses", "goblin_king", "Optional: Grubnak, the Goblin King", "crownfall:goblin_war_drum", """
**Called with:** the **Goblin War Drum** (goblin drummers drop it; the quest "Goblin Drums" gives one). Beat it on the ground anywhere in the Overworld.
**Tier:** 1. **Level:** 12. **Health:** 650. **Phases:** 2.

He became king because nobody else would feed the little goblins.

---

- Club sweep (9) and a **belly slam** (11, a ring round him): hit him while he gets up.
- Junk throws, and the war drum calls goblins.
- At half health: a tantrum, then he **rolls** down a marked line (10) and ends up dizzy.

**Drops:** his Keepsake, an Adventurer's Pack, iron, emeralds, a chance for a T1 trinket.
""", sort=20)

entry("bosses", "bell_warden", "Optional: Brother Osric, the Bell-Warden", "crownfall:cracked_bell_clapper", """
**Called with:** the **Cracked Bell Clapper** (Cursed Templars drop it; the quest "The Silent Bell" gives one). Strike it on the ground in the Overworld **at night**.
**Tier:** 2. **Level:** 22. **Health:** 1100. **Phases:** 2.

He rang the cathedral bell for the sick princess every hour, for three years.

---

- Bell slam (13, block it), chain whip (9, drags you to him).
- **The toll:** a ring rolls out. Jump it. Twice in phase 2.
- **The vigil** (phase 2): he kneels and rings. Get **behind** him and strike the bell 3 times, or the Great Toll hits everyone (18).

**Drops:** his Keepsake, an Adventurer's Pack, gold, emeralds, a chance for a T2 trinket.
""", sort=21)

entry("bosses", "ash_apprentice", "Optional: Kell the Ash-Apprentice", "crownfall:brannocs_tongs", """
**Called with:** **Brannoc's Tongs** (the Forgefather drops them). Use them on the ground in the Nether or the Emberforge Highlands.
**Tier:** 4. **Level:** 36. **Health:** 2000. **Phases:** 2.

Brannoc's apprentice waited twenty years outside the sealed forge, keeping the coals lit.

---

- Hammer combo (11 + 14), an overhead smash down a line that sets you on fire (18).
- **Bellows:** a cone of fire. Get behind or beside him.
- Quench flask: steam that blinds.
- At half health he stokes himself: faster, an ember dash, salamanders.

**Drops:** his Keepsake, an Adventurer's Pack, Emberforged ingots, diamonds, emeralds, a chance for a T4 trinket.
""", sort=22)

entry("bosses", "gravewarden", "Optional: The Gravewarden", "crownfall:grave_key", """
**Called with:** a **Grave-Key** (Hollow priests drop it; the quest "The Grave-Key" gives one). Turn it in the ground of the Hollow Necropolis.
**Tier:** 6. **Level:** 55. **Health:** 3600. **Phases:** 2.

Old Wenn buried every false king, and was told no one leaves.

---

- Spade sweep (16) and spade slam (22, slows you).
- **Bury:** he grabs a player and buries them to the shoulders for up to 4 s. A **friend hitting him** digs them out.
- Coffin throw onto a marked circle (18); two at once in phase 2, plus grave hounds.

**Drops:** his Keepsake, an Adventurer's Pack (a chance for a Legendary one), echo shards, diamonds, emeralds, a chance for a T6 trinket.
""", sort=23)

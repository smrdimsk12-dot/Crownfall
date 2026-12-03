# `crownfall` — Crownfall's own Forge mod

Minecraft 1.20.1, Forge 47.4.29, Java 17, ForgeGradle 6 + Parchment mappings, GeckoLib 4.8.6, Curios 5.14.1 (required), Better Combat 1.9.0 (data files only). Mod ID `crownfall`, package `com.crownfall`. Licence: MIT for code, All Rights Reserved for art (owned by marko's team).

## What is in it (Phase 3, 0.3.0-alpha.10)

| Feature | Where | Status |
|---|---|---|
| **Squire's Steel armor** (T1, vanilla armor layers, designer's textures) | `registry/ModItems`, `registry/ModMaterials` | Done |
| **Squire's Steel weapons**: longsword, arming sword, mace, spear, dagger, shortbow, each with a Better Combat moveset | `data/crownfall/weapon_attributes/` | Done, designer's icons; longsword and spear use 3D models in hand |
| **T1 trinkets** (Curios): Copper Band, Bandit Signet, Pilgrim's Pendant, Squire's Belt, Lucky Horseshoe, Waywatcher Lantern | `item/TrinketItem` + `curios:*` item tags | Done |
| **Squire's Spurs** (T1 gate item) and the **Bandit Lord's Keepsake** (wooden toy knight, use it to read the memory) | `item/StoryItem` | Done; the Spurs gate nothing until Phase 4 |
| **Bandit** (4 variants: raider, archer, rogue, brute; 11 animations) | `entity/bandit/` | Done |
| **The Bandit Lord** (2 phases, 15 animations, intro, death scene) | `entity/lord/` | Done, needs a human playtest |
| **The Fallen Paladin** (T2 story boss, 2 phases, 14 animations, teaches blocking and parrying) | `entity/paladin/` | Done, needs a human playtest |
| **Knight's Seal** (T2 gate item) and the **Fallen Paladin's Keepsake** (worn prayer card) | `item/StoryItem` | Done; the Phase 4 gates key on `crownfall:knights_seal` |
| **Scaling engine v1** (spec §8.2 formula, 3 presets) | `scaling/` | Done |
| **Mob level HUD** ("Lv N" above mobs) | `client/MobLevelHud` | Done |
| **Bandit Fort** | placeholder Lord's Hall + `/crownfall arena bandit_lord` | Placeholder until the builders' NBT arrives |
| **Ruined Cathedral** | placeholder crossing + `/crownfall arena fallen_paladin` | Placeholder until the builders' NBT arrives |
| **Knightsteel** (T2): armor, longsword, arming sword, mace, spear, rondel, crossbow, kite shield | `registry/ModItems`, `item/CrownfallShieldItem` | Done, designer's art |
| **T2 trinkets**: Knight's Signet, Vigil Ring (+4 parry ticks), Sun Medallion, Knight's Sword-Belt, Prayer Beads, Knight's Pennon (back slot) | `item/TrinketEffects` | Done |
| **Named weapons**: Bandit Lord's Cleaver (12 % from the Lord), Oathkeeper (12 % from the Paladin) | `registry/ModItems` | Done |
| **Cathedral props**: sun shrine, candelabrum, reliquary, knight effigy, cracked great bell, sunglass + pane | `block/`, `registry/ModBlocks` | Done |
| **Goblins** (cutter, slinger, drummer), **Bandit Captain** (+ Warlord), **Cursed Templar**, **forest deer**, **glowmoths** | `entity/goblin`, `captain`, `templar`, `deer`, `glowmoth` on `entity/common` | Done, need a playtest |
| **Verdant Reach blocks** (T3): ancientwood (log, wood, planks, stairs, slab, fence, gate, door, trapdoor, leaves, sapling that grows a big tree), elven marble set, glowcap moss/mushroom/cap, starbloom, willow vines, silverfern | `registry/VerdantBlocks`, `block/verdant/` | Done, designer's textures; no Verdant Reach worldgen yet |
| **Wildwood** (T3): armor, longsword, leafblade, war axe, glaive, fang, longbow; **Thornmother's Embrace** (12 % from her) | `registry/ModItems` | Done, designer's art |
| **T3 trinkets**: Leafsong Ring, Twilight Band, Starbloom Pendant, Ranger's Quiver-Belt, Glowcap Lantern Charm (lights your way), Heartwood Seed | `item/TrinketEffects` | Done |
| **T3 creatures**: thornlings (+ blooming healers), wild elves (archer, blade-dancer), treants (+ autumn), bog trolls (+ armored; regenerate unless burned), mire hags (hexes, curse, sink and resurface), the **Grey Stag** (rare, neutral, fades instead of dying), **river otters** (tame with fish) | `entity/thornling`, `elf`, `treant`, `troll`, `hag`, `stag`, `otter` | Done, need a playtest; Overworld stand-in spawns |
| **The Thornmother** (T3 story boss, first Pentarch; rooted phase 1, uprooted phase 2, 8 s death scene) | `entity/thornmother/` | Done, needs a human playtest |
| **Shard of Wood** (T3 gate item) and the **Thornmother's Keepsake** (carved wooden bird) | `item/StoryItem` | Done; the Phase 4 gates key on `crownfall:shard_of_wood` |
| **Heartwood Glade** | code-built placeholder + `/crownfall arena thornmother` | Placeholder until the builders' NBT arrives |
| **Emberforge blocks** (T4): basalt bricks (stairs, slab, wall, cracked), basalt tiles, chiseled basalt, basalt pillar, polished basalt floor, bronze block (+ tarnished), bronze grille, bronze trim, bronze door, ember ore (diamond pick), forge slag | `registry/EmberforgeBlocks` | Done, designer's textures; ember ore and ingot icons are coder placeholders |
| **Emberforged** (T4): armor, longsword, warhammer, greataxe, mace, crossbow, shield; **Forgefather's Hammer** (12 % from him; sets targets on fire) | `registry/ModItems` | Done, designer's art |
| **T4 trinkets**: Clan Ring, Forgeheart Signet (fire resistance after fire damage), Ember Amulet, Smith's Apron-Belt (spares wear), Cogwork Charm (mining speed), Beard Clasp (luck, double ore) | `item/TrinketEffects` | Done |
| **T4 creatures**: **deepforge dwarves** (smith and trader: trade, hide from monsters), **dwarven automatons** (warden with a frontal shield, bolter that keeps away; dormant until you come near), **ember salamanders** (swim in lava, bite and spit fire) | `entity/dwarf`, `automaton`, `salamander` | Done, need a playtest; Nether stand-in spawns, no dwarf camps |
| **The Forgefather** (T4 story boss, second Pentarch; forging phase 1, overheated phase 2, 9 s death scene) | `entity/forgefather/` | Done, needs a human playtest |
| **Shard of Fire** (T4 gate item) and the **Forgefather's Keepsake** (the unfinished ring) | `item/StoryItem` | Done; the Phase 4 gates key on `crownfall:shard_of_fire` |
| **Great Forge** | code-built placeholder + `/crownfall arena forgefather` | Placeholder until the builders' NBT arrives |
| **Sunken Kingdom blocks** (T5): drowned marble (bricks, stairs, slab, wall, barnacled, chiseled, pillar, tiles), coral stone (+ bricks, stairs, slab, polished), sea glass + pane, glowing kelp, sea anemone, barnacle crust | `registry/SunkenBlocks`, `block/sunken/` | Done, designer's textures |
| **Sunforged** (T5): armor, longsword, spear, mace, sabre, bow, Paladin's Shield; **Tidebreaker** (12 % from the Drowned King), **Lightbringer** (x1.5 to undead, sets them alight), **Whisper** (x1.5 from behind) | `registry/ModItems` | Done, designer's art; ingot and skyglass icons are coder placeholders |
| **T5 trinkets**: Dawnstone Ring, Paladin's Vow (undead kills heal you and allies), Sunlit Censer (slows undead near you), Skyglass Feather (slow fall while sneaking), Halcyon Signet (swim speed), Admiral's Compass (points to the nearest sunken site), Pearl of Breath, Rope-Knot Belt (half knockback in water) | `item/TrinketEffects`, `item/AdmiralsCompassItem` | Done |
| **T5 creatures**: **coral knights** (shellguard with a frontal shell, pikeman with a hook pull; salute whoever carries the Shard of Water), **tide wraiths** (fly, water bolt, drag you under, call the others with their lantern), **lantern fish** (3 colours, schools, bucketable) | `entity/coralknight`, `wraith`, `lanternfish` | Done, need a playtest; ocean and beach stand-in spawns |
| **The Drowned King** (T5 story boss, third Pentarch; deck phase 1, tide phase 2 with a real flood, 9 s death scene) | `entity/drownedking/` | Done, needs a human playtest |
| **Shard of Water** (T5 gate item) and the **Drowned King's Keepsake** (a child's drawing of a ship) | `item/StoryItem` | Done; the Phase 4 gates key on `crownfall:shard_of_water` |
| **Sunken flagship** | code-built placeholder + `/crownfall arena drowned_king` | Placeholder until the builders' NBT arrives |
| **Necropolis blocks** (T6): bone-brick (stairs, slab, wall, cracked, chiseled, pillar, polished), tomb slate (tiles, tile stairs and slab, polished, chiseled, gilded), crypt-light (light 15), crypt lantern, grave moss, grave bloom | `registry/NecropolisBlocks` | Done, designer's textures; crypt-light glow layer unused |
| **Abyssal iron** (T6): armor, greatsword, poleaxe, war axe, dagger, crossbow, heater shield | `registry/ModItems` | Done, designer's art; the ingot icon is a placeholder (vanilla netherite ingot) |
| **T6 trinkets** (Necropolis half): Abyssal Signet, King's Grave Coin (the undead ignore you until you strike one), Hound Tag (night vision in the dark), Crypt Lantern Charm (a light follows you) | `item/TrinketEffects` | Done; the four Shattered Sky trinkets come with that batch |
| **T6 creatures**: **hollow cultists** (acolyte throws bolts and flees, priest curses and calls lanterns), **grave hounds** (packs, bay, pounce, phase to mist; they say goodbye once you've freed the Hollow King), **crypt lanterns** (fly, bolts, flare together to blind) | `entity/cultist`, `hound`, `cryptlantern` | Done, need a playtest; Deep Dark and cave stand-in spawns |
| **The Hollow King** (T6 story boss, fourth Pentarch; lit crypt phase 1, dark phase 2 with real braziers, 10 s death scene) | `entity/hollowking/` | Done, needs a human playtest |
| **Shard of Stone** (T6 gate item) and the **Hollow King's Keepsake** (Aldric's old spur) | `item/StoryItem` | Done; the Phase 4 gates key on `crownfall:shard_of_stone` |
| **King's Crypt** | code-built placeholder + `/crownfall arena hollow_king` | Placeholder until the builders' NBT arrives |
| GameTests (74) | `gametest/CrownfallGameTests`, `MobGameTests`, `VerdantGameTests`, `EmberforgeGameTests`, `SunkenGameTests`, `NecropolisGameTests` | All pass |

## How the Thornmother works (for testers and balancers)

- **Arena:** her home point is where she spawned; radius 20 (config). `/crownfall arena thornmother` clears a mossy glade 14 blocks north of you, rings it with ancientwood trunks (gap to the south) and roots her at its heart.
- **Intro** (5 s, invulnerable): she wakes when the first player enters; title card at 3 s, then a hint: "Watch the ground. When the roots stir, move."
- **Phase 1 (100–50 %), rooted, never moves:** vine lash (hit 1.0 s, 6.5-block sweep across her front, 14), root spikes (red circles lock under every player at 0.3 s, roots burst at 1.2 s, 12 and a throw upward), thorn volley (three arrows at 1.1, 1.4, 1.7 s, 7 each), summon thornlings (they emerge at 1.6 s near the players; up to 2 + players alive, max 6).
- **Phase transition** at 50 % (5 s, invulnerable): she tears herself out of the ground.
- **Phase 2, walking:** adds the lash combo (two sweeps and an overhead crack along a line, 10/10/15) and the seed burst (red ring 5.5 blocks round her, bursts at 1.5 s, 12 and a knockback: get away). Root spikes also mark two extra circles round each player.
- **Fire** does 1.5x (dry old wood). Thornlings can't hurt her, and her attacks pass over them.
- **Same arena rules as the Paladin:** no damage from outside the arena or from 24+ blocks; party scaling 1400 × (1 + 0.35 × (players − 1)); 30 s wipe reset (thornlings removed); she can't be leashed, ridden, pushed or knocked back.
- **Death** (8 s): her crown blossoms at 3.0 s, she takes the carved bird from her heart at 4.4 s and holds it out; her last line at 5.2 s; then she fades into leaves and **every player who fought gets the Shard of Wood and her Keepsake**, plus their own roll (`loot_tables/bosses/thornmother.json`). Advancement `crownfall:thornmother`.

## How the Forgefather works (for testers and balancers)

- **Arena:** his home point is where he spawned; radius 20 (config). `/crownfall arena forgefather` lays a basalt floor 14 blocks north of you with bronze channel lines, rings it with basalt pillars (gap to the south) and stands him at its heart.
- **Intro** (2 s): he roars when the first player enters; title card, then a hint: "Where the hammer falls, the forge floods. Keep to cool stone."
- **Phase 1 (100–50 %), forging, walks slowly:** hammer slam (orange circle 3.6 blocks ahead, lands at 1.2 s, 18; then **three lava lines** run 9 blocks out from it and burn for 3 s: 4 every 0.5 s and 3 s of fire), anvil punch (strip straight ahead, hit 0.9 s, 16 and a big knockback), hammer sweep (6-block arc, hit 1.1 s, 14; preferred when two players are close).
- **Phase transition** at 50 % (4 s, invulnerable): he overheats; at 2.0 s the plates burst open, a wave of heat throws everyone within 6 back and sets them on fire, and the overheat glow comes on.
- **Phase 2, overheated, walks faster:** slams send **five** longer lava lines that last 4 s; standing within 3.5 blocks of him burns (1 per second); adds the **forge quake** (three slams at 1.4, 1.9 and 2.4 s, each a step further forward, 12 each, each leaving a lava line) and the **bellows vent** (he turns his back, the cone toward you is marked, fire blast at 1.2 s, 14 and 5 s of fire; then **his back is open for 1.4–2.3 s: hits from that side do 1.5x**).
- **Fire and lava don't hurt him.** Fire resistance (or the Forgeheart Signet) makes the lava lines and his aura harmless, which is the point of that trinket.
- **Same arena rules as the Thornmother:** no damage from outside the arena or from 24+ blocks; party scaling 2000 × (1 + 0.35 × (players − 1)); 30 s wipe reset; he can't be leashed, ridden, pushed or knocked back.
- **Death** (9 s): he cools and sinks to one knee, the glow fades over 4 s, the chest grille opens at 5.2 s, Brannoc's hand reaches out with the ring at 6.0 s, his last line at 7.2 s; then **every player who fought gets the Shard of Fire and his Keepsake**, plus their own roll (`loot_tables/bosses/forgefather.json`). Advancement `crownfall:forgefather`.

## How the Drowned King works (for testers and balancers)

- **Arena:** his home point is where he spawned; radius 18 (config). `/crownfall arena drowned_king` lays a round deck of drowned marble tiles 14 blocks north of you with a one-block marble rail all round (it holds the tide in) and stands him at its heart.
- **Intro** (2 s): title card "Admiral Corwen Tidesworn, Pentarch of Water", then a hint: "When the tide comes in, don't fight the water. Swim, and watch for the wave."
- **Phase 1 (100–50 %), on the deck:** halberd chop (circle in front, hit 1.0 s, 18), halberd sweep (wide arc, hit 1.1 s, 14), hook pull (marked strip in front, hit 0.9 s, 10, drags you to him).
- **Call the tide** at 50 % (5 s, invulnerable): at 3.5 s **the arena floods**: water fills every empty space at deck level inside the radius (waist deep). Turn it off with `drownedKing.floodsArena = false`.
- **Phase 2, the tide:** he swims fast through the water; adds the **wave slam** (a band 16 long and 8 wide in front of him is marked, hit 1.3 s, 14, a big knockback and 3 s of breath gone) and **ring the bell** (drowned sailors rise next to each player; up to 2 + players alive, max 6).
- **He can't drown,** and his sailors can't hurt him. Same arena rules as the Forgefather: no damage from outside the arena or from 24+ blocks; party scaling 2600 × (1 + 0.35 × (players − 1)); 30 s wipe reset (the water drains, sailors removed).
- **Death** (9 s): the tide goes out (the water drains at 1 s), he takes the drawing out of the bottle at 4.4 s and his last line plays at 6.6 s; then **every player who fought gets the Shard of Water and his Keepsake**, plus their own roll (`loot_tables/bosses/drowned_king.json`, with a 25 % Heart of the Sea). Advancement `crownfall:drowned_king`.

## How the Hollow King works (for testers and balancers)

- **Arena:** his home point is his throne; radius 20 (config). `/crownfall arena hollow_king` lays a tomb-slate floor 14 blocks north of you, rings it with bone-brick pillars (gap to the south), puts **eight lit campfires** on plinths (his braziers) and seats him on a bone-brick throne.
- **The braziers** are any lit campfires or soul campfires inside the arena when the fight starts, so the builders' crypt just needs campfires.
- **Rise** (3 s, can't be hurt): he stands when the first player comes in; title card, then a hint: "The dark is his. Keep a flint and steel: the light hurts what's inside him."
- **Phase 1 (100–50 %), the lit crypt:** cleave (a strip 6 long in front, hit 1.0 s, 20), shield bash (circle in front, hit 0.8 s, 14 and a big knockback; **it breaks a raised shield**), stone stomp (ring 4.5 round him, hit 1.3 s, 16 and thrown up; he uses it when you crowd him), guard (when you draw a bow at range he raises the tower shield for 1.6 s: **hits from his front are blocked**, go round him).
- **Douse the lights** at 50 % (4 s, can't be hurt): at 2.4 s every brazier goes out and players get 5 s of Darkness.
- **Phase 2, the dark:** he stalks; adds **call lanterns** (crypt lanterns appear round the players; up to 2 + players alive, max 6). **Relight a brazier** (flint and steel or a fire charge) and he **staggers** for 2 s, taking **x1.5 damage**. Each brazier works once.
- **Fire doesn't hurt him;** his lanterns can't hurt him. Same arena rules as the other Pentarchs: no damage from outside the arena or from 24+ blocks; party scaling 3200 × (1 + 0.35 × (players − 1)); 30 s wipe reset (braziers relit, lanterns removed).
- **Death** (10 s): every brazier lights again, he kneels, holds out the spur, his visor shows a tired man's face at 5.0 s and his last line plays at 7.4 s; then **every player who fought gets the Shard of Stone and his Keepsake**, plus their own roll (`loot_tables/bosses/hollow_king.json`). Advancement `crownfall:hollow_king`; after it, grave hounds stop hunting you.

## Build, test, data

Needs JDK 17 (`JAVA_HOME`). From this folder:

| Command | Does |
|---|---|
| `./gradlew build` | Builds `build/libs/crownfall-<version>.jar` (the jar that goes in the pack) |
| `./gradlew runGameTestServer` | Starts a headless server, runs every GameTest, exits non-zero if one fails (~1 min after setup) |
| `./gradlew runData` | Regenerates `src/generated/resources` (item models, lang, loot tables, recipes, tags, sounds.json, advancements). Commit the result |
| `./gradlew runClient` | Dev client with GeckoLib and Curios (add other mods to `run/mods` by hand) |
| `python3 tools/make_placeholder_structures.py` | Rewrites the placeholder `.nbt` files (Lord's Hall, cathedral crossing, GameTest platform) |

## For the art team: where files go

Drop exports exactly where the specs say; nothing else needs changing:

- `src/main/resources/assets/crownfall/geo/*.geo.json`, `animations/*.animation.json`, `textures/entity/*.png`
- Item icons: `textures/item/<item_id>.png`; 3D held models: `models/item/<item_id>_held.json` (the coder wires them in `datagen/ModItemModels`).
- Sounds: today every `crownfall:entity.*` sound borrows a vanilla sound (`datagen/ModSounds`). Put `.ogg` files in `assets/crownfall/sounds/` and point the event at them.
- Bandit Fort: builders' `.nbt` pieces go in `src/main/resources/data/crownfall/structures/bandit_fort/` (names in `docs/art/specs/bandit-fort.md`); the jigsaw worldgen gets wired when they arrive.

## How the Bandit Lord works (for testers and balancers)

- **Arena:** his home point is where he spawned; radius 16 (config). He walks back if he strays, teleports home if he's pulled 24+ blocks away or stuck in a wall, and takes **no damage from players outside the arena** or from projectiles shot from more than 24 blocks.
- **Intro** (4 s, invulnerable) when the first player enters; title card at 1 s.
- **Phase 1 (100–50 %)**: cleave (hit 0.85 s, wide arc), overhead slam (hit 1.05 s, line, blade stuck until 2.0 s), shield bash when you hug him. At 75 % he whistles: 2 bandits (3 with 2+ players) join.
- **Phase transition** at 50 % (3.5 s, invulnerable): throws the buckler away.
- **Phase 2**: three-hit combo, faster overhead (×1.25), and a charge. If the charge ends in a wall or pillar he's **dazed for 1.8 s and takes ×1.5 damage**.
- **Telegraphs:** red dust on the ground shows where each hit lands; he stops turning ~0.2 s before the hit, so a late sidestep or roll works.
- **Anti-cheese:** immune to fall, wall, drowning, cactus; can't be leashed, ridden or pushed; knocks out pillars (dirt, cobble, planks, logs, stone…) under a player who climbs out of reach for 3 s (respects `mobGriefing`).
- **Party scaling:** max HP = 500 × (1 + 0.35 × (players − 1)); it grows when more players walk in, never shrinks mid-fight.
- **Wipe reset:** 30 s with no living player in the arena → full health, phase 1, adds removed, intro plays again.
- **Death:** 6 s scene (kneels, takes off his helmet, last line as an action-bar subtitle at 4.4 s), then **every player who hit him gets their own loot roll** (`loot_tables/bosses/bandit_lord.json`) straight into their inventory. Advancement `crownfall:bandit_lord`.

## How the Fallen Paladin works (for testers and balancers)

His fight teaches **blocking and parrying**. Every sword attack can be blocked with a shield, and each hit has a **glint** (a flash on the blade and a chime) exactly 0.15 s before it lands.

- **Arena, leash, wipe reset, party scaling, no damage from outside, invulnerable story beats, loot per player:** the same rules as the Bandit Lord. Radius 17, HP 900 × (1 + 0.35 × (players − 1)), armor 10, toughness 4. Bosses are exempt from scaling; he shows Lv 25.
- **Intro** (5 s, invulnerable): kneeling in prayer, then a salute. Title card at 2 s; when it ends, a one-line hint: *watch his blade, raise your shield when it flashes.*
- **Sword work (both phases):** cut (hit 0.55 s, arc), thrust (hit 0.7 s, long reach), three-cut combo (hits 0.55 / 1.05 / 1.75 s).
- **Parry:** a shield raised (facing him) **8 ticks or less** before a hit lands (config `parryWindowTicks`) takes no damage and **staggers** him for 1.6 s. Blocking the combo's **last** cut with a held shield also staggers him. While staggered he takes **×1.5 damage**.
- **Block:** a shield held longer blocks the usual vanilla way (no damage, shield durability).
- **His guard:** when hit from the front he may raise his kite shield (1.5–2.7 s). It stops hits and arrows from the front; hitting it earns a **shield bash** (also blockable/parryable). **An axe breaks his guard and staggers him.** Hits from behind get through.
- **Holy beams** (both phases, unblockable, magic damage): red circles under every player that follow you for 0.5 s, then lock; the beams land at 1.2 s. One per player in phase 1, three in phase 2. He casts them more often at range, and always if you climb out of reach.
- **Phase transition** at 50 % (4 s, invulnerable): the curse flares.
- **Judgment leap** (phase 2, unblockable): red ring where you stood, he lands at 1.3 s. The landing **knocks raised shields aside** (like an axe) and then hits everyone within 3.5 blocks.
- **Death:** 7 s scene. The curse bursts off him at 1.6 s and the texture swaps to the cleansed one at 1.8 s; he opens his visor and speaks at 3.8 s, knights the player at 5 s (second line), then fades in light. **Every player who fought gets their own roll** (`loot_tables/bosses/fallen_paladin.json`): always the **Knight's Seal** and his **Keepsake**, plus gold, emeralds, 40 % a diamond and a 40 % T1 trinket. Advancement `crownfall:fallen_paladin`.
- All numbers are in `config/crownfall-common.toml` under `[fallen_paladin]` and in `docs/balance/bosses.csv`.

## How the batch 1 mobs work (for testers)

- **Shared framework** (`entity/common`): every attack is a `TimedAttack` whose damage lands at the animation's hit time, so dodging the wind-up works. Sword work (Captain's falchion, all Templar swings) glints 3 ticks before the hit and can be parried like the Paladin's: shield raised, facing the attacker, at most 8 ticks before the hit (Vigil Ring: 12).
- **Goblins**: cutters rush and stab; slingers keep 8–12 blocks away; drummers stay back and give goblins within 10 blocks Speed I and Strength I every 2 s. Kill the drummer and every goblin within 16 blocks panics and runs for 6 s.
- **Bandit Captain**: blows the warhorn when the fight starts and again below half health (bandits within 16 get Speed I and Strength I for 10 s). Raising a shield in front of him invites the kick, which knocks the shield aside. Natural spawns bring 2–4 bandits.
- **Cursed Templar**: shieldbearers block hits from the front (hit the side or back, hit right after their swing, or use an axe to stagger them). A parry staggers a templar for 24 ticks and it takes 1.5× damage meanwhile. Half the time a killing blow only collapses it; it rises at half health 5 s later unless you hit the pile.
- **Forest deer**: look up at 16 blocks, bolt at 8 (sneak to get within 3). Graze by day, sleep at night, breed with wheat. **Glowmoths** flutter at night and land to rest.

## Scaling engine

`mobLevel = base(tier) + distance part (Overworld only, capped) + time part (capped) + random + elite bonus`, then HP × `(1 + hpPerLevel × level)`, armor + `armorPerLevel × level`, damage dealt × `(1 + damagePerLevel × level)` (applied in one place, so melee, arrows and explosions all scale). Values: `docs/balance/scaling.csv`; preset and dimension tiers in `config/crownfall-common.toml`.

- **Auto Leveling is in the Phase 2 pack.** So no stat has two owners, the engine switches itself off when Auto Leveling is installed (`scaling.yieldToAutoLeveling = true`). Removing Auto Leveling (or setting that option to false) hands mob stats to this engine.
- Bosses (`#crownfall:scaling_exempt`: Bandit Lord, Fallen Paladin, Ender Dragon, Wither, Warden, Elder Guardian) keep fixed tier stats.
- Bandits are clamped to their level band 4–14 (`scaling.levelBands`).

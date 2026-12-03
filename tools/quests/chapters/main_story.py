from qdsl import *

# ---------------- T0 Prologue ----------------
t0 = chapter("t0", "Prologue: Ashes of Hollowmere", "minecraft:wooden_sword", [
 Q("wake", "A Burned Village", ["You wake in the ashes of a village the kingdom forgot.", "Somewhere a kettle is still singing. Stand up, peasant."], check(), [coins("copper", 3)], after=[], icon="minecraft:campfire"),
 Q("aldric", "Ser Aldric the Grey", ["An old knight leans on a broken spear. \"Rusty, but it'll do,\" he says, and hands you a blade used as a shovel.", "\"Kill three of anything that tries to kill you first. Then we talk.\""], kill("minecraft:zombie", 3), [xpr(30), ritem("minecraft:stone_sword")], icon="minecraft:iron_sword"),
 Q("first_night", "Survive the First Night", ["The dark has teeth in these parts. Hold the line until the sun comes back.", "Aldric snores. You do not."], adv("minecraft:adventure/sleep_in_bed"), [coins("copper", 5), ritem("minecraft:bread", 4)], icon="minecraft:red_bed"),
 Q("tools", "Stone and Splinters", ["A peasant with a pickaxe is worth ten with a prayer.", "Make yourself a proper stone pickaxe."], adv("minecraft:story/upgrade_tools"), [xpr(25)], icon="minecraft:stone_pickaxe"),
 Q("calling", "Choose Your Calling", ["Every hero starts as someone. Pick the folk you are born of, and the calling you will answer to.", "The quest book will remember."], check(), [coins("copper", 5), xpr(40)], icon="minecraft:player_head"),
 Q("dodge", "Roll With It", ["Aldric: \"The ones who die young stand still. Learn to dodge.\"", "Fight a skeleton, and live."], kill("minecraft:skeleton", 3), [xpr(30)], icon="minecraft:bow"),
 Q("hearth", "A Roof Over Your Head", ["A bed, a door, a fire. It is not a castle, but it is yours.", "Sleep through a night under it."], adv("minecraft:adventure/sleep_in_bed"), [crate("crate_t0")], after=["first_night"], icon="minecraft:oak_door"),
 Q("iron", "Iron in the Hands", ["Smelt your first iron. The kingdom was built on it, and unbuilt by it too.", "Aldric looks away when you light the furnace."], adv("minecraft:story/smelt_iron"), [xpr(40)], after=["tools"], icon="minecraft:iron_ingot"),
 Q("waystone_dream", "The Wide World", ["The old roads are overgrown, but they still go somewhere.", "Find a village that still has people in it."], struct("minecraft:village_plains"), [coins("copper", 8)], after=["dodge"], icon="minecraft:map"),
 Q("ready", "Ready for the Road", ["Aldric shoulders his pack. \"Earn your spurs and I'll show you where the shards went.\"", "First, the Bandit Fort to the east. They took everything."], kill("minecraft:creeper", 3), [crate("crate_t0"), xpr(60)], after=["iron", "hearth", "waystone_dream", "calling"], icon="minecraft:golden_boots"),
])

def tier(key, title, icon, prev, T, bossname, bossent, gatestage, quests):
    return chapter(key, title, icon, quests)

# ---------------- T1 Squire ----------------
t1 = chapter("t1", "Chapter I: Squire", "crownfall:squires_spurs", [
 Q("steel", "Squire's Steel", ["Iron is a start. Steel is a promise.", "Bring a good blade to a bad fort."], adv("minecraft:story/obtain_armor"), [xpr(50)], after=["t0:ready"], icon="minecraft:iron_chestplate"),
 Q("goblins", "Warren Pests", ["Goblins have been stealing from the roads again. They carry slings. They have opinions.", "Clear the pests."], kill("crownfall:goblin", 8), [coins("copper", 12), xpr(60)], icon="crownfall:goblin_spawn_egg"),
 Q("scouts", "Bandit Scouts", ["The bandits watch the road. So do you, now.", "Thin out their lookouts before the fort."], kill("crownfall:bandit", 10), [coins("copper", 15), xpr(70)], after=["steel"], icon="crownfall:bandit_spawn_egg"),
 Q("captains", "Cut Off the Head's Hands", ["Aldric: \"A captain is a clever bandit. Kill the clever ones first.\"", "Their captains lead the patrols."], kill("crownfall:bandit_captain", 2), [coins("silver", 1), xpr(90)], after=["scouts"], icon="crownfall:bandit_captain_spawn_egg"),
 Q("fort", "The Bandit Fort", ["Smoke on the horizon, and a banner that used to be a good one.", "Find their fort and stand in its shadow."], struct("crownfall:bandit_fort"), [xpr(80), coins("copper", 20)], after=["scouts"], icon="minecraft:crossbow"),
 Q("prep", "Squire's Preparations", ["The Bandit Lord used to be a knight. He still fights like one.", "Craft your first Squire's Steel set and bring a few friends if you have them."], adv("minecraft:story/enchant_item"), [crate("crate_t1")], after=["captains", "fort"], icon="minecraft:enchanting_table"),
 Q("bandit_lord", "The Bandit Lord", ["He turned to banditry to feed his village. It is not an excuse, but it is a reason.", "Teach him how to lose with dignity."], kill("crownfall:bandit_lord", 1), [crate("boss_t1"), xpr(200)], after=["prep"], size=1.5, icon="crownfall:bandit_lord_spawn_egg"),
 Q("spurs", "Earn Your Spurs", ["The gold spurs clink as you stand. Aldric stares at them a long moment.", "\"Well. Look at that. A squire.\""], [item("crownfall:squires_spurs"), gate(1)], [coins("silver", 2), xpr(150)], after=["bandit_lord"], size=1.25, icon="crownfall:squires_spurs"),
 Q("skill_tree", "The Tree of Many Paths", ["With the Spurs, old skills wake up in you. A tree of them, wide and strange.", "Spend your first skill points. Choose carefully, choose bravely."], check(), [xpr(100)], after=["spurs"], icon="minecraft:oak_sapling"),
 Q("waystones", "The Old Roads Remember", ["Waystones hum as you pass. They know a squire when they feel one.", "Find your first waystone and wake it."], adv("minecraft:adventure/adventuring_time"), [coins("silver", 2), crate("crate_t1")], after=["spurs"], icon="waystones:waystone"),
])

# ---------------- T2 Knight ----------------
t2 = chapter("t2", "Chapter II: Knight", "crownfall:knights_seal", [
 Q("road_north", "The Ruined Cathedral", ["Aldric: \"There was an order here once. Seven hundred knights, and a bell that rang for all of them.\"", "Find the cathedral."], struct("crownfall:ruined_cathedral"), [xpr(100)], after=["t1:spurs"], icon="minecraft:bell"),
 Q("templars", "The Cursed Order", ["Their armor still stands, but the knights inside forgot why.", "Put the cursed templars to rest."], kill("crownfall:cursed_templar", 10), [coins("silver", 2), xpr(120)], icon="crownfall:cursed_templar_spawn_egg"),
 Q("strongholds", "Beneath the Old Stones", ["Every kingdom keeps its secrets deep. Find a stronghold and read its walls.", "Aldric won't come down. \"Bad memories,\" he says."], struct("minecraft:stronghold"), [coins("silver", 2)], after=["road_north"], icon="minecraft:stone_bricks"),
 Q("blocking", "Raise Your Shield", ["The Paladin's lesson is simple: a good shield is a second sword.", "Block, parry, and strike back."], adv("minecraft:adventure/shoot_arrow"), [xpr(80)], after=["templars"], icon="minecraft:shield"),
 Q("knightsteel", "Knightsteel", ["Heavier, truer, and somehow warm to the touch.", "Craft a knightsteel crossbow or shield."], [item("crownfall:knightsteel_shield")], [coins("silver", 2), xpr(90)], after=["blocking"], icon="crownfall:knightsteel_shield"),
 Q("witch", "A Hag in the Mire", ["The swamp has opinions about trespassers, mostly voiced by hags.", "Clear a hag out of the bog."], kill("crownfall:mire_hag", 3), [coins("silver", 2), xpr(100)], after=["templars"], icon="crownfall:mire_hag_spawn_egg"),
 Q("prep", "A Knight's Resolve", ["The Fallen Paladin will not strike first. He is waiting for someone brave enough to ask.", "Gather yourself, then walk in."], adv("minecraft:story/mine_diamond"), [crate("crate_t2")], after=["knightsteel", "strongholds"], icon="minecraft:diamond"),
 Q("fallen_paladin", "The Fallen Paladin", ["He dies thanking you. Aldric bows his head and says nothing at all.", "Break the curse."], kill("crownfall:fallen_paladin", 1), [crate("boss_t2"), xpr(300)], after=["prep"], size=1.5, icon="crownfall:fallen_paladin_spawn_egg"),
 Q("seal", "Arise, Knight", ["The Knight's Seal is warm. \"Seek the Twilight,\" the Paladin whispered, \"and the green kingdom of roots.\"", "You are a Knight now."], [item("crownfall:knights_seal"), gate(2)], [coins("silver", 4), xpr(250)], after=["fallen_paladin"], size=1.25, icon="crownfall:knights_seal"),
 Q("portals", "Doors to Elsewhere", ["Two realms stand open: the Twilight Forest and the Verdant Reach.", "Aldric tightens his belt. \"Don't touch anything glowing.\""], check(), [crate("crate_t2")], after=["seal"], icon="minecraft:ender_pearl"),
])

# ---------------- T3 Templar ----------------
t3 = chapter("t3", "Chapter III: Templar", "crownfall:shard_of_wood", [
 Q("twilight", "Into the Twilight", ["The sun forgets itself here, and the trees remember too much.", "Step through into the Twilight Forest."], dim("twilightforest:twilight_forest"), [xpr(120), coins("silver", 3)], after=["t2:portals"], icon="minecraft:oak_leaves"),
 Q("verdant", "The Verdant Reach", ["The elven kingdom, grown wild. Every leaf is a watcher.", "Cross into the Verdant Reach."], dim("crownfall:verdant_reach"), [xpr(120), coins("silver", 3)], after=["t2:portals"], icon="crownfall:thornling_spawn_egg"),
 Q("thornlings", "Thornlings", ["Small, angry, and made of the forest's grief.", "Cull the thornlings at the roots."], kill("crownfall:thornling", 12), [coins("silver", 3), xpr(120)], after=["verdant"], icon="crownfall:thornling_spawn_egg"),
 Q("elves", "Wild Elves", ["They were rangers once. Now they shoot first.", "Beat back their patrols."], kill("crownfall:wild_elf", 8), [coins("silver", 3), xpr(130)], after=["verdant"], icon="crownfall:wild_elf_spawn_egg"),
 Q("tf_naga", "Twilight Naga", ["Aldric: \"If it hisses, it's fast. If it's big and it hisses, it's very fast.\"", "Defeat the Naga."], kill("twilightforest:naga", 1), [coins("silver", 4), xpr(180)], after=["twilight"], icon="twilightforest:naga_scale"),
 Q("tf_lich", "The Lich Tower", ["Four crowns and a dead king. It's the Lich's tower now.", "End the Lich."], kill("twilightforest:lich", 1), [coins("gold", 1), xpr(220)], after=["tf_naga"], icon="twilightforest:lich_spawn_egg"),
 Q("treants", "Treants of the Court", ["Old guardians, rooted to their grief.", "Fell the treants."], kill("crownfall:treant", 4), [coins("silver", 4), xpr(150)], after=["thornlings", "elves"], icon="crownfall:treant_spawn_egg"),
 Q("prep", "Roots and Reckoning", ["The Thornmother used to teach a girl to name every bird.", "Go prepared. Aldric says to bring fire. You say that sounds cruel."], check(), [crate("crate_t3")], after=["treants"], icon="minecraft:bone_meal"),
 Q("thornmother", "The Thornmother", ["\"Tell her... the starlings came back this year.\"", "Free Lady Maelis of the Sylvan Court."], kill("crownfall:thornmother", 1), [crate("boss_t3"), xpr(400)], after=["prep"], size=1.5, icon="crownfall:thornmother_spawn_egg"),
 Q("shard_wood", "The Shard of Wood", ["The first shard of the shattered Crown is warm and humming. It sounds like a girl laughing, very far away.", "The road to the Nether opens."], [item("crownfall:shard_of_wood"), gate(3)], [coins("gold", 2), xpr(350)], after=["thornmother"], size=1.25, icon="crownfall:shard_of_wood"),
])

# ---------------- T4 Champion ----------------
t4 = chapter("t4", "Chapter IV: Champion", "crownfall:shard_of_fire", [
 Q("nether", "Down Through the Fire", ["The Nether is the kind of place that hates your boots.", "Step through."], dim("minecraft:the_nether"), [xpr(150), coins("silver", 5)], after=["t3:shard_wood"], icon="minecraft:netherrack"),
 Q("fortress", "The Old Fortress", ["Blackstone and old oaths. Somebody built this to keep something in.", "Find a fortress."], struct("minecraft:fortress"), [coins("silver", 5)], after=["nether"], icon="minecraft:nether_bricks"),
 Q("blaze", "Blaze Rods and Bad Ideas", ["You need rods. They need you gone.", "Slay blazes."], kill("minecraft:blaze", 8), [xpr(150)], after=["fortress"], icon="minecraft:blaze_rod"),
 Q("ember", "Emberforge Highlands", ["A mountain kingdom of dwarves, lost and still ringing with hammers.", "Find the Highlands."], dim("crownfall:emberforge_highlands"), [xpr(160), coins("gold", 1)], after=["nether"], icon="crownfall:ember_salamander_spawn_egg"),
 Q("automata", "The Rail-Cart Halls", ["Their automatons still run their old routes, hammering at nothing.", "Break them for good."], kill("crownfall:dwarven_automaton", 10), [coins("gold", 1), xpr(170)], after=["ember"], icon="crownfall:dwarven_automaton_spawn_egg"),
 Q("dwarves", "Deepforge Dwarves", ["Aldric: \"They were proud of their craft. They'd have been proud of you, too.\"", "Hold off the mad deepforge dwarves."], kill("crownfall:deepforge_dwarf", 8), [coins("gold", 1), xpr(170)], after=["ember"], icon="crownfall:deepforge_dwarf_spawn_egg"),
 Q("ignis", "Ignis, the Cursed Knight", ["A stand-in for the road: Cataclysm's fire-knight also guards the next door.", "Either he or the Forgefather will open the way."], kill("cataclysm:ignis", 1), [crate("boss_t4"), xpr(300)], after=["blaze"], optional=True, icon="cataclysm:ignis_spawn_egg"),
 Q("wither", "The Withering", ["The Wither is a lesson. Many learn it only once.", "Defeat it."], kill("minecraft:wither", 1), [coins("gold", 2), xpr(300)], after=["blaze"], optional=True, icon="minecraft:nether_star"),
 Q("forgefather", "Forgefather", ["\"I made it too well. That was always my problem.\"", "Put Brannoc Deepforge to rest."], kill("crownfall:forgefather", 1), [crate("boss_t4"), xpr(500)], after=["automata", "dwarves"], size=1.5, icon="crownfall:forgefather_spawn_egg"),
 Q("shard_fire", "The Shard of Fire", ["A tiny unfinished ring, sized for a child, comes with it. You keep it close.", "The sky realms open."], [item("crownfall:shard_of_fire"), gate(4)], [coins("gold", 3), xpr(450)], after=["forgefather"], size=1.25, icon="crownfall:shard_of_fire"),
])

# ---------------- T5 Paladin ----------------
t5 = chapter("t5", "Chapter V: Paladin", "crownfall:shard_of_water", [
 Q("aether", "Above the Clouds", ["Gold clouds, blue silence. Even Aldric is quiet.", "Rise to the Aether."], dim("aether:the_aether"), [xpr(200), coins("gold", 2)], after=["t4:shard_fire"], icon="aether:blue_aercloud"),
 Q("everbright", "Everbright", ["A sky realm of glass and endless noon.", "Enter Blue Skies' Everbright."], dim("blue_skies:everbright"), [xpr(200)], after=["t4:shard_fire"], icon="blue_skies:everbright_diopside_ore"),
 Q("sunken", "The Sunken Kingdom", ["A capital under the waves, its bells still ringing.", "Dive into the Sunken Kingdom."], dim("crownfall:sunken_kingdom"), [xpr(200), coins("gold", 2)], after=["t4:shard_fire"], icon="crownfall:coral_knight_spawn_egg"),
 Q("wraiths", "Tide-Wraiths", ["Drowned sailors with long memories.", "Dispel the tide-wraiths."], kill("crownfall:tide_wraith", 12), [coins("gold", 2), xpr(220)], after=["sunken"], icon="crownfall:tide_wraith_spawn_egg"),
 Q("coral", "Coral Knights", ["The Admiral's honour guard, grown over with reef.", "Break their line."], kill("crownfall:coral_knight", 8), [coins("gold", 2), xpr(230)], after=["sunken"], icon="crownfall:coral_knight_spawn_egg"),
 Q("slider", "The Slider", ["The Aether's gatekeeper is a block that hates being looked at.", "Smash it."], kill("aether:slider", 1), [coins("gold", 3), xpr(300)], after=["aether"], optional=True, icon="aether:slider_spawn_egg"),
 Q("air", "Breathless", ["The Sunken capital has air pockets, if you know where to swim.", "Find the Pearl of Breath."], item("crownfall:pearl_of_breath"), [xpr(150)], after=["wraiths", "coral"], icon="crownfall:pearl_of_breath"),
 Q("prep", "The Tide Turns", ["The Drowned King promised a girl he would show her the sea.", "Aldric: \"Make sure he knows someone remembers.\""], check(), [crate("crate_t5")], after=["air"], icon="minecraft:heart_of_the_sea"),
 Q("drowned_king", "The Drowned King", ["\"The tide's turning. She'd have loved the tide.\"", "Lay Admiral Corwen Tidesworn to rest."], kill("crownfall:drowned_king", 1), [crate("boss_t5"), xpr(700)], after=["prep"], size=1.5, icon="crownfall:drowned_king_spawn_egg"),
 Q("shard_water", "The Shard of Water", ["A child's drawing of a ship, folded very small, comes with it.", "The deep realms open below."], [item("crownfall:shard_of_water"), gate(5)], [coins("gold", 4), xpr(600)], after=["drowned_king"], size=1.25, icon="crownfall:shard_of_water"),
])

# ---------------- T6 Warlord ----------------
t6 = chapter("t6", "Chapter VI: Warlord", "crownfall:shard_of_stone", [
 Q("otherside", "The Otherside", ["The Deep Dark is quiet in the way a held breath is quiet.", "Cross into the Otherside."], dim("deeperdarker:otherside"), [xpr(250), coins("gold", 3)], after=["t5:shard_water"], icon="minecraft:sculk"),
 Q("undergarden", "The Undergarden", ["Fungus, forgotten gods and blind fish.", "Descend to the Undergarden."], dim("undergarden:undergarden"), [xpr(250), coins("gold", 3)], after=["t5:shard_water"], icon="undergarden:depthrock"),
 Q("necropolis", "The Hollow Necropolis", ["The tomb of all the kings who swore false oaths.", "Aldric insists on coming. He doesn't say why."], dim("crownfall:hollow_necropolis"), [xpr(260), coins("gold", 3)], after=["t5:shard_water"], icon="crownfall:hollow_cultist_spawn_egg"),
 Q("hounds", "Grave Hounds", ["They smell of old iron and older promises.", "Put them down."], kill("crownfall:grave_hound", 12), [coins("gold", 3), xpr(260)], after=["necropolis"], icon="crownfall:grave_hound_spawn_egg"),
 Q("cultists", "Hollow Cultists", ["They chant a king's name that nobody else remembers.", "Silence them."], kill("crownfall:hollow_cultist", 12), [coins("gold", 3), xpr(260)], after=["necropolis"], icon="crownfall:hollow_cultist_spawn_egg"),
 Q("warden", "The Warden", ["You are not supposed to wake this. You will, anyway.", "Slay the Warden."], kill("minecraft:warden", 1), [crate("boss_t6"), xpr(500)], after=["otherside"], optional=True, icon="minecraft:sculk_catalyst"),
 Q("lanterns", "Crypt-Lanterns", ["Little floating lights that lead the careless downward.", "Pop them before they lead you."], kill("crownfall:crypt_lantern", 8), [coins("gold", 3)], after=["hounds", "cultists"], icon="crownfall:crypt_lantern_spawn_egg"),
 Q("hollow_king", "The Hollow King", ["\"Aldric. You came. You always came, in the end.\"", "Ser Hollin the Steadfast waited a very long time."], kill("crownfall:hollow_king", 1), [crate("boss_t6"), xpr(900)], after=["lanterns"], size=1.5, icon="crownfall:hollow_king_spawn_egg"),
 Q("shard_stone", "The Shard of Stone", ["Aldric's old knight's spur, kept all these years by the friend he abandoned.", "He holds it a long time before he lets you hold the shard."], [item("crownfall:shard_of_stone"), gate(6)], [coins("gold", 5), xpr(800)], after=["hollow_king"], size=1.25, icon="crownfall:shard_of_stone"),
 Q("sky", "The Shattered Sky", ["High above, a sky empire still falls, slowly, forever.", "Climb to the Shattered Sky."], dim("crownfall:shattered_sky"), [xpr(300), coins("gold", 4)], after=["shard_stone"], icon="minecraft:elytra"),
])

# ---------------- T7 Crownbearer ----------------
t7 = chapter("t7", "Chapter VII: Crownbearer", "minecraft:dragon_egg", [
 Q("storm", "The Storm Paladin", ["\"I wanted you to be proud of me. That's all it ever was.\"", "Dame Seraphine Vale waits in the citadel above the clouds."], kill("crownfall:storm_paladin", 1), [crate("boss_t6"), xpr(1000)], after=["t6:sky"], size=1.5, icon="minecraft:lightning_rod"),
 Q("sky_shard", "The Shard of Sky", ["Her squire's ribbon, wound once around the shard. Aldric turns away.", "Four shards held. One to go."], item("crownfall:shard_of_sky"), [coins("gold", 6), xpr(800)], after=["storm"], icon="crownfall:shard_of_sky"),
 Q("end", "The End", ["Where the world's edges go to be forgotten.", "Take the stronghold's gate."], dim("minecraft:the_end"), [xpr(400), coins("crown", 1)], after=["sky_shard"], icon="minecraft:end_stone"),
 Q("end_city", "A City at the Edge", ["Purple towers and a ship in the sky. Take what the void left.", "Find an End City."], struct("minecraft:end_city"), [coins("gold", 6)], after=["end"], icon="minecraft:purpur_block"),
 Q("guardian", "Ender Guardian", ["Cataclysm's void-warden doesn't care how many shards you hold.", "Optional, but memorable."], kill("cataclysm:ender_guardian", 1), [crate("boss_t7"), xpr(800)], after=["end_city"], optional=True, icon="cataclysm:ender_guardian_spawn_egg"),
 Q("void_sov", "The Void Sovereign", ["The Emperor's herald waits in the outer islands, holding a door that doesn't lead anywhere.", "Put him down."], kill("crownfall:void_sovereign", 1), [crate("boss_t7"), xpr(1200)], after=["end_city"], optional=True, icon="crownfall:void_sovereign_spawn_egg"),
 Q("dragon", "The Ender Dragon", ["The oldest beast the world has. Aldric nods, once. \"Hit it where it hurts.\"", "Slay the Ender Dragon."], kill("minecraft:ender_dragon", 1), [crate("boss_t7"), xpr(1500)], after=["end_city"], size=1.5, icon="minecraft:dragon_head"),
 Q("heart", "Heart of the End", ["Hewn from the dragon egg, a heart that beats a few seconds behind yours.", "Take it."], [item("crownfall:heart_of_the_end"), gate(7)], [coins("crown", 2), xpr(1200)], after=["dragon"], size=1.25, icon="crownfall:heart_of_the_end"),
 Q("elytra", "Wings at Last", ["You stand on the edge of an End ship and step off.", "The sky is yours."], adv("minecraft:end/elytra"), [coins("gold", 6), xpr(500)], after=["heart"], icon="minecraft:elytra"),
 Q("reforge", "Reforge the Crown", ["Five shards, one heart. The Crown is whole but silent. Inside it, a girl's voice, very far away.", "She says: \"Please hurry.\""], [item("crownfall:shard_of_wood"), item("crownfall:shard_of_fire"), item("crownfall:shard_of_water"), item("crownfall:shard_of_stone"), item("crownfall:shard_of_sky")], [crate("crate_t7"), xpr(1000)], after=["heart"], size=1.25, icon="crownfall:crown_of_dawn"),
])

# ---------------- T8 Legend ----------------
t8 = chapter("t8", "Chapter VIII: Legend", "crownfall:crown_of_dawn", [
 Q("throne_gate", "The Throne Gate", ["Five shards, a heart, and a bad feeling. Assemble the Gate.", "Aldric stands with his back to the arch."], item("crownfall:throne_gate_keystone"), [xpr(1000)], after=["t7:reforge"], icon="crownfall:throne_gate_keystone"),
 Q("last_words", "What Aldric Said", ["\"Go. I have held a door open before. This time I'll do it right.\"", "You do not look back. You do, a little."], check(), [coins("crown", 2)], after=["throne_gate"], icon="minecraft:white_banner"),
 Q("throne_realm", "The Throne Realm", ["A palace where the floors remember.", "Cross the gate."], dim("crownfall:throne_realm"), [coins("crown", 2), xpr(1500)], after=["last_words"], icon="crownfall:hollow_cultist_spawn_egg"),
 Q("host", "The Hollow Host", ["They kneel to a king who isn't there.", "Cut your way through the Host."], kill("crownfall:hollow_soldier", 20), [coins("crown", 3), xpr(1600)], after=["throne_realm"], icon="crownfall:hollow_soldier_spawn_egg"),
 Q("hall", "The Hall of Kings", ["Every throne holds an empty suit of armor.", "Walk the Hall."], struct("crownfall:throne_realm"), [coins("crown", 3)], after=["host"], icon="minecraft:gold_block"),
 Q("emperor", "The Hollow Emperor", ["In his last phase you see Caedmon, just for a moment.", "To end it, you must release Elowen from the Crown."], kill("crownfall:hollow_emperor", 1), [crate("boss_t8"), xpr(5000)], after=["hall"], size=1.5, icon="crownfall:hollow_emperor_spawn_egg"),
 Q("release", "Elowen", ["She laughs once, like the shard did. Caedmon remembers his name, and holds her. Both are gone.", "The Crown is yours."], check(), [coins("crown", 5), xpr(3000)], after=["emperor"], icon="minecraft:amethyst_shard"),
 Q("wear", "Wear the Crown", ["Or set it on the head of a kingdom that doesn't exist yet.", "Choose. Either is allowed."], check(), [crate("crate_t8")], after=["release"], icon="minecraft:golden_helmet"),
 Q("rebuild", "Rebuild", ["The realm is quiet. There is a lot of mending to do.", "Found your own kingdom with the Banner of the Realm."], check(), [coins("crown", 3)], after=["wear"], icon="minecraft:white_banner"),
 Q("ascension", "Ascension", ["The Throne Realm is still there, and now it's taller.", "Begin the climb. There is no top."], check(), [crate("crate_t8"), xpr(2000)], after=["wear"], icon="minecraft:nether_star"),
])

CHAPTERS = [t0, t1, t2, t3, t4, t5, t6, t7, t8]

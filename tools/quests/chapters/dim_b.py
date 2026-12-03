from qdsl import *
from dim_a import D

blue = D("everbright", "Blue Skies: Everbright and Everdawn", "blue_skies:diopside_gem", 5, [
 Q("everbright", "Everbright", ["A sky of blue and bright. No night, only more light.", "Enter Everbright."], dim("blue_skies:everbright"), [xpr(150), coins("gold", 2)], after=[], icon="blue_skies:everbright_portal"),
 Q("summoner", "The Summoner", ["He calls a thousand shadows to every fight.", "Defeat the Summoner."], kill("blue_skies:summoner", 1), [crate("boss_t5"), xpr(300)], icon="blue_skies:summoner_spawn_egg"),
 Q("alchemist", "The Alchemist", ["A brewer who experiments on visitors.", "Defeat the Alchemist."], kill("blue_skies:alchemist", 1), [crate("boss_t5"), xpr(300)], after=["everbright"], icon="blue_skies:alchemist_spawn_egg"),
 Q("everdawn", "Everdawn", ["A twin realm, forever at the edge of dusk.", "Enter Everdawn."], dim("blue_skies:everdawn"), [xpr(180), coins("gold", 2)], after=["t5_gate"], icon="blue_skies:everdawn_portal"),
 Q("crusher", "Starlit Crusher", ["It looks like a boulder with ideas.", "Defeat the Starlit Crusher."], kill("blue_skies:starlit_crusher", 1), [crate("boss_t5"), xpr(350)], after=["everdawn"], icon="blue_skies:starlit_crusher_spawn_egg"),
 Q("arachnarch", "Arachnarch", ["Eight eyes, eight legs and one very long night.", "Defeat the Arachnarch."], kill("blue_skies:arachnarch", 1), [crate("boss_t5"), xpr(350)], after=["everdawn"], icon="blue_skies:arachnarch_spawn_egg"),
])
# gate helper quest (tier 5 stage) used as an anchor
blue["quests"].insert(3, Q("t5_gate", "Beyond the Water", ["Everdawn lies past the Drowned King's shadow.", "Complete the Drowned King's gate to proceed."], gate(5), [xpr(100)], after=["everbright"], icon="crownfall:shard_of_water"))

sunken = D("sunken", "The Sunken Kingdom", "crownfall:sunforged_ingot", 5, [
 Q("enter", "Bells Under the Waves", ["A whole capital, drowned and still ringing.", "Enter the Sunken Kingdom."], dim("crownfall:sunken_kingdom"), [xpr(150), coins("gold", 2)], after=[], icon="minecraft:prismarine_bricks"),
 Q("cathedral", "Coral Cathedral", ["Pews of coral, hymns in bubbles.", "Find a coral cathedral."], struct("crownfall:ruined_cathedral"), [crate("crate_t5")], icon="minecraft:brain_coral_block"),
 Q("airhall", "Air-Pocket Halls", ["A pocket of breath, a table still laid for supper.", "Find an air-pocket hall."], struct("crownfall:drowned_throne"), [coins("gold", 2)], icon="minecraft:glass"),
 Q("lantern", "Lantern-Fish", ["Little lamps in the deep. Tame ones glow warm.", "Catch a lantern-fish."], kill("crownfall:lantern_fish", 5), [xpr(120)], after=["enter"], icon="crownfall:lantern_fish_bucket"),
 Q("wraiths", "Wraith Tides", ["They rise with the tide, and drop with it.", "Slay tide-wraiths."], kill("crownfall:tide_wraith", 15), [xpr(160)], after=["cathedral"], icon="crownfall:tide_wraith_spawn_egg"),
 Q("compass", "The Admiral's Compass", ["It points to a harbour that isn't there any more.", "Find the compass."], item("crownfall:admirals_compass"), [xpr(200)], after=["airhall"], icon="crownfall:admirals_compass"),
 Q("colossus", "The Gilded Colossus", ["A giant of gold and rust. Hit where it glows.", "Defeat the Gilded Colossus (optional)."], kill("crownfall:gilded_colossus", 1), [crate("boss_t5"), xpr(350)], after=["wraiths"], optional=True, icon="crownfall:gilded_colossus_spawn_egg"),
])

other = D("otherside", "The Otherside and the Deep Dark", "minecraft:sculk", 6, [
 Q("enter", "Silence", ["It does not echo. It listens.", "Enter the Otherside."], dim("deeperdarker:otherside"), [xpr(200), coins("gold", 3)], after=[], icon="deeperdarker:echo_log"),
 Q("ancient", "Ancient City", ["Reinforced deepslate and a thousand watchful stones.", "Find an Ancient City."], struct("minecraft:ancient_city"), [crate("crate_t6")], after=[], icon="minecraft:reinforced_deepslate"),
 Q("sculk", "Sculk Hunters", ["Everything here feels you.", "Slay sculk creatures."], kill("deeperdarker:sculk_snapper", 6), [xpr(200)], after=["enter"], icon="minecraft:sculk_sensor"),
 Q("stalker", "The Stalker", ["It knows your name, and says it quietly.", "Defeat the Stalker."], kill("deeperdarker:stalker", 1), [crate("boss_t6"), xpr(400)], after=["sculk"], icon="deeperdarker:stalker_spawn_egg"),
 Q("warden", "The Warden", ["The first thing the dark made.", "Defeat a Warden."], kill("minecraft:warden", 1), [crate("boss_t6"), xpr(500)], after=["ancient"], icon="minecraft:warden_spawn_egg"),
 Q("echo", "Echo Shards", ["The city's memory, in shards.", "Gather echo shards."], item("minecraft:echo_shard", 6), [xpr(150)], after=["ancient"], icon="minecraft:echo_shard"),
])

ug = D("undergarden", "The Undergarden", "undergarden:depthrock", 6, [
 Q("enter", "Fungus Skies", ["No sun, only bright mushrooms.", "Enter the Undergarden."], dim("undergarden:undergarden"), [xpr(200), coins("gold", 3)], after=[], icon="undergarden:catalyst"),
 Q("rotwalkers", "Rotwalkers", ["Slow, soft and very patient.", "Slay rotwalkers."], kill("undergarden:rotwalker", 10), [xpr(150)], icon="undergarden:rotwalker_spawn_egg"),
 Q("scintling", "Scintlings", ["They glow, then they bite.", "Slay scintlings."], kill("undergarden:scintling", 6), [xpr(150)], icon="undergarden:scintling_spawn_egg"),
 Q("masticator", "The Muncher", ["A mouth with legs. Run.", "Defeat a Muncher."], kill("undergarden:muncher", 1), [crate("crate_t6"), xpr(250)], after=["rotwalkers"], icon="undergarden:muncher_spawn_egg"),
 Q("guardian", "Forgotten Guardian", ["It guards the oldest door.", "Defeat the Forgotten Guardian."], kill("undergarden:forgotten_guardian", 1), [crate("boss_t6"), xpr(400)], after=["masticator", "scintling"], icon="undergarden:forgotten_guardian_spawn_egg"),
 Q("catacombs", "The Catacombs", ["Long dead, still keeping house.", "Find a catacomb."], struct("undergarden:catacombs"), [crate("crate_t6")], after=["enter"], icon="undergarden:forgotten_block"),
])

necro = D("necropolis", "The Hollow Necropolis", "crownfall:kings_grave_coin", 6, [
 Q("enter", "The Tomb of Kings", ["A city of the dead, built for kings who swore false.", "Enter the Hollow Necropolis."], dim("crownfall:hollow_necropolis"), [xpr(250), coins("gold", 3)], after=[], icon="minecraft:soul_lantern"),
 Q("crypt", "The Kings' Crypt", ["Each coffin has a name. Most are scratched out.", "Find a crypt."], struct("crownfall:necropolis"), [crate("crate_t6")], icon="minecraft:deepslate_bricks"),
 Q("hounds", "Bone Hounds", ["Loyal to the end, which is now.", "Slay grave hounds."], kill("crownfall:grave_hound", 15), [xpr(200)], after=["enter"], icon="crownfall:grave_hound_spawn_egg"),
 Q("cultists", "Cultists", ["Chanting a name no one else remembers.", "Slay hollow cultists."], kill("crownfall:hollow_cultist", 15), [xpr(200)], after=["enter"], icon="crownfall:hollow_cultist_spawn_egg"),
 Q("lanterns", "Lamps for the Dead", ["They light the way down.", "Slay crypt-lanterns."], kill("crownfall:crypt_lantern", 10), [coins("gold", 3)], after=["crypt"], icon="crownfall:crypt_lantern_spawn_egg"),
 Q("coin", "A Grave Coin", ["The ferryman's fee. Keep it close.", "Find a king's grave coin."], item("crownfall:kings_grave_coin"), [xpr(250)], after=["lanterns"], icon="crownfall:kings_grave_coin"),
 Q("king", "The King Below", ["He's been waiting since before the Emperor.", "Defeat the Hollow King."], kill("crownfall:hollow_king", 1), [crate("boss_t6"), xpr(500)], after=["hounds", "cultists", "coin"], icon="crownfall:hollow_king_spawn_egg"),
])

sky = D("shattered_sky", "The Shattered Sky", "minecraft:elytra", 6, [
 Q("enter", "Fallen Heavens", ["An empire of islands, still falling.", "Enter the Shattered Sky."], dim("crownfall:shattered_sky"), [xpr(300), coins("gold", 4)], after=[], icon="minecraft:white_wool"),
 Q("ruins", "Sky Ruins", ["Marble bridges between nothing and nothing.", "Find sky ruins."], struct("crownfall:storm_citadel"), [crate("crate_t6")], icon="minecraft:quartz_pillar"),
 Q("harpies", "Sky Harpies", ["Screech, swoop, regret.", "Slay sky harpies."], kill("crownfall:sky_harpy", 12), [xpr(220)], after=["enter"], icon="crownfall:sky_harpy_spawn_egg"),
 Q("storm_el", "Storm Elementals", ["Lightning with a grudge.", "Slay storm elementals."], kill("crownfall:storm_elemental", 10), [xpr(250)], after=["harpies"], icon="crownfall:storm_elemental_spawn_egg"),
 Q("whale", "Sky Whales", ["Gentle, huge and lonely. Don't hit them.", "Find a sky whale."], check(), [xpr(100)], after=["enter"], optional=True, icon="minecraft:cod_bucket"),
 Q("citadel", "The Storm Citadel", ["Her fortress of thunder.", "Find the citadel."], struct("crownfall:storm_citadel"), [crate("crate_t6")], after=["ruins"], icon="minecraft:lightning_rod"),
 Q("paladin", "The Storm Paladin", ["\"I wanted you to be proud of me.\"", "Defeat Dame Seraphine."], kill("crownfall:storm_paladin", 1), [crate("boss_t6"), xpr(600)], after=["citadel", "storm_el"], icon="crownfall:storm_paladin_spawn_egg"),
])

end = D("end", "The End", "minecraft:end_stone", 7, [
 Q("enter", "Where the World Ends", ["It ends here. Probably.", "Enter the End."], dim("minecraft:the_end"), [xpr(300), coins("crown", 1)], after=[], icon="minecraft:end_portal_frame"),
 Q("dragon", "The Ender Dragon", ["The island is hers. Not for long.", "Defeat the Ender Dragon."], kill("minecraft:ender_dragon", 1), [crate("boss_t7"), xpr(800)], icon="minecraft:dragon_egg"),
 Q("city", "End Cities", ["Purple towers, hungry shulkers.", "Find an End City."], struct("minecraft:end_city"), [crate("crate_t7")], after=["dragon"], icon="minecraft:purpur_block"),
 Q("shulker", "Shulker Shells", ["The shells open more than they close.", "Slay shulkers."], kill("minecraft:shulker", 8), [coins("crown", 1)], after=["city"], icon="minecraft:shulker_shell"),
 Q("outer", "Outer Islands", ["Past the gateway: stranger islands, stranger things.", "Visit the outer islands."], biome("minecraft:end_highlands"), [xpr(250)], after=["dragon"], icon="minecraft:chorus_flower"),
 Q("sov", "The Void Sovereign", ["The herald of the Emperor holds an empty door open.", "Defeat the Void Sovereign (optional)."], kill("crownfall:void_sovereign", 1), [crate("boss_t7"), xpr(1000)], after=["outer"], optional=True, icon="crownfall:void_sovereign_spawn_egg"),
])

throne = D("throne", "The Throne Realm", "crownfall:crown_of_dawn", 8, [
 Q("enter", "The Final Door", ["The Throne Gate, open at last.", "Enter the Throne Realm."], dim("crownfall:throne_realm"), [xpr(500), coins("crown", 2)], after=[], icon="crownfall:throne_gate_keystone"),
 Q("host", "The Hollow Host", ["A legion that doesn't know it's dead.", "Slay hollow knights."], kill("crownfall:hollow_soldier", 30), [coins("crown", 2), xpr(500)], icon="crownfall:hollow_soldier_spawn_egg"),
 Q("squires", "Hollow Squires", ["They carried a king's shield and never put it down.", "Slay hollow squires."], kill("crownfall:hollow_soldier", 20), [coins("crown", 2)], icon="crownfall:hollow_soldier_spawn_egg"),
 Q("hall", "Hall of Kings", ["Empty thrones in a row.", "Find the hall."], struct("crownfall:throne_realm"), [crate("crate_t8")], after=["host"], icon="minecraft:gold_block"),
 Q("emperor", "The Emperor Falls", ["He was a father first.", "Defeat the Hollow Emperor."], kill("crownfall:hollow_emperor", 1), [crate("boss_t8"), xpr(2500)], after=["hall", "squires"], icon="crownfall:hollow_emperor_spawn_egg"),
 Q("ascend", "Ascend", ["The Throne Realm rises again. Climb.", "Begin the Ascension."], check(), [crate("crate_t8")], after=["emperor"], icon="minecraft:nether_star"),
])

bumble = D("bumblezone", "The Bumblezone", "minecraft:honeycomb_block", 3, [
 Q("enter", "A Hive Beyond", ["Humming, sticky, safe-ish.", "Enter the Bumblezone."], dim("the_bumblezone:the_bumblezone"), [xpr(100), coins("silver", 2)], after=[], icon="minecraft:honey_bottle"),
 Q("bees", "Sweet Business", ["The bees will tolerate you. Barely.", "Slay hostile bees (if any)."], kill("minecraft:bee", 3), [coins("silver", 1)], icon="minecraft:honeycomb"),
 Q("queen", "Royal Jelly", ["The queen shares only with the worthy.", "Find the hive's royal jelly."], item("the_bumblezone:royal_jelly_bottle"), [xpr(120)], icon="the_bumblezone:royal_jelly_bottle"),
 Q("spider", "Spider Infested Cave", ["Webs and honey. Messy.", "Find a cave of spiders."], kill("minecraft:cave_spider", 10), [xpr(100)], after=["enter"], icon="minecraft:cobweb"),
])
CHAPTERS = [blue, sunken, other, ug, necro, sky, end, throne, bumble]

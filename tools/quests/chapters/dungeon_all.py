from qdsl import *

def mk(chkey, title, icon, T, rows):
    qs = []
    for i, (k, name, flav, st, extra) in enumerate(rows):
        tasks = [struct(st)]
        if extra: tasks.append(extra)
        qs.append(Q(k, name, [flav, "Find it, clear it, loot it."], tasks, [crate("crate_t%d" % T), xpr(40 + 25 * T)], after=[] if i == 0 else [rows[0][0]], icon=icon))
    return chapter(chkey, title, icon, qs)

t1 = mk("g_t1", "Delving I: Ruins and Camps", "minecraft:iron_pickaxe", 1, [
 ("fort", "Bandit Forts", "Smoke, stakes, a banner nobody wants.", "crownfall:bandit_fort", kill("crownfall:bandit", 6)),
 ("warren", "Goblin Warrens", "Little tunnels, little knives.", "crownfall:goblin_warren", kill("crownfall:goblin", 8)),
 ("watch", "Watchtower Chains", "A chain of towers that warns nobody.", "crownfall:watchtower_chain", kill("crownfall:bandit_captain", 1)),
 ("skeleton", "Skeleton Dungeons", "Rattling in the dark.", "betterdungeons:skeleton_dungeon", kill("minecraft:skeleton", 8)),
 ("zombie", "Zombie Dungeons", "Slow, soft and persistent.", "betterdungeons:zombie_dungeon", kill("minecraft:zombie", 8)),
 ("spider", "Spider Dungeons", "Webs in every corner.", "betterdungeons:spider_dungeon", kill("minecraft:spider", 8)),
 ("mine", "Mineshafts", "A shaft, a torch, a bad idea.", "bettermineshafts:mineshaft", None),
 ("village_tower", "Illager Watchtowers", "They watch, and they wait.", "dungeons_arise:illager_fort", kill("minecraft:vindicator", 4)),
 ("shipwreck", "Shipwrecks", "A ship that gave up on the sea.", "minecraft:shipwreck", None),
 ("buried", "Buried Treasure", "X marks nothing on your map, so dig.", "minecraft:buried_treasure", None),
])
t2 = mk("g_t2", "Delving II: Keeps and Crypts", "minecraft:stone_bricks", 2, [
 ("cathedral", "Ruined Cathedral", "A seven-hundred-knight order, silent.", "crownfall:ruined_cathedral", kill("crownfall:cursed_templar", 6)),
 ("keep", "Knight Order Keeps", "Banner-hung halls of a forgotten order.", "crownfall:knight_order_keep", kill("crownfall:cursed_templar", 4)),
 ("sunken_crypt", "Sunken Crypts", "Wet stone and old promises.", "crownfall:sunken_crypt", None),
 ("hut", "Mire Witch Huts", "The hag is at home.", "crownfall:mire_witch_hut", kill("crownfall:mire_hag", 1)),
 ("stronghold", "Strongholds", "Where the portal waits.", "betterstrongholds:stronghold", None),
 ("desert", "Desert Temples", "Pressure plates, patient sand.", "betterdeserttemples:desert_temple", None),
 ("jungle", "Jungle Temples", "Roots and riddles.", "betterjungletemples:jungle_temple", None),
 ("witch", "Witch Huts", "Cauldrons and bad reviews.", "minecraft:swamp_hut", kill("minecraft:witch", 1)),
 ("igloo", "Igloo Cellars", "Warm inside, if you ignore the lab.", "minecraft:igloo", None),
 ("outpost", "Pillager Outposts", "Crossbows, cages and captains.", "minecraft:pillager_outpost", kill("minecraft:pillager", 8)),
])
t3 = mk("g_t3", "Delving III: Mega-Dungeons", "minecraft:chiseled_stone_bricks", 3, [
 ("mansion", "Woodland Mansions", "Illagers at tea.", "minecraft:mansion", kill("minecraft:evoker", 2)),
 ("monument", "Ocean Monuments", "Elders, sponges, and wet feet.", "minecraft:monument", kill("minecraft:guardian", 6)),
 ("tf_hill", "Hollow Hills", "Mounds in the Twilight.", "twilightforest:hollow_hill", None),
 ("tf_naga", "Naga Courtyards", "A serpent's yard.", "twilightforest:naga_courtyard", None),
 ("tf_lich", "Lich Towers", "A tower of four crowns.", "twilightforest:lich_tower", None),
 ("canopy", "Verdant Canopy", "Elven halls in the leaves.", "crownfall:canopy_ruins", None),
 ("root", "Root Tunnels", "Eaten by the forest.", "crownfall:root_tunnel", None),
 ("bastion_o", "Illager Forts", "A fort the size of a village.", "dungeons_arise:illager_fort", kill("minecraft:vindicator", 10)),
 ("shiverstone", "Shiverstone Citadel", "Cold and old.", "dungeons_arise:shiverstone_citadel", None),
 ("heavenly", "Heavenly Challenger", "A tower in the clouds.", "dungeons_arise:heavenly_challenger", None),
])
t4 = mk("g_t4", "Delving IV: Fire and Forge", "minecraft:blackstone", 4, [
 ("rails", "Rail-Cart Dungeons", "Mine carts with grudges.", "crownfall:rail_cart_dungeon", kill("crownfall:dwarven_automaton", 6)),
 ("basalt", "Basalt Cities", "Empty streets, lit windows.", "crownfall:basalt_city", kill("crownfall:deepforge_dwarf", 6)),
 ("fortress", "Nether Fortresses", "Bricks and blazes.", "minecraft:fortress", kill("minecraft:blaze", 6)),
 ("bastion", "Bastions", "Gold and piglins.", "minecraft:bastion_remnant", kill("minecraft:piglin_brute", 4)),
 ("ruined_n", "Ruined Nether Portals", "Someone left in a hurry.", "minecraft:ruined_portal_nether", None),
 ("mns", "Nether Strongholds", "Moog's nether fortress.", "mns_moogs_nether_structures:nether_stronghold", None),
 ("monstrosity", "Soul Forges", "Netherite Monstrosity's lair.", "cataclysm:soul_black_smith", None),
 ("incendium", "Incendium Castles", "A castle of fire.", "incendium:nether_castle", None),
])
t5 = mk("g_t5", "Delving V: Sky and Sea", "minecraft:prismarine_bricks", 5, [
 ("bronze", "Bronze Dungeons", "The Aether's lowest vault.", "aether:bronze_dungeon", kill("aether:mimic", 3)),
 ("silver", "Silver Dungeons", "Valkyrie halls.", "aether:silver_dungeon", None),
 ("gold", "Gold Dungeons", "The Sun Spirit's shrine.", "aether:gold_dungeon", None),
 ("everbright_d", "Everbright Dungeons", "Blue Skies' sky ruins.", "blue_skies:summoner_house", None),
 ("coral", "Coral Cathedrals", "A cathedral grown by the tide.", "crownfall:coral_cathedral", kill("crownfall:coral_knight", 6)),
 ("air", "Air-Pocket Halls", "Dry rooms under the sea.", "crownfall:air_pocket_hall", kill("crownfall:tide_wraith", 6)),
 ("leviathan", "Leviathan's Abyss", "The deep sea's throne.", "cataclysm:sunken_city", None),
 ("frozen", "Frozen Ships", "Aquamirae's ghost pirates.", "aquamirae:ship", None),
])
t6 = mk("g_t6", "Delving VI: Deep and Dark", "minecraft:deepslate_bricks", 6, [
 ("ancient", "Ancient Cities", "Quiet, quiet, quiet.", "minecraft:ancient_city", kill("minecraft:warden", 1)),
 ("crypt", "Kings' Crypts", "The kings of false oaths.", "crownfall:kings_crypt", kill("crownfall:hollow_cultist", 8)),
 ("catacombs", "Undergarden Catacombs", "Old and soft.", "undergarden:catacombs", None),
 ("sky_ruins", "Sky Ruins", "Marble over nothing.", "crownfall:sky_ruins", kill("crownfall:sky_harpy", 6)),
 ("citadel", "Storm Citadel", "Thunder in the walls.", "crownfall:storm_citadel", None),
 ("end_city", "End Cities", "Purple, tall, shulked.", "minecraft:end_city", kill("minecraft:shulker", 6)),
 ("throne_hall", "Hall of Kings", "Empty thrones in a row.", "crownfall:throne_hall", kill("crownfall:hollow_knight", 10)),
 ("outer_end", "Outer End Ruins", "Where the Void Sovereign waits.", "moogs_end_structures:end_ruins", None),
])
CHAPTERS = [t1, t2, t3, t4, t5, t6]

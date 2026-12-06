from qdsl import *

def seq(key, title, icon, rows, pre):
    qs = []
    for i, r in enumerate(rows):
        k, name, flav, goal, rew = r
        qs.append(Q(k, name, flav, goal, rew, after=[] if i == 0 else None, icon=icon if i == 0 else None))
    return chapter(pre + key, title, icon, qs)

K = [
 ("banner", "The Banner of the Realm", ["Plant the banner on bare ground, and call it home.", "Aldric: \"Every kingdom starts with a flag and a lie.\"", "&eCraft it:&f a blue banner, a gold ingot and an emerald."], item("crownfall:banner_of_the_realm_item"), [coins("silver", 1), xpr(60)]),
 ("hall", "Raise a Town Hall", ["A hall with a roof is a promise.", "Place a Town Hall."], item("minecolonies:blockhuttownhall"), [coins("silver", 2), xpr(80)]),
 ("builder", "A Builder's Hut", ["Every town needs hammers.", "Place a Builder's Hut."], item("minecolonies:blockhutbuilder"), [xpr(60)]),
 ("citizen", "First Citizens", ["They arrive hungry and hopeful.", "Hire your first citizens."], check(), [coins("silver", 2)]),
 ("farm", "A Fed Town", ["A kingdom marches on its stomach.", "Place a Farmer's Hut."], item("minecolonies:blockhutfarmer"), [xpr(60)]),
 ("ware", "The Warehouse", ["Shelves for everything.", "Place a Warehouse."], item("minecolonies:blockhutwarehouse"), [coins("silver", 2)]),
 ("guard", "Hire a Guard", ["The night is long, the walls short.", "Place a Guard Tower."], item("minecolonies:blockhutguardtower"), [xpr(80)]),
 ("barracks", "A Barracks", ["A roof for those who hold the line.", "Place a Barracks."], item("minecolonies:blockhutbarracks"), [crate("crate_t2")]),
 ("raid1", "The First Raid", ["They come at dusk, with torches.", "Defeat raiders attacking your colony."], kill("minecolonies:barbarian", 10), [crate("crate_t2"), xpr(150)]),
 ("raid2", "Archers on the Wall", ["Drive off the archers on the ridge.", "Defeat archer raiders."], kill("minecolonies:archerbarbarian", 10), [coins("silver", 3), xpr(150)]),
 ("raid3", "The Chieftain", ["He bellows. You bellow louder.", "Defeat the raider chief."], kill("minecolonies:chiefbarbarian", 2), [crate("crate_t3"), xpr(200)]),
 ("pirates", "Pirate Season", ["The sea sends trouble to those who build near it.", "Defeat pirates."], kill("minecolonies:pirate", 10), [coins("gold", 1)]),
 ("recruit", "Sworn Swords", ["Recruits don't ask why; they ask where.", "Recruit a soldier."], check(), [coins("silver", 2)]),
 ("archers", "Bowmen of the Banner", ["Rows of arrows are a language.", "Recruit a bowman."], check(), [coins("silver", 2)]),
 ("shield", "Shield Wall", ["A wall of oak and iron.", "Recruit a shieldman."], check(), [coins("silver", 2)]),
 ("cavalry", "Cavalry Charge", ["Pennons, hoofbeats, thunder.", "Recruit a horseman."], check(), [coins("silver", 3)]),
 ("lancer", "The Lance Line", ["Spears set, courage high.", "Recruit a nomad."], check(), [coins("silver", 3)]),
 ("hundred", "A Hundred Swords", ["A hundred people believe in your banner.", "Reach a hundred citizens or recruits."], check(), [crate("crate_t4"), xpr(250)]),
 ("fort", "A Fort", ["Walls, a gate, and a flag that actually means something.", "Place twenty hut buildings."], check(), [crate("crate_t3")]),
 ("siege", "Siege Warlord", ["He comes for every kingdom that grows too proud.", "Repel the Siege Warlord."], kill("crownfall:siege_warlord", 1), [crate("boss_t5"), xpr(800)]),
 ("siege_asc", "Siege Ascended", ["He is back, and he brought friends.", "Repel the ascended Siege Warlord."], kill("crownfall:siege_warlord", 1), [crate("boss_t6"), coins("crown", 1)]),
 ("inn", "The Tavern", ["Songs make a town.", "Place a tavern."], item("minecolonies:blockhuttavern"), [coins("silver", 3)]),
 ("hospital", "The Hospital", ["Cleric's blessings, nurse's patience.", "Place a hospital."], item("minecolonies:blockhuthospital"), [coins("silver", 3)]),
 ("library", "The Library", ["A town that reads is a town that grows.", "Place a library."], item("minecolonies:blockhutlibrary"), [coins("silver", 3)]),
 ("school", "The School", ["Teach the children the old songs.", "Place a school."], item("minecolonies:blockhutschool"), [coins("silver", 3)]),
 ("mine", "A Miner's Hut", ["Deep seams, deep pride.", "Place a Miner's Hut."], item("minecolonies:blockhutminer"), [coins("silver", 3)]),
 ("smithy", "The Blacksmith", ["Anvils for the town.", "Place a blacksmith."], item("minecolonies:blockhutblacksmith"), [coins("silver", 3)]),
 ("home", "Home at Last", ["You sit on the town hall steps. Somewhere, a kettle is singing.", "Live in your kingdom for a while (play three hours)."], stat("minecraft:play_time", 216000), [crate("crate_t4"), xpr(200)]),
 ("crown", "A Crown for the Realm", ["The Crown can sit on your head, or on your kingdom's.", "Place the Crown in your throne room."], check(), [crate("crate_t8")]),
]
kingdom = seq("kingdom", "Your Kingdom", "minecraft:white_banner", K, "k_")
kingdom["quests"][3].after = ["hall"]; kingdom["quests"][4].after = ["hall"]; kingdom["quests"][5].after = ["hall"]; kingdom["quests"][6].after = ["hall"]
for i in (8, 9, 10, 11): kingdom["quests"][i].after = ["guard"]
for i in (12, 13, 14, 15, 16): kingdom["quests"][i].after = ["barracks"]
for i in (21, 22, 23, 24, 25, 26): kingdom["quests"][i].after = ["warehouse" if False else "ware"]
kingdom["quests"][17].after = ["recruit", "archers", "shield", "cavalry", "lancer"]
kingdom["quests"][18].after = ["hall"]; kingdom["quests"][19].after = ["raid3"]; kingdom["quests"][20].after = ["siege"]
kingdom["quests"][27].after = ["inn", "hospital"]; kingdom["quests"][28].after = ["home"]

CHAPTERS = [kingdom]

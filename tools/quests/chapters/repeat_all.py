from qdsl import *

# ---------- Repeatables ----------
DAY, WEEK = 1728000, 12096000
RP = [
 ("elites1", "Squire's Patrol", "Clear a patrol of bandits for the board.", kill("crownfall:bandit", 15), 1, DAY),
 ("elites2", "Knight's Patrol", "Cursed templars never quite stop.", kill("crownfall:cursed_templar", 15), 2, DAY),
 ("elites3", "Templar's Patrol", "The thornlings grow back.", kill("crownfall:thornling", 20), 3, DAY),
 ("elites4", "Champion's Patrol", "Automatons hammering at nothing, again.", kill("crownfall:dwarven_automaton", 20), 4, DAY),
 ("elites5", "Paladin's Patrol", "Tide-wraiths rise with each tide.", kill("crownfall:tide_wraith", 20), 5, DAY),
 ("elites6", "Warlord's Patrol", "Hollow cultists, again and again.", kill("crownfall:hollow_cultist", 25), 6, DAY),
 ("elites7", "Crownbearer's Patrol", "The void shifts its shulkers.", kill("minecraft:shulker", 20), 7, DAY),
 ("elites8", "Legend's Patrol", "The Host never rests.", kill("crownfall:hollow_soldier", 30), 8, DAY),
 ("hunt_t3", "Mire Hunt", "The hags keep multiplying.", kill("crownfall:mire_hag", 8), 3, WEEK),
 ("hunt_t4", "Ember Hunt", "The salamanders get bolder.", kill("crownfall:ember_salamander", 20), 4, WEEK),
 ("hunt_t5", "Coral Hunt", "Clear the coral knights.", kill("crownfall:coral_knight", 15), 5, WEEK),
 ("hunt_t6", "Hound Hunt", "Grave hounds gather.", kill("crownfall:grave_hound", 25), 6, WEEK),
 ("boss_w1", "Weekly Boss: Bandit Lord", "He's back, and meaner.", kill("crownfall:bandit_lord", 1), 1, WEEK),
 ("boss_w2", "Weekly Boss: Fallen Paladin", "The cathedral again.", kill("crownfall:fallen_paladin", 1), 2, WEEK),
 ("boss_w3", "Weekly Boss: Witch-Queen", "The mire deepens.", kill("crownfall:witch_queen", 1), 3, WEEK),
 ("boss_w4", "Weekly Boss: Forgefather", "The forge relights.", kill("crownfall:forgefather", 1), 4, WEEK),
 ("boss_w5", "Weekly Boss: Gilded Colossus", "It looks freshly polished.", kill("crownfall:gilded_colossus", 1), 5, WEEK),
 ("boss_w6", "Weekly Boss: Hollow King", "He waits for Aldric.", kill("crownfall:hollow_king", 1), 6, WEEK),
 ("siege_w", "Siege Defence", "The Siege Warlord marches on your walls.", kill("crownfall:siege_warlord", 1), 5, WEEK),
 ("deliver", "Deliver the Goods", "Trader on the road needs bread.", item("minecraft:bread", 16), 0, DAY),
 ("deliver2", "Smith's Order", "The smith needs iron.", item("minecraft:iron_ingot", 16), 1, DAY),
]
rq = []
for k, n, f, g, T, cd in RP:
    rq.append(Q(k, n, [f, "Repeatable. Resets %s." % ("daily" if cd == DAY else "weekly")], g, [crate("crate_t%d" % T), coins("copper" if T < 2 else "silver" if T < 5 else "gold", 3 + T)], after=[], repeat=cd, icon="minecraft:clock"))
repeat = chapter("rp_board", "The Bounty Board", "minecraft:clock", rq)
CHAPTERS = [repeat]

from qdsl import *

def path(key, tier_n, tier, nxt, place_, how, gear, check_task, rewards, prev, icon):
    return Q(key, "You Are Here: %s" % tier, [
        "&6You are here: &f%s (Tier %d)" % (tier, tier_n),
        "&6Next: &f%s at &e%s&f." % (nxt, place_),
        "&6How to find it: &f%s" % how,
        tip("Recommended: " + gear),
        "&7Unsure? Right-click Ser Aldric: he prints the next step. Done when the gate opens."],
        check_task, rewards, after=[prev] if prev else [], icon=icon,
        sub="Next: %s" % nxt)

P = [
 path("p0", 0, "Peasant", "defeat the Bandit Lord", "the Bandit Fort", "Finish the 'Ser Aldric' quest: its reward is a map to the nearest Bandit Fort (a wooden palisade in plains and forests, usually a few hundred blocks out).", "level 8-12, full iron, shield, food. See 'Prepare for the Bandit Lord'.", gate(1), [coins("copper", 8)], None, "minecraft:campfire"),
 path("p1", 1, "Squire", "defeat the Fallen Paladin", "the Ruined Cathedral", "The Bandit Lord quest gives you a map to the cathedral. Cursed templars and a Knight Order Keep stand near it.", "level 15-20, full Squire's Steel, longsword or mace and shield.", gate(2), [coins("silver", 2)], "p0", "crownfall:squires_spurs"),
 path("p2", 2, "Knight", "defeat the Thornmother", "the Verdant Reach (Heartwood Glade)", "Use the Knight's Seal to open the Verdant Reach (see 'Doors to Elsewhere'). Follow thornlings and treants to the largest tree. The Twilight Forest next door has optional bosses.", "level 25-30, full Knightsteel or Twilight gear.", gate(3), [coins("silver", 3)], "p1", "crownfall:knights_seal"),
 path("p3", 3, "Templar", "defeat the Forgefather", "the Emberforge Highlands (the Great Forge)", "Take the Nether portal, then find the Emberforge Highlands. Dwarven automatons and deepforge dwarves guard the forge.", "level 40-46, full Emberforged Steel, fire resistance potions.", gate(4), [coins("gold", 1)], "p2", "crownfall:shard_of_wood"),
 path("p4", 4, "Champion", "defeat the Drowned King", "the Sunken Kingdom (the Drowned Throne)", "Enter the Sunken Kingdom, find a Pearl of Breath and follow the drowned barracks down to the throne.", "level 52-58, full Sunforged, water breathing.", gate(5), [coins("gold", 2)], "p3", "crownfall:shard_of_fire"),
 path("p5", 5, "Paladin", "defeat the Hollow King", "the Hollow Necropolis", "Cross into the Hollow Necropolis. Grave hounds, cultists and crypt-lanterns lead to the Hollow King's crypt.", "level 64-70, full Abyssal Iron, torches and night vision.", gate(6), [coins("gold", 3)], "p4", "crownfall:shard_of_water"),
 path("p6", 6, "Warlord", "defeat the Storm Paladin, then the Ender Dragon", "the Storm Citadel in the Shattered Sky, then the End", "Climb to the Shattered Sky and cross the floating isles to the citadel. Then take the stronghold to the End.", "level 70-85, Crownsteel, slow falling and ender pearls.", gate(7), [coins("gold", 4)], "p5", "crownfall:shard_of_stone"),
 path("p7", 7, "Crownbearer", "defeat the Hollow Emperor", "the Throne Realm", "Reforge the Crown with all five shards and the Heart of the End, assemble the Throne Gate and cross it.", "level 92-100, full Eternium and as many friends as you can bring.", gate(8), [coins("crown", 2)], "p6", "crownfall:heart_of_the_end"),
 path("p8", 8, "Legend", "climb the Ascension", "the Throne Realm floors", "Return to the Throne Realm and keep climbing. There is no top. You may also rebuild your kingdom.", "everything you own, and a party.", check(), [coins("crown", 3), xpr(1000)], "p7", "crownfall:crown_of_dawn"),
]
spine = chapter("path", "Your Path", "minecraft:compass", P,
                subtitle=["One quest per tier: where you are, where to go, what to do."])
CHAPTERS = [spine]

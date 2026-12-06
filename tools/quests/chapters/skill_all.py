from qdsl import *

def S(key, title, icon, rows):
    qs = []
    for i, (k, name, flav, goal, tier) in enumerate(rows):
        qs.append(Q(k, name, flav if isinstance(flav, list) else [flav], goal, [crate("crate_t%d" % tier), xpr(30 + 20 * tier)] if i % 3 == 2 else [coins("copper" if tier < 2 else "silver", 4 + 2 * tier), xpr(30 + 20 * tier)], after=[] if i == 0 else [rows[0][0]], icon=icon))  # side goals: each only needs the first (hard advancements no longer block the rest)
    return chapter("s_" + key, title, icon, qs)

cook = S("cooking", "Cooking and the Hearth", "farmersdelight:cooking_pot", [
 ("pot", "The Cooking Pot", ["A warm meal is half a victory.", "Place a cooking pot."], item("farmersdelight:cooking_pot"), 0),
 ("stew", "Hearty Stew", ["Aldric: \"Soup first, heroics second.\"", "Make a stew or soup."], item("minecraft:mushroom_stew"), 0),
 ("balanced", "A Balanced Diet", ["Variety is the spice of survival.", "Eat everything edible."], adv("minecraft:husbandry/balanced_diet"), 3),
 ("bake", "Bread and Bakery", ["Loaves, pastries, a little pride.", "Bake a cake."], item("minecraft:cake"), 1),
 ("feast", "A Feast Fit for Squires", ["A table set, a story told.", "Cook a feast."], item("farmersdelight:roast_chicken"), 2),
 ("brew", "Brewer's Cheer", ["Ale and mead for the weary.", "Brew your first potion of anything."], adv("minecraft:nether/brew_potion"), 2),
 ("catalog", "The Cook's Collection", ["Every dish a memory.", "Craft a bowl of rabbit stew."], item("minecraft:rabbit_stew"), 2),
])
smith = S("smithing", "Smithing and the Forge", "minecraft:anvil", [
 ("anvil", "The Forge", ["Hammers sing better than swords.", "Smelt iron."], adv("minecraft:story/smelt_iron"), 0),
 ("iron", "Iron Tools", ["Aldric: \"A good tool will save a bad day.\"", "Craft iron tools."], adv("minecraft:story/iron_tools"), 1),
 ("steel", "Squire's Steel", ["Steel is iron that listened.", "Craft Squire's Steel armor."], adv("minecraft:story/obtain_armor"), 1),
 ("enchant", "Enchanting", ["Words in a book that make the blade hum.", "Enchant an item."], adv("minecraft:story/enchant_item"), 2),
 ("diamond", "Diamond Hands", ["Sparkle and sharpness.", "Mine a diamond."], adv("minecraft:story/mine_diamond"), 3),
 ("shiny", "Cover Me with Diamonds", ["A full set, shined.", "Wear a full diamond set."], adv("minecraft:story/shiny_gear"), 3),
 ("smithing_t", "Ember Forging", ["The dwarves' craft, borrowed.", "Craft an emberforged ingot."], item("crownfall:emberforged_ingot"), 4),
 ("netherite", "Netherite Ascendant", ["It was always going to end in netherite.", "Obtain a netherite ingot (Tier V)."], item("minecraft:netherite_ingot"), 5),
])
farm = S("farming", "Farming and Husbandry", "minecraft:wheat", [
 ("seed", "Seeds of Hope", ["Even ashes grow wheat.", "Plant a seed."], adv("minecraft:husbandry/plant_seed"), 0),
 ("breed", "Two by Two", ["Animals love company.", "Breed two animals."], adv("minecraft:husbandry/breed_an_animal"), 0),
 ("tame", "A Friend in Fur", ["Loyalty can't be bought, only earned.", "Tame an animal."], adv("minecraft:husbandry/tame_an_animal"), 1),
 ("all_breed", "The Parent Trap", ["A busy barn.", "Breed every animal."], adv("minecraft:husbandry/bred_all_animals"), 3),
 ("hoe", "Hoe Down", ["The great equalizer.", "Craft a netherite hoe."], adv("minecraft:husbandry/obtain_netherite_hoe"), 5),
 ("wax", "Wax On", ["Wax on, wax off.", "Wax a copper block."], adv("minecraft:husbandry/wax_on"), 2),
 ("catalog", "A Complete Catalogue", ["Every cat, every purr.", "Tame all cat variants."], adv("minecraft:husbandry/complete_catalogue"), 3),
])
fish = S("fishing", "Fishing and Foraging", "minecraft:fishing_rod", [
 ("cast", "A Line in the Water", ["Patience is a weapon.", "Catch a fish."], adv("minecraft:husbandry/fishy_business"), 0),
 ("tactical", "Tactical Fishing", ["A bucket of fish, a plan.", "Catch a fish in a bucket."], adv("minecraft:husbandry/tactical_fishing"), 1),
 ("axolotl", "Axolotl in a Bucket", ["Pink, grinning, a good friend.", "Catch an axolotl."], adv("minecraft:husbandry/axolotl_in_a_bucket"), 2),
 ("lantern", "Lantern Lights", ["The deep gives back, if you ask nicely.", "Catch a lantern-fish."], kill("crownfall:lantern_fish", 3), 4),
 ("otter", "River Otters", ["They steal your fish. You forgive them.", "Befriend river otters."], kill("crownfall:river_otter", 1), 1),
 ("treasure", "Treasure Trawlers", ["A boot and a bad mood, usually.", "Find buried treasure."], struct("minecraft:buried_treasure"), 2),
])
alch = S("alchemy", "Alchemy and Brewing", "minecraft:brewing_stand", [
 ("stand", "The Brewing Stand", ["Bubbles and smoke.", "Brew a potion."], adv("minecraft:nether/brew_potion"), 1),
 ("all", "Local Brewery", ["Taste each, regret none.", "Brew every potion."], adv("minecraft:nether/all_potions"), 4),
 ("effects", "How Did We Get Here?", ["A cocktail of every effect.", "Have every effect at once."], adv("minecraft:nether/all_effects"), 6),
 ("hex", "Hexerei", ["Witchcraft by moonlight.", "Brew with a hexerei cauldron."], item("hexerei:mixing_cauldron"), 3),
 ("occult", "Occultism", ["Rituals have rules.", "Craft an occultism dimension tool."], item("occultism:dimensional_matrix"), 4),
 ("cleanse", "Cleanse the Mire", ["The Witch-Queen's mire is a test of cleansing.", "Defeat a Mire Hag."], kill("crownfall:mire_hag", 3), 2),
])
build = S("building", "Building and Construction", "minecraft:bricks", [
 ("shack", "A Place to Sleep", ["Four walls and a door.", "Put a door in your doorway. Any race can hold a hearth."], item("minecraft:oak_door"), 0),
 ("beacon", "Beaconator", ["A pillar of light.", "Create a beacon."], adv("minecraft:nether/create_beacon"), 4),
 ("macaws", "Macaw's Craft", ["Fancy doors and fencing.", "Craft a Macaw's door."], item("mcwdoors:oak_cottage_door"), 1),
 ("waystone", "Waystone Roads", ["Light the way.", "Craft a waystone."], item("waystones:waystone"), 1),
 ("domum", "Architect's Hand", ["Domum Ornamentum carves your dreams.", "Craft an architect's cutter."], item("domum_ornamentum:architectscutter"), 2),
 ("structurize", "Blueprint", ["A build tool, a promise.", "Craft a build tool."], item("structurize:sceptergold"), 2),
 ("handcrafted", "Handcrafted Home", ["Cosy tables, warm lamps.", "Craft a handcrafted bench."], item("handcrafted:oak_bench"), 1),
])
CHAPTERS = [cook, smith, farm, fish, alch, build]

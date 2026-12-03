from qdsl import *
from dim_a import D

caves = D("alexcaves", "Alex's Caves", "minecraft:glow_berries", 4, [
 Q("magnetic", "Magnetic Caves", ["Iron hums, the floor pulls at your boots.", "Find the Magnetic Caves."], biome("alexscaves:magnetic_caves"), [xpr(100), coins("silver", 3)], after=[], icon="minecraft:iron_block"),
 Q("candy", "Candy Cavity", ["Sweet. Dangerously so.", "Find the Candy Cavity."], biome("alexscaves:candy_cavity"), [xpr(100), coins("silver", 3)], after=[], icon="minecraft:sugar"),
 Q("toxic", "Toxic Caves", ["Glowing, green, ill-advised.", "Find the Toxic Caves."], biome("alexscaves:toxic_caves"), [xpr(120), coins("gold", 1)], after=[], icon="minecraft:slime_ball"),
 Q("abyssal", "Abyssal Chasm", ["The deep sea has a deeper floor.", "Find the Abyssal Chasm."], biome("alexscaves:abyssal_chasm"), [xpr(150), coins("gold", 2)], after=[], icon="minecraft:prismarine_crystals"),
 Q("forlorn", "Forlorn Hollows", ["Dark, dry, and watching.", "Find the Forlorn Hollows."], biome("alexscaves:forlorn_hollows"), [xpr(150), coins("gold", 2)], after=[], icon="minecraft:soul_sand"),
 Q("primordial", "Primordial Caves", ["Dinosaurs? In a cave? Of course.", "Find the Primordial Caves."], biome("alexscaves:primordial_caves"), [xpr(150), coins("gold", 2)], after=[], icon="minecraft:bone"),
 Q("atlas", "Cave Cartographer", ["Six caves, six stories.", "Visit all six."], [biome("alexscaves:magnetic_caves"), biome("alexscaves:candy_cavity"), biome("alexscaves:toxic_caves"), biome("alexscaves:abyssal_chasm"), biome("alexscaves:forlorn_hollows"), biome("alexscaves:primordial_caves")], [crate("crate_t4")], after=["magnetic", "candy", "toxic", "abyssal", "forlorn", "primordial"], size=1.5, icon="minecraft:map"),
])

wonders = D("wonders", "Wonders of the Realm", "minecraft:spyglass", 2, [
 Q("travelers", "A Traveler's Eye", ["The world has a name for every corner.", "Travel across a new biome."], adv("minecraft:adventure/adventuring_time"), [crate("crate_t2")], after=[], icon="minecraft:compass"),
 Q("mushroom", "Mushroom Fields", ["The weirdest place on the map is also the safest.", "Find mushroom fields."], biome("minecraft:mushroom_fields"), [coins("silver", 2)], after=[], icon="minecraft:red_mushroom_block"),
 Q("cherry", "Cherry Grove", ["Petals, nothing but petals.", "Find a cherry grove."], biome("minecraft:cherry_grove"), [coins("silver", 1)], after=[], icon="minecraft:cherry_log"),
 Q("deep_dark", "The Deep Dark", ["Don't make a sound.", "Visit the deep dark."], biome("minecraft:deep_dark"), [coins("silver", 3)], after=[], icon="minecraft:sculk"),
 Q("lush", "Lush Caves", ["Glow berries and soft moss.", "Visit lush caves."], biome("minecraft:lush_caves"), [coins("silver", 1)], after=[], icon="minecraft:glow_berries"),
 Q("frozen", "Frozen Peaks", ["Cold enough to hurt.", "Visit frozen peaks."], biome("minecraft:frozen_peaks"), [coins("silver", 2)], after=[], icon="minecraft:packed_ice"),
])

aqua = D("aquamirae", "The Frozen Sea", "aquamirae:shell_horn", 2, [
 Q("sea", "The Frozen Sea", ["Ghost ships in an ice-sealed harbour.", "Find the frozen sea."], biome("aquamirae:ice_maze"), [xpr(100), coins("silver", 2)], after=[], icon="minecraft:blue_ice"),
 Q("maw", "Maw of the Deep", ["Something big lives down there.", "Defeat an eel."], kill("aquamirae:maw", 3), [coins("silver", 3)], icon="aquamirae:maw_spawn_egg"),
 Q("ship", "A Frozen Ship", ["It has been sailing since before the Crown.", "Find a ghost ship."], struct("aquamirae:pirate_ship"), [crate("crate_t2")], after=["sea"], icon="minecraft:oak_boat"),
 Q("cornelia", "Captain Cornelia", ["She's very, very proud of the ship.", "Defeat Captain Cornelia."], kill("aquamirae:captain_cornelia", 1), [crate("boss_t2"), xpr(200)], after=["ship"], icon="aquamirae:captain_cornelia_spawn_egg"),
 Q("tortured", "Tortured Souls", ["Drowned sailors, still on duty.", "Slay the souls."], kill("aquamirae:tortured_soul", 6), [xpr(100)], after=["ship"], icon="minecraft:soul_lantern"),
])
CHAPTERS = [caves, wonders, aqua]

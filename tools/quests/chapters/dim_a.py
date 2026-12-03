from qdsl import *

def D(key, title, icon, tier, quests):
    return chapter("d_" + key, title, icon, quests)

ow = D("overworld", "The Realm: Overworld", "minecraft:grass_block", 0, [
 Q("village", "Where People Still Live", ["Smoke from a chimney. Bread. A dog that barks at you and then loves you.", "Find a village."], struct("minecraft:village_plains"), [coins("copper", 5)], after=[], icon="minecraft:bell"),
 Q("pillage", "Outposts", ["Pillagers don't build for beauty. They build for watching.", "Find an outpost."], struct("minecraft:pillager_outpost"), [xpr(50), coins("copper", 8)], icon="minecraft:crossbow"),
 Q("mansion", "The Woodland Mansion", ["Somebody lives there. Nobody should.", "Find a woodland mansion."], struct("minecraft:mansion"), [crate("crate_t2"), xpr(150)], icon="minecraft:totem_of_undying"),
 Q("monument", "Ocean Monument", ["Deep, wet, and watched by elders.", "Find an ocean monument."], struct("minecraft:monument"), [crate("crate_t2"), xpr(150)], icon="minecraft:prismarine"),
 Q("ancient", "Ancient City", ["Don't breathe loudly.", "Find an ancient city."], struct("minecraft:ancient_city"), [crate("crate_t4")], icon="minecraft:sculk_shrieker"),
 Q("trail", "Trail Ruins", ["Someone dug here a thousand years ago, and left their dreams buried.", "Find trail ruins."], struct("minecraft:trail_ruins"), [crate("crate_t1")], icon="minecraft:brush"),
 Q("jungle", "Jungle Temple", ["Vines, arrows, a lever with a mind of its own.", "Find a jungle temple."], struct("minecraft:jungle_pyramid"), [coins("copper", 12)], icon="minecraft:mossy_cobblestone"),
 Q("desert", "Desert Temple", ["Sand covers the bones of a fine idea.", "Find a desert pyramid."], struct("minecraft:desert_pyramid"), [coins("copper", 12)], icon="minecraft:sandstone"),
])

tf = D("twilight", "The Twilight Forest", "twilightforest:twilight_portal_miniature_structure", 3, [
 Q("enter", "Enter the Twilight", ["A portal of vines and diamonds, a lightning bolt to light it.", "Step through, carefully."], dim("twilightforest:twilight_forest"), [xpr(80), coins("silver", 2)], after=[], icon="minecraft:diamond"),
 Q("hollow_hill", "Hollow Hills", ["Little mounds that hum.", "Find a hollow hill."], struct("twilightforest:large_hollow_hill"), [coins("silver", 2)], icon="minecraft:moss_block"),
 Q("naga", "The Naga Courtyard", ["A serpent as long as a feast table.", "Defeat the Naga."], kill("twilightforest:naga", 1), [crate("crate_t3"), xpr(150)], icon="twilightforest:naga_scale"),
 Q("lich", "The Lich", ["He still wants his tower back.", "Defeat the Lich."], kill("twilightforest:lich", 1), [crate("crate_t3"), xpr(200)], icon="twilightforest:lich_spawn_egg"),
 Q("minoshroom", "The Minoshroom", ["A mushroom, a bull, and a very bad mood.", "Defeat the Minoshroom."], kill("twilightforest:minoshroom", 1), [crate("crate_t3"), xpr(220)], icon="twilightforest:minoshroom_spawn_egg"),
 Q("hydra", "The Hydra", ["Cut one head and three look back at you.", "Defeat the Hydra."], kill("twilightforest:hydra", 1), [crate("boss_t3"), xpr(300)], icon="twilightforest:hydra_spawn_egg"),
 Q("phantoms", "Knight Phantoms", ["Eleven ghosts in tin armor and a rude sense of humour.", "Defeat the Knight Phantoms."], kill("twilightforest:knight_phantom", 6), [coins("gold", 1), xpr(200)], after=["lich"], icon="twilightforest:knight_phantom_spawn_egg"),
 Q("ghast", "Ur-Ghast", ["A tower of tears. Don't lose heart.", "Defeat the Ur-Ghast."], kill("twilightforest:ur_ghast", 1), [crate("boss_t3"), xpr(300)], after=["phantoms"], optional=True, icon="twilightforest:ur_ghast_spawn_egg"),
])

vr = D("verdant", "The Verdant Reach", "crownfall:heartwood_seed", 3, [
 Q("enter", "The Elven Kingdom", ["Roots the size of cathedrals, bridges of living wood.", "Enter the Verdant Reach."], dim("crownfall:verdant_reach"), [xpr(100), coins("silver", 2)], after=[], icon="minecraft:vine"),
 Q("canopy", "Canopy Ruins", ["A city in the leaves. It has been a long time since anyone lit its lamps.", "Find the canopy ruins."], struct("crownfall:heartwood_glade"), [coins("silver", 3)], icon="minecraft:oak_log"),
 Q("roots", "Root Tunnels", ["The roots have eaten the old road. You walk in their gut.", "Find a root tunnel."], struct("crownfall:heartwood_glade"), [coins("silver", 3)], icon="minecraft:mangrove_roots"),
 Q("thornlings", "Thorn and Grief", ["They grow where she cries.", "Slay thornlings."], kill("crownfall:thornling", 20), [xpr(150)], after=["canopy"], icon="crownfall:thornling_spawn_egg"),
 Q("stag", "The Grey Stag", ["A forest spirit that appears only to those who walk quietly.", "Find and defeat the Grey Stag."], kill("crownfall:grey_stag", 1), [crate("crate_t3"), xpr(200)], after=["roots"], optional=True, icon="crownfall:grey_stag_spawn_egg"),
 Q("glowmoth", "Glowmoth Meadow", ["Little lights that follow you home.", "Find glowmoths."], kill("crownfall:glowmoth", 3), [coins("silver", 2)], after=["canopy"], icon="crownfall:glowmoth_spawn_egg"),
 Q("heartwood", "Heartwood", ["It's the same wood the Thornmother grew from, grown gentle.", "Gather a heartwood seed."], item("crownfall:heartwood_seed"), [xpr(100)], after=["stag", "thornlings"], icon="crownfall:heartwood_seed"),
])

nether = D("nether", "The Nether", "minecraft:netherrack", 4, [
 Q("enter", "A Hot Welcome", ["It smells of sulphur and ancient mistakes.", "Enter the Nether."], dim("minecraft:the_nether"), [xpr(100), coins("silver", 4)], after=[], icon="minecraft:obsidian"),
 Q("bastion", "Bastion Remnant", ["Piglins guard their gold as hard as kings do.", "Find a bastion."], struct("minecraft:bastion_remnant"), [crate("crate_t4")], icon="minecraft:gilded_blackstone"),
 Q("fortress", "Nether Fortress", ["Bricks, bridges, and blazes with a sense of occasion.", "Find a fortress."], struct("minecraft:fortress"), [xpr(100)], icon="minecraft:nether_bricks"),
 Q("blaze", "Blazing", ["Rods are worth the burns.", "Slay blazes."], kill("minecraft:blaze", 10), [xpr(120)], after=["fortress"], icon="minecraft:blaze_rod"),
 Q("wither_skel", "Skulls and Bones", ["Wither skeletons are patient. You should not be.", "Slay wither skeletons."], kill("minecraft:wither_skeleton", 10), [coins("gold", 1)], after=["fortress"], icon="minecraft:wither_skeleton_skull"),
 Q("ruined", "Ruined Portal Heirlooms", ["Somebody tried to leave and didn't make it.", "Find a ruined portal."], struct("minecraft:ruined_portal_nether"), [coins("silver", 3)], after=["enter"], icon="minecraft:crying_obsidian"),
 Q("hoglin", "Hoglin Stampede", ["Tusks and fury. They're good eating, if you survive.", "Slay hoglins."], kill("minecraft:hoglin", 8), [coins("silver", 4)], after=["bastion"], icon="minecraft:cooked_porkchop"),
 Q("scrap", "Ancient Debris", ["Netherite scrap: the rarest metal in a place full of rare things.", "Find debris. (Netherite ingots wait for Tier V.)"], item("minecraft:netherite_scrap"), [xpr(150)], after=["blaze"], icon="minecraft:ancient_debris"),
])

ember = D("emberforge", "Emberforge Highlands", "crownfall:emberforged_ingot", 4, [
 Q("enter", "The Dwarven Mountain", ["A realm of black stone and orange rivers. Anvils ring in the dark.", "Enter the Emberforge Highlands."], dim("crownfall:emberforge_highlands"), [xpr(120), coins("gold", 1)], after=[], icon="minecraft:lava_bucket"),
 Q("rails", "Rail-Cart Dungeons", ["The dwarves ran their mines on rails. Some carts still run.", "Find a rail-cart dungeon."], struct("crownfall:great_forge"), [crate("crate_t4")], icon="minecraft:rail"),
 Q("basalt", "Basalt City", ["Streets with no one on them. The windows are lit anyway.", "Find a basalt city."], struct("crownfall:great_forge"), [coins("gold", 1)], icon="minecraft:polished_basalt"),
 Q("salamander", "Ember Salamanders", ["They bask where it's hottest. They bite where you are.", "Slay salamanders."], kill("crownfall:ember_salamander", 12), [xpr(150)], after=["rails"], icon="crownfall:ember_salamander_spawn_egg"),
 Q("ore", "Raw Ember Ore", ["Raw ember ore glows like a coal remembering being a star.", "Mine some."], item("crownfall:raw_ember_ore", 8), [xpr(80)], after=["enter"], icon="crownfall:raw_ember_ore"),
 Q("ingot", "Emberforged Ingots", ["The dwarves' steel, still warm. Smelt your own.", "Craft an emberforged ingot."], item("crownfall:emberforged_ingot", 4), [coins("gold", 1)], after=["ore"], icon="crownfall:emberforged_ingot"),
 Q("ring", "The Unfinished Ring", ["It was meant for a child. The dwarf who made it never got to finish.", "Find the Keepsake."], item("crownfall:keepsake_unfinished_ring"), [xpr(200)], after=["ingot"], icon="crownfall:keepsake_unfinished_ring"),
])

aether = D("aether", "Aether and Deep Aether", "aether:golden_amber", 5, [
 Q("enter", "Glowstone and Light", ["A portal of glowstone leads upward. Do not look down.", "Enter the Aether."], dim("aether:the_aether"), [xpr(150), coins("gold", 2)], after=[], icon="aether:aether_portal_frame"),
 Q("bronze", "Bronze Dungeon", ["Brass bolts, mimic chests and bad lighting.", "Find a bronze dungeon."], struct("aether:bronze_dungeon"), [crate("crate_t5")], icon="aether:carved_stone"),
 Q("slider", "The Slider", ["Do not stand still.", "Defeat the Slider."], kill("aether:slider", 1), [crate("crate_t5"), xpr(250)], icon="aether:slider_spawn_egg"),
 Q("silver", "Silver Dungeon", ["Valkyrie halls, quiet and gold.", "Find a silver dungeon."], struct("aether:silver_dungeon"), [crate("crate_t5")], after=["slider"], icon="aether:valkyrie_spawn_egg"),
 Q("valkyrie", "The Valkyrie Queen", ["She is the best swordswoman in the sky. She's also lonely.", "Defeat her."], kill("aether:valkyrie_queen", 1), [crate("boss_t5"), xpr(300)], after=["silver"], icon="aether:valkyrie_queen_spawn_egg"),
 Q("sun", "The Sun Spirit", ["Tonight, you stop the sun from falling.", "Defeat the Sun Spirit."], kill("aether:sun_spirit", 1), [crate("boss_t5"), xpr(400)], after=["valkyrie"], icon="aether:sun_spirit_spawn_egg"),
 Q("deep", "Deep Aether", ["Past the golden skies lies a wilder green.", "Visit the Deep Aether's wild biomes."], biome("aether:skyroot_grove"), [xpr(200)], after=["bronze"], icon="deep_aether:aerglow_blossom"),
 Q("gold", "Gold Dungeon", ["The crown of the Aether is a shrine to light.", "Find the gold dungeon."], struct("aether:gold_dungeon"), [crate("crate_t5")], after=["sun"], optional=True, icon="aether:sun_altar"),
])
CHAPTERS = [ow, tf, vr, nether, ember, aether]

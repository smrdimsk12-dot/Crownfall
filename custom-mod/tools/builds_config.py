"""Piece graphs and placement settings for the builders' structures (docs/art/specs/*).

Shared by convert_builds.py (rewrites the .nbt connection markers into jigsaw blocks) and
gen_worldgen.py (writes template pools, structures, structure sets, biome tags, processor lists).

Marker convention in the builders' files: the glazed-terracotta `facing` points INTO the piece, so the jigsaw
(front = outward) faces the opposite direction.  A socket is selected by the OUTWARD direction ("north", "south",
"east", "west") in the file's own orientation, optionally disambiguated by position: ("west", (0, 3, 9)).

socket tuple: (selector, name, target, pool)
  name   = what this jigsaw is called (a parent's `target` must equal the child's `name`)
  target = the name the piece on the other side must have (None for an open end)
  pool   = pool key (see pools) the neighbour is drawn from, "empty" = nothing is placed there
An entry with name=None, target=None is an open end: the marker is replaced by the floor block (no jigsaw).
"""

N, S, E, W = "north", "south", "east", "west"

# Placement defaults.  heightmap None -> absolute start y (floating / void dimensions).
BUILDS = {
    "bandit_fort": dict(
        dim="overworld", tier=1, boss="bandit_lord", step="surface_structures", adapt="beard_thin",
        heightmap="WORLD_SURFACE_WG", ground_y=3, size=6, max_dist=96, start="start",
        biomes=["minecraft:plains", "minecraft:sunflower_plains", "minecraft:meadow", "minecraft:forest",
                "minecraft:flower_forest", "minecraft:birch_forest"],
        spacing=36, separation=14, salt=1486001,
        pools={"start": [("gatehouse", 1)], "courtyard": [("courtyard", 1)], "hall": [("lords_hall", 1)],
               "barracks": [("barracks", 1)], "tower": [("tower_intact", 1), ("tower_ruined", 1)]},
        sockets={
            "gatehouse": [(N, "gate_n", "court_s", "courtyard"), (S, None, None, None)],
            "courtyard": [(S, "court_s", "gate_n", "empty"), (N, "court_n", "hall_s", "hall"),
                          (W, "court_w", "tower_in", "tower"), (E, "court_e", "barracks_in", "barracks")],
            "lords_hall": [(S, "hall_s", "court_n", "empty")],
            "tower_intact": [(E, "tower_in", "court_w", "empty")],
            "tower_ruined": [(E, "tower_in", "court_w", "empty")],
            "barracks": [(W, "barracks_in", "court_e", "empty")],
        }),
    "ruined_cathedral": dict(
        dim="overworld", tier=2, boss="fallen_paladin", step="surface_structures", adapt="beard_thin",
        heightmap="WORLD_SURFACE_WG", ground_y=3, size=8, max_dist=112, start="start",
        biomes=["minecraft:windswept_hills", "minecraft:windswept_forest", "minecraft:windswept_gravelly_hills",
                "minecraft:meadow", "minecraft:savanna_plateau", "minecraft:taiga", "minecraft:forest",
                "minecraft:plains", "minecraft:birch_forest", "minecraft:dark_forest", "minecraft:old_growth_pine_taiga",
                "minecraft:old_growth_spruce_taiga", "minecraft:savanna", "minecraft:snowy_plains"],
        # 52/18 put it 5000 blocks out in a playtest (2026-12-04); ~800-1500 blocks is the target.
        spacing=32, separation=12, salt=1486002,
        pools={"start": [("graveyard", 1)], "front": [("west_front", 1)], "nave": [("nave", 1)],
               "crossing": [("crossing", 1)], "chapel": [("chapel_intact", 1), ("chapel_collapsed", 1)],
               "bell": [("bell_tower", 1)], "crypt": [("crypt", 1)]},
        sockets={
            "graveyard": [(N, "yard_n", "front_s", "front"), (S, None, None, None)],
            "west_front": [(S, "front_s", "yard_n", "empty"), (N, "front_n", "nave_s", "nave")],
            "nave": [(S, "nave_s", "front_n", "empty"), (N, "nave_n", "cross_s", "crossing"),
                     (E, "nave_e", "bell_in", "bell"), ("down", "nave_down", "crypt_in", "crypt")],
            "crossing": [(S, "cross_s", "nave_n", "empty"), (W, "cross_w", "chapel_in", "chapel"),
                         (E, "cross_e", "chapel_in", "chapel")],
            "chapel_intact": [(W, "chapel_in", "cross_e", "empty")],
            "chapel_collapsed": [(E, "chapel_in", "cross_w", "empty")],
            "bell_tower": [(W, "bell_in", "nave_e", "empty")],
            "crypt": [("up", "crypt_in", "nave_down", "empty")],
        }),
    "knight_keep": dict(
        dim="overworld", tier=3, boss="keep_champion", step="surface_structures", adapt="beard_thin",
        heightmap="WORLD_SURFACE_WG", ground_y=3, size=6, max_dist=96, start="start",
        biomes=["minecraft:plains", "minecraft:sunflower_plains", "minecraft:meadow", "minecraft:forest",
                "minecraft:windswept_hills", "minecraft:savanna"],
        spacing=48, separation=16, salt=1486003,
        pools={"start": [("gatehouse", 1)], "bailey": [("bailey", 1)], "hall": [("great_hall", 1)],
               "tourney": [("tourney_yard", 1)], "tower": [("tower", 1)]},
        sockets={
            "gatehouse": [(N, "gate_n", "bailey_s", "bailey"), (S, None, None, None)],
            "bailey": [(S, "bailey_s", "gate_n", "empty"), (N, "bailey_n", "hall_s", "hall"),
                       (E, "bailey_e", "tourney_in", "tourney"), (W, "bailey_w", "tower_in", "tower")],
            "great_hall": [(S, "hall_s", "bailey_n", "empty")],
            "tourney_yard": [(W, "tourney_in", "bailey_e", "empty")],
            "tower": [(E, "tower_in", "bailey_w", "empty")],
        }),
    "goblin_warrens": dict(
        dim="overworld", tier=1, boss="goblin_boss", step="underground_structures", adapt="none",
        heightmap="WORLD_SURFACE_WG", ground_y=6, size=9, max_dist=112, start="start",
        biomes=["minecraft:windswept_hills", "minecraft:windswept_forest", "minecraft:windswept_gravelly_hills",
                "minecraft:forest", "minecraft:taiga", "minecraft:meadow", "minecraft:old_growth_birch_forest"],
        spacing=40, separation=14, salt=1486004,
        pools={"start": [("entrance", 1)], "slope": [("tunnel_slope", 1)], "cross": [("tunnel_cross", 1)],
               "plug": [("plug", 1)], "drums": [("drum_stage", 1)], "straight": [("tunnel_straight", 1)], "heap": [("big_heap", 1)],
               "rooms": [("den", 2), ("kitchen", 2), ("mushroom_farm", 2), ("junk_hoard", 2), ("tunnel_bend", 1),
                         ("tunnel_t", 1)],
               "ends": [("dead_end", 2), ("lookout_well", 1), ("tunnel_bend", 1), ("plug", 4)]},
        fallbacks={"rooms": "ends", "ends": "plug"},
        generated={"plug": dict(size=(5, 6, 1))},
        sockets={
            "entrance": [(N, "entrance_n", "slope_in", "slope"), (S, None, None, None)],
            "tunnel_slope": [(S, "slope_in", "entrance_n", "empty"), (N, "slope_n", "cross_in", "cross")],
            "tunnel_cross": [(S, "cross_in", "slope_n", "empty"), (N, "cross_n", "drums_in", "drums"),
                             (W, "door", "door", "rooms"), (E, "door", "door", "rooms")],
            "drum_stage": [(S, "drums_in", "cross_n", "empty"), (N, "drums_n", "straight_in", "straight")],
            "tunnel_straight": [(S, "straight_in", "drums_n", "empty"), (N, "straight_n", "heap_in", "heap")],
            "big_heap": [(S, "heap_in", "straight_n", "empty")],
            "den": [(N, "door", "door", "ends"), (S, "door", "door", "ends")],
            "kitchen": [(W, "door", "door", "ends"), (S, "door", "door", "ends")],
            "mushroom_farm": [(S, "door", "door", "ends"), (E, "door", "door", "ends")],
            "junk_hoard": [(W, "door", "door", "ends"), (S, "door", "door", "ends"), (E, "door", "door", "ends")],
            "lookout_well": [(S, "door", "door", "empty")],
            "dead_end": [(S, "door", "door", "empty")],
            "tunnel_bend": [(S, "door", "door", "ends"), (E, "door", "door", "ends")],
            "tunnel_t": [(W, "door", "door", "ends"), (S, "door", "door", "ends"), (E, "door", "door", "ends")],
        }),
    "mire_witch_hut": dict(
        dim="overworld", tier=3, boss=None, step="surface_structures", adapt="beard_thin",
        heightmap="OCEAN_FLOOR_WG", ground_y=4, size=1, max_dist=48, start="start",
        biomes=["minecraft:swamp", "minecraft:mangrove_swamp"],
        spacing=34, separation=12, salt=1486005,
        pools={"start": [("stilt_hut", 3), ("twin_huts", 2), ("coven_ring", 1)]},
        sockets={"stilt_hut": [("centre", None, None, None)], "twin_huts": [("centre", None, None, None)],
                 "coven_ring": [("centre", None, None, None)]}),
    "witch_lair": dict(
        dim="overworld", tier=4, boss="witch_queen", step="surface_structures", adapt="beard_thin",
        heightmap="OCEAN_FLOOR_WG", ground_y=5, size=4, max_dist=96, start="start",
        biomes=["minecraft:swamp", "minecraft:mangrove_swamp"],
        spacing=60, separation=24, salt=1486006,
        pools={"start": [("bog_causeway", 1)], "heart": [("bog_heart", 1)]},
        sockets={"bog_causeway": [(N, "cause_n", "heart_s", "heart"), (S, None, None, None)],
                 "bog_heart": [(S, "heart_s", "cause_n", "empty")]}),
    "heartwood_glade": dict(
        dim="verdant_reach", tier=3, boss="thornmother", step="surface_structures", adapt="beard_thin",
        heightmap="WORLD_SURFACE_WG", ground_y=3, size=4, max_dist=96, start="start",
        biome_tag="crownfall:is_verdant_reach", spacing=1, separation=0, salt=1486007, ring=True,
        pools={"start": [("elven_stair", 1)], "glade": [("glade", 1)], "shrine": [("shrine", 1)]},
        sockets={"elven_stair": [(S, None, None, None), (N, "stair_n", "glade_s", "glade")],
                 "glade": [(S, "glade_s", "stair_n", "empty"), (N, "glade_n", "shrine_s", "shrine")],
                 "shrine": [(S, "shrine_s", "glade_n", "empty")]}),
    "great_forge": dict(
        dim="emberforge_highlands", tier=4, boss="forgefather", step="underground_structures", adapt="bury",
        heightmap="WORLD_SURFACE_WG", ground_y=3, size=4, max_dist=96, start="start",
        biome_tag="crownfall:is_emberforge_highlands", spacing=1, separation=0, salt=1486008, ring=True,
        pools={"start": [("hall_of_ancestors", 1)], "forge": [("forge", 1)], "workshop": [("workshop", 1)]},
        sockets={"hall_of_ancestors": [(S, None, None, None), (N, "hall_n", "forge_s", "forge")],
                 "forge": [(S, "forge_s", "hall_n", "empty"), (N, "forge_n", "workshop_s", "workshop")],
                 "workshop": [(S, "workshop_s", "forge_n", "empty")]}),
    "drowned_throne": dict(
        dim="sunken_kingdom", tier=5, boss="drowned_king", step="surface_structures", adapt="none",
        heightmap="OCEAN_FLOOR_WG", ground_y=3, size=4, max_dist=112, start="start",
        biome_tag="crownfall:is_sunken_kingdom", spacing=1, separation=0, salt=1486009, ring=True,
        pools={"start": [("avenue", 1)], "throne": [("throne", 1)], "cabin": [("cabin", 1)]},
        sockets={"avenue": [(S, None, None, None), (N, "avenue_n", "throne_s", "throne")],
                 "throne": [(S, "throne_s", "avenue_n", "empty"), (N, "throne_n", "cabin_s", "cabin")],
                 "cabin": [(S, "cabin_s", "throne_n", "empty")]}),
    "necropolis": dict(
        dim="hollow_necropolis", tier=6, boss="hollow_king", step="underground_structures", adapt="none",
        heightmap="WORLD_SURFACE_WG", ground_y=24, size=6, max_dist=128, start="start",
        biome_tag="crownfall:is_hollow_necropolis", spacing=1, separation=0, salt=1486010, ring=True,
        pools={"start": [("descent", 1)], "hall": [("hall_of_kings", 1)], "bridge": [("lantern_bridge", 1)],
               "crypt": [("kings_crypt", 1)]},
        sockets={"descent": [(S, None, None, None), (N, "descent_n", "hall_s", "hall")],
                 "hall_of_kings": [(S, "hall_s", "descent_n", "empty"), (N, "hall_n", "bridge_s", "bridge")],
                 "lantern_bridge": [(S, "bridge_s", "hall_n", "empty"), (N, "bridge_n", "crypt_s", "crypt")],
                 "kings_crypt": [(S, "crypt_s", "bridge_n", "empty")]}),
    "storm_citadel": dict(
        dim="shattered_sky", tier=6, boss="storm_paladin", step="surface_structures", adapt="none",
        heightmap=None, start_y=140, ground_y=0, size=5, max_dist=128, start="start",
        biome_tag="crownfall:is_shattered_sky", spacing=48, separation=18, salt=1486011,
        pools={"start": [("sky_steps", 1)], "aqueduct": [("aqueduct", 1)], "courtyard": [("courtyard", 1)],
               "spire": [("spire_top", 1)]},
        sockets={"sky_steps": [(S, None, None, None), (N, "steps_n", "aqueduct_s", "aqueduct")],
                 "aqueduct": [(S, "aqueduct_s", "steps_n", "empty"), (N, "aqueduct_n", "court_s", "courtyard")],
                 "courtyard": [(S, "court_s", "aqueduct_n", "empty"), (N, "court_n", "spire_s", "spire")],
                 "spire_top": [(S, "spire_s", "court_n", "empty")]}),
    "colossus_court": dict(
        dim="shattered_sky", tier=6, boss="gilded_colossus", step="surface_structures", adapt="none",
        heightmap=None, start_y=150, ground_y=0, size=3, max_dist=96, start="start",
        biome_tag="crownfall:is_shattered_sky", spacing=40, separation=14, salt=1486012,
        pools={"start": [("ruined_road", 1)], "court": [("court", 1)]},
        sockets={"ruined_road": [(S, None, None, None), (N, "road_n", "court_s", "court")],
                 "court": [(S, "court_s", "road_n", "empty")]}),
    "heralds_landing": dict(
        dim="the_end", tier=7, boss="void_sovereign", step="surface_structures", adapt="none",
        heightmap=None, start_y=66, ground_y=0, size=3, max_dist=96, start="start",
        biomes=["minecraft:end_highlands", "minecraft:end_midlands"],
        spacing=20, separation=8, salt=1486013,
        pools={"start": [("landing", 1)], "bridge": [("end_bridge", 1)]},
        sockets={"landing": [(S, "landing_s", "bridge_n", "bridge")],
                 "end_bridge": [(N, "bridge_n", "landing_s", "empty"), (S, None, None, None)]}),
    "throne_realm": dict(
        dim="throne_realm", tier=8, boss="hollow_emperor", step="surface_structures", adapt="none",
        heightmap="WORLD_SURFACE_WG", ground_y=7, size=6, max_dist=128, start="start",
        biome_tag="crownfall:is_throne_realm", spacing=1, separation=0, salt=1486014, ring=True,
        pools={"start": [("throne_gate", 1)], "stair": [("grand_stair", 1)], "hall": [("hall_of_the_sun", 1)],
               "throne": [("eclipse_throne", 1)], "garden": [("elowens_garden", 1)]},
        sockets={"throne_gate": [(N, "gate_n", "stair_s", "stair")],
                 "grand_stair": [(S, "stair_s", "gate_n", "empty"), (N, "stair_n", "hall_s", "hall")],
                 "hall_of_the_sun": [(S, "hall_s", "stair_n", "empty"), (N, "hall_n", "throne_s", "throne")],
                 "eclipse_throne": [(S, "throne_s", "hall_n", "empty"), (N, "throne_n", "garden_s", "garden")],
                 "elowens_garden": [(S, "garden_s", "throne_n", "empty")]}),
}

# Six single-piece oath shrines: each its own structure (own biomes) in one structure set.
OATH_SHRINES = {
    "sun": dict(ground_y=3, biomes=["minecraft:plains", "minecraft:sunflower_plains", "minecraft:meadow"], heightmap="WORLD_SURFACE_WG"),
    "tide": dict(ground_y=8, biomes=["minecraft:beach", "minecraft:warm_ocean", "minecraft:lukewarm_ocean"], heightmap="WORLD_SURFACE_WG"),
    "iron": dict(ground_y=3, biomes=["minecraft:stony_peaks", "minecraft:jagged_peaks", "minecraft:frozen_peaks", "minecraft:windswept_hills"], heightmap="WORLD_SURFACE_WG"),
    "wild": dict(ground_y=3, biomes=["minecraft:old_growth_birch_forest", "minecraft:old_growth_pine_taiga", "minecraft:old_growth_spruce_taiga", "#crownfall:is_verdant_reach"], heightmap="WORLD_SURFACE_WG"),
    "ember": dict(ground_y=2, biomes=["minecraft:badlands", "minecraft:eroded_badlands", "minecraft:wooded_badlands"], heightmap="WORLD_SURFACE_WG"),
    "grave": dict(ground_y=6, biomes=["minecraft:dark_forest"], heightmap="WORLD_SURFACE_WG"),
}

# Entity ids for markers whose name differs from crownfall:<name> (None = just a named position).
MOB_ALIASES = {
    "villager": "minecraft:villager",
    "trial_skeleton": "minecraft:skeleton",
    "trial_undead": "minecraft:zombie",
}

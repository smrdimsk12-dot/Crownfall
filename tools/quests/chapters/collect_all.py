from qdsl import *

# ---------- Bestiary ----------
HOSTILE = [
 ("goblin", "Goblin", 1, "Small, sneaky, sling-happy."), ("bandit", "Bandit", 1, "A knight's old trade, gone wrong."),
 ("bandit_captain", "Bandit Captain", 1, "Clever, which is worse."), ("cursed_templar", "Cursed Templar", 2, "An order that forgot why it fought."),
 ("bog_troll", "Bog Troll", 2, "A smell with legs."), ("mire_hag", "Mire Hag", 2, "She has a recipe for you."),
 ("thornling", "Thornling", 3, "A grief with thorns."), ("wild_elf", "Wild Elf", 3, "A ranger gone feral."), ("treant", "Treant", 3, "Old, rooted, very sorry."),
 ("deepforge_dwarf", "Deepforge Dwarf", 4, "Proud smiths, gone mad."), ("dwarven_automaton", "Dwarven Automaton", 4, "Running its route forever."),
 ("ember_salamander", "Ember Salamander", 4, "Lava's favourite pet."), ("coral_knight", "Coral Knight", 5, "An honour guard, overgrown."),
 ("tide_wraith", "Tide Wraith", 5, "Drowned sailors."), ("hollow_cultist", "Hollow Cultist", 6, "A name nobody remembers."),
 ("grave_hound", "Grave Hound", 6, "Loyal past death."), ("crypt_lantern", "Crypt Lantern", 6, "A light that leads you down."),
 ("hollow_knight", "Hollow Knight", 8, "A suit of armor, nothing inside."), ("hollow_squire", "Hollow Squire", 8, "Carries a shield for no one."),
 ("sky_harpy", "Sky Harpy", 6, "Screech and swoop."), ("storm_elemental", "Storm Elemental", 6, "Thunder with a temper."),
]
PEACEFUL = [
 ("forest_deer", "Forest Deer", "Quiet, wide-eyed, rare luck."), ("glowmoth", "Glowmoth", "A tiny lamp that follows you."),
 ("river_otter", "River Otter", "A fish thief and a friend."), ("lantern_fish", "Lantern-Fish", "A lamp in the deep."),
 ("grey_stag", "Grey Stag", "The forest's spirit; just look."),
 ("sky_whale", "Sky Whale", "Gentle, huge and lonely."), ("cliff_goat", "Cliff Goat", "Impossible climbs, little care."),
]
bq = [Q("hub", "The Bestiary", ["Aldric's old notebook, half burned. \"Know what kills you,\" he wrote. \"Then it can't.\"", "Begin recording."], check(), [coins("copper", 5)], after=[], icon="minecraft:writable_book")]
for k, n, T, f in HOSTILE:
    bq.append(Q("k_" + k, n, [f, "Defeat a " + n + " to record it."], kill("crownfall:" + k, 3), [coins("copper" if T < 3 else "silver", 3 + T), xpr(20 * T)], after=["hub"], icon="crownfall:%s_spawn_egg" % k))
for k, n, f in PEACEFUL:
    bq.append(Q("s_" + k, n, [f, "Spot one. Observe, do not harm."], check(), [xpr(40)], after=["hub"], icon="crownfall:%s_spawn_egg" % k, optional=True))
bq.append(Q("complete", "Bestiary Complete", ["Every page filled, every name known.", "Record all of Crownfall's creatures."], [kill("crownfall:" + k, 1) for k, *_ in HOSTILE[:8]], [crate("crate_t4"), coins("gold", 2)], after=["k_" + k for k, *_ in HOSTILE], icon="minecraft:book", size=1.5))
bestiary = chapter("c_bestiary", "The Bestiary", "minecraft:writable_book", bq)

# ---------- Trinkets ----------
TR = [
 (1, "Squire's Trinkets", ["copper_band", "bandit_signet", "pilgrims_pendant", "squires_belt", "lucky_horseshoe", "waywatcher_lantern"]),
 (2, "Knight's Trinkets", ["knights_signet", "vigil_ring", "sun_medallion", "knights_sword_belt", "prayer_beads", "knights_pennon"]),
 (3, "Templar's Trinkets", ["leafsong_ring", "twilight_band", "starbloom_pendant", "rangers_quiver_belt", "glowcap_lantern_charm", "heartwood_seed"]),
 (4, "Champion's Trinkets", ["clan_ring", "forgeheart_signet", "ember_amulet", "smiths_apron_belt", "cogwork_charm", "beard_clasp"]),
 (5, "Paladin's Trinkets", ["dawnstone_ring", "paladins_vow", "sunlit_censer", "skyglass_feather", "halcyon_signet", "admirals_compass", "rope_knot_belt"]),
 (6, "Warlord's Trinkets", ["abyssal_signet", "kings_grave_coin", "hound_tag", "crypt_lantern_charm"]),
]
tq = [Q("hub", "The Trinket Shelf", ["Rings, pendants, belts and charms. Each carries a story, and a small power.", "Aldric: \"A pocketful of luck beats a pocketful of steel.\""], check(), [coins("copper", 5)], after=[], icon="minecraft:amethyst_shard")]
for T, name, ids in TR:
    tq.append(Q("t%d_a" % T, name + " I", ["Gather the first half of the tier's trinkets."], [item("crownfall:" + i) for i in ids[:len(ids) // 2]], [coins("silver" if T < 4 else "gold", 2 + T), xpr(60 * T)], after=["hub" if T == 1 else "t%d_b" % (T - 1)], icon="crownfall:" + ids[0]))
    tq.append(Q("t%d_b" % T, name + " II", ["Gather the rest. Curios slots are limited; the shelf isn't."], [item("crownfall:" + i) for i in ids[len(ids) // 2:]], [crate("crate_t%d" % T), xpr(60 * T)], after=["t%d_a" % T], icon="crownfall:" + ids[-1]))
tq.append(Q("all", "The Whole Shelf", ["Every trinket of the realm, on a single shelf."], check(), [crate("crate_t6"), coins("crown", 1)], after=["t6_b"], icon="minecraft:chest", size=1.5))
trinkets = chapter("c_trinkets", "Trinket Shelf", "crownfall:copper_band", tq)

# ---------- Oaths ----------
OATHS = [("sun", "Oath of the Sun", "Holy, healing, warm.", "minecraft:zombie", "minecraft:sunflower"),
         ("tide", "Oath of the Tide", "Water, mobility.", "minecraft:drowned", "minecraft:prismarine_shard"),
         ("iron", "Oath of Iron", "Defence, discipline.", "minecraft:iron_golem", "minecraft:iron_block"),
         ("wild", "Oath of the Wild", "Nature, regeneration.", "crownfall:thornling", "minecraft:oak_sapling"),
         ("ember", "Oath of the Ember", "Fire, damage.", "minecraft:blaze", "minecraft:blaze_powder"),
         ("grave", "Oath of the Grave", "Lifesteal, less healing.", "crownfall:grave_hound", "minecraft:bone")]
oq = [Q("hub", "Shrines of the Realm", ["Shrines stand along old roads. Each asks a question and answers with a perk and a drawback.", "Find any Oath shrine."], check(), [coins("silver", 2)], after=[], icon="minecraft:lectern")]
for k, n, f, mob, ic in OATHS:
    oq.append(Q(k, n, [f, "Pass the shrine's trial, then swear."], kill(mob, 12), [crate("crate_t3"), xpr(200)], after=["hub"], icon=ic))
oq.append(Q("respec", "A Change of Heart", ["You may swear a new Oath, for a price.", "Change your Oath once."], check(), [coins("silver", 2)], after=["sun", "tide"], icon="minecraft:book", optional=True))
oaths = chapter("c_oaths", "Oath Trials", "minecraft:lectern", oq)

# ---------- Tomes (lore) ----------
TOMES = [
 ("prologue", "Tome: The Burned Village", "A notebook found in the ashes. Someone was writing to a daughter.", struct("minecraft:village_plains")),
 ("pentarchy", "Tome: The Pentarchy", "Five guardians, five oaths, one king.", struct("crownfall:ruined_cathedral")),
 ("elowen", "Tome: Elowen's Songs", "A child's songbook. The last page is torn out.", struct("crownfall:canopy_ruins")),
 ("brannoc", "Tome: Brannoc's Regret", "A smith's log. \"I made it too well.\"", struct("crownfall:rail_cart_dungeon")),
 ("corwen", "Tome: The Admiral's Log", "A ship's log with a little drawing at the bottom.", struct("crownfall:coral_cathedral")),
 ("hollin", "Tome: Hollin's Letters", "Letters to a friend who didn't write back.", struct("crownfall:kings_crypt")),
 ("seraphine", "Tome: A Squire's Diary", "She idolised him. It's all over the pages.", struct("crownfall:storm_citadel")),
 ("caedmon", "Tome: The King's Bargain", "What he wrote when no one would read it.", struct("crownfall:throne_hall")),
]
tomq = []
for i, (k, n, f, g) in enumerate(TOMES):
    tomq.append(Q(k, n, [f, "Find the tome in the ruin where it lies."], g, [xpr(100 + 40 * i), coins("silver" if i < 4 else "gold", 2)], after=[] if i == 0 else None, icon="minecraft:written_book"))
tomq.append(Q("chronicle", "Chronicle of the Realm", ["The whole story, read.", "Read every tome."], check(), [crate("crate_t7")], after=[t[0] for t in TOMES], icon="minecraft:enchanted_book", size=1.5))
tomes = chapter("c_tomes", "Tomes and Lore", "minecraft:written_book", tomq)

CHAPTERS = [bestiary, trinkets, oaths, tomes]

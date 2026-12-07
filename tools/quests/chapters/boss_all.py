from qdsl import *

# key, name, entity, tier, kill line, ascension line, last line
CUSTOM = [
 ("bandit_lord", "The Bandit Lord", 1, "A knight turned bandit to feed his village.", "He remembers the first fight, and is a little ashamed of it.", "He fights with a knight's form again."),
 ("fallen_paladin", "The Fallen Paladin", 2, "He dies thanking you.", "Cursed again, and gladder for it. Hit harder this time.", "A bell tolls for him anyway."),
 ("thornmother", "The Thornmother", 3, "Lady Maelis, who taught a girl the names of birds.", "The forest grew back thorned. It remembers you.", "The starlings came back."),
 ("witch_queen", "The Witch-Queen of the Mire", 3, "The swamp's own queen, with a cure for every curse and a curse for every cure.", "Her mire has deepened. Bring cleansing.", "Her hags weep in the reeds."),
 ("forgefather", "Forgefather", 4, "Brannoc, who forged the Crown and blamed himself ever since.", "He welded himself even tighter. Break the new plating.", "The anvils fall silent."),
 ("drowned_king", "The Drowned King", 5, "Admiral Corwen, who drowned a city to keep a promise.", "The tide rises faster. The promise is the same.", "She'd have loved the tide."),
 ("gilded_colossus", "The Gilded Colossus", 5, "A giant of gold, with a very specific weak point.", "More gold, less patience. Aim well.", "Gold falls like rain."),
 ("storm_paladin", "The Storm Paladin", 6, "Aldric's squire, who became the storm.", "She is louder now, and not by choice.", "Silence, then the ribbon."),
 ("hollow_king", "The Hollow King", 6, "Hollin the Steadfast, who waited for his friend.", "He remembers less each time. You remember for him.", "He says Aldric's name once more."),
 ("void_sovereign", "The Void Sovereign", 7, "Herald of the Emperor, holding open a door to nowhere.", "The door opens wider. Mind the edge.", "The void exhales."),
 ("siege_warlord", "The Siege Warlord", 5, "He comes for every kingdom that grows too proud.", "The siege returns, bigger. Hold the walls.", "Your banners hold."),
 ("hollow_emperor", "The Hollow Emperor", 8, "A father in an empty suit of armor.", "He hasn't forgotten you. He's learned.", "Caedmon, for just a moment."),
]
t = []
for k, n, T, a, b, c in CUSTOM:
    extra = [mapr("witch_lair")] if k == "witch_queen" else []
    t.append(Q(k, n, [a, "Defeat " + n + "." + (" Reward: a map to the Witch Lair." if extra else "")], kill("crownfall:" + k), [crate("boss_t%d" % T), xpr(120 * T + 100)] + extra, after=[], icon="crownfall:%s_spawn_egg" % k))
t.append(Q("echo_candle", "A Candle for the Fallen", ["Some memories refuse to end. A Remembrance Candle lets you face them again.",
           "Craft a Remembrance Candle (a candle, an amethyst shard and 4 emeralds). Light it on the altar of a boss you have beaten to fight its Echo: Remembered, then Haunting, then Undying."],
           item("crownfall:remembrance_candle"), [ritem("crownfall:remembrance_candle", 1), xpr(100)], after=["bandit_lord"], icon="minecraft:white_candle", optional=True))
for k, n, T, a, b, c in CUSTOM:
    how = ("Return when you are stronger: the siege comes back bigger. Defeat " + n + " again.") if k == "siege_warlord" else \
          ("Light a Remembrance Candle on its altar to call its Echo, and defeat it. Each rank you beat unlocks the next.")
    t.append(Q(k + "_asc", n + " (Echo)", [b, how], kill("crownfall:" + k), [crate("boss_t%d" % min(8, T + 1)), ritem("crownfall:echo_shard", 2), xpr(200 * T)], after=[k, "echo_candle"] if k != "siege_warlord" else [k], icon="crownfall:%s_spawn_egg" % k, optional=True))

# The 0.6 lore bosses: optional, called with an item. A small hunt quest hands out the item.
LORE = [
    ("goblin_king", "Grubnak, the Goblin King", 1, "goblin_war_drum", "crownfall:goblin", 10, "Goblin Drums",
     "The goblins drum at night. Someone big is listening.", "He became king because nobody else would feed the little ones.",
     "Beat the War Drum on the ground anywhere in the Overworld."),
    ("bell_warden", "Brother Osric, the Bell-Warden", 2, "cracked_bell_clapper", "crownfall:cursed_templar", 8, "The Silent Bell",
     "The cathedral bell is gone. Its clapper is still out there.", "He rang for her every hour. Jump the toll; strike the bell on his back when he kneels.",
     "Strike the clapper on the ground in the Overworld, at night."),
    ("ash_apprentice", "Kell the Ash-Apprentice", 4, "brannocs_tongs", "crownfall:forgefather", 1, "Brannoc's Tongs",
     "The Forgefather's tongs are polished bright. Someone kept them that way.", "He kept the coals lit for twenty years. Fire resistance helps.",
     "Use the tongs on the ground in the Nether or the Emberforge Highlands."),
    ("gravewarden", "The Gravewarden", 6, "grave_key", "crownfall:hollow_cultist", 6, "The Grave-Key",
     "The Hollow priests carry a key that fits every tomb.", "Old Wenn buries the living. If he buries a friend, hit him to dig them out.",
     "Turn the key in the ground of the Hollow Necropolis."),
]
for k, n, T, call, hunt, hn, htitle, hflav, flav, how in LORE:
    t.append(Q(k + "_call", htitle, [hflav, "Defeat %d of them. Reward: what calls %s." % (hn, n) if hn > 1 else "Defeat it. It drops the tongs; this quest gives you a spare."],
               kill(hunt, hn), [ritem("crownfall:" + call, 1), xpr(60 * T)], after=[], icon="crownfall:" + call, optional=True))
    t.append(Q(k, n, [flav, how + " Then defeat " + n + "."], kill("crownfall:" + k), [crate("boss_t%d" % T), xpr(120 * T + 100)],
               after=[k + "_call"], icon="crownfall:%s_spawn_egg" % k, optional=True))
t.append(Q("first_blood", "First Blood", ["Every legend starts with a first kill.", "Defeat any story boss."], kill("crownfall:bandit_lord"), [xpr(50)], after=[], icon="minecraft:iron_sword"))
t.append(Q("master", "Master of Bounties", ["The board is clear. The realm sleeps easier.", "Defeat every custom boss."], [kill("crownfall:" + c[0]) for c in CUSTOM], [crate("crate_t8"), coins("crown", 3)], after=[c[0] for c in CUSTOM], icon="minecraft:wither_skeleton_skull", size=1.5))
custom = chapter("b_custom", "Boss Bounties: Crownfall's Own", "crownfall:hollow_emperor_spawn_egg", t)

M = []
def mb(key, title, ent, T, flav, icon, after=None, opt=True):
    M.append(Q(key, title, [flav, "Defeat " + title + "."], kill(ent), [crate("boss_t%d" % T), xpr(100 * T + 100)], after=[] if after is None else after, optional=opt, icon=icon))
mb("wroughtnaut", "Ferrous Wroughtnaut", "mowziesmobs:ferrous_wroughtnaut", 1, "Iron, anger and a very big axe.", "mowziesmobs:wroughtnaut_spawn_egg")
mb("frostmaw", "Frostmaw", "mowziesmobs:frostmaw", 2, "A mammoth of the frozen north.", "mowziesmobs:frostmaw_spawn_egg")
mb("barako", "Barako, the Sun Chief", "mowziesmobs:umvuthi", 3, "He wants a fair fight. You will want a fair fight too.", "mowziesmobs:umvuthi_spawn_egg")
mb("cornelia", "Captain Cornelia", "aquamirae:captain_cornelia", 2, "A ghost pirate captain with a frozen heart.", "aquamirae:captain_cornelia_spawn_egg")
mb("ignis", "Ignis", "cataclysm:ignis", 4, "A knight whose sword is a flame.", "cataclysm:ignis_spawn_egg")
mb("monstrosity", "Netherite Monstrosity", "cataclysm:netherite_monstrosity", 4, "Molten and furious.", "cataclysm:netherite_monstrosity_spawn_egg")
mb("harbinger", "The Harbinger", "cataclysm:the_harbinger", 6, "Machine-mind of a forgotten age.", "cataclysm:the_harbinger_spawn_egg")
mb("remnant", "Ancient Remnant", "cataclysm:ancient_remnant", 6, "A sand-wrapped guardian of an old desert vault.", "cataclysm:ancient_remnant_spawn_egg")
mb("leviathan", "The Leviathan", "cataclysm:the_leviathan", 5, "It rules the deep sea like a bad dream.", "cataclysm:the_leviathan_spawn_egg")
mb("maledictus", "Maledictus", "cataclysm:maledictus", 6, "Cursed sands and a cursed grin.", "cataclysm:maledictus_spawn_egg")
mb("guardian", "Ender Guardian", "cataclysm:ender_guardian", 7, "A void-warden who never sleeps.", "cataclysm:ender_guardian_spawn_egg")
mb("lich", "The Night Lich", "bosses_of_mass_destruction:lich", 3, "Magic, missiles, moonlight.", "bosses_of_mass_destruction:soul_star")
mb("obsidilith", "Obsidilith", "bosses_of_mass_destruction:obsidilith", 4, "A pillar of fury in the Nether.", "bosses_of_mass_destruction:obsidilith_rune")
mb("blossom", "Void Blossom", "bosses_of_mass_destruction:void_blossom", 7, "It blooms where the world ends.", "bosses_of_mass_destruction:void_blossom")
mb("gauntlet", "The Gauntlet", "bosses_of_mass_destruction:gauntlet", 6, "A fist the size of a house.", "bosses_of_mass_destruction:gauntlet_blackstone")
mb("wither", "The Wither", "minecraft:wither", 4, "A lesson in humility.", "minecraft:nether_star", opt=False)
mb("elder", "Elder Guardian", "minecraft:elder_guardian", 2, "An ancient eye that never closes.", "minecraft:elder_guardian_spawn_egg")
mb("warden", "The Warden", "minecraft:warden", 6, "A creature of silence.", "minecraft:warden_spawn_egg")
mb("dragon", "The Ender Dragon", "minecraft:ender_dragon", 7, "The beast at the edge of the world.", "minecraft:dragon_head", opt=False)
mb("slider", "The Slider", "aether:slider", 5, "A block with a temper.", "aether:slider_spawn_egg")
mb("valkyrie", "Valkyrie Queen", "aether:valkyrie_queen", 5, "A duelist of the sky.", "aether:valkyrie_queen_spawn_egg")
mb("sun_spirit", "Sun Spirit", "aether:sun_spirit", 5, "Light made angry.", "aether:sun_spirit_spawn_egg")
mb("naga", "The Twilight Naga", "twilightforest:naga", 3, "A snake the length of a feast.", "twilightforest:naga_spawn_egg")
mb("hydra", "The Twilight Hydra", "twilightforest:hydra", 3, "Many heads, one bad idea.", "twilightforest:hydra_spawn_egg")
mb("snow_queen", "The Snow Queen", "twilightforest:snow_queen", 3, "A queen of ice with a very long memory.", "twilightforest:snow_queen_spawn_egg")
mb("yeti", "The Alpha Yeti", "twilightforest:alpha_yeti", 3, "A cold, cuddly nightmare.", "twilightforest:alpha_yeti_spawn_egg")
mb("stalker", "The Stalker", "deeperdarker:stalker", 6, "It follows you home.", "deeperdarker:stalker_spawn_egg")
mb("guardian_ug", "Forgotten Guardian", "undergarden:forgotten_guardian", 6, "Stone and sorrow.", "undergarden:forgotten_guardian_spawn_egg")
mb("summoner", "The Summoner", "blue_skies:summoner", 5, "He knows too many spirits.", "blue_skies:summoner_spawn_egg")
mb("alchemist", "The Alchemist", "blue_skies:alchemist", 5, "Experiments on his guests.", "blue_skies:alchemist_spawn_egg")
mb("crusher", "Starlit Crusher", "blue_skies:starlit_crusher", 5, "A very big, very bright rock.", "blue_skies:starlit_crusher_spawn_egg")
mb("arachnarch", "Arachnarch", "blue_skies:arachnarch", 5, "Eight legs and eight bad ideas.", "blue_skies:arachnarch_spawn_egg")
modded = chapter("b_modded", "Boss Bounties: Foreign Foes", "minecraft:nether_star", M)
M.append(Q("slayer", "Slayer of Foreign Foes", ["You've walked into other kingdoms' nightmares and walked out.", "Defeat the Wither, the Dragon and the Warden."], [kill("minecraft:wither"), kill("minecraft:ender_dragon"), kill("minecraft:warden")], [crate("crate_t7"), coins("crown", 2)], after=["wither", "dragon", "warden"], size=1.5, icon="minecraft:netherite_sword"))
CHAPTERS = [custom, modded]

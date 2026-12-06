from qdsl import *

def seq(key, title, icon, rows, pre):
    qs = []
    for i, r in enumerate(rows):
        k, name, flav, goal, rew = r
        qs.append(Q(k, name, flav, goal, rew, after=[] if i == 0 else None, icon=icon if i == 0 else None))
    return chapter(pre + key, title, icon, qs)

M = [
 ("first_spell", "A Spark of Magic", ["Magic is a door that only opens inward.", "Learn your first spell in a spellbook."], adv("minecraft:story/enchant_item"), [xpr(60), coins("copper", 8)]),
 ("novice", "Novice Spellbook", ["Pages that hum.", "Craft a spell book."], item("irons_spellbooks:copper_spell_book"), [xpr(80)]),
 ("scroll", "Scrolls and Inks", ["Ink is mana in a bottle.", "Craft an inscription table."], item("irons_spellbooks:inscription_table"), [coins("silver", 1)]),
 ("ars_book", "Worn Notebook", ["Ars Nouveau begins with a book and a promise.", "Craft a worn notebook."], item("ars_nouveau:worn_notebook"), [xpr(60)]),
 ("source", "Source Jar", ["The world is full of magic if you look.", "Craft a source jar."], item("ars_nouveau:source_jar"), [coins("silver", 1)]),
 ("novice_c", "Novice Caster", ["Ars Nouveau spell, first cast.", "Craft a novice spell book."], item("ars_nouveau:novice_spell_book"), [xpr(100)]),
 ("evoker", "Evoker's Test", ["Illagers do it badly. You can do it well.", "Defeat evokers."], kill("minecraft:evoker", 3), [crate("crate_t2")]),
 ("tier2", "Second Circle", ["Tier 2 spells require a tier of stage.", "Reach the Knight's Seal."], gate(2), [xpr(150)]),
 ("fire", "Fire School", ["Fire is honest.", "Defeat blazes with fire spells."], kill("minecraft:blaze", 6), [coins("silver", 3)]),
 ("ice", "Ice School", ["Cold is patient.", "Defeat strays."], kill("minecraft:stray", 8), [coins("silver", 3)]),
 ("lightning", "Lightning School", ["The sky's own sword.", "Defeat storm elementals."], kill("crownfall:storm_elemental", 6), [crate("crate_t6")]),
 ("holy", "Holy School", ["Light against the hollow.", "Defeat hollow cultists."], kill("crownfall:hollow_cultist", 8), [coins("gold", 2)]),
 ("blood", "Blood School", ["A price, always.", "Defeat vampires or hags."], kill("crownfall:mire_hag", 2), [coins("silver", 3)]),
 ("ender", "Ender School", ["Space bends for the patient.", "Defeat endermen."], kill("minecraft:enderman", 10), [coins("gold", 3)]),
 ("nature", "Nature School", ["Roots and rain.", "Defeat thornlings."], kill("crownfall:thornling", 10), [coins("silver", 4)]),
 ("evocation", "Evocation", ["Big, loud and dangerous.", "Defeat the Night Lich."], kill("bosses_of_mass_destruction:lich", 1), [crate("boss_t3")]),
 ("familiar", "A Familiar", ["A creature of your own making.", "Summon a familiar."], item("ars_nouveau:summon_focus"), [xpr(150)]),
 ("glyph", "Glyph Mastery", ["More glyphs, more mind.", "Learn any five glyphs."], check(), [crate("crate_t4")]),
 ("spellblade", "Spellblade", ["The sword and the book agree.", "Defeat the Forgefather with a spell."], kill("crownfall:forgefather", 1), [crate("boss_t4")]),
 ("archmage", "Archmage", ["Magic made visible.", "Complete the Second Circle and defeat the Drowned King."], [gate(5), kill("crownfall:drowned_king", 1)], [crate("boss_t5")]),
 ("elemental", "Ars Elemental", ["The four elements, in one hand.", "Craft an elemental focus."], item("ars_elemental:fire_focus"), [coins("gold", 2)]),
 ("hexerei", "Hexerei", ["A broom, a book, a cauldron.", "Craft a willow broom."], item("hexerei:willow_broom"), [coins("silver", 3)]),
 ("occult", "Occultism", ["The deep rites.", "Craft a ritual dowsing rod."], item("occultism:divination_rod"), [coins("silver", 3)]),
 ("forbidden", "Forbidden Arcanus", ["Knowledge has a price.", "Craft a hephaestus forge."], item("forbidden_arcanus:hephaestus_forge"), [coins("gold", 2)]),
 ("grandmage", "Grandmage", ["The archmage's last lesson.", "Defeat the Hollow King and the Storm Paladin."], [kill("crownfall:hollow_king", 1), kill("crownfall:storm_paladin", 1)], [crate("boss_t6"), coins("crown", 1)]),
]
magic = seq("magic", "The Arcane Paths", "minecraft:enchanted_book", M, "m_")
mq = {q.key: q for q in magic["quests"]}
for k, a in [("novice", ["first_spell"]), ("scroll", ["novice"]), ("ars_book", ["first_spell"]), ("source", ["ars_book"]), ("novice_c", ["source"]),
             ("evoker", ["novice"]), ("tier2", ["evoker", "novice_c"]), ("fire", ["tier2"]), ("ice", ["tier2"]), ("lightning", ["tier2"]), ("holy", ["tier2"]),
             ("blood", ["tier2"]), ("ender", ["tier2"]), ("nature", ["tier2"]), ("evocation", ["fire", "ice"]), ("familiar", ["novice_c"]), ("glyph", ["familiar"]),
             ("spellblade", ["evocation"]), ("archmage", ["spellblade", "glyph"]), ("elemental", ["novice_c"]), ("hexerei", ["first_spell"]), ("occult", ["first_spell"]),
             ("forbidden", ["occult"]), ("grandmage", ["archmage", "lightning", "holy"])]:
    mq[k].after = a
CHAPTERS = [magic]

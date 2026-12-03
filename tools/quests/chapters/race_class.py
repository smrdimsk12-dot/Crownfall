from qdsl import *

RACES = [
 ("human", "Human", "Stubborn, adaptable, always one more try.", "minecraft:zombie", "minecraft:villager_spawn_egg", "Humans earn skill points faster. Prove that you deserve them: level up in the wild."),
 ("wood_elf", "Wood Elf", "Quiet steps, quick arrows.", "crownfall:wild_elf", "minecraft:arrow", "You draw faster and fall softly. Hunt wild elves in their own woods."),
 ("dwarf", "Dwarf", "Stone is a conversation, and you start it.", "crownfall:dwarven_automaton", "minecraft:iron_pickaxe", "Mining speed is yours. Put the ringing automatons to rest."),
 ("orc", "Half-Orc", "Strength and a short temper.", "minecraft:vindicator", "minecraft:iron_axe", "Mobs flee when you roar. Test it on vindicators."),
 ("halfling", "Halfling", "Small, lucky and unreasonably brave.", "minecraft:spider", "minecraft:rabbit_foot", "Stealth is a gift. Sneak up on spiders and win."),
 ("merfolk", "Merfolk", "The tide knows your name.", "crownfall:tide_wraith", "minecraft:heart_of_the_sea", "Water breathing, water speed. Cleanse the tide-wraiths."),
 ("sun_touched", "Sun-touched", "Light on your shoulders.", "minecraft:zombie_villager", "minecraft:sunflower", "Holy damage, sun regen. Smite the undead."),
 ("stoneborn", "Stoneborn", "Heavy, patient and unstoppable.", "crownfall:grave_hound", "minecraft:stone", "Knockback immunity. Stand against grave hounds."),
 ("fae", "Fae-kin", "Blink and you've missed it.", "minecraft:evoker", "minecraft:amethyst_shard", "Blink-step and magic power. Out-trick evokers."),
 ("beastkin", "Beastkin", "Sprint, scent, instinct.", "crownfall:grey_stag", "minecraft:rabbit_hide", "Tracking by scent. Hunt the Grey Stag, humbly."),
]
rq = []
for k, n, flav, mob, ic, tip in RACES:
    rq.append(Q(k + "_walk", "Walk as a " + n, [flav, tip.split(".")[0] + "."], check(), [coins("copper", 5), xpr(40)], after=[], icon="minecraft:player_head"))
    rq.append(Q(k + "_trial", n + ": Trial", [tip, "A race is a promise you keep."], kill(mob, 6), [crate("crate_t1"), xpr(100)], after=[k + "_walk"], icon=ic))
races = chapter("r_races", "Races of the Realm", "minecraft:player_head", rq)

CLASSES = [
 ("knight", "Knight", "Steel, shield and sworn word.", "minecraft:zombie", "minecraft:iron_sword", "crate_t2"),
 ("paladin", "Paladin", "Holy light on a heavy blade.", "minecraft:husk", "minecraft:golden_sword", "crate_t3"),
 ("ranger", "Ranger", "Arrows from the shadows.", "crownfall:wild_elf", "minecraft:bow", "crate_t2"),
 ("berserker", "Berserker", "Fury is a fine armor.", "minecraft:vindicator", "minecraft:iron_axe", "crate_t2"),
 ("rogue", "Rogue", "A dagger and good timing.", "crownfall:bandit", "minecraft:iron_sword", "crate_t1"),
 ("battlemage", "Battlemage", "Blade in one hand, bolt in the other.", "minecraft:evoker", "minecraft:blaze_rod", "crate_t3"),
 ("cleric", "Cleric", "Healing hands, hard prayers.", "minecraft:zombie_villager", "minecraft:golden_apple", "crate_t2"),
 ("warden_c", "Warden", "The wall that doesn't move.", "minecraft:iron_golem", "minecraft:shield", "crate_t3"),
 ("lancer", "Lancer", "Mounted charges, bright pennons.", "minecraft:pillager", "minecraft:saddle", "crate_t2"),
 ("spellblade", "Spellblade", "A sword that remembers spells.", "minecraft:witch", "minecraft:enchanted_book", "crate_t3"),
]
cq = []
for k, n, flav, mob, ic, cr in CLASSES:
    cq.append(Q(k + "_call", "Answer the Call: " + n, [flav, "Take up the calling in the quest book."], check(), [coins("copper", 8), xpr(50)], after=[], icon=ic))
    cq.append(Q(k + "_perk", n + ": Prove the Perk", ["Every class has two or three perks and one drawback. Learn all of them.", "Beat a pack of foes using your class's strengths."], kill(mob, 10), [coins("silver", 2), xpr(120)], after=[k + "_call"], icon=ic))
    cq.append(Q(k + "_arms", n + ": Arms and Armor", ["Your class armor set and weapon come from this line. Not from a chest, from the work.", "Earn them by defeating a champion."], [kill("crownfall:bandit_captain", 1), gate(1)], [crate(cr), xpr(200)], after=[k + "_perk"], icon=ic))
classes = chapter("r_classes", "Callings of the Realm", "minecraft:iron_sword", cq)
CHAPTERS = [races, classes]

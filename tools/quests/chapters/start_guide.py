from qdsl import *

# "Start Here": short read-me quests. Checkmarks only; nothing here gates the story.
G = []
def g(key, title, sub, text, icon, after, reward=None):
    G.append(Q(key, title, text, check(), reward or [coins("copper", 2)], after=after, icon=icon, sub=sub))

g("welcome", "How to Play Crownfall", "Read these quests first. They are short.", [
  H("Welcome, traveller"),
  "&fCrownfall is a medieval RPG. The kingdom fell, the Crown shattered, and you climb back up one tier at a time.",
  "&fThe story is told in the &6Main Story &fchapters. The &6Your Path &fchapter always tells you where you are and what to do next.",
  tip("Tip: right-click Ser Aldric any time and he prints a \"Next step\" line every time."),
  warn("Lost? Open &6Your Path &cand read the first quest you have not finished.")],
  "minecraft:writable_book", [], [ritem("minecraft:bread", 4)])
g("tiers", "The Tier Ladder", "Nine tiers, Peasant to Legend", [
  H("Nine tiers, one story boss each"),
  "&fT0 &6Peasant &f(lvl 1-5): wood, stone, copper. T1 &6Squire &f(5-15): iron to Squire's Steel.",
  "&fT2 &6Knight &f(15-25): Knightsteel. T3 &6Templar &f(25-38): Twilight and Wildwood gear.",
  "&fT4 &6Champion &f(38-50): Emberforged Steel. T5 &6Paladin &f(50-62): Sunforged Gold.",
  "&fT6 &6Warlord &f(62-75): Abyssal Iron. T7 &6Crownbearer &f(75-90): Crownsteel.",
  "&fT8 &6Legend &f(90-100): Eternium and the Ascension.",
  warn("A player two tiers below an area usually dies fast there. Climb in order.")],
  "minecraft:golden_helmet", ["welcome"])
g("levels", "Levels and Stat Points", "Press K", [
  H("Level up, spend points"),
  "&fEvery kill and quest gives experience. Each level gives you stat points in &6Ascend RPG Core&f.",
  tip("Press K to open your character sheet and spend your stat points."),
  "&fGood early picks: &6Vitality &ffor health and &6Strength &for &6Dexterity &fdepending on your weapon.",
  "&fYou can respec later, so do not be afraid to experiment."],
  "minecraft:experience_bottle", ["welcome"])
g("skilltree", "The Passive Skill Tree", "Unlocked with the Squire's Spurs", [
  H("A tree of perks"),
  "&fBeat the &eBandit Lord &fand the Squire's Spurs wake the &6Passive Skill Tree&f.",
  "&fEach level gives you skill points. Spend them on health, damage, speed, magic and more.",
  tip("Pick a path that fits your class, then spend a few points in defence. Dodging only saves you so often.")],
  "minecraft:oak_sapling", ["welcome"])
g("origins", "Races and Classes", "Your Origin is your style", [
  H("Who are you?"),
  "&fYour &6race &fand &6class &f(from Origins) give you perks and one drawback. Pick them from the Origins screen.",
  "&fSome races cannot do everything. For example a Revenant does not sleep, so quests never ask anyone to sleep.",
  tip("The Race and Class chapters list each calling's trial and gear. They are optional but they pay."),
  warn("Origins are chosen once, so read the perk text before you click.")],
  "minecraft:player_head", ["welcome"])
g("gates", "The Gates of Power", "Each story boss unlocks the next tier", [
  H("Why you cannot use that sword yet"),
  "&fEach tier's story boss is a &6gate&f. Beating it unlocks the next tier's materials, recipes and places.",
  "&fUntil then, items of the next tier &ccannot be picked up, equipped or used&f, and dimension portals refuse you.",
  tip("Tip: do not panic if a chest item is locked. It means you have not beaten the gate boss yet."),
  "&fThe ladder: &eBandit Lord &f> &eFallen Paladin &f> &eThornmother &f> &eForgefather &f> &eDrowned King &f> &eHollow King &f> &eStorm Paladin &f> &eEnder Dragon &f> &eHollow Emperor&f."],
  "minecraft:iron_bars", ["tiers"])
g("keepsakes", "Keepsakes", "A last memory from every boss", [
  H("They were people once"),
  "&fEvery story boss drops a &6Keepsake&f: a ring, a drawing, a letter from the person they used to be.",
  "&fRight-click it to read it. Each one unlocks a page of the Chronicle with the memory behind it.",
  tip("Keep them safe. They are worth reading, and the whole story is told through them.")],
  "minecraft:paper", ["gates"])
g("waystones", "Waystones and Travel", "Fast travel, unlocked at Squire", [
  H("Remember the old roads"),
  "&fAfter the Bandit Lord, &6Waystones &fcome alive. Right-click one to attune it, then travel between your attuned stones.",
  "&fTravel costs XP or items, so keep a spare stack in your pack.",
  tip("Attune a waystone near every base and every boss arena. A fast way home after a wipe is worth gold.")],
  "waystones:waystone", ["gates"])
g("kingdom_info", "Your Kingdom", "MineColonies and Villager Recruits", [
  H("Found a kingdom"),
  "&fCraft a &6Banner of the Realm &fto start a colony with &6MineColonies&f: place a Town Hall, a Builder, a Farmer and more.",
  "&fHire soldiers with &6Villager Recruits &f(archers, shield guards, lancers) and make them your army.",
  tip("Your Kingdom chapter walks you through it step by step."),
  warn("Raiders and the Siege Warlord attack bigger colonies. Build guard towers and a barracks.")],
  "minecraft:white_banner", ["gates"])
g("combat", "Fighting Well", "Dodge, block, parry", [
  H("This game rewards skill"),
  "&6Better Combat: &fswing in an arc, hold attack for a heavy swing. Weapons hit everything in their arc.",
  "&6Combat Roll: &fdodge to the side. The roll gives you a brief moment where you cannot be hit. Time it right before a hit lands.",
  "&6Shield: &fhold to block. Raise it right before a hit to &6parry &fand stagger your foe.",
  tip("Tip: bosses telegraph their big attacks with a wind-up. Learn the wind-up, then punish after the attack.")],
  "minecraft:shield", ["origins", "levels"])
g("gear_tips", "What to Bring", "Always carry these", [
  H("A good pack"),
  "&fFood &f(a stack of cooked meat), &6healing potions&f, a spare weapon, torches, a bed or respawn waystone.",
  "&fA &6shield &fand a &6bow &fcover almost every fight. Wear a full armor set of your tier.",
  tip("Before a boss, open its &6Prepare for... &aquest. It lists level, armor, weapon, trinkets and fight tips."),
  tip("Trinkets (rings, belts, charms) go in the Curios slots on your inventory screen.")],
  "minecraft:chest", ["combat"])
g("how_to_use", "Using the Quest Book", "Where you are, where to go", [
  H("The map on your wall"),
  "&6Your Path &fshows your current goal. &6Main Story &fholds the tier chapters, each with a Prepare quest before every boss.",
  "&fLocked quests show a padlock. Finish the quests that point to them. If you already did the task, the quest finishes the moment it unlocks.",
  tip("Hover a quest for a subtitle that sums up its goal. Click it for details and rewards."),
  tip("Explorer maps rewarded by quests point you to the next place. Right-click a map to see the marker.")],
  "minecraft:compass", ["gear_tips"], [coins("copper", 5), xpr(30)])

start = chapter("guide", "Start Here", "minecraft:writable_book", G,
                subtitle=["New to Crownfall? Read these, then open &6Your Path&r."])
CHAPTERS = [start]

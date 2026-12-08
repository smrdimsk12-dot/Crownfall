// Crownfall: end-of-dungeon chests (marko 2026-12-08: "after clearing such a difficult dungeon there should be a lot
// better loot in these chests"). The last chest of a hard dungeon gets a finale roll on top of its own loot and the
// distance kit (loot.js): an Adventurer's Pack, enchanted gear, valuables and, for the hardest, a rare find.
// Strength 1 = slightly better, 2 = clearly better, 3 = a lot better. base = the gear tier the dungeon is worth even
// near spawn (0..4, same scale as global.crownfallKitTier).
const $CFFinaleEnchant = Java.loadClass('net.minecraft.world.item.enchantment.EnchantmentHelper')

// table id -> [strength, base tier]
const CF_FINALE = {
  // When Dungeons Arise: the top / treasure room after the climb or the boss room
  'dungeons_arise:chests/infested_temple/infested_temple_top_treasure': [3, 2],
  'dungeons_arise:chests/thornborn_towers/thornborn_towers_top_treasure': [3, 2],
  'dungeons_arise:chests/plague_asylum/plague_asylum_treasure': [3, 2],
  'dungeons_arise:chests/keep_kayra/keep_kayra_treasure': [3, 2],
  'dungeons_arise:chests/shiraz_palace/shiraz_palace_treasure': [3, 2],
  'dungeons_arise:chests/heavenly_conqueror/heavenly_conqueror_treasure': [3, 3],
  'dungeons_arise:chests/heavenly_challenger/heavenly_challenger_treasure': [2, 2],
  'dungeons_arise:chests/heavenly_rider/heavenly_rider_treasure': [2, 2],
  'dungeons_arise:chests/mechanical_nest/mechanical_nest_treasure': [2, 2],
  'dungeons_arise:chests/foundry/foundry_treasure': [2, 2],
  'dungeons_arise:chests/scorched_mines/scorched_mines_treasure': [2, 2],
  'dungeons_arise:chests/mining_system/mining_system_treasure': [2, 1],
  'dungeons_arise:chests/typhon/typhon_treasure': [2, 2],
  'dungeons_arise:chests/undead_pirate_ship/undead_pirate_ship_treasure': [2, 2],
  'dungeons_arise:chests/illager_fort/illager_fort_treasure': [2, 1],
  'dungeons_arise:chests/illager_galley/illager_galley_treasure': [1, 1],
  'dungeons_arise:chests/illager_corsair/illager_corsair_treasure': [1, 1],
  'dungeons_arise:chests/bandit_towers/bandit_towers_treasure': [1, 1],
  'dungeons_arise:chests/keep_kayra/keep_kayra_library_treasure': [1, 1],
  'dungeons_arise:chests/keep_kayra/keep_kayra_garden_treasure': [1, 1],
  'dungeons_arise:chests/mines_treasure_big': [1, 1],
  'dungeons_arise:chests/abandoned_temple/abandoned_temple_top': [1, 1],
  'dungeons_arise:chests/jungle_tree_house/jungle_tree_house_treasure': [1, 1],
  'dungeons_arise:chests/aviary/aviary_treasure': [1, 1],
  // Seven Seas: the big ships
  'dungeons_arise_seven_seas:chests/victory_frigate/victory_frigate_treasure': [2, 2],
  'dungeons_arise_seven_seas:chests/unicorn_galleon/unicorn_galleon_treasure': [2, 2],
  'dungeons_arise_seven_seas:chests/corsair_corvette/corsair_corvette_treasure': [1, 1],
  'dungeons_arise_seven_seas:chests/pirate_junk/pirate_junk_treasure': [1, 1],
  // Dungeon Crawl: deeper stages get better; stage 5 is the bottom (Nether) stage
  'dungeoncrawl:chests/stage_3': [1, 1],
  'dungeoncrawl:chests/stage_4': [1, 2],
  'dungeoncrawl:chests/stage_5': [2, 3],
  'dungeoncrawl:chests/treasure': [2, 2],
  'dungeoncrawl:chests/secret_room': [1, 2],
  // Dungeons Enhanced
  'dungeons_enhanced:chests/black_citadel/treasure': [3, 3],
  'dungeons_enhanced:chests/black_citadel/treasure_alt': [3, 3],
  'dungeons_enhanced:chests/tower_of_the_undead/treasure': [2, 2],
  'dungeons_enhanced:chests/monster_maze/treasure': [2, 2],
  'dungeons_enhanced:chests/jungle_monument/treasure': [2, 2]
}

const CF_FINALE_GEAR = [
  ['minecraft:iron_sword', 'minecraft:iron_axe', 'minecraft:iron_chestplate', 'minecraft:iron_leggings', 'minecraft:bow', 'minecraft:crossbow'],
  ['minecraft:iron_sword', 'minecraft:iron_chestplate', 'minecraft:diamond_sword', 'minecraft:diamond_helmet', 'minecraft:diamond_boots', 'minecraft:bow'],
  ['minecraft:diamond_sword', 'minecraft:diamond_axe', 'minecraft:diamond_helmet', 'minecraft:diamond_chestplate', 'minecraft:diamond_leggings', 'minecraft:diamond_boots', 'minecraft:bow'],
  ['minecraft:diamond_sword', 'minecraft:diamond_axe', 'minecraft:diamond_chestplate', 'minecraft:diamond_leggings', 'minecraft:trident', 'minecraft:crossbow'],
  ['minecraft:diamond_sword', 'minecraft:diamond_chestplate', 'minecraft:diamond_leggings', 'minecraft:trident', 'minecraft:netherite_scrap']
]

// [item, min, max] per strength
const CF_FINALE_VALUABLES = [
  [],
  [['minecraft:diamond', 2, 4], ['minecraft:experience_bottle', 6, 10], ['minecraft:golden_apple', 1, 1]],
  [['minecraft:diamond', 4, 8], ['minecraft:experience_bottle', 12, 18], ['minecraft:golden_apple', 2, 3], ['minecraft:emerald', 8, 16]],
  [['minecraft:diamond', 8, 12], ['minecraft:experience_bottle', 20, 32], ['minecraft:enchanted_golden_apple', 1, 1],
   ['minecraft:netherite_scrap', 2, 3], ['minecraft:emerald', 16, 24], ['apotheosis:gem_dust', 6, 12]]
]

// Pack grade per strength: [common, rare, epic, legendary] chances, rolled best first; always at least the first listed.
const CF_FINALE_PACK = [
  null,
  ['crownfall:reward_crate_common', 'crownfall:reward_crate_rare', 0.3],
  ['crownfall:reward_crate_rare', 'crownfall:reward_crate_epic', 0.25],
  ['crownfall:reward_crate_epic', 'crownfall:reward_crate_legendary', 0.2]
]

global.crownfallFinale = (loot, r, strength, tier) => {
  let s = Math.max(1, Math.min(3, strength))
  let t = Math.max(0, Math.min(4, tier))
  let pack = CF_FINALE_PACK[s]
  loot.add(Item.of(r.nextFloat() < pack[2] ? pack[1] : pack[0]))
  CF_FINALE_VALUABLES[s].forEach(v => loot.add(Item.of(v[0], v[1] + r.nextInt(v[2] - v[1] + 1))))
  let gear = CF_FINALE_GEAR[t]
  for (let i = 0; i < s; i++) {
    let stack = Item.of(gear[r.nextInt(gear.length)])
    if (stack.isEnchantable()) stack = $CFFinaleEnchant.enchantItem(r, stack, 15 + 6 * t + 5 * s, true)
    loot.add(stack)
  }
  if (s >= 2 && global.crownfallRareFind) {
    let rare = global.crownfallRareFind(r, Math.min(4, t + 1))
    if (rare) loot.add(rare)
  }
  if (s >= 3 && r.nextFloat() < 0.35) loot.add(Item.of('apotheosis:mythic_material'))
}

LootJS.modifiers(event => {
  event.addLootTypeModifier(LootType.CHEST).apply(ctx => {
    let f = CF_FINALE[String(ctx.getLootTableId())]
    if (!f) return
    let pos = ctx.getPosition()
    let t = pos ? global.crownfallKitTier(ctx.getLevel(), pos.x(), pos.z()) : 0
    let before = ctx.lootSize()
    global.crownfallFinale(ctx.getLoot(), ctx.getLevel().random, f[0], Math.max(t, f[1]) + (f[0] >= 3 ? 1 : 0))
    if (global.CROWNFALL_LOOT_DEBUG) console.info('[crownfall-finale] ' + ctx.getLootTableId() + ' strength ' + f[0] + ': ' + before + ' -> ' + ctx.lootSize())
  })
})

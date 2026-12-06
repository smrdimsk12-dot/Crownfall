// Crownfall Phase 4: loot tier caps for every chest (spec §10).
//
// Every chest loot table has a tier (generated_loot_tiers.js, from
// tools/tier-audit.py; docs/balance/loot_tiers.csv). When a chest is filled,
// any item whose tier (item tag crownfall:tier/N) is above
//   min(table tier, tier the opening player has unlocked)
// is taken out and replaced with coins, so a T1 player never finds T3 gear and
// nobody finds T6 gear in a T1 ruin. Lootr fills chests per player, so each
// player gets loot for their own tier.

const $LootStageHelper = Java.loadClass('net.darkhax.gamestages.GameStageHelper')

global.crownfallItemTier = stack => {
  for (let t = 8; t >= 2; t--) {
    if (global.crownfallStackHasTier(stack, t)) return t
  }
  return 0
}

// Highest item tier a player may hold: T1 with no gates, T(N+1) with gate_N.
global.crownfallPlayerTier = player => {
  let tier = 1
  for (let n = 1; n <= 7; n++) {
    if ($LootStageHelper.hasStage(player, 'crownfall:gate_' + n)) tier = n + 1
    else break
  }
  return tier
}

global.crownfallLootTableTier = id => {
  let t = global.CROWNFALL_LOOT_TIERS[id]
  return t === undefined ? global.CROWNFALL_LOOT_DEFAULT : t
}

// Emeralds replace what was taken out, a few more for higher tiers (money is emeralds; coins removed 2026-12-05).

// Returns the number of stacks removed. Also used by the gate test.
global.crownfallCapLoot = (loot, cap) => {
  let removed = 0
  for (let i = loot.size() - 1; i >= 0; i--) {
    let stack = loot.get(i)
    let t = global.crownfallItemTier(stack)
    if (t > cap) {
      loot.remove(i)
      loot.add(Item.of('minecraft:emerald', 1 + Math.min(t, 4) + Math.min(cap, 8)))
      removed++
    }
  }
  return removed
}

// marko 2026-12-05: no tier caps on chest loot any more (items are not locked). Instead chests get better the
// farther they are from spawn: an "adventure kit" roll with enchanted gear, gems and supplies (see bonusKit).
const $CFEnchantHelper = Java.loadClass('net.minecraft.world.item.enchantment.EnchantmentHelper')
const KIT_GEAR = [
  ['minecraft:iron_sword', 'minecraft:iron_axe', 'minecraft:iron_helmet', 'minecraft:iron_chestplate', 'minecraft:iron_leggings', 'minecraft:iron_boots', 'minecraft:bow', 'minecraft:shield'],
  ['minecraft:iron_sword', 'minecraft:iron_chestplate', 'minecraft:diamond_sword', 'minecraft:diamond_helmet', 'minecraft:diamond_boots', 'minecraft:crossbow', 'minecraft:bow'],
  ['minecraft:diamond_sword', 'minecraft:diamond_axe', 'minecraft:diamond_helmet', 'minecraft:diamond_chestplate', 'minecraft:diamond_leggings', 'minecraft:diamond_boots', 'minecraft:bow'],
  ['minecraft:diamond_sword', 'minecraft:diamond_axe', 'minecraft:diamond_chestplate', 'minecraft:diamond_leggings', 'minecraft:netherite_scrap', 'minecraft:trident']
]
const KIT_SUPPLIES = [
  [['minecraft:bread', 6], ['minecraft:iron_ingot', 4], ['minecraft:emerald', 4]],
  [['minecraft:golden_carrot', 6], ['minecraft:diamond', 2], ['minecraft:experience_bottle', 6], ['minecraft:emerald', 8]],
  [['minecraft:golden_apple', 2], ['minecraft:diamond', 4], ['minecraft:experience_bottle', 10], ['minecraft:emerald', 12]],
  [['minecraft:golden_apple', 3], ['minecraft:diamond', 6], ['minecraft:experience_bottle', 16], ['minecraft:netherite_scrap', 1]],
  [['minecraft:enchanted_golden_apple', 1], ['minecraft:diamond', 8], ['minecraft:experience_bottle', 24], ['minecraft:netherite_ingot', 1]]
]

// Distance tier: 0 under 750 blocks from spawn, then +1 every 1000 blocks, max 4; other dimensions start at 2.
global.crownfallKitTier = (level, x, z) => {
  let spawn = level.getSharedSpawnPos()
  let d = Math.sqrt(Math.pow(x - spawn.getX(), 2) + Math.pow(z - spawn.getZ(), 2))
  let t = d < 750 ? 0 : Math.min(4, 1 + Math.floor((d - 750) / 1000))
  if (String(level.dimension) != 'minecraft:overworld') t = Math.min(4, t + 2)
  return t
}

function bonusKit(loot, level, t) {
  let r = level.random
  let pack = global.crownfallRollPack ? global.crownfallRollPack(global.CROWNFALL_CHEST_PACK_CHANCE, t, r) : null
  if (pack) loot.add(Item.of(pack))
  let sup = KIT_SUPPLIES[t]
  let pick = sup[r.nextInt(sup.length)]
  loot.add(Item.of(pick[0], 1 + r.nextInt(pick[1])))
  if (t == 0 || r.nextFloat() > 0.25 + 0.15 * t) return
  let gear = KIT_GEAR[t - 1]
  let stack = Item.of(gear[r.nextInt(gear.length)])
  if (stack.isEnchantable()) stack = $CFEnchantHelper.enchantItem(r, stack, 10 + 6 * t, t >= 3)
  loot.add(stack)
}

LootJS.modifiers(event => {
  event.addLootTypeModifier(LootType.CHEST).apply(ctx => {
    let pos = ctx.getPosition()
    if (!pos || String(ctx.getLootTableId()).startsWith('crownfall:packs/')) return
    let level = ctx.getLevel()
    let t = global.crownfallKitTier(level, pos.x(), pos.z())
    let before = ctx.lootSize()
    bonusKit(ctx.getLoot(), level, t)
    if (global.CROWNFALL_LOOT_DEBUG) console.info('[crownfall-loot] ' + ctx.getLootTableId() + ' tier ' + t + ': ' + before + ' -> ' + ctx.lootSize())
  })
})

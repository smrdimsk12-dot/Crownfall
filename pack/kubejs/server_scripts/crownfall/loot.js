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

// Tier sets come from gates.js (rebuilt on every reload).
global.crownfallItemTier = stack => {
  let sets = global.CROWNFALL_TIER_SETS || global.crownfallBuildTierSets()
  let item = stack.getItem()
  for (let t = 8; t >= 2; t--) {
    if (sets[t].contains(item)) return t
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

// Coins replace what was taken out, worth a little more for higher tiers.
const COIN_BY_TIER = ['lightmanscurrency:coin_copper', 'lightmanscurrency:coin_copper', 'lightmanscurrency:coin_iron',
  'lightmanscurrency:coin_iron', 'lightmanscurrency:coin_gold', 'lightmanscurrency:coin_gold',
  'lightmanscurrency:coin_emerald', 'lightmanscurrency:coin_emerald', 'lightmanscurrency:coin_diamond']

// Returns the number of stacks removed. Also used by the gate test.
global.crownfallCapLoot = (loot, cap) => {
  let removed = 0
  for (let i = loot.size() - 1; i >= 0; i--) {
    let stack = loot.get(i)
    let t = global.crownfallItemTier(stack)
    if (t > cap) {
      loot.remove(i)
      loot.add(Item.of(COIN_BY_TIER[Math.min(cap, 8)], 1 + Math.min(t, 4)))
      removed++
    }
  }
  return removed
}

LootJS.modifiers(event => {
  event.addLootTypeModifier(LootType.CHEST).apply(ctx => {
    let id = String(ctx.getLootTableId())
    let cap = global.crownfallLootTableTier(id)
    let player = ctx.getPlayer()
    if (player) cap = Math.min(cap, global.crownfallPlayerTier(player))
    global.crownfallCapLoot(ctx.getLoot(), cap)
  })
})

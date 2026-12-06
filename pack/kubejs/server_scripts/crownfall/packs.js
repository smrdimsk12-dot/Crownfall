// Crownfall: Adventurer's Packs (marko 2026-12-05, "like Cisco's adventure packs").
// Items (crownfall mod): reward_crate_common = Adventurer's Pack, _rare = Veteran's, _epic = Hero's, _legendary = Royal.
// Right-click opens them (loot tables crownfall:packs/<grade>). Where they come from:
//   first login: one Adventurer's Pack; hostile mobs killed by a player and chests: chance grows with distance from
//   spawn (global.crownfallKitTier, loot.js); story bosses: one pack per nearby player (gates.js); the merchant.
const CF_PACKS = ['crownfall:reward_crate_common', 'crownfall:reward_crate_rare', 'crownfall:reward_crate_epic', 'crownfall:reward_crate_legendary']

// [common, rare, epic, legendary] drop chances per distance tier 0..4.
const CF_MOB_PACK_CHANCE = [
  [0.010, 0, 0, 0],
  [0.015, 0.003, 0, 0],
  [0.020, 0.006, 0.001, 0],
  [0.020, 0.010, 0.003, 0],
  [0.020, 0.012, 0.005, 0.001]
]
const CF_CHEST_PACK_CHANCE = [
  [0.05, 0, 0, 0],
  [0.10, 0.02, 0, 0],
  [0.12, 0.06, 0.01, 0],
  [0.10, 0.10, 0.03, 0],
  [0.08, 0.12, 0.06, 0.01]
]

// Rolls the chance table for tier t; returns a pack id or null. Best pack first.
global.crownfallRollPack = (table, t, rnd) => {
  let row = table[Math.max(0, Math.min(4, t))]
  for (let i = 3; i >= 0; i--) if (row[i] > 0 && rnd.nextFloat() < row[i]) return CF_PACKS[i]
  return null
}

global.crownfallBossPack = gate => gate <= 2 ? CF_PACKS[1] : gate <= 5 ? CF_PACKS[2] : CF_PACKS[3]
global.CROWNFALL_CHEST_PACK_CHANCE = CF_CHEST_PACK_CHANCE

PlayerEvents.loggedIn(event => {
  let data = event.player.persistentData
  if (data.getBoolean('crownfall_starter_pack')) return
  data.putBoolean('crownfall_starter_pack', true)
  event.player.give(CF_PACKS[0])
  event.player.tell(Text.gold('You found an Adventurer\'s Pack in your bag. Right-click it to open.'))
})

EntityEvents.death(event => {
  let e = event.entity
  let src = event.source
  if (!src || !src.player || !e.isMonster()) return
  let t = global.crownfallKitTier(e.level, e.x, e.z)
  let pack = global.crownfallRollPack(CF_MOB_PACK_CHANCE, t, e.level.random)
  if (pack) e.spawnAtLocation(Item.of(pack))
})

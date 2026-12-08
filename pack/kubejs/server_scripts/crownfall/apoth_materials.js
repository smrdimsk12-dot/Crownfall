// Rare finds in the drop pool (marko 2026-12-06: "gem dust a normal thing, Godforged Pearl rare, from good mobs and
// chests far away"; "I keep finding the same stuff in every chest, never a sigil"). Distance tier =
// global.crownfallKitTier (loot.js): 0 near spawn .. 4 far. Apotheosis' own gem/affix-item chest rules stay on top.
const CF_GEM_DUST = 'apotheosis:gem_dust'
const CF_PEARL = 'apotheosis:mythic_material'   // "Godforged Pearl"
const CF_PEARL_CHEST = [0, 0, 0.01, 0.03, 0.06]  // chest chance per tier
const $CFRareEnchant = Java.loadClass('net.minecraft.world.item.enchantment.EnchantmentHelper')

// [item, weight, min tier, max count]. 'BOOK' = an enchanted book.
const CF_RARE = [
  ['apotheosis:sigil_of_socketing', 10, 0, 1],
  ['apotheosis:sigil_of_unnaming', 3, 0, 1],
  ['apotheosis:sigil_of_withdrawal', 6, 1, 1],
  ['apotheosis:sigil_of_rebirth', 3, 1, 1],
  ['apotheosis:sigil_of_enhancement', 4, 2, 1],
  ['apotheosis:common_material', 10, 0, 4],
  ['apotheosis:uncommon_material', 8, 1, 3],
  ['apotheosis:rare_material', 5, 2, 2],
  ['apotheosis:epic_material', 3, 3, 2],
  ['BOOK', 12, 0, 1],
  ['minecraft:name_tag', 4, 0, 1],
  ['minecraft:saddle', 3, 0, 1],
  ['minecraft:totem_of_undying', 1, 3, 1],
  ['crownfall:crown_loyalist_banner_pattern', 1, 0, 1],
  ['crownfall:free_company_banner_pattern', 1, 0, 1],
  ['crownfall:church_of_the_sun_banner_pattern', 1, 1, 1],
  ['crownfall:sylvan_court_banner_pattern', 1, 2, 1],
  ['crownfall:deepforge_clan_banner_pattern', 1, 2, 1],
  ['crownfall:hollow_host_banner_pattern', 1, 3, 1]
]

global.crownfallRareFind = (r, t) => cfRareFind(r, t)

function cfRareFind(r, t) {
  let pool = CF_RARE.filter(e => e[2] <= t)
  let total = 0
  pool.forEach(e => { total += e[1] })
  let roll = r.nextInt(total)
  for (let e of pool) {
    roll -= e[1]
    if (roll >= 0) continue
    if (e[0] == 'BOOK') return $CFRareEnchant.enchantItem(r, Item.of('minecraft:book'), 10 + 8 * t, t >= 2)
    return Item.of(e[0], 1 + r.nextInt(e[3]))
  }
  return null
}

LootJS.modifiers(event => {
  event.addLootTypeModifier(LootType.CHEST).apply(ctx => {
    let pos = ctx.getPosition()
    if (!pos || String(ctx.getLootTableId()).startsWith('crownfall:packs/')) return
    let level = ctx.getLevel()
    let r = level.random
    let t = global.crownfallKitTier(level, pos.x(), pos.z())
    let loot = ctx.getLoot()
    if (r.nextFloat() < 0.35 + 0.05 * t) loot.add(Item.of(CF_GEM_DUST, 1 + r.nextInt(2 + t)))
    if (r.nextFloat() < CF_PEARL_CHEST[t]) loot.add(Item.of(CF_PEARL))
    if (r.nextFloat() < 0.20 + 0.06 * t) { let f = cfRareFind(r, t); if (f) loot.add(f) }
    if (global.CROWNFALL_LOOT_DEBUG) console.info('[crownfall-rare] ' + ctx.getLootTableId() + ' tier ' + t + ' size ' + ctx.lootSize())
  })
})

EntityEvents.death(event => {
  let e = event.entity
  let src = event.source
  if (!src || !src.player || !e.isMonster()) return
  let r = e.level.random
  let t = global.crownfallKitTier(e.level, e.x, e.z)
  let hp = e.maxHealth
  if (r.nextFloat() < 0.04 + 0.01 * t) e.spawnAtLocation(Item.of(CF_GEM_DUST, 1 + r.nextInt(2)))
  // "Good mobs": strong ones (100+ max health: elites, champions, minibosses) far out; bosses (300+) more often.
  let pearl = hp >= 300 ? 0.25 : (hp >= 100 && t >= 2 ? 0.02 + 0.01 * t : 0)
  if (pearl > 0 && r.nextFloat() < pearl) e.spawnAtLocation(Item.of(CF_PEARL))
  // Strong mobs sometimes carry a rare find too.
  if (hp >= 100 && r.nextFloat() < 0.10) { let f = cfRareFind(r, t); if (f) e.spawnAtLocation(f) }
})

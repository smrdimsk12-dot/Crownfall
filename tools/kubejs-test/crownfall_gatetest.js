// Crownfall Phase 4 gate test (dev only, not shipped). Run with
// `crownfall_gatetest run` on a fresh world (tools/gate-test.sh does this).
// It plays the part of a new player with a server-side fake player and checks
// that nothing of tier 3 or higher is reachable before the Fallen Paladin's
// Knight's Seal, then that the Seal opens tier 3 (and only tier 3).
// Report: kubejs/exports/crownfall_gatetest.md; log lines start with GATETEST.

const $GTFakePlayerFactory = Java.loadClass('net.minecraftforge.common.util.FakePlayerFactory')
const $GTGameProfile = Java.loadClass('com.mojang.authlib.GameProfile')
const $GTUUID = Java.loadClass('java.util.UUID')
const $GTHashSet = Java.loadClass('java.util.HashSet')
const $GTFakeData = Java.loadClass('net.darkhax.gamestages.data.FakePlayerData')
const $GTSave = Java.loadClass('net.darkhax.gamestages.data.GameStageSaveHandler')
const $GTStages = Java.loadClass('net.darkhax.gamestages.GameStageHelper')
const $GTRestrictions = Java.loadClass('net.darkhax.itemstages.RestrictionManager')
const $GTRegistries = Java.loadClass('net.minecraft.core.registries.BuiltInRegistries')
const $GTRegKeys = Java.loadClass('net.minecraft.core.registries.Registries')
const $GTTagKey = Java.loadClass('net.minecraft.tags.TagKey')
const $GTRL = Java.loadClass('net.minecraft.resources.ResourceLocation')
const $GTStack = Java.loadClass('net.minecraft.world.item.ItemStack')
const $GTLootParams = Java.loadClass('net.minecraft.world.level.storage.loot.LootParams$Builder')
const $GTParams = Java.loadClass('net.minecraft.world.level.storage.loot.parameters.LootContextParams')
const $GTParamSets = Java.loadClass('net.minecraft.world.level.storage.loot.parameters.LootContextParamSets')
const $GTLootDataType = Java.loadClass('net.minecraft.world.level.storage.loot.LootDataType')
const $GTVec3 = Java.loadClass('net.minecraft.world.phys.Vec3')
const $GTSlot = Java.loadClass('net.minecraft.world.entity.EquipmentSlot')
const $GTAttributes = Java.loadClass('net.minecraft.world.entity.ai.attributes.Attributes')

const GT_NAME = 'CrownfallGateTest'

function gtTagItems(tier) {
  let key = $GTTagKey.create($GTRegKeys.ITEM, new $GTRL('crownfall', 'tier/' + tier))
  let out = []
  $GTRegistries.ITEM.getTagOrEmpty(key).forEach(h => out.push(h.value()))
  return out
}

function gtRestrictedCount(fp, items) {
  let restricted = 0
  let missing = []
  items.forEach(it => {
    if ($GTRestrictions.INSTANCE.getRestriction(fp, new $GTStack(it)) != null) restricted++
    else if (missing.length < 5) missing.push(String($GTRegistries.ITEM.getKey(it)))
  })
  return [restricted, missing]
}

function gtRollChests(server, level, fp, maxTableTier, rolls) {
  // Rolls every chest loot table of tier <= maxTableTier `rolls` times with the
  // fake player opening it. Returns [tables, stacks, worstTier, worstExample].
  let ids = server.getLootData().getKeys($GTLootDataType.TABLE)
  let tables = 0, stacks = 0, worst = 0, example = ''
  ids.forEach(rl => {
    let id = String(rl)
    let path = id.split(':')[1]
    if (!(path.indexOf('chest') >= 0)) return
    if (global.crownfallLootTableTier(id) > maxTableTier) return
    let table = server.getLootData().getLootTable(rl)
    tables++
    for (let r = 0; r < rolls; r++) {
      let b = new $GTLootParams(level).withParameter($GTParams.ORIGIN, new $GTVec3(0, 64, 0)).withLuck(0)
      if (fp) b = b.withParameter($GTParams.THIS_ENTITY, fp)
      let params = b.create($GTParamSets.CHEST)
      let tableTier = global.crownfallLootTableTier(id)
      let loot
      try { loot = table.getRandomItems(params) } catch (e) { continue }
      loot.forEach(st => {
        stacks++
        let t = global.crownfallItemTier(st)
        if (!fp) t = t - tableTier + 2  // no player: report how far above the table's own tier (2 = at tier)
        if (t > worst) { worst = t; example = String($GTRegistries.ITEM.getKey(st.getItem())) + ' from ' + id }
      })
    }
  })
  return [tables, stacks, worst, example]
}

function gtRun(server) {
  let lines = ['# Crownfall gate test', '', 'World: fresh. Player: server-side fake player "' + GT_NAME + '".', '']
  let failures = 0
  let check = (ok, what) => {
    lines.push('- ' + (ok ? 'PASS' : '**FAIL**') + ': ' + what)
    console.info('GATETEST ' + (ok ? 'PASS' : 'FAIL') + ' ' + what)
    if (!ok) failures++
  }
  let level = server.overworld()
  // Game Stages keeps fake players' stages read-only, so the test mirrors each
  // grant that crownfallGrantGate reports into the fake player's stage set.
  let gtSet = new $GTHashSet()
  $GTSave.addFakePlayer(new $GTFakeData(GT_NAME, gtSet))
  let origGrant = global.crownfallGrantGate
  global.crownfallGrantGate = (p, n, why) => {
    let ok = origGrant(p, n, why)
    if (ok && String(p.getGameProfile().getName()) == GT_NAME) {
      gtSet.add('crownfall:gate_' + n)
      $GTSave.addFakePlayer(new $GTFakeData(GT_NAME, new $GTHashSet(gtSet)))  // it copies the set
    }
    return ok
  }
  let fp = $GTFakePlayerFactory.get(level, new $GTGameProfile($GTUUID.fromString('c0ffee00-0000-4000-8000-00000000cf01'), GT_NAME))
  fp.getInventory().clearContent()  // the factory reuses the same fake player between runs
  let gates = () => { const s = []; for (let n = 1; n <= 8; n++) if ($GTStages.hasStage(fp, 'crownfall:gate_' + n)) s.push(n); return s.join(',') || 'none' }

  // ---- 1. fresh player
  lines.push('', '## 1. New player (no gates)')
  check(gates() == 'none', 'starts with no gate stages')
  for (let t = 2; t <= 8; t++) {
    let items = gtTagItems(t)
    let [n, miss] = gtRestrictedCount(fp, items)
    check(items.length > 0 && n == items.length, 'all ' + items.length + ' T' + t + ' items are locked (' + n + ' locked' + (miss.length ? '; open: ' + miss.join(' ') : '') + ')')
  }
  let free = ['minecraft:iron_sword', 'minecraft:iron_chestplate', 'crownfall:squires_steel_longsword', 'minecraft:bread']
  free.forEach(id => check($GTRestrictions.INSTANCE.getRestriction(fp, new $GTStack($GTRegistries.ITEM.get(new $GTRL(id)))) == null, id + ' is usable'))
  check(global.crownfallItemTier(new $GTStack($GTRegistries.ITEM.get(new $GTRL('minecraft:diamond_sword')))) == 3, 'diamond sword is tier 3')
  for (const dim in global.CROWNFALL_DIM_GATES) {
    check(global.crownfallMissingDimGate(fp, dim) != null, 'travel to ' + dim + ' is sealed')
  }
  let tfLevel = null
  server.getAllLevels().forEach(l => { if (String(l.dimension) == 'twilightforest:twilight_forest') tfLevel = l })
  if (tfLevel) {
    let moved = fp.changeDimension(tfLevel)
    check(moved == null && String(fp.getCommandSenderWorld().dimension) == 'minecraft:overworld', 'a real portal trip to the Twilight Forest is cancelled')
  }
  let [tables, stacks, worst, ex] = gtRollChests(server, level, fp, 8, 3)
  check(worst <= 1, 'rolled ' + tables + ' chest loot tables x3 (' + stacks + ' stacks): best item tier T' + worst + (ex ? ' (' + ex + ')' : '') + ', expected <= T1')

  let [tablesN, stacksN, worstN, exN] = gtRollChests(server, level, null, 8, 2)
  check(worstN <= 2, 'with no player in the context, no chest yields items above its own tier (' + tablesN + ' tables x2, ' + stacksN + ' stacks' + (worstN > 2 ? '; worst: ' + exN : '') + ')')

  // ---- 2. skipping is impossible
  lines.push('', '## 2. No skipping')
  global.crownfallGrantGate(fp, 2, 'test: Paladin before the Lord')
  check(gates() == 'none', 'killing the Paladin first does not unlock tier 3 (gates: ' + gates() + ')')

  // ---- 3. after the Bandit Lord (Squire's Spurs)
  lines.push('', '## 3. After the Bandit Lord (Squire\'s Spurs in inventory)')
  fp.getInventory().add(Item.of('crownfall:squires_spurs'))
  global.crownfallCheckKeyItems(fp)
  check(gates() == '1', 'Spurs grant gate_1 (gates: ' + gates() + ')')
  check(gtRestrictedCount(fp, gtTagItems(2))[0] == 0, 'T2 items are usable')
  for (let t = 3; t <= 8; t++) {
    let items = gtTagItems(t)
    check(gtRestrictedCount(fp, items)[0] == items.length, 'T' + t + ' items still locked')
  }
  check(global.crownfallMissingDimGate(fp, 'twilightforest:twilight_forest') != null, 'Twilight Forest still sealed')
  let r3 = gtRollChests(server, level, fp, 8, 5)
  check(r3[2] <= 2, 'chest loot best item tier T' + r3[2] + (r3[3] ? ' (' + r3[3] + ')' : '') + ', expected <= T2')

  // ---- 4. after the Fallen Paladin (Knight's Seal)
  lines.push('', '## 4. After the Fallen Paladin (Knight\'s Seal in inventory)')
  fp.getInventory().add(Item.of('crownfall:knights_seal'))
  global.crownfallCheckKeyItems(fp)
  check(gates() == '1,2', 'Knight\'s Seal grants gate_2 (gates: ' + gates() + ')')
  check(gtRestrictedCount(fp, gtTagItems(3))[0] == 0, 'T3 items are usable')
  check(global.crownfallMissingDimGate(fp, 'twilightforest:twilight_forest') == null, 'Twilight Forest is open')
  check(global.crownfallMissingDimGate(fp, 'minecraft:the_nether') != null, 'Nether still sealed')
  check(gtRestrictedCount(fp, gtTagItems(4))[0] == gtTagItems(4).length, 'T4 items still locked')

  // ---- 6. the rest of the ladder: key items, boss table, every dimension gate
  lines.push('', '## 6. Gates 3 to 8 (key items, bosses, dimensions)')
  const wantKeys = {
    'crownfall:shard_of_wood': 3, 'crownfall:shard_of_fire': 4, 'crownfall:shard_of_water': 5,
    'crownfall:shard_of_stone': 6, 'crownfall:shard_of_sky': 6, 'crownfall:heart_of_the_end': 7
  }
  for (const id in wantKeys) {
    check(global.CROWNFALL_KEY_ITEMS[id] == wantKeys[id], id + ' is the key item of gate_' + wantKeys[id])
    check($GTRegistries.ITEM.containsKey(new $GTRL(id)), id + ' exists in the item registry')
  }
  const wantBosses = {
    'crownfall:storm_paladin': 6, 'crownfall:hollow_king': 6, 'crownfall:void_sovereign': 7,
    'minecraft:ender_dragon': 7, 'crownfall:hollow_emperor': 8
  }
  for (const id in wantBosses) {
    check(global.CROWNFALL_GATE_BOSSES[id] == wantBosses[id], id + ' grants gate_' + wantBosses[id])
    check($GTRegistries.ENTITY_TYPE.containsKey(new $GTRL(id)), id + ' exists in the entity registry')
  }
  // The six custom dimensions are gated, and each exists as a level.
  const customDims = ['verdant_reach', 'emberforge_highlands', 'sunken_kingdom', 'hollow_necropolis', 'shattered_sky', 'throne_realm']
  let levels = []
  server.getAllLevels().forEach(l => levels.push(String(l.dimension)))
  customDims.forEach(d => {
    let id = 'crownfall:' + d
    check(global.CROWNFALL_DIM_GATES[id] != null, id + ' has a dimension gate (' + global.CROWNFALL_DIM_GATES[id] + ')')
    check(levels.indexOf(id) >= 0, id + ' is a loaded level')
  })
  // Walk up the ladder with key items: after each gate the dimensions that need it open and no later one does.
  const steps = [['crownfall:shard_of_wood', 3], ['crownfall:shard_of_fire', 4], ['crownfall:shard_of_water', 5],
                 ['crownfall:shard_of_sky', 6], ['crownfall:heart_of_the_end', 7]]
  steps.forEach(([item, n]) => {
    fp.getInventory().add(Item.of(item))
    global.crownfallCheckKeyItems(fp)
    check(gates() == (() => { const a = []; for (let g = 1; g <= n; g++) a.push(g); return a.join(',') })(), item + ' grants gate_' + n + ' (gates: ' + gates() + ')')
    for (const dim in global.CROWNFALL_DIM_GATES) {
      let need = parseInt(String(global.CROWNFALL_DIM_GATES[dim]).split('_')[1])
      let open = global.crownfallMissingDimGate(fp, dim) == null
      check(open == (need <= n), dim + ' is ' + (need <= n ? 'open' : 'sealed') + ' after gate_' + n)
    }
    if (n < 8) {
      let nextTier = gtTagItems(n + 2)
      check(gtRestrictedCount(fp, gtTagItems(n + 1))[0] == 0, 'T' + (n + 1) + ' items are usable after gate_' + n)
      if (nextTier.length) check(gtRestrictedCount(fp, nextTier)[0] == nextTier.length, 'T' + (n + 2) + ' items still locked after gate_' + n)
    }
  })
  check(global.crownfallGrantGate(fp, 8, 'test: hollow_emperor') && gates() == '1,2,3,4,5,6,7,8', 'the Hollow Emperor grants gate_8 (gates: ' + gates() + ')')

  // ---- 5. nerfs are live
  lines.push('', '## 5. Gear caps')
  let nerfOk = 0, nerfBad = []
  for (const id in global.CROWNFALL_NERFS) {
    let it = $GTRegistries.ITEM.get(new $GTRL(id))
    let cap = global.CROWNFALL_NERFS[id]
    let st = new $GTStack(it)
    let ok = true
    let check1 = (slot, attr, want) => {
      if (want === undefined) return
      let sum = 0
      st.getAttributeModifiers(slot).get(attr).forEach(m => { if (String(m.getOperation()) == 'ADDITION') sum += m.getAmount() })
      if (sum > want + 1e-4) ok = false
    }
    check1($GTSlot.MAINHAND, $GTAttributes.ATTACK_DAMAGE, cap.attack_damage)
    if (it instanceof Java.loadClass('net.minecraft.world.item.ArmorItem')) {
      let slot = it.getType().getSlot()
      check1(slot, $GTAttributes.ARMOR, cap.armor)
      check1(slot, $GTAttributes.ARMOR_TOUGHNESS, cap.armor_toughness)
    }
    if (ok) nerfOk++; else if (nerfBad.length < 5) nerfBad.push(id)
  }
  check(nerfBad.length == 0, nerfOk + ' capped items report capped stats' + (nerfBad.length ? '; not capped: ' + nerfBad.join(' ') : ''))

  global.crownfallGrantGate = origGrant
  lines.push('', '**Result: ' + (failures ? failures + ' check(s) failed' : 'all checks passed') + '**')
  JsonIO.write('kubejs/exports/crownfall_gatetest.json', { report: lines.join('\n') })
  console.info('GATETEST-END ' + (failures ? 'FAIL' : 'PASS'))
  return failures
}

ServerEvents.commandRegistry(event => {
  let { commands: Commands } = event
  event.register(Commands.literal('crownfall_gatetest').requires(s => s.hasPermission(2))
    .then(Commands.literal('run').executes(ctx => { gtRun(ctx.source.server); return 1 })))
})

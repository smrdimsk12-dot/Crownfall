// Crownfall dev dump (not shipped). Copied into the test server by tools/gate-test.sh.
// Writes kubejs/exports/crownfall_dump.json: every item with its attribute
// modifiers per slot, every entity type, dimension and loot table id.
function crownfallDump(server) {
  let BuiltInRegistries = Java.loadClass('net.minecraft.core.registries.BuiltInRegistries')
  let EquipmentSlot = Java.loadClass('net.minecraft.world.entity.EquipmentSlot')
  let ItemStackC = Java.loadClass('net.minecraft.world.item.ItemStack')
  let ArmorItem = Java.loadClass('net.minecraft.world.item.ArmorItem')
  let TieredItem = Java.loadClass('net.minecraft.world.item.TieredItem')
  let ProjectileWeaponItem = Java.loadClass('net.minecraft.world.item.ProjectileWeaponItem')
  let LootDataType = Java.loadClass('net.minecraft.world.level.storage.loot.LootDataType')
  let slots = ['MAINHAND', 'HEAD', 'CHEST', 'LEGS', 'FEET']
  let items = []
  let it = BuiltInRegistries.ITEM.iterator()
  while (it.hasNext()) {
    let item = it.next()
    let id = String(BuiltInRegistries.ITEM.getKey(item))
    let rec = { id: id, cls: String(item.getClass().getName()), attrs: {} }
    try {
      let stack = new ItemStackC(item)
      rec.maxDamage = stack.getMaxDamage()
      rec.armor = item instanceof ArmorItem
      rec.tiered = item instanceof TieredItem
      rec.ranged = item instanceof ProjectileWeaponItem
      if (rec.armor) rec.armorSlot = String(item.getEquipmentSlot())
      for (let s of slots) {
        let mods = stack.getAttributeModifiers(EquipmentSlot.valueOf(s))
        let eit = mods.entries().iterator()
        let list = []
        while (eit.hasNext()) {
          let en = eit.next()
          let m = en.getValue()
          list.push({ a: String(BuiltInRegistries.ATTRIBUTE.getKey(en.getKey())), v: m.getAmount(), op: String(m.getOperation()) })
        }
        if (list.length) rec.attrs[s] = list
        // Same before our caps: the stack's real modifiers (Forge event included,
        // so stack-aware overrides count) with global.CROWNFALL_NERFS switched off.
        let saved = global.CROWNFALL_NERFS
        global.CROWNFALL_NERFS = {}
        let raw = stack.getAttributeModifiers(EquipmentSlot.valueOf(s))
        global.CROWNFALL_NERFS = saved
        let rit = raw.entries().iterator()
        let rlist = []
        while (rit.hasNext()) {
          let en = rit.next()
          let m = en.getValue()
          rlist.push({ a: String(BuiltInRegistries.ATTRIBUTE.getKey(en.getKey())), v: m.getAmount(), op: String(m.getOperation()) })
        }
        if (rlist.length) { rec.raw = rec.raw || {}; rec.raw[s] = rlist }
      }
    } catch (err) { rec.error = String(err) }
    items.push(rec)
  }
  let entities = []
  let eit = BuiltInRegistries.ENTITY_TYPE.keySet().iterator()
  while (eit.hasNext()) entities.push(String(eit.next()))
  let tables = []
  let tit = server.getLootData().getKeys(LootDataType.TABLE).iterator()
  while (tit.hasNext()) tables.push(String(tit.next()))
  let dims = []
  let dit = server.levelKeys().iterator()
  while (dit.hasNext()) dims.push(String(dit.next().location()))
  // Registries the quest book refers to (tools/quests/check_ids.py).
  let Registries = Java.loadClass('net.minecraft.core.registries.Registries')
  let keysOf = key => {
    let out = []
    let kit = server.registryAccess().registryOrThrow(key).keySet().iterator()
    while (kit.hasNext()) out.push(String(kit.next()))
    return out
  }
  let structures = keysOf(Registries.STRUCTURE)
  let biomes = keysOf(Registries.BIOME)
  let advancements = []
  let ait = server.getAdvancements().getAllAdvancements().iterator()
  while (ait.hasNext()) advancements.push(String(ait.next().getId()))
  JsonIO.write('kubejs/exports/crownfall_dump.json', { items: items, entities: entities, lootTables: tables, dimensions: dims, structures: structures, biomes: biomes, advancements: advancements })
  console.info('[crownfall-dump] items=' + items.length + ' entities=' + entities.length + ' tables=' + tables.length + ' dims=' + dims.length)
}

ServerEvents.commandRegistry(event => {
  const { commands: Commands } = event
  event.register(Commands.literal('crownfall_dump').requires(s => s.hasPermission(2)).executes(ctx => { crownfallDump(ctx.source.server); return 1 }))
})

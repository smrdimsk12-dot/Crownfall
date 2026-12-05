// Dev-only: checks FTB Quests random rewards resolve to a table and give items when claimed by a fake player.
const $QCFile = Java.loadClass('dev.ftb.mods.ftbquests.quest.ServerQuestFile')
const $QCRandom = Java.loadClass('dev.ftb.mods.ftbquests.quest.reward.RandomReward')
const $QCFake = Java.loadClass('net.minecraftforge.common.util.FakePlayerFactory')
const $QCProfile = Java.loadClass('com.mojang.authlib.GameProfile')
const $QCUUID = Java.loadClass('java.util.UUID')
function qcRun(server) {
  let file = $QCFile.INSTANCE
  let list = file.collect($QCRandom)
  let nulls = 0
  let by = {}
  for (let i = 0; i < list.size(); i++) {
    let r = list.get(i), t = r.getTable()
    let key = r.getQuest().getChapter().getFilename() + (t == null ? ' NULL' : ' ok')
    by[key] = (by[key] || 0) + 1
    if (t == null) nulls++
  }
  console.info('QCHECK by chapter: ' + JSON.stringify(by))
  console.info('QCHECK random rewards: ' + list.size() + ', without table: ' + nulls)
  let fp = $QCFake.get(server.overworld(), new $QCProfile($QCUUID.fromString('c0ffee00-0000-4000-8000-00000000cf02'), 'QCheck'))
  for (let i = 0; i < Math.min(5, list.size()); i++) {
    let r = list.get(i)
    try { r.claim(fp, false) } catch (e) { console.info('QCHECK claim error: ' + e) }
  }
  let inv = fp.getInventory(), items = []
  for (let s = 0; s < inv.getContainerSize(); s++) { let st = inv.getItem(s); if (!st.isEmpty()) items.push(st.getCount() + 'x ' + st.getItem().toString()) }
  console.info('QCHECK fake player got: ' + (items.length ? items.join(', ') : 'NOTHING'))
}
ServerEvents.commandRegistry(event => {
  let { commands: Commands } = event
  event.register(Commands.literal('crownfall_qcheck').requires(s => s.hasPermission(2)).executes(ctx => { qcRun(ctx.source.server); return 1 }))
})
ServerEvents.commandRegistry(event => {
  let { commands: Commands } = event
  event.register(Commands.literal('crownfall_qtables').requires(s => s.hasPermission(2)).executes(ctx => {
    let file = $QCFile.INSTANCE, out = []
    file.getRewardTables().forEach(t => out.push(t.getCodeString() + '=' + t.getRawTitle()))
    console.info('QCHECK tables: ' + out.join(', '))
    return 1 }))
})
ServerEvents.commandRegistry(event => {
  let { commands: Commands } = event
  event.register(Commands.literal('crownfall_qids').requires(s => s.hasPermission(2)).executes(ctx => {
    let file = $QCFile.INSTANCE, hi = 0, all = 0, sample = []
    let deps = 0
    file.forAllQuests(q => { all++; deps += q.getDependencies().size ? q.getDependencies().size() : 0; if (q.getRawTitle() == 'Stone and Splinters') sample.push(q.getCodeString()) })
    console.info('QCHECK quests: ' + all + ', dependency links: ' + deps + ', Stone and Splinters id ' + sample.join(','))
    return 1 }))
})
const $QCHolderSet = Java.loadClass('net.minecraft.core.HolderSet')
const $QCRegs = Java.loadClass('net.minecraft.core.registries.Registries')
ServerEvents.commandRegistry(event => {
  let { commands: Commands } = event
  event.register(Commands.literal('crownfall_structcount').requires(s => s.hasPermission(2)).executes(ctx => {
    let level = ctx.source.server.overworld()
    let spawn = level.getSharedSpawnPos()
    let reg = level.registryAccess().registryOrThrow($QCRegs.STRUCTURE)
    let gen = level.getChunkSource().getGenerator()
    let near = [], total = 0
    let keys = reg.registryKeySet().toArray()
    for (let i = 0; i < keys.length; i++) { let h = reg.getHolderOrThrow(keys[i]);
      total++
      try {
        let found = gen.findNearestMapStructure(level, $QCHolderSet.direct([h]), spawn, 4, false)
        if (found != null) {
          let p = found.getFirst()
          let d = Math.round(Math.sqrt(Math.pow(p.getX() - spawn.getX(), 2) + Math.pow(p.getZ() - spawn.getZ(), 2)))
          if (d <= 1500) near.push(h.key().location() + '@' + d)
        }
      } catch (e) {}
    }
    console.info('QCHECK structures within 1500 of spawn ' + spawn.toShortString() + ': ' + near.length + ' of ' + total + ' types: ' + near.join(', '))
    return 1 }))
})

ServerEvents.commandRegistry(event => {
  let { commands: Commands } = event
  event.register(Commands.literal('crownfall_starts').requires(s => s.hasPermission(2)).executes(ctx => {
    let level = ctx.source.server.overworld()
    let spawn = level.getSharedSpawnPos()
    let cx = spawn.getX() >> 4, cz = spawn.getZ() >> 4, R = 16, starts = {}, n = 0
    for (let x = -R; x <= R; x++) for (let z = -R; z <= R; z++) {
      let c = level.getChunk(cx + x, cz + z)
      c.getAllStarts().forEach((st, start) => { if (start.isValid()) { n++; let k = String(st.toString()); starts[k] = (starts[k] || 0) + 1 } })
    }
    console.info('QCHECK starts within ' + R + ' chunks of spawn ' + spawn.toShortString() + ': ' + n + ' ' + JSON.stringify(starts))
    return 1 }))
})

// Dev: find N ruined cathedrals, generate them fully, list their pieces and boss altars.
const $QCBlockPos = Java.loadClass('net.minecraft.core.BlockPos')
const $QCChunkStatus = Java.loadClass('net.minecraft.world.level.chunk.ChunkStatus')
ServerEvents.commandRegistry(event => {
  let { commands: Commands } = event
  event.register(Commands.literal('crownfall_cathedrals').requires(s => s.hasPermission(2)).executes(ctx => {
    let level = ctx.source.server.overworld()
    let reg = level.registryAccess().registryOrThrow($QCRegs.STRUCTURE)
    let key = reg.registryKeySet().toArray().find(k => String(k.location()) == 'crownfall:ruined_cathedral')
    let h = reg.getHolderOrThrow(key)
    let gen = level.getChunkSource().getGenerator()
    let origins = [[0, 0], [3000, 0], [0, 3000], [-3000, 0], [0, -3000], [3000, 3000]]
    origins.forEach(o => {
      try {
        let found = gen.findNearestMapStructure(level, $QCHolderSet.direct([h]), new $QCBlockPos(o[0], 64, o[1]), 50, false)
        if (found == null) { console.info('QCATH none near ' + o); return }
        let p = found.getFirst()
        let chunk = level.getChunk(p.getX() >> 4, p.getZ() >> 4, $QCChunkStatus.STRUCTURE_STARTS)
        let start = chunk.getStartForStructure(h.value())
        if (start == null) { console.info('QCATH no start at ' + p.toShortString()); return }
        let names = []
        start.getPieces().forEach(pc => { let s = String(pc.toString()); let m = s.match(/ruined_cathedral\/([a-z_]+)/); names.push(m ? m[1] : s.substring(0, 40)) })
        let bb = start.getBoundingBox()
        for (let cx = bb.minX() >> 4; cx <= bb.maxX() >> 4; cx++) for (let cz = bb.minZ() >> 4; cz <= bb.maxZ() >> 4; cz++) level.getChunk(cx, cz)
        let altars = []
        for (let x = bb.minX(); x <= bb.maxX(); x++) for (let z = bb.minZ(); z <= bb.maxZ(); z++) for (let y = bb.minY(); y <= bb.maxY(); y++) {
          let bp = new $QCBlockPos(x, y, z)
          if (String(level.getBlockState(bp).getBlock().getId()) == 'crownfall:boss_altar') {
            let be = level.getBlockEntity(bp)
            altars.push(bp.toShortString() + '=' + (be ? be.bossName() + (be.isSpent() ? ' SPENT' : '') : 'NO_BE'))
          }
        }
        console.info('QCATH at ' + p.toShortString() + ' pieces=' + names.join(',') + ' altars=' + (altars.length ? altars.join(';') : 'NONE'))
      } catch (e) { console.info('QCATH error ' + e) }
    })
    return 1 }))
})


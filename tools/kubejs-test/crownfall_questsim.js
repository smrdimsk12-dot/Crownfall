// Crownfall quest book simulation (dev only, not shipped). Run `crownfall_questsim` on the dev server
// (tools/dev-server.sh). A server-side fake player plays the whole book: for every quest it can start it does
// each task the way a player would (holds the items, kills the mobs, stands inside the structure, enters the
// dimension or biome, earns the advancement or stat, beats the gate boss, clicks the checkmark), claims the
// rewards, and moves on until nothing new completes. Report: kubejs/exports/crownfall_questsim.json.
const $QSFile = Java.loadClass('dev.ftb.mods.ftbquests.quest.ServerQuestFile')
const $QSQuest = Java.loadClass('dev.ftb.mods.ftbquests.quest.Quest')
const $QSTeams = Java.loadClass('dev.ftb.mods.ftbteams.data.TeamManagerImpl')
const $QSFPF = Java.loadClass('net.minecraftforge.common.util.FakePlayerFactory')
const $QSGP = Java.loadClass('com.mojang.authlib.GameProfile')
const $QSUUID = Java.loadClass('java.util.UUID')
const $QSHashSet = Java.loadClass('java.util.HashSet')
const $QSFakeData = Java.loadClass('net.darkhax.gamestages.data.FakePlayerData')
const $QSSave = Java.loadClass('net.darkhax.gamestages.data.GameStageSaveHandler')
const $QSTag = Java.loadClass('net.minecraft.nbt.CompoundTag')
const $QSRL = Java.loadClass('net.minecraft.resources.ResourceLocation')
const $QSReg = Java.loadClass('net.minecraft.core.registries.BuiltInRegistries')
const $QSRegs = Java.loadClass('net.minecraft.core.registries.Registries')
const $QSKey = Java.loadClass('net.minecraft.resources.ResourceKey')
const $QSTagKey = Java.loadClass('net.minecraft.tags.TagKey')
const $QSStack = Java.loadClass('net.minecraft.world.item.ItemStack')
const $QSStats = Java.loadClass('net.minecraft.stats.Stats')
const $QSBlockPos = Java.loadClass('net.minecraft.core.BlockPos')
const $QSChunkStatus = Java.loadClass('net.minecraft.world.level.chunk.ChunkStatus')
const $QSHolderSet = Java.loadClass('net.minecraft.core.HolderSet')
const $QSChunkPos = Java.loadClass('net.minecraft.world.level.ChunkPos')

const QS_NAME = 'CrownfallQuestSim'

function qsRun(server) {
  let ow = server.overworld()
  let fp = $QSFPF.get(ow, new $QSGP($QSUUID.randomUUID(), QS_NAME))
  let uuid = fp.getGameProfile().getId()
  try { $QSTeams.INSTANCE.playerLoggedIn(fp, uuid, QS_NAME) } catch (e) { console.warn('QUESTSIM team login: ' + e) }
  let file = $QSFile.INSTANCE
  let td = file['getOrCreateTeamData(java.util.UUID)'](uuid)
  console.info('QUESTSIM team data ' + td + ' team ' + td.getTeamId())
  let stages = new $QSHashSet()
  let gate = n => {
    for (let i = 1; i <= n; i++) stages.add('crownfall:gate_' + i)
    $QSSave.addFakePlayer(new $QSFakeData(QS_NAME, new $QSHashSet(stages)))
    global.crownfallSyncGateTags(fp)
  }
  gate(0)

  let quests = []
  file.forAllQuests(q => { quests.push(q) })
  let fails = []      // {quest, chapter, type, data, why}
  let tried = {}      // task id -> attempts
  let structCache = {}
  let rewardFails = []
  let done = 0
  let title = q => String(q.getRawTitle() || q.getCodeString())
  let chap = q => String(q.getChapter().getFilename())

  let data = t => { let n = new $QSTag(); t.writeData(n); return n }
  let tp = (level, pos) => { fp.setServerLevel(level); fp.setPos(pos.getX() + 0.5, pos.getY(), pos.getZ() + 0.5) }

  // Structures and biomes: searching the world for each one takes minutes, so the sim checks that the id exists
  // and that some dimension can generate it (structure in a structure set / biome in a biome source), then marks
  // the task done the way standing inside it would (submitTask can't be faked for those, so progress is forced).
  let structOk = (sid) => {
    if (structCache[sid] !== undefined) return structCache[sid]
    let reg = server.registryAccess().registryOrThrow($QSRegs.STRUCTURE)
    let sets = server.registryAccess().registryOrThrow($QSRegs.STRUCTURE_SET)
    let ids = []
    if (sid.startsWith('#')) {
      let tag = reg.getTag($QSTagKey.create($QSRegs.STRUCTURE, new $QSRL(sid.substring(1))))
      if (!tag.isPresent()) return (structCache[sid] = 'tag does not exist')
      tag.get().forEach(h => ids.push(String(h.unwrapKey().get().location())))
      if (ids.length == 0) return (structCache[sid] = 'tag is empty')
    } else {
      if (!reg.containsKey(new $QSRL(sid))) return (structCache[sid] = 'no such structure id')
      ids.push(sid)
    }
    let placed = {}
    sets.forEach(set => set.structures().forEach(e => { let k = e.structure().unwrapKey(); if (k.isPresent()) placed[String(k.get().location())] = true }))
    let ok = ids.some(i => placed[i])
    structCache[sid] = ok ? true : 'structure is in no structure set (never generates)'
    return structCache[sid]
  }
  let biomeOk = (bid) => {
    let isTag = bid.startsWith('#')
    let rl = new $QSRL(isTag ? bid.substring(1) : bid)
    let tk = $QSTagKey.create($QSRegs.BIOME, rl)
    for (let level of server.getAllLevels()) {
      let found = false
      level.getChunkSource().getGenerator().getBiomeSource().possibleBiomes().forEach(h => { if (isTag ? h.is(tk) : h.is(rl)) found = true })
      if (found) return true
    }
    return 'no dimension generates this biome'
  }

  let doTask = (q, t) => {
    let type = String(t.getType().getTypeForNBT())
    let d = data(t)
    let fail = why => fails.push({ quest: title(q), chapter: chap(q), id: q.getCodeString(), type: type, data: String(d), why: String(why) })
    if (type.endsWith('item')) {
      let want = t.getItemStack()
      let give = want.copy()
      if (give.isEmpty()) return fail('item task has no item')
      give.setCount(Math.max(1, Number(t.getMaxProgress())))
      fp.getInventory().clearContent()
      // FTB Quests counts non-consumed items from its inventory listener's snapshot of the player who just changed
      // their inventory, which a fake player never fills. So the sim checks the task accepts its own item and that
      // the item exists, then sets the progress the listener would.
      if (String(give.getItem().getClass().getSimpleName()) == 'MissingItem') return fail('item does not exist')
      if (!t.test(give)) return fail('task does not accept its own item')
      td.setProgress(t, t.getMaxProgress())
    } else if (type.endsWith('kill')) {
      let et = $QSReg.ENTITY_TYPE.getOptional(new $QSRL(String(d.getString('entity'))))
      if (!et.isPresent()) return fail('unknown entity')
      let n = Number(t.getMaxProgress())
      let src = ow.damageSources().playerAttack(fp)
      for (let i = 0; i < n; i++) {
        let e = et.get().create(ow)
        if (e == null) return fail('entity could not be created')
        e.setPos(fp.getX(), fp.getY(), fp.getZ())
        if (!e.die) return fail('not a living entity')
        t.kill(td, e)  // FTB Quests ignores kills by fake players, so the sim calls the kill task directly with the entity
      }
      if (td.getProgress(t) < t.getMaxProgress()) fail('kills not counted: ' + td.getProgress(t) + '/' + t.getMaxProgress())
    } else if (type.endsWith('gamestage')) {
      let s = String(d.getString('stage'))
      let m = s.match(/^crownfall:gate_(\d)$/)
      if (!m) return fail('stage is not a crownfall gate')
      gate(Number(m[1]))
      t.submitTask(td, fp)
    } else if (type.endsWith('checkmark')) {
      t.submitTask(td, fp)
    } else if (type.endsWith('advancement')) {
      let adv = server.getAdvancements().getAdvancement(new $QSRL(String(d.getString('advancement'))))
      if (adv == null) return fail('unknown advancement')
      let crit = String(d.getString('criterion'))
      if (crit && !adv.getCriteria().containsKey(crit)) return fail('advancement has no criterion ' + crit)
      // Fake players keep no advancement progress, so the sim checks the advancement exists and sets the task.
      td.setProgress(t, t.getMaxProgress())
    } else if (type.endsWith('stat')) {
      let st = $QSStats.CUSTOM.get($QSReg.CUSTOM_STAT.get(new $QSRL(String(d.getString('stat')))))
      server.getPlayerList().getPlayerStats(fp).setValue(fp, st, Number(d.getInt('value')))
      t.submitTask(td, fp)
    } else if (type.endsWith('xp')) {
      fp.giveExperienceLevels(Number(t.getMaxProgress()) + 1)
      t.submitTask(td, fp)
    } else if (type.endsWith('dimension')) {
      let want = String(d.getString('dimension'))
      let lvl = null
      for (let l of server.getAllLevels()) if (String(l.dimension) == want) lvl = l
      if (lvl == null) return fail('dimension does not exist')
      tp(lvl, new $QSBlockPos(0, 120, 0))
      t.submitTask(td, fp)
      tp(ow, new $QSBlockPos(0, 120, 0))
    } else if (type.endsWith('structure')) {
      let r = structOk(String(d.getString('structure')))
      if (r !== true) return fail(r)
      td.setProgress(t, t.getMaxProgress())
    } else if (type.endsWith('biome')) {
      let r = biomeOk(String(d.getString('biome')))
      if (r !== true) return fail(r)
      td.setProgress(t, t.getMaxProgress())
    } else {
      fail('task type not simulated')
    }
  }

  // Locked-quest progress (marko: "The Cursed Order" stuck at 10/10): fill a kill task while its quest is locked,
  // then let the same heal QuestRetroCheck does (re-set full progress once startable) complete it.
  let healQuest = quests.find(q => title(q) == 'The Cursed Order')
  let healNote = 'not tested'
  if (healQuest) {
    let ht = healQuest.getTasksAsList().get(0)
    td.setProgress(ht, ht.getMaxProgress())
    healNote = 'locked=' + !td.canStartTasks(healQuest) + ' progress=' + td.getProgress(ht) + ' completedWhileLocked=' + td.isCompleted(ht)
  }
  let heal = () => {
    for (let q of quests) {
      if (td.isCompleted(q) || !td.canStartTasks(q)) continue
      for (let t of q.getTasksAsList()) {
        if (td.isCompleted(t) || t.getMaxProgress() <= 0 || td.getProgress(t) < t.getMaxProgress()) continue
        td.setProgress(t, 0); td.setProgress(t, t.getMaxProgress())
      }
    }
  }

  for (let round = 0; round < 80; round++) {
    let progress = false
    heal()
    console.info('QUESTSIM round ' + round + ': ' + done + ' done')
    for (let q of quests) {
      if (td.isCompleted(q) || !td.canStartTasks(q)) continue
      for (let t of q.getTasksAsList()) {
        if (td.isCompleted(t)) continue
        let k = String(t.getCodeString())
        tried[k] = (tried[k] || 0) + 1
        if (tried[k] > 2) continue
        try { doTask(q, t) } catch (e) { fails.push({ quest: title(q), chapter: chap(q), id: q.getCodeString(), type: String(t.getType().getTypeForNBT()), data: String(data(t)), why: 'exception: ' + e }) }
      }
      if (td.isCompleted(q)) {
        done++; progress = true
        for (let r of q.getRewards()) {
          try { r.claim(fp, false) } catch (e) { rewardFails.push({ quest: title(q), reward: String(r.getType()), why: String(e) }) }
        }
        fp.getInventory().clearContent()
      }
    }
    if (!progress) break
  }

  let open = []
  for (let q of quests) {
    if (td.isCompleted(q)) continue
    let deps = []
    for (let o of quests) if (!td.isCompleted(o) && q.hasDependency(o)) deps.push(title(o))
    let tasks = []
    for (let t of q.getTasksAsList()) if (!td.isCompleted(t)) tasks.push(String(t.getType().getTypeForNBT()) + ' ' + String(data(t)) + ' ' + td.getProgress(t) + '/' + t.getMaxProgress())
    open.push({ quest: title(q), chapter: chap(q), id: String(q.getCodeString()), canStart: td.canStartTasks(q), openDeps: deps, openTasks: tasks })
  }
  JsonIO.write('kubejs/exports/crownfall_questsim.json', { total: quests.length, completed: done, heal: healNote + ' -> after unlock completed=' + (healQuest ? td.isCompleted(healQuest) : 'n/a'), fails: fails, rewardFails: rewardFails, open: open })
  console.info('QUESTSIM done: ' + done + '/' + quests.length + ' completed, ' + fails.length + ' task failures, ' + open.length + ' open')
}

ServerEvents.commandRegistry(event => {
  const { commands: Commands } = event
  event.register(Commands.literal('crownfall_questsim').requires(s => s.hasPermission(2)).executes(ctx => { qsRun(ctx.source.server); return 1 }))
})

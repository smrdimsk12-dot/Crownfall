// Dev only: checks that gate stages reach FTB Quests' stage provider (entity tags). Run `crownfall_tagtest`.
ServerEvents.commandRegistry(event => {
  const { commands: Commands } = event
  event.register(Commands.literal('crownfall_tagtest').requires(s => s.hasPermission(2)).executes(ctx => {
    const FPF = Java.loadClass('net.minecraftforge.common.util.FakePlayerFactory')
    const GP = Java.loadClass('com.mojang.authlib.GameProfile')
    const UUID = Java.loadClass('java.util.UUID')
    const HS = Java.loadClass('java.util.HashSet')
    const FD = Java.loadClass('net.darkhax.gamestages.data.FakePlayerData')
    const SH = Java.loadClass('net.darkhax.gamestages.data.GameStageSaveHandler')
    const Stage = Java.loadClass('dev.ftb.mods.ftblibrary.integration.stages.StageHelper')
    let name = 'CrownfallTagTest'
    let set = new HS(); set.add('crownfall:gate_1'); set.add('crownfall:gate_2')
    SH.addFakePlayer(new FD(name, set))
    let fp = FPF.get(ctx.source.server.overworld(), new GP(UUID.fromString('c0ffee00-0000-4000-8000-00000000cf02'), name))
    fp.addTag('crownfall:gate_5')  // stale tag: must be removed
    global.crownfallSyncGateTags(fp)
    let prov = Stage.INSTANCE.getProvider()
    let r = [1, 2, 3, 5].map(n => n + '=' + prov.has(fp, 'crownfall:gate_' + n)).join(' ')
    let ok = prov.has(fp, 'crownfall:gate_1') && prov.has(fp, 'crownfall:gate_2') && !prov.has(fp, 'crownfall:gate_3') && !prov.has(fp, 'crownfall:gate_5')
    console.info('[crownfall-tagtest] provider ' + prov.getClass().getSimpleName() + ' ' + r + ' -> ' + (ok ? 'PASS' : 'FAIL'))
    return 1
  }))
})

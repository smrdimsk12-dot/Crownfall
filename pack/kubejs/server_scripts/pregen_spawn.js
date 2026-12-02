// Crownfall: pre-generate the area around spawn once per new world, in the
// background, so exploring near spawn doesn't stutter (KI-58).
// Chunky keeps going after a restart (config/chunky/config.json).
const PREGEN_RADIUS = 512

ServerEvents.loaded(event => {
  const server = event.server
  const data = server.persistentData
  if (data.getBoolean('crownfall_pregen_started')) return
  // Wait ~10 s: Villager Recruits' command listener crashes on commands sent
  // before the server has fully started.
  server.scheduleInTicks(200, () => {
    data.putBoolean('crownfall_pregen_started', true)
    server.runCommandSilent('chunky world minecraft:overworld')
    server.runCommandSilent('chunky spawn')
    server.runCommandSilent(`chunky radius ${PREGEN_RADIUS}`)
    server.runCommandSilent('chunky start')
    console.info(`[Crownfall] Started Chunky pre-generation, radius ${PREGEN_RADIUS} around spawn`)
  })
})

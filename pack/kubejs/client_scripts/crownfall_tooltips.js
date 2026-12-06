// Crownfall: "Locked" tooltip for tier-gated items (Game Stages crownfall:gate_N).
// An item of tier N needs gate_(N-1) (see server_scripts/crownfall/gates.js).
// Data: crownfall_generated_tooltips.js (tools/tier-audit.py). Text: assets/kubejs/lang/en_us.json.
// Item Stages only blocks pickup/use/JEI; it adds no tooltip of its own here
// (Restriction has no rename set in gates.js), so this line is the only hint.

const $GameStageHelper = Java.loadClass('net.darkhax.gamestages.GameStageHelper')
const $Screen = Java.loadClass('net.minecraft.client.gui.screens.Screen')

function crownfallHasGate(player, stage) {
  try { return $GameStageHelper.hasStage(player, stage) } catch (e) {}
  try { return player.stages.has(stage) } catch (e) {}
  return true // unknown: show nothing rather than a wrong lock
}

ItemEvents.tooltip(event => {
  // marko 2026-12-05: items are not locked any more (only dimensions), so no "Locked" line.
  const CROWNFALL_ITEM_LOCKS = false
  let tiers = global.CROWNFALL_TOOLTIP_TIERS
  if (!CROWNFALL_ITEM_LOCKS || !tiers) return
  Object.keys(tiers).forEach(key => {
    let tier = Number(key)
    let gate = 'crownfall:gate_' + (tier - 1)
    let n = tier - 1
    event.addAdvanced(tiers[key], (item, advanced, text) => {
      let player = Client.player
      if (!player || player.isCreative() || crownfallHasGate(player, gate)) return
      text.add(1, Text.translate('crownfall.tooltip.locked', Text.translate('crownfall.boss.gate_' + n), tier).red())
      if ($Screen.hasShiftDown()) text.add(2, Text.translate('crownfall.tooltip.where', Text.translate('crownfall.boss.where.gate_' + n)).gray())
      else text.add(2, Text.translate('crownfall.tooltip.hint_shift').darkGray())
    })
  })
})

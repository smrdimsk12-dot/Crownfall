// Portal frames from blocks a player can get before entering the dimension (marko 2026-12-06: nobody could get
// into the Verdant Reach). The mod's own frame recipes use that dimension's blocks (ancientwood, basalt bricks...),
// which only exist on the far side; they stay as a second recipe. Build: 10 frame blocks around an empty opening
// at least 2 wide and 3 tall (corners not needed), then right-click the frame with the previous boss's key item.
ServerEvents.recipes(event => {
  const frame = (id, ring, core) => event.shaped('2x crownfall:' + id, ['RRR', 'RCR', 'RRR'], { R: ring, C: core }).id('crownfall:' + id + '_from_overworld')
  frame('verdant_portal_frame', 'minecraft:mossy_stone_bricks', 'minecraft:moss_block')            // Knight's Seal (Fallen Paladin)
  frame('emberforge_portal_frame', 'minecraft:polished_blackstone_bricks', 'minecraft:copper_block') // Shard of Wood (Thornmother)
  frame('sunken_portal_frame', 'minecraft:prismarine_bricks', 'minecraft:sea_lantern')              // Shard of Fire (Forgefather)
  frame('necropolis_portal_frame', 'minecraft:bone_block', 'minecraft:deepslate_tiles')             // Shard of Water (Drowned King)
  frame('shattered_sky_portal_frame', 'minecraft:quartz_bricks', 'minecraft:gold_block')            // Shard of Water (Drowned King)
  frame('throne_gate_frame', 'minecraft:end_stone_bricks', 'minecraft:gold_block')                  // Heart of the End + all five Shards
})

// The Banner of the Realm had no source, so the whole Kingdom quest chapter (it is the first quest) was stuck.
ServerEvents.recipes(event => {
  event.shapeless('crownfall:banner_of_the_realm_item', ['minecraft:blue_banner', 'minecraft:gold_ingot', 'minecraft:emerald']).id('crownfall:banner_of_the_realm')
})

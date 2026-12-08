// Crownfall 0.6 Echoes: Echo Shards (won from Echo fights) trade up into a Godforged Pearl.
ServerEvents.recipes(event => {
  event.shapeless('apotheosis:mythic_material', ['4x crownfall:echo_shard']).id('crownfall:echo_shards_to_godforged_pearl')
})

// Crownfall team rule: no added dragon content (known-issues KI-10, KI-47).
// Occultism's Dragon Familiar ritual is removed so the dragon mob can't be summoned.
ServerEvents.recipes(event => {
  event.remove({ id: 'occultism:ritual/familiar_dragon' })
})

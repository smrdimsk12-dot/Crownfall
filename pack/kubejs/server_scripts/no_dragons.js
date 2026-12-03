// Crownfall team rule: no added dragon content (known-issues KI-10, KI-47).
// Occultism's Dragon Familiar ritual is removed so the dragon mob can't be summoned.
// Rats' Dragon upgrade (flying, fire-breathing rat) and its Dragon Wing ingredient are removed (KI-54).
ServerEvents.recipes(event => {
  event.remove({ id: 'occultism:ritual/familiar_dragon' })
  event.remove({ id: 'rats:upgrades/dragon_upgrade' })
  event.remove({ id: 'rats:dragon_wing' })
})

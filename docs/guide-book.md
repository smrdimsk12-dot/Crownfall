# In-game guide: The Chronicle of the Realm

A Patchouli book (`crownfall:guide`), 10 chapters, 61 entries. Everyone gets it at first login (`pack/kubejs/server_scripts/crownfall/guide_book.js`);
`/chronicle` gives a new copy, and it crafts from a book and an emerald.

- Content source: `tools/guide/content/c_*.py` (plain text with a tiny markup, see `tools/guide/dsl.py`).
- Build: `python3 tools/guide/build_guide.py` writes the JSON into the custom mod's resources
  (`data/crownfall/patchouli_books/guide/book.json`, `assets/crownfall/patchouli_books/guide/en_us/`). `--check` only lints.
  Never edit the generated JSON by hand. The jar must be rebuilt for changes to ship.
- Keys in the text use `{k:key.name}`, which Patchouli shows as the player's real binding.
- When a mechanic changes (portal recipes, gates, scaling numbers, loot), edit the matching content file and rebuild.
  Facts were taken from the code and configs; entries marked "from the mod's own docs" (other mods' portals) were not tested in Crownfall.
- Default keys added to `pack/config/defaultoptions/options.txt`: Open Quests = J (was unbound), Passive Skill Tree = P (clashed with Origins' O).
  Known remaining clashes: Combat Roll and Iron's Spells cast both use R.

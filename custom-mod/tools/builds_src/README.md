# Crownfall final structure files (.nbt)

Copied 2026-12-03 from marko's build world (`saves/New World/generated/crownfall/structures`).
70 files, 15 builds. Target in the mod: `custom-mod/src/main/resources/data/crownfall/structures/<folder>/`.
All saved for 1.20.1 (DataVersion 3465), vanilla blocks only, no saved entities.

Notes for whoever wires them in:
- Connection markers (magenta glazed terracotta) all have `facing` pointing INTO the piece (consistently), not out.
- throne_realm/eclipse_throne.nbt: host_gate:2 (west, x=3 z=23) and host_gate:5 (east, x=43 z=23) are open 5-wide holes
  through the outer wall to the edge of the piece with nothing under them (void). The other 4 host gates are closed with
  purple glass panes as the spec asks. Patch in the file: close both with purple_stained_glass_pane like the others
  (and/or put a back wall + floor behind them), or the player can walk out of the final arena into the void.
- Marker totals in the Final Builders Pack are off by one (Herald's Landing lists 25 but its list adds up to 24,
  Colossus Court 9 vs 8, Bog Heart 18 vs 19). The files match the itemised lists.
- goblin_warrens/big_heap has 258 decorative barrels, junk_hoard 25: only fill the real loot chests.
- storm_citadel files were not changed since Builders Pack 1 (the optional aqueduct safety islands were not added).

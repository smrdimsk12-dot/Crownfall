# Balance sheets

Templates for spec §9. Filled in from Phase 1 onwards and re-run after every mod batch.

| File | Holds |
|---|---|
| `player_budget.csv` | Per-tier player power budget and time-to-kill / time-to-die targets (§8.4). TTK/TTD targets are pre-filled from the spec; stat columns are filled in Phase 4 |
| `scaling.csv` | Every factor of the one scaling formula (§8.2) for the three presets. **Starting values, untested** |
| `weapons.csv`, `armor.csv`, `trinkets.csv`, `spells.csv` | Every item in the pack vs its tier budget. Over +15% → nerf, re-tier or remove |
| `bosses.csv`, `mobs.csv` | Every boss and mob: tier, stats, loot, level band |
| `loot_tiers.csv` | Every structure loot table classified L0–L8 |
| `classes.csv` | Race/class matrix |
| `leveling.csv` | Player level curve (level 10 in ~2 h) |
| `economy.csv` | Prices, sources and sinks; loop check |

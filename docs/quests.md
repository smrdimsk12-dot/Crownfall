# Quest book (FTB Quests, 550 quests)

Spec section 12. Format: FTB Quests 2001.4.22 (MC 1.20.1), SNBT files in `pack/config/ftbquests/quests/`
(`data.snbt`, `chapter_groups.snbt`, `chapters/*.snbt`, `reward_tables/*.snbt`; text is inline, no lang files).
Format checked against the FTB-Quests `1.20.1/main` source: stage task type is `gamestage`, `table_id` on random rewards
is the signed-long form of the table's hex id, kill/item counts are longs.

## Regenerate

```
python3 tools/quests/build_quests.py      # rewrites pack/config/ftbquests/quests/
python3 tools/quests/validate.py          # parse, ids, deps, namespaces, counts (exit 1 on error)
python3 tools/quests/validate.py --write-pending   # refresh tools/quests/pending_ids.txt
```

Quest data lives in `tools/quests/chapters/<group>_*.py` (the prefix picks the chapter group; order is set in
`build_quests.py` GROUPS). Helpers are in `tools/quests/qdsl.py` (`Q`, `kill`, `item`, `dim`, `struct`, `adv`, `gate(n)`,
`coins`, `crate`, ...). Ids are `sha1(chapter|quest key)` so regeneration is stable; edit keys with care.
Layout (x/y) is computed from the dependency graph. Never edit the generated SNBT by hand.

## Structure and counts

| Group | Quests | Source file(s) |
|---|---|---|
| Main Story (Prologue + T1-T8, 9 chapters) | 90 | `main_story.py` |
| Dimensions (20 chapters) | 120 | `dim_a.py`, `dim_b.py`, `dim_c.py` |
| Boss Bounties (custom 12 + Ascension, foreign bosses) | 59 | `boss_all.py` |
| Dungeon Delving (T1-T6) | 54 | `dungeon_all.py` |
| Race and Class (10 races, 10 classes) | 50 | `race_class.py` |
| Skills and Professions | 41 | `skill_all.py` |
| Kingdom | 29 | `kingdom_all.py` |
| Magic | 25 | `magic_all.py` |
| Collections and Tomes (bestiary, trinkets, oaths, tomes) | 61 | `collect_all.py` |
| Repeatable Bounties (daily/weekly) | 21 | `repeat_all.py` |
| **Total** | **550** | |

## Rules followed

- Main story gates use `crownfall:gate_1..7` stage tasks and only the key items and bosses in `docs/phase4/README.md`
  (Bandit Lord, Fallen Paladin, Thornmother, Forgefather, Drowned King, Hollow King, Ender Dragon). The Storm Paladin and
  Hollow Emperor follow the ladder; Ignis is an optional stand-in.
- Mostly kill / dimension / structure / advancement / stage / checkmark tasks; item tasks only for our key items, trinkets and a few crafts.
- Rewards: Lightman's Currency coins (copper, iron = "silver", gold, emerald = "crown"; `economy.csv` is still empty),
  XP, and reward-table crates `crate_t0..t8` / `boss_t1..t8`. Every crate item is at or below its tier; no tier-skipping items.
- Repeatables use `repeat_cooldown` (daily 1728000 ticks, weekly 12096000).

## Open items

- `tools/quests/pending_ids.txt`: crownfall ids (bosses, mobs, items, structures, dimensions) not yet in the mod. Remove lines as they land.
- Modded structure, biome and a few item ids from other mods (Better Dungeons, Dungeons Arise, Moog's, Alex's Caves, Aquamirae,
  Hexerei, Ars, Iron's) are written from memory; namespaces are validated against the pack but exact ids need a boot/`/locate` check.
- Origins race/class ids are not used (tasks are checkmarks plus thematic kills) until the Origins ids are confirmed.
- Story lines beyond the design bible's Pentarchy table are draft.

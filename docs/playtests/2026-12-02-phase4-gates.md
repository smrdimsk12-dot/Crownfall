# Phase 4 gate test — 2026-12-02

Pack 0.4.0-alpha.1 (0.2.0-alpha.19 configs + crownfall 0.3.0-alpha.4), fresh world, dedicated server. Run: `tools/boot-test.sh --keep` once, then `tools/gate-test.sh <crownfall jar>`.

Budget check with the caps live (`tools/tier-audit.py --check`): 1,071 melee weapons and 861 armor pieces, **0 above budget** (ranged weapons and our own hand-balanced gear are not part of the check).

Strict server boot test (`tools/boot-test.sh`): **PASS**, Done in ~200 s, no unallowlisted ERRORs.

World: fresh. Player: server-side fake player "CrownfallGateTest".


## 1. New player (no gates)
- PASS: starts with no gate stages
- PASS: all 363 T2 items are locked (363 locked)
- PASS: all 790 T3 items are locked (790 locked)
- PASS: all 450 T4 items are locked (450 locked)
- PASS: all 1943 T5 items are locked (1943 locked)
- PASS: all 503 T6 items are locked (503 locked)
- PASS: all 429 T7 items are locked (429 locked)
- PASS: all 17 T8 items are locked (17 locked)
- PASS: minecraft:iron_sword is usable
- PASS: minecraft:iron_chestplate is usable
- PASS: crownfall:squires_steel_longsword is usable
- PASS: minecraft:bread is usable
- PASS: diamond sword is tier 3
- PASS: travel to twilightforest:twilight_forest is sealed
- PASS: travel to crownfall:verdant_reach is sealed
- PASS: travel to the_bumblezone:the_bumblezone is sealed
- PASS: travel to minecraft:the_nether is sealed
- PASS: travel to crownfall:emberforge_highlands is sealed
- PASS: travel to aether:the_aether is sealed
- PASS: travel to blue_skies:everbright is sealed
- PASS: travel to blue_skies:everdawn is sealed
- PASS: travel to crownfall:sunken_kingdom is sealed
- PASS: travel to deeperdarker:otherside is sealed
- PASS: travel to undergarden:undergarden is sealed
- PASS: travel to crownfall:hollow_necropolis is sealed
- PASS: travel to minecraft:the_end is sealed
- PASS: travel to crownfall:shattered_sky is sealed
- PASS: travel to crownfall:throne_realm is sealed
- PASS: a real portal trip to the Twilight Forest is cancelled
- PASS: rolled 1426 chest loot tables x3 (30032 stacks): best item tier T0, expected <= T1
- PASS: with no player in the context, no chest yields items above its own tier (1426 tables x2, 18750 stacks)

## 2. No skipping
- PASS: killing the Paladin first does not unlock tier 3 (gates: none)

## 3. After the Bandit Lord (Squire's Spurs in inventory)
- PASS: Spurs grant gate_1 (gates: 1)
- PASS: T2 items are usable
- PASS: T3 items still locked
- PASS: T4 items still locked
- PASS: T5 items still locked
- PASS: T6 items still locked
- PASS: T7 items still locked
- PASS: T8 items still locked
- PASS: Twilight Forest still sealed
- PASS: chest loot best item tier T2 (minecraft:crossbow from ctov:chests/village/village_smith), expected <= T2

## 4. After the Fallen Paladin (Knight's Seal in inventory)
- PASS: Knight's Seal grants gate_2 (gates: 1,2)
- PASS: T3 items are usable
- PASS: Twilight Forest is open
- PASS: Nether still sealed
- PASS: T4 items still locked

## 5. Gear caps
- PASS: 291 capped items report capped stats

**Result: all checks passed**

## Still needs humans

- Client: locked items show the Item Stages message and vanish from JEI; portal message shows; Knightsteel and Squire's Steel tooltips.
- Real Bandit Lord / Paladin kills in multiplayer give everyone the Spurs / Seal and the unlock message (the test uses the key items directly; Game Stages can't store stages for a server-side fake player, so the test mirrors each grant the script reports).

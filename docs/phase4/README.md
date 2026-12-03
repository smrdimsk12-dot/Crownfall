# Phase 4: gating, loot and balance pass 1

Spec §18 Phase 4: Game Stages / Item Stages / dimension gates, loot table rewrite
for every structure mod, balance sheet filled for all gear, nerfs and removals.
DoD: no item above budget; a fresh world can't reach T3 items before beating the
T2 gate boss (tested); `v0.4`.

## How the gates work (for players)

You unlock tiers by beating each tier's gate boss. The boss puts a key item in the
inventory of everyone who fought it (or, for stand-ins, everyone within 64 blocks
when it dies). Until then, higher-tier items drop out of your hands with "you
don't know how to use this yet", are hidden in JEI, and the portals to that
tier's dimensions don't let you through.

| Stage | Earned by | Unlocks |
|---|---|---|
| `crownfall:gate_1` | **Bandit Lord** (Squire's Spurs) | T2 items |
| `crownfall:gate_2` | **Fallen Paladin** (Knight's Seal) | T3 items (diamond, Twilight Forest gear…), Twilight Forest, Verdant Reach, Bumblezone |
| `crownfall:gate_3` | Thornmother (Shard of Wood) | T4 items (netherite scrap…), Nether, Emberforge Highlands |
| `crownfall:gate_4` | Forgefather (Shard of Fire) or Cataclysm's **Ignis** | T5 items (netherite…), Aether, Everbright, Sunken Kingdom |
| `crownfall:gate_5` | Drowned King (Shard of Water) | T6 items, Everdawn, Otherside, Undergarden, Hollow Necropolis, Shattered Sky |
| `crownfall:gate_6` | **Hollow King** (Shard of Stone) or the **Storm Paladin** (Shard of Sky) | T7 items (elytra, Crownsteel…), The End |
| `crownfall:gate_7` | **Ender Dragon** (vanilla) or the optional **Void Sovereign** (Heart of the End) | T8 items, Throne Realm |
| `crownfall:gate_8` | **Hollow Emperor** (kill, everyone within 64 blocks) | Nothing to unlock: the story is over (quests and Ascension hook onto it) |

- Gates are **in order**: a gate is only granted if you have the one before it,
  so beating a later boss early doesn't skip anything.
- T0 and T1 items (wood to iron, Squire's Steel) are never locked.
- Stand-ins keep the alpha playable past T3 until our own bosses exist. Remove
  the stand-in line in `pack/kubejs/server_scripts/crownfall/gates.js` when the
  real boss lands; its key item already counts.
- Ops: `/gamestage add <player> crownfall:gate_2` (and `remove`). Creative and
  spectator players pass sealed portals.

## Files

| File | What |
|---|---|
| `tools/tier-audit.py` | Tiers every item, checks gear against budgets, writes the sheets and the generated scripts. Rules live at the top of the file |
| `pack/kubejs/server_scripts/crownfall/gates.js` | Stage grants (key items, boss kills), Item Stages restrictions |
| `pack/kubejs/server_scripts/crownfall/loot.js` | Loot caps for every chest |
| `pack/kubejs/startup_scripts/crownfall_gates_startup.js` | Sealed dimensions, gear caps |
| `…/crownfall/generated_item_tiers.js` | Item tags `crownfall:tier/2` … `tier/8` (generated) |
| `…/crownfall/generated_loot_tiers.js` | Tier of each chest loot table (generated) |
| `…/startup_scripts/crownfall_generated_nerfs.js` | Attribute caps (generated) |
| `pack/config/item_obliterator.json5` | Removed items (generated) |
| `pack/config/gamestages/known_stages.json` | Stage names for command autocomplete |
| `docs/balance/weapons.csv`, `armor.csv`, `item_tiers.csv`, `loot_tiers.csv`, `player_budget.csv` | Balance sheet |
| `tools/gate-test.sh`, `tools/kubejs-test/` | Server-side gate test (dev only, not shipped) |

## Budgets (docs/balance/player_budget.csv)

| Tier | Melee DPS | Max hit | Armor (full set) | Toughness (full set) |
|---|---|---|---|---|
| T0 | 8.0 | 10.0 | 8 | 0 |
| T1 | 10.4 | 13.0 | 16 | 4 |
| T2 | 12.0 | 15.0 | 18 | 6 |
| T3 | 13.6 | 17.0 | 20 | 8 |
| T4 | 15.5 | 19.4 | 21 | 10 |
| T5 | 17.6 | 22.0 | 22 | 12 |
| T6 | 20.0 | 25.0 | 24 | 14 |
| T7 | 23.0 | 28.8 | 26 | 16 |
| T8 | 26.0 | 32.5 | 28 | 18 |

DPS = damage × attack speed as the tooltip shows it. Anchors: stone sword 8.0,
iron 9.6, Squire's Steel ~10.4, diamond 11.2, netherite 12.8. "Above budget" =
more than +15 % (spec §9).

## How items get their tier

1. Exact list (vanilla diamonds T3, netherite scrap T4, netherite T5, elytra T7…; the Spurs and Seal).
2. Mods whose content lives in a gated dimension: Twilight Forest T3, Aether family and Blue Skies T5, Undergarden and Deeper and Darker T6, Unusual End T7, Nether add-ons T4.
3. Keywords in the id, for gear and materials only (diamond T3, netherite T5, dragon T7, warden T6…).
4. Cataclysm boss gear by boss (Ignis T4, Leviathan T5, Harbinger/Remnant/Maledictus T6, Ender Guardian T7).
5. Any other weapon or armor: by its stats, the lowest tier whose budget it fits ("re-tier").

Then the stats are checked against that tier: items with a fixed tier (1–4)
that are above budget get **capped** (nerfed) to the budget; weapons whose
single hit or armor whose toughness is above budget get capped too. Our own
Crownfall gear is hand-balanced and never capped.

## How loot works

Each of the 1,426 chest loot tables has a tier (`loot_tiers.csv`): vanilla by
structure (village T0, dungeon T1, stronghold T2, bastion T4, ancient city T6,
End city T7), dimension mods by dimension, Nether/End/Deep Dark structures by
name, "treasure/elite/boss/vault" rooms T3, every other overworld structure T2.
When a chest is filled, items above **min(table tier, the opening player's
unlocked tier)** are swapped for Lightman's Currency coins. With Lootr each
player gets their own roll, so a T1 player and a T3 player find different loot
in the same chest.

## Removed (Item Obliterator)

Creative/debug items that show up in survival lists (Blue Skies debug sword,
Born in Chaos "Supreme Measure", Enigmatic Legacy "The Judgement", Twilight
Forest glass sword) and dragon items the team rule forbids (Icarus dragon wings,
Enigmatic Addons Dragon Breath Bow). See known issues KI-10.

## Not done in this pass (next balance pass)

- Ranged weapons are tiered by material and mod only; draw speed and arrow damage aren't audited.
- Trinkets (Curios), spells (Iron's Spells, Ars Nouveau) and Apotheosis affix rarities aren't budgeted yet.
- Extra armor attributes (max health, speed, spell power) are listed in `armor.csv` but not capped.
- Mob loot isn't capped (Item Stages still stops players from using what they can't have).
- Villager and wandering trader trades aren't filtered (same safety net).

# Phase 2: world and content mods (toward ~400)

Spec §18. Mods go in as batches of 25 or fewer. After each batch we run a server boot test, a strict log scan and the dragon audit, then commit and update `docs/modlist.csv`. Each `batch-NN-*.csv` lists the mods we picked (same columns as Phase 1: `name,cf_slug,category,side,why,cf_id`). Required libraries come in automatically and are recorded in `modlist.csv` as LIB rows.

## Batches so far (2026-12-01)

| # | File | Picks | Theme | Server boot | Notes |
|---|---|---|---|---|---|
| 1 | batch-01-worldgen.csv | 25 | Terralith + Tectonic, caves, Nether/End terrain, YUNG's, Sparse Structures | PASS, Done 51 s | Lithostitched added by hand (KI-9); Galosphere data errors allowlisted (KI-8) |
| 2 | batch-02-structures.csv | 22 | ~22 structure/dungeon mods | PASS, Done 65 s | IDAS dropped (needs Create, KI-13); 3 opt-out mods left out of server test (KI-14) |
| 3 | batch-03-dims-bosses.csv | 15 | Aether, Deep Aether, Twilight Forest, Blue Skies, Deeper and Darker, Undergarden, boss mods | PASS, Done 67 s | |
| 4 | batch-04-mobs-difficulty.csv | 18 | Mob mods, Auto Leveling, Champions, Improved Mobs, In Control!, Hardcore Revival | PASS, Done 72 s | Platform lib added (KI-18) |
| 5 | batch-05-gear-magic.csv | 17 | Apotheosis, Epic Knights, Simply Swords, Artifacts, Relics, Ars Nouveau | PASS, Done 69 s | Apotheosis natural bosses off |
| 6 | batch-06-kingdom-food.csv | 22 | MineColonies, Villager Recruits, Lightman's Currency, Farmer's Delight family, Small Ships | PASS, Done 68 s | Delightful + Farmer's Respite dropped (KI-25); ModernFix DFU fix (KI-21) |
| 7 | batch-07-building.csv | 23 | Macaw's, Rechiseled, Handcrafted, Twigs, Woodworks… | PASS, Done 68 s | **Client launch PASS** on marko's PC (`../playtests/2026-12-01-phase2-client-b7.md`) |
| 8 | batch-08-more-content.csv | 20 | Alex's Caves, Bumblezone, End Island, Unusual End, Forbidden & Arcanus, Knight Quest… | PASS, Done 88 s | Bosses'Rise removed (dragon boss); Enemy Expansion removed (KI-32) |
| 9 | batch-09-extras.csv | 15 | Aether Redux, Enigmatic Legacy, Bakery/Brewery, Moog's Nether/Soaring, Tidal Towns, Stoneholm | PASS, Done 139 s | Apotheotic Additions removed (KI-39) |
| 10 | batch-10-research-1.csv | 14 | Aether add-ons, Doggy Talents, Exotic Birds, Critters, Domestication Innovation, T.O Magic 'n Extras, Another Furniture, Supplementaries Squared, Miner's/Ocean's Delight, Dungeon Now Loading, Grimoire of Gaia, Not Enough Animations | PASS, Done 163 s | Every Compat removed (KI-44); Traveloptics gem data allowlisted (KI-43); Gaia is an alpha (KI-45) |
| 11 | batch-11-research-2.csv | 12 | Formations + Formations Nether, ATi Structures, Guard Villagers, Enderman Overhaul, Hexerei, Occultism, Archer's Paradox, Crabber's Delight, Easy Anvils, Trade Cycling, Jade Addons | PASS, Done 178 s | Occultism Dragon Familiar ritual removed via KubeJS (KI-47); Hexerei opted out (server-test skip) |
| 12 | batch-12-research-3.csv | 11 | The Conjurer, Bountiful, Corn/Rustic Delight, Cooking for Blockheads, Ars Instrumentum, Ars Ocultas, Armor of the Ages, Leaves Be Gone, Dynamic FPS, Chat Heads | PASS, Done 184 s | Corn Delight loot fix (KI-49); Armor of the Ages opted out (KI-50) |
| 13 | batch-13-research-4.csv | 11 | Better Village, Enhanced Celestials (blood moons), Illagers Wear Armor, Wan's Ancient Beasts, Duckling, Starbunclemania, Fruits Delight, Harvest with ease, Pick Up Notifier, Visual Workbench, Inventory HUD+ | PASS, Done 155 s | Alshanex's Familiars removed (dragon pet) and Integrated Villages (needs Create) (KI-53); one Aether Redux startup race (KI-51) |
| 14 | batch-14-research-5.csv | 15 | Map Atlases, Chalk, Exposure (cameras), Rats, Villages & Pillages, Better End Cities, Illager Additions, Nyf's Spiders, Naturalist Delight, client effects (Subtle Effects, Particular, Enhanced Boss Bars…) | PASS, Done 152 s | Mobs of Mythology removed (Drake); Rats dragon upgrade recipe removed (KI-54) |
| 15 | batch-15-menus.csv | 2 | Drippy Loading Screen + FancyMenu (with Konkrete, Melody) for Designer Pack 5's loading screen and main menu | PASS (client-only, not on the server) | Needs a client launch to check |

**Total: 398 CurseForge mod jars + the bundled Crownfall jar (0.3.0-alpha.3, from PR #8) + 2 resource packs** (Phase 1 had 121). Batches 1–15 picked 242 mods; the rest are dependencies.

## Client-side mods to check by launching the client

The server test can't see client-only problems (KI-7), so a client launch on marko's PC runs every few batches. Client-only picks in Phase 2: Biome Music (batch 1), Medieval Paintings resource pack (batch 7), Not Enough Animations (batch 10), Dynamic FPS and Chat Heads (batch 12), Inventory HUD+ (batch 13), Enhanced Boss Bars, Subtle Effects, Particular, Make Bubbles Pop, Model Gap Fix, Durability Tooltip (batch 14), Drippy Loading Screen, FancyMenu, Konkrete, Melody (batch 15). Every other Phase 2 mod is `both`, so the client launch also covers their renderers, models and animations (GeckoLib errors seen at batch 7 are cosmetic).

## Rules we apply while adding mods

- CurseForge only. packwiz's slug lookup often picks the wrong project: we check every added name and pin by `cf_id` when needed.
- **No dragon mods.** `tools/dragon-audit.py` lists any dragon/drake/wyvern/wyrm names in each jar's lang file. Real-animal names (Komodo Dragon, dragonfly, dragon fruit) and items dropped by the vanilla Ender Dragon are allowed; dragon-named gear gets renamed in Phase 4 (list in known-issues KI-10).
- Every allowlisted ERROR has a known-issues row.
- Mods whose authors opted out of third-party downloads go in `tools/server-test-skip.txt` (left out of the server test, still shipped in the CurseForge pack).

## Still to do for the Phase 2 Definition of Done

- Mod count target reached (398 + the custom Crownfall jar once PR #8 merges ≈ 400). Research rounds 1–5 became batches 10–14. Further additions only where the design needs them.
- ~~Configure scaling to spec §8.2 and structure distance tiers~~ first pass done 2026-12-02, see `configs.md`. Still open: elite chance by level, themed affix names, in-game checks.
- Every mod dimension reachable (portal test), structure tour on the test seed, 2 h soak test, then tag `v0.2`.

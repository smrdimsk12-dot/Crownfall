# Art docs

Specs for the art team (models, textures, animations). Start with the guide, then do the assets in order.

| File | What |
|---|---|
| [art-guide.md](art-guide.md) | Global rules for every asset: style, palette and colour ramps, texture sizes, Blockbench + GeckoLib setup, cubes, bones, pivots, animation rules, export, file names and folders, hand-off checklist |
| [specs/squires-steel-armor.md](specs/squires-steel-armor.md) | **Asset 1.** T1 Squire's Steel armor set (vanilla-style armor layers + 4 item icons). Pure pixel art, the warm-up |
| [specs/bandit.md](specs/bandit.md) | **Asset 2.** T1 Bandit mob: one GeckoLib model, 4 texture variants (raider, archer, rogue, brute), 11 animations |
| [specs/bandit-lord.md](specs/bandit-lord.md) | **Asset 3.** T1 story boss: GeckoLib model with knees, 2 phases, 15 animations including the death scene |
| [specs/squires-steel-weapons.md](specs/squires-steel-weapons.md) | **Asset 4.** The 6 T1 Squire's Steel weapons: 16×16 icons, 4 bow frames, 3D held models for the longsword and spear, Better Combat notes |
| [specs/bandit-fort.md](specs/bandit-fort.md) | **Asset 5 (builders).** The Bandit Fort: 6 structure pieces, site plan, block palette, markers, boss-arena rules, structure-block saving steps |
| [specs/forest-deer.md](specs/forest-deer.md) | **Asset 6.** Forest deer herd (ambient animal): one four-legged GeckoLib model, stag/doe/fawn textures, 9 animations |
| [specs/t1-trinkets.md](specs/t1-trinkets.md) | **Asset 7.** Six T1 trinkets (Curios), the Squire's Spurs and the Bandit Lord's Keepsake: eight 16×16 icons |
| [specs/fallen-paladin.md](specs/fallen-paladin.md) | **Asset 8.** T2 story boss: GeckoLib model with knees, visor and cape tails, cursed + cleansed textures, 14 animations with parry cues |
| [templates/](templates/) | UV guide images for the armor layers (real size + labelled large) |

Source files (`.bbmodel`) go in `art/blockbench/`, concept images in `art/concepts/<name>/`. Exported files go in `custom-mod/src/main/resources/assets/crownfall/` as listed in each spec.

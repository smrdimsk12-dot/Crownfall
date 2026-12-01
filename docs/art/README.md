# Art docs

Specs for the art team (models, textures, animations). Start with the guide, then do the assets in order.

| File | What |
|---|---|
| [art-guide.md](art-guide.md) | Global rules for every asset: style, palette and colour ramps, texture sizes, Blockbench + GeckoLib setup, cubes, bones, pivots, animation rules, export, file names and folders, hand-off checklist |
| [specs/squires-steel-armor.md](specs/squires-steel-armor.md) | **Asset 1.** T1 Squire's Steel armor set (vanilla-style armor layers + 4 item icons). Pure pixel art, the warm-up |
| [specs/bandit.md](specs/bandit.md) | **Asset 2.** T1 Bandit mob: one GeckoLib model, 4 texture variants (raider, archer, rogue, brute), 11 animations |
| [specs/bandit-lord.md](specs/bandit-lord.md) | **Asset 3.** T1 story boss: GeckoLib model with knees, 2 phases, 15 animations including the death scene |
| [templates/](templates/) | UV guide images for the armor layers (real size + labelled large) |

Source files (`.bbmodel`) go in `art/blockbench/`, concept images in `art/concepts/<name>/`. Exported files go in `custom-mod/src/main/resources/assets/crownfall/` as listed in each spec.

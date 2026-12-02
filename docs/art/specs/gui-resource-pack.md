# Spec: The medieval GUI (buttons, hotbar, inventory, chests)

> Asset #38. The design bible asks for **a medieval UI: parchment, wood and iron frames**, our own and original. This spec repaints Minecraft's own screens: the buttons in every menu, the hotbar, the inventory, chests, the crafting table and the furnace. It's pure pixel art on **fixed layouts**: you paint over Minecraft's file, keeping every slot exactly where it is.
> Read the Art guide first. Uses the frame wood and parchment ramps from Spec 36.

## 1. What it is

These pictures replace Minecraft's in a **resource pack** that ships with Crownfall (`crownfall_ui`). Players see them all the time, so they must be **calm and clear**: the items in the slots are the stars, not the frame.

**The look:** a **parchment** panel inside a **dark wood frame** with small **iron** corner fittings and rivets. Slots are **recessed** squares in the parchment (darker, with a shadow on the top and left inside edge, like a hole). Text in these screens is dark grey in vanilla: parchment keeps it readable.

## 2. How to work on fixed-layout files

1. **Get Minecraft's own files as your template.** Open your Minecraft folder (`.minecraft/versions/1.20.1/`), copy `1.20.1.jar` somewhere else, rename the copy to `.zip` and unzip it. The files are in `assets/minecraft/textures/gui/`.
2. Open each file listed in §4 in your pixel editor and put it on a **layer under** your painting. **Don't move anything**: every slot, button and arrow must stay on exactly the same pixels, or the game draws items in the wrong place.
3. **Repaint every pixel** in our style. Minecraft's pixels are only a guide (Art guide §2.2: original art only). Hide or delete the template layer before you save.
4. Leave transparent what's transparent in the original (the empty parts of the 256 × 256 sheets).

## 3. Test it in the game (do this early)

1. In `.minecraft/resourcepacks/`, make a folder `crownfall_ui`.
2. In it, make a text file `pack.mcmeta` with exactly this:

```
{ "pack": { "pack_format": 15, "description": "Crownfall UI (work in progress)" } }
```

3. Put your files in `crownfall_ui/assets/minecraft/textures/gui/` (and `.../gui/container/` for the containers), with the same names as Minecraft's.
4. In the game: *Options → Resource Packs*, move **crownfall_ui** to the right side. Press **F3 + T** to reload after each change.

## 4. The files

| File (in `textures/gui/`) | What it is | Paint |
|---|---|---|
| `widgets.png` (256 × 256) | The **buttons** in every vanilla menu (three states: greyed, normal, mouse-over: three 200 × 20 strips one under another, find them on the template), the **hotbar** (182 × 22 at the top-left) and the **selected-slot frame** (24 × 24, under the hotbar), plus a few small icons (the lock, the language globe) | Buttons: **the same design as Spec 36's buttons** (wood frame, parchment face, brass caps; mouse-over lighter with brass) so the whole game matches the main menu. Hotbar: a wooden bar with 9 recessed parchment slots and iron rivets between them. Selected frame: **brass** ramps 3–5, 2 px, with tiny corner leaves. The lock icon: an iron padlock. The globe icon: a scroll (as in Spec 36). |
| `options_background.png` (16 × 16, tiles) | The tiled background behind the options, world list and loading-terrain screens (dirt in vanilla) | **Dark wood planks**: frame wood ramps 1–3, 4 planks 4 px tall, staggered joins. Tiles. It is drawn darkened by the game, so make it a bit lighter than you think. |
| `container/inventory.png` (256 × 256, panel 176 × 166) | The player's inventory | Parchment panel, wood frame (4 px), iron corners. The 4 armor slots and the off-hand slot: recessed, with a faint **outline picture** of the item (helmet, chest, legs, boots, shield) in parchment ramp 2. The **black box for the player model**: a darker parchment window with a wood frame. The crafting arrow: an **ink-drawn arrow**. |
| `container/generic_54.png` (256 × 256) | Chests and barrels (big and small chests use the same file) | Same panel style. 6 rows of 9 slots at the top, the player's inventory below. Keep the template's split exactly (the game cuts the picture in two for small chests). |
| `container/crafting_table.png` | The crafting table screen | Panel; a 3 × 3 grid of slots, the arrow, the result slot (bigger, with a **brass** frame). |
| `container/furnace.png` | The furnace (also look at `blast_furnace.png` and `smoker.png`: do the same to all three) | Panel; the **flame** picture (14 × 14, a candle-flame ramp fire) and the **progress arrow** (24 × 17, ink filling in) on the right side of the sheet where the template has them. These are the animated parts: they're drawn partly, so make them look right when cut off. |

**Do not change** any other file in `gui/` in this spec (the creative inventory, the recipe book and mod screens come later).

## 5. Rules

1. **Calm:** the parchment is mostly ramps 3–4; the only bright things are brass details (one or two per screen) and the selected slot.
2. **Slots must read at a glance:** recessed (ramp 2 inside, a 1-px ramp-1 shadow on the top and left inner edges, a ramp-4 line on the bottom and right inner edges), 18 × 18 including the edge, exactly where the template's slots are.
3. **Text must be readable:** the screen titles ("Inventory", "Chest") are drawn in dark grey on top of your panel: keep a calm parchment area where they appear (the template shows the spot: top-left inside the panel).
4. Same colours everywhere: frame wood, parchment, brass, squire steel (iron), ink (rogue cloth ramp 1). No new colours.

## 6. Files to deliver

Folder `crownfall_ui`: the whole test resource pack from §3 (with `pack.mcmeta` and the 8 files: `widgets.png`, `options_background.png`, and `container/inventory.png`, `generic_54.png`, `crafting_table.png`, `furnace.png`, `blast_furnace.png`, `smoker.png`), plus screenshots of each screen in the game with items in it, at GUI scale 2 and 4, in `art/review/`.

## 7. Done when

- [ ] Every slot, arrow and button on exactly the same pixels as vanilla (test: items sit in the middle of every slot)
- [ ] Menu buttons match the main menu buttons (Spec 36)
- [ ] Parchment, wood and iron; calm; titles readable
- [ ] Every pixel repainted (no vanilla pixels left); ramp colours only; tested in game as a resource pack

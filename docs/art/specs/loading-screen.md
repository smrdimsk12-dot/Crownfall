# Spec: The loading screen (a map of the realm)

> Asset #37. What players stare at for one to three minutes while the pack starts. Instead of the red Mojang screen, they see a **hand-drawn map of the realm** on old parchment, with the logo and a progress bar. Built with the **Drippy Loading Screen** mod (by the same maker as FancyMenu; the coder adds it to the pack).
> Read the Art guide first. Do it after the logo (Spec 35) and the main menu (Spec 36): it reuses their ramps.

## 1. What it is

A **parchment map of Aldermere**, the whole world of the story on one page, drawn like an old explorer's map. Every place the player will go is on it as a small drawing. On the first launch it's a promise of the adventure; by the end of the game the player knows every corner.

**No text on the map** (the game is translated into other languages, and the loading tips are drawn by the game). Places are shown by **little pictures**, not names.

## 2. Canvas

Pixel art at **480 × 270** (1×), exported ×4 nearest neighbour = **1920 × 1080**. Same as the menu.

- The **map** fills the middle: a parchment sheet about **400 × 230**, slightly torn at the edges (a few 1–3 px notches), its corners curling (a darker ramp-2 triangle on each corner).
- **Around the map**: a dark **wooden table** (frame wood ramps 1–3, plank lines) with a few objects at the edges: a candle (left), a compass (bottom-right), a quill. Keep them small and at the edges.
- **Bottom band** of the map (y 200–230 of the sheet): calm parchment, where the game writes the loading tips. No drawings there.

## 3. The map

Drawn in **ink** (rogue cloth ramp 1 and frame wood ramp 1, 1-px lines) on **parchment** (parchment ramps 2–5, with darker stains and fold lines: one vertical and one horizontal fold, ramp 2, slightly crooked). Colour is used **lightly**, like watercolour washes on an old map: 1–2 shades per area, mostly ramp 3–4.

| Place | Where on the map | Drawn as |
|---|---|---|
| **The Kingdom** (the Overworld heartland) | Centre | Rolling hills, a few villages (3-px houses), the **royal castle** (the one from the menu, small, 20 px) with a crown flag |
| **The King's Road** | From the south-west edge to the castle | A dotted line (ink) |
| **Bandit Fort** | On the road, south | A small fort with a red flag |
| **The Ruined Cathedral** | East of the castle, on a hill | A cathedral with a broken dome, a sun symbol |
| **The Verdant Reach** | West | A big forest in willow and moss greens, one huge tree (the Heartwood) in the middle |
| **The Emberforge Highlands** | North-east | Mountains in dark grey with orange (candle flame) lava lines, a dwarven gate carved in a cliff |
| **The Sunken Kingdom** | South-east, at sea | Sea in tide blue with wave squiggles, the tops of drowned towers sticking out |
| **The Hollow Necropolis** | Bottom-centre, drawn as a **hole in the map** | A dark circle (deep indigo: heraldic blue ramp 1) with steps going down into it and tiny teal lights (verdigris ramp 4) |
| **The Shattered Sky** | Top edge, **floating** above the map | Small floating islands drawn off the top of the sheet, with clouds |
| **The Throne Realm** | Not drawn: the **top-right corner of the map is torn off**, and a dark purple stain bleeds from the torn edge | The final mystery |
| **Compass rose** | Bottom-left of the sheet | A simple 8-point star with a crown on the north point |
| **Sea creature** (a decoration every old map has) | In the sea | A friendly **whale** spouting (no sea serpents: too close to dragons) |

The **five shard places** (the Heartwood, the dwarven gate, the drowned towers, the Necropolis hole, the floating islands) each get a **tiny dot of their shard colour** (Spec 30) next to them. The player will notice later.

## 4. The progress bar

Drippy draws the bar from our textures.

| File | Size (1×) | Paint |
|---|---|---|
| `loading_bar_frame.png` | 200 × 10 | A **dark wood** frame (frame wood ramps 1–3, 2 px), brass end caps (4 × 10), the inside **empty** (fully transparent) |
| `loading_bar_fill.png` | 196 × 6 | **Ink being drawn**: a line of dark ink (rogue cloth ramp 1–2) on parchment ramp 4, with a ramp-3 wavy texture. Must look right when cut off at any length: no detail at the right end |
| `loading_bar_tip.png` | 8 × 10 | A tiny **quill nib** that sits at the end of the fill (the coder moves it along) |

The bar sits over the bottom band of the map, centred, at about y 236 (1× screen grid).

## 5. The logo

The logo (Spec 35) sits at the top-left of the map at half size, in a small parchment cartouche (a decorative frame: a 2-px ink border with curled ends). Paint the cartouche into the map; the coder places the logo file on top.

## 6. Files to deliver

Folder `loading_screen`:

| File | Size |
|---|---|
| `loading_bg_1x.png` | 480 × 270 |
| `loading_bg.png` | 1920 × 1080 |
| `loading_bar_frame.png`, `loading_bar_fill.png`, `loading_bar_tip.png` | as in §4, plus ×4 copies named `..._x4.png` |
| `loading_mockup.png` | 1920 × 1080: the map with the logo, the bar half full and a sample tip line ("Tip: roll through an attack to dodge it.") |

## 7. Done when

- [ ] Every place from §3 is on the map as a small drawing; no text on the map
- [ ] Looks like an old ink-and-watercolour map: light colour, ink lines, folds, stains, torn corner
- [ ] The bottom band is calm for the tips; the bar looks right at 10 %, 50 % and 100 %
- [ ] Pixel art at 480 × 270 scaled ×4 sharp; ramp colours only; no dragons or sea serpents

# Spec: The main menu (background painting, buttons, layout)

> Asset #36. The title screen, built with the **FancyMenu** mod (already in the pack): the coder puts your pictures and buttons together in FancyMenu's editor. You make a **painting**, a **set of button textures** and a **mock-up** showing where everything goes.
> Read the Art guide first, and do the logo (Spec 35) before or alongside this.

## 1. What it is

The design bible: *"Main menu: a painted castle on a hill at sunrise, the Crownfall logo."* The feeling: **the start of a long adventure**. Dawn, a long road, a castle far away with its banners still flying. Hopeful, a little lonely, very beautiful.

**The story in the picture:** it's the old royal castle of Aldermere, still standing but quiet. In the dawn sky, **five faint streaks of colour** (the five shard colours) fall toward five corners of the world, like shooting stars. Most people won't notice. The ones who do will smile when they find the shards.

## 2. How it's made: pixel art, scaled up

Same style as the game: **pixel art drawn small and scaled up ×4** with nearest neighbour (sharp pixels). Don't paint a smooth digital painting: in the middle of a blocky game it looks pasted in.

- Canvas at 1×: **480 × 270** pixels (16:9). Export ×4 = **1920 × 1080**.
- Ramp colours only (§3 below adds two ramps for the sky). No gradients, no soft brushes. Sky gradients are done with **bands and dithering** (a checkerboard of two colours where they meet, 2–4 px wide).

## 3. New ramps

| Ramp | 1 | 2 | 3 | 4 | 5 |
|---|---|---|---|---|---|
| Dawn sky (top to horizon) | `#2E3466` | `#5A4E86` | `#A0688A` | `#E89A78` | `#FAD49A` |
| Distant blue (far hills, haze) | `#4A5A7E` | `#62749A` | `#8094B4` | `#A2B4CE` | `#C8D4E4` |
| Frame wood (UI, dark walnut) | `#2A1A10` | `#44301E` | `#5E442C` | `#7A5C3C` | `#987852` |
| Parchment (UI) | `#7A6440` | `#A88E62` | `#D2BC8E` | `#E8D8B0` | `#F6EDD2` |

## 4. The painting

### 4.1 Composition (at 1×, 480 × 270)

```
 ┌─────────────────────────────────────────────────────────────┐
 │  sky: dawn ramp 1 at the top → ramp 5 at the horizon          │
 │                                     ·  ·  (5 faint streaks)   │
 │   ┌──────────────┐                                            │
 │   │ LOGO + MENU  │                          ▲ ▲  CASTLE       │
 │   │ calm area,   │                       ▲▲█████▲  on a hill  │
 │   │ x 16–200     │            far hills (distant blue)        │
 │   │              │      ~~~~~~~~~~~ the sun just rising ~~~   │
 │   └──────────────┘   ── the road winds from the bottom ──     │
 │  foreground: dark silhouettes, grass, a signpost, banners      │
 └─────────────────────────────────────────────────────────────┘
```

- **Left 40 % (x 0–200) stays calm**: mostly sky and soft hills. The logo and the buttons go there. No castle, no bright details, no busy edges behind the buttons.
- **The castle on the right third** (centre around x 340, y 120), on a hill, about **80 px wide** and **70 px tall** at 1×: towers with pointed roofs, a keep, walls, banners (heraldic blue with a white crown, Spec 11's colours) flying from the two tallest towers. Windows: a few lit (candle flame ramp 4).
- **The sun** just above the horizon behind the castle's left side: a half disc (candle flame 4–5) with rays done as 1-px lighter bands in the sky.
- **The road:** a dirt road (leather ramps 3–4) starting wide at the bottom-centre and winding up the hills to the castle gate. It's the King's Road (Act I).
- **Far hills and mountains** in distant blue, layered 3 deep, lighter toward the horizon.
- **Foreground** (bottom 40 px): grass and bushes in near-silhouette (hood green ramps 1–2), a wooden **signpost** pointing up the road, a tall **flag** on the left edge.
- **The five streaks:** five thin 1-px lines of colour (2–8 px long, each in its shard colour, ramp 4–5) falling at slight angles in the upper sky, spread out. Subtle.

### 4.2 Layers (deliver both flat and layered)

Paint on **5 layers**, and export each as its own transparent PNG (×4) as well as the flat picture. The coder can move the layers a few pixels when the mouse moves (a parallax effect) if FancyMenu allows it; if not, the flat picture is used.

| Layer | Contents |
|---|---|
| `menu_bg_1_sky.png` | The sky, sun and streaks (no transparency) |
| `menu_bg_2_far.png` | The far mountains |
| `menu_bg_3_hills.png` | The near hills and the road |
| `menu_bg_4_castle.png` | The castle and its hill |
| `menu_bg_5_front.png` | The foreground silhouettes, flag and signpost |

Leave **8 px (at 1×) extra** beyond each edge on layers 2–5 (paint past the frame) so that moving them never shows a gap. Their files are 496 × 286 at 1× (1984 × 1144 at ×4).

### 4.3 Animation (optional, ask the coder first)

Two small loops would bring it to life: the **banners** waving (4 frames) and **one bird** crossing the sky. Make them only if the coder says FancyMenu can play them in this pack's version. Frames as separate PNGs: `menu_banner_0.png` to `_3.png`.

## 5. The buttons

FancyMenu lets us replace the menu buttons with our own pictures. Make them as **pixel art at Minecraft's own size** (FancyMenu scales them with the game's GUI scale, staying sharp).

### 5.1 The wide button (200 × 20 at 1×, three states)

A **dark wood frame** with a **parchment face**, like a wooden sign with paper pinned on it.

| Part | Paint |
|---|---|
| Frame | 2 px, frame wood ramps 1–3, ramp 4 on the top edge, small **iron rivets** (squire steel ramp 4, 1 px) in the four corners |
| Face | Parchment ramp 3 with a 1-px ramp-4 line along its top (lit) and ramp 2 along the bottom; a few 1-px ramp-2 specks (old paper), **nothing in the middle 160 px** (the text goes there) |
| Ends | A small **brass corner cap** (3 × 3, brass ramps 3–5) on each of the four outer corners |

| File | State | Difference |
|---|---|---|
| `button_normal.png` | Normal | As above |
| `button_hover.png` | Mouse over it | The face one ramp **lighter** (parchment 4), the frame's top line in **brass** ramp 4 instead of wood, and a small **brass leaf** (3 px) in each end of the face |
| `button_inactive.png` | Greyed out | The face parchment ramp 2, the frame ramp 1–2, no brass caps (squire steel ramp 2 instead) |

**Make them stretchable (nine-slice):** the 4 px at each end are the "corners", and everything between them must be **the same column repeated** (except the specks: keep them out of the middle). Then the coder can stretch one button to any width.

### 5.2 The small square button (20 × 20, three states)

The same style, square, for icons: `button_small_normal.png`, `_hover.png`, `_inactive.png`.

### 5.3 Six small icons (12 × 12, on transparent, drawn on top of the small buttons)

| File | Icon |
|---|---|
| `icon_options.png` | A **gear wheel** (squire steel ramps 2–4) |
| `icon_language.png` | A **scroll** with two lines of squiggles |
| `icon_accessibility.png` | A simple **figure** with arms out, in a circle |
| `icon_credits.png` | A **quill** in an inkpot |
| `icon_changelog.png` | An **open book** |
| `icon_quit.png` | A **wooden door**, half open |

No brand logos (no Discord, CurseForge, Mojang).

## 6. The mock-up

Make **one picture** of the whole title screen as it should look: `main_menu_mockup.png` (1920 × 1080): the flat painting, the logo (Spec 35) at the top-left calm area, and the buttons stacked below it with their labels written in (plain pixel letters are fine, the game draws the real text). The coder copies this in FancyMenu. Suggested layout:

| Element | Where (in the 480 × 270 1× grid) |
|---|---|
| Logo (the 1× logo is 256 × 96, shown at half size here: 128 × 48) | x 24, y 24 |
| Buttons, 4 wide ones stacked: Begin your Tale (singleplayer), Ride Together (multiplayer), Mods, Options | x 24, y 96, 6 px apart |
| Small buttons in a row: language, accessibility, credits, changelog, quit | x 24, y 196 |
| Version text | bottom-left corner (the game draws it) |

The labels are only suggestions (marko decides the text).

## 7. Files to deliver

Folder `main_menu`:

| File | Size |
|---|---|
| `menu_bg.png` (flat), the 5 `menu_bg_*.png` layers | 1920 × 1080 (layers 1984 × 1144) |
| `menu_bg_1x.png` (the flat 1× source, 480 × 270) | |
| `button_normal.png`, `button_hover.png`, `button_inactive.png` | 200 × 20 |
| `button_small_normal.png`, `_hover.png`, `_inactive.png` | 20 × 20 |
| The 6 `icon_*.png` | 12 × 12 |
| `main_menu_mockup.png` | 1920 × 1080 |
| Optional: `menu_banner_0..3.png` | |

## 8. Done when

- [ ] Pixel art at 480 × 270, scaled ×4 sharp; ramp colours only, sky done in bands and dithering
- [ ] Left 40 % calm; the logo and buttons read clearly on top of it (check the mock-up)
- [ ] The castle at sunrise, the King's Road, the five faint streaks in the sky
- [ ] Buttons in 3 states, stretchable (repeated middle columns); 6 icons; no brand logos
- [ ] Layers line up exactly with the flat picture

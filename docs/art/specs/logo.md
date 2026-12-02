# Spec: The Crownfall logo and pack icon

> Asset #35. The first thing every player sees: on the main menu, the loading screen, the CurseForge page and the launcher. It must look **hand-made**, not like generic AI art or a font from the internet.
> Read the Art guide first (§2 hard rules and §3 colour). This is pixel art, drawn small and scaled up, like everything else in the pack.

## 1. What it is

The design bible: *"Logo: a gold crown cracked into five shards, each shard tinted in one dimension colour. Must look hand-crafted."* Two parts:

1. **The crown emblem:** the Crown of Dawn, cracked into five pieces with thin gaps between them, each piece tinted with its shard's colour.
2. **The wordmark:** the word **CROWNFALL** in **hand-drawn letters** (you draw every letter yourself; no font).

**Use the crown you drew in Spec 30** (`crown_of_dawn` and the five shards). The logo crown is the same crown, bigger and cracked apart. Players should recognise it when they find the shards in the game.

| Shard (left to right on the crown) | Colour (from Spec 30) |
|---|---|
| Stone (outer left, short point) | Deep stone ramps 2–5 |
| Fire | Candle flame ramps 2–5 |
| **Wood (the middle, tallest point)** | Willow leaf ramps 2–5 |
| Water | Tide blue ramps 2–5 |
| Sky (outer right, short point) | Sky pale ramps 2–5 |

The band under the points stays **brass/gold** (brass ramps 2–5), split into five pieces with the points. The gaps between the pieces are **1 px** (at 1× size) and slightly uneven, as if the crown just broke and is still held together by memory.

## 2. Hard rules for the logo

1. **Draw every letter yourself.** No fonts (fonts have licences we can't check, and they look generic). Use the letter guide in §4 as a start.
2. **No dragons, no skulls, no swords crossed behind it** (too generic). The crown is the whole idea.
3. **It must read at small size:** test at 25 % (§6).
4. AI concept tools are fine for **ideas**; every final pixel is yours (Art guide §2.2).
5. Same colour rule as always: ramp colours only, no gradients, no glow effects, no drop shadows from a paint program. A shadow is drawn as pixels in ramp 1.

## 3. Concept prompt (for ideas only)

> Fantasy game logo concept, three thumbnails: a gold medieval crown cracked into five pieces with small gaps between them, each piece's tall point set with a crystal in a different colour (stone grey-violet, flame orange, leaf green in the middle, sea blue, pale sky blue), above the word CROWNFALL in bold hand-lettered medieval capitals, stone or steel letters with a gold edge. Storybook fantasy, clean, pixel-art friendly, plain dark background. No dragons, no skulls, no swords, no text other than CROWNFALL.

Save picks in `art/concepts/logo/`. **Send marko 3 thumbnail ideas first** (rough is fine) and let him pick before you draw the final.

## 4. The design

### 4.1 Canvas

Draw at **1× size: 256 × 96 pixels**, transparent background. Then export a copy scaled **×4** with **nearest neighbour** (no smoothing) = 1024 × 384. Every pixel stays sharp.

```
 ┌──────────────────────────────────────────── 256 ───────┐
 │                  ▲     ▲▲▲     ▲                        │  crown: 64 wide × 40 tall,
 │              ▲   ▲▲   ▲▲▲▲▲   ▲▲   ▲                    │  centred, y 0–39
 │              ▀▀▀▀ ▀▀▀▀ ▀▀▀▀▀ ▀▀▀▀ ▀▀▀▀  (band, 5 pieces)   │
 │                                                          │  gap y 40–45
 │   C  R  O  W  N  F  A  L  L                              │  wordmark: 248 wide × 40 tall,
 │                                                          │  y 46–85
 │                                                          │  y 86–95 free (shadow)
 └──────────────────────────────────────────────────────────┘
```

### 4.2 The crown (64 × 40 at 1×)

- **Band:** 64 wide, 8 tall, along the bottom of the crown (y 32–39): brass ramps 2–5, a ramp-5 shine line on the top edge, a row of 5 small engraved dots (ramp 2), split into 5 pieces by **1-px gaps** under the valleys between the points.
- **Points:** five, each rising from its band piece. Heights: Stone 14, Fire 22, **Wood 30**, Water 22, Sky 14 (the outer ones lean outward 1–2 px). Each point is a brass outline (2 px) filled with its **crystal** (the shard colour, with a ramp-5 sparkle at the top-left and the Spec 30 detail: leaf vein, flame, wave, crack, cloud swirl).
- **The heart:** a small round **end violet** gem (5×5) in the band under the Wood point.
- **The crack:** offset each piece by **1 px** (the outer pieces 1 px outward and 1 px down) so the crown looks broken, not just divided.

### 4.3 The wordmark (CROWNFALL, about 248 × 40 at 1×)

- **Capitals only**, chunky medieval serif letters: each letter about **24 wide × 32 tall**, strokes **5 px** thick, small wedge serifs (2–3 px). 3–4 px between letters.
- **Material:** **carved stone** letters (squire steel ramps 2–4 as stone) with a **brass edge**: a 1-px brass ramp-4 line along the top and left edges of each stroke, ramp-2 brass along the bottom and right.
- **Depth:** a 3-px **extrusion** going down-right in squire steel ramp 1–2 (the letters are blocks, like the game).
- **One crown detail in the letters:** the **O** has a tiny crown (the same five points, 9 px wide, brass) sitting on top of it. Nothing else decorated: keep the word strong and simple.
- **Outline:** a 1-px ramp-1 outline (rogue cloth ramp 1) round the whole word so it reads on any background (light sky or dark wood).

## 5. The pack icon

A **square icon** with only the crown, for the CurseForge page, the launcher and the resource pack.

- Draw at **1×: 100 × 100**, background **heraldic blue** ramp 1 with a 2-px brass frame (rounded corners: cut 3 px off each corner). The crown centred, **80 wide** (redraw it at this size: don't just scale the logo crown, the points need more pixels here).
- Export ×4 = **400 × 400**.
- A tiny **32 × 32** version: the crown only on transparent, redrawn by hand at that size (you'll see why: scaling down ruins pixel art). Used in quest books and the window.

## 6. Test and review

1. Put the logo (the ×4 file) on **four backgrounds**: the main menu painting (Spec 36, or a sunrise sky if it isn't ready), a dark wood colour, a light parchment colour, and pure grey. Readable on all four.
2. Shrink a screenshot to **25 %**: you must still read CROWNFALL and see a crown.
3. Put the pack icon next to 10 other modpack icons on the CurseForge site (a screenshot): does it stand out?

## 7. Files to deliver

| File | Size | Use |
|---|---|---|
| `crownfall_logo_1x.png` | 256 × 96 | The source |
| `crownfall_logo.png` | 1024 × 384 (×4) | Main menu, loading screen |
| `crownfall_wordmark.png` | 1× wordmark only, ×4 | Small places (pause menu) |
| `pack_icon_1x.png`, `pack_icon.png` | 100 × 100, 400 × 400 | CurseForge, launcher |
| `crown_emblem_32.png` | 32 × 32 | Quest book, window icon, `pack.png` |
| The 3 thumbnail ideas and the test screenshots | | `art/concepts/logo/` |

Deliver in a folder `logo` (the coder puts them in the right places: FancyMenu assets, the resource pack, the CurseForge page).

## 8. Done when

- [ ] marko picked one of the 3 thumbnails before the final was drawn
- [ ] The crown matches the Spec 30 crown and shards (same colours, same five points, Wood tallest in the middle)
- [ ] Every letter hand-drawn; readable at 25 % and on all four backgrounds
- [ ] Scaled ×4 with nearest neighbour (sharp pixels, no blur); ramp colours only; no dragons, skulls or swords

# Spec: Coins, kingdom items and faction banners

> Asset #94. The small things the **economy and the kingdom** run on: four coins, reward crates, scrolls and tomes, the **Banner of the Realm**, the **Bounty Board**, the **Dungeon Atlas**, and six **faction emblems** as banner patterns. Pure pixel art.
> Read the Art guide first. Keep the faction colours from the design bible: Crown blue, elven green, dwarven bronze, Church gold, bandit red, Hollow black-violet.

## 1. Items (16×16, `assets/textures/item/`)

| # | Item ID | Must show | Ramp |
|---|---|---|---|
| 1 | `copper_coin` | A round coin 6×6, a simple **wheat sheaf** stamped on it, slightly worn | Copper 2–5 |
| 2 | `silver_coin` | The same coin, a **shield** stamp | Twilight silver 2–5 |
| 3 | `gold_coin` | The same coin, a **sword** stamp | Brass 2–5 |
| 4 | `crown_coin` | A bigger coin 8×8 with a **five-point crown**, a royal purple rim | Crown gold 2–5, royal purple 3 |
| 5 | `coin_pouch` | A small leather drawstring pouch with two coins peeking out | Leather 2–4, brass 4 |
| 6–9 | `reward_crate_common`, `_rare`, `_epic`, `_legendary` | A small wooden **crate** 12×10 with iron corners; the lid band and a padlock change colour: grey, heraldic blue, end violet, crown gold. Legendary has 2 sparkle pixels. Same crate in all four. | Carved wood 2–4 + the band colour |
| 10 | `skill_tome` | A thick book with a **star** on the cover, a ribbon bookmark (the skill-points tome from boss loot) | Heraldic blue 2–4, brass 4–5 |
| 11 | `respec_scroll` | A rolled scroll tied with a ribbon, a **circular arrow** drawn on the open end | Parchment 2–5, bandit red 4 |
| 12 | `recipe_scroll` | A rolled scroll with a small **hammer** mark, a wax seal | Parchment 2–5, brass 3 |
| 13 | `dungeon_atlas` | A folded **map** with a compass rose in one corner and a red X | Parchment 2–5, bandit red 4 |
| 14 | `bounty_notice` | A torn paper note with a pin at the top and a "wanted" sketch (a simple head-and-shoulders silhouette) | Parchment 3–5, rogue cloth 2 |

## 2. Blocks (`assets/textures/block/`)

| File | Paint |
|---|---|
| `banner_of_the_realm.png` | The kingdom's **claim banner** (a block on a pole, the code renders it like a standing banner). 16×32 two-tile texture: the top half a **faded crown blue** cloth with a **gold five-point crown**, a fringed bottom edge; the bottom half the wooden pole with a brass cap. The player raises it to found the kingdom: it should feel hopeful. |
| `banner_of_the_realm_item.png` (16×16, in `item/`) | The banner folded on its pole, the crown showing |
| `bounty_board.png` (front), `bounty_board_side.png`, `bounty_board_top.png` | A wooden **notice board** like a village board: a frame-wood border, a cork-brown board (leather 3–4) with **4 paper notes** pinned at different angles, one with a red pin. Sides: plain planks. Top: a little roof edge. |

## 3. Faction emblems (banner patterns)

Six **banner pattern** textures so the factions can fly their flags. Vanilla banner layout: `assets/textures/entity/banner/<name>.png`, **64×64**, the pattern painted **white on transparent** inside the banner front area (x 1–20, y 1–40; the shield copy at `entity/shield/<name>.png` uses x 1–12, y 1–22). The game tints it, so paint in **pure white** (`#FFFFFF`) and a light grey (`#C8C8C8`) for inner lines only. This is the one place where pure white is right.

| Pattern | Faction | Shape |
|---|---|---|
| `crown_loyalist` | The Crown Loyalists | A **five-point crown** over a straight line |
| `sylvan_court` | The Sylvan Courts | A **tall leaf** with a vine curling round it |
| `deepforge_clan` | The Deepforge Clans | **Crossed hammers** over a small mountain |
| `church_of_the_sun` | The Church of the Sun | A **sun disc** with 8 rays |
| `free_company` | The Free Companies | A **broken chain** link |
| `hollow_host` | The Hollow Host | An **eclipsed sun** (a ring, the centre empty) |

Plus a 16×16 **banner pattern item** for each (`<name>_banner_pattern.png` in `item/`): vanilla's folded paper pattern icon with the emblem drawn small on it.

## 4. Concept prompt

> Item concept sheet on a plain light background: four coins (copper with a wheat sheaf, silver with a shield, gold with a sword, a bigger crown coin with a purple rim), a leather coin pouch, four small wooden reward crates with grey, blue, violet and gold bands, a thick blue book with a star, two rolled scrolls, a folded map with a red X, a pinned paper note, a faded blue kingdom banner with a gold crown on a wooden pole, a wooden village notice board with pinned papers, and six simple white flag emblems: a crown, a leaf with a vine, crossed hammers over a mountain, a sun with rays, a broken chain, an empty ring. Bright storybook fantasy style, pixel-art friendly. No skulls, no dragons, no text.

Save picks in `art/concepts/coins_and_kingdom/`.

## 5. Files to make

| Files | Size | Folder |
|---|---|---|
| 14 items (§1), the banner item, 6 pattern items | 16×16 | `assets/textures/item/` |
| Banner of the Realm (16×32), bounty board (3 faces) | | `assets/textures/block/` |
| 6 banner patterns + 6 shield patterns | 64×64 | `assets/textures/entity/banner/`, `assets/textures/entity/shield/` |
| Review sheet `kingdom_sheet.png` (×8), plus a screenshot of the six banners on real banners in game (any colours) | | `art/concepts/coins_and_kingdom/` |

## 6. Done when

- [ ] The four coins share one shape and read as copper → silver → gold → crown at 1×
- [ ] The four crates are the same crate with only the band and lock changed
- [ ] The six patterns are white on transparent and still read on a banner and a shield
- [ ] Every colour from the ramps; no half-transparent pixels; files named as in §5; art guide §8 checklist ticked

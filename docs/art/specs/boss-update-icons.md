# Spec: Boss update icons (10 icons)

> Asset #101 (Pack 10). Ten 16×16 item icons for the boss update: the **four items that call the new bosses**, their **four Keepsakes**, and the two **Echo** items (Remembrance Candle, Echo Shard). A quick pixel-art job.
> Read the Art guide first and lay the Spec 30 story icons (the other Keepsakes) next to these: the Keepsakes must look like they belong to the same family.

## 1. What they are

| # | Item ID | What it is | Where it comes from |
|---|---|---|---|
| 1 | `goblin_war_drum` | A **soup pot drum**: a small copper pot with goat hide stretched over the top, tied with string, two drumsticks (a spoon and a bone-free wooden stick) | Goblin drummers (rare) |
| 2 | `cracked_bell_clapper` | The **iron clapper** of a church bell: a heavy iron rod with a ball end and a ring at the top, a crack through the ball | Cursed Templars (rare) |
| 3 | `brannocs_tongs` | A pair of **smith's tongs**, long dark iron jaws, the handles wrapped in worn leather, **polished bright** (someone cleaned them every day) | The Forgefather |
| 4 | `grave_key` | A big old **iron key** with a ring bow shaped like a little coffin, teal glint in the bow | Hollow priests (rare) |
| 5 | `keepsake_paper_crown` | Grubnak's **paper crown**: a folded parchment crown with five points and a red wax seal | Grubnak, the Goblin King |
| 6 | `keepsake_bell_ribbon` | A **bell-rope tassel**: the frayed end of a thick rope with a **little blue ribbon** braided in and tied in a bow | Brother Osric, the Bell-Warden |
| 7 | `keepsake_first_nail` | A **crooked iron nail**, very badly made (bent twice, a lumpy head), on a scrap of leather | Kell the Ash-Apprentice |
| 8 | `keepsake_gravediggers_ledger` | A small **ledger book**, worn leather cover, a cord tie, one page sticking out | The Gravewarden |
| 9 | `remembrance_candle` | A **white candle** in a little iron holder with a **pale blue-teal ghostly flame** (not orange): it's lit for someone who is gone | Crafted (candle, amethyst, 4 emeralds) |
| 10 | `echo_shard` | A **shard of pale glass** with a faint figure-like shape inside (a 3-px silhouette of a person), pale violet-blue | Won from Echo fights |

## 2. The family look

1. **Call items (1–4):** heavy, worn, useful tools. Each one tells you **who** it calls: soup (goblins), church iron (the monk), the forge (the dwarf), the tomb (the gravedigger).
2. **Keepsakes (5–8):** small, personal, a bit shabby, **one warm colour detail** each (the red seal, the blue ribbon, the rust on the nail, the cord on the ledger). They sit next to the Spec 30 Keepsakes (the carved bird, the unfinished ring, the ship drawing, the spur, the ribbon).
3. **Echo items (9–10):** **pale teal and violet**, a little ghostly: the only icons in the pack with this colour pair. One glint pixel of `#E8F6FF`.
4. Size rules as always: inside about 12×12, centred, 1-px ramp-1 outline of the main material, one glint pixel.

## 3. Concept prompt

> Item concept sheet, ten small fantasy items on a plain light background: a little copper soup pot drum with goat hide and two sticks; a heavy cracked iron bell clapper; a pair of bright polished blacksmith's tongs with leather-wrapped handles; a big old iron key with a coffin-shaped bow; a folded parchment paper crown with a red wax seal; a frayed rope end with a little blue ribbon braided in and tied in a bow; a badly made crooked iron nail on a scrap of leather; a small worn leather ledger book with a cord tie; a white candle in an iron holder with a pale ghostly blue flame; a pale violet glass shard with a faint human shape inside. Bright storybook fantasy style, simple shapes, pixel-art friendly. No skulls, no bones, no runes, no dragons, no text.

Save picks in `art/concepts/boss_update_icons/`.

## 4. Files

All 16×16 PNGs in `assets/textures/item/`, named exactly as the item IDs: `goblin_war_drum.png`, `cracked_bell_clapper.png`, `brannocs_tongs.png`, `grave_key.png`, `keepsake_paper_crown.png`, `keepsake_bell_ribbon.png`, `keepsake_first_nail.png`, `keepsake_gravediggers_ledger.png`, `remembrance_candle.png`, `echo_shard.png`.

The game shows vanilla stand-in icons until these land (a goat horn, a chain, shears, a tripwire hook, paper, string, a nugget, a book, a candle, the vanilla echo shard).

## 5. Done when

- [ ] Ten icons, 16×16, named exactly as in §4
- [ ] Each call item says who it calls; each Keepsake has its one warm detail
- [ ] The two Echo items use the pale teal and violet pair
- [ ] Art guide §8 checklist ticked

# Fixes from the Pack 3 review (do these first)

> Pack 3 passed: the Goblin, the Templar, the Knightsteel set, the cathedral, the props, the trinkets, the Glowmoth, the Thornling and the Thornmother are all in. Two small fixes, one of them optional. Deliver them together as a folder or .zip called `pack4_fixes`.

| # | Asset | What's wrong | Fix | Files to re-export |
|---|---|---|---|---|
| 1 | Knightsteel longsword **icon** | The grip is 2 px long; the spec asks for 3 (a two-handed sword must show room for two hands, and it's what separates it from the arming sword) | Make the grip **3 px**: pommel 2×2 at (1,13)–(2,14), grip pixels at (3,12), (4,11), (5,10) along the diagonal, then the guard. If that pushes the guard and blade 1 px further up the diagonal, shorten the blade by 1 px so the tip stays at (14,1) | `knightsteel_longsword.png` |
| 2 | Knightsteel crossbow arms *(optional)* | The arms are straight. They work, but they look stiff next to vanilla's | **Curve the arms**: each arm bends back 1 px at its outer third (like a shallow V opened toward the string). Keep the change identical across all **six** frames, then add the extra 1 px bend in `pulling_2`, `arrow` and `firework` as before | All 6 `knightsteel_crossbow_*.png` |

## Done when

- [ ] Longsword icon grip is 3 px, pommel at (1,13)–(2,14), tip still at (14,1)
- [ ] (If you do fix 2) all six crossbow frames have the same curved arms, and only the string, bend and load change between them

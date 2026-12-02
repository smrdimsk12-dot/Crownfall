# Storm Citadel, first build review (2026-12-02)

Files checked: sky_steps, aqueduct, courtyard, spire_top (.nbt, DataVersion 3465 = 1.20.1).

## Passed (committed)
- All four sizes match spec 72 exactly (21x33x30, 13x45x20, 33x33x24, 37x37x30). No structure void. Sky is air.
- No not-allowed blocks (no skulls, spawners, soul fire, red banners, gold blocks, wings).
- Every marker in the spec is present and counted right (connections, spawns, wind, arena:door/center, reward_chest, platform:1-7).
- Jumps: every island-to-island jump in sky_steps is gap 1-2 (spec allows 3), the aqueduct gaps are 2, 3 and 2 (the 3 is exactly on the limit), the courtyard roof jump from the stair is 3 level. Nothing breaks the "never both further and higher" rule. This was checked by script on the block data, still needs a real survival run.
- Spire top: flat floor, 7 sections (centre + 6 wedges), cyan seams, rods on posts, entrance arch, training post with a banner tabard, hay body and target head, reward chest behind it. Very close to the spec.
- Courtyard has everything: colonnade, nests, wind well, garden, spire stair. Best of the four.

## To fix (most important first)
1. Light. A rough light check finds dark spots (below 10) on the sky_steps arrival island, inside the aqueduct pump house, the courtyard south-west and some spire edges. Add a lantern or sea lantern in each.
2. Sky steps is the weakest piece: 7 small islands (spec says 9), all near-identical 3x3 plates with a sea lantern, almost no old-city pieces (spec wants a fallen column, bench, dry fountain, headless cloaked statue). Vary island shapes and add 3-4 ruins. Jumps can be a little harder than 1-2.
3. Aqueduct: no safety islands under the 3 gaps (spec jumping rule: long fall = safety island 4-6 below). Add a small cloud island or ledge under each.
4. Spire top: end rods are 3 tall (spec says 6), floor with rim is 35 across (spec 31, fine if the seam floor itself is 31).
5. Connection terracotta arrows face inward (south marker faces north). Spec says pointing out. Check in game, flip if they point inward.
6. Courtyard has no hanging roots/vines under the island. Nice to add.
7. Write down diorite wall (parapet) in the stand-ins file (done here), and send screenshots next time.

Previews rendered from the NBT: art/review/storm-citadel/*-preview.png

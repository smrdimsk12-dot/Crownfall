## Session report — 2026-12-01
Phase: 3 — Custom mod MVP

Done:
- `custom-mod/` is a working Forge 1.20.1 project (ForgeGradle 6, Parchment, GeckoLib 4.8.6, Curios API, Better Combat data files, datagen, GameTests). Builds `crownfall-0.3.0-alpha.1.jar` (≈200 KB).
- **Squire's Steel armor** (T1): helmet 3 / chest 6 / legs 5 / boots 2 = 16 armor, toughness 1, durability ×20. Uses the designer's textures.
- **Squire's Steel weapons**: longsword (claymore moveset), arming sword (sword), mace (mace), spear (spear), dagger (dagger), shortbow (draws in 0.7 s, arrows ×0.9). Recipes from iron, leather and white wool. **Icons are placeholders** (the designer's weapon art is still in review).
- **Bandit**: 4 variants on one model (gear bones toggled per variant, brute 1.2×). Raiders slash, rogues flank and stab, brutes slam, archers keep 6–14 blocks and draw for 1 s. The first to spot you whistles and nearby bandits join. Damage lands at the animation hit time, so a dodge during the wind-up works. Spawn at night on plains, meadows, forests and savannas.
- **The Bandit Lord**: intro with title card, phase 1 (cleave, overhead slam, shield bash, whistle for bandits at 75 %), invulnerable phase transition at 50 % (throws the buckler), phase 2 (3-hit combo, faster slam, charge that stuns him on walls/pillars). Red ground markers on every wind-up. Arena rules: leash, no damage from outside, pillar breaking, immune to fall/wall/drowning, party HP scaling, 30 s wipe reset. 6 s death scene with his last line, then a personal loot roll for every player who fought. First-kill advancement.
- **Scaling engine v1**: spec §8.2 formula with the three presets from `balance/scaling.csv`, dimension tier table, level bands (bandits 4–14), bosses exempt. **Switches itself off while Auto Leveling is installed** so mob stats have one owner.
- **Mob level HUD**: "Lv N" above levelled mobs, coloured by tier.
- **Bandit Fort placeholder**: generated 31×31 Lord's Hall with 4 pillars; `/crownfall arena bandit_lord` builds it around you and spawns the Lord.
- Balance sheets filled for the T1 items, bandits and the Lord; decisions, changelog and known issues updated.

Tested:
- **Build**: `./gradlew build` OK.
- **GameTests: 15 of 15 pass** on a headless server (`./gradlew runGameTestServer`): formula vs the sanity table, caps, elite bonus, party multiplier; the engine levels a zombie and sets its HP; bandit levels stay in 4–14; bosses exempt; variant stats and brute hitbox; a raider lands a hit; an archer lands an arrow; the Lord's base HP, phase change at 50 %, invulnerability during the transition, fall/wall/drown immunity, wipe reset, leash home, cleave hits in front and not behind; armor and weapon numbers; the placeholder hall builds and places the Lord.
- **Full pack server boot** with the Phase 2 pack (0.2.0-alpha.9) plus our jar: **server reached "Done" in 218 s with 281 server-side jars; zero errors or warnings from `crownfall`** (no client classes loaded on the dedicated server). The engine logged that it yields to Auto Leveling, as designed. The strict log scan flagged 1 ERROR that is not ours and not yet allowlisted: Moonlight `Failed to find child for LeavesType: ars_elemental:yellow_archwood` (from the Phase 2 batches; the Phase 2 thread should triage it).
- **Not tested** (needs humans): the fight itself (readability of the markers, damage, HP, how long it takes), the client side (rendering of the models and animations, the HUD, sounds, placeholder icons), multiplayer party scaling and personal loot in Essential.

Problems found:
- Curios and GeckoLib mixins need refmap remapping in dev runs (fixed in build.gradle).
- See known issues KI-56 to KI-61 (placeholder icons, borrowed sounds, no human boss test, no Keepsake/Spurs yet, Auto Leveling yield, no fort worldgen).

Decisions needed from the team (each with my recommendation):
1. **Remove Auto Leveling so the Crownfall engine owns mob levels?** Recommend **yes**, after the boss playtest: our engine follows the spec formula, has bosses exempt and the party multiplier, and feeds our HUD. Until then the jar is safe to add: it stays off.
2. **The Bandit Lord's last line** is a draft: *"Tell the village... I'm sorry. I only wanted them fed."* Keep it, or write your own?

Next:
- marko + a friend: boss playtest (steps below), then tag `v0.3` if it feels right.
- Swap in the weapon icons and the longsword/spear held models when the art passes review.
- Wire the Bandit Fort jigsaw when the builders deliver the 6 NBT pieces; add the Keepsake and Squire's Spurs with the T1 trinkets.

## Boss playtest for marko and friends (about 20 minutes)

1. In a creative test world (the host has cheats on), stand on flat ground and run `/crownfall arena bandit_lord`. A stone hall appears around you with the Lord at the far end.
2. Everyone switches to survival with Squire's Steel armor and a weapon from the Crownfall creative tab (`/gamemode survival`).
3. Walk toward him. Check: title card, boss bar, his intro animation.
4. Fight. Things to watch and write down:
   - Can you see each attack coming (wind-up pose + red dust on the ground) and roll away in time?
   - Does the overhead slam leave a good window to hit back while his blade is stuck?
   - At 75 %: do 2–3 bandits come in? At 50 %: does he kneel, throw the buckler and roar?
   - Phase 2: lure his charge into a pillar. Is he dazed and easier to hurt?
   - How long did the fight take, and how many times did you die? (target: 3–6 min solo)
5. Try to cheese him: pillar up out of reach, shoot from outside the door, leave the hall. He should break the pillar, ignore outside damage, and reset after 30 s if everyone leaves or dies.
6. When he dies: is the death scene (kneel, helmet off, last line) worth the wait? Does each player get their own loot?
7. Look at a few bandits and zombies: is "Lv N" shown above them? (Only when Auto Leveling is not installed.)

## Addendum — 2026-12-02 (0.3.0-alpha.2)

Done:
- **Designer weapon icons** replace the placeholders; the longsword and spear have their own held models (`forge:separate_transforms`: flat icon in the inventory, 3D model in hand).
- **T1 trinkets** as Curios items (ring, necklace, belt, charm slots): Copper Band, Bandit Signet (2 % from raiders and rogues, +1 % per Looting), Pilgrim's Pendant (slow regen out of combat), Squire's Belt, Lucky Horseshoe, Waywatcher Lantern (night vision on use, 2 min cooldown) and Squire's Spurs.
- **Keepsake of the Bandit Lord** story item (right-click shows 4 memory lines, a draft for the story team).
- The Lord's personal loot now always gives Squire's Spurs and the Keepsake, plus a 30 % trinket roll.
- **Curios is now required** (it was optional in alpha.1). The pack already ships it.

Tested:
- `./gradlew build` OK; **GameTests 17 of 17 pass** (new: trinket bonuses apply and come off; the Lord's loot always has the Spurs and Keepsake).
- **Full pack boot** with the latest Phase 2 branch (configs commit, 341 server jars) plus alpha.2: server reached "Done", **no errors or warnings from `crownfall`**. The strict scan failed on one ERROR: Improved Mobs "Error calculating default weights for item unknown_sword". This comes from Enigmatic Addons' Unknown sword (an NPE inside Enigmatic Legacy while Improved Mobs builds its equipment list). **A control boot without our jar fails on the same error** (Done in 222 s, 1 unallowed ERROR), so it belongs to the Phase 2 pack. Correction to the alpha.1 report above: that log had this error too; I only named the Moonlight one.
- **Still not tested by humans:** the boss fight, client rendering, the trinket icons in Curios slots, multiplayer loot.

## Addendum — 2026-12-02 (0.3.0-alpha.3): the Fallen Paladin

Done:
- **The Fallen Paladin** (T2 story boss) on the designer's model, both textures (cursed, and cleansed for the death scene) and all 14 animations. Entity `crownfall:fallen_paladin`. How the fight works: `custom-mod/README.md` → "How the Fallen Paladin works".
- **Knight's Seal** (`crownfall:knights_seal`, the T2 gate the Phase 4 thread keys on) and his **Keepsake** (worn prayer card, 4 draft memory lines) for every player who fought him.
- Placeholder **cathedral crossing** (35×35, altar, blue and yellow windows, curse stains) and `/crownfall arena fallen_paladin`.

Tested:
- `./gradlew build` OK. **GameTests 25 of 25 pass.** New: base HP and scaling exemption, phase change at 50 % with invulnerability, a freshly raised shield parries (no damage, he staggers), a shield facing away or no shield doesn't, his guard blocks the front but not the back and earns a shield bash, ×1.5 damage while staggered, the loot always has the Seal and Keepsake, the placeholder crossing builds.
- **Full pack boot** (latest Phase 2 branch, 341 server jars) with alpha.3: **PASS**, Done in 233 s, 0 unallowed errors, none from `crownfall`.
- **Not tested by humans:** the fight itself, the client side (model, animations, texture swap, particles).

Decisions needed:
1. **His last lines** are drafts: at 3.8 s *"Twenty years I held it... and you set me free. Thank you."*, then while knighting *"Rise, Knight of the Sun. The first Shard waits beyond the Twilight."* Keep, or write your own? **marko: keep them (2026-12-02).**

### Paladin playtest (about 20 minutes, one player with a shield is enough to start)

1. In a creative test world, stand on flat ground and run `/crownfall arena fallen_paladin`. A white stone hall appears with him kneeling before the altar.
2. Take a shield (offhand) and a sword, put on armor, `/gamemode survival`, and walk toward him.
3. Check the intro: kneel, salute, title card, then the hint line.
4. Fight. Write down:
   - Can you see the **flash on his blade** before each hit? Can you parry (raise the shield just as it flashes)? Is the window too tight or too loose?
   - After a parry, does the **stagger** feel like a reward? Blocking the third cut of his combo should stagger him too.
   - Hit his raised shield: does he bash back? Try an axe on it (it should break his guard).
   - **Beams:** do the red circles give you enough time to step out?
   - Under half health: the curse flares, then the **leap**. Can you dodge the ring? Holding up your shield there should not save you.
   - Fight length and deaths (target: 4–7 min solo).
5. Death scene: does the armor turn bright, does he open his visor, are the two lines readable? Did you get the Knight's Seal and the prayer card?

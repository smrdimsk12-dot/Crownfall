# Crownfall Boss Update · Pack 10

Specs 97–101. These files are arranged relative to the Crownfall repository root. Open any of the four projects in `art/blockbench/` with the GeckoLib plugin to edit the rig, colour atlas and animation keys. The five sheets under `art/concepts/` show the final silhouettes, selected poses and item icons.

| Asset | Editable project | Atlas | Clips |
|---|---|---|---:|
| Grubnak | `goblin_king.bbmodel` | 128×128 | 9 |
| Brother Osric | `bell_warden.bbmodel` | 128×128 + bell crack | 9 |
| Kell | `ash_apprentice.bbmodel` | 128×128 + two emissive maps | 9 |
| Old Wenn | `gravewarden.bbmodel` | 256×256 + crypt glow | 8 |

Runtime assets go in `custom-mod/src/main/resources/assets/crownfall/`. The namespace for the animation keys is `animation.<asset>.<clip>`. The ten 16×16 item textures go under `textures/item/`. Each boss's notes list the art cues for the gameplay integration.

## Combat timing

Times are in seconds. Use the durations from the JSON exports. Markers in the editable projects flag the authored cues. The game controls damage, punish windows, sounds, projectiles, movement, phase transitions and loot.

| Boss | Clip | Trigger | Punish window |
|---|---|---|---|
| Grubnak | `club_sweep` | Hit 0.90 | 1.00–1.40 |
| Grubnak | `belly_slam` | Hit 1.30 | 1.40–2.00 |
| Grubnak | `throw_junk` | Release 1.00 | |
| Grubnak | `drum_call` | Beats 0.40, 0.65, 0.90, 1.15. Final beat and summons 1.20 | 0.00–2.00 |
| Grubnak | `roll` | Rolling from 0.70 to 1.70 | 1.80–2.60 |
| Osric | `bell_slam` | Hit 1.10 | 1.20–1.70 |
| Osric | `chain_whip` | Hit 0.70 | |
| Osric | `toll` | Ring 1.50. Second ring 2.20 in phase 2 | |
| Osric | `unchain` | Chain snaps 1.80 | |
| Osric | `vigil` | 1.00 loop for a 5.50 state | Bell can take hits throughout |
| Osric | `vigil_broken` | Bell struck at entry | 0.00–2.50 |
| Kell | `hammer_combo` | Hits 0.70 and 1.30 | 1.40–1.80 |
| Kell | `overhead_smash` | Hit 1.30 | 1.40–2.00 |
| Kell | `bellows_blast` | Fire cone 1.00–1.70 | 1.70–2.20 |
| Kell | `quench_throw` | Release 0.90. Land 1.30 | |
| Kell | `stoke` | Swap to `ash_apprentice_stoked_glow.png` at 2.00 | |
| Kell | `ember_dash` | Eight-block dash starts at 0.80 | 0.90–1.40 |
| Wenn | `spade_sweep` | Hit 1.00 | 1.10–1.50 |
| Wenn | `spade_slam` | Hit 1.20 | 1.30–1.80 |
| Wenn | `bury_grab` | Grab and push 1.10. Pat the ground at 1.60 and 2.00 | 1.20–2.40 |
| Wenn | `coffin_throw` | Release 1.20. Land 1.80. Replace the coffin at 2.20 | 1.30–2.20 |
| Wenn | `open_the_graves` | Spade beats 0.50, 0.90, 1.30. Lantern up 1.60 | |

`death` last-line cues are Grubnak 3.00, Osric 4.00, Kell 4.00 and Wenn 4.50. Fade Kell's emissive layer at 5.00. Hold the final pose for each death. The bell, chain, flasks, coffin and lantern are rigged so the controllers can address the relevant bones.

The Blockbench projects and native exports were checked for naming, bone references, exact clip lengths, key pose times, loop modes, texture dimensions, masks and cube inflation. The pose studies were rendered from the authored projects. Minecraft controller integration and playtesting remain pending.

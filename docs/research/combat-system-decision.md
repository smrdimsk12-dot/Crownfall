# Combat system decision: Better Combat + Combat Roll vs Epic Fight

> Phase 0 research, 2026-12-01. Spec §2.3. **Recommendation: Better Combat + Combat Roll** (the spec's default), confirmed by the evidence below. Awaiting team sign-off (§17 Q4).

## 1. Availability on 1.20.1 Forge (checked on Modrinth 2026-12-01)

| Mod | Latest 1.20.1 Forge file | Published | Licence |
|---|---|---|---|
| Better Combat | `1.9.0+1.20.1-forge` | 2025-12-02 | All Rights Reserved |
| Combat Roll | `1.3.3+1.20.1-forge` | 2024-08-13 | GPL-3.0 |
| playerAnimator (dependency) | `1.0.2-rc1+1.20-forge` | 2023-06-14 | MIT |
| Epic Fight | `20.15.2-mc1.20.1-forge` | 2026-11-02 | GPL-3.0-or-later |

Both are alive on 1.20.1 Forge. Epic Fight is updated more often; Better Combat's 1.20.1 line is stable and feature-complete.

## 2. Comparison

| Criterion | Better Combat + Combat Roll | Epic Fight |
|---|---|---|
| **Custom weapon support** | A weapon needs only a JSON file (`data/<ns>/weapon_attributes/<item>.json`) pointing at a preset (sword, claymore, spear, mace, dagger…) or custom attack list. No Java coupling. Our 60+ weapons cost minutes each | Weapons need Epic Fight "capabilities" (datapack JSON for weapon type + colliders); custom animations need Epic Fight's own animation format and armature. Workable, but more per-weapon work and a second animation pipeline beside GeckoLib |
| **Mod weapon coverage** | Very wide: Simply Swords, Epic Knights (has a BC rework addon on CurseForge), Spartan Weaponry, Marium's Soulslike, Iron's Spells and many more ship BC JSON or have compat datapacks | Needs a compat addon per weapon mod; many weapon mods have none, so their weapons fall back to generic movesets |
| **Animation quality** | Good, vanilla-adjacent first-person and third-person swings; dodge roll is clean | Best-in-class full-body animations, stamina, skills, guard/parry; a "different game" feel |
| **Feel / fit with our design** | Keeps vanilla's camera and HUD, so all other mods (Jade, minimap, quest book, Origins powers) behave normally | Replaces the combat model and camera feel. Shields, bows, spells and Origins powers all need to be checked against it |
| **Mob/boss compatibility** | Mobs and bosses (Cataclysm, Mowzie's, TF, Aether, our GeckoLib bosses) work unchanged; only the player's attacks change | Mod bosses are untouched, but mob animations for EF need compat packs; players report boss/mod interaction glitches (DawnCraft review: "Epic Fight glitches and won't let you M1"; "bosses crash the game when re-fought") |
| **Multiplayer stability** | Server-authoritative attack validation; widely used in multiplayer packs | Works in multiplayer, but heavier and with more moving parts (stamina, skills, animations synced) |
| **Essential (P2P) compatibility** | Must test emotes vs playerAnimator; no known blocker | Must test emotes vs EF's player model takeover; higher risk because EF replaces the player renderer |
| **Pack ecosystem** | Cisco's, Prominence II and many RPG packs use it; huge config/knowledge base | DawnCraft and a few others; fewer packs → fewer known fixes |
| **Our own class system (Phase B)** | Active abilities are our own code; BC doesn't interfere | EF's skill system overlaps with ours (two "ability" systems) |

## 3. Evidence from other packs

- DawnCraft (Epic Fight-centred, 1.18.2): reviews praise the combat feel but repeatedly report EF input glitches, crashes on boss re-fights and heavy performance cost (see `cisco-analysis.md`). Not all of this is EF's fault, but the risk is visible.
- Cisco's Ultimate and Prominence II (Better Combat): combat itself is rarely criticised; complaints are about balance and stat checks, which are our design problem, not BC's.

## 4. Decision

**Use Better Combat + Combat Roll + playerAnimator.** Reasons, in order:
1. Our 60+ custom weapons need only JSON weapon attributes. That keeps the custom mod focused on bosses, dimensions and systems.
2. Best mod-weapon coverage, so the balance sheet can include every weapon with a real moveset.
3. Lower stability and Essential risk.
4. No overlap with our Phase B class abilities.

**Add-ons to evaluate in Phase 1:** Shield Expansion (parry + shield stamina, available 1.20.1 Forge, Apache-2.0) to make blocking a real choice for the Fallen Paladin fight; Shoulder Surfing Reloaded *or* Better Third Person (pick one; both available).

**Rejected:** Epic Fight. Revisit only if the team specifically wants souls-like combat over everything else; that would mean redoing custom weapon data and accepting the compat risk.

## 5. Things to test in Phase 1
- Better Combat + Essential emotes (both use player animation).
- Combat Roll i-frames vs boss attacks (Cataclysm, our bosses).
- Better Combat with Iron's Spells staffs (spell cast vs swing conflicts).
- Better Combat dual-wield with Curios/Origins powers.

## Sources
- Modrinth API version queries for `better-combat`, `combat-roll`, `playeranimator`, `epic-fight`, `shield-expansion` (loader=forge, game_version=1.20.1), 2026-12-01.
- [Epic Knights x Better Combat Rework on CurseForge](https://www.curseforge.com/minecraft/mc-mods/epic-knights-x-better-combat-rework)
- [DawnCraft reviews on ModDex](https://moddex.gg/modpack/dawn-craft)

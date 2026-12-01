# Cisco's Fantasy Medieval RPG [Ultimate]: analysis

> Phase 0 research, 2026-12-01. Purpose: learn what players love and hate so Crownfall beats it. **Nothing is copied** from Cisco's pack or the other packs below: no configs, quests, scripts, art, names or text.

## 1. Facts (checked 2026-12-01)

| | Cisco's Ultimate |
|---|---|
| CurseForge | project 957753, slug `ciscos-adventure-rpg-ultimate`, by franciscogolden |
| Version | **1.19.2 Forge** only. Latest file V8E (Jun 1, 2026) |
| Downloads | ~5.23M |
| Licence | All Rights Reserved |
| Siblings | **[Lite]** (640K downloads, "an emphasis on performance"), **[Dragonfyre]** (1.0M, the sequel, "1000 years after Ultimate", dragon-themed), *Cisco's Content* and *Cisco's Content [Unbound]* (custom item mods) |
| ModDex community rating | **2.3 / 5** (9 ratings, 8 reviews): gameplay 2.6, aesthetics 2.6, performance 2.9. Ranked #432 among modpacks |

Two useful signals before reading any review:
- The author ships a separate **Lite** pack *because* performance is a problem. We should not need a "lite" version: performance is a design budget from day one (spec §16).
- The successor **Dragonfyre** goes all-in on dragons. Crownfall's **no dragons** rule is a real point of difference in this niche, not just a taste.

## 2. What players say (ModDex reviews of Ultimate)

Paraphrased; the source is linked at the end.

| Theme | What reviewers report | Count |
|---|---|---|
| **"Numbers difficulty"** | Difficulty is stat checks: damage-sponge enemies that one-shot you, rather than mechanics. "It's numbers difficulty again." Feels like a grind, not a challenge | 3 of 8 |
| **Power swings / no balance** | Always either badly undergeared (everything one-shots you) or completely OP (you one-shot everything). Late game you one-shot bosses; one armor set makes you "unkillable" | 4 of 8 |
| **Apotheosis dominates** | The whole pack revolves around upgrading gear with Apotheosis gems; huge XP costs; "if this pack didn't have Apotheosis it would be much better" | 2 of 8 |
| **Cheese and early skips** | Block off dungeon paths, run to the chest, and get the best early-game gear ~10 minutes in. Mob farms replace boss progression ("you don't actually have to fight bosses to upgrade your gear") | 2 of 8 |
| **Armor math** | Armor becomes worthless against high-level mobs; only flat HP and flat damage reduction matter. Passive skill tree: "all that matters is HP" | 1 of 8 |
| **No cohesion / identity** | "The mods don't create one coherent experience"; "no identity"; "a stat check of a modpack"; "worse than a kitchen sink" | 3 of 8 |
| **Boss finding** | Hours spent searching for bosses or their summoning items; Explorer's Compass inaccurate; ends up using cheats | 1 of 8 |
| **Gating frustrations** | The best enchanting is locked to the End, which makes the end game boring | 1 of 8 |
| **Performance** | "Feels really bad", "unoptimised" | 3 of 8 |
| **Dimension clash** | Blue Skies (Everbright/Everdawn) didn't combine well with the other mods | 1 of 8 |
| **Positives** | Freedom to explore from spawn; many origins and builds to try; dimensions and bosses fun in the early/mid game; the custom mod is a plus | 3 of 8 |

## 3. Other packs (learn only, no copying)

| Pack | Version | Players love | Players hate |
|---|---|---|---|
| **Prominence II: Hasturian Era** (15.7M, ModDex 3.5) | 1.20.1 Forge+Fabric | Story with voiced NPCs, custom quest system, talent tree, long-term multiplayer community, lots to explore | Tech mods (Tech Reborn, Modern Industrialization, space travel) that don't fit the medieval theme; classes unbalanced (ranged cheeses everything: "a crossbow and 3 blocks up"); talent tree is small +% nodes with few real choices; equipment is free from exploration and unbalanced; first-day dungeon loot skips progression; enemies always out-level you |
| **DawnCraft** (10.3M, ModDex 3.2) | 1.18.2 Forge | Trailer-quality aesthetics, Epic Fight combat, music, story and questing | Performance and crashes (even on high-end PCs; bosses crash when re-fought); 15+ near-identical iron armor sets; mod weapons with 10× damage differences; magic class starts too weak to progress; backpacks lost on death; abandoned/unsupported |
| **RLCraft Dregora** (1.9M) | 1.12.2 | Brutal survival, realism | Old version; dragons are a headline feature (opposite of our brief) |
| **Better MC [Forge] BMC4** (21.3M) | 1.20.1 Forge | Polished vanilla+, good performance, curated not kitchen-sink | Not an RPG; light difficulty |

## 4. Patterns across all of them

1. **"Kitchen sink with a quest book" is the #1 insult.** Every negative review uses some form of it. A big mod count is only good if every mod has a job.
2. **Balance across mods is where RPG packs die.** Duplicate armor sets, weapons with 10× damage gaps, one gear mod (Apotheosis) eating the whole game, ranged builds cheesing melee bosses.
3. **Difficulty must be mechanical, not just bigger numbers.** Players accept being killed by a telegraphed attack they could have dodged; they hate being one-shot by an off-screen damage sponge.
4. **Progression skips kill the RPG.** First-day dungeon loot, mob farms that replace bosses, rare mounts that bypass exploration.
5. **Players get lost.** Bosses they can't find, quests that don't say where to go.
6. **Performance is judged harshly**, even on strong PCs. Crashes on boss re-fights are remembered.
7. **Abandonment hurts.** Packs that stop being maintained get 1–2 star reviews years later.
8. **Theme drift** (tech in a medieval pack) breaks immersion.

## 5. Keep / drop / improve for Crownfall

### Keep (the formula works)
- Better Combat + dodge roll, Origins races and classes, a passive skill tree, two big magic mods, scaling enemies, many dimensions and structures, a quest book with a story, kingdom building, a coin shop.
- Freedom to explore early (players praised this). We keep it, but scaling makes far-away areas visibly dangerous rather than invisibly lethal.

### Drop
- **Upgraded Netherite family, Dreadsteel-style late power spikes.** Our own tier lines replace them. (Upgraded Netherite has no 1.20.1 Forge version on Modrinth anyway.)
- **Stacked scaling mods** (Auto Leveling + Majrusz Progressive Difficulty + Infernal Mobs + Progressive Bosses + Brutal Bosses all at once). One formula only (see `scaling-mods-decision.md`).
- **Tech mods.** None by default.
- **Duplicate gear** with no distinct role (the DawnCraft "15 iron sets" problem). Each armor/weapon mod must fill a tier slot or be cut.
- **Anything dragon** (Dragon Enchants etc.).

### Improve (where we beat it)

| Weak spot | Crownfall answer | Where |
|---|---|---|
| Numbers difficulty | Telegraphed boss mechanics; scaling formula with caps; target time-to-kill / time-to-die per tier | Spec §6.4, §8, `balance/player_budget.csv` |
| Power swings | Strict stat budgets per tier (±15%), balance sheet re-run after every mod batch | Spec §9 |
| Apotheosis dominance | Apotheosis stays as the loot/affix system, but **affix rarity and gem tiers are gated by our tiers**, enchant table tiers map to our tiers, and gem upgrade costs are tuned against the budget | `progression.md` §2, Phase 4 |
| Armor becomes worthless | Our scaling uses armor-per-level and controlled armor penetration only on late mobs; AttributeFix with sane caps; test the armor formula in the balance sheet | Spec §8.3, §9 |
| "Only HP matters" in the tree | Skill tree tuning pass: cap max-HP nodes, give damage/defence/utility keystones equal weight | Phase 4 |
| Cheese & early skips | LootJS rewrite of every structure chest (no T6 items in T1 chests); Lootr; bosses with anti-cheese (leash, break pillars, arena seal); key items from bosses gate tiers | Spec §6.4, §10 |
| Mob farms replace bosses | Tier materials and keys only drop from bosses/dungeons; farmed mob drops can't carry a player past a gate | Spec §10 |
| Can't find bosses | Every boss has a quest that says where it is; **Dungeon Atlas** item and Explorer's Compass tags; boss summon items findable via quest rewards | Spec §6.7 |
| Ranged cheese | Bosses punish standing still on pillars (projectile reflect phases, pillar breaking), but ranged stays a valid class | Spec §6.4 |
| Performance | Budget from day one; boot test per batch; Spark reports per phase; mid-range PC targets | Spec §16 |
| No identity | Our own mod: 5 dimensions, 12+ bosses, 60+ weapons, Oaths, story | Spec §6, §7 |
| Gating feels arbitrary | Every gate is explained in the quest book and tied to the story ("the Nether opens because you recovered the Shard of Wood") | `design-bible.md` |
| Abandonment | Small batches, changelog, known-issues file; boring but reliable | Spec §19 |

## 6. Limits of this research

- ModDex has only 8 written reviews of Ultimate, so this is directional, not statistical.
- CurseForge comments were not readable for this pack. **Reddit and the pack's Discord were not reviewed** in this pass (Reddit was not reachable from the research tools used); a follow-up pass can add them.
- Claims about specific mods (e.g. "Apotheosis dominates") are about how Cisco's pack configures them, not about the mods themselves.

## Sources

- [Cisco's Fantasy Medieval RPG [Ultimate] on CurseForge](https://www.curseforge.com/minecraft/modpacks/ciscos-adventure-rpg-ultimate)
- [Cisco's Ultimate reviews on ModDex](https://moddex.gg/modpack/ciscos-adventure-rpg-ultimate)
- [Prominence II reviews on ModDex](https://moddex.gg/modpack/prominence-2-hasturian-era)
- [DawnCraft reviews on ModDex](https://moddex.gg/modpack/dawn-craft)
- [RLCraft Dregora on ModDex](https://moddex.gg/modpack/rlcraft-dregora)
- [Better MC BMC4 on ModDex](https://moddex.gg/modpack/better-mc-forge-bmc4)

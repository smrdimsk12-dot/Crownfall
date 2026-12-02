# Decisions log

Format: date · decision · why · alternatives rejected. Decisions marked **(default, awaiting team)** use the spec's recommendation until the team answers the §17 questions.

| Date | Decision | Why | Rejected |
|---|---|---|---|
| 2026-12-01 | Work in `crownfall/` in the project shared folder until a GitHub repo is connected | No repo connected yet | Waiting for a repo (would stall Phase 0) |
| 2026-12-01 | Verify mod availability via the Modrinth API (versions filtered `loader=forge`, `game_version=1.20.1`), and CurseForge for mods missing on Modrinth | The spec says never guess; Modrinth's API is public and exact | Guessing from memory |
| 2026-12-01 | Pack name stays **Crownfall** (team confirmed) | §17 Q1, marko | — |
| 2026-12-01 | **Keep the vanilla Ender Dragon** as the T7 End boss (team decided). The no-dragon rule means **no dragon mods/content added**, not removing vanilla. The Void Sovereign becomes the End's optional post-dragon boss | marko: "keep ender dragon, just no dragon mods" | Replacing the dragon with the Void Sovereign (spec default) |
| 2026-12-01 | Twilight Forest Hydra **kept** (team confirmed) | It is a hydra, not a dragon, and is a core TF progression gate; removing it breaks TF progression | Retexture (art cost), skip (breaks TF's built-in progression locks) |
| 2026-12-01 | Leveling: **Project MMO + Passive Skill Trees** (team confirmed) | Many action-based skills + one tree | Pufferfish's Skills |
| 2026-12-01 | Kingdom: **MineColonies + Villager Recruits** (team confirmed) | Colony + army fits "rebuild the kingdom" and siege events | Recruits only |
| 2026-12-01 | Thirst/temperature only in the Nightmare preset (team confirmed) | Spec §8.3 | On by default |
| 2026-12-01 | Distribution: **CurseForge only** (team decided) | marko | Modrinth |
| 2026-12-01 | Licence: **MIT for code, All Rights Reserved for art**; art is owned by marko and the team that makes it (team left it to us) | Spec §6.1 | — |
| 2026-12-01 | Story "The Shattered Crown" approved; team wants **deep, emotional lore** ("lore that makes us cry") | marko + friends | — |
| 2026-12-01 | Closed alpha for friends first (team confirmed) | Spec §17 Q12 | Public alpha |
| 2026-12-01 | Combat: Better Combat + Combat Roll (team confirmed: "we can try") | | Epic Fight |
| 2026-12-01 | Art and builds (Blockbench models, textures, NBT dungeons) are made by marko and a few friends from our written specs; this is their first modpack, so specs must be step-by-step | marko | Licensed packs |
| 2026-12-01 | More custom mobs, creatures and bosses: the world must feel alive and challenging | marko | — |
| 2026-12-01 | **Design bible and progression ladder approved** (Phase 0 Definition of Done) | marko | — |
| 2026-12-01 | Phase 1 mods are pinned from **CurseForge** with packwiz (`packwiz curseforge add`), not Modrinth | CurseForge-only distribution: a CurseForge export can only reference CurseForge files; Modrinth files would have to be bundled, which ARR licences forbid | Modrinth-first pinning |
| 2026-12-01 | Phase 1 OPTION picks: Shoulder Surfing Reloaded, Xaero's Minimap + World Map, FTB Chunks, no Iron Chests | Maintained; Xaero's is lighter and has the waypoint sharing parties want; FTB Chunks keeps the FTB suite together | Better Third Person, JourneyMap, Open Parties and Claims |
| 2026-12-01 | Scaling (Auto Leveling, Champions, In Control), revive mod and voice chat wait for Phase 2 | They belong with the mobs and multiplayer tests they affect | Adding them to the skeleton |
| 2026-12-01 | Forge **47.4.29** (newest 47.4.x; replaced the 47.4.0 placeholder) | Forge maven checked 2026-12-01; 47.4.28 is "recommended" | 47.4.28 |
| 2026-12-01 | Boot test fails on **any** ERROR not in `tools/log-allowlist.txt`; each allowlist entry needs a known-issues row | Spec §16: zero unexplained errors | Ignoring ERROR lines |
| 2026-12-01 | **Medieval Origins Revival pinned to 6.6.0**, Icarus pinned to 2.13.2; no Sinytra Connector / Fabric Origins | MOR 6.7.x needs Fabric Origins through Connector and crashes on Origins (Forge) | Connector stack: team chose 6.6.0 for now (marko, 2026-12-01); 6.7 trial listed in docs/future-trials.md |
| 2026-12-01 | **Iron's Spells 'n Spellbooks pulled into Phase 1** | MOR race powers use its attributes; it was already KEEP for Phase 2 | Allowlisting 28 power errors |
| 2026-12-01 | **AllTheLeaks** replaces Memory Leak Fix | fxmorin's Memory Leak Fix is no longer on CurseForge | Dropping leak fixes |
| 2026-12-01 | Entity Culling marked client-only | Rendering-only mod; it is opted out of third-party downloads, so server installs can't fetch it | — |
| 2026-12-01 | **Art specs v1**: global art guide + first three assets (Squire's Steel armor, Bandit, Bandit Lord) in `docs/art/` | marko asked for very detailed specs for the head designer (first modpack); armor first teaches palette/UVs, the Bandit teaches GeckoLib on human proportions, then the boss | Starting with the boss (too big a first model) |
| 2026-12-01 | T1 Squire's Steel armor uses **vanilla armor layers** (2 × 64×32), not GeckoLib | Easiest first asset, sits next to vanilla gear, works with trims and Transmog; GeckoLib armor kept for showpiece sets (T4+) | GeckoLib armor for every set |
| 2026-12-01 | Bandits: **one GeckoLib model, 4 texture variants**, gear and weapons as toggleable bones | One model and one animation file serve raider/archer/rogue/brute; less art work, consistent faction look | One model per variant |
| 2026-12-01 | Art sources in `art/blockbench/` (.bbmodel) and `art/concepts/`; exports in `custom-mod/src/main/resources/assets/crownfall/{geo,animations,textures/...}` | Matches the design bible's art folder rules; master files kept with the code | Keeping sources outside the repo |
| 2026-12-01 | AI tools (image generators, Tripo3D) for **concepts only**; never import AI meshes or paste AI pixels | Minecraft needs hand-built cubes at 16 px/block; originality rule | Auto-voxelised Tripo3D meshes |
| 2026-12-01 | **Custom mod stack:** ForgeGradle 6 + Parchment 2023.09.03, GeckoLib 4.8.6 and Curios 5.14.1 (the versions pinned in the pack), Better Combat through `weapon_attributes` data only (no code dependency) | Same jars as the pack, so dev and pack behave alike; data-only Better Combat keeps the mod loadable without it | Hard dependency on Better Combat |
| 2026-12-01 | **One Bandit entity type with 4 variants** (NBT `Variant`), loot table per variant, brute hitbox 1.2× | Matches the art plan (one model, 4 textures); `/summon crownfall:bandit ~ ~ ~ {Variant:"brute"}` picks one | Four entity types |
| 2026-12-01 | **Bandit Lord driven by one state machine, not vanilla goals**; damage lands at the animation hit times; red ground markers during wind-ups; he stops turning ~0.2 s before a hit | The fight teaches dodging, so timing must match what the player sees | Goal-based melee AI (hits whenever in range) |
| 2026-12-01 | Boss loot is **rolled per participating player** and given straight to the inventory at the end of the death scene | Spec §6.4 loot per player; no fights over drops | Shared drop on the floor |
| 2026-12-01 | **Scaling engine v1 yields to Auto Leveling while it is installed** (`scaling.yieldToAutoLeveling`) | Scaling decision: one owner per stat; Auto Leveling is in the Phase 2 pack, so dropping our jar in must not double-scale mobs | Always on (double scaling) |
| 2026-12-01 | Engine scales mob **damage in one LivingHurtEvent hook** instead of the attack-damage attribute | Covers melee, arrows and explosions with one formula | Attribute modifier (misses projectiles) |
| 2026-12-01 | **Bandit Fort placeholder:** a generated 31×31 Lord's Hall (`/crownfall arena bandit_lord`) for playtests; no worldgen until the builders' NBT arrives | Placeholder forts must not spawn in players' worlds | Generating placeholder forts in worldgen |
| 2026-12-01 | **Placeholder weapon icons** (plain line drawings) ship until the designer's Squire's Steel weapon art lands; same file names, so their files replace them | Weapons can be tested now; nothing else changes when art arrives | Missing-texture icons |
| 2026-12-01 | Crownfall sound events **borrow vanilla sounds** in sounds.json until the team records its own | Animation keyframes already name the events | Silent events |
| 2026-12-01 | Bandit Lord's last line kept: *"Tell the village... I'm sorry. I only wanted them fed."* | marko approved the draft | Rewriting it |
| 2026-12-01 | **Open (side note):** remove Auto Leveling so the Crownfall engine owns mob levels? marko will decide later; until then the engine stays off while Auto Leveling is installed | Recommended yes after the boss playtest | — |
| 2026-12-02 | **Curios is now a required dependency** of the crownfall mod; trinket slots come from item tags (`curios:ring/necklace/belt/charm`) and a player slot file | T1 trinkets are Curios items; Curios is already in the pack | Optional integration (more code for no gain) |
| 2026-12-02 | Longsword and spear use the designer's **3D model in hand and the flat icon in the inventory** (`forge:separate_transforms`) | Spec 4: the length sells the reach | 3D model everywhere |
| 2026-12-02 | Every player who fought the Bandit Lord gets **the Squire's Spurs and his Keepsake**; trinkets without a world source yet drop from him at 30 % | Spurs are the T1 gate for each player; the Keepsake is the story beat | One shared drop |
| 2026-12-02 | **Fallen Paladin parry rule:** a shield raised (facing him) 8 ticks or less before a sword hit lands is a parry: no damage, he staggers 1.6 s and takes ×1.5 damage. A shield held longer blocks the vanilla way; blocking his combo's last cut also staggers him | Spec 8: the glint is 0.15 s before each hit; vanilla shields need 5 ticks to block, so the window has to start before the glint to be fair | Parry only inside the 3-tick glint (too tight with server lag); no parry at all |
| 2026-12-02 | The Paladin's **beams and leap are unblockable**: beams deal magic damage (ignores armor and shields), the leap knocks raised shields aside before it hits | The spec marks them as "dodge, don't block": the fight teaches both | Blockable beams |
| 2026-12-02 | Every player who fought the Paladin gets **the Knight's Seal and his Keepsake** (ids `crownfall:knights_seal`, entity `crownfall:fallen_paladin`, as the Phase 4 gates expect) | Same rule as the Spurs | One shared drop |
| 2026-12-02 | Fallen Paladin's last lines kept: *"Twenty years I held it... and you set me free. Thank you."* and *"Rise, Knight of the Sun. The first Shard waits beyond the Twilight."* | marko approved the drafts | Rewriting them |

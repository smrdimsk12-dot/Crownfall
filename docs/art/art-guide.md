# Crownfall Art Guide (global rules)

> Status: v1.0, 2026-12-01. Applies to every model, texture and animation made for Crownfall.
> Read this once fully before your first asset. The asset specs in `specs/` only list what is *different* for that asset.
> Source of truth for style: `docs/design-bible.md` §3 (art direction) and §6 (content rules).

---

## 1. The look in one paragraph

Crownfall is **bright, heroic and readable**. Think a classic storybook adventure in Minecraft's own pixel style: blue skies, warm sunlight, saturated (not neon) colours, clean blocky shapes. Every mob and boss must be **recognisable from 20 blocks away by its silhouette alone**. Darkness is a mood, never a wall: even undead things glow in colour. No gore, no blood splatter, no torture imagery.

Three questions to ask about every asset:

1. **Heroic?** Does it look like something from an adventure, not a horror game?
2. **Readable?** Can you tell what it is and what it is about to do from far away?
3. **Fits its tier?** Does its colour and material say which tier it belongs to (see §3)?

## 2. Hard rules (break these and the asset is sent back)

1. **No dragons.** No dragons, wyverns, drakes or anything dragon-like: no dragon heads on helmets, no dragon-scale armor, no wings on reptiles, no dragon motifs on shields or banners. The only dragon in the pack is vanilla's Ender Dragon, which we don't touch.
2. **Original only.** Never copy, trace or recolour art from another mod, modpack, game or artist. Using an AI image or Tripo3D model **as a concept** is fine; pasting AI pixels into a texture is not.
3. **Cubes only.** Minecraft models are made of boxes (cubes). No triangles, no imported meshes (`.obj`, `.fbx`, `.glb` from Tripo3D or anywhere else).
4. **One pixel density everywhere: 16 texture pixels per block** (1 texture pixel = 1 Blockbench unit). Never scale a texture to make it fit.
5. **Names are lowercase `snake_case`** for files, bones and animations. No spaces, no capitals, no dashes.
6. **Medieval fantasy only.** No guns, no modern tech, no sci-fi, no copyrighted characters.

## 3. Colour

### 3.1 Tier palette (from the design bible)

Every piece of gear and every enemy belongs to a tier. Its main colours come from that tier's row.

| Tier | Material | Primary | Accent | Feel |
|---|---|---|---|---|
| T1 Squire | Squire's Steel | Dull grey `#8A8D91` | Leather brown `#7A5232` | Humble, practical |
| T2 Knight | Knightsteel | Polished steel `#C9CED6` | Heraldic blue `#2F5DA8` | Proud, knightly |
| T3 Templar | Wildwood-Bound / Twilight Silver | Moss green `#4E8A3E` | Silver `#D8E3E8` | Ancient, natural |
| T4 Champion | Emberforged Steel | Dark steel `#3C3A3A` | Ember orange `#FF7A1A` (glow) | Heat, power |
| T5 Paladin | Sunforged Gold / Skyglass | Gold `#E9B949` | Sky cyan `#7FD8F2` | Radiant, holy |
| T6 Warlord | Abyssal Iron | Deep iron `#2A2E3A` | Crypt-teal `#3FE0C5` (glow) | Grave, eerie but colourful |
| T7 Crownbearer | Crownsteel | Royal purple `#5A2E8A` | Crown gold `#F2C94C` | Regal |
| T8 Legend | Eternium | Pale white-gold `#F5EBD0` | Prismatic shimmer | Legendary |

Rule of thumb: **a T1 thing never uses T5 gold or T7 purple.** If a bandit has a "gold" chain, paint it brass.

### 3.2 Colour ramps (shades of one colour)

Each material is painted with a **ramp of 5 shades**: darkest shadow → shadow → base → light → highlight. New ramps get added here as new specs need them (deer: spec 6; copper, wood and flame: spec 7; Knightsteel, heraldic blue and cursed tarnish: spec 8; goblin: spec 9; holy stone: spec 14; moth: spec 16; Verdant Reach: specs 17–18; Pack 4: specs 20–31; Pack 5: specs 36–49; Pack 6: specs 50–64; Pack 7: specs 65–79; Pack 8: specs 80–92; Pack 9 (final): specs 93–96).

| Ramp | 1 darkest | 2 shadow | 3 base | 4 light | 5 highlight |
|---|---|---|---|---|---|
| Squire steel | `#3F4247` | `#5E6268` | `#8A8D91` | `#B3B6BA` | `#D9DBDD` |
| Leather | `#3B2516` | `#5A3A22` | `#7A5232` | `#9C6C44` | `#BE8C5E` |
| Linen / gambeson | `#6E5F45` | `#9A8862` | `#C8B68A` | `#E0D2AA` | `#F2E8CC` |
| Brass | `#6B4A1E` | `#96692B` | `#B88A3E` | `#D8AE5A` | `#F0D27E` |
| Rust | `#4A2412` | `#6B3519` | `#8A4A24` | `#A9633A` | `#C98556` |
| Bandit red (faction colour) | `#4A1414` | `#7A1F1F` | `#A8322A` | `#C9503E` | `#E07A5E` |
| Hood green | `#26331C` | `#3B4D2A` | `#566B3A` | `#73884E` | `#95A86A` |
| Rogue cloth | `#1E1E26` | `#2E2E3A` | `#444455` | `#5E5E72` | `#7C7C90` |
| Fur | `#3A2F26` | `#53443A` | `#6B5A4A` | `#8A7764` | `#AA9682` |
| Faded crown blue | `#1F2E4A` | `#2E4470` | `#4A6A99` | `#6B8AB8` | `#94AFD4` |
| Skin A | `#8C5A3C` | `#B97C55` | `#E0A57A` | `#F0C29A` | `#F8DCBC` |
| Skin B | `#5E3A22` | `#83532F` | `#A8703F` | `#C48D58` | `#DCAA78` |
| Skin C | `#3A2318` | `#553324` | `#704632` | `#8C5E44` | `#A87A5C` |
| Hair grey (Bandit Lord) | `#4F4B47` | `#6E6964` | `#8F8A84` | `#B0ABA5` | `#CFCAC4` |
| Deer coat | `#4A2E1C` | `#6E4529` | `#9A6338` | `#B98250` | `#D4A46E` |
| Deer cream | `#8C7656` | `#B39C76` | `#D8C49C` | `#E8D8B4` | `#F4EAD0` |
| Antler | `#5C4A36` | `#7E6A50` | `#A08C6C` | `#C2AE8C` | `#DCCCAC` |
| Copper | `#4A2418` | `#7A3E24` | `#A85A34` | `#CC7E4E` | `#E8A878` |
| Verdigris (old copper green) | `#1E3B36` | `#2F5A50` | `#46806F` | `#66A38E` | `#8EC4AE` |
| Carved wood (pale) | `#5C4128` | `#7E5B39` | `#A3794D` | `#C49A68` | `#DDBB8C` |
| Candle flame | `#8A4A14` | `#C46E1E` | `#E89A30` | `#F7C45A` | `#FDE6A0` |
| Knightsteel (T2) | `#4C525C` | `#7A818C` | `#A3AAB5` | `#C9CED6` | `#EEF1F5` |
| Heraldic blue (T2) | `#142A52` | `#1F3F7A` | `#2F5DA8` | `#4A7CC4` | `#7AA3DA` |
| Cursed tarnish | `#1B1D1A` | `#2A2E28` | `#3E443A` | `#58604F` | `#757E69` |
| Goblin skin | `#2F3A1E` | `#48572B` | `#66783A` | `#86984F` | `#A8B86C` |
| Goblin cloth (mustard) | `#4A3A14` | `#6E5620` | `#94762E` | `#B8963E` | `#D4B45A` |
| Moth dust (meadow) | `#5C4E3A` | `#7E6C50` | `#A38E6A` | `#C4AE88` | `#E0CCA8` |
| Moth dust (reach) | `#2E4440` | `#3F5E58` | `#587C74` | `#7A9E94` | `#A2C2B8` |
| Moth glow (meadow) | `#C49A3C` | `#DDB452` | `#F0CC6C` | `#FAE096` | `#FFF2C8` |
| Glowcap (Reach glowmoth glow; also normal paint for Verdant Reach mobs) | `#2E5C5A` | `#3F8A84` | `#5CB8AA` | `#86D8C8` | `#B6F0E2` |
| Ancientwood bark | `#3A2A1C` | `#55402A` | `#725838` | `#91744C` | `#B09468` |
| Vine green | `#1F3A1A` | `#2E5426` | `#437035` | `#5E8E48` | `#82AE62` |
| Thorn red | `#4A2018` | `#6B3022` | `#8C4430` | `#AD5E44` | `#C87E62` |
| Blossom | `#9A5A6E` | `#C07A8E` | `#E0A2B2` | `#F0C6D0` | `#FAE6EA` |
| Elf skin (green-gold) | `#5A5A30` | `#7E7E45` | `#A3A262` | `#C2C084` | `#DCDAA8` |
| Moss | `#2A3C1A` | `#3E5626` | `#557336` | `#70904A` | `#8EAE62` |
| Willow leaf | `#3C4A22` | `#566A30` | `#728A40` | `#92A858` | `#B4C47A` |
| Holy stone (white calcite) | `#8E8A80` | `#B3AEA3` | `#D2CDC1` | `#E6E2D8` | `#F4F1EA` |
| Twilight silver (T3) | `#6E7C84` | `#95A3AA` | `#B8C6CC` | `#D8E3E8` | `#F0F6F8` |
| Autumn leaf | `#6B2A14` | `#94401C` | `#B85E26` | `#D88236` | `#EEAA52` |
| Troll skin | `#2C3A34` | `#3E5248` | `#566E60` | `#728C7A` | `#94AA98` |
| Swamp mud | `#2A2418` | `#3E3422` | `#54482E` | `#6E5E3E` | `#8A7852` |
| Hex green | `#3A4214` | `#5A661C` | `#7E8C26` | `#A6B43A` | `#CCD866` |
| Spirit coat (silver) | `#5E626A` | `#80858C` | `#A4A9AF` | `#C8CCD0` | `#E8EBEE` |
| Spirit glow | `#7C9AA8` | `#9CBAC6` | `#BCD6E0` | `#DAEEF4` | `#F2FAFC` |
| Otter fur | `#2E1E14` | `#4A3020` | `#6A4630` | `#8C6444` | `#B08A62` |
| Otter cream | `#8A7458` | `#AE9878` | `#CCB896` | `#E2D2B4` | `#F2E8D4` |
| Tide blue | `#14384A` | `#1E5470` | `#2E7896` | `#4E9CB8` | `#86C4D8` |
| Deep stone | `#2A2830` | `#3E3B46` | `#57535F` | `#74707C` | `#96929C` |
| Sky pale | `#5C7A9A` | `#7E9CBC` | `#A4C0DA` | `#C8DCEE` | `#E8F2FA` |
| End violet | `#2A1838` | `#44285A` | `#643C80` | `#8A5AA6` | `#B286CC` |
| Elven marble | `#7A867C` | `#A0AC9E` | `#C4CEBE` | `#DEE5D6` | `#F0F4EA` |
| Heartwood (the wood inside ancientwood) | `#5A3E1E` | `#7E5A2C` | `#A27A3E` | `#C29A56` | `#DCBC78` |
| Dawn sky (top to horizon) | `#2E3466` | `#5A4E86` | `#A0688A` | `#E89A78` | `#FAD49A` |
| Distant blue (far hills, haze) | `#4A5A7E` | `#62749A` | `#8094B4` | `#A2B4CE` | `#C8D4E4` |
| Frame wood (UI, dark walnut) | `#2A1A10` | `#44301E` | `#5E442C` | `#7A5C3C` | `#987852` |
| Parchment (UI) | `#7A6440` | `#A88E62` | `#D2BC8E` | `#E8D8B0` | `#F6EDD2` |
| Deep iron = Abyssal iron (T6) | `#14161E` | `#1E222C` | `#2A2E3A` | `#3E4454` | `#586072` |
| Crypt teal (T6, glow) | `#14504A` | `#1E7A6E` | `#2EA894` | `#3FE0C5` | `#9AF2E2` |
| Royal purple (T7) | `#2A1440` | `#40205E` | `#5A2E8A` | `#7A4AAE` | `#A07ACC` |
| Crown gold (T7) | `#7A5A14` | `#A8801E` | `#D2A632` | `#F2C94C` | `#FAE49A` |
| White-gold (T8) | `#A8987A` | `#C8B894` | `#E2D4B2` | `#F5EBD0` | `#FCF8EC` |
| Hollow steel (black-violet) | `#16141C` | `#24202E` | `#363044` | `#4C445E` | `#6A6080` |
| Emperor purple (faded) | `#2A1630` | `#40224A` | `#583266` | `#744686` | `#9464A6` |
| Dull gold | `#5A4A22` | `#7A6630` | `#9A8442` | `#B8A05A` | `#D2BC7C` |
| Dwarven bronze | `#4A2E14` | `#6E4620` | `#96642E` | `#BC8840` | `#DCB064` |
| Basalt | `#1E1C1E` | `#2E2B2E` | `#403C40` | `#565156` | `#6E686C` |
| Ember (glow and lava) | `#7A2A08` | `#B4440E` | `#E8661A` | `#FF7A1A` | `#FFC070` |
| Dwarf skin (Brannoc) | `#6A4430` | `#8E5E42` | `#B47E5A` | `#D29E78` | `#E8C09C` |
| Salamander belly | `#8A4A22` | `#B46A34` | `#D88C4C` | `#ECAE70` | `#F8D29C` |
| Slag glass | `#14121A` | `#22202C` | `#34303E` | `#4C4658` | `#7A6E86` |
| Emberforged steel (T4) | `#1A1918` | `#2A2827` | `#3C3A3A` | `#575352` | `#78726E` |
| Drowned skin | `#4E6670` | `#6A8490` | `#8AA2AC` | `#AAC0C8` | `#CCDCE2` |
| Admiral navy (faded) | `#141E36` | `#1E2C4E` | `#2C3E68` | `#42588A` | `#647CAA` |
| Coral | `#7A2E34` | `#A8444A` | `#D06660` | `#EC8E7C` | `#F8BCA6` |
| Sea-glass (glow) | `#2E7A78` | `#44A4A0` | `#66C8C0` | `#94E2DA` | `#CAF4EE` |
| Barnacle | `#5E5A52` | `#7E7A70` | `#A09A8E` | `#BEB8AC` | `#DCD6CA` |
| Oilskin (faded) | `#5A4A1E` | `#7E6A2C` | `#A48C3E` | `#C4AC58` | `#DCC87E` |
| Sea blue (Port Halcyon) | `#123A4E` | `#1C5670` | `#287694` | `#3E98B4` | `#6CBCD0` |
| Drowned marble | `#6A8288` | `#8CA4AA` | `#B0C6CA` | `#D0E0E2` | `#EAF4F4` |
| Sunforged gold (T5) | `#7A5414` | `#AE7E22` | `#D4A436` | `#E9B949` | `#F6DE8C` |
| Skyglass (T5) | `#2E7E9A` | `#48A6C2` | `#64C2DC` | `#7FD8F2` | `#C2F0FC` |
| Goat fleece | `#7C7A74` | `#A6A39A` | `#C9C6BC` | `#E2DFD6` | `#F6F4EE` |
| Goat horn | `#3E3428` | `#5E5040` | `#7E6E58` | `#A09078` | `#C4B69E` |
| Auburn hair | `#3E1C10` | `#62301A` | `#8A4626` | `#AE6238` | `#CC8452` |
| Soot | `#1E1C1C` | `#2E2A2A` | `#403A38` | `#58504C` | `#726864` |
| Travel grey (cloak) | `#3A3A3C` | `#545456` | `#707072` | `#8E8E8E` | `#AEADAB` |
| Tomb slate | `#262A30` | `#383E46` | `#4E5660` | `#68727C` | `#8A949E` |
| Bone-brick (ivory stone) | `#6E6656` | `#948A74` | `#B8AE96` | `#D4CCB6` | `#ECE6D6` |
| Storm violet | `#1E1C3A` | `#2E2C56` | `#444276` | `#5E5E96` | `#8484B8` |
| Lightning (glow) | `#4A62C8` | `#6E8AE6` | `#9CB4F6` | `#C8DAFC` | `#F2F6FE` |
| Storm hair (white-blue) | `#8C96A8` | `#AAB4C4` | `#C8D0DC` | `#E0E6EE` | `#F4F7FA` |
| Harpy feather (storm blue) | `#1C2A44` | `#2A3E62` | `#3C5684` | `#5674A4` | `#7E98C2` |
| Sky whale | `#3E5068` | `#566C88` | `#7088A6` | `#90A8C2` | `#B4C8DA` |
| Sky marble | `#7A8CA2` | `#9EAEC2` | `#C2CEDC` | `#DEE6EE` | `#F2F6FA` |
| Cloudstone | `#5C6676` | `#7A8494` | `#98A2B0` | `#B6BEC9` | `#D2D8E0` |
| Abyssal cloth (dark teal) | `#0E2026` | `#163038` | `#20444E` | `#2E5C66` | `#427882` |
| Eclipse gold (glow) | `#8A4A10` | `#C07018` | `#E8A028` | `#FFC848` | `#FFE8A8` |
| Elowen's hair (light chestnut) | `#7A5438` | `#9A6E4C` | `#BA8C64` | `#D4AA80` | `#EAC8A2` |
| Throne stone (bruised) | `#3A3040` | `#56485C` | `#76687A` | `#988A98` | `#BCB0B8` |
| Throne gold (darkened) | `#4A3418` | `#6E4E22` | `#94702E` | `#B89040` | `#D8B260` |
| Prism (T8: 5 colours used in order, not shades) | `#F2B8C6` | `#F6D2A8` | `#BFEAD0` | `#B8DCF4` | `#D6C4F2` |

Use all three skin ramps across the bandit textures so the bandits are a mixed crowd.

### 3.3 Shading rules

1. **Light comes from the top-left-front.** Top faces are lightest, the bottom faces darkest, the left side lighter than the right.
2. **Use the ramp, not the brush.** Every pixel is one of the ramp colours. No soft brushes, no gradients, no blur, no noise filters, no "dodge/burn" tools.
3. **No pure black `#000000` and no pure white `#FFFFFF`.** The darkest shade is ramp 1, the brightest is ramp 5.
4. **Edges:** where two materials meet (cloth against steel), put ramp-1 pixels on the darker material's edge so the shapes separate. Don't draw a black outline around the whole thing.
5. **Detail at 16 px/block is chunky.** A rivet is 1 pixel. A strap is 1 to 2 pixels wide. If a detail needs half a pixel, it can't exist; leave it out.
6. **Leave calm areas.** Not every pixel needs texture. Big flat steel plates read as "steel" with a highlight line and a shadow line, not with noise.
7. **Glow** (T4+ only, not needed for the first three assets): glowing parts go in a separate `_glow.png` with the same layout. Ignore for now.

## 4. Textures

| Thing | Size | Notes |
|---|---|---|
| Items (icons in the inventory) | **16×16** | Like vanilla icons. Transparent background. |
| Blocks | **16×16** per face | Not needed for the first three assets. |
| Vanilla-style armor | **64×32** per layer (two layers) | Fixed vanilla layout; see the Squire's Steel spec. |
| Normal mobs (human-sized) | **64×64 to 128×128** | Whatever Blockbench's template generator picks; see §6.4. |
| Bosses | **128×128** (up to **256×256** for giants) | Same rule: 1 pixel per unit. |

All textures are **PNG, RGBA** (with transparency), sizes are **powers of two** (16, 32, 64, 128, 256). Transparent pixels are fully transparent (alpha 0), never half-transparent: Minecraft entity textures use cut-out transparency, so half-transparent pixels turn into ugly holes or solid blocks.

## 5. Tools and setup

### 5.1 What to install

1. **Blockbench** (free): https://www.blockbench.net. Use the desktop app, not the web version, so plugins and saving work properly.
2. **The GeckoLib plugin.** In Blockbench: *File → Plugins → Available*, search **GeckoLib**, install **GeckoLib Models & Animations** (older Blockbench versions call it *GeckoLib Animation Utils*). Restart Blockbench.
3. **A pixel art editor** (optional; Blockbench can paint too): **LibreSprite** (free) or **Aseprite** (paid).

### 5.2 Blockbench settings (do once)

- *File → Preferences → Settings → Snapping*: keep **grid snapping on** and **move/resize snapping at 1** (whole pixels). Use 0.5 only for pivots that need it.
- *Animation timeline*: set the **snapping to 20 frames per second** (the timeline's settings button, "Snapping": 20). Minecraft runs at 20 ticks per second, so every keyframe lands on a tick.

### 5.3 Using AI concept tools (image generators and Tripo3D)

AI is a **sketchbook**, not a factory. Each spec has a concept prompt. The workflow:

1. Paste the spec's prompt into an image generator (or Tripo3D's text-to-3D). Make 4 to 8 versions.
2. Pick the one that best matches the spec. Change the prompt and repeat if none fit. **The spec wins over the AI**: if the AI adds a dragon on a shield or a modern belt, ignore it.
3. With **Tripo3D**, rotate the 3D result and take **screenshots from the front, side and back**. These are reference images. **Never import the Tripo3D mesh** into Blockbench or the game: it is made of triangles, and auto-voxelised meshes look bad and break the 1 px rule.
4. In Blockbench, load the screenshots as **reference images** (*View → Reference Images*, or drag the image into the viewport and choose "Reference Image") and build cubes over them by hand.
5. Save the chosen concept images in the repo under `art/concepts/<asset_name>/` so the team remembers the target look.

## 6. Models (Blockbench + GeckoLib)

### 6.1 Starting a model

1. *File → New → **GeckoLib Animated Model***.
2. In the dialog: **Model Type: Entity**. **Model Identifier**: the asset's name, e.g. `bandit_lord`. **Box UV: on**. Texture width/height: leave the default; you set it at the end (§6.4).
3. Save the project right away as `art/blockbench/<asset_name>.bbmodel`. Save often. The `.bbmodel` is the **master file**; everything else is exported from it.

### 6.2 Orientation and scale

- **1 Blockbench unit = 1 pixel = 1/16 of a block.** A player is 32 units tall (2 blocks).
- **Feet stand on Y = 0**, the model is **centred on X = 0 and Z = 0**.
- **The model faces north** (the "N" side of Blockbench's compass, the side you see in the default front view). If the model shows up backwards in game, the whole model was built facing the wrong way.
- **Left and right are the character's own.** `right_arm` is the arm the character holds its weapon in. When the model faces you, its right arm is on *your* left.

### 6.3 Cubes

- **Whole numbers only** for size and position (Box UV needs this). Sizes like 4×12×4 are fine; 4.5×12×4 is not.
- To make a layer that sits just outside another (a hood over a head, a jerkin over a body), use the cube's **Inflate** value. **Only these steps: 0.25, 0.5, 0.75, 1.0** (1.5 only for the vanilla helmet shell). Odd values like 0.55 look fine alone but make layers flicker against each other and break the matching between models. Inflate grows the cube without changing its texture size, so the pixel density stays right.
- **Cube rotation:** only on cubes that never move on their own, and only in steps of **22.5°** (0, ±22.5, ±45). If something needs to swing, give it its own bone and rotate the bone.
- **Mirror UV** for left/right pairs: build the right arm, duplicate it, move it, tick **Mirror UV** on the copy. A duplicate keeps the same UV offset, so both sides share one painted area and you paint it once. The specs say which parts share; parts that must look different (e.g. one arm has a buckler strap) get their own UV offset.
- **Cube budgets:** human-sized mob **≤ 70 cubes**, boss **≤ 150 cubes**. More cubes cost frame rate in big fights.
- **Name cubes** after what they are (`blade`, `grip`, `hood_tip`). Bones matter more (§6.5), but named cubes make the model easy to fix later.

### 6.4 Texture creation (Box UV template)

Make the texture **after** the model's cubes are final (changing cubes later moves the UV layout).

1. *Textures panel → Create Texture* (the "+" button).
2. Name: the texture file name from the spec (e.g. `bandit_lord`). **Template: on**. **Resolution: 16** (pixels per block). Leave "Compress" off for your first models, it makes the layout harder to read.
3. Blockbench packs every cube's faces into the texture and picks the size. **Check it's a power of two** (64, 128, 256). If it's not (e.g. 96), set it to the next power of two in *Texture → Properties*, **without** resizing the image content.
4. Paint in Blockbench's **Paint** tab or export the PNG and paint it in LibreSprite/Aseprite, then reload it in Blockbench (it updates live if you use *Texture → Open in external editor*).

### 6.5 Bones

Bones are the "groups" in Blockbench's outliner. Animation moves bones, never single cubes.

1. **Every model has a `root` bone** with its pivot at **0, 0, 0**. Everything else goes inside `root`. No cube sits directly in `root`.
2. **Names are fixed by the spec.** The code looks bones up by name: `head` (turns to look at the player), `right_arm`, `left_arm`, `right_leg`, `left_leg`, and any bone the spec lists for weapons or items. Misspell `head` and the mob will stare straight ahead forever.
3. **The pivot is the joint.** Put each bone's pivot where the real joint is: neck for `head`, top of the shoulder for arms, top of the thigh for legs, the hand's grip for a weapon. Wrong pivots are the number one beginner bug: the arm swings around its elbow or the head rolls off its neck.
4. **Parent bones to what they ride on.** A helmet is a child of `head`; a sword is a child of the hand it's held in; a quiver is a child of the torso. Then they move along for free.
5. **Bones that the code shows or hides** (variant gear, weapons) are listed in each spec. Put their cubes in their own bone so the code can toggle them.

### 6.6 Animations

All animations are made in Blockbench's **Animate** tab and saved in one animation file per model.

| Rule | Detail |
|---|---|
| **Names** | `animation.<model>.<name>`, e.g. `animation.bandit_lord.attack_cleave`. The `<name>` part comes from the spec. |
| **Length** | Set exactly as in the spec (right-click the animation → Properties → Length). Times are in seconds; 1 tick = 0.05 s. |
| **Tick grid** | Every keyframe sits on the 20 fps grid (multiples of 0.05 s). Lengths and hit times in the specs are always exact; if a spec ever gives an in-between pose off the grid, snap that pose to the nearest tick. |
| **Loop mode** | Set in the animation's properties: **Loop** (idle, walk), **Play once** (attacks, hurt), **Hold on last frame** (death, bow draw). The spec says which. |
| **Seamless loops** | In a looping animation, the **last keyframe equals the first** (copy and paste it). Otherwise it pops every loop. |
| **In place** | Walk and run animations **don't move `root` forward**. The game moves the mob; the animation only moves its limbs. Same for attacks: no big `root` slides. Small `root` bobs (up/down 0.5 to 1 px) are fine. |
| **Key poses, not baked** | Put keyframes **only at the times the spec lists** (the key poses) and let Blockbench interpolate between them. Don't bake (a keyframe on every tick): baked animations play the same but nobody can fix one later, because changing a pose means editing 20 keyframes instead of 1. If a tool bakes for you, re-key it by hand before handing over. |
| **Interpolation** | **Smooth** (Catmull-Rom) for idle, walk and cloth. **Linear** for the strike of an attack so it snaps. |
| **Telegraphs** | Every attack has three parts: **wind-up** (slow, big, readable: the warning), **strike** (fast: 0.1 to 0.2 s), **recovery** (the punish window). Boss wind-ups at T1 are **at least 0.6 s**. Never make a strike without a wind-up. |
| **Hit time** | Each attack in a spec has a **hit time**. That is the moment the code deals damage. The weapon must be in the middle of its swing at exactly that time. Don't change it without updating the spec. |
| **`head` in idle/walk** | Keep `head` rotation small (±10°) in idle and walk: the code also turns the head to look at the player and big animated head turns fight with that. |
| **Sounds** (optional) | You may add *sound keyframes* in the Animate tab's effects track using the names in the spec (e.g. `crownfall:entity.bandit.swing`). If you skip them, the coder adds the sounds in code. |
| **Angles** | Specs describe rotations in words and degrees ("swing forward 70°"). Blockbench shows signed numbers; whichever sign moves the limb the described way is the right one. |

### 6.7 Exporting from Blockbench

Do this every time you hand over a version:

1. **Model:** *File → Export → Export GeckoLib Model* → save as `<name>.geo.json`.
2. **Animations:** in the **Animate** tab, *Animation → Export Animations* (or *File → Export → Export Animations*), tick all of them → save as `<name>.animation.json`.
3. **Texture:** *Texture → Save As* → `<texture_name>.png`.
4. **Project:** *File → Save Project* → `<name>.bbmodel`.

## 7. Files and folders in the repo

The mod code reads the exported files from fixed folders. All paths start at the repo root (`github.com/smrdimsk12-dot/Crownfall`).

| What | Folder | File name |
|---|---|---|
| Blockbench project (master) | `art/blockbench/` | `<name>.bbmodel` |
| Concept images | `art/concepts/<name>/` | anything, e.g. `front.png` |
| GeckoLib model | `custom-mod/src/main/resources/assets/crownfall/geo/` | `<name>.geo.json` |
| GeckoLib animations | `custom-mod/src/main/resources/assets/crownfall/animations/` | `<name>.animation.json` |
| Entity textures | `custom-mod/src/main/resources/assets/crownfall/textures/entity/` | `<texture_name>.png` |
| Armor layers | `custom-mod/src/main/resources/assets/crownfall/textures/models/armor/` | `<material>_layer_1.png`, `<material>_layer_2.png` |
| Item icons | `custom-mod/src/main/resources/assets/crownfall/textures/item/` | `<item_name>.png` |
| 3D item models (held weapons) | `custom-mod/src/main/resources/assets/crownfall/models/item/` | `<item_name>_held.json` |
| Structures (builds) | `custom-mod/src/main/resources/data/crownfall/structures/<dungeon>/` | `<piece>.nbt` |

**How to hand files over:** the easiest way without learning git is GitHub's website. Open the target folder on GitHub, click *Add file → Upload files*, drag the files in, choose *"Create a new branch for this commit and start a pull request"*, and name the branch `art/<name>` (e.g. `art/bandit-lord`). Or send them to marko and he uploads them.

**Licence:** all Crownfall art is **All Rights Reserved**, owned by the team that made it. Write your name next to each asset in `docs/credits.md` (it will be created with the first asset).

## 8. Hand-off checklist (every asset)

Copy this list into your pull request description and tick it.

**Style**
- [ ] Matches the spec's concept and silhouette; readable from 20 blocks (zoom Blockbench out until the model is tiny: can you still tell what it is?)
- [ ] Colours come from the tier palette and ramps in §3; no pure black or pure white
- [ ] No dragon anything; nothing copied from other art

**Model**
- [ ] Facing north, feet on Y = 0, centred on X/Z = 0
- [ ] All cubes whole-number sizes, Box UV, 1 px per unit; cube count within budget
- [ ] Bone names and pivots exactly as in the spec; everything inside `root`

**Texture**
- [ ] PNG, power-of-two size, no half-transparent pixels
- [ ] Every face painted (spin the model: no forgotten grey faces underneath)
- [ ] Every variant texture listed in the spec exists with the same layout

**Animations**
- [ ] Every animation from the spec exists with the exact name, length and loop mode
- [ ] Loops are seamless; walk/run are in place
- [ ] Attacks hit at the spec's hit time; wind-ups are readable

**Files**
- [ ] `.bbmodel`, `.geo.json`, `.animation.json`, `.png` files exported and named as in §7, in the right folders
- [ ] Concept images in `art/concepts/<name>/`
- [ ] Name added to `docs/credits.md`

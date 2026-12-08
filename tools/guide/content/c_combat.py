from dsl import category, entry

category("combat", "Combat and Magic", "minecraft:iron_sword",
         "Fighting, rolling, how mobs scale and how spells work.", 6)

entry("combat", "basics", "Combat basics", "minecraft:iron_sword", """
Crownfall uses **Better Combat**. Weapons swing in arcs and hit everything in the arc, so you can fight groups. Heavier weapons are slower but hit wider and harder. Keep clicking to chain a combo.

**Combat Roll.** Press {k:keybinds.combatroll.roll} to roll in the direction you are moving. Rolling is the main way to avoid big hits. It has a short cooldown, so do not spam it.

---

**Shields.** Blocking cuts most damage but some attacks break shields. Many mobs carry shields too: hit from the side, or use an axe.

**Ranged.** Bows and crossbows reward Dexterity. Keep your distance and pick targets.

**Weapon families** (you will see all of these):
- Swords: balanced. Daggers: fast and light.
- Maces and hammers: slow, heavy.

---

- Spears and glaives: reach.
- Greatswords and greataxes: huge arcs, two hands.
- Bows and crossbows: ranged.

Check a weapon's tooltip for its damage and speed. Gear is balanced by tier: [[gear/tiers|Gear tiers]].

**Fighting groups.** Fight in a doorway or a corridor. Never fight in the open against many.
""", sort=0)

entry("combat", "scaling", "Mob scaling", "minecraft:zombie_head", """
Mobs in Crownfall have **levels**. Look at a mob to see its level and health. Higher level means more health, damage and armour.

**The quiet days.** For the first **5 in-game days**, every Overworld mob is level 1, however far you go. Kills don't count toward scaling yet either.

**What sets a mob's level after that**
- **Distance from spawn.** Up to one level per 500 blocks in the Overworld. This fades in over the next 10 days, so the far lands get dangerous slowly. You get a red warning when you walk into a much harder area.
- **Time.** +1 level every 5 in-game days after the quiet days.
- **Kills.** Every 133 hostile mobs players kill (server-wide) adds a level.
- **Dimension.** Other realms start at a fixed higher level.

---

Overworld mobs start at level 1 and cap at about 26 (plus a few random levels and the kill bonus).

**Each level adds** roughly +4.5% health and +2.8% damage.

**Dimension starts:** Twilight Forest 20, Nether 32, Aether and Everbright 44, Undergarden, Everdawn and Otherside 56, End 68.

---

**Bosses never level up.** Their strength is fixed by their tier, plus +35% health per extra player.

**Other changes**
- Mobs may carry gear, ride phantoms and rise in power each day.
- Some mobs spawn as **elite champions** with special affixes (like reflecting, paralysing or burning auras), marked over their head.

**Rule of thumb:** if a mob's level is far above yours, leave.
""", sort=1)

entry("combat", "magic", "Magic", "minecraft:enchanted_book", """
Magic comes from **Iron's Spells 'n Spellbooks** and **Ars Nouveau**.

**Iron's Spells.** Find spell scrolls and spellbooks in dungeons and loot. A spellbook holds spells for your bar.
- Cast the selected spell: {k:key.irons_spellbooks.spellbook_cast}
- Open the spell wheel (hold): {k:key.irons_spellbooks.spell_wheel}
- Spells cost mana. Schools include fire, ice, lightning, holy, ender, blood, evocation and nature.

---

**Ars Nouveau** is a separate magic system: glyphs you combine into your own spells, with a mana bar. Its guide book is the Worn Notebook: look it up in JEI.

**High Elves** pick a spell school at birth: arcane, fire or frost: see [[origins/races|Races]].

**Intelligence** and spell power gear raise your spell damage: see [[skills/attributes|Attributes]].

The Magic quest chapter walks you through the first spells.
""", sort=2)

entry("combat", "tips", "Surviving a fight", "minecraft:shield", """
- **Read the wind-up.** Big attacks always telegraph: arms rise, a red marker appears. Roll through or step away.
- **Heal between fights.** Eat to refill. Golden apples and potions are for emergencies.
- **Use the terrain.** Pillars, doors and water break lines of sight.

---

- **Do not tank bosses at your own tier.** Bosses hit for 14-26 damage. Armour only reduces it.
- **Bring a party** for tier 4 and up. Boss health scales with players, so it does not become trivial, but it becomes possible.
- **Watch your gear.** Repair before a boss. Bring spares.
- **Retreat.** Dying costs time and items: see [[survival/death|Death and the vessel]].
""", sort=3)

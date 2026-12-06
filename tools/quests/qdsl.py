"""Compact DSL used by tools/quests/chapters/*.py.

A chapter module defines CHAPTERS = [chapter(...), ...]; each chapter holds quests built
with Q(...). The builder (build_quests.py) turns them into FTB Quests 2001.4.x SNBT.
"""
import hashlib

# ---- task constructors (dicts; ids are added by the builder) ----
def kill(entity, n=1):      return {"type": "kill", "entity": entity, "value": ("L", n)}
def item(item_id, n=1):     return {"type": "item", "item": item_id, "count": ("L", n)}
def dim(d):                 return {"type": "dimension", "dimension": d}
def struct(s):              return {"type": "structure", "structure": s}
def adv(a, crit=""):        return {"type": "advancement", "advancement": a, "criterion": crit}
def stage(s):               return {"type": "gamestage", "stage": s}
def gate(n):                return stage("crownfall:gate_%d" % n)
def check():                return {"type": "checkmark"}
def biome(b):               return {"type": "biome", "biome": b}
def xp(levels):             return {"type": "xp", "value": ("L", levels)}
def stat(name, n):          return {"type": "stat", "stat": name, "value": n}   # e.g. stat("minecraft:play_time", 24000)

# ---- reward constructors ----
# Money is emeralds (marko 2026-12-05: Lightman's Currency removed). Old coin sizes map to emerald amounts.
def emeralds(kind, n):
    return {"copper": ("minecraft:emerald", max(1, (n + 1) // 2)), "silver": ("minecraft:emerald", n),
            "gold": ("minecraft:emerald", 4 * n), "crown": ("minecraft:emerald_block", n)}[kind]
def coins(kind, n):         it, c = emeralds(kind, n); return {"type": "item", "item": it, "count": c}
def xpr(n):                 return {"type": "xp", "xp": n}
def lvl(n):                 return {"type": "xp_levels", "xp_levels": n}
def ritem(item_id, n=1):    return {"type": "item", "item": item_id, "count": n}
def crate(name):            return {"type": "random", "table": name}
def cmd(c):                 return {"type": "command", "command": c, "elevate_perms": True}
def mapr(structure):        return cmd("/execute as {p} at @s run loot give @s loot crownfall:maps/" + structure)   # explorer map to the nearest structure

# ---- text formatting (FTB Quests understands & colour codes in descriptions) ----
# &6 gold headings, &e places, &a tips, &c warnings, &f plain, &7 flavour, &l bold
def H(t):                   return "&6&l" + t
def field(label, val):      return "&6" + label + ": &f" + val
def place(t):               return "&e" + t + "&f"
def tip(t):                 return "&a" + t
def warn(t):                return "&c" + t

def prep(key, boss, level, armor, weapon, bring, trinkets, tips, tasks, rewards, after, icon, optional=False):
    """A 'Prepare for <boss>' quest with a fixed, readable layout."""
    text = [field("Recommended level", level), field("Armor", armor), field("Weapon", weapon),
            field("Bring", bring), field("Trinkets", trinkets)] + [tip("Tip: " + t) for t in tips]
    return Q(key, "Prepare for " + boss, text, tasks, rewards, after=after, icon=icon, optional=optional,
             sub="Gear check before " + boss)

class Q:
    def __init__(self, key, title, text, tasks, rewards, after=None, icon=None,
                 shape=None, optional=False, size=None, repeat=0, hidden=False, sub=None):
        self.key, self.title = key, title
        self.text = [text] if isinstance(text, str) else list(text)
        self.tasks = tasks if isinstance(tasks, list) else [tasks]
        self.rewards = rewards if isinstance(rewards, list) else [rewards]
        self.after = after          # None = previous quest; [] = root; list of keys (or "chapter:key")
        self.icon, self.shape, self.optional = icon, shape, optional
        self.size, self.repeat, self.hidden = size, repeat, hidden
        self.sub = sub
        self.x = self.y = None
        for t in self.tasks:  # every "enter dimension X" quest explains how to get there
            if t.get("type") == "dimension" and t["dimension"] in HOWTO and HOWTO[t["dimension"]] not in self.text:
                self.text.append(HOWTO[t["dimension"]])

def chapter(key, title, icon, quests, subtitle=None):
    return {"key": key, "title": title, "icon": icon, "quests": quests, "subtitle": subtitle or []}

def hid(*parts):
    h = hashlib.sha1("|".join(parts).encode()).hexdigest()[:16].upper()
    # FTB Quests parses ids with Long.parseLong(hex, 16): an id with the top bit set (first digit 8-F) fails to
    # parse and gets a new random id on every load (broken dependencies, lost progress, empty random rewards).
    # So the first digit is kept in 1-7 (non-zero so ids never look short). Ids already in 1-7 are unchanged.
    first = int(h[0], 16) & 0x7
    return "%X" % (first or 1) + h[1:]

# How to reach each dimension (marko 2026-12-06: players didn't know). Recipes: pack/kubejs/server_scripts/crownfall/portal_recipes.js
def _frame(name, ring, core, key):
    return ("&eHow to get there:&f craft " + name + " Portal Frames (8 " + ring + " around 1 " + core + " makes 2). "
            "Place 10 of them around an empty space 2 wide and 3 tall (corners not needed), then right-click the frame with " + key + ". The key is not used up.")
HOWTO = {
    "crownfall:verdant_reach": _frame("Verdant", "Mossy Stone Bricks", "Moss Block", "the Knight's Seal"),
    "crownfall:emberforge_highlands": _frame("Emberforge", "Polished Blackstone Bricks", "Block of Copper", "the Shard of Wood"),
    "crownfall:sunken_kingdom": _frame("Sunken", "Prismarine Bricks", "Sea Lantern", "the Shard of Fire"),
    "crownfall:hollow_necropolis": _frame("Necropolis", "Bone Blocks", "Deepslate Tiles", "the Shard of Water"),
    "crownfall:shattered_sky": _frame("Shattered Sky", "Quartz Bricks", "Block of Gold", "the Shard of Water"),
    "crownfall:throne_realm": _frame("Throne Gate", "End Stone Bricks", "Block of Gold", "the Heart of the End while carrying all five Shards"),
    "twilightforest:twilight_forest": "&eHow to get there:&f dig a 2x2 pool of water, plant flowers or grass on every block around it, then throw a diamond into the water.",
    "minecraft:the_nether": "&eHow to get there:&f build an obsidian frame (4 wide, 5 tall, corners not needed) and light it with flint and steel.",
    "blue_skies:everbright": "&eHow to get there:&f find a Gatekeeper's house in the Overworld: it has a ready portal frame of Turquoise Stone Bricks. Buy a Zeal Lighter from the Gatekeeper and right-click inside the frame (flint and steel won't work).",
    "deeperdarker:otherside": "&eHow to get there:&f kill a Warden (it always drops the Heart of the Deep), then use the Heart on the Reinforced Deepslate frame in the middle of an Ancient City. Clear any sculk off the frame first. The Heart is used up.",
    "undergarden:undergarden": "&eHow to get there:&f build a Nether-style frame (4 wide, 5 tall) of Stone Bricks or Deepslate Bricks and right-click inside it with a Catalyst (check its recipe in JEI).",
    "aether:the_aether": "&eHow to get there:&f build a frame of glowstone blocks (4 wide, 5 tall) and pour a water bucket inside it.",
}
FRAMES = {
    "crownfall:verdant_reach": "crownfall:verdant_portal_frame",
    "crownfall:emberforge_highlands": "crownfall:emberforge_portal_frame",
    "crownfall:sunken_kingdom": "crownfall:sunken_portal_frame",
    "crownfall:hollow_necropolis": "crownfall:necropolis_portal_frame",
    "crownfall:shattered_sky": "crownfall:shattered_sky_portal_frame",
    "crownfall:throne_realm": "crownfall:throne_gate_frame",
}

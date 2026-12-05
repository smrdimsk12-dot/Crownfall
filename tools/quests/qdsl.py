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

def chapter(key, title, icon, quests, subtitle=None):
    return {"key": key, "title": title, "icon": icon, "quests": quests, "subtitle": subtitle or []}

def hid(*parts):
    h = hashlib.sha1("|".join(parts).encode()).hexdigest()[:16].upper()
    # FTB Quests parses ids with Long.parseLong(hex, 16): an id with the top bit set (first digit 8-F) fails to
    # parse and gets a new random id on every load (broken dependencies, lost progress, empty random rewards).
    # So the first digit is kept in 1-7 (non-zero so ids never look short). Ids already in 1-7 are unchanged.
    first = int(h[0], 16) & 0x7
    return "%X" % (first or 1) + h[1:]

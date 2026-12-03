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

# ---- reward constructors ----
COIN = {"copper": "lightmanscurrency:coin_copper", "silver": "lightmanscurrency:coin_iron",
        "gold": "lightmanscurrency:coin_gold", "crown": "lightmanscurrency:coin_emerald"}
def coins(kind, n):         return {"type": "item", "item": COIN[kind], "count": n}
def xpr(n):                 return {"type": "xp", "xp": n}
def lvl(n):                 return {"type": "xp_levels", "xp_levels": n}
def ritem(item_id, n=1):    return {"type": "item", "item": item_id, "count": n}
def crate(name):            return {"type": "random", "table": name}
def cmd(c):                 return {"type": "command", "command": c}

class Q:
    def __init__(self, key, title, text, tasks, rewards, after=None, icon=None,
                 shape=None, optional=False, size=None, repeat=0, hidden=False):
        self.key, self.title = key, title
        self.text = [text] if isinstance(text, str) else list(text)
        self.tasks = tasks if isinstance(tasks, list) else [tasks]
        self.rewards = rewards if isinstance(rewards, list) else [rewards]
        self.after = after          # None = previous quest; [] = root; list of keys (or "chapter:key")
        self.icon, self.shape, self.optional = icon, shape, optional
        self.size, self.repeat, self.hidden = size, repeat, hidden
        self.x = self.y = None

def chapter(key, title, icon, quests, subtitle=None):
    return {"key": key, "title": title, "icon": icon, "quests": quests, "subtitle": subtitle or []}

def hid(*parts):
    h = hashlib.sha1("|".join(parts).encode()).hexdigest()[:16].upper()
    if h[0] == "0":              # keep ids non-zero-leading so they never look like a short id
        h = "A" + h[1:]
    return h

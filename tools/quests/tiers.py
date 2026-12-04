"""Reward pickability: which tier a quest is, and what a reward needs.

Items of tier N need stage crownfall:gate_(N-1) (pack/kubejs/server_scripts/crownfall/gates.js); T0/T1 are never
gated. A bounty crate crate_tN holds items of tier <= N, a boss cache boss_tN (given for beating boss N) tier <= N+1.
Crates/caches above a quest's own tier are lowered to the quest's tier (apply_locks, run by build_quests).
"""
import re, pathlib
from qdsl import gate

ROOT = pathlib.Path(__file__).resolve().parent.parent.parent

def load_item_tiers():
    tiers = {}; cur = None
    for line in (ROOT / "pack/kubejs/server_scripts/crownfall/generated_item_tiers.js").read_text().splitlines():
        m = re.search(r"crownfall:tier/(\d)", line)
        if m: cur = int(m.group(1)); continue
        m = re.match(r"\s*'([a-z0-9_.]+:[^']+)'", line)
        if m and cur: tiers[m.group(1)] = cur
    return tiers

def load_dim_gates():
    t = (ROOT / "pack/kubejs/startup_scripts/crownfall_gates_startup.js").read_text()
    return {m.group(1): int(m.group(2)) for m in re.finditer(r"'([a-z0-9_]+:[a-z0-9_]+)': 'crownfall:gate_(\d)'", t)}

ITEM_TIERS = load_item_tiers()
DIM_GATES = load_dim_gates()
def item_tier(i): return ITEM_TIERS.get(i, 1)

def table_need(name):
    """Quest tier a reward table needs. Boss caches hold items up to tier N+1, but the quest that gives one is the
    kill-boss-N quest, and the kill itself grants gate_N, so quest tier N is enough."""
    return max(int(name.split("_t")[1]), 1)

def reward_need(r):
    if r["type"] == "item": return item_tier(r["item"])
    if r["type"] == "random": return table_need(r["table"])
    return 1

def index(groups):
    return {(ch["key"], q.key): (ch, q) for _, _, _, chs in groups for ch in chs for q in ch["quests"]}

def quest_tier(quests, ck, qk, memo=None):
    memo = {} if memo is None else memo
    if (ck, qk) in memo: return memo[(ck, qk)]
    ch, q = quests[(ck, qk)]
    m = re.fullmatch(r"(?:t|g_t)(\d)", ck)
    if m: r = int(m.group(1))
    else:
        r = 1
        for t in q.tasks:
            if t["type"] == "gamestage": r = max(r, int(t["stage"].rsplit("_", 1)[1]) + 1)
            if t["type"] == "dimension": r = max(r, DIM_GATES.get(t["dimension"], 0) + 1)
        local = [x.key for x in ch["quests"]]
        after = q.after
        if after is None:
            i = local.index(qk); after = [local[i - 1]] if i else []
        for a in after:
            dc, dk = a.split(":", 1) if ":" in a else (ck, a)
            if (dc, dk) in quests: r = max(r, quest_tier(quests, dc, dk, memo))
    memo[(ck, qk)] = r
    return r

def apply_locks(groups):
    """Lower crate/cache rewards above the quest's tier to the quest's own tier. Returns the rewards changed.
    A boss cache stays on a quest that kills a boss (the kill itself grants the gate)."""
    quests = index(groups); changed = []
    for (ck, qk), (ch, q) in quests.items():
        qt = max(quest_tier(quests, ck, qk), 1)
        for r in q.rewards:
            if r["type"] != "random" or reward_need(r) <= qt: continue
            if r["table"].startswith("boss_t") and any(t["type"] == "kill" for t in q.tasks): continue
            old = r["table"]
            r["table"] = "crate_t%d" % qt
            changed.append((ck, qk, old, r["table"]))
    return changed

def violations(groups):
    errs = []
    for t, rows in __import__("build_quests").TABLES.items():
        for it, c in rows:
            if item_tier(it) > max(t, 1): errs.append("reward table crate_t%d: %s is tier %d" % (t, it, item_tier(it)))
            if t >= 1 and item_tier(it) > t + 1: errs.append("reward table boss_t%d: %s is tier %d" % (t, it, item_tier(it)))
    quests = index(groups); memo = {}
    for (ck, qk), (ch, q) in quests.items():
        qt = max(quest_tier(quests, ck, qk, memo), 1)
        for r in q.rewards:
            if reward_need(r) > qt and not (r["type"] == "random" and r["table"].startswith("boss_t") and any(t["type"] == "kill" for t in q.tasks)):
                errs.append("%s:%s reward %s needs tier %d but quest tier is %d" % (ck, qk, r.get("item") or r.get("table"), reward_need(r), qt))
    return errs

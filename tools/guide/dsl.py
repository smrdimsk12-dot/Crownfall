"""Tiny DSL for the Patchouli guide book.

Text markup (inside page strings):
    **bold**              -> $(bold)bold$()
    ==highlight==         -> $(thing)highlight$()   (Patchouli's accent colour)
    [[cat/entry|label]]   -> link to an entry (or [[cat|label]] to a category)
    {k:key.name}          -> the player's actual key for that binding (updates when they rebind)
    "- item" lines        -> bullet lines
    blank line            -> paragraph break;  a line with only "---" is just a paragraph break (the paginator decides pages)
"""
import re

BOOK_ID = "crownfall:guide"
CATS = {}
ENTRIES = {}
_LINKS = []  # (where, target)

BOOK = {
    "name": "The Chronicle of the Realm",
    "landing_text": "Everything you need to survive, grow and win in Crownfall.$(br2)Pick an icon to begin. Click any $(l:crownfall:start/welcome)blue link$(/l) to jump to it.$(br2)$(italic)Tip: the search bar finds any word.$()",
    "subtitle": "Field guide for adventurers",
    "version": 1,
    "model": "patchouli:book_brown",
    "show_progress": False,
    "show_toasts": False,
    "use_resource_pack": True,  # required since Patchouli 1.20 (contents live in assets/)
    "pause_game": False,
    "i18n": False,
    "text_overflow_mode": "resize",
    "creative_tab": "minecraft:tools_and_utilities",
}

CHARS_PER_LINE = 24
LINES_TITLED = 12
LINES_PLAIN = 14
LINES_SPOT = 7


# ------------------------------------------------------------------ markup
def _markup(s):
    s = re.sub(r"\*\*(.+?)\*\*", r"$(bold)\1$()", s, flags=re.S)
    s = re.sub(r"==(.+?)==", r"$(thing)\1$()", s, flags=re.S)

    def link(m):
        target, label = m.group(1), m.group(2)
        _LINKS.append((_current[0], target))
        return "$(l:crownfall:%s)%s$(/l)" % (target, label)

    s = re.sub(r"\[\[([a-z0-9_/]+)\|(.+?)\]\]", link, s)
    s = re.sub(r"\{k:([A-Za-z0-9_.]+)\}", r"$(k:\1)", s)
    s = s.replace("\n\n", "$(br2)").replace("\n", "$(br)")
    return s


_current = [""]


def _visible(s):
    """Text as the player sees it (markup stripped), for length estimates."""
    s = re.sub(r"\[\[[a-z0-9_/]+\|(.+?)\]\]", r"\1", s)
    s = re.sub(r"\{k:[A-Za-z0-9_.]+\}", "KEY", s)
    return s.replace("**", "").replace("==", "")


def _lines(par):
    """Rough line count of one paragraph (may contain single newlines) when wrapped."""
    total = 0
    for raw in par.split("\n"):
        words = _visible(raw).split(" ")
        n, cur = 1, 0
        for w in words:
            L = len(w)
            if cur and cur + 1 + L > CHARS_PER_LINE:
                n += 1
                cur = L
            else:
                cur = cur + (1 if cur else 0) + L
        total += n
    return total


def _paginate(text, first_limit, limit):
    """Splits text into page strings. Paragraphs are packed; one that is too long is split on sentences."""
    text = text.strip("\n")
    chunks = [re.sub(r"\n\s*---\s*\n", "\n\n", text)]
    pages = []
    for chunk in chunks:
        pars = []
        for p in re.split(r"\n\s*\n", chunk.strip()):
            p = p.strip()
            if not p:
                continue
            pars.append(p)
        cur, cur_lines = [], 0
        lim = first_limit if not pages else limit
        for p in pars:
            for piece in _split_long(p, lim):
                pl = _lines(piece)
                add = pl + (1 if cur else 0)
                if cur and cur_lines + add > lim:
                    pages.append("\n\n".join(cur))
                    cur, cur_lines = [], 0
                    lim = limit
                    add = pl
                cur.append(piece)
                cur_lines += add
        if cur:
            pages.append("\n\n".join(cur))
    return pages


def _split_long(p, lim):
    if _lines(p) <= lim:
        return [p]
    # split on line boundaries first (bullet lists), then sentences
    parts = p.split("\n")
    out, cur = [], []
    for part in parts:
        trial = "\n".join(cur + [part])
        if cur and _lines(trial) > lim:
            out.append("\n".join(cur))
            cur = [part]
        else:
            cur.append(part)
    if cur:
        out.append("\n".join(cur))
    return out


# ------------------------------------------------------------------ builders
def category(cid, name, icon, desc, sort):
    CATS[cid] = {"id": cid, "json": {"name": name, "description": _markup_plain(desc), "icon": icon, "sortnum": sort}}


def _markup_plain(s):
    return s


def entry(cat, eid, name, icon, text, sort=0, spotlight=None, extra_pages=None):
    """Adds an entry. text is paginated into text pages (first one titled with the entry name).
    spotlight: optional (item, title, text) shown as the first page. extra_pages: raw page dicts appended."""
    key = cat + "/" + eid
    assert key not in ENTRIES, "duplicate entry " + key
    assert cat in CATS, "unknown category " + cat
    _current[0] = key
    pages = []
    texts = _paginate(text, LINES_TITLED, LINES_PLAIN)
    if spotlight:
        item, title, stext = spotlight
        pages.append({"type": "patchouli:spotlight", "item": item, "title": title, "text": _markup(stext)})
    for i, t in enumerate(texts):
        page = {"type": "patchouli:text", "text": _markup(t)}
        if i == 0 and not spotlight:
            page["title"] = name
        pages.append(page)
    for p in extra_pages or []:
        pages.append(p)
    ENTRIES[key] = {"id": eid, "cat": cat, "json": {"name": name, "category": "crownfall:" + cat, "icon": icon, "pages": pages, "sortnum": sort},
                    "src_pages": texts, "spot": spotlight}


def lint():
    problems = []
    for key, e in ENTRIES.items():
        for i, t in enumerate(e["src_pages"]):
            lim = LINES_TITLED if (i == 0 and not e["spot"]) else LINES_PLAIN
            if _lines(t) > lim + 2:
                problems.append("%s page %d is %d lines (limit %d): %s..." % (key, i + 1, _lines(t), lim, t[:40].replace("\n", " ")))
        if e["spot"]:
            _, title, st = e["spot"]
            if _lines(st) > LINES_SPOT:
                problems.append("%s spotlight text too long (%d lines)" % (key, _lines(st)))
    for where, target in _LINKS:
        if "/" in target:
            if target not in ENTRIES:
                problems.append("%s links to missing entry %s" % (where, target))
        elif target not in CATS:
            problems.append("%s links to missing category %s" % (where, target))
    for key, e in ENTRIES.items():
        if not e["json"]["icon"] or ":" not in e["json"]["icon"]:
            problems.append("%s has a bad icon" % key)
    return problems

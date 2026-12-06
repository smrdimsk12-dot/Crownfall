#!/usr/bin/env python3
"""Builds the in-game guide book "The Chronicle of the Realm" (Patchouli, book id crownfall:guide).

    python3 tools/guide/build_guide.py          # rewrites the generated files
    python3 tools/guide/build_guide.py --check  # only lints (page length, links, icons); exit 1 on problems

Content lives in tools/guide/content/*.py. Each file defines CATEGORIES-like data through the helpers in dsl.py.
Output (inside the custom mod so Patchouli finds book.json in the mod container):
    custom-mod/src/main/resources/data/crownfall/patchouli_books/guide/book.json
    custom-mod/src/main/resources/assets/crownfall/patchouli_books/guide/en_us/{categories,entries}/...
Never edit the generated JSON by hand.
"""
import json
import os
import shutil
import sys

HERE = os.path.dirname(os.path.abspath(__file__))
sys.path.insert(0, HERE)
sys.path.insert(0, os.path.join(HERE, "content"))

import dsl  # noqa: E402

ROOT = os.path.abspath(os.path.join(HERE, "..", ".."))
RES = os.path.join(ROOT, "custom-mod", "src", "main", "resources")
BOOK_DATA = os.path.join(RES, "data", "crownfall", "patchouli_books", "guide")
BOOK_ASSETS = os.path.join(RES, "assets", "crownfall", "patchouli_books", "guide", "en_us")

MODULES = ["c_start", "c_origins", "c_skills", "c_story", "c_bosses", "c_dimensions", "c_combat", "c_gear", "c_survival", "c_admin"]


def main():
    check_only = "--check" in sys.argv
    for m in MODULES:
        __import__(m)
    problems = dsl.lint()
    for p in problems:
        print("LINT:", p)
    if problems:
        print(len(problems), "problem(s)")
        sys.exit(1)
    if check_only:
        print("ok:", len(dsl.CATS), "categories,", len(dsl.ENTRIES), "entries")
        return
    for d in (os.path.join(BOOK_ASSETS, "categories"), os.path.join(BOOK_ASSETS, "entries")):
        shutil.rmtree(d, ignore_errors=True)
    os.makedirs(BOOK_DATA, exist_ok=True)
    with open(os.path.join(BOOK_DATA, "book.json"), "w", encoding="utf-8") as f:
        json.dump(dsl.BOOK, f, indent=2, ensure_ascii=False)
        f.write("\n")
    for c in dsl.CATS.values():
        write(os.path.join(BOOK_ASSETS, "categories", c["id"] + ".json"), c["json"])
    for e in dsl.ENTRIES.values():
        write(os.path.join(BOOK_ASSETS, "entries", e["cat"], e["id"] + ".json"), e["json"])
    print("wrote", len(dsl.CATS), "categories,", len(dsl.ENTRIES), "entries,", sum(len(e["json"]["pages"]) for e in dsl.ENTRIES.values()), "pages")


def write(path, obj):
    os.makedirs(os.path.dirname(path), exist_ok=True)
    with open(path, "w", encoding="utf-8") as f:
        json.dump(obj, f, indent=2, ensure_ascii=False)
        f.write("\n")


if __name__ == "__main__":
    main()

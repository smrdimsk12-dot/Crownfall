#!/usr/bin/env python3
"""PLACEHOLDER 16x16 weapon icons so the weapons are testable before the designer's art lands.

These are plain line drawings in the Squire's Steel ramps, not art. Overwrite each file with the
designer's PNG of the same name (docs/art/specs/squires-steel-weapons.md §4); nothing else changes.
"""
import os
from PIL import Image

OUT = os.path.join(os.path.dirname(__file__), "..", "src", "main", "resources", "assets", "crownfall", "textures", "item")
STEEL_DARK, STEEL, STEEL_HI = (74, 77, 82, 255), (138, 141, 145, 255), (190, 193, 196, 255)
LEATHER, LEATHER_DARK, BRASS, LINEN = (122, 82, 50, 255), (84, 55, 33, 255), (181, 140, 62, 255), (226, 216, 190, 255)


def diag(img, x0, y0, x1, y1, col, width=1):
    n = max(abs(x1 - x0), abs(y1 - y0))
    for i in range(n + 1):
        x = round(x0 + (x1 - x0) * i / n)
        y = round(y0 + (y1 - y0) * i / n)
        for w in range(width):
            if 0 <= x + w < 16 and 0 <= y < 16:
                img.putpixel((x + w, y), col)


def blade(name, pommel, guard, tip, grip_len, guard_w):
    img = Image.new("RGBA", (16, 16), (0, 0, 0, 0))
    px, py = pommel
    gx, gy = guard
    diag(img, gx, gy, tip[0], tip[1], STEEL, 2)
    diag(img, gx + 1, gy - 1, tip[0], tip[1], STEEL_HI)
    for i in range(-(guard_w // 2), guard_w // 2 + 1):
        if 0 <= gx + i < 16 and 0 <= gy + i < 16:
            img.putpixel((gx + i, gy + i), STEEL_DARK)
    diag(img, px, py, gx - 1, gy + 1, LEATHER)
    img.putpixel((gx - 1, gy + 1), BRASS)
    img.putpixel((px, py), STEEL_DARK)
    img.save(os.path.join(OUT, name + ".png"))


def mace():
    img = Image.new("RGBA", (16, 16), (0, 0, 0, 0))
    diag(img, 2, 13, 8, 7, LEATHER)
    img.putpixel((8, 7), BRASS)
    for x in range(9, 14):
        for y in range(2, 7):
            img.putpixel((x, y), STEEL)
    for x, y in ((11, 1), (14, 4), (11, 7), (8, 4)):
        img.putpixel((x, y), STEEL_HI)
    img.save(os.path.join(OUT, "squires_steel_mace.png"))


def spear():
    img = Image.new("RGBA", (16, 16), (0, 0, 0, 0))
    diag(img, 0, 15, 11, 4, LEATHER)
    img.putpixel((11, 4), BRASS)
    diag(img, 12, 3, 15, 0, STEEL, 2)
    img.save(os.path.join(OUT, "squires_steel_spear.png"))


def bow(suffix, pull):
    img = Image.new("RGBA", (16, 16), (0, 0, 0, 0))
    for (x, y) in ((3, 2), (4, 2), (5, 3), (6, 4), (7, 5), (8, 6), (9, 7), (10, 8), (11, 9), (12, 10), (12, 11), (13, 12)):
        img.putpixel((x, y), LEATHER)
    img.putpixel((3, 2), BRASS)
    img.putpixel((13, 12), BRASS)
    img.putpixel((8, 6), LEATHER_DARK)
    diag(img, 4, 3 + pull, 12, 11 - pull, LINEN) if pull == 0 else None
    if pull:
        mid = (8 - pull, 7 + pull)
        diag(img, 3, 2, mid[0], mid[1], LINEN)
        diag(img, mid[0], mid[1], 13, 12, LINEN)
        diag(img, mid[0], mid[1], min(15, mid[0] + 6), max(0, mid[1] - 6), (160, 120, 80, 255))
        img.putpixel((min(15, mid[0] + 6), max(0, mid[1] - 6)), STEEL)
    img.save(os.path.join(OUT, "squires_steel_shortbow" + suffix + ".png"))


if __name__ == "__main__":
    os.makedirs(OUT, exist_ok=True)
    blade("squires_steel_longsword", (1, 14), (4, 11), (14, 1), 3, 5)
    blade("squires_steel_arming_sword", (2, 13), (4, 11), (13, 2), 2, 4)
    blade("squires_steel_dagger", (5, 10), (7, 8), (11, 4), 2, 3)
    mace()
    spear()
    bow("", 0)
    bow("_pulling_0", 1)
    bow("_pulling_1", 2)
    bow("_pulling_2", 3)
    print("placeholder icons written to", os.path.relpath(OUT))

#!/usr/bin/env python3
"""Writes the placeholder structure templates (.nbt) the mod ships until the builders deliver theirs.

  python3 tools/make_placeholder_structures.py

- data/crownfall/structures/bandit_fort/lords_hall_placeholder.nbt
    31 x 12 x 31 hall: flat floor, walls, 4 pillars (to crash the Lord's charge into),
    a door in the south wall, wall torches, open roof. Follows the hall rules in
    docs/art/specs/bandit-fort.md (flat floor, 4 pillars, height 10+) but is NOT the real build.
- data/crownfall/structures/ruined_cathedral/crossing_placeholder.nbt
    35 x 16 x 35 crossing (the Fallen Paladin's arena, docs/art/specs/ruined-cathedral.md):
    white stone floor with cracks and dark "curse" patches thickest near the altar, walls with
    blue and yellow glass, an altar at the north end, a 3-wide door in the south wall, open dome.
    NOT the real build.
- data/crownfall/structures/gametest_platform.nbt
    24 x 6 x 24 stone floor with air above, used by the GameTests.

Vanilla blocks only. DataVersion 3465 = Minecraft 1.20.1.
"""
import gzip
import os
import struct

ROOT = os.path.join(os.path.dirname(__file__), "..", "src", "main", "resources", "data", "crownfall", "structures")


# ---- minimal NBT writer -------------------------------------------------
def _name(n):
    b = n.encode("utf-8")
    return struct.pack(">H", len(b)) + b


class Int(int): pass
class String(str): pass
class IntList(list): pass


def _payload(v):
    if isinstance(v, dict):
        out = b""
        for k, x in v.items():
            out += bytes([_tag(x)]) + _name(k) + _payload(x)
        return out + b"\x00"
    if isinstance(v, IntList):
        return bytes([3]) + struct.pack(">i", len(v)) + b"".join(struct.pack(">i", i) for i in v)
    if isinstance(v, list):
        t = _tag(v[0]) if v else 0
        return bytes([t]) + struct.pack(">i", len(v)) + b"".join(_payload(x) for x in v)
    if isinstance(v, str):
        return _name(v)
    if isinstance(v, int):
        return struct.pack(">i", v)
    raise TypeError(v)


def _tag(v):
    if isinstance(v, dict): return 10
    if isinstance(v, list): return 9
    if isinstance(v, str): return 8
    if isinstance(v, int): return 3
    raise TypeError(v)


def write_template(path, size, blocks):
    """blocks: dict (x,y,z) -> (name, {props})"""
    palette, index, entries = [], {}, []
    for pos in sorted(blocks, key=lambda p: (p[1], p[2], p[0])):
        key = (blocks[pos][0], tuple(sorted(blocks[pos][1].items())))
        if key not in index:
            index[key] = len(palette)
            st = {"Name": key[0]}
            if key[1]:
                st["Properties"] = {k: v for k, v in key[1]}
            palette.append(st)
        entries.append({"pos": IntList(pos), "state": index[key]})
    root = {"DataVersion": 3465, "size": IntList(size), "palette": palette, "blocks": entries, "entities": []}
    data = bytes([10]) + _name("") + _payload(root)
    os.makedirs(os.path.dirname(path), exist_ok=True)
    with gzip.GzipFile(path, "wb", mtime=0) as f:
        f.write(data)
    print(f"wrote {os.path.relpath(path)}: {size}, {len(entries)} blocks, {len(palette)} states")


def stone_mix(x, y, z):
    h = (x * 73856093 ^ y * 19349663 ^ z * 83492791) % 100
    if h < 60: return "minecraft:stone_bricks"
    if h < 85: return "minecraft:cracked_stone_bricks"
    return "minecraft:mossy_stone_bricks"


def lords_hall():
    W, H, D = 31, 12, 31
    b = {}
    for x in range(W):
        for z in range(D):
            edge = x in (0, W - 1) or z in (0, D - 1)
            b[(x, 0, z)] = (stone_mix(x, 0, z) if edge else "minecraft:polished_andesite", {})
            for y in range(1, H):
                b[(x, y, z)] = ("minecraft:air", {})
            if edge:
                for y in range(1, 10):
                    b[(x, y, z)] = (stone_mix(x, y, z), {})
                b[(x, 10, z)] = ("minecraft:stone_brick_wall", {}) if (x + z) % 2 == 0 else ("minecraft:air", {})
    # south door, 3 wide, 4 high
    for x in (14, 15, 16):
        for y in range(1, 5):
            b[(x, y, D - 1)] = ("minecraft:air", {})
        b[(x, 10, D - 1)] = ("minecraft:air", {})
    # four 2x2 pillars
    for px in (7, 22):
        for pz in (7, 21):
            for dx in (0, 1):
                for dz in (0, 1):
                    for y in range(1, 10):
                        name = "minecraft:chiseled_stone_bricks" if y in (1, 9) else stone_mix(px + dx, y, pz + dz)
                        b[(px + dx, y, pz + dz)] = (name, {})
    # wall torches every 5 blocks at y 4
    for i in range(3, W - 3, 5):
        b[(i, 4, 1)] = ("minecraft:wall_torch", {"facing": "south"})
        if i not in (13, 14, 15, 16, 17):
            b[(i, 4, D - 2)] = ("minecraft:wall_torch", {"facing": "north"})
        b[(1, 4, i)] = ("minecraft:wall_torch", {"facing": "east"})
        b[(W - 2, 4, i)] = ("minecraft:wall_torch", {"facing": "west"})
    # torches on pillar faces
    for px in (7, 22):
        for pz in (7, 21):
            b[(px, 4, pz - 1)] = ("minecraft:wall_torch", {"facing": "north"})
            b[(px + 1, 4, pz + 2)] = ("minecraft:wall_torch", {"facing": "south"})
    # the Lord's seat at the north wall and a red carpet to it (story placeholder)
    b[(15, 1, 2)] = ("minecraft:spruce_stairs", {"facing": "north", "half": "bottom", "shape": "straight", "waterlogged": "false"})
    for z in range(3, D - 1):
        b[(15, 1, z)] = ("minecraft:red_carpet", {})
    write_template(os.path.join(ROOT, "bandit_fort", "lords_hall_placeholder.nbt"), [W, H, D], b)


def cathedral_crossing():
    W, H, D = 35, 16, 35
    b = {}
    ax, az = 17, 3  # altar
    for x in range(W):
        for z in range(D):
            edge = x in (0, W - 1) or z in (0, D - 1)
            h = (x * 73856093 ^ z * 83492791) % 100
            near = ((x - ax) ** 2 + (z - az) ** 2) ** 0.5
            curse = h < max(0, 45 - near * 2.2)  # curse stains, worst near the altar
            if edge:
                floor = "minecraft:stone_bricks"
            elif curse:
                floor = "minecraft:deepslate_tiles" if h % 2 else "minecraft:cracked_deepslate_tiles"
            else:
                floor = "minecraft:smooth_quartz" if (x + z) % 2 else ("minecraft:calcite" if h < 70 else "minecraft:cracked_stone_bricks")
            b[(x, 0, z)] = (floor, {})
            for y in range(1, H):
                b[(x, y, z)] = ("minecraft:air", {})
            if edge:
                for y in range(1, 13):
                    window = 4 <= y <= 9 and ((x % 6 == 3) if z in (0, D - 1) else (z % 6 == 3))
                    if window:
                        glass = "minecraft:blue_stained_glass" if y % 2 else "minecraft:yellow_stained_glass"
                        b[(x, y, z)] = (glass, {})
                    else:
                        b[(x, y, z)] = ("minecraft:quartz_bricks" if (x * 7 + y * 3 + z) % 9 else "minecraft:stone_bricks", {})
                b[(x, 13, z)] = ("minecraft:quartz_slab", {"type": "bottom", "waterlogged": "false"})
    # south door, 3 wide, 5 high
    for x in (16, 17, 18):
        for y in range(1, 6):
            b[(x, y, D - 1)] = ("minecraft:air", {})
    # the altar: a raised step, the altar block and candles
    for x in range(13, 22):
        for z in range(1, 5):
            b[(x, 1, z)] = ("minecraft:smooth_quartz_slab", {"type": "bottom", "waterlogged": "false"})
    for x in range(15, 20):
        b[(x, 2, 2)] = ("minecraft:chiseled_quartz_block", {})
    for x in (15, 19):
        b[(x, 3, 2)] = ("minecraft:candle", {"candles": "3", "lit": "true", "waterlogged": "false"})
    b[(17, 3, 2)] = ("minecraft:lantern", {"hanging": "false", "waterlogged": "false"})
    # light: lanterns on the walls every 6 blocks (the dome is open, but nights are dark)
    for i in range(3, W - 3, 6):
        b[(i, 3, 1)] = ("minecraft:lantern", {"hanging": "false", "waterlogged": "false"})
        b[(1, 3, i)] = ("minecraft:lantern", {"hanging": "false", "waterlogged": "false"})
        b[(W - 2, 3, i)] = ("minecraft:lantern", {"hanging": "false", "waterlogged": "false"})
        if i not in (15, 21):
            b[(i, 3, D - 2)] = ("minecraft:lantern", {"hanging": "false", "waterlogged": "false"})
    # a blue runner from the door to the altar
    for z in range(5, D - 1):
        b[(17, 1, z)] = ("minecraft:blue_carpet", {})
    write_template(os.path.join(ROOT, "ruined_cathedral", "crossing_placeholder.nbt"), [W, H, D], b)


def gametest_platform():
    W, H, D = 24, 6, 24
    b = {}
    for x in range(W):
        for z in range(D):
            b[(x, 0, z)] = ("minecraft:stone", {})
            for y in range(1, H):
                b[(x, y, z)] = ("minecraft:air", {})
    write_template(os.path.join(ROOT, "gametest_platform.nbt"), [W, H, D], b)


if __name__ == "__main__":
    lords_hall()
    cathedral_crossing()
    gametest_platform()

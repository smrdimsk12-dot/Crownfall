#!/usr/bin/env python3
"""Rewrites the builders' .nbt structures (tools/builds_src/<build>/*.nbt) into worldgen-ready pieces.

  pip install nbtlib
  python3 tools/convert_builds.py            # from custom-mod/

- Magenta glazed terracotta connection markers become jigsaw blocks per the piece graph in builds_config.py
  (facing in the file points INTO the piece, so the jigsaw faces the opposite way, out of the piece).
  Open ends (road side, hole in the hill, single-piece shrines) become plain floor blocks.
- Data-mode structure blocks (spawn:*, arena:*, reward_chest, host_gate:N, ...) are kept as they are: the
  runtime handler (com.crownfall.structure.MarkerPoolElement) reads them when the piece is placed.
- throne_realm/eclipse_throne: the west/east host-gate holes are closed with purple stained glass panes.
- ruined_cathedral/nave: the bottom foundation layer is cut so the crypt hangs directly under it
  (vertical jigsaw pair).
- Writes goblin_warrens/plug.nbt (a 5x6x1 dirt plug that closes unused tunnel doorways).
Output: src/main/resources/data/crownfall/structures/<build>/<piece>.nbt  (originals stay in builds_src/)
"""
import collections
import os
import sys

import nbtlib
from nbtlib import Compound, Int, List, String

sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
from builds_config import BUILDS, OATH_SHRINES  # noqa: E402

HERE = os.path.dirname(os.path.abspath(__file__))
SRC = os.path.join(HERE, "builds_src")
OUT = os.path.join(HERE, "..", "src", "main", "resources", "data", "crownfall", "structures")
MAGENTA = "minecraft:magenta_glazed_terracotta"
OPP = {"north": "south", "south": "north", "east": "west", "west": "east"}
VEC = {"north": (0, 0, -1), "south": (0, 0, 1), "east": (1, 0, 0), "west": (-1, 0, 0)}
SKIP_FLOOR = {"minecraft:air", "minecraft:structure_void", MAGENTA, "minecraft:structure_block",
              "minecraft:cave_air", "minecraft:void_air", "minecraft:jigsaw"}


class Piece:
    def __init__(self, path):
        self.nbt = nbtlib.load(path)
        self.pal = self.nbt["palette"]
        self.names = [str(p["Name"]) for p in self.pal]
        self.state_cache = {}

    def state_idx(self, name, props=None):
        key = (name, tuple(sorted((props or {}).items())))
        if key in self.state_cache:
            return self.state_cache[key]
        for i, p in enumerate(self.pal):
            if str(p["Name"]) == name and {k: str(v) for k, v in dict(p.get("Properties", {})).items()} == (props or {}):
                self.state_cache[key] = i
                return i
        entry = Compound({"Name": String(name)})
        if props:
            entry["Properties"] = Compound({k: String(v) for k, v in props.items()})
        self.pal.append(entry)
        self.names.append(name)
        self.state_cache[key] = len(self.pal) - 1
        return len(self.pal) - 1

    def state_string(self, idx):
        name = self.names[idx]
        props = self.pal[idx].get("Properties")
        if props:
            return name + "[" + ",".join(f"{k}={v}" for k, v in sorted(props.items())) + "]"
        return name


def jigsaw_block(piece, pos, orientation, name, target, pool, final_state):
    return Compound({
        "pos": List[Int]([Int(v) for v in pos]),
        "state": Int(piece.state_idx("minecraft:jigsaw", {"orientation": orientation})),
        "nbt": Compound({"id": String("minecraft:jigsaw"), "name": String(name), "target": String(target),
                         "pool": String(pool), "final_state": String(final_state), "joint": String("aligned")}),
    })


def floor_state(piece, grid, pos):
    """The block that was around the marker (majority of the 4 horizontal neighbours), else the one below."""
    x, y, z = pos
    cnt = collections.Counter()
    for dx, dz in ((1, 0), (-1, 0), (0, 1), (0, -1)):
        s = grid.get((x + dx, y, z + dz))
        if s is not None and piece.names[s] not in SKIP_FLOOR:
            cnt[s] += 1
    if cnt:
        return cnt.most_common(1)[0][0]
    s = grid.get((x, y - 1, z))
    if s is not None and piece.names[s] not in SKIP_FLOOR:
        return s
    return None


def find_socket(sockets, out, pos):
    for sel, name, target, pool in sockets:
        if isinstance(sel, tuple) and sel[0] == out and tuple(sel[1]) == tuple(pos):
            return (name, target, pool)
    cands = [(name, target, pool) for sel, name, target, pool in sockets if sel == out]
    if len(cands) >= 1:
        return cands[0]
    return None


def convert_piece(build, cfg, name, src_path, dst_path, warnings):
    piece = Piece(src_path)
    sockets = cfg.get("sockets", {}).get(name, [])
    size = [int(v) for v in piece.nbt["size"]]
    grid = {tuple(int(v) for v in b["pos"]): int(b["state"]) for b in piece.nbt["blocks"]}
    blocks = list(piece.nbt["blocks"])
    markers = []
    for b in blocks:
        if piece.names[int(b["state"])] == MAGENTA:
            pos = tuple(int(v) for v in b["pos"])
            facing = str(piece.pal[int(b["state"])]["Properties"]["facing"])
            markers.append((pos, facing))
    marker_pos = {m[0] for m in markers}
    new_blocks = [b for b in blocks if tuple(int(v) for v in b["pos"]) not in marker_pos]
    vertical = {("ruined_cathedral", "nave"): "down", ("ruined_cathedral", "crypt"): "up"}.get((build, name))
    shift_y = 0
    if (build, name) == ("ruined_cathedral", "nave"):
        shift_y = 1  # drop the bottom foundation layer: the crypt's top layer takes its place
    for pos, facing in markers:
        x, y, z = pos
        out = OPP[facing]
        sock = None
        is_vert = bool(vertical) and ((vertical == "down" and y == 0) or vertical == "up")
        if is_vert:
            sock = find_socket(sockets, vertical, pos)
            orient = f"{vertical}_north"
        else:
            sock = find_socket(sockets, out, pos)
            orient = f"{out}_up"
            ox, oy, oz = (x + VEC[out][0], y, z + VEC[out][2])
            if not (ox < 0 or oz < 0 or ox >= size[0] or oz >= size[2]) and sock and sock[0]:
                warnings.append(f"{build}/{name}: marker {pos} facing {facing} is not on the piece boundary (jigsaw out of piece is inside)")
        fs = floor_state(piece, grid, pos)
        if sock is None or sock[0] is None:
            if sock is None and build in BUILDS and not any(sel == "centre" for sel, *_ in sockets):
                warnings.append(f"{build}/{name}: marker {pos} facing {facing} has no socket in builds_config (made a floor block)")
            if fs is not None:
                new_blocks.append(Compound({"pos": List[Int]([Int(v) for v in pos]), "state": Int(fs)}))
            continue
        sname, target, pool = sock
        ns = f"crownfall:{build}/"
        pool_id = "minecraft:empty" if pool == "empty" else f"crownfall:{build}/{pool}"
        if is_vert:
            final = "minecraft:air"
            jpos = (x, y + 1, z) if vertical == "down" else pos
        else:
            final = piece.state_string(fs) if fs is not None else "minecraft:air"
            jpos = pos
        new_blocks.append(jigsaw_block(piece, jpos, orient, ns + sname, ns + target, pool_id, final))
    if (build, name) == ("throne_realm", "eclipse_throne"):
        close_host_gates(piece, new_blocks)
    if shift_y:
        kept = []
        for b in new_blocks:
            p = [int(v) for v in b["pos"]]
            if p[1] < shift_y:
                continue
            b["pos"] = List[Int]([Int(p[0]), Int(p[1] - shift_y), Int(p[2])])
            kept.append(b)
        new_blocks = kept
        piece.nbt["size"] = List[Int]([Int(size[0]), Int(size[1] - shift_y), Int(size[2])])
    new_blocks.sort(key=lambda b: (int(b["pos"][1]), int(b["pos"][2]), int(b["pos"][0])))
    piece.nbt["blocks"] = List[Compound](new_blocks)
    os.makedirs(os.path.dirname(dst_path), exist_ok=True)
    piece.nbt.save(dst_path, gzipped=True)
    return len(markers)


def close_host_gates(piece, blocks):
    """The west (host_gate:2, x=3) and east (host_gate:5, x=43) archways are open 5-wide holes into the void;
    fill them with purple stained glass panes like the other four host gates."""
    pane_idx = piece.state_idx("minecraft:purple_stained_glass_pane",
                               {"east": "false", "north": "true", "south": "true", "waterlogged": "false", "west": "false"})
    occupied = {tuple(int(v) for v in b["pos"]) for b in blocks}
    grid = {tuple(int(v) for v in b["pos"]): piece.names[int(b["state"])] for b in blocks}
    added = 0
    for x in (1, 45):
        for z in range(21, 26):
            for y in range(3, 9):
                p = (x, y, z)
                if grid.get(p, "minecraft:air") in ("minecraft:air", "minecraft:structure_void") or p not in occupied:
                    blocks[:] = [b for b in blocks if tuple(int(v) for v in b["pos"]) != p]
                    blocks.append(Compound({"pos": List[Int]([Int(v) for v in p]), "state": Int(pane_idx)}))
                    added += 1
    print(f"  eclipse_throne: closed the west/east host gates with {added} purple glass panes")


def make_plug():
    nbt = nbtlib.File({"size": List[Int]([Int(5), Int(6), Int(1)]), "DataVersion": Int(3465)}, gzipped=True)
    pal = List[Compound]([
        Compound({"Name": String("minecraft:coarse_dirt")}),
        Compound({"Name": String("minecraft:jigsaw"), "Properties": Compound({"orientation": String("south_up")})}),
    ])
    blocks = []
    for y in range(6):
        for x in range(5):
            if (x, y) == (2, 1):
                blocks.append(Compound({"pos": List[Int]([Int(x), Int(y), Int(0)]), "state": Int(1), "nbt": Compound({
                    "id": String("minecraft:jigsaw"), "name": String("crownfall:goblin_warrens/door"),
                    "target": String("crownfall:goblin_warrens/door"), "pool": String("minecraft:empty"),
                    "final_state": String("minecraft:coarse_dirt"), "joint": String("aligned")})}))
            else:
                blocks.append(Compound({"pos": List[Int]([Int(x), Int(y), Int(0)]), "state": Int(0)}))
    nbt["palette"] = pal
    nbt["blocks"] = List[Compound](blocks)
    nbt["entities"] = List[Compound]([])
    dst = os.path.join(OUT, "goblin_warrens", "plug.nbt")
    os.makedirs(os.path.dirname(dst), exist_ok=True)
    nbt.save(dst, gzipped=True)


def main():
    warnings = []
    total = 0
    for build in sorted(os.listdir(SRC)):
        d = os.path.join(SRC, build)
        if not os.path.isdir(d):
            continue
        cfg = BUILDS.get(build)
        if cfg is None:
            # oath_shrine and any build without a graph: single pieces, markers become floor blocks
            cfg = {"sockets": {}}
        for f in sorted(os.listdir(d)):
            if not f.endswith(".nbt"):
                continue
            name = f[:-4]
            n = convert_piece(build, cfg, name, os.path.join(d, f), os.path.join(OUT, build, f), warnings)
            total += 1
            print(f"{build}/{name}: {n} connection markers")
    make_plug()
    print(f"{total} pieces converted")
    for w in warnings:
        print("WARNING:", w)


if __name__ == "__main__":
    main()

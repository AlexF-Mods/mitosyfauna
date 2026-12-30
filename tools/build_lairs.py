#!/usr/bin/env python3
"""Genera la cueva del Mohán y la casa abandonada: estructuras (.nbt) y sus datos de worldgen y botín.

Uso: python3 tools/build_lairs.py

Solo usa la biblioteca estándar y bloques de Minecraft. El frente de cada lugar mira al norte (z = 0). Una celda sin
escribir deja el terreno como estaba.
"""
import gzip
import hashlib
import io
import json
import struct
from pathlib import Path

DATA = Path(__file__).resolve().parent.parent / "src/main/resources/data/mitosyfauna"
MOD = "mitosyfauna:"
DATA_VERSION = 5023  # Minecraft 26.3
SIDES = {"north": (0, -1), "south": (0, 1), "west": (-1, 0), "east": (1, 0)}
AIR = "minecraft:air"


# --- NBT -------------------------------------------------------------------------------------------------------------

class Double(float):
    pass


def _tag(value):
    if isinstance(value, bool):
        return 1
    if isinstance(value, int):
        return 3
    if isinstance(value, Double):
        return 6
    if isinstance(value, str):
        return 8
    if isinstance(value, list):
        return 9
    if isinstance(value, dict):
        return 10
    raise TypeError(type(value))


def _text(value):
    raw = value.encode()
    return struct.pack(">H", len(raw)) + raw


def _payload(value, out):
    tag = _tag(value)
    if tag == 1:
        out.write(struct.pack(">b", value))
    elif tag == 3:
        out.write(struct.pack(">i", value))
    elif tag == 6:
        out.write(struct.pack(">d", value))
    elif tag == 8:
        out.write(_text(value))
    elif tag == 9:
        out.write(struct.pack(">bi", _tag(value[0]) if value else 0, len(value)))
        for item in value:
            _payload(item, out)
    else:
        for key, item in value.items():
            out.write(struct.pack(">b", _tag(item)) + _text(key))
            _payload(item, out)
        out.write(b"\0")


def write_nbt(path, root):
    out = io.BytesIO()
    out.write(b"\x0a" + _text(""))
    _payload(root, out)
    path.parent.mkdir(parents=True, exist_ok=True)
    # mtime=0: el mismo script produce siempre los mismos bytes
    path.write_bytes(gzip.compress(out.getvalue(), 9, mtime=0))


# --- Plano -----------------------------------------------------------------------------------------------------------

def chance(*key):
    """Azar fijo entre 0 y 1: el mismo script produce siempre los mismos bytes."""
    return int.from_bytes(hashlib.md5(repr(key).encode()).digest()[:4], "big") / 0xFFFFFFFF


def pick(options, *key):
    """Elige según pesos: [(peso, bloque), ...]."""
    left = chance(*key) * sum(weight for weight, _ in options)
    for weight, block in options:
        left -= weight
        if left <= 0:
            return block
    return options[-1][1]


def bumps(x, y, z, seed):
    """Relieve suave entre -1 y 1, interpolando azar en una malla de 3 bloques."""
    total = 0.0
    for dx in (0, 1):
        for dy in (0, 1):
            for dz in (0, 1):
                cx, cy, cz = x // 3 + dx, y // 3 + dy, z // 3 + dz
                weight = (1 - abs(x / 3 - cx)) * (1 - abs(y / 3 - cy)) * (1 - abs(z / 3 - cz))
                total += weight * chance(seed, cx, cy, cz)
    return total * 2 - 1


class Piece:
    def __init__(self, name, size):
        self.name, self.size, self.cells = name, size, {}

    def set(self, x, y, z, block, nbt=None, **props):
        if not all(0 <= v < limit for v, limit in zip((x, y, z), self.size)):
            raise ValueError(f"{self.name}: {(x, y, z)} fuera de {self.size}")
        block = block if ":" in block else "minecraft:" + block
        self.cells[x, y, z] = (block, {k: str(v).lower() for k, v in props.items()}, nbt)

    def block(self, x, y, z):
        return self.cells.get((x, y, z), ("", {}, None))[0]

    def fill(self, xs, ys, zs, block, **props):
        for y in range(ys[0], ys[1] + 1):
            for z in range(zs[0], zs[1] + 1):
                for x in range(xs[0], xs[1] + 1):
                    self.set(x, y, z, block, **props)

    def container(self, kind, x, y, z, loot, **props):
        self.set(x, y, z, kind, {"id": "minecraft:" + kind, "LootTable": MOD + "chests/" + loot}, **props)

    def lectern(self, x, y, z, facing, book, pages):
        text = "book.mitosyfauna." + book
        content = {"title": {"raw": "?"}, "author": "?", "generation": 0, "resolved": True,
                   "pages": [{"raw": {"translate": f"{text}.{i}"}} for i in range(1, pages + 1)]}
        self.set(x, y, z, "lectern", {"id": "minecraft:lectern", "Page": 0, "Book": {
            "id": "minecraft:written_book", "count": 1, "components": {
                "minecraft:written_book_content": content,
                "minecraft:custom_name": {"translate": text + ".title", "italic": False}}}},
                 facing=facing, has_book=True, powered=False)

    def _connect(self):
        """Al generar no se recalculan las uniones: cercas y vidrios deben quedar conectados aquí."""
        def joins(block):
            return block.endswith(("glass_pane", "_fence"))
        open_blocks = ("", AIR, "minecraft:water", "minecraft:cobweb")
        for (x, y, z), (block, props, _) in self.cells.items():
            if joins(block):
                for side, (dx, dz) in SIDES.items():
                    near = self.block(x + dx, y, z + dz)
                    full = near not in open_blocks and near.endswith(("planks", "log", "bricks", "terracotta", "stone", "mud"))
                    props[side] = str(joins(near) or full).lower()

    def save(self):
        self._connect()
        palette, index, blocks = [], {}, []
        for pos, (block, props, nbt) in sorted(self.cells.items(), key=lambda c: (c[0][1], c[0][2], c[0][0])):
            key = (block, tuple(sorted(props.items())))
            if key not in index:
                index[key] = len(palette)
                palette.append({"id": block, **({"properties": dict(key[1])} if props else {})})
            blocks.append({"pos": list(pos), "state": index[key], **({"nbt": nbt} if nbt else {})})
        write_nbt(DATA / f"structure/{self.name}.nbt", {
            "DataVersion": DATA_VERSION, "size": list(self.size), "palette": palette, "blocks": blocks, "entities": []})


# --- Cueva del Mohán -------------------------------------------------------------------------------------------------

GROUND = 8  # capas de cimiento bajo el nivel del agua: el fondo del río queda más abajo que la orilla

ROCK = [(34, "stone"), (14, "andesite"), (12, "tuff"), (10, "cobblestone"), (24, "mossy_cobblestone"), (6, "moss_block")]


def cave():
    p = Piece("mohan_cave", (23, 22, 23))
    cx, cz, mouth = 11, 12, range(9, 14)

    def in_rock(x, y, z):
        lift = max(0, y - GROUND) / 9.6
        return ((x - cx) / 10.2) ** 2 + ((z - cz) / 10.0) ** 2 + lift ** 2 <= 1 + 0.16 * bumps(x, y, z, "roca")

    def in_cave(x, y, z):
        if y <= GROUND:
            return False
        room = ((x - cx) / 6.6) ** 2 + ((z - 13) / 6.2) ** 2 + ((y - GROUND - 1) / 5.6) ** 2 <= 1 + 0.12 * bumps(x, y, z, "hueco")
        arch = x in mouth and z <= 9 and y <= GROUND + (4 if x in (10, 11, 12) else 3)
        return room or arch

    for y in range(19):
        for z in range(23):
            for x in range(23):
                if in_cave(x, y, z) and (in_rock(x, y, z) or z <= 9):
                    p.set(x, y, z, AIR)
                elif in_rock(x, y, z):
                    top = y > GROUND and not in_rock(x, y + 1, z)
                    p.set(x, y, z, pick([(7, "moss_block"), (2, "mossy_cobblestone"), (1, "stone")] if top else ROCK, x, y, z))
    # Orilla de entrada y piso de barro
    for z in range(0, 20):
        for x in range(5, 18):
            if p.block(x, GROUND + 1, z) == AIR and p.block(x, GROUND, z):
                p.set(x, GROUND, z, pick([(4, "mud"), (3, "gravel"), (2, "mossy_cobblestone"), (2, "packed_mud")], "piso", x, z))
    for z in range(0, 3):
        for x in mouth:
            for y in range(GROUND - 2, GROUND + 1):
                p.set(x, y, z, "mossy_cobblestone" if chance(x, y, z) < 0.6 else "cobblestone")

    # La cara: ojos encendidos, cejas, dientes y melena de musgo
    def face_z(x, y):
        return next(z for z in range(23) if p.block(x, y, z) not in ("", AIR))

    for x in (7, 8, 14, 15):
        z = face_z(x, GROUND + 5)
        p.set(x, GROUND + 5, z, "ochre_froglight", axis="y")
        for dz in range(z):
            p.set(x, GROUND + 5, dz, AIR)
        brow = min(z, face_z(x, GROUND + 6))
        for dz in range(max(0, brow - 1), face_z(x, GROUND + 6) + 1):
            p.set(x, GROUND + 6, dz, "mossy_cobblestone")
    for x in (10, 11, 12):  # nariz sobre la boca
        z = face_z(x, GROUND + 5)
        p.set(x, GROUND + 5, z - 1, "mossy_cobblestone")
        if x == 11:
            p.set(x, GROUND + 6, z - 1, "tuff")
            p.set(x, GROUND + 5, z - 2, "moss_block")
    for x in mouth:
        y = GROUND + (4 if x in (10, 11, 12) else 3)
        z = face_z(x, y + 1)
        if x != 11:
            p.set(x, y, z, "pointed_dripstone", thickness="tip", vertical_direction="down", waterlogged=False)
        if x in (9, 13):
            p.set(x, GROUND + 1, z, "pointed_dripstone", thickness="tip", vertical_direction="up", waterlogged=False)
            p.set(x, GROUND, z, "dripstone_block")
    for x in range(4, 19):
        for y in range(GROUND + 7, 19):
            for z in range(1, 8):
                if p.block(x, y, z) not in ("", AIR) and not p.block(x, y, z - 1) and chance("melena", x, y) < 0.6:
                    p.set(x, y, z - 1, "azalea_leaves" if chance("flor", x, y) < 0.75 else "flowering_azalea_leaves",
                          distance=1, persistent=True, waterlogged=False)
    # Cuernos de raíz
    for side in (-1, 1):
        x, y, z = cx + 4 * side, next(y for y in range(18, 0, -1) if p.block(cx + 4 * side, y, 8)), 8
        for dx, dy in ((0, 1), (0, 2), (1, 2), (1, 3), (2, 3), (2, 4), (3, 4), (3, 5), (0, 3), (0, 4)):
            if y + dy < 22:
                p.set(x + dx * side, y + dy, z, "mangrove_wood", axis="y")
    # Verde encima
    for x in range(23):
        for z in range(23):
            y = next((y for y in range(20, GROUND, -1) if p.block(x, y, z)), None)
            if y and y < 18 and p.block(x, y, z) == "minecraft:moss_block" and chance("verde", x, z) < 0.55:
                p.set(x, y + 1, z, pick([(4, "moss_carpet"), (3, "fern"), (1, "azalea")], "mata", x, z))

    # El pozo por donde sale, con el tesoro en una repisa al fondo
    for x in range(8, 15):
        for z in range(11, 17):
            if ((x - 11) / 3.4) ** 2 + ((z - 13.6) / 2.6) ** 2 <= 1:
                p.set(x, GROUND - 2, z, "mud" if chance(x, z) < 0.6 else "clay")
                p.set(x, GROUND - 1, z, "water", level=0)
                p.set(x, GROUND, z, "water", level=0)
                if chance("hoja", x, z) < 0.2:
                    p.set(x, GROUND + 1, z, "lily_pad")
    p.fill((9, 13), (GROUND, GROUND), (17, 18), "mossy_stone_bricks")
    p.fill((9, 13), (GROUND + 1, GROUND + 3), (17, 17), AIR)
    p.fill((10, 12), (GROUND + 1, GROUND + 2), (18, 18), AIR)
    p.container("chest", 11, GROUND + 1, 18, "mohan_treasure", facing="north", type="single", waterlogged=False)
    p.set(10, GROUND + 1, 18, "gold_block")
    p.set(12, GROUND + 1, 18, "raw_gold_block")
    p.set(10, GROUND + 2, 18, "skeleton_skull", {"id": "minecraft:skull"}, rotation=8, powered=False)
    p.set(9, GROUND + 1, 17, "candle", candles=3, lit=True, waterlogged=False)
    p.set(13, GROUND + 1, 17, "candle", candles=2, lit=True, waterlogged=False)
    # Campamento del pescador, junto a la entrada
    p.lectern(7, GROUND + 1, 11, "east", "fisherman", 3)
    p.container("barrel", 6, GROUND + 1, 12, "fisherman_barrel", facing="up", open=False)
    p.set(15, GROUND + 1, 11, "campfire", facing="north", lit=True, signal_fire=False, waterlogged=False)
    p.set(16, GROUND + 1, 13, "bone_block", axis="z")
    for x, z in ((6, 14), (16, 10), (14, 17)):
        p.set(x, GROUND + 1, z, "cobweb" if x != 6 else "brown_mushroom")
    # Techo: raíces, bayas que alumbran y estalactitas
    for x in range(5, 18):
        for z in range(7, 19):
            y = next((y for y in range(GROUND + 7, GROUND + 2, -1)
                      if p.block(x, y, z) == AIR and p.block(x, y + 1, z) not in ("", AIR)), None)
            if y is None:
                continue
            roll = chance("techo", x, z)
            if roll < 0.10:
                p.set(x, y, z, "cave_vines", age=25, berries=True)
            elif roll < 0.22:
                p.set(x, y, z, "hanging_roots", waterlogged=False)
            elif roll < 0.34 and "leaves" not in p.block(x, y + 1, z):
                p.set(x, y, z, "pointed_dripstone", thickness="tip", vertical_direction="down", waterlogged=False)
    return p


# --- Casa abandonada -------------------------------------------------------------------------------------------------

def house():
    p = Piece("abandoned_house", (17, 11, 17))
    x0, x1, z0, z1 = 2, 14, 4, 13  # muros
    plaster = [(5, "white_terracotta"), (3, "mud_bricks"), (2, "packed_mud"), (2, "calcite")]

    # Solar pelado y cimiento
    for x in range(17):
        for z in range(17):
            if chance("solar", x, z) < 0.55:
                p.set(x, 0, z, pick([(4, "coarse_dirt"), (3, "podzol"), (2, "rooted_dirt"), (2, "grass_block")], "suelo", x, z))
            for y in range(1, 11):
                p.set(x, y, z, AIR)
    p.fill((x0, x1), (0, 0), (z0 - 2, z1), "mossy_cobblestone")
    for x in range(x0 + 1, x1):
        for z in range(z0 + 1, z1):
            p.set(x, 0, z, pick([(8, "spruce_planks"), (2, "dark_oak_planks"), (1, "coarse_dirt")], "tabla", x, z))
    # Muros de tapia descascarada
    for y in range(1, 5):
        for x in range(x0, x1 + 1):
            for z in range(z0, z1 + 1):
                if x in (x0, x1) or z in (z0, z1):
                    gone = y >= 3 and chance("muro", x, y, z) < 0.10
                    p.set(x, y, z, AIR if gone else pick(plaster, x, y, z) if y > 1 else "mossy_stone_bricks")
    for x in (x0, 8, x1):
        for z in (z0, z1):
            p.fill((x, x), (1, 4), (z, z), "dark_oak_log", axis="y")
    # Tabique entre la sala y el cuarto
    p.fill((9, 9), (1, 4), (z0 + 1, z1 - 1), "mud_bricks")
    p.fill((9, 9), (1, 2), (8, 8), AIR)
    p.set(9, 4, 6, AIR)
    # Puerta entreabierta y ventanas rotas
    for y, half in ((1, "lower"), (2, "upper")):
        p.set(5, y, z0, "dark_oak_door", facing="south", half=half, hinge="left", open=True, powered=False)
    for x, z in ((11, z0), (12, z0), (5, z1), (11, z1), (12, z1), (x0, 8), (x1, 8), (x1, 9)):
        for y in (2, 3):
            p.set(x, y, z, "glass_pane" if chance("vidrio", x, y, z) < 0.45 else AIR, **(
                {"waterlogged": False} if chance("vidrio", x, y, z) < 0.45 else {}))
    # Corredor con postes y baranda caída
    for x in (x0, 6, 10, x1):
        p.fill((x, x), (1, 3), (z0 - 2, z0 - 2), "dark_oak_fence", waterlogged=False)
    for x in (3, 7, 8, 9, 12, 13):
        p.set(x, 1, z0 - 2, "dark_oak_fence", waterlogged=False)
    # Techo de teja a dos aguas, con el rincón del cuarto hundido
    depth = z1 - z0 + 5
    for i in range(depth):
        z, rise = z0 - 3 + i, min(i, depth - 1 - i)
        y = 4 + rise // 1 if rise < 7 else 10
        for x in range(x0 - 1, x1 + 2):
            if y > 4 and z0 <= z <= z1 and x in (x0, x1):
                for wall_y in range(5, y):
                    p.set(x, wall_y, z, pick(plaster, x, wall_y, z))
            fallen = (((x - 12) / 3.2) ** 2 + ((z - 10) / 2.7) ** 2 <= 1 + 0.4 * bumps(x, 0, z, "hueco")
                      or ((x - 4.5) / 2.4) ** 2 + ((z - 5) / 2.1) ** 2 <= 1 + 0.5 * bumps(x, 0, z, "alero")
                      or chance("teja", x, z) < 0.12)
            if y > 10 or fallen:
                continue
            south = i < depth / 2
            aged = pick([(6, "brick_stairs"), (3, "mud_brick_stairs"), (1, "granite_stairs"), (1, "mossy_cobblestone_stairs")], "musgo", x, z)
            if y < 10 and chance("mata de techo", x, z) < 0.08:
                p.set(x, y + 1, z, "moss_carpet")
            if aged != "brick_stairs":
                p.set(x, y, z, aged, facing="south" if south else "north", half="bottom", shape="straight", waterlogged=False)
            else:
                p.set(x, y, z, "brick_stairs", facing="south" if south else "north", half="bottom", shape="straight", waterlogged=False)
    for x, z in ((11, 9), (12, 11), (13, 10), (11, 11)):  # escombros bajo el hueco
        p.set(x, 1, z, pick([(2, "brick_slab"), (2, "mud_brick_slab")], x, z), type="bottom", waterlogged=False)
    for x in range(x0 + 1, x1):  # viga
        if x < 9:
            p.set(x, 5, 8, "dark_oak_log", axis="x")

    # Sala: mesa con velas apagadas, silla tumbada y el diario
    for x in (4, 5):
        p.set(x, 1, 9, "dark_oak_fence", waterlogged=False)
        p.set(x, 2, 9, "dark_oak_pressure_plate" if x == 4 else "white_carpet", **({"powered": False} if x == 4 else {}))
    p.set(6, 1, 9, "spruce_stairs", facing="east", half="bottom", shape="straight", waterlogged=False)
    p.set(3, 1, 10, "spruce_stairs", facing="north", half="top", shape="straight", waterlogged=False)
    p.lectern(8, 1, 11, "west", "diary", 4)
    p.container("barrel", 3, 1, 12, "house_barrel", facing="up", open=False)
    p.set(3, 2, 12, "candle", candles=3, lit=False, waterlogged=False)
    p.set(4, 1, 12, "furnace", {"id": "minecraft:furnace"}, facing="north", lit=False)
    p.set(4, 2, 12, "flower_pot")
    p.set(8, 1, 5, "candle", candles=2, lit=False, waterlogged=False)
    # Cuarto: cama deshecha, cuna vacía y el baúl a su lado
    for z, part in ((11, "foot"), (12, "head")):
        p.set(13, 1, z, "white_bed", {"id": "minecraft:bed"}, facing="south", part=part, occupied=False)
    p.set(11, 1, 6, "white_wool")
    for x, z, facing in ((10, 6, "west"), (12, 6, "east"), (11, 5, "north"), (11, 7, "south")):
        p.set(x, 1, z, "spruce_trapdoor", facing=facing, half="bottom", open=True, powered=False, waterlogged=False)
    p.container("chest", 13, 1, 5, "llorona_treasure", facing="west", type="single", waterlogged=False)
    p.set(13, 1, 7, "candle", candles=4, lit=False, waterlogged=False)
    p.set(10, 1, 12, "bookshelf")
    p.set(10, 2, 12, "candle", candles=1, lit=False, waterlogged=False)
    for x, y, z in ((3, 4, 5), (8, 4, 12), (3, 3, 12), (10, 4, 5), (13, 4, 12), (7, 4, 5), (10, 3, 11), (3, 4, 3)):
        p.set(x, y, z, "cobweb")
    # Enredaderas por los muros de afuera
    for x, side in ((x0 - 1, "east"), (x1 + 1, "west")):
        for z in range(z0, z1 + 1):
            for y in range(4, int(chance("largo", x, z) * 5), -1):
                if chance("vid", x, z) < 0.65 and p.block(x, y, z) == AIR:
                    p.set(x, y, z, "vine", **{side: True})
    for x in range(x0, x1 + 1):
        for y in range(3, int(chance("fondo", x) * 4), -1):
            if chance("vid", x) < 0.6 and p.block(x, y, z1) != AIR and p.block(x, y, z1 + 1) == AIR:
                p.set(x, y, z1 + 1, "vine", north=True)
    for x, z in ((4, 6), (6, 7), (10, 9), (12, 8), (7, 11)):  # el monte se metió a la casa
        p.set(x, 0, z, "grass_block", snowy=False)
        p.set(x, 1, z, "fern" if x % 4 == 0 else "short_grass")
    # Patio: una tumba pequeña, matas secas y un árbol muerto
    p.set(15, 0, 2, "podzol", snowy=False)
    p.set(15, 1, 2, "wither_rose")
    p.set(15, 1, 1, "mossy_cobblestone_wall", up=True, north="none", south="none", east="none", west="none", waterlogged=False)
    p.set(15, 2, 1, "candle", candles=1, lit=False, waterlogged=False)
    for x, z in ((0, 3), (1, 7), (0, 12), (4, 15), (16, 6), (16, 12), (12, 16)):
        p.set(x, 0, z, "coarse_dirt")
        p.set(x, 1, z, "dead_bush")
    p.fill((1, 1), (1, 6), (15, 15), "dark_oak_log", axis="y")
    for x, y, axis in ((2, 5, "x"), (3, 5, "x"), (0, 4, "x"), (2, 6, "x")):
        p.set(x, y, 15, "dark_oak_log", axis=axis)
    p.set(1, 5, 14, "dark_oak_log", axis="z")
    return p


# --- Datos -----------------------------------------------------------------------------------------------------------

def dump(path, value):
    path = DATA / path
    path.parent.mkdir(parents=True, exist_ok=True)
    path.write_text(json.dumps(value, indent=2, ensure_ascii=False) + "\n")


def place(name, biomes, spacing, separation, salt, depth, terrain, exclusion=None):
    """{@code depth}: capas de la pieza que quedan bajo la superficie, además de la del piso."""
    dump(f"worldgen/template_pool/{name}.json", {"fallback": "minecraft:empty", "elements": [{"weight": 1, "element": {
        "element_type": "minecraft:single_pool_element", "location": MOD + name, "processors": "minecraft:empty",
        "projection": "rigid"}}]})
    dump(f"worldgen/structure/{name}.json", {
        "type": "minecraft:jigsaw", "biomes": f"#{MOD}has_structure/{name}", "step": "surface_structures",
        "terrain_adaptation": terrain, "spawn_overrides": {}, "start_pool": MOD + name, "size": 1,
        "start_height": {"absolute": -depth}, "project_start_to_heightmap": "WORLD_SURFACE_WG",
        "max_distance_from_center": 80, "use_expansion_hack": False, "liquid_settings": "ignore_waterlogging"})
    placement = {"type": "minecraft:random_spread", "salt": salt, "spacing": spacing, "separation": separation}
    if exclusion:
        placement["exclusion_zone"] = {"other_set": exclusion, "chunk_count": 6}
    dump(f"worldgen/structure_set/{name}.json", {
        "placement": placement, "structures": [{"structure": MOD + name, "weight": 1}]})
    dump(f"tags/worldgen/biome/has_structure/{name}.json", {"values": biomes})


def item(name, weight=1, low=1, high=1, **extra):
    entry = {"type": "minecraft:item", "name": name if ":" in name else "minecraft:" + name, "weight": weight}
    if high > 1:
        entry["modifier"] = {"type": "minecraft:set_count", "count": {"type": "minecraft:uniform", "min": low, "max": high}}
    return {**entry, **extra}


def loot(name, *pools):
    dump(f"loot_table/chests/{name}.json", {"type": "minecraft:chest", "pools": [
        {"rolls": rolls if isinstance(rolls, int) else {"type": "minecraft:uniform", "min": rolls[0], "max": rolls[1]},
         "entries": entries} for rolls, entries in pools]})


def main():
    cave().save()
    house().save()
    place("mohan_cave", ["#minecraft:is_river", "minecraft:swamp", "minecraft:mangrove_swamp"], 16, 6, 1810202631, GROUND, "none")
    place("abandoned_house", ["#minecraft:is_forest", "minecraft:plains", "minecraft:sunflower_plains", "minecraft:meadow"],
          30, 10, 1810202632, 0, "beard_thin", "minecraft:villages")
    loot("mohan_treasure",
         (1, [item("gold_ingot", 1, 3, 7)]),
         (1, [item("diamond", 3, 1, 3), item("heart_of_the_sea", 1), item("trident", 1)]),
         ((3, 5), [item("gold_nugget", 5, 4, 12), item("emerald", 4, 1, 4), item("nautilus_shell", 3), item("prismarine_crystals", 3, 2, 5),
                   item("name_tag", 2), item("saddle", 2), item("iron_ingot", 4, 2, 6)]))
    loot("fisherman_barrel",
         (1, [item(MOD + "tobacco", 1, 1, 2)]),
         ((2, 4), [item("cod", 4, 1, 4), item("salmon", 3, 1, 3), item("string", 3, 1, 4), item("fishing_rod", 2), item("lily_pad", 2, 1, 3)]))
    loot("llorona_treasure",
         (1, [item("emerald", 1, 3, 7)]),
         (1, [item("diamond", 3, 1, 3), item("golden_apple", 3), item("totem_of_undying", 1)]),
         ((3, 5), [item("ghast_tear", 2), item("amethyst_shard", 4, 2, 6), item("lapis_lazuli", 4, 3, 8), item("experience_bottle", 3, 1, 4),
                   item("gold_ingot", 4, 1, 4), item("white_wool", 3, 1, 3), item(MOD + "soul_candle", 2, 1, 2)]))
    loot("house_barrel",
         (1, [item("flint_and_steel")]),
         ((2, 4), [item("rotten_flesh", 3, 1, 3), item("bread", 3, 1, 2), item("candle", 3, 1, 3), item("paper", 3, 1, 4), item("coal", 3, 1, 4)]))


if __name__ == "__main__":
    main()

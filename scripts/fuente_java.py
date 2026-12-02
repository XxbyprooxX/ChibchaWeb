#!/usr/bin/env python3
"""Lector mínimo de código fuente Java para llevar clases de la vista y el controlador al modelo de EA.

No compila: lee el archivo .java (los paquetes de la vista y el controlador no tienen un volcado como el del dominio)
y devuelve la clase de primer nivel con sus campos, constructores, métodos, literales, superclase e interfaces, con
los tipos y nombres escritos exactamente como en el código. Las clases anidadas no se leen.
"""
from __future__ import annotations

import re
from pathlib import Path

MODIFICADORES = {"public", "protected", "private", "static", "final", "abstract", "synchronized", "default",
                 "native", "transient", "volatile", "sealed", "non-sealed", "strictfp"}


def _sin_comentarios_ni_textos(src: str) -> str:
    """Quita comentarios y deja los literales de texto vacíos, para contar llaves y paréntesis sin errores."""
    salida, i, n = [], 0, len(src)
    while i < n:
        c = src[i]
        if src.startswith("//", i):
            j = src.find("\n", i)
            i = n if j < 0 else j
        elif src.startswith("/*", i):
            j = src.find("*/", i + 2)
            i = n if j < 0 else j + 2
            salida.append(" ")
        elif src.startswith('"""', i):
            j = src.find('"""', i + 3)
            i = n if j < 0 else j + 3
            salida.append('""')
        elif c in "\"'":
            j = i + 1
            while j < n and src[j] != c:
                j += 2 if src[j] == "\\" else 1
            salida.append(c + c)
            i = j + 1
        else:
            salida.append(c)
            i += 1
    return "".join(salida)


def _sin_anotaciones(texto: str) -> str:
    return re.sub(r"@\w+(\s*\([^()]*\))?", " ", texto)


def _dividir_nivel_superior(texto: str, separador: str = ",") -> list[str]:
    partes, nivel, actual = [], 0, []
    for c in texto:
        if c in "<([{":
            nivel += 1
        elif c in ">)]}":
            nivel -= 1
        if c == separador and nivel == 0:
            partes.append("".join(actual))
            actual = []
        else:
            actual.append(c)
    if "".join(actual).strip():
        partes.append("".join(actual))
    return [p.strip() for p in partes if p.strip()]


def _normalizar(texto: str) -> str:
    texto = re.sub(r"\s+", " ", texto).strip()
    return re.sub(r"\s*([<>,\[\]])\s*", r"\1", texto).replace(",", ", ")


def _modificadores(palabras: list[str]) -> tuple[set, list[str]]:
    mods = set()
    while palabras and palabras[0] in MODIFICADORES:
        mods.add(palabras.pop(0))
    return mods, palabras


def _visibilidad(mods: set, en_interfaz: bool) -> str:
    if "public" in mods or en_interfaz:
        return "Public"
    if "protected" in mods:
        return "Protected"
    if "private" in mods:
        return "Private"
    return "Package"


def _parametros(texto: str) -> list[tuple[str, str]]:
    res = []
    for p in _dividir_nivel_superior(texto):
        p = re.sub(r"\bfinal\s+", "", p).strip()
        m = re.match(r"(.+?)\s*(\.\.\.)?\s*(\w+)$", p)
        if not m:
            raise ValueError(f"Parámetro no reconocido: {p!r}")
        tipo = _normalizar(m.group(1)) + ("..." if m.group(2) else "")
        res.append((m.group(3), tipo))
    return res


def leer_clase(ruta: Path) -> dict:
    fuente = _sin_anotaciones(_sin_comentarios_ni_textos(ruta.read_text(encoding="utf-8")))
    patron = re.compile(r"\b(class|interface|enum|record)\s+(\w+)\s*(<[^{]*?>)?\s*(\([^)]*\))?\s*"
                        r"(?:extends\s+([^{]+?))?\s*(?:implements\s+([^{]+?))?\s*\{")
    m = patron.search(fuente)
    if not m:
        raise ValueError(f"No hay clase en {ruta}")
    encabezado = fuente[:m.start()].split(";")[-1].split("}")[-1]
    mods_clase = set(encabezado.split())
    tipo, nombre = m.group(1), m.group(2)
    extends = [_normalizar(x) for x in _dividir_nivel_superior(m.group(5) or "")]
    implements = [_normalizar(x) for x in _dividir_nivel_superior(m.group(6) or "")]
    clase = {
        "nombre": nombre, "tipo": tipo, "abstracta": "abstract" in mods_clase, "final": "final" in mods_clase,
        "padre": extends[0] if (extends and tipo == "class") else "",
        "interfaces": implements + (extends if tipo == "interface" else []),
        "campos": [], "metodos": [], "literales": [], "archivo": ruta.as_posix(),
    }
    if tipo == "record":
        for nom, t in _parametros(m.group(4)[1:-1]):
            clase["campos"].append(dict(nombre=nom, tipo=t, vis="Private", estatico=False, final=True))
            clase["metodos"].append(dict(nombre=nom, retorno=t, params=[], vis="Public", estatico=False,
                                         abstracto=False, constructor=False))
    cuerpo_inicio = m.end()
    nivel, i = 0, cuerpo_inicio
    while True:
        c = fuente[i]
        if c == "{":
            nivel += 1
        elif c == "}":
            if nivel == 0:
                break
            nivel -= 1
        i += 1
    _leer_cuerpo(fuente[cuerpo_inicio:i], clase)
    return clase


def _leer_cuerpo(cuerpo: str, clase: dict):
    en_interfaz = clase["tipo"] == "interface"
    i, n, actual = 0, len(cuerpo), []
    if clase["tipo"] == "enum":
        nivel, j = 0, 0
        while j < n and not (cuerpo[j] == ";" and nivel == 0):
            nivel += cuerpo[j] in "({"
            nivel -= cuerpo[j] in ")}"
            j += 1
        for lit in _dividir_nivel_superior(cuerpo[:j]):
            clase["literales"].append(re.match(r"\w+", lit).group(0))
        i = j + 1
    while i < n:
        c = cuerpo[i]
        if c == ";":
            _miembro("".join(actual), clase, en_interfaz, con_cuerpo=False)
            actual = []
        elif c == "{":
            encabezado = "".join(actual)
            fin = _cerrar(cuerpo, i)
            if "=" in encabezado.split("(")[0] or re.search(r"=\s*$", encabezado) or "->" in encabezado:
                actual.append(cuerpo[i:fin + 1])  # inicialización con bloque: el campo sigue hasta el ';'
            else:
                if not re.search(r"\b(class|interface|enum|record)\b", encabezado) and encabezado.strip() \
                        not in ("", "static"):
                    _miembro(encabezado, clase, en_interfaz, con_cuerpo=True)
                actual = []
            i = fin
        else:
            actual.append(c)
        i += 1


def _cerrar(texto: str, i: int) -> int:
    nivel = 0
    while True:
        if texto[i] == "{":
            nivel += 1
        elif texto[i] == "}":
            nivel -= 1
            if nivel == 0:
                return i
        i += 1


def _miembro(texto: str, clase: dict, en_interfaz: bool, con_cuerpo: bool):
    texto = re.sub(r"\s+", " ", texto).strip()
    if not texto:
        return
    antes_igual = texto.split("=")[0]
    if "(" in antes_igual and ")" in texto:
        _metodo(texto, clase, en_interfaz, con_cuerpo)
    else:
        _campo(texto, clase, en_interfaz)


def _metodo(texto: str, clase: dict, en_interfaz: bool, con_cuerpo: bool):
    abre = texto.index("(")
    nivel, j = 0, abre
    while True:
        nivel += texto[j] == "("
        nivel -= texto[j] == ")"
        if nivel == 0:
            break
        j += 1
    previo, params = texto[:abre].strip(), texto[abre + 1:j]
    previo = re.sub(r"<[^<>]*(<[^<>]*>[^<>]*)*>\s+(?=[\w\[\]<>.?, ]+\s+\w+$)", "", previo, count=1) \
        if re.match(r"^(\w+\s+)*<", previo) else previo
    palabras = previo.replace(" <", "<").split(" ")
    mods, resto = _modificadores([p for p in palabras if p])
    if resto and resto[0].startswith("<"):
        resto = resto[1:]
    nombre = resto[-1]
    retorno = _normalizar(" ".join(resto[:-1]))
    constructor = not retorno and nombre == clase["nombre"]
    if clase["tipo"] == "record" and nombre == clase["nombre"] and not params.strip():
        return  # constructor compacto del record
    clase["metodos"].append(dict(
        nombre=nombre, retorno="" if constructor else retorno, params=_parametros(params),
        vis=_visibilidad(mods, en_interfaz), estatico="static" in mods,
        abstracto="abstract" in mods or (en_interfaz and not con_cuerpo and "default" not in mods and "static" not in mods),
        constructor=constructor))


def _campo(texto: str, clase: dict, en_interfaz: bool):
    declaracion = texto.split("=")[0].strip()
    palabras = declaracion.split(" ")
    mods, resto = _modificadores(palabras)
    if len(resto) < 2:
        return
    tipo = _normalizar(" ".join(resto[:-1]))
    nombre = resto[-1]
    clase["campos"].append(dict(nombre=nombre, tipo=tipo, vis=_visibilidad(mods, False) if not en_interfaz else "Public",
                                estatico="static" in mods or en_interfaz, final="final" in mods or en_interfaz))


if __name__ == "__main__":
    import json
    import sys
    for ruta in sys.argv[1:]:
        print(json.dumps(leer_clase(Path(ruta)), ensure_ascii=False, indent=1))

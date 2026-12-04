#!/usr/bin/env python3
"""Exporta un modelo de Enterprise Architect (.qea) a Markdown.

Uso:
    python scripts/ea_export.py docs/modelo/fuente/<archivo>.qea [--salida docs/modelo]

- Solo usa la libreria estandar (sqlite3) y abre el .qea en modo SOLO LECTURA.
- Es idempotente: regenera los mismos archivos con el mismo contenido y
  conserva los IDs estables en ids.json (indexados por ea_guid).
- Genera: casos-de-uso/, secuencia/, actividades/, dominio.md, indice.md,
  ids.json y la seccion automatica de discrepancias.md (la seccion manual
  de ese archivo se conserva).
"""
from __future__ import annotations

import argparse
import html
import json
import re
import sqlite3
import sys
import unicodedata
from collections import defaultdict
from pathlib import Path

ENCABEZADO = (
    "<!-- Generado por scripts/ea_export.py desde {fuente}. "
    "NO EDITAR A MANO: se regenera desde el modelo. -->\n\n"
)
PAQUETE_DOMINIO = "Modelo de Dominio"  # paquete raiz del modelo de dominio
# El sufijo .n identifica los diagramas de detalle (ref) de un DS, p. ej. «ACC-001.3 Ejemplificar ...».
PATRON_CODIGO = re.compile(r"^\s*([A-Z]{2,6}-\d{2,4}(?:\.\d+)?)\b\s*(.*)$")
TIPOS_CLASIFICADOR = ("Class", "Interface", "Enumeration", "DataType")
NTYPE_FRAGMENTO = {
    0: "alt", 1: "opt", 2: "break", 3: "par", 4: "loop", 5: "critical",
    6: "neg", 7: "assert", 8: "strict", 9: "seq", 10: "ignore", 11: "consider",
}
NTYPE_STATENODE = {100: "Inicio", 101: "Final de actividad", 102: "Final de flujo"}
MARCA_INICIO = "<!-- AUTO:INICIO (generado por ea_export.py; no editar entre estas marcas) -->"
MARCA_FIN = "<!-- AUTO:FIN -->"


# --------------------------------------------------------------------------- utilidades
def decodificar(valor: bytes) -> str:
    """EA mezcla UTF-8 y cp1252 en el mismo archivo."""
    try:
        return valor.decode("utf-8")
    except UnicodeDecodeError:
        return valor.decode("cp1252", errors="replace")


def limpiar(texto) -> str:
    if texto is None:
        return ""
    texto = str(texto).replace("\r\n", "\n").replace("\r", "\n")
    texto = re.sub(r"</?(b|i|u|font)[^>]*>", "", texto)
    return html.unescape(texto).strip()


def una_linea(texto) -> str:
    return re.sub(r"\s+", " ", limpiar(texto))


def celda(texto) -> str:
    return una_linea(texto).replace("|", "\\|")


def slug(texto: str) -> str:
    base = unicodedata.normalize("NFKD", texto).encode("ascii", "ignore").decode()
    base = re.sub(r"[^A-Za-z0-9]+", "-", base).strip("-").lower()
    return base[:60].strip("-") or "sin-nombre"


def separar_codigo(nombre: str):
    m = PATRON_CODIGO.match(nombre or "")
    return (m.group(1), m.group(2).strip()) if m else (None, (nombre or "").strip())


def mermaid_texto(texto: str) -> str:
    return una_linea(texto).replace('"', "#quot;") or " "


def escribir(ruta: Path, contenido: str, escritos: set):
    ruta.parent.mkdir(parents=True, exist_ok=True)
    contenido = contenido.rstrip() + "\n"
    if not ruta.exists() or ruta.read_text(encoding="utf-8") != contenido:
        ruta.write_text(contenido, encoding="utf-8", newline="\n")
    escritos.add(ruta.resolve())


# --------------------------------------------------------------------------- IDs estables
class RegistroIds:
    """Mapa ea_guid -> ID estable. Nunca renumera lo ya asignado."""

    def __init__(self, ruta: Path):
        self.ruta = ruta
        datos = json.loads(ruta.read_text(encoding="utf-8")) if ruta.exists() else {}
        self.ids: dict = datos.get("ids", {})

    def asignar(self, guid: str, prefijo: str, alias: str | None, codigo: str | None,
                nombre: str, tipo: str) -> str:
        if guid in self.ids:
            self.ids[guid]["nombre"] = nombre
            return self.ids[guid]["id"]
        candidato = None
        if alias:
            candidato = alias if alias.startswith(prefijo) else f"{prefijo}{alias}"
        elif codigo:
            candidato = f"{prefijo}{codigo}"
        usados = {v["id"] for v in self.ids.values()}
        if not candidato or candidato in usados:
            n = 1
            while f"{prefijo}{n:03d}" in usados:
                n += 1
            candidato = f"{prefijo}{n:03d}"
        self.ids[guid] = {"id": candidato, "tipo": tipo, "nombre": nombre}
        return candidato

    def guardar(self, escritos: set):
        ordenado = dict(sorted(self.ids.items(), key=lambda kv: (kv[1]["tipo"], kv[1]["id"])))
        contenido = json.dumps({"version": 1, "ids": ordenado}, ensure_ascii=False, indent=2)
        escribir(self.ruta, contenido, escritos)


# --------------------------------------------------------------------------- modelo
class Modelo:
    def __init__(self, ruta_qea: Path):
        uri = f"file:{ruta_qea.resolve().as_posix()}?mode=ro"
        self.db = sqlite3.connect(uri, uri=True)
        self.db.text_factory = decodificar
        self.db.row_factory = sqlite3.Row
        self.objetos = {r["Object_ID"]: r for r in self.q("select * from t_object")}
        self.paquetes = {r["Package_ID"]: r for r in self.q("select * from t_package")}
        self.diagramas = {r["Diagram_ID"]: r for r in self.q("select * from t_diagram")}
        self.conectores = {r["Connector_ID"]: r for r in self.q("select * from t_connector")}
        self.atributos = defaultdict(list)
        for r in self.q("select * from t_attribute order by Object_ID, Pos, Name"):
            self.atributos[r["Object_ID"]].append(r)
        self.operaciones = defaultdict(list)
        for r in self.q("select * from t_operation order by Object_ID, Pos, Name"):
            self.operaciones[r["Object_ID"]].append(r)
        self.parametros = defaultdict(list)
        for r in self.q("select * from t_operationparams order by OperationID, Pos"):
            self.parametros[r["OperationID"]].append(r)
        self.escenarios = defaultdict(list)
        for r in self.q("select * from t_objectscenarios order by Object_ID, EValue, Scenario"):
            self.escenarios[r["Object_ID"]].append(r)
        self.restricciones = defaultdict(list)
        for r in self.q("select * from t_objectconstraint order by Object_ID, ConstraintType"):
            self.restricciones[r["Object_ID"]].append(r)
        self.xref_por_guid = defaultdict(list)
        for r in self.q("select * from t_xref"):
            self.xref_por_guid[r["Client"]].append(r)
        self.objetos_diagrama = defaultdict(list)
        for r in self.q("select * from t_diagramobjects"):
            self.objetos_diagrama[r["Diagram_ID"]].append(r)
        self.enlaces_diagrama = defaultdict(set)
        for r in self.q("select DiagramID, ConnectorID from t_diagramlinks"):
            self.enlaces_diagrama[r["DiagramID"]].add(r["ConnectorID"])

    def q(self, sql, *args):
        return self.db.execute(sql, args).fetchall()

    def nombre(self, oid) -> str:
        o = self.objetos.get(oid)
        return limpiar(o["Name"]) if o else ""

    def subpaquetes(self, raiz_id) -> set:
        res, pila = set(), [raiz_id]
        while pila:
            p = pila.pop()
            res.add(p)
            pila += [k for k, v in self.paquetes.items() if v["Parent_ID"] == p and k not in res]
        return res

    def ruta_paquete(self, pid) -> str:
        partes = []
        while pid in self.paquetes and pid:
            partes.append(limpiar(self.paquetes[pid]["Name"]))
            pid = self.paquetes[pid]["Parent_ID"]
        return " / ".join(reversed(partes))

    def de_tipo(self, *tipos):
        return [o for o in self.objetos.values() if o["Object_Type"] in tipos]


# --------------------------------------------------------------------------- exportador
class Exportador:
    def __init__(self, modelo: Modelo, salida: Path, fuente: str):
        self.m = modelo
        self.salida = salida
        self.fuente = fuente
        self.ids = RegistroIds(salida / "ids.json")
        self.escritos: set = set()
        self.huecos: list = []  # (artefacto, descripcion, propuesta)
        self.cu = {}  # Object_ID -> dict
        self.ds = {}  # Diagram_ID -> dict
        self.da = {}  # Diagram_ID -> dict
        self.clases = {}  # Object_ID -> nombre
        self.requisitos = {}  # Object_ID -> (id, nombre)
        self.actores = {}

    # ----------------------------------------------------------------- catalogo de IDs
    def catalogar(self):
        for o in sorted(self.m.de_tipo("UseCase"), key=lambda o: limpiar(o["Name"])):
            codigo, titulo = separar_codigo(limpiar(o["Name"]))
            cid = self.ids.asignar(o["ea_guid"], "CU-", limpiar(o["Alias"]) or None, codigo,
                                   limpiar(o["Name"]), "caso_de_uso")
            self.cu[o["Object_ID"]] = {"id": cid, "codigo": codigo, "titulo": titulo or limpiar(o["Name"]),
                                       "obj": o, "ds": [], "da": []}
        por_codigo = {v["codigo"]: v for v in self.cu.values() if v["codigo"]}
        for d in sorted(self.m.diagramas.values(), key=lambda d: limpiar(d["Name"])):
            tipo = d["Diagram_Type"]
            if tipo not in ("Sequence", "Activity"):
                continue
            codigo, titulo = separar_codigo(limpiar(d["Name"]))
            prefijo = "DS-" if tipo == "Sequence" else "DA-"
            did = self.ids.asignar(d["ea_guid"], prefijo, None, codigo, limpiar(d["Name"]),
                                   "secuencia" if tipo == "Sequence" else "actividades")
            info = {"id": did, "codigo": codigo, "titulo": titulo or limpiar(d["Name"]), "diag": d,
                    "cu": por_codigo.get((codigo or "").split(".")[0])}
            (self.ds if tipo == "Sequence" else self.da)[d["Diagram_ID"]] = info
            if info["cu"]:
                info["cu"]["ds" if tipo == "Sequence" else "da"].append(info)
        for o in sorted(self.m.de_tipo("Requirement"), key=lambda o: limpiar(o["Name"])):
            codigo, titulo = separar_codigo(limpiar(o["Name"]))
            rid = self.ids.asignar(o["ea_guid"], "", limpiar(o["Alias"]) or None, codigo,
                                   limpiar(o["Name"]), "requisito")
            self.requisitos[o["Object_ID"]] = (rid, titulo)
        for o in self.m.de_tipo("Actor"):
            if self.m.paquetes.get(o["Package_ID"], {})["Name"] == "Actores":
                self.actores[o["Object_ID"]] = limpiar(o["Name"])

    # ----------------------------------------------------------------- casos de uso
    def conectores_de(self, oid, tipos=None):
        for c in self.m.conectores.values():
            if oid in (c["Start_Object_ID"], c["End_Object_ID"]) and (not tipos or c["Connector_Type"] in tipos):
                yield c

    def actores_de_cu(self, oid):
        res = set()
        for c in self.conectores_de(oid, ("UseCase", "Association")):
            if (c["Stereotype"] or "") in ("include", "extend"):
                continue
            otro = c["End_Object_ID"] if c["Start_Object_ID"] == oid else c["Start_Object_ID"]
            if self.m.objetos.get(otro) and self.m.objetos[otro]["Object_Type"] == "Actor":
                res.add(self.m.nombre(otro))
        return sorted(res)

    def actores_heredados(self, oid, visto=None) -> dict:
        """Actores que llegan al CU a traves del CU base («extend») o del CU que lo incluye («include»)."""
        visto = visto or {oid}
        res = {}
        for c in self.conectores_de(oid, ("UseCase",)):
            est = c["Stereotype"] or ""
            if est == "extend" and c["Start_Object_ID"] == oid:
                otro = c["End_Object_ID"]
            elif est == "include" and c["End_Object_ID"] == oid:
                otro = c["Start_Object_ID"]
            else:
                continue
            if otro in visto or otro not in self.cu:
                continue
            visto.add(otro)
            directos = self.actores_de_cu(otro)
            for a in directos:
                res.setdefault(a, self.cu[otro]["id"])
            if not directos:
                for a, via in self.actores_heredados(otro, visto).items():
                    res.setdefault(a, via)
        return res

    def ref_cu(self, oid) -> str:
        info = self.cu.get(oid)
        return f"{info['id']} {info['titulo']}" if info else self.m.nombre(oid)

    def exportar_casos_de_uso(self):
        for oid, info in sorted(self.cu.items(), key=lambda kv: kv[1]["id"]):
            o = info["obj"]
            actores = self.actores_de_cu(oid)
            heredados = {} if actores else self.actores_heredados(oid)
            info["actores"] = actores or sorted(heredados)
            incluye, extiende, incluido_por, extendido_por, reqs, notas = [], [], [], [], [], []
            for c in self.conectores_de(oid):
                est = c["Stereotype"] or ""
                ini, fin = c["Start_Object_ID"], c["End_Object_ID"]
                if c["Connector_Type"] == "UseCase" and est == "include":
                    (incluye if ini == oid else incluido_por).append(self.ref_cu(fin if ini == oid else ini))
                elif c["Connector_Type"] == "UseCase" and est == "extend":
                    (extiende if ini == oid else extendido_por).append(self.ref_cu(fin if ini == oid else ini))
                otro = fin if ini == oid else ini
                if otro in self.requisitos:
                    reqs.append(f"{self.requisitos[otro][0]} {self.requisitos[otro][1]}")
                if c["Connector_Type"] == "NoteLink" and self.m.objetos.get(otro):
                    notas.append(limpiar(self.m.objetos[otro]["Note"]))
            info["requisitos"] = sorted(set(reqs))
            info["incluye"], info["extiende"] = sorted(set(incluye)), sorted(set(extiende))
            pre = [r for r in self.m.restricciones[oid] if (r["ConstraintType"] or "").lower().startswith("pre")]
            post = [r for r in self.m.restricciones[oid] if (r["ConstraintType"] or "").lower().startswith("post")]
            escenarios = self.m.escenarios[oid]
            descripcion = limpiar(o["Note"])
            l = [ENCABEZADO.format(fuente=self.fuente), f"# {info['id']} {info['titulo']}\n"]
            l.append(f"- **ID estable:** `{info['id']}` · **ea_guid:** `{o['ea_guid']}`")
            l.append(f"- **Paquete:** {self.m.ruta_paquete(o['Package_ID'])}")
            if o["Stereotype"]:
                l.append(f"- **Estereotipo:** {o['Stereotype']}")
            if actores:
                l.append(f"- **Actores:** {', '.join(actores)}")
            elif heredados:
                l.append("- **Actores:** _(ninguno directo)_ · por relación: "
                         + ", ".join(f"{a} (vía {via})" for a, via in sorted(heredados.items())))
            else:
                l.append("- **Actores:** _(ninguno)_")
            l.append(f"- **Diagrama de actividades:** {', '.join(d['id'] for d in info['da']) or '_(no hay)_'}")
            l.append(f"- **Diagrama de secuencia:** {', '.join(d['id'] for d in info['ds']) or '_(no hay)_'}")
            l.append("\n## Descripción\n")
            l.append(descripcion or "_El modelo no tiene descripción para este caso de uso._")
            for n in notas:
                l.append(f"\n> Nota vinculada en el modelo: {una_linea(n)}")
            l.append("\n## Precondiciones\n")
            l += [f"- {una_linea(r['Constraint'])}" for r in pre] or ["_No hay precondiciones en el modelo._"]
            l.append("\n## Postcondiciones\n")
            l += [f"- {una_linea(r['Constraint'])}" for r in post] or ["_No hay postcondiciones en el modelo._"]
            l.append("\n## Flujos\n")
            if escenarios:
                fa = fe = 0
                for e in escenarios:
                    t = (e["ScenarioType"] or "").lower()
                    if "basic" in t or "básic" in t:
                        etiqueta = "FP"
                    elif "excep" in t:
                        fe += 1
                        etiqueta = f"FE-{fe}"
                    else:
                        fa += 1
                        etiqueta = f"FA-{fa}"
                    l.append(f"### {info['id']}/{etiqueta} {limpiar(e['Scenario'])}\n")
                    l.append(limpiar(e["Notes"]) or "_Sin pasos descritos._")
                    l.append("")
            else:
                l.append("_El modelo no tiene escenarios (t_objectscenarios) para este caso de uso._ "
                         "La lógica paso a paso está en su diagrama de actividades"
                         + (f" ({', '.join(d['id'] for d in info['da'])})." if info["da"] else "."))
            l.append("\n## Relaciones\n")
            l.append("| Relación | Caso de uso |\n|---|---|")
            filas = ([("«include» →", x) for x in sorted(set(incluye))]
                     + [("«extend» →", x) for x in sorted(set(extiende))]
                     + [("← «include» desde", x) for x in sorted(set(incluido_por))]
                     + [("← «extend» desde", x) for x in sorted(set(extendido_por))])
            l += [f"| {a} | {celda(b)} |" for a, b in filas] or ["| _(ninguna)_ | |"]
            l.append("\n## Requisitos relacionados\n")
            l += [f"- {r}" for r in info["requisitos"]] or ["_Ninguno trazado en el modelo._"]
            info["ruta"] = f"casos-de-uso/{info['id']}-{slug(info['titulo'])}.md"
            escribir(self.salida / info["ruta"], "\n".join(l), self.escritos)
            if not descripcion:
                self.huecos.append((info["id"], "Sin descripción (Note vacío).", "Completar la descripción en EA."))
            if not escenarios:
                self.huecos.append((info["id"], "Sin escenarios: no hay FP/FA/FE en t_objectscenarios.",
                                    "Definir los flujos en EA (pestaña Scenarios) o acordar que el DA es la fuente de los flujos."))
            if not pre and not post:
                self.huecos.append((info["id"], "Sin precondiciones ni postcondiciones.", "Agregarlas como restricciones en EA."))
            if not actores and not heredados:
                self.huecos.append((info["id"], "Sin actor: ni directo ni a través de «include»/«extend».",
                                    "Asociar el actor en el diagrama de casos de uso."))
            if notas and not pre and not post:
                self.huecos.append((info["id"], "Las condiciones están en notas vinculadas, no como pre/postcondiciones.",
                                    "Pasarlas a restricciones Pre/Post en EA para que sean trazables."))
            if not info["da"]:
                self.huecos.append((info["id"], "No tiene diagrama de actividades con el mismo código.",
                                    "Crear el DA o confirmar que no aplica."))

    # ----------------------------------------------------------------- actividades
    def particion_de(self, oid, particiones):
        visto = set()
        while oid and oid not in visto:
            visto.add(oid)
            if oid in particiones:
                return particiones[oid]
            o = self.m.objetos.get(oid)
            oid = o["ParentID"] if o else None
        return None

    def etiqueta_nodo(self, o) -> str:
        t = o["Object_Type"]
        nombre = limpiar(o["Name"])
        if t == "StateNode":
            return NTYPE_STATENODE.get(o["NType"], "Nodo") + (f" ({nombre})" if nombre else "")
        if t == "MergeNode":
            return f"Merge{(' ' + nombre) if nombre else ''}"
        return nombre or f"({t})"

    @staticmethod
    def guarda(c) -> str:
        g = limpiar(c["PDATA2"])
        m = re.search(r"guard=([^;]*)", g)
        return limpiar(m.group(1) if m else g)

    def exportar_actividades(self):
        for did, info in sorted(self.da.items(), key=lambda kv: kv[1]["id"]):
            d = info["diag"]
            objs = [self.m.objetos[x["Object_ID"]] for x in self.m.objetos_diagrama[did] if x["Object_ID"] in self.m.objetos]
            ids_diag = {o["Object_ID"] for o in objs}
            particiones = {o["Object_ID"]: limpiar(o["Name"]) for o in objs if o["Object_Type"] == "ActivityPartition"}
            flujos = [self.m.conectores[c] for c in sorted(self.m.enlaces_diagrama[did]) if c in self.m.conectores
                      and self.m.conectores[c]["Connector_Type"] in ("ControlFlow", "ObjectFlow", "InterruptFlow")]
            salientes = defaultdict(list)
            for c in flujos:
                salientes[c["Start_Object_ID"]].append(c)
            # orden: recorrido en anchura desde los nodos iniciales
            iniciales = [o["Object_ID"] for o in objs if o["Object_Type"] == "StateNode" and o["NType"] == 100]
            orden, cola, visto = [], list(sorted(iniciales)), set()
            while cola:
                n = cola.pop(0)
                if n in visto:
                    continue
                visto.add(n)
                orden.append(n)
                cola += [c["End_Object_ID"] for c in sorted(salientes[n], key=lambda c: c["Connector_ID"])]
            resto = sorted(ids_diag - visto, key=lambda i: (self.m.objetos[i]["Object_Type"], i))
            nodos = [i for i in orden + resto if i in self.m.objetos
                     and self.m.objetos[i]["Object_Type"] not in ("ActivityPartition", "Note", "Boundary")]
            numero = {i: n + 1 for n, i in enumerate(nodos)}
            l = [ENCABEZADO.format(fuente=self.fuente), f"# {info['id']} {info['titulo']}\n"]
            l.append(f"- **ID estable:** `{info['id']}` · **ea_guid:** `{d['ea_guid']}`")
            l.append(f"- **Paquete:** {self.m.ruta_paquete(d['Package_ID'])}")
            l.append(f"- **Caso de uso:** {info['cu']['id'] + ' ' + info['cu']['titulo'] if info['cu'] else '_(no hay un CU con el mismo código)_'}")
            if limpiar(d["Notes"]):
                l.append(f"\n{limpiar(d['Notes'])}")
            l.append("\n## Carriles\n")
            for pid, pnombre in sorted(particiones.items(), key=lambda kv: kv[1]):
                miembros = [numero[i] for i in nodos if self.particion_de(self.m.objetos[i]["ParentID"], particiones) == pnombre
                            or self.m.objetos[i]["ParentID"] == pid]
                l.append(f"- **{pnombre}:** nodos {', '.join(map(str, sorted(set(miembros)))) or '-'}")
            if not particiones:
                l.append("_El diagrama no tiene carriles._")
            l.append("\n## Nodos\n")
            l.append("| # | Tipo | Nombre | Carril |\n|---|---|---|---|")
            for i in nodos:
                o = self.m.objetos[i]
                tipo = o["Object_Type"] + (f" «{o['Stereotype']}»" if o["Stereotype"] else "")
                carril = self.particion_de(o["ParentID"], particiones) or ""
                l.append(f"| {numero[i]} | {tipo} | {celda(self.etiqueta_nodo(o))} | {celda(carril)} |")
            l.append("\n## Decisiones\n")
            decisiones = [i for i in nodos if self.m.objetos[i]["Object_Type"] == "Decision"]
            for i in decisiones:
                l.append(f"- **{numero[i]}. {una_linea(self.etiqueta_nodo(self.m.objetos[i]))}**")
                for c in sorted(salientes[i], key=lambda c: c["Connector_ID"]):
                    destino = numero.get(c["End_Object_ID"], "?")
                    l.append(f"  - [{self.guarda(c) or 'sin guarda'}] → {destino}. {una_linea(self.etiqueta_nodo(self.m.objetos[c['End_Object_ID']])) if c['End_Object_ID'] in self.m.objetos else ''}")
                    if not self.guarda(c):
                        self.huecos.append((info["id"], f"La decisión «{una_linea(self.m.objetos[i]['Name'])}» tiene una salida sin guarda.",
                                            "Agregar la guarda en EA."))
            if not decisiones:
                l.append("_No hay decisiones._")
            forks = [i for i in nodos if self.m.objetos[i]["Object_Type"] == "Synchronization"]
            l.append("\n## Fork / Join\n")
            l += [f"- {numero[i]}. {self.etiqueta_nodo(self.m.objetos[i])}" for i in forks] or ["_No hay nodos fork/join._"]
            l.append("\n## Flujos\n")
            l.append("| Desde | Hacia | Tipo | Guarda / etiqueta |\n|---|---|---|---|")
            for c in sorted(flujos, key=lambda c: (numero.get(c["Start_Object_ID"], 9999), c["Connector_ID"])):
                ini, fin = numero.get(c["Start_Object_ID"], "?"), numero.get(c["End_Object_ID"], "?")
                etiqueta = " · ".join(x for x in (self.guarda(c), una_linea(c["Name"])) if x)
                l.append(f"| {ini} | {fin} | {c['Connector_Type']} | {celda(etiqueta)} |")
            l.append("\n## Diagrama\n\n```mermaid\nflowchart TD")
            for i in nodos:
                o = self.m.objetos[i]
                txt = f"{numero[i]}. {mermaid_texto(self.etiqueta_nodo(o))}"
                forma = '{{"%s"}}' if o["Object_Type"] == "Decision" else ('(["%s"])' if o["Object_Type"] in ("StateNode", "MergeNode") else '["%s"]')
                l.append(f"    n{i}" + forma % txt)
            for c in flujos:
                if c["Start_Object_ID"] in numero and c["End_Object_ID"] in numero:
                    g = self.guarda(c)
                    flecha = "-.->" if c["Connector_Type"] != "ControlFlow" else "-->"
                    l.append(f"    n{c['Start_Object_ID']} {flecha}" + (f'|"{mermaid_texto(g)}"| ' if g else " ") + f"n{c['End_Object_ID']}")
            l.append("```")
            info["ruta"] = f"actividades/{info['id']}-{slug(info['titulo'])}.md"
            escribir(self.salida / info["ruta"], "\n".join(l), self.escritos)
            info["conteo"] = (len(nodos), len(decisiones))
            if not nodos:
                self.huecos.append((info["id"], "Diagrama de actividades vacío.", "Completar el diagrama en EA."))
            if not iniciales:
                self.huecos.append((info["id"], "No tiene nodo inicial.", "Agregar el nodo inicial en EA."))
            if not info["cu"]:
                self.huecos.append((info["id"], "No hay un caso de uso con el mismo código.", "Revisar el nombre del diagrama."))

    # ----------------------------------------------------------------- secuencia
    def operandos(self, frag):
        partes = []
        for x in self.m.xref_por_guid.get(frag["ea_guid"], []):
            if x["Name"] == "Partitions":
                for m in re.finditer(r"@PAR;Name=(.*?);Size=(\d+);", x["Description"] or ""):
                    guarda = limpiar(m.group(1))
                    if guarda and not guarda.startswith("["):  # EA dibuja la guarda entre corchetes
                        guarda = f"[{guarda}]"
                    partes.append((guarda, int(m.group(2))))
        partes.reverse()  # EA 16 guarda los operandos de abajo hacia arriba; aquí van de arriba hacia abajo
        return partes

    def etiqueta_lifeline(self, oid):
        """«nombre : Clase» cuando la línea de vida tiene clasificador (anónima: «: Clase»)."""
        o = self.m.objetos.get(oid)
        if o is None or not o["Classifier"] or o["Object_Type"] == "Actor":
            return self.m.nombre(oid)
        return f"{limpiar(o['Name'])} : {self.m.nombre(o['Classifier'])}".strip()

    def exportar_secuencias(self):
        for did, info in sorted(self.ds.items(), key=lambda kv: kv[1]["id"]):
            d = info["diag"]
            pos = {x["Object_ID"]: x for x in self.m.objetos_diagrama[did]}
            objs = [self.m.objetos[i] for i in pos if i in self.m.objetos]
            lifelines = sorted([o for o in objs if o["Object_Type"] in ("Sequence", "Actor", "Object", "Class", "Interface")],
                               key=lambda o: pos[o["Object_ID"]]["RectLeft"])
            frags = [o for o in objs if o["Object_Type"] in ("InteractionFragment", "Boundary")]  # Boundary = región «try»
            refs = [o for o in objs if o["Object_Type"] == "InteractionOccurrence"]
            gate_de = {}  # Gate (MessageEndpoint) → ref en cuyo borde está
            for g in (o for o in objs if o["Object_Type"] == "MessageEndpoint"):
                pg = pos[g["Object_ID"]]
                for r in refs:
                    pr = pos[r["Object_ID"]]
                    if pr["RectLeft"] <= pg["RectLeft"] and pg["RectRight"] <= pr["RectRight"]                             and pr["RectBottom"] <= pg["RectBottom"] and pg["RectTop"] <= pr["RectTop"]:
                        gate_de[g["Object_ID"]] = f"gate «{limpiar(g['Name'])}» de ref {limpiar(r['Name'])}"
                gate_de.setdefault(g["Object_ID"], f"gate «{limpiar(g['Name'])}» del borde del diagrama")
            extremo = lambda oid: gate_de.get(oid) or self.etiqueta_lifeline(oid)
            msgs = sorted([c for c in self.m.conectores.values() if c["DiagramID"] == did and c["Connector_Type"] == "Sequence"],
                          key=lambda c: (c["SeqNo"] or 0, c["Connector_ID"]))
            def tipo_marco(f):
                if f["Object_Type"] == "Boundary":
                    return f"Boundary {f['Name']}"
                return NTYPE_FRAGMENTO.get(f["NType"], f"fragmento({f['NType']})")
            rango = {}
            for f in frags:
                p = pos[f["Object_ID"]]
                rango[f["Object_ID"]] = (p["RectTop"], p["RectBottom"])
            def fragmentos_de(y):
                res = []
                for f in frags:
                    top, bottom = rango[f["Object_ID"]]
                    if bottom <= y <= top:
                        tipo = tipo_marco(f)
                        guarda, acumulado = "", top
                        for nombre_op, alto in self.operandos(f):
                            if acumulado - alto <= y <= acumulado:
                                guarda = nombre_op
                                break
                            acumulado -= alto
                        res.append((top - bottom, f"{tipo}{(' ' + guarda) if guarda else ''}"))
                return [t for _, t in sorted(res, reverse=True)]
            l = [ENCABEZADO.format(fuente=self.fuente), f"# {info['id']} {info['titulo']}\n"]
            l.append(f"- **ID estable:** `{info['id']}` · **ea_guid:** `{d['ea_guid']}`")
            l.append(f"- **Caso de uso:** {info['cu']['id'] + ' ' + info['cu']['titulo'] if info['cu'] else '_(no hay un CU con el mismo código)_'}")
            if limpiar(d["Notes"]):
                l.append(f"\n{limpiar(d['Notes'])}")
            l.append("\n## Lifelines\n")
            l.append("| # | Lifeline | Tipo | Estereotipo | Clasificador | Nota |\n|---|---|---|---|---|---|")
            for n, o in enumerate(lifelines, 1):
                clasif = self.m.nombre(o["Classifier"]) if o["Classifier"] else ""
                l.append(f"| {n} | {celda(o['Name'])} | {o['Object_Type']} | {celda(o['Stereotype'])} | {celda(clasif)} | {celda(limpiar(o['Note'])[:160])} |")
            if refs:
                l.append("\n## Referencias (ref)\n")
                l += [f"- {una_linea(o['Name'])}" for o in refs]
            l.append("\n## Fragmentos combinados\n")
            for f in sorted(frags, key=lambda f: -rango[f["Object_ID"]][0]):
                tipo = tipo_marco(f)
                ops = " | ".join(n for n, _ in self.operandos(f))
                l.append(f"- **{tipo}** {ops} — {una_linea(f['Note'])}")
            if not frags:
                l.append("_No hay fragmentos._")
            l.append("\n## Mensajes\n")
            l.append("| # | Desde | Hacia | Mensaje | Tipo | Fragmento(s) |\n|---|---|---|---|---|---|")
            for c in msgs:
                p2 = limpiar(c["PDATA2"])
                m_params = re.search(r"paramsDlg=([^;]*)", p2)
                texto = una_linea(c["Name"]) + (f"({m_params.group(1)})" if m_params else "")
                tipo = "retorno" if (c["PDATA4"] or "") == "1" else (c["PDATA1"] or "")
                if c["SubType"] in ("New", "Delete"):
                    tipo += f" · {c['SubType'].lower()}"
                y = c["PtStartY"] or 0
                l.append(f"| {c['SeqNo']} | {celda(extremo(c['Start_Object_ID']))} | "
                         f"{celda(extremo(c['End_Object_ID']))} | "
                         f"{celda(texto)} | {celda(tipo)} | {celda(' › '.join(fragmentos_de(y)))} |")
            info["ruta"] = f"secuencia/{info['id']}-{slug(info['titulo'])}.md"
            escribir(self.salida / info["ruta"], "\n".join(l), self.escritos)
            info["conteo"] = (len(lifelines), len(msgs))
            if not msgs:
                self.huecos.append((info["id"], "Diagrama de secuencia sin mensajes.", "Completar el diagrama en EA."))

    # ----------------------------------------------------------------- dominio
    @staticmethod
    def multiplicidad(a) -> str:
        lo, hi = (a["LowerBound"] or "").strip(), (a["UpperBound"] or "").strip()
        if not lo and not hi:
            return ""
        return lo if lo == hi else f"{lo}..{hi}"

    def exportar_dominio(self):
        raices = [k for k, v in self.m.paquetes.items() if limpiar(v["Name"]) == PAQUETE_DOMINIO]
        # el paquete de dominio mas profundo (hay uno anidado dentro de otro con el mismo nombre)
        paquetes = set()
        for r in raices:
            hijos = [k for k, v in self.m.paquetes.items() if v["Parent_ID"] == r and limpiar(v["Name"]) == PAQUETE_DOMINIO]
            if not hijos:
                paquetes |= self.m.subpaquetes(r)
        clases = sorted([o for o in self.m.objetos.values() if o["Package_ID"] in paquetes and o["Object_Type"] in TIPOS_CLASIFICADOR],
                        key=lambda o: (self.m.ruta_paquete(o["Package_ID"]), limpiar(o["Name"])))
        self.clases = {o["Object_ID"]: limpiar(o["Name"]) for o in clases}
        ids = set(self.clases)
        relaciones = sorted([c for c in self.m.conectores.values() if c["Start_Object_ID"] in ids and c["End_Object_ID"] in ids
                             and c["Connector_Type"] in ("Association", "Aggregation", "Generalization", "Realisation", "Dependency")],
                            key=lambda c: (c["Connector_Type"], self.clases[c["Start_Object_ID"]], self.clases[c["End_Object_ID"]], c["Connector_ID"]))
        l = [ENCABEZADO.format(fuente=self.fuente), "# Modelo de dominio\n"]
        l.append(f"Paquete raíz: **{PAQUETE_DOMINIO}** · {len(clases)} clasificadores · {len(relaciones)} relaciones.\n")
        paquete_actual = None
        for o in clases:
            ruta = self.m.ruta_paquete(o["Package_ID"])
            if ruta != paquete_actual:
                paquete_actual = ruta
                l.append(f"\n## Paquete: {limpiar(self.m.paquetes[o['Package_ID']]['Name'])}\n\n_{ruta}_\n")
            nombre = limpiar(o["Name"])
            extras = [x for x in (o["Object_Type"] if o["Object_Type"] != "Class" else "",
                                  f"«{o['Stereotype']}»" if o["Stereotype"] else "",
                                  "abstracta" if o["Abstract"] == "1" else "") if x]
            l.append(f"### {nombre}" + (f" ({', '.join(extras)})" if extras else "") + "\n")
            if limpiar(o["Note"]):
                l.append(limpiar(o["Note"]) + "\n")
            atributos = self.m.atributos[o["Object_ID"]]
            if o["Object_Type"] == "Enumeration":
                l.append("Literales: " + (", ".join(f"`{limpiar(a['Name'])}`" for a in atributos) or "_ninguno_") + "\n")
            else:
                l.append("| Atributo | Tipo | Visibilidad | Multiplicidad | Inicial | Nota |\n|---|---|---|---|---|---|")
                l += [f"| {celda(a['Name'])} | {celda(a['Type'])} | {celda(a['Scope'])} | {celda(self.multiplicidad(a))} | "
                      f"{celda(a['Default'])} | {celda(limpiar(a['Notes'])[:120])} |" for a in atributos] or ["| _(sin atributos)_ | | | | | |"]
                l.append("")
            ops = self.m.operaciones[o["Object_ID"]]
            if ops:
                l.append("| Operación | Retorno | Visibilidad | Nota |\n|---|---|---|---|")
                for op in ops:
                    params = ", ".join(f"{limpiar(p['Name'])}: {limpiar(p['Type'])}" for p in self.m.parametros[op["OperationID"]])
                    l.append(f"| {celda(op['Name'])}({celda(params)}) | {celda(op['Type'])} | {celda(op['Scope'])} | {celda(limpiar(op['Notes'])[:120])} |")
                l.append("")
            if not atributos and not ops and o["Object_Type"] != "Interface":
                self.huecos.append((f"dominio:{nombre}", "Clase sin atributos ni operaciones.", "Completar la clase en EA o confirmar que es intencional."))
        l.append("\n## Relaciones\n")
        l.append("| Tipo | Origen | Mult. origen | Destino | Mult. destino | Rol / nombre |\n|---|---|---|---|---|---|")
        for c in relaciones:
            tipo = self.tipo_relacion(c)
            rol = " · ".join(x for x in (una_linea(c["Name"]), una_linea(c["SourceRole"]), una_linea(c["DestRole"])) if x)
            l.append(f"| {tipo} | {celda(self.clases[c['Start_Object_ID']])} | {celda(c['SourceCard'])} | "
                     f"{celda(self.clases[c['End_Object_ID']])} | {celda(c['DestCard'])} | {celda(rol)} |")
        l.append("\n## Diagrama de clases\n\n```mermaid\nclassDiagram")
        def mid(oid):
            return re.sub(r"\W", "_", unicodedata.normalize("NFKD", self.clases[oid]).encode("ascii", "ignore").decode())
        for o in clases:
            nombre = mid(o["Object_ID"])
            l.append(f"    class {nombre} {{")
            if o["Object_Type"] != "Class" or o["Stereotype"]:
                l.append(f"        <<{o['Stereotype'] or o['Object_Type']}>>")
            for a in self.m.atributos[o["Object_ID"]]:
                tipo = re.sub(r"[<>{}]", "~", limpiar(a["Type"]))
                l.append(f"        {re.sub(r'[{}]', '', limpiar(a['Name']))}" + (f" : {tipo}" if tipo else ""))
            for op in self.m.operaciones[o["Object_ID"]]:
                l.append(f"        +{re.sub(r'[{}()]', '', limpiar(op['Name']))}()")
            l.append("    }")
        flechas = {"generalización": "<|--", "realización": "<|..", "composición": "*--", "agregación": "o--",
                   "asociación": "-->", "dependencia": "..>"}
        for c in relaciones:
            tipo = self.tipo_relacion(c)
            a, b = mid(c["Start_Object_ID"]), mid(c["End_Object_ID"])
            if tipo in ("generalización", "realización"):
                a, b = b, a  # Padre <|-- Hijo
            elif tipo in ("composición", "agregación") and (c["SourceIsAggregate"] or 0) == 0:
                a, b = b, a  # el todo va a la izquierda
            card_a = f' "{c["SourceCard"]}"' if c["SourceCard"] and tipo not in ("generalización", "realización") else ""
            card_b = f'"{c["DestCard"]}" ' if c["DestCard"] and tipo not in ("generalización", "realización") else ""
            if tipo in ("composición", "agregación") and (c["SourceIsAggregate"] or 0) == 0:
                card_a, card_b = (f' "{c["DestCard"]}"' if c["DestCard"] else ""), (f'"{c["SourceCard"]}" ' if c["SourceCard"] else "")
            l.append(f"    {a}{card_a} {flechas.get(tipo, '-->')} {card_b}{b}")
        l.append("```")
        escribir(self.salida / "dominio.md", "\n".join(l), self.escritos)
        self.conteo_relaciones = len(relaciones)

    def exportar_estructural(self):
        """estructural.tsv: el modelo de dominio y los Repository en un formato que leen las pruebas
        (ModeloEstructuralTest). Columnas por fila: CLASE, PADRE, ATRIBUTO, OPERACION, ASOCIACION y LITERAL."""
        repos = {k for k, v in self.m.paquetes.items() if limpiar(v["Name"]) == "Repositories"}
        ids = set(self.clases) | {o["Object_ID"] for o in self.m.objetos.values()
                                  if o["Package_ID"] in repos and o["Object_Type"] in TIPOS_CLASIFICADOR}
        nombre = {oid: limpiar(self.m.objetos[oid]["Name"]) for oid in ids}
        sin = {r[0] for r in self.m.q("select Object_ID from t_objectproperties where Property='implementado' and Value like 'no%'")}
        attr_no = {r[0] for r in self.m.q("select ElementID from t_attributetag where Property='implementado' and VALUE like 'no%'")}
        op_no = {r[0] for r in self.m.q("select ElementID from t_operationtag where Property='implementado' and VALUE like 'no%'")}
        imp = lambda no: "no" if no else "si"
        filas = ["# Generado por scripts/ea_export.py desde " + self.fuente + ". NO EDITAR A MANO.",
                 "# tipo\tclase\t... (ver ModeloEstructuralTest)"]
        miembros_no = set()
        for oid in sorted(ids, key=lambda i: nombre[i]):
            o = self.m.objetos[oid]
            filas.append("\t".join(["CLASE", nombre[oid], o["Object_Type"], "1" if o["Abstract"] == "1" else "0", imp(oid in sin)]))
            for a in self.m.atributos[oid]:
                tipo = "LITERAL" if o["Object_Type"] == "Enumeration" else "ATRIBUTO"
                no = oid in sin or a["ID"] in attr_no
                if no:
                    miembros_no.add((nombre[oid], limpiar(a["Name"])))
                filas.append("\t".join([tipo, nombre[oid], limpiar(a["Name"]), limpiar(a["Type"]),
                                        self.multiplicidad(a) or "1", imp(no)]))
            for op in self.m.operaciones[oid]:
                params = [limpiar(p["Name"]) for p in self.m.parametros[op["OperationID"]]]
                filas.append("\t".join(["OPERACION", nombre[oid], limpiar(op["Name"]), str(len(params)), ",".join(params),
                                        imp(oid in sin or op["OperationID"] in op_no)]))
        for c in sorted(self.m.conectores.values(), key=lambda c: c["Connector_ID"]):
            s, d = c["Start_Object_ID"], c["End_Object_ID"]
            if s not in ids or d not in ids:
                continue
            if c["Connector_Type"] in ("Generalization", "Realisation"):
                filas.append("\t".join(["PADRE", nombre[s], nombre[d], imp(s in sin)]))
            elif c["Connector_Type"] in ("Association", "Aggregation"):
                extremos = []
                if c["Direction"] in ("Destination -> Source", "Bi-Directional"):
                    extremos.append((d, c["SourceRole"], s, c["SourceCard"]))
                if c["Direction"] != "Destination -> Source":
                    extremos.append((s, c["DestRole"], d, c["DestCard"]))
                for dueno, rol, destino, mult in extremos:
                    rol = limpiar(rol)
                    if rol:
                        no = dueno in sin or destino in sin or (nombre[dueno], rol) in miembros_no
                        filas.append("\t".join(["ASOCIACION", nombre[dueno], rol, nombre[destino], limpiar(mult) or "1", imp(no)]))
        escribir(self.salida / "estructural.tsv", "\n".join(filas) + "\n", self.escritos)

    @staticmethod
    def tipo_relacion(c) -> str:
        t = c["Connector_Type"]
        if t == "Generalization":
            return "generalización"
        if t == "Realisation":
            return "realización"
        if t == "Dependency":
            return "dependencia"
        if t == "Aggregation" or (c["SourceIsAggregate"] or 0) or (c["DestIsAggregate"] or 0):
            compuesta = (c["SubType"] == "Strong") or 2 in ((c["SourceIsAggregate"] or 0), (c["DestIsAggregate"] or 0))
            return "composición" if compuesta else "agregación"
        return "asociación"

    # ----------------------------------------------------------------- indice y discrepancias
    def exportar_indice(self):
        l = [ENCABEZADO.format(fuente=self.fuente), "# Índice del modelo\n"]
        l.append(f"Fuente: `{self.fuente}`\n")
        l.append("| Artefacto | Cantidad |\n|---|---|")
        l += [f"| Casos de uso | {len(self.cu)} |", f"| Actores | {len(self.actores)} |",
              f"| Clasificadores del dominio | {len(self.clases)} |", f"| Diagramas de secuencia | {len(self.ds)} |",
              f"| Diagramas de actividades | {len(self.da)} |", f"| Requisitos | {len(self.requisitos)} |"]
        l.append("\n## Actores\n")
        l += [f"- {n}" for n in sorted(self.actores.values())]
        l.append("\n## Casos de uso\n")
        l.append("| ID | Nombre | Paquete | Actores | DA | DS | Requisitos |\n|---|---|---|---|---|---|---|")
        for info in sorted(self.cu.values(), key=lambda v: v["id"]):
            l.append(f"| [{info['id']}]({info['ruta']}) | {celda(info['titulo'])} | {celda(limpiar(self.m.paquetes[info['obj']['Package_ID']]['Name']))} | "
                     f"{celda(', '.join(info['actores']))} | {' '.join(f'[{d['id']}]({d['ruta']})' for d in info['da'])} | "
                     f"{' '.join(f'[{d['id']}]({d['ruta']})' for d in info['ds'])} | {celda(', '.join(r.split()[0] for r in info['requisitos']))} |")
        l.append("\n## Diagramas de secuencia\n")
        l += [f"- [{v['id']}]({v['ruta']}) {v['titulo']} — {v['conteo'][0]} lifelines, {v['conteo'][1]} mensajes"
              for v in sorted(self.ds.values(), key=lambda v: v["id"])]
        l.append("\n## Diagramas de actividades\n")
        l += [f"- [{v['id']}]({v['ruta']}) {v['titulo']} — {v['conteo'][0]} nodos, {v['conteo'][1]} decisiones"
              for v in sorted(self.da.values(), key=lambda v: v["id"])]
        l.append("\n## Requisitos\n")
        l += [f"- **{rid}** {titulo}" for rid, titulo in sorted(self.requisitos.values())]
        l.append("\n## Clases del dominio\n")
        l.append(", ".join(f"`{n}`" for n in sorted(self.clases.values())) + "\n\nDetalle en [dominio.md](dominio.md).")
        escribir(self.salida / "indice.md", "\n".join(l), self.escritos)

    def exportar_discrepancias(self):
        ruta = self.salida / "discrepancias.md"
        previo = ruta.read_text(encoding="utf-8") if ruta.exists() else (
            "# Discrepancias del modelo\n\n"
            "Huecos o contradicciones encontrados en el modelo de EA. La sección automática la regenera "
            "`scripts/ea_export.py`; la sección manual se edita a mano (fecha, artefacto, descripción, propuesta, estado).\n\n"
            "## Registro manual\n\n| Fecha | Artefacto | Descripción | Propuesta | Estado |\n|---|---|---|---|---|\n\n")
        # numeracion de requisitos (huecos en la secuencia RF-nn)
        numeros = sorted(int(m.group(1)) for rid, _ in self.requisitos.values() if (m := re.match(r"RF-(\d+)", rid)))
        faltan = [n for n in range(numeros[0], numeros[-1] + 1) if n not in numeros] if numeros else []
        for n in faltan:
            self.huecos.append((f"RF-{n:02d}", "Falta en la numeración de requisitos funcionales.", "Confirmar si se eliminó o falta crearlo."))
        if not any(o["Object_Type"] == "Requirement" and (o["Stereotype"] or "").lower().startswith("non") for o in self.m.objetos.values()):
            self.huecos.append(("RNF", "El modelo no tiene requisitos no funcionales.", "Definir los RNF (rendimiento, seguridad, etc.) si el curso los exige."))
        auto = [MARCA_INICIO, "\n## Detectadas automáticamente\n",
                f"{len(self.huecos)} hallazgos. Se regeneran en cada exportación.\n",
                "| Artefacto | Descripción | Propuesta |\n|---|---|---|"]
        auto += [f"| {celda(a)} | {celda(d)} | {celda(p)} |" for a, d, p in sorted(set(self.huecos))]
        auto.append("\n" + MARCA_FIN)
        bloque = "\n".join(auto)
        if MARCA_INICIO in previo and MARCA_FIN in previo:
            antes = previo.split(MARCA_INICIO)[0]
            despues = previo.split(MARCA_FIN, 1)[1]
            contenido = antes + bloque + despues
        else:
            contenido = previo.rstrip() + "\n\n" + bloque + "\n"
        escribir(ruta, contenido, self.escritos)

    def limpiar_obsoletos(self):
        for carpeta in ("casos-de-uso", "secuencia", "actividades"):
            for f in (self.salida / carpeta).glob("*.md"):
                if f.resolve() not in self.escritos:
                    f.unlink()

    def ejecutar(self):
        self.catalogar()
        self.exportar_actividades()
        self.exportar_secuencias()
        self.exportar_casos_de_uso()
        self.exportar_dominio()
        self.exportar_estructural()
        self.exportar_indice()
        self.ids.guardar(self.escritos)
        self.exportar_discrepancias()
        self.limpiar_obsoletos()
        return {"casos_de_uso": len(self.cu), "actores": len(self.actores), "clases_dominio": len(self.clases),
                "relaciones_dominio": self.conteo_relaciones, "secuencia": len(self.ds), "actividades": len(self.da),
                "requisitos": len(self.requisitos), "discrepancias_auto": len(set(self.huecos))}


def main(argv=None) -> int:
    parser = argparse.ArgumentParser(description=__doc__.splitlines()[0])
    parser.add_argument("qea", type=Path, help="ruta al archivo .qea (se abre en solo lectura)")
    parser.add_argument("--salida", type=Path, default=Path("docs/modelo"), help="carpeta de salida (por defecto docs/modelo)")
    args = parser.parse_args(argv)
    if args.qea.suffix.lower() != ".qea":
        print("El archivo debe ser .qea (convierte .eap/.eapx desde EA con 'Guardar como').", file=sys.stderr)
        return 2
    if not args.qea.exists():
        print(f"No existe: {args.qea}", file=sys.stderr)
        return 2
    exportador = Exportador(Modelo(args.qea), args.salida, args.qea.name)
    resumen = exportador.ejecutar()
    for clave, valor in resumen.items():
        print(f"{clave}: {valor}")
    return 0


if __name__ == "__main__":
    sys.exit(main())

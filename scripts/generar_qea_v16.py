#!/usr/bin/env python3
"""Genera la v16 del modelo de EA (.qea) a partir de la v15 y del código actual de ChibchaWeb.

La v15 NUNCA se modifica: se copia y solo se escribe la copia. Cambios que aplica:

1. Modelo de dominio (paquetes «Modelo de Dominio» y «Repositories»): clases, atributos, operaciones, literales,
   generalizaciones y asociaciones (con multiplicidad) quedan iguales al código (`scripts/VolcarCodigo.java`).
   - Lo que el código agrega se agrega al modelo (nota «v16: agregado desde el código»).
   - Lo que el código no tiene se quita, salvo lo de los CU fuera del contrato (cláusula segunda: DIST-005…007,
     DOM-003, MIG-001…003), que se conserva con el valor etiquetado `implementado = no`.
2. Diagramas de actividades: las ramas y eventos que el programa implementa y el DA v15 no tenía (decisiones del
   equipo registradas en docs/modelo/discrepancias.md con salida «→ v16»).
3. Notas en los DA y en la raíz del modelo que explican la v16.

Uso:
    java scripts/VolcarCodigo.java app/build/classes/java/main > build/codigo-dominio.tsv
    python scripts/generar_qea_v16.py docs/modelo/fuente/<v15>.qea docs/modelo/fuente/<v16>.qea \
        --codigo build/codigo-dominio.tsv --cambios docs/modelo-v16/CAMBIOS-v16.md
"""
from __future__ import annotations

import argparse
import random
import re
import shutil
import sqlite3
import sys
import uuid
from collections import defaultdict
from pathlib import Path

# ---------------------------------------------------------------------------------------------------------- alcance
PAQUETES_DOMINIO = [166, 167, 168, 169, 170, 171, 172, 173, 174, 175]
PAQUETE_REPOSITORIOS = 176
PAQUETE_SERVICIOS = 178  # Sesion vive aquí en la v15; en el código es una entidad del dominio.
FUERA_DE_ALCANCE = {
    "Venta", "ChequeComision", "EstadoVenta", "IteradorVentas", "IteradorVentasPorEstado", "LoteMigracion",
    "RegistroMigrado", "EstadoMigracion", "IRepositorioCheques", "IRepositorioMigracion",
}
# Persistencia de contingencia (RNF, sin CU del contrato): se conserva sin implementar.
SIN_IMPLEMENTAR_CONSERVADO = {"IAlmacenContingencia"}
MIEMBROS_FUERA_DE_ALCANCE = {
    ("Distribuidor", "ventas"), ("Distribuidor", "contarVentasActivas"), ("Distribuidor", "totalizarVentasActivas"),
    ("Distribuidor", "registrarVenta"), ("Distribuidor", "obtenerVentasPorEstado"),
    ("CategoriaDistribuidor", "aplicarPorcentaje"), ("CategoriaDistribuidor", "porcentajeComision"),
    ("CategoriaDistribuidor", "umbralVentas"),
}
# Paquete destino de las clases que solo existen en el código.
PAQUETE_NUEVAS = {
    "InformeEstructura": 168, "CriterioTickets": PAQUETE_REPOSITORIOS, "AccesoDenegado": 166,
    "CatalogoIncompleto": 166, "ErrorAccesoDatos": 166, "TransicionNoPermitida": 166,
}
# Multiplicidad de las asociaciones nuevas (dueño, rol) → (multiplicidad del extremo, del otro extremo).
MULTIPLICIDAD_NUEVA = {
    ("Rol", "asignaciones"): ("1..*", "1"),
    ("AsignacionPermiso", "permiso"): ("1", "0..*"),
    ("SolicitudDominio", "dominioRegistrado"): ("0..1", "0..1"),
    ("Sesion", "usuario"): ("1", "0..*"),
}
COMPOSICIONES = {("Rol", "asignaciones")}
NOTA_AGREGADO = "v16: agregado desde el código ({clase}.java)."
NOTA_CAMBIADO = "v16: cambiado para reflejar el código ({clase}.java)."
TIPOS_JAVA = {
    "String": "String", "int": "Integer", "Integer": "Integer", "long": "Long", "Long": "Long",
    "boolean": "Boolean", "Boolean": "Boolean", "BigDecimal": "Decimal", "LocalDate": "Date",
    "LocalDateTime": "DateTime", "void": "void", "double": "Decimal", "char[]": "String",
}
EQUIVALENTES = {("Integer", "Long"), ("Long", "Integer"), ("Date", "DateTime"), ("String", "Pattern")}


def guid() -> str:
    return "{" + str(uuid.uuid4()).upper() + "}"


def decodificar(valor: bytes) -> str:
    try:
        return valor.decode("utf-8")
    except UnicodeDecodeError:
        return valor.decode("cp1252")


# ------------------------------------------------------------------------------------------------- tipos del código
def tipo_modelo(tipo_java: str) -> tuple[str, bool]:
    """Tipo del modelo y si es colección (List/Set/Collection)."""
    t = tipo_java.strip()
    coleccion = False
    m = re.fullmatch(r"(?:List|Set|Collection)<(.+)>", t)
    if m:
        t, coleccion = m.group(1), True
    m = re.fullmatch(r"Optional<(.+)>", t)
    if m:
        t = m.group(1)
    m = re.fullmatch(r"Map<.+>", t)
    if m:
        return "Map", True
    t = re.sub(r"<.*>", "", t)
    return TIPOS_JAVA.get(t, t), coleccion


class Codigo:
    """Estructura del código leída del TSV de VolcarCodigo."""

    def __init__(self, ruta: Path):
        self.clases: dict[str, dict] = {}
        for linea in ruta.read_text(encoding="utf-8").splitlines():
            p = linea.split("\t")
            if p[0] == "C":
                self.clases[p[1]] = dict(nombre=p[1], tipo=p[2], abstracta=p[3] == "true", padre=p[4],
                                         interfaces=[x for x in p[5].split(",") if x], paquete=p[6],
                                         campos=[], metodos=[], literales=[])
            elif p[0] == "L":
                self.clases[p[1]]["literales"].append(p[2])
            elif p[0] == "F":
                self.clases[p[1]]["campos"].append(dict(nombre=p[2], tipo=p[3], vis=p[4], estatico=p[5] == "true"))
            elif p[0] == "M":
                params = [tuple(x.split(":", 1)) for x in p[7].split(";") if x] if len(p) > 7 else []
                self.clases[p[1]]["metodos"].append(dict(nombre=p[2], retorno=p[3], vis=p[4], estatico=p[5] == "true",
                                                         abstracto=p[6] == "true", params=params))

    def campos_instancia(self, clase: str) -> list[dict]:
        return [f for f in self.clases[clase]["campos"] if not f["estatico"]]

    def metodos_modelables(self, clase: str) -> list[dict]:
        """Métodos que van al modelo: no privados, sin lambdas ni lectores triviales de un atributo."""
        c = self.clases[clase]
        campos = {f["nombre"] for f in c["campos"]}
        salida = []
        for m in c["metodos"]:
            if m["vis"] == "Private" or m["nombre"].startswith("lambda$"):
                continue
            if m["nombre"] in ("equals", "hashCode", "toString"):
                continue
            if not m["params"] and m["nombre"] in campos and not m["estatico"]:
                continue  # lector del atributo (el modelo no lista getters)
            salida.append(m)
        return salida


# ------------------------------------------------------------------------------------------------------ el .qea
class Qea:
    def __init__(self, ruta: Path):
        self.con = sqlite3.connect(ruta)
        self.con.text_factory = decodificar
        self.cambios: list[str] = []

    def uno(self, sql, *p):
        fila = self.con.execute(sql, p).fetchone()
        return fila[0] if fila else None

    def filas(self, sql, *p):
        return self.con.execute(sql, p).fetchall()

    def clonar(self, tabla: str, pk: str | None, donde: str, params: tuple, cambios: dict) -> int:
        """Copia una fila plantilla con los cambios indicados; devuelve el rowid nuevo."""
        cursor = self.con.execute(f"select * from {tabla} where {donde} limit 1", params)
        fila = cursor.fetchone()
        if fila is None:
            raise LookupError(f"Sin plantilla en {tabla} ({donde} {params})")
        columnas = [d[0] for d in cursor.description]
        valores = dict(zip(columnas, fila))
        if pk:
            valores.pop(pk)
        if "ea_guid" in valores and "ea_guid" not in cambios:
            valores["ea_guid"] = guid()
        valores.update(cambios)
        cols = list(valores)
        cur = self.con.execute(f"insert into {tabla} ({','.join('[' + c + ']' for c in cols)}) values ({','.join('?' * len(cols))})",
                               [valores[c] for c in cols])
        return cur.lastrowid

    # ---------------------------------------------------------------------------------------------- elementos
    def objeto(self, nombre: str, paquetes: list[int], tipos=("Class", "Interface", "Enumeration", "DataType")):
        marcas = ",".join("?" * len(paquetes))
        marcas_t = ",".join("?" * len(tipos))
        return self.uno(f"select Object_ID from t_object where Name=? and Package_ID in ({marcas}) "
                        f"and Object_Type in ({marcas_t})", nombre, *paquetes, *tipos)

    def nombre(self, oid: int) -> str:
        return self.uno("select Name from t_object where Object_ID=?", oid)

    def etiquetar(self, oid: int, propiedad: str, valor: str, nota: str = ""):
        if self.uno("select count(*) from t_objectproperties where Object_ID=? and Property=?", oid, propiedad):
            return
        self.con.execute("insert into t_objectproperties (Object_ID, Property, Value, Notes, ea_guid) "
                         "values (?,?,?,?,?)", (oid, propiedad, valor, nota, guid()))

    def etiquetar_miembro(self, tabla: str, eid: int, propiedad: str, valor: str):
        self.con.execute(f"insert into {tabla} (ElementID, Property, VALUE, NOTES, ea_guid) values (?,?,?,?,?)",
                         (eid, propiedad, valor, "", guid()))

    def agregar_nota_objeto(self, oid: int, texto: str):
        nota = self.uno("select Note from t_object where Object_ID=?", oid) or ""
        if texto not in nota:
            self.con.execute("update t_object set Note=? where Object_ID=?",
                             ((nota + "\r\n\r\n" if nota else "") + texto, oid))

    def eliminar_objeto(self, oid: int):
        for (cid,) in self.filas("select Connector_ID from t_connector where Start_Object_ID=? or End_Object_ID=?",
                                 oid, oid):
            self.eliminar_conector(cid)
        for (op,) in self.filas("select OperationID from t_operation where Object_ID=?", oid):
            self.con.execute("delete from t_operationparams where OperationID=?", (op,))
            self.con.execute("delete from t_operationtag where ElementID=?", (op,))
        for (at,) in self.filas("select ID from t_attribute where Object_ID=?", oid):
            self.con.execute("delete from t_attributetag where ElementID=?", (at,))
        for tabla in ("t_operation", "t_attribute", "t_objectproperties", "t_diagramobjects"):
            self.con.execute(f"delete from {tabla} where Object_ID=?", (oid,))
        self.con.execute("delete from t_object where Object_ID=?", (oid,))

    def eliminar_conector(self, cid: int):
        self.con.execute("delete from t_diagramlinks where ConnectorID=?", (cid,))
        self.con.execute("delete from t_connector where Connector_ID=?", (cid,))

    def diagrama_de(self, paquete: int) -> int | None:
        return self.uno("select Diagram_ID from t_diagram where Package_ID=? and Diagram_Type='Logical' "
                        "order by Diagram_ID limit 1", paquete)

    def poner_en_diagrama(self, diagrama: int, oid: int, izquierda: int, arriba: int, ancho: int, alto: int):
        secuencia = (self.uno("select max(Sequence) from t_diagramobjects where Diagram_ID=?", diagrama) or 0) + 1
        self.con.execute("insert into t_diagramobjects (Diagram_ID, Object_ID, RectTop, RectLeft, RectRight, "
                         "RectBottom, Sequence, ObjectStyle) values (?,?,?,?,?,?,?,?)",
                         (diagrama, oid, arriba, izquierda, izquierda + ancho, arriba - alto, secuencia,
                          f"DUID={random.getrandbits(32):08X};"))

    def borde_inferior(self, diagrama: int) -> int:
        return self.uno("select min(RectBottom) from t_diagramobjects where Diagram_ID=?", diagrama) or 0

    # ---------------------------------------------------------------------------------------------- conectores
    def conectar(self, tipo: str, origen: int, destino: int, **campos) -> int:
        plantilla = self.uno("select Connector_ID from t_connector where Connector_Type=? limit 1", tipo)
        base = dict(Start_Object_ID=origen, End_Object_ID=destino, Name=None, Notes=None, SourceCard=None,
                    DestCard=None, SourceRole=None, DestRole=None, PDATA1=None, PDATA2=None, DiagramID=0,
                    Stereotype=None, SubType=None)
        base.update(campos)
        cid = self.clonar("t_connector", "Connector_ID", "Connector_ID=?", (plantilla,), base)
        self.mostrar_en_diagramas(cid, origen, destino)
        return cid

    def mostrar_en_diagramas(self, cid: int, origen: int, destino: int):
        """El conector se dibuja en cada diagrama que ya muestra sus dos extremos."""
        for diagrama, estilo_o, estilo_d in self.filas(
                "select a.Diagram_ID, a.ObjectStyle, b.ObjectStyle from t_diagramobjects a join t_diagramobjects b "
                "on a.Diagram_ID=b.Diagram_ID where a.Object_ID=? and b.Object_ID=?", origen, destino):
            duid = lambda estilo: (re.search(r"DUID=([0-9A-F]+)", estilo or "") or [None, ""])[1]
            self.con.execute("insert into t_diagramlinks (DiagramID, ConnectorID, Geometry, Style, Hidden, Path) "
                             "values (?,?,?,?,0,'')", (diagrama, cid,
                                                       "SX=0;SY=0;EX=0;EY=0;EDGE=3;$LLB=;LLT=;LMT=;LMB=;LRT=;LRB=;IRHS=;ILHS=;",
                                                       f"Mode=3;Color=-1;LWidth=0;SOID={duid(estilo_o)};EOID={duid(estilo_d)};"))


# ------------------------------------------------------------------------------------- sincronización estructural
class Sincronizador:
    def __init__(self, qea: Qea, codigo: Codigo):
        self.q = qea
        self.c = codigo
        self.paquetes = PAQUETES_DOMINIO + [PAQUETE_REPOSITORIOS]
        self.ids: dict[str, int] = {}
        self.nuevas_por_paquete: dict[int, list[int]] = defaultdict(list)

    def log(self, texto: str):
        self.q.cambios.append(texto)

    def oid(self, nombre: str) -> int | None:
        if nombre in self.ids:
            return self.ids[nombre]
        oid = self.q.objeto(nombre, self.paquetes)
        if oid is None and nombre == "Sesion":
            oid = self.q.objeto(nombre, [PAQUETE_SERVICIOS])
        if oid:
            self.ids[nombre] = oid
        return oid

    def ejecutar(self):
        for nombre in self.c.clases:
            if self.oid(nombre) is None:
                self.crear_clase(nombre)
        for nombre in self.c.clases:
            self.sincronizar_clase(nombre)
        self.sincronizar_generalizaciones()
        self.sincronizar_asociaciones()
        self.quitar_clases_sin_codigo()
        self.ubicar_nuevas()

    # ------------------------------------------------------------------------------------------ clases nuevas
    def crear_clase(self, nombre: str):
        c = self.c.clases[nombre]
        paquete = PAQUETE_NUEVAS.get(nombre)
        if paquete is None:
            raise SystemExit(f"La clase {nombre} del código no tiene paquete destino en PAQUETE_NUEVAS")
        tipo_ea = {"interface": "Interface", "enum": "Enumeration", "record": "DataType"}.get(c["tipo"], "Class")
        if nombre == "InformeEstructura":
            tipo_ea = "Class"
        plantilla = self.q.uno("select Object_ID from t_object where Object_Type=? and Package_ID in (%s) limit 1"
                               % ",".join(map(str, self.paquetes)), tipo_ea)
        estereotipo = "exception" if c["padre"] == "RuntimeException" else None
        nota = NOTA_AGREGADO.format(clase=nombre)
        if estereotipo:
            nota += " Excepción del dominio (error de negocio con nombre propio, CLAUDE.md 5.6)."
        oid = self.q.clonar("t_object", "Object_ID", "Object_ID=?", (plantilla,), dict(
            Name=nombre, Package_ID=paquete, Note=nota, Stereotype=estereotipo, Abstract="1" if c["abstracta"] else "0",
            ParentID=0, Diagram_ID=0, Alias=None, Status="Implemented", Version="16"))
        self.ids[nombre] = oid
        self.nuevas_por_paquete[paquete].append(oid)
        self.log(f"Clase nueva `{nombre}` (paquete {self.q.uno('select Name from t_package where Package_ID=?', paquete)}).")

    # ------------------------------------------------------------------------------------- atributos y operaciones
    def sincronizar_clase(self, nombre: str):
        oid = self.oid(nombre)
        c = self.c.clases[nombre]
        abstracta = "1" if c["abstracta"] and c["tipo"] != "interface" else "0"
        actual = self.q.uno("select Abstract from t_object where Object_ID=?", oid)
        if c["tipo"] != "interface" and actual != abstracta:
            self.q.con.execute("update t_object set Abstract=? where Object_ID=?", (abstracta, oid))
            self.log(f"`{nombre}`: abstracta = {abstracta == '1'}.")
        if c["tipo"] == "enum":
            self.sincronizar_literales(nombre, oid)
            return
        self.sincronizar_atributos(nombre, oid)
        self.sincronizar_operaciones(nombre, oid)

    def sincronizar_literales(self, nombre: str, oid: int):
        modelo = {n: i for i, n in self.q.filas("select ID, Name from t_attribute where Object_ID=?", oid)}
        codigo = self.c.clases[nombre]["literales"]
        for literal in codigo:
            if literal not in modelo:
                self.agregar_atributo(oid, nombre, literal, nombre, "Public", "1", "1", estatico=True)
                self.log(f"`{nombre}`: literal nuevo `{literal}`.")
        for literal, aid in modelo.items():
            if literal not in codigo:
                self.quitar_atributo(aid)
                self.log(f"`{nombre}`: se quita el literal `{literal}` (no está en el código).")

    def sincronizar_atributos(self, nombre: str, oid: int):
        modelo = {n: (i, t) for i, n, t in self.q.filas("select ID, Name, Type from t_attribute where Object_ID=?", oid)}
        campos = {f["nombre"]: f for f in self.c.campos_instancia(nombre)}
        if self.c.clases[nombre]["tipo"] == "interface":
            campos = {}
        for campo, f in campos.items():
            tipo, coleccion = tipo_modelo(f["tipo"])
            if campo in modelo:
                aid, tipo_actual = modelo[campo]
                if tipo_actual != tipo and (tipo_actual, tipo) not in EQUIVALENTES:
                    self.q.con.execute("update t_attribute set Type=? where ID=?", (tipo, aid))
                    self.log(f"`{nombre}.{campo}`: tipo {tipo_actual} → {tipo}.")
                if coleccion:
                    self.q.con.execute("update t_attribute set UpperBound='*' where ID=? and UpperBound='1'", (aid,))
                continue
            self.agregar_atributo(oid, nombre, campo, tipo, f["vis"], "0" if coleccion else "1",
                                  "*" if coleccion else "1")
            self.log(f"`{nombre}`: atributo nuevo `{campo}: {tipo}{'[*]' if coleccion else ''}`.")
        for atributo, (aid, _) in modelo.items():
            if atributo in campos:
                continue
            if self.conservar(nombre, atributo):
                self.q.etiquetar_miembro("t_attributetag", aid, "implementado", "no (fuera del contrato)")
                continue
            self.quitar_atributo(aid)
            self.log(f"`{nombre}`: se quita el atributo `{atributo}` (no está en el código).")

    def agregar_atributo(self, oid, clase, nombre, tipo, visibilidad, inferior, superior, estatico=False):
        plantilla = self.q.uno("select ID from t_attribute limit 1")
        aid = self.q.clonar("t_attribute", "ID", "ID=?", (plantilla,), dict(
            Object_ID=oid, Name=nombre, Type=tipo, Scope=visibilidad if visibilidad != "Package" else "Package",
            LowerBound=inferior, UpperBound=superior, IsStatic=1 if estatico else 0, Const=0,
            Notes=NOTA_AGREGADO.format(clase=clase), Classifier="0", Default=None, Stereotype=None,
            Pos=(self.q.uno("select max(Pos) from t_attribute where Object_ID=?", oid) or 0) + 1,
            Containment="Not Specified", Derived="0", Style=None, StyleEx="volatile=0;"))
        return aid

    def quitar_atributo(self, aid):
        self.q.con.execute("delete from t_attributetag where ElementID=?", (aid,))
        self.q.con.execute("delete from t_attribute where ID=?", (aid,))

    def conservar(self, clase: str, miembro: str) -> bool:
        return (clase, miembro) in MIEMBROS_FUERA_DE_ALCANCE

    def sincronizar_operaciones(self, nombre: str, oid: int):
        modelo = defaultdict(list)
        for op_id, op_nombre in self.q.filas("select OperationID, Name from t_operation where Object_ID=?", oid):
            params = [n for (n,) in self.q.filas("select Name from t_operationparams where OperationID=? order by Pos",
                                                 op_id)]
            modelo[op_nombre].append((op_id, params))
        codigo = defaultdict(list)
        for m in self.c.metodos_modelables(nombre):
            codigo[m["nombre"]].append(m)
        for op_nombre, metodos in codigo.items():
            existentes = list(modelo.get(op_nombre, []))
            for m in metodos:
                nombres = [p[0] for p in m["params"]]
                igual = next((e for e in existentes if e[1] == nombres), None)
                if igual is None and len(existentes) == 1 and len(metodos) == 1:
                    igual = existentes[0]
                    self.reemplazar_parametros(igual[0], m)
                    self.log(f"`{nombre}.{op_nombre}`: parámetros ({', '.join(igual[1])}) → ({', '.join(nombres)}).")
                if igual is None:
                    self.agregar_operacion(oid, nombre, m)
                    self.log(f"`{nombre}`: operación nueva `{op_nombre}({', '.join(nombres)})`"
                             f"{' [' + m['vis'].lower() + ']' if m['vis'] != 'Public' else ''}.")
                    continue
                existentes.remove(igual)
                self.actualizar_operacion(igual[0], m)
            for op_id, params in existentes:  # sobrecargas del modelo que el código ya no tiene
                self.quitar_operacion(op_id)
                self.log(f"`{nombre}.{op_nombre}({', '.join(params)})`: se quita (el código tiene otra firma).")
        for op_nombre, ops in modelo.items():
            if op_nombre in codigo:
                continue
            for op_id, params in ops:
                if self.conservar(nombre, op_nombre):
                    self.q.etiquetar_miembro("t_operationtag", op_id, "implementado", "no (fuera del contrato)")
                    continue
                self.quitar_operacion(op_id)
                self.log(f"`{nombre}`: se quita la operación `{op_nombre}({', '.join(params)})` (no está en el código).")

    def agregar_operacion(self, oid, clase, m):
        plantilla = self.q.uno("select OperationID from t_operation limit 1")
        retorno, coleccion = tipo_modelo(m["retorno"])
        op = self.q.clonar("t_operation", "OperationID", "OperationID=?", (plantilla,), dict(
            Object_ID=oid, Name=m["nombre"], Type=retorno, Scope=m["vis"], IsStatic="1" if m["estatico"] else "0",
            Abstract="1" if m["abstracto"] else "0", ReturnArray="1" if coleccion else "0",
            Notes=NOTA_AGREGADO.format(clase=clase), Classifier="0", Stereotype=None, Code=None, Behaviour=None,
            Pos=(self.q.uno("select max(Pos) from t_operation where Object_ID=?", oid) or 0) + 1, StyleEx=""))
        self.insertar_parametros(op, m)

    def actualizar_operacion(self, op_id, m):
        retorno, coleccion = tipo_modelo(m["retorno"])
        actual = self.q.uno("select Type from t_operation where OperationID=?", op_id)
        if actual != retorno and (actual, retorno) not in EQUIVALENTES and not (actual == "Boolean" and retorno == "Boolean"):
            self.q.con.execute("update t_operation set Type=?, ReturnArray=? where OperationID=?",
                               (retorno, "1" if coleccion else "0", op_id))
        self.q.con.execute("update t_operation set Scope=?, IsStatic=? where OperationID=?",
                           (m["vis"], "1" if m["estatico"] else "0", op_id))

    def reemplazar_parametros(self, op_id, m):
        self.q.con.execute("delete from t_operationparams where OperationID=?", (op_id,))
        self.insertar_parametros(op_id, m)
        nota = self.q.uno("select Notes from t_operation where OperationID=?", op_id) or ""
        self.q.con.execute("update t_operation set Notes=? where OperationID=?",
                           (nota + "\r\nv16: parámetros como en el código.", op_id))

    def insertar_parametros(self, op_id, m):
        for pos, (nombre, tipo_java) in enumerate(m["params"]):
            tipo, _ = tipo_modelo(tipo_java)
            self.q.con.execute("insert into t_operationparams (OperationID, Name, Type, Pos, [Const], Kind, Classifier, "
                               "ea_guid, StyleEx) values (?,?,?,?,0,'in','0',?,'')", (op_id, nombre, tipo, pos, guid()))

    def quitar_operacion(self, op_id):
        self.q.con.execute("delete from t_operationparams where OperationID=?", (op_id,))
        self.q.con.execute("delete from t_operationtag where ElementID=?", (op_id,))
        self.q.con.execute("delete from t_operation where OperationID=?", (op_id,))

    # ------------------------------------------------------------------------------------------ generalizaciones
    def sincronizar_generalizaciones(self):
        for nombre, c in self.c.clases.items():
            oid = self.oid(nombre)
            padres = [p for p in [c["padre"]] + c["interfaces"] if p in self.c.clases]
            gens = self.q.filas("select Connector_ID, End_Object_ID from t_connector where Start_Object_ID=? "
                                "and Connector_Type in ('Generalization','Realisation')", oid)
            for cid, destino in gens:
                if self.q.nombre(destino) not in padres:
                    self.q.eliminar_conector(cid)
                    self.log(f"Se quita la generalización `{nombre}` → `{self.q.nombre(destino)}`.")
            actuales = {self.q.nombre(d) for _, d in gens}
            for padre in padres:
                if padre not in actuales:
                    tipo = "Realisation" if self.c.clases[padre]["tipo"] == "interface" and c["tipo"] != "interface" \
                        else "Generalization"
                    self.q.conectar(tipo, oid, self.oid(padre))
                    self.log(f"Generalización nueva `{nombre}` → `{padre}`.")

    # ------------------------------------------------------------------------------------------ asociaciones
    def extremos(self):
        """(cid, dueño, rol, destino, multiplicidad) de cada asociación/agregación entre clases del dominio."""
        ids = {v: k for k, v in self.ids.items()}
        salida = []
        for (cid, s, d, sc, dc, sr, dr, direccion) in self.q.filas(
                "select Connector_ID, Start_Object_ID, End_Object_ID, SourceCard, DestCard, SourceRole, DestRole, "
                "Direction from t_connector where Connector_Type in ('Association','Aggregation')"):
            if s not in ids or d not in ids:
                continue
            if direccion == "Bi-Directional":
                salida.append((cid, ids[s], dr, ids[d], dc))
                salida.append((cid, ids[d], sr, ids[s], sc))
            elif direccion == "Destination -> Source":
                salida.append((cid, ids[d], sr, ids[s], sc))
            else:
                salida.append((cid, ids[s], dr, ids[d], dc))
        return salida

    def sincronizar_asociaciones(self):
        for cid, dueno, rol, destino, multiplicidad in self.extremos():
            if dueno in FUERA_DE_ALCANCE or destino in FUERA_DE_ALCANCE or self.conservar(dueno, rol):
                continue
            if dueno not in self.c.clases:
                continue
            campos = {f["nombre"]: f for f in self.c.campos_instancia(dueno)}
            if rol not in campos:
                self.q.eliminar_conector(cid)
                self.log(f"Se quita la asociación `{dueno}.{rol}` → `{destino}` [{multiplicidad}] (no está en el código).")
                continue
            tipo, coleccion = tipo_modelo(campos[rol]["tipo"])
            muchos = (multiplicidad or "").endswith("*") or re.search(r"\.\.[2-9]", multiplicidad or "")
            if tipo != destino:
                self.log(f"AVISO `{dueno}.{rol}`: el modelo apunta a {destino} y el código a {tipo}.")
            if bool(coleccion) != bool(muchos):
                self.log(f"AVISO `{dueno}.{rol}` [{multiplicidad}]: el código {'sí' if coleccion else 'no'} es colección.")
        existentes = {(d, r) for _, d, r, _, _ in self.extremos()}
        for nombre in self.c.clases:
            for f in self.c.campos_instancia(nombre):
                tipo, coleccion = tipo_modelo(f["tipo"])
                if tipo not in self.c.clases or self.c.clases[tipo]["tipo"] == "enum" or (nombre, f["nombre"]) in existentes:
                    continue
                if self.q.uno("select Object_Type from t_object where Object_ID=?", self.oid(tipo)) == "DataType":
                    continue
                extremo, otro = MULTIPLICIDAD_NUEVA.get((nombre, f["nombre"]), ("0..*" if coleccion else "1", "0..*"))
                compuesta = (nombre, f["nombre"]) in COMPOSICIONES
                self.q.conectar("Aggregation" if compuesta else "Association",
                                self.oid(tipo) if compuesta else self.oid(nombre),
                                self.oid(nombre) if compuesta else self.oid(tipo),
                                Direction="Destination -> Source" if compuesta else "Source -> Destination",
                                SourceCard=extremo if compuesta else otro, DestCard=otro if compuesta else extremo,
                                SourceRole=f["nombre"] if compuesta else None,
                                DestRole=None if compuesta else f["nombre"],
                                SubType="Strong" if compuesta else None,
                                DestIsAggregate=2 if compuesta else 0, SourceIsAggregate=0,
                                Notes=NOTA_AGREGADO.format(clase=nombre))
                self.log(f"Asociación nueva `{nombre}.{f['nombre']}` → `{tipo}` [{extremo}].")

    # ------------------------------------------------------------------------------------------ clases sin código
    def quitar_clases_sin_codigo(self):
        marcas = ",".join(map(str, self.paquetes))
        for oid, nombre in self.q.filas(f"select Object_ID, Name from t_object where Package_ID in ({marcas}) and "
                                        "Object_Type in ('Class','Interface','Enumeration','DataType')"):
            if nombre in self.c.clases:
                continue
            if nombre in FUERA_DE_ALCANCE:
                self.q.etiquetar(oid, "implementado", "no", "CU fuera del contrato (cláusula segunda).")
                continue
            if nombre in SIN_IMPLEMENTAR_CONSERVADO:
                self.q.etiquetar(oid, "implementado", "no", "Persistencia de contingencia (RNF) sin implementar.")
                self.log(f"`{nombre}` se conserva sin implementar (persistencia de contingencia, RNF).")
                continue
            self.q.eliminar_objeto(oid)
            self.log(f"Se quita `{nombre}` (no está en el código).")

    def ubicar_nuevas(self):
        for paquete, objetos in self.nuevas_por_paquete.items():
            diagrama = self.q.diagrama_de(paquete)
            if diagrama is None:
                continue
            arriba = self.q.borde_inferior(diagrama) - 60
            for i, oid in enumerate(objetos):
                miembros = (self.q.uno("select count(*) from t_attribute where Object_ID=?", oid)
                            + self.q.uno("select count(*) from t_operation where Object_ID=?", oid))
                self.q.poner_en_diagrama(diagrama, oid, 40 + i * 300, arriba, 260, 70 + 15 * miembros)


# ------------------------------------------------------------------------------------- diagramas de actividades
class EditorDA:
    """Agrega nodos, flujos, eventos y notas a un diagrama de actividades, desplazando lo que queda debajo."""

    ANCHO, ALTO = 110, 56

    def __init__(self, qea: Qea, paquete_nombre: str):
        self.q = qea
        self.paquete = qea.uno("select Package_ID from t_package where Name=? and Parent_ID in "
                               "(select Package_ID from t_package where Parent_ID=4)", paquete_nombre)
        if self.paquete is None:
            raise SystemExit(f"No se encontró el paquete del DA {paquete_nombre}")
        self.diagrama = qea.uno("select Diagram_ID from t_diagram where Package_ID=? order by Diagram_ID limit 1",
                                self.paquete)
        self.nombre_da = paquete_nombre

    def nodo(self, nombre: str, tipo: str = "Action", indice: int = 0) -> int:
        filas = self.q.filas("select o.Object_ID from t_object o join t_diagramobjects d on d.Object_ID=o.Object_ID "
                             "where d.Diagram_ID=? and o.Name=? and o.Object_Type=? order by d.RectTop desc, o.Object_ID",
                             self.diagrama, nombre, tipo)
        if len(filas) <= indice:
            raise SystemExit(f"{self.nombre_da}: no está el nodo {tipo} «{nombre}»")
        return filas[indice][0]

    def carril(self, nombre: str) -> int:
        return self.q.uno("select o.Object_ID from t_object o join t_diagramobjects d on d.Object_ID=o.Object_ID "
                          "where d.Diagram_ID=? and o.Object_Type='ActivityPartition' and o.Name=?", self.diagrama, nombre)

    def rect(self, oid: int):
        return self.q.con.execute("select RectLeft, RectTop, RectRight, RectBottom from t_diagramobjects "
                                  "where Diagram_ID=? and Object_ID=?", (self.diagrama, oid)).fetchone()

    def abrir_espacio(self, y: int, alto: int):
        """Baja todo lo que empieza por debajo de y (las y son negativas hacia abajo) y alarga carriles y regiones."""
        self.q.con.execute("update t_diagramobjects set RectTop=RectTop-?, RectBottom=RectBottom-? where "
                           "Diagram_ID=? and RectTop<=?", (alto, alto, self.diagrama, y))
        self.q.con.execute("update t_diagramobjects set RectBottom=RectBottom-? where Diagram_ID=? and RectTop>? "
                           "and RectBottom<? and Object_ID in (select Object_ID from t_object where Object_Type in "
                           "('ActivityPartition','InterruptibleActivityRegion'))", (alto, self.diagrama, y, y))
        self.q.con.execute("update t_diagram set cy=cy+? where Diagram_ID=?", (alto, self.diagrama))

    def crear(self, tipo: str, nombre: str | None, carril: str, x: int, y: int, ancho=None, alto=None,
              ntype: int = 0, padre: int | None = None, nota: str | None = None) -> int:
        plantilla = self.q.uno("select Object_ID from t_object where Object_Type=? limit 1", tipo)
        oid = self.q.clonar("t_object", "Object_ID", "Object_ID=?", (plantilla,), dict(
            Name=nombre, Package_ID=self.paquete, ParentID=padre if padre is not None else self.carril(carril),
            Note=nota if nota is not None else "v16: agregado para reflejar el programa (ver docs/modelo-v16).",
            Stereotype=None, Diagram_ID=0, NType=ntype, Classifier=0, Alias=None, Version="16"))
        if ancho is None:
            ancho, alto = {"Decision": (100, 50), "MergeNode": (26, 34), "Event": (70, 70),
                           "StateNode": (20, 20)}.get(tipo, (self.ANCHO, self.ALTO))
        self.q.poner_en_diagrama(self.diagrama, oid, x, y, ancho, alto)
        self.ajustar_carriles()
        return oid

    def ajustar_carriles(self):
        """El carril de más a la derecha (y el diagrama) se ensancha si algún nodo nuevo quedó por fuera."""
        derecha = self.q.uno("select max(d.RectRight) from t_diagramobjects d join t_object o on o.Object_ID=d.Object_ID "
                             "where d.Diagram_ID=? and o.Object_Type<>'ActivityPartition'", self.diagrama)
        carril = self.q.con.execute("select d.Object_ID, d.RectRight from t_diagramobjects d join t_object o on "
                                    "o.Object_ID=d.Object_ID where d.Diagram_ID=? and o.Object_Type='ActivityPartition' "
                                    "order by d.RectRight desc limit 1", (self.diagrama,)).fetchone()
        if carril and derecha and derecha + 20 > carril[1]:
            self.q.con.execute("update t_diagramobjects set RectRight=? where Diagram_ID=? and Object_ID=?",
                               (derecha + 20, self.diagrama, carril[0]))
            self.q.con.execute("update t_diagram set cx=max(cx, ?) where Diagram_ID=?", (derecha + 60, self.diagrama))

    def flujo(self, origen: int, destino: int, guarda: str | None = None, tipo: str = "ControlFlow") -> int:
        return self.q.conectar(tipo, origen, destino, PDATA2=guarda, Notes=None)

    def destino_de(self, nombre_accion: str) -> int:
        """Nodo al que sigue una acción (p. ej. el Merge al que va el mensaje de error de base de datos)."""
        return self.q.uno("select End_Object_ID from t_connector where Start_Object_ID=? and "
                          "Connector_Type='ControlFlow'", self.nodo(nombre_accion))

    def quitar_flujo(self, origen: int, destino: int):
        for (cid,) in self.q.filas("select Connector_ID from t_connector where Start_Object_ID=? and End_Object_ID=? "
                                   "and Connector_Type='ControlFlow'", origen, destino):
            self.q.eliminar_conector(cid)

    def nota(self, texto: str, x: int, y: int, ancho=300, alto=90, enlazar: list[int] = ()):
        oid = self.crear("Note", None, "Sistema", x, y, ancho, alto, padre=0, nota=texto)
        for destino in enlazar:
            self.q.conectar("NoteLink", oid, destino)
        return oid


def editar_actividades(q: Qea):
    """Ramas y eventos que el programa implementa y el DA v15 no tenía («→ v16» en discrepancias.md)."""
    # DA-ACC-001 (J1, S2 = a): datos iniciales incompletos y error de base de datos cierran la aplicación.
    e = EditorDA(q, "ACC-001 Cargar Interfaz")
    cargar = e.nodo("Cargar Datos Iniciales De Empresa")
    mostrar = e.nodo("Mostrar opciones de acceso: Iniciar Sesión, Crear Perfil y Recuperar Contraseña")
    x, y, _, abajo = e.rect(cargar)
    e.abrir_espacio(abajo - 5, 260)
    decision = e.crear("Decision", "¿Datos iniciales completos?", "Sistema", x, abajo - 30)
    e.quitar_flujo(cargar, mostrar)
    e.flujo(cargar, decision)
    e.flujo(decision, mostrar, "Sí")
    incompletos = e.crear("Action", "Mostrar mensaje de datos iniciales incompletos y cerrar la aplicación", "Sistema",
                          x + 180, abajo - 100)
    e.flujo(decision, incompletos, "No")
    region = e.crear("InterruptibleActivityRegion", "Region Interrumpible", "Sistema", x - 20, y + 15, 300,
                     (y + 15) - (abajo - 10))
    evento = e.crear("Event", "Error al conectar a la base de datos", "Sistema", x + 170, y + 5, ntype=1, padre=region)
    error_bd = e.crear("Action", "Mostrar mensaje de error de base de datos y cerrar la aplicación", "Sistema",
                       x + 180, abajo - 180)
    e.flujo(evento, error_bd, tipo="InterruptFlow")
    final = e.crear("StateNode", "Final de actividad (cierre)", "Sistema", x + 225, abajo - 260, ntype=101)
    e.flujo(incompletos, final)
    e.flujo(error_bd, final)

    # DA-ACC-003 (H1, R1 = a): confirmación, clave segura y desbloqueo de la cuenta.
    e = EditorDA(q, "ACC-003 Recuperar Contraseña")
    formulario = e.nodo("Mostrar formulario de nueva contraseña con opciones: Guardar y Cancelar")
    abrir = e.nodo("Abrir el enlace de recuperación recibido")
    guardar = e.nodo('Seleccionar "Guardar"')
    actualizar = e.nodo("Actualizar contraseña en el almacén Usuario")
    exito = e.nodo("Mostrar mensaje de cambio exitoso con opción Aceptar")
    fx, fy, _, _ = e.rect(formulario)
    merge = e.crear("MergeNode", None, "Sistema", fx - 28, fy + 5)
    e.quitar_flujo(abrir, formulario)
    e.flujo(abrir, merge)
    e.flujo(merge, formulario)
    _, gy, _, gb = e.rect(guardar)
    region_actualizar = q.uno("select ParentID from t_object where Object_ID=?", actualizar)
    e.abrir_espacio(max(e.rect(region_actualizar)[1], gb - 5) + 1, 230)
    d1 = e.crear("Decision", "¿Confirmación coincide?", "Sistema", 560, gb - 20)
    d2 = e.crear("Decision", "¿Contraseña segura?", "Sistema", 560, gb - 110)
    m1 = e.crear("Action", "Mostrar mensaje de confirmación distinta con opción Aceptar", "Sistema", 760, gb - 20)
    m2 = e.crear("Action", "Mostrar mensaje de contraseña no segura con opción Aceptar", "Sistema", 760, gb - 110)
    e.quitar_flujo(guardar, actualizar)
    e.flujo(guardar, d1)
    e.flujo(d1, d2, "Sí")
    e.flujo(d1, m1, "No")
    e.flujo(d2, actualizar, "Sí")
    e.flujo(d2, m2, "No")
    e.flujo(m1, merge)
    e.flujo(m2, merge)
    ax, ay, ar, ab = e.rect(actualizar)
    e.abrir_espacio(ab - 2, 80)
    desbloquear = e.crear("Action", "Reiniciar intentos y activar la cuenta bloqueada (Desbloquear cuenta)", "Sistema",
                          ax, ab - 15, padre=region_actualizar)
    e.quitar_flujo(actualizar, exito)
    e.flujo(actualizar, desbloquear)
    e.flujo(desbloquear, exito)

    # DA-ACC-006 (P2 = a): tres intentos fallidos agotan la verificación.
    e = EditorDA(q, "ACC-006 Realizar Autenticacion en dos pasos")
    validar = e.nodo("Validar código ingresado")
    valido = e.nodo("¿Codigo valido?", "Decision")
    vx, vy, vr, vb = e.rect(validar)
    e.abrir_espacio(vb - 5, 110)
    intentos = e.crear("Decision", "¿Intentos fallidos < 3?", "Sistema", vx, vb - 25)
    agotados = e.crear("Action", "Mostrar mensaje de intentos agotados con opción Aceptar", "Sistema", vx + 170,
                       vb - 25)
    e.quitar_flujo(validar, valido)
    e.flujo(validar, intentos)
    e.flujo(intentos, valido, "Sí")
    e.flujo(intentos, agotados, "No")
    limite = e.nodo("Mostrar mensaje de límite de envíos alcanzado con opción Aceptar")
    destino_limite = q.uno("select End_Object_ID from t_connector where Start_Object_ID=? and "
                           "Connector_Type='ControlFlow'", limite)
    e.flujo(agotados, destino_limite)

    # DA-CLI-004 (U4 = a): una sola solicitud pendiente por cliente.
    e = EditorDA(q, "CLI-004 Ordenar Eliminacion Perfil Cliente")
    opcion = e.nodo("¿Opción seleccionada?", "Decision")
    registrar = e.nodo("Registrar Solicitud de Eliminación")
    rx, ry, _, rb = e.rect(registrar)
    e.abrir_espacio(ry + 5, 100)
    pendiente = e.crear("Decision", "¿Ya tiene una solicitud pendiente?", "Sistema", rx, ry + 5)
    aviso = e.crear("Action", "Mostrar mensaje de solicitud pendiente con opción Aceptar", "Sistema", rx + 170, ry + 5)
    e.quitar_flujo(opcion, registrar)
    e.flujo(opcion, pendiente, "Confirmar")
    e.flujo(pendiente, registrar, "No")
    e.flujo(pendiente, aviso, "Sí")
    e.flujo(aviso, e.destino_de("Mostrar mensaje de error de base de datos con opción Aceptar"))

    # DA-EMP-004 (V4 = a): no se elimina el propio perfil.
    e = EditorDA(q, "EMP-004 Eliminar Perfil Empleado")
    seleccionar = e.nodo('Seleccionar "Eliminar perfil"')
    eliminar = e.nodo("Eliminar perfil")
    sx, sy, _, sb = e.rect(seleccionar)
    ex, ey, _, eb = e.rect(eliminar)
    e.abrir_espacio(ey + 5, 100)
    propio = e.crear("Decision", "¿Es su propio perfil?", "Sistema", ex + 100, ey + 5)
    no_propio = e.crear("Action", "Mostrar mensaje: no puede eliminar su propio perfil, con opción Aceptar", "Sistema",
                        ex + 240, ey + 5)
    e.quitar_flujo(seleccionar, eliminar)
    e.flujo(seleccionar, propio)
    e.flujo(propio, eliminar, "No")
    e.flujo(propio, no_propio, "Sí")
    e.flujo(no_propio, e.destino_de("Mostrar mensaje de error de base de datos con opción Aceptar"))

    # DA-DOM-002 (S3): el registrador no responde (error de red).
    e = EditorDA(q, "DOM-002 Solicitar Registro de Dominio")
    enviar = e.nodo("Enviar archivo XML al registrador")
    nx, ny, nr, nb = e.rect(enviar)
    region = e.crear("InterruptibleActivityRegion", "Region Interrumpible", "Sistema", nx - 10, ny + 10, 250,
                     (ny + 10) - (nb - 10))
    e.q.con.execute("update t_object set ParentID=? where Object_ID=?", (region, enviar))
    evento = e.crear("Event", "Error de red al enviar la solicitud al registrador", "Sistema", nr + 40, ny, ntype=1,
                     padre=region)
    red = e.crear("Action", "Mostrar mensaje de error de red con opción Aceptar", "Sistema", nr + 260, ny - 70)
    e.flujo(evento, red, tipo="InterruptFlow")
    e.flujo(red, e.destino_de("Mostrar mensaje de error de base de datos con opción Aceptar"))

    # Notas: dos acciones de guardado en una transacción (G5, W1, Z1) y opciones por actor (M1).
    for paquete, perfil in (("ACC-004 Crear Perfil", "Cliente"), ("EMP-002 Crear Perfil Empleado", "Empleado"),
                            ("DIST-002 Crear Perfil Distribuidor", "Distribuidor")):
        e = EditorDA(q, paquete)
        credenciales = e.nodo("Guardar credenciales en el almacén Usuario")
        x, y, r, b = e.rect(credenciales)
        e.nota(f"v16: «Guardar credenciales» y «Guardar {perfil.lower()}» se ejecutan en una sola transacción "
               f"(IRepositorioPersonas.guardar con la cuenta en cascada): si falla la base no queda una cuenta sin "
               f"{perfil.lower()}.", r + 220, y, enlazar=[credenciales])
    e = EditorDA(q, "CLI-001 Gestionar Perfil Cliente")
    acciones = q.filas("select o.Object_ID from t_object o join t_diagramobjects d on d.Object_ID=o.Object_ID where "
                       "d.Diagram_ID=? and o.Object_Type='Action' order by d.RectTop desc limit 3", e.diagrama)
    x, y, r, b = e.rect(acciones[-1][0])
    e.nota("v16: la pantalla muestra «Modificar Perfil» y «Ordenar Eliminación» al Cliente y «Solicitudes de "
           "Eliminación» (CLI-003) al Administrador, que es el actor de cada CU (M1).", r + 200, y,
           enlazar=[acciones[-1][0]])
    q.cambios.append("DA-ACC-001: decisión «¿Datos iniciales completos?» y región con «Error al conectar a la base de "
                     "datos» (J1).")
    q.cambios.append("DA-ACC-003: decisiones «¿Confirmación coincide?» y «¿Contraseña segura?» y acción «Reiniciar "
                     "intentos y activar la cuenta bloqueada» (H1).")
    q.cambios.append("DA-ACC-006: decisión «¿Intentos fallidos < 3?» con «Mostrar mensaje de intentos agotados» (P2).")
    q.cambios.append("DA-CLI-004: decisión «¿Ya tiene una solicitud pendiente?» (K2).")
    q.cambios.append("DA-EMP-004: decisión «¿Es su propio perfil?» (Y1).")
    q.cambios.append("DA-DOM-002: evento «Error de red al enviar la solicitud al registrador» (AD3).")
    q.cambios.append("DA-ACC-004, DA-EMP-002 y DA-DIST-002: nota de la transacción única (G5, W1, Z1).")
    q.cambios.append("DA-CLI-001: nota de las opciones por actor (M1).")


def marcar_version(q: Qea, origen: str):
    nota = q.uno("select Notes from t_package where Package_ID=1") or ""
    texto = (f"v16 (generada desde {origen} y el código de ChibchaWeb con scripts/generar_qea_v16.py): el modelo de "
             "dominio, los Repository y los diagramas de actividades reflejan el programa. Detalle en "
             "docs/modelo-v16/CAMBIOS-v16.md.")
    q.con.execute("update t_package set Notes=? where Package_ID=1", ((nota + "\r\n\r\n" if nota else "") + texto,))


def main(argv=None) -> int:
    parser = argparse.ArgumentParser(description=__doc__.splitlines()[0])
    parser.add_argument("v15", type=Path)
    parser.add_argument("v16", type=Path)
    parser.add_argument("--codigo", type=Path, required=True, help="TSV de scripts/VolcarCodigo.java")
    parser.add_argument("--cambios", type=Path, help="Markdown con la lista de cambios aplicados")
    args = parser.parse_args(argv)
    if args.v15.resolve() == args.v16.resolve():
        print("La v16 debe ser un archivo distinto: la v15 no se modifica.", file=sys.stderr)
        return 2
    random.seed(16)
    shutil.copyfile(args.v15, args.v16)
    q = Qea(args.v16)
    Sincronizador(q, Codigo(args.codigo)).ejecutar()
    editar_actividades(q)
    marcar_version(q, args.v15.name)
    q.con.commit()
    q.con.execute("vacuum")
    q.con.close()
    if args.cambios:
        estructura = [c for c in q.cambios if not c.startswith("DA-")]
        actividades = [c for c in q.cambios if c.startswith("DA-")]
        args.cambios.write_text(
            "<!-- Generado por scripts/generar_qea_v16.py. NO EDITAR A MANO. -->\n\n"
            f"# Cambios de la v16 del modelo respecto de {args.v15.name}\n\n"
            "## Modelo de dominio y Repository (desde el código)\n\n"
            + "\n".join(f"- {c}" for c in estructura)
            + "\n\n## Diagramas de actividades\n\n" + "\n".join(f"- {c}" for c in actividades) + "\n",
            encoding="utf-8")
    print(f"{len(q.cambios)} cambios → {args.v16}")
    return 0


if __name__ == "__main__":
    sys.exit(main())

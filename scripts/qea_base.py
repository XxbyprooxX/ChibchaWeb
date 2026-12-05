#!/usr/bin/env python3
"""Operaciones genéricas sobre un .qea (EA 16, SQLite) para los scripts que generan versiones del modelo.

Amplía `generar_qea_v16.Qea` con lo que la v17 necesita: crear y borrar elementos completos (atributos,
operaciones, valores etiquetados, conectores, diagramas), mover elementos entre paquetes, estereotipos y
diagramas nuevos. No conoce nada de ChibchaWeb: los cambios concretos están en `generar_qea_v17.py`.
"""
from __future__ import annotations

import random
import re
from pathlib import Path

from generar_qea_v16 import Qea, guid

FECHA = "2026-12-05 00:00:00"
AUTOR = "ChibchaWeb v17"


class Modelo(Qea):
    def __init__(self, ruta: Path, version: str = "17"):
        super().__init__(ruta)
        self.version = version
        self.log: list[str] = []

    def anotar(self, seccion: str, texto: str):
        self.log.append(f"{seccion}\t{texto}")

    # ------------------------------------------------------------------------------------------------ búsqueda
    def oid(self, nombre: str, paquetes: list[int] | None = None, tipos: tuple[str, ...] | None = None,
            opcional: bool = False) -> int | None:
        sql = "select Object_ID from t_object where Name=? collate binary"
        params: list = [nombre]
        if paquetes:
            sql += f" and Package_ID in ({','.join('?' * len(paquetes))})"
            params += paquetes
        if tipos:
            sql += f" and Object_Type in ({','.join('?' * len(tipos))})"
            params += list(tipos)
        filas = self.filas(sql, *params)
        if len(filas) != 1:
            if opcional and not filas:
                return None
            raise SystemExit(f"Se esperaba un elemento «{nombre}» en {paquetes} {tipos}; hay {len(filas)}")
        return filas[0][0]

    def guid_de(self, oid: int) -> str:
        return self.uno("select ea_guid from t_object where Object_ID=?", oid)

    def paquete_de(self, oid: int) -> int:
        return self.uno("select Package_ID from t_object where Object_ID=?", oid)

    def paquete_id(self, nombre: str, padre: int) -> int:
        pid = self.uno("select Package_ID from t_package where Name=? and Parent_ID=?", nombre, padre)
        if pid is None:
            raise SystemExit(f"No existe el paquete «{nombre}» dentro de {padre}")
        return pid

    # ------------------------------------------------------------------------------------------------ creación
    def nuevo(self, nombre: str, tipo: str, paquete: int, nota: str | None = None, estereotipo: str | None = None,
              abstracta: bool = False, padre: int = 0, **extra) -> int:
        plantilla = self.uno("select Object_ID from t_object where Object_Type=? and Package_ID between 163 and 205 "
                             "order by Object_ID limit 1", tipo) or \
            self.uno("select Object_ID from t_object where Object_Type=? order by Object_ID limit 1", tipo)
        valores = dict(Name=nombre, Package_ID=paquete, Note=nota, Stereotype=estereotipo,
                       Abstract="1" if abstracta else "0", ParentID=padre, Diagram_ID=0, Alias=None,
                       Status="Proposed", Version=self.version, Author=AUTOR, CreatedDate=FECHA,
                       ModifiedDate=FECHA, Classifier=0, PDATA1=None, PDATA2=None, PDATA3=None, PDATA4=None,
                       PDATA5=None, GenFile=None, Tagged=0, NType=0)
        valores.update(extra)
        oid = self.clonar("t_object", "Object_ID", "Object_ID=?", (plantilla,), valores)
        if estereotipo:
            self.estereotipo(oid, estereotipo)
        return oid

    def atributo(self, oid: int, nombre: str, tipo: str, vis: str = "Private", estatico: bool = False,
                 nota: str | None = None, inferior: str = "1", superior: str = "1", clasificador: int = 0,
                 estereotipo: str | None = None, **extra) -> int:
        plantilla = self.uno("select ID from t_attribute order by ID limit 1")
        valores = dict(Object_ID=oid, Name=nombre, Type=tipo, Scope=vis, LowerBound=inferior, UpperBound=superior,
                       IsStatic=1 if estatico else 0, Const=0, Notes=nota, Classifier=str(clasificador),
                       Default=None, Stereotype=estereotipo, Containment="Not Specified", Derived="0", Style=None,
                       StyleEx="volatile=0;", IsCollection=0, IsOrdered=0, AllowDuplicates=0, Length=None,
                       Precision=None, Scale=None,
                       Pos=(self.uno("select max(Pos) from t_attribute where Object_ID=?", oid) or 0) + 1)
        valores.update(extra)
        return self.clonar("t_attribute", "ID", "ID=?", (plantilla,), valores)

    def operacion(self, oid: int, nombre: str, retorno: str, params: list[tuple[str, str]] = (),
                  vis: str = "Public", estatico: bool = False, abstracto: bool = False, nota: str | None = None,
                  constructor: bool = False, estereotipo: str | None = None) -> int:
        plantilla = self.uno("select OperationID from t_operation order by OperationID limit 1")
        op = self.clonar("t_operation", "OperationID", "OperationID=?", (plantilla,), dict(
            Object_ID=oid, Name=nombre, Type=retorno, Scope=vis, IsStatic="1" if estatico else "0",
            Abstract="1" if abstracto else "0", ReturnArray="0", Notes=nota, Classifier="0",
            Stereotype=estereotipo or ("create" if constructor else None), Code=None, Behaviour=None,
            Pos=(self.uno("select max(Pos) from t_operation where Object_ID=?", oid) or 0) + 1, StyleEx=""))
        for pos, (n, t) in enumerate(params):
            self.con.execute("insert into t_operationparams (OperationID, Name, Type, Pos, [Const], Kind, "
                             "Classifier, ea_guid, StyleEx) values (?,?,?,?,0,'in','0',?,'')", (op, n, t, pos, guid()))
        return op

    def etiqueta(self, oid: int, propiedad: str, valor: str, nota: str | None = None):
        self.con.execute("delete from t_objectproperties where Object_ID=? and Property=?", (oid, propiedad))
        self.con.execute("insert into t_objectproperties (Object_ID, Property, Value, Notes, ea_guid) "
                         "values (?,?,?,?,?)", (oid, propiedad, valor, nota, guid()))

    def quitar_etiqueta(self, oid: int, propiedad: str):
        self.con.execute("delete from t_objectproperties where Object_ID=? and Property=?", (oid, propiedad))

    def estereotipo(self, oid: int, nombre: str | None, conservar: bool = False):
        """Pone el estereotipo (columna y t_xref). Con conservar, el anterior queda como segundo estereotipo."""
        g = self.guid_de(oid)
        anterior = self.uno("select Stereotype from t_object where Object_ID=?", oid)
        self.con.execute("update t_object set Stereotype=? where Object_ID=?", (nombre, oid))
        self.con.execute("delete from t_xref where Client=? and Name='Stereotypes' and Type='element property'", (g,))
        if not nombre:
            return
        nombres = [nombre] + ([anterior] if conservar and anterior and anterior != nombre else [])
        texto = "".join(f"@STEREO;Name={n};@ENDSTEREO;" for n in nombres)
        self.con.execute("insert into t_xref (XrefID, Name, Type, Visibility, Partition, Description, Client, "
                         "Supplier) values (?,?,?,?,?,?,?,?)",
                         (guid(), "Stereotypes", "element property", "Public", "0", texto, g, "<none>"))

    def nota_objeto(self, oid: int, texto: str, reemplazar: bool = False):
        if reemplazar:
            self.con.execute("update t_object set Note=? where Object_ID=?", (texto, oid))
        else:
            self.agregar_nota_objeto(oid, texto)

    def nota_paquete(self, pid: int, texto: str):
        nota = self.uno("select Notes from t_package where Package_ID=?", pid) or ""
        if texto not in nota:
            nota = (nota + "\r\n\r\n" if nota else "") + texto
            self.con.execute("update t_package set Notes=? where Package_ID=?", (nota, pid))
            self.con.execute("update t_object set Note=? where Object_Type='Package' and PDATA1=?", (nota, str(pid)))

    # ------------------------------------------------------------------------------------------------ conectores
    def conectar(self, tipo: str, origen: int, destino: int, **campos) -> int:
        cid = super().conectar(tipo, origen, destino, **campos)
        estereotipo = campos.get("Stereotype")
        if estereotipo:
            g = self.uno("select ea_guid from t_connector where Connector_ID=?", cid)
            self.con.execute("insert into t_xref (XrefID, Name, Type, Visibility, Partition, Description, Client, "
                             "Supplier) values (?,?,?,?,?,?,?,?)",
                             (guid(), "Stereotypes", "connector property", "Public", "0",
                              f"@STEREO;Name={estereotipo};@ENDSTEREO;", g, "<none>"))
        return cid

    def dependencia(self, origen: int, destino: int, estereotipo: str = "use", nota: str | None = None) -> int:
        existente = self.uno("select Connector_ID from t_connector where Connector_Type='Dependency' and "
                             "Start_Object_ID=? and End_Object_ID=? and ifnull(Stereotype,'')=?",
                             origen, destino, estereotipo or "")
        if existente:
            return existente
        return self.conectar("Dependency", origen, destino, Stereotype=estereotipo, Notes=nota,
                             Direction="Source -> Destination")

    def realizacion(self, origen: int, destino: int) -> int:
        existente = self.uno("select Connector_ID from t_connector where Connector_Type='Realisation' and "
                             "Start_Object_ID=? and End_Object_ID=?", origen, destino)
        return existente or self.conectar("Realisation", origen, destino, Direction="Source -> Destination")

    def conectores(self, oid: int, tipo: str | None = None):
        sql = "select Connector_ID, Start_Object_ID, End_Object_ID from t_connector where (Start_Object_ID=? or " \
              "End_Object_ID=?)"
        params = [oid, oid]
        if tipo:
            sql += " and Connector_Type=?"
            params.append(tipo)
        return self.filas(sql, *params)

    def borrar_conector(self, cid: int):
        g = self.uno("select ea_guid from t_connector where Connector_ID=?", cid)
        self.con.execute("delete from t_connectortag where ElementID=?", (cid,))
        if g:
            self.con.execute("delete from t_xref where Client=? or Supplier=?", (g, g))
        self.eliminar_conector(cid)

    def redirigir(self, viejo: int, nuevo: int):
        """Los conectores, clasificadores (líneas de vida) y tipos que apuntaban a viejo pasan a nuevo."""
        self.con.execute("update t_connector set Start_Object_ID=? where Start_Object_ID=?", (nuevo, viejo))
        self.con.execute("update t_connector set End_Object_ID=? where End_Object_ID=?", (nuevo, viejo))
        self.con.execute("update t_object set Classifier=? where Classifier=?", (nuevo, viejo))
        self.con.execute("update t_attribute set Classifier=? where Classifier=?", (str(nuevo), str(viejo)))
        self.con.execute("update t_operationparams set Classifier=? where Classifier=?", (str(nuevo), str(viejo)))

    # ------------------------------------------------------------------------------------------------ borrado
    def borrar_objeto(self, oid: int):
        """Borra el elemento con sus miembros, hijos (pines, nodos), conectores y apariciones en diagramas."""
        for (hijo,) in self.filas("select Object_ID from t_object where ParentID=? and Object_ID<>?", oid, oid):
            self.borrar_objeto(hijo)
        g = self.guid_de(oid)
        if g is None:
            return
        for (cid, _, _) in self.conectores(oid):
            self.borrar_conector(cid)
        for (aid,) in self.filas("select ID from t_attribute where Object_ID=?", oid):
            self.borrar_atributo(aid)
        for (op,) in self.filas("select OperationID from t_operation where Object_ID=?", oid):
            self.borrar_operacion(op)
        self.con.execute("delete from t_objectproperties where Object_ID=?", (oid,))
        self.con.execute("delete from t_diagramobjects where Object_ID=?", (oid,))
        self.con.execute("delete from t_xref where Client=? or Supplier=?", (g, g))
        self.con.execute("update t_object set Classifier=0 where Classifier=?", (oid,))
        self.con.execute("delete from t_object where Object_ID=?", (oid,))

    def borrar_atributo(self, aid: int):
        g = self.uno("select ea_guid from t_attribute where ID=?", aid)
        self.con.execute("delete from t_attributetag where ElementID=?", (aid,))
        if g:
            self.con.execute("delete from t_xref where Client=?", (g,))
        self.con.execute("delete from t_attribute where ID=?", (aid,))

    def borrar_operacion(self, op: int):
        g = self.uno("select ea_guid from t_operation where OperationID=?", op)
        self.con.execute("delete from t_operationparams where OperationID=?", (op,))
        self.con.execute("delete from t_operationtag where ElementID=?", (op,))
        if g:
            self.con.execute("delete from t_xref where Client=?", (g,))
        self.con.execute("delete from t_operation where OperationID=?", (op,))

    def borrar_miembro(self, clase: int, nombre: str, tipo: str = "operacion") -> int:
        """Borra el atributo u operación (todas las sobrecargas) de nombre dado; devuelve cuántos borró."""
        if tipo == "operacion":
            filas = self.filas("select OperationID from t_operation where Object_ID=? and Name=?", clase, nombre)
            for (op,) in filas:
                self.borrar_operacion(op)
        else:
            filas = self.filas("select ID from t_attribute where Object_ID=? and Name=?", clase, nombre)
            for (aid,) in filas:
                self.borrar_atributo(aid)
        return len(filas)

    def borrar_diagrama(self, did: int):
        self.con.execute("delete from t_diagramobjects where Diagram_ID=?", (did,))
        self.con.execute("delete from t_diagramlinks where DiagramID=?", (did,))
        g = self.uno("select ea_guid from t_diagram where Diagram_ID=?", did)
        if g:
            self.con.execute("delete from t_xref where Client=?", (g,))
        self.con.execute("delete from t_diagram where Diagram_ID=?", (did,))

    def borrar_paquete(self, pid: int):
        for (hijo,) in self.filas("select Package_ID from t_package where Parent_ID=?", pid):
            self.borrar_paquete(hijo)
        for (oid,) in self.filas("select Object_ID from t_object where Package_ID=? and Object_Type<>'Package'", pid):
            self.borrar_objeto(oid)
        for (did,) in self.filas("select Diagram_ID from t_diagram where Package_ID=?", pid):
            self.borrar_diagrama(did)
        for (oid,) in self.filas("select Object_ID from t_object where Object_Type='Package' and PDATA1=?", str(pid)):
            self.borrar_objeto(oid)
        self.con.execute("delete from t_package where Package_ID=?", (pid,))

    # ------------------------------------------------------------------------------------------------ paquetes
    def nuevo_paquete(self, nombre: str, padre: int, nota: str) -> int:
        plantilla = self.uno("select Package_ID from t_package where Parent_ID=? order by Package_ID limit 1", padre) \
            or self.uno("select Package_ID from t_package where Package_ID>1 order by Package_ID limit 1")
        g = guid()
        pid = self.clonar("t_package", "Package_ID", "Package_ID=?", (plantilla,), dict(
            Name=nombre, Parent_ID=padre, Notes=nota, ea_guid=g, CreatedDate=FECHA, ModifiedDate=FECHA,
            TPos=(self.uno("select max(TPos) from t_package where Parent_ID=?", padre) or 0) + 1))
        plantilla_o = self.uno("select Object_ID from t_object where Object_Type='Package' order by Object_ID limit 1")
        self.clonar("t_object", "Object_ID", "Object_ID=?", (plantilla_o,), dict(
            Name=nombre, Package_ID=padre, Note=nota, ea_guid=g, PDATA1=str(pid), CreatedDate=FECHA,
            ModifiedDate=FECHA, Author=AUTOR, Stereotype=None, ParentID=0, Version=self.version))
        return pid

    def renombrar_paquete(self, pid: int, nombre: str):
        self.con.execute("update t_package set Name=? where Package_ID=?", (nombre, pid))
        self.con.execute("update t_object set Name=? where Object_Type='Package' and PDATA1=?", (nombre, str(pid)))

    def mover_paquete(self, pid: int, padre: int):
        self.con.execute("update t_package set Parent_ID=? where Package_ID=?", (padre, pid))
        self.con.execute("update t_object set Package_ID=? where Object_Type='Package' and PDATA1=?", (padre, str(pid)))

    def mover(self, oid: int, paquete: int):
        """Mueve el elemento y sus hijos (los hijos de EA viven en el mismo paquete que el padre)."""
        self.con.execute("update t_object set Package_ID=? where Object_ID=?", (paquete, oid))
        for (hijo,) in self.filas("select Object_ID from t_object where ParentID=?", oid):
            self.mover(hijo, paquete)

    # ------------------------------------------------------------------------------------------------ diagramas
    def nuevo_diagrama(self, paquete: int, nombre: str, nota: str, plantilla: int, tipo: str = "Logical") -> int:
        estilo = self.uno("select StyleEx from t_diagram where Diagram_ID=?", plantilla) or ""
        return self.clonar("t_diagram", "Diagram_ID", "Diagram_ID=?", (plantilla,), dict(
            Package_ID=paquete, Name=nombre, Notes=nota, ParentID=0, CreatedDate=FECHA, ModifiedDate=FECHA,
            ea_guid=guid(), Diagram_Type=tipo, StyleEx=estilo, Version=self.version, Author=AUTOR))

    def en_diagrama(self, diagrama: int, oid: int) -> bool:
        return bool(self.uno("select count(*) from t_diagramobjects where Diagram_ID=? and Object_ID=?", diagrama, oid))

    def poner(self, diagrama: int, oid: int, x: int, y: int, ancho: int, alto: int):
        """Pone el elemento en (x, y) (y negativa hacia abajo, como guarda EA) y dibuja sus conectores."""
        if self.en_diagrama(diagrama, oid):
            self.con.execute("update t_diagramobjects set RectLeft=?, RectRight=?, RectTop=?, RectBottom=? "
                             "where Diagram_ID=? and Object_ID=?", (x, x + ancho, y, y - alto, diagrama, oid))
        else:
            self.poner_en_diagrama(diagrama, oid, x, y, ancho, alto)
        self.mostrar_conectores(diagrama, oid)

    def mostrar_conectores(self, diagrama: int, oid: int, tipos=("Generalization", "Realisation", "Dependency",
                                                                 "Association", "Aggregation", "Composition",
                                                                 "NoteLink", "UseCase", "ControlFlow",
                                                                 "ObjectFlow", "InterruptFlow")):
        for cid, a, b in self.conectores(oid):
            tipo = self.uno("select Connector_Type from t_connector where Connector_ID=?", cid)
            if tipo not in tipos:
                continue
            otro = b if a == oid else a
            if self.en_diagrama(diagrama, otro) and not self.uno(
                    "select count(*) from t_diagramlinks where DiagramID=? and ConnectorID=?", diagrama, cid):
                self.mostrar_solo_en(diagrama, cid, a, b)

    def mostrar_solo_en(self, diagrama: int, cid: int, origen: int, destino: int):
        def duid(oid):
            estilo = self.uno("select ObjectStyle from t_diagramobjects where Diagram_ID=? and Object_ID=?",
                              diagrama, oid) or ""
            m = re.search(r"DUID=([0-9A-F]+)", estilo)
            return m.group(1) if m else ""
        self.con.execute("insert into t_diagramlinks (DiagramID, ConnectorID, Geometry, Style, Hidden, Path) "
                         "values (?,?,?,?,0,'')", (diagrama, cid,
                                                   "SX=0;SY=0;EX=0;EY=0;EDGE=3;$LLB=;LLT=;LMT=;LMB=;LRT=;LRB=;IRHS=;ILHS=;",
                                                   f"Mode=3;Color=-1;LWidth=0;SOID={duid(origen)};EOID={duid(destino)};"))

    def borde_inferior(self, diagrama: int) -> int:
        return self.uno("select min(RectBottom) from t_diagramobjects where Diagram_ID=?", diagrama) or 0

    def nota_en_diagrama(self, diagrama: int, paquete: int, texto: str, x: int, y: int, ancho: int = 360,
                         alto: int = 110, enlazar: list[int] = ()) -> int:
        oid = self.nuevo(None, "Note", paquete, texto)
        self.poner(diagrama, oid, x, y, ancho, alto)
        for destino in enlazar:
            cid = self.conectar("NoteLink", oid, destino)
            if not self.uno("select count(*) from t_diagramlinks where DiagramID=? and ConnectorID=?", diagrama, cid):
                self.mostrar_solo_en(diagrama, cid, oid, destino)
        return oid

    def alto_clase(self, oid: int, minimo: int = 70) -> int:
        n = (self.uno("select count(*) from t_attribute where Object_ID=?", oid) or 0) + \
            (self.uno("select count(*) from t_operation where Object_ID=?", oid) or 0)
        return max(minimo, 50 + 15 * n)


def sembrar(semilla: int = 17):
    random.seed(semilla)

#!/usr/bin/env python3
"""Rehace los 7 diagramas de secuencia del .qea como DS básicos (pedido del usuario, 2026-12-06).

Reglas (ADR-009):

- Cortos y enfocados en el flujo principal: actor → pantalla (vista) → controlador → servicio (caso de uso) →
  repositorio / objeto del dominio / sistema externo. Sin widgets Swing, DTO, mappers ni clases de apoyo.
- Líneas de vida sin símbolos: ninguna lleva estereotipo «boundary»/«control»/«entity» (EA los dibuja con círculos),
  y no hay Gates ni Endpoints. Solo rectángulos de activación.
- Cada «include» (y ACC-001 → ACC-002) es un ``ref`` a su DS con **Gates** en el borde del lado del llamador: la
  llamada termina en el Gate de entrada y el retorno sale del Gate de salida. El DS llamado (ACC-005, ACC-006) tiene
  sus Gates formales en el borde izquierdo, con los mismos nombres (``validarDatos`` / ``r: ResultadoValidacion``,
  ``verificar`` / ``d.verificado: boolean``). Los Gates van en el marco del ref o del diagrama, no en las líneas de
  vida (README v16, «ref con gates»).
- try / catch: el try es la región interrumpible; sus catch van en el marco siguiente: ``opt`` con un catch, ``alt``
  con dos o más.
- Una línea de vida por clase en cada diagrama.
- Cada mensaje es una llamada que existe en el código con el mismo nombre; los argumentos llevan los nombres de los
  parámetros del código.
- Las decisiones del código se dibujan: ``alt`` para if / else if / else y switch (también los catch que deciden lo
  que ve el usuario), ``opt`` para un if sin else y ``break`` para un if que termina el método con return.
- La región interrumpible (try) es un Boundary de EA (rectángulo) llamado «Región interrumpible», como en el ejemplo
  del profesor.

Conserva el ea_guid de cada Interaction y de cada diagrama (sus IDs DS-… no cambian). Nunca escribe sobre la v15
ni sobre el archivo de entrada.

Uso:
    python scripts/generar_ds_basicos.py <entrada.qea> <salida.qea>
"""
from __future__ import annotations

import argparse
import random
import re
import shutil
import sys
from contextlib import contextmanager
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent))
from generar_qea_v16 import Qea, guid  # noqa: E402

FECHA = "2026-12-06 12:00:00"
AUTOR = "and-CL"
REGION = "Región interrumpible"
OPERADORES = {"alt": 0, "opt": 1, "break": 2, "loop": 4}


class Linea:
    def __init__(self, oid, clase, ancho):
        self.oid, self.clase, self.ancho = oid, clase, ancho
        self.izquierda = 0
        self.arriba = -50

    @property
    def centro(self):
        return self.izquierda + self.ancho // 2


class Gate(Linea):
    """Gate (MessageEndpoint, NType 2), como lo guarda EA 16 al arrastrar un «Diagram Gate» (docs/modelo-v16/README.md):
    caja de 14 × 14 centrada en la Y del mensaje. ``x`` es el borde exterior de la caja, donde termina el mensaje."""
    LADO = 14

    def __init__(self, oid, nombre, x, caja_a_la_derecha):
        super().__init__(oid, "gate", 0)
        self.nombre, self.izquierda, self.caja_a_la_derecha = nombre, x, caja_a_la_derecha
        self.y = None


def etiqueta_gate(nombre: str) -> str:
    """«Show Labels» de EA 16: el nombre del Gate debajo de la caja."""
    return (f"LBL=CX={round(4.05 * len(nombre)) + 1}:CY=14:OX=0:OY=0:HDN=0:BLD=0:ITA=0:UND=0:CLR=-1:ALN=1:ALT=0:"
            f"ROT=0;")


class Plantillas:
    """Filas de la v17 que se copian (se leen antes de borrar los DS viejos)."""

    def __init__(self, q: Qea):
        def obj(tipo, extra=""):
            return q.uno("select o.Object_ID from t_object o join t_diagramobjects d on d.Object_ID=o.Object_ID join "
                         "t_diagram g on g.Diagram_ID=d.Diagram_ID where g.Diagram_Type='Sequence' and "
                         f"o.Object_Type=? {extra} order by o.Object_ID limit 1", tipo)

        def con(extra):
            return q.uno("select Connector_ID from t_connector where Connector_Type='Sequence' and DiagramID in "
                         "(select Diagram_ID from t_diagram where Diagram_Type='Sequence') and " + extra +
                         " order by Connector_ID limit 1")

        self.actor = obj("Actor")
        self.linea = obj("Sequence")
        self.region = obj("Boundary")
        self.fragmento = obj("InteractionFragment")
        self.ref = obj("InteractionOccurrence")
        self.llamada = con("ifnull(PDATA4,'')<>'1' and ifnull(SubType,'')=''")
        self.retorno = con("PDATA4='1'")
        self.crear = con("SubType='New'")
        if None in vars(self).values():
            raise SystemExit(f"Faltan plantillas: {vars(self)}")


class DS:
    PASO = 34
    Y_PRIMER_MENSAJE = -135
    SEPARACION_EA = 35
    CAPAS = ("MessageEndpoint", "InteractionOccurrence", "InteractionFragment", "Actor", "Sequence", "Boundary")

    def __init__(self, q: Qea, p: Plantillas, nombre: str, nota: str):
        self.q, self.p, self.nombre = q, p, nombre
        self.diagrama, self.interaccion, self.paquete = q.con.execute(
            "select Diagram_ID, ParentID, Package_ID from t_diagram where Diagram_Type='Sequence' and Name=?",
            (nombre,)).fetchone()
        q.con.execute("update t_object set Note=?, ModifiedDate=? where Object_ID=?", (nota, FECHA, self.interaccion))
        q.con.execute("update t_diagram set Notes=?, ModifiedDate=?, Version='18' where Diagram_ID=?",
                      (nota, FECHA, self.diagrama))
        self.lineas: list[Linea] = []
        self.mensajes: list[tuple] = []
        self.marcos: list[dict] = []
        self.pila: list[dict] = []
        self.refs: list[tuple] = []
        self.gates: list[Gate] = []
        self.x, self.y, self.seq = 40, -150, 0

    # ------------------------------------------------------------------ líneas de vida
    def actor(self, nombre: str) -> Linea:
        clasificador = self.q.uno("select Object_ID from t_object where Object_Type='Actor' and ParentID=0 and Name=?",
                                  nombre)
        oid = self.q.clonar("t_object", "Object_ID", "Object_ID=?", (self.p.actor,), dict(
            Name=nombre, Classifier=clasificador, Package_ID=self.paquete, ParentID=self.interaccion, Note=None,
            Stereotype=None, CreatedDate=FECHA, ModifiedDate=FECHA, Author=AUTOR))
        return self._colocar(Linea(oid, "actor:" + nombre, 90))

    def linea(self, clase: str, paquete_clase: str | None = None, nombre: str = "") -> Linea:
        if any(l.clase == clase for l in self.lineas):
            raise SystemExit(f"{self.nombre}: dos líneas de vida de {clase}")
        sql = "select o.Object_ID from t_object o join t_package p on p.Package_ID=o.Package_ID where o.Name=? " \
              "and o.Object_Type in ('Class','Interface') and ifnull(o.Stereotype,'')<>'table'"
        args = [clase]
        if paquete_clase:
            sql += " and p.Name=?"
            args.append(paquete_clase)
        filas = self.q.filas(sql, *args)
        if len(filas) != 1:
            raise SystemExit(f"{self.nombre}: la clase {clase} ({paquete_clase}) aparece {len(filas)} veces")
        oid = self.q.clonar("t_object", "Object_ID", "Object_ID=?", (self.p.linea,), dict(
            Name=nombre, Classifier=filas[0][0], Package_ID=self.paquete, ParentID=self.interaccion, Note=None,
            Stereotype=None, CreatedDate=FECHA, ModifiedDate=FECHA, Author=AUTOR))
        ll = Linea(oid, clase, max(130, 7 * len(f"{nombre}:{clase}") + 30))
        ll.clasificador = filas[0][0]
        return self._colocar(ll)

    def _colocar(self, ll: Linea) -> Linea:
        ll.izquierda = self.x
        self.x += ll.ancho + 90
        self.lineas.append(ll)
        return ll

    # ------------------------------------------------------------------ mensajes
    def _conector(self, plantilla, a, b, nombre, pdata2, retorno=False, sub=None):
        self.seq += 1
        if sub == "New":
            b.arriba = self.y + 22
            xe = b.izquierda
        else:
            xe = b.centro
        cid = self.q.clonar("t_connector", "Connector_ID", "Connector_ID=?", (plantilla,), dict(
            Name=nombre, Start_Object_ID=a.oid, End_Object_ID=b.oid, SeqNo=self.seq, DiagramID=self.diagrama,
            PtStartX=a.centro, PtEndX=xe, PtStartY=self.y, PtEndY=self.y, PDATA2=pdata2,
            PDATA4="1" if retorno else None, SubType=sub, Stereotype=None, Notes=None,
            PDATA5=f"$LLB=;LLT=;LMT=CX={min(900, 7 * len(nombre) + 40)}:CY=13:OX=0:OY=0:HDN=0:BLD=0:ITA=0:UND=0:"
                   f"CLR=-1:ALN=0:DIR=0:ROT=0;LMB=;LRT=;LRB=;IRHS=;ILHS=;"))
        self.mensajes.append((cid, a, b, self.y, nombre, retorno))
        for extremo in (a, b):
            if isinstance(extremo, Gate):  # la caja va en la Y del último mensaje que la usa
                extremo.y = self.y
        self.y -= self.PASO + (14 if sub == "New" else 0) + (10 if a is b else 0)

    def m(self, a, b, operacion, args="", ret="void", heredada=False):
        """Llamada: la operación tiene que existir en la clase de b (``heredada``: es de la superclase de Swing)."""
        if hasattr(b, "clasificador") and not heredada and not self.q.uno(
                "select count(*) from t_operation where Object_ID=? and Name=?", b.clasificador, operacion):
            raise SystemExit(f"{self.nombre}: {b.clase} no tiene la operación {operacion}")
        self._conector(self.p.llamada, a, b, operacion, f"retval={ret};params=;paramsDlg={args};")

    def evento(self, a, b, texto):
        """Acción del actor sobre la pantalla («click» …): no es una operación."""
        self._conector(self.p.llamada, a, b, texto, "retval=void;params=;paramsDlg=;")

    def r(self, a, b, texto=""):
        self._conector(self.p.retorno, a, b, texto, "retval=void;", retorno=True)

    def c(self, a, b, args=""):
        self._conector(self.p.crear, a, b, f"«create» {b.clase}", f"retval=void;params=;paramsDlg={args};", sub="New")

    # ------------------------------------------------------------------ fragmentos
    @contextmanager
    def marco(self, tipo: str, guarda: str = "", nota: str = ""):
        f = dict(tipo=tipo, arriba=self.y + 16, operandos=[[guarda, self.y + 16]], desde=len(self.mensajes),
                 nivel=len(self.pila), nota=nota)
        self.pila.append(f)
        self.y -= 30
        yield
        self.pila.pop()
        f["abajo"], f["hasta"] = self.y + 10, len(self.mensajes)
        self.y -= 16
        self.marcos.append(f)

    def operando(self, guarda: str):
        self.pila[-1]["operandos"].append([guarda, self.y + 6])
        self.y -= 22

    def _gate(self, nombre: str, x: int, caja_a_la_derecha: bool) -> Gate:
        oid = self.q.clonar("t_object", "Object_ID", "Object_ID=?", (self.p.ref,), dict(
            Object_Type="MessageEndpoint", NType=2, Name=nombre, Alias=None, Stereotype=None, Note=None, Classifier=0,
            PDATA1=None, PDATA2=None, PDATA3=None, PDATA4=None, PDATA5=None, Author="User", BorderStyle=3,
            Package_ID=self.paquete, ParentID=self.interaccion, CreatedDate=FECHA, ModifiedDate=FECHA))
        g = Gate(oid, nombre, x, caja_a_la_derecha)
        self.gates.append(g)
        return g

    MARGEN_FRONTERA = 220

    def margen_gates(self):
        """DS llamado («include»): deja espacio a la izquierda para sus Gates formales."""
        self.x += self.MARGEN_FRONTERA

    def frontera(self, nombre: str) -> Gate:
        """Gate formal en el borde izquierdo del DS llamado: por el de entrada entra la llamada y por el de salida
        sale el valor que devuelve. Lleva el mismo nombre que el Gate del ref en el DS que llama."""
        return self._gate(nombre, max(0, (round(4.05 * len(nombre)) + 1) // 2 - Gate.LADO // 2) + Gate.LADO, False)

    def ref(self, ds: str, sobre: list[Linea], llamador: Linea, operacion: str, args: str, ret: str,
            entrada: str, salida: str, a_la_derecha_de: Linea | None = None):
        """Ocurrencia de interacción («ref») hacia el DS del CU incluido, con Gates en el borde del lado del llamador:
        la llamada termina en el Gate de entrada y el retorno sale del Gate de salida (README v16, «ref con gates»).
        ``sobre``: líneas de vida que cubre el ref; vacío = el ref va a la derecha de ``a_la_derecha_de``."""
        interaccion = self.q.uno("select ParentID from t_diagram where Diagram_Type='Sequence' and Name=?", ds)
        if not interaccion:
            raise SystemExit(f"{self.nombre}: no existe el DS «{ds}»")
        if sobre:
            izq = min(l.izquierda for l in sobre) - 20
            der = max(l.izquierda + l.ancho for l in sobre) + 20
        else:
            izq = a_la_derecha_de.izquierda + a_la_derecha_de.ancho + 40
            der = izq + 7 * len(ds) + 40
            self.x = max(self.x, der + 50)
        der = max(der, izq + 160)
        if izq <= llamador.centro <= der:
            raise SystemExit(f"{self.nombre}: el llamador {llamador.clase} queda dentro del ref «{ds}»")
        izquierda = llamador.centro < izq
        borde = izq + 2 if izquierda else der - 2
        arriba = self.y + 6
        self.y -= 28
        self.m(llamador, self._gate(entrada, borde, izquierda), operacion, args, ret)
        self.r(self._gate(salida, borde, izquierda), llamador, salida)
        self.refs.append((ds, interaccion, izq, der, arriba, self.y + 10))
        self.y -= 24

    # ------------------------------------------------------------------ dibujar
    def cerrar(self):
        q, abajo = self.q, self.y - 60
        duid = lambda: f"{random.getrandbits(32):08X}"  # noqa: E731

        def poner(oid, arriba, izq, der, fondo, orden, estilo):
            q.con.execute("insert into t_diagramobjects (Diagram_ID, Object_ID, RectTop, RectLeft, RectRight, "
                          "RectBottom, Sequence, ObjectStyle) values (?,?,?,?,?,?,?,?)",
                          (self.diagrama, oid, arriba, izq, der, fondo, orden, estilo))

        for i, ll in enumerate(self.lineas):
            poner(ll.oid, ll.arriba, ll.izquierda, ll.izquierda + ll.ancho, abajo, 100 + i, f"DUID={duid()};")
        for f in self.marcos:
            usados = [x for _, a, b, *_ in self.mensajes[f["desde"]:f["hasta"]] for x in (a, b)]
            izq = min(l.izquierda for l in usados) - 30 + 8 * f["nivel"]
            der = max(l.izquierda + l.ancho for l in usados) + 30 - 8 * f["nivel"]
            for _, _, r_izq, r_der, r_arriba, r_fondo in self.refs:  # un ref dentro del marco no lo atraviesa
                if r_arriba <= f["arriba"] and r_fondo >= f["abajo"]:
                    izq, der = min(izq, r_izq - 30 + 8 * f["nivel"]), max(der, r_der + 30 - 8 * f["nivel"])
            if f["tipo"] == "region":
                oid = q.clonar("t_object", "Object_ID", "Object_ID=?", (self.p.region,), dict(
                    Name=REGION, Note=f["nota"], Package_ID=self.paquete, ParentID=self.interaccion,
                    Stereotype=None, CreatedDate=FECHA, ModifiedDate=FECHA, Author=AUTOR))
                poner(oid, f["arriba"], izq, der, f["abajo"], 20, f"DUID={duid()};ImageID=0;")
                continue
            oid = q.clonar("t_object", "Object_ID", "Object_ID=?", (self.p.fragmento,), dict(
                NType=OPERADORES[f["tipo"]], Note=f["nota"], Package_ID=self.paquete, ParentID=self.interaccion,
                Name=None, Stereotype=None, CreatedDate=FECHA, ModifiedDate=FECHA, Author=AUTOR))
            ops, partes = f["operandos"], []
            for i, (guarda, arriba) in enumerate(ops):
                fondo = ops[i + 1][1] if i + 1 < len(ops) else f["abajo"]
                partes.append(f"@PAR;Name={guarda};Size={arriba - fondo};GUID={guid()};@ENDPAR;")
            partes.reverse()  # EA 16 guarda los operandos de abajo hacia arriba
            q.con.execute("insert into t_xref (XrefID, Name, Type, Visibility, Partition, Description, Client, "
                          "Supplier) values (?, 'Partitions', 'element property', 'Public', '0', ?, ?, '<none>')",
                          (guid(), "".join(partes), q.uno("select ea_guid from t_object where Object_ID=?", oid)))
            poner(oid, f["arriba"], izq, der, f["abajo"], 20, f"InteractionFragmentDUID={duid()};")
        for g in self.gates:
            izq = g.izquierda if g.caja_a_la_derecha else g.izquierda - Gate.LADO
            poner(g.oid, g.y + Gate.LADO // 2, izq, izq + Gate.LADO, g.y - Gate.LADO // 2, 1,
                  f"DUID={duid()};" + etiqueta_gate(g.nombre))
        for ds, interaccion, izq, der, arriba, fondo in self.refs:
            oid = q.clonar("t_object", "Object_ID", "Object_ID=?", (self.p.ref,), dict(
                Name=ds, Classifier=interaccion, Package_ID=self.paquete, ParentID=self.interaccion,
                Note=f"«include»: ref al DS «{ds}».", Stereotype=None, CreatedDate=FECHA, ModifiedDate=FECHA,
                Author=AUTOR))
            poner(oid, arriba, izq, der, fondo, 10, f"DUID={duid()};")
        # EA 16 recalcula la Y de cada mensaje al abrir el DS a partir de SY (ver generar_ds_v16.py).
        anterior = None
        for cid, _, _, y, *_ in self.mensajes:
            sy = y - self.Y_PRIMER_MENSAJE if anterior is None else y - anterior + self.SEPARACION_EA
            pdata5 = q.uno("select PDATA5 from t_connector where Connector_ID=?", cid)
            q.con.execute("update t_connector set PDATA5=? where Connector_ID=?",
                          ((f"SX=0;SY={sy};" if sy else "") + pdata5, cid))
            anterior = y
        filas = q.filas("select d.Instance_ID, o.Object_Type, d.Sequence from t_diagramobjects d join t_object o on "
                        "o.Object_ID=d.Object_ID where d.Diagram_ID=?", self.diagrama)
        capa = {t: i for i, t in enumerate(self.CAPAS)}
        filas.sort(key=lambda r: (capa.get(r[1], len(self.CAPAS)), r[2], r[0]))
        for orden, (instancia, _, _) in enumerate(filas, 1):
            q.con.execute("update t_diagramobjects set Sequence=? where Instance_ID=?", (orden, instancia))
        q.con.execute("update t_diagram set cx=?, cy=? where Diagram_ID=?", (self.x + 200, -abajo + 60, self.diagrama))


# ---------------------------------------------------------------------------------------------- borrado
def borrar_contenido(q: Qea, diagramas: list[int]):
    """Borra líneas de vida, mensajes, fragmentos, regiones, Gates, ref y notas de los DS (no la Interaction ni el
    diagrama, que conservan su ea_guid)."""
    marcas = ",".join("?" * len(diagramas))
    interacciones = [r[0] for r in q.filas(f"select ParentID from t_diagram where Diagram_ID in ({marcas})",
                                           *diagramas)]
    mi = ",".join("?" * len(interacciones))
    objetos = {r[0] for r in q.filas(f"select Object_ID from t_object where ParentID in ({mi})", *interacciones)}
    objetos |= {r[0] for r in q.filas(
        f"select o.Object_ID from t_object o join t_diagramobjects d on d.Object_ID=o.Object_ID where d.Diagram_ID in "
        f"({marcas}) and o.Object_Type in ('Sequence','Actor','InteractionFragment','Boundary','MessageEndpoint',"
        f"'InteractionOccurrence','Note','Text') and o.ParentID<>0 or (d.Diagram_ID in ({marcas}) and "
        f"o.Object_Type in ('Note','Text'))", *diagramas, *diagramas)}
    objetos -= set(interacciones)
    otros = {r[0] for r in q.filas(f"select Object_ID from t_diagramobjects where Diagram_ID not in ({marcas})",
                                   *diagramas)}
    if objetos & otros:
        raise SystemExit(f"Elementos de los DS que aparecen en otros diagramas: {sorted(objetos & otros)}")
    mo = ",".join("?" * len(objetos))
    conectores = [r[0] for r in q.filas(
        f"select Connector_ID from t_connector where DiagramID in ({marcas}) or Start_Object_ID in ({mo}) or "
        f"End_Object_ID in ({mo})", *diagramas, *objetos, *objetos)]
    for cid in conectores:
        g = q.uno("select ea_guid from t_connector where Connector_ID=?", cid)
        q.con.execute("delete from t_xref where Client=?", (g,))
        q.con.execute("delete from t_connectortag where ElementID=?", (cid,))
        q.con.execute("delete from t_diagramlinks where ConnectorID=?", (cid,))
        q.con.execute("delete from t_connector where Connector_ID=?", (cid,))
    tablas = [r[0] for r in q.filas("select name from sqlite_master where type='table'")]
    con_objeto = [t for t in tablas if t != "t_object" and "Object_ID" in
                  [c[1] for c in q.con.execute(f"pragma table_info({t})")]]
    for oid in objetos:
        g = q.uno("select ea_guid from t_object where Object_ID=?", oid)
        q.con.execute("delete from t_xref where Client=?", (g,))
        for t in con_objeto:
            q.con.execute(f"delete from {t} where Object_ID=?", (oid,))
        q.con.execute("update t_object set Classifier=0 where Classifier=?", (oid,))
        q.con.execute("delete from t_object where Object_ID=?", (oid,))
    q.con.execute(f"delete from t_diagramobjects where Diagram_ID in ({marcas})", diagramas)
    q.con.execute(f"delete from t_diagramlinks where DiagramID in ({marcas})", diagramas)
    return len(objetos), len(conectores)


# ---------------------------------------------------------------------------------------------- los 7 DS
def ds_acc_001(d: DS):
    u = d.actor("Usuario")
    app = d.linea("App")
    ventana = d.linea("VentanaPrincipal")
    ctrl = d.linea("CargarInterfazControlador")
    svc = d.linea("ServicioCargarInterfaz")
    parametros = d.linea("IRepositorioParametros")
    roles = d.linea("IRepositorioRoles")
    d.m(u, app, "main", "args")
    d.c(app, ventana, "servicios")
    d.m(ventana, ventana, "mostrarAcceso")
    with d.marco("opt", "Sesion.activa()"):
        d.ref("ACC-002 Iniciar Sesion", [], ventana, "alIniciarSesion", "", "void", "alIniciarSesion",
              "alIniciarSesion", a_la_derecha_de=roles)
    d.m(app, ventana, "cargarInterfaz", ret="boolean")
    d.m(ventana, ctrl, "cargarInterfaz")
    d.m(ctrl, svc, "cargarInterfaz", ret="ResultadoCargaInterfaz")
    with d.marco("region", nota="ServicioCargarInterfaz.cargarInterfaz(): try { cargarDatosInicialesDeEmpresa(); } "
                               "catch (CatalogoIncompleto e) / catch (ErrorAccesoDatos e)."):
        d.m(svc, svc, "cargarDatosInicialesDeEmpresa")
        d.m(svc, parametros, "buscarPorCodigo", "codigo", "Optional<ParametroSistema>")
        d.r(parametros, svc, "parametro")
        d.m(svc, roles, "buscarPorCodigo", "rolCliente", "Optional<Rol>")
        d.r(roles, svc, "rol")
        d.r(svc, ctrl, "ResultadoCargaInterfaz.cargada()")
    with d.marco("alt", "catch (CatalogoIncompleto e)  FE-1"):
        d.r(svc, ctrl, "fallo(DATOS_INICIALES_INCOMPLETOS)")
        d.operando("catch (ErrorAccesoDatos e)  FE-2")
        d.r(svc, ctrl, "fallo(ERROR_CONEXION_BD)")
    with d.marco("alt", "r.codigo() == ERROR_CONEXION_BD"):
        d.r(ctrl, ventana, "throw ExcepcionBaseDatos")
        d.r(ventana, u, "«Error de base de datos»")
        d.r(ventana, app, "false")
        d.operando("r.codigo() == DATOS_INICIALES_INCOMPLETOS")
        d.r(ctrl, ventana, "throw ExcepcionNegocio")
        d.r(ventana, u, "«Datos iniciales incompletos»")
        d.r(ventana, app, "false")
        d.operando("else")
        d.r(ctrl, ventana)
        d.r(ventana, app, "true")
    with d.marco("opt", "ventana.cargarInterfaz()"):
        d.m(app, ventana, "setVisible", "true", heredada=True)  # JFrame.setVisible
        d.r(ventana, u, "opciones de acceso")


def ds_acc_002(d: DS):
    u = d.actor("Usuario")
    panel = d.linea("IniciarSesionPanel")
    ctrl = d.linea("IniciarSesionControlador")
    svc = d.linea("ServicioIniciarSesion")
    usuarios = d.linea("IRepositorioUsuarios")
    cuenta = d.linea("Usuario", "Acceso y Seguridad", "cuenta")
    ventana = d.linea("VentanaPrincipal")
    d.evento(u, panel, "«click» Ingresar")
    d.m(panel, panel, "ingresar")
    with d.marco("break", "faltaUsuario || faltaClave"):
        d.r(panel, u, "«Datos incompletos»")
    d.m(panel, ctrl, "iniciarSesion", "nombreUsuario, clave", "Usuario")
    d.m(ctrl, svc, "iniciarSesion", "nombreUsuario, credencial", "ResultadoInicioSesion")
    d.m(svc, svc, "autenticar", "nombreUsuario, credencial", "ResultadoInicioSesion")
    d.m(svc, usuarios, "buscarPorNombreUsuario", "nombreUsuario", "Optional<Usuario>")
    d.r(usuarios, svc, "encontrada")
    with d.marco("alt", "encontrada.isEmpty()  FE-1"):
        d.r(svc, ctrl, "rechazo(CREDENCIALES_INVALIDAS)")
        d.operando("rechazoPorEstado.isPresent()  FE-1")
        d.r(svc, ctrl, "rechazo(CUENTA_BLOQUEADA | CUENTA_INACTIVA | CUENTA_NO_VERIFICADA)")
        d.operando("!cuenta.verificarCredencial(credencial)  FE-1")
        d.m(svc, svc, "registrarIntentoFallido", "cuenta", "ResultadoInicioSesion")
        d.m(svc, cuenta, "registrarIntentoFallido")
        with d.marco("opt", "llegoAlMaximo"):
            d.m(svc, cuenta, "bloquear")
        d.m(svc, usuarios, "guardar", "cuenta")
        d.r(svc, ctrl, "rechazo(CREDENCIALES_INVALIDAS | CUENTA_BLOQUEADA)")
        d.operando("else  FP")
        d.m(svc, svc, "abrirSesion", "cuenta", "ResultadoInicioSesion")
        d.m(svc, cuenta, "registrarAcceso", "ahora")
        d.m(svc, usuarios, "guardar", "cuenta")
        d.r(svc, ctrl, "r (SESION_INICIADA)")
    with d.marco("alt", "r.exitoso()"):
        d.r(ctrl, panel, "usuario")
        d.m(panel, ventana, "alIniciarSesion")
        d.r(ventana, u, "ventana principal con los módulos del rol")
        d.operando("r.codigo() == ERROR_CONEXION_BD  FE-2")
        d.r(ctrl, panel, "throw ExcepcionBaseDatos")
        d.r(panel, u, "«Error de base de datos»")
        d.operando("else  FE-1")
        d.r(ctrl, panel, "throw ExcepcionNegocio")
        d.r(panel, u, "«Credenciales inválidas»")


def ds_acc_003(d: DS):
    u = d.actor("Usuario")
    panel = d.linea("RecuperarContrasenaPanel")
    ctrl = d.linea("RecuperarContrasenaControlador")
    svc = d.linea("ServicioRecuperarContrasena")
    usuarios = d.linea("IRepositorioUsuarios")
    cuenta = d.linea("Usuario", "Acceso y Seguridad", "cuenta")
    notificador = d.linea("INotificador")
    d.evento(u, panel, "«click» Enviar enlace")
    d.m(panel, panel, "enviar")
    with d.marco("break", "cuenta.valor().isEmpty()"):
        d.r(panel, u, "«Datos incompletos»")
    d.m(panel, ctrl, "solicitarRecuperacion", "correoOUsuario", "String")
    d.m(ctrl, svc, "solicitarRecuperacion", "correoOUsuario", "ResultadoRecuperacion")
    d.m(svc, usuarios, "buscarPorNombreUsuario", "buscado", "Optional<Usuario>")
    d.r(usuarios, svc, "encontrada")
    with d.marco("alt", "correo.isEmpty()"):
        d.r(svc, ctrl, "de(CUENTA_NO_ENCONTRADA)")
        d.r(ctrl, panel, "throw ExcepcionNegocio")
        d.r(panel, u, "«Cuenta no encontrada»")
        d.operando("else")
        d.m(svc, cuenta, "emitirToken", "tipo, hashCodigo, ahora, vigenciaMinutos", "TokenSeguridad")
        d.m(svc, usuarios, "guardar", "cuenta")
        d.m(svc, notificador, "enviarEnlaceRecuperacion", "correo, enlace")
        d.r(svc, ctrl, "r (ENLACE_ENVIADO)")
        d.r(ctrl, panel, "token")
        d.r(panel, u, "correo con el enlace")
    d.evento(u, panel, "«click» Guardar")
    d.m(panel, panel, "guardar")
    d.m(panel, ctrl, "cambiarContrasena", "token, nueva, confirmacion")
    d.m(ctrl, svc, "restablecerCredencial", "nombreUsuario, codigo, nueva, confirmacion", "ResultadoRecuperacion")
    with d.marco("alt", "!Objects.equals(nueva, confirmacion) || !Usuario.esCredencialSegura(nueva)"):
        d.r(svc, ctrl, "de(DATOS_NO_VALIDOS)")
        d.r(ctrl, panel, "throw ExcepcionNegocio")
        d.r(panel, u, "«Error en los datos»")
        d.operando("else")
        d.m(svc, svc, "actualizar", "nombreUsuario, codigo, nueva", "ResultadoRecuperacion")
        d.m(svc, usuarios, "buscarPorNombreUsuario", "nombreUsuario", "Optional<Usuario>")
        d.r(usuarios, svc, "encontrada")
        with d.marco("alt", "enlace.isEmpty()"):
            d.r(svc, ctrl, "de(ENLACE_NO_VALIDO)")
            d.r(ctrl, panel, "throw ExcepcionNegocio")
            d.r(panel, u, "«Error en los datos»")
            d.operando("else")
            d.m(svc, cuenta, "cambiarCredencial", "nueva, sal")
            d.m(svc, cuenta, "reiniciarIntentos")
            with d.marco("opt", "cuenta.estadoCuenta() == BLOQUEADA"):
                d.m(svc, cuenta, "activar")
            d.m(svc, usuarios, "guardar", "cuenta")
            d.r(svc, ctrl, "r (CLAVE_ACTUALIZADA)")
            d.r(ctrl, panel)
            d.r(panel, u, "«Cambio exitoso»")


def ds_acc_004(d: DS):
    u = d.actor("Usuario")
    panel = d.linea("CrearPerfilPanel")
    dialogo = d.linea("VerificacionCorreoDialog")
    ctrl = d.linea("CrearPerfilControlador")
    svc = d.linea("ServicioCrearPerfil")
    validar = d.linea("ServicioValidarDatos")
    personas = d.linea("IRepositorioPersonas")
    contingencia = d.linea("IAlmacenContingencia")
    d.evento(u, panel, "«click» Confirmar")
    d.m(panel, panel, "confirmar")
    d.m(panel, ctrl, "validar", "datos, rol, excluir", "ResultadoValidacion")
    d.m(ctrl, svc, "validarRegistro", "registro, solicitud", "ResultadoValidacion")
    d.ref("ACC-005 Validar Datos", [validar], svc, "validarDatos", "solicitud", "ResultadoValidacion",
          "validarDatos", "r: ResultadoValidacion")
    d.r(svc, ctrl, "resultado")
    d.r(ctrl, panel, "r")
    with d.marco("alt", "r.getCodigo() == ERROR_CONEXION_BD"):
        d.r(panel, u, "«Error de base de datos»")
        d.operando("!r.isValido()  FE-1")
        d.r(panel, u, "«Error en los datos»")
        d.operando("else")
        d.ref("ACC-006 Realizar Autenticacion en Dos Pasos", [dialogo], panel, "verificar",
              "padre, correo, servicio", "boolean", "verificar", "d.verificado: boolean")
        with d.marco("alt", "!verificado"):
            d.r(panel, u, "«Correo no verificado»")
            d.operando("else")
            d.m(panel, ctrl, "crearCliente", "datos", "Cliente")
            d.m(ctrl, svc, "crearPerfilCliente", "solicitud, verificacion", "ResultadoCrearPerfil")
            d.m(svc, svc, "guardar", "solicitud", "ResultadoCrearPerfil")
            d.ref("ACC-005 Validar Datos", [validar], svc, "validarDatos", "solicitud", "ResultadoValidacion",
                  "validarDatos", "r: ResultadoValidacion")
            with d.marco("region", nota="ServicioCrearPerfil.guardarCliente(cliente): try { personas.guardar(cliente); "
                                       "} catch (ErrorAccesoDatos e) { contingencia.guardarCliente(cliente); throw e; }"):
                d.m(svc, personas, "guardar", "cliente")
            with d.marco("opt", "catch (ErrorAccesoDatos e)", "Contingencia: el cliente se guarda cifrado en el "
                                                             "almacén de contingencia y se informa el error."):
                d.m(svc, contingencia, "guardarCliente", "cliente")
                d.r(svc, ctrl, "r (ERROR_CONEXION_BD)")
                d.r(ctrl, panel, "throw ExcepcionBaseDatos")
                d.r(panel, u, "«Error de base de datos»")
            d.r(svc, ctrl, "r (PERFIL_CREADO)")
            d.r(ctrl, panel, "cliente")
            d.r(panel, u, "«Registro exitoso»")


def ds_acc_005(d: DS):
    d.margen_gates()
    svc = d.linea("ServicioValidarDatos")
    personas = d.linea("IRepositorioPersonas")
    usuarios = d.linea("IRepositorioUsuarios")
    tarjeta = d.linea("TarjetaCredito", "Perfiles", "tarjeta")
    pasarela = d.linea("IPasarelaPago")
    ctrl = d.frontera("validarDatos")
    salida = d.frontera("r: ResultadoValidacion")
    d.m(ctrl, svc, "validarDatos", "solicitud", "ResultadoValidacion")
    d.m(svc, svc, "validar", "solicitud", "ResultadoValidacion")
    d.m(svc, svc, "verificarEstructura", "candidata, datos", "List<String>")
    with d.marco("break", "!erroresEstructura.isEmpty()"):
        d.r(svc, salida, "ESTRUCTURA_NO_VALIDA")
    d.m(svc, svc, "verificarNoRegistrado", "solicitud, existente", "List<String>")
    d.m(svc, personas, "existeIdentificacion", "codigoTipo, identificacion", "boolean")
    d.m(svc, personas, "existeCorreo", "correo", "boolean")
    d.m(svc, usuarios, "existeNombreUsuario", "nombreUsuario", "boolean")
    with d.marco("break", "!registrados.isEmpty()"):
        d.r(svc, salida, "DATOS_YA_REGISTRADOS")
    with d.marco("opt", "esCliente(solicitud) && datos.incluyeTarjeta"):
        d.m(svc, svc, "verificarTarjeta", "tarjeta, codigoSeguridad", "ResultadoValidacion")
        d.m(svc, tarjeta, "verificarDigitoControl", ret="boolean")
        d.m(svc, tarjeta, "verificarVigencia", "hoy", "boolean")
        d.m(svc, pasarela, "validarTarjeta", "tarjeta", "boolean")
        with d.marco("break", "!tarjeta.valido()"):
            d.r(svc, salida, "TARJETA_NO_VALIDA")
    d.r(svc, salida, "ResultadoValidacion.datosValidos()")


def ds_acc_006(d: DS):
    d.margen_gates()
    u = d.actor("Usuario")
    dialogo = d.linea("VerificacionCorreoDialog")
    ctrl = d.linea("VerificacionCorreoControlador")
    svc = d.linea("ServicioAutenticacionEnDosPasos")
    cuenta = d.linea("Usuario", "Acceso y Seguridad", "cuenta")
    token = d.linea("TokenSeguridad", nombre="token")
    notificador = d.linea("INotificador")
    d.m(d.frontera("verificar"), dialogo, "verificar", "padre, correo, servicio", "boolean")
    d.m(dialogo, dialogo, "enviar", ret="boolean")
    d.m(dialogo, ctrl, "enviarCodigo", ret="CorreoEnviado")
    d.m(ctrl, svc, "enviarCodigo", "verificacion", "ResultadoVerificacionCorreo")
    d.m(svc, cuenta, "buscarTokenVigente", "tipo, ahora", "Optional<TokenSeguridad>")
    d.r(cuenta, svc, "vigente")
    with d.marco("alt", "llegoAlLimite  FE-2"):
        d.r(svc, ctrl, "LIMITE_ENVIOS")
        d.r(ctrl, dialogo, "throw ExcepcionNegocio")
        d.r(dialogo, u, "«Límite de envíos alcanzado»")
        d.operando("else")
        d.m(svc, cuenta, "emitirToken", "tipo, hashCodigo, ahora, vigenciaMinutos", "TokenSeguridad")
        d.r(cuenta, svc, "token")
        d.m(svc, token, "registrarEnvio")
        d.m(svc, notificador, "enviarCodigoVerificacion", "correo, codigo")
        d.r(svc, ctrl, "CODIGO_ENVIADO")
        d.r(ctrl, dialogo, "correo")
        d.r(dialogo, u, "código enviado al correo")
    d.evento(u, dialogo, "«click» Verificar")
    d.m(dialogo, dialogo, "verificar")
    d.m(dialogo, ctrl, "validar", "codigo", "boolean")
    d.m(ctrl, svc, "verificarCodigo", "verificacion, codigo", "ResultadoVerificacionCorreo")
    d.m(svc, cuenta, "buscarTokenVigente", "tipo, ahora", "Optional<TokenSeguridad>")
    d.r(cuenta, svc, "vigente")
    with d.marco("alt", "vigente.isEmpty()"):
        d.r(svc, ctrl, "CODIGO_INVALIDO")
        d.operando("token.superaMaximoIntentos(maximoIntentos)")
        d.r(svc, ctrl, "INTENTOS_AGOTADOS")
        d.operando("token.coincide(codigo)  FP")
        d.m(svc, token, "marcarUsado")
        d.m(svc, cuenta, "activar")
        d.r(svc, ctrl, "CORREO_VERIFICADO")
        d.operando("else")
        d.m(svc, token, "registrarIntentoFallido")
        d.r(svc, ctrl, "CODIGO_INVALIDO")
    with d.marco("alt", "r.codigo() == INTENTOS_AGOTADOS || ERROR_DATOS"):
        d.r(ctrl, dialogo, "throw ExcepcionNegocio")
        d.r(dialogo, u, "«Código inválido» (se cierra)")
        d.operando("r.exitoso()")
        d.r(ctrl, dialogo, "true")
        d.r(dialogo, u, "correo verificado")
        d.operando("else")
        d.r(ctrl, dialogo, "false")
        d.r(dialogo, u, "«Código inválido»")
    d.r(dialogo, d.frontera("d.verificado: boolean"), "d.verificado: boolean")


def ds_cli_002(d: DS):
    c = d.actor("Cliente")
    panel = d.linea("ModificarPerfilClientePanel")
    ctrl = d.linea("ModificarPerfilClienteControlador")
    validar_ctrl = d.linea("ValidarDatosControlador")
    svc = d.linea("ServicioModificarPerfilCliente")
    usuarios = d.linea("IRepositorioUsuarios")
    personas = d.linea("IRepositorioPersonas")
    validar = d.linea("ServicioValidarDatos")
    d.evento(c, panel, "«click» Guardar")
    d.m(panel, panel, "guardar")
    d.m(panel, ctrl, "validar", "datos, rol, excluir", "ResultadoValidacion")
    d.m(ctrl, validar_ctrl, "validar", "datos, rol, excluir", "ResultadoValidacion")
    d.ref("ACC-005 Validar Datos", [validar], validar_ctrl, "validarDatos", "solicitud", "ResultadoValidacion",
          "validarDatos", "r: ResultadoValidacion")
    d.r(validar_ctrl, ctrl, "r")
    d.r(ctrl, panel, "r")
    with d.marco("break", "r.getCodigo() == ERROR_CONEXION_BD || !r.isValido()"):
        d.r(panel, c, "«Error en los datos» / «Error de base de datos»")
    d.m(panel, ctrl, "actualizarCliente", "c, d")
    d.m(ctrl, svc, "modificarPerfilCliente", "nombreUsuario, datos", "ResultadoModificacionPerfil")
    d.m(svc, usuarios, "buscarPorNombreUsuario", "nombreUsuario", "Optional<Usuario>")
    d.r(usuarios, svc, "cuenta")
    d.m(svc, personas, "buscarPorCuenta", "cuenta", "Optional<Persona>")
    d.r(personas, svc, "encontrado")
    with d.marco("alt", "encontrado.isEmpty()"):
        d.r(svc, ctrl, "PERFIL_NO_ENCONTRADO")
        d.operando("else")
        d.ref("ACC-005 Validar Datos", [validar], svc, "validarDatos", "solicitud", "ResultadoValidacion",
              "validarDatos", "r: ResultadoValidacion")
        with d.marco("alt", "!validacion.valido()"):
            d.r(svc, ctrl, "DATOS_NO_VALIDOS")
            d.operando("else")
            d.m(svc, svc, "aplicarModoDePago", "cliente, datos")
            d.m(svc, personas, "guardar", "cliente")
            d.r(svc, ctrl, "CAMBIOS_GUARDADOS")
    with d.marco("alt", "CAMBIOS_GUARDADOS"):
        d.m(ctrl, ctrl, "reflejarEnLaGui", "c, d")
        d.r(ctrl, panel)
        d.r(panel, c, "«Cambios guardados»")
        d.operando("ERROR_CONEXION_BD")
        d.r(ctrl, panel, "throw ExcepcionBaseDatos")
        d.r(panel, c, "«Error de base de datos»")
        d.operando("default")
        d.r(ctrl, panel, "throw ExcepcionNegocio")
        d.r(panel, c, "«Error en los datos»")


DIAGRAMAS = [
    ("ACC-001 Cargar Interfaz", ds_acc_001,
     "DS-ACC-001 (básico): App.main crea VentanaPrincipal y carga los datos iniciales de la empresa (parámetros y "
     "rol de cliente) antes de mostrar las opciones de acceso."),
    ("ACC-002 Iniciar Sesion", ds_acc_002,
     "DS-ACC-002 (básico), flujo principal: credenciales válidas y cuenta ACTIVA → ventana principal."),
    ("ACC-003 Recuperar Contraseña", ds_acc_003,
     "DS-ACC-003 (básico), flujo principal: envío del enlace de recuperación y cambio de la contraseña."),
    ("ACC-004 Crear Perfil", ds_acc_004,
     "DS-ACC-004 (básico): validación (ACC-005), verificación del correo (ACC-006) y creación del cliente, con la "
     "contingencia si falla la base de datos."),
    ("ACC-005 Validar Datos", ds_acc_005,
     "DS-ACC-005 (básico, «include» de ACC-004 y CLI-002), flujo principal: datos válidos y no registrados."),
    ("ACC-006 Realizar Autenticacion en Dos Pasos", ds_acc_006,
     "DS-ACC-006 (básico, «include» de ACC-004), flujo principal: envío del código y código correcto."),
    ("CLI-002 Modificar Perfil Cliente", ds_cli_002,
     "DS-CLI-002 (básico), flujo principal: datos válidos y cambios guardados."),
]


def main(argv=None) -> int:
    ap = argparse.ArgumentParser(description=__doc__, formatter_class=argparse.RawDescriptionHelpFormatter)
    ap.add_argument("entrada")
    ap.add_argument("salida")
    a = ap.parse_args(argv)
    if "v15" in a.salida or Path(a.salida).resolve() == Path(a.entrada).resolve():
        raise SystemExit("La salida no puede ser la v15 ni el archivo de entrada.")
    shutil.copyfile(a.entrada, a.salida)
    random.seed(18)
    q = Qea(Path(a.salida))
    plantillas = Plantillas(q)
    # Las plantillas se copian a filas propias antes de borrar los DS viejos.
    copias = {}
    for campo in ("actor", "linea", "region", "fragmento", "ref"):
        copias[campo] = q.clonar("t_object", "Object_ID", "Object_ID=?", (getattr(plantillas, campo),),
                                 dict(ParentID=0, Package_ID=0))
    for campo in ("llamada", "retorno", "crear"):
        copias[campo] = q.clonar("t_connector", "Connector_ID", "Connector_ID=?", (getattr(plantillas, campo),),
                                 dict(DiagramID=0, Start_Object_ID=0, End_Object_ID=0))
    ids = [q.uno("select Diagram_ID from t_diagram where Diagram_Type='Sequence' and Name=?", n)
           for n, _, _ in DIAGRAMAS]
    borrados = borrar_contenido(q, ids)
    vars(plantillas).update(copias)
    for nombre, dibujar, nota in DIAGRAMAS:
        d = DS(q, plantillas, nombre, nota)
        dibujar(d)
        d.cerrar()
        print(f"{nombre}: {len(d.lineas)} líneas de vida, {len(d.mensajes)} mensajes, {len(d.marcos)} fragmentos")
    for campo in ("actor", "linea", "region", "fragmento", "ref"):
        q.con.execute("delete from t_object where Object_ID=?", (copias[campo],))
    for campo in ("llamada", "retorno", "crear"):
        q.con.execute("delete from t_connector where Connector_ID=?", (copias[campo],))
    estereotipadas = q.uno("select count(*) from t_object o join t_diagramobjects d on d.Object_ID=o.Object_ID "
                           "join t_diagram g on g.Diagram_ID=d.Diagram_ID where g.Diagram_Type='Sequence' and "
                           "ifnull(o.Stereotype,'')<>''")
    if estereotipadas:
        raise SystemExit(f"Quedan {estereotipadas} líneas de vida con estereotipo (símbolo)")
    q.con.commit()
    if q.uno("pragma integrity_check") != "ok":
        raise SystemExit("integrity_check falló")
    print(f"Borrados de los DS anteriores: {borrados[0]} elementos y {borrados[1]} mensajes. Salida: {a.salida}")
    return 0


if __name__ == "__main__":
    sys.exit(main())

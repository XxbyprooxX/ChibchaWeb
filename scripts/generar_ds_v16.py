#!/usr/bin/env python3
"""Dibuja en el .qea v16 los diagramas de secuencia tomados del código (ADR-006) y las clases que necesitan.

Reglas acordadas con el equipo (hilo «Modelar diagramas de secuencia en el QEA», 2026-12-02):

- DS-ACC-001 Cargar Interfaz es el diagrama base («Iniciar aplicación»): ahí se ejemplifican («create») los widgets
  Swing y sus contenedores hasta ``ventana.setVisible(true)``. Los demás DS reutilizan esas líneas de vida (el mismo
  elemento de EA), por eso EA las muestra *from «ACC-001 Cargar Interfaz»*.
- Solo contenedores en el camino del JFrame a un widget interactivo, y widgets interactivos; sin layouts ni JLabel,
  sin llamadas cosméticas (setFont, setOpaque, setBorder...).
- Ejemplificar antes de usar: todo objeto que recibe un mensaje tiene antes su «create» (o viene de ACC-001, o lo
  devuelve un repositorio, que lo ejemplifica Hibernate: se anota).
- Las líneas de vida se enlazan a su clase del modelo. Las clases de la vista, el controlador, los interactores y las
  de Swing («library») se agregan al modelo leyendo el código fuente (``scripts/fuente_java.py``).
- Los widgets se tipan con la clase del código (``Boton``), que generaliza a la de Swing (``JButton``).
- El evento del widget llega directo al método del panel (sin línea de vida ActionListener).

La v15 no se toca. El script trabaja sobre el .qea de entrada y escribe el de salida (pueden ser el mismo archivo).

Uso:
    python scripts/generar_ds_v16.py <entrada.qea> <salida.qea>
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
from fuente_java import leer_clase  # noqa: E402
from generar_qea_v16 import Qea, guid  # noqa: E402

RAIZ_CODIGO = Path("app/src/main/java/edu/udistrital/ChibchaWeb")
AUTOR = "and-CL"
FECHA = "2026-12-02 12:00:00"
NOTA_CLASE = "v16: agregada desde el código ({archivo}) para tipar las líneas de vida de los diagramas de secuencia."

# Paquetes que ya existen en la v16.
PAQ_ESTRUCTURAL = 163
PAQ_CAPA_SERVICIOS = 177
PAQ_DTO = 181
PAQ_SECUENCIA = 189
ACTOR_USUARIO = 2

# Clases del código que se agregan al modelo: (ruta relativa, paquete destino lógico).
CLASES_CODIGO = [
    ("App.java", "aplicacion"),
    ("vista/principal/VentanaPrincipal.java", "vista"),
    ("vista/principal/PanelAcceso.java", "vista"),
    ("vista/principal/ManejadorErroresInesperados.java", "vista"),
    ("vista/vistas/acceso/MarcoAcceso.java", "vista"),
    ("vista/vistas/acceso/InicioAccesoPanel.java", "vista"),
    ("vista/vistas/acceso/IniciarSesionPanel.java", "vista"),
    ("vista/vistas/acceso/CrearPerfilPanel.java", "vista"),
    ("vista/vistas/acceso/RecuperarContrasenaPanel.java", "vista"),
    ("vista/componentes/Boton.java", "vista"),
    ("vista/componentes/CampoTexto.java", "vista"),
    ("vista/componentes/CampoClave.java", "vista"),
    ("vista/componentes/PanelTarjeta.java", "vista"),
    ("vista/componentes/PanelDesplazable.java", "vista"),
    ("vista/componentes/EncabezadoVista.java", "vista"),
    ("vista/componentes/FormularioPerfil.java", "vista"),
    ("vista/componentes/FormularioBuilder.java", "vista"),
    ("vista/componentes/Componentes.java", "vista"),
    ("vista/componentes/Mensajes.java", "vista"),
    ("vista/tema/Tema.java", "vista"),
    ("controlador/puertos/ServiciosPresentacion.java", "controlador"),
    ("controlador/ServiciosConCasosDeUso.java", "controlador"),
    ("controlador/simulado/ServiciosSimulados.java", "controlador"),
    ("controlador/puertos/PuertoCatalogos.java", "controlador"),
    ("controlador/simulado/servicio/AlmacenSimulado.java", "controlador"),
    ("controlador/puertos/PuertoCargarInterfaz.java", "controlador"),
    ("controlador/CargarInterfazControlador.java", "controlador"),
    ("controlador/puertos/PuertoIniciarSesion.java", "controlador"),
    ("controlador/puertos/PuertoCrearPerfil.java", "controlador"),
    ("controlador/CrearPerfilControlador.java", "controlador"),
    ("controlador/puertos/PuertoRecuperarContrasena.java", "controlador"),
    ("controlador/RecuperarContrasenaControlador.java", "controlador"),
    ("controlador/simulado/servicio/Sesion.java", "controlador"),
    ("controlador/simulado/servicio/ExcepcionBaseDatos.java", "controlador"),
    ("controlador/simulado/servicio/ExcepcionNegocio.java", "controlador"),
    ("modelo/servicios/usecases/CargarInterfaz.java", "casos_de_uso"),
    ("modelo/servicios/usecases/LectorParametros.java", "casos_de_uso"),
    ("modelo/servicios/dto/ResultadoCargaInterfaz.java", "dto"),
    ("modelo/servicios/dto/CodigoCargaInterfaz.java", "dto"),
]
ESTEREOTIPOS = {"App": "composition root", "Componentes": "utility", "Mensajes": "utility", "Tema": "utility",
                "ManejadorErroresInesperados": "utility", "LectorParametros": "utility", "Sesion": "utility"}

# Clases de Java (Swing y java.lang) como «library»: (nombre, padre, nota).
BIBLIOTECA = [
    ("Exception", None, "java.lang.Exception"),
    ("RuntimeException", "Exception", "java.lang.RuntimeException"),
    ("System", None, "java.lang.System"),
    ("JComponent", None, "javax.swing.JComponent"),
    ("JFrame", None, "javax.swing.JFrame"),
    ("JPanel", "JComponent", "javax.swing.JPanel"),
    ("JButton", "JComponent", "javax.swing.JButton"),
    ("JTextField", "JComponent", "javax.swing.JTextField"),
    ("JPasswordField", "JTextField", "javax.swing.JPasswordField"),
    ("JCheckBox", "JComponent", "javax.swing.JCheckBox"),
    ("JComboBox", "JComponent", "javax.swing.JComboBox<E>"),
    ("JScrollPane", "JComponent", "javax.swing.JScrollPane"),
    ("JOptionPane", "JComponent", "javax.swing.JOptionPane"),
    ("SwingUtilities", None, "javax.swing.SwingUtilities"),
]

# Operaciones de la biblioteca que usan los diagramas (firmas de la API de Java).
OPERACIONES_BIBLIOTECA = {
    "Exception": [("getMessage", "String", [])],
    "System": [("exit", "void", [("status", "int")], True)],
    "JComponent": [("setEnabled", "void", [("enabled", "boolean")])],
    "JFrame": [("setDefaultCloseOperation", "void", [("operation", "int")]),
               ("setContentPane", "void", [("contentPane", "Container")]),
               ("setVisible", "void", [("b", "boolean")]), ("setTitle", "void", [("title", "String")])],
    "JPanel": [("JPanel", "", []), ("JPanel", "", [("layout", "LayoutManager")]),
               ("add", "Component", [("comp", "Component")]),
               ("add", "void", [("comp", "Component"), ("constraints", "Object")])],
    "JButton": [("JButton", "", [("text", "String")]), ("addActionListener", "void", [("l", "ActionListener")])],
    "JTextField": [("JTextField", "", []), ("addActionListener", "void", [("l", "ActionListener")]),
                   ("setText", "void", [("t", "String")])],
    "JPasswordField": [("JPasswordField", "", [])],
    "JCheckBox": [("JCheckBox", "", [("text", "String")]), ("addActionListener", "void", [("l", "ActionListener")])],
    "JComboBox": [("JComboBox", "", [("items", "E[]")]), ("setSelectedItem", "void", [("anObject", "Object")]),
                  ("addActionListener", "void", [("l", "ActionListener")]), ("getSelectedItem", "Object", [])],
    "JScrollPane": [("JScrollPane", "", [("view", "Component")])],
    "JOptionPane": [("showMessageDialog", "void", [("parentComponent", "Component"), ("message", "Object"),
                                                   ("title", "String"), ("messageType", "int")], True)],
    "SwingUtilities": [("invokeLater", "void", [("doRun", "Runnable")], True)],
}


class Generador:
    def __init__(self, q: Qea):
        self.q = q
        self.ids: dict[str, int] = {}
        self.biblioteca: set[str] = set()
        self.paquetes: dict[str, int] = {}
        self.por_paquete: dict[int, list[int]] = {}
        self.log: list[str] = []

    # ------------------------------------------------------------------------------------------------ paquetes
    def paquete(self, nombre: str, padre: int, nota: str) -> int:
        existente = self.q.uno("select Package_ID from t_package where Name=? and Parent_ID=?", nombre, padre)
        if existente:
            raise SystemExit(f"El paquete «{nombre}» ya existe: el script se corre sobre la v16 sin DS nuevos.")
        g = guid()
        pid = self.q.clonar("t_package", "Package_ID", "Package_ID=?", (PAQ_SECUENCIA,), dict(
            Name=nombre, Parent_ID=padre, Notes=nota, ea_guid=g, CreatedDate=FECHA, ModifiedDate=FECHA,
            TPos=(self.q.uno("select max(TPos) from t_package where Parent_ID=?", padre) or 0) + 1))
        self.q.clonar("t_object", "Object_ID", "Object_Type='Package' and PDATA1=?", (str(PAQ_SECUENCIA),), dict(
            Name=nombre, Package_ID=padre, Note=nota, ea_guid=g, PDATA1=str(pid), CreatedDate=FECHA,
            ModifiedDate=FECHA, Author=AUTOR))
        return pid

    # ------------------------------------------------------------------------------------------------ clases
    def objeto_modelo(self, nombre: str, tipo_ea: str, paquete: int, nota: str, estereotipo=None, abstracta=False):
        plantilla = self.q.uno("select Object_ID from t_object where Object_Type=? and Package_ID in "
                               "(select Package_ID from t_package where Parent_ID in (164,165,177,176) or "
                               "Package_ID in (176,178,182)) limit 1", tipo_ea)
        oid = self.q.clonar("t_object", "Object_ID", "Object_ID=?", (plantilla,), dict(
            Name=nombre, Package_ID=paquete, Note=nota, Stereotype=estereotipo, Abstract="1" if abstracta else "0",
            ParentID=0, Diagram_ID=0, Alias=None, Status="Implemented", Version="16", Author=AUTOR,
            CreatedDate=FECHA, ModifiedDate=FECHA, Classifier=0, PDATA1=None, PDATA2=None, PDATA3=None,
            PDATA4=None, PDATA5=None, GenFile=None, Tagged=0))
        self.por_paquete.setdefault(paquete, []).append(oid)
        return oid

    def atributo(self, oid: int, nombre: str, tipo: str, vis: str, estatico: bool, nota: str):
        plantilla = self.q.uno("select ID from t_attribute limit 1")
        self.q.clonar("t_attribute", "ID", "ID=?", (plantilla,), dict(
            Object_ID=oid, Name=nombre, Type=tipo, Scope=vis, LowerBound="1", UpperBound="1",
            IsStatic=1 if estatico else 0, Const=0, Notes=nota, Classifier="0", Default=None, Stereotype=None,
            Pos=(self.q.uno("select max(Pos) from t_attribute where Object_ID=?", oid) or 0) + 1,
            Containment="Not Specified", Derived="0", Style=None, StyleEx="volatile=0;"))

    def operacion(self, oid: int, nombre: str, retorno: str, params: list[tuple[str, str]], vis="Public",
                  estatico=False, abstracto=False, nota=None, constructor=False):
        plantilla = self.q.uno("select OperationID from t_operation limit 1")
        op = self.q.clonar("t_operation", "OperationID", "OperationID=?", (plantilla,), dict(
            Object_ID=oid, Name=nombre, Type=retorno, Scope=vis, IsStatic="1" if estatico else "0",
            Abstract="1" if abstracto else "0", ReturnArray="0", Notes=nota, Classifier="0",
            Stereotype="create" if constructor else None, Code=None, Behaviour=None,
            Pos=(self.q.uno("select max(Pos) from t_operation where Object_ID=?", oid) or 0) + 1, StyleEx=""))
        for pos, (n, t) in enumerate(params):
            self.q.con.execute("insert into t_operationparams (OperationID, Name, Type, Pos, [Const], Kind, "
                               "Classifier, ea_guid, StyleEx) values (?,?,?,?,0,'in','0',?,'')",
                               (op, n, t, pos, guid()))
        return op

    def crear_estructura(self):
        p = self.paquetes
        p["vyc"] = self.paquete("Vista y Controlador", PAQ_ESTRUCTURAL,
                                "v16: clases de la GUI Swing (vista), de los adaptadores de entrada (controlador) y el "
                                "composition root, agregadas desde el código para tipar las líneas de vida de los "
                                "diagramas de secuencia (ADR-006, ADR-007).")
        p["aplicacion"] = self.paquete("Aplicacion (composition root)", p["vyc"], "Paquete edu.udistrital.ChibchaWeb.")
        p["vista"] = self.paquete("Vista", p["vyc"], "Paquete edu.udistrital.ChibchaWeb.vista (Swing).")
        p["controlador"] = self.paquete("Controlador", p["vyc"],
                                        "Paquete edu.udistrital.ChibchaWeb.controlador (puertos, controladores y la "
                                        "transición simulada de ADR-003).")
        p["casos_de_uso"] = self.paquete("Casos de Uso (interactores)", PAQ_CAPA_SERVICIOS,
                                         "Paquete edu.udistrital.ChibchaWeb.modelo.servicios.usecases.")
        p["dto"] = PAQ_DTO
        p["biblioteca"] = self.paquete("Bibliotecas Java (Swing)", PAQ_ESTRUCTURAL,
                                       "v16: clases de la biblioteca estándar de Java que aparecen en los diagramas "
                                       "de secuencia («library»). Solo se modelan las operaciones que se usan.")
        for nombre, padre, nota in BIBLIOTECA:
            self.ids[nombre] = self.objeto_modelo(nombre, "Class", p["biblioteca"], nota, "library")
            self.biblioteca.add(nombre)
            for op in OPERACIONES_BIBLIOTECA.get(nombre, []):
                self.operacion(self.ids[nombre], op[0], op[1], op[2], estatico=len(op) > 3,
                               constructor=op[0] == nombre)
        clases = []
        for ruta, destino in CLASES_CODIGO:
            c = leer_clase(RAIZ_CODIGO / ruta)
            tipo_ea = {"interface": "Interface", "enum": "Enumeration", "record": "DataType"}.get(c["tipo"], "Class")
            nota = NOTA_CLASE.format(archivo=ruta)
            oid = self.objeto_modelo(c["nombre"], tipo_ea, p[destino], nota, ESTEREOTIPOS.get(c["nombre"]),
                                     c["abstracta"])
            if c["nombre"] in self.ids:
                raise SystemExit(f"Clase repetida: {c['nombre']}")
            self.ids[c["nombre"]] = oid
            clases.append((oid, c))
            for lit in c["literales"]:
                self.atributo(oid, lit, "", "Public", False, None)
            for f in c["campos"]:
                self.atributo(oid, f["nombre"], f["tipo"], f["vis"], f["estatico"], None)
            for m in c["metodos"]:
                self.operacion(oid, m["nombre"], m["retorno"], m["params"], m["vis"], m["estatico"], m["abstracto"],
                               None, m["constructor"])
        for nombre, padre, _ in BIBLIOTECA:
            if padre:
                self.q.conectar("Generalization", self.ids[nombre], self.ids[padre])
        for oid, c in clases:
            for padre in ([c["padre"]] if c["padre"] else []) + c["interfaces"]:
                base = re.sub(r"<.*", "", padre)
                if base not in self.ids:
                    continue
                es_interfaz = self.q.uno("select Object_Type from t_object where Object_ID=?", self.ids[base]) == "Interface"
                tipo = "Realisation" if es_interfaz and c["tipo"] != "interface" else "Generalization"
                self.q.conectar(tipo, oid, self.ids[base])
        self.clases_codigo = {c["nombre"]: c for _, c in clases}
        # Excepciones del dominio: en el código extienden RuntimeException (la v16 no lo dibujaba).
        for nombre in ("AccesoDenegado", "CatalogoIncompleto", "ErrorAccesoDatos", "TransicionNoPermitida"):
            oid = self.q.uno("select Object_ID from t_object where Name=? and Package_ID=166", nombre)
            self.q.conectar("Generalization", oid, self.ids["RuntimeException"])

    def diagramas_de_clases(self):
        """Un diagrama de clases por paquete nuevo, en cuadrícula, con sus generalizaciones."""
        nombres = {self.paquetes["aplicacion"]: "Aplicacion - composition root",
                   self.paquetes["vista"]: "Vista - pantallas y componentes Swing",
                   self.paquetes["controlador"]: "Controlador - puertos y adaptadores de entrada",
                   self.paquetes["casos_de_uso"]: "Casos de Uso - interactores",
                   self.paquetes["biblioteca"]: "Bibliotecas Java (Swing)"}
        plantilla = self.q.uno("select Diagram_ID from t_diagram where Package_ID=182 order by Diagram_ID limit 1")
        for paquete, objetos in self.por_paquete.items():
            if paquete == PAQ_DTO:
                diagrama = self.q.diagrama_de(PAQ_DTO)
                if diagrama is None:
                    continue
                arriba = self.q.borde_inferior(diagrama) - 60
                for i, oid in enumerate(objetos):
                    self.q.poner_en_diagrama(diagrama, oid, 40 + i * 300, arriba, 260, 120)
                continue
            diagrama = self.q.clonar("t_diagram", "Diagram_ID", "Diagram_ID=?", (plantilla,), dict(
                Package_ID=paquete, Name=nombres[paquete], Notes="v16: generado desde el código.", ParentID=0,
                CreatedDate=FECHA, ModifiedDate=FECHA, ea_guid=guid(),
                StyleEx=re.sub(r"OPTIONS_[0-9A-F]+=Att=1:Ops=1:;", "",
                               self.q.uno("select StyleEx from t_diagram where Diagram_ID=?", plantilla))))
            columnas = 5
            for i, oid in enumerate(objetos):
                fila, col = divmod(i, columnas)
                self.q.poner_en_diagrama(diagrama, oid, 40 + col * 320, -40 - fila * 260, 280, 200)
            for cid, a, b in self.q.filas("select Connector_ID, Start_Object_ID, End_Object_ID from t_connector "
                                          "where Connector_Type in ('Generalization','Realisation')"):
                if a in objetos and b in objetos and not self.q.uno(
                        "select count(*) from t_diagramlinks where DiagramID=? and ConnectorID=?", diagrama, cid):
                    self.q.mostrar_en_diagramas(cid, a, b)

    # -------------------------------------------------------------------------- operaciones de una clase
    def ancestros(self, oid: int) -> list[int]:
        res, pendientes = [], [oid]
        while pendientes:
            actual = pendientes.pop(0)
            if actual in res:
                continue
            res.append(actual)
            pendientes += [r[0] for r in self.q.filas(
                "select End_Object_ID from t_connector where Start_Object_ID=? and "
                "Connector_Type in ('Generalization','Realisation')", actual)]
        return res

    def biblioteca_de(self, oid: int) -> int | None:
        """Primera clase «library» en la cadena de herencia (donde se agregan las operaciones de Swing usadas)."""
        for a in self.ancestros(oid):
            if self.q.nombre(a) in self.biblioteca and self.q.uno(
                    "select Stereotype from t_object where Object_ID=?", a) == "library":
                return a
        return None

    def tiene_operacion(self, oid: int, nombre: str) -> bool:
        visitados = set()
        pendientes = [oid]
        while pendientes:
            actual = pendientes.pop()
            if actual in visitados:
                continue
            visitados.add(actual)
            if self.q.uno("select count(*) from t_operation where Object_ID=? and Name=?", actual, nombre):
                return True
            if self.q.uno("select count(*) from t_attribute where Object_ID=? and Name=?", actual, nombre):
                return True  # lector del atributo: el modelo de dominio no lista getters
            pendientes += [r[0] for r in self.q.filas(
                "select End_Object_ID from t_connector where Start_Object_ID=? and "
                "Connector_Type in ('Generalization','Realisation')", actual)]
        return False


# --------------------------------------------------------------------------------------- diagramas de secuencia
class Lifeline:
    def __init__(self, oid: int, nombre: str, clase: str, clasificador: int, ancho: int):
        self.oid, self.nombre, self.clase, self.clasificador, self.ancho = oid, nombre, clase, clasificador, ancho
        self.izquierda = 0
        self.arriba = -50
        self.creada = False

    @property
    def centro(self):
        return self.izquierda + self.ancho // 2

    def __repr__(self):
        return f"{self.nombre} : {self.clase}"


class Secuencia:
    PASO = 34
    ALTO_CABEZA = 60

    def __init__(self, gen: Generador, paquete: int, nombre: str, nota: str, padre_lifelines: int | None = None):
        self.gen, self.q, self.paquete, self.nombre = gen, gen.q, paquete, nombre
        g = guid()
        self.interaccion = self.q.clonar("t_object", "Object_ID", "Object_ID=?", (3081,), dict(
            Name=nombre, Package_ID=paquete, Note=nota, ea_guid=g, CreatedDate=FECHA, ModifiedDate=FECHA,
            Author=AUTOR, Version="16"))
        self.diagrama = self.q.clonar("t_diagram", "Diagram_ID", "Diagram_ID=?", (217,), dict(
            Package_ID=paquete, ParentID=self.interaccion, Name=nombre, Notes=nota, ea_guid=guid(),
            CreatedDate=FECHA, ModifiedDate=FECHA, Author=AUTOR, Version="16"))
        self.q.con.execute("update t_object set PDATA1=? where Object_ID=?", (str(self.diagrama), self.interaccion))
        self.lifelines: list[Lifeline] = []
        self.y = -150
        self.x = 40
        self.seq = 0
        self.mensajes: list[tuple] = []  # (cid, origen, destino, y)
        self.pila: list[dict] = []
        self.fragmentos: list[dict] = []
        self.refs: list[tuple] = []
        self.notas: list[tuple] = []

    # ----------------------------------------------------------------------------- líneas de vida
    def _ancho(self, texto: str) -> int:
        return max(110, 8 * len(texto) + 30)

    def nueva(self, nombre: str, clase: str, nota: str | None = None, actor=False) -> Lifeline:
        """Línea de vida nueva (elemento nuevo en el paquete del DS)."""
        if actor:
            oid = self.q.clonar("t_object", "Object_ID", "Object_ID=?", (3187,), dict(
                Name="Usuario", Package_ID=self.paquete, ParentID=self.interaccion, Note=nota,
                CreatedDate=FECHA, ModifiedDate=FECHA, Classifier=ACTOR_USUARIO))
            ll = Lifeline(oid, "Usuario", "Usuario", ACTOR_USUARIO, 90)
        else:
            clasificador = self.gen.ids.get(clase) or self.q.uno(
                "select Object_ID from t_object where Name=? and Object_Type in ('Class','Interface','DataType',"
                "'Enumeration') order by Package_ID desc limit 1", clase)
            if not clasificador:
                raise SystemExit(f"La clase {clase} no está en el modelo")
            oid = self.q.clonar("t_object", "Object_ID", "Object_ID=?", (3188,), dict(
                Name=nombre, Package_ID=self.paquete, ParentID=self.interaccion, Note=nota, Classifier=clasificador,
                CreatedDate=FECHA, ModifiedDate=FECHA, Stereotype=None))
            ll = Lifeline(oid, nombre, clase, clasificador, self._ancho(f"{nombre} : {clase}"))
        return self._colocar(ll)

    def existente(self, ll: Lifeline) -> Lifeline:
        """Línea de vida que ya existe (ejemplificada en otro diagrama): mismo elemento de EA."""
        copia = Lifeline(ll.oid, ll.nombre, ll.clase, ll.clasificador, ll.ancho)
        return self._colocar(copia)

    def _colocar(self, ll: Lifeline) -> Lifeline:
        ll.izquierda = self.x
        self.x += ll.ancho + 40
        self.lifelines.append(ll)
        return ll

    # ----------------------------------------------------------------------------- mensajes
    def _conector(self, plantilla: int, a: Lifeline, b: Lifeline, nombre: str, pdata2: str, retorno=False,
                  sub=None):
        self.seq += 1
        y = self.y
        if a is b:
            xs, xe = a.centro, a.centro
        elif sub == "New":
            xs = a.centro
            xe = b.izquierda if b.izquierda > a.centro else b.izquierda + b.ancho
        else:
            xs, xe = a.centro, b.centro
        cid = self.q.clonar("t_connector", "Connector_ID", "Connector_ID=?", (plantilla,), dict(
            Name=nombre, Start_Object_ID=a.oid, End_Object_ID=b.oid, SeqNo=self.seq, DiagramID=self.diagrama,
            PtStartX=xs, PtEndX=xe, PtStartY=y, PtEndY=y, PDATA2=pdata2, PDATA4="1" if retorno else None,
            SubType=sub, Stereotype=None, Notes=None,
            PDATA5=f"$LLB=;LLT=;LMT=CX={min(900, 7 * len(nombre) + 40)}:CY=13:OX=0:OY=0:HDN=0:BLD=0:ITA=0:UND=0:"
                   f"CLR=-1:ALN=0:DIR=0:ROT=0;LMB=;LRT=;LRB=;IRHS=;ILHS=;"))
        self.mensajes.append((cid, a, b, y))
        self.y -= self.PASO + (14 if sub == "New" else 0)
        return cid

    def m(self, a: Lifeline, b: Lifeline, operacion: str, args: str = "", ret: str = "void"):
        """Llamada a una operación (el nombre se valida contra la clase de b)."""
        return self._conector(3328, a, b, operacion, f"retval={ret};params=;paramsDlg={args};")

    def r(self, a: Lifeline, b: Lifeline, texto: str):
        """Mensaje de retorno de a hacia b."""
        return self._conector(3330, a, b, texto, "retval=void;", retorno=True)

    def c(self, a: Lifeline, b: Lifeline, constructor: str, args: str = "", otra_rama: bool = False):
        """«create»: ejemplifica b. ``otra_rama``: el mismo objeto se ejemplifica en una rama excluyente."""
        if b.creada and not otra_rama:
            raise SystemExit(f"{b} ya tiene «create» en {self.nombre}")
        if not b.creada:
            b.arriba = self.y + 22
        b.creada = True
        b.constructor = constructor
        return self._conector(3329, a, b, f"«create» {constructor}", f"retval=void;params=;paramsDlg={args};",
                              sub="New")

    def throw(self, a: Lifeline, b: Lifeline, excepcion: str):
        return self._conector(3330, a, b, f"throw {excepcion}", "retval=void;", retorno=True)

    # ----------------------------------------------------------------------------- fragmentos
    @contextmanager
    def frag(self, tipo: str, guarda: str, nota: str | None = None):
        ntype = {"alt": 0, "opt": 1, "break": 2, "loop": 4}[tipo]
        f = dict(tipo=ntype, nota=nota, arriba=self.y + 16, operandos=[[guarda, self.y + 16]],
                 desde=len(self.mensajes), nivel=len(self.pila))
        self.pila.append(f)
        self.y -= 30
        yield self
        self.pila.pop()
        f["abajo"] = self.y + 10
        f["hasta"] = len(self.mensajes)
        self.y -= 16
        self.fragmentos.append(f)

    def operando(self, guarda: str):
        f = self.pila[-1]
        f["operandos"].append([guarda, self.y + 6])
        self.y -= 22

    # ----------------------------------------------------------------------------- ref y notas
    def ref(self, sub: "Secuencia", sobre: list[Lifeline], nota: str | None = None):
        oid = self.q.clonar("t_object", "Object_ID", "Object_ID=?", (3104,), dict(
            Name=sub.nombre, Package_ID=self.paquete, ParentID=self.interaccion, Classifier=sub.interaccion,
            Note=nota or f"ref: el detalle está en el diagrama «{sub.nombre}».", CreatedDate=FECHA,
            ModifiedDate=FECHA))
        self.refs.append((oid, sobre, self.y))
        self.y -= 70

    def ref_externa(self, interaccion: int, nombre: str, sobre: list[Lifeline], nota: str):
        oid = self.q.clonar("t_object", "Object_ID", "Object_ID=?", (3104,), dict(
            Name=nombre, Package_ID=self.paquete, ParentID=self.interaccion, Classifier=interaccion, Note=nota,
            CreatedDate=FECHA, ModifiedDate=FECHA))
        self.refs.append((oid, sobre, self.y))
        self.y -= 70

    def nota(self, texto: str, ancho=520, alto=None):
        self.notas.append((texto, ancho, alto or 30 + 15 * (len(texto) // 70 + texto.count("\n") + 1)))

    # ----------------------------------------------------------------------------- dibujar
    def cerrar(self):
        abajo = self.y - 60
        duid = lambda: f"{random.getrandbits(32):08X}"
        orden = 1
        for ll in self.lifelines:
            self.q.con.execute("insert into t_diagramobjects (Diagram_ID, Object_ID, RectTop, RectLeft, RectRight, "
                               "RectBottom, Sequence, ObjectStyle) values (?,?,?,?,?,?,?,?)",
                               (self.diagrama, ll.oid, ll.arriba, ll.izquierda, ll.izquierda + ll.ancho, abajo,
                                100 + orden, f"DUID={duid()};"))
            orden += 1
        por_oid = {}
        for _, a, b, _ in self.mensajes:
            por_oid[a.oid] = a
            por_oid[b.oid] = b
        for f in self.fragmentos:
            usados = [x for cid, a, b, y in self.mensajes[f["desde"]:f["hasta"]] for x in (a, b)]
            if not usados:
                raise SystemExit(f"Fragmento vacío en {self.nombre}: {f['operandos']}")
            izq = min(l.izquierda for l in usados) - 30 + 8 * f["nivel"]
            der = max(l.izquierda + l.ancho for l in usados) + 30 - 8 * f["nivel"]
            oid = self.q.clonar("t_object", "Object_ID", "Object_ID=?", (3214,), dict(
                NType=f["tipo"], Note=f["nota"] or "", Package_ID=self.paquete, ParentID=self.interaccion,
                CreatedDate=FECHA, ModifiedDate=FECHA))
            g = self.q.uno("select ea_guid from t_object where Object_ID=?", oid)
            partes = []
            ops = f["operandos"]
            for i, (guarda, arriba) in enumerate(ops):
                fondo = ops[i + 1][1] if i + 1 < len(ops) else f["abajo"]
                partes.append(f"@PAR;Name={guarda};Size={arriba - fondo};GUID={guid()};@ENDPAR;")
            self.q.con.execute("insert into t_xref (XrefID, Name, Type, Visibility, Partition, Description, Client, "
                               "Supplier) values (?, 'Partitions', 'element property', 'Public', '0', ?, ?, '<none>')",
                               (guid(), "".join(partes), g))
            self.q.con.execute("insert into t_diagramobjects (Diagram_ID, Object_ID, RectTop, RectLeft, RectRight, "
                               "RectBottom, Sequence, ObjectStyle) values (?,?,?,?,?,?,?,?)",
                               (self.diagrama, oid, f["arriba"], izq, der, f["abajo"], 20 + f["nivel"],
                                f"InteractionFragmentDUID={duid()};"))
        for oid, sobre, y in self.refs:
            izq = min(l.izquierda for l in sobre) - 20
            der = max(l.izquierda + l.ancho for l in sobre) + 20
            self.q.con.execute("insert into t_diagramobjects (Diagram_ID, Object_ID, RectTop, RectLeft, RectRight, "
                               "RectBottom, Sequence, ObjectStyle) values (?,?,?,?,?,?,?,?)",
                               (self.diagrama, oid, y + 6, izq, max(der, izq + 300), y - 50, 60, f"DUID={duid()};"))
        arriba = -50
        for texto, ancho, alto in self.notas:
            oid = self.q.clonar("t_object", "Object_ID", "Object_ID=?", (3222,), dict(
                Note=texto, Package_ID=self.paquete, CreatedDate=FECHA, ModifiedDate=FECHA))
            self.q.con.execute("insert into t_diagramobjects (Diagram_ID, Object_ID, RectTop, RectLeft, RectRight, "
                               "RectBottom, Sequence, ObjectStyle) values (?,?,?,?,?,?,?,?)",
                               (self.diagrama, oid, arriba, self.x + 20, self.x + 20 + ancho, arriba - alto, 200,
                                f"DUID={duid()};"))
            arriba -= alto + 20
        self.q.con.execute("update t_diagram set cx=?, cy=? where Diagram_ID=?", (self.x + 600, -abajo + 60,
                                                                                    self.diagrama))

    # ----------------------------------------------------------------------------- validación
    def validar(self) -> list[str]:
        errores = []
        for cid, a, b, y in self.mensajes:
            nombre, sub, ret = self.q.con.execute("select Name, SubType, PDATA4 from t_connector where Connector_ID=?",
                                                  (cid,)).fetchone()
            if ret == "1" or b.clase == "Usuario":
                continue
            if sub == "New":
                op = getattr(b, "constructor", "").split(".")[-1]
                if b.clase in self.gen.biblioteca:
                    if not self.gen.tiene_operacion(b.clasificador, op):
                        errores.append(f"{self.nombre}: falta el constructor {op} en OPERACIONES_BIBLIOTECA")
                    continue
                if op not in (b.clase, ) and not self.gen.tiene_operacion(b.clasificador, op):
                    errores.append(f"{self.nombre}: «create» {op} no es constructor ni fábrica de {b.clase}")
                continue
            if "." in nombre or nombre in ("super",):
                continue  # llamada a un campo del propio objeto (p. ej. tarjetas.show) o al constructor padre
            if self.gen.tiene_operacion(b.clasificador, nombre):
                continue
            destino = self.gen.biblioteca_de(b.clasificador)
            if destino:
                args = self.q.uno("select PDATA2 from t_connector where Connector_ID=?", cid)
                ret = re.search(r"retval=([^;]*);", args).group(1)
                n = len([x for x in re.sub(r"\(.*?\)|<.*?>", "", re.search(r"paramsDlg=(.*);$", args).group(1))
                         .split(",") if x.strip()])
                errores.append(f"{self.nombre}: falta {nombre} en OPERACIONES_BIBLIOTECA ({b.clase})")
                continue
            errores.append(f"{self.nombre}: {b} no tiene la operación {nombre}")
        return errores


# ------------------------------------------------------------------------------------------------ DS-ACC-001
def ds_acc_001(gen: Generador, paquete: int) -> dict:
    from ds_acc_001 import construir
    return construir(gen, paquete, Secuencia)


def main(argv=None) -> int:
    ap = argparse.ArgumentParser(description=__doc__, formatter_class=argparse.RawDescriptionHelpFormatter)
    ap.add_argument("entrada")
    ap.add_argument("salida")
    a = ap.parse_args(argv)
    entrada, salida = Path(a.entrada), Path(a.salida)
    if "v15" in salida.name:
        raise SystemExit("La v15 no se modifica.")
    if entrada.resolve() != salida.resolve():
        shutil.copyfile(entrada, salida)
    q = Qea(salida)
    gen = Generador(q)
    gen.crear_estructura()
    paquete = gen.paquete("ACC-001 Cargar Interfaz", PAQ_SECUENCIA,
                          "DS-ACC-001 Cargar Interfaz («Iniciar aplicación»): App.main ejemplifica la ventana, las "
                          "pantallas de acceso y sus widgets hasta ventana.setVisible(true). Los demás diagramas de "
                          "secuencia reutilizan estas líneas de vida (from «ACC-001 Cargar Interfaz»).")
    diagramas = ds_acc_001(gen, paquete)
    errores = []
    for s in diagramas.values():
        s.cerrar()
        errores += s.validar()
    gen.diagramas_de_clases()
    if errores:
        print("\n".join(errores), file=sys.stderr)
        q.con.rollback()
        return 1
    q.con.commit()
    q.con.execute("vacuum")
    for s in diagramas.values():
        print(f"{s.nombre}: {len(s.lifelines)} líneas de vida, {len(s.mensajes)} mensajes, "
              f"{len(s.fragmentos)} fragmentos, {len(s.refs)} ref")
    return 0


if __name__ == "__main__":
    sys.exit(main())

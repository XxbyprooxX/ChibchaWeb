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
import json
from contextlib import contextmanager
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent))
from fuente_java import leer_clase  # noqa: E402
from generar_qea_v16 import Qea, guid  # noqa: E402

RAIZ_CODIGO = Path("app/src/main/java/edu/udistrital/ChibchaWeb")
AUTOR = "and-CL"
FECHA = "2026-12-02 12:00:00"
IDS_EXPORTACION = Path(__file__).resolve().parents[1] / "docs/modelo-v16/modelo/ids.json"


def guid_diagrama(nombre: str) -> str:
    """Conserva el ea_guid que ya tiene un DS en la exportación de la v16, para que su ID (ids.json) no cambie."""
    if IDS_EXPORTACION.exists():
        ids = json.loads(IDS_EXPORTACION.read_text(encoding="utf-8"))["ids"]
        for g, v in sorted(ids.items(), key=lambda e: not e[1]["id"].startswith("DS-ACC")):
            if v["tipo"] == "secuencia" and v["nombre"] == nombre:
                return g
    return guid()


NOTA_CLASE = "v16: agregada desde el código ({archivo}) para tipar las líneas de vida de los diagramas de secuencia."

# Paquetes que ya existen en la v16.
PAQ_ESTRUCTURAL = 163
PAQ_CAPA_SERVICIOS = 177
PAQ_DTO = 181
PAQ_PERSISTENCIA = 182
PAQ_PUERTOS = 180  # Capa de Servicios / Integracion Externa (IPasarelaPago, INotificador...)
PAQ_SECUENCIA = 189
ACTOR_USUARIO = 2
PLANTILLA_BOUNDARY = 21  # Boundary «Acceso y Seguridad» de la v15: plantilla del rectángulo de cada región «try»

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
    # DS-ACC-002 Iniciar Sesion
    ("vista/principal/PanelAplicacion.java", "vista"),
    ("vista/navegacion/Navegador.java", "vista"),
    ("vista/navegacion/Vista.java", "vista"),
    ("vista/principal/BarraLateral.java", "vista"),
    ("vista/principal/BarraSuperior.java", "vista"),
    ("vista/principal/PanelInicio.java", "vista"),
    ("vista/componentes/MenuOpciones.java", "vista"),
    ("vista/vistas/comun/VistaCrearPerfil.java", "vista"),
    ("vista/vistas/comun/VistaModificarPerfil.java", "vista"),
    ("vista/vistas/comun/VistaEliminarPerfil.java", "vista"),
    ("vista/vistas/comun/VistaSeleccionDetalle.java", "vista"),
    ("vista/vistas/consultas/ConsultaPersonasPanel.java", "vista"),
    ("controlador/puertos/PuertoSesionGui.java", "controlador"),
    ("controlador/IniciarSesionControlador.java", "controlador"),
    ("controlador/simulado/servicio/SesionSimulada.java", "controlador"),
    ("controlador/simulado/servicio/AlmacenDatos.java", "controlador"),
    ("controlador/simulado/modelo/Usuario.java", "controlador", "gui:Usuario"),
    ("controlador/simulado/modelo/Persona.java", "controlador", "gui:Persona"),
    ("controlador/simulado/modelo/Rol.java", "controlador", "gui:Rol"),
    ("controlador/simulado/modelo/Modulo.java", "controlador"),
    ("transicion/UsuariosEnTransicion.java", "transicion"),
    ("transicion/PersonasConEspejoGui.java", "transicion"),
    ("modelo/servicios/usecases/IniciarSesion.java", "casos_de_uso"),
    ("modelo/servicios/dto/ResultadoInicioSesion.java", "dto"),
    ("modelo/servicios/dto/CodigoInicioSesion.java", "dto"),
    ("modelo/servicios/dto/DatosSesion.java", "dto"),
    ("modelo/servicios/dto/ModuloHabilitado.java", "dto"),
    ("modelo/servicios/ports/Reloj.java", "puertos"),
    ("modelo/servicios/integracion/RelojDelSistema.java", "integracion"),
    ("modelo/persistencia/RepositoriosCatalogoJpa.java", "persistencia"),
    # DS-ACC-004, DS-ACC-005 y DS-ACC-006
    ("vista/vistas/acceso/VerificacionCorreoDialog.java", "vista"),
    ("controlador/simulado/modelo/DatosPerfil.java", "controlador", "gui:DatosPerfil"),
    ("controlador/simulado/modelo/ResultadoValidacion.java", "controlador", "gui:ResultadoValidacion"),
    ("controlador/simulado/modelo/Direccion.java", "controlador", "gui:Direccion"),
    ("controlador/simulado/modelo/ItemCatalogo.java", "controlador", "gui:ItemCatalogo"),
    ("controlador/simulado/modelo/TipoIdentificacion.java", "controlador", "gui:TipoIdentificacion"),
    ("controlador/simulado/modelo/AreaEmpleado.java", "controlador", "gui:AreaEmpleado"),
    ("controlador/simulado/modelo/NivelSoporte.java", "controlador", "gui:NivelSoporte"),
    ("controlador/simulado/modelo/PlanHosting.java", "controlador", "gui:PlanHosting"),
    ("controlador/simulado/modelo/PeriodoPago.java", "controlador", "gui:PeriodoPago"),
    ("controlador/simulado/modelo/FranquiciaTarjeta.java", "controlador", "gui:FranquiciaTarjeta"),
    ("controlador/mappers/ValidacionMapper.java", "controlador"),
    ("controlador/puertos/PuertoVerificacionCorreo.java", "controlador"),
    ("controlador/VerificacionCorreoControlador.java", "controlador"),
    ("controlador/VerificacionesRecientes.java", "controlador"),
    ("controlador/simulado/servicio/NotificadorCorreo.java", "controlador"),
    ("controlador/puertos/PuertoBandejaCorreo.java", "controlador"),
    ("controlador/simulado/servicio/ExcepcionRed.java", "controlador"),
    ("modelo/servicios/usecases/ValidarDatos.java", "casos_de_uso"),
    ("modelo/servicios/usecases/ValidarRegistroCliente.java", "casos_de_uso"),
    ("modelo/servicios/usecases/RegistroEnCurso.java", "casos_de_uso"),
    ("modelo/servicios/usecases/CrearPerfilCliente.java", "casos_de_uso"),
    ("modelo/servicios/usecases/EnsambladorPersona.java", "casos_de_uso"),
    ("modelo/servicios/usecases/CatalogosPerfil.java", "casos_de_uso"),
    ("modelo/servicios/usecases/VerificarTarjeta.java", "casos_de_uso"),
    ("modelo/servicios/usecases/EnviarCodigoVerificacion.java", "casos_de_uso"),
    ("modelo/servicios/usecases/VerificarCodigo.java", "casos_de_uso"),
    ("modelo/servicios/usecases/VerificacionEnCurso.java", "casos_de_uso"),
    ("modelo/servicios/dto/SolicitudValidacion.java", "dto"),
    ("modelo/servicios/dto/ResultadoCrearPerfil.java", "dto"),
    ("modelo/servicios/dto/CodigoCrearPerfil.java", "dto"),
    ("modelo/servicios/dto/ResultadoVerificacionCorreo.java", "dto"),
    ("modelo/servicios/dto/CodigoVerificacionCorreo.java", "dto"),
    ("modelo/servicios/dto/TipoPerfil.java", "dto"),
    ("modelo/servicios/ports/GeneradorCodigo.java", "puertos"),
    ("modelo/servicios/ports/GeneradorSal.java", "puertos"),
    ("modelo/servicios/ports/ErrorRed.java", "puertos"),
    ("modelo/servicios/integracion/BandejaCorreoSimulada.java", "integracion"),
    ("modelo/servicios/integracion/PasarelaPagoSimulada.java", "integracion"),
    ("modelo/servicios/integracion/GeneradorCodigoAleatorio.java", "integracion"),
    ("modelo/servicios/integracion/GeneradorSalAleatoria.java", "integracion"),
    # DS-ACC-003 Recuperar Contraseña
    ("modelo/servicios/usecases/SolicitarRecuperacion.java", "casos_de_uso"),
    ("modelo/servicios/usecases/RestablecerCredencial.java", "casos_de_uso"),
    ("modelo/servicios/dto/ResultadoRecuperacion.java", "dto"),
    ("modelo/servicios/dto/CodigoRecuperacion.java", "dto"),
    ("modelo/servicios/integracion/GeneradorEnlaceAleatorio.java", "integracion"),
    # DS-CLI-002 Modificar Perfil Cliente
    ("controlador/puertos/PuertoValidarDatos.java", "controlador"),
    ("controlador/ValidarDatosControlador.java", "controlador"),
    ("controlador/puertos/PuertoModificarPerfilCliente.java", "controlador"),
    ("controlador/ModificarPerfilClienteControlador.java", "controlador"),
    ("controlador/simulado/servicio/ServicioPerfiles.java", "controlador"),
    ("controlador/simulado/modelo/Pagador.java", "controlador", "gui:Pagador"),
    ("controlador/simulado/modelo/Cliente.java", "controlador", "gui:Cliente"),
    ("controlador/simulado/modelo/TarjetaCredito.java", "controlador", "gui:TarjetaCredito"),
    ("modelo/servicios/usecases/ModificarPerfilCliente.java", "casos_de_uso"),
    ("modelo/servicios/usecases/AplicadorDatosPerfil.java", "casos_de_uso"),
    ("modelo/servicios/dto/ResultadoModificacionPerfil.java", "dto"),
] + [(ruta, "vista") for ruta in (
    # Pantallas de los módulos que PanelAplicacion.registrarVistas ejemplifica (DS-ACC-002).
    "vista/vistas/clientes/GestionClientePanel.java", "vista/vistas/clientes/ModificarPerfilClientePanel.java",
    "vista/vistas/clientes/OrdenarEliminacionPanel.java", "vista/vistas/clientes/SolicitudesEliminacionPanel.java",
    "vista/vistas/empleados/GestionEmpleadosPanel.java", "vista/vistas/empleados/CrearEmpleadoPanel.java",
    "vista/vistas/empleados/ModificarEmpleadoPanel.java", "vista/vistas/empleados/EliminarEmpleadoPanel.java",
    "vista/vistas/distribuidores/GestionDistribuidoresPanel.java", "vista/vistas/distribuidores/CrearDistribuidorPanel.java",
    "vista/vistas/distribuidores/ModificarDistribuidorPanel.java",
    "vista/vistas/distribuidores/EliminarDistribuidorPanel.java", "vista/vistas/distribuidores/GenerarChequePanel.java",
    "vista/vistas/consultas/GestionConsultasPanel.java", "vista/vistas/consultas/ConsultarClientePanel.java",
    "vista/vistas/consultas/ConsultarDistribuidorPanel.java", "vista/vistas/consultas/ConsultarEmpleadoPanel.java",
    "vista/vistas/pagos/GestionPagosPanel.java", "vista/vistas/pagos/CargarPagoPanel.java",
    "vista/vistas/pagos/HistorialCobrosPanel.java", "vista/vistas/dominios/GestionDominiosPanel.java",
    "vista/vistas/dominios/SolicitarRegistroDominioPanel.java", "vista/vistas/dominios/TransferirDominioPanel.java",
    "vista/vistas/dominios/SolicitudesDominioPanel.java", "vista/vistas/soporte/GestionSoportePanel.java",
    "vista/vistas/soporte/GenerarTicketPanel.java", "vista/vistas/soporte/MisTicketsPanel.java",
    "vista/vistas/soporte/ConsultarTicketsPanel.java", "vista/vistas/migracion/GestionMigracionPanel.java",
    "vista/vistas/migracion/MigrarDatosPanel.java", "vista/vistas/migracion/VerificarDatosPanel.java")]

# Clases anidadas privadas (el lector solo lee la clase de primer nivel): (nombre, paquete, padre, constructor, nota).
CLASES_ANIDADAS = [
    ("ElementoMenu", "vista", "JPanel", [("m", "Modulo"), ("accion", "Runnable")],
     "Clase anidada privada de BarraLateral (BarraLateral.java): opción del menú lateral; mouseClicked ejecuta accion.",
     [("setActivo", "void", [("activo", "boolean")])]),
    ("Tile", "vista", "PanelTarjeta", [("sigla", "String"), ("titulo", "String"), ("descripcion", "String"),
                                       ("codigo", "String"), ("color", "Color"), ("accion", "Runnable")],
     "Clase anidada privada de MenuOpciones (MenuOpciones.java): tarjeta seleccionable; mouseClicked ejecuta accion."),
    ("Candidata", "casos_de_uso", None, [("persona", "Persona"), ("existente", "Persona"),
                                         ("tarjetaNueva", "TarjetaCredito"), ("errores", "List<String>")],
     "Record anidado EnsambladorPersona.Candidata (EnsambladorPersona.java): persona armada con los datos, la persona "
     "existente (al modificar), la tarjeta nueva y los errores.",
     [("persona", "Persona", []), ("existente", "Persona", []), ("tarjetaNueva", "TarjetaCredito", []),
      ("errores", "List<String>", []), ("construida", "boolean", []), ("personaExistente", "Optional<Persona>", [])]),
    ("CorreoSimulado", "integracion", None, [("destinatario", "String"), ("asunto", "String"), ("cuerpo", "String")],
     "Record anidado BandejaCorreoSimulada.CorreoSimulado (BandejaCorreoSimulada.java): correo en la bandeja simulada.",
     [("destinatario", "String", []), ("asunto", "String", []), ("cuerpo", "String", [])]),
    ("CorreoEnviado", "controlador", None, [("destinatario", "String"), ("asunto", "String"), ("cuerpo", "String")],
     "Clase anidada pública NotificadorCorreo.CorreoEnviado (NotificadorCorreo.java): correo que muestra la bandeja "
     "simulada."),
]
ESTEREOTIPOS = {"App": "composition root", "Componentes": "utility", "Mensajes": "utility", "Tema": "utility",
                "ManejadorErroresInesperados": "utility", "LectorParametros": "utility", "Sesion": "utility",
                "ValidacionMapper": "utility"}

# Clases de Java (Swing y java.lang) como «library»: (nombre, padre, nota).
BIBLIOTECA = [
    ("Exception", None, "java.lang.Exception"),
    ("RuntimeException", "Exception", "java.lang.RuntimeException"),
    ("System", None, "java.lang.System"),
    ("Integer", None, "java.lang.Integer"),
    ("JComponent", None, "javax.swing.JComponent"),
    ("JFrame", None, "javax.swing.JFrame"),
    ("JDialog", None, "javax.swing.JDialog"),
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
    "Integer": [("parseInt", "int", [("s", "String")], True)],
    "JComponent": [("setEnabled", "void", [("enabled", "boolean")]), ("revalidate", "void", []),
                   ("isEnabled", "boolean", []),
                   ("requestFocusInWindow", "boolean", [])],
    "JDialog": [("setVisible", "void", [("b", "boolean")]), ("dispose", "void", []), ("pack", "void", []),
                ("setContentPane", "void", [("contentPane", "Container")])],
    "JFrame": [("setDefaultCloseOperation", "void", [("operation", "int")]),
               ("setContentPane", "void", [("contentPane", "Container")]),
               ("setVisible", "void", [("b", "boolean")]), ("setTitle", "void", [("title", "String")])],
    "JPanel": [("JPanel", "", []), ("JPanel", "", [("layout", "LayoutManager")]),
               ("add", "Component", [("comp", "Component")]),
               ("add", "void", [("comp", "Component"), ("constraints", "Object")]),
               ("remove", "void", [("comp", "Component")])],
    "JButton": [("JButton", "", [("text", "String")]), ("addActionListener", "void", [("l", "ActionListener")])],
    "JTextField": [("JTextField", "", []), ("addActionListener", "void", [("l", "ActionListener")]),
                   ("setText", "void", [("t", "String")])],
    "JPasswordField": [("JPasswordField", "", []), ("getPassword", "char[]", [])],
    "JCheckBox": [("JCheckBox", "", [("text", "String")]), ("addActionListener", "void", [("l", "ActionListener")]),
                  ("setSelected", "void", [("b", "boolean")]), ("isSelected", "boolean", [])],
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
        p["transicion"] = self.paquete("Transicion", p["vyc"],
                                       "Paquete edu.udistrital.ChibchaWeb.transicion (ADR-003): Repository que combinan "
                                       "PostgreSQL y la memoria de la GUI mientras migran los CU.")
        p["puertos"] = PAQ_PUERTOS
        p["persistencia"] = PAQ_PERSISTENCIA
        p["integracion"] = self.paquete("Integracion (adaptadores)", PAQ_ESTRUCTURAL,
                                        "v16: paquete edu.udistrital.ChibchaWeb.modelo.servicios.integracion (implementaciones de "
                                        "los puertos de la Capa de Servicios), agregado desde el código.")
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
        for ruta, destino, *alias in CLASES_CODIGO:
            c = leer_clase(RAIZ_CODIGO / ruta)
            clave = alias[0] if alias else c["nombre"]
            tipo_ea = {"interface": "Interface", "enum": "Enumeration", "record": "DataType"}.get(c["tipo"], "Class")
            nota = NOTA_CLASE.format(archivo=ruta)
            oid = self.objeto_modelo(c["nombre"], tipo_ea, p[destino], nota, ESTEREOTIPOS.get(c["nombre"]),
                                     c["abstracta"])
            if clave in self.ids:
                raise SystemExit(f"Clase repetida: {clave}")
            self.ids[clave] = oid
            if alias:
                self.q.agregar_nota_objeto(oid, "No es la clase del Modelo de Dominio del mismo nombre: es la de la "
                                                "transición simulada de la GUI (ADR-003).")
            clases.append((oid, c))
            c["clave"] = clave
            for lit in c["literales"]:
                self.atributo(oid, lit, "", "Public", False, None)
            for f in c["campos"]:
                self.atributo(oid, f["nombre"], f["tipo"], f["vis"], f["estatico"], None)
            for m in c["metodos"]:
                self.operacion(oid, m["nombre"], m["retorno"], m["params"], m["vis"], m["estatico"], m["abstracto"],
                               None, m["constructor"])
        for nombre, destino, padre, params, nota, *ops in CLASES_ANIDADAS:
            oid = self.objeto_modelo(nombre, "Class", p[destino], nota)
            self.ids[nombre] = oid
            self.operacion(oid, nombre, "", params, constructor=True)
            for op in (ops[0] if ops else []):
                self.operacion(oid, *op, vis="Package")
            if padre:
                clases.append((oid, dict(nombre=nombre, padre=padre, interfaces=[], tipo="class")))
        for nombre, padre, _ in BIBLIOTECA:
            if padre:
                self.q.conectar("Generalization", self.ids[nombre], self.ids[padre])
        for oid, c in clases:
            for padre in ([c["padre"]] if c["padre"] else []) + c["interfaces"]:
                nombre_base = re.sub(r"<.*", "", padre)
                prefijo = c.get("clave", "").rpartition(":")[0]
                base = (self.ids.get(f"{prefijo}:{nombre_base}") if prefijo else None) or \
                    self.clase(nombre_base, obligatoria=False)
                if not base:
                    continue
                es_interfaz = self.q.uno("select Object_Type from t_object where Object_ID=?", base) == "Interface"
                tipo = "Realisation" if es_interfaz and c["tipo"] != "interface" else "Generalization"
                self.q.conectar(tipo, oid, base)
        self.clases_codigo = {c["nombre"]: c for _, c in clases}
        # Excepciones del dominio: en el código extienden RuntimeException (la v16 no lo dibujaba).
        for nombre in ("AccesoDenegado", "CatalogoIncompleto", "ErrorAccesoDatos", "TransicionNoPermitida"):
            oid = self.q.uno("select Object_ID from t_object where Name=? and Package_ID=166", nombre)
            self.q.conectar("Generalization", oid, self.ids["RuntimeException"])

    def diagramas_de_clases(self):
        """Un diagrama de clases por paquete nuevo, en cuadrícula, con sus generalizaciones."""
        nombres = {self.paquetes["transicion"]: "Transicion - Repository de la GUI y PostgreSQL",
                   self.paquetes["integracion"]: "Integracion - adaptadores de los puertos",
                   self.paquetes["aplicacion"]: "Aplicacion - composition root",
                   self.paquetes["vista"]: "Vista - pantallas y componentes Swing",
                   self.paquetes["controlador"]: "Controlador - puertos y adaptadores de entrada",
                   self.paquetes["casos_de_uso"]: "Casos de Uso - interactores",
                   self.paquetes["biblioteca"]: "Bibliotecas Java (Swing)"}
        plantilla = self.q.uno("select Diagram_ID from t_diagram where Package_ID=182 order by Diagram_ID limit 1")
        for paquete, objetos in self.por_paquete.items():
            if paquete in (PAQ_DTO, PAQ_PUERTOS, PAQ_PERSISTENCIA):
                diagrama = self.q.diagrama_de(paquete)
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

    def clase(self, nombre: str, obligatoria=True) -> int | None:
        """Clase del modelo por nombre: primero las agregadas desde el código; luego el modelo de la v16 (sin el
        Modelo Relacional, que repite nombres del dominio)."""
        if nombre in self.ids:
            return self.ids[nombre]
        nombre = nombre.removeprefix("dominio:")
        agregadas = set(self.ids.values())
        filas = [f for f in self.q.filas("select o.Object_ID, o.Package_ID from t_object o where o.Name=? and "
                                         "o.Object_Type in ('Class','Interface','DataType','Enumeration') and "
                                         "o.Package_ID not in (184, 187)", nombre) if f[0] not in agregadas]
        if len(filas) > 1:
            dominio = [f for f in filas if self.q.uno("select Parent_ID from t_package where Package_ID=?", f[1]) == 165]
            filas = dominio or filas
        if len(filas) != 1:
            if obligatoria:
                raise SystemExit(f"La clase {nombre} no está en el modelo o está repetida: {filas}")
            return None
        return filas[0][0]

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

    def completar(self, oid: int, nombre: str) -> bool:
        """Operación que el código usa y la clase de la v16 no tiene: se agrega leyendo el código y se anota."""
        clase = self.q.nombre(oid)
        rutas = [r for r in (RAIZ_CODIGO / "modelo").rglob(f"{clase}.java")]
        if len(rutas) != 1:
            return False
        c = leer_clase(rutas[0])
        metodos = [m for m in c["metodos"] if m["nombre"] == nombre]
        if not metodos:
            return False
        for m in metodos:
            self.operacion(oid, m["nombre"], m["retorno"], m["params"], m["vis"], m["estatico"], m["abstracto"],
                           f"v16: agregada desde el código ({rutas[0].relative_to(RAIZ_CODIGO).as_posix()}) porque la "
                           "usa un diagrama de secuencia.", m["constructor"])
        self.log.append(f"{clase}.{nombre}")
        return True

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
def guarda_ea(guarda: str) -> str:
    """EA dibuja la guarda entre corchetes: se guarda sin los corchetes exteriores («[else]  FA-1» → «else  FA-1»)."""
    if not guarda.startswith("["):
        return guarda
    nivel = 0
    for i, ch in enumerate(guarda):
        nivel += ch == "["
        nivel -= ch == "]"
        if nivel == 0:
            return guarda[1:i] + guarda[i + 1:]
    return guarda


def etiqueta_gate(gate) -> str:
    """«Show Labels» de EA 16 (clic derecho → Appearance): el nombre del Gate debajo de la caja. CX es el ancho del
    texto (EA la centra debajo de la caja)."""
    return (f"LBL=CX={ancho_etiqueta(gate.nombre)}:CY=14:OX=0:OY=0:HDN=0:BLD=0:ITA=0:UND=0:CLR=-1:ALN=1:ALT=0:"
            f"ROT=0;")


def ancho_etiqueta(texto: str) -> int:
    return round(4.05 * len(texto)) + 1


class Lifeline:
    def __init__(self, oid: int, nombre: str, clase: str, clasificador: int, ancho: int):
        self.oid, self.nombre, self.clase, self.clasificador, self.ancho = oid, nombre, clase, clasificador, ancho
        self.izquierda = 0
        self.arriba = -50
        self.creada = False
        self.clase_modelo = clase
        self.es_ref = False
        self.declarada = 0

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
        g_diagrama = guid_diagrama(nombre)
        if self.q.uno("select count(*) from t_diagram where ea_guid=?", g_diagrama):
            g_diagrama = guid()  # lo recibe después con reemplazar()
        self.interaccion = self.q.clonar("t_object", "Object_ID", "Object_ID=?", (3081,), dict(
            Name=nombre, Package_ID=paquete, Note=nota, ea_guid=g, CreatedDate=FECHA, ModifiedDate=FECHA,
            Author=AUTOR, Version="16"))
        self.diagrama = self.q.clonar("t_diagram", "Diagram_ID", "Diagram_ID=?", (217,), dict(
            Package_ID=paquete, ParentID=self.interaccion, Name=nombre, Notes=nota, ea_guid=g_diagrama,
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
        self.gates: list[tuple] = []  # (Lifeline del gate, y del mensaje, a_la_izquierda)
        self.nombres_frontera: tuple[str, str] | None = None  # Gates del borde del diagrama (entrada, salida)
        self.notas: list[tuple] = []

    # ----------------------------------------------------------------------------- líneas de vida
    def _ancho(self, texto: str) -> int:
        return max(110, 8 * len(texto) + 30)

    def nueva(self, nombre: str, clase: str, nota: str | None = None, actor=False, reutilizar=None) -> Lifeline:
        """Línea de vida nueva (elemento nuevo en el paquete del DS).

        Un solo diagrama por CU: si el detalle de un método se dibuja dos veces, el participante que ya está en el
        diagrama y no se ejemplificó (clase con métodos estáticos, objeto que llega de un Repository) se reutiliza;
        un objeto que ya tiene «create» es otro objeto en ejecución y recibe su propia línea de vida. Por omisión solo
        se reutilizan las líneas de vida anónimas (``reutilizar`` lo cambia)."""
        if reutilizar is None:
            reutilizar = nombre == ""
        for ll in self.lifelines:
            if reutilizar and not actor and not ll.creada and (ll.nombre, ll.clase_modelo) == (nombre, clase) \
                    and ll.declarada < len(self.mensajes):  # de un detalle anterior, no de la misma lista de participantes
                return ll
        if actor:
            oid = self.q.clonar("t_object", "Object_ID", "Object_ID=?", (3187,), dict(
                Name="Usuario", Package_ID=self.paquete, ParentID=self.interaccion, Note=nota,
                CreatedDate=FECHA, ModifiedDate=FECHA, Classifier=ACTOR_USUARIO))
            ll = Lifeline(oid, "Usuario", "Usuario", ACTOR_USUARIO, 90)
        else:
            clasificador = self.gen.clase(clase)
            oid = self.q.clonar("t_object", "Object_ID", "Object_ID=?", (3188,), dict(
                Name=nombre, Package_ID=self.paquete, ParentID=self.interaccion, Note=nota, Classifier=clasificador,
                CreatedDate=FECHA, ModifiedDate=FECHA, Stereotype=None))
            ll = Lifeline(oid, nombre, clase.split(":")[-1], clasificador,
                          self._ancho(f"{nombre} : {clase.split(':')[-1]}"))
        ll.clase_modelo = clase
        ll.declarada = len(self.mensajes)
        return self._colocar(ll)

    def existente(self, ll: Lifeline) -> Lifeline:
        """Línea de vida que ya existe (ejemplificada en otro diagrama): mismo elemento de EA."""
        for puesta in self.lifelines:
            if puesta.oid == ll.oid:
                return puesta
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
        for extremo in (a, b):
            if getattr(extremo, "frontera", False):
                self.gates.append((extremo, y, False))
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
    OPERADORES = {"alt": 0, "opt": 1, "break": 2, "par": 3, "loop": 4, "critical": 5, "neg": 6, "assert": 7,
                  "strict": 8, "seq": 9, "ignore": 10, "consider": 11}

    @contextmanager
    def frag(self, tipo: str, guarda: str, nota: str | None = None):
        """Fragmento combinado. ``try``: el bloque try va en un Boundary de EA llamado «try» (la región
        interrumpible, convención del profesor) y los catch que se abren con ``operando`` forman un marco a
        continuación: opt si hay un solo catch, alt si hay dos o más."""
        es_try = tipo == "try"
        f = dict(tipo=self.OPERADORES["seq" if es_try else tipo], nota=nota, arriba=self.y + 16,
                 operandos=[[guarda, self.y + 16, len(self.mensajes)]], desde=len(self.mensajes),
                 nivel=len(self.pila), es_try=es_try)
        self.pila.append(f)
        self.y -= 30
        yield self
        self.pila.pop()
        f["abajo"] = self.y + 10
        f["hasta"] = len(self.mensajes)
        self.y -= 16
        if not es_try:
            self.fragmentos.append(f)
            return
        ops = f["operandos"]
        if len(ops) < 2 or not all(g.startswith("[catch") for g, _, _ in ops[1:]):
            raise SystemExit(f"{self.nombre}: try sin catch o con un operando que no es catch: {ops}")
        corte, indice = f["corte"], ops[1][2]
        self.fragmentos.append(dict(tipo=None, nota=f["nota"], arriba=f["arriba"], operandos=[ops[0][:2]],
                                    desde=f["desde"], hasta=indice, nivel=f["nivel"], abajo=corte + 8,
                                    region_try=True))
        self.fragmentos.append(dict(tipo=self.OPERADORES["opt" if len(ops) == 2 else "alt"], nota=None,
                                    arriba=corte, operandos=[o[:2] for o in ops[1:]], desde=indice,
                                    hasta=f["hasta"], nivel=f["nivel"], abajo=f["abajo"],
                                    respaldo=(f["desde"], indice)))

    def operando(self, guarda: str):
        f = self.pila[-1]
        if f["es_try"] and len(f["operandos"]) == 1:
            self.y -= 14
            f["corte"] = self.y
            f["operandos"].append([guarda, self.y, len(self.mensajes)])
            self.y -= 30
            return
        f["operandos"].append([guarda, self.y + 6, len(self.mensajes)])
        self.y -= 22

    # ----------------------------------------------------------------------------- ref y notas
    MARGEN_FRONTERA = 400  # DS llamado: los Gates del borde quedan antes de la primera línea de vida
    LADO_GATE = 14  # caja del Gate («Diagram Gate» de EA): 14 × 14, 2 unidades dentro del borde del ref

    def _gate(self, ref_oid: int, borde: int, a_la_izquierda: bool, nombre: str) -> Lifeline:
        """Gate (MessageEndpoint, NType 2) en el borde del ref del lado del llamador, como lo guarda EA 16 al
        arrastrar un «Diagram Gate»: hijo de la Interaction del DS, sin t_xref. El mensaje termina (o empieza) en
        el borde exterior de la caja."""
        oid = self.q.clonar("t_object", "Object_ID", "Object_ID=?", (ref_oid,), dict(
            Object_Type="MessageEndpoint", NType=2, Name=nombre, Alias=None,
            Stereotype=None, Note=None, Classifier=0, PDATA1=None, PDATA2=None, PDATA3=None, PDATA4=None,
            PDATA5=None, Author="User", Version="1.0", Complexity="1", Backcolor=-1, BorderStyle=3, BorderWidth=-1,
            Fontcolor=-1, Bordercolor=-1, Status="Proposed", Abstract="0", GenType="<none>", Phase="1.0",
            Scope="Public", Package_ID=self.paquete, ParentID=self.interaccion, CreatedDate=FECHA,
            ModifiedDate=FECHA))
        ll = Lifeline(oid, nombre, "gate", 0, 0)
        ll.izquierda = borde + 2 if a_la_izquierda else borde - 2
        ll.es_ref = True
        return ll

    def frontera(self, nombre: str) -> Lifeline:
        """Gate formal en el borde izquierdo del diagrama (DS llamado con ref): por él entra la llamada o sale el
        valor que devuelve. Los Gates del ref en el diagrama que llama llevan el mismo nombre."""
        oid = self.q.clonar("t_object", "Object_ID", "Object_ID=?", (self.interaccion,), dict(
            Object_Type="MessageEndpoint", NType=2, Name=nombre, Alias=None, Stereotype=None, Note=None,
            Classifier=0, PDATA1=None, PDATA2=None, PDATA3=None, PDATA4=None, PDATA5=None, Author="User",
            Version="1.0", Complexity="1", Backcolor=-1, BorderStyle=3, BorderWidth=-1, Fontcolor=-1, Bordercolor=-1,
            Status="Proposed", Abstract="0", GenType="<none>", Phase="1.0", Scope="Public", Package_ID=self.paquete,
            ParentID=self.interaccion, CreatedDate=FECHA, ModifiedDate=FECHA))
        if not self.lifelines:  # espacio para la flecha y las etiquetas antes de la primera línea de vida
            self.x += self.MARGEN_FRONTERA
        ll = Lifeline(oid, nombre, "gate", 0, 0)
        # la caja se corre lo justo para que la etiqueta, centrada debajo, no quede cortada en el borde
        ll.izquierda = max(0, ancho_etiqueta(nombre) // 2 - self.LADO_GATE // 2) + self.LADO_GATE
        ll.es_ref = True
        ll.frontera = True
        return ll

    def ref(self, sub: "Secuencia", sobre: list[Lifeline], llamador: Lifeline, operacion: str, args: str = "",
            ret: str = "void", retorno: str = "", nota: str | None = None):
        """Ocurrencia de interacción (ref) hacia otro DS principal, con Gates en el borde del lado del llamador:
        la llamada termina en el Gate de entrada y el retorno sale del Gate de salida."""
        oid = self.q.clonar("t_object", "Object_ID", "Object_ID=?", (3104,), dict(
            Name=sub.nombre, Package_ID=self.paquete, ParentID=self.interaccion, Classifier=sub.interaccion,
            Note=nota or f"ref: «{sub.nombre}».", CreatedDate=FECHA, ModifiedDate=FECHA))
        izq = min(l.izquierda for l in sobre) - 20
        der = max(max(l.izquierda + l.ancho for l in sobre) + 20, izq + 320)
        if izq <= llamador.centro <= der:
            raise SystemExit(f"{self.nombre}: el llamador {llamador} queda dentro del ref «{sub.nombre}»")
        a_la_izquierda = llamador.centro < izq
        borde = izq if a_la_izquierda else der
        arriba = self.y + 6
        self.y -= 28
        nombre_entrada, nombre_salida = sub.nombres_frontera or (operacion, retorno)
        entrada = self._gate(oid, borde, a_la_izquierda, nombre_entrada)
        self.gates.append((entrada, self.y, a_la_izquierda))
        self.m(llamador, entrada, operacion, args, ret)
        # También con retorno void el retorno sale de su propio Gate: si saliera del de entrada, EA lo dibuja desde
        # el borde del ref, sin Gate.
        salida = self._gate(oid, borde, a_la_izquierda, nombre_salida or nombre_entrada)
        self.gates.append((salida, self.y, a_la_izquierda))
        self.r(salida, llamador, retorno)
        self.refs.append((oid, izq, der, arriba, self.y + 10))
        self.y -= 24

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
            if not usados and "respaldo" in f:  # catch vacío: mismo ancho que su try
                usados = [x for cid, a, b, y in self.mensajes[slice(*f["respaldo"])] for x in (a, b)]
            if not usados:
                raise SystemExit(f"Fragmento vacío en {self.nombre}: {f['operandos']}")
            izq = min(l.izquierda for l in usados) - 30 + 8 * f["nivel"]
            der = max(l.izquierda + l.ancho for l in usados) + 30 - 8 * f["nivel"]
            for _, r_izq, r_der, r_arriba, r_fondo in self.refs:  # un ref dentro del marco no lo atraviesa
                if r_arriba <= f["arriba"] and r_fondo >= f["abajo"]:
                    izq = min(izq, r_izq - 30 + 8 * f["nivel"])
                    der = max(der, r_der + 30 - 8 * f["nivel"])
            if f.get("region_try"):  # región interrumpible: Boundary de EA (rectángulo) con el nombre «try»
                autor = self.q.uno("select Author from t_object where Object_ID=3214")
                oid = self.q.clonar("t_object", "Object_ID", "Object_ID=?", (PLANTILLA_BOUNDARY,), dict(
                    Name="try", Note=f["nota"] or "", Author=autor, Package_ID=self.paquete,
                    ParentID=self.interaccion, CreatedDate=FECHA, ModifiedDate=FECHA))
                self.q.con.execute("insert into t_diagramobjects (Diagram_ID, Object_ID, RectTop, RectLeft, "
                                   "RectRight, RectBottom, Sequence, ObjectStyle) values (?,?,?,?,?,?,?,?)",
                                   (self.diagrama, oid, f["arriba"], izq, der, f["abajo"], 20 + f["nivel"],
                                    f"DUID={duid()};ImageID=0;"))
                continue
            oid = self.q.clonar("t_object", "Object_ID", "Object_ID=?", (3214,), dict(
                NType=f["tipo"], Note=f["nota"] or "", Package_ID=self.paquete, ParentID=self.interaccion,
                CreatedDate=FECHA, ModifiedDate=FECHA))
            g = self.q.uno("select ea_guid from t_object where Object_ID=?", oid)
            partes = []
            ops = f["operandos"]
            for i, (guarda, arriba, *_) in enumerate(ops):
                fondo = ops[i + 1][1] if i + 1 < len(ops) else f["abajo"]
                partes.append(f"@PAR;Name={guarda_ea(guarda)};Size={arriba - fondo};GUID={guid()};@ENDPAR;")
            partes.reverse()  # EA 16 guarda los operandos de abajo hacia arriba
            self.q.con.execute("insert into t_xref (XrefID, Name, Type, Visibility, Partition, Description, Client, "
                               "Supplier) values (?, 'Partitions', 'element property', 'Public', '0', ?, ?, '<none>')",
                               (guid(), "".join(partes), g))
            self.q.con.execute("insert into t_diagramobjects (Diagram_ID, Object_ID, RectTop, RectLeft, RectRight, "
                               "RectBottom, Sequence, ObjectStyle) values (?,?,?,?,?,?,?,?)",
                               (self.diagrama, oid, f["arriba"], izq, der, f["abajo"], 20 + f["nivel"],
                                f"InteractionFragmentDUID={duid()};"))
        for oid, izq, der, arriba, fondo in self.refs:
            self.q.con.execute("insert into t_diagramobjects (Diagram_ID, Object_ID, RectTop, RectLeft, RectRight, "
                               "RectBottom, Sequence, ObjectStyle) values (?,?,?,?,?,?,?,?)",
                               (self.diagrama, oid, arriba, izq, der, fondo, 60, f"DUID={duid()};"))
        arriba = -50
        for texto, ancho, alto in self.notas:
            oid = self.q.clonar("t_object", "Object_ID", "Object_ID=?", (3222,), dict(
                Note=texto, Package_ID=self.paquete, CreatedDate=FECHA, ModifiedDate=FECHA))
            self.q.con.execute("insert into t_diagramobjects (Diagram_ID, Object_ID, RectTop, RectLeft, RectRight, "
                               "RectBottom, Sequence, ObjectStyle) values (?,?,?,?,?,?,?,?)",
                               (self.diagrama, oid, arriba, self.x + 20, self.x + 20 + ancho, arriba - alto, 200,
                                f"DUID={duid()};"))
            arriba -= alto + 20
        for gate, y, a_la_izquierda in self.gates:
            izq = gate.izquierda if a_la_izquierda else gate.izquierda - self.LADO_GATE
            self.q.con.execute("insert into t_diagramobjects (Diagram_ID, Object_ID, RectTop, RectLeft, RectRight, "
                               "RectBottom, Sequence, ObjectStyle) values (?,?,?,?,?,?,?,?)",
                               (self.diagrama, gate.oid, y + self.LADO_GATE // 2, izq, izq + self.LADO_GATE,
                                y - self.LADO_GATE // 2, 1, f"DUID={duid()};" + etiqueta_gate(gate)))
        self._espaciar_mensajes()
        self._ordenar_capas()
        self.q.con.execute("update t_diagram set cx=?, cy=? where Diagram_ID=?", (self.x + 600, -abajo + 60,
                                                                                    self.diagrama))

    # EA 16 recalcula la Y de cada mensaje al abrir el DS: el primero va en Y_PRIMER_MENSAJE + SY y cada uno de los
    # demás SEPARACION_EA por debajo del inicio del anterior, más su SY. SY se guarda en PDATA5 («SX=0;SY=n;»); sin
    # él EA junta los mensajes y los marcos (try, fragmentos, ref y Gates) quedan fuera de lugar.
    Y_PRIMER_MENSAJE = -135
    SEPARACION_EA = 35

    def _espaciar_mensajes(self):
        anterior = None
        for cid, _, _, y in self.mensajes:
            sy = y - self.Y_PRIMER_MENSAJE if anterior is None else y - anterior + self.SEPARACION_EA
            pdata5 = re.sub(r"^SX=-?\d+;SY=-?\d+;", "",
                            self.q.uno("select PDATA5 from t_connector where Connector_ID=?", cid) or "")
            self.q.con.execute("update t_connector set PDATA5=? where Connector_ID=?",
                               ((f"SX=0;SY={sy};" if sy else "") + pdata5, cid))
            anterior = y

    # Orden de capas que guarda EA 16 (t_diagramobjects.Sequence: el menor se dibuja encima). Si el ref queda encima
    # de sus Gates, EA no los muestra.
    CAPAS = ("MessageEndpoint", "InteractionOccurrence", "InteractionFragment", "Actor", "Sequence", "Boundary")

    def _ordenar_capas(self):
        filas = self.q.filas("select d.Instance_ID, o.Object_Type, d.Sequence from t_diagramobjects d join t_object o "
                             "on o.Object_ID=d.Object_ID where d.Diagram_ID=?", self.diagrama)
        capa = {t: i for i, t in enumerate(self.CAPAS)}
        filas.sort(key=lambda f: (capa.get(f[1], len(self.CAPAS)), f[2], f[0]))
        for orden, (instancia, _, _) in enumerate(filas, 1):
            self.q.con.execute("update t_diagramobjects set Sequence=? where Instance_ID=?", (orden, instancia))

    # ----------------------------------------------------------------------------- validación
    def auditar(self) -> list[str]:
        """Cada mensaje (llamada, «create» y retorno) une dos elementos que están en el diagrama: una línea de vida, el
        actor o el marco de un ref (gate). Ninguna flecha queda suelta."""
        en_diagrama = {r[0]: r[1] for r in self.q.filas(
            "select d.Object_ID, o.Object_Type from t_diagramobjects d join t_object o on o.Object_ID=d.Object_ID "
            "where d.Diagram_ID=?", self.diagrama)}
        errores = []
        for cid, inicio, fin, nombre in self.q.filas("select Connector_ID, Start_Object_ID, End_Object_ID, Name from "
                                                    "t_connector where DiagramID=? and Connector_Type='Sequence'",
                                                    self.diagrama):
            for extremo in (inicio, fin):
                if en_diagrama.get(extremo) not in ("Sequence", "Actor", "MessageEndpoint"):
                    errores.append(f"{self.nombre}: el mensaje «{nombre}» ({cid}) no termina en una línea de vida, "
                                   f"el actor o un gate")
        return errores

    def validar(self) -> list[str]:
        errores = self.auditar()
        for cid, a, b, y in self.mensajes:
            nombre, sub, ret = self.q.con.execute("select Name, SubType, PDATA4 from t_connector where Connector_ID=?",
                                                  (cid,)).fetchone()
            if ret == "1" or ACTOR_USUARIO in (a.clasificador, b.clasificador) or b.es_ref:
                continue
            if sub == "New":
                op = getattr(b, "constructor", "").split(".")[-1]
                if b.clase in self.gen.biblioteca:
                    if not self.gen.tiene_operacion(b.clasificador, op):
                        errores.append(f"{self.nombre}: falta el constructor {op} en OPERACIONES_BIBLIOTECA")
                    continue
                if op not in (b.clase, ) and not self.gen.tiene_operacion(b.clasificador, op) \
                        and not self.gen.completar(b.clasificador, op):
                    errores.append(f"{self.nombre}: «create» {op} no es constructor ni fábrica de {b.clase}")
                continue
            if "." in nombre or nombre in ("super",):
                continue  # llamada a un campo del propio objeto (p. ej. tarjetas.show) o al constructor padre
            if self.gen.tiene_operacion(b.clasificador, nombre) or self.gen.completar(b.clasificador, nombre):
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


# ------------------------------------------------------------------------------------------------ reemplazo
def reemplazar(q: Qea, viejo: int, nuevo: Secuencia):
    """Borra el DS de la v15 (interacción ``viejo``, su diagrama, líneas de vida, mensajes, fragmentos, ref y notas)
    y le pasa su ea_guid al DS nuevo, para que su ID estable (ids.json) no cambie."""
    viejo_diagrama = int(q.uno("select PDATA1 from t_object where Object_ID=?", viejo))
    guid_interaccion = q.uno("select ea_guid from t_object where Object_ID=?", viejo)
    guid_diagrama = q.uno("select ea_guid from t_diagram where Diagram_ID=?", viejo_diagrama)
    borrar = [r[0] for r in q.filas("select Object_ID from t_object where ParentID=?", viejo)] + [viejo]
    borrar += [r[0] for r in q.filas(
        "select o.Object_ID from t_object o join t_diagramobjects d on d.Object_ID=o.Object_ID where d.Diagram_ID=? "
        "and o.Object_Type in ('Note','Text') and not exists (select 1 from t_diagramobjects x where "
        "x.Object_ID=o.Object_ID and x.Diagram_ID<>?)", viejo_diagrama, viejo_diagrama)]
    marcas = ",".join("?" * len(borrar))
    conectores = [r[0] for r in q.filas(f"select Connector_ID from t_connector where DiagramID=? or Start_Object_ID in "
                                        f"({marcas}) or End_Object_ID in ({marcas})", viejo_diagrama, *borrar, *borrar)]
    for cid in conectores:
        g = q.uno("select ea_guid from t_connector where Connector_ID=?", cid)
        q.con.execute("delete from t_xref where Client=?", (g,))
        q.con.execute("delete from t_diagramlinks where ConnectorID=?", (cid,))
        q.con.execute("delete from t_connector where Connector_ID=?", (cid,))
    tablas = [r[0] for r in q.filas("select name from sqlite_master where type='table'")]
    for oid in borrar:
        g = q.uno("select ea_guid from t_object where Object_ID=?", oid)
        q.con.execute("delete from t_xref where Client=?", (g,))
        for tabla in tablas:
            columnas = [r[1] for r in q.con.execute(f"pragma table_info({tabla})")]
            if "Object_ID" in columnas and tabla != "t_object":
                q.con.execute(f"delete from {tabla} where Object_ID=?", (oid,))
        q.con.execute("delete from t_object where Object_ID=?", (oid,))
    q.con.execute("delete from t_diagramobjects where Diagram_ID=?", (viejo_diagrama,))
    q.con.execute("delete from t_diagram where Diagram_ID=?", (viejo_diagrama,))
    q.con.execute("update t_object set Classifier=? where Classifier=?", (nuevo.interaccion, viejo))
    q.con.execute("update t_object set ea_guid=? where Object_ID=?", (guid_interaccion, nuevo.interaccion))
    q.con.execute("update t_diagram set ea_guid=? where Diagram_ID=?", (guid_diagrama, nuevo.diagrama))


# ------------------------------------------------------------------------------------------------ dominio
PAQ_DOMINIO = 165


def subarbol(q: Qea, raiz: int) -> set[int]:
    paquetes, pendientes = set(), [raiz]
    while pendientes:
        p = pendientes.pop()
        paquetes.add(p)
        pendientes += [r[0] for r in q.filas("select Package_ID from t_package where Parent_ID=?", p)]
    return paquetes


JAVA_LANG = {"Exception", "RuntimeException", "System", "Integer"}


def aplicar_bce(q: Qea, gen: "Generador", diagramas: dict) -> dict[str, int]:
    """Estereotipos BCE de las líneas de vida (CLAUDE.md §4.3, elementos Boundary, Control y Entity de la caja de
    herramientas de secuencia de EA): «boundary» para la vista y el controlador (pantallas, widgets Swing y
    adaptadores de entrada), «control» para la Capa de Servicios (interactores, DTO y puertos) y «entity» para el
    Modelo de Dominio. Las clases de App, la transición, la persistencia, la integración y java.lang no son de esas
    tres capas y quedan sin estereotipo."""
    boundary = subarbol(q, gen.paquetes["vyc"]) - subarbol(q, gen.paquetes["aplicacion"]) - \
        subarbol(q, gen.paquetes["transicion"])
    boundary |= {gen.paquetes["biblioteca"]}
    control = subarbol(q, PAQ_CAPA_SERVICIOS) | {PAQ_DTO, PAQ_PUERTOS} | subarbol(q, gen.paquetes["casos_de_uso"])
    entity = subarbol(q, PAQ_DOMINIO)
    cuenta = {"boundary": 0, "control": 0, "entity": 0}
    vistos = set()
    for s in diagramas.values():
        for ll in s.lifelines:
            if ll.oid in vistos or getattr(ll, "es_ref", False):
                continue
            vistos.add(ll.oid)
            fila = q.filas("select o.Object_Type, c.Package_ID, c.Name from t_object o join t_object c on "
                           "c.Object_ID=o.Classifier where o.Object_ID=?", ll.oid)
            if not fila or fila[0][0] != "Sequence":
                continue
            _, paquete, nombre = fila[0]
            estereotipo = ("boundary" if paquete in boundary and nombre not in JAVA_LANG else
                           "control" if paquete in control else "entity" if paquete in entity else None)
            if not estereotipo:
                continue
            cuenta[estereotipo] += 1
            g = q.uno("select ea_guid from t_object where Object_ID=?", ll.oid)
            guid_nuevo = guid()
            q.con.execute("update t_object set Stereotype=? where Object_ID=?", (estereotipo, ll.oid))
            q.con.execute("delete from t_xref where Client=? and Name='Stereotypes'", (g,))
            q.con.execute("insert into t_xref (XrefID, Name, Type, Visibility, Partition, Client, Supplier, Description) values "
                          "(?, 'Stereotypes', 'element property', 'Public', '0', ?, '<none>', ?)",
                          (guid_nuevo, g, f"@STEREO;Name={estereotipo};@ENDSTEREO;"))
    return cuenta


def tipar_enumeraciones(q: Qea) -> list[str]:
    """Modelo de Dominio (UML 2.x, regla del usuario 2026-12-02): ningún atributo se tipa con una Enumeration. Se
    tipa con el tipo concreto con que se guarda (String: el nombre del literal; PostgreSQL lo guarda como texto) y la
    «enumeration» queda aparte, con su dependencia, como catálogo de valores permitidos."""
    paquetes, pendientes = [], [PAQ_DOMINIO]
    while pendientes:
        p = pendientes.pop()
        paquetes.append(p)
        pendientes += [r[0] for r in q.filas("select Package_ID from t_package where Parent_ID=?", p)]
    marcas = ",".join("?" * len(paquetes))
    enumeraciones = {str(r[0]): r[1] for r in q.filas(
        f"select Object_ID, Name from t_object where Object_Type='Enumeration' and Package_ID in ({marcas})", *paquetes)}
    cambios = []
    for aid, clase, nombre, tipo, clasificador, notas in q.filas(
            f"select a.ID, o.Name, a.Name, a.Type, a.Classifier, a.Notes from t_attribute a join t_object o on "
            f"o.Object_ID=a.Object_ID where o.Object_Type='Class' and o.Package_ID in ({marcas})", *paquetes):
        if clasificador not in enumeraciones and tipo not in enumeraciones.values():
            continue
        nota = (f"Valores permitidos: los literales de la «enumeration» {tipo} (se guarda el nombre del literal "
                f"como texto).")
        q.con.execute("update t_attribute set Type='String', Classifier='0', Notes=? where ID=?",
                      ((notas + "\n" if notas else "") + nota, aid))
        cambios.append(f"{clase}.{nombre}: {tipo} → String")
    return cambios


# ------------------------------------------------------------------------------------------------ main
# Interacciones de la v15 que se reemplazan (sus ea_guid pasan a los DS nuevos).
INTERACCION_V15 = {"ACC-002": 3081, "ACC-004": 3078, "ACC-005": 3079, "ACC-006": 3080}
NOTAS_PAQUETE = {
    "ACC-001 Cargar Interfaz": "DS-ACC-001 Cargar Interfaz («Iniciar aplicación»): App.main ejemplifica la ventana, las "
                               "pantallas de acceso y sus widgets hasta ventana.setVisible(true). Los demás diagramas "
                               "de secuencia reutilizan estas líneas de vida (from «ACC-001 Cargar Interfaz»).",
    "ACC-002 Iniciar Sesion": "DS-ACC-002 Iniciar Sesion tomado del código: del clic en «Iniciar sesión» hasta la "
                              "ventana principal con los módulos del rol.",
    "ACC-003 Recuperar Contraseña": "DS-ACC-003 Recuperar Contraseña tomado del código: del clic en «¿Olvidó su "
                                    "contraseña? Recuperarla» hasta la nueva contraseña guardada.",
    "CLI-002 Modificar Perfil Cliente": "DS-CLI-002 Modificar Perfil Cliente tomado del código: de la tarjeta "
                                        "«Modificar Perfil» hasta los cambios guardados; incluye ACC-005 con ref.",
    "ACC-005 Validar Datos": "DS-ACC-005 Validar Datos tomado del código (ValidarDatos, incluido por ACC-004).",
    "ACC-006 Realizar Autenticacion en Dos Pasos": "DS-ACC-006 tomado del código: verificación del correo con un "
                                                   "código (VerificacionCorreoDialog, incluido por ACC-004).",
    "ACC-004 Crear Perfil": "DS-ACC-004 Crear Perfil tomado del código: del clic en «Crear perfil de cliente» hasta "
                            "el perfil guardado.",
}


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
    paquetes = {n: gen.paquete(n, PAQ_SECUENCIA, nota) for n, nota in NOTAS_PAQUETE.items()}
    import ds_acc_001
    import ds_acc_002
    import ds_acc_003
    import ds_acc_004
    import ds_cli_002
    acc_002 = Secuencia(gen, paquetes["ACC-002 Iniciar Sesion"], "ACC-002 Iniciar Sesion",
                        "DS-ACC-002: del clic en «Iniciar sesión» hasta la ventana principal. Fuente: "
                        "IniciarSesionPanel, IniciarSesionControlador, IniciarSesion, VentanaPrincipal.")
    diagramas = ds_acc_001.construir(gen, paquetes["ACC-001 Cargar Interfaz"], Secuencia, acc_002)
    diagramas.update(ds_acc_002.construir(gen, paquetes["ACC-002 Iniciar Sesion"], Secuencia, acc_002))
    acc_003 = Secuencia(gen, paquetes["ACC-003 Recuperar Contraseña"], "ACC-003 Recuperar Contraseña",
                        "DS-ACC-003: del clic en «¿Olvidó su contraseña? Recuperarla» hasta la nueva contraseña "
                        "guardada. Fuente: RecuperarContrasenaPanel, RecuperarContrasenaControlador, "
                        "SolicitarRecuperacion, RestablecerCredencial.")
    diagramas.update(ds_acc_003.construir(gen, paquetes["ACC-003 Recuperar Contraseña"], Secuencia, acc_003))
    diagramas.update(ds_acc_004.construir(gen, paquetes, Secuencia))
    cli_002 = Secuencia(gen, paquetes["CLI-002 Modificar Perfil Cliente"], "CLI-002 Modificar Perfil Cliente",
                        "DS-CLI-002: de la tarjeta «Modificar Perfil» hasta los cambios guardados. Fuente: "
                        "ModificarPerfilClientePanel, ModificarPerfilClienteControlador, ValidarDatosControlador, "
                        "ModificarPerfilCliente, AplicadorDatosPerfil; ACC-005 por ref.")
    diagramas.update(ds_cli_002.construir(gen, paquetes["CLI-002 Modificar Perfil Cliente"], Secuencia, cli_002,
                                          diagramas["ACC-005 Validar Datos"]))
    errores = []
    for s in diagramas.values():
        s.cerrar()
        errores += s.validar()
    gen.diagramas_de_clases()
    if errores:
        print("\n".join(errores), file=sys.stderr)
        q.con.rollback()
        return 1
    for codigo, viejo in INTERACCION_V15.items():
        nuevo = next((s for n, s in diagramas.items() if n.startswith(codigo + " ")), None)
        if nuevo is None:
            raise SystemExit(f"Falta el DS nuevo de {codigo}")
        reemplazar(q, viejo, nuevo)
    bce = aplicar_bce(q, gen, diagramas)
    tipados = tipar_enumeraciones(q)
    q.con.commit()
    q.con.execute("vacuum")
    for s in diagramas.values():
        print(f"{s.nombre}: {len(s.lifelines)} líneas de vida, {len(s.mensajes)} mensajes, "
              f"{len(s.fragmentos)} fragmentos, {len(s.refs)} ref")
    print("Estereotipos BCE de las líneas de vida: " + ", ".join(f"«{k}» {v}" for k, v in bce.items()))
    print("Atributos del dominio tipados con String en lugar de una Enumeration: " + ", ".join(tipados))
    if gen.log:
        print("Operaciones agregadas a clases de la v16 porque las usa un DS: " + ", ".join(sorted(set(gen.log))))
    return 0


if __name__ == "__main__":
    sys.exit(main())

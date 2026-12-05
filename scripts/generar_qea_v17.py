#!/usr/bin/env python3
"""Genera la v17 del modelo de EA (.qea) a partir de la v16 aplicando el plan de cambios del 05/12/2026.

La v16 NUNCA se modifica: se copia y solo se escribe la copia. Aplica los puntos 1 a 6 y la sección 8 del plan
(`Plan-cambios-qea-v16.md`) con las decisiones del usuario:

- D1: el Iterator se queda sobre Venta/Distribuidor, marcado «fuera de alcance» (no se mueve a Pagador).
- D2: implementaciones = `Servicio` + nombre del caso de uso.
- D3: tres interfaces de consulta (ConsultarCliente, ConsultarDistribuidor, ConsultarEmpleado).
- D4: lo que está fuera del contrato NO se borra: se conserva con el estereotipo «fuera de alcance» (también los
  casos de uso de P16 y los elementos de MIG y DIST-005…007 que el plan mandaba borrar).

Uso:
    git worktree add /tmp/base cbeb686   # código anterior al plan (las clases que se fusionan)
    python scripts/generar_qea_v17.py docs/modelo/fuente/<v16>.qea docs/modelo/fuente/<v17>.qea \
        --cambios docs/modelo/fuente/CAMBIOS-v17.md --codigo-base /tmp/base --codigo-final .
"""
from __future__ import annotations

import argparse
import re
import shutil
import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent))
from fuente_java import leer_clase  # noqa: E402
from qea_base import Modelo, sembrar  # noqa: E402

RAIZ = Path(__file__).resolve().parent.parent
CODIGO = RAIZ / "app/src/main/java/edu/udistrital/ChibchaWeb"
USECASES = CODIGO / "modelo/servicios/usecases"
# Código final (rama del hilo de código, PR 20) para alinear las clases que el plan dejó "por confirmar".
FINAL = CODIGO
FUERA = "fuera de alcance"
NOTA_FUERA = ("v17 «fuera de alcance»: pertenece a un caso de uso de la cláusula segunda del contrato "
              "(DIST-005…007, DOM-003 o MIG-001…003). Se conserva para una iteración futura y no se desarrolla en "
              "esta (decisión D4 del 05/12/2026).")

# ------------------------------------------------------------------------------------------------ paquetes v16
P_ACTORES, P_DA = 2, 4
P_DOMINIO = list(range(166, 176))
P_COMUN, P_ACCESO, P_PERFILES, P_CLIENTES, P_EMPLEADOS, P_DIST, P_PAGOS, P_DOMINIOS, P_SOPORTE, P_MIG = P_DOMINIO
P_REPOS, P_CAPA, P_SERV_APP, P_VALIDACION, P_PUERTOS, P_DTO = 176, 177, 178, 179, 180, 181
P_PERSIST, P_GATEWAYS, P_RELACIONAL, P_VISTAS, P_CONTINGENCIA = 182, 183, 184, 186, 187
P_CONTROLADOR, P_INTERACTORES, P_INTEGRACION = 201, 202, 204
P_SECUENCIA = list(range(206, 213))

# ------------------------------------------------------------------------------------------------ punto 1
# (CU, interfaz, implementación, [(clase del código v16, operación de la interfaz)], requerimientos)
CASOS = [
    ("ACC-001", "CargarInterfaz", "ServicioCargarInterfaz", [("CargarInterfaz", "cargarInterfaz")], "RF-31"),
    ("ACC-002", "IniciarSesion", "ServicioIniciarSesion", [("IniciarSesion", "iniciarSesion")], "RF-29, RF-31"),
    ("ACC-003", "RecuperarContrasena", "ServicioRecuperarContrasena",
     [("SolicitarRecuperacion", "solicitarRecuperacion"), ("RestablecerCredencial", "restablecerCredencial")],
     "RF-31"),
    ("ACC-004", "CrearPerfil", "ServicioCrearPerfil",
     [("ValidarRegistroCliente", "validarRegistro"), ("CrearPerfilCliente", "crearPerfilCliente")], "RF-01"),
    ("ACC-005", "ValidarDatos", "ServicioValidarDatos",
     [("ValidarDatos", "validarDatos"), ("VerificarTarjeta", "verificarTarjeta")], "RF-04"),
    ("ACC-006", "RealizarAutenticacionEnDosPasos", "ServicioAutenticacionEnDosPasos",
     [("EnviarCodigoVerificacion", "enviarCodigo"), ("VerificarCodigo", "verificarCodigo")], ""),
    ("CLI-002", "ModificarPerfilCliente", "ServicioModificarPerfilCliente",
     [("ModificarPerfilCliente", "modificarPerfilCliente")], "RF-02"),
    ("CLI-003", "EliminarPerfilCliente", "ServicioEliminarPerfilCliente",
     [("ListarSolicitudesEliminacion", "listarSolicitudes"), ("EliminarPerfilCliente", "eliminarPerfilCliente")],
     "RF-03"),
    ("CLI-004", "OrdenarEliminacionPerfilCliente", "ServicioOrdenarEliminacionPerfilCliente",
     [("OrdenarEliminacionPerfil", "ordenarEliminacion")], ""),
    ("EMP-002", "CrearPerfilEmpleado", "ServicioCrearPerfilEmpleado",
     [("CrearPerfilEmpleado", "crearPerfilEmpleado")], "RF-05"),
    ("EMP-003", "ModificarPerfilEmpleado", "ServicioModificarPerfilEmpleado",
     [("ModificarPerfilEmpleado", "modificarPerfilEmpleado")], "RF-06"),
    ("EMP-004", "EliminarPerfilEmpleado", "ServicioEliminarPerfilEmpleado",
     [("EliminarPerfilEmpleado", "eliminarPerfilEmpleado")], "RF-07"),
    ("DIST-002", "CrearPerfilDistribuidor", "ServicioCrearPerfilDistribuidor",
     [("CrearPerfilDistribuidor", "crearPerfilDistribuidor")], "RF-08"),
    ("DIST-003", "ModificarPerfilDistribuidor", "ServicioModificarPerfilDistribuidor",
     [("ModificarPerfilDistribuidor", "modificarPerfilDistribuidor")], "RF-09"),
    ("DIST-004", "EliminarPerfilDistribuidor", "ServicioEliminarPerfilDistribuidor",
     [("EliminarPerfilDistribuidor", "eliminarPerfilDistribuidor")], "RF-10"),
    ("CONS-002", "ConsultarCliente", "ServicioConsultas", [], "RF-12, RF-15"),
    ("CONS-003", "ConsultarDistribuidor", "ServicioConsultas", [], "RF-13, RF-15"),
    ("CONS-004", "ConsultarEmpleado", "ServicioConsultas", [], "RF-14, RF-15"),
    ("DOM-002", "SolicitarRegistroDominio", "ServicioSolicitarRegistroDominio",
     [("ValidarSolicitudDominio", "validarSolicitud"), ("SolicitarRegistroDominio", "solicitarRegistro")],
     "RF-18, RF-19, RF-20"),
    ("PAG-002", "CargarPagoATarjetaDeCredito", "ServicioCargarPago",
     [("ListarPagadores", "listarPagadores"), ("CargarPago", "cargarPago")], "RF-16, RF-17"),
    ("TCK-002", "GenerarTicket", "ServicioGenerarTicket", [("GenerarTicket", "generarTicket")], "RF-23"),
    ("TCK-003", "ConsultarTickets", "ServicioConsultarTickets", [("ConsultarTickets", "consultarTickets")], "RF-25"),
    ("TCK-004", "EscalarTicket", "ServicioEscalarTicket", [("EscalarTicket", "escalarTicket")], "RF-24"),
    ("TCK-005", "ResolverTicket", "ServicioResolverTicket",
     [("AtenderTicket", "tomarTicket"), ("ResolverTicket", "resolverTicket")], "RF-26"),
]
CONSULTAS = {  # interfaz → operaciones de ServicioConsultas que declara
    "ConsultarCliente": ["alcanceClientes", "consultarClientes", "consultarDetalleCliente"],
    "ConsultarDistribuidor": ["alcanceDistribuidores", "consultarDistribuidores", "consultarDetalleDistribuidor"],
    "ConsultarEmpleado": ["alcanceEmpleados", "consultarEmpleados", "consultarDetalleEmpleado"],
}
APOYO_V16 = ["RegistroEnCurso", "VerificacionEnCurso", "EnsambladorPersona", "AplicadorDatosPerfil",
             "LectorParametros", "CatalogosPerfil", "Candidata"]
APOYO_NUEVAS = ["DatosSolicitudes", "ResumenesTicket"]
# Tipo de la v16 (clase del código) → interfaz de la v17, para atributos y parámetros que la usan.
TIPO_INTERFAZ = {vieja: interfaz for _, interfaz, _, pares, _ in CASOS for vieja, _ in pares}
TIPO_INTERFAZ["IServicioConsultas"] = "ConsultarCliente"
PUERTOS_DE = {  # punto 1.5: dependencias de las implementaciones hacia los puertos
    "ServicioCargarPago": ["IPasarelaPago"], "ServicioValidarDatos": ["IPasarelaPago"],
    "ServicioSolicitarRegistroDominio": ["IRegistradorDominios", "IGeneradorXml"],
    "ServicioRecuperarContrasena": ["INotificador"], "ServicioAutenticacionEnDosPasos": ["INotificador"],
    "ServicioOrdenarEliminacionPerfilCliente": ["INotificador"],
}
SERVICIOS_V9_FUERA = ["ServicioComisiones", "IServicioComisiones", "ServicioMigracion", "IServicioMigracion"]

# ------------------------------------------------------------------------------------------------ punto 2
REPOS_JPA_BORRAR = [
    "RepositorioAreasEmpleadoJpa", "RepositorioCatalogoJpa", "RepositorioCategoriasDistribuidorJpa",
    "RepositorioClientesJpa", "RepositorioDistribuidoresJpa", "RepositorioEmpleadosJpa", "RepositorioFranquiciasJpa",
    "RepositorioModulosJpa", "RepositorioNivelesSoporteJpa", "RepositorioPeriodosPagoJpa", "RepositorioPermisosJpa",
    "RepositorioPlanesHostingJpa", "RepositorioTiposIdentificacionJpa",
]
REPOS_JPA_FUERA = ["RepositorioChequesJpa", "RepositorioMigracionJpa"]
REPOS_JPA = {  # repositorio → (usa EscritorPersonaJpa, operaciones de MapeadorJpa que usa)
    "RepositorioPersonasJpa": (True, ["persona"]),
    "RepositorioUsuariosJpa": (False, ["usuario", "persona"]),
    "RepositorioRolesJpa": (False, ["rol"]),
    "RepositorioParametrosJpa": (False, ["parametro"]),
    "RepositoriosCatalogoJpa": (False, ["tipo", "franquicia", "area", "nivel", "categoria", "plan", "periodo"]),
    "RepositorioTicketsJpa": (False, ["persona", "nivel"]),
    "RepositorioSolicitudesEliminacionJpa": (False, ["solicitud", "persona"]),
    "RepositorioCargosJpa": (False, []),
    "RepositorioSolicitudesDominioJpa": (False, []),
}
MAPEADOR = [  # operación, tabla, clase de dominio
    ("persona", "persona", "Persona"), ("usuario", "usuario", "Usuario"), ("rol", "rol", "Rol"),
    ("modulo", "modulo_sistema", "ModuloSistema"), ("parametro", "parametro_sistema", "ParametroSistema"),
    ("tipo", "tipo_identificacion", "TipoIdentificacion"), ("franquicia", "franquicia_tarjeta", "FranquiciaTarjeta"),
    ("area", "area_empleado", "AreaEmpleado"), ("nivel", "nivel_soporte", "NivelSoporte"),
    ("categoria", "categoria_distribuidor", "CategoriaDistribuidor"), ("plan", "plan_hosting", "PlanHosting"),
    ("periodo", "periodo_pago", "PeriodoPago"), ("solicitud", "solicitud_eliminacion", "SolicitudEliminacion"),
]
CATALOGOS = ["IRepositorioTiposIdentificacion", "IRepositorioFranquicias", "IRepositorioAreasEmpleado",
             "IRepositorioNivelesSoporte", "IRepositorioCategoriasDistribuidor", "IRepositorioPlanesHosting",
             "IRepositorioPeriodosPago"]

# ------------------------------------------------------------------------------------------------ sección 8
D4_CLASES = ["Venta", "ChequeComision", "LoteMigracion", "RegistroMigrado", "EstadoVenta", "EstadoMigracion",
             "IRepositorioCheques", "IRepositorioMigracion", "IteradorVentas", "IteradorVentasPorEstado"]
D4_MIEMBROS = [("Distribuidor", "ventas"), ("Distribuidor", "contarVentasActivas"),
               ("Distribuidor", "totalizarVentasActivas"), ("Distribuidor", "registrarVenta"),
               ("Distribuidor", "obtenerVentasPorEstado"), ("Distribuidor", "crearIterador"),
               ("CategoriaDistribuidor", "aplicarPorcentaje"), ("CategoriaDistribuidor", "porcentajeComision"),
               ("CategoriaDistribuidor", "umbralVentas"), ("INotificador", "notificarPagoComision")]
TABLAS_FUERA = ["venta", "cheque_comision", "lote_migracion", "registro_migrado"]
CU_FUERA = ["DIST-005", "DIST-006", "DIST-007", "DOM-003", "MIG-001", "MIG-002", "MIG-003"]
P3_BORRAR = [("EntidadBase", "fechaCreacion", "a"), ("EntidadBase", "fechaModificacion", "a"),
             ("CatalogoBase", "descripcion", "a"), ("CatalogoBase", "activo", "a"), ("ModuloSistema", "icono", "a"),
             ("SitioWeb", "fechaAlta", "a"), ("SitioWeb", "dominio", "a"), ("Pagador", "removerTarjeta", "o"),
             ("Pagador", "tieneTarjetaVigente", "o"), ("Cliente", "buscarDominio", "o"),
             ("Cliente", "removerSitio", "o"), ("Cliente", "removerDominio", "o"),
             ("Dominio", "validarFormatoUrl", "o"), ("ParametroSistema", "comoDecimal", "o")]
P7_BORRAR = ["IRepositorioCatalogo", "IRepositorioPermisos", "IRepositorioModulos", "IRepositorioClientes",
             "IRepositorioEmpleados", "IRepositorioDistribuidores"]
CATALOGO_COLUMNAS = ["area_empleado", "categoria_distribuidor", "franquicia_tarjeta", "modulo_sistema",
                     "nivel_soporte", "parametro_sistema", "periodo_pago", "permiso", "plan_hosting", "rol",
                     "tipo_identificacion"]


def java(*partes: str) -> Path:
    return CODIGO.joinpath(*partes)


def final(*partes: str) -> Path:
    return FINAL.joinpath(*partes)


class GeneradorV17:
    def __init__(self, m: Modelo):
        self.m = m
        self.ids: dict[str, int] = {}

    def log(self, seccion: str, texto: str):
        self.m.anotar(seccion, texto)

    def clase(self, nombre: str, paquetes=None, opcional=False):
        return self.m.oid(nombre, paquetes, ("Class", "Interface", "DataType", "Enumeration"), opcional)

    def fuera_de_alcance(self, oid: int, nota: str = NOTA_FUERA):
        self.m.estereotipo(oid, FUERA, conservar=True)
        self.m.nota_objeto(oid, nota)

    # ============================================================================================ punto 1
    def capa_de_servicios(self):
        m = self.m
        s = "1. Capa de Servicios"
        # Fuera del contrato (D4): los servicios v9 de comisiones y migración se conservan en su propio paquete.
        p_fuera = m.nuevo_paquete("Fuera de alcance (DIST-005…007, MIG)", P_CAPA, NOTA_FUERA)
        for nombre in SERVICIOS_V9_FUERA:
            oid = self.clase(nombre, [P_SERV_APP])
            m.mover(oid, p_fuera)
            self.fuera_de_alcance(oid)
        for did in m.filas("select Diagram_ID from t_diagram where Package_ID=? and Name in "
                           "('Servicio de Comisiones','Servicio de Migracion')", P_SERV_APP):
            m.con.execute("update t_diagram set Package_ID=? where Diagram_ID=?", (p_fuera, did[0]))
        self.log(s, "ServicioComisiones, ServicioMigracion y sus interfaces pasan al paquete «Fuera de alcance "
                    "(DIST-005…007, MIG)» con el estereotipo «fuera de alcance» (D4), con sus dos diagramas.")
        # Sesion → Modelo de Dominio (Acceso y Seguridad).
        sesion = self.clase("Sesion", [P_SERV_APP])
        m.mover(sesion, P_ACCESO)
        diag = m.diagrama_de(P_ACCESO)
        m.poner(diag, sesion, 40, m.borde_inferior(diag) - 60, 240, m.alto_clase(sesion))
        self.log(s, "Sesion pasa al Modelo de Dominio (Acceso y Seguridad), donde está en el código.")
        # Renombrar el paquete de los interactores y crear el de apoyo.
        m.renombrar_paquete(P_INTERACTORES, "Capa de Servicios – Casos de Uso")
        m.nota_paquete(P_INTERACTORES, "v17: una interfaz por caso de uso elemental del contrato, con el nombre del "
                                       "caso de uso, y su implementación «Servicio» + nombre del caso de uso. Las "
                                       "implementaciones usan los Repository del dominio con dependencias «use».")
        p_apoyo = m.nuevo_paquete("Apoyo de casos de uso", P_INTERACTORES,
                                  "v17: clases que ayudan a las implementaciones de los casos de uso y que no son "
                                  "casos de uso (sin interfaz). Paquete usecases del código.")
        self.p_apoyo = p_apoyo
        for nombre in APOYO_V16:
            m.mover(self.clase(nombre, [P_INTERACTORES]), p_apoyo)
        for nombre in APOYO_NUEVAS:
            self.desde_codigo(nombre, [USECASES / f"{nombre}.java"], p_apoyo, {})
        self.log(s, "Paquete «Casos de Uso (interactores)» renombrado a «Capa de Servicios – Casos de Uso»; las clases "
                    "de apoyo (" + ", ".join(APOYO_V16 + APOYO_NUEVAS) + ") van al subpaquete «Apoyo de casos de uso».")
        # Consultas (RealSubject y Proxy) a la nueva capa.
        for nombre in ("ServicioConsultas", "ProxyAutorizacionConsultas"):
            oid = self.clase(nombre, [P_SERV_APP])
            m.mover(oid, P_INTERACTORES)
            self.ids[nombre] = oid
        did = m.uno("select Diagram_ID from t_diagram where Package_ID=? and Name like 'Servicio de Consultas%'",
                    P_SERV_APP)
        m.con.execute("update t_diagram set Package_ID=?, Name=? where Diagram_ID=?",
                      (P_INTERACTORES, "Consultas - Proxy de proteccion (CONS-002…004)", did))
        self.diag_proxy = did
        # Borrar los Servicio* de la v9 y la Validación de Perfiles.
        borrados = [n for (n,) in m.filas("select Name from t_object where Package_ID in (?,?) and Object_Type in "
                                          "('Class','Interface')", P_SERV_APP, P_VALIDACION)]
        m.borrar_paquete(P_SERV_APP)
        m.borrar_paquete(P_VALIDACION)
        self.log(s, f"Se borran los subpaquetes «Servicios de Aplicacion» y «Validacion de Perfiles» con sus "
                    f"diagramas: {', '.join(sorted(borrados))} (con ellos sus valores etiquetados Orquesta).")
        self.interfaces_e_implementaciones()
        self.consultas()
        self.controladores()
        self.secuencias()

    def interfaces_e_implementaciones(self):
        m = self.m
        s = "1. Capa de Servicios"
        for cu, interfaz, impl, pares, rf in CASOS:
            if impl == "ServicioConsultas":
                continue
            codigo = {vieja: leer_clase(USECASES / f"{vieja}.java") for vieja, _ in pares}
            existentes = [(vieja, op, m.oid(vieja, [P_INTERACTORES], ("Class",), opcional=True)) for vieja, op in pares]
            # Interfaz del caso de uso.
            i = m.nuevo(interfaz, "Interface", P_INTERACTORES,
                        f"v17: interfaz del caso de uso {cu} (Capa de Servicios). La implementa {impl}.")
            self.ids[interfaz] = i
            for vieja, op in pares:
                ejecutar = next(x for x in codigo[vieja]["metodos"] if x["nombre"] == "ejecutar")
                m.operacion(i, op, self.tipo(ejecutar["retorno"]), [(n, self.tipo(t)) for n, t in ejecutar["params"]],
                            abstracto=True, nota=f"{cu}: antes {vieja}.ejecutar.")
            m.etiqueta(i, "CasoDeUso", f"CU-{cu}")
            m.etiqueta(i, "Requerimiento", rf or "(sin RF en el modelo)")
            # Implementación: la clase de la v16 (con sus líneas de vida en los DS) o una nueva desde el código.
            if any(oid for _, _, oid in existentes):
                c = self.fusionar(impl, existentes, codigo)
            else:
                c = self.desde_codigo(impl, [USECASES / f"{vieja}.java" for vieja, _ in pares], P_INTERACTORES,
                                      {vieja: op for vieja, op in pares})
            self.ids[impl] = c
            m.nota_objeto(c, f"v17: implementación de {interfaz} ({cu}). Clases del código antes del plan: "
                             f"{', '.join(v for v, _ in pares)}.", reemplazar=True)
            m.realizacion(c, i)
            self.repos_a_dependencias(c)
            for puerto in PUERTOS_DE.get(impl, []):
                destino = self.clase(puerto, [P_PUERTOS], opcional=True)
                if destino:  # IGeneradorXml se agrega en el punto 4
                    m.dependencia(c, destino)
            self.log(s, f"{cu}: interfaz {interfaz} ({', '.join(op for _, op in pares)}) implementada por {impl}"
                        + (f" (fusiona {', '.join(v for v, _ in pares)})" if len(pares) > 1 else
                           f" (antes {pares[0][0]})") + ".")

    def tipo(self, t: str) -> str:
        t = t.replace("java.math.", "").replace("java.util.", "")
        return TIPO_INTERFAZ.get(t, t)

    def fusionar(self, impl: str, existentes, codigo) -> int:
        """Renombra la clase v16 a la implementación y le pasa los miembros de la otra (si el CU tenía dos)."""
        m = self.m
        base = next(oid for _, _, oid in existentes if oid)
        for vieja, op, oid in existentes:
            if oid is None:
                oid = self.desde_codigo(vieja, [USECASES / f"{vieja}.java"], P_INTERACTORES, {vieja: op})
            m.con.execute("update t_operation set Name=? where Object_ID=? and Name='ejecutar'", (op, oid))
            self.renombrar_mensajes(oid, "ejecutar", op)
            if oid != base:
                nombres = {n for (n,) in m.filas("select Name from t_attribute where Object_ID=?", base)}
                for aid, nombre in m.filas("select ID, Name from t_attribute where Object_ID=?", oid):
                    if nombre in nombres:
                        m.borrar_atributo(aid)
                    else:
                        m.con.execute("update t_attribute set Object_ID=? where ID=?", (base, aid))
                for op_id, nombre in m.filas("select OperationID, Name from t_operation where Object_ID=?", oid):
                    if nombre == vieja:  # constructor: sus parámetros pasan al de la implementación
                        self.unir_constructor(base, impl, op_id, {v for v, _, _ in existentes})
                        m.borrar_operacion(op_id)
                    else:
                        m.con.execute("update t_operation set Object_ID=? where OperationID=?", (base, op_id))
                self.renombrar_create(oid, vieja, impl)
                m.redirigir(oid, base)
                m.borrar_objeto(oid)
            else:
                self.renombrar_create(oid, vieja, impl)
                m.con.execute("update t_operation set Name=? where Object_ID=? and Name=? collate binary",
                              (impl, oid, vieja))
        m.con.execute("update t_object set Name=?, Version='17' where Object_ID=?", (impl, base))
        # Constructores repetidos tras la fusión: queda uno.
        ctor = m.filas("select OperationID from t_operation where Object_ID=? and Name=? order by Pos", base, impl)
        for (op_id,) in ctor[1:]:
            m.borrar_operacion(op_id)
        # Atributos que apuntaban a la otra mitad de la fusión (ValidarDatos.verificarTarjeta…) sobran.
        for aid, tipo in m.filas("select ID, Type from t_attribute where Object_ID=?", base):
            if tipo in {v for v, _, _ in existentes} and TIPO_INTERFAZ.get(tipo) and \
                    TIPO_INTERFAZ[tipo] == TIPO_INTERFAZ[existentes[0][0]]:
                m.borrar_atributo(aid)
        for aid, tipo in m.filas("select ID, Type from t_attribute where Object_ID=?", base):
            if tipo in TIPO_INTERFAZ:
                m.con.execute("update t_attribute set Type=? where ID=?", (TIPO_INTERFAZ[tipo], aid))
        return base

    def unir_constructor(self, base: int, impl: str, otro: int, fusionadas: set[str]):
        """Agrega al constructor de la implementación los parámetros del constructor de la otra clase fusionada."""
        m = self.m
        ctor = m.uno("select OperationID from t_operation where Object_ID=? and Stereotype='create' order by Pos", base)
        if ctor is None:
            return
        presentes = {n for (n,) in m.filas("select Name from t_operationparams where OperationID=?", ctor)}
        pos = m.uno("select max(Pos) from t_operationparams where OperationID=?", ctor) or 0
        for n, t in m.filas("select Name, Type from t_operationparams where OperationID=? order by Pos", otro):
            if n in presentes or t in fusionadas:
                continue
            pos += 1
            presentes.add(n)
            m.con.execute("insert into t_operationparams (OperationID, Name, Type, Pos, [Const], Kind, Classifier, "
                          "ea_guid, StyleEx) values (?,?,?,?,0,'in','0',?,'')", (ctor, n, self.tipo(t), pos,
                                                                                  "{" + str(__import__("uuid").uuid4()).upper() + "}"))
        for pid, t in m.filas("select rowid, Type from t_operationparams where OperationID=?", ctor):
            if t in fusionadas:
                m.con.execute("delete from t_operationparams where rowid=?", (pid,))

    def desde_codigo(self, nombre: str, archivos: list[Path], paquete: int, ejecutar_a: dict[str, str]) -> int:
        """Clase nueva a partir de una o varias clases del código (campos, constructor y métodos)."""
        m = self.m
        oid = m.nuevo(nombre, "Class", paquete, None)
        vistos_a, vistos_o, constructor = set(), set(), False
        for archivo in archivos:
            c = leer_clase(archivo)
            for f in c["campos"]:
                if f["nombre"] in vistos_a or f["tipo"] == c["nombre"]:
                    continue
                if TIPO_INTERFAZ.get(f["tipo"]) and any(TIPO_INTERFAZ.get(f["tipo"]) == TIPO_INTERFAZ.get(x["nombre"])
                                                         for x in map(leer_clase, archivos)):
                    continue  # la otra mitad de la fusión
                vistos_a.add(f["nombre"])
                m.atributo(oid, f["nombre"], self.tipo(f["tipo"]), f["vis"], f["estatico"])
            for x in c["metodos"]:
                if x["constructor"]:
                    fusionadas = {leer_clase(a)["nombre"] for a in archivos}
                    params = [(n, self.tipo(t)) for n, t in x["params"] if t not in fusionadas]
                    if constructor:
                        ctor = m.uno("select OperationID from t_operation where Object_ID=? and Stereotype='create'",
                                     oid)
                        presentes = {n for (n,) in m.filas("select Name from t_operationparams where OperationID=?",
                                                           ctor)}
                        pos = m.uno("select max(Pos) from t_operationparams where OperationID=?", ctor) or 0
                        for n, t in params:
                            if n not in presentes:
                                pos += 1
                                m.con.execute("insert into t_operationparams (OperationID, Name, Type, Pos, [Const], "
                                              "Kind, Classifier, ea_guid, StyleEx) values (?,?,?,?,0,'in','0',?,'')",
                                              (ctor, n, t, pos, "{" + str(__import__("uuid").uuid4()).upper() + "}"))
                        continue
                    constructor = True
                    m.operacion(oid, nombre, "", params, x["vis"], constructor=True)
                    continue
                op = ejecutar_a.get(c["nombre"], "ejecutar") if x["nombre"] == "ejecutar" else x["nombre"]
                clave = (op, tuple(t for _, t in x["params"]))
                if clave in vistos_o:
                    continue
                vistos_o.add(clave)
                m.operacion(oid, op, self.tipo(x["retorno"]), [(n, self.tipo(t)) for n, t in x["params"]],
                            x["vis"], x["estatico"], x["abstracto"])
        m.nota_objeto(oid, "v17: agregada desde el código (" + ", ".join(a.name for a in archivos) + ").")
        return oid

    def repos_a_dependencias(self, oid: int):
        """Punto 1.4: los atributos IRepositorio* pasan a ser dependencias «use» hacia la interfaz."""
        m = self.m
        for aid, nombre, tipo in m.filas("select ID, Name, Type from t_attribute where Object_ID=?", oid):
            if tipo.startswith("IRepositorio"):
                destino = self.clase(tipo, [P_REPOS], opcional=True)
                if destino:
                    m.dependencia(oid, destino)
                m.borrar_atributo(aid)

    def renombrar_mensajes(self, clase: int, viejo: str, nuevo: str):
        self.m.con.execute("update t_connector set Name=? where Connector_Type='Sequence' and Name=? and "
                           "End_Object_ID in (select Object_ID from t_object where Classifier=?)", (nuevo, viejo, clase))

    def renombrar_create(self, clase: int, viejo: str, nuevo: str):
        self.m.con.execute("update t_connector set Name=? where Connector_Type='Sequence' and Name=? and "
                           "End_Object_ID in (select Object_ID from t_object where Classifier=?)",
                           (f"«create» {nuevo}", f"«create» {viejo}", clase))

    def consultas(self):
        """D3: tres interfaces de consulta; ServicioConsultas (RealSubject) y el Proxy implementan las tres."""
        m = self.m
        s = "1. Capa de Servicios"
        servicio, proxy = self.ids["ServicioConsultas"], self.ids["ProxyAutorizacionConsultas"]
        for oid, archivo in ((servicio, "ServicioConsultas"), (proxy, "ProxyAutorizacionConsultas")):
            for (op,) in m.filas("select OperationID from t_operation where Object_ID=?", oid):
                m.borrar_operacion(op)
            for (aid,) in m.filas("select ID from t_attribute where Object_ID=?", oid):
                m.borrar_atributo(aid)
            c = leer_clase(final("modelo/servicios/usecases", f"{archivo}.java"))
            for f in c["campos"]:
                if f["tipo"].startswith("IRepositorio"):
                    m.dependencia(oid, self.clase(f["tipo"], [P_REPOS]))
                elif f["tipo"] in ("IServicioConsultas", "ServicioConsultas"):
                    m.atributo(oid, f["nombre"], "ServicioConsultas", f["vis"], clasificador=servicio)
                else:
                    m.atributo(oid, f["nombre"], f["tipo"], f["vis"], f["estatico"])
            for x in c["metodos"]:
                vis = x["vis"]
                m.operacion(oid, x["nombre"], x["retorno"], x["params"], vis, x["estatico"], constructor=x["constructor"])
            m.quitar_etiqueta(oid, "Orquesta")
        m.con.execute("delete from t_operationtag where Property='Orquesta' and ElementID in (select OperationID from "
                      "t_operation where Object_ID in (?,?))", (servicio, proxy))
        for cu, interfaz, _, _, rf in CASOS:
            if interfaz not in CONSULTAS:
                continue
            i = m.nuevo(interfaz, "Interface", P_INTERACTORES,
                        f"v17: interfaz del caso de uso {cu} (Subject del Proxy de protección). La implementan "
                        "ServicioConsultas (RealSubject) y ProxyAutorizacionConsultas (Proxy). Cada una tiene su "
                        "alcanceX(sesion), que el controlador usa para habilitar las opciones de la consulta.")
            self.ids[interfaz] = i
            codigo = {x["nombre"]: x for x in leer_clase(final("modelo/servicios/usecases", f"{interfaz}.java"))["metodos"]}
            for op in CONSULTAS[interfaz]:
                x = codigo[op]
                m.operacion(i, op, x["retorno"], x["params"], abstracto=True)
            m.etiqueta(i, "CasoDeUso", f"CU-{cu}")
            m.etiqueta(i, "Requerimiento", rf)
            m.etiqueta(i, "Patron", "Proxy de proteccion (Object Authenticator): Subject")
            m.realizacion(servicio, i)
            m.realizacion(proxy, i)
        self.log(s, "CONS-002…004: interfaces ConsultarCliente, ConsultarDistribuidor y ConsultarEmpleado (Subject). "
                    "ServicioConsultas y ProxyAutorizacionConsultas las implementan; IServicioConsultas se borra; "
                    "cada interfaz tiene alcanceClientes/alcanceDistribuidores/alcanceEmpleados(sesion); el Proxy guarda "
                    "una ServicioConsultas (servicioReal); operaciones y atributos sincronizados con el código; sin "
                    "valores Orquesta.")

    def controladores(self):
        """Los controladores dependen solo de la interfaz del caso de uso."""
        m = self.m
        s = "1. Capa de Servicios"
        interfaces = {interfaz: self.ids[interfaz] for _, interfaz, _, _, _ in CASOS}
        cambiados = set()
        for aid, ctrl, tipo in m.filas("select a.ID, a.Object_ID, a.Type from t_attribute a join t_object o on "
                                       "o.Object_ID=a.Object_ID where o.Package_ID=?", P_CONTROLADOR):
            nuevo = TIPO_INTERFAZ.get(tipo, tipo)
            if nuevo in interfaces:
                m.con.execute("update t_attribute set Type=?, Classifier=? where ID=?",
                              (nuevo, str(interfaces[nuevo]), aid))
                m.dependencia(ctrl, interfaces[nuevo])
                cambiados.add(m.nombre(ctrl))
        for pid, tipo in m.filas("select p.rowid, p.Type from t_operationparams p join t_operation o on "
                                 "o.OperationID=p.OperationID join t_object c on c.Object_ID=o.Object_ID where "
                                 "c.Package_ID in (?,?)", P_CONTROLADOR, P_INTERACTORES):
            nuevo = TIPO_INTERFAZ.get(tipo, tipo)
            if nuevo in interfaces:
                m.con.execute("update t_operationparams set Type=?, Classifier=? where rowid=?",
                              (nuevo, str(interfaces[nuevo]), pid))
        for aid, tipo in m.filas("select a.ID, a.Type from t_attribute a join t_object o on o.Object_ID=a.Object_ID "
                                 "where o.Package_ID=?", P_INTERACTORES):
            if tipo in interfaces:
                m.con.execute("update t_attribute set Classifier=? where ID=?", (str(interfaces[tipo]), aid))
        self.log(s, "Los atributos y parámetros de los controladores (" + ", ".join(sorted(cambiados)) +
                    ") se tipan con la interfaz del caso de uso y tienen una dependencia «use» hacia ella.")

    def secuencias(self):
        s = "1. Capa de Servicios"
        m = self.m
        # Gates del ref a DS-ACC-005 (y los formales de su borde): la llamada es ValidarDatos.validarDatos.
        gates = m.filas("select Object_ID from t_object where Object_Type='MessageEndpoint' and Name='ejecutar' and "
                        "Package_ID between 206 and 212")
        for (g,) in gates:
            m.con.execute("update t_object set Name='validarDatos' where Object_ID=?", (g,))
            m.con.execute("update t_connector set Name='validarDatos' where Connector_Type='Sequence' and "
                          "Name='ejecutar' and (End_Object_ID=? or Start_Object_ID=?)", (g, g))
        self.log(s, f"DS-ACC-004, DS-ACC-005 y DS-CLI-002: los {len(gates)} Gates «ejecutar» del ref a DS-ACC-005 "
                    "y sus mensajes pasan a «validarDatos».")
        filas = self.m.filas("select distinct d.Name, o.Name, c.Name from t_object o join t_object c on "
                             "c.Object_ID=o.Classifier join t_package d on d.Package_ID=o.Package_ID where "
                             "o.Package_ID between 206 and 212 and c.Name like 'Servicio%' and c.Package_ID=?",
                             P_INTERACTORES)
        for ds, ll, clase in filas:
            self.log(s, f"DS {ds}: la línea de vida «{ll}» queda tipada con {clase}; sus mensajes «ejecutar» toman "
                        "el nombre de la operación de la interfaz y los «create» el de la implementación.")

    # ============================================================================================ puntos 2 y 3
    def persistencia(self):
        m = self.m
        s = "2. Persistencia"
        for nombre in REPOS_JPA_BORRAR:
            m.borrar_objeto(self.clase(nombre, [P_PERSIST]))
        self.log(s, f"Se borran los {len(REPOS_JPA_BORRAR)} Repository JPA sin código: {', '.join(REPOS_JPA_BORRAR)}.")
        for nombre in REPOS_JPA_FUERA:
            self.fuera_de_alcance(self.clase(nombre, [P_PERSIST]))
        self.log(s, "RepositorioChequesJpa y RepositorioMigracionJpa se conservan con «fuera de alcance» (D4).")
        # AccesoJpa, MapeadorJpa y EscritorPersonaJpa.
        acceso = m.nuevo("AccesoJpa", "Class", P_PERSIST,
                         "Abre el EntityManager y traduce las fallas de JPA/JDBC a ErrorAccesoDatos («Error al "
                         "conectar a la base de datos»). La usan los 9 Repository JPA.")
        m.operacion(acceso, "AccesoJpa", "", [("fabrica", "EntityManagerFactory")], "Package", constructor=True)
        m.operacion(acceso, "leer", "T", [("consulta", "Function<EntityManager, T>")], "Package")
        m.operacion(acceso, "escribir", "void", [("escritura", "Consumer<EntityManager>")], "Package")
        m.operacion(acceso, "existe", "boolean", [("em", "EntityManager"), ("jpql", "String"),
                                                   ("parametros", "Object...")], "Package", estatico=True)
        m.dependencia(acceso, self.clase("ErrorAccesoDatos", [P_COMUN]), "create")
        mapeador = m.nuevo("MapeadorJpa", "Class", P_PERSIST,
                           "Cada tabla del Modelo Relacional tiene una entidad JPA @Entity en el código; el mapeador "
                           "traduce la fila al objeto de dominio. Una operación por clase de dominio que arma.")
        for op, tabla, clase in MAPEADOR:
            m.operacion(mapeador, op, clase, [("fila", tabla)], "Package", estatico=True)
            m.dependencia(mapeador, self.clase(clase, P_DOMINIO), "create")
            t = m.oid(tabla, [P_RELACIONAL], ("Class",), opcional=True)
            if t:
                m.dependencia(mapeador, t)
        escritor = m.nuevo("EscritorPersonaJpa", "Class", P_PERSIST,
                           "Traduce Persona y sus subclases a filas para guardarlas (persona, cliente, empleado, "
                           "distribuidor, tarjeta_credito, sitio_web, usuario).")
        m.operacion(escritor, "EscritorPersonaJpa", "", [("em", "EntityManager")], "Package", constructor=True)
        m.operacion(escritor, "nueva", "persona", [("persona", "Persona")], "Package")
        m.operacion(escritor, "actualizar", "void", [("fila", "persona"), ("persona", "Persona")], "Package")
        for clase in ("Persona", "Cliente", "Empleado", "Distribuidor"):
            m.dependencia(escritor, self.clase(clase, P_DOMINIO))
        m.dependencia(escritor, m.oid("persona", [P_RELACIONAL], ("Class",)))
        self.ids.update(AccesoJpa=acceso, MapeadorJpa=mapeador, EscritorPersonaJpa=escritor)
        self.log(s, "Se agregan AccesoJpa (leer, escribir, existe), MapeadorJpa (" +
                 ", ".join(op for op, _, _ in MAPEADOR) + ", con el parámetro tipado con la tabla) y EscritorPersonaJpa "
                 "(nueva, actualizar: los nombres del código; el plan decía escribir) con sus dependencias.")
        mapa = {op: (tabla, clase) for op, tabla, clase in MAPEADOR}
        for repo, (usa_escritor, ops) in REPOS_JPA.items():
            r = self.clase(repo, [P_PERSIST])
            m.dependencia(r, acceso)
            if ops:
                m.dependencia(r, mapeador, nota="Usa " + ", ".join(f"MapeadorJpa.{op}()" for op in ops) + ".")
            if usa_escritor:
                m.dependencia(r, escritor)
            self.sincronizar_repo_jpa(r, repo)
        catalogos = self.clase("RepositoriosCatalogoJpa", [P_PERSIST])
        for interfaz in CATALOGOS:
            m.dependencia(catalogos, self.clase(interfaz, [P_REPOS]), "create")
        self.log(s, "Dependencias «use» de cada Repository JPA hacia AccesoJpa, MapeadorJpa y EscritorPersonaJpa según "
                    "el código; RepositoriosCatalogoJpa con «create» hacia las 7 interfaces de catálogo. Las "
                    "operaciones de los 9 Repository JPA se sincronizan con el código.")
        # Diagrama de implementaciones JPA: las tres clases nuevas y la nota de la cadena.
        diag = m.uno("select Diagram_ID from t_diagram where Package_ID=? and Name like 'Persistencia - Implementaciones%'",
                     P_PERSIST)
        y = m.borde_inferior(diag) - 80
        m.poner(diag, acceso, 40, y, 260, m.alto_clase(acceso))
        m.poner(diag, mapeador, 340, y, 300, m.alto_clase(mapeador))
        m.poner(diag, escritor, 680, y, 280, m.alto_clase(escritor))
        m.nota_en_diagrama(diag, P_PERSIST,
                           "Cadena de persistencia (respuesta a «¿Qué mapeador persiste cada clase de objetos?»): "
                           "Repository JPA → AccesoJpa (EntityManager y ErrorAccesoDatos) → MapeadorJpa (fila → objeto "
                           "de dominio) / EscritorPersonaJpa (objeto → filas) → entidad @Entity del código ↔ tabla del "
                           "Modelo Relacional. Las 27 entidades *Jpa no se modelan: cada una es una tabla.",
                           1000, y, 380, 140, [acceso, mapeador, escritor])
        # Punto 3 y 2.5: convertidores.
        for nombre in ("ConvertidorCifradoTarjeta", "ConvertidorEstadoTicket", "AttributeConverter"):
            m.borrar_objeto(self.clase(nombre, [P_PERSIST]))
        for (did,) in m.filas("select Diagram_ID from t_diagram where Package_ID=? and Name like '%Convertidores%'",
                              P_PERSIST):
            m.borrar_diagrama(did)
        self.log(s, "Se borran ConvertidorCifradoTarjeta, ConvertidorEstadoTicket, AttributeConverter «library» y el "
                    "diagrama «Persistencia - Convertidores JPA» (no existen en el código).")

    def sincronizar_repo_jpa(self, oid: int, nombre: str):
        m = self.m
        archivo = java("modelo/persistencia", f"{nombre}.java")
        if not archivo.exists():
            return
        c = leer_clase(archivo)
        for (op,) in m.filas("select OperationID from t_operation where Object_ID=?", oid):
            m.borrar_operacion(op)
        for (aid,) in m.filas("select ID from t_attribute where Object_ID=?", oid):
            m.borrar_atributo(aid)
        for x in c["metodos"]:
            if x["vis"] == "Public" or x["constructor"]:
                m.operacion(oid, x["nombre"], self.tipo(x["retorno"]), x["params"], x["vis"], x["estatico"],
                            constructor=x["constructor"])

    def tarjeta_sin_cifrar(self):
        m = self.m
        s = "3. Tarjeta sin cifrar"
        tabla = m.oid("tarjeta_credito", [P_RELACIONAL], ("Class",))
        m.con.execute("update t_attribute set Name='numero', Notes=? where Object_ID=? and Name='numero_cifrado'",
                      ("Número de la tarjeta. Se guarda sin cifrar: RNF-07 se cumple con "
                       "TarjetaCredito.obtenerNumeroEnmascarado() (nunca se muestra completo).", tabla))
        m.con.execute("update t_operationparams set Name='numero' where Name='numero_cifrado' and OperationID in "
                      "(select OperationID from t_operation where Object_ID=?)", (tabla,))
        tarjeta = self.clase("TarjetaCredito", [P_PERFILES])
        nota = m.uno("select Note from t_object where Object_ID=?", tarjeta)
        m.con.execute("update t_object set Note=? where Object_ID=?", (nota.replace(
            "El numero se persiste cifrado mediante un convertidor.",
            "v17: el número se guarda sin cifrar; RNF-07 («tarjeta nunca visible completa») se cumple con "
            "obtenerNumeroEnmascarado()."), tarjeta))
        bloque = ("MODELO DE PERSISTENCIA (JPA / Hibernate), v17\r\n"
                  "- Repository: cada interfaz IRepositorioX del dominio tiene su implementación RepositorioXJpa (9 en "
                  "el código; RepositoriosCatalogoJpa fabrica los 7 catálogos). Todas abren el EntityManager con "
                  "AccesoJpa, que traduce las fallas de JPA/JDBC a ErrorAccesoDatos.\r\n"
                  "- Mapeadores: MapeadorJpa traduce cada fila (entidad @Entity del código, una por tabla del Modelo "
                  "Relacional) al objeto de dominio y EscritorPersonaJpa traduce Persona y sus subclases a filas. Las "
                  "dependencias «use» dicen qué mapeador usa cada Repository. Unit of Work e Identity Map no se "
                  "diseñan: los cubre JPA.\r\n"
                  "- Sin convertidores: las enumeraciones y el estado del ticket se guardan como texto; el número de la "
                  "tarjeta se guarda sin cifrar (RNF-07 se cumple con el enmascarado en pantalla).\r\n"
                  "- Integracion Externa (Gateways): Adapter del sistema legado (fuera de alcance) y NotificadorCorreo; "
                  "los Adapter de pagos y dominios están en «Integracion (adaptadores)».")
        viejo = m.uno("select Note from t_object where Object_ID=2645")
        corte = viejo.index("- Integracion Externa (Gateways)")
        fin = viejo.find("\r\n", corte)
        m.con.execute("update t_object set Note=? where Object_ID=2645", (bloque + (viejo[fin:] if fin > 0 else ""),))
        paquete = m.uno("select Notes from t_package where Package_ID=?", P_PERSIST)
        fin = paquete.find("\r\n", paquete.index("- Integracion Externa (Gateways)"))
        paquete = bloque + paquete[fin:]
        paquete = paquete.replace("EstadoTicket (State): sin tabla; ticket.estado guarda el codigo con "
                                  "@Convert(ConvertidorEstadoTicket).",
                                  "EstadoTicket (State): sin tabla; ticket.estado guarda el código del estado como texto.")
        paquete = paquete.replace("@JoinTable (permiso_grupo)", "@JoinTable (grupo_permiso_hijo, con @OrderColumn "
                                                                 "posicion)")
        paquete = paquete.replace("clase asociacion AsignacionPermiso como entidad con clave compuesta",
                                  "clase asociacion AsignacionPermiso como entidad con id propio y UQ (rol_id, "
                                  "permiso_id)")
        m.con.execute("update t_package set Notes=? where Package_ID=?", (paquete, P_PERSIST))
        m.con.execute("update t_object set Note=? where Object_Type='Package' and PDATA1=?", (paquete, str(P_PERSIST)))
        self.log(s, "tarjeta_credito.numero_cifrado pasa a numero (sin cifrar); se borra ConvertidorCifradoTarjeta; "
                    "se corrigen la nota de TarjetaCredito y las del Modelo de Persistencia (ya no hablan de cifrado "
                    "ni de convertidores; describen AccesoJpa, MapeadorJpa y EscritorPersonaJpa). La contingencia "
                    "(archivo cifrado, Strategy) no cambia.")

    # ============================================================================================ punto 4
    def patrones(self):
        m = self.m
        s = "4. Patrones"
        # Adapter de pagos: PasarelaPagoSimulada (línea de vida en DS-ACC-001/005) pasa a ser el Adapter.
        pasarela = self.clase("PasarelaPagoSimulada", [P_INTEGRACION])
        viejo = self.clase("AdaptadorFranquiciaSimulada", [P_GATEWAYS])
        simulador = self.clase("SimuladorFranquicia", [P_GATEWAYS])
        puerto_pago = self.clase("IPasarelaPago", [P_PUERTOS])
        for (aid,) in m.filas("select ID from t_attribute where Object_ID=?", pasarela):
            m.con.execute("update t_attribute set Object_ID=? where ID=?", (simulador, aid))
        for (op,) in m.filas("select OperationID from t_operation where Object_ID=?", simulador):
            m.borrar_operacion(op)
        m.operacion(simulador, "procesar", "int", [("numero", "String"), ("montoEnCentavos", "long")],
                    nota="Devuelve el código de respuesta de la franquicia (0 = aprobado).")
        m.operacion(simulador, "validar", "int", [("numero", "String")])
        ctor = m.filas("select OperationID from t_operation where Object_ID=? and Name='PasarelaPagoSimulada' "
                       "order by Pos", pasarela)
        for (op,) in ctor:
            m.borrar_operacion(op)
        m.operacion(pasarela, "AdaptadorFranquiciaSimulada", "", [("simulador", "SimuladorFranquicia")],
                    constructor=True)
        for (cid, a, b) in m.conectores(viejo):
            if m.uno("select Connector_Type from t_connector where Connector_ID=?", cid) == "Realisation":
                m.borrar_conector(cid)
        for (aid,) in m.filas("select ID from t_attribute where Object_ID=?", viejo):
            m.con.execute("update t_attribute set Object_ID=? where ID=?", (pasarela, aid))
        m.redirigir(viejo, pasarela)
        m.borrar_objeto(viejo)
        self.renombrar_create(pasarela, "PasarelaPagoSimulada", "AdaptadorFranquiciaSimulada")
        m.con.execute("update t_object set Name='AdaptadorFranquiciaSimulada' where Object_ID=?", (pasarela,))
        m.etiqueta(pasarela, "Patron", "Adapter: Adapter")
        m.mover(simulador, P_INTEGRACION)
        m.realizacion(pasarela, puerto_pago)
        m.nota_objeto(pasarela, "v17: Adapter (Gamma et al.; Kuchana). Traduce TarjetaCredito y BigDecimal a la API "
                                "de SimuladorFranquicia y su código de respuesta a ResultadoTransaccion. Antes "
                                "PasarelaPagoSimulada.", reemplazar=True)
        m.nota_objeto(simulador, "v17: Adaptee. API simulada de la franquicia, incompatible con IPasarelaPago. Tiene la "
                                 "lógica simulada (rechazo del 8 %, cupo).")
        # Adapter de dominios.
        adaptador = self.clase("AdaptadorRegistradorExterno", [P_GATEWAYS])
        api = self.clase("ApiRegistradorExterno", [P_GATEWAYS])
        puerto_dom = self.clase("IRegistradorDominios", [P_PUERTOS])
        for oid in (adaptador, api):
            m.mover(oid, P_INTEGRACION)
            for (op,) in m.filas("select OperationID from t_operation where Object_ID=?", oid):
                m.borrar_operacion(op)
        m.operacion(adaptador, "AdaptadorRegistradorExterno", "", [("api", "ApiRegistradorExterno")], constructor=True)
        m.operacion(adaptador, "verificarDisponibilidad", "boolean", [("url", "String")])
        m.operacion(adaptador, "enviarSolicitud", "void", [("contenidoXml", "String")],
                    nota="Traduce el código HTTP a ErrorRed.")
        m.operacion(api, "consultar", "String", [("dominio", "String")], nota="Estado del dominio en el registrador.")
        m.operacion(api, "recibirArchivo", "int", [("xml", "byte[]")], nota="Código HTTP de la respuesta.")
        sim = leer_clase(java("modelo/integracion", "RegistradorDominiosSimulado.java"))
        for f in sim["campos"]:
            m.atributo(api, f["nombre"], f["tipo"], f["vis"], f["estatico"])
        m.dependencia(adaptador, self.clase("ErrorRed", [P_PUERTOS]), "create")
        m.nota_objeto(adaptador, "v17: Adapter. Traduce el estado y el código HTTP de ApiRegistradorExterno a boolean y "
                                 "ErrorRed. En el código reemplaza a RegistradorDominiosSimulado.")
        m.nota_objeto(api, "v17: Adaptee. Tiene la lógica simulada del registrador (disponibilidad del 70 %, error "
                           "de red).")
        # Atributos y operaciones de los cuatro participantes, iguales al código final.
        ruta = "modelo/servicios/integracion"
        self.sincronizar(simulador, final(ruta, "SimuladorFranquicia.java"))
        self.sincronizar(pasarela, final(ruta, "AdaptadorFranquiciaSimulada.java"), {"SimuladorFranquicia": simulador})
        self.sincronizar(api, final(ruta, "ApiRegistradorExterno.java"))
        self.sincronizar(adaptador, final(ruta, "AdaptadorRegistradorExterno.java"), {"ApiRegistradorExterno": api})
        # PR 20: ServicioCargarPago también usa ValidarDatos (verificarTarjeta) además de IPasarelaPago.
        m.dependencia(self.ids["ServicioCargarPago"], self.ids["ValidarDatos"])
        self.log(s, "ServicioCargarPago depende de ValidarDatos además de IPasarelaPago (como en el código).")
        # Client del Adapter: las implementaciones nuevas.
        for impl in ("ServicioCargarPago", "ServicioValidarDatos", "ServicioSolicitarRegistroDominio"):
            m.etiqueta(self.ids[impl], "Patron", "Adapter: Client")
        # IGeneradorXml y GeneradorXmlSolicitud.
        gx = m.nuevo("IGeneradorXml", "Interface", P_PUERTOS, "v17: puerto del código (genera el XML de la solicitud "
                                                               "de dominio, RF-19).")
        m.operacion(gx, "generar", "String", [("solicitud", "SolicitudDominio")], abstracto=True)
        generador = self.clase("GeneradorXmlSolicitud", [P_PUERTOS])
        m.mover(generador, P_INTEGRACION)
        for (op,) in m.filas("select OperationID from t_operation where Object_ID=?", generador):
            m.borrar_operacion(op)
        m.operacion(generador, "generar", "String", [("solicitud", "SolicitudDominio")])
        m.realizacion(generador, gx)
        self.ids["IGeneradorXml"] = gx
        m.dependencia(self.ids["ServicioSolicitarRegistroDominio"], gx)
        # Adapter del sistema legado: MIG, fuera del contrato → se conserva marcado (D4).
        for nombre, paquete in (("IFuenteDatosLegado", P_PUERTOS), ("AdaptadorSistemaLegado", P_GATEWAYS),
                                ("SistemaLegadoChibchaWeb", P_GATEWAYS)):
            self.fuera_de_alcance(self.clase(nombre, [paquete]))
        self.log(s, "Adapter de pagos: AdaptadorFranquiciaSimulada (antes PasarelaPagoSimulada, misma línea de vida en "
                    "los DS) implementa IPasarelaPago y usa SimuladorFranquicia (Adaptee: consultarTarjeta, procesar(numero, "
                    "montoEnCentavos, cupoEnCentavos), con la lógica simulada); los dos pasan a «Integracion (adaptadores)».")
        self.log(s, "Adapter de dominios: AdaptadorRegistradorExterno implementa IRegistradorDominios (operaciones del "
                    "código) y usa ApiRegistradorExterno (consultar, recibirArchivo); los dos pasan a «Integracion "
                    "(adaptadores)». Client = ServicioCargarPago, ServicioValidarDatos y ServicioSolicitarRegistroDominio.")
        self.log(s, "Puerto IGeneradorXml (ya existe en el código) agregado; GeneradorXmlSolicitud lo implementa y "
                    "pasa a «Integracion (adaptadores)».")
        self.log(s, "Adapter del sistema legado (IFuenteDatosLegado, AdaptadorSistemaLegado, SistemaLegadoChibchaWeb): "
                    "MIG está fuera del contrato; se conserva con «fuera de alcance» (D4) en vez de borrarlo.")
        self.strategy()
        # Iterator (D1): se queda sobre Venta/Distribuidor, fuera de alcance.
        distribuidor = self.clase("Distribuidor", P_DOMINIO)
        m.etiqueta(distribuidor, "Patron", "Template Method: ConcreteClass; Iterator: Container (fuera de alcance)")
        self.log(s, "Iterator (D1): se queda sobre Distribuidor, IteradorVentas e IteradorVentasPorEstado, marcados "
                    "«fuera de alcance» porque solo los usan DIST-005…007; no se mueve a Pagador.")

    def sincronizar(self, oid: int, ruta: Path, clasificadores: dict[str, int] | None = None):
        """Deja los atributos y operaciones de la clase iguales a los del código final."""
        m = self.m
        for (op,) in m.filas("select OperationID from t_operation where Object_ID=?", oid):
            m.borrar_operacion(op)
        for (aid,) in m.filas("select ID from t_attribute where Object_ID=?", oid):
            m.borrar_atributo(aid)
        c = leer_clase(ruta)
        clasificadores = clasificadores or {}
        for f in c["campos"]:
            m.atributo(oid, f["nombre"], f["tipo"], f["vis"], f["estatico"],
                       clasificador=clasificadores.get(f["tipo"], 0))
        for x in c["metodos"]:
            m.operacion(oid, x["nombre"], x["retorno"], x["params"], x["vis"], x["estatico"],
                        abstracto=x["abstracto"] or c["tipo"] == "interface", constructor=x["constructor"])
        return c

    def dibujar_strategy(self, almacen, contexto, algoritmo, base, registro):
        """Diagrama «Persistencia - Contingencia (Strategy)» en filas: puerto, contexto, estrategia, base, concretas."""
        m = self.m
        d = m.uno("select Diagram_ID from t_diagram where Name='Persistencia - Contingencia (Strategy)'")
        ancho, y = 420, -30
        for fila in ((almacen,), (contexto,), (algoritmo,), (base,)):
            (oid,) = fila
            alto = m.alto_clase(oid)
            m.poner(d, oid, 600, y, ancho, alto)
            y -= alto + 60
        m.poner(d, registro, 60, -30 - m.alto_clase(almacen) - 60, 440, m.alto_clase(registro))
        concretas = [self.clase(n, [P_CONTINGENCIA]) for n in ("CifradoAesGcm", "CifradoChaCha20Poly1305",
                                                               "CifradoBlowfish", "CifradoTripleDes")]
        alto = max(m.alto_clase(c) for c in concretas)
        for i, oid in enumerate(concretas):
            m.poner(d, oid, 60 + i * 400, y, 360, alto)
        cliente = m.oid("Cliente", P_DOMINIO, ("Class",), opcional=True)
        if cliente and m.en_diagrama(d, cliente):
            m.poner(d, cliente, 1100, -30 - m.alto_clase(almacen) - 60, 160, 70)

    def strategy(self):
        """Strategy de contingencia con los nombres del código (PR 20, que conserva los del .qea v16)."""
        m = self.m
        s = "4. Patrones"
        ruta = "modelo/persistencia/contingencia"
        almacen = self.clase("IAlmacenContingencia", [P_REPOS])
        contexto = self.clase("AlmacenContingenciaArchivo", [P_CONTINGENCIA])
        algoritmo = self.clase("IAlgoritmoCifrado", [P_CONTINGENCIA])
        self.sincronizar(almacen, final("modelo/dominio/repositories", "IAlmacenContingencia.java"))
        self.sincronizar(contexto, final(ruta, "AlmacenContingenciaArchivo.java"), {"IAlgoritmoCifrado": algoritmo})
        self.sincronizar(algoritmo, final(ruta, "IAlgoritmoCifrado.java"))
        base = m.oid("CifradoSimetrico", [P_CONTINGENCIA], ("Class",), opcional=True) or m.nuevo(
            "CifradoSimetrico", "Class", P_CONTINGENCIA, abstracta=True,
            nota="v17: base abstracta de las ConcreteStrategy (Template Method sobre javax.crypto.Cipher): cifra "
                 "con un vector aleatorio y deja a cada subclase sus parámetros y su código.")
        self.sincronizar(base, final(ruta, "CifradoSimetrico.java"))
        m.con.execute("update t_object set Abstract='1' where Object_ID=?", (base,))
        m.realizacion(base, algoritmo)
        m.etiqueta(base, "Patron", "Strategy: ConcreteStrategy (base abstracta)")
        for nombre, transformacion in (("CifradoAesGcm", "AES/GCM/NoPadding"),
                                       ("CifradoChaCha20Poly1305", "ChaCha20-Poly1305"),
                                       ("CifradoBlowfish", "Blowfish"), ("CifradoTripleDes", "DESede")):
            oid = self.clase(nombre, [P_CONTINGENCIA])
            c = self.sincronizar(oid, final(ruta, f"{nombre}.java"))
            for (cid, a, b) in m.conectores(oid):
                if a == oid and b == algoritmo:
                    m.borrar_conector(cid)
            m.conectar("Generalization", oid, base)
            codigo = next((f for f in c["campos"] if f["nombre"] == "CODIGO"), None)
            m.nota_objeto(oid, f"v17: ConcreteStrategy con «{transformacion}» del JDK"
                               + (" (código del parámetro ALGORITMO_CONTINGENCIA en la constante CODIGO)." if codigo
                                  else "."), reemplazar=True)
        registro = m.oid("RegistroContingencia", [P_CONTINGENCIA], ("Class",), opcional=True) or m.nuevo(
            "RegistroContingencia", "Class", P_CONTINGENCIA,
            nota="v17: escribe y lee un Cliente como texto plano antes de cifrarlo (formato del archivo de "
                 "contingencia).")
        self.sincronizar(registro, final(ruta, "RegistroContingencia.java"))
        m.dependencia(contexto, registro)
        m.nota_objeto(contexto, "v17: Context. seleccionarAlgoritmo(codigo) elige la estrategia en tiempo de ejecución "
                                "con el parámetro del sistema ALGORITMO_CONTINGENCIA (AES_GCM, CHACHA20_POLY1305, "
                                "BLOWFISH o TRIPLE_DES).", reemplazar=True)
        m.dependencia(self.ids["ServicioCrearPerfil"], almacen)
        self.ids.update(CifradoSimetrico=base, RegistroContingencia=registro)
        self.dibujar_strategy(almacen, contexto, algoritmo, base, registro)
        self.log(s, "Strategy de contingencia con los nombres del código: IAlmacenContingencia (guardarCliente, "
                    "leerPendientes, seleccionarAlgoritmo) implementada por AlmacenContingenciaArchivo(rutaArchivo); "
                    "IAlgoritmoCifrado (obtenerCodigo, cifrar(textoPlano, clave), descifrar(textoCifrado, clave)); "
                    "base abstracta CifradoSimetrico y sus 4 ConcreteStrategy (CifradoAesGcm, "
                    "CifradoChaCha20Poly1305, CifradoBlowfish, CifradoTripleDes); RegistroContingencia serializa el "
                    "Cliente; dependencia «use» de ServicioCrearPerfil hacia IAlmacenContingencia.")

    # ============================================================================================ puntos 4.2, 5 y 6
    def actividades(self):
        from generar_qea_v16 import EditorDA
        m = self.m
        s = "5-6. Diagramas de actividades"
        # 4.2: DA-ACC-004, contingencia antes del mensaje de error de base de datos.
        e = EditorDA(m, "ACC-004 Crear Perfil")
        mensaje = m.uno("select o.Object_ID from t_object o where o.Package_ID=? and o.Object_Type='Action' and "
                        "o.Name like 'Mostrar mensaje de error de base de datos%'", e.paquete)
        interrupcion = m.uno("select Connector_ID from t_connector where Connector_Type='InterruptFlow' and "
                             "End_Object_ID=?", mensaje)
        evento = m.uno("select Start_Object_ID from t_connector where Connector_ID=?", interrupcion)
        x, y, derecha, abajo = e.rect(mensaje)
        e.abrir_espacio(y + 5, 90)
        guardar = e.crear("Action", "Guardar datos del cliente en archivo de contingencia cifrado", "Sistema",
                          x, y, derecha - x, 56)
        m.con.execute("update t_object set Note=? where Object_ID=?",
                      ("v17 (Strategy, plan 4.2): IAlmacenContingencia.guardar con el algoritmo de "
                       "ALGORITMO_CONTINGENCIA.", guardar))
        m.con.execute("update t_connector set End_Object_ID=? where Connector_ID=?", (guardar, interrupcion))
        m.con.execute("delete from t_diagramlinks where ConnectorID=?", (interrupcion,))
        m.mostrar_solo_en(e.diagrama, interrupcion, evento, guardar)
        e.flujo(guardar, mensaje)
        self.log(s, "DA-ACC-004: el evento «Error al conectar a la base de datos» pasa por la acción nueva «Guardar "
                    "datos del cliente en archivo de contingencia cifrado» antes del mensaje de error.")
        # P15: la decisión de intentos fallidos al carril Sistema.
        decision = m.uno("select Object_ID from t_object where Package_ID=? and Object_Type='Decision' and Name like "
                         "'¿Intentos fallidos%'", e.paquete)
        sistema = e.carril("Sistema")
        sx = m.uno("select RectLeft from t_diagramobjects where Diagram_ID=? and Object_ID=?", e.diagrama, sistema)
        m.con.execute("update t_object set ParentID=? where Object_ID=?", (sistema, decision))
        _, arriba, _, _ = e.rect(decision)
        # Debajo de su posición actual: a la misma altura, en el carril Sistema, está «Mostrar mensaje de correo no
        # verificado…».
        m.con.execute("update t_diagramobjects set RectLeft=?, RectRight=?, RectTop=?, RectBottom=? where "
                      "Diagram_ID=? and Object_ID=?", (sx + 20, sx + 125, arriba - 70, arriba - 126, e.diagrama,
                                                      decision))
        self.log("8. P15", "DA-ACC-004: la decisión «¿Intentos fallidos < 3?» pasa del carril Actor al carril Sistema.")
        # Punto 5: consultas y tickets.
        for paquete, objeto in (("CONS-002 Consultar Cliente", "clientes"), ("CONS-003 Consultar Distribuidor",
                                                                             "distribuidores"),
                                ("CONS-004 Consultar Empleado", "empleados"), ("TCK-003 Consultar Tickets", "tickets")):
            self.unir_consulta(paquete, objeto)
        # Punto 6: PAG-002.
        self.pag002()

    def unir_consulta(self, paquete: str, objeto: str):
        from generar_qea_v16 import EditorDA
        m = self.m
        e = EditorDA(m, paquete)
        ejecutar = m.uno("select Object_ID from t_object where Package_ID=? and Object_Type='Action' and Name like "
                         "'Ejecutar consulta de%'", e.paquete)
        recuperar = m.uno("select Object_ID from t_object where Package_ID=? and Object_Type='Action' and "
                          "Name='Recuperar lista de resultados'", e.paquete)
        decision = m.uno("select Object_ID from t_object where Package_ID=? and Object_Type='Decision' and Name like "
                         "'¿Hay alg%'", e.paquete)
        pin = m.uno("select Object_ID from t_object where ParentID=? and Name='listaResultados'", ejecutar)
        nombre = f"Consultar {objeto} según los criterios"
        m.con.execute("update t_object set Name=?, Note=? where Object_ID=?",
                      (nombre, "v17 (punto 5 del plan): une «Ejecutar consulta» y «Recuperar lista de resultados», que "
                               "eran el mismo paso del sistema.", ejecutar))
        m.borrar_objeto(recuperar)
        m.conectar("ObjectFlow", pin, decision)
        self.log("5-6. Diagramas de actividades",
                 f"DA-{paquete.split()[0]}: «Ejecutar consulta» y «Recuperar lista de resultados» se unen en «{nombre}», "
                 "dentro de la región interrumpible; su pin de salida listaResultados va directo a «¿Hay algún "
                 "elemento en la lista?» y se borran el pin y el flujo intermedios.")

    def pag002(self):
        from generar_qea_v16 import EditorDA
        m = self.m
        e = EditorDA(m, "PAG-002 Cargar Pago a Tarjeta de Credito")
        p = e.paquete

        def accion(prefijo):
            return m.uno("select Object_ID from t_object where Package_ID=? and Object_Type='Action' and Name like ?",
                         p, prefijo + "%")
        listado = accion("Mostrar listado de clientes y distribuidores")
        seleccion = accion("Seleccionar cliente o distribuidor")
        info = accion("Mostrar información de la persona seleccionada")
        cargar = accion('Seleccionar "Cargar pago"')
        formulario = accion("Mostrar formulario de cobro")
        buscar = accion("Buscar tarjeta segun ID")
        m.con.execute("update t_object set Name=? where Object_ID=?",
                      ("Mostrar listado de clientes y distribuidores con opciones: Cargar pago y Cancelar", listado))
        m.con.execute("update t_object set Name=? where Object_ID=?",
                      ('Seleccionar cliente o distribuidor y seleccionar "Cargar pago"', seleccion))
        flujo = m.uno("select Connector_ID from t_connector where Start_Object_ID=? and End_Object_ID=? and "
                      "Connector_Type='ControlFlow'", seleccion, info)
        m.borrar_objeto(info)
        m.borrar_objeto(cargar)
        m.conectar("ControlFlow", seleccion, formulario)
        # Pines: uno de salida «pagador» en la selección y uno de entrada en «Buscar tarjeta según ID».
        for (pin,) in m.filas("select Object_ID from t_object where ParentID=? and Object_Type='ActionPin'", buscar):
            m.borrar_objeto(pin)
        for (almacen,) in m.filas("select Object_ID from t_object where Package_ID=? and Object_Type='Object' and "
                                  "ParentID in (select Object_ID from t_object where Package_ID=? and "
                                  "Object_Type='InterruptibleActivityRegion' and Object_ID in (select ParentID from "
                                  "t_object where Object_ID=?))", p, p, buscar):
            m.borrar_objeto(almacen)
        sx, sy, sder, sab = e.rect(seleccion)
        bx, by, bder, bab = e.rect(buscar)
        plantilla_pin = m.uno("select Object_ID from t_object where Object_Type='ActionPin' limit 1")
        salida = m.clonar("t_object", "Object_ID", "Object_ID=?", (plantilla_pin,), dict(
            Name="pagador", Package_ID=p, ParentID=seleccion, Note="Cliente o Distribuidor elegido (Pagador).",
            Classifier=0, Stereotype=None, Version="17"))
        entrada = m.clonar("t_object", "Object_ID", "Object_ID=?", (plantilla_pin,), dict(
            Name="pagador", Package_ID=p, ParentID=buscar, Note="Pagador cuyas tarjetas se buscan.",
            Classifier=0, Stereotype=None, Version="17"))
        m.poner(e.diagrama, salida, sder - 6, sy - 20, 12, 12)
        m.poner(e.diagrama, entrada, bx - 6, by - 20, 12, 12)
        m.conectar("ObjectFlow", salida, entrada)
        nota = m.nuevo(None, "Note", p, "Elegir al pagador es parte del cobro (RF-16 y RF-17); no tiene un objetivo "
                                        "propio para el actor.")
        m.con.execute("update t_object set ParentID=0 where Object_ID=?", (nota,))
        m.poner(e.diagrama, nota, sder + 30, sy + 10, 240, 60)
        cid = m.conectar("NoteLink", nota, seleccion)
        if not m.uno("select count(*) from t_diagramlinks where ConnectorID=?", cid):
            m.mostrar_solo_en(e.diagrama, cid, nota, seleccion)
        self.log("5-6. Diagramas de actividades",
                 "DA-PAG-002: el listado muestra «Cargar pago y Cancelar»; una sola acción del actor «Seleccionar cliente "
                 "o distribuidor y seleccionar \"Cargar pago\"» va directo al formulario de cobro; se borran «Mostrar "
                 "información de la persona seleccionada…» y «Seleccionar \"Cargar pago\"» con sus pines; un pin de "
                 "salida pagador en la selección va al pin de entrada pagador de «Buscar tarjeta segun ID» (se borran "
                 "los pines y almacenes Cliente/Distribuidor sueltos de esas acciones); nota de RF-16 y RF-17.")

    # ============================================================================================ sección 8
    def seccion8(self):
        self.d4()
        self.dominio()
        self.repositorios_y_dto()
        self.relacional()
        self.casos_de_uso()
        self.paquetes()

    def d4(self):
        m = self.m
        for nombre in D4_CLASES:
            self.fuera_de_alcance(self.clase(nombre, P_DOMINIO + [P_REPOS]))
        for clase, miembro in D4_MIEMBROS:
            oid = self.clase(clase, P_DOMINIO + [P_PUERTOS])
            for tabla, col in (("t_attribute", "Object_ID"), ("t_operation", "Object_ID")):
                m.con.execute(f"update {tabla} set Stereotype=?, Notes=ifnull(Notes,'') || ? where {col}=? and Name=?",
                              (FUERA, "\r\nv17: fuera de alcance (D4).", oid, miembro))
        for tabla in TABLAS_FUERA:
            self.fuera_de_alcance(m.oid(tabla, [P_RELACIONAL], ("Class",)))
        dto = self.clase("RegistroLegado", [P_DTO])
        self.fuera_de_alcance(dto)
        self.log("8. D4", "Se conservan con el estereotipo «fuera de alcance» (no se borran): " + ", ".join(D4_CLASES) +
                 "; las tablas " + ", ".join(TABLAS_FUERA) + "; RegistroLegado; y los miembros " +
                 ", ".join(f"{c}.{n}" for c, n in D4_MIEMBROS) + ".")

    def dominio(self):
        m = self.m
        rol = self.clase("Rol", [P_ACCESO])
        m.borrar_miembro(rol, "permisos", "a")
        m.borrar_miembro(rol, "removerPermiso")
        for (cid,) in m.filas("select Connector_ID from t_connector where Start_Object_ID=? and DestRole='permisos'", rol):
            m.borrar_conector(cid)
        self.log("8. P1", "Rol: se borran la asociación y el atributo permisos y removerPermiso(); queda asignaciones.")
        m.dependencia(rol, self.clase("AlcancePermiso", [P_ACCESO]))
        self.log("8. P2", "Dependencia «use» Rol ⇢ AlcancePermiso.")
        borrados = []
        for clase, miembro, tipo in P3_BORRAR:
            oid = self.clase(clase, P_DOMINIO)
            if m.borrar_miembro(oid, miembro, "atributo" if tipo == "a" else "operacion"):
                borrados.append(f"{clase}.{miembro}")
        sitio, dominio = self.clase("SitioWeb", [P_CLIENTES]), self.clase("Dominio", [P_CLIENTES])
        for (cid,) in m.filas("select Connector_ID from t_connector where Connector_Type='Association' and "
                              "((Start_Object_ID=? and End_Object_ID=?) or (Start_Object_ID=? and End_Object_ID=?))",
                              sitio, dominio, dominio, sitio):
            m.borrar_conector(cid)
        self.log("8. P3", "Se borran los elementos de la v15 sin código: " + ", ".join(borrados) +
                 " (y la asociación SitioWeb–Dominio). D1 no se eligió, así que tieneTarjetaVigente() también se borra.")
        m.nota_objeto(self.clase("EntidadBase", [P_COMUN]),
                      "v17 (P4): ¿de dónde emerge? Todos los casos de uso que guardan o buscan un objeto (ACC-002…006, "
                      "CLI, EMP, DIST, PAG-002, DOM-002, TCK) necesitan identificarlo: id es la identidad de cada "
                      "entidad y esLaMismaQue() la compara. No representa un concepto del negocio.")
        m.nota_objeto(self.clase("CatalogoBase", [P_COMUN]),
                      "v17 (P4): ¿de dónde emerge? Los catálogos que el administrador cambia sin tocar código (tipos "
                      "de identificación, franquicias, áreas, niveles, categorías, planes, periodos, roles, módulos, "
                      "parámetros, permisos) los usan ACC-001, ACC-004/005, CLI-002, EMP, DIST, PAG-002 y TCK: código "
                      "es la clave de negocio y nombre lo que se muestra. Son clases parámetro (P5: por confirmar con "
                      "el docente).")
        self.log("8. P4", "Notas en EntidadBase y CatalogoBase con los casos de uso que las necesitan.")
        self.log("8. P5", "Jerarquía de catálogos: sin cambios; queda la nota de CatalogoBase, por confirmar con el docente.")
        # P18 (parte de dominio): vista general 1.
        diag = m.uno("select Diagram_ID from t_diagram where Package_ID=? and Name like '1.%'", P_VISTAS)
        y = m.borde_inferior(diag) - 60
        for i, nombre in enumerate(("EstadoEnAtencion", "InformeEstructura", "AccesoDenegado", "CatalogoIncompleto",
                                    "ErrorAccesoDatos", "TransicionNoPermitida", "Sesion")):
            oid = self.clase(nombre, P_DOMINIO)
            m.poner(diag, oid, 40 + (i % 4) * 280, y - (i // 4) * 170, 250, m.alto_clase(oid, 60))

    def repositorios_y_dto(self):
        m = self.m
        tickets = self.clase("IRepositorioTickets", [P_REPOS])
        m.dependencia(tickets, self.clase("CriterioTickets", [P_REPOS]))
        criterio = self.clase("CriterioBusqueda", [P_REPOS])
        m.mover(criterio, P_DTO)
        for interfaz in CONSULTAS:
            m.dependencia(self.ids[interfaz], criterio)
        self.log("8. P6", "IRepositorioTickets ⇢ CriterioTickets «use»; CriterioBusqueda pasa a Contratos (DTO) con "
                          "dependencias desde ConsultarCliente, ConsultarDistribuidor y ConsultarEmpleado.")
        for nombre in P7_BORRAR:
            m.borrar_objeto(self.clase(nombre, [P_REPOS]))
        self.log("8. P7", "Se borran las interfaces sin código " + ", ".join(P7_BORRAR) + ".")
        borradas, agregadas = [], []
        carpeta = java("modelo/dominio/repositories")
        for (oid, nombre) in m.filas("select Object_ID, Name from t_object where Package_ID=? and "
                                     "Object_Type='Interface' and Name like 'IRepositorio%'", P_REPOS):
            archivo = carpeta / f"{nombre}.java"
            if not archivo.exists():
                continue
            c = leer_clase(archivo)
            en_codigo = {x["nombre"]: x for x in c["metodos"]}
            for op_id, op in m.filas("select OperationID, Name from t_operation where Object_ID=?", oid):
                if op not in en_codigo:
                    m.borrar_operacion(op_id)
                    borradas.append(f"{nombre}.{op}()")
            presentes = {op for (op,) in m.filas("select Name from t_operation where Object_ID=?", oid)}
            for op, x in en_codigo.items():
                if op not in presentes:
                    m.operacion(oid, op, x["retorno"], x["params"], abstracto=True)
                    agregadas.append(f"{nombre}.{op}()")
        self.log("8. P8", "Operaciones de repositorio que solo estaban en el .qea, borradas: " + ", ".join(borradas) +
                 ". Agregadas desde el código: " + (", ".join(agregadas) or "ninguna") + ". Los Repository JPA muestran "
                 "las operaciones del código (punto 2).")
        self.dto()

    def dto(self):
        m = self.m
        carpeta = java("modelo/servicios/dto")
        diag = m.diagrama_de(P_DTO)
        nuevos, cambiados = [], []
        for archivo in sorted(carpeta.glob("*.java")):
            if archivo.name == "package-info.java":
                continue
            c = leer_clase(archivo)
            tipo_ea = {"enum": "Enumeration", "record": "DataType", "interface": "Interface"}.get(c["tipo"], "Class")
            oid = self.clase(c["nombre"], [P_DTO, P_REPOS], opcional=True)
            if oid is None:
                oid = m.nuevo(c["nombre"], tipo_ea, P_DTO, f"v17: agregado desde el código (dto/{archivo.name}).")
                nuevos.append(c["nombre"])
            else:
                for (op,) in m.filas("select OperationID from t_operation where Object_ID=?", oid):
                    m.borrar_operacion(op)
                for (aid,) in m.filas("select ID from t_attribute where Object_ID=?", oid):
                    m.borrar_atributo(aid)
                m.con.execute("update t_object set Object_Type=? where Object_ID=?", (tipo_ea, oid))
                cambiados.append(c["nombre"])
            for lit in c["literales"]:
                m.atributo(oid, lit, "", "Public")
            componentes = {f["nombre"] for f in c["campos"] if not f["estatico"]}
            for f in c["campos"]:
                m.atributo(oid, f["nombre"], f["tipo"], "Public" if c["tipo"] == "record" else f["vis"], f["estatico"])
            for x in c["metodos"]:
                if c["tipo"] == "record" and x["nombre"] in componentes and not x["params"]:
                    continue  # accesor del componente
                if x["constructor"] and c["tipo"] == "record":
                    continue
                m.operacion(oid, x["nombre"], x["retorno"], x["params"], x["vis"], x["estatico"], x["abstracto"],
                            constructor=x["constructor"])
            if c["nombre"] in nuevos and diag:
                i = len(nuevos) - 1
                y = (self._y_dto if hasattr(self, "_y_dto") else m.borde_inferior(diag) - 60)
                self._y_dto = y
                m.poner(diag, oid, 40 + (i % 5) * 300, y - (i // 5) * 230, 270, m.alto_clase(oid))
        # ResultadoTransaccion va con los puertos.
        rt = self.clase("ResultadoTransaccion", [P_DTO])
        m.mover(rt, P_PUERTOS)
        c = leer_clase(java("modelo/servicios/ports", "ResultadoTransaccion.java"))
        for (aid,) in m.filas("select ID from t_attribute where Object_ID=?", rt):
            m.borrar_atributo(aid)
        for f in c["campos"]:
            m.atributo(rt, f["nombre"], f["tipo"], "Public")
        for x in c["metodos"]:
            if x["params"] or x["estatico"]:
                m.operacion(rt, x["nombre"], x["retorno"], x["params"], x["vis"], True)
        # Puertos del código: operaciones iguales al código.
        for nombre in ("INotificador", "IPasarelaPago", "IRegistradorDominios", "GeneradorCodigo", "GeneradorSal",
                       "Reloj"):
            oid = self.clase(nombre, [P_PUERTOS])
            c = leer_clase(java("modelo/servicios/ports", f"{nombre}.java"))
            en_codigo = {x["nombre"]: x for x in c["metodos"]}
            for op_id, op in m.filas("select OperationID, Name from t_operation where Object_ID=?", oid):
                fuera = m.uno("select Stereotype from t_operation where OperationID=?", op_id) == FUERA
                if op not in en_codigo and not fuera:
                    m.borrar_operacion(op_id)
                elif op in en_codigo:
                    x = en_codigo[op]
                    m.con.execute("update t_operation set Type=? where OperationID=?", (x["retorno"], op_id))
                    m.con.execute("delete from t_operationparams where OperationID=?", (op_id,))
                    for pos, (n, t) in enumerate(x["params"]):
                        m.con.execute("insert into t_operationparams (OperationID, Name, Type, Pos, [Const], Kind, "
                                      "Classifier, ea_guid, StyleEx) values (?,?,?,?,0,'in','0',?,'')",
                                      (op_id, n, t.replace("java.math.", ""), pos, "{" + __import__("uuid").uuid4().__str__().upper() + "}"))
            presentes = {op for (op,) in m.filas("select Name from t_operation where Object_ID=?", oid)}
            for op, x in en_codigo.items():
                if op not in presentes:
                    m.operacion(oid, op, x["retorno"], [(n, t.replace("java.math.", "")) for n, t in x["params"]],
                                abstracto=True)
        borrar = self.clase("RespuestaRegistrador", [P_DTO])
        m.borrar_objeto(borrar)
        self.log("8. P9", "Contratos (DTO) regenerados desde modelo/servicios/dto: " + str(len(cambiados)) +
                 " actualizados (" + ", ".join(cambiados) + ") y " + str(len(nuevos)) + " agregados (" +
                 ", ".join(nuevos) + "). RespuestaRegistrador (sin código) se borra; RegistroLegado se conserva «fuera "
                 "de alcance»; ResultadoTransaccion pasa a los puertos. Los puertos (INotificador, IPasarelaPago, "
                 "IRegistradorDominios, GeneradorCodigo, GeneradorSal, Reloj) quedan con las operaciones del código. "
                 "Los enum anidados de los Resultado* (p. ej. ResultadoTicket.Codigo) no se modelan aparte.")

    def relacional(self):
        m = self.m
        col = lambda tabla: m.oid(tabla, [P_RELACIONAL], ("Class",))  # noqa: E731

        def borrar_columna(tabla, nombre):
            t = col(tabla)
            for op_id, op_nombre in m.filas("select o.OperationID, o.Name from t_operation o join t_operationparams p "
                                            "on p.OperationID=o.OperationID where o.Object_ID=? and p.Name=?", t, nombre):
                if m.uno("select count(*) from t_operationparams where OperationID=?", op_id) == 1:
                    for (cid,) in m.filas("select Connector_ID from t_connector where Start_Object_ID=? and "
                                          "StyleEx like ?", t, f"%SRC={op_nombre}:%"):
                        m.borrar_conector(cid)
                    m.borrar_operacion(op_id)
                else:
                    m.con.execute("delete from t_operationparams where OperationID=? and Name=?", (op_id, nombre))
            return m.borrar_miembro(t, nombre, "atributo")

        def renombrar_columna(tabla, viejo, nuevo):
            t = col(tabla)
            m.con.execute("update t_attribute set Name=? where Object_ID=? and Name=?", (nuevo, t, viejo))
            m.con.execute("update t_operationparams set Name=? where Name=? and OperationID in (select OperationID "
                          "from t_operation where Object_ID=?)", (nuevo, viejo, t))

        def renombrar_fk(tabla, viejo, nuevo):
            t = col(tabla)
            m.con.execute("update t_operation set Name=? where Object_ID=? and Name=?", (nuevo, t, viejo))
            m.con.execute("update t_connector set SourceRole=?, StyleEx=replace(StyleEx, ?, ?) where Start_Object_ID=? "
                          "and SourceRole=?", (nuevo, f"SRC={viejo}:", f"SRC={nuevo}:", t, viejo))

        def agregar_columna(tabla, nombre, tipo, nota, **extra):
            t = col(tabla)
            return m.atributo(t, nombre, tipo, "Public", nota=nota, estereotipo="column", **extra)

        # P10: nombres del código.
        grupo = col("permiso_grupo")
        m.con.execute("update t_object set Name='grupo_permiso_hijo' where Object_ID=?", (grupo,))
        renombrar_columna("grupo_permiso_hijo", "permiso_id", "hijo_id")
        agregar_columna("grupo_permiso_hijo", "posicion", "integer", "Orden del hijo en el grupo (@OrderColumn).")
        renombrar_fk("grupo_permiso_hijo", "FK_permiso_grupo_grupo", "FK_grupo_permiso_hijo_grupo")
        renombrar_fk("grupo_permiso_hijo", "FK_permiso_grupo_permiso", "FK_grupo_permiso_hijo_hijo")
        m.con.execute("update t_operation set Name='PK_grupo_permiso_hijo' where Object_ID=? and Name='PK_permiso_grupo'",
                      (grupo,))
        pk = m.uno("select OperationID from t_operation where Object_ID=? and Name='PK_grupo_permiso_hijo'", grupo)
        m.con.execute("update t_operationparams set Name='posicion', Type='integer' where OperationID=? and "
                      "Name='hijo_id'", (pk,))
        renombrar_columna("opcion_dominio", "solicitud_dominio_id", "solicitud_id")
        renombrar_fk("opcion_dominio", "FK_opcion_dominio_solicitud_dominio", "FK_opcion_dominio_solicitud")
        renombrar_columna("area_empleado", "rol_asociado_id", "rol_id")
        renombrar_fk("area_empleado", "FK_area_empleado_rol_asociado", self.fk_codigo("AreaEmpleadoJpa", "rol_id") or
                     "FK_area_empleado_rol")
        self.log("8. P10", "Modelo Relacional con los nombres del código: permiso_grupo → grupo_permiso_hijo (hijo_id, "
                           "posicion, FK_grupo_permiso_hijo_*), opcion_dominio.solicitud_dominio_id → solicitud_id, "
                           "area_empleado.rol_asociado_id → rol_id (con sus FK).")
        # P11: columnas que faltan y sobran.
        agregar_columna("token_seguridad", "intentos_fallidos", "integer", "Intentos fallidos de verificación del código "
                                                                           "(ACC-006).")
        agregar_columna("solicitud_eliminacion", "motivo", "varchar", "Motivo de la solicitud (CLI-004).", Length=300)
        aid = agregar_columna("asignacion_permiso", "id", "bigint", "Clave primaria sustituta.")
        m.con.execute("update t_attribute set Pos=-1 where ID=?", (aid,))
        ap = col("asignacion_permiso")
        pk = m.uno("select OperationID from t_operation where Object_ID=? and Name='PK_asignacion_permiso'", ap)
        m.con.execute("delete from t_operationparams where OperationID=?", (pk,))
        m.con.execute("insert into t_operationparams (OperationID, Name, Type, Pos, [Const], Kind, Classifier, ea_guid, "
                      "StyleEx) values (?,?,?,0,0,'in','0',?,'')", (pk, "id", "bigint", "{" + str(__import__("uuid").uuid4()).upper() + "}"))
        uq = m.operacion(ap, "UQ_asignacion_permiso_rol_permiso", "", [("rol_id", "bigint"), ("permiso_id", "bigint")],
                         nota="Restriccion de unicidad.", estereotipo="unique")
        sobran = []
        for (tabla,) in m.filas("select Name from t_object where Package_ID=? and Stereotype in ('table') and Name not in "
                                f"({','.join('?' * len(TABLAS_FUERA))})", P_RELACIONAL, *TABLAS_FUERA):
            for nombre in ("fecha_creacion", "fecha_modificacion"):
                if tabla == "ticket" and nombre == "fecha_creacion":
                    continue
                if borrar_columna(tabla, nombre):
                    sobran.append(f"{tabla}.{nombre}")
        for tabla in CATALOGO_COLUMNAS:
            if borrar_columna(tabla, "descripcion"):
                sobran.append(f"{tabla}.descripcion")
        for tabla, nombre in (("modulo_sistema", "icono"), ("sitio_web", "fecha_alta"), ("sitio_web", "dominio_id")):
            if borrar_columna(tabla, nombre):
                sobran.append(f"{tabla}.{nombre}")
        self.log("8. P11", "Columnas agregadas desde las entidades JPA: token_seguridad.intentos_fallidos, "
                           "solicitud_eliminacion.motivo y asignacion_permiso.id (nueva PK; UQ rol_id + permiso_id). "
                           "Columnas borradas (no están en el código): " + ", ".join(sobran) + ". "
                           "tarjeta_credito.numero_cifrado → numero (punto 3). Las tablas fuera de alcance no se tocan.")
        # P18: EstadoEnAtencion en el mapeo O-R.
        diag = m.uno("select Diagram_ID from t_diagram where Package_ID=? and Name like 'Persistencia - Mapeo%'",
                     P_PERSIST)
        oid = self.clase("EstadoEnAtencion", [P_SOPORTE])
        y = m.borde_inferior(diag) - 60
        m.poner(diag, oid, 40, y, 220, 70)

    def fk_codigo(self, entidad: str, columna: str) -> str | None:
        texto = java("modelo/persistencia/entidades", f"{entidad}.java").read_text(encoding="utf-8")
        h = re.search(rf'@JoinColumn\(name = "{columna}", foreignKey = @ForeignKey\(name = "(\w+)"', texto)
        return h.group(1) if h else None

    def casos_de_uso(self):
        m = self.m
        actor = lambda n: m.oid(n, [P_ACTORES], ("Actor",))  # noqa: E731
        cu = lambda codigo: m.uno("select Object_ID from t_object where Object_Type='UseCase' and Name like ?",  # noqa
                                  codigo + " %")

        def asociaciones(a, c):
            return [cid for (cid,) in m.filas("select Connector_ID from t_connector where Connector_Type='UseCase' and "
                                              "((Start_Object_ID=? and End_Object_ID=?) or (Start_Object_ID=? and "
                                              "End_Object_ID=?)) order by Connector_ID", a, c, c, a)]
        for cid in asociaciones(actor("Cliente"), cu("ACC-001")):
            m.borrar_conector(cid)
        self.log("8. P12", "Se borra del modelo la asociación ACC-001–Cliente (no estaba en el diagrama).")
        for codigo, actores in (("TCK-001", ("Cliente", "Personal Soporte Tecnico")),
                                ("PAG-001", ("Empleado", "Distribuidor"))):
            for a in actores:
                ids = asociaciones(actor(a), cu(codigo))
                dibujadas = [c for c in ids if m.uno("select count(*) from t_diagramlinks where ConnectorID=?", c)]
                for c in ids:
                    if c not in dibujadas[:1] and len(ids) > 1:
                        m.borrar_conector(c)
        self.log("8. P14", "Se borran las asociaciones repetidas actor–caso de uso de TCK-001 (Cliente, Personal Soporte "
                           "Tecnico) y PAG-001 (Empleado, Distribuidor); queda la que está en el diagrama.")
        # P13: CLI-001 → Cliente; CONS-001 → Distribuidor, Empleado y Administrador.
        usuario = actor("Usuario") if m.uno("select count(*) from t_object where Package_ID=? and Name='Usuario' and "
                                             "Object_Type='Actor'", P_ACTORES) == 1 else 2
        for codigo, actores, diagrama in (("CLI-001", ["Cliente"], "Clientes"),
                                          ("CONS-001", ["Distribuidor", "Empleado", "Administrador"], "Consultas")):
            c = cu(codigo)
            for cid in asociaciones(usuario, c):
                m.borrar_conector(cid)
            did = m.uno("select Diagram_ID from t_diagram where Diagram_Type='Use Case' and Name=?", diagrama)
            rect = m.con.execute("select RectLeft, RectTop from t_diagramobjects where Diagram_ID=? and Object_ID=?",
                                 (did, usuario)).fetchone()
            otros_cu = m.uno("select count(*) from t_connector con join t_diagramlinks l on l.ConnectorID=con.Connector_ID "
                             "where l.DiagramID=? and (con.Start_Object_ID=? or con.End_Object_ID=?)", did, usuario, usuario)
            if rect and not otros_cu:
                m.con.execute("delete from t_diagramobjects where Diagram_ID=? and Object_ID=?", (did, usuario))
            x, y = rect if rect else (60, -150)
            arranque = y + 120 * (len(actores) - 1) // 2
            for i, nombre in enumerate(actores):
                a = actor(nombre)
                existentes = asociaciones(a, c)
                if not existentes:
                    m.conectar("UseCase", a, c, Direction="Source -> Destination")
                m.poner(did, a, x, arranque - i * 120, 45, 90)
        self.log("8. P13", "CLI-001 queda asociado solo a Cliente y CONS-001 a Distribuidor, Empleado y Administrador "
                           "(se borra Usuario de los dos y los diagramas Clientes y Consultas muestran esos actores).")
        # P16 / D4: casos de uso fuera del contrato y sus DA.
        for codigo in CU_FUERA:
            c = cu(codigo)
            self.fuera_de_alcance(c)
        marcados = []
        for (pid, nombre) in m.filas("select Package_ID, Name from t_package where Parent_ID in (select Package_ID from "
                                     "t_package where Parent_ID=?) or Parent_ID=?", P_DA, P_DA):
            if any(nombre.startswith(cod + " ") for cod in CU_FUERA) or nombre == "Migracion de Datos":
                m.nota_paquete(pid, NOTA_FUERA)
                m.con.execute("update t_object set Stereotype=? where Object_Type='Package' and PDATA1=?", (FUERA, str(pid)))
                marcados.append(nombre)
        self.log("8. P16", "Casos de uso " + ", ".join(CU_FUERA) + " con el estereotipo «fuera de alcance» (no se "
                           "borran, D4); también sus paquetes de actividades (" + ", ".join(marcados) + ").")

    def paquetes(self):
        m = self.m
        capa = m.uno("select Object_ID from t_object where Object_Type='Package' and PDATA1=?", str(P_CAPA))
        repos = m.uno("select Object_ID from t_object where Object_Type='Package' and PDATA1=?", str(P_REPOS))
        for (cid,) in m.filas("select Connector_ID from t_connector where Start_Object_ID=? and End_Object_ID=?",
                              capa, repos):
            m.borrar_conector(cid)
        m.nota_paquete(P_CAPA, "v17 (P17): la Capa de Servicios depende solo del Modelo de Dominio. Los Repository son "
                               "interfaces del Modelo de Dominio (Fowler, PoEAA p. 322): la Capa de Servicios los usa sin "
                               "saltarse el dominio, y los implementa el Modelo de Persistencia.")
        casos = m.uno("select Object_ID from t_object where Object_Type='Package' and PDATA1=?", str(P_INTERACTORES))
        for destino in (P_DTO, P_PUERTOS):
            d = m.uno("select Object_ID from t_object where Object_Type='Package' and PDATA1=?", str(destino))
            m.conectar("Dependency", casos, d, Direction="Source -> Destination")
        self.log("8. P17", "Se borra la dependencia de paquetes Capa de Servicios → Repositories; queda Capa de Servicios "
                           "→ Modelo de Dominio con una nota. «Capa de Servicios – Casos de Uso» depende de Contratos "
                           "(DTO) e Integracion Externa (puertos).")

    # ============================================================================================ diagramas
    def diagramas(self):
        m = self.m
        did = m.uno("select Diagram_ID from t_diagram where Package_ID=? and Name='Casos de Uso - interactores'",
                    P_INTERACTORES)
        m.con.execute("delete from t_diagramobjects where Diagram_ID=?", (did,))
        m.con.execute("delete from t_diagramlinks where DiagramID=?", (did,))
        m.con.execute("update t_diagram set Name=?, Notes=? where Diagram_ID=?",
                      ("Capa de Servicios - interfaces por caso de uso",
                       "v17: una interfaz por caso de uso elemental del contrato (nombre del CU) y su implementación "
                       "«Servicio» + nombre del CU. Los 7 CU de menú (CLI-001, EMP-001, DIST-001, CONS-001, DOM-001, "
                       "PAG-001, TCK-001) no tienen servicio: solo muestran opciones en la GUI.", did))
        self.grilla(did, [interfaz for _, interfaz, _, _, _ in CASOS], [impl for _, _, impl, _, _ in CASOS])
        # Diagrama de dependencias: implementaciones → Repository y puertos.
        dep = m.nuevo_diagrama(P_INTERACTORES, "Capa de Servicios - dependencias de las implementaciones",
                               "v17: cada implementación usa los Repository del dominio y los puertos con dependencias "
                               "«use» (no con atributos), respuesta a «su capa de servicios está acoplada a la capa de "
                               "persistencia».", did)
        impls = []
        for _, _, impl, _, _ in CASOS:
            if impl not in impls:
                impls.append(impl)
        impls.append("ProxyAutorizacionConsultas")
        destinos = []
        for impl in impls:
            for (d,) in m.filas("select End_Object_ID from t_connector where Start_Object_ID=? and "
                                "Connector_Type='Dependency'", self.ids[impl]):
                if d not in destinos and m.paquete_de(d) in (P_REPOS, P_PUERTOS, P_DTO):
                    destinos.append(d)
        for i, impl in enumerate(impls):
            m.poner(dep, self.ids[impl], 40 + (i % 2) * 300, -40 - (i // 2) * 90, 270, 60)
        for j, d in enumerate(destinos):
            m.poner(dep, d, 900 + (j % 2) * 300, -40 - (j // 2) * 110, 270, 70)
        m.con.execute("update t_diagram set StyleEx=replace(ifnull(StyleEx,''),'HideAtts=0','HideAtts=1') "
                      "where Diagram_ID=?", (dep,))
        # Apoyo de casos de uso.
        apoyo = m.nuevo_diagrama(self.p_apoyo, "Apoyo de casos de uso", "v17: clases de apoyo de la Capa de Servicios.",
                                 did)
        for i, (oid,) in enumerate(m.filas("select Object_ID from t_object where Package_ID=? and Object_Type in "
                                           "('Class','DataType')", self.p_apoyo)):
            m.poner(apoyo, oid, 40 + (i % 3) * 360, -40 - (i // 3) * 330, 330, m.alto_clase(oid))
        # Consultas (Proxy): las tres interfaces en lugar de IServicioConsultas.
        proxy = self.diag_proxy
        for k, interfaz in enumerate(CONSULTAS):
            m.poner(proxy, self.ids[interfaz], 40 + k * 330, 200, 300, m.alto_clase(self.ids[interfaz]))
        for nombre in ("ServicioConsultas", "ProxyAutorizacionConsultas"):
            oid = self.ids[nombre]
            if m.en_diagrama(proxy, oid):
                m.mostrar_conectores(proxy, oid)
        # Vista general unificada (3.) y dominio + persistencia (2.).
        general = m.uno("select Diagram_ID from t_diagram where Package_ID=? and Name like '3.%'", P_VISTAS)
        self.grilla(general, [interfaz for _, interfaz, _, _, _ in CASOS], [impl for _, _, impl, _, _ in CASOS],
                    arriba=m.borde_inferior(general) - 120)
        dos = m.uno("select Diagram_ID from t_diagram where Package_ID=? and Name like '2.%'", P_VISTAS)
        y = m.borde_inferior(dos) - 60
        for i, nombre in enumerate(("CriterioTickets", "RepositoriosCatalogoJpa", "AccesoJpa", "MapeadorJpa",
                                    "EscritorPersonaJpa")):
            oid = self.ids.get(nombre) or self.clase(nombre, [P_REPOS, P_PERSIST])
            m.poner(dos, oid, 40 + i * 300, y, 270, m.alto_clase(oid))
        # Integración: adaptadores y adaptados.
        integ = m.diagrama_de(P_INTEGRACION)
        y = m.borde_inferior(integ) - 60
        for i, nombre in enumerate(("SimuladorFranquicia", "AdaptadorRegistradorExterno", "ApiRegistradorExterno",
                                    "GeneradorXmlSolicitud")):
            oid = self.clase(nombre, [P_INTEGRACION])
            m.poner(integ, oid, 40 + i * 300, y, 270, m.alto_clase(oid))
        puertos = m.diagrama_de(P_PUERTOS)
        m.poner(puertos, self.ids["IGeneradorXml"], 40, m.borde_inferior(puertos) - 60, 260, 70)
        m.poner(puertos, self.clase("ResultadoTransaccion", [P_PUERTOS]), 340, m.borde_inferior(puertos) + 70 - 60,
                260, 100)
        self.log("1.7 Diagramas", "«Casos de Uso - interactores» se rehace como «Capa de Servicios - interfaces por caso "
                                  "de uso»; nuevos «Capa de Servicios - dependencias de las implementaciones» y «Apoyo de "
                                  "casos de uso»; «Consultas - Proxy de proteccion» muestra las tres interfaces; «3. "
                                  "Diagrama General Unificado» incluye la capa nueva.")
        self.log("8. P18", "Vistas generales: «1. Modelo de Dominio» con EstadoEnAtencion, InformeEstructura, "
                           "AccesoDenegado, CatalogoIncompleto, ErrorAccesoDatos, TransicionNoPermitida y Sesion; «2.» "
                           "con CriterioTickets, RepositoriosCatalogoJpa y las tres clases JPA nuevas; «3.» con la "
                           "Capa de Servicios nueva; «Persistencia - Mapeo O-R» con EstadoEnAtencion.")

    def grilla(self, diagrama: int, interfaces: list[str], impls: list[str], arriba: int = -40, columnas: int = 6):
        m = self.m
        vistos = []
        for interfaz, impl in zip(interfaces, impls):
            vistos.append((interfaz, impl))
        consultas_x = None
        for k, (interfaz, impl) in enumerate(vistos):
            fila, col = divmod(k, columnas)
            x = 40 + col * 330
            y = arriba - fila * 520
            m.poner(diagrama, self.ids[interfaz], x, y, 300, m.alto_clase(self.ids[interfaz], 60))
            if impl == "ServicioConsultas":
                if consultas_x is None:
                    consultas_x = (x, y)
                    m.poner(diagrama, self.ids[impl], x, y - 170, 300, 120)
                    m.poner(diagrama, self.ids["ProxyAutorizacionConsultas"], x + 330 * 2, y - 170 - 200, 300, 120)
                continue
            m.poner(diagrama, self.ids[impl], x, y - 170, 300, 300)
        for interfaz, impl in vistos:
            m.mostrar_conectores(diagrama, self.ids[interfaz])

    # ============================================================================================ cierre
    def marcar_version(self, origen: str):
        m = self.m
        texto = (f"v17 (generada desde {origen} con scripts/generar_qea_v17.py, 05/12/2026): plan de cambios de la v16, "
                 "puntos 1 a 6 y sección 8, con las decisiones D1 (Iterator fuera de alcance), D2 (Servicio + nombre "
                 "del CU), D3 (tres interfaces de consulta) y D4 (lo que está fuera del contrato se conserva con "
                 "«fuera de alcance»). Detalle en docs/modelo-v17/CAMBIOS-v17.md.")
        m.nota_paquete(1, texto)

    def ejecutar(self, origen: str):
        self.capa_de_servicios()
        self.persistencia()
        self.tarjeta_sin_cifrar()
        self.patrones()
        self.actividades()
        self.seccion8()
        self.diagramas()
        self.marcar_version(origen)
        self.auditar()

    def auditar(self):
        """Comprobaciones mínimas: nada apunta a elementos borrados."""
        m = self.m
        problemas = []
        for tabla, a, b in (("t_connector", "Start_Object_ID", "Connector_ID"), ("t_connector", "End_Object_ID", "Connector_ID"),
                            ("t_diagramobjects", "Object_ID", "Diagram_ID"), ("t_attribute", "Object_ID", "ID"),
                            ("t_operation", "Object_ID", "OperationID")):
            n = m.uno(f"select count(*) from {tabla} where {a} not in (select Object_ID from t_object)")
            if n:
                problemas.append(f"{tabla}.{a}: {n} huérfanos")
        n = m.uno("select count(*) from t_diagramlinks where ConnectorID not in (select Connector_ID from t_connector)")
        if n:
            problemas.append(f"t_diagramlinks: {n} huérfanos")
        n = m.uno("select count(*) from t_object where Package_ID not in (select Package_ID from t_package)")
        if n:
            problemas.append(f"t_object.Package_ID: {n} huérfanos")
        n = m.uno("select count(*) from t_object where Classifier>0 and Classifier not in (select Object_ID from t_object)")
        if n:
            problemas.append(f"t_object.Classifier: {n} huérfanos")
        n = m.uno("select count(*) from t_object o join t_object c on c.Object_ID=o.Classifier where o.Package_ID between "
                  "206 and 212 and c.Name in (" + ",".join("'" + v + "'" for v in TIPO_INTERFAZ) + ") and c.Package_ID=?",
                  P_INTERACTORES)
        if n:
            problemas.append(f"{n} líneas de vida siguen tipadas con una clase v16 del caso de uso")
        if problemas:
            raise SystemExit("Auditoría de la v17: " + "; ".join(problemas))


def escribir_cambios(m: Modelo, ruta: Path, origen: str, destino: str):
    secciones: dict[str, list[str]] = {}
    for linea in m.log:
        seccion, texto = linea.split("\t", 1)
        secciones.setdefault(seccion, []).append(texto)
    orden = sorted(secciones, key=lambda s: [int(x) if x.isdigit() else x for x in re.findall(r"\d+|\D+", s)])
    cuerpo = "\n\n".join(f"## {s}\n\n" + "\n".join(f"- {t}" for t in secciones[s]) for s in orden)
    ruta.parent.mkdir(parents=True, exist_ok=True)
    ruta.write_text("<!-- Generado por scripts/generar_qea_v17.py. NO EDITAR A MANO. -->\n\n"
                    f"# Cambios de {destino} respecto de {origen}\n\n"
                    "Plan de cambios del 05/12/2026 (puntos 1 a 6 y sección 8) con las decisiones D1 = Iterator "
                    "«fuera de alcance» sobre Venta/Distribuidor, D2 = Servicio + nombre del CU, D3 = tres interfaces "
                    "de consulta y D4 = conservar con «fuera de alcance» lo que no está en el contrato.\n\n"
                    + cuerpo + "\n", encoding="utf-8")


def main(argv=None) -> int:
    parser = argparse.ArgumentParser(description=__doc__.splitlines()[0])
    parser.add_argument("v16", type=Path)
    parser.add_argument("v17", type=Path)
    parser.add_argument("--cambios", type=Path)
    parser.add_argument("--codigo-base", type=Path,
                        help="raíz de una copia del repositorio con el código anterior al plan (main en cbeb686); "
                             "por defecto, este repositorio")
    parser.add_argument("--codigo-final", type=Path,
                        help="raíz de una copia del repositorio con el código final (por defecto, este repositorio)")
    args = parser.parse_args(argv)
    if args.v16.resolve() == args.v17.resolve() or "v16" in args.v17.name:
        print("La v17 debe ser un archivo distinto: la v16 no se modifica.", file=sys.stderr)
        return 2
    sembrar(17)
    global CODIGO, USECASES, FINAL
    if args.codigo_base:
        CODIGO = args.codigo_base.resolve() / "app/src/main/java/edu/udistrital/ChibchaWeb"
        USECASES = CODIGO / "modelo/servicios/usecases"
        FINAL = CODIGO
    if args.codigo_final:
        FINAL = args.codigo_final.resolve() / "app/src/main/java/edu/udistrital/ChibchaWeb"
    shutil.copyfile(args.v16, args.v17)
    m = Modelo(args.v17)
    GeneradorV17(m).ejecutar(args.v16.name)
    m.con.commit()
    m.con.execute("vacuum")
    m.con.close()
    if args.cambios:
        escribir_cambios(m, args.cambios, args.v16.name, args.v17.name)
    print(f"{len(m.log)} cambios → {args.v17}")
    return 0


if __name__ == "__main__":
    sys.exit(main())

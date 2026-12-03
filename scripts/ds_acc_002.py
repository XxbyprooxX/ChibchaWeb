"""DS-ACC-002 Iniciar Sesion, tomado literalmente del código.

Fuentes: InicioAccesoPanel, PanelAcceso.mostrar, IniciarSesionPanel.alMostrar/ingresar, IniciarSesionControlador,
IniciarSesion (ejecutar, autenticar, rechazoPorEstado, registrarIntentoFallido, abrirSesion, maximoIntentos),
LectorParametros, Usuario, Sesion y Rol del dominio, SesionSimulada, Sesion de la GUI, VentanaPrincipal.alIniciarSesion,
PanelAplicacion, Navegador, BarraLateral, BarraSuperior y PanelInicio.

Decisiones del usuario (2026-12-02, «Haz todos los diagramas y después miramos los errores», recomendaciones D1–D6):
D1 los objetos de App.componerServicios están en DS-ACC-001; D2 el Repository es UsuariosEnTransicion /
PersonasConEspejoGui (clases literales del código); D3 las pantallas de los módulos son solo líneas de vida («create» +
nav.registrar) sin sus widgets; D4 el Composite de permisos se dibuja con un loop sobre las asignaciones; D5 el actor
escribe el usuario y la contraseña; D6 no se dibujan las TarjetaMetrica de PanelInicio.alMostrar.
"""
from __future__ import annotations

from ds_acc_001 import como_entero

NOTA_REPOSITORIO = ("Lo devuelve {repo} ({como}); no tiene «create» en este diagrama porque lo ejemplifica el "
                    "Repository.")

MODULOS = [
    # (constante Modulo, [(ruta, clase, condición por rol o None)])
    ("CLIENTES", [("CLIENTES", "GestionClientePanel", None), ("CLI_MODIFICAR", "ModificarPerfilClientePanel", "CLIENTE"),
                  ("CLI_ORDENAR_ELIMINACION", "OrdenarEliminacionPanel", "CLIENTE"),
                  ("CLI_SOLICITUDES", "SolicitudesEliminacionPanel", "ADMINISTRADOR")]),
    ("EMPLEADOS", [("EMPLEADOS", "GestionEmpleadosPanel", None), ("EMP_CREAR", "CrearEmpleadoPanel", None),
                   ("EMP_MODIFICAR", "ModificarEmpleadoPanel", None), ("EMP_ELIMINAR", "EliminarEmpleadoPanel", None)]),
    ("DISTRIBUIDORES", [("DISTRIBUIDORES", "GestionDistribuidoresPanel", None),
                        ("DIST_CREAR", "CrearDistribuidorPanel", None),
                        ("DIST_MODIFICAR", "ModificarDistribuidorPanel", None),
                        ("DIST_ELIMINAR", "EliminarDistribuidorPanel", None),
                        ("DIST_CHEQUES", "GenerarChequePanel", None)]),
    ("CONSULTAS", [("CONSULTAS", "GestionConsultasPanel", None), ("CONS_CLIENTES", "ConsultarClientePanel", None),
                   ("CONS_DISTRIBUIDORES", "ConsultarDistribuidorPanel", None),
                   ("CONS_EMPLEADOS", "ConsultarEmpleadoPanel", None)]),
    ("PAGOS", [("PAGOS", "GestionPagosPanel", None), ("PAG_CARGAR", "CargarPagoPanel", None),
               ("PAG_HISTORIAL", "HistorialCobrosPanel", None)]),
    ("DOMINIOS", [("DOMINIOS", "GestionDominiosPanel", None), ("DOM_REGISTRO", "SolicitarRegistroDominioPanel", None),
                  ("DOM_TRANSFERIR", "TransferirDominioPanel", None),
                  ("DOM_SOLICITUDES", "SolicitudesDominioPanel", None)]),
    ("SOPORTE", [("SOPORTE", "GestionSoportePanel", None), ("TCK_GENERAR", "GenerarTicketPanel", "CLIENTE"),
                 ("TCK_MIS_TICKETS", "MisTicketsPanel", "CLIENTE"), ("TCK_CONSULTAR", "ConsultarTicketsPanel", "else")]),
    ("MIGRACION", [("MIGRACION", "GestionMigracionPanel", None), ("MIG_MIGRAR", "MigrarDatosPanel", None),
                   ("MIG_VERIFICAR", "VerificarDatosPanel", None)]),
]


def construir(gen, paquete, Secuencia, principal) -> dict:
    """Un solo diagrama: el detalle de PanelAplicacion, registrarVistas, BarraLateral y PanelInicio se dibuja en
    DS-ACC-002, en el punto del código en que ocurre."""
    L = dict(gen.lifelines_acc_001)
    diagrama_principal(principal, L)
    gen.lifelines_acc_002 = L
    return {principal.nombre: principal}


def leer_entero(s, quien, lector, parametros, parametro, e, codigo, otra_rama):
    """LectorParametros.entero(parametros, codigo), igual que en DS-ACC-001."""
    s.m(quien, lector, "entero", f"parametros, {codigo}", "int")
    s.m(lector, parametros, "buscarPorCodigo", "codigo", "Optional<ParametroSistema>")
    s.r(parametros, lector, "Optional<ParametroSistema>")
    with s.frag("alt", "[Optional vacío]"):
        s.c(lector, e, "CatalogoIncompleto", '"Falta el parámetro " + codigo + "."', otra_rama=otra_rama)
        s.throw(lector, quien, "CatalogoIncompleto")
        s.operando("[else]")
        como_entero(s, lector, parametro, e, quien)
    s.r(lector, quien, "entero: int")


# ------------------------------------------------------------------------------------------------ principal
def diagrama_principal(s, L):
    usuario = s.existente(L["actor"])
    b_inicio = s.existente(L["inicio_ingresar"])
    panel_acceso = s.existente(L["panelAcceso"])
    login = s.existente(L["login"])
    campo_usuario = s.existente(L["login_usuario"])
    clave = s.existente(L["login_clave"])
    mostrar = s.existente(L["login_mostrar"])
    b_ingresar = s.existente(L["login_ingresar"])
    mensajes = s.existente(L["mensajes"])
    ctrl = s.existente(L["iniciarSesionControlador"])
    iniciar = s.existente(L["iniciarSesion"])
    usuarios = s.existente(L["usuarios"])
    cuenta = s.nueva("cuenta", "dominio:Usuario", NOTA_REPOSITORIO.format(
        repo="usuarios.buscarPorNombreUsuario", como="Optional<Usuario> encontrada; cuenta = encontrada.get()"))
    lector = s.existente(L["lector"])
    parametros = s.existente(L["parametros"])
    parametro = s.nueva("", "ParametroSistema", NOTA_REPOSITORIO.format(
        repo="parametros.buscarPorCodigo", como="Hibernate lee ParametroSistemaJpa y MapeadorJpa.parametro crea el "
                                                "objeto del dominio"))
    e = s.nueva("e", "CatalogoIncompleto", "Se lanza en una sola de sus ramas (cada «create» está en una rama "
                                           "excluyente); IniciarSesion.ejecutar la atrapa como e.")
    r = s.nueva("r", "ResultadoInicioSesion", "Record que devuelve IniciarSesion.ejecutar(); cada «create» está en "
                                              "una rama excluyente.")
    reloj = s.existente(L["reloj"])
    sesion = s.nueva("sesion", "dominio:Sesion", "Sesion del Modelo de Dominio (no se persiste).")
    rol = s.nueva("rol", "dominio:Rol", "Rol de la cuenta: sesion.usuario().rol().orElseThrow(…). Lo ejemplificó el "
                                        "Repository al reconstruir la cuenta.")
    personas = s.existente(L["personas"])
    persona = s.nueva("", "dominio:Persona", NOTA_REPOSITORIO.format(repo="personas.buscarPorCuenta(cuenta)",
                                                                     como="Optional<Persona>"))
    asignacion = s.nueva("a", "AsignacionPermiso", "Elemento de la lista asignaciones del Rol (lo ejemplificó el "
                                                   "Repository al reconstruir el Rol).")
    permiso = s.nueva("", "Permiso", "a.permiso(): PermisoSimple o GrupoPermisos (Composite); GrupoPermisos.obtenerModulos "
                                     "recorre sus hijos de la misma forma.")
    modulo = s.nueva("m", "ModuloSistema", "Módulo que devuelve rol.obtenerModulosHabilitados() (lo ejemplificó el "
                                           "Repository).")
    habilitado = s.nueva("", "ModuloHabilitado", "Uno por módulo habilitado (record).")
    datos = s.nueva("datos", "DatosSesion", "Record con los datos de la sesión para la interfaz.")
    sesion_gui = s.existente(L["sesionGui"])
    almacen = s.nueva("", "AlmacenDatos", "Clase de la GUI simulada: AlmacenDatos.get() devuelve el almacén en memoria "
                                          "(singleton).")
    u_gui = s.nueva("u", "gui:Usuario", "Cuenta de la GUI simulada (almacen.usuarios); la que coincide es la que "
                                        "abre la sesión de la GUI.")
    sesion_estatica = s.existente(L["sesion"])
    ex_bd = s.nueva("ex", "ExcepcionBaseDatos", "La lanza IniciarSesionControlador; IniciarSesionPanel la atrapa como ex.")
    ex_neg = s.nueva("ex", "ExcepcionNegocio", "La lanza IniciarSesionControlador; IniciarSesionPanel la atrapa como ex.")
    ventana = s.existente(L["ventana"])
    contenedor = s.existente(L["contenedor"])
    panel_app = s.nueva("panelAplicacion", "PanelAplicacion", "Campo panelAplicacion de VentanaPrincipal.")
    p_gui = s.nueva("", "gui:Persona", "Sesion.persona(): la persona de la cuenta de la GUI (usuarioActual.getPersona()).")
    rol_gui = s.nueva("", "gui:Rol", "Sesion.rol(): enum Rol de la GUI (usuarioActual.getRol()).")
    L.update(cuenta_gui=u_gui, persona_gui=p_gui, rol_gui=rol_gui, panelAplicacion=panel_app)

    s.nota("Enter en el campo clave hace lo mismo que el clic en «Ingresar» (clave.addActionListener(e -> ingresar())). "
           "Los Repository UsuariosEnTransicion y PersonasConEspejoGui consultan por dentro PostgreSQL y la memoria de "
           "la GUI (ADR-003); ese detalle no se dibuja.")
    s.m(usuario, b_inicio, "clic en «Iniciar sesión»")
    s.m(b_inicio, panel_acceso, "mostrar", "PanelAcceso.LOGIN")
    s.m(panel_acceso, login, "alMostrar")
    s.m(login, campo_usuario, "setText", '""')
    s.m(login, clave, "setText", '""')
    s.m(login, mostrar, "setSelected", "false")
    s.m(login, clave, "mostrar", "false")
    s.m(login, campo_usuario, "requestFocusInWindow", "", "boolean")
    s.m(panel_acceso, panel_acceso, "tarjetas.show", "contenido, tarjeta")
    s.m(usuario, campo_usuario, "escribe el usuario o correo")
    s.m(usuario, clave, "escribe la contraseña")
    s.m(usuario, b_ingresar, "clic en «Ingresar»")
    s.m(b_ingresar, login, "ingresar")
    s.m(login, campo_usuario, "valor", "", "String")
    s.r(campo_usuario, login, "valor: String")
    s.m(login, clave, "getPassword", "", "char[]")
    s.r(clave, login, "clave: char[]")
    s.m(login, campo_usuario, "marcarError", "faltaUsuario")
    s.m(login, clave, "marcarError", "faltaClave")
    with s.frag("break", "[faltaUsuario || faltaClave]", "DA-ACC-002: faltan datos."):
        s.m(login, mensajes, "error", 'this, "Datos incompletos", "Ingrese el usuario y la contraseña."')
    with s.frag("try", "[try]", "IniciarSesionPanel.ingresar(): try { servicio.iniciarSesion(usuario.valor(), clave.getPassword()); acceso.getVentana().alIniciarSesion(); } catch (ExcepcionNegocio ex) { … } catch (ExcepcionBaseDatos ex) { … }"):
        s.m(login, campo_usuario, "valor", "", "String")
        s.m(login, clave, "getPassword", "", "char[]")
        s.m(login, ctrl, "iniciarSesion", "usuario.valor(), clave.getPassword()", "Usuario")
        s.m(ctrl, iniciar, "ejecutar", "nombreUsuario, new String(clave)", "ResultadoInicioSesion")
        with s.frag("try", "[try]", "IniciarSesion.ejecutar(): try / catch (ErrorAccesoDatos | CatalogoIncompleto e). "
                                    "ErrorAccesoDatos la puede lanzar cualquier Repository cuando falla la base de datos."):
            s.m(iniciar, iniciar, "autenticar", 'nombreUsuario == null ? "" : nombreUsuario.trim(), credencial',
                "ResultadoInicioSesion")
            s.m(iniciar, usuarios, "buscarPorNombreUsuario", "nombreUsuario", "Optional<Usuario>")
            s.r(usuarios, iniciar, "encontrada: Optional<Usuario>")
            with s.frag("break", "[encontrada.isEmpty()]  FE-1"):
                s.c(iniciar, r, "ResultadoInicioSesion.rechazo", "CodigoInicioSesion.CREDENCIALES_INVALIDAS, "
                                                                 "MENSAJE_INCORRECTAS")
            s.m(iniciar, cuenta, "estadoCuenta", "", "EstadoCuenta")
            s.r(cuenta, iniciar, "estado: EstadoCuenta")
            s.m(iniciar, iniciar, "rechazoPorEstado", "cuenta.estadoCuenta()", "Optional<ResultadoInicioSesion>")
            with s.frag("alt", "[estado == BLOQUEADA]", "switch de rechazoPorEstado(estado): ACTIVA devuelve Optional.empty()."):
                s.c(iniciar, r, "ResultadoInicioSesion.rechazo", "CodigoInicioSesion.CUENTA_BLOQUEADA, MENSAJE_BLOQUEADA",
                    otra_rama=True)
                s.operando("[estado == INACTIVA]")
                s.c(iniciar, r, "ResultadoInicioSesion.rechazo", "CodigoInicioSesion.CUENTA_INACTIVA, MENSAJE_INACTIVA",
                    otra_rama=True)
                s.operando("[estado == PENDIENTE_VERIFICACION]")
                s.c(iniciar, r, "ResultadoInicioSesion.rechazo", "CodigoInicioSesion.CUENTA_NO_VERIFICADA, "
                                                                 "MENSAJE_NO_VERIFICADA", otra_rama=True)
                s.operando("[estado == ACTIVA]")
            with s.frag("break", "[rechazoPorEstado.isPresent()]  FE-1", "La cuenta no está ACTIVA: no suma intentos."):
                s.r(iniciar, iniciar, "rechazoPorEstado.get(): ResultadoInicioSesion")
            s.m(iniciar, cuenta, "verificarCredencial", "credencial", "boolean")
            s.r(cuenta, iniciar, "boolean")
            with s.frag("break", "[!cuenta.verificarCredencial(credencial)]  FE-1",
                        "Suma un intento y bloquea al llegar al máximo parametrizado."):
                s.m(iniciar, iniciar, "registrarIntentoFallido", "cuenta", "ResultadoInicioSesion")
                s.m(iniciar, iniciar, "maximoIntentos", "", "int")
                leer_entero(s, iniciar, lector, parametros, parametro, e, "ParametroSistema.MAX_INTENTOS_SESION", False)
                s.m(iniciar, cuenta, "registrarIntentoFallido")
                s.m(iniciar, cuenta, "superaMaximoIntentos", "maximo", "boolean")
                s.r(cuenta, iniciar, "llegoAlMaximo: boolean")
                with s.frag("opt", "[llegoAlMaximo]"):
                    s.m(iniciar, cuenta, "bloquear")
                s.m(iniciar, usuarios, "guardar", "cuenta")
                with s.frag("alt", "[llegoAlMaximo]"):
                    s.c(iniciar, r, "ResultadoInicioSesion.rechazo", "CodigoInicioSesion.CUENTA_BLOQUEADA, MENSAJE_BLOQUEO",
                        otra_rama=True)
                    s.operando("[else]")
                    s.m(iniciar, cuenta, "intentosRestantes", "maximo", "int")
                    s.c(iniciar, r, "ResultadoInicioSesion.rechazo", "CodigoInicioSesion.CREDENCIALES_INVALIDAS, "
                        "MENSAJE_INTENTOS_RESTANTES + cuenta.intentosRestantes(maximo)", otra_rama=True)
            # FP: abrirSesion
            s.m(iniciar, iniciar, "abrirSesion", "cuenta", "ResultadoInicioSesion")
            s.m(iniciar, reloj, "ahora", "", "LocalDateTime")
            s.r(reloj, iniciar, "ahora: LocalDateTime")
            s.c(iniciar, sesion, "Sesion", "cuenta, ahora")
            s.m(iniciar, sesion, "usuario", "", "Usuario")
            s.r(sesion, iniciar, "cuenta: Usuario")
            s.m(iniciar, cuenta, "rol", "", "Optional<Rol>")
            s.r(cuenta, iniciar, "Optional<Rol>")
            with s.frag("break", "[rol vacío: orElseThrow]"):
                s.c(iniciar, e, "CatalogoIncompleto", '"La cuenta no tiene rol asignado."', otra_rama=True)
                s.throw(iniciar, iniciar, "CatalogoIncompleto")
            s.m(iniciar, personas, "buscarPorCuenta", "cuenta", "Optional<Persona>")
            s.r(personas, iniciar, "Optional<Persona>")
            with s.frag("alt", "[persona presente]"):
                s.m(iniciar, persona, "nombreCompleto", "", "String")
                s.r(persona, iniciar, "nombrePersona: String")
                s.operando("[else]")
                s.m(iniciar, cuenta, "nombreUsuario", "", "String")
            s.m(iniciar, cuenta, "nombreUsuario", "", "String")
            s.m(iniciar, rol, "codigo", "", "String")
            s.m(iniciar, rol, "nombre", "", "String")
            s.m(iniciar, rol, "obtenerModulosHabilitados", "", "List<ModuloSistema>")
            with s.frag("loop", "[a : asignaciones]", "Rol (Client del Composite) recorre sus permisos de forma uniforme, "
                                                       "sin repetir módulos y en el orden del menú."):
                s.m(rol, asignacion, "permiso", "", "Permiso")
                s.r(asignacion, rol, "Permiso")
                s.m(rol, permiso, "obtenerModulos", "", "List<ModuloSistema>")
                s.r(permiso, rol, "List<ModuloSistema>")
            s.r(rol, iniciar, "List<ModuloSistema>")
            with s.frag("loop", "[m : rol.obtenerModulosHabilitados()]"):
                s.m(iniciar, modulo, "codigo", "", "String")
                s.m(iniciar, modulo, "nombre", "", "String")
                s.m(iniciar, modulo, "rutaVista", "", "String")
                s.m(iniciar, modulo, "orden", "", "int")
                s.c(iniciar, habilitado, "ModuloHabilitado", "m.codigo(), m.nombre(), m.rutaVista(), m.orden()")
            s.c(iniciar, datos, "DatosSesion", "cuenta.nombreUsuario(), nombrePersona, rol.codigo(), rol.nombre(), …")
            s.m(iniciar, cuenta, "registrarAcceso", "ahora")
            s.m(iniciar, usuarios, "guardar", "cuenta")
            s.c(iniciar, r, "ResultadoInicioSesion", 'CodigoInicioSesion.SESION_INICIADA, "", datos', otra_rama=True)
            s.operando("[catch (ErrorAccesoDatos | CatalogoIncompleto e)]  FE-2")
            s.m(iniciar, e, "getMessage", "", "String")
            s.c(iniciar, r, "ResultadoInicioSesion.rechazo", "CodigoInicioSesion.ERROR_CONEXION_BD, e.getMessage()",
                otra_rama=True)
        s.r(iniciar, ctrl, "r: ResultadoInicioSesion")
        s.m(ctrl, r, "exitoso", "", "boolean")
        with s.frag("alt", "[r.exitoso()]"):
            s.m(ctrl, r, "sesion", "", "DatosSesion")
            s.r(r, ctrl, "datos: DatosSesion")
            s.m(ctrl, datos, "nombreUsuario", "", "String")
            s.m(ctrl, datos, "modulos", "", "List<ModuloHabilitado>")
            with s.frag("loop", "[ModuloHabilitado::codigo]"):
                s.m(ctrl, habilitado, "codigo", "", "String")
            s.m(ctrl, sesion_gui, "abrir", "r.sesion().nombreUsuario(), códigos de los módulos", "Usuario")
            s.m(sesion_gui, almacen, "get", "", "AlmacenDatos")
            s.r(almacen, sesion_gui, "AlmacenDatos")
            with s.frag("loop", "[u : almacen.usuarios, hasta el primero que coincide]"):
                s.m(sesion_gui, u_gui, "getNombreUsuario", "", "String")
            with s.frag("break", "[ninguna cuenta coincide]"):
                s.throw(sesion_gui, ctrl, "IllegalStateException")
            s.m(sesion_gui, sesion_estatica, "iniciar", "usuario, modulosHabilitados")
            s.r(sesion_gui, ctrl, "usuario: Usuario")
            s.r(ctrl, login, "Usuario")
            s.operando("[r.codigo() == CodigoInicioSesion.ERROR_CONEXION_BD]  FE-2")
            s.m(ctrl, r, "codigo", "", "CodigoInicioSesion")
            s.m(ctrl, r, "mensaje", "", "String")
            s.c(ctrl, ex_bd, "ExcepcionBaseDatos", "r.mensaje()")
            s.throw(ctrl, login, "ExcepcionBaseDatos")
            s.operando("[else]  FE-1")
            s.m(ctrl, r, "mensaje", "", "String")
            s.c(ctrl, ex_neg, "ExcepcionNegocio", "r.mensaje()")
            s.throw(ctrl, login, "ExcepcionNegocio")
        s.nota("DA-ACC-002: sin excepción → «Mostrar ventana principal con los módulos habilitados» (acceso.getVentana().alIniciarSesion()).")
        s.m(login, panel_acceso, "getVentana", "", "VentanaPrincipal")
        s.r(panel_acceso, login, "ventana: VentanaPrincipal")
        s.m(login, ventana, "alIniciarSesion")
        with s.frag("opt", "[panelAplicacion != null]"):
            s.m(ventana, contenedor, "remove", "panelAplicacion")
        s.c(ventana, panel_app, "PanelAplicacion", "this")
        diagrama_panel_aplicacion(s, L)
        s.m(ventana, contenedor, "add", "panelAplicacion, TARJETA_APLICACION")
        s.m(ventana, ventana, "raiz.show", "contenedor, TARJETA_APLICACION")
        s.m(ventana, contenedor, "revalidate")
        s.m(ventana, sesion_estatica, "persona", "", "Persona")
        s.r(sesion_estatica, ventana, "Persona")
        s.m(ventana, p_gui, "getNombreCompleto", "", "String")
        s.m(ventana, sesion_estatica, "rol", "", "Rol")
        s.r(sesion_estatica, ventana, "Rol")
        s.m(ventana, rol_gui, "getEtiqueta", "", "String")
        s.m(ventana, ventana, "setTitle", '"ChibchaWeb · " + Sesion.persona().getNombreCompleto() + " (" + '
                                          'Sesion.rol().getEtiqueta() + ")"')
        s.operando("[catch (ExcepcionNegocio ex)]  FE-1")
        s.m(login, clave, "setText", '""')
        s.m(login, clave, "marcarError", "true")
        s.m(login, ex_neg, "getMessage", "", "String")
        s.m(login, mensajes, "error", 'this, "Credenciales inválidas", ex.getMessage()')
        s.operando("[catch (ExcepcionBaseDatos ex)]  FE-2")
        s.m(login, ex_bd, "getMessage", "", "String")
        s.m(login, mensajes, "errorBaseDatos", "this, ex.getMessage()")


# ------------------------------------------------------------------------------------------------ PanelAplicacion
def diagrama_panel_aplicacion(s, L):
    ventana = s.existente(L["ventana"])
    panel_app = s.existente(L["panelAplicacion"])
    nav = s.nueva("nav", "Navegador", "Campo nav de PanelAplicacion.")
    nav_contenedor = s.nueva("contenedor", "JPanel", "Campo contenedor de Navegador (CardLayout tarjetas).")
    barra = s.nueva("", "BarraLateral", "new BarraLateral(nav, this::cerrarSesion) (sin variable).")
    centro = s.nueva("centro", "JPanel", "Variable local del constructor de PanelAplicacion.")
    superior = s.nueva("", "BarraSuperior", "new BarraSuperior(nav) (sin variable). Solo tiene JLabel e Insignia: "
                                            "sus etiquetas no se dibujan.")
    sesion = s.existente(L["sesion"])
    rol_gui = s.existente(L["rol_gui"])
    p_gui = s.existente(L["persona_gui"])
    L.update(nav=nav, nav_contenedor=nav_contenedor, barraLateral=barra, barraSuperior=superior)
    s.m(panel_app, panel_app, "super", "new BorderLayout()")
    s.m(panel_app, ventana, "servicios", "", "ServiciosPresentacion")
    s.r(ventana, panel_app, "servicios: ServiciosPresentacion")
    s.c(panel_app, nav, "Navegador", "ventana.servicios()")
    s.c(nav, nav_contenedor, "JPanel", "tarjetas")
    s.m(panel_app, panel_app, "registrarVistas")
    diagrama_registrar_vistas(s, L)
    s.c(panel_app, barra, "BarraLateral", "nav, this::cerrarSesion")
    diagrama_barra_lateral(s, L)
    s.m(panel_app, panel_app, "add", "new BarraLateral(nav, this::cerrarSesion), BorderLayout.WEST")
    s.c(panel_app, centro, "JPanel", "new BorderLayout()")
    s.c(panel_app, superior, "BarraSuperior", "nav")
    s.m(superior, superior, "super", "new BorderLayout()")
    s.m(superior, sesion, "rol", "", "Rol")
    s.m(superior, rol_gui, "getEtiqueta", "", "String")
    s.m(superior, sesion, "persona", "", "Persona")
    s.m(superior, p_gui, "getNombreCompleto", "", "String")
    s.m(superior, nav, "alCambiar", "v -> { … migas.setText(…) }")
    s.m(panel_app, centro, "add", "new BarraSuperior(nav), BorderLayout.NORTH")
    s.m(panel_app, nav, "getContenedor", "", "JPanel")
    s.r(nav, panel_app, "contenedor: JPanel")
    s.m(panel_app, centro, "add", "nav.getContenedor(), BorderLayout.CENTER")
    s.m(panel_app, panel_app, "add", "centro, BorderLayout.CENTER")
    s.m(panel_app, nav, "ir", "Rutas.INICIO")
    completar_ir(s, L, nav, barra, superior)


def completar_ir(s, L, nav, barra, superior):
    """nav.ir(Rutas.INICIO): alMostrar de PanelInicio, show del CardLayout y los oyentes (marcar y migas)."""
    inicio = s.existente(L["panelInicio"])
    sesion = s.existente(L["sesion"])
    elemento = s.existente(L["elementoMenu"])
    s.m(nav, inicio, "alMostrar")
    s.m(inicio, sesion, "rol", "", "Rol")
    s.m(inicio, sesion, "persona", "", "Persona")
    s.nota("PanelInicio.alMostrar(): las TarjetaMetrica de cada rol (alt CLIENTE / DISTRIBUIDOR / SOPORTE / else) no se "
           "dibujan: son paneles sin widgets interactivos (decisión D6).")
    s.m(nav, nav, "tarjetas.show", "contenedor, ruta")
    with s.frag("loop", "[o : oyentes]", "Oyentes registrados con nav.alCambiar: el de BarraLateral y el de "
                                         "BarraSuperior."):
        s.m(nav, barra, "marcar", "Rutas.moduloDe(v.getRuta())")
        with s.frag("loop", "[(m, e) : elementos]"):
            s.m(barra, elemento, "setActivo", "m == activo")
        s.m(nav, superior, "migas.setText", "…")


# ------------------------------------------------------------------------------------------------ registrarVistas
def diagrama_registrar_vistas(s, L):
    panel_app = s.existente(L["panelAplicacion"])
    sesion = s.existente(L["sesion"])
    nav = s.existente(L["nav"])
    nav_contenedor = s.existente(L["nav_contenedor"])
    inicio = s.nueva("", "PanelInicio", "new PanelInicio(nav) (sin variable).")
    L["panelInicio"] = inicio
    paneles = {}
    import ds_cli_002
    detalle = {"GestionClientePanel": ds_cli_002.constructor_gestion_cliente,
               "ModificarPerfilClientePanel": ds_cli_002.constructor_modificar_cliente}
    for _, vistas in MODULOS:
        for _, clase, _ in vistas:
            nota = (f"new {clase}(nav) (sin variable). Su constructor se dibuja aquí porque DS-CLI-002 usa sus widgets."
                    if clase in detalle else
                    f"new {clase}(nav) (sin variable). Sus widgets no se dibujan: no hay DS de su caso de uso "
                    "(decisión D3).")
            paneles[clase] = s.nueva("", clase, nota)
    s.nota("Navegador.registrar(ruta, vista): vistas.put(ruta, vista); vista.setRuta(ruta); contenedor.add(vista, ruta).")

    def registrar(ruta, clase, panel):
        s.m(panel_app, nav, "registrar", f"Rutas.{ruta}, new {clase}(nav)")
        s.m(nav, panel, "setRuta", "ruta")
        s.m(nav, nav_contenedor, "add", "vista, ruta")

    s.m(panel_app, sesion, "rol", "", "Rol")
    s.r(sesion, panel_app, "rol: Rol")
    s.c(panel_app, inicio, "PanelInicio", "nav")
    diagrama_panel_inicio(s, L)
    registrar("INICIO", "PanelInicio", inicio)
    for modulo, vistas in MODULOS:
        s.m(panel_app, panel_app, "permite", f"Modulo.{modulo}", "boolean")
        s.m(panel_app, sesion, "permite", "m", "boolean")
        s.r(sesion, panel_app, "boolean")
        with s.frag("opt", f"[permite(Modulo.{modulo})]"):
            pendientes = list(vistas)
            while pendientes:
                ruta, clase, condicion = pendientes.pop(0)
                if condicion is None:
                    s.c(panel_app, paneles[clase], clase, "nav")
                    if clase in detalle:
                        detalle[clase](s, L, paneles[clase])
                    registrar(ruta, clase, paneles[clase])
                    continue
                grupo = [(ruta, clase)] + [(r, c) for r, c, k in pendientes if k == condicion]
                pendientes = [v for v in pendientes if v[2] != condicion]
                otro = [(r, c) for r, c, k in pendientes if k == "else"]
                pendientes = [v for v in pendientes if v[2] != "else"]
                with s.frag("alt" if otro else "opt", f"[rol == Rol.{condicion}]"):
                    for r, c in grupo:
                        s.c(panel_app, paneles[c], c, "nav")
                        if c in detalle:
                            detalle[c](s, L, paneles[c])
                        registrar(r, c, paneles[c])
                    if otro:
                        s.operando("[else]")
                        for r, c in otro:
                            s.c(panel_app, paneles[c], c, "nav")
                            registrar(r, c, paneles[c])


# ------------------------------------------------------------------------------------------------ BarraLateral
def diagrama_barra_lateral(s, L):
    barra = s.existente(L["barraLateral"])
    sesion = s.existente(L["sesion"])
    nav = s.existente(L["nav"])
    arriba = s.nueva("arriba", "JPanel", "Variable local del constructor (BoxLayout vertical).")
    elemento = s.nueva("e", "ElementoMenu", "Una opción por módulo permitido (variable local del loop).")
    abajo = s.nueva("abajo", "JPanel", "Variable local del constructor.")
    salir = s.nueva("salir", "JButton", "Botón «Cerrar sesión» (variable local).")
    p_gui = s.existente(L["persona_gui"])
    u_gui = s.existente(L["cuenta_gui"])
    rol_gui = s.existente(L["rol_gui"])
    L["elementoMenu"] = elemento
    s.nota("Se omiten el logo y el panel usuario (Avatar y JLabel) y los setFont/setForeground/setBorder.")
    s.m(barra, barra, "super", "new BorderLayout()")
    s.c(barra, arriba, "JPanel")
    with s.frag("loop", "[m : Modulo.values()]"):
        s.m(barra, sesion, "permite", "m", "boolean")
        s.r(sesion, barra, "boolean")
        with s.frag("opt", "[Sesion.permite(m)]"):
            s.c(barra, elemento, "ElementoMenu", "m, () -> nav.ir(Rutas.rutaDe(m))")
            s.m(barra, arriba, "add", "e")
    s.m(barra, barra, "add", "arriba, BorderLayout.NORTH")
    s.c(barra, abajo, "JPanel", "new BorderLayout(0, 10)")
    s.m(barra, sesion, "persona", "", "Persona")
    s.m(barra, p_gui, "getNombreCompleto", "", "String")
    s.m(barra, sesion, "usuario", "", "Usuario")
    s.m(barra, u_gui, "getNombreUsuario", "", "String")
    s.m(barra, sesion, "rol", "", "Rol")
    s.m(barra, rol_gui, "getEtiqueta", "", "String")
    s.c(barra, salir, "JButton", '"Cerrar sesión"')
    s.m(barra, salir, "addActionListener", "e -> alCerrarSesion.run()")
    s.m(barra, abajo, "add", "salir, BorderLayout.SOUTH")
    s.m(barra, barra, "add", "abajo, BorderLayout.SOUTH")
    s.m(barra, nav, "alCambiar", "v -> marcar(Rutas.moduloDe(v.getRuta()))")


# ------------------------------------------------------------------------------------------------ PanelInicio
def diagrama_panel_inicio(s, L):
    inicio = s.existente(L["panelInicio"])
    contenido = s.nueva("contenido", "JPanel", "Campo contenido de Vista (BorderLayout).")
    encabezado = s.nueva("encabezado", "EncabezadoVista", "Campo encabezado de Vista. rutaPadre == null: sin botón "
                                                          "«Volver».")
    nav = s.existente(L["nav"])
    servicios = s.existente(L["servicios"])
    simulados = s.existente(L["simulados"])
    almacen = s.nueva("almacen", "AlmacenSimulado", "Campo almacen (PuertoResumen) de PanelInicio: "
                                                    "ServiciosSimulados.resumen() devuelve new AlmacenSimulado().")
    sesion = s.existente(L["sesion"])
    p_gui = s.existente(L["persona_gui"])
    cuerpo = s.nueva("cuerpo", "JPanel", "Variable local del constructor.")
    accesos = s.nueva("accesos", "JPanel", "Variable local del constructor.")
    menu = s.nueva("menu", "MenuOpciones", "Variable local del constructor (3 columnas).")
    tile = s.nueva("", "Tile", "new Tile(…) en MenuOpciones.agregar: uno por módulo.")
    componentes = s.nueva("", "Componentes", "Clase con métodos estáticos.")
    desplazable = s.nueva("", "PanelDesplazable", "new PanelDesplazable(contenido) en Componentes.desplazable.")
    desplazamiento = s.nueva("s", "JScrollPane", "Variable s de Componentes.desplazable.")
    s.nota("Se omiten metricas (JPanel con TarjetaMetrica, sin widgets interactivos) y la cabecera «Accesos rápidos» "
           "(Componentes.cabeceraSeccion: solo JLabel).")
    s.m(inicio, inicio, "Vista", 'nav, "Inicio", "", null')
    s.c(inicio, contenido, "JPanel", "new BorderLayout()")
    s.c(inicio, encabezado, "EncabezadoVista", "titulo, descripcion, rutaPadre == null ? null : e -> volver()")
    s.m(inicio, inicio, "add", "encabezado, BorderLayout.NORTH")
    s.m(inicio, inicio, "add", "contenido, BorderLayout.CENTER")
    s.m(inicio, nav, "servicios", "", "ServiciosPresentacion")
    s.r(nav, inicio, "servicios: ServiciosPresentacion")
    s.m(inicio, servicios, "resumen", "", "PuertoResumen")
    s.m(servicios, simulados, "resumen", "", "PuertoResumen")
    s.c(simulados, almacen, "AlmacenSimulado")
    s.r(simulados, servicios, "PuertoResumen")
    s.r(servicios, inicio, "almacen: PuertoResumen")
    s.m(inicio, inicio, "getEncabezado", "", "EncabezadoVista")
    s.m(inicio, sesion, "persona", "", "Persona")
    s.m(inicio, p_gui, "getNombreCompleto", "", "String")
    s.m(inicio, encabezado, "setDescripcion", '"Bienvenido(a), " + Sesion.persona().getNombreCompleto() + ". Estos son '
                                              'los módulos habilitados para su perfil."')
    s.c(inicio, cuerpo, "JPanel", "new BorderLayout(0, 24)")
    s.c(inicio, accesos, "JPanel", "new BorderLayout()")
    s.c(inicio, menu, "MenuOpciones", "3")
    with s.frag("loop", "[m : Modulo.values()]"):
        s.m(inicio, sesion, "permite", "m", "boolean")
        with s.frag("opt", "[m != Modulo.INICIO && Sesion.permite(m)]"):
            s.m(inicio, menu, "agregar", 'm.getSigla(), m.getTitulo(), m.getDescripcion(), "MÓDULO", '
                                         '() -> nav.ir(Rutas.rutaDe(m))', "MenuOpciones")
            s.c(menu, tile, "Tile", "sigla, titulo, descripcion, codigoCasoUso, color, accion", otra_rama=True)
            s.m(menu, menu, "add", "new Tile(…)")
    s.m(inicio, accesos, "add", "menu, BorderLayout.CENTER")
    s.m(inicio, cuerpo, "add", "accesos, BorderLayout.CENTER")
    s.m(inicio, componentes, "desplazable", "cuerpo", "JScrollPane")
    s.c(componentes, desplazable, "PanelDesplazable", "contenido")
    s.m(desplazable, desplazable, "add", "contenido, BorderLayout.NORTH")
    s.c(componentes, desplazamiento, "JScrollPane", "new PanelDesplazable(contenido)")
    s.r(componentes, inicio, "s: JScrollPane")
    s.m(inicio, inicio, "getContenido", "", "JPanel")
    s.m(inicio, contenido, "add", "Componentes.desplazable(cuerpo), BorderLayout.CENTER")

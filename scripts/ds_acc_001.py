"""DS-ACC-001 Cargar Interfaz («Iniciar aplicación»), tomado literalmente del código.

Fuentes: App.main, VentanaPrincipal, PanelAcceso, InicioAccesoPanel, IniciarSesionPanel, CrearPerfilPanel,
RecuperarContrasenaPanel, MarcoAcceso, FormularioPerfil, FormularioBuilder, EncabezadoVista, Componentes,
ServiciosConCasosDeUso, CargarInterfazControlador, CargarInterfaz y LectorParametros.

Un solo diagrama (UML 2.x): el detalle de cada constructor y de App.componerServicios se dibuja en el mismo
diagrama, en el punto del código en que ocurre. Cada función dibuja un método sobre el diagrama que recibe. El único
``ref`` lleva a DS-ACC-002 (otro DS principal) con gates. Todas las líneas de vida viven en el paquete
«ACC-001 Cargar Interfaz».
"""
from __future__ import annotations

NOTA_HIBERNATE = ("Cada ParametroSistema lo ejemplifica RepositorioParametrosJpa.buscarPorCodigo (Hibernate lee "
                  "ParametroSistemaJpa y MapeadorJpa.parametro crea el objeto del dominio); llega como valor de "
                  "retorno y por eso no tiene «create» en este diagrama.")


def construir(gen, paquete, Secuencia, acc_002) -> dict:
    principal = Secuencia(gen, paquete, "ACC-001 Cargar Interfaz",
                          "DS-ACC-001 («Iniciar aplicación»): App.main hasta ventana.setVisible(true). "
                          "Fuente: App.java, VentanaPrincipal.java, PanelAcceso.java y sus pantallas, "
                          "CargarInterfazControlador.java, CargarInterfaz.java.")
    gen.lifelines_acc_001 = diagrama_principal(principal, acc_002)
    return {principal.nombre: principal}


# ------------------------------------------------------------------------------------------------ principal
def diagrama_principal(s, acc_002):
    usuario = s.nueva("Usuario", "Usuario", "Persona que abre la aplicación.", actor=True)
    app = s.nueva("", "App", "Clase App (composition root): métodos estáticos main y componerServicios.")
    manejador = s.nueva("", "ManejadorErroresInesperados", "Clase con métodos estáticos.")
    opciones = s.nueva("", "JOptionPane", "Clase de Swing (métodos estáticos).")
    sistema = s.nueva("", "System", "java.lang.System (métodos estáticos).")

    s.m(usuario, app, "main", "args")
    s.m(app, manejador, "instalar")
    with s.frag("try", "[try]", "App.main(): try { servicios = componerServicios(); } catch (PersistenceException | "
                                "ErrorAccesoDatos e) { … } catch (RuntimeException e) { … }"):
        s.m(app, app, "componerServicios", "", "ServiciosPresentacion")
        s.m(app, app, "componerServicios", "UnidadPersistencia.crear(ESQUEMA, GENERACION_ESQUEMA)",
            "ServiciosPresentacion")
        C = diagrama_componer(s, app)
        s.r(app, app, "servicios: ServiciosPresentacion")
        s.operando("[catch (PersistenceException | ErrorAccesoDatos e)]")
        s.m(app, opciones, "showMessageDialog", 'null, MENSAJE_SIN_BASE, "Error de base de datos", '
                                               "JOptionPane.ERROR_MESSAGE")
        s.m(app, sistema, "exit", "1")
        s.operando("[catch (RuntimeException e)]")
        s.m(app, app, "REGISTRO_APP.log", 'Level.SEVERE, "No se pudo iniciar ChibchaWeb", e')
        s.m(app, manejador, "detalle", "e", "String")
        s.r(manejador, app, "detalle: String")
        s.m(app, opciones, "showMessageDialog", 'null, MENSAJE_ARRANQUE + ManejadorErroresInesperados.detalle(e), '
                                               '"Error al iniciar", JOptionPane.ERROR_MESSAGE')
        s.m(app, sistema, "exit", "1")
    s.nota("DA-ACC-001: el catch (PersistenceException | ErrorAccesoDatos e) es el evento «Error al conectar a la "
           "base de datos» → «Mostrar mensaje de error de base de datos y cerrar la aplicación». El catch "
           "(RuntimeException e) no está en el DA-ACC-001 (registrado en discrepancias.md). Los dos terminan con "
           "System.exit(1).")
    parametros = s.existente(C["parametros"])
    roles = s.existente(C["roles"])
    cargar = s.existente(C["cargarInterfaz"])
    controlador = s.existente(C["cargarInterfazControlador"])
    servicios = s.existente(C["servicios"])
    swing = s.nueva("", "SwingUtilities", "Clase de Swing (métodos estáticos).")
    tema = s.nueva("", "Tema", "Clase con métodos estáticos.")
    ventana = s.nueva("ventana", "VentanaPrincipal", "JFrame principal de la aplicación.")
    contenedor = s.nueva("contenedor", "JPanel", "Campo contenedor de VentanaPrincipal (CardLayout raiz).")
    panel_acceso = s.nueva("panelAcceso", "PanelAcceso", "Campo panelAcceso de VentanaPrincipal.")
    sesion = s.nueva("", "Sesion", "controlador.simulado.servicio.Sesion: sesión de la GUI (métodos estáticos).")
    lector = s.nueva("", "LectorParametros", "Clase con métodos estáticos (paquete de los casos de uso).")
    parametro = s.nueva("", "ParametroSistema", NOTA_HIBERNATE)
    catalogo = s.nueva("e", "CatalogoIncompleto",
                       "Se lanza en una sola de sus ramas (cada «create» está en una rama excluyente); "
                       "CargarInterfaz.ejecutar la atrapa como e.")
    resultado = s.nueva("r", "ResultadoCargaInterfaz",
                        "Record que devuelve CargarInterfaz.ejecutar(); cada «create» está en una rama excluyente.")
    error_bd = s.nueva("e", "ExcepcionBaseDatos", "La lanza CargarInterfazControlador; VentanaPrincipal la atrapa como e.")
    error_negocio = s.nueva("e", "ExcepcionNegocio", "La lanza CargarInterfazControlador; VentanaPrincipal la atrapa como e.")
    mensajes = s.nueva("", "Mensajes", "Clase con métodos estáticos (diálogos).")
    L = dict(ventana=ventana, panelAcceso=panel_acceso, app=app, sesion=sesion, mensajes=mensajes, lector=lector,
             actor=usuario, contenedor=contenedor, catalogo=catalogo, parametro=parametro, **C)

    s.m(app, swing, "invokeLater", "() -> { … }")
    s.nota("El cuerpo de la lambda de SwingUtilities.invokeLater (mensajes siguientes) corre en el hilo de eventos "
           "de Swing. Se omiten las llamadas cosméticas (setMinimumSize, setSize, setLocationRelativeTo, "
           "setBackground) y los layouts (CardLayout raiz).")
    s.m(app, tema, "instalar")
    s.c(app, ventana, "VentanaPrincipal", "servicios")
    s.c(ventana, contenedor, "JPanel", "raiz")
    s.m(ventana, ventana, "setDefaultCloseOperation", "WindowConstants.EXIT_ON_CLOSE")
    s.c(ventana, panel_acceso, "PanelAcceso", "this")
    L.update(diagrama_panel_acceso(s, L))
    s.m(ventana, contenedor, "add", "panelAcceso, TARJETA_ACCESO")
    s.m(ventana, ventana, "setContentPane", "contenedor")
    s.m(ventana, ventana, "mostrarAcceso")
    s.m(ventana, sesion, "activa", "", "boolean")
    s.r(sesion, ventana, "activa: boolean")
    with s.frag("alt", "[Sesion.activa()]"):
        s.ref(acc_002, [contenedor, panel_acceso], ventana, "alIniciarSesion", retorno="",
              nota="ref DS-ACC-002 Iniciar Sesion: al arrancar nunca hay sesión activa; alIniciarSesion() está "
                   "dibujado en DS-ACC-002.")
        s.operando("[else]")
        s.m(ventana, panel_acceso, "mostrar", "PanelAcceso.INICIO")
        s.m(panel_acceso, panel_acceso, "tarjetas.show", "contenido, tarjeta")
        s.m(ventana, ventana, "raiz.show", "contenedor, TARJETA_ACCESO")
    # «Cargar Datos Iniciales De Empresa»
    s.m(app, ventana, "cargarInterfaz", "", "boolean")
    with s.frag("try", "[try]", "VentanaPrincipal.cargarInterfaz(): try { servicios.cargarInterfaz().cargarInterfaz(); "
                                "return true; } catch (ExcepcionBaseDatos e) … catch (ExcepcionNegocio e) … catch "
                                "(RuntimeException e) …; return false."):
        s.m(ventana, servicios, "cargarInterfaz", "", "PuertoCargarInterfaz")
        s.r(servicios, ventana, "cargarInterfaz: PuertoCargarInterfaz")
        s.m(ventana, controlador, "cargarInterfaz")
        s.m(controlador, cargar, "ejecutar", "", "ResultadoCargaInterfaz")
        with s.frag("try", "[try]", "CargarInterfaz.ejecutar(): try / catch (CatalogoIncompleto) / catch "
                                    "(ErrorAccesoDatos). ErrorAccesoDatos la lanza AccesoJpa dentro de buscarPorCodigo "
                                    "cuando falla la base de datos."):
            s.m(cargar, cargar, "cargarDatosInicialesDeEmpresa")
            with s.frag("loop", "[codigo : PARAMETROS_NUMERICOS]",
                        "MAX_INTENTOS_SESION, MAX_ENVIOS_CODIGO, MAX_INTENTOS_CODIGO, VIGENCIA_TOKEN_MINUTOS."):
                s.m(cargar, lector, "entero", "parametros, codigo", "int")
                s.m(lector, parametros, "buscarPorCodigo", "codigo", "Optional<ParametroSistema>")
                s.r(parametros, lector, "Optional<ParametroSistema>")
                with s.frag("alt", "[Optional vacío]"):
                    s.c(lector, catalogo, "CatalogoIncompleto", '"Falta el parámetro " + codigo + "."')
                    s.throw(lector, cargar, "CatalogoIncompleto")
                    s.operando("[else]")
                    como_entero(s, lector, parametro, catalogo, cargar)
                s.r(lector, cargar, "entero: int")
                with s.frag("opt", "[LectorParametros.entero(parametros, codigo) <= 0]"):
                    s.c(cargar, catalogo, "CatalogoIncompleto",
                        '"El parámetro " + codigo + " debe ser un número mayor que cero."', otra_rama=True)
                    s.throw(cargar, cargar, "CatalogoIncompleto")
            s.m(cargar, lector, "texto", "parametros, ParametroSistema.ROL_CLIENTE", "String")
            s.m(lector, parametros, "buscarPorCodigo", "codigo", "Optional<ParametroSistema>")
            s.r(parametros, lector, "Optional<ParametroSistema>")
            with s.frag("alt", "[Optional vacío]"):
                s.c(lector, catalogo, "CatalogoIncompleto", '"Falta el parámetro " + codigo + "."', otra_rama=True)
                s.throw(lector, cargar, "CatalogoIncompleto")
                s.operando("[else]")
                s.m(lector, parametro, "valor", "", "String")
                s.r(parametro, lector, "String")
            s.r(lector, cargar, "rolCliente: String")
            s.m(cargar, roles, "buscarPorCodigo", "rolCliente", "Optional<Rol>")
            s.r(roles, cargar, "Optional<Rol>")
            with s.frag("opt", "[roles.buscarPorCodigo(rolCliente).isEmpty()]"):
                s.c(cargar, catalogo, "CatalogoIncompleto",
                    '"El rol " + rolCliente + " del parámetro " + ParametroSistema.ROL_CLIENTE + " no existe."',
                    otra_rama=True)
                s.throw(cargar, cargar, "CatalogoIncompleto")
            s.c(cargar, resultado, "ResultadoCargaInterfaz.cargada")
            s.operando("[catch (CatalogoIncompleto e)]  FE-1")
            s.m(cargar, catalogo, "getMessage", "", "String")
            s.c(cargar, resultado, "ResultadoCargaInterfaz.fallo",
                "CodigoCargaInterfaz.DATOS_INICIALES_INCOMPLETOS, e.getMessage()", otra_rama=True)
            s.operando("[catch (ErrorAccesoDatos e)]  FE-2")
            s.c(cargar, resultado, "ResultadoCargaInterfaz.fallo", "CodigoCargaInterfaz.ERROR_CONEXION_BD, "
                                                                   "e.getMessage()", otra_rama=True)
        s.r(cargar, controlador, "r: ResultadoCargaInterfaz")
        s.m(controlador, resultado, "codigo", "", "CodigoCargaInterfaz")
        with s.frag("alt", "[r.codigo() == CodigoCargaInterfaz.ERROR_CONEXION_BD]"):
            s.m(controlador, resultado, "mensaje", "", "String")
            s.c(controlador, error_bd, "ExcepcionBaseDatos", "r.mensaje()")
            s.throw(controlador, ventana, "ExcepcionBaseDatos")
            s.operando("[r.codigo() == CodigoCargaInterfaz.DATOS_INICIALES_INCOMPLETOS]")
            s.m(controlador, resultado, "mensaje", "", "String")
            s.c(controlador, error_negocio, "ExcepcionNegocio", "r.mensaje()")
            s.throw(controlador, ventana, "ExcepcionNegocio")
        s.r(ventana, app, "true")
        s.operando("[catch (ExcepcionBaseDatos e)]  FE-2")
        s.m(ventana, error_bd, "getMessage", "", "String")
        s.m(ventana, mensajes, "errorBaseDatos", "this, e.getMessage()")
        s.r(ventana, app, "false")
        s.operando("[catch (ExcepcionNegocio e)]  FE-1")
        s.m(ventana, error_negocio, "getMessage", "", "String")
        s.m(ventana, mensajes, "error", 'this, "Datos iniciales incompletos", e.getMessage()')
        s.r(ventana, app, "false")
        s.operando("[catch (RuntimeException e)]")
        s.m(ventana, mensajes, "error", 'this, "Error al cargar la interfaz", String.valueOf(e.getMessage())')
        s.r(ventana, app, "false")
    with s.frag("alt", "[!ventana.cargarInterfaz()]",
                "DA-ACC-001: «¿Datos iniciales completos?» No → cerrar la aplicación; Sí → «Mostrar opciones de "
                "acceso»."):
        s.m(app, sistema, "exit", "1")
        s.operando("[else]")
        s.m(app, ventana, "setVisible", "true")
    return L


def como_entero(s, lector, parametro, catalogo, quien):
    """ParametroSistema.comoEntero(): try { Integer.parseInt(valor.trim()) } catch (NumberFormatException e)."""
    entero = s.nueva("", "Integer", "java.lang.Integer (métodos estáticos).")
    s.m(lector, parametro, "comoEntero", "", "int")
    with s.frag("try", "[try]", "ParametroSistema.comoEntero(): try / catch (NumberFormatException e)."):
        s.m(parametro, entero, "parseInt", "valor.trim()", "int")
        s.r(entero, parametro, "int")
        s.operando("[catch (NumberFormatException e)]")
        s.c(parametro, catalogo, "CatalogoIncompleto",
            '"El parámetro " + codigo() + " no es numérico: " + valor + "."', otra_rama=True)
        s.throw(parametro, quien, "CatalogoIncompleto")
    s.r(parametro, lector, "int")


# ------------------------------------------------------------------------------------------------ componerServicios
def diagrama_componer(s, app_principal):
    """App.componerServicios(fabrica), en el orden del código. Solo los objetos que reciben mensajes en los DS."""
    app = s.existente(app_principal)
    L = {}

    def nueva(clave, nombre, clase, nota, reutilizar=False):
        L[clave] = s.nueva(nombre, clase, nota, reutilizar=reutilizar)
        return L[clave]

    catalogos_jpa = nueva("catalogosJpa", "catalogosJpa", "RepositoriosCatalogoJpa",
                          "RepositoriosCatalogoJpa catalogosJpa = new RepositoriosCatalogoJpa(fabrica).")
    lambdas = {}
    for metodo, interfaz in (("tiposIdentificacion", "IRepositorioTiposIdentificacion"),
                             ("franquicias", "IRepositorioFranquicias"), ("planes", "IRepositorioPlanesHosting"),
                             ("periodos", "IRepositorioPeriodosPago")):
        lambdas[metodo] = nueva(f"repo_{metodo}", "", interfaz,
                                f"Objeto lambda que devuelve catalogosJpa.{metodo}() (RepositoriosCatalogoJpa); no "
                                "tiene clase propia, por eso no tiene «create»: llega como valor de retorno.")
    catalogos = nueva("catalogos", "catalogos", "CatalogosPerfil", "CatalogosPerfil catalogos (record con los "
                      "Repository de los catálogos).")
    personas_jpa = nueva("personasJpa", "personasJpa", "RepositorioPersonasJpa",
                         "IRepositorioPersonas personasJpa = new RepositorioPersonasJpa(fabrica).")
    usuarios_jpa = nueva("usuariosJpa", "usuariosJpa", "RepositorioUsuariosJpa",
                         "IRepositorioUsuarios usuariosJpa = new RepositorioUsuariosJpa(fabrica).")
    personas = nueva("personas", "personas", "PersonasConEspejoGui",
                     "IRepositorioPersonas personas = new PersonasConEspejoGui(personasJpa, gui.personas()).")
    usuarios = nueva("usuarios", "usuarios", "UsuariosEnTransicion",
                     "UsuariosEnTransicion usuarios = new UsuariosEnTransicion(usuariosJpa, gui.usuarios(), almacen).")
    parametros = nueva("parametros", "parametros", "RepositorioParametrosJpa",
                       "IRepositorioParametros parametros = new RepositorioParametrosJpa(fabrica).")
    reloj = nueva("reloj", "reloj", "RelojDelSistema", "RelojDelSistema reloj = new RelojDelSistema().")
    franquicia = nueva("franquicia", "franquicia", "PasarelaPagoSimulada",
                       "PasarelaPagoSimulada franquicia = new PasarelaPagoSimulada().")
    verificar_tarjeta = nueva("verificarTarjeta", "verificarTarjeta", "VerificarTarjeta",
                              "VerificarTarjeta verificarTarjeta = new VerificarTarjeta(franquicia, reloj).")
    validar_gui = nueva("validarEnLaGui", "validarEnLaGui", "ValidarDatos",
                        "ValidarDatos validarEnLaGui = new ValidarDatos(gui.catalogos(), gui.personas(), gui.usuarios(), "
                        "verificarTarjeta): ACC-005 desde las pantallas aún simuladas y desde la pantalla de CLI-002 "
                        "(valida contra la memoria de la GUI).")
    ensamblador_gui = nueva("ensambladorGui", "ensamblador", "EnsambladorPersona",
                            "Campo ensamblador de ValidarDatos (validarEnLaGui): otro objeto, distinto del de "
                            "validarRegistro.")
    validar = nueva("validarRegistro", "validarRegistro", "ValidarDatos",
                    "ValidarDatos validarRegistro = new ValidarDatos(catalogos, personas, usuarios, verificarTarjeta): "
                    "ACC-005 incluido por ACC-004 (valida contra PostgreSQL).")
    ensamblador = nueva("ensamblador", "ensamblador", "EnsambladorPersona",
                        "Campo ensamblador de ValidarDatos (validarRegistro).")
    iniciar = nueva("iniciarSesion", "iniciarSesion", "IniciarSesion",
                    "IniciarSesion iniciarSesion = new IniciarSesion(usuarios, personas, parametros, reloj).")
    correo = nueva("correo", "correo", "BandejaCorreoSimulada",
                   "BandejaCorreoSimulada correo = new BandejaCorreoSimulada().")
    generador_codigo = nueva("generadorCodigo", "", "GeneradorCodigoAleatorio",
                             "new GeneradorCodigoAleatorio(), argumento de EnviarCodigoVerificacion (campo generador).")
    enviar = nueva("enviarCodigo", "enviarCodigo", "EnviarCodigoVerificacion",
                   "EnviarCodigoVerificacion enviarCodigo = new EnviarCodigoVerificacion(parametros, reloj, "
                   "new GeneradorCodigoAleatorio(), correo).")
    verificar = nueva("verificarCodigo", "verificarCodigo", "VerificarCodigo",
                      "VerificarCodigo verificarCodigo = new VerificarCodigo(parametros, reloj).")
    bandeja = nueva("bandeja", "bandeja", "PuertoBandejaCorreo",
                    "PuertoBandejaCorreo bandeja = destinatario -> correo.ultimoPara(destinatario).map(…): lambda de "
                    "App.componerServicios; no tiene clase propia, por eso no tiene «create».")
    verificaciones = nueva("verificaciones", "verificaciones", "VerificacionesRecientes",
                           "VerificacionesRecientes verificaciones = new VerificacionesRecientes().")
    roles_cliente = nueva("rolesCliente", "", "RepositorioRolesJpa",
                          "new RepositorioRolesJpa(fabrica), argumento roles de CrearPerfilCliente.")
    generador_sal = nueva("generadorSal", "", "GeneradorSalAleatoria",
                          "new GeneradorSalAleatoria(), argumento generadorSal de CrearPerfilCliente.")
    crear = nueva("crearPerfil", "crearPerfil", "CrearPerfilCliente",
                  "CrearPerfilCliente crearPerfil = new CrearPerfilCliente(validarRegistro, catalogos, personas, "
                  "new RepositorioRolesJpa(fabrica), parametros, new GeneradorSalAleatoria()).")
    ensamblador_crear = nueva("ensambladorCrear", "ensamblador", "EnsambladorPersona",
                              "Campo ensamblador de CrearPerfilCliente (crearPerfil): otro objeto, distinto del de "
                              "ValidarDatos.")
    validar_cliente = nueva("validarRegistroCliente", "validarRegistroCliente", "ValidarRegistroCliente",
                            "ValidarRegistroCliente validarRegistroCliente = new ValidarRegistroCliente(validarRegistro).")
    generador_enlace = nueva("generadorEnlace", "", "GeneradorEnlaceAleatorio",
                             "new GeneradorEnlaceAleatorio(), argumento de SolicitarRecuperacion (campo generador).")
    solicitar_rec = nueva("solicitarRecuperacion", "solicitarRecuperacion", "SolicitarRecuperacion",
                          "SolicitarRecuperacion solicitarRecuperacion = new SolicitarRecuperacion(usuarios, personas, "
                          "parametros, reloj, new GeneradorEnlaceAleatorio(), correo): ACC-003.")
    generador_sal_mod = nueva("generadorSalModificar", "", "GeneradorSalAleatoria",
                              "new GeneradorSalAleatoria(), argumento de ModificarPerfilCliente (campo generadorSal).")
    modificar_perfil = nueva("modificarPerfil", "modificarPerfil", "ModificarPerfilCliente",
                             "ModificarPerfilCliente modificarPerfil = new ModificarPerfilCliente(usuariosJpa, "
                             "personasJpa, catalogos, validarRegistro, new GeneradorSalAleatoria()): CLI-002.")
    generador_sal_rest = nueva("generadorSalRestablecer", "", "GeneradorSalAleatoria",
                               "new GeneradorSalAleatoria(), argumento de RestablecerCredencial (campo generadorSal): "
                               "otro objeto, distinto del de CrearPerfilCliente.")
    restablecer = nueva("restablecerCredencial", "restablecerCredencial", "RestablecerCredencial",
                        "RestablecerCredencial restablecerCredencial = new RestablecerCredencial(usuarios, reloj, "
                        "new GeneradorSalAleatoria()): ACC-003.")
    simulados = nueva("simulados", "simulados", "ServiciosSimulados",
                      "new ServiciosSimulados(), primer argumento de ServiciosConCasosDeUso.")
    validar_ctrl = nueva("validarDatosControlador", "", "ValidarDatosControlador",
                         "new ValidarDatosControlador(validarEnLaGui), argumento validarDatos de ServiciosConCasosDeUso.")
    espejo = nueva("espejoGui", "", "ServicioPerfiles",
                   "new ServicioPerfiles() de la lambda validarEnPantalla -> new ModificarPerfilClienteControlador(…) "
                   "(campo espejoGui).")
    modificar_ctrl = nueva("modificarPerfilControlador", "", "ModificarPerfilClienteControlador",
                           "Lo ejemplifica la lambda validarEnPantalla -> new ModificarPerfilClienteControlador("
                           "modificarPerfil, validarEnPantalla, new ServicioPerfiles()) cuando el constructor de "
                           "ServiciosConCasosDeUso la aplica (campo modificarPerfil).")
    sesion_gui = nueva("sesionGui", "", "SesionSimulada", "new SesionSimulada(), argumento de IniciarSesionControlador "
                       "(campo sesionGui).")
    iniciar_ctrl = nueva("iniciarSesionControlador", "", "IniciarSesionControlador",
                         "new IniciarSesionControlador(iniciarSesion, new SesionSimulada()), argumento de "
                         "ServiciosConCasosDeUso; IniciarSesionPanel lo guarda en su campo servicio.")
    roles = nueva("roles", "roles", "RepositorioRolesJpa", "new RepositorioRolesJpa(fabrica), argumento de CargarInterfaz.")
    cargar = nueva("cargarInterfaz", "cargarInterfaz", "CargarInterfaz", "Interactor de CU-ACC-001.")
    controlador = nueva("cargarInterfazControlador", "cargarInterfazControlador", "CargarInterfazControlador",
                        "Implementa PuertoCargarInterfaz; ServiciosConCasosDeUso lo guarda en su campo cargarInterfaz.")
    servicios = nueva("servicios", "servicios", "ServiciosConCasosDeUso",
                      "ServiciosPresentacion servicios: lo devuelve App.componerServicios().")
    s.nota("Se omiten los objetos que ningún DS usa todavía (DatosInicialesDesdeGui, CopiaInicialEnLaGui, los "
           "Repository de la GUI, los casos de uso de CLI, EMP, DIST, CONS, DOM, PAG y TCK…) y los que solo usan "
           "UsuariosEnTransicion y PersonasConEspejoGui por dentro (usuariosJpa, personasJpa, gui, almacen).")
    s.c(app, catalogos_jpa, "RepositoriosCatalogoJpa", "fabrica")
    for metodo, interfaz in (("tiposIdentificacion", "IRepositorioTiposIdentificacion"),
                             ("franquicias", "IRepositorioFranquicias"), ("planes", "IRepositorioPlanesHosting"),
                             ("periodos", "IRepositorioPeriodosPago")):
        s.m(app, catalogos_jpa, metodo, "", interfaz)
        s.r(catalogos_jpa, app, f"{metodo}: {interfaz}")
    s.c(app, catalogos, "CatalogosPerfil", "catalogosJpa.tiposIdentificacion(), catalogosJpa.franquicias(), …, "
                                           "catalogosJpa.periodos()")
    s.c(app, personas_jpa, "RepositorioPersonasJpa", "fabrica")
    s.c(app, usuarios_jpa, "RepositorioUsuariosJpa", "fabrica")
    s.c(app, personas, "PersonasConEspejoGui", "personasJpa, gui.personas()")
    s.c(app, usuarios, "UsuariosEnTransicion", "usuariosJpa, gui.usuarios(), almacen")
    s.c(app, parametros, "RepositorioParametrosJpa", "fabrica")
    s.c(app, reloj, "RelojDelSistema")
    s.c(app, franquicia, "PasarelaPagoSimulada")
    s.c(app, verificar_tarjeta, "VerificarTarjeta", "franquicia, reloj")
    s.c(app, validar_gui, "ValidarDatos", "gui.catalogos(), gui.personas(), gui.usuarios(), verificarTarjeta")
    s.c(validar_gui, ensamblador_gui, "EnsambladorPersona", "Objects.requireNonNull(catalogos, \"catalogos\"), personas")
    s.c(app, validar, "ValidarDatos", "catalogos, personas, usuarios, verificarTarjeta")
    s.c(validar, ensamblador, "EnsambladorPersona", "Objects.requireNonNull(catalogos, \"catalogos\"), personas")
    s.c(app, iniciar, "IniciarSesion", "usuarios, personas, parametros, reloj")
    s.c(app, correo, "BandejaCorreoSimulada")
    s.c(app, generador_codigo, "GeneradorCodigoAleatorio")
    s.c(app, enviar, "EnviarCodigoVerificacion", "parametros, reloj, new GeneradorCodigoAleatorio(), correo")
    s.c(app, verificar, "VerificarCodigo", "parametros, reloj")
    s.c(app, verificaciones, "VerificacionesRecientes")
    s.c(app, roles_cliente, "RepositorioRolesJpa", "fabrica")
    s.c(app, generador_sal, "GeneradorSalAleatoria")
    s.c(app, crear, "CrearPerfilCliente", "validarRegistro, catalogos, personas, new RepositorioRolesJpa(fabrica), "
                                          "parametros, new GeneradorSalAleatoria()")
    s.c(crear, ensamblador_crear, "EnsambladorPersona", "Objects.requireNonNull(catalogos, \"catalogos\"), personas")
    s.c(app, validar_cliente, "ValidarRegistroCliente", "validarRegistro")
    s.c(app, generador_enlace, "GeneradorEnlaceAleatorio")
    s.c(app, solicitar_rec, "SolicitarRecuperacion", "usuarios, personas, parametros, reloj, "
                                                     "new GeneradorEnlaceAleatorio(), correo")
    s.c(app, generador_sal_mod, "GeneradorSalAleatoria")
    s.c(app, modificar_perfil, "ModificarPerfilCliente", "usuariosJpa, personasJpa, catalogos, validarRegistro, "
                                                         "new GeneradorSalAleatoria()")
    s.c(app, generador_sal_rest, "GeneradorSalAleatoria")
    s.c(app, restablecer, "RestablecerCredencial", "usuarios, reloj, new GeneradorSalAleatoria()")
    s.c(app, simulados, "ServiciosSimulados")
    s.c(app, validar_ctrl, "ValidarDatosControlador", "validarEnLaGui")
    s.c(app, sesion_gui, "SesionSimulada")
    s.c(app, iniciar_ctrl, "IniciarSesionControlador", "iniciarSesion, new SesionSimulada()")
    s.c(app, roles, "RepositorioRolesJpa", "fabrica")
    s.c(app, cargar, "CargarInterfaz", "parametros, new RepositorioRolesJpa(fabrica)")
    s.c(app, controlador, "CargarInterfazControlador", "new CargarInterfaz(parametros, new RepositorioRolesJpa(fabrica))")
    s.c(app, servicios, "ServiciosConCasosDeUso",
        "new ServiciosSimulados(), new ValidarDatosControlador(validarEnLaGui), new IniciarSesionControlador(…), "
        "destino -> { … }, () -> new CrearPerfilControlador(…), …, new CargarInterfazControlador(…), …, soporte")
    s.nota("El constructor de ServiciosConCasosDeUso aplica la lambda modificarPerfil a su validarDatos "
           "(modificarPerfil.apply(validarDatos)): la lambda de App ejemplifica ServicioPerfiles y "
           "ModificarPerfilClienteControlador.")
    s.c(servicios, espejo, "ServicioPerfiles")
    s.c(servicios, modificar_ctrl, "ModificarPerfilClienteControlador", "modificarPerfil, validarEnPantalla, "
                                                                        "new ServicioPerfiles()")
    return L


# ------------------------------------------------------------------------------------------------ PanelAcceso
def diagrama_panel_acceso(s, L):
    panel_acceso = s.existente(L["panelAcceso"])
    contenido = s.nueva("contenido", "JPanel", "Campo contenido de PanelAcceso (CardLayout tarjetas).")
    login = s.nueva("login", "IniciarSesionPanel", "Campo login de PanelAcceso.")
    registro = s.nueva("registro", "CrearPerfilPanel", "Campo registro de PanelAcceso.")
    recuperar = s.nueva("recuperar", "RecuperarContrasenaPanel", "Campo recuperar de PanelAcceso.")
    inicio = s.nueva("", "InicioAccesoPanel", "new InicioAccesoPanel(this): pantalla de opciones de acceso "
                     "(sin variable en el código).")
    P = dict(login=login, registro=registro, recuperar=recuperar, inicioAcceso=inicio, contenido=contenido)
    s.nota("Se omite add(new PanelMarca(), BorderLayout.WEST): PanelMarca es decorativo (solo JLabel).")
    s.c(panel_acceso, contenido, "JPanel", "tarjetas")
    s.c(panel_acceso, login, "IniciarSesionPanel", "this")
    diagrama_login(s, L, P)
    s.c(panel_acceso, registro, "CrearPerfilPanel", "this")
    diagrama_registro(s, L, P)
    s.c(panel_acceso, recuperar, "RecuperarContrasenaPanel", "this")
    diagrama_recuperar(s, L, P)
    s.c(panel_acceso, inicio, "InicioAccesoPanel", "this")
    diagrama_inicio(s, P)
    s.m(panel_acceso, contenido, "add", "new InicioAccesoPanel(this), INICIO")
    s.m(panel_acceso, contenido, "add", "login, LOGIN")
    s.m(panel_acceso, contenido, "add", "registro, REGISTRO")
    s.m(panel_acceso, contenido, "add", "recuperar, RECUPERAR")
    s.m(panel_acceso, panel_acceso, "add", "contenido, BorderLayout.CENTER")
    return P


# ------------------------------------------------------------------------------------------------ comunes
def marco_acceso(s, panel, args, tarjeta):
    """Constructor de MarcoAcceso (superclase): la tarjeta centrada. La cabecera solo tiene JLabel."""
    s.m(panel, panel, "MarcoAcceso", args)
    s.c(panel, tarjeta, "PanelTarjeta", "new BorderLayout(0, 18)")
    s.m(panel, panel, "add", "tarjeta")


def pedir_servicios(s, panel, panel_acceso, ventana):
    s.m(panel, panel_acceso, "servicios", "", "ServiciosPresentacion")
    s.m(panel_acceso, ventana, "servicios", "", "ServiciosPresentacion")
    s.r(ventana, panel_acceso, "servicios: ServiciosPresentacion")
    s.r(panel_acceso, panel, "servicios: ServiciosPresentacion")


def campo_formulario(s, quien, f, panel_f, metodo, args, componente):
    """f.obligatorio / f.campo / f.campoAncho: FormularioBuilder agrega el widget a su JPanel."""
    s.m(quien, f, metodo, args, "FormularioBuilder")
    if metodo != "campo":
        s.m(f, f, "campo", f"etiqueta, componente, {'1' if metodo == 'obligatorio' else 'columnas'}, "
                           f"{'true' if metodo == 'obligatorio' else 'requerido'}", "FormularioBuilder")
    s.m(f, panel_f, "add", "componente, c")


def nuevo_formulario(s, quien, f, panel_f, columnas):
    s.c(quien, f, "FormularioBuilder", columnas)
    s.c(f, panel_f, "JPanel", "new GridBagLayout()")


def fila_botones(s, quien, componentes, fila, botones, args):
    s.m(quien, componentes, "filaBotones", args, "JPanel")
    s.c(componentes, fila, "JPanel", "new FlowLayout(alineacion, 10, 0)")
    with s.frag("loop", "[b : botones]"):
        for b in botones:
            s.m(componentes, fila, "add", "b")
    s.r(componentes, quien, "p: JPanel")


# ------------------------------------------------------------------------------------------------ InicioAccesoPanel
def diagrama_inicio(s, P):
    inicio = s.existente(P["inicioAcceso"])
    tarjeta = s.nueva("tarjeta", "PanelTarjeta", "Campo tarjeta de MarcoAcceso (clase anónima de PanelTarjeta).")
    cuerpo = s.nueva("cuerpo", "JPanel", "Variable local del constructor.")
    ingresar = s.nueva("ingresar", "Boton", "Botón «Iniciar sesión» de InicioAccesoPanel (variable local).")
    crear = s.nueva("crear", "Boton", "Botón «Crear perfil de cliente» de InicioAccesoPanel (variable local).")
    recuperar = s.nueva("recuperar", "Boton", "Botón «¿Olvidó su contraseña? Recuperarla» de InicioAccesoPanel "
                        "(variable local).")
    s.nota("Se omite tarjetaDemo(): PanelTarjeta con solo JLabel (cuentas de demostración).")
    marco_acceso(s, inicio, '"ACC-001 · BIENVENIDO", "Acceso a ChibchaWeb", "Ingrese con su cuenta, cree un perfil '
                            'de cliente nuevo o recupere su contraseña.", 460', tarjeta)
    s.c(inicio, cuerpo, "JPanel")
    s.c(inicio, ingresar, "Boton", '"Iniciar sesión", Boton.Variante.PRIMARIO, e -> acceso.mostrar(PanelAcceso.LOGIN)')
    s.c(inicio, crear, "Boton", '"Crear perfil de cliente", Boton.Variante.SECUNDARIO, '
                                'e -> acceso.mostrar(PanelAcceso.REGISTRO)')
    s.c(inicio, recuperar, "Boton", '"¿Olvidó su contraseña? Recuperarla", Boton.Variante.FANTASMA, '
                                    'e -> acceso.mostrar(PanelAcceso.RECUPERAR)')
    with s.frag("loop", "[b : new Boton[]{ingresar, crear, recuperar}]"):
        s.m(inicio, cuerpo, "add", "ingresar")
        s.m(inicio, cuerpo, "add", "crear")
        s.m(inicio, cuerpo, "add", "recuperar")
    s.m(inicio, inicio, "setCuerpo", "cuerpo")
    s.m(inicio, tarjeta, "add", "cuerpo, BorderLayout.CENTER")
    P.update(inicio_ingresar=ingresar, inicio_crear=crear, inicio_recuperar=recuperar)


# ------------------------------------------------------------------------------------------------ IniciarSesionPanel
def diagrama_login(s, L, P):
    login = s.existente(P["login"])
    tarjeta = s.nueva("tarjeta", "PanelTarjeta", "Campo tarjeta de MarcoAcceso (clase anónima de PanelTarjeta).")
    usuario = s.nueva("usuario", "CampoTexto", "Campo usuario de IniciarSesionPanel.")
    clave = s.nueva("clave", "CampoClave", "Campo clave de IniciarSesionPanel.")
    mostrar = s.nueva("mostrar", "JCheckBox", "Campo mostrar de IniciarSesionPanel.")
    panel_acceso = s.existente(L["panelAcceso"])
    ventana = s.existente(L["ventana"])
    servicios = s.existente(L["servicios"])
    f = s.nueva("f", "FormularioBuilder", "Variable local del constructor de IniciarSesionPanel.")
    panel_f = s.nueva("panel", "JPanel", "Campo panel de FormularioBuilder (GridBagLayout).")
    ingresar = s.nueva("ingresar", "Boton", "Botón «Ingresar» de IniciarSesionPanel (variable local).")
    cancelar = s.nueva("cancelar", "Boton", "Botón «Cancelar» de IniciarSesionPanel (variable local).")
    olvido = s.nueva("olvido", "Boton", "Botón «¿Olvidó su contraseña?» de IniciarSesionPanel (variable local).")
    pie = s.nueva("pie", "JPanel", "Variable local del constructor.")
    componentes = s.nueva("", "Componentes", "Clase con métodos estáticos.")
    fila = s.nueva("p", "JPanel", "Fila de botones que devuelve Componentes.filaBotones (cancelar, ingresar).")
    marco_acceso(s, login, '"ACC-002 · INICIAR SESIÓN", "Ingrese a su cuenta", "Use su usuario (o correo) y '
                           'contraseña. Tras 5 intentos fallidos la cuenta se bloquea.", 440', tarjeta)
    s.c(login, usuario, "CampoTexto", '"Usuario o correo electrónico"')
    s.c(login, clave, "CampoClave", '"Contraseña"')
    s.c(login, mostrar, "JCheckBox", '"Mostrar contraseña"')
    pedir_servicios(s, login, panel_acceso, ventana)
    s.m(login, servicios, "iniciarSesion", "", "PuertoIniciarSesion")
    s.r(servicios, login, "servicio: PuertoIniciarSesion")
    s.m(login, mostrar, "addActionListener", "e -> clave.mostrar(mostrar.isSelected())")
    nuevo_formulario(s, login, f, panel_f, "1")
    campo_formulario(s, login, f, panel_f, "obligatorio", '"Usuario", usuario', usuario)
    campo_formulario(s, login, f, panel_f, "obligatorio", '"Contraseña", clave', clave)
    s.m(login, f, "componente", "mostrar", "FormularioBuilder")
    s.m(f, panel_f, "add", "componente, c")
    s.m(login, f, "construir", "", "JPanel")
    s.r(f, login, "panel: JPanel")
    s.m(login, login, "setCuerpo", "f.construir()")
    s.m(login, tarjeta, "add", "cuerpo, BorderLayout.CENTER")
    s.c(login, ingresar, "Boton", '"Ingresar", Boton.Variante.PRIMARIO, e -> ingresar()')
    s.c(login, cancelar, "Boton", '"Cancelar", Boton.Variante.SECUNDARIO, e -> acceso.mostrar(PanelAcceso.INICIO)')
    s.c(login, olvido, "Boton", '"¿Olvidó su contraseña?", Boton.Variante.FANTASMA, '
                                'e -> acceso.mostrar(PanelAcceso.RECUPERAR)')
    s.c(login, pie, "JPanel", "new BorderLayout()")
    s.m(login, pie, "add", "olvido, BorderLayout.WEST")
    fila_botones(s, login, componentes, fila, [cancelar, ingresar], "FlowLayout.RIGHT, cancelar, ingresar")
    s.m(login, pie, "add", "Componentes.filaBotones(FlowLayout.RIGHT, cancelar, ingresar), BorderLayout.EAST")
    s.m(login, login, "setPie", "pie")
    s.m(login, tarjeta, "add", "pie, BorderLayout.SOUTH")
    s.m(login, clave, "addActionListener", "e -> ingresar()")
    s.m(login, usuario, "addActionListener", "e -> clave.requestFocusInWindow()")
    P.update(login_usuario=usuario, login_clave=clave, login_mostrar=mostrar, login_ingresar=ingresar,
             login_cancelar=cancelar, login_olvido=olvido)


# ------------------------------------------------------------------------------------------------ CrearPerfilPanel
def diagrama_registro(s, L, P):
    registro = s.existente(P["registro"])
    panel_acceso = s.existente(L["panelAcceso"])
    ventana = s.existente(L["ventana"])
    servicios = s.existente(L["servicios"])
    simulados = s.existente(L["simulados"])
    ctrl = s.nueva("servicio", "CrearPerfilControlador",
                   "Campo servicio (PuertoCrearPerfil) de CrearPerfilPanel; lo ejemplifica el Supplier crearPerfil "
                   "de App.componerServicios al llamar ServiciosConCasosDeUso.crearPerfil().")
    catalogos = s.nueva("catalogos", "AlmacenSimulado", "PuertoCatalogos que recibe FormularioPerfil "
                        "(ServiciosSimulados.catalogos() devuelve new AlmacenSimulado()).")
    formulario = s.nueva("formulario", "FormularioPerfil", "Campo formulario de CrearPerfilPanel.")
    W, componentes, f, panel_f, venc = declarar_formulario(s)
    encabezado = s.nueva("", "EncabezadoVista", "new EncabezadoVista(...) en CrearPerfilPanel (sin variable).")
    textos = s.nueva("textos", "JPanel", "Variable local del constructor de EncabezadoVista.")
    volver = s.nueva("volver", "Boton", "Botón «←  Volver» de EncabezadoVista (variable local).")
    tarjeta = s.nueva("tarjeta", "PanelTarjeta", "Variable local del constructor de CrearPerfilPanel.")
    desplazable = s.nueva("", "PanelDesplazable", "new PanelDesplazable(contenido) en Componentes.desplazable.")
    desplazamiento = s.nueva("desplazamiento", "JScrollPane", "Campo desplazamiento de CrearPerfilPanel "
                             "(variable s en Componentes.desplazable).")
    confirmar = s.nueva("confirmar", "Boton", "Botón «Confirmar» de CrearPerfilPanel (variable local).")
    cancelar = s.nueva("cancelar", "Boton", "Botón «Cancelar» de CrearPerfilPanel (variable local).")
    fila = s.nueva("p", "JPanel", "Fila de botones que devuelve Componentes.filaBotones (cancelar, confirmar).")
    s.nota("FormularioPerfil se ejemplifica en modo REGISTRO_CLIENTE: claveOpcional = false, temporal = false. "
           "Los fragmentos con modo.esEmpleado(), modo.esDistribuidor() o [temporal] no se ejecutan aquí "
           "(se ven en EMP-002 y DIST-002). Se omiten JLabel, setFont/setOpaque/setBorder y estilizarCombo.")

    pedir_servicios(s, registro, panel_acceso, ventana)
    s.m(registro, servicios, "crearPerfil", "", "PuertoCrearPerfil")
    s.c(servicios, ctrl, "CrearPerfilControlador", "validarRegistroCliente, crearPerfil, verificaciones, nombre -> …")
    s.r(servicios, registro, "servicio: PuertoCrearPerfil")
    pedir_servicios(s, registro, panel_acceso, ventana)
    s.m(registro, servicios, "catalogos", "", "PuertoCatalogos")
    s.m(servicios, simulados, "catalogos", "", "PuertoCatalogos")
    s.c(simulados, catalogos, "AlmacenSimulado")
    s.r(simulados, servicios, "PuertoCatalogos")
    s.r(servicios, registro, "catalogos: PuertoCatalogos")
    s.c(registro, formulario, "FormularioPerfil", "FormularioPerfil.Modo.REGISTRO_CLIENTE, acceso.servicios().catalogos()")
    construir_formulario(s, formulario, catalogos, W, componentes, f, panel_f, venc)
    # Encabezado, tarjeta con desplazamiento y botones
    s.c(registro, encabezado, "EncabezadoVista", '"Crear perfil de cliente", "ACC-004 · Complete sus datos '
                                                 'personales, el paquete de hosting y la tarjeta de crédito.", '
                                                 'e -> cancelar()')
    s.c(encabezado, textos, "JPanel")
    with s.frag("opt", "[alVolver != null]"):
        s.c(encabezado, volver, "Boton", '"←  Volver", Boton.Variante.FANTASMA, alVolver')
        s.m(encabezado, textos, "add", "volver")
    s.m(encabezado, encabezado, "add", "textos, BorderLayout.CENTER")
    s.m(registro, registro, "add", "new EncabezadoVista(…), BorderLayout.NORTH")
    s.c(registro, tarjeta, "PanelTarjeta", "new BorderLayout()")
    s.m(registro, tarjeta, "add", "formulario, BorderLayout.CENTER")
    s.m(registro, componentes, "desplazable", "tarjeta", "JScrollPane")
    s.c(componentes, desplazable, "PanelDesplazable", "contenido")
    s.m(desplazable, desplazable, "add", "contenido, BorderLayout.NORTH")
    s.c(componentes, desplazamiento, "JScrollPane", "new PanelDesplazable(contenido)")
    s.r(componentes, registro, "desplazamiento: JScrollPane")
    s.m(registro, registro, "add", "desplazamiento, BorderLayout.CENTER")
    s.c(registro, confirmar, "Boton", '"Confirmar", Boton.Variante.PRIMARIO, e -> confirmar()')
    s.c(registro, cancelar, "Boton", '"Cancelar", Boton.Variante.SECUNDARIO, e -> cancelar()')
    fila_botones(s, registro, componentes, fila, [cancelar, confirmar], "FlowLayout.RIGHT, cancelar, confirmar")
    s.m(registro, registro, "add", "Componentes.filaBotones(FlowLayout.RIGHT, cancelar, confirmar), BorderLayout.SOUTH")
    P.update({f"registro_{k}": v for k, v in W.items()})
    P.update(registro_confirmar=confirmar, registro_cancelar=cancelar, registro_volver=volver,
             registro_formulario=formulario, registro_servicio=ctrl)


# ------------------------------------------------------------------------------------------------ FormularioPerfil
def declarar_formulario(s):
    """Líneas de vida de FormularioPerfil (sus campos), en el orden de los campos del código."""
    W = {}
    for nombre in ("identificacion", "nombre", "telefono", "correo", "direccion", "ciudad", "departamento", "pais",
                   "codigoPostal", "usuario", "codigoEmpleado", "codigoDistribuidor"):
        W[nombre] = s.nueva(nombre, "CampoTexto", f"Campo {nombre} de FormularioPerfil.")
    W["actualizarTarjeta"] = s.nueva("actualizarTarjeta", "JCheckBox", "Campo actualizarTarjeta de FormularioPerfil.")
    for nombre in ("numeroTarjeta", "titular"):
        W[nombre] = s.nueva(nombre, "CampoTexto", f"Campo {nombre} de FormularioPerfil.")
    W["cvv"] = s.nueva("cvv", "CampoClave", "Campo cvv de FormularioPerfil.")
    componentes = s.nueva("", "Componentes", "Clase con métodos estáticos.")
    for nombre in ("tipoId", "area", "nivel", "plan", "periodo", "franquicia", "mes", "anio"):
        W[nombre] = s.nueva(nombre, "JComboBox", f"Campo {nombre} de FormularioPerfil (Componentes.combo).")
    for nombre in ("clave", "confirmacion"):
        W[nombre] = s.nueva(nombre, "CampoClave", f"Campo {nombre} de FormularioPerfil.")
    f = s.nueva("f", "FormularioBuilder", "Variable local de FormularioPerfil.construir.")
    panel_f = s.nueva("panel", "JPanel", "Campo panel de FormularioBuilder (GridBagLayout).")
    venc = s.nueva("venc", "JPanel", "Variable local de FormularioPerfil.construir (mes y año).")
    return W, componentes, f, panel_f, venc


def construir_formulario(s, formulario, catalogos, W, componentes, f, panel_f, venc):
    """Constructor de FormularioPerfil(modo, catalogos) y construir(claveOpcional, temporal). Los fragmentos con guarda
    sobre el modo se dibujan siempre; la nota de cada DS dice cuáles se ejecutan."""
    textos_campo = {"identificacion": "Ej. 1020304050", "nombre": "Nombres y apellidos / razón social",
                    "telefono": "Ej. 3104567890", "correo": "nombre@dominio.com", "direccion": "Calle / Carrera, número",
                    "ciudad": "Ciudad", "departamento": "Departamento", "pais": "País", "codigoPostal": "Código postal",
                    "usuario": "Usuario o nickname", "codigoEmpleado": "EMP-000", "codigoDistribuidor": "DIS-000",
                    "numeroTarjeta": "Número de la tarjeta", "titular": "Como aparece en la tarjeta"}
    for nombre in ("identificacion", "nombre", "telefono", "correo", "direccion", "ciudad", "departamento", "pais",
                   "codigoPostal", "usuario", "codigoEmpleado", "codigoDistribuidor"):
        s.c(formulario, W[nombre], "CampoTexto", f'"{textos_campo[nombre]}"')
    s.c(formulario, W["actualizarTarjeta"], "JCheckBox", '"Registrar una nueva tarjeta de crédito como modo de pago"')
    for nombre in ("numeroTarjeta", "titular"):
        s.c(formulario, W[nombre], "CampoTexto", f'"{textos_campo[nombre]}"')
    s.c(formulario, W["cvv"], "CampoClave", '"CVV"')
    for nombre, lista, tipo in (("tipoId", "tiposIdentificacion", "TipoIdentificacion"), ("area", "areas", "AreaEmpleado"),
                                ("nivel", "niveles", "NivelSoporte"), ("plan", "planes", "PlanHosting"),
                                ("periodo", "periodos", "PeriodoPago"), ("franquicia", "franquicias", "FranquiciaTarjeta")):
        s.m(formulario, catalogos, lista, "", f"List<{tipo}>")
        s.r(catalogos, formulario, f"List<{tipo}>")
        s.m(formulario, componentes, "combo", f"almacen.{lista}().toArray(new {tipo}[0])", f"JComboBox<{tipo}>")
        s.c(componentes, W[nombre], "JComboBox", "valores")
        s.r(componentes, formulario, f"{nombre}: JComboBox<{tipo}>")
    for nombre, arreglo in (("mes", "meses"), ("anio", "anios")):
        s.m(formulario, componentes, "combo", arreglo, "JComboBox<Integer>")
        s.c(componentes, W[nombre], "JComboBox", "valores")
        s.r(componentes, formulario, f"{nombre}: JComboBox<Integer>")
    s.c(formulario, W["clave"], "CampoClave", 'claveOpcional ? "Dejar vacío para conservar" : temporal ? '
                                             '"Contraseña temporal" : "Mínimo 8 caracteres"')
    s.c(formulario, W["confirmacion"], "CampoClave", '"Repita la contraseña"')
    with s.frag("opt", "[modo.esDistribuidor()]"):
        s.m(formulario, W["tipoId"], "setSelectedItem", "almacen.tiposIdentificacion().get(1)")
    s.m(formulario, formulario, "construir", "claveOpcional, temporal")
    nuevo_formulario(s, formulario, f, panel_f, "2")
    s.m(formulario, f, "seccion", '"Datos personales", modo.esDistribuidor() ? "Información de la empresa '
                                  'distribuidora" : null', "FormularioBuilder")
    campo_formulario(s, formulario, f, panel_f, "obligatorio", '"Tipo de identificación", tipoId', W["tipoId"])
    campo_formulario(s, formulario, f, panel_f, "obligatorio", 'modo.esDistribuidor() || modo.esCliente() ? '
                                                                '"Cédula / NIT" : "Cédula", identificacion',
                     W["identificacion"])
    campo_formulario(s, formulario, f, panel_f, "campoAncho", '"Nombre completo", nombre, true', W["nombre"])
    with s.frag("opt", "[modo.esEmpleado()]"):
        s.m(formulario, f, "obligatorio", '"ID empleado", codigoEmpleado', "FormularioBuilder")
        s.m(formulario, f, "obligatorio", '"Rol dentro de la empresa", area', "FormularioBuilder")
        s.m(formulario, f, "campo", '"Nivel de soporte (solo área de soporte)", nivel', "FormularioBuilder")
        s.m(formulario, f, "espacioVacio", "", "FormularioBuilder")
        s.m(formulario, W["area"], "addActionListener", "e -> actualizarNivel()")
        s.m(formulario, formulario, "actualizarNivel")
    with s.frag("opt", "[modo.esDistribuidor()]"):
        s.m(formulario, f, "obligatorio", '"ID distribuidor", codigoDistribuidor', "FormularioBuilder")
        s.m(formulario, f, "espacioVacio", "", "FormularioBuilder")
    campo_formulario(s, formulario, f, panel_f, "obligatorio", '"Correo electrónico", correo', W["correo"])
    campo_formulario(s, formulario, f, panel_f, "obligatorio", '"Número de teléfono", telefono', W["telefono"])
    with s.frag("opt", "[modo.esCliente()]"):
        s.m(formulario, f, "seccion", '"Ubicación", "Dirección de facturación del cliente"', "FormularioBuilder")
        campo_formulario(s, formulario, f, panel_f, "campoAncho", '"Dirección", direccion, true', W["direccion"])
        campo_formulario(s, formulario, f, panel_f, "obligatorio", '"Ciudad", ciudad', W["ciudad"])
        campo_formulario(s, formulario, f, panel_f, "campo", '"Departamento", departamento', W["departamento"])
        campo_formulario(s, formulario, f, panel_f, "campo", '"País", pais', W["pais"])
        campo_formulario(s, formulario, f, panel_f, "campo", '"Código postal", codigoPostal', W["codigoPostal"])
        s.m(formulario, W["pais"], "setText", '"Colombia"')
    s.m(formulario, f, "seccion", '"Credenciales de acceso", temporal ? "…" : claveOpcional ? "…" : null',
        "FormularioBuilder")
    campo_formulario(s, formulario, f, panel_f, "obligatorio", '"Usuario / Nickname", usuario', W["usuario"])
    with s.frag("alt", "[temporal]", "fila : JPanel y el Boton «Generar» se ejemplifican solo en CREAR_EMPLEADO y "
                                     "CREAR_DISTRIBUIDOR (EMP-002, DIST-002)."):
        s.m(formulario, f, "campo", '"Contraseña temporal", fila, 1, true', "FormularioBuilder")
        s.operando("[else]")
        s.m(formulario, f, "campo", 'claveOpcional ? "Nueva contraseña" : "Contraseña", clave, 1, !claveOpcional',
            "FormularioBuilder")
        s.m(f, panel_f, "add", "componente, c")
    s.m(formulario, f, "campo", '"Confirmar contraseña", confirmacion, 1, !claveOpcional', "FormularioBuilder")
    s.m(f, panel_f, "add", "componente, c")
    with s.frag("opt", "[modo.esCliente()]"):
        s.m(formulario, f, "seccion", '"Servicio de hosting", "Tipo de paquete a comprar y plan de pago"',
            "FormularioBuilder")
        campo_formulario(s, formulario, f, panel_f, "obligatorio", '"Tipo de paquete", plan', W["plan"])
        campo_formulario(s, formulario, f, panel_f, "obligatorio", '"Plan de pago", periodo', W["periodo"])
        s.m(formulario, W["plan"], "addActionListener", "e -> actualizarCosto()")
        s.m(formulario, W["periodo"], "addActionListener", "e -> actualizarCosto()")
        s.m(formulario, formulario, "actualizarCosto")
        s.m(formulario, W["plan"], "getSelectedItem", "", "Object")
        s.m(formulario, W["periodo"], "getSelectedItem", "", "Object")
        s.m(formulario, f, "seccion", '"Modo de pago", "Tarjeta de crédito VISA, MASTERCARD o DINERS"',
            "FormularioBuilder")
        with s.frag("opt", "[modo == Modo.EDICION_CLIENTE]"):
            s.m(formulario, W["actualizarTarjeta"], "addActionListener",
                "e -> habilitarTarjeta(actualizarTarjeta.isSelected())")
            s.m(formulario, f, "componente", "actualizarTarjeta", "FormularioBuilder")
        campo_formulario(s, formulario, f, panel_f, "obligatorio", '"Franquicia", franquicia', W["franquicia"])
        campo_formulario(s, formulario, f, panel_f, "obligatorio", '"Número de tarjeta", numeroTarjeta',
                         W["numeroTarjeta"])
        campo_formulario(s, formulario, f, panel_f, "campoAncho", '"Nombre del titular", titular, true', W["titular"])
        s.c(formulario, venc, "JPanel", "new java.awt.GridLayout(1, 2, 8, 0)")
        s.m(formulario, venc, "add", "mes")
        s.m(formulario, venc, "add", "anio")
        campo_formulario(s, formulario, f, panel_f, "campo", '"Vencimiento (mes / año)", venc, 1, true', venc)
        campo_formulario(s, formulario, f, panel_f, "campo", '"Código de seguridad", cvv, 1, true', W["cvv"])
        s.m(formulario, formulario, "habilitarTarjeta", "modo == Modo.REGISTRO_CLIENTE")
        with s.frag("loop", "[c : new JComponent[]{franquicia, numeroTarjeta, titular, mes, anio, cvv}]"):
            for nombre in ("franquicia", "numeroTarjeta", "titular", "mes", "anio", "cvv"):
                s.m(formulario, W[nombre], "setEnabled", "activo")
    s.m(formulario, f, "construir", "", "JPanel")
    s.r(f, formulario, "panel: JPanel")
    s.m(formulario, formulario, "add", "f.construir(), BorderLayout.CENTER")


# ------------------------------------------------------------------------------------------------ RecuperarContrasenaPanel
def diagrama_recuperar(s, L, P):
    recuperar = s.existente(P["recuperar"])
    tarjeta = s.nueva("tarjeta", "PanelTarjeta", "Campo tarjeta de MarcoAcceso (clase anónima de PanelTarjeta).")
    contenedor = s.nueva("contenedor", "JPanel", "Campo contenedor de RecuperarContrasenaPanel (CardLayout pasos).")
    cuenta = s.nueva("cuenta", "CampoTexto", "Campo cuenta de RecuperarContrasenaPanel.")
    nueva = s.nueva("nueva", "CampoClave", "Campo nueva de RecuperarContrasenaPanel.")
    confirmar = s.nueva("confirmar", "CampoClave", "Campo confirmar de RecuperarContrasenaPanel.")
    panel_acceso = s.existente(L["panelAcceso"])
    ventana = s.existente(L["ventana"])
    servicios = s.existente(L["servicios"])
    ctrl = s.nueva("servicio", "RecuperarContrasenaControlador",
                   "Campo servicio (PuertoRecuperarContrasena); lo ejemplifica el Supplier recuperarContrasena de "
                   "App.componerServicios.")
    componentes = s.nueva("", "Componentes", "Clase con métodos estáticos.")
    pasos = []
    for i, (paso, botones) in enumerate((("pasoSolicitar", ("Cancelar", "Enviar")),
                                          ("pasoEnlace", ("Cancelar", "Abrir enlace de recuperación")),
                                          ("pasoNueva", ("Cancelar", "Guardar"))), 1):
        p = s.nueva("p", "JPanel", f"Variable local de {paso}().")
        f = s.nueva("f", "FormularioBuilder", f"Variable local de {paso}().") if paso != "pasoEnlace" else None
        panel_f = s.nueva("panel", "JPanel", "Campo panel de FormularioBuilder.") if f else None
        bs = [s.nueva("", "Boton", f"new Boton(\"{t}\", …) en {paso}() (sin variable).") for t in botones]
        fila = s.nueva("p", "JPanel", f"Fila de botones de Componentes.filaBotones en {paso}().")
        pasos.append((paso, p, f, panel_f, bs, fila, botones))
    cuerpo = s.nueva("cuerpo", "JPanel", "Variable local del constructor.")
    s.nota("Los botones sin variable se dibujan como «: Boton» anónimos; su texto está en la nota del elemento y en "
           "el «create». Se omiten barraPasos() (solo JLabel) y la tarjeta del correo simulado de pasoEnlace() "
           "(PanelTarjeta con solo JLabel).")
    marco_acceso(s, recuperar, '"ACC-003 · RECUPERAR CONTRASEÑA", "Recupere el acceso a su cuenta", "Le enviaremos un '
                               'enlace al correo registrado para definir una nueva contraseña.", 480', tarjeta)
    s.c(recuperar, contenedor, "JPanel", "pasos")
    s.c(recuperar, cuenta, "CampoTexto", '"Correo o usuario registrado"')
    s.c(recuperar, nueva, "CampoClave", '"Nueva contraseña"')
    s.c(recuperar, confirmar, "CampoClave", '"Confirmar nueva contraseña"')
    pedir_servicios(s, recuperar, panel_acceso, ventana)
    s.m(recuperar, servicios, "recuperarContrasena", "", "PuertoRecuperarContrasena")
    s.c(servicios, ctrl, "RecuperarContrasenaControlador", "solicitarRecuperacion, restablecerCredencial, bandeja")
    s.r(servicios, recuperar, "servicio: PuertoRecuperarContrasena")
    acciones = {"Cancelar": "e -> acceso.mostrar(PanelAcceso.INICIO)", "Enviar": "e -> enviar()",
                "Abrir enlace de recuperación": "e -> { nueva.setText(\"\"); confirmar.setText(\"\"); "
                                                "irPaso(PASO_NUEVA, 2); }",
                "Guardar": "e -> guardar()"}
    variantes = {"Cancelar": "SECUNDARIO"}
    constantes = {"pasoSolicitar": "PASO_SOLICITAR", "pasoEnlace": "PASO_ENLACE", "pasoNueva": "PASO_NUEVA"}
    layouts = {"pasoSolicitar": "0, 12", "pasoEnlace": "0, 14", "pasoNueva": "0, 12"}
    for paso, p, f, panel_f, bs, fila, botones in pasos:
        s.m(recuperar, recuperar, paso, "", "JPanel")
        s.c(recuperar, p, "JPanel", f"new BorderLayout({layouts[paso]})")
        if f:
            nuevo_formulario(s, recuperar, f, panel_f, "1")
            if paso == "pasoSolicitar":
                campo_formulario(s, recuperar, f, panel_f, "obligatorio", '"Correo o usuario registrado", cuenta', cuenta)
            else:
                campo_formulario(s, recuperar, f, panel_f, "obligatorio", '"Nueva contraseña", nueva', nueva)
                campo_formulario(s, recuperar, f, panel_f, "obligatorio", '"Confirmar nueva contraseña", confirmar',
                                 confirmar)
            s.m(recuperar, f, "construir", "", "JPanel")
            s.r(f, recuperar, "panel: JPanel")
            s.m(recuperar, p, "add", "f.construir(), BorderLayout.CENTER")
        for b, texto in zip(bs, botones):
            s.c(recuperar, b, "Boton", f'"{texto}", Boton.Variante.{variantes.get(texto, "PRIMARIO")}, {acciones[texto]}')
        fila_botones(s, recuperar, componentes, fila, bs, f"FlowLayout.RIGHT, new Boton(\"{botones[0]}\", …), "
                                                          f"new Boton(\"{botones[1]}\", …)")
        s.m(recuperar, p, "add", "Componentes.filaBotones(…), BorderLayout.SOUTH")
        if paso == "pasoSolicitar":
            s.m(recuperar, cuenta, "addActionListener", "e -> enviar()")
        s.r(recuperar, recuperar, "p: JPanel")
        s.m(recuperar, contenedor, "add", f"{paso}(), {constantes[paso]}")
    s.c(recuperar, cuerpo, "JPanel", "new BorderLayout(0, 16)")
    s.m(recuperar, cuerpo, "add", "contenedor, BorderLayout.CENTER")
    s.m(recuperar, recuperar, "setCuerpo", "cuerpo")
    s.m(recuperar, tarjeta, "add", "cuerpo, BorderLayout.CENTER")
    P.update(recuperar_cuenta=cuenta, recuperar_nueva=nueva, recuperar_confirmar=confirmar,
             recuperar_contenedor=contenedor, recuperar_servicio=ctrl,
             recuperar_botones=[b for _, _, _, _, bs, _, _ in pasos for b in bs])

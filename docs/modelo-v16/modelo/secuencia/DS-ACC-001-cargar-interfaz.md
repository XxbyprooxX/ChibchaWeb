<!-- Generado por scripts/ea_export.py desde Nuevo_Modelado_and-CL_01_12_2026_v16.qea. NO EDITAR A MANO: se regenera desde el modelo. -->


# DS-ACC-001 Cargar Interfaz

- **ID estable:** `DS-ACC-001` · **ea_guid:** `{BF18D5EB-0725-4C30-9AB0-BDCAB4A0898B}`
- **Caso de uso:** CU-ACC-001 Cargar Interfaz

DS-ACC-001 («Iniciar aplicación»): App.main hasta ventana.setVisible(true). Fuente: App.java, VentanaPrincipal.java, CargarInterfazControlador.java, CargarInterfaz.java.

## Lifelines

| # | Lifeline | Tipo | Estereotipo | Clasificador | Nota |
|---|---|---|---|---|---|
| 1 | Usuario | Actor |  | Usuario | Persona que abre la aplicación. |
| 2 |  | Sequence |  | App | Clase App (composition root): métodos estáticos main y componerServicios. |
| 3 |  | Sequence |  | ManejadorErroresInesperados | Clase con métodos estáticos. |
| 4 | parametros | Sequence |  | RepositorioParametrosJpa | IRepositorioParametros parametros = new RepositorioParametrosJpa(fabrica). |
| 5 | roles | Sequence |  | RepositorioRolesJpa | new RepositorioRolesJpa(fabrica), argumento de CargarInterfaz. |
| 6 | cargarInterfaz | Sequence |  | CargarInterfaz | Interactor de CU-ACC-001. |
| 7 | cargarInterfazControlador | Sequence |  | CargarInterfazControlador | Implementa PuertoCargarInterfaz; ServiciosConCasosDeUso lo guarda en su campo cargarInterfaz. |
| 8 | servicios | Sequence |  | ServiciosConCasosDeUso | ServiciosPresentacion servicios: lo devuelve App.componerServicios(). |
| 9 |  | Sequence |  | JOptionPane | Clase de Swing (métodos estáticos). |
| 10 |  | Sequence |  | System | java.lang.System (métodos estáticos). |
| 11 |  | Sequence |  | SwingUtilities | Clase de Swing (métodos estáticos). |
| 12 |  | Sequence |  | Tema | Clase con métodos estáticos. |
| 13 | ventana | Sequence |  | VentanaPrincipal | JFrame principal de la aplicación. |
| 14 | contenedor | Sequence |  | JPanel | Campo contenedor de VentanaPrincipal (CardLayout raiz). |
| 15 | panelAcceso | Sequence |  | PanelAcceso | Campo panelAcceso de VentanaPrincipal. |
| 16 |  | Sequence |  | Sesion | controlador.simulado.servicio.Sesion: sesión de la GUI (métodos estáticos). |
| 17 |  | Sequence |  | LectorParametros | Clase con métodos estáticos (paquete de los casos de uso). |
| 18 |  | Sequence |  | ParametroSistema | Cada ParametroSistema lo ejemplifica RepositorioParametrosJpa.buscarPorCodigo (Hibernate lee ParametroSistemaJpa y MapeadorJpa.parametro crea el objeto del domi |
| 19 | e | Sequence |  | CatalogoIncompleto | Se lanza en una sola de sus ramas (cada «create» está en una rama excluyente); CargarInterfaz.ejecutar la atrapa como e. |
| 20 | r | Sequence |  | ResultadoCargaInterfaz | Record que devuelve CargarInterfaz.ejecutar(); cada «create» está en una rama excluyente. |
| 21 | e | Sequence |  | ExcepcionBaseDatos | La lanza CargarInterfazControlador; VentanaPrincipal la atrapa como e. |
| 22 | e | Sequence |  | ExcepcionNegocio | La lanza CargarInterfazControlador; VentanaPrincipal la atrapa como e. |
| 23 |  | Sequence |  | Mensajes | Clase con métodos estáticos (diálogos). |

## Referencias (ref)

- ACC-001.6 Componer servicios
- ACC-001.1 Ejemplificar PanelAcceso
- ACC-002 Iniciar Sesion

## Fragmentos combinados

- **break** [catch (PersistenceException | ErrorAccesoDatos e)] — DA-ACC-001: evento «Error al conectar a la base de datos» → «Mostrar mensaje de error de base de datos y cerrar la aplicación».
- **break** [catch (RuntimeException e)] — No está en el DA-ACC-001 (registrado en discrepancias.md): defecto al armar los servicios.
- **alt** [Sesion.activa()] | [else] — 
- **alt** [try] | [catch (CatalogoIncompleto e)]  FE-1 | [catch (ErrorAccesoDatos e)]  FE-2 — CargarInterfaz.ejecutar(): try / catch (CatalogoIncompleto) / catch (ErrorAccesoDatos). ErrorAccesoDatos la lanza AccesoJpa dentro de buscarPorCodigo cuando falla la base de datos.
- **loop** [codigo : PARAMETROS_NUMERICOS] — MAX_INTENTOS_SESION, MAX_ENVIOS_CODIGO, MAX_INTENTOS_CODIGO, VIGENCIA_TOKEN_MINUTOS.
- **alt** [Optional vacío] | [else] — 
- **opt** [catch (NumberFormatException e)] — 
- **opt** [LectorParametros.entero(parametros, codigo) <= 0] — 
- **alt** [Optional vacío] | [else] — 
- **opt** [roles.buscarPorCodigo(rolCliente).isEmpty()] — 
- **alt** [r.codigo() == CodigoCargaInterfaz.ERROR_CONEXION_BD] | [r.codigo() == CodigoCargaInterfaz.DATOS_INICIALES_INCOMPLETOS] — 
- **alt** [catch (ExcepcionBaseDatos e)]  FE-2 | [catch (ExcepcionNegocio e)]  FE-1 | [catch (RuntimeException e)] | [sin excepción] — DA-ACC-001: «Mostrar mensaje de error de base de datos y cerrar la aplicación».
- **alt** [!ventana.cargarInterfaz()] | [else] — DA-ACC-001: «¿Datos iniciales completos?» No → cerrar la aplicación; Sí → «Mostrar opciones de acceso».

## Mensajes

| # | Desde | Hacia | Mensaje | Tipo | Fragmento(s) |
|---|---|---|---|---|---|
| 1 | Usuario | : App | main(args) | Synchronous |  |
| 2 | : App | : ManejadorErroresInesperados | instalar() | Synchronous |  |
| 3 | : App | : App | componerServicios() | Synchronous |  |
| 4 | : App | : App | componerServicios(UnidadPersistencia.crear(ESQUEMA, GENERACION_ESQUEMA)) | Synchronous |  |
| 5 | : App | : App | servicios: ServiciosPresentacion | retorno |  |
| 6 | : App | : JOptionPane | showMessageDialog(null, MENSAJE_SIN_BASE, "Error de base de datos", JOptionPane.ERROR_MESSAGE) | Synchronous | break [catch (PersistenceException \| ErrorAccesoDatos e)] |
| 7 | : App | : System | exit(1) | Synchronous | break [catch (PersistenceException \| ErrorAccesoDatos e)] |
| 8 | : App | : App | REGISTRO_APP.log(Level.SEVERE, "No se pudo iniciar ChibchaWeb", e) | Synchronous | break [catch (RuntimeException e)] |
| 9 | : App | : ManejadorErroresInesperados | detalle(e) | Synchronous | break [catch (RuntimeException e)] |
| 10 | : ManejadorErroresInesperados | : App | detalle: String | retorno | break [catch (RuntimeException e)] |
| 11 | : App | : JOptionPane | showMessageDialog(null, MENSAJE_ARRANQUE + ManejadorErroresInesperados.detalle(e), "Error al iniciar", JOptionPane.ERROR_MESSAGE) | Synchronous | break [catch (RuntimeException e)] |
| 12 | : App | : System | exit(1) | Synchronous | break [catch (RuntimeException e)] |
| 13 | : App | : SwingUtilities | invokeLater(() -> { … }) | Synchronous |  |
| 14 | : App | : Tema | instalar() | Synchronous |  |
| 15 | : App | ventana : VentanaPrincipal | «create» VentanaPrincipal(servicios) | Synchronous · new |  |
| 16 | ventana : VentanaPrincipal | contenedor : JPanel | «create» JPanel(raiz) | Synchronous · new |  |
| 17 | ventana : VentanaPrincipal | ventana : VentanaPrincipal | setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE) | Synchronous |  |
| 18 | ventana : VentanaPrincipal | panelAcceso : PanelAcceso | «create» PanelAcceso(this) | Synchronous · new |  |
| 19 | ventana : VentanaPrincipal | contenedor : JPanel | add(panelAcceso, TARJETA_ACCESO) | Synchronous |  |
| 20 | ventana : VentanaPrincipal | ventana : VentanaPrincipal | setContentPane(contenedor) | Synchronous |  |
| 21 | ventana : VentanaPrincipal | ventana : VentanaPrincipal | mostrarAcceso() | Synchronous |  |
| 22 | ventana : VentanaPrincipal | : Sesion | activa() | Synchronous |  |
| 23 | : Sesion | ventana : VentanaPrincipal | activa: boolean | retorno |  |
| 24 | ventana : VentanaPrincipal | ventana : VentanaPrincipal | alIniciarSesion() | Synchronous | alt [Sesion.activa()] |
| 25 | ventana : VentanaPrincipal | panelAcceso : PanelAcceso | mostrar(PanelAcceso.INICIO) | Synchronous | alt [else] |
| 26 | panelAcceso : PanelAcceso | panelAcceso : PanelAcceso | tarjetas.show(contenido, tarjeta) | Synchronous | alt [else] |
| 27 | ventana : VentanaPrincipal | ventana : VentanaPrincipal | raiz.show(contenedor, TARJETA_ACCESO) | Synchronous | alt [else] |
| 28 | : App | ventana : VentanaPrincipal | cargarInterfaz() | Synchronous |  |
| 29 | ventana : VentanaPrincipal | servicios : ServiciosConCasosDeUso | cargarInterfaz() | Synchronous |  |
| 30 | servicios : ServiciosConCasosDeUso | ventana : VentanaPrincipal | cargarInterfaz: PuertoCargarInterfaz | retorno |  |
| 31 | ventana : VentanaPrincipal | cargarInterfazControlador : CargarInterfazControlador | cargarInterfaz() | Synchronous |  |
| 32 | cargarInterfazControlador : CargarInterfazControlador | cargarInterfaz : CargarInterfaz | ejecutar() | Synchronous |  |
| 33 | cargarInterfaz : CargarInterfaz | cargarInterfaz : CargarInterfaz | cargarDatosInicialesDeEmpresa() | Synchronous | alt [try] |
| 34 | cargarInterfaz : CargarInterfaz | : LectorParametros | entero(parametros, codigo) | Synchronous | alt [try] › loop [codigo : PARAMETROS_NUMERICOS] |
| 35 | : LectorParametros | parametros : RepositorioParametrosJpa | buscarPorCodigo(codigo) | Synchronous | alt [try] › loop [codigo : PARAMETROS_NUMERICOS] |
| 36 | parametros : RepositorioParametrosJpa | : LectorParametros | Optional<ParametroSistema> | retorno | alt [try] › loop [codigo : PARAMETROS_NUMERICOS] |
| 37 | : LectorParametros | e : CatalogoIncompleto | «create» CatalogoIncompleto("Falta el parámetro " + codigo + ".") | Synchronous · new | alt [try] › loop [codigo : PARAMETROS_NUMERICOS] › alt [Optional vacío] |
| 38 | : LectorParametros | cargarInterfaz : CargarInterfaz | throw CatalogoIncompleto | retorno | alt [try] › loop [codigo : PARAMETROS_NUMERICOS] › alt [Optional vacío] |
| 39 | : LectorParametros | : ParametroSistema | comoEntero() | Synchronous | alt [try] › loop [codigo : PARAMETROS_NUMERICOS] › alt [else] |
| 40 | : ParametroSistema | e : CatalogoIncompleto | «create» CatalogoIncompleto("El parámetro " + codigo() + " no es numérico: " + valor + ".") | Synchronous · new | alt [try] › loop [codigo : PARAMETROS_NUMERICOS] › alt [else] › opt [catch (NumberFormatException e)] |
| 41 | : ParametroSistema | cargarInterfaz : CargarInterfaz | throw CatalogoIncompleto | retorno | alt [try] › loop [codigo : PARAMETROS_NUMERICOS] › alt [else] › opt [catch (NumberFormatException e)] |
| 42 | : ParametroSistema | : LectorParametros | int | retorno | alt [try] › loop [codigo : PARAMETROS_NUMERICOS] › alt [else] |
| 43 | : LectorParametros | cargarInterfaz : CargarInterfaz | entero: int | retorno | alt [try] › loop [codigo : PARAMETROS_NUMERICOS] |
| 44 | cargarInterfaz : CargarInterfaz | e : CatalogoIncompleto | «create» CatalogoIncompleto("El parámetro " + codigo + " debe ser un número mayor que cero.") | Synchronous · new | alt [try] › loop [codigo : PARAMETROS_NUMERICOS] › opt [LectorParametros.entero(parametros, codigo) <= 0] |
| 45 | cargarInterfaz : CargarInterfaz | cargarInterfaz : CargarInterfaz | throw CatalogoIncompleto | retorno | alt [try] › loop [codigo : PARAMETROS_NUMERICOS] › opt [LectorParametros.entero(parametros, codigo) <= 0] |
| 46 | cargarInterfaz : CargarInterfaz | : LectorParametros | texto(parametros, ParametroSistema.ROL_CLIENTE) | Synchronous | alt [try] |
| 47 | : LectorParametros | parametros : RepositorioParametrosJpa | buscarPorCodigo(codigo) | Synchronous | alt [try] |
| 48 | parametros : RepositorioParametrosJpa | : LectorParametros | Optional<ParametroSistema> | retorno | alt [try] |
| 49 | : LectorParametros | e : CatalogoIncompleto | «create» CatalogoIncompleto("Falta el parámetro " + codigo + ".") | Synchronous · new | alt [try] › alt [Optional vacío] |
| 50 | : LectorParametros | cargarInterfaz : CargarInterfaz | throw CatalogoIncompleto | retorno | alt [try] › alt [Optional vacío] |
| 51 | : LectorParametros | : ParametroSistema | valor() | Synchronous | alt [try] › alt [else] |
| 52 | : ParametroSistema | : LectorParametros | String | retorno | alt [try] › alt [else] |
| 53 | : LectorParametros | cargarInterfaz : CargarInterfaz | rolCliente: String | retorno | alt [try] |
| 54 | cargarInterfaz : CargarInterfaz | roles : RepositorioRolesJpa | buscarPorCodigo(rolCliente) | Synchronous | alt [try] |
| 55 | roles : RepositorioRolesJpa | cargarInterfaz : CargarInterfaz | Optional<Rol> | retorno | alt [try] |
| 56 | cargarInterfaz : CargarInterfaz | e : CatalogoIncompleto | «create» CatalogoIncompleto("El rol " + rolCliente + " del parámetro " + ParametroSistema.ROL_CLIENTE + " no existe.") | Synchronous · new | alt [try] › opt [roles.buscarPorCodigo(rolCliente).isEmpty()] |
| 57 | cargarInterfaz : CargarInterfaz | cargarInterfaz : CargarInterfaz | throw CatalogoIncompleto | retorno | alt [try] › opt [roles.buscarPorCodigo(rolCliente).isEmpty()] |
| 58 | cargarInterfaz : CargarInterfaz | r : ResultadoCargaInterfaz | «create» ResultadoCargaInterfaz.cargada() | Synchronous · new | alt [try] |
| 59 | cargarInterfaz : CargarInterfaz | e : CatalogoIncompleto | getMessage() | Synchronous | alt [catch (CatalogoIncompleto e)] FE-1 |
| 60 | cargarInterfaz : CargarInterfaz | r : ResultadoCargaInterfaz | «create» ResultadoCargaInterfaz.fallo(CodigoCargaInterfaz.DATOS_INICIALES_INCOMPLETOS, e.getMessage()) | Synchronous · new | alt [catch (CatalogoIncompleto e)] FE-1 |
| 61 | cargarInterfaz : CargarInterfaz | r : ResultadoCargaInterfaz | «create» ResultadoCargaInterfaz.fallo(CodigoCargaInterfaz.ERROR_CONEXION_BD, e.getMessage()) | Synchronous · new | alt [catch (ErrorAccesoDatos e)] FE-2 |
| 62 | cargarInterfaz : CargarInterfaz | cargarInterfazControlador : CargarInterfazControlador | r: ResultadoCargaInterfaz | retorno |  |
| 63 | cargarInterfazControlador : CargarInterfazControlador | r : ResultadoCargaInterfaz | codigo() | Synchronous |  |
| 64 | cargarInterfazControlador : CargarInterfazControlador | r : ResultadoCargaInterfaz | mensaje() | Synchronous | alt [r.codigo() == CodigoCargaInterfaz.ERROR_CONEXION_BD] |
| 65 | cargarInterfazControlador : CargarInterfazControlador | e : ExcepcionBaseDatos | «create» ExcepcionBaseDatos(r.mensaje()) | Synchronous · new | alt [r.codigo() == CodigoCargaInterfaz.ERROR_CONEXION_BD] |
| 66 | cargarInterfazControlador : CargarInterfazControlador | ventana : VentanaPrincipal | throw ExcepcionBaseDatos | retorno | alt [r.codigo() == CodigoCargaInterfaz.ERROR_CONEXION_BD] |
| 67 | cargarInterfazControlador : CargarInterfazControlador | r : ResultadoCargaInterfaz | mensaje() | Synchronous | alt [r.codigo() == CodigoCargaInterfaz.DATOS_INICIALES_INCOMPLETOS] |
| 68 | cargarInterfazControlador : CargarInterfazControlador | e : ExcepcionNegocio | «create» ExcepcionNegocio(r.mensaje()) | Synchronous · new | alt [r.codigo() == CodigoCargaInterfaz.DATOS_INICIALES_INCOMPLETOS] |
| 69 | cargarInterfazControlador : CargarInterfazControlador | ventana : VentanaPrincipal | throw ExcepcionNegocio | retorno | alt [r.codigo() == CodigoCargaInterfaz.DATOS_INICIALES_INCOMPLETOS] |
| 70 | ventana : VentanaPrincipal | e : ExcepcionBaseDatos | getMessage() | Synchronous | alt [catch (ExcepcionBaseDatos e)] FE-2 |
| 71 | ventana : VentanaPrincipal | : Mensajes | errorBaseDatos(this, e.getMessage()) | Synchronous | alt [catch (ExcepcionBaseDatos e)] FE-2 |
| 72 | ventana : VentanaPrincipal | : App | false | retorno | alt [catch (ExcepcionBaseDatos e)] FE-2 |
| 73 | ventana : VentanaPrincipal | e : ExcepcionNegocio | getMessage() | Synchronous | alt [catch (ExcepcionNegocio e)] FE-1 |
| 74 | ventana : VentanaPrincipal | : Mensajes | error(this, "Datos iniciales incompletos", e.getMessage()) | Synchronous | alt [catch (ExcepcionNegocio e)] FE-1 |
| 75 | ventana : VentanaPrincipal | : App | false | retorno | alt [catch (ExcepcionNegocio e)] FE-1 |
| 76 | ventana : VentanaPrincipal | : Mensajes | error(this, "Error al cargar la interfaz", String.valueOf(e.getMessage())) | Synchronous | alt [catch (RuntimeException e)] |
| 77 | ventana : VentanaPrincipal | : App | false | retorno | alt [catch (RuntimeException e)] |
| 78 | ventana : VentanaPrincipal | : App | true | retorno | alt [sin excepción] |
| 79 | : App | : System | exit(1) | Synchronous | alt [!ventana.cargarInterfaz()] |
| 80 | : App | ventana : VentanaPrincipal | setVisible(true) | Synchronous | alt [else] |

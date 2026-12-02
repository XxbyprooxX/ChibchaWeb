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
| 4 | parametros | Sequence |  | RepositorioParametrosJpa | IRepositorioParametros parametros = new RepositorioParametrosJpa(fabrica) en App.componerServicios. |
| 5 | simulados | Sequence |  | ServiciosSimulados | new ServiciosSimulados(), primer argumento de ServiciosConCasosDeUso. |
| 6 | roles | Sequence |  | RepositorioRolesJpa | new RepositorioRolesJpa(fabrica), argumento de CargarInterfaz. |
| 7 | cargarInterfaz | Sequence |  | CargarInterfaz | Interactor de CU-ACC-001. |
| 8 | cargarInterfazControlador | Sequence |  | CargarInterfazControlador | Implementa PuertoCargarInterfaz; ServiciosConCasosDeUso lo guarda en su campo cargarInterfaz. |
| 9 | servicios | Sequence |  | ServiciosConCasosDeUso | ServiciosPresentacion servicios: lo devuelve App.componerServicios(). |
| 10 |  | Sequence |  | JOptionPane | Clase de Swing (métodos estáticos). |
| 11 |  | Sequence |  | System | java.lang.System (métodos estáticos). |
| 12 |  | Sequence |  | SwingUtilities | Clase de Swing (métodos estáticos). |
| 13 |  | Sequence |  | Tema | Clase con métodos estáticos. |
| 14 | ventana | Sequence |  | VentanaPrincipal | JFrame principal de la aplicación. |
| 15 | contenedor | Sequence |  | JPanel | Campo contenedor de VentanaPrincipal (CardLayout raiz). |
| 16 | panelAcceso | Sequence |  | PanelAcceso | Campo panelAcceso de VentanaPrincipal. |
| 17 |  | Sequence |  | Sesion | controlador.simulado.servicio.Sesion: sesión de la GUI (métodos estáticos). |
| 18 |  | Sequence |  | LectorParametros | Clase con métodos estáticos (paquete de los casos de uso). |
| 19 |  | Sequence |  | ParametroSistema | Cada ParametroSistema lo ejemplifica RepositorioParametrosJpa.buscarPorCodigo (Hibernate lee ParametroSistemaJpa y MapeadorJpa.parametro crea el objeto del domi |
| 20 | e | Sequence |  | CatalogoIncompleto | Se lanza en una sola de sus ramas (cada «create» está en una rama excluyente); CargarInterfaz.ejecutar la atrapa como e. |
| 21 | r | Sequence |  | ResultadoCargaInterfaz | Record que devuelve CargarInterfaz.ejecutar(); cada «create» está en una rama excluyente. |
| 22 | e | Sequence |  | ExcepcionBaseDatos | La lanza CargarInterfazControlador; VentanaPrincipal la atrapa como e. |
| 23 | e | Sequence |  | ExcepcionNegocio | La lanza CargarInterfazControlador; VentanaPrincipal la atrapa como e. |
| 24 |  | Sequence |  | Mensajes | Clase con métodos estáticos (diálogos). |

## Referencias (ref)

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
| 5 | : App | parametros : RepositorioParametrosJpa | «create» RepositorioParametrosJpa(fabrica) | Synchronous · new |  |
| 6 | : App | simulados : ServiciosSimulados | «create» ServiciosSimulados() | Synchronous · new |  |
| 7 | : App | roles : RepositorioRolesJpa | «create» RepositorioRolesJpa(fabrica) | Synchronous · new |  |
| 8 | : App | cargarInterfaz : CargarInterfaz | «create» CargarInterfaz(parametros, new RepositorioRolesJpa(fabrica)) | Synchronous · new |  |
| 9 | : App | cargarInterfazControlador : CargarInterfazControlador | «create» CargarInterfazControlador(new CargarInterfaz(parametros, new RepositorioRolesJpa(fabrica))) | Synchronous · new |  |
| 10 | : App | servicios : ServiciosConCasosDeUso | «create» ServiciosConCasosDeUso(new ServiciosSimulados(), …, new CargarInterfazControlador(…), …, soporte) | Synchronous · new |  |
| 11 | : App | : App | servicios: ServiciosPresentacion | retorno |  |
| 12 | : App | : JOptionPane | showMessageDialog(null, MENSAJE_SIN_BASE, "Error de base de datos", JOptionPane.ERROR_MESSAGE) | Synchronous | break [catch (PersistenceException \| ErrorAccesoDatos e)] |
| 13 | : App | : System | exit(1) | Synchronous | break [catch (PersistenceException \| ErrorAccesoDatos e)] |
| 14 | : App | : App | REGISTRO_APP.log(Level.SEVERE, "No se pudo iniciar ChibchaWeb", e) | Synchronous | break [catch (RuntimeException e)] |
| 15 | : App | : ManejadorErroresInesperados | detalle(e) | Synchronous | break [catch (RuntimeException e)] |
| 16 | : ManejadorErroresInesperados | : App | detalle: String | retorno | break [catch (RuntimeException e)] |
| 17 | : App | : JOptionPane | showMessageDialog(null, MENSAJE_ARRANQUE + ManejadorErroresInesperados.detalle(e), "Error al iniciar", JOptionPane.ERROR_MESSAGE) | Synchronous | break [catch (RuntimeException e)] |
| 18 | : App | : System | exit(1) | Synchronous | break [catch (RuntimeException e)] |
| 19 | : App | : SwingUtilities | invokeLater(() -> { … }) | Synchronous |  |
| 20 | : App | : Tema | instalar() | Synchronous |  |
| 21 | : App | ventana : VentanaPrincipal | «create» VentanaPrincipal(servicios) | Synchronous · new |  |
| 22 | ventana : VentanaPrincipal | contenedor : JPanel | «create» JPanel(raiz) | Synchronous · new |  |
| 23 | ventana : VentanaPrincipal | ventana : VentanaPrincipal | setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE) | Synchronous |  |
| 24 | ventana : VentanaPrincipal | panelAcceso : PanelAcceso | «create» PanelAcceso(this) | Synchronous · new |  |
| 25 | ventana : VentanaPrincipal | contenedor : JPanel | add(panelAcceso, TARJETA_ACCESO) | Synchronous |  |
| 26 | ventana : VentanaPrincipal | ventana : VentanaPrincipal | setContentPane(contenedor) | Synchronous |  |
| 27 | ventana : VentanaPrincipal | ventana : VentanaPrincipal | mostrarAcceso() | Synchronous |  |
| 28 | ventana : VentanaPrincipal | : Sesion | activa() | Synchronous |  |
| 29 | : Sesion | ventana : VentanaPrincipal | activa: boolean | retorno |  |
| 30 | ventana : VentanaPrincipal | ventana : VentanaPrincipal | alIniciarSesion() | Synchronous | alt [Sesion.activa()] |
| 31 | ventana : VentanaPrincipal | panelAcceso : PanelAcceso | mostrar(PanelAcceso.INICIO) | Synchronous | alt [else] |
| 32 | panelAcceso : PanelAcceso | panelAcceso : PanelAcceso | tarjetas.show(contenido, tarjeta) | Synchronous | alt [else] |
| 33 | ventana : VentanaPrincipal | ventana : VentanaPrincipal | raiz.show(contenedor, TARJETA_ACCESO) | Synchronous | alt [else] |
| 34 | : App | ventana : VentanaPrincipal | cargarInterfaz() | Synchronous |  |
| 35 | ventana : VentanaPrincipal | servicios : ServiciosConCasosDeUso | cargarInterfaz() | Synchronous |  |
| 36 | servicios : ServiciosConCasosDeUso | ventana : VentanaPrincipal | cargarInterfaz: PuertoCargarInterfaz | retorno |  |
| 37 | ventana : VentanaPrincipal | cargarInterfazControlador : CargarInterfazControlador | cargarInterfaz() | Synchronous |  |
| 38 | cargarInterfazControlador : CargarInterfazControlador | cargarInterfaz : CargarInterfaz | ejecutar() | Synchronous |  |
| 39 | cargarInterfaz : CargarInterfaz | cargarInterfaz : CargarInterfaz | cargarDatosInicialesDeEmpresa() | Synchronous | alt [try] |
| 40 | cargarInterfaz : CargarInterfaz | : LectorParametros | entero(parametros, codigo) | Synchronous | alt [try] › loop [codigo : PARAMETROS_NUMERICOS] |
| 41 | : LectorParametros | parametros : RepositorioParametrosJpa | buscarPorCodigo(codigo) | Synchronous | alt [try] › loop [codigo : PARAMETROS_NUMERICOS] |
| 42 | parametros : RepositorioParametrosJpa | : LectorParametros | Optional<ParametroSistema> | retorno | alt [try] › loop [codigo : PARAMETROS_NUMERICOS] |
| 43 | : LectorParametros | e : CatalogoIncompleto | «create» CatalogoIncompleto("Falta el parámetro " + codigo + ".") | Synchronous · new | alt [try] › loop [codigo : PARAMETROS_NUMERICOS] › alt [Optional vacío] |
| 44 | : LectorParametros | cargarInterfaz : CargarInterfaz | throw CatalogoIncompleto | retorno | alt [try] › loop [codigo : PARAMETROS_NUMERICOS] › alt [Optional vacío] |
| 45 | : LectorParametros | : ParametroSistema | comoEntero() | Synchronous | alt [try] › loop [codigo : PARAMETROS_NUMERICOS] › alt [else] |
| 46 | : ParametroSistema | e : CatalogoIncompleto | «create» CatalogoIncompleto("El parámetro " + codigo() + " no es numérico: " + valor + ".") | Synchronous · new | alt [try] › loop [codigo : PARAMETROS_NUMERICOS] › alt [else] › opt [catch (NumberFormatException e)] |
| 47 | : ParametroSistema | cargarInterfaz : CargarInterfaz | throw CatalogoIncompleto | retorno | alt [try] › loop [codigo : PARAMETROS_NUMERICOS] › alt [else] › opt [catch (NumberFormatException e)] |
| 48 | : ParametroSistema | : LectorParametros | int | retorno | alt [try] › loop [codigo : PARAMETROS_NUMERICOS] › alt [else] |
| 49 | : LectorParametros | cargarInterfaz : CargarInterfaz | entero: int | retorno | alt [try] › loop [codigo : PARAMETROS_NUMERICOS] |
| 50 | cargarInterfaz : CargarInterfaz | e : CatalogoIncompleto | «create» CatalogoIncompleto("El parámetro " + codigo + " debe ser un número mayor que cero.") | Synchronous · new | alt [try] › loop [codigo : PARAMETROS_NUMERICOS] › opt [LectorParametros.entero(parametros, codigo) <= 0] |
| 51 | cargarInterfaz : CargarInterfaz | cargarInterfaz : CargarInterfaz | throw CatalogoIncompleto | retorno | alt [try] › loop [codigo : PARAMETROS_NUMERICOS] › opt [LectorParametros.entero(parametros, codigo) <= 0] |
| 52 | cargarInterfaz : CargarInterfaz | : LectorParametros | texto(parametros, ParametroSistema.ROL_CLIENTE) | Synchronous | alt [try] |
| 53 | : LectorParametros | parametros : RepositorioParametrosJpa | buscarPorCodigo(codigo) | Synchronous | alt [try] |
| 54 | parametros : RepositorioParametrosJpa | : LectorParametros | Optional<ParametroSistema> | retorno | alt [try] |
| 55 | : LectorParametros | e : CatalogoIncompleto | «create» CatalogoIncompleto("Falta el parámetro " + codigo + ".") | Synchronous · new | alt [try] › alt [Optional vacío] |
| 56 | : LectorParametros | cargarInterfaz : CargarInterfaz | throw CatalogoIncompleto | retorno | alt [try] › alt [Optional vacío] |
| 57 | : LectorParametros | : ParametroSistema | valor() | Synchronous | alt [try] › alt [else] |
| 58 | : ParametroSistema | : LectorParametros | String | retorno | alt [try] › alt [else] |
| 59 | : LectorParametros | cargarInterfaz : CargarInterfaz | rolCliente: String | retorno | alt [try] |
| 60 | cargarInterfaz : CargarInterfaz | roles : RepositorioRolesJpa | buscarPorCodigo(rolCliente) | Synchronous | alt [try] |
| 61 | roles : RepositorioRolesJpa | cargarInterfaz : CargarInterfaz | Optional<Rol> | retorno | alt [try] |
| 62 | cargarInterfaz : CargarInterfaz | e : CatalogoIncompleto | «create» CatalogoIncompleto("El rol " + rolCliente + " del parámetro " + ParametroSistema.ROL_CLIENTE + " no existe.") | Synchronous · new | alt [try] › opt [roles.buscarPorCodigo(rolCliente).isEmpty()] |
| 63 | cargarInterfaz : CargarInterfaz | cargarInterfaz : CargarInterfaz | throw CatalogoIncompleto | retorno | alt [try] › opt [roles.buscarPorCodigo(rolCliente).isEmpty()] |
| 64 | cargarInterfaz : CargarInterfaz | r : ResultadoCargaInterfaz | «create» ResultadoCargaInterfaz.cargada() | Synchronous · new | alt [try] |
| 65 | cargarInterfaz : CargarInterfaz | e : CatalogoIncompleto | getMessage() | Synchronous | alt [catch (CatalogoIncompleto e)] FE-1 |
| 66 | cargarInterfaz : CargarInterfaz | r : ResultadoCargaInterfaz | «create» ResultadoCargaInterfaz.fallo(CodigoCargaInterfaz.DATOS_INICIALES_INCOMPLETOS, e.getMessage()) | Synchronous · new | alt [catch (CatalogoIncompleto e)] FE-1 |
| 67 | cargarInterfaz : CargarInterfaz | r : ResultadoCargaInterfaz | «create» ResultadoCargaInterfaz.fallo(CodigoCargaInterfaz.ERROR_CONEXION_BD, e.getMessage()) | Synchronous · new | alt [catch (ErrorAccesoDatos e)] FE-2 |
| 68 | cargarInterfaz : CargarInterfaz | cargarInterfazControlador : CargarInterfazControlador | r: ResultadoCargaInterfaz | retorno |  |
| 69 | cargarInterfazControlador : CargarInterfazControlador | r : ResultadoCargaInterfaz | codigo() | Synchronous |  |
| 70 | cargarInterfazControlador : CargarInterfazControlador | r : ResultadoCargaInterfaz | mensaje() | Synchronous | alt [r.codigo() == CodigoCargaInterfaz.ERROR_CONEXION_BD] |
| 71 | cargarInterfazControlador : CargarInterfazControlador | e : ExcepcionBaseDatos | «create» ExcepcionBaseDatos(r.mensaje()) | Synchronous · new | alt [r.codigo() == CodigoCargaInterfaz.ERROR_CONEXION_BD] |
| 72 | cargarInterfazControlador : CargarInterfazControlador | ventana : VentanaPrincipal | throw ExcepcionBaseDatos | retorno | alt [r.codigo() == CodigoCargaInterfaz.ERROR_CONEXION_BD] |
| 73 | cargarInterfazControlador : CargarInterfazControlador | r : ResultadoCargaInterfaz | mensaje() | Synchronous | alt [r.codigo() == CodigoCargaInterfaz.DATOS_INICIALES_INCOMPLETOS] |
| 74 | cargarInterfazControlador : CargarInterfazControlador | e : ExcepcionNegocio | «create» ExcepcionNegocio(r.mensaje()) | Synchronous · new | alt [r.codigo() == CodigoCargaInterfaz.DATOS_INICIALES_INCOMPLETOS] |
| 75 | cargarInterfazControlador : CargarInterfazControlador | ventana : VentanaPrincipal | throw ExcepcionNegocio | retorno | alt [r.codigo() == CodigoCargaInterfaz.DATOS_INICIALES_INCOMPLETOS] |
| 76 | ventana : VentanaPrincipal | e : ExcepcionBaseDatos | getMessage() | Synchronous | alt [catch (ExcepcionBaseDatos e)] FE-2 |
| 77 | ventana : VentanaPrincipal | : Mensajes | errorBaseDatos(this, e.getMessage()) | Synchronous | alt [catch (ExcepcionBaseDatos e)] FE-2 |
| 78 | ventana : VentanaPrincipal | : App | false | retorno | alt [catch (ExcepcionBaseDatos e)] FE-2 |
| 79 | ventana : VentanaPrincipal | e : ExcepcionNegocio | getMessage() | Synchronous | alt [catch (ExcepcionNegocio e)] FE-1 |
| 80 | ventana : VentanaPrincipal | : Mensajes | error(this, "Datos iniciales incompletos", e.getMessage()) | Synchronous | alt [catch (ExcepcionNegocio e)] FE-1 |
| 81 | ventana : VentanaPrincipal | : App | false | retorno | alt [catch (ExcepcionNegocio e)] FE-1 |
| 82 | ventana : VentanaPrincipal | : Mensajes | error(this, "Error al cargar la interfaz", String.valueOf(e.getMessage())) | Synchronous | alt [catch (RuntimeException e)] |
| 83 | ventana : VentanaPrincipal | : App | false | retorno | alt [catch (RuntimeException e)] |
| 84 | ventana : VentanaPrincipal | : App | true | retorno | alt [sin excepción] |
| 85 | : App | : System | exit(1) | Synchronous | alt [!ventana.cargarInterfaz()] |
| 86 | : App | ventana : VentanaPrincipal | setVisible(true) | Synchronous | alt [else] |

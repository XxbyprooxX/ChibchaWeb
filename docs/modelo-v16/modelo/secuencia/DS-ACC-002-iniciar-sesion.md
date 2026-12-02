<!-- Generado por scripts/ea_export.py desde Nuevo_Modelado_and-CL_01_12_2026_v16.qea. NO EDITAR A MANO: se regenera desde el modelo. -->


# DS-ACC-002 Iniciar Sesion

- **ID estable:** `DS-ACC-002` · **ea_guid:** `{D6FD143A-165C-41ED-9C79-4E6E575A80D8}`
- **Caso de uso:** CU-ACC-002 Iniciar Sesion

DS-ACC-002: del clic en «Iniciar sesión» hasta la ventana principal. Fuente: IniciarSesionPanel, IniciarSesionControlador, IniciarSesion, VentanaPrincipal.

## Lifelines

| # | Lifeline | Tipo | Estereotipo | Clasificador | Nota |
|---|---|---|---|---|---|
| 1 | Usuario | Actor |  | Usuario | Persona que abre la aplicación. |
| 2 | ingresar | Sequence |  | Boton | Botón «Iniciar sesión» de InicioAccesoPanel (variable local). |
| 3 | panelAcceso | Sequence |  | PanelAcceso | Campo panelAcceso de VentanaPrincipal. |
| 4 | login | Sequence |  | IniciarSesionPanel | Campo login de PanelAcceso. |
| 5 | usuario | Sequence |  | CampoTexto | Campo usuario de IniciarSesionPanel. |
| 6 | clave | Sequence |  | CampoClave | Campo clave de IniciarSesionPanel. |
| 7 | mostrar | Sequence |  | JCheckBox | Campo mostrar de IniciarSesionPanel. |
| 8 | ingresar | Sequence |  | Boton | Botón «Ingresar» de IniciarSesionPanel (variable local). |
| 9 |  | Sequence |  | Mensajes | Clase con métodos estáticos (diálogos). |
| 10 |  | Sequence |  | IniciarSesionControlador | new IniciarSesionControlador(iniciarSesion, new SesionSimulada()), argumento de ServiciosConCasosDeUso; IniciarSesionPanel lo guarda en su campo servicio. |
| 11 | iniciarSesion | Sequence |  | IniciarSesion | IniciarSesion iniciarSesion = new IniciarSesion(usuarios, personas, parametros, reloj). |
| 12 | usuarios | Sequence |  | UsuariosEnTransicion | UsuariosEnTransicion usuarios = new UsuariosEnTransicion(usuariosJpa, gui.usuarios(), almacen). |
| 13 | cuenta | Sequence |  | Usuario | Lo devuelve usuarios.buscarPorNombreUsuario (Optional<Usuario> encontrada; cuenta = encontrada.get()); no tiene «create» en este diagrama porque lo ejemplifica |
| 14 |  | Sequence |  | LectorParametros | Clase con métodos estáticos (paquete de los casos de uso). |
| 15 | parametros | Sequence |  | RepositorioParametrosJpa | IRepositorioParametros parametros = new RepositorioParametrosJpa(fabrica). |
| 16 |  | Sequence |  | ParametroSistema | Lo devuelve parametros.buscarPorCodigo (Hibernate lee ParametroSistemaJpa y MapeadorJpa.parametro crea el objeto del dominio); no tiene «create» en este diagram |
| 17 | e | Sequence |  | CatalogoIncompleto | Se lanza en una sola de sus ramas (cada «create» está en una rama excluyente); IniciarSesion.ejecutar la atrapa como e. |
| 18 | r | Sequence |  | ResultadoInicioSesion | Record que devuelve IniciarSesion.ejecutar(); cada «create» está en una rama excluyente. |
| 19 | reloj | Sequence |  | RelojDelSistema | RelojDelSistema reloj = new RelojDelSistema(). |
| 20 | sesion | Sequence |  | Sesion | Sesion del Modelo de Dominio (no se persiste). |
| 21 | rol | Sequence |  | Rol | Rol de la cuenta: sesion.usuario().rol().orElseThrow(…). Lo ejemplificó el Repository al reconstruir la cuenta. |
| 22 | personas | Sequence |  | PersonasConEspejoGui | IRepositorioPersonas personas = new PersonasConEspejoGui(personasJpa, gui.personas()). |
| 23 |  | Sequence |  | Persona | Lo devuelve personas.buscarPorCuenta(cuenta) (Optional<Persona>); no tiene «create» en este diagrama porque lo ejemplifica el Repository. |
| 24 | a | Sequence |  | AsignacionPermiso | Elemento de la lista asignaciones del Rol (lo ejemplificó el Repository al reconstruir el Rol). |
| 25 |  | Sequence |  | Permiso | a.permiso(): PermisoSimple o GrupoPermisos (Composite); GrupoPermisos.obtenerModulos recorre sus hijos de la misma forma. |
| 26 | m | Sequence |  | ModuloSistema | Módulo que devuelve rol.obtenerModulosHabilitados() (lo ejemplificó el Repository). |
| 27 |  | Sequence |  | ModuloHabilitado | Uno por módulo habilitado (record). |
| 28 | datos | Sequence |  | DatosSesion | Record con los datos de la sesión para la interfaz. |
| 29 |  | Sequence |  | SesionSimulada | new SesionSimulada(), argumento de IniciarSesionControlador (campo sesionGui). |
| 30 |  | Sequence |  | AlmacenDatos | Clase de la GUI simulada: AlmacenDatos.get() devuelve el almacén en memoria (singleton). |
| 31 | u | Sequence |  | Usuario | Cuenta de la GUI simulada (almacen.usuarios); la que coincide es la que abre la sesión de la GUI. |
| 32 |  | Sequence |  | Sesion | controlador.simulado.servicio.Sesion: sesión de la GUI (métodos estáticos). |
| 33 | ex | Sequence |  | ExcepcionBaseDatos | La lanza IniciarSesionControlador; IniciarSesionPanel la atrapa como ex. |
| 34 | ex | Sequence |  | ExcepcionNegocio | La lanza IniciarSesionControlador; IniciarSesionPanel la atrapa como ex. |
| 35 | ventana | Sequence |  | VentanaPrincipal | JFrame principal de la aplicación. |
| 36 | contenedor | Sequence |  | JPanel | Campo contenedor de VentanaPrincipal (CardLayout raiz). |
| 37 | panelAplicacion | Sequence |  | PanelAplicacion | Campo panelAplicacion de VentanaPrincipal. |
| 38 |  | Sequence |  | Persona | Sesion.persona(): la persona de la cuenta de la GUI (usuarioActual.getPersona()). |
| 39 |  | Sequence |  | Rol | Sesion.rol(): enum Rol de la GUI (usuarioActual.getRol()). |

## Referencias (ref)

- ACC-002.1 Ejemplificar PanelAplicacion

## Fragmentos combinados

- **break** [faltaUsuario || faltaClave] — DA-ACC-002: faltan datos.
- **alt** [try] | [catch (ErrorAccesoDatos | CatalogoIncompleto e)]  FE-2 — IniciarSesion.ejecutar(): try / catch (ErrorAccesoDatos | CatalogoIncompleto e). ErrorAccesoDatos la puede lanzar cualquier Repository cuando falla la base de datos.
- **break** [encontrada.isEmpty()]  FE-1 — 
- **break** [estado == BLOQUEADA]  FE-1 | [estado == INACTIVA]  FE-1 | [estado == PENDIENTE_VERIFICACION]  FE-1 — Ramas del switch de rechazoPorEstado; ACTIVA no rechaza.
- **break** [!cuenta.verificarCredencial(credencial)]  FE-1 — Suma un intento y bloquea al llegar al máximo parametrizado.
- **alt** [Optional vacío] | [else] — 
- **opt** [catch (NumberFormatException e)] — 
- **opt** [llegoAlMaximo] — 
- **alt** [llegoAlMaximo] | [else] — 
- **break** [rol vacío: orElseThrow] — 
- **alt** [persona presente] | [else] — 
- **loop** [a : asignaciones] — Rol (Client del Composite) recorre sus permisos de forma uniforme, sin repetir módulos y en el orden del menú.
- **loop** [m : rol.obtenerModulosHabilitados()] — 
- **alt** [r.exitoso()] | [r.codigo() == CodigoInicioSesion.ERROR_CONEXION_BD]  FE-2 | [else]  FE-1 — 
- **loop** [ModuloHabilitado::codigo] — 
- **loop** [u : almacen.usuarios, hasta el primero que coincide] — 
- **break** [ninguna cuenta coincide] — 
- **alt** [sin excepción]  FP | [catch (ExcepcionNegocio ex)]  FE-1 | [catch (ExcepcionBaseDatos ex)]  FE-2 — DA-ACC-002: «Mostrar ventana principal con los módulos habilitados».
- **opt** [panelAplicacion != null] — 

## Mensajes

| # | Desde | Hacia | Mensaje | Tipo | Fragmento(s) |
|---|---|---|---|---|---|
| 1 | Usuario | ingresar : Boton | clic en «Iniciar sesión»() | Synchronous |  |
| 2 | ingresar : Boton | panelAcceso : PanelAcceso | mostrar(PanelAcceso.LOGIN) | Synchronous |  |
| 3 | panelAcceso : PanelAcceso | login : IniciarSesionPanel | alMostrar() | Synchronous |  |
| 4 | login : IniciarSesionPanel | usuario : CampoTexto | setText("") | Synchronous |  |
| 5 | login : IniciarSesionPanel | clave : CampoClave | setText("") | Synchronous |  |
| 6 | login : IniciarSesionPanel | mostrar : JCheckBox | setSelected(false) | Synchronous |  |
| 7 | login : IniciarSesionPanel | clave : CampoClave | mostrar(false) | Synchronous |  |
| 8 | login : IniciarSesionPanel | usuario : CampoTexto | requestFocusInWindow() | Synchronous |  |
| 9 | panelAcceso : PanelAcceso | panelAcceso : PanelAcceso | tarjetas.show(contenido, tarjeta) | Synchronous |  |
| 10 | Usuario | usuario : CampoTexto | escribe el usuario o correo() | Synchronous |  |
| 11 | Usuario | clave : CampoClave | escribe la contraseña() | Synchronous |  |
| 12 | Usuario | ingresar : Boton | clic en «Ingresar»() | Synchronous |  |
| 13 | ingresar : Boton | login : IniciarSesionPanel | ingresar() | Synchronous |  |
| 14 | login : IniciarSesionPanel | usuario : CampoTexto | valor() | Synchronous |  |
| 15 | usuario : CampoTexto | login : IniciarSesionPanel | valor: String | retorno |  |
| 16 | login : IniciarSesionPanel | clave : CampoClave | getPassword() | Synchronous |  |
| 17 | clave : CampoClave | login : IniciarSesionPanel | clave: char[] | retorno |  |
| 18 | login : IniciarSesionPanel | usuario : CampoTexto | marcarError(faltaUsuario) | Synchronous |  |
| 19 | login : IniciarSesionPanel | clave : CampoClave | marcarError(faltaClave) | Synchronous |  |
| 20 | login : IniciarSesionPanel | : Mensajes | error(this, "Datos incompletos", "Ingrese el usuario y la contraseña.") | Synchronous | break [faltaUsuario \|\| faltaClave] |
| 21 | login : IniciarSesionPanel | usuario : CampoTexto | valor() | Synchronous |  |
| 22 | login : IniciarSesionPanel | clave : CampoClave | getPassword() | Synchronous |  |
| 23 | login : IniciarSesionPanel | : IniciarSesionControlador | iniciarSesion(usuario.valor(), clave.getPassword()) | Synchronous |  |
| 24 | : IniciarSesionControlador | iniciarSesion : IniciarSesion | ejecutar(nombreUsuario, new String(clave)) | Synchronous |  |
| 25 | iniciarSesion : IniciarSesion | iniciarSesion : IniciarSesion | autenticar(nombreUsuario == null ? "" : nombreUsuario.trim(), credencial) | Synchronous | alt [try] |
| 26 | iniciarSesion : IniciarSesion | usuarios : UsuariosEnTransicion | buscarPorNombreUsuario(nombreUsuario) | Synchronous | alt [try] |
| 27 | usuarios : UsuariosEnTransicion | iniciarSesion : IniciarSesion | encontrada: Optional<Usuario> | retorno | alt [try] |
| 28 | iniciarSesion : IniciarSesion | r : ResultadoInicioSesion | «create» ResultadoInicioSesion.rechazo(CodigoInicioSesion.CREDENCIALES_INVALIDAS, MENSAJE_INCORRECTAS) | Synchronous · new | alt [try] › break [encontrada.isEmpty()] FE-1 |
| 29 | iniciarSesion : IniciarSesion | cuenta : Usuario | estadoCuenta() | Synchronous | alt [try] |
| 30 | cuenta : Usuario | iniciarSesion : IniciarSesion | estado: EstadoCuenta | retorno | alt [try] |
| 31 | iniciarSesion : IniciarSesion | iniciarSesion : IniciarSesion | rechazoPorEstado(cuenta.estadoCuenta()) | Synchronous | alt [try] |
| 32 | iniciarSesion : IniciarSesion | r : ResultadoInicioSesion | «create» ResultadoInicioSesion.rechazo(CodigoInicioSesion.CUENTA_BLOQUEADA, MENSAJE_BLOQUEADA) | Synchronous · new | alt [try] › break [estado == BLOQUEADA] FE-1 |
| 33 | iniciarSesion : IniciarSesion | r : ResultadoInicioSesion | «create» ResultadoInicioSesion.rechazo(CodigoInicioSesion.CUENTA_INACTIVA, MENSAJE_INACTIVA) | Synchronous · new | alt [try] › break [estado == INACTIVA] FE-1 |
| 34 | iniciarSesion : IniciarSesion | r : ResultadoInicioSesion | «create» ResultadoInicioSesion.rechazo(CodigoInicioSesion.CUENTA_NO_VERIFICADA, MENSAJE_NO_VERIFICADA) | Synchronous · new | alt [try] › break [estado == PENDIENTE_VERIFICACION] FE-1 |
| 35 | iniciarSesion : IniciarSesion | cuenta : Usuario | verificarCredencial(credencial) | Synchronous | alt [try] |
| 36 | cuenta : Usuario | iniciarSesion : IniciarSesion | boolean | retorno | alt [try] |
| 37 | iniciarSesion : IniciarSesion | iniciarSesion : IniciarSesion | registrarIntentoFallido(cuenta) | Synchronous | alt [try] › break [!cuenta.verificarCredencial(credencial)] FE-1 |
| 38 | iniciarSesion : IniciarSesion | iniciarSesion : IniciarSesion | maximoIntentos() | Synchronous | alt [try] › break [!cuenta.verificarCredencial(credencial)] FE-1 |
| 39 | iniciarSesion : IniciarSesion | : LectorParametros | entero(parametros, ParametroSistema.MAX_INTENTOS_SESION) | Synchronous | alt [try] › break [!cuenta.verificarCredencial(credencial)] FE-1 |
| 40 | : LectorParametros | parametros : RepositorioParametrosJpa | buscarPorCodigo(codigo) | Synchronous | alt [try] › break [!cuenta.verificarCredencial(credencial)] FE-1 |
| 41 | parametros : RepositorioParametrosJpa | : LectorParametros | Optional<ParametroSistema> | retorno | alt [try] › break [!cuenta.verificarCredencial(credencial)] FE-1 |
| 42 | : LectorParametros | e : CatalogoIncompleto | «create» CatalogoIncompleto("Falta el parámetro " + codigo + ".") | Synchronous · new | alt [try] › break [!cuenta.verificarCredencial(credencial)] FE-1 › alt [Optional vacío] |
| 43 | : LectorParametros | iniciarSesion : IniciarSesion | throw CatalogoIncompleto | retorno | alt [try] › break [!cuenta.verificarCredencial(credencial)] FE-1 › alt [Optional vacío] |
| 44 | : LectorParametros | : ParametroSistema | comoEntero() | Synchronous | alt [try] › break [!cuenta.verificarCredencial(credencial)] FE-1 › alt [else] |
| 45 | : ParametroSistema | e : CatalogoIncompleto | «create» CatalogoIncompleto("El parámetro " + codigo() + " no es numérico: " + valor + ".") | Synchronous · new | alt [try] › break [!cuenta.verificarCredencial(credencial)] FE-1 › alt [else] › opt [catch (NumberFormatException e)] |
| 46 | : ParametroSistema | iniciarSesion : IniciarSesion | throw CatalogoIncompleto | retorno | alt [try] › break [!cuenta.verificarCredencial(credencial)] FE-1 › alt [else] › opt [catch (NumberFormatException e)] |
| 47 | : ParametroSistema | : LectorParametros | int | retorno | alt [try] › break [!cuenta.verificarCredencial(credencial)] FE-1 › alt [else] |
| 48 | : LectorParametros | iniciarSesion : IniciarSesion | entero: int | retorno | alt [try] › break [!cuenta.verificarCredencial(credencial)] FE-1 |
| 49 | iniciarSesion : IniciarSesion | cuenta : Usuario | registrarIntentoFallido() | Synchronous | alt [try] › break [!cuenta.verificarCredencial(credencial)] FE-1 |
| 50 | iniciarSesion : IniciarSesion | cuenta : Usuario | superaMaximoIntentos(maximo) | Synchronous | alt [try] › break [!cuenta.verificarCredencial(credencial)] FE-1 |
| 51 | cuenta : Usuario | iniciarSesion : IniciarSesion | llegoAlMaximo: boolean | retorno | alt [try] › break [!cuenta.verificarCredencial(credencial)] FE-1 |
| 52 | iniciarSesion : IniciarSesion | cuenta : Usuario | bloquear() | Synchronous | alt [try] › break [!cuenta.verificarCredencial(credencial)] FE-1 › opt [llegoAlMaximo] |
| 53 | iniciarSesion : IniciarSesion | usuarios : UsuariosEnTransicion | guardar(cuenta) | Synchronous | alt [try] › break [!cuenta.verificarCredencial(credencial)] FE-1 |
| 54 | iniciarSesion : IniciarSesion | r : ResultadoInicioSesion | «create» ResultadoInicioSesion.rechazo(CodigoInicioSesion.CUENTA_BLOQUEADA, MENSAJE_BLOQUEO) | Synchronous · new | alt [try] › break [!cuenta.verificarCredencial(credencial)] FE-1 › alt [llegoAlMaximo] |
| 55 | iniciarSesion : IniciarSesion | cuenta : Usuario | intentosRestantes(maximo) | Synchronous | alt [try] › break [!cuenta.verificarCredencial(credencial)] FE-1 › alt [else] |
| 56 | iniciarSesion : IniciarSesion | r : ResultadoInicioSesion | «create» ResultadoInicioSesion.rechazo(CodigoInicioSesion.CREDENCIALES_INVALIDAS, MENSAJE_INTENTOS_RESTANTES + cuenta.intentosRestantes(maximo)) | Synchronous · new | alt [try] › break [!cuenta.verificarCredencial(credencial)] FE-1 › alt [else] |
| 57 | iniciarSesion : IniciarSesion | iniciarSesion : IniciarSesion | abrirSesion(cuenta) | Synchronous | alt [try] |
| 58 | iniciarSesion : IniciarSesion | reloj : RelojDelSistema | ahora() | Synchronous | alt [try] |
| 59 | reloj : RelojDelSistema | iniciarSesion : IniciarSesion | ahora: LocalDateTime | retorno | alt [try] |
| 60 | iniciarSesion : IniciarSesion | sesion : Sesion | «create» Sesion(cuenta, ahora) | Synchronous · new | alt [try] |
| 61 | iniciarSesion : IniciarSesion | sesion : Sesion | usuario() | Synchronous | alt [try] |
| 62 | sesion : Sesion | iniciarSesion : IniciarSesion | cuenta: Usuario | retorno | alt [try] |
| 63 | iniciarSesion : IniciarSesion | cuenta : Usuario | rol() | Synchronous | alt [try] |
| 64 | cuenta : Usuario | iniciarSesion : IniciarSesion | Optional<Rol> | retorno | alt [try] |
| 65 | iniciarSesion : IniciarSesion | e : CatalogoIncompleto | «create» CatalogoIncompleto("La cuenta no tiene rol asignado.") | Synchronous · new | alt [try] › break [rol vacío: orElseThrow] |
| 66 | iniciarSesion : IniciarSesion | iniciarSesion : IniciarSesion | throw CatalogoIncompleto | retorno | alt [try] › break [rol vacío: orElseThrow] |
| 67 | iniciarSesion : IniciarSesion | personas : PersonasConEspejoGui | buscarPorCuenta(cuenta) | Synchronous | alt [try] |
| 68 | personas : PersonasConEspejoGui | iniciarSesion : IniciarSesion | Optional<Persona> | retorno | alt [try] |
| 69 | iniciarSesion : IniciarSesion | : Persona | nombreCompleto() | Synchronous | alt [try] › alt [persona presente] |
| 70 | : Persona | iniciarSesion : IniciarSesion | nombrePersona: String | retorno | alt [try] › alt [persona presente] |
| 71 | iniciarSesion : IniciarSesion | cuenta : Usuario | nombreUsuario() | Synchronous | alt [try] › alt [else] |
| 72 | iniciarSesion : IniciarSesion | cuenta : Usuario | nombreUsuario() | Synchronous | alt [try] |
| 73 | iniciarSesion : IniciarSesion | rol : Rol | codigo() | Synchronous | alt [try] |
| 74 | iniciarSesion : IniciarSesion | rol : Rol | nombre() | Synchronous | alt [try] |
| 75 | iniciarSesion : IniciarSesion | rol : Rol | obtenerModulosHabilitados() | Synchronous | alt [try] |
| 76 | rol : Rol | a : AsignacionPermiso | permiso() | Synchronous | alt [try] › loop [a : asignaciones] |
| 77 | a : AsignacionPermiso | rol : Rol | Permiso | retorno | alt [try] › loop [a : asignaciones] |
| 78 | rol : Rol | : Permiso | obtenerModulos() | Synchronous | alt [try] › loop [a : asignaciones] |
| 79 | : Permiso | rol : Rol | List<ModuloSistema> | retorno | alt [try] › loop [a : asignaciones] |
| 80 | rol : Rol | iniciarSesion : IniciarSesion | List<ModuloSistema> | retorno | alt [try] |
| 81 | iniciarSesion : IniciarSesion | m : ModuloSistema | codigo() | Synchronous | alt [try] › loop [m : rol.obtenerModulosHabilitados()] |
| 82 | iniciarSesion : IniciarSesion | m : ModuloSistema | nombre() | Synchronous | alt [try] › loop [m : rol.obtenerModulosHabilitados()] |
| 83 | iniciarSesion : IniciarSesion | m : ModuloSistema | rutaVista() | Synchronous | alt [try] › loop [m : rol.obtenerModulosHabilitados()] |
| 84 | iniciarSesion : IniciarSesion | m : ModuloSistema | orden() | Synchronous | alt [try] › loop [m : rol.obtenerModulosHabilitados()] |
| 85 | iniciarSesion : IniciarSesion | : ModuloHabilitado | «create» ModuloHabilitado(m.codigo(), m.nombre(), m.rutaVista(), m.orden()) | Synchronous · new | alt [try] › loop [m : rol.obtenerModulosHabilitados()] |
| 86 | iniciarSesion : IniciarSesion | datos : DatosSesion | «create» DatosSesion(cuenta.nombreUsuario(), nombrePersona, rol.codigo(), rol.nombre(), …) | Synchronous · new | alt [try] |
| 87 | iniciarSesion : IniciarSesion | cuenta : Usuario | registrarAcceso(ahora) | Synchronous | alt [try] |
| 88 | iniciarSesion : IniciarSesion | usuarios : UsuariosEnTransicion | guardar(cuenta) | Synchronous | alt [try] |
| 89 | iniciarSesion : IniciarSesion | r : ResultadoInicioSesion | «create» ResultadoInicioSesion(CodigoInicioSesion.SESION_INICIADA, "", datos) | Synchronous · new | alt [try] |
| 90 | iniciarSesion : IniciarSesion | e : CatalogoIncompleto | getMessage() | Synchronous | alt [catch (ErrorAccesoDatos \| CatalogoIncompleto e)] FE-2 |
| 91 | iniciarSesion : IniciarSesion | r : ResultadoInicioSesion | «create» ResultadoInicioSesion.rechazo(CodigoInicioSesion.ERROR_CONEXION_BD, e.getMessage()) | Synchronous · new | alt [catch (ErrorAccesoDatos \| CatalogoIncompleto e)] FE-2 |
| 92 | iniciarSesion : IniciarSesion | : IniciarSesionControlador | r: ResultadoInicioSesion | retorno |  |
| 93 | : IniciarSesionControlador | r : ResultadoInicioSesion | exitoso() | Synchronous |  |
| 94 | : IniciarSesionControlador | r : ResultadoInicioSesion | sesion() | Synchronous | alt [r.exitoso()] |
| 95 | r : ResultadoInicioSesion | : IniciarSesionControlador | datos: DatosSesion | retorno | alt [r.exitoso()] |
| 96 | : IniciarSesionControlador | datos : DatosSesion | nombreUsuario() | Synchronous | alt [r.exitoso()] |
| 97 | : IniciarSesionControlador | datos : DatosSesion | modulos() | Synchronous | alt [r.exitoso()] |
| 98 | : IniciarSesionControlador | : ModuloHabilitado | codigo() | Synchronous | alt [r.exitoso()] › loop [ModuloHabilitado::codigo] |
| 99 | : IniciarSesionControlador | : SesionSimulada | abrir(r.sesion().nombreUsuario(), códigos de los módulos) | Synchronous | alt [r.exitoso()] |
| 100 | : SesionSimulada | : AlmacenDatos | get() | Synchronous | alt [r.exitoso()] |
| 101 | : AlmacenDatos | : SesionSimulada | AlmacenDatos | retorno | alt [r.exitoso()] |
| 102 | : SesionSimulada | u : Usuario | getNombreUsuario() | Synchronous | alt [r.exitoso()] › loop [u : almacen.usuarios, hasta el primero que coincide] |
| 103 | : SesionSimulada | : IniciarSesionControlador | throw IllegalStateException | retorno | alt [r.exitoso()] › break [ninguna cuenta coincide] |
| 104 | : SesionSimulada | : Sesion | iniciar(usuario, modulosHabilitados) | Synchronous | alt [r.exitoso()] |
| 105 | : SesionSimulada | : IniciarSesionControlador | usuario: Usuario | retorno | alt [r.exitoso()] |
| 106 | : IniciarSesionControlador | login : IniciarSesionPanel | Usuario | retorno | alt [r.exitoso()] |
| 107 | : IniciarSesionControlador | r : ResultadoInicioSesion | codigo() | Synchronous | alt [r.codigo() == CodigoInicioSesion.ERROR_CONEXION_BD] FE-2 |
| 108 | : IniciarSesionControlador | r : ResultadoInicioSesion | mensaje() | Synchronous | alt [r.codigo() == CodigoInicioSesion.ERROR_CONEXION_BD] FE-2 |
| 109 | : IniciarSesionControlador | ex : ExcepcionBaseDatos | «create» ExcepcionBaseDatos(r.mensaje()) | Synchronous · new | alt [r.codigo() == CodigoInicioSesion.ERROR_CONEXION_BD] FE-2 |
| 110 | : IniciarSesionControlador | login : IniciarSesionPanel | throw ExcepcionBaseDatos | retorno | alt [r.codigo() == CodigoInicioSesion.ERROR_CONEXION_BD] FE-2 |
| 111 | : IniciarSesionControlador | r : ResultadoInicioSesion | mensaje() | Synchronous | alt [else] FE-1 |
| 112 | : IniciarSesionControlador | ex : ExcepcionNegocio | «create» ExcepcionNegocio(r.mensaje()) | Synchronous · new | alt [else] FE-1 |
| 113 | : IniciarSesionControlador | login : IniciarSesionPanel | throw ExcepcionNegocio | retorno | alt [else] FE-1 |
| 114 | login : IniciarSesionPanel | panelAcceso : PanelAcceso | getVentana() | Synchronous | alt [sin excepción] FP |
| 115 | panelAcceso : PanelAcceso | login : IniciarSesionPanel | ventana: VentanaPrincipal | retorno | alt [sin excepción] FP |
| 116 | login : IniciarSesionPanel | ventana : VentanaPrincipal | alIniciarSesion() | Synchronous | alt [sin excepción] FP |
| 117 | ventana : VentanaPrincipal | contenedor : JPanel | remove(panelAplicacion) | Synchronous | alt [sin excepción] FP › opt [panelAplicacion != null] |
| 118 | ventana : VentanaPrincipal | panelAplicacion : PanelAplicacion | «create» PanelAplicacion(this) | Synchronous · new | alt [sin excepción] FP |
| 119 | ventana : VentanaPrincipal | contenedor : JPanel | add(panelAplicacion, TARJETA_APLICACION) | Synchronous | alt [sin excepción] FP |
| 120 | ventana : VentanaPrincipal | ventana : VentanaPrincipal | raiz.show(contenedor, TARJETA_APLICACION) | Synchronous | alt [sin excepción] FP |
| 121 | ventana : VentanaPrincipal | contenedor : JPanel | revalidate() | Synchronous | alt [sin excepción] FP |
| 122 | ventana : VentanaPrincipal | : Sesion | persona() | Synchronous | alt [sin excepción] FP |
| 123 | : Sesion | ventana : VentanaPrincipal | Persona | retorno | alt [sin excepción] FP |
| 124 | ventana : VentanaPrincipal | : Persona | getNombreCompleto() | Synchronous | alt [sin excepción] FP |
| 125 | ventana : VentanaPrincipal | : Sesion | rol() | Synchronous | alt [sin excepción] FP |
| 126 | : Sesion | ventana : VentanaPrincipal | Rol | retorno | alt [sin excepción] FP |
| 127 | ventana : VentanaPrincipal | : Rol | getEtiqueta() | Synchronous | alt [sin excepción] FP |
| 128 | ventana : VentanaPrincipal | ventana : VentanaPrincipal | setTitle("ChibchaWeb · " + Sesion.persona().getNombreCompleto() + " (" + Sesion.rol().getEtiqueta() + ")") | Synchronous | alt [sin excepción] FP |
| 129 | login : IniciarSesionPanel | clave : CampoClave | setText("") | Synchronous | alt [catch (ExcepcionNegocio ex)] FE-1 |
| 130 | login : IniciarSesionPanel | clave : CampoClave | marcarError(true) | Synchronous | alt [catch (ExcepcionNegocio ex)] FE-1 |
| 131 | login : IniciarSesionPanel | ex : ExcepcionNegocio | getMessage() | Synchronous | alt [catch (ExcepcionNegocio ex)] FE-1 |
| 132 | login : IniciarSesionPanel | : Mensajes | error(this, "Credenciales inválidas", ex.getMessage()) | Synchronous | alt [catch (ExcepcionNegocio ex)] FE-1 |
| 133 | login : IniciarSesionPanel | ex : ExcepcionBaseDatos | getMessage() | Synchronous | alt [catch (ExcepcionBaseDatos ex)] FE-2 |
| 134 | login : IniciarSesionPanel | : Mensajes | errorBaseDatos(this, ex.getMessage()) | Synchronous | alt [catch (ExcepcionBaseDatos ex)] FE-2 |

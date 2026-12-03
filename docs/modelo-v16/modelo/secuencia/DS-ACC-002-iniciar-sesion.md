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
| 40 |  | Sequence |  | Integer | java.lang.Integer (métodos estáticos). |
| 41 | nav | Sequence |  | Navegador | Campo nav de PanelAplicacion. |
| 42 | contenedor | Sequence |  | JPanel | Campo contenedor de Navegador (CardLayout tarjetas). |
| 43 |  | Sequence |  | BarraLateral | new BarraLateral(nav, this::cerrarSesion) (sin variable). |
| 44 | centro | Sequence |  | JPanel | Variable local del constructor de PanelAplicacion. |
| 45 |  | Sequence |  | BarraSuperior | new BarraSuperior(nav) (sin variable). Solo tiene JLabel e Insignia: sus etiquetas no se dibujan. |
| 46 |  | Sequence |  | PanelInicio | new PanelInicio(nav) (sin variable). |
| 47 |  | Sequence |  | GestionClientePanel | new GestionClientePanel(nav) (sin variable). Sus widgets no se dibujan: no hay DS de su caso de uso (decisión D3). |
| 48 |  | Sequence |  | ModificarPerfilClientePanel | new ModificarPerfilClientePanel(nav) (sin variable). Sus widgets no se dibujan: no hay DS de su caso de uso (decisión D3). |
| 49 |  | Sequence |  | OrdenarEliminacionPanel | new OrdenarEliminacionPanel(nav) (sin variable). Sus widgets no se dibujan: no hay DS de su caso de uso (decisión D3). |
| 50 |  | Sequence |  | SolicitudesEliminacionPanel | new SolicitudesEliminacionPanel(nav) (sin variable). Sus widgets no se dibujan: no hay DS de su caso de uso (decisión D3). |
| 51 |  | Sequence |  | GestionEmpleadosPanel | new GestionEmpleadosPanel(nav) (sin variable). Sus widgets no se dibujan: no hay DS de su caso de uso (decisión D3). |
| 52 |  | Sequence |  | CrearEmpleadoPanel | new CrearEmpleadoPanel(nav) (sin variable). Sus widgets no se dibujan: no hay DS de su caso de uso (decisión D3). |
| 53 |  | Sequence |  | ModificarEmpleadoPanel | new ModificarEmpleadoPanel(nav) (sin variable). Sus widgets no se dibujan: no hay DS de su caso de uso (decisión D3). |
| 54 |  | Sequence |  | EliminarEmpleadoPanel | new EliminarEmpleadoPanel(nav) (sin variable). Sus widgets no se dibujan: no hay DS de su caso de uso (decisión D3). |
| 55 |  | Sequence |  | GestionDistribuidoresPanel | new GestionDistribuidoresPanel(nav) (sin variable). Sus widgets no se dibujan: no hay DS de su caso de uso (decisión D3). |
| 56 |  | Sequence |  | CrearDistribuidorPanel | new CrearDistribuidorPanel(nav) (sin variable). Sus widgets no se dibujan: no hay DS de su caso de uso (decisión D3). |
| 57 |  | Sequence |  | ModificarDistribuidorPanel | new ModificarDistribuidorPanel(nav) (sin variable). Sus widgets no se dibujan: no hay DS de su caso de uso (decisión D3). |
| 58 |  | Sequence |  | EliminarDistribuidorPanel | new EliminarDistribuidorPanel(nav) (sin variable). Sus widgets no se dibujan: no hay DS de su caso de uso (decisión D3). |
| 59 |  | Sequence |  | GenerarChequePanel | new GenerarChequePanel(nav) (sin variable). Sus widgets no se dibujan: no hay DS de su caso de uso (decisión D3). |
| 60 |  | Sequence |  | GestionConsultasPanel | new GestionConsultasPanel(nav) (sin variable). Sus widgets no se dibujan: no hay DS de su caso de uso (decisión D3). |
| 61 |  | Sequence |  | ConsultarClientePanel | new ConsultarClientePanel(nav) (sin variable). Sus widgets no se dibujan: no hay DS de su caso de uso (decisión D3). |
| 62 |  | Sequence |  | ConsultarDistribuidorPanel | new ConsultarDistribuidorPanel(nav) (sin variable). Sus widgets no se dibujan: no hay DS de su caso de uso (decisión D3). |
| 63 |  | Sequence |  | ConsultarEmpleadoPanel | new ConsultarEmpleadoPanel(nav) (sin variable). Sus widgets no se dibujan: no hay DS de su caso de uso (decisión D3). |
| 64 |  | Sequence |  | GestionPagosPanel | new GestionPagosPanel(nav) (sin variable). Sus widgets no se dibujan: no hay DS de su caso de uso (decisión D3). |
| 65 |  | Sequence |  | CargarPagoPanel | new CargarPagoPanel(nav) (sin variable). Sus widgets no se dibujan: no hay DS de su caso de uso (decisión D3). |
| 66 |  | Sequence |  | HistorialCobrosPanel | new HistorialCobrosPanel(nav) (sin variable). Sus widgets no se dibujan: no hay DS de su caso de uso (decisión D3). |
| 67 |  | Sequence |  | GestionDominiosPanel | new GestionDominiosPanel(nav) (sin variable). Sus widgets no se dibujan: no hay DS de su caso de uso (decisión D3). |
| 68 |  | Sequence |  | SolicitarRegistroDominioPanel | new SolicitarRegistroDominioPanel(nav) (sin variable). Sus widgets no se dibujan: no hay DS de su caso de uso (decisión D3). |
| 69 |  | Sequence |  | TransferirDominioPanel | new TransferirDominioPanel(nav) (sin variable). Sus widgets no se dibujan: no hay DS de su caso de uso (decisión D3). |
| 70 |  | Sequence |  | SolicitudesDominioPanel | new SolicitudesDominioPanel(nav) (sin variable). Sus widgets no se dibujan: no hay DS de su caso de uso (decisión D3). |
| 71 |  | Sequence |  | GestionSoportePanel | new GestionSoportePanel(nav) (sin variable). Sus widgets no se dibujan: no hay DS de su caso de uso (decisión D3). |
| 72 |  | Sequence |  | GenerarTicketPanel | new GenerarTicketPanel(nav) (sin variable). Sus widgets no se dibujan: no hay DS de su caso de uso (decisión D3). |
| 73 |  | Sequence |  | MisTicketsPanel | new MisTicketsPanel(nav) (sin variable). Sus widgets no se dibujan: no hay DS de su caso de uso (decisión D3). |
| 74 |  | Sequence |  | ConsultarTicketsPanel | new ConsultarTicketsPanel(nav) (sin variable). Sus widgets no se dibujan: no hay DS de su caso de uso (decisión D3). |
| 75 |  | Sequence |  | GestionMigracionPanel | new GestionMigracionPanel(nav) (sin variable). Sus widgets no se dibujan: no hay DS de su caso de uso (decisión D3). |
| 76 |  | Sequence |  | MigrarDatosPanel | new MigrarDatosPanel(nav) (sin variable). Sus widgets no se dibujan: no hay DS de su caso de uso (decisión D3). |
| 77 |  | Sequence |  | VerificarDatosPanel | new VerificarDatosPanel(nav) (sin variable). Sus widgets no se dibujan: no hay DS de su caso de uso (decisión D3). |
| 78 | contenido | Sequence |  | JPanel | Campo contenido de Vista (BorderLayout). |
| 79 | encabezado | Sequence |  | EncabezadoVista | Campo encabezado de Vista. rutaPadre == null: sin botón «Volver». |
| 80 | servicios | Sequence |  | ServiciosConCasosDeUso | ServiciosPresentacion servicios: lo devuelve App.componerServicios(). |
| 81 | simulados | Sequence |  | ServiciosSimulados | new ServiciosSimulados(), primer argumento de ServiciosConCasosDeUso. |
| 82 | almacen | Sequence |  | AlmacenSimulado | Campo almacen (PuertoResumen) de PanelInicio: ServiciosSimulados.resumen() devuelve new AlmacenSimulado(). |
| 83 | cuerpo | Sequence |  | JPanel | Variable local del constructor. |
| 84 | accesos | Sequence |  | JPanel | Variable local del constructor. |
| 85 | menu | Sequence |  | MenuOpciones | Variable local del constructor (3 columnas). |
| 86 |  | Sequence |  | Tile | new Tile(…) en MenuOpciones.agregar: uno por módulo. |
| 87 |  | Sequence |  | Componentes | Clase con métodos estáticos. |
| 88 |  | Sequence |  | PanelDesplazable | new PanelDesplazable(contenido) en Componentes.desplazable. |
| 89 | s | Sequence |  | JScrollPane | Variable s de Componentes.desplazable. |
| 90 | arriba | Sequence |  | JPanel | Variable local del constructor (BoxLayout vertical). |
| 91 | e | Sequence |  | ElementoMenu | Una opción por módulo permitido (variable local del loop). |
| 92 | abajo | Sequence |  | JPanel | Variable local del constructor. |
| 93 | salir | Sequence |  | JButton | Botón «Cerrar sesión» (variable local). |

## Fragmentos combinados

- **break** [faltaUsuario || faltaClave] — DA-ACC-002: faltan datos.
- **seq** [try] — IniciarSesionPanel.ingresar(): try { servicio.iniciarSesion(usuario.valor(), clave.getPassword()); acceso.getVentana().alIniciarSesion(); } catch (ExcepcionNegocio ex) { … } catch (ExcepcionBaseDatos ex) { … }
- **seq** [try] — IniciarSesion.ejecutar(): try / catch (ErrorAccesoDatos | CatalogoIncompleto e). ErrorAccesoDatos la puede lanzar cualquier Repository cuando falla la base de datos.
- **break** [encontrada.isEmpty()]  FE-1 — 
- **alt** [estado == BLOQUEADA] | [estado == INACTIVA] | [estado == PENDIENTE_VERIFICACION] | [estado == ACTIVA] — switch de rechazoPorEstado(estado): ACTIVA devuelve Optional.empty().
- **break** [rechazoPorEstado.isPresent()]  FE-1 — La cuenta no está ACTIVA: no suma intentos.
- **break** [!cuenta.verificarCredencial(credencial)]  FE-1 — Suma un intento y bloquea al llegar al máximo parametrizado.
- **alt** [Optional vacío] | [else] — 
- **seq** [try] — ParametroSistema.comoEntero(): try / catch (NumberFormatException e).
- **opt** [catch (NumberFormatException e)] — 
- **opt** [llegoAlMaximo] — 
- **alt** [llegoAlMaximo] | [else] — 
- **break** [rol vacío: orElseThrow] — 
- **alt** [persona presente] | [else] — 
- **loop** [a : asignaciones] — Rol (Client del Composite) recorre sus permisos de forma uniforme, sin repetir módulos y en el orden del menú.
- **loop** [m : rol.obtenerModulosHabilitados()] — 
- **opt** [catch (ErrorAccesoDatos | CatalogoIncompleto e)]  FE-2 — 
- **alt** [r.exitoso()] | [r.codigo() == CodigoInicioSesion.ERROR_CONEXION_BD]  FE-2 | [else]  FE-1 — 
- **loop** [ModuloHabilitado::codigo] — 
- **loop** [u : almacen.usuarios, hasta el primero que coincide] — 
- **break** [ninguna cuenta coincide] — 
- **opt** [panelAplicacion != null] — 
- **loop** [m : Modulo.values()] — 
- **opt** [m != Modulo.INICIO && Sesion.permite(m)] — 
- **opt** [permite(Modulo.CLIENTES)] — 
- **opt** [rol == Rol.CLIENTE] — 
- **opt** [rol == Rol.ADMINISTRADOR] — 
- **opt** [permite(Modulo.EMPLEADOS)] — 
- **opt** [permite(Modulo.DISTRIBUIDORES)] — 
- **opt** [permite(Modulo.CONSULTAS)] — 
- **opt** [permite(Modulo.PAGOS)] — 
- **opt** [permite(Modulo.DOMINIOS)] — 
- **opt** [permite(Modulo.SOPORTE)] — 
- **alt** [rol == Rol.CLIENTE] | [else] — 
- **opt** [permite(Modulo.MIGRACION)] — 
- **loop** [m : Modulo.values()] — 
- **opt** [Sesion.permite(m)] — 
- **loop** [o : oyentes] — Oyentes registrados con nav.alCambiar: el de BarraLateral y el de BarraSuperior.
- **loop** [(m, e) : elementos] — 
- **alt** [catch (ExcepcionNegocio ex)]  FE-1 | [catch (ExcepcionBaseDatos ex)]  FE-2 — 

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
| 21 | login : IniciarSesionPanel | usuario : CampoTexto | valor() | Synchronous | seq [try] |
| 22 | login : IniciarSesionPanel | clave : CampoClave | getPassword() | Synchronous | seq [try] |
| 23 | login : IniciarSesionPanel | : IniciarSesionControlador | iniciarSesion(usuario.valor(), clave.getPassword()) | Synchronous | seq [try] |
| 24 | : IniciarSesionControlador | iniciarSesion : IniciarSesion | ejecutar(nombreUsuario, new String(clave)) | Synchronous | seq [try] |
| 25 | iniciarSesion : IniciarSesion | iniciarSesion : IniciarSesion | autenticar(nombreUsuario == null ? "" : nombreUsuario.trim(), credencial) | Synchronous | seq [try] › seq [try] |
| 26 | iniciarSesion : IniciarSesion | usuarios : UsuariosEnTransicion | buscarPorNombreUsuario(nombreUsuario) | Synchronous | seq [try] › seq [try] |
| 27 | usuarios : UsuariosEnTransicion | iniciarSesion : IniciarSesion | encontrada: Optional<Usuario> | retorno | seq [try] › seq [try] |
| 28 | iniciarSesion : IniciarSesion | r : ResultadoInicioSesion | «create» ResultadoInicioSesion.rechazo(CodigoInicioSesion.CREDENCIALES_INVALIDAS, MENSAJE_INCORRECTAS) | Synchronous · new | seq [try] › seq [try] › break [encontrada.isEmpty()] FE-1 |
| 29 | iniciarSesion : IniciarSesion | cuenta : Usuario | estadoCuenta() | Synchronous | seq [try] › seq [try] |
| 30 | cuenta : Usuario | iniciarSesion : IniciarSesion | estado: EstadoCuenta | retorno | seq [try] › seq [try] |
| 31 | iniciarSesion : IniciarSesion | iniciarSesion : IniciarSesion | rechazoPorEstado(cuenta.estadoCuenta()) | Synchronous | seq [try] › seq [try] |
| 32 | iniciarSesion : IniciarSesion | r : ResultadoInicioSesion | «create» ResultadoInicioSesion.rechazo(CodigoInicioSesion.CUENTA_BLOQUEADA, MENSAJE_BLOQUEADA) | Synchronous · new | seq [try] › seq [try] › alt [estado == BLOQUEADA] |
| 33 | iniciarSesion : IniciarSesion | r : ResultadoInicioSesion | «create» ResultadoInicioSesion.rechazo(CodigoInicioSesion.CUENTA_INACTIVA, MENSAJE_INACTIVA) | Synchronous · new | seq [try] › seq [try] › alt [estado == INACTIVA] |
| 34 | iniciarSesion : IniciarSesion | r : ResultadoInicioSesion | «create» ResultadoInicioSesion.rechazo(CodigoInicioSesion.CUENTA_NO_VERIFICADA, MENSAJE_NO_VERIFICADA) | Synchronous · new | seq [try] › seq [try] › alt [estado == PENDIENTE_VERIFICACION] |
| 35 | iniciarSesion : IniciarSesion | iniciarSesion : IniciarSesion | rechazoPorEstado.get(): ResultadoInicioSesion | retorno | seq [try] › seq [try] › break [rechazoPorEstado.isPresent()] FE-1 |
| 36 | iniciarSesion : IniciarSesion | cuenta : Usuario | verificarCredencial(credencial) | Synchronous | seq [try] › seq [try] |
| 37 | cuenta : Usuario | iniciarSesion : IniciarSesion | boolean | retorno | seq [try] › seq [try] |
| 38 | iniciarSesion : IniciarSesion | iniciarSesion : IniciarSesion | registrarIntentoFallido(cuenta) | Synchronous | seq [try] › seq [try] › break [!cuenta.verificarCredencial(credencial)] FE-1 |
| 39 | iniciarSesion : IniciarSesion | iniciarSesion : IniciarSesion | maximoIntentos() | Synchronous | seq [try] › seq [try] › break [!cuenta.verificarCredencial(credencial)] FE-1 |
| 40 | iniciarSesion : IniciarSesion | : LectorParametros | entero(parametros, ParametroSistema.MAX_INTENTOS_SESION) | Synchronous | seq [try] › seq [try] › break [!cuenta.verificarCredencial(credencial)] FE-1 |
| 41 | : LectorParametros | parametros : RepositorioParametrosJpa | buscarPorCodigo(codigo) | Synchronous | seq [try] › seq [try] › break [!cuenta.verificarCredencial(credencial)] FE-1 |
| 42 | parametros : RepositorioParametrosJpa | : LectorParametros | Optional<ParametroSistema> | retorno | seq [try] › seq [try] › break [!cuenta.verificarCredencial(credencial)] FE-1 |
| 43 | : LectorParametros | e : CatalogoIncompleto | «create» CatalogoIncompleto("Falta el parámetro " + codigo + ".") | Synchronous · new | seq [try] › seq [try] › break [!cuenta.verificarCredencial(credencial)] FE-1 › alt [Optional vacío] |
| 44 | : LectorParametros | iniciarSesion : IniciarSesion | throw CatalogoIncompleto | retorno | seq [try] › seq [try] › break [!cuenta.verificarCredencial(credencial)] FE-1 › alt [Optional vacío] |
| 45 | : LectorParametros | : ParametroSistema | comoEntero() | Synchronous | seq [try] › seq [try] › break [!cuenta.verificarCredencial(credencial)] FE-1 › alt [else] |
| 46 | : ParametroSistema | : Integer | parseInt(valor.trim()) | Synchronous | seq [try] › seq [try] › break [!cuenta.verificarCredencial(credencial)] FE-1 › alt [else] › seq [try] |
| 47 | : Integer | : ParametroSistema | int | retorno | seq [try] › seq [try] › break [!cuenta.verificarCredencial(credencial)] FE-1 › alt [else] › seq [try] |
| 48 | : ParametroSistema | e : CatalogoIncompleto | «create» CatalogoIncompleto("El parámetro " + codigo() + " no es numérico: " + valor + ".") | Synchronous · new | seq [try] › seq [try] › break [!cuenta.verificarCredencial(credencial)] FE-1 › alt [else] › opt [catch (NumberFormatException e)] |
| 49 | : ParametroSistema | iniciarSesion : IniciarSesion | throw CatalogoIncompleto | retorno | seq [try] › seq [try] › break [!cuenta.verificarCredencial(credencial)] FE-1 › alt [else] › opt [catch (NumberFormatException e)] |
| 50 | : ParametroSistema | : LectorParametros | int | retorno | seq [try] › seq [try] › break [!cuenta.verificarCredencial(credencial)] FE-1 › alt [else] |
| 51 | : LectorParametros | iniciarSesion : IniciarSesion | entero: int | retorno | seq [try] › seq [try] › break [!cuenta.verificarCredencial(credencial)] FE-1 |
| 52 | iniciarSesion : IniciarSesion | cuenta : Usuario | registrarIntentoFallido() | Synchronous | seq [try] › seq [try] › break [!cuenta.verificarCredencial(credencial)] FE-1 |
| 53 | iniciarSesion : IniciarSesion | cuenta : Usuario | superaMaximoIntentos(maximo) | Synchronous | seq [try] › seq [try] › break [!cuenta.verificarCredencial(credencial)] FE-1 |
| 54 | cuenta : Usuario | iniciarSesion : IniciarSesion | llegoAlMaximo: boolean | retorno | seq [try] › seq [try] › break [!cuenta.verificarCredencial(credencial)] FE-1 |
| 55 | iniciarSesion : IniciarSesion | cuenta : Usuario | bloquear() | Synchronous | seq [try] › seq [try] › break [!cuenta.verificarCredencial(credencial)] FE-1 › opt [llegoAlMaximo] |
| 56 | iniciarSesion : IniciarSesion | usuarios : UsuariosEnTransicion | guardar(cuenta) | Synchronous | seq [try] › seq [try] › break [!cuenta.verificarCredencial(credencial)] FE-1 |
| 57 | iniciarSesion : IniciarSesion | r : ResultadoInicioSesion | «create» ResultadoInicioSesion.rechazo(CodigoInicioSesion.CUENTA_BLOQUEADA, MENSAJE_BLOQUEO) | Synchronous · new | seq [try] › seq [try] › break [!cuenta.verificarCredencial(credencial)] FE-1 › alt [llegoAlMaximo] |
| 58 | iniciarSesion : IniciarSesion | cuenta : Usuario | intentosRestantes(maximo) | Synchronous | seq [try] › seq [try] › break [!cuenta.verificarCredencial(credencial)] FE-1 › alt [else] |
| 59 | iniciarSesion : IniciarSesion | r : ResultadoInicioSesion | «create» ResultadoInicioSesion.rechazo(CodigoInicioSesion.CREDENCIALES_INVALIDAS, MENSAJE_INTENTOS_RESTANTES + cuenta.intentosRestantes(maximo)) | Synchronous · new | seq [try] › seq [try] › break [!cuenta.verificarCredencial(credencial)] FE-1 › alt [else] |
| 60 | iniciarSesion : IniciarSesion | iniciarSesion : IniciarSesion | abrirSesion(cuenta) | Synchronous | seq [try] › seq [try] |
| 61 | iniciarSesion : IniciarSesion | reloj : RelojDelSistema | ahora() | Synchronous | seq [try] › seq [try] |
| 62 | reloj : RelojDelSistema | iniciarSesion : IniciarSesion | ahora: LocalDateTime | retorno | seq [try] › seq [try] |
| 63 | iniciarSesion : IniciarSesion | sesion : Sesion | «create» Sesion(cuenta, ahora) | Synchronous · new | seq [try] › seq [try] |
| 64 | iniciarSesion : IniciarSesion | sesion : Sesion | usuario() | Synchronous | seq [try] › seq [try] |
| 65 | sesion : Sesion | iniciarSesion : IniciarSesion | cuenta: Usuario | retorno | seq [try] › seq [try] |
| 66 | iniciarSesion : IniciarSesion | cuenta : Usuario | rol() | Synchronous | seq [try] › seq [try] |
| 67 | cuenta : Usuario | iniciarSesion : IniciarSesion | Optional<Rol> | retorno | seq [try] › seq [try] |
| 68 | iniciarSesion : IniciarSesion | e : CatalogoIncompleto | «create» CatalogoIncompleto("La cuenta no tiene rol asignado.") | Synchronous · new | seq [try] › seq [try] › break [rol vacío: orElseThrow] |
| 69 | iniciarSesion : IniciarSesion | iniciarSesion : IniciarSesion | throw CatalogoIncompleto | retorno | seq [try] › seq [try] › break [rol vacío: orElseThrow] |
| 70 | iniciarSesion : IniciarSesion | personas : PersonasConEspejoGui | buscarPorCuenta(cuenta) | Synchronous | seq [try] › seq [try] |
| 71 | personas : PersonasConEspejoGui | iniciarSesion : IniciarSesion | Optional<Persona> | retorno | seq [try] › seq [try] |
| 72 | iniciarSesion : IniciarSesion | : Persona | nombreCompleto() | Synchronous | seq [try] › seq [try] › alt [persona presente] |
| 73 | : Persona | iniciarSesion : IniciarSesion | nombrePersona: String | retorno | seq [try] › seq [try] › alt [persona presente] |
| 74 | iniciarSesion : IniciarSesion | cuenta : Usuario | nombreUsuario() | Synchronous | seq [try] › seq [try] › alt [else] |
| 75 | iniciarSesion : IniciarSesion | cuenta : Usuario | nombreUsuario() | Synchronous | seq [try] › seq [try] |
| 76 | iniciarSesion : IniciarSesion | rol : Rol | codigo() | Synchronous | seq [try] › seq [try] |
| 77 | iniciarSesion : IniciarSesion | rol : Rol | nombre() | Synchronous | seq [try] › seq [try] |
| 78 | iniciarSesion : IniciarSesion | rol : Rol | obtenerModulosHabilitados() | Synchronous | seq [try] › seq [try] |
| 79 | rol : Rol | a : AsignacionPermiso | permiso() | Synchronous | seq [try] › seq [try] › loop [a : asignaciones] |
| 80 | a : AsignacionPermiso | rol : Rol | Permiso | retorno | seq [try] › seq [try] › loop [a : asignaciones] |
| 81 | rol : Rol | : Permiso | obtenerModulos() | Synchronous | seq [try] › seq [try] › loop [a : asignaciones] |
| 82 | : Permiso | rol : Rol | List<ModuloSistema> | retorno | seq [try] › seq [try] › loop [a : asignaciones] |
| 83 | rol : Rol | iniciarSesion : IniciarSesion | List<ModuloSistema> | retorno | seq [try] › seq [try] |
| 84 | iniciarSesion : IniciarSesion | m : ModuloSistema | codigo() | Synchronous | seq [try] › seq [try] › loop [m : rol.obtenerModulosHabilitados()] |
| 85 | iniciarSesion : IniciarSesion | m : ModuloSistema | nombre() | Synchronous | seq [try] › seq [try] › loop [m : rol.obtenerModulosHabilitados()] |
| 86 | iniciarSesion : IniciarSesion | m : ModuloSistema | rutaVista() | Synchronous | seq [try] › seq [try] › loop [m : rol.obtenerModulosHabilitados()] |
| 87 | iniciarSesion : IniciarSesion | m : ModuloSistema | orden() | Synchronous | seq [try] › seq [try] › loop [m : rol.obtenerModulosHabilitados()] |
| 88 | iniciarSesion : IniciarSesion | : ModuloHabilitado | «create» ModuloHabilitado(m.codigo(), m.nombre(), m.rutaVista(), m.orden()) | Synchronous · new | seq [try] › seq [try] › loop [m : rol.obtenerModulosHabilitados()] |
| 89 | iniciarSesion : IniciarSesion | datos : DatosSesion | «create» DatosSesion(cuenta.nombreUsuario(), nombrePersona, rol.codigo(), rol.nombre(), …) | Synchronous · new | seq [try] › seq [try] |
| 90 | iniciarSesion : IniciarSesion | cuenta : Usuario | registrarAcceso(ahora) | Synchronous | seq [try] › seq [try] |
| 91 | iniciarSesion : IniciarSesion | usuarios : UsuariosEnTransicion | guardar(cuenta) | Synchronous | seq [try] › seq [try] |
| 92 | iniciarSesion : IniciarSesion | r : ResultadoInicioSesion | «create» ResultadoInicioSesion(CodigoInicioSesion.SESION_INICIADA, "", datos) | Synchronous · new | seq [try] › seq [try] |
| 93 | iniciarSesion : IniciarSesion | e : CatalogoIncompleto | getMessage() | Synchronous | seq [try] › opt [catch (ErrorAccesoDatos \| CatalogoIncompleto e)] FE-2 |
| 94 | iniciarSesion : IniciarSesion | r : ResultadoInicioSesion | «create» ResultadoInicioSesion.rechazo(CodigoInicioSesion.ERROR_CONEXION_BD, e.getMessage()) | Synchronous · new | seq [try] › opt [catch (ErrorAccesoDatos \| CatalogoIncompleto e)] FE-2 |
| 95 | iniciarSesion : IniciarSesion | : IniciarSesionControlador | r: ResultadoInicioSesion | retorno | seq [try] |
| 96 | : IniciarSesionControlador | r : ResultadoInicioSesion | exitoso() | Synchronous | seq [try] |
| 97 | : IniciarSesionControlador | r : ResultadoInicioSesion | sesion() | Synchronous | seq [try] › alt [r.exitoso()] |
| 98 | r : ResultadoInicioSesion | : IniciarSesionControlador | datos: DatosSesion | retorno | seq [try] › alt [r.exitoso()] |
| 99 | : IniciarSesionControlador | datos : DatosSesion | nombreUsuario() | Synchronous | seq [try] › alt [r.exitoso()] |
| 100 | : IniciarSesionControlador | datos : DatosSesion | modulos() | Synchronous | seq [try] › alt [r.exitoso()] |
| 101 | : IniciarSesionControlador | : ModuloHabilitado | codigo() | Synchronous | seq [try] › alt [r.exitoso()] › loop [ModuloHabilitado::codigo] |
| 102 | : IniciarSesionControlador | : SesionSimulada | abrir(r.sesion().nombreUsuario(), códigos de los módulos) | Synchronous | seq [try] › alt [r.exitoso()] |
| 103 | : SesionSimulada | : AlmacenDatos | get() | Synchronous | seq [try] › alt [r.exitoso()] |
| 104 | : AlmacenDatos | : SesionSimulada | AlmacenDatos | retorno | seq [try] › alt [r.exitoso()] |
| 105 | : SesionSimulada | u : Usuario | getNombreUsuario() | Synchronous | seq [try] › alt [r.exitoso()] › loop [u : almacen.usuarios, hasta el primero que coincide] |
| 106 | : SesionSimulada | : IniciarSesionControlador | throw IllegalStateException | retorno | seq [try] › alt [r.exitoso()] › break [ninguna cuenta coincide] |
| 107 | : SesionSimulada | : Sesion | iniciar(usuario, modulosHabilitados) | Synchronous | seq [try] › alt [r.exitoso()] |
| 108 | : SesionSimulada | : IniciarSesionControlador | usuario: Usuario | retorno | seq [try] › alt [r.exitoso()] |
| 109 | : IniciarSesionControlador | login : IniciarSesionPanel | Usuario | retorno | seq [try] › alt [r.exitoso()] |
| 110 | : IniciarSesionControlador | r : ResultadoInicioSesion | codigo() | Synchronous | seq [try] › alt [r.codigo() == CodigoInicioSesion.ERROR_CONEXION_BD] FE-2 |
| 111 | : IniciarSesionControlador | r : ResultadoInicioSesion | mensaje() | Synchronous | seq [try] › alt [r.codigo() == CodigoInicioSesion.ERROR_CONEXION_BD] FE-2 |
| 112 | : IniciarSesionControlador | ex : ExcepcionBaseDatos | «create» ExcepcionBaseDatos(r.mensaje()) | Synchronous · new | seq [try] › alt [r.codigo() == CodigoInicioSesion.ERROR_CONEXION_BD] FE-2 |
| 113 | : IniciarSesionControlador | login : IniciarSesionPanel | throw ExcepcionBaseDatos | retorno | seq [try] › alt [r.codigo() == CodigoInicioSesion.ERROR_CONEXION_BD] FE-2 |
| 114 | : IniciarSesionControlador | r : ResultadoInicioSesion | mensaje() | Synchronous | seq [try] › alt [else] FE-1 |
| 115 | : IniciarSesionControlador | ex : ExcepcionNegocio | «create» ExcepcionNegocio(r.mensaje()) | Synchronous · new | seq [try] › alt [else] FE-1 |
| 116 | : IniciarSesionControlador | login : IniciarSesionPanel | throw ExcepcionNegocio | retorno | seq [try] › alt [else] FE-1 |
| 117 | login : IniciarSesionPanel | panelAcceso : PanelAcceso | getVentana() | Synchronous | seq [try] |
| 118 | panelAcceso : PanelAcceso | login : IniciarSesionPanel | ventana: VentanaPrincipal | retorno | seq [try] |
| 119 | login : IniciarSesionPanel | ventana : VentanaPrincipal | alIniciarSesion() | Synchronous | seq [try] |
| 120 | ventana : VentanaPrincipal | contenedor : JPanel | remove(panelAplicacion) | Synchronous | seq [try] › opt [panelAplicacion != null] |
| 121 | ventana : VentanaPrincipal | panelAplicacion : PanelAplicacion | «create» PanelAplicacion(this) | Synchronous · new | seq [try] |
| 122 | panelAplicacion : PanelAplicacion | panelAplicacion : PanelAplicacion | super(new BorderLayout()) | Synchronous | seq [try] |
| 123 | panelAplicacion : PanelAplicacion | ventana : VentanaPrincipal | servicios() | Synchronous | seq [try] |
| 124 | ventana : VentanaPrincipal | panelAplicacion : PanelAplicacion | servicios: ServiciosPresentacion | retorno | seq [try] |
| 125 | panelAplicacion : PanelAplicacion | nav : Navegador | «create» Navegador(ventana.servicios()) | Synchronous · new | seq [try] |
| 126 | nav : Navegador | contenedor : JPanel | «create» JPanel(tarjetas) | Synchronous · new | seq [try] |
| 127 | panelAplicacion : PanelAplicacion | panelAplicacion : PanelAplicacion | registrarVistas() | Synchronous | seq [try] |
| 128 | panelAplicacion : PanelAplicacion | : Sesion | rol() | Synchronous | seq [try] |
| 129 | : Sesion | panelAplicacion : PanelAplicacion | rol: Rol | retorno | seq [try] |
| 130 | panelAplicacion : PanelAplicacion | : PanelInicio | «create» PanelInicio(nav) | Synchronous · new | seq [try] |
| 131 | : PanelInicio | : PanelInicio | Vista(nav, "Inicio", "", null) | Synchronous | seq [try] |
| 132 | : PanelInicio | contenido : JPanel | «create» JPanel(new BorderLayout()) | Synchronous · new | seq [try] |
| 133 | : PanelInicio | encabezado : EncabezadoVista | «create» EncabezadoVista(titulo, descripcion, rutaPadre == null ? null : e -> volver()) | Synchronous · new | seq [try] |
| 134 | : PanelInicio | : PanelInicio | add(encabezado, BorderLayout.NORTH) | Synchronous | seq [try] |
| 135 | : PanelInicio | : PanelInicio | add(contenido, BorderLayout.CENTER) | Synchronous | seq [try] |
| 136 | : PanelInicio | nav : Navegador | servicios() | Synchronous | seq [try] |
| 137 | nav : Navegador | : PanelInicio | servicios: ServiciosPresentacion | retorno | seq [try] |
| 138 | : PanelInicio | servicios : ServiciosConCasosDeUso | resumen() | Synchronous | seq [try] |
| 139 | servicios : ServiciosConCasosDeUso | simulados : ServiciosSimulados | resumen() | Synchronous | seq [try] |
| 140 | simulados : ServiciosSimulados | almacen : AlmacenSimulado | «create» AlmacenSimulado() | Synchronous · new | seq [try] |
| 141 | simulados : ServiciosSimulados | servicios : ServiciosConCasosDeUso | PuertoResumen | retorno | seq [try] |
| 142 | servicios : ServiciosConCasosDeUso | : PanelInicio | almacen: PuertoResumen | retorno | seq [try] |
| 143 | : PanelInicio | : PanelInicio | getEncabezado() | Synchronous | seq [try] |
| 144 | : PanelInicio | : Sesion | persona() | Synchronous | seq [try] |
| 145 | : PanelInicio | : Persona | getNombreCompleto() | Synchronous | seq [try] |
| 146 | : PanelInicio | encabezado : EncabezadoVista | setDescripcion("Bienvenido(a), " + Sesion.persona().getNombreCompleto() + ". Estos son los módulos habilitados para su perfil.") | Synchronous | seq [try] |
| 147 | : PanelInicio | cuerpo : JPanel | «create» JPanel(new BorderLayout(0, 24)) | Synchronous · new | seq [try] |
| 148 | : PanelInicio | accesos : JPanel | «create» JPanel(new BorderLayout()) | Synchronous · new | seq [try] |
| 149 | : PanelInicio | menu : MenuOpciones | «create» MenuOpciones(3) | Synchronous · new | seq [try] |
| 150 | : PanelInicio | : Sesion | permite(m) | Synchronous | seq [try] › loop [m : Modulo.values()] |
| 151 | : PanelInicio | menu : MenuOpciones | agregar(m.getSigla(), m.getTitulo(), m.getDescripcion(), "MÓDULO", () -> nav.ir(Rutas.rutaDe(m))) | Synchronous | seq [try] › loop [m : Modulo.values()] › opt [m != Modulo.INICIO && Sesion.permite(m)] |
| 152 | menu : MenuOpciones | : Tile | «create» Tile(sigla, titulo, descripcion, codigoCasoUso, color, accion) | Synchronous · new | seq [try] › loop [m : Modulo.values()] › opt [m != Modulo.INICIO && Sesion.permite(m)] |
| 153 | menu : MenuOpciones | menu : MenuOpciones | add(new Tile(…)) | Synchronous | seq [try] › loop [m : Modulo.values()] › opt [m != Modulo.INICIO && Sesion.permite(m)] |
| 154 | : PanelInicio | accesos : JPanel | add(menu, BorderLayout.CENTER) | Synchronous | seq [try] |
| 155 | : PanelInicio | cuerpo : JPanel | add(accesos, BorderLayout.CENTER) | Synchronous | seq [try] |
| 156 | : PanelInicio | : Componentes | desplazable(cuerpo) | Synchronous | seq [try] |
| 157 | : Componentes | : PanelDesplazable | «create» PanelDesplazable(contenido) | Synchronous · new | seq [try] |
| 158 | : PanelDesplazable | : PanelDesplazable | add(contenido, BorderLayout.NORTH) | Synchronous | seq [try] |
| 159 | : Componentes | s : JScrollPane | «create» JScrollPane(new PanelDesplazable(contenido)) | Synchronous · new | seq [try] |
| 160 | : Componentes | : PanelInicio | s: JScrollPane | retorno | seq [try] |
| 161 | : PanelInicio | : PanelInicio | getContenido() | Synchronous | seq [try] |
| 162 | : PanelInicio | contenido : JPanel | add(Componentes.desplazable(cuerpo), BorderLayout.CENTER) | Synchronous | seq [try] |
| 163 | panelAplicacion : PanelAplicacion | nav : Navegador | registrar(Rutas.INICIO, new PanelInicio(nav)) | Synchronous | seq [try] |
| 164 | nav : Navegador | : PanelInicio | setRuta(ruta) | Synchronous | seq [try] |
| 165 | nav : Navegador | contenedor : JPanel | add(vista, ruta) | Synchronous | seq [try] |
| 166 | panelAplicacion : PanelAplicacion | panelAplicacion : PanelAplicacion | permite(Modulo.CLIENTES) | Synchronous | seq [try] |
| 167 | panelAplicacion : PanelAplicacion | : Sesion | permite(m) | Synchronous | seq [try] |
| 168 | : Sesion | panelAplicacion : PanelAplicacion | boolean | retorno | seq [try] |
| 169 | panelAplicacion : PanelAplicacion | : GestionClientePanel | «create» GestionClientePanel(nav) | Synchronous · new | seq [try] › opt [permite(Modulo.CLIENTES)] |
| 170 | panelAplicacion : PanelAplicacion | nav : Navegador | registrar(Rutas.CLIENTES, new GestionClientePanel(nav)) | Synchronous | seq [try] › opt [permite(Modulo.CLIENTES)] |
| 171 | nav : Navegador | : GestionClientePanel | setRuta(ruta) | Synchronous | seq [try] › opt [permite(Modulo.CLIENTES)] |
| 172 | nav : Navegador | contenedor : JPanel | add(vista, ruta) | Synchronous | seq [try] › opt [permite(Modulo.CLIENTES)] |
| 173 | panelAplicacion : PanelAplicacion | : ModificarPerfilClientePanel | «create» ModificarPerfilClientePanel(nav) | Synchronous · new | seq [try] › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 174 | panelAplicacion : PanelAplicacion | nav : Navegador | registrar(Rutas.CLI_MODIFICAR, new ModificarPerfilClientePanel(nav)) | Synchronous | seq [try] › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 175 | nav : Navegador | : ModificarPerfilClientePanel | setRuta(ruta) | Synchronous | seq [try] › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 176 | nav : Navegador | contenedor : JPanel | add(vista, ruta) | Synchronous | seq [try] › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 177 | panelAplicacion : PanelAplicacion | : OrdenarEliminacionPanel | «create» OrdenarEliminacionPanel(nav) | Synchronous · new | seq [try] › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 178 | panelAplicacion : PanelAplicacion | nav : Navegador | registrar(Rutas.CLI_ORDENAR_ELIMINACION, new OrdenarEliminacionPanel(nav)) | Synchronous | seq [try] › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 179 | nav : Navegador | : OrdenarEliminacionPanel | setRuta(ruta) | Synchronous | seq [try] › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 180 | nav : Navegador | contenedor : JPanel | add(vista, ruta) | Synchronous | seq [try] › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 181 | panelAplicacion : PanelAplicacion | : SolicitudesEliminacionPanel | «create» SolicitudesEliminacionPanel(nav) | Synchronous · new | seq [try] › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.ADMINISTRADOR] |
| 182 | panelAplicacion : PanelAplicacion | nav : Navegador | registrar(Rutas.CLI_SOLICITUDES, new SolicitudesEliminacionPanel(nav)) | Synchronous | seq [try] › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.ADMINISTRADOR] |
| 183 | nav : Navegador | : SolicitudesEliminacionPanel | setRuta(ruta) | Synchronous | seq [try] › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.ADMINISTRADOR] |
| 184 | nav : Navegador | contenedor : JPanel | add(vista, ruta) | Synchronous | seq [try] › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.ADMINISTRADOR] |
| 185 | panelAplicacion : PanelAplicacion | panelAplicacion : PanelAplicacion | permite(Modulo.EMPLEADOS) | Synchronous | seq [try] |
| 186 | panelAplicacion : PanelAplicacion | : Sesion | permite(m) | Synchronous | seq [try] |
| 187 | : Sesion | panelAplicacion : PanelAplicacion | boolean | retorno | seq [try] |
| 188 | panelAplicacion : PanelAplicacion | : GestionEmpleadosPanel | «create» GestionEmpleadosPanel(nav) | Synchronous · new | seq [try] › opt [permite(Modulo.EMPLEADOS)] |
| 189 | panelAplicacion : PanelAplicacion | nav : Navegador | registrar(Rutas.EMPLEADOS, new GestionEmpleadosPanel(nav)) | Synchronous | seq [try] › opt [permite(Modulo.EMPLEADOS)] |
| 190 | nav : Navegador | : GestionEmpleadosPanel | setRuta(ruta) | Synchronous | seq [try] › opt [permite(Modulo.EMPLEADOS)] |
| 191 | nav : Navegador | contenedor : JPanel | add(vista, ruta) | Synchronous | seq [try] › opt [permite(Modulo.EMPLEADOS)] |
| 192 | panelAplicacion : PanelAplicacion | : CrearEmpleadoPanel | «create» CrearEmpleadoPanel(nav) | Synchronous · new | seq [try] › opt [permite(Modulo.EMPLEADOS)] |
| 193 | panelAplicacion : PanelAplicacion | nav : Navegador | registrar(Rutas.EMP_CREAR, new CrearEmpleadoPanel(nav)) | Synchronous | seq [try] › opt [permite(Modulo.EMPLEADOS)] |
| 194 | nav : Navegador | : CrearEmpleadoPanel | setRuta(ruta) | Synchronous | seq [try] › opt [permite(Modulo.EMPLEADOS)] |
| 195 | nav : Navegador | contenedor : JPanel | add(vista, ruta) | Synchronous | seq [try] › opt [permite(Modulo.EMPLEADOS)] |
| 196 | panelAplicacion : PanelAplicacion | : ModificarEmpleadoPanel | «create» ModificarEmpleadoPanel(nav) | Synchronous · new | seq [try] › opt [permite(Modulo.EMPLEADOS)] |
| 197 | panelAplicacion : PanelAplicacion | nav : Navegador | registrar(Rutas.EMP_MODIFICAR, new ModificarEmpleadoPanel(nav)) | Synchronous | seq [try] › opt [permite(Modulo.EMPLEADOS)] |
| 198 | nav : Navegador | : ModificarEmpleadoPanel | setRuta(ruta) | Synchronous | seq [try] › opt [permite(Modulo.EMPLEADOS)] |
| 199 | nav : Navegador | contenedor : JPanel | add(vista, ruta) | Synchronous | seq [try] › opt [permite(Modulo.EMPLEADOS)] |
| 200 | panelAplicacion : PanelAplicacion | : EliminarEmpleadoPanel | «create» EliminarEmpleadoPanel(nav) | Synchronous · new | seq [try] › opt [permite(Modulo.EMPLEADOS)] |
| 201 | panelAplicacion : PanelAplicacion | nav : Navegador | registrar(Rutas.EMP_ELIMINAR, new EliminarEmpleadoPanel(nav)) | Synchronous | seq [try] › opt [permite(Modulo.EMPLEADOS)] |
| 202 | nav : Navegador | : EliminarEmpleadoPanel | setRuta(ruta) | Synchronous | seq [try] › opt [permite(Modulo.EMPLEADOS)] |
| 203 | nav : Navegador | contenedor : JPanel | add(vista, ruta) | Synchronous | seq [try] › opt [permite(Modulo.EMPLEADOS)] |
| 204 | panelAplicacion : PanelAplicacion | panelAplicacion : PanelAplicacion | permite(Modulo.DISTRIBUIDORES) | Synchronous | seq [try] |
| 205 | panelAplicacion : PanelAplicacion | : Sesion | permite(m) | Synchronous | seq [try] |
| 206 | : Sesion | panelAplicacion : PanelAplicacion | boolean | retorno | seq [try] |
| 207 | panelAplicacion : PanelAplicacion | : GestionDistribuidoresPanel | «create» GestionDistribuidoresPanel(nav) | Synchronous · new | seq [try] › opt [permite(Modulo.DISTRIBUIDORES)] |
| 208 | panelAplicacion : PanelAplicacion | nav : Navegador | registrar(Rutas.DISTRIBUIDORES, new GestionDistribuidoresPanel(nav)) | Synchronous | seq [try] › opt [permite(Modulo.DISTRIBUIDORES)] |
| 209 | nav : Navegador | : GestionDistribuidoresPanel | setRuta(ruta) | Synchronous | seq [try] › opt [permite(Modulo.DISTRIBUIDORES)] |
| 210 | nav : Navegador | contenedor : JPanel | add(vista, ruta) | Synchronous | seq [try] › opt [permite(Modulo.DISTRIBUIDORES)] |
| 211 | panelAplicacion : PanelAplicacion | : CrearDistribuidorPanel | «create» CrearDistribuidorPanel(nav) | Synchronous · new | seq [try] › opt [permite(Modulo.DISTRIBUIDORES)] |
| 212 | panelAplicacion : PanelAplicacion | nav : Navegador | registrar(Rutas.DIST_CREAR, new CrearDistribuidorPanel(nav)) | Synchronous | seq [try] › opt [permite(Modulo.DISTRIBUIDORES)] |
| 213 | nav : Navegador | : CrearDistribuidorPanel | setRuta(ruta) | Synchronous | seq [try] › opt [permite(Modulo.DISTRIBUIDORES)] |
| 214 | nav : Navegador | contenedor : JPanel | add(vista, ruta) | Synchronous | seq [try] › opt [permite(Modulo.DISTRIBUIDORES)] |
| 215 | panelAplicacion : PanelAplicacion | : ModificarDistribuidorPanel | «create» ModificarDistribuidorPanel(nav) | Synchronous · new | seq [try] › opt [permite(Modulo.DISTRIBUIDORES)] |
| 216 | panelAplicacion : PanelAplicacion | nav : Navegador | registrar(Rutas.DIST_MODIFICAR, new ModificarDistribuidorPanel(nav)) | Synchronous | seq [try] › opt [permite(Modulo.DISTRIBUIDORES)] |
| 217 | nav : Navegador | : ModificarDistribuidorPanel | setRuta(ruta) | Synchronous | seq [try] › opt [permite(Modulo.DISTRIBUIDORES)] |
| 218 | nav : Navegador | contenedor : JPanel | add(vista, ruta) | Synchronous | seq [try] › opt [permite(Modulo.DISTRIBUIDORES)] |
| 219 | panelAplicacion : PanelAplicacion | : EliminarDistribuidorPanel | «create» EliminarDistribuidorPanel(nav) | Synchronous · new | seq [try] › opt [permite(Modulo.DISTRIBUIDORES)] |
| 220 | panelAplicacion : PanelAplicacion | nav : Navegador | registrar(Rutas.DIST_ELIMINAR, new EliminarDistribuidorPanel(nav)) | Synchronous | seq [try] › opt [permite(Modulo.DISTRIBUIDORES)] |
| 221 | nav : Navegador | : EliminarDistribuidorPanel | setRuta(ruta) | Synchronous | seq [try] › opt [permite(Modulo.DISTRIBUIDORES)] |
| 222 | nav : Navegador | contenedor : JPanel | add(vista, ruta) | Synchronous | seq [try] › opt [permite(Modulo.DISTRIBUIDORES)] |
| 223 | panelAplicacion : PanelAplicacion | : GenerarChequePanel | «create» GenerarChequePanel(nav) | Synchronous · new | seq [try] › opt [permite(Modulo.DISTRIBUIDORES)] |
| 224 | panelAplicacion : PanelAplicacion | nav : Navegador | registrar(Rutas.DIST_CHEQUES, new GenerarChequePanel(nav)) | Synchronous | seq [try] › opt [permite(Modulo.DISTRIBUIDORES)] |
| 225 | nav : Navegador | : GenerarChequePanel | setRuta(ruta) | Synchronous | seq [try] › opt [permite(Modulo.DISTRIBUIDORES)] |
| 226 | nav : Navegador | contenedor : JPanel | add(vista, ruta) | Synchronous | seq [try] › opt [permite(Modulo.DISTRIBUIDORES)] |
| 227 | panelAplicacion : PanelAplicacion | panelAplicacion : PanelAplicacion | permite(Modulo.CONSULTAS) | Synchronous | seq [try] |
| 228 | panelAplicacion : PanelAplicacion | : Sesion | permite(m) | Synchronous | seq [try] |
| 229 | : Sesion | panelAplicacion : PanelAplicacion | boolean | retorno | seq [try] |
| 230 | panelAplicacion : PanelAplicacion | : GestionConsultasPanel | «create» GestionConsultasPanel(nav) | Synchronous · new | seq [try] › opt [permite(Modulo.CONSULTAS)] |
| 231 | panelAplicacion : PanelAplicacion | nav : Navegador | registrar(Rutas.CONSULTAS, new GestionConsultasPanel(nav)) | Synchronous | seq [try] › opt [permite(Modulo.CONSULTAS)] |
| 232 | nav : Navegador | : GestionConsultasPanel | setRuta(ruta) | Synchronous | seq [try] › opt [permite(Modulo.CONSULTAS)] |
| 233 | nav : Navegador | contenedor : JPanel | add(vista, ruta) | Synchronous | seq [try] › opt [permite(Modulo.CONSULTAS)] |
| 234 | panelAplicacion : PanelAplicacion | : ConsultarClientePanel | «create» ConsultarClientePanel(nav) | Synchronous · new | seq [try] › opt [permite(Modulo.CONSULTAS)] |
| 235 | panelAplicacion : PanelAplicacion | nav : Navegador | registrar(Rutas.CONS_CLIENTES, new ConsultarClientePanel(nav)) | Synchronous | seq [try] › opt [permite(Modulo.CONSULTAS)] |
| 236 | nav : Navegador | : ConsultarClientePanel | setRuta(ruta) | Synchronous | seq [try] › opt [permite(Modulo.CONSULTAS)] |
| 237 | nav : Navegador | contenedor : JPanel | add(vista, ruta) | Synchronous | seq [try] › opt [permite(Modulo.CONSULTAS)] |
| 238 | panelAplicacion : PanelAplicacion | : ConsultarDistribuidorPanel | «create» ConsultarDistribuidorPanel(nav) | Synchronous · new | seq [try] › opt [permite(Modulo.CONSULTAS)] |
| 239 | panelAplicacion : PanelAplicacion | nav : Navegador | registrar(Rutas.CONS_DISTRIBUIDORES, new ConsultarDistribuidorPanel(nav)) | Synchronous | seq [try] › opt [permite(Modulo.CONSULTAS)] |
| 240 | nav : Navegador | : ConsultarDistribuidorPanel | setRuta(ruta) | Synchronous | seq [try] › opt [permite(Modulo.CONSULTAS)] |
| 241 | nav : Navegador | contenedor : JPanel | add(vista, ruta) | Synchronous | seq [try] › opt [permite(Modulo.CONSULTAS)] |
| 242 | panelAplicacion : PanelAplicacion | : ConsultarEmpleadoPanel | «create» ConsultarEmpleadoPanel(nav) | Synchronous · new | seq [try] › opt [permite(Modulo.CONSULTAS)] |
| 243 | panelAplicacion : PanelAplicacion | nav : Navegador | registrar(Rutas.CONS_EMPLEADOS, new ConsultarEmpleadoPanel(nav)) | Synchronous | seq [try] › opt [permite(Modulo.CONSULTAS)] |
| 244 | nav : Navegador | : ConsultarEmpleadoPanel | setRuta(ruta) | Synchronous | seq [try] › opt [permite(Modulo.CONSULTAS)] |
| 245 | nav : Navegador | contenedor : JPanel | add(vista, ruta) | Synchronous | seq [try] › opt [permite(Modulo.CONSULTAS)] |
| 246 | panelAplicacion : PanelAplicacion | panelAplicacion : PanelAplicacion | permite(Modulo.PAGOS) | Synchronous | seq [try] |
| 247 | panelAplicacion : PanelAplicacion | : Sesion | permite(m) | Synchronous | seq [try] |
| 248 | : Sesion | panelAplicacion : PanelAplicacion | boolean | retorno | seq [try] |
| 249 | panelAplicacion : PanelAplicacion | : GestionPagosPanel | «create» GestionPagosPanel(nav) | Synchronous · new | seq [try] › opt [permite(Modulo.PAGOS)] |
| 250 | panelAplicacion : PanelAplicacion | nav : Navegador | registrar(Rutas.PAGOS, new GestionPagosPanel(nav)) | Synchronous | seq [try] › opt [permite(Modulo.PAGOS)] |
| 251 | nav : Navegador | : GestionPagosPanel | setRuta(ruta) | Synchronous | seq [try] › opt [permite(Modulo.PAGOS)] |
| 252 | nav : Navegador | contenedor : JPanel | add(vista, ruta) | Synchronous | seq [try] › opt [permite(Modulo.PAGOS)] |
| 253 | panelAplicacion : PanelAplicacion | : CargarPagoPanel | «create» CargarPagoPanel(nav) | Synchronous · new | seq [try] › opt [permite(Modulo.PAGOS)] |
| 254 | panelAplicacion : PanelAplicacion | nav : Navegador | registrar(Rutas.PAG_CARGAR, new CargarPagoPanel(nav)) | Synchronous | seq [try] › opt [permite(Modulo.PAGOS)] |
| 255 | nav : Navegador | : CargarPagoPanel | setRuta(ruta) | Synchronous | seq [try] › opt [permite(Modulo.PAGOS)] |
| 256 | nav : Navegador | contenedor : JPanel | add(vista, ruta) | Synchronous | seq [try] › opt [permite(Modulo.PAGOS)] |
| 257 | panelAplicacion : PanelAplicacion | : HistorialCobrosPanel | «create» HistorialCobrosPanel(nav) | Synchronous · new | seq [try] › opt [permite(Modulo.PAGOS)] |
| 258 | panelAplicacion : PanelAplicacion | nav : Navegador | registrar(Rutas.PAG_HISTORIAL, new HistorialCobrosPanel(nav)) | Synchronous | seq [try] › opt [permite(Modulo.PAGOS)] |
| 259 | nav : Navegador | : HistorialCobrosPanel | setRuta(ruta) | Synchronous | seq [try] › opt [permite(Modulo.PAGOS)] |
| 260 | nav : Navegador | contenedor : JPanel | add(vista, ruta) | Synchronous | seq [try] › opt [permite(Modulo.PAGOS)] |
| 261 | panelAplicacion : PanelAplicacion | panelAplicacion : PanelAplicacion | permite(Modulo.DOMINIOS) | Synchronous | seq [try] |
| 262 | panelAplicacion : PanelAplicacion | : Sesion | permite(m) | Synchronous | seq [try] |
| 263 | : Sesion | panelAplicacion : PanelAplicacion | boolean | retorno | seq [try] |
| 264 | panelAplicacion : PanelAplicacion | : GestionDominiosPanel | «create» GestionDominiosPanel(nav) | Synchronous · new | seq [try] › opt [permite(Modulo.DOMINIOS)] |
| 265 | panelAplicacion : PanelAplicacion | nav : Navegador | registrar(Rutas.DOMINIOS, new GestionDominiosPanel(nav)) | Synchronous | seq [try] › opt [permite(Modulo.DOMINIOS)] |
| 266 | nav : Navegador | : GestionDominiosPanel | setRuta(ruta) | Synchronous | seq [try] › opt [permite(Modulo.DOMINIOS)] |
| 267 | nav : Navegador | contenedor : JPanel | add(vista, ruta) | Synchronous | seq [try] › opt [permite(Modulo.DOMINIOS)] |
| 268 | panelAplicacion : PanelAplicacion | : SolicitarRegistroDominioPanel | «create» SolicitarRegistroDominioPanel(nav) | Synchronous · new | seq [try] › opt [permite(Modulo.DOMINIOS)] |
| 269 | panelAplicacion : PanelAplicacion | nav : Navegador | registrar(Rutas.DOM_REGISTRO, new SolicitarRegistroDominioPanel(nav)) | Synchronous | seq [try] › opt [permite(Modulo.DOMINIOS)] |
| 270 | nav : Navegador | : SolicitarRegistroDominioPanel | setRuta(ruta) | Synchronous | seq [try] › opt [permite(Modulo.DOMINIOS)] |
| 271 | nav : Navegador | contenedor : JPanel | add(vista, ruta) | Synchronous | seq [try] › opt [permite(Modulo.DOMINIOS)] |
| 272 | panelAplicacion : PanelAplicacion | : TransferirDominioPanel | «create» TransferirDominioPanel(nav) | Synchronous · new | seq [try] › opt [permite(Modulo.DOMINIOS)] |
| 273 | panelAplicacion : PanelAplicacion | nav : Navegador | registrar(Rutas.DOM_TRANSFERIR, new TransferirDominioPanel(nav)) | Synchronous | seq [try] › opt [permite(Modulo.DOMINIOS)] |
| 274 | nav : Navegador | : TransferirDominioPanel | setRuta(ruta) | Synchronous | seq [try] › opt [permite(Modulo.DOMINIOS)] |
| 275 | nav : Navegador | contenedor : JPanel | add(vista, ruta) | Synchronous | seq [try] › opt [permite(Modulo.DOMINIOS)] |
| 276 | panelAplicacion : PanelAplicacion | : SolicitudesDominioPanel | «create» SolicitudesDominioPanel(nav) | Synchronous · new | seq [try] › opt [permite(Modulo.DOMINIOS)] |
| 277 | panelAplicacion : PanelAplicacion | nav : Navegador | registrar(Rutas.DOM_SOLICITUDES, new SolicitudesDominioPanel(nav)) | Synchronous | seq [try] › opt [permite(Modulo.DOMINIOS)] |
| 278 | nav : Navegador | : SolicitudesDominioPanel | setRuta(ruta) | Synchronous | seq [try] › opt [permite(Modulo.DOMINIOS)] |
| 279 | nav : Navegador | contenedor : JPanel | add(vista, ruta) | Synchronous | seq [try] › opt [permite(Modulo.DOMINIOS)] |
| 280 | panelAplicacion : PanelAplicacion | panelAplicacion : PanelAplicacion | permite(Modulo.SOPORTE) | Synchronous | seq [try] |
| 281 | panelAplicacion : PanelAplicacion | : Sesion | permite(m) | Synchronous | seq [try] |
| 282 | : Sesion | panelAplicacion : PanelAplicacion | boolean | retorno | seq [try] |
| 283 | panelAplicacion : PanelAplicacion | : GestionSoportePanel | «create» GestionSoportePanel(nav) | Synchronous · new | seq [try] › opt [permite(Modulo.SOPORTE)] |
| 284 | panelAplicacion : PanelAplicacion | nav : Navegador | registrar(Rutas.SOPORTE, new GestionSoportePanel(nav)) | Synchronous | seq [try] › opt [permite(Modulo.SOPORTE)] |
| 285 | nav : Navegador | : GestionSoportePanel | setRuta(ruta) | Synchronous | seq [try] › opt [permite(Modulo.SOPORTE)] |
| 286 | nav : Navegador | contenedor : JPanel | add(vista, ruta) | Synchronous | seq [try] › opt [permite(Modulo.SOPORTE)] |
| 287 | panelAplicacion : PanelAplicacion | : GenerarTicketPanel | «create» GenerarTicketPanel(nav) | Synchronous · new | seq [try] › opt [permite(Modulo.SOPORTE)] › alt [rol == Rol.CLIENTE] |
| 288 | panelAplicacion : PanelAplicacion | nav : Navegador | registrar(Rutas.TCK_GENERAR, new GenerarTicketPanel(nav)) | Synchronous | seq [try] › opt [permite(Modulo.SOPORTE)] › alt [rol == Rol.CLIENTE] |
| 289 | nav : Navegador | : GenerarTicketPanel | setRuta(ruta) | Synchronous | seq [try] › opt [permite(Modulo.SOPORTE)] › alt [rol == Rol.CLIENTE] |
| 290 | nav : Navegador | contenedor : JPanel | add(vista, ruta) | Synchronous | seq [try] › opt [permite(Modulo.SOPORTE)] › alt [rol == Rol.CLIENTE] |
| 291 | panelAplicacion : PanelAplicacion | : MisTicketsPanel | «create» MisTicketsPanel(nav) | Synchronous · new | seq [try] › opt [permite(Modulo.SOPORTE)] › alt [rol == Rol.CLIENTE] |
| 292 | panelAplicacion : PanelAplicacion | nav : Navegador | registrar(Rutas.TCK_MIS_TICKETS, new MisTicketsPanel(nav)) | Synchronous | seq [try] › opt [permite(Modulo.SOPORTE)] › alt [rol == Rol.CLIENTE] |
| 293 | nav : Navegador | : MisTicketsPanel | setRuta(ruta) | Synchronous | seq [try] › opt [permite(Modulo.SOPORTE)] › alt [rol == Rol.CLIENTE] |
| 294 | nav : Navegador | contenedor : JPanel | add(vista, ruta) | Synchronous | seq [try] › opt [permite(Modulo.SOPORTE)] › alt [rol == Rol.CLIENTE] |
| 295 | panelAplicacion : PanelAplicacion | : ConsultarTicketsPanel | «create» ConsultarTicketsPanel(nav) | Synchronous · new | seq [try] › opt [permite(Modulo.SOPORTE)] › alt [else] |
| 296 | panelAplicacion : PanelAplicacion | nav : Navegador | registrar(Rutas.TCK_CONSULTAR, new ConsultarTicketsPanel(nav)) | Synchronous | seq [try] › opt [permite(Modulo.SOPORTE)] › alt [else] |
| 297 | nav : Navegador | : ConsultarTicketsPanel | setRuta(ruta) | Synchronous | seq [try] › opt [permite(Modulo.SOPORTE)] › alt [else] |
| 298 | nav : Navegador | contenedor : JPanel | add(vista, ruta) | Synchronous | seq [try] › opt [permite(Modulo.SOPORTE)] › alt [else] |
| 299 | panelAplicacion : PanelAplicacion | panelAplicacion : PanelAplicacion | permite(Modulo.MIGRACION) | Synchronous | seq [try] |
| 300 | panelAplicacion : PanelAplicacion | : Sesion | permite(m) | Synchronous | seq [try] |
| 301 | : Sesion | panelAplicacion : PanelAplicacion | boolean | retorno | seq [try] |
| 302 | panelAplicacion : PanelAplicacion | : GestionMigracionPanel | «create» GestionMigracionPanel(nav) | Synchronous · new | seq [try] › opt [permite(Modulo.MIGRACION)] |
| 303 | panelAplicacion : PanelAplicacion | nav : Navegador | registrar(Rutas.MIGRACION, new GestionMigracionPanel(nav)) | Synchronous | seq [try] › opt [permite(Modulo.MIGRACION)] |
| 304 | nav : Navegador | : GestionMigracionPanel | setRuta(ruta) | Synchronous | seq [try] › opt [permite(Modulo.MIGRACION)] |
| 305 | nav : Navegador | contenedor : JPanel | add(vista, ruta) | Synchronous | seq [try] › opt [permite(Modulo.MIGRACION)] |
| 306 | panelAplicacion : PanelAplicacion | : MigrarDatosPanel | «create» MigrarDatosPanel(nav) | Synchronous · new | seq [try] › opt [permite(Modulo.MIGRACION)] |
| 307 | panelAplicacion : PanelAplicacion | nav : Navegador | registrar(Rutas.MIG_MIGRAR, new MigrarDatosPanel(nav)) | Synchronous | seq [try] › opt [permite(Modulo.MIGRACION)] |
| 308 | nav : Navegador | : MigrarDatosPanel | setRuta(ruta) | Synchronous | seq [try] › opt [permite(Modulo.MIGRACION)] |
| 309 | nav : Navegador | contenedor : JPanel | add(vista, ruta) | Synchronous | seq [try] › opt [permite(Modulo.MIGRACION)] |
| 310 | panelAplicacion : PanelAplicacion | : VerificarDatosPanel | «create» VerificarDatosPanel(nav) | Synchronous · new | seq [try] › opt [permite(Modulo.MIGRACION)] |
| 311 | panelAplicacion : PanelAplicacion | nav : Navegador | registrar(Rutas.MIG_VERIFICAR, new VerificarDatosPanel(nav)) | Synchronous | seq [try] › opt [permite(Modulo.MIGRACION)] |
| 312 | nav : Navegador | : VerificarDatosPanel | setRuta(ruta) | Synchronous | seq [try] › opt [permite(Modulo.MIGRACION)] |
| 313 | nav : Navegador | contenedor : JPanel | add(vista, ruta) | Synchronous | seq [try] › opt [permite(Modulo.MIGRACION)] |
| 314 | panelAplicacion : PanelAplicacion | : BarraLateral | «create» BarraLateral(nav, this::cerrarSesion) | Synchronous · new | seq [try] |
| 315 | : BarraLateral | : BarraLateral | super(new BorderLayout()) | Synchronous | seq [try] |
| 316 | : BarraLateral | arriba : JPanel | «create» JPanel() | Synchronous · new | seq [try] |
| 317 | : BarraLateral | : Sesion | permite(m) | Synchronous | seq [try] › loop [m : Modulo.values()] |
| 318 | : Sesion | : BarraLateral | boolean | retorno | seq [try] › loop [m : Modulo.values()] |
| 319 | : BarraLateral | e : ElementoMenu | «create» ElementoMenu(m, () -> nav.ir(Rutas.rutaDe(m))) | Synchronous · new | seq [try] › loop [m : Modulo.values()] › opt [Sesion.permite(m)] |
| 320 | : BarraLateral | arriba : JPanel | add(e) | Synchronous | seq [try] › loop [m : Modulo.values()] › opt [Sesion.permite(m)] |
| 321 | : BarraLateral | : BarraLateral | add(arriba, BorderLayout.NORTH) | Synchronous | seq [try] |
| 322 | : BarraLateral | abajo : JPanel | «create» JPanel(new BorderLayout(0, 10)) | Synchronous · new | seq [try] |
| 323 | : BarraLateral | : Sesion | persona() | Synchronous | seq [try] |
| 324 | : BarraLateral | : Persona | getNombreCompleto() | Synchronous | seq [try] |
| 325 | : BarraLateral | : Sesion | usuario() | Synchronous | seq [try] |
| 326 | : BarraLateral | u : Usuario | getNombreUsuario() | Synchronous | seq [try] |
| 327 | : BarraLateral | : Sesion | rol() | Synchronous | seq [try] |
| 328 | : BarraLateral | : Rol | getEtiqueta() | Synchronous | seq [try] |
| 329 | : BarraLateral | salir : JButton | «create» JButton("Cerrar sesión") | Synchronous · new | seq [try] |
| 330 | : BarraLateral | salir : JButton | addActionListener(e -> alCerrarSesion.run()) | Synchronous | seq [try] |
| 331 | : BarraLateral | abajo : JPanel | add(salir, BorderLayout.SOUTH) | Synchronous | seq [try] |
| 332 | : BarraLateral | : BarraLateral | add(abajo, BorderLayout.SOUTH) | Synchronous | seq [try] |
| 333 | : BarraLateral | nav : Navegador | alCambiar(v -> marcar(Rutas.moduloDe(v.getRuta()))) | Synchronous | seq [try] |
| 334 | panelAplicacion : PanelAplicacion | panelAplicacion : PanelAplicacion | add(new BarraLateral(nav, this::cerrarSesion), BorderLayout.WEST) | Synchronous | seq [try] |
| 335 | panelAplicacion : PanelAplicacion | centro : JPanel | «create» JPanel(new BorderLayout()) | Synchronous · new | seq [try] |
| 336 | panelAplicacion : PanelAplicacion | : BarraSuperior | «create» BarraSuperior(nav) | Synchronous · new | seq [try] |
| 337 | : BarraSuperior | : BarraSuperior | super(new BorderLayout()) | Synchronous | seq [try] |
| 338 | : BarraSuperior | : Sesion | rol() | Synchronous | seq [try] |
| 339 | : BarraSuperior | : Rol | getEtiqueta() | Synchronous | seq [try] |
| 340 | : BarraSuperior | : Sesion | persona() | Synchronous | seq [try] |
| 341 | : BarraSuperior | : Persona | getNombreCompleto() | Synchronous | seq [try] |
| 342 | : BarraSuperior | nav : Navegador | alCambiar(v -> { … migas.setText(…) }) | Synchronous | seq [try] |
| 343 | panelAplicacion : PanelAplicacion | centro : JPanel | add(new BarraSuperior(nav), BorderLayout.NORTH) | Synchronous | seq [try] |
| 344 | panelAplicacion : PanelAplicacion | nav : Navegador | getContenedor() | Synchronous | seq [try] |
| 345 | nav : Navegador | panelAplicacion : PanelAplicacion | contenedor: JPanel | retorno | seq [try] |
| 346 | panelAplicacion : PanelAplicacion | centro : JPanel | add(nav.getContenedor(), BorderLayout.CENTER) | Synchronous | seq [try] |
| 347 | panelAplicacion : PanelAplicacion | panelAplicacion : PanelAplicacion | add(centro, BorderLayout.CENTER) | Synchronous | seq [try] |
| 348 | panelAplicacion : PanelAplicacion | nav : Navegador | ir(Rutas.INICIO) | Synchronous | seq [try] |
| 349 | nav : Navegador | : PanelInicio | alMostrar() | Synchronous | seq [try] |
| 350 | : PanelInicio | : Sesion | rol() | Synchronous | seq [try] |
| 351 | : PanelInicio | : Sesion | persona() | Synchronous | seq [try] |
| 352 | nav : Navegador | nav : Navegador | tarjetas.show(contenedor, ruta) | Synchronous | seq [try] |
| 353 | nav : Navegador | : BarraLateral | marcar(Rutas.moduloDe(v.getRuta())) | Synchronous | seq [try] › loop [o : oyentes] |
| 354 | : BarraLateral | e : ElementoMenu | setActivo(m == activo) | Synchronous | seq [try] › loop [o : oyentes] › loop [(m, e) : elementos] |
| 355 | nav : Navegador | : BarraSuperior | migas.setText(…) | Synchronous | seq [try] › loop [o : oyentes] |
| 356 | ventana : VentanaPrincipal | contenedor : JPanel | add(panelAplicacion, TARJETA_APLICACION) | Synchronous | seq [try] |
| 357 | ventana : VentanaPrincipal | ventana : VentanaPrincipal | raiz.show(contenedor, TARJETA_APLICACION) | Synchronous | seq [try] |
| 358 | ventana : VentanaPrincipal | contenedor : JPanel | revalidate() | Synchronous | seq [try] |
| 359 | ventana : VentanaPrincipal | : Sesion | persona() | Synchronous | seq [try] |
| 360 | : Sesion | ventana : VentanaPrincipal | Persona | retorno | seq [try] |
| 361 | ventana : VentanaPrincipal | : Persona | getNombreCompleto() | Synchronous | seq [try] |
| 362 | ventana : VentanaPrincipal | : Sesion | rol() | Synchronous | seq [try] |
| 363 | : Sesion | ventana : VentanaPrincipal | Rol | retorno | seq [try] |
| 364 | ventana : VentanaPrincipal | : Rol | getEtiqueta() | Synchronous | seq [try] |
| 365 | ventana : VentanaPrincipal | ventana : VentanaPrincipal | setTitle("ChibchaWeb · " + Sesion.persona().getNombreCompleto() + " (" + Sesion.rol().getEtiqueta() + ")") | Synchronous | seq [try] |
| 366 | login : IniciarSesionPanel | clave : CampoClave | setText("") | Synchronous | alt [catch (ExcepcionNegocio ex)] FE-1 |
| 367 | login : IniciarSesionPanel | clave : CampoClave | marcarError(true) | Synchronous | alt [catch (ExcepcionNegocio ex)] FE-1 |
| 368 | login : IniciarSesionPanel | ex : ExcepcionNegocio | getMessage() | Synchronous | alt [catch (ExcepcionNegocio ex)] FE-1 |
| 369 | login : IniciarSesionPanel | : Mensajes | error(this, "Credenciales inválidas", ex.getMessage()) | Synchronous | alt [catch (ExcepcionNegocio ex)] FE-1 |
| 370 | login : IniciarSesionPanel | ex : ExcepcionBaseDatos | getMessage() | Synchronous | alt [catch (ExcepcionBaseDatos ex)] FE-2 |
| 371 | login : IniciarSesionPanel | : Mensajes | errorBaseDatos(this, ex.getMessage()) | Synchronous | alt [catch (ExcepcionBaseDatos ex)] FE-2 |

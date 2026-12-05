<!-- Generado por scripts/ea_export.py desde Nuevo_Modelado_and-CL_05_12_2026_v17.qea. NO EDITAR A MANO: se regenera desde el modelo. -->


# DS-ACC-001 Cargar Interfaz

- **ID estable:** `DS-ACC-001` · **ea_guid:** `{BF18D5EB-0725-4C30-9AB0-BDCAB4A0898B}`
- **Caso de uso:** CU-ACC-001 Cargar Interfaz

DS-ACC-001 («Iniciar aplicación»): App.main hasta ventana.setVisible(true). Fuente: App.java, VentanaPrincipal.java, PanelAcceso.java y sus pantallas, CargarInterfazControlador.java, CargarInterfaz.java.

## Lifelines

| # | Lifeline | Tipo | Estereotipo | Clasificador | Nota |
|---|---|---|---|---|---|
| 1 | Usuario | Actor |  | Usuario | Persona que abre la aplicación. |
| 2 |  | Sequence |  | App | Clase App (composition root): métodos estáticos main y componerServicios. |
| 3 |  | Sequence | boundary | ManejadorErroresInesperados | Clase con métodos estáticos. |
| 4 |  | Sequence | boundary | JOptionPane | Clase de Swing (métodos estáticos). |
| 5 |  | Sequence |  | System | java.lang.System (métodos estáticos). |
| 6 | catalogosJpa | Sequence |  | RepositoriosCatalogoJpa | RepositoriosCatalogoJpa catalogosJpa = new RepositoriosCatalogoJpa(fabrica). |
| 7 |  | Sequence |  | IRepositorioTiposIdentificacion | Objeto lambda que devuelve catalogosJpa.tiposIdentificacion() (RepositoriosCatalogoJpa); no tiene clase propia, por eso no tiene «create»: llega como valor de r |
| 8 |  | Sequence |  | IRepositorioFranquicias | Objeto lambda que devuelve catalogosJpa.franquicias() (RepositoriosCatalogoJpa); no tiene clase propia, por eso no tiene «create»: llega como valor de retorno. |
| 9 |  | Sequence |  | IRepositorioPlanesHosting | Objeto lambda que devuelve catalogosJpa.planes() (RepositoriosCatalogoJpa); no tiene clase propia, por eso no tiene «create»: llega como valor de retorno. |
| 10 |  | Sequence |  | IRepositorioPeriodosPago | Objeto lambda que devuelve catalogosJpa.periodos() (RepositoriosCatalogoJpa); no tiene clase propia, por eso no tiene «create»: llega como valor de retorno. |
| 11 | catalogos | Sequence | control | CatalogosPerfil | CatalogosPerfil catalogos (record con los Repository de los catálogos). |
| 12 | personasJpa | Sequence |  | RepositorioPersonasJpa | IRepositorioPersonas personasJpa = new RepositorioPersonasJpa(fabrica). |
| 13 | usuariosJpa | Sequence |  | RepositorioUsuariosJpa | IRepositorioUsuarios usuariosJpa = new RepositorioUsuariosJpa(fabrica). |
| 14 | personas | Sequence |  | PersonasConEspejoGui | IRepositorioPersonas personas = new PersonasConEspejoGui(personasJpa, gui.personas()). |
| 15 | usuarios | Sequence |  | UsuariosEnTransicion | UsuariosEnTransicion usuarios = new UsuariosEnTransicion(usuariosJpa, gui.usuarios(), almacen). |
| 16 | parametros | Sequence |  | RepositorioParametrosJpa | IRepositorioParametros parametros = new RepositorioParametrosJpa(fabrica). |
| 17 | reloj | Sequence |  | RelojDelSistema | RelojDelSistema reloj = new RelojDelSistema(). |
| 18 | franquicia | Sequence |  | AdaptadorFranquiciaSimulada | PasarelaPagoSimulada franquicia = new PasarelaPagoSimulada(). |
| 19 | verificarTarjeta | Sequence | control | ServicioValidarDatos | VerificarTarjeta verificarTarjeta = new VerificarTarjeta(franquicia, reloj). |
| 20 | validarEnLaGui | Sequence | control | ServicioValidarDatos | ValidarDatos validarEnLaGui = new ValidarDatos(gui.catalogos(), gui.personas(), gui.usuarios(), verificarTarjeta): ACC-005 desde las pantallas aún simuladas y d |
| 21 | ensamblador | Sequence | control | EnsambladorPersona | Campo ensamblador de ValidarDatos (validarEnLaGui): otro objeto, distinto del de validarRegistro. |
| 22 | validarRegistro | Sequence | control | ServicioValidarDatos | ValidarDatos validarRegistro = new ValidarDatos(catalogos, personas, usuarios, verificarTarjeta): ACC-005 incluido por ACC-004 (valida contra PostgreSQL). |
| 23 | ensamblador | Sequence | control | EnsambladorPersona | Campo ensamblador de ValidarDatos (validarRegistro). |
| 24 | iniciarSesion | Sequence | control | ServicioIniciarSesion | IniciarSesion iniciarSesion = new IniciarSesion(usuarios, personas, parametros, reloj). |
| 25 | correo | Sequence |  | BandejaCorreoSimulada | BandejaCorreoSimulada correo = new BandejaCorreoSimulada(). |
| 26 |  | Sequence |  | GeneradorCodigoAleatorio | new GeneradorCodigoAleatorio(), argumento de EnviarCodigoVerificacion (campo generador). |
| 27 | enviarCodigo | Sequence | control | ServicioAutenticacionEnDosPasos | EnviarCodigoVerificacion enviarCodigo = new EnviarCodigoVerificacion(parametros, reloj, new GeneradorCodigoAleatorio(), correo). |
| 28 | verificarCodigo | Sequence | control | ServicioAutenticacionEnDosPasos | VerificarCodigo verificarCodigo = new VerificarCodigo(parametros, reloj). |
| 29 | bandeja | Sequence | boundary | PuertoBandejaCorreo | PuertoBandejaCorreo bandeja = destinatario -> correo.ultimoPara(destinatario).map(…): lambda de App.componerServicios; no tiene clase propia, por eso no tiene « |
| 30 | verificaciones | Sequence | boundary | VerificacionesRecientes | VerificacionesRecientes verificaciones = new VerificacionesRecientes(). |
| 31 |  | Sequence |  | RepositorioRolesJpa | new RepositorioRolesJpa(fabrica), argumento roles de CrearPerfilCliente. |
| 32 |  | Sequence |  | GeneradorSalAleatoria | new GeneradorSalAleatoria(), argumento generadorSal de CrearPerfilCliente. |
| 33 | crearPerfil | Sequence | control | ServicioCrearPerfil | CrearPerfilCliente crearPerfil = new CrearPerfilCliente(validarRegistro, catalogos, personas, new RepositorioRolesJpa(fabrica), parametros, new GeneradorSalAlea |
| 34 | ensamblador | Sequence | control | EnsambladorPersona | Campo ensamblador de CrearPerfilCliente (crearPerfil): otro objeto, distinto del de ValidarDatos. |
| 35 | validarRegistroCliente | Sequence | control | ServicioCrearPerfil | ValidarRegistroCliente validarRegistroCliente = new ValidarRegistroCliente(validarRegistro). |
| 36 |  | Sequence |  | GeneradorEnlaceAleatorio | new GeneradorEnlaceAleatorio(), argumento de SolicitarRecuperacion (campo generador). |
| 37 | solicitarRecuperacion | Sequence | control | ServicioRecuperarContrasena | SolicitarRecuperacion solicitarRecuperacion = new SolicitarRecuperacion(usuarios, personas, parametros, reloj, new GeneradorEnlaceAleatorio(), correo): ACC-003. |
| 38 |  | Sequence |  | GeneradorSalAleatoria | new GeneradorSalAleatoria(), argumento de ModificarPerfilCliente (campo generadorSal). |
| 39 | modificarPerfil | Sequence | control | ServicioModificarPerfilCliente | ModificarPerfilCliente modificarPerfil = new ModificarPerfilCliente(usuariosJpa, personasJpa, catalogos, validarRegistro, new GeneradorSalAleatoria()): CLI-002. |
| 40 |  | Sequence |  | GeneradorSalAleatoria | new GeneradorSalAleatoria(), argumento de RestablecerCredencial (campo generadorSal): otro objeto, distinto del de CrearPerfilCliente. |
| 41 | restablecerCredencial | Sequence | control | ServicioRecuperarContrasena | RestablecerCredencial restablecerCredencial = new RestablecerCredencial(usuarios, reloj, new GeneradorSalAleatoria()): ACC-003. |
| 42 | simulados | Sequence | boundary | ServiciosSimulados | new ServiciosSimulados(), primer argumento de ServiciosConCasosDeUso. |
| 43 |  | Sequence | boundary | ValidarDatosControlador | new ValidarDatosControlador(validarEnLaGui), argumento validarDatos de ServiciosConCasosDeUso. |
| 44 |  | Sequence | boundary | ServicioPerfiles | new ServicioPerfiles() de la lambda validarEnPantalla -> new ModificarPerfilClienteControlador(…) (campo espejoGui). |
| 45 |  | Sequence | boundary | ModificarPerfilClienteControlador | Lo ejemplifica la lambda validarEnPantalla -> new ModificarPerfilClienteControlador(modificarPerfil, validarEnPantalla, new ServicioPerfiles()) cuando el constr |
| 46 |  | Sequence | boundary | SesionSimulada | new SesionSimulada(), argumento de IniciarSesionControlador (campo sesionGui). |
| 47 |  | Sequence | boundary | IniciarSesionControlador | new IniciarSesionControlador(iniciarSesion, new SesionSimulada()), argumento de ServiciosConCasosDeUso; IniciarSesionPanel lo guarda en su campo servicio. |
| 48 | roles | Sequence |  | RepositorioRolesJpa | new RepositorioRolesJpa(fabrica), argumento de CargarInterfaz. |
| 49 | cargarInterfaz | Sequence | control | ServicioCargarInterfaz | Interactor de CU-ACC-001. |
| 50 | cargarInterfazControlador | Sequence | boundary | CargarInterfazControlador | Implementa PuertoCargarInterfaz; ServiciosConCasosDeUso lo guarda en su campo cargarInterfaz. |
| 51 | servicios | Sequence | boundary | ServiciosConCasosDeUso | ServiciosPresentacion servicios: lo devuelve App.componerServicios(). |
| 52 |  | Sequence | boundary | SwingUtilities | Clase de Swing (métodos estáticos). |
| 53 |  | Sequence | boundary | Tema | Clase con métodos estáticos. |
| 54 | ventana | Sequence | boundary | VentanaPrincipal | JFrame principal de la aplicación. |
| 55 | contenedor | Sequence | boundary | JPanel | Campo contenedor de VentanaPrincipal (CardLayout raiz). |
| 56 | panelAcceso | Sequence | boundary | PanelAcceso | Campo panelAcceso de VentanaPrincipal. |
| 57 |  | Sequence | boundary | Sesion | controlador.simulado.servicio.Sesion: sesión de la GUI (métodos estáticos). |
| 58 |  | Sequence | control | LectorParametros | Clase con métodos estáticos (paquete de los casos de uso). |
| 59 |  | Sequence | entity | ParametroSistema | Cada ParametroSistema lo ejemplifica RepositorioParametrosJpa.buscarPorCodigo (Hibernate lee ParametroSistemaJpa y MapeadorJpa.parametro crea el objeto del domi |
| 60 | e | Sequence | entity | CatalogoIncompleto | Se lanza en una sola de sus ramas (cada «create» está en una rama excluyente); CargarInterfaz.ejecutar la atrapa como e. |
| 61 | r | Sequence | control | ResultadoCargaInterfaz | Record que devuelve CargarInterfaz.ejecutar(); cada «create» está en una rama excluyente. |
| 62 | e | Sequence | boundary | ExcepcionBaseDatos | La lanza CargarInterfazControlador; VentanaPrincipal la atrapa como e. |
| 63 | e | Sequence | boundary | ExcepcionNegocio | La lanza CargarInterfazControlador; VentanaPrincipal la atrapa como e. |
| 64 |  | Sequence | boundary | Mensajes | Clase con métodos estáticos (diálogos). |
| 65 | contenido | Sequence | boundary | JPanel | Campo contenido de PanelAcceso (CardLayout tarjetas). |
| 66 | login | Sequence | boundary | IniciarSesionPanel | Campo login de PanelAcceso. |
| 67 | registro | Sequence | boundary | CrearPerfilPanel | Campo registro de PanelAcceso. |
| 68 | recuperar | Sequence | boundary | RecuperarContrasenaPanel | Campo recuperar de PanelAcceso. |
| 69 |  | Sequence | boundary | InicioAccesoPanel | new InicioAccesoPanel(this): pantalla de opciones de acceso (sin variable en el código). |
| 70 | tarjeta | Sequence | boundary | PanelTarjeta | Campo tarjeta de MarcoAcceso (clase anónima de PanelTarjeta). |
| 71 | usuario | Sequence | boundary | CampoTexto | Campo usuario de IniciarSesionPanel. |
| 72 | clave | Sequence | boundary | CampoClave | Campo clave de IniciarSesionPanel. |
| 73 | mostrar | Sequence | boundary | JCheckBox | Campo mostrar de IniciarSesionPanel. |
| 74 | f | Sequence | boundary | FormularioBuilder | Variable local del constructor de IniciarSesionPanel. |
| 75 | panel | Sequence | boundary | JPanel | Campo panel de FormularioBuilder (GridBagLayout). |
| 76 | ingresar | Sequence | boundary | Boton | Botón «Ingresar» de IniciarSesionPanel (variable local). |
| 77 | cancelar | Sequence | boundary | Boton | Botón «Cancelar» de IniciarSesionPanel (variable local). |
| 78 | olvido | Sequence | boundary | Boton | Botón «¿Olvidó su contraseña?» de IniciarSesionPanel (variable local). |
| 79 | pie | Sequence | boundary | JPanel | Variable local del constructor. |
| 80 |  | Sequence | boundary | Componentes | Clase con métodos estáticos. |
| 81 | p | Sequence | boundary | JPanel | Fila de botones que devuelve Componentes.filaBotones (cancelar, ingresar). |
| 82 | servicio | Sequence | boundary | CrearPerfilControlador | Campo servicio (PuertoCrearPerfil) de CrearPerfilPanel; lo ejemplifica el Supplier crearPerfil de App.componerServicios al llamar ServiciosConCasosDeUso.crearPe |
| 83 | catalogos | Sequence | boundary | AlmacenSimulado | PuertoCatalogos que recibe FormularioPerfil (ServiciosSimulados.catalogos() devuelve new AlmacenSimulado()). |
| 84 | formulario | Sequence | boundary | FormularioPerfil | Campo formulario de CrearPerfilPanel. |
| 85 | identificacion | Sequence | boundary | CampoTexto | Campo identificacion de FormularioPerfil. |
| 86 | nombre | Sequence | boundary | CampoTexto | Campo nombre de FormularioPerfil. |
| 87 | telefono | Sequence | boundary | CampoTexto | Campo telefono de FormularioPerfil. |
| 88 | correo | Sequence | boundary | CampoTexto | Campo correo de FormularioPerfil. |
| 89 | direccion | Sequence | boundary | CampoTexto | Campo direccion de FormularioPerfil. |
| 90 | ciudad | Sequence | boundary | CampoTexto | Campo ciudad de FormularioPerfil. |
| 91 | departamento | Sequence | boundary | CampoTexto | Campo departamento de FormularioPerfil. |
| 92 | pais | Sequence | boundary | CampoTexto | Campo pais de FormularioPerfil. |
| 93 | codigoPostal | Sequence | boundary | CampoTexto | Campo codigoPostal de FormularioPerfil. |
| 94 | usuario | Sequence | boundary | CampoTexto | Campo usuario de FormularioPerfil. |
| 95 | codigoEmpleado | Sequence | boundary | CampoTexto | Campo codigoEmpleado de FormularioPerfil. |
| 96 | codigoDistribuidor | Sequence | boundary | CampoTexto | Campo codigoDistribuidor de FormularioPerfil. |
| 97 | actualizarTarjeta | Sequence | boundary | JCheckBox | Campo actualizarTarjeta de FormularioPerfil. |
| 98 | numeroTarjeta | Sequence | boundary | CampoTexto | Campo numeroTarjeta de FormularioPerfil. |
| 99 | titular | Sequence | boundary | CampoTexto | Campo titular de FormularioPerfil. |
| 100 | cvv | Sequence | boundary | CampoClave | Campo cvv de FormularioPerfil. |
| 101 | tipoId | Sequence | boundary | JComboBox | Campo tipoId de FormularioPerfil (Componentes.combo). |
| 102 | area | Sequence | boundary | JComboBox | Campo area de FormularioPerfil (Componentes.combo). |
| 103 | nivel | Sequence | boundary | JComboBox | Campo nivel de FormularioPerfil (Componentes.combo). |
| 104 | plan | Sequence | boundary | JComboBox | Campo plan de FormularioPerfil (Componentes.combo). |
| 105 | periodo | Sequence | boundary | JComboBox | Campo periodo de FormularioPerfil (Componentes.combo). |
| 106 | franquicia | Sequence | boundary | JComboBox | Campo franquicia de FormularioPerfil (Componentes.combo). |
| 107 | mes | Sequence | boundary | JComboBox | Campo mes de FormularioPerfil (Componentes.combo). |
| 108 | anio | Sequence | boundary | JComboBox | Campo anio de FormularioPerfil (Componentes.combo). |
| 109 | clave | Sequence | boundary | CampoClave | Campo clave de FormularioPerfil. |
| 110 | confirmacion | Sequence | boundary | CampoClave | Campo confirmacion de FormularioPerfil. |
| 111 | f | Sequence | boundary | FormularioBuilder | Variable local de FormularioPerfil.construir. |
| 112 | panel | Sequence | boundary | JPanel | Campo panel de FormularioBuilder (GridBagLayout). |
| 113 | venc | Sequence | boundary | JPanel | Variable local de FormularioPerfil.construir (mes y año). |
| 114 |  | Sequence | boundary | EncabezadoVista | new EncabezadoVista(...) en CrearPerfilPanel (sin variable). |
| 115 | textos | Sequence | boundary | JPanel | Variable local del constructor de EncabezadoVista. |
| 116 | volver | Sequence | boundary | Boton | Botón «← Volver» de EncabezadoVista (variable local). |
| 117 | tarjeta | Sequence | boundary | PanelTarjeta | Variable local del constructor de CrearPerfilPanel. |
| 118 |  | Sequence | boundary | PanelDesplazable | new PanelDesplazable(contenido) en Componentes.desplazable. |
| 119 | desplazamiento | Sequence | boundary | JScrollPane | Campo desplazamiento de CrearPerfilPanel (variable s en Componentes.desplazable). |
| 120 | confirmar | Sequence | boundary | Boton | Botón «Confirmar» de CrearPerfilPanel (variable local). |
| 121 | cancelar | Sequence | boundary | Boton | Botón «Cancelar» de CrearPerfilPanel (variable local). |
| 122 | p | Sequence | boundary | JPanel | Fila de botones que devuelve Componentes.filaBotones (cancelar, confirmar). |
| 123 | tarjeta | Sequence | boundary | PanelTarjeta | Campo tarjeta de MarcoAcceso (clase anónima de PanelTarjeta). |
| 124 | contenedor | Sequence | boundary | JPanel | Campo contenedor de RecuperarContrasenaPanel (CardLayout pasos). |
| 125 | cuenta | Sequence | boundary | CampoTexto | Campo cuenta de RecuperarContrasenaPanel. |
| 126 | nueva | Sequence | boundary | CampoClave | Campo nueva de RecuperarContrasenaPanel. |
| 127 | confirmar | Sequence | boundary | CampoClave | Campo confirmar de RecuperarContrasenaPanel. |
| 128 | servicio | Sequence | boundary | RecuperarContrasenaControlador | Campo servicio (PuertoRecuperarContrasena); lo ejemplifica el Supplier recuperarContrasena de App.componerServicios. |
| 129 | p | Sequence | boundary | JPanel | Variable local de pasoSolicitar(). |
| 130 | f | Sequence | boundary | FormularioBuilder | Variable local de pasoSolicitar(). |
| 131 | panel | Sequence | boundary | JPanel | Campo panel de FormularioBuilder. |
| 132 |  | Sequence | boundary | Boton | new Boton("Cancelar", …) en pasoSolicitar() (sin variable). |
| 133 |  | Sequence | boundary | Boton | new Boton("Enviar", …) en pasoSolicitar() (sin variable). |
| 134 | p | Sequence | boundary | JPanel | Fila de botones de Componentes.filaBotones en pasoSolicitar(). |
| 135 | p | Sequence | boundary | JPanel | Variable local de pasoEnlace(). |
| 136 |  | Sequence | boundary | Boton | new Boton("Cancelar", …) en pasoEnlace() (sin variable). |
| 137 |  | Sequence | boundary | Boton | new Boton("Abrir enlace de recuperación", …) en pasoEnlace() (sin variable). |
| 138 | p | Sequence | boundary | JPanel | Fila de botones de Componentes.filaBotones en pasoEnlace(). |
| 139 | p | Sequence | boundary | JPanel | Variable local de pasoNueva(). |
| 140 | f | Sequence | boundary | FormularioBuilder | Variable local de pasoNueva(). |
| 141 | panel | Sequence | boundary | JPanel | Campo panel de FormularioBuilder. |
| 142 |  | Sequence | boundary | Boton | new Boton("Cancelar", …) en pasoNueva() (sin variable). |
| 143 |  | Sequence | boundary | Boton | new Boton("Guardar", …) en pasoNueva() (sin variable). |
| 144 | p | Sequence | boundary | JPanel | Fila de botones de Componentes.filaBotones en pasoNueva(). |
| 145 | cuerpo | Sequence | boundary | JPanel | Variable local del constructor. |
| 146 | tarjeta | Sequence | boundary | PanelTarjeta | Campo tarjeta de MarcoAcceso (clase anónima de PanelTarjeta). |
| 147 | cuerpo | Sequence | boundary | JPanel | Variable local del constructor. |
| 148 | ingresar | Sequence | boundary | Boton | Botón «Iniciar sesión» de InicioAccesoPanel (variable local). |
| 149 | crear | Sequence | boundary | Boton | Botón «Crear perfil de cliente» de InicioAccesoPanel (variable local). |
| 150 | recuperar | Sequence | boundary | Boton | Botón «¿Olvidó su contraseña? Recuperarla» de InicioAccesoPanel (variable local). |
| 151 |  | Sequence |  | Integer | java.lang.Integer (métodos estáticos). |

## Referencias (ref)

- ACC-002 Iniciar Sesion

## Fragmentos combinados

- **Boundary try**  — App.main(): try { servicios = componerServicios(); } catch (PersistenceException | ErrorAccesoDatos e) { … } catch (RuntimeException e) { … }
- **alt** [catch (PersistenceException | ErrorAccesoDatos e)] | [catch (RuntimeException e)] — 
- **loop** [b : botones] — 
- **opt** [modo.esDistribuidor()] — 
- **opt** [modo.esEmpleado()] — 
- **opt** [modo.esDistribuidor()] — 
- **opt** [modo.esCliente()] — 
- **alt** [temporal] | [else] — fila : JPanel y el Boton «Generar» se ejemplifican solo en CREAR_EMPLEADO y CREAR_DISTRIBUIDOR (EMP-002, DIST-002).
- **opt** [modo.esCliente()] — 
- **opt** [modo == Modo.EDICION_CLIENTE] — 
- **loop** [c : new JComponent[]{franquicia, numeroTarjeta, titular, mes, anio, cvv}] — 
- **opt** [alVolver != null] — 
- **loop** [b : botones] — 
- **loop** [b : botones] — 
- **loop** [b : botones] — 
- **loop** [b : botones] — 
- **loop** [b : new Boton[]{ingresar, crear, recuperar}] — 
- **alt** [Sesion.activa()] | [else] — 
- **Boundary try**  — VentanaPrincipal.cargarInterfaz(): try { servicios.cargarInterfaz().cargarInterfaz(); return true; } catch (ExcepcionBaseDatos e) … catch (ExcepcionNegocio e) … catch (RuntimeException e) …; return false.
- **Boundary try**  — CargarInterfaz.ejecutar(): try / catch (CatalogoIncompleto) / catch (ErrorAccesoDatos). ErrorAccesoDatos la lanza AccesoJpa dentro de buscarPorCodigo cuando falla la base de datos.
- **loop** [codigo : PARAMETROS_NUMERICOS] — MAX_INTENTOS_SESION, MAX_ENVIOS_CODIGO, MAX_INTENTOS_CODIGO, VIGENCIA_TOKEN_MINUTOS.
- **alt** [Optional vacío] | [else] — 
- **Boundary try**  — ParametroSistema.comoEntero(): try / catch (NumberFormatException e).
- **opt** [catch (NumberFormatException e)] — 
- **opt** [LectorParametros.entero(parametros, codigo) <= 0] — 
- **alt** [Optional vacío] | [else] — 
- **opt** [roles.buscarPorCodigo(rolCliente).isEmpty()] — 
- **alt** [catch (CatalogoIncompleto e)  FE-1] | [catch (ErrorAccesoDatos e)  FE-2] — 
- **alt** [r.codigo() == CodigoCargaInterfaz.ERROR_CONEXION_BD] | [r.codigo() == CodigoCargaInterfaz.DATOS_INICIALES_INCOMPLETOS] — 
- **alt** [catch (ExcepcionBaseDatos e)  FE-2] | [catch (ExcepcionNegocio e)  FE-1] | [catch (RuntimeException e)] — 
- **alt** [!ventana.cargarInterfaz()] | [else] — DA-ACC-001: «¿Datos iniciales completos?» No → cerrar la aplicación; Sí → «Mostrar opciones de acceso».

## Mensajes

| # | Desde | Hacia | Mensaje | Tipo | Fragmento(s) |
|---|---|---|---|---|---|
| 1 | Usuario | : App | main(args) | Synchronous |  |
| 2 | : App | : ManejadorErroresInesperados | instalar() | Synchronous |  |
| 3 | : App | : App | componerServicios() | Synchronous | Boundary try |
| 4 | : App | : App | componerServicios(UnidadPersistencia.crear(ESQUEMA, GENERACION_ESQUEMA)) | Synchronous | Boundary try |
| 5 | : App | catalogosJpa : RepositoriosCatalogoJpa | «create» RepositoriosCatalogoJpa(fabrica) | Synchronous · new | Boundary try |
| 6 | : App | catalogosJpa : RepositoriosCatalogoJpa | tiposIdentificacion() | Synchronous | Boundary try |
| 7 | catalogosJpa : RepositoriosCatalogoJpa | : App | tiposIdentificacion: IRepositorioTiposIdentificacion | retorno | Boundary try |
| 8 | : App | catalogosJpa : RepositoriosCatalogoJpa | franquicias() | Synchronous | Boundary try |
| 9 | catalogosJpa : RepositoriosCatalogoJpa | : App | franquicias: IRepositorioFranquicias | retorno | Boundary try |
| 10 | : App | catalogosJpa : RepositoriosCatalogoJpa | planes() | Synchronous | Boundary try |
| 11 | catalogosJpa : RepositoriosCatalogoJpa | : App | planes: IRepositorioPlanesHosting | retorno | Boundary try |
| 12 | : App | catalogosJpa : RepositoriosCatalogoJpa | periodos() | Synchronous | Boundary try |
| 13 | catalogosJpa : RepositoriosCatalogoJpa | : App | periodos: IRepositorioPeriodosPago | retorno | Boundary try |
| 14 | : App | catalogos : CatalogosPerfil | «create» CatalogosPerfil(catalogosJpa.tiposIdentificacion(), catalogosJpa.franquicias(), …, catalogosJpa.periodos()) | Synchronous · new | Boundary try |
| 15 | : App | personasJpa : RepositorioPersonasJpa | «create» RepositorioPersonasJpa(fabrica) | Synchronous · new | Boundary try |
| 16 | : App | usuariosJpa : RepositorioUsuariosJpa | «create» RepositorioUsuariosJpa(fabrica) | Synchronous · new | Boundary try |
| 17 | : App | personas : PersonasConEspejoGui | «create» PersonasConEspejoGui(personasJpa, gui.personas()) | Synchronous · new | Boundary try |
| 18 | : App | usuarios : UsuariosEnTransicion | «create» UsuariosEnTransicion(usuariosJpa, gui.usuarios(), almacen) | Synchronous · new | Boundary try |
| 19 | : App | parametros : RepositorioParametrosJpa | «create» RepositorioParametrosJpa(fabrica) | Synchronous · new | Boundary try |
| 20 | : App | reloj : RelojDelSistema | «create» RelojDelSistema() | Synchronous · new | Boundary try |
| 21 | : App | franquicia : AdaptadorFranquiciaSimulada | «create» AdaptadorFranquiciaSimulada() | Synchronous · new | Boundary try |
| 22 | : App | verificarTarjeta : ServicioValidarDatos | «create» ServicioValidarDatos(franquicia, reloj) | Synchronous · new | Boundary try |
| 23 | : App | validarEnLaGui : ServicioValidarDatos | «create» ServicioValidarDatos(gui.catalogos(), gui.personas(), gui.usuarios(), verificarTarjeta) | Synchronous · new | Boundary try |
| 24 | validarEnLaGui : ServicioValidarDatos | ensamblador : EnsambladorPersona | «create» EnsambladorPersona(Objects.requireNonNull(catalogos, "catalogos"), personas) | Synchronous · new | Boundary try |
| 25 | : App | validarRegistro : ServicioValidarDatos | «create» ServicioValidarDatos(catalogos, personas, usuarios, verificarTarjeta) | Synchronous · new | Boundary try |
| 26 | validarRegistro : ServicioValidarDatos | ensamblador : EnsambladorPersona | «create» EnsambladorPersona(Objects.requireNonNull(catalogos, "catalogos"), personas) | Synchronous · new | Boundary try |
| 27 | : App | iniciarSesion : ServicioIniciarSesion | «create» ServicioIniciarSesion(usuarios, personas, parametros, reloj) | Synchronous · new | Boundary try |
| 28 | : App | correo : BandejaCorreoSimulada | «create» BandejaCorreoSimulada() | Synchronous · new | Boundary try |
| 29 | : App | : GeneradorCodigoAleatorio | «create» GeneradorCodigoAleatorio() | Synchronous · new | Boundary try |
| 30 | : App | enviarCodigo : ServicioAutenticacionEnDosPasos | «create» ServicioAutenticacionEnDosPasos(parametros, reloj, new GeneradorCodigoAleatorio(), correo) | Synchronous · new | Boundary try |
| 31 | : App | verificarCodigo : ServicioAutenticacionEnDosPasos | «create» ServicioAutenticacionEnDosPasos(parametros, reloj) | Synchronous · new | Boundary try |
| 32 | : App | verificaciones : VerificacionesRecientes | «create» VerificacionesRecientes() | Synchronous · new | Boundary try |
| 33 | : App | : RepositorioRolesJpa | «create» RepositorioRolesJpa(fabrica) | Synchronous · new | Boundary try |
| 34 | : App | : GeneradorSalAleatoria | «create» GeneradorSalAleatoria() | Synchronous · new | Boundary try |
| 35 | : App | crearPerfil : ServicioCrearPerfil | «create» ServicioCrearPerfil(validarRegistro, catalogos, personas, new RepositorioRolesJpa(fabrica), parametros, new GeneradorSalAleatoria()) | Synchronous · new | Boundary try |
| 36 | crearPerfil : ServicioCrearPerfil | ensamblador : EnsambladorPersona | «create» EnsambladorPersona(Objects.requireNonNull(catalogos, "catalogos"), personas) | Synchronous · new | Boundary try |
| 37 | : App | validarRegistroCliente : ServicioCrearPerfil | «create» ServicioCrearPerfil(validarRegistro) | Synchronous · new | Boundary try |
| 38 | : App | : GeneradorEnlaceAleatorio | «create» GeneradorEnlaceAleatorio() | Synchronous · new | Boundary try |
| 39 | : App | solicitarRecuperacion : ServicioRecuperarContrasena | «create» ServicioRecuperarContrasena(usuarios, personas, parametros, reloj, new GeneradorEnlaceAleatorio(), correo) | Synchronous · new | Boundary try |
| 40 | : App | : GeneradorSalAleatoria | «create» GeneradorSalAleatoria() | Synchronous · new | Boundary try |
| 41 | : App | modificarPerfil : ServicioModificarPerfilCliente | «create» ServicioModificarPerfilCliente(usuariosJpa, personasJpa, catalogos, validarRegistro, new GeneradorSalAleatoria()) | Synchronous · new | Boundary try |
| 42 | : App | : GeneradorSalAleatoria | «create» GeneradorSalAleatoria() | Synchronous · new | Boundary try |
| 43 | : App | restablecerCredencial : ServicioRecuperarContrasena | «create» ServicioRecuperarContrasena(usuarios, reloj, new GeneradorSalAleatoria()) | Synchronous · new | Boundary try |
| 44 | : App | simulados : ServiciosSimulados | «create» ServiciosSimulados() | Synchronous · new | Boundary try |
| 45 | : App | : ValidarDatosControlador | «create» ValidarDatosControlador(validarEnLaGui) | Synchronous · new | Boundary try |
| 46 | : App | : SesionSimulada | «create» SesionSimulada() | Synchronous · new | Boundary try |
| 47 | : App | : IniciarSesionControlador | «create» IniciarSesionControlador(iniciarSesion, new SesionSimulada()) | Synchronous · new | Boundary try |
| 48 | : App | roles : RepositorioRolesJpa | «create» RepositorioRolesJpa(fabrica) | Synchronous · new | Boundary try |
| 49 | : App | cargarInterfaz : ServicioCargarInterfaz | «create» ServicioCargarInterfaz(parametros, new RepositorioRolesJpa(fabrica)) | Synchronous · new | Boundary try |
| 50 | : App | cargarInterfazControlador : CargarInterfazControlador | «create» CargarInterfazControlador(new CargarInterfaz(parametros, new RepositorioRolesJpa(fabrica))) | Synchronous · new | Boundary try |
| 51 | : App | servicios : ServiciosConCasosDeUso | «create» ServiciosConCasosDeUso(new ServiciosSimulados(), new ValidarDatosControlador(validarEnLaGui), new IniciarSesionControlador(…), destino -> { … }, () -> new CrearPerfilControlador(…), …, new CargarInterfazControlador(…), …, soporte) | Synchronous · new | Boundary try |
| 52 | servicios : ServiciosConCasosDeUso | : ServicioPerfiles | «create» ServicioPerfiles() | Synchronous · new | Boundary try |
| 53 | servicios : ServiciosConCasosDeUso | : ModificarPerfilClienteControlador | «create» ModificarPerfilClienteControlador(modificarPerfil, validarEnPantalla, new ServicioPerfiles()) | Synchronous · new | Boundary try |
| 54 | : App | : App | servicios: ServiciosPresentacion | retorno | Boundary try |
| 55 | : App | : JOptionPane | showMessageDialog(null, MENSAJE_SIN_BASE, "Error de base de datos", JOptionPane.ERROR_MESSAGE) | Synchronous | alt [catch (PersistenceException \| ErrorAccesoDatos e)] |
| 56 | : App | : System | exit(1) | Synchronous | alt [catch (PersistenceException \| ErrorAccesoDatos e)] |
| 57 | : App | : App | REGISTRO_APP.log(Level.SEVERE, "No se pudo iniciar ChibchaWeb", e) | Synchronous | alt [catch (RuntimeException e)] |
| 58 | : App | : ManejadorErroresInesperados | detalle(e) | Synchronous | alt [catch (RuntimeException e)] |
| 59 | : ManejadorErroresInesperados | : App | detalle: String | retorno | alt [catch (RuntimeException e)] |
| 60 | : App | : JOptionPane | showMessageDialog(null, MENSAJE_ARRANQUE + ManejadorErroresInesperados.detalle(e), "Error al iniciar", JOptionPane.ERROR_MESSAGE) | Synchronous | alt [catch (RuntimeException e)] |
| 61 | : App | : System | exit(1) | Synchronous | alt [catch (RuntimeException e)] |
| 62 | : App | : SwingUtilities | invokeLater(() -> { … }) | Synchronous |  |
| 63 | : App | : Tema | instalar() | Synchronous |  |
| 64 | : App | ventana : VentanaPrincipal | «create» VentanaPrincipal(servicios) | Synchronous · new |  |
| 65 | ventana : VentanaPrincipal | contenedor : JPanel | «create» JPanel(raiz) | Synchronous · new |  |
| 66 | ventana : VentanaPrincipal | ventana : VentanaPrincipal | setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE) | Synchronous |  |
| 67 | ventana : VentanaPrincipal | panelAcceso : PanelAcceso | «create» PanelAcceso(this) | Synchronous · new |  |
| 68 | panelAcceso : PanelAcceso | contenido : JPanel | «create» JPanel(tarjetas) | Synchronous · new |  |
| 69 | panelAcceso : PanelAcceso | login : IniciarSesionPanel | «create» IniciarSesionPanel(this) | Synchronous · new |  |
| 70 | login : IniciarSesionPanel | login : IniciarSesionPanel | MarcoAcceso("ACC-002 · INICIAR SESIÓN", "Ingrese a su cuenta", "Use su usuario (o correo) y contraseña. Tras 5 intentos fallidos la cuenta se bloquea.", 440) | Synchronous |  |
| 71 | login : IniciarSesionPanel | tarjeta : PanelTarjeta | «create» PanelTarjeta(new BorderLayout(0, 18)) | Synchronous · new |  |
| 72 | login : IniciarSesionPanel | login : IniciarSesionPanel | add(tarjeta) | Synchronous |  |
| 73 | login : IniciarSesionPanel | usuario : CampoTexto | «create» CampoTexto("Usuario o correo electrónico") | Synchronous · new |  |
| 74 | login : IniciarSesionPanel | clave : CampoClave | «create» CampoClave("Contraseña") | Synchronous · new |  |
| 75 | login : IniciarSesionPanel | mostrar : JCheckBox | «create» JCheckBox("Mostrar contraseña") | Synchronous · new |  |
| 76 | login : IniciarSesionPanel | panelAcceso : PanelAcceso | servicios() | Synchronous |  |
| 77 | panelAcceso : PanelAcceso | ventana : VentanaPrincipal | servicios() | Synchronous |  |
| 78 | ventana : VentanaPrincipal | panelAcceso : PanelAcceso | servicios: ServiciosPresentacion | retorno |  |
| 79 | panelAcceso : PanelAcceso | login : IniciarSesionPanel | servicios: ServiciosPresentacion | retorno |  |
| 80 | login : IniciarSesionPanel | servicios : ServiciosConCasosDeUso | iniciarSesion() | Synchronous |  |
| 81 | servicios : ServiciosConCasosDeUso | login : IniciarSesionPanel | servicio: PuertoIniciarSesion | retorno |  |
| 82 | login : IniciarSesionPanel | mostrar : JCheckBox | addActionListener(e -> clave.mostrar(mostrar.isSelected())) | Synchronous |  |
| 83 | login : IniciarSesionPanel | f : FormularioBuilder | «create» FormularioBuilder(1) | Synchronous · new |  |
| 84 | f : FormularioBuilder | panel : JPanel | «create» JPanel(new GridBagLayout()) | Synchronous · new |  |
| 85 | login : IniciarSesionPanel | f : FormularioBuilder | obligatorio("Usuario", usuario) | Synchronous |  |
| 86 | f : FormularioBuilder | f : FormularioBuilder | campo(etiqueta, componente, 1, true) | Synchronous |  |
| 87 | f : FormularioBuilder | panel : JPanel | add(componente, c) | Synchronous |  |
| 88 | login : IniciarSesionPanel | f : FormularioBuilder | obligatorio("Contraseña", clave) | Synchronous |  |
| 89 | f : FormularioBuilder | f : FormularioBuilder | campo(etiqueta, componente, 1, true) | Synchronous |  |
| 90 | f : FormularioBuilder | panel : JPanel | add(componente, c) | Synchronous |  |
| 91 | login : IniciarSesionPanel | f : FormularioBuilder | componente(mostrar) | Synchronous |  |
| 92 | f : FormularioBuilder | panel : JPanel | add(componente, c) | Synchronous |  |
| 93 | login : IniciarSesionPanel | f : FormularioBuilder | construir() | Synchronous |  |
| 94 | f : FormularioBuilder | login : IniciarSesionPanel | panel: JPanel | retorno |  |
| 95 | login : IniciarSesionPanel | login : IniciarSesionPanel | setCuerpo(f.construir()) | Synchronous |  |
| 96 | login : IniciarSesionPanel | tarjeta : PanelTarjeta | add(cuerpo, BorderLayout.CENTER) | Synchronous |  |
| 97 | login : IniciarSesionPanel | ingresar : Boton | «create» Boton("Ingresar", Boton.Variante.PRIMARIO, e -> ingresar()) | Synchronous · new |  |
| 98 | login : IniciarSesionPanel | cancelar : Boton | «create» Boton("Cancelar", Boton.Variante.SECUNDARIO, e -> acceso.mostrar(PanelAcceso.INICIO)) | Synchronous · new |  |
| 99 | login : IniciarSesionPanel | olvido : Boton | «create» Boton("¿Olvidó su contraseña?", Boton.Variante.FANTASMA, e -> acceso.mostrar(PanelAcceso.RECUPERAR)) | Synchronous · new |  |
| 100 | login : IniciarSesionPanel | pie : JPanel | «create» JPanel(new BorderLayout()) | Synchronous · new |  |
| 101 | login : IniciarSesionPanel | pie : JPanel | add(olvido, BorderLayout.WEST) | Synchronous |  |
| 102 | login : IniciarSesionPanel | : Componentes | filaBotones(FlowLayout.RIGHT, cancelar, ingresar) | Synchronous |  |
| 103 | : Componentes | p : JPanel | «create» JPanel(new FlowLayout(alineacion, 10, 0)) | Synchronous · new |  |
| 104 | : Componentes | p : JPanel | add(b) | Synchronous | loop [b : botones] |
| 105 | : Componentes | p : JPanel | add(b) | Synchronous | loop [b : botones] |
| 106 | : Componentes | login : IniciarSesionPanel | p: JPanel | retorno |  |
| 107 | login : IniciarSesionPanel | pie : JPanel | add(Componentes.filaBotones(FlowLayout.RIGHT, cancelar, ingresar), BorderLayout.EAST) | Synchronous |  |
| 108 | login : IniciarSesionPanel | login : IniciarSesionPanel | setPie(pie) | Synchronous |  |
| 109 | login : IniciarSesionPanel | tarjeta : PanelTarjeta | add(pie, BorderLayout.SOUTH) | Synchronous |  |
| 110 | login : IniciarSesionPanel | clave : CampoClave | addActionListener(e -> ingresar()) | Synchronous |  |
| 111 | login : IniciarSesionPanel | usuario : CampoTexto | addActionListener(e -> clave.requestFocusInWindow()) | Synchronous |  |
| 112 | panelAcceso : PanelAcceso | registro : CrearPerfilPanel | «create» CrearPerfilPanel(this) | Synchronous · new |  |
| 113 | registro : CrearPerfilPanel | panelAcceso : PanelAcceso | servicios() | Synchronous |  |
| 114 | panelAcceso : PanelAcceso | ventana : VentanaPrincipal | servicios() | Synchronous |  |
| 115 | ventana : VentanaPrincipal | panelAcceso : PanelAcceso | servicios: ServiciosPresentacion | retorno |  |
| 116 | panelAcceso : PanelAcceso | registro : CrearPerfilPanel | servicios: ServiciosPresentacion | retorno |  |
| 117 | registro : CrearPerfilPanel | servicios : ServiciosConCasosDeUso | crearPerfil() | Synchronous |  |
| 118 | servicios : ServiciosConCasosDeUso | servicio : CrearPerfilControlador | «create» CrearPerfilControlador(validarRegistroCliente, crearPerfil, verificaciones, nombre -> …) | Synchronous · new |  |
| 119 | servicios : ServiciosConCasosDeUso | registro : CrearPerfilPanel | servicio: PuertoCrearPerfil | retorno |  |
| 120 | registro : CrearPerfilPanel | panelAcceso : PanelAcceso | servicios() | Synchronous |  |
| 121 | panelAcceso : PanelAcceso | ventana : VentanaPrincipal | servicios() | Synchronous |  |
| 122 | ventana : VentanaPrincipal | panelAcceso : PanelAcceso | servicios: ServiciosPresentacion | retorno |  |
| 123 | panelAcceso : PanelAcceso | registro : CrearPerfilPanel | servicios: ServiciosPresentacion | retorno |  |
| 124 | registro : CrearPerfilPanel | servicios : ServiciosConCasosDeUso | catalogos() | Synchronous |  |
| 125 | servicios : ServiciosConCasosDeUso | simulados : ServiciosSimulados | catalogos() | Synchronous |  |
| 126 | simulados : ServiciosSimulados | catalogos : AlmacenSimulado | «create» AlmacenSimulado() | Synchronous · new |  |
| 127 | simulados : ServiciosSimulados | servicios : ServiciosConCasosDeUso | PuertoCatalogos | retorno |  |
| 128 | servicios : ServiciosConCasosDeUso | registro : CrearPerfilPanel | catalogos: PuertoCatalogos | retorno |  |
| 129 | registro : CrearPerfilPanel | formulario : FormularioPerfil | «create» FormularioPerfil(FormularioPerfil.Modo.REGISTRO_CLIENTE, acceso.servicios().catalogos()) | Synchronous · new |  |
| 130 | formulario : FormularioPerfil | identificacion : CampoTexto | «create» CampoTexto("Ej. 1020304050") | Synchronous · new |  |
| 131 | formulario : FormularioPerfil | nombre : CampoTexto | «create» CampoTexto("Nombres y apellidos / razón social") | Synchronous · new |  |
| 132 | formulario : FormularioPerfil | telefono : CampoTexto | «create» CampoTexto("Ej. 3104567890") | Synchronous · new |  |
| 133 | formulario : FormularioPerfil | correo : CampoTexto | «create» CampoTexto("nombre@dominio.com") | Synchronous · new |  |
| 134 | formulario : FormularioPerfil | direccion : CampoTexto | «create» CampoTexto("Calle / Carrera, número") | Synchronous · new |  |
| 135 | formulario : FormularioPerfil | ciudad : CampoTexto | «create» CampoTexto("Ciudad") | Synchronous · new |  |
| 136 | formulario : FormularioPerfil | departamento : CampoTexto | «create» CampoTexto("Departamento") | Synchronous · new |  |
| 137 | formulario : FormularioPerfil | pais : CampoTexto | «create» CampoTexto("País") | Synchronous · new |  |
| 138 | formulario : FormularioPerfil | codigoPostal : CampoTexto | «create» CampoTexto("Código postal") | Synchronous · new |  |
| 139 | formulario : FormularioPerfil | usuario : CampoTexto | «create» CampoTexto("Usuario o nickname") | Synchronous · new |  |
| 140 | formulario : FormularioPerfil | codigoEmpleado : CampoTexto | «create» CampoTexto("EMP-000") | Synchronous · new |  |
| 141 | formulario : FormularioPerfil | codigoDistribuidor : CampoTexto | «create» CampoTexto("DIS-000") | Synchronous · new |  |
| 142 | formulario : FormularioPerfil | actualizarTarjeta : JCheckBox | «create» JCheckBox("Registrar una nueva tarjeta de crédito como modo de pago") | Synchronous · new |  |
| 143 | formulario : FormularioPerfil | numeroTarjeta : CampoTexto | «create» CampoTexto("Número de la tarjeta") | Synchronous · new |  |
| 144 | formulario : FormularioPerfil | titular : CampoTexto | «create» CampoTexto("Como aparece en la tarjeta") | Synchronous · new |  |
| 145 | formulario : FormularioPerfil | cvv : CampoClave | «create» CampoClave("CVV") | Synchronous · new |  |
| 146 | formulario : FormularioPerfil | catalogos : AlmacenSimulado | tiposIdentificacion() | Synchronous |  |
| 147 | catalogos : AlmacenSimulado | formulario : FormularioPerfil | List<TipoIdentificacion> | retorno |  |
| 148 | formulario : FormularioPerfil | : Componentes | combo(almacen.tiposIdentificacion().toArray(new TipoIdentificacion[0])) | Synchronous |  |
| 149 | : Componentes | tipoId : JComboBox | «create» JComboBox(valores) | Synchronous · new |  |
| 150 | : Componentes | formulario : FormularioPerfil | tipoId: JComboBox<TipoIdentificacion> | retorno |  |
| 151 | formulario : FormularioPerfil | catalogos : AlmacenSimulado | areas() | Synchronous |  |
| 152 | catalogos : AlmacenSimulado | formulario : FormularioPerfil | List<AreaEmpleado> | retorno |  |
| 153 | formulario : FormularioPerfil | : Componentes | combo(almacen.areas().toArray(new AreaEmpleado[0])) | Synchronous |  |
| 154 | : Componentes | area : JComboBox | «create» JComboBox(valores) | Synchronous · new |  |
| 155 | : Componentes | formulario : FormularioPerfil | area: JComboBox<AreaEmpleado> | retorno |  |
| 156 | formulario : FormularioPerfil | catalogos : AlmacenSimulado | niveles() | Synchronous |  |
| 157 | catalogos : AlmacenSimulado | formulario : FormularioPerfil | List<NivelSoporte> | retorno |  |
| 158 | formulario : FormularioPerfil | : Componentes | combo(almacen.niveles().toArray(new NivelSoporte[0])) | Synchronous |  |
| 159 | : Componentes | nivel : JComboBox | «create» JComboBox(valores) | Synchronous · new |  |
| 160 | : Componentes | formulario : FormularioPerfil | nivel: JComboBox<NivelSoporte> | retorno |  |
| 161 | formulario : FormularioPerfil | catalogos : AlmacenSimulado | planes() | Synchronous |  |
| 162 | catalogos : AlmacenSimulado | formulario : FormularioPerfil | List<PlanHosting> | retorno |  |
| 163 | formulario : FormularioPerfil | : Componentes | combo(almacen.planes().toArray(new PlanHosting[0])) | Synchronous |  |
| 164 | : Componentes | plan : JComboBox | «create» JComboBox(valores) | Synchronous · new |  |
| 165 | : Componentes | formulario : FormularioPerfil | plan: JComboBox<PlanHosting> | retorno |  |
| 166 | formulario : FormularioPerfil | catalogos : AlmacenSimulado | periodos() | Synchronous |  |
| 167 | catalogos : AlmacenSimulado | formulario : FormularioPerfil | List<PeriodoPago> | retorno |  |
| 168 | formulario : FormularioPerfil | : Componentes | combo(almacen.periodos().toArray(new PeriodoPago[0])) | Synchronous |  |
| 169 | : Componentes | periodo : JComboBox | «create» JComboBox(valores) | Synchronous · new |  |
| 170 | : Componentes | formulario : FormularioPerfil | periodo: JComboBox<PeriodoPago> | retorno |  |
| 171 | formulario : FormularioPerfil | catalogos : AlmacenSimulado | franquicias() | Synchronous |  |
| 172 | catalogos : AlmacenSimulado | formulario : FormularioPerfil | List<FranquiciaTarjeta> | retorno |  |
| 173 | formulario : FormularioPerfil | : Componentes | combo(almacen.franquicias().toArray(new FranquiciaTarjeta[0])) | Synchronous |  |
| 174 | : Componentes | franquicia : JComboBox | «create» JComboBox(valores) | Synchronous · new |  |
| 175 | : Componentes | formulario : FormularioPerfil | franquicia: JComboBox<FranquiciaTarjeta> | retorno |  |
| 176 | formulario : FormularioPerfil | : Componentes | combo(meses) | Synchronous |  |
| 177 | : Componentes | mes : JComboBox | «create» JComboBox(valores) | Synchronous · new |  |
| 178 | : Componentes | formulario : FormularioPerfil | mes: JComboBox<Integer> | retorno |  |
| 179 | formulario : FormularioPerfil | : Componentes | combo(anios) | Synchronous |  |
| 180 | : Componentes | anio : JComboBox | «create» JComboBox(valores) | Synchronous · new |  |
| 181 | : Componentes | formulario : FormularioPerfil | anio: JComboBox<Integer> | retorno |  |
| 182 | formulario : FormularioPerfil | clave : CampoClave | «create» CampoClave(claveOpcional ? "Dejar vacío para conservar" : temporal ? "Contraseña temporal" : "Mínimo 8 caracteres") | Synchronous · new |  |
| 183 | formulario : FormularioPerfil | confirmacion : CampoClave | «create» CampoClave("Repita la contraseña") | Synchronous · new |  |
| 184 | formulario : FormularioPerfil | tipoId : JComboBox | setSelectedItem(almacen.tiposIdentificacion().get(1)) | Synchronous | opt [modo.esDistribuidor()] |
| 185 | formulario : FormularioPerfil | formulario : FormularioPerfil | construir(claveOpcional, temporal) | Synchronous |  |
| 186 | formulario : FormularioPerfil | f : FormularioBuilder | «create» FormularioBuilder(2) | Synchronous · new |  |
| 187 | f : FormularioBuilder | panel : JPanel | «create» JPanel(new GridBagLayout()) | Synchronous · new |  |
| 188 | formulario : FormularioPerfil | f : FormularioBuilder | seccion("Datos personales", modo.esDistribuidor() ? "Información de la empresa distribuidora" : null) | Synchronous |  |
| 189 | formulario : FormularioPerfil | f : FormularioBuilder | obligatorio("Tipo de identificación", tipoId) | Synchronous |  |
| 190 | f : FormularioBuilder | f : FormularioBuilder | campo(etiqueta, componente, 1, true) | Synchronous |  |
| 191 | f : FormularioBuilder | panel : JPanel | add(componente, c) | Synchronous |  |
| 192 | formulario : FormularioPerfil | f : FormularioBuilder | obligatorio(modo.esDistribuidor() \|\| modo.esCliente() ? "Cédula / NIT" : "Cédula", identificacion) | Synchronous |  |
| 193 | f : FormularioBuilder | f : FormularioBuilder | campo(etiqueta, componente, 1, true) | Synchronous |  |
| 194 | f : FormularioBuilder | panel : JPanel | add(componente, c) | Synchronous |  |
| 195 | formulario : FormularioPerfil | f : FormularioBuilder | campoAncho("Nombre completo", nombre, true) | Synchronous |  |
| 196 | f : FormularioBuilder | f : FormularioBuilder | campo(etiqueta, componente, columnas, requerido) | Synchronous |  |
| 197 | f : FormularioBuilder | panel : JPanel | add(componente, c) | Synchronous |  |
| 198 | formulario : FormularioPerfil | f : FormularioBuilder | obligatorio("ID empleado", codigoEmpleado) | Synchronous | opt [modo.esEmpleado()] |
| 199 | formulario : FormularioPerfil | f : FormularioBuilder | obligatorio("Rol dentro de la empresa", area) | Synchronous | opt [modo.esEmpleado()] |
| 200 | formulario : FormularioPerfil | f : FormularioBuilder | campo("Nivel de soporte (solo área de soporte)", nivel) | Synchronous | opt [modo.esEmpleado()] |
| 201 | formulario : FormularioPerfil | f : FormularioBuilder | espacioVacio() | Synchronous | opt [modo.esEmpleado()] |
| 202 | formulario : FormularioPerfil | area : JComboBox | addActionListener(e -> actualizarNivel()) | Synchronous | opt [modo.esEmpleado()] |
| 203 | formulario : FormularioPerfil | formulario : FormularioPerfil | actualizarNivel() | Synchronous | opt [modo.esEmpleado()] |
| 204 | formulario : FormularioPerfil | f : FormularioBuilder | obligatorio("ID distribuidor", codigoDistribuidor) | Synchronous | opt [modo.esDistribuidor()] |
| 205 | formulario : FormularioPerfil | f : FormularioBuilder | espacioVacio() | Synchronous | opt [modo.esDistribuidor()] |
| 206 | formulario : FormularioPerfil | f : FormularioBuilder | obligatorio("Correo electrónico", correo) | Synchronous |  |
| 207 | f : FormularioBuilder | f : FormularioBuilder | campo(etiqueta, componente, 1, true) | Synchronous |  |
| 208 | f : FormularioBuilder | panel : JPanel | add(componente, c) | Synchronous |  |
| 209 | formulario : FormularioPerfil | f : FormularioBuilder | obligatorio("Número de teléfono", telefono) | Synchronous |  |
| 210 | f : FormularioBuilder | f : FormularioBuilder | campo(etiqueta, componente, 1, true) | Synchronous |  |
| 211 | f : FormularioBuilder | panel : JPanel | add(componente, c) | Synchronous |  |
| 212 | formulario : FormularioPerfil | f : FormularioBuilder | seccion("Ubicación", "Dirección de facturación del cliente") | Synchronous | opt [modo.esCliente()] |
| 213 | formulario : FormularioPerfil | f : FormularioBuilder | campoAncho("Dirección", direccion, true) | Synchronous | opt [modo.esCliente()] |
| 214 | f : FormularioBuilder | f : FormularioBuilder | campo(etiqueta, componente, columnas, requerido) | Synchronous | opt [modo.esCliente()] |
| 215 | f : FormularioBuilder | panel : JPanel | add(componente, c) | Synchronous | opt [modo.esCliente()] |
| 216 | formulario : FormularioPerfil | f : FormularioBuilder | obligatorio("Ciudad", ciudad) | Synchronous | opt [modo.esCliente()] |
| 217 | f : FormularioBuilder | f : FormularioBuilder | campo(etiqueta, componente, 1, true) | Synchronous | opt [modo.esCliente()] |
| 218 | f : FormularioBuilder | panel : JPanel | add(componente, c) | Synchronous | opt [modo.esCliente()] |
| 219 | formulario : FormularioPerfil | f : FormularioBuilder | campo("Departamento", departamento) | Synchronous | opt [modo.esCliente()] |
| 220 | f : FormularioBuilder | panel : JPanel | add(componente, c) | Synchronous | opt [modo.esCliente()] |
| 221 | formulario : FormularioPerfil | f : FormularioBuilder | campo("País", pais) | Synchronous | opt [modo.esCliente()] |
| 222 | f : FormularioBuilder | panel : JPanel | add(componente, c) | Synchronous | opt [modo.esCliente()] |
| 223 | formulario : FormularioPerfil | f : FormularioBuilder | campo("Código postal", codigoPostal) | Synchronous | opt [modo.esCliente()] |
| 224 | f : FormularioBuilder | panel : JPanel | add(componente, c) | Synchronous | opt [modo.esCliente()] |
| 225 | formulario : FormularioPerfil | pais : CampoTexto | setText("Colombia") | Synchronous | opt [modo.esCliente()] |
| 226 | formulario : FormularioPerfil | f : FormularioBuilder | seccion("Credenciales de acceso", temporal ? "…" : claveOpcional ? "…" : null) | Synchronous |  |
| 227 | formulario : FormularioPerfil | f : FormularioBuilder | obligatorio("Usuario / Nickname", usuario) | Synchronous |  |
| 228 | f : FormularioBuilder | f : FormularioBuilder | campo(etiqueta, componente, 1, true) | Synchronous |  |
| 229 | f : FormularioBuilder | panel : JPanel | add(componente, c) | Synchronous |  |
| 230 | formulario : FormularioPerfil | f : FormularioBuilder | campo("Contraseña temporal", fila, 1, true) | Synchronous | alt [temporal] |
| 231 | formulario : FormularioPerfil | f : FormularioBuilder | campo(claveOpcional ? "Nueva contraseña" : "Contraseña", clave, 1, !claveOpcional) | Synchronous | alt [else] |
| 232 | f : FormularioBuilder | panel : JPanel | add(componente, c) | Synchronous | alt [else] |
| 233 | formulario : FormularioPerfil | f : FormularioBuilder | campo("Confirmar contraseña", confirmacion, 1, !claveOpcional) | Synchronous |  |
| 234 | f : FormularioBuilder | panel : JPanel | add(componente, c) | Synchronous |  |
| 235 | formulario : FormularioPerfil | f : FormularioBuilder | seccion("Servicio de hosting", "Tipo de paquete a comprar y plan de pago") | Synchronous | opt [modo.esCliente()] |
| 236 | formulario : FormularioPerfil | f : FormularioBuilder | obligatorio("Tipo de paquete", plan) | Synchronous | opt [modo.esCliente()] |
| 237 | f : FormularioBuilder | f : FormularioBuilder | campo(etiqueta, componente, 1, true) | Synchronous | opt [modo.esCliente()] |
| 238 | f : FormularioBuilder | panel : JPanel | add(componente, c) | Synchronous | opt [modo.esCliente()] |
| 239 | formulario : FormularioPerfil | f : FormularioBuilder | obligatorio("Plan de pago", periodo) | Synchronous | opt [modo.esCliente()] |
| 240 | f : FormularioBuilder | f : FormularioBuilder | campo(etiqueta, componente, 1, true) | Synchronous | opt [modo.esCliente()] |
| 241 | f : FormularioBuilder | panel : JPanel | add(componente, c) | Synchronous | opt [modo.esCliente()] |
| 242 | formulario : FormularioPerfil | plan : JComboBox | addActionListener(e -> actualizarCosto()) | Synchronous | opt [modo.esCliente()] |
| 243 | formulario : FormularioPerfil | periodo : JComboBox | addActionListener(e -> actualizarCosto()) | Synchronous | opt [modo.esCliente()] |
| 244 | formulario : FormularioPerfil | formulario : FormularioPerfil | actualizarCosto() | Synchronous | opt [modo.esCliente()] |
| 245 | formulario : FormularioPerfil | plan : JComboBox | getSelectedItem() | Synchronous | opt [modo.esCliente()] |
| 246 | formulario : FormularioPerfil | periodo : JComboBox | getSelectedItem() | Synchronous | opt [modo.esCliente()] |
| 247 | formulario : FormularioPerfil | f : FormularioBuilder | seccion("Modo de pago", "Tarjeta de crédito VISA, MASTERCARD o DINERS") | Synchronous | opt [modo.esCliente()] |
| 248 | formulario : FormularioPerfil | actualizarTarjeta : JCheckBox | addActionListener(e -> habilitarTarjeta(actualizarTarjeta.isSelected())) | Synchronous | opt [modo.esCliente()] › opt [modo == Modo.EDICION_CLIENTE] |
| 249 | formulario : FormularioPerfil | f : FormularioBuilder | componente(actualizarTarjeta) | Synchronous | opt [modo.esCliente()] › opt [modo == Modo.EDICION_CLIENTE] |
| 250 | formulario : FormularioPerfil | f : FormularioBuilder | obligatorio("Franquicia", franquicia) | Synchronous | opt [modo.esCliente()] |
| 251 | f : FormularioBuilder | f : FormularioBuilder | campo(etiqueta, componente, 1, true) | Synchronous | opt [modo.esCliente()] |
| 252 | f : FormularioBuilder | panel : JPanel | add(componente, c) | Synchronous | opt [modo.esCliente()] |
| 253 | formulario : FormularioPerfil | f : FormularioBuilder | obligatorio("Número de tarjeta", numeroTarjeta) | Synchronous | opt [modo.esCliente()] |
| 254 | f : FormularioBuilder | f : FormularioBuilder | campo(etiqueta, componente, 1, true) | Synchronous | opt [modo.esCliente()] |
| 255 | f : FormularioBuilder | panel : JPanel | add(componente, c) | Synchronous | opt [modo.esCliente()] |
| 256 | formulario : FormularioPerfil | f : FormularioBuilder | campoAncho("Nombre del titular", titular, true) | Synchronous | opt [modo.esCliente()] |
| 257 | f : FormularioBuilder | f : FormularioBuilder | campo(etiqueta, componente, columnas, requerido) | Synchronous | opt [modo.esCliente()] |
| 258 | f : FormularioBuilder | panel : JPanel | add(componente, c) | Synchronous | opt [modo.esCliente()] |
| 259 | formulario : FormularioPerfil | venc : JPanel | «create» JPanel(new java.awt.GridLayout(1, 2, 8, 0)) | Synchronous · new | opt [modo.esCliente()] |
| 260 | formulario : FormularioPerfil | venc : JPanel | add(mes) | Synchronous | opt [modo.esCliente()] |
| 261 | formulario : FormularioPerfil | venc : JPanel | add(anio) | Synchronous | opt [modo.esCliente()] |
| 262 | formulario : FormularioPerfil | f : FormularioBuilder | campo("Vencimiento (mes / año)", venc, 1, true) | Synchronous | opt [modo.esCliente()] |
| 263 | f : FormularioBuilder | panel : JPanel | add(componente, c) | Synchronous | opt [modo.esCliente()] |
| 264 | formulario : FormularioPerfil | f : FormularioBuilder | campo("Código de seguridad", cvv, 1, true) | Synchronous | opt [modo.esCliente()] |
| 265 | f : FormularioBuilder | panel : JPanel | add(componente, c) | Synchronous | opt [modo.esCliente()] |
| 266 | formulario : FormularioPerfil | formulario : FormularioPerfil | habilitarTarjeta(modo == Modo.REGISTRO_CLIENTE) | Synchronous | opt [modo.esCliente()] |
| 267 | formulario : FormularioPerfil | franquicia : JComboBox | setEnabled(activo) | Synchronous | opt [modo.esCliente()] › loop [c : new JComponent[]{franquicia, numeroTarjeta, titular, mes, anio, cvv}] |
| 268 | formulario : FormularioPerfil | numeroTarjeta : CampoTexto | setEnabled(activo) | Synchronous | opt [modo.esCliente()] › loop [c : new JComponent[]{franquicia, numeroTarjeta, titular, mes, anio, cvv}] |
| 269 | formulario : FormularioPerfil | titular : CampoTexto | setEnabled(activo) | Synchronous | opt [modo.esCliente()] › loop [c : new JComponent[]{franquicia, numeroTarjeta, titular, mes, anio, cvv}] |
| 270 | formulario : FormularioPerfil | mes : JComboBox | setEnabled(activo) | Synchronous | opt [modo.esCliente()] › loop [c : new JComponent[]{franquicia, numeroTarjeta, titular, mes, anio, cvv}] |
| 271 | formulario : FormularioPerfil | anio : JComboBox | setEnabled(activo) | Synchronous | opt [modo.esCliente()] › loop [c : new JComponent[]{franquicia, numeroTarjeta, titular, mes, anio, cvv}] |
| 272 | formulario : FormularioPerfil | cvv : CampoClave | setEnabled(activo) | Synchronous | opt [modo.esCliente()] › loop [c : new JComponent[]{franquicia, numeroTarjeta, titular, mes, anio, cvv}] |
| 273 | formulario : FormularioPerfil | f : FormularioBuilder | construir() | Synchronous |  |
| 274 | f : FormularioBuilder | formulario : FormularioPerfil | panel: JPanel | retorno |  |
| 275 | formulario : FormularioPerfil | formulario : FormularioPerfil | add(f.construir(), BorderLayout.CENTER) | Synchronous |  |
| 276 | registro : CrearPerfilPanel | : EncabezadoVista | «create» EncabezadoVista("Crear perfil de cliente", "ACC-004 · Complete sus datos personales, el paquete de hosting y la tarjeta de crédito.", e -> cancelar()) | Synchronous · new |  |
| 277 | : EncabezadoVista | textos : JPanel | «create» JPanel() | Synchronous · new |  |
| 278 | : EncabezadoVista | volver : Boton | «create» Boton("← Volver", Boton.Variante.FANTASMA, alVolver) | Synchronous · new | opt [alVolver != null] |
| 279 | : EncabezadoVista | textos : JPanel | add(volver) | Synchronous | opt [alVolver != null] |
| 280 | : EncabezadoVista | : EncabezadoVista | add(textos, BorderLayout.CENTER) | Synchronous |  |
| 281 | registro : CrearPerfilPanel | registro : CrearPerfilPanel | add(new EncabezadoVista(…), BorderLayout.NORTH) | Synchronous |  |
| 282 | registro : CrearPerfilPanel | tarjeta : PanelTarjeta | «create» PanelTarjeta(new BorderLayout()) | Synchronous · new |  |
| 283 | registro : CrearPerfilPanel | tarjeta : PanelTarjeta | add(formulario, BorderLayout.CENTER) | Synchronous |  |
| 284 | registro : CrearPerfilPanel | : Componentes | desplazable(tarjeta) | Synchronous |  |
| 285 | : Componentes | : PanelDesplazable | «create» PanelDesplazable(contenido) | Synchronous · new |  |
| 286 | : PanelDesplazable | : PanelDesplazable | add(contenido, BorderLayout.NORTH) | Synchronous |  |
| 287 | : Componentes | desplazamiento : JScrollPane | «create» JScrollPane(new PanelDesplazable(contenido)) | Synchronous · new |  |
| 288 | : Componentes | registro : CrearPerfilPanel | desplazamiento: JScrollPane | retorno |  |
| 289 | registro : CrearPerfilPanel | registro : CrearPerfilPanel | add(desplazamiento, BorderLayout.CENTER) | Synchronous |  |
| 290 | registro : CrearPerfilPanel | confirmar : Boton | «create» Boton("Confirmar", Boton.Variante.PRIMARIO, e -> confirmar()) | Synchronous · new |  |
| 291 | registro : CrearPerfilPanel | cancelar : Boton | «create» Boton("Cancelar", Boton.Variante.SECUNDARIO, e -> cancelar()) | Synchronous · new |  |
| 292 | registro : CrearPerfilPanel | : Componentes | filaBotones(FlowLayout.RIGHT, cancelar, confirmar) | Synchronous |  |
| 293 | : Componentes | p : JPanel | «create» JPanel(new FlowLayout(alineacion, 10, 0)) | Synchronous · new |  |
| 294 | : Componentes | p : JPanel | add(b) | Synchronous | loop [b : botones] |
| 295 | : Componentes | p : JPanel | add(b) | Synchronous | loop [b : botones] |
| 296 | : Componentes | registro : CrearPerfilPanel | p: JPanel | retorno |  |
| 297 | registro : CrearPerfilPanel | registro : CrearPerfilPanel | add(Componentes.filaBotones(FlowLayout.RIGHT, cancelar, confirmar), BorderLayout.SOUTH) | Synchronous |  |
| 298 | panelAcceso : PanelAcceso | recuperar : RecuperarContrasenaPanel | «create» RecuperarContrasenaPanel(this) | Synchronous · new |  |
| 299 | recuperar : RecuperarContrasenaPanel | recuperar : RecuperarContrasenaPanel | MarcoAcceso("ACC-003 · RECUPERAR CONTRASEÑA", "Recupere el acceso a su cuenta", "Le enviaremos un enlace al correo registrado para definir una nueva contraseña.", 480) | Synchronous |  |
| 300 | recuperar : RecuperarContrasenaPanel | tarjeta : PanelTarjeta | «create» PanelTarjeta(new BorderLayout(0, 18)) | Synchronous · new |  |
| 301 | recuperar : RecuperarContrasenaPanel | recuperar : RecuperarContrasenaPanel | add(tarjeta) | Synchronous |  |
| 302 | recuperar : RecuperarContrasenaPanel | contenedor : JPanel | «create» JPanel(pasos) | Synchronous · new |  |
| 303 | recuperar : RecuperarContrasenaPanel | cuenta : CampoTexto | «create» CampoTexto("Correo o usuario registrado") | Synchronous · new |  |
| 304 | recuperar : RecuperarContrasenaPanel | nueva : CampoClave | «create» CampoClave("Nueva contraseña") | Synchronous · new |  |
| 305 | recuperar : RecuperarContrasenaPanel | confirmar : CampoClave | «create» CampoClave("Confirmar nueva contraseña") | Synchronous · new |  |
| 306 | recuperar : RecuperarContrasenaPanel | panelAcceso : PanelAcceso | servicios() | Synchronous |  |
| 307 | panelAcceso : PanelAcceso | ventana : VentanaPrincipal | servicios() | Synchronous |  |
| 308 | ventana : VentanaPrincipal | panelAcceso : PanelAcceso | servicios: ServiciosPresentacion | retorno |  |
| 309 | panelAcceso : PanelAcceso | recuperar : RecuperarContrasenaPanel | servicios: ServiciosPresentacion | retorno |  |
| 310 | recuperar : RecuperarContrasenaPanel | servicios : ServiciosConCasosDeUso | recuperarContrasena() | Synchronous |  |
| 311 | servicios : ServiciosConCasosDeUso | servicio : RecuperarContrasenaControlador | «create» RecuperarContrasenaControlador(solicitarRecuperacion, restablecerCredencial, bandeja) | Synchronous · new |  |
| 312 | servicios : ServiciosConCasosDeUso | recuperar : RecuperarContrasenaPanel | servicio: PuertoRecuperarContrasena | retorno |  |
| 313 | recuperar : RecuperarContrasenaPanel | recuperar : RecuperarContrasenaPanel | pasoSolicitar() | Synchronous |  |
| 314 | recuperar : RecuperarContrasenaPanel | p : JPanel | «create» JPanel(new BorderLayout(0, 12)) | Synchronous · new |  |
| 315 | recuperar : RecuperarContrasenaPanel | f : FormularioBuilder | «create» FormularioBuilder(1) | Synchronous · new |  |
| 316 | f : FormularioBuilder | panel : JPanel | «create» JPanel(new GridBagLayout()) | Synchronous · new |  |
| 317 | recuperar : RecuperarContrasenaPanel | f : FormularioBuilder | obligatorio("Correo o usuario registrado", cuenta) | Synchronous |  |
| 318 | f : FormularioBuilder | f : FormularioBuilder | campo(etiqueta, componente, 1, true) | Synchronous |  |
| 319 | f : FormularioBuilder | panel : JPanel | add(componente, c) | Synchronous |  |
| 320 | recuperar : RecuperarContrasenaPanel | f : FormularioBuilder | construir() | Synchronous |  |
| 321 | f : FormularioBuilder | recuperar : RecuperarContrasenaPanel | panel: JPanel | retorno |  |
| 322 | recuperar : RecuperarContrasenaPanel | p : JPanel | add(f.construir(), BorderLayout.CENTER) | Synchronous |  |
| 323 | recuperar : RecuperarContrasenaPanel | : Boton | «create» Boton("Cancelar", Boton.Variante.SECUNDARIO, e -> acceso.mostrar(PanelAcceso.INICIO)) | Synchronous · new |  |
| 324 | recuperar : RecuperarContrasenaPanel | : Boton | «create» Boton("Enviar", Boton.Variante.PRIMARIO, e -> enviar()) | Synchronous · new |  |
| 325 | recuperar : RecuperarContrasenaPanel | : Componentes | filaBotones(FlowLayout.RIGHT, new Boton("Cancelar", …), new Boton("Enviar", …)) | Synchronous |  |
| 326 | : Componentes | p : JPanel | «create» JPanel(new FlowLayout(alineacion, 10, 0)) | Synchronous · new |  |
| 327 | : Componentes | p : JPanel | add(b) | Synchronous | loop [b : botones] |
| 328 | : Componentes | p : JPanel | add(b) | Synchronous | loop [b : botones] |
| 329 | : Componentes | recuperar : RecuperarContrasenaPanel | p: JPanel | retorno |  |
| 330 | recuperar : RecuperarContrasenaPanel | p : JPanel | add(Componentes.filaBotones(…), BorderLayout.SOUTH) | Synchronous |  |
| 331 | recuperar : RecuperarContrasenaPanel | cuenta : CampoTexto | addActionListener(e -> enviar()) | Synchronous |  |
| 332 | recuperar : RecuperarContrasenaPanel | recuperar : RecuperarContrasenaPanel | p: JPanel | retorno |  |
| 333 | recuperar : RecuperarContrasenaPanel | contenedor : JPanel | add(pasoSolicitar(), PASO_SOLICITAR) | Synchronous |  |
| 334 | recuperar : RecuperarContrasenaPanel | recuperar : RecuperarContrasenaPanel | pasoEnlace() | Synchronous |  |
| 335 | recuperar : RecuperarContrasenaPanel | p : JPanel | «create» JPanel(new BorderLayout(0, 14)) | Synchronous · new |  |
| 336 | recuperar : RecuperarContrasenaPanel | : Boton | «create» Boton("Cancelar", Boton.Variante.SECUNDARIO, e -> acceso.mostrar(PanelAcceso.INICIO)) | Synchronous · new |  |
| 337 | recuperar : RecuperarContrasenaPanel | : Boton | «create» Boton("Abrir enlace de recuperación", Boton.Variante.PRIMARIO, e -> { nueva.setText("")) | Synchronous · new |  |
| 338 | recuperar : RecuperarContrasenaPanel | : Componentes | filaBotones(FlowLayout.RIGHT, new Boton("Cancelar", …), new Boton("Abrir enlace de recuperación", …)) | Synchronous |  |
| 339 | : Componentes | p : JPanel | «create» JPanel(new FlowLayout(alineacion, 10, 0)) | Synchronous · new |  |
| 340 | : Componentes | p : JPanel | add(b) | Synchronous | loop [b : botones] |
| 341 | : Componentes | p : JPanel | add(b) | Synchronous | loop [b : botones] |
| 342 | : Componentes | recuperar : RecuperarContrasenaPanel | p: JPanel | retorno |  |
| 343 | recuperar : RecuperarContrasenaPanel | p : JPanel | add(Componentes.filaBotones(…), BorderLayout.SOUTH) | Synchronous |  |
| 344 | recuperar : RecuperarContrasenaPanel | recuperar : RecuperarContrasenaPanel | p: JPanel | retorno |  |
| 345 | recuperar : RecuperarContrasenaPanel | contenedor : JPanel | add(pasoEnlace(), PASO_ENLACE) | Synchronous |  |
| 346 | recuperar : RecuperarContrasenaPanel | recuperar : RecuperarContrasenaPanel | pasoNueva() | Synchronous |  |
| 347 | recuperar : RecuperarContrasenaPanel | p : JPanel | «create» JPanel(new BorderLayout(0, 12)) | Synchronous · new |  |
| 348 | recuperar : RecuperarContrasenaPanel | f : FormularioBuilder | «create» FormularioBuilder(1) | Synchronous · new |  |
| 349 | f : FormularioBuilder | panel : JPanel | «create» JPanel(new GridBagLayout()) | Synchronous · new |  |
| 350 | recuperar : RecuperarContrasenaPanel | f : FormularioBuilder | obligatorio("Nueva contraseña", nueva) | Synchronous |  |
| 351 | f : FormularioBuilder | f : FormularioBuilder | campo(etiqueta, componente, 1, true) | Synchronous |  |
| 352 | f : FormularioBuilder | panel : JPanel | add(componente, c) | Synchronous |  |
| 353 | recuperar : RecuperarContrasenaPanel | f : FormularioBuilder | obligatorio("Confirmar nueva contraseña", confirmar) | Synchronous |  |
| 354 | f : FormularioBuilder | f : FormularioBuilder | campo(etiqueta, componente, 1, true) | Synchronous |  |
| 355 | f : FormularioBuilder | panel : JPanel | add(componente, c) | Synchronous |  |
| 356 | recuperar : RecuperarContrasenaPanel | f : FormularioBuilder | construir() | Synchronous |  |
| 357 | f : FormularioBuilder | recuperar : RecuperarContrasenaPanel | panel: JPanel | retorno |  |
| 358 | recuperar : RecuperarContrasenaPanel | p : JPanel | add(f.construir(), BorderLayout.CENTER) | Synchronous |  |
| 359 | recuperar : RecuperarContrasenaPanel | : Boton | «create» Boton("Cancelar", Boton.Variante.SECUNDARIO, e -> acceso.mostrar(PanelAcceso.INICIO)) | Synchronous · new |  |
| 360 | recuperar : RecuperarContrasenaPanel | : Boton | «create» Boton("Guardar", Boton.Variante.PRIMARIO, e -> guardar()) | Synchronous · new |  |
| 361 | recuperar : RecuperarContrasenaPanel | : Componentes | filaBotones(FlowLayout.RIGHT, new Boton("Cancelar", …), new Boton("Guardar", …)) | Synchronous |  |
| 362 | : Componentes | p : JPanel | «create» JPanel(new FlowLayout(alineacion, 10, 0)) | Synchronous · new |  |
| 363 | : Componentes | p : JPanel | add(b) | Synchronous | loop [b : botones] |
| 364 | : Componentes | p : JPanel | add(b) | Synchronous | loop [b : botones] |
| 365 | : Componentes | recuperar : RecuperarContrasenaPanel | p: JPanel | retorno |  |
| 366 | recuperar : RecuperarContrasenaPanel | p : JPanel | add(Componentes.filaBotones(…), BorderLayout.SOUTH) | Synchronous |  |
| 367 | recuperar : RecuperarContrasenaPanel | recuperar : RecuperarContrasenaPanel | p: JPanel | retorno |  |
| 368 | recuperar : RecuperarContrasenaPanel | contenedor : JPanel | add(pasoNueva(), PASO_NUEVA) | Synchronous |  |
| 369 | recuperar : RecuperarContrasenaPanel | cuerpo : JPanel | «create» JPanel(new BorderLayout(0, 16)) | Synchronous · new |  |
| 370 | recuperar : RecuperarContrasenaPanel | cuerpo : JPanel | add(contenedor, BorderLayout.CENTER) | Synchronous |  |
| 371 | recuperar : RecuperarContrasenaPanel | recuperar : RecuperarContrasenaPanel | setCuerpo(cuerpo) | Synchronous |  |
| 372 | recuperar : RecuperarContrasenaPanel | tarjeta : PanelTarjeta | add(cuerpo, BorderLayout.CENTER) | Synchronous |  |
| 373 | panelAcceso : PanelAcceso | : InicioAccesoPanel | «create» InicioAccesoPanel(this) | Synchronous · new |  |
| 374 | : InicioAccesoPanel | : InicioAccesoPanel | MarcoAcceso("ACC-001 · BIENVENIDO", "Acceso a ChibchaWeb", "Ingrese con su cuenta, cree un perfil de cliente nuevo o recupere su contraseña.", 460) | Synchronous |  |
| 375 | : InicioAccesoPanel | tarjeta : PanelTarjeta | «create» PanelTarjeta(new BorderLayout(0, 18)) | Synchronous · new |  |
| 376 | : InicioAccesoPanel | : InicioAccesoPanel | add(tarjeta) | Synchronous |  |
| 377 | : InicioAccesoPanel | cuerpo : JPanel | «create» JPanel() | Synchronous · new |  |
| 378 | : InicioAccesoPanel | ingresar : Boton | «create» Boton("Iniciar sesión", Boton.Variante.PRIMARIO, e -> acceso.mostrar(PanelAcceso.LOGIN)) | Synchronous · new |  |
| 379 | : InicioAccesoPanel | crear : Boton | «create» Boton("Crear perfil de cliente", Boton.Variante.SECUNDARIO, e -> acceso.mostrar(PanelAcceso.REGISTRO)) | Synchronous · new |  |
| 380 | : InicioAccesoPanel | recuperar : Boton | «create» Boton("¿Olvidó su contraseña? Recuperarla", Boton.Variante.FANTASMA, e -> acceso.mostrar(PanelAcceso.RECUPERAR)) | Synchronous · new |  |
| 381 | : InicioAccesoPanel | cuerpo : JPanel | add(ingresar) | Synchronous | loop [b : new Boton[]{ingresar, crear, recuperar}] |
| 382 | : InicioAccesoPanel | cuerpo : JPanel | add(crear) | Synchronous | loop [b : new Boton[]{ingresar, crear, recuperar}] |
| 383 | : InicioAccesoPanel | cuerpo : JPanel | add(recuperar) | Synchronous | loop [b : new Boton[]{ingresar, crear, recuperar}] |
| 384 | : InicioAccesoPanel | : InicioAccesoPanel | setCuerpo(cuerpo) | Synchronous |  |
| 385 | : InicioAccesoPanel | tarjeta : PanelTarjeta | add(cuerpo, BorderLayout.CENTER) | Synchronous |  |
| 386 | panelAcceso : PanelAcceso | contenido : JPanel | add(new InicioAccesoPanel(this), INICIO) | Synchronous |  |
| 387 | panelAcceso : PanelAcceso | contenido : JPanel | add(login, LOGIN) | Synchronous |  |
| 388 | panelAcceso : PanelAcceso | contenido : JPanel | add(registro, REGISTRO) | Synchronous |  |
| 389 | panelAcceso : PanelAcceso | contenido : JPanel | add(recuperar, RECUPERAR) | Synchronous |  |
| 390 | panelAcceso : PanelAcceso | panelAcceso : PanelAcceso | add(contenido, BorderLayout.CENTER) | Synchronous |  |
| 391 | ventana : VentanaPrincipal | contenedor : JPanel | add(panelAcceso, TARJETA_ACCESO) | Synchronous |  |
| 392 | ventana : VentanaPrincipal | ventana : VentanaPrincipal | setContentPane(contenedor) | Synchronous |  |
| 393 | ventana : VentanaPrincipal | ventana : VentanaPrincipal | mostrarAcceso() | Synchronous |  |
| 394 | ventana : VentanaPrincipal | : Sesion | activa() | Synchronous |  |
| 395 | : Sesion | ventana : VentanaPrincipal | activa: boolean | retorno |  |
| 396 | ventana : VentanaPrincipal | gate «alIniciarSesion» de ref ACC-002 Iniciar Sesion | alIniciarSesion() | Synchronous | alt [Sesion.activa()] |
| 397 | gate «alIniciarSesion» de ref ACC-002 Iniciar Sesion | ventana : VentanaPrincipal |  | retorno | alt [Sesion.activa()] |
| 398 | ventana : VentanaPrincipal | panelAcceso : PanelAcceso | mostrar(PanelAcceso.INICIO) | Synchronous | alt [else] |
| 399 | panelAcceso : PanelAcceso | panelAcceso : PanelAcceso | tarjetas.show(contenido, tarjeta) | Synchronous | alt [else] |
| 400 | ventana : VentanaPrincipal | ventana : VentanaPrincipal | raiz.show(contenedor, TARJETA_ACCESO) | Synchronous | alt [else] |
| 401 | : App | ventana : VentanaPrincipal | cargarInterfaz() | Synchronous |  |
| 402 | ventana : VentanaPrincipal | servicios : ServiciosConCasosDeUso | cargarInterfaz() | Synchronous | Boundary try |
| 403 | servicios : ServiciosConCasosDeUso | ventana : VentanaPrincipal | cargarInterfaz: PuertoCargarInterfaz | retorno | Boundary try |
| 404 | ventana : VentanaPrincipal | cargarInterfazControlador : CargarInterfazControlador | cargarInterfaz() | Synchronous | Boundary try |
| 405 | cargarInterfazControlador : CargarInterfazControlador | cargarInterfaz : ServicioCargarInterfaz | cargarInterfaz() | Synchronous | Boundary try |
| 406 | cargarInterfaz : ServicioCargarInterfaz | cargarInterfaz : ServicioCargarInterfaz | cargarDatosInicialesDeEmpresa() | Synchronous | Boundary try › Boundary try |
| 407 | cargarInterfaz : ServicioCargarInterfaz | : LectorParametros | entero(parametros, codigo) | Synchronous | Boundary try › Boundary try › loop [codigo : PARAMETROS_NUMERICOS] |
| 408 | : LectorParametros | parametros : RepositorioParametrosJpa | buscarPorCodigo(codigo) | Synchronous | Boundary try › Boundary try › loop [codigo : PARAMETROS_NUMERICOS] |
| 409 | parametros : RepositorioParametrosJpa | : LectorParametros | Optional<ParametroSistema> | retorno | Boundary try › Boundary try › loop [codigo : PARAMETROS_NUMERICOS] |
| 410 | : LectorParametros | e : CatalogoIncompleto | «create» CatalogoIncompleto("Falta el parámetro " + codigo + ".") | Synchronous · new | Boundary try › Boundary try › loop [codigo : PARAMETROS_NUMERICOS] › alt [Optional vacío] |
| 411 | : LectorParametros | cargarInterfaz : ServicioCargarInterfaz | throw CatalogoIncompleto | retorno | Boundary try › Boundary try › loop [codigo : PARAMETROS_NUMERICOS] › alt [Optional vacío] |
| 412 | : LectorParametros | : ParametroSistema | comoEntero() | Synchronous | Boundary try › Boundary try › loop [codigo : PARAMETROS_NUMERICOS] › alt [else] |
| 413 | : ParametroSistema | : Integer | parseInt(valor.trim()) | Synchronous | Boundary try › Boundary try › loop [codigo : PARAMETROS_NUMERICOS] › alt [else] › Boundary try |
| 414 | : Integer | : ParametroSistema | int | retorno | Boundary try › Boundary try › loop [codigo : PARAMETROS_NUMERICOS] › alt [else] › Boundary try |
| 415 | : ParametroSistema | e : CatalogoIncompleto | «create» CatalogoIncompleto("El parámetro " + codigo() + " no es numérico: " + valor + ".") | Synchronous · new | Boundary try › Boundary try › loop [codigo : PARAMETROS_NUMERICOS] › alt [else] › opt [catch (NumberFormatException e)] |
| 416 | : ParametroSistema | cargarInterfaz : ServicioCargarInterfaz | throw CatalogoIncompleto | retorno | Boundary try › Boundary try › loop [codigo : PARAMETROS_NUMERICOS] › alt [else] › opt [catch (NumberFormatException e)] |
| 417 | : ParametroSistema | : LectorParametros | int | retorno | Boundary try › Boundary try › loop [codigo : PARAMETROS_NUMERICOS] › alt [else] |
| 418 | : LectorParametros | cargarInterfaz : ServicioCargarInterfaz | entero: int | retorno | Boundary try › Boundary try › loop [codigo : PARAMETROS_NUMERICOS] |
| 419 | cargarInterfaz : ServicioCargarInterfaz | e : CatalogoIncompleto | «create» CatalogoIncompleto("El parámetro " + codigo + " debe ser un número mayor que cero.") | Synchronous · new | Boundary try › Boundary try › loop [codigo : PARAMETROS_NUMERICOS] › opt [LectorParametros.entero(parametros, codigo) <= 0] |
| 420 | cargarInterfaz : ServicioCargarInterfaz | cargarInterfaz : ServicioCargarInterfaz | throw CatalogoIncompleto | retorno | Boundary try › Boundary try › loop [codigo : PARAMETROS_NUMERICOS] › opt [LectorParametros.entero(parametros, codigo) <= 0] |
| 421 | cargarInterfaz : ServicioCargarInterfaz | : LectorParametros | texto(parametros, ParametroSistema.ROL_CLIENTE) | Synchronous | Boundary try › Boundary try |
| 422 | : LectorParametros | parametros : RepositorioParametrosJpa | buscarPorCodigo(codigo) | Synchronous | Boundary try › Boundary try |
| 423 | parametros : RepositorioParametrosJpa | : LectorParametros | Optional<ParametroSistema> | retorno | Boundary try › Boundary try |
| 424 | : LectorParametros | e : CatalogoIncompleto | «create» CatalogoIncompleto("Falta el parámetro " + codigo + ".") | Synchronous · new | Boundary try › Boundary try › alt [Optional vacío] |
| 425 | : LectorParametros | cargarInterfaz : ServicioCargarInterfaz | throw CatalogoIncompleto | retorno | Boundary try › Boundary try › alt [Optional vacío] |
| 426 | : LectorParametros | : ParametroSistema | valor() | Synchronous | Boundary try › Boundary try › alt [else] |
| 427 | : ParametroSistema | : LectorParametros | String | retorno | Boundary try › Boundary try › alt [else] |
| 428 | : LectorParametros | cargarInterfaz : ServicioCargarInterfaz | rolCliente: String | retorno | Boundary try › Boundary try |
| 429 | cargarInterfaz : ServicioCargarInterfaz | roles : RepositorioRolesJpa | buscarPorCodigo(rolCliente) | Synchronous | Boundary try › Boundary try |
| 430 | roles : RepositorioRolesJpa | cargarInterfaz : ServicioCargarInterfaz | Optional<Rol> | retorno | Boundary try › Boundary try |
| 431 | cargarInterfaz : ServicioCargarInterfaz | e : CatalogoIncompleto | «create» CatalogoIncompleto("El rol " + rolCliente + " del parámetro " + ParametroSistema.ROL_CLIENTE + " no existe.") | Synchronous · new | Boundary try › Boundary try › opt [roles.buscarPorCodigo(rolCliente).isEmpty()] |
| 432 | cargarInterfaz : ServicioCargarInterfaz | cargarInterfaz : ServicioCargarInterfaz | throw CatalogoIncompleto | retorno | Boundary try › Boundary try › opt [roles.buscarPorCodigo(rolCliente).isEmpty()] |
| 433 | cargarInterfaz : ServicioCargarInterfaz | r : ResultadoCargaInterfaz | «create» ResultadoCargaInterfaz.cargada() | Synchronous · new | Boundary try › Boundary try |
| 434 | cargarInterfaz : ServicioCargarInterfaz | e : CatalogoIncompleto | getMessage() | Synchronous | Boundary try › alt [catch (CatalogoIncompleto e) FE-1] |
| 435 | cargarInterfaz : ServicioCargarInterfaz | r : ResultadoCargaInterfaz | «create» ResultadoCargaInterfaz.fallo(CodigoCargaInterfaz.DATOS_INICIALES_INCOMPLETOS, e.getMessage()) | Synchronous · new | Boundary try › alt [catch (CatalogoIncompleto e) FE-1] |
| 436 | cargarInterfaz : ServicioCargarInterfaz | r : ResultadoCargaInterfaz | «create» ResultadoCargaInterfaz.fallo(CodigoCargaInterfaz.ERROR_CONEXION_BD, e.getMessage()) | Synchronous · new | Boundary try › alt [catch (ErrorAccesoDatos e) FE-2] |
| 437 | cargarInterfaz : ServicioCargarInterfaz | cargarInterfazControlador : CargarInterfazControlador | r: ResultadoCargaInterfaz | retorno | Boundary try |
| 438 | cargarInterfazControlador : CargarInterfazControlador | r : ResultadoCargaInterfaz | codigo() | Synchronous | Boundary try |
| 439 | cargarInterfazControlador : CargarInterfazControlador | r : ResultadoCargaInterfaz | mensaje() | Synchronous | Boundary try › alt [r.codigo() == CodigoCargaInterfaz.ERROR_CONEXION_BD] |
| 440 | cargarInterfazControlador : CargarInterfazControlador | e : ExcepcionBaseDatos | «create» ExcepcionBaseDatos(r.mensaje()) | Synchronous · new | Boundary try › alt [r.codigo() == CodigoCargaInterfaz.ERROR_CONEXION_BD] |
| 441 | cargarInterfazControlador : CargarInterfazControlador | ventana : VentanaPrincipal | throw ExcepcionBaseDatos | retorno | Boundary try › alt [r.codigo() == CodigoCargaInterfaz.ERROR_CONEXION_BD] |
| 442 | cargarInterfazControlador : CargarInterfazControlador | r : ResultadoCargaInterfaz | mensaje() | Synchronous | Boundary try › alt [r.codigo() == CodigoCargaInterfaz.DATOS_INICIALES_INCOMPLETOS] |
| 443 | cargarInterfazControlador : CargarInterfazControlador | e : ExcepcionNegocio | «create» ExcepcionNegocio(r.mensaje()) | Synchronous · new | Boundary try › alt [r.codigo() == CodigoCargaInterfaz.DATOS_INICIALES_INCOMPLETOS] |
| 444 | cargarInterfazControlador : CargarInterfazControlador | ventana : VentanaPrincipal | throw ExcepcionNegocio | retorno | Boundary try › alt [r.codigo() == CodigoCargaInterfaz.DATOS_INICIALES_INCOMPLETOS] |
| 445 | ventana : VentanaPrincipal | : App | true | retorno | Boundary try |
| 446 | ventana : VentanaPrincipal | e : ExcepcionBaseDatos | getMessage() | Synchronous | alt [catch (ExcepcionBaseDatos e) FE-2] |
| 447 | ventana : VentanaPrincipal | : Mensajes | errorBaseDatos(this, e.getMessage()) | Synchronous | alt [catch (ExcepcionBaseDatos e) FE-2] |
| 448 | ventana : VentanaPrincipal | : App | false | retorno | alt [catch (ExcepcionBaseDatos e) FE-2] |
| 449 | ventana : VentanaPrincipal | e : ExcepcionNegocio | getMessage() | Synchronous | alt [catch (ExcepcionNegocio e) FE-1] |
| 450 | ventana : VentanaPrincipal | : Mensajes | error(this, "Datos iniciales incompletos", e.getMessage()) | Synchronous | alt [catch (ExcepcionNegocio e) FE-1] |
| 451 | ventana : VentanaPrincipal | : App | false | retorno | alt [catch (ExcepcionNegocio e) FE-1] |
| 452 | ventana : VentanaPrincipal | : Mensajes | error(this, "Error al cargar la interfaz", String.valueOf(e.getMessage())) | Synchronous | alt [catch (RuntimeException e)] |
| 453 | ventana : VentanaPrincipal | : App | false | retorno | alt [catch (RuntimeException e)] |
| 454 | : App | : System | exit(1) | Synchronous | alt [!ventana.cargarInterfaz()] |
| 455 | : App | ventana : VentanaPrincipal | setVisible(true) | Synchronous | alt [else] |

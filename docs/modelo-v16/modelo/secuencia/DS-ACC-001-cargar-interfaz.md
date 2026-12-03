<!-- Generado por scripts/ea_export.py desde Nuevo_Modelado_and-CL_01_12_2026_v16.qea. NO EDITAR A MANO: se regenera desde el modelo. -->


# DS-ACC-001 Cargar Interfaz

- **ID estable:** `DS-ACC-001` · **ea_guid:** `{BF18D5EB-0725-4C30-9AB0-BDCAB4A0898B}`
- **Caso de uso:** CU-ACC-001 Cargar Interfaz

DS-ACC-001 («Iniciar aplicación»): App.main hasta ventana.setVisible(true). Fuente: App.java, VentanaPrincipal.java, PanelAcceso.java y sus pantallas, CargarInterfazControlador.java, CargarInterfaz.java.

## Lifelines

| # | Lifeline | Tipo | Estereotipo | Clasificador | Nota |
|---|---|---|---|---|---|
| 1 | Usuario | Actor |  | Usuario | Persona que abre la aplicación. |
| 2 |  | Sequence |  | App | Clase App (composition root): métodos estáticos main y componerServicios. |
| 3 |  | Sequence |  | ManejadorErroresInesperados | Clase con métodos estáticos. |
| 4 |  | Sequence |  | JOptionPane | Clase de Swing (métodos estáticos). |
| 5 |  | Sequence |  | System | java.lang.System (métodos estáticos). |
| 6 | catalogosJpa | Sequence |  | RepositoriosCatalogoJpa | RepositoriosCatalogoJpa catalogosJpa = new RepositoriosCatalogoJpa(fabrica). |
| 7 |  | Sequence |  | IRepositorioTiposIdentificacion | Objeto lambda que devuelve catalogosJpa.tiposIdentificacion() (RepositoriosCatalogoJpa); no tiene clase propia, por eso no tiene «create»: llega como valor de r |
| 8 |  | Sequence |  | IRepositorioFranquicias | Objeto lambda que devuelve catalogosJpa.franquicias() (RepositoriosCatalogoJpa); no tiene clase propia, por eso no tiene «create»: llega como valor de retorno. |
| 9 |  | Sequence |  | IRepositorioPlanesHosting | Objeto lambda que devuelve catalogosJpa.planes() (RepositoriosCatalogoJpa); no tiene clase propia, por eso no tiene «create»: llega como valor de retorno. |
| 10 |  | Sequence |  | IRepositorioPeriodosPago | Objeto lambda que devuelve catalogosJpa.periodos() (RepositoriosCatalogoJpa); no tiene clase propia, por eso no tiene «create»: llega como valor de retorno. |
| 11 | catalogos | Sequence |  | CatalogosPerfil | CatalogosPerfil catalogos (record con los Repository de los catálogos). |
| 12 | personas | Sequence |  | PersonasConEspejoGui | IRepositorioPersonas personas = new PersonasConEspejoGui(personasJpa, gui.personas()). |
| 13 | usuarios | Sequence |  | UsuariosEnTransicion | UsuariosEnTransicion usuarios = new UsuariosEnTransicion(usuariosJpa, gui.usuarios(), almacen). |
| 14 | parametros | Sequence |  | RepositorioParametrosJpa | IRepositorioParametros parametros = new RepositorioParametrosJpa(fabrica). |
| 15 | reloj | Sequence |  | RelojDelSistema | RelojDelSistema reloj = new RelojDelSistema(). |
| 16 | franquicia | Sequence |  | PasarelaPagoSimulada | PasarelaPagoSimulada franquicia = new PasarelaPagoSimulada(). |
| 17 | verificarTarjeta | Sequence |  | VerificarTarjeta | VerificarTarjeta verificarTarjeta = new VerificarTarjeta(franquicia, reloj). |
| 18 | validarRegistro | Sequence |  | ValidarDatos | ValidarDatos validarRegistro = new ValidarDatos(catalogos, personas, usuarios, verificarTarjeta): ACC-005 incluido por ACC-004 (valida contra PostgreSQL). |
| 19 | ensamblador | Sequence |  | EnsambladorPersona | Campo ensamblador de ValidarDatos (validarRegistro). |
| 20 | iniciarSesion | Sequence |  | IniciarSesion | IniciarSesion iniciarSesion = new IniciarSesion(usuarios, personas, parametros, reloj). |
| 21 | correo | Sequence |  | BandejaCorreoSimulada | BandejaCorreoSimulada correo = new BandejaCorreoSimulada(). |
| 22 |  | Sequence |  | GeneradorCodigoAleatorio | new GeneradorCodigoAleatorio(), argumento de EnviarCodigoVerificacion (campo generador). |
| 23 | enviarCodigo | Sequence |  | EnviarCodigoVerificacion | EnviarCodigoVerificacion enviarCodigo = new EnviarCodigoVerificacion(parametros, reloj, new GeneradorCodigoAleatorio(), correo). |
| 24 | verificarCodigo | Sequence |  | VerificarCodigo | VerificarCodigo verificarCodigo = new VerificarCodigo(parametros, reloj). |
| 25 | bandeja | Sequence |  | PuertoBandejaCorreo | PuertoBandejaCorreo bandeja = destinatario -> correo.ultimoPara(destinatario).map(…): lambda de App.componerServicios; no tiene clase propia, por eso no tiene « |
| 26 | verificaciones | Sequence |  | VerificacionesRecientes | VerificacionesRecientes verificaciones = new VerificacionesRecientes(). |
| 27 |  | Sequence |  | RepositorioRolesJpa | new RepositorioRolesJpa(fabrica), argumento roles de CrearPerfilCliente. |
| 28 |  | Sequence |  | GeneradorSalAleatoria | new GeneradorSalAleatoria(), argumento generadorSal de CrearPerfilCliente. |
| 29 | crearPerfil | Sequence |  | CrearPerfilCliente | CrearPerfilCliente crearPerfil = new CrearPerfilCliente(validarRegistro, catalogos, personas, new RepositorioRolesJpa(fabrica), parametros, new GeneradorSalAlea |
| 30 | ensamblador | Sequence |  | EnsambladorPersona | Campo ensamblador de CrearPerfilCliente (crearPerfil): otro objeto, distinto del de ValidarDatos. |
| 31 | validarRegistroCliente | Sequence |  | ValidarRegistroCliente | ValidarRegistroCliente validarRegistroCliente = new ValidarRegistroCliente(validarRegistro). |
| 32 | simulados | Sequence |  | ServiciosSimulados | new ServiciosSimulados(), primer argumento de ServiciosConCasosDeUso. |
| 33 |  | Sequence |  | SesionSimulada | new SesionSimulada(), argumento de IniciarSesionControlador (campo sesionGui). |
| 34 |  | Sequence |  | IniciarSesionControlador | new IniciarSesionControlador(iniciarSesion, new SesionSimulada()), argumento de ServiciosConCasosDeUso; IniciarSesionPanel lo guarda en su campo servicio. |
| 35 | roles | Sequence |  | RepositorioRolesJpa | new RepositorioRolesJpa(fabrica), argumento de CargarInterfaz. |
| 36 | cargarInterfaz | Sequence |  | CargarInterfaz | Interactor de CU-ACC-001. |
| 37 | cargarInterfazControlador | Sequence |  | CargarInterfazControlador | Implementa PuertoCargarInterfaz; ServiciosConCasosDeUso lo guarda en su campo cargarInterfaz. |
| 38 | servicios | Sequence |  | ServiciosConCasosDeUso | ServiciosPresentacion servicios: lo devuelve App.componerServicios(). |
| 39 |  | Sequence |  | SwingUtilities | Clase de Swing (métodos estáticos). |
| 40 |  | Sequence |  | Tema | Clase con métodos estáticos. |
| 41 | ventana | Sequence |  | VentanaPrincipal | JFrame principal de la aplicación. |
| 42 | contenedor | Sequence |  | JPanel | Campo contenedor de VentanaPrincipal (CardLayout raiz). |
| 43 | panelAcceso | Sequence |  | PanelAcceso | Campo panelAcceso de VentanaPrincipal. |
| 44 |  | Sequence |  | Sesion | controlador.simulado.servicio.Sesion: sesión de la GUI (métodos estáticos). |
| 45 |  | Sequence |  | LectorParametros | Clase con métodos estáticos (paquete de los casos de uso). |
| 46 |  | Sequence |  | ParametroSistema | Cada ParametroSistema lo ejemplifica RepositorioParametrosJpa.buscarPorCodigo (Hibernate lee ParametroSistemaJpa y MapeadorJpa.parametro crea el objeto del domi |
| 47 | e | Sequence |  | CatalogoIncompleto | Se lanza en una sola de sus ramas (cada «create» está en una rama excluyente); CargarInterfaz.ejecutar la atrapa como e. |
| 48 | r | Sequence |  | ResultadoCargaInterfaz | Record que devuelve CargarInterfaz.ejecutar(); cada «create» está en una rama excluyente. |
| 49 | e | Sequence |  | ExcepcionBaseDatos | La lanza CargarInterfazControlador; VentanaPrincipal la atrapa como e. |
| 50 | e | Sequence |  | ExcepcionNegocio | La lanza CargarInterfazControlador; VentanaPrincipal la atrapa como e. |
| 51 |  | Sequence |  | Mensajes | Clase con métodos estáticos (diálogos). |
| 52 | contenido | Sequence |  | JPanel | Campo contenido de PanelAcceso (CardLayout tarjetas). |
| 53 | login | Sequence |  | IniciarSesionPanel | Campo login de PanelAcceso. |
| 54 | registro | Sequence |  | CrearPerfilPanel | Campo registro de PanelAcceso. |
| 55 | recuperar | Sequence |  | RecuperarContrasenaPanel | Campo recuperar de PanelAcceso. |
| 56 |  | Sequence |  | InicioAccesoPanel | new InicioAccesoPanel(this): pantalla de opciones de acceso (sin variable en el código). |
| 57 | tarjeta | Sequence |  | PanelTarjeta | Campo tarjeta de MarcoAcceso (clase anónima de PanelTarjeta). |
| 58 | usuario | Sequence |  | CampoTexto | Campo usuario de IniciarSesionPanel. |
| 59 | clave | Sequence |  | CampoClave | Campo clave de IniciarSesionPanel. |
| 60 | mostrar | Sequence |  | JCheckBox | Campo mostrar de IniciarSesionPanel. |
| 61 | f | Sequence |  | FormularioBuilder | Variable local del constructor de IniciarSesionPanel. |
| 62 | panel | Sequence |  | JPanel | Campo panel de FormularioBuilder (GridBagLayout). |
| 63 | ingresar | Sequence |  | Boton | Botón «Ingresar» de IniciarSesionPanel (variable local). |
| 64 | cancelar | Sequence |  | Boton | Botón «Cancelar» de IniciarSesionPanel (variable local). |
| 65 | olvido | Sequence |  | Boton | Botón «¿Olvidó su contraseña?» de IniciarSesionPanel (variable local). |
| 66 | pie | Sequence |  | JPanel | Variable local del constructor. |
| 67 |  | Sequence |  | Componentes | Clase con métodos estáticos. |
| 68 | p | Sequence |  | JPanel | Fila de botones que devuelve Componentes.filaBotones (cancelar, ingresar). |
| 69 | servicio | Sequence |  | CrearPerfilControlador | Campo servicio (PuertoCrearPerfil) de CrearPerfilPanel; lo ejemplifica el Supplier crearPerfil de App.componerServicios al llamar ServiciosConCasosDeUso.crearPe |
| 70 | catalogos | Sequence |  | AlmacenSimulado | PuertoCatalogos que recibe FormularioPerfil (ServiciosSimulados.catalogos() devuelve new AlmacenSimulado()). |
| 71 | formulario | Sequence |  | FormularioPerfil | Campo formulario de CrearPerfilPanel. |
| 72 | identificacion | Sequence |  | CampoTexto | Campo identificacion de FormularioPerfil. |
| 73 | nombre | Sequence |  | CampoTexto | Campo nombre de FormularioPerfil. |
| 74 | telefono | Sequence |  | CampoTexto | Campo telefono de FormularioPerfil. |
| 75 | correo | Sequence |  | CampoTexto | Campo correo de FormularioPerfil. |
| 76 | direccion | Sequence |  | CampoTexto | Campo direccion de FormularioPerfil. |
| 77 | ciudad | Sequence |  | CampoTexto | Campo ciudad de FormularioPerfil. |
| 78 | departamento | Sequence |  | CampoTexto | Campo departamento de FormularioPerfil. |
| 79 | pais | Sequence |  | CampoTexto | Campo pais de FormularioPerfil. |
| 80 | codigoPostal | Sequence |  | CampoTexto | Campo codigoPostal de FormularioPerfil. |
| 81 | usuario | Sequence |  | CampoTexto | Campo usuario de FormularioPerfil. |
| 82 | codigoEmpleado | Sequence |  | CampoTexto | Campo codigoEmpleado de FormularioPerfil. |
| 83 | codigoDistribuidor | Sequence |  | CampoTexto | Campo codigoDistribuidor de FormularioPerfil. |
| 84 | actualizarTarjeta | Sequence |  | JCheckBox | Campo actualizarTarjeta de FormularioPerfil. |
| 85 | numeroTarjeta | Sequence |  | CampoTexto | Campo numeroTarjeta de FormularioPerfil. |
| 86 | titular | Sequence |  | CampoTexto | Campo titular de FormularioPerfil. |
| 87 | cvv | Sequence |  | CampoClave | Campo cvv de FormularioPerfil. |
| 88 | tipoId | Sequence |  | JComboBox | Campo tipoId de FormularioPerfil (Componentes.combo). |
| 89 | area | Sequence |  | JComboBox | Campo area de FormularioPerfil (Componentes.combo). |
| 90 | nivel | Sequence |  | JComboBox | Campo nivel de FormularioPerfil (Componentes.combo). |
| 91 | plan | Sequence |  | JComboBox | Campo plan de FormularioPerfil (Componentes.combo). |
| 92 | periodo | Sequence |  | JComboBox | Campo periodo de FormularioPerfil (Componentes.combo). |
| 93 | franquicia | Sequence |  | JComboBox | Campo franquicia de FormularioPerfil (Componentes.combo). |
| 94 | mes | Sequence |  | JComboBox | Campo mes de FormularioPerfil (Componentes.combo). |
| 95 | anio | Sequence |  | JComboBox | Campo anio de FormularioPerfil (Componentes.combo). |
| 96 | clave | Sequence |  | CampoClave | Campo clave de FormularioPerfil. |
| 97 | confirmacion | Sequence |  | CampoClave | Campo confirmacion de FormularioPerfil. |
| 98 | f | Sequence |  | FormularioBuilder | Variable local de FormularioPerfil.construir. |
| 99 | panel | Sequence |  | JPanel | Campo panel de FormularioBuilder (GridBagLayout). |
| 100 | venc | Sequence |  | JPanel | Variable local de FormularioPerfil.construir (mes y año). |
| 101 |  | Sequence |  | EncabezadoVista | new EncabezadoVista(...) en CrearPerfilPanel (sin variable). |
| 102 | textos | Sequence |  | JPanel | Variable local del constructor de EncabezadoVista. |
| 103 | volver | Sequence |  | Boton | Botón «← Volver» de EncabezadoVista (variable local). |
| 104 | tarjeta | Sequence |  | PanelTarjeta | Variable local del constructor de CrearPerfilPanel. |
| 105 |  | Sequence |  | PanelDesplazable | new PanelDesplazable(contenido) en Componentes.desplazable. |
| 106 | desplazamiento | Sequence |  | JScrollPane | Campo desplazamiento de CrearPerfilPanel (variable s en Componentes.desplazable). |
| 107 | confirmar | Sequence |  | Boton | Botón «Confirmar» de CrearPerfilPanel (variable local). |
| 108 | cancelar | Sequence |  | Boton | Botón «Cancelar» de CrearPerfilPanel (variable local). |
| 109 | p | Sequence |  | JPanel | Fila de botones que devuelve Componentes.filaBotones (cancelar, confirmar). |
| 110 | tarjeta | Sequence |  | PanelTarjeta | Campo tarjeta de MarcoAcceso (clase anónima de PanelTarjeta). |
| 111 | contenedor | Sequence |  | JPanel | Campo contenedor de RecuperarContrasenaPanel (CardLayout pasos). |
| 112 | cuenta | Sequence |  | CampoTexto | Campo cuenta de RecuperarContrasenaPanel. |
| 113 | nueva | Sequence |  | CampoClave | Campo nueva de RecuperarContrasenaPanel. |
| 114 | confirmar | Sequence |  | CampoClave | Campo confirmar de RecuperarContrasenaPanel. |
| 115 | servicio | Sequence |  | RecuperarContrasenaControlador | Campo servicio (PuertoRecuperarContrasena); lo ejemplifica el Supplier recuperarContrasena de App.componerServicios. |
| 116 | p | Sequence |  | JPanel | Variable local de pasoSolicitar(). |
| 117 | f | Sequence |  | FormularioBuilder | Variable local de pasoSolicitar(). |
| 118 | panel | Sequence |  | JPanel | Campo panel de FormularioBuilder. |
| 119 |  | Sequence |  | Boton | new Boton("Cancelar", …) en pasoSolicitar() (sin variable). |
| 120 |  | Sequence |  | Boton | new Boton("Enviar", …) en pasoSolicitar() (sin variable). |
| 121 | p | Sequence |  | JPanel | Fila de botones de Componentes.filaBotones en pasoSolicitar(). |
| 122 | p | Sequence |  | JPanel | Variable local de pasoEnlace(). |
| 123 |  | Sequence |  | Boton | new Boton("Cancelar", …) en pasoEnlace() (sin variable). |
| 124 |  | Sequence |  | Boton | new Boton("Abrir enlace de recuperación", …) en pasoEnlace() (sin variable). |
| 125 | p | Sequence |  | JPanel | Fila de botones de Componentes.filaBotones en pasoEnlace(). |
| 126 | p | Sequence |  | JPanel | Variable local de pasoNueva(). |
| 127 | f | Sequence |  | FormularioBuilder | Variable local de pasoNueva(). |
| 128 | panel | Sequence |  | JPanel | Campo panel de FormularioBuilder. |
| 129 |  | Sequence |  | Boton | new Boton("Cancelar", …) en pasoNueva() (sin variable). |
| 130 |  | Sequence |  | Boton | new Boton("Guardar", …) en pasoNueva() (sin variable). |
| 131 | p | Sequence |  | JPanel | Fila de botones de Componentes.filaBotones en pasoNueva(). |
| 132 | cuerpo | Sequence |  | JPanel | Variable local del constructor. |
| 133 | tarjeta | Sequence |  | PanelTarjeta | Campo tarjeta de MarcoAcceso (clase anónima de PanelTarjeta). |
| 134 | cuerpo | Sequence |  | JPanel | Variable local del constructor. |
| 135 | ingresar | Sequence |  | Boton | Botón «Iniciar sesión» de InicioAccesoPanel (variable local). |
| 136 | crear | Sequence |  | Boton | Botón «Crear perfil de cliente» de InicioAccesoPanel (variable local). |
| 137 | recuperar | Sequence |  | Boton | Botón «¿Olvidó su contraseña? Recuperarla» de InicioAccesoPanel (variable local). |
| 138 |  | Sequence |  | Integer | java.lang.Integer (métodos estáticos). |

## Referencias (ref)

- ACC-002 Iniciar Sesion

## Fragmentos combinados

- **seq** [try] — App.main(): try { servicios = componerServicios(); } catch (PersistenceException | ErrorAccesoDatos e) { … } catch (RuntimeException e) { … }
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
- **seq** [try] — VentanaPrincipal.cargarInterfaz(): try { servicios.cargarInterfaz().cargarInterfaz(); return true; } catch (ExcepcionBaseDatos e) … catch (ExcepcionNegocio e) … catch (RuntimeException e) …; return false.
- **seq** [try] — CargarInterfaz.ejecutar(): try / catch (CatalogoIncompleto) / catch (ErrorAccesoDatos). ErrorAccesoDatos la lanza AccesoJpa dentro de buscarPorCodigo cuando falla la base de datos.
- **loop** [codigo : PARAMETROS_NUMERICOS] — MAX_INTENTOS_SESION, MAX_ENVIOS_CODIGO, MAX_INTENTOS_CODIGO, VIGENCIA_TOKEN_MINUTOS.
- **alt** [Optional vacío] | [else] — 
- **seq** [try] — ParametroSistema.comoEntero(): try / catch (NumberFormatException e).
- **opt** [catch (NumberFormatException e)] — 
- **opt** [LectorParametros.entero(parametros, codigo) <= 0] — 
- **alt** [Optional vacío] | [else] — 
- **opt** [roles.buscarPorCodigo(rolCliente).isEmpty()] — 
- **alt** [catch (CatalogoIncompleto e)]  FE-1 | [catch (ErrorAccesoDatos e)]  FE-2 — 
- **alt** [r.codigo() == CodigoCargaInterfaz.ERROR_CONEXION_BD] | [r.codigo() == CodigoCargaInterfaz.DATOS_INICIALES_INCOMPLETOS] — 
- **alt** [catch (ExcepcionBaseDatos e)]  FE-2 | [catch (ExcepcionNegocio e)]  FE-1 | [catch (RuntimeException e)] — 
- **alt** [!ventana.cargarInterfaz()] | [else] — DA-ACC-001: «¿Datos iniciales completos?» No → cerrar la aplicación; Sí → «Mostrar opciones de acceso».

## Mensajes

| # | Desde | Hacia | Mensaje | Tipo | Fragmento(s) |
|---|---|---|---|---|---|
| 1 | Usuario | : App | main(args) | Synchronous |  |
| 2 | : App | : ManejadorErroresInesperados | instalar() | Synchronous |  |
| 3 | : App | : App | componerServicios() | Synchronous | seq [try] |
| 4 | : App | : App | componerServicios(UnidadPersistencia.crear(ESQUEMA, GENERACION_ESQUEMA)) | Synchronous | seq [try] |
| 5 | : App | catalogosJpa : RepositoriosCatalogoJpa | «create» RepositoriosCatalogoJpa(fabrica) | Synchronous · new | seq [try] |
| 6 | : App | catalogosJpa : RepositoriosCatalogoJpa | tiposIdentificacion() | Synchronous | seq [try] |
| 7 | catalogosJpa : RepositoriosCatalogoJpa | : App | tiposIdentificacion: IRepositorioTiposIdentificacion | retorno | seq [try] |
| 8 | : App | catalogosJpa : RepositoriosCatalogoJpa | franquicias() | Synchronous | seq [try] |
| 9 | catalogosJpa : RepositoriosCatalogoJpa | : App | franquicias: IRepositorioFranquicias | retorno | seq [try] |
| 10 | : App | catalogosJpa : RepositoriosCatalogoJpa | planes() | Synchronous | seq [try] |
| 11 | catalogosJpa : RepositoriosCatalogoJpa | : App | planes: IRepositorioPlanesHosting | retorno | seq [try] |
| 12 | : App | catalogosJpa : RepositoriosCatalogoJpa | periodos() | Synchronous | seq [try] |
| 13 | catalogosJpa : RepositoriosCatalogoJpa | : App | periodos: IRepositorioPeriodosPago | retorno | seq [try] |
| 14 | : App | catalogos : CatalogosPerfil | «create» CatalogosPerfil(catalogosJpa.tiposIdentificacion(), catalogosJpa.franquicias(), …, catalogosJpa.periodos()) | Synchronous · new | seq [try] |
| 15 | : App | personas : PersonasConEspejoGui | «create» PersonasConEspejoGui(personasJpa, gui.personas()) | Synchronous · new | seq [try] |
| 16 | : App | usuarios : UsuariosEnTransicion | «create» UsuariosEnTransicion(usuariosJpa, gui.usuarios(), almacen) | Synchronous · new | seq [try] |
| 17 | : App | parametros : RepositorioParametrosJpa | «create» RepositorioParametrosJpa(fabrica) | Synchronous · new | seq [try] |
| 18 | : App | reloj : RelojDelSistema | «create» RelojDelSistema() | Synchronous · new | seq [try] |
| 19 | : App | franquicia : PasarelaPagoSimulada | «create» PasarelaPagoSimulada() | Synchronous · new | seq [try] |
| 20 | : App | verificarTarjeta : VerificarTarjeta | «create» VerificarTarjeta(franquicia, reloj) | Synchronous · new | seq [try] |
| 21 | : App | validarRegistro : ValidarDatos | «create» ValidarDatos(catalogos, personas, usuarios, verificarTarjeta) | Synchronous · new | seq [try] |
| 22 | validarRegistro : ValidarDatos | ensamblador : EnsambladorPersona | «create» EnsambladorPersona(Objects.requireNonNull(catalogos, "catalogos"), personas) | Synchronous · new | seq [try] |
| 23 | : App | iniciarSesion : IniciarSesion | «create» IniciarSesion(usuarios, personas, parametros, reloj) | Synchronous · new | seq [try] |
| 24 | : App | correo : BandejaCorreoSimulada | «create» BandejaCorreoSimulada() | Synchronous · new | seq [try] |
| 25 | : App | : GeneradorCodigoAleatorio | «create» GeneradorCodigoAleatorio() | Synchronous · new | seq [try] |
| 26 | : App | enviarCodigo : EnviarCodigoVerificacion | «create» EnviarCodigoVerificacion(parametros, reloj, new GeneradorCodigoAleatorio(), correo) | Synchronous · new | seq [try] |
| 27 | : App | verificarCodigo : VerificarCodigo | «create» VerificarCodigo(parametros, reloj) | Synchronous · new | seq [try] |
| 28 | : App | verificaciones : VerificacionesRecientes | «create» VerificacionesRecientes() | Synchronous · new | seq [try] |
| 29 | : App | : RepositorioRolesJpa | «create» RepositorioRolesJpa(fabrica) | Synchronous · new | seq [try] |
| 30 | : App | : GeneradorSalAleatoria | «create» GeneradorSalAleatoria() | Synchronous · new | seq [try] |
| 31 | : App | crearPerfil : CrearPerfilCliente | «create» CrearPerfilCliente(validarRegistro, catalogos, personas, new RepositorioRolesJpa(fabrica), parametros, new GeneradorSalAleatoria()) | Synchronous · new | seq [try] |
| 32 | crearPerfil : CrearPerfilCliente | ensamblador : EnsambladorPersona | «create» EnsambladorPersona(Objects.requireNonNull(catalogos, "catalogos"), personas) | Synchronous · new | seq [try] |
| 33 | : App | validarRegistroCliente : ValidarRegistroCliente | «create» ValidarRegistroCliente(validarRegistro) | Synchronous · new | seq [try] |
| 34 | : App | simulados : ServiciosSimulados | «create» ServiciosSimulados() | Synchronous · new | seq [try] |
| 35 | : App | : SesionSimulada | «create» SesionSimulada() | Synchronous · new | seq [try] |
| 36 | : App | : IniciarSesionControlador | «create» IniciarSesionControlador(iniciarSesion, new SesionSimulada()) | Synchronous · new | seq [try] |
| 37 | : App | roles : RepositorioRolesJpa | «create» RepositorioRolesJpa(fabrica) | Synchronous · new | seq [try] |
| 38 | : App | cargarInterfaz : CargarInterfaz | «create» CargarInterfaz(parametros, new RepositorioRolesJpa(fabrica)) | Synchronous · new | seq [try] |
| 39 | : App | cargarInterfazControlador : CargarInterfazControlador | «create» CargarInterfazControlador(new CargarInterfaz(parametros, new RepositorioRolesJpa(fabrica))) | Synchronous · new | seq [try] |
| 40 | : App | servicios : ServiciosConCasosDeUso | «create» ServiciosConCasosDeUso(new ServiciosSimulados(), new ValidarDatosControlador(validarEnLaGui), new IniciarSesionControlador(…), destino -> { … }, () -> new CrearPerfilControlador(…), …, new CargarInterfazControlador(…), …, soporte) | Synchronous · new | seq [try] |
| 41 | : App | : App | servicios: ServiciosPresentacion | retorno | seq [try] |
| 42 | : App | : JOptionPane | showMessageDialog(null, MENSAJE_SIN_BASE, "Error de base de datos", JOptionPane.ERROR_MESSAGE) | Synchronous | alt [catch (PersistenceException \| ErrorAccesoDatos e)] |
| 43 | : App | : System | exit(1) | Synchronous | alt [catch (PersistenceException \| ErrorAccesoDatos e)] |
| 44 | : App | : App | REGISTRO_APP.log(Level.SEVERE, "No se pudo iniciar ChibchaWeb", e) | Synchronous | alt [catch (RuntimeException e)] |
| 45 | : App | : ManejadorErroresInesperados | detalle(e) | Synchronous | alt [catch (RuntimeException e)] |
| 46 | : ManejadorErroresInesperados | : App | detalle: String | retorno | alt [catch (RuntimeException e)] |
| 47 | : App | : JOptionPane | showMessageDialog(null, MENSAJE_ARRANQUE + ManejadorErroresInesperados.detalle(e), "Error al iniciar", JOptionPane.ERROR_MESSAGE) | Synchronous | alt [catch (RuntimeException e)] |
| 48 | : App | : System | exit(1) | Synchronous | alt [catch (RuntimeException e)] |
| 49 | : App | : SwingUtilities | invokeLater(() -> { … }) | Synchronous |  |
| 50 | : App | : Tema | instalar() | Synchronous |  |
| 51 | : App | ventana : VentanaPrincipal | «create» VentanaPrincipal(servicios) | Synchronous · new |  |
| 52 | ventana : VentanaPrincipal | contenedor : JPanel | «create» JPanel(raiz) | Synchronous · new |  |
| 53 | ventana : VentanaPrincipal | ventana : VentanaPrincipal | setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE) | Synchronous |  |
| 54 | ventana : VentanaPrincipal | panelAcceso : PanelAcceso | «create» PanelAcceso(this) | Synchronous · new |  |
| 55 | panelAcceso : PanelAcceso | contenido : JPanel | «create» JPanel(tarjetas) | Synchronous · new |  |
| 56 | panelAcceso : PanelAcceso | login : IniciarSesionPanel | «create» IniciarSesionPanel(this) | Synchronous · new |  |
| 57 | login : IniciarSesionPanel | login : IniciarSesionPanel | MarcoAcceso("ACC-002 · INICIAR SESIÓN", "Ingrese a su cuenta", "Use su usuario (o correo) y contraseña. Tras 5 intentos fallidos la cuenta se bloquea.", 440) | Synchronous |  |
| 58 | login : IniciarSesionPanel | tarjeta : PanelTarjeta | «create» PanelTarjeta(new BorderLayout(0, 18)) | Synchronous · new |  |
| 59 | login : IniciarSesionPanel | login : IniciarSesionPanel | add(tarjeta) | Synchronous |  |
| 60 | login : IniciarSesionPanel | usuario : CampoTexto | «create» CampoTexto("Usuario o correo electrónico") | Synchronous · new |  |
| 61 | login : IniciarSesionPanel | clave : CampoClave | «create» CampoClave("Contraseña") | Synchronous · new |  |
| 62 | login : IniciarSesionPanel | mostrar : JCheckBox | «create» JCheckBox("Mostrar contraseña") | Synchronous · new |  |
| 63 | login : IniciarSesionPanel | panelAcceso : PanelAcceso | servicios() | Synchronous |  |
| 64 | panelAcceso : PanelAcceso | ventana : VentanaPrincipal | servicios() | Synchronous |  |
| 65 | ventana : VentanaPrincipal | panelAcceso : PanelAcceso | servicios: ServiciosPresentacion | retorno |  |
| 66 | panelAcceso : PanelAcceso | login : IniciarSesionPanel | servicios: ServiciosPresentacion | retorno |  |
| 67 | login : IniciarSesionPanel | servicios : ServiciosConCasosDeUso | iniciarSesion() | Synchronous |  |
| 68 | servicios : ServiciosConCasosDeUso | login : IniciarSesionPanel | servicio: PuertoIniciarSesion | retorno |  |
| 69 | login : IniciarSesionPanel | mostrar : JCheckBox | addActionListener(e -> clave.mostrar(mostrar.isSelected())) | Synchronous |  |
| 70 | login : IniciarSesionPanel | f : FormularioBuilder | «create» FormularioBuilder(1) | Synchronous · new |  |
| 71 | f : FormularioBuilder | panel : JPanel | «create» JPanel(new GridBagLayout()) | Synchronous · new |  |
| 72 | login : IniciarSesionPanel | f : FormularioBuilder | obligatorio("Usuario", usuario) | Synchronous |  |
| 73 | f : FormularioBuilder | f : FormularioBuilder | campo(etiqueta, componente, 1, true) | Synchronous |  |
| 74 | f : FormularioBuilder | panel : JPanel | add(componente, c) | Synchronous |  |
| 75 | login : IniciarSesionPanel | f : FormularioBuilder | obligatorio("Contraseña", clave) | Synchronous |  |
| 76 | f : FormularioBuilder | f : FormularioBuilder | campo(etiqueta, componente, 1, true) | Synchronous |  |
| 77 | f : FormularioBuilder | panel : JPanel | add(componente, c) | Synchronous |  |
| 78 | login : IniciarSesionPanel | f : FormularioBuilder | componente(mostrar) | Synchronous |  |
| 79 | f : FormularioBuilder | panel : JPanel | add(componente, c) | Synchronous |  |
| 80 | login : IniciarSesionPanel | f : FormularioBuilder | construir() | Synchronous |  |
| 81 | f : FormularioBuilder | login : IniciarSesionPanel | panel: JPanel | retorno |  |
| 82 | login : IniciarSesionPanel | login : IniciarSesionPanel | setCuerpo(f.construir()) | Synchronous |  |
| 83 | login : IniciarSesionPanel | tarjeta : PanelTarjeta | add(cuerpo, BorderLayout.CENTER) | Synchronous |  |
| 84 | login : IniciarSesionPanel | ingresar : Boton | «create» Boton("Ingresar", Boton.Variante.PRIMARIO, e -> ingresar()) | Synchronous · new |  |
| 85 | login : IniciarSesionPanel | cancelar : Boton | «create» Boton("Cancelar", Boton.Variante.SECUNDARIO, e -> acceso.mostrar(PanelAcceso.INICIO)) | Synchronous · new |  |
| 86 | login : IniciarSesionPanel | olvido : Boton | «create» Boton("¿Olvidó su contraseña?", Boton.Variante.FANTASMA, e -> acceso.mostrar(PanelAcceso.RECUPERAR)) | Synchronous · new |  |
| 87 | login : IniciarSesionPanel | pie : JPanel | «create» JPanel(new BorderLayout()) | Synchronous · new |  |
| 88 | login : IniciarSesionPanel | pie : JPanel | add(olvido, BorderLayout.WEST) | Synchronous |  |
| 89 | login : IniciarSesionPanel | : Componentes | filaBotones(FlowLayout.RIGHT, cancelar, ingresar) | Synchronous |  |
| 90 | : Componentes | p : JPanel | «create» JPanel(new FlowLayout(alineacion, 10, 0)) | Synchronous · new |  |
| 91 | : Componentes | p : JPanel | add(b) | Synchronous | loop [b : botones] |
| 92 | : Componentes | p : JPanel | add(b) | Synchronous | loop [b : botones] |
| 93 | : Componentes | login : IniciarSesionPanel | p: JPanel | retorno |  |
| 94 | login : IniciarSesionPanel | pie : JPanel | add(Componentes.filaBotones(FlowLayout.RIGHT, cancelar, ingresar), BorderLayout.EAST) | Synchronous |  |
| 95 | login : IniciarSesionPanel | login : IniciarSesionPanel | setPie(pie) | Synchronous |  |
| 96 | login : IniciarSesionPanel | tarjeta : PanelTarjeta | add(pie, BorderLayout.SOUTH) | Synchronous |  |
| 97 | login : IniciarSesionPanel | clave : CampoClave | addActionListener(e -> ingresar()) | Synchronous |  |
| 98 | login : IniciarSesionPanel | usuario : CampoTexto | addActionListener(e -> clave.requestFocusInWindow()) | Synchronous |  |
| 99 | panelAcceso : PanelAcceso | registro : CrearPerfilPanel | «create» CrearPerfilPanel(this) | Synchronous · new |  |
| 100 | registro : CrearPerfilPanel | panelAcceso : PanelAcceso | servicios() | Synchronous |  |
| 101 | panelAcceso : PanelAcceso | ventana : VentanaPrincipal | servicios() | Synchronous |  |
| 102 | ventana : VentanaPrincipal | panelAcceso : PanelAcceso | servicios: ServiciosPresentacion | retorno |  |
| 103 | panelAcceso : PanelAcceso | registro : CrearPerfilPanel | servicios: ServiciosPresentacion | retorno |  |
| 104 | registro : CrearPerfilPanel | servicios : ServiciosConCasosDeUso | crearPerfil() | Synchronous |  |
| 105 | servicios : ServiciosConCasosDeUso | servicio : CrearPerfilControlador | «create» CrearPerfilControlador(validarRegistroCliente, crearPerfil, verificaciones, nombre -> …) | Synchronous · new |  |
| 106 | servicios : ServiciosConCasosDeUso | registro : CrearPerfilPanel | servicio: PuertoCrearPerfil | retorno |  |
| 107 | registro : CrearPerfilPanel | panelAcceso : PanelAcceso | servicios() | Synchronous |  |
| 108 | panelAcceso : PanelAcceso | ventana : VentanaPrincipal | servicios() | Synchronous |  |
| 109 | ventana : VentanaPrincipal | panelAcceso : PanelAcceso | servicios: ServiciosPresentacion | retorno |  |
| 110 | panelAcceso : PanelAcceso | registro : CrearPerfilPanel | servicios: ServiciosPresentacion | retorno |  |
| 111 | registro : CrearPerfilPanel | servicios : ServiciosConCasosDeUso | catalogos() | Synchronous |  |
| 112 | servicios : ServiciosConCasosDeUso | simulados : ServiciosSimulados | catalogos() | Synchronous |  |
| 113 | simulados : ServiciosSimulados | catalogos : AlmacenSimulado | «create» AlmacenSimulado() | Synchronous · new |  |
| 114 | simulados : ServiciosSimulados | servicios : ServiciosConCasosDeUso | PuertoCatalogos | retorno |  |
| 115 | servicios : ServiciosConCasosDeUso | registro : CrearPerfilPanel | catalogos: PuertoCatalogos | retorno |  |
| 116 | registro : CrearPerfilPanel | formulario : FormularioPerfil | «create» FormularioPerfil(FormularioPerfil.Modo.REGISTRO_CLIENTE, acceso.servicios().catalogos()) | Synchronous · new |  |
| 117 | formulario : FormularioPerfil | identificacion : CampoTexto | «create» CampoTexto("Ej. 1020304050") | Synchronous · new |  |
| 118 | formulario : FormularioPerfil | nombre : CampoTexto | «create» CampoTexto("Nombres y apellidos / razón social") | Synchronous · new |  |
| 119 | formulario : FormularioPerfil | telefono : CampoTexto | «create» CampoTexto("Ej. 3104567890") | Synchronous · new |  |
| 120 | formulario : FormularioPerfil | correo : CampoTexto | «create» CampoTexto("nombre@dominio.com") | Synchronous · new |  |
| 121 | formulario : FormularioPerfil | direccion : CampoTexto | «create» CampoTexto("Calle / Carrera, número") | Synchronous · new |  |
| 122 | formulario : FormularioPerfil | ciudad : CampoTexto | «create» CampoTexto("Ciudad") | Synchronous · new |  |
| 123 | formulario : FormularioPerfil | departamento : CampoTexto | «create» CampoTexto("Departamento") | Synchronous · new |  |
| 124 | formulario : FormularioPerfil | pais : CampoTexto | «create» CampoTexto("País") | Synchronous · new |  |
| 125 | formulario : FormularioPerfil | codigoPostal : CampoTexto | «create» CampoTexto("Código postal") | Synchronous · new |  |
| 126 | formulario : FormularioPerfil | usuario : CampoTexto | «create» CampoTexto("Usuario o nickname") | Synchronous · new |  |
| 127 | formulario : FormularioPerfil | codigoEmpleado : CampoTexto | «create» CampoTexto("EMP-000") | Synchronous · new |  |
| 128 | formulario : FormularioPerfil | codigoDistribuidor : CampoTexto | «create» CampoTexto("DIS-000") | Synchronous · new |  |
| 129 | formulario : FormularioPerfil | actualizarTarjeta : JCheckBox | «create» JCheckBox("Registrar una nueva tarjeta de crédito como modo de pago") | Synchronous · new |  |
| 130 | formulario : FormularioPerfil | numeroTarjeta : CampoTexto | «create» CampoTexto("Número de la tarjeta") | Synchronous · new |  |
| 131 | formulario : FormularioPerfil | titular : CampoTexto | «create» CampoTexto("Como aparece en la tarjeta") | Synchronous · new |  |
| 132 | formulario : FormularioPerfil | cvv : CampoClave | «create» CampoClave("CVV") | Synchronous · new |  |
| 133 | formulario : FormularioPerfil | catalogos : AlmacenSimulado | tiposIdentificacion() | Synchronous |  |
| 134 | catalogos : AlmacenSimulado | formulario : FormularioPerfil | List<TipoIdentificacion> | retorno |  |
| 135 | formulario : FormularioPerfil | : Componentes | combo(almacen.tiposIdentificacion().toArray(new TipoIdentificacion[0])) | Synchronous |  |
| 136 | : Componentes | tipoId : JComboBox | «create» JComboBox(valores) | Synchronous · new |  |
| 137 | : Componentes | formulario : FormularioPerfil | tipoId: JComboBox<TipoIdentificacion> | retorno |  |
| 138 | formulario : FormularioPerfil | catalogos : AlmacenSimulado | areas() | Synchronous |  |
| 139 | catalogos : AlmacenSimulado | formulario : FormularioPerfil | List<AreaEmpleado> | retorno |  |
| 140 | formulario : FormularioPerfil | : Componentes | combo(almacen.areas().toArray(new AreaEmpleado[0])) | Synchronous |  |
| 141 | : Componentes | area : JComboBox | «create» JComboBox(valores) | Synchronous · new |  |
| 142 | : Componentes | formulario : FormularioPerfil | area: JComboBox<AreaEmpleado> | retorno |  |
| 143 | formulario : FormularioPerfil | catalogos : AlmacenSimulado | niveles() | Synchronous |  |
| 144 | catalogos : AlmacenSimulado | formulario : FormularioPerfil | List<NivelSoporte> | retorno |  |
| 145 | formulario : FormularioPerfil | : Componentes | combo(almacen.niveles().toArray(new NivelSoporte[0])) | Synchronous |  |
| 146 | : Componentes | nivel : JComboBox | «create» JComboBox(valores) | Synchronous · new |  |
| 147 | : Componentes | formulario : FormularioPerfil | nivel: JComboBox<NivelSoporte> | retorno |  |
| 148 | formulario : FormularioPerfil | catalogos : AlmacenSimulado | planes() | Synchronous |  |
| 149 | catalogos : AlmacenSimulado | formulario : FormularioPerfil | List<PlanHosting> | retorno |  |
| 150 | formulario : FormularioPerfil | : Componentes | combo(almacen.planes().toArray(new PlanHosting[0])) | Synchronous |  |
| 151 | : Componentes | plan : JComboBox | «create» JComboBox(valores) | Synchronous · new |  |
| 152 | : Componentes | formulario : FormularioPerfil | plan: JComboBox<PlanHosting> | retorno |  |
| 153 | formulario : FormularioPerfil | catalogos : AlmacenSimulado | periodos() | Synchronous |  |
| 154 | catalogos : AlmacenSimulado | formulario : FormularioPerfil | List<PeriodoPago> | retorno |  |
| 155 | formulario : FormularioPerfil | : Componentes | combo(almacen.periodos().toArray(new PeriodoPago[0])) | Synchronous |  |
| 156 | : Componentes | periodo : JComboBox | «create» JComboBox(valores) | Synchronous · new |  |
| 157 | : Componentes | formulario : FormularioPerfil | periodo: JComboBox<PeriodoPago> | retorno |  |
| 158 | formulario : FormularioPerfil | catalogos : AlmacenSimulado | franquicias() | Synchronous |  |
| 159 | catalogos : AlmacenSimulado | formulario : FormularioPerfil | List<FranquiciaTarjeta> | retorno |  |
| 160 | formulario : FormularioPerfil | : Componentes | combo(almacen.franquicias().toArray(new FranquiciaTarjeta[0])) | Synchronous |  |
| 161 | : Componentes | franquicia : JComboBox | «create» JComboBox(valores) | Synchronous · new |  |
| 162 | : Componentes | formulario : FormularioPerfil | franquicia: JComboBox<FranquiciaTarjeta> | retorno |  |
| 163 | formulario : FormularioPerfil | : Componentes | combo(meses) | Synchronous |  |
| 164 | : Componentes | mes : JComboBox | «create» JComboBox(valores) | Synchronous · new |  |
| 165 | : Componentes | formulario : FormularioPerfil | mes: JComboBox<Integer> | retorno |  |
| 166 | formulario : FormularioPerfil | : Componentes | combo(anios) | Synchronous |  |
| 167 | : Componentes | anio : JComboBox | «create» JComboBox(valores) | Synchronous · new |  |
| 168 | : Componentes | formulario : FormularioPerfil | anio: JComboBox<Integer> | retorno |  |
| 169 | formulario : FormularioPerfil | clave : CampoClave | «create» CampoClave(claveOpcional ? "Dejar vacío para conservar" : temporal ? "Contraseña temporal" : "Mínimo 8 caracteres") | Synchronous · new |  |
| 170 | formulario : FormularioPerfil | confirmacion : CampoClave | «create» CampoClave("Repita la contraseña") | Synchronous · new |  |
| 171 | formulario : FormularioPerfil | tipoId : JComboBox | setSelectedItem(almacen.tiposIdentificacion().get(1)) | Synchronous | opt [modo.esDistribuidor()] |
| 172 | formulario : FormularioPerfil | formulario : FormularioPerfil | construir(claveOpcional, temporal) | Synchronous |  |
| 173 | formulario : FormularioPerfil | f : FormularioBuilder | «create» FormularioBuilder(2) | Synchronous · new |  |
| 174 | f : FormularioBuilder | panel : JPanel | «create» JPanel(new GridBagLayout()) | Synchronous · new |  |
| 175 | formulario : FormularioPerfil | f : FormularioBuilder | seccion("Datos personales", modo.esDistribuidor() ? "Información de la empresa distribuidora" : null) | Synchronous |  |
| 176 | formulario : FormularioPerfil | f : FormularioBuilder | obligatorio("Tipo de identificación", tipoId) | Synchronous |  |
| 177 | f : FormularioBuilder | f : FormularioBuilder | campo(etiqueta, componente, 1, true) | Synchronous |  |
| 178 | f : FormularioBuilder | panel : JPanel | add(componente, c) | Synchronous |  |
| 179 | formulario : FormularioPerfil | f : FormularioBuilder | obligatorio(modo.esDistribuidor() \|\| modo.esCliente() ? "Cédula / NIT" : "Cédula", identificacion) | Synchronous |  |
| 180 | f : FormularioBuilder | f : FormularioBuilder | campo(etiqueta, componente, 1, true) | Synchronous |  |
| 181 | f : FormularioBuilder | panel : JPanel | add(componente, c) | Synchronous |  |
| 182 | formulario : FormularioPerfil | f : FormularioBuilder | campoAncho("Nombre completo", nombre, true) | Synchronous |  |
| 183 | f : FormularioBuilder | f : FormularioBuilder | campo(etiqueta, componente, columnas, requerido) | Synchronous |  |
| 184 | f : FormularioBuilder | panel : JPanel | add(componente, c) | Synchronous |  |
| 185 | formulario : FormularioPerfil | f : FormularioBuilder | obligatorio("ID empleado", codigoEmpleado) | Synchronous | opt [modo.esEmpleado()] |
| 186 | formulario : FormularioPerfil | f : FormularioBuilder | obligatorio("Rol dentro de la empresa", area) | Synchronous | opt [modo.esEmpleado()] |
| 187 | formulario : FormularioPerfil | f : FormularioBuilder | campo("Nivel de soporte (solo área de soporte)", nivel) | Synchronous | opt [modo.esEmpleado()] |
| 188 | formulario : FormularioPerfil | f : FormularioBuilder | espacioVacio() | Synchronous | opt [modo.esEmpleado()] |
| 189 | formulario : FormularioPerfil | area : JComboBox | addActionListener(e -> actualizarNivel()) | Synchronous | opt [modo.esEmpleado()] |
| 190 | formulario : FormularioPerfil | formulario : FormularioPerfil | actualizarNivel() | Synchronous | opt [modo.esEmpleado()] |
| 191 | formulario : FormularioPerfil | f : FormularioBuilder | obligatorio("ID distribuidor", codigoDistribuidor) | Synchronous | opt [modo.esDistribuidor()] |
| 192 | formulario : FormularioPerfil | f : FormularioBuilder | espacioVacio() | Synchronous | opt [modo.esDistribuidor()] |
| 193 | formulario : FormularioPerfil | f : FormularioBuilder | obligatorio("Correo electrónico", correo) | Synchronous |  |
| 194 | f : FormularioBuilder | f : FormularioBuilder | campo(etiqueta, componente, 1, true) | Synchronous |  |
| 195 | f : FormularioBuilder | panel : JPanel | add(componente, c) | Synchronous |  |
| 196 | formulario : FormularioPerfil | f : FormularioBuilder | obligatorio("Número de teléfono", telefono) | Synchronous |  |
| 197 | f : FormularioBuilder | f : FormularioBuilder | campo(etiqueta, componente, 1, true) | Synchronous |  |
| 198 | f : FormularioBuilder | panel : JPanel | add(componente, c) | Synchronous |  |
| 199 | formulario : FormularioPerfil | f : FormularioBuilder | seccion("Ubicación", "Dirección de facturación del cliente") | Synchronous | opt [modo.esCliente()] |
| 200 | formulario : FormularioPerfil | f : FormularioBuilder | campoAncho("Dirección", direccion, true) | Synchronous | opt [modo.esCliente()] |
| 201 | f : FormularioBuilder | f : FormularioBuilder | campo(etiqueta, componente, columnas, requerido) | Synchronous | opt [modo.esCliente()] |
| 202 | f : FormularioBuilder | panel : JPanel | add(componente, c) | Synchronous | opt [modo.esCliente()] |
| 203 | formulario : FormularioPerfil | f : FormularioBuilder | obligatorio("Ciudad", ciudad) | Synchronous | opt [modo.esCliente()] |
| 204 | f : FormularioBuilder | f : FormularioBuilder | campo(etiqueta, componente, 1, true) | Synchronous | opt [modo.esCliente()] |
| 205 | f : FormularioBuilder | panel : JPanel | add(componente, c) | Synchronous | opt [modo.esCliente()] |
| 206 | formulario : FormularioPerfil | f : FormularioBuilder | campo("Departamento", departamento) | Synchronous | opt [modo.esCliente()] |
| 207 | f : FormularioBuilder | panel : JPanel | add(componente, c) | Synchronous | opt [modo.esCliente()] |
| 208 | formulario : FormularioPerfil | f : FormularioBuilder | campo("País", pais) | Synchronous | opt [modo.esCliente()] |
| 209 | f : FormularioBuilder | panel : JPanel | add(componente, c) | Synchronous | opt [modo.esCliente()] |
| 210 | formulario : FormularioPerfil | f : FormularioBuilder | campo("Código postal", codigoPostal) | Synchronous | opt [modo.esCliente()] |
| 211 | f : FormularioBuilder | panel : JPanel | add(componente, c) | Synchronous | opt [modo.esCliente()] |
| 212 | formulario : FormularioPerfil | pais : CampoTexto | setText("Colombia") | Synchronous | opt [modo.esCliente()] |
| 213 | formulario : FormularioPerfil | f : FormularioBuilder | seccion("Credenciales de acceso", temporal ? "…" : claveOpcional ? "…" : null) | Synchronous |  |
| 214 | formulario : FormularioPerfil | f : FormularioBuilder | obligatorio("Usuario / Nickname", usuario) | Synchronous |  |
| 215 | f : FormularioBuilder | f : FormularioBuilder | campo(etiqueta, componente, 1, true) | Synchronous |  |
| 216 | f : FormularioBuilder | panel : JPanel | add(componente, c) | Synchronous |  |
| 217 | formulario : FormularioPerfil | f : FormularioBuilder | campo("Contraseña temporal", fila, 1, true) | Synchronous | alt [temporal] |
| 218 | formulario : FormularioPerfil | f : FormularioBuilder | campo(claveOpcional ? "Nueva contraseña" : "Contraseña", clave, 1, !claveOpcional) | Synchronous | alt [else] |
| 219 | f : FormularioBuilder | panel : JPanel | add(componente, c) | Synchronous | alt [else] |
| 220 | formulario : FormularioPerfil | f : FormularioBuilder | campo("Confirmar contraseña", confirmacion, 1, !claveOpcional) | Synchronous |  |
| 221 | f : FormularioBuilder | panel : JPanel | add(componente, c) | Synchronous |  |
| 222 | formulario : FormularioPerfil | f : FormularioBuilder | seccion("Servicio de hosting", "Tipo de paquete a comprar y plan de pago") | Synchronous | opt [modo.esCliente()] |
| 223 | formulario : FormularioPerfil | f : FormularioBuilder | obligatorio("Tipo de paquete", plan) | Synchronous | opt [modo.esCliente()] |
| 224 | f : FormularioBuilder | f : FormularioBuilder | campo(etiqueta, componente, 1, true) | Synchronous | opt [modo.esCliente()] |
| 225 | f : FormularioBuilder | panel : JPanel | add(componente, c) | Synchronous | opt [modo.esCliente()] |
| 226 | formulario : FormularioPerfil | f : FormularioBuilder | obligatorio("Plan de pago", periodo) | Synchronous | opt [modo.esCliente()] |
| 227 | f : FormularioBuilder | f : FormularioBuilder | campo(etiqueta, componente, 1, true) | Synchronous | opt [modo.esCliente()] |
| 228 | f : FormularioBuilder | panel : JPanel | add(componente, c) | Synchronous | opt [modo.esCliente()] |
| 229 | formulario : FormularioPerfil | plan : JComboBox | addActionListener(e -> actualizarCosto()) | Synchronous | opt [modo.esCliente()] |
| 230 | formulario : FormularioPerfil | periodo : JComboBox | addActionListener(e -> actualizarCosto()) | Synchronous | opt [modo.esCliente()] |
| 231 | formulario : FormularioPerfil | formulario : FormularioPerfil | actualizarCosto() | Synchronous | opt [modo.esCliente()] |
| 232 | formulario : FormularioPerfil | plan : JComboBox | getSelectedItem() | Synchronous | opt [modo.esCliente()] |
| 233 | formulario : FormularioPerfil | periodo : JComboBox | getSelectedItem() | Synchronous | opt [modo.esCliente()] |
| 234 | formulario : FormularioPerfil | f : FormularioBuilder | seccion("Modo de pago", "Tarjeta de crédito VISA, MASTERCARD o DINERS") | Synchronous | opt [modo.esCliente()] |
| 235 | formulario : FormularioPerfil | actualizarTarjeta : JCheckBox | addActionListener(e -> habilitarTarjeta(actualizarTarjeta.isSelected())) | Synchronous | opt [modo.esCliente()] › opt [modo == Modo.EDICION_CLIENTE] |
| 236 | formulario : FormularioPerfil | f : FormularioBuilder | componente(actualizarTarjeta) | Synchronous | opt [modo.esCliente()] › opt [modo == Modo.EDICION_CLIENTE] |
| 237 | formulario : FormularioPerfil | f : FormularioBuilder | obligatorio("Franquicia", franquicia) | Synchronous | opt [modo.esCliente()] |
| 238 | f : FormularioBuilder | f : FormularioBuilder | campo(etiqueta, componente, 1, true) | Synchronous | opt [modo.esCliente()] |
| 239 | f : FormularioBuilder | panel : JPanel | add(componente, c) | Synchronous | opt [modo.esCliente()] |
| 240 | formulario : FormularioPerfil | f : FormularioBuilder | obligatorio("Número de tarjeta", numeroTarjeta) | Synchronous | opt [modo.esCliente()] |
| 241 | f : FormularioBuilder | f : FormularioBuilder | campo(etiqueta, componente, 1, true) | Synchronous | opt [modo.esCliente()] |
| 242 | f : FormularioBuilder | panel : JPanel | add(componente, c) | Synchronous | opt [modo.esCliente()] |
| 243 | formulario : FormularioPerfil | f : FormularioBuilder | campoAncho("Nombre del titular", titular, true) | Synchronous | opt [modo.esCliente()] |
| 244 | f : FormularioBuilder | f : FormularioBuilder | campo(etiqueta, componente, columnas, requerido) | Synchronous | opt [modo.esCliente()] |
| 245 | f : FormularioBuilder | panel : JPanel | add(componente, c) | Synchronous | opt [modo.esCliente()] |
| 246 | formulario : FormularioPerfil | venc : JPanel | «create» JPanel(new java.awt.GridLayout(1, 2, 8, 0)) | Synchronous · new | opt [modo.esCliente()] |
| 247 | formulario : FormularioPerfil | venc : JPanel | add(mes) | Synchronous | opt [modo.esCliente()] |
| 248 | formulario : FormularioPerfil | venc : JPanel | add(anio) | Synchronous | opt [modo.esCliente()] |
| 249 | formulario : FormularioPerfil | f : FormularioBuilder | campo("Vencimiento (mes / año)", venc, 1, true) | Synchronous | opt [modo.esCliente()] |
| 250 | f : FormularioBuilder | panel : JPanel | add(componente, c) | Synchronous | opt [modo.esCliente()] |
| 251 | formulario : FormularioPerfil | f : FormularioBuilder | campo("Código de seguridad", cvv, 1, true) | Synchronous | opt [modo.esCliente()] |
| 252 | f : FormularioBuilder | panel : JPanel | add(componente, c) | Synchronous | opt [modo.esCliente()] |
| 253 | formulario : FormularioPerfil | formulario : FormularioPerfil | habilitarTarjeta(modo == Modo.REGISTRO_CLIENTE) | Synchronous | opt [modo.esCliente()] |
| 254 | formulario : FormularioPerfil | franquicia : JComboBox | setEnabled(activo) | Synchronous | opt [modo.esCliente()] › loop [c : new JComponent[]{franquicia, numeroTarjeta, titular, mes, anio, cvv}] |
| 255 | formulario : FormularioPerfil | numeroTarjeta : CampoTexto | setEnabled(activo) | Synchronous | opt [modo.esCliente()] › loop [c : new JComponent[]{franquicia, numeroTarjeta, titular, mes, anio, cvv}] |
| 256 | formulario : FormularioPerfil | titular : CampoTexto | setEnabled(activo) | Synchronous | opt [modo.esCliente()] › loop [c : new JComponent[]{franquicia, numeroTarjeta, titular, mes, anio, cvv}] |
| 257 | formulario : FormularioPerfil | mes : JComboBox | setEnabled(activo) | Synchronous | opt [modo.esCliente()] › loop [c : new JComponent[]{franquicia, numeroTarjeta, titular, mes, anio, cvv}] |
| 258 | formulario : FormularioPerfil | anio : JComboBox | setEnabled(activo) | Synchronous | opt [modo.esCliente()] › loop [c : new JComponent[]{franquicia, numeroTarjeta, titular, mes, anio, cvv}] |
| 259 | formulario : FormularioPerfil | cvv : CampoClave | setEnabled(activo) | Synchronous | opt [modo.esCliente()] › loop [c : new JComponent[]{franquicia, numeroTarjeta, titular, mes, anio, cvv}] |
| 260 | formulario : FormularioPerfil | f : FormularioBuilder | construir() | Synchronous |  |
| 261 | f : FormularioBuilder | formulario : FormularioPerfil | panel: JPanel | retorno |  |
| 262 | formulario : FormularioPerfil | formulario : FormularioPerfil | add(f.construir(), BorderLayout.CENTER) | Synchronous |  |
| 263 | registro : CrearPerfilPanel | : EncabezadoVista | «create» EncabezadoVista("Crear perfil de cliente", "ACC-004 · Complete sus datos personales, el paquete de hosting y la tarjeta de crédito.", e -> cancelar()) | Synchronous · new |  |
| 264 | : EncabezadoVista | textos : JPanel | «create» JPanel() | Synchronous · new |  |
| 265 | : EncabezadoVista | volver : Boton | «create» Boton("← Volver", Boton.Variante.FANTASMA, alVolver) | Synchronous · new | opt [alVolver != null] |
| 266 | : EncabezadoVista | textos : JPanel | add(volver) | Synchronous | opt [alVolver != null] |
| 267 | : EncabezadoVista | : EncabezadoVista | add(textos, BorderLayout.CENTER) | Synchronous |  |
| 268 | registro : CrearPerfilPanel | registro : CrearPerfilPanel | add(new EncabezadoVista(…), BorderLayout.NORTH) | Synchronous |  |
| 269 | registro : CrearPerfilPanel | tarjeta : PanelTarjeta | «create» PanelTarjeta(new BorderLayout()) | Synchronous · new |  |
| 270 | registro : CrearPerfilPanel | tarjeta : PanelTarjeta | add(formulario, BorderLayout.CENTER) | Synchronous |  |
| 271 | registro : CrearPerfilPanel | : Componentes | desplazable(tarjeta) | Synchronous |  |
| 272 | : Componentes | : PanelDesplazable | «create» PanelDesplazable(contenido) | Synchronous · new |  |
| 273 | : PanelDesplazable | : PanelDesplazable | add(contenido, BorderLayout.NORTH) | Synchronous |  |
| 274 | : Componentes | desplazamiento : JScrollPane | «create» JScrollPane(new PanelDesplazable(contenido)) | Synchronous · new |  |
| 275 | : Componentes | registro : CrearPerfilPanel | desplazamiento: JScrollPane | retorno |  |
| 276 | registro : CrearPerfilPanel | registro : CrearPerfilPanel | add(desplazamiento, BorderLayout.CENTER) | Synchronous |  |
| 277 | registro : CrearPerfilPanel | confirmar : Boton | «create» Boton("Confirmar", Boton.Variante.PRIMARIO, e -> confirmar()) | Synchronous · new |  |
| 278 | registro : CrearPerfilPanel | cancelar : Boton | «create» Boton("Cancelar", Boton.Variante.SECUNDARIO, e -> cancelar()) | Synchronous · new |  |
| 279 | registro : CrearPerfilPanel | : Componentes | filaBotones(FlowLayout.RIGHT, cancelar, confirmar) | Synchronous |  |
| 280 | : Componentes | p : JPanel | «create» JPanel(new FlowLayout(alineacion, 10, 0)) | Synchronous · new |  |
| 281 | : Componentes | p : JPanel | add(b) | Synchronous | loop [b : botones] |
| 282 | : Componentes | p : JPanel | add(b) | Synchronous | loop [b : botones] |
| 283 | : Componentes | registro : CrearPerfilPanel | p: JPanel | retorno |  |
| 284 | registro : CrearPerfilPanel | registro : CrearPerfilPanel | add(Componentes.filaBotones(FlowLayout.RIGHT, cancelar, confirmar), BorderLayout.SOUTH) | Synchronous |  |
| 285 | panelAcceso : PanelAcceso | recuperar : RecuperarContrasenaPanel | «create» RecuperarContrasenaPanel(this) | Synchronous · new |  |
| 286 | recuperar : RecuperarContrasenaPanel | recuperar : RecuperarContrasenaPanel | MarcoAcceso("ACC-003 · RECUPERAR CONTRASEÑA", "Recupere el acceso a su cuenta", "Le enviaremos un enlace al correo registrado para definir una nueva contraseña.", 480) | Synchronous |  |
| 287 | recuperar : RecuperarContrasenaPanel | tarjeta : PanelTarjeta | «create» PanelTarjeta(new BorderLayout(0, 18)) | Synchronous · new |  |
| 288 | recuperar : RecuperarContrasenaPanel | recuperar : RecuperarContrasenaPanel | add(tarjeta) | Synchronous |  |
| 289 | recuperar : RecuperarContrasenaPanel | contenedor : JPanel | «create» JPanel(pasos) | Synchronous · new |  |
| 290 | recuperar : RecuperarContrasenaPanel | cuenta : CampoTexto | «create» CampoTexto("Correo o usuario registrado") | Synchronous · new |  |
| 291 | recuperar : RecuperarContrasenaPanel | nueva : CampoClave | «create» CampoClave("Nueva contraseña") | Synchronous · new |  |
| 292 | recuperar : RecuperarContrasenaPanel | confirmar : CampoClave | «create» CampoClave("Confirmar nueva contraseña") | Synchronous · new |  |
| 293 | recuperar : RecuperarContrasenaPanel | panelAcceso : PanelAcceso | servicios() | Synchronous |  |
| 294 | panelAcceso : PanelAcceso | ventana : VentanaPrincipal | servicios() | Synchronous |  |
| 295 | ventana : VentanaPrincipal | panelAcceso : PanelAcceso | servicios: ServiciosPresentacion | retorno |  |
| 296 | panelAcceso : PanelAcceso | recuperar : RecuperarContrasenaPanel | servicios: ServiciosPresentacion | retorno |  |
| 297 | recuperar : RecuperarContrasenaPanel | servicios : ServiciosConCasosDeUso | recuperarContrasena() | Synchronous |  |
| 298 | servicios : ServiciosConCasosDeUso | servicio : RecuperarContrasenaControlador | «create» RecuperarContrasenaControlador(solicitarRecuperacion, restablecerCredencial, bandeja) | Synchronous · new |  |
| 299 | servicios : ServiciosConCasosDeUso | recuperar : RecuperarContrasenaPanel | servicio: PuertoRecuperarContrasena | retorno |  |
| 300 | recuperar : RecuperarContrasenaPanel | recuperar : RecuperarContrasenaPanel | pasoSolicitar() | Synchronous |  |
| 301 | recuperar : RecuperarContrasenaPanel | p : JPanel | «create» JPanel(new BorderLayout(0, 12)) | Synchronous · new |  |
| 302 | recuperar : RecuperarContrasenaPanel | f : FormularioBuilder | «create» FormularioBuilder(1) | Synchronous · new |  |
| 303 | f : FormularioBuilder | panel : JPanel | «create» JPanel(new GridBagLayout()) | Synchronous · new |  |
| 304 | recuperar : RecuperarContrasenaPanel | f : FormularioBuilder | obligatorio("Correo o usuario registrado", cuenta) | Synchronous |  |
| 305 | f : FormularioBuilder | f : FormularioBuilder | campo(etiqueta, componente, 1, true) | Synchronous |  |
| 306 | f : FormularioBuilder | panel : JPanel | add(componente, c) | Synchronous |  |
| 307 | recuperar : RecuperarContrasenaPanel | f : FormularioBuilder | construir() | Synchronous |  |
| 308 | f : FormularioBuilder | recuperar : RecuperarContrasenaPanel | panel: JPanel | retorno |  |
| 309 | recuperar : RecuperarContrasenaPanel | p : JPanel | add(f.construir(), BorderLayout.CENTER) | Synchronous |  |
| 310 | recuperar : RecuperarContrasenaPanel | : Boton | «create» Boton("Cancelar", Boton.Variante.SECUNDARIO, e -> acceso.mostrar(PanelAcceso.INICIO)) | Synchronous · new |  |
| 311 | recuperar : RecuperarContrasenaPanel | : Boton | «create» Boton("Enviar", Boton.Variante.PRIMARIO, e -> enviar()) | Synchronous · new |  |
| 312 | recuperar : RecuperarContrasenaPanel | : Componentes | filaBotones(FlowLayout.RIGHT, new Boton("Cancelar", …), new Boton("Enviar", …)) | Synchronous |  |
| 313 | : Componentes | p : JPanel | «create» JPanel(new FlowLayout(alineacion, 10, 0)) | Synchronous · new |  |
| 314 | : Componentes | p : JPanel | add(b) | Synchronous | loop [b : botones] |
| 315 | : Componentes | p : JPanel | add(b) | Synchronous | loop [b : botones] |
| 316 | : Componentes | recuperar : RecuperarContrasenaPanel | p: JPanel | retorno |  |
| 317 | recuperar : RecuperarContrasenaPanel | p : JPanel | add(Componentes.filaBotones(…), BorderLayout.SOUTH) | Synchronous |  |
| 318 | recuperar : RecuperarContrasenaPanel | cuenta : CampoTexto | addActionListener(e -> enviar()) | Synchronous |  |
| 319 | recuperar : RecuperarContrasenaPanel | recuperar : RecuperarContrasenaPanel | p: JPanel | retorno |  |
| 320 | recuperar : RecuperarContrasenaPanel | contenedor : JPanel | add(pasoSolicitar(), PASO_SOLICITAR) | Synchronous |  |
| 321 | recuperar : RecuperarContrasenaPanel | recuperar : RecuperarContrasenaPanel | pasoEnlace() | Synchronous |  |
| 322 | recuperar : RecuperarContrasenaPanel | p : JPanel | «create» JPanel(new BorderLayout(0, 14)) | Synchronous · new |  |
| 323 | recuperar : RecuperarContrasenaPanel | : Boton | «create» Boton("Cancelar", Boton.Variante.SECUNDARIO, e -> acceso.mostrar(PanelAcceso.INICIO)) | Synchronous · new |  |
| 324 | recuperar : RecuperarContrasenaPanel | : Boton | «create» Boton("Abrir enlace de recuperación", Boton.Variante.PRIMARIO, e -> { nueva.setText("")) | Synchronous · new |  |
| 325 | recuperar : RecuperarContrasenaPanel | : Componentes | filaBotones(FlowLayout.RIGHT, new Boton("Cancelar", …), new Boton("Abrir enlace de recuperación", …)) | Synchronous |  |
| 326 | : Componentes | p : JPanel | «create» JPanel(new FlowLayout(alineacion, 10, 0)) | Synchronous · new |  |
| 327 | : Componentes | p : JPanel | add(b) | Synchronous | loop [b : botones] |
| 328 | : Componentes | p : JPanel | add(b) | Synchronous | loop [b : botones] |
| 329 | : Componentes | recuperar : RecuperarContrasenaPanel | p: JPanel | retorno |  |
| 330 | recuperar : RecuperarContrasenaPanel | p : JPanel | add(Componentes.filaBotones(…), BorderLayout.SOUTH) | Synchronous |  |
| 331 | recuperar : RecuperarContrasenaPanel | recuperar : RecuperarContrasenaPanel | p: JPanel | retorno |  |
| 332 | recuperar : RecuperarContrasenaPanel | contenedor : JPanel | add(pasoEnlace(), PASO_ENLACE) | Synchronous |  |
| 333 | recuperar : RecuperarContrasenaPanel | recuperar : RecuperarContrasenaPanel | pasoNueva() | Synchronous |  |
| 334 | recuperar : RecuperarContrasenaPanel | p : JPanel | «create» JPanel(new BorderLayout(0, 12)) | Synchronous · new |  |
| 335 | recuperar : RecuperarContrasenaPanel | f : FormularioBuilder | «create» FormularioBuilder(1) | Synchronous · new |  |
| 336 | f : FormularioBuilder | panel : JPanel | «create» JPanel(new GridBagLayout()) | Synchronous · new |  |
| 337 | recuperar : RecuperarContrasenaPanel | f : FormularioBuilder | obligatorio("Nueva contraseña", nueva) | Synchronous |  |
| 338 | f : FormularioBuilder | f : FormularioBuilder | campo(etiqueta, componente, 1, true) | Synchronous |  |
| 339 | f : FormularioBuilder | panel : JPanel | add(componente, c) | Synchronous |  |
| 340 | recuperar : RecuperarContrasenaPanel | f : FormularioBuilder | obligatorio("Confirmar nueva contraseña", confirmar) | Synchronous |  |
| 341 | f : FormularioBuilder | f : FormularioBuilder | campo(etiqueta, componente, 1, true) | Synchronous |  |
| 342 | f : FormularioBuilder | panel : JPanel | add(componente, c) | Synchronous |  |
| 343 | recuperar : RecuperarContrasenaPanel | f : FormularioBuilder | construir() | Synchronous |  |
| 344 | f : FormularioBuilder | recuperar : RecuperarContrasenaPanel | panel: JPanel | retorno |  |
| 345 | recuperar : RecuperarContrasenaPanel | p : JPanel | add(f.construir(), BorderLayout.CENTER) | Synchronous |  |
| 346 | recuperar : RecuperarContrasenaPanel | : Boton | «create» Boton("Cancelar", Boton.Variante.SECUNDARIO, e -> acceso.mostrar(PanelAcceso.INICIO)) | Synchronous · new |  |
| 347 | recuperar : RecuperarContrasenaPanel | : Boton | «create» Boton("Guardar", Boton.Variante.PRIMARIO, e -> guardar()) | Synchronous · new |  |
| 348 | recuperar : RecuperarContrasenaPanel | : Componentes | filaBotones(FlowLayout.RIGHT, new Boton("Cancelar", …), new Boton("Guardar", …)) | Synchronous |  |
| 349 | : Componentes | p : JPanel | «create» JPanel(new FlowLayout(alineacion, 10, 0)) | Synchronous · new |  |
| 350 | : Componentes | p : JPanel | add(b) | Synchronous | loop [b : botones] |
| 351 | : Componentes | p : JPanel | add(b) | Synchronous | loop [b : botones] |
| 352 | : Componentes | recuperar : RecuperarContrasenaPanel | p: JPanel | retorno |  |
| 353 | recuperar : RecuperarContrasenaPanel | p : JPanel | add(Componentes.filaBotones(…), BorderLayout.SOUTH) | Synchronous |  |
| 354 | recuperar : RecuperarContrasenaPanel | recuperar : RecuperarContrasenaPanel | p: JPanel | retorno |  |
| 355 | recuperar : RecuperarContrasenaPanel | contenedor : JPanel | add(pasoNueva(), PASO_NUEVA) | Synchronous |  |
| 356 | recuperar : RecuperarContrasenaPanel | cuerpo : JPanel | «create» JPanel(new BorderLayout(0, 16)) | Synchronous · new |  |
| 357 | recuperar : RecuperarContrasenaPanel | cuerpo : JPanel | add(contenedor, BorderLayout.CENTER) | Synchronous |  |
| 358 | recuperar : RecuperarContrasenaPanel | recuperar : RecuperarContrasenaPanel | setCuerpo(cuerpo) | Synchronous |  |
| 359 | recuperar : RecuperarContrasenaPanel | tarjeta : PanelTarjeta | add(cuerpo, BorderLayout.CENTER) | Synchronous |  |
| 360 | panelAcceso : PanelAcceso | : InicioAccesoPanel | «create» InicioAccesoPanel(this) | Synchronous · new |  |
| 361 | : InicioAccesoPanel | : InicioAccesoPanel | MarcoAcceso("ACC-001 · BIENVENIDO", "Acceso a ChibchaWeb", "Ingrese con su cuenta, cree un perfil de cliente nuevo o recupere su contraseña.", 460) | Synchronous |  |
| 362 | : InicioAccesoPanel | tarjeta : PanelTarjeta | «create» PanelTarjeta(new BorderLayout(0, 18)) | Synchronous · new |  |
| 363 | : InicioAccesoPanel | : InicioAccesoPanel | add(tarjeta) | Synchronous |  |
| 364 | : InicioAccesoPanel | cuerpo : JPanel | «create» JPanel() | Synchronous · new |  |
| 365 | : InicioAccesoPanel | ingresar : Boton | «create» Boton("Iniciar sesión", Boton.Variante.PRIMARIO, e -> acceso.mostrar(PanelAcceso.LOGIN)) | Synchronous · new |  |
| 366 | : InicioAccesoPanel | crear : Boton | «create» Boton("Crear perfil de cliente", Boton.Variante.SECUNDARIO, e -> acceso.mostrar(PanelAcceso.REGISTRO)) | Synchronous · new |  |
| 367 | : InicioAccesoPanel | recuperar : Boton | «create» Boton("¿Olvidó su contraseña? Recuperarla", Boton.Variante.FANTASMA, e -> acceso.mostrar(PanelAcceso.RECUPERAR)) | Synchronous · new |  |
| 368 | : InicioAccesoPanel | cuerpo : JPanel | add(ingresar) | Synchronous | loop [b : new Boton[]{ingresar, crear, recuperar}] |
| 369 | : InicioAccesoPanel | cuerpo : JPanel | add(crear) | Synchronous | loop [b : new Boton[]{ingresar, crear, recuperar}] |
| 370 | : InicioAccesoPanel | cuerpo : JPanel | add(recuperar) | Synchronous | loop [b : new Boton[]{ingresar, crear, recuperar}] |
| 371 | : InicioAccesoPanel | : InicioAccesoPanel | setCuerpo(cuerpo) | Synchronous |  |
| 372 | : InicioAccesoPanel | tarjeta : PanelTarjeta | add(cuerpo, BorderLayout.CENTER) | Synchronous |  |
| 373 | panelAcceso : PanelAcceso | contenido : JPanel | add(new InicioAccesoPanel(this), INICIO) | Synchronous |  |
| 374 | panelAcceso : PanelAcceso | contenido : JPanel | add(login, LOGIN) | Synchronous |  |
| 375 | panelAcceso : PanelAcceso | contenido : JPanel | add(registro, REGISTRO) | Synchronous |  |
| 376 | panelAcceso : PanelAcceso | contenido : JPanel | add(recuperar, RECUPERAR) | Synchronous |  |
| 377 | panelAcceso : PanelAcceso | panelAcceso : PanelAcceso | add(contenido, BorderLayout.CENTER) | Synchronous |  |
| 378 | ventana : VentanaPrincipal | contenedor : JPanel | add(panelAcceso, TARJETA_ACCESO) | Synchronous |  |
| 379 | ventana : VentanaPrincipal | ventana : VentanaPrincipal | setContentPane(contenedor) | Synchronous |  |
| 380 | ventana : VentanaPrincipal | ventana : VentanaPrincipal | mostrarAcceso() | Synchronous |  |
| 381 | ventana : VentanaPrincipal | : Sesion | activa() | Synchronous |  |
| 382 | : Sesion | ventana : VentanaPrincipal | activa: boolean | retorno |  |
| 383 | ventana : VentanaPrincipal | ACC-002 Iniciar Sesion : ACC-002 Iniciar Sesion | alIniciarSesion() | Synchronous | alt [Sesion.activa()] |
| 384 | ACC-002 Iniciar Sesion : ACC-002 Iniciar Sesion | ventana : VentanaPrincipal |  | retorno | alt [Sesion.activa()] |
| 385 | ventana : VentanaPrincipal | panelAcceso : PanelAcceso | mostrar(PanelAcceso.INICIO) | Synchronous | alt [else] |
| 386 | panelAcceso : PanelAcceso | panelAcceso : PanelAcceso | tarjetas.show(contenido, tarjeta) | Synchronous | alt [else] |
| 387 | ventana : VentanaPrincipal | ventana : VentanaPrincipal | raiz.show(contenedor, TARJETA_ACCESO) | Synchronous | alt [else] |
| 388 | : App | ventana : VentanaPrincipal | cargarInterfaz() | Synchronous |  |
| 389 | ventana : VentanaPrincipal | servicios : ServiciosConCasosDeUso | cargarInterfaz() | Synchronous | seq [try] |
| 390 | servicios : ServiciosConCasosDeUso | ventana : VentanaPrincipal | cargarInterfaz: PuertoCargarInterfaz | retorno | seq [try] |
| 391 | ventana : VentanaPrincipal | cargarInterfazControlador : CargarInterfazControlador | cargarInterfaz() | Synchronous | seq [try] |
| 392 | cargarInterfazControlador : CargarInterfazControlador | cargarInterfaz : CargarInterfaz | ejecutar() | Synchronous | seq [try] |
| 393 | cargarInterfaz : CargarInterfaz | cargarInterfaz : CargarInterfaz | cargarDatosInicialesDeEmpresa() | Synchronous | seq [try] › seq [try] |
| 394 | cargarInterfaz : CargarInterfaz | : LectorParametros | entero(parametros, codigo) | Synchronous | seq [try] › seq [try] › loop [codigo : PARAMETROS_NUMERICOS] |
| 395 | : LectorParametros | parametros : RepositorioParametrosJpa | buscarPorCodigo(codigo) | Synchronous | seq [try] › seq [try] › loop [codigo : PARAMETROS_NUMERICOS] |
| 396 | parametros : RepositorioParametrosJpa | : LectorParametros | Optional<ParametroSistema> | retorno | seq [try] › seq [try] › loop [codigo : PARAMETROS_NUMERICOS] |
| 397 | : LectorParametros | e : CatalogoIncompleto | «create» CatalogoIncompleto("Falta el parámetro " + codigo + ".") | Synchronous · new | seq [try] › seq [try] › loop [codigo : PARAMETROS_NUMERICOS] › alt [Optional vacío] |
| 398 | : LectorParametros | cargarInterfaz : CargarInterfaz | throw CatalogoIncompleto | retorno | seq [try] › seq [try] › loop [codigo : PARAMETROS_NUMERICOS] › alt [Optional vacío] |
| 399 | : LectorParametros | : ParametroSistema | comoEntero() | Synchronous | seq [try] › seq [try] › loop [codigo : PARAMETROS_NUMERICOS] › alt [else] |
| 400 | : ParametroSistema | : Integer | parseInt(valor.trim()) | Synchronous | seq [try] › seq [try] › loop [codigo : PARAMETROS_NUMERICOS] › alt [else] › seq [try] |
| 401 | : Integer | : ParametroSistema | int | retorno | seq [try] › seq [try] › loop [codigo : PARAMETROS_NUMERICOS] › alt [else] › seq [try] |
| 402 | : ParametroSistema | e : CatalogoIncompleto | «create» CatalogoIncompleto("El parámetro " + codigo() + " no es numérico: " + valor + ".") | Synchronous · new | seq [try] › seq [try] › loop [codigo : PARAMETROS_NUMERICOS] › alt [else] › opt [catch (NumberFormatException e)] |
| 403 | : ParametroSistema | cargarInterfaz : CargarInterfaz | throw CatalogoIncompleto | retorno | seq [try] › seq [try] › loop [codigo : PARAMETROS_NUMERICOS] › alt [else] › opt [catch (NumberFormatException e)] |
| 404 | : ParametroSistema | : LectorParametros | int | retorno | seq [try] › seq [try] › loop [codigo : PARAMETROS_NUMERICOS] › alt [else] |
| 405 | : LectorParametros | cargarInterfaz : CargarInterfaz | entero: int | retorno | seq [try] › seq [try] › loop [codigo : PARAMETROS_NUMERICOS] |
| 406 | cargarInterfaz : CargarInterfaz | e : CatalogoIncompleto | «create» CatalogoIncompleto("El parámetro " + codigo + " debe ser un número mayor que cero.") | Synchronous · new | seq [try] › seq [try] › loop [codigo : PARAMETROS_NUMERICOS] › opt [LectorParametros.entero(parametros, codigo) <= 0] |
| 407 | cargarInterfaz : CargarInterfaz | cargarInterfaz : CargarInterfaz | throw CatalogoIncompleto | retorno | seq [try] › seq [try] › loop [codigo : PARAMETROS_NUMERICOS] › opt [LectorParametros.entero(parametros, codigo) <= 0] |
| 408 | cargarInterfaz : CargarInterfaz | : LectorParametros | texto(parametros, ParametroSistema.ROL_CLIENTE) | Synchronous | seq [try] › seq [try] |
| 409 | : LectorParametros | parametros : RepositorioParametrosJpa | buscarPorCodigo(codigo) | Synchronous | seq [try] › seq [try] |
| 410 | parametros : RepositorioParametrosJpa | : LectorParametros | Optional<ParametroSistema> | retorno | seq [try] › seq [try] |
| 411 | : LectorParametros | e : CatalogoIncompleto | «create» CatalogoIncompleto("Falta el parámetro " + codigo + ".") | Synchronous · new | seq [try] › seq [try] › alt [Optional vacío] |
| 412 | : LectorParametros | cargarInterfaz : CargarInterfaz | throw CatalogoIncompleto | retorno | seq [try] › seq [try] › alt [Optional vacío] |
| 413 | : LectorParametros | : ParametroSistema | valor() | Synchronous | seq [try] › seq [try] › alt [else] |
| 414 | : ParametroSistema | : LectorParametros | String | retorno | seq [try] › seq [try] › alt [else] |
| 415 | : LectorParametros | cargarInterfaz : CargarInterfaz | rolCliente: String | retorno | seq [try] › seq [try] |
| 416 | cargarInterfaz : CargarInterfaz | roles : RepositorioRolesJpa | buscarPorCodigo(rolCliente) | Synchronous | seq [try] › seq [try] |
| 417 | roles : RepositorioRolesJpa | cargarInterfaz : CargarInterfaz | Optional<Rol> | retorno | seq [try] › seq [try] |
| 418 | cargarInterfaz : CargarInterfaz | e : CatalogoIncompleto | «create» CatalogoIncompleto("El rol " + rolCliente + " del parámetro " + ParametroSistema.ROL_CLIENTE + " no existe.") | Synchronous · new | seq [try] › seq [try] › opt [roles.buscarPorCodigo(rolCliente).isEmpty()] |
| 419 | cargarInterfaz : CargarInterfaz | cargarInterfaz : CargarInterfaz | throw CatalogoIncompleto | retorno | seq [try] › seq [try] › opt [roles.buscarPorCodigo(rolCliente).isEmpty()] |
| 420 | cargarInterfaz : CargarInterfaz | r : ResultadoCargaInterfaz | «create» ResultadoCargaInterfaz.cargada() | Synchronous · new | seq [try] › seq [try] |
| 421 | cargarInterfaz : CargarInterfaz | e : CatalogoIncompleto | getMessage() | Synchronous | seq [try] › alt [catch (CatalogoIncompleto e)] FE-1 |
| 422 | cargarInterfaz : CargarInterfaz | r : ResultadoCargaInterfaz | «create» ResultadoCargaInterfaz.fallo(CodigoCargaInterfaz.DATOS_INICIALES_INCOMPLETOS, e.getMessage()) | Synchronous · new | seq [try] › alt [catch (CatalogoIncompleto e)] FE-1 |
| 423 | cargarInterfaz : CargarInterfaz | r : ResultadoCargaInterfaz | «create» ResultadoCargaInterfaz.fallo(CodigoCargaInterfaz.ERROR_CONEXION_BD, e.getMessage()) | Synchronous · new | seq [try] › alt [catch (ErrorAccesoDatos e)] FE-2 |
| 424 | cargarInterfaz : CargarInterfaz | cargarInterfazControlador : CargarInterfazControlador | r: ResultadoCargaInterfaz | retorno | seq [try] |
| 425 | cargarInterfazControlador : CargarInterfazControlador | r : ResultadoCargaInterfaz | codigo() | Synchronous | seq [try] |
| 426 | cargarInterfazControlador : CargarInterfazControlador | r : ResultadoCargaInterfaz | mensaje() | Synchronous | seq [try] › alt [r.codigo() == CodigoCargaInterfaz.ERROR_CONEXION_BD] |
| 427 | cargarInterfazControlador : CargarInterfazControlador | e : ExcepcionBaseDatos | «create» ExcepcionBaseDatos(r.mensaje()) | Synchronous · new | seq [try] › alt [r.codigo() == CodigoCargaInterfaz.ERROR_CONEXION_BD] |
| 428 | cargarInterfazControlador : CargarInterfazControlador | ventana : VentanaPrincipal | throw ExcepcionBaseDatos | retorno | seq [try] › alt [r.codigo() == CodigoCargaInterfaz.ERROR_CONEXION_BD] |
| 429 | cargarInterfazControlador : CargarInterfazControlador | r : ResultadoCargaInterfaz | mensaje() | Synchronous | seq [try] › alt [r.codigo() == CodigoCargaInterfaz.DATOS_INICIALES_INCOMPLETOS] |
| 430 | cargarInterfazControlador : CargarInterfazControlador | e : ExcepcionNegocio | «create» ExcepcionNegocio(r.mensaje()) | Synchronous · new | seq [try] › alt [r.codigo() == CodigoCargaInterfaz.DATOS_INICIALES_INCOMPLETOS] |
| 431 | cargarInterfazControlador : CargarInterfazControlador | ventana : VentanaPrincipal | throw ExcepcionNegocio | retorno | seq [try] › alt [r.codigo() == CodigoCargaInterfaz.DATOS_INICIALES_INCOMPLETOS] |
| 432 | ventana : VentanaPrincipal | : App | true | retorno | seq [try] |
| 433 | ventana : VentanaPrincipal | e : ExcepcionBaseDatos | getMessage() | Synchronous | alt [catch (ExcepcionBaseDatos e)] FE-2 |
| 434 | ventana : VentanaPrincipal | : Mensajes | errorBaseDatos(this, e.getMessage()) | Synchronous | alt [catch (ExcepcionBaseDatos e)] FE-2 |
| 435 | ventana : VentanaPrincipal | : App | false | retorno | alt [catch (ExcepcionBaseDatos e)] FE-2 |
| 436 | ventana : VentanaPrincipal | e : ExcepcionNegocio | getMessage() | Synchronous | alt [catch (ExcepcionNegocio e)] FE-1 |
| 437 | ventana : VentanaPrincipal | : Mensajes | error(this, "Datos iniciales incompletos", e.getMessage()) | Synchronous | alt [catch (ExcepcionNegocio e)] FE-1 |
| 438 | ventana : VentanaPrincipal | : App | false | retorno | alt [catch (ExcepcionNegocio e)] FE-1 |
| 439 | ventana : VentanaPrincipal | : Mensajes | error(this, "Error al cargar la interfaz", String.valueOf(e.getMessage())) | Synchronous | alt [catch (RuntimeException e)] |
| 440 | ventana : VentanaPrincipal | : App | false | retorno | alt [catch (RuntimeException e)] |
| 441 | : App | : System | exit(1) | Synchronous | alt [!ventana.cargarInterfaz()] |
| 442 | : App | ventana : VentanaPrincipal | setVisible(true) | Synchronous | alt [else] |

<!-- Generado por scripts/ea_export.py desde Nuevo_Modelado_and-CL_01_12_2026_v16.qea. NO EDITAR A MANO: se regenera desde el modelo. -->


# DS-ACC-004 Crear Perfil

- **ID estable:** `DS-ACC-004` · **ea_guid:** `{9A8A9E73-19AD-4B00-A75C-05883A9AAD63}`
- **Caso de uso:** CU-ACC-004 Crear Perfil

DS-ACC-004: del clic en «Crear perfil de cliente» hasta el perfil guardado. Fuente: CrearPerfilPanel.java, CrearPerfilControlador.java, CrearPerfilCliente.java.

## Lifelines

| # | Lifeline | Tipo | Estereotipo | Clasificador | Nota |
|---|---|---|---|---|---|
| 1 | Usuario | Actor |  | Usuario | Persona que abre la aplicación. |
| 2 | crear | Sequence |  | Boton | Botón «Crear perfil de cliente» de InicioAccesoPanel (variable local). |
| 3 | panelAcceso | Sequence |  | PanelAcceso | Campo panelAcceso de VentanaPrincipal. |
| 4 | registro | Sequence |  | CrearPerfilPanel | Campo registro de PanelAcceso. |
| 5 | servicio | Sequence |  | CrearPerfilControlador | Campo servicio (PuertoCrearPerfil) de CrearPerfilPanel; lo ejemplifica el Supplier crearPerfil de App.componerServicios al llamar ServiciosConCasosDeUso.crearPe |
| 6 | registro | Sequence |  | RegistroEnCurso | Campo registro de CrearPerfilControlador (RegistroEnCurso.nuevo()). |
| 7 | formulario | Sequence |  | FormularioPerfil | Campo formulario de CrearPerfilPanel. |
| 8 | identificacion | Sequence |  | CampoTexto | Campo identificacion de FormularioPerfil. |
| 9 | nombre | Sequence |  | CampoTexto | Campo nombre de FormularioPerfil. |
| 10 | telefono | Sequence |  | CampoTexto | Campo telefono de FormularioPerfil. |
| 11 | correo | Sequence |  | CampoTexto | Campo correo de FormularioPerfil. |
| 12 | direccion | Sequence |  | CampoTexto | Campo direccion de FormularioPerfil. |
| 13 | ciudad | Sequence |  | CampoTexto | Campo ciudad de FormularioPerfil. |
| 14 | departamento | Sequence |  | CampoTexto | Campo departamento de FormularioPerfil. |
| 15 | codigoPostal | Sequence |  | CampoTexto | Campo codigoPostal de FormularioPerfil. |
| 16 | usuario | Sequence |  | CampoTexto | Campo usuario de FormularioPerfil. |
| 17 | codigoEmpleado | Sequence |  | CampoTexto | Campo codigoEmpleado de FormularioPerfil. |
| 18 | codigoDistribuidor | Sequence |  | CampoTexto | Campo codigoDistribuidor de FormularioPerfil. |
| 19 | numeroTarjeta | Sequence |  | CampoTexto | Campo numeroTarjeta de FormularioPerfil. |
| 20 | titular | Sequence |  | CampoTexto | Campo titular de FormularioPerfil. |
| 21 | pais | Sequence |  | CampoTexto | Campo pais de FormularioPerfil. |
| 22 | clave | Sequence |  | CampoClave | Campo clave de FormularioPerfil. |
| 23 | confirmacion | Sequence |  | CampoClave | Campo confirmacion de FormularioPerfil. |
| 24 | cvv | Sequence |  | CampoClave | Campo cvv de FormularioPerfil. |
| 25 | actualizarTarjeta | Sequence |  | JCheckBox | Campo actualizarTarjeta de FormularioPerfil. |
| 26 | confirmar | Sequence |  | Boton | Botón «Confirmar» de CrearPerfilPanel (variable local). |
| 27 | d | Sequence |  | DatosPerfil | DatosPerfil de la GUI (controlador.simulado.modelo), variable local. |
| 28 |  | Sequence |  | ValidacionMapper | Clase con métodos estáticos (controlador.mappers). |
| 29 | validarRegistroCliente | Sequence |  | ValidarRegistroCliente | ValidarRegistroCliente validarRegistroCliente = new ValidarRegistroCliente(validarRegistro). |
| 30 | validarRegistro | Sequence |  | ValidarDatos | ValidarDatos validarRegistro = new ValidarDatos(catalogos, personas, usuarios, verificarTarjeta): ACC-005 incluido por ACC-004 (valida contra PostgreSQL). |
| 31 | r | Sequence |  | ResultadoValidacion | ResultadoValidacion de la Capa de Servicios; cada «create» está en una rama excluyente. |
| 32 | r | Sequence |  | ResultadoValidacion | ResultadoValidacion de la GUI que devuelve ValidacionMapper.aPantalla; cada «create» está en una rama excluyente. |
| 33 |  | Sequence |  | Mensajes | Clase con métodos estáticos (diálogos). |
| 34 | ventana | Sequence |  | VentanaPrincipal | JFrame principal de la aplicación. |
| 35 | servicios | Sequence |  | ServiciosConCasosDeUso | ServiciosPresentacion servicios: lo devuelve App.componerServicios(). |
| 36 | servicio | Sequence |  | VerificacionCorreoControlador | Campo servicio (PuertoVerificacionCorreo) del diálogo; lo ejemplificó servicios.verificacionCorreo (DS-ACC-004). |
| 37 | verificacion | Sequence |  | VerificacionEnCurso | Campo verificacion de VerificacionCorreoControlador (VerificacionEnCurso.para(correo), DS-ACC-004). |
| 38 | cuenta | Sequence |  | Usuario | Cuenta provisional de la verificación: new Usuario(null, "") en VerificacionEnCurso.para (DS-ACC-004). |
| 39 | verificaciones | Sequence |  | VerificacionesRecientes | VerificacionesRecientes verificaciones = new VerificacionesRecientes(). |
| 40 |  | Sequence |  | VerificacionCorreoDialog | Clase VerificacionCorreoDialog: método estático verificar. |
| 41 | solicitud | Sequence |  | SolicitudValidacion | Record que arma ValidacionMapper.aSolicitud (DS-ACC-004.2). |
| 42 | crearPerfil | Sequence |  | CrearPerfilCliente | CrearPerfilCliente crearPerfil = new CrearPerfilCliente(validarRegistro, catalogos, personas, new RepositorioRolesJpa(fabrica), parametros, new GeneradorSalAlea |
| 43 | ensamblador | Sequence |  | EnsambladorPersona | Campo ensamblador de CrearPerfilCliente (crearPerfil): otro objeto, distinto del de ValidarDatos. |
| 44 | candidata | Sequence |  | Candidata | Record EnsambladorPersona.Candidata; cada «create» está en una rama excluyente. |
| 45 |  | Sequence |  | LectorParametros | Clase con métodos estáticos (paquete de los casos de uso). |
| 46 | parametros | Sequence |  | RepositorioParametrosJpa | IRepositorioParametros parametros = new RepositorioParametrosJpa(fabrica). |
| 47 |  | Sequence |  | ParametroSistema | Lo devuelve parametros.buscarPorCodigo; no tiene «create» en este diagrama porque lo ejemplifica el Repository. |
| 48 |  | Sequence |  | RepositorioRolesJpa | new RepositorioRolesJpa(fabrica), argumento roles de CrearPerfilCliente. |
| 49 | e | Sequence |  | CatalogoIncompleto | Cada «create» está en una rama excluyente; CrearPerfilCliente.ejecutar la atrapa como e. |
| 50 | rolCliente | Sequence |  | Rol | Lo devuelve roles.buscarPorCodigo(rolCliente); no tiene «create» en este diagrama porque lo ejemplifica el Repository. |
| 51 | cliente | Sequence |  | Cliente | Persona candidata (rama CLIENTE). |
| 52 | cuenta | Sequence |  | Usuario | Cuenta candidata: new Usuario(null, nombreUsuario). |
| 53 |  | Sequence |  | GeneradorSalAleatoria | new GeneradorSalAleatoria(), argumento generadorSal de CrearPerfilCliente. |
| 54 | personas | Sequence |  | PersonasConEspejoGui | IRepositorioPersonas personas = new PersonasConEspejoGui(personasJpa, gui.personas()). |
| 55 | r | Sequence |  | ResultadoCrearPerfil | Record; cada «create» está en una rama excluyente. |
| 56 | ex | Sequence |  | ExcepcionBaseDatos | La lanza CrearPerfilControlador; CrearPerfilPanel la atrapa como ex. |
| 57 | ex | Sequence |  | ExcepcionNegocio | La lanza CrearPerfilControlador; CrearPerfilPanel la atrapa como ex. |
| 58 | almacen | Sequence |  | AlmacenDatos | Almacén en memoria de la GUI (AlmacenDatos.get() en App.componerServicios); lo usa la lambda clientePorUsuario. |
| 59 |  | Sequence |  | Usuario | Cuenta de la GUI que devuelve almacen.buscarUsuario(nombre). |

## Referencias (ref)

- ACC-004.1 Obtener datos del formulario
- ACC-004.2 Armar la solicitud de validacion
- ACC-005 Validar Datos
- ACC-006 Realizar Autenticacion en Dos Pasos
- ACC-004.2 Armar la solicitud de validacion
- ACC-005 Validar Datos
- ACC-005.1 Ensamblar persona

## Fragmentos combinados

- **loop** [c : identificacion, nombre, telefono, correo, direccion, ciudad, departamento, codigoPostal, usuario, codigoEmpleado, codigoDistribuidor, numeroTarjeta, titular] — 
- **opt** [modo == Modo.EDICION_CLIENTE] — 
- **opt** [!resultado.valido() && resultado.codigo() != ERROR_CONEXION_BD] — DA-ACC-004: «¿Resultado?» = No → mensaje de error → «¿Intentos fallidos < 3?».
- **alt** [r.valido()] | [else] — 
- **break** [r.getCodigo() == CodigoResultadoValidacion.ERROR_CONEXION_BD]  FE-4 — 
- **break** [!r.isValido()]  FE-1 / FE-2 — DA-ACC-004: ¿Intentos fallidos < 3?
- **opt** [servicio.registroCerrado()]  FE-2 — Tres rechazos: se cierra el registro.
- **break** [!VerificacionCorreoDialog.verificar(…)]  FE-3 — DA-ACC-004: «¿Correo verificado?» = No.
- **alt** [try] | [catch (ExcepcionBaseDatos ex)]  FE-4 | [catch (ExcepcionNegocio ex)] — 
- **break** [solicitud.tipo() != TipoPerfil.CLIENTE] — 
- **opt** [verificacion != null] — 
- **break** [!correoVerificado(solicitud, verificacion)]  FE-3 — 
- **alt** [try] | [catch (ErrorAccesoDatos | CatalogoIncompleto e)]  FE-4 — 
- **break** [validacion.codigo() == ERROR_CONEXION_BD]  FE-4 — 
- **break** [!validacion.valido()]  FE-1 — 
- **alt** [Optional vacío] | [else] — 
- **break** [rol vacío: orElseThrow] — 
- **alt** [r.codigo() == CodigoCrearPerfil.ERROR_CONEXION_BD] | [!r.exitoso()] | [else]  FP — 

## Mensajes

| # | Desde | Hacia | Mensaje | Tipo | Fragmento(s) |
|---|---|---|---|---|---|
| 1 | Usuario | crear : Boton | clic en «Crear perfil de cliente»() | Synchronous |  |
| 2 | crear : Boton | panelAcceso : PanelAcceso | mostrar(PanelAcceso.REGISTRO) | Synchronous |  |
| 3 | panelAcceso : PanelAcceso | registro : CrearPerfilPanel | alMostrar() | Synchronous |  |
| 4 | registro : CrearPerfilPanel | servicio : CrearPerfilControlador | nuevoRegistro() | Synchronous |  |
| 5 | servicio : CrearPerfilControlador | registro : RegistroEnCurso | «create» RegistroEnCurso.nuevo() | Synchronous · new |  |
| 6 | registro : CrearPerfilPanel | formulario : FormularioPerfil | limpiar() | Synchronous |  |
| 7 | formulario : FormularioPerfil | identificacion : CampoTexto | setText("") | Synchronous | loop [c : identificacion, nombre, telefono, correo, direccion, ciudad, departamento, codigoPostal, usuario, codigoEmpleado, codigoDistribuidor, numeroTarjeta, titular] |
| 8 | formulario : FormularioPerfil | nombre : CampoTexto | setText("") | Synchronous | loop [c : identificacion, nombre, telefono, correo, direccion, ciudad, departamento, codigoPostal, usuario, codigoEmpleado, codigoDistribuidor, numeroTarjeta, titular] |
| 9 | formulario : FormularioPerfil | telefono : CampoTexto | setText("") | Synchronous | loop [c : identificacion, nombre, telefono, correo, direccion, ciudad, departamento, codigoPostal, usuario, codigoEmpleado, codigoDistribuidor, numeroTarjeta, titular] |
| 10 | formulario : FormularioPerfil | correo : CampoTexto | setText("") | Synchronous | loop [c : identificacion, nombre, telefono, correo, direccion, ciudad, departamento, codigoPostal, usuario, codigoEmpleado, codigoDistribuidor, numeroTarjeta, titular] |
| 11 | formulario : FormularioPerfil | direccion : CampoTexto | setText("") | Synchronous | loop [c : identificacion, nombre, telefono, correo, direccion, ciudad, departamento, codigoPostal, usuario, codigoEmpleado, codigoDistribuidor, numeroTarjeta, titular] |
| 12 | formulario : FormularioPerfil | ciudad : CampoTexto | setText("") | Synchronous | loop [c : identificacion, nombre, telefono, correo, direccion, ciudad, departamento, codigoPostal, usuario, codigoEmpleado, codigoDistribuidor, numeroTarjeta, titular] |
| 13 | formulario : FormularioPerfil | departamento : CampoTexto | setText("") | Synchronous | loop [c : identificacion, nombre, telefono, correo, direccion, ciudad, departamento, codigoPostal, usuario, codigoEmpleado, codigoDistribuidor, numeroTarjeta, titular] |
| 14 | formulario : FormularioPerfil | codigoPostal : CampoTexto | setText("") | Synchronous | loop [c : identificacion, nombre, telefono, correo, direccion, ciudad, departamento, codigoPostal, usuario, codigoEmpleado, codigoDistribuidor, numeroTarjeta, titular] |
| 15 | formulario : FormularioPerfil | usuario : CampoTexto | setText("") | Synchronous | loop [c : identificacion, nombre, telefono, correo, direccion, ciudad, departamento, codigoPostal, usuario, codigoEmpleado, codigoDistribuidor, numeroTarjeta, titular] |
| 16 | formulario : FormularioPerfil | codigoEmpleado : CampoTexto | setText("") | Synchronous | loop [c : identificacion, nombre, telefono, correo, direccion, ciudad, departamento, codigoPostal, usuario, codigoEmpleado, codigoDistribuidor, numeroTarjeta, titular] |
| 17 | formulario : FormularioPerfil | codigoDistribuidor : CampoTexto | setText("") | Synchronous | loop [c : identificacion, nombre, telefono, correo, direccion, ciudad, departamento, codigoPostal, usuario, codigoEmpleado, codigoDistribuidor, numeroTarjeta, titular] |
| 18 | formulario : FormularioPerfil | numeroTarjeta : CampoTexto | setText("") | Synchronous | loop [c : identificacion, nombre, telefono, correo, direccion, ciudad, departamento, codigoPostal, usuario, codigoEmpleado, codigoDistribuidor, numeroTarjeta, titular] |
| 19 | formulario : FormularioPerfil | titular : CampoTexto | setText("") | Synchronous | loop [c : identificacion, nombre, telefono, correo, direccion, ciudad, departamento, codigoPostal, usuario, codigoEmpleado, codigoDistribuidor, numeroTarjeta, titular] |
| 20 | formulario : FormularioPerfil | pais : CampoTexto | setText("Colombia") | Synchronous |  |
| 21 | formulario : FormularioPerfil | clave : CampoClave | setText("") | Synchronous |  |
| 22 | formulario : FormularioPerfil | confirmacion : CampoClave | setText("") | Synchronous |  |
| 23 | formulario : FormularioPerfil | cvv : CampoClave | setText("") | Synchronous |  |
| 24 | formulario : FormularioPerfil | actualizarTarjeta : JCheckBox | setSelected(false) | Synchronous |  |
| 25 | formulario : FormularioPerfil | formulario : FormularioPerfil | habilitarTarjeta(false) | Synchronous | opt [modo == Modo.EDICION_CLIENTE] |
| 26 | panelAcceso : PanelAcceso | panelAcceso : PanelAcceso | tarjetas.show(contenido, tarjeta) | Synchronous |  |
| 27 | Usuario | formulario : FormularioPerfil | diligencia datos personales, credenciales, paquete y tarjeta() | Synchronous |  |
| 28 | Usuario | confirmar : Boton | clic en «Confirmar»() | Synchronous |  |
| 29 | confirmar : Boton | registro : CrearPerfilPanel | confirmar() | Synchronous |  |
| 30 | registro : CrearPerfilPanel | formulario : FormularioPerfil | obtenerDatos() | Synchronous |  |
| 31 | formulario : FormularioPerfil | registro : CrearPerfilPanel | datos: DatosPerfil | retorno |  |
| 32 | registro : CrearPerfilPanel | servicio : CrearPerfilControlador | validar(datos, Rol.CLIENTE, null) | Synchronous |  |
| 33 | servicio : CrearPerfilControlador | : ValidacionMapper | aSolicitud(datos, rol, excluir) | Synchronous |  |
| 34 | : ValidacionMapper | servicio : CrearPerfilControlador | solicitud: SolicitudValidacion | retorno |  |
| 35 | servicio : CrearPerfilControlador | validarRegistroCliente : ValidarRegistroCliente | ejecutar(registro, ValidacionMapper.aSolicitud(datos, rol, excluir)) | Synchronous |  |
| 36 | validarRegistroCliente : ValidarRegistroCliente | validarRegistro : ValidarDatos | ejecutar(solicitud) | Synchronous |  |
| 37 | validarRegistro : ValidarDatos | validarRegistroCliente : ValidarRegistroCliente | resultado: ResultadoValidacion | retorno |  |
| 38 | validarRegistroCliente : ValidarRegistroCliente | r : ResultadoValidacion | valido() | Synchronous |  |
| 39 | validarRegistroCliente : ValidarRegistroCliente | r : ResultadoValidacion | codigo() | Synchronous |  |
| 40 | validarRegistroCliente : ValidarRegistroCliente | registro : RegistroEnCurso | registrarRechazo() | Synchronous | opt [!resultado.valido() && resultado.codigo() != ERROR_CONEXION_BD] |
| 41 | validarRegistroCliente : ValidarRegistroCliente | servicio : CrearPerfilControlador | resultado: ResultadoValidacion | retorno |  |
| 42 | servicio : CrearPerfilControlador | : ValidacionMapper | aPantalla(r) | Synchronous |  |
| 43 | : ValidacionMapper | r : ResultadoValidacion | valido() | Synchronous |  |
| 44 | : ValidacionMapper | r : ResultadoValidacion | «create» ResultadoValidacion.valido() | Synchronous · new | alt [r.valido()] |
| 45 | : ValidacionMapper | r : ResultadoValidacion | codigo() | Synchronous | alt [else] |
| 46 | : ValidacionMapper | r : ResultadoValidacion | mensaje() | Synchronous | alt [else] |
| 47 | : ValidacionMapper | r : ResultadoValidacion | «create» ResultadoValidacion(CodigoResultadoValidacion.valueOf(r.codigo().name()), r.mensaje()) | Synchronous · new | alt [else] |
| 48 | : ValidacionMapper | servicio : CrearPerfilControlador | ResultadoValidacion | retorno |  |
| 49 | servicio : CrearPerfilControlador | registro : CrearPerfilPanel | r: ResultadoValidacion | retorno |  |
| 50 | registro : CrearPerfilPanel | r : ResultadoValidacion | getCodigo() | Synchronous |  |
| 51 | registro : CrearPerfilPanel | r : ResultadoValidacion | getMensaje() | Synchronous | break [r.getCodigo() == CodigoResultadoValidacion.ERROR_CONEXION_BD] FE-4 |
| 52 | registro : CrearPerfilPanel | : Mensajes | errorBaseDatos(this, r.getMensaje()) | Synchronous | break [r.getCodigo() == CodigoResultadoValidacion.ERROR_CONEXION_BD] FE-4 |
| 53 | registro : CrearPerfilPanel | r : ResultadoValidacion | isValido() | Synchronous |  |
| 54 | registro : CrearPerfilPanel | r : ResultadoValidacion | getCodigo() | Synchronous | break [!r.isValido()] FE-1 / FE-2 |
| 55 | registro : CrearPerfilPanel | r : ResultadoValidacion | getMensaje() | Synchronous | break [!r.isValido()] FE-1 / FE-2 |
| 56 | registro : CrearPerfilPanel | : Mensajes | error(this, "Error en los datos · " + r.getCodigo().getEtiqueta(), r.getMensaje()) | Synchronous | break [!r.isValido()] FE-1 / FE-2 |
| 57 | registro : CrearPerfilPanel | servicio : CrearPerfilControlador | registroCerrado() | Synchronous | break [!r.isValido()] FE-1 / FE-2 |
| 58 | servicio : CrearPerfilControlador | registro : RegistroEnCurso | cerrado() | Synchronous | break [!r.isValido()] FE-1 / FE-2 |
| 59 | servicio : CrearPerfilControlador | registro : CrearPerfilPanel | boolean | retorno | break [!r.isValido()] FE-1 / FE-2 |
| 60 | registro : CrearPerfilPanel | panelAcceso : PanelAcceso | mostrar(PanelAcceso.INICIO) | Synchronous | break [!r.isValido()] FE-1 / FE-2 › opt [servicio.registroCerrado()] FE-2 |
| 61 | registro : CrearPerfilPanel | panelAcceso : PanelAcceso | servicios() | Synchronous |  |
| 62 | panelAcceso : PanelAcceso | ventana : VentanaPrincipal | servicios() | Synchronous |  |
| 63 | ventana : VentanaPrincipal | panelAcceso : PanelAcceso | servicios: ServiciosPresentacion | retorno |  |
| 64 | panelAcceso : PanelAcceso | registro : CrearPerfilPanel | servicios: ServiciosPresentacion | retorno |  |
| 65 | registro : CrearPerfilPanel | servicios : ServiciosConCasosDeUso | verificacionCorreo(datos.correo) | Synchronous |  |
| 66 | servicios : ServiciosConCasosDeUso | servicio : VerificacionCorreoControlador | «create» VerificacionCorreoControlador(enviarCodigo, verificarCodigo, bandeja, destino) | Synchronous · new |  |
| 67 | servicio : VerificacionCorreoControlador | verificacion : VerificacionEnCurso | «create» VerificacionEnCurso.para(correo) | Synchronous · new |  |
| 68 | verificacion : VerificacionEnCurso | cuenta : Usuario | «create» Usuario(null, "") | Synchronous · new |  |
| 69 | servicios : ServiciosConCasosDeUso | servicio : VerificacionCorreoControlador | verificacion() | Synchronous |  |
| 70 | servicios : ServiciosConCasosDeUso | verificaciones : VerificacionesRecientes | registrar(controlador.verificacion()) | Synchronous |  |
| 71 | verificaciones : VerificacionesRecientes | verificacion : VerificacionEnCurso | correo() | Synchronous |  |
| 72 | servicios : ServiciosConCasosDeUso | registro : CrearPerfilPanel | PuertoVerificacionCorreo | retorno |  |
| 73 | registro : CrearPerfilPanel | : VerificacionCorreoDialog | verificar(this, datos.correo, acceso.servicios().verificacionCorreo(datos.correo)) | Synchronous |  |
| 74 | : VerificacionCorreoDialog | registro : CrearPerfilPanel | verificado: boolean | retorno |  |
| 75 | registro : CrearPerfilPanel | : Mensajes | advertencia(this, "Correo no verificado", "No se creó el perfil porque el correo electrónico no fue verificado.") | Synchronous | break [!VerificacionCorreoDialog.verificar(…)] FE-3 |
| 76 | registro : CrearPerfilPanel | panelAcceso : PanelAcceso | mostrar(PanelAcceso.INICIO) | Synchronous | break [!VerificacionCorreoDialog.verificar(…)] FE-3 |
| 77 | registro : CrearPerfilPanel | servicio : CrearPerfilControlador | crearCliente(datos) | Synchronous | alt [try] |
| 78 | servicio : CrearPerfilControlador | : ValidacionMapper | aSolicitud(datos, Rol.CLIENTE, null) | Synchronous | alt [try] |
| 79 | servicio : CrearPerfilControlador | verificaciones : VerificacionesRecientes | ultimaPara(datos.correo) | Synchronous | alt [try] |
| 80 | verificaciones : VerificacionesRecientes | servicio : CrearPerfilControlador | Optional<VerificacionEnCurso> | retorno | alt [try] |
| 81 | servicio : CrearPerfilControlador | crearPerfil : CrearPerfilCliente | ejecutar(solicitud, verificaciones.ultimaPara(datos.correo).orElse(null)) | Synchronous | alt [try] |
| 82 | crearPerfil : CrearPerfilCliente | solicitud : SolicitudValidacion | tipo() | Synchronous | alt [try] |
| 83 | crearPerfil : CrearPerfilCliente | servicio : CrearPerfilControlador | throw IllegalArgumentException | retorno | alt [try] › break [solicitud.tipo() != TipoPerfil.CLIENTE] |
| 84 | crearPerfil : CrearPerfilCliente | crearPerfil : CrearPerfilCliente | correoVerificado(solicitud, verificacion) | Synchronous | alt [try] |
| 85 | crearPerfil : CrearPerfilCliente | verificacion : VerificacionEnCurso | correoVerificado() | Synchronous | alt [try] › opt [verificacion != null] |
| 86 | verificacion : VerificacionEnCurso | cuenta : Usuario | estadoCuenta() | Synchronous | alt [try] › opt [verificacion != null] |
| 87 | crearPerfil : CrearPerfilCliente | verificacion : VerificacionEnCurso | correo() | Synchronous | alt [try] › opt [verificacion != null] |
| 88 | crearPerfil : CrearPerfilCliente | solicitud : SolicitudValidacion | datos() | Synchronous | alt [try] › opt [verificacion != null] |
| 89 | crearPerfil : CrearPerfilCliente | r : ResultadoCrearPerfil | «create» ResultadoCrearPerfil(CodigoCrearPerfil.CORREO_NO_VERIFICADO, MENSAJE_NO_VERIFICADO) | Synchronous · new | alt [try] › break [!correoVerificado(solicitud, verificacion)] FE-3 |
| 90 | crearPerfil : CrearPerfilCliente | crearPerfil : CrearPerfilCliente | guardar(solicitud) | Synchronous | alt [try] › alt [try] |
| 91 | crearPerfil : CrearPerfilCliente | validarRegistro : ValidarDatos | ejecutar(solicitud) | Synchronous | alt [try] › alt [try] |
| 92 | validarRegistro : ValidarDatos | crearPerfil : CrearPerfilCliente | validacion: ResultadoValidacion | retorno | alt [try] › alt [try] |
| 93 | crearPerfil : CrearPerfilCliente | r : ResultadoValidacion | codigo() | Synchronous | alt [try] › alt [try] |
| 94 | crearPerfil : CrearPerfilCliente | r : ResultadoValidacion | mensaje() | Synchronous | alt [try] › alt [try] › break [validacion.codigo() == ERROR_CONEXION_BD] FE-4 |
| 95 | crearPerfil : CrearPerfilCliente | r : ResultadoCrearPerfil | «create» ResultadoCrearPerfil(CodigoCrearPerfil.ERROR_CONEXION_BD, validacion.mensaje()) | Synchronous · new | alt [try] › alt [try] › break [validacion.codigo() == ERROR_CONEXION_BD] FE-4 |
| 96 | crearPerfil : CrearPerfilCliente | r : ResultadoValidacion | valido() | Synchronous | alt [try] › alt [try] |
| 97 | crearPerfil : CrearPerfilCliente | r : ResultadoValidacion | mensaje() | Synchronous | alt [try] › alt [try] › break [!validacion.valido()] FE-1 |
| 98 | crearPerfil : CrearPerfilCliente | r : ResultadoCrearPerfil | «create» ResultadoCrearPerfil(CodigoCrearPerfil.DATOS_NO_VALIDOS, validacion.mensaje()) | Synchronous · new | alt [try] › alt [try] › break [!validacion.valido()] FE-1 |
| 99 | crearPerfil : CrearPerfilCliente | ensamblador : EnsambladorPersona | ensamblar(solicitud) | Synchronous | alt [try] › alt [try] |
| 100 | ensamblador : EnsambladorPersona | crearPerfil : CrearPerfilCliente | candidata: Candidata | retorno | alt [try] › alt [try] |
| 101 | crearPerfil : CrearPerfilCliente | candidata : Candidata | persona() | Synchronous | alt [try] › alt [try] |
| 102 | candidata : Candidata | crearPerfil : CrearPerfilCliente | cliente: Persona | retorno | alt [try] › alt [try] |
| 103 | crearPerfil : CrearPerfilCliente | : LectorParametros | texto(parametros, ParametroSistema.ROL_CLIENTE) | Synchronous | alt [try] › alt [try] |
| 104 | : LectorParametros | parametros : RepositorioParametrosJpa | buscarPorCodigo(codigo) | Synchronous | alt [try] › alt [try] |
| 105 | parametros : RepositorioParametrosJpa | : LectorParametros | Optional<ParametroSistema> | retorno | alt [try] › alt [try] |
| 106 | : LectorParametros | e : CatalogoIncompleto | «create» CatalogoIncompleto("Falta el parámetro " + codigo + ".") | Synchronous · new | alt [try] › alt [try] › alt [Optional vacío] |
| 107 | : LectorParametros | crearPerfil : CrearPerfilCliente | throw CatalogoIncompleto | retorno | alt [try] › alt [try] › alt [Optional vacío] |
| 108 | : LectorParametros | : ParametroSistema | valor() | Synchronous | alt [try] › alt [try] › alt [else] |
| 109 | : ParametroSistema | : LectorParametros | String | retorno | alt [try] › alt [try] › alt [else] |
| 110 | : LectorParametros | crearPerfil : CrearPerfilCliente | rolCliente: String | retorno | alt [try] › alt [try] |
| 111 | crearPerfil : CrearPerfilCliente | : RepositorioRolesJpa | buscarPorCodigo(LectorParametros.texto(parametros, ParametroSistema.ROL_CLIENTE)) | Synchronous | alt [try] › alt [try] |
| 112 | : RepositorioRolesJpa | crearPerfil : CrearPerfilCliente | Optional<Rol> | retorno | alt [try] › alt [try] |
| 113 | crearPerfil : CrearPerfilCliente | e : CatalogoIncompleto | «create» CatalogoIncompleto("No existe el rol de cliente.") | Synchronous · new | alt [try] › alt [try] › break [rol vacío: orElseThrow] |
| 114 | crearPerfil : CrearPerfilCliente | crearPerfil : CrearPerfilCliente | throw CatalogoIncompleto | retorno | alt [try] › alt [try] › break [rol vacío: orElseThrow] |
| 115 | crearPerfil : CrearPerfilCliente | cliente : Cliente | cuenta() | Synchronous | alt [try] › alt [try] |
| 116 | cliente : Cliente | crearPerfil : CrearPerfilCliente | cuenta: Usuario | retorno | alt [try] › alt [try] |
| 117 | crearPerfil : CrearPerfilCliente | solicitud : SolicitudValidacion | datos() | Synchronous | alt [try] › alt [try] |
| 118 | crearPerfil : CrearPerfilCliente | : GeneradorSalAleatoria | generar() | Synchronous | alt [try] › alt [try] |
| 119 | : GeneradorSalAleatoria | crearPerfil : CrearPerfilCliente | sal: String | retorno | alt [try] › alt [try] |
| 120 | crearPerfil : CrearPerfilCliente | cuenta : Usuario | cambiarCredencial(solicitud.datos().credencial, generadorSal.generar()) | Synchronous | alt [try] › alt [try] |
| 121 | crearPerfil : CrearPerfilCliente | cuenta : Usuario | asignarRol(rolCliente) | Synchronous | alt [try] › alt [try] |
| 122 | crearPerfil : CrearPerfilCliente | cuenta : Usuario | activar() | Synchronous | alt [try] › alt [try] |
| 123 | crearPerfil : CrearPerfilCliente | personas : PersonasConEspejoGui | guardar(cliente) | Synchronous | alt [try] › alt [try] |
| 124 | crearPerfil : CrearPerfilCliente | cuenta : Usuario | nombreUsuario() | Synchronous | alt [try] › alt [try] |
| 125 | crearPerfil : CrearPerfilCliente | r : ResultadoCrearPerfil | «create» ResultadoCrearPerfil(CodigoCrearPerfil.PERFIL_CREADO, MENSAJE_CREADO.formatted(cuenta.nombreUsuario())) | Synchronous · new | alt [try] › alt [try] |
| 126 | crearPerfil : CrearPerfilCliente | e : CatalogoIncompleto | getMessage() | Synchronous | alt [try] › alt [catch (ErrorAccesoDatos \| CatalogoIncompleto e)] FE-4 |
| 127 | crearPerfil : CrearPerfilCliente | r : ResultadoCrearPerfil | «create» ResultadoCrearPerfil(CodigoCrearPerfil.ERROR_CONEXION_BD, e.getMessage()) | Synchronous · new | alt [try] › alt [catch (ErrorAccesoDatos \| CatalogoIncompleto e)] FE-4 |
| 128 | crearPerfil : CrearPerfilCliente | servicio : CrearPerfilControlador | r: ResultadoCrearPerfil | retorno | alt [try] |
| 129 | servicio : CrearPerfilControlador | r : ResultadoCrearPerfil | codigo() | Synchronous | alt [try] |
| 130 | servicio : CrearPerfilControlador | r : ResultadoCrearPerfil | mensaje() | Synchronous | alt [try] › alt [r.codigo() == CodigoCrearPerfil.ERROR_CONEXION_BD] |
| 131 | servicio : CrearPerfilControlador | ex : ExcepcionBaseDatos | «create» ExcepcionBaseDatos(r.mensaje()) | Synchronous · new | alt [try] › alt [r.codigo() == CodigoCrearPerfil.ERROR_CONEXION_BD] |
| 132 | servicio : CrearPerfilControlador | registro : CrearPerfilPanel | throw ExcepcionBaseDatos | retorno | alt [try] › alt [r.codigo() == CodigoCrearPerfil.ERROR_CONEXION_BD] |
| 133 | servicio : CrearPerfilControlador | r : ResultadoCrearPerfil | exitoso() | Synchronous | alt [try] › alt [!r.exitoso()] |
| 134 | servicio : CrearPerfilControlador | r : ResultadoCrearPerfil | mensaje() | Synchronous | alt [try] › alt [!r.exitoso()] |
| 135 | servicio : CrearPerfilControlador | ex : ExcepcionNegocio | «create» ExcepcionNegocio(r.mensaje()) | Synchronous · new | alt [try] › alt [!r.exitoso()] |
| 136 | servicio : CrearPerfilControlador | registro : CrearPerfilPanel | throw ExcepcionNegocio | retorno | alt [try] › alt [!r.exitoso()] |
| 137 | servicio : CrearPerfilControlador | almacen : AlmacenDatos | buscarUsuario(nombre) | Synchronous | alt [try] › alt [else] FP |
| 138 | almacen : AlmacenDatos | servicio : CrearPerfilControlador | Optional<Usuario> | retorno | alt [try] › alt [else] FP |
| 139 | servicio : CrearPerfilControlador | : Usuario | getPersona() | Synchronous | alt [try] › alt [else] FP |
| 140 | servicio : CrearPerfilControlador | registro : CrearPerfilPanel | Cliente | retorno | alt [try] › alt [else] FP |
| 141 | registro : CrearPerfilPanel | : Mensajes | exito(this, "Registro exitoso", "Su perfil fue creado. Ya puede iniciar sesión con el usuario \"" + datos.nombreUsuario + "\".") | Synchronous | alt [try] |
| 142 | registro : CrearPerfilPanel | panelAcceso : PanelAcceso | mostrar(PanelAcceso.INICIO) | Synchronous | alt [try] |
| 143 | registro : CrearPerfilPanel | ex : ExcepcionBaseDatos | getMessage() | Synchronous | alt [catch (ExcepcionBaseDatos ex)] FE-4 |
| 144 | registro : CrearPerfilPanel | : Mensajes | errorBaseDatos(this, ex.getMessage()) | Synchronous | alt [catch (ExcepcionBaseDatos ex)] FE-4 |
| 145 | registro : CrearPerfilPanel | ex : ExcepcionNegocio | getMessage() | Synchronous | alt [catch (ExcepcionNegocio ex)] |
| 146 | registro : CrearPerfilPanel | : Mensajes | error(this, "No se creó el perfil", ex.getMessage()) | Synchronous | alt [catch (ExcepcionNegocio ex)] |

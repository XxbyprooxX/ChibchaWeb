<!-- Generado por scripts/ea_export.py desde Nuevo_Modelado_and-CL_05_12_2026_v17.qea. NO EDITAR A MANO: se regenera desde el modelo. -->


# DS-ACC-004 Crear Perfil

- **ID estable:** `DS-ACC-004` · **ea_guid:** `{9A8A9E73-19AD-4B00-A75C-05883A9AAD63}`
- **Caso de uso:** CU-ACC-004 Crear Perfil

DS-ACC-004: del clic en «Crear perfil de cliente» hasta el perfil guardado. Fuente: CrearPerfilPanel.java, FormularioPerfil.java, CrearPerfilControlador.java, ValidacionMapper.java, CrearPerfilCliente.java.

## Lifelines

| # | Lifeline | Tipo | Estereotipo | Clasificador | Nota |
|---|---|---|---|---|---|
| 1 | Usuario | Actor |  | Usuario | Persona que abre la aplicación. |
| 2 | crear | Sequence | boundary | Boton | Botón «Crear perfil de cliente» de InicioAccesoPanel (variable local). |
| 3 | panelAcceso | Sequence | boundary | PanelAcceso | Campo panelAcceso de VentanaPrincipal. |
| 4 | registro | Sequence | boundary | CrearPerfilPanel | Campo registro de PanelAcceso. |
| 5 | servicio | Sequence | boundary | CrearPerfilControlador | Campo servicio (PuertoCrearPerfil) de CrearPerfilPanel; lo ejemplifica el Supplier crearPerfil de App.componerServicios al llamar ServiciosConCasosDeUso.crearPe |
| 6 | registro | Sequence | control | RegistroEnCurso | Campo registro de CrearPerfilControlador (RegistroEnCurso.nuevo()). |
| 7 | formulario | Sequence | boundary | FormularioPerfil | Campo formulario de CrearPerfilPanel. |
| 8 | identificacion | Sequence | boundary | CampoTexto | Campo identificacion de FormularioPerfil. |
| 9 | nombre | Sequence | boundary | CampoTexto | Campo nombre de FormularioPerfil. |
| 10 | telefono | Sequence | boundary | CampoTexto | Campo telefono de FormularioPerfil. |
| 11 | correo | Sequence | boundary | CampoTexto | Campo correo de FormularioPerfil. |
| 12 | direccion | Sequence | boundary | CampoTexto | Campo direccion de FormularioPerfil. |
| 13 | ciudad | Sequence | boundary | CampoTexto | Campo ciudad de FormularioPerfil. |
| 14 | departamento | Sequence | boundary | CampoTexto | Campo departamento de FormularioPerfil. |
| 15 | codigoPostal | Sequence | boundary | CampoTexto | Campo codigoPostal de FormularioPerfil. |
| 16 | usuario | Sequence | boundary | CampoTexto | Campo usuario de FormularioPerfil. |
| 17 | codigoEmpleado | Sequence | boundary | CampoTexto | Campo codigoEmpleado de FormularioPerfil. |
| 18 | codigoDistribuidor | Sequence | boundary | CampoTexto | Campo codigoDistribuidor de FormularioPerfil. |
| 19 | numeroTarjeta | Sequence | boundary | CampoTexto | Campo numeroTarjeta de FormularioPerfil. |
| 20 | titular | Sequence | boundary | CampoTexto | Campo titular de FormularioPerfil. |
| 21 | pais | Sequence | boundary | CampoTexto | Campo pais de FormularioPerfil. |
| 22 | clave | Sequence | boundary | CampoClave | Campo clave de FormularioPerfil. |
| 23 | confirmacion | Sequence | boundary | CampoClave | Campo confirmacion de FormularioPerfil. |
| 24 | cvv | Sequence | boundary | CampoClave | Campo cvv de FormularioPerfil. |
| 25 | actualizarTarjeta | Sequence | boundary | JCheckBox | Campo actualizarTarjeta de FormularioPerfil. |
| 26 | confirmar | Sequence | boundary | Boton | Botón «Confirmar» de CrearPerfilPanel (variable local). |
| 27 |  | Sequence | boundary | ValidacionMapper | Clase con métodos estáticos (controlador.mappers). |
| 28 | validarRegistroCliente | Sequence | control | ServicioCrearPerfil | ValidarRegistroCliente validarRegistroCliente = new ValidarRegistroCliente(validarRegistro). |
| 29 | validarRegistro | Sequence | control | ServicioValidarDatos | ValidarDatos validarRegistro = new ValidarDatos(catalogos, personas, usuarios, verificarTarjeta): ACC-005 incluido por ACC-004 (valida contra PostgreSQL). |
| 30 | r | Sequence | control | ResultadoValidacion | ResultadoValidacion de la Capa de Servicios; cada «create» está en una rama excluyente. |
| 31 | r | Sequence | boundary | ResultadoValidacion | ResultadoValidacion de la GUI que devuelve ValidacionMapper.aPantalla; cada «create» está en una rama excluyente. |
| 32 |  | Sequence | boundary | Mensajes | Clase con métodos estáticos (diálogos). |
| 33 | ventana | Sequence | boundary | VentanaPrincipal | JFrame principal de la aplicación. |
| 34 | servicios | Sequence | boundary | ServiciosConCasosDeUso | ServiciosPresentacion servicios: lo devuelve App.componerServicios(). |
| 35 | servicio | Sequence | boundary | VerificacionCorreoControlador | Campo servicio (PuertoVerificacionCorreo) del diálogo; lo ejemplificó servicios.verificacionCorreo (DS-ACC-004). |
| 36 | verificacion | Sequence | control | VerificacionEnCurso | Campo verificacion de VerificacionCorreoControlador (VerificacionEnCurso.para(correo), DS-ACC-004). |
| 37 | cuenta | Sequence | entity | Usuario | Cuenta provisional de la verificación: new Usuario(null, "") en VerificacionEnCurso.para (DS-ACC-004). |
| 38 | verificaciones | Sequence | boundary | VerificacionesRecientes | VerificacionesRecientes verificaciones = new VerificacionesRecientes(). |
| 39 |  | Sequence | boundary | VerificacionCorreoDialog | Clase VerificacionCorreoDialog: método estático verificar. |
| 40 | crearPerfil | Sequence | control | ServicioCrearPerfil | CrearPerfilCliente crearPerfil = new CrearPerfilCliente(validarRegistro, catalogos, personas, new RepositorioRolesJpa(fabrica), parametros, new GeneradorSalAlea |
| 41 | ensamblador | Sequence | control | EnsambladorPersona | Campo ensamblador de CrearPerfilCliente (crearPerfil): otro objeto, distinto del de ValidarDatos. |
| 42 |  | Sequence | control | LectorParametros | Clase con métodos estáticos (paquete de los casos de uso). |
| 43 | parametros | Sequence |  | RepositorioParametrosJpa | IRepositorioParametros parametros = new RepositorioParametrosJpa(fabrica). |
| 44 |  | Sequence | entity | ParametroSistema | Lo devuelve parametros.buscarPorCodigo; no tiene «create» en este diagrama porque lo ejemplifica el Repository. |
| 45 |  | Sequence |  | RepositorioRolesJpa | new RepositorioRolesJpa(fabrica), argumento roles de CrearPerfilCliente. |
| 46 | e | Sequence | entity | CatalogoIncompleto | Cada «create» está en una rama excluyente; CrearPerfilCliente.ejecutar la atrapa como e. |
| 47 | rolCliente | Sequence | entity | Rol | Lo devuelve roles.buscarPorCodigo(rolCliente); no tiene «create» en este diagrama porque lo ejemplifica el Repository. |
| 48 |  | Sequence |  | GeneradorSalAleatoria | new GeneradorSalAleatoria(), argumento generadorSal de CrearPerfilCliente. |
| 49 | personas | Sequence |  | PersonasConEspejoGui | IRepositorioPersonas personas = new PersonasConEspejoGui(personasJpa, gui.personas()). |
| 50 | r | Sequence | control | ResultadoCrearPerfil | Record; cada «create» está en una rama excluyente. |
| 51 | ex | Sequence | boundary | ExcepcionBaseDatos | La lanza CrearPerfilControlador; CrearPerfilPanel la atrapa como ex. |
| 52 | ex | Sequence | boundary | ExcepcionNegocio | La lanza CrearPerfilControlador; CrearPerfilPanel la atrapa como ex. |
| 53 | almacen | Sequence | boundary | AlmacenDatos | Almacén en memoria de la GUI (AlmacenDatos.get() en App.componerServicios); lo usa la lambda clientePorUsuario. |
| 54 |  | Sequence | boundary | Usuario | Cuenta de la GUI que devuelve almacen.buscarUsuario(nombre). |
| 55 | d | Sequence | boundary | DatosPerfil | DatosPerfil de la GUI (controlador.simulado.modelo), variable local. |
| 56 |  | Sequence | boundary | Direccion | new Direccion(…) de la GUI, asignada a d.direccion. |
| 57 | tipoId | Sequence | boundary | JComboBox | Campo tipoId de FormularioPerfil (Componentes.combo). |
| 58 | area | Sequence | boundary | JComboBox | Campo area de FormularioPerfil (Componentes.combo). |
| 59 | nivel | Sequence | boundary | JComboBox | Campo nivel de FormularioPerfil (Componentes.combo). |
| 60 | plan | Sequence | boundary | JComboBox | Campo plan de FormularioPerfil (Componentes.combo). |
| 61 | periodo | Sequence | boundary | JComboBox | Campo periodo de FormularioPerfil (Componentes.combo). |
| 62 | franquicia | Sequence | boundary | JComboBox | Campo franquicia de FormularioPerfil (Componentes.combo). |
| 63 | mes | Sequence | boundary | JComboBox | Campo mes de FormularioPerfil (Componentes.combo). |
| 64 | anio | Sequence | boundary | JComboBox | Campo anio de FormularioPerfil (Componentes.combo). |
| 65 |  | Sequence | boundary | TipoIdentificacion | f.tipoIdentificacion (ítem del combo tipoId). |
| 66 |  | Sequence | boundary | AreaEmpleado | f.area (ítem del combo area). |
| 67 |  | Sequence | boundary | NivelSoporte | f.nivelSoporte (ítem del combo nivel). |
| 68 |  | Sequence | boundary | PlanHosting | f.plan (ítem del combo plan). |
| 69 |  | Sequence | boundary | PeriodoPago | f.periodoPago (ítem del combo periodo). |
| 70 |  | Sequence | boundary | FranquiciaTarjeta | f.franquicia (ítem del combo franquicia). |
| 71 | d | Sequence | control | DatosPerfil | DatosPerfil de la Capa de Servicios que arma ValidacionMapper.aDatos. |
| 72 | solicitud | Sequence | control | SolicitudValidacion | Record que arma ValidacionMapper.aSolicitud; cada «create» está en una rama excluyente. |
| 73 | d | Sequence | control | DatosPerfil | DatosPerfil de la Capa de Servicios que arma ValidacionMapper.aDatos. |
| 74 | solicitud | Sequence | control | SolicitudValidacion | Record que arma ValidacionMapper.aSolicitud; cada «create» está en una rama excluyente. |
| 75 | catalogos | Sequence | control | CatalogosPerfil | CatalogosPerfil catalogos (record con los Repository de los catálogos). |
| 76 |  | Sequence |  | IRepositorioTiposIdentificacion | Objeto lambda que devuelve catalogosJpa.tiposIdentificacion() (RepositoriosCatalogoJpa); no tiene clase propia, por eso no tiene «create»: llega como valor de r |
| 77 | cuenta | Sequence | entity | Usuario | Cuenta candidata: new Usuario(null, nombreUsuario). |
| 78 | direccion | Sequence | entity | Direccion | Value Object Direccion de la persona candidata. |
| 79 | cliente | Sequence | entity | Cliente | Persona candidata (rama CLIENTE). |
| 80 |  | Sequence |  | IRepositorioPlanesHosting | Objeto lambda que devuelve catalogosJpa.planes() (RepositoriosCatalogoJpa); no tiene clase propia, por eso no tiene «create»: llega como valor de retorno. |
| 81 |  | Sequence |  | IRepositorioPeriodosPago | Objeto lambda que devuelve catalogosJpa.periodos() (RepositoriosCatalogoJpa); no tiene clase propia, por eso no tiene «create»: llega como valor de retorno. |
| 82 |  | Sequence | entity | SitioWeb | new SitioWeb(null, "", plan.get(), periodo.get(), true). |
| 83 |  | Sequence |  | IRepositorioFranquicias | Objeto lambda que devuelve catalogosJpa.franquicias() (RepositoriosCatalogoJpa); no tiene clase propia, por eso no tiene «create»: llega como valor de retorno. |
| 84 | nueva | Sequence | entity | TarjetaCredito | Tarjeta nueva (tarjetaNueva(d)). |
| 85 | candidata | Sequence | control | Candidata | Record EnsambladorPersona.Candidata; cada «create» está en una rama excluyente. |

## Referencias (ref)

- ACC-005 Validar Datos
- ACC-006 Realizar Autenticacion en Dos Pasos
- ACC-005 Validar Datos

## Fragmentos combinados

- **loop** [c : identificacion, nombre, telefono, correo, direccion, ciudad, departamento, codigoPostal, usuario, codigoEmpleado, codigoDistribuidor, numeroTarjeta, titular] — 
- **opt** [modo == Modo.EDICION_CLIENTE] — 
- **opt** [nivel.isEnabled()] — 
- **opt** [mes.getSelectedItem() != null] — 
- **opt** [anio.getSelectedItem() != null] — 
- **opt** [f.tipoIdentificacion != null] — 
- **opt** [f.direccion != null] — 
- **opt** [f.area != null] — 
- **opt** [f.nivelSoporte != null] — 
- **opt** [f.plan != null] — 
- **opt** [f.periodoPago != null] — 
- **opt** [f.franquicia != null] — 
- **alt** [existente == null] | [else] — En ACC-004 siempre existente == null (TipoPerfil.CLIENTE).
- **opt** [!resultado.valido() && resultado.codigo() != ERROR_CONEXION_BD] — DA-ACC-004: «¿Resultado?» = No → mensaje de error → «¿Intentos fallidos < 3?».
- **alt** [r.valido()] | [else] — 
- **break** [r.getCodigo() == CodigoResultadoValidacion.ERROR_CONEXION_BD  FE-4] — 
- **break** [!r.isValido()  FE-1 / FE-2] — DA-ACC-004: ¿Intentos fallidos < 3?
- **opt** [servicio.registroCerrado()  FE-2] — Tres rechazos: se cierra el registro.
- **break** [!VerificacionCorreoDialog.verificar(…)  FE-3] — DA-ACC-004: «¿Correo verificado?» = No.
- **Boundary try**  — CrearPerfilPanel.confirmar(): try { servicio.crearCliente(datos); … } catch (ExcepcionBaseDatos ex) { … } catch (ExcepcionNegocio ex) { … }
- **opt** [f.tipoIdentificacion != null] — 
- **opt** [f.direccion != null] — 
- **opt** [f.area != null] — 
- **opt** [f.nivelSoporte != null] — 
- **opt** [f.plan != null] — 
- **opt** [f.periodoPago != null] — 
- **opt** [f.franquicia != null] — 
- **alt** [existente == null] | [else] — En ACC-004 siempre existente == null (TipoPerfil.CLIENTE).
- **break** [solicitud.tipo() != TipoPerfil.CLIENTE] — 
- **opt** [verificacion != null] — 
- **break** [!correoVerificado(solicitud, verificacion)  FE-3] — 
- **Boundary try**  — CrearPerfilCliente.ejecutar(): try { return guardar(solicitud); } catch (ErrorAccesoDatos | CatalogoIncompleto e) { … }
- **break** [validacion.codigo() == ERROR_CONEXION_BD  FE-4] — 
- **break** [!validacion.valido()  FE-1] — 
- **opt** [solicitud.idExistente() presente] — Solo al modificar un perfil (no en ACC-004).
- **opt** [codigo != null && !codigo.isBlank()] — 
- **alt** [solicitud.tipo() == CLIENTE] | [solicitud.tipo() == EMPLEADO] | [solicitud.tipo() == DISTRIBUIDOR] — 
- **alt** [!errores.isEmpty()] | [else] — Sin tipo de identificación: errores = [MENSAJE_TIPO_IDENTIFICACION].
- **opt** [codigo != null && !codigo.isBlank()] — 
- **opt** [codigo != null && !codigo.isBlank()] — 
- **opt** [plan.isPresent() && periodo.isPresent()] — 
- **opt** [d.incluyeTarjeta] — 
- **opt** [codigo != null && !codigo.isBlank()] — 
- **opt** [franquicia presente] — 
- **opt** [nueva != null] — 
- **alt** [Optional vacío] | [else] — 
- **break** [rol vacío: orElseThrow] — 
- **opt** [catch (ErrorAccesoDatos | CatalogoIncompleto e)  FE-4] — 
- **alt** [r.codigo() == CodigoCrearPerfil.ERROR_CONEXION_BD] | [!r.exitoso()] | [else  FP] — 
- **alt** [catch (ExcepcionBaseDatos ex)  FE-4] | [catch (ExcepcionNegocio ex)] — 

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
| 31 | formulario : FormularioPerfil | d : DatosPerfil | «create» DatosPerfil() | Synchronous · new |  |
| 32 | formulario : FormularioPerfil | tipoId : JComboBox | getSelectedItem() | Synchronous |  |
| 33 | tipoId : JComboBox | formulario : FormularioPerfil | (TipoIdentificacion) | retorno |  |
| 34 | formulario : FormularioPerfil | identificacion : CampoTexto | valor() | Synchronous |  |
| 35 | formulario : FormularioPerfil | nombre : CampoTexto | valor() | Synchronous |  |
| 36 | formulario : FormularioPerfil | correo : CampoTexto | valor() | Synchronous |  |
| 37 | formulario : FormularioPerfil | telefono : CampoTexto | valor() | Synchronous |  |
| 38 | formulario : FormularioPerfil | direccion : CampoTexto | valor() | Synchronous |  |
| 39 | formulario : FormularioPerfil | ciudad : CampoTexto | valor() | Synchronous |  |
| 40 | formulario : FormularioPerfil | departamento : CampoTexto | valor() | Synchronous |  |
| 41 | formulario : FormularioPerfil | pais : CampoTexto | valor() | Synchronous |  |
| 42 | formulario : FormularioPerfil | codigoPostal : CampoTexto | valor() | Synchronous |  |
| 43 | formulario : FormularioPerfil | : Direccion | «create» Direccion(direccion.valor(), ciudad.valor(), departamento.valor(), pais.valor(), codigoPostal.valor()) | Synchronous · new |  |
| 44 | formulario : FormularioPerfil | usuario : CampoTexto | valor() | Synchronous |  |
| 45 | formulario : FormularioPerfil | clave : CampoClave | valor() | Synchronous |  |
| 46 | formulario : FormularioPerfil | confirmacion : CampoClave | valor() | Synchronous |  |
| 47 | formulario : FormularioPerfil | codigoEmpleado : CampoTexto | valor() | Synchronous |  |
| 48 | formulario : FormularioPerfil | area : JComboBox | getSelectedItem() | Synchronous |  |
| 49 | area : JComboBox | formulario : FormularioPerfil | (AreaEmpleado) | retorno |  |
| 50 | formulario : FormularioPerfil | nivel : JComboBox | isEnabled() | Synchronous |  |
| 51 | formulario : FormularioPerfil | nivel : JComboBox | getSelectedItem() | Synchronous | opt [nivel.isEnabled()] |
| 52 | nivel : JComboBox | formulario : FormularioPerfil | (NivelSoporte) | retorno | opt [nivel.isEnabled()] |
| 53 | formulario : FormularioPerfil | codigoDistribuidor : CampoTexto | valor() | Synchronous |  |
| 54 | formulario : FormularioPerfil | plan : JComboBox | getSelectedItem() | Synchronous |  |
| 55 | plan : JComboBox | formulario : FormularioPerfil | (PlanHosting) | retorno |  |
| 56 | formulario : FormularioPerfil | periodo : JComboBox | getSelectedItem() | Synchronous |  |
| 57 | periodo : JComboBox | formulario : FormularioPerfil | (PeriodoPago) | retorno |  |
| 58 | formulario : FormularioPerfil | franquicia : JComboBox | getSelectedItem() | Synchronous |  |
| 59 | franquicia : JComboBox | formulario : FormularioPerfil | (FranquiciaTarjeta) | retorno |  |
| 60 | formulario : FormularioPerfil | numeroTarjeta : CampoTexto | valor() | Synchronous |  |
| 61 | formulario : FormularioPerfil | titular : CampoTexto | valor() | Synchronous |  |
| 62 | formulario : FormularioPerfil | mes : JComboBox | getSelectedItem() | Synchronous |  |
| 63 | formulario : FormularioPerfil | mes : JComboBox | getSelectedItem() | Synchronous | opt [mes.getSelectedItem() != null] |
| 64 | mes : JComboBox | formulario : FormularioPerfil | (Integer) | retorno | opt [mes.getSelectedItem() != null] |
| 65 | formulario : FormularioPerfil | anio : JComboBox | getSelectedItem() | Synchronous |  |
| 66 | formulario : FormularioPerfil | anio : JComboBox | getSelectedItem() | Synchronous | opt [anio.getSelectedItem() != null] |
| 67 | anio : JComboBox | formulario : FormularioPerfil | (Integer) | retorno | opt [anio.getSelectedItem() != null] |
| 68 | formulario : FormularioPerfil | cvv : CampoClave | valor() | Synchronous |  |
| 69 | formulario : FormularioPerfil | registro : CrearPerfilPanel | datos: DatosPerfil | retorno |  |
| 70 | registro : CrearPerfilPanel | servicio : CrearPerfilControlador | validar(datos, Rol.CLIENTE, null) | Synchronous |  |
| 71 | servicio : CrearPerfilControlador | : ValidacionMapper | aSolicitud(datos, rol, excluir) | Synchronous |  |
| 72 | : ValidacionMapper | : ValidacionMapper | aDatos(f) | Synchronous |  |
| 73 | : ValidacionMapper | d : DatosPerfil | «create» DatosPerfil() | Synchronous · new |  |
| 74 | : ValidacionMapper | : TipoIdentificacion | getCodigo() | Synchronous | opt [f.tipoIdentificacion != null] |
| 75 | : ValidacionMapper | : Direccion | getLinea() | Synchronous | opt [f.direccion != null] |
| 76 | : ValidacionMapper | : Direccion | getCiudad() | Synchronous | opt [f.direccion != null] |
| 77 | : ValidacionMapper | : Direccion | getDepartamento() | Synchronous | opt [f.direccion != null] |
| 78 | : ValidacionMapper | : Direccion | getPais() | Synchronous | opt [f.direccion != null] |
| 79 | : ValidacionMapper | : Direccion | getCodigoPostal() | Synchronous | opt [f.direccion != null] |
| 80 | : ValidacionMapper | : AreaEmpleado | getCodigo() | Synchronous | opt [f.area != null] |
| 81 | : ValidacionMapper | : NivelSoporte | getNumero() | Synchronous | opt [f.nivelSoporte != null] |
| 82 | : ValidacionMapper | : PlanHosting | getCodigo() | Synchronous | opt [f.plan != null] |
| 83 | : ValidacionMapper | : PeriodoPago | getCodigo() | Synchronous | opt [f.periodoPago != null] |
| 84 | : ValidacionMapper | : FranquiciaTarjeta | getCodigo() | Synchronous | opt [f.franquicia != null] |
| 85 | : ValidacionMapper | : ValidacionMapper | d: DatosPerfil | retorno |  |
| 86 | : ValidacionMapper | solicitud : SolicitudValidacion | «create» SolicitudValidacion.alCrear(tipo, d) | Synchronous · new | alt [existente == null] |
| 87 | : ValidacionMapper | solicitud : SolicitudValidacion | «create» SolicitudValidacion.alModificar(tipo, d, existente.getId()) | Synchronous · new | alt [else] |
| 88 | : ValidacionMapper | servicio : CrearPerfilControlador | solicitud: SolicitudValidacion | retorno |  |
| 89 | servicio : CrearPerfilControlador | validarRegistroCliente : ServicioCrearPerfil | validarRegistro(registro, ValidacionMapper.aSolicitud(datos, rol, excluir)) | Synchronous |  |
| 90 | validarRegistroCliente : ServicioCrearPerfil | gate «validarDatos» de ref ACC-005 Validar Datos | validarDatos(solicitud) | Synchronous |  |
| 91 | gate «r: ResultadoValidacion» de ref ACC-005 Validar Datos | validarRegistroCliente : ServicioCrearPerfil | resultado: ResultadoValidacion | retorno |  |
| 92 | validarRegistroCliente : ServicioCrearPerfil | r : ResultadoValidacion | valido() | Synchronous |  |
| 93 | validarRegistroCliente : ServicioCrearPerfil | r : ResultadoValidacion | codigo() | Synchronous |  |
| 94 | validarRegistroCliente : ServicioCrearPerfil | registro : RegistroEnCurso | registrarRechazo() | Synchronous | opt [!resultado.valido() && resultado.codigo() != ERROR_CONEXION_BD] |
| 95 | validarRegistroCliente : ServicioCrearPerfil | servicio : CrearPerfilControlador | resultado: ResultadoValidacion | retorno |  |
| 96 | servicio : CrearPerfilControlador | : ValidacionMapper | aPantalla(r) | Synchronous |  |
| 97 | : ValidacionMapper | r : ResultadoValidacion | valido() | Synchronous |  |
| 98 | : ValidacionMapper | r : ResultadoValidacion | «create» ResultadoValidacion.valido() | Synchronous · new | alt [r.valido()] |
| 99 | : ValidacionMapper | r : ResultadoValidacion | codigo() | Synchronous | alt [else] |
| 100 | : ValidacionMapper | r : ResultadoValidacion | mensaje() | Synchronous | alt [else] |
| 101 | : ValidacionMapper | r : ResultadoValidacion | «create» ResultadoValidacion(CodigoResultadoValidacion.valueOf(r.codigo().name()), r.mensaje()) | Synchronous · new | alt [else] |
| 102 | : ValidacionMapper | servicio : CrearPerfilControlador | ResultadoValidacion | retorno |  |
| 103 | servicio : CrearPerfilControlador | registro : CrearPerfilPanel | r: ResultadoValidacion | retorno |  |
| 104 | registro : CrearPerfilPanel | r : ResultadoValidacion | getCodigo() | Synchronous |  |
| 105 | registro : CrearPerfilPanel | r : ResultadoValidacion | getMensaje() | Synchronous | break [r.getCodigo() == CodigoResultadoValidacion.ERROR_CONEXION_BD FE-4] |
| 106 | registro : CrearPerfilPanel | : Mensajes | errorBaseDatos(this, r.getMensaje()) | Synchronous | break [r.getCodigo() == CodigoResultadoValidacion.ERROR_CONEXION_BD FE-4] |
| 107 | registro : CrearPerfilPanel | r : ResultadoValidacion | isValido() | Synchronous |  |
| 108 | registro : CrearPerfilPanel | r : ResultadoValidacion | getCodigo() | Synchronous | break [!r.isValido() FE-1 / FE-2] |
| 109 | registro : CrearPerfilPanel | r : ResultadoValidacion | getMensaje() | Synchronous | break [!r.isValido() FE-1 / FE-2] |
| 110 | registro : CrearPerfilPanel | : Mensajes | error(this, "Error en los datos · " + r.getCodigo().getEtiqueta(), r.getMensaje()) | Synchronous | break [!r.isValido() FE-1 / FE-2] |
| 111 | registro : CrearPerfilPanel | servicio : CrearPerfilControlador | registroCerrado() | Synchronous | break [!r.isValido() FE-1 / FE-2] |
| 112 | servicio : CrearPerfilControlador | registro : RegistroEnCurso | cerrado() | Synchronous | break [!r.isValido() FE-1 / FE-2] |
| 113 | servicio : CrearPerfilControlador | registro : CrearPerfilPanel | boolean | retorno | break [!r.isValido() FE-1 / FE-2] |
| 114 | registro : CrearPerfilPanel | panelAcceso : PanelAcceso | mostrar(PanelAcceso.INICIO) | Synchronous | break [!r.isValido() FE-1 / FE-2] › opt [servicio.registroCerrado() FE-2] |
| 115 | registro : CrearPerfilPanel | panelAcceso : PanelAcceso | servicios() | Synchronous |  |
| 116 | panelAcceso : PanelAcceso | ventana : VentanaPrincipal | servicios() | Synchronous |  |
| 117 | ventana : VentanaPrincipal | panelAcceso : PanelAcceso | servicios: ServiciosPresentacion | retorno |  |
| 118 | panelAcceso : PanelAcceso | registro : CrearPerfilPanel | servicios: ServiciosPresentacion | retorno |  |
| 119 | registro : CrearPerfilPanel | servicios : ServiciosConCasosDeUso | verificacionCorreo(datos.correo) | Synchronous |  |
| 120 | servicios : ServiciosConCasosDeUso | servicio : VerificacionCorreoControlador | «create» VerificacionCorreoControlador(enviarCodigo, verificarCodigo, bandeja, destino) | Synchronous · new |  |
| 121 | servicio : VerificacionCorreoControlador | verificacion : VerificacionEnCurso | «create» VerificacionEnCurso.para(correo) | Synchronous · new |  |
| 122 | verificacion : VerificacionEnCurso | cuenta : Usuario | «create» Usuario(null, "") | Synchronous · new |  |
| 123 | servicios : ServiciosConCasosDeUso | servicio : VerificacionCorreoControlador | verificacion() | Synchronous |  |
| 124 | servicios : ServiciosConCasosDeUso | verificaciones : VerificacionesRecientes | registrar(controlador.verificacion()) | Synchronous |  |
| 125 | verificaciones : VerificacionesRecientes | verificacion : VerificacionEnCurso | correo() | Synchronous |  |
| 126 | servicios : ServiciosConCasosDeUso | registro : CrearPerfilPanel | PuertoVerificacionCorreo | retorno |  |
| 127 | registro : CrearPerfilPanel | gate «verificar» de ref ACC-006 Realizar Autenticacion en Dos Pasos | verificar(this, datos.correo, acceso.servicios().verificacionCorreo(datos.correo)) | Synchronous |  |
| 128 | gate «d.verificado: boolean» de ref ACC-006 Realizar Autenticacion en Dos Pasos | registro : CrearPerfilPanel | verificado: boolean | retorno |  |
| 129 | registro : CrearPerfilPanel | : Mensajes | advertencia(this, "Correo no verificado", "No se creó el perfil porque el correo electrónico no fue verificado.") | Synchronous | break [!VerificacionCorreoDialog.verificar(…) FE-3] |
| 130 | registro : CrearPerfilPanel | panelAcceso : PanelAcceso | mostrar(PanelAcceso.INICIO) | Synchronous | break [!VerificacionCorreoDialog.verificar(…) FE-3] |
| 131 | registro : CrearPerfilPanel | servicio : CrearPerfilControlador | crearCliente(datos) | Synchronous | Boundary try |
| 132 | servicio : CrearPerfilControlador | : ValidacionMapper | aSolicitud(datos, Rol.CLIENTE, null) | Synchronous | Boundary try |
| 133 | : ValidacionMapper | : ValidacionMapper | aDatos(f) | Synchronous | Boundary try |
| 134 | : ValidacionMapper | d : DatosPerfil | «create» DatosPerfil() | Synchronous · new | Boundary try |
| 135 | : ValidacionMapper | : TipoIdentificacion | getCodigo() | Synchronous | Boundary try › opt [f.tipoIdentificacion != null] |
| 136 | : ValidacionMapper | : Direccion | getLinea() | Synchronous | Boundary try › opt [f.direccion != null] |
| 137 | : ValidacionMapper | : Direccion | getCiudad() | Synchronous | Boundary try › opt [f.direccion != null] |
| 138 | : ValidacionMapper | : Direccion | getDepartamento() | Synchronous | Boundary try › opt [f.direccion != null] |
| 139 | : ValidacionMapper | : Direccion | getPais() | Synchronous | Boundary try › opt [f.direccion != null] |
| 140 | : ValidacionMapper | : Direccion | getCodigoPostal() | Synchronous | Boundary try › opt [f.direccion != null] |
| 141 | : ValidacionMapper | : AreaEmpleado | getCodigo() | Synchronous | Boundary try › opt [f.area != null] |
| 142 | : ValidacionMapper | : NivelSoporte | getNumero() | Synchronous | Boundary try › opt [f.nivelSoporte != null] |
| 143 | : ValidacionMapper | : PlanHosting | getCodigo() | Synchronous | Boundary try › opt [f.plan != null] |
| 144 | : ValidacionMapper | : PeriodoPago | getCodigo() | Synchronous | Boundary try › opt [f.periodoPago != null] |
| 145 | : ValidacionMapper | : FranquiciaTarjeta | getCodigo() | Synchronous | Boundary try › opt [f.franquicia != null] |
| 146 | : ValidacionMapper | : ValidacionMapper | d: DatosPerfil | retorno | Boundary try |
| 147 | : ValidacionMapper | solicitud : SolicitudValidacion | «create» SolicitudValidacion.alCrear(tipo, d) | Synchronous · new | Boundary try › alt [existente == null] |
| 148 | : ValidacionMapper | solicitud : SolicitudValidacion | «create» SolicitudValidacion.alModificar(tipo, d, existente.getId()) | Synchronous · new | Boundary try › alt [else] |
| 149 | : ValidacionMapper | servicio : CrearPerfilControlador | solicitud: SolicitudValidacion | retorno | Boundary try |
| 150 | servicio : CrearPerfilControlador | verificaciones : VerificacionesRecientes | ultimaPara(datos.correo) | Synchronous | Boundary try |
| 151 | verificaciones : VerificacionesRecientes | servicio : CrearPerfilControlador | Optional<VerificacionEnCurso> | retorno | Boundary try |
| 152 | servicio : CrearPerfilControlador | crearPerfil : ServicioCrearPerfil | crearPerfilCliente(solicitud, verificaciones.ultimaPara(datos.correo).orElse(null)) | Synchronous | Boundary try |
| 153 | crearPerfil : ServicioCrearPerfil | solicitud : SolicitudValidacion | tipo() | Synchronous | Boundary try |
| 154 | crearPerfil : ServicioCrearPerfil | servicio : CrearPerfilControlador | throw IllegalArgumentException | retorno | Boundary try › break [solicitud.tipo() != TipoPerfil.CLIENTE] |
| 155 | crearPerfil : ServicioCrearPerfil | crearPerfil : ServicioCrearPerfil | correoVerificado(solicitud, verificacion) | Synchronous | Boundary try |
| 156 | crearPerfil : ServicioCrearPerfil | verificacion : VerificacionEnCurso | correoVerificado() | Synchronous | Boundary try › opt [verificacion != null] |
| 157 | verificacion : VerificacionEnCurso | cuenta : Usuario | estadoCuenta() | Synchronous | Boundary try › opt [verificacion != null] |
| 158 | crearPerfil : ServicioCrearPerfil | verificacion : VerificacionEnCurso | correo() | Synchronous | Boundary try › opt [verificacion != null] |
| 159 | crearPerfil : ServicioCrearPerfil | solicitud : SolicitudValidacion | datos() | Synchronous | Boundary try › opt [verificacion != null] |
| 160 | crearPerfil : ServicioCrearPerfil | r : ResultadoCrearPerfil | «create» ResultadoCrearPerfil(CodigoCrearPerfil.CORREO_NO_VERIFICADO, MENSAJE_NO_VERIFICADO) | Synchronous · new | Boundary try › break [!correoVerificado(solicitud, verificacion) FE-3] |
| 161 | crearPerfil : ServicioCrearPerfil | crearPerfil : ServicioCrearPerfil | guardar(solicitud) | Synchronous | Boundary try › Boundary try |
| 162 | crearPerfil : ServicioCrearPerfil | gate «validarDatos» de ref ACC-005 Validar Datos | validarDatos(solicitud) | Synchronous | Boundary try › Boundary try |
| 163 | gate «r: ResultadoValidacion» de ref ACC-005 Validar Datos | crearPerfil : ServicioCrearPerfil | validacion: ResultadoValidacion | retorno | Boundary try › Boundary try |
| 164 | crearPerfil : ServicioCrearPerfil | r : ResultadoValidacion | codigo() | Synchronous | Boundary try › Boundary try |
| 165 | crearPerfil : ServicioCrearPerfil | r : ResultadoValidacion | mensaje() | Synchronous | Boundary try › Boundary try › break [validacion.codigo() == ERROR_CONEXION_BD FE-4] |
| 166 | crearPerfil : ServicioCrearPerfil | r : ResultadoCrearPerfil | «create» ResultadoCrearPerfil(CodigoCrearPerfil.ERROR_CONEXION_BD, validacion.mensaje()) | Synchronous · new | Boundary try › Boundary try › break [validacion.codigo() == ERROR_CONEXION_BD FE-4] |
| 167 | crearPerfil : ServicioCrearPerfil | r : ResultadoValidacion | valido() | Synchronous | Boundary try › Boundary try |
| 168 | crearPerfil : ServicioCrearPerfil | r : ResultadoValidacion | mensaje() | Synchronous | Boundary try › Boundary try › break [!validacion.valido() FE-1] |
| 169 | crearPerfil : ServicioCrearPerfil | r : ResultadoCrearPerfil | «create» ResultadoCrearPerfil(CodigoCrearPerfil.DATOS_NO_VALIDOS, validacion.mensaje()) | Synchronous · new | Boundary try › Boundary try › break [!validacion.valido() FE-1] |
| 170 | crearPerfil : ServicioCrearPerfil | ensamblador : EnsambladorPersona | ensamblar(solicitud) | Synchronous | Boundary try › Boundary try |
| 171 | ensamblador : EnsambladorPersona | solicitud : SolicitudValidacion | datos() | Synchronous | Boundary try › Boundary try |
| 172 | solicitud : SolicitudValidacion | ensamblador : EnsambladorPersona | d: DatosPerfil | retorno | Boundary try › Boundary try |
| 173 | ensamblador : EnsambladorPersona | solicitud : SolicitudValidacion | idExistente() | Synchronous | Boundary try › Boundary try |
| 174 | ensamblador : EnsambladorPersona | personas : PersonasConEspejoGui | buscarPorId(id) | Synchronous | Boundary try › Boundary try › opt [solicitud.idExistente() presente] |
| 175 | personas : PersonasConEspejoGui | ensamblador : EnsambladorPersona | existente: Persona | retorno | Boundary try › Boundary try › opt [solicitud.idExistente() presente] |
| 176 | ensamblador : EnsambladorPersona | ensamblador : EnsambladorPersona | buscar(d.codigoTipoIdentificacion, catalogos.tiposIdentificacion()::buscarPorCodigo) | Synchronous | Boundary try › Boundary try |
| 177 | ensamblador : EnsambladorPersona | catalogos : CatalogosPerfil | tiposIdentificacion() | Synchronous | Boundary try › Boundary try |
| 178 | ensamblador : EnsambladorPersona | : IRepositorioTiposIdentificacion | buscarPorCodigo(codigo) | Synchronous | Boundary try › Boundary try › opt [codigo != null && !codigo.isBlank()] |
| 179 | : IRepositorioTiposIdentificacion | ensamblador : EnsambladorPersona | tipo: Optional<TipoIdentificacion> | retorno | Boundary try › Boundary try › opt [codigo != null && !codigo.isBlank()] |
| 180 | ensamblador : EnsambladorPersona | cuenta : Usuario | «create» Usuario(null, Objects.requireNonNullElse(d.nombreUsuario, "")) | Synchronous · new | Boundary try › Boundary try |
| 181 | ensamblador : EnsambladorPersona | direccion : Direccion | «create» Direccion(d.direccionLinea, d.direccionCiudad, d.direccionDepartamento, d.direccionPais, d.direccionCodigoPostal) | Synchronous · new | Boundary try › Boundary try |
| 182 | ensamblador : EnsambladorPersona | solicitud : SolicitudValidacion | tipo() | Synchronous | Boundary try › Boundary try |
| 183 | ensamblador : EnsambladorPersona | ensamblador : EnsambladorPersona | cliente(d, id, tipo, direccion, cuenta, existente, errores) | Synchronous | Boundary try › Boundary try › alt [solicitud.tipo() == CLIENTE] |
| 184 | ensamblador : EnsambladorPersona | candidata : Candidata | «create» Candidata(null, existente, null, errores) | Synchronous · new | Boundary try › Boundary try › alt [solicitud.tipo() == CLIENTE] › alt [!errores.isEmpty()] |
| 185 | ensamblador : EnsambladorPersona | cliente : Cliente | «create» Cliente(id, tipo.get(), d.identificacion, d.nombreCompleto, d.correo, d.telefono, direccion, cuenta) | Synchronous · new | Boundary try › Boundary try › alt [solicitud.tipo() == CLIENTE] › alt [else] |
| 186 | ensamblador : EnsambladorPersona | ensamblador : EnsambladorPersona | buscar(d.codigoPlan, catalogos.planes()::buscarPorCodigo) | Synchronous | Boundary try › Boundary try › alt [solicitud.tipo() == CLIENTE] › alt [else] |
| 187 | ensamblador : EnsambladorPersona | catalogos : CatalogosPerfil | planes() | Synchronous | Boundary try › Boundary try › alt [solicitud.tipo() == CLIENTE] › alt [else] |
| 188 | ensamblador : EnsambladorPersona | : IRepositorioPlanesHosting | buscarPorCodigo(codigo) | Synchronous | Boundary try › Boundary try › alt [solicitud.tipo() == CLIENTE] › alt [else] › opt [codigo != null && !codigo.isBlank()] |
| 189 | : IRepositorioPlanesHosting | ensamblador : EnsambladorPersona | plan: Optional<PlanHosting> | retorno | Boundary try › Boundary try › alt [solicitud.tipo() == CLIENTE] › alt [else] › opt [codigo != null && !codigo.isBlank()] |
| 190 | ensamblador : EnsambladorPersona | ensamblador : EnsambladorPersona | buscar(d.codigoPeriodoPago, catalogos.periodos()::buscarPorCodigo) | Synchronous | Boundary try › Boundary try › alt [solicitud.tipo() == CLIENTE] › alt [else] |
| 191 | ensamblador : EnsambladorPersona | catalogos : CatalogosPerfil | periodos() | Synchronous | Boundary try › Boundary try › alt [solicitud.tipo() == CLIENTE] › alt [else] |
| 192 | ensamblador : EnsambladorPersona | : IRepositorioPeriodosPago | buscarPorCodigo(codigo) | Synchronous | Boundary try › Boundary try › alt [solicitud.tipo() == CLIENTE] › alt [else] › opt [codigo != null && !codigo.isBlank()] |
| 193 | : IRepositorioPeriodosPago | ensamblador : EnsambladorPersona | periodo: Optional<PeriodoPago> | retorno | Boundary try › Boundary try › alt [solicitud.tipo() == CLIENTE] › alt [else] › opt [codigo != null && !codigo.isBlank()] |
| 194 | ensamblador : EnsambladorPersona | : SitioWeb | «create» SitioWeb(null, "", plan.get(), periodo.get(), true) | Synchronous · new | Boundary try › Boundary try › alt [solicitud.tipo() == CLIENTE] › alt [else] › opt [plan.isPresent() && periodo.isPresent()] |
| 195 | ensamblador : EnsambladorPersona | cliente : Cliente | agregarSitio(new SitioWeb(…)) | Synchronous | Boundary try › Boundary try › alt [solicitud.tipo() == CLIENTE] › alt [else] › opt [plan.isPresent() && periodo.isPresent()] |
| 196 | ensamblador : EnsambladorPersona | ensamblador : EnsambladorPersona | tarjetaNueva(d) | Synchronous | Boundary try › Boundary try › alt [solicitud.tipo() == CLIENTE] › alt [else] |
| 197 | ensamblador : EnsambladorPersona | ensamblador : EnsambladorPersona | buscar(d.codigoFranquicia, catalogos.franquicias()::buscarPorCodigo) | Synchronous | Boundary try › Boundary try › alt [solicitud.tipo() == CLIENTE] › alt [else] › opt [d.incluyeTarjeta] |
| 198 | ensamblador : EnsambladorPersona | catalogos : CatalogosPerfil | franquicias() | Synchronous | Boundary try › Boundary try › alt [solicitud.tipo() == CLIENTE] › alt [else] › opt [d.incluyeTarjeta] |
| 199 | ensamblador : EnsambladorPersona | : IRepositorioFranquicias | buscarPorCodigo(codigo) | Synchronous | Boundary try › Boundary try › alt [solicitud.tipo() == CLIENTE] › alt [else] › opt [d.incluyeTarjeta] › opt [codigo != null && !codigo.isBlank()] |
| 200 | : IRepositorioFranquicias | ensamblador : EnsambladorPersona | franquicia: Optional<FranquiciaTarjeta> | retorno | Boundary try › Boundary try › alt [solicitud.tipo() == CLIENTE] › alt [else] › opt [d.incluyeTarjeta] › opt [codigo != null && !codigo.isBlank()] |
| 201 | ensamblador : EnsambladorPersona | nueva : TarjetaCredito | «create» TarjetaCredito(null, d.numeroTarjeta, d.nombreTitular, d.mesVencimiento, d.anioVencimiento, f) | Synchronous · new | Boundary try › Boundary try › alt [solicitud.tipo() == CLIENTE] › alt [else] › opt [d.incluyeTarjeta] › opt [franquicia presente] |
| 202 | ensamblador : EnsambladorPersona | ensamblador : EnsambladorPersona | conservarTarjetas(existente, cliente, nueva) | Synchronous | Boundary try › Boundary try › alt [solicitud.tipo() == CLIENTE] › alt [else] |
| 203 | ensamblador : EnsambladorPersona | cliente : Cliente | agregarTarjeta(nueva) | Synchronous | Boundary try › Boundary try › alt [solicitud.tipo() == CLIENTE] › alt [else] › opt [nueva != null] |
| 204 | ensamblador : EnsambladorPersona | candidata : Candidata | «create» Candidata(cliente, existente, nueva, errores) | Synchronous · new | Boundary try › Boundary try › alt [solicitud.tipo() == CLIENTE] › alt [else] |
| 205 | ensamblador : EnsambladorPersona | ensamblador : EnsambladorPersona | empleado(d, id, tipo, direccion, cuenta, existente, errores) | Synchronous | Boundary try › Boundary try › alt [solicitud.tipo() == EMPLEADO] |
| 206 | ensamblador : EnsambladorPersona | ensamblador : EnsambladorPersona | distribuidor(d, id, tipo, direccion, cuenta, existente, errores) | Synchronous | Boundary try › Boundary try › alt [solicitud.tipo() == DISTRIBUIDOR] |
| 207 | ensamblador : EnsambladorPersona | crearPerfil : ServicioCrearPerfil | candidata: Candidata | retorno | Boundary try › Boundary try |
| 208 | crearPerfil : ServicioCrearPerfil | candidata : Candidata | persona() | Synchronous | Boundary try › Boundary try |
| 209 | candidata : Candidata | crearPerfil : ServicioCrearPerfil | cliente: Persona | retorno | Boundary try › Boundary try |
| 210 | crearPerfil : ServicioCrearPerfil | : LectorParametros | texto(parametros, ParametroSistema.ROL_CLIENTE) | Synchronous | Boundary try › Boundary try |
| 211 | : LectorParametros | parametros : RepositorioParametrosJpa | buscarPorCodigo(codigo) | Synchronous | Boundary try › Boundary try |
| 212 | parametros : RepositorioParametrosJpa | : LectorParametros | Optional<ParametroSistema> | retorno | Boundary try › Boundary try |
| 213 | : LectorParametros | e : CatalogoIncompleto | «create» CatalogoIncompleto("Falta el parámetro " + codigo + ".") | Synchronous · new | Boundary try › Boundary try › alt [Optional vacío] |
| 214 | : LectorParametros | crearPerfil : ServicioCrearPerfil | throw CatalogoIncompleto | retorno | Boundary try › Boundary try › alt [Optional vacío] |
| 215 | : LectorParametros | : ParametroSistema | valor() | Synchronous | Boundary try › Boundary try › alt [else] |
| 216 | : ParametroSistema | : LectorParametros | String | retorno | Boundary try › Boundary try › alt [else] |
| 217 | : LectorParametros | crearPerfil : ServicioCrearPerfil | rolCliente: String | retorno | Boundary try › Boundary try |
| 218 | crearPerfil : ServicioCrearPerfil | : RepositorioRolesJpa | buscarPorCodigo(LectorParametros.texto(parametros, ParametroSistema.ROL_CLIENTE)) | Synchronous | Boundary try › Boundary try |
| 219 | : RepositorioRolesJpa | crearPerfil : ServicioCrearPerfil | Optional<Rol> | retorno | Boundary try › Boundary try |
| 220 | crearPerfil : ServicioCrearPerfil | e : CatalogoIncompleto | «create» CatalogoIncompleto("No existe el rol de cliente.") | Synchronous · new | Boundary try › Boundary try › break [rol vacío: orElseThrow] |
| 221 | crearPerfil : ServicioCrearPerfil | crearPerfil : ServicioCrearPerfil | throw CatalogoIncompleto | retorno | Boundary try › Boundary try › break [rol vacío: orElseThrow] |
| 222 | crearPerfil : ServicioCrearPerfil | cliente : Cliente | cuenta() | Synchronous | Boundary try › Boundary try |
| 223 | cliente : Cliente | crearPerfil : ServicioCrearPerfil | cuenta: Usuario | retorno | Boundary try › Boundary try |
| 224 | crearPerfil : ServicioCrearPerfil | solicitud : SolicitudValidacion | datos() | Synchronous | Boundary try › Boundary try |
| 225 | crearPerfil : ServicioCrearPerfil | : GeneradorSalAleatoria | generar() | Synchronous | Boundary try › Boundary try |
| 226 | : GeneradorSalAleatoria | crearPerfil : ServicioCrearPerfil | sal: String | retorno | Boundary try › Boundary try |
| 227 | crearPerfil : ServicioCrearPerfil | cuenta : Usuario | cambiarCredencial(solicitud.datos().credencial, generadorSal.generar()) | Synchronous | Boundary try › Boundary try |
| 228 | crearPerfil : ServicioCrearPerfil | cuenta : Usuario | asignarRol(rolCliente) | Synchronous | Boundary try › Boundary try |
| 229 | crearPerfil : ServicioCrearPerfil | cuenta : Usuario | activar() | Synchronous | Boundary try › Boundary try |
| 230 | crearPerfil : ServicioCrearPerfil | personas : PersonasConEspejoGui | guardar(cliente) | Synchronous | Boundary try › Boundary try |
| 231 | crearPerfil : ServicioCrearPerfil | cuenta : Usuario | nombreUsuario() | Synchronous | Boundary try › Boundary try |
| 232 | crearPerfil : ServicioCrearPerfil | r : ResultadoCrearPerfil | «create» ResultadoCrearPerfil(CodigoCrearPerfil.PERFIL_CREADO, MENSAJE_CREADO.formatted(cuenta.nombreUsuario())) | Synchronous · new | Boundary try › Boundary try |
| 233 | crearPerfil : ServicioCrearPerfil | e : CatalogoIncompleto | getMessage() | Synchronous | Boundary try › opt [catch (ErrorAccesoDatos \| CatalogoIncompleto e) FE-4] |
| 234 | crearPerfil : ServicioCrearPerfil | r : ResultadoCrearPerfil | «create» ResultadoCrearPerfil(CodigoCrearPerfil.ERROR_CONEXION_BD, e.getMessage()) | Synchronous · new | Boundary try › opt [catch (ErrorAccesoDatos \| CatalogoIncompleto e) FE-4] |
| 235 | crearPerfil : ServicioCrearPerfil | servicio : CrearPerfilControlador | r: ResultadoCrearPerfil | retorno | Boundary try |
| 236 | servicio : CrearPerfilControlador | r : ResultadoCrearPerfil | codigo() | Synchronous | Boundary try |
| 237 | servicio : CrearPerfilControlador | r : ResultadoCrearPerfil | mensaje() | Synchronous | Boundary try › alt [r.codigo() == CodigoCrearPerfil.ERROR_CONEXION_BD] |
| 238 | servicio : CrearPerfilControlador | ex : ExcepcionBaseDatos | «create» ExcepcionBaseDatos(r.mensaje()) | Synchronous · new | Boundary try › alt [r.codigo() == CodigoCrearPerfil.ERROR_CONEXION_BD] |
| 239 | servicio : CrearPerfilControlador | registro : CrearPerfilPanel | throw ExcepcionBaseDatos | retorno | Boundary try › alt [r.codigo() == CodigoCrearPerfil.ERROR_CONEXION_BD] |
| 240 | servicio : CrearPerfilControlador | r : ResultadoCrearPerfil | exitoso() | Synchronous | Boundary try › alt [!r.exitoso()] |
| 241 | servicio : CrearPerfilControlador | r : ResultadoCrearPerfil | mensaje() | Synchronous | Boundary try › alt [!r.exitoso()] |
| 242 | servicio : CrearPerfilControlador | ex : ExcepcionNegocio | «create» ExcepcionNegocio(r.mensaje()) | Synchronous · new | Boundary try › alt [!r.exitoso()] |
| 243 | servicio : CrearPerfilControlador | registro : CrearPerfilPanel | throw ExcepcionNegocio | retorno | Boundary try › alt [!r.exitoso()] |
| 244 | servicio : CrearPerfilControlador | almacen : AlmacenDatos | buscarUsuario(nombre) | Synchronous | Boundary try › alt [else FP] |
| 245 | almacen : AlmacenDatos | servicio : CrearPerfilControlador | Optional<Usuario> | retorno | Boundary try › alt [else FP] |
| 246 | servicio : CrearPerfilControlador | : Usuario | getPersona() | Synchronous | Boundary try › alt [else FP] |
| 247 | servicio : CrearPerfilControlador | registro : CrearPerfilPanel | Cliente | retorno | Boundary try › alt [else FP] |
| 248 | registro : CrearPerfilPanel | : Mensajes | exito(this, "Registro exitoso", "Su perfil fue creado. Ya puede iniciar sesión con el usuario \"" + datos.nombreUsuario + "\".") | Synchronous | Boundary try |
| 249 | registro : CrearPerfilPanel | panelAcceso : PanelAcceso | mostrar(PanelAcceso.INICIO) | Synchronous | Boundary try |
| 250 | registro : CrearPerfilPanel | ex : ExcepcionBaseDatos | getMessage() | Synchronous | alt [catch (ExcepcionBaseDatos ex) FE-4] |
| 251 | registro : CrearPerfilPanel | : Mensajes | errorBaseDatos(this, ex.getMessage()) | Synchronous | alt [catch (ExcepcionBaseDatos ex) FE-4] |
| 252 | registro : CrearPerfilPanel | ex : ExcepcionNegocio | getMessage() | Synchronous | alt [catch (ExcepcionNegocio ex)] |
| 253 | registro : CrearPerfilPanel | : Mensajes | error(this, "No se creó el perfil", ex.getMessage()) | Synchronous | alt [catch (ExcepcionNegocio ex)] |

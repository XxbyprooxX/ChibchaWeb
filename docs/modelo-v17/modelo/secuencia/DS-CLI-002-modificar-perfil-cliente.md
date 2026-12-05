<!-- Generado por scripts/ea_export.py desde Nuevo_Modelado_and-CL_05_12_2026_v17.qea. NO EDITAR A MANO: se regenera desde el modelo. -->


# DS-CLI-002 Modificar Perfil Cliente

- **ID estable:** `DS-CLI-002` · **ea_guid:** `{3E0F0154-B33E-4776-B23E-9856C2C69589}`
- **Caso de uso:** CU-CLI-002 Modificar Perfil Cliente

DS-CLI-002: de la tarjeta «Modificar Perfil» hasta los cambios guardados. Fuente: ModificarPerfilClientePanel, ModificarPerfilClienteControlador, ValidarDatosControlador, ModificarPerfilCliente, AplicadorDatosPerfil; ACC-005 por ref.

## Lifelines

| # | Lifeline | Tipo | Estereotipo | Clasificador | Nota |
|---|---|---|---|---|---|
| 1 | Usuario | Actor |  | Usuario | Persona que abre la aplicación. |
| 2 |  | Sequence | boundary | Tile | Tarjeta «Modificar Perfil» de MenuOpciones.agregar (new Tile(…), sin variable). |
| 3 | nav | Sequence | boundary | Navegador | Campo nav de PanelAplicacion. |
| 4 |  | Sequence | boundary | ModificarPerfilClientePanel | new ModificarPerfilClientePanel(nav) (sin variable). Su constructor se dibuja aquí porque DS-CLI-002 usa sus widgets. |
| 5 | formulario | Sequence | boundary | FormularioPerfil | Campo formulario de ModificarPerfilClientePanel. |
| 6 | tipoId | Sequence | boundary | JComboBox | Campo tipoId de FormularioPerfil (Componentes.combo). |
| 7 | identificacion | Sequence | boundary | CampoTexto | Campo identificacion de FormularioPerfil. |
| 8 | nombre | Sequence | boundary | CampoTexto | Campo nombre de FormularioPerfil. |
| 9 | correo | Sequence | boundary | CampoTexto | Campo correo de FormularioPerfil. |
| 10 | telefono | Sequence | boundary | CampoTexto | Campo telefono de FormularioPerfil. |
| 11 | direccion | Sequence | boundary | CampoTexto | Campo direccion de FormularioPerfil. |
| 12 | ciudad | Sequence | boundary | CampoTexto | Campo ciudad de FormularioPerfil. |
| 13 | departamento | Sequence | boundary | CampoTexto | Campo departamento de FormularioPerfil. |
| 14 | pais | Sequence | boundary | CampoTexto | Campo pais de FormularioPerfil. |
| 15 | codigoPostal | Sequence | boundary | CampoTexto | Campo codigoPostal de FormularioPerfil. |
| 16 | usuario | Sequence | boundary | CampoTexto | Campo usuario de FormularioPerfil. |
| 17 | clave | Sequence | boundary | CampoClave | Campo clave de FormularioPerfil. |
| 18 | confirmacion | Sequence | boundary | CampoClave | Campo confirmacion de FormularioPerfil. |
| 19 | codigoEmpleado | Sequence | boundary | CampoTexto | Campo codigoEmpleado de FormularioPerfil. |
| 20 | area | Sequence | boundary | JComboBox | Campo area de FormularioPerfil (Componentes.combo). |
| 21 | nivel | Sequence | boundary | JComboBox | Campo nivel de FormularioPerfil (Componentes.combo). |
| 22 | codigoDistribuidor | Sequence | boundary | CampoTexto | Campo codigoDistribuidor de FormularioPerfil. |
| 23 | plan | Sequence | boundary | JComboBox | Campo plan de FormularioPerfil (Componentes.combo). |
| 24 | periodo | Sequence | boundary | JComboBox | Campo periodo de FormularioPerfil (Componentes.combo). |
| 25 | actualizarTarjeta | Sequence | boundary | JCheckBox | Campo actualizarTarjeta de FormularioPerfil. |
| 26 | franquicia | Sequence | boundary | JComboBox | Campo franquicia de FormularioPerfil (Componentes.combo). |
| 27 | numeroTarjeta | Sequence | boundary | CampoTexto | Campo numeroTarjeta de FormularioPerfil. |
| 28 | titular | Sequence | boundary | CampoTexto | Campo titular de FormularioPerfil. |
| 29 | mes | Sequence | boundary | JComboBox | Campo mes de FormularioPerfil (Componentes.combo). |
| 30 | anio | Sequence | boundary | JComboBox | Campo anio de FormularioPerfil (Componentes.combo). |
| 31 | cvv | Sequence | boundary | CampoClave | Campo cvv de FormularioPerfil. |
| 32 |  | Sequence | boundary | Sesion | controlador.simulado.servicio.Sesion: sesión de la GUI (métodos estáticos). |
| 33 | c | Sequence | boundary | Cliente | Sesion.persona(): el Cliente de la GUI de la sesión (p en cargar, cliente en guardar). |
| 34 |  | Sequence | boundary | Boton | new Boton("Guardar", …) del constructor (sin variable). |
| 35 |  | Sequence | boundary | ModificarPerfilClienteControlador | Lo ejemplifica la lambda validarEnPantalla -> new ModificarPerfilClienteControlador(modificarPerfil, validarEnPantalla, new ServicioPerfiles()) cuando el constr |
| 36 |  | Sequence | boundary | ValidarDatosControlador | new ValidarDatosControlador(validarEnLaGui), argumento validarDatos de ServiciosConCasosDeUso. |
| 37 |  | Sequence | boundary | ValidacionMapper | Clase con métodos estáticos (controlador.mappers). |
| 38 | validarEnLaGui | Sequence | control | ServicioValidarDatos | ValidarDatos validarEnLaGui = new ValidarDatos(gui.catalogos(), gui.personas(), gui.usuarios(), verificarTarjeta): ACC-005 desde las pantallas aún simuladas y d |
| 39 | resultado | Sequence | control | ResultadoValidacion | Record de la Capa de Servicios que devuelve validarEnLaGui.ejecutar (DS-ACC-005). |
| 40 | r | Sequence | boundary | ResultadoValidacion | ResultadoValidacion de la GUI que arma ValidacionMapper.aPantalla; cada «create» está en una rama excluyente. |
| 41 |  | Sequence | boundary | Mensajes | Clase con métodos estáticos (diálogos). |
| 42 | modificarPerfil | Sequence | control | ServicioModificarPerfilCliente | ModificarPerfilCliente modificarPerfil = new ModificarPerfilCliente(usuariosJpa, personasJpa, catalogos, validarRegistro, new GeneradorSalAleatoria()): CLI-002. |
| 43 | usuariosJpa | Sequence |  | RepositorioUsuariosJpa | IRepositorioUsuarios usuariosJpa = new RepositorioUsuariosJpa(fabrica). |
| 44 | personasJpa | Sequence |  | RepositorioPersonasJpa | IRepositorioPersonas personasJpa = new RepositorioPersonasJpa(fabrica). |
| 45 | cliente | Sequence | entity | Cliente | Lo devuelve personas.buscarPorCuenta(cuenta) (Optional<Persona> filtrado a Cliente; cliente = encontrado.get()); no tiene «create» en este diagrama porque lo ej |
| 46 | cuenta | Sequence | entity | Usuario | Lo devuelve usuarios.buscarPorNombreUsuario(nombreUsuario); es también cliente.cuenta(); no tiene «create» en este diagrama porque lo ejemplifica el Repository. |
| 47 | solicitud | Sequence | control | SolicitudValidacion | SolicitudValidacion.alModificar(TipoPerfil.CLIENTE, datos, cliente.id().orElse(null)). |
| 48 | validarRegistro | Sequence | control | ServicioValidarDatos | ValidarDatos validarRegistro = new ValidarDatos(catalogos, personas, usuarios, verificarTarjeta): ACC-005 incluido por ACC-004 (valida contra PostgreSQL). |
| 49 | validacion | Sequence | control | ResultadoValidacion | Record que devuelve validarDatos.ejecutar (DS-ACC-005). |
| 50 |  | Sequence | control | AplicadorDatosPerfil | Clase con métodos estáticos (paquete de los casos de uso). |
| 51 | catalogos | Sequence | control | CatalogosPerfil | CatalogosPerfil catalogos (record con los Repository de los catálogos). |
| 52 |  | Sequence |  | IRepositorioTiposIdentificacion | Objeto lambda que devuelve catalogosJpa.tiposIdentificacion() (RepositoriosCatalogoJpa); no tiene clase propia, por eso no tiene «create»: llega como valor de r |
| 53 | e | Sequence | entity | CatalogoIncompleto | Se lanza en una sola de sus ramas (cada «create» está en una rama excluyente); ModificarPerfilCliente.ejecutar la atrapa como e. |
| 54 |  | Sequence | entity | Direccion | new Direccion(d.direccionLinea, …) de AplicadorDatosPerfil. |
| 55 |  | Sequence |  | GeneradorSalAleatoria | new GeneradorSalAleatoria(), argumento de ModificarPerfilCliente (campo generadorSal). |
| 56 |  | Sequence |  | IRepositorioPlanesHosting | Objeto lambda que devuelve catalogosJpa.planes() (RepositoriosCatalogoJpa); no tiene clase propia, por eso no tiene «create»: llega como valor de retorno. |
| 57 |  | Sequence |  | IRepositorioPeriodosPago | Objeto lambda que devuelve catalogosJpa.periodos() (RepositoriosCatalogoJpa); no tiene clase propia, por eso no tiene «create»: llega como valor de retorno. |
| 58 | s | Sequence | entity | SitioWeb | Sitio del cliente (cliente.sitiosWeb()); lo ejemplifica el Repository. |
| 59 |  | Sequence |  | IRepositorioFranquicias | Objeto lambda que devuelve catalogosJpa.franquicias() (RepositoriosCatalogoJpa); no tiene clase propia, por eso no tiene «create»: llega como valor de retorno. |
| 60 |  | Sequence | entity | TarjetaCredito | new TarjetaCredito(null, d.numeroTarjeta, …) de aplicarModoDePago. |
| 61 | t | Sequence | entity | TarjetaCredito | Tarjeta ya registrada del cliente (Pagador.tarjetas); la ejemplifica el Repository. |
| 62 | r | Sequence | control | ResultadoModificacionPerfil | Record que devuelve ModificarPerfilCliente.ejecutar(); cada «create» está en una rama excluyente. |
| 63 |  | Sequence | boundary | ServicioPerfiles | new ServicioPerfiles() de la lambda validarEnPantalla -> new ModificarPerfilClienteControlador(…) (campo espejoGui). |
| 64 | ex | Sequence | boundary | ExcepcionBaseDatos | La lanza ModificarPerfilClienteControlador; guardar() la atrapa como ex. |
| 65 | ex | Sequence | boundary | ExcepcionNegocio | La lanza ModificarPerfilClienteControlador; guardar() la atrapa como ex. |
| 66 |  | Sequence | boundary | GestionClientePanel | new GestionClientePanel(nav) (sin variable). Su constructor se dibuja aquí porque DS-CLI-002 usa sus widgets. |
| 67 |  | Sequence | boundary | BarraLateral | new BarraLateral(nav, this::cerrarSesion) (sin variable). |
| 68 |  | Sequence | boundary | BarraSuperior | new BarraSuperior(nav) (sin variable). Solo tiene JLabel e Insignia: sus etiquetas no se dibujan. |
| 69 | e | Sequence | boundary | ElementoMenu | Una opción por módulo permitido (variable local del loop). |
| 70 | dir | Sequence | boundary | Direccion | p.getDireccion(): Direccion de la GUI. |
| 71 | t | Sequence | boundary | TarjetaCredito | c.getTarjetaPredeterminada(): tarjeta de la GUI. |
| 72 | d | Sequence | boundary | DatosPerfil | DatosPerfil de la GUI (controlador.simulado.modelo), variable local. |
| 73 |  | Sequence | boundary | Direccion | new Direccion(…) de la GUI, asignada a d.direccion. |
| 74 |  | Sequence | boundary | TipoIdentificacion | f.tipoIdentificacion (ítem del combo tipoId). |
| 75 |  | Sequence | boundary | AreaEmpleado | f.area (ítem del combo area). |
| 76 |  | Sequence | boundary | NivelSoporte | f.nivelSoporte (ítem del combo nivel). |
| 77 |  | Sequence | boundary | PlanHosting | f.plan (ítem del combo plan). |
| 78 |  | Sequence | boundary | PeriodoPago | f.periodoPago (ítem del combo periodo). |
| 79 |  | Sequence | boundary | FranquiciaTarjeta | f.franquicia (ítem del combo franquicia). |
| 80 | d | Sequence | control | DatosPerfil | DatosPerfil de la Capa de Servicios que arma ValidacionMapper.aDatos. |
| 81 | solicitud | Sequence | control | SolicitudValidacion | Record que arma ValidacionMapper.aSolicitud; cada «create» está en una rama excluyente. |
| 82 | d | Sequence | control | DatosPerfil | DatosPerfil de la Capa de Servicios que arma ValidacionMapper.aDatos. |

## Referencias (ref)

- ACC-005 Validar Datos
- ACC-005 Validar Datos

## Fragmentos combinados

- **loop** [c : identificacion, nombre, telefono, correo, direccion, ciudad, departamento, codigoPostal, usuario, codigoEmpleado, codigoDistribuidor, numeroTarjeta, titular] — 
- **opt** [modo == Modo.EDICION_CLIENTE] — 
- **loop** [c : new JComponent[]{franquicia, numeroTarjeta, titular, mes, anio, cvv}] — 
- **opt** [p instanceof Cliente c] — 
- **opt** [t != null] — 
- **loop** [o : oyentes] — Oyentes registrados con nav.alCambiar: el de BarraLateral y el de BarraSuperior.
- **loop** [(m, e) : elementos] — 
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
- **alt** [existente == null] | [else] — En CLI-002 existente = el cliente de la sesión: rama alModificar.
- **alt** [r.valido()] | [else] — 
- **break** [r.getCodigo() == CodigoResultadoValidacion.ERROR_CONEXION_BD  FE-2] — 
- **break** [!r.isValido()  FE-1] — DA-CLI-002: ¿Datos Válidos? = No → mensaje de error en los datos.
- **Boundary try**  — ModificarPerfilClientePanel.guardar(): try { servicio.actualizarCliente(cliente, datos); Mensajes.exito(…); volver(); } catch (ExcepcionBaseDatos ex) { … } catch (ExcepcionNegocio ex) { … }
- **opt** [f.tipoIdentificacion != null] — 
- **opt** [f.direccion != null] — 
- **opt** [f.area != null] — 
- **opt** [f.nivelSoporte != null] — 
- **opt** [f.plan != null] — 
- **opt** [f.periodoPago != null] — 
- **opt** [f.franquicia != null] — 
- **Boundary try**  — ModificarPerfilCliente.ejecutar(): try { return modificar(…); } catch (ErrorAccesoDatos | CatalogoIncompleto e) { … }. ErrorAccesoDatos la puede lanzar cualquier Repository cuando falla la base de datos.
- **opt** [cuenta presente] — .flatMap(personas::buscarPorCuenta).filter(Cliente.class::isInstance)
- **break** [encontrado.isEmpty()  FE-3] — La sesión no es de un cliente.
- **break** [validacion.codigo() == CodigoResultadoValidacion.ERROR_CONEXION_BD  FE-2] — 
- **break** [!validacion.valido()  FE-1] — DA-CLI-002: ¿Datos Válidos? = No.
- **break** [Optional vacío: orElseThrow] — 
- **opt** [d.nombreUsuario no vacío && distinto de cuenta.nombreUsuario()  FA-1] — 
- **alt** [d.incluyeCredencial && credencial no vacía  FA-1] | [else] — Contraseña nueva con sal nueva (RNF-07).
- **opt** [codigo != null && !codigo.isBlank()] — 
- **opt** [codigo != null && !codigo.isBlank()] — 
- **opt** [plan.isPresent() && periodo.isPresent()] — 
- **loop** [s : cliente.sitiosWeb()] — 
- **opt** [d.incluyeTarjeta  FA-2] — Tarjeta nueva, ya verificada por ACC-005.
- **opt** [codigo != null && !codigo.isBlank()] — 
- **break** [Optional vacío: orElseThrow] — 
- **loop** [t : tarjetas] — tarjetas.removeIf(t -> t.tieneMismoNumeroQue(nueva)) y tarjetas.forEach(TarjetaCredito::desmarcarPredeterminada).
- **opt** [catch (ErrorAccesoDatos | CatalogoIncompleto e)  FE-2] — 
- **alt** [r.codigo() == CAMBIOS_GUARDADOS] | [r.codigo() == ERROR_CONEXION_BD  FE-2] | [else  FE-1 / FE-3] — switch (r.codigo()).
- **Boundary try**  — reflejarEnLaGui: try { … espejoGui.actualizarCliente(c, d); } catch (ExcepcionBaseDatos | RuntimeException e) { LOG.warning(…); } finally { d.incluyeCredencial = incluyeCredencial; }. Ya guardado en PostgreSQL: un fallo aquí no se informa como «no se guardó».
- **opt** [d.incluyeTarjeta] — 
- **opt** [catch (ExcepcionBaseDatos | RuntimeException e)] — 
- **opt** [rutaPadre != null] — 
- **loop** [o : oyentes] — Oyentes registrados con nav.alCambiar: el de BarraLateral y el de BarraSuperior.
- **loop** [(m, e) : elementos] — 
- **alt** [catch (ExcepcionBaseDatos ex)  FE-2] | [catch (ExcepcionNegocio ex)  FE-1 / FE-3] — 

## Mensajes

| # | Desde | Hacia | Mensaje | Tipo | Fragmento(s) |
|---|---|---|---|---|---|
| 1 | Usuario | : Tile | clic en «Modificar Perfil»() | Synchronous |  |
| 2 | : Tile | nav : Navegador | ir(Rutas.CLI_MODIFICAR) | Synchronous |  |
| 3 | nav : Navegador | : ModificarPerfilClientePanel | alMostrar() | Synchronous |  |
| 4 | : ModificarPerfilClientePanel | : Sesion | persona() | Synchronous |  |
| 5 | : Sesion | : ModificarPerfilClientePanel | p: Persona | retorno |  |
| 6 | : ModificarPerfilClientePanel | formulario : FormularioPerfil | cargar(Sesion.persona()) | Synchronous |  |
| 7 | formulario : FormularioPerfil | formulario : FormularioPerfil | limpiar() | Synchronous |  |
| 8 | formulario : FormularioPerfil | identificacion : CampoTexto | setText("") | Synchronous | loop [c : identificacion, nombre, telefono, correo, direccion, ciudad, departamento, codigoPostal, usuario, codigoEmpleado, codigoDistribuidor, numeroTarjeta, titular] |
| 9 | formulario : FormularioPerfil | nombre : CampoTexto | setText("") | Synchronous | loop [c : identificacion, nombre, telefono, correo, direccion, ciudad, departamento, codigoPostal, usuario, codigoEmpleado, codigoDistribuidor, numeroTarjeta, titular] |
| 10 | formulario : FormularioPerfil | telefono : CampoTexto | setText("") | Synchronous | loop [c : identificacion, nombre, telefono, correo, direccion, ciudad, departamento, codigoPostal, usuario, codigoEmpleado, codigoDistribuidor, numeroTarjeta, titular] |
| 11 | formulario : FormularioPerfil | correo : CampoTexto | setText("") | Synchronous | loop [c : identificacion, nombre, telefono, correo, direccion, ciudad, departamento, codigoPostal, usuario, codigoEmpleado, codigoDistribuidor, numeroTarjeta, titular] |
| 12 | formulario : FormularioPerfil | direccion : CampoTexto | setText("") | Synchronous | loop [c : identificacion, nombre, telefono, correo, direccion, ciudad, departamento, codigoPostal, usuario, codigoEmpleado, codigoDistribuidor, numeroTarjeta, titular] |
| 13 | formulario : FormularioPerfil | ciudad : CampoTexto | setText("") | Synchronous | loop [c : identificacion, nombre, telefono, correo, direccion, ciudad, departamento, codigoPostal, usuario, codigoEmpleado, codigoDistribuidor, numeroTarjeta, titular] |
| 14 | formulario : FormularioPerfil | departamento : CampoTexto | setText("") | Synchronous | loop [c : identificacion, nombre, telefono, correo, direccion, ciudad, departamento, codigoPostal, usuario, codigoEmpleado, codigoDistribuidor, numeroTarjeta, titular] |
| 15 | formulario : FormularioPerfil | codigoPostal : CampoTexto | setText("") | Synchronous | loop [c : identificacion, nombre, telefono, correo, direccion, ciudad, departamento, codigoPostal, usuario, codigoEmpleado, codigoDistribuidor, numeroTarjeta, titular] |
| 16 | formulario : FormularioPerfil | usuario : CampoTexto | setText("") | Synchronous | loop [c : identificacion, nombre, telefono, correo, direccion, ciudad, departamento, codigoPostal, usuario, codigoEmpleado, codigoDistribuidor, numeroTarjeta, titular] |
| 17 | formulario : FormularioPerfil | codigoEmpleado : CampoTexto | setText("") | Synchronous | loop [c : identificacion, nombre, telefono, correo, direccion, ciudad, departamento, codigoPostal, usuario, codigoEmpleado, codigoDistribuidor, numeroTarjeta, titular] |
| 18 | formulario : FormularioPerfil | codigoDistribuidor : CampoTexto | setText("") | Synchronous | loop [c : identificacion, nombre, telefono, correo, direccion, ciudad, departamento, codigoPostal, usuario, codigoEmpleado, codigoDistribuidor, numeroTarjeta, titular] |
| 19 | formulario : FormularioPerfil | numeroTarjeta : CampoTexto | setText("") | Synchronous | loop [c : identificacion, nombre, telefono, correo, direccion, ciudad, departamento, codigoPostal, usuario, codigoEmpleado, codigoDistribuidor, numeroTarjeta, titular] |
| 20 | formulario : FormularioPerfil | titular : CampoTexto | setText("") | Synchronous | loop [c : identificacion, nombre, telefono, correo, direccion, ciudad, departamento, codigoPostal, usuario, codigoEmpleado, codigoDistribuidor, numeroTarjeta, titular] |
| 21 | formulario : FormularioPerfil | pais : CampoTexto | setText("Colombia") | Synchronous |  |
| 22 | formulario : FormularioPerfil | clave : CampoClave | setText("") | Synchronous |  |
| 23 | formulario : FormularioPerfil | confirmacion : CampoClave | setText("") | Synchronous |  |
| 24 | formulario : FormularioPerfil | cvv : CampoClave | setText("") | Synchronous |  |
| 25 | formulario : FormularioPerfil | actualizarTarjeta : JCheckBox | setSelected(false) | Synchronous |  |
| 26 | formulario : FormularioPerfil | formulario : FormularioPerfil | habilitarTarjeta(false) | Synchronous | opt [modo == Modo.EDICION_CLIENTE] |
| 27 | formulario : FormularioPerfil | franquicia : JComboBox | setEnabled(activo) | Synchronous | opt [modo == Modo.EDICION_CLIENTE] › loop [c : new JComponent[]{franquicia, numeroTarjeta, titular, mes, anio, cvv}] |
| 28 | formulario : FormularioPerfil | numeroTarjeta : CampoTexto | setEnabled(activo) | Synchronous | opt [modo == Modo.EDICION_CLIENTE] › loop [c : new JComponent[]{franquicia, numeroTarjeta, titular, mes, anio, cvv}] |
| 29 | formulario : FormularioPerfil | titular : CampoTexto | setEnabled(activo) | Synchronous | opt [modo == Modo.EDICION_CLIENTE] › loop [c : new JComponent[]{franquicia, numeroTarjeta, titular, mes, anio, cvv}] |
| 30 | formulario : FormularioPerfil | mes : JComboBox | setEnabled(activo) | Synchronous | opt [modo == Modo.EDICION_CLIENTE] › loop [c : new JComponent[]{franquicia, numeroTarjeta, titular, mes, anio, cvv}] |
| 31 | formulario : FormularioPerfil | anio : JComboBox | setEnabled(activo) | Synchronous | opt [modo == Modo.EDICION_CLIENTE] › loop [c : new JComponent[]{franquicia, numeroTarjeta, titular, mes, anio, cvv}] |
| 32 | formulario : FormularioPerfil | cvv : CampoClave | setEnabled(activo) | Synchronous | opt [modo == Modo.EDICION_CLIENTE] › loop [c : new JComponent[]{franquicia, numeroTarjeta, titular, mes, anio, cvv}] |
| 33 | formulario : FormularioPerfil | c : Cliente | getTipoIdentificacion() | Synchronous |  |
| 34 | c : Cliente | formulario : FormularioPerfil | TipoIdentificacion | retorno |  |
| 35 | formulario : FormularioPerfil | tipoId : JComboBox | setSelectedItem(p.getTipoIdentificacion()) | Synchronous |  |
| 36 | formulario : FormularioPerfil | c : Cliente | getIdentificacion() | Synchronous |  |
| 37 | c : Cliente | formulario : FormularioPerfil | String | retorno |  |
| 38 | formulario : FormularioPerfil | identificacion : CampoTexto | setText(p.getIdentificacion()) | Synchronous |  |
| 39 | formulario : FormularioPerfil | c : Cliente | getNombreCompleto() | Synchronous |  |
| 40 | c : Cliente | formulario : FormularioPerfil | String | retorno |  |
| 41 | formulario : FormularioPerfil | nombre : CampoTexto | setText(p.getNombreCompleto()) | Synchronous |  |
| 42 | formulario : FormularioPerfil | c : Cliente | getCorreo() | Synchronous |  |
| 43 | c : Cliente | formulario : FormularioPerfil | String | retorno |  |
| 44 | formulario : FormularioPerfil | correo : CampoTexto | setText(p.getCorreo()) | Synchronous |  |
| 45 | formulario : FormularioPerfil | c : Cliente | getTelefono() | Synchronous |  |
| 46 | c : Cliente | formulario : FormularioPerfil | String | retorno |  |
| 47 | formulario : FormularioPerfil | telefono : CampoTexto | setText(p.getTelefono()) | Synchronous |  |
| 48 | formulario : FormularioPerfil | c : Cliente | getNombreUsuario() | Synchronous |  |
| 49 | c : Cliente | formulario : FormularioPerfil | String | retorno |  |
| 50 | formulario : FormularioPerfil | usuario : CampoTexto | setText(p.getNombreUsuario()) | Synchronous |  |
| 51 | formulario : FormularioPerfil | c : Cliente | getDireccion() | Synchronous |  |
| 52 | c : Cliente | formulario : FormularioPerfil | dir: Direccion | retorno |  |
| 53 | formulario : FormularioPerfil | dir : Direccion | getLinea() | Synchronous |  |
| 54 | dir : Direccion | formulario : FormularioPerfil | String | retorno |  |
| 55 | formulario : FormularioPerfil | direccion : CampoTexto | setText(dir.getLinea()) | Synchronous |  |
| 56 | formulario : FormularioPerfil | dir : Direccion | getCiudad() | Synchronous |  |
| 57 | dir : Direccion | formulario : FormularioPerfil | String | retorno |  |
| 58 | formulario : FormularioPerfil | ciudad : CampoTexto | setText(dir.getCiudad()) | Synchronous |  |
| 59 | formulario : FormularioPerfil | dir : Direccion | getDepartamento() | Synchronous |  |
| 60 | dir : Direccion | formulario : FormularioPerfil | String | retorno |  |
| 61 | formulario : FormularioPerfil | departamento : CampoTexto | setText(dir.getDepartamento()) | Synchronous |  |
| 62 | formulario : FormularioPerfil | dir : Direccion | getPais() | Synchronous |  |
| 63 | dir : Direccion | formulario : FormularioPerfil | String | retorno |  |
| 64 | formulario : FormularioPerfil | pais : CampoTexto | setText(dir.getPais()) | Synchronous |  |
| 65 | formulario : FormularioPerfil | dir : Direccion | getCodigoPostal() | Synchronous |  |
| 66 | dir : Direccion | formulario : FormularioPerfil | String | retorno |  |
| 67 | formulario : FormularioPerfil | codigoPostal : CampoTexto | setText(dir.getCodigoPostal()) | Synchronous |  |
| 68 | formulario : FormularioPerfil | c : Cliente | getPlan() | Synchronous | opt [p instanceof Cliente c] |
| 69 | c : Cliente | formulario : FormularioPerfil | PlanHosting | retorno | opt [p instanceof Cliente c] |
| 70 | formulario : FormularioPerfil | plan : JComboBox | setSelectedItem(c.getPlan()) | Synchronous | opt [p instanceof Cliente c] |
| 71 | formulario : FormularioPerfil | c : Cliente | getPeriodoPago() | Synchronous | opt [p instanceof Cliente c] |
| 72 | c : Cliente | formulario : FormularioPerfil | PeriodoPago | retorno | opt [p instanceof Cliente c] |
| 73 | formulario : FormularioPerfil | periodo : JComboBox | setSelectedItem(c.getPeriodoPago()) | Synchronous | opt [p instanceof Cliente c] |
| 74 | formulario : FormularioPerfil | c : Cliente | getTarjetaPredeterminada() | Synchronous | opt [p instanceof Cliente c] |
| 75 | c : Cliente | formulario : FormularioPerfil | t: TarjetaCredito | retorno | opt [p instanceof Cliente c] |
| 76 | formulario : FormularioPerfil | t : TarjetaCredito | getFranquicia() | Synchronous | opt [p instanceof Cliente c] › opt [t != null] |
| 77 | formulario : FormularioPerfil | franquicia : JComboBox | setSelectedItem(t.getFranquicia()) | Synchronous | opt [p instanceof Cliente c] › opt [t != null] |
| 78 | formulario : FormularioPerfil | t : TarjetaCredito | getNumeroEnmascarado() | Synchronous | opt [p instanceof Cliente c] › opt [t != null] |
| 79 | formulario : FormularioPerfil | numeroTarjeta : CampoTexto | setGuia("Actual: " + t.getNumeroEnmascarado()) | Synchronous | opt [p instanceof Cliente c] › opt [t != null] |
| 80 | formulario : FormularioPerfil | t : TarjetaCredito | getNombreTitular() | Synchronous | opt [p instanceof Cliente c] › opt [t != null] |
| 81 | formulario : FormularioPerfil | titular : CampoTexto | setText(t.getNombreTitular()) | Synchronous | opt [p instanceof Cliente c] › opt [t != null] |
| 82 | formulario : FormularioPerfil | t : TarjetaCredito | getMesVencimiento() | Synchronous | opt [p instanceof Cliente c] › opt [t != null] |
| 83 | formulario : FormularioPerfil | mes : JComboBox | setSelectedItem(t.getMesVencimiento()) | Synchronous | opt [p instanceof Cliente c] › opt [t != null] |
| 84 | formulario : FormularioPerfil | t : TarjetaCredito | getAnioVencimiento() | Synchronous | opt [p instanceof Cliente c] › opt [t != null] |
| 85 | formulario : FormularioPerfil | anio : JComboBox | setSelectedItem(t.getAnioVencimiento()) | Synchronous | opt [p instanceof Cliente c] › opt [t != null] |
| 86 | formulario : FormularioPerfil | formulario : FormularioPerfil | actualizarCosto() | Synchronous | opt [p instanceof Cliente c] |
| 87 | formulario : FormularioPerfil | plan : JComboBox | getSelectedItem() | Synchronous | opt [p instanceof Cliente c] |
| 88 | formulario : FormularioPerfil | periodo : JComboBox | getSelectedItem() | Synchronous | opt [p instanceof Cliente c] |
| 89 | nav : Navegador | nav : Navegador | tarjetas.show(contenedor, ruta) | Synchronous |  |
| 90 | nav : Navegador | : BarraLateral | marcar(Rutas.moduloDe(v.getRuta())) | Synchronous | loop [o : oyentes] |
| 91 | : BarraLateral | e : ElementoMenu | setActivo(m == activo) | Synchronous | loop [o : oyentes] › loop [(m, e) : elementos] |
| 92 | nav : Navegador | : BarraSuperior | migas.setText(…) | Synchronous | loop [o : oyentes] |
| 93 | Usuario | formulario : FormularioPerfil | edita datos personales y modo de pago() | Synchronous |  |
| 94 | Usuario | : Boton | clic en «Guardar»() | Synchronous |  |
| 95 | : Boton | : ModificarPerfilClientePanel | guardar() | Synchronous |  |
| 96 | : ModificarPerfilClientePanel | : Sesion | persona() | Synchronous |  |
| 97 | : Sesion | : ModificarPerfilClientePanel | cliente: Cliente | retorno |  |
| 98 | : ModificarPerfilClientePanel | formulario : FormularioPerfil | obtenerDatos() | Synchronous |  |
| 99 | formulario : FormularioPerfil | d : DatosPerfil | «create» DatosPerfil() | Synchronous · new |  |
| 100 | formulario : FormularioPerfil | tipoId : JComboBox | getSelectedItem() | Synchronous |  |
| 101 | tipoId : JComboBox | formulario : FormularioPerfil | (TipoIdentificacion) | retorno |  |
| 102 | formulario : FormularioPerfil | identificacion : CampoTexto | valor() | Synchronous |  |
| 103 | formulario : FormularioPerfil | nombre : CampoTexto | valor() | Synchronous |  |
| 104 | formulario : FormularioPerfil | correo : CampoTexto | valor() | Synchronous |  |
| 105 | formulario : FormularioPerfil | telefono : CampoTexto | valor() | Synchronous |  |
| 106 | formulario : FormularioPerfil | direccion : CampoTexto | valor() | Synchronous |  |
| 107 | formulario : FormularioPerfil | ciudad : CampoTexto | valor() | Synchronous |  |
| 108 | formulario : FormularioPerfil | departamento : CampoTexto | valor() | Synchronous |  |
| 109 | formulario : FormularioPerfil | pais : CampoTexto | valor() | Synchronous |  |
| 110 | formulario : FormularioPerfil | codigoPostal : CampoTexto | valor() | Synchronous |  |
| 111 | formulario : FormularioPerfil | : Direccion | «create» Direccion(direccion.valor(), ciudad.valor(), departamento.valor(), pais.valor(), codigoPostal.valor()) | Synchronous · new |  |
| 112 | formulario : FormularioPerfil | usuario : CampoTexto | valor() | Synchronous |  |
| 113 | formulario : FormularioPerfil | clave : CampoClave | valor() | Synchronous |  |
| 114 | formulario : FormularioPerfil | confirmacion : CampoClave | valor() | Synchronous |  |
| 115 | formulario : FormularioPerfil | codigoEmpleado : CampoTexto | valor() | Synchronous |  |
| 116 | formulario : FormularioPerfil | area : JComboBox | getSelectedItem() | Synchronous |  |
| 117 | area : JComboBox | formulario : FormularioPerfil | (AreaEmpleado) | retorno |  |
| 118 | formulario : FormularioPerfil | nivel : JComboBox | isEnabled() | Synchronous |  |
| 119 | formulario : FormularioPerfil | nivel : JComboBox | getSelectedItem() | Synchronous | opt [nivel.isEnabled()] |
| 120 | nivel : JComboBox | formulario : FormularioPerfil | (NivelSoporte) | retorno | opt [nivel.isEnabled()] |
| 121 | formulario : FormularioPerfil | codigoDistribuidor : CampoTexto | valor() | Synchronous |  |
| 122 | formulario : FormularioPerfil | plan : JComboBox | getSelectedItem() | Synchronous |  |
| 123 | plan : JComboBox | formulario : FormularioPerfil | (PlanHosting) | retorno |  |
| 124 | formulario : FormularioPerfil | periodo : JComboBox | getSelectedItem() | Synchronous |  |
| 125 | periodo : JComboBox | formulario : FormularioPerfil | (PeriodoPago) | retorno |  |
| 126 | formulario : FormularioPerfil | actualizarTarjeta : JCheckBox | isSelected() | Synchronous |  |
| 127 | actualizarTarjeta : JCheckBox | formulario : FormularioPerfil | boolean | retorno |  |
| 128 | formulario : FormularioPerfil | franquicia : JComboBox | getSelectedItem() | Synchronous |  |
| 129 | franquicia : JComboBox | formulario : FormularioPerfil | (FranquiciaTarjeta) | retorno |  |
| 130 | formulario : FormularioPerfil | numeroTarjeta : CampoTexto | valor() | Synchronous |  |
| 131 | formulario : FormularioPerfil | titular : CampoTexto | valor() | Synchronous |  |
| 132 | formulario : FormularioPerfil | mes : JComboBox | getSelectedItem() | Synchronous |  |
| 133 | formulario : FormularioPerfil | mes : JComboBox | getSelectedItem() | Synchronous | opt [mes.getSelectedItem() != null] |
| 134 | mes : JComboBox | formulario : FormularioPerfil | (Integer) | retorno | opt [mes.getSelectedItem() != null] |
| 135 | formulario : FormularioPerfil | anio : JComboBox | getSelectedItem() | Synchronous |  |
| 136 | formulario : FormularioPerfil | anio : JComboBox | getSelectedItem() | Synchronous | opt [anio.getSelectedItem() != null] |
| 137 | anio : JComboBox | formulario : FormularioPerfil | (Integer) | retorno | opt [anio.getSelectedItem() != null] |
| 138 | formulario : FormularioPerfil | cvv : CampoClave | valor() | Synchronous |  |
| 139 | formulario : FormularioPerfil | : ModificarPerfilClientePanel | datos: DatosPerfil | retorno |  |
| 140 | : ModificarPerfilClientePanel | : ModificarPerfilClienteControlador | validar(datos, Rol.CLIENTE, cliente) | Synchronous |  |
| 141 | : ModificarPerfilClienteControlador | : ValidarDatosControlador | validar(datos, rol, excluir) | Synchronous |  |
| 142 | : ValidarDatosControlador | : ValidacionMapper | aSolicitud(datos, rol, excluir) | Synchronous |  |
| 143 | : ValidacionMapper | : ValidacionMapper | aDatos(f) | Synchronous |  |
| 144 | : ValidacionMapper | d : DatosPerfil | «create» DatosPerfil() | Synchronous · new |  |
| 145 | : ValidacionMapper | : TipoIdentificacion | getCodigo() | Synchronous | opt [f.tipoIdentificacion != null] |
| 146 | : ValidacionMapper | : Direccion | getLinea() | Synchronous | opt [f.direccion != null] |
| 147 | : ValidacionMapper | : Direccion | getCiudad() | Synchronous | opt [f.direccion != null] |
| 148 | : ValidacionMapper | : Direccion | getDepartamento() | Synchronous | opt [f.direccion != null] |
| 149 | : ValidacionMapper | : Direccion | getPais() | Synchronous | opt [f.direccion != null] |
| 150 | : ValidacionMapper | : Direccion | getCodigoPostal() | Synchronous | opt [f.direccion != null] |
| 151 | : ValidacionMapper | : AreaEmpleado | getCodigo() | Synchronous | opt [f.area != null] |
| 152 | : ValidacionMapper | : NivelSoporte | getNumero() | Synchronous | opt [f.nivelSoporte != null] |
| 153 | : ValidacionMapper | : PlanHosting | getCodigo() | Synchronous | opt [f.plan != null] |
| 154 | : ValidacionMapper | : PeriodoPago | getCodigo() | Synchronous | opt [f.periodoPago != null] |
| 155 | : ValidacionMapper | : FranquiciaTarjeta | getCodigo() | Synchronous | opt [f.franquicia != null] |
| 156 | : ValidacionMapper | : ValidacionMapper | d: DatosPerfil | retorno |  |
| 157 | : ValidacionMapper | solicitud : SolicitudValidacion | «create» SolicitudValidacion.alCrear(tipo, d) | Synchronous · new | alt [existente == null] |
| 158 | : ValidacionMapper | solicitud : SolicitudValidacion | «create» SolicitudValidacion.alModificar(tipo, d, existente.getId()) | Synchronous · new | alt [else] |
| 159 | : ValidacionMapper | : ValidarDatosControlador | solicitud: SolicitudValidacion | retorno |  |
| 160 | : ValidarDatosControlador | gate «validarDatos» de ref ACC-005 Validar Datos | validarDatos(ValidacionMapper.aSolicitud(datos, rol, excluir)) | Synchronous |  |
| 161 | gate «r: ResultadoValidacion» de ref ACC-005 Validar Datos | : ValidarDatosControlador | resultado: ResultadoValidacion | retorno |  |
| 162 | : ValidarDatosControlador | : ValidacionMapper | aPantalla(resultado) | Synchronous |  |
| 163 | : ValidacionMapper | resultado : ResultadoValidacion | valido() | Synchronous |  |
| 164 | : ValidacionMapper | r : ResultadoValidacion | «create» ResultadoValidacion.valido() | Synchronous · new | alt [r.valido()] |
| 165 | : ValidacionMapper | resultado : ResultadoValidacion | codigo() | Synchronous | alt [else] |
| 166 | : ValidacionMapper | resultado : ResultadoValidacion | mensaje() | Synchronous | alt [else] |
| 167 | : ValidacionMapper | r : ResultadoValidacion | «create» ResultadoValidacion(CodigoResultadoValidacion.valueOf(r.codigo().name()), r.mensaje()) | Synchronous · new | alt [else] |
| 168 | : ValidacionMapper | : ValidarDatosControlador | ResultadoValidacion | retorno |  |
| 169 | : ValidarDatosControlador | : ModificarPerfilClienteControlador | ResultadoValidacion | retorno |  |
| 170 | : ModificarPerfilClienteControlador | : ModificarPerfilClientePanel | r: ResultadoValidacion | retorno |  |
| 171 | : ModificarPerfilClientePanel | r : ResultadoValidacion | getCodigo() | Synchronous |  |
| 172 | : ModificarPerfilClientePanel | r : ResultadoValidacion | getMensaje() | Synchronous | break [r.getCodigo() == CodigoResultadoValidacion.ERROR_CONEXION_BD FE-2] |
| 173 | : ModificarPerfilClientePanel | : Mensajes | errorBaseDatos(this, r.getMensaje()) | Synchronous | break [r.getCodigo() == CodigoResultadoValidacion.ERROR_CONEXION_BD FE-2] |
| 174 | : ModificarPerfilClientePanel | r : ResultadoValidacion | isValido() | Synchronous |  |
| 175 | : ModificarPerfilClientePanel | r : ResultadoValidacion | getCodigo() | Synchronous | break [!r.isValido() FE-1] |
| 176 | : ModificarPerfilClientePanel | r : ResultadoValidacion | getMensaje() | Synchronous | break [!r.isValido() FE-1] |
| 177 | : ModificarPerfilClientePanel | : Mensajes | error(this, "Error en los datos · " + r.getCodigo().getEtiqueta(), r.getMensaje()) | Synchronous | break [!r.isValido() FE-1] |
| 178 | : ModificarPerfilClientePanel | : ModificarPerfilClienteControlador | actualizarCliente(cliente, datos) | Synchronous | Boundary try |
| 179 | : ModificarPerfilClienteControlador | c : Cliente | getNombreUsuario() | Synchronous | Boundary try |
| 180 | c : Cliente | : ModificarPerfilClienteControlador | String | retorno | Boundary try |
| 181 | : ModificarPerfilClienteControlador | : ValidacionMapper | aDatos(f) | Synchronous | Boundary try |
| 182 | : ValidacionMapper | d : DatosPerfil | «create» DatosPerfil() | Synchronous · new | Boundary try |
| 183 | : ValidacionMapper | : TipoIdentificacion | getCodigo() | Synchronous | Boundary try › opt [f.tipoIdentificacion != null] |
| 184 | : ValidacionMapper | : Direccion | getLinea() | Synchronous | Boundary try › opt [f.direccion != null] |
| 185 | : ValidacionMapper | : Direccion | getCiudad() | Synchronous | Boundary try › opt [f.direccion != null] |
| 186 | : ValidacionMapper | : Direccion | getDepartamento() | Synchronous | Boundary try › opt [f.direccion != null] |
| 187 | : ValidacionMapper | : Direccion | getPais() | Synchronous | Boundary try › opt [f.direccion != null] |
| 188 | : ValidacionMapper | : Direccion | getCodigoPostal() | Synchronous | Boundary try › opt [f.direccion != null] |
| 189 | : ValidacionMapper | : AreaEmpleado | getCodigo() | Synchronous | Boundary try › opt [f.area != null] |
| 190 | : ValidacionMapper | : NivelSoporte | getNumero() | Synchronous | Boundary try › opt [f.nivelSoporte != null] |
| 191 | : ValidacionMapper | : PlanHosting | getCodigo() | Synchronous | Boundary try › opt [f.plan != null] |
| 192 | : ValidacionMapper | : PeriodoPago | getCodigo() | Synchronous | Boundary try › opt [f.periodoPago != null] |
| 193 | : ValidacionMapper | : FranquiciaTarjeta | getCodigo() | Synchronous | Boundary try › opt [f.franquicia != null] |
| 194 | : ValidacionMapper | : ModificarPerfilClienteControlador | d: DatosPerfil | retorno | Boundary try |
| 195 | : ModificarPerfilClienteControlador | modificarPerfil : ServicioModificarPerfilCliente | modificarPerfilCliente(c.getNombreUsuario(), ValidacionMapper.aDatos(d)) | Synchronous | Boundary try |
| 196 | modificarPerfil : ServicioModificarPerfilCliente | modificarPerfil : ServicioModificarPerfilCliente | modificar(Objects.requireNonNullElse(nombreUsuario, ""), Objects.requireNonNull(datos, "datos")) | Synchronous | Boundary try › Boundary try |
| 197 | modificarPerfil : ServicioModificarPerfilCliente | usuariosJpa : RepositorioUsuariosJpa | buscarPorNombreUsuario(nombreUsuario) | Synchronous | Boundary try › Boundary try |
| 198 | usuariosJpa : RepositorioUsuariosJpa | modificarPerfil : ServicioModificarPerfilCliente | Optional<Usuario> | retorno | Boundary try › Boundary try |
| 199 | modificarPerfil : ServicioModificarPerfilCliente | personasJpa : RepositorioPersonasJpa | buscarPorCuenta(cuenta) | Synchronous | Boundary try › Boundary try › opt [cuenta presente] |
| 200 | personasJpa : RepositorioPersonasJpa | modificarPerfil : ServicioModificarPerfilCliente | encontrado: Optional<Cliente> | retorno | Boundary try › Boundary try › opt [cuenta presente] |
| 201 | modificarPerfil : ServicioModificarPerfilCliente | r : ResultadoModificacionPerfil | «create» ResultadoModificacionPerfil(Codigo.PERFIL_NO_ENCONTRADO, MENSAJE_SIN_CLIENTE) | Synchronous · new | Boundary try › Boundary try › break [encontrado.isEmpty() FE-3] |
| 202 | modificarPerfil : ServicioModificarPerfilCliente | cliente : Cliente | id() | Synchronous | Boundary try › Boundary try |
| 203 | cliente : Cliente | modificarPerfil : ServicioModificarPerfilCliente | Optional<Long> | retorno | Boundary try › Boundary try |
| 204 | modificarPerfil : ServicioModificarPerfilCliente | solicitud : SolicitudValidacion | «create» SolicitudValidacion.alModificar(TipoPerfil.CLIENTE, datos, cliente.id().orElse(null)) | Synchronous · new | Boundary try › Boundary try |
| 205 | modificarPerfil : ServicioModificarPerfilCliente | gate «validarDatos» de ref ACC-005 Validar Datos | validarDatos(SolicitudValidacion.alModificar(…)) | Synchronous | Boundary try › Boundary try |
| 206 | gate «r: ResultadoValidacion» de ref ACC-005 Validar Datos | modificarPerfil : ServicioModificarPerfilCliente | validacion: ResultadoValidacion | retorno | Boundary try › Boundary try |
| 207 | modificarPerfil : ServicioModificarPerfilCliente | validacion : ResultadoValidacion | codigo() | Synchronous | Boundary try › Boundary try |
| 208 | modificarPerfil : ServicioModificarPerfilCliente | validacion : ResultadoValidacion | mensaje() | Synchronous | Boundary try › Boundary try › break [validacion.codigo() == CodigoResultadoValidacion.ERROR_CONEXION_BD FE-2] |
| 209 | modificarPerfil : ServicioModificarPerfilCliente | r : ResultadoModificacionPerfil | «create» ResultadoModificacionPerfil(Codigo.ERROR_CONEXION_BD, validacion.mensaje()) | Synchronous · new | Boundary try › Boundary try › break [validacion.codigo() == CodigoResultadoValidacion.ERROR_CONEXION_BD FE-2] |
| 210 | modificarPerfil : ServicioModificarPerfilCliente | validacion : ResultadoValidacion | valido() | Synchronous | Boundary try › Boundary try |
| 211 | modificarPerfil : ServicioModificarPerfilCliente | validacion : ResultadoValidacion | mensaje() | Synchronous | Boundary try › Boundary try › break [!validacion.valido() FE-1] |
| 212 | modificarPerfil : ServicioModificarPerfilCliente | r : ResultadoModificacionPerfil | «create» ResultadoModificacionPerfil(Codigo.DATOS_NO_VALIDOS, validacion.mensaje()) | Synchronous · new | Boundary try › Boundary try › break [!validacion.valido() FE-1] |
| 213 | modificarPerfil : ServicioModificarPerfilCliente | : AplicadorDatosPerfil | aplicarDatosPersonales(cliente, datos, catalogos) | Synchronous | Boundary try › Boundary try |
| 214 | : AplicadorDatosPerfil | catalogos : CatalogosPerfil | tiposIdentificacion() | Synchronous | Boundary try › Boundary try |
| 215 | catalogos : CatalogosPerfil | : AplicadorDatosPerfil | IRepositorioTiposIdentificacion | retorno | Boundary try › Boundary try |
| 216 | : AplicadorDatosPerfil | : IRepositorioTiposIdentificacion | buscarPorCodigo(d.codigoTipoIdentificacion) | Synchronous | Boundary try › Boundary try |
| 217 | : IRepositorioTiposIdentificacion | : AplicadorDatosPerfil | Optional<TipoIdentificacion> | retorno | Boundary try › Boundary try |
| 218 | : AplicadorDatosPerfil | e : CatalogoIncompleto | «create» CatalogoIncompleto("Falta el tipo de identificación " + d.codigoTipoIdentificacion + ".") | Synchronous · new | Boundary try › Boundary try › break [Optional vacío: orElseThrow] |
| 219 | : AplicadorDatosPerfil | modificarPerfil : ServicioModificarPerfilCliente | throw CatalogoIncompleto | retorno | Boundary try › Boundary try › break [Optional vacío: orElseThrow] |
| 220 | : AplicadorDatosPerfil | : Direccion | «create» Direccion(d.direccionLinea, d.direccionCiudad, d.direccionDepartamento, d.direccionPais, d.direccionCodigoPostal) | Synchronous · new | Boundary try › Boundary try |
| 221 | : AplicadorDatosPerfil | cliente : Cliente | actualizarDatosPersonales(tipo, d.identificacion, d.nombreCompleto, d.correo, d.telefono, new Direccion(…)) | Synchronous | Boundary try › Boundary try |
| 222 | modificarPerfil : ServicioModificarPerfilCliente | cliente : Cliente | cuenta() | Synchronous | Boundary try › Boundary try |
| 223 | cliente : Cliente | modificarPerfil : ServicioModificarPerfilCliente | cuenta: Usuario | retorno | Boundary try › Boundary try |
| 224 | modificarPerfil : ServicioModificarPerfilCliente | : AplicadorDatosPerfil | aplicarCuenta(cliente.cuenta(), datos, generadorSal) | Synchronous | Boundary try › Boundary try |
| 225 | : AplicadorDatosPerfil | cuenta : Usuario | nombreUsuario() | Synchronous | Boundary try › Boundary try |
| 226 | cuenta : Usuario | : AplicadorDatosPerfil | String | retorno | Boundary try › Boundary try |
| 227 | : AplicadorDatosPerfil | cuenta : Usuario | cambiarNombreUsuario(d.nombreUsuario) | Synchronous | Boundary try › Boundary try › opt [d.nombreUsuario no vacío && distinto de cuenta.nombreUsuario() FA-1] |
| 228 | : AplicadorDatosPerfil | : GeneradorSalAleatoria | generar() | Synchronous | Boundary try › Boundary try › alt [d.incluyeCredencial && credencial no vacía FA-1] |
| 229 | : GeneradorSalAleatoria | : AplicadorDatosPerfil | sal: String | retorno | Boundary try › Boundary try › alt [d.incluyeCredencial && credencial no vacía FA-1] |
| 230 | : AplicadorDatosPerfil | cuenta : Usuario | cambiarCredencial(d.credencial, generadorSal.generar()) | Synchronous | Boundary try › Boundary try › alt [d.incluyeCredencial && credencial no vacía FA-1] |
| 231 | : AplicadorDatosPerfil | modificarPerfil : ServicioModificarPerfilCliente | true | retorno | Boundary try › Boundary try › alt [d.incluyeCredencial && credencial no vacía FA-1] |
| 232 | : AplicadorDatosPerfil | modificarPerfil : ServicioModificarPerfilCliente | false | retorno | Boundary try › Boundary try › alt [else] |
| 233 | modificarPerfil : ServicioModificarPerfilCliente | modificarPerfil : ServicioModificarPerfilCliente | aplicarModoDePago(cliente, datos) | Synchronous | Boundary try › Boundary try |
| 234 | modificarPerfil : ServicioModificarPerfilCliente | catalogos : CatalogosPerfil | planes() | Synchronous | Boundary try › Boundary try |
| 235 | modificarPerfil : ServicioModificarPerfilCliente | modificarPerfil : ServicioModificarPerfilCliente | buscar(d.codigoPlan, catalogos.planes()::buscarPorCodigo) | Synchronous | Boundary try › Boundary try |
| 236 | modificarPerfil : ServicioModificarPerfilCliente | : IRepositorioPlanesHosting | buscarPorCodigo(codigo) | Synchronous | Boundary try › Boundary try › opt [codigo != null && !codigo.isBlank()] |
| 237 | : IRepositorioPlanesHosting | modificarPerfil : ServicioModificarPerfilCliente | Optional<PlanHosting> | retorno | Boundary try › Boundary try › opt [codigo != null && !codigo.isBlank()] |
| 238 | modificarPerfil : ServicioModificarPerfilCliente | catalogos : CatalogosPerfil | periodos() | Synchronous | Boundary try › Boundary try |
| 239 | modificarPerfil : ServicioModificarPerfilCliente | modificarPerfil : ServicioModificarPerfilCliente | buscar(d.codigoPeriodoPago, catalogos.periodos()::buscarPorCodigo) | Synchronous | Boundary try › Boundary try |
| 240 | modificarPerfil : ServicioModificarPerfilCliente | : IRepositorioPeriodosPago | buscarPorCodigo(codigo) | Synchronous | Boundary try › Boundary try › opt [codigo != null && !codigo.isBlank()] |
| 241 | : IRepositorioPeriodosPago | modificarPerfil : ServicioModificarPerfilCliente | Optional<PeriodoPago> | retorno | Boundary try › Boundary try › opt [codigo != null && !codigo.isBlank()] |
| 242 | modificarPerfil : ServicioModificarPerfilCliente | cliente : Cliente | sitiosWeb() | Synchronous | Boundary try › Boundary try › opt [plan.isPresent() && periodo.isPresent()] |
| 243 | cliente : Cliente | modificarPerfil : ServicioModificarPerfilCliente | List<SitioWeb> | retorno | Boundary try › Boundary try › opt [plan.isPresent() && periodo.isPresent()] |
| 244 | modificarPerfil : ServicioModificarPerfilCliente | s : SitioWeb | cambiarPlan(plan.get(), periodo.get()) | Synchronous | Boundary try › Boundary try › opt [plan.isPresent() && periodo.isPresent()] › loop [s : cliente.sitiosWeb()] |
| 245 | modificarPerfil : ServicioModificarPerfilCliente | catalogos : CatalogosPerfil | franquicias() | Synchronous | Boundary try › Boundary try › opt [d.incluyeTarjeta FA-2] |
| 246 | modificarPerfil : ServicioModificarPerfilCliente | modificarPerfil : ServicioModificarPerfilCliente | buscar(d.codigoFranquicia, catalogos.franquicias()::buscarPorCodigo) | Synchronous | Boundary try › Boundary try › opt [d.incluyeTarjeta FA-2] |
| 247 | modificarPerfil : ServicioModificarPerfilCliente | : IRepositorioFranquicias | buscarPorCodigo(codigo) | Synchronous | Boundary try › Boundary try › opt [d.incluyeTarjeta FA-2] › opt [codigo != null && !codigo.isBlank()] |
| 248 | : IRepositorioFranquicias | modificarPerfil : ServicioModificarPerfilCliente | Optional<FranquiciaTarjeta> | retorno | Boundary try › Boundary try › opt [d.incluyeTarjeta FA-2] › opt [codigo != null && !codigo.isBlank()] |
| 249 | modificarPerfil : ServicioModificarPerfilCliente | e : CatalogoIncompleto | «create» CatalogoIncompleto("Falta la franquicia " + d.codigoFranquicia + ".") | Synchronous · new | Boundary try › Boundary try › opt [d.incluyeTarjeta FA-2] › break [Optional vacío: orElseThrow] |
| 250 | modificarPerfil : ServicioModificarPerfilCliente | modificarPerfil : ServicioModificarPerfilCliente | throw CatalogoIncompleto | retorno | Boundary try › Boundary try › opt [d.incluyeTarjeta FA-2] › break [Optional vacío: orElseThrow] |
| 251 | modificarPerfil : ServicioModificarPerfilCliente | : TarjetaCredito | «create» TarjetaCredito(null, d.numeroTarjeta, d.nombreTitular, d.mesVencimiento, d.anioVencimiento, franquicia) | Synchronous · new | Boundary try › Boundary try › opt [d.incluyeTarjeta FA-2] |
| 252 | modificarPerfil : ServicioModificarPerfilCliente | cliente : Cliente | establecerTarjetaPredeterminada(new TarjetaCredito(…)) | Synchronous | Boundary try › Boundary try › opt [d.incluyeTarjeta FA-2] |
| 253 | cliente : Cliente | t : TarjetaCredito | tieneMismoNumeroQue(nueva) | Synchronous | Boundary try › Boundary try › opt [d.incluyeTarjeta FA-2] › loop [t : tarjetas] |
| 254 | cliente : Cliente | t : TarjetaCredito | desmarcarPredeterminada() | Synchronous | Boundary try › Boundary try › opt [d.incluyeTarjeta FA-2] › loop [t : tarjetas] |
| 255 | cliente : Cliente | : TarjetaCredito | marcarPredeterminada() | Synchronous | Boundary try › Boundary try › opt [d.incluyeTarjeta FA-2] |
| 256 | modificarPerfil : ServicioModificarPerfilCliente | personasJpa : RepositorioPersonasJpa | guardar(cliente) | Synchronous | Boundary try › Boundary try |
| 257 | modificarPerfil : ServicioModificarPerfilCliente | r : ResultadoModificacionPerfil | «create» ResultadoModificacionPerfil(Codigo.CAMBIOS_GUARDADOS, "") | Synchronous · new | Boundary try › Boundary try |
| 258 | modificarPerfil : ServicioModificarPerfilCliente | r : ResultadoModificacionPerfil | «create» ResultadoModificacionPerfil(Codigo.ERROR_CONEXION_BD, e.getMessage()) | Synchronous · new | Boundary try › opt [catch (ErrorAccesoDatos \| CatalogoIncompleto e) FE-2] |
| 259 | modificarPerfil : ServicioModificarPerfilCliente | : ModificarPerfilClienteControlador | r: ResultadoModificacionPerfil | retorno | Boundary try |
| 260 | : ModificarPerfilClienteControlador | r : ResultadoModificacionPerfil | codigo() | Synchronous | Boundary try |
| 261 | r : ResultadoModificacionPerfil | : ModificarPerfilClienteControlador | Codigo | retorno | Boundary try |
| 262 | : ModificarPerfilClienteControlador | : ModificarPerfilClienteControlador | reflejarEnLaGui(c, d) | Synchronous | Boundary try › alt [r.codigo() == CAMBIOS_GUARDADOS] |
| 263 | : ModificarPerfilClienteControlador | c : Cliente | getTarjetas() | Synchronous | Boundary try › alt [r.codigo() == CAMBIOS_GUARDADOS] › Boundary try › opt [d.incluyeTarjeta] |
| 264 | c : Cliente | : ModificarPerfilClienteControlador | List<TarjetaCredito> | retorno | Boundary try › alt [r.codigo() == CAMBIOS_GUARDADOS] › Boundary try › opt [d.incluyeTarjeta] |
| 265 | : ModificarPerfilClienteControlador | : ServicioPerfiles | actualizarCliente(c, d) | Synchronous | Boundary try › alt [r.codigo() == CAMBIOS_GUARDADOS] › Boundary try |
| 266 | : ModificarPerfilClienteControlador | : ModificarPerfilClienteControlador | LOG.warning("CLI-002 guardó en PostgreSQL pero no se pudo reflejar en la GUI: " + e.getMessage()) | Synchronous | Boundary try › alt [r.codigo() == CAMBIOS_GUARDADOS] › opt [catch (ExcepcionBaseDatos \| RuntimeException e)] |
| 267 | : ModificarPerfilClienteControlador | : ModificarPerfilClientePanel | void | retorno | Boundary try › alt [r.codigo() == CAMBIOS_GUARDADOS] |
| 268 | : ModificarPerfilClienteControlador | r : ResultadoModificacionPerfil | mensaje() | Synchronous | Boundary try › alt [r.codigo() == ERROR_CONEXION_BD FE-2] |
| 269 | : ModificarPerfilClienteControlador | ex : ExcepcionBaseDatos | «create» ExcepcionBaseDatos(r.mensaje()) | Synchronous · new | Boundary try › alt [r.codigo() == ERROR_CONEXION_BD FE-2] |
| 270 | : ModificarPerfilClienteControlador | : ModificarPerfilClientePanel | throw ExcepcionBaseDatos | retorno | Boundary try › alt [r.codigo() == ERROR_CONEXION_BD FE-2] |
| 271 | : ModificarPerfilClienteControlador | r : ResultadoModificacionPerfil | mensaje() | Synchronous | Boundary try › alt [else FE-1 / FE-3] |
| 272 | : ModificarPerfilClienteControlador | ex : ExcepcionNegocio | «create» ExcepcionNegocio(r.mensaje()) | Synchronous · new | Boundary try › alt [else FE-1 / FE-3] |
| 273 | : ModificarPerfilClienteControlador | : ModificarPerfilClientePanel | throw ExcepcionNegocio | retorno | Boundary try › alt [else FE-1 / FE-3] |
| 274 | : ModificarPerfilClientePanel | : Mensajes | exito(this, "Cambios guardados", "Los datos de su perfil fueron actualizados correctamente.") | Synchronous | Boundary try |
| 275 | : ModificarPerfilClientePanel | : ModificarPerfilClientePanel | volver() | Synchronous | Boundary try |
| 276 | : ModificarPerfilClientePanel | nav : Navegador | ir(rutaPadre) | Synchronous | Boundary try › opt [rutaPadre != null] |
| 277 | nav : Navegador | : GestionClientePanel | alMostrar() | Synchronous | Boundary try › opt [rutaPadre != null] |
| 278 | : GestionClientePanel | : Sesion | persona() | Synchronous | Boundary try › opt [rutaPadre != null] |
| 279 | : Sesion | : GestionClientePanel | Persona | retorno | Boundary try › opt [rutaPadre != null] |
| 280 | nav : Navegador | nav : Navegador | tarjetas.show(contenedor, ruta) | Synchronous | Boundary try › opt [rutaPadre != null] |
| 281 | nav : Navegador | : BarraLateral | marcar(Rutas.moduloDe(v.getRuta())) | Synchronous | Boundary try › opt [rutaPadre != null] › loop [o : oyentes] |
| 282 | : BarraLateral | e : ElementoMenu | setActivo(m == activo) | Synchronous | Boundary try › opt [rutaPadre != null] › loop [o : oyentes] › loop [(m, e) : elementos] |
| 283 | nav : Navegador | : BarraSuperior | migas.setText(…) | Synchronous | Boundary try › opt [rutaPadre != null] › loop [o : oyentes] |
| 284 | : ModificarPerfilClientePanel | ex : ExcepcionBaseDatos | getMessage() | Synchronous | alt [catch (ExcepcionBaseDatos ex) FE-2] |
| 285 | : ModificarPerfilClientePanel | : Mensajes | errorBaseDatos(this, ex.getMessage()) | Synchronous | alt [catch (ExcepcionBaseDatos ex) FE-2] |
| 286 | : ModificarPerfilClientePanel | ex : ExcepcionNegocio | getMessage() | Synchronous | alt [catch (ExcepcionNegocio ex) FE-1 / FE-3] |
| 287 | : ModificarPerfilClientePanel | : Mensajes | error(this, "Error en los datos", ex.getMessage()) | Synchronous | alt [catch (ExcepcionNegocio ex) FE-1 / FE-3] |

<!-- Generado por scripts/ea_export.py desde Nuevo_Modelado_and-CL_05_12_2026_v17.qea. NO EDITAR A MANO: se regenera desde el modelo. -->


# DS-ACC-002 Iniciar Sesion

- **ID estable:** `DS-ACC-002` · **ea_guid:** `{D6FD143A-165C-41ED-9C79-4E6E575A80D8}`
- **Caso de uso:** CU-ACC-002 Iniciar Sesion

DS-ACC-002: del clic en «Iniciar sesión» hasta la ventana principal. Fuente: IniciarSesionPanel, IniciarSesionControlador, IniciarSesion, VentanaPrincipal.

## Lifelines

| # | Lifeline | Tipo | Estereotipo | Clasificador | Nota |
|---|---|---|---|---|---|
| 1 | Usuario | Actor |  | Usuario | Persona que abre la aplicación. |
| 2 | ingresar | Sequence | boundary | Boton | Botón «Iniciar sesión» de InicioAccesoPanel (variable local). |
| 3 | panelAcceso | Sequence | boundary | PanelAcceso | Campo panelAcceso de VentanaPrincipal. |
| 4 | login | Sequence | boundary | IniciarSesionPanel | Campo login de PanelAcceso. |
| 5 | usuario | Sequence | boundary | CampoTexto | Campo usuario de IniciarSesionPanel. |
| 6 | clave | Sequence | boundary | CampoClave | Campo clave de IniciarSesionPanel. |
| 7 | mostrar | Sequence | boundary | JCheckBox | Campo mostrar de IniciarSesionPanel. |
| 8 | ingresar | Sequence | boundary | Boton | Botón «Ingresar» de IniciarSesionPanel (variable local). |
| 9 |  | Sequence | boundary | Mensajes | Clase con métodos estáticos (diálogos). |
| 10 |  | Sequence | boundary | IniciarSesionControlador | new IniciarSesionControlador(iniciarSesion, new SesionSimulada()), argumento de ServiciosConCasosDeUso; IniciarSesionPanel lo guarda en su campo servicio. |
| 11 | iniciarSesion | Sequence | control | ServicioIniciarSesion | IniciarSesion iniciarSesion = new IniciarSesion(usuarios, personas, parametros, reloj). |
| 12 | usuarios | Sequence |  | UsuariosEnTransicion | UsuariosEnTransicion usuarios = new UsuariosEnTransicion(usuariosJpa, gui.usuarios(), almacen). |
| 13 | cuenta | Sequence | entity | Usuario | Lo devuelve usuarios.buscarPorNombreUsuario (Optional<Usuario> encontrada; cuenta = encontrada.get()); no tiene «create» en este diagrama porque lo ejemplifica |
| 14 |  | Sequence | control | LectorParametros | Clase con métodos estáticos (paquete de los casos de uso). |
| 15 | parametros | Sequence |  | RepositorioParametrosJpa | IRepositorioParametros parametros = new RepositorioParametrosJpa(fabrica). |
| 16 |  | Sequence | entity | ParametroSistema | Lo devuelve parametros.buscarPorCodigo (Hibernate lee ParametroSistemaJpa y MapeadorJpa.parametro crea el objeto del dominio); no tiene «create» en este diagram |
| 17 | e | Sequence | entity | CatalogoIncompleto | Se lanza en una sola de sus ramas (cada «create» está en una rama excluyente); IniciarSesion.ejecutar la atrapa como e. |
| 18 | r | Sequence | control | ResultadoInicioSesion | Record que devuelve IniciarSesion.ejecutar(); cada «create» está en una rama excluyente. |
| 19 | reloj | Sequence |  | RelojDelSistema | RelojDelSistema reloj = new RelojDelSistema(). |
| 20 | sesion | Sequence | control | Sesion | Sesion del Modelo de Dominio (no se persiste). |
| 21 | rol | Sequence | entity | Rol | Rol de la cuenta: sesion.usuario().rol().orElseThrow(…). Lo ejemplificó el Repository al reconstruir la cuenta. |
| 22 | personas | Sequence |  | PersonasConEspejoGui | IRepositorioPersonas personas = new PersonasConEspejoGui(personasJpa, gui.personas()). |
| 23 |  | Sequence | entity | Persona | Lo devuelve personas.buscarPorCuenta(cuenta) (Optional<Persona>); no tiene «create» en este diagrama porque lo ejemplifica el Repository. |
| 24 | a | Sequence | entity | AsignacionPermiso | Elemento de la lista asignaciones del Rol (lo ejemplificó el Repository al reconstruir el Rol). |
| 25 |  | Sequence | entity | Permiso | a.permiso(): PermisoSimple o GrupoPermisos (Composite); GrupoPermisos.obtenerModulos recorre sus hijos de la misma forma. |
| 26 | m | Sequence | entity | ModuloSistema | Módulo que devuelve rol.obtenerModulosHabilitados() (lo ejemplificó el Repository). |
| 27 |  | Sequence | control | ModuloHabilitado | Uno por módulo habilitado (record). |
| 28 | datos | Sequence | control | DatosSesion | Record con los datos de la sesión para la interfaz. |
| 29 |  | Sequence | boundary | SesionSimulada | new SesionSimulada(), argumento de IniciarSesionControlador (campo sesionGui). |
| 30 |  | Sequence | boundary | AlmacenDatos | Clase de la GUI simulada: AlmacenDatos.get() devuelve el almacén en memoria (singleton). |
| 31 | u | Sequence | boundary | Usuario | Cuenta de la GUI simulada (almacen.usuarios); la que coincide es la que abre la sesión de la GUI. |
| 32 |  | Sequence | boundary | Sesion | controlador.simulado.servicio.Sesion: sesión de la GUI (métodos estáticos). |
| 33 | ex | Sequence | boundary | ExcepcionBaseDatos | La lanza IniciarSesionControlador; IniciarSesionPanel la atrapa como ex. |
| 34 | ex | Sequence | boundary | ExcepcionNegocio | La lanza IniciarSesionControlador; IniciarSesionPanel la atrapa como ex. |
| 35 | ventana | Sequence | boundary | VentanaPrincipal | JFrame principal de la aplicación. |
| 36 | contenedor | Sequence | boundary | JPanel | Campo contenedor de VentanaPrincipal (CardLayout raiz). |
| 37 | panelAplicacion | Sequence | boundary | PanelAplicacion | Campo panelAplicacion de VentanaPrincipal. |
| 38 |  | Sequence | boundary | Persona | Sesion.persona(): la persona de la cuenta de la GUI (usuarioActual.getPersona()). |
| 39 |  | Sequence | boundary | Rol | Sesion.rol(): enum Rol de la GUI (usuarioActual.getRol()). |
| 40 |  | Sequence |  | Integer | java.lang.Integer (métodos estáticos). |
| 41 | nav | Sequence | boundary | Navegador | Campo nav de PanelAplicacion. |
| 42 | contenedor | Sequence | boundary | JPanel | Campo contenedor de Navegador (CardLayout tarjetas). |
| 43 |  | Sequence | boundary | BarraLateral | new BarraLateral(nav, this::cerrarSesion) (sin variable). |
| 44 | centro | Sequence | boundary | JPanel | Variable local del constructor de PanelAplicacion. |
| 45 |  | Sequence | boundary | BarraSuperior | new BarraSuperior(nav) (sin variable). Solo tiene JLabel e Insignia: sus etiquetas no se dibujan. |
| 46 |  | Sequence | boundary | PanelInicio | new PanelInicio(nav) (sin variable). |
| 47 |  | Sequence | boundary | GestionClientePanel | new GestionClientePanel(nav) (sin variable). Su constructor se dibuja aquí porque DS-CLI-002 usa sus widgets. |
| 48 |  | Sequence | boundary | ModificarPerfilClientePanel | new ModificarPerfilClientePanel(nav) (sin variable). Su constructor se dibuja aquí porque DS-CLI-002 usa sus widgets. |
| 49 |  | Sequence | boundary | OrdenarEliminacionPanel | new OrdenarEliminacionPanel(nav) (sin variable). Sus widgets no se dibujan: no hay DS de su caso de uso (decisión D3). |
| 50 |  | Sequence | boundary | SolicitudesEliminacionPanel | new SolicitudesEliminacionPanel(nav) (sin variable). Sus widgets no se dibujan: no hay DS de su caso de uso (decisión D3). |
| 51 |  | Sequence | boundary | GestionEmpleadosPanel | new GestionEmpleadosPanel(nav) (sin variable). Sus widgets no se dibujan: no hay DS de su caso de uso (decisión D3). |
| 52 |  | Sequence | boundary | CrearEmpleadoPanel | new CrearEmpleadoPanel(nav) (sin variable). Sus widgets no se dibujan: no hay DS de su caso de uso (decisión D3). |
| 53 |  | Sequence | boundary | ModificarEmpleadoPanel | new ModificarEmpleadoPanel(nav) (sin variable). Sus widgets no se dibujan: no hay DS de su caso de uso (decisión D3). |
| 54 |  | Sequence | boundary | EliminarEmpleadoPanel | new EliminarEmpleadoPanel(nav) (sin variable). Sus widgets no se dibujan: no hay DS de su caso de uso (decisión D3). |
| 55 |  | Sequence | boundary | GestionDistribuidoresPanel | new GestionDistribuidoresPanel(nav) (sin variable). Sus widgets no se dibujan: no hay DS de su caso de uso (decisión D3). |
| 56 |  | Sequence | boundary | CrearDistribuidorPanel | new CrearDistribuidorPanel(nav) (sin variable). Sus widgets no se dibujan: no hay DS de su caso de uso (decisión D3). |
| 57 |  | Sequence | boundary | ModificarDistribuidorPanel | new ModificarDistribuidorPanel(nav) (sin variable). Sus widgets no se dibujan: no hay DS de su caso de uso (decisión D3). |
| 58 |  | Sequence | boundary | EliminarDistribuidorPanel | new EliminarDistribuidorPanel(nav) (sin variable). Sus widgets no se dibujan: no hay DS de su caso de uso (decisión D3). |
| 59 |  | Sequence | boundary | GenerarChequePanel | new GenerarChequePanel(nav) (sin variable). Sus widgets no se dibujan: no hay DS de su caso de uso (decisión D3). |
| 60 |  | Sequence | boundary | GestionConsultasPanel | new GestionConsultasPanel(nav) (sin variable). Sus widgets no se dibujan: no hay DS de su caso de uso (decisión D3). |
| 61 |  | Sequence | boundary | ConsultarClientePanel | new ConsultarClientePanel(nav) (sin variable). Sus widgets no se dibujan: no hay DS de su caso de uso (decisión D3). |
| 62 |  | Sequence | boundary | ConsultarDistribuidorPanel | new ConsultarDistribuidorPanel(nav) (sin variable). Sus widgets no se dibujan: no hay DS de su caso de uso (decisión D3). |
| 63 |  | Sequence | boundary | ConsultarEmpleadoPanel | new ConsultarEmpleadoPanel(nav) (sin variable). Sus widgets no se dibujan: no hay DS de su caso de uso (decisión D3). |
| 64 |  | Sequence | boundary | GestionPagosPanel | new GestionPagosPanel(nav) (sin variable). Sus widgets no se dibujan: no hay DS de su caso de uso (decisión D3). |
| 65 |  | Sequence | boundary | CargarPagoPanel | new CargarPagoPanel(nav) (sin variable). Sus widgets no se dibujan: no hay DS de su caso de uso (decisión D3). |
| 66 |  | Sequence | boundary | HistorialCobrosPanel | new HistorialCobrosPanel(nav) (sin variable). Sus widgets no se dibujan: no hay DS de su caso de uso (decisión D3). |
| 67 |  | Sequence | boundary | GestionDominiosPanel | new GestionDominiosPanel(nav) (sin variable). Sus widgets no se dibujan: no hay DS de su caso de uso (decisión D3). |
| 68 |  | Sequence | boundary | SolicitarRegistroDominioPanel | new SolicitarRegistroDominioPanel(nav) (sin variable). Sus widgets no se dibujan: no hay DS de su caso de uso (decisión D3). |
| 69 |  | Sequence | boundary | TransferirDominioPanel | new TransferirDominioPanel(nav) (sin variable). Sus widgets no se dibujan: no hay DS de su caso de uso (decisión D3). |
| 70 |  | Sequence | boundary | SolicitudesDominioPanel | new SolicitudesDominioPanel(nav) (sin variable). Sus widgets no se dibujan: no hay DS de su caso de uso (decisión D3). |
| 71 |  | Sequence | boundary | GestionSoportePanel | new GestionSoportePanel(nav) (sin variable). Sus widgets no se dibujan: no hay DS de su caso de uso (decisión D3). |
| 72 |  | Sequence | boundary | GenerarTicketPanel | new GenerarTicketPanel(nav) (sin variable). Sus widgets no se dibujan: no hay DS de su caso de uso (decisión D3). |
| 73 |  | Sequence | boundary | MisTicketsPanel | new MisTicketsPanel(nav) (sin variable). Sus widgets no se dibujan: no hay DS de su caso de uso (decisión D3). |
| 74 |  | Sequence | boundary | ConsultarTicketsPanel | new ConsultarTicketsPanel(nav) (sin variable). Sus widgets no se dibujan: no hay DS de su caso de uso (decisión D3). |
| 75 |  | Sequence | boundary | GestionMigracionPanel | new GestionMigracionPanel(nav) (sin variable). Sus widgets no se dibujan: no hay DS de su caso de uso (decisión D3). |
| 76 |  | Sequence | boundary | MigrarDatosPanel | new MigrarDatosPanel(nav) (sin variable). Sus widgets no se dibujan: no hay DS de su caso de uso (decisión D3). |
| 77 |  | Sequence | boundary | VerificarDatosPanel | new VerificarDatosPanel(nav) (sin variable). Sus widgets no se dibujan: no hay DS de su caso de uso (decisión D3). |
| 78 | contenido | Sequence | boundary | JPanel | Campo contenido de Vista (BorderLayout). |
| 79 | encabezado | Sequence | boundary | EncabezadoVista | Campo encabezado de Vista. rutaPadre == null: sin botón «Volver». |
| 80 | servicios | Sequence | boundary | ServiciosConCasosDeUso | ServiciosPresentacion servicios: lo devuelve App.componerServicios(). |
| 81 | simulados | Sequence | boundary | ServiciosSimulados | new ServiciosSimulados(), primer argumento de ServiciosConCasosDeUso. |
| 82 | almacen | Sequence | boundary | AlmacenSimulado | Campo almacen (PuertoResumen) de PanelInicio: ServiciosSimulados.resumen() devuelve new AlmacenSimulado(). |
| 83 | cuerpo | Sequence | boundary | JPanel | Variable local del constructor. |
| 84 | accesos | Sequence | boundary | JPanel | Variable local del constructor. |
| 85 | menu | Sequence | boundary | MenuOpciones | Variable local del constructor (3 columnas). |
| 86 |  | Sequence | boundary | Tile | new Tile(…) en MenuOpciones.agregar: uno por módulo. |
| 87 |  | Sequence | boundary | Componentes | Clase con métodos estáticos. |
| 88 |  | Sequence | boundary | PanelDesplazable | new PanelDesplazable(contenido) en Componentes.desplazable. |
| 89 | s | Sequence | boundary | JScrollPane | Variable s de Componentes.desplazable. |
| 90 | cuerpo | Sequence | boundary | JPanel | Variable local del constructor de GestionClientePanel. |
| 91 | menu | Sequence | boundary | MenuOpciones | Variable local del constructor de GestionClientePanel. |
| 92 |  | Sequence | boundary | Tile | Tarjeta «Modificar Perfil» de MenuOpciones.agregar (new Tile(…), sin variable). |
| 93 |  | Sequence | boundary | Tile | Tarjeta «Ordenar Eliminación de Perfil» de MenuOpciones.agregar (new Tile(…), sin variable). |
| 94 |  | Sequence | boundary | Tile | Tarjeta «Solicitudes de Eliminación» de MenuOpciones.agregar (new Tile(…), sin variable). |
| 95 | contenido | Sequence | boundary | JPanel | Campo contenido de Vista (new JPanel(new BorderLayout())). |
| 96 | encabezado | Sequence | boundary | EncabezadoVista | Campo encabezado de Vista. |
| 97 | textos | Sequence | boundary | JPanel | Variable local del constructor de EncabezadoVista. |
| 98 | volver | Sequence | boundary | Boton | Botón «← Volver» de EncabezadoVista (variable local). |
| 99 |  | Sequence | boundary | PanelDesplazable | new PanelDesplazable(contenido) en Componentes.desplazable. |
| 100 | desplazamientoMenu | Sequence | boundary | JScrollPane | JScrollPane de Componentes.desplazable (variable s); desplazamientoMenu. |
| 101 | catalogos | Sequence | boundary | AlmacenSimulado | PuertoCatalogos que recibe FormularioPerfil (ServiciosSimulados.catalogos() devuelve new AlmacenSimulado()). |
| 102 | formulario | Sequence | boundary | FormularioPerfil | Campo formulario de ModificarPerfilClientePanel. |
| 103 | identificacion | Sequence | boundary | CampoTexto | Campo identificacion de FormularioPerfil. |
| 104 | nombre | Sequence | boundary | CampoTexto | Campo nombre de FormularioPerfil. |
| 105 | telefono | Sequence | boundary | CampoTexto | Campo telefono de FormularioPerfil. |
| 106 | correo | Sequence | boundary | CampoTexto | Campo correo de FormularioPerfil. |
| 107 | direccion | Sequence | boundary | CampoTexto | Campo direccion de FormularioPerfil. |
| 108 | ciudad | Sequence | boundary | CampoTexto | Campo ciudad de FormularioPerfil. |
| 109 | departamento | Sequence | boundary | CampoTexto | Campo departamento de FormularioPerfil. |
| 110 | pais | Sequence | boundary | CampoTexto | Campo pais de FormularioPerfil. |
| 111 | codigoPostal | Sequence | boundary | CampoTexto | Campo codigoPostal de FormularioPerfil. |
| 112 | usuario | Sequence | boundary | CampoTexto | Campo usuario de FormularioPerfil. |
| 113 | codigoEmpleado | Sequence | boundary | CampoTexto | Campo codigoEmpleado de FormularioPerfil. |
| 114 | codigoDistribuidor | Sequence | boundary | CampoTexto | Campo codigoDistribuidor de FormularioPerfil. |
| 115 | actualizarTarjeta | Sequence | boundary | JCheckBox | Campo actualizarTarjeta de FormularioPerfil. |
| 116 | numeroTarjeta | Sequence | boundary | CampoTexto | Campo numeroTarjeta de FormularioPerfil. |
| 117 | titular | Sequence | boundary | CampoTexto | Campo titular de FormularioPerfil. |
| 118 | cvv | Sequence | boundary | CampoClave | Campo cvv de FormularioPerfil. |
| 119 | tipoId | Sequence | boundary | JComboBox | Campo tipoId de FormularioPerfil (Componentes.combo). |
| 120 | area | Sequence | boundary | JComboBox | Campo area de FormularioPerfil (Componentes.combo). |
| 121 | nivel | Sequence | boundary | JComboBox | Campo nivel de FormularioPerfil (Componentes.combo). |
| 122 | plan | Sequence | boundary | JComboBox | Campo plan de FormularioPerfil (Componentes.combo). |
| 123 | periodo | Sequence | boundary | JComboBox | Campo periodo de FormularioPerfil (Componentes.combo). |
| 124 | franquicia | Sequence | boundary | JComboBox | Campo franquicia de FormularioPerfil (Componentes.combo). |
| 125 | mes | Sequence | boundary | JComboBox | Campo mes de FormularioPerfil (Componentes.combo). |
| 126 | anio | Sequence | boundary | JComboBox | Campo anio de FormularioPerfil (Componentes.combo). |
| 127 | clave | Sequence | boundary | CampoClave | Campo clave de FormularioPerfil. |
| 128 | confirmacion | Sequence | boundary | CampoClave | Campo confirmacion de FormularioPerfil. |
| 129 | f | Sequence | boundary | FormularioBuilder | Variable local de FormularioPerfil.construir. |
| 130 | panel | Sequence | boundary | JPanel | Campo panel de FormularioBuilder (GridBagLayout). |
| 131 | venc | Sequence | boundary | JPanel | Variable local de FormularioPerfil.construir (mes y año). |
| 132 | tarjeta | Sequence | boundary | PanelTarjeta | Variable local del constructor de ModificarPerfilClientePanel. |
| 133 |  | Sequence | boundary | Boton | new Boton("Cancelar", …) del constructor (sin variable). |
| 134 |  | Sequence | boundary | Boton | new Boton("Guardar", …) del constructor (sin variable). |
| 135 | p | Sequence | boundary | JPanel | Fila de botones de Componentes.barraAcciones (filaBotones). |
| 136 | contenido | Sequence | boundary | JPanel | Campo contenido de Vista (new JPanel(new BorderLayout())). |
| 137 | encabezado | Sequence | boundary | EncabezadoVista | Campo encabezado de Vista. |
| 138 | textos | Sequence | boundary | JPanel | Variable local del constructor de EncabezadoVista. |
| 139 | volver | Sequence | boundary | Boton | Botón «← Volver» de EncabezadoVista (variable local). |
| 140 |  | Sequence | boundary | PanelDesplazable | new PanelDesplazable(contenido) en Componentes.desplazable. |
| 141 | desplazamiento | Sequence | boundary | JScrollPane | JScrollPane de Componentes.desplazable (variable s); desplazamiento. |
| 142 | arriba | Sequence | boundary | JPanel | Variable local del constructor (BoxLayout vertical). |
| 143 | e | Sequence | boundary | ElementoMenu | Una opción por módulo permitido (variable local del loop). |
| 144 | abajo | Sequence | boundary | JPanel | Variable local del constructor. |
| 145 | salir | Sequence | boundary | JButton | Botón «Cerrar sesión» (variable local). |

## Fragmentos combinados

- **break** [faltaUsuario || faltaClave] — DA-ACC-002: faltan datos.
- **Boundary try**  — IniciarSesionPanel.ingresar(): try { servicio.iniciarSesion(usuario.valor(), clave.getPassword()); acceso.getVentana().alIniciarSesion(); } catch (ExcepcionNegocio ex) { … } catch (ExcepcionBaseDatos ex) { … }
- **Boundary try**  — IniciarSesion.ejecutar(): try / catch (ErrorAccesoDatos | CatalogoIncompleto e). ErrorAccesoDatos la puede lanzar cualquier Repository cuando falla la base de datos.
- **break** [encontrada.isEmpty()  FE-1] — 
- **alt** [estado == BLOQUEADA] | [estado == INACTIVA] | [estado == PENDIENTE_VERIFICACION] | [estado == ACTIVA] — switch de rechazoPorEstado(estado): ACTIVA devuelve Optional.empty().
- **break** [rechazoPorEstado.isPresent()  FE-1] — La cuenta no está ACTIVA: no suma intentos.
- **break** [!cuenta.verificarCredencial(credencial)  FE-1] — Suma un intento y bloquea al llegar al máximo parametrizado.
- **alt** [Optional vacío] | [else] — 
- **Boundary try**  — ParametroSistema.comoEntero(): try / catch (NumberFormatException e).
- **opt** [catch (NumberFormatException e)] — 
- **opt** [llegoAlMaximo] — 
- **alt** [llegoAlMaximo] | [else] — 
- **break** [rol vacío: orElseThrow] — 
- **alt** [persona presente] | [else] — 
- **loop** [a : asignaciones] — Rol (Client del Composite) recorre sus permisos de forma uniforme, sin repetir módulos y en el orden del menú.
- **loop** [m : rol.obtenerModulosHabilitados()] — 
- **opt** [catch (ErrorAccesoDatos | CatalogoIncompleto e)  FE-2] — 
- **alt** [r.exitoso()] | [r.codigo() == CodigoInicioSesion.ERROR_CONEXION_BD  FE-2] | [else  FE-1] — 
- **loop** [ModuloHabilitado::codigo] — 
- **loop** [u : almacen.usuarios, hasta el primero que coincide] — 
- **break** [ninguna cuenta coincide] — 
- **opt** [panelAplicacion != null] — 
- **loop** [m : Modulo.values()] — 
- **opt** [m != Modulo.INICIO && Sesion.permite(m)] — 
- **opt** [permite(Modulo.CLIENTES)] — 
- **opt** [alVolver != null] — 
- **opt** [Sesion.rol() == Rol.CLIENTE] — 
- **opt** [Sesion.rol() == Rol.ADMINISTRADOR] — 
- **opt** [rol == Rol.CLIENTE] — 
- **opt** [alVolver != null] — 
- **opt** [modo.esDistribuidor()] — 
- **opt** [modo.esEmpleado()] — 
- **opt** [modo.esDistribuidor()] — 
- **opt** [modo.esCliente()] — 
- **alt** [temporal] | [else] — fila : JPanel y el Boton «Generar» se ejemplifican solo en CREAR_EMPLEADO y CREAR_DISTRIBUIDOR (EMP-002, DIST-002).
- **opt** [modo.esCliente()] — 
- **opt** [modo == Modo.EDICION_CLIENTE] — 
- **loop** [c : new JComponent[]{franquicia, numeroTarjeta, titular, mes, anio, cvv}] — 
- **loop** [b : botones] — 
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
- **alt** [catch (ExcepcionNegocio ex)  FE-1] | [catch (ExcepcionBaseDatos ex)  FE-2] — 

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
| 21 | login : IniciarSesionPanel | usuario : CampoTexto | valor() | Synchronous | Boundary try |
| 22 | login : IniciarSesionPanel | clave : CampoClave | getPassword() | Synchronous | Boundary try |
| 23 | login : IniciarSesionPanel | : IniciarSesionControlador | iniciarSesion(usuario.valor(), clave.getPassword()) | Synchronous | Boundary try |
| 24 | : IniciarSesionControlador | iniciarSesion : ServicioIniciarSesion | iniciarSesion(nombreUsuario, new String(clave)) | Synchronous | Boundary try |
| 25 | iniciarSesion : ServicioIniciarSesion | iniciarSesion : ServicioIniciarSesion | autenticar(nombreUsuario == null ? "" : nombreUsuario.trim(), credencial) | Synchronous | Boundary try › Boundary try |
| 26 | iniciarSesion : ServicioIniciarSesion | usuarios : UsuariosEnTransicion | buscarPorNombreUsuario(nombreUsuario) | Synchronous | Boundary try › Boundary try |
| 27 | usuarios : UsuariosEnTransicion | iniciarSesion : ServicioIniciarSesion | encontrada: Optional<Usuario> | retorno | Boundary try › Boundary try |
| 28 | iniciarSesion : ServicioIniciarSesion | r : ResultadoInicioSesion | «create» ResultadoInicioSesion.rechazo(CodigoInicioSesion.CREDENCIALES_INVALIDAS, MENSAJE_INCORRECTAS) | Synchronous · new | Boundary try › Boundary try › break [encontrada.isEmpty() FE-1] |
| 29 | iniciarSesion : ServicioIniciarSesion | cuenta : Usuario | estadoCuenta() | Synchronous | Boundary try › Boundary try |
| 30 | cuenta : Usuario | iniciarSesion : ServicioIniciarSesion | estado: EstadoCuenta | retorno | Boundary try › Boundary try |
| 31 | iniciarSesion : ServicioIniciarSesion | iniciarSesion : ServicioIniciarSesion | rechazoPorEstado(cuenta.estadoCuenta()) | Synchronous | Boundary try › Boundary try |
| 32 | iniciarSesion : ServicioIniciarSesion | r : ResultadoInicioSesion | «create» ResultadoInicioSesion.rechazo(CodigoInicioSesion.CUENTA_BLOQUEADA, MENSAJE_BLOQUEADA) | Synchronous · new | Boundary try › Boundary try › alt [estado == BLOQUEADA] |
| 33 | iniciarSesion : ServicioIniciarSesion | r : ResultadoInicioSesion | «create» ResultadoInicioSesion.rechazo(CodigoInicioSesion.CUENTA_INACTIVA, MENSAJE_INACTIVA) | Synchronous · new | Boundary try › Boundary try › alt [estado == INACTIVA] |
| 34 | iniciarSesion : ServicioIniciarSesion | r : ResultadoInicioSesion | «create» ResultadoInicioSesion.rechazo(CodigoInicioSesion.CUENTA_NO_VERIFICADA, MENSAJE_NO_VERIFICADA) | Synchronous · new | Boundary try › Boundary try › alt [estado == PENDIENTE_VERIFICACION] |
| 35 | iniciarSesion : ServicioIniciarSesion | iniciarSesion : ServicioIniciarSesion | rechazoPorEstado.get(): ResultadoInicioSesion | retorno | Boundary try › Boundary try › break [rechazoPorEstado.isPresent() FE-1] |
| 36 | iniciarSesion : ServicioIniciarSesion | cuenta : Usuario | verificarCredencial(credencial) | Synchronous | Boundary try › Boundary try |
| 37 | cuenta : Usuario | iniciarSesion : ServicioIniciarSesion | boolean | retorno | Boundary try › Boundary try |
| 38 | iniciarSesion : ServicioIniciarSesion | iniciarSesion : ServicioIniciarSesion | registrarIntentoFallido(cuenta) | Synchronous | Boundary try › Boundary try › break [!cuenta.verificarCredencial(credencial) FE-1] |
| 39 | iniciarSesion : ServicioIniciarSesion | iniciarSesion : ServicioIniciarSesion | maximoIntentos() | Synchronous | Boundary try › Boundary try › break [!cuenta.verificarCredencial(credencial) FE-1] |
| 40 | iniciarSesion : ServicioIniciarSesion | : LectorParametros | entero(parametros, ParametroSistema.MAX_INTENTOS_SESION) | Synchronous | Boundary try › Boundary try › break [!cuenta.verificarCredencial(credencial) FE-1] |
| 41 | : LectorParametros | parametros : RepositorioParametrosJpa | buscarPorCodigo(codigo) | Synchronous | Boundary try › Boundary try › break [!cuenta.verificarCredencial(credencial) FE-1] |
| 42 | parametros : RepositorioParametrosJpa | : LectorParametros | Optional<ParametroSistema> | retorno | Boundary try › Boundary try › break [!cuenta.verificarCredencial(credencial) FE-1] |
| 43 | : LectorParametros | e : CatalogoIncompleto | «create» CatalogoIncompleto("Falta el parámetro " + codigo + ".") | Synchronous · new | Boundary try › Boundary try › break [!cuenta.verificarCredencial(credencial) FE-1] › alt [Optional vacío] |
| 44 | : LectorParametros | iniciarSesion : ServicioIniciarSesion | throw CatalogoIncompleto | retorno | Boundary try › Boundary try › break [!cuenta.verificarCredencial(credencial) FE-1] › alt [Optional vacío] |
| 45 | : LectorParametros | : ParametroSistema | comoEntero() | Synchronous | Boundary try › Boundary try › break [!cuenta.verificarCredencial(credencial) FE-1] › alt [else] |
| 46 | : ParametroSistema | : Integer | parseInt(valor.trim()) | Synchronous | Boundary try › Boundary try › break [!cuenta.verificarCredencial(credencial) FE-1] › alt [else] › Boundary try |
| 47 | : Integer | : ParametroSistema | int | retorno | Boundary try › Boundary try › break [!cuenta.verificarCredencial(credencial) FE-1] › alt [else] › Boundary try |
| 48 | : ParametroSistema | e : CatalogoIncompleto | «create» CatalogoIncompleto("El parámetro " + codigo() + " no es numérico: " + valor + ".") | Synchronous · new | Boundary try › Boundary try › break [!cuenta.verificarCredencial(credencial) FE-1] › alt [else] › opt [catch (NumberFormatException e)] |
| 49 | : ParametroSistema | iniciarSesion : ServicioIniciarSesion | throw CatalogoIncompleto | retorno | Boundary try › Boundary try › break [!cuenta.verificarCredencial(credencial) FE-1] › alt [else] › opt [catch (NumberFormatException e)] |
| 50 | : ParametroSistema | : LectorParametros | int | retorno | Boundary try › Boundary try › break [!cuenta.verificarCredencial(credencial) FE-1] › alt [else] |
| 51 | : LectorParametros | iniciarSesion : ServicioIniciarSesion | entero: int | retorno | Boundary try › Boundary try › break [!cuenta.verificarCredencial(credencial) FE-1] |
| 52 | iniciarSesion : ServicioIniciarSesion | cuenta : Usuario | registrarIntentoFallido() | Synchronous | Boundary try › Boundary try › break [!cuenta.verificarCredencial(credencial) FE-1] |
| 53 | iniciarSesion : ServicioIniciarSesion | cuenta : Usuario | superaMaximoIntentos(maximo) | Synchronous | Boundary try › Boundary try › break [!cuenta.verificarCredencial(credencial) FE-1] |
| 54 | cuenta : Usuario | iniciarSesion : ServicioIniciarSesion | llegoAlMaximo: boolean | retorno | Boundary try › Boundary try › break [!cuenta.verificarCredencial(credencial) FE-1] |
| 55 | iniciarSesion : ServicioIniciarSesion | cuenta : Usuario | bloquear() | Synchronous | Boundary try › Boundary try › break [!cuenta.verificarCredencial(credencial) FE-1] › opt [llegoAlMaximo] |
| 56 | iniciarSesion : ServicioIniciarSesion | usuarios : UsuariosEnTransicion | guardar(cuenta) | Synchronous | Boundary try › Boundary try › break [!cuenta.verificarCredencial(credencial) FE-1] |
| 57 | iniciarSesion : ServicioIniciarSesion | r : ResultadoInicioSesion | «create» ResultadoInicioSesion.rechazo(CodigoInicioSesion.CUENTA_BLOQUEADA, MENSAJE_BLOQUEO) | Synchronous · new | Boundary try › Boundary try › break [!cuenta.verificarCredencial(credencial) FE-1] › alt [llegoAlMaximo] |
| 58 | iniciarSesion : ServicioIniciarSesion | cuenta : Usuario | intentosRestantes(maximo) | Synchronous | Boundary try › Boundary try › break [!cuenta.verificarCredencial(credencial) FE-1] › alt [else] |
| 59 | iniciarSesion : ServicioIniciarSesion | r : ResultadoInicioSesion | «create» ResultadoInicioSesion.rechazo(CodigoInicioSesion.CREDENCIALES_INVALIDAS, MENSAJE_INTENTOS_RESTANTES + cuenta.intentosRestantes(maximo)) | Synchronous · new | Boundary try › Boundary try › break [!cuenta.verificarCredencial(credencial) FE-1] › alt [else] |
| 60 | iniciarSesion : ServicioIniciarSesion | iniciarSesion : ServicioIniciarSesion | abrirSesion(cuenta) | Synchronous | Boundary try › Boundary try |
| 61 | iniciarSesion : ServicioIniciarSesion | reloj : RelojDelSistema | ahora() | Synchronous | Boundary try › Boundary try |
| 62 | reloj : RelojDelSistema | iniciarSesion : ServicioIniciarSesion | ahora: LocalDateTime | retorno | Boundary try › Boundary try |
| 63 | iniciarSesion : ServicioIniciarSesion | sesion : Sesion | «create» Sesion(cuenta, ahora) | Synchronous · new | Boundary try › Boundary try |
| 64 | iniciarSesion : ServicioIniciarSesion | sesion : Sesion | usuario() | Synchronous | Boundary try › Boundary try |
| 65 | sesion : Sesion | iniciarSesion : ServicioIniciarSesion | cuenta: Usuario | retorno | Boundary try › Boundary try |
| 66 | iniciarSesion : ServicioIniciarSesion | cuenta : Usuario | rol() | Synchronous | Boundary try › Boundary try |
| 67 | cuenta : Usuario | iniciarSesion : ServicioIniciarSesion | Optional<Rol> | retorno | Boundary try › Boundary try |
| 68 | iniciarSesion : ServicioIniciarSesion | e : CatalogoIncompleto | «create» CatalogoIncompleto("La cuenta no tiene rol asignado.") | Synchronous · new | Boundary try › Boundary try › break [rol vacío: orElseThrow] |
| 69 | iniciarSesion : ServicioIniciarSesion | iniciarSesion : ServicioIniciarSesion | throw CatalogoIncompleto | retorno | Boundary try › Boundary try › break [rol vacío: orElseThrow] |
| 70 | iniciarSesion : ServicioIniciarSesion | personas : PersonasConEspejoGui | buscarPorCuenta(cuenta) | Synchronous | Boundary try › Boundary try |
| 71 | personas : PersonasConEspejoGui | iniciarSesion : ServicioIniciarSesion | Optional<Persona> | retorno | Boundary try › Boundary try |
| 72 | iniciarSesion : ServicioIniciarSesion | : Persona | nombreCompleto() | Synchronous | Boundary try › Boundary try › alt [persona presente] |
| 73 | : Persona | iniciarSesion : ServicioIniciarSesion | nombrePersona: String | retorno | Boundary try › Boundary try › alt [persona presente] |
| 74 | iniciarSesion : ServicioIniciarSesion | cuenta : Usuario | nombreUsuario() | Synchronous | Boundary try › Boundary try › alt [else] |
| 75 | iniciarSesion : ServicioIniciarSesion | cuenta : Usuario | nombreUsuario() | Synchronous | Boundary try › Boundary try |
| 76 | iniciarSesion : ServicioIniciarSesion | rol : Rol | codigo() | Synchronous | Boundary try › Boundary try |
| 77 | iniciarSesion : ServicioIniciarSesion | rol : Rol | nombre() | Synchronous | Boundary try › Boundary try |
| 78 | iniciarSesion : ServicioIniciarSesion | rol : Rol | obtenerModulosHabilitados() | Synchronous | Boundary try › Boundary try |
| 79 | rol : Rol | a : AsignacionPermiso | permiso() | Synchronous | Boundary try › Boundary try › loop [a : asignaciones] |
| 80 | a : AsignacionPermiso | rol : Rol | Permiso | retorno | Boundary try › Boundary try › loop [a : asignaciones] |
| 81 | rol : Rol | : Permiso | obtenerModulos() | Synchronous | Boundary try › Boundary try › loop [a : asignaciones] |
| 82 | : Permiso | rol : Rol | List<ModuloSistema> | retorno | Boundary try › Boundary try › loop [a : asignaciones] |
| 83 | rol : Rol | iniciarSesion : ServicioIniciarSesion | List<ModuloSistema> | retorno | Boundary try › Boundary try |
| 84 | iniciarSesion : ServicioIniciarSesion | m : ModuloSistema | codigo() | Synchronous | Boundary try › Boundary try › loop [m : rol.obtenerModulosHabilitados()] |
| 85 | iniciarSesion : ServicioIniciarSesion | m : ModuloSistema | nombre() | Synchronous | Boundary try › Boundary try › loop [m : rol.obtenerModulosHabilitados()] |
| 86 | iniciarSesion : ServicioIniciarSesion | m : ModuloSistema | rutaVista() | Synchronous | Boundary try › Boundary try › loop [m : rol.obtenerModulosHabilitados()] |
| 87 | iniciarSesion : ServicioIniciarSesion | m : ModuloSistema | orden() | Synchronous | Boundary try › Boundary try › loop [m : rol.obtenerModulosHabilitados()] |
| 88 | iniciarSesion : ServicioIniciarSesion | : ModuloHabilitado | «create» ModuloHabilitado(m.codigo(), m.nombre(), m.rutaVista(), m.orden()) | Synchronous · new | Boundary try › Boundary try › loop [m : rol.obtenerModulosHabilitados()] |
| 89 | iniciarSesion : ServicioIniciarSesion | datos : DatosSesion | «create» DatosSesion(cuenta.nombreUsuario(), nombrePersona, rol.codigo(), rol.nombre(), …) | Synchronous · new | Boundary try › Boundary try |
| 90 | iniciarSesion : ServicioIniciarSesion | cuenta : Usuario | registrarAcceso(ahora) | Synchronous | Boundary try › Boundary try |
| 91 | iniciarSesion : ServicioIniciarSesion | usuarios : UsuariosEnTransicion | guardar(cuenta) | Synchronous | Boundary try › Boundary try |
| 92 | iniciarSesion : ServicioIniciarSesion | r : ResultadoInicioSesion | «create» ResultadoInicioSesion(CodigoInicioSesion.SESION_INICIADA, "", datos) | Synchronous · new | Boundary try › Boundary try |
| 93 | iniciarSesion : ServicioIniciarSesion | e : CatalogoIncompleto | getMessage() | Synchronous | Boundary try › opt [catch (ErrorAccesoDatos \| CatalogoIncompleto e) FE-2] |
| 94 | iniciarSesion : ServicioIniciarSesion | r : ResultadoInicioSesion | «create» ResultadoInicioSesion.rechazo(CodigoInicioSesion.ERROR_CONEXION_BD, e.getMessage()) | Synchronous · new | Boundary try › opt [catch (ErrorAccesoDatos \| CatalogoIncompleto e) FE-2] |
| 95 | iniciarSesion : ServicioIniciarSesion | : IniciarSesionControlador | r: ResultadoInicioSesion | retorno | Boundary try |
| 96 | : IniciarSesionControlador | r : ResultadoInicioSesion | exitoso() | Synchronous | Boundary try |
| 97 | : IniciarSesionControlador | r : ResultadoInicioSesion | sesion() | Synchronous | Boundary try › alt [r.exitoso()] |
| 98 | r : ResultadoInicioSesion | : IniciarSesionControlador | datos: DatosSesion | retorno | Boundary try › alt [r.exitoso()] |
| 99 | : IniciarSesionControlador | datos : DatosSesion | nombreUsuario() | Synchronous | Boundary try › alt [r.exitoso()] |
| 100 | : IniciarSesionControlador | datos : DatosSesion | modulos() | Synchronous | Boundary try › alt [r.exitoso()] |
| 101 | : IniciarSesionControlador | : ModuloHabilitado | codigo() | Synchronous | Boundary try › alt [r.exitoso()] › loop [ModuloHabilitado::codigo] |
| 102 | : IniciarSesionControlador | : SesionSimulada | abrir(r.sesion().nombreUsuario(), códigos de los módulos) | Synchronous | Boundary try › alt [r.exitoso()] |
| 103 | : SesionSimulada | : AlmacenDatos | get() | Synchronous | Boundary try › alt [r.exitoso()] |
| 104 | : AlmacenDatos | : SesionSimulada | AlmacenDatos | retorno | Boundary try › alt [r.exitoso()] |
| 105 | : SesionSimulada | u : Usuario | getNombreUsuario() | Synchronous | Boundary try › alt [r.exitoso()] › loop [u : almacen.usuarios, hasta el primero que coincide] |
| 106 | : SesionSimulada | : IniciarSesionControlador | throw IllegalStateException | retorno | Boundary try › alt [r.exitoso()] › break [ninguna cuenta coincide] |
| 107 | : SesionSimulada | : Sesion | iniciar(usuario, modulosHabilitados) | Synchronous | Boundary try › alt [r.exitoso()] |
| 108 | : SesionSimulada | : IniciarSesionControlador | usuario: Usuario | retorno | Boundary try › alt [r.exitoso()] |
| 109 | : IniciarSesionControlador | login : IniciarSesionPanel | Usuario | retorno | Boundary try › alt [r.exitoso()] |
| 110 | : IniciarSesionControlador | r : ResultadoInicioSesion | codigo() | Synchronous | Boundary try › alt [r.codigo() == CodigoInicioSesion.ERROR_CONEXION_BD FE-2] |
| 111 | : IniciarSesionControlador | r : ResultadoInicioSesion | mensaje() | Synchronous | Boundary try › alt [r.codigo() == CodigoInicioSesion.ERROR_CONEXION_BD FE-2] |
| 112 | : IniciarSesionControlador | ex : ExcepcionBaseDatos | «create» ExcepcionBaseDatos(r.mensaje()) | Synchronous · new | Boundary try › alt [r.codigo() == CodigoInicioSesion.ERROR_CONEXION_BD FE-2] |
| 113 | : IniciarSesionControlador | login : IniciarSesionPanel | throw ExcepcionBaseDatos | retorno | Boundary try › alt [r.codigo() == CodigoInicioSesion.ERROR_CONEXION_BD FE-2] |
| 114 | : IniciarSesionControlador | r : ResultadoInicioSesion | mensaje() | Synchronous | Boundary try › alt [else FE-1] |
| 115 | : IniciarSesionControlador | ex : ExcepcionNegocio | «create» ExcepcionNegocio(r.mensaje()) | Synchronous · new | Boundary try › alt [else FE-1] |
| 116 | : IniciarSesionControlador | login : IniciarSesionPanel | throw ExcepcionNegocio | retorno | Boundary try › alt [else FE-1] |
| 117 | login : IniciarSesionPanel | panelAcceso : PanelAcceso | getVentana() | Synchronous | Boundary try |
| 118 | panelAcceso : PanelAcceso | login : IniciarSesionPanel | ventana: VentanaPrincipal | retorno | Boundary try |
| 119 | login : IniciarSesionPanel | ventana : VentanaPrincipal | alIniciarSesion() | Synchronous | Boundary try |
| 120 | ventana : VentanaPrincipal | contenedor : JPanel | remove(panelAplicacion) | Synchronous | Boundary try › opt [panelAplicacion != null] |
| 121 | ventana : VentanaPrincipal | panelAplicacion : PanelAplicacion | «create» PanelAplicacion(this) | Synchronous · new | Boundary try |
| 122 | panelAplicacion : PanelAplicacion | panelAplicacion : PanelAplicacion | super(new BorderLayout()) | Synchronous | Boundary try |
| 123 | panelAplicacion : PanelAplicacion | ventana : VentanaPrincipal | servicios() | Synchronous | Boundary try |
| 124 | ventana : VentanaPrincipal | panelAplicacion : PanelAplicacion | servicios: ServiciosPresentacion | retorno | Boundary try |
| 125 | panelAplicacion : PanelAplicacion | nav : Navegador | «create» Navegador(ventana.servicios()) | Synchronous · new | Boundary try |
| 126 | nav : Navegador | contenedor : JPanel | «create» JPanel(tarjetas) | Synchronous · new | Boundary try |
| 127 | panelAplicacion : PanelAplicacion | panelAplicacion : PanelAplicacion | registrarVistas() | Synchronous | Boundary try |
| 128 | panelAplicacion : PanelAplicacion | : Sesion | rol() | Synchronous | Boundary try |
| 129 | : Sesion | panelAplicacion : PanelAplicacion | rol: Rol | retorno | Boundary try |
| 130 | panelAplicacion : PanelAplicacion | : PanelInicio | «create» PanelInicio(nav) | Synchronous · new | Boundary try |
| 131 | : PanelInicio | : PanelInicio | Vista(nav, "Inicio", "", null) | Synchronous | Boundary try |
| 132 | : PanelInicio | contenido : JPanel | «create» JPanel(new BorderLayout()) | Synchronous · new | Boundary try |
| 133 | : PanelInicio | encabezado : EncabezadoVista | «create» EncabezadoVista(titulo, descripcion, rutaPadre == null ? null : e -> volver()) | Synchronous · new | Boundary try |
| 134 | : PanelInicio | : PanelInicio | add(encabezado, BorderLayout.NORTH) | Synchronous | Boundary try |
| 135 | : PanelInicio | : PanelInicio | add(contenido, BorderLayout.CENTER) | Synchronous | Boundary try |
| 136 | : PanelInicio | nav : Navegador | servicios() | Synchronous | Boundary try |
| 137 | nav : Navegador | : PanelInicio | servicios: ServiciosPresentacion | retorno | Boundary try |
| 138 | : PanelInicio | servicios : ServiciosConCasosDeUso | resumen() | Synchronous | Boundary try |
| 139 | servicios : ServiciosConCasosDeUso | simulados : ServiciosSimulados | resumen() | Synchronous | Boundary try |
| 140 | simulados : ServiciosSimulados | almacen : AlmacenSimulado | «create» AlmacenSimulado() | Synchronous · new | Boundary try |
| 141 | simulados : ServiciosSimulados | servicios : ServiciosConCasosDeUso | PuertoResumen | retorno | Boundary try |
| 142 | servicios : ServiciosConCasosDeUso | : PanelInicio | almacen: PuertoResumen | retorno | Boundary try |
| 143 | : PanelInicio | : PanelInicio | getEncabezado() | Synchronous | Boundary try |
| 144 | : PanelInicio | : Sesion | persona() | Synchronous | Boundary try |
| 145 | : PanelInicio | : Persona | getNombreCompleto() | Synchronous | Boundary try |
| 146 | : PanelInicio | encabezado : EncabezadoVista | setDescripcion("Bienvenido(a), " + Sesion.persona().getNombreCompleto() + ". Estos son los módulos habilitados para su perfil.") | Synchronous | Boundary try |
| 147 | : PanelInicio | cuerpo : JPanel | «create» JPanel(new BorderLayout(0, 24)) | Synchronous · new | Boundary try |
| 148 | : PanelInicio | accesos : JPanel | «create» JPanel(new BorderLayout()) | Synchronous · new | Boundary try |
| 149 | : PanelInicio | menu : MenuOpciones | «create» MenuOpciones(3) | Synchronous · new | Boundary try |
| 150 | : PanelInicio | : Sesion | permite(m) | Synchronous | Boundary try › loop [m : Modulo.values()] |
| 151 | : PanelInicio | menu : MenuOpciones | agregar(m.getSigla(), m.getTitulo(), m.getDescripcion(), "MÓDULO", () -> nav.ir(Rutas.rutaDe(m))) | Synchronous | Boundary try › loop [m : Modulo.values()] › opt [m != Modulo.INICIO && Sesion.permite(m)] |
| 152 | menu : MenuOpciones | : Tile | «create» Tile(sigla, titulo, descripcion, codigoCasoUso, color, accion) | Synchronous · new | Boundary try › loop [m : Modulo.values()] › opt [m != Modulo.INICIO && Sesion.permite(m)] |
| 153 | menu : MenuOpciones | menu : MenuOpciones | add(new Tile(…)) | Synchronous | Boundary try › loop [m : Modulo.values()] › opt [m != Modulo.INICIO && Sesion.permite(m)] |
| 154 | : PanelInicio | accesos : JPanel | add(menu, BorderLayout.CENTER) | Synchronous | Boundary try |
| 155 | : PanelInicio | cuerpo : JPanel | add(accesos, BorderLayout.CENTER) | Synchronous | Boundary try |
| 156 | : PanelInicio | : Componentes | desplazable(cuerpo) | Synchronous | Boundary try |
| 157 | : Componentes | : PanelDesplazable | «create» PanelDesplazable(contenido) | Synchronous · new | Boundary try |
| 158 | : PanelDesplazable | : PanelDesplazable | add(contenido, BorderLayout.NORTH) | Synchronous | Boundary try |
| 159 | : Componentes | s : JScrollPane | «create» JScrollPane(new PanelDesplazable(contenido)) | Synchronous · new | Boundary try |
| 160 | : Componentes | : PanelInicio | s: JScrollPane | retorno | Boundary try |
| 161 | : PanelInicio | : PanelInicio | getContenido() | Synchronous | Boundary try |
| 162 | : PanelInicio | contenido : JPanel | add(Componentes.desplazable(cuerpo), BorderLayout.CENTER) | Synchronous | Boundary try |
| 163 | panelAplicacion : PanelAplicacion | nav : Navegador | registrar(Rutas.INICIO, new PanelInicio(nav)) | Synchronous | Boundary try |
| 164 | nav : Navegador | : PanelInicio | setRuta(ruta) | Synchronous | Boundary try |
| 165 | nav : Navegador | contenedor : JPanel | add(vista, ruta) | Synchronous | Boundary try |
| 166 | panelAplicacion : PanelAplicacion | panelAplicacion : PanelAplicacion | permite(Modulo.CLIENTES) | Synchronous | Boundary try |
| 167 | panelAplicacion : PanelAplicacion | : Sesion | permite(m) | Synchronous | Boundary try |
| 168 | : Sesion | panelAplicacion : PanelAplicacion | boolean | retorno | Boundary try |
| 169 | panelAplicacion : PanelAplicacion | : GestionClientePanel | «create» GestionClientePanel(nav) | Synchronous · new | Boundary try › opt [permite(Modulo.CLIENTES)] |
| 170 | : GestionClientePanel | : GestionClientePanel | Vista(nav, "Gestión del Cliente", "CLI-001 · Seleccione la operación que desea realizar sobre el perfil.", Rutas.INICIO) | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] |
| 171 | : GestionClientePanel | contenido : JPanel | «create» JPanel(new BorderLayout()) | Synchronous · new | Boundary try › opt [permite(Modulo.CLIENTES)] |
| 172 | : GestionClientePanel | encabezado : EncabezadoVista | «create» EncabezadoVista(titulo, descripcion, rutaPadre == null ? null : e -> volver()) | Synchronous · new | Boundary try › opt [permite(Modulo.CLIENTES)] |
| 173 | encabezado : EncabezadoVista | textos : JPanel | «create» JPanel() | Synchronous · new | Boundary try › opt [permite(Modulo.CLIENTES)] |
| 174 | encabezado : EncabezadoVista | volver : Boton | «create» Boton("← Volver", Boton.Variante.FANTASMA, alVolver) | Synchronous · new | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [alVolver != null] |
| 175 | encabezado : EncabezadoVista | textos : JPanel | add(volver) | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [alVolver != null] |
| 176 | encabezado : EncabezadoVista | encabezado : EncabezadoVista | add(textos, BorderLayout.CENTER) | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] |
| 177 | : GestionClientePanel | : GestionClientePanel | add(encabezado, BorderLayout.NORTH) | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] |
| 178 | : GestionClientePanel | : GestionClientePanel | add(contenido, BorderLayout.CENTER) | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] |
| 179 | : GestionClientePanel | cuerpo : JPanel | «create» JPanel(new BorderLayout(0, 20)) | Synchronous · new | Boundary try › opt [permite(Modulo.CLIENTES)] |
| 180 | : GestionClientePanel | menu : MenuOpciones | «create» MenuOpciones(3) | Synchronous · new | Boundary try › opt [permite(Modulo.CLIENTES)] |
| 181 | menu : MenuOpciones | menu : MenuOpciones | JPanel(new GridLayout(0, columnas, 16, 16)) | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] |
| 182 | : GestionClientePanel | : Sesion | rol() | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] |
| 183 | : Sesion | : GestionClientePanel | Rol | retorno | Boundary try › opt [permite(Modulo.CLIENTES)] |
| 184 | : GestionClientePanel | menu : MenuOpciones | agregar("MP", "Modificar Perfil", "…", "CLI-002", () -> nav.ir(Rutas.CLI_MODIFICAR)) | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [Sesion.rol() == Rol.CLIENTE] |
| 185 | menu : MenuOpciones | : Tile | «create» Tile(sigla, titulo, descripcion, codigoCasoUso, color, accion) | Synchronous · new | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [Sesion.rol() == Rol.CLIENTE] |
| 186 | menu : MenuOpciones | menu : MenuOpciones | add(new Tile(…)) | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [Sesion.rol() == Rol.CLIENTE] |
| 187 | : GestionClientePanel | menu : MenuOpciones | agregar("OE", "Ordenar Eliminación de Perfil", "…", "CLI-004", () -> nav.ir(Rutas.CLI_ORDENAR_ELIMINACION)) | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [Sesion.rol() == Rol.CLIENTE] |
| 188 | menu : MenuOpciones | : Tile | «create» Tile(sigla, titulo, descripcion, codigoCasoUso, color, accion) | Synchronous · new | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [Sesion.rol() == Rol.CLIENTE] |
| 189 | menu : MenuOpciones | menu : MenuOpciones | add(new Tile(…)) | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [Sesion.rol() == Rol.CLIENTE] |
| 190 | : GestionClientePanel | : Sesion | rol() | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] |
| 191 | : Sesion | : GestionClientePanel | Rol | retorno | Boundary try › opt [permite(Modulo.CLIENTES)] |
| 192 | : GestionClientePanel | menu : MenuOpciones | agregar("SE", "Solicitudes de Eliminación", "…", "CLI-003", () -> nav.ir(Rutas.CLI_SOLICITUDES)) | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [Sesion.rol() == Rol.ADMINISTRADOR] |
| 193 | menu : MenuOpciones | : Tile | «create» Tile(sigla, titulo, descripcion, codigoCasoUso, color, accion) | Synchronous · new | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [Sesion.rol() == Rol.ADMINISTRADOR] |
| 194 | menu : MenuOpciones | menu : MenuOpciones | add(new Tile(…)) | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [Sesion.rol() == Rol.ADMINISTRADOR] |
| 195 | : GestionClientePanel | cuerpo : JPanel | add(menu, BorderLayout.CENTER) | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] |
| 196 | : GestionClientePanel | : Componentes | desplazable(cuerpo) | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] |
| 197 | : Componentes | : PanelDesplazable | «create» PanelDesplazable(contenido) | Synchronous · new | Boundary try › opt [permite(Modulo.CLIENTES)] |
| 198 | : PanelDesplazable | : PanelDesplazable | add(contenido, BorderLayout.NORTH) | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] |
| 199 | : Componentes | desplazamientoMenu : JScrollPane | «create» JScrollPane(new PanelDesplazable(contenido)) | Synchronous · new | Boundary try › opt [permite(Modulo.CLIENTES)] |
| 200 | : Componentes | : GestionClientePanel | desplazamientoMenu: JScrollPane | retorno | Boundary try › opt [permite(Modulo.CLIENTES)] |
| 201 | : GestionClientePanel | : GestionClientePanel | getContenido() | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] |
| 202 | : GestionClientePanel | contenido : JPanel | add(Componentes.desplazable(cuerpo), BorderLayout.CENTER) | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] |
| 203 | panelAplicacion : PanelAplicacion | nav : Navegador | registrar(Rutas.CLIENTES, new GestionClientePanel(nav)) | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] |
| 204 | nav : Navegador | : GestionClientePanel | setRuta(ruta) | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] |
| 205 | nav : Navegador | contenedor : JPanel | add(vista, ruta) | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] |
| 206 | panelAplicacion : PanelAplicacion | : ModificarPerfilClientePanel | «create» ModificarPerfilClientePanel(nav) | Synchronous · new | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 207 | : ModificarPerfilClientePanel | : ModificarPerfilClientePanel | Vista(nav, "Modificar Perfil", "CLI-002 · Edite sus datos personales y su modo de pago.", Rutas.CLIENTES) | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 208 | : ModificarPerfilClientePanel | contenido : JPanel | «create» JPanel(new BorderLayout()) | Synchronous · new | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 209 | : ModificarPerfilClientePanel | encabezado : EncabezadoVista | «create» EncabezadoVista(titulo, descripcion, rutaPadre == null ? null : e -> volver()) | Synchronous · new | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 210 | encabezado : EncabezadoVista | textos : JPanel | «create» JPanel() | Synchronous · new | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 211 | encabezado : EncabezadoVista | volver : Boton | «create» Boton("← Volver", Boton.Variante.FANTASMA, alVolver) | Synchronous · new | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] › opt [alVolver != null] |
| 212 | encabezado : EncabezadoVista | textos : JPanel | add(volver) | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] › opt [alVolver != null] |
| 213 | encabezado : EncabezadoVista | encabezado : EncabezadoVista | add(textos, BorderLayout.CENTER) | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 214 | : ModificarPerfilClientePanel | : ModificarPerfilClientePanel | add(encabezado, BorderLayout.NORTH) | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 215 | : ModificarPerfilClientePanel | : ModificarPerfilClientePanel | add(contenido, BorderLayout.CENTER) | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 216 | : ModificarPerfilClientePanel | nav : Navegador | servicios() | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 217 | nav : Navegador | : ModificarPerfilClientePanel | servicios: ServiciosPresentacion | retorno | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 218 | : ModificarPerfilClientePanel | servicios : ServiciosConCasosDeUso | modificarPerfilCliente() | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 219 | servicios : ServiciosConCasosDeUso | : ModificarPerfilClientePanel | servicio: PuertoModificarPerfilCliente | retorno | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 220 | : ModificarPerfilClientePanel | nav : Navegador | servicios() | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 221 | nav : Navegador | : ModificarPerfilClientePanel | servicios: ServiciosPresentacion | retorno | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 222 | : ModificarPerfilClientePanel | servicios : ServiciosConCasosDeUso | catalogos() | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 223 | servicios : ServiciosConCasosDeUso | simulados : ServiciosSimulados | catalogos() | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 224 | simulados : ServiciosSimulados | catalogos : AlmacenSimulado | «create» AlmacenSimulado() | Synchronous · new | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 225 | simulados : ServiciosSimulados | servicios : ServiciosConCasosDeUso | PuertoCatalogos | retorno | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 226 | servicios : ServiciosConCasosDeUso | : ModificarPerfilClientePanel | catalogos: PuertoCatalogos | retorno | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 227 | : ModificarPerfilClientePanel | formulario : FormularioPerfil | «create» FormularioPerfil(FormularioPerfil.Modo.EDICION_CLIENTE, nav.servicios().catalogos()) | Synchronous · new | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 228 | formulario : FormularioPerfil | identificacion : CampoTexto | «create» CampoTexto("Ej. 1020304050") | Synchronous · new | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 229 | formulario : FormularioPerfil | nombre : CampoTexto | «create» CampoTexto("Nombres y apellidos / razón social") | Synchronous · new | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 230 | formulario : FormularioPerfil | telefono : CampoTexto | «create» CampoTexto("Ej. 3104567890") | Synchronous · new | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 231 | formulario : FormularioPerfil | correo : CampoTexto | «create» CampoTexto("nombre@dominio.com") | Synchronous · new | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 232 | formulario : FormularioPerfil | direccion : CampoTexto | «create» CampoTexto("Calle / Carrera, número") | Synchronous · new | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 233 | formulario : FormularioPerfil | ciudad : CampoTexto | «create» CampoTexto("Ciudad") | Synchronous · new | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 234 | formulario : FormularioPerfil | departamento : CampoTexto | «create» CampoTexto("Departamento") | Synchronous · new | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 235 | formulario : FormularioPerfil | pais : CampoTexto | «create» CampoTexto("País") | Synchronous · new | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 236 | formulario : FormularioPerfil | codigoPostal : CampoTexto | «create» CampoTexto("Código postal") | Synchronous · new | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 237 | formulario : FormularioPerfil | usuario : CampoTexto | «create» CampoTexto("Usuario o nickname") | Synchronous · new | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 238 | formulario : FormularioPerfil | codigoEmpleado : CampoTexto | «create» CampoTexto("EMP-000") | Synchronous · new | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 239 | formulario : FormularioPerfil | codigoDistribuidor : CampoTexto | «create» CampoTexto("DIS-000") | Synchronous · new | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 240 | formulario : FormularioPerfil | actualizarTarjeta : JCheckBox | «create» JCheckBox("Registrar una nueva tarjeta de crédito como modo de pago") | Synchronous · new | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 241 | formulario : FormularioPerfil | numeroTarjeta : CampoTexto | «create» CampoTexto("Número de la tarjeta") | Synchronous · new | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 242 | formulario : FormularioPerfil | titular : CampoTexto | «create» CampoTexto("Como aparece en la tarjeta") | Synchronous · new | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 243 | formulario : FormularioPerfil | cvv : CampoClave | «create» CampoClave("CVV") | Synchronous · new | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 244 | formulario : FormularioPerfil | catalogos : AlmacenSimulado | tiposIdentificacion() | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 245 | catalogos : AlmacenSimulado | formulario : FormularioPerfil | List<TipoIdentificacion> | retorno | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 246 | formulario : FormularioPerfil | : Componentes | combo(almacen.tiposIdentificacion().toArray(new TipoIdentificacion[0])) | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 247 | : Componentes | tipoId : JComboBox | «create» JComboBox(valores) | Synchronous · new | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 248 | : Componentes | formulario : FormularioPerfil | tipoId: JComboBox<TipoIdentificacion> | retorno | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 249 | formulario : FormularioPerfil | catalogos : AlmacenSimulado | areas() | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 250 | catalogos : AlmacenSimulado | formulario : FormularioPerfil | List<AreaEmpleado> | retorno | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 251 | formulario : FormularioPerfil | : Componentes | combo(almacen.areas().toArray(new AreaEmpleado[0])) | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 252 | : Componentes | area : JComboBox | «create» JComboBox(valores) | Synchronous · new | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 253 | : Componentes | formulario : FormularioPerfil | area: JComboBox<AreaEmpleado> | retorno | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 254 | formulario : FormularioPerfil | catalogos : AlmacenSimulado | niveles() | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 255 | catalogos : AlmacenSimulado | formulario : FormularioPerfil | List<NivelSoporte> | retorno | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 256 | formulario : FormularioPerfil | : Componentes | combo(almacen.niveles().toArray(new NivelSoporte[0])) | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 257 | : Componentes | nivel : JComboBox | «create» JComboBox(valores) | Synchronous · new | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 258 | : Componentes | formulario : FormularioPerfil | nivel: JComboBox<NivelSoporte> | retorno | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 259 | formulario : FormularioPerfil | catalogos : AlmacenSimulado | planes() | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 260 | catalogos : AlmacenSimulado | formulario : FormularioPerfil | List<PlanHosting> | retorno | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 261 | formulario : FormularioPerfil | : Componentes | combo(almacen.planes().toArray(new PlanHosting[0])) | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 262 | : Componentes | plan : JComboBox | «create» JComboBox(valores) | Synchronous · new | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 263 | : Componentes | formulario : FormularioPerfil | plan: JComboBox<PlanHosting> | retorno | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 264 | formulario : FormularioPerfil | catalogos : AlmacenSimulado | periodos() | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 265 | catalogos : AlmacenSimulado | formulario : FormularioPerfil | List<PeriodoPago> | retorno | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 266 | formulario : FormularioPerfil | : Componentes | combo(almacen.periodos().toArray(new PeriodoPago[0])) | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 267 | : Componentes | periodo : JComboBox | «create» JComboBox(valores) | Synchronous · new | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 268 | : Componentes | formulario : FormularioPerfil | periodo: JComboBox<PeriodoPago> | retorno | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 269 | formulario : FormularioPerfil | catalogos : AlmacenSimulado | franquicias() | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 270 | catalogos : AlmacenSimulado | formulario : FormularioPerfil | List<FranquiciaTarjeta> | retorno | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 271 | formulario : FormularioPerfil | : Componentes | combo(almacen.franquicias().toArray(new FranquiciaTarjeta[0])) | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 272 | : Componentes | franquicia : JComboBox | «create» JComboBox(valores) | Synchronous · new | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 273 | : Componentes | formulario : FormularioPerfil | franquicia: JComboBox<FranquiciaTarjeta> | retorno | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 274 | formulario : FormularioPerfil | : Componentes | combo(meses) | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 275 | : Componentes | mes : JComboBox | «create» JComboBox(valores) | Synchronous · new | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 276 | : Componentes | formulario : FormularioPerfil | mes: JComboBox<Integer> | retorno | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 277 | formulario : FormularioPerfil | : Componentes | combo(anios) | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 278 | : Componentes | anio : JComboBox | «create» JComboBox(valores) | Synchronous · new | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 279 | : Componentes | formulario : FormularioPerfil | anio: JComboBox<Integer> | retorno | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 280 | formulario : FormularioPerfil | clave : CampoClave | «create» CampoClave(claveOpcional ? "Dejar vacío para conservar" : temporal ? "Contraseña temporal" : "Mínimo 8 caracteres") | Synchronous · new | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 281 | formulario : FormularioPerfil | confirmacion : CampoClave | «create» CampoClave("Repita la contraseña") | Synchronous · new | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 282 | formulario : FormularioPerfil | tipoId : JComboBox | setSelectedItem(almacen.tiposIdentificacion().get(1)) | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] › opt [modo.esDistribuidor()] |
| 283 | formulario : FormularioPerfil | formulario : FormularioPerfil | construir(claveOpcional, temporal) | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 284 | formulario : FormularioPerfil | f : FormularioBuilder | «create» FormularioBuilder(2) | Synchronous · new | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 285 | f : FormularioBuilder | panel : JPanel | «create» JPanel(new GridBagLayout()) | Synchronous · new | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 286 | formulario : FormularioPerfil | f : FormularioBuilder | seccion("Datos personales", modo.esDistribuidor() ? "Información de la empresa distribuidora" : null) | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 287 | formulario : FormularioPerfil | f : FormularioBuilder | obligatorio("Tipo de identificación", tipoId) | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 288 | f : FormularioBuilder | f : FormularioBuilder | campo(etiqueta, componente, 1, true) | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 289 | f : FormularioBuilder | panel : JPanel | add(componente, c) | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 290 | formulario : FormularioPerfil | f : FormularioBuilder | obligatorio(modo.esDistribuidor() \|\| modo.esCliente() ? "Cédula / NIT" : "Cédula", identificacion) | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 291 | f : FormularioBuilder | f : FormularioBuilder | campo(etiqueta, componente, 1, true) | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 292 | f : FormularioBuilder | panel : JPanel | add(componente, c) | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 293 | formulario : FormularioPerfil | f : FormularioBuilder | campoAncho("Nombre completo", nombre, true) | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 294 | f : FormularioBuilder | f : FormularioBuilder | campo(etiqueta, componente, columnas, requerido) | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 295 | f : FormularioBuilder | panel : JPanel | add(componente, c) | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 296 | formulario : FormularioPerfil | f : FormularioBuilder | obligatorio("ID empleado", codigoEmpleado) | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] › opt [modo.esEmpleado()] |
| 297 | formulario : FormularioPerfil | f : FormularioBuilder | obligatorio("Rol dentro de la empresa", area) | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] › opt [modo.esEmpleado()] |
| 298 | formulario : FormularioPerfil | f : FormularioBuilder | campo("Nivel de soporte (solo área de soporte)", nivel) | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] › opt [modo.esEmpleado()] |
| 299 | formulario : FormularioPerfil | f : FormularioBuilder | espacioVacio() | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] › opt [modo.esEmpleado()] |
| 300 | formulario : FormularioPerfil | area : JComboBox | addActionListener(e -> actualizarNivel()) | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] › opt [modo.esEmpleado()] |
| 301 | formulario : FormularioPerfil | formulario : FormularioPerfil | actualizarNivel() | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] › opt [modo.esEmpleado()] |
| 302 | formulario : FormularioPerfil | f : FormularioBuilder | obligatorio("ID distribuidor", codigoDistribuidor) | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] › opt [modo.esDistribuidor()] |
| 303 | formulario : FormularioPerfil | f : FormularioBuilder | espacioVacio() | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] › opt [modo.esDistribuidor()] |
| 304 | formulario : FormularioPerfil | f : FormularioBuilder | obligatorio("Correo electrónico", correo) | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 305 | f : FormularioBuilder | f : FormularioBuilder | campo(etiqueta, componente, 1, true) | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 306 | f : FormularioBuilder | panel : JPanel | add(componente, c) | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 307 | formulario : FormularioPerfil | f : FormularioBuilder | obligatorio("Número de teléfono", telefono) | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 308 | f : FormularioBuilder | f : FormularioBuilder | campo(etiqueta, componente, 1, true) | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 309 | f : FormularioBuilder | panel : JPanel | add(componente, c) | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 310 | formulario : FormularioPerfil | f : FormularioBuilder | seccion("Ubicación", "Dirección de facturación del cliente") | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] › opt [modo.esCliente()] |
| 311 | formulario : FormularioPerfil | f : FormularioBuilder | campoAncho("Dirección", direccion, true) | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] › opt [modo.esCliente()] |
| 312 | f : FormularioBuilder | f : FormularioBuilder | campo(etiqueta, componente, columnas, requerido) | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] › opt [modo.esCliente()] |
| 313 | f : FormularioBuilder | panel : JPanel | add(componente, c) | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] › opt [modo.esCliente()] |
| 314 | formulario : FormularioPerfil | f : FormularioBuilder | obligatorio("Ciudad", ciudad) | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] › opt [modo.esCliente()] |
| 315 | f : FormularioBuilder | f : FormularioBuilder | campo(etiqueta, componente, 1, true) | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] › opt [modo.esCliente()] |
| 316 | f : FormularioBuilder | panel : JPanel | add(componente, c) | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] › opt [modo.esCliente()] |
| 317 | formulario : FormularioPerfil | f : FormularioBuilder | campo("Departamento", departamento) | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] › opt [modo.esCliente()] |
| 318 | f : FormularioBuilder | panel : JPanel | add(componente, c) | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] › opt [modo.esCliente()] |
| 319 | formulario : FormularioPerfil | f : FormularioBuilder | campo("País", pais) | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] › opt [modo.esCliente()] |
| 320 | f : FormularioBuilder | panel : JPanel | add(componente, c) | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] › opt [modo.esCliente()] |
| 321 | formulario : FormularioPerfil | f : FormularioBuilder | campo("Código postal", codigoPostal) | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] › opt [modo.esCliente()] |
| 322 | f : FormularioBuilder | panel : JPanel | add(componente, c) | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] › opt [modo.esCliente()] |
| 323 | formulario : FormularioPerfil | pais : CampoTexto | setText("Colombia") | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] › opt [modo.esCliente()] |
| 324 | formulario : FormularioPerfil | f : FormularioBuilder | seccion("Credenciales de acceso", temporal ? "…" : claveOpcional ? "…" : null) | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 325 | formulario : FormularioPerfil | f : FormularioBuilder | obligatorio("Usuario / Nickname", usuario) | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 326 | f : FormularioBuilder | f : FormularioBuilder | campo(etiqueta, componente, 1, true) | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 327 | f : FormularioBuilder | panel : JPanel | add(componente, c) | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 328 | formulario : FormularioPerfil | f : FormularioBuilder | campo("Contraseña temporal", fila, 1, true) | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] › alt [temporal] |
| 329 | formulario : FormularioPerfil | f : FormularioBuilder | campo(claveOpcional ? "Nueva contraseña" : "Contraseña", clave, 1, !claveOpcional) | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] › alt [else] |
| 330 | f : FormularioBuilder | panel : JPanel | add(componente, c) | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] › alt [else] |
| 331 | formulario : FormularioPerfil | f : FormularioBuilder | campo("Confirmar contraseña", confirmacion, 1, !claveOpcional) | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 332 | f : FormularioBuilder | panel : JPanel | add(componente, c) | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 333 | formulario : FormularioPerfil | f : FormularioBuilder | seccion("Servicio de hosting", "Tipo de paquete a comprar y plan de pago") | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] › opt [modo.esCliente()] |
| 334 | formulario : FormularioPerfil | f : FormularioBuilder | obligatorio("Tipo de paquete", plan) | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] › opt [modo.esCliente()] |
| 335 | f : FormularioBuilder | f : FormularioBuilder | campo(etiqueta, componente, 1, true) | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] › opt [modo.esCliente()] |
| 336 | f : FormularioBuilder | panel : JPanel | add(componente, c) | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] › opt [modo.esCliente()] |
| 337 | formulario : FormularioPerfil | f : FormularioBuilder | obligatorio("Plan de pago", periodo) | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] › opt [modo.esCliente()] |
| 338 | f : FormularioBuilder | f : FormularioBuilder | campo(etiqueta, componente, 1, true) | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] › opt [modo.esCliente()] |
| 339 | f : FormularioBuilder | panel : JPanel | add(componente, c) | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] › opt [modo.esCliente()] |
| 340 | formulario : FormularioPerfil | plan : JComboBox | addActionListener(e -> actualizarCosto()) | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] › opt [modo.esCliente()] |
| 341 | formulario : FormularioPerfil | periodo : JComboBox | addActionListener(e -> actualizarCosto()) | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] › opt [modo.esCliente()] |
| 342 | formulario : FormularioPerfil | formulario : FormularioPerfil | actualizarCosto() | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] › opt [modo.esCliente()] |
| 343 | formulario : FormularioPerfil | plan : JComboBox | getSelectedItem() | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] › opt [modo.esCliente()] |
| 344 | formulario : FormularioPerfil | periodo : JComboBox | getSelectedItem() | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] › opt [modo.esCliente()] |
| 345 | formulario : FormularioPerfil | f : FormularioBuilder | seccion("Modo de pago", "Tarjeta de crédito VISA, MASTERCARD o DINERS") | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] › opt [modo.esCliente()] |
| 346 | formulario : FormularioPerfil | actualizarTarjeta : JCheckBox | addActionListener(e -> habilitarTarjeta(actualizarTarjeta.isSelected())) | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] › opt [modo.esCliente()] › opt [modo == Modo.EDICION_CLIENTE] |
| 347 | formulario : FormularioPerfil | f : FormularioBuilder | componente(actualizarTarjeta) | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] › opt [modo.esCliente()] › opt [modo == Modo.EDICION_CLIENTE] |
| 348 | formulario : FormularioPerfil | f : FormularioBuilder | obligatorio("Franquicia", franquicia) | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] › opt [modo.esCliente()] |
| 349 | f : FormularioBuilder | f : FormularioBuilder | campo(etiqueta, componente, 1, true) | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] › opt [modo.esCliente()] |
| 350 | f : FormularioBuilder | panel : JPanel | add(componente, c) | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] › opt [modo.esCliente()] |
| 351 | formulario : FormularioPerfil | f : FormularioBuilder | obligatorio("Número de tarjeta", numeroTarjeta) | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] › opt [modo.esCliente()] |
| 352 | f : FormularioBuilder | f : FormularioBuilder | campo(etiqueta, componente, 1, true) | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] › opt [modo.esCliente()] |
| 353 | f : FormularioBuilder | panel : JPanel | add(componente, c) | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] › opt [modo.esCliente()] |
| 354 | formulario : FormularioPerfil | f : FormularioBuilder | campoAncho("Nombre del titular", titular, true) | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] › opt [modo.esCliente()] |
| 355 | f : FormularioBuilder | f : FormularioBuilder | campo(etiqueta, componente, columnas, requerido) | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] › opt [modo.esCliente()] |
| 356 | f : FormularioBuilder | panel : JPanel | add(componente, c) | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] › opt [modo.esCliente()] |
| 357 | formulario : FormularioPerfil | venc : JPanel | «create» JPanel(new java.awt.GridLayout(1, 2, 8, 0)) | Synchronous · new | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] › opt [modo.esCliente()] |
| 358 | formulario : FormularioPerfil | venc : JPanel | add(mes) | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] › opt [modo.esCliente()] |
| 359 | formulario : FormularioPerfil | venc : JPanel | add(anio) | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] › opt [modo.esCliente()] |
| 360 | formulario : FormularioPerfil | f : FormularioBuilder | campo("Vencimiento (mes / año)", venc, 1, true) | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] › opt [modo.esCliente()] |
| 361 | f : FormularioBuilder | panel : JPanel | add(componente, c) | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] › opt [modo.esCliente()] |
| 362 | formulario : FormularioPerfil | f : FormularioBuilder | campo("Código de seguridad", cvv, 1, true) | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] › opt [modo.esCliente()] |
| 363 | f : FormularioBuilder | panel : JPanel | add(componente, c) | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] › opt [modo.esCliente()] |
| 364 | formulario : FormularioPerfil | formulario : FormularioPerfil | habilitarTarjeta(modo == Modo.REGISTRO_CLIENTE) | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] › opt [modo.esCliente()] |
| 365 | formulario : FormularioPerfil | franquicia : JComboBox | setEnabled(activo) | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] › opt [modo.esCliente()] › loop [c : new JComponent[]{franquicia, numeroTarjeta, titular, mes, anio, cvv}] |
| 366 | formulario : FormularioPerfil | numeroTarjeta : CampoTexto | setEnabled(activo) | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] › opt [modo.esCliente()] › loop [c : new JComponent[]{franquicia, numeroTarjeta, titular, mes, anio, cvv}] |
| 367 | formulario : FormularioPerfil | titular : CampoTexto | setEnabled(activo) | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] › opt [modo.esCliente()] › loop [c : new JComponent[]{franquicia, numeroTarjeta, titular, mes, anio, cvv}] |
| 368 | formulario : FormularioPerfil | mes : JComboBox | setEnabled(activo) | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] › opt [modo.esCliente()] › loop [c : new JComponent[]{franquicia, numeroTarjeta, titular, mes, anio, cvv}] |
| 369 | formulario : FormularioPerfil | anio : JComboBox | setEnabled(activo) | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] › opt [modo.esCliente()] › loop [c : new JComponent[]{franquicia, numeroTarjeta, titular, mes, anio, cvv}] |
| 370 | formulario : FormularioPerfil | cvv : CampoClave | setEnabled(activo) | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] › opt [modo.esCliente()] › loop [c : new JComponent[]{franquicia, numeroTarjeta, titular, mes, anio, cvv}] |
| 371 | formulario : FormularioPerfil | f : FormularioBuilder | construir() | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 372 | f : FormularioBuilder | formulario : FormularioPerfil | panel: JPanel | retorno | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 373 | formulario : FormularioPerfil | formulario : FormularioPerfil | add(f.construir(), BorderLayout.CENTER) | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 374 | : ModificarPerfilClientePanel | tarjeta : PanelTarjeta | «create» PanelTarjeta(new BorderLayout()) | Synchronous · new | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 375 | : ModificarPerfilClientePanel | tarjeta : PanelTarjeta | add(formulario, BorderLayout.CENTER) | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 376 | : ModificarPerfilClientePanel | : Componentes | desplazable(tarjeta) | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 377 | : Componentes | : PanelDesplazable | «create» PanelDesplazable(contenido) | Synchronous · new | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 378 | : PanelDesplazable | : PanelDesplazable | add(contenido, BorderLayout.NORTH) | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 379 | : Componentes | desplazamiento : JScrollPane | «create» JScrollPane(new PanelDesplazable(contenido)) | Synchronous · new | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 380 | : Componentes | : ModificarPerfilClientePanel | desplazamiento: JScrollPane | retorno | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 381 | : ModificarPerfilClientePanel | : ModificarPerfilClientePanel | getContenido() | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 382 | : ModificarPerfilClientePanel | contenido : JPanel | add(desplazamiento, BorderLayout.CENTER) | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 383 | : ModificarPerfilClientePanel | : Boton | «create» Boton("Cancelar", Boton.Variante.SECUNDARIO, e -> volver()) | Synchronous · new | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 384 | : ModificarPerfilClientePanel | : Boton | «create» Boton("Guardar", Boton.Variante.PRIMARIO, e -> guardar()) | Synchronous · new | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 385 | : ModificarPerfilClientePanel | : Componentes | barraAcciones(new Boton("Cancelar", …), new Boton("Guardar", …)) | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 386 | : Componentes | : Componentes | filaBotones(FlowLayout.RIGHT, botones) | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 387 | : Componentes | p : JPanel | «create» JPanel(new FlowLayout(alineacion, 10, 0)) | Synchronous · new | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 388 | : Componentes | p : JPanel | add(b) | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] › loop [b : botones] |
| 389 | : Componentes | p : JPanel | add(b) | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] › loop [b : botones] |
| 390 | : Componentes | : Componentes | p: JPanel | retorno | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 391 | : Componentes | : ModificarPerfilClientePanel | JPanel | retorno | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 392 | : ModificarPerfilClientePanel | : ModificarPerfilClientePanel | getContenido() | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 393 | : ModificarPerfilClientePanel | contenido : JPanel | add(Componentes.barraAcciones(…), BorderLayout.SOUTH) | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 394 | panelAplicacion : PanelAplicacion | nav : Navegador | registrar(Rutas.CLI_MODIFICAR, new ModificarPerfilClientePanel(nav)) | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 395 | nav : Navegador | : ModificarPerfilClientePanel | setRuta(ruta) | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 396 | nav : Navegador | contenedor : JPanel | add(vista, ruta) | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 397 | panelAplicacion : PanelAplicacion | : OrdenarEliminacionPanel | «create» OrdenarEliminacionPanel(nav) | Synchronous · new | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 398 | panelAplicacion : PanelAplicacion | nav : Navegador | registrar(Rutas.CLI_ORDENAR_ELIMINACION, new OrdenarEliminacionPanel(nav)) | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 399 | nav : Navegador | : OrdenarEliminacionPanel | setRuta(ruta) | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 400 | nav : Navegador | contenedor : JPanel | add(vista, ruta) | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 401 | panelAplicacion : PanelAplicacion | : SolicitudesEliminacionPanel | «create» SolicitudesEliminacionPanel(nav) | Synchronous · new | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.ADMINISTRADOR] |
| 402 | panelAplicacion : PanelAplicacion | nav : Navegador | registrar(Rutas.CLI_SOLICITUDES, new SolicitudesEliminacionPanel(nav)) | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.ADMINISTRADOR] |
| 403 | nav : Navegador | : SolicitudesEliminacionPanel | setRuta(ruta) | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.ADMINISTRADOR] |
| 404 | nav : Navegador | contenedor : JPanel | add(vista, ruta) | Synchronous | Boundary try › opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.ADMINISTRADOR] |
| 405 | panelAplicacion : PanelAplicacion | panelAplicacion : PanelAplicacion | permite(Modulo.EMPLEADOS) | Synchronous | Boundary try |
| 406 | panelAplicacion : PanelAplicacion | : Sesion | permite(m) | Synchronous | Boundary try |
| 407 | : Sesion | panelAplicacion : PanelAplicacion | boolean | retorno | Boundary try |
| 408 | panelAplicacion : PanelAplicacion | : GestionEmpleadosPanel | «create» GestionEmpleadosPanel(nav) | Synchronous · new | Boundary try › opt [permite(Modulo.EMPLEADOS)] |
| 409 | panelAplicacion : PanelAplicacion | nav : Navegador | registrar(Rutas.EMPLEADOS, new GestionEmpleadosPanel(nav)) | Synchronous | Boundary try › opt [permite(Modulo.EMPLEADOS)] |
| 410 | nav : Navegador | : GestionEmpleadosPanel | setRuta(ruta) | Synchronous | Boundary try › opt [permite(Modulo.EMPLEADOS)] |
| 411 | nav : Navegador | contenedor : JPanel | add(vista, ruta) | Synchronous | Boundary try › opt [permite(Modulo.EMPLEADOS)] |
| 412 | panelAplicacion : PanelAplicacion | : CrearEmpleadoPanel | «create» CrearEmpleadoPanel(nav) | Synchronous · new | Boundary try › opt [permite(Modulo.EMPLEADOS)] |
| 413 | panelAplicacion : PanelAplicacion | nav : Navegador | registrar(Rutas.EMP_CREAR, new CrearEmpleadoPanel(nav)) | Synchronous | Boundary try › opt [permite(Modulo.EMPLEADOS)] |
| 414 | nav : Navegador | : CrearEmpleadoPanel | setRuta(ruta) | Synchronous | Boundary try › opt [permite(Modulo.EMPLEADOS)] |
| 415 | nav : Navegador | contenedor : JPanel | add(vista, ruta) | Synchronous | Boundary try › opt [permite(Modulo.EMPLEADOS)] |
| 416 | panelAplicacion : PanelAplicacion | : ModificarEmpleadoPanel | «create» ModificarEmpleadoPanel(nav) | Synchronous · new | Boundary try › opt [permite(Modulo.EMPLEADOS)] |
| 417 | panelAplicacion : PanelAplicacion | nav : Navegador | registrar(Rutas.EMP_MODIFICAR, new ModificarEmpleadoPanel(nav)) | Synchronous | Boundary try › opt [permite(Modulo.EMPLEADOS)] |
| 418 | nav : Navegador | : ModificarEmpleadoPanel | setRuta(ruta) | Synchronous | Boundary try › opt [permite(Modulo.EMPLEADOS)] |
| 419 | nav : Navegador | contenedor : JPanel | add(vista, ruta) | Synchronous | Boundary try › opt [permite(Modulo.EMPLEADOS)] |
| 420 | panelAplicacion : PanelAplicacion | : EliminarEmpleadoPanel | «create» EliminarEmpleadoPanel(nav) | Synchronous · new | Boundary try › opt [permite(Modulo.EMPLEADOS)] |
| 421 | panelAplicacion : PanelAplicacion | nav : Navegador | registrar(Rutas.EMP_ELIMINAR, new EliminarEmpleadoPanel(nav)) | Synchronous | Boundary try › opt [permite(Modulo.EMPLEADOS)] |
| 422 | nav : Navegador | : EliminarEmpleadoPanel | setRuta(ruta) | Synchronous | Boundary try › opt [permite(Modulo.EMPLEADOS)] |
| 423 | nav : Navegador | contenedor : JPanel | add(vista, ruta) | Synchronous | Boundary try › opt [permite(Modulo.EMPLEADOS)] |
| 424 | panelAplicacion : PanelAplicacion | panelAplicacion : PanelAplicacion | permite(Modulo.DISTRIBUIDORES) | Synchronous | Boundary try |
| 425 | panelAplicacion : PanelAplicacion | : Sesion | permite(m) | Synchronous | Boundary try |
| 426 | : Sesion | panelAplicacion : PanelAplicacion | boolean | retorno | Boundary try |
| 427 | panelAplicacion : PanelAplicacion | : GestionDistribuidoresPanel | «create» GestionDistribuidoresPanel(nav) | Synchronous · new | Boundary try › opt [permite(Modulo.DISTRIBUIDORES)] |
| 428 | panelAplicacion : PanelAplicacion | nav : Navegador | registrar(Rutas.DISTRIBUIDORES, new GestionDistribuidoresPanel(nav)) | Synchronous | Boundary try › opt [permite(Modulo.DISTRIBUIDORES)] |
| 429 | nav : Navegador | : GestionDistribuidoresPanel | setRuta(ruta) | Synchronous | Boundary try › opt [permite(Modulo.DISTRIBUIDORES)] |
| 430 | nav : Navegador | contenedor : JPanel | add(vista, ruta) | Synchronous | Boundary try › opt [permite(Modulo.DISTRIBUIDORES)] |
| 431 | panelAplicacion : PanelAplicacion | : CrearDistribuidorPanel | «create» CrearDistribuidorPanel(nav) | Synchronous · new | Boundary try › opt [permite(Modulo.DISTRIBUIDORES)] |
| 432 | panelAplicacion : PanelAplicacion | nav : Navegador | registrar(Rutas.DIST_CREAR, new CrearDistribuidorPanel(nav)) | Synchronous | Boundary try › opt [permite(Modulo.DISTRIBUIDORES)] |
| 433 | nav : Navegador | : CrearDistribuidorPanel | setRuta(ruta) | Synchronous | Boundary try › opt [permite(Modulo.DISTRIBUIDORES)] |
| 434 | nav : Navegador | contenedor : JPanel | add(vista, ruta) | Synchronous | Boundary try › opt [permite(Modulo.DISTRIBUIDORES)] |
| 435 | panelAplicacion : PanelAplicacion | : ModificarDistribuidorPanel | «create» ModificarDistribuidorPanel(nav) | Synchronous · new | Boundary try › opt [permite(Modulo.DISTRIBUIDORES)] |
| 436 | panelAplicacion : PanelAplicacion | nav : Navegador | registrar(Rutas.DIST_MODIFICAR, new ModificarDistribuidorPanel(nav)) | Synchronous | Boundary try › opt [permite(Modulo.DISTRIBUIDORES)] |
| 437 | nav : Navegador | : ModificarDistribuidorPanel | setRuta(ruta) | Synchronous | Boundary try › opt [permite(Modulo.DISTRIBUIDORES)] |
| 438 | nav : Navegador | contenedor : JPanel | add(vista, ruta) | Synchronous | Boundary try › opt [permite(Modulo.DISTRIBUIDORES)] |
| 439 | panelAplicacion : PanelAplicacion | : EliminarDistribuidorPanel | «create» EliminarDistribuidorPanel(nav) | Synchronous · new | Boundary try › opt [permite(Modulo.DISTRIBUIDORES)] |
| 440 | panelAplicacion : PanelAplicacion | nav : Navegador | registrar(Rutas.DIST_ELIMINAR, new EliminarDistribuidorPanel(nav)) | Synchronous | Boundary try › opt [permite(Modulo.DISTRIBUIDORES)] |
| 441 | nav : Navegador | : EliminarDistribuidorPanel | setRuta(ruta) | Synchronous | Boundary try › opt [permite(Modulo.DISTRIBUIDORES)] |
| 442 | nav : Navegador | contenedor : JPanel | add(vista, ruta) | Synchronous | Boundary try › opt [permite(Modulo.DISTRIBUIDORES)] |
| 443 | panelAplicacion : PanelAplicacion | : GenerarChequePanel | «create» GenerarChequePanel(nav) | Synchronous · new | Boundary try › opt [permite(Modulo.DISTRIBUIDORES)] |
| 444 | panelAplicacion : PanelAplicacion | nav : Navegador | registrar(Rutas.DIST_CHEQUES, new GenerarChequePanel(nav)) | Synchronous | Boundary try › opt [permite(Modulo.DISTRIBUIDORES)] |
| 445 | nav : Navegador | : GenerarChequePanel | setRuta(ruta) | Synchronous | Boundary try › opt [permite(Modulo.DISTRIBUIDORES)] |
| 446 | nav : Navegador | contenedor : JPanel | add(vista, ruta) | Synchronous | Boundary try › opt [permite(Modulo.DISTRIBUIDORES)] |
| 447 | panelAplicacion : PanelAplicacion | panelAplicacion : PanelAplicacion | permite(Modulo.CONSULTAS) | Synchronous | Boundary try |
| 448 | panelAplicacion : PanelAplicacion | : Sesion | permite(m) | Synchronous | Boundary try |
| 449 | : Sesion | panelAplicacion : PanelAplicacion | boolean | retorno | Boundary try |
| 450 | panelAplicacion : PanelAplicacion | : GestionConsultasPanel | «create» GestionConsultasPanel(nav) | Synchronous · new | Boundary try › opt [permite(Modulo.CONSULTAS)] |
| 451 | panelAplicacion : PanelAplicacion | nav : Navegador | registrar(Rutas.CONSULTAS, new GestionConsultasPanel(nav)) | Synchronous | Boundary try › opt [permite(Modulo.CONSULTAS)] |
| 452 | nav : Navegador | : GestionConsultasPanel | setRuta(ruta) | Synchronous | Boundary try › opt [permite(Modulo.CONSULTAS)] |
| 453 | nav : Navegador | contenedor : JPanel | add(vista, ruta) | Synchronous | Boundary try › opt [permite(Modulo.CONSULTAS)] |
| 454 | panelAplicacion : PanelAplicacion | : ConsultarClientePanel | «create» ConsultarClientePanel(nav) | Synchronous · new | Boundary try › opt [permite(Modulo.CONSULTAS)] |
| 455 | panelAplicacion : PanelAplicacion | nav : Navegador | registrar(Rutas.CONS_CLIENTES, new ConsultarClientePanel(nav)) | Synchronous | Boundary try › opt [permite(Modulo.CONSULTAS)] |
| 456 | nav : Navegador | : ConsultarClientePanel | setRuta(ruta) | Synchronous | Boundary try › opt [permite(Modulo.CONSULTAS)] |
| 457 | nav : Navegador | contenedor : JPanel | add(vista, ruta) | Synchronous | Boundary try › opt [permite(Modulo.CONSULTAS)] |
| 458 | panelAplicacion : PanelAplicacion | : ConsultarDistribuidorPanel | «create» ConsultarDistribuidorPanel(nav) | Synchronous · new | Boundary try › opt [permite(Modulo.CONSULTAS)] |
| 459 | panelAplicacion : PanelAplicacion | nav : Navegador | registrar(Rutas.CONS_DISTRIBUIDORES, new ConsultarDistribuidorPanel(nav)) | Synchronous | Boundary try › opt [permite(Modulo.CONSULTAS)] |
| 460 | nav : Navegador | : ConsultarDistribuidorPanel | setRuta(ruta) | Synchronous | Boundary try › opt [permite(Modulo.CONSULTAS)] |
| 461 | nav : Navegador | contenedor : JPanel | add(vista, ruta) | Synchronous | Boundary try › opt [permite(Modulo.CONSULTAS)] |
| 462 | panelAplicacion : PanelAplicacion | : ConsultarEmpleadoPanel | «create» ConsultarEmpleadoPanel(nav) | Synchronous · new | Boundary try › opt [permite(Modulo.CONSULTAS)] |
| 463 | panelAplicacion : PanelAplicacion | nav : Navegador | registrar(Rutas.CONS_EMPLEADOS, new ConsultarEmpleadoPanel(nav)) | Synchronous | Boundary try › opt [permite(Modulo.CONSULTAS)] |
| 464 | nav : Navegador | : ConsultarEmpleadoPanel | setRuta(ruta) | Synchronous | Boundary try › opt [permite(Modulo.CONSULTAS)] |
| 465 | nav : Navegador | contenedor : JPanel | add(vista, ruta) | Synchronous | Boundary try › opt [permite(Modulo.CONSULTAS)] |
| 466 | panelAplicacion : PanelAplicacion | panelAplicacion : PanelAplicacion | permite(Modulo.PAGOS) | Synchronous | Boundary try |
| 467 | panelAplicacion : PanelAplicacion | : Sesion | permite(m) | Synchronous | Boundary try |
| 468 | : Sesion | panelAplicacion : PanelAplicacion | boolean | retorno | Boundary try |
| 469 | panelAplicacion : PanelAplicacion | : GestionPagosPanel | «create» GestionPagosPanel(nav) | Synchronous · new | Boundary try › opt [permite(Modulo.PAGOS)] |
| 470 | panelAplicacion : PanelAplicacion | nav : Navegador | registrar(Rutas.PAGOS, new GestionPagosPanel(nav)) | Synchronous | Boundary try › opt [permite(Modulo.PAGOS)] |
| 471 | nav : Navegador | : GestionPagosPanel | setRuta(ruta) | Synchronous | Boundary try › opt [permite(Modulo.PAGOS)] |
| 472 | nav : Navegador | contenedor : JPanel | add(vista, ruta) | Synchronous | Boundary try › opt [permite(Modulo.PAGOS)] |
| 473 | panelAplicacion : PanelAplicacion | : CargarPagoPanel | «create» CargarPagoPanel(nav) | Synchronous · new | Boundary try › opt [permite(Modulo.PAGOS)] |
| 474 | panelAplicacion : PanelAplicacion | nav : Navegador | registrar(Rutas.PAG_CARGAR, new CargarPagoPanel(nav)) | Synchronous | Boundary try › opt [permite(Modulo.PAGOS)] |
| 475 | nav : Navegador | : CargarPagoPanel | setRuta(ruta) | Synchronous | Boundary try › opt [permite(Modulo.PAGOS)] |
| 476 | nav : Navegador | contenedor : JPanel | add(vista, ruta) | Synchronous | Boundary try › opt [permite(Modulo.PAGOS)] |
| 477 | panelAplicacion : PanelAplicacion | : HistorialCobrosPanel | «create» HistorialCobrosPanel(nav) | Synchronous · new | Boundary try › opt [permite(Modulo.PAGOS)] |
| 478 | panelAplicacion : PanelAplicacion | nav : Navegador | registrar(Rutas.PAG_HISTORIAL, new HistorialCobrosPanel(nav)) | Synchronous | Boundary try › opt [permite(Modulo.PAGOS)] |
| 479 | nav : Navegador | : HistorialCobrosPanel | setRuta(ruta) | Synchronous | Boundary try › opt [permite(Modulo.PAGOS)] |
| 480 | nav : Navegador | contenedor : JPanel | add(vista, ruta) | Synchronous | Boundary try › opt [permite(Modulo.PAGOS)] |
| 481 | panelAplicacion : PanelAplicacion | panelAplicacion : PanelAplicacion | permite(Modulo.DOMINIOS) | Synchronous | Boundary try |
| 482 | panelAplicacion : PanelAplicacion | : Sesion | permite(m) | Synchronous | Boundary try |
| 483 | : Sesion | panelAplicacion : PanelAplicacion | boolean | retorno | Boundary try |
| 484 | panelAplicacion : PanelAplicacion | : GestionDominiosPanel | «create» GestionDominiosPanel(nav) | Synchronous · new | Boundary try › opt [permite(Modulo.DOMINIOS)] |
| 485 | panelAplicacion : PanelAplicacion | nav : Navegador | registrar(Rutas.DOMINIOS, new GestionDominiosPanel(nav)) | Synchronous | Boundary try › opt [permite(Modulo.DOMINIOS)] |
| 486 | nav : Navegador | : GestionDominiosPanel | setRuta(ruta) | Synchronous | Boundary try › opt [permite(Modulo.DOMINIOS)] |
| 487 | nav : Navegador | contenedor : JPanel | add(vista, ruta) | Synchronous | Boundary try › opt [permite(Modulo.DOMINIOS)] |
| 488 | panelAplicacion : PanelAplicacion | : SolicitarRegistroDominioPanel | «create» SolicitarRegistroDominioPanel(nav) | Synchronous · new | Boundary try › opt [permite(Modulo.DOMINIOS)] |
| 489 | panelAplicacion : PanelAplicacion | nav : Navegador | registrar(Rutas.DOM_REGISTRO, new SolicitarRegistroDominioPanel(nav)) | Synchronous | Boundary try › opt [permite(Modulo.DOMINIOS)] |
| 490 | nav : Navegador | : SolicitarRegistroDominioPanel | setRuta(ruta) | Synchronous | Boundary try › opt [permite(Modulo.DOMINIOS)] |
| 491 | nav : Navegador | contenedor : JPanel | add(vista, ruta) | Synchronous | Boundary try › opt [permite(Modulo.DOMINIOS)] |
| 492 | panelAplicacion : PanelAplicacion | : TransferirDominioPanel | «create» TransferirDominioPanel(nav) | Synchronous · new | Boundary try › opt [permite(Modulo.DOMINIOS)] |
| 493 | panelAplicacion : PanelAplicacion | nav : Navegador | registrar(Rutas.DOM_TRANSFERIR, new TransferirDominioPanel(nav)) | Synchronous | Boundary try › opt [permite(Modulo.DOMINIOS)] |
| 494 | nav : Navegador | : TransferirDominioPanel | setRuta(ruta) | Synchronous | Boundary try › opt [permite(Modulo.DOMINIOS)] |
| 495 | nav : Navegador | contenedor : JPanel | add(vista, ruta) | Synchronous | Boundary try › opt [permite(Modulo.DOMINIOS)] |
| 496 | panelAplicacion : PanelAplicacion | : SolicitudesDominioPanel | «create» SolicitudesDominioPanel(nav) | Synchronous · new | Boundary try › opt [permite(Modulo.DOMINIOS)] |
| 497 | panelAplicacion : PanelAplicacion | nav : Navegador | registrar(Rutas.DOM_SOLICITUDES, new SolicitudesDominioPanel(nav)) | Synchronous | Boundary try › opt [permite(Modulo.DOMINIOS)] |
| 498 | nav : Navegador | : SolicitudesDominioPanel | setRuta(ruta) | Synchronous | Boundary try › opt [permite(Modulo.DOMINIOS)] |
| 499 | nav : Navegador | contenedor : JPanel | add(vista, ruta) | Synchronous | Boundary try › opt [permite(Modulo.DOMINIOS)] |
| 500 | panelAplicacion : PanelAplicacion | panelAplicacion : PanelAplicacion | permite(Modulo.SOPORTE) | Synchronous | Boundary try |
| 501 | panelAplicacion : PanelAplicacion | : Sesion | permite(m) | Synchronous | Boundary try |
| 502 | : Sesion | panelAplicacion : PanelAplicacion | boolean | retorno | Boundary try |
| 503 | panelAplicacion : PanelAplicacion | : GestionSoportePanel | «create» GestionSoportePanel(nav) | Synchronous · new | Boundary try › opt [permite(Modulo.SOPORTE)] |
| 504 | panelAplicacion : PanelAplicacion | nav : Navegador | registrar(Rutas.SOPORTE, new GestionSoportePanel(nav)) | Synchronous | Boundary try › opt [permite(Modulo.SOPORTE)] |
| 505 | nav : Navegador | : GestionSoportePanel | setRuta(ruta) | Synchronous | Boundary try › opt [permite(Modulo.SOPORTE)] |
| 506 | nav : Navegador | contenedor : JPanel | add(vista, ruta) | Synchronous | Boundary try › opt [permite(Modulo.SOPORTE)] |
| 507 | panelAplicacion : PanelAplicacion | : GenerarTicketPanel | «create» GenerarTicketPanel(nav) | Synchronous · new | Boundary try › opt [permite(Modulo.SOPORTE)] › alt [rol == Rol.CLIENTE] |
| 508 | panelAplicacion : PanelAplicacion | nav : Navegador | registrar(Rutas.TCK_GENERAR, new GenerarTicketPanel(nav)) | Synchronous | Boundary try › opt [permite(Modulo.SOPORTE)] › alt [rol == Rol.CLIENTE] |
| 509 | nav : Navegador | : GenerarTicketPanel | setRuta(ruta) | Synchronous | Boundary try › opt [permite(Modulo.SOPORTE)] › alt [rol == Rol.CLIENTE] |
| 510 | nav : Navegador | contenedor : JPanel | add(vista, ruta) | Synchronous | Boundary try › opt [permite(Modulo.SOPORTE)] › alt [rol == Rol.CLIENTE] |
| 511 | panelAplicacion : PanelAplicacion | : MisTicketsPanel | «create» MisTicketsPanel(nav) | Synchronous · new | Boundary try › opt [permite(Modulo.SOPORTE)] › alt [rol == Rol.CLIENTE] |
| 512 | panelAplicacion : PanelAplicacion | nav : Navegador | registrar(Rutas.TCK_MIS_TICKETS, new MisTicketsPanel(nav)) | Synchronous | Boundary try › opt [permite(Modulo.SOPORTE)] › alt [rol == Rol.CLIENTE] |
| 513 | nav : Navegador | : MisTicketsPanel | setRuta(ruta) | Synchronous | Boundary try › opt [permite(Modulo.SOPORTE)] › alt [rol == Rol.CLIENTE] |
| 514 | nav : Navegador | contenedor : JPanel | add(vista, ruta) | Synchronous | Boundary try › opt [permite(Modulo.SOPORTE)] › alt [rol == Rol.CLIENTE] |
| 515 | panelAplicacion : PanelAplicacion | : ConsultarTicketsPanel | «create» ConsultarTicketsPanel(nav) | Synchronous · new | Boundary try › opt [permite(Modulo.SOPORTE)] › alt [else] |
| 516 | panelAplicacion : PanelAplicacion | nav : Navegador | registrar(Rutas.TCK_CONSULTAR, new ConsultarTicketsPanel(nav)) | Synchronous | Boundary try › opt [permite(Modulo.SOPORTE)] › alt [else] |
| 517 | nav : Navegador | : ConsultarTicketsPanel | setRuta(ruta) | Synchronous | Boundary try › opt [permite(Modulo.SOPORTE)] › alt [else] |
| 518 | nav : Navegador | contenedor : JPanel | add(vista, ruta) | Synchronous | Boundary try › opt [permite(Modulo.SOPORTE)] › alt [else] |
| 519 | panelAplicacion : PanelAplicacion | panelAplicacion : PanelAplicacion | permite(Modulo.MIGRACION) | Synchronous | Boundary try |
| 520 | panelAplicacion : PanelAplicacion | : Sesion | permite(m) | Synchronous | Boundary try |
| 521 | : Sesion | panelAplicacion : PanelAplicacion | boolean | retorno | Boundary try |
| 522 | panelAplicacion : PanelAplicacion | : GestionMigracionPanel | «create» GestionMigracionPanel(nav) | Synchronous · new | Boundary try › opt [permite(Modulo.MIGRACION)] |
| 523 | panelAplicacion : PanelAplicacion | nav : Navegador | registrar(Rutas.MIGRACION, new GestionMigracionPanel(nav)) | Synchronous | Boundary try › opt [permite(Modulo.MIGRACION)] |
| 524 | nav : Navegador | : GestionMigracionPanel | setRuta(ruta) | Synchronous | Boundary try › opt [permite(Modulo.MIGRACION)] |
| 525 | nav : Navegador | contenedor : JPanel | add(vista, ruta) | Synchronous | Boundary try › opt [permite(Modulo.MIGRACION)] |
| 526 | panelAplicacion : PanelAplicacion | : MigrarDatosPanel | «create» MigrarDatosPanel(nav) | Synchronous · new | Boundary try › opt [permite(Modulo.MIGRACION)] |
| 527 | panelAplicacion : PanelAplicacion | nav : Navegador | registrar(Rutas.MIG_MIGRAR, new MigrarDatosPanel(nav)) | Synchronous | Boundary try › opt [permite(Modulo.MIGRACION)] |
| 528 | nav : Navegador | : MigrarDatosPanel | setRuta(ruta) | Synchronous | Boundary try › opt [permite(Modulo.MIGRACION)] |
| 529 | nav : Navegador | contenedor : JPanel | add(vista, ruta) | Synchronous | Boundary try › opt [permite(Modulo.MIGRACION)] |
| 530 | panelAplicacion : PanelAplicacion | : VerificarDatosPanel | «create» VerificarDatosPanel(nav) | Synchronous · new | Boundary try › opt [permite(Modulo.MIGRACION)] |
| 531 | panelAplicacion : PanelAplicacion | nav : Navegador | registrar(Rutas.MIG_VERIFICAR, new VerificarDatosPanel(nav)) | Synchronous | Boundary try › opt [permite(Modulo.MIGRACION)] |
| 532 | nav : Navegador | : VerificarDatosPanel | setRuta(ruta) | Synchronous | Boundary try › opt [permite(Modulo.MIGRACION)] |
| 533 | nav : Navegador | contenedor : JPanel | add(vista, ruta) | Synchronous | Boundary try › opt [permite(Modulo.MIGRACION)] |
| 534 | panelAplicacion : PanelAplicacion | : BarraLateral | «create» BarraLateral(nav, this::cerrarSesion) | Synchronous · new | Boundary try |
| 535 | : BarraLateral | : BarraLateral | super(new BorderLayout()) | Synchronous | Boundary try |
| 536 | : BarraLateral | arriba : JPanel | «create» JPanel() | Synchronous · new | Boundary try |
| 537 | : BarraLateral | : Sesion | permite(m) | Synchronous | Boundary try › loop [m : Modulo.values()] |
| 538 | : Sesion | : BarraLateral | boolean | retorno | Boundary try › loop [m : Modulo.values()] |
| 539 | : BarraLateral | e : ElementoMenu | «create» ElementoMenu(m, () -> nav.ir(Rutas.rutaDe(m))) | Synchronous · new | Boundary try › loop [m : Modulo.values()] › opt [Sesion.permite(m)] |
| 540 | : BarraLateral | arriba : JPanel | add(e) | Synchronous | Boundary try › loop [m : Modulo.values()] › opt [Sesion.permite(m)] |
| 541 | : BarraLateral | : BarraLateral | add(arriba, BorderLayout.NORTH) | Synchronous | Boundary try |
| 542 | : BarraLateral | abajo : JPanel | «create» JPanel(new BorderLayout(0, 10)) | Synchronous · new | Boundary try |
| 543 | : BarraLateral | : Sesion | persona() | Synchronous | Boundary try |
| 544 | : BarraLateral | : Persona | getNombreCompleto() | Synchronous | Boundary try |
| 545 | : BarraLateral | : Sesion | usuario() | Synchronous | Boundary try |
| 546 | : BarraLateral | u : Usuario | getNombreUsuario() | Synchronous | Boundary try |
| 547 | : BarraLateral | : Sesion | rol() | Synchronous | Boundary try |
| 548 | : BarraLateral | : Rol | getEtiqueta() | Synchronous | Boundary try |
| 549 | : BarraLateral | salir : JButton | «create» JButton("Cerrar sesión") | Synchronous · new | Boundary try |
| 550 | : BarraLateral | salir : JButton | addActionListener(e -> alCerrarSesion.run()) | Synchronous | Boundary try |
| 551 | : BarraLateral | abajo : JPanel | add(salir, BorderLayout.SOUTH) | Synchronous | Boundary try |
| 552 | : BarraLateral | : BarraLateral | add(abajo, BorderLayout.SOUTH) | Synchronous | Boundary try |
| 553 | : BarraLateral | nav : Navegador | alCambiar(v -> marcar(Rutas.moduloDe(v.getRuta()))) | Synchronous | Boundary try |
| 554 | panelAplicacion : PanelAplicacion | panelAplicacion : PanelAplicacion | add(new BarraLateral(nav, this::cerrarSesion), BorderLayout.WEST) | Synchronous | Boundary try |
| 555 | panelAplicacion : PanelAplicacion | centro : JPanel | «create» JPanel(new BorderLayout()) | Synchronous · new | Boundary try |
| 556 | panelAplicacion : PanelAplicacion | : BarraSuperior | «create» BarraSuperior(nav) | Synchronous · new | Boundary try |
| 557 | : BarraSuperior | : BarraSuperior | super(new BorderLayout()) | Synchronous | Boundary try |
| 558 | : BarraSuperior | : Sesion | rol() | Synchronous | Boundary try |
| 559 | : BarraSuperior | : Rol | getEtiqueta() | Synchronous | Boundary try |
| 560 | : BarraSuperior | : Sesion | persona() | Synchronous | Boundary try |
| 561 | : BarraSuperior | : Persona | getNombreCompleto() | Synchronous | Boundary try |
| 562 | : BarraSuperior | nav : Navegador | alCambiar(v -> { … migas.setText(…) }) | Synchronous | Boundary try |
| 563 | panelAplicacion : PanelAplicacion | centro : JPanel | add(new BarraSuperior(nav), BorderLayout.NORTH) | Synchronous | Boundary try |
| 564 | panelAplicacion : PanelAplicacion | nav : Navegador | getContenedor() | Synchronous | Boundary try |
| 565 | nav : Navegador | panelAplicacion : PanelAplicacion | contenedor: JPanel | retorno | Boundary try |
| 566 | panelAplicacion : PanelAplicacion | centro : JPanel | add(nav.getContenedor(), BorderLayout.CENTER) | Synchronous | Boundary try |
| 567 | panelAplicacion : PanelAplicacion | panelAplicacion : PanelAplicacion | add(centro, BorderLayout.CENTER) | Synchronous | Boundary try |
| 568 | panelAplicacion : PanelAplicacion | nav : Navegador | ir(Rutas.INICIO) | Synchronous | Boundary try |
| 569 | nav : Navegador | : PanelInicio | alMostrar() | Synchronous | Boundary try |
| 570 | : PanelInicio | : Sesion | rol() | Synchronous | Boundary try |
| 571 | : PanelInicio | : Sesion | persona() | Synchronous | Boundary try |
| 572 | nav : Navegador | nav : Navegador | tarjetas.show(contenedor, ruta) | Synchronous | Boundary try |
| 573 | nav : Navegador | : BarraLateral | marcar(Rutas.moduloDe(v.getRuta())) | Synchronous | Boundary try › loop [o : oyentes] |
| 574 | : BarraLateral | e : ElementoMenu | setActivo(m == activo) | Synchronous | Boundary try › loop [o : oyentes] › loop [(m, e) : elementos] |
| 575 | nav : Navegador | : BarraSuperior | migas.setText(…) | Synchronous | Boundary try › loop [o : oyentes] |
| 576 | ventana : VentanaPrincipal | contenedor : JPanel | add(panelAplicacion, TARJETA_APLICACION) | Synchronous | Boundary try |
| 577 | ventana : VentanaPrincipal | ventana : VentanaPrincipal | raiz.show(contenedor, TARJETA_APLICACION) | Synchronous | Boundary try |
| 578 | ventana : VentanaPrincipal | contenedor : JPanel | revalidate() | Synchronous | Boundary try |
| 579 | ventana : VentanaPrincipal | : Sesion | persona() | Synchronous | Boundary try |
| 580 | : Sesion | ventana : VentanaPrincipal | Persona | retorno | Boundary try |
| 581 | ventana : VentanaPrincipal | : Persona | getNombreCompleto() | Synchronous | Boundary try |
| 582 | ventana : VentanaPrincipal | : Sesion | rol() | Synchronous | Boundary try |
| 583 | : Sesion | ventana : VentanaPrincipal | Rol | retorno | Boundary try |
| 584 | ventana : VentanaPrincipal | : Rol | getEtiqueta() | Synchronous | Boundary try |
| 585 | ventana : VentanaPrincipal | ventana : VentanaPrincipal | setTitle("ChibchaWeb · " + Sesion.persona().getNombreCompleto() + " (" + Sesion.rol().getEtiqueta() + ")") | Synchronous | Boundary try |
| 586 | login : IniciarSesionPanel | clave : CampoClave | setText("") | Synchronous | alt [catch (ExcepcionNegocio ex) FE-1] |
| 587 | login : IniciarSesionPanel | clave : CampoClave | marcarError(true) | Synchronous | alt [catch (ExcepcionNegocio ex) FE-1] |
| 588 | login : IniciarSesionPanel | ex : ExcepcionNegocio | getMessage() | Synchronous | alt [catch (ExcepcionNegocio ex) FE-1] |
| 589 | login : IniciarSesionPanel | : Mensajes | error(this, "Credenciales inválidas", ex.getMessage()) | Synchronous | alt [catch (ExcepcionNegocio ex) FE-1] |
| 590 | login : IniciarSesionPanel | ex : ExcepcionBaseDatos | getMessage() | Synchronous | alt [catch (ExcepcionBaseDatos ex) FE-2] |
| 591 | login : IniciarSesionPanel | : Mensajes | errorBaseDatos(this, ex.getMessage()) | Synchronous | alt [catch (ExcepcionBaseDatos ex) FE-2] |

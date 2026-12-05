<!-- Generado por scripts/generar_qea_v17.py. NO EDITAR A MANO. -->

# Cambios de Nuevo_Modelado_and-CL_05_12_2026_v17.qea respecto de Nuevo_Modelado_and-CL_01_12_2026_v16.qea

Plan de cambios del 05/12/2026 (puntos 1 a 6 y sección 8) con las decisiones D1 = Iterator «fuera de alcance» sobre Venta/Distribuidor, D2 = Servicio + nombre del CU, D3 = tres interfaces de consulta y D4 = conservar con «fuera de alcance» lo que no está en el contrato.

## 1.7 Diagramas

- «Casos de Uso - interactores» se rehace como «Capa de Servicios - interfaces por caso de uso»; nuevos «Capa de Servicios - dependencias de las implementaciones» y «Apoyo de casos de uso»; «Consultas - Proxy de proteccion» muestra las tres interfaces; «3. Diagrama General Unificado» incluye la capa nueva.

## 1. Capa de Servicios

- ServicioComisiones, ServicioMigracion y sus interfaces pasan al paquete «Fuera de alcance (DIST-005…007, MIG)» con el estereotipo «fuera de alcance» (D4), con sus dos diagramas.
- Sesion pasa al Modelo de Dominio (Acceso y Seguridad), donde está en el código.
- Paquete «Casos de Uso (interactores)» renombrado a «Capa de Servicios – Casos de Uso»; las clases de apoyo (RegistroEnCurso, VerificacionEnCurso, EnsambladorPersona, AplicadorDatosPerfil, LectorParametros, CatalogosPerfil, Candidata, DatosSolicitudes, ResumenesTicket) van al subpaquete «Apoyo de casos de uso».
- Se borran los subpaquetes «Servicios de Aplicacion» y «Validacion de Perfiles» con sus diagramas: IServicioAutenticacion, IServicioConsultas, IServicioDominios, IServicioPagos, IServicioPerfilCliente, IServicioPerfilDistribuidor, IServicioPerfilEmpleado, IServicioSoporte, IServicioVerificacionTarjeta, IValidadorPerfil, ServicioAutenticacion, ServicioDominios, ServicioPagos, ServicioPerfil, ServicioPerfilCliente, ServicioPerfilDistribuidor, ServicioPerfilEmpleado, ServicioSoporte, ServicioVerificacionTarjeta, ValidadorPerfil (con ellos sus valores etiquetados Orquesta).
- ACC-001: interfaz CargarInterfaz (cargarInterfaz) implementada por ServicioCargarInterfaz (antes CargarInterfaz).
- ACC-002: interfaz IniciarSesion (iniciarSesion) implementada por ServicioIniciarSesion (antes IniciarSesion).
- ACC-003: interfaz RecuperarContrasena (solicitarRecuperacion, restablecerCredencial) implementada por ServicioRecuperarContrasena (fusiona SolicitarRecuperacion, RestablecerCredencial).
- ACC-004: interfaz CrearPerfil (validarRegistro, crearPerfilCliente) implementada por ServicioCrearPerfil (fusiona ValidarRegistroCliente, CrearPerfilCliente).
- ACC-005: interfaz ValidarDatos (validarDatos, verificarTarjeta) implementada por ServicioValidarDatos (fusiona ValidarDatos, VerificarTarjeta).
- ACC-006: interfaz RealizarAutenticacionEnDosPasos (enviarCodigo, verificarCodigo) implementada por ServicioAutenticacionEnDosPasos (fusiona EnviarCodigoVerificacion, VerificarCodigo).
- CLI-002: interfaz ModificarPerfilCliente (modificarPerfilCliente) implementada por ServicioModificarPerfilCliente (antes ModificarPerfilCliente).
- CLI-003: interfaz EliminarPerfilCliente (listarSolicitudes, eliminarPerfilCliente) implementada por ServicioEliminarPerfilCliente (fusiona ListarSolicitudesEliminacion, EliminarPerfilCliente).
- CLI-004: interfaz OrdenarEliminacionPerfilCliente (ordenarEliminacion) implementada por ServicioOrdenarEliminacionPerfilCliente (antes OrdenarEliminacionPerfil).
- EMP-002: interfaz CrearPerfilEmpleado (crearPerfilEmpleado) implementada por ServicioCrearPerfilEmpleado (antes CrearPerfilEmpleado).
- EMP-003: interfaz ModificarPerfilEmpleado (modificarPerfilEmpleado) implementada por ServicioModificarPerfilEmpleado (antes ModificarPerfilEmpleado).
- EMP-004: interfaz EliminarPerfilEmpleado (eliminarPerfilEmpleado) implementada por ServicioEliminarPerfilEmpleado (antes EliminarPerfilEmpleado).
- DIST-002: interfaz CrearPerfilDistribuidor (crearPerfilDistribuidor) implementada por ServicioCrearPerfilDistribuidor (antes CrearPerfilDistribuidor).
- DIST-003: interfaz ModificarPerfilDistribuidor (modificarPerfilDistribuidor) implementada por ServicioModificarPerfilDistribuidor (antes ModificarPerfilDistribuidor).
- DIST-004: interfaz EliminarPerfilDistribuidor (eliminarPerfilDistribuidor) implementada por ServicioEliminarPerfilDistribuidor (antes EliminarPerfilDistribuidor).
- DOM-002: interfaz SolicitarRegistroDominio (validarSolicitud, solicitarRegistro) implementada por ServicioSolicitarRegistroDominio (fusiona ValidarSolicitudDominio, SolicitarRegistroDominio).
- PAG-002: interfaz CargarPagoATarjetaDeCredito (listarPagadores, cargarPago) implementada por ServicioCargarPago (fusiona ListarPagadores, CargarPago).
- TCK-002: interfaz GenerarTicket (generarTicket) implementada por ServicioGenerarTicket (antes GenerarTicket).
- TCK-003: interfaz ConsultarTickets (consultarTickets) implementada por ServicioConsultarTickets (antes ConsultarTickets).
- TCK-004: interfaz EscalarTicket (escalarTicket) implementada por ServicioEscalarTicket (antes EscalarTicket).
- TCK-005: interfaz ResolverTicket (tomarTicket, resolverTicket) implementada por ServicioResolverTicket (fusiona AtenderTicket, ResolverTicket).
- CONS-002…004: interfaces ConsultarCliente, ConsultarDistribuidor y ConsultarEmpleado (Subject). ServicioConsultas y ProxyAutorizacionConsultas las implementan; IServicioConsultas se borra; cada interfaz tiene alcanceClientes/alcanceDistribuidores/alcanceEmpleados(sesion); el Proxy guarda una ServicioConsultas (servicioReal); operaciones y atributos sincronizados con el código; sin valores Orquesta.
- Los atributos y parámetros de los controladores (CargarInterfazControlador, CrearPerfilControlador, IniciarSesionControlador, ModificarPerfilClienteControlador, RecuperarContrasenaControlador, ValidarDatosControlador, VerificacionCorreoControlador) se tipan con la interfaz del caso de uso y tienen una dependencia «use» hacia ella.
- DS-ACC-004, DS-ACC-005 y DS-CLI-002: los 5 Gates «ejecutar» del ref a DS-ACC-005 y sus mensajes pasan a «validarDatos».
- DS ACC-001 Cargar Interfaz: la línea de vida «cargarInterfaz» queda tipada con ServicioCargarInterfaz; sus mensajes «ejecutar» toman el nombre de la operación de la interfaz y los «create» el de la implementación.
- DS ACC-001 Cargar Interfaz: la línea de vida «iniciarSesion» queda tipada con ServicioIniciarSesion; sus mensajes «ejecutar» toman el nombre de la operación de la interfaz y los «create» el de la implementación.
- DS ACC-001 Cargar Interfaz: la línea de vida «verificarTarjeta» queda tipada con ServicioValidarDatos; sus mensajes «ejecutar» toman el nombre de la operación de la interfaz y los «create» el de la implementación.
- DS ACC-001 Cargar Interfaz: la línea de vida «validarEnLaGui» queda tipada con ServicioValidarDatos; sus mensajes «ejecutar» toman el nombre de la operación de la interfaz y los «create» el de la implementación.
- DS ACC-001 Cargar Interfaz: la línea de vida «validarRegistro» queda tipada con ServicioValidarDatos; sus mensajes «ejecutar» toman el nombre de la operación de la interfaz y los «create» el de la implementación.
- DS ACC-001 Cargar Interfaz: la línea de vida «crearPerfil» queda tipada con ServicioCrearPerfil; sus mensajes «ejecutar» toman el nombre de la operación de la interfaz y los «create» el de la implementación.
- DS ACC-001 Cargar Interfaz: la línea de vida «validarRegistroCliente» queda tipada con ServicioCrearPerfil; sus mensajes «ejecutar» toman el nombre de la operación de la interfaz y los «create» el de la implementación.
- DS ACC-001 Cargar Interfaz: la línea de vida «enviarCodigo» queda tipada con ServicioAutenticacionEnDosPasos; sus mensajes «ejecutar» toman el nombre de la operación de la interfaz y los «create» el de la implementación.
- DS ACC-001 Cargar Interfaz: la línea de vida «verificarCodigo» queda tipada con ServicioAutenticacionEnDosPasos; sus mensajes «ejecutar» toman el nombre de la operación de la interfaz y los «create» el de la implementación.
- DS ACC-001 Cargar Interfaz: la línea de vida «solicitarRecuperacion» queda tipada con ServicioRecuperarContrasena; sus mensajes «ejecutar» toman el nombre de la operación de la interfaz y los «create» el de la implementación.
- DS ACC-001 Cargar Interfaz: la línea de vida «restablecerCredencial» queda tipada con ServicioRecuperarContrasena; sus mensajes «ejecutar» toman el nombre de la operación de la interfaz y los «create» el de la implementación.
- DS ACC-001 Cargar Interfaz: la línea de vida «modificarPerfil» queda tipada con ServicioModificarPerfilCliente; sus mensajes «ejecutar» toman el nombre de la operación de la interfaz y los «create» el de la implementación.

## 2. Persistencia

- Se borran los 13 Repository JPA sin código: RepositorioAreasEmpleadoJpa, RepositorioCatalogoJpa, RepositorioCategoriasDistribuidorJpa, RepositorioClientesJpa, RepositorioDistribuidoresJpa, RepositorioEmpleadosJpa, RepositorioFranquiciasJpa, RepositorioModulosJpa, RepositorioNivelesSoporteJpa, RepositorioPeriodosPagoJpa, RepositorioPermisosJpa, RepositorioPlanesHostingJpa, RepositorioTiposIdentificacionJpa.
- RepositorioChequesJpa y RepositorioMigracionJpa se conservan con «fuera de alcance» (D4).
- Se agregan AccesoJpa (leer, escribir, existe), MapeadorJpa (persona, usuario, rol, modulo, parametro, tipo, franquicia, area, nivel, categoria, plan, periodo, solicitud, con el parámetro tipado con la tabla) y EscritorPersonaJpa (nueva, actualizar: los nombres del código; el plan decía escribir) con sus dependencias.
- Dependencias «use» de cada Repository JPA hacia AccesoJpa, MapeadorJpa y EscritorPersonaJpa según el código; RepositoriosCatalogoJpa con «create» hacia las 7 interfaces de catálogo. Las operaciones de los 9 Repository JPA se sincronizan con el código.
- Se borran ConvertidorCifradoTarjeta, ConvertidorEstadoTicket, AttributeConverter «library» y el diagrama «Persistencia - Convertidores JPA» (no existen en el código).

## 3. Tarjeta sin cifrar

- tarjeta_credito.numero_cifrado pasa a numero (sin cifrar); se borra ConvertidorCifradoTarjeta; se corrigen la nota de TarjetaCredito y las del Modelo de Persistencia (ya no hablan de cifrado ni de convertidores; describen AccesoJpa, MapeadorJpa y EscritorPersonaJpa). La contingencia (archivo cifrado, Strategy) no cambia.

## 4. Patrones

- ServicioCargarPago depende de ValidarDatos además de IPasarelaPago (como en el código).
- Adapter de pagos: AdaptadorFranquiciaSimulada (antes PasarelaPagoSimulada, misma línea de vida en los DS) implementa IPasarelaPago y usa SimuladorFranquicia (Adaptee: consultarTarjeta, procesar(numero, montoEnCentavos, cupoEnCentavos), con la lógica simulada); los dos pasan a «Integracion (adaptadores)».
- Adapter de dominios: AdaptadorRegistradorExterno implementa IRegistradorDominios (operaciones del código) y usa ApiRegistradorExterno (consultar, recibirArchivo); los dos pasan a «Integracion (adaptadores)». Client = ServicioCargarPago, ServicioValidarDatos y ServicioSolicitarRegistroDominio.
- Puerto IGeneradorXml (ya existe en el código) agregado; GeneradorXmlSolicitud lo implementa y pasa a «Integracion (adaptadores)».
- Adapter del sistema legado (IFuenteDatosLegado, AdaptadorSistemaLegado, SistemaLegadoChibchaWeb): MIG está fuera del contrato; se conserva con «fuera de alcance» (D4) en vez de borrarlo.
- Strategy de contingencia con los nombres del código: IAlmacenContingencia (guardarCliente, leerPendientes, seleccionarAlgoritmo) implementada por AlmacenContingenciaArchivo(rutaArchivo); IAlgoritmoCifrado (obtenerCodigo, cifrar(textoPlano, clave), descifrar(textoCifrado, clave)); base abstracta CifradoSimetrico y sus 4 ConcreteStrategy (CifradoAesGcm, CifradoChaCha20Poly1305, CifradoBlowfish, CifradoTripleDes); RegistroContingencia serializa el Cliente; dependencia «use» de ServicioCrearPerfil hacia IAlmacenContingencia.
- Iterator (D1): se queda sobre Distribuidor, IteradorVentas e IteradorVentasPorEstado, marcados «fuera de alcance» porque solo los usan DIST-005…007; no se mueve a Pagador.

## 5-6. Diagramas de actividades

- DA-ACC-004: el evento «Error al conectar a la base de datos» pasa por la acción nueva «Guardar datos del cliente en archivo de contingencia cifrado» antes del mensaje de error.
- DA-CONS-002: «Ejecutar consulta» y «Recuperar lista de resultados» se unen en «Consultar clientes según los criterios», dentro de la región interrumpible; su pin de salida listaResultados va directo a «¿Hay algún elemento en la lista?» y se borran el pin y el flujo intermedios.
- DA-CONS-003: «Ejecutar consulta» y «Recuperar lista de resultados» se unen en «Consultar distribuidores según los criterios», dentro de la región interrumpible; su pin de salida listaResultados va directo a «¿Hay algún elemento en la lista?» y se borran el pin y el flujo intermedios.
- DA-CONS-004: «Ejecutar consulta» y «Recuperar lista de resultados» se unen en «Consultar empleados según los criterios», dentro de la región interrumpible; su pin de salida listaResultados va directo a «¿Hay algún elemento en la lista?» y se borran el pin y el flujo intermedios.
- DA-TCK-003: «Ejecutar consulta» y «Recuperar lista de resultados» se unen en «Consultar tickets según los criterios», dentro de la región interrumpible; su pin de salida listaResultados va directo a «¿Hay algún elemento en la lista?» y se borran el pin y el flujo intermedios.
- DA-PAG-002: el listado muestra «Cargar pago y Cancelar»; una sola acción del actor «Seleccionar cliente o distribuidor y seleccionar "Cargar pago"» va directo al formulario de cobro; se borran «Mostrar información de la persona seleccionada…» y «Seleccionar "Cargar pago"» con sus pines; un pin de salida pagador en la selección va al pin de entrada pagador de «Buscar tarjeta segun ID» (se borran los pines y almacenes Cliente/Distribuidor sueltos de esas acciones); nota de RF-16 y RF-17.

## 8. D4

- Se conservan con el estereotipo «fuera de alcance» (no se borran): Venta, ChequeComision, LoteMigracion, RegistroMigrado, EstadoVenta, EstadoMigracion, IRepositorioCheques, IRepositorioMigracion, IteradorVentas, IteradorVentasPorEstado; las tablas venta, cheque_comision, lote_migracion, registro_migrado; RegistroLegado; y los miembros Distribuidor.ventas, Distribuidor.contarVentasActivas, Distribuidor.totalizarVentasActivas, Distribuidor.registrarVenta, Distribuidor.obtenerVentasPorEstado, Distribuidor.crearIterador, CategoriaDistribuidor.aplicarPorcentaje, CategoriaDistribuidor.porcentajeComision, CategoriaDistribuidor.umbralVentas, INotificador.notificarPagoComision.

## 8. P1

- Rol: se borran la asociación y el atributo permisos y removerPermiso(); queda asignaciones.

## 8. P2

- Dependencia «use» Rol ⇢ AlcancePermiso.

## 8. P3

- Se borran los elementos de la v15 sin código: EntidadBase.fechaCreacion, EntidadBase.fechaModificacion, CatalogoBase.descripcion, CatalogoBase.activo, ModuloSistema.icono, SitioWeb.fechaAlta, SitioWeb.dominio, Pagador.removerTarjeta, Pagador.tieneTarjetaVigente, Cliente.buscarDominio, Cliente.removerSitio, Cliente.removerDominio, Dominio.validarFormatoUrl, ParametroSistema.comoDecimal (y la asociación SitioWeb–Dominio). D1 no se eligió, así que tieneTarjetaVigente() también se borra.

## 8. P4

- Notas en EntidadBase y CatalogoBase con los casos de uso que las necesitan.

## 8. P5

- Jerarquía de catálogos: sin cambios; queda la nota de CatalogoBase, por confirmar con el docente.

## 8. P6

- IRepositorioTickets ⇢ CriterioTickets «use»; CriterioBusqueda pasa a Contratos (DTO) con dependencias desde ConsultarCliente, ConsultarDistribuidor y ConsultarEmpleado.

## 8. P7

- Se borran las interfaces sin código IRepositorioCatalogo, IRepositorioPermisos, IRepositorioModulos, IRepositorioClientes, IRepositorioEmpleados, IRepositorioDistribuidores.

## 8. P8

- Operaciones de repositorio que solo estaban en el .qea, borradas: IRepositorioUsuarios.eliminar(), IRepositorioPersonas.buscarPagadores(), IRepositorioCargos.buscarPorPagador(), IRepositorioSolicitudesDominio.buscarPorId(), IRepositorioTickets.buscarCreadosEn(), IRepositorioRoles.listarActivos(), IRepositorioParametros.listarActivos(), IRepositorioTiposIdentificacion.listarActivos(), IRepositorioFranquicias.listarActivos(), IRepositorioPlanesHosting.listarActivos(), IRepositorioPeriodosPago.listarActivos(), IRepositorioAreasEmpleado.listarActivos(), IRepositorioCategoriasDistribuidor.buscarPorCodigo(), IRepositorioNivelesSoporte.buscarPorCodigo(), IRepositorioNivelesSoporte.listarActivos(). Agregadas desde el código: ninguna. Los Repository JPA muestran las operaciones del código (punto 2).

## 8. P9

- Contratos (DTO) regenerados desde modelo/servicios/dto: 21 actualizados (CodigoCargaInterfaz, CodigoCrearPerfil, CodigoInicioSesion, CodigoRecuperacion, CodigoResultadoValidacion, CodigoVerificacionCorreo, CriterioBusqueda, DatosPerfil, DatosSesion, DatosTicket, ModuloHabilitado, ResultadoCargaInterfaz, ResultadoCrearPerfil, ResultadoInicioSesion, ResultadoModificacionPerfil, ResultadoRecuperacion, ResultadoValidacion, ResultadoVerificacionCorreo, ResumenPersona, SolicitudValidacion, TipoPerfil) y 15 agregados (AlcanceConsulta, CodigoSolicitudEliminacion, ConsultaRechazada, CriterioConsultaTickets, DatosSolicitudEliminacion, ListadoPagadores, ListadoTickets, ResultadoCargo, ResultadoEliminacionDistribuidor, ResultadoEliminacionEmpleado, ResultadoSolicitudDominio, ResultadoSolicitudEliminacion, ResultadoTicket, ResumenTicket, TipoConsulta). RespuestaRegistrador (sin código) se borra; RegistroLegado se conserva «fuera de alcance»; ResultadoTransaccion pasa a los puertos. Los puertos (INotificador, IPasarelaPago, IRegistradorDominios, GeneradorCodigo, GeneradorSal, Reloj) quedan con las operaciones del código. Los enum anidados de los Resultado* (p. ej. ResultadoTicket.Codigo) no se modelan aparte.

## 8. P10

- Modelo Relacional con los nombres del código: permiso_grupo → grupo_permiso_hijo (hijo_id, posicion, FK_grupo_permiso_hijo_*), opcion_dominio.solicitud_dominio_id → solicitud_id, area_empleado.rol_asociado_id → rol_id (con sus FK).

## 8. P11

- Columnas agregadas desde las entidades JPA: token_seguridad.intentos_fallidos, solicitud_eliminacion.motivo y asignacion_permiso.id (nueva PK; UQ rol_id + permiso_id). Columnas borradas (no están en el código): usuario.fecha_creacion, usuario.fecha_modificacion, token_seguridad.fecha_creacion, token_seguridad.fecha_modificacion, rol.fecha_creacion, rol.fecha_modificacion, permiso.fecha_creacion, permiso.fecha_modificacion, modulo_sistema.fecha_creacion, modulo_sistema.fecha_modificacion, parametro_sistema.fecha_creacion, parametro_sistema.fecha_modificacion, persona.fecha_creacion, persona.fecha_modificacion, tipo_identificacion.fecha_creacion, tipo_identificacion.fecha_modificacion, tarjeta_credito.fecha_creacion, tarjeta_credito.fecha_modificacion, franquicia_tarjeta.fecha_creacion, franquicia_tarjeta.fecha_modificacion, sitio_web.fecha_creacion, sitio_web.fecha_modificacion, plan_hosting.fecha_creacion, plan_hosting.fecha_modificacion, periodo_pago.fecha_creacion, periodo_pago.fecha_modificacion, dominio.fecha_creacion, dominio.fecha_modificacion, solicitud_eliminacion.fecha_creacion, solicitud_eliminacion.fecha_modificacion, area_empleado.fecha_creacion, area_empleado.fecha_modificacion, categoria_distribuidor.fecha_creacion, categoria_distribuidor.fecha_modificacion, cargo.fecha_creacion, cargo.fecha_modificacion, solicitud_dominio.fecha_creacion, solicitud_dominio.fecha_modificacion, opcion_dominio.fecha_creacion, opcion_dominio.fecha_modificacion, ticket.fecha_modificacion, nivel_soporte.fecha_creacion, nivel_soporte.fecha_modificacion, area_empleado.descripcion, categoria_distribuidor.descripcion, franquicia_tarjeta.descripcion, modulo_sistema.descripcion, nivel_soporte.descripcion, parametro_sistema.descripcion, periodo_pago.descripcion, permiso.descripcion, plan_hosting.descripcion, rol.descripcion, tipo_identificacion.descripcion, modulo_sistema.icono, sitio_web.fecha_alta, sitio_web.dominio_id. tarjeta_credito.numero_cifrado → numero (punto 3). Las tablas fuera de alcance no se tocan.

## 8. P12

- Se borra del modelo la asociación ACC-001–Cliente (no estaba en el diagrama).

## 8. P13

- CLI-001 queda asociado solo a Cliente y CONS-001 a Distribuidor, Empleado y Administrador (se borra Usuario de los dos y los diagramas Clientes y Consultas muestran esos actores).

## 8. P14

- Se borran las asociaciones repetidas actor–caso de uso de TCK-001 (Cliente, Personal Soporte Tecnico) y PAG-001 (Empleado, Distribuidor); queda la que está en el diagrama.

## 8. P15

- DA-ACC-004: la decisión «¿Intentos fallidos < 3?» pasa del carril Actor al carril Sistema.

## 8. P16

- Casos de uso DIST-005, DIST-006, DIST-007, DOM-003, MIG-001, MIG-002, MIG-003 con el estereotipo «fuera de alcance» (no se borran, D4); también sus paquetes de actividades (DOM-003 Transferir Dominio Existente, DIST-007 Clasificar Distribuidor, DIST-006 Calcular Comision de Distribuidor, DIST-005 Generar Cheque a Distribuidor, Migracion de Datos).

## 8. P17

- Se borra la dependencia de paquetes Capa de Servicios → Repositories; queda Capa de Servicios → Modelo de Dominio con una nota. «Capa de Servicios – Casos de Uso» depende de Contratos (DTO) e Integracion Externa (puertos).

## 8. P18

- Vistas generales: «1. Modelo de Dominio» con EstadoEnAtencion, InformeEstructura, AccesoDenegado, CatalogoIncompleto, ErrorAccesoDatos, TransicionNoPermitida y Sesion; «2.» con CriterioTickets, RepositoriosCatalogoJpa y las tres clases JPA nuevas; «3.» con la Capa de Servicios nueva; «Persistencia - Mapeo O-R» con EstadoEnAtencion.

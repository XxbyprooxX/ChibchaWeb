<!-- Generado por scripts/ea_export.py desde Nuevo_Modelado_and-CL_05_12_2026_v17.qea. NO EDITAR A MANO: se regenera desde el modelo. -->


# DS-ACC-005 Validar Datos

- **ID estable:** `DS-ACC-005` · **ea_guid:** `{52A31514-8E73-49B3-B7BA-709A22B9DFD5}`
- **Caso de uso:** CU-ACC-005 Validar Datos

DS-ACC-005: ValidarDatos.ejecutar(solicitud). Lo incluyen ACC-004 (ValidarRegistroCliente y CrearPerfilCliente) y los CU de empleados y distribuidores. Fuente: ValidarDatos.java, EnsambladorPersona.java, VerificarTarjeta.java.

## Lifelines

| # | Lifeline | Tipo | Estereotipo | Clasificador | Nota |
|---|---|---|---|---|---|
| 1 | validarRegistro | Sequence | control | ServicioValidarDatos | ValidarDatos validarRegistro = new ValidarDatos(catalogos, personas, usuarios, verificarTarjeta): ACC-005 incluido por ACC-004 (valida contra PostgreSQL). |
| 2 | ensamblador | Sequence | control | EnsambladorPersona | Campo ensamblador de ValidarDatos (validarRegistro). |
| 3 | solicitud | Sequence | control | SolicitudValidacion | Parámetro de ejecutar(solicitud): record que arma ValidacionMapper.aSolicitud en DS-ACC-004. |
| 4 | d | Sequence | control | DatosPerfil | DatosPerfil de la Capa de Servicios (solicitud.datos()). |
| 5 | r | Sequence | control | ResultadoValidacion | ResultadoValidacion de la Capa de Servicios; cada «create» está en una rama excluyente. |
| 6 | informe | Sequence | entity | InformeEstructura | Value Object que junta los errores de estructura. |
| 7 | tipoIdentificacion | Sequence | entity | TipoIdentificacion | Lo devuelve el Repository de tipos de identificación (EnsambladorPersona.ensamblar); no tiene «create» en este diagrama porque lo ejemplifica el Repository. |
| 8 |  | Sequence | entity | Usuario | Clase Usuario del dominio: métodos estáticos esNombreUsuarioValido y esCredencialSegura. |
| 9 | personas | Sequence |  | PersonasConEspejoGui | IRepositorioPersonas personas = new PersonasConEspejoGui(personasJpa, gui.personas()). |
| 10 | usuarios | Sequence |  | UsuariosEnTransicion | UsuariosEnTransicion usuarios = new UsuariosEnTransicion(usuariosJpa, gui.usuarios(), almacen). |
| 11 | verificarTarjeta | Sequence | control | ServicioValidarDatos | VerificarTarjeta verificarTarjeta = new VerificarTarjeta(franquicia, reloj). |
| 12 | e | Sequence | entity | CatalogoIncompleto | ErrorAccesoDatos o CatalogoIncompleto que atrapa ValidarDatos.ejecutar. |
| 13 | catalogos | Sequence | control | CatalogosPerfil | CatalogosPerfil catalogos (record con los Repository de los catálogos). |
| 14 |  | Sequence |  | IRepositorioTiposIdentificacion | Objeto lambda que devuelve catalogosJpa.tiposIdentificacion() (RepositoriosCatalogoJpa); no tiene clase propia, por eso no tiene «create»: llega como valor de r |
| 15 | cuenta | Sequence | entity | Usuario | Cuenta candidata: new Usuario(null, nombreUsuario). |
| 16 | direccion | Sequence | entity | Direccion | Value Object Direccion de la persona candidata. |
| 17 | cliente | Sequence | entity | Cliente | Persona candidata (rama CLIENTE). |
| 18 |  | Sequence |  | IRepositorioPlanesHosting | Objeto lambda que devuelve catalogosJpa.planes() (RepositoriosCatalogoJpa); no tiene clase propia, por eso no tiene «create»: llega como valor de retorno. |
| 19 |  | Sequence |  | IRepositorioPeriodosPago | Objeto lambda que devuelve catalogosJpa.periodos() (RepositoriosCatalogoJpa); no tiene clase propia, por eso no tiene «create»: llega como valor de retorno. |
| 20 |  | Sequence | entity | SitioWeb | new SitioWeb(null, "", plan.get(), periodo.get(), true). |
| 21 |  | Sequence |  | IRepositorioFranquicias | Objeto lambda que devuelve catalogosJpa.franquicias() (RepositoriosCatalogoJpa); no tiene clase propia, por eso no tiene «create»: llega como valor de retorno. |
| 22 | nueva | Sequence | entity | TarjetaCredito | Tarjeta nueva (tarjetaNueva(d)). |
| 23 | candidata | Sequence | control | Candidata | Record EnsambladorPersona.Candidata; cada «create» está en una rama excluyente. |
| 24 |  | Sequence | entity | FranquiciaTarjeta | Lo devuelve el Repository de franquicias (tarjeta.franquicia()); no tiene «create» en este diagrama porque lo ejemplifica el Repository. |
| 25 | reloj | Sequence |  | RelojDelSistema | RelojDelSistema reloj = new RelojDelSistema(). |
| 26 | franquicia | Sequence |  | AdaptadorFranquiciaSimulada | PasarelaPagoSimulada franquicia = new PasarelaPagoSimulada(). |

## Fragmentos combinados

- **Boundary try**  — ValidarDatos.ejecutar(): try / catch (ErrorAccesoDatos | CatalogoIncompleto e).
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
- **alt** [!candidata.construida()] | [else] — 
- **opt** [d.incluyeCredencial] — 
- **opt** [informe.exigir(…) == true] — 
- **break** [!erroresEstructura.isEmpty()  FE-1] — DA-ACC-005: ¿Estructura de datos válida? = No.
- **opt** [cambiaIdentificacion(existente, d)] — existente == null en ACC-004: siempre cambia.
- **opt** [cambiaCorreo(existente, d)] — 
- **opt** [cambiaUsuario(existente, d)] — 
- **opt** [solicitud.tipo() == TipoPerfil.EMPLEADO && cambiaCodigoEmpleado(existente, d)] — 
- **opt** [solicitud.tipo() == TipoPerfil.DISTRIBUIDOR && cambiaCodigoDistribuidor(existente, d)] — 
- **break** [!registrados.isEmpty()  FE-2] — DA-ACC-005: ¿Datos ya están registrados? = Sí.
- **alt** [esCliente(solicitud) && solicitud.datos().incluyeTarjeta  FP] | [else  FA-1] — DA-ACC-005: ¿Es Cliente? = Sí → ¿Tarjeta válida?
- **alt** [candidata.tarjetaNueva() == null  FE-3] | [else] — 
- **break** [!tarjeta.numeroSoloDigitos()  FE-3] — 
- **break** [!tarjeta.verificarNumeroDigitos()  FE-3] — 
- **break** [!tarjeta.verificarFranquicia()  FE-3] — 
- **break** [!tarjeta.verificarDigitoControl()  FE-3] — 
- **break** [!tarjeta.tieneTitular()  FE-3] — 
- **break** [!tarjeta.tieneMesVencimientoValido()  FE-3] — 
- **break** [!tarjeta.verificarVigencia(reloj.hoy())  FE-3] — 
- **opt** [codigoSeguridad != null] — 
- **break** [!tarjeta.verificarCodigoSeguridad(codigoSeguridad)  FE-3] — 
- **break** [!pasarela.validarTarjeta(tarjeta)  FE-3] — La pasarela es la franquicia simulada (Adapter).
- **break** [!tarjeta.valido()  FE-3] — 
- **opt** [catch (ErrorAccesoDatos | CatalogoIncompleto e)  FE-4] — 

## Mensajes

| # | Desde | Hacia | Mensaje | Tipo | Fragmento(s) |
|---|---|---|---|---|---|
| 1 | gate «validarDatos» del borde del diagrama | validarRegistro : ServicioValidarDatos | validarDatos(solicitud) | Synchronous |  |
| 2 | validarRegistro : ServicioValidarDatos | validarRegistro : ServicioValidarDatos | validar(solicitud) | Synchronous | Boundary try |
| 3 | validarRegistro : ServicioValidarDatos | ensamblador : EnsambladorPersona | ensamblar(solicitud) | Synchronous | Boundary try |
| 4 | ensamblador : EnsambladorPersona | solicitud : SolicitudValidacion | datos() | Synchronous | Boundary try |
| 5 | solicitud : SolicitudValidacion | ensamblador : EnsambladorPersona | d: DatosPerfil | retorno | Boundary try |
| 6 | ensamblador : EnsambladorPersona | solicitud : SolicitudValidacion | idExistente() | Synchronous | Boundary try |
| 7 | ensamblador : EnsambladorPersona | personas : PersonasConEspejoGui | buscarPorId(id) | Synchronous | Boundary try › opt [solicitud.idExistente() presente] |
| 8 | personas : PersonasConEspejoGui | ensamblador : EnsambladorPersona | existente: Persona | retorno | Boundary try › opt [solicitud.idExistente() presente] |
| 9 | ensamblador : EnsambladorPersona | ensamblador : EnsambladorPersona | buscar(d.codigoTipoIdentificacion, catalogos.tiposIdentificacion()::buscarPorCodigo) | Synchronous | Boundary try |
| 10 | ensamblador : EnsambladorPersona | catalogos : CatalogosPerfil | tiposIdentificacion() | Synchronous | Boundary try |
| 11 | ensamblador : EnsambladorPersona | : IRepositorioTiposIdentificacion | buscarPorCodigo(codigo) | Synchronous | Boundary try › opt [codigo != null && !codigo.isBlank()] |
| 12 | : IRepositorioTiposIdentificacion | ensamblador : EnsambladorPersona | tipo: Optional<TipoIdentificacion> | retorno | Boundary try › opt [codigo != null && !codigo.isBlank()] |
| 13 | ensamblador : EnsambladorPersona | cuenta : Usuario | «create» Usuario(null, Objects.requireNonNullElse(d.nombreUsuario, "")) | Synchronous · new | Boundary try |
| 14 | ensamblador : EnsambladorPersona | direccion : Direccion | «create» Direccion(d.direccionLinea, d.direccionCiudad, d.direccionDepartamento, d.direccionPais, d.direccionCodigoPostal) | Synchronous · new | Boundary try |
| 15 | ensamblador : EnsambladorPersona | solicitud : SolicitudValidacion | tipo() | Synchronous | Boundary try |
| 16 | ensamblador : EnsambladorPersona | ensamblador : EnsambladorPersona | cliente(d, id, tipo, direccion, cuenta, existente, errores) | Synchronous | Boundary try › alt [solicitud.tipo() == CLIENTE] |
| 17 | ensamblador : EnsambladorPersona | candidata : Candidata | «create» Candidata(null, existente, null, errores) | Synchronous · new | Boundary try › alt [solicitud.tipo() == CLIENTE] › alt [!errores.isEmpty()] |
| 18 | ensamblador : EnsambladorPersona | cliente : Cliente | «create» Cliente(id, tipo.get(), d.identificacion, d.nombreCompleto, d.correo, d.telefono, direccion, cuenta) | Synchronous · new | Boundary try › alt [solicitud.tipo() == CLIENTE] › alt [else] |
| 19 | ensamblador : EnsambladorPersona | ensamblador : EnsambladorPersona | buscar(d.codigoPlan, catalogos.planes()::buscarPorCodigo) | Synchronous | Boundary try › alt [solicitud.tipo() == CLIENTE] › alt [else] |
| 20 | ensamblador : EnsambladorPersona | catalogos : CatalogosPerfil | planes() | Synchronous | Boundary try › alt [solicitud.tipo() == CLIENTE] › alt [else] |
| 21 | ensamblador : EnsambladorPersona | : IRepositorioPlanesHosting | buscarPorCodigo(codigo) | Synchronous | Boundary try › alt [solicitud.tipo() == CLIENTE] › alt [else] › opt [codigo != null && !codigo.isBlank()] |
| 22 | : IRepositorioPlanesHosting | ensamblador : EnsambladorPersona | plan: Optional<PlanHosting> | retorno | Boundary try › alt [solicitud.tipo() == CLIENTE] › alt [else] › opt [codigo != null && !codigo.isBlank()] |
| 23 | ensamblador : EnsambladorPersona | ensamblador : EnsambladorPersona | buscar(d.codigoPeriodoPago, catalogos.periodos()::buscarPorCodigo) | Synchronous | Boundary try › alt [solicitud.tipo() == CLIENTE] › alt [else] |
| 24 | ensamblador : EnsambladorPersona | catalogos : CatalogosPerfil | periodos() | Synchronous | Boundary try › alt [solicitud.tipo() == CLIENTE] › alt [else] |
| 25 | ensamblador : EnsambladorPersona | : IRepositorioPeriodosPago | buscarPorCodigo(codigo) | Synchronous | Boundary try › alt [solicitud.tipo() == CLIENTE] › alt [else] › opt [codigo != null && !codigo.isBlank()] |
| 26 | : IRepositorioPeriodosPago | ensamblador : EnsambladorPersona | periodo: Optional<PeriodoPago> | retorno | Boundary try › alt [solicitud.tipo() == CLIENTE] › alt [else] › opt [codigo != null && !codigo.isBlank()] |
| 27 | ensamblador : EnsambladorPersona | : SitioWeb | «create» SitioWeb(null, "", plan.get(), periodo.get(), true) | Synchronous · new | Boundary try › alt [solicitud.tipo() == CLIENTE] › alt [else] › opt [plan.isPresent() && periodo.isPresent()] |
| 28 | ensamblador : EnsambladorPersona | cliente : Cliente | agregarSitio(new SitioWeb(…)) | Synchronous | Boundary try › alt [solicitud.tipo() == CLIENTE] › alt [else] › opt [plan.isPresent() && periodo.isPresent()] |
| 29 | ensamblador : EnsambladorPersona | ensamblador : EnsambladorPersona | tarjetaNueva(d) | Synchronous | Boundary try › alt [solicitud.tipo() == CLIENTE] › alt [else] |
| 30 | ensamblador : EnsambladorPersona | ensamblador : EnsambladorPersona | buscar(d.codigoFranquicia, catalogos.franquicias()::buscarPorCodigo) | Synchronous | Boundary try › alt [solicitud.tipo() == CLIENTE] › alt [else] › opt [d.incluyeTarjeta] |
| 31 | ensamblador : EnsambladorPersona | catalogos : CatalogosPerfil | franquicias() | Synchronous | Boundary try › alt [solicitud.tipo() == CLIENTE] › alt [else] › opt [d.incluyeTarjeta] |
| 32 | ensamblador : EnsambladorPersona | : IRepositorioFranquicias | buscarPorCodigo(codigo) | Synchronous | Boundary try › alt [solicitud.tipo() == CLIENTE] › alt [else] › opt [d.incluyeTarjeta] › opt [codigo != null && !codigo.isBlank()] |
| 33 | : IRepositorioFranquicias | ensamblador : EnsambladorPersona | franquicia: Optional<FranquiciaTarjeta> | retorno | Boundary try › alt [solicitud.tipo() == CLIENTE] › alt [else] › opt [d.incluyeTarjeta] › opt [codigo != null && !codigo.isBlank()] |
| 34 | ensamblador : EnsambladorPersona | nueva : TarjetaCredito | «create» TarjetaCredito(null, d.numeroTarjeta, d.nombreTitular, d.mesVencimiento, d.anioVencimiento, f) | Synchronous · new | Boundary try › alt [solicitud.tipo() == CLIENTE] › alt [else] › opt [d.incluyeTarjeta] › opt [franquicia presente] |
| 35 | ensamblador : EnsambladorPersona | ensamblador : EnsambladorPersona | conservarTarjetas(existente, cliente, nueva) | Synchronous | Boundary try › alt [solicitud.tipo() == CLIENTE] › alt [else] |
| 36 | ensamblador : EnsambladorPersona | cliente : Cliente | agregarTarjeta(nueva) | Synchronous | Boundary try › alt [solicitud.tipo() == CLIENTE] › alt [else] › opt [nueva != null] |
| 37 | ensamblador : EnsambladorPersona | candidata : Candidata | «create» Candidata(cliente, existente, nueva, errores) | Synchronous · new | Boundary try › alt [solicitud.tipo() == CLIENTE] › alt [else] |
| 38 | ensamblador : EnsambladorPersona | ensamblador : EnsambladorPersona | empleado(d, id, tipo, direccion, cuenta, existente, errores) | Synchronous | Boundary try › alt [solicitud.tipo() == EMPLEADO] |
| 39 | ensamblador : EnsambladorPersona | ensamblador : EnsambladorPersona | distribuidor(d, id, tipo, direccion, cuenta, existente, errores) | Synchronous | Boundary try › alt [solicitud.tipo() == DISTRIBUIDOR] |
| 40 | ensamblador : EnsambladorPersona | validarRegistro : ServicioValidarDatos | candidata: Candidata | retorno | Boundary try |
| 41 | validarRegistro : ServicioValidarDatos | solicitud : SolicitudValidacion | datos() | Synchronous | Boundary try |
| 42 | validarRegistro : ServicioValidarDatos | validarRegistro : ServicioValidarDatos | verificarEstructura(candidata, solicitud.datos()) | Synchronous | Boundary try |
| 43 | validarRegistro : ServicioValidarDatos | candidata : Candidata | construida() | Synchronous | Boundary try |
| 44 | validarRegistro : ServicioValidarDatos | candidata : Candidata | errores() | Synchronous | Boundary try › alt [!candidata.construida()] |
| 45 | validarRegistro : ServicioValidarDatos | informe : InformeEstructura | «create» InformeEstructura() | Synchronous · new | Boundary try › alt [else] |
| 46 | validarRegistro : ServicioValidarDatos | candidata : Candidata | persona() | Synchronous | Boundary try › alt [else] |
| 47 | candidata : Candidata | validarRegistro : ServicioValidarDatos | cliente: Persona | retorno | Boundary try › alt [else] |
| 48 | validarRegistro : ServicioValidarDatos | cliente : Cliente | verificarEstructura(informe) | Synchronous | Boundary try › alt [else] |
| 49 | cliente : Cliente | cliente : Cliente | tieneCamposObligatorios() | Synchronous | Boundary try › alt [else] |
| 50 | cliente : Cliente | cliente : Cliente | validarIdentificacion() | Synchronous | Boundary try › alt [else] |
| 51 | cliente : Cliente | tipoIdentificacion : TipoIdentificacion | describirFormato() | Synchronous | Boundary try › alt [else] |
| 52 | cliente : Cliente | informe : InformeEstructura | exigir(validarIdentificacion(), "La identificación no cumple el formato de " + …) | Synchronous | Boundary try › alt [else] |
| 53 | cliente : Cliente | cliente : Cliente | validarNombreCompleto() | Synchronous | Boundary try › alt [else] |
| 54 | cliente : Cliente | informe : InformeEstructura | exigir(validarNombreCompleto(), MENSAJE_NOMBRE) | Synchronous | Boundary try › alt [else] |
| 55 | cliente : Cliente | cliente : Cliente | validarFormatoCorreo() | Synchronous | Boundary try › alt [else] |
| 56 | cliente : Cliente | informe : InformeEstructura | exigir(validarFormatoCorreo(), MENSAJE_CORREO) | Synchronous | Boundary try › alt [else] |
| 57 | cliente : Cliente | cliente : Cliente | validarFormatoTelefono() | Synchronous | Boundary try › alt [else] |
| 58 | cliente : Cliente | informe : InformeEstructura | exigir(validarFormatoTelefono(), MENSAJE_TELEFONO) | Synchronous | Boundary try › alt [else] |
| 59 | cliente : Cliente | cliente : Cliente | verificarEstructuraEspecifica(informe) | Synchronous | Boundary try › alt [else] |
| 60 | cliente : Cliente | direccion : Direccion | estaCompleta() | Synchronous | Boundary try › alt [else] |
| 61 | cliente : Cliente | direccion : Direccion | validarCodigoPostal() | Synchronous | Boundary try › alt [else] |
| 62 | cliente : Cliente | informe : InformeEstructura | exigir(direccionValida, MENSAJE_DIRECCION) | Synchronous | Boundary try › alt [else] |
| 63 | cliente : Cliente | informe : InformeEstructura | exigir(!sitiosWeb.isEmpty(), MENSAJE_SITIO) | Synchronous | Boundary try › alt [else] |
| 64 | cliente : Cliente | cliente : Cliente | tieneTarjetas() | Synchronous | Boundary try › alt [else] |
| 65 | cliente : Cliente | informe : InformeEstructura | exigir(tieneTarjetas(), MENSAJE_TARJETA) | Synchronous | Boundary try › alt [else] |
| 66 | cliente : Cliente | validarRegistro : ServicioValidarDatos | boolean | retorno | Boundary try › alt [else] |
| 67 | validarRegistro : ServicioValidarDatos | : Usuario | esNombreUsuarioValido(d.nombreUsuario) | Synchronous | Boundary try › alt [else] |
| 68 | validarRegistro : ServicioValidarDatos | informe : InformeEstructura | exigir(Usuario.esNombreUsuarioValido(d.nombreUsuario), Usuario.MENSAJE_USUARIO) | Synchronous | Boundary try › alt [else] |
| 69 | validarRegistro : ServicioValidarDatos | : Usuario | esCredencialSegura(d.credencial) | Synchronous | Boundary try › alt [else] › opt [d.incluyeCredencial] |
| 70 | validarRegistro : ServicioValidarDatos | informe : InformeEstructura | exigir(Usuario.esCredencialSegura(d.credencial), Usuario.MENSAJE_CLAVE) | Synchronous | Boundary try › alt [else] › opt [d.incluyeCredencial] |
| 71 | validarRegistro : ServicioValidarDatos | informe : InformeEstructura | exigir(d.credencial.equals(d.confirmacionCredencial), Usuario.MENSAJE_CONFIRMACION) | Synchronous | Boundary try › alt [else] › opt [d.incluyeCredencial] › opt [informe.exigir(…) == true] |
| 72 | validarRegistro : ServicioValidarDatos | informe : InformeEstructura | errores() | Synchronous | Boundary try › alt [else] |
| 73 | validarRegistro : ServicioValidarDatos | r : ResultadoValidacion | «create» ResultadoValidacion(CodigoResultadoValidacion.ESTRUCTURA_NO_VALIDA, String.join("\n", erroresEstructura)) | Synchronous · new | Boundary try › break [!erroresEstructura.isEmpty() FE-1] |
| 74 | validarRegistro : ServicioValidarDatos | candidata : Candidata | personaExistente() | Synchronous | Boundary try |
| 75 | validarRegistro : ServicioValidarDatos | validarRegistro : ServicioValidarDatos | verificarNoRegistrado(solicitud, candidata.personaExistente().orElse(null)) | Synchronous | Boundary try |
| 76 | validarRegistro : ServicioValidarDatos | solicitud : SolicitudValidacion | datos() | Synchronous | Boundary try |
| 77 | validarRegistro : ServicioValidarDatos | validarRegistro : ServicioValidarDatos | cambiaIdentificacion(existente, d) | Synchronous | Boundary try |
| 78 | validarRegistro : ServicioValidarDatos | personas : PersonasConEspejoGui | existeIdentificacion(d.codigoTipoIdentificacion, d.identificacion.trim()) | Synchronous | Boundary try › opt [cambiaIdentificacion(existente, d)] |
| 79 | validarRegistro : ServicioValidarDatos | validarRegistro : ServicioValidarDatos | cambiaCorreo(existente, d) | Synchronous | Boundary try |
| 80 | validarRegistro : ServicioValidarDatos | personas : PersonasConEspejoGui | existeCorreo(d.correo.trim()) | Synchronous | Boundary try › opt [cambiaCorreo(existente, d)] |
| 81 | validarRegistro : ServicioValidarDatos | validarRegistro : ServicioValidarDatos | cambiaUsuario(existente, d) | Synchronous | Boundary try |
| 82 | validarRegistro : ServicioValidarDatos | usuarios : UsuariosEnTransicion | existeNombreUsuario(d.nombreUsuario.trim()) | Synchronous | Boundary try › opt [cambiaUsuario(existente, d)] |
| 83 | validarRegistro : ServicioValidarDatos | solicitud : SolicitudValidacion | tipo() | Synchronous | Boundary try |
| 84 | validarRegistro : ServicioValidarDatos | personas : PersonasConEspejoGui | existeCodigoEmpleado(d.codigoEmpleado.trim()) | Synchronous | Boundary try › opt [solicitud.tipo() == TipoPerfil.EMPLEADO && cambiaCodigoEmpleado(existente, d)] |
| 85 | validarRegistro : ServicioValidarDatos | personas : PersonasConEspejoGui | existeCodigoDistribuidor(d.codigoDistribuidor.trim()) | Synchronous | Boundary try › opt [solicitud.tipo() == TipoPerfil.DISTRIBUIDOR && cambiaCodigoDistribuidor(existente, d)] |
| 86 | validarRegistro : ServicioValidarDatos | r : ResultadoValidacion | «create» ResultadoValidacion(CodigoResultadoValidacion.DATOS_YA_REGISTRADOS, "Ya existe un perfil registrado con: " + …) | Synchronous · new | Boundary try › break [!registrados.isEmpty() FE-2] |
| 87 | validarRegistro : ServicioValidarDatos | validarRegistro : ServicioValidarDatos | esCliente(solicitud) | Synchronous | Boundary try |
| 88 | validarRegistro : ServicioValidarDatos | solicitud : SolicitudValidacion | tipo() | Synchronous | Boundary try |
| 89 | validarRegistro : ServicioValidarDatos | validarRegistro : ServicioValidarDatos | verificarTarjetaNueva(candidata, solicitud.datos()) | Synchronous | Boundary try › alt [esCliente(solicitud) && solicitud.datos().incluyeTarjeta FP] |
| 90 | validarRegistro : ServicioValidarDatos | candidata : Candidata | tarjetaNueva() | Synchronous | Boundary try › alt [esCliente(solicitud) && solicitud.datos().incluyeTarjeta FP] |
| 91 | validarRegistro : ServicioValidarDatos | r : ResultadoValidacion | «create» ResultadoValidacion(CodigoResultadoValidacion.TARJETA_NO_VALIDA, MENSAJE_FRANQUICIA) | Synchronous · new | Boundary try › alt [esCliente(solicitud) && solicitud.datos().incluyeTarjeta FP] › alt [candidata.tarjetaNueva() == null FE-3] |
| 92 | validarRegistro : ServicioValidarDatos | verificarTarjeta : ServicioValidarDatos | verificarTarjeta(candidata.tarjetaNueva(), d.codigoSeguridad) | Synchronous | Boundary try › alt [esCliente(solicitud) && solicitud.datos().incluyeTarjeta FP] › alt [else] |
| 93 | verificarTarjeta : ServicioValidarDatos | nueva : TarjetaCredito | franquicia() | Synchronous | Boundary try › alt [esCliente(solicitud) && solicitud.datos().incluyeTarjeta FP] › alt [else] |
| 94 | verificarTarjeta : ServicioValidarDatos | : FranquiciaTarjeta | nombre() | Synchronous | Boundary try › alt [esCliente(solicitud) && solicitud.datos().incluyeTarjeta FP] › alt [else] |
| 95 | verificarTarjeta : ServicioValidarDatos | nueva : TarjetaCredito | numeroSoloDigitos() | Synchronous | Boundary try › alt [esCliente(solicitud) && solicitud.datos().incluyeTarjeta FP] › alt [else] |
| 96 | verificarTarjeta : ServicioValidarDatos | verificarTarjeta : ServicioValidarDatos | rechazo("El número de tarjeta solo debe contener dígitos.") | Synchronous | Boundary try › alt [esCliente(solicitud) && solicitud.datos().incluyeTarjeta FP] › alt [else] › break [!tarjeta.numeroSoloDigitos() FE-3] |
| 97 | verificarTarjeta : ServicioValidarDatos | r : ResultadoValidacion | «create» ResultadoValidacion(CodigoResultadoValidacion.TARJETA_NO_VALIDA, mensaje) | Synchronous · new | Boundary try › alt [esCliente(solicitud) && solicitud.datos().incluyeTarjeta FP] › alt [else] › break [!tarjeta.numeroSoloDigitos() FE-3] |
| 98 | verificarTarjeta : ServicioValidarDatos | nueva : TarjetaCredito | verificarNumeroDigitos() | Synchronous | Boundary try › alt [esCliente(solicitud) && solicitud.datos().incluyeTarjeta FP] › alt [else] |
| 99 | verificarTarjeta : ServicioValidarDatos | verificarTarjeta : ServicioValidarDatos | rechazo("La longitud del número no corresponde a " + nombre + ".") | Synchronous | Boundary try › alt [esCliente(solicitud) && solicitud.datos().incluyeTarjeta FP] › alt [else] › break [!tarjeta.verificarNumeroDigitos() FE-3] |
| 100 | verificarTarjeta : ServicioValidarDatos | r : ResultadoValidacion | «create» ResultadoValidacion(CodigoResultadoValidacion.TARJETA_NO_VALIDA, mensaje) | Synchronous · new | Boundary try › alt [esCliente(solicitud) && solicitud.datos().incluyeTarjeta FP] › alt [else] › break [!tarjeta.verificarNumeroDigitos() FE-3] |
| 101 | verificarTarjeta : ServicioValidarDatos | nueva : TarjetaCredito | verificarFranquicia() | Synchronous | Boundary try › alt [esCliente(solicitud) && solicitud.datos().incluyeTarjeta FP] › alt [else] |
| 102 | verificarTarjeta : ServicioValidarDatos | verificarTarjeta : ServicioValidarDatos | rechazo("El número no corresponde a una tarjeta " + nombre + ".") | Synchronous | Boundary try › alt [esCliente(solicitud) && solicitud.datos().incluyeTarjeta FP] › alt [else] › break [!tarjeta.verificarFranquicia() FE-3] |
| 103 | verificarTarjeta : ServicioValidarDatos | r : ResultadoValidacion | «create» ResultadoValidacion(CodigoResultadoValidacion.TARJETA_NO_VALIDA, mensaje) | Synchronous · new | Boundary try › alt [esCliente(solicitud) && solicitud.datos().incluyeTarjeta FP] › alt [else] › break [!tarjeta.verificarFranquicia() FE-3] |
| 104 | verificarTarjeta : ServicioValidarDatos | nueva : TarjetaCredito | verificarDigitoControl() | Synchronous | Boundary try › alt [esCliente(solicitud) && solicitud.datos().incluyeTarjeta FP] › alt [else] |
| 105 | verificarTarjeta : ServicioValidarDatos | verificarTarjeta : ServicioValidarDatos | rechazo("El número de tarjeta no supera la verificación de dígito de control.") | Synchronous | Boundary try › alt [esCliente(solicitud) && solicitud.datos().incluyeTarjeta FP] › alt [else] › break [!tarjeta.verificarDigitoControl() FE-3] |
| 106 | verificarTarjeta : ServicioValidarDatos | r : ResultadoValidacion | «create» ResultadoValidacion(CodigoResultadoValidacion.TARJETA_NO_VALIDA, mensaje) | Synchronous · new | Boundary try › alt [esCliente(solicitud) && solicitud.datos().incluyeTarjeta FP] › alt [else] › break [!tarjeta.verificarDigitoControl() FE-3] |
| 107 | verificarTarjeta : ServicioValidarDatos | nueva : TarjetaCredito | tieneTitular() | Synchronous | Boundary try › alt [esCliente(solicitud) && solicitud.datos().incluyeTarjeta FP] › alt [else] |
| 108 | verificarTarjeta : ServicioValidarDatos | verificarTarjeta : ServicioValidarDatos | rechazo("Ingrese el nombre del titular de la tarjeta.") | Synchronous | Boundary try › alt [esCliente(solicitud) && solicitud.datos().incluyeTarjeta FP] › alt [else] › break [!tarjeta.tieneTitular() FE-3] |
| 109 | verificarTarjeta : ServicioValidarDatos | r : ResultadoValidacion | «create» ResultadoValidacion(CodigoResultadoValidacion.TARJETA_NO_VALIDA, mensaje) | Synchronous · new | Boundary try › alt [esCliente(solicitud) && solicitud.datos().incluyeTarjeta FP] › alt [else] › break [!tarjeta.tieneTitular() FE-3] |
| 110 | verificarTarjeta : ServicioValidarDatos | nueva : TarjetaCredito | tieneMesVencimientoValido() | Synchronous | Boundary try › alt [esCliente(solicitud) && solicitud.datos().incluyeTarjeta FP] › alt [else] |
| 111 | verificarTarjeta : ServicioValidarDatos | verificarTarjeta : ServicioValidarDatos | rechazo("Mes de vencimiento inválido.") | Synchronous | Boundary try › alt [esCliente(solicitud) && solicitud.datos().incluyeTarjeta FP] › alt [else] › break [!tarjeta.tieneMesVencimientoValido() FE-3] |
| 112 | verificarTarjeta : ServicioValidarDatos | r : ResultadoValidacion | «create» ResultadoValidacion(CodigoResultadoValidacion.TARJETA_NO_VALIDA, mensaje) | Synchronous · new | Boundary try › alt [esCliente(solicitud) && solicitud.datos().incluyeTarjeta FP] › alt [else] › break [!tarjeta.tieneMesVencimientoValido() FE-3] |
| 113 | verificarTarjeta : ServicioValidarDatos | reloj : RelojDelSistema | hoy() | Synchronous | Boundary try › alt [esCliente(solicitud) && solicitud.datos().incluyeTarjeta FP] › alt [else] |
| 114 | verificarTarjeta : ServicioValidarDatos | nueva : TarjetaCredito | verificarVigencia(reloj.hoy()) | Synchronous | Boundary try › alt [esCliente(solicitud) && solicitud.datos().incluyeTarjeta FP] › alt [else] |
| 115 | verificarTarjeta : ServicioValidarDatos | verificarTarjeta : ServicioValidarDatos | rechazo("La tarjeta está vencida.") | Synchronous | Boundary try › alt [esCliente(solicitud) && solicitud.datos().incluyeTarjeta FP] › alt [else] › break [!tarjeta.verificarVigencia(reloj.hoy()) FE-3] |
| 116 | verificarTarjeta : ServicioValidarDatos | r : ResultadoValidacion | «create» ResultadoValidacion(CodigoResultadoValidacion.TARJETA_NO_VALIDA, mensaje) | Synchronous · new | Boundary try › alt [esCliente(solicitud) && solicitud.datos().incluyeTarjeta FP] › alt [else] › break [!tarjeta.verificarVigencia(reloj.hoy()) FE-3] |
| 117 | verificarTarjeta : ServicioValidarDatos | nueva : TarjetaCredito | verificarCodigoSeguridad(codigoSeguridad) | Synchronous | Boundary try › alt [esCliente(solicitud) && solicitud.datos().incluyeTarjeta FP] › alt [else] › opt [codigoSeguridad != null] |
| 118 | verificarTarjeta : ServicioValidarDatos | : FranquiciaTarjeta | longitudCodigoSeguridad() | Synchronous | Boundary try › alt [esCliente(solicitud) && solicitud.datos().incluyeTarjeta FP] › alt [else] › opt [codigoSeguridad != null] › break [!tarjeta.verificarCodigoSeguridad(codigoSeguridad) FE-3] |
| 119 | verificarTarjeta : ServicioValidarDatos | verificarTarjeta : ServicioValidarDatos | rechazo("El código de seguridad debe tener " + … + " dígitos.") | Synchronous | Boundary try › alt [esCliente(solicitud) && solicitud.datos().incluyeTarjeta FP] › alt [else] › opt [codigoSeguridad != null] › break [!tarjeta.verificarCodigoSeguridad(codigoSeguridad) FE-3] |
| 120 | verificarTarjeta : ServicioValidarDatos | r : ResultadoValidacion | «create» ResultadoValidacion(CodigoResultadoValidacion.TARJETA_NO_VALIDA, mensaje) | Synchronous · new | Boundary try › alt [esCliente(solicitud) && solicitud.datos().incluyeTarjeta FP] › alt [else] › opt [codigoSeguridad != null] › break [!tarjeta.verificarCodigoSeguridad(codigoSeguridad) FE-3] |
| 121 | verificarTarjeta : ServicioValidarDatos | franquicia : AdaptadorFranquiciaSimulada | validarTarjeta(tarjeta) | Synchronous | Boundary try › alt [esCliente(solicitud) && solicitud.datos().incluyeTarjeta FP] › alt [else] |
| 122 | franquicia : AdaptadorFranquiciaSimulada | verificarTarjeta : ServicioValidarDatos | boolean | retorno | Boundary try › alt [esCliente(solicitud) && solicitud.datos().incluyeTarjeta FP] › alt [else] |
| 123 | verificarTarjeta : ServicioValidarDatos | verificarTarjeta : ServicioValidarDatos | rechazo(MENSAJE_RECHAZO) | Synchronous | Boundary try › alt [esCliente(solicitud) && solicitud.datos().incluyeTarjeta FP] › alt [else] › break [!pasarela.validarTarjeta(tarjeta) FE-3] |
| 124 | verificarTarjeta : ServicioValidarDatos | r : ResultadoValidacion | «create» ResultadoValidacion(CodigoResultadoValidacion.TARJETA_NO_VALIDA, mensaje) | Synchronous · new | Boundary try › alt [esCliente(solicitud) && solicitud.datos().incluyeTarjeta FP] › alt [else] › break [!pasarela.validarTarjeta(tarjeta) FE-3] |
| 125 | verificarTarjeta : ServicioValidarDatos | r : ResultadoValidacion | «create» ResultadoValidacion.datosValidos() | Synchronous · new | Boundary try › alt [esCliente(solicitud) && solicitud.datos().incluyeTarjeta FP] › alt [else] |
| 126 | verificarTarjeta : ServicioValidarDatos | validarRegistro : ServicioValidarDatos | tarjeta: ResultadoValidacion | retorno | Boundary try › alt [esCliente(solicitud) && solicitud.datos().incluyeTarjeta FP] › alt [else] |
| 127 | validarRegistro : ServicioValidarDatos | r : ResultadoValidacion | valido() | Synchronous | Boundary try › alt [esCliente(solicitud) && solicitud.datos().incluyeTarjeta FP] |
| 128 | validarRegistro : ServicioValidarDatos | validarRegistro : ServicioValidarDatos | tarjeta | retorno | Boundary try › alt [esCliente(solicitud) && solicitud.datos().incluyeTarjeta FP] › break [!tarjeta.valido() FE-3] |
| 129 | validarRegistro : ServicioValidarDatos | r : ResultadoValidacion | «create» ResultadoValidacion.datosValidos() | Synchronous · new | Boundary try |
| 130 | validarRegistro : ServicioValidarDatos | e : CatalogoIncompleto | getMessage() | Synchronous | opt [catch (ErrorAccesoDatos \| CatalogoIncompleto e) FE-4] |
| 131 | validarRegistro : ServicioValidarDatos | r : ResultadoValidacion | «create» ResultadoValidacion(CodigoResultadoValidacion.ERROR_CONEXION_BD, e.getMessage()) | Synchronous · new | opt [catch (ErrorAccesoDatos \| CatalogoIncompleto e) FE-4] |
| 132 | validarRegistro : ServicioValidarDatos | gate «r: ResultadoValidacion» del borde del diagrama | r: ResultadoValidacion | retorno |  |

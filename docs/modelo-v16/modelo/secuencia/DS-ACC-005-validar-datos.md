<!-- Generado por scripts/ea_export.py desde Nuevo_Modelado_and-CL_01_12_2026_v16.qea. NO EDITAR A MANO: se regenera desde el modelo. -->


# DS-ACC-005 Validar Datos

- **ID estable:** `DS-ACC-005` · **ea_guid:** `{52A31514-8E73-49B3-B7BA-709A22B9DFD5}`
- **Caso de uso:** CU-ACC-005 Validar Datos

DS-ACC-005: ValidarDatos.ejecutar(solicitud). Lo incluyen ACC-004 (ValidarRegistroCliente y CrearPerfilCliente) y los CU de empleados y distribuidores. Fuente: ValidarDatos.java.

## Lifelines

| # | Lifeline | Tipo | Estereotipo | Clasificador | Nota |
|---|---|---|---|---|---|
| 1 | validarRegistroCliente | Sequence |  | ValidarRegistroCliente | ValidarRegistroCliente validarRegistroCliente = new ValidarRegistroCliente(validarRegistro). |
| 2 | validarRegistro | Sequence |  | ValidarDatos | ValidarDatos validarRegistro = new ValidarDatos(catalogos, personas, usuarios, verificarTarjeta): ACC-005 incluido por ACC-004 (valida contra PostgreSQL). |
| 3 | ensamblador | Sequence |  | EnsambladorPersona | Campo ensamblador de ValidarDatos (validarRegistro). |
| 4 | candidata | Sequence |  | Candidata | Record EnsambladorPersona.Candidata; cada «create» está en una rama excluyente. |
| 5 | solicitud | Sequence |  | SolicitudValidacion | Record que arma ValidacionMapper.aSolicitud (DS-ACC-004.2). |
| 6 | d | Sequence |  | DatosPerfil | DatosPerfil de la Capa de Servicios (solicitud.datos()). |
| 7 | informe | Sequence |  | InformeEstructura | Value Object que junta los errores de estructura. |
| 8 | cliente | Sequence |  | Cliente | Persona candidata (rama CLIENTE). |
| 9 | direccion | Sequence |  | Direccion | Value Object Direccion de la persona candidata. |
| 10 | tipoIdentificacion | Sequence |  | TipoIdentificacion | Lo devuelve el Repository de tipos de identificación (ACC-005.1); no tiene «create» en este diagrama porque lo ejemplifica el Repository. |
| 11 |  | Sequence |  | Usuario | Clase Usuario del dominio: métodos estáticos esNombreUsuarioValido y esCredencialSegura. |
| 12 | personas | Sequence |  | PersonasConEspejoGui | IRepositorioPersonas personas = new PersonasConEspejoGui(personasJpa, gui.personas()). |
| 13 | usuarios | Sequence |  | UsuariosEnTransicion | UsuariosEnTransicion usuarios = new UsuariosEnTransicion(usuariosJpa, gui.usuarios(), almacen). |
| 14 | verificarTarjeta | Sequence |  | VerificarTarjeta | VerificarTarjeta verificarTarjeta = new VerificarTarjeta(franquicia, reloj). |
| 15 | r | Sequence |  | ResultadoValidacion | ResultadoValidacion de la Capa de Servicios; cada «create» está en una rama excluyente. |
| 16 | e | Sequence |  | CatalogoIncompleto | ErrorAccesoDatos o CatalogoIncompleto que atrapa ValidarDatos.ejecutar. |

## Referencias (ref)

- ACC-005.1 Ensamblar persona
- ACC-005.2 Verificar tarjeta

## Fragmentos combinados

- **alt** [try] | [catch (ErrorAccesoDatos | CatalogoIncompleto e)]  FE-4 — ValidarDatos.ejecutar(): try / catch (ErrorAccesoDatos | CatalogoIncompleto e).
- **alt** [!candidata.construida()] | [else] — 
- **opt** [d.incluyeCredencial] — 
- **opt** [informe.exigir(…) == true] — 
- **break** [!erroresEstructura.isEmpty()]  FE-1 — DA-ACC-005: ¿Estructura de datos válida? = No.
- **opt** [cambiaIdentificacion(existente, d)] — existente == null en ACC-004: siempre cambia.
- **opt** [cambiaCorreo(existente, d)] — 
- **opt** [cambiaUsuario(existente, d)] — 
- **opt** [solicitud.tipo() == TipoPerfil.EMPLEADO && cambiaCodigoEmpleado(existente, d)] — 
- **opt** [solicitud.tipo() == TipoPerfil.DISTRIBUIDOR && cambiaCodigoDistribuidor(existente, d)] — 
- **break** [!registrados.isEmpty()]  FE-2 — DA-ACC-005: ¿Datos ya están registrados? = Sí.
- **alt** [esCliente(solicitud) && solicitud.datos().incluyeTarjeta]  FP | [else]  FA-1 — DA-ACC-005: ¿Es Cliente? = Sí → ¿Tarjeta válida?
- **alt** [candidata.tarjetaNueva() == null]  FE-3 | [else] — 
- **break** [!tarjeta.valido()]  FE-3 — 

## Mensajes

| # | Desde | Hacia | Mensaje | Tipo | Fragmento(s) |
|---|---|---|---|---|---|
| 1 | validarRegistroCliente : ValidarRegistroCliente | validarRegistro : ValidarDatos | ejecutar(solicitud) | Synchronous |  |
| 2 | validarRegistro : ValidarDatos | validarRegistro : ValidarDatos | validar(solicitud) | Synchronous | alt [try] |
| 3 | validarRegistro : ValidarDatos | ensamblador : EnsambladorPersona | ensamblar(solicitud) | Synchronous | alt [try] |
| 4 | ensamblador : EnsambladorPersona | validarRegistro : ValidarDatos | candidata: Candidata | retorno | alt [try] |
| 5 | validarRegistro : ValidarDatos | solicitud : SolicitudValidacion | datos() | Synchronous | alt [try] |
| 6 | validarRegistro : ValidarDatos | validarRegistro : ValidarDatos | verificarEstructura(candidata, solicitud.datos()) | Synchronous | alt [try] |
| 7 | validarRegistro : ValidarDatos | candidata : Candidata | construida() | Synchronous | alt [try] |
| 8 | validarRegistro : ValidarDatos | candidata : Candidata | errores() | Synchronous | alt [try] › alt [!candidata.construida()] |
| 9 | validarRegistro : ValidarDatos | informe : InformeEstructura | «create» InformeEstructura() | Synchronous · new | alt [try] › alt [else] |
| 10 | validarRegistro : ValidarDatos | candidata : Candidata | persona() | Synchronous | alt [try] › alt [else] |
| 11 | candidata : Candidata | validarRegistro : ValidarDatos | cliente: Persona | retorno | alt [try] › alt [else] |
| 12 | validarRegistro : ValidarDatos | cliente : Cliente | verificarEstructura(informe) | Synchronous | alt [try] › alt [else] |
| 13 | cliente : Cliente | cliente : Cliente | tieneCamposObligatorios() | Synchronous | alt [try] › alt [else] |
| 14 | cliente : Cliente | cliente : Cliente | validarIdentificacion() | Synchronous | alt [try] › alt [else] |
| 15 | cliente : Cliente | tipoIdentificacion : TipoIdentificacion | describirFormato() | Synchronous | alt [try] › alt [else] |
| 16 | cliente : Cliente | informe : InformeEstructura | exigir(validarIdentificacion(), "La identificación no cumple el formato de " + …) | Synchronous | alt [try] › alt [else] |
| 17 | cliente : Cliente | cliente : Cliente | validarNombreCompleto() | Synchronous | alt [try] › alt [else] |
| 18 | cliente : Cliente | informe : InformeEstructura | exigir(validarNombreCompleto(), MENSAJE_NOMBRE) | Synchronous | alt [try] › alt [else] |
| 19 | cliente : Cliente | cliente : Cliente | validarFormatoCorreo() | Synchronous | alt [try] › alt [else] |
| 20 | cliente : Cliente | informe : InformeEstructura | exigir(validarFormatoCorreo(), MENSAJE_CORREO) | Synchronous | alt [try] › alt [else] |
| 21 | cliente : Cliente | cliente : Cliente | validarFormatoTelefono() | Synchronous | alt [try] › alt [else] |
| 22 | cliente : Cliente | informe : InformeEstructura | exigir(validarFormatoTelefono(), MENSAJE_TELEFONO) | Synchronous | alt [try] › alt [else] |
| 23 | cliente : Cliente | cliente : Cliente | verificarEstructuraEspecifica(informe) | Synchronous | alt [try] › alt [else] |
| 24 | cliente : Cliente | direccion : Direccion | estaCompleta() | Synchronous | alt [try] › alt [else] |
| 25 | cliente : Cliente | direccion : Direccion | validarCodigoPostal() | Synchronous | alt [try] › alt [else] |
| 26 | cliente : Cliente | informe : InformeEstructura | exigir(direccionValida, MENSAJE_DIRECCION) | Synchronous | alt [try] › alt [else] |
| 27 | cliente : Cliente | informe : InformeEstructura | exigir(!sitiosWeb.isEmpty(), MENSAJE_SITIO) | Synchronous | alt [try] › alt [else] |
| 28 | cliente : Cliente | cliente : Cliente | tieneTarjetas() | Synchronous | alt [try] › alt [else] |
| 29 | cliente : Cliente | informe : InformeEstructura | exigir(tieneTarjetas(), MENSAJE_TARJETA) | Synchronous | alt [try] › alt [else] |
| 30 | cliente : Cliente | validarRegistro : ValidarDatos | boolean | retorno | alt [try] › alt [else] |
| 31 | validarRegistro : ValidarDatos | : Usuario | esNombreUsuarioValido(d.nombreUsuario) | Synchronous | alt [try] › alt [else] |
| 32 | validarRegistro : ValidarDatos | informe : InformeEstructura | exigir(Usuario.esNombreUsuarioValido(d.nombreUsuario), Usuario.MENSAJE_USUARIO) | Synchronous | alt [try] › alt [else] |
| 33 | validarRegistro : ValidarDatos | : Usuario | esCredencialSegura(d.credencial) | Synchronous | alt [try] › alt [else] › opt [d.incluyeCredencial] |
| 34 | validarRegistro : ValidarDatos | informe : InformeEstructura | exigir(Usuario.esCredencialSegura(d.credencial), Usuario.MENSAJE_CLAVE) | Synchronous | alt [try] › alt [else] › opt [d.incluyeCredencial] |
| 35 | validarRegistro : ValidarDatos | informe : InformeEstructura | exigir(d.credencial.equals(d.confirmacionCredencial), Usuario.MENSAJE_CONFIRMACION) | Synchronous | alt [try] › alt [else] › opt [d.incluyeCredencial] › opt [informe.exigir(…) == true] |
| 36 | validarRegistro : ValidarDatos | informe : InformeEstructura | errores() | Synchronous | alt [try] › alt [else] |
| 37 | validarRegistro : ValidarDatos | r : ResultadoValidacion | «create» ResultadoValidacion(CodigoResultadoValidacion.ESTRUCTURA_NO_VALIDA, String.join("\n", erroresEstructura)) | Synchronous · new | alt [try] › break [!erroresEstructura.isEmpty()] FE-1 |
| 38 | validarRegistro : ValidarDatos | candidata : Candidata | personaExistente() | Synchronous | alt [try] |
| 39 | validarRegistro : ValidarDatos | validarRegistro : ValidarDatos | verificarNoRegistrado(solicitud, candidata.personaExistente().orElse(null)) | Synchronous | alt [try] |
| 40 | validarRegistro : ValidarDatos | solicitud : SolicitudValidacion | datos() | Synchronous | alt [try] |
| 41 | validarRegistro : ValidarDatos | validarRegistro : ValidarDatos | cambiaIdentificacion(existente, d) | Synchronous | alt [try] |
| 42 | validarRegistro : ValidarDatos | personas : PersonasConEspejoGui | existeIdentificacion(d.codigoTipoIdentificacion, d.identificacion.trim()) | Synchronous | alt [try] › opt [cambiaIdentificacion(existente, d)] |
| 43 | validarRegistro : ValidarDatos | validarRegistro : ValidarDatos | cambiaCorreo(existente, d) | Synchronous | alt [try] |
| 44 | validarRegistro : ValidarDatos | personas : PersonasConEspejoGui | existeCorreo(d.correo.trim()) | Synchronous | alt [try] › opt [cambiaCorreo(existente, d)] |
| 45 | validarRegistro : ValidarDatos | validarRegistro : ValidarDatos | cambiaUsuario(existente, d) | Synchronous | alt [try] |
| 46 | validarRegistro : ValidarDatos | usuarios : UsuariosEnTransicion | existeNombreUsuario(d.nombreUsuario.trim()) | Synchronous | alt [try] › opt [cambiaUsuario(existente, d)] |
| 47 | validarRegistro : ValidarDatos | solicitud : SolicitudValidacion | tipo() | Synchronous | alt [try] |
| 48 | validarRegistro : ValidarDatos | personas : PersonasConEspejoGui | existeCodigoEmpleado(d.codigoEmpleado.trim()) | Synchronous | alt [try] › opt [solicitud.tipo() == TipoPerfil.EMPLEADO && cambiaCodigoEmpleado(existente, d)] |
| 49 | validarRegistro : ValidarDatos | personas : PersonasConEspejoGui | existeCodigoDistribuidor(d.codigoDistribuidor.trim()) | Synchronous | alt [try] › opt [solicitud.tipo() == TipoPerfil.DISTRIBUIDOR && cambiaCodigoDistribuidor(existente, d)] |
| 50 | validarRegistro : ValidarDatos | r : ResultadoValidacion | «create» ResultadoValidacion(CodigoResultadoValidacion.DATOS_YA_REGISTRADOS, "Ya existe un perfil registrado con: " + …) | Synchronous · new | alt [try] › break [!registrados.isEmpty()] FE-2 |
| 51 | validarRegistro : ValidarDatos | validarRegistro : ValidarDatos | esCliente(solicitud) | Synchronous | alt [try] |
| 52 | validarRegistro : ValidarDatos | solicitud : SolicitudValidacion | tipo() | Synchronous | alt [try] |
| 53 | validarRegistro : ValidarDatos | validarRegistro : ValidarDatos | verificarTarjetaNueva(candidata, solicitud.datos()) | Synchronous | alt [try] › alt [esCliente(solicitud) && solicitud.datos().incluyeTarjeta] FP |
| 54 | validarRegistro : ValidarDatos | candidata : Candidata | tarjetaNueva() | Synchronous | alt [try] › alt [esCliente(solicitud) && solicitud.datos().incluyeTarjeta] FP |
| 55 | validarRegistro : ValidarDatos | r : ResultadoValidacion | «create» ResultadoValidacion(CodigoResultadoValidacion.TARJETA_NO_VALIDA, MENSAJE_FRANQUICIA) | Synchronous · new | alt [try] › alt [esCliente(solicitud) && solicitud.datos().incluyeTarjeta] FP › alt [candidata.tarjetaNueva() == null] FE-3 |
| 56 | validarRegistro : ValidarDatos | verificarTarjeta : VerificarTarjeta | ejecutar(candidata.tarjetaNueva(), d.codigoSeguridad) | Synchronous | alt [try] › alt [esCliente(solicitud) && solicitud.datos().incluyeTarjeta] FP › alt [else] |
| 57 | verificarTarjeta : VerificarTarjeta | validarRegistro : ValidarDatos | tarjeta: ResultadoValidacion | retorno | alt [try] › alt [esCliente(solicitud) && solicitud.datos().incluyeTarjeta] FP › alt [else] |
| 58 | validarRegistro : ValidarDatos | r : ResultadoValidacion | valido() | Synchronous | alt [try] › alt [esCliente(solicitud) && solicitud.datos().incluyeTarjeta] FP |
| 59 | validarRegistro : ValidarDatos | validarRegistro : ValidarDatos | tarjeta | retorno | alt [try] › alt [esCliente(solicitud) && solicitud.datos().incluyeTarjeta] FP › break [!tarjeta.valido()] FE-3 |
| 60 | validarRegistro : ValidarDatos | r : ResultadoValidacion | «create» ResultadoValidacion.datosValidos() | Synchronous · new | alt [try] |
| 61 | validarRegistro : ValidarDatos | e : CatalogoIncompleto | getMessage() | Synchronous | alt [catch (ErrorAccesoDatos \| CatalogoIncompleto e)] FE-4 |
| 62 | validarRegistro : ValidarDatos | r : ResultadoValidacion | «create» ResultadoValidacion(CodigoResultadoValidacion.ERROR_CONEXION_BD, e.getMessage()) | Synchronous · new | alt [catch (ErrorAccesoDatos \| CatalogoIncompleto e)] FE-4 |
| 63 | validarRegistro : ValidarDatos | validarRegistroCliente : ValidarRegistroCliente | r: ResultadoValidacion | retorno |  |

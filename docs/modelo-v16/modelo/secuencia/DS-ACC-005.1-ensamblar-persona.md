<!-- Generado por scripts/ea_export.py desde Nuevo_Modelado_and-CL_01_12_2026_v16.qea. NO EDITAR A MANO: se regenera desde el modelo. -->


# DS-ACC-005.1 Ensamblar persona

- **ID estable:** `DS-ACC-005.1` · **ea_guid:** `{72FBC7B6-EFFA-4B04-BEEF-A7BC62D1E0BB}`
- **Caso de uso:** CU-ACC-005 Validar Datos

EnsambladorPersona.ensamblar(solicitud): arma la persona candidata con los catálogos (EnsambladorPersona.java).

## Lifelines

| # | Lifeline | Tipo | Estereotipo | Clasificador | Nota |
|---|---|---|---|---|---|
| 1 | ensamblador | Sequence |  | EnsambladorPersona | Campo ensamblador de ValidarDatos (validarRegistro). |
| 2 | solicitud | Sequence |  | SolicitudValidacion | Record que arma ValidacionMapper.aSolicitud (DS-ACC-004.2). |
| 3 | d | Sequence |  | DatosPerfil | DatosPerfil de la Capa de Servicios (solicitud.datos()). |
| 4 | personas | Sequence |  | PersonasConEspejoGui | IRepositorioPersonas personas = new PersonasConEspejoGui(personasJpa, gui.personas()). |
| 5 | catalogos | Sequence |  | CatalogosPerfil | CatalogosPerfil catalogos (record con los Repository de los catálogos). |
| 6 |  | Sequence |  | IRepositorioTiposIdentificacion | Objeto lambda que devuelve catalogosJpa.tiposIdentificacion() (RepositoriosCatalogoJpa); no tiene clase propia, por eso no tiene «create»: llega como valor de r |
| 7 | cuenta | Sequence |  | Usuario | Cuenta candidata: new Usuario(null, nombreUsuario). |
| 8 | direccion | Sequence |  | Direccion | Value Object Direccion de la persona candidata. |
| 9 | cliente | Sequence |  | Cliente | Persona candidata (rama CLIENTE). |
| 10 |  | Sequence |  | IRepositorioPlanesHosting | Objeto lambda que devuelve catalogosJpa.planes() (RepositoriosCatalogoJpa); no tiene clase propia, por eso no tiene «create»: llega como valor de retorno. |
| 11 |  | Sequence |  | IRepositorioPeriodosPago | Objeto lambda que devuelve catalogosJpa.periodos() (RepositoriosCatalogoJpa); no tiene clase propia, por eso no tiene «create»: llega como valor de retorno. |
| 12 |  | Sequence |  | SitioWeb | new SitioWeb(null, "", plan.get(), periodo.get(), true). |
| 13 |  | Sequence |  | IRepositorioFranquicias | Objeto lambda que devuelve catalogosJpa.franquicias() (RepositoriosCatalogoJpa); no tiene clase propia, por eso no tiene «create»: llega como valor de retorno. |
| 14 | nueva | Sequence |  | TarjetaCredito | Tarjeta nueva (tarjetaNueva(d)). |
| 15 | candidata | Sequence |  | Candidata | Record EnsambladorPersona.Candidata; cada «create» está en una rama excluyente. |

## Fragmentos combinados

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

## Mensajes

| # | Desde | Hacia | Mensaje | Tipo | Fragmento(s) |
|---|---|---|---|---|---|
| 1 | ensamblador : EnsambladorPersona | ensamblador : EnsambladorPersona | ensamblar(solicitud) | Synchronous |  |
| 2 | ensamblador : EnsambladorPersona | solicitud : SolicitudValidacion | datos() | Synchronous |  |
| 3 | solicitud : SolicitudValidacion | ensamblador : EnsambladorPersona | d: DatosPerfil | retorno |  |
| 4 | ensamblador : EnsambladorPersona | solicitud : SolicitudValidacion | idExistente() | Synchronous |  |
| 5 | ensamblador : EnsambladorPersona | personas : PersonasConEspejoGui | buscarPorId(id) | Synchronous | opt [solicitud.idExistente() presente] |
| 6 | personas : PersonasConEspejoGui | ensamblador : EnsambladorPersona | existente: Persona | retorno | opt [solicitud.idExistente() presente] |
| 7 | ensamblador : EnsambladorPersona | ensamblador : EnsambladorPersona | buscar(d.codigoTipoIdentificacion, catalogos.tiposIdentificacion()::buscarPorCodigo) | Synchronous |  |
| 8 | ensamblador : EnsambladorPersona | catalogos : CatalogosPerfil | tiposIdentificacion() | Synchronous |  |
| 9 | ensamblador : EnsambladorPersona | : IRepositorioTiposIdentificacion | buscarPorCodigo(codigo) | Synchronous | opt [codigo != null && !codigo.isBlank()] |
| 10 | : IRepositorioTiposIdentificacion | ensamblador : EnsambladorPersona | tipo: Optional<TipoIdentificacion> | retorno | opt [codigo != null && !codigo.isBlank()] |
| 11 | ensamblador : EnsambladorPersona | cuenta : Usuario | «create» Usuario(null, Objects.requireNonNullElse(d.nombreUsuario, "")) | Synchronous · new |  |
| 12 | ensamblador : EnsambladorPersona | direccion : Direccion | «create» Direccion(d.direccionLinea, d.direccionCiudad, d.direccionDepartamento, d.direccionPais, d.direccionCodigoPostal) | Synchronous · new |  |
| 13 | ensamblador : EnsambladorPersona | solicitud : SolicitudValidacion | tipo() | Synchronous |  |
| 14 | ensamblador : EnsambladorPersona | ensamblador : EnsambladorPersona | cliente(d, id, tipo, direccion, cuenta, existente, errores) | Synchronous | alt [solicitud.tipo() == CLIENTE] |
| 15 | ensamblador : EnsambladorPersona | candidata : Candidata | «create» Candidata(null, existente, null, errores) | Synchronous · new | alt [solicitud.tipo() == CLIENTE] › alt [!errores.isEmpty()] |
| 16 | ensamblador : EnsambladorPersona | cliente : Cliente | «create» Cliente(id, tipo.get(), d.identificacion, d.nombreCompleto, d.correo, d.telefono, direccion, cuenta) | Synchronous · new | alt [solicitud.tipo() == CLIENTE] › alt [else] |
| 17 | ensamblador : EnsambladorPersona | ensamblador : EnsambladorPersona | buscar(d.codigoPlan, catalogos.planes()::buscarPorCodigo) | Synchronous | alt [solicitud.tipo() == CLIENTE] › alt [else] |
| 18 | ensamblador : EnsambladorPersona | catalogos : CatalogosPerfil | planes() | Synchronous | alt [solicitud.tipo() == CLIENTE] › alt [else] |
| 19 | ensamblador : EnsambladorPersona | : IRepositorioPlanesHosting | buscarPorCodigo(codigo) | Synchronous | alt [solicitud.tipo() == CLIENTE] › alt [else] › opt [codigo != null && !codigo.isBlank()] |
| 20 | : IRepositorioPlanesHosting | ensamblador : EnsambladorPersona | plan: Optional<PlanHosting> | retorno | alt [solicitud.tipo() == CLIENTE] › alt [else] › opt [codigo != null && !codigo.isBlank()] |
| 21 | ensamblador : EnsambladorPersona | ensamblador : EnsambladorPersona | buscar(d.codigoPeriodoPago, catalogos.periodos()::buscarPorCodigo) | Synchronous | alt [solicitud.tipo() == CLIENTE] › alt [else] |
| 22 | ensamblador : EnsambladorPersona | catalogos : CatalogosPerfil | periodos() | Synchronous | alt [solicitud.tipo() == CLIENTE] › alt [else] |
| 23 | ensamblador : EnsambladorPersona | : IRepositorioPeriodosPago | buscarPorCodigo(codigo) | Synchronous | alt [solicitud.tipo() == CLIENTE] › alt [else] › opt [codigo != null && !codigo.isBlank()] |
| 24 | : IRepositorioPeriodosPago | ensamblador : EnsambladorPersona | periodo: Optional<PeriodoPago> | retorno | alt [solicitud.tipo() == CLIENTE] › alt [else] › opt [codigo != null && !codigo.isBlank()] |
| 25 | ensamblador : EnsambladorPersona | : SitioWeb | «create» SitioWeb(null, "", plan.get(), periodo.get(), true) | Synchronous · new | alt [solicitud.tipo() == CLIENTE] › alt [else] › opt [plan.isPresent() && periodo.isPresent()] |
| 26 | ensamblador : EnsambladorPersona | cliente : Cliente | agregarSitio(new SitioWeb(…)) | Synchronous | alt [solicitud.tipo() == CLIENTE] › alt [else] › opt [plan.isPresent() && periodo.isPresent()] |
| 27 | ensamblador : EnsambladorPersona | ensamblador : EnsambladorPersona | tarjetaNueva(d) | Synchronous | alt [solicitud.tipo() == CLIENTE] › alt [else] |
| 28 | ensamblador : EnsambladorPersona | ensamblador : EnsambladorPersona | buscar(d.codigoFranquicia, catalogos.franquicias()::buscarPorCodigo) | Synchronous | alt [solicitud.tipo() == CLIENTE] › alt [else] › opt [d.incluyeTarjeta] |
| 29 | ensamblador : EnsambladorPersona | catalogos : CatalogosPerfil | franquicias() | Synchronous | alt [solicitud.tipo() == CLIENTE] › alt [else] › opt [d.incluyeTarjeta] |
| 30 | ensamblador : EnsambladorPersona | : IRepositorioFranquicias | buscarPorCodigo(codigo) | Synchronous | alt [solicitud.tipo() == CLIENTE] › alt [else] › opt [d.incluyeTarjeta] › opt [codigo != null && !codigo.isBlank()] |
| 31 | : IRepositorioFranquicias | ensamblador : EnsambladorPersona | franquicia: Optional<FranquiciaTarjeta> | retorno | alt [solicitud.tipo() == CLIENTE] › alt [else] › opt [d.incluyeTarjeta] › opt [codigo != null && !codigo.isBlank()] |
| 32 | ensamblador : EnsambladorPersona | nueva : TarjetaCredito | «create» TarjetaCredito(null, d.numeroTarjeta, d.nombreTitular, d.mesVencimiento, d.anioVencimiento, f) | Synchronous · new | alt [solicitud.tipo() == CLIENTE] › alt [else] › opt [d.incluyeTarjeta] › opt [franquicia presente] |
| 33 | ensamblador : EnsambladorPersona | ensamblador : EnsambladorPersona | conservarTarjetas(existente, cliente, nueva) | Synchronous | alt [solicitud.tipo() == CLIENTE] › alt [else] |
| 34 | ensamblador : EnsambladorPersona | cliente : Cliente | agregarTarjeta(nueva) | Synchronous | alt [solicitud.tipo() == CLIENTE] › alt [else] › opt [nueva != null] |
| 35 | ensamblador : EnsambladorPersona | candidata : Candidata | «create» Candidata(cliente, existente, nueva, errores) | Synchronous · new | alt [solicitud.tipo() == CLIENTE] › alt [else] |
| 36 | ensamblador : EnsambladorPersona | ensamblador : EnsambladorPersona | empleado(d, id, tipo, direccion, cuenta, existente, errores) | Synchronous | alt [solicitud.tipo() == EMPLEADO] |
| 37 | ensamblador : EnsambladorPersona | ensamblador : EnsambladorPersona | distribuidor(d, id, tipo, direccion, cuenta, existente, errores) | Synchronous | alt [solicitud.tipo() == DISTRIBUIDOR] |
| 38 | ensamblador : EnsambladorPersona | ensamblador : EnsambladorPersona | candidata: Candidata | retorno |  |

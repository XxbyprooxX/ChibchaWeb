<!-- Generado por scripts/ea_export.py desde Nuevo_Modelado_and-CL_05_12_2026_v17.qea. NO EDITAR A MANO: se regenera desde el modelo. -->


# DS-ACC-003 Recuperar Contraseña

- **ID estable:** `DS-ACC-003` · **ea_guid:** `{50901E6F-28DF-481F-B3AF-7A05CA541D4A}`
- **Caso de uso:** CU-ACC-003 Recuperar Contraseña

DS-ACC-003: del clic en «¿Olvidó su contraseña? Recuperarla» hasta la nueva contraseña guardada. Fuente: RecuperarContrasenaPanel, RecuperarContrasenaControlador, SolicitarRecuperacion, RestablecerCredencial.

## Lifelines

| # | Lifeline | Tipo | Estereotipo | Clasificador | Nota |
|---|---|---|---|---|---|
| 1 | Usuario | Actor |  | Usuario | Persona que abre la aplicación. |
| 2 | recuperar | Sequence | boundary | Boton | Botón «¿Olvidó su contraseña? Recuperarla» de InicioAccesoPanel (variable local). |
| 3 | panelAcceso | Sequence | boundary | PanelAcceso | Campo panelAcceso de VentanaPrincipal. |
| 4 | recuperar | Sequence | boundary | RecuperarContrasenaPanel | Campo recuperar de PanelAcceso. |
| 5 | contenedor | Sequence | boundary | JPanel | Campo contenedor de RecuperarContrasenaPanel (CardLayout pasos). |
| 6 | cuenta | Sequence | boundary | CampoTexto | Campo cuenta de RecuperarContrasenaPanel. |
| 7 | nueva | Sequence | boundary | CampoClave | Campo nueva de RecuperarContrasenaPanel. |
| 8 | confirmar | Sequence | boundary | CampoClave | Campo confirmar de RecuperarContrasenaPanel. |
| 9 |  | Sequence | boundary | Boton | new Boton("Enviar", …) en pasoSolicitar() (sin variable). |
| 10 |  | Sequence | boundary | Boton | new Boton("Abrir enlace de recuperación", …) en pasoEnlace() (sin variable). |
| 11 |  | Sequence | boundary | Boton | new Boton("Guardar", …) en pasoNueva() (sin variable). |
| 12 |  | Sequence | boundary | Mensajes | Clase con métodos estáticos (diálogos). |
| 13 | servicio | Sequence | boundary | RecuperarContrasenaControlador | Campo servicio (PuertoRecuperarContrasena); lo ejemplifica el Supplier recuperarContrasena de App.componerServicios. |
| 14 | solicitarRecuperacion | Sequence | control | ServicioRecuperarContrasena | SolicitarRecuperacion solicitarRecuperacion = new SolicitarRecuperacion(usuarios, personas, parametros, reloj, new GeneradorEnlaceAleatorio(), correo): ACC-003. |
| 15 | usuarios | Sequence |  | UsuariosEnTransicion | UsuariosEnTransicion usuarios = new UsuariosEnTransicion(usuariosJpa, gui.usuarios(), almacen). |
| 16 | cuenta | Sequence | entity | Usuario | Lo devuelve usuarios.buscarPorNombreUsuario(buscado) o usuarios.buscarPorCorreo(buscado) (Optional<Usuario> encontrada; cuenta = encontrada.get()); no tiene «cr |
| 17 | personas | Sequence |  | PersonasConEspejoGui | IRepositorioPersonas personas = new PersonasConEspejoGui(personasJpa, gui.personas()). |
| 18 |  | Sequence | entity | Persona | Lo devuelve personas.buscarPorCuenta(cuenta) (Optional<Persona>); lo ejemplifica el Repository. |
| 19 | reloj | Sequence |  | RelojDelSistema | RelojDelSistema reloj = new RelojDelSistema(). |
| 20 |  | Sequence | control | LectorParametros | Clase con métodos estáticos (paquete de los casos de uso). |
| 21 | parametros | Sequence |  | RepositorioParametrosJpa | IRepositorioParametros parametros = new RepositorioParametrosJpa(fabrica). |
| 22 |  | Sequence | entity | ParametroSistema | Lo devuelve parametros.buscarPorCodigo (Hibernate lee ParametroSistemaJpa y MapeadorJpa.parametro crea el objeto del dominio). |
| 23 | e | Sequence | entity | CatalogoIncompleto | Se lanza en una sola de sus ramas (cada «create» está en una rama excluyente); SolicitarRecuperacion.ejecutar la atrapa como e. |
| 24 |  | Sequence |  | GeneradorEnlaceAleatorio | new GeneradorEnlaceAleatorio(), argumento de SolicitarRecuperacion (campo generador). |
| 25 |  | Sequence | entity | TokenSeguridad | Clase TokenSeguridad: método estático hashDe. |
| 26 | token | Sequence | entity | TokenSeguridad | Enlace de recuperación de la cuenta: lo ejemplifica cuenta.emitirToken, o es el vigente que devuelve buscarTokenVigente (se le asigna el código nuevo). |
| 27 | correo | Sequence |  | BandejaCorreoSimulada | BandejaCorreoSimulada correo = new BandejaCorreoSimulada(). |
| 28 |  | Sequence | control | ErrorRed | Excepción de la Capa de Servicios (puerto INotificador); SolicitarRecuperacion.ejecutar la atrapa como e. |
| 29 |  | Sequence |  | CorreoSimulado | Correo que guarda la bandeja simulada. |
| 30 | r | Sequence | control | ResultadoRecuperacion | Record que devuelve SolicitarRecuperacion.ejecutar(); cada «create» está en una rama excluyente. |
| 31 | ex | Sequence | boundary | ExcepcionBaseDatos | La lanza RecuperarContrasenaControlador; enviar() la atrapa como ex. |
| 32 | ex | Sequence | boundary | ExcepcionRed | La lanza RecuperarContrasenaControlador; enviar() la atrapa como ex. |
| 33 | ex | Sequence | boundary | ExcepcionNegocio | La lanza RecuperarContrasenaControlador; enviar() la atrapa como ex. |
| 34 | bandeja | Sequence | boundary | PuertoBandejaCorreo | PuertoBandejaCorreo bandeja = destinatario -> correo.ultimoPara(destinatario).map(…): lambda de App.componerServicios; no tiene clase propia, por eso no tiene « |
| 35 |  | Sequence | boundary | CorreoEnviado | NotificadorCorreo.CorreoEnviado que arma la lambda bandeja. |
| 36 | restablecerCredencial | Sequence | control | ServicioRecuperarContrasena | RestablecerCredencial restablecerCredencial = new RestablecerCredencial(usuarios, reloj, new GeneradorSalAleatoria()): ACC-003. |
| 37 |  | Sequence | entity | Usuario | Clase Usuario: método estático esCredencialSegura. |
| 38 | cuenta | Sequence | entity | Usuario | Lo devuelve usuarios.buscarPorNombreUsuario(nombreUsuario) en RestablecerCredencial.actualizar (Optional<Usuario> encontrada; cuenta = encontrada.get()); es otr |
| 39 | t | Sequence | entity | TokenSeguridad | Enlace vigente de la cuenta (Optional<TokenSeguridad> enlace; lo ejemplifica el Repository al reconstruir la cuenta). |
| 40 |  | Sequence |  | GeneradorSalAleatoria | new GeneradorSalAleatoria(), argumento de RestablecerCredencial (campo generadorSal): otro objeto, distinto del de CrearPerfilCliente. |
| 41 | r | Sequence | control | ResultadoRecuperacion | Record que devuelve RestablecerCredencial.ejecutar(); cada «create» está en una rama excluyente. |
| 42 | ex | Sequence | boundary | ExcepcionBaseDatos | La lanza cambiarContrasena; guardar() la atrapa como ex. |
| 43 | e | Sequence | boundary | ExcepcionRed | La lanza lanzarSiFalla y la atrapa el mismo cambiarContrasena como e. |
| 44 | ex | Sequence | boundary | ExcepcionNegocio | La lanza cambiarContrasena (lanzarSiFalla o su catch); guardar() la atrapa como ex. Cada «create» está en una rama excluyente. |
| 45 |  | Sequence |  | Integer | java.lang.Integer (métodos estáticos). |

## Fragmentos combinados

- **break** [cuenta.valor().isEmpty()] — Falta el correo o usuario: no se llama a la Capa de Servicios.
- **Boundary try**  — RecuperarContrasenaPanel.enviar(): try { token = servicio.solicitarRecuperacion(…); correoEnlace.setText(…); irPaso(PASO_ENLACE, 1); } catch (ExcepcionNegocio ex) { … } catch (ExcepcionBaseDatos ex) { … } catch (ExcepcionRed ex) { … }
- **Boundary try**  — SolicitarRecuperacion.ejecutar(): try { return enviarEnlace(buscado); } catch (ErrorRed e) { … } catch (ErrorAccesoDatos | CatalogoIncompleto e) { … }. ErrorAccesoDatos la puede lanzar cualquier Repository cuando falla la base de datos.
- **opt** [Optional vacío] — .or(() -> usuarios.buscarPorCorreo(buscado))
- **opt** [cuenta presente] — .filter(SolicitarRecuperacion::puedeRecuperar): habilitada o BLOQUEADA (R1 = a).
- **opt** [!cuenta.estaHabilitado()] — 
- **opt** [encontrada presente] — encontrada.flatMap(personas::buscarPorCuenta).map(Persona::correo)
- **opt** [persona presente] — 
- **break** [correo.isEmpty()  FE-1] — DA-ACC-003: ¿Cuenta encontrada? = No.
- **alt** [Optional vacío] | [else] — 
- **Boundary try**  — ParametroSistema.comoEntero(): try / catch (NumberFormatException e).
- **opt** [catch (NumberFormatException e)] — 
- **alt** [vigente.isPresent()] | [else] — Si ya había un enlace vigente, recibe el código nuevo: el anterior deja de valer.
- **break** [Boolean.getBoolean("chibchaweb.simularErrorRed")] — Error de red simulado.
- **alt** [catch (ErrorRed e)  FE-2] | [catch (ErrorAccesoDatos | CatalogoIncompleto e)  FE-3] — 
- **opt** [!r.exitoso()] — if (r.exitoso()) { return; }
- **alt** [r.codigo() == CodigoRecuperacion.ERROR_CONEXION_BD  FE-3] | [r.codigo() == CodigoRecuperacion.ERROR_RED  FE-2] | [else] — 
- **alt** [correo presente] | [else] — 
- **break** [cuerpo.indexOf(SolicitarRecuperacion.ENLACE) < 0] — El correo no trae el enlace: excepción no atrapada (RuntimeException).
- **alt** [catch (ExcepcionNegocio ex)  FE-1] | [catch (ExcepcionBaseDatos ex)  FE-3] | [catch (ExcepcionRed ex)  FE-2] — 
- **Boundary try**  — RecuperarContrasenaPanel.guardar(): try { servicio.cambiarContrasena(token, nueva.getPassword(), confirmar.getPassword()); Mensajes.exito(…); acceso.mostrar(PanelAcceso.INICIO); } catch (ExcepcionNegocio ex) { … } catch (ExcepcionBaseDatos ex) { … }
- **break** [!Objects.equals(nueva, confirmacion)  FE-5] — R1 = a: la confirmación debe coincidir.
- **break** [!Usuario.esCredencialSegura(nueva)  FE-5] — R1 = a: misma regla de clave segura que ACC-005.
- **Boundary try**  — RestablecerCredencial.ejecutar(): try { return actualizar(…); } catch (ErrorAccesoDatos e) { … }
- **opt** [encontrada presente] — .flatMap(c -> c.buscarTokenVigente(TipoToken.RECUPERACION_CREDENCIAL, reloj.ahora())).filter(t -> t.coincide(codigo))
- **opt** [token vigente presente] — 
- **break** [enlace.isEmpty()  FE-4] — Enlace inexistente, vencido o ya usado.
- **opt** [cuenta.estadoCuenta() == EstadoCuenta.BLOQUEADA  FA-1] — R1 = a: la cuenta bloqueada por ACC-002 queda activa.
- **opt** [catch (ErrorAccesoDatos e)  FE-3] — 
- **Boundary try**  — RecuperarContrasenaControlador.cambiarContrasena(): try { lanzarSiFalla(r); } catch (ExcepcionRed e) { throw new ExcepcionNegocio(e.getMessage()); }
- **opt** [!r.exitoso()] — if (r.exitoso()) { return; }
- **alt** [r.codigo() == CodigoRecuperacion.ERROR_CONEXION_BD  FE-3] | [r.codigo() == CodigoRecuperacion.ERROR_RED  FE-2] | [else] — 
- **opt** [catch (ExcepcionRed e)] — 
- **alt** [catch (ExcepcionNegocio ex)  FE-4 / FE-5] | [catch (ExcepcionBaseDatos ex)  FE-3] — 

## Mensajes

| # | Desde | Hacia | Mensaje | Tipo | Fragmento(s) |
|---|---|---|---|---|---|
| 1 | Usuario | recuperar : Boton | clic en «¿Olvidó su contraseña? Recuperarla»() | Synchronous |  |
| 2 | recuperar : Boton | panelAcceso : PanelAcceso | mostrar(PanelAcceso.RECUPERAR) | Synchronous |  |
| 3 | panelAcceso : PanelAcceso | recuperar : RecuperarContrasenaPanel | alMostrar() | Synchronous |  |
| 4 | recuperar : RecuperarContrasenaPanel | cuenta : CampoTexto | setText("") | Synchronous |  |
| 5 | recuperar : RecuperarContrasenaPanel | recuperar : RecuperarContrasenaPanel | irPaso(PASO_SOLICITAR, 0) | Synchronous |  |
| 6 | recuperar : RecuperarContrasenaPanel | recuperar : RecuperarContrasenaPanel | pasos.show(contenedor, paso) | Synchronous |  |
| 7 | panelAcceso : PanelAcceso | panelAcceso : PanelAcceso | tarjetas.show(contenido, tarjeta) | Synchronous |  |
| 8 | Usuario | cuenta : CampoTexto | escribe el correo o usuario registrado() | Synchronous |  |
| 9 | Usuario | : Boton | clic en «Enviar»() | Synchronous |  |
| 10 | : Boton | recuperar : RecuperarContrasenaPanel | enviar() | Synchronous |  |
| 11 | recuperar : RecuperarContrasenaPanel | cuenta : CampoTexto | valor() | Synchronous |  |
| 12 | cuenta : CampoTexto | recuperar : RecuperarContrasenaPanel | valor: String | retorno |  |
| 13 | recuperar : RecuperarContrasenaPanel | cuenta : CampoTexto | marcarError(true) | Synchronous | break [cuenta.valor().isEmpty()] |
| 14 | recuperar : RecuperarContrasenaPanel | : Mensajes | error(this, "Datos incompletos", "Ingrese el correo o usuario registrado.") | Synchronous | break [cuenta.valor().isEmpty()] |
| 15 | recuperar : RecuperarContrasenaPanel | cuenta : CampoTexto | valor() | Synchronous | Boundary try |
| 16 | recuperar : RecuperarContrasenaPanel | servicio : RecuperarContrasenaControlador | solicitarRecuperacion(cuenta.valor()) | Synchronous | Boundary try |
| 17 | servicio : RecuperarContrasenaControlador | solicitarRecuperacion : ServicioRecuperarContrasena | solicitarRecuperacion(correoOUsuario) | Synchronous | Boundary try |
| 18 | solicitarRecuperacion : ServicioRecuperarContrasena | solicitarRecuperacion : ServicioRecuperarContrasena | enviarEnlace(correoOUsuario == null ? "" : correoOUsuario.trim()) | Synchronous | Boundary try › Boundary try |
| 19 | solicitarRecuperacion : ServicioRecuperarContrasena | usuarios : UsuariosEnTransicion | buscarPorNombreUsuario(buscado) | Synchronous | Boundary try › Boundary try |
| 20 | usuarios : UsuariosEnTransicion | solicitarRecuperacion : ServicioRecuperarContrasena | Optional<Usuario> | retorno | Boundary try › Boundary try |
| 21 | solicitarRecuperacion : ServicioRecuperarContrasena | usuarios : UsuariosEnTransicion | buscarPorCorreo(buscado) | Synchronous | Boundary try › Boundary try › opt [Optional vacío] |
| 22 | usuarios : UsuariosEnTransicion | solicitarRecuperacion : ServicioRecuperarContrasena | Optional<Usuario> | retorno | Boundary try › Boundary try › opt [Optional vacío] |
| 23 | solicitarRecuperacion : ServicioRecuperarContrasena | solicitarRecuperacion : ServicioRecuperarContrasena | puedeRecuperar(cuenta) | Synchronous | Boundary try › Boundary try › opt [cuenta presente] |
| 24 | solicitarRecuperacion : ServicioRecuperarContrasena | cuenta : Usuario | estaHabilitado() | Synchronous | Boundary try › Boundary try › opt [cuenta presente] |
| 25 | cuenta : Usuario | solicitarRecuperacion : ServicioRecuperarContrasena | boolean | retorno | Boundary try › Boundary try › opt [cuenta presente] |
| 26 | solicitarRecuperacion : ServicioRecuperarContrasena | cuenta : Usuario | estadoCuenta() | Synchronous | Boundary try › Boundary try › opt [cuenta presente] › opt [!cuenta.estaHabilitado()] |
| 27 | cuenta : Usuario | solicitarRecuperacion : ServicioRecuperarContrasena | EstadoCuenta | retorno | Boundary try › Boundary try › opt [cuenta presente] › opt [!cuenta.estaHabilitado()] |
| 28 | solicitarRecuperacion : ServicioRecuperarContrasena | solicitarRecuperacion : ServicioRecuperarContrasena | boolean | retorno | Boundary try › Boundary try › opt [cuenta presente] |
| 29 | solicitarRecuperacion : ServicioRecuperarContrasena | personas : PersonasConEspejoGui | buscarPorCuenta(cuenta) | Synchronous | Boundary try › Boundary try › opt [encontrada presente] |
| 30 | personas : PersonasConEspejoGui | solicitarRecuperacion : ServicioRecuperarContrasena | Optional<Persona> | retorno | Boundary try › Boundary try › opt [encontrada presente] |
| 31 | solicitarRecuperacion : ServicioRecuperarContrasena | : Persona | correo() | Synchronous | Boundary try › Boundary try › opt [encontrada presente] › opt [persona presente] |
| 32 | : Persona | solicitarRecuperacion : ServicioRecuperarContrasena | String | retorno | Boundary try › Boundary try › opt [encontrada presente] › opt [persona presente] |
| 33 | solicitarRecuperacion : ServicioRecuperarContrasena | r : ResultadoRecuperacion | «create» ResultadoRecuperacion.de(CodigoRecuperacion.CUENTA_NO_ENCONTRADA, MENSAJE_NO_ENCONTRADA.formatted(buscado)) | Synchronous · new | Boundary try › Boundary try › break [correo.isEmpty() FE-1] |
| 34 | solicitarRecuperacion : ServicioRecuperarContrasena | reloj : RelojDelSistema | ahora() | Synchronous | Boundary try › Boundary try |
| 35 | reloj : RelojDelSistema | solicitarRecuperacion : ServicioRecuperarContrasena | ahora: LocalDateTime | retorno | Boundary try › Boundary try |
| 36 | solicitarRecuperacion : ServicioRecuperarContrasena | : LectorParametros | entero(parametros, ParametroSistema.VIGENCIA_TOKEN_MINUTOS) | Synchronous | Boundary try › Boundary try |
| 37 | : LectorParametros | parametros : RepositorioParametrosJpa | buscarPorCodigo(codigo) | Synchronous | Boundary try › Boundary try |
| 38 | parametros : RepositorioParametrosJpa | : LectorParametros | Optional<ParametroSistema> | retorno | Boundary try › Boundary try |
| 39 | : LectorParametros | e : CatalogoIncompleto | «create» CatalogoIncompleto("Falta el parámetro " + codigo + ".") | Synchronous · new | Boundary try › Boundary try › alt [Optional vacío] |
| 40 | : LectorParametros | solicitarRecuperacion : ServicioRecuperarContrasena | throw CatalogoIncompleto | retorno | Boundary try › Boundary try › alt [Optional vacío] |
| 41 | : LectorParametros | : ParametroSistema | comoEntero() | Synchronous | Boundary try › Boundary try › alt [else] |
| 42 | : ParametroSistema | : Integer | parseInt(valor.trim()) | Synchronous | Boundary try › Boundary try › alt [else] › Boundary try |
| 43 | : Integer | : ParametroSistema | int | retorno | Boundary try › Boundary try › alt [else] › Boundary try |
| 44 | : ParametroSistema | e : CatalogoIncompleto | «create» CatalogoIncompleto("El parámetro " + codigo() + " no es numérico: " + valor + ".") | Synchronous · new | Boundary try › Boundary try › alt [else] › opt [catch (NumberFormatException e)] |
| 45 | : ParametroSistema | solicitarRecuperacion : ServicioRecuperarContrasena | throw CatalogoIncompleto | retorno | Boundary try › Boundary try › alt [else] › opt [catch (NumberFormatException e)] |
| 46 | : ParametroSistema | : LectorParametros | int | retorno | Boundary try › Boundary try › alt [else] |
| 47 | : LectorParametros | solicitarRecuperacion : ServicioRecuperarContrasena | entero: int | retorno | Boundary try › Boundary try |
| 48 | solicitarRecuperacion : ServicioRecuperarContrasena | : GeneradorEnlaceAleatorio | generar() | Synchronous | Boundary try › Boundary try |
| 49 | : GeneradorEnlaceAleatorio | solicitarRecuperacion : ServicioRecuperarContrasena | codigo: String | retorno | Boundary try › Boundary try |
| 50 | solicitarRecuperacion : ServicioRecuperarContrasena | : TokenSeguridad | hashDe(codigo) | Synchronous | Boundary try › Boundary try |
| 51 | : TokenSeguridad | solicitarRecuperacion : ServicioRecuperarContrasena | String | retorno | Boundary try › Boundary try |
| 52 | solicitarRecuperacion : ServicioRecuperarContrasena | cuenta : Usuario | emitirToken(TipoToken.RECUPERACION_CREDENCIAL, TokenSeguridad.hashDe(codigo), ahora, vigencia) | Synchronous | Boundary try › Boundary try |
| 53 | cuenta : Usuario | cuenta : Usuario | removerTokensVencidos(emision) | Synchronous | Boundary try › Boundary try |
| 54 | cuenta : Usuario | cuenta : Usuario | buscarTokenVigente(tipo, emision) | Synchronous | Boundary try › Boundary try |
| 55 | cuenta : Usuario | token : TokenSeguridad | renovarCodigo(codigoHash, emision, vigenciaMinutos) | Synchronous | Boundary try › Boundary try › alt [vigente.isPresent()] |
| 56 | cuenta : Usuario | token : TokenSeguridad | «create» TokenSeguridad(null, tipo, codigoHash, emision, vigenciaMinutos) | Synchronous · new | Boundary try › Boundary try › alt [else] |
| 57 | cuenta : Usuario | solicitarRecuperacion : ServicioRecuperarContrasena | TokenSeguridad | retorno | Boundary try › Boundary try |
| 58 | solicitarRecuperacion : ServicioRecuperarContrasena | usuarios : UsuariosEnTransicion | guardar(cuenta) | Synchronous | Boundary try › Boundary try |
| 59 | solicitarRecuperacion : ServicioRecuperarContrasena | correo : BandejaCorreoSimulada | enviarEnlaceRecuperacion(correo.get(), ENLACE + codigo) | Synchronous | Boundary try › Boundary try |
| 60 | correo : BandejaCorreoSimulada | : ErrorRed | «create» ErrorRed(MENSAJE_SIN_RED) | Synchronous · new | Boundary try › Boundary try › break [Boolean.getBoolean("chibchaweb.simularErrorRed")] |
| 61 | correo : BandejaCorreoSimulada | solicitarRecuperacion : ServicioRecuperarContrasena | throw ErrorRed | retorno | Boundary try › Boundary try › break [Boolean.getBoolean("chibchaweb.simularErrorRed")] |
| 62 | correo : BandejaCorreoSimulada | : CorreoSimulado | «create» CorreoSimulado(correo, ASUNTO_RECUPERACION, "Abra el enlace " + enlace + " para definir una nueva contraseña.") | Synchronous · new | Boundary try › Boundary try |
| 63 | solicitarRecuperacion : ServicioRecuperarContrasena | cuenta : Usuario | nombreUsuario() | Synchronous | Boundary try › Boundary try |
| 64 | cuenta : Usuario | solicitarRecuperacion : ServicioRecuperarContrasena | String | retorno | Boundary try › Boundary try |
| 65 | solicitarRecuperacion : ServicioRecuperarContrasena | r : ResultadoRecuperacion | «create» ResultadoRecuperacion(CodigoRecuperacion.ENLACE_ENVIADO, "", cuenta.nombreUsuario(), correo.get()) | Synchronous · new | Boundary try › Boundary try |
| 66 | solicitarRecuperacion : ServicioRecuperarContrasena | r : ResultadoRecuperacion | «create» ResultadoRecuperacion.de(CodigoRecuperacion.ERROR_RED, e.getMessage()) | Synchronous · new | Boundary try › alt [catch (ErrorRed e) FE-2] |
| 67 | solicitarRecuperacion : ServicioRecuperarContrasena | r : ResultadoRecuperacion | «create» ResultadoRecuperacion.de(CodigoRecuperacion.ERROR_CONEXION_BD, e.getMessage()) | Synchronous · new | Boundary try › alt [catch (ErrorAccesoDatos \| CatalogoIncompleto e) FE-3] |
| 68 | solicitarRecuperacion : ServicioRecuperarContrasena | servicio : RecuperarContrasenaControlador | r: ResultadoRecuperacion | retorno | Boundary try |
| 69 | servicio : RecuperarContrasenaControlador | servicio : RecuperarContrasenaControlador | lanzarSiFalla(r) | Synchronous | Boundary try |
| 70 | servicio : RecuperarContrasenaControlador | r : ResultadoRecuperacion | exitoso() | Synchronous | Boundary try |
| 71 | r : ResultadoRecuperacion | servicio : RecuperarContrasenaControlador | boolean | retorno | Boundary try |
| 72 | servicio : RecuperarContrasenaControlador | r : ResultadoRecuperacion | codigo() | Synchronous | Boundary try › opt [!r.exitoso()] |
| 73 | r : ResultadoRecuperacion | servicio : RecuperarContrasenaControlador | CodigoRecuperacion | retorno | Boundary try › opt [!r.exitoso()] |
| 74 | servicio : RecuperarContrasenaControlador | r : ResultadoRecuperacion | mensaje() | Synchronous | Boundary try › opt [!r.exitoso()] |
| 75 | r : ResultadoRecuperacion | servicio : RecuperarContrasenaControlador | mensaje: String | retorno | Boundary try › opt [!r.exitoso()] |
| 76 | servicio : RecuperarContrasenaControlador | ex : ExcepcionBaseDatos | «create» ExcepcionBaseDatos(r.mensaje()) | Synchronous · new | Boundary try › opt [!r.exitoso()] › alt [r.codigo() == CodigoRecuperacion.ERROR_CONEXION_BD FE-3] |
| 77 | servicio : RecuperarContrasenaControlador | recuperar : RecuperarContrasenaPanel | throw ExcepcionBaseDatos | retorno | Boundary try › opt [!r.exitoso()] › alt [r.codigo() == CodigoRecuperacion.ERROR_CONEXION_BD FE-3] |
| 78 | servicio : RecuperarContrasenaControlador | ex : ExcepcionRed | «create» ExcepcionRed(r.mensaje()) | Synchronous · new | Boundary try › opt [!r.exitoso()] › alt [r.codigo() == CodigoRecuperacion.ERROR_RED FE-2] |
| 79 | servicio : RecuperarContrasenaControlador | recuperar : RecuperarContrasenaPanel | throw ExcepcionRed | retorno | Boundary try › opt [!r.exitoso()] › alt [r.codigo() == CodigoRecuperacion.ERROR_RED FE-2] |
| 80 | servicio : RecuperarContrasenaControlador | ex : ExcepcionNegocio | «create» ExcepcionNegocio(r.mensaje()) | Synchronous · new | Boundary try › opt [!r.exitoso()] › alt [else] |
| 81 | servicio : RecuperarContrasenaControlador | recuperar : RecuperarContrasenaPanel | throw ExcepcionNegocio | retorno | Boundary try › opt [!r.exitoso()] › alt [else] |
| 82 | servicio : RecuperarContrasenaControlador | r : ResultadoRecuperacion | nombreUsuario() | Synchronous | Boundary try |
| 83 | r : ResultadoRecuperacion | servicio : RecuperarContrasenaControlador | nombreUsuario: String | retorno | Boundary try |
| 84 | servicio : RecuperarContrasenaControlador | r : ResultadoRecuperacion | correo() | Synchronous | Boundary try |
| 85 | r : ResultadoRecuperacion | servicio : RecuperarContrasenaControlador | correo: String | retorno | Boundary try |
| 86 | servicio : RecuperarContrasenaControlador | bandeja : PuertoBandejaCorreo | ultimoPara(correo) | Synchronous | Boundary try |
| 87 | bandeja : PuertoBandejaCorreo | correo : BandejaCorreoSimulada | ultimoPara(destinatario) | Synchronous | Boundary try |
| 88 | correo : BandejaCorreoSimulada | bandeja : PuertoBandejaCorreo | Optional<CorreoSimulado> | retorno | Boundary try |
| 89 | bandeja : PuertoBandejaCorreo | : CorreoSimulado | destinatario() | Synchronous | Boundary try › alt [correo presente] |
| 90 | bandeja : PuertoBandejaCorreo | : CorreoSimulado | asunto() | Synchronous | Boundary try › alt [correo presente] |
| 91 | bandeja : PuertoBandejaCorreo | : CorreoSimulado | cuerpo() | Synchronous | Boundary try › alt [correo presente] |
| 92 | bandeja : PuertoBandejaCorreo | : CorreoEnviado | «create» CorreoEnviado(c.destinatario(), c.asunto(), c.cuerpo()) | Synchronous · new | Boundary try › alt [correo presente] |
| 93 | bandeja : PuertoBandejaCorreo | servicio : RecuperarContrasenaControlador | throw IllegalStateException | retorno | Boundary try › alt [else] |
| 94 | bandeja : PuertoBandejaCorreo | servicio : RecuperarContrasenaControlador | c: CorreoEnviado | retorno | Boundary try |
| 95 | servicio : RecuperarContrasenaControlador | recuperar : RecuperarContrasenaPanel | throw IllegalStateException | retorno | Boundary try › break [cuerpo.indexOf(SolicitarRecuperacion.ENLACE) < 0] |
| 96 | servicio : RecuperarContrasenaControlador | recuperar : RecuperarContrasenaPanel | token: String | retorno | Boundary try |
| 97 | recuperar : RecuperarContrasenaPanel | servicio : RecuperarContrasenaControlador | correoDeToken(token) | Synchronous | Boundary try |
| 98 | servicio : RecuperarContrasenaControlador | recuperar : RecuperarContrasenaPanel | correo: String | retorno | Boundary try |
| 99 | recuperar : RecuperarContrasenaPanel | recuperar : RecuperarContrasenaPanel | correoEnlace.setText("<html>…Para: " + servicio.correoDeToken(token) + … + token + "</html>") | Synchronous | Boundary try |
| 100 | recuperar : RecuperarContrasenaPanel | recuperar : RecuperarContrasenaPanel | irPaso(PASO_ENLACE, 1) | Synchronous | Boundary try |
| 101 | recuperar : RecuperarContrasenaPanel | recuperar : RecuperarContrasenaPanel | pasos.show(contenedor, paso) | Synchronous | Boundary try |
| 102 | recuperar : RecuperarContrasenaPanel | ex : ExcepcionNegocio | getMessage() | Synchronous | alt [catch (ExcepcionNegocio ex) FE-1] |
| 103 | recuperar : RecuperarContrasenaPanel | : Mensajes | error(this, "Cuenta no encontrada", ex.getMessage()) | Synchronous | alt [catch (ExcepcionNegocio ex) FE-1] |
| 104 | recuperar : RecuperarContrasenaPanel | ex : ExcepcionBaseDatos | getMessage() | Synchronous | alt [catch (ExcepcionBaseDatos ex) FE-3] |
| 105 | recuperar : RecuperarContrasenaPanel | : Mensajes | errorBaseDatos(this, ex.getMessage()) | Synchronous | alt [catch (ExcepcionBaseDatos ex) FE-3] |
| 106 | recuperar : RecuperarContrasenaPanel | ex : ExcepcionRed | getMessage() | Synchronous | alt [catch (ExcepcionRed ex) FE-2] |
| 107 | recuperar : RecuperarContrasenaPanel | : Mensajes | errorRed(this, ex.getMessage()) | Synchronous | alt [catch (ExcepcionRed ex) FE-2] |
| 108 | Usuario | : Boton | clic en «Abrir enlace de recuperación»() | Synchronous |  |
| 109 | : Boton | nueva : CampoClave | setText("") | Synchronous |  |
| 110 | : Boton | confirmar : CampoClave | setText("") | Synchronous |  |
| 111 | : Boton | recuperar : RecuperarContrasenaPanel | irPaso(PASO_NUEVA, 2) | Synchronous |  |
| 112 | recuperar : RecuperarContrasenaPanel | recuperar : RecuperarContrasenaPanel | pasos.show(contenedor, paso) | Synchronous |  |
| 113 | Usuario | nueva : CampoClave | escribe la nueva contraseña() | Synchronous |  |
| 114 | Usuario | confirmar : CampoClave | confirma la nueva contraseña() | Synchronous |  |
| 115 | Usuario | : Boton | clic en «Guardar»() | Synchronous |  |
| 116 | : Boton | recuperar : RecuperarContrasenaPanel | guardar() | Synchronous |  |
| 117 | recuperar : RecuperarContrasenaPanel | nueva : CampoClave | getPassword() | Synchronous | Boundary try |
| 118 | nueva : CampoClave | recuperar : RecuperarContrasenaPanel | char[] | retorno | Boundary try |
| 119 | recuperar : RecuperarContrasenaPanel | confirmar : CampoClave | getPassword() | Synchronous | Boundary try |
| 120 | confirmar : CampoClave | recuperar : RecuperarContrasenaPanel | char[] | retorno | Boundary try |
| 121 | recuperar : RecuperarContrasenaPanel | servicio : RecuperarContrasenaControlador | cambiarContrasena(token, nueva.getPassword(), confirmar.getPassword()) | Synchronous | Boundary try |
| 122 | servicio : RecuperarContrasenaControlador | restablecerCredencial : ServicioRecuperarContrasena | restablecerCredencial(nombreUsuario, token, new String(nueva), new String(confirmacion)) | Synchronous | Boundary try |
| 123 | restablecerCredencial : ServicioRecuperarContrasena | r : ResultadoRecuperacion | «create» ResultadoRecuperacion.de(CodigoRecuperacion.DATOS_NO_VALIDOS, MENSAJE_CONFIRMACION) | Synchronous · new | Boundary try › break [!Objects.equals(nueva, confirmacion) FE-5] |
| 124 | restablecerCredencial : ServicioRecuperarContrasena | : Usuario | esCredencialSegura(nueva) | Synchronous | Boundary try |
| 125 | : Usuario | restablecerCredencial : ServicioRecuperarContrasena | boolean | retorno | Boundary try |
| 126 | restablecerCredencial : ServicioRecuperarContrasena | r : ResultadoRecuperacion | «create» ResultadoRecuperacion.de(CodigoRecuperacion.DATOS_NO_VALIDOS, Usuario.MENSAJE_CLAVE) | Synchronous · new | Boundary try › break [!Usuario.esCredencialSegura(nueva) FE-5] |
| 127 | restablecerCredencial : ServicioRecuperarContrasena | restablecerCredencial : ServicioRecuperarContrasena | actualizar(nombreUsuario, codigo, nueva) | Synchronous | Boundary try › Boundary try |
| 128 | restablecerCredencial : ServicioRecuperarContrasena | usuarios : UsuariosEnTransicion | buscarPorNombreUsuario(Objects.requireNonNullElse(nombreUsuario, "")) | Synchronous | Boundary try › Boundary try |
| 129 | usuarios : UsuariosEnTransicion | restablecerCredencial : ServicioRecuperarContrasena | encontrada: Optional<Usuario> | retorno | Boundary try › Boundary try |
| 130 | restablecerCredencial : ServicioRecuperarContrasena | reloj : RelojDelSistema | ahora() | Synchronous | Boundary try › Boundary try › opt [encontrada presente] |
| 131 | reloj : RelojDelSistema | restablecerCredencial : ServicioRecuperarContrasena | LocalDateTime | retorno | Boundary try › Boundary try › opt [encontrada presente] |
| 132 | restablecerCredencial : ServicioRecuperarContrasena | cuenta : Usuario | buscarTokenVigente(TipoToken.RECUPERACION_CREDENCIAL, reloj.ahora()) | Synchronous | Boundary try › Boundary try › opt [encontrada presente] |
| 133 | cuenta : Usuario | restablecerCredencial : ServicioRecuperarContrasena | Optional<TokenSeguridad> | retorno | Boundary try › Boundary try › opt [encontrada presente] |
| 134 | restablecerCredencial : ServicioRecuperarContrasena | t : TokenSeguridad | coincide(codigo) | Synchronous | Boundary try › Boundary try › opt [encontrada presente] › opt [token vigente presente] |
| 135 | t : TokenSeguridad | restablecerCredencial : ServicioRecuperarContrasena | boolean | retorno | Boundary try › Boundary try › opt [encontrada presente] › opt [token vigente presente] |
| 136 | restablecerCredencial : ServicioRecuperarContrasena | r : ResultadoRecuperacion | «create» ResultadoRecuperacion.de(CodigoRecuperacion.ENLACE_NO_VALIDO, MENSAJE_ENLACE) | Synchronous · new | Boundary try › Boundary try › break [enlace.isEmpty() FE-4] |
| 137 | restablecerCredencial : ServicioRecuperarContrasena | : GeneradorSalAleatoria | generar() | Synchronous | Boundary try › Boundary try |
| 138 | : GeneradorSalAleatoria | restablecerCredencial : ServicioRecuperarContrasena | sal: String | retorno | Boundary try › Boundary try |
| 139 | restablecerCredencial : ServicioRecuperarContrasena | cuenta : Usuario | cambiarCredencial(nueva, generadorSal.generar()) | Synchronous | Boundary try › Boundary try |
| 140 | restablecerCredencial : ServicioRecuperarContrasena | t : TokenSeguridad | marcarUsado() | Synchronous | Boundary try › Boundary try |
| 141 | restablecerCredencial : ServicioRecuperarContrasena | cuenta : Usuario | reiniciarIntentos() | Synchronous | Boundary try › Boundary try |
| 142 | restablecerCredencial : ServicioRecuperarContrasena | cuenta : Usuario | estadoCuenta() | Synchronous | Boundary try › Boundary try |
| 143 | cuenta : Usuario | restablecerCredencial : ServicioRecuperarContrasena | EstadoCuenta | retorno | Boundary try › Boundary try |
| 144 | restablecerCredencial : ServicioRecuperarContrasena | cuenta : Usuario | activar() | Synchronous | Boundary try › Boundary try › opt [cuenta.estadoCuenta() == EstadoCuenta.BLOQUEADA FA-1] |
| 145 | restablecerCredencial : ServicioRecuperarContrasena | usuarios : UsuariosEnTransicion | guardar(cuenta) | Synchronous | Boundary try › Boundary try |
| 146 | restablecerCredencial : ServicioRecuperarContrasena | cuenta : Usuario | nombreUsuario() | Synchronous | Boundary try › Boundary try |
| 147 | cuenta : Usuario | restablecerCredencial : ServicioRecuperarContrasena | String | retorno | Boundary try › Boundary try |
| 148 | restablecerCredencial : ServicioRecuperarContrasena | r : ResultadoRecuperacion | «create» ResultadoRecuperacion(CodigoRecuperacion.CLAVE_ACTUALIZADA, "", cuenta.nombreUsuario(), "") | Synchronous · new | Boundary try › Boundary try |
| 149 | restablecerCredencial : ServicioRecuperarContrasena | r : ResultadoRecuperacion | «create» ResultadoRecuperacion.de(CodigoRecuperacion.ERROR_CONEXION_BD, e.getMessage()) | Synchronous · new | Boundary try › opt [catch (ErrorAccesoDatos e) FE-3] |
| 150 | restablecerCredencial : ServicioRecuperarContrasena | servicio : RecuperarContrasenaControlador | r: ResultadoRecuperacion | retorno | Boundary try |
| 151 | servicio : RecuperarContrasenaControlador | servicio : RecuperarContrasenaControlador | lanzarSiFalla(r) | Synchronous | Boundary try › Boundary try |
| 152 | servicio : RecuperarContrasenaControlador | r : ResultadoRecuperacion | exitoso() | Synchronous | Boundary try › Boundary try |
| 153 | r : ResultadoRecuperacion | servicio : RecuperarContrasenaControlador | boolean | retorno | Boundary try › Boundary try |
| 154 | servicio : RecuperarContrasenaControlador | r : ResultadoRecuperacion | codigo() | Synchronous | Boundary try › Boundary try › opt [!r.exitoso()] |
| 155 | r : ResultadoRecuperacion | servicio : RecuperarContrasenaControlador | CodigoRecuperacion | retorno | Boundary try › Boundary try › opt [!r.exitoso()] |
| 156 | servicio : RecuperarContrasenaControlador | r : ResultadoRecuperacion | mensaje() | Synchronous | Boundary try › Boundary try › opt [!r.exitoso()] |
| 157 | r : ResultadoRecuperacion | servicio : RecuperarContrasenaControlador | mensaje: String | retorno | Boundary try › Boundary try › opt [!r.exitoso()] |
| 158 | servicio : RecuperarContrasenaControlador | ex : ExcepcionBaseDatos | «create» ExcepcionBaseDatos(r.mensaje()) | Synchronous · new | Boundary try › Boundary try › opt [!r.exitoso()] › alt [r.codigo() == CodigoRecuperacion.ERROR_CONEXION_BD FE-3] |
| 159 | servicio : RecuperarContrasenaControlador | recuperar : RecuperarContrasenaPanel | throw ExcepcionBaseDatos | retorno | Boundary try › Boundary try › opt [!r.exitoso()] › alt [r.codigo() == CodigoRecuperacion.ERROR_CONEXION_BD FE-3] |
| 160 | servicio : RecuperarContrasenaControlador | e : ExcepcionRed | «create» ExcepcionRed(r.mensaje()) | Synchronous · new | Boundary try › Boundary try › opt [!r.exitoso()] › alt [r.codigo() == CodigoRecuperacion.ERROR_RED FE-2] |
| 161 | servicio : RecuperarContrasenaControlador | servicio : RecuperarContrasenaControlador | throw ExcepcionRed | retorno | Boundary try › Boundary try › opt [!r.exitoso()] › alt [r.codigo() == CodigoRecuperacion.ERROR_RED FE-2] |
| 162 | servicio : RecuperarContrasenaControlador | ex : ExcepcionNegocio | «create» ExcepcionNegocio(r.mensaje()) | Synchronous · new | Boundary try › Boundary try › opt [!r.exitoso()] › alt [else] |
| 163 | servicio : RecuperarContrasenaControlador | recuperar : RecuperarContrasenaPanel | throw ExcepcionNegocio | retorno | Boundary try › Boundary try › opt [!r.exitoso()] › alt [else] |
| 164 | servicio : RecuperarContrasenaControlador | e : ExcepcionRed | getMessage() | Synchronous | Boundary try › opt [catch (ExcepcionRed e)] |
| 165 | e : ExcepcionRed | servicio : RecuperarContrasenaControlador | String | retorno | Boundary try › opt [catch (ExcepcionRed e)] |
| 166 | servicio : RecuperarContrasenaControlador | ex : ExcepcionNegocio | «create» ExcepcionNegocio(e.getMessage()) | Synchronous · new | Boundary try › opt [catch (ExcepcionRed e)] |
| 167 | servicio : RecuperarContrasenaControlador | recuperar : RecuperarContrasenaPanel | throw ExcepcionNegocio | retorno | Boundary try › opt [catch (ExcepcionRed e)] |
| 168 | servicio : RecuperarContrasenaControlador | recuperar : RecuperarContrasenaPanel | void | retorno | Boundary try |
| 169 | recuperar : RecuperarContrasenaPanel | : Mensajes | exito(this, "Cambio exitoso", "Su contraseña fue actualizada. Ya puede iniciar sesión.") | Synchronous | Boundary try |
| 170 | recuperar : RecuperarContrasenaPanel | panelAcceso : PanelAcceso | mostrar(PanelAcceso.INICIO) | Synchronous | Boundary try |
| 171 | panelAcceso : PanelAcceso | panelAcceso : PanelAcceso | tarjetas.show(contenido, tarjeta) | Synchronous | Boundary try |
| 172 | recuperar : RecuperarContrasenaPanel | nueva : CampoClave | marcarError(true) | Synchronous | alt [catch (ExcepcionNegocio ex) FE-4 / FE-5] |
| 173 | recuperar : RecuperarContrasenaPanel | confirmar : CampoClave | marcarError(true) | Synchronous | alt [catch (ExcepcionNegocio ex) FE-4 / FE-5] |
| 174 | recuperar : RecuperarContrasenaPanel | ex : ExcepcionNegocio | getMessage() | Synchronous | alt [catch (ExcepcionNegocio ex) FE-4 / FE-5] |
| 175 | recuperar : RecuperarContrasenaPanel | : Mensajes | error(this, "Error en los datos", ex.getMessage()) | Synchronous | alt [catch (ExcepcionNegocio ex) FE-4 / FE-5] |
| 176 | recuperar : RecuperarContrasenaPanel | ex : ExcepcionBaseDatos | getMessage() | Synchronous | alt [catch (ExcepcionBaseDatos ex) FE-3] |
| 177 | recuperar : RecuperarContrasenaPanel | : Mensajes | errorBaseDatos(this, ex.getMessage()) | Synchronous | alt [catch (ExcepcionBaseDatos ex) FE-3] |

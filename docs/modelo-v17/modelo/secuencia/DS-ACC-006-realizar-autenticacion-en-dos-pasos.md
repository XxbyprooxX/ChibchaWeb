<!-- Generado por scripts/ea_export.py desde Nuevo_Modelado_and-CL_05_12_2026_v17.qea. NO EDITAR A MANO: se regenera desde el modelo. -->


# DS-ACC-006 Realizar Autenticacion en Dos Pasos

- **ID estable:** `DS-ACC-006` · **ea_guid:** `{8E056A3C-EF2F-4952-B7D6-A80249556D03}`
- **Caso de uso:** CU-ACC-006 Realizar Autenticacion en Dos Pasos

DS-ACC-006: VerificacionCorreoDialog.verificar(…), incluido por ACC-004. Fuente: VerificacionCorreoDialog.java, VerificacionCorreoControlador.java, EnviarCodigoVerificacion.java, VerificarCodigo.java.

## Lifelines

| # | Lifeline | Tipo | Estereotipo | Clasificador | Nota |
|---|---|---|---|---|---|
| 1 | Usuario | Actor |  | Usuario | Persona que abre la aplicación. |
| 2 | registro | Sequence | boundary | CrearPerfilPanel | Campo registro de PanelAcceso. |
| 3 |  | Sequence | boundary | VerificacionCorreoDialog | Clase VerificacionCorreoDialog: método estático verificar. |
| 4 |  | Sequence | boundary | Componentes | Clase con métodos estáticos. |
| 5 | d | Sequence | boundary | VerificacionCorreoDialog | Diálogo modal; lo ejemplifica VerificacionCorreoDialog.verificar. |
| 6 | codigo | Sequence | boundary | CampoTexto | Campo codigo del diálogo. |
| 7 | raiz | Sequence | boundary | JPanel | Variable local del constructor. |
| 8 | centro | Sequence | boundary | JPanel | Variable local del constructor. |
| 9 | verificar | Sequence | boundary | Boton | Botón «Verificar» (variable local). |
| 10 | reenviar | Sequence | boundary | Boton | Botón «Reenviar código» (variable local). |
| 11 | cancelar | Sequence | boundary | Boton | Botón «Cancelar» (variable local). |
| 12 | p | Sequence | boundary | JPanel | Fila de botones de Componentes.filaBotones (cancelar, reenviar, verificar). |
| 13 | servicio | Sequence | boundary | VerificacionCorreoControlador | Campo servicio (PuertoVerificacionCorreo) del diálogo; lo ejemplificó servicios.verificacionCorreo (DS-ACC-004). |
| 14 | enviarCodigo | Sequence | control | ServicioAutenticacionEnDosPasos | EnviarCodigoVerificacion enviarCodigo = new EnviarCodigoVerificacion(parametros, reloj, new GeneradorCodigoAleatorio(), correo). |
| 15 | verificacion | Sequence | control | VerificacionEnCurso | Campo verificacion de VerificacionCorreoControlador (VerificacionEnCurso.para(correo), DS-ACC-004). |
| 16 | cuenta | Sequence | entity | Usuario | Cuenta provisional de la verificación: new Usuario(null, "") en VerificacionEnCurso.para (DS-ACC-004). |
| 17 | reloj | Sequence |  | RelojDelSistema | RelojDelSistema reloj = new RelojDelSistema(). |
| 18 |  | Sequence | control | LectorParametros | Clase con métodos estáticos (paquete de los casos de uso). |
| 19 | parametros | Sequence |  | RepositorioParametrosJpa | IRepositorioParametros parametros = new RepositorioParametrosJpa(fabrica). |
| 20 |  | Sequence | entity | ParametroSistema | Lo devuelve parametros.buscarPorCodigo; no tiene «create» en este diagrama porque lo ejemplifica el Repository. |
| 21 | e | Sequence | entity | CatalogoIncompleto | Cada «create» está en una rama excluyente. |
| 22 | token | Sequence | entity | TokenSeguridad | Token de verificación de la cuenta: lo ejemplifica cuenta.emitirToken, o es el vigente que devuelve buscarTokenVigente. |
| 23 |  | Sequence | entity | TokenSeguridad | Clase TokenSeguridad: método estático hashDe. |
| 24 |  | Sequence |  | GeneradorCodigoAleatorio | new GeneradorCodigoAleatorio(), argumento de EnviarCodigoVerificacion (campo generador). |
| 25 | correo | Sequence |  | BandejaCorreoSimulada | BandejaCorreoSimulada correo = new BandejaCorreoSimulada(). |
| 26 |  | Sequence | control | ErrorRed | Excepción de la Capa de Servicios (puerto INotificador). |
| 27 |  | Sequence |  | CorreoSimulado | Correo que guarda la bandeja simulada. |
| 28 | r | Sequence | control | ResultadoVerificacionCorreo | Record; cada «create» está en una rama excluyente. |
| 29 | ex | Sequence | boundary | ExcepcionNegocio | La lanza VerificacionCorreoControlador; el diálogo la atrapa como ex. |
| 30 | ex | Sequence | boundary | ExcepcionRed | La lanza VerificacionCorreoControlador; el diálogo la atrapa como ex. |
| 31 | bandeja | Sequence | boundary | PuertoBandejaCorreo | PuertoBandejaCorreo bandeja = destinatario -> correo.ultimoPara(destinatario).map(…): lambda de App.componerServicios; no tiene clase propia, por eso no tiene « |
| 32 |  | Sequence | boundary | CorreoEnviado | NotificadorCorreo.CorreoEnviado que arma la lambda bandeja. |
| 33 |  | Sequence | boundary | Mensajes | Clase con métodos estáticos (diálogos). |
| 34 |  | Sequence |  | Integer | java.lang.Integer (métodos estáticos). |
| 35 | verificarCodigo | Sequence | control | ServicioAutenticacionEnDosPasos | VerificarCodigo verificarCodigo = new VerificarCodigo(parametros, reloj). |
| 36 | e | Sequence | entity | CatalogoIncompleto | La ejemplifica LectorParametros dentro de VerificarCodigo.ejecutar. |
| 37 | r | Sequence | control | ResultadoVerificacionCorreo | Record que devuelve VerificarCodigo.ejecutar; cada «create» está en una rama excluyente. |
| 38 | ex | Sequence | boundary | ExcepcionNegocio | La lanza VerificacionCorreoControlador.validar; el diálogo la atrapa como ex. |
| 39 | e | Sequence | entity | CatalogoIncompleto | Cada «create» está en una rama excluyente. |
| 40 | token | Sequence | entity | TokenSeguridad | Token de verificación de la cuenta: lo ejemplifica cuenta.emitirToken, o es el vigente que devuelve buscarTokenVigente. |
| 41 |  | Sequence | control | ErrorRed | Excepción de la Capa de Servicios (puerto INotificador). |
| 42 |  | Sequence |  | CorreoSimulado | Correo que guarda la bandeja simulada. |
| 43 | r | Sequence | control | ResultadoVerificacionCorreo | Record; cada «create» está en una rama excluyente. |
| 44 | ex | Sequence | boundary | ExcepcionNegocio | La lanza VerificacionCorreoControlador; el diálogo la atrapa como ex. |
| 45 | ex | Sequence | boundary | ExcepcionRed | La lanza VerificacionCorreoControlador; el diálogo la atrapa como ex. |
| 46 |  | Sequence | boundary | CorreoEnviado | NotificadorCorreo.CorreoEnviado que arma la lambda bandeja. |

## Fragmentos combinados

- **loop** [b : botones] — 
- **Boundary try**  — VerificacionCorreoDialog.enviar(): try { c = servicio.enviarCodigo(); … return true; } catch (ExcepcionNegocio ex) { … } catch (ExcepcionRed ex) { … }
- **Boundary try**  — EnviarCodigoVerificacion.ejecutar(): try / catch (ErrorRed) / catch (ErrorAccesoDatos | CatalogoIncompleto).
- **alt** [Optional vacío] | [else] — 
- **Boundary try**  — ParametroSistema.comoEntero(): try / catch (NumberFormatException e).
- **opt** [catch (NumberFormatException e)] — 
- **alt** [Optional vacío] | [else] — 
- **Boundary try**  — ParametroSistema.comoEntero(): try / catch (NumberFormatException e).
- **opt** [catch (NumberFormatException e)] — 
- **alt** [Optional vacío] | [else] — 
- **Boundary try**  — ParametroSistema.comoEntero(): try / catch (NumberFormatException e).
- **opt** [catch (NumberFormatException e)] — 
- **opt** [hay token vigente] — 
- **break** [llegoAlLimite  FE-2] — DA-ACC-006: ¿Envíos realizados < 5? = No.
- **alt** [vigente.isPresent()] | [else] — Reenvío: el token vigente recibe el código nuevo y conserva envíos e intentos.
- **break** [Boolean.getBoolean("chibchaweb.simularErrorRed")] — Error de red simulado.
- **alt** [catch (ErrorRed e)  FE-4] | [catch (ErrorAccesoDatos | CatalogoIncompleto e)] — 
- **alt** [r.codigo() == CodigoVerificacionCorreo.LIMITE_ENVIOS] | [!r.exitoso()] | [else] — 
- **alt** [correo presente] | [else] — 
- **alt** [catch (ExcepcionNegocio ex)  FE-2] | [catch (ExcepcionRed ex)  FE-4] — 
- **break** [!d.enviar()] — No se pudo enviar el código: el correo queda sin verificar.
- **loop** [mientras el diálogo esté abierto] — 
- **alt** [el usuario pulsa «Verificar» (o Enter)] | [el usuario pulsa «Reenviar código»  FA] | [el usuario pulsa «Cancelar»] — 
- **Boundary try**  — VerificacionCorreoDialog.verificar(): try { if (servicio.validar(codigo.valor())) { … } … } catch (ExcepcionNegocio ex) { … }
- **Boundary try**  — VerificarCodigo.ejecutar(): try / catch (ErrorAccesoDatos | CatalogoIncompleto e).
- **alt** [Optional vacío] | [else] — 
- **Boundary try**  — ParametroSistema.comoEntero(): try / catch (NumberFormatException e).
- **opt** [catch (NumberFormatException e)] — 
- **break** [vigente.isEmpty()  FE-1] — Sin código vigente (vencido o nunca enviado).
- **break** [token.superaMaximoIntentos(maximoIntentos)  FE-5] — 
- **alt** [token.coincide(codigo)  FP] | [else  FE-1] — DA-ACC-006: «Registrar correo como verificado».
- **opt** [catch (ErrorAccesoDatos | CatalogoIncompleto e)] — 
- **break** [INTENTOS_AGOTADOS || ERROR_DATOS] — 
- **alt** [servicio.validar(codigo.valor())  FP] | [else  FE-1] — 
- **alt** [servicio.getIntentosRestantes() <= 0] | [else] — 
- **opt** [catch (ExcepcionNegocio ex)  FE-5] — 
- **Boundary try**  — VerificacionCorreoDialog.enviar(): try { c = servicio.enviarCodigo(); … return true; } catch (ExcepcionNegocio ex) { … } catch (ExcepcionRed ex) { … }
- **Boundary try**  — EnviarCodigoVerificacion.ejecutar(): try / catch (ErrorRed) / catch (ErrorAccesoDatos | CatalogoIncompleto).
- **alt** [Optional vacío] | [else] — 
- **Boundary try**  — ParametroSistema.comoEntero(): try / catch (NumberFormatException e).
- **opt** [catch (NumberFormatException e)] — 
- **alt** [Optional vacío] | [else] — 
- **Boundary try**  — ParametroSistema.comoEntero(): try / catch (NumberFormatException e).
- **opt** [catch (NumberFormatException e)] — 
- **alt** [Optional vacío] | [else] — 
- **Boundary try**  — ParametroSistema.comoEntero(): try / catch (NumberFormatException e).
- **opt** [catch (NumberFormatException e)] — 
- **opt** [hay token vigente] — 
- **break** [llegoAlLimite  FE-2] — DA-ACC-006: ¿Envíos realizados < 5? = No.
- **alt** [vigente.isPresent()] | [else] — Reenvío: el token vigente recibe el código nuevo y conserva envíos e intentos.
- **break** [Boolean.getBoolean("chibchaweb.simularErrorRed")] — Error de red simulado.
- **alt** [catch (ErrorRed e)  FE-4] | [catch (ErrorAccesoDatos | CatalogoIncompleto e)] — 
- **alt** [r.codigo() == CodigoVerificacionCorreo.LIMITE_ENVIOS] | [!r.exitoso()] | [else] — 
- **alt** [correo presente] | [else] — 
- **alt** [catch (ExcepcionNegocio ex)  FE-2] | [catch (ExcepcionRed ex)  FE-4] — 

## Mensajes

| # | Desde | Hacia | Mensaje | Tipo | Fragmento(s) |
|---|---|---|---|---|---|
| 1 | gate «verificar» del borde del diagrama | : VerificacionCorreoDialog | verificar(this, datos.correo, acceso.servicios().verificacionCorreo(datos.correo)) | Synchronous |  |
| 2 | : VerificacionCorreoDialog | : Componentes | ventanaDe(padre) | Synchronous |  |
| 3 | : Componentes | : VerificacionCorreoDialog | w: Window | retorno |  |
| 4 | : VerificacionCorreoDialog | d : VerificacionCorreoDialog | «create» VerificacionCorreoDialog(w, correo, servicio) | Synchronous · new |  |
| 5 | d : VerificacionCorreoDialog | d : VerificacionCorreoDialog | super(padre, "Verificación de correo electrónico", ModalityType.APPLICATION_MODAL) | Synchronous |  |
| 6 | d : VerificacionCorreoDialog | codigo : CampoTexto | «create» CampoTexto("000000", 8) | Synchronous · new |  |
| 7 | d : VerificacionCorreoDialog | raiz : JPanel | «create» JPanel(new BorderLayout(0, 16)) | Synchronous · new |  |
| 8 | d : VerificacionCorreoDialog | centro : JPanel | «create» JPanel(new BorderLayout(0, 12)) | Synchronous · new |  |
| 9 | d : VerificacionCorreoDialog | centro : JPanel | add(codigo, BorderLayout.CENTER) | Synchronous |  |
| 10 | d : VerificacionCorreoDialog | raiz : JPanel | add(centro, BorderLayout.CENTER) | Synchronous |  |
| 11 | d : VerificacionCorreoDialog | verificar : Boton | «create» Boton("Verificar", Boton.Variante.PRIMARIO, e -> verificar()) | Synchronous · new |  |
| 12 | d : VerificacionCorreoDialog | reenviar : Boton | «create» Boton("Reenviar código", Boton.Variante.SECUNDARIO, e -> enviar()) | Synchronous · new |  |
| 13 | d : VerificacionCorreoDialog | cancelar : Boton | «create» Boton("Cancelar", Boton.Variante.SECUNDARIO, e -> dispose()) | Synchronous · new |  |
| 14 | d : VerificacionCorreoDialog | : Componentes | filaBotones(FlowLayout.RIGHT, cancelar, reenviar, verificar) | Synchronous |  |
| 15 | : Componentes | p : JPanel | «create» JPanel(new FlowLayout(alineacion, 10, 0)) | Synchronous · new |  |
| 16 | : Componentes | p : JPanel | add(cancelar) | Synchronous | loop [b : botones] |
| 17 | : Componentes | p : JPanel | add(reenviar) | Synchronous | loop [b : botones] |
| 18 | : Componentes | p : JPanel | add(verificar) | Synchronous | loop [b : botones] |
| 19 | : Componentes | d : VerificacionCorreoDialog | p: JPanel | retorno |  |
| 20 | d : VerificacionCorreoDialog | raiz : JPanel | add(Componentes.filaBotones(…), BorderLayout.SOUTH) | Synchronous |  |
| 21 | d : VerificacionCorreoDialog | d : VerificacionCorreoDialog | getRootPane().setDefaultButton(verificar) | Synchronous |  |
| 22 | d : VerificacionCorreoDialog | d : VerificacionCorreoDialog | setContentPane(raiz) | Synchronous |  |
| 23 | d : VerificacionCorreoDialog | d : VerificacionCorreoDialog | pack() | Synchronous |  |
| 24 | : VerificacionCorreoDialog | d : VerificacionCorreoDialog | enviar() | Synchronous |  |
| 25 | d : VerificacionCorreoDialog | servicio : VerificacionCorreoControlador | enviarCodigo() | Synchronous | Boundary try |
| 26 | servicio : VerificacionCorreoControlador | enviarCodigo : ServicioAutenticacionEnDosPasos | enviarCodigo(verificacion) | Synchronous | Boundary try |
| 27 | enviarCodigo : ServicioAutenticacionEnDosPasos | verificacion : VerificacionEnCurso | cuenta() | Synchronous | Boundary try › Boundary try |
| 28 | enviarCodigo : ServicioAutenticacionEnDosPasos | verificacion : VerificacionEnCurso | correo() | Synchronous | Boundary try › Boundary try |
| 29 | enviarCodigo : ServicioAutenticacionEnDosPasos | enviarCodigo : ServicioAutenticacionEnDosPasos | enviar(verificacion.cuenta(), verificacion.correo()) | Synchronous | Boundary try › Boundary try |
| 30 | enviarCodigo : ServicioAutenticacionEnDosPasos | reloj : RelojDelSistema | ahora() | Synchronous | Boundary try › Boundary try |
| 31 | enviarCodigo : ServicioAutenticacionEnDosPasos | : LectorParametros | entero(parametros, ParametroSistema.MAX_ENVIOS_CODIGO) | Synchronous | Boundary try › Boundary try |
| 32 | : LectorParametros | parametros : RepositorioParametrosJpa | buscarPorCodigo(codigo) | Synchronous | Boundary try › Boundary try |
| 33 | parametros : RepositorioParametrosJpa | : LectorParametros | Optional<ParametroSistema> | retorno | Boundary try › Boundary try |
| 34 | : LectorParametros | e : CatalogoIncompleto | «create» CatalogoIncompleto("Falta el parámetro " + codigo + ".") | Synchronous · new | Boundary try › Boundary try › alt [Optional vacío] |
| 35 | : LectorParametros | enviarCodigo : ServicioAutenticacionEnDosPasos | throw CatalogoIncompleto | retorno | Boundary try › Boundary try › alt [Optional vacío] |
| 36 | : LectorParametros | : ParametroSistema | comoEntero() | Synchronous | Boundary try › Boundary try › alt [else] |
| 37 | : ParametroSistema | : Integer | parseInt(valor.trim()) | Synchronous | Boundary try › Boundary try › alt [else] › Boundary try |
| 38 | : Integer | : ParametroSistema | int | retorno | Boundary try › Boundary try › alt [else] › Boundary try |
| 39 | : ParametroSistema | e : CatalogoIncompleto | «create» CatalogoIncompleto("El parámetro " + codigo() + " no es numérico: " + valor + ".") | Synchronous · new | Boundary try › Boundary try › alt [else] › opt [catch (NumberFormatException e)] |
| 40 | : ParametroSistema | enviarCodigo : ServicioAutenticacionEnDosPasos | throw CatalogoIncompleto | retorno | Boundary try › Boundary try › alt [else] › opt [catch (NumberFormatException e)] |
| 41 | : ParametroSistema | : LectorParametros | int | retorno | Boundary try › Boundary try › alt [else] |
| 42 | : LectorParametros | enviarCodigo : ServicioAutenticacionEnDosPasos | entero: int | retorno | Boundary try › Boundary try |
| 43 | enviarCodigo : ServicioAutenticacionEnDosPasos | : LectorParametros | entero(parametros, ParametroSistema.VIGENCIA_TOKEN_MINUTOS) | Synchronous | Boundary try › Boundary try |
| 44 | : LectorParametros | parametros : RepositorioParametrosJpa | buscarPorCodigo(codigo) | Synchronous | Boundary try › Boundary try |
| 45 | parametros : RepositorioParametrosJpa | : LectorParametros | Optional<ParametroSistema> | retorno | Boundary try › Boundary try |
| 46 | : LectorParametros | e : CatalogoIncompleto | «create» CatalogoIncompleto("Falta el parámetro " + codigo + ".") | Synchronous · new | Boundary try › Boundary try › alt [Optional vacío] |
| 47 | : LectorParametros | enviarCodigo : ServicioAutenticacionEnDosPasos | throw CatalogoIncompleto | retorno | Boundary try › Boundary try › alt [Optional vacío] |
| 48 | : LectorParametros | : ParametroSistema | comoEntero() | Synchronous | Boundary try › Boundary try › alt [else] |
| 49 | : ParametroSistema | : Integer | parseInt(valor.trim()) | Synchronous | Boundary try › Boundary try › alt [else] › Boundary try |
| 50 | : Integer | : ParametroSistema | int | retorno | Boundary try › Boundary try › alt [else] › Boundary try |
| 51 | : ParametroSistema | e : CatalogoIncompleto | «create» CatalogoIncompleto("El parámetro " + codigo() + " no es numérico: " + valor + ".") | Synchronous · new | Boundary try › Boundary try › alt [else] › opt [catch (NumberFormatException e)] |
| 52 | : ParametroSistema | enviarCodigo : ServicioAutenticacionEnDosPasos | throw CatalogoIncompleto | retorno | Boundary try › Boundary try › alt [else] › opt [catch (NumberFormatException e)] |
| 53 | : ParametroSistema | : LectorParametros | int | retorno | Boundary try › Boundary try › alt [else] |
| 54 | : LectorParametros | enviarCodigo : ServicioAutenticacionEnDosPasos | entero: int | retorno | Boundary try › Boundary try |
| 55 | enviarCodigo : ServicioAutenticacionEnDosPasos | : LectorParametros | entero(parametros, ParametroSistema.MAX_INTENTOS_CODIGO) | Synchronous | Boundary try › Boundary try |
| 56 | : LectorParametros | parametros : RepositorioParametrosJpa | buscarPorCodigo(codigo) | Synchronous | Boundary try › Boundary try |
| 57 | parametros : RepositorioParametrosJpa | : LectorParametros | Optional<ParametroSistema> | retorno | Boundary try › Boundary try |
| 58 | : LectorParametros | e : CatalogoIncompleto | «create» CatalogoIncompleto("Falta el parámetro " + codigo + ".") | Synchronous · new | Boundary try › Boundary try › alt [Optional vacío] |
| 59 | : LectorParametros | enviarCodigo : ServicioAutenticacionEnDosPasos | throw CatalogoIncompleto | retorno | Boundary try › Boundary try › alt [Optional vacío] |
| 60 | : LectorParametros | : ParametroSistema | comoEntero() | Synchronous | Boundary try › Boundary try › alt [else] |
| 61 | : ParametroSistema | : Integer | parseInt(valor.trim()) | Synchronous | Boundary try › Boundary try › alt [else] › Boundary try |
| 62 | : Integer | : ParametroSistema | int | retorno | Boundary try › Boundary try › alt [else] › Boundary try |
| 63 | : ParametroSistema | e : CatalogoIncompleto | «create» CatalogoIncompleto("El parámetro " + codigo() + " no es numérico: " + valor + ".") | Synchronous · new | Boundary try › Boundary try › alt [else] › opt [catch (NumberFormatException e)] |
| 64 | : ParametroSistema | enviarCodigo : ServicioAutenticacionEnDosPasos | throw CatalogoIncompleto | retorno | Boundary try › Boundary try › alt [else] › opt [catch (NumberFormatException e)] |
| 65 | : ParametroSistema | : LectorParametros | int | retorno | Boundary try › Boundary try › alt [else] |
| 66 | : LectorParametros | enviarCodigo : ServicioAutenticacionEnDosPasos | entero: int | retorno | Boundary try › Boundary try |
| 67 | enviarCodigo : ServicioAutenticacionEnDosPasos | cuenta : Usuario | buscarTokenVigente(TipoToken.VERIFICACION_CORREO, ahora) | Synchronous | Boundary try › Boundary try |
| 68 | enviarCodigo : ServicioAutenticacionEnDosPasos | token : TokenSeguridad | superaMaximoEnvios(maximoEnvios) | Synchronous | Boundary try › Boundary try › opt [hay token vigente] |
| 69 | enviarCodigo : ServicioAutenticacionEnDosPasos | r : ResultadoVerificacionCorreo | «create» ResultadoVerificacionCorreo(CodigoVerificacionCorreo.LIMITE_ENVIOS, MENSAJE_LIMITE.formatted(maximoEnvios), maximoEnvios, 0) | Synchronous · new | Boundary try › Boundary try › break [llegoAlLimite FE-2] |
| 70 | enviarCodigo : ServicioAutenticacionEnDosPasos | : GeneradorCodigoAleatorio | generar() | Synchronous | Boundary try › Boundary try |
| 71 | : GeneradorCodigoAleatorio | enviarCodigo : ServicioAutenticacionEnDosPasos | codigo: String | retorno | Boundary try › Boundary try |
| 72 | enviarCodigo : ServicioAutenticacionEnDosPasos | : TokenSeguridad | hashDe(codigo) | Synchronous | Boundary try › Boundary try |
| 73 | enviarCodigo : ServicioAutenticacionEnDosPasos | cuenta : Usuario | emitirToken(TipoToken.VERIFICACION_CORREO, TokenSeguridad.hashDe(codigo), ahora, vigenciaMinutos) | Synchronous | Boundary try › Boundary try |
| 74 | cuenta : Usuario | cuenta : Usuario | removerTokensVencidos(emision) | Synchronous | Boundary try › Boundary try |
| 75 | cuenta : Usuario | cuenta : Usuario | buscarTokenVigente(tipo, emision) | Synchronous | Boundary try › Boundary try |
| 76 | cuenta : Usuario | token : TokenSeguridad | renovarCodigo(codigoHash, emision, vigenciaMinutos) | Synchronous | Boundary try › Boundary try › alt [vigente.isPresent()] |
| 77 | cuenta : Usuario | token : TokenSeguridad | «create» TokenSeguridad(null, tipo, codigoHash, emision, vigenciaMinutos) | Synchronous · new | Boundary try › Boundary try › alt [else] |
| 78 | cuenta : Usuario | enviarCodigo : ServicioAutenticacionEnDosPasos | token: TokenSeguridad | retorno | Boundary try › Boundary try |
| 79 | enviarCodigo : ServicioAutenticacionEnDosPasos | token : TokenSeguridad | registrarEnvio() | Synchronous | Boundary try › Boundary try |
| 80 | enviarCodigo : ServicioAutenticacionEnDosPasos | correo : BandejaCorreoSimulada | enviarCodigoVerificacion(correo, codigo) | Synchronous | Boundary try › Boundary try |
| 81 | correo : BandejaCorreoSimulada | : ErrorRed | «create» ErrorRed(MENSAJE_SIN_RED) | Synchronous · new | Boundary try › Boundary try › break [Boolean.getBoolean("chibchaweb.simularErrorRed")] |
| 82 | correo : BandejaCorreoSimulada | enviarCodigo : ServicioAutenticacionEnDosPasos | throw ErrorRed | retorno | Boundary try › Boundary try › break [Boolean.getBoolean("chibchaweb.simularErrorRed")] |
| 83 | correo : BandejaCorreoSimulada | : CorreoSimulado | «create» CorreoSimulado(correo, ASUNTO_CODIGO, "Su código de verificación es " + codigo + ".") | Synchronous · new | Boundary try › Boundary try |
| 84 | enviarCodigo : ServicioAutenticacionEnDosPasos | token : TokenSeguridad | enviosRealizados() | Synchronous | Boundary try › Boundary try |
| 85 | enviarCodigo : ServicioAutenticacionEnDosPasos | token : TokenSeguridad | intentosRestantes(maximoIntentos) | Synchronous | Boundary try › Boundary try |
| 86 | enviarCodigo : ServicioAutenticacionEnDosPasos | r : ResultadoVerificacionCorreo | «create» ResultadoVerificacionCorreo(CodigoVerificacionCorreo.CODIGO_ENVIADO, "", token.enviosRealizados(), token.intentosRestantes(maximoIntentos)) | Synchronous · new | Boundary try › Boundary try |
| 87 | enviarCodigo : ServicioAutenticacionEnDosPasos | r : ResultadoVerificacionCorreo | «create» ResultadoVerificacionCorreo(CodigoVerificacionCorreo.ERROR_RED, e.getMessage(), 0, 0) | Synchronous · new | Boundary try › alt [catch (ErrorRed e) FE-4] |
| 88 | enviarCodigo : ServicioAutenticacionEnDosPasos | r : ResultadoVerificacionCorreo | «create» ResultadoVerificacionCorreo(CodigoVerificacionCorreo.ERROR_DATOS, e.getMessage(), 0, 0) | Synchronous · new | Boundary try › alt [catch (ErrorAccesoDatos \| CatalogoIncompleto e)] |
| 89 | enviarCodigo : ServicioAutenticacionEnDosPasos | servicio : VerificacionCorreoControlador | r: ResultadoVerificacionCorreo | retorno | Boundary try |
| 90 | servicio : VerificacionCorreoControlador | r : ResultadoVerificacionCorreo | codigo() | Synchronous | Boundary try |
| 91 | servicio : VerificacionCorreoControlador | r : ResultadoVerificacionCorreo | mensaje() | Synchronous | Boundary try › alt [r.codigo() == CodigoVerificacionCorreo.LIMITE_ENVIOS] |
| 92 | servicio : VerificacionCorreoControlador | ex : ExcepcionNegocio | «create» ExcepcionNegocio(r.mensaje()) | Synchronous · new | Boundary try › alt [r.codigo() == CodigoVerificacionCorreo.LIMITE_ENVIOS] |
| 93 | servicio : VerificacionCorreoControlador | d : VerificacionCorreoDialog | throw ExcepcionNegocio | retorno | Boundary try › alt [r.codigo() == CodigoVerificacionCorreo.LIMITE_ENVIOS] |
| 94 | servicio : VerificacionCorreoControlador | r : ResultadoVerificacionCorreo | exitoso() | Synchronous | Boundary try › alt [!r.exitoso()] |
| 95 | servicio : VerificacionCorreoControlador | r : ResultadoVerificacionCorreo | mensaje() | Synchronous | Boundary try › alt [!r.exitoso()] |
| 96 | servicio : VerificacionCorreoControlador | ex : ExcepcionRed | «create» ExcepcionRed(r.mensaje()) | Synchronous · new | Boundary try › alt [!r.exitoso()] |
| 97 | servicio : VerificacionCorreoControlador | d : VerificacionCorreoDialog | throw ExcepcionRed | retorno | Boundary try › alt [!r.exitoso()] |
| 98 | servicio : VerificacionCorreoControlador | servicio : VerificacionCorreoControlador | recordar(r) | Synchronous | Boundary try › alt [else] |
| 99 | servicio : VerificacionCorreoControlador | r : ResultadoVerificacionCorreo | enviosRealizados() | Synchronous | Boundary try › alt [else] |
| 100 | servicio : VerificacionCorreoControlador | r : ResultadoVerificacionCorreo | intentosRestantes() | Synchronous | Boundary try › alt [else] |
| 101 | servicio : VerificacionCorreoControlador | verificacion : VerificacionEnCurso | correo() | Synchronous | Boundary try › alt [else] |
| 102 | servicio : VerificacionCorreoControlador | bandeja : PuertoBandejaCorreo | ultimoPara(verificacion.correo()) | Synchronous | Boundary try › alt [else] |
| 103 | bandeja : PuertoBandejaCorreo | correo : BandejaCorreoSimulada | ultimoPara(destinatario) | Synchronous | Boundary try › alt [else] |
| 104 | correo : BandejaCorreoSimulada | bandeja : PuertoBandejaCorreo | Optional<CorreoSimulado> | retorno | Boundary try › alt [else] |
| 105 | bandeja : PuertoBandejaCorreo | : CorreoSimulado | destinatario() | Synchronous | Boundary try › alt [else] › alt [correo presente] |
| 106 | bandeja : PuertoBandejaCorreo | : CorreoSimulado | asunto() | Synchronous | Boundary try › alt [else] › alt [correo presente] |
| 107 | bandeja : PuertoBandejaCorreo | : CorreoSimulado | cuerpo() | Synchronous | Boundary try › alt [else] › alt [correo presente] |
| 108 | bandeja : PuertoBandejaCorreo | : CorreoEnviado | «create» CorreoEnviado(c.destinatario(), c.asunto(), c.cuerpo()) | Synchronous · new | Boundary try › alt [else] › alt [correo presente] |
| 109 | bandeja : PuertoBandejaCorreo | servicio : VerificacionCorreoControlador | throw IllegalStateException | retorno | Boundary try › alt [else] › alt [else] |
| 110 | bandeja : PuertoBandejaCorreo | servicio : VerificacionCorreoControlador | c: CorreoEnviado | retorno | Boundary try › alt [else] |
| 111 | servicio : VerificacionCorreoControlador | d : VerificacionCorreoDialog | c: CorreoEnviado | retorno | Boundary try › alt [else] |
| 112 | d : VerificacionCorreoDialog | d : VerificacionCorreoDialog | buzon.setText("<html>Bandeja simulada · " + c.destinatario + "" + c.cuerpo + "</html>") | Synchronous | Boundary try |
| 113 | d : VerificacionCorreoDialog | codigo : CampoTexto | setText("") | Synchronous | Boundary try |
| 114 | d : VerificacionCorreoDialog | d : VerificacionCorreoDialog | actualizarEstado() | Synchronous | Boundary try |
| 115 | d : VerificacionCorreoDialog | servicio : VerificacionCorreoControlador | getIntentosRestantes() | Synchronous | Boundary try |
| 116 | d : VerificacionCorreoDialog | servicio : VerificacionCorreoControlador | getEnviosRealizados() | Synchronous | Boundary try |
| 117 | d : VerificacionCorreoDialog | d : VerificacionCorreoDialog | estado.setText("Intentos restantes: " + … + " de " + ServicioVerificacionCorreo.MAX_ENVIOS) | Synchronous | Boundary try |
| 118 | d : VerificacionCorreoDialog | : VerificacionCorreoDialog | true | retorno | Boundary try |
| 119 | d : VerificacionCorreoDialog | ex : ExcepcionNegocio | getMessage() | Synchronous | alt [catch (ExcepcionNegocio ex) FE-2] |
| 120 | d : VerificacionCorreoDialog | : Mensajes | advertencia(this, "Límite de envíos alcanzado", ex.getMessage()) | Synchronous | alt [catch (ExcepcionNegocio ex) FE-2] |
| 121 | d : VerificacionCorreoDialog | d : VerificacionCorreoDialog | dispose() | Synchronous | alt [catch (ExcepcionNegocio ex) FE-2] |
| 122 | d : VerificacionCorreoDialog | : VerificacionCorreoDialog | false | retorno | alt [catch (ExcepcionNegocio ex) FE-2] |
| 123 | d : VerificacionCorreoDialog | ex : ExcepcionRed | getMessage() | Synchronous | alt [catch (ExcepcionRed ex) FE-4] |
| 124 | d : VerificacionCorreoDialog | : Mensajes | errorRed(this, ex.getMessage()) | Synchronous | alt [catch (ExcepcionRed ex) FE-4] |
| 125 | d : VerificacionCorreoDialog | d : VerificacionCorreoDialog | dispose() | Synchronous | alt [catch (ExcepcionRed ex) FE-4] |
| 126 | d : VerificacionCorreoDialog | : VerificacionCorreoDialog | false | retorno | alt [catch (ExcepcionRed ex) FE-4] |
| 127 | : VerificacionCorreoDialog | registro : CrearPerfilPanel | false | retorno | break [!d.enviar()] |
| 128 | : VerificacionCorreoDialog | d : VerificacionCorreoDialog | pack() | Synchronous |  |
| 129 | : VerificacionCorreoDialog | d : VerificacionCorreoDialog | setVisible(true) | Synchronous |  |
| 130 | Usuario | codigo : CampoTexto | escribe el código recibido() | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Verificar» (o Enter)] |
| 131 | Usuario | verificar : Boton | clic en «Verificar»() | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Verificar» (o Enter)] |
| 132 | verificar : Boton | d : VerificacionCorreoDialog | verificar() | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Verificar» (o Enter)] |
| 133 | d : VerificacionCorreoDialog | codigo : CampoTexto | valor() | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Verificar» (o Enter)] › Boundary try |
| 134 | d : VerificacionCorreoDialog | servicio : VerificacionCorreoControlador | validar(codigo.valor()) | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Verificar» (o Enter)] › Boundary try |
| 135 | servicio : VerificacionCorreoControlador | verificarCodigo : ServicioAutenticacionEnDosPasos | verificarCodigo(verificacion, codigo) | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Verificar» (o Enter)] › Boundary try |
| 136 | verificarCodigo : ServicioAutenticacionEnDosPasos | verificacion : VerificacionEnCurso | cuenta() | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Verificar» (o Enter)] › Boundary try › Boundary try |
| 137 | verificarCodigo : ServicioAutenticacionEnDosPasos | verificarCodigo : ServicioAutenticacionEnDosPasos | verificar(verificacion.cuenta(), codigo) | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Verificar» (o Enter)] › Boundary try › Boundary try |
| 138 | verificarCodigo : ServicioAutenticacionEnDosPasos | reloj : RelojDelSistema | ahora() | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Verificar» (o Enter)] › Boundary try › Boundary try |
| 139 | verificarCodigo : ServicioAutenticacionEnDosPasos | : LectorParametros | entero(parametros, ParametroSistema.MAX_INTENTOS_CODIGO) | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Verificar» (o Enter)] › Boundary try › Boundary try |
| 140 | : LectorParametros | parametros : RepositorioParametrosJpa | buscarPorCodigo(codigo) | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Verificar» (o Enter)] › Boundary try › Boundary try |
| 141 | parametros : RepositorioParametrosJpa | : LectorParametros | Optional<ParametroSistema> | retorno | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Verificar» (o Enter)] › Boundary try › Boundary try |
| 142 | : LectorParametros | e : CatalogoIncompleto | «create» CatalogoIncompleto("Falta el parámetro " + codigo + ".") | Synchronous · new | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Verificar» (o Enter)] › Boundary try › Boundary try › alt [Optional vacío] |
| 143 | : LectorParametros | verificarCodigo : ServicioAutenticacionEnDosPasos | throw CatalogoIncompleto | retorno | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Verificar» (o Enter)] › Boundary try › Boundary try › alt [Optional vacío] |
| 144 | : LectorParametros | : ParametroSistema | comoEntero() | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Verificar» (o Enter)] › Boundary try › Boundary try › alt [else] |
| 145 | : ParametroSistema | : Integer | parseInt(valor.trim()) | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Verificar» (o Enter)] › Boundary try › Boundary try › alt [else] › Boundary try |
| 146 | : Integer | : ParametroSistema | int | retorno | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Verificar» (o Enter)] › Boundary try › Boundary try › alt [else] › Boundary try |
| 147 | : ParametroSistema | e : CatalogoIncompleto | «create» CatalogoIncompleto("El parámetro " + codigo() + " no es numérico: " + valor + ".") | Synchronous · new | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Verificar» (o Enter)] › Boundary try › Boundary try › alt [else] › opt [catch (NumberFormatException e)] |
| 148 | : ParametroSistema | verificarCodigo : ServicioAutenticacionEnDosPasos | throw CatalogoIncompleto | retorno | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Verificar» (o Enter)] › Boundary try › Boundary try › alt [else] › opt [catch (NumberFormatException e)] |
| 149 | : ParametroSistema | : LectorParametros | int | retorno | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Verificar» (o Enter)] › Boundary try › Boundary try › alt [else] |
| 150 | : LectorParametros | verificarCodigo : ServicioAutenticacionEnDosPasos | entero: int | retorno | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Verificar» (o Enter)] › Boundary try › Boundary try |
| 151 | verificarCodigo : ServicioAutenticacionEnDosPasos | cuenta : Usuario | buscarTokenVigente(TipoToken.VERIFICACION_CORREO, ahora) | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Verificar» (o Enter)] › Boundary try › Boundary try |
| 152 | cuenta : Usuario | verificarCodigo : ServicioAutenticacionEnDosPasos | vigente: Optional<TokenSeguridad> | retorno | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Verificar» (o Enter)] › Boundary try › Boundary try |
| 153 | verificarCodigo : ServicioAutenticacionEnDosPasos | verificarCodigo : ServicioAutenticacionEnDosPasos | invalido(0, maximoIntentos) | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Verificar» (o Enter)] › Boundary try › Boundary try › break [vigente.isEmpty() FE-1] |
| 154 | verificarCodigo : ServicioAutenticacionEnDosPasos | r : ResultadoVerificacionCorreo | «create» ResultadoVerificacionCorreo(CodigoVerificacionCorreo.CODIGO_INVALIDO, MENSAJE_INVALIDO, envios, restantes) | Synchronous · new | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Verificar» (o Enter)] › Boundary try › Boundary try › break [vigente.isEmpty() FE-1] |
| 155 | verificarCodigo : ServicioAutenticacionEnDosPasos | token : TokenSeguridad | superaMaximoIntentos(maximoIntentos) | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Verificar» (o Enter)] › Boundary try › Boundary try |
| 156 | verificarCodigo : ServicioAutenticacionEnDosPasos | token : TokenSeguridad | enviosRealizados() | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Verificar» (o Enter)] › Boundary try › Boundary try › break [token.superaMaximoIntentos(maximoIntentos) FE-5] |
| 157 | verificarCodigo : ServicioAutenticacionEnDosPasos | r : ResultadoVerificacionCorreo | «create» ResultadoVerificacionCorreo(CodigoVerificacionCorreo.INTENTOS_AGOTADOS, MENSAJE_AGOTADOS, token.enviosRealizados(), 0) | Synchronous · new | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Verificar» (o Enter)] › Boundary try › Boundary try › break [token.superaMaximoIntentos(maximoIntentos) FE-5] |
| 158 | verificarCodigo : ServicioAutenticacionEnDosPasos | token : TokenSeguridad | coincide(codigo) | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Verificar» (o Enter)] › Boundary try › Boundary try |
| 159 | verificarCodigo : ServicioAutenticacionEnDosPasos | token : TokenSeguridad | marcarUsado() | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Verificar» (o Enter)] › Boundary try › Boundary try › alt [token.coincide(codigo) FP] |
| 160 | verificarCodigo : ServicioAutenticacionEnDosPasos | cuenta : Usuario | activar() | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Verificar» (o Enter)] › Boundary try › Boundary try › alt [token.coincide(codigo) FP] |
| 161 | verificarCodigo : ServicioAutenticacionEnDosPasos | token : TokenSeguridad | enviosRealizados() | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Verificar» (o Enter)] › Boundary try › Boundary try › alt [token.coincide(codigo) FP] |
| 162 | verificarCodigo : ServicioAutenticacionEnDosPasos | token : TokenSeguridad | intentosRestantes(maximoIntentos) | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Verificar» (o Enter)] › Boundary try › Boundary try › alt [token.coincide(codigo) FP] |
| 163 | verificarCodigo : ServicioAutenticacionEnDosPasos | r : ResultadoVerificacionCorreo | «create» ResultadoVerificacionCorreo(CodigoVerificacionCorreo.CORREO_VERIFICADO, "", token.enviosRealizados(), token.intentosRestantes(maximoIntentos)) | Synchronous · new | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Verificar» (o Enter)] › Boundary try › Boundary try › alt [token.coincide(codigo) FP] |
| 164 | verificarCodigo : ServicioAutenticacionEnDosPasos | token : TokenSeguridad | registrarIntentoFallido() | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Verificar» (o Enter)] › Boundary try › Boundary try › alt [else FE-1] |
| 165 | verificarCodigo : ServicioAutenticacionEnDosPasos | token : TokenSeguridad | enviosRealizados() | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Verificar» (o Enter)] › Boundary try › Boundary try › alt [else FE-1] |
| 166 | verificarCodigo : ServicioAutenticacionEnDosPasos | token : TokenSeguridad | intentosRestantes(maximoIntentos) | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Verificar» (o Enter)] › Boundary try › Boundary try › alt [else FE-1] |
| 167 | verificarCodigo : ServicioAutenticacionEnDosPasos | verificarCodigo : ServicioAutenticacionEnDosPasos | invalido(token.enviosRealizados(), token.intentosRestantes(maximoIntentos)) | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Verificar» (o Enter)] › Boundary try › Boundary try › alt [else FE-1] |
| 168 | verificarCodigo : ServicioAutenticacionEnDosPasos | r : ResultadoVerificacionCorreo | «create» ResultadoVerificacionCorreo(CodigoVerificacionCorreo.CODIGO_INVALIDO, MENSAJE_INVALIDO, envios, restantes) | Synchronous · new | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Verificar» (o Enter)] › Boundary try › Boundary try › alt [else FE-1] |
| 169 | verificarCodigo : ServicioAutenticacionEnDosPasos | r : ResultadoVerificacionCorreo | «create» ResultadoVerificacionCorreo(CodigoVerificacionCorreo.ERROR_DATOS, e.getMessage(), 0, 0) | Synchronous · new | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Verificar» (o Enter)] › Boundary try › opt [catch (ErrorAccesoDatos \| CatalogoIncompleto e)] |
| 170 | verificarCodigo : ServicioAutenticacionEnDosPasos | servicio : VerificacionCorreoControlador | r: ResultadoVerificacionCorreo | retorno | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Verificar» (o Enter)] › Boundary try |
| 171 | servicio : VerificacionCorreoControlador | r : ResultadoVerificacionCorreo | codigo() | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Verificar» (o Enter)] › Boundary try |
| 172 | servicio : VerificacionCorreoControlador | r : ResultadoVerificacionCorreo | mensaje() | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Verificar» (o Enter)] › Boundary try › break [INTENTOS_AGOTADOS \|\| ERROR_DATOS] |
| 173 | servicio : VerificacionCorreoControlador | ex : ExcepcionNegocio | «create» ExcepcionNegocio(r.mensaje()) | Synchronous · new | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Verificar» (o Enter)] › Boundary try › break [INTENTOS_AGOTADOS \|\| ERROR_DATOS] |
| 174 | servicio : VerificacionCorreoControlador | d : VerificacionCorreoDialog | throw ExcepcionNegocio | retorno | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Verificar» (o Enter)] › Boundary try › break [INTENTOS_AGOTADOS \|\| ERROR_DATOS] |
| 175 | servicio : VerificacionCorreoControlador | servicio : VerificacionCorreoControlador | recordar(r) | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Verificar» (o Enter)] › Boundary try |
| 176 | servicio : VerificacionCorreoControlador | r : ResultadoVerificacionCorreo | enviosRealizados() | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Verificar» (o Enter)] › Boundary try |
| 177 | servicio : VerificacionCorreoControlador | r : ResultadoVerificacionCorreo | intentosRestantes() | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Verificar» (o Enter)] › Boundary try |
| 178 | servicio : VerificacionCorreoControlador | r : ResultadoVerificacionCorreo | exitoso() | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Verificar» (o Enter)] › Boundary try |
| 179 | servicio : VerificacionCorreoControlador | d : VerificacionCorreoDialog | boolean | retorno | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Verificar» (o Enter)] › Boundary try |
| 180 | d : VerificacionCorreoDialog | d : VerificacionCorreoDialog | dispose() | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Verificar» (o Enter)] › Boundary try › alt [servicio.validar(codigo.valor()) FP] |
| 181 | d : VerificacionCorreoDialog | codigo : CampoTexto | marcarError(true) | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Verificar» (o Enter)] › Boundary try › alt [else FE-1] |
| 182 | d : VerificacionCorreoDialog | d : VerificacionCorreoDialog | actualizarEstado() | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Verificar» (o Enter)] › Boundary try › alt [else FE-1] |
| 183 | d : VerificacionCorreoDialog | servicio : VerificacionCorreoControlador | getIntentosRestantes() | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Verificar» (o Enter)] › Boundary try › alt [else FE-1] |
| 184 | d : VerificacionCorreoDialog | servicio : VerificacionCorreoControlador | getEnviosRealizados() | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Verificar» (o Enter)] › Boundary try › alt [else FE-1] |
| 185 | d : VerificacionCorreoDialog | servicio : VerificacionCorreoControlador | getIntentosRestantes() | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Verificar» (o Enter)] › Boundary try › alt [else FE-1] |
| 186 | d : VerificacionCorreoDialog | : Mensajes | error(this, "Código inválido", "Se agotaron los intentos. El correo no fue verificado.") | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Verificar» (o Enter)] › Boundary try › alt [else FE-1] › alt [servicio.getIntentosRestantes() <= 0] |
| 187 | d : VerificacionCorreoDialog | d : VerificacionCorreoDialog | dispose() | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Verificar» (o Enter)] › Boundary try › alt [else FE-1] › alt [servicio.getIntentosRestantes() <= 0] |
| 188 | d : VerificacionCorreoDialog | : Mensajes | error(this, "Código inválido", "El código ingresado no es correcto.") | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Verificar» (o Enter)] › Boundary try › alt [else FE-1] › alt [else] |
| 189 | d : VerificacionCorreoDialog | ex : ExcepcionNegocio | getMessage() | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Verificar» (o Enter)] › opt [catch (ExcepcionNegocio ex) FE-5] |
| 190 | d : VerificacionCorreoDialog | : Mensajes | error(this, "Código inválido", ex.getMessage()) | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Verificar» (o Enter)] › opt [catch (ExcepcionNegocio ex) FE-5] |
| 191 | d : VerificacionCorreoDialog | d : VerificacionCorreoDialog | dispose() | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Verificar» (o Enter)] › opt [catch (ExcepcionNegocio ex) FE-5] |
| 192 | Usuario | reenviar : Boton | clic en «Reenviar código»() | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Reenviar código» FA] |
| 193 | reenviar : Boton | d : VerificacionCorreoDialog | enviar() | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Reenviar código» FA] |
| 194 | d : VerificacionCorreoDialog | servicio : VerificacionCorreoControlador | enviarCodigo() | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Reenviar código» FA] › Boundary try |
| 195 | servicio : VerificacionCorreoControlador | enviarCodigo : ServicioAutenticacionEnDosPasos | enviarCodigo(verificacion) | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Reenviar código» FA] › Boundary try |
| 196 | enviarCodigo : ServicioAutenticacionEnDosPasos | verificacion : VerificacionEnCurso | cuenta() | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Reenviar código» FA] › Boundary try › Boundary try |
| 197 | enviarCodigo : ServicioAutenticacionEnDosPasos | verificacion : VerificacionEnCurso | correo() | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Reenviar código» FA] › Boundary try › Boundary try |
| 198 | enviarCodigo : ServicioAutenticacionEnDosPasos | enviarCodigo : ServicioAutenticacionEnDosPasos | enviar(verificacion.cuenta(), verificacion.correo()) | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Reenviar código» FA] › Boundary try › Boundary try |
| 199 | enviarCodigo : ServicioAutenticacionEnDosPasos | reloj : RelojDelSistema | ahora() | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Reenviar código» FA] › Boundary try › Boundary try |
| 200 | enviarCodigo : ServicioAutenticacionEnDosPasos | : LectorParametros | entero(parametros, ParametroSistema.MAX_ENVIOS_CODIGO) | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Reenviar código» FA] › Boundary try › Boundary try |
| 201 | : LectorParametros | parametros : RepositorioParametrosJpa | buscarPorCodigo(codigo) | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Reenviar código» FA] › Boundary try › Boundary try |
| 202 | parametros : RepositorioParametrosJpa | : LectorParametros | Optional<ParametroSistema> | retorno | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Reenviar código» FA] › Boundary try › Boundary try |
| 203 | : LectorParametros | e : CatalogoIncompleto | «create» CatalogoIncompleto("Falta el parámetro " + codigo + ".") | Synchronous · new | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Reenviar código» FA] › Boundary try › Boundary try › alt [Optional vacío] |
| 204 | : LectorParametros | enviarCodigo : ServicioAutenticacionEnDosPasos | throw CatalogoIncompleto | retorno | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Reenviar código» FA] › Boundary try › Boundary try › alt [Optional vacío] |
| 205 | : LectorParametros | : ParametroSistema | comoEntero() | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Reenviar código» FA] › Boundary try › Boundary try › alt [else] |
| 206 | : ParametroSistema | : Integer | parseInt(valor.trim()) | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Reenviar código» FA] › Boundary try › Boundary try › alt [else] › Boundary try |
| 207 | : Integer | : ParametroSistema | int | retorno | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Reenviar código» FA] › Boundary try › Boundary try › alt [else] › Boundary try |
| 208 | : ParametroSistema | e : CatalogoIncompleto | «create» CatalogoIncompleto("El parámetro " + codigo() + " no es numérico: " + valor + ".") | Synchronous · new | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Reenviar código» FA] › Boundary try › Boundary try › alt [else] › opt [catch (NumberFormatException e)] |
| 209 | : ParametroSistema | enviarCodigo : ServicioAutenticacionEnDosPasos | throw CatalogoIncompleto | retorno | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Reenviar código» FA] › Boundary try › Boundary try › alt [else] › opt [catch (NumberFormatException e)] |
| 210 | : ParametroSistema | : LectorParametros | int | retorno | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Reenviar código» FA] › Boundary try › Boundary try › alt [else] |
| 211 | : LectorParametros | enviarCodigo : ServicioAutenticacionEnDosPasos | entero: int | retorno | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Reenviar código» FA] › Boundary try › Boundary try |
| 212 | enviarCodigo : ServicioAutenticacionEnDosPasos | : LectorParametros | entero(parametros, ParametroSistema.VIGENCIA_TOKEN_MINUTOS) | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Reenviar código» FA] › Boundary try › Boundary try |
| 213 | : LectorParametros | parametros : RepositorioParametrosJpa | buscarPorCodigo(codigo) | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Reenviar código» FA] › Boundary try › Boundary try |
| 214 | parametros : RepositorioParametrosJpa | : LectorParametros | Optional<ParametroSistema> | retorno | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Reenviar código» FA] › Boundary try › Boundary try |
| 215 | : LectorParametros | e : CatalogoIncompleto | «create» CatalogoIncompleto("Falta el parámetro " + codigo + ".") | Synchronous · new | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Reenviar código» FA] › Boundary try › Boundary try › alt [Optional vacío] |
| 216 | : LectorParametros | enviarCodigo : ServicioAutenticacionEnDosPasos | throw CatalogoIncompleto | retorno | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Reenviar código» FA] › Boundary try › Boundary try › alt [Optional vacío] |
| 217 | : LectorParametros | : ParametroSistema | comoEntero() | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Reenviar código» FA] › Boundary try › Boundary try › alt [else] |
| 218 | : ParametroSistema | : Integer | parseInt(valor.trim()) | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Reenviar código» FA] › Boundary try › Boundary try › alt [else] › Boundary try |
| 219 | : Integer | : ParametroSistema | int | retorno | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Reenviar código» FA] › Boundary try › Boundary try › alt [else] › Boundary try |
| 220 | : ParametroSistema | e : CatalogoIncompleto | «create» CatalogoIncompleto("El parámetro " + codigo() + " no es numérico: " + valor + ".") | Synchronous · new | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Reenviar código» FA] › Boundary try › Boundary try › alt [else] › opt [catch (NumberFormatException e)] |
| 221 | : ParametroSistema | enviarCodigo : ServicioAutenticacionEnDosPasos | throw CatalogoIncompleto | retorno | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Reenviar código» FA] › Boundary try › Boundary try › alt [else] › opt [catch (NumberFormatException e)] |
| 222 | : ParametroSistema | : LectorParametros | int | retorno | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Reenviar código» FA] › Boundary try › Boundary try › alt [else] |
| 223 | : LectorParametros | enviarCodigo : ServicioAutenticacionEnDosPasos | entero: int | retorno | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Reenviar código» FA] › Boundary try › Boundary try |
| 224 | enviarCodigo : ServicioAutenticacionEnDosPasos | : LectorParametros | entero(parametros, ParametroSistema.MAX_INTENTOS_CODIGO) | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Reenviar código» FA] › Boundary try › Boundary try |
| 225 | : LectorParametros | parametros : RepositorioParametrosJpa | buscarPorCodigo(codigo) | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Reenviar código» FA] › Boundary try › Boundary try |
| 226 | parametros : RepositorioParametrosJpa | : LectorParametros | Optional<ParametroSistema> | retorno | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Reenviar código» FA] › Boundary try › Boundary try |
| 227 | : LectorParametros | e : CatalogoIncompleto | «create» CatalogoIncompleto("Falta el parámetro " + codigo + ".") | Synchronous · new | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Reenviar código» FA] › Boundary try › Boundary try › alt [Optional vacío] |
| 228 | : LectorParametros | enviarCodigo : ServicioAutenticacionEnDosPasos | throw CatalogoIncompleto | retorno | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Reenviar código» FA] › Boundary try › Boundary try › alt [Optional vacío] |
| 229 | : LectorParametros | : ParametroSistema | comoEntero() | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Reenviar código» FA] › Boundary try › Boundary try › alt [else] |
| 230 | : ParametroSistema | : Integer | parseInt(valor.trim()) | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Reenviar código» FA] › Boundary try › Boundary try › alt [else] › Boundary try |
| 231 | : Integer | : ParametroSistema | int | retorno | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Reenviar código» FA] › Boundary try › Boundary try › alt [else] › Boundary try |
| 232 | : ParametroSistema | e : CatalogoIncompleto | «create» CatalogoIncompleto("El parámetro " + codigo() + " no es numérico: " + valor + ".") | Synchronous · new | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Reenviar código» FA] › Boundary try › Boundary try › alt [else] › opt [catch (NumberFormatException e)] |
| 233 | : ParametroSistema | enviarCodigo : ServicioAutenticacionEnDosPasos | throw CatalogoIncompleto | retorno | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Reenviar código» FA] › Boundary try › Boundary try › alt [else] › opt [catch (NumberFormatException e)] |
| 234 | : ParametroSistema | : LectorParametros | int | retorno | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Reenviar código» FA] › Boundary try › Boundary try › alt [else] |
| 235 | : LectorParametros | enviarCodigo : ServicioAutenticacionEnDosPasos | entero: int | retorno | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Reenviar código» FA] › Boundary try › Boundary try |
| 236 | enviarCodigo : ServicioAutenticacionEnDosPasos | cuenta : Usuario | buscarTokenVigente(TipoToken.VERIFICACION_CORREO, ahora) | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Reenviar código» FA] › Boundary try › Boundary try |
| 237 | enviarCodigo : ServicioAutenticacionEnDosPasos | token : TokenSeguridad | superaMaximoEnvios(maximoEnvios) | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Reenviar código» FA] › Boundary try › Boundary try › opt [hay token vigente] |
| 238 | enviarCodigo : ServicioAutenticacionEnDosPasos | r : ResultadoVerificacionCorreo | «create» ResultadoVerificacionCorreo(CodigoVerificacionCorreo.LIMITE_ENVIOS, MENSAJE_LIMITE.formatted(maximoEnvios), maximoEnvios, 0) | Synchronous · new | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Reenviar código» FA] › Boundary try › Boundary try › break [llegoAlLimite FE-2] |
| 239 | enviarCodigo : ServicioAutenticacionEnDosPasos | : GeneradorCodigoAleatorio | generar() | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Reenviar código» FA] › Boundary try › Boundary try |
| 240 | : GeneradorCodigoAleatorio | enviarCodigo : ServicioAutenticacionEnDosPasos | codigo: String | retorno | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Reenviar código» FA] › Boundary try › Boundary try |
| 241 | enviarCodigo : ServicioAutenticacionEnDosPasos | : TokenSeguridad | hashDe(codigo) | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Reenviar código» FA] › Boundary try › Boundary try |
| 242 | enviarCodigo : ServicioAutenticacionEnDosPasos | cuenta : Usuario | emitirToken(TipoToken.VERIFICACION_CORREO, TokenSeguridad.hashDe(codigo), ahora, vigenciaMinutos) | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Reenviar código» FA] › Boundary try › Boundary try |
| 243 | cuenta : Usuario | cuenta : Usuario | removerTokensVencidos(emision) | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Reenviar código» FA] › Boundary try › Boundary try |
| 244 | cuenta : Usuario | cuenta : Usuario | buscarTokenVigente(tipo, emision) | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Reenviar código» FA] › Boundary try › Boundary try |
| 245 | cuenta : Usuario | token : TokenSeguridad | renovarCodigo(codigoHash, emision, vigenciaMinutos) | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Reenviar código» FA] › Boundary try › Boundary try › alt [vigente.isPresent()] |
| 246 | cuenta : Usuario | token : TokenSeguridad | «create» TokenSeguridad(null, tipo, codigoHash, emision, vigenciaMinutos) | Synchronous · new | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Reenviar código» FA] › Boundary try › Boundary try › alt [else] |
| 247 | cuenta : Usuario | enviarCodigo : ServicioAutenticacionEnDosPasos | token: TokenSeguridad | retorno | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Reenviar código» FA] › Boundary try › Boundary try |
| 248 | enviarCodigo : ServicioAutenticacionEnDosPasos | token : TokenSeguridad | registrarEnvio() | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Reenviar código» FA] › Boundary try › Boundary try |
| 249 | enviarCodigo : ServicioAutenticacionEnDosPasos | correo : BandejaCorreoSimulada | enviarCodigoVerificacion(correo, codigo) | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Reenviar código» FA] › Boundary try › Boundary try |
| 250 | correo : BandejaCorreoSimulada | : ErrorRed | «create» ErrorRed(MENSAJE_SIN_RED) | Synchronous · new | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Reenviar código» FA] › Boundary try › Boundary try › break [Boolean.getBoolean("chibchaweb.simularErrorRed")] |
| 251 | correo : BandejaCorreoSimulada | enviarCodigo : ServicioAutenticacionEnDosPasos | throw ErrorRed | retorno | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Reenviar código» FA] › Boundary try › Boundary try › break [Boolean.getBoolean("chibchaweb.simularErrorRed")] |
| 252 | correo : BandejaCorreoSimulada | : CorreoSimulado | «create» CorreoSimulado(correo, ASUNTO_CODIGO, "Su código de verificación es " + codigo + ".") | Synchronous · new | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Reenviar código» FA] › Boundary try › Boundary try |
| 253 | enviarCodigo : ServicioAutenticacionEnDosPasos | token : TokenSeguridad | enviosRealizados() | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Reenviar código» FA] › Boundary try › Boundary try |
| 254 | enviarCodigo : ServicioAutenticacionEnDosPasos | token : TokenSeguridad | intentosRestantes(maximoIntentos) | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Reenviar código» FA] › Boundary try › Boundary try |
| 255 | enviarCodigo : ServicioAutenticacionEnDosPasos | r : ResultadoVerificacionCorreo | «create» ResultadoVerificacionCorreo(CodigoVerificacionCorreo.CODIGO_ENVIADO, "", token.enviosRealizados(), token.intentosRestantes(maximoIntentos)) | Synchronous · new | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Reenviar código» FA] › Boundary try › Boundary try |
| 256 | enviarCodigo : ServicioAutenticacionEnDosPasos | r : ResultadoVerificacionCorreo | «create» ResultadoVerificacionCorreo(CodigoVerificacionCorreo.ERROR_RED, e.getMessage(), 0, 0) | Synchronous · new | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Reenviar código» FA] › Boundary try › alt [catch (ErrorRed e) FE-4] |
| 257 | enviarCodigo : ServicioAutenticacionEnDosPasos | r : ResultadoVerificacionCorreo | «create» ResultadoVerificacionCorreo(CodigoVerificacionCorreo.ERROR_DATOS, e.getMessage(), 0, 0) | Synchronous · new | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Reenviar código» FA] › Boundary try › alt [catch (ErrorAccesoDatos \| CatalogoIncompleto e)] |
| 258 | enviarCodigo : ServicioAutenticacionEnDosPasos | servicio : VerificacionCorreoControlador | r: ResultadoVerificacionCorreo | retorno | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Reenviar código» FA] › Boundary try |
| 259 | servicio : VerificacionCorreoControlador | r : ResultadoVerificacionCorreo | codigo() | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Reenviar código» FA] › Boundary try |
| 260 | servicio : VerificacionCorreoControlador | r : ResultadoVerificacionCorreo | mensaje() | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Reenviar código» FA] › Boundary try › alt [r.codigo() == CodigoVerificacionCorreo.LIMITE_ENVIOS] |
| 261 | servicio : VerificacionCorreoControlador | ex : ExcepcionNegocio | «create» ExcepcionNegocio(r.mensaje()) | Synchronous · new | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Reenviar código» FA] › Boundary try › alt [r.codigo() == CodigoVerificacionCorreo.LIMITE_ENVIOS] |
| 262 | servicio : VerificacionCorreoControlador | d : VerificacionCorreoDialog | throw ExcepcionNegocio | retorno | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Reenviar código» FA] › Boundary try › alt [r.codigo() == CodigoVerificacionCorreo.LIMITE_ENVIOS] |
| 263 | servicio : VerificacionCorreoControlador | r : ResultadoVerificacionCorreo | exitoso() | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Reenviar código» FA] › Boundary try › alt [!r.exitoso()] |
| 264 | servicio : VerificacionCorreoControlador | r : ResultadoVerificacionCorreo | mensaje() | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Reenviar código» FA] › Boundary try › alt [!r.exitoso()] |
| 265 | servicio : VerificacionCorreoControlador | ex : ExcepcionRed | «create» ExcepcionRed(r.mensaje()) | Synchronous · new | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Reenviar código» FA] › Boundary try › alt [!r.exitoso()] |
| 266 | servicio : VerificacionCorreoControlador | d : VerificacionCorreoDialog | throw ExcepcionRed | retorno | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Reenviar código» FA] › Boundary try › alt [!r.exitoso()] |
| 267 | servicio : VerificacionCorreoControlador | servicio : VerificacionCorreoControlador | recordar(r) | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Reenviar código» FA] › Boundary try › alt [else] |
| 268 | servicio : VerificacionCorreoControlador | r : ResultadoVerificacionCorreo | enviosRealizados() | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Reenviar código» FA] › Boundary try › alt [else] |
| 269 | servicio : VerificacionCorreoControlador | r : ResultadoVerificacionCorreo | intentosRestantes() | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Reenviar código» FA] › Boundary try › alt [else] |
| 270 | servicio : VerificacionCorreoControlador | verificacion : VerificacionEnCurso | correo() | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Reenviar código» FA] › Boundary try › alt [else] |
| 271 | servicio : VerificacionCorreoControlador | bandeja : PuertoBandejaCorreo | ultimoPara(verificacion.correo()) | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Reenviar código» FA] › Boundary try › alt [else] |
| 272 | bandeja : PuertoBandejaCorreo | correo : BandejaCorreoSimulada | ultimoPara(destinatario) | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Reenviar código» FA] › Boundary try › alt [else] |
| 273 | correo : BandejaCorreoSimulada | bandeja : PuertoBandejaCorreo | Optional<CorreoSimulado> | retorno | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Reenviar código» FA] › Boundary try › alt [else] |
| 274 | bandeja : PuertoBandejaCorreo | : CorreoSimulado | destinatario() | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Reenviar código» FA] › Boundary try › alt [else] › alt [correo presente] |
| 275 | bandeja : PuertoBandejaCorreo | : CorreoSimulado | asunto() | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Reenviar código» FA] › Boundary try › alt [else] › alt [correo presente] |
| 276 | bandeja : PuertoBandejaCorreo | : CorreoSimulado | cuerpo() | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Reenviar código» FA] › Boundary try › alt [else] › alt [correo presente] |
| 277 | bandeja : PuertoBandejaCorreo | : CorreoEnviado | «create» CorreoEnviado(c.destinatario(), c.asunto(), c.cuerpo()) | Synchronous · new | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Reenviar código» FA] › Boundary try › alt [else] › alt [correo presente] |
| 278 | bandeja : PuertoBandejaCorreo | servicio : VerificacionCorreoControlador | throw IllegalStateException | retorno | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Reenviar código» FA] › Boundary try › alt [else] › alt [else] |
| 279 | bandeja : PuertoBandejaCorreo | servicio : VerificacionCorreoControlador | c: CorreoEnviado | retorno | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Reenviar código» FA] › Boundary try › alt [else] |
| 280 | servicio : VerificacionCorreoControlador | d : VerificacionCorreoDialog | c: CorreoEnviado | retorno | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Reenviar código» FA] › Boundary try › alt [else] |
| 281 | d : VerificacionCorreoDialog | d : VerificacionCorreoDialog | buzon.setText("<html>Bandeja simulada · " + c.destinatario + "" + c.cuerpo + "</html>") | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Reenviar código» FA] › Boundary try |
| 282 | d : VerificacionCorreoDialog | codigo : CampoTexto | setText("") | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Reenviar código» FA] › Boundary try |
| 283 | d : VerificacionCorreoDialog | d : VerificacionCorreoDialog | actualizarEstado() | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Reenviar código» FA] › Boundary try |
| 284 | d : VerificacionCorreoDialog | servicio : VerificacionCorreoControlador | getIntentosRestantes() | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Reenviar código» FA] › Boundary try |
| 285 | d : VerificacionCorreoDialog | servicio : VerificacionCorreoControlador | getEnviosRealizados() | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Reenviar código» FA] › Boundary try |
| 286 | d : VerificacionCorreoDialog | d : VerificacionCorreoDialog | estado.setText("Intentos restantes: " + … + " de " + ServicioVerificacionCorreo.MAX_ENVIOS) | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Reenviar código» FA] › Boundary try |
| 287 | d : VerificacionCorreoDialog | reenviar : Boton | true | retorno | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Reenviar código» FA] › Boundary try |
| 288 | d : VerificacionCorreoDialog | ex : ExcepcionNegocio | getMessage() | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Reenviar código» FA] › alt [catch (ExcepcionNegocio ex) FE-2] |
| 289 | d : VerificacionCorreoDialog | : Mensajes | advertencia(this, "Límite de envíos alcanzado", ex.getMessage()) | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Reenviar código» FA] › alt [catch (ExcepcionNegocio ex) FE-2] |
| 290 | d : VerificacionCorreoDialog | d : VerificacionCorreoDialog | dispose() | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Reenviar código» FA] › alt [catch (ExcepcionNegocio ex) FE-2] |
| 291 | d : VerificacionCorreoDialog | reenviar : Boton | false | retorno | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Reenviar código» FA] › alt [catch (ExcepcionNegocio ex) FE-2] |
| 292 | d : VerificacionCorreoDialog | ex : ExcepcionRed | getMessage() | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Reenviar código» FA] › alt [catch (ExcepcionRed ex) FE-4] |
| 293 | d : VerificacionCorreoDialog | : Mensajes | errorRed(this, ex.getMessage()) | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Reenviar código» FA] › alt [catch (ExcepcionRed ex) FE-4] |
| 294 | d : VerificacionCorreoDialog | d : VerificacionCorreoDialog | dispose() | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Reenviar código» FA] › alt [catch (ExcepcionRed ex) FE-4] |
| 295 | d : VerificacionCorreoDialog | reenviar : Boton | false | retorno | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Reenviar código» FA] › alt [catch (ExcepcionRed ex) FE-4] |
| 296 | Usuario | cancelar : Boton | clic en «Cancelar»() | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Cancelar»] |
| 297 | cancelar : Boton | d : VerificacionCorreoDialog | dispose() | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Cancelar»] |
| 298 | : VerificacionCorreoDialog | gate «d.verificado: boolean» del borde del diagrama | d.verificado: boolean | retorno |  |

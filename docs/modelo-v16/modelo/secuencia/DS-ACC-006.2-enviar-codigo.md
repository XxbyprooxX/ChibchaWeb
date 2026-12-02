<!-- Generado por scripts/ea_export.py desde Nuevo_Modelado_and-CL_01_12_2026_v16.qea. NO EDITAR A MANO: se regenera desde el modelo. -->


# DS-ACC-006.2 Enviar codigo

- **ID estable:** `DS-ACC-006.2` · **ea_guid:** `{960F36F8-1F58-445C-9ACA-3FFEAA1A3231}`
- **Caso de uso:** CU-ACC-006 Realizar Autenticacion en Dos Pasos

VerificacionCorreoDialog.enviar(): EnviarCodigoVerificacion y la bandeja simulada.

## Lifelines

| # | Lifeline | Tipo | Estereotipo | Clasificador | Nota |
|---|---|---|---|---|---|
| 1 | d | Sequence |  | VerificacionCorreoDialog | Diálogo modal; lo ejemplifica VerificacionCorreoDialog.verificar. |
| 2 | servicio | Sequence |  | VerificacionCorreoControlador | Campo servicio (PuertoVerificacionCorreo) del diálogo; lo ejemplificó servicios.verificacionCorreo (DS-ACC-004). |
| 3 | enviarCodigo | Sequence |  | EnviarCodigoVerificacion | EnviarCodigoVerificacion enviarCodigo = new EnviarCodigoVerificacion(parametros, reloj, new GeneradorCodigoAleatorio(), correo). |
| 4 | verificacion | Sequence |  | VerificacionEnCurso | Campo verificacion de VerificacionCorreoControlador (VerificacionEnCurso.para(correo), DS-ACC-004). |
| 5 | cuenta | Sequence |  | Usuario | Cuenta provisional de la verificación: new Usuario(null, "") en VerificacionEnCurso.para (DS-ACC-004). |
| 6 | reloj | Sequence |  | RelojDelSistema | RelojDelSistema reloj = new RelojDelSistema(). |
| 7 |  | Sequence |  | LectorParametros | Clase con métodos estáticos (paquete de los casos de uso). |
| 8 | parametros | Sequence |  | RepositorioParametrosJpa | IRepositorioParametros parametros = new RepositorioParametrosJpa(fabrica). |
| 9 |  | Sequence |  | ParametroSistema | Lo devuelve parametros.buscarPorCodigo; no tiene «create» en este diagrama porque lo ejemplifica el Repository. |
| 10 | e | Sequence |  | CatalogoIncompleto | Cada «create» está en una rama excluyente. |
| 11 | token | Sequence |  | TokenSeguridad | Token de verificación de la cuenta: lo ejemplifica cuenta.emitirToken, o es el vigente que devuelve buscarTokenVigente. |
| 12 |  | Sequence |  | TokenSeguridad | Clase TokenSeguridad: método estático hashDe. |
| 13 |  | Sequence |  | GeneradorCodigoAleatorio | new GeneradorCodigoAleatorio(), argumento de EnviarCodigoVerificacion (campo generador). |
| 14 | correo | Sequence |  | BandejaCorreoSimulada | BandejaCorreoSimulada correo = new BandejaCorreoSimulada(). |
| 15 |  | Sequence |  | ErrorRed | Excepción de la Capa de Servicios (puerto INotificador). |
| 16 |  | Sequence |  | CorreoSimulado | Correo que guarda la bandeja simulada. |
| 17 | r | Sequence |  | ResultadoVerificacionCorreo | Record; cada «create» está en una rama excluyente. |
| 18 | ex | Sequence |  | ExcepcionNegocio | La lanza VerificacionCorreoControlador; el diálogo la atrapa como ex. |
| 19 | ex | Sequence |  | ExcepcionRed | La lanza VerificacionCorreoControlador; el diálogo la atrapa como ex. |
| 20 | bandeja | Sequence |  | PuertoBandejaCorreo | PuertoBandejaCorreo bandeja = destinatario -> correo.ultimoPara(destinatario).map(…): lambda de App.componerServicios; no tiene clase propia, por eso no tiene « |
| 21 |  | Sequence |  | CorreoEnviado | NotificadorCorreo.CorreoEnviado que arma la lambda bandeja. |
| 22 | codigo | Sequence |  | CampoTexto | Campo codigo del diálogo. |
| 23 |  | Sequence |  | Mensajes | Clase con métodos estáticos (diálogos). |

## Fragmentos combinados

- **alt** [try] | [catch (ErrorRed e)]  FE-4 | [catch (ErrorAccesoDatos | CatalogoIncompleto e)] — EnviarCodigoVerificacion.ejecutar(): try / catch (ErrorRed) / catch (ErrorAccesoDatos | CatalogoIncompleto).
- **alt** [Optional vacío] | [else] — 
- **opt** [catch (NumberFormatException e)] — 
- **alt** [Optional vacío] | [else] — 
- **opt** [catch (NumberFormatException e)] — 
- **alt** [Optional vacío] | [else] — 
- **opt** [catch (NumberFormatException e)] — 
- **opt** [hay token vigente] — 
- **break** [llegoAlLimite]  FE-2 — DA-ACC-006: ¿Envíos realizados < 5? = No.
- **alt** [vigente.isPresent()] | [else] — Reenvío: el token vigente recibe el código nuevo y conserva envíos e intentos.
- **break** [Boolean.getBoolean("chibchaweb.simularErrorRed")] — Error de red simulado.
- **alt** [r.codigo() == CodigoVerificacionCorreo.LIMITE_ENVIOS] | [!r.exitoso()] | [else] — 
- **alt** [correo presente] | [else] — 
- **alt** [sin excepción] | [catch (ExcepcionNegocio ex)]  FE-2 | [catch (ExcepcionRed ex)]  FE-4 — 

## Mensajes

| # | Desde | Hacia | Mensaje | Tipo | Fragmento(s) |
|---|---|---|---|---|---|
| 1 | d : VerificacionCorreoDialog | d : VerificacionCorreoDialog | enviar() | Synchronous |  |
| 2 | d : VerificacionCorreoDialog | servicio : VerificacionCorreoControlador | enviarCodigo() | Synchronous |  |
| 3 | servicio : VerificacionCorreoControlador | enviarCodigo : EnviarCodigoVerificacion | ejecutar(verificacion) | Synchronous |  |
| 4 | enviarCodigo : EnviarCodigoVerificacion | verificacion : VerificacionEnCurso | cuenta() | Synchronous | alt [try] |
| 5 | enviarCodigo : EnviarCodigoVerificacion | verificacion : VerificacionEnCurso | correo() | Synchronous | alt [try] |
| 6 | enviarCodigo : EnviarCodigoVerificacion | enviarCodigo : EnviarCodigoVerificacion | enviar(verificacion.cuenta(), verificacion.correo()) | Synchronous | alt [try] |
| 7 | enviarCodigo : EnviarCodigoVerificacion | reloj : RelojDelSistema | ahora() | Synchronous | alt [try] |
| 8 | enviarCodigo : EnviarCodigoVerificacion | : LectorParametros | entero(parametros, ParametroSistema.MAX_ENVIOS_CODIGO) | Synchronous | alt [try] |
| 9 | : LectorParametros | parametros : RepositorioParametrosJpa | buscarPorCodigo(codigo) | Synchronous | alt [try] |
| 10 | parametros : RepositorioParametrosJpa | : LectorParametros | Optional<ParametroSistema> | retorno | alt [try] |
| 11 | : LectorParametros | e : CatalogoIncompleto | «create» CatalogoIncompleto("Falta el parámetro " + codigo + ".") | Synchronous · new | alt [try] › alt [Optional vacío] |
| 12 | : LectorParametros | enviarCodigo : EnviarCodigoVerificacion | throw CatalogoIncompleto | retorno | alt [try] › alt [Optional vacío] |
| 13 | : LectorParametros | : ParametroSistema | comoEntero() | Synchronous | alt [try] › alt [else] |
| 14 | : ParametroSistema | e : CatalogoIncompleto | «create» CatalogoIncompleto("El parámetro " + codigo() + " no es numérico: " + valor + ".") | Synchronous · new | alt [try] › alt [else] › opt [catch (NumberFormatException e)] |
| 15 | : ParametroSistema | enviarCodigo : EnviarCodigoVerificacion | throw CatalogoIncompleto | retorno | alt [try] › alt [else] › opt [catch (NumberFormatException e)] |
| 16 | : ParametroSistema | : LectorParametros | int | retorno | alt [try] › alt [else] |
| 17 | : LectorParametros | enviarCodigo : EnviarCodigoVerificacion | entero: int | retorno | alt [try] |
| 18 | enviarCodigo : EnviarCodigoVerificacion | : LectorParametros | entero(parametros, ParametroSistema.VIGENCIA_TOKEN_MINUTOS) | Synchronous | alt [try] |
| 19 | : LectorParametros | parametros : RepositorioParametrosJpa | buscarPorCodigo(codigo) | Synchronous | alt [try] |
| 20 | parametros : RepositorioParametrosJpa | : LectorParametros | Optional<ParametroSistema> | retorno | alt [try] |
| 21 | : LectorParametros | e : CatalogoIncompleto | «create» CatalogoIncompleto("Falta el parámetro " + codigo + ".") | Synchronous · new | alt [try] › alt [Optional vacío] |
| 22 | : LectorParametros | enviarCodigo : EnviarCodigoVerificacion | throw CatalogoIncompleto | retorno | alt [try] › alt [Optional vacío] |
| 23 | : LectorParametros | : ParametroSistema | comoEntero() | Synchronous | alt [try] › alt [else] |
| 24 | : ParametroSistema | e : CatalogoIncompleto | «create» CatalogoIncompleto("El parámetro " + codigo() + " no es numérico: " + valor + ".") | Synchronous · new | alt [try] › alt [else] › opt [catch (NumberFormatException e)] |
| 25 | : ParametroSistema | enviarCodigo : EnviarCodigoVerificacion | throw CatalogoIncompleto | retorno | alt [try] › alt [else] › opt [catch (NumberFormatException e)] |
| 26 | : ParametroSistema | : LectorParametros | int | retorno | alt [try] › alt [else] |
| 27 | : LectorParametros | enviarCodigo : EnviarCodigoVerificacion | entero: int | retorno | alt [try] |
| 28 | enviarCodigo : EnviarCodigoVerificacion | : LectorParametros | entero(parametros, ParametroSistema.MAX_INTENTOS_CODIGO) | Synchronous | alt [try] |
| 29 | : LectorParametros | parametros : RepositorioParametrosJpa | buscarPorCodigo(codigo) | Synchronous | alt [try] |
| 30 | parametros : RepositorioParametrosJpa | : LectorParametros | Optional<ParametroSistema> | retorno | alt [try] |
| 31 | : LectorParametros | e : CatalogoIncompleto | «create» CatalogoIncompleto("Falta el parámetro " + codigo + ".") | Synchronous · new | alt [try] › alt [Optional vacío] |
| 32 | : LectorParametros | enviarCodigo : EnviarCodigoVerificacion | throw CatalogoIncompleto | retorno | alt [try] › alt [Optional vacío] |
| 33 | : LectorParametros | : ParametroSistema | comoEntero() | Synchronous | alt [try] › alt [else] |
| 34 | : ParametroSistema | e : CatalogoIncompleto | «create» CatalogoIncompleto("El parámetro " + codigo() + " no es numérico: " + valor + ".") | Synchronous · new | alt [try] › alt [else] › opt [catch (NumberFormatException e)] |
| 35 | : ParametroSistema | enviarCodigo : EnviarCodigoVerificacion | throw CatalogoIncompleto | retorno | alt [try] › alt [else] › opt [catch (NumberFormatException e)] |
| 36 | : ParametroSistema | : LectorParametros | int | retorno | alt [try] › alt [else] |
| 37 | : LectorParametros | enviarCodigo : EnviarCodigoVerificacion | entero: int | retorno | alt [try] |
| 38 | enviarCodigo : EnviarCodigoVerificacion | cuenta : Usuario | buscarTokenVigente(TipoToken.VERIFICACION_CORREO, ahora) | Synchronous | alt [try] |
| 39 | enviarCodigo : EnviarCodigoVerificacion | token : TokenSeguridad | superaMaximoEnvios(maximoEnvios) | Synchronous | alt [try] › opt [hay token vigente] |
| 40 | enviarCodigo : EnviarCodigoVerificacion | r : ResultadoVerificacionCorreo | «create» ResultadoVerificacionCorreo(CodigoVerificacionCorreo.LIMITE_ENVIOS, MENSAJE_LIMITE.formatted(maximoEnvios), maximoEnvios, 0) | Synchronous · new | alt [try] › break [llegoAlLimite] FE-2 |
| 41 | enviarCodigo : EnviarCodigoVerificacion | : GeneradorCodigoAleatorio | generar() | Synchronous | alt [try] |
| 42 | : GeneradorCodigoAleatorio | enviarCodigo : EnviarCodigoVerificacion | codigo: String | retorno | alt [try] |
| 43 | enviarCodigo : EnviarCodigoVerificacion | : TokenSeguridad | hashDe(codigo) | Synchronous | alt [try] |
| 44 | enviarCodigo : EnviarCodigoVerificacion | cuenta : Usuario | emitirToken(TipoToken.VERIFICACION_CORREO, TokenSeguridad.hashDe(codigo), ahora, vigenciaMinutos) | Synchronous | alt [try] |
| 45 | cuenta : Usuario | cuenta : Usuario | removerTokensVencidos(emision) | Synchronous | alt [try] |
| 46 | cuenta : Usuario | cuenta : Usuario | buscarTokenVigente(tipo, emision) | Synchronous | alt [try] |
| 47 | cuenta : Usuario | token : TokenSeguridad | renovarCodigo(codigoHash, emision, vigenciaMinutos) | Synchronous | alt [try] › alt [vigente.isPresent()] |
| 48 | cuenta : Usuario | token : TokenSeguridad | «create» TokenSeguridad(null, tipo, codigoHash, emision, vigenciaMinutos) | Synchronous · new | alt [try] › alt [else] |
| 49 | cuenta : Usuario | enviarCodigo : EnviarCodigoVerificacion | token: TokenSeguridad | retorno | alt [try] |
| 50 | enviarCodigo : EnviarCodigoVerificacion | token : TokenSeguridad | registrarEnvio() | Synchronous | alt [try] |
| 51 | enviarCodigo : EnviarCodigoVerificacion | correo : BandejaCorreoSimulada | enviarCodigoVerificacion(correo, codigo) | Synchronous | alt [try] |
| 52 | correo : BandejaCorreoSimulada | : ErrorRed | «create» ErrorRed(MENSAJE_SIN_RED) | Synchronous · new | alt [try] › break [Boolean.getBoolean("chibchaweb.simularErrorRed")] |
| 53 | correo : BandejaCorreoSimulada | enviarCodigo : EnviarCodigoVerificacion | throw ErrorRed | retorno | alt [try] › break [Boolean.getBoolean("chibchaweb.simularErrorRed")] |
| 54 | correo : BandejaCorreoSimulada | : CorreoSimulado | «create» CorreoSimulado(correo, ASUNTO_CODIGO, "Su código de verificación es " + codigo + ".") | Synchronous · new | alt [try] |
| 55 | enviarCodigo : EnviarCodigoVerificacion | token : TokenSeguridad | enviosRealizados() | Synchronous | alt [try] |
| 56 | enviarCodigo : EnviarCodigoVerificacion | token : TokenSeguridad | intentosRestantes(maximoIntentos) | Synchronous | alt [try] |
| 57 | enviarCodigo : EnviarCodigoVerificacion | r : ResultadoVerificacionCorreo | «create» ResultadoVerificacionCorreo(CodigoVerificacionCorreo.CODIGO_ENVIADO, "", token.enviosRealizados(), token.intentosRestantes(maximoIntentos)) | Synchronous · new | alt [try] |
| 58 | enviarCodigo : EnviarCodigoVerificacion | r : ResultadoVerificacionCorreo | «create» ResultadoVerificacionCorreo(CodigoVerificacionCorreo.ERROR_RED, e.getMessage(), 0, 0) | Synchronous · new | alt [catch (ErrorRed e)] FE-4 |
| 59 | enviarCodigo : EnviarCodigoVerificacion | r : ResultadoVerificacionCorreo | «create» ResultadoVerificacionCorreo(CodigoVerificacionCorreo.ERROR_DATOS, e.getMessage(), 0, 0) | Synchronous · new | alt [catch (ErrorAccesoDatos \| CatalogoIncompleto e)] |
| 60 | enviarCodigo : EnviarCodigoVerificacion | servicio : VerificacionCorreoControlador | r: ResultadoVerificacionCorreo | retorno |  |
| 61 | servicio : VerificacionCorreoControlador | r : ResultadoVerificacionCorreo | codigo() | Synchronous |  |
| 62 | servicio : VerificacionCorreoControlador | r : ResultadoVerificacionCorreo | mensaje() | Synchronous | alt [r.codigo() == CodigoVerificacionCorreo.LIMITE_ENVIOS] |
| 63 | servicio : VerificacionCorreoControlador | ex : ExcepcionNegocio | «create» ExcepcionNegocio(r.mensaje()) | Synchronous · new | alt [r.codigo() == CodigoVerificacionCorreo.LIMITE_ENVIOS] |
| 64 | servicio : VerificacionCorreoControlador | d : VerificacionCorreoDialog | throw ExcepcionNegocio | retorno | alt [r.codigo() == CodigoVerificacionCorreo.LIMITE_ENVIOS] |
| 65 | servicio : VerificacionCorreoControlador | r : ResultadoVerificacionCorreo | exitoso() | Synchronous | alt [!r.exitoso()] |
| 66 | servicio : VerificacionCorreoControlador | r : ResultadoVerificacionCorreo | mensaje() | Synchronous | alt [!r.exitoso()] |
| 67 | servicio : VerificacionCorreoControlador | ex : ExcepcionRed | «create» ExcepcionRed(r.mensaje()) | Synchronous · new | alt [!r.exitoso()] |
| 68 | servicio : VerificacionCorreoControlador | d : VerificacionCorreoDialog | throw ExcepcionRed | retorno | alt [!r.exitoso()] |
| 69 | servicio : VerificacionCorreoControlador | servicio : VerificacionCorreoControlador | recordar(r) | Synchronous | alt [else] |
| 70 | servicio : VerificacionCorreoControlador | r : ResultadoVerificacionCorreo | enviosRealizados() | Synchronous | alt [else] |
| 71 | servicio : VerificacionCorreoControlador | r : ResultadoVerificacionCorreo | intentosRestantes() | Synchronous | alt [else] |
| 72 | servicio : VerificacionCorreoControlador | verificacion : VerificacionEnCurso | correo() | Synchronous | alt [else] |
| 73 | servicio : VerificacionCorreoControlador | bandeja : PuertoBandejaCorreo | ultimoPara(verificacion.correo()) | Synchronous | alt [else] |
| 74 | bandeja : PuertoBandejaCorreo | correo : BandejaCorreoSimulada | ultimoPara(destinatario) | Synchronous | alt [else] |
| 75 | correo : BandejaCorreoSimulada | bandeja : PuertoBandejaCorreo | Optional<CorreoSimulado> | retorno | alt [else] |
| 76 | bandeja : PuertoBandejaCorreo | : CorreoSimulado | destinatario() | Synchronous | alt [else] › alt [correo presente] |
| 77 | bandeja : PuertoBandejaCorreo | : CorreoSimulado | asunto() | Synchronous | alt [else] › alt [correo presente] |
| 78 | bandeja : PuertoBandejaCorreo | : CorreoSimulado | cuerpo() | Synchronous | alt [else] › alt [correo presente] |
| 79 | bandeja : PuertoBandejaCorreo | : CorreoEnviado | «create» CorreoEnviado(c.destinatario(), c.asunto(), c.cuerpo()) | Synchronous · new | alt [else] › alt [correo presente] |
| 80 | bandeja : PuertoBandejaCorreo | servicio : VerificacionCorreoControlador | throw IllegalStateException | retorno | alt [else] › alt [else] |
| 81 | bandeja : PuertoBandejaCorreo | servicio : VerificacionCorreoControlador | c: CorreoEnviado | retorno | alt [else] |
| 82 | servicio : VerificacionCorreoControlador | d : VerificacionCorreoDialog | c: CorreoEnviado | retorno | alt [else] |
| 83 | d : VerificacionCorreoDialog | d : VerificacionCorreoDialog | buzon.setText("<html>Bandeja simulada · " + c.destinatario + "" + c.cuerpo + "</html>") | Synchronous | alt [sin excepción] |
| 84 | d : VerificacionCorreoDialog | codigo : CampoTexto | setText("") | Synchronous | alt [sin excepción] |
| 85 | d : VerificacionCorreoDialog | d : VerificacionCorreoDialog | actualizarEstado() | Synchronous | alt [sin excepción] |
| 86 | d : VerificacionCorreoDialog | servicio : VerificacionCorreoControlador | getIntentosRestantes() | Synchronous | alt [sin excepción] |
| 87 | d : VerificacionCorreoDialog | servicio : VerificacionCorreoControlador | getEnviosRealizados() | Synchronous | alt [sin excepción] |
| 88 | d : VerificacionCorreoDialog | d : VerificacionCorreoDialog | estado.setText("Intentos restantes: " + … + " de " + ServicioVerificacionCorreo.MAX_ENVIOS) | Synchronous | alt [sin excepción] |
| 89 | d : VerificacionCorreoDialog | d : VerificacionCorreoDialog | true | retorno | alt [sin excepción] |
| 90 | d : VerificacionCorreoDialog | ex : ExcepcionNegocio | getMessage() | Synchronous | alt [catch (ExcepcionNegocio ex)] FE-2 |
| 91 | d : VerificacionCorreoDialog | : Mensajes | advertencia(this, "Límite de envíos alcanzado", ex.getMessage()) | Synchronous | alt [catch (ExcepcionNegocio ex)] FE-2 |
| 92 | d : VerificacionCorreoDialog | d : VerificacionCorreoDialog | dispose() | Synchronous | alt [catch (ExcepcionNegocio ex)] FE-2 |
| 93 | d : VerificacionCorreoDialog | d : VerificacionCorreoDialog | false | retorno | alt [catch (ExcepcionNegocio ex)] FE-2 |
| 94 | d : VerificacionCorreoDialog | ex : ExcepcionRed | getMessage() | Synchronous | alt [catch (ExcepcionRed ex)] FE-4 |
| 95 | d : VerificacionCorreoDialog | : Mensajes | errorRed(this, ex.getMessage()) | Synchronous | alt [catch (ExcepcionRed ex)] FE-4 |
| 96 | d : VerificacionCorreoDialog | d : VerificacionCorreoDialog | dispose() | Synchronous | alt [catch (ExcepcionRed ex)] FE-4 |
| 97 | d : VerificacionCorreoDialog | d : VerificacionCorreoDialog | false | retorno | alt [catch (ExcepcionRed ex)] FE-4 |

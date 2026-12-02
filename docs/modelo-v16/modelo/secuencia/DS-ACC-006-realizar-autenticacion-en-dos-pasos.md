<!-- Generado por scripts/ea_export.py desde Nuevo_Modelado_and-CL_01_12_2026_v16.qea. NO EDITAR A MANO: se regenera desde el modelo. -->


# DS-ACC-006 Realizar Autenticacion en Dos Pasos

- **ID estable:** `DS-ACC-006` · **ea_guid:** `{8E056A3C-EF2F-4952-B7D6-A80249556D03}`
- **Caso de uso:** CU-ACC-006 Realizar Autenticacion en Dos Pasos

DS-ACC-006: VerificacionCorreoDialog.verificar(…), incluido por ACC-004. Fuente: VerificacionCorreoDialog.java, VerificacionCorreoControlador.java, EnviarCodigoVerificacion.java, VerificarCodigo.java.

## Lifelines

| # | Lifeline | Tipo | Estereotipo | Clasificador | Nota |
|---|---|---|---|---|---|
| 1 | Usuario | Actor |  | Usuario | Persona que abre la aplicación. |
| 2 | registro | Sequence |  | CrearPerfilPanel | Campo registro de PanelAcceso. |
| 3 |  | Sequence |  | VerificacionCorreoDialog | Clase VerificacionCorreoDialog: método estático verificar. |
| 4 |  | Sequence |  | Componentes | Clase con métodos estáticos. |
| 5 | d | Sequence |  | VerificacionCorreoDialog | Diálogo modal; lo ejemplifica VerificacionCorreoDialog.verificar. |
| 6 | codigo | Sequence |  | CampoTexto | Campo codigo del diálogo. |
| 7 | verificar | Sequence |  | Boton | Botón «Verificar» (variable local). |
| 8 | reenviar | Sequence |  | Boton | Botón «Reenviar código» (variable local). |
| 9 | cancelar | Sequence |  | Boton | Botón «Cancelar» (variable local). |
| 10 | servicio | Sequence |  | VerificacionCorreoControlador | Campo servicio (PuertoVerificacionCorreo) del diálogo; lo ejemplificó servicios.verificacionCorreo (DS-ACC-004). |
| 11 | verificarCodigo | Sequence |  | VerificarCodigo | VerificarCodigo verificarCodigo = new VerificarCodigo(parametros, reloj). |
| 12 | verificacion | Sequence |  | VerificacionEnCurso | Campo verificacion de VerificacionCorreoControlador (VerificacionEnCurso.para(correo), DS-ACC-004). |
| 13 | cuenta | Sequence |  | Usuario | Cuenta provisional de la verificación: new Usuario(null, "") en VerificacionEnCurso.para (DS-ACC-004). |
| 14 | reloj | Sequence |  | RelojDelSistema | RelojDelSistema reloj = new RelojDelSistema(). |
| 15 |  | Sequence |  | LectorParametros | Clase con métodos estáticos (paquete de los casos de uso). |
| 16 | parametros | Sequence |  | RepositorioParametrosJpa | IRepositorioParametros parametros = new RepositorioParametrosJpa(fabrica). |
| 17 |  | Sequence |  | ParametroSistema | Lo devuelve parametros.buscarPorCodigo; no tiene «create» en este diagrama porque lo ejemplifica el Repository. |
| 18 | e | Sequence |  | CatalogoIncompleto | Cada «create» está en una rama excluyente. |
| 19 | token | Sequence |  | TokenSeguridad | Token de verificación de la cuenta: lo ejemplifica cuenta.emitirToken, o es el vigente que devuelve buscarTokenVigente. |
| 20 | r | Sequence |  | ResultadoVerificacionCorreo | Record; cada «create» está en una rama excluyente. |
| 21 | ex | Sequence |  | ExcepcionNegocio | La lanza VerificacionCorreoControlador; el diálogo la atrapa como ex. |
| 22 |  | Sequence |  | Mensajes | Clase con métodos estáticos (diálogos). |

## Referencias (ref)

- ACC-006.1 Ejemplificar VerificacionCorreoDialog
- ACC-006.2 Enviar codigo
- ACC-006.2 Enviar codigo

## Fragmentos combinados

- **break** [!d.enviar()] — No se pudo enviar el código: el correo queda sin verificar.
- **loop** [mientras el diálogo esté abierto] — 
- **alt** [el usuario pulsa «Verificar» (o Enter)] | [el usuario pulsa «Reenviar código»]  FA | [el usuario pulsa «Cancelar»] — 
- **alt** [try] | [catch (ErrorAccesoDatos | CatalogoIncompleto e)] — 
- **alt** [Optional vacío] | [else] — 
- **opt** [catch (NumberFormatException e)] — 
- **break** [vigente.isEmpty()]  FE-1 — Sin código vigente (vencido o nunca enviado).
- **break** [token.superaMaximoIntentos(maximoIntentos)]  FE-5 — 
- **alt** [token.coincide(codigo)]  FP | [else]  FE-1 — DA-ACC-006: «Registrar correo como verificado».
- **break** [INTENTOS_AGOTADOS || ERROR_DATOS] — 
- **alt** [servicio.validar(codigo.valor())]  FP | [else]  FE-1 | [catch (ExcepcionNegocio ex)]  FE-5 — 
- **alt** [servicio.getIntentosRestantes() <= 0] | [else] — 

## Mensajes

| # | Desde | Hacia | Mensaje | Tipo | Fragmento(s) |
|---|---|---|---|---|---|
| 1 | registro : CrearPerfilPanel | : VerificacionCorreoDialog | verificar(this, datos.correo, acceso.servicios().verificacionCorreo(datos.correo)) | Synchronous |  |
| 2 | : VerificacionCorreoDialog | : Componentes | ventanaDe(padre) | Synchronous |  |
| 3 | : Componentes | : VerificacionCorreoDialog | w: Window | retorno |  |
| 4 | : VerificacionCorreoDialog | d : VerificacionCorreoDialog | «create» VerificacionCorreoDialog(w, correo, servicio) | Synchronous · new |  |
| 5 | : VerificacionCorreoDialog | d : VerificacionCorreoDialog | enviar() | Synchronous |  |
| 6 | : VerificacionCorreoDialog | registro : CrearPerfilPanel | false | retorno | break [!d.enviar()] |
| 7 | : VerificacionCorreoDialog | d : VerificacionCorreoDialog | pack() | Synchronous |  |
| 8 | : VerificacionCorreoDialog | d : VerificacionCorreoDialog | setVisible(true) | Synchronous |  |
| 9 | Usuario | codigo : CampoTexto | escribe el código recibido() | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Verificar» (o Enter)] |
| 10 | Usuario | verificar : Boton | clic en «Verificar»() | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Verificar» (o Enter)] |
| 11 | verificar : Boton | d : VerificacionCorreoDialog | verificar() | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Verificar» (o Enter)] |
| 12 | d : VerificacionCorreoDialog | codigo : CampoTexto | valor() | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Verificar» (o Enter)] |
| 13 | d : VerificacionCorreoDialog | servicio : VerificacionCorreoControlador | validar(codigo.valor()) | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Verificar» (o Enter)] |
| 14 | servicio : VerificacionCorreoControlador | verificarCodigo : VerificarCodigo | ejecutar(verificacion, codigo) | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Verificar» (o Enter)] |
| 15 | verificarCodigo : VerificarCodigo | verificacion : VerificacionEnCurso | cuenta() | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Verificar» (o Enter)] › alt [try] |
| 16 | verificarCodigo : VerificarCodigo | verificarCodigo : VerificarCodigo | verificar(verificacion.cuenta(), codigo) | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Verificar» (o Enter)] › alt [try] |
| 17 | verificarCodigo : VerificarCodigo | reloj : RelojDelSistema | ahora() | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Verificar» (o Enter)] › alt [try] |
| 18 | verificarCodigo : VerificarCodigo | : LectorParametros | entero(parametros, ParametroSistema.MAX_INTENTOS_CODIGO) | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Verificar» (o Enter)] › alt [try] |
| 19 | : LectorParametros | parametros : RepositorioParametrosJpa | buscarPorCodigo(codigo) | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Verificar» (o Enter)] › alt [try] |
| 20 | parametros : RepositorioParametrosJpa | : LectorParametros | Optional<ParametroSistema> | retorno | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Verificar» (o Enter)] › alt [try] |
| 21 | : LectorParametros | e : CatalogoIncompleto | «create» CatalogoIncompleto("Falta el parámetro " + codigo + ".") | Synchronous · new | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Verificar» (o Enter)] › alt [try] › alt [Optional vacío] |
| 22 | : LectorParametros | verificarCodigo : VerificarCodigo | throw CatalogoIncompleto | retorno | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Verificar» (o Enter)] › alt [try] › alt [Optional vacío] |
| 23 | : LectorParametros | : ParametroSistema | comoEntero() | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Verificar» (o Enter)] › alt [try] › alt [else] |
| 24 | : ParametroSistema | e : CatalogoIncompleto | «create» CatalogoIncompleto("El parámetro " + codigo() + " no es numérico: " + valor + ".") | Synchronous · new | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Verificar» (o Enter)] › alt [try] › alt [else] › opt [catch (NumberFormatException e)] |
| 25 | : ParametroSistema | verificarCodigo : VerificarCodigo | throw CatalogoIncompleto | retorno | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Verificar» (o Enter)] › alt [try] › alt [else] › opt [catch (NumberFormatException e)] |
| 26 | : ParametroSistema | : LectorParametros | int | retorno | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Verificar» (o Enter)] › alt [try] › alt [else] |
| 27 | : LectorParametros | verificarCodigo : VerificarCodigo | entero: int | retorno | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Verificar» (o Enter)] › alt [try] |
| 28 | verificarCodigo : VerificarCodigo | cuenta : Usuario | buscarTokenVigente(TipoToken.VERIFICACION_CORREO, ahora) | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Verificar» (o Enter)] › alt [try] |
| 29 | cuenta : Usuario | verificarCodigo : VerificarCodigo | vigente: Optional<TokenSeguridad> | retorno | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Verificar» (o Enter)] › alt [try] |
| 30 | verificarCodigo : VerificarCodigo | verificarCodigo : VerificarCodigo | invalido(0, maximoIntentos) | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Verificar» (o Enter)] › alt [try] › break [vigente.isEmpty()] FE-1 |
| 31 | verificarCodigo : VerificarCodigo | r : ResultadoVerificacionCorreo | «create» ResultadoVerificacionCorreo(CodigoVerificacionCorreo.CODIGO_INVALIDO, MENSAJE_INVALIDO, envios, restantes) | Synchronous · new | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Verificar» (o Enter)] › alt [try] › break [vigente.isEmpty()] FE-1 |
| 32 | verificarCodigo : VerificarCodigo | token : TokenSeguridad | superaMaximoIntentos(maximoIntentos) | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Verificar» (o Enter)] › alt [try] |
| 33 | verificarCodigo : VerificarCodigo | token : TokenSeguridad | enviosRealizados() | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Verificar» (o Enter)] › alt [try] › break [token.superaMaximoIntentos(maximoIntentos)] FE-5 |
| 34 | verificarCodigo : VerificarCodigo | r : ResultadoVerificacionCorreo | «create» ResultadoVerificacionCorreo(CodigoVerificacionCorreo.INTENTOS_AGOTADOS, MENSAJE_AGOTADOS, token.enviosRealizados(), 0) | Synchronous · new | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Verificar» (o Enter)] › alt [try] › break [token.superaMaximoIntentos(maximoIntentos)] FE-5 |
| 35 | verificarCodigo : VerificarCodigo | token : TokenSeguridad | coincide(codigo) | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Verificar» (o Enter)] › alt [try] |
| 36 | verificarCodigo : VerificarCodigo | token : TokenSeguridad | marcarUsado() | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Verificar» (o Enter)] › alt [try] › alt [token.coincide(codigo)] FP |
| 37 | verificarCodigo : VerificarCodigo | cuenta : Usuario | activar() | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Verificar» (o Enter)] › alt [try] › alt [token.coincide(codigo)] FP |
| 38 | verificarCodigo : VerificarCodigo | token : TokenSeguridad | enviosRealizados() | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Verificar» (o Enter)] › alt [try] › alt [token.coincide(codigo)] FP |
| 39 | verificarCodigo : VerificarCodigo | token : TokenSeguridad | intentosRestantes(maximoIntentos) | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Verificar» (o Enter)] › alt [try] › alt [token.coincide(codigo)] FP |
| 40 | verificarCodigo : VerificarCodigo | r : ResultadoVerificacionCorreo | «create» ResultadoVerificacionCorreo(CodigoVerificacionCorreo.CORREO_VERIFICADO, "", token.enviosRealizados(), token.intentosRestantes(maximoIntentos)) | Synchronous · new | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Verificar» (o Enter)] › alt [try] › alt [token.coincide(codigo)] FP |
| 41 | verificarCodigo : VerificarCodigo | token : TokenSeguridad | registrarIntentoFallido() | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Verificar» (o Enter)] › alt [try] › alt [else] FE-1 |
| 42 | verificarCodigo : VerificarCodigo | token : TokenSeguridad | enviosRealizados() | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Verificar» (o Enter)] › alt [try] › alt [else] FE-1 |
| 43 | verificarCodigo : VerificarCodigo | token : TokenSeguridad | intentosRestantes(maximoIntentos) | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Verificar» (o Enter)] › alt [try] › alt [else] FE-1 |
| 44 | verificarCodigo : VerificarCodigo | verificarCodigo : VerificarCodigo | invalido(token.enviosRealizados(), token.intentosRestantes(maximoIntentos)) | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Verificar» (o Enter)] › alt [try] › alt [else] FE-1 |
| 45 | verificarCodigo : VerificarCodigo | r : ResultadoVerificacionCorreo | «create» ResultadoVerificacionCorreo(CodigoVerificacionCorreo.CODIGO_INVALIDO, MENSAJE_INVALIDO, envios, restantes) | Synchronous · new | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Verificar» (o Enter)] › alt [try] › alt [else] FE-1 |
| 46 | verificarCodigo : VerificarCodigo | r : ResultadoVerificacionCorreo | «create» ResultadoVerificacionCorreo(CodigoVerificacionCorreo.ERROR_DATOS, e.getMessage(), 0, 0) | Synchronous · new | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Verificar» (o Enter)] › alt [catch (ErrorAccesoDatos \| CatalogoIncompleto e)] |
| 47 | verificarCodigo : VerificarCodigo | servicio : VerificacionCorreoControlador | r: ResultadoVerificacionCorreo | retorno | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Verificar» (o Enter)] |
| 48 | servicio : VerificacionCorreoControlador | r : ResultadoVerificacionCorreo | codigo() | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Verificar» (o Enter)] |
| 49 | servicio : VerificacionCorreoControlador | r : ResultadoVerificacionCorreo | mensaje() | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Verificar» (o Enter)] › break [INTENTOS_AGOTADOS \|\| ERROR_DATOS] |
| 50 | servicio : VerificacionCorreoControlador | ex : ExcepcionNegocio | «create» ExcepcionNegocio(r.mensaje()) | Synchronous · new | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Verificar» (o Enter)] › break [INTENTOS_AGOTADOS \|\| ERROR_DATOS] |
| 51 | servicio : VerificacionCorreoControlador | d : VerificacionCorreoDialog | throw ExcepcionNegocio | retorno | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Verificar» (o Enter)] › break [INTENTOS_AGOTADOS \|\| ERROR_DATOS] |
| 52 | servicio : VerificacionCorreoControlador | servicio : VerificacionCorreoControlador | recordar(r) | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Verificar» (o Enter)] |
| 53 | servicio : VerificacionCorreoControlador | r : ResultadoVerificacionCorreo | enviosRealizados() | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Verificar» (o Enter)] |
| 54 | servicio : VerificacionCorreoControlador | r : ResultadoVerificacionCorreo | intentosRestantes() | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Verificar» (o Enter)] |
| 55 | servicio : VerificacionCorreoControlador | r : ResultadoVerificacionCorreo | exitoso() | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Verificar» (o Enter)] |
| 56 | servicio : VerificacionCorreoControlador | d : VerificacionCorreoDialog | boolean | retorno | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Verificar» (o Enter)] |
| 57 | d : VerificacionCorreoDialog | d : VerificacionCorreoDialog | dispose() | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Verificar» (o Enter)] › alt [servicio.validar(codigo.valor())] FP |
| 58 | d : VerificacionCorreoDialog | codigo : CampoTexto | marcarError(true) | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Verificar» (o Enter)] › alt [else] FE-1 |
| 59 | d : VerificacionCorreoDialog | d : VerificacionCorreoDialog | actualizarEstado() | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Verificar» (o Enter)] › alt [else] FE-1 |
| 60 | d : VerificacionCorreoDialog | servicio : VerificacionCorreoControlador | getIntentosRestantes() | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Verificar» (o Enter)] › alt [else] FE-1 |
| 61 | d : VerificacionCorreoDialog | servicio : VerificacionCorreoControlador | getEnviosRealizados() | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Verificar» (o Enter)] › alt [else] FE-1 |
| 62 | d : VerificacionCorreoDialog | servicio : VerificacionCorreoControlador | getIntentosRestantes() | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Verificar» (o Enter)] › alt [else] FE-1 |
| 63 | d : VerificacionCorreoDialog | : Mensajes | error(this, "Código inválido", "Se agotaron los intentos. El correo no fue verificado.") | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Verificar» (o Enter)] › alt [else] FE-1 › alt [servicio.getIntentosRestantes() <= 0] |
| 64 | d : VerificacionCorreoDialog | d : VerificacionCorreoDialog | dispose() | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Verificar» (o Enter)] › alt [else] FE-1 › alt [servicio.getIntentosRestantes() <= 0] |
| 65 | d : VerificacionCorreoDialog | : Mensajes | error(this, "Código inválido", "El código ingresado no es correcto.") | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Verificar» (o Enter)] › alt [else] FE-1 › alt [else] |
| 66 | d : VerificacionCorreoDialog | ex : ExcepcionNegocio | getMessage() | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Verificar» (o Enter)] › alt [catch (ExcepcionNegocio ex)] FE-5 |
| 67 | d : VerificacionCorreoDialog | : Mensajes | error(this, "Código inválido", ex.getMessage()) | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Verificar» (o Enter)] › alt [catch (ExcepcionNegocio ex)] FE-5 |
| 68 | d : VerificacionCorreoDialog | d : VerificacionCorreoDialog | dispose() | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Verificar» (o Enter)] › alt [catch (ExcepcionNegocio ex)] FE-5 |
| 69 | Usuario | reenviar : Boton | clic en «Reenviar código»() | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Reenviar código»] FA |
| 70 | reenviar : Boton | d : VerificacionCorreoDialog | enviar() | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Reenviar código»] FA |
| 71 | Usuario | cancelar : Boton | clic en «Cancelar»() | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Cancelar»] |
| 72 | cancelar : Boton | d : VerificacionCorreoDialog | dispose() | Synchronous | loop [mientras el diálogo esté abierto] › alt [el usuario pulsa «Cancelar»] |
| 73 | : VerificacionCorreoDialog | registro : CrearPerfilPanel | d.verificado: boolean | retorno |  |

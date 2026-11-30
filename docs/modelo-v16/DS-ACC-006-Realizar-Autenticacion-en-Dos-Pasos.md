# DS-ACC-006 Realizar Autenticación en Dos Pasos — especificación para la v16 (desde el código)

- **Fuente:** el código de la rama `claude/project-thread-6qkizx`. Representa el código literalmente (ADR-006).
- **Reemplaza** la tabla de ACC-006 de `DS-ACC-004-y-ACC-006-cambios.md`.
- **Decisiones del usuario (2026-11-30):**
  - **P1 = A:** se respeta el orden del DA. La cuenta candidata guarda el token en memoria y ACC-006 no escribe en la base.
  - **P2 = a:** se mantienen los 3 intentos del código.
  - **P3 = i:** el correo va a una bandeja simulada detrás del Gateway `INotificador`.
- **Sin cambios respecto a la v15:** la parte de la GUI (`VerificacionCorreoDialog`, `Componentes`, `Mensajes`), es decir, los mensajes 1–4, 6, 29–40, 50–51 y 58–67.

## Líneas de vida

| # | Línea de vida | Clase / interfaz | Estereotipo | Capa (ADR-005) | Existe antes del evento |
|---|---|---|---|---|---|
| 1 | Usuario | actor `Usuario` | actor | — | sí |
| 2 | crearPerfilPanel | `CrearPerfilPanel` | «boundary» | GUI | sí |
| 3 | VerificacionCorreoDialog | `VerificacionCorreoDialog` | «utility» (método estático) | GUI | estática |
| 4 | Componentes | `Componentes` | «utility» | GUI | estática |
| 5 | d | `VerificacionCorreoDialog` | «boundary» | GUI | nace en «create» (m. 4) |
| 6 | servicio | `PuertoVerificacionCorreo` (implementado por `VerificacionCorreoControlador`) | «interface» / «boundary» | GUI | sí: lo crea `ServiciosPresentacion.verificacionCorreo(correo)` (la `Function` armada en `App`), y su constructor crea `VerificacionEnCurso.para(correo)` |
| 7 | verificacion | `VerificacionEnCurso` | «control» (estado del formulario) | Capa de Servicios | sí |
| 8 | enviarCodigo | `EnviarCodigoVerificacion` | «control» | Capa de Servicios | sí |
| 9 | verificarCodigo | `VerificarCodigo` | «control» | Capa de Servicios | sí |
| 10 | parametros | `IRepositorioParametros` | «interface» Repository | Dominio | sí |
| 11 | reloj | `Reloj` | «interface» (puerto) | Capa de Servicios | sí |
| 12 | generador | `GeneradorCodigo` | «interface» (puerto) | Capa de Servicios | sí |
| 13 | cuenta | `Usuario` (cuenta candidata, PENDIENTE_VERIFICACION) | «entity» | Dominio | sí (dentro de `verificacion`) |
| 14 | token | `TokenSeguridad` | «entity» (parte de Usuario) | Dominio | nace en «create» (m. 12) |
| 15 | notificador | `INotificador` (Gateway; implementado por `BandejaCorreoSimulada`) | «interface» | Capa de Servicios (puerto) | sí |
| 16 | bandeja | `PuertoBandejaCorreo` | «interface» | GUI | sí |
| 17 | Mensajes | `Mensajes` | «utility» | GUI | estática |

## Mensajes

### Apertura y primer envío

| # | Desde → hacia | Mensaje (parámetros) : retorno | Fragmento |
|---|---|---|---|
| 1 | crearPerfilPanel → VerificacionCorreoDialog | `verificar(this, datos.correo, servicio) : boolean` | — |
| 2–4 | VerificacionCorreoDialog → Componentes, d | `ventanaDe(padre) : Window`; «create» `VerificacionCorreoDialog(w, correo, servicio)` | — |
| 5 | VerificacionCorreoDialog → d | `enviar() : boolean` | — |
| 6 | d → servicio | `enviarCodigo() : NotificadorCorreo.CorreoEnviado` | — |
| 7 | servicio → enviarCodigo | `ejecutar(verificacion) : ResultadoVerificacionCorreo` | `break [ErrorRed]` → m. 18; `break [ErrorAccesoDatos \| CatalogoIncompleto]` → `ResultadoVerificacionCorreo(ERROR_DATOS)`; servicio → d: `throw ExcepcionRed(mensaje)`; d → Mensajes: `errorRed(this, mensaje)`; d: `dispose()` (cierra sin verificar) |
| 8 | enviarCodigo → reloj | `ahora() : LocalDateTime` | — |
| 9 | enviarCodigo → parametros | `buscarPorCodigo(MAX_ENVIOS_CODIGO)`, `buscarPorCodigo(VIGENCIA_TOKEN_MINUTOS)`, `buscarPorCodigo(MAX_INTENTOS_CODIGO)` → `comoEntero()` cada uno (vía `LectorParametros.entero`) | — |
| 10 | enviarCodigo → cuenta | `buscarTokenVigente(VERIFICACION_CORREO, ahora) : Optional<TokenSeguridad>` → token.`superaMaximoEnvios(maximoEnvios)` | — |
| 10.1 | enviarCodigo → servicio | `ResultadoVerificacionCorreo(LIMITE_ENVIOS, "Se alcanzó el límite de 5 envíos del código.")`; servicio → d: `throw ExcepcionNegocio`; d → Mensajes: `advertencia(this, "Límite de envíos alcanzado", mensaje)`; d: `dispose()`; devuelve `false` | `break [llegoAlLimite]` **FE-2** (DA 14 → 21 → 15) |
| 11 | enviarCodigo → generador | `generar() : String` (6 dígitos) | — |
| 12 | enviarCodigo → cuenta | `emitirToken(VERIFICACION_CORREO, TokenSeguridad.hashDe(codigo), ahora, VIGENCIA_TOKEN_MINUTOS) : TokenSeguridad`. Dentro: `removerTokensVencidos(ahora)`, `buscarTokenVigente`, y luego `token.renovarCodigo(...)` o «create» `TokenSeguridad` | `alt [hay token vigente] / [else]` |
| 13 | enviarCodigo → token | `registrarEnvio()` | — |
| 14 | enviarCodigo → notificador | `enviarCodigoVerificacion(correo, codigo)` | — |
| 15 | enviarCodigo → token | `enviosRealizados()`, `intentosRestantes(maximoIntentos)` | — |
| 16 | enviarCodigo → servicio | `ResultadoVerificacionCorreo(CODIGO_ENVIADO, "", envios, restantes)` | **FP / FA-1** |
| 17 | servicio → bandeja | `ultimoPara(correo) : CorreoEnviado`; luego d: `buzon.setText`, `actualizarEstado()` → `getIntentosRestantes()`, `getEnviosRealizados()` | — |
| 18 | (región) notificador → enviarCodigo | `throw ErrorRed("No fue posible contactar el servidor de correo.")` → `ResultadoVerificacionCorreo(ERROR_RED)`; servicio → d: `throw ExcepcionRed`; d → Mensajes: `errorRed(this, mensaje)`; d: `dispose()`; devuelve `false` | **FE-4** |
| 19 | VerificacionCorreoDialog → crearPerfilPanel | `false` / d: `pack()`, `setLocationRelativeTo(w)`, `setVisible(true)` | `alt [!enviado] / [else]` |

### Formulario: `loop [mientras el diálogo modal esté visible]` con `alt` por la opción elegida

| # | Desde → hacia | Mensaje (parámetros) : retorno | Fragmento |
|---|---|---|---|
| 20 | Usuario → d | clic en «Verificar» → `verificar()` | `alt [Verificar]` |
| 21 | d → servicio | `validar(codigo.valor()) : boolean` | — |
| 22 | servicio → verificarCodigo | `ejecutar(verificacion, codigo) : ResultadoVerificacionCorreo` | `break [ErrorAccesoDatos \| CatalogoIncompleto]` → `ResultadoVerificacionCorreo(ERROR_DATOS)`; servicio → d: `throw ExcepcionNegocio(mensaje)`; d → Mensajes: `error(this, "Código inválido", mensaje)`; d: `dispose()` |
| 23 | verificarCodigo → reloj, parametros | `ahora()`; `buscarPorCodigo(MAX_INTENTOS_CODIGO)` → `comoEntero()` | — |
| 24 | verificarCodigo → cuenta | `buscarTokenVigente(VERIFICACION_CORREO, ahora) : Optional<TokenSeguridad>` | — |
| 24.1 | verificarCodigo → servicio | `ResultadoVerificacionCorreo(CODIGO_INVALIDO, "El código ingresado no es correcto.")` | `break [sin token vigente]` **FE-1** (código vencido) |
| 25 | verificarCodigo → token | `superaMaximoIntentos(maximo) : boolean` → `ResultadoVerificacionCorreo(INTENTOS_AGOTADOS, "Se agotaron los intentos de verificación.")`; servicio → d: `throw ExcepcionNegocio`; d → Mensajes: `error(this, "Código inválido", mensaje)`; d: `dispose()` | `break [superaMaximoIntentos]` **FE-5** |
| 26 | verificarCodigo → token | `coincide(codigo) : boolean` | — |
| 27 | verificarCodigo → token, cuenta | `marcarUsado()`; `activar()` → `ResultadoVerificacionCorreo(CORREO_VERIFICADO)`; d: `verificado = true`, `dispose()` | `alt [coincide]` **FP** |
| 28 | verificarCodigo → token | `registrarIntentoFallido()`; `intentosRestantes(maximo)` → `ResultadoVerificacionCorreo(CODIGO_INVALIDO, …, restantes)` | `alt [else]` **FE-1** |
| 29 | d → d, servicio, Mensajes | `actualizarEstado()`. Si `getIntentosRestantes() <= 0`: `error("Código inválido", "Se agotaron los intentos…")` y `dispose()`. Si no: `error("Código inválido", "El código ingresado no es correcto.")` | `alt [restantes <= 0] / [else]` |
| 30 | Usuario → d | clic en «Reenviar código» → `enviar()` (los mismos mensajes 6–18) | `alt [Reenviar código]` **FA-1** / FE-2 |
| 31 | Usuario → d | clic en «Cancelar» → `dispose()` | `alt [Cancelar]` **FE-3** |
| 32 | VerificacionCorreoDialog → crearPerfilPanel | `verificado = d.verificado : boolean` (`correoVerificado`) | — |

## Diferencias con DS-ACC-006 v15 y con el modelo estructural (decisión (b) → v16)

| ID | Cambio | Motivo |
|---|---|---|
| F1 | Salen `servicio : ServicioVerificacionCorreo` (simulado), `Seguridad.codigoNumerico(6)`, `NotificadorCorreo.enviar` y `CorreoEnviado`. Entran `VerificacionCorreoControlador` (como `PuertoVerificacionCorreo`), `VerificacionEnCurso`, `EnviarCodigoVerificacion`, `VerificarCodigo`, `GeneradorCodigo`, `IRepositorioParametros`, `Usuario`, `TokenSeguridad`, `INotificador` y `PuertoBandejaCorreo`. | ADR-005 (GUI → Capa de Servicios → dominio) |
| F2 | Las operaciones del modelo `ServicioAutenticacion.enviarCodigoVerificacion(nombreUsuario)` y `verificarCodigo(nombreUsuario, codigo)` pasan a recibir `VerificacionEnCurso` (correo y cuenta candidata) y no llaman a `repositorioUsuarios.guardar`. | Decisión P1 = A |
| F3 | `TokenSeguridad` gana el atributo `intentosFallidos` y las operaciones `registrarIntentoFallido()`, `superaMaximoIntentos(maximo)` e `intentosRestantes(maximo)`. Se añade el parámetro `MAX_INTENTOS_CODIGO` (3). | Decisión P2 = a |
| F4 | `Usuario.emitirToken` reutiliza el token vigente del mismo tipo (`TokenSeguridad.renovarCodigo`). El reenvío cambia el código y conserva envíos e intentos, porque la cuenta tiene un token en curso por tipo. Un token vencido se descarta y el siguiente envío empieza de cero. | DA-ACC-006 «Reenviar» → «Generar código»; `enviosRealizados` es del token |
| F5 | Puerto `GeneradorCodigo` para la aleatoriedad. Los límites salen de `ParametroSistema` (`MAX_ENVIOS_CODIGO`, `VIGENCIA_TOKEN_MINUTOS`, `MAX_INTENTOS_CODIGO`), no de constantes. | CLAUDE.md 5.5 y el modelo (umbrales como datos) |
| F7 | Al llegar al límite de envíos el diálogo se cierra sin verificar (`dispose()`), como dice DA-ACC-006 (14 → 21 → 15). La v15 (GUI) lo dejaba abierto. | Revisión de código: el DA manda sobre el DS sacado de la GUI |
| F8 | Un error al leer los parámetros (base de datos) cierra el diálogo sin verificar: con «error de red» al enviar y con «Código inválido» al verificar, porque son los únicos mensajes del puerto de la GUI (ADR-003). | Registrado en discrepancias.md |
| F6 | El mensaje del correo simulado es "Su código de verificación es NNNNNN.", sin la vigencia. | El Gateway recibe solo (correo, código), como en el modelo |

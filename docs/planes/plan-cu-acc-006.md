# Plan CU-ACC-006 Realizar Autenticación en Dos Pasos

- **Estado:** aprobado el 2026-11-30 con P1 = A, P2 = a y P3 = i (el usuario dejó P3 a mi criterio). Implementado; ver `docs/trazabilidad/CU-ACC-006.md`. Siguiente CU según `docs/plan-migracion-gui.md`
  (fase 4, grupo 1: ACC-002 → **ACC-006** → ACC-004 → ACC-003 → ACC-001).
- **Trazabilidad (ADR-006):** ACC-006 es uno de los 4 CU con DS, así que su cadena es **CU → DA → DS → código →
  test** y el código debe coincidir con DS-ACC-006 o con su especificación v16 (`docs/modelo-v16/`).

## 1. Qué dice el modelo (resumen)

- **CU-ACC-006:** sin actor directo. Lo incluye ACC-004 Crear Perfil, después de ACC-005 y antes de guardar.
- **DA-ACC-006:**
  - Recibe `correo` y devuelve `correoVerificado`.
  - Pasos:
    1. Generar el código.
    2. Enviarlo al correo.
    3. Mostrar el formulario con las opciones Verificar, Reenviar código y Cancelar.
  - Decisiones:
    - «¿Opción?»
      - Verificar → «¿Código válido?»: Sí registra el correo como verificado; No muestra "código inválido" y vuelve al formulario.
      - Reenviar → «¿Envíos < 5?»: Sí vuelve a generar el código; No muestra "límite de envíos" y cierra.
      - Cancelar → cierra con el correo no verificado.
  - El evento "Error de red al enviar el correo" interrumpe la región.
- **DS-ACC-006 (v15, sacado de la GUI):**
  - Llamadas: `VerificacionCorreoDialog` → `ServicioVerificacionCorreo` (simulado) → `Seguridad.codigoNumerico(6)` y `NotificadorCorreo.enviar`.
  - Fragmentos:
    - `break` al llegar a 5 envíos;
    - `break` por error de red;
    - `break` al agotar **3 intentos** fallidos del código.
- **Modelo estructural v15:**
  - `TokenSeguridad`: tipo `VERIFICACION_CORREO`, `codigoHash`, `fechaEmision`, `fechaExpiracion`, `usado` y `enviosRealizados`, con las operaciones `estaVigente`, `coincide`, `marcarUsado`, `registrarEnvio` y `superaMaximoEnvios`.
  - `Usuario`: `emitirToken`, `buscarTokenVigente`, `removerTokensVencidos` y `activar`.
  - `INotificador.enviarCodigoVerificacion(correo, codigo)` (Gateway).
  - Parámetros `MAX_ENVIOS_CODIGO` y `VIGENCIA_TOKEN_MINUTOS`.
  - `ServicioAutenticacion.enviarCodigoVerificacion(nombreUsuario)` y `verificarCodigo(nombreUsuario, codigo)`.

## 2. Huecos y contradicciones (necesito tu decisión antes de programar)

| # | Hueco | Opciones | Recomendación |
|---|---|---|---|
| P1 | **Orden.** DA-ACC-004, DS-ACC-004 y la GUI verifican el correo **antes** de crear la cuenta: si no se verifica, no se crea el perfil. En cambio, las operaciones del servicio en el modelo reciben `nombreUsuario` y terminan en `repositorioUsuarios.guardar` y `Usuario.activar`, o sea, suponen que la cuenta ya existe en la base. | **(A)** Respetar el DA: la cuenta candidata `Usuario` (PENDIENTE_VERIFICACION) que arma ACC-005 recibe el `TokenSeguridad` en memoria. ACC-006 no guarda nada y `Usuario.activar()` deja la cuenta lista para que ACC-004 la guarde. **(B)** Respetar el servicio: ACC-004 guarda primero la cuenta pendiente y ACC-006 la busca por nombre de usuario. Eso cambia el DA y el DS de ACC-004 y deja cuentas sin verificar en la base. | **(A)**. El DA es la fuente de los flujos (ADR-004) y el profesor pidió esos DS. Diferencia para el DS v16: `ejecutar(cuenta, correo)` en lugar de `nombreUsuario`. |
| P2 | **3 intentos fallidos del código.** Están en DS-ACC-006 y en la pantalla ("Intentos restantes"), pero no en DA-ACC-006 ni en `TokenSeguridad`. | **(a)** Mantenerlos: `TokenSeguridad` lleva la cuenta de intentos y el máximo sale de un parámetro. Exige añadir en la v16 el atributo `intentosFallidos` y las operaciones `registrarIntentoFallido` / `superaMaximoIntentos(maximo)`, más el parámetro `MAX_INTENTOS_CODIGO`. **(b)** Quitarlos como dice el DA: se reintenta hasta reenviar o cerrar, y se actualiza el DS en la v16. | **(a)**. Es más seguro, la pantalla ya lo muestra y el DS lo tiene. |
| P3 | **Envío real del correo.** Hoy es una bandeja simulada que la pantalla muestra para la demo. Un correo real necesita SMTP y una dependencia nueva (Jakarta Mail). | **(i)** Mantener la bandeja simulada como adaptador de `INotificador` en `infrastructure.external`, con un puerto de solo lectura para que la GUI siga mostrándola. **(ii)** Correo real (pide aprobar la dependencia y una cuenta SMTP). | **(i)**. |

Otras decisiones que no cambian el modelo y tomo salvo que digas otra cosa:
- El código de 6 dígitos sale de un puerto `GeneradorCodigo` inyectado (CLAUDE.md 5.5: la aleatoriedad se inyecta).
- El código se guarda con hash SHA-256, como la credencial (`TokenSeguridad.codigoHash`).
- Un código vencido (`VIGENCIA_TOKEN_MINUTOS`) va por la rama "código inválido" del DA.

## 3. Archivos (con P1 = A, P2 = a, P3 = i)

| Capa | Archivo | Cambio |
|---|---|---|
| domain | `entities/TokenSeguridad.java`, `entities/TipoToken.java` | nuevos (operaciones del modelo + P2) |
| domain | `entities/Usuario.java` | `emitirToken`, `buscarTokenVigente`, `removerTokensVencidos`, `activar` |
| application | `ports/INotificador.java`, `ports/GeneradorCodigo.java`, `ports/ErrorRed.java` | nuevos puertos |
| application | `usecases/EnviarCodigoVerificacion.java`, `usecases/VerificarCodigo.java` (+ DTO de resultado) | interactores de ACC-006 |
| infrastructure | `external/NotificadorCorreoSimulado.java`, `external/GeneradorCodigoAleatorio.java` | adaptadores |
| presentation | `controllers/VerificacionCorreoControlador.java` (implementa `PuertoVerificacionCorreo`, conserva la cuenta candidata del diálogo) | nuevo |
| raíz | `App.java`, `ServiciosConCasosDeUso` | composición |
| tests | `acceptance/CuAcc006RealizarAutenticacionEnDosPasosTest.java`, `unit/domain/TokenSeguridadTest.java`, `VerificacionCorreoDesdeLaGuiTest` | nuevos |
| docs | `docs/modelo-v16/DS-ACC-006-…md` (completo), `docs/trazabilidad/CU-ACC-006.md`, `trazabilidad.md`, `discrepancias.md` (P1–P2) | |

Persistencia JPA de `TokenSeguridad`: no hace falta en ACC-006 con la opción A, porque no guarda nada. Se hará con ACC-004.

## 4. Pruebas (un test por flujo y por rama del DA / fragmento del DS)

- **FP** `cuAcc006_fp_codigoCorrectoVerificaElCorreo`: envía el código y lo verifica. El token queda usado y la cuenta, ACTIVA.
- **FA-1** `cuAcc006_fa1_reenviarGeneraUnCodigoNuevo`: el reenvío genera un código nuevo, suma un envío y el código anterior deja de servir.
- **FE-1** `cuAcc006_fe1_codigoInvalidoPermiteReintentar`: con un código incorrecto se puede volver a intentar.
- **FE-2** `cuAcc006_fe2_limiteDeEnvios`: el sexto envío se rechaza con el mensaje de límite (parámetro `MAX_ENVIOS_CODIGO`).
- **FE-3** `cuAcc006_fe3_cancelarDejaElCorreoSinVerificar`: al cancelar, el correo queda sin verificar.
- **FE-4** `cuAcc006_fe4_errorDeRed`: un error de red al enviar el correo termina sin verificar.
- **FE-5** `cuAcc006_fe5_tresIntentosFallidos` (solo con P2 = a).
- **Rama extra** `cuAcc006_codigoVencidoEsInvalido`.
- **Pruebas unitarias de `TokenSeguridad`:** vigencia, coincidencia por hash, `marcarUsado`, envíos.
- **Prueba de la GUI:** desde el diálogo, verifica con el código de la bandeja.

## 5. Orden de trabajo

TDD: FP en rojo → dominio → interactores → adaptadores → verde. Después cada FA y FE. Luego:
1. Escribir la especificación DS-ACC-006 v16 desde el código.
2. Escribir la matriz DA → DS → código → test.
3. Pasar la revisión de código.
4. Hacer el commit `feat(CU-ACC-006): …` y el push a `claude/project-thread-6qkizx`.

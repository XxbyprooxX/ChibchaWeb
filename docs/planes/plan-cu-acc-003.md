# Plan CU-ACC-003 Recuperar Contraseña

- **Estado:** aprobado el 2026-11-30 con R1 = a y R2 = a; implementado (matriz en `docs/trazabilidad/CU-ACC-003.md`).
- **Orden:** siguiente CU de `docs/plan-migracion-gui.md`, después de ACC-002, ACC-006 y ACC-004.
- **Trazabilidad:** ACC-003 **no tiene DS** (decisión del profesor). Su cadena es **CU → DA → modelo de dominio → código → test** (ADR-006). La matriz irá paso del DA → elemento del dominio → clase.método → test.
- **Paquetes:** ADR-007 (`vista` → `controlador` → `modelo.servicios` → `modelo.dominio` ← `modelo.persistencia`).

## 1. Qué dice el modelo

**CU-ACC-003** extiende ACC-001 Cargar Interfaz y traza RF-31.

**DA-ACC-003** sigue estos pasos:

1. Seleccionar «Recuperar Contraseña».
2. Mostrar el formulario (Enviar y Cancelar).
3. Ingresar el correo o el usuario y pulsar Enviar.
4. «Buscar cuenta asociada» → **«¿Cuenta encontrada?»**:
   - **No:** mensaje de cuenta no encontrada.
   - **Sí:** se sigue al paso 5.
5. «Generar enlace de recuperación» → «Enviar enlace al correo registrado».
6. El actor abre el enlace.
7. Formulario de nueva contraseña (Guardar y Cancelar): ingresar la nueva contraseña, confirmarla y pulsar Guardar.
8. «Actualizar contraseña en el almacén Usuario» → mensaje de cambio exitoso.

Eventos de interrupción del DA: «Error al conectar a la base de datos» (en dos regiones) y «Error de red al enviar el correo».

**Modelo de dominio (v15):**

- `ServicioAutenticacion.solicitarRecuperacion(correoOUsuario)`:
  1. `buscarPorNombreUsuario` o `buscarPorCorreo`;
  2. `estaHabilitado()`;
  3. parámetro `VIGENCIA_TOKEN_MINUTOS`;
  4. `Usuario.emitirToken(RECUPERACION_CREDENCIAL, hash, vigencia)`;
  5. `guardar`;
  6. `notificador.enviarEnlaceRecuperacion(correo, enlace)`.
- `restablecerCredencial(nombreUsuario, codigo, nueva, confirmacion)`:
  1. comprobar que `nueva = confirmacion`;
  2. `buscarTokenVigente`, `estaVigente`, `coincide`;
  3. `cambiarCredencial`;
  4. `marcarUsado`;
  5. `guardar`.
- Ya existen y se reutilizan: `TokenSeguridad`, `TipoToken`, `Usuario.emitirToken`/`buscarTokenVigente` (ACC-006), `INotificador` y `Usuario.esCredencialSegura`.

## 2. Decisiones que necesito

| # | Hueco | Opciones | Recomendación |
|---|---|---|---|
| R1 | **Reglas al guardar la nueva contraseña.** El DA va directo a «Actualizar contraseña». No valida la confirmación ni la seguridad de la clave, ni dice qué pasa con una cuenta **bloqueada**. La GUI presentada y el modelo (`restablecerCredencial`) sí validan la confirmación. La GUI además exige una clave segura y **desbloquea** la cuenta y reinicia sus intentos. Así, el mensaje de ACC-002 («La cuenta está bloqueada… Utilice la opción Recuperar Contraseña») tiene sentido. | **(a)** Hacer lo de la GUI: confirmación + clave segura (`Usuario.esCredencialSegura`); al guardar, `cambiarCredencial` con sal nueva, `reiniciarIntentos` y `activar` si estaba bloqueada. Las ramas faltantes se registran para el DA v16. **(b)** Solo lo del DA y el modelo: confirmación, sin desbloquear. | **(a)**. Es lo que se presentó, cumple RNF-07 y cierra el camino que ACC-002 indica. |
| R2 | **¿Dónde vive el enlace (token)?** A diferencia de ACC-006, aquí la cuenta ya existe en PostgreSQL. | **(a)** Guardar el `TokenSeguridad` en PostgreSQL (tabla `token_seguridad`, composición de `usuario`), vigente `VIGENCIA_TOKEN_MINUTOS`, guardando solo el hash. **(b)** Dejarlo en memoria mientras la app está abierta. | **(a)**. Es lo que dice el modelo (`guardar` tras `emitirToken`): el enlace sobrevive a un reinicio y caduca. |

## 3. Decisiones que tomo salvo que digas otra cosa

- La cuenta se busca por usuario y, si no aparece, por correo (`IRepositorioUsuarios.buscarPorCorreo`, operación del modelo).
- El enlace es un código aleatorio inyectado (`GeneradorCodigo`, como en ACC-006). En la demo, la bandeja de correo simulada muestra `https://chibchaweb.co/recuperar?token=…`.
- `estaHabilitado()`: una cuenta INACTIVA o PENDIENTE_VERIFICACION no recibe enlace y se muestra el mensaje de «cuenta no encontrada», sin revelar más. Una BLOQUEADA sí lo recibe, por R1 = a.
- Transición: el cambio de clave se guarda en PostgreSQL. `UsuariosEnTransicion` ya da prioridad a PostgreSQL cuando la GUI no cambió la clave.

## 4. Archivos (con R1 = a, R2 = a)

| Capa | Cambio |
|---|---|
| modelo.dominio | `IRepositorioUsuarios.buscarPorCorreo`; `Usuario` con sus tokens al reconstruirse desde la base |
| modelo.servicios | `SolicitarRecuperacion` y `RestablecerCredencial` (DTO de resultado); `INotificador.enviarEnlaceRecuperacion` |
| modelo.persistencia | `TokenSeguridadJpa`; `RepositorioUsuariosJpa` guarda y lee tokens y busca por correo; mapeo |
| modelo.integracion | `BandejaCorreoSimulada.enviarEnlaceRecuperacion` |
| controlador | `RecuperarContrasenaControlador` (implementa `PuertoRecuperarContrasena`) |
| vista | sin cambios de pantalla |
| transicion / App | composición; `UsuariosEnTransicion.buscarPorCorreo` |
| tests | `CuAcc003RecuperarContrasenaTest`, pruebas JPA del token y prueba de la GUI |
| docs | `docs/trazabilidad/CU-ACC-003.md` (DA → dominio → código → test), `trazabilidad.md`, `discrepancias.md` |

## 5. Pruebas (una por rama del DA)

| Flujo | Prueba | Qué comprueba |
|---|---|---|
| FP | `cuAcc003_fp_enlaceYNuevaClave` | La clave nueva sirve en ACC-002 y la anterior no |
| FE-1 | `cuAcc003_fe1_cuentaNoEncontrada` | — |
| FE-2 | `cuAcc003_fe2_errorDeRedAlEnviar` | — |
| FE-3 | `cuAcc003_fe3_errorDeBaseDeDatos` | — |
| FE-4 | `cuAcc003_fe4_enlaceVencidoOUsado` | — |
| FE-5 | `cuAcc003_fe5_confirmacionDistinta` y `cuAcc003_fe5_claveInsegura` | Solo con R1 = a |
| FA-1 | `cuAcc003_fa1_cuentaBloqueadaQuedaActiva` | Solo con R1 = a |

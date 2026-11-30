# Plan CU-ACC-004 Crear Perfil

- **Estado:** propuesto el 2026-11-30, pendiente de aprobación.
- **Orden:** siguiente CU según `docs/plan-migracion-gui.md` (ACC-002 → ACC-006 → **ACC-004** → ACC-003 → ACC-001).
- **Trazabilidad:** ACC-004 es uno de los 4 CU con DS, así que su cadena es **CU → DA → DS → código → test** (ADR-006).

## 1. Qué dice el modelo (resumen)

**DA-ACC-004.** Pasos:
1. Seleccionar «Crear Perfil».
2. Mostrar el formulario.
3. Completar los datos personales y confirmar.
4. Capturar los datos.
5. **ACC-005 Validar Datos.** Si el resultado es No: mensaje de error, el usuario pulsa Aceptar y se evalúa **«¿Intentos fallidos < 3?»**. Si es Sí, vuelve al formulario; si es No, se cierra y se muestra el inicio.
6. Si el resultado es Sí: **ACC-006**. Con «¿Correo verificado?» = Sí se ejecuta «Guardar credenciales en el almacén Usuario», luego «Guardar datos del cliente en el almacén Cliente» y se muestra el registro exitoso. Con No se muestra «correo no verificado» y luego el inicio.

El evento «Error al conectar a la base de datos» interrumpe la región y muestra el mensaje de error de BD.

**DS-ACC-004 (v15, sacado de la GUI).** La secuencia es:
1. `CrearPerfilPanel.confirmar`.
2. `servicio.validar` (ref ACC-005).
3. `VerificacionCorreoDialog.verificar` (ref ACC-006).
4. `ServicioPerfiles.crearCliente(datos)`: `almacen.verificarConexion`, `«create» Cliente`, setters, `construirTarjeta` (guarda también el CVV) y `almacen.registrarUsuario(nombreUsuario, credencial, Rol.CLIENTE, c)`.

La GUI **no cuenta los 3 intentos fallidos** del paso 5.

**Modelo estructural v15.** `ServicioPerfilCliente.crearPerfil(datos)` crea el Cliente con su tarjeta (`IRepositorioFranquicias`) y su sitio (`IRepositorioPlanesHosting`, `IRepositorioPeriodosPago`), y luego llama en orden a:
1. `validadorPerfil.validar` (ACC-005);
2. `repositorioParametros.buscarPorCodigo('ROL_CLIENTE')` y `repositorioRoles.buscarPorCodigo`;
3. `registrarCuenta(cliente, datos, rol)`;
4. `repositorioClientes.guardar(cliente)`;
5. `enviarCodigoVerificacion` (ACC-006).

Otras reglas del modelo que aplican:
- `Usuario.cambiarCredencial` genera **una sal nueva** (RNF-07).
- `TarjetaCredito` **no guarda el CVV** y cifra el número al persistir.

## 2. Decisiones que necesito antes de programar

| # | Hueco | Opciones | Recomendación |
|---|---|---|---|
| Q1 | **Dónde se guarda el perfil.** ACC-004 es el primer CU que escribe perfiles. Hoy la app usa el puente `RepositoriosAlmacenGui`, que guarda en la memoria de la GUI. Ese almacén no tiene campo `sal`, así que ahí no se puede cumplir RNF-07. Los Repository JPA (PostgreSQL) ya existen y tienen pruebas. | **(a)** Pasar ya a PostgreSQL los CU migrados (ACC-002, ACC-004, ACC-005, ACC-006), con un script de datos iniciales que siembre catálogos, roles, permisos, módulos, parámetros y las cuentas de demostración. Inconveniente: hasta migrar CLI, EMP y demás, sus pantallas simuladas no ven los clientes nuevos. **(b)** Seguir con el puente: guardar en la memoria de la GUI con sal vacía. No cumple RNF-07 y se pierde al cerrar la app. | **(a)**. Es lo que pediste: que funcione sin datos simulados, con el orden GUI → servicios → dominio → BD. Las pantallas no migradas seguirán con sus datos de demostración hasta su turno. |
| Q2 | **3 intentos fallidos al validar los datos** (DA-ACC-004, nodo 25). No están en la GUI ni en DS-ACC-004 v15. | **(a)** Implementarlos como dice el DA: un `RegistroEnCurso` en la Capa de Servicios cuenta los rechazos de ACC-005; al tercero se cierra el formulario y se muestra el inicio. El DS v16 lo añade. **(b)** Omitirlos y llevar el DA a la v16. | **(a)**. Sigue el DA, la fuente de los flujos (ADR-004). |

Decisiones que tomo salvo que digas otra cosa, porque las fija el modelo:
- **La cuenta.** Se usa la misma cuenta candidata que verificó ACC-006 (P1 = A). Al guardar: `Usuario.cambiarCredencial(credencial)` con sal aleatoria (puerto `GeneradorSal`), rol CLIENTE según `ROL_CLIENTE` + `IRepositorioRoles` y estado ACTIVA (ya la dejó así `activar()`).
- **El CVV no se guarda.** Solo se usa al verificar la tarjeta en ACC-005.
- **Orden de guardado.** Cuenta y cliente se guardan en **una sola transacción**, con `IRepositorioPersonas.guardar(cliente)` (cascada a la cuenta). El DA los muestra como dos pasos (10 y 15); si falla la BD no queda nada a medias.
- **Cifrado del número de tarjeta al persistir.** El modelo lo pide, pero RNF-08 (cifrado/contingencia) quedó para el final del plan. Lo dejo registrado en `discrepancias.md` y no lo implemento ahora, salvo que lo pidas.

## 3. Archivos (con Q1 = a, Q2 = a)

| Capa | Cambio |
|---|---|
| domain | `Usuario.cambiarCredencial`, asignar el rol; `IRepositorioRoles`; `IRepositorioPersonas.guardar` |
| application | `usecases/CrearPerfilCliente` (incluye `ValidarDatos` y usa la `VerificacionEnCurso` de ACC-006), `RegistroEnCurso` (Q2), puerto `GeneradorSal`, DTO de resultado |
| infrastructure | `RepositorioPersonasJpa.guardar` (Cliente, tarjeta, sitio, cuenta), `RepositorioRolesJpa`, `GeneradorSalAleatoria`, script de datos iniciales `DatosIniciales` (Q1) |
| presentation | `CrearPerfilControlador` (implementa `PuertoCrearPerfil.crearCliente` y conserva el `RegistroEnCurso`); `CrearPerfilPanel` cambia lo mínimo para el contador de Q2 |
| raíz | `App` compone con los Repository JPA (Q1) |
| tests | `CuAcc004CrearPerfilTest` (FP, FA y FE por rama), pruebas JPA de guardado y la prueba de la GUI |
| docs | DS-ACC-004 v16 completo, `docs/trazabilidad/CU-ACC-004.md`, `discrepancias.md` |

## 4. Pruebas (una por rama del DA / fragmento del DS)

| Flujo | Prueba | Qué comprueba |
|---|---|---|
| FP | `cuAcc004_fp_datosValidosYCorreoVerificadoGuardanClienteYCuenta` | Hash con sal, rol CLIENTE, tarjeta sin CVV y sitio |
| FE-1 | `cuAcc004_fe1_datosInvalidosMuestranError` | Se puede volver al formulario |
| FE-2 | `cuAcc004_fe2_tercerRechazoCierraElRegistro` | Solo con Q2 = a |
| FE-3 | `cuAcc004_fe3_correoNoVerificadoNoGuardaNada` | No se guarda nada |
| FE-4 | `cuAcc004_fe4_errorDeBaseDeDatosAlGuardarNoDejaNadaAMedias` | Ni la cuenta ni el cliente quedan guardados |
| Integración JPA | — | Guardar y volver a leer el cliente; iniciar sesión (ACC-002) con la cuenta nueva |

## 5. Orden de trabajo

1. TDD: el FP en rojo → dominio → interactor → adaptadores → verde.
2. Repetir con cada FE.
3. Si Q1 = a: datos iniciales y cambio del composition root, comprobando que las cuentas de demostración siguen entrando con sus módulos.
4. Escribir la especificación DS-ACC-004 v16 y la matriz.
5. Pasar la revisión de código.
6. Commit y push.

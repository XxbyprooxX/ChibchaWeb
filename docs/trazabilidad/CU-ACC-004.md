# Trazabilidad CU-ACC-004 Crear Perfil

- **Estado:** implementado.
- **Cadena:** CU → DA → DS → código → test (ADR-006).
- **DS de referencia:** el código coincide con la especificación v16 [`DS-ACC-004-Crear-Perfil.md`](../modelo-v16/DS-ACC-004-Crear-Perfil.md). Dibujado en el .qea v16 el 2026-12-02 desde el código ([`DS-ACC-004`](../modelo-v16/modelo/secuencia/DS-ACC-004-crear-perfil.md); desde el 2026-12-03 un solo diagrama en UML 2.x, con try/catch en marcos y `ref` con gates), pendiente de la revisión del usuario en EA.
- **Decisiones del usuario (2026-11-30):** Q1 = a (PostgreSQL) y Q2 = a (3 rechazos) ([plan](../planes/plan-cu-acc-004.md)).

## Matriz

| Paso de DA-ACC-004 | Mensaje(s) del DS v16 | Código (clase.método) | Test | Estado |
|---|---|---|---|---|
| 2 Seleccionar «Crear Perfil» / 3 Mostrar formulario | 0 | `CrearPerfilPanel.alMostrar` → `PuertoCrearPerfil.nuevoRegistro` → `RegistroEnCurso.nuevo` | `cuAcc004_fe2_alTercerRechazoElRegistroSeCierra` | ✓ v16 (G2) |
| 5–7 Completar datos, Confirmar, Capturar datos | 1–6 | `CrearPerfilPanel.confirmar`, `FormularioPerfil.obtenerDatos` (sin cambios) | `CrearPerfilDesdeLaGuiTest.*` | ✓ |
| 8 ACC-005 Validar Datos / 24 ¿Resultado? | 7–12 | `CrearPerfilControlador.validar` → `ServicioCrearPerfil.validarRegistro` → `ServicioValidarDatos.validarDatos` | `cuAcc004_fp_…`, `cuAcc004_fe1_datosInvalidosMuestranErrorYPermitenCorregir` | ✓ v16 (G1) |
| 24 = No → 9 Mostrar error → 14 Aceptar → 25 ¿Intentos fallidos < 3? = Sí → formulario | 11, 14–15 | `RegistroEnCurso.registrarRechazo`, `cerrado()`; `Mensajes.error` | `cuAcc004_fe1_…` | ✓ v16 (G2) |
| 25 = No → cerrar y mostrar el inicio | 15–16 | `CrearPerfilPanel` → `acceso.mostrar(INICIO)` si `registroCerrado()` | `cuAcc004_fe2_tercerRechazoCierraElRegistro`, `cuAcc004_fe2_unErrorDeBaseDeDatosNoCuentaComoRechazo`, `cuAcc004_fe2_alTercerRechazoElRegistroSeCierra` | ✓ v16 (G2) |
| 24 = Sí → 13 ACC-006 Realizar Autenticación en dos pasos | 17 | `VerificacionCorreoDialog.verificar` (ref DS-ACC-006); `VerificacionesRecientes.registrar` | `CrearPerfilDesdeLaGuiTest.cuAcc004_fp_…` | ✓ v16 (G6) |
| 26 ¿Correo verificado? = No → 16 mensaje → 17 Aceptar → 18 inicio | 18, 23–24 | `CrearPerfilPanel` (diálogo devuelve `false`); `ServicioCrearPerfil.correoVerificado` → `CORREO_NO_VERIFICADO` | `cuAcc004_fe3_correoNoVerificadoNoGuardaNada`, `cuAcc004_fe3_elCorreoVerificadoDebeSerElDelFormulario`, `cuAcc004_fe3_sinVerificarElCorreoNoSeCrea` | ✓ |
| 26 = Sí → 10 Guardar credenciales en el almacén Usuario | 25–38 | `ServicioCrearPerfil.guardar`: `ServicioValidarDatos.validarDatos` (otra vez), `EnsambladorPersona.ensamblar`, `IRepositorioRoles.buscarPorCodigo(ROL_CLIENTE)`, `Usuario.cambiarCredencial(cred, GeneradorSal.generar())`, `asignarRol`, `activar` | `cuAcc004_fp_datosValidosYCorreoVerificadoGuardanClienteYCuenta`, `cuAcc004_losDatosSeVuelvenAValidarAntesDeGuardar` | ✓ v16 (G3, G4, G7) |
| 15 Guardar datos del cliente en el almacén Cliente | 39 | `IRepositorioPersonas.guardar` → `RepositorioPersonasJpa` (`EscritorPersonaJpa`, una transacción) + `PersonasConEspejoGui` (copia de la GUI) | `GuardarPerfilJpaTest.guardaClienteCuentaTarjetaYSitioYLaCuentaPuedeIniciarSesion` | ✓ v16 (G5) |
| 12 Mostrar registro exitoso → 14 Aceptar → inicio | 40–42 | `PERFIL_CREADO` → `Mensajes.exito`, `acceso.mostrar(INICIO)` | `cuAcc004_fp_elClienteQuedaEnPostgreSQLYPuedeIniciarSesion` | ✓ |
| 27 evento «Error al conectar a la base de datos» → 11 mensaje | 13, 22, 41 | `ErrorAccesoDatos` → `ERROR_CONEXION_BD` → `ExcepcionBaseDatos` → `Mensajes.errorBaseDatos` | `cuAcc004_fe4_errorDeBaseDeDatosAlGuardar`, `GuardarPerfilJpaTest.siFallaLaBaseNoQuedaNadaAMedias` | ✓ |
| 27 evento al guardar → «Guardar datos del cliente en archivo de contingencia cifrado» (plan v16, 4.2; falta en el DA y el DS v16) | — | `ServicioCrearPerfil.guardarCliente` → `IAlmacenContingencia.guardarCliente(cliente)` → `AlmacenContingenciaArchivo` (Strategy: `IAlgoritmoCifrado`, algoritmo del parámetro `ALGORITMO_CONTINGENCIA`) | `cuAcc004_fe4_losDatosDelClienteVanAlArchivoDeContingencia`, `cuAcc004_fp_conBaseDisponibleNoSeUsaLaContingencia`, `ContingenciaArchivoTest` | pendiente de dibujar en el .qea |
| — (transición Q1 = a) | — | `PersonasConEspejoGui` y `UsuariosEnTransicion` (unicidad en los dos almacenes, cuentas eliminadas o cambiadas por pantallas simuladas), `CopiaInicialEnLaGui` | `TransicionGuiPostgreSQLTest.*` | ✓ (registrado en discrepancias.md) |
| 31/32 almacenes Usuario y Cliente | — | PostgreSQL (`usuario`, `persona`, `cliente`, `tarjeta_credito`, `sitio_web`); datos iniciales `DatosInicialesDesdeGui` | `DatosInicialesDesdeGuiTest.*`, `AppConPostgreSQLTest` | ✓ (Q1) |

## Diferencias DS-ACC-004 v15 ↔ código

G1–G7 (detalle en la especificación v16). La decisión para todas es **(b): DS en la v16**. G2 sale de la decisión Q2 = a; G5 y G6 se registran en discrepancias.md.

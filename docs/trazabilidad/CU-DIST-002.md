# Trazabilidad CU-DIST-002 Crear Perfil Distribuidor

- **Estado:** implementado. Incluye CU-ACC-005.
- **Cadena:** CU → DA → modelo de dominio → código → test (ADR-006; sin DS).
- **Decisiones (2026-12-01, por recomendación):** T2 y T3 ([plan](../planes/plan-cu-dist.md)).

## Matriz

| Paso de DA-DIST-002 | Elemento del dominio (v15) | Código (clase.método) | Test | Estado |
|---|---|---|---|---|
| 2 Seleccionar «Crear Perfil Distribuidor» / 3 Formulario (Enviar y Cancelar) | — | `CrearDistribuidorPanel` (`VistaCrearPerfil`) | (GUI, sin cambios) | ✓ |
| 5 Rellenar / 6 «Enviar» / 7 Capturar información | `DatosPerfil` (DTO) | `VistaCrearPerfil.enviar` → `ValidacionMapper.aDatos` | `GestionDistribuidoresDesdeLaGuiTest.*` | ✓ |
| 8 ACC-005 Validar Datos («include») | `ValidarDatos` | pantalla: `PuertoValidarDatos.validar` (copia de la GUI); servicio: `CrearPerfilDistribuidor.crear` → `ServicioValidarDatos.validarDatos(SolicitudValidacion.alCrear(DISTRIBUIDOR, …))` | `cuDist002_fe1_*` | Δ Z2 |
| 21 ¿Resultado? [False] → 9 Error en los datos (Reintentar y Salir) / 22 ¿Opción? | `ResultadoValidacion` | `DATOS_NO_VALIDOS` → `ExcepcionNegocio` → `Mensajes.errorDatosReintentar` | `cuDist002_fe1_datosNoValidosNoSeGuardan`, `cuDist002_fe1_unCodigoDeDistribuidorRepetidoSeRechaza`, `cuDist002_fe1_elServicioRechazaUnCodigoQueYaTieneOtroDistribuidor` | ✓ |
| 21 [True] → 10 Guardar credenciales en Usuario → 14 Guardar datos del distribuidor | `CategoriaDistribuidor.inicial` (menor umbral), `ParametroSistema` `ROL_DISTRIBUIDOR`, `IRepositorioRoles.buscarPorCodigo`, `Usuario.cambiarCredencial` (sal, RNF-07), `asignarRol`, `activar`, `IRepositorioPersonas.guardar` (una transacción) | `CrearPerfilDistribuidor.crear` → `EnsambladorPersona.ensamblar` → `PersonasConEspejoGui.guardar` | `cuDist002_fp_seGuardanLaCuentaYElDistribuidorConCategoriaInicialYRolDistribuidor`, `cuDist002_fp_elDistribuidorNuevoQuedaEnPostgreSQLYEnLaGuiYPuedeEntrar` | ✓ |
| 15 Registro exitoso → 16 Aceptar → 17 menú | — | `PERFIL_CREADO` → `Mensajes.exito` | `cuDist002_fp_*` | ✓ |
| Evento «Error al conectar a la base de datos» → 11 | `ErrorAccesoDatos` | `ServicioCrearPerfilDistribuidor.crearPerfilDistribuidor` (catch) → `ERROR_CONEXION_BD` → `ExcepcionBaseDatos` | `cuDist002_fe2_errorAlConectarALaBaseDeDatos`, `cuDist002_fe2_siFallaAlGuardarNoQuedaNada` | ✓ |

## Diferencias

| ID | Diferencia | Salida |
|---|---|---|
| Z1 | El DA guarda credenciales (10) y distribuidor (14) en dos acciones; el código lo hace en una transacción, como ACC-004 (G5) y EMP-002 (W1). | v16: una sola acción o nota de transacción. |
| Z2 | ACC-005 corre en la pantalla (copia de la GUI) y otra vez en la Capa de Servicios contra PostgreSQL, como EMP-002 (W2). | Temporal (transición). |

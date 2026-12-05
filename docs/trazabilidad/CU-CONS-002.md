# Trazabilidad CU-CONS-002 Consultar Cliente

- **Estado:** implementado; las diferencias marcadas Δ están registradas en `discrepancias.md` y las decide el equipo (v16).
- **Cadena:** CU → DA → modelo de dominio → código → test (ADR-006; sin DS).
- **Decisiones (2026-12-01, por recomendación):** R1–R4 ([plan](../planes/plan-cu-cons.md)). Patrón del modelo: Proxy de protección (`ProxyAutorizacionConsultas` → `ServicioConsultas`).
- CONS-003 y CONS-004 siguen exactamente los mismos pasos con Distribuidor y Empleado (sus matrices remiten a esta).

## Matriz

| Paso de DA-CONS-002 | Elemento del dominio (v15) | Código (clase.método) | Test | Estado |
|---|---|---|---|---|
| 3 Formulario de filtros (Buscar y Limpiar) / 4 Criterios y «Buscar» / 5 Capturar datos | `CriterioBusqueda` | `ConsultaPersonasPanel` → `ConsultasControlador.consultarClientes(criterio, valor)` | `ConsultasDesdeLaGuiTest.cuCons002_fp_*` | ✓ |
| (verificarAcceso del Proxy) | `Rol.obtenerAlcance("CONS-002")`, `AlcancePermiso`, `IRepositorioPersonas.buscarPorCuenta` | `ProxyAutorizacionConsultas.consultarClientes` → `limitar` (alcance PROPIO → `criterio.conPropietario`) | `cuCons002_fa1_conAlcancePropioElClienteSoloSeVeASiMismo`, `cuCons002_fe3_unRolSinPermisoNoConsulta`, `ConsultasDesdeLaGuiTest.cuCons002_fa1_*` | ✓ (R1) |
| 6 Ejecutar consulta de Clientes / 7 Recuperar lista de resultados | `IRepositorioPersonas.listarPorTipo(Cliente)`, `ResumenPersona` | `ServicioConsultas.consultarClientes` → `buscar` | `cuCons002_fp_conAlcanceTodosSeListanLosClientesQueCumplenElCriterio` | ✓ |
| 8 ¿Hay algún elemento? [No] → 9 Sin resultados (Finalizar) | — | lista vacía → mensaje de la pantalla | `cuCons002_fe1_busquedaSinResultadosDevuelveListaVacia` | ✓ |
| 8 [Sí] → 10 Lista (Seleccionar) → 12 Seleccionar → 14 Datos básicos → 15 Opciones (Más detalles, Salir) | `ResumenPersona` (vista básica) | `ConsultasControlador.enLaGui` (copia de la GUI por nombre de usuario, R2) → `ConsultaPersonasPanel` | `ConsultasDesdeLaGuiTest.cuCons002_fp_*` | ✓ |
| 17 ¿Opción? [Más detalles] → 19 Consultar datos detallados → 21 Vista detallada (Cerrar) | `IRepositorioPersonas.buscarPorId` | `ConsultaPersonasPanel.verDetalle` → `ConsultasControlador.verDetalle` → `ProxyAutorizacionConsultas.consultarDetalleCliente` (PROPIO exige su propio id) → `ServicioConsultas.consultarDetalleCliente` → `DetallePersonaDialog` | `cuCons002_fp_masDetallesDevuelveLaVistaDetallada`, `cuCons002_fa1_conAlcancePropioNoSePuedeVerElDetalleDeOtro` | Δ AC1 (R4) |
| 17 [Salir] → 20 Cerrar consulta y mostrar menú | — | pantalla (sin cambios) | — | ✓ |
| Evento «Error al conectar a la base de datos» → 24 | `ErrorAccesoDatos` | Proxy → `ConsultaRechazada(ERROR_CONEXION_BD)` → `ExcepcionBaseDatos` → `Mensajes.errorBaseDatos` | `cuCons002_fe2_errorAlConectarALaBaseDeDatos`, `ConsultasDesdeLaGuiTest.cuCons002_fe2_errorDeBaseDeDatos` | ✓ |

## Diferencias

| ID | Diferencia | Salida |
|---|---|---|
| AC1 | El modelo devuelve la entidad (`Cliente`) en el detalle; el controlador no puede ver el dominio (ADR-007), así que el servicio devuelve `ResumenPersona` y la vista detallada usa la copia de la GUI. | v16: el detalle devuelve un DTO. |
| AC2 | `ConsultarCliente/ConsultarDistribuidor/ConsultarEmpleado` agrupa seis operaciones (Proxy del modelo) en lugar de «un interactor por CU» (CLAUDE.md 4.3); manda el modelo (R3). | Registrado en el plan. |
| AC3 | La matriz de permisos por rol no está en el modelo; se tomó de la GUI presentada (R1). | Confirmar con el equipo. |

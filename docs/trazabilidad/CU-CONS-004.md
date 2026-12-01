# Trazabilidad CU-CONS-004 Consultar Empleado

- **Estado:** implementado; las diferencias marcadas Δ están registradas en `discrepancias.md` y las decide el equipo (v16).
- **Cadena:** CU → DA → modelo de dominio → código → test (ADR-006; sin DS).
- **Decisiones:** R1–R4 ([plan](../planes/plan-cu-cons.md)). Los pasos de DA-CONS-004 son los mismos de DA-CONS-002 con Empleado; ver la matriz de [CU-CONS-002](CU-CONS-002.md) para el detalle paso a paso.

## Matriz

| Paso de DA-CONS-004 | Elemento del dominio (v15) | Código (clase.método) | Test | Estado |
|---|---|---|---|---|
| 3–5 Filtros, criterios, «Buscar» | `CriterioBusqueda` | `ConsultasControlador.consultarEmpleados` | `ConsultasDesdeLaGuiTest.cuCons004_*` | ✓ |
| verificarAcceso («CONS-004») | `Rol.obtenerAlcance`, `AlcancePermiso` | `ProxyAutorizacionConsultas.consultarEmpleados` | `cuCons004_fa1_elEmpleadoSoloSeVeASiMismo`, `cuCons004_fe3_unaSesionInexistenteNoConsulta`, `ConsultasDesdeLaGuiTest.cuCons004_fa1_*` | ✓ (R1) |
| 6–7 Ejecutar consulta y recuperar lista | `IRepositorioPersonas.listarPorTipo(Empleado)` | `ServicioConsultas.consultarEmpleados` | `cuCons004_fp_conAlcanceTodosSeListanYSeDetallan`, `ConsultasDesdeLaGuiTest.cuCons004_fp_rrhhConsultaTodosLosEmpleados` | ✓ |
| 8 [No] → 9 Sin resultados | — | lista vacía | `cuCons004_fe1_sinResultados` | ✓ |
| 17 [Más detalles] → 19 Datos detallados → 21 Vista detallada | `IRepositorioPersonas.buscarPorId` | `ProxyAutorizacionConsultas.consultarDetalleEmpleado` (PROPIO exige su propio id) → `ServicioConsultas` | `cuCons004_fp_conAlcanceTodosSeListanYSeDetallan`, `cuCons004_fa1_elEmpleadoSoloSeVeASiMismo` | Δ AC1 |
| Evento «Error al conectar a la base de datos» | `ErrorAccesoDatos` | `ConsultaRechazada(ERROR_CONEXION_BD)` → `ExcepcionBaseDatos` | `cuCons004_fe2_errorAlConectarALaBaseDeDatos` | ✓ |

# Trazabilidad CU-EMP-004 Eliminar Perfil Empleado

- **Estado:** implementado.
- **Cadena:** CU → DA → modelo de dominio → código → test (ADR-006; sin DS).
- **Decisiones (2026-11-30, por recomendación):** V1–V4 ([plan](../planes/plan-cu-emp.md)).

## Matriz

| Paso de DA-EMP-004 | Elemento del dominio (v15) | Código (clase.método) | Test | Estado |
|---|---|---|---|---|
| 2 Seleccionar «Eliminar Perfil Empleado» / 3 Lista / 4 Seleccionar / 5 Información (Eliminar perfil y Cancelar) | `Empleado` | `EliminarEmpleadoPanel` (`VistaEliminarPerfil`) → `EliminarPerfilEmpleadoControlador.empleados` (copia de la GUI) | (GUI) | Δ X3 |
| 6 «Eliminar perfil» → 7 Eliminar perfil (almacenes Empleado y Usuario) | `IRepositorioPersonas.eliminar` (persona y cuenta, V3 = a) | `EliminarPerfilEmpleadoControlador.eliminarEmpleado` → `ServicioEliminarPerfilEmpleado.eliminarPerfilEmpleado` → `eliminar` → `RepositorioPersonasJpa.eliminar`; la GUI quita el empleado y su cuenta | `cuEmp004_fp_seBorranElEmpleadoYSuCuenta`, `GestionEmpleadosDesdeLaGuiTest.cuEmp004_fp_*` | ✓ |
| 8 Mensaje de eliminación exitosa | — | `PERFIL_ELIMINADO` → `Mensajes.exito` | `cuEmp004_fp_*` | ✓ |
| (sin nodo) Eliminar el propio perfil | regla de la GUI (V4 = a) | `PROPIO_PERFIL` → `ExcepcionNegocio` → `Mensajes.advertencia` | `cuEmp004_fe1_noSePuedeEliminarElPropioPerfil`, `GestionEmpleadosDesdeLaGuiTest.cuEmp004_fe1_*` | Δ Y1 |
| Evento «Error al conectar a la base de datos» → 13 | `ErrorAccesoDatos` | `ERROR_CONEXION_BD` → `ExcepcionBaseDatos` | `cuEmp004_fe2_errorAlConectarALaBaseDeDatos` | ✓ |
| (sin nodo) El empleado ya no existe | — | `PERFIL_NO_ENCONTRADO` → `ExcepcionNegocio` | `cuEmp004_fe3_elEmpleadoDebeExistir` | ✓ |

## Diferencias

| ID | Diferencia | Salida |
|---|---|---|
| Y1 | La GUI no deja eliminar el propio perfil; el DA y el modelo no lo dicen. | V4 = a. v16: decisión «¿Es su propio perfil?» en el DA. |
| Y2 | Recibe el nombre de usuario del empleado elegido en lugar de `idEmpleado` (transición). | Temporal. |

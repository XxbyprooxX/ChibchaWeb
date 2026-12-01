# Trazabilidad CU-DIST-004 Eliminar Perfil Distribuidor

- **Estado:** implementado.
- **Cadena:** CU → DA → modelo de dominio → código → test (ADR-006; sin DS).
- **Decisiones (2026-12-01, por recomendación):** T3 y T4 ([plan](../planes/plan-cu-dist.md)).

## Matriz

| Paso de DA-DIST-004 | Elemento del dominio (v15) | Código (clase.método) | Test | Estado |
|---|---|---|---|---|
| 3 Lista de distribuidores / 4 Seleccionar / 5 Información (Eliminar perfil y Cancelar) | `Distribuidor` | `EliminarPerfilDistribuidorControlador.distribuidores` (copia de la GUI) → `EliminarDistribuidorPanel` | `GestionDistribuidoresDesdeLaGuiTest.cuDist004_*` | ✓ |
| 6 «Eliminar perfil» → 7 Eliminar perfil (almacenes Distribuidor y Usuario) | `IRepositorioPersonas.eliminar` (la cuenta va en cascada; `eliminarCuenta` del modelo) | `EliminarPerfilDistribuidor.eliminar` → `RepositorioPersonasJpa.eliminar`; después sale de la copia de la GUI | `cuDist004_fp_seBorranElDistribuidorYSuCuenta`, `cuDist004_fp_elDistribuidorEliminadoYaNoPuedeEntrar` | ✓ (T4 = a) |
| 8 Eliminación exitosa → 10 Aceptar → 11 menú | — | `PERFIL_ELIMINADO` → `Mensajes.exito` | `cuDist004_fp_*` | ✓ |
| Evento «Error al conectar a la base de datos» → 13 | `ErrorAccesoDatos` | `ERROR_CONEXION_BD` → `ExcepcionBaseDatos` | `cuDist004_fe1_errorAlConectarALaBaseDeDatos` | ✓ |
| — (el distribuidor elegido ya no existe) | — | `PERFIL_NO_ENCONTRADO` → `ExcepcionNegocio` | `cuDist004_fe2_elDistribuidorDebeExistir` | ✓ |

## Diferencias

| ID | Diferencia | Salida |
|---|---|---|
| AB1 | Las ventas y los cheques de la demostración (DIST-005/006/007, fuera de alcance) viven solo en la memoria de la GUI y se van con la copia del distribuidor eliminado. | Se resuelve si esos CU entran al alcance. |

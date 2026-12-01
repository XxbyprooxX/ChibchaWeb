# Trazabilidad CU-CLI-001 Gestionar Perfil Cliente

- **Estado:** implementado (menú del módulo; sin lógica de negocio propia).
- **Cadena:** CU → DA → modelo de dominio → código → test (ADR-006; sin DS).
- CLI-001 es el caso de uso «Gestionar…» que agrupa el módulo Clientes (`ModuloSistema.casoDeUsoGestion = "CLI-001"`).
  Lo extienden CLI-002, CLI-003 y CLI-004, que son los que llegan a la Capa de Servicios.

## Matriz

| Paso de DA-CLI-001 | Elemento del dominio (v15) | Código (clase.método) | Test | Estado |
|---|---|---|---|---|
| 2 Seleccionar «Gestión del Cliente» | `ModuloSistema` (módulo CLIENTES), `Rol.obtenerModulosHabilitados()` (RF-31, cargado por ACC-002) | `BarraLateral` → `Navegador.ir(Rutas.CLIENTES)` | `CuAcc002IniciarSesionTest.*` (módulos según el rol) | ✓ |
| 3 Mostrar opciones: Modificar Perfil, Eliminar Perfil y Ordenar Eliminación de Perfil | puntos de extensión de CLI-002, CLI-003 y CLI-004 | `GestionClientePanel` (Cliente: Modificar y Ordenar eliminación; Administrador: Solicitudes de eliminación) | `CuCli002…`, `CuCli003…`, `CuCli004…` | Δ M1 |
| (resumen) Estado del perfil «Eliminación pendiente» | `SolicitudEliminacion.estaPendiente` | `GestionClientePanel.alMostrar` → `PuertoResumen.solicitudesEliminacion` (copia de la GUI que mantiene `EspejoSolicitudesGui`) | `EliminacionPerfilClienteDesdeLaGuiTest.cuCli004_yCli003_*` | ✓ |

## Diferencias

| ID | Diferencia | Salida |
|---|---|---|
| M1 | El DA muestra las tres opciones juntas; la GUI muestra Modificar y Ordenar eliminación al Cliente y «Solicitudes de Eliminación» (CLI-003) al Administrador, que es el actor de cada CU. | Se mantiene la GUI presentada. v16: dividir la acción del DA por actor o anotar la condición. |

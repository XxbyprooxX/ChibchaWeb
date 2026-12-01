# Trazabilidad CU-EMP-001 Gestionar Empleado

- **Estado:** implementado (menú del módulo; sin lógica de negocio propia).
- **Cadena:** CU → DA → modelo de dominio → código → test (ADR-006; sin DS).
- **Decisiones (2026-11-30, por recomendación):** V1–V4 ([plan](../planes/plan-cu-emp.md)).
- Lo extienden EMP-002, EMP-003 y EMP-004, que son los que llegan a la Capa de Servicios.

## Matriz

| Paso de DA-EMP-001 | Elemento del dominio (v15) | Código (clase.método) | Test | Estado |
|---|---|---|---|---|
| 2 Selecciona «Gestionar Empleado» | `ModuloSistema` (módulo EMPLEADOS), `Rol.obtenerModulosHabilitados()` (RF-31, ACC-002) | `BarraLateral` → `Navegador.ir(Rutas.EMPLEADOS)` | `CuAcc002IniciarSesionTest.*` (módulos según el rol) | ✓ |
| 3 Mostrar opciones: Crear, Modificar y Eliminar Perfil Empleado | puntos de extensión de EMP-002, EMP-003 y EMP-004 | `GestionEmpleadosPanel` (tres opciones; resumen por área desde la copia de la GUI) | `CuEmp002…`, `CuEmp003…`, `CuEmp004…`, `GestionEmpleadosDesdeLaGuiTest.*` | ✓ |

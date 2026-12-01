# Plan CU-EMP-001…004 Gestión de Empleados

- **Estado:** decisiones V1–V4 tomadas por recomendación (el usuario pidió avanzar sin esperar, 2026-11-30); implementado (matrices en `docs/trazabilidad/CU-EMP-00X.md`).
- **Trazabilidad:** ningún EMP tiene DS. Cadena **CU → DA → modelo de dominio → código → test** (ADR-006).
- **Actores:** Administrador y Personal RR.HH. (vía EMP-001).

## 1. Qué dice el modelo

| CU | DA | Operación del modelo v15 (`ServicioPerfilEmpleado`) |
|---|---|---|
| EMP-001 Gestionar Empleado | «Gestionar Empleado» → mostrar Crear, Modificar y Eliminar | — (menú; lo extienden EMP-002/003/004) |
| EMP-002 Crear Perfil Empleado (incluye ACC-005) | formulario → Enviar → capturar → ACC-005 → ¿Resultado? [False] error con Reintentar/Salir; [True] guardar credenciales (Usuario) → guardar empleado (Empleado) → registro exitoso; evento error de BD | `crearPerfil(datos)`: área (y nivel si es Soporte); datos comunes; código; validar (ACC-005); cuenta con el rol del área; guardar |
| EMP-003 Modificar Perfil Empleado (incluye ACC-005) | lista → seleccionar → información → elegir y escribir → Enviar → ACC-005 → ¿Resultado? → actualizar en Empleado / error con Reintentar/Salir; evento error de BD | `modificarPerfil(idEmpleado, datos)`: correo, teléfono (y nivel); validar; guardar |
| EMP-004 Eliminar Perfil Empleado | lista → seleccionar → información (Eliminar perfil y Cancelar) → «Eliminar perfil» → eliminación exitosa; evento error de BD; almacenes Empleado y Usuario | `eliminarPerfil(idEmpleado)`: buscarPorId; eliminarCuenta(empleado) |

## 2. Decisiones (tomadas por recomendación)

| # | Hueco | Opciones | Decisión |
|---|---|---|---|
| V1 | **Qué edita EMP-003.** El modelo cambia correo, teléfono y nivel; la GUI presentada deja editar todos los datos (personales, usuario, contraseña opcional, código, área y nivel). | (a) lo de la GUI; (b) solo lo del modelo. | **(a)**, como CLI-002 (U1). Cambiar de área cambia el rol de la cuenta (`AreaEmpleado.rolAsociado`). |
| V2 | **Transición.** Las pantallas que listan empleados y las consultas leen la memoria de la GUI. | (a) PostgreSQL y espejo en la GUI; (b) solo PostgreSQL. | **(a)**, como ACC-004 y CLI. |
| V3 | **Cómo se elimina (EMP-004).** | (a) borrado del empleado y su cuenta, como dice el modelo (`eliminarCuenta`; el DA toca los almacenes Empleado y Usuario); (b) eliminación lógica. | **(a)**: ningún otro registro migrado apunta a un empleado todavía. |
| V4 | **Eliminar el propio perfil.** La GUI no deja que el usuario en sesión elimine su propio perfil; el modelo no lo dice. | (a) mantener la regla de la GUI; (b) quitarla. | **(a)**: evita cerrar la sesión activa por accidente. |

Además, como en CLI: las operaciones reciben el **nombre de usuario** del empleado (los ids de la GUI no son los de
PostgreSQL), ACC-005 valida en la pantalla y otra vez en la Capa de Servicios, y la lista de empleados de la pantalla
sigue leyendo la copia de la GUI, que el espejo mantiene al día. «Reintentar/Salir» y «Cancelar» son de la pantalla.

## 3. Archivos

| Capa | Cambio |
|---|---|
| modelo.dominio | `Empleado.cambiarDatosLaborales`; `IRepositorioPersonas.eliminar` |
| modelo.servicios | `CrearPerfilEmpleado`, `ModificarPerfilEmpleado`, `EliminarPerfilEmpleado`; ayuda común con CLI-002 para aplicar datos personales y cuenta |
| modelo.persistencia | `RepositorioPersonasJpa.eliminar`; `EscritorPersonaJpa.actualizar` con los datos del empleado y el rol |
| controlador | `CrearPerfilEmpleadoControlador`, `ModificarPerfilEmpleadoControlador`, `EliminarPerfilEmpleadoControlador` (con espejo en la GUI) |
| vista | sin cambios de pantalla |
| tests | `CuEmp002…`, `CuEmp003…`, `CuEmp004…` (aceptación) e integración con PostgreSQL |
| docs | `docs/trazabilidad/CU-EMP-00X.md`, `trazabilidad.md`, `discrepancias.md` |

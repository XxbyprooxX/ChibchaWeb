# Plan CU-DIST-001…004 Gestión de Distribuidores

- **Estado:** el 2026-12-01 tomé las decisiones T1–T5 por recomendación. El usuario pidió avanzar sin esperar respuesta (memoria «avanzar solo por casos de uso»).
- **Trazabilidad:** ningún DIST tiene DS, así que la cadena es **CU → DA → modelo de dominio → código → test** (ADR-006).
- **Actores:** Administrador y Personal RR.HH. (vía DIST-001). El módulo `DISTRIBUIDORES` solo lo habilitan esos roles.
- **Paquetes:** ADR-007. Se sigue el mismo patrón que EMP (`plan-cu-emp.md`).

## 1. Qué dice el modelo

| CU | DA | Operación del modelo v15 (`ServicioPerfilDistribuidor`) |
|---|---|---|
| DIST-001 Gestionar Distribuidores y Comisiones | «Gestionar Distribuidor» → mostrar Crear, Modificar, Eliminar y **Generar Cheque** | — (menú, que extienden DIST-002/003/004) |
| DIST-002 Crear Perfil Distribuidor (incluye ACC-005) | formulario → Enviar → capturar → ACC-005 → ¿Resultado? False: error con Reintentar/Salir. True: guardar credenciales (Usuario) → guardar distribuidor → registro exitoso. Evento: error de BD | `crearPerfil(datos)`: datos comunes, código, **categoría inicial** (la de menor umbral), validar (ACC-005), `ROL_DISTRIBUIDOR` → `repositorioRoles`, `registrarCuenta`, guardar |
| DIST-003 Modificar Perfil Distribuidor (incluye ACC-005) | lista → seleccionar → información → elegir y escribir → Enviar → ACC-005 → ¿Resultado? → actualizar en Distribuidor, o error con Reintentar/Salir. Evento: error de BD | `modificarPerfil(id, datos)`: correo y teléfono; validar; guardar |
| DIST-004 Eliminar Perfil Distribuidor | lista → seleccionar → información (Eliminar perfil y Cancelar) → «Eliminar perfil» → eliminación exitosa. Evento: error de BD. Almacenes Distribuidor y Usuario | `eliminarPerfil(id)`: `buscarPorId`; `eliminarCuenta(distribuidor)` |

## 2. Decisiones (tomadas por recomendación)

| # | Hueco | Opciones | Decisión |
|---|---|---|---|
| T1 | **Qué edita DIST-003.** El modelo cambia el correo y el teléfono. La GUI presentada deja editar los datos personales, el usuario, la contraseña (opcional) y el código. | (a) lo de la GUI; (b) solo lo del modelo. | **(a)**, igual que CLI-002 y EMP-003. La categoría **no** se edita: la decide DIST-007 Clasificar, que está fuera de alcance. |
| T2 | **Rol de la cuenta nueva.** | (a) parámetro `ROL_DISTRIBUIDOR` + `IRepositorioRoles`, como dice el modelo; (b) constante. | **(a)**. Los datos iniciales cargan `ROL_DISTRIBUIDOR = DISTRIBUIDOR`. |
| T3 | **Transición.** Las pantallas que listan distribuidores y comisiones (DIST-005, fuera de alcance) leen la memoria de la GUI. | (a) PostgreSQL más el espejo en la GUI; (b) solo PostgreSQL. | **(a)**, como ACC-004, CLI y EMP. |
| T4 | **Cómo se elimina (DIST-004).** | (a) borrado del distribuidor y su cuenta (`eliminarCuenta`; el DA toca los almacenes Distribuidor y Usuario); (b) eliminación lógica. | **(a)**. Las ventas y cheques de la demo viven solo en la memoria de la GUI (DIST-005/006/007 están fuera de alcance) y se van con la copia. |
| T5 | **«Generar Cheque» en el menú de DIST-001** es DIST-005, que está fuera de alcance según la cláusula segunda. | (a) dejar la opción simulada, como se presentó; (b) quitarla. | **(a)**: la GUI se conserva (ADR-003) y la opción no se migra. |

Además, como en EMP:
- las operaciones reciben el **nombre de usuario** del distribuidor, porque los ids de la GUI no son los de PostgreSQL;
- ACC-005 valida en la pantalla y otra vez en la Capa de Servicios;
- «Reintentar/Salir» y «Cancelar» son de la pantalla.

## 3. Archivos

| Capa | Cambio |
|---|---|
| modelo.dominio | `Distribuidor.cambiarCodigoDistribuidor`; `ParametroSistema.ROL_DISTRIBUIDOR` |
| modelo.servicios | `CrearPerfilDistribuidor`, `ModificarPerfilDistribuidor`, `EliminarPerfilDistribuidor`, `ResultadoEliminacionDistribuidor` |
| modelo.persistencia | `EscritorPersonaJpa.actualizar` con el código del distribuidor |
| controlador | `CrearPerfilDistribuidorControlador`, `ModificarPerfilDistribuidorControlador`, `EliminarPerfilDistribuidorControlador` (con espejo en la GUI); los puertos ganan `ExcepcionNegocio` |
| vista | los tres paneles de distribuidores declaran `ExcepcionNegocio` (la pantalla común ya lo muestra) |
| transicion / App | parámetro `ROL_DISTRIBUIDOR` en los datos iniciales; composición |
| tests | `CuDist002…`, `CuDist003…`, `CuDist004…` (aceptación) y `GestionDistribuidoresDesdeLaGuiTest` (PostgreSQL) |
| docs | `docs/trazabilidad/CU-DIST-00X.md`, `trazabilidad.md`, `discrepancias.md` |

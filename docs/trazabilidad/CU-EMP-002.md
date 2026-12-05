# Trazabilidad CU-EMP-002 Crear Perfil Empleado

- **Estado:** implementado. Incluye CU-ACC-005.
- **Cadena:** CU → DA → modelo de dominio → código → test (ADR-006; sin DS).
- **Decisiones (2026-11-30, por recomendación):** V1–V4 ([plan](../planes/plan-cu-emp.md)).

## Matriz

| Paso de DA-EMP-002 | Elemento del dominio (v15) | Código (clase.método) | Test | Estado |
|---|---|---|---|---|
| 2 Seleccionar «Crear Perfil Empleado» / 3 Formulario (Enviar y Cancelar) | — | `CrearEmpleadoPanel` (`VistaCrearPerfil`) | (GUI, sin cambios) | ✓ |
| 5 Rellenar / 6 «Enviar» / 7 Capturar información | `DatosPerfil` (DTO) | `VistaCrearPerfil.enviar` → `FormularioPerfil.obtenerDatos` → `ValidacionMapper.aDatos` | `GestionEmpleadosDesdeLaGuiTest.*` | ✓ |
| 8 ACC-005 Validar Datos («include») | `ValidarDatos` | pantalla: `PuertoValidarDatos.validar` (copia de la GUI); servicio: `CrearPerfilEmpleado.crear` → `ServicioValidarDatos.validarDatos(SolicitudValidacion.alCrear(EMPLEADO, ...))` (PostgreSQL) | `cuEmp002_fe1_*` | Δ W2 |
| 21 ¿Resultado? [False] → 9 Error en los datos (Reintentar y Salir) / 22 ¿Opción? | `ResultadoValidacion` | `DATOS_NO_VALIDOS` → `ExcepcionNegocio` → `Mensajes.errorDatosReintentar` (Reintentar / Salir en la pantalla) | `cuEmp002_fe1_datosNoValidosNoSeGuardan`, `cuEmp002_fe1_unCodigoDeEmpleadoRepetidoEsDatoYaRegistrado` | ✓ |
| 21 [True] → 10 Guardar credenciales en Usuario → 14 Guardar datos del empleado en Empleado | `Usuario.cambiarCredencial` (sal, RNF-07), `Usuario.asignarRol(AreaEmpleado.rolAsociado())`, `Usuario.activar`, `IRepositorioPersonas.guardar` (cuenta y empleado en una transacción) | `CrearPerfilEmpleado.crear` → `EnsambladorPersona.ensamblar` → `PersonasConEspejoGui.guardar` (PostgreSQL y copia de la GUI) | `cuEmp002_fp_seGuardanLaCuentaYElEmpleadoConElRolDeSuArea`, `GestionEmpleadosDesdeLaGuiTest.cuEmp002_fp_*` | ✓ |
| 15 Mensaje de registro exitoso | — | `PERFIL_CREADO` → `Mensajes.exito` | `cuEmp002_fp_*` | ✓ |
| Evento «Error al conectar a la base de datos» → 11 | `ErrorAccesoDatos` | `ServicioCrearPerfilEmpleado.crearPerfilEmpleado` (catch) → `ERROR_CONEXION_BD` → `ExcepcionBaseDatos` | `cuEmp002_fe2_errorAlConectarALaBaseDeDatos`, `cuEmp002_fe2_siFallaAlGuardarNoQuedaNada` | ✓ |

## Diferencias

| ID | Diferencia | Salida |
|---|---|---|
| W1 | El DA guarda credenciales (10) y empleado (14) en dos acciones; el código lo hace en una transacción, como ACC-004 (G5). | v16: una sola acción o nota de transacción. |
| W2 | ACC-005 corre en la pantalla (copia de la GUI) y otra vez en la Capa de Servicios contra PostgreSQL, como en CLI-002 (N2). | Temporal (transición). |

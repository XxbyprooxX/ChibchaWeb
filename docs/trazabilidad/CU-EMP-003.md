# Trazabilidad CU-EMP-003 Modificar Perfil Empleado

- **Estado:** implementado. Incluye CU-ACC-005.
- **Cadena:** CU → DA → modelo de dominio → código → test (ADR-006; sin DS).
- **Decisiones (2026-11-30, por recomendación):** V1–V4 ([plan](../planes/plan-cu-emp.md)).

## Matriz

| Paso de DA-EMP-003 | Elemento del dominio (v15) | Código (clase.método) | Test | Estado |
|---|---|---|---|---|
| 2 Seleccionar «Modificar Perfil Empleado» / 3 Lista de empleados | `Empleado` | `ModificarEmpleadoPanel` → `ModificarPerfilEmpleadoControlador.empleados` (copia de la GUI) | `GestionEmpleadosDesdeLaGuiTest.*` | Δ X3 |
| 4 Seleccionar empleado / 5 Información (Modificar) / 6 Elegir / 8 Escribir / 9 «Enviar» / 10 Capturar | `DatosPerfil` (DTO) | `VistaModificarPerfil` → `FormularioPerfil.obtenerDatos` → `ValidacionMapper.aDatos` | (GUI, sin cambios) | ✓ |
| 11 ACC-005 Validar Datos («include») | `ValidarDatos` | pantalla: `PuertoValidarDatos.validar`; servicio: `ModificarPerfilEmpleado.modificar` → `ServicioValidarDatos.validarDatos(SolicitudValidacion.alModificar(EMPLEADO, ...))` | `cuEmp003_fe1_*` | Δ W2 |
| 24 ¿Resultado? [False] → 15 Error en los datos (Reintentar y Salir) | `ResultadoValidacion` | `DATOS_NO_VALIDOS` → `ExcepcionNegocio` → `Mensajes.errorDatosReintentar` | `cuEmp003_fe1_unCodigoDeOtroEmpleadoNoSeGuarda`, `cuEmp003_fe1_elNivelSoloEsParaSoporte` | ✓ |
| 24 [True] → 12 Actualizar datos en el almacén Empleado | `Persona.actualizarDatosPersonales`, `Usuario.cambiarNombreUsuario/cambiarCredencial/asignarRol`, `Empleado.cambiarDatosLaborales`, `IRepositorioPersonas.guardar` | `ModificarPerfilEmpleado.modificar` → `AplicadorDatosPerfil` → `aplicarDatosLaborales` → `RepositorioPersonasJpa.guardar` → `EscritorPersonaJpa.actualizar`; espejo `ServicioPerfiles.actualizarEmpleado` | `cuEmp003_fp_*`, `cuEmp003_fa1_*`, `cuEmp003_fa2_alPasarASoporteRecibeNivelYElRolDelArea`, `GestionEmpleadosDesdeLaGuiTest.cuEmp003_fa2_*` | Δ X1 |
| 14 Mensaje de modificación exitosa | — | `CAMBIOS_GUARDADOS` → `Mensajes.exito` | `cuEmp003_fp_*` | ✓ |
| Evento «Error al conectar a la base de datos» → 13 | `ErrorAccesoDatos` | `ERROR_CONEXION_BD` → `ExcepcionBaseDatos` | `cuEmp003_fe2_errorAlConectarALaBaseDeDatos` | ✓ |
| (sin nodo) El empleado ya no existe | — | `PERFIL_NO_ENCONTRADO` → `ExcepcionNegocio` | `cuEmp003_fe3_elEmpleadoDebeExistir` | ✓ |

## Diferencias

| ID | Diferencia | Salida |
|---|---|---|
| X1 | `modificarPerfil` del modelo cambia correo, teléfono y nivel. Por V1 = a se cambia lo que deja la GUI: datos personales, usuario, contraseña (opcional, sal nueva), código, área (con el rol del área) y nivel. | v16: `Empleado.cambiarDatosLaborales` y `Usuario.asignarRol` al cambiar de área. |
| X2 | Recibe el nombre de usuario del empleado elegido en lugar de `idEmpleado` (transición). | Temporal. |
| X3 | La lista sale de la copia de la GUI, que el espejo mantiene al día. | Temporal (transición). |

## Transición

- Las cuentas que el espejo copia desde PostgreSQL (ACC-004, EMP-002) reciben su foto de hash al copiarse (`RepositoriosAlmacenGui.alCopiarCuenta` → `UsuariosEnTransicion.tomarFoto`): una clave cambiada antes del primer ingreso sigue valiendo (`GestionEmpleadosDesdeLaGuiTest.cuEmp003_fa1_*`).
- Si el espejo en la GUI fallara después de guardar en PostgreSQL, se registra en el log y no se informa como «no se guardó». Hoy solo puede fallar con el interruptor de demostración `chibchaweb.simularErrorBD`, que hace fallar antes a PostgreSQL.

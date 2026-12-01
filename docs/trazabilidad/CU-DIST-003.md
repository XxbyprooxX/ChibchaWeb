# Trazabilidad CU-DIST-003 Modificar Perfil Distribuidor

- **Estado:** implementado. Incluye CU-ACC-005.
- **Cadena:** CU → DA → modelo de dominio → código → test (ADR-006; sin DS).
- **Decisiones (2026-12-01, por recomendación):** T1 y T3 ([plan](../planes/plan-cu-dist.md)).

## Matriz

| Paso de DA-DIST-003 | Elemento del dominio (v15) | Código (clase.método) | Test | Estado |
|---|---|---|---|---|
| 3 Lista de distribuidores / 4 Seleccionar / 5 Información (Modificar) | `Distribuidor` | `ModificarPerfilDistribuidorControlador.distribuidores` (copia de la GUI, T3 = a) → `ModificarDistribuidorPanel` | `GestionDistribuidoresDesdeLaGuiTest.cuDist003_*` | ✓ |
| 6 Elegir / 8 Escribir / 9 «Enviar» / 10 Capturar datos | `DatosPerfil` (DTO) | `VistaModificarPerfil` → `ValidacionMapper.aDatos` | `cuDist003_fp_*` | ✓ |
| 11 ACC-005 Validar Datos | `ValidarDatos` (`alModificar`, excluye al propio distribuidor) | `ModificarPerfilDistribuidor.modificar` | `cuDist003_fe1_datosNoValidosNoCambianNada` | Δ AA2 |
| 24 ¿Resultado? [True] → 12 Actualizar datos en el almacén Distribuidor | `Persona.actualizarDatosPersonales`, `Usuario.cambiarNombreUsuario`, `Usuario.cambiarCredencial` (sal nueva), `Distribuidor.cambiarCodigoDistribuidor`, `IRepositorioPersonas.guardar` | `ModificarPerfilDistribuidor.modificar` → `EscritorPersonaJpa.actualizar`; después `ServicioPerfiles.actualizarDistribuidor` (copia de la GUI) | `cuDist003_fp_losDatosValidosQuedanActualizados`, `cuDist003_fa1_codigoYContrasenaNuevosConSalNueva`, `cuDist003_fp_elCambioQuedaEnPostgreSQLYEnLaGui` | Δ AA1 (T1 = a) |
| 14 Modificación exitosa → 18 Aceptar → 19 menú | — | `CAMBIOS_GUARDADOS` → `Mensajes.exito` | `cuDist003_fp_*` | ✓ |
| 24 [False] → 15 Error (Reintentar y Salir) / 25 ¿Opción? | `ResultadoValidacion` | `DATOS_NO_VALIDOS` → `ExcepcionNegocio` → `Mensajes.errorDatosReintentar` | `cuDist003_fe1_*` | ✓ |
| Evento «Error al conectar a la base de datos» → 13 | `ErrorAccesoDatos` | `ERROR_CONEXION_BD` → `ExcepcionBaseDatos` | `cuDist003_fe2_errorAlConectarALaBaseDeDatos` | ✓ |
| — (el distribuidor elegido ya no existe) | — | `PERFIL_NO_ENCONTRADO` → `ExcepcionNegocio` | `cuDist003_fe3_elDistribuidorDebeExistir` | ✓ |

## Diferencias

| ID | Diferencia | Salida |
|---|---|---|
| AA1 | El modelo (`modificarPerfil`) cambia el correo y el teléfono. El código, como la GUI presentada, cambia los datos personales, el usuario, la contraseña y el código (T1 = a). La categoría no se edita (la decide DIST-007, fuera de alcance). | v16: ampliar la operación del modelo. |
| AA2 | ACC-005 corre en la pantalla y otra vez en la Capa de Servicios (transición), como EMP-003. | Temporal. |

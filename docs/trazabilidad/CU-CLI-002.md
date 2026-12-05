# Trazabilidad CU-CLI-002 Modificar Perfil Cliente

- **Estado:** implementado.
- **Cadena:** CU → DA → DS → código → test (ADR-006). Desde el 2026-12-03 CLI-002 tiene DS (decisión del usuario: es
  uno de los 5 DS de la entrega). Incluye CU-ACC-005: en DS-CLI-002 es un `ref` a DS-ACC-005 con gates, dos veces (N2).
- **Decisiones (2026-11-30, por recomendación):** U1 = a, U2 = a ([plan](../planes/plan-cu-cli.md)).

## Matriz

| Paso de DA-CLI-002 | Elemento del dominio (v15) | Código (clase.método) | Test | Estado |
|---|---|---|---|---|
| 2 Seleccionar «Modificar Perfil» / 3 Formulario con datos actuales (Guardar y Cancelar) | — | `ModificarPerfilClientePanel.alMostrar` → `FormularioPerfil.cargar(Sesion.persona())` | (GUI, sin cambios) | ✓ |
| 5 Editar Datos Personales y Modo de Pago / 6 «Guardar» / 7 Capturar datos | `DatosPerfil` (DTO) | `ModificarPerfilClientePanel.guardar` → `FormularioPerfil.obtenerDatos` → `ValidacionMapper.aDatos` | `ModificarPerfilClienteDesdeLaGuiTest.*` | ✓ |
| 8 ACC-005 Validar Datos («include») | `ValidarDatos` (CU-ACC-005) | pantalla: `ModificarPerfilClienteControlador.validar` (copia de la GUI); servicio: `ModificarPerfilCliente.modificar` → `ServicioValidarDatos.validarDatos(SolicitudValidacion.alModificar(...))` (PostgreSQL) | `cuCli002_fe1_*` | Δ N2 |
| 21 ¿Datos Válidos? [No] → 10 Mensaje de error en los datos | `ResultadoValidacion` | `DATOS_NO_VALIDOS` → `ExcepcionNegocio` → `Mensajes.error` | `cuCli002_fe1_datosNoValidosNoSeGuardan`, `cuCli002_fe1_unCorreoDeOtroClienteEsDatoYaRegistrado`, `ModificarPerfilClienteDesdeLaGuiTest.cuCli002_fe1_*` | ✓ |
| 21 [Sí] → 9 Guardar Datos del Cliente en la Base de Datos | `Persona.actualizarDatosPersonales`, `Usuario.cambiarNombreUsuario`, `Usuario.cambiarCredencial`, `SitioWeb.cambiarPlan`, `Pagador.establecerTarjetaPredeterminada`, `IRepositorioPersonas.guardar` | `ModificarPerfilCliente.aplicarDatosPersonales/aplicarCuenta/aplicarModoDePago` → `RepositorioPersonasJpa.guardar` → `EscritorPersonaJpa.actualizar`; espejo `ServicioPerfiles.actualizarCliente` | `cuCli002_fp_losDatosPersonalesValidosQuedanGuardados`, `cuCli002_fa1_*`, `cuCli002_fa2_*`, `cuCli002_fa3_*`, `ModificarPerfilClienteDesdeLaGuiTest.cuCli002_fp/fa1/fa2/fa3_*` (tarjeta repetida sin duplicar; cambio de usuario sigue en PostgreSQL) | Δ N1 |
| 11 Mensaje de cambios guardados | — | `CAMBIOS_GUARDADOS` → `Mensajes.exito` | `cuCli002_fp_*` | ✓ |
| Evento «Error al conectar a la base de datos» → 12 | `ErrorAccesoDatos` | `ServicioModificarPerfilCliente.modificarPerfilCliente` (catch) → `ERROR_CONEXION_BD` → `ExcepcionBaseDatos` | `cuCli002_fe2_errorAlConectarALaBaseDeDatos` | ✓ |
| (sin nodo) La sesión no es de un cliente | actor Cliente | `CLIENTE_NO_ENCONTRADO` | `cuCli002_fe3_laSesionDebeSerDeUnCliente` | ✓ |

## DS-CLI-002 (un solo diagrama en el .qea v16, generado con `scripts/ds_cli_002.py`)

| Paso de DA-CLI-002 | Mensajes de DS-CLI-002 | Código (clase.método) | Test |
|---|---|---|---|
| 2-3 Seleccionar «Modificar Perfil» / formulario con datos actuales | clic en «Modificar Perfil» (`Tile`) → `nav.ir(CLI_MODIFICAR)` → `alMostrar` → `Sesion.persona()` → `formulario.cargar` (`limpiar`, `opt [p instanceof Cliente c]`, `opt [t != null]`) | `GestionClientePanel` (lambda de la tarjeta), `Navegador.ir`, `ModificarPerfilClientePanel.alMostrar`, `FormularioPerfil.cargar` | (GUI, sin cambios) |
| 5-7 Editar, «Guardar», capturar datos | `guardar` → `obtenerDatos` (con `actualizarTarjeta.isSelected()`) | `ModificarPerfilClientePanel.guardar`, `FormularioPerfil.obtenerDatos` | `ModificarPerfilClienteDesdeLaGuiTest.*` |
| 8 ACC-005 (pantalla, copia de la GUI) | `validar` → `ValidarDatosControlador.validar` → `aSolicitud` (`alModificar`) → **ref ACC-005** (`validarEnLaGui`) → `aPantalla`; `break [ERROR_CONEXION_BD] FE-2`, `break [!r.isValido()] FE-1` | `ModificarPerfilClienteControlador.validar`, `ValidarDatosControlador.validar`, `ValidacionMapper` | `ModificarPerfilClienteDesdeLaGuiTest.cuCli002_fe1_*` |
| 8-9 ACC-005 (servicio, PostgreSQL) y guardar | `actualizarCliente` → `aDatos` → `ejecutar` → Boundary `try` `modificar` → `break FE-3` → `SolicitudValidacion.alModificar` → **ref ACC-005** (`validarRegistro`) → `break FE-2`, `break FE-1` → `aplicarDatosPersonales`, `aplicarCuenta` (FA-1), `aplicarModoDePago` (`loop` `cambiarPlan`, `opt FA-2` `establecerTarjetaPredeterminada`) → `personas.guardar` | `ServicioModificarPerfilCliente.modificarPerfilCliente/modificar/aplicarModoDePago`, `AplicadorDatosPerfil`, `RepositorioPersonasJpa.guardar` | `cuCli002_fp_*`, `cuCli002_fa1_*`, `cuCli002_fa2_*`, `cuCli002_fe1_*`, `cuCli002_fe2_*`, `cuCli002_fe3_*` |
| 11 Mensaje de cambios guardados / 15 menú de gestión | `alt [CAMBIOS_GUARDADOS]` `reflejarEnLaGui` (`espejoGui.actualizarCliente`) → `Mensajes.exito` → `volver` → `nav.ir(rutaPadre)`; catch `ExcepcionBaseDatos` FE-2 y `ExcepcionNegocio` FE-1/FE-3 | `ModificarPerfilClienteControlador.actualizarCliente/reflejarEnLaGui`, `Vista.volver` | `ModificarPerfilClienteDesdeLaGuiTest.cuCli002_fp_*` |

`ModificarPerfilCliente`, `usuariosJpa`, `personasJpa`, `validarEnLaGui`, `ValidarDatosControlador`, `ServicioPerfiles` y
`ModificarPerfilClienteControlador` se ejemplifican en DS-ACC-001; `GestionClientePanel` (con su tarjeta) y
`ModificarPerfilClientePanel` (con su `FormularioPerfil` en modo EDICION_CLIENTE) en DS-ACC-002, al iniciar sesión un
Cliente.

## Diferencias DA / modelo ↔ código

| ID | Diferencia | Salida |
|---|---|---|
| N1 | `modificarPerfil` del modelo cambia correo, teléfono y dirección. Por U1 = a se cambia también lo que deja la GUI: nombre, identificación, usuario, contraseña (opcional, con sal nueva), paquete y plan de pago y una tarjeta nueva (predeterminada). | v16: `Persona.actualizarDatosPersonales`, `Usuario.cambiarNombreUsuario`, `SitioWeb.cambiarPlan`, `Pagador.establecerTarjetaPredeterminada`. |
| N2 | ACC-005 corre dos veces: la pantalla valida sobre la copia de la GUI (como antes) y la Capa de Servicios vuelve a validar contra PostgreSQL antes de guardar, como dice el modelo. | Temporal (transición); al migrar las demás pantallas queda una sola validación. |
| N3 | Recibe el nombre de usuario en sesión en lugar de `idCliente` (los ids de la GUI no son los de PostgreSQL). | Temporal (transición). |

## Transición

- El espejo en la GUI no copia la contraseña: la GUI conserva su hash y `UsuariosEnTransicion` (foto por objeto de cuenta, no por nombre) sigue resolviendo la cuenta por PostgreSQL, también tras cambiar el nombre de usuario.
- Las tarjetas se actualizan por número en su fila (conservan su id); una tarjeta repetida reemplaza a la anterior también en la GUI.
- Si el espejo falla después de guardar en PostgreSQL, se registra en el log y no se informa como «no se guardó».

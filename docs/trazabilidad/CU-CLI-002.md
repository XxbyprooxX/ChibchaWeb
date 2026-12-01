# Trazabilidad CU-CLI-002 Modificar Perfil Cliente

- **Estado:** implementado.
- **Cadena:** CU → DA → modelo de dominio → código → test (ADR-006; sin DS). Incluye CU-ACC-005.
- **Decisiones (2026-11-30, por recomendación):** U1 = a, U2 = a ([plan](../planes/plan-cu-cli.md)).

## Matriz

| Paso de DA-CLI-002 | Elemento del dominio (v15) | Código (clase.método) | Test | Estado |
|---|---|---|---|---|
| 2 Seleccionar «Modificar Perfil» / 3 Formulario con datos actuales (Guardar y Cancelar) | — | `ModificarPerfilClientePanel.alMostrar` → `FormularioPerfil.cargar(Sesion.persona())` | (GUI, sin cambios) | ✓ |
| 5 Editar Datos Personales y Modo de Pago / 6 «Guardar» / 7 Capturar datos | `DatosPerfil` (DTO) | `ModificarPerfilClientePanel.guardar` → `FormularioPerfil.obtenerDatos` → `ValidacionMapper.aDatos` | `ModificarPerfilClienteDesdeLaGuiTest.*` | ✓ |
| 8 ACC-005 Validar Datos («include») | `ValidarDatos` (CU-ACC-005) | pantalla: `ModificarPerfilClienteControlador.validar` (copia de la GUI); servicio: `ModificarPerfilCliente.modificar` → `ValidarDatos.ejecutar(SolicitudValidacion.alModificar(...))` (PostgreSQL) | `cuCli002_fe1_*` | Δ N2 |
| 21 ¿Datos Válidos? [No] → 10 Mensaje de error en los datos | `ResultadoValidacion` | `DATOS_NO_VALIDOS` → `ExcepcionNegocio` → `Mensajes.error` | `cuCli002_fe1_datosNoValidosNoSeGuardan`, `cuCli002_fe1_unCorreoDeOtroClienteEsDatoYaRegistrado`, `ModificarPerfilClienteDesdeLaGuiTest.cuCli002_fe1_*` | ✓ |
| 21 [Sí] → 9 Guardar Datos del Cliente en la Base de Datos | `Persona.actualizarDatosPersonales`, `Usuario.cambiarNombreUsuario`, `Usuario.cambiarCredencial`, `SitioWeb.cambiarPlan`, `Pagador.establecerTarjetaPredeterminada`, `IRepositorioPersonas.guardar` | `ModificarPerfilCliente.aplicarDatosPersonales/aplicarCuenta/aplicarModoDePago` → `RepositorioPersonasJpa.guardar` → `EscritorPersonaJpa.actualizar`; espejo `ServicioPerfiles.actualizarCliente` | `cuCli002_fp_losDatosPersonalesValidosQuedanGuardados`, `cuCli002_fa1_*`, `cuCli002_fa2_*`, `cuCli002_fa3_*`, `ModificarPerfilClienteDesdeLaGuiTest.cuCli002_fp/fa1/fa2/fa3_*` (tarjeta repetida sin duplicar; cambio de usuario sigue en PostgreSQL) | Δ N1 |
| 11 Mensaje de cambios guardados | — | `CAMBIOS_GUARDADOS` → `Mensajes.exito` | `cuCli002_fp_*` | ✓ |
| Evento «Error al conectar a la base de datos» → 12 | `ErrorAccesoDatos` | `ModificarPerfilCliente.ejecutar` (catch) → `ERROR_CONEXION_BD` → `ExcepcionBaseDatos` | `cuCli002_fe2_errorAlConectarALaBaseDeDatos` | ✓ |
| (sin nodo) La sesión no es de un cliente | actor Cliente | `CLIENTE_NO_ENCONTRADO` | `cuCli002_fe3_laSesionDebeSerDeUnCliente` | ✓ |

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

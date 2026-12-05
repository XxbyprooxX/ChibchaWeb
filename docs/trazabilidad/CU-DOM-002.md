# Trazabilidad CU-DOM-002 Solicitar Registro de Dominio

- **Estado:** implementado; las diferencias marcadas Δ están registradas en `discrepancias.md` y las decide el equipo (v16).
- **Cadena:** CU → DA → modelo de dominio → código → test (ADR-006; sin DS).
- **Decisiones (2026-12-01, por recomendación):** S1–S5 ([plan](../planes/plan-cu-dom.md)). Patrón del modelo: Adapter para el registrador externo (`IRegistradorDominios` → `AdaptadorRegistradorExterno`).

## Matriz

| Paso de DA-DOM-002 | Elemento del dominio (v15) | Código (clase.método) | Test | Estado |
|---|---|---|---|---|
| 2 «Solicitar Registro de Dominio» / 3 Formulario (Enviar y Cancelar) / 5 Ingresar dominios y «Enviar» | — | `SolicitarRegistroDominioPanel` | `DominiosDesdeLaGuiTest.cuDom002_fp_*` | ✓ |
| 6 Capturar datos | `SolicitudDominio(REGISTRO, …)`, `agregarOpcion(url, prioridad)` | `ServicioSolicitarRegistroDominio.armar` | `cuDom002_fp_elXmlEnviadoLlevaPropietarioYOpcionesConSuPrioridad` | ✓ |
| 7 Validar información | `validarCantidadOpciones()`, `OpcionDominio.validarFormatoUrl()`, `validarIdentificacionPropietario()` y `opcionesDistintas()` (S2) | `SolicitudDominio.erroresDeValidacion` ← `ServicioSolicitarRegistroDominio.validarSolicitud` (pantalla) y `ServicioSolicitarRegistroDominio.solicitarRegistro` (servicio) | `cuDom002_validarInformacion_*`, `DominiosDesdeLaGuiTest.cuDom002_fe1_*` | Δ AD2 (S2) |
| 8 ¿Datos válidos? [No] → 10 Error (Reintentar y Salir) → 14 | — | `Codigo.DATOS_NO_VALIDOS`; `Mensajes.errorDatosReintentar` | `cuDom002_fe1_identificacionNoValidaNoSeEnviaNada`, `cuDom002_fe1_urlConFormatoNoValidoIndicaLaOpcion`, `cuDom002_fe1_opcionesRepetidasNoSonValidas`, `cuDom002_fe1_sinOpcionesOMasDeTresNoEsValido`, `cuDom002_fe1_soloUnClientePuedeSolicitar`, `DominiosDesdeLaGuiTest.cuDom002_fe1_unaCuentaQueNoEsClienteEnPostgreSQLRecibeUnMensaje` | ✓ |
| (antes de 9) Disponibilidad de cada opción | `registrador.verificarDisponibilidad(url)` → `OpcionDominio.setValida` | `IRegistradorDominios.verificarDisponibilidad` → `OpcionDominio.registrarValidez` | `cuDom002_fp_siLaPrimeraNoEstaDisponibleSeRegistraLaSiguientePorPrioridad` | ✓ (S1) |
| 9 Generar archivo XML (RF-19) | `IGeneradorXml.generar` | `GeneradorXmlSolicitud.generar` | `cuDom002_fp_elXmlEnviadoLlevaPropietarioYOpcionesConSuPrioridad` | ✓ |
| 11 Enviar archivo XML al registrador (RF-20) | `IRegistradorDominios.enviarSolicitud(xml)`, `SolicitudDominio.marcarEnviada(xml)` | `AdaptadorRegistradorExterno.enviarSolicitud`; `IRepositorioSolicitudesDominio.guardar` → `RepositorioSolicitudesDominioJpa` | `cuDom002_fa1_ningunaOpcionDisponibleLaSolicitudQuedaEnviadaSinDominio` | ✓ |
| 13 Solicitud enviada (Aceptar) → 19 Menú de dominios | — | `XmlSolicitudDialog` + `Mensajes.exito` / `Mensajes.advertencia` | `DominiosDesdeLaGuiTest.cuDom002_fp_laSolicitudQuedaEnPostgreSQLYEnLaGuiConElMismoResultado` | ✓ |
| Evento «El registrador registra el dominio» → 20 Guardar dominio registrado en el almacén Cliente | `marcarRegistrada`, `Cliente.agregarDominio(Dominio)` | `SolicitudDominio.marcarRegistrada(dominio)` → `IRepositorioSolicitudesDominio.guardar` (solicitud y dominio en una transacción, `RepositorioSolicitudesDominioJpa`) → `Cliente.agregarDominio` | `cuDom002_fp_elRegistradorRegistraLaPrimeraOpcionDisponibleYQuedaEnElCliente`, `DominiosDesdeLaGuiTest.cuDom002_fp_elDominioRegistradoQuedaEnElClienteYNoSeDuplicaAlGuardarElPerfil` | ✓ (S1) |
| Evento «Error al conectar a la base de datos» → 21 | `ErrorAccesoDatos` | `Codigo.ERROR_CONEXION_BD` → `ExcepcionBaseDatos` → `Mensajes.errorBaseDatos` | `cuDom002_fe2_errorAlConectarALaBaseDeDatos`, `cuDom002_fe2_siFallaAlGuardarNoQuedaElDominio`, `DominiosDesdeLaGuiTest.cuDom002_fe2_*` | ✓ |
| (no está en el DA) El registrador no responde | `ErrorRed` | `Codigo.ERROR_RED` → `ExcepcionRed` → `Mensajes.errorRed` | `cuDom002_fe3_elRegistradorNoRespondeYNoSeGuardaNada`, `DominiosDesdeLaGuiTest.cuDom002_fe3_*` | Δ AD3 (S3) |
| Transición: copia de la GUI | — | `SolicitarRegistroDominioControlador.reflejarEnLaGui` | `DominiosDesdeLaGuiTest.cuDom002_fp_*` | ✓ (S4) |

## Diferencias

| ID | Diferencia | Salida |
|---|---|---|
| AD2 | La cédula/NIT del propietario y que las opciones sean distintas son reglas de la GUI presentada; el modelo solo tiene `validarCantidadOpciones` y `validarFormatoUrl`. | v16: agregar `validarIdentificacionPropietario` y `opcionesDistintas` a `SolicitudDominio`. |
| AD3 | El error de red con el registrador no está en el DA (solo el de base de datos). | v16: agregar el evento al DA. |
| AD4 | El modelo pide `marcarRegistrada(url)`; el código usa `marcarRegistrada(dominio)`: la solicitud lleva el `Dominio` asignado y el Repository guarda los dos en una transacción (así no queda una solicitud REGISTRADA sin dominio). | Confirmar con el equipo; v16: `marcarRegistrada(dominio)`. |
| AD5 | Mientras se valida, la solicitud aún no tiene solicitante (`solicitante` opcional); no puede enviarse sin él (`marcarEnviada`). | Registrado en el plan. |

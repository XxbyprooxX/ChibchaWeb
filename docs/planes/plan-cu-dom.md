# Plan CU-DOM-001 y CU-DOM-002 Dominios

- **Estado:** decisiones S1–S5 tomadas por recomendación el 2026-12-01 (el usuario pidió avanzar sin esperar).
- **Trazabilidad:** sin DS. La cadena es **CU → DA → modelo de dominio → código → test** (ADR-006).
- **Alcance:** DOM-003 Transferir Dominio Existente queda fuera (cláusula segunda) y su pantalla sigue simulada.

## 1. Qué dice el modelo

| CU | DA | Modelo v15 |
|---|---|---|
| DOM-001 Gestionar Dominios | «Gestionar Dominio» → opciones: Solicitar Registro de Dominio y Enviar Datos a Registrador de Dominio | — (menú) |
| DOM-002 Solicitar Registro de Dominio | Sigue estos pasos: <br>1. Formulario (Enviar y Cancelar). <br>2. Ingresar dominios y pulsar «Enviar». <br>3. Capturar datos. <br>4. Validar información. <br>5. **¿Datos válidos?** No: error con Reintentar y Salir. Sí: «Generar archivo XML». <br>6. «Enviar archivo XML al registrador». <br>7. Mensaje de solicitud enviada. <br>8. Evento **«El registrador registra el dominio»**: «Guardar dominio registrado en el almacén Cliente». <br>Evento de error: base de datos. | `ServicioDominios.solicitarRegistro(idCliente, identificacionPropietario, urls[1..3])` hace, en orden: <br>1. `crear SolicitudDominio(REGISTRO, …)` y, por cada URL, `agregarOpcion(url, prioridad)`. <br>2. `validarCantidadOpciones()`. <br>3. `OpcionDominio.validarFormatoUrl()`. <br>4. `registrador.verificarDisponibilidad(url)` → `setValida`. <br>5. `generadorXml.generar` (RF-19). <br>6. `registrador.enviarSolicitud(xml)` (RF-20). <br>7. `marcarEnviada(xml)` → guardar. <br>8. Si el registrador confirma: `marcarRegistrada(url)` → `Cliente.agregarDominio(dominio)` → guardar. |

Entidades del modelo que entran: `SolicitudDominio` (que compone 1..3 `OpcionDominio`), `Dominio` (que forma parte de `Cliente`) y las enumeraciones `TipoSolicitudDominio` y `EstadoSolicitudDominio`.

## 2. Decisiones (tomadas por recomendación)

| # | Hueco | Decisión |
|---|---|---|
| S1 | **El registrador externo.** El modelo dice que la validez es «simulada aleatoriamente». | Un Adapter `IRegistradorDominios` (puerto en `modelo.servicios`) con su adaptador `RegistradorDominiosSimulado` (en `modelo.integracion`). La aleatoriedad se inyecta (CLAUDE.md 5.5) y la confirmación es inmediata: el registrador asigna la primera opción disponible por orden de prioridad. Si ninguna está disponible, la solicitud queda ENVIADA y no se registra ningún dominio. |
| S2 | **Reglas de «Validar información».** El modelo trae `validarFormatoUrl` y `validarCantidadOpciones` (1 a 3 opciones). La GUI presentada además exige una cédula o NIT válidos (`\d{6,10}` o `\d{9}-\d`) y que las opciones sean distintas. | Se aplican todas. Las de la GUI quedan como operaciones del dominio y se registran para la v16. |
| S3 | **Error de red con el registrador.** No está en el DA (solo el error de base de datos), pero la GUI presentada lo mostraba. | Se conserva (`ErrorRed` → «El registrador externo no responde»). Se registra para la v16. |
| S4 | **Transición.** La pantalla de solicitudes y la de dominios del cliente leen la memoria de la GUI. | Se guarda en PostgreSQL (solicitud, opciones y dominio) y se refleja en la copia de la GUI, como en los demás módulos. |
| S5 | **«Enviar Datos a Registrador de Dominio»** (opción de DOM-001). | Es la lista de solicitudes con su XML (`SolicitudesDominioPanel`). Sigue mostrando la copia de la GUI, que se mantiene al día. No es un CU aparte en el contrato. |

## 3. Archivos

| Capa | Cambio |
|---|---|
| modelo.dominio | `SolicitudDominio`, `OpcionDominio`, `Dominio`, `TipoSolicitudDominio`, `EstadoSolicitudDominio`; `Cliente.agregarDominio`; `IRepositorioSolicitudesDominio` |
| modelo.servicios | `SolicitarRegistroDominio` (interactor); puertos `IRegistradorDominios` e `IGeneradorXml`; DTO de solicitud y resultado |
| modelo.integracion | `RegistradorDominiosSimulado`, `GeneradorXmlSolicitud` |
| modelo.persistencia | `SolicitudDominioJpa`, `OpcionDominioJpa`, `DominioJpa`; `RepositorioSolicitudesDominioJpa`; los dominios del cliente en el mapeo |
| controlador | `SolicitarRegistroDominioControlador` (implementa `PuertoSolicitarRegistroDominio`, con espejo en la GUI) |
| tests | `CuDom002SolicitarRegistroDominioTest` y `DominiosDesdeLaGuiTest` |

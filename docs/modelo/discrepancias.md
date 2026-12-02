# Discrepancias del modelo

Huecos o contradicciones encontrados en el modelo de EA. La sección automática la regenera `scripts/ea_export.py`; la sección manual se edita a mano (fecha, artefacto, descripción, propuesta, estado).

## Registro manual

| Fecha | Artefacto | Descripción | Propuesta | Estado |
|---|---|---|---|---|
| 2026-11-29 | Todos los CU | Ningún CU tiene descripción, escenarios (FP/FA/FE) ni pre/postcondiciones en EA. Los flujos solo existen en los diagramas de actividades, y algunas condiciones en notas vinculadas («Condición: {…}»). | Decidir si el DA es la fuente oficial de los flujos (FP = camino feliz, FA/FE = ramas de cada decisión) o completar los escenarios en EA. Mientras tanto, los flujos de cada CU se derivan del DA al planificar y se confirman contigo. | abierta: pregunta al usuario |
| 2026-11-29 | Convención de IDs | `CLAUDE.md` propone `CU-003`; el modelo usa códigos por módulo (`ACC-002`). | Usar `CU-<código>` (ADR-002). | resuelta (ADR-002) |
| 2026-11-30 | CU-ACC-002 / DA-ACC-002 | La revisión de código mostró que, si en la base falta el parámetro `MAX_INTENTOS_SESION` (o no es numérico) o la cuenta no tiene rol, la excepción llegaba a la pantalla sin mensaje. El DA solo tiene el evento "Error al conectar a la base de datos". | Se informa por la salida FE-2 (`ERROR_CONEXION_BD`, `Mensajes.errorBaseDatos`) con el motivo concreto, sin crear un flujo nuevo. | aplicada; confirmar con el equipo |
| 2026-11-30 | CU-ACC-004 / DA-ACC-004 | DA-ACC-004 guarda credenciales (10) y cliente (15) en dos acciones; el código lo hace en una transacción (`IRepositorioPersonas.guardar`, cuenta en cascada) para no dejar una cuenta sin persona si falla la BD. | Llevar a la v16 una sola acción «Guardar cuenta y cliente» o anotar que las dos van en una transacción (G5 de DS-ACC-004 v16). | aplicada; confirmar con el equipo |
| 2026-11-30 | CU-ACC-004 / Usuario | `Usuario.cambiarCredencial(nuevaCredencial)` del modelo genera la sal adentro; el código la recibe (`cambiarCredencial(credencial, sal)`) de un puerto `GeneradorSal`, porque CLAUDE.md 5.5 pide inyectar la aleatoriedad. También hace falta `Usuario.asignarRol(rol)` para la cuenta nueva. | v16: firma `cambiarCredencial(nuevaCredencial, sal)` y operación `asignarRol(rol)` (G7). | aplicada → v16 |
| 2026-11-30 | Transición (Q1 = a) | Con los CU migrados en PostgreSQL y el resto simulado en memoria, ACC-005 desde CLI-002, EMP-002/003 y DIST-002/003 valida contra la memoria de la GUI (sus ids no son los de PostgreSQL). Los cambios que hagan esas pantallas simuladas no llegan a PostgreSQL hasta migrarlas; los perfiles nuevos de ACC-004 sí se copian a la GUI. Para no romper el acceso (revisión de código): ACC-004 valida la unicidad en los dos almacenes (`PersonasConEspejoGui`, `UsuariosEnTransicion`), y el inicio de sesión niega la entrada a una cuenta eliminada por una pantalla simulada, acepta las cuentas que esas pantallas crean y respeta las claves que cambian (`UsuariosEnTransicion`, `CopiaInicialEnLaGui`). El número de tarjeta se guarda sin cifrar (el modelo pide cifrarlo, RNF-08 quedó para el final del plan). | Se resuelve al migrar cada CU; RNF-08 según el plan de migración. | abierta (temporal) |
| 2026-11-30 | CU-ACC-006 / DA-ACC-004 / ServicioAutenticacion | P1: DA-ACC-004, DS-ACC-004 y la GUI verifican el correo antes de crear la cuenta, pero `ServicioAutenticacion.enviarCodigoVerificacion(nombreUsuario)` / `verificarCodigo` del modelo suponen la cuenta guardada. | Decisión del usuario **A**: se respeta el DA; la cuenta candidata guarda el token en memoria (`VerificacionEnCurso`) y ACC-004 la guardará verificada. Las operaciones del servicio cambian en la v16 (F2 de DS-ACC-006 v16). | resuelta (usuario) → v16 |
| 2026-11-30 | CU-ACC-006 / TokenSeguridad / DA-ACC-006 | P2: el límite de 3 intentos del código está en DS-ACC-006 y en la GUI, pero no en DA-ACC-006 ni en `TokenSeguridad`. | Decisión del usuario **a**: se mantiene. v16: `TokenSeguridad.intentosFallidos`, `registrarIntentoFallido()`, `superaMaximoIntentos(maximo)`, `intentosRestantes(maximo)` y el parámetro `MAX_INTENTOS_CODIGO` (3); añadir la decisión «¿Intentos < 3?» al DA-ACC-006. | resuelta (usuario) → v16 |
| 2026-11-30 | CU-ACC-006 / TokenSeguridad | El reenvío necesita cambiar el código de un token que conserva sus envíos (`enviosRealizados` es del token); el modelo no tiene esa operación. Un token vencido se descarta y el siguiente envío empieza de cero. Si no se pueden leer los parámetros, el diálogo se cierra sin verificar (el DA no tiene esa rama). | v16: `TokenSeguridad.renovarCodigo(codigoHash, emision, vigencia)` usado por `Usuario.emitirToken` (F4); confirmar con el equipo el comportamiento al vencer y ante error de datos. | aplicada; confirmar con el equipo |
| 2026-11-30 | CU-ACC-005 / DA-ACC-005 | Tras D6 la tarjeta solo se verifica si el perfil es Cliente (decisión «¿Es Cliente?» del DA). Si la Capa de Servicios recibe `incluyeTarjeta` para un Empleado o Distribuidor (EMP-002, DIST-002), la tarjeta no se verifica; la GUI actual nunca lo envía. | Definir al migrar EMP-002 / DIST-002 si un Distribuidor (Pagador) registra tarjeta y con qué verificación. | abierta: pregunta al equipo |
| 2026-11-30 | CU-ACC-003 / DA-ACC-003 | H1: el DA va de «Guardar» a «Actualizar contraseña» sin validar la confirmación ni la seguridad de la clave, y no dice qué pasa con una cuenta bloqueada por ACC-002. | Decisión del usuario R1 = a: confirmación + `Usuario.esCredencialSegura`; al guardar se reinician los intentos y se activa la cuenta bloqueada. v16: decisiones «¿Confirmación coincide?», «¿Contraseña segura?» y acción «Desbloquear cuenta» en el DA. | resuelta (usuario) → v16 |
| 2026-11-30 | CU-ACC-003 / Usuario.estaHabilitado | H2: el DA solo pregunta «¿Cuenta encontrada?». Una cuenta INACTIVA o PENDIENTE_VERIFICACION recibe el mismo mensaje de cuenta no encontrada; una BLOQUEADA sí recibe el enlace. | Aplicado según el plan de ACC-003 (sección 3). | aplicada; confirmar con el equipo |
| 2026-11-30 | CU-ACC-003 / INotificador / TokenSeguridad | H3: el modelo no tiene `INotificador.enviarEnlaceRecuperacion`, ni la reconstitución de `TokenSeguridad` desde la base (fechas, usado). El enlace se guarda en la tabla `token_seguridad` (solo el hash, R2 = a). | v16: `INotificador.enviarEnlaceRecuperacion(correo, enlace)`. | aplicada → v16 |
| 2026-11-30 | CU-ACC-001 / DA-ACC-001 | J1: el DA no tiene eventos de error; sin conexión o sin datos iniciales la app no puede mostrar las opciones de acceso. J2: el DA no dice qué son los «datos iniciales de la empresa». | Decisión S1 = a / S2 = a (por recomendación, a pedido del usuario): se leen y validan los parámetros de `ParametroSistema` que usan los CU de acceso; si falla, mensaje y cierre. v16: región interrumpible y decisión «¿Datos iniciales completos?» en el DA. | aplicada → v16; confirmar la lista de parámetros con el equipo |
| 2026-12-01 | CU-TCK-001…005 / Ticket / EstadoTicket (State) | Decisiones K1–K7 (por recomendación, a pedido del usuario). Se implementa el State del modelo con sus 4 estados; la GUI no tiene En atención ni un paso para tomar el ticket: «Guardar» toma y resuelve (K1, AT5). El técnico debe atender el nivel del ticket (K2). El servicio permite subir o bajar de nivel; la pantalla solo ofrece niveles superiores (K3, AT4). Reglas de la GUI: fecha no futura, sitio obligatorio, solución obligatoria y el cliente solo ve sus tickets (K4, AT1, AT3). `fechaCreacion` no está en el modelo (K5, AT2). PostgreSQL es la fuente; la lista de la GUI se reconstruye desde ahí (K6). `registrarSolucion` recibe el momento (K7, AT6). | v16: `fechaCreacion`, `fechaIncidenteValida`, el parámetro de fecha y la regla del cliente; confirmar AT4 y AT5. | abierta (decide el equipo) |
| 2026-12-01 | CU-PAG-001 / CU-PAG-002 / Cargo / IPasarelaPago | Decisiones G1–G5 (por recomendación, a pedido del usuario). La pantalla deja escoger la tarjeta; el modelo usa la predeterminada (G1, AP4). El cobrador es la persona en sesión, no el texto del formulario (G2, AP3). La regla de aprobación de la franquicia simulada (cupo y 8 % al azar) y `TarjetaCredito.descontarCupo` vienen de la GUI (G3, AP5). El cargo va a PostgreSQL con copia en la GUI para el historial (G4). `listarPagadores` devuelve nombres de usuario mientras dure la transición (G5, AP2). | v16: `cargarPago(..., numeroTarjeta)`, `descontarCupo`; confirmar AP3. | abierta (decide el equipo) |
| 2026-12-01 | CU-DOM-001 / CU-DOM-002 / SolicitudDominio / IRegistradorDominios | Decisiones S1–S5 (por recomendación, a pedido del usuario). El modelo dice que la disponibilidad es «simulada»: el registrador es un Adapter con azar inyectado y registra la primera opción disponible por prioridad (S1). La GUI presentada exige cédula/NIT válidos y opciones distintas, que no están en el modelo (S2, AD2). El error de red con el registrador no está en DA-DOM-002 (S3, AD3). `marcarRegistrada(url)` del modelo pasa a `marcarRegistrada(dominio)` para guardar solicitud y dominio en una transacción (AD4). La solicitud y el dominio van a PostgreSQL con copia en la GUI (S4). «Enviar Datos a Registrador» es la lista de solicitudes (S5). | v16: agregar las reglas de S2 y el evento de S3; confirmar AD4. | abierta (decide el equipo) |
| 2026-12-01 | CU-CONS-001…004 / ProxyAutorizacionConsultas | Decisiones R1–R4 (por recomendación, a pedido del usuario). El modelo pide permisos CONS-002/003/004 con alcance, pero no dice qué rol tiene cuál: se tomó de la GUI presentada (cliente, distribuidor, empleado y soporte solo ven sus propios datos; administrador y RR.HH. ven todo; el cliente no consulta distribuidores ni empleados; el distribuidor no consulta empleados). El detalle devuelve un resumen (DTO) y no la entidad, porque el controlador no ve el dominio (ADR-007). `IServicioConsultas` agrupa las seis operaciones del Proxy en lugar de un interactor por CU. | Confirmar la matriz con el equipo; v16: el detalle devuelve un DTO. | aplicada; confirmar con el equipo |
| 2026-12-01 | CU-DIST-002…004 / ServicioPerfilDistribuidor | Decisiones T1–T5 (por recomendación, a pedido del usuario). DIST-003 edita lo que deja la GUI (datos personales, usuario, contraseña y código); el modelo solo cambia correo y teléfono, y la categoría la decide DIST-007 (fuera de alcance). La cuenta nueva toma el rol del parámetro `ROL_DISTRIBUIDOR` (agregado a los datos iniciales). DIST-004 borra distribuidor y cuenta. «Generar Cheque» (DIST-005) del menú DIST-001 sigue simulado. Las ventas y cheques de la demo viven solo en la memoria de la GUI. | v16: ampliar `modificarPerfil`; confirmar con el equipo. | aplicada; confirmar con el equipo |
| 2026-11-30 | CU-EMP-002…004 / ServicioPerfilEmpleado | Decisiones V1–V4 (por recomendación, a pedido del usuario): EMP-003 edita lo que deja la GUI (datos personales, usuario, contraseña, código, área con su rol y nivel), no solo correo, teléfono y nivel; PostgreSQL con espejo en la GUI; EMP-004 borra empleado y cuenta como dice el modelo; no se elimina el propio perfil (regla de la GUI). Credenciales y empleado se guardan en una transacción (DA-EMP-002 tiene dos acciones). Detalle W1–W2, X1–X3 e Y1–Y2 en `docs/trazabilidad/`. | v16: `Empleado.cambiarDatosLaborales`, decisión «¿Es su propio perfil?» en DA-EMP-004. | aplicada → v16; confirmar con el equipo |
| 2026-11-30 | CU-CLI-002 / ServicioPerfilCliente.modificarPerfil | U1 = a (por recomendación): se edita lo que deja la GUI presentada (nombre, identificación, usuario, contraseña opcional, paquete/plan y tarjeta nueva), no solo correo, teléfono y dirección. ACC-005 valida en la pantalla (copia de la GUI) y otra vez en la Capa de Servicios contra PostgreSQL. CLI-001: la GUI muestra las opciones según el actor (Cliente / Administrador). Detalle M1 y N1–N3 en `docs/trazabilidad/`. | v16: operaciones nuevas del dominio (N1) y condición por actor en DA-CLI-001. | aplicada → v16; confirmar con el equipo |
| 2026-11-30 | CU-CLI-003 / CU-CLI-004 / SolicitudEliminacion | Decisiones U3–U5 (por recomendación, a pedido del usuario): eliminación lógica (cuenta INACTIVA, el cliente queda como solicitante [1]); atributo `motivo` y una sola solicitud pendiente por cliente (de la GUI); [Cancelar] de CLI-003 solo muestra el mensaje (DA) aunque `atenderSolicitudEliminacion(id, false)` del modelo cancela; las operaciones reciben el nombre de usuario en sesión, no `idCliente` (transición); `notificarSolicitudEliminacion` recibe el nombre del cliente. Detalle K1–K3 y L1–L3 en `docs/trazabilidad/`. | v16: `SolicitudEliminacion.motivo`, decisión «¿Ya tiene una solicitud pendiente?» en DA-CLI-004, nota de eliminación lógica. | aplicada → v16; confirmar con el equipo |
| 2026-11-29 | CU-PAG-001 / RF-16 | RF-16 carga el pago de hosting a la tarjeta del cliente, pero PAG-001 y PAG-002 solo tienen como actores a Distribuidor y Empleado. | El contrato (cláusula primera) asigna PAG-001 y PAG-002 a **Distribuidor y Empleado**; se implementan con esos actores. | resuelta (contrato) |
| 2026-11-29 | RF-30 | Falta en la numeración (RF-29 → RF-31). Ya figura como duda 1 para el profesor en `Reglas_y_Decisiones_Modelado_Estructural.md` §10. | Esperar respuesta del profesor. | abierta |
| 2026-11-29 | RNF | El .qea no tiene elementos RNF. Los 10 RNF vigentes (RNF-01…RNF-10) están en `Requerimientos_No_Funcionales.md` del paquete del proyecto (ERS 4.5, revisados con el profesor). | Usar ese documento como fuente de los RNF; copiarlo a `docs/` si se aprueba. | abierta |
| 2026-11-29 | Codificación del .qea | El archivo mezcla texto UTF-8 y cp1252 (p. ej. «Contraseña»). | El script lo decodifica (UTF-8 con respaldo cp1252); sin acción en EA. | resuelta |
| 2026-11-29 | Contrato vs. modelo | El contrato toma como referencia la v9 del modelo; el modelo vigente es la v15. En la v15, ACC-005 también lo incluyen DIST-002 y DIST-003, pero el contrato solo menciona ACC-004, CLI-002, EMP-002 y EMP-003 (pendiente 4 de `02_ESTADO_ACTUAL.md`). | Implementar las inclusiones de la v15, que son las del modelo vigente. | abierta |
| 2026-11-29 | Fuera de alcance | Los hallazgos automáticos sobre DIST-005…007, DOM-003 y MIG-001…003 (p. ej. MIG sin DA) no aplican: esos CU están en la cláusula segunda del contrato. | Ignorarlos. | resuelta (contrato) |
| 2026-11-29 | DS-ACC-006 | El DS (sacado del código de la GUI) muestra `«create» ServicioVerificacionCorreo` dentro de `VerificacionCorreoDialog`. Desde la fase 2 el diálogo recibe el puerto ya creado por `ServiciosPresentacion` (ADR-003), porque las pantallas ya no crean servicios. | Mantener el cambio; actualizar el DS en la v16 del modelo si el equipo lo considera necesario. | decidida 2026-11-30: (b) → DS en la v16 |
| 2026-11-29 | CU-ACC-005 / persistencia | ACC-005 consulta duplicados, pero los CU que crean perfiles todavía guardan en el almacén en memoria de la GUI; si ACC-005 consultara PostgreSQL no vería esos perfiles. | Repositorios JPA probados contra PostgreSQL, pero `App` conecta un adaptador en memoria hasta que migren ACC-004, EMP-002 y DIST-002. | abierta: pregunta al usuario |
| 2026-11-29 | DA-ACC-005 vs. IValidadorPerfil | El DA verifica la tarjeta si "¿Es Cliente?"; la nota de `IValidadorPerfil` dice "si los datos traen tarjeta". | Seguir el DA (es Cliente → verificar tarjeta). | abierta: pregunta al usuario |
| 2026-11-29 | CU-ACC-005 / reglas | El modelo estructural no fija los patrones de correo, teléfono, usuario y contraseña ni los mensajes; solo aparecen en DS-ACC-005 (código de la GUI). `DatosPerfil` del modelo no tiene `confirmacionCredencial`. | Tomar reglas y mensajes de DS-ACC-005 y agregar `confirmacionCredencial` al DTO. | abierta: pregunta al usuario |
| 2026-11-30 | CU-ACC-005 / Direccion.estaCompleta | El modelo dice "línea, ciudad, departamento y país"; la GUI (DS-ACC-005) solo exige dirección y ciudad. | Se implementó la regla de la GUI (decisión 3 aprobada) para no romper registros que hoy pasan. | abierta: confirmar con el equipo |
| 2026-11-30 | CU-ACC-005 / Direccion.validarCodigoPostal | El modelo pide "verificar la estructura del código postal si existe", pero no define esa estructura. | Hoy acepta cualquier valor. Definir el formato (p. ej. 6 dígitos de Colombia). | abierta |
| 2026-11-30 | CU-ACC-005 / Persona.verificarEstructura | El método plantilla del modelo devuelve solo Boolean; ACC-005 debe mostrar el detalle de cada campo inválido. | Se agregó la sobrecarga `verificarEstructura(InformeEstructura)` (la de Boolean se conserva) y el paso `validarNombreCompleto()`. El orden de los mensajes cambió: los del paso específico (p. ej. dirección) salen antes que los de usuario y contraseña. | resuelta (registrada) |
| 2026-11-30 | CU-ACC-005 / IRepositorioPersonas | Para conservar la regla de la GUI de no repetir "ID de empleado" ni "ID de distribuidor" (también son UQ en el modelo relacional) se agregaron `existeCodigoEmpleado` y `existeCodigoDistribuidor`. La identificación duplicada ahora se busca por tipo + número, como `existeIdentificacion(codigoTipo, identificacion)` del modelo (la GUI ignoraba el tipo). | Agregar las dos operaciones al modelo en la v16. | abierta |
| 2026-11-30 | Administrador | El `admin` sembrado es un Empleado sin área ni código EMP; el modelo exige `Empleado.area [1]` (duda 3 de las reglas). Ninguna pantalla del contrato lo edita hoy. | Decidir el área del Administrador antes de migrar EMP-003. | abierta |
| 2026-11-30 | CU-ACC-005 / tarjeta al modificar | Con la decisión 2 ("¿Es Cliente?"), al modificar un cliente sin cambiar la tarjeta no hay tarjeta nueva que verificar; el perfil conserva las suyas (que ya se verificaron al registrarlas). | Así quedó implementado. | resuelta (registrada) |
| 2026-11-30 | DA-ACC-005 vs. RF-17 | El DA solo verifica la tarjeta si "¿Es Cliente?", pero el Distribuidor también es Pagador (RF-17). Hoy el formulario de distribuidor no pide tarjeta (duda 5 de las reglas), así que no ocurre. | Decidir si DIST-002/003 deben pedir y verificar tarjeta. | abierta |
| 2026-11-30 | CU-ACC-002 / RF-31 | La GUI decide los módulos por rol con una lista fija (Modulo.permite); el modelo los obtiene del Composite Rol → Permiso → ModuloSistema. | Migrarlo con ACC-002 sembrando los permisos con la misma tabla rol → módulos. | abierta: pregunta al usuario |
| 2026-11-30 | CU-ACC-002 / PENDIENTE_VERIFICACION | El modelo (Usuario.estaHabilitado) solo deja entrar cuentas ACTIVA; la GUI también deja entrar las pendientes de verificar correo. | Seguir el modelo. | abierta: pregunta al usuario |
| 2026-11-30 | CU-ACC-002 / hash | Modelo y GUI usan SHA-256; RNF-07 exige hash con sal. | SHA-256(sal + credencial); sal vacía es compatible con la GUI. Alternativa: PBKDF2 (v16 del modelo). | abierta: pregunta al usuario |
| 2026-11-30 | DS-ACC-005 vs. código (ADR-006) | 11 diferencias D1–D11 entre el DS (sacado de la GUI heredada) y el código por capas; detalle en `docs/trazabilidad/CU-ACC-005.md`. | (b) actualizar el DS en la v16 para D1–D5, D7, D9–D11; (a) ajustar el código para D6 (tarjeta sin franquicia → TARJETA_NO_VALIDA); D8 (orden de mensajes) admite (a) o (b). | decidida 2026-11-30: (b) D1–D5, D7–D11 → DS en la v16 (`docs/modelo-v16/`); (a) D6 → código corregido |
| 2026-11-30 | DS-ACC-002 vs. código (ADR-006) | 9 diferencias E1–E9 entre el DS y el código de ACC-002 (en pausa); detalle en `docs/trazabilidad/CU-ACC-002.md`. | (b) actualizar el DS en la v16 para todas. | decidida 2026-11-30: (b) E1–E9 → DS en la v16 (`docs/modelo-v16/`) |
| 2026-11-30 | DS de los demás CU | Solo ACC-002/004/005/006 tienen DS; ADR-006 exige DS fiel al código para marcar un CU "hecho". | Dibujar los DS faltantes en la v16 a partir del código por capas, CU por CU. | abierta |
| 2026-12-01 | Modelo v15 → v16 | El modelo estructural y los DA de la v15 no reflejaban el programa: atributos y operaciones que el código no tiene (p. ej. `EntidadBase.fechaCreacion/fechaModificacion`, `Rol.permisos`, `SitioWeb.dominio`), clases nuevas del código (excepciones de dominio, `InformeEstructura`, `AsignacionPermiso.permiso`) y ramas de los DA sin dibujar (ACC-001 datos iniciales, ACC-003 confirmación y contraseña segura, ACC-006 intentos, CLI-004 solicitud pendiente, EMP-004 propio perfil, DOM-002 error de red). | Se generó `Nuevo_Modelado_and-CL_01_12_2026_v16.qea` como copia de la v15 (`scripts/generar_qea_v16.py`; la v15 queda intacta). Por indicación del usuario (2026-12-02) solo se agrega o ajusta lo desarrollado en el código (119 cambios); nada se borra: lo fuera del contrato o no desarrollado queda igual que en la v15. Detalle en `docs/modelo-v16/CAMBIOS-v16.md`. Los DS siguen sin redibujarse: sus especificaciones están en `docs/modelo-v16/`. | resuelta: v16 generada; revisar en EA |
| 2026-12-01 | dominio:TarjetaCredito / dominio:Empleado | El código usaba `tieneCupo` donde el modelo dice `verificarSaldo`, y la regla "el técnico atiende el nivel" estaba dentro de `EstadoPendiente`. | Se renombró a `verificarSaldo` y se agregó `Empleado.atiendeNivel(NivelSoporte)` (usado por TCK-005); ambos quedan en la v16. | resuelta |
| 2026-12-01 | Excepciones (auditoría) | `GenerarTicket` y `ValidarDatos` dejaban escapar una excepción si faltaba el nivel 1 o las categorías de distribuidor; la GUI no tenía manejador de último recurso; un rollback fallido ocultaba el error original. | `CatalogoIncompleto` se informa como error de datos (FE de BD), `ManejadorErroresInesperados` muestra y registra lo que se escape en Swing, `App.main` informa un fallo al arrancar y `AccesoJpa` conserva el error original con `addSuppressed`. | resuelta |
| 2026-12-01 | Ramas de interfaz de los DA | Algunas ramas de los DA son solo navegación de pantalla (Reintentar/Salir, Cancelar, Salir en consultas, menú por rol de TCK-001) y no tienen lógica en el modelo. | `ConformidadDiagramasActividadesTest` exige que cada rama tenga prueba o un manejador de interfaz existente (`app/src/test/resources/trazabilidad/ramas-da.tsv`); estas ramas apuntan a su manejador. Pruebas de interfaz automatizadas (p. ej. AssertJ Swing) requerirían una dependencia nueva. | abierta: decidir si se automatizan |

<!-- AUTO:INICIO (generado por ea_export.py; no editar entre estas marcas) -->
| 2026-12-02 | DS-ACC-001 / ADR-006 | El profesor fijó DS solo para ACC-002, ACC-004, ACC-005 y ACC-006. Para que los widgets Swing se ejemplifiquen una sola vez y los demás DS los reutilicen hace falta un diagrama base «Iniciar aplicación». | Decisión del usuario: «Iniciar aplicación» es DS-ACC-001 Cargar Interfaz (con 5 diagramas de detalle ACC-001.1…5 enlazados con `ref`). | resuelta (usuario) → v16 |
| 2026-12-02 | Diagrama de clases / vista y controlador | El .qea no tenía las clases de la vista (`VentanaPrincipal`, paneles, `Boton`, `CampoTexto`…), del controlador, de los interactores ni de Swing, así que las líneas de vida no podían enlazarse a una clase. | Decisión del usuario 1a: se agregan desde el código (paquetes «Vista y Controlador», «Casos de Uso (interactores)» y «Bibliotecas Java (Swing)» con «library»). Los widgets se tipan con la clase del código, que generaliza a la de Swing (`Boton` → `JButton`). | resuelta (usuario) → v16 |
| 2026-12-02 | ServicioAutenticacion | `ServicioAutenticacion «service»` está en la Capa de Servicios del .qea; en el código es una clase simulada (`controlador.simulado.servicio`) que la GUI ya no usa (ACC-002 va por `IniciarSesionControlador` → `IniciarSesion`). | Decisión del usuario: se conserva en el modelo (no se borra nada) y no se usa en los DS. | resuelta (usuario) |
| 2026-12-02 | Sesion | Hay dos `Sesion`: la del .qea (Capa de Servicios, `estaVigente`) corresponde a `modelo.dominio.entities.Sesion`; la GUI usa otra, estática, `controlador.simulado.servicio.Sesion` (`activa()`, `rol()`, `persona()`). | Decisión del usuario: la de la GUI se agrega como clase aparte en «Vista y Controlador / Controlador». | resuelta (usuario) → v16 |
| 2026-12-02 | DA-ACC-001 / App.main / VentanaPrincipal.cargarInterfaz | El código atrapa `RuntimeException` en `App.main` («Error al iniciar») y en `VentanaPrincipal.cargarInterfaz` («Error al cargar la interfaz»); el DA-ACC-001 no tiene esas ramas. | Decisión del usuario: se dibujan en DS-ACC-001 (es el código). Falta decidir si el DA las incluye. | abierta: decide el equipo (DA) |
| 2026-12-02 | ParametroSistema.valor() | El código llama `ParametroSistema.valor()` y el .qea no tiene esa operación. Al revisar: el .qea sí tiene el atributo `valor`, y la v16 no lista lectores triviales de atributos (regla de `generar_qea_v16.py`, que comprueba `ModeloEstructuralTest`). | No se agrega la operación: el mensaje `valor()` del DS es el lector del atributo `valor`. | resuelta (regla de la v16) |

## Detectadas automáticamente

131 hallazgos. Se regeneran en cada exportación.

| Artefacto | Descripción | Propuesta |
|---|---|---|
| CU-ACC-001 | Sin descripción (Note vacío). | Completar la descripción en EA. |
| CU-ACC-001 | Sin escenarios: no hay FP/FA/FE en t_objectscenarios. | Definir los flujos en EA (pestaña Scenarios) o acordar que el DA es la fuente de los flujos. |
| CU-ACC-001 | Sin precondiciones ni postcondiciones. | Agregarlas como restricciones en EA. |
| CU-ACC-002 | Las condiciones están en notas vinculadas, no como pre/postcondiciones. | Pasarlas a restricciones Pre/Post en EA para que sean trazables. |
| CU-ACC-002 | Sin descripción (Note vacío). | Completar la descripción en EA. |
| CU-ACC-002 | Sin escenarios: no hay FP/FA/FE en t_objectscenarios. | Definir los flujos en EA (pestaña Scenarios) o acordar que el DA es la fuente de los flujos. |
| CU-ACC-002 | Sin precondiciones ni postcondiciones. | Agregarlas como restricciones en EA. |
| CU-ACC-003 | Sin descripción (Note vacío). | Completar la descripción en EA. |
| CU-ACC-003 | Sin escenarios: no hay FP/FA/FE en t_objectscenarios. | Definir los flujos en EA (pestaña Scenarios) o acordar que el DA es la fuente de los flujos. |
| CU-ACC-003 | Sin precondiciones ni postcondiciones. | Agregarlas como restricciones en EA. |
| CU-ACC-004 | Las condiciones están en notas vinculadas, no como pre/postcondiciones. | Pasarlas a restricciones Pre/Post en EA para que sean trazables. |
| CU-ACC-004 | Sin descripción (Note vacío). | Completar la descripción en EA. |
| CU-ACC-004 | Sin escenarios: no hay FP/FA/FE en t_objectscenarios. | Definir los flujos en EA (pestaña Scenarios) o acordar que el DA es la fuente de los flujos. |
| CU-ACC-004 | Sin precondiciones ni postcondiciones. | Agregarlas como restricciones en EA. |
| CU-ACC-005 | Sin descripción (Note vacío). | Completar la descripción en EA. |
| CU-ACC-005 | Sin escenarios: no hay FP/FA/FE en t_objectscenarios. | Definir los flujos en EA (pestaña Scenarios) o acordar que el DA es la fuente de los flujos. |
| CU-ACC-005 | Sin precondiciones ni postcondiciones. | Agregarlas como restricciones en EA. |
| CU-ACC-006 | Sin descripción (Note vacío). | Completar la descripción en EA. |
| CU-ACC-006 | Sin escenarios: no hay FP/FA/FE en t_objectscenarios. | Definir los flujos en EA (pestaña Scenarios) o acordar que el DA es la fuente de los flujos. |
| CU-ACC-006 | Sin precondiciones ni postcondiciones. | Agregarlas como restricciones en EA. |
| CU-CLI-001 | Sin descripción (Note vacío). | Completar la descripción en EA. |
| CU-CLI-001 | Sin escenarios: no hay FP/FA/FE en t_objectscenarios. | Definir los flujos en EA (pestaña Scenarios) o acordar que el DA es la fuente de los flujos. |
| CU-CLI-001 | Sin precondiciones ni postcondiciones. | Agregarlas como restricciones en EA. |
| CU-CLI-002 | Las condiciones están en notas vinculadas, no como pre/postcondiciones. | Pasarlas a restricciones Pre/Post en EA para que sean trazables. |
| CU-CLI-002 | Sin descripción (Note vacío). | Completar la descripción en EA. |
| CU-CLI-002 | Sin escenarios: no hay FP/FA/FE en t_objectscenarios. | Definir los flujos en EA (pestaña Scenarios) o acordar que el DA es la fuente de los flujos. |
| CU-CLI-002 | Sin precondiciones ni postcondiciones. | Agregarlas como restricciones en EA. |
| CU-CLI-003 | Las condiciones están en notas vinculadas, no como pre/postcondiciones. | Pasarlas a restricciones Pre/Post en EA para que sean trazables. |
| CU-CLI-003 | Sin descripción (Note vacío). | Completar la descripción en EA. |
| CU-CLI-003 | Sin escenarios: no hay FP/FA/FE en t_objectscenarios. | Definir los flujos en EA (pestaña Scenarios) o acordar que el DA es la fuente de los flujos. |
| CU-CLI-003 | Sin precondiciones ni postcondiciones. | Agregarlas como restricciones en EA. |
| CU-CLI-004 | Las condiciones están en notas vinculadas, no como pre/postcondiciones. | Pasarlas a restricciones Pre/Post en EA para que sean trazables. |
| CU-CLI-004 | Sin descripción (Note vacío). | Completar la descripción en EA. |
| CU-CLI-004 | Sin escenarios: no hay FP/FA/FE en t_objectscenarios. | Definir los flujos en EA (pestaña Scenarios) o acordar que el DA es la fuente de los flujos. |
| CU-CLI-004 | Sin precondiciones ni postcondiciones. | Agregarlas como restricciones en EA. |
| CU-CONS-001 | Sin descripción (Note vacío). | Completar la descripción en EA. |
| CU-CONS-001 | Sin escenarios: no hay FP/FA/FE en t_objectscenarios. | Definir los flujos en EA (pestaña Scenarios) o acordar que el DA es la fuente de los flujos. |
| CU-CONS-001 | Sin precondiciones ni postcondiciones. | Agregarlas como restricciones en EA. |
| CU-CONS-002 | Las condiciones están en notas vinculadas, no como pre/postcondiciones. | Pasarlas a restricciones Pre/Post en EA para que sean trazables. |
| CU-CONS-002 | Sin descripción (Note vacío). | Completar la descripción en EA. |
| CU-CONS-002 | Sin escenarios: no hay FP/FA/FE en t_objectscenarios. | Definir los flujos en EA (pestaña Scenarios) o acordar que el DA es la fuente de los flujos. |
| CU-CONS-002 | Sin precondiciones ni postcondiciones. | Agregarlas como restricciones en EA. |
| CU-CONS-003 | Las condiciones están en notas vinculadas, no como pre/postcondiciones. | Pasarlas a restricciones Pre/Post en EA para que sean trazables. |
| CU-CONS-003 | Sin descripción (Note vacío). | Completar la descripción en EA. |
| CU-CONS-003 | Sin escenarios: no hay FP/FA/FE en t_objectscenarios. | Definir los flujos en EA (pestaña Scenarios) o acordar que el DA es la fuente de los flujos. |
| CU-CONS-003 | Sin precondiciones ni postcondiciones. | Agregarlas como restricciones en EA. |
| CU-CONS-004 | Las condiciones están en notas vinculadas, no como pre/postcondiciones. | Pasarlas a restricciones Pre/Post en EA para que sean trazables. |
| CU-CONS-004 | Sin descripción (Note vacío). | Completar la descripción en EA. |
| CU-CONS-004 | Sin escenarios: no hay FP/FA/FE en t_objectscenarios. | Definir los flujos en EA (pestaña Scenarios) o acordar que el DA es la fuente de los flujos. |
| CU-CONS-004 | Sin precondiciones ni postcondiciones. | Agregarlas como restricciones en EA. |
| CU-DIST-001 | Sin descripción (Note vacío). | Completar la descripción en EA. |
| CU-DIST-001 | Sin escenarios: no hay FP/FA/FE en t_objectscenarios. | Definir los flujos en EA (pestaña Scenarios) o acordar que el DA es la fuente de los flujos. |
| CU-DIST-001 | Sin precondiciones ni postcondiciones. | Agregarlas como restricciones en EA. |
| CU-DIST-002 | Sin descripción (Note vacío). | Completar la descripción en EA. |
| CU-DIST-002 | Sin escenarios: no hay FP/FA/FE en t_objectscenarios. | Definir los flujos en EA (pestaña Scenarios) o acordar que el DA es la fuente de los flujos. |
| CU-DIST-002 | Sin precondiciones ni postcondiciones. | Agregarlas como restricciones en EA. |
| CU-DIST-003 | Sin descripción (Note vacío). | Completar la descripción en EA. |
| CU-DIST-003 | Sin escenarios: no hay FP/FA/FE en t_objectscenarios. | Definir los flujos en EA (pestaña Scenarios) o acordar que el DA es la fuente de los flujos. |
| CU-DIST-003 | Sin precondiciones ni postcondiciones. | Agregarlas como restricciones en EA. |
| CU-DIST-004 | Sin descripción (Note vacío). | Completar la descripción en EA. |
| CU-DIST-004 | Sin escenarios: no hay FP/FA/FE en t_objectscenarios. | Definir los flujos en EA (pestaña Scenarios) o acordar que el DA es la fuente de los flujos. |
| CU-DIST-004 | Sin precondiciones ni postcondiciones. | Agregarlas como restricciones en EA. |
| CU-DIST-005 | Sin descripción (Note vacío). | Completar la descripción en EA. |
| CU-DIST-005 | Sin escenarios: no hay FP/FA/FE en t_objectscenarios. | Definir los flujos en EA (pestaña Scenarios) o acordar que el DA es la fuente de los flujos. |
| CU-DIST-005 | Sin precondiciones ni postcondiciones. | Agregarlas como restricciones en EA. |
| CU-DIST-006 | Sin descripción (Note vacío). | Completar la descripción en EA. |
| CU-DIST-006 | Sin escenarios: no hay FP/FA/FE en t_objectscenarios. | Definir los flujos en EA (pestaña Scenarios) o acordar que el DA es la fuente de los flujos. |
| CU-DIST-006 | Sin precondiciones ni postcondiciones. | Agregarlas como restricciones en EA. |
| CU-DIST-007 | Sin descripción (Note vacío). | Completar la descripción en EA. |
| CU-DIST-007 | Sin escenarios: no hay FP/FA/FE en t_objectscenarios. | Definir los flujos en EA (pestaña Scenarios) o acordar que el DA es la fuente de los flujos. |
| CU-DIST-007 | Sin precondiciones ni postcondiciones. | Agregarlas como restricciones en EA. |
| CU-DOM-001 | Sin descripción (Note vacío). | Completar la descripción en EA. |
| CU-DOM-001 | Sin escenarios: no hay FP/FA/FE en t_objectscenarios. | Definir los flujos en EA (pestaña Scenarios) o acordar que el DA es la fuente de los flujos. |
| CU-DOM-001 | Sin precondiciones ni postcondiciones. | Agregarlas como restricciones en EA. |
| CU-DOM-002 | Sin descripción (Note vacío). | Completar la descripción en EA. |
| CU-DOM-002 | Sin escenarios: no hay FP/FA/FE en t_objectscenarios. | Definir los flujos en EA (pestaña Scenarios) o acordar que el DA es la fuente de los flujos. |
| CU-DOM-002 | Sin precondiciones ni postcondiciones. | Agregarlas como restricciones en EA. |
| CU-DOM-003 | Sin descripción (Note vacío). | Completar la descripción en EA. |
| CU-DOM-003 | Sin escenarios: no hay FP/FA/FE en t_objectscenarios. | Definir los flujos en EA (pestaña Scenarios) o acordar que el DA es la fuente de los flujos. |
| CU-DOM-003 | Sin precondiciones ni postcondiciones. | Agregarlas como restricciones en EA. |
| CU-EMP-001 | Sin descripción (Note vacío). | Completar la descripción en EA. |
| CU-EMP-001 | Sin escenarios: no hay FP/FA/FE en t_objectscenarios. | Definir los flujos en EA (pestaña Scenarios) o acordar que el DA es la fuente de los flujos. |
| CU-EMP-001 | Sin precondiciones ni postcondiciones. | Agregarlas como restricciones en EA. |
| CU-EMP-002 | Sin descripción (Note vacío). | Completar la descripción en EA. |
| CU-EMP-002 | Sin escenarios: no hay FP/FA/FE en t_objectscenarios. | Definir los flujos en EA (pestaña Scenarios) o acordar que el DA es la fuente de los flujos. |
| CU-EMP-002 | Sin precondiciones ni postcondiciones. | Agregarlas como restricciones en EA. |
| CU-EMP-003 | Sin descripción (Note vacío). | Completar la descripción en EA. |
| CU-EMP-003 | Sin escenarios: no hay FP/FA/FE en t_objectscenarios. | Definir los flujos en EA (pestaña Scenarios) o acordar que el DA es la fuente de los flujos. |
| CU-EMP-003 | Sin precondiciones ni postcondiciones. | Agregarlas como restricciones en EA. |
| CU-EMP-004 | Sin descripción (Note vacío). | Completar la descripción en EA. |
| CU-EMP-004 | Sin escenarios: no hay FP/FA/FE en t_objectscenarios. | Definir los flujos en EA (pestaña Scenarios) o acordar que el DA es la fuente de los flujos. |
| CU-EMP-004 | Sin precondiciones ni postcondiciones. | Agregarlas como restricciones en EA. |
| CU-MIG-001 | No tiene diagrama de actividades con el mismo código. | Crear el DA o confirmar que no aplica. |
| CU-MIG-001 | Sin descripción (Note vacío). | Completar la descripción en EA. |
| CU-MIG-001 | Sin escenarios: no hay FP/FA/FE en t_objectscenarios. | Definir los flujos en EA (pestaña Scenarios) o acordar que el DA es la fuente de los flujos. |
| CU-MIG-001 | Sin precondiciones ni postcondiciones. | Agregarlas como restricciones en EA. |
| CU-MIG-002 | No tiene diagrama de actividades con el mismo código. | Crear el DA o confirmar que no aplica. |
| CU-MIG-002 | Sin descripción (Note vacío). | Completar la descripción en EA. |
| CU-MIG-002 | Sin escenarios: no hay FP/FA/FE en t_objectscenarios. | Definir los flujos en EA (pestaña Scenarios) o acordar que el DA es la fuente de los flujos. |
| CU-MIG-002 | Sin precondiciones ni postcondiciones. | Agregarlas como restricciones en EA. |
| CU-MIG-003 | No tiene diagrama de actividades con el mismo código. | Crear el DA o confirmar que no aplica. |
| CU-MIG-003 | Sin descripción (Note vacío). | Completar la descripción en EA. |
| CU-MIG-003 | Sin escenarios: no hay FP/FA/FE en t_objectscenarios. | Definir los flujos en EA (pestaña Scenarios) o acordar que el DA es la fuente de los flujos. |
| CU-MIG-003 | Sin precondiciones ni postcondiciones. | Agregarlas como restricciones en EA. |
| CU-PAG-001 | Las condiciones están en notas vinculadas, no como pre/postcondiciones. | Pasarlas a restricciones Pre/Post en EA para que sean trazables. |
| CU-PAG-001 | Sin descripción (Note vacío). | Completar la descripción en EA. |
| CU-PAG-001 | Sin escenarios: no hay FP/FA/FE en t_objectscenarios. | Definir los flujos en EA (pestaña Scenarios) o acordar que el DA es la fuente de los flujos. |
| CU-PAG-001 | Sin precondiciones ni postcondiciones. | Agregarlas como restricciones en EA. |
| CU-PAG-002 | Sin descripción (Note vacío). | Completar la descripción en EA. |
| CU-PAG-002 | Sin escenarios: no hay FP/FA/FE en t_objectscenarios. | Definir los flujos en EA (pestaña Scenarios) o acordar que el DA es la fuente de los flujos. |
| CU-PAG-002 | Sin precondiciones ni postcondiciones. | Agregarlas como restricciones en EA. |
| CU-TCK-001 | Sin descripción (Note vacío). | Completar la descripción en EA. |
| CU-TCK-001 | Sin escenarios: no hay FP/FA/FE en t_objectscenarios. | Definir los flujos en EA (pestaña Scenarios) o acordar que el DA es la fuente de los flujos. |
| CU-TCK-001 | Sin precondiciones ni postcondiciones. | Agregarlas como restricciones en EA. |
| CU-TCK-002 | Las condiciones están en notas vinculadas, no como pre/postcondiciones. | Pasarlas a restricciones Pre/Post en EA para que sean trazables. |
| CU-TCK-002 | Sin descripción (Note vacío). | Completar la descripción en EA. |
| CU-TCK-002 | Sin escenarios: no hay FP/FA/FE en t_objectscenarios. | Definir los flujos en EA (pestaña Scenarios) o acordar que el DA es la fuente de los flujos. |
| CU-TCK-002 | Sin precondiciones ni postcondiciones. | Agregarlas como restricciones en EA. |
| CU-TCK-003 | Las condiciones están en notas vinculadas, no como pre/postcondiciones. | Pasarlas a restricciones Pre/Post en EA para que sean trazables. |
| CU-TCK-003 | Sin descripción (Note vacío). | Completar la descripción en EA. |
| CU-TCK-003 | Sin escenarios: no hay FP/FA/FE en t_objectscenarios. | Definir los flujos en EA (pestaña Scenarios) o acordar que el DA es la fuente de los flujos. |
| CU-TCK-003 | Sin precondiciones ni postcondiciones. | Agregarlas como restricciones en EA. |
| CU-TCK-004 | Sin descripción (Note vacío). | Completar la descripción en EA. |
| CU-TCK-004 | Sin escenarios: no hay FP/FA/FE en t_objectscenarios. | Definir los flujos en EA (pestaña Scenarios) o acordar que el DA es la fuente de los flujos. |
| CU-TCK-004 | Sin precondiciones ni postcondiciones. | Agregarlas como restricciones en EA. |
| CU-TCK-005 | Sin descripción (Note vacío). | Completar la descripción en EA. |
| CU-TCK-005 | Sin escenarios: no hay FP/FA/FE en t_objectscenarios. | Definir los flujos en EA (pestaña Scenarios) o acordar que el DA es la fuente de los flujos. |
| CU-TCK-005 | Sin precondiciones ni postcondiciones. | Agregarlas como restricciones en EA. |
| RF-30 | Falta en la numeración de requisitos funcionales. | Confirmar si se eliminó o falta crearlo. |
| RNF | El modelo no tiene requisitos no funcionales. | Definir los RNF (rendimiento, seguridad, etc.) si el curso los exige. |
| dominio:EstadoResuelto | Clase sin atributos ni operaciones. | Completar la clase en EA o confirmar que es intencional. |

<!-- AUTO:FIN -->

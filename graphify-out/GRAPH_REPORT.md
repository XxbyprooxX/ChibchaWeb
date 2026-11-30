# Graph Report - ChibchaWeb  (2026-11-29)

## Corpus Check
- 263 files · ~118,040 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 9 file(s) not represented in the graph (top: (none) 2, .properties 2, .jsonl 1)

## Summary
- 2154 nodes · 6940 edges · 129 communities (71 shown, 58 thin omitted)
- Extraction: 86% EXTRACTED · 14% INFERRED · 0% AMBIGUOUS · INFERRED: 980 edges (avg confidence: 0.86)
- Token cost: 667,925 input · 0 output

## Graph Freshness
- Built from commit: `76c77b9d`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- Indice del modelo
- Exportador EA (ea_export.py)
- Clientes y Consultas
- EntidadBase
- DS-ACC-004 Crear Perfil
- Distribuidores (CU y DA)
- Flujo de Soporte Tecnico
- Modelo de Tickets
- Gestion de Dominios
- ADR-001 Stack
- Crear Perfil y Validacion
- Pagos con Tarjeta
- Actor Personal RR.HH.
- Arquitectura Limpia
- Reglas de CLAUDE.md
- Discrepancias del modelo
- Carga de Interfaz y Acceso
- Autenticacion en Dos Pasos
- CU-ACC-005 Validar Datos
- Plan de migración de la GUI Swing (ADR-003)
- Tema
- ADR-002 Identificadores
- list
- LoteMigracion
- Servidores MCP
- Trazabilidad y Git
- Migracion de Datos
- GrupoPermisos
- Mapeo UML a Codigo
- Navegador
- javax.swing.JPanel
- SolicitudDominio
- .main
- Modulo
- Insignia
- Rol
- Boton
- .getContenido
- javax.swing.JComponent
- Vista
- Cliente
- .lasVerificacionesFuncionalesDeLaGuiPasan
- 2. Bitácora detallada de cambios (iteración por iteración)
- Empleado
- .seleccionar
- PanelAcceso
- CodigoResultadoValidacion
- FormularioBuilder
- Persona
- .fuente
- Cargo
- Distribuidor
- Criterio
- TarjetaCredito
- CU-EMP-002 Crear Perfil Empleado
- OyenteDocumento
- .cargar
- Matriz de trazabilidad
- Override
- ChequeComision
- SitioWeb
- AlmacenDatos
- Ticket
- PestanasUI
- PeriodoPago
- Pagador
- ServicioPerfiles
- Venta
- NivelSoporte
- Componentes.java
- MigrarDatosPanel.java
- java.awt.Component
- CategoriaDistribuidor
- ConsultaPersonasPanel
- DS-ACC-002 Iniciar Sesion
- DS-ACC-006 Realizar Autenticacion en Dos Pasos
- Modo
- .setDatos
- EstadoTicket
- Variante
- ServicioVerificacionCorreo
- CU-MIG-001 Gestionar Migracion de Datos
- Tono
- EstadoCuenta
- Seguridad
- .mostrarSeleccion
- BordeCampo
- 3.2 Capa de servicios simulada
- .conColores
- .enviar
- ConsultarDistribuidorPanel
- .SelectorPersonas
- .convertir
- ADR-004 Los flujos de cada caso de uso salen de su diagrama de actividades
- Tipo
- ChibchaWeb (sistema de hosting y dominios)
- PanelMarca

## God Nodes (most connected - your core abstractions)
1. `Navegador` - 95 edges
2. `Boton` - 74 edges
3. `PanelTarjeta` - 66 edges
4. `Componentes` - 64 edges
5. `ModeloTabla` - 63 edges
6. `Vista` - 63 edges
7. `Tema` - 63 edges
8. `AlmacenDatos` - 56 edges
9. `Distribuidor` - 53 edges
10. `Cliente` - 51 edges

## Surprising Connections (you probably didn't know these)
- `Cobertura de casos de uso → pantallas` --references--> `ValidadorDatos`  [INFERRED]
  docs/gui/README-chibchaweb-gui.md → app/src/main/java/edu/udistrital/ChibchaWeb/presentation/simulado/servicio/ValidadorDatos.java
- `1.4.2 Rol de cada archivo: `ui.componentes`` --references--> `BarraDesplazamientoUI`  [INFERRED]
  docs/gui/REGISTRO_CAMBIOS_Y_CONSIDERACIONES.md → app/src/main/java/edu/udistrital/ChibchaWeb/presentation/componentes/BarraDesplazamientoUI.java
- `Iteración 4: primera verificación visual (arnés de capturas, 72 imágenes)` --references--> `BarraDesplazamientoUI`  [INFERRED]
  docs/gui/REGISTRO_CAMBIOS_Y_CONSIDERACIONES.md → app/src/main/java/edu/udistrital/ChibchaWeb/presentation/componentes/BarraDesplazamientoUI.java
- `1.4.2 Rol de cada archivo: `ui.componentes`` --references--> `ComparadorCeldas`  [INFERRED]
  docs/gui/REGISTRO_CAMBIOS_Y_CONSIDERACIONES.md → app/src/main/java/edu/udistrital/ChibchaWeb/presentation/componentes/ComparadorCeldas.java
- `4. Enfoques descartados y errores resueltos` --references--> `ComparadorCeldas`  [INFERRED]
  docs/gui/REGISTRO_CAMBIOS_Y_CONSIDERACIONES.md → app/src/main/java/edu/udistrital/ChibchaWeb/presentation/componentes/ComparadorCeldas.java

## Import Cycles
- None detected.

## Hyperedges (group relationships)
- **CU que extienden CU-ACC-001 Cargar Interfaz** — docs_modelo_casos_de_uso_cu_acc_001_cargar_interfaz_cu_acc_001, docs_modelo_casos_de_uso_cu_acc_002_iniciar_sesion_cu_acc_002, docs_modelo_casos_de_uso_cu_acc_003_recuperar_contrasena_cu_acc_003, docs_modelo_casos_de_uso_cu_acc_004_crear_perfil_cu_acc_004 [EXTRACTED 1.00]
- **Flujo Crear Perfil: validar datos + verificar correo + persistir** — docs_modelo_secuencia_ds_acc_004_crear_perfil_crearperfilpanel, docs_modelo_secuencia_ds_acc_004_crear_perfil_servicioperfiles, docs_modelo_secuencia_ds_acc_004_crear_perfil_validadordatos, docs_modelo_secuencia_ds_acc_004_crear_perfil_verificacioncorreodialog, docs_modelo_secuencia_ds_acc_006_realizar_autenticacion_en_dos_pasos_servicioverificacioncorreo, docs_modelo_secuencia_ds_acc_002_iniciar_sesion_almacendatos [EXTRACTED 1.00]
- **Flujo de autenticacion Iniciar Sesion** — docs_modelo_secuencia_ds_acc_002_iniciar_sesion_iniciarsesionpanel, docs_modelo_secuencia_ds_acc_002_iniciar_sesion_servicioautenticacion, docs_modelo_secuencia_ds_acc_002_iniciar_sesion_almacendatos, docs_modelo_secuencia_ds_acc_002_iniciar_sesion_seguridad, docs_modelo_secuencia_ds_acc_002_iniciar_sesion_sesion [EXTRACTED 1.00]
- **Flujo de cobro con tarjeta (buscar tarjeta, enviar a franquicia, decision de aprobacion)** — docs_modelo_actividades_da_pag_002_cargar_pago_a_tarjeta_de_credito_buscar_tarjeta_segun_id, docs_modelo_actividades_da_pag_002_cargar_pago_a_tarjeta_de_credito_enviar_cargo_franquicia, docs_modelo_actividades_da_pag_002_cargar_pago_a_tarjeta_de_credito_decision_pago_aprobado [EXTRACTED 1.00]
- **Consultas que extienden CU-CONS-001 (busqueda con filtros, vista basica y detallada)** — docs_modelo_casos_de_uso_cu_cons_001_gestionar_consultas_cu_cons_001, docs_modelo_casos_de_uso_cu_cons_002_consultar_cliente_cu_cons_002, docs_modelo_casos_de_uso_cu_cons_003_consultar_distribuidor_cu_cons_003, docs_modelo_casos_de_uso_cu_cons_004_consultar_empleado_cu_cons_004 [EXTRACTED 1.00]
- **CU que extienden Gestionar Distribuidores y Comisiones** — docs_modelo_casos_de_uso_cu_dist_001_gestionar_distribuidores_y_comisiones_cu_dist_001, docs_modelo_casos_de_uso_cu_dist_002_crear_perfil_distribuidor_cu_dist_002, docs_modelo_casos_de_uso_cu_dist_003_modificar_perfil_distribuidor_cu_dist_003, docs_modelo_casos_de_uso_cu_dist_004_eliminar_perfil_distribuidor_cu_dist_004, docs_modelo_casos_de_uso_cu_dist_005_generar_cheque_a_distribuidor_cu_dist_005 [EXTRACTED 1.00]
- **CU fuera de alcance por la clausula segunda del contrato** — docs_modelo_indice_cu_dist_005, docs_modelo_indice_cu_dist_006, docs_modelo_indice_cu_dist_007, docs_modelo_indice_cu_dom_003, docs_modelo_indice_cu_mig_001, docs_modelo_indice_cu_mig_002, docs_modelo_indice_cu_mig_003 [EXTRACTED 1.00]
- **Cadena extend de Soporte Tecnico (TCK-002/003 extienden TCK-001; TCK-004/005 extienden TCK-003)** — docs_modelo_casos_de_uso_cu_tck_001_gestionar_soporte_tecnico_cu_tck_001, docs_modelo_casos_de_uso_cu_tck_002_generar_ticket_cu_tck_002, docs_modelo_casos_de_uso_cu_tck_003_consultar_tickets_cu_tck_003, docs_modelo_casos_de_uso_cu_tck_004_escalar_ticket_cu_tck_004, docs_modelo_casos_de_uso_cu_tck_005_resolver_ticket_cu_tck_005 [EXTRACTED 1.00]
- **Flujo de pago de comision: clasificar, calcular comision, generar cheque** — docs_modelo_actividades_da_dist_005_generar_cheque_a_distribuidor_da_dist_005, docs_modelo_actividades_da_dist_007_clasificar_distribuidor_da_dist_007, docs_modelo_actividades_da_dist_006_calcular_comision_de_distribuidor_da_dist_006, docs_modelo_actividades_da_dist_007_clasificar_distribuidor_categoria_distribuidor, docs_modelo_actividades_da_dist_005_generar_cheque_a_distribuidor_comisiondistribuidor [EXTRACTED 1.00]
- **Operaciones de gestion de perfil cliente que extienden CU-CLI-001** — docs_modelo_casos_de_uso_cu_cli_001_gestionar_perfil_cliente_cu_cli_001, docs_modelo_casos_de_uso_cu_cli_002_modificar_perfil_cliente_cu_cli_002, docs_modelo_casos_de_uso_cu_cli_003_eliminar_perfil_cliente_cu_cli_003, docs_modelo_casos_de_uso_cu_cli_004_ordenar_eliminacion_perfil_cliente_cu_cli_004 [EXTRACTED 1.00]
- **Modulo Empleados: CU-EMP-001 y sus extensiones** — docs_modelo_casos_de_uso_cu_emp_001_gestionar_empleado_cu_emp_001, docs_modelo_casos_de_uso_cu_emp_002_crear_perfil_empleado_cu_emp_002, docs_modelo_casos_de_uso_cu_emp_003_modificar_perfil_empleado_cu_emp_003, docs_modelo_casos_de_uso_cu_emp_004_eliminar_perfil_empleado_cu_emp_004 [EXTRACTED 1.00]
- **Patron Composite de permisos** — docs_modelo_dominio_permiso, docs_modelo_dominio_permisosimple, docs_modelo_dominio_grupopermisos, docs_modelo_dominio_rol [EXTRACTED 1.00]
- **Patron: evento 'Error al conectar a la base de datos' en region interrumpible** — docs_modelo_actividades_da_dom_002_solicitar_registro_de_dominio_da_dom_002, docs_modelo_actividades_da_dom_003_transferir_dominio_existente_da_dom_003, docs_modelo_actividades_da_emp_002_crear_perfil_empleado_da_emp_002, docs_modelo_actividades_da_emp_003_modificar_perfil_empleado_da_emp_003, docs_modelo_actividades_da_emp_004_eliminar_perfil_empleado_da_emp_004 [EXTRACTED 1.00]
- **Patron State del Ticket** — docs_modelo_dominio_ticket, docs_modelo_dominio_estadoticket, docs_modelo_dominio_estadopendiente, docs_modelo_dominio_estadoenatencion, docs_modelo_dominio_estadonoresuelto, docs_modelo_dominio_estadoresuelto [EXTRACTED 1.00]
- **Ciclo de vida del Ticket sobre el almacen Ticket (generar, consultar, escalar, resolver)** — docs_modelo_actividades_da_tck_002_generar_ticket_da_tck_002, docs_modelo_actividades_da_tck_003_consultar_tickets_da_tck_003, docs_modelo_actividades_da_tck_004_escalar_ticket_da_tck_004, docs_modelo_actividades_da_tck_005_resolver_ticket_da_tck_005, docs_modelo_actividades_da_tck_002_generar_ticket_datastore_ticket [EXTRACTED 1.00]
- **Flujo de eliminacion de cliente: solicitud del cliente, notificacion y eliminacion por administrador** — docs_modelo_actividades_da_cli_004_ordenar_eliminacion_perfil_cliente_registrar_solicitud_de_eliminacion, docs_modelo_actividades_da_cli_004_ordenar_eliminacion_perfil_cliente_enviar_notificacion_administrador, docs_modelo_actividades_da_cli_004_ordenar_eliminacion_perfil_cliente_datastore_solicitud_de_eliminacion, docs_modelo_actividades_da_cli_003_eliminar_perfil_cliente_datastore_solicitud_de_eliminacion, docs_modelo_actividades_da_cli_003_eliminar_perfil_cliente_eliminar_registro_cliente [INFERRED 0.85]
- **Patron: validar datos con Reintentar/Salir** — docs_modelo_actividades_da_dom_002_solicitar_registro_de_dominio_decision_datos_validos, docs_modelo_actividades_da_emp_002_crear_perfil_empleado_decision_resultado, docs_modelo_actividades_da_emp_003_modificar_perfil_empleado_decision_resultado [INFERRED 0.85]

## Communities (129 total, 58 thin omitted)

### Community 0 - "Indice del modelo"
Cohesion: 0.12
Nodes (34): PAG-001/RF-16: actores Distribuidor y Empleado, Actor Administrador, Actor Distribuidor, Actor Empleado, Actor Usuario, CU-ACC-001 Cargar Interfaz, CU-CLI-002 Modificar Perfil Cliente, CU-CONS-001 Gestionar Consultas (+26 more)

### Community 1 - "Exportador EA (ea_export.py)"
Cohesion: 0.09
Nodes (13): celda(), decodificar(), escribir(), Exportador, fragmentos_de(), limpiar(), main(), mermaid_texto() (+5 more)

### Community 2 - "Clientes y Consultas"
Cohesion: 0.05
Nodes (57): DA-CLI-001 Gestionar Perfil Cliente, Accion ACC-005 Validar Datos, DA-CLI-002 Modificar Perfil Cliente, Datastore Cliente, Decision ¿Datos Validos? (DA-CLI-002), Guardar Datos del Cliente en la Base de Datos, DA-CLI-003 Eliminar Perfil Cliente, Datastore Cliente (+49 more)

### Community 3 - "EntidadBase"
Cohesion: 0.21
Nodes (20): CatalogoBase, Cliente, Dominio, EntidadBase, EstadoSolicitudDominio, EstadoSolicitudEliminacion, Modelo de dominio (exportado de EA), OpcionDominio (+12 more)

### Community 4 - "DS-ACC-004 Crear Perfil"
Cohesion: 0.24
Nodes (20): AlmacenDatos, EstadoCuenta (ACTIVA/BLOQUEADA/INACTIVA), ExcepcionBaseDatos, Rol, Usuario, Cliente, CodigoResultadoValidacion, DatosPerfil (+12 more)

### Community 5 - "Distribuidores (CU y DA)"
Cohesion: 0.11
Nodes (32): DA-DIST-001 Gestionar Distribuidores y Comisiones, DA-DIST-002 Crear Perfil Distribuidor, Almacen Distribuidor, Almacen Usuario (credenciales), Decision DA-DIST-002 Resultado de validacion (True guarda / False error Reintentar-Salir), Evento Error al conectar a la base de datos (region interrumpible), DA-DIST-003 Modificar Perfil Distribuidor, Decision DA-DIST-003 Resultado de validacion (True actualiza / False error Reintentar-Salir) (+24 more)

### Community 6 - "Flujo de Soporte Tecnico"
Cohesion: 0.12
Nodes (23): DA-TCK-001 Gestionar Soporte Tecnico, Datastore Usuario, Decision: Cual es el rol del usuario? (Cliente / Personal Soporte Tecnico), DA-TCK-002 Generar Ticket, Datastore Ticket, DA-TCK-003 Consultar Tickets, Decision: Hay algun elemento en la lista? (Si/No), listaResultados (+15 more)

### Community 7 - "Modelo de Tickets"
Cohesion: 0.17
Nodes (23): EstadoEnAtencion, EstadoNoResuelto, EstadoPendiente, EstadoResuelto, EstadoTicket, NivelSoporte, Paquete Soporte Tecnico, Ticket (+15 more)

### Community 8 - "Gestion de Dominios"
Cohesion: 0.15
Nodes (19): DA-DOM-001 Gestionar Dominios, DA-DOM-002 Solicitar Registro de Dominio, Almacen Cliente (datastore), Decision: Datos validos? (DA-DOM-002), DomCliente (CentralBufferNode), Enviar archivo XML al registrador, Evento: El registrador registra el dominio, Generar archivo XML (+11 more)

### Community 9 - "ADR-001 Stack"
Cohesion: 0.20
Nodes (10): ADR-001 Stack tecnologico y arquitectura limpia, Alternativa: JDBC puro, Alternativa: PostgreSQL nativo, Alternativa: Spring Boot + Spring Data JPA, Convenciones de paquetes Java sin guiones bajos, Dependencia Guava heredada de gradle init, Gradle 9.9.3 via wrapper, Java 25 (Temurin 25.0.3) toolchain Gradle (+2 more)

### Community 10 - "Crear Perfil y Validacion"
Cohesion: 0.12
Nodes (17): Decision: Correo verificado?, DA-ACC-004 Crear Perfil, Datastore Cliente, Pin datosRegistro, Pin datosValidos, Decision: Intentos fallidos < 3?, Decision: Resultado? (validacion), DA-ACC-005 Validar Datos (+9 more)

### Community 11 - "Pagos con Tarjeta"
Cohesion: 0.19
Nodes (13): DA-PAG-001 Gestionar Pagos Y Facturacion, Buscar tarjeta segun ID, DA-PAG-002 Cargar Pago a Tarjeta de Credito, Datastore Cliente, Datastore Distribuidor, Decision: Pago aprobado? (Si/No), Enviar el cargo a la franquicia de la tarjeta (simulado), Actor Distribuidor (+5 more)

### Community 12 - "Actor Personal RR.HH."
Cohesion: 0.16
Nodes (25): CU fuera de alcance (contrato, clausula segunda), CategoriaDistribuidor, ChequeComision, Distribuidor, EstadoVenta, IteradorVentas, IteradorVentasPorEstado, Paquete Distribuidores y Comisiones (+17 more)

### Community 13 - "Arquitectura Limpia"
Cohesion: 0.20
Nodes (7): Capa application, Capa domain, Capa infrastructure, Capa presentation, Composition root edu.udistrital.ChibchaWeb.App, Capas domain/application/infrastructure/presentation, Composition root edu.udistrital.ChibchaWeb.App

### Community 14 - "Reglas de CLAUDE.md"
Cohesion: 0.18
Nodes (8): CLAUDE.md - ChibchaWeb, Definicion de hecho, Flujo de trabajo por caso de uso (leer, huecos, plan, TDD, refactor, revisar, trazar), Grafo de conocimiento Graphify, Memoria (Memory MCP), Nuevo_Modelado_and-CL_29_11_2026_v15.qea, Decisiones de arquitectura (ADR), Ningun CU tiene escenarios FP/FA/FE ni pre/postcondiciones

### Community 15 - "Discrepancias del modelo"
Cohesion: 0.12
Nodes (17): Codificacion mixta UTF-8/cp1252 del .qea, Contrato (v9) vs modelo vigente (v15): inclusiones de ACC-005, Discrepancias del modelo, Solo 4 CU con DS obtenido de GUI Swing previa, dominio:EstadoResuelto sin atributos ni operaciones, 131 hallazgos detectados automaticamente por ea_export.py, RF-30 falta en la numeracion, RNF no estan en el .qea (Requerimientos_No_Funcionales.md) (+9 more)

### Community 16 - "Carga de Interfaz y Acceso"
Cohesion: 0.13
Nodes (19): Cargar Datos Iniciales De Empresa, DA-ACC-001 Cargar Interfaz, Mostrar opciones de acceso: Iniciar Sesion, Crear Perfil y Recuperar Contrasena, Decision: Credenciales Validas?, DA-ACC-002 Iniciar Sesion, Datastore Usuario, Evento: Error al conectar a la base de datos, Mostrar ventana principal con modulos habilitados segun el rol (+11 more)

### Community 17 - "Autenticacion en Dos Pasos"
Cohesion: 0.33
Nodes (5): Decision: Codigo valido?, DA-ACC-006 Realizar Autenticacion en dos pasos, Decision: Envios realizados < 5?, Generar Codigo de Verificacion, Decision: Opcion seleccionada? (Verificar/Reenviar/Cancelar)

### Community 18 - "CU-ACC-005 Validar Datos"
Cohesion: 0.11
Nodes (26): DA-EMP-001 Gestionar Empleado, DA-EMP-002 Crear Perfil Empleado, Almacen Empleado (datastore), Almacen Usuario (datastore), Decision: Resultado? (datosValidos, DA-EMP-002), DA-EMP-003 Modificar Perfil Empleado, Decision: Resultado? (datosValidos, DA-EMP-003), DA-EMP-004 Eliminar Perfil Empleado (+18 more)

### Community 19 - "Plan de migración de la GUI Swing (ADR-003)"
Cohesion: 0.12
Nodes (13): App, ADR-003 Reutilizar la interfaz Swing de chibchaweb-gui como capa de presentación, Alternativas consideradas, Consecuencias, Contexto, Decisión, Fase 0. Decisiones previas (resueltas), Fase 1. Importar la GUI sin cambios visuales (hecha) (+5 more)

### Community 20 - "Tema"
Cohesion: 0.10
Nodes (5): TarjetaMetrica, Tema, VerificacionCorreoDialog, DetallePersonaDialog, XmlSolicitudDialog

### Community 21 - "ADR-002 Identificadores"
Cohesion: 0.25
Nodes (7): Convencion de identificadores (CU-, DS-, DA-, RNF-), ADR-002 Identificadores de casos de uso y diagramas, Alternativa: renumerar CU-001..CU-038, Alternativa: codigo sin prefijo (ACC-002), docs/modelo/ids.json (ea_guid -> ID), Nombres en Java: CuAcc002IniciarSesionTest, cuAcc002_fp_, Convencion de IDs CU-003 vs ACC-002

### Community 23 - "LoteMigracion"
Cohesion: 0.05
Nodes (7): EstadoMigracion, COMPLETADA, CON_ERRORES, EN_PROCESO, LoteMigracion, RegistroMigrado, SwingWorker<>

### Community 24 - "Servidores MCP"
Cohesion: 0.33
Nodes (6): EA_QEA_PATH, MEMORY_FILE_PATH, npx, enterprise-architect, memory, @modelcontextprotocol/server-memory

### Community 25 - "Trazabilidad y Git"
Cohesion: 0.33
Nodes (5): Convencion de ramas y commits por CU, Etiqueta @trace, Matriz de trazabilidad (seccion 6.4), Sincronizacion con el modelo (.qea), Ramas feature/CU-ACC-002 y commits feat(CU-ACC-002)

### Community 27 - "Migracion de Datos"
Cohesion: 0.40
Nodes (6): Actor Administrador, CU-MIG-001 Gestionar Migracion de Datos, RF-27 Migrar los registros del sistema legado a la nueva version, CU-MIG-002 Migrar Datos de Sistema Anterior, CU-MIG-003 Verificar Datos Insertados, RF-28 Validar los registros de hosting migrados

### Community 28 - "GrupoPermisos"
Cohesion: 0.17
Nodes (21): AlcancePermiso, AsignacionPermiso, EstadoCuenta, GrupoPermisos, ModuloSistema, Paquete Acceso y Seguridad, Permiso, PermisoSimple (+13 more)

### Community 29 - "Mapeo UML a Codigo"
Cohesion: 0.50
Nodes (3): Estereotipos BCE -> capas, Un interactor por caso de uso, Puertos y adaptadores (actores externos)

### Community 55 - "Navegador"
Cohesion: 0.16
Nodes (14): Componentes, FormularioPerfil, Mensajes, Navegador, Rutas, PanelAplicacion, ExcepcionBaseDatos, ExcepcionNegocio (+6 more)

### Community 56 - "javax.swing.JPanel"
Cohesion: 0.12
Nodes (14): CampoTexto, ModeloTabla, PanelDetalle, PanelVacio, SelectorPersonas, BarraSuperior, ServicioSoporte, SolicitudesEliminacionPanel (+6 more)

### Community 57 - "SolicitudDominio"
Cohesion: 0.09
Nodes (9): EstadoSolicitudDominio, ENVIADA, PENDIENTE, RECHAZADA, REGISTRADA, OpcionDominio, SolicitudDominio, ServicioDominios (+1 more)

### Community 58 - ".main"
Cohesion: 0.10
Nodes (9): VentanaPrincipal, CapturasPantallas, ChibchaWeb · Interfaz gráfica de escritorio (Java Swing), Cobertura de casos de uso → pantallas, Cuentas de demostración (contraseña `Chibcha2026*`), Estructura de paquetes, Requisitos y ejecución, Simulación de errores (+1 more)

### Community 59 - "Modulo"
Cohesion: 0.07
Nodes (14): Avatar, BarraLateral, ElementoMenu, java.awt.event.MouseAdapter, Modulo, CLIENTES, CONSULTAS, DISTRIBUIDORES (+6 more)

### Community 60 - "Insignia"
Cohesion: 0.12
Nodes (5): Insignia, Formatos, Sesion, DetallesPersona, DetalleTicket

### Community 61 - "Rol"
Cohesion: 0.08
Nodes (9): AreaEmpleado, DatosPerfil, Rol, ADMINISTRADOR, CLIENTE, DISTRIBUIDOR, EMPLEADO, RRHH (+1 more)

### Community 62 - "Boton"
Cohesion: 0.11
Nodes (4): Boton, PanelTarjeta, VistaSeleccionDetalle, CargarPagoPanel

### Community 63 - ".getContenido"
Cohesion: 0.18
Nodes (3): MenuOpciones, 3.1 Arquitectura de la interfaz, Iteración 4: primera verificación visual (arnés de capturas, 72 imágenes)

### Community 64 - "javax.swing.JComponent"
Cohesion: 0.12
Nodes (3): BarraDesplazamientoUI, PanelDesplazable, PanelTarjeta

### Community 65 - "Vista"
Cohesion: 0.11
Nodes (15): EncabezadoVista, Vista, PanelInicio, GestionClientePanel, OrdenarEliminacionPanel, GestionConsultasPanel, GestionDistribuidoresPanel, GestionDominiosPanel (+7 more)

### Community 66 - "Cliente"
Cohesion: 0.09
Nodes (6): Cliente, Dominio, TipoSolicitudDominio, REGISTRO, TRANSFERENCIA, ConsultarClientePanel

### Community 67 - ".lasVerificacionesFuncionalesDeLaGuiPasan"
Cohesion: 0.15
Nodes (5): Usuario, ServicioAutenticacion, ValidadorDatos, PruebasFuncionalesTest, 5.1 Reglas de negocio implementadas

### Community 68 - "2. Bitácora detallada de cambios (iteración por iteración)"
Cohesion: 0.08
Nodes (22): 1.1 Objetivo inicial, 1.2 Resultado alcanzado, 1.3 Origen de los requisitos: qué se extrajo del modelo `.qea`, 1. Visión general y estado final del proyecto, 2. Bitácora detallada de cambios (iteración por iteración), 4. Enfoques descartados y errores resueltos, 5.2 Matriz de acceso por rol (RF-31), 5.3 Supuestos tomados donde el modelo no era explícito (+14 more)

### Community 69 - "Empleado"
Cohesion: 0.13
Nodes (4): Empleado, ConsultarEmpleadoPanel, EliminarEmpleadoPanel, ModificarEmpleadoPanel

### Community 71 - ".seleccionar"
Cohesion: 0.12
Nodes (5): EstadoSolicitudEliminacion, ATENDIDA, CANCELADA, PENDIENTE, SolicitudEliminacion

### Community 72 - "PanelAcceso"
Cohesion: 0.18
Nodes (7): CampoClave, PanelAcceso, CrearPerfilPanel, IniciarSesionPanel, InicioAccesoPanel, MarcoAcceso, RecuperarContrasenaPanel

### Community 74 - "CodigoResultadoValidacion"
Cohesion: 0.15
Nodes (7): CodigoResultadoValidacion, DATOS_VALIDOS, DATOS_YA_REGISTRADOS, ERROR_CONEXION_BD, ESTRUCTURA_NO_VALIDA, TARJETA_NO_VALIDA, ResultadoValidacion

### Community 78 - "Cargo"
Cohesion: 0.12
Nodes (5): Cargo, EstadoCargo, APROBADO, PENDIENTE, RECHAZADO

### Community 79 - "Distribuidor"
Cohesion: 0.17
Nodes (3): Distribuidor, EliminarDistribuidorPanel, ModificarDistribuidorPanel

### Community 80 - "Criterio"
Cohesion: 0.15
Nodes (8): ServicioConsultas, Criterio, CORREO, IDENTIFICACION, NOMBRE, TELEFONO, TODOS, USUARIO

### Community 82 - "CU-EMP-002 Crear Perfil Empleado"
Cohesion: 0.16
Nodes (21): AreaEmpleado, Cargo, Direccion, Empleado, EstadoCargo, FranquiciaTarjeta, Pagador, Paquete Empleados (+13 more)

### Community 83 - "OyenteDocumento"
Cohesion: 0.16
Nodes (3): FocusAdapter, FocusAdapter, OyenteDocumento

### Community 85 - "Matriz de trazabilidad"
Cohesion: 0.15
Nodes (20): Actor Cliente, CU-CLI-001 Gestionar Perfil Cliente, CU-CLI-003 Eliminar Perfil Cliente, CU-CLI-004 Ordenar Eliminacion Perfil Cliente, CU-DOM-001 Gestionar Dominios, CU-DOM-002 Solicitar Registro de Dominio, CU-DOM-003 Transferir Dominio Existente, DA-CLI-001 Gestionar Perfil Cliente (+12 more)

### Community 86 - "Override"
Cohesion: 0.13
Nodes (6): javax.swing.plaf.basic.BasicProgressBarUI, BordeCampo, java.awt.event.FocusAdapter, DefaultListCellRenderer, DefaultTableCellRenderer, DefaultTableCellRenderer

### Community 87 - "ChequeComision"
Cohesion: 0.23
Nodes (3): ChequeComision, ChequeDialog, LienzoCheque

### Community 91 - "PestanasUI"
Cohesion: 0.15
Nodes (6): PestanasUI, 1.4.1 Rol de cada archivo: `app`, `ui.tema`, `ui.navegacion`, `ui.principal`, 1.4.2 Rol de cada archivo: `ui.componentes`, 1.4.3 Rol de cada archivo: `ui.vistas`, 1.4 Estructura definitiva del proyecto, Iteración 5: segunda pasada visual

### Community 93 - "Pagador"
Cohesion: 0.14
Nodes (7): Pagador, ServicioPagos, 1.4.4 Rol de cada archivo: `modelo` y `servicio`, 6.1 Puntos abiertos, 6.2 Mejoras recomendadas, 6.3 Cómo retomar el proyecto, 6. Guía de continuidad y próximos pasos

### Community 95 - "Venta"
Cohesion: 0.14
Nodes (4): EstadoVenta, ACTIVA, INACTIVA, Venta

### Community 98 - "MigrarDatosPanel.java"
Cohesion: 0.19
Nodes (3): ServicioMigracion, MigrarDatosPanel, ResolverTicketDialog

### Community 100 - "CategoriaDistribuidor"
Cohesion: 0.21
Nodes (3): CategoriaDistribuidor, ServicioComisiones, DetalleComision

### Community 102 - "DS-ACC-002 Iniciar Sesion"
Cohesion: 0.35
Nodes (14): BarraLateral, BarraSuperior, DS-ACC-002 Iniciar Sesion, IniciarSesionPanel, InicioAccesoPanel, Modulo, Navegador, PanelAcceso (+6 more)

### Community 103 - "DS-ACC-006 Realizar Autenticacion en Dos Pasos"
Cohesion: 0.26
Nodes (12): ExcepcionNegocio, Mensajes, Seguridad, ServicioAutenticacion, CrearPerfilPanel, VerificacionCorreoDialog, Componentes, NotificadorCorreo.CorreoEnviado (+4 more)

### Community 104 - "Modo"
Cohesion: 0.18
Nodes (7): Modo, CREAR_DISTRIBUIDOR, CREAR_EMPLEADO, EDICION_CLIENTE, EDITAR_DISTRIBUIDOR, EDITAR_EMPLEADO, REGISTRO_CLIENTE

### Community 106 - "EstadoTicket"
Cohesion: 0.18
Nodes (4): EstadoTicket, NO_RESUELTO, PENDIENTE, RESUELTO

### Community 107 - "Variante"
Cohesion: 0.22
Nodes (7): Variante, ACENTO, EXITO, FANTASMA, PELIGRO, PRIMARIO, SECUNDARIO

### Community 109 - "CU-MIG-001 Gestionar Migracion de Datos"
Cohesion: 0.31
Nodes (10): CU-MIG-001..003 sin diagrama de actividades, EstadoMigracion, LoteMigracion, Paquete Migracion de Datos, RegistroMigrado, CU-MIG-001 Gestionar Migracion de Datos, CU-MIG-002 Migrar Datos de Sistema Anterior, CU-MIG-003 Verificar Datos Insertados (+2 more)

### Community 110 - "Tono"
Cohesion: 0.25
Nodes (7): Tono, ACENTO, ADVERTENCIA, ERROR, EXITO, INFO, NEUTRO

### Community 111 - "EstadoCuenta"
Cohesion: 0.22
Nodes (5): EstadoCuenta, ACTIVA, BLOQUEADA, INACTIVA, PENDIENTE_VERIFICACION

### Community 116 - "3.2 Capa de servicios simulada"
Cohesion: 0.29
Nodes (5): 3.2 Capa de servicios simulada, 3.3 Estética y Look & Feel, 3.4 Datos y estructuras, 3.5 Metodología de verificación, 3. Justificación de decisiones técnicas y metodológicas

### Community 123 - "ADR-004 Los flujos de cada caso de uso salen de su diagrama de actividades"
Cohesion: 0.33
Nodes (5): ADR-004 Los flujos de cada caso de uso salen de su diagrama de actividades, Alternativas consideradas, Consecuencias, Contexto, Decisión

### Community 124 - "Tipo"
Cohesion: 0.40
Nodes (5): Tipo, ADVERTENCIA, ERROR, EXITO, INFO

### Community 126 - "ChibchaWeb (sistema de hosting y dominios)"
Cohesion: 0.50
Nodes (4): ChibchaWeb (sistema de hosting y dominios), Java 25 + JPA/Hibernate 7.4 sin Spring, PostgreSQL 17 en Docker (chibchaweb-db), PostgreSQL 17 en Docker (chibchaweb-db)

## Ambiguous Edges - Review These
- `Decision: Intentos fallidos < 3?` → `MAX_INTENTOS verificacion = 3`  [AMBIGUOUS]
  docs/modelo/secuencia/DS-ACC-006-realizar-autenticacion-en-dos-pasos.md · relation: semantically_similar_to
- `RF-11 Clasificar distribuidor Basico o Premium segun cantidad de dominios` → `Decision: ventas activas <= 100 -> Basico, si no -> Premium`  [AMBIGUOUS]
  docs/modelo/actividades/DA-DIST-007-clasificar-distribuidor.md · relation: rationale_for
- `DA-TCK-005 Resolver Ticket` → `Seleccion de estado Resuelto/No resuelto sin nodo de decision`  [AMBIGUOUS]
  docs/modelo/actividades/DA-TCK-005-resolver-ticket.md · relation: rationale_for
- `DA-DOM-001 Gestionar Dominios` → `CU-DOM-003 Transferir Dominio Existente`  [AMBIGUOUS]
  docs/modelo/actividades/DA-DOM-001-gestionar-dominios.md · relation: references

## Knowledge Gaps
- **191 isolated node(s):** `PRIMARIO`, `SECUNDARIO`, `PELIGRO`, `EXITO`, `FANTASMA` (+186 more)
  These have ≤1 connection - possible missing edges or undocumented components. (Counts symbols only; 504 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **58 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `ADR-002 Identificadores de casos de uso y diagramas` connect `ADR-002 Identificadores` to `Trazabilidad y Git`, `Matriz de trazabilidad`, `Exportador EA (ea_export.py)`?**
  _High betweenness centrality (0.156) - this node is a cross-community bridge._
- **Are the 3 inferred relationships involving `Boton` (e.g. with `.EncabezadoVista()` and `.construir()`) actually correct?**
  _`Boton` has 3 INFERRED edges - model-reasoned connections that need verification._
- **What connects `PRIMARIO`, `SECUNDARIO`, `PELIGRO` to the rest of the system?**
  _191 weakly-connected nodes found - possible documentation gaps or missing edges._
- **Should `Indice del modelo` be split into smaller, more focused modules?**
  _Cohesion score 0.11586452762923351 - nodes in this community are weakly interconnected._
- **Why does `Matriz de trazabilidad` connect `Matriz de trazabilidad` to `Indice del modelo`, `EntidadBase`, `Modelo de Tickets`, `Actor Personal RR.HH.`, `CU-MIG-001 Gestionar Migracion de Datos`, `Discrepancias del modelo`, `CU-EMP-002 Crear Perfil Empleado`, `ADR-002 Identificadores`, `Trazabilidad y Git`, `GrupoPermisos`?**
  _High betweenness centrality (0.142) - this node is a cross-community bridge._

### Low-confidence Hints
_AMBIGUOUS edges — the extractor was unsure. Verify before acting on these._

- **What is the exact relationship between `Decision: Intentos fallidos < 3?` and `MAX_INTENTOS verificacion = 3`?**
  _Edge tagged AMBIGUOUS (relation: semantically_similar_to) - confidence is low._
- **What is the exact relationship between `RF-11 Clasificar distribuidor Basico o Premium segun cantidad de dominios` and `Decision: ventas activas <= 100 -> Basico, si no -> Premium`?**
  _Edge tagged AMBIGUOUS (relation: rationale_for) - confidence is low._
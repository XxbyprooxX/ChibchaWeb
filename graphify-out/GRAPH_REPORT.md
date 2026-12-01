# Graph Report - ChibchaWeb  (2026-11-30)

## Corpus Check
- 477 files · ~173,151 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 9 file(s) not represented in the graph (top: (none) 2, .properties 2, .jsonl 1)

## Summary
- 3898 nodes · 12725 edges · 188 communities (108 shown, 80 thin omitted)
- Extraction: 84% EXTRACTED · 16% INFERRED · 0% AMBIGUOUS · INFERRED: 1985 edges (avg confidence: 0.85)
- Token cost: 667,925 input · 0 output

## Graph Freshness
- Built from commit: `22e85089`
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
- CU-TCK-002 Generar Ticket
- Gestion de Dominios
- ADR-001 Stack tecnologico y arquitectura limpia
- Crear Perfil y Validacion
- Pagos con Tarjeta
- Actor Personal RR.HH.
- Usuario
- Rol
- CLAUDE.md - ChibchaWeb
- Carga de Interfaz y Acceso
- Autenticacion en Dos Pasos
- CU-ACC-005 Validar Datos
- Plan CU-ACC-005 Validar Datos
- DatosInicialesDesdeGui
- ExcepcionBaseDatos.java
- SitioWeb
- Servidores MCP
- optional
- Permiso
- Migracion de Datos
- GrupoPermisos
- Ticket
- ValidarDatos
- .abrirSesion
- Navegador
- .seleccionar
- Distribuidor
- SolicitudDominio
- .main
- FormularioPerfil
- optional
- Modulo
- Criterio
- AlmacenSimulado
- Persona
- ServiciosConCasosDeUso
- Empleado
- .cuAcc004_fp_elClienteQuedaEnPostgreSQLYPuedeIniciarSesion
- EstadoCargo
- ClienteJpa
- Boton
- AlmacenDatos
- MapeadorJpa
- ChibchaWeb · Interfaz gráfica de escritorio (Java Swing)
- .rol
- ChequeComision
- TarjetaCredito
- Boton
- ServicioVerificacionCorreo
- javax.swing.JComponent
- list
- org.junit.jupiter.api.Test
- .lasVerificacionesFuncionalesDeLaGuiPasan
- ModeloTabla
- java.awt.Component
- Persona
- .seleccionar
- RepositoriosAlmacenGui
- .validar
- CuAcc005ValidarDatosTest
- TarjetaCredito
- .cargarPago
- 4. Archivos por capa (≈ 35)
- ServiciosPresentacion
- PuertoResumen
- EmpleadoJpa
- CuAcc004CrearPerfilTest
- OyenteDocumento
- CuAcc003RecuperarContrasenaTest
- DS-ACC-004 Crear Perfil — especificación para la v16 (desde el código)
- Override
- LoteMigracion
- .fabrica
- RegistroMigrado
- CodigoResultadoValidacion
- 2. Bitácora detallada de cambios (iteración por iteración)
- CU-EMP-002 Crear Perfil Empleado
- RepositoriosJpaTest.java
- ServicioPerfiles
- PuertoConsultas
- Plan CU-ACC-006 Realizar Autenticación en Dos Pasos
- Matriz de trazabilidad
- PuertoEliminarPerfilDistribuidor
- java.awt.Component
- Rol
- App.java
- DS-ACC-002 Iniciar Sesion
- DS-ACC-006 Realizar Autenticacion en Dos Pasos
- PanelDesplazable
- Empleado
- .alMostrar
- Venta
- Cliente
- CU-MIG-001 Gestionar Migracion de Datos
- Tono
- CategoriaDistribuidor
- DS-ACC-002 Iniciar Sesión — especificación para la v16 (desde el código)
- Plan de migración de la GUI Swing (ADR-003)
- Reloj
- TransicionGuiPostgreSQLTest
- RepositorioPersonasJpa
- UsuariosEnTransicion
- RepositoriosJpaTest
- InformeEstructura
- Discrepancias del modelo
- Variante
- ADR-004 Los flujos de cada caso de uso salen de su diagrama de actividades
- Direccion
- edu.udistrital.ChibchaWeb.modelo.dominio.entities.Persona
- DS-ACC-006 Realizar Autenticación en Dos Pasos — especificación para la v16 (desde el código)
- DS-ACC-005 Validar Datos — especificación para la v16 (desde el código)
- Plan CU-ACC-004 Crear Perfil
- trazabilidad/README.md
- modelo-v16/README.md
- Principios SOLID
- ServiciosConCasosDeUso.java
- Tipo
- CU-ACC-006.md
- .mostrarSeleccion
- DatosPerfil
- objects
- MigrarDatosPanel.java
- FranquiciaTarjeta
- Modelo
- DistribuidorJpa
- RepositoriosEnMemoria
- VerificacionCorreoDesdeLaGuiTest
- TokenSeguridad
- ADR-006 Trazabilidad CU → DA → DS → código: el diagrama de secuencia representa el código literalmente
- ArquitecturaCapasTest
- BordeCampo
- CatalogoBase
- Distribuidor
- ADR-003 Reutilizar la interfaz Swing de chibchaweb-gui como capa de presentación
- ea_export.py
- Cargo
- DatosInicialesDesdeGuiTest
- BandejaCorreoSimulada
- PersonaJpa
- ConsultarEmpleadoPanel
- ServicioComisiones
- ComparadorCeldas
- java.awt.event.MouseEvent
- TarjetaCreditoJpa
- RolJpa
- ResolverTicketDialog
- PuertoGenerarTicket
- .convertir
- java.awt.event.MouseAdapter

## God Nodes (most connected - your core abstractions)
1. `Usuario` - 133 edges
2. `Navegador` - 98 edges
3. `Boton` - 74 edges
4. `AlmacenDatos` - 73 edges
5. `ExcepcionBaseDatos` - 69 edges
6. `Persona` - 67 edges
7. `PanelTarjeta` - 66 edges
8. `Componentes` - 64 edges
9. `Vista` - 63 edges
10. `Tema` - 63 edges

## Surprising Connections (you probably didn't know these)
- `Decisión` --references--> `App`  [INFERRED]
  docs/adr/ADR-003-reutilizar-gui-swing.md → app/src/main/java/edu/udistrital/ChibchaWeb/App.java
- `3. Archivos (con P1 = A, P2 = a, P3 = i)` --references--> `VerificacionCorreoDesdeLaGuiTest`  [INFERRED]
  docs/planes/plan-cu-acc-006.md → app/src/test/java/edu/udistrital/ChibchaWeb/integration/VerificacionCorreoDesdeLaGuiTest.java
- `3. Archivos (con Q1 = a, Q2 = a)` --references--> `CuAcc004CrearPerfilTest`  [INFERRED]
  docs/planes/plan-cu-acc-004.md → app/src/test/java/edu/udistrital/ChibchaWeb/acceptance/CuAcc004CrearPerfilTest.java
- `Matriz` --references--> `GeneradorEnlaceAleatorio`  [INFERRED]
  docs/trazabilidad/CU-ACC-003.md → app/src/main/java/edu/udistrital/ChibchaWeb/modelo/integracion/GeneradorEnlaceAleatorio.java
- `Matriz` --references--> `TokenSeguridadJpa`  [INFERRED]
  docs/trazabilidad/CU-ACC-003.md → app/src/main/java/edu/udistrital/ChibchaWeb/modelo/persistencia/entidades/TokenSeguridadJpa.java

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

## Communities (188 total, 80 thin omitted)

### Community 0 - "Indice del modelo"
Cohesion: 0.12
Nodes (34): PAG-001/RF-16: actores Distribuidor y Empleado, Actor Administrador, Actor Distribuidor, Actor Empleado, Actor Usuario, CU-ACC-001 Cargar Interfaz, CU-CLI-002 Modificar Perfil Cliente, CU-CONS-001 Gestionar Consultas (+26 more)

### Community 1 - "Exportador EA (ea_export.py)"
Cohesion: 0.18
Nodes (7): celda(), escribir(), Exportador, fragmentos_de(), limpiar(), mermaid_texto(), una_linea()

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

### Community 7 - "CU-TCK-002 Generar Ticket"
Cohesion: 0.17
Nodes (23): EstadoEnAtencion, EstadoNoResuelto, EstadoPendiente, EstadoResuelto, EstadoTicket, NivelSoporte, Paquete Soporte Tecnico, Ticket (+15 more)

### Community 8 - "Gestion de Dominios"
Cohesion: 0.15
Nodes (19): DA-DOM-001 Gestionar Dominios, DA-DOM-002 Solicitar Registro de Dominio, Almacen Cliente (datastore), Decision: Datos validos? (DA-DOM-002), DomCliente (CentralBufferNode), Enviar archivo XML al registrador, Evento: El registrador registra el dominio, Generar archivo XML (+11 more)

### Community 9 - "ADR-001 Stack tecnologico y arquitectura limpia"
Cohesion: 0.13
Nodes (15): ChibchaWeb (sistema de hosting y dominios), Java 25 + JPA/Hibernate 7.4 sin Spring, Nuevo_Modelado_and-CL_29_11_2026_v15.qea, PostgreSQL 17 en Docker (chibchaweb-db), ADR-001 Stack tecnologico y arquitectura limpia, Alternativa: JDBC puro, Alternativa: PostgreSQL nativo, Alternativa: Spring Boot + Spring Data JPA (+7 more)

### Community 10 - "Crear Perfil y Validacion"
Cohesion: 0.12
Nodes (17): Decision: Correo verificado?, DA-ACC-004 Crear Perfil, Datastore Cliente, Pin datosRegistro, Pin datosValidos, Decision: Intentos fallidos < 3?, Decision: Resultado? (validacion), DA-ACC-005 Validar Datos (+9 more)

### Community 11 - "Pagos con Tarjeta"
Cohesion: 0.19
Nodes (13): DA-PAG-001 Gestionar Pagos Y Facturacion, Buscar tarjeta segun ID, DA-PAG-002 Cargar Pago a Tarjeta de Credito, Datastore Cliente, Datastore Distribuidor, Decision: Pago aprobado? (Si/No), Enviar el cargo a la franquicia de la tarjeta (simulado), Actor Distribuidor (+5 more)

### Community 12 - "Actor Personal RR.HH."
Cohesion: 0.16
Nodes (25): CU fuera de alcance (contrato, clausula segunda), CategoriaDistribuidor, ChequeComision, Distribuidor, EstadoVenta, IteradorVentas, IteradorVentasPorEstado, Paquete Distribuidores y Comisiones (+17 more)

### Community 13 - "Usuario"
Cohesion: 0.09
Nodes (11): Usuario, 1. Qué dice el modelo, 2. Decisiones que necesito, 3. Decisiones que tomo salvo que digas otra cosa, 5. Pruebas (una por rama del DA), Plan CU-ACC-003 Recuperar Contraseña, Diferencias DA / modelo ↔ código, Matriz (+3 more)

### Community 14 - "Rol"
Cohesion: 0.07
Nodes (10): IniciarSesionControlador, PuertoSesionGui, EstadoCuenta, ACTIVA, BLOQUEADA, INACTIVA, PENDIENTE_VERIFICACION, Usuario (+2 more)

### Community 15 - "CLAUDE.md - ChibchaWeb"
Cohesion: 0.08
Nodes (22): CLAUDE.md - ChibchaWeb, Convencion de ramas y commits por CU, Convencion de identificadores (CU-, DS-, DA-, RNF-), Definicion de hecho, Estereotipos BCE -> capas, Etiqueta @trace, Flujo de trabajo por caso de uso (leer, huecos, plan, TDD, refactor, revisar, trazar), Grafo de conocimiento Graphify (+14 more)

### Community 16 - "Carga de Interfaz y Acceso"
Cohesion: 0.13
Nodes (19): Cargar Datos Iniciales De Empresa, DA-ACC-001 Cargar Interfaz, Mostrar opciones de acceso: Iniciar Sesion, Crear Perfil y Recuperar Contrasena, Decision: Credenciales Validas?, DA-ACC-002 Iniciar Sesion, Datastore Usuario, Evento: Error al conectar a la base de datos, Mostrar ventana principal con modulos habilitados segun el rol (+11 more)

### Community 17 - "Autenticacion en Dos Pasos"
Cohesion: 0.33
Nodes (5): Decision: Codigo valido?, DA-ACC-006 Realizar Autenticacion en dos pasos, Decision: Envios realizados < 5?, Generar Codigo de Verificacion, Decision: Opcion seleccionada? (Verificar/Reenviar/Cancelar)

### Community 18 - "CU-ACC-005 Validar Datos"
Cohesion: 0.11
Nodes (26): DA-EMP-001 Gestionar Empleado, DA-EMP-002 Crear Perfil Empleado, Almacen Empleado (datastore), Almacen Usuario (datastore), Decision: Resultado? (datosValidos, DA-EMP-002), DA-EMP-003 Modificar Perfil Empleado, Decision: Resultado? (datosValidos, DA-EMP-003), DA-EMP-004 Eliminar Perfil Empleado (+18 more)

### Community 20 - "Plan CU-ACC-005 Validar Datos"
Cohesion: 0.22
Nodes (8): 1. Qué se construye (resumen), 2. Flujos derivados de DA-ACC-005 (ADR-004), 3. Decisiones que necesito (registradas en `docs/modelo/discrepancias.md`), 4. Archivos por capa, 5. Tests, 6. Dependencias, 7. Resultado, Plan CU-ACC-005 Validar Datos

### Community 22 - "ExcepcionBaseDatos.java"
Cohesion: 0.07
Nodes (19): PuertoBandejaCorreo, ExcepcionBaseDatos, ExcepcionNegocio, ExcepcionRed, NotificadorCorreo, CorreoEnviado, VerificacionCorreoControlador, VerificacionesRecientes (+11 more)

### Community 23 - "SitioWeb"
Cohesion: 0.06
Nodes (6): Cliente, ItemCatalogo, PeriodoPago, PlanHosting, SitioWeb, ConsultarClientePanel

### Community 24 - "Servidores MCP"
Cohesion: 0.33
Nodes (6): EA_QEA_PATH, MEMORY_FILE_PATH, npx, enterprise-architect, memory, @modelcontextprotocol/server-memory

### Community 25 - "optional"
Cohesion: 0.08
Nodes (6): AlcancePermiso, PROPIO, TODOS, AreaEmpleado, AsignacionPermiso, Rol

### Community 26 - "Permiso"
Cohesion: 0.11
Nodes (4): GrupoPermisos, ModuloSistema, Permiso, PermisoSimple

### Community 27 - "Migracion de Datos"
Cohesion: 0.40
Nodes (6): Actor Administrador, CU-MIG-001 Gestionar Migracion de Datos, RF-27 Migrar los registros del sistema legado a la nueva version, CU-MIG-002 Migrar Datos de Sistema Anterior, CU-MIG-003 Verificar Datos Insertados, RF-28 Validar los registros de hosting migrados

### Community 28 - "GrupoPermisos"
Cohesion: 0.17
Nodes (21): AlcancePermiso, AsignacionPermiso, EstadoCuenta, GrupoPermisos, ModuloSistema, Paquete Acceso y Seguridad, Permiso, PermisoSimple (+13 more)

### Community 29 - "Ticket"
Cohesion: 0.08
Nodes (7): EstadoTicket, NO_RESUELTO, PENDIENTE, RESUELTO, NivelSoporte, Ticket, DetalleTicket

### Community 32 - "ValidarDatos"
Cohesion: 0.06
Nodes (18): ValidarDatosControlador, IRepositorioRoles, CodigoResultadoValidacion, DATOS_VALIDOS, DATOS_YA_REGISTRADOS, ERROR_CONEXION_BD, ESTRUCTURA_NO_VALIDA, TARJETA_NO_VALIDA (+10 more)

### Community 33 - ".abrirSesion"
Cohesion: 0.13
Nodes (11): Sesion, CodigoInicioSesion, CREDENCIALES_INVALIDAS, CUENTA_BLOQUEADA, CUENTA_INACTIVA, CUENTA_NO_VERIFICADA, ERROR_CONEXION_BD, SESION_INICIADA (+3 more)

### Community 34 - "Navegador"
Cohesion: 0.10
Nodes (9): EncabezadoVista, MenuOpciones, Tile, PanelTarjeta, PanelVacio, TarjetaMetrica, Navegador, GestionEmpleadosPanel (+1 more)

### Community 35 - ".seleccionar"
Cohesion: 0.09
Nodes (5): EstadoSolicitudEliminacion, ATENDIDA, CANCELADA, PENDIENTE, SolicitudEliminacion

### Community 36 - "Distribuidor"
Cohesion: 0.11
Nodes (4): Distribuidor, ConsultarDistribuidorPanel, EliminarDistribuidorPanel, ModificarDistribuidorPanel

### Community 37 - "SolicitudDominio"
Cohesion: 0.05
Nodes (11): Dominio, EstadoSolicitudDominio, ENVIADA, PENDIENTE, RECHAZADA, REGISTRADA, OpcionDominio, SolicitudDominio (+3 more)

### Community 39 - "FormularioPerfil"
Cohesion: 0.05
Nodes (15): PuertoCatalogos, DatosPerfil, FormularioPerfil, Modo, CREAR_DISTRIBUIDOR, CREAR_EMPLEADO, EDICION_CLIENTE, EDITAR_DISTRIBUIDOR (+7 more)

### Community 40 - "optional"
Cohesion: 0.10
Nodes (9): IRepositorioAreasEmpleado, IRepositorioCategoriasDistribuidor, IRepositorioFranquicias, IRepositorioNivelesSoporte, IRepositorioPeriodosPago, IRepositorioPlanesHosting, IRepositorioTiposIdentificacion, RepositoriosCatalogoJpa (+1 more)

### Community 41 - "Modulo"
Cohesion: 0.13
Nodes (12): Modulo, CLIENTES, CONSULTAS, DISTRIBUIDORES, DOMINIOS, EMPLEADOS, INICIO, MIGRACION (+4 more)

### Community 42 - "Criterio"
Cohesion: 0.11
Nodes (8): ServicioConsultas, Criterio, CORREO, IDENTIFICACION, NOMBRE, TELEFONO, TODOS, USUARIO

### Community 44 - "Persona"
Cohesion: 0.11
Nodes (3): ValidacionMapper, Persona, TipoIdentificacion

### Community 45 - "ServiciosConCasosDeUso"
Cohesion: 0.09
Nodes (13): PuertoCrearPerfil, PuertoCrearPerfilDistribuidor, PuertoCrearPerfilEmpleado, PuertoEliminarPerfilCliente, PuertoEscalarTicket, PuertoHistorialCobros, PuertoIniciarSesion, PuertoOrdenarEliminacionPerfilCliente (+5 more)

### Community 46 - "Empleado"
Cohesion: 0.15
Nodes (4): PuertoListaEmpleados, Empleado, EliminarEmpleadoPanel, ModificarEmpleadoPanel

### Community 48 - "EstadoCargo"
Cohesion: 0.20
Nodes (4): EstadoCargo, APROBADO, PENDIENTE, RECHAZADO

### Community 49 - "ClienteJpa"
Cohesion: 0.11
Nodes (4): ClienteJpa, PeriodoPagoJpa, PlanHostingJpa, SitioWebJpa

### Community 55 - "Boton"
Cohesion: 0.07
Nodes (16): CampoClave, CampoTexto, PanelAcceso, PanelMarca, Tema, CrearPerfilPanel, IniciarSesionPanel, InicioAccesoPanel (+8 more)

### Community 56 - "AlmacenDatos"
Cohesion: 0.10
Nodes (5): AlmacenDatos, IRepositorioPersonas, CopiaInicialEnLaGui, EspejoPersonaGui, PersonasConEspejoGui

### Community 58 - "ChibchaWeb · Interfaz gráfica de escritorio (Java Swing)"
Cohesion: 0.25
Nodes (7): ChibchaWeb · Interfaz gráfica de escritorio (Java Swing), Cobertura de casos de uso → pantallas, Cuentas de demostración (contraseña `Chibcha2026*`), Estructura de paquetes, Requisitos y ejecución, Simulación de errores, Verificación

### Community 59 - ".rol"
Cohesion: 0.40
Nodes (3): 6. Aprobación y diseño detallado (2026-11-30), Cómo levantar la app con PostgreSQL, Diseño, antes de escribir código

### Community 60 - "ChequeComision"
Cohesion: 0.23
Nodes (3): ChequeComision, ChequeDialog, LienzoCheque

### Community 61 - "TarjetaCredito"
Cohesion: 0.07
Nodes (5): FranquiciaTarjeta, Pagador, TarjetaCredito, VerificarTarjetaTest, TarjetaCreditoTest

### Community 62 - "Boton"
Cohesion: 0.06
Nodes (5): Avatar, Boton, FormularioBuilder, BarraSuperior, OrdenarEliminacionPanel

### Community 64 - "javax.swing.JComponent"
Cohesion: 0.08
Nodes (3): BarraDesplazamientoUI, PestanasUI, PanelTarjeta

### Community 65 - "list"
Cohesion: 0.09
Nodes (18): Formatos, ServicioMigracion, Sesion, Componentes, Insignia, Mensajes, PanelDetalle, Rutas (+10 more)

### Community 66 - "org.junit.jupiter.api.Test"
Cohesion: 0.16
Nodes (3): CuAcc002IniciarSesionTest, PermisosYCuentaTest, Matriz

### Community 67 - ".lasVerificacionesFuncionalesDeLaGuiPasan"
Cohesion: 0.07
Nodes (4): ServicioDominios, ServicioPagos, ValidadorDatos, PruebasFuncionalesTest

### Community 68 - "ModeloTabla"
Cohesion: 0.10
Nodes (7): DefaultTableCellRenderer, ModeloTabla, SelectorPersonas, SolicitudesEliminacionPanel, VistaSeleccionDetalle, GenerarChequePanel, SolicitudesDominioPanel

### Community 72 - "RepositoriosAlmacenGui"
Cohesion: 0.18
Nodes (4): RepositoriosAlmacenGui, ClaveConSal, IRepositorioPersonas, IRepositorioUsuarios

### Community 76 - ".cargarPago"
Cohesion: 0.17
Nodes (3): PuertoCargarPago, Pagador, CargarPagoPanel

### Community 77 - "4. Archivos por capa (≈ 35)"
Cohesion: 0.29
Nodes (6): 1. Qué se construye, 2. Flujos derivados de DA-ACC-002 (ADR-004) y ramas de DS-ACC-002, 3. Decisiones que necesito (registradas en `docs/modelo/discrepancias.md`), 4. Archivos por capa (≈ 35), 5. Tests, Plan CU-ACC-002 Iniciar Sesión

### Community 78 - "ServiciosPresentacion"
Cohesion: 0.11
Nodes (5): PuertoConsultarTickets, PuertoEliminarPerfilEmpleado, PuertoModificarPerfilEmpleado, ServiciosPresentacion, VentanaPrincipal

### Community 80 - "EmpleadoJpa"
Cohesion: 0.11
Nodes (4): AreaEmpleadoJpa, EmpleadoJpa, NivelSoporteJpa, ParametroSistemaJpa

### Community 81 - "CuAcc004CrearPerfilTest"
Cohesion: 0.11
Nodes (9): CrearPerfilControlador, CodigoCrearPerfil, CORREO_NO_VERIFICADO, DATOS_NO_VALIDOS, ERROR_CONEXION_BD, PERFIL_CREADO, ResultadoCrearPerfil, RegistroEnCurso (+1 more)

### Community 83 - "OyenteDocumento"
Cohesion: 0.16
Nodes (3): FocusAdapter, FocusAdapter, OyenteDocumento

### Community 85 - "DS-ACC-004 Crear Perfil — especificación para la v16 (desde el código)"
Cohesion: 0.22
Nodes (6): Diferencias con DS-ACC-004 v15 y con el modelo estructural (decisión (b) → v16), DS-ACC-004 Crear Perfil — especificación para la v16 (desde el código), Líneas de vida, Mensajes, Diferencias DS-ACC-004 v15 ↔ código, Trazabilidad CU-ACC-004 Crear Perfil

### Community 86 - "Override"
Cohesion: 0.13
Nodes (5): javax.swing.plaf.basic.BasicProgressBarUI, BordeCampo, java.awt.event.FocusAdapter, DefaultListCellRenderer, DefaultTableCellRenderer

### Community 87 - "LoteMigracion"
Cohesion: 0.06
Nodes (7): EstadoMigracion, COMPLETADA, CON_ERRORES, EN_PROCESO, LoteMigracion, Seguridad, SwingWorker<>

### Community 90 - "CodigoResultadoValidacion"
Cohesion: 0.16
Nodes (7): CodigoResultadoValidacion, DATOS_VALIDOS, DATOS_YA_REGISTRADOS, ERROR_CONEXION_BD, ESTRUCTURA_NO_VALIDA, TARJETA_NO_VALIDA, ResultadoValidacion

### Community 91 - "2. Bitácora detallada de cambios (iteración por iteración)"
Cohesion: 0.05
Nodes (42): 1.1 Objetivo inicial, 1.2 Resultado alcanzado, 1.3 Origen de los requisitos: qué se extrajo del modelo `.qea`, 1.4.1 Rol de cada archivo: `app`, `ui.tema`, `ui.navegacion`, `ui.principal`, 1.4.2 Rol de cada archivo: `ui.componentes`, 1.4.3 Rol de cada archivo: `ui.vistas`, 1.4.4 Rol de cada archivo: `modelo` y `servicio`, 1.4 Estructura definitiva del proyecto (+34 more)

### Community 92 - "CU-EMP-002 Crear Perfil Empleado"
Cohesion: 0.16
Nodes (21): AreaEmpleado, Cargo, Direccion, Empleado, EstadoCargo, FranquiciaTarjeta, Pagador, Paquete Empleados (+13 more)

### Community 93 - "RepositoriosJpaTest.java"
Cohesion: 0.08
Nodes (8): EstadoCuenta, ACTIVA, BLOQUEADA, INACTIVA, PENDIENTE_VERIFICACION, UnidadPersistencia, PasarelaPagoFalsa, RelojFijo

### Community 94 - "ServicioPerfiles"
Cohesion: 0.09
Nodes (3): ServicioPerfiles, ServicioSoporte, ServiciosSimulados

### Community 96 - "Plan CU-ACC-006 Realizar Autenticación en Dos Pasos"
Cohesion: 0.33
Nodes (6): 1. Qué dice el modelo (resumen), 2. Huecos y contradicciones (necesito tu decisión antes de programar), 3. Archivos (con P1 = A, P2 = a, P3 = i), 4. Pruebas (un test por flujo y por rama del DA / fragmento del DS), 5. Orden de trabajo, Plan CU-ACC-006 Realizar Autenticación en Dos Pasos

### Community 97 - "Matriz de trazabilidad"
Cohesion: 0.15
Nodes (20): Actor Cliente, CU-CLI-001 Gestionar Perfil Cliente, CU-CLI-003 Eliminar Perfil Cliente, CU-CLI-004 Ordenar Eliminacion Perfil Cliente, CU-DOM-001 Gestionar Dominios, CU-DOM-002 Solicitar Registro de Dominio, CU-DOM-003 Transferir Dominio Existente, DA-CLI-001 Gestionar Perfil Cliente (+12 more)

### Community 98 - "PuertoEliminarPerfilDistribuidor"
Cohesion: 0.24
Nodes (3): PuertoEliminarPerfilDistribuidor, PuertoListaDistribuidores, PuertoModificarPerfilDistribuidor

### Community 100 - "Rol"
Cohesion: 0.12
Nodes (8): AreaEmpleado, Rol, ADMINISTRADOR, CLIENTE, DISTRIBUIDOR, EMPLEADO, RRHH, SOPORTE

### Community 101 - "App.java"
Cohesion: 0.08
Nodes (16): App, RecuperarContrasenaControlador, IRepositorioUsuarios, GeneradorCodigoAleatorio, GeneradorEnlaceAleatorio, GeneradorSalAleatoria, CodigoRecuperacion, CLAVE_ACTUALIZADA (+8 more)

### Community 102 - "DS-ACC-002 Iniciar Sesion"
Cohesion: 0.35
Nodes (14): BarraLateral, BarraSuperior, DS-ACC-002 Iniciar Sesion, IniciarSesionPanel, InicioAccesoPanel, Modulo, Navegador, PanelAcceso (+6 more)

### Community 103 - "DS-ACC-006 Realizar Autenticacion en Dos Pasos"
Cohesion: 0.26
Nodes (12): ExcepcionNegocio, Mensajes, Seguridad, ServicioAutenticacion, CrearPerfilPanel, VerificacionCorreoDialog, Componentes, NotificadorCorreo.CorreoEnviado (+4 more)

### Community 107 - "Venta"
Cohesion: 0.14
Nodes (4): EstadoVenta, ACTIVA, INACTIVA, Venta

### Community 108 - "Cliente"
Cohesion: 0.12
Nodes (5): Cliente, PeriodoPago, PlanHosting, SitioWeb, EscritorPersonaJpa

### Community 109 - "CU-MIG-001 Gestionar Migracion de Datos"
Cohesion: 0.31
Nodes (10): CU-MIG-001..003 sin diagrama de actividades, EstadoMigracion, LoteMigracion, Paquete Migracion de Datos, RegistroMigrado, CU-MIG-001 Gestionar Migracion de Datos, CU-MIG-002 Migrar Datos de Sistema Anterior, CU-MIG-003 Verificar Datos Insertados (+2 more)

### Community 110 - "Tono"
Cohesion: 0.25
Nodes (7): Tono, ACENTO, ADVERTENCIA, ERROR, EXITO, INFO, NEUTRO

### Community 112 - "DS-ACC-002 Iniciar Sesión — especificación para la v16 (desde el código)"
Cohesion: 0.25
Nodes (6): Cambios respecto a DS-ACC-002 v15 (E1–E9, decisión (b)), DS-ACC-002 Iniciar Sesión — especificación para la v16 (desde el código), Líneas de vida, Mensajes, Diferencias DS-ACC-002 ↔ código / plan, Trazabilidad CU-ACC-002 Iniciar Sesión

### Community 113 - "Plan de migración de la GUI Swing (ADR-003)"
Cohesion: 0.25
Nodes (7): Fase 0. Decisiones previas (resueltas), Fase 1. Importar la GUI sin cambios visuales (hecha), Fase 2. Extraer interfaces de servicio (hecha), Fase 3. CU-ACC-005 Validar Datos con TDD, Fase 4. Resto de los CU del contrato, Plan de migración de la GUI Swing (ADR-003), Riesgos

### Community 114 - "Reloj"
Cohesion: 0.08
Nodes (12): PasarelaPagoSimulada, RelojDelSistema, GeneradorCodigo, INotificador, IPasarelaPago, Reloj, EnviarCodigoVerificacion, VerificarCodigo (+4 more)

### Community 115 - "TransicionGuiPostgreSQLTest"
Cohesion: 0.15
Nodes (4): PuertoRecuperarContrasena, AppConPostgreSQLTest, RecuperarContrasenaDesdeLaGuiTest, TransicionGuiPostgreSQLTest

### Community 116 - "RepositorioPersonasJpa"
Cohesion: 0.10
Nodes (8): ErrorAccesoDatos, AccesoJpa, RepositorioParametrosJpa, RepositorioPersonasJpa, RepositorioRolesJpa, RepositorioUsuariosJpa, GuardarPerfilJpaTest, Matriz

### Community 117 - "UsuariosEnTransicion"
Cohesion: 0.18
Nodes (3): TokenSeguridadJpa, UsuariosEnTransicion, 4. Archivos (con R1 = a, R2 = a)

### Community 118 - "RepositoriosJpaTest"
Cohesion: 0.14
Nodes (5): AsignacionPermisoJpa, ModuloSistemaJpa, PermisoJpa, TipoIdentificacionJpa, RepositoriosJpaTest

### Community 121 - "Discrepancias del modelo"
Cohesion: 0.12
Nodes (17): Codificacion mixta UTF-8/cp1252 del .qea, Contrato (v9) vs modelo vigente (v15): inclusiones de ACC-005, Discrepancias del modelo, Solo 4 CU con DS obtenido de GUI Swing previa, dominio:EstadoResuelto sin atributos ni operaciones, 131 hallazgos detectados automaticamente por ea_export.py, RF-30 falta en la numeracion, RNF no estan en el .qea (Requerimientos_No_Funcionales.md) (+9 more)

### Community 122 - "Variante"
Cohesion: 0.29
Nodes (7): Variante, ACENTO, EXITO, FANTASMA, PELIGRO, PRIMARIO, SECUNDARIO

### Community 123 - "ADR-004 Los flujos de cada caso de uso salen de su diagrama de actividades"
Cohesion: 0.33
Nodes (5): ADR-004 Los flujos de cada caso de uso salen de su diagrama de actividades, Alternativas consideradas, Consecuencias, Contexto, Decisión

### Community 127 - "DS-ACC-006 Realizar Autenticación en Dos Pasos — especificación para la v16 (desde el código)"
Cohesion: 0.33
Nodes (6): Apertura y primer envío, Diferencias con DS-ACC-006 v15 y con el modelo estructural (decisión (b) → v16), DS-ACC-006 Realizar Autenticación en Dos Pasos — especificación para la v16 (desde el código), Formulario: `loop [mientras el diálogo modal esté visible]` con `alt` por la opción elegida, Líneas de vida, Mensajes

### Community 128 - "DS-ACC-005 Validar Datos — especificación para la v16 (desde el código)"
Cohesion: 0.40
Nodes (4): Diagrama (Mermaid, guía para dibujarlo en EA), DS-ACC-005 Validar Datos — especificación para la v16 (desde el código), Líneas de vida (de izquierda a derecha), Mensajes

### Community 129 - "Plan CU-ACC-004 Crear Perfil"
Cohesion: 0.33
Nodes (6): 1. Qué dice el modelo (resumen), 2. Decisiones que necesito antes de programar, 3. Archivos (con Q1 = a, Q2 = a), 4. Pruebas (una por rama del DA / fragmento del DS), 5. Orden de trabajo, Plan CU-ACC-004 Crear Perfil

### Community 130 - "trazabilidad/README.md"
Cohesion: 0.33
Nodes (4): Diferencias DS-ACC-005 ↔ código (propuesta (a) ajustar el código o (b) actualizar el DS en la v16), Matriz, Trazabilidad CU-ACC-005 Validar Datos, Matrices de trazabilidad por CU (ADR-006)

### Community 131 - "modelo-v16/README.md"
Cohesion: 0.33
Nodes (4): DS-ACC-004 Crear Perfil (`CrearPerfilPanel.confirmar`), DS-ACC-004 y DS-ACC-006 — cambios para la v16 (desde el código), DS-ACC-006 Realizar Autenticación en Dos Pasos (`VerificacionCorreoDialog`), Especificación de la v16 del modelo (diagramas de secuencia desde el código)

### Community 132 - "Principios SOLID"
Cohesion: 0.12
Nodes (7): Capa application, Capa domain, Capa infrastructure, Capa presentation, Composition root edu.udistrital.ChibchaWeb.App, Capas domain/application/infrastructure/presentation, Composition root edu.udistrital.ChibchaWeb.App

### Community 134 - "Tipo"
Cohesion: 0.40
Nodes (5): Tipo, ADVERTENCIA, ERROR, EXITO, INFO

### Community 135 - "CU-ACC-006.md"
Cohesion: 0.40
Nodes (3): Diferencias DS-ACC-006 v15 ↔ código, Matriz, Trazabilidad CU-ACC-006 Realizar Autenticación en Dos Pasos

### Community 137 - "DatosPerfil"
Cohesion: 0.30
Nodes (3): DatosPerfil, EnsambladorPersona, Candidata

### Community 138 - "objects"
Cohesion: 0.13
Nodes (5): ParametroSistema, CatalogoIncompleto, IRepositorioParametros, IniciarSesion, LectorParametros

### Community 139 - "MigrarDatosPanel.java"
Cohesion: 0.08
Nodes (9): PuertoMigracion, PanelAplicacion, PanelInicio, GestionMigracionPanel, MigrarDatosPanel, VerificarDatosPanel, HistorialCobrosPanel, ConsultarTicketsPanel (+1 more)

### Community 141 - "Modelo"
Cohesion: 0.17
Nodes (4): decodificar(), Modelo, RegistroIds, separar_codigo()

### Community 151 - "TokenSeguridad"
Cohesion: 0.12
Nodes (5): TipoToken, RECUPERACION_CREDENCIAL, VERIFICACION_CORREO, TokenSeguridad, TokenSeguridadTest

### Community 152 - "ADR-006 Trazabilidad CU → DA → DS → código: el diagrama de secuencia representa el código literalmente"
Cohesion: 0.33
Nodes (5): ADR-006 Trazabilidad CU → DA → DS → código: el diagrama de secuencia representa el código literalmente, Alternativas consideradas, Consecuencias, Contexto, Decisión

### Community 155 - "ArquitecturaCapasTest"
Cohesion: 0.12
Nodes (14): ArquitecturaCapasTest, Regla, ADR-005 Orden estricto de capas: GUI → Capa de Servicios → Modelo de dominio → Base de datos, Alternativas consideradas, Consecuencias, Contexto, Contraste del plan de CU-ACC-005 con esta regla, Correspondencia con los paquetes del modelo v15 (+6 more)

### Community 167 - "ADR-003 Reutilizar la interfaz Swing de chibchaweb-gui como capa de presentación"
Cohesion: 0.33
Nodes (5): ADR-003 Reutilizar la interfaz Swing de chibchaweb-gui como capa de presentación, Alternativas consideradas, Consecuencias, Contexto, Decisión

### Community 174 - "BandejaCorreoSimulada"
Cohesion: 0.25
Nodes (3): BandejaCorreoSimulada, CorreoSimulado, ErrorRed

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
- **231 isolated node(s):** `ENLACE_ENVIADO`, `CUENTA_NO_ENCONTRADA`, `CLAVE_ACTUALIZADA`, `ENLACE_NO_VALIDO`, `DATOS_NO_VALIDOS` (+226 more)
  These have ≤1 connection - possible missing edges or undocumented components. (Counts symbols only; 846 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **80 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `ADR-002 Identificadores de casos de uso y diagramas` connect `CLAUDE.md - ChibchaWeb` to `Matriz de trazabilidad`, `ea_export.py`?**
  _High betweenness centrality (0.096) - this node is a cross-community bridge._
- **What connects `ENLACE_ENVIADO`, `CUENTA_NO_ENCONTRADA`, `CLAVE_ACTUALIZADA` to the rest of the system?**
  _231 weakly-connected nodes found - possible documentation gaps or missing edges._
- **Should `Indice del modelo` be split into smaller, more focused modules?**
  _Cohesion score 0.11586452762923351 - nodes in this community are weakly interconnected._
- **Why does `Matriz de trazabilidad` connect `Matriz de trazabilidad` to `Indice del modelo`, `EntidadBase`, `CU-TCK-002 Generar Ticket`, `Actor Personal RR.HH.`, `CU-MIG-001 Gestionar Migracion de Datos`, `CLAUDE.md - ChibchaWeb`, `CU-EMP-002 Crear Perfil Empleado`, `Discrepancias del modelo`, `GrupoPermisos`?**
  _High betweenness centrality (0.091) - this node is a cross-community bridge._
- **Should `Clientes y Consultas` be split into smaller, more focused modules?**
  _Cohesion score 0.05323653962492438 - nodes in this community are weakly interconnected._

### Low-confidence Hints
_AMBIGUOUS edges — the extractor was unsure. Verify before acting on these._

- **What is the exact relationship between `Decision: Intentos fallidos < 3?` and `MAX_INTENTOS verificacion = 3`?**
  _Edge tagged AMBIGUOUS (relation: semantically_similar_to) - confidence is low._
- **What is the exact relationship between `RF-11 Clasificar distribuidor Basico o Premium segun cantidad de dominios` and `Decision: ventas activas <= 100 -> Basico, si no -> Premium`?**
  _Edge tagged AMBIGUOUS (relation: rationale_for) - confidence is low._
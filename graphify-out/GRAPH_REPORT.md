# Graph Report - ChibchaWeb  (2026-11-29)

## Corpus Check
- 115 files · ~72,811 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 9 file(s) not represented in the graph (top: (none) 2, .properties 2, .jsonl 1)

## Summary
- 833 nodes · 892 edges · 113 communities (87 shown, 26 thin omitted)
- Extraction: 98% EXTRACTED · 2% INFERRED · 0% AMBIGUOUS · INFERRED: 17 edges (avg confidence: 0.86)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `495835d3`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- ea_export.py
- indice.md
- CLAUDE.md — {{NOMBRE_DEL_PROYECTO}}
- Paquete: Acceso y Seguridad
- Modelo de dominio
- App
- Paquete: Clientes
- DA-ACC-001 Cargar Interfaz
- DA-ACC-002 Iniciar Sesion
- DA-ACC-003 Recuperar Contraseña
- DA-ACC-004 Crear Perfil
- DA-ACC-005 Validar Datos
- DA-ACC-006 Realizar Autenticacion en dos pasos
- DA-CLI-001 Gestionar Perfil Cliente
- DA-CLI-002 Modificar Perfil Cliente
- DA-CLI-003 Eliminar Perfil Cliente
- DA-CLI-004 Ordenar Eliminacion Perfil Cliente
- DA-CONS-001 Gestionar Consultas
- DA-CONS-002 Consultar Cliente
- DA-CONS-003 Consultar Distribuidor
- DA-CONS-004 Consultar Empleado
- DA-DIST-001 Gestionar Distribuidores y Comisiones
- DA-DIST-002 Crear Perfil Distribuidor
- DA-DIST-003 Modificar Perfil Distribuidor
- DA-DIST-004 Eliminar Perfil Distribuidor
- DA-DIST-005 Generar Cheque a Distribuidor
- DA-DIST-006 Calcular Comision de Distribuidor
- DA-DIST-007 Clasificar Distribuidor
- DA-DOM-001 Gestionar Dominios
- DA-DOM-002 Solicitar Registro de Dominio
- DA-DOM-003 Transferir Dominio Existente
- DA-EMP-001 Gestionar Empleado
- DA-EMP-002 Crear Perfil Empleado
- DA-EMP-003 Modificar Perfil Empleado
- DA-EMP-004 Eliminar Perfil Empleado
- DA-PAG-001 Gestionar Pagos Y Facturacion
- DA-PAG-002 Cargar Pago a Tarjeta de Credito
- DA-TCK-001 Gestionar Soporte Tecnico
- DA-TCK-003 Consultar Tickets
- DA-TCK-004 Escalar Ticket
- DA-TCK-005 Resolver Ticket
- CU-ACC-001 Cargar Interfaz
- CU-ACC-002 Iniciar Sesion
- CU-ACC-003 Recuperar Contraseña
- CU-ACC-004 Crear Perfil
- DA-TCK-002 Generar Ticket
- CU-ACC-006 Realizar Autenticacion en Dos Pasos
- CU-CLI-001 Gestionar Perfil Cliente
- CU-CLI-002 Modificar Perfil Cliente
- Índice del modelo
- CU-CLI-004 Ordenar Eliminacion Perfil Cliente
- CU-CONS-001 Gestionar Consultas
- CU-CONS-002 Consultar Cliente
- CU-CONS-003 Consultar Distribuidor
- CU-CONS-004 Consultar Empleado
- CU-DIST-001 Gestionar Distribuidores y Comisiones
- CU-DIST-002 Crear Perfil Distribuidor
- CU-DIST-003 Modificar Perfil Distribuidor
- CU-DIST-004 Eliminar Perfil Distribuidor
- CU-DIST-005 Generar Cheque a Distribuidor
- CU-DIST-006 Calcular Comision de Distribuidor
- CU-DIST-007 Clasificar Distribuidor
- CU-DOM-001 Gestionar Dominios
- CU-DOM-002 Solicitar Registro de Dominio
- CU-DOM-003 Transferir Dominio Existente
- CU-EMP-001 Gestionar Empleado
- CU-EMP-002 Crear Perfil Empleado
- CU-EMP-003 Modificar Perfil Empleado
- ADR-002 Identificadores de casos de uso y diagramas
- CU-MIG-001 Gestionar Migracion de Datos
- CU-MIG-002 Migrar Datos de Sistema Anterior
- CU-MIG-003 Verificar Datos Insertados
- CU-PAG-001 Gestionar Pagos Y Facturacion
- CU-PAG-002 Cargar Pago a Tarjeta de Credito
- CU-TCK-001 Gestionar Soporte Tecnico
- CU-TCK-002 Generar Ticket
- CU-TCK-003 Consultar Tickets
- CU-TCK-004 Escalar Ticket
- CU-TCK-005 Resolver Ticket
- Paquete: Distribuidores y Comisiones
- Paquete: Soporte Tecnico
- Paquete: Perfiles
- memory
- Discrepancias del modelo
- Paquete: Migracion de Datos
- Paquete: Dominios
- Paquete: Empleados
- trazabilidad.md

## God Nodes (most connected - your core abstractions)
1. `Exportador` - 22 edges
2. `limpiar()` - 15 edges
3. `CLAUDE.md — ChibchaWeb` - 14 edges
4. `Modelo de dominio` - 13 edges
5. `Paquete: Acceso y Seguridad` - 13 edges
6. `una_linea()` - 9 edges
7. `escribir()` - 9 edges
8. `Modelo` - 9 edges
9. `Paquete: Clientes` - 9 edges
10. `celda()` - 8 edges

## Surprising Connections (you probably didn't know these)
- `4.1 Capas y regla de dependencia` --references--> `App`  [INFERRED]
  CLAUDE.md → app/src/main/java/edu/udistrital/ChibchaWeb/App.java
- `Decisión` --references--> `App`  [INFERRED]
  docs/adr/ADR-001-stack-y-arquitectura.md → app/src/main/java/edu/udistrital/ChibchaWeb/App.java

## Import Cycles
- None detected.

## Communities (113 total, 26 thin omitted)

### Community 0 - "ea_export.py"
Cohesion: 0.09
Nodes (13): celda(), decodificar(), escribir(), Exportador, fragmentos_de(), limpiar(), main(), mermaid_texto() (+5 more)

### Community 1 - "indice.md"
Cohesion: 0.04
Nodes (38): CU-ACC-005 Validar Datos, Descripción, Flujos, Postcondiciones, Precondiciones, Relaciones, Requisitos relacionados, CU-CLI-003 Eliminar Perfil Cliente (+30 more)

### Community 2 - "CLAUDE.md — {{NOMBRE_DEL_PROYECTO}}"
Cohesion: 0.07
Nodes (29): 10. Decisiones de arquitectura (ADR), 11. Memoria y grafo de conocimiento, 12. Comunicación conmigo, 1. Contexto del proyecto, 2. Fuente de verdad, 3. Convención de identificadores, 5.1 SRP — Responsabilidad única, 5.2 OCP — Abierto/cerrado (+21 more)

### Community 3 - "Paquete: Acceso y Seguridad"
Cohesion: 0.15
Nodes (13): AlcancePermiso (Enumeration), AsignacionPermiso («persistent»), EstadoCuenta (Enumeration), GrupoPermisos («persistent»), ModuloSistema («persistent»), Paquete: Acceso y Seguridad, ParametroSistema («persistent»), Permiso («persistent», abstracta) (+5 more)

### Community 4 - "Modelo de dominio"
Cohesion: 0.20
Nodes (9): Cargo («persistent»), CatalogoBase (abstracta), Diagrama de clases, EntidadBase (abstracta), EstadoCargo (Enumeration), Modelo de dominio, Paquete: Comun, Paquete: Pagos y Facturacion (+1 more)

### Community 5 - "App"
Cohesion: 0.12
Nodes (11): App, AppTest, 4.1 Capas y regla de dependencia, 4.2 Estructura de carpetas, 4.3 De UML a código, 4. Arquitectura limpia, ADR-001 Stack tecnológico y arquitectura limpia, Alternativas consideradas (+3 more)

### Community 6 - "Paquete: Clientes"
Cohesion: 0.22
Nodes (9): Cliente («persistent»), Dominio («persistent»), EstadoSolicitudEliminacion (Enumeration), Paquete: Clientes, PeriodoPago («persistent»), PlanHosting («persistent»), SitioWeb («persistent»), SolicitudEliminacion («persistent») (+1 more)

### Community 7 - "DA-ACC-001 Cargar Interfaz"
Cohesion: 0.25
Nodes (7): Carriles, DA-ACC-001 Cargar Interfaz, Decisiones, Diagrama, Flujos, Fork / Join, Nodos

### Community 8 - "DA-ACC-002 Iniciar Sesion"
Cohesion: 0.25
Nodes (7): Carriles, DA-ACC-002 Iniciar Sesion, Decisiones, Diagrama, Flujos, Fork / Join, Nodos

### Community 9 - "DA-ACC-003 Recuperar Contraseña"
Cohesion: 0.25
Nodes (7): Carriles, DA-ACC-003 Recuperar Contraseña, Decisiones, Diagrama, Flujos, Fork / Join, Nodos

### Community 10 - "DA-ACC-004 Crear Perfil"
Cohesion: 0.25
Nodes (7): Carriles, DA-ACC-004 Crear Perfil, Decisiones, Diagrama, Flujos, Fork / Join, Nodos

### Community 11 - "DA-ACC-005 Validar Datos"
Cohesion: 0.25
Nodes (7): Carriles, DA-ACC-005 Validar Datos, Decisiones, Diagrama, Flujos, Fork / Join, Nodos

### Community 12 - "DA-ACC-006 Realizar Autenticacion en dos pasos"
Cohesion: 0.25
Nodes (7): Carriles, DA-ACC-006 Realizar Autenticacion en dos pasos, Decisiones, Diagrama, Flujos, Fork / Join, Nodos

### Community 13 - "DA-CLI-001 Gestionar Perfil Cliente"
Cohesion: 0.25
Nodes (7): Carriles, DA-CLI-001 Gestionar Perfil Cliente, Decisiones, Diagrama, Flujos, Fork / Join, Nodos

### Community 14 - "DA-CLI-002 Modificar Perfil Cliente"
Cohesion: 0.25
Nodes (7): Carriles, DA-CLI-002 Modificar Perfil Cliente, Decisiones, Diagrama, Flujos, Fork / Join, Nodos

### Community 15 - "DA-CLI-003 Eliminar Perfil Cliente"
Cohesion: 0.25
Nodes (7): Carriles, DA-CLI-003 Eliminar Perfil Cliente, Decisiones, Diagrama, Flujos, Fork / Join, Nodos

### Community 16 - "DA-CLI-004 Ordenar Eliminacion Perfil Cliente"
Cohesion: 0.25
Nodes (7): Carriles, DA-CLI-004 Ordenar Eliminacion Perfil Cliente, Decisiones, Diagrama, Flujos, Fork / Join, Nodos

### Community 17 - "DA-CONS-001 Gestionar Consultas"
Cohesion: 0.25
Nodes (7): Carriles, DA-CONS-001 Gestionar Consultas, Decisiones, Diagrama, Flujos, Fork / Join, Nodos

### Community 18 - "DA-CONS-002 Consultar Cliente"
Cohesion: 0.25
Nodes (7): Carriles, DA-CONS-002 Consultar Cliente, Decisiones, Diagrama, Flujos, Fork / Join, Nodos

### Community 19 - "DA-CONS-003 Consultar Distribuidor"
Cohesion: 0.25
Nodes (7): Carriles, DA-CONS-003 Consultar Distribuidor, Decisiones, Diagrama, Flujos, Fork / Join, Nodos

### Community 20 - "DA-CONS-004 Consultar Empleado"
Cohesion: 0.25
Nodes (7): Carriles, DA-CONS-004 Consultar Empleado, Decisiones, Diagrama, Flujos, Fork / Join, Nodos

### Community 21 - "DA-DIST-001 Gestionar Distribuidores y Comisiones"
Cohesion: 0.25
Nodes (7): Carriles, DA-DIST-001 Gestionar Distribuidores y Comisiones, Decisiones, Diagrama, Flujos, Fork / Join, Nodos

### Community 22 - "DA-DIST-002 Crear Perfil Distribuidor"
Cohesion: 0.25
Nodes (7): Carriles, DA-DIST-002 Crear Perfil Distribuidor, Decisiones, Diagrama, Flujos, Fork / Join, Nodos

### Community 23 - "DA-DIST-003 Modificar Perfil Distribuidor"
Cohesion: 0.25
Nodes (7): Carriles, DA-DIST-003 Modificar Perfil Distribuidor, Decisiones, Diagrama, Flujos, Fork / Join, Nodos

### Community 24 - "DA-DIST-004 Eliminar Perfil Distribuidor"
Cohesion: 0.25
Nodes (7): Carriles, DA-DIST-004 Eliminar Perfil Distribuidor, Decisiones, Diagrama, Flujos, Fork / Join, Nodos

### Community 25 - "DA-DIST-005 Generar Cheque a Distribuidor"
Cohesion: 0.25
Nodes (7): Carriles, DA-DIST-005 Generar Cheque a Distribuidor, Decisiones, Diagrama, Flujos, Fork / Join, Nodos

### Community 26 - "DA-DIST-006 Calcular Comision de Distribuidor"
Cohesion: 0.25
Nodes (7): Carriles, DA-DIST-006 Calcular Comision de Distribuidor, Decisiones, Diagrama, Flujos, Fork / Join, Nodos

### Community 27 - "DA-DIST-007 Clasificar Distribuidor"
Cohesion: 0.25
Nodes (7): Carriles, DA-DIST-007 Clasificar Distribuidor, Decisiones, Diagrama, Flujos, Fork / Join, Nodos

### Community 28 - "DA-DOM-001 Gestionar Dominios"
Cohesion: 0.25
Nodes (7): Carriles, DA-DOM-001 Gestionar Dominios, Decisiones, Diagrama, Flujos, Fork / Join, Nodos

### Community 29 - "DA-DOM-002 Solicitar Registro de Dominio"
Cohesion: 0.25
Nodes (7): Carriles, DA-DOM-002 Solicitar Registro de Dominio, Decisiones, Diagrama, Flujos, Fork / Join, Nodos

### Community 30 - "DA-DOM-003 Transferir Dominio Existente"
Cohesion: 0.25
Nodes (7): Carriles, DA-DOM-003 Transferir Dominio Existente, Decisiones, Diagrama, Flujos, Fork / Join, Nodos

### Community 31 - "DA-EMP-001 Gestionar Empleado"
Cohesion: 0.25
Nodes (7): Carriles, DA-EMP-001 Gestionar Empleado, Decisiones, Diagrama, Flujos, Fork / Join, Nodos

### Community 32 - "DA-EMP-002 Crear Perfil Empleado"
Cohesion: 0.25
Nodes (7): Carriles, DA-EMP-002 Crear Perfil Empleado, Decisiones, Diagrama, Flujos, Fork / Join, Nodos

### Community 33 - "DA-EMP-003 Modificar Perfil Empleado"
Cohesion: 0.25
Nodes (7): Carriles, DA-EMP-003 Modificar Perfil Empleado, Decisiones, Diagrama, Flujos, Fork / Join, Nodos

### Community 34 - "DA-EMP-004 Eliminar Perfil Empleado"
Cohesion: 0.25
Nodes (7): Carriles, DA-EMP-004 Eliminar Perfil Empleado, Decisiones, Diagrama, Flujos, Fork / Join, Nodos

### Community 35 - "DA-PAG-001 Gestionar Pagos Y Facturacion"
Cohesion: 0.25
Nodes (7): Carriles, DA-PAG-001 Gestionar Pagos Y Facturacion, Decisiones, Diagrama, Flujos, Fork / Join, Nodos

### Community 36 - "DA-PAG-002 Cargar Pago a Tarjeta de Credito"
Cohesion: 0.25
Nodes (7): Carriles, DA-PAG-002 Cargar Pago a Tarjeta de Credito, Decisiones, Diagrama, Flujos, Fork / Join, Nodos

### Community 37 - "DA-TCK-001 Gestionar Soporte Tecnico"
Cohesion: 0.25
Nodes (7): Carriles, DA-TCK-001 Gestionar Soporte Tecnico, Decisiones, Diagrama, Flujos, Fork / Join, Nodos

### Community 38 - "DA-TCK-003 Consultar Tickets"
Cohesion: 0.25
Nodes (7): Carriles, DA-TCK-003 Consultar Tickets, Decisiones, Diagrama, Flujos, Fork / Join, Nodos

### Community 39 - "DA-TCK-004 Escalar Ticket"
Cohesion: 0.25
Nodes (7): Carriles, DA-TCK-004 Escalar Ticket, Decisiones, Diagrama, Flujos, Fork / Join, Nodos

### Community 40 - "DA-TCK-005 Resolver Ticket"
Cohesion: 0.25
Nodes (7): Carriles, DA-TCK-005 Resolver Ticket, Decisiones, Diagrama, Flujos, Fork / Join, Nodos

### Community 41 - "CU-ACC-001 Cargar Interfaz"
Cohesion: 0.25
Nodes (7): CU-ACC-001 Cargar Interfaz, Descripción, Flujos, Postcondiciones, Precondiciones, Relaciones, Requisitos relacionados

### Community 42 - "CU-ACC-002 Iniciar Sesion"
Cohesion: 0.25
Nodes (7): CU-ACC-002 Iniciar Sesion, Descripción, Flujos, Postcondiciones, Precondiciones, Relaciones, Requisitos relacionados

### Community 43 - "CU-ACC-003 Recuperar Contraseña"
Cohesion: 0.25
Nodes (7): CU-ACC-003 Recuperar Contraseña, Descripción, Flujos, Postcondiciones, Precondiciones, Relaciones, Requisitos relacionados

### Community 44 - "CU-ACC-004 Crear Perfil"
Cohesion: 0.25
Nodes (7): CU-ACC-004 Crear Perfil, Descripción, Flujos, Postcondiciones, Precondiciones, Relaciones, Requisitos relacionados

### Community 45 - "DA-TCK-002 Generar Ticket"
Cohesion: 0.25
Nodes (7): Carriles, DA-TCK-002 Generar Ticket, Decisiones, Diagrama, Flujos, Fork / Join, Nodos

### Community 46 - "CU-ACC-006 Realizar Autenticacion en Dos Pasos"
Cohesion: 0.25
Nodes (7): CU-ACC-006 Realizar Autenticacion en Dos Pasos, Descripción, Flujos, Postcondiciones, Precondiciones, Relaciones, Requisitos relacionados

### Community 47 - "CU-CLI-001 Gestionar Perfil Cliente"
Cohesion: 0.25
Nodes (7): CU-CLI-001 Gestionar Perfil Cliente, Descripción, Flujos, Postcondiciones, Precondiciones, Relaciones, Requisitos relacionados

### Community 48 - "CU-CLI-002 Modificar Perfil Cliente"
Cohesion: 0.25
Nodes (7): CU-CLI-002 Modificar Perfil Cliente, Descripción, Flujos, Postcondiciones, Precondiciones, Relaciones, Requisitos relacionados

### Community 49 - "Índice del modelo"
Cohesion: 0.29
Nodes (7): Actores, Casos de uso, Clases del dominio, Diagramas de actividades, Diagramas de secuencia, Requisitos, Índice del modelo

### Community 50 - "CU-CLI-004 Ordenar Eliminacion Perfil Cliente"
Cohesion: 0.25
Nodes (7): CU-CLI-004 Ordenar Eliminacion Perfil Cliente, Descripción, Flujos, Postcondiciones, Precondiciones, Relaciones, Requisitos relacionados

### Community 51 - "CU-CONS-001 Gestionar Consultas"
Cohesion: 0.25
Nodes (7): CU-CONS-001 Gestionar Consultas, Descripción, Flujos, Postcondiciones, Precondiciones, Relaciones, Requisitos relacionados

### Community 52 - "CU-CONS-002 Consultar Cliente"
Cohesion: 0.25
Nodes (7): CU-CONS-002 Consultar Cliente, Descripción, Flujos, Postcondiciones, Precondiciones, Relaciones, Requisitos relacionados

### Community 53 - "CU-CONS-003 Consultar Distribuidor"
Cohesion: 0.25
Nodes (7): CU-CONS-003 Consultar Distribuidor, Descripción, Flujos, Postcondiciones, Precondiciones, Relaciones, Requisitos relacionados

### Community 54 - "CU-CONS-004 Consultar Empleado"
Cohesion: 0.25
Nodes (7): CU-CONS-004 Consultar Empleado, Descripción, Flujos, Postcondiciones, Precondiciones, Relaciones, Requisitos relacionados

### Community 55 - "CU-DIST-001 Gestionar Distribuidores y Comisiones"
Cohesion: 0.25
Nodes (7): CU-DIST-001 Gestionar Distribuidores y Comisiones, Descripción, Flujos, Postcondiciones, Precondiciones, Relaciones, Requisitos relacionados

### Community 56 - "CU-DIST-002 Crear Perfil Distribuidor"
Cohesion: 0.25
Nodes (7): CU-DIST-002 Crear Perfil Distribuidor, Descripción, Flujos, Postcondiciones, Precondiciones, Relaciones, Requisitos relacionados

### Community 57 - "CU-DIST-003 Modificar Perfil Distribuidor"
Cohesion: 0.25
Nodes (7): CU-DIST-003 Modificar Perfil Distribuidor, Descripción, Flujos, Postcondiciones, Precondiciones, Relaciones, Requisitos relacionados

### Community 58 - "CU-DIST-004 Eliminar Perfil Distribuidor"
Cohesion: 0.25
Nodes (7): CU-DIST-004 Eliminar Perfil Distribuidor, Descripción, Flujos, Postcondiciones, Precondiciones, Relaciones, Requisitos relacionados

### Community 59 - "CU-DIST-005 Generar Cheque a Distribuidor"
Cohesion: 0.25
Nodes (7): CU-DIST-005 Generar Cheque a Distribuidor, Descripción, Flujos, Postcondiciones, Precondiciones, Relaciones, Requisitos relacionados

### Community 60 - "CU-DIST-006 Calcular Comision de Distribuidor"
Cohesion: 0.25
Nodes (7): CU-DIST-006 Calcular Comision de Distribuidor, Descripción, Flujos, Postcondiciones, Precondiciones, Relaciones, Requisitos relacionados

### Community 61 - "CU-DIST-007 Clasificar Distribuidor"
Cohesion: 0.25
Nodes (7): CU-DIST-007 Clasificar Distribuidor, Descripción, Flujos, Postcondiciones, Precondiciones, Relaciones, Requisitos relacionados

### Community 62 - "CU-DOM-001 Gestionar Dominios"
Cohesion: 0.25
Nodes (7): CU-DOM-001 Gestionar Dominios, Descripción, Flujos, Postcondiciones, Precondiciones, Relaciones, Requisitos relacionados

### Community 63 - "CU-DOM-002 Solicitar Registro de Dominio"
Cohesion: 0.25
Nodes (7): CU-DOM-002 Solicitar Registro de Dominio, Descripción, Flujos, Postcondiciones, Precondiciones, Relaciones, Requisitos relacionados

### Community 64 - "CU-DOM-003 Transferir Dominio Existente"
Cohesion: 0.25
Nodes (7): CU-DOM-003 Transferir Dominio Existente, Descripción, Flujos, Postcondiciones, Precondiciones, Relaciones, Requisitos relacionados

### Community 65 - "CU-EMP-001 Gestionar Empleado"
Cohesion: 0.25
Nodes (7): CU-EMP-001 Gestionar Empleado, Descripción, Flujos, Postcondiciones, Precondiciones, Relaciones, Requisitos relacionados

### Community 66 - "CU-EMP-002 Crear Perfil Empleado"
Cohesion: 0.25
Nodes (7): CU-EMP-002 Crear Perfil Empleado, Descripción, Flujos, Postcondiciones, Precondiciones, Relaciones, Requisitos relacionados

### Community 67 - "CU-EMP-003 Modificar Perfil Empleado"
Cohesion: 0.25
Nodes (7): CU-EMP-003 Modificar Perfil Empleado, Descripción, Flujos, Postcondiciones, Precondiciones, Relaciones, Requisitos relacionados

### Community 68 - "ADR-002 Identificadores de casos de uso y diagramas"
Cohesion: 0.33
Nodes (5): ADR-002 Identificadores de casos de uso y diagramas, Alternativas consideradas, Consecuencias, Contexto, Decisión

### Community 69 - "CU-MIG-001 Gestionar Migracion de Datos"
Cohesion: 0.25
Nodes (7): CU-MIG-001 Gestionar Migracion de Datos, Descripción, Flujos, Postcondiciones, Precondiciones, Relaciones, Requisitos relacionados

### Community 70 - "CU-MIG-002 Migrar Datos de Sistema Anterior"
Cohesion: 0.25
Nodes (7): CU-MIG-002 Migrar Datos de Sistema Anterior, Descripción, Flujos, Postcondiciones, Precondiciones, Relaciones, Requisitos relacionados

### Community 71 - "CU-MIG-003 Verificar Datos Insertados"
Cohesion: 0.25
Nodes (7): CU-MIG-003 Verificar Datos Insertados, Descripción, Flujos, Postcondiciones, Precondiciones, Relaciones, Requisitos relacionados

### Community 72 - "CU-PAG-001 Gestionar Pagos Y Facturacion"
Cohesion: 0.25
Nodes (7): CU-PAG-001 Gestionar Pagos Y Facturacion, Descripción, Flujos, Postcondiciones, Precondiciones, Relaciones, Requisitos relacionados

### Community 73 - "CU-PAG-002 Cargar Pago a Tarjeta de Credito"
Cohesion: 0.25
Nodes (7): CU-PAG-002 Cargar Pago a Tarjeta de Credito, Descripción, Flujos, Postcondiciones, Precondiciones, Relaciones, Requisitos relacionados

### Community 74 - "CU-TCK-001 Gestionar Soporte Tecnico"
Cohesion: 0.25
Nodes (7): CU-TCK-001 Gestionar Soporte Tecnico, Descripción, Flujos, Postcondiciones, Precondiciones, Relaciones, Requisitos relacionados

### Community 75 - "CU-TCK-002 Generar Ticket"
Cohesion: 0.25
Nodes (7): CU-TCK-002 Generar Ticket, Descripción, Flujos, Postcondiciones, Precondiciones, Relaciones, Requisitos relacionados

### Community 76 - "CU-TCK-003 Consultar Tickets"
Cohesion: 0.25
Nodes (7): CU-TCK-003 Consultar Tickets, Descripción, Flujos, Postcondiciones, Precondiciones, Relaciones, Requisitos relacionados

### Community 77 - "CU-TCK-004 Escalar Ticket"
Cohesion: 0.25
Nodes (7): CU-TCK-004 Escalar Ticket, Descripción, Flujos, Postcondiciones, Precondiciones, Relaciones, Requisitos relacionados

### Community 78 - "CU-TCK-005 Resolver Ticket"
Cohesion: 0.25
Nodes (7): CU-TCK-005 Resolver Ticket, Descripción, Flujos, Postcondiciones, Precondiciones, Relaciones, Requisitos relacionados

### Community 79 - "Paquete: Distribuidores y Comisiones"
Cohesion: 0.25
Nodes (8): CategoriaDistribuidor («persistent»), ChequeComision («persistent»), Distribuidor («persistent»), EstadoVenta (Enumeration), IteradorVentas (Interface), IteradorVentasPorEstado, Paquete: Distribuidores y Comisiones, Venta («persistent»)

### Community 80 - "Paquete: Soporte Tecnico"
Cohesion: 0.25
Nodes (8): EstadoEnAtencion, EstadoNoResuelto, EstadoPendiente, EstadoResuelto, EstadoTicket (abstracta), NivelSoporte («persistent»), Paquete: Soporte Tecnico, Ticket («persistent»)

### Community 81 - "Paquete: Perfiles"
Cohesion: 0.29
Nodes (7): Direccion (DataType), FranquiciaTarjeta («persistent»), Pagador («persistent», abstracta), Paquete: Perfiles, Persona («persistent», abstracta), TarjetaCredito («persistent»), TipoIdentificacion («persistent»)

### Community 82 - "memory"
Cohesion: 0.33
Nodes (6): EA_QEA_PATH, MEMORY_FILE_PATH, npx, enterprise-architect, memory, @modelcontextprotocol/server-memory

### Community 83 - "Discrepancias del modelo"
Cohesion: 0.50
Nodes (3): Detectadas automáticamente, Discrepancias del modelo, Registro manual

### Community 84 - "Paquete: Migracion de Datos"
Cohesion: 0.50
Nodes (4): EstadoMigracion (Enumeration), LoteMigracion («persistent»), Paquete: Migracion de Datos, RegistroMigrado («persistent»)

### Community 85 - "Paquete: Dominios"
Cohesion: 0.50
Nodes (4): EstadoSolicitudDominio (Enumeration), OpcionDominio («persistent»), Paquete: Dominios, SolicitudDominio («persistent»)

### Community 87 - "Paquete: Empleados"
Cohesion: 0.67
Nodes (3): AreaEmpleado («persistent»), Empleado («persistent»), Paquete: Empleados

## Knowledge Gaps
- **3 isolated node(s):** `EA_QEA_PATH`, `@modelcontextprotocol/server-memory`, `MEMORY_FILE_PATH`
  These have ≤1 connection - possible missing edges or undocumented components. (Counts symbols only; 590 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **26 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Modelo de dominio` connect `Modelo de dominio` to `Paquete: Acceso y Seguridad`, `Paquete: Clientes`, `Paquete: Distribuidores y Comisiones`, `Paquete: Soporte Tecnico`, `Paquete: Perfiles`, `Paquete: Migracion de Datos`, `Paquete: Dominios`, `Paquete: Empleados`?**
  _High betweenness centrality (0.119) - this node is a cross-community bridge._
- **What connects `EA_QEA_PATH`, `@modelcontextprotocol/server-memory`, `MEMORY_FILE_PATH` to the rest of the system?**
  _3 weakly-connected nodes found - possible documentation gaps or missing edges._
- **Should `ea_export.py` be split into smaller, more focused modules?**
  _Cohesion score 0.0852994555353902 - nodes in this community are weakly interconnected._
- **Why does `Paquete: Acceso y Seguridad` connect `Paquete: Acceso y Seguridad` to `Modelo de dominio`?**
  _High betweenness centrality (0.023) - this node is a cross-community bridge._
- **Should `indice.md` be split into smaller, more focused modules?**
  _Cohesion score 0.043478260869565216 - nodes in this community are weakly interconnected._
- **Why does `Paquete: Clientes` connect `Paquete: Clientes` to `Modelo de dominio`?**
  _High betweenness centrality (0.016) - this node is a cross-community bridge._
- **Should `CLAUDE.md — {{NOMBRE_DEL_PROYECTO}}` be split into smaller, more focused modules?**
  _Cohesion score 0.06666666666666667 - nodes in this community are weakly interconnected._
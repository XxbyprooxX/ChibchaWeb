# Matrices de trazabilidad por CU (ADR-006)

Cada archivo enlaza paso del DA → mensaje del DS → clase.método → test, y lista las diferencias entre el DS
(v15, obtenido de la GUI heredada) y el código por capas (ADR-005) con su propuesta (a) ajustar el código o (b)
actualizar el DS en la v16.

| CU | Matriz | Diferencias abiertas |
|---|---|---|
| CU-ACC-005 Validar Datos | [CU-ACC-005.md](CU-ACC-005.md) | D1–D11 (D6 y D8 admiten (a)) |
| CU-ACC-002 Iniciar Sesión (código = DS v16) | [CU-ACC-002.md](CU-ACC-002.md) | E1–E9 (todas (b)) |
| CU-ACC-006 Realizar Autenticación en Dos Pasos (código = DS v16) | [CU-ACC-006.md](CU-ACC-006.md) | F1–F8 (todas (b); P1 = A, P2 = a; F7 ajusta el código al DA) |
| CU-ACC-004 Crear Perfil (código = DS v16) | [CU-ACC-004.md](CU-ACC-004.md) | G1–G7 (todas (b); Q1 = a, Q2 = a) |
| CU-EMP-001 Gestionar Empleado (sin DS) | [CU-EMP-001.md](CU-EMP-001.md) | — |
| CU-EMP-002 Crear Perfil Empleado (sin DS) | [CU-EMP-002.md](CU-EMP-002.md) | W1–W2 |
| CU-EMP-003 Modificar Perfil Empleado (sin DS) | [CU-EMP-003.md](CU-EMP-003.md) | X1–X3 (V1 = a) |
| CU-EMP-004 Eliminar Perfil Empleado (sin DS) | [CU-EMP-004.md](CU-EMP-004.md) | Y1–Y2 (V3 = a, V4 = a) |
| CU-CLI-001 Gestionar Perfil Cliente (sin DS) | [CU-CLI-001.md](CU-CLI-001.md) | M1 |
| CU-CLI-002 Modificar Perfil Cliente (sin DS) | [CU-CLI-002.md](CU-CLI-002.md) | N1–N3 (U1 = a) |
| CU-CLI-003 Eliminar Perfil Cliente (sin DS) | [CU-CLI-003.md](CU-CLI-003.md) | L1–L3 (U3 = a, U5 = a) |
| CU-CLI-004 Ordenar Eliminación de Perfil (sin DS) | [CU-CLI-004.md](CU-CLI-004.md) | K1–K3 (U4 = a) |
| CU-ACC-001 Cargar Interfaz (sin DS: DA → dominio → código) | [CU-ACC-001.md](CU-ACC-001.md) | J1–J2 (S1 = a, S2 = a; J1 → v16) |
| CU-ACC-003 Recuperar Contraseña (sin DS: DA → dominio → código) | [CU-ACC-003.md](CU-ACC-003.md) | H1–H4 (R1 = a, R2 = a; H1 y H3 → v16, H2 por confirmar) |
| CU-DIST-001 Gestionar Distribuidores y Comisiones (sin DS) | [CU-DIST-001.md](CU-DIST-001.md) | — (T5) |
| CU-DIST-002 Crear Perfil Distribuidor (sin DS) | [CU-DIST-002.md](CU-DIST-002.md) | Z1–Z2 |
| CU-DIST-003 Modificar Perfil Distribuidor (sin DS) | [CU-DIST-003.md](CU-DIST-003.md) | AA1–AA2 (T1 = a) |
| CU-DIST-004 Eliminar Perfil Distribuidor (sin DS) | [CU-DIST-004.md](CU-DIST-004.md) | AB1 (T4 = a) |
| CU-CONS-001 Gestionar Consultas (sin DS) | [CU-CONS-001.md](CU-CONS-001.md) | — |
| CU-CONS-002 Consultar Cliente (sin DS) | [CU-CONS-002.md](CU-CONS-002.md) | AC1–AC3 (R1–R4) |
| CU-CONS-003 Consultar Distribuidor (sin DS) | [CU-CONS-003.md](CU-CONS-003.md) | AC1 |
| CU-CONS-004 Consultar Empleado (sin DS) | [CU-CONS-004.md](CU-CONS-004.md) | AC1 |
| CU-DOM-001 Gestionar Dominios (sin DS) | [CU-DOM-001.md](CU-DOM-001.md) | AD1 |
| CU-DOM-002 Solicitar Registro de Dominio (sin DS) | [CU-DOM-002.md](CU-DOM-002.md) | AD2–AD5 (S1–S5) |
| CU-PAG-001 Gestionar Pagos y Facturación (sin DS) | [CU-PAG-001.md](CU-PAG-001.md) | AP1 |
| CU-PAG-002 Cargar Pago a Tarjeta de Crédito (sin DS) | [CU-PAG-002.md](CU-PAG-002.md) | AP2–AP5 (G1–G5) |
| CU-TCK-001 Gestionar Soporte Técnico (sin DS) | [CU-TCK-001.md](CU-TCK-001.md) | — |
| CU-TCK-002 Generar Ticket (sin DS) | [CU-TCK-002.md](CU-TCK-002.md) | AT1–AT2 (K4, K5) |
| CU-TCK-003 Consultar Tickets (sin DS) | [CU-TCK-003.md](CU-TCK-003.md) | AT3 (K4) |
| CU-TCK-004 Escalar Ticket (sin DS) | [CU-TCK-004.md](CU-TCK-004.md) | AT4 (K3) |
| CU-TCK-005 Resolver Ticket (sin DS) | [CU-TCK-005.md](CU-TCK-005.md) | AT5–AT6 (K1, K2, K7) |

La matriz general de estado sigue en [`../trazabilidad.md`](../trazabilidad.md).

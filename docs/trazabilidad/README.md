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

La matriz general de estado sigue en [`../trazabilidad.md`](../trazabilidad.md).

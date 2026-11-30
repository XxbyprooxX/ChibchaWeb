# Matrices de trazabilidad por CU (ADR-006)

Cada archivo enlaza paso del DA → mensaje del DS → clase.método → test, y lista las diferencias entre el DS
(v15, obtenido de la GUI heredada) y el código por capas (ADR-005) con su propuesta (a) ajustar el código o (b)
actualizar el DS en la v16.

| CU | Matriz | Diferencias abiertas |
|---|---|---|
| CU-ACC-005 Validar Datos | [CU-ACC-005.md](CU-ACC-005.md) | D1–D11 (D6 y D8 admiten (a)) |
| CU-ACC-002 Iniciar Sesión (código = DS v16) | [CU-ACC-002.md](CU-ACC-002.md) | E1–E9 (todas (b)) |

La matriz general de estado sigue en [`../trazabilidad.md`](../trazabilidad.md).

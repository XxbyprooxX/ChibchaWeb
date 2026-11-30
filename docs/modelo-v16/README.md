# Especificación de la v16 del modelo (diagramas de secuencia desde el código)

Por ADR-006 cada diagrama de secuencia debe representar el código literalmente. Estas especificaciones salen del
código por capas (ADR-005) y sirven para que el equipo dibuje los DS de la v16 en Enterprise Architect. **No se
modifica el `.qea`**: se actualiza a mano en EA y después se regenera `docs/modelo/` con `scripts/ea_export.py`.

Están aquí, y no en `docs/modelo/v16/`, porque `docs/modelo/` es la exportación del `.qea` y CLAUDE.md prohíbe
editarla a mano.

| DS | Archivo | Estado del código |
|---|---|---|
| DS-ACC-005 Validar Datos | [DS-ACC-005-Validar-Datos.md](DS-ACC-005-Validar-Datos.md) | implementado (CU-ACC-005) |
| DS-ACC-002 Iniciar Sesión | [DS-ACC-002-Iniciar-Sesion.md](DS-ACC-002-Iniciar-Sesion.md) | implementado (CU-ACC-002) |
| DS-ACC-006 Realizar Autenticación en Dos Pasos | [DS-ACC-006-Realizar-Autenticacion-en-Dos-Pasos.md](DS-ACC-006-Realizar-Autenticacion-en-Dos-Pasos.md) | implementado (CU-ACC-006) |
| DS-ACC-004 | [DS-ACC-004-y-ACC-006-cambios.md](DS-ACC-004-y-ACC-006-cambios.md) | solo los mensajes que ya cambiaron (ACC-004 aún simulado); la parte de ACC-006 la reemplaza su DS v16 completo |

Pasos al dibujar la v16: crear las líneas de vida con la clase del modelo estructural indicada, los mensajes con el
nombre exacto de la operación y los fragmentos indicados; luego exportar y confirmar con las matrices de
`docs/trazabilidad/` que no quedan diferencias.

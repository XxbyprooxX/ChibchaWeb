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
| DS-ACC-004 Crear Perfil | [DS-ACC-004-Crear-Perfil.md](DS-ACC-004-Crear-Perfil.md) | implementado (CU-ACC-004) |
| (historia) | [DS-ACC-004-y-ACC-006-cambios.md](DS-ACC-004-y-ACC-006-cambios.md) | cambios de la fase 2; reemplazado por los DS v16 completos |

Pasos al dibujar la v16: crear las líneas de vida con la clase del modelo estructural indicada, los mensajes con el
nombre exacto de la operación y los fragmentos indicados; luego exportar y confirmar con las matrices de
`docs/trazabilidad/` que no quedan diferencias.

## Archivo `.qea` v16 (2026-12-01)

`docs/modelo/fuente/Nuevo_Modelado_and-CL_01_12_2026_v16.qea` es una copia de la v15 sincronizada con el programa
actual. La v15 no se modifica (el script se niega a escribir sobre ella).

- **Qué cambia:** solo lo que está desarrollado en el código: clases, atributos (tipo y multiplicidad), operaciones
  con parámetros, literales, herencia y asociaciones del paquete `modelo.dominio` se agregan o se ajustan para que
  coincidan con el código, y los DA de los CU implementados tienen las ramas que el código implementa y no estaban
  dibujadas. Lista completa: [CAMBIOS-v16.md](CAMBIOS-v16.md).
- **Qué se conserva sin tocar:** nada de la v15 se borra. Lo que no está en el contrato (DIST-005…007, DOM-003,
  MIG-001…003) o no se desarrolló en el código queda exactamente como en la v15; se lista en la sección «Se conserva
  de la v15 sin código» de CAMBIOS-v16.md.
- **Qué no cambia:** los diagramas de secuencia; sus especificaciones siguen en esta carpeta.
- **Exportación:** `modelo/` es la exportación de la v16 con `scripts/ea_export.py` (mismos IDs que `docs/modelo/`).
  `ModeloEstructuralTest` y `ConformidadDiagramasActividadesTest` la comparan con el código.

Regenerar (después de `gradlew compileJava`, que compila con `-parameters`):

```
java scripts/VolcarCodigo.java app/build/classes/java/main > build/codigo-dominio.tsv
python scripts/generar_qea_v16.py docs/modelo/fuente/Nuevo_Modelado_and-CL_29_11_2026_v15.qea docs/modelo/fuente/Nuevo_Modelado_and-CL_01_12_2026_v16.qea --codigo build/codigo-dominio.tsv --cambios docs/modelo-v16/CAMBIOS-v16.md
python scripts/ea_export.py docs/modelo/fuente/Nuevo_Modelado_and-CL_01_12_2026_v16.qea --salida docs/modelo-v16/modelo
```

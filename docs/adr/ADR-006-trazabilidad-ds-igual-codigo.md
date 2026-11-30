# ADR-006 Trazabilidad CU → DA → DS → código: el diagrama de secuencia representa el código literalmente

- **Fecha:** 2026-11-30
- **Estado:** aceptada (regla del equipo)

## Contexto

Los diagramas de secuencia del modelo v15 (DS-ACC-002, 004, 005 y 006) se obtuvieron por ingeniería inversa de la
GUI heredada (`chibchaweb-gui`, servicios simulados en memoria). El código nuevo sigue el orden de capas de ADR-005
(GUI → Capa de Servicios → Modelo de dominio → Base de datos) y los patrones del modelo estructural, así que sus
colaboraciones ya no son las de esos DS. El equipo exige trazabilidad completa y que el DS sea fiel al código.

## Decisión

1. Cada CU tiene en `docs/trazabilidad/CU-XXX.md` una matriz de trazabilidad con el estado de cada fila:
   - **CU con DS** (ACC-002, ACC-004, ACC-005 y ACC-006): **paso del DA → mensaje del DS → clase.método → test**.
   - **Resto de los CU de la cláusula primera:** **paso del DA → elemento del modelo de dominio (clase, atributo u
     operación) → clase.método → test**. Su cadena es CU → DA → modelo de dominio → código → test.
2. El DS representa el código **literalmente**: cada línea de vida es una clase real (o un puerto o Repository real),
   cada mensaje es una llamada real con el mismo nombre, el mismo orden y los mismos fragmentos `alt`/`opt`/`loop`/`ref`.
3. Toda diferencia entre un DS y el código se registra en la matriz y en `docs/modelo/discrepancias.md` con una de
   dos salidas: **(a)** ajustar el código para que coincida con el DS, o **(b)** actualizar el DS en la v16 del
   modelo porque el orden de capas (ADR-005) o el modelo estructural exigen otra estructura. Decide el equipo.
4. Un CU no puede pasar a "hecho" con diferencias abiertas entre su DS y su código.
5. Solo ACC-002, ACC-004, ACC-005 y ACC-006 tienen DS, **por decisión del profesor** (no es una discrepancia). Los
   demás CU no llevan DS ni especificación v16: su código cumple el CU y su DA y usa las clases, atributos y
   operaciones del modelo de dominio con los mismos nombres; toda diferencia con el DA o el dominio se registra en
   `discrepancias.md` antes de marcarlo "hecho" (decisión del usuario, 2026-11-30).
6. Las especificaciones v16 de los 4 DS, sacadas del código, están en `docs/modelo-v16/`; el equipo las dibuja en EA.

## Alternativas consideradas

- **Rehacer el código para que siga los DS de la GUI heredada:** saltaría capas (la pantalla llamaría al almacén de
  datos) y contradice ADR-005 y el modelo estructural.
- **Ignorar los DS:** rompe la trazabilidad que pide el curso.

## Consecuencias

- La v16 del modelo debe actualizar DS-ACC-002, DS-ACC-004, DS-ACC-005 y DS-ACC-006 con las diferencias que el
  equipo resuelva con (b).
- La implementación de cada CU incluye su matriz de trazabilidad en el mismo commit.

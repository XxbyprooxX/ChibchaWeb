# ADR-006 Trazabilidad CU → DA → DS → código: el diagrama de secuencia representa el código literalmente

- **Fecha:** 2026-11-30
- **Estado:** aceptada (regla del equipo)

## Contexto

Los diagramas de secuencia del modelo v15 (DS-ACC-002, 004, 005 y 006) se obtuvieron por ingeniería inversa de la
GUI heredada (`chibchaweb-gui`, servicios simulados en memoria). El código nuevo sigue el orden de capas de ADR-005
(GUI → Capa de Servicios → Modelo de dominio → Base de datos) y los patrones del modelo estructural, así que sus
colaboraciones ya no son las de esos DS. El equipo exige trazabilidad completa y que el DS sea fiel al código.

## Decisión

1. Cada CU tiene en `docs/trazabilidad/CU-XXX.md` una matriz **paso del DA → mensaje del DS → clase.método → test**,
   con el estado de cada fila (coincide, difiere o sin mensaje en el DS).
2. El DS representa el código **literalmente**: cada línea de vida es una clase real (o un puerto o Repository real),
   cada mensaje es una llamada real con el mismo nombre, el mismo orden y los mismos fragmentos `alt`/`opt`/`loop`/`ref`.
3. Toda diferencia entre un DS y el código se registra en la matriz y en `docs/modelo/discrepancias.md` con una de
   dos salidas: **(a)** ajustar el código para que coincida con el DS, o **(b)** actualizar el DS en la v16 del
   modelo porque el orden de capas (ADR-005) o el modelo estructural exigen otra estructura. Decide el equipo.
4. Un CU no puede pasar a "hecho" con diferencias abiertas entre su DS y su código.
5. Los CU que todavía no tienen DS (todos salvo ACC-002/004/005/006) necesitan su DS en la v16, dibujado a partir del
   código por capas, antes de marcarlos "hecho".

## Alternativas consideradas

- **Rehacer el código para que siga los DS de la GUI heredada:** saltaría capas (la pantalla llamaría al almacén de
  datos) y contradice ADR-005 y el modelo estructural.
- **Ignorar los DS:** rompe la trazabilidad que pide el curso.

## Consecuencias

- La v16 del modelo debe actualizar DS-ACC-002, DS-ACC-004, DS-ACC-005 y DS-ACC-006 con las diferencias que el
  equipo resuelva con (b).
- La implementación de cada CU incluye su matriz de trazabilidad en el mismo commit.

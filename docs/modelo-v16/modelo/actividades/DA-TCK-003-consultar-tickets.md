<!-- Generado por scripts/ea_export.py desde Nuevo_Modelado_and-CL_01_12_2026_v16.qea. NO EDITAR A MANO: se regenera desde el modelo. -->


# DA-TCK-003 Consultar Tickets

- **ID estable:** `DA-TCK-003` · **ea_guid:** `{CABFF219-FD59-4f38-AA0A-6D33580D73CB}`
- **Paquete:** Model / Diagrama de actividades / Soporte Tecnico / TCK-003 Consultar Tickets
- **Caso de uso:** CU-TCK-003 Consultar Tickets

## Carriles

- **Actor:** nodos 1, 2, 4, 11, 12, 13, 17
- **Sistema:** nodos 3, 5, 6, 7, 8, 9, 10, 14, 15, 16, 18, 19, 20, 21, 22, 23, 24

## Nodos

| # | Tipo | Nombre | Carril |
|---|---|---|---|
| 1 | StateNode | Inicio (Inicio) | Actor |
| 2 | Action | Seleccionar la opcion "Consultar Tickets" | Actor |
| 3 | Action | Mostrar formulario de filtros con opciones: Buscar y Limpiar | Sistema |
| 4 | Action | Ingresar criterios de búsqueda y seleccionar "Buscar" | Actor |
| 5 | Action | Capturar datos | Sistema |
| 6 | Action | Ejecutar consulta de tickets | Sistema |
| 7 | Action | Recuperar lista de resultados | Sistema |
| 8 | Decision | ¿Hay algun elemento en la lista? | Sistema |
| 9 | Action | Mostrar mensaje de búsqueda sin resultados con opción Finalizar | Sistema |
| 10 | Action | Mostrar lista de tickets con opción Seleccionar | Sistema |
| 11 | Action | Seleccionar "Finalizar" | Actor |
| 12 | Action | Seleccionar ticket de la lista | Actor |
| 13 | StateNode | Final de actividad (Final) | Actor |
| 14 | Action | Mostrar detalles del ticket con opciones: Escalar Ticket y Resolver Ticket | Sistema |
| 15 | StateNode | Final de actividad (Final) | Sistema |
| 16 | Action | Mostrar mensaje de error de base de datos con opción Aceptar | Sistema |
| 17 | Action | Seleccionar "Aceptar" | Actor |
| 18 | Action | Cerrar mensaje y mostrar menú de soporte | Sistema |
| 19 | ActionPin | Ticket | Sistema |
| 20 | ActionPin | listaResultados | Sistema |
| 21 | ActionPin | listaResultados | Sistema |
| 22 | Event | Error al conectar a la base de datos | Sistema |
| 23 | InterruptibleActivityRegion | Region Interrumpible | Sistema |
| 24 | Object «datastore» | Ticket | Sistema |

## Decisiones

- **8. ¿Hay algun elemento en la lista?**
  - [No] → 9. Mostrar mensaje de búsqueda sin resultados con opción Finalizar
  - [Si] → 10. Mostrar lista de tickets con opción Seleccionar

## Fork / Join

_No hay nodos fork/join._

## Flujos

| Desde | Hacia | Tipo | Guarda / etiqueta |
|---|---|---|---|
| 1 | 2 | ControlFlow |  |
| 2 | 3 | ControlFlow |  |
| 3 | 4 | ControlFlow |  |
| 4 | 5 | ControlFlow |  |
| 5 | 6 | ControlFlow |  |
| 6 | 7 | ControlFlow |  |
| 7 | 8 | ControlFlow |  |
| 8 | 9 | ControlFlow | No |
| 8 | 10 | ControlFlow | Si |
| 9 | 11 | ControlFlow |  |
| 10 | 12 | ControlFlow |  |
| 11 | 13 | ControlFlow |  |
| 12 | 14 | ControlFlow |  |
| 14 | 15 | ControlFlow |  |
| 16 | 17 | ControlFlow |  |
| 17 | 18 | ControlFlow |  |
| 18 | 15 | ControlFlow |  |
| 20 | 21 | ObjectFlow |  |
| 22 | 16 | InterruptFlow |  |
| 24 | 19 | ObjectFlow |  |

## Diagrama

```mermaid
flowchart TD
    n545(["1. Inicio (Inicio)"])
    n546["2. Seleccionar la opcion #quot;Consultar Tickets#quot;"]
    n548["3. Mostrar formulario de filtros con opciones: Buscar y Limpiar"]
    n549["4. Ingresar criterios de búsqueda y seleccionar #quot;Buscar#quot;"]
    n795["5. Capturar datos"]
    n550["6. Ejecutar consulta de tickets"]
    n551["7. Recuperar lista de resultados"]
    n1116{{"8. ¿Hay algun elemento en la lista?"}}
    n1118["9. Mostrar mensaje de búsqueda sin resultados con opción Finalizar"]
    n552["10. Mostrar lista de tickets con opción Seleccionar"]
    n1119["11. Seleccionar #quot;Finalizar#quot;"]
    n560["12. Seleccionar ticket de la lista"]
    n1120(["13. Final de actividad (Final)"])
    n561["14. Mostrar detalles del ticket con opciones: Escalar Ticket y Resolver Ticket"]
    n547(["15. Final de actividad (Final)"])
    n564["16. Mostrar mensaje de error de base de datos con opción Aceptar"]
    n2452["17. Seleccionar #quot;Aceptar#quot;"]
    n2453["18. Cerrar mensaje y mostrar menú de soporte"]
    n556["19. Ticket"]
    n2450["20. listaResultados"]
    n2451["21. listaResultados"]
    n563["22. Error al conectar a la base de datos"]
    n565["23. Region Interrumpible"]
    n555["24. Ticket"]
    n549 --> n795
    n546 --> n548
    n545 --> n546
    n550 --> n551
    n548 --> n549
    n555 -.-> n556
    n563 -.-> n564
    n795 --> n550
    n1116 -->|"No"| n1118
    n1118 --> n1119
    n1119 --> n1120
    n1116 -->|"Si"| n552
    n552 --> n560
    n560 --> n561
    n561 --> n547
    n551 --> n1116
    n2450 -.-> n2451
    n564 --> n2452
    n2452 --> n2453
    n2453 --> n547
```

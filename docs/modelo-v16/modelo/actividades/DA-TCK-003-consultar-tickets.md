<!-- Generado por scripts/ea_export.py desde Nuevo_Modelado_and-CL_01_12_2026_v16.qea. NO EDITAR A MANO: se regenera desde el modelo. -->


# DA-TCK-003 Consultar Tickets

- **ID estable:** `DA-TCK-003` · **ea_guid:** `{CABFF219-FD59-4f38-AA0A-6D33580D73CB}`
- **Paquete:** Model / Diagrama de actividades / Soporte Tecnico / TCK-003 Consultar Tickets
- **Caso de uso:** CU-TCK-003 Consultar Tickets

## Carriles

- **Actor:** nodos 1, 2, 4, 9, 13, 14
- **Sistema:** nodos 3, 5, 6, 7, 8, 10, 11, 12, 15, 16, 17, 18, 19, 20, 21, 22, 23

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
| 8 | Action | Mostrar lista de tickets con opción Seleccionar | Sistema |
| 9 | Action | Seleccionar ticket de la lista | Actor |
| 10 | Action | Mostrar detalles del ticket con opciones: Escalar Ticket y Resolver Ticket | Sistema |
| 11 | Action | Mostrar mensaje de error de base de datos con opción Aceptar | Sistema |
| 12 | Action | Mostrar mensaje de búsqueda sin resultados con opción Finalizar | Sistema |
| 13 | Action | Seleccionar "Finalizar" | Actor |
| 14 | Action | Seleccionar "Aceptar" | Actor |
| 15 | Action | Cerrar mensaje y mostrar menú de soporte | Sistema |
| 16 | ActionPin | Ticket | Sistema |
| 17 | ActionPin | listaResultados | Sistema |
| 18 | ActionPin | listaResultados | Sistema |
| 19 | Decision | ¿Hay algun elemento en la lista? | Sistema |
| 20 | Event | Error al conectar a la base de datos | Sistema |
| 21 | InterruptibleActivityRegion | Region Interrumpible | Sistema |
| 22 | Object «datastore» | Ticket | Sistema |
| 23 | StateNode | Final de actividad (Final) | Sistema |

## Decisiones

- **19. ¿Hay algun elemento en la lista?**
  - [No] → 12. Mostrar mensaje de búsqueda sin resultados con opción Finalizar
  - [Si] → 8. Mostrar lista de tickets con opción Seleccionar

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
| 7 | 19 | ControlFlow |  |
| 8 | 9 | ControlFlow |  |
| 9 | 10 | ControlFlow |  |
| 10 | 23 | ControlFlow |  |
| 11 | 14 | ControlFlow |  |
| 12 | 13 | ControlFlow |  |
| 13 | 23 | ControlFlow |  |
| 14 | 15 | ControlFlow |  |
| 15 | 23 | ControlFlow |  |
| 17 | 18 | ObjectFlow |  |
| 19 | 12 | ControlFlow | No |
| 19 | 8 | ControlFlow | Si |
| 20 | 11 | InterruptFlow |  |
| 22 | 16 | ObjectFlow |  |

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
    n552["8. Mostrar lista de tickets con opción Seleccionar"]
    n560["9. Seleccionar ticket de la lista"]
    n561["10. Mostrar detalles del ticket con opciones: Escalar Ticket y Resolver Ticket"]
    n564["11. Mostrar mensaje de error de base de datos con opción Aceptar"]
    n1118["12. Mostrar mensaje de búsqueda sin resultados con opción Finalizar"]
    n1119["13. Seleccionar #quot;Finalizar#quot;"]
    n2452["14. Seleccionar #quot;Aceptar#quot;"]
    n2453["15. Cerrar mensaje y mostrar menú de soporte"]
    n556["16. Ticket"]
    n2450["17. listaResultados"]
    n2451["18. listaResultados"]
    n1116{{"19. ¿Hay algun elemento en la lista?"}}
    n563["20. Error al conectar a la base de datos"]
    n565["21. Region Interrumpible"]
    n555["22. Ticket"]
    n547(["23. Final de actividad (Final)"])
    n549 --> n795
    n546 --> n548
    n545 --> n546
    n548 --> n549
    n555 -.-> n556
    n563 -.-> n564
    n795 --> n550
    n1116 -->|"No"| n1118
    n1118 --> n1119
    n1116 -->|"Si"| n552
    n552 --> n560
    n560 --> n561
    n561 --> n547
    n551 --> n1116
    n2450 -.-> n2451
    n564 --> n2452
    n2452 --> n2453
    n2453 --> n547
    n1119 --> n547
```

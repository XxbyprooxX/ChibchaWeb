<!-- Generado por scripts/ea_export.py desde Nuevo_Modelado_and-CL_05_12_2026_v17.qea. NO EDITAR A MANO: se regenera desde el modelo. -->


# DA-TCK-003 Consultar Tickets

- **ID estable:** `DA-TCK-003` · **ea_guid:** `{CABFF219-FD59-4f38-AA0A-6D33580D73CB}`
- **Paquete:** Model / Diagrama de actividades / Soporte Tecnico / TCK-003 Consultar Tickets
- **Caso de uso:** CU-TCK-003 Consultar Tickets

## Carriles

- **Actor:** nodos 1, 2, 4, 8, 12, 13
- **Sistema:** nodos 3, 5, 6, 7, 9, 10, 11, 14, 15, 16, 17, 18, 19, 20, 21

## Nodos

| # | Tipo | Nombre | Carril |
|---|---|---|---|
| 1 | StateNode | Inicio (Inicio) | Actor |
| 2 | Action | Seleccionar la opcion "Consultar Tickets" | Actor |
| 3 | Action | Mostrar formulario de filtros con opciones: Buscar y Limpiar | Sistema |
| 4 | Action | Ingresar criterios de búsqueda y seleccionar "Buscar" | Actor |
| 5 | Action | Capturar datos | Sistema |
| 6 | Action | Consultar tickets según los criterios | Sistema |
| 7 | Action | Mostrar lista de tickets con opción Seleccionar | Sistema |
| 8 | Action | Seleccionar ticket de la lista | Actor |
| 9 | Action | Mostrar detalles del ticket con opciones: Escalar Ticket y Resolver Ticket | Sistema |
| 10 | Action | Mostrar mensaje de error de base de datos con opción Aceptar | Sistema |
| 11 | Action | Mostrar mensaje de búsqueda sin resultados con opción Finalizar | Sistema |
| 12 | Action | Seleccionar "Finalizar" | Actor |
| 13 | Action | Seleccionar "Aceptar" | Actor |
| 14 | Action | Cerrar mensaje y mostrar menú de soporte | Sistema |
| 15 | ActionPin | Ticket | Sistema |
| 16 | ActionPin | listaResultados | Sistema |
| 17 | Decision | ¿Hay algun elemento en la lista? | Sistema |
| 18 | Event | Error al conectar a la base de datos | Sistema |
| 19 | InterruptibleActivityRegion | Region Interrumpible | Sistema |
| 20 | Object «datastore» | Ticket | Sistema |
| 21 | StateNode | Final de actividad (Final) | Sistema |

## Decisiones

- **17. ¿Hay algun elemento en la lista?**
  - [No] → 11. Mostrar mensaje de búsqueda sin resultados con opción Finalizar
  - [Si] → 7. Mostrar lista de tickets con opción Seleccionar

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
| 7 | 8 | ControlFlow |  |
| 8 | 9 | ControlFlow |  |
| 9 | 21 | ControlFlow |  |
| 10 | 13 | ControlFlow |  |
| 11 | 12 | ControlFlow |  |
| 12 | 21 | ControlFlow |  |
| 13 | 14 | ControlFlow |  |
| 14 | 21 | ControlFlow |  |
| 16 | 17 | ObjectFlow |  |
| 17 | 11 | ControlFlow | No |
| 17 | 7 | ControlFlow | Si |
| 18 | 10 | InterruptFlow |  |
| 20 | 15 | ObjectFlow |  |

## Diagrama

```mermaid
flowchart TD
    n545(["1. Inicio (Inicio)"])
    n546["2. Seleccionar la opcion #quot;Consultar Tickets#quot;"]
    n548["3. Mostrar formulario de filtros con opciones: Buscar y Limpiar"]
    n549["4. Ingresar criterios de búsqueda y seleccionar #quot;Buscar#quot;"]
    n795["5. Capturar datos"]
    n550["6. Consultar tickets según los criterios"]
    n552["7. Mostrar lista de tickets con opción Seleccionar"]
    n560["8. Seleccionar ticket de la lista"]
    n561["9. Mostrar detalles del ticket con opciones: Escalar Ticket y Resolver Ticket"]
    n564["10. Mostrar mensaje de error de base de datos con opción Aceptar"]
    n1118["11. Mostrar mensaje de búsqueda sin resultados con opción Finalizar"]
    n1119["12. Seleccionar #quot;Finalizar#quot;"]
    n2452["13. Seleccionar #quot;Aceptar#quot;"]
    n2453["14. Cerrar mensaje y mostrar menú de soporte"]
    n556["15. Ticket"]
    n2450["16. listaResultados"]
    n1116{{"17. ¿Hay algun elemento en la lista?"}}
    n563["18. Error al conectar a la base de datos"]
    n565["19. Region Interrumpible"]
    n555["20. Ticket"]
    n547(["21. Final de actividad (Final)"])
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
    n564 --> n2452
    n2452 --> n2453
    n2453 --> n547
    n1119 --> n547
    n2450 -.-> n1116
```

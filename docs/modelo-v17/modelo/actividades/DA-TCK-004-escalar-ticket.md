<!-- Generado por scripts/ea_export.py desde Nuevo_Modelado_and-CL_05_12_2026_v17.qea. NO EDITAR A MANO: se regenera desde el modelo. -->


# DA-TCK-004 Escalar Ticket

- **ID estable:** `DA-TCK-004` · **ea_guid:** `{3C85C5FA-EB12-44e9-A676-8A26216ECDB5}`
- **Paquete:** Model / Diagrama de actividades / Soporte Tecnico / TCK-004 Escalar Ticket
- **Caso de uso:** CU-TCK-004 Escalar Ticket

## Carriles

- **Actor:** nodos 1, 2, 4, 8
- **Sistema:** nodos 3, 5, 6, 7, 9, 10, 11, 12, 13, 14, 15

## Nodos

| # | Tipo | Nombre | Carril |
|---|---|---|---|
| 1 | StateNode | Inicio (Inicio) | Actor |
| 2 | Action | Seleccionar "Escalar Ticket" | Actor |
| 3 | Action | Mostrar niveles de soporte distintos al actual (Nivel 1, 2 o 3) | Sistema |
| 4 | Action | Seleccionar nivel de soporte | Actor |
| 5 | Action | Actualizar nivel de servicio del ticket | Sistema |
| 6 | Action | Mostrar mensaje de ticket escalado con opción Aceptar | Sistema |
| 7 | MergeNode | Merge | Sistema |
| 8 | Action | Seleccionar "Aceptar" | Actor |
| 9 | Action | Cerrar mensaje y mostrar lista de tickets | Sistema |
| 10 | StateNode | Final de actividad (FInal) | Sistema |
| 11 | Action | Mostrar mensaje de error de base de datos con opción Aceptar | Sistema |
| 12 | ActionPin | Ticket | Sistema |
| 13 | Event | Error al conectar a la base de datos | Sistema |
| 14 | InterruptibleActivityRegion | Region Interrumpible | Sistema |
| 15 | Object «datastore» | Ticket | Sistema |

## Decisiones

_No hay decisiones._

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
| 8 | 9 | ControlFlow |  |
| 9 | 10 | ControlFlow |  |
| 11 | 7 | ControlFlow |  |
| 12 | 15 | ObjectFlow |  |
| 13 | 11 | InterruptFlow |  |

## Diagrama

```mermaid
flowchart TD
    n568(["1. Inicio (Inicio)"])
    n570["2. Seleccionar #quot;Escalar Ticket#quot;"]
    n572["3. Mostrar niveles de soporte distintos al actual (Nivel 1, 2 o 3)"]
    n573["4. Seleccionar nivel de soporte"]
    n571["5. Actualizar nivel de servicio del ticket"]
    n579["6. Mostrar mensaje de ticket escalado con opción Aceptar"]
    n2454(["7. Merge"])
    n2455["8. Seleccionar #quot;Aceptar#quot;"]
    n2456["9. Cerrar mensaje y mostrar lista de tickets"]
    n569(["10. Final de actividad (FInal)"])
    n577["11. Mostrar mensaje de error de base de datos con opción Aceptar"]
    n575["12. Ticket"]
    n576["13. Error al conectar a la base de datos"]
    n578["14. Region Interrumpible"]
    n574["15. Ticket"]
    n573 --> n571
    n570 --> n572
    n572 --> n573
    n568 --> n570
    n575 -.-> n574
    n576 -.-> n577
    n571 --> n579
    n579 --> n2454
    n577 --> n2454
    n2454 --> n2455
    n2455 --> n2456
    n2456 --> n569
```

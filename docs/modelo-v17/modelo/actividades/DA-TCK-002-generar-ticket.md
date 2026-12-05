<!-- Generado por scripts/ea_export.py desde Nuevo_Modelado_and-CL_05_12_2026_v17.qea. NO EDITAR A MANO: se regenera desde el modelo. -->


# DA-TCK-002 Generar Ticket

- **ID estable:** `DA-TCK-002` · **ea_guid:** `{957AC6D5-E99E-48c2-88DC-F7A2F4B3A170}`
- **Paquete:** Model / Diagrama de actividades / Soporte Tecnico / TCK-002 Generar Ticket
- **Caso de uso:** CU-TCK-002 Generar Ticket

## Carriles

- **Actor:** nodos 1, 2, 4, 5, 10
- **Sistema:** nodos 3, 6, 7, 8, 9, 11, 12, 13, 14, 15, 16, 17

## Nodos

| # | Tipo | Nombre | Carril |
|---|---|---|---|
| 1 | StateNode | Inicio (Inicio) | Actor |
| 2 | Action | Seleccionar la opcion "Generar ticket" | Actor |
| 3 | Action | Mostrar formulario para generar ticket con opciones: Enviar y Cancelar | Sistema |
| 4 | Action | Ingresar datos del ticket | Actor |
| 5 | Action | Seleccionar "Enviar" | Actor |
| 6 | Action | Capturar datos | Sistema |
| 7 | Action | Registrar ticket con la información complementaria | Sistema |
| 8 | Action | Mostrar mensaje de ticket registrado con opción Aceptar | Sistema |
| 9 | MergeNode | Merge | Sistema |
| 10 | Action | Seleccionar "Aceptar" | Actor |
| 11 | Action | Cerrar mensaje y mostrar menú de soporte | Sistema |
| 12 | StateNode | Final de actividad (Final) | Sistema |
| 13 | Action | Mostrar mensaje de error de base de datos con opción Aceptar | Sistema |
| 14 | ActionPin | Ticket | Sistema |
| 15 | Event | Error al conectar a la base de datos | Sistema |
| 16 | InterruptibleActivityRegion | Region Interrumpible | Sistema |
| 17 | Object «datastore» | Ticket | Sistema |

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
| 10 | 11 | ControlFlow |  |
| 11 | 12 | ControlFlow |  |
| 13 | 9 | ControlFlow |  |
| 14 | 17 | ObjectFlow |  |
| 15 | 13 | InterruptFlow |  |

## Diagrama

```mermaid
flowchart TD
    n427(["1. Inicio (Inicio)"])
    n428["2. Seleccionar la opcion #quot;Generar ticket#quot;"]
    n432["3. Mostrar formulario para generar ticket con opciones: Enviar y Cancelar"]
    n435["4. Ingresar datos del ticket"]
    n441["5. Seleccionar #quot;Enviar#quot;"]
    n1111["6. Capturar datos"]
    n443["7. Registrar ticket con la información complementaria"]
    n491["8. Mostrar mensaje de ticket registrado con opción Aceptar"]
    n2447(["9. Merge"])
    n2448["10. Seleccionar #quot;Aceptar#quot;"]
    n2449["11. Cerrar mensaje y mostrar menú de soporte"]
    n431(["12. Final de actividad (Final)"])
    n1108["13. Mostrar mensaje de error de base de datos con opción Aceptar"]
    n1103["14. Ticket"]
    n1107["15. Error al conectar a la base de datos"]
    n1101["16. Region Interrumpible"]
    n1106["17. Ticket"]
    n427 --> n428
    n428 --> n432
    n432 --> n435
    n435 --> n441
    n1103 -.-> n1106
    n1107 -.-> n1108
    n443 --> n491
    n441 --> n1111
    n1111 --> n443
    n491 --> n2447
    n1108 --> n2447
    n2447 --> n2448
    n2448 --> n2449
    n2449 --> n431
```

<!-- Generado por scripts/ea_export.py desde Nuevo_Modelado_and-CL_01_12_2026_v16.qea. NO EDITAR A MANO: se regenera desde el modelo. -->


# DA-TCK-005 Resolver Ticket

- **ID estable:** `DA-TCK-005` · **ea_guid:** `{8DAD1B28-68BC-4c0e-9B5F-818165710A94}`
- **Paquete:** Model / Diagrama de actividades / Soporte Tecnico / TCK-005 Resolver Ticket
- **Caso de uso:** CU-TCK-005 Resolver Ticket

## Carriles

- **Actor:** nodos 1, 2, 5, 8, 11
- **Sistema:** nodos 3, 4, 6, 7, 9, 10, 12, 13, 14, 15, 16, 17, 18

## Nodos

| # | Tipo | Nombre | Carril |
|---|---|---|---|
| 1 | StateNode | Inicio (Inicio) | Actor |
| 2 | Action | Seleccionar "Resolver Ticket" | Actor |
| 3 | Action | Asignar el ticket al tecnico (pasa a En atencion) | Sistema |
| 4 | Action | Actualizar estado y solución del ticket en el almacén Ticket | Sistema |
| 5 | Action | Ingresar descripción de la solución | Actor |
| 6 | Action | Mostrar mensaje de error de base de datos con opción Aceptar | Sistema |
| 7 | Action | Mostrar mensaje de ticket actualizado con opción Aceptar | Sistema |
| 8 | Action | Seleccionar estado del ticket (Resuelto / No resuelto) y "Guardar" | Actor |
| 9 | Action | Mostrar formulario de solución con opciones: Guardar y Cancelar | Sistema |
| 10 | Action | Capturar descripción de la solución y estado | Sistema |
| 11 | Action | Seleccionar "Aceptar" | Actor |
| 12 | Action | Cerrar mensaje y mostrar lista de tickets | Sistema |
| 13 | ActionPin | Ticket | Sistema |
| 14 | Event | Error al conectar a la base de datos | Sistema |
| 15 | InterruptibleActivityRegion | Region Interrumpible | Sistema |
| 16 | MergeNode | Merge | Sistema |
| 17 | Object «datastore» | Ticket | Sistema |
| 18 | StateNode | Final de actividad (FInal) | Sistema |

## Decisiones

_No hay decisiones._

## Fork / Join

_No hay nodos fork/join._

## Flujos

| Desde | Hacia | Tipo | Guarda / etiqueta |
|---|---|---|---|
| 1 | 2 | ControlFlow |  |
| 2 | 3 | ControlFlow |  |
| 4 | 7 | ControlFlow |  |
| 5 | 8 | ControlFlow |  |
| 6 | 16 | ControlFlow |  |
| 7 | 16 | ControlFlow |  |
| 8 | 10 | ControlFlow |  |
| 9 | 5 | ControlFlow |  |
| 10 | 4 | ControlFlow |  |
| 11 | 12 | ControlFlow |  |
| 12 | 18 | ControlFlow |  |
| 13 | 17 | ObjectFlow |  |
| 14 | 6 | InterruptFlow |  |
| 16 | 11 | ControlFlow |  |

## Diagrama

```mermaid
flowchart TD
    n592(["1. Inicio (Inicio)"])
    n594["2. Seleccionar #quot;Resolver Ticket#quot;"]
    n2743["3. Asignar el ticket al tecnico (pasa a En atencion)"]
    n595["4. Actualizar estado y solución del ticket en el almacén Ticket"]
    n597["5. Ingresar descripción de la solución"]
    n601["6. Mostrar mensaje de error de base de datos con opción Aceptar"]
    n602["7. Mostrar mensaje de ticket actualizado con opción Aceptar"]
    n1115["8. Seleccionar estado del ticket (Resuelto / No resuelto) y #quot;Guardar#quot;"]
    n2457["9. Mostrar formulario de solución con opciones: Guardar y Cancelar"]
    n2458["10. Capturar descripción de la solución y estado"]
    n2460["11. Seleccionar #quot;Aceptar#quot;"]
    n2461["12. Cerrar mensaje y mostrar lista de tickets"]
    n596["13. Ticket"]
    n600["14. Error al conectar a la base de datos"]
    n589["15. Region Interrumpible"]
    n2459(["16. Merge"])
    n599["17. Ticket"]
    n593(["18. Final de actividad (FInal)"])
    n592 --> n594
    n595 --> n602
    n600 -.-> n601
    n596 -.-> n599
    n597 --> n1115
    n594 --> n2743
    n2457 --> n597
    n1115 --> n2458
    n2458 --> n595
    n602 --> n2459
    n601 --> n2459
    n2459 --> n2460
    n2460 --> n2461
    n2461 --> n593
```

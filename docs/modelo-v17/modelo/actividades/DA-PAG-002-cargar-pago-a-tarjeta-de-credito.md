<!-- Generado por scripts/ea_export.py desde Nuevo_Modelado_and-CL_05_12_2026_v17.qea. NO EDITAR A MANO: se regenera desde el modelo. -->


# DA-PAG-002 Cargar Pago a Tarjeta de Credito

- **ID estable:** `DA-PAG-002` · **ea_guid:** `{EE733817-FA70-47c5-9B09-FF7EE25B3C06}`
- **Paquete:** Model / Diagrama de actividades / Pagos y Facturacion / PAG-002 Cargar Pago a Tarjeta de Credito
- **Caso de uso:** CU-PAG-002 Cargar Pago a Tarjeta de Credito

## Carriles

- **Actor:** nodos 1, 2, 4, 6, 14, 20
- **Sistema:** nodos 3, 5, 7, 8, 9, 10, 11, 12, 13, 15, 16, 17, 18, 19, 21, 22, 23, 24, 25, 26, 27

## Nodos

| # | Tipo | Nombre | Carril |
|---|---|---|---|
| 1 | StateNode | Inicio (Inicio) | Actor |
| 2 | Action | Seleccionar la opcion "Cargar Pago a Tarjeta de Credito" | Actor |
| 3 | Action | Mostrar listado de clientes y distribuidores con opciones: Cargar pago y Cancelar | Sistema |
| 4 | Action | Seleccionar cliente o distribuidor y seleccionar "Cargar pago" | Actor |
| 5 | Action | Mostrar formulario de cobro con opciones: Cargar y Cancelar | Sistema |
| 6 | Action | Diligenciar información y seleccionar "Cargar" | Actor |
| 7 | Action | Capturar informacion | Sistema |
| 8 | Action | Buscar tarjeta segun ID | Sistema |
| 9 | Action | Enviar el cargo a la franquicia de la tarjeta (simulado) | Sistema |
| 10 | Decision | ¿Pago aprobado? | Sistema |
| 11 | Action | Mostrar mensaje de pago registrado con opción Aceptar | Sistema |
| 12 | Action | Mostrar mensaje de pago rechazado con opción Aceptar | Sistema |
| 13 | MergeNode | Merge | Sistema |
| 14 | Action | Seleccionar "Aceptar" | Actor |
| 15 | Action | Cerrar mensaje y mostrar menú de pagos | Sistema |
| 16 | StateNode | Final de actividad (FInal) | Sistema |
| 17 | Action | Mostrar mensaje de error de base de datos con opción Aceptar | Sistema |
| 18 | ActionPin | Cliente | Sistema |
| 19 | ActionPin | Distribuidor | Sistema |
| 20 | ActionPin | pagador | Actor |
| 21 | ActionPin | pagador | Sistema |
| 22 | Event | Error al conectar a la base de datos | Sistema |
| 23 | Event | Error al conectar a la base de datos | Sistema |
| 24 | InterruptibleActivityRegion | Region Interrumpible | Sistema |
| 25 | InterruptibleActivityRegion | Region Interrumpible | Sistema |
| 26 | Object «datastore» | Cliente | Sistema |
| 27 | Object «datastore» | Distribuidor | Sistema |

## Decisiones

- **10. ¿Pago aprobado?**
  - [Sí] → 11. Mostrar mensaje de pago registrado con opción Aceptar
  - [No] → 12. Mostrar mensaje de pago rechazado con opción Aceptar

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
| 10 | 11 | ControlFlow | Sí |
| 10 | 12 | ControlFlow | No |
| 11 | 13 | ControlFlow |  |
| 12 | 13 | ControlFlow |  |
| 13 | 14 | ControlFlow |  |
| 14 | 15 | ControlFlow |  |
| 15 | 16 | ControlFlow |  |
| 17 | 13 | ControlFlow |  |
| 20 | 21 | ObjectFlow |  |
| 22 | 17 | InterruptFlow |  |
| 23 | 17 | InterruptFlow |  |
| 26 | 18 | ObjectFlow |  |
| 27 | 19 | ObjectFlow |  |

## Diagrama

```mermaid
flowchart TD
    n624(["1. Inicio (Inicio)"])
    n626["2. Seleccionar la opcion #quot;Cargar Pago a Tarjeta de Credito#quot;"]
    n628["3. Mostrar listado de clientes y distribuidores con opciones: Cargar pago y Cancelar"]
    n629["4. Seleccionar cliente o distribuidor y seleccionar #quot;Cargar pago#quot;"]
    n635["5. Mostrar formulario de cobro con opciones: Cargar y Cancelar"]
    n637["6. Diligenciar información y seleccionar #quot;Cargar#quot;"]
    n642["7. Capturar informacion"]
    n1123["8. Buscar tarjeta segun ID"]
    n643["9. Enviar el cargo a la franquicia de la tarjeta (simulado)"]
    n2439{{"10. ¿Pago aprobado?"}}
    n2440["11. Mostrar mensaje de pago registrado con opción Aceptar"]
    n2441["12. Mostrar mensaje de pago rechazado con opción Aceptar"]
    n2442(["13. Merge"])
    n2443["14. Seleccionar #quot;Aceptar#quot;"]
    n2444["15. Cerrar mensaje y mostrar menú de pagos"]
    n625(["16. Final de actividad (FInal)"])
    n640["17. Mostrar mensaje de error de base de datos con opción Aceptar"]
    n632["18. Cliente"]
    n1712["19. Distribuidor"]
    n4279["20. pagador"]
    n4280["21. pagador"]
    n639["22. Error al conectar a la base de datos"]
    n1126["23. Error al conectar a la base de datos"]
    n641["24. Region Interrumpible"]
    n1122["25. Region Interrumpible"]
    n630["26. Cliente"]
    n1711["27. Distribuidor"]
    n626 --> n628
    n628 --> n629
    n624 --> n626
    n630 -.-> n632
    n635 --> n637
    n639 -.-> n640
    n637 --> n642
    n642 --> n1123
    n1123 --> n643
    n1126 -.-> n640
    n1711 -.-> n1712
    n643 --> n2439
    n2439 -->|"Sí"| n2440
    n2439 -->|"No"| n2441
    n2440 --> n2442
    n2441 --> n2442
    n640 --> n2442
    n2442 --> n2443
    n2443 --> n2444
    n2444 --> n625
    n629 --> n635
    n4279 -.-> n4280
```

<!-- Generado por scripts/ea_export.py desde Nuevo_Modelado_and-CL_29_11_2026_v15.qea. NO EDITAR A MANO: se regenera desde el modelo. -->


# DA-PAG-002 Cargar Pago a Tarjeta de Credito

- **ID estable:** `DA-PAG-002` · **ea_guid:** `{EE733817-FA70-47c5-9B09-FF7EE25B3C06}`
- **Paquete:** Model / Diagrama de actividades / Pagos y Facturacion / PAG-002 Cargar Pago a Tarjeta de Credito
- **Caso de uso:** CU-PAG-002 Cargar Pago a Tarjeta de Credito

## Carriles

- **Actor:** nodos 1, 2, 4, 6, 8, 16
- **Sistema:** nodos 3, 5, 7, 9, 10, 11, 12, 13, 14, 15, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33

## Nodos

| # | Tipo | Nombre | Carril |
|---|---|---|---|
| 1 | StateNode | Inicio (Inicio) | Actor |
| 2 | Action | Seleccionar la opcion "Cargar Pago a Tarjeta de Credito" | Actor |
| 3 | Action | Mostrar listado de clientes y distribuidores con opción Seleccionar | Sistema |
| 4 | Action | Seleccionar cliente o distribuidor | Actor |
| 5 | Action | Mostrar información de la persona seleccionada con opciones: Cargar pago y Cancelar | Sistema |
| 6 | Action | Seleccionar "Cargar pago" | Actor |
| 7 | Action | Mostrar formulario de cobro con opciones: Cargar y Cancelar | Sistema |
| 8 | Action | Diligenciar información y seleccionar "Cargar" | Actor |
| 9 | Action | Capturar informacion | Sistema |
| 10 | Action | Buscar tarjeta segun ID | Sistema |
| 11 | Action | Enviar el cargo a la franquicia de la tarjeta (simulado) | Sistema |
| 12 | Decision | ¿Pago aprobado? | Sistema |
| 13 | Action | Mostrar mensaje de pago registrado con opción Aceptar | Sistema |
| 14 | Action | Mostrar mensaje de pago rechazado con opción Aceptar | Sistema |
| 15 | MergeNode | Merge | Sistema |
| 16 | Action | Seleccionar "Aceptar" | Actor |
| 17 | Action | Cerrar mensaje y mostrar menú de pagos | Sistema |
| 18 | StateNode | Final de actividad (FInal) | Sistema |
| 19 | Action | Mostrar mensaje de error de base de datos con opción Aceptar | Sistema |
| 20 | ActionPin | Cliente | Sistema |
| 21 | ActionPin | Cliente | Sistema |
| 22 | ActionPin | Cliente | Sistema |
| 23 | ActionPin | Distribuidor | Sistema |
| 24 | ActionPin | Distribuidor | Sistema |
| 25 | ActionPin | Distribuidor | Sistema |
| 26 | Event | Error al conectar a la base de datos | Sistema |
| 27 | Event | Error al conectar a la base de datos | Sistema |
| 28 | InterruptibleActivityRegion | Region Interrumpible | Sistema |
| 29 | InterruptibleActivityRegion | Region Interrumpible | Sistema |
| 30 | Object «datastore» | Cliente | Sistema |
| 31 | Object «datastore» | Cliente | Sistema |
| 32 | Object «datastore» | Distribuidor | Sistema |
| 33 | Object «datastore» | Distribuidor | Sistema |

## Decisiones

- **12. ¿Pago aprobado?**
  - [Sí] → 13. Mostrar mensaje de pago registrado con opción Aceptar
  - [No] → 14. Mostrar mensaje de pago rechazado con opción Aceptar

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
| 12 | 13 | ControlFlow | Sí |
| 12 | 14 | ControlFlow | No |
| 13 | 15 | ControlFlow |  |
| 14 | 15 | ControlFlow |  |
| 15 | 16 | ControlFlow |  |
| 16 | 17 | ControlFlow |  |
| 17 | 18 | ControlFlow |  |
| 19 | 15 | ControlFlow |  |
| 26 | 19 | InterruptFlow |  |
| 27 | 19 | InterruptFlow |  |
| 30 | 20 | ObjectFlow |  |
| 30 | 21 | ObjectFlow |  |
| 31 | 22 | ObjectFlow |  |
| 32 | 23 | ObjectFlow |  |
| 32 | 24 | ObjectFlow |  |
| 33 | 25 | ObjectFlow |  |

## Diagrama

```mermaid
flowchart TD
    n624(["1. Inicio (Inicio)"])
    n626["2. Seleccionar la opcion #quot;Cargar Pago a Tarjeta de Credito#quot;"]
    n628["3. Mostrar listado de clientes y distribuidores con opción Seleccionar"]
    n629["4. Seleccionar cliente o distribuidor"]
    n627["5. Mostrar información de la persona seleccionada con opciones: Cargar pago y Cancelar"]
    n634["6. Seleccionar #quot;Cargar pago#quot;"]
    n635["7. Mostrar formulario de cobro con opciones: Cargar y Cancelar"]
    n637["8. Diligenciar información y seleccionar #quot;Cargar#quot;"]
    n642["9. Capturar informacion"]
    n1123["10. Buscar tarjeta segun ID"]
    n643["11. Enviar el cargo a la franquicia de la tarjeta (simulado)"]
    n2439{{"12. ¿Pago aprobado?"}}
    n2440["13. Mostrar mensaje de pago registrado con opción Aceptar"]
    n2441["14. Mostrar mensaje de pago rechazado con opción Aceptar"]
    n2442(["15. Merge"])
    n2443["16. Seleccionar #quot;Aceptar#quot;"]
    n2444["17. Cerrar mensaje y mostrar menú de pagos"]
    n625(["18. Final de actividad (FInal)"])
    n640["19. Mostrar mensaje de error de base de datos con opción Aceptar"]
    n632["20. Cliente"]
    n1121["21. Cliente"]
    n1124["22. Cliente"]
    n1712["23. Distribuidor"]
    n1713["24. Distribuidor"]
    n1715["25. Distribuidor"]
    n639["26. Error al conectar a la base de datos"]
    n1126["27. Error al conectar a la base de datos"]
    n641["28. Region Interrumpible"]
    n1122["29. Region Interrumpible"]
    n630["30. Cliente"]
    n1125["31. Cliente"]
    n1711["32. Distribuidor"]
    n1714["33. Distribuidor"]
    n629 --> n627
    n626 --> n628
    n628 --> n629
    n624 --> n626
    n630 -.-> n632
    n634 --> n635
    n635 --> n637
    n639 -.-> n640
    n637 --> n642
    n630 -.-> n1121
    n627 --> n634
    n1125 -.-> n1124
    n642 --> n1123
    n1123 --> n643
    n1126 -.-> n640
    n1711 -.-> n1712
    n1711 -.-> n1713
    n1714 -.-> n1715
    n643 --> n2439
    n2439 -->|"Sí"| n2440
    n2439 -->|"No"| n2441
    n2440 --> n2442
    n2441 --> n2442
    n640 --> n2442
    n2442 --> n2443
    n2443 --> n2444
    n2444 --> n625
```

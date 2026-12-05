<!-- Generado por scripts/ea_export.py desde Nuevo_Modelado_and-CL_05_12_2026_v17.qea. NO EDITAR A MANO: se regenera desde el modelo. -->


# DA-DOM-003 Transferir Dominio Existente

- **ID estable:** `DA-DOM-003` · **ea_guid:** `{95818BA2-90D5-4fa2-A583-4750B6F9B09A}`
- **Paquete:** Model / Diagrama de actividades / Dominios / DOM-003 Transferir Dominio Existente
- **Caso de uso:** CU-DOM-003 Transferir Dominio Existente

## Carriles

- **Actor:** nodos 1, 2, 4, 12
- **Sistema:** nodos 3, 5, 6, 7, 8, 9, 10, 11, 13, 14, 15, 16, 17, 18, 19

## Nodos

| # | Tipo | Nombre | Carril |
|---|---|---|---|
| 1 | StateNode | Inicio (Inicio) | Actor |
| 2 | Action | Selecciona la opcion "Transferir Dominio Existente" | Actor |
| 3 | Action | Mostrar formulario de transferencia con opciones: Enviar y Cancelar | Sistema |
| 4 | Action | Ingresar dominio y seleccionar "Enviar" | Actor |
| 5 | Action | Capturar los datos | Sistema |
| 6 | Action | Validar dominio con registrador de dominio | Sistema |
| 7 | Decision | ¿Dominio valido? | Sistema |
| 8 | Action | Registrar transferencia de dominio | Sistema |
| 9 | Action | Mostrar mensaje de dominio no existente con opción Aceptar | Sistema |
| 10 | Action | Mostrar mensaje de transferencia registrada con opción Aceptar | Sistema |
| 11 | MergeNode | Merge | Sistema |
| 12 | Action | Seleccionar "Aceptar" | Actor |
| 13 | Action | Cerrar mensaje y mostrar menú de dominios | Sistema |
| 14 | StateNode | Final de actividad (FInal) | Sistema |
| 15 | Action | Mostrar mensaje de error de base de datos con opción Aceptar | Sistema |
| 16 | ActionPin | Cliente | Sistema |
| 17 | Event | Error al conectar a la base de datos | Sistema |
| 18 | InterruptibleActivityRegion | Region Interrumpible | Sistema |
| 19 | Object «datastore» | Cliente | Sistema |

## Decisiones

- **7. ¿Dominio valido?**
  - [Si] → 8. Registrar transferencia de dominio
  - [No] → 9. Mostrar mensaje de dominio no existente con opción Aceptar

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
| 7 | 8 | ControlFlow | Si |
| 7 | 9 | ControlFlow | No |
| 8 | 10 | ControlFlow |  |
| 9 | 11 | ControlFlow |  |
| 10 | 11 | ControlFlow |  |
| 11 | 12 | ControlFlow |  |
| 12 | 13 | ControlFlow |  |
| 13 | 14 | ControlFlow |  |
| 15 | 11 | ControlFlow |  |
| 16 | 19 | ObjectFlow |  |
| 17 | 15 | InterruptFlow |  |

## Diagrama

```mermaid
flowchart TD
    n1195(["1. Inicio (Inicio)"])
    n1197["2. Selecciona la opcion #quot;Transferir Dominio Existente#quot;"]
    n1198["3. Mostrar formulario de transferencia con opciones: Enviar y Cancelar"]
    n1199["4. Ingresar dominio y seleccionar #quot;Enviar#quot;"]
    n1211["5. Capturar los datos"]
    n1218["6. Validar dominio con registrador de dominio"]
    n1219{{"7. ¿Dominio valido?"}}
    n1212["8. Registrar transferencia de dominio"]
    n1220["9. Mostrar mensaje de dominio no existente con opción Aceptar"]
    n2435["10. Mostrar mensaje de transferencia registrada con opción Aceptar"]
    n2436(["11. Merge"])
    n2437["12. Seleccionar #quot;Aceptar#quot;"]
    n2438["13. Cerrar mensaje y mostrar menú de dominios"]
    n1196(["14. Final de actividad (FInal)"])
    n1216["15. Mostrar mensaje de error de base de datos con opción Aceptar"]
    n1214["16. Cliente"]
    n1215["17. Error al conectar a la base de datos"]
    n1217["18. Region Interrumpible"]
    n1213["19. Cliente"]
    n1197 --> n1198
    n1195 --> n1197
    n1198 --> n1199
    n1214 -.-> n1213
    n1199 --> n1211
    n1215 -.-> n1216
    n1211 --> n1218
    n1218 --> n1219
    n1219 -->|"Si"| n1212
    n1219 -->|"No"| n1220
    n1212 --> n2435
    n1220 --> n2436
    n2435 --> n2436
    n1216 --> n2436
    n2436 --> n2437
    n2437 --> n2438
    n2438 --> n1196
```

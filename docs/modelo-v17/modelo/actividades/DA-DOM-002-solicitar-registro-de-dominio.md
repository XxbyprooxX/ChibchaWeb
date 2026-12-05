<!-- Generado por scripts/ea_export.py desde Nuevo_Modelado_and-CL_05_12_2026_v17.qea. NO EDITAR A MANO: se regenera desde el modelo. -->


# DA-DOM-002 Solicitar Registro de Dominio

- **ID estable:** `DA-DOM-002` · **ea_guid:** `{717CC7AC-C257-40a7-A1F6-CDEAFB358D07}`
- **Paquete:** Model / Diagrama de actividades / Dominios / DOM-002 Solicitar Registro de Dominio
- **Caso de uso:** CU-DOM-002 Solicitar Registro de Dominio

## Carriles

- **Actor:** nodos 1, 2, 4, 5, 12, 14, 17
- **Sistema:** nodos 3, 6, 7, 8, 9, 10, 11, 13, 15, 16, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32

## Nodos

| # | Tipo | Nombre | Carril |
|---|---|---|---|
| 1 | StateNode | Inicio (Inicio) | Actor |
| 2 | Action | Selecciona la opcion "Solicitar Registro de Dominio" | Actor |
| 3 | Action | Mostrar formulario de solicitud de dominio con opciones: Enviar y Cancelar | Sistema |
| 4 | MergeNode | Merge | Actor |
| 5 | Action | Ingresar dominios y seleccionar "Enviar" | Actor |
| 6 | Action | Capturar datos | Sistema |
| 7 | Action | Validar informacion | Sistema |
| 8 | Decision | ¿Datos validos? | Sistema |
| 9 | Action | Generar archivo XML | Sistema |
| 10 | Action | Mostrar mensaje de error en los datos con opciones: Reintentar y Salir | Sistema |
| 11 | Action | Enviar archivo XML al registrador | Sistema |
| 12 | Action | Seleccionar opcion | Actor |
| 13 | Action | Mostrar mensaje de solicitud enviada con opción Aceptar | Sistema |
| 14 | Decision | ¿Opcion seleccionada? | Actor |
| 15 | MergeNode | Merge | Sistema |
| 16 | Action | Cerrar formulario y mostrar menú de dominios | Sistema |
| 17 | Action | Seleccionar "Aceptar" | Actor |
| 18 | StateNode | Final de actividad (FInal) | Sistema |
| 19 | Action | Cerrar mensaje y mostrar menú de dominios | Sistema |
| 20 | Action | Guardar dominio registrado en el almacén Cliente | Sistema |
| 21 | Action | Mostrar mensaje de error de base de datos con opción Aceptar | Sistema |
| 22 | Action | Mostrar mensaje de error de red con opción Aceptar | Sistema |
| 23 | ActionPin | Cliente | Sistema |
| 24 | ActionPin | Cliente | Sistema |
| 25 | ActionPin | Cliente | Sistema |
| 26 | CentralBufferNode | DomCliente | Sistema |
| 27 | Event | El registrador registra el dominio | Sistema |
| 28 | Event | Error al conectar a la base de datos | Sistema |
| 29 | Event | Error de red al enviar la solicitud al registrador | Sistema |
| 30 | InterruptibleActivityRegion | Region Interrumpible | Sistema |
| 31 | InterruptibleActivityRegion | Region Interrumpible | Sistema |
| 32 | Object «datastore» | Cliente | Sistema |

## Decisiones

- **8. ¿Datos validos?**
  - [Si] → 9. Generar archivo XML
  - [No] → 10. Mostrar mensaje de error en los datos con opciones: Reintentar y Salir
- **14. ¿Opcion seleccionada?**
  - [Salir] → 16. Cerrar formulario y mostrar menú de dominios
  - [Reintentar] → 4. Merge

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
| 8 | 9 | ControlFlow | Si |
| 8 | 10 | ControlFlow | No |
| 9 | 11 | ControlFlow |  |
| 10 | 12 | ControlFlow |  |
| 11 | 13 | ControlFlow |  |
| 12 | 14 | ControlFlow |  |
| 13 | 15 | ControlFlow |  |
| 14 | 16 | ControlFlow | Salir |
| 14 | 4 | ControlFlow | Reintentar |
| 15 | 17 | ControlFlow |  |
| 16 | 18 | ControlFlow |  |
| 17 | 19 | ControlFlow |  |
| 19 | 18 | ControlFlow |  |
| 21 | 15 | ControlFlow |  |
| 22 | 15 | ControlFlow |  |
| 23 | 26 | ObjectFlow |  |
| 25 | 32 | ObjectFlow |  |
| 26 | 24 | ObjectFlow |  |
| 27 | 20 | ControlFlow |  |
| 28 | 21 | InterruptFlow |  |
| 29 | 22 | InterruptFlow |  |

## Diagrama

```mermaid
flowchart TD
    n1174(["1. Inicio (Inicio)"])
    n1176["2. Selecciona la opcion #quot;Solicitar Registro de Dominio#quot;"]
    n1177["3. Mostrar formulario de solicitud de dominio con opciones: Enviar y Cancelar"]
    n2464(["4. Merge"])
    n1182["5. Ingresar dominios y seleccionar #quot;Enviar#quot;"]
    n1183["6. Capturar datos"]
    n1184["7. Validar informacion"]
    n1186{{"8. ¿Datos validos?"}}
    n1187["9. Generar archivo XML"]
    n1189["10. Mostrar mensaje de error en los datos con opciones: Reintentar y Salir"]
    n1188["11. Enviar archivo XML al registrador"]
    n1191["12. Seleccionar opcion"]
    n2431["13. Mostrar mensaje de solicitud enviada con opción Aceptar"]
    n1190{{"14. ¿Opcion seleccionada?"}}
    n2432(["15. Merge"])
    n1192["16. Cerrar formulario y mostrar menú de dominios"]
    n2433["17. Seleccionar #quot;Aceptar#quot;"]
    n1175(["18. Final de actividad (FInal)"])
    n2434["19. Cerrar mensaje y mostrar menú de dominios"]
    n1204["20. Guardar dominio registrado en el almacén Cliente"]
    n1209["21. Mostrar mensaje de error de base de datos con opción Aceptar"]
    n3249["22. Mostrar mensaje de error de red con opción Aceptar"]
    n1203["23. Cliente"]
    n1205["24. Cliente"]
    n1206["25. Cliente"]
    n1202["26. DomCliente"]
    n1200["27. El registrador registra el dominio"]
    n1207["28. Error al conectar a la base de datos"]
    n3248["29. Error de red al enviar la solicitud al registrador"]
    n1208["30. Region Interrumpible"]
    n3247["31. Region Interrumpible"]
    n1201["32. Cliente"]
    n1174 --> n1176
    n1176 --> n1177
    n1177 --> n2464
    n1182 --> n1183
    n1183 --> n1184
    n1184 --> n1186
    n1186 -->|"Si"| n1187
    n1187 --> n1188
    n1189 --> n1191
    n1191 --> n1190
    n1190 -->|"Salir"| n1192
    n1190 -->|"Reintentar"| n2464
    n1186 -->|"No"| n1189
    n1192 --> n1175
    n1203 -.-> n1202
    n1202 -.-> n1205
    n1206 -.-> n1201
    n1200 --> n1204
    n1207 -.-> n1209
    n1188 --> n2431
    n2431 --> n2432
    n1209 --> n2432
    n2432 --> n2433
    n2433 --> n2434
    n2434 --> n1175
    n2464 --> n1182
    n3248 -.-> n3249
    n3249 --> n2432
```

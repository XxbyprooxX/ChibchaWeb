<!-- Generado por scripts/ea_export.py desde Nuevo_Modelado_and-CL_05_12_2026_v17.qea. NO EDITAR A MANO: se regenera desde el modelo. -->


# DA-CLI-004 Ordenar Eliminacion Perfil Cliente

- **ID estable:** `DA-CLI-004` · **ea_guid:** `{AA7839C5-C921-0E00-B8D6-2CB55FED7C98}`
- **Paquete:** Model / Diagrama de actividades / Clientes / CLI-004 Ordenar Eliminacion Perfil Cliente
- **Caso de uso:** CU-CLI-004 Ordenar Eliminacion Perfil Cliente

## Carriles

- **Actor:** nodos 1, 2, 4, 5, 11
- **Sistema:** nodos 3, 6, 7, 8, 9, 10, 12, 13, 14, 15, 16, 17, 18, 19, 20

## Nodos

| # | Tipo | Nombre | Carril |
|---|---|---|---|
| 1 | StateNode | Inicio (Inicio) | Actor |
| 2 | Action | Seleccionar "Ordenar Eliminación de Perfil" | Actor |
| 3 | Action | Mostrar confirmación de solicitud con opciones: Confirmar y Cancelar | Sistema |
| 4 | Action | Seleccionar opción | Actor |
| 5 | Decision | ¿Opción seleccionada? | Actor |
| 6 | Action | Mostrar mensaje de solicitud cancelada con opción Aceptar | Sistema |
| 7 | Decision | ¿Ya tiene una solicitud pendiente? | Sistema |
| 8 | MergeNode | Merge | Sistema |
| 9 | Action | Registrar Solicitud de Eliminación | Sistema |
| 10 | Action | Mostrar mensaje de solicitud pendiente con opción Aceptar | Sistema |
| 11 | Action | Seleccionar "Aceptar" | Actor |
| 12 | Action | Enviar notificación de la solicitud al Administrador | Sistema |
| 13 | Action | Cerrar mensaje y mostrar menú de gestión del cliente | Sistema |
| 14 | Action | Mostrar mensaje de solicitud registrada con opción Aceptar | Sistema |
| 15 | StateNode | Final de actividad (Final) | Sistema |
| 16 | Action | Mostrar mensaje de error de base de datos con opción Aceptar | Sistema |
| 17 | ActionPin | Solicitud de Eliminación | Sistema |
| 18 | Event | Error al conectar a la base de datos | Sistema |
| 19 | InterruptibleActivityRegion | Region Interrumpible | Sistema |
| 20 | Object «datastore» | Solicitud de Eliminación | Sistema |

## Decisiones

- **5. ¿Opción seleccionada?**
  - [Cancelar] → 6. Mostrar mensaje de solicitud cancelada con opción Aceptar
  - [Confirmar] → 7. ¿Ya tiene una solicitud pendiente?
- **7. ¿Ya tiene una solicitud pendiente?**
  - [No] → 9. Registrar Solicitud de Eliminación
  - [Sí] → 10. Mostrar mensaje de solicitud pendiente con opción Aceptar

## Fork / Join

_No hay nodos fork/join._

## Flujos

| Desde | Hacia | Tipo | Guarda / etiqueta |
|---|---|---|---|
| 1 | 2 | ControlFlow |  |
| 2 | 3 | ControlFlow |  |
| 3 | 4 | ControlFlow |  |
| 4 | 5 | ControlFlow |  |
| 5 | 6 | ControlFlow | Cancelar |
| 5 | 7 | ControlFlow | Confirmar |
| 6 | 8 | ControlFlow |  |
| 7 | 9 | ControlFlow | No |
| 7 | 10 | ControlFlow | Sí |
| 8 | 11 | ControlFlow |  |
| 9 | 12 | ControlFlow |  |
| 10 | 8 | ControlFlow |  |
| 11 | 13 | ControlFlow |  |
| 12 | 14 | ControlFlow |  |
| 13 | 15 | ControlFlow |  |
| 14 | 8 | ControlFlow |  |
| 16 | 8 | ControlFlow |  |
| 17 | 20 | ObjectFlow |  |
| 18 | 16 | InterruptFlow |  |

## Diagrama

```mermaid
flowchart TD
    n1876(["1. Inicio (Inicio)"])
    n1865["2. Seleccionar #quot;Ordenar Eliminación de Perfil#quot;"]
    n1866["3. Mostrar confirmación de solicitud con opciones: Confirmar y Cancelar"]
    n1867["4. Seleccionar opción"]
    n1868{{"5. ¿Opción seleccionada?"}}
    n1869["6. Mostrar mensaje de solicitud cancelada con opción Aceptar"]
    n3243{{"7. ¿Ya tiene una solicitud pendiente?"}}
    n2377(["8. Merge"])
    n1870["9. Registrar Solicitud de Eliminación"]
    n3244["10. Mostrar mensaje de solicitud pendiente con opción Aceptar"]
    n2378["11. Seleccionar #quot;Aceptar#quot;"]
    n1872["12. Enviar notificación de la solicitud al Administrador"]
    n2379["13. Cerrar mensaje y mostrar menú de gestión del cliente"]
    n1873["14. Mostrar mensaje de solicitud registrada con opción Aceptar"]
    n1877(["15. Final de actividad (Final)"])
    n1880["16. Mostrar mensaje de error de base de datos con opción Aceptar"]
    n1881["17. Solicitud de Eliminación"]
    n1879["18. Error al conectar a la base de datos"]
    n1878["19. Region Interrumpible"]
    n1871["20. Solicitud de Eliminación"]
    n1865 --> n1866
    n1866 --> n1867
    n1867 --> n1868
    n1868 -->|"Cancelar"| n1869
    n1870 --> n1872
    n1872 --> n1873
    n1876 --> n1865
    n1879 -.-> n1880
    n1881 -.-> n1871
    n1869 --> n2377
    n1873 --> n2377
    n1880 --> n2377
    n2377 --> n2378
    n2378 --> n2379
    n2379 --> n1877
    n1868 -->|"Confirmar"| n3243
    n3243 -->|"No"| n1870
    n3243 -->|"Sí"| n3244
    n3244 --> n2377
```

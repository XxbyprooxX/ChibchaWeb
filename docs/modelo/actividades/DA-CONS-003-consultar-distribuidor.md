<!-- Generado por scripts/ea_export.py desde Nuevo_Modelado_and-CL_29_11_2026_v15.qea. NO EDITAR A MANO: se regenera desde el modelo. -->


# DA-CONS-003 Consultar Distribuidor

- **ID estable:** `DA-CONS-003` · **ea_guid:** `{92CC0B69-702F-A27D-98DC-66A1211A34FD}`
- **Paquete:** Model / Diagrama de actividades / Consultas / CONS-003 Consultar Distribuidor
- **Caso de uso:** CU-CONS-003 Consultar Distribuidor

## Carriles

- **Actor:** nodos 1, 2, 4, 11, 12, 13, 16, 17, 23, 25
- **Sistema:** nodos 3, 5, 6, 7, 8, 9, 10, 14, 15, 18, 19, 20, 21, 22, 24, 26, 27, 28, 29, 30, 31, 32, 33

## Nodos

| # | Tipo | Nombre | Carril |
|---|---|---|---|
| 1 | StateNode | Inicio (Inicio) | Actor |
| 2 | Action | Seleccionar la opcion "Consultar Distribuidores" | Actor |
| 3 | Action | Mostrar formulario de filtros con opciones: Buscar y Limpiar | Sistema |
| 4 | Action | Ingresar criterios de búsqueda y seleccionar "Buscar" | Actor |
| 5 | Action | Capturar datos | Sistema |
| 6 | Action | Ejecutar consulta de Distribuidores | Sistema |
| 7 | Action | Recuperar lista de resultados | Sistema |
| 8 | Decision | ¿Hay algun elemento en la lista? | Sistema |
| 9 | Action | Mostrar mensaje de búsqueda sin resultados con opción Finalizar | Sistema |
| 10 | Action | Mostrar lista de distribuidores con opción Seleccionar | Sistema |
| 11 | Action | Seleccionar "Finalizar" | Actor |
| 12 | Action | Seleccionar Distribuidor de la lista | Actor |
| 13 | StateNode | Final de actividad (Final) | Actor |
| 14 | Action | Mostrar Datos Basicos del Distribuidor | Sistema |
| 15 | Action | Mostrar opciones: Mas Detalles, Salir | Sistema |
| 16 | Action | Seleccionar Opciones | Actor |
| 17 | Decision | ¿Opcion Seleccionada? | Actor |
| 18 | MergeNode | Merge | Sistema |
| 19 | Action | Consultar datos detallados del distribuidor | Sistema |
| 20 | Action | Cerrar consulta y mostrar menú de consultas | Sistema |
| 21 | Action | Mostrar vista detallada del distribuidor con opción Cerrar | Sistema |
| 22 | StateNode | Final de actividad (Final) | Sistema |
| 23 | Action | Seleccionar "Cerrar" | Actor |
| 24 | Action | Mostrar mensaje de error de base de datos con opción Aceptar | Sistema |
| 25 | Action | Seleccionar "Aceptar" | Actor |
| 26 | Action | Cerrar mensaje y mostrar menú de consultas | Sistema |
| 27 | ActionPin | Distribuidor | Sistema |
| 28 | ActionPin | Distribuidor | Sistema |
| 29 | ActionPin | listaResultados | Sistema |
| 30 | ActionPin | listaResultados | Sistema |
| 31 | Event | Error al conectar a la base de datos | Sistema |
| 32 | InterruptibleActivityRegion | Region Interrumpible | Sistema |
| 33 | Object «datastore» | Distribuidor | Sistema |

## Decisiones

- **8. ¿Hay algun elemento en la lista?**
  - [No] → 9. Mostrar mensaje de búsqueda sin resultados con opción Finalizar
  - [Si] → 10. Mostrar lista de distribuidores con opción Seleccionar
- **17. ¿Opcion Seleccionada?**
  - [Salir] → 18. Merge
  - [Mas Detalles] → 19. Consultar datos detallados del distribuidor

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
| 8 | 9 | ControlFlow | No |
| 8 | 10 | ControlFlow | Si |
| 9 | 11 | ControlFlow |  |
| 10 | 12 | ControlFlow |  |
| 11 | 13 | ControlFlow |  |
| 12 | 14 | ControlFlow |  |
| 14 | 15 | ControlFlow |  |
| 15 | 16 | ControlFlow |  |
| 16 | 17 | ControlFlow |  |
| 17 | 18 | ControlFlow | Salir |
| 17 | 19 | ControlFlow | Mas Detalles |
| 18 | 20 | ControlFlow |  |
| 19 | 21 | ControlFlow |  |
| 20 | 22 | ControlFlow |  |
| 21 | 23 | ControlFlow |  |
| 23 | 18 | ControlFlow |  |
| 24 | 25 | ControlFlow |  |
| 25 | 26 | ControlFlow |  |
| 26 | 22 | ControlFlow |  |
| 29 | 30 | ObjectFlow |  |
| 31 | 24 | InterruptFlow |  |
| 33 | 27 | ObjectFlow |  |
| 33 | 28 | ObjectFlow |  |

## Diagrama

```mermaid
flowchart TD
    n1970(["1. Inicio (Inicio)"])
    n1971["2. Seleccionar la opcion #quot;Consultar Distribuidores#quot;"]
    n1973["3. Mostrar formulario de filtros con opciones: Buscar y Limpiar"]
    n1974["4. Ingresar criterios de búsqueda y seleccionar #quot;Buscar#quot;"]
    n1985["5. Capturar datos"]
    n1975["6. Ejecutar consulta de Distribuidores"]
    n1977["7. Recuperar lista de resultados"]
    n1986{{"8. ¿Hay algun elemento en la lista?"}}
    n1987["9. Mostrar mensaje de búsqueda sin resultados con opción Finalizar"]
    n1978["10. Mostrar lista de distribuidores con opción Seleccionar"]
    n1988["11. Seleccionar #quot;Finalizar#quot;"]
    n1981["12. Seleccionar Distribuidor de la lista"]
    n1989(["13. Final de actividad (Final)"])
    n1990["14. Mostrar Datos Basicos del Distribuidor"]
    n1982["15. Mostrar opciones: Mas Detalles, Salir"]
    n1991["16. Seleccionar Opciones"]
    n1992{{"17. ¿Opcion Seleccionada?"}}
    n2469(["18. Merge"])
    n1994["19. Consultar datos detallados del distribuidor"]
    n1993["20. Cerrar consulta y mostrar menú de consultas"]
    n2388["21. Mostrar vista detallada del distribuidor con opción Cerrar"]
    n1972(["22. Final de actividad (Final)"])
    n2389["23. Seleccionar #quot;Cerrar#quot;"]
    n1984["24. Mostrar mensaje de error de base de datos con opción Aceptar"]
    n2390["25. Seleccionar #quot;Aceptar#quot;"]
    n2391["26. Cerrar mensaje y mostrar menú de consultas"]
    n1976["27. Distribuidor"]
    n1995["28. Distribuidor"]
    n2386["29. listaResultados"]
    n2387["30. listaResultados"]
    n1983["31. Error al conectar a la base de datos"]
    n1968["32. Region Interrumpible"]
    n1979["33. Distribuidor"]
    n1970 --> n1971
    n1971 --> n1973
    n1973 --> n1974
    n1974 --> n1985
    n1975 --> n1977
    n1977 --> n1986
    n1978 --> n1981
    n1979 -.-> n1976
    n1979 -.-> n1995
    n1981 --> n1990
    n1982 --> n1991
    n1983 -.-> n1984
    n1985 --> n1975
    n1986 -->|"No"| n1987
    n1986 -->|"Si"| n1978
    n1987 --> n1988
    n1988 --> n1989
    n1990 --> n1982
    n1991 --> n1992
    n1992 -->|"Salir"| n2469
    n1992 -->|"Mas Detalles"| n1994
    n1993 --> n1972
    n2386 -.-> n2387
    n1994 --> n2388
    n2388 --> n2389
    n2389 --> n2469
    n1984 --> n2390
    n2390 --> n2391
    n2391 --> n1972
    n2469 --> n1993
```

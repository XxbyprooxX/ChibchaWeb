<!-- Generado por scripts/ea_export.py desde Nuevo_Modelado_and-CL_29_11_2026_v15.qea. NO EDITAR A MANO: se regenera desde el modelo. -->


# DA-CONS-002 Consultar Cliente

- **ID estable:** `DA-CONS-002` · **ea_guid:** `{AAC57237-F64A-75B8-9553-A3C5E0421CD4}`
- **Paquete:** Model / Diagrama de actividades / Consultas / CONS-002 Consultar Cliente
- **Caso de uso:** CU-CONS-002 Consultar Cliente

## Carriles

- **Actor:** nodos 1, 2, 4, 11, 12, 13, 16, 17, 23, 25
- **Sistema:** nodos 3, 5, 6, 7, 8, 9, 10, 14, 15, 18, 19, 20, 21, 22, 24, 26, 27, 28, 29, 30, 31, 32, 33

## Nodos

| # | Tipo | Nombre | Carril |
|---|---|---|---|
| 1 | StateNode | Inicio (Inicio) | Actor |
| 2 | Action | Seleccionar la opcion "Consultar Clientes" | Actor |
| 3 | Action | Mostrar formulario de filtros con opciones: Buscar y Limpiar | Sistema |
| 4 | Action | Ingresar criterios de búsqueda y seleccionar "Buscar" | Actor |
| 5 | Action | Capturar datos | Sistema |
| 6 | Action | Ejecutar consulta de Clientes | Sistema |
| 7 | Action | Recuperar lista de resultados | Sistema |
| 8 | Decision | ¿Hay algun elemento en la lista? | Sistema |
| 9 | Action | Mostrar mensaje de búsqueda sin resultados con opción Finalizar | Sistema |
| 10 | Action | Mostrar lista de clientes con opción Seleccionar | Sistema |
| 11 | Action | Seleccionar "Finalizar" | Actor |
| 12 | Action | Seleccionar Cliente de la lista | Actor |
| 13 | StateNode | Final de actividad (Final) | Actor |
| 14 | Action | Mostrar Datos Basicos del Cliente | Sistema |
| 15 | Action | Mostrar opciones: Mas Detalles, Salir | Sistema |
| 16 | Action | Seleccionar Opciones | Actor |
| 17 | Decision | ¿Opcion Seleccionada? | Actor |
| 18 | MergeNode | Merge | Sistema |
| 19 | Action | Consultar datos detallados del cliente | Sistema |
| 20 | Action | Cerrar consulta y mostrar menú de consultas | Sistema |
| 21 | Action | Mostrar vista detallada del cliente con opción Cerrar | Sistema |
| 22 | StateNode | Final de actividad (Final) | Sistema |
| 23 | Action | Seleccionar "Cerrar" | Actor |
| 24 | Action | Mostrar mensaje de error de base de datos con opción Aceptar | Sistema |
| 25 | Action | Seleccionar "Aceptar" | Actor |
| 26 | Action | Cerrar mensaje y mostrar menú de consultas | Sistema |
| 27 | ActionPin | Cliente | Sistema |
| 28 | ActionPin | Cliente | Sistema |
| 29 | ActionPin | listaResultados | Sistema |
| 30 | ActionPin | listaResultados | Sistema |
| 31 | Event | Error al conectar a la base de datos | Sistema |
| 32 | InterruptibleActivityRegion | Region Interrumpible | Sistema |
| 33 | Object «datastore» | Cliente | Sistema |

## Decisiones

- **8. ¿Hay algun elemento en la lista?**
  - [No] → 9. Mostrar mensaje de búsqueda sin resultados con opción Finalizar
  - [Si] → 10. Mostrar lista de clientes con opción Seleccionar
- **17. ¿Opcion Seleccionada?**
  - [Salir] → 18. Merge
  - [Mas Detalles] → 19. Consultar datos detallados del cliente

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
    n1999(["1. Inicio (Inicio)"])
    n2000["2. Seleccionar la opcion #quot;Consultar Clientes#quot;"]
    n2002["3. Mostrar formulario de filtros con opciones: Buscar y Limpiar"]
    n2003["4. Ingresar criterios de búsqueda y seleccionar #quot;Buscar#quot;"]
    n2014["5. Capturar datos"]
    n2004["6. Ejecutar consulta de Clientes"]
    n2006["7. Recuperar lista de resultados"]
    n2015{{"8. ¿Hay algun elemento en la lista?"}}
    n2016["9. Mostrar mensaje de búsqueda sin resultados con opción Finalizar"]
    n2007["10. Mostrar lista de clientes con opción Seleccionar"]
    n2017["11. Seleccionar #quot;Finalizar#quot;"]
    n2010["12. Seleccionar Cliente de la lista"]
    n2018(["13. Final de actividad (Final)"])
    n2019["14. Mostrar Datos Basicos del Cliente"]
    n2011["15. Mostrar opciones: Mas Detalles, Salir"]
    n2020["16. Seleccionar Opciones"]
    n2021{{"17. ¿Opcion Seleccionada?"}}
    n2470(["18. Merge"])
    n2023["19. Consultar datos detallados del cliente"]
    n2022["20. Cerrar consulta y mostrar menú de consultas"]
    n2382["21. Mostrar vista detallada del cliente con opción Cerrar"]
    n2001(["22. Final de actividad (Final)"])
    n2383["23. Seleccionar #quot;Cerrar#quot;"]
    n2013["24. Mostrar mensaje de error de base de datos con opción Aceptar"]
    n2384["25. Seleccionar #quot;Aceptar#quot;"]
    n2385["26. Cerrar mensaje y mostrar menú de consultas"]
    n2005["27. Cliente"]
    n2027["28. Cliente"]
    n2380["29. listaResultados"]
    n2381["30. listaResultados"]
    n2012["31. Error al conectar a la base de datos"]
    n1997["32. Region Interrumpible"]
    n2008["33. Cliente"]
    n1999 --> n2000
    n2000 --> n2002
    n2002 --> n2003
    n2003 --> n2014
    n2004 --> n2006
    n2006 --> n2015
    n2007 --> n2010
    n2008 -.-> n2005
    n2008 -.-> n2027
    n2010 --> n2019
    n2011 --> n2020
    n2012 -.-> n2013
    n2014 --> n2004
    n2015 -->|"No"| n2016
    n2015 -->|"Si"| n2007
    n2016 --> n2017
    n2017 --> n2018
    n2019 --> n2011
    n2020 --> n2021
    n2021 -->|"Salir"| n2470
    n2021 -->|"Mas Detalles"| n2023
    n2022 --> n2001
    n2380 -.-> n2381
    n2023 --> n2382
    n2382 --> n2383
    n2383 --> n2470
    n2013 --> n2384
    n2384 --> n2385
    n2385 --> n2001
    n2470 --> n2022
```

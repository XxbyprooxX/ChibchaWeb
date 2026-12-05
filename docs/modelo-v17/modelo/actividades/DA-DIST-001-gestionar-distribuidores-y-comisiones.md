<!-- Generado por scripts/ea_export.py desde Nuevo_Modelado_and-CL_05_12_2026_v17.qea. NO EDITAR A MANO: se regenera desde el modelo. -->


# DA-DIST-001 Gestionar Distribuidores y Comisiones

- **ID estable:** `DA-DIST-001` · **ea_guid:** `{A0D122AB-E2B3-13AC-AEB9-2F8EB4543DFC}`
- **Paquete:** Model / Diagrama de actividades / Distribuidores y Comisiones / DIST-001 Gestionar Distribuidores y Comisiones
- **Caso de uso:** CU-DIST-001 Gestionar Distribuidores y Comisiones

## Carriles

- **Actor:** nodos 1, 2
- **Sistema:** nodos 3, 4

## Nodos

| # | Tipo | Nombre | Carril |
|---|---|---|---|
| 1 | StateNode | Inicio (Inicio) | Actor |
| 2 | Action | Selecciona la opcion "Gestionar Distribuidor" | Actor |
| 3 | Action | Mostrar opciones: Crear Perfil Distribuidor, Modificar Perfil Distribuidor, Eliminar Perfil Distribuidor, Generar Cheque a Distribuidor | Sistema |
| 4 | StateNode | Final de actividad (FInal) | Sistema |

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

## Diagrama

```mermaid
flowchart TD
    n2044(["1. Inicio (Inicio)"])
    n2046["2. Selecciona la opcion #quot;Gestionar Distribuidor#quot;"]
    n2047["3. Mostrar opciones: Crear Perfil Distribuidor, Modificar Perfil Distribuidor, Eliminar Perfil Distribuidor, Generar Cheque a Distribuidor"]
    n2045(["4. Final de actividad (FInal)"])
    n2044 --> n2046
    n2046 --> n2047
    n2047 --> n2045
```

<!-- Generado por scripts/ea_export.py desde Nuevo_Modelado_and-CL_01_12_2026_v16.qea. NO EDITAR A MANO: se regenera desde el modelo. -->


# DA-PAG-001 Gestionar Pagos Y Facturacion

- **ID estable:** `DA-PAG-001` · **ea_guid:** `{E5E4A30A-C4EE-40f4-9940-BBB5B6C8EDEB}`
- **Paquete:** Model / Diagrama de actividades / Pagos y Facturacion / PAG-001 Gestionar Pagos Y Facturacion
- **Caso de uso:** CU-PAG-001 Gestionar Pagos Y Facturacion

## Carriles

- **Actor:** nodos 1, 2
- **Sistema:** nodos 3, 4

## Nodos

| # | Tipo | Nombre | Carril |
|---|---|---|---|
| 1 | StateNode | Inicio (Inicio) | Actor |
| 2 | Action | Seleccionar la opcion "Gestionar Pagos Y Facturacion" | Actor |
| 3 | Action | Mostrar opcion Cargar Pago a Tarjeta de Credito | Sistema |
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
    n616(["1. Inicio (Inicio)"])
    n618["2. Seleccionar la opcion #quot;Gestionar Pagos Y Facturacion#quot;"]
    n620["3. Mostrar opcion Cargar Pago a Tarjeta de Credito"]
    n617(["4. Final de actividad (FInal)"])
    n618 --> n620
    n616 --> n618
    n620 --> n617
```

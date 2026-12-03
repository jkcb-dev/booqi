# T-006 — Dominio de la reserva

- **Estado:** done
- **Rol:** Nara
- **Contexto:** customer
- **Depende de:** ninguno
- **Bloquea:** ninguno
- **Doc:** docs/domain/customer-flow.md § Grupo 2 y Grupo 3; docs/DOMAIN.md § Scheduling
- **Verificación:** n/a
- **Compuertas:** calidad: no · seguridad: no · qa: no · git: no · ci: no
- **Origen:** BACKLOG.md

## Descripción

El legado pedía `Booking`, `TimeSlot`, disponibilidad, un repositorio remote-first sin caché, y los casos de uso de crear reserva y de ver huecos. Eso está: agregado `Booking`, `SolicitarReserva`, `ObtenerTimeSlotsDisponibles`, con datasource falso.

## Fuera de alcance

Caché local del historial (T-011) y el backend real (T-015).

## Decisiones

Remote-first se mantiene. No se agrega caché a la disponibilidad. Los nombres ingleses del legado no se restauran.

## Bitácora

| Cuándo | De | A | Rol | Motivo |
|---|---|---|---|---|
| 2026-12-03 | — | done | Clara | Cerrado al ordenar el backlog legado: el trabajo ya está en el repo. |

## Revisión

## Seguridad

## Verificación

## QA

## Git

- Rama:
- Commit:
- PR:

## CI

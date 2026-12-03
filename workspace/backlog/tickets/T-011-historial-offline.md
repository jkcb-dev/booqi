# T-011 — Historial de reservas offline

- **Estado:** to-do
- **Rol:** Nara
- **Contexto:** customer
- **Depende de:** T-014
- **Bloquea:** ninguno
- **Doc:** docs/domain/customer-flow.md § Grupo 3; BACKLOG.md § Feature: My Bookings
- **Verificación:** `scripts/verify.sh domain data`
- **Worktree:** `../Booqi-wt/T-011`, rama `feature/T-011-historial-offline`. No se crea hasta que T-014 esté en `done`.
- **Compuertas:** calidad: sí · seguridad: no · qa: sí · git: sí · ci: no
- **Origen:** BACKLOG.md

## Descripción

Caché local-first del historial del Cliente, con sincronización en segundo plano, para que Mis reservas funcione sin red. `VerHistorialReservas` ya existe y lee el remoto (hoy falso). Este ticket agrega la caché, no el caso de uso ni la pantalla.

## Fuera de alcance

La lista (T-012, hecha) y reemplazar el remoto falso (T-015). La disponibilidad de horarios sigue remote-first, sin caché.

## Decisiones

La sync lee `BookingRemoteDataSource`. Mientras T-015 no aterrice, ese remoto es el falso. El esquema local sale de T-014. Sin T-014 no se empieza.

## Encargo

- **Para:** nadie todavía
- **Worktree:** no crear
- **Haz:** esperar. T-014 tiene que estar en `done`.
- **No hagas:** abrir `../Booqi-wt/T-011`.
- **Listo cuando:** Clara reemplace este Encargo y te nombre.

## Bitácora

| Cuándo | De | A | Rol | Motivo |
|---|---|---|---|---|
| 2026-12-03 | — | to-do | Clara | Ticket abierto al ordenar el legado. La casilla seguía vacía y el repositorio no tiene caché local. |

## Revisión

## Seguridad

## Verificación

## QA

## Git

- Rama:
- Commit:
- PR:

## CI

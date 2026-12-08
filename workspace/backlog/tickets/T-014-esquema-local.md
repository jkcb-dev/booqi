# T-014 — Primer esquema SQLDelight

- **Estado:** to-do
- **Rol:** Nara
- **Contexto:** cross-cutting
- **Depende de:** ninguno
- **Bloquea:** T-011, T-015
- **Doc:** docs/DATABASE.md; docs/ARCHITECTURE.md
- **Verificación:** `scripts/verify.sh core/database data domain`
- **Worktree:** `../Booqi-wt/T-014`, rama `feature/T-014-esquema-local`, desde `origin/main`. No compartir el turno con T-015.
- **Compuertas:** calidad: sí · seguridad: no · qa: no · git: sí · ci: no
- **Origen:** BACKLOG.md

## Descripción

El primer esquema SQLDelight de verdad en `core:database`. Hoy solo está la fábrica del driver, sin archivos `.sq`. El primer cliente es el historial offline (T-011). El esquema sigue el modelo de `docs/DATABASE.md` en lo que esa caché necesita, no el backend entero.

## Fuera de alcance

RLS, Supabase y reemplazar los datasources remotos falsos. Eso es T-015.

## Decisiones

Sin esquema no hay T-011. No se anticipan tablas que la caché del historial no lee.

## Encargo

- **For:** Nara (`/nara`)
- **Worktree:** `../Booqi-wt/T-014`, branch `feature/T-014-esquema-local`, from `origin/main`. Copy `local.properties` from the main clone.
- **Read:** `docs/DATABASE.md` (the `BOOKINGS` table only), `domain/src/commonMain/kotlin/corp/khin/solutions/booqi/domain/model/Booking.kt`, `domain/src/commonMain/kotlin/corp/khin/solutions/booqi/domain/model/BookingHistory.kt`, `core/database/build.gradle.kts`. Nothing else.
- **Already decided:** one SQLDelight table, `bookingHistory`, in `core/database`. Columns match `Booking`, not the rest of the Postgres schema: `id`, `providerId`, `serviceId`, `customerId`, `scheduledAt`, `durationMinutesSnapshot`, `priceCentsSnapshot`, `requestedAt`, `status`, `deliveryAddressLine`, `deliveryAddressLat`, `deliveryAddressLng`, `customerNote`, `reasonCode`, `reasonNote`, `ratingStars`, `ratingComment`, `respondedAt`, `completedAt`, `customerNameSnapshot`, `serviceTitleSnapshot`, `providerNameSnapshot`. Nullable where `Booking` is nullable. No Supabase, no RLS, no other tables.
- **Do:** add that `.sq` file and the driver wiring the module already expects.
- **Do not:** Supabase, RLS, replace fake datasources, UI, or a commit. Do not open the T-015 worktree.
- **Done when:** `scripts/verify.sh core/database data domain` prints `RESULT: OK` and that line is in `## Verificación`, the state is `in-review`, and this Encargo names Vera (`/vera`) on the same worktree.

## Bitácora

| Cuándo | De | A | Rol | Motivo |
|---|---|---|---|---|
| 2026-12-03 | — | to-do | Clara | Ticket abierto al ordenar el legado. No hay archivos `.sq` en el repo. |

## Revisión

## Seguridad

## Verificación

## QA

## Git

- Rama:
- Commit:
- PR:

## CI

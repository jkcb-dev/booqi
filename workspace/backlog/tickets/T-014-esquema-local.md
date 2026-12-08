# T-014 — Primer esquema SQLDelight

- **Estado:** done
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

closed

## Bitácora

| Cuándo | De | A | Rol | Motivo |
|---|---|---|---|---|
| 2026-12-03 | — | to-do | Clara | Ticket abierto al ordenar el legado. No hay archivos `.sq` en el repo. |
| 2026-12-08 21:54 | to-do | in-progress | Nara | Started the first SQLDelight schema: one `bookingHistory` table in `core/database`. |
| 2026-12-08 22:07 | in-progress | in-review | Nara | Schema and driver wiring are in. `scripts/verify.sh core/database data domain` printed `RESULT: OK`. |
| 2026-12-08 22:08 | in-review | ready-for-test | Vera | Accepted. One `bookingHistory` table, no adapters, no queries. `seguridad`, `qa`, and `ci` are no. |
| 2026-12-08 22:15 | ready-for-test | done | Clara | Happy path. One commit on `feature/T-014-esquema-local`. `ci` is no, so no checks. Not merged to `main`. |

## Revisión

Accepted, 2026-12-08 22:08. The uncommitted diff is the first SQLDelight schema and the driver call that opens it. `scripts/verify.sh core/database data domain` already printed `RESULT: OK`.

`BookingHistory.sq` is one table, `bookingHistory`, in `core:database`. The columns and nullability match `Booking`: required ids, `scheduledAt`, the two snapshot ints, `requestedAt`, and `status`; nullable address, note, reason, rating, `respondedAt`, `completedAt`, and the three name snapshots. `durationMinutesSnapshot`, `priceCentsSnapshot`, and `ratingStars` are `INTEGER AS Int`. `scheduledAt` and the instants are `TEXT`. Address latitude and longitude are `REAL`, which SQLDelight maps to `Double`, the type on `Address`. There are no queries, and `openBookingHistoryDatabase` calls `BookingHistoryDatabase(driver)` with no column adapters. The SQLDelight block in `core/database/build.gradle.kts` names that generated database and keeps the existing package. `Booking.kt` is unchanged.

Rules that hold: the schema stays in `core:database`, which is already in the architecture table. Common code does not call Android or iOS APIs, and the platform factories are untouched. Nothing imports another feature, domain types, or a datasource. No `Destination`, `InitKoin.kt`, or `App.kt` edit. No hardcoded user or provider id, no new Gradle module, no Supabase. Address, reason, and rating are columns, not nested aggregates. `Booking` still points at service and provider by id, and the snapshot columns are frozen values. Status transitions stay on `Booking`. The ticket has no use-case scenario, so the empty `core/database` test source set is not a gap.

## Seguridad

## Verificación

`scripts/verify.sh core/database data domain` (2026-12-08 22:07):

```
core/database        testAndroidHostTest        0 tests  0 failures  0 errors  <-- CHECK
core/database        iosSimulatorArm64Test      0 tests  0 failures  0 errors  <-- CHECK
data                 testAndroidHostTest       72 tests  0 failures  0 errors
data                 iosSimulatorArm64Test      0 tests  0 failures  0 errors  <-- CHECK
domain               testAndroidHostTest      340 tests  0 failures  0 errors
domain               iosSimulatorArm64Test      0 tests  0 failures  0 errors  <-- CHECK
RESULT: OK
```

`core/database` has no test sources. iOS simulator tests are disabled on this Linux host; Gradle still exited 0.

## QA

## Git

- Rama: `feature/T-014-esquema-local`
- Commit: the single commit on that branch
- PR: https://github.com/jkcb-dev/booqi/compare/main...feature/T-014-esquema-local

## CI

no checks

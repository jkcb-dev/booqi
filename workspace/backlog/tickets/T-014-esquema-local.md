# T-014 — Primer esquema SQLDelight

- **Estado:** to-do
- **Rol:** Nara
- **Contexto:** cross-cutting
- **Depende de:** ninguno
- **Bloquea:** T-011, T-015
- **Doc:** docs/DATABASE.md; docs/ARCHITECTURE.md
- **Verificación:** `scripts/verify.sh core/database data domain`
- **Worktree:** `../Booqi-wt/T-014`, rama `feature/T-014-esquema-local`, desde `origin/main`. No compartir el turno con T-015.
- **Compuertas:** calidad: sí · seguridad: no · qa: sí · git: sí · ci: sí
- **Origen:** BACKLOG.md

## Descripción

El primer esquema SQLDelight de verdad en `core:database`. Hoy solo está la fábrica del driver, sin archivos `.sq`. El primer cliente es el historial offline (T-011). El esquema sigue el modelo de `docs/DATABASE.md` en lo que esa caché necesita, no el backend entero.

## Fuera de alcance

RLS, Supabase y reemplazar los datasources remotos falsos. Eso es T-015.

## Decisiones

Sin esquema no hay T-011. No se anticipan tablas que la caché del historial no lee.

## Encargo

- **Para:** Nara (`/nara`)
- **Worktree:** `../Booqi-wt/T-014`, rama `feature/T-014-esquema-local`, desde `origin/main`. Copia `local.properties` del clone principal.
- **Haz:** el primer esquema SQLDelight en `core:database`, solo las tablas que el historial de reservas de T-011 va a leer. La forma de esas filas sale de `docs/DATABASE.md` y de lo que `VerHistorialReservas` ya devuelve.
- **No hagas:** Supabase, RLS, reemplazar datasources falsos, UI, ni commit. No abras el worktree de T-015.
- **Listo cuando:** `scripts/verify.sh core/database data domain` imprime `RESULT: OK` y esa línea está en `## Verificación`, el estado es `in-review`, y este Encargo ya nombra a Vera (`/vera`) en el mismo worktree.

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

# T-015 — Datasources reales en Supabase

- **Estado:** to-do
- **Rol:** Nara
- **Contexto:** cross-cutting
- **Depende de:** T-014
- **Bloquea:** ninguno
- **Doc:** docs/DATABASE.md; docs/DOMAIN.md
- **Verificación:** `scripts/verify.sh data domain`
- **Worktree:** `../Booqi-wt/T-015`, rama `feature/T-015-backend-supabase`, desde `origin/main`. No compartir el turno con T-014: los dos pueden tocar el catálogo de versiones.
- **Compuertas:** calidad: sí · seguridad: sí · qa: sí · git: sí · ci: no
- **Origen:** BACKLOG.md

## Descripción

La decisión de backend ya está tomada: Supabase. Este ticket reemplaza los datasources en memoria por el remoto real, en los repositorios que hoy fingen la red. Incluye el contrato de RLS que `docs/DATABASE.md` deja pendiente: un proveedor solo ve sus reservas y un cliente solo las suyas.

## Fuera de alcance

El esquema SQLDelight (T-014) y la caché del historial (T-011). Tampoco los SDK nativos de Google, Facebook y Apple: el legado no los pide y no se anticipan.

## Decisiones

Seguridad es sí porque hay auth, RLS y secretos. El nombre del secreto se pide si falta. El valor no se escribe en el ticket. Los falsos se quedan hasta que este ticket los sustituya, y se marcan como temporales.

## Encargo

- **Para:** nadie todavía
- **Worktree:** no crear
- **Haz:** esperar. T-014 tiene que estar en `done`.
- **No hagas:** abrir `../Booqi-wt/T-015` ni tocar datasources.
- **Listo cuando:** Clara reemplace este Encargo y te nombre.

## Bitácora

| Cuándo | De | A | Rol | Motivo |
|---|---|---|---|---|
| 2026-12-03 | — | to-do | Clara | Ticket abierto al ordenar el legado. `FakeBookingRemoteDataSource` y los otros falsos siguen cableados. |

## Revisión

## Seguridad

## Verificación

## QA

## Git

- Rama:
- Commit:
- PR:

## CI

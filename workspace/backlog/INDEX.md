# Backlog

Fuente de verdad: el archivo de cada ticket en `tickets/`. Esta tabla la
mantiene Clara. Un ticket por tarea del `BACKLOG.md` legado, con el estado
que el código tiene hoy.

| Id | Título | Estado | Rol | Depende de |
|---|---|---|---|---|
| T-001 | Esqueleto de Browse | done | Clara | ninguno |
| T-002 | Catálogo de Browse | done | Nara | ninguno |
| T-003 | Pantallas de Browse | done | Lina | ninguno |
| T-004 | Bootstrap de Android e iOS | done | Noa | ninguno |
| T-005 | Navegación del flujo de reserva | done | Clara | ninguno |
| T-006 | Dominio de la reserva | done | Nara | ninguno |
| T-007 | Pantallas del flujo de reserva | done | Lina | ninguno |
| T-008 | Plataforma del flujo de reserva | done | Noa | ninguno |
| T-009 | Perfil público del proveedor | done | Nara | ninguno |
| T-010 | Pantalla del perfil público | done | Lina | ninguno |
| T-011 | Historial de reservas offline | to-do | Nara | T-014 |
| T-012 | Lista de Mis reservas | done | Lina | ninguno |
| T-013 | Tokens reales del design system | done | Lina | ninguno |
| T-014 | Primer esquema SQLDelight | done | Nara | ninguno |
| T-015 | Datasources reales en Supabase | to-do | Nara | T-014 |
| T-016 | Documentar el hook de graphify | done | Clara | ninguno |

Siguiente id: `T-017`.

Abiertos: T-011 y T-015. T-014 está `done` en `feature/T-014-esquema-local`, todavía sin merge a `main`. Esos dos no abren worktree hasta que esa rama esté en `main`.

# Lo que esta mesa todavía no cubre

Roles que ya operan: arquitecto, domain-data, compose-ui, platform-integration,
calidad de código, git-flow. Estos huecos son reales. No son roles todavía.

## Aceptación de producto

`ready-for-test` hoy lo cierra quien corre `scripts/verify.sh` y, si el ticket
es visible, quien corre el simulador. Eso demuestra que compila y que los
tests escritos pasan. No hay un rol que recorra el escenario Gherkin en la
app y diga si el comportamiento es el del flow doc. Hace falta un rol de QA
cuando el slice ya se deja usar de punta a punta. Hasta entonces el criterio
está en el ticket: la línea `RESULT: OK` y, en wiring, la captura del
simulador que ya exige `docs/DEVELOPMENT.md`.

## CI después del push

Git-flow abre el PR y se detiene. Si el check de GitHub falla, nadie tiene
la orden de leer el log, pasar el ticket a `blocked` y devolverlo al dueño.
Ese paso puede vivir en git-flow (vigilar el check y notificar) sin darle
permiso de arreglar el código.

## Merge

`done` deja el PR abierto a propósito. Mergear a `main` sigue siendo la
decisión de una persona: un squash en el orden equivocado ya rompió `main`
(#47 antes de #48). No es un olvido del protocolo.

## Seguridad en el límite de confianza

Calidad mira patrones del código. No sustituye una revisión de auth, RLS y
secretos cuando llegue Supabase (#27) o los SDK de Google, Facebook y Apple.
Ese ticket debería pasar por una revisión de seguridad aparte, no por el
checklist general.

## Diseño

Compose UI construye contra `docs/design/SCREENS.md` y
`docs/design/DESIGN_SYSTEM.md`. Si Figma cambia, ningún rol tiene la tarea de
traer esos docs al día antes de partir tickets. El arquitecto no debería
inventar pantallas para tapar ese hueco: escala, porque es una contradicción
entre el pedido y la referencia visual.

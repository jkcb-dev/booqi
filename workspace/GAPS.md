# Lo que falta para que la mesa rinda

Cuatro arreglos. El primero lo hace una persona del repo. Los otros tres son
cambios de protocolo, chicos, y se hacen después de que esta rama esté en
`main`.

## 1. Llevar `cursor/agent-workspace-mesa-ad95` a `main`

La rama está pusheada. Un worktree que sale de `origin/main` hoy no ve
`.cursor/agents/` ni `workspace/`, así que el Encargo no existe para quien
trabaja desde `main`.

Plan. Quien tenga permiso de escritura abre y mergea:

https://github.com/jkcb-dev/booqi/compare/main...cursor/agent-workspace-mesa-ad95?expand=1

Esta sesión no puede. GitHub responde `must be a collaborator` y el token
solo tiene `pull`. No se pushea directo a `main` y no se reescribe historia.
El merge es un merge commit o un squash de la persona dueña, en este orden:
esta rama primero, y recién después cualquier ticket de producto.

## 2. Clara lee un checkout donde el ticket no se mueve

El dueño y las compuertas escriben el ticket y la notificación dentro de
`../Booqi-wt/<id>`. Clara orquesta en el checkout raíz. Esos archivos no
aparecen ahí hasta el commit de Lía, o sea al final.

Plan. En `workspace/PROTOCOL.md`, una sección corta: mientras el ticket no
está `done`, la copia viva es la del worktree. Clara lee el ticket, el
Encargo y la notificación en `../Booqi-wt/<id>/workspace/`, y solo entonces
actualiza `backlog/INDEX.md` en su checkout. No espera a ver el cambio en
el árbol donde ella está parada.

## 3. Un ticket de código despierta seis veces

Cursor no deja que un rol lanzado lance al siguiente. Clara tiene que
despertar al dueño, a Vera, a Nora, a Rita, a Lía y a Leo. Nora ya se salta
cuando `seguridad` es `no`. Leo, en este repo, no tiene workflows que leer.

Plan. Mientras no exista `.github/workflows/`, la compuerta `ci` se escribe
`no`. Lía, al dejar el PR abierto, pasa el ticket a `done` y anota "sin
checks". Leo no se lanza. El día que se pida GitHub Actions, ese pedido es
un ticket propio: agrega el workflow, y a partir de ahí `ci` vuelve a `sí`
y solo Leo pone `done`. No se agrega el workflow en este arreglo.

## 4. La cola de producto sigue parada

T-014 (esquema SQLDelight) está en `to-do` con Encargo para Nara. T-011 y
T-015 dicen que no se abren hasta que T-014 esté `done`.

Plan. No es un defecto de la mesa. Cuando el punto 1 esté en `main` y el
punto 2 esté escrito, Clara lanza a Nara con la ruta de T-014. Nada más.

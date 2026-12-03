# Lo que esta mesa todavía no cubre

Los pasos que estaban sueltos ya tienen rol: diseño, seguridad, QA y CI.
Cada uno hace el suyo y devuelve el ticket al arquitecto.

Queda una decisión fuera de los roles. Mergear a `main` sigue siendo de una
persona: un squash en el orden equivocado ya rompió `main` (#47 antes de
#48). `done` es el PR abierto con la compuerta de CI cerrada, no el merge.

Este repo todavía no tiene workflows en `.github/`. Cuando un PR no tiene
checks, Leo (`/leo`) lo anota como "sin checks" y cierra el ticket. No crea el
workflow. Agregar GitHub Actions es un ticket aparte, de dueño y con sus
propias compuertas, el día que se pida.

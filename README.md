# Booqi

A Kotlin Multiplatform (Android + iOS, Compose Multiplatform UI) two-sided marketplace app: any
User can book services (customer) and optionally also offer them (Provider) — see
[`docs/DOMAIN.md`](docs/DOMAIN.md) for the full ubiquitous-language glossary and domain model.

## Start here

- [`AGENTS.md`](AGENTS.md) — the agent roles and the rules they follow.
- [`docs/DOMAIN.md`](docs/DOMAIN.md) — the product model (DDD): entities, aggregate rules, bounded
  contexts. Read this before touching `domain`/`data`.
- [`docs/domain/provider-flow.md`](docs/domain/provider-flow.md) /
  [`docs/domain/customer-flow.md`](docs/domain/customer-flow.md) — the event list + Gherkin BDD
  scenarios per feature group.
- [`docs/ARCHITECTURE.md`](docs/ARCHITECTURE.md) — the module graph, the `feature:*` consolidation
  policy, and cross-cutting file ownership.
- [`docs/DATABASE.md`](docs/DATABASE.md) — the Supabase/Postgres schema (3NF ER diagram).
- [`docs/design/SCREENS.md`](docs/design/SCREENS.md) /
  [`docs/design/DESIGN_SYSTEM.md`](docs/design/DESIGN_SYSTEM.md) — the Figma screen-to-ticket
  mapping and the Atomic Design token/component catalog.

Work is tracked in GitHub Issues (github.com/jkcb-dev/booqi/issues).
Branching follows GitHub Flow: one `feature/<issue>-<slug>` branch per issue,
PR into `main`. Agents do not commit to `main` and do not merge the PR.

## Module structure

```
feature:browse                                      ← Compose UI: Catalog/discovery (Customer)
              ↓
            domain                                   ← Shared Domain & Data: entities, use cases
              ↓
             data ← repositorios y datasources
              ↓
core:common, core:network, core:database,
core:designsystem, core:navigation
```

`feature:booking` y `feature:provider` ya existen. `androidApp`/`iosApp`/`shared` son
los entry points de plataforma.

## Setup for a fresh clone

This repo uses graphify for an auto-rebuilding knowledge graph on every commit. Git hooks aren't
versioned by git itself, so run once after cloning:

```bash
graphify hook install
```

## Running the apps

- Android app: `./gradlew :androidApp:assembleDebug`
- iOS app: open [`/iosApp`](./iosApp) in Xcode and run it from there, or use the IDE run widget.

## Running tests

- Android tests: `./gradlew :shared:testAndroidHostTest`
- iOS tests: `./gradlew :shared:iosSimulatorArm64Test`
- Static analysis: `./gradlew detekt`

---

Built with [Kotlin Multiplatform](https://www.jetbrains.com/help/kotlin-multiplatform-dev/get-started.html)
and [Compose Multiplatform](https://www.jetbrains.com/lp/compose-multiplatform/).

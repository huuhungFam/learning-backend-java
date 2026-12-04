# One practice app and safe scope

Use one small shop/order backend throughout the route. The two original projects are references: [JPA guide](../../01-springboot-jpa/documents/00_READ_ME_FIRST.md) and [JPA backend pom](../../01-springboot-jpa/backend/pom.xml). The MyBatis project is optional reference, not a prerequisite.

## Where work belongs

New exercises may go under `practice/java-backend/` **after** the learner and tutor agree that source scope. Until then, record a design or requested scope; do not create the learner's solution during curriculum setup. The [practice README](../../practice/README.md) states the same boundary. A lesson does not authorize editing either original backend, changing global configuration, writing a live database or deploying publicly.

Use the [local reference map and small bootstrap steps](REFERENCE_MAP.md) when a lesson first needs source/build files. Add dependencies at the point of use rather than starting with every library.

For each coding/DB lab, record the intended files, contract, JDK/DB versions, exact local database/Compose project/ports, write scope and test/cleanup approach. An agreed multi-step scope stays valid; do not ask permission again for each routine step. Keep actual secrets out of answers and Git.

## Feature spine

| Stages | Small feature/evidence |
| --- | --- |
| S01–S02 | Plain Java stock, basket, code grouping and decimal money |
| S03 | Isolated SQL fixture, schema constraints and reports |
| S04 | In-memory Supplier API and a fixed HTTP/error contract |
| S05 | Supplier persisted with migration, search/page and explicit DTO mapping |
| S06 | Bounded order write/cancel, rollback and real concurrency tests |
| S07 | Auth/permission/ownership matrix and protected order-note operation |
| S08 | Fresh business change, reproducible handover and backend gate |
| S09 | Threat model, one reproduced issue, repair and regression test |
| S10 | External identity via Keycloak; local business ownership remains enforced |
| S11 | Later deployment design or separately authorized cloud lab |

## Requirements versus learner choices

[CONTRACTS](CONTRACTS.md) supplies the default Supplier, order, caller and gate rules. This avoids requiring the learner to guess fields/status codes or wait for a tutor before every task. S04-L02 records a contract table and deliberate choices; later lessons build only the relevant slice. A learner can propose an extension/variant before implementing it; preserve that decision in the TXT and send it to later reviewers. A blank TXT is neither a completed design nor an override of the supplied baseline.

Identity mapping and token/session lifecycle behavior still need actual evidence from the configured provider. External login does not remove business authorization. For later design-only AppSec/cloud tasks, use the [fictional brief](assets/design-brief.md) and mark unimplemented components as planned.

## SQL fixture

[shop-fixture.sql](assets/shop-fixture.sql) is a **new, isolated training schema**, not a migration for either backend. Read it first. Only run it in an explicitly agreed disposable database. It creates schema `learning_path_lab` and stops if that schema already exists; do not delete existing data to make it rerun. It is not executed during document creation.

Expected initial rows: customers 1/2/3; orders 10/11 belong to customer 1, order 12 to customer 2; customer 3 has no order. Order totals from saved item prices are 80.00, 15.00 and 30.00. Current product prices may later change without changing order snapshots. Predict results before executing queries. Invalid-write exercises use a controlled rollback transaction; after a PostgreSQL statement error, rollback/restart the lab transaction before continuing.

After the fixture transaction commits, its `SET LOCAL search_path` ends. Use schema-qualified names such as `learning_path_lab.customers` in later queries, or explicitly set the lab schema for the dedicated connection. Never assume the default/public schema contains the fixture tables.

## Network evidence

Follow URL → DNS → destination address/port → TCP → TLS → HTTP → security filter → controller/service → database. For each failure state the evidence layer, next check and a result that would disprove the hypothesis. Distinguish refused connection, timeout, certificate error, HTTP 401/403, CORS preflight and business failure. Redact tokens/passwords. A hypothetical trace is analysis, not an actual network run.

## Handover evidence

Record requirement, own versus referenced work, schema/migration, run/test commands and working directory, actual JDK/DB versions, redacted request/response, relevant output, known limits and next unfinished step. A claim such as “CI passed” needs the actual workflow run; local tests do not substitute for it. Performance claims need measurements. The learner explains decisions and demonstrates a fresh bounded change before calling the project independent portfolio work.

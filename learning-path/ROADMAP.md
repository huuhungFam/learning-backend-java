# Java Backend → AppSec and IAM → later Cloud

One main backend route: **Java 21 → Spring Boot → Spring Data JPA/Hibernate → PostgreSQL**. Backend is the job target; AppSec and IAM grow from the same practice app. Cloud is a later continuation, including while working.

## Pace and order

Use 60–90 minute meetings, initially about 4–5 meetings per week if comfortable. One lesson can span several meetings; there is no daily completion requirement. Three months is a review point, not a promise to finish all stages. The course has **109 learning units in 11 stages** before repeats and remediation; do not compress them into three months. Keep one main new idea per meeting and stop before fatigue turns work into copying.

| Stage | Focus | Units | Exit evidence |
| --- | --- | --- | --- |
| [S01](stages/S01.md) | Java foundations | 10 | Run a small Java program; explain a reference, a method, a class and a null case without copying logic. |
| [S02](stages/S02.md) | Java for backend work | 11 | Choose List/Set/Map, handle an error, use decimal money and test one boundary; explain one race condition. |
| [S03](stages/S03.md) | SQL and database foundations | 10 | Design constraints and write JOIN/group/page queries; explain an index and migration with real DB evidence when available. |
| [S04](stages/S04.md) | HTTP and Spring Boot APIs | 10 | Build one small API with DTO, validation, consistent errors and clear configuration; diagnose one network case. |
| [S05](stages/S05.md) | JPA and persistence | 12 | Persist a complete Supplier module and explain entity state, SQL, relations, fetch behavior and a bounded query. |
| [S06](stages/S06.md) | Tests transactions and real database behavior | 10 | Write tests that fail when the important rule is removed; demonstrate rollback and one PostgreSQL concurrency case. |
| [S07](stages/S07.md) | Secure backend basics | 8 | Prove authentication, permission and ownership separately; explain token/session expiry and a CORS/CSRF decision. |
| [S08](stages/S08.md) | Delivery and backend job evidence | 8 | Reproduce the practice app from its README; show tests, safe configuration, a small independent change and an honest portfolio. |
| [S09](stages/S09.md) | Security foundations and AppSec | 12 | Write a small threat model and reproduce/fix/test one bounded vulnerability with an evidence-based report. |
| [S10](stages/S10.md) | IAM with Keycloak and OpenID Connect | 10 | Integrate a trusted issuer, verify token claims, enforce ownership, and explain user/service-account lifecycle and logout limits. |
| [S11](stages/S11.md) | Later cloud fundamentals | 8 | Explain a small deployment, workload IAM, network boundaries, secrets, cost and recovery; distinguish design-only from executed cloud evidence. |

## Priorities

Stages S01–S08 establish backend evidence. Basic security is already part of input, query, configuration, permission and test work. After the backend gate, begin role-matched applications if evidence is sufficient; do not wait for cloud or advanced IAM. Stages S09–S10 deepen Security Fundamentals, AppSec and IAM. S11 can wait until work and study capacity allow it.

The old 60/15/10/10/5 proposal is a rough long-term allocation, not a daily timetable. In the first stages most effort goes to Java, SQL, HTTP, JPA and testing. Reserve a little time for English and retrieval practice within the meeting, not as hidden extra hours. No compulsory six-hour exam is retained in this route.

## What changes from the old route

| Old 30-day route | This route |
| --- | --- |
| MyBatis Java 17, then JPA Java 21 | One Java 21/JPA route; MyBatis optional if a job later needs it |
| 5–7 hours per day | Short meetings and split lessons |
| Day-based milestones and final six-hour exam | Stage gates, delayed recall and a split capstone |
| Mainly Vietnamese | Simple English tasks with Vietnamese technical support |
| Basic JWT/permission and Docker/CI | Keep those controls, then extend to AppSec, Keycloak/OIDC and later cloud |
| Existing answer workbooks | Preserved under the old route; new TXT files start blank |

## Scope and future topics

Database, networking, test/debug, concurrency, security controls, Git and clear delivery remain core. Redis, messaging, Kubernetes, advanced system design, SAML/LDAP, SOC and security certifications are deferred topics chosen later from actual role needs. Do not add them by shrinking Java/SQL/test practice.

[Start here](README.md) · [Coverage map](_support/COVERAGE.md) · [Tools](_support/TOOLS.md) · [Sources](_support/RESOURCES.md)

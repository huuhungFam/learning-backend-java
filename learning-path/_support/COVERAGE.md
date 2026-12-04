# Topic and evidence map

This is the permanent course coverage map, not a record of learner results. Each linked lesson supplies its own task and acceptance checks; the stage gate adds an independent attempt and later recall.

| Area | Learning evidence | Gate / later check |
| --- | --- | --- |
| Environment and pending baseline | [S01-L01](../lessons/S01-L01.md), [debugging](../lessons/S01-L09.md) | [S01 gate](../lessons/S01-L10.md) |
| Java types/control/methods/OOP/DI/equality/null/references | [S01](../stages/S01.md) | S01 gate, S02 practice |
| Constructors/access, argument values/reference copying, lambdas and enum states | [S01-L04](../lessons/S01-L04.md)–[S01-L07](../lessons/S01-L07.md), [S02-L07](../lessons/S02-L07.md), [S06-L06](../lessons/S06-L06.md) | Object-state explanation, pipeline and persisted state checks |
| Collections/generics/equals/hashCode/Optional/streams | [S02-L01](../lessons/S02-L01.md)–[S02-L07](../lessons/S02-L07.md) | [S02 gate](../lessons/S02-L11.md) |
| Exceptions, money and time | [S02-L04](../lessons/S02-L04.md)–[S02-L06](../lessons/S02-L06.md) | Order amounts and token boundaries |
| Small DSA/Big O, JVM/reachability, thread races | [S02-L08](../lessons/S02-L08.md)–[S02-L10](../lessons/S02-L10.md) | [S02 gate](../lessons/S02-L11.md), DB concurrency |
| Schema/PK/FK/UNIQUE/CHECK and safe write scope | [S03-L01](../lessons/S03-L01.md)–[S03-L03](../lessons/S03-L03.md) | [S03 gate](../lessons/S03-L10.md) |
| JOIN/NULL/group/HAVING/report/snapshot/paging | [S03-L04](../lessons/S03-L04.md)–[S03-L08](../lessons/S03-L08.md) | Fresh query in S03 gate; JPA query comparison |
| Index/EXPLAIN and migrations | [S03-L09](../lessons/S03-L09.md)–[S03-L10](../lessons/S03-L10.md) | S05/S08 migrations and PostgreSQL evidence |
| DNS/TCP/TLS/ports/timeouts/HTTP | [S04-L01](../lessons/S04-L01.md), [S04-L02](../lessons/S04-L02.md), [S04-L09](../lessons/S04-L09.md) | [S04 gate](../lessons/S04-L10.md), Docker networking |
| Spring DI/MVC/layers/DTO/validation/errors/configuration | [S04-L03](../lessons/S04-L03.md)–[S04-L08](../lessons/S04-L08.md) | S04 gate and persistent Supplier |
| JPA entity/state/persist/merge/context/flush/dirty checking | [S05-L01](../lessons/S05-L01.md)–[S05-L04](../lessons/S05-L04.md) | [S05 gate](../lessons/S05-L12.md), fresh-context integration |
| Relations/cascade/orphans/lazy/N+1/projections | [S05-L05](../lessons/S05-L05.md)–[S05-L08](../lessons/S05-L08.md) | S05 gate SQL evidence |
| JPQL/binding/filter/page/count/sort/versioning | [S05-L09](../lessons/S05-L09.md)–[S05-L11](../lessons/S05-L11.md) | S05 gate, stale update |
| Unit/Mockito/MVC/integration/meaningful assertions | [S06-L01](../lessons/S06-L01.md)–[S06-L05](../lessons/S06-L05.md) | [S06 gate](../lessons/S06-L10.md), rule-removal check |
| Rollback/proxy/self-invocation/isolation/locks/deadlocks | [S06-L06](../lessons/S06-L06.md)–[S06-L08](../lessons/S06-L08.md) | S06 gate on PostgreSQL; no H2 equivalence claim |
| Authentication/passwords/session/JWT/refresh/logout | [S07-L01](../lessons/S07-L01.md)–[S07-L05](../lessons/S07-L05.md) | [S07 gate](../lessons/S07-L08.md), IAM token tests |
| Permission/ownership/401/403/CORS/CSRF/cookies | [S07-L01](../lessons/S07-L01.md), [S07-L06](../lessons/S07-L06.md)–[S07-L07](../lessons/S07-L07.md) | S07 gate allowed/denied matrix |
| Git/Linux/Docker/Compose/CI/configuration | [S08-L01](../lessons/S08-L01.md)–[S08-L05](../lessons/S08-L05.md) | [S08 backend gate](../lessons/S08-L08.md) |
| Logs/health/metrics/recovery/portfolio/interviews/JDs | [S08-L06](../lessons/S08-L06.md)–[S08-L07](../lessons/S08-L07.md) | Reproducible handover and role-matched evidence |
| CIA/assets/risk/crypto/TLS/threat modeling | [S09-L01](../lessons/S09-L01.md)–[S09-L03](../lessons/S09-L03.md) | [S09 repair gate](../lessons/S09-L12.md) |
| Access control/injection/XSS/CSRF/SSRF/files/business logic | [S09-L04](../lessons/S09-L04.md)–[S09-L09](../lessons/S09-L09.md) | Reproduce → fix → regression test |
| Dependencies/secrets/secure change process/proxy/scanner/ASVS | [S09-L10](../lessons/S09-L10.md)–[S09-L12](../lessons/S09-L12.md) | Versioned finding, triage, report and retest |
| OAuth/OIDC/PKCE/discovery/JWKS/token claims | [S10-L01](../lessons/S10-L01.md)–[S10-L04](../lessons/S10-L04.md) | [S10 IAM gate](../lessons/S10-L10.md) |
| Scopes/roles/authorities/issuer+sub/ownership/service accounts/API keys | [S10-L05](../lessons/S10-L05.md)–[S10-L07](../lessons/S10-L07.md) | IAM gate human/machine caller matrix |
| SSO/refresh/revocation/MFA/onboarding/offboarding/audit | [S10-L08](../lessons/S10-L08.md)–[S10-L09](../lessons/S10-L09.md) | Time-line evidence and residual token lifetime |
| Later cloud shared responsibility/network/IAM/data/deploy/cost/recovery | [S11](../stages/S11.md) | [S11 gate](../lessons/S11-L08.md), design versus execution |
| English/retrieval practice/evidence/AI transfer | EN1 and recall in every lesson; [PROMPT](../PROMPT.md) | Separate English feedback; checkpoint and handoff |
| Fixed requirements versus learner variants; design inputs | [Baseline contracts](CONTRACTS.md), [design brief](assets/design-brief.md), [study guide](../STUDY_GUIDE.md) | No hidden rules or invented execution evidence |

## Deliberate boundaries

MyBatis is not required. Redis, Kafka, microservices, Kubernetes, deep distributed systems, SAML/LDAP and SOC are later role-driven options. This map covers the selected scope; it is not a claim to teach every Java API, security control or cloud service. A gap found at a gate leads to a focused repair lesson, not a silent reduction of criteria or unbounded expansion of the route.

# Tools and setup — introduce them gradually

No installation, service start, DB write or upgrade is part of reading this file. Use the existing editor first. Choose one client per purpose; names below are practical choices, not a measured ranking of employer demand.

| Stage | Introduce | Useful outcome |
| --- | --- | --- |
| S01 | JDK 21, existing IDE (STS/Eclipse/IntelliJ/VS Code), Maven Wrapper, Git | Run/debug a tiny Java program and identify the actual Java used by Maven |
| S02 | JUnit inside an agreed practice project | Check a Java rule with meaningful assertions |
| S03 | PostgreSQL 15 and psql **or** DBeaver | Inspect tables, constraints, transactions and query output |
| S04 | Postman **or** curl.exe; browser Network panel; Spring Web/Validation | Observe HTTP and implement a bounded API |
| S05 | Spring Data JPA, Flyway; explicit manual DTO mapping | Explain stored state, schema changes and generated SQL |
| S06 | Mockito, MockMvc, Spring Boot Test; then Docker and Testcontainers | Test a real PostgreSQL integration/concurrency case |
| S07 | Spring Security, PasswordEncoder, security test support | Demonstrate authentication and allowed/denied operations |
| S08 | Basic Linux shell, Docker Compose, GitHub Actions, Actuator | Reproduce and inspect a backend with safe configuration |
| S09 | Burp Suite Community; later ZAP and OWASP Dependency-Check | Inspect a request, validate a finding, repair and retest |
| S10 | Local Keycloak, Spring OAuth2 Resource Server, Postman code+PKCE helper | Integrate identity without a custom authorization server; a full OIDC client is an optional variant |
| S11 | One provider and its CLI, only for a separately agreed lab | Explain or execute a bounded cloud deployment with cost/cleanup scope |

## First meeting checks

From the repository root, `java -version` reports the shell Java. For the reference JPA wrapper, `01-springboot-jpa/backend/mvnw.cmd -v` reports Maven's Java (PowerShell may use `.\01-springboot-jpa\backend\mvnw.cmd -v`). Record both actual outputs, or record why the command is unavailable. Do not switch global JAVA_HOME settings just because they differ; agree the intended local toolchain first. Wrapper use may download Maven when it is not cached.

Java 21 and Boot 3.5.16 are the reference baseline, not a demand to install every latest release. Let the Boot dependency manager coordinate Spring/JUnit/Mockito versions; verify compatibility for separately introduced libraries. [Version and source notes](RESOURCES.md) explain how to avoid copying a Boot 4/Security 7 snippet into a Boot 3.5 lesson.

## Practice boundaries

Use [PROJECT](PROJECT.md) to agree where new code goes. The reference backend defaults to API 8080 and PostgreSQL host port 5432; do not occupy those ports or operate its volumes accidentally. Choose an explicit independent practice project/database/Compose project name before writes. Docker is required for the Testcontainers lab; if unavailable, record the environment gap and do not label H2 as the same check.

Lombok and MapStruct are present in reference source. Learn plain constructors/getters and manual DTO mapping first; introduce their annotations only when they save known repetition. They are not additional required learning tracks.

Linux lessons can use an already available local shell or an agreed disposable container; do not install WSL or change the OS automatically. Cloud lessons can begin with diagrams. Creating accounts, paid resources or public endpoints is not implied by a lesson.

For security-tool operations, use your explicitly scoped local app or the official training labs. Start with observation/manual checks; validate automated alerts before counting them as vulnerabilities. [Official source index](RESOURCES.md) links tool/project docs; check the exact selected scanner/Keycloak/Testcontainers release instructions when preparing its lab.

The Keycloak development lab binds its admin/API port to loopback and uses fake accounts. Development-mode/local transport settings are not a production deployment plan. Postman's interactive token helper is for the manual protocol lab; automate API tests with controlled test tokens or the separately scoped machine-client flow.

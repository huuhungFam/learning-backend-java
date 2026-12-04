# Reading and version notes

Source index checked on 2026-12-04. These are official project/provider sources, not claims about hiring frequency. Read only the small topic named in your lesson. The course's short explanations/examples are original summaries; linked manuals are not copied into the repo.

## Baseline

The reference `01-springboot-jpa/backend/pom.xml` uses Java 21 and Spring Boot 3.5.16. Its Compose database is PostgreSQL 15. Use the corresponding Boot 3.5, Spring Data JPA 3.5 and Spring Security 6.5 documentation for code examples. Let Boot manage compatible dependency versions; do not copy standalone latest dependency numbers from a tutorial. Record the actual dependency tree before changing a version.

Official landing pages may default to Boot 4 / Security 7 / JPA 4 or a newer PostgreSQL. Those are not an implicit upgrade instruction. A library support/security review at study time may justify a separate agreed upgrade with tests. Keycloak, Testcontainers, scanners and container images need an exact chosen version and matching documentation when their lab is prepared; no unverified future release is pinned here. No installation or version upgrade was executed to create the course.

| Key | Source |
| --- | --- |
| `java` | [Dev.java: Java tutorials](https://dev.java/learn/) |
| `java21` | [Java SE 21 API](https://docs.oracle.com/en/java/javase/21/docs/api/index.html) |
| `sql` | [PostgreSQL 15 tutorial](https://www.postgresql.org/docs/15/tutorial.html) |
| `pg` | [PostgreSQL 15 manual](https://www.postgresql.org/docs/15/) |
| `boot` | [Spring Boot 3.5 reference](https://docs.spring.io/spring-boot/3.5/reference/) |
| `jpa` | [Spring Data JPA 3.5 reference](https://docs.spring.io/spring-data/jpa/reference/3.5/) |
| `hibernate` | [Hibernate ORM 6.6 user guide](https://docs.hibernate.org/orm/6.6/userguide/html_single/) |
| `http` | [RFC 9110: HTTP Semantics](https://www.rfc-editor.org/rfc/rfc9110.html) |
| `curl` | [curl manual](https://curl.se/docs/manpage.html) |
| `test` | [Spring Boot 3.5 testing](https://docs.spring.io/spring-boot/3.5/reference/testing/spring-boot-applications.html) |
| `tc` | [Testcontainers: Spring Boot and PostgreSQL](https://testcontainers.com/guides/testing-spring-boot-rest-api-using-testcontainers/) |
| `sec` | [Spring Security 6.5 reference](https://docs.spring.io/spring-security/reference/6.5/) |
| `jwt` | [Spring Security 6.5 JWT resource server](https://docs.spring.io/spring-security/reference/6.5/servlet/oauth2/resource-server/jwt.html) |
| `cheat` | [OWASP Cheat Sheet Series](https://cheatsheetseries.owasp.org/) |
| `asvs` | [OWASP ASVS 5.0](https://asvs.owasp.org/) |
| `labs` | [PortSwigger Web Security Academy](https://portswigger.net/web-security) |
| `kc` | [Keycloak: securing applications](https://www.keycloak.org/securing-apps/overview) |
| `postman-oauth` | [Postman OAuth 2.0 helper](https://learning.postman.com/docs/use/send-requests/authorization/oauth-20/) |
| `oauth` | [RFC 9700: OAuth 2.0 security](https://www.rfc-editor.org/rfc/rfc9700.html) |
| `oidc` | [OpenID Connect Core 1.0](https://openid.net/specs/openid-connect-core-1_0.html) |
| `docker` | [Docker Compose documentation](https://docs.docker.com/compose/) |
| `git` | [Pro Git](https://git-scm.com/book/en/v2) |
| `ci` | [GitHub Actions documentation](https://docs.github.com/en/actions) |
| `linux` | [Ubuntu: the Linux command line](https://ubuntu.com/tutorials/command-line-for-beginners) |
| `aws` | [AWS shared responsibility](https://aws.amazon.com/compliance/shared-responsibility-model/) |
| `iam` | [AWS IAM user guide](https://docs.aws.amazon.com/IAM/latest/UserGuide/introduction.html) |
| `cloud` | [AWS Well-Architected Framework](https://docs.aws.amazon.com/wellarchitected/latest/framework/welcome.html) |
| `zap` | [ZAP getting started](https://www.zaproxy.org/getting-started/) |
| `sca` | [OWASP Dependency-Check](https://owasp.org/www-project-dependency-check/) |

## How to use external material

Start with one named subsection for about 10–15 minutes. Ask for a shorter plain-English explanation plus Vietnamese meaning if necessary. Try your own variant before opening a full solution. Record source URL/section and help used in the TXT. A tutorial's old dependency snippet is an example, not a compatibility decision.

For ASVS use versioned requirement IDs such as `v5.0.0-...` selected from the actual standard; no full-ASVS compliance claim comes from a few labs. PortSwigger labs and local deliberately vulnerable apps are the security practice scope. A lab badge is not proof of secure coding until the learner explains root cause and verifies a repair.

External pages may move or change. At study time verify the named section, actual API version and lab prerequisites. If unavailable, say what is missing and use an equivalent official section; do not fabricate page contents or results. Job descriptions and cloud costs must be checked when that lesson is actually studied.

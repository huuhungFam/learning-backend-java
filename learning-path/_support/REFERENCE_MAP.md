# Local reference map

Read one relevant file after your first independent prediction. These are reference implementations, not learner-authored work or proof that a lab was executed. Keep them unchanged during course setup. The tutor chooses the smallest file needed; an outside AI needs its actual content via an explicit handoff include.

| Stage | Local starting point | What to inspect |
| --- | --- | --- |
| S01–S02 | [Beginner book](../../01-springboot-jpa/documents/01_JAVA_SPRING_BEGINNER_BOOK.md) | Java chapters only; write a different small example |
| S03 | [Database guide](../../01-springboot-jpa/documents/04_DATABASE_GUIDE.md) | Schema constraints and migrations; use the new isolated fixture for exercises |
| S04 | [CategoryController](../../01-springboot-jpa/backend/src/main/java/com/learning/category/CategoryController.java), [CategoryService](../../01-springboot-jpa/backend/src/main/java/com/learning/category/CategoryService.java) | Follow one request; distinguish HTTP, validation and business logic |
| S05 | [Category entity](../../01-springboot-jpa/backend/src/main/java/com/learning/category/Category.java), [repository](../../01-springboot-jpa/backend/src/main/java/com/learning/category/CategoryRepository.java), [Product entity](../../01-springboot-jpa/backend/src/main/java/com/learning/product/Product.java) | Mapping/state/relations; verify generated SQL in your own lab |
| S06 | [ProductServiceTest](../../01-springboot-jpa/backend/src/test/java/com/learning/product/ProductServiceTest.java), [ProductControllerTest](../../01-springboot-jpa/backend/src/test/java/com/learning/product/ProductControllerTest.java), [IntegrationTest](../../01-springboot-jpa/backend/src/test/java/com/learning/IntegrationTest.java), [OrderService](../../01-springboot-jpa/backend/src/main/java/com/learning/order/OrderService.java) | Different test boundaries and transaction invariants; no PostgreSQL claim from H2 |
| S07 | [AuthService](../../01-springboot-jpa/backend/src/main/java/com/learning/auth/AuthService.java), [JWT filter](../../01-springboot-jpa/backend/src/main/java/com/learning/security/JwtAuthenticationFilter.java), [SecurityConfig](../../01-springboot-jpa/backend/src/main/java/com/learning/config/SecurityConfig.java), [security guide](../../01-springboot-jpa/documents/07_SECURITY_GUIDE.md) | Actual refresh/logout limits, request security and business ownership |
| S08 | [JPA README](../../01-springboot-jpa/README.md), [Compose](../../01-springboot-jpa/backend/docker-compose.yml), [CI](../../.github/workflows/backend-ci.yml) | JDK/ports/configuration, startup assumptions and actual CI events |
| S09–S11 | [Source index](RESOURCES.md), [practice contract](PROJECT.md) | Apply external guidance to the learner's own app; do not presume unimplemented tools exist in reference source |

## Small project bootstrap when its lesson arrives

For S01–S02, agree a small plain-Java/Maven practice folder and add only the files needed for the current task. Introduce JUnit at S02 without introducing Spring yet. When S04-L03 arrives, agree the Spring app scope under `practice/java-backend/`; use Java 21, a compatible Boot 3.5 baseline and Maven Wrapper with Spring Web and Validation. Explain the generated application class and build file before adding features.

Add JPA, PostgreSQL and Flyway at S05; verify migration/schema settings and do not rely on automatic destructive schema recreation. Add test libraries and PostgreSQL/Testcontainers at their S06 lessons. Add Spring Security/OAuth2 resource server at S07 in the practice app, explaining the change in default endpoint protection before configuring it. No bulk copying of the reference app is required.

Lombok and MapStruct in the reference source are optional conveniences after constructors, accessors and manual mapping are understood. For API updates, explicitly define delete/soft-delete, inactive-read policy and audit-field ownership instead of relying on ORM annotations to invent a contract.

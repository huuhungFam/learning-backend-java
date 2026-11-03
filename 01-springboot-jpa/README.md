# Mini Order Management — Learning Project

Project này nằm trong `01-springboot-jpa/`. Các lệnh bên dưới được thực hiện từ thư mục này.
Xem [project Java 17/MyBatis](../02-springboot-mybatis/README.md) để học thêm stack theo chia sẻ thực tập.

Repository được chia thành ba phần để học và vận hành độc lập:

```text
learning/
├── backend/    # Java 21, Spring Boot, PostgreSQL, Flyway, Security, JWT
├── frontend/   # TypeScript/React — phần học tùy chọn
└── documents/  # Giáo trình, lộ trình và ghi chú học tập
```

Các file quản trị repository như `.github/`, `.gitignore` và `README.md` được giữ ở thư mục gốc.

## Bắt đầu học

Nếu mục tiêu là Java Backend, hãy bắt đầu tại:

👉 **[documents/00_READ_ME_FIRST.md](documents/00_READ_ME_FIRST.md)**

Tài liệu này chỉ rõ thứ tự học, phần bắt buộc, phần mở rộng và ranh giới giữa kiến thức đã có trong giáo trình với công nghệ đã được triển khai thật trong source.

## Backend

Tech stack đang chạy trong project:

- Java 21, Spring Boot 3.5.16 và Maven Wrapper
- Spring Web, Spring Data JPA/Hibernate và Bean Validation
- PostgreSQL 15 và Flyway V1–V5
- Spring Security, JWT access token, refresh-token rotation
- Role, Permission, Ownership và Argon2
- JUnit, Mockito, MockMvc và H2 cho test hiện tại
- Docker, Docker Compose, Actuator, OpenAPI/Swagger

### Yêu cầu môi trường

- JDK 21; `JAVA_HOME` phải trỏ tới thư mục JDK 21
- Docker Desktop và Docker Compose nếu chạy PostgreSQL bằng container
- Không bắt buộc cài Maven global vì `backend/` đã có Maven Wrapper

### Chạy backend trên Windows

```powershell
cd backend
java -version
.\mvnw.cmd --version
docker compose up -d
.\mvnw.cmd spring-boot:run
```

Flyway tự chạy migration trong `backend/src/main/resources/db/migration`. Swagger UI nằm tại `http://localhost:8080/swagger-ui.html`, health check tại `http://localhost:8080/actuator/health`.

Muốn chạy cả PostgreSQL và backend bằng Docker:

```powershell
cd backend
docker compose --profile full up --build
```

### Chạy test backend

```powershell
cd backend
.\mvnw.cmd clean test
```

Test suite có unit test, MVC slice test và integration test cho đăng nhập, JWT/refresh token, permission, ownership, order, migration và error contract. MVC slice giữ SecurityConfig thật; integration test chạy Flyway trên H2. Lock/concurrency trên PostgreSQL thật cần kiểm chứng riêng.

### Tài khoản mẫu

| Email | Password | Role |
|---|---|---|
| `admin@example.com` | `Admin@123` | `ADMIN` |
| `staff@example.com` | `Staff@123` | `STAFF` |
| `user@example.com` | `User@123` | `USER` |

## Frontend — tùy chọn

Frontend không nằm trong lộ trình Backend bắt buộc. Khi cần học cách TypeScript/React gọi API, xem [frontend/README.md](frontend/README.md) và [documents/11_FRONTEND_LEARNING_GUIDE.md](documents/11_FRONTEND_LEARNING_GUIDE.md).

## Ranh giới hiện tại

Source backend đã có REST API, DTO, validation, JPA, migration, transaction, security, JWT, refresh token, Role/Permission/Ownership, Docker và automated test.

Các nội dung Testcontainers PostgreSQL, Redis, Kafka, microservices, Kubernetes, cloud và DSA đã có phần lý thuyết hoặc lộ trình trong `documents/`, nhưng không được xem là đã tích hợp vào source cho tới khi được triển khai và kiểm thử thực tế.

# Mini Order Management - Spring Boot Learning Project

Đây là project backend dùng để học Spring Boot từ con số 0 theo hướng đi làm: đọc code thật, chạy API thật, hiểu vì sao từng tầng tồn tại, và biết cách kiểm chứng bằng test.

## 1. Mục tiêu và Tech Stack
- **Ngôn ngữ**: Java 21
- **Framework**: Spring Boot 3.3.0
- **Database**: PostgreSQL 15
- **ORM & Migration**: Spring Data JPA, Flyway
- **Security**: Spring Security, JWT (JSON Web Token), Argon2
- **Khác**: MapStruct, Lombok, Bean Validation, OpenAPI (Swagger)

## 2. Yêu cầu môi trường
- JDK 21
- Maven Wrapper đã có sẵn trong project (`mvnw`, `mvnw.cmd`), không bắt buộc cài Maven global.
- Docker & Docker Compose (để chạy PostgreSQL)

## 3. Cách chạy ứng dụng

**Bước 1: Chạy Database bằng Docker Compose**
```bash
docker compose up -d
```
Lệnh này sẽ khởi động PostgreSQL ở cổng `5432` với user `admin`, mật khẩu `admin_password`, DB `mini_order_db`.

**Bước 2: Chạy Backend**
```bash
.\mvnw.cmd spring-boot:run
```
Flyway sẽ tự động chạy các script migration trong `src/main/resources/db/migration` để tạo bảng và insert dữ liệu mẫu.

## 4. Tài khoản mẫu (Seed Data)
| Email | Password | Role |
|-------|----------|------|
| admin@example.com | Admin@123 | ADMIN |
| staff@example.com | Staff@123 | STAFF |
| user@example.com  | User@123  | USER  |

## 5. API Documentation (Swagger)
Sau khi ứng dụng chạy thành công ở cổng `8080`, truy cập Swagger UI để test API trực quan:
- URL: `http://localhost:8080/swagger-ui.html`
- Chú ý: Đăng nhập qua API `/api/v1/auth/login` để lấy `accessToken`, sau đó nhấn nút **Authorize** trên Swagger và nhập token.

## 6. Chạy Test
```bash
.\mvnw.cmd test
```
Hệ thống hiện có cả unit test và integration test. Integration test bật Spring Context, chạy Flyway trên H2 test database, rồi gọi API login thật bằng MockMvc.

## 7. Mức độ sẵn sàng để học đi làm
Project này phù hợp để học nền tảng Fresher/Junior: REST API, DTO, validation, JPA, migration, transaction, exception, security, JWT, refresh token, role-based access control, Docker database và automated test.

Những phần nên học thêm sau khi nắm chắc project này:
- Testcontainers với PostgreSQL thật cho integration test sát production hơn H2.
- Dockerfile cho chính Spring Boot app và CI bằng GitHub Actions.
- Actuator, health check, metrics, structured logging.
- CORS/profile/env var để tách dev, test, production.
- Optimistic locking hoặc cơ chế chống race condition khi trừ tồn kho.
- Redis cache, queue như RabbitMQ/Kafka, upload file, email, search/filter nâng cao.

## 8. Lộ trình học đề xuất (Lý thuyết kết hợp Thực hành đọc Code)
Để không bị ngợp, hãy tuân thủ nguyên tắc "Đi từ ngoài vào trong, đi từ dễ đến khó". 

Toàn bộ lộ trình "7 Ngày Thử Thách" đã được thiết kế cực kỳ chi tiết và khoa học. Mời bạn đọc ngay tại file:
👉 **[docs/LEARNING_GUIDE.md](docs/LEARNING_GUIDE.md)**

Nếu bạn muốn học thêm phần Frontend đủ dùng để nối với Backend này, đọc và chạy thư mục:
👉 **[frontend/README.md](frontend/README.md)**
👉 **[docs/FRONTEND_LEARNING_GUIDE.md](docs/FRONTEND_LEARNING_GUIDE.md)**

Nếu bạn muốn tự làm một project mới từ đầu, hãy đọc thêm:
👉 **[docs/PROJECT_BUILD_ORDER.md](docs/PROJECT_BUILD_ORDER.md)**

Nếu bạn muốn hiểu các thư viện như Lombok, MapStruct, Flyway, JJWT, Mockito dùng thế nào, đọc thêm:
👉 **[docs/LIBRARY_USAGE_GUIDE.md](docs/LIBRARY_USAGE_GUIDE.md)**

Trong tài liệu trên, bạn sẽ được trang bị các khái niệm cốt lõi (DTO, @Transactional) trước khi trực tiếp mở từng file Java lên đọc (tất cả các file cốt lõi đều đã được comment giải thích chi tiết bằng tiếng Việt).

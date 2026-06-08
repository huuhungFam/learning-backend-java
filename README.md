# Mini Order Management - Spring Boot Learning Project

Đây là project backend hoàn chỉnh dùng để học Spring Boot từ cơ bản đến nâng cao thông qua việc xây dựng một hệ thống quản lý đơn hàng thực tế.

## 1. Mục tiêu và Tech Stack
- **Ngôn ngữ**: Java 21
- **Framework**: Spring Boot 3.3.0
- **Database**: PostgreSQL 15
- **ORM & Migration**: Spring Data JPA, Flyway
- **Security**: Spring Security, JWT (JSON Web Token), BCrypt
- **Khác**: MapStruct, Lombok, Bean Validation, OpenAPI (Swagger)

## 2. Yêu cầu môi trường
- JDK 21
- Maven 3.8+
- Docker & Docker Compose (để chạy PostgreSQL)

## 3. Cách chạy ứng dụng

**Bước 1: Chạy Database bằng Docker Compose**
```bash
docker-compose up -d
```
Lệnh này sẽ khởi động PostgreSQL ở cổng `5432` với user `admin`, mật khẩu `admin_password`, DB `mini_order_db`.

**Bước 2: Chạy Backend**
```bash
mvn spring-boot:run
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
mvn test
```
Hệ thống sử dụng H2 Database (in-memory database) để chạy unit test và integration test.

## 7. Lộ trình học đề xuất (7 ngày)
- **Ngày 1**: Đọc `docs/LEARNING_GUIDE.md` (Chương 1, 2) - Hiểu cấu trúc thư mục, luồng chạy Controller -> Service -> DB.
- **Ngày 2**: Đọc `docs/DATABASE_GUIDE.md` và `docs/LEARNING_GUIDE.md` (Chương 3, 9) - Hiểu Flyway, Entity, MapStruct DTO.
- **Ngày 3**: Đọc `docs/LEARNING_GUIDE.md` (Chương 4, 5) - Hiểu cách Validate dữ liệu và bắt lỗi tập trung (GlobalExceptionHandler).
- **Ngày 4**: Đọc `docs/SECURITY_GUIDE.md` và `docs/LEARNING_GUIDE.md` (Chương 6, 7) - Nghiên cứu Spring Security, JWT, Refresh Token.
- **Ngày 5**: Đọc `docs/LEARNING_GUIDE.md` (Chương 8) - Hiểu về `@Transactional`, logic kiểm tra tồn kho khi tạo đơn hàng.
- **Ngày 6**: Đọc `docs/API_GUIDE.md` - Test các API thông qua Swagger hoặc Postman.
- **Ngày 7**: Đọc `docs/TESTING_GUIDE.md` và `docs/LEARNING_GUIDE.md` (Chương 10) - Đọc mã nguồn Unit Test và Integration Test. Thử viết thêm test case.

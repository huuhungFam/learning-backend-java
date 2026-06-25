# Mini Order Management - Spring Boot Learning Project

Đây là project backend hoàn chỉnh dùng để học Spring Boot từ cơ bản đến nâng cao thông qua việc xây dựng một hệ thống quản lý đơn hàng thực tế.

## 1. Mục tiêu và Tech Stack
- **Ngôn ngữ**: Java 21
- **Framework**: Spring Boot 3.3.0
- **Database**: PostgreSQL 15
- **ORM & Migration**: Spring Data JPA, Flyway
- **Security**: Spring Security, JWT (JSON Web Token), Argon2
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

## 7. Lộ trình học đề xuất (Lý thuyết kết hợp Thực hành đọc Code)
Để không bị ngợp, hãy tuân thủ nguyên tắc "Đi từ ngoài vào trong, đi từ dễ đến khó". 

Toàn bộ lộ trình "7 Ngày Thử Thách" đã được thiết kế cực kỳ chi tiết và khoa học. Mời bạn đọc ngay tại file:
👉 **[docs/LEARNING_GUIDE.md](docs/LEARNING_GUIDE.md)**

Trong tài liệu trên, bạn sẽ được trang bị các khái niệm cốt lõi (DTO, @Transactional) trước khi trực tiếp mở từng file Java lên đọc (tất cả các file cốt lõi đều đã được comment giải thích chi tiết bằng tiếng Việt).

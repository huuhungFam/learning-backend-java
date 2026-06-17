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

## 7. Lộ trình học đề xuất (Lý thuyết kết hợp Thực hành đọc Code)
Để không bị ngợp, bạn hãy học lý thuyết kết hợp mở file Java lên đọc theo đúng lộ trình 7 ngày sau đây (Tất cả file Java cốt lõi đều đã được **comment giải thích cực kỳ chi tiết bằng tiếng Việt**):

- **Ngày 1: Nền tảng (Foundation)**
  - *Lý thuyết:* Đọc `docs/LEARNING_GUIDE.md` (Chương 1, 2) để hiểu cấu trúc MVC.
  - *Thực hành đọc code:* Khám phá file cấu hình `application.yml`, format trả về `ApiResponse.java` / `PageResponse.java`, và cách hứng lỗi tập trung ở `ErrorCode.java` -> `GlobalExceptionHandler.java`.

- **Ngày 2: Database & Module cơ bản (Category)**
  - *Lý thuyết:* Đọc `docs/DATABASE_GUIDE.md` và `docs/LEARNING_GUIDE.md` (Chương 3, 9) để hiểu Flyway và MapStruct.
  - *Thực hành đọc code:* Đi theo luồng dữ liệu chuẩn: `Category.java` (Entity) -> `CategoryRepository.java` -> DTOs -> `CategoryService.java` -> `CategoryController.java`.

- **Ngày 3: Các module phức tạp hơn (Product & Customer)**
  - *Lý thuyết:* Đọc `docs/LEARNING_GUIDE.md` (Chương 4, 5) để hiểu cách Validation dữ liệu.
  - *Thực hành đọc code:* Mở `ProductService.java` (học Phân trang, liên kết Khóa Ngoại, Xóa mềm) và `CustomerService.java` (học liên kết 1-1 với User).

- **Ngày 4: Bảo mật & Xác thực (Security & JWT)**
  - *Lý thuyết:* Đọc `docs/SECURITY_GUIDE.md` và `docs/LEARNING_GUIDE.md` (Chương 6, 7).
  - *Thực hành đọc code:* Mở cấu hình tổng `SecurityConfig.java`, bộ đúc token `JwtTokenProvider.java`, bác bảo vệ `JwtAuthenticationFilter.java`, và trùm cuối logic đăng nhập `AuthService.java`.

- **Ngày 5: Nghiệp vụ Tương tác cao (Order - Đặt hàng)**
  - *Lý thuyết:* Đọc `docs/LEARNING_GUIDE.md` (Chương 8).
  - *Thực hành đọc code:* Đọc `order/OrderService.java`. Đây là file phức tạp nhất, giúp bạn hiểu sức mạnh thực sự của `@Transactional`, cách tính tiền và trừ/hoàn trả tồn kho.

- **Ngày 6: Chạy thử & Trải nghiệm API**
  - *Thực hành:* Đọc `docs/API_GUIDE.md` và mở Swagger UI (`http://localhost:8080/swagger-ui.html`) để tự đóng vai người dùng test thử việc tạo đơn hàng.

- **Ngày 7: Viết Test tự động**
  - *Lý thuyết & Thực hành:* Đọc `docs/TESTING_GUIDE.md` và `docs/LEARNING_GUIDE.md` (Chương 10). Mở thư mục `src/test/java` để đọc mã nguồn Unit Test và Integration Test. Tự thử sức viết thêm test case.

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

## 8. Trình tự đọc Source Code (Dành cho người mới)
Để không bị ngợp khi nhìn vào một Project hoàn chỉnh, bạn hãy mở các file Java lên đọc theo đúng thứ tự từ dễ đến khó sau đây (Tất cả các file này đều đã được **comment giải thích cực kỳ chi tiết bằng tiếng Việt**):

**Giai đoạn 1: Nền tảng (Foundation)**
1. `application.yml` (Thư mục `resources`): Nơi khai báo cấu hình Database, cổng chạy Server, thời gian sống của JWT.
2. `common/dto/ApiResponse.java` và `common/dto/PageResponse.java`: Nắm được định dạng chuẩn mà tất cả các API sẽ trả về cho Frontend.
3. `exception/ErrorCode.java` -> `exception/AppException.java` -> `exception/GlobalExceptionHandler.java`: Hiểu cách hệ thống gom tất cả các lỗi ở mọi nơi về một mối để xử lý tập trung.

**Giai đoạn 2: Module cơ bản nhất (Category - Danh mục)**
4. Đọc theo thứ tự luồng dữ liệu: `Category.java` (Entity chứa cấu trúc DB) -> `CategoryRepository.java` -> `CategoryRequest.java` / `CategoryResponse.java` (DTO) -> `CategoryService.java` (Xử lý logic, gọi xuống DB) -> `CategoryController.java` (Tiếp nhận HTTP request từ bên ngoài).

**Giai đoạn 3: Module phức tạp hơn (Product & Customer)**
5. `product/ProductService.java`: Nơi bạn sẽ học được khái niệm Phân Trang (Pagination), liên kết Khóa Ngoại với Category và kỹ thuật Xóa Mềm (Soft Delete).
6. `customer/CustomerService.java`: Học cách liên kết dữ liệu giữa một Khách Hàng (Customer) và một Tài Khoản đăng nhập (User).

**Giai đoạn 4: Nghiệp vụ Tương tác cao (Order - Đặt hàng)**
7. `order/OrderService.java`: Đây là file **phức tạp nhất dự án**. Bạn sẽ học được sức mạnh thực sự của `@Transactional`, cách tính toán tiền, trừ tồn kho và hoàn trả tồn kho nếu hủy đơn.

**Giai đoạn 5: Trùm cuối Bảo mật (Security & JWT)**
8. `config/SecurityConfig.java`: Cấu hình tổng quan chặn/mở các API nào.
9. `security/JwtTokenProvider.java`: Bộ máy chuyên đúc và soi thẻ JWT.
10. `security/JwtAuthenticationFilter.java`: "Bác bảo vệ" đứng ở cửa để soi Token của từng request bay vào.
11. `auth/AuthService.java`: Nơi giải quyết logic Login, Register, và đặc biệt là cơ chế Refresh Token cực kỳ phổ biến khi đi làm thực tế.

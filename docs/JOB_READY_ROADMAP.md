# Roadmap để project sát đi làm hơn

File này trả lời thẳng câu hỏi: project hiện đủ học đến đâu, còn thiếu gì để gây ấn tượng hơn khi đi thực tập hoặc Fresher/Junior Backend.

## 1. Hiện project đã bao phủ tốt

- REST API theo resource: `categories`, `products`, `customers`, `orders`, `auth`.
- DTO tách `Request` và `Response`.
- Validation bằng Bean Validation.
- Global exception handler và mã lỗi tập trung.
- Spring Data JPA, quan hệ entity, phân trang, sort.
- Flyway migration để quản lý schema database.
- PostgreSQL khi chạy app, H2 khi test.
- Spring Security với JWT, refresh token, role `ADMIN`, `STAFF`, `USER`.
- Password hashing bằng Argon2.
- Unit test bằng Mockito.
- Integration test bằng `@SpringBootTest`, Flyway, H2 và MockMvc.

## 2. Việc vừa được chỉnh để code đáng tin hơn

- JWT đọc đúng `jwt.secret` và `jwt.expiration` từ cấu hình.
- Xóa entity `auth/User.java` bị trùng với `user/User.java`.
- Đồng bộ Flyway với entity `Order`, `OrderDetail`, `Customer`, `Category`.
- Sửa `AuthController` dùng đúng `TokenResponse` và `TokenRefreshRequest`.
- Thêm integration test thật cho API login.
- Cấu hình profile test dùng đúng H2 dialect.

## 3. Phần nên học thêm sau project này

- Testcontainers: thay H2 bằng PostgreSQL container trong integration test.
- Dockerfile cho app Spring Boot và docker compose chạy cả app + database.
- CI/CD: GitHub Actions chạy test tự động khi push code.
- Actuator: health check, readiness/liveness, metrics.
- Logging thực tế: correlation id, request id, log level theo profile.
- CORS và environment variables: không hardcode secret trong `application.yml`.
- Optimistic locking hoặc locking khi trừ tồn kho để tránh bán quá số lượng.
- Redis cache cho dữ liệu đọc nhiều.
- Message queue như RabbitMQ/Kafka cho email, thông báo, xử lý đơn hàng bất đồng bộ.
- Upload file, gửi email, search/filter nâng cao bằng Specification hoặc Criteria API.

## 4. Cách tự học để nhớ lâu

1. Chạy `.\mvnw.cmd test` trước khi sửa.
2. Chọn một module nhỏ, ví dụ `Category`.
3. Đọc theo luồng `Controller -> Service -> Repository -> Entity -> Migration`.
4. Tự code lại module tương tự, ví dụ `Supplier` hoặc `Coupon`.
5. Viết ít nhất một unit test và một integration test cho module mới.
6. Chạy lại `.\mvnw.cmd test`.

Nếu làm được vòng này mà không nhìn code mẫu quá nhiều, bạn không chỉ "đọc hiểu Spring Boot" mà đã bắt đầu làm theo cách backend engineer đi làm thật.

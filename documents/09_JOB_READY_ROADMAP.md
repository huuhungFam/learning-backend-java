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
- Spring Security với JWT, refresh-token rotation, Role, Permission và ownership.
- Password hashing bằng Argon2.
- Unit test bằng Mockito.
- Integration test bằng `@SpringBootTest`, Flyway, H2 và MockMvc.

## 2. Việc vừa được chỉnh để code đáng tin hơn

- JWT đọc đúng `jwt.secret` và `jwt.expiration` từ cấu hình.
- Xóa entity `auth/User.java` bị trùng với `user/User.java`.
- Đồng bộ Flyway với entity `Order`, `OrderDetail`, `Customer`, `Category`.
- Sửa `AuthController` dùng đúng `TokenResponse` và `TokenRefreshRequest`.
- Thêm integration test thật cho API login.
- Cấu hình profile test để Hibernate tự nhận H2 dialect.
- Bổ sung `permissions`, `roles_permissions` và dùng `hasAuthority` ở Controller.
- Đăng ký tạo hồ sơ Customer tối thiểu; USER tự tạo đơn không cần biết customerId và chỉ xem dữ liệu của mình.
- Bổ sung luật chuyển trạng thái Order; khóa pessimistic Product theo thứ tự ID và khóa Order để chống hoàn kho hai lần.
- Refresh token chỉ lưu hash, được rotate dưới row lock và có API logout.
- Login/logout/refresh cùng khóa User trước token; update/delete Product dùng cùng row lock với luồng thay đổi kho.
- Chặn phần tử null trong Order.items, giới hạn giá theo `DECIMAL(15,2)` và có MVC slice test chạy cùng SecurityConfig thật.
- Access token của tài khoản bị khóa bị chặn ngay khi filter tải lại trạng thái User.
- Chuẩn hóa lỗi 400/401/403/404/405/409/415; validate page, size, sort allowlist và sort direction.
- Cấu hình database, JWT secret và CORS qua environment variable.
- Thêm Dockerfile, Docker Compose profile `full`, GitHub Actions CI, Actuator health và request ID trong log.
- Cập nhật Spring Boot 3.5.16, MapStruct 1.6.3, JJWT 0.13.0, Springdoc 2.8.17 và Bouncy Castle 1.85.2.

## 3. Phần nên học thêm sau project này

Lý thuyết và code mẫu cho Testcontainers/observability nằm trong các sách Testing–Docker; JVM, Redis, Kafka, distributed systems và DSA nằm trong `13_JAVA_BACKEND_ADVANCED_AND_DSA_BOOK.md`. Danh sách dưới đây vẫn là **phần source/project thực tế chưa triển khai hoàn chỉnh**, không phải tài liệu còn thiếu.

- Testcontainers: thay H2 bằng PostgreSQL container trong integration test.
- Mở rộng CI sang kiểm tra image, dependency/security scan và deploy môi trường thử nghiệm.
- Mở rộng Actuator sang readiness/liveness, metrics và Prometheus/Grafana.
- Structured JSON logging và log level riêng theo profile.
- Đưa refresh token vào Secure/HttpOnly cookie và hoàn thiện CSRF strategy cho web production.
- Test concurrency thật bằng PostgreSQL/Testcontainers cho cơ chế locking tồn kho.
- Phát hiện form cập nhật tồn kho đã cũ bằng version/If-Match hoặc API điều chỉnh kho riêng; row lock không tự phát hiện dữ liệu client đọc từ trước.
- Job dọn refresh token expired/revoked và chính sách lưu lịch sử phiên.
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

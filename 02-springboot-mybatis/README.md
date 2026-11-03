# Backend bán hàng Java 17, Spring Boot và MyBatis

Project độc lập để học stack theo chia sẻ thực tập: Java 17, MyBatis, SQL XML, không Lombok/MapStruct. Source Java và test có comment tiếng Việt giải thích từng dòng có ý nghĩa, constructor/getter/setter và mapping đều viết tường minh.

Bắt đầu tại [00_READ_ME_FIRST.md](documents/00_READ_ME_FIRST.md). Cuốn sách chính gồm 24 chương: [04_JAVA17_MYBATIS_BACKEND_BOOK.md](documents/04_JAVA17_MYBATIS_BACKEND_BOOK.md). Bài tập chạy API và test nằm ở [05_API_PRACTICE_AND_TESTING.md](documents/05_API_PRACTICE_AND_TESTING.md).

## Chức năng đã triển khai

| Module | Nội dung |
|---|---|
| Category | CRUD, soft delete, search, phân trang có COUNT |
| Product | CRUD, JOIN danh mục, khoảng giá, sort allowlist, quản lý tồn |
| Customer | Hồ sơ /me, guest do staff tạo, contact, soft delete |
| Auth/User | Register/login/me/logout, BCrypt, JWT, refresh rotation/hash, khóa user/gán role |
| Role/Permission | USER/STAFF/ADMIN, bảng nối nhiều-nhiều, permission và ownership |
| Order/OrderDetail | Nhiều mặt hàng, snapshot giá/tên/địa chỉ, transaction, row lock, trạng thái/hủy/khôi phục |
| Report | COUNT/SUM, GROUP BY ngày tạo đơn đã DELIVERED |
| Hạ tầng | Flyway V1-V2, ProblemDetail, request ID, Swagger, Actuator, Docker, profile prod |
| Kiểm thử | 30 test H2; profile PostgreSQL thêm 13 lượt, gồm 10 bài Order chạy lại và 3 bài race |

Đây là backend hoàn chỉnh trong phạm vi học trên, chưa có frontend riêng, payment/refund/return/invoice, tax/discount, email/upload, cookie refresh hoặc vận hành production đầy đủ.

## Môi trường

- JDK 17. Máy hiện tại có tại C:\Program Files\Java\jdk-17.
- Maven Wrapper nằm trong backend, không bắt buộc cài Maven global.
- Docker Desktop để chạy PostgreSQL local hoặc PostgreSQL Testcontainers.
- STS/SourceTree theo [hướng dẫn công cụ](documents/01_STACK_AND_TOOLS.md).

## Chạy test

Từ gốc repository:

~~~powershell
# Vào đúng Maven project.
cd 02-springboot-mybatis/backend
# Chọn JDK 17 cho terminal hiện tại, đổi đường dẫn nếu máy khác.
$env:JAVA_HOME = 'C:\Program Files\Java\jdk-17'
# Ưu tiên java.exe của JDK đã chọn.
$env:Path = "$env:JAVA_HOME\bin;$env:Path"
# Test nhanh H2 và đóng JAR.
.\mvnw.cmd clean verify
# Khi Docker đang chạy, kiểm thêm PostgreSQL và concurrency.
.\mvnw.cmd clean verify -Ppostgres-it
~~~

PostgreSQL test dùng container tạm, không dùng hay xóa volume học local. Các lượt test PostgreSQL có chạy lại scenario Order; không xem đó là toàn bộ scenario mới khác H2.

## Chạy ứng dụng

Trong backend, terminal dùng JDK 17:

~~~powershell
# Bật DB và đợi sẵn sàng.
docker compose up -d --wait
# Bật HTTP server.
.\mvnw.cmd spring-boot:run
~~~

- API: http://localhost:8081/api/v1/categories
- Swagger: http://localhost:8081/swagger-ui/index.html
- Health: http://localhost:8081/actuator/health
- PostgreSQL: localhost:5433, DB mybatis_learning_db, user learner, password local_learning_password.
- Admin local: admin@example.com / Admin@12345. Chỉ tạo nếu email chưa tồn tại, không reset password mỗi lần chạy.
- Role USER được cấp khi register. ADMIN có thể gán STAFF qua endpoint quản trị role.

Mở terminal thứ hai ở backend rồi chạy:

~~~powershell
# Kịch bản có comment: tạo tài khoản, catalog, đơn hai mặt hàng, giao đơn, report, refresh, logout.
.\scripts\learning-smoke.ps1
~~~

Script tạo dữ liệu thực hành có tên/email ngẫu nhiên và chỉ in kết quả nghiệp vụ. Không in token/password.

Muốn chạy cả backend và DB bằng Docker:

~~~powershell
# Bật app service cùng PostgreSQL, build image Java 17.
docker compose --profile full up --build
~~~

## Những quy ước cần nhớ

- Catalog GET public, ghi catalog cần CATALOG_WRITE.
- Các endpoint khác cần token; một số cần thêm permission cụ thể.
- USER tạo đơn có thể bỏ customerId, staff/admin đặt hộ phải chỉ rõ.
- Một Order có nhiều OrderDetail; mỗi detail là một sản phẩm và quantity.
- Danh sách Category/Product/Customer/Order trả PageResponse gồm content/page/size/totalElements/totalPages; báo cáo daily trả JSON array.
- Lỗi trả ProblemDetail; chi tiết nằm ở [bảng API](documents/05_API_PRACTICE_AND_TESTING.md).
- Ngày/giờ theo UTC. Report theo ngày tạo của đơn DELIVERED, chưa phải báo cáo thanh toán.
- Logout thu hồi refresh token; access token có thể sống đến hết 15 phút. Khi active=false đã commit, các lần xác thực JWT tiếp theo bị chặn.
- V1 giữ nguyên lịch sử; giải thích từng cột nằm trong sách. V2 mở rộng schema có comment.

## Cấu hình triển khai

Profile prod bắt buộc DB_URL/DB_USERNAME/DB_PASSWORD/JWT_SECRET/CORS_ALLOWED_ORIGINS, tắt seed admin và Swagger. Không dùng secret/password mẫu ở môi trường chứa dữ liệu thật. Cần bổ sung HTTPS, backup, rate limit, audit và monitoring theo yêu cầu môi trường.

Java 17 là JDK, khác phiên bản Spring Boot 3.5.16. MyBatis starter 3.0.5 thuộc nhánh tương thích Boot 3.2-3.5/Java 17+ theo [tài liệu MyBatis](https://mybatis.org/spring-boot-starter/mybatis-spring-boot-autoconfigure/). Phiên bản chính xác và toàn bộ quy trình công ty bạn được chia sẻ chưa được xác nhận.

[Quay lại hai project](../README.md) hoặc [đối chiếu với JPA](../01-springboot-jpa/README.md).

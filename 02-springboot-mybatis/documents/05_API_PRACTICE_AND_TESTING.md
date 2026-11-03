# Thực hành API, SQL, debug và test

Mọi lệnh dưới đây bắt đầu từ thư mục backend của nhánh MyBatis. Dữ liệu mẫu được tạo trong DB local; script thực hành không xóa dữ liệu của những lần chạy trước.

**Lần đầu:** làm mục 1 → 3 → 5 để chạy app và tự gửi request Category. Mục 4 là kịch bản tổng hợp sau khi hiểu luồng cơ bản. Mục 2 và test đồng thời học sau Order; không cần Docker test để hiểu API đầu tiên.

## 1. Kiểm môi trường và test nhanh

~~~powershell
# Chuyển tới backend nếu terminal đang ở gốc repository.
cd 02-springboot-mybatis/backend
# Chọn JDK 17 trong terminal đang dùng.
$env:JAVA_HOME = 'C:\Program Files\Java\jdk-17'
# Cho shell tìm đúng java.exe trước các JDK khác.
$env:Path = "$env:JAVA_HOME\bin;$env:Path"
# Kiểm runtime và Maven đang chọn.
.\mvnw.cmd --version
# Chạy vòng test H2 và đóng gói JAR.
.\mvnw.cmd clean verify
~~~

Thay đường dẫn JDK nếu máy bạn cài chỗ khác. H2 test không cần bật Docker. Maven Wrapper được giữ như công cụ gốc; annotation/comment trong source không thay quy tắc Java 17.

| Lệnh | Việc thực hiện |
|---|---|
| `mvnw.cmd --version` | Xem Maven và JDK đang dùng |
| `mvnw.cmd test` | Biên dịch và chạy vòng test mặc định; không mở server để bạn gọi API |
| `mvnw.cmd clean verify` | Xóa output build cũ, build/test và đóng JAR |
| `mvnw.cmd spring-boot:run` | Mở ứng dụng HTTP; giữ terminal này chạy |
| `-Ppostgres-it` | Bật thêm PostgreSQL integration test, cần Docker |

Test xanh chưa có nghĩa ứng dụng đang mở cổng 8081. Chạy app bằng mục 3; mở terminal thứ hai để gửi request, giữ nguyên JDK 17 ở terminal chạy backend.

## 2. PostgreSQL test thật

~~~powershell
# Kiểm Docker Desktop đang hoạt động.
docker info
# Chạy H2 và thêm PostgreSQL integration/concurrency test.
.\mvnw.cmd clean verify -Ppostgres-it
~~~

Testcontainers tự tạo DB tạm và dọn container. Không dùng volume mybatis_pgdata của Compose, không xóa dữ liệu học local. Lần đầu cần tải image và dependency nên có thể chậm.

Kết quả nằm ở target/surefire-reports và target/failsafe-reports. Hiện có 30 lượt test H2; profile PostgreSQL thêm 13 lượt, gồm 10 bài Order chạy lại trên DB thật và 3 bài đồng thời.

## 3. Chạy ứng dụng local

~~~powershell
# Khởi động PostgreSQL và chờ healthcheck.
docker compose up -d --wait
# Chạy backend bằng Maven/JDK đã chọn.
.\mvnw.cmd spring-boot:run
~~~

Mở Swagger tại http://localhost:8081/swagger-ui/index.html và health tại http://localhost:8081/actuator/health. Admin local: admin@example.com / Admin@12345. Seed chỉ tạo nếu chưa tồn tại; đổi cấu hình seed không tự đổi password trong DB cũ.

Nếu thích chạy app và DB cùng Docker:

~~~powershell
# Build JAR trong image và bật cả hai service.
docker compose --profile full up --build
~~~

Chọn một cách chạy app để tránh tranh cổng 8081. PostgreSQL host dùng 5433, khác nhánh JPA.

## 4. Một kịch bản hoàn chỉnh có thể chạy lại

Trong terminal thứ hai ở backend:

~~~powershell
# Tạo user/category/products/order, giao đơn, xem report, refresh và logout.
.\scripts\learning-smoke.ps1
~~~

Script dùng nhãn ngẫu nhiên cho mỗi lần chạy, để không xung đột tên/email. Kết quả chỉ in OrderId/Status/Total/số đơn giao trong ngày, không in token. Script tạo dữ liệu mới trong DB local.

Script là bài tổng hợp có sẵn, không phải điều kiện phải hiểu hết trước khi học Category. Sau khi tự làm mục 5, mở script và theo từng request khi chuyển sang các module tiếp theo.

Hãy mở script và dự đoán trước mỗi dòng: request dùng token của ai, role nào, dữ liệu DB nào được thêm/sửa, status nào được mong đợi.

## 5. Tự thực hiện từng request

~~~powershell
# Địa chỉ API để các lệnh sau dùng chung.
$base = 'http://localhost:8081'
# JSON đăng nhập admin local.
$body = @{ email = 'admin@example.com'; password = 'Admin@12345' } | ConvertTo-Json
# Login trả accessToken và refreshToken.
$session = Invoke-RestMethod -Method Post -Uri "$base/api/v1/auth/login" -ContentType 'application/json' -Body $body
# Header dành cho request có quyền.
$headers = @{ Authorization = "Bearer $($session.accessToken)" }
# Tạo danh mục, response có ID.
$category = Invoke-RestMethod -Method Post -Uri "$base/api/v1/categories" -Headers $headers -ContentType 'application/json' -Body '{"name":"My First Category"}'
# Đọc trang catalog public, không cần header token.
$page = Invoke-RestMethod -Uri "$base/api/v1/categories?page=1&size=20"
# Xem nội dung và metadata.
$page | Format-List
~~~

Lần thứ hai tạo cùng tên sẽ nhận 409 vì tên vẫn UNIQUE. Có thể đổi tên hoặc dùng script có suffix. Không xóa volume chỉ để tránh một lỗi dữ liệu trùng.

`$session.accessToken` là giá trị backend cấp sau login. Hashtable `$headers` đặt giá trị đó vào header Authorization. `$category.id` là ID thật vừa sinh; muốn đọc riêng danh mục, gọi `Invoke-RestMethod -Uri "$base/api/v1/categories/$($category.id)"`.

Body là JSON mô tả danh mục cần tạo. Header là thông tin đi kèm request, không phải field của danh mục. Đừng đưa accessToken vào JSON CategoryRequest hoặc dùng refreshToken thay accessToken trong header.

Trong Swagger, login trước, copy accessToken vào nút Authorize. Swagger tự thêm Bearer header. Refresh token được dùng ở body endpoint refresh, không điền vào ô Authorize.

## 6. Bản đồ endpoint và quyền

| Method/URL | Ai dùng | Input/kết quả chính |
|---|---|---|
| POST /api/v1/auth/register | Public | email/password/fullName -> account USER |
| POST /api/v1/auth/login | Public | email/password -> token pair |
| POST /api/v1/auth/refresh | Có refresh hợp lệ | refreshToken -> cặp mới |
| GET /api/v1/auth/me | Đăng nhập | Account + roles/permissions |
| POST /api/v1/auth/logout | Đăng nhập | 204; revoke refresh |
| PUT /api/v1/users/{id}/roles | USER_MANAGE | roles là tập USER/STAFF/ADMIN |
| PATCH /api/v1/users/{id}/active?active=false | USER_MANAGE | Khóa user; không tự khóa |
| GET /api/v1/categories | Public | keyword/page/size -> PageResponse |
| GET /api/v1/categories/{id} | Public | Category active |
| POST, PUT /api/v1/categories[/{id}] | CATALOG_WRITE | name/description |
| DELETE /api/v1/categories/{id} | CATALOG_WRITE | Soft delete |
| GET /api/v1/products | Public | keyword/categoryId/minPrice/maxPrice/sort/direction/page/size |
| GET /api/v1/products/{id} | Public | Product + categoryName |
| POST, PUT /api/v1/products[/{id}] | CATALOG_WRITE | categoryId/name/description/price/stockQuantity |
| DELETE /api/v1/products/{id} | CATALOG_WRITE | Soft delete |
| GET, PUT /api/v1/customers/me | Đăng nhập | Hồ sơ từ token, không nhận userId |
| GET, POST /api/v1/customers | CUSTOMER_WRITE | Danh sách/tạo guest |
| GET, PUT, DELETE /api/v1/customers/{id} | CUSTOMER_WRITE | Hồ sơ active, contact, soft delete |
| POST /api/v1/orders | Đăng nhập | shippingAddress/note/items/customerId tùy vai trò |
| GET /api/v1/orders/me | Đăng nhập | Đơn của mình; status/page/size |
| GET /api/v1/orders/{id} | Chủ đơn hoặc ORDER_READ_ALL | Summary + items snapshot |
| GET /api/v1/orders | ORDER_READ_ALL | customerId/status/from/to/page/size |
| PATCH /api/v1/orders/{id}/status?status=PROCESSING | ORDER_WRITE_ALL | State machine |
| GET /api/v1/reports/sales | REPORT_READ | from/to dạng ngày inclusive |
| GET /api/v1/reports/sales/daily | REPORT_READ | GROUP BY ngày tạo đơn |

Ký hiệu [/{id}] trong bảng chỉ là cách viết gọn: POST dùng collection URL, PUT dùng URL có id. Không gõ dấu ngoặc vuông vào request.

Status dùng chữ hoa. Sort/direction sản phẩm dùng đúng giá trị chữ thường đã allowlist. Filter ngày đơn dùng ISO LocalDateTime UTC như 2026-11-01T00:00:00, cuối khoảng exclusive. Report dùng ISO LocalDate như 2026-11-01, ngày cuối inclusive.

## 7. Shape JSON quan trọng

Request tạo đơn cho USER:

~~~json
{
  "shippingAddress": "123 Learning Street",
  "items": [
    { "productId": 1, "quantity": 2 },
    { "productId": 2, "quantity": 3 }
  ]
}
~~~

Đổi ID theo dữ liệu thật. Giá không nằm trong input. STAFF/ADMIN đặt hộ cần thêm customerId.

Các danh sách Category/Product/Customer/Order trả content, page, size, totalElements, totalPages. Content là dữ liệu trang này; totalElements là tổng dòng phù hợp; totalPages là số trang. Ví dụ 3 dòng phù hợp, size=2 thì có 2 trang, trang cuối có 1 dòng.

Danh sách Order trả summary không có items; endpoint chi tiết mới trả items. Báo cáo daily trả JSON array, không có metadata phân trang. Response thành công không dùng một wrapper chung; lỗi dùng ProblemDetail với status và detail.

## 8. Bài kiểm tra lỗi chủ động

| Thao tác thử | Kỳ vọng | Tại sao |
|---|---|---|
| Tạo Category không token | 401 | Chưa xác thực |
| USER tạo Category | 403 | Thiếu CATALOG_WRITE |
| quantity=0 | 400 | Input không hợp lệ |
| Product thiếu stock | 409 | Xung đột nghiệp vụ |
| USER dùng customerId người khác | 403 | Ownership |
| Dùng lại refresh token đã rotation | 401 | Token một lần |
| Hủy cùng đơn hai lần | 200 cả hai | Idempotent, không hoàn kho hai lần |
| PENDING -> DELIVERED | 409 | Sai state transition |
| Đọc Product của Category inactive | 404 | Catalog ẩn tài nguyên |
| Customer inactive đặt mới | 409 | Không nhận đơn mới |
| from lớn hơn to | 400 | Khoảng không hợp lệ |

Có thể thấy 401/403 trước validation nếu request chưa đủ quyền. Đó là thứ tự pipeline, không phải validation không hoạt động.

## 9. Đặt breakpoint trong STS

1. CategoryController.create: xem request đã được Jackson tạo thế nào.
2. CategoryService trước/sau insert: quan sát id từ null thành giá trị.
3. ProductService.update: so giá/stock ở object và bản ghi.
4. JwtFilter: xem principal/authority, tránh chụp raw token ra log.
5. OrderService sau updateStock dòng đầu: dự đoán nếu dòng sau thiếu kho.
6. ApiExceptionHandler: xem exception gốc và HTTP status được chọn.

Đừng gọi tiếp API giữ cùng product từ terminal khác khi đang dừng breakpoint giữ row lock rồi kết luận hệ thống bị treo. Request thứ hai đang đợi transaction bạn tạm dừng.

## 10. Quy trình làm một ticket nhỏ

Viết yêu cầu và ví dụ input/output. Xác định cần migration hay chỉ đổi query. Thêm test chứng minh hành vi. Sửa theo thứ tự model -> mapper/XML -> DTO -> service -> controller. Chạy test, đọc diff, cập nhật tài liệu và commit phần liên quan.

Ví dụ ticket: thêm filter inStock. File thay đổi phải nhất quán query và COUNT, có test tổng số/trang, không cần sửa Auth hoặc Order nếu yêu cầu không chạm chúng.

## 11. Những giới hạn phải hiểu

Bản này chưa có payment/refund/return/invoice, discount/tax, email/upload, cookie refresh, JWT denylist, rate limit và audit nghiệp vụ đầy đủ. Báo cáo dựa ngày tạo đơn đã DELIVERED, không phải dòng tiền thu thực tế. Logout chỉ thu hồi refresh, access token hết sau 15 phút.

Đó là phạm vi cụ thể để học chắc trước khi mở rộng. Không đưa credentials mẫu, seed admin hoặc Swagger public ra một môi trường chứa dữ liệu thật.

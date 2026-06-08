import os

base_dir = r"c:\CODING\Hojc\learning_spring_code+doc"

files = {
    "README.md": """# Mini Order Management - Spring Boot Learning Project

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
""",
    "docs/LEARNING_GUIDE.md": """# Hướng dẫn học Spring Boot qua Source Code

Tài liệu này được thiết kế để bạn đọc song song với mã nguồn.

## Chương 1: Tổng quan project và kiến trúc thư mục
- **Mục tiêu**: Nắm được các thành phần chính của một project Spring Boot thực tế.
- **File cần đọc**: Xem cấu trúc thư mục `src/main/java/com/learning`
- **Giải thích**:
  - `config`: Chứa cấu hình Security, Swagger, JPA Auditing.
  - `exception`: Bắt toàn bộ lỗi (Exception) và trả về format chuẩn.
  - `common/dto`: Các class dùng chung như `ApiResponse`, `PageResponse`.
  - Các module `auth`, `category`, `product`, `customer`, `order`: Chứa nghiệp vụ cụ thể. Mỗi module có cấu trúc: Controller -> Service -> Repository -> Entity/DTO.
- **Câu hỏi**: Tại sao lại chia theo module (feature) thay vì chia theo layer (controller, service... ở các package riêng biệt)? (Gợi ý: Dễ quản lý khi dự án lớn).

## Chương 2: Luồng request đi qua Controller -> Service -> Repository
- **Mục tiêu**: Hiểu đường đi của 1 API.
- **File cần đọc**: `CategoryController.java` -> `CategoryService.java` -> `CategoryRepository.java`
- **Giải thích**:
  - Khi client gọi GET `/api/v1/categories`, `CategoryController` tiếp nhận.
  - Controller gọi `categoryService.findAll()`.
  - Service gọi `categoryRepository.findAll()` để lấy data từ Database.
  - Service dùng `CategoryMapper` để biến Entity thành DTO và trả về cho Controller.
- **Bài tập**: Thử thêm 1 log ở `CategoryController` in ra màn hình khi có request tới.

## Chương 3: Vì sao không dùng Entity làm request/response
- **Mục tiêu**: Hiểu sự cần thiết của DTO.
- **File cần đọc**: `Product.java`, `ProductRequest.java`, `ProductResponse.java`
- **Giải thích**:
  - Entity `Product` chứa các cột thực tế trong database. Nếu trả thẳng ra ngoài, có thể làm lộ thông tin nhạy cảm hoặc bị lỗi vòng lặp (Circular Reference) khi có quan hệ `@ManyToOne`.
  - DTO (Data Transfer Object) giúp giấu đi cấu trúc DB thực sự và chỉ nhận/trả đúng các trường cần thiết. `ProductMapper` dùng thư viện MapStruct để tự động copy dữ liệu từ Entity sang DTO.

## Chương 4: Validation hoạt động thế nào
- **Mục tiêu**: Ngăn dữ liệu rác vào Database.
- **File cần đọc**: `ProductRequest.java`, `ProductController.java` (hàm create)
- **Giải thích**:
  - Trong `ProductRequest`, ta dùng `@NotBlank`, `@DecimalMin`, `@NotNull`.
  - Trong `ProductController`, ta đặt `@Valid` trước `@RequestBody`. Spring sẽ tự động kiểm tra data gửi lên. Nếu sai, nó ném ra `MethodArgumentNotValidException`.

## Chương 5: Global Exception Handler
- **Mục tiêu**: Trả lỗi JSON chuẩn hóa.
- **File cần đọc**: `GlobalExceptionHandler.java`, `ApiResponse.java`
- **Giải thích**:
  - Thay vì mỗi Controller try-catch, `@RestControllerAdvice` bắt tất cả lỗi.
  - Khi `MethodArgumentNotValidException` xảy ra, nó sẽ nhóm các lỗi lại và trả về fieldErrors.
- **Câu hỏi**: Thử ném ra `ResourceNotFoundException` ở một API xem kết quả JSON trả về ra sao.

## Chương 6: Spring Security + JWT
- **Mục tiêu**: Bảo mật API.
- **File cần đọc**: `SecurityConfig.java`, `JwtAuthenticationFilter.java`, `AuthService.java`
- **Giải thích**:
  - `SecurityConfig` chặn các request chưa có token (trừ login/register).
  - Khi login thành công, `JwtTokenProvider` tạo 1 chuỗi JWT.
  - Khi gọi API, client truyền JWT vào header. `JwtAuthenticationFilter` sẽ cắt chuỗi này, xác thực và báo cho Spring biết user này là ai.

## Chương 7: Refresh token
- **Mục tiêu**: Giữ người dùng đăng nhập mà không cần bắt họ nhập mật khẩu liên tục.
- **File cần đọc**: `RefreshToken.java`, `AuthService.java` (hàm login và refreshToken)
- **Giải thích**:
  - Access Token sống ngắn (1 tiếng). Khi hết hạn, client gửi Refresh Token (sống lâu hơn, VD 24h) lên API `/refresh` để đổi lấy Access Token mới.
  - Refresh Token được lưu trong DB để có thể thu hồi (Revoke) khi user logout hoặc đổi mật khẩu.

## Chương 8: Transaction khi tạo order và trừ tồn kho
- **Mục tiêu**: Đảm bảo tính toàn vẹn dữ liệu (ACID).
- **File cần đọc**: `OrderService.java` (hàm create)
- **Giải thích**:
  - Hàm `create` đánh dấu `@Transactional`.
  - Trong hàm, ta làm nhiều việc: Check tồn kho -> Trừ tồn kho -> Lưu OrderItem -> Lưu Order.
  - Giả sử lưu Order bị lỗi DB, nhờ có `@Transactional`, việc trừ tồn kho ở bước trước đó sẽ bị hoàn tác (rollback), đảm bảo kho không bị trừ oan.

## Chương 9: Flyway migration và seed data
- **Mục tiêu**: Quản lý phiên bản Database.
- **File cần đọc**: `application.yml`, `db/migration/V1__init_schema.sql`, `V2__insert_data.sql`
- **Giải thích**:
  - Khi chạy app, Flyway sẽ tạo bảng lịch sử `flyway_schema_history`. Nó kiểm tra xem V1, V2 đã chạy chưa, nếu chưa sẽ chạy để tạo bảng và dữ liệu.
  - Tuyệt đối không được sửa file migration đã chạy ở môi trường thật, phải tạo V3, V4...

## Chương 10: Cách đọc test
- **Mục tiêu**: Đảm bảo code không bị lỗi khi sửa đổi.
- **File cần đọc**: `OrderServiceTest.java`, `IntegrationTest.java`
- **Giải thích**:
  - `OrderServiceTest` dùng Mockito để làm giả (mock) database, tập trung test logic "Trừ tồn kho".
  - `IntegrationTest` chạy cả server với database ảo H2 để test luồng từ API gọi vào Database.
""",
    "docs/API_GUIDE.md": """# Hướng Dẫn Sử Dụng API

API được định dạng RESTful, prefix là `/api/v1`.
Cấu trúc response chung (ApiResponse):
```json
{
  "timestamp": "2023-10-01T12:00:00",
  "status": 200,
  "message": "Success",
  "data": { ... }
}
```

## 1. Authentication
- `POST /api/v1/auth/login`: Nhận `email`, `password`. Trả về `accessToken` và `refreshToken`.
- `POST /api/v1/auth/register`: Nhận `email`, `password`, `fullName`. Tạo user mới.
- `POST /api/v1/auth/refresh`: Gửi lên `refreshToken` để lấy `accessToken` mới.
- `POST /api/v1/auth/logout`: Vô hiệu hóa `refreshToken`.

## 2. Truy cập API yêu cầu xác thực
Mọi API (ngoại trừ Auth) đều yêu cầu token ở Header:
`Authorization: Bearer <access_token>`

## 3. Product API
- `GET /api/v1/products`: Trả về danh sách phân trang. Param: `page`, `size`, `sort`, `direction`, `keyword`.
- `POST /api/v1/products`: Tạo sản phẩm (Cần quyền STAFF/ADMIN).
- Tương tự với PUT, DELETE.

## 4. Order API
- `POST /api/v1/orders`: Tạo đơn hàng. Data mẫu:
```json
{
  "customerId": 1,
  "notes": "Giao nhanh",
  "items": [
    {
      "productId": 1,
      "quantity": 2
    }
  ]
}
```
API này sẽ tự kiểm tra xem Product số 1 có đủ 2 cái trong tồn kho không, nếu đủ thì trừ tồn kho và tạo đơn.
- `PATCH /api/v1/orders/{id}/status?status=CANCELLED`: Chuyển trạng thái đơn, tự động cộng lại tồn kho.
""",
    "docs/SECURITY_GUIDE.md": """# Hướng Dẫn Về Security

## 1. Phân quyền (Role-based)
Hệ thống có 3 Role:
- `ADMIN`: Quản lý toàn quyền.
- `STAFF`: Quản lý danh mục, sản phẩm, khách hàng, đơn hàng.
- `USER`: Quyền cơ bản, đăng nhập ứng dụng.

Cách chặn quyền trong code: Dùng annotation `@PreAuthorize`.
Ví dụ: `@PreAuthorize("hasRole('ADMIN')")`

## 2. JWT (JSON Web Token)
- Nằm trong `JwtTokenProvider.java`.
- Token được ký bằng thuật toán HMAC SHA với `jwt.secret` (ở file application.yml).
- Trong thực tế, KHÔNG BAO GIỜ lưu secret cứng trong code. Phải lấy từ biến môi trường `System.getenv()` hoặc config server.
- Ở project này, `jwt.secret` là chuỗi ngẫu nhiên 256-bit được mã hóa Base64 dùng cho môi trường dev.

## 3. Password Hashing
- Password KHÔNG ĐƯỢC lưu plain-text (chữ trần) dưới database.
- Dùng thuật toán `BCrypt` (qua class `BCryptPasswordEncoder`) để băm mật khẩu. Hàm băm này tự động sinh ra Salt random nên cùng 1 pass "Admin@123" sẽ ra các chuỗi hash khác nhau ở DB, ngăn chặn tấn công Rainbow Table.
""",
    "docs/DATABASE_GUIDE.md": """# Hướng Dẫn Database & Flyway

## 1. JPA Auditing
- Các Entity thường kế thừa `BaseAuditEntity`.
- Nó có sẵn `@CreatedDate`, `@LastModifiedDate`, `@CreatedBy`, `@LastModifiedBy`.
- `AuditConfig.java` cấu hình Spring lấy ra tên user đang đăng nhập (từ Security Context) để tự động điền vào `@CreatedBy` và `@LastModifiedBy` mỗi khi Insert hoặc Update dữ liệu. Không cần phải tự viết code gán.

## 2. Flyway
- Các file SQL nằm ở `src/main/resources/db/migration`.
- Đặt tên theo format `V<version>__<description>.sql`. (VD: `V1__init.sql`). Hai dấu gạch dưới `__`.
- Lợi ích: Bất cứ máy dev nào kéo code về chạy đều sẽ tự động có đầy đủ bảng và dữ liệu giống nhau.
""",
    "docs/TESTING_GUIDE.md": """# Hướng Dẫn Testing

Dự án sử dụng JUnit 5 và Mockito.

## 1. Unit Test
Nằm trong thư mục `src/test/java/...`. Các test cho Service (VD: `OrderServiceTest`).
- Đặc điểm: Chạy rất nhanh, không cần khởi động Spring, không cần Database thật.
- Cách làm: Dùng `@Mock` để giả lập Repository (không gọi DB thật), `@InjectMocks` vào Service. Dùng `when(...).thenReturn(...)` để giả lập kết quả trả về của DB.

## 2. Integration Test
Nằm trong `IntegrationTest.java`.
- Đặc điểm: Chạy chậm hơn vì phải load toàn bộ Spring Boot context (`@SpringBootTest`), kết nối tới Database H2 (`@ActiveProfiles("test")`).
- Cách làm: Gọi thẳng API thông qua `MockMvc`, kiểm tra kết quả JSON trả về hoặc check database xem dữ liệu có bị thay đổi đúng không.
"""
}

for rel_path, content in files.items():
    abs_path = os.path.join(base_dir, rel_path.replace("/", os.sep))
    os.makedirs(os.path.dirname(abs_path), exist_ok=True)
    with open(abs_path, "w", encoding="utf-8") as f:
        f.write(content)

print("Created docs.")

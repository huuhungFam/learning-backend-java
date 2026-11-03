# Thứ tự làm một project Spring Boot từ con số 0

File này hướng dẫn cách đi từ ý tưởng ban đầu đến thiết kế database, API, rồi code các class Spring Boot theo thứ tự hợp lý. Khi tự làm project mới, đừng mở IDE lên code ngay. Hãy đi theo các bước dưới đây.

Lượt đầu đọc mục 1–8 và tự làm một module nhỏ. Mục 9 liệt kê file để tra theo source, không cần học thuộc; mục 10–11 dùng tự kiểm tra và luyện thêm. Nếu chỉ muốn đọc project đang có, đi theo `03_LEARNING_GUIDE.md`.

## 1. Bắt đầu từ bài toán, không bắt đầu từ code

Trước khi tạo class, hãy trả lời 5 câu hỏi:

1. Project này giải quyết vấn đề gì?
2. Người dùng chính là ai?
3. Người dùng có những hành động nào?
4. Dữ liệu nào cần lưu lại lâu dài?
5. Luồng nào là quan trọng nhất để demo hoặc phỏng vấn?

Ví dụ với project này:

- Vấn đề: quản lý sản phẩm, khách hàng và đơn hàng.
- Người dùng: admin, staff, user.
- Hành động chính: đăng nhập, quản lý danh mục, quản lý sản phẩm, tạo đơn hàng, cập nhật trạng thái đơn hàng.
- Dữ liệu cần lưu: users, roles, permissions, categories, products, customers, orders, order_details, refresh_tokens.
- Luồng quan trọng nhất: login -> lấy token -> tạo đơn hàng -> trừ tồn kho -> lưu chi tiết đơn.

## 2. Viết yêu cầu chức năng trước

Hãy viết danh sách chức năng ở mức nghiệp vụ, chưa cần nghĩ đến Java:

- Auth: đăng ký, đăng nhập, refresh token.
- Category: tạo, sửa, xóa mềm, xem danh sách.
- Product: tạo, sửa, xóa mềm, xem danh sách có phân trang.
- Customer: lưu hồ sơ khách hàng.
- Order: tạo đơn, tính tổng tiền, trừ tồn kho, cập nhật trạng thái.

Sau đó đánh dấu quyền:

| Chức năng | ADMIN | STAFF | USER |
|---|---:|---:|---:|
| Quản lý category | Có | Có | Không |
| Quản lý product | Có | Có | Không |
| Xem toàn bộ order | Có | Có | Không |
| Tạo order | Có | Có | Có |
| Login/Register | Có | Có | Có |

Khi đi làm, phần này giúp bạn tránh code lan man. Khi phỏng vấn, nó cho thấy bạn biết nghĩ theo nghiệp vụ trước khi nghĩ theo framework.

Quy ước xóa mềm của project: API đọc thông thường chỉ trả bản ghi `active=true`. Product thuộc Category đã bị vô hiệu hóa cũng không xuất hiện trong catalog, dù bản ghi Product vẫn còn để giữ lịch sử.

## 3. Thiết kế database trước khi code

Hãy tìm danh từ quan trọng trong yêu cầu. Danh từ thường trở thành bảng:

- User -> `users`
- Role -> `roles`
- Permission -> `permissions`
- Category -> `categories`
- Product -> `products`
- Customer -> `customers`
- Order -> `orders`
- OrderDetail -> `order_details`
- RefreshToken -> `refresh_tokens`

Sau đó xác định quan hệ:

- Một `Category` có nhiều `Product`.
- Một `Customer` có nhiều `Order`.
- Một `Order` có nhiều `OrderDetail`.
- Một `Product` xuất hiện trong nhiều `OrderDetail`.
- Một `User` có nhiều `Role`, một `Role` cũng thuộc nhiều `User`.
- Một `Role` có nhiều `Permission`, một `Permission` có thể thuộc nhiều `Role`; bảng trung gian là `roles_permissions`.
- Một `User` có nhiều `RefreshToken`.

Quy tắc dễ nhớ:

- Bảng nào là "cha" thì thường được tạo trước.
- Bảng nào chứa khóa ngoại thì tạo sau.
- Nếu có nhiều-nhiều, cần bảng trung gian.
- Không lưu dữ liệu tính toán nếu có thể tính lại, trừ khi đó là dữ liệu lịch sử cần đóng băng. Ví dụ `OrderDetail.unitPrice` phải lưu lại giá tại thời điểm mua, vì giá sản phẩm sau này có thể đổi.

## 4. Vẽ luồng API trước

Trước khi code Controller, hãy viết nháp endpoint:

| Method | Endpoint | Ý nghĩa |
|---|---|---|
| POST | `/api/v1/auth/register` | Đăng ký |
| POST | `/api/v1/auth/login` | Đăng nhập |
| POST | `/api/v1/auth/refresh` | Cấp access token mới |
| GET | `/api/v1/categories` | Xem danh mục |
| POST | `/api/v1/categories` | Tạo danh mục |
| GET | `/api/v1/products?page=1&size=10` | Xem sản phẩm có phân trang |
| POST | `/api/v1/orders` | Tạo đơn hàng |
| PATCH | `/api/v1/orders/{id}/status` | Cập nhật trạng thái đơn |

Ở bước này bạn chưa cần code. Mục tiêu là nhìn được frontend sẽ gọi gì và backend cần trả gì.

## 5. Thiết kế response chuẩn

Trước khi code từng API, hãy thống nhất response chung:

```json
{
  "status": 200,
  "message": "Thành công",
  "data": {}
}
```

Với lỗi validation, nên trả rõ field nào sai:

```json
{
  "status": 400,
  "message": "Dữ liệu không hợp lệ",
  "code": "SYS_4000",
  "fieldErrors": {
    "email": "Email không đúng định dạng"
  }
}
```

Vì vậy trong project Spring Boot nên có sớm:

- `ApiResponse`
- `PageResponse`
- `ErrorCode`
- `AppException`
- `GlobalExceptionHandler`

## 6. Thứ tự code class trong Spring Boot

Khi code một module mới, ví dụ `Coupon`, hãy đi theo thứ tự này:

### Bước 1: Migration

Tạo file Flyway trước:

```text
src/main/resources/db/migration/V3__create_coupons.sql
```

Mục tiêu: database là nền móng. Nếu bảng chưa rõ, code Entity thường sẽ phải sửa đi sửa lại.

### Bước 2: Entity

Tạo `Coupon.java`:

- Map đúng tên bảng bằng `@Table`.
- Map đúng cột bằng `@Column`.
- Khai báo quan hệ `@ManyToOne`, `@OneToMany` nếu có.
- Không nhét logic API vào Entity.

### Bước 3: Repository

Tạo `CouponRepository.java`:

- Extend `JpaRepository<Coupon, Long>`.
- Thêm query cần thiết như `existsByCode`, `findByActiveTrue`.
- Chỉ viết query khi method name không đủ rõ.

### Bước 4: Request DTO

Tạo `CouponRequest.java`:

- Chứa dữ liệu frontend gửi lên.
- Gắn validation như `@NotBlank`, `@NotNull`, `@Positive`.
- Không cho frontend gửi `id` nếu `id` do database sinh.

### Bước 5: Response DTO

Tạo `CouponResponse.java`:

- Chứa dữ liệu backend trả ra.
- Không trả field nhạy cảm.
- Có thể thêm field đọc dễ hơn, ví dụ `categoryName` thay vì chỉ có `categoryId`.

### Bước 6: Mapper

Tạo `CouponMapper.java`:

- Chuyển `Request -> Entity`.
- Chuyển `Entity -> Response`.
- Có method update để đắp dữ liệu mới vào entity cũ.

### Bước 7: Service

Tạo `CouponService.java`:

- Đây là nơi đặt nghiệp vụ.
- Kiểm tra trùng, kiểm tra tồn tại, kiểm tra quyền nghiệp vụ.
- Dùng `@Transactional` cho các hàm ghi dữ liệu.
- Không để Controller tự xử lý nghiệp vụ.

### Bước 8: Controller

Tạo `CouponController.java`:

- Nhận request.
- Gọi service.
- Trả `ApiResponse`.
- Gắn `@PreAuthorize` nếu API cần phân quyền.
- Không viết logic database ở Controller.

### Bước 9: Test

Viết test sau khi có luồng tối thiểu:

- Unit test cho Service: test logic nghiệp vụ.
- Integration test cho API quan trọng: test Controller + Service + Repository + Migration có chạy chung được không.

## 7. Thứ tự code một module CRUD chuẩn

Với một module CRUD bình thường, thứ tự gọn nhất là:

1. `Vx__create_table.sql`
2. `Entity`
3. `Repository`
4. `Request`
5. `Response`
6. `Mapper`
7. `Service`
8. `Controller`
9. `ServiceTest`
10. `IntegrationTest`

Nếu module có quan hệ với module khác, hãy code module cha trước.

Ví dụ trong project này:

1. `Role`, `User` trước vì auth cần user và role.
2. `Category` trước vì product cần category.
3. `Product` sau category.
4. `Customer` trước order.
5. `Order` và `OrderDetail` sau product + customer.
6. `Auth` và `Security` có thể làm sau khi user/role đã rõ.

## 8. Thứ tự làm cả project từ đầu đến cuối

Đây là checklist thực tế khi tự làm một backend mới:

1. Viết mô tả project trong 5-10 dòng.
2. Liệt kê actor: ai dùng hệ thống?
3. Liệt kê use case: họ làm được gì?
4. Liệt kê bảng database.
5. Xác định quan hệ giữa các bảng.
6. Viết nháp endpoint API.
7. Tạo Spring Boot project và thêm dependency.
8. Cấu hình `application.yml`.
9. Tạo Docker Compose cho database.
10. Viết Flyway migration.
11. Code common response + exception.
12. Code module đơn giản nhất trước.
13. Code module có quan hệ sau.
14. Code security/auth.
15. Thêm test.
16. Chạy `.\mvnw.cmd clean test`.
17. Viết README cách chạy.
18. Viết roadmap phần còn thiếu.

## 9. Thứ tự code theo cấu trúc `src` hiện tại

Nếu bạn muốn tự code lại đúng project này từ đầu, hãy đi theo thứ tự dưới đây. Đây là thứ tự thực tế hơn so với việc mở từng package theo bảng chữ cái.

### 9.1. Cấu hình nền

Code và cấu hình phần nền trước để Spring Boot có thể khởi động:

1. `src/main/java/com/learning/MiniOrderManagementApplication.java`
2. `src/main/resources/application.yml`
3. `src/main/resources/application-test.yml`
4. `src/main/resources/db/migration/V1__init_schema.sql`
5. `src/main/resources/db/migration/V2__insert_data.sql`
6. `src/main/resources/db/migration/V3__add_permissions_and_business_constraints.sql`
7. `src/main/resources/db/migration/V4__support_self_service_registration.sql`

Lý do: database schema và cấu hình là nền móng. Nếu Entity viết trước nhưng migration chưa rõ, bạn rất dễ phải sửa tên bảng, tên cột, quan hệ nhiều lần.

### 9.2. Common dùng chung

Sau phần nền, tạo các class dùng chung cho toàn hệ thống:

1. `common/entity/BaseAuditEntity.java`
2. `common/dto/ApiResponse.java`
3. `common/dto/PageResponse.java`

Lý do: nhiều Entity cần kế thừa `BaseAuditEntity`, nhiều Controller cần trả `ApiResponse`, các API danh sách cần `PageResponse`.

### 9.3. Exception

Tạo bộ xử lý lỗi sớm để các module sau dùng chung:

1. `exception/ErrorCode.java`
2. `exception/AppException.java`
3. `exception/GlobalExceptionHandler.java`

Lý do: khi code Service, bạn sẽ liên tục cần `throw new AppException(ErrorCode...)`. Nếu exception làm sau, các Service sẽ dễ bị hardcode lỗi lung tung.

### 9.4. Config

Code các config không phụ thuộc sâu trước:

1. `config/AuditConfig.java`
2. `config/OpenApiConfig.java`

Riêng `config/SecurityConfig.java` nên để sau khi đã có `user`, `security`, `auth` cơ bản, vì nó cần `JwtAuthenticationFilter`, `JwtAuthenticationEntryPoint`, `PasswordEncoder` và luật phân quyền.

### 9.5. User, Role và Permission

Code user/role trước auth:

1. `user/Permission.java`
2. `user/Role.java`
3. `user/User.java`
4. `user/PermissionRepository.java`
5. `user/RoleRepository.java`
6. `user/UserRepository.java`

Lý do: đăng nhập cần biết user là ai; phân quyền cần tải cả role và permission; refresh token cần liên kết về user.

### 9.6. Module đơn giản nhất: Category

Đây là module CRUD dễ nhất, nên code trước để làm mẫu cho các module sau:

1. `category/Category.java`
2. `category/CategoryRepository.java`
3. `category/CategoryRequest.java`
4. `category/CategoryResponse.java`
5. `category/CategoryMapper.java`
6. `category/CategoryService.java`
7. `category/CategoryController.java`

Lý do: `Category` ít phụ thuộc module khác. Học module này sẽ hiểu công thức CRUD chuẩn: Entity -> Repository -> DTO -> Mapper -> Service -> Controller.

### 9.7. Product

Code `Product` sau `Category`, vì mỗi product cần thuộc một category:

1. `product/Product.java`
2. `product/ProductRepository.java`
3. `product/ProductRequest.java`
4. `product/ProductResponse.java`
5. `product/ProductMapper.java`
6. `product/ProductService.java`
7. `product/ProductController.java`

Điểm cần chú ý khi học: `Product` bắt đầu có quan hệ `@ManyToOne`, phân trang, sort, và xử lý khóa ngoại `categoryId`.

### 9.8. Customer

Code customer trước order:

1. `customer/Customer.java`
2. `customer/CustomerRepository.java`
3. `customer/CustomerRequest.java`
4. `customer/CustomerResponse.java`
5. `customer/CustomerMapper.java`
6. `customer/CustomerService.java`
7. `customer/CustomerController.java`

Lý do: một đơn hàng phải thuộc về một khách hàng. Nếu chưa có `Customer`, `Order` sẽ không có điểm neo nghiệp vụ.

### 9.9. Order

Code order sau `Product` và `Customer`, vì đây là module nghiệp vụ phức tạp nhất:

1. `order/OrderStatus.java`
2. `order/Order.java`
3. `order/OrderDetail.java`
4. `order/OrderRepository.java`
5. `order/OrderDetailRequest.java`
6. `order/OrderRequest.java`
7. `order/OrderDetailResponse.java`
8. `order/OrderResponse.java`
9. `order/OrderMapper.java`
10. `order/OrderService.java`
11. `order/OrderController.java`

Điểm cần chú ý khi học:

- `Order` có quan hệ với `Customer`.
- `OrderDetail` có quan hệ với `Order` và `Product`.
- `OrderService.create()` là nơi thấy rõ `@Transactional`.
- `unitPrice` phải lưu giá tại thời điểm mua, không phụ thuộc giá hiện tại của product.
- Khi tạo order phải kiểm tra tồn kho, trừ kho, tính tổng tiền và lưu chi tiết đơn trong cùng một transaction.
- Kiểm tra ownership để USER chỉ tạo/xem đơn gắn với Customer của mình.
- Khi đăng ký, tạo User và hồ sơ Customer tối thiểu trong cùng transaction.
- USER có thể bỏ `customerId` khi tạo đơn; backend suy ra Customer từ tài khoản. ADMIN/STAFF tạo đơn hộ phải truyền `customerId`.
- Khóa Product theo thứ tự ID lúc kiểm tra/trừ kho để chống overselling và giảm deadlock.
- Khóa dòng Order trước khi đổi trạng thái để hai request không hoàn kho hai lần.
- Chỉ cho phép trạng thái đi theo luồng `PENDING -> PROCESSING -> SHIPPED -> DELIVERED`; hủy theo luật nghiệp vụ.

### 9.10. Token, Security và Auth

Sau khi đã có `User`, `Role`, hãy code phần đăng nhập và bảo mật:

1. `token/RefreshToken.java`
2. `token/RefreshTokenRepository.java`
3. `security/CustomUserDetails.java`
4. `security/CustomUserDetailsService.java`
5. `security/JwtTokenProvider.java`
6. `security/JwtAuthenticationFilter.java`
7. `security/JwtAuthenticationEntryPoint.java`
8. `config/SecurityConfig.java`
9. `auth/RegisterRequest.java`
10. `auth/LoginRequest.java`
11. `auth/TokenRefreshRequest.java`
12. `auth/TokenResponse.java`
13. `auth/AuthService.java`
14. `auth/AuthController.java`

Lý do: auth không đứng một mình. Nó cần user repository để tìm tài khoản, role để phân quyền, token repository để lưu refresh token, security filter để xác thực request.

### 9.11. Công thức nhớ nhanh theo project này

Nếu chỉ cần nhớ một dòng, hãy nhớ:

```text
resources/migration
-> common
-> exception
-> config nền
-> user/role/permission
-> category
-> product
-> customer
-> order
-> token/security/auth
-> test
```

Với từng module CRUD, luôn giữ công thức:

```text
Entity
-> Repository
-> Request DTO
-> Response DTO
-> Mapper
-> Service
-> Controller
-> Test
```

## 10. Cách biết mình đang code đúng hướng

Bạn đang đi đúng hướng nếu:

- Mỗi module có đủ `Entity`, `Repository`, `Request`, `Response`, `Mapper`, `Service`, `Controller`.
- Controller mỏng, Service chứa nghiệp vụ.
- Entity khớp Flyway migration.
- API trả response thống nhất.
- Lỗi nghiệp vụ dùng `AppException`.
- Test có thể bắt lỗi lệch schema hoặc lỗi logic.
- Người khác đọc README có thể chạy project mà không cần hỏi bạn.

Bạn đang đi sai hướng nếu:

- Code Controller gọi thẳng Repository quá nhiều.
- Entity bị trả thẳng ra API.
- Database tạo tay bằng PgAdmin nhưng không có migration.
- Mỗi API trả một kiểu JSON khác nhau.
- Không có test nào chạy qua được.
- Không biết nên code class nào trước class nào sau.

## 11. Bài tập tự làm

Sau khi học project này, hãy tự thêm module `Coupon` hoặc `Supplier` theo đúng thứ tự:

1. Viết yêu cầu.
2. Thiết kế bảng.
3. Viết migration.
4. Code Entity.
5. Code Repository.
6. Code Request/Response.
7. Code Mapper.
8. Code Service.
9. Code Controller.
10. Viết test.

Khi làm xong, chạy `.\mvnw.cmd clean test`. Nếu test xanh và bạn giải thích được vì sao từng class tồn tại, bạn đã bắt đầu học đúng cách làm backend thực tế.

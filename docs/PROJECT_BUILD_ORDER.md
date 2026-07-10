# Thứ tự làm một project Spring Boot từ con số 0

File này hướng dẫn cách đi từ ý tưởng ban đầu đến thiết kế database, API, rồi code các class Spring Boot theo thứ tự hợp lý. Khi tự làm project mới, đừng mở IDE lên code ngay. Hãy đi theo các bước dưới đây.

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
- Dữ liệu cần lưu: users, roles, categories, products, customers, orders, order_details, refresh_tokens.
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

## 3. Thiết kế database trước khi code

Hãy tìm danh từ quan trọng trong yêu cầu. Danh từ thường trở thành bảng:

- User -> `users`
- Role -> `roles`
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
  "data": {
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

## 9. Cách biết mình đang code đúng hướng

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

## 10. Bài tập tự làm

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

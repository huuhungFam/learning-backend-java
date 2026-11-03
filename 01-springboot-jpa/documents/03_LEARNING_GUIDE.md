# Lộ trình đọc source Backend

Dùng file này khi đã chạy được backend và muốn hiểu code. Nếu chưa hiểu Java hoặc Spring, đọc khái niệm tương ứng trong sách `01`; nếu muốn tự dựng một project mới, dùng `02_PROJECT_BUILD_ORDER.md`.

Đường dẫn `src/...`, `pom.xml` và các lệnh Maven bên dưới tính từ `01-springboot-jpa/backend/`.

## 1. Ba khái niệm cần phân biệt

| Khái niệm | Vai trò trong project | Điều dễ hiểu sai |
|---|---|---|
| DTO | Request giới hạn dữ liệu client gửi; Response giới hạn dữ liệu API công bố | Tách DTO chưa tự bảo đảm an toàn; mapper/service vẫn phải kiểm soát field |
| Transaction | Gộp lưu Order, chi tiết và trừ kho thành một đơn vị commit/rollback | Không tự ngăn hai request bán cùng lượng hàng; cần row lock hoặc cơ chế tương đương |
| Dependency Injection | Spring cấp repository/mapper cho Service qua constructor | Singleton là mặc định theo container, không tự làm Service thread-safe |

Ví dụ trong Service:

```java
private final ProductRepository productRepository;
```

`@RequiredArgsConstructor` của Lombok sinh constructor cho field `final`. Spring gọi constructor đó và truyền bean phù hợp; khi test, Mockito có thể truyền repository giả. Nếu có nhiều bean cùng kiểu thì phải chỉ rõ lựa chọn, chẳng hạn bằng `@Qualifier`.

Với `@Transactional`, mặc định Spring rollback khi `RuntimeException` hoặc `Error` thoát khỏi method qua proxy. Checked exception cần rule phù hợp như `rollbackFor`. Tự gọi method trong cùng object có thể bỏ qua proxy; một transaction cũng không rollback được email đã gửi hay HTTP request đến hệ thống khác.

## 2. Tuyến đọc theo module

Các “ngày” là nhóm buổi học. Chỉ chuyển tiếp khi tự giải thích được mục tiêu, không cần ép hoàn thành trong một tuần.

### Ngày 1: Cấu hình và định dạng lỗi

Đọc `pom.xml`, `application.yml`, sau đó `ErrorCode` → `AppException` → `GlobalExceptionHandler`.

Cần trả lời được: dependency nào dùng khi chạy/test, database lấy cấu hình từ đâu, lỗi Java biến thành HTTP status/code/message thế nào. Advice xử lý lỗi trong luồng MVC; lỗi Filter phải được chuyển tới resolver, không tự được Advice bắt ở mọi nơi.

### Ngày 2: CRUD Category

Đọc `CategoryController` → `CategoryRequest/Response` → `CategoryService` → `CategoryRepository/Category` → mapper → migration.

Lần theo một request tạo danh mục: JSON được validate ở đâu, tên trùng bị chặn ở đâu, mapper gán field nào và database dùng unique constraint gì. Sau đó thử tạo thành công và tạo trùng tên.

### Ngày 3: Quan hệ và phân trang Product

Đọc `Product`, `ProductRepository`, `ProductService`, `ProductController`.

Cần hiểu `categoryId` trong request được đổi thành Category thật thế nào; page 1-based được đổi sang 0-based ở đâu; query chỉ đọc Product/Category active ra sao. `LAZY` trì hoãn tải quan hệ, còn `EntityGraph`/fetch plan quyết định dữ liệu nào được tải cho query; LAZY không tự giải quyết N+1.

So sánh GET với update/delete: các thao tác ghi lấy row lock trước khi đọc Product để phối hợp với luồng thay đổi kho.

### Ngày 4: Nghiệp vụ Order

Đọc `OrderRequest`, `Order`, `OrderDetail`, `OrderStatus`, sau đó `OrderService.create/updateStatus`.

Luồng cần tự vẽ:

```text
Xác định Customer theo người gọi
→ khóa Product theo ID tăng dần
→ kiểm tra active, tồn kho và tổng tiền
→ chốt unitPrice, trừ kho, lưu Order + chi tiết
→ commit; hoặc rollback khi có lỗi
```

Cần giải thích được ownership, lý do chốt giá lúc mua, cách giữ hai phía quan hệ và vì sao hủy hai lần không được hoàn kho hai lần. Kiểm tra cả giới hạn tổng tiền `ORD_5006` và sức chứa tồn kho `ORD_5007`.

### Ngày 5: Xác thực và phân quyền

Đọc `CustomUserDetails/Service` → `JwtTokenProvider` → `JwtAuthenticationFilter` → `SecurityConfig` → `AuthService/Controller` và `RefreshTokenRepository`.

Vẽ riêng hai luồng: login bằng email/password và gọi API bằng access token. Sau đó giải thích refresh-token rotation, thứ tự khóa User trước token, permission và ownership. Logout thu hồi refresh token; access token đã cấp vẫn có thể dùng đến khi hết hạn.

### Ngày 6–7: Kiểm thử phần mình phụ trách

1. Đọc sách `14`, chọn một function như `ProductService.create`.
2. Lấy contract từ Controller/DTO, nhánh nghiệp vụ từ Service và lỗi từ handler.
3. Viết hai bảng Test Scenario/Test Case nếu task yêu cầu, chạy API và ghi Actual Result.
4. Đọc `ProductServiceTest`/`OrderServiceTest` để hiểu unit test; `ProductControllerTest` để hiểu MVC slice; `IntegrationTest` để hiểu luồng đầy đủ với H2/Flyway.
5. Chạy `.\mvnw.cmd test`, sửa thử một điều kiện trong code của bài thực hành và kiểm tra test có phát hiện lỗi không.

Unit test kiểm tra logic với dependency giả. Muốn chứng minh transaction/query/schema cần integration test; muốn chứng minh lock/isolation của PostgreSQL cần kiểm tra trên PostgreSQL thật. Không đồng nhất “test xanh” với “đã bao phủ mọi lỗi”.

## 3. Điều kiện kết thúc một vòng học

Bạn làm được một CRUD nhỏ tương tự, giải thích được một request từ Controller tới database và có test thành công/thất bại cho nó.

Sau đó dùng `09_JOB_READY_ROADMAP.md` để chọn bước tiếp theo. Redis, Kafka, Testcontainers và observability nâng cao là phần mở rộng; sách `12/13` cung cấp kiến thức nền, còn source hiện tại chưa triển khai đầy đủ.

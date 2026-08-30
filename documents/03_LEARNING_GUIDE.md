# 📚 Lộ Trình Đọc Code & Khái Niệm Cốt Lõi

Để học dự án này hiệu quả, đừng cố gắng mở file ra đọc lung tung. Hãy đọc theo thứ tự "Đi từ ngoài vào trong, đi từ dễ đến khó".

---

## 1. Các Khái Niệm Lý Thuyết Bạn Cần Mang Theo Balo

Trước khi nhúng tay vào code, hãy chắc chắn bạn nắm được 3 khái niệm sinh tử này:

### Khái niệm 1: DTO (Data Transfer Object)
- **Tại sao lại chia làm `Request` và `Response` mà không xài chung cái Entity?**
- Entity là thứ ánh xạ 1-1 với Database. Nếu bạn quăng cái Entity `User(id, username, password)` thẳng ra ngoài Frontend, Frontend sẽ nhìn thấy luôn cái password của người ta. Rất nguy hiểm!
- Ngược lại, nếu bạn lấy chung 1 cái class để cho Frontend gửi dữ liệu tạo mới lên, nhỡ Frontend lén nhét chữ `id=5` vào, nó có thể ghi đè làm hỏng data gốc.
=> **Quy tắc vàng:** Dữ liệu vào xài `Request` (kiểm duyệt nghiêm ngặt `@NotBlank`, không có ID). Dữ liệu ra xài `Response` (chỉ lộ những thứ cần thiết, giấu password đi). Entity ở giữa chỉ sống thầm lặng giao tiếp với DB.

### Khái niệm 2: @Transactional
- Khi bạn đặt lệnh mua hàng (`OrderService`), hệ thống sẽ phải làm 2 việc: Trừ tiền ở ví, Trừ tồn kho.
- Nếu trừ tiền thành công, nhưng lúc trừ tồn kho thì Database rớt mạng. Khách mất tiền nhưng không nhận được hàng!
- `@Transactional` là "Bình xịt keo". Nó dán 2 hành động đó lại thành 1 cục duy nhất: "Hoặc là tất cả cùng thành công, hoặc là xé nháp tất cả (Rollback) coi như chưa làm gì cả".

#### @Transactional dùng cho cả:
*   CREATE: tạo mới user/order/application
*   UPDATE: sửa profile, đổi trạng thái đơn hàng
*   DELETE: xóa record
*   READ + UPDATE: đọc product rồi trừ stock
*   READ nhiều relation lazy: đôi khi cần transaction để lazy loading còn session
#### Rule thực tế dễ nhớ
1. Method Service có ghi DB → `@Transactional`
2. Method Service chỉ đọc DB → `@Transactional(readOnly = true)` nếu muốn chuẩn
3. Method chỉ xử lý logic không đụng DB → không cần
4. Một save() đơn giản thì không bắt buộc, nhưng trong dự án thực tế, method Service có ghi DB thì thường vẫn nên đặt `@Transactional` để an toàn và thống nhất.
#### Câu nhớ nhanh
- `@Transactional` không phải chỉ dành cho “data đã có trong DB”.
- Nó dành cho mọi nghiệp vụ cần đảm bảo thao tác DB thành công cùng nhau hoặc thất bại cùng nhau.
- `@Transactional` = bảo vệ một nhóm thao tác DB bằng commit/rollback.
### Khái niệm 3: Dependency Injection (Tiêm Phụ Thuộc)
- Trong Spring Boot, bạn hiếm khi thấy chữ `new CategoryService()`. Tại sao?
- Spring hoạt động như một "Bà quản gia" (IoC Container). Khi khởi động, nó lùng sục tất cả những class có đánh dấu `@Service`, `@RestController`, `@Component`... đẻ ra một bản gốc duy nhất (Singleton) rồi nhét sẵn vào kho.
- Khi một Controller cần dùng Service, ta chỉ cần khai báo biến `private final CategoryService categoryService;` và dùng `@RequiredArgsConstructor`. Bà quản gia sẽ tự động lấy cái Service trong kho "tiêm" thẳng vào Controller cho ta dùng. Đây là lý do code cực kỳ sạch và dễ test!

---

## 2. Lộ Trình Đọc Source Code Xuyên Suốt (Bám sát kiến trúc thư mục)

Hãy mở IDE (IntelliJ / VS Code) lên và đi theo đúng lộ trình sau, đảm bảo 1 tuần là bạn thông não toàn bộ quy trình làm Backend!

Nếu mục tiêu của bạn là tự làm project mới từ ý tưởng ban đầu, hãy đọc `02_PROJECT_BUILD_ORDER.md` trước. File đó giải thích thứ tự: nghĩ yêu cầu -> thiết kế database -> viết API nháp -> code migration -> entity -> repository -> DTO -> mapper -> service -> controller -> test.

### Ngày 1: Nhìn tổng quan & Cổng kiểm soát rác
1. Mở `pom.xml`: Xem khai báo các vũ khí (Spring Web, Data JPA, Security, Lombok...).
2. Mở `application.yml` ở nhánh `src/main/resources`: Xem cấu hình nối DB, khai báo mật khẩu JWT.
3. Mở thư mục `exception`:
   - Đọc `ErrorCode.java`: Xem từ điển các loại lỗi.
   - Đọc `AppException.java`
   - Đọc `GlobalExceptionHandler.java`: Xem cách biến những lỗi "màu đỏ chót" của Java thành cục JSON "màu xanh rành mạch" trả cho FrontEnd.

### Ngày 2: Luồng dữ liệu Đơn giản nhất (Category)
Mở gói `category` và đọc theo thứ tự đường đi của 1 mũi tên:
1. Đọc `Category.java` (Entity): Thấy `@Entity`, `@Table`.
2. Đọc `CategoryRequest` & `CategoryResponse`: Thấy cách chia cắt dữ liệu.
3. Đọc `CategoryRepository`: Thấy nó extends `JpaRepository` không cần viết lệnh SQL nào vẫn xài được hàm `save()`, `findAll()`.
4. Đọc `CategoryService`: Chỗ chứa não bộ (Kiểm tra nếu trùng tên thì `throw new AppException`).
5. Đọc `CategoryController`: Đón API từ Postman, gọi Service, trả về `ApiResponse`.

### Ngày 3: Luồng Dữ liệu Quan hệ & Phân trang (Product)
Mở gói `product`:
1. Đọc `Product.java`: Hiểu khái niệm "Lỗi N+1" và tầm quan trọng của `@ManyToOne(fetch = FetchType.LAZY)`.
2. Đọc `ProductService` & `ProductController`: Chú ý cái hàm `getAll()` nó truyền `Pageable` vào để thực hiện cắt lát Phân trang dữ liệu thay vì lấy hàng triệu dòng cùng lúc.

### Ngày 4: Trùm Cuối Nghiệp Vụ (Order)
Mở gói `order`. Đây là module phức tạp nhất thể hiện rõ kỹ năng của bạn.
1. Đọc `Order.java` & `OrderDetail.java`: Chú ý cách cài đặt quan hệ 1-Nhiều hai chiều (`CascadeType.ALL`, `orphanRemoval = true`).
2. Tụng kinh file `OrderService.java` (hàm `create` và `updateStatus`): 
   - Thấy được chữ `@Transactional` tỏa sáng.
   - Hiểu lý do tại sao phải dùng `unitPrice` lưu cứng lại trong OrderDetail chứ không lấy giá móc từ Product sang (Vì giá Product có thể tăng giảm trong tương lai, nhưng hóa đơn quá khứ không được phép đổi giá).

### Ngày 5: Trái tim Bảo Mật (Security & Auth)
Bây giờ nhảy sang thư mục hệ thống `security` và `auth` để hiểu cách "Khóa cửa".
1. Đọc gói `token` (`RefreshToken`): Nơi lưu trữ vé VIP dài hạn dưới Database.
2. Đọc `CustomUserDetails` & `CustomUserDetailsService`: Cách dạy Spring Security làm sao để lôi User từ Database lên.
3. Đọc `JwtTokenProvider`: Nhà máy in thẻ và bóc thẻ JWT.
4. Đọc `JwtAuthenticationFilter`: Chú bảo vệ đứng ở cửa chặn bắt kiểm tra thẻ.
5. Đọc `SecurityConfig`: Ma trận điều phối bảo vệ (link nào cấm, link nào mở).
6. Đọc `AuthService` và `AuthController`: Mọi thứ kết hợp lại tạo thành luồng Đăng nhập -> Cấp Token hoàn chỉnh.

### Ngày 6 & 7: Viết Code Tự Động (Testing)
1. Chạy thử lệnh `.\mvnw.cmd test` trên Windows.
2. Mở thư mục `src/test/java/...`
3. Đọc file `OrderServiceTest.java`: Để hiểu cách dùng diễn viên đóng thế `@Mock` cho Unit Test.
4. Đọc file `IntegrationTest.java`: Để hiểu cách Spring Boot bật cả ứng dụng, chạy Flyway trên H2 test DB, rồi dùng `MockMvc` gọi API login giống request thật từ frontend.
5. Tự kiểm tra lại: Nếu bạn đổi sai tên bảng trong Flyway hoặc đổi sai cột trong Entity, integration test phải đỏ. Đây là cách đi làm thật: không đoán, mà để test bắt lỗi lệch contract.

Hoàn thành lộ trình này, bạn đã có nền tảng tốt cho Fresher/Junior Spring Boot Backend. Project hiện **đã có** Dockerfile cho app, Docker Compose profile `full`, GitHub Actions CI, Actuator health/request ID và pessimistic locking chống overselling. Bước thực hành tiếp theo là triển khai Testcontainers PostgreSQL/concurrency test, metrics–Prometheus/structured logging, Redis cache, queue, upload file và search nâng cao. Lý thuyết JVM–Redis–Kafka–distributed systems–DSA đã nằm trong `13_JAVA_BACKEND_ADVANCED_AND_DSA_BOOK.md`; có tài liệu không đồng nghĩa source đã tích hợp công nghệ đó.

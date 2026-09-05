# Hướng Dẫn Database & Flyway

## 1. JPA Auditing (Tự động ghi log Hệ thống)

### 1.1. Vấn đề thực tế (Why?)
Với nhiều bảng nghiệp vụ quan trọng như `users`, `products` và `orders`, team thường cần trả lời bốn câu hỏi:
1. **Dòng dữ liệu này được tạo ra lúc nào?** (`created_at`)
2. **Ai là người đã tạo ra nó?** (`created_by`)
3. **Nó được sửa lần cuối vào lúc nào?** (`updated_at`)
4. **Ai là người sửa nó lần cuối cùng?** (`updated_by`)

Nếu làm theo cách "nông dân" (Thủ công): Ở mỗi file Service (ví dụ `CategoryService.java`), trước khi gọi hàm `save()`, bạn phải tự code:
```java
category.setCreatedAt(LocalDateTime.now());
category.setCreatedBy(userDangDangNhap);
// ... Lặp lại đoạn code này cho hàng chục class khác nhau! Cực kỳ mệt mỏi và dễ quên.
```

### 1.2. Giải pháp: Phép thuật của JPA Auditing
Spring Data JPA cung cấp **JPA Auditing** để tự động điền các field audit cho Entity đã cấu hình auditing listener và annotation tương ứng. Nó không tự áp dụng cho mọi bảng hoặc mọi câu SQL nằm ngoài JPA.

Để sử dụng phép thuật này, dự án đã thiết lập 3 bước cực kỳ chuẩn chỉ:

**Bước 1: Tạo ra một "Ông nội" chung (`BaseAuditEntity.java`)**
Bạn có thể mở file `com.learning.common.entity.BaseAuditEntity.java` lên xem. Đây là một Class chứa sẵn 4 trường (field) cần thiết, được đánh các Annotation đặc biệt:
- `@CreatedDate`: Tự động điền ngày giờ hiện tại khi Insert.
- `@LastModifiedDate`: Tự động điền ngày giờ hiện tại khi Update.
- `@CreatedBy`: Tự động điền tên người tạo khi Insert.
- `@LastModifiedBy`: Tự động điền tên người sửa khi Update.

**Bước 2: Cho các "Cháu" kế thừa (Extends)**
Thay vì class nào cũng phải khai báo lại 4 trường trên, giờ đây `Category.java`, `Product.java`, `Order.java` chỉ cần viết thêm chữ `extends BaseAuditEntity`. Ngay lập tức, chúng được thừa hưởng toàn bộ siêu năng lực ghi log tự động.

**Bước 3: Chỉ cho Spring biết "Ai đang đăng nhập?" (`AuditConfig.java`)**
Ngày giờ thì máy tính tự lấy được, nhưng làm sao Spring biết "Ai" đang là người tạo/sửa để điền vào `@CreatedBy`?
Hãy mở file `com.learning.config.AuditConfig.java`. File này đóng vai trò như một tên "Chỉ điểm". Nó lục lọi trong `SecurityContextHolder` (nơi lưu trữ thông tin Đăng nhập bằng JWT) để bóc ra cái Email của người dùng hiện tại, rồi đưa cho JPA Auditing để ghi xuống Database.

`AuditConfig` cũng đặt `@EnableJpaAuditing(auditorAwareRef = "auditorProvider")` để kích hoạt auditing. Đặt ở cấu hình JPA riêng giúp `@WebMvcTest` không phải khởi tạo persistence layer chỉ vì dùng chung lớp khởi động ứng dụng.

🌟 **Kết quả:** Code của bạn ở các Service trở nên cực kỳ sạch sẽ. Bạn cứ vô tư gọi `repository.save()`, mọi thủ tục hành chính liên quan đến ngày tháng và người sửa đã có JPA Auditing lo hết dưới gầm xe!

## 2. Flyway (Công cụ Quản lý phiên bản Database)

### 2.1. Vấn đề thực tế (Why?)
Khi bạn code một mình, việc mở PgAdmin lên rồi click chuột tạo bảng `users`, tạo bảng `products` rất dễ dàng. 
Nhưng khi đi làm thực tế trong 1 Team có 10 người, vấn đề thảm họa sẽ xảy ra:
- Bạn vừa tạo thêm bảng `orders` ở máy bạn, làm sao 9 người kia cũng có bảng `orders` giống hệt bạn để chạy code? 
- Không lẽ bạn bảo họ: *"Ê, mở PgAdmin lên tạo bảng orders đi, nhớ thêm 3 cột id, total, status nhé"*? Họ gõ sai 1 chữ là code sập toàn tập!
- Khi dự án đẩy lên Server thật (Production), ai sẽ là người vào Server để tạo bảng? Rất nguy hiểm nếu làm thủ công.

### 2.2. Giải pháp: Flyway - "Git" dành cho Database
Để giải quyết bài toán trên, project dùng **Flyway**. Có thể hình dung nó giống version history cho schema, nhưng Flyway không thay thế Git: Git lưu source, còn Flyway ghi lịch sử migration đã áp dụng trong chính database.

Theo convention của project, thay đổi schema được viết thành migration SQL và commit cùng code thay vì chỉnh thủ công bằng PgAdmin. Flyway chạy các migration chưa áp dụng theo thứ tự, giúp các môi trường có lịch sử schema có thể kiểm tra và tái tạo. Kết quả vẫn phụ thuộc đúng database engine, quyền, extension, cấu hình và việc migration chạy thành công; không nên tuyên bố Flyway tự bảo đảm mọi môi trường giống nhau 100%.

### 2.3. Quy tắc của Flyway trong dự án này
**1. Vị trí đặt file:**
Tất cả các file kịch bản SQL đều phải nằm ở: `src/main/resources/db/migration/`

**2. Quy tắc đặt tên (BẮT BUỘC PHẢI CHUẨN KỂ TỪ DẤU CHẤM DẤU PHẨY):**
Format bắt buộc: `V<Version>__<Tên_Mô_Tả>.sql`
- Chữ `V` viết hoa.
- Kế tiếp là số Version (Ví dụ: `1`, `2`, `3` hoặc `1.1`).
- Bắt buộc phải có **2 DẤU GẠCH DƯỚI (`__`)**. Nhớ kỹ: 2 dấu gạch chứ không phải 1.
- Cuối cùng là tên mô tả (Ví dụ: `init`, `insert_data`).
- *Ví dụ chuẩn trong dự án:* `V1__init_schema.sql` (tạo schema), `V2__insert_data.sql` (seed data), `V3__add_permissions_and_business_constraints.sql` (permission/constraint), `V4__support_self_service_registration.sql` (cho phép hồ sơ đăng ký ban đầu chưa có phone) và `V5__strengthen_data_integrity.sql` (siết toàn vẹn dữ liệu).

**3. Cách Flyway hoạt động dưới gầm xe:**
- Lần đầu bạn chạy Spring Boot, Flyway chạy tuần tự `V1 -> V2 -> V3 -> V4 -> V5`.
- Nó tự tạo bảng `flyway_schema_history` để ghi version, checksum và trạng thái từng migration.
- Lần sau, Flyway bỏ qua migration đã chạy và chỉ thực hiện version mới hơn.
- Khi migration như `V1__init_schema.sql` đã chạy trên môi trường dùng chung, không sửa nội dung rồi coi như chưa có gì xảy ra. Flyway validation sẽ phát hiện checksum lệch và thường làm ứng dụng thất bại khi khởi động. Cách thông thường là tạo migration mới để forward-fix; `repair` chỉ dùng khi team hiểu rõ lịch sử và chủ động xử lý trường hợp đặc biệt.
- Nếu hiện tại project đã tới V5 và muốn thêm một cột vào `users`, bạn tạo file mới `V6__add_column_phone.sql` chứa `ALTER TABLE...`. Đó chính là cách quản lý lịch sử (Version Control) của Database.
- `baseline-on-migrate` đang để `false`: project sở hữu schema từ V1. Chỉ bật baseline khi tiếp quản database cũ đã tồn tại trước Flyway và đã kiểm tra schema thật sự tương thích.

## 3. Transaction không đồng nghĩa với khóa đồng thời

`@Transactional` bảo đảm các thay đổi trong một transaction cùng commit hoặc cùng rollback. Nó không tự ngăn hai request cùng đọc tồn kho bằng 10 rồi cùng bán 8 sản phẩm.

Project dùng `PESSIMISTIC_WRITE` cho Product trong luồng đặt/hủy/khôi phục đơn và cập nhật/xóa mềm sản phẩm, Order khi đổi trạng thái, User khi login/logout/refresh và RefreshToken khi rotation. Các luồng thay đổi phiên cùng khóa User trước rồi mới khóa/sửa token. Chỉ khóa token riêng lẻ chưa ngăn được refresh tạo token mới lọt qua thao tác revoke-all của logout.

Database giữ khóa đến cuối transaction; các thao tác ghi/khóa cạnh tranh phải chờ. Một SELECT thông thường vẫn có thể đọc phiên bản đã commit theo MVCC; row lock không chặn mọi lượt đọc. Entity đã tải trước đó vào persistence context cũng không tự được refresh chỉ vì sau đó lấy lock. Vì vậy phải lấy khóa trước khi đọc state dùng để quyết định ghi. Xem [PostgreSQL: Explicit Locking](https://www.postgresql.org/docs/15/explicit-locking.html).

`AppException` là RuntimeException nên mặc định gây rollback. Ví dụ `delete(expiredToken)` rồi `throw AppException` trong cùng transaction sẽ hoàn tác cả delete; source hiện chỉ từ chối token hết hạn và để việc dọn dữ liệu cho job riêng chưa triển khai. Xem [Spring: rollback rules](https://docs.spring.io/spring-framework/reference/data-access/transaction/declarative/rolling-back.html).

Khi khóa nhiều Product, query sắp xếp theo ID để các transaction lấy khóa cùng thứ tự. Cách này giảm deadlock nhưng không thay thế việc giữ transaction ngắn và xử lý lỗi deadlock/retry ở hệ thống lớn.

Các lựa chọn thường gặp:

- Optimistic locking với `@Version`: phù hợp khi xung đột hiếm, request thua phải retry hoặc báo conflict.
- Pessimistic locking: phù hợp đoạn ghi ngắn, xung đột có thể xảy ra; phải giữ transaction ngắn để tránh chờ lâu/deadlock.
- Atomic update: `UPDATE products SET stock = stock - :quantity WHERE id = :id AND stock >= :quantity`; kiểm tra số dòng update.

## 4. Constraint là lớp bảo vệ cuối ở Database

Validation ở DTO giúp trả lỗi dễ hiểu, nhưng hai request vẫn có thể vượt qua kiểm tra trùng trước khi insert. Vì vậy schema tiếp tục cần `UNIQUE`, `NOT NULL`, foreign key và check constraint phù hợp.

Migration V3 bổ sung:

- `permissions` và `roles_permissions`.
- Unique `customers.user_id` để một tài khoản chỉ có một hồ sơ customer trong mô hình hiện tại.
- Unique `(order_id, product_id)` để một sản phẩm không xuất hiện hai dòng trong cùng đơn.

Migration V4 cho phép `customers.phone` tạm thời null vì đăng ký chỉ tạo hồ sơ tối thiểu. `CustomerRequest` của API quản trị vẫn bắt buộc phone; đây là ví dụ cho việc validation theo từng use case có thể chặt hơn constraint dùng chung của bảng.

Migration V5 bổ sung lớp bảo vệ khi dữ liệu không đi qua DTO/API:

- Các cờ `active` và `revoked` không được null.
- Giá sản phẩm, tồn kho, tổng tiền và đơn giá không được âm.
- Số lượng trong chi tiết đơn phải lớn hơn 0.
- Trạng thái đơn chỉ nhận các giá trị có trong `OrderStatus`.

Cột giá dùng `DECIMAL(15,2)`: tối đa 13 chữ số phần nguyên và 2 chữ số thập phân. `ProductRequest.price` kết hợp `@NotNull`, `@DecimalMin` và `@Digits(integer = 13, fraction = 2)` để từ chối dữ liệu vượt giới hạn trước khi DB làm tròn hoặc báo lỗi. `BigDecimal` chính xác về phép tính thập phân nhưng không tự giới hạn theo schema.

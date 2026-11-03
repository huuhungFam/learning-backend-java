# Database, JPA Auditing và Flyway

Đọc sau chương 10 của sách `01`. File này tập trung vào cách schema, entity và transaction phối hợp trong project; không cần học lại toàn bộ SQL ở đây.

Schema là cấu trúc bảng/cột và các ràng buộc dữ liệu; mapping là khai báo nối field Java với bảng/cột. Migration là file SQL thay đổi schema theo phiên bản. Ví dụ thêm cột `phone` cần thay đổi schema và kiểm tra mapping tương ứng, không chỉ thêm field vào class Java.

## 1. Auditing ghi thông tin gì?

`BaseAuditEntity` cung cấp bốn field:

| Field | Annotation | Ý nghĩa |
|---|---|---|
| createdAt | `@CreatedDate` | Thời điểm tạo |
| updatedAt | `@LastModifiedDate` | Thời điểm sửa gần nhất |
| createdBy | `@CreatedBy` | Người tạo |
| updatedBy | `@LastModifiedBy` | Người sửa gần nhất |

Cơ chế hoạt động qua ba thành phần:

1. Entity kế thừa `BaseAuditEntity`, nơi có `@EntityListeners(AuditingEntityListener.class)`.
2. `AuditConfig` bật `@EnableJpaAuditing` và khai báo `auditorProvider`.
3. Provider lấy tên người dùng từ SecurityContext; nếu chưa xác thực thì dùng `SYSTEM`.

Ví dụ khi ADMIN tạo Product qua JPA, listener điền ngày tạo và email vào audit field trước khi ghi DB. Service không phải tự gán từng field.

Đây là metadata của bản ghi, không phải lịch sử đầy đủ mọi thay đổi và không thay log truy cập. SQL trực tiếp hoặc bulk JPQL update có thể bỏ qua entity listener; khi dùng những đường ghi đó phải tự xử lý audit nếu cần. Đặt cấu hình auditing riêng giúp MVC slice test không phải khởi tạo JPA.

## 2. Flyway quản lý schema thế nào?

Git lưu file SQL; Flyway thực thi migration còn thiếu và lưu lịch sử trong database. Nhờ vậy team có thể tạo schema theo cùng một chuỗi thay đổi thay vì sửa bảng bằng tay.

Đường dẫn tính từ `backend/`:

```text
src/main/resources/db/migration/
  V1__init_schema.sql
  V2__insert_data.sql
  V3__add_permissions_and_business_constraints.sql
  V4__support_self_service_registration.sql
  V5__strengthen_data_integrity.sql
```

Với versioned migration của project, tên có dạng `V<version>__<description>.sql`: hai dấu gạch dưới phân cách version và mô tả. Flyway còn có loại migration khác; ở đây chỉ học loại project đang dùng.

Trên database trống, Flyway chạy V1 đến V5 rồi ghi version/checksum vào `flyway_schema_history`. Lần khởi động sau, nó kiểm tra lịch sử và chạy migration mới.

Các quy tắc cần nhớ:

- Không sửa migration đã áp dụng trên môi trường dùng chung. Muốn thêm cột sau V5, tạo V6.
- Checksum lệch là dấu hiệu file SQL khác lịch sử đã chạy. Khôi phục file cũ và viết forward-fix; không chạy `repair` chỉ để bỏ qua lỗi mà chưa xác minh schema.
- `ddl-auto: validate` để Hibernate kiểm tra mapping/schema; Flyway chịu trách nhiệm thay đổi schema. Validate không chứng minh mọi constraint/index đều đúng.
- `baseline-on-migrate: false` phù hợp vì project sở hữu schema từ V1. Baseline dành cho tiếp quản schema đã tồn tại và phải xác minh tính tương thích trước.
- Volume PostgreSQL giữ dữ liệu qua các lần tạo lại container. Flyway không tự xóa dữ liệu cũ.

## 3. Transaction và khóa giải quyết hai việc khác nhau

Transaction (giao dịch) gộp nhiều thao tác: commit chốt thay đổi, rollback hủy thay đổi của giao dịch. Trong Spring, mặc định `AppException` là RuntimeException nên gây rollback khi thoát qua proxy, tức lớp bọc Spring dùng để mở/kết thúc transaction quanh method Service.

Ví dụ Order phải lưu chi tiết và trừ kho cùng nhau. Nếu ghi Order thất bại, kho cũng phải trở về như cũ. Nhưng chỉ `@Transactional` chưa ngăn hai người cùng đọc kho 10 rồi cùng mua 8.

Project dùng `PESSIMISTIC_WRITE`:

| Dòng được khóa | Luồng sử dụng |
|---|---|
| Product | Đặt/hủy/khôi phục Order; update/delete Product |
| Order | Đổi trạng thái, tránh hoàn kho hai lần |
| User rồi RefreshToken | Login/logout/refresh phối hợp việc cấp và thu hồi phiên |

Row lock là khóa dòng dữ liệu để các thao tác ghi cạnh tranh phải chờ. Deadlock xảy ra khi các transaction giữ khóa và chờ lẫn nhau. Khóa nhiều Product theo ID tăng dần giúp giảm nguy cơ này; khóa giữ đến cuối transaction nên transaction cần ngắn.

Chi tiết để tra sau: PostgreSQL dùng MVCC (quản lý nhiều phiên bản dữ liệu), nên row lock không chặn mọi SELECT thông thường. Persistence context là nơi JPA giữ các entity đã tải trong một phạm vi làm việc; entity ở đó không tự được đọc mới chỉ vì sau đó lấy lock. Trong luồng của project, phải lấy khóa trước khi đọc state dùng để quyết định ghi. Xem [PostgreSQL: Explicit Locking](https://www.postgresql.org/docs/15/explicit-locking.html).

Một lỗi dễ gặp: gọi `delete(expiredToken)` rồi throw AppException trong cùng transaction sẽ rollback cả delete. Source hiện từ chối token hết hạn; job dọn token cũ chưa được triển khai. Xem [Spring: rollback rules](https://docs.spring.io/spring-framework/reference/data-access/transaction/declarative/rolling-back.html).

Các lựa chọn khác để học tiếp: optimistic lock bằng `@Version`, hoặc atomic SQL trừ kho có điều kiện và kiểm tra số dòng update. Row lock không phát hiện form mà người dùng mở từ lâu; muốn xử lý dữ liệu client đã cũ cần version/If-Match hoặc API điều chỉnh kho riêng.

## 4. Constraint bảo vệ dữ liệu từ mọi đường ghi

DTO validation giúp trả lỗi dễ hiểu. Database constraint vẫn cần vì dữ liệu còn có thể đi qua SQL tay/import, hoặc hai request cùng vượt qua bước kiểm tra trùng.

| Migration | Nội dung chính |
|---|---|
| V1–V2 | Schema, foreign key/unique và seed data |
| V3 | Permission; unique customers.user_id; unique (order_id, product_id) |
| V4 | Cho phép phone null khi self-register tạo Customer tối thiểu |
| V5 | Boolean không null; tiền/kho không âm; quantity dương; tập trạng thái Order hợp lệ |

`CustomerRequest` quản trị vẫn bắt buộc phone dù cột DB cho null. Hai luật phục vụ hai use case khác nhau.

Giá và tổng tiền dùng `DECIMAL(15,2)`: 13 chữ số nguyên, 2 chữ số thập phân, tối đa `9999999999999.99`. `ProductRequest.price` dùng `@NotNull`, `@DecimalMin` và `@Digits(integer = 13, fraction = 2)` để kiểm tra số chữ số ngay ở đầu vào.

BigDecimal không tự giới hạn theo schema: giá từng món hợp lệ vẫn có thể tạo tổng đơn quá lớn. Service kiểm tra tổng trước khi trừ kho, trả `409/ORD_5006` nếu vượt giới hạn. Kho dùng Integer; khi hoàn kho, phép cộng được tính bằng long để phát hiện vượt `2147483647`, trả `409/ORD_5007`. Hai lỗi này giữ nguyên tồn kho và trạng thái đơn.

## 5. Tự kiểm tra sau khi đọc

Giải thích được: entity listener chạy khi nào; vì sao SQL tay có thể bỏ qua auditing; vì sao không sửa V1 đã chạy; transaction khác row lock ở đâu; và vì sao DTO hợp lệ chưa bảo đảm tổng tiền vừa cột database. Chạy test H2 để kiểm tra nhanh, dùng PostgreSQL thật cho dialect/lock/isolation.

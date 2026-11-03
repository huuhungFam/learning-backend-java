# Thứ tự xây backend bán hàng MyBatis

File này giải thích cách tự xây lại source hiện tại. [Sách 24 chương](04_JAVA17_MYBATIS_BACKEND_BOOK.md) diễn giải kỹ từng phần; [bài thực hành](05_API_PRACTICE_AND_TESTING.md) giúp chạy và kiểm chứng.

Đọc file này sau khi đã chạy được một CRUD Category. Đây là thứ tự **làm project**, không phải yêu cầu đọc toàn bộ SQL/Java trước khi thử request đầu tiên.

## 1. Bắt đầu từ yêu cầu

Chọn quản lý bán hàng: xem/sửa catalog, hồ sơ khách, đăng nhập/phân quyền, đặt nhiều mặt hàng, giữ tồn kho, cập nhật đơn, tra cứu và báo cáo.

Mỗi use case phải có người dùng, input/output, điều kiện thành công và lỗi. Ví dụ đặt hàng: USER chỉ đặt cho mình, giá lấy từ DB, quantity dương, không vượt kho, cùng sản phẩm chỉ một dòng, mọi thay đổi cùng rollback nếu lỗi.

Use case là một việc người dùng muốn hoàn thành, ví dụ “đặt đơn”. Input/output là dữ liệu vào/ra; nghiệp vụ là các quy tắc như “không mua quá tồn kho”. Viết các quy tắc này trước giúp biết cần kiểm gì và test gì.

Chốt phạm vi: bản này chưa có payment/refund/return/invoice, tax/discount hay email/upload. Ghi rõ để không thiết kế trạng thái và báo cáo vượt quá dữ liệu hiện có.

## 2. Thiết kế database

~~~text
Category 1 --- n Product
User 1 --- 0..1 Customer 1 --- n Order 1 --- n OrderDetail n --- 1 Product
User n --- n Role n --- n Permission
User 1 --- n RefreshToken
~~~

Với mỗi bảng, chọn PK/FK, NOT NULL/UNIQUE/CHECK, index, chính sách soft delete và field snapshot. Tên/giá sản phẩm và địa chỉ đơn cần giữ lịch sử. User và Customer tách bảo mật khỏi nghiệp vụ.

PK là khóa chính, FK là khóa ngoại. Soft delete là ẩn dòng bằng trạng thái; snapshot là bản sao dữ liệu đã chốt như giá lúc mua. Nếu các khái niệm này chưa rõ, tra chương 5 của sách trước khi tự vẽ bảng mới.

V1 tạo categories được giữ nguyên. V2 thêm timestamp và schema bán hàng. Thay đổi mới sau khi đã chạy phải dùng V3 trở đi. Không tự sửa DB bằng tay rồi quên migration.

## 3. Phác API trước khi code

Xác định URL/method, request/response, status và quyền. List trả PageResponse; lỗi dùng ProblemDetail. USER lấy hồ sơ từ token; admin/staff đặt hộ chỉ rõ customerId. Định nghĩa status transition trước khi viết updateStatus.

Bảng endpoint hiện tại nằm ở file 05; dùng làm hợp đồng, không đoán URL bằng tên method Java.

## 4. Thứ tự code trong src cho một module

1. resources/db/migration/Vn__...sql: schema/ràng buộc/index.
2. module/Model.java: field, constructor/getter/setter, mapping với cột.
3. module/ModelMapper.java: hợp đồng SQL, @Param, kiểu trả, số dòng ảnh hưởng.
4. resources/mapper/ModelMapper.xml: namespace/id/resultMap, SQL bind, generated key.
5. module/ModelRequest.java và ModelResponse.java: validation và dữ liệu được xuất.
6. module/ModelService.java: constructor injection, nghiệp vụ, transaction, mapping thủ công.
7. module/ModelController.java: HTTP, @Valid, permission, gọi service.
8. src/test/...: happy path, dữ liệu sai, quyền, rollback và cạnh tranh nếu có.

Một luồng nhỏ nên chạy xuyên suốt trước khi viết hết mọi module. Helper common chỉ thêm khi có nhu cầu thật; không cần tạo interface Service/ServiceImpl nếu chưa có lý do.

## 5. Thứ tự module hiện có

| Mốc | Đã triển khai | Kiến thức học |
|---|---|---|
| Category | Có | JavaBean/DTO/CRUD/soft delete/COUNT |
| Product | Có | FK, JOIN, tiền, tồn, filter/sort |
| Customer | Có | Guest, profile /me, contact, ownership |
| Auth/Security | Có | BCrypt, JWT, refresh, roles/permissions |
| Order/Detail | Có | Nhiều mặt hàng, snapshot, transaction, lock, trạng thái |
| Report | Có | COUNT/SUM/GROUP BY, UTC và định nghĩa báo cáo |
| PostgreSQL tests | Có | Testcontainers, rollback và ba tình huống race |
| Docker/profile | Có | Local/full, prod secret, health/request ID |

Khi đọc source có thể xem Auth sau CRUD. Khi tự triển khai bảo vệ Order, hoàn thiện CurrentUser/Auth và hồ sơ Customer trước để kiểm ownership đúng.

## 6. Thứ tự tạo đơn

Xác định Customer từ token hoặc quyền đặt hộ -> kiểm active -> kiểm items trùng -> khóa mọi Product theo ID tăng -> kiểm sản phẩm/danh mục/kho -> trừ kho và tính tổng -> INSERT Order lấy ID -> INSERT từng Detail -> dựng response.

Toàn bộ trong một transaction. Nếu sản phẩm sau thiếu kho hoặc insert detail lỗi, phần trừ kho trước đó rollback. Không gọi thanh toán/email chậm trong transaction đang giữ khóa.

## 7. Thứ tự đổi trạng thái

Khóa Order -> kiểm state transition -> cùng status thì trả idempotent -> nếu hủy/restore, khóa Product theo ID -> hoàn hoặc kiểm/trừ kho -> UPDATE status -> trả response.

Khóa Order tránh hoàn kho hai lần. Khóa Product bảo vệ các đơn cạnh tranh hàng. Restore phải kiểm lại đủ kho; không chỉ đổi chuỗi status.

## 8. Tiêu chí xong một module

Giải thích được query và property mapping. API đúng status/quyền/contract. Migration chạy từ DB rỗng và nâng cấp từ lịch sử hợp lệ. Test kiểm dữ liệu sau ghi, lỗi và rollback theo rủi ro.

Đọc diff, không commit target/node_modules/secret. Có hướng dẫn chạy và nói đúng phần đã triển khai. SourceTree quản lý Git tại gốc repository chung, không tạo repo lồng trong backend.

Đối chiếu thêm [build order nhánh JPA](../../01-springboot-jpa/documents/02_PROJECT_BUILD_ORDER.md): ở đây repository JPA được thay bởi mapper + XML, cascade/dirty checking được thay bằng SQL tường minh.

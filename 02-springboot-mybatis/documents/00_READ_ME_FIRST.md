# Bắt đầu học backend Java 17/MyBatis

Nhánh này hiện có backend bán hàng đầy đủ trong phạm vi học: Category, Product, Customer, Auth/User/Role/Permission, Order/Detail và Report. Không cần học xong toàn bộ nhánh JPA mới được bắt đầu.

**Mục tiêu đầu tiên:** tự tạo danh mục Books qua API, đọc lại dữ liệu và giải thích được những file tham gia. Chưa cần hiểu hết đăng nhập, đơn hàng hoặc test đồng thời.

Nếu chưa biết biến, method, `if`, vòng lặp và class, làm phần Java chương 3-5 của [sách nhập môn](../../01-springboot-jpa/documents/01_JAVA_SPRING_BEGINNER_BOOK.md) trước. Không chuyển toolchain sang Java 21 khi tra phần ngôn ngữ ở sách đó; nhánh này vẫn dùng JDK 17.

## Thứ tự tài liệu

| Số | File | Cách dùng |
|---|---|---|
| 01 | [Stack và công cụ](01_STACK_AND_TOOLS.md) | JDK/Spring, import STS, SourceTree, không Lombok/MapStruct |
| 02 | [Module đầu tiên](02_MYBATIS_FIRST_MODULE.md) | Theo một request Category từ JSON đến SQL |
| 03 | [Thứ tự xây project](03_PROJECT_BUILD_ORDER.md) | Yêu cầu, database, thứ tự code và mốc module |
| 04 | [Sách Java 17/MyBatis](04_JAVA17_MYBATIS_BACKEND_BOOK.md) | 24 chương từ cú pháp Java đến transaction/concurrency/debug |
| 05 | [Thực hành API và test](05_API_PRACTICE_AND_TESTING.md) | Chạy app, lấy token, script end-to-end, lỗi và test |

Đi theo một đường đọc mặc định:

1. File 01: biết từng công cụ làm gì và mở được project.
2. Sách 04, chương 1-5: hiểu thuật ngữ, một request, Java cơ bản và bảng dữ liệu.
3. File 05, mục 1 → 3 → 5: chạy test nhanh, bật app rồi tự gửi request Category. Chưa cần mục PostgreSQL test.
4. File 02: mở từng file Category và theo dữ liệu vừa gửi. Tra chương 6-8 của sách 04 khi gặp Spring/MyBatis.
5. Học các module tiếp theo theo bảng source bên dưới; dùng sách 04 để tra đúng chương liên quan.
6. Khi đã chạy và hiểu một module, dùng file 03 để tự xây lại. Script toàn luồng và test đồng thời làm sau khi hiểu Order.

Các số đầu tên file giúp tìm tài liệu; không có nghĩa phải đọc hết từng file rồi mới được chạy code.

## Thứ tự source

| Module | Cần hiểu được trước khi đi tiếp |
|---|---|
| Category | JSON → DTO → service → SQL → response; thêm/đọc/sửa/ẩn danh mục |
| Product | Mỗi sản phẩm thuộc danh mục nào; JOIN lấy tên danh mục; lọc và phân trang |
| Customer | Hồ sơ liên hệ khác tài khoản đăng nhập; /me suy hồ sơ từ token |
| Auth/Security | Ai đang gọi, có quyền gì và token được kiểm ra sao |
| Order | Một đơn nhiều mặt hàng; giá chốt; lỗi thì hoàn tác; hai request không bán vượt kho |
| Report | Đang đếm/tính tổng dữ liệu nào, theo mốc ngày nào |
| Tests | Mỗi test tạo tình huống gì, kiểm kết quả nào và vì sao kết quả chứng minh code đúng |

**Đọc luồng chạy:** controller → request → service → mapper/XML → response → test. **Tự xây module:** thiết kế bảng → model → mapper/XML → DTO → service → controller → test. Hai thứ tự phục vụ hai việc khác nhau nên không cần giống nhau.

## Quy ước comment

Source Java, test và cấu hình tự viết có comment tiếng Việt ở từng dòng có ý nghĩa. Comment giải thích field/param, cú pháp, vai trò trong luồng và lý do nghiệp vụ. Sách nối các dòng thành bức tranh chung và bài tập.

Ưu tiên hiểu dòng đó nhận gì, trả gì, đổi object hay đổi DB. Các giải thích cú pháp dùng chung nằm ở chương 3-4 của sách, không cần học thuộc câu comment.

Maven Wrapper là công cụ bên thứ ba được giữ nguyên. Migration V1 giữ lịch sử; sách giải thích từng cột, V2 mới có comment trực tiếp. Không sửa migration đã áp dụng chỉ để làm đẹp tài liệu.

## Source thực sự có gì?

- CRUD catalog/customer, hồ sơ của mình, search/filter/page metadata.
- Auth với BCrypt, JWT, hash refresh, rotation, expiration và role/active.
- Permission và kiểm ownership tại service.
- Đơn nhiều mặt hàng, giá/tên/địa chỉ snapshot, transaction, row lock, hủy/khôi phục.
- Báo cáo đơn đã DELIVERED theo ngày tạo UTC.
- Flyway V1-V2, Swagger, Docker, request ID, ProblemDetail, profile prod.
- 30 test H2 và thêm 13 lượt PostgreSQL khi bật profile; có ba test race.

Chưa có payment/refund/return/invoice, tax/discount, email/upload, refresh cookie, denylist JWT, rate limit và monitoring production đầy đủ. Đọc giới hạn ở README/sách trước khi mở rộng.

## Phương pháp tự học

Sau mỗi method, trả lời ai gọi, input từ đâu, có query/ghi gì, output/lỗi nào và DB đổi thế nào. Thử input thành công rồi chủ động thử lỗi. Viết một thay đổi nhỏ và test để tự chứng minh mình hiểu.

Có thể đối chiếu [nhánh JPA](../../01-springboot-jpa/documents/00_READ_ME_FIRST.md), nhưng JPA dirty checking/cascade/entity lifecycle không tự áp dụng cho MyBatis.

# Stack và công cụ

## Trước khi cài hoặc mở công cụ

| Thành phần | Việc nó làm |
|---|---|
| Java / JDK 17 | Ngôn ngữ / bộ công cụ biên dịch và chạy Java |
| Spring Boot | Dựng ứng dụng và cấu hình các thành phần Spring |
| MyBatis | Gọi SQL và chuyển kết quả SQL thành object Java |
| PostgreSQL | Tiến trình database lưu dữ liệu |
| Maven / Maven Wrapper | Build, tải thư viện và chạy test / script dùng Maven của project |
| STS (IDE) | Phần mềm để đọc, viết, chạy và debug code |
| Git / SourceTree | Hệ thống lưu lịch sử thay đổi / giao diện thao tác Git |
| Docker | Chạy PostgreSQL hoặc app trong môi trường container đã cấu hình |

IDE không thay thế JDK; SourceTree không thay thế kiến thức Git. Chỉ cần biết vai trò từng công cụ trước, học các tùy chọn còn lại khi có nhu cầu.

## 1. Java 17 khác Spring Boot

`java.version` trong `backend/pom.xml` là 17. Parent Spring Boot là 3.5.16. MyBatis starter là 3.0.5. Ba con số mô tả ba thành phần khác nhau, không có cấu hình mang tên "Spring 17" trong project này.

Java 17 được chọn theo thông tin bạn được chia sẻ. Boot và PostgreSQL được chọn để đối chiếu thuận tiện với project cũ; chưa có bằng chứng đây là đúng phiên bản công ty đó đang dùng.

## 2. Import bằng Spring Tool Suite

1. Mở STS. Chọn `File > Import > Maven > Existing Maven Projects` (tên menu có thể khác theo phiên bản).
2. Chọn thư mục `02-springboot-mybatis/backend/`, kiểm tra thấy `pom.xml`, import.
3. Kiểm tra project dùng JavaSE-17/JDK 17 trong Java Build Path và cấu hình chạy. Maven chạy từ terminal cũng phải dùng đúng JDK; xem `mvnw.cmd --version`.
4. Chạy Maven goal `clean verify` trước. Nếu lỗi, đọc dòng `Caused by`/test report thay vì sửa dependency tùy ý.
5. Bật PostgreSQL bằng Compose theo README, rồi chạy `MyBatisLearningApplication` như Java/Spring Boot application.
6. Đặt breakpoint tại `CategoryController.create()`, `CategoryService.create()` và xem `category.id` trước/sau lệnh `insert`.

Breakpoint là điểm IDE tạm dừng chương trình để xem biến. Muốn đi vào breakpoint của API ghi, cần gửi request có token admin theo [file thực hành, mục 5](05_API_PRACTICE_AND_TESTING.md); chỉ bấm Run sẽ không tự gọi create().

IDE chạy STS và project dùng JDK có thể có yêu cầu khác nhau. Nếu IDE cần JDK mới hơn để khởi động, vẫn cấu hình toolchain/runtime của project này là JDK 17; kiểm tra hướng dẫn của bản STS đang cài.

## 3. SourceTree và Git

SourceTree mở **thư mục gốc repository** chứa `.git/`, không tạo Git repository mới bên trong hai project.

| Từ Git | Cách hiểu để làm bài đầu |
|---|---|
| Repository / repo | Thư mục dự án được Git theo dõi lịch sử |
| Branch | Dòng phát triển riêng để làm một việc |
| Diff | Nội dung khác giữa các phiên bản/file |
| Stage | Chọn thay đổi sẽ đưa vào commit kế tiếp |
| Commit | Ghi một mốc thay đổi vào lịch sử Git local |
| Remote | Repository ở máy chủ khác, nếu đã cấu hình |
| Fetch / push | Lấy thông tin thay đổi từ remote / gửi commit local lên remote |
| Conflict | Hai thay đổi cần được người làm chọn và ghép kết quả đúng |

Quy trình luyện tập:

1. Xem branch và file thay đổi; phân biệt thay đổi mình đang làm với file build.
2. Tạo branch cho một việc nhỏ, ví dụ `practice/category-filter`.
3. Sửa code, chạy test, đọc diff rồi stage đúng file.
4. Commit với nội dung mô tả hành vi thay đổi.
5. Khi đã cấu hình remote, fetch để biết thay đổi mới và đồng bộ theo quy trình nhóm. Đọc diff trước khi giải conflict.

Lượt đầu tập trung status, diff, stage, commit và branch. Pull/merge/rebase/revert học tiếp khi luyện đồng bộ hoặc hoàn tác. Commit chưa tự đưa code lên remote; push mới gửi commit đi. Tránh reset/discard khi chưa hiểu thay đổi nào sẽ mất.

## 4. Không dùng Lombok và MapStruct

Đọc `Category`: field private, constructor không tham số, getter/setter đều hiện rõ. MyBatis dùng các property này để dựng object từ kết quả SQL. `CategoryRequest` dùng getter/setter để Jackson đọc JSON; `CategoryResponse` dùng constructor/getter để trả JSON.

`CategoryService(CategoryMapper categoryMapper)` là constructor injection viết tay. Vì bean chỉ có một constructor, Spring có thể tự dùng constructor đó.

`applyRequest()` chép các field được phép từ request vào model. `toResponse()` chọn field trả ra API. Hai method này làm công việc mapping object thường được MapStruct sinh hộ. `CategoryMapper` của MyBatis lại làm việc với SQL, không thay thế hai method trên.

Nguồn tra cứu: [MyBatis starter](https://mybatis.org/spring-boot-starter/mybatis-spring-boot-autoconfigure/), [Spring Tools](https://spring.io/tools), [Git documentation](https://git-scm.com/doc).

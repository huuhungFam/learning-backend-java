# Mốc sản phẩm và bằng chứng

Đây là các hợp đồng tăng dần, chưa có mốc nào được người học hoàn thành. Cổng trong catalog kiểm một cụm kiến thức; một mốc sản phẩm có thể kéo dài nhiều cụm/buổi. Chưa cần mọi thành phần của mốc cuối để chạy mốc đầu.

| Mốc | Kiến thức/bài liên quan | Phạm vi sản phẩm | Bằng chứng |
| --- | --- | --- | --- |
| A | S01–S03 | Java console, dữ liệu bộ nhớ, quy tắc trạng thái | Hàm/object đúng, bảng trường hợp, test nhỏ và biến thể sau nghỉ. |
| B | S04/S05 | Schema, SQL và JDBC | Constraint, JOIN/tổng hợp, commit/rollback trên DB lab riêng. |
| C | S06/S07 | REST + JPA/PostgreSQL + migration | Request/response đúng contract C, dữ liệu bền, rollback/fetch có quan sát. |
| D | S08–S10 | HTML/JS rồi Angular, form/list/detail | UI có loading/empty/error, proxy đúng, test HTTP client và một hành trình nối thật. |
| E | S11 | Session/login/logout/quyền tài nguyên | Hai user giả, các request auth/CSRF, test trực tiếp API và state sau logout. |
| F | S12-L01–L05 | Refactor, xung đột cập nhật, test hệ thống | Hai transaction theo lịch xác định, chỉ một thay đổi hợp lệ, dữ liệu/history đúng; status theo quyền đọc. |
| G | S13 | Build/CI/container/proxy/runbook/restore | Môi trường đã xác định, kiểm chạy lại và khôi phục; không chỉ screenshot. |
| H | S14/S15, cụm B riêng | MySQL, hiệu năng, Redis hoặc IAM theo từng lab | Mỗi cụm có dữ liệu giả, test success/failure, giới hạn và kết quả riêng. |

<a id="tich-hop"></a>
## Khi nào cần tự bổ sung API cho Tickets?

Mỗi hàng có thể chia thành nhiều buổi. Chỉ chuyển sang giao diện khi đã thử được request trực tiếp. Mẫu notes, WorkItem và ReadingEntry giúp học cơ chế, không cung cấp server Tickets.

| Khi học | Phần cần có | Thử trước khi đi tiếp |
| --- | --- | --- |
| [S07-L07](../walkthroughs/S07.md#tickets) | POST tạo, GET theo ID và lịch sử CREATED trong DB | Sau khi khởi động lại, đọc được phiếu đã tạo. Lỗi ghi lịch sử phải hủy cả lần tạo. |
| [S10-L03](../lessons/S10-L03.md) | GET danh sách phân trang, lọc theo phạm vi USER1 | So cùng URL qua API và qua proxy. Truy vấn không khớp trả danh sách rỗng. |
| [S10-L06](../lessons/S10-L06.md) | Nối form, list và detail. Lúc ôn thêm PATCH khi OPEN | Đổi title, bỏ qua description và kiểm mô tả cũ còn nguyên. |
| [S11-L05](../lessons/S11-L05.md) | Thay USER1 cố định bằng danh tính từ phiên. Thêm GET history và áp cùng quyền đọc cho list, detail, history | Tạo hai tài khoản USER. Thử phiếu của mình rồi phiếu người kia. So cả items và tổng số dòng. |
| [S11-L05 sau nghỉ](API_CONTRACT.md#auth) | Thêm AGENT, ADMIN, claim và resolve theo [quy tắc nghiệp vụ](SPEC.md) | AGENT nhận phiếu OPEN, hoàn tất phiếu đã nhận. Kiểm trạng thái, người nhận và từng dòng lịch sử. |
| [S12-L04/L05](API_CONTRACT.md#concurrency) | Thêm version vào DTO và expectedVersion vào ba thao tác sửa, nhận, hoàn tất. Cập nhật client và test cùng lúc. | Thử hai lần sửa từ cùng phiên bản. Khi hai AGENT tranh nhận, kiểm lại phạm vi đọc trước khi kết luận 404 hay 409. |

Sau một mốc, làm một yêu cầu thay đổi nhỏ và một biến thể sau nghỉ. Thay quy tắc có thể cần đổi schema/DTO/test; viết lý do thay đổi trước khi sửa. Bài làm gốc, snapshot contract và review giữ lại để biết code đang dựa vào quyết định nào.

Không coi fixture tác giả trong verification là mốc A–H của người học. Source thực hành tương lai dùng thư mục riêng được thống nhất; mốc này không tự cho phép sửa hai project tham chiếu, deploy hoặc commit/push.

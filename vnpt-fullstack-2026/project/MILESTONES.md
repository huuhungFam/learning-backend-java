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

Sau một mốc, làm một yêu cầu thay đổi nhỏ và một biến thể sau nghỉ. Thay quy tắc có thể cần đổi schema/DTO/test; viết lý do thay đổi trước khi sửa. Bài làm gốc, snapshot contract và review giữ lại để biết code đang dựa vào quyết định nào.

Không coi fixture tác giả trong verification là mốc A–H của người học. Source thực hành tương lai dùng thư mục riêng được thống nhất; mốc này không tự cho phép sửa hai project tham chiếu, deploy hoặc commit/push.

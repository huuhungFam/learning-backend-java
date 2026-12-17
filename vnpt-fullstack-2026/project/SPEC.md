# Contract nghiệp vụ — Support Desk học tập

Version `support-desk-1` · Course `vnpt-fullstack-2026-v1`.

Đây là dự án mô phỏng dùng dữ liệu giả. Không mô tả hệ thống nội bộ VNPT và chưa phải source đã được người học triển khai. Mỗi bài dùng mốc thích hợp, không phải xây mọi phần ngay từ đầu.

## Bản nền có gì?

| Thực thể | Field và quy tắc |
| --- | --- |
| Account | ID, email duy nhất, displayName, một role USER/AGENT/ADMIN; password hash khi đến S11. Seed tài khoản giả, không có màn quản trị tài khoản ban đầu. |
| Ticket | ID, code duy nhất do server cấp, title, description, status, createdBy, assignee có thể null, createdAt/updatedAt; version khi đến mốc F. |
| TicketHistory | ID, ticket, actor, event, thời điểm, trạng thái trước/sau. Server tạo; client không thêm/sửa lịch sử trực tiếp. |

Trạng thái: **OPEN → IN_PROGRESS → RESOLVED**. Nhận xử lý phải là OPEN, chưa có assignee; server gán AGENT hiện tại và chuyển IN_PROGRESS. Hoàn tất cần đúng AGENT được giao và đang IN_PROGRESS. Bản đầu không mở lại hoặc đổi người nhận.

USER tạo phiếu, xem/tìm phiếu của mình, sửa title/description khi còn OPEN. AGENT xem phiếu OPEN hoặc phiếu mình nhận, nhận và hoàn tất theo quy tắc. ADMIN xem toàn bộ/lịch sử; bản đầu không có quyền tùy ý đổi trạng thái/chủ sở hữu. Server xác định người tạo/actor/assignee từ danh tính đã xác thực, không tin field do client gán.

Danh sách, chi tiết và history áp cùng phạm vi đọc. Một USER đổi ID trong URL không được thấy phiếu khác. Người có quyền đọc nhưng không có quyền thực hiện thao tác nhận 403; ngoài phạm vi đọc trả 404 theo hợp đồng.

## Tính nhất quán

- Tạo phiếu và history CREATED cùng transaction; nhận/hoàn tất và history tương ứng cũng cùng transaction.
- PATCH đổi title/description thực sự tạo UPDATED history cùng transaction; no-op trả DTO hiện tại, không history/version/update timestamp mới. Quy tắc thiếu/null/rỗng và DTO ví dụ nằm trong API_CONTRACT.
- Không có trạng thái IN_PROGRESS mà không có assignee hoặc OPEN mà đã có người nhận theo quy tắc bản nền.
- Chuyển trạng thái sai không ghi history thành công. Bản ghi history phản ánh việc đã thực sự commit.
- Từ mốc F, PATCH, claim và resolve gửi expectedVersion; kiểm ý định client cùng cơ chế đồng thời DB. Hai AGENT tranh một phiếu chỉ một người nhận thành công, bên còn lại nhận xung đột nếu vẫn có quyền đọc ở thời điểm lỗi theo contract.

## Ranh giới của mốc

Mốc A–D chưa có auth thật: dùng danh tính mẫu cố định phía server và ghi rõ. Đừng cho client tự đặt owner rồi quên thay khi vào S11. Mốc E áp AuthN/AuthZ thật trên môi trường lab riêng.

Mốc C cho create/edit mặc định actor USER1; lab claim/resolve dùng actor AGENT riêng được cấu hình phía server và ghi rõ trước chạy, không mở API chọn role. Những bài notes/booking/reading_entries là lab độc lập có contract ngay trong đề; không cần đọc toàn SPEC Tickets để làm các bài đó. S07-L06 preview version trong work item riêng, không đưa version vào API Tickets trước F.

Ngoài bản đầu: đăng ký công khai, reset mật khẩu/MFA, bình luận/chat, upload, SLA, email/SMS thật, thanh toán, đa tenant, Elasticsearch, dashboard phức tạp, xóa phiếu và tích hợp ngoài. Thao tác DELETE được học ở ví dụ SQL/API nhỏ khác; không buộc xóa history nghiệp vụ.

Đổi phạm vi bằng mốc/phiên bản rõ và tiêu chí mới, không thay yêu cầu hồi tố. Dữ liệu bài làm gốc giữ lại; sửa thiết kế của người học cần ghi variant cùng lý do trước khi bài sau dựa vào nó.

Xem [API](API_CONTRACT.md), [mốc](MILESTONES.md), [quyết định](DECISIONS.md).

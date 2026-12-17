# Review theo bằng chứng, không chấm theo cảm giác

Course `vnpt-fullstack-2026-v1`. Đọc đúng bài, TXT, prerequisite cần thiết và contract tương ứng. Đích G/H/T là yêu cầu đã công bố, không phải mức tự gán sau khi thấy file tồn tại.

## Cho từng ID đã nộp

Ghi một trạng thái: **đúng**, **đúng một phần**, **cần sửa**, **chưa nộp**, **chưa đủ bằng chứng**. Nêu yêu cầu liên quan, bằng chứng cụ thể, tác động nếu sai và một việc sửa nhỏ. Không tự tạo điểm số hoặc lấy độ dài trả lời/grammar làm thước đo kỹ thuật.

Không sửa đáp án/source trong lúc chấm. Review ở `reviews/SNN-LNN.md`, nối các vòng theo ngày và giữ nhận xét trước. Lời giải người học xin xem được ghi là trợ giúp, không biến thành tự làm.

## Mức trợ giúp

| Dấu vết | Cách diễn giải |
| --- | --- |
| Tra API/cú pháp/ghi chú | Hợp lệ cho bài tự làm nếu người học tự chọn logic. |
| Gợi ý khái niệm | Ghi phần được nhắc; kiểm lập luận và biến thể sau nghỉ. |
| Chỉ vị trí lỗi/cách sửa | Phần đó là luyện có hỗ trợ; cần biến thể mới cho đích T. |
| Cung cấp code/logic lời giải | Không chứng minh độc lập; vẫn review tính hiểu và luyện tập. |

## Bằng chứng runtime

Nêu ai chạy, lệnh ở thư mục nào, phiên bản/DBMS, input và actual result. Output do người học đưa có thể được review như bằng chứng được cung cấp; không nói AI đã chạy nếu chưa chạy. Review tĩnh không xác nhận rollback/concurrency/browser cookie đã hoạt động.

Test giả lập HTTP client không chứng minh backend; mock repository không chứng minh SQL; H2 không chứng minh PostgreSQL locking. Kiểm DB ngoài transaction test khi cần xem commit/rollback thật. Test skipped, môi trường thiếu hoặc fixture tác giả thành công không được dùng xác nhận bài học của người học.

## Chuyển cụm/chặng

Các mục T cần người học tự làm và kiểm chứng, kèm biến thể RECALL ở một lượt sau, không ngay sau khi nhìn lời giải. G/H đánh giá theo mức của nó, không đòi T cho mọi API ít dùng. Không có thời hạn chờ cứng hoặc bài thi tốc độ.

Walkthrough/ví dụ runnable là phần có hỗ trợ. Không dùng nguyên input/logic mẫu làm bằng chứng độc lập. RECALL phải đổi một yêu cầu, dữ liệu biên hoặc tình huống lỗi có ý nghĩa; chỉ chạy lại cùng test là evidence ổn định, chưa đủ evidence chuyển giao. Đề đã công bố fixture/expected trong bài; nếu phát hiện thiếu quy tắc, hỏi/làm rõ trước khi chấm, không tự đặt tiêu chí mới rồi trừ kết quả.

G/H: G là phần giải thích cần có, H là lab đọc/làm có hướng dẫn khi đã chọn; không âm thầm nâng thành T. H/T của S14/S15: tách kết quả tích hợp theo mẫu với kết quả biến thể tự làm từng cụm. Lab scope cố định và Tickets scope theo role có thể khác404/409, phải đọc đúng contract của đề.

Nếu thiếu một tiên quyết chặn bài sau, ôn đúng phần và thử biến thể mới. Không lấy UI đẹp bù lỗi quyền/dữ liệu, không bắt lặp lại toàn bộ chặng. Tầng B/C/D chưa học không chặn mốc A. S12-L06/L07 và S13-L08 là B. S16-L05 là C tự chọn.

Ở S17–S19 chỉ chấm phần đã chọn theo đích G hoặc H. Tách số đo thật khỏi giả định. Mô hình phiên, độ trễ bản sao và thiết kế trên giấy không chứng minh đã chạy cụm. S19-L07 cần L04 và L05, không cần L06.

Chấm không tự cập nhật STATE/log. Chỉ khi yêu cầu lưu mới nối kết quả và giữ điểm dở dang. Không kết luận trình độ nghề nghiệp hoặc hứa tuyển dụng từ một cổng.

Mẫu nhận xét: [REVIEW_TEMPLATE](REVIEW_TEMPLATE.md). Quy ước điều hướng và bàn giao: [PROMPT](../PROMPT.md).

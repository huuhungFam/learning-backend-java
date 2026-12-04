# Trạng thái học hiện tại của bộ 30 ngày

## Đã thống nhất

- Thời lượng: 30 ngày, 5–7 giờ/ngày; ngày thi cuối sáu giờ.

- Mục tiêu: đủ bằng chứng để thử ứng tuyển fresher Java phù hợp.

- Tuyến: MyBatis Java 17 trước, JPA Java 21 sau; DB và mạng là phần lõi.

- Tự báo nền: đã học nhưng còn cần nhìn ví dụ để làm.

- Trạng thái: đã chuẩn bị bộ học qua file; đã hỏi một câu chẩn đoán Java trong chat, chưa có câu trả lời.

- Ngày hiện tại: 01; chưa gắn ngày lịch vì chưa vào buổi đầu.

## Kỹ năng

| ID | Mức | Bằng chứng | Lượt kiểm dự kiến |
| --- | --- | --- | --- |
| JAVA | Chưa đánh giá | Tự báo không thay kiểm tra | 1–3, 7 |
| DSA | Chưa đánh giá | Chưa có | 3, 7 và bài hàng ngày |
| SQL | Chưa đánh giá | Chưa có | 4, 7 |
| DB | Chưa đánh giá | Chưa có | 5, 12, 18, 24 |
| NET | Chưa đánh giá | Chưa có | 6, 16, 23 |
| SPRING | Chưa đánh giá | Chưa có | 8–10 |
| MYBATIS | Chưa đánh giá | Chưa có | 9–14 |
| AUTH | Chưa đánh giá | Chưa có | 15–16 |
| TX | Chưa đánh giá | Chưa có | 17–19 |
| JPA | Chưa đánh giá | Chưa có | 20–22 |
| TEST | Chưa đánh giá | Chưa có | Trong các bài thực hành |
| DELIVERY | Chưa đánh giá | Chưa có | 25–28 |

## Điểm tiếp tục

- Kỹ năng/phạm vi: ngày 01, chẩn đoán Java chưa trả lời; chưa đánh giá kiến thức.

- Chẩn đoán: 0 câu đã trả lời.

- Câu hỏi đang chờ: D01-Q01 về names/other cùng tham chiếu một List; chưa có câu trả lời.

- Lượt thử/gợi ý: chưa có.

- Bài/file đang dở: chưa có.

- Câu nhớ tự diễn đạt/cặp còn nhầm: chưa ghi nhận.

- PostgreSQL lab đã xác minh: chưa có bằng chứng của người học.

- Bài thi cuối: chưa mở; chưa có điểm hoặc kết luận sẵn sàng.

Bước tiếp: mở [ngày 1](../days/day-01.md) và [TXT ngày 01](../answers/day-01.txt), làm chẩn đoán Q01–Q03 trước xem ví dụ. Khi dạy tương tác hỏi từng câu; khi chấm file chỉ chấm phần đã nộp.

## Khi lưu

Ghi ngày/buổi, phạm vi kỹ năng, bằng chứng, hỗ trợ, câu đang chờ, hiểu lầm và bước tiếp. Phân biệt AI trực tiếp chạy với output người học cung cấp. Kết quả kiểm tra kỹ thuật khi tạo tài liệu không phải điểm của người học.

## Ngữ cảnh để đổi AI

- Chế độ mặc định đã chọn: tự học/làm đề có sẵn và điền TXT; yêu cầu AI chấm khi cần. Có thể nộp từng phần. Gốc bộ học có PROMPT.md; đây là quy ước chung cho mọi AI.
- Câu D01-Q01 đã hỏi trong chat trước: tạo List names, thêm An, gán other=names, thêm Bình qua other, hỏi names.size() và lý do. Chưa có đáp án của người học; giữ đúng câu này, không coi đã làm chẩn đoán xong.
- Bằng chứng môi trường do người học cung cấp ngày 2026-11-28: Maven dùng Java 17.0.12; log MyBatis chạy 30 test, Failures: 0 / Errors: 0 / Skipped: 0 và BUILD SUCCESS trên H2. Đây là log người học gửi, không phải agent mới trực tiếp chạy hoặc bằng chứng người học tự viết 30 test.
- Cũng trong log ngày 2026-11-28: docker compose không kết nối dockerDesktopLinuxEngine; sau đó spring-boot:run lỗi PostgreSQL localhost:5433 refused. Chưa có xác nhận xử lý xong. Không suy ra Docker hiện tại vẫn lỗi; hỏi/đọc output mới khi tiếp tục phần app.
- Chưa có dữ liệu chẩn đoán Java/SQL/HTTP, bài tự viết, điểm thi hoặc kết luận sẵn sàng. Các TXT tạo trong đợt setup đều trống.
- Khi STATE cũ hơn TXT/review mới, đối chiếu bằng chứng và đề nghị cập nhật theo yêu cầu lưu, không bắt đầu lại mọi câu.

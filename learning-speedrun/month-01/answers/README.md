# Nơi điền đáp án

Đã có sẵn `day-01.txt` đến `day-30.txt`, mã câu khớp đề trong [days](../days/README.md), phiên bản workbook-1. Mỗi file chứa câu hỏi/yêu cầu và các ô trống. Bạn chỉ điền câu trả lời, giữ mã câu/phiên bản. Không cần sao chép lại cả cuộc chat.

Nộp một phần cũng được. Ô trống chưa phải câu sai. Nếu sửa sau review, thêm “LẦN SỬA” ở dưới cùng mã, giữ câu trả lời cũ. Khai báo tài liệu/gợi ý/lời giải đã dùng, Expected trước chạy và Actual sau chạy. Không lưu token/password.

Code Java/SQL độc lập có thể đặt trong thư mục cùng ngày như `answers/day-02/PracticeMain.java`; xem [cách biên dịch và nộp bằng chứng](../_support/PRACTICE_FILES.md). Bài backend sửa source thật chỉ sau khi chốt phạm vi; TXT ghi đường dẫn/diff và output ngắn, không thay source. Output class/log đã được bỏ qua bằng [.gitignore](.gitignore).

Khi muốn AI chấm, gửi [PROMPT](../PROMPT.md), đề/TXT cùng ngày và source/output cần thiết. Agent có repo tự mở được các file đó. AI chỉ tạo `day-NN-review.md` sau bài nộp thật; review lại thì ghi thêm lượt, không sửa TXT của bạn. Chỉ cập nhật STATE/SESSION_LOG khi yêu cầu lưu; commit/push là phạm vi riêng.

Gói `day-NN-handoff.txt` do công cụ xuất tạo để gửi AI ngoài repo. Nó là ảnh chụp, không phải nơi điền đáp án; sửa bài trong `day-NN.txt`, sau đó xuất lại. Chỉ có gói ngày 01 ban đầu; các ngày khác tạo khi cần. Gói không tự chứng minh bài đã làm hoặc được chấm.

## Đường dẫn code và tài liệu bổ sung

Trong TXT dùng `answers/day-NN/TenFile.java` tính từ gốc bộ học, hoặc `02-springboot-mybatis/...` / `01-springboot-jpa/...` tính từ gốc repo. Ghi đúng đường dẫn file đã có, không chỉ tên class. Đường dẫn tới file thực hành chưa tạo sẽ được báo thiếu, không tính là bài đã nộp.

Gói xuất tự lấy các file mà đề dẫn tới, các đường dẫn source ghi trong bài nộp và review liên quan. Source khác cần để kiểm có thể thêm bằng `--include`, lặp tùy số file. Ví dụ sau khi đã tự làm Product và cần gửi thêm service/test, từ gốc repo:

```powershell
python 'learning-speedrun/month-01/_support/tools/export_handoff.py' --day 11 --include '02-springboot-mybatis/backend/src/main/java/com/learning/mybatis/product/ProductService.java' --include '02-springboot-mybatis/backend/src/test/java/com/learning/mybatis/OrderIntegrationTest.java'
```

Các file được đóng gói không tự chứng minh code đã chạy. AI đọc gói vẫn phải nêu phần chỉ review tĩnh và output nào do người học cung cấp. Nếu chỉ mở PROMPT mà không gửi đề/TXT/source cho AI ngoài repo, AI phải yêu cầu đúng phần thiếu.

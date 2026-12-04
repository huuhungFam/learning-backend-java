# Bộ học backend Java 30 ngày

Lộ trình 5–7 giờ/ngày, MyBatis Java 17 trước rồi JPA Java 21; database, mạng, test và project tự làm là phần lõi. Ngày 30 có bài thi sáu giờ. Mục tiêu là đủ bằng chứng để thử ứng tuyển fresher phù hợp, không tự đạt theo lịch.

## Bắt đầu và học mỗi ngày

1. Chuẩn bị môi trường theo [00_SETUP](00_SETUP.md), dùng một lần rồi tra lại khi cần.
2. Mở [đề ngày 01](days/day-01.md) và [TXT ngày 01](answers/day-01.txt). Ngày đầu làm câu chẩn đoán trước khi đọc ví dụ/source; chưa biết thì ghi chưa biết.
3. Các buổi sau mở đúng ngày ở [danh sách 30 ngày](days/README.md) và TXT cùng số. Mỗi bài có chuẩn bị, câu hỏi mã cố định, bài thực hành và bằng chứng cần nộp.
4. Điền đáp án vào TXT; code/SQL/test đặt ở file thật trong phạm vi đã chốt. Có thể nộp từng phần hoặc cả ngày, không cần đợi AI hỏi từng câu mới được làm tiếp.
5. Khi cần chấm, nói “Đọc PROMPT.md và chấm ngày NN, chỉ phần tôi đã điền”. Review nằm cạnh TXT sau lần chấm thật; AI giữ nguyên bài của bạn. Nói thêm “lưu tiến độ” nếu muốn cập nhật trạng thái để đổi AI.

Hằng ngày chủ yếu mở `days/day-NN.md` và `answers/day-NN.txt`. `_support/` là tài liệu hỗ trợ, không phải một lộ trình khác hoặc các chương phải đọc hết trước.

## Cho AI bất kỳ tiếp nhận

Agent có repo: yêu cầu đọc [PROMPT.md](PROMPT.md), rồi nó đọc trạng thái/đề/bài nộp đúng ngày. Prompt chứa vai trò, quy trình học/chấm, cách lưu và giới hạn quyền; không cần lịch sử chat này.

AI ngoài repo: gửi gói bàn giao một file, không chỉ gửi đường dẫn trên máy. Đã có [gói ngày 01](answers/day-01-handoff.txt) được xuất từ file hiện tại. Sau khi sửa bài hoặc đổi ngày, tạo lại để không dùng dữ liệu cũ. Dùng Python 3.9 trở lên. Từ gốc repo:

```powershell
python 'learning-speedrun/month-01/_support/tools/export_handoff.py' --day 1
```

Đổi `1` thành ngày cần gửi. Script chỉ đọc các file liên quan và tạo `answers/day-NN-handoff.txt`; không chấm, không điền đáp án, không chạy code/DB. Gói có đề, TXT, prompt, trạng thái, tiêu chí kỹ năng, review của ngày đó/ngày trước gần nhất và tài liệu/source liên quan trong giới hạn ghi rõ. Ngày 26–27 còn kèm bài nộp ngày 25 để giữ đúng contract Supplier đã chốt. File thiếu/quá lớn được liệt kê để gửi bổ sung. Bản TXT chưa điền vẫn được kèm như một sườn trống, không được tính là contract hay kết quả học đã có. Trước khi gửi ra ngoài, đọc danh sách nội dung và kiểm đã bỏ token/password/dữ liệu riêng tư.

Không có Python: gửi PROMPT, đề ngày, TXT, trạng thái và review gần nhất, cùng source/output cần kiểm; hoặc nhờ agent có repo tạo gói bằng cách đọc chính các file này. AI phải nói thiếu tài liệu nào thay vì giả vờ đọc được.

## Cấu trúc dễ dùng

```text
month-01/
  README.md       # Bắt đầu ở đây
  PROMPT.md       # Hướng dẫn nhận vai trò cho AI
  00_SETUP.md     # Chuẩn bị môi trường
  days/          # 30 đề ngày 01–30
  answers/       # 30 TXT để điền; review/gói bàn giao nằm cạnh khi có
  _support/      # Trạng thái, kế hoạch, tiêu chí, ví dụ, SQL và công cụ xuất
```

Tra [kế hoạch](_support/01_PLAN_30_DAYS.md), [trạng thái](_support/STATE.md), [nhật ký](_support/SESSION_LOG.md) hoặc [danh mục hỗ trợ](_support/README.md) khi cần. Học được bao nhiêu phải dựa bài làm thật; sườn TXT trống không phải bài đã hoàn thành. Đáp án nộp có hỗ trợ phải được ghi đúng nguồn.

Đợt tổ chức tài liệu giữ nguyên source và giáo trình hai backend gốc. Sửa source/ghi DB, commit/push trong buổi học cần phạm vi được đồng ý; việc đọc đề không tự cấp quyền thực thi.

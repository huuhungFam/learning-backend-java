# Ngày 21 Kiểm mốc auth DB mạng và JPA

Phiên bản đề: workbook-1. Mã câu giữ nguyên khi chuyển AI. Bạn có thể làm từng phần rồi nộp chấm; phần trống chưa phải câu sai.

Điền [file trả lời ngày 21](../answers/day-21.txt). Khi cần AI, dùng [PROMPT](../PROMPT.md); khi cần giảng trực tiếp, yêu cầu hỏi một câu mỗi lượt.

## Mục tiêu

Kiểm tra độc lập những phần đã học và chốt điểm yếu trước project tự làm.

## Chuẩn bị để hiểu bài

Mốc này kiểm nối các phần auth, transaction, SQL, mạng và một CRUD JPA đã học. Dùng câu hỏi mới để phân biệt nhớ ví dụ với hiểu điều kiện. Có thể tra cú pháp nhưng ghi rõ hỗ trợ. Phần PostgreSQL chưa chạy vẫn là chưa kiểm; một tổng điểm hoặc test xanh không che phần nền còn yếu.

Tên kỹ thuật chưa rõ có thể tra [từ và ví dụ](../_support/08_MEMORY_AND_REVIEW.md). Ví dụ mở để học khác phần tự nhớ/kiểm độc lập; ghi hỗ trợ đã dùng.

## Tài liệu và source cần mở

- [02_SKILL_MAP_AND_GATES.md](../_support/02_SKILL_MAP_AND_GATES.md)

- [03_DATABASE_LABS.md](../_support/03_DATABASE_LABS.md)

- [04_NETWORK_LABS.md](../_support/04_NETWORK_LABS.md)

## Câu hỏi tự trả lời

### D21-Q01

User hợp lệ biết ID đơn khác chủ: mô tả cách backend quyết định cho xem hay từ chối.

### D21-Q02

Update kho đã chạy rồi insert detail ném runtime trong cùng transaction phù hợp: cần kiểm dữ liệu nào sau request lỗi?

### D21-Q03

Tình huống giả định: Test-NetConnection thành công, GET API trả 401. Chọn một bước debug phù hợp và lý do.

### D21-Q04

Giải thích CRUD Category JPA mà không nhìn sơ đồ, nêu một điểm khác MyBatis có thể khiến test sai.

### D21-Q05

Test H2 đã xanh nhưng PostgreSQL IT chưa chạy; em sẽ ghi phần kiểm chứng lock trong báo cáo thế nào?

## D21-LAB01 — Thực hành

SQL mới trên fixture: giữ mọi Customer, trả tổng số đơn và ngày tạo đơn gần nhất ở mọi trạng thái; không JOIN item làm tăng số đơn. Ghi Expected/Actual. Kèm giải thích một case auth Q01, rollback Q02 và sơ đồ CRUD JPA tự vẽ. Nếu đã được hướng dẫn đúng query này, ghi biến thể trước kiểm độc lập. Không tự đánh dấu đã đo PostgreSQL lock.

## Bằng chứng cần nộp

Bằng chứng mốc 21, không gộp điểm để che SQL/Java yếu.

Nộp code/query ở file thật, lệnh và thư mục chạy, Expected viết trước, Actual sau khi chạy. Trong file TXT ghi đường dẫn tương đối và đoạn output ngắn đã bỏ secret; chưa chạy thì ghi rõ. Chỉ sửa source/ghi DB sau khi phạm vi được đồng ý. [Nơi đặt file code và cách chạy](../_support/PRACTICE_FILES.md).

## Cách dùng thời gian và ôn lại

Dùng 5–7 giờ theo [setup](../00_SETUP.md), gồm đọc/giải thích, tự làm, test/debug và nghỉ. Ngày kiểm mốc dùng phần thực hành cho bài kiểm, không cộng thêm một buổi. Q05 dùng ở cuối buổi hoặc lượt ôn; đóng ví dụ trước khi trả lời. Sau khi đọc phản hồi, tự sửa và ghi lần sửa ở đúng mã câu, giữ lại lần trả lời trước.

AI chấm theo [hướng dẫn chung](../_support/GRADING_GUIDE.md) và [tiêu chí theo mã câu](../_support/QUESTION_CRITERIA.md). Câu tương tác bổ sung chỉ hỏi khi cần kiểm chỗ còn mơ hồ; không thay đề chính giữa lần chấm. Ghi mốc học khi bạn yêu cầu lưu; không tự đánh dấu qua ngày vì đã mở file.

[Danh sách ngày](README.md) · [Kế hoạch](../_support/01_PLAN_30_DAYS.md) · [Hướng dẫn sử dụng](../README.md)

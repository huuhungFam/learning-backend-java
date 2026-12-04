# Ngày 04 SQL JOIN NULL và tổng hợp

Phiên bản đề: workbook-1. Mã câu giữ nguyên khi chuyển AI. Bạn có thể làm từng phần rồi nộp chấm; phần trống chưa phải câu sai.

Điền [file trả lời ngày 04](../answers/day-04.txt). Khi cần AI, dùng [PROMPT](../PROMPT.md); khi cần giảng trực tiếp, yêu cầu hỏi một câu mỗi lượt.

## Mục tiêu

Tự viết query và tính trước kết quả thay vì học thuộc câu SELECT.

## Chuẩn bị để hiểu bài

JOIN nối các dòng theo điều kiện, không đảm bảo mỗi khách hoặc đơn chỉ xuất hiện một lần. LEFT JOIN giữ dòng phía trái nhưng điều kiện WHERE phía phải có thể loại dòng có NULL. COUNT(*) đếm dòng; COUNT(cột) bỏ giá trị NULL. GROUP BY tạo nhóm để tính tổng hợp. Trước query, tính tay tập nhỏ để biết đang đếm khách, đơn hay item.

Tên kỹ thuật chưa rõ có thể tra [từ và ví dụ](../_support/08_MEMORY_AND_REVIEW.md). Ví dụ mở để học khác phần tự nhớ/kiểm độc lập; ghi hỗ trợ đã dùng.

## Tài liệu và source cần mở

- [03_DATABASE_LABS.md](../_support/03_DATABASE_LABS.md)

- [sql-lab-fixture.sql](../_support/assets/sql-lab-fixture.sql)

## Câu hỏi tự trả lời

### D04-Q01

Từ fixture lab, dự đoán các Product còn được giữ khi yêu cầu cả Product và Category active; giải thích từng bản ghi bị loại.

### D04-Q02

Một Category không có Product sau LEFT JOIN: COUNT(*) và COUNT(product.id) đang đếm điều gì?

### D04-Q03

Muốn giữ khách chưa có đơn nhưng chỉ đếm đơn DELIVERED: vì sao đặt điều kiện trạng thái ở WHERE có thể sai mục tiêu?

### D04-Q04

Một đơn có hai item và một đơn có một item: JOIN tạo bao nhiêu dòng? Làm sao kiểm số đơn không bị đếm theo số item?

### D04-Q05

An chưa có đơn; hãy giải thích vì sao lọc DELIVERED ở WHERE sau LEFT JOIN có thể làm An biến mất khỏi kết quả.

## D04-LAB01 — Thực hành

Đọc _support/03_DATABASE_LABS.md, nạp _support/assets/sql-lab-fixture.sql vào một phiên H2 riêng hoặc PostgreSQL đã chốt. Tự viết ba query: (1) Product/Category cùng active; (2) mọi Category với số Product kể cả 0; (3) mọi Customer với số đơn DELIVERED kể cả 0. Ghi Expected trước chạy, SQL và Actual cùng DB/phiên đã dùng. Không nạp bảng tạm ở một phiên rồi query ở phiên khác.

## Bằng chứng cần nộp

Query và output có xử lý dòng 0 kết quả/NULL, ghi DB thực sự đã dùng.

Nộp code/query ở file thật, lệnh và thư mục chạy, Expected viết trước, Actual sau khi chạy. Trong file TXT ghi đường dẫn tương đối và đoạn output ngắn đã bỏ secret; chưa chạy thì ghi rõ. Chỉ sửa source/ghi DB sau khi phạm vi được đồng ý. [Nơi đặt file code và cách chạy](../_support/PRACTICE_FILES.md).

## Cách dùng thời gian và ôn lại

Dùng 5–7 giờ theo [setup](../00_SETUP.md), gồm đọc/giải thích, tự làm, test/debug và nghỉ. Ngày kiểm mốc dùng phần thực hành cho bài kiểm, không cộng thêm một buổi. Q05 dùng ở cuối buổi hoặc lượt ôn; đóng ví dụ trước khi trả lời. Sau khi đọc phản hồi, tự sửa và ghi lần sửa ở đúng mã câu, giữ lại lần trả lời trước.

AI chấm theo [hướng dẫn chung](../_support/GRADING_GUIDE.md) và [tiêu chí theo mã câu](../_support/QUESTION_CRITERIA.md). Câu tương tác bổ sung chỉ hỏi khi cần kiểm chỗ còn mơ hồ; không thay đề chính giữa lần chấm. Ghi mốc học khi bạn yêu cầu lưu; không tự đánh dấu qua ngày vì đã mở file.

[Danh sách ngày](README.md) · [Kế hoạch](../_support/01_PLAN_30_DAYS.md) · [Hướng dẫn sử dụng](../README.md)

# Ngày 12 Index và đọc EXPLAIN

Phiên bản đề: workbook-1. Mã câu giữ nguyên khi chuyển AI. Bạn có thể làm từng phần rồi nộp chấm; phần trống chưa phải câu sai.

Điền [file trả lời ngày 12](../answers/day-12.txt). Khi cần AI, dùng [PROMPT](../PROMPT.md); khi cần giảng trực tiếp, yêu cầu hỏi một câu mỗi lượt.

## Mục tiêu

Biết chọn index từ query và đo thay vì kết luận theo cảm giác.

## Chuẩn bị để hiểu bài

Index giống mục lục nhưng DB còn cân nhắc chi phí để chọn đường đọc. Bảng nhỏ có thể được quét tuần tự dù có index. EXPLAIN trình bày kế hoạch; EXPLAIN ANALYZE thực sự chạy query và cho thêm số đo. Cost là ước lượng của planner, không phải số mili giây. Kết quả trên H2 không xác nhận planner PostgreSQL.

Tên kỹ thuật chưa rõ có thể tra [từ và ví dụ](../_support/08_MEMORY_AND_REVIEW.md). Ví dụ mở để học khác phần tự nhớ/kiểm độc lập; ghi hỗ trợ đã dùng.

## Tài liệu và source cần mở

- [V2__add_sales_schema.sql](../../../02-springboot-mybatis/backend/src/main/resources/db/migration/V2__add_sales_schema.sql)

- [OrderMapper.xml](../../../02-springboot-mybatis/backend/src/main/resources/mapper/OrderMapper.xml)

- [03_DATABASE_LABS.md](../_support/03_DATABASE_LABS.md)

## Câu hỏi tự trả lời

### D12-Q01

Từ một query lọc customer_id và khoảng created_at, đề xuất index rồi giải thích thứ tự cột theo giả thuyết truy cập.

### D12-Q02

EXPLAIN khác EXPLAIN ANALYZE ở việc có chạy query và số liệu được cung cấp thế nào?

### D12-Q03

Thêm index có chi phí nào khi INSERT/UPDATE và lưu trữ?

### D12-Q04

Tại sao index B-tree thông thường không được coi là bảo đảm tăng tốc LIKE %keyword%?

### D12-Q05

Bảng tám dòng đã có index nhưng plan dùng Seq Scan; em cần thêm bằng chứng gì trước khi đề nghị bỏ index?

## D12-LAB01 — Thực hành

Chọn SELECT trong OrderMapper.xml, liệt kê index V2 đã có rồi ghi giả thuyết. Nếu PostgreSQL lab sẵn sàng và đã chốt, chạy EXPLAIN và EXPLAIN ANALYZE SELECT với tham số cụ thể, đọc scan/rows/time. Nếu chỉ có H2, chạy phần query logic và ghi plan PostgreSQL chưa kiểm; không tự tạo/xóa index hoặc ép planner. Nộp query, môi trường, plan nếu có và kết luận có giới hạn.

## Bằng chứng cần nộp

Query, giả thuyết index và plan/bằng chứng hoặc phần chưa xác minh.

Nộp code/query ở file thật, lệnh và thư mục chạy, Expected viết trước, Actual sau khi chạy. Trong file TXT ghi đường dẫn tương đối và đoạn output ngắn đã bỏ secret; chưa chạy thì ghi rõ. Chỉ sửa source/ghi DB sau khi phạm vi được đồng ý. [Nơi đặt file code và cách chạy](../_support/PRACTICE_FILES.md).

## Cách dùng thời gian và ôn lại

Dùng 5–7 giờ theo [setup](../00_SETUP.md), gồm đọc/giải thích, tự làm, test/debug và nghỉ. Ngày kiểm mốc dùng phần thực hành cho bài kiểm, không cộng thêm một buổi. Q05 dùng ở cuối buổi hoặc lượt ôn; đóng ví dụ trước khi trả lời. Sau khi đọc phản hồi, tự sửa và ghi lần sửa ở đúng mã câu, giữ lại lần trả lời trước.

AI chấm theo [hướng dẫn chung](../_support/GRADING_GUIDE.md) và [tiêu chí theo mã câu](../_support/QUESTION_CRITERIA.md). Câu tương tác bổ sung chỉ hỏi khi cần kiểm chỗ còn mơ hồ; không thay đề chính giữa lần chấm. Ghi mốc học khi bạn yêu cầu lưu; không tự đánh dấu qua ngày vì đã mở file.

[Danh sách ngày](README.md) · [Kế hoạch](../_support/01_PLAN_30_DAYS.md) · [Hướng dẫn sử dụng](../README.md)

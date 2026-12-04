# Ngày 24 Migration và kiểm database thật

Phiên bản đề: workbook-1. Mã câu giữ nguyên khi chuyển AI. Bạn có thể làm từng phần rồi nộp chấm; phần trống chưa phải câu sai.

Điền [file trả lời ngày 24](../answers/day-24.txt). Khi cần AI, dùng [PROMPT](../PROMPT.md); khi cần giảng trực tiếp, yêu cầu hỏi một câu mỗi lượt.

## Mục tiêu

Biết nâng schema có lịch sử, tái hiện từ DB mới và ghi rõ phần PostgreSQL đã kiểm.

## Chuẩn bị để hiểu bài

Migration là thay đổi DB có phiên bản để những môi trường khác tái hiện được cùng schema. Migration đã áp dụng tạo lịch sử/checksum, nên thay đổi tiếp theo cần một bước mới. Chạy trên H2 chỉ kiểm được phần tương thích ở đó. Phải chốt DB và cách giữ dữ liệu trước khi thực nghiệm nâng schema.

Tên kỹ thuật chưa rõ có thể tra [từ và ví dụ](../_support/08_MEMORY_AND_REVIEW.md). Ví dụ mở để học khác phần tự nhớ/kiểm độc lập; ghi hỗ trợ đã dùng.

## Tài liệu và source cần mở

- [V1__create_categories.sql](../../../02-springboot-mybatis/backend/src/main/resources/db/migration/V1__create_categories.sql)

- [V2__add_sales_schema.sql](../../../02-springboot-mybatis/backend/src/main/resources/db/migration/V2__add_sales_schema.sql)

- [PostgresSalesIT.java](../../../02-springboot-mybatis/backend/src/test/java/com/learning/mybatis/PostgresSalesIT.java)

- [03_DATABASE_LABS.md](../_support/03_DATABASE_LABS.md)

## Câu hỏi tự trả lời

### D24-Q01

V1/V2 đã áp dụng ở nhiều máy: thêm một field nghiệp vụ thì nên thiết kế bước thay đổi nào?

### D24-Q02

Thêm cột NOT NULL vào bảng đã có dữ liệu cần giải quyết giá trị cũ thế nào?

### D24-Q03

Nếu DB test mới tạo chạy migration được còn DB đang có dữ liệu lỗi, em cần thêm kiểm tra nào?

### D24-Q04

PostgreSQL IT của repo kiểm được điều gì khác test H2 mặc định? Nêu giới hạn khi Docker chưa sẵn sàng.

### D24-Q05

V1 đã được áp dụng ở máy khác, giờ cần thêm một cột; em sẽ ghi thay đổi schema thành bước nào?

## D24-LAB01 — Thực hành

Viết kế hoạch migration cho một bảng lab_supplier giả định có id/code/name/active, nay cần thêm contact tùy chọn. Nộp SQL dự kiến, thứ tự áp dụng, kiểm dữ liệu cũ và cách tái hiện DB mới; chưa thêm migration backend nếu chưa chốt. Nếu có PostgreSQL lab được đồng ý, kiểm schema/constraint và nộp output; nếu chỉ thiết kế/H2, ghi đúng giới hạn. Đối chiếu V1/V2 hiện có và chạy PostgreSQL IT chỉ khi môi trường/phạm vi phù hợp.

## Bằng chứng cần nộp

Kế hoạch migration và bằng chứng DB, phần chưa xác minh tách riêng.

Nộp code/query ở file thật, lệnh và thư mục chạy, Expected viết trước, Actual sau khi chạy. Trong file TXT ghi đường dẫn tương đối và đoạn output ngắn đã bỏ secret; chưa chạy thì ghi rõ. Chỉ sửa source/ghi DB sau khi phạm vi được đồng ý. [Nơi đặt file code và cách chạy](../_support/PRACTICE_FILES.md).

## Cách dùng thời gian và ôn lại

Dùng 5–7 giờ theo [setup](../00_SETUP.md), gồm đọc/giải thích, tự làm, test/debug và nghỉ. Ngày kiểm mốc dùng phần thực hành cho bài kiểm, không cộng thêm một buổi. Q05 dùng ở cuối buổi hoặc lượt ôn; đóng ví dụ trước khi trả lời. Sau khi đọc phản hồi, tự sửa và ghi lần sửa ở đúng mã câu, giữ lại lần trả lời trước.

AI chấm theo [hướng dẫn chung](../_support/GRADING_GUIDE.md) và [tiêu chí theo mã câu](../_support/QUESTION_CRITERIA.md). Câu tương tác bổ sung chỉ hỏi khi cần kiểm chỗ còn mơ hồ; không thay đề chính giữa lần chấm. Ghi mốc học khi bạn yêu cầu lưu; không tự đánh dấu qua ngày vì đã mở file.

[Danh sách ngày](README.md) · [Kế hoạch](../_support/01_PLAN_30_DAYS.md) · [Hướng dẫn sử dụng](../README.md)

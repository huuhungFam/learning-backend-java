# Ngày 18 Transaction isolation và lock

Phiên bản đề: workbook-1. Mã câu giữ nguyên khi chuyển AI. Bạn có thể làm từng phần rồi nộp chấm; phần trống chưa phải câu sai.

Điền [file trả lời ngày 18](../answers/day-18.txt). Khi cần AI, dùng [PROMPT](../PROMPT.md); khi cần giảng trực tiếp, yêu cầu hỏi một câu mỗi lượt.

## Mục tiêu

Phân biệt một lượt ghi nhất quán với phối hợp hai request đồng thời.

## Chuẩn bị để hiểu bài

Transaction đặt ranh giới commit/rollback cho các thay đổi DB. Nó không tự hoàn tác email hoặc dịch vụ ngoài và không tự làm các request chạy tuần tự. Lock hoặc cơ chế đồng thời phù hợp phối hợp người ghi. Read Committed của PostgreSQL có giới hạn snapshot theo statement; cần quan sát DB thật khi kết luận isolation/lock.

Tên kỹ thuật chưa rõ có thể tra [từ và ví dụ](../_support/08_MEMORY_AND_REVIEW.md). Ví dụ mở để học khác phần tự nhớ/kiểm độc lập; ghi hỗ trợ đã dùng.

## Tài liệu và source cần mở

- [OrderService.java](../../../02-springboot-mybatis/backend/src/main/java/com/learning/mybatis/order/OrderService.java)

- [ProductMapper.xml](../../../02-springboot-mybatis/backend/src/main/resources/mapper/ProductMapper.xml)

- [PostgresSalesIT.java](../../../02-springboot-mybatis/backend/src/test/java/com/learning/mybatis/PostgresSalesIT.java)

- [03_DATABASE_LABS.md](../_support/03_DATABASE_LABS.md)

## Câu hỏi tự trả lời

### D18-Q01

Theo create order: liệt kê thay đổi nào phải cùng commit và điều gì cần kiểm khi mặt hàng sau thiếu kho.

### D18-Q02

Một email được gửi trước khi DB transaction rollback: vì sao không được khẳng định email cũng tự bị thu hồi?

### D18-Q03

Hai transaction đọc cùng kho=1: mô tả lịch xen kẽ có thể gây sai nếu không phối hợp đọc/ghi.

### D18-Q04

Ở PostgreSQL Read Committed, hai SELECT cùng transaction có thể quan sát khác nhau sau commit bên khác không? Nêu điều kiện.

### D18-Q05

Kho còn một món, hai request cùng đọc thấy 1 trước khi trừ; hãy giải thích rủi ro còn lại nếu chỉ thêm transaction mà không phối hợp đọc/ghi.

## D18-LAB01 — Thực hành

Làm DB04: dự đoán đặt hai item khi item sau thiếu kho, kiểm kho/Order/Detail sau lỗi bằng test đang có hoặc case tự viết đã chốt. Vẽ lịch hai phiên cùng mua món cuối và theo thứ tự lock trong source. Nếu Docker sẵn sàng, sau khi chốt chạy .\mvnw.cmd verify -Ppostgres-it và nộp Failsafe output. Nếu chưa có Docker, ghi giới hạn, không điền log giả.

## Bằng chứng cần nộp

Bằng chứng rollback và giới hạn kiểm concurrency PostgreSQL.

Nộp code/query ở file thật, lệnh và thư mục chạy, Expected viết trước, Actual sau khi chạy. Trong file TXT ghi đường dẫn tương đối và đoạn output ngắn đã bỏ secret; chưa chạy thì ghi rõ. Chỉ sửa source/ghi DB sau khi phạm vi được đồng ý. [Nơi đặt file code và cách chạy](../_support/PRACTICE_FILES.md).

## Cách dùng thời gian và ôn lại

Dùng 5–7 giờ theo [setup](../00_SETUP.md), gồm đọc/giải thích, tự làm, test/debug và nghỉ. Ngày kiểm mốc dùng phần thực hành cho bài kiểm, không cộng thêm một buổi. Q05 dùng ở cuối buổi hoặc lượt ôn; đóng ví dụ trước khi trả lời. Sau khi đọc phản hồi, tự sửa và ghi lần sửa ở đúng mã câu, giữ lại lần trả lời trước.

AI chấm theo [hướng dẫn chung](../_support/GRADING_GUIDE.md) và [tiêu chí theo mã câu](../_support/QUESTION_CRITERIA.md). Câu tương tác bổ sung chỉ hỏi khi cần kiểm chỗ còn mơ hồ; không thay đề chính giữa lần chấm. Ghi mốc học khi bạn yêu cầu lưu; không tự đánh dấu qua ngày vì đã mở file.

[Danh sách ngày](README.md) · [Kế hoạch](../_support/01_PLAN_30_DAYS.md) · [Hướng dẫn sử dụng](../README.md)

# Ngày 19 Trạng thái đơn và báo cáo SQL

Phiên bản đề: workbook-1. Mã câu giữ nguyên khi chuyển AI. Bạn có thể làm từng phần rồi nộp chấm; phần trống chưa phải câu sai.

Điền [file trả lời ngày 19](../answers/day-19.txt). Khi cần AI, dùng [PROMPT](../PROMPT.md); khi cần giảng trực tiếp, yêu cầu hỏi một câu mỗi lượt.

## Mục tiêu

Tự tính kho sau hủy/khôi phục và hiểu chính xác report đang đo gì.

## Chuẩn bị để hiểu bài

State machine là quy tắc chuyển trạng thái đơn. Hủy lặp không được hoàn kho nhiều lần; khôi phục đơn phải kiểm điều kiện hiện tại. Report trong repo đếm đơn DELIVERED theo ngày tạo UTC, không phải ngày giao hay tiền đã thanh toán. WHERE lọc dòng trước tổng hợp; HAVING lọc nhóm sau tổng hợp.

Tên kỹ thuật chưa rõ có thể tra [từ và ví dụ](../_support/08_MEMORY_AND_REVIEW.md). Ví dụ mở để học khác phần tự nhớ/kiểm độc lập; ghi hỗ trợ đã dùng.

## Tài liệu và source cần mở

- [OrderStatus.java](../../../02-springboot-mybatis/backend/src/main/java/com/learning/mybatis/order/OrderStatus.java)

- [OrderService.java](../../../02-springboot-mybatis/backend/src/main/java/com/learning/mybatis/order/OrderService.java)

- [ReportMapper.xml](../../../02-springboot-mybatis/backend/src/main/resources/mapper/ReportMapper.xml)

- [ReportService.java](../../../02-springboot-mybatis/backend/src/main/java/com/learning/mybatis/report/ReportService.java)

- [DB01 bài 5–6](../_support/03_DATABASE_LABS.md#bài-db01-query-có-ý-nghĩa)

## Câu hỏi tự trả lời

### D19-Q01

Vẽ các trạng thái/chuyển tiếp hợp lệ từ OrderStatus và chọn một chuyển tiếp bị từ chối.

### D19-Q02

Kho từ 7 bán 2 còn 5: dự đoán sau hủy một lần và hủy lặp, giải thích invariant cần giữ.

### D19-Q03

Đơn tạo 23:30 UTC ngày 1, giao ngày 3: report hiện tại đo và nhóm theo mốc nào?

### D19-Q04

Phân biệt WHERE status=DELIVERED với HAVING tổng tiền vượt ngưỡng trong một báo cáo nhóm.

### D19-Q05

Đơn tạo ngày 1 và giao ngày 3; hãy giải thích report hiện tại xếp đơn vào ngày nào.

## D19-LAB01 — Thực hành

Trên fixture SQL lab, tự tổng hợp tiền DELIVERED theo created_on, dùng quantity×unit_price; sau đó lọc nhóm tổng >15 bằng HAVING. Ghi Expected/SQL/Actual. Đối chiếu DATE của lab với khoảng created_at UTC của ReportService/Mapper. Kiểm hủy lặp/khôi phục bằng bảng trạng thái và test hoặc output từ dữ liệu đã chốt; phần chưa chạy ghi riêng.

## Bằng chứng cần nộp

Bảng trạng thái, tồn kho và một kết quả report tính tay/Actual.

Nộp code/query ở file thật, lệnh và thư mục chạy, Expected viết trước, Actual sau khi chạy. Trong file TXT ghi đường dẫn tương đối và đoạn output ngắn đã bỏ secret; chưa chạy thì ghi rõ. Chỉ sửa source/ghi DB sau khi phạm vi được đồng ý. [Nơi đặt file code và cách chạy](../_support/PRACTICE_FILES.md).

## Cách dùng thời gian và ôn lại

Dùng 5–7 giờ theo [setup](../00_SETUP.md), gồm đọc/giải thích, tự làm, test/debug và nghỉ. Ngày kiểm mốc dùng phần thực hành cho bài kiểm, không cộng thêm một buổi. Q05 dùng ở cuối buổi hoặc lượt ôn; đóng ví dụ trước khi trả lời. Sau khi đọc phản hồi, tự sửa và ghi lần sửa ở đúng mã câu, giữ lại lần trả lời trước.

AI chấm theo [hướng dẫn chung](../_support/GRADING_GUIDE.md) và [tiêu chí theo mã câu](../_support/QUESTION_CRITERIA.md). Câu tương tác bổ sung chỉ hỏi khi cần kiểm chỗ còn mơ hồ; không thay đề chính giữa lần chấm. Ghi mốc học khi bạn yêu cầu lưu; không tự đánh dấu qua ngày vì đã mở file.

[Danh sách ngày](README.md) · [Kế hoạch](../_support/01_PLAN_30_DAYS.md) · [Hướng dẫn sử dụng](../README.md)

# Ngày 13 Test và debug có bằng chứng

Phiên bản đề: workbook-1. Mã câu giữ nguyên khi chuyển AI. Bạn có thể làm từng phần rồi nộp chấm; phần trống chưa phải câu sai.

Điền [file trả lời ngày 13](../answers/day-13.txt). Khi cần AI, dùng [PROMPT](../PROMPT.md); khi cần giảng trực tiếp, yêu cầu hỏi một câu mỗi lượt.

## Mục tiêu

Tự viết test phát hiện lỗi thật và đọc được nguyên nhân test thất bại.

## Chuẩn bị để hiểu bài

Test tốt cần fail khi behavior quan trọng bị phá. Unit test tập trung thành phần nhỏ; mock thay một phụ thuộc, nên không chứng minh SQL thật. Integration test kiểm các thành phần phối hợp trong môi trường đã cấu hình. MockMvc gọi pipeline Spring MVC mà không mở cổng HTTP thật. Debug bắt đầu từ assertion/caused-by có ý nghĩa, không sửa bừa lỗi ở lớp ngoài cùng.

Tên kỹ thuật chưa rõ có thể tra [từ và ví dụ](../_support/08_MEMORY_AND_REVIEW.md). Ví dụ mở để học khác phần tự nhớ/kiểm độc lập; ghi hỗ trợ đã dùng.

## Tài liệu và source cần mở

- [CategoryIntegrationTest.java](../../../02-springboot-mybatis/backend/src/test/java/com/learning/mybatis/CategoryIntegrationTest.java)

- [OrderIntegrationTest.java](../../../02-springboot-mybatis/backend/src/test/java/com/learning/mybatis/OrderIntegrationTest.java)

- [ApiExceptionHandler.java](../../../02-springboot-mybatis/backend/src/main/java/com/learning/mybatis/common/ApiExceptionHandler.java)

## Câu hỏi tự trả lời

### D13-Q01

Test chỉ assert status 200 cho filter mới bỏ sót lỗi nào? Thiết kế dữ liệu làm lỗi lộ ra.

### D13-Q02

Một unit test mock mapper trả sẵn Product chứng minh được gì và chưa chứng minh được gì?

### D13-Q03

Nếu expected ID=5 nhưng actual ID=8, em kiểm từ assertion về fixture/query như thế nào?

### D13-Q04

Một integration test pass phụ thuộc dữ liệu local tồn tại sẵn có rủi ro gì?

### D13-Q05

Backend bỏ filter mà test kiểm 200 vẫn xanh; em sẽ thêm assertion nào để test phát hiện lỗi này?

## D13-LAB01 — Thực hành

Chọn một behavior đã làm ở ngày 10/11, tự viết test có thành công và thất bại. Chỉ ra assertion nào fail nếu bỏ logic quan trọng. Nếu muốn kiểm bằng cách tạm làm sai code, bàn đúng dòng/cách khôi phục trước và không để lỗi cố ý trong diff cuối. Nộp test, output, một lỗi đã phân tích và giới hạn môi trường.

## Bằng chứng cần nộp

Một test tự viết và giải thích vì sao nó bắt được lỗi liên quan.

Nộp code/query ở file thật, lệnh và thư mục chạy, Expected viết trước, Actual sau khi chạy. Trong file TXT ghi đường dẫn tương đối và đoạn output ngắn đã bỏ secret; chưa chạy thì ghi rõ. Chỉ sửa source/ghi DB sau khi phạm vi được đồng ý. [Nơi đặt file code và cách chạy](../_support/PRACTICE_FILES.md).

## Cách dùng thời gian và ôn lại

Dùng 5–7 giờ theo [setup](../00_SETUP.md), gồm đọc/giải thích, tự làm, test/debug và nghỉ. Ngày kiểm mốc dùng phần thực hành cho bài kiểm, không cộng thêm một buổi. Q05 dùng ở cuối buổi hoặc lượt ôn; đóng ví dụ trước khi trả lời. Sau khi đọc phản hồi, tự sửa và ghi lần sửa ở đúng mã câu, giữ lại lần trả lời trước.

AI chấm theo [hướng dẫn chung](../_support/GRADING_GUIDE.md) và [tiêu chí theo mã câu](../_support/QUESTION_CRITERIA.md). Câu tương tác bổ sung chỉ hỏi khi cần kiểm chỗ còn mơ hồ; không thay đề chính giữa lần chấm. Ghi mốc học khi bạn yêu cầu lưu; không tự đánh dấu qua ngày vì đã mở file.

[Danh sách ngày](README.md) · [Kế hoạch](../_support/01_PLAN_30_DAYS.md) · [Hướng dẫn sử dụng](../README.md)

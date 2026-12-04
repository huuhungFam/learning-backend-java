# Ngày 08 Spring DI MVC và validation

Phiên bản đề: workbook-1. Mã câu giữ nguyên khi chuyển AI. Bạn có thể làm từng phần rồi nộp chấm; phần trống chưa phải câu sai.

Điền [file trả lời ngày 08](../answers/day-08.txt). Khi cần AI, dùng [PROMPT](../PROMPT.md); khi cần giảng trực tiếp, yêu cầu hỏi một câu mỗi lượt.

## Mục tiêu

Theo được việc Spring tạo object và chuyển HTTP JSON thành dữ liệu Java.

## Chuẩn bị để hiểu bài

Spring tạo và kết nối các object phụ thuộc; constructor injection thể hiện dependency của một lớp. Controller đọc HTTP, service điều phối use case và mapper chạy SQL. JSON body được chuyển sang DTO rồi kiểm validation khi có cấu hình phù hợp. Filter/security hoặc validation có thể chặn request trước nghiệp vụ. Đọc source để biết thứ tự, không lấy tên annotation thay cho kiểm chứng.

Tên kỹ thuật chưa rõ có thể tra [từ và ví dụ](../_support/08_MEMORY_AND_REVIEW.md). Ví dụ mở để học khác phần tự nhớ/kiểm độc lập; ghi hỗ trợ đã dùng.

## Tài liệu và source cần mở

- [CategoryController.java](../../../02-springboot-mybatis/backend/src/main/java/com/learning/mybatis/category/CategoryController.java)

- [CategoryService.java](../../../02-springboot-mybatis/backend/src/main/java/com/learning/mybatis/category/CategoryService.java)

- [ApiExceptionHandler.java](../../../02-springboot-mybatis/backend/src/main/java/com/learning/mybatis/common/ApiExceptionHandler.java)

## Câu hỏi tự trả lời

### D08-Q01

Chọn một dependency trong CategoryService, mô tả từ lúc Spring tạo bean tới lúc method dùng nó.

### D08-Q02

Trong PUT /categories/12?x=1 có Authorization header và JSON body, từng loại dữ liệu được lấy qua cơ chế nào?

### D08-Q03

Với name trắng nhưng caller chưa xác thực, vì sao không được luôn dự đoán 400 đầu tiên?

### D08-Q04

Lỗi nghiệp vụ từ service thành HTTP response qua lớp nào trong repo? Chọn một case và theo đường xử lý.

### D08-Q05

Gửi name trắng vào API tạo Category khi đã đủ quyền; hãy mô tả điểm chặn request trước khi SQL INSERT chạy.

## D08-LAB01 — Thực hành

Tự vẽ hai luồng POST Category: request hợp lệ có đủ quyền và request name trắng có đủ quyền. Đọc CategoryController/CategoryRequest/ApiExceptionHandler rồi dùng test hoặc API local đã chốt để kiểm. Ghi input, status, body và điểm dừng; không dùng token thật trong file nộp. Không cần tạo controller mới.

## Bằng chứng cần nộp

Luồng input/output và lỗi 400 với request có đủ quyền.

Nộp code/query ở file thật, lệnh và thư mục chạy, Expected viết trước, Actual sau khi chạy. Trong file TXT ghi đường dẫn tương đối và đoạn output ngắn đã bỏ secret; chưa chạy thì ghi rõ. Chỉ sửa source/ghi DB sau khi phạm vi được đồng ý. [Nơi đặt file code và cách chạy](../_support/PRACTICE_FILES.md).

## Cách dùng thời gian và ôn lại

Dùng 5–7 giờ theo [setup](../00_SETUP.md), gồm đọc/giải thích, tự làm, test/debug và nghỉ. Ngày kiểm mốc dùng phần thực hành cho bài kiểm, không cộng thêm một buổi. Q05 dùng ở cuối buổi hoặc lượt ôn; đóng ví dụ trước khi trả lời. Sau khi đọc phản hồi, tự sửa và ghi lần sửa ở đúng mã câu, giữ lại lần trả lời trước.

AI chấm theo [hướng dẫn chung](../_support/GRADING_GUIDE.md) và [tiêu chí theo mã câu](../_support/QUESTION_CRITERIA.md). Câu tương tác bổ sung chỉ hỏi khi cần kiểm chỗ còn mơ hồ; không thay đề chính giữa lần chấm. Ghi mốc học khi bạn yêu cầu lưu; không tự đánh dấu qua ngày vì đã mở file.

[Danh sách ngày](README.md) · [Kế hoạch](../_support/01_PLAN_30_DAYS.md) · [Hướng dẫn sử dụng](../README.md)

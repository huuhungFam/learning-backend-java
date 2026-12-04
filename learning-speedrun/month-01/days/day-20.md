# Ngày 20 JPA qua CRUD đã quen

Phiên bản đề: workbook-1. Mã câu giữ nguyên khi chuyển AI. Bạn có thể làm từng phần rồi nộp chấm; phần trống chưa phải câu sai.

Điền [file trả lời ngày 20](../answers/day-20.txt). Khi cần AI, dùng [PROMPT](../PROMPT.md); khi cần giảng trực tiếp, yêu cầu hỏi một câu mỗi lượt.

## Mục tiêu

Theo một CRUD bằng Java 21, không mang nguyên JSON/quyền MyBatis sang JPA.

## Chuẩn bị để hiểu bài

JPA quản lý entity qua persistence context và repository; SQL được sinh hoặc viết trong query. Nó khác MyBatis XML nhưng vẫn cần kiểm transaction, mapping và dữ liệu thật. Hai backend dùng Java và contract API khác nhau. MapStruct chuyển object, không phải proxy mapper SQL của MyBatis.

Tên kỹ thuật chưa rõ có thể tra [từ và ví dụ](../_support/08_MEMORY_AND_REVIEW.md). Ví dụ mở để học khác phần tự nhớ/kiểm độc lập; ghi hỗ trợ đã dùng.

## Tài liệu và source cần mở

- [CategoryController.java](../../../01-springboot-jpa/backend/src/main/java/com/learning/category/CategoryController.java)

- [CategoryService.java](../../../01-springboot-jpa/backend/src/main/java/com/learning/category/CategoryService.java)

- [CategoryRepository.java](../../../01-springboot-jpa/backend/src/main/java/com/learning/category/CategoryRepository.java)

- [Đối chiếu MyBatis và JPA](../_support/references/MYBATIS_JPA_COMPARISON.md)

## Câu hỏi tự trả lời

### D20-Q01

Đối chiếu đường đi POST Category MyBatis và JPA từ controller tới DB: lớp nào khác vai trò?

### D20-Q02

Với Category, ghi khác biệt quyền đọc/ghi, vị trí ID JSON và DELETE status giữa hai backend.

### D20-Q03

Trong Category entity, ID được tạo theo strategy nào và lúc nào cần xem SQL/transaction để kết luận?

### D20-Q04

Vì sao token MyBatis không được mặc định tái dùng cho JPA dù đều chạy localhost?

### D20-Q05

Test MyBatis lấy ID bằng $.id được chép sang POST Category JPA; hãy chỉ ra JSON path cần đối chiếu trong response JPA.

## D20-LAB01 — Thực hành

Mở terminal JDK 21 và chạy test mặc định JPA. Theo create→GET→PUT→GET Category trong source, lập bảng so với MyBatis gồm request, quyền, JSON/status và cơ chế persistence. Chỉ dùng test fixture/API đã chốt và token đúng backend. Nộp output JDK/test và bảng có ví dụ; chưa viết lại backend.

## Bằng chứng cần nộp

Sơ đồ theo một luồng CRUD JPA và bảng đối chiếu có ví dụ cụ thể.

Nộp code/query ở file thật, lệnh và thư mục chạy, Expected viết trước, Actual sau khi chạy. Trong file TXT ghi đường dẫn tương đối và đoạn output ngắn đã bỏ secret; chưa chạy thì ghi rõ. Chỉ sửa source/ghi DB sau khi phạm vi được đồng ý. [Nơi đặt file code và cách chạy](../_support/PRACTICE_FILES.md).

## Cách dùng thời gian và ôn lại

Dùng 5–7 giờ theo [setup](../00_SETUP.md), gồm đọc/giải thích, tự làm, test/debug và nghỉ. Ngày kiểm mốc dùng phần thực hành cho bài kiểm, không cộng thêm một buổi. Q05 dùng ở cuối buổi hoặc lượt ôn; đóng ví dụ trước khi trả lời. Sau khi đọc phản hồi, tự sửa và ghi lần sửa ở đúng mã câu, giữ lại lần trả lời trước.

AI chấm theo [hướng dẫn chung](../_support/GRADING_GUIDE.md) và [tiêu chí theo mã câu](../_support/QUESTION_CRITERIA.md). Câu tương tác bổ sung chỉ hỏi khi cần kiểm chỗ còn mơ hồ; không thay đề chính giữa lần chấm. Ghi mốc học khi bạn yêu cầu lưu; không tự đánh dấu qua ngày vì đã mở file.

[Danh sách ngày](README.md) · [Kế hoạch](../_support/01_PLAN_30_DAYS.md) · [Hướng dẫn sử dụng](../README.md)

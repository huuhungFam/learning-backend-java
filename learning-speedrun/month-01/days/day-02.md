# Ngày 02 Java OOP và dữ liệu trong RAM

Phiên bản đề: workbook-1. Mã câu giữ nguyên khi chuyển AI. Bạn có thể làm từng phần rồi nộp chấm; phần trống chưa phải câu sai.

Điền [file trả lời ngày 02](../answers/day-02.txt). Khi cần AI, dùng [PROMPT](../PROMPT.md); khi cần giảng trực tiếp, yêu cầu hỏi một câu mỗi lượt.

## Mục tiêu

Tự viết object/constructor/method và phân biệt request DTO với model, response DTO.

## Chuẩn bị để hiểu bài

Class mô tả dữ liệu/hành vi; object là một instance đang tồn tại trong RAM. Constructor tạo trạng thái ban đầu, method thực hiện hành vi. Request DTO nhận dữ liệu từ API, model phục vụ xử lý và response DTO chọn dữ liệu trả ra. Trong MyBatis, setter không tự phát SQL; việc ghi phải đi qua mapper. null khác chuỗi rỗng và chuỗi toàn khoảng trắng.

Tên kỹ thuật chưa rõ có thể tra [từ và ví dụ](../_support/08_MEMORY_AND_REVIEW.md). Ví dụ mở để học khác phần tự nhớ/kiểm độc lập; ghi hỗ trợ đã dùng.

## Tài liệu và source cần mở

- [Category.java](../../../02-springboot-mybatis/backend/src/main/java/com/learning/mybatis/category/Category.java)

- [CategoryRequest.java](../../../02-springboot-mybatis/backend/src/main/java/com/learning/mybatis/category/CategoryRequest.java)

- [Nơi làm bài Java](../_support/PRACTICE_FILES.md)

## Câu hỏi tự trả lời

### D02-Q01

Thiết kế trên giấy một class BookDraft có tên và số lượng. Constructor cần nhận gì để object có trạng thái ban đầu rõ ràng?

### D02-Q02

Với một field String name, hãy phân biệt null, "" và "   "; nêu case nào gây lỗi nếu gọi name.trim() trực tiếp.

### D02-Q03

Trong API tạo Category, dữ liệu nào nên thuộc request DTO, model đang xử lý và response DTO? Vì sao không trả thẳng mọi field nội bộ?

### D02-Q04

Đọc constructor của CategoryService: object mapper được truyền vào từ đâu? So với tự new dependency trong từng method thì khác gì?

### D02-Q05

Đổi category.name trong object MyBatis rồi kết thúc method mà không gọi mapper ghi; hãy dự đoán tên đọc lại từ DB bằng request mới.

## D02-LAB01 — Thực hành

Tự viết answers/day-02/PracticeMain.java dùng Java 17, class public PracticeMain và main, không package/Spring. Tạo BookDraft với constructor, getter/setter; minh họa hai biến cùng trỏ một object và một object khác. Viết ít nhất ba kiểm tra thường/null/blank theo contract bạn ghi trước. Nộp source, lệnh javac/java, dự đoán và output; không thêm BookDraft vào backend.

## Bằng chứng cần nộp

Code Java chạy được và lời giải thích object khác dòng DB.

Nộp code/query ở file thật, lệnh và thư mục chạy, Expected viết trước, Actual sau khi chạy. Trong file TXT ghi đường dẫn tương đối và đoạn output ngắn đã bỏ secret; chưa chạy thì ghi rõ. Chỉ sửa source/ghi DB sau khi phạm vi được đồng ý. [Nơi đặt file code và cách chạy](../_support/PRACTICE_FILES.md).

## Cách dùng thời gian và ôn lại

Dùng 5–7 giờ theo [setup](../00_SETUP.md), gồm đọc/giải thích, tự làm, test/debug và nghỉ. Ngày kiểm mốc dùng phần thực hành cho bài kiểm, không cộng thêm một buổi. Q05 dùng ở cuối buổi hoặc lượt ôn; đóng ví dụ trước khi trả lời. Sau khi đọc phản hồi, tự sửa và ghi lần sửa ở đúng mã câu, giữ lại lần trả lời trước.

AI chấm theo [hướng dẫn chung](../_support/GRADING_GUIDE.md) và [tiêu chí theo mã câu](../_support/QUESTION_CRITERIA.md). Câu tương tác bổ sung chỉ hỏi khi cần kiểm chỗ còn mơ hồ; không thay đề chính giữa lần chấm. Ghi mốc học khi bạn yêu cầu lưu; không tự đánh dấu qua ngày vì đã mở file.

[Danh sách ngày](README.md) · [Kế hoạch](../_support/01_PLAN_30_DAYS.md) · [Hướng dẫn sử dụng](../README.md)

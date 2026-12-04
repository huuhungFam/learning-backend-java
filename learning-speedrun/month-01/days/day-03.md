# Ngày 03 Collections exception và bài toán cơ bản

Phiên bản đề: workbook-1. Mã câu giữ nguyên khi chuyển AI. Bạn có thể làm từng phần rồi nộp chấm; phần trống chưa phải câu sai.

Điền [file trả lời ngày 03](../answers/day-03.txt). Khi cần AI, dùng [PROMPT](../PROMPT.md); khi cần giảng trực tiếp, yêu cầu hỏi một câu mỗi lượt.

## Mục tiêu

Chọn List/Map/Set phù hợp, xử lý lỗi và giải thích độ phức tạp đơn giản.

## Chuẩn bị để hiểu bài

List phù hợp khi cần thứ tự và có thể giữ phần tử trùng; Set phục vụ tính duy nhất; Map nối một key với một value. Chọn cấu trúc theo yêu cầu trước khi bàn tốc độ. equals/hashCode phải tương thích khi object được dùng trong hash collection. Exception thể hiện đường lỗi; cần chốt cách xử lý input sai trước khi viết thuật toán.

Tên kỹ thuật chưa rõ có thể tra [từ và ví dụ](../_support/08_MEMORY_AND_REVIEW.md). Ví dụ mở để học khác phần tự nhớ/kiểm độc lập; ghi hỗ trợ đã dùng.

## Tài liệu và source cần mở

- [OrderService.java](../../../02-springboot-mybatis/backend/src/main/java/com/learning/mybatis/order/OrderService.java)

- [CategoryService.java](../../../02-springboot-mybatis/backend/src/main/java/com/learning/mybatis/category/CategoryService.java)

- [04_JAVA17_MYBATIS_BACKEND_BOOK.md](../../../02-springboot-mybatis/documents/04_JAVA17_MYBATIS_BACKEND_BOOK.md)

## Câu hỏi tự trả lời

### D03-Q01

Bài cần giữ tất cả lần xuất hiện, bài cần kiểm ID đã có và bài cần đếm tần suất: chọn List/Set/Map cho từng bài và giải thích.

### D03-Q02

Hai object cùng giá trị nghiệp vụ nhưng chưa override equals/hashCode được đặt vào HashSet: em cần kiểm điều gì trước khi dự đoán kết quả?

### D03-Q03

Với vòng lặp n phần tử và tra HashMap mỗi lượt, giải thích độ phức tạp dự kiến và giả định của cách ước lượng.

### D03-Q04

Đọc một orElseThrow trong CategoryService: tình huống nào đi vào đường lỗi và vì sao Optional không có nghĩa bỏ qua lỗi?

### D03-Q05

Cần loại ID trùng nhưng giữ thứ tự xuất hiện đầu tiên; em chọn cấu trúc dữ liệu nào cho yêu cầu này?

## D03-LAB01 — Thực hành

Tự viết hàm đếm số lần xuất hiện của từng ký tự trong String, phân biệt hoa/thường, tính cả khoảng trắng, String rỗng trả kết quả rỗng, null ném IllegalArgumentException. Chốt phạm vi ký tự Java char, chưa yêu cầu Unicode code point. Tự chọn cấu trúc, giữ thứ tự xuất hiện đầu tiên, không dùng lời giải có sẵn. Viết kiểm tra cho "ab aB", chuỗi rỗng và null, giải thích Big O; dùng Java thuần trong answers/day-03/.

## Bằng chứng cần nộp

Bài Java có case thường/lỗi, không sửa input ngoài contract; giải thích Big O dự kiến.

Nộp code/query ở file thật, lệnh và thư mục chạy, Expected viết trước, Actual sau khi chạy. Trong file TXT ghi đường dẫn tương đối và đoạn output ngắn đã bỏ secret; chưa chạy thì ghi rõ. Chỉ sửa source/ghi DB sau khi phạm vi được đồng ý. [Nơi đặt file code và cách chạy](../_support/PRACTICE_FILES.md).

## Cách dùng thời gian và ôn lại

Dùng 5–7 giờ theo [setup](../00_SETUP.md), gồm đọc/giải thích, tự làm, test/debug và nghỉ. Ngày kiểm mốc dùng phần thực hành cho bài kiểm, không cộng thêm một buổi. Q05 dùng ở cuối buổi hoặc lượt ôn; đóng ví dụ trước khi trả lời. Sau khi đọc phản hồi, tự sửa và ghi lần sửa ở đúng mã câu, giữ lại lần trả lời trước.

AI chấm theo [hướng dẫn chung](../_support/GRADING_GUIDE.md) và [tiêu chí theo mã câu](../_support/QUESTION_CRITERIA.md). Câu tương tác bổ sung chỉ hỏi khi cần kiểm chỗ còn mơ hồ; không thay đề chính giữa lần chấm. Ghi mốc học khi bạn yêu cầu lưu; không tự đánh dấu qua ngày vì đã mở file.

[Danh sách ngày](README.md) · [Kế hoạch](../_support/01_PLAN_30_DAYS.md) · [Hướng dẫn sử dụng](../README.md)

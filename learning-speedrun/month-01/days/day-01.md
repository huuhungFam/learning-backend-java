# Ngày 01 Chẩn đoán và theo một request

Phiên bản đề: workbook-1. Mã câu giữ nguyên khi chuyển AI. Ngày 1: làm Q01–Q03 trước khi đọc source/ví dụ; chưa biết thì ghi chưa biết. Bạn có thể làm từng phần rồi nộp chấm; phần trống chưa phải câu sai.

Điền [file trả lời ngày 01](../answers/day-01.txt). Khi cần AI, dùng [PROMPT](../PROMPT.md); khi cần giảng trực tiếp, yêu cầu hỏi một câu mỗi lượt.

## Mục tiêu

Biết điểm xuất phát và chạy được test Java 17; chưa cần hiểu toàn bộ project.

## Chẩn đoán trước khi đọc bài

Làm ba câu dưới đây bằng kiến thức hiện có. Chưa biết thì ghi chưa biết; sau đó mới đọc phần chuẩn bị và source.

### D01-Q01

Không chạy code hoặc tra ví dụ: đoạn code sau in số mấy và vì sao?

```java
List<String> names = new ArrayList<>();
names.add("An");
List<String> other = names;
other.add("Bình");
System.out.println(names.size());
```

### D01-Q02

Có customers(id): 1,2 và orders(id,customer_id): (10,1),(11,1). Muốn giữ cả khách chưa có đơn thì chọn loại JOIN nào? Tự dự đoán số đơn của từng khách.

### D01-Q03

Browser gửi GET http://localhost:8081/api/v1/categories. Hãy giải thích host, port và path đang chỉ điều gì bằng lời của bạn.

## Chuẩn bị để hiểu bài

Ngày đầu nhằm biết điểm xuất phát, không phải kiểm tra thuộc toàn bộ Spring. Làm Q01–Q03 trước khi đọc source hoặc xem ví dụ và ghi rõ nếu chưa biết. Sau đó mới đọc phần chuẩn bị, làm Q04, LAB01 và Q05. Một object Java sống trong bộ nhớ; database lưu dữ liệu qua cơ chế ghi riêng. Test dùng cấu hình test có thể chạy mà không bật server HTTP để gọi từ browser.

Đọc phần này sau chẩn đoán Q01–Q03. Tên kỹ thuật chưa rõ có thể tra [từ và ví dụ](../_support/08_MEMORY_AND_REVIEW.md). Ví dụ mở để học khác phần tự nhớ/kiểm độc lập; ghi hỗ trợ đã dùng.

## Tài liệu và source cần mở

- [00_SETUP.md](../00_SETUP.md)

- [CategoryController.java](../../../02-springboot-mybatis/backend/src/main/java/com/learning/mybatis/category/CategoryController.java)

- [CategoryService.java](../../../02-springboot-mybatis/backend/src/main/java/com/learning/mybatis/category/CategoryService.java)

## Câu hỏi sau phần chuẩn bị

### D01-Q04

Sau khi đọc setup: .\mvnw.cmd test thành công có chứng minh browser gọi được server ở 8081 không? Chỉ ra bằng chứng còn cần kiểm.

### D01-Q05

Một request bị bộ lọc chặn trước controller; hãy mô tả đường đi đến điểm dừng của request đó.

## D01-LAB01 — Thực hành

Từ backend MyBatis, chọn JDK 17, chạy .\mvnw.cmd --version rồi .\mvnw.cmd test. Nộp lệnh, thư mục, Java version và đoạn Results/BUILD cuối; nếu lỗi nộp nguyên nhân đầu tiên liên quan. Sau đó đọc CategoryController/CategoryService và vẽ bằng lời luồng GET categories tới mapper/DB. Không cần chạy app/PostgreSQL để hoàn thành phần test mặc định.

## Bằng chứng cần nộp

Sơ đồ request và kết quả test hoặc blocker; mức chưa kiểm giữ là chưa đánh giá.

Nộp code/query ở file thật, lệnh và thư mục chạy, Expected viết trước, Actual sau khi chạy. Trong file TXT ghi đường dẫn tương đối và đoạn output ngắn đã bỏ secret; chưa chạy thì ghi rõ. Chỉ sửa source/ghi DB sau khi phạm vi được đồng ý. [Nơi đặt file code và cách chạy](../_support/PRACTICE_FILES.md).

## Cách dùng thời gian và ôn lại

Dùng 5–7 giờ theo [setup](../00_SETUP.md), gồm đọc/giải thích, tự làm, test/debug và nghỉ. Ngày kiểm mốc dùng phần thực hành cho bài kiểm, không cộng thêm một buổi. Q05 dùng ở cuối buổi hoặc lượt ôn; đóng ví dụ trước khi trả lời. Sau khi đọc phản hồi, tự sửa và ghi lần sửa ở đúng mã câu, giữ lại lần trả lời trước.

AI chấm theo [hướng dẫn chung](../_support/GRADING_GUIDE.md) và [tiêu chí theo mã câu](../_support/QUESTION_CRITERIA.md). Câu tương tác bổ sung chỉ hỏi khi cần kiểm chỗ còn mơ hồ; không thay đề chính giữa lần chấm. Ghi mốc học khi bạn yêu cầu lưu; không tự đánh dấu qua ngày vì đã mở file.

[Danh sách ngày](README.md) · [Kế hoạch](../_support/01_PLAN_30_DAYS.md) · [Hướng dẫn sử dụng](../README.md)

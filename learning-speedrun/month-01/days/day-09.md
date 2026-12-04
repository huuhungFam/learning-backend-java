# Ngày 09 MyBatis mapper và XML

Phiên bản đề: workbook-1. Mã câu giữ nguyên khi chuyển AI. Bạn có thể làm từng phần rồi nộp chấm; phần trống chưa phải câu sai.

Điền [file trả lời ngày 09](../answers/day-09.txt). Khi cần AI, dùng [PROMPT](../PROMPT.md); khi cần giảng trực tiếp, yêu cầu hỏi một câu mỗi lượt.

## Mục tiêu

Ghép method đúng SQL, bind tham số và đọc kết quả vào object.

## Chuẩn bị để hiểu bài

MyBatis ghép namespace XML với interface mapper, statement id với method. #{} bind giá trị tham số; không dùng nó để thay tên cột sort tùy ý. resultMap chỉ cách ghép cột với thuộc tính. Giá trị trả về của insert có thể là affected rows, trong khi generated key được đặt lên object; cả hai không tự chứng minh commit.

Tên kỹ thuật chưa rõ có thể tra [từ và ví dụ](../_support/08_MEMORY_AND_REVIEW.md). Ví dụ mở để học khác phần tự nhớ/kiểm độc lập; ghi hỗ trợ đã dùng.

## Tài liệu và source cần mở

- [CategoryMapper.java](../../../02-springboot-mybatis/backend/src/main/java/com/learning/mybatis/category/CategoryMapper.java)

- [CategoryMapper.xml](../../../02-springboot-mybatis/backend/src/main/resources/mapper/CategoryMapper.xml)

- [02_MYBATIS_FIRST_MODULE.md](../../../02-springboot-mybatis/documents/02_MYBATIS_FIRST_MODULE.md)

## Câu hỏi tự trả lời

### D09-Q01

Từ CategoryMapper.findById, chỉ namespace, statement id và tên tham số XML đang dùng.

### D09-Q02

Một tham số là giá trị cần tìm, một tham số là tên cột sort: giải thích cách kiểm soát hai loại này khác nhau.

### D09-Q03

Nếu cột là stock_quantity còn thuộc tính là stockQuantity, em kiểm phần mapping nào?

### D09-Q04

Insert đã có ID trên object nhưng transaction rollback: dữ liệu và ID trong RAM có quan hệ thế nào?

### D09-Q05

insert trả về 1 trong khi category.id là 42; hãy giải thích số 1 đang biểu thị điều gì.

## D09-LAB01 — Thực hành

Lập bảng CategoryMapper method → statement XML → tham số → object/giá trị trả về cho findById, insert và update. Trên fixture lab, tự viết một SELECT theo category_id và chỉ ra cách bind tương ứng nếu đưa vào MyBatis. Nộp SQL/output thật và bảng đối chiếu; chưa thêm mapper/backend feature mới.

## Bằng chứng cần nộp

Bảng method -> SQL -> object và một kết quả kiểm chứng.

Nộp code/query ở file thật, lệnh và thư mục chạy, Expected viết trước, Actual sau khi chạy. Trong file TXT ghi đường dẫn tương đối và đoạn output ngắn đã bỏ secret; chưa chạy thì ghi rõ. Chỉ sửa source/ghi DB sau khi phạm vi được đồng ý. [Nơi đặt file code và cách chạy](../_support/PRACTICE_FILES.md).

## Cách dùng thời gian và ôn lại

Dùng 5–7 giờ theo [setup](../00_SETUP.md), gồm đọc/giải thích, tự làm, test/debug và nghỉ. Ngày kiểm mốc dùng phần thực hành cho bài kiểm, không cộng thêm một buổi. Q05 dùng ở cuối buổi hoặc lượt ôn; đóng ví dụ trước khi trả lời. Sau khi đọc phản hồi, tự sửa và ghi lần sửa ở đúng mã câu, giữ lại lần trả lời trước.

AI chấm theo [hướng dẫn chung](../_support/GRADING_GUIDE.md) và [tiêu chí theo mã câu](../_support/QUESTION_CRITERIA.md). Câu tương tác bổ sung chỉ hỏi khi cần kiểm chỗ còn mơ hồ; không thay đề chính giữa lần chấm. Ghi mốc học khi bạn yêu cầu lưu; không tự đánh dấu qua ngày vì đã mở file.

[Danh sách ngày](README.md) · [Kế hoạch](../_support/01_PLAN_30_DAYS.md) · [Hướng dẫn sử dụng](../README.md)

# Ngày 10 CRUD Category và test lỗi

Phiên bản đề: workbook-1. Mã câu giữ nguyên khi chuyển AI. Bạn có thể làm từng phần rồi nộp chấm; phần trống chưa phải câu sai.

Điền [file trả lời ngày 10](../answers/day-10.txt). Khi cần AI, dùng [PROMPT](../PROMPT.md); khi cần giảng trực tiếp, yêu cầu hỏi một câu mỗi lượt.

## Mục tiêu

Tự kiểm thêm/đọc/sửa/ẩn Category, hiểu status và quyền đúng project.

## Chuẩn bị để hiểu bài

CRUD gồm tạo, đọc, sửa và xóa; trong catalog này xóa là đổi active để ẩn. Dòng DB còn tồn tại nên UNIQUE vẫn có thể chặn dùng lại tên. Kiểm một lượt ghi bằng request đọc mới giúp phát hiện chuyện chỉ đổi object trong RAM. Status, body và quyền là một phần contract, phải lấy từ controller đúng project.

Tên kỹ thuật chưa rõ có thể tra [từ và ví dụ](../_support/08_MEMORY_AND_REVIEW.md). Ví dụ mở để học khác phần tự nhớ/kiểm độc lập; ghi hỗ trợ đã dùng.

## Tài liệu và source cần mở

- [CategoryService.java](../../../02-springboot-mybatis/backend/src/main/java/com/learning/mybatis/category/CategoryService.java)

- [CategoryIntegrationTest.java](../../../02-springboot-mybatis/backend/src/test/java/com/learning/mybatis/CategoryIntegrationTest.java)

- [05_API_PRACTICE_AND_TESTING.md](../../../02-springboot-mybatis/documents/05_API_PRACTICE_AND_TESTING.md)

## Câu hỏi tự trả lời

### D10-Q01

Ghi contract GET/POST/PUT/DELETE Category MyBatis: input, response, status và quyền.

### D10-Q02

Vì sao sau PUT nên gọi GET mới thay vì chỉ kiểm object service trả về?

### D10-Q03

DELETE trả 204 không body khác lỗi 404 thế nào trong use case đọc lại một Category đã ẩn?

### D10-Q04

Chọn một assertion trong CategoryIntegrationTest và mô tả một lỗi khiến assertion đó fail.

### D10-Q05

Ẩn Category Books rồi tạo Category mới cùng tên; hãy giải thích vì sao DB vẫn có thể báo trùng tên.

## D10-LAB01 — Thực hành

Trên test fixture hoặc dữ liệu local đã chốt, tự làm chuỗi tạo Category tên riêng → GET → PUT description → GET mới → DELETE/ẩn → GET lại. Kiểm thêm trùng tên, name trắng và caller thiếu quyền; không xóa dữ liệu cần giữ. Tự bổ sung một test case đã thống nhất, nộp diff/output và request-response đã bỏ token.

## Bằng chứng cần nộp

Expected/Actual CRUD và lỗi trùng tên/input/thiếu quyền.

Nộp code/query ở file thật, lệnh và thư mục chạy, Expected viết trước, Actual sau khi chạy. Trong file TXT ghi đường dẫn tương đối và đoạn output ngắn đã bỏ secret; chưa chạy thì ghi rõ. Chỉ sửa source/ghi DB sau khi phạm vi được đồng ý. [Nơi đặt file code và cách chạy](../_support/PRACTICE_FILES.md).

## Cách dùng thời gian và ôn lại

Dùng 5–7 giờ theo [setup](../00_SETUP.md), gồm đọc/giải thích, tự làm, test/debug và nghỉ. Ngày kiểm mốc dùng phần thực hành cho bài kiểm, không cộng thêm một buổi. Q05 dùng ở cuối buổi hoặc lượt ôn; đóng ví dụ trước khi trả lời. Sau khi đọc phản hồi, tự sửa và ghi lần sửa ở đúng mã câu, giữ lại lần trả lời trước.

AI chấm theo [hướng dẫn chung](../_support/GRADING_GUIDE.md) và [tiêu chí theo mã câu](../_support/QUESTION_CRITERIA.md). Câu tương tác bổ sung chỉ hỏi khi cần kiểm chỗ còn mơ hồ; không thay đề chính giữa lần chấm. Ghi mốc học khi bạn yêu cầu lưu; không tự đánh dấu qua ngày vì đã mở file.

[Danh sách ngày](README.md) · [Kế hoạch](../_support/01_PLAN_30_DAYS.md) · [Hướng dẫn sử dụng](../README.md)

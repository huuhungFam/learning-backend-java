# Ngày 26 Tự triển khai Supplier và kiểm thử

Phiên bản đề: workbook-1. Mã câu giữ nguyên khi chuyển AI. Bạn có thể làm từng phần rồi nộp chấm; phần trống chưa phải câu sai.

Điền [file trả lời ngày 26](../answers/day-26.txt). Khi cần AI, dùng [PROMPT](../PROMPT.md); khi cần giảng trực tiếp, yêu cầu hỏi một câu mỗi lượt.

## Mục tiêu

Tự hoàn thành một luồng nhỏ xuyên từ HTTP tới DB, rồi kiểm lỗi.

## Chuẩn bị để hiểu bài

Tiếp tục contract đã chốt thay vì để AI mới tự đổi yêu cầu. Hoàn thiện từng nhánh và kiểm từ API qua DB; mã trùng cần được bảo vệ khi có cạnh tranh, không chỉ check Java. Soft delete phải đồng nhất ở đọc/list/count. Một test xanh có ý nghĩa khi fixture và assertion đủ phân biệt lỗi nghiệp vụ.

Tên kỹ thuật chưa rõ có thể tra [từ và ví dụ](../_support/08_MEMORY_AND_REVIEW.md). Ví dụ mở để học khác phần tự nhớ/kiểm độc lập; ghi hỗ trợ đã dùng.

## Tài liệu và source cần mở

- [Đặc tả và bài nộp ngày 25](../answers/day-25.txt) — dùng đúng contract đã chốt, kể cả khi đổi AI.

- [05_PROJECT_AND_PORTFOLIO.md](../_support/05_PROJECT_AND_PORTFOLIO.md)

- [SalesTestSupport.java](../../../02-springboot-mybatis/backend/src/test/java/com/learning/mybatis/SalesTestSupport.java)

## Câu hỏi tự trả lời

### D26-Q01

Theo code Supplier của bạn, mô tả một request tạo từ controller qua SQL tới response; nếu chưa có code hãy ghi chưa có.

### D26-Q02

Mã trùng, name trắng và ID đã ẩn được xử lý theo contract đã chốt ra sao?

### D26-Q03

Nêu một fixture khiến quên điều kiện active trong COUNT gây test fail.

### D26-Q04

Đưa một quyết định triển khai bạn tự chọn và một phần đã nhận gợi ý logic; ảnh hưởng đánh giá độc lập thế nào?

### D26-Q05

Supplier đã được ẩn nhưng vẫn xuất hiện trong danh sách; em sẽ kiểm dữ liệu nào trong test để bắt lỗi này?

## D26-LAB01 — Thực hành

Tự hoàn thiện Supplier list/search/page, update và ẩn theo hợp đồng ngày 25, tiếp tục create→GET đã có. Viết test thành công, quyền, mã trùng, input sai, inactive và COUNT/page. Nộp link/file đặc tả đã chốt kèm diff/source test/output để agent mới không cần chat cũ. Nếu còn thiếu, liệt kê rõ và ưu tiên sửa ngày 27; không tự mở rộng sang Product.

## Bằng chứng cần nộp

Code/test tự làm, output và diff đúng phạm vi; ghi phần còn thiếu để ưu tiên sửa ở ngày 27.

Nộp code/query ở file thật, lệnh và thư mục chạy, Expected viết trước, Actual sau khi chạy. Trong file TXT ghi đường dẫn tương đối và đoạn output ngắn đã bỏ secret; chưa chạy thì ghi rõ. Chỉ sửa source/ghi DB sau khi phạm vi được đồng ý. [Nơi đặt file code và cách chạy](../_support/PRACTICE_FILES.md).

## Cách dùng thời gian và ôn lại

Dùng 5–7 giờ theo [setup](../00_SETUP.md), gồm đọc/giải thích, tự làm, test/debug và nghỉ. Ngày kiểm mốc dùng phần thực hành cho bài kiểm, không cộng thêm một buổi. Q05 dùng ở cuối buổi hoặc lượt ôn; đóng ví dụ trước khi trả lời. Sau khi đọc phản hồi, tự sửa và ghi lần sửa ở đúng mã câu, giữ lại lần trả lời trước.

AI chấm theo [hướng dẫn chung](../_support/GRADING_GUIDE.md) và [tiêu chí theo mã câu](../_support/QUESTION_CRITERIA.md). Câu tương tác bổ sung chỉ hỏi khi cần kiểm chỗ còn mơ hồ; không thay đề chính giữa lần chấm. Ghi mốc học khi bạn yêu cầu lưu; không tự đánh dấu qua ngày vì đã mở file.

[Danh sách ngày](README.md) · [Kế hoạch](../_support/01_PLAN_30_DAYS.md) · [Hướng dẫn sử dụng](../README.md)

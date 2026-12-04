# Ngày 29 Thi thử và bù phần yếu

Phiên bản đề: workbook-1. Mã câu giữ nguyên khi chuyển AI. Bạn có thể làm từng phần rồi nộp chấm; phần trống chưa phải câu sai.

Điền [file trả lời ngày 29](../answers/day-29.txt). Khi cần AI, dùng [PROMPT](../PROMPT.md); khi cần giảng trực tiếp, yêu cầu hỏi một câu mỗi lượt.

## Mục tiêu

Diễn tập quy trình với bài khác đề chính thức và giữ bằng chứng hỗ trợ.

## Chuẩn bị để hiểu bài

Thi thử dùng task khác bài chính để phát hiện phần cần bù. Ghi rõ nguồn đã tra và phần AI hỗ trợ, không ghi điểm luyện thành kết quả thi ngày 30. Dùng thời gian test và giải thích để xác định hiểu cơ chế, rồi kiểm lại điểm yếu bằng dữ liệu khác. Môi trường chưa chạy cần được xử lý trước giờ thi thật.

Tên kỹ thuật chưa rõ có thể tra [từ và ví dụ](../_support/08_MEMORY_AND_REVIEW.md). Ví dụ mở để học khác phần tự nhớ/kiểm độc lập; ghi hỗ trợ đã dùng.

## Tài liệu và source cần mở

- [06_FINAL_EXAM.md](../_support/06_FINAL_EXAM.md)

- [07_EXAM_RUBRIC.md](../_support/07_EXAM_RUBRIC.md)

## Câu hỏi tự trả lời

### D29-Q01

Trên fixture lab, tự dự đoán số Product active của từng Category active, kể cả Category không có Product phù hợp.

### D29-Q02

Thiết kế test phân biệt Category inactive với Category active chỉ có Product inactive trong catalog-summary.

### D29-Q03

Tình huống giả định API403 khi user đăng nhập được: nêu một bước kiểm quyền dựa source.

### D29-Q04

Nếu phải nhờ AI chọn logic JOIN hoặc viết mapper, phần nào cần làm lại độc lập trước khi xét sẵn sàng?

### D29-Q05

Trong thi thử, một query chạy đúng sau khi AI viết hộ; em sẽ chọn phần nào để kiểm lại độc lập bằng dữ liệu mới?

## D29-LAB01 — Thực hành

Thi thử ticket khác đề thật: GET /api/v1/reports/catalog-summary, quyền REPORT_READ; thiếu/invalid token401, thiếu quyền403. keyword tùy chọn mặc định rỗng, trim rồi so chứa không phân biệt hoa/thường với tên Category, dài>100 trả 400. Trả list theo categoryIdASC gồm categoryId/categoryName/productCount/totalStock; chỉ Category active nhưng giữ nhóm không có Product active với hai tổng0; chỉ Product active góp vào tổng, không có Category phù hợp trả list rỗng. Không migration, không pagination. Tự code/test sau chốt phạm vi, kiểm quyền, keyword, active, nhóm0 và số tổng. Nộp diff/output và chọn phần cần bù; không dùng đề này làm điểm thi cuối.

## Bằng chứng cần nộp

Bài luyện và kế hoạch bù, trạng thái thi cuối vẫn chưa thi.

Nộp code/query ở file thật, lệnh và thư mục chạy, Expected viết trước, Actual sau khi chạy. Trong file TXT ghi đường dẫn tương đối và đoạn output ngắn đã bỏ secret; chưa chạy thì ghi rõ. Chỉ sửa source/ghi DB sau khi phạm vi được đồng ý. [Nơi đặt file code và cách chạy](../_support/PRACTICE_FILES.md).

## Cách dùng thời gian và ôn lại

Dùng 5–7 giờ theo [setup](../00_SETUP.md), gồm đọc/giải thích, tự làm, test/debug và nghỉ. Ngày kiểm mốc dùng phần thực hành cho bài kiểm, không cộng thêm một buổi. Q05 dùng ở cuối buổi hoặc lượt ôn; đóng ví dụ trước khi trả lời. Sau khi đọc phản hồi, tự sửa và ghi lần sửa ở đúng mã câu, giữ lại lần trả lời trước.

AI chấm theo [hướng dẫn chung](../_support/GRADING_GUIDE.md) và [tiêu chí theo mã câu](../_support/QUESTION_CRITERIA.md). Câu tương tác bổ sung chỉ hỏi khi cần kiểm chỗ còn mơ hồ; không thay đề chính giữa lần chấm. Ghi mốc học khi bạn yêu cầu lưu; không tự đánh dấu qua ngày vì đã mở file.

[Danh sách ngày](README.md) · [Kế hoạch](../_support/01_PLAN_30_DAYS.md) · [Hướng dẫn sử dụng](../README.md)

# Ngày 22 JPA fetch transaction và test tự viết

Phiên bản đề: workbook-1. Mã câu giữ nguyên khi chuyển AI. Bạn có thể làm từng phần rồi nộp chấm; phần trống chưa phải câu sai.

Điền [file trả lời ngày 22](../answers/day-22.txt). Khi cần AI, dùng [PROMPT](../PROMPT.md); khi cần giảng trực tiếp, yêu cầu hỏi một câu mỗi lượt.

## Mục tiêu

Tự kiểm round trip Category và giải thích managed/fetch trong phạm vi source.

## Chuẩn bị để hiểu bài

Entity managed đang được JPA theo dõi; detached đã rời context đó. Flush có thể phát SQL nhưng commit mới chốt transaction; rollback vẫn có thể hủy thay đổi chưa commit. LAZY trì hoãn tải quan hệ, không tự loại N+1. Muốn kết luận số query phải đo trong môi trường phù hợp, không dùng mock thay SQL thật.

Tên kỹ thuật chưa rõ có thể tra [từ và ví dụ](../_support/08_MEMORY_AND_REVIEW.md). Ví dụ mở để học khác phần tự nhớ/kiểm độc lập; ghi hỗ trợ đã dùng.

## Tài liệu và source cần mở

- [ProductRepository.java](../../../01-springboot-jpa/backend/src/main/java/com/learning/product/ProductRepository.java)

- [OrderService.java](../../../01-springboot-jpa/backend/src/main/java/com/learning/order/OrderService.java)

- [IntegrationTest.java](../../../01-springboot-jpa/backend/src/test/java/com/learning/IntegrationTest.java)

- [05_PROJECT_AND_PORTFOLIO.md](../_support/05_PROJECT_AND_PORTFOLIO.md)

## Câu hỏi tự trả lời

### D22-Q01

Một entity detached bị setter: cần kiểm điều gì trước khi kết luận DB đã đổi?

### D22-Q02

Flush rồi transaction rollback: vì sao nhìn thấy SQL UPDATE trong log chưa chứng minh dữ liệu đã lưu lâu dài?

### D22-Q03

Tải 10 Product rồi truy cập Category khi dựng DTO: điều kiện nào có thể sinh N+1 và em đo ra sao?

### D22-Q04

EntityGraph hoặc query fetch giải quyết bài đọc nào trong ProductRepository? Có chi phí/ràng buộc gì cần kiểm?

### D22-Q05

Test mock repository trả sẵn danh sách Product; hãy nêu giới hạn của test đó khi kết luận về N+1.

## D22-LAB01 — Thực hành

Sau chốt file test, tự viết integration test JPA tạo Category tên riêng, PUT description rồi GET mới kiểm data.description và field phải giữ. Thêm case name trắng trả 400 khi đủ quyền; dùng xác thực/fixture test hiện tại. Nộp source test/output và giải thích managed/flush/commit. Nếu đo query Product, đính kèm cấu hình/output thật; không bắt buộc sửa fetch trong ngày này.

## Bằng chứng cần nộp

Test JPA tự viết và giải thích một khác biệt persistence.

Nộp code/query ở file thật, lệnh và thư mục chạy, Expected viết trước, Actual sau khi chạy. Trong file TXT ghi đường dẫn tương đối và đoạn output ngắn đã bỏ secret; chưa chạy thì ghi rõ. Chỉ sửa source/ghi DB sau khi phạm vi được đồng ý. [Nơi đặt file code và cách chạy](../_support/PRACTICE_FILES.md).

## Cách dùng thời gian và ôn lại

Dùng 5–7 giờ theo [setup](../00_SETUP.md), gồm đọc/giải thích, tự làm, test/debug và nghỉ. Ngày kiểm mốc dùng phần thực hành cho bài kiểm, không cộng thêm một buổi. Q05 dùng ở cuối buổi hoặc lượt ôn; đóng ví dụ trước khi trả lời. Sau khi đọc phản hồi, tự sửa và ghi lần sửa ở đúng mã câu, giữ lại lần trả lời trước.

AI chấm theo [hướng dẫn chung](../_support/GRADING_GUIDE.md) và [tiêu chí theo mã câu](../_support/QUESTION_CRITERIA.md). Câu tương tác bổ sung chỉ hỏi khi cần kiểm chỗ còn mơ hồ; không thay đề chính giữa lần chấm. Ghi mốc học khi bạn yêu cầu lưu; không tự đánh dấu qua ngày vì đã mở file.

[Danh sách ngày](README.md) · [Kế hoạch](../_support/01_PLAN_30_DAYS.md) · [Hướng dẫn sử dụng](../README.md)

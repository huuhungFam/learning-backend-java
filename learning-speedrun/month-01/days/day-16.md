# Ngày 16 Permission ownership và CORS

Phiên bản đề: workbook-1. Mã câu giữ nguyên khi chuyển AI. Bạn có thể làm từng phần rồi nộp chấm; phần trống chưa phải câu sai.

Điền [file trả lời ngày 16](../answers/day-16.txt). Khi cần AI, dùng [PROMPT](../PROMPT.md); khi cần giảng trực tiếp, yêu cầu hỏi một câu mỗi lượt.

## Mục tiêu

Biết đúng danh tính chưa đủ quyền, và CORS không thay kiểm quyền.

## Chuẩn bị để hiểu bài

Authentication trả lời đang là ai; authorization kiểm được làm gì; ownership kiểm tài nguyên thuộc ai. Biết ID không trao quyền truy cập. Browser áp dụng CORS theo Origin và response headers; curl không tự chặn như browser. Preflight có thể chặn request thực trước khi nó được gửi. Không dùng việc cho mọi quyền/origin làm cách thay cho tìm nguyên nhân.

Tên kỹ thuật chưa rõ có thể tra [từ và ví dụ](../_support/08_MEMORY_AND_REVIEW.md). Ví dụ mở để học khác phần tự nhớ/kiểm độc lập; ghi hỗ trợ đã dùng.

## Tài liệu và source cần mở

- [OrderController.java](../../../02-springboot-mybatis/backend/src/main/java/com/learning/mybatis/order/OrderController.java) và [OrderService.java](../../../02-springboot-mybatis/backend/src/main/java/com/learning/mybatis/order/OrderService.java).

- [CurrentUser.java](../../../02-springboot-mybatis/backend/src/main/java/com/learning/mybatis/security/CurrentUser.java)

- [CustomerService.java](../../../02-springboot-mybatis/backend/src/main/java/com/learning/mybatis/customer/CustomerService.java)

- [SecurityConfig.java](../../../02-springboot-mybatis/backend/src/main/java/com/learning/mybatis/config/SecurityConfig.java)

- [04_NETWORK_LABS.md](../_support/04_NETWORK_LABS.md)

## Câu hỏi tự trả lời

### D16-Q01

User và Customer khác vai trò và ID thế nào? /customers/me lấy danh tính từ đâu?

### D16-Q02

USER đã đăng nhập nhưng biết orderId của người khác: với GET /api/v1/orders/{id}, backend kiểm những điều kiện nào để quyết định cho đọc? Hãy chỉ ra nơi kiểm trong OrderService.

### D16-Q03

So Origin http://localhost:5173 với http://127.0.0.1:5173 và http://localhost:8081.

### D16-Q04

Preflight OPTIONS thành công có thay được access token hoặc permission không?

### D16-Q05

curl đọc được response nhưng browser báo CORS; em sẽ xem bằng chứng nào tiếp theo?

## D16-LAB01 — Thực hành

Lập ma trận caller USER/chủ tài nguyên/USER khác chủ/STAFF với thao tác đọc Customer hoặc Order theo source. Tự viết một test ownership đúng phạm vi. Với CORS, dùng N03 nếu app chạy hoặc phân tích tình huống giả định: browser Origin 5173 nhưng response chỉ cho Origin 3000, curl vẫn nhận body. Nộp phân tích, bước kiểm tiếp và output thật nếu có.

## Bằng chứng cần nộp

Ma trận người gọi/quyền/tài nguyên và một phân tích CORS.

Nộp code/query ở file thật, lệnh và thư mục chạy, Expected viết trước, Actual sau khi chạy. Trong file TXT ghi đường dẫn tương đối và đoạn output ngắn đã bỏ secret; chưa chạy thì ghi rõ. Chỉ sửa source/ghi DB sau khi phạm vi được đồng ý. [Nơi đặt file code và cách chạy](../_support/PRACTICE_FILES.md).

## Cách dùng thời gian và ôn lại

Dùng 5–7 giờ theo [setup](../00_SETUP.md), gồm đọc/giải thích, tự làm, test/debug và nghỉ. Ngày kiểm mốc dùng phần thực hành cho bài kiểm, không cộng thêm một buổi. Q05 dùng ở cuối buổi hoặc lượt ôn; đóng ví dụ trước khi trả lời. Sau khi đọc phản hồi, tự sửa và ghi lần sửa ở đúng mã câu, giữ lại lần trả lời trước.

AI chấm theo [hướng dẫn chung](../_support/GRADING_GUIDE.md) và [tiêu chí theo mã câu](../_support/QUESTION_CRITERIA.md). Câu tương tác bổ sung chỉ hỏi khi cần kiểm chỗ còn mơ hồ; không thay đề chính giữa lần chấm. Ghi mốc học khi bạn yêu cầu lưu; không tự đánh dấu qua ngày vì đã mở file.

[Danh sách ngày](README.md) · [Kế hoạch](../_support/01_PLAN_30_DAYS.md) · [Hướng dẫn sử dụng](../README.md)

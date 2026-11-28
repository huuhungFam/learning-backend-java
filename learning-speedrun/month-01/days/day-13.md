# Ngày 13 Test và debug có bằng chứng

## Mục tiêu

Tự viết test phát hiện lỗi thật và đọc được nguyên nhân test thất bại.

## Mở đúng tài liệu hoặc source

- [CategoryIntegrationTest.java](../../../02-springboot-mybatis/backend/src/test/java/com/learning/mybatis/CategoryIntegrationTest.java)
- [OrderIntegrationTest.java](../../../02-springboot-mybatis/backend/src/test/java/com/learning/mybatis/OrderIntegrationTest.java)
- [ApiExceptionHandler.java](../../../02-springboot-mybatis/backend/src/main/java/com/learning/mybatis/common/ApiExceptionHandler.java)

## Thực hiện

1. Phân biệt phạm vi test hiện có: unit kiểm thành phần nhỏ, mock giả lập phụ thuộc, integration kiểm phối hợp với DB. MockMvc gửi request qua Spring MVC mà không mở cổng HTTP thật.
2. Viết một tình huống lỗi của feature đã làm; dự đoán kết quả trước khi chạy.
3. Nếu thử làm sai logic để kiểm test, chốt dòng và cách khôi phục trước; không commit lỗi cố ý.

Dùng năm giờ lõi trong [workflow](../00_SETUP_AND_DAILY_WORKFLOW.md); phần hai giờ thêm dành cho biến thể và ôn, không bắt buộc mở chủ đề mới.
Gia sư hỏi từng câu và chờ. Bài sửa file/DB chỉ thực hiện khi phạm vi đã được chốt.

## Bằng chứng để qua bài

Một test tự viết và giải thích vì sao nó bắt được lỗi liên quan.

Trước khi chạy, viết kết quả mong đợi (Expected). Sau khi chạy, ghi kết quả thực tế (Actual) rồi so sánh. Ghi rõ ai đã kiểm, hỗ trợ đã dùng và phần chưa xác minh. Chỉ đánh dấu đạt khi có bằng chứng làm được.

## Điểm nhớ sau lần tự thử

**Chuông phải kêu khi đúng lỗi xuất hiện.**

Đóng ví dụ rồi tự trả lời: Backend bỏ filter mà test kiểm 200 vẫn xanh; em sẽ thêm assertion nào để test phát hiện lỗi này?

Nếu vừa được gợi ý, dùng tình huống khác sau quãng học để kiểm tự nhớ. Tra [ví dụ và cách ôn](../08_MEMORY_AND_REVIEW.md) khi cần, không đọc cả thư viện trước chẩn đoán.

## Kết thúc buổi

Thống nhất phần đã thể hiện, hỗ trợ đã dùng, chỗ còn yếu và bước tiếp. Khi yêu cầu lưu, cập nhật [STATE](../STATE.md) và nối [nhật ký](../SESSION_LOG.md). Không tự tạo điểm hoặc commit/push từ lệnh “tiếp tục”.

[Danh sách ngày](README.md) · [Kế hoạch](../01_PLAN_30_DAYS.md)

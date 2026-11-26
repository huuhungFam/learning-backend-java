# Ngày 13 Test và debug có bằng chứng

## Mục tiêu

Tự viết test phát hiện lỗi thật và đọc được nguyên nhân failure.

## Mở đúng tài liệu hoặc source

- [CategoryIntegrationTest.java](../../../02-springboot-mybatis/backend/src/test/java/com/learning/mybatis/CategoryIntegrationTest.java)
- [OrderIntegrationTest.java](../../../02-springboot-mybatis/backend/src/test/java/com/learning/mybatis/OrderIntegrationTest.java)
- [ApiExceptionHandler.java](../../../02-springboot-mybatis/backend/src/main/java/com/learning/mybatis/common/ApiExceptionHandler.java)

## Thực hiện

1. Phân biệt unit/mock, MockMvc và integration DB qua test hiện có.
2. Viết một case lỗi của feature đã làm; Expected trước Actual.
3. Nếu thử làm sai logic để kiểm test, chốt dòng và cách khôi phục trước; không commit lỗi cố ý.

Dùng năm giờ lõi trong [workflow](../00_SETUP_AND_DAILY_WORKFLOW.md); phần hai giờ thêm dành cho biến thể và ôn, không bắt buộc mở chủ đề mới.
Gia sư hỏi từng câu và chờ. Bài sửa file/DB chỉ thực hiện khi phạm vi đã được chốt.

## Bằng chứng để qua bài

Một test tự viết và giải thích vì sao nó bắt được lỗi liên quan.

Ghi dự đoán trước khi chạy và Expected/Actual sau khi chạy. Phân biệt AI trực tiếp kiểm, người học cung cấp output và phần chưa xác minh. Không đánh dấu đạt chỉ vì đã đọc hoặc bị hết giờ.

## Điểm nhớ sau lần tự thử

**Chuông phải kêu khi đúng lỗi xuất hiện.**

Đóng ví dụ rồi tự trả lời: Test chỉ kiểm 200 có phát hiện quên filter không?

Nếu vừa được gợi ý, dùng tình huống khác sau quãng học để kiểm tự nhớ. Tra [ví dụ và cách ôn](../08_MEMORY_AND_REVIEW.md) khi cần, không đọc cả thư viện trước chẩn đoán.

## Kết thúc buổi

Thống nhất phần đã thể hiện, hỗ trợ đã dùng, chỗ còn yếu và bước tiếp. Khi yêu cầu lưu, cập nhật [STATE](../STATE.md) và nối [nhật ký](../SESSION_LOG.md). Không tự tạo điểm hoặc commit/push từ lệnh “tiếp tục”.

[Danh sách ngày](README.md) · [Kế hoạch](../01_PLAN_30_DAYS.md)

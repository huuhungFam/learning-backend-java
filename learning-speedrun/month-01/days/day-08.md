# Ngày 08 Spring DI MVC và validation

## Mục tiêu

Theo được việc Spring tạo object và chuyển HTTP JSON thành dữ liệu Java.

## Mở đúng tài liệu hoặc source

- [CategoryController.java](../../../02-springboot-mybatis/backend/src/main/java/com/learning/mybatis/category/CategoryController.java)
- [CategoryService.java](../../../02-springboot-mybatis/backend/src/main/java/com/learning/mybatis/category/CategoryService.java)
- [ApiExceptionHandler.java](../../../02-springboot-mybatis/backend/src/main/java/com/learning/mybatis/common/ApiExceptionHandler.java)

## Thực hiện

1. Phân biệt body JSON, query parameter sau dấu ? và path variable trong đường dẫn; theo cách DTO được kiểm dữ liệu đầu vào (validation).
2. Giải thích constructor injection, controller/service và đường xử lý lỗi.
3. Tự viết sơ đồ một request thành công và một request body sai, kiểm bằng test hoặc API.

Dùng năm giờ lõi trong [workflow](../00_SETUP_AND_DAILY_WORKFLOW.md); phần hai giờ thêm dành cho biến thể và ôn, không bắt buộc mở chủ đề mới.
Gia sư hỏi từng câu và chờ. Bài sửa file/DB chỉ thực hiện khi phạm vi đã được chốt.

## Bằng chứng để qua bài

Luồng input/output và lỗi 400 với request có đủ quyền.

Trước khi chạy, viết kết quả mong đợi (Expected). Sau khi chạy, ghi kết quả thực tế (Actual) rồi so sánh. Ghi rõ ai đã kiểm, hỗ trợ đã dùng và phần chưa xác minh. Chỉ đánh dấu đạt khi có bằng chứng làm được.

## Điểm nhớ sau lần tự thử

**DTO là phiếu dữ liệu, không phải bảng DB.**

Đóng ví dụ rồi tự trả lời: Gửi name trắng vào API tạo Category khi đã đủ quyền; hãy mô tả điểm chặn request trước khi SQL INSERT chạy.

Nếu vừa được gợi ý, dùng tình huống khác sau quãng học để kiểm tự nhớ. Tra [ví dụ và cách ôn](../08_MEMORY_AND_REVIEW.md) khi cần, không đọc cả thư viện trước chẩn đoán.

## Kết thúc buổi

Thống nhất phần đã thể hiện, hỗ trợ đã dùng, chỗ còn yếu và bước tiếp. Khi yêu cầu lưu, cập nhật [STATE](../STATE.md) và nối [nhật ký](../SESSION_LOG.md). Không tự tạo điểm hoặc commit/push từ lệnh “tiếp tục”.

[Danh sách ngày](README.md) · [Kế hoạch](../01_PLAN_30_DAYS.md)

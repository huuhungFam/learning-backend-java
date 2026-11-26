# Ngày 10 CRUD Category và test lỗi

## Mục tiêu

Tự kiểm thêm/đọc/sửa/ẩn Category, hiểu status và quyền đúng project.

## Mở đúng tài liệu hoặc source

- [CategoryService.java](../../../02-springboot-mybatis/backend/src/main/java/com/learning/mybatis/category/CategoryService.java)
- [CategoryIntegrationTest.java](../../../02-springboot-mybatis/backend/src/test/java/com/learning/mybatis/CategoryIntegrationTest.java)
- [05_API_PRACTICE_AND_TESTING.md](../../../02-springboot-mybatis/documents/05_API_PRACTICE_AND_TESTING.md)

## Thực hiện

1. Viết contract từ controller: input/output/status/quyền.
2. Tự làm CRUD trên dữ liệu bài học đã chốt, GET lại sau ghi và kiểm soft delete.
3. Đọc test rồi tự bổ sung một case đã chốt, giải thích assertion kiểm điều gì.

Dùng năm giờ lõi trong [workflow](../00_SETUP_AND_DAILY_WORKFLOW.md); phần hai giờ thêm dành cho biến thể và ôn, không bắt buộc mở chủ đề mới.
Gia sư hỏi từng câu và chờ. Bài sửa file/DB chỉ thực hiện khi phạm vi đã được chốt.

## Bằng chứng để qua bài

Expected/Actual CRUD và lỗi trùng tên/input/thiếu quyền.

Ghi dự đoán trước khi chạy và Expected/Actual sau khi chạy. Phân biệt AI trực tiếp kiểm, người học cung cấp output và phần chưa xác minh. Không đánh dấu đạt chỉ vì đã đọc hoặc bị hết giờ.

## Điểm nhớ sau lần tự thử

**Khỏi kệ chưa phải khỏi kho dữ liệu.**

Đóng ví dụ rồi tự trả lời: Category đã ẩn thì vì sao tên vẫn có thể bị trùng?

Nếu vừa được gợi ý, dùng tình huống khác sau quãng học để kiểm tự nhớ. Tra [ví dụ và cách ôn](../08_MEMORY_AND_REVIEW.md) khi cần, không đọc cả thư viện trước chẩn đoán.

## Kết thúc buổi

Thống nhất phần đã thể hiện, hỗ trợ đã dùng, chỗ còn yếu và bước tiếp. Khi yêu cầu lưu, cập nhật [STATE](../STATE.md) và nối [nhật ký](../SESSION_LOG.md). Không tự tạo điểm hoặc commit/push từ lệnh “tiếp tục”.

[Danh sách ngày](README.md) · [Kế hoạch](../01_PLAN_30_DAYS.md)

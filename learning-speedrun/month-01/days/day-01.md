# Ngày 01 Chẩn đoán và theo một request

## Mục tiêu

Biết điểm xuất phát và chạy được test Java 17; chưa cần hiểu toàn bộ project.

## Mở đúng tài liệu hoặc source

- [00_SETUP_AND_DAILY_WORKFLOW.md](../../../learning-speedrun/month-01/00_SETUP_AND_DAILY_WORKFLOW.md)
- [CategoryController.java](../../../02-springboot-mybatis/backend/src/main/java/com/learning/mybatis/category/CategoryController.java)
- [CategoryService.java](../../../02-springboot-mybatis/backend/src/main/java/com/learning/mybatis/category/CategoryService.java)

## Thực hiện

1. Trả lời 3–5 câu chẩn đoán, từng câu một, trước khi xem lời giải.
2. Chọn JDK 17, kiểm Maven version rồi chạy test mặc định; ghi lỗi thật nếu bị chặn.
3. Theo GET categories qua controller/service/mapper, tự vẽ input/output bằng lời.

Dùng năm giờ lõi trong [workflow](../00_SETUP_AND_DAILY_WORKFLOW.md); phần hai giờ thêm dành cho biến thể và ôn, không bắt buộc mở chủ đề mới.
Gia sư hỏi từng câu và chờ. Bài sửa file/DB chỉ thực hiện khi phạm vi đã được chốt.

## Bằng chứng để qua bài

Sơ đồ request và kết quả test hoặc blocker; mức chưa kiểm giữ là chưa đánh giá.

Ghi dự đoán trước khi chạy và Expected/Actual sau khi chạy. Phân biệt AI trực tiếp kiểm, người học cung cấp output và phần chưa xác minh. Không đánh dấu đạt chỉ vì đã đọc hoặc bị hết giờ.

## Điểm nhớ sau lần tự thử

**Controller nhận việc, Service quyết việc, Mapper gọi SQL.**

Đóng ví dụ rồi tự trả lời: Request bị chặn trước controller có nhất thiết chạy tới SQL không?

Nếu vừa được gợi ý, dùng tình huống khác sau quãng học để kiểm tự nhớ. Tra [ví dụ và cách ôn](../08_MEMORY_AND_REVIEW.md) khi cần, không đọc cả thư viện trước chẩn đoán.

## Kết thúc buổi

Thống nhất phần đã thể hiện, hỗ trợ đã dùng, chỗ còn yếu và bước tiếp. Khi yêu cầu lưu, cập nhật [STATE](../STATE.md) và nối [nhật ký](../SESSION_LOG.md). Không tự tạo điểm hoặc commit/push từ lệnh “tiếp tục”.

[Danh sách ngày](README.md) · [Kế hoạch](../01_PLAN_30_DAYS.md)

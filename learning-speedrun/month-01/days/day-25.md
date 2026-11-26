# Ngày 25 Thiết kế module Supplier tự làm

## Mục tiêu

Chốt yêu cầu, database và API trước khi viết nhiều file.

## Mở đúng tài liệu hoặc source

- [05_PROJECT_AND_PORTFOLIO.md](../../../learning-speedrun/month-01/05_PROJECT_AND_PORTFOLIO.md)
- [03_PROJECT_BUILD_ORDER.md](../../../02-springboot-mybatis/documents/03_PROJECT_BUILD_ORDER.md)

## Thực hiện

1. Chốt Supplier CRUD/search/page/quyền theo phạm vi lõi.
2. Vẽ schema, error contract và danh sách file/migration mới.
3. Viết Expected và test plan trước khi bắt đầu implementation; không nhờ AI dựng sẵn cả module.

Dùng năm giờ lõi trong [workflow](../00_SETUP_AND_DAILY_WORKFLOW.md); phần hai giờ thêm dành cho biến thể và ôn, không bắt buộc mở chủ đề mới.
Gia sư hỏi từng câu và chờ. Bài sửa file/DB chỉ thực hiện khi phạm vi đã được chốt.

## Bằng chứng để qua bài

Đặc tả đủ để review, không tính là đã có feature.

Ghi dự đoán trước khi chạy và Expected/Actual sau khi chạy. Phân biệt AI trực tiếp kiểm, người học cung cấp output và phần chưa xác minh. Không đánh dấu đạt chỉ vì đã đọc hoặc bị hết giờ.

## Điểm nhớ sau lần tự thử

**Viết rõ việc cần đúng trước khi viết cách làm.**

Đóng ví dụ rồi tự trả lời: Mã Supplier duy nhất thì chặn trùng ở những lớp nào?

Nếu vừa được gợi ý, dùng tình huống khác sau quãng học để kiểm tự nhớ. Tra [ví dụ và cách ôn](../08_MEMORY_AND_REVIEW.md) khi cần, không đọc cả thư viện trước chẩn đoán.

## Kết thúc buổi

Thống nhất phần đã thể hiện, hỗ trợ đã dùng, chỗ còn yếu và bước tiếp. Khi yêu cầu lưu, cập nhật [STATE](../STATE.md) và nối [nhật ký](../SESSION_LOG.md). Không tự tạo điểm hoặc commit/push từ lệnh “tiếp tục”.

[Danh sách ngày](README.md) · [Kế hoạch](../01_PLAN_30_DAYS.md)

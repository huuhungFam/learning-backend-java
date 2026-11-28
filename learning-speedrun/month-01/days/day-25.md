# Ngày 25 Thiết kế module Supplier tự làm

## Mục tiêu

Chốt yêu cầu, database và API trước khi viết nhiều file.

## Mở đúng tài liệu hoặc source

- [05_PROJECT_AND_PORTFOLIO.md](../../../learning-speedrun/month-01/05_PROJECT_AND_PORTFOLIO.md)
- [03_PROJECT_BUILD_ORDER.md](../../../02-springboot-mybatis/documents/03_PROJECT_BUILD_ORDER.md)

## Thực hiện

1. Chốt Supplier CRUD/search/page/quyền theo phạm vi lõi.
2. Vẽ cấu trúc bảng (schema), chốt response cho từng lỗi và danh sách file/migration mới.
3. Viết Expected/test plan rồi tự làm trọn luồng tạo Supplier -> GET theo ID nếu thiết kế đã được chốt; không nhờ AI dựng sẵn cả module.

Dùng năm giờ lõi trong [workflow](../00_SETUP_AND_DAILY_WORKFLOW.md); phần hai giờ thêm dành cho biến thể và ôn, không bắt buộc mở chủ đề mới.
Gia sư hỏi từng câu và chờ. Bài sửa file/DB chỉ thực hiện khi phạm vi đã được chốt.

## Bằng chứng để qua bài

Đặc tả đủ để review; nếu đã code, nộp bằng chứng create -> GET. Đặc tả hoặc khung file riêng không tính là feature hoàn chỉnh.

Trước khi chạy, viết kết quả mong đợi (Expected). Sau khi chạy, ghi kết quả thực tế (Actual) rồi so sánh. Ghi rõ ai đã kiểm, hỗ trợ đã dùng và phần chưa xác minh. Chỉ đánh dấu đạt khi có bằng chứng làm được.

## Điểm nhớ sau lần tự thử

**Viết rõ việc cần đúng trước khi viết cách làm.**

Đóng ví dụ rồi tự trả lời: Đặc tả Supplier yêu cầu mã duy nhất; hãy giải thích nơi cần bảo đảm điều đó khi hai request cùng tạo một mã.

Nếu vừa được gợi ý, dùng tình huống khác sau quãng học để kiểm tự nhớ. Tra [ví dụ và cách ôn](../08_MEMORY_AND_REVIEW.md) khi cần, không đọc cả thư viện trước chẩn đoán.

## Kết thúc buổi

Thống nhất phần đã thể hiện, hỗ trợ đã dùng, chỗ còn yếu và bước tiếp. Khi yêu cầu lưu, cập nhật [STATE](../STATE.md) và nối [nhật ký](../SESSION_LOG.md). Không tự tạo điểm hoặc commit/push từ lệnh “tiếp tục”.

[Danh sách ngày](README.md) · [Kế hoạch](../01_PLAN_30_DAYS.md)

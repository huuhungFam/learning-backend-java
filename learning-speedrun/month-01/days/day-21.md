# Ngày 21 Kiểm mốc auth DB mạng và JPA

## Mục tiêu

Kiểm tra độc lập những phần đã học và chốt điểm yếu trước project tự làm.

## Mở đúng tài liệu hoặc source

- [02_SKILL_MAP_AND_GATES.md](../../../learning-speedrun/month-01/02_SKILL_MAP_AND_GATES.md)
- [03_DATABASE_LABS.md](../../../learning-speedrun/month-01/03_DATABASE_LABS.md)
- [04_NETWORK_LABS.md](../../../learning-speedrun/month-01/04_NETWORK_LABS.md)

## Thực hiện

1. Giải thích một tình huống auth/ownership và một rollback mới.
2. Tự viết query và chọn bước debug một lỗi mạng từ bằng chứng.
3. Theo CRUD JPA không nhìn sơ đồ; ghi kỹ năng đạt/chưa đạt và bài bù.

Dùng năm giờ lõi trong [workflow](../00_SETUP_AND_DAILY_WORKFLOW.md); phần hai giờ thêm dành cho biến thể và ôn, không bắt buộc mở chủ đề mới.
Gia sư hỏi từng câu và chờ. Bài sửa file/DB chỉ thực hiện khi phạm vi đã được chốt.

## Bằng chứng để qua bài

Bằng chứng mốc 21, không gộp điểm để che SQL/Java yếu.

Trước khi chạy, viết kết quả mong đợi (Expected). Sau khi chạy, ghi kết quả thực tế (Actual) rồi so sánh. Ghi rõ ai đã kiểm, hỗ trợ đã dùng và phần chưa xác minh. Chỉ đánh dấu đạt khi có bằng chứng làm được.

## Điểm nhớ sau lần tự thử

**Hỏi tình huống mới để kiểm điều đã hiểu.**

Đóng ví dụ rồi tự trả lời: Test H2 đã xanh nhưng PostgreSQL IT chưa chạy; em sẽ ghi phần kiểm chứng lock trong báo cáo thế nào?

Nếu vừa được gợi ý, dùng tình huống khác sau quãng học để kiểm tự nhớ. Tra [ví dụ và cách ôn](../08_MEMORY_AND_REVIEW.md) khi cần, không đọc cả thư viện trước chẩn đoán.

## Kết thúc buổi

Thống nhất phần đã thể hiện, hỗ trợ đã dùng, chỗ còn yếu và bước tiếp. Khi yêu cầu lưu, cập nhật [STATE](../STATE.md) và nối [nhật ký](../SESSION_LOG.md). Không tự tạo điểm hoặc commit/push từ lệnh “tiếp tục”.

[Danh sách ngày](README.md) · [Kế hoạch](../01_PLAN_30_DAYS.md)

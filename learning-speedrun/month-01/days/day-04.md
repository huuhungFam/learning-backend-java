# Ngày 04 SQL JOIN NULL và tổng hợp

## Mục tiêu

Tự viết query và tính trước kết quả thay vì học thuộc câu SELECT.

## Mở đúng tài liệu hoặc source

- [03_DATABASE_LABS.md](../../../learning-speedrun/month-01/03_DATABASE_LABS.md)
- [sql-lab-fixture.sql](../../../learning-speedrun/month-01/assets/sql-lab-fixture.sql)

## Thực hiện

1. Chốt phiên DB học riêng: dùng cách H2 shell trong DB lab nếu chưa có Docker, hoặc PostgreSQL khi đã sẵn sàng; nạp fixture và giữ cùng phiên.
2. Làm DB01 bài 1, 3 và 4: JOIN/LEFT JOIN, WHERE, đếm theo nhóm và giữ người có 0 đơn; các bài còn lại được phân sang ngày 11/19 hoặc mở rộng.
3. So Expected/Actual, tìm trường hợp COUNT bị nhân do JOIN nhiều item.

Dùng năm giờ lõi trong [workflow](../00_SETUP_AND_DAILY_WORKFLOW.md); phần hai giờ thêm dành cho biến thể và ôn, không bắt buộc mở chủ đề mới.
Gia sư hỏi từng câu và chờ. Bài sửa file/DB chỉ thực hiện khi phạm vi đã được chốt.

## Bằng chứng để qua bài

Query và output có xử lý dòng 0 kết quả/NULL, ghi DB thực sự đã dùng.

Trước khi chạy, viết kết quả mong đợi (Expected). Sau khi chạy, ghi kết quả thực tế (Actual) rồi so sánh. Ghi rõ ai đã kiểm, hỗ trợ đã dùng và phần chưa xác minh. Chỉ đánh dấu đạt khi có bằng chứng làm được.

## Điểm nhớ sau lần tự thử

**Giữ mọi khách rồi mới tính đúng đơn cần đếm.**

Đóng ví dụ rồi tự trả lời: An chưa có đơn; hãy giải thích vì sao lọc DELIVERED ở WHERE sau LEFT JOIN có thể làm An biến mất khỏi kết quả.

Nếu vừa được gợi ý, dùng tình huống khác sau quãng học để kiểm tự nhớ. Tra [ví dụ và cách ôn](../08_MEMORY_AND_REVIEW.md) khi cần, không đọc cả thư viện trước chẩn đoán.

## Kết thúc buổi

Thống nhất phần đã thể hiện, hỗ trợ đã dùng, chỗ còn yếu và bước tiếp. Khi yêu cầu lưu, cập nhật [STATE](../STATE.md) và nối [nhật ký](../SESSION_LOG.md). Không tự tạo điểm hoặc commit/push từ lệnh “tiếp tục”.

[Danh sách ngày](README.md) · [Kế hoạch](../01_PLAN_30_DAYS.md)

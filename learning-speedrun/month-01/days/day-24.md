# Ngày 24 Migration và kiểm database thật

## Mục tiêu

Biết nâng schema có lịch sử, tái hiện từ DB mới và ghi rõ phần PostgreSQL đã kiểm.

## Mở đúng tài liệu hoặc source

- [V1__create_categories.sql](../../../02-springboot-mybatis/backend/src/main/resources/db/migration/V1__create_categories.sql)
- [V2__add_sales_schema.sql](../../../02-springboot-mybatis/backend/src/main/resources/db/migration/V2__add_sales_schema.sql)
- [PostgresSalesIT.java](../../../02-springboot-mybatis/backend/src/test/java/com/learning/mybatis/PostgresSalesIT.java)
- [03_DATABASE_LABS.md](../../../learning-speedrun/month-01/03_DATABASE_LABS.md)

## Thực hiện

1. Thiết kế migration mới cho bài đã chốt, không chỉnh migration đã áp dụng.
2. Kiểm schema/constraint và so query với index đang có trong DB học.
3. Nếu Docker sẵn sàng chạy PostgreSQL IT; nếu chưa, ghi lý do chưa chạy được và phần lock/plan PostgreSQL chưa xác minh.

Dùng năm giờ lõi trong [workflow](../00_SETUP_AND_DAILY_WORKFLOW.md); phần hai giờ thêm dành cho biến thể và ôn, không bắt buộc mở chủ đề mới.
Gia sư hỏi từng câu và chờ. Bài sửa file/DB chỉ thực hiện khi phạm vi đã được chốt.

## Bằng chứng để qua bài

Kế hoạch migration và bằng chứng DB, phần chưa xác minh tách riêng.

Trước khi chạy, viết kết quả mong đợi (Expected). Sau khi chạy, ghi kết quả thực tế (Actual) rồi so sánh. Ghi rõ ai đã kiểm, hỗ trợ đã dùng và phần chưa xác minh. Chỉ đánh dấu đạt khi có bằng chứng làm được.

## Điểm nhớ sau lần tự thử

**Lịch sử schema giống lịch sử commit: thay đổi mới có bước mới.**

Đóng ví dụ rồi tự trả lời: V1 đã được áp dụng ở máy khác, giờ cần thêm một cột; em sẽ ghi thay đổi schema thành bước nào?

Nếu vừa được gợi ý, dùng tình huống khác sau quãng học để kiểm tự nhớ. Tra [ví dụ và cách ôn](../08_MEMORY_AND_REVIEW.md) khi cần, không đọc cả thư viện trước chẩn đoán.

## Kết thúc buổi

Thống nhất phần đã thể hiện, hỗ trợ đã dùng, chỗ còn yếu và bước tiếp. Khi yêu cầu lưu, cập nhật [STATE](../STATE.md) và nối [nhật ký](../SESSION_LOG.md). Không tự tạo điểm hoặc commit/push từ lệnh “tiếp tục”.

[Danh sách ngày](README.md) · [Kế hoạch](../01_PLAN_30_DAYS.md)

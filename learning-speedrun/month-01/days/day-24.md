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
3. Nếu Docker sẵn sàng chạy PostgreSQL IT; nếu chưa, ghi blocker và không báo đã kiểm lock/plan thật.

Dùng năm giờ lõi trong [workflow](../00_SETUP_AND_DAILY_WORKFLOW.md); phần hai giờ thêm dành cho biến thể và ôn, không bắt buộc mở chủ đề mới.
Gia sư hỏi từng câu và chờ. Bài sửa file/DB chỉ thực hiện khi phạm vi đã được chốt.

## Bằng chứng để qua bài

Kế hoạch migration và bằng chứng DB, phần chưa xác minh tách riêng.

Ghi dự đoán trước khi chạy và Expected/Actual sau khi chạy. Phân biệt AI trực tiếp kiểm, người học cung cấp output và phần chưa xác minh. Không đánh dấu đạt chỉ vì đã đọc hoặc bị hết giờ.

## Điểm nhớ sau lần tự thử

**Lịch sử schema giống lịch sử commit: thay đổi mới có bước mới.**

Đóng ví dụ rồi tự trả lời: Sửa V1 đã chạy ở máy khác có thể gây rắc rối gì?

Nếu vừa được gợi ý, dùng tình huống khác sau quãng học để kiểm tự nhớ. Tra [ví dụ và cách ôn](../08_MEMORY_AND_REVIEW.md) khi cần, không đọc cả thư viện trước chẩn đoán.

## Kết thúc buổi

Thống nhất phần đã thể hiện, hỗ trợ đã dùng, chỗ còn yếu và bước tiếp. Khi yêu cầu lưu, cập nhật [STATE](../STATE.md) và nối [nhật ký](../SESSION_LOG.md). Không tự tạo điểm hoặc commit/push từ lệnh “tiếp tục”.

[Danh sách ngày](README.md) · [Kế hoạch](../01_PLAN_30_DAYS.md)

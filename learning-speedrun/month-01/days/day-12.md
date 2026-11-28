# Ngày 12 Index và đọc EXPLAIN

## Mục tiêu

Biết chọn index từ query và đo thay vì kết luận theo cảm giác.

## Mở đúng tài liệu hoặc source

- [V2__add_sales_schema.sql](../../../02-springboot-mybatis/backend/src/main/resources/db/migration/V2__add_sales_schema.sql)
- [OrderMapper.xml](../../../02-springboot-mybatis/backend/src/main/resources/mapper/OrderMapper.xml)
- [03_DATABASE_LABS.md](../../../learning-speedrun/month-01/03_DATABASE_LABS.md)

## Thực hiện

1. Làm DB03 trên một query đã chọn, xem index hiện có trước khi thêm.
2. Đọc kế hoạch thực hiện SELECT (plan): phân biệt số dòng/cost ước lượng với số dòng/thời gian thực khi dùng EXPLAIN ANALYZE.
3. Giải thích vì sao bảng nhỏ có index vẫn có thể Seq Scan; ghi nếu chưa có PostgreSQL thật.

Dùng năm giờ lõi trong [workflow](../00_SETUP_AND_DAILY_WORKFLOW.md); phần hai giờ thêm dành cho biến thể và ôn, không bắt buộc mở chủ đề mới.
Gia sư hỏi từng câu và chờ. Bài sửa file/DB chỉ thực hiện khi phạm vi đã được chốt.

## Bằng chứng để qua bài

Query, giả thuyết index và plan/bằng chứng hoặc phần chưa xác minh.

Trước khi chạy, viết kết quả mong đợi (Expected). Sau khi chạy, ghi kết quả thực tế (Actual) rồi so sánh. Ghi rõ ai đã kiểm, hỗ trợ đã dùng và phần chưa xác minh. Chỉ đánh dấu đạt khi có bằng chứng làm được.

## Điểm nhớ sau lần tự thử

**Có mục lục không bắt người đọc luôn dùng mục lục.**

Đóng ví dụ rồi tự trả lời: Bảng tám dòng đã có index nhưng plan dùng Seq Scan; em cần thêm bằng chứng gì trước khi đề nghị bỏ index?

Nếu vừa được gợi ý, dùng tình huống khác sau quãng học để kiểm tự nhớ. Tra [ví dụ và cách ôn](../08_MEMORY_AND_REVIEW.md) khi cần, không đọc cả thư viện trước chẩn đoán.

## Kết thúc buổi

Thống nhất phần đã thể hiện, hỗ trợ đã dùng, chỗ còn yếu và bước tiếp. Khi yêu cầu lưu, cập nhật [STATE](../STATE.md) và nối [nhật ký](../SESSION_LOG.md). Không tự tạo điểm hoặc commit/push từ lệnh “tiếp tục”.

[Danh sách ngày](README.md) · [Kế hoạch](../01_PLAN_30_DAYS.md)

# Ngày 12 Index và đọc EXPLAIN

## Mục tiêu

Biết chọn index từ query và đo thay vì kết luận theo cảm giác.

## Mở đúng tài liệu hoặc source

- [V2__add_sales_schema.sql](../../../02-springboot-mybatis/backend/src/main/resources/db/migration/V2__add_sales_schema.sql)
- [OrderMapper.xml](../../../02-springboot-mybatis/backend/src/main/resources/mapper/OrderMapper.xml)
- [03_DATABASE_LABS.md](../../../learning-speedrun/month-01/03_DATABASE_LABS.md)

## Thực hiện

1. Làm DB03 trên một query đã chọn, xem index hiện có trước khi thêm.
2. Đọc plan SELECT, phân biệt rows/cost ước lượng với đo thực khi dùng ANALYZE.
3. Giải thích vì sao bảng nhỏ có index vẫn có thể Seq Scan; ghi nếu chưa có PostgreSQL thật.

Dùng năm giờ lõi trong [workflow](../00_SETUP_AND_DAILY_WORKFLOW.md); phần hai giờ thêm dành cho biến thể và ôn, không bắt buộc mở chủ đề mới.
Gia sư hỏi từng câu và chờ. Bài sửa file/DB chỉ thực hiện khi phạm vi đã được chốt.

## Bằng chứng để qua bài

Query, giả thuyết index và plan/bằng chứng hoặc phần chưa xác minh.

Ghi dự đoán trước khi chạy và Expected/Actual sau khi chạy. Phân biệt AI trực tiếp kiểm, người học cung cấp output và phần chưa xác minh. Không đánh dấu đạt chỉ vì đã đọc hoặc bị hết giờ.

## Điểm nhớ sau lần tự thử

**Có mục lục không bắt người đọc luôn dùng mục lục.**

Đóng ví dụ rồi tự trả lời: Một lần Seq Scan có chứng minh index vô dụng không?

Nếu vừa được gợi ý, dùng tình huống khác sau quãng học để kiểm tự nhớ. Tra [ví dụ và cách ôn](../08_MEMORY_AND_REVIEW.md) khi cần, không đọc cả thư viện trước chẩn đoán.

## Kết thúc buổi

Thống nhất phần đã thể hiện, hỗ trợ đã dùng, chỗ còn yếu và bước tiếp. Khi yêu cầu lưu, cập nhật [STATE](../STATE.md) và nối [nhật ký](../SESSION_LOG.md). Không tự tạo điểm hoặc commit/push từ lệnh “tiếp tục”.

[Danh sách ngày](README.md) · [Kế hoạch](../01_PLAN_30_DAYS.md)

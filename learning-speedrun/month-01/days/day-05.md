# Ngày 05 Thiết kế bảng và ràng buộc

## Mục tiêu

Vẽ được quan hệ, chọn PK/FK/UNIQUE/CHECK và tránh lặp dữ liệu gây khó cập nhật.

## Mở đúng tài liệu hoặc source

- [V2__add_sales_schema.sql](../../../02-springboot-mybatis/backend/src/main/resources/db/migration/V2__add_sales_schema.sql)
- [03_DATABASE_LABS.md](../../../learning-speedrun/month-01/03_DATABASE_LABS.md)

## Thực hiện

1. Vẽ User-Customer-Order-Detail-Product từ schema thật, nêu cardinality.
2. Thiết kế Supplier trên giấy trước khi code; phân biệt khóa kỹ thuật với mã nghiệp vụ duy nhất.
3. Thử constraint trong bảng lab đã chốt: FK thiếu, giá âm, quantity=0; ghi hành vi lỗi/rollback.

Dùng năm giờ lõi trong [workflow](../00_SETUP_AND_DAILY_WORKFLOW.md); phần hai giờ thêm dành cho biến thể và ôn, không bắt buộc mở chủ đề mới.
Gia sư hỏi từng câu và chờ. Bài sửa file/DB chỉ thực hiện khi phạm vi đã được chốt.

## Bằng chứng để qua bài

ERD, lý do tách bảng và bảng lỗi constraint có output thực.

Ghi dự đoán trước khi chạy và Expected/Actual sau khi chạy. Phân biệt AI trực tiếp kiểm, người học cung cấp output và phần chưa xác minh. Không đánh dấu đạt chỉ vì đã đọc hoặc bị hết giờ.

## Điểm nhớ sau lần tự thử

**Soát phiếu khác ràng buộc sổ kho.**

Đóng ví dụ rồi tự trả lời: API đã validate thì vì sao database vẫn cần UNIQUE?

Nếu vừa được gợi ý, dùng tình huống khác sau quãng học để kiểm tự nhớ. Tra [ví dụ và cách ôn](../08_MEMORY_AND_REVIEW.md) khi cần, không đọc cả thư viện trước chẩn đoán.

## Kết thúc buổi

Thống nhất phần đã thể hiện, hỗ trợ đã dùng, chỗ còn yếu và bước tiếp. Khi yêu cầu lưu, cập nhật [STATE](../STATE.md) và nối [nhật ký](../SESSION_LOG.md). Không tự tạo điểm hoặc commit/push từ lệnh “tiếp tục”.

[Danh sách ngày](README.md) · [Kế hoạch](../01_PLAN_30_DAYS.md)

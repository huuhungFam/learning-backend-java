# Ngày 05 Thiết kế bảng và ràng buộc

## Mục tiêu

Vẽ được quan hệ, chọn PK/FK/UNIQUE/CHECK và tránh lặp dữ liệu gây khó cập nhật.

## Mở đúng tài liệu hoặc source

- [V2__add_sales_schema.sql](../../../02-springboot-mybatis/backend/src/main/resources/db/migration/V2__add_sales_schema.sql)
- [03_DATABASE_LABS.md](../../../learning-speedrun/month-01/03_DATABASE_LABS.md)

## Thực hiện

1. Vẽ sơ đồ bảng và quan hệ User-Customer-Order-Detail-Product từ schema thật; nêu quan hệ một-một hoặc một-nhiều và bên nào được phép thiếu.
2. Thiết kế Supplier trên giấy trước khi code; phân biệt khóa kỹ thuật với mã nghiệp vụ duy nhất.
3. Thử ràng buộc DB (constraint) trong bảng lab đã chốt: FK thiếu, giá âm, quantity=0; ghi hành vi lỗi/rollback.

Dùng năm giờ lõi trong [workflow](../00_SETUP_AND_DAILY_WORKFLOW.md); phần hai giờ thêm dành cho biến thể và ôn, không bắt buộc mở chủ đề mới.
Gia sư hỏi từng câu và chờ. Bài sửa file/DB chỉ thực hiện khi phạm vi đã được chốt.

## Bằng chứng để qua bài

ERD, lý do tách bảng và bảng lỗi constraint có output thực.

Trước khi chạy, viết kết quả mong đợi (Expected). Sau khi chạy, ghi kết quả thực tế (Actual) rồi so sánh. Ghi rõ ai đã kiểm, hỗ trợ đã dùng và phần chưa xác minh. Chỉ đánh dấu đạt khi có bằng chứng làm được.

## Điểm nhớ sau lần tự thử

**Soát phiếu khác ràng buộc sổ kho.**

Đóng ví dụ rồi tự trả lời: Hai request đồng thời cùng tạo mã Supplier SUP-01; hãy nêu rủi ro nếu chỉ kiểm mã trùng trong Java trước INSERT.

Nếu vừa được gợi ý, dùng tình huống khác sau quãng học để kiểm tự nhớ. Tra [ví dụ và cách ôn](../08_MEMORY_AND_REVIEW.md) khi cần, không đọc cả thư viện trước chẩn đoán.

## Kết thúc buổi

Thống nhất phần đã thể hiện, hỗ trợ đã dùng, chỗ còn yếu và bước tiếp. Khi yêu cầu lưu, cập nhật [STATE](../STATE.md) và nối [nhật ký](../SESSION_LOG.md). Không tự tạo điểm hoặc commit/push từ lệnh “tiếp tục”.

[Danh sách ngày](README.md) · [Kế hoạch](../01_PLAN_30_DAYS.md)

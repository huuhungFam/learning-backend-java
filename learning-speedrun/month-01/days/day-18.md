# Ngày 18 Transaction isolation và lock

## Mục tiêu

Phân biệt một lượt ghi nhất quán với phối hợp hai request đồng thời.

## Mở đúng tài liệu hoặc source

- [OrderService.java](../../../02-springboot-mybatis/backend/src/main/java/com/learning/mybatis/order/OrderService.java)
- [ProductMapper.xml](../../../02-springboot-mybatis/backend/src/main/resources/mapper/ProductMapper.xml)
- [PostgresSalesIT.java](../../../02-springboot-mybatis/backend/src/test/java/com/learning/mybatis/PostgresSalesIT.java)
- [03_DATABASE_LABS.md](../../../learning-speedrun/month-01/03_DATABASE_LABS.md)

## Thực hiện

1. Làm DB04: dự đoán lỗi ở mặt hàng sau và kiểm rollback kho/đơn/detail.
2. Vẽ hai phiên mua hàng cuối; theo thứ tự khóa và ranh giới transaction.
3. Nếu Docker sẵn sàng, chốt chạy verify -Ppostgres-it; nếu không, ghi rõ chỉ kiểm H2/lý luận.

Dùng năm giờ lõi trong [workflow](../00_SETUP_AND_DAILY_WORKFLOW.md); phần hai giờ thêm dành cho biến thể và ôn, không bắt buộc mở chủ đề mới.
Gia sư hỏi từng câu và chờ. Bài sửa file/DB chỉ thực hiện khi phạm vi đã được chốt.

## Bằng chứng để qua bài

Bằng chứng rollback và giới hạn kiểm concurrency PostgreSQL.

Trước khi chạy, viết kết quả mong đợi (Expected). Sau khi chạy, ghi kết quả thực tế (Actual) rồi so sánh. Ghi rõ ai đã kiểm, hỗ trợ đã dùng và phần chưa xác minh. Chỉ đánh dấu đạt khi có bằng chứng làm được.

## Điểm nhớ sau lần tự thử

**Transaction chốt một lượt; lock phối hợp nhiều lượt.**

Đóng ví dụ rồi tự trả lời: Kho còn một món, hai request cùng đọc thấy 1 trước khi trừ; hãy giải thích rủi ro còn lại nếu chỉ thêm transaction mà không phối hợp đọc/ghi.

Nếu vừa được gợi ý, dùng tình huống khác sau quãng học để kiểm tự nhớ. Tra [ví dụ và cách ôn](../08_MEMORY_AND_REVIEW.md) khi cần, không đọc cả thư viện trước chẩn đoán.

## Kết thúc buổi

Thống nhất phần đã thể hiện, hỗ trợ đã dùng, chỗ còn yếu và bước tiếp. Khi yêu cầu lưu, cập nhật [STATE](../STATE.md) và nối [nhật ký](../SESSION_LOG.md). Không tự tạo điểm hoặc commit/push từ lệnh “tiếp tục”.

[Danh sách ngày](README.md) · [Kế hoạch](../01_PLAN_30_DAYS.md)

# Ngày 19 Trạng thái đơn và báo cáo SQL

## Mục tiêu

Tự tính kho sau hủy/khôi phục và hiểu chính xác report đang đo gì.

## Mở đúng tài liệu hoặc source

- [OrderStatus.java](../../../02-springboot-mybatis/backend/src/main/java/com/learning/mybatis/order/OrderStatus.java)
- [OrderService.java](../../../02-springboot-mybatis/backend/src/main/java/com/learning/mybatis/order/OrderService.java)
- [ReportMapper.xml](../../../02-springboot-mybatis/backend/src/main/resources/mapper/ReportMapper.xml)
- [ReportService.java](../../../02-springboot-mybatis/backend/src/main/java/com/learning/mybatis/report/ReportService.java)
- [DB01 bài 5–6](../03_DATABASE_LABS.md#bài-db01-query-có-ý-nghĩa)

## Thực hiện

1. Vẽ sơ đồ chuyển trạng thái đơn (state machine), kiểm bước chuyển không hợp lệ và hủy lặp.
2. Làm DB01 bài 5, tính tổng tiền trên dữ liệu nhỏ rồi đối chiếu report theo status DELIVERED, created_at UTC và ranh giới ngày.
3. Đối chiếu GROUP BY/SUM và snapshot, không gọi đó là tiền đã thanh toán; làm bài 6 HAVING nếu phần lõi đã rõ, nếu chưa thì ghi lại để ôn bổ sung.

Dùng năm giờ lõi trong [workflow](../00_SETUP_AND_DAILY_WORKFLOW.md); phần hai giờ thêm dành cho biến thể và ôn, không bắt buộc mở chủ đề mới.
Gia sư hỏi từng câu và chờ. Bài sửa file/DB chỉ thực hiện khi phạm vi đã được chốt.

## Bằng chứng để qua bài

Bảng trạng thái, tồn kho và một kết quả report tính tay/Actual.

Trước khi chạy, viết kết quả mong đợi (Expected). Sau khi chạy, ghi kết quả thực tế (Actual) rồi so sánh. Ghi rõ ai đã kiểm, hỗ trợ đã dùng và phần chưa xác minh. Chỉ đánh dấu đạt khi có bằng chứng làm được.

## Điểm nhớ sau lần tự thử

**Hủy lặp không hoàn kho lặp.**

Đóng ví dụ rồi tự trả lời: Đơn tạo ngày 1 và giao ngày 3; hãy giải thích report hiện tại xếp đơn vào ngày nào.

Nếu vừa được gợi ý, dùng tình huống khác sau quãng học để kiểm tự nhớ. Tra [ví dụ và cách ôn](../08_MEMORY_AND_REVIEW.md) khi cần, không đọc cả thư viện trước chẩn đoán.

## Kết thúc buổi

Thống nhất phần đã thể hiện, hỗ trợ đã dùng, chỗ còn yếu và bước tiếp. Khi yêu cầu lưu, cập nhật [STATE](../STATE.md) và nối [nhật ký](../SESSION_LOG.md). Không tự tạo điểm hoặc commit/push từ lệnh “tiếp tục”.

[Danh sách ngày](README.md) · [Kế hoạch](../01_PLAN_30_DAYS.md)

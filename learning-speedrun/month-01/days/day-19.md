# Ngày 19 Trạng thái đơn và báo cáo SQL

## Mục tiêu

Tự tính kho sau hủy/khôi phục và hiểu chính xác report đang đo gì.

## Mở đúng tài liệu hoặc source

- [OrderStatus.java](../../../02-springboot-mybatis/backend/src/main/java/com/learning/mybatis/order/OrderStatus.java)
- [OrderService.java](../../../02-springboot-mybatis/backend/src/main/java/com/learning/mybatis/order/OrderService.java)
- [ReportMapper.xml](../../../02-springboot-mybatis/backend/src/main/resources/mapper/ReportMapper.xml)
- [ReportService.java](../../../02-springboot-mybatis/backend/src/main/java/com/learning/mybatis/report/ReportService.java)

## Thực hiện

1. Vẽ state machine, kiểm transition sai và hủy lặp.
2. Tính report trên dữ liệu nhỏ; theo status DELIVERED, created_at UTC và ranh giới ngày.
3. Đối chiếu GROUP BY/SUM và snapshot, không gọi đó là tiền đã thanh toán.

Dùng năm giờ lõi trong [workflow](../00_SETUP_AND_DAILY_WORKFLOW.md); phần hai giờ thêm dành cho biến thể và ôn, không bắt buộc mở chủ đề mới.
Gia sư hỏi từng câu và chờ. Bài sửa file/DB chỉ thực hiện khi phạm vi đã được chốt.

## Bằng chứng để qua bài

Bảng trạng thái, tồn kho và một kết quả report tính tay/Actual.

Ghi dự đoán trước khi chạy và Expected/Actual sau khi chạy. Phân biệt AI trực tiếp kiểm, người học cung cấp output và phần chưa xác minh. Không đánh dấu đạt chỉ vì đã đọc hoặc bị hết giờ.

## Điểm nhớ sau lần tự thử

**Hủy lặp không hoàn kho lặp.**

Đóng ví dụ rồi tự trả lời: Đơn tạo ngày 1 giao ngày 3 được query hiện tại nhóm theo ngày nào?

Nếu vừa được gợi ý, dùng tình huống khác sau quãng học để kiểm tự nhớ. Tra [ví dụ và cách ôn](../08_MEMORY_AND_REVIEW.md) khi cần, không đọc cả thư viện trước chẩn đoán.

## Kết thúc buổi

Thống nhất phần đã thể hiện, hỗ trợ đã dùng, chỗ còn yếu và bước tiếp. Khi yêu cầu lưu, cập nhật [STATE](../STATE.md) và nối [nhật ký](../SESSION_LOG.md). Không tự tạo điểm hoặc commit/push từ lệnh “tiếp tục”.

[Danh sách ngày](README.md) · [Kế hoạch](../01_PLAN_30_DAYS.md)

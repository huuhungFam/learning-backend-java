# Ngày 17 Đơn hàng tiền và snapshot

## Mục tiêu

Theo một đơn nhiều mặt hàng, hiểu giá lúc mua và cách tính tiền.

## Mở đúng tài liệu hoặc source

- [OrderService.java](../../../02-springboot-mybatis/backend/src/main/java/com/learning/mybatis/order/OrderService.java)
- [OrderRequest.java](../../../02-springboot-mybatis/backend/src/main/java/com/learning/mybatis/order/OrderRequest.java)
- [OrderIntegrationTest.java](../../../02-springboot-mybatis/backend/src/test/java/com/learning/mybatis/OrderIntegrationTest.java)

## Thực hiện

1. Kiểm List/Map/Set, enum và BigDecimal trước khi theo create.
2. Tự tính tổng với giá snapshot và số lượng, không nhận giá từ client.
3. Đổi giá Product trong tình huống bài đã chốt rồi kiểm đơn cũ, giải thích dữ liệu lịch sử.

Dùng năm giờ lõi trong [workflow](../00_SETUP_AND_DAILY_WORKFLOW.md); phần hai giờ thêm dành cho biến thể và ôn, không bắt buộc mở chủ đề mới.
Gia sư hỏi từng câu và chờ. Bài sửa file/DB chỉ thực hiện khi phạm vi đã được chốt.

## Bằng chứng để qua bài

Tính tay/Actual tổng đơn và test snapshot.

Trước khi chạy, viết kết quả mong đợi (Expected). Sau khi chạy, ghi kết quả thực tế (Actual) rồi so sánh. Ghi rõ ai đã kiểm, hỗ trợ đã dùng và phần chưa xác minh. Chỉ đánh dấu đạt khi có bằng chứng làm được.

## Điểm nhớ sau lần tự thử

**Đơn cũ giữ ảnh chụp lúc mua.**

Đóng ví dụ rồi tự trả lời: Đặt hai cuốn sổ giá 8.00 rồi Product đổi giá thành 9.00; hãy giải thích đơn cũ phải lấy giá từ đâu khi tính tổng.

Nếu vừa được gợi ý, dùng tình huống khác sau quãng học để kiểm tự nhớ. Tra [ví dụ và cách ôn](../08_MEMORY_AND_REVIEW.md) khi cần, không đọc cả thư viện trước chẩn đoán.

## Kết thúc buổi

Thống nhất phần đã thể hiện, hỗ trợ đã dùng, chỗ còn yếu và bước tiếp. Khi yêu cầu lưu, cập nhật [STATE](../STATE.md) và nối [nhật ký](../SESSION_LOG.md). Không tự tạo điểm hoặc commit/push từ lệnh “tiếp tục”.

[Danh sách ngày](README.md) · [Kế hoạch](../01_PLAN_30_DAYS.md)

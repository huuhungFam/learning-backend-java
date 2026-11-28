# Ngày 03 Collections exception và bài toán cơ bản

## Mục tiêu

Chọn List/Map/Set phù hợp, xử lý lỗi và giải thích độ phức tạp đơn giản.

## Mở đúng tài liệu hoặc source

- [OrderService.java](../../../02-springboot-mybatis/backend/src/main/java/com/learning/mybatis/order/OrderService.java)
- [CategoryService.java](../../../02-springboot-mybatis/backend/src/main/java/com/learning/mybatis/category/CategoryService.java)
- [04_JAVA17_MYBATIS_BACKEND_BOOK.md](../../../02-springboot-mybatis/documents/04_JAVA17_MYBATIS_BACKEND_BOOK.md)

## Thực hiện

1. Tự viết bài đếm tần suất chuỗi hoặc gộp dữ liệu do gia sư chọn, không dùng đúng đề thi cuối.
2. Đổi input có trùng/rỗng/null; giải thích equals/hashCode khi dùng key trong Map/Set.
3. Đọc Optional và exception trong service; viết test ngắn cho hành vi đã chốt.

Dùng năm giờ lõi trong [workflow](../00_SETUP_AND_DAILY_WORKFLOW.md); phần hai giờ thêm dành cho biến thể và ôn, không bắt buộc mở chủ đề mới.
Gia sư hỏi từng câu và chờ. Bài sửa file/DB chỉ thực hiện khi phạm vi đã được chốt.

## Bằng chứng để qua bài

Bài Java có case thường/lỗi, không sửa input ngoài contract; giải thích Big O dự kiến.

Trước khi chạy, viết kết quả mong đợi (Expected). Sau khi chạy, ghi kết quả thực tế (Actual) rồi so sánh. Ghi rõ ai đã kiểm, hỗ trợ đã dùng và phần chưa xác minh. Chỉ đánh dấu đạt khi có bằng chứng làm được.

## Điểm nhớ sau lần tự thử

**Chọn đúng ngăn chứa trước khi tìm nhanh.**

Đóng ví dụ rồi tự trả lời: Cần loại ID trùng nhưng giữ thứ tự xuất hiện đầu tiên; em chọn cấu trúc dữ liệu nào cho yêu cầu này?

Nếu vừa được gợi ý, dùng tình huống khác sau quãng học để kiểm tự nhớ. Tra [ví dụ và cách ôn](../08_MEMORY_AND_REVIEW.md) khi cần, không đọc cả thư viện trước chẩn đoán.

## Kết thúc buổi

Thống nhất phần đã thể hiện, hỗ trợ đã dùng, chỗ còn yếu và bước tiếp. Khi yêu cầu lưu, cập nhật [STATE](../STATE.md) và nối [nhật ký](../SESSION_LOG.md). Không tự tạo điểm hoặc commit/push từ lệnh “tiếp tục”.

[Danh sách ngày](README.md) · [Kế hoạch](../01_PLAN_30_DAYS.md)

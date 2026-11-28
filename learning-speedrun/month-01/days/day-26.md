# Ngày 26 Tự triển khai Supplier và kiểm thử

## Mục tiêu

Tự hoàn thành một luồng nhỏ xuyên từ HTTP tới DB, rồi kiểm lỗi.

## Mở đúng tài liệu hoặc source

- [05_PROJECT_AND_PORTFOLIO.md](../../../learning-speedrun/month-01/05_PROJECT_AND_PORTFOLIO.md)
- [SalesTestSupport.java](../../../02-springboot-mybatis/backend/src/test/java/com/learning/mybatis/SalesTestSupport.java)

## Thực hiện

1. Tiếp tục luồng đã làm từ ngày 25, hoàn thiện list/search/page, update/ẩn theo đặc tả đã chốt; không dựng lại toàn bộ từ đầu.
2. Viết test ghi rồi đọc lại (round trip), quyền, mã trùng, input sai và COUNT/page.
3. Review một test có thể bắt lỗi thực; ghi phần AI đã gợi ý hoặc viết hộ nếu có.

Dùng năm giờ lõi trong [workflow](../00_SETUP_AND_DAILY_WORKFLOW.md); phần hai giờ thêm dành cho biến thể và ôn, không bắt buộc mở chủ đề mới.
Gia sư hỏi từng câu và chờ. Bài sửa file/DB chỉ thực hiện khi phạm vi đã được chốt.

## Bằng chứng để qua bài

Code/test tự làm, output và diff đúng phạm vi; ghi phần còn thiếu để ưu tiên sửa ở ngày 27.

Trước khi chạy, viết kết quả mong đợi (Expected). Sau khi chạy, ghi kết quả thực tế (Actual) rồi so sánh. Ghi rõ ai đã kiểm, hỗ trợ đã dùng và phần chưa xác minh. Chỉ đánh dấu đạt khi có bằng chứng làm được.

## Điểm nhớ sau lần tự thử

**Test phải báo đỏ khi logic cần kiểm bị sai.**

Đóng ví dụ rồi tự trả lời: Supplier đã được ẩn nhưng vẫn xuất hiện trong danh sách; em sẽ kiểm dữ liệu nào trong test để bắt lỗi này?

Nếu vừa được gợi ý, dùng tình huống khác sau quãng học để kiểm tự nhớ. Tra [ví dụ và cách ôn](../08_MEMORY_AND_REVIEW.md) khi cần, không đọc cả thư viện trước chẩn đoán.

## Kết thúc buổi

Thống nhất phần đã thể hiện, hỗ trợ đã dùng, chỗ còn yếu và bước tiếp. Khi yêu cầu lưu, cập nhật [STATE](../STATE.md) và nối [nhật ký](../SESSION_LOG.md). Không tự tạo điểm hoặc commit/push từ lệnh “tiếp tục”.

[Danh sách ngày](README.md) · [Kế hoạch](../01_PLAN_30_DAYS.md)

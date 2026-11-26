# Ngày 26 Tự triển khai Supplier và kiểm thử

## Mục tiêu

Tự hoàn thành một lát cắt xuyên từ HTTP tới DB, rồi kiểm lỗi.

## Mở đúng tài liệu hoặc source

- [05_PROJECT_AND_PORTFOLIO.md](../../../learning-speedrun/month-01/05_PROJECT_AND_PORTFOLIO.md)
- [SalesTestSupport.java](../../../02-springboot-mybatis/backend/src/test/java/com/learning/mybatis/SalesTestSupport.java)

## Thực hiện

1. Tự code migration/model/mapper/XML/DTO/service/controller theo đặc tả đã chốt.
2. Viết test round trip, quyền, mã trùng, input sai và COUNT/page.
3. Review một test có thể bắt lỗi thực; ghi phần AI đã gợi ý hoặc viết hộ nếu có.

Dùng năm giờ lõi trong [workflow](../00_SETUP_AND_DAILY_WORKFLOW.md); phần hai giờ thêm dành cho biến thể và ôn, không bắt buộc mở chủ đề mới.
Gia sư hỏi từng câu và chờ. Bài sửa file/DB chỉ thực hiện khi phạm vi đã được chốt.

## Bằng chứng để qua bài

Code/test tự làm, output và diff đúng phạm vi.

Ghi dự đoán trước khi chạy và Expected/Actual sau khi chạy. Phân biệt AI trực tiếp kiểm, người học cung cấp output và phần chưa xác minh. Không đánh dấu đạt chỉ vì đã đọc hoặc bị hết giờ.

## Điểm nhớ sau lần tự thử

**Chạy được chưa đủ; phải sai đúng lúc.**

Đóng ví dụ rồi tự trả lời: Nếu bỏ điều kiện active, test nào sẽ phát hiện?

Nếu vừa được gợi ý, dùng tình huống khác sau quãng học để kiểm tự nhớ. Tra [ví dụ và cách ôn](../08_MEMORY_AND_REVIEW.md) khi cần, không đọc cả thư viện trước chẩn đoán.

## Kết thúc buổi

Thống nhất phần đã thể hiện, hỗ trợ đã dùng, chỗ còn yếu và bước tiếp. Khi yêu cầu lưu, cập nhật [STATE](../STATE.md) và nối [nhật ký](../SESSION_LOG.md). Không tự tạo điểm hoặc commit/push từ lệnh “tiếp tục”.

[Danh sách ngày](README.md) · [Kế hoạch](../01_PLAN_30_DAYS.md)

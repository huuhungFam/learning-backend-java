# Ngày 22 JPA fetch transaction và test tự viết

## Mục tiêu

Tự kiểm round trip Category và giải thích managed/fetch trong phạm vi source.

## Mở đúng tài liệu hoặc source

- [ProductRepository.java](../../../01-springboot-jpa/backend/src/main/java/com/learning/product/ProductRepository.java)
- [OrderService.java](../../../01-springboot-jpa/backend/src/main/java/com/learning/order/OrderService.java)
- [IntegrationTest.java](../../../01-springboot-jpa/backend/src/test/java/com/learning/IntegrationTest.java)
- [05_PROJECT_AND_PORTFOLIO.md](../../../learning-speedrun/month-01/05_PROJECT_AND_PORTFOLIO.md)

## Thực hiện

1. Chốt file và viết test tạo/PUT description/GET mới, thêm name trắng khi đủ quyền.
2. Phân biệt managed/detached, flush/commit và rollback.
3. Theo LAZY/EntityGraph/query trong repository; nếu đo query, lưu cấu hình/output thật.

Dùng năm giờ lõi trong [workflow](../00_SETUP_AND_DAILY_WORKFLOW.md); phần hai giờ thêm dành cho biến thể và ôn, không bắt buộc mở chủ đề mới.
Gia sư hỏi từng câu và chờ. Bài sửa file/DB chỉ thực hiện khi phạm vi đã được chốt.

## Bằng chứng để qua bài

Test JPA tự viết và giải thích một khác biệt persistence.

Trước khi chạy, viết kết quả mong đợi (Expected). Sau khi chạy, ghi kết quả thực tế (Actual) rồi so sánh. Ghi rõ ai đã kiểm, hỗ trợ đã dùng và phần chưa xác minh. Chỉ đánh dấu đạt khi có bằng chứng làm được.

## Điểm nhớ sau lần tự thử

**Có theo dõi phải đúng trạng thái; LAZY không tự chữa N+1.**

Đóng ví dụ rồi tự trả lời: Test mock repository trả sẵn danh sách Product; hãy nêu giới hạn của test đó khi kết luận về N+1.

Nếu vừa được gợi ý, dùng tình huống khác sau quãng học để kiểm tự nhớ. Tra [ví dụ và cách ôn](../08_MEMORY_AND_REVIEW.md) khi cần, không đọc cả thư viện trước chẩn đoán.

## Kết thúc buổi

Thống nhất phần đã thể hiện, hỗ trợ đã dùng, chỗ còn yếu và bước tiếp. Khi yêu cầu lưu, cập nhật [STATE](../STATE.md) và nối [nhật ký](../SESSION_LOG.md). Không tự tạo điểm hoặc commit/push từ lệnh “tiếp tục”.

[Danh sách ngày](README.md) · [Kế hoạch](../01_PLAN_30_DAYS.md)

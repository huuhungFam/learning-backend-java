# Ngày 16 Permission ownership và CORS

## Mục tiêu

Biết đúng danh tính chưa đủ quyền, và CORS không thay kiểm quyền.

## Mở đúng tài liệu hoặc source

- [CurrentUser.java](../../../02-springboot-mybatis/backend/src/main/java/com/learning/mybatis/security/CurrentUser.java)
- [CustomerService.java](../../../02-springboot-mybatis/backend/src/main/java/com/learning/mybatis/customer/CustomerService.java)
- [SecurityConfig.java](../../../02-springboot-mybatis/backend/src/main/java/com/learning/mybatis/config/SecurityConfig.java)
- [04_NETWORK_LABS.md](../../../learning-speedrun/month-01/04_NETWORK_LABS.md)

## Thực hiện

1. Theo /me và quyền tài nguyên khác chủ; nêu 401/403 theo pipeline.
2. Làm N03 quan sát preflight/Origin nếu app đã chạy; curl không tự chặn đọc response theo chính sách CORS như browser.
3. Viết test quyền/ownership phù hợp và phân biệt từ chối nghiệp vụ với browser chặn đọc.

Dùng năm giờ lõi trong [workflow](../00_SETUP_AND_DAILY_WORKFLOW.md); phần hai giờ thêm dành cho biến thể và ôn, không bắt buộc mở chủ đề mới.
Gia sư hỏi từng câu và chờ. Bài sửa file/DB chỉ thực hiện khi phạm vi đã được chốt.

## Bằng chứng để qua bài

Ma trận người gọi/quyền/tài nguyên và một phân tích CORS.

Trước khi chạy, viết kết quả mong đợi (Expected). Sau khi chạy, ghi kết quả thực tế (Actual) rồi so sánh. Ghi rõ ai đã kiểm, hỗ trợ đã dùng và phần chưa xác minh. Chỉ đánh dấu đạt khi có bằng chứng làm được.

## Điểm nhớ sau lần tự thử

**Backend kiểm quyền; browser áp dụng CORS.**

Đóng ví dụ rồi tự trả lời: curl đọc được response nhưng browser báo CORS; em sẽ xem bằng chứng nào tiếp theo?

Nếu vừa được gợi ý, dùng tình huống khác sau quãng học để kiểm tự nhớ. Tra [ví dụ và cách ôn](../08_MEMORY_AND_REVIEW.md) khi cần, không đọc cả thư viện trước chẩn đoán.

## Kết thúc buổi

Thống nhất phần đã thể hiện, hỗ trợ đã dùng, chỗ còn yếu và bước tiếp. Khi yêu cầu lưu, cập nhật [STATE](../STATE.md) và nối [nhật ký](../SESSION_LOG.md). Không tự tạo điểm hoặc commit/push từ lệnh “tiếp tục”.

[Danh sách ngày](README.md) · [Kế hoạch](../01_PLAN_30_DAYS.md)

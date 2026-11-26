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
2. Làm N03 quan sát preflight/Origin nếu app đã chạy; curl không tự enforce CORS như browser.
3. Viết test quyền/ownership phù hợp và phân biệt từ chối nghiệp vụ với browser chặn đọc.

Dùng năm giờ lõi trong [workflow](../00_SETUP_AND_DAILY_WORKFLOW.md); phần hai giờ thêm dành cho biến thể và ôn, không bắt buộc mở chủ đề mới.
Gia sư hỏi từng câu và chờ. Bài sửa file/DB chỉ thực hiện khi phạm vi đã được chốt.

## Bằng chứng để qua bài

Ma trận người gọi/quyền/tài nguyên và một phân tích CORS.

Ghi dự đoán trước khi chạy và Expected/Actual sau khi chạy. Phân biệt AI trực tiếp kiểm, người học cung cấp output và phần chưa xác minh. Không đánh dấu đạt chỉ vì đã đọc hoặc bị hết giờ.

## Điểm nhớ sau lần tự thử

**Biết mặt khác có quyền; browser đọc khác backend cho làm.**

Đóng ví dụ rồi tự trả lời: Postman gọi được đã đủ kết luận browser không vướng CORS chưa?

Nếu vừa được gợi ý, dùng tình huống khác sau quãng học để kiểm tự nhớ. Tra [ví dụ và cách ôn](../08_MEMORY_AND_REVIEW.md) khi cần, không đọc cả thư viện trước chẩn đoán.

## Kết thúc buổi

Thống nhất phần đã thể hiện, hỗ trợ đã dùng, chỗ còn yếu và bước tiếp. Khi yêu cầu lưu, cập nhật [STATE](../STATE.md) và nối [nhật ký](../SESSION_LOG.md). Không tự tạo điểm hoặc commit/push từ lệnh “tiếp tục”.

[Danh sách ngày](README.md) · [Kế hoạch](../01_PLAN_30_DAYS.md)

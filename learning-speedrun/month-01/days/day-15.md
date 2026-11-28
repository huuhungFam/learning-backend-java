# Ngày 15 Login JWT và refresh

## Mục tiêu

Phân biệt mật khẩu, access token, refresh token và vòng rotation.

## Mở đúng tài liệu hoặc source

- [AuthService.java](../../../02-springboot-mybatis/backend/src/main/java/com/learning/mybatis/auth/AuthService.java)
- [JwtFilter.java](../../../02-springboot-mybatis/backend/src/main/java/com/learning/mybatis/security/JwtFilter.java)
- [AuthIntegrationTest.java](../../../02-springboot-mybatis/backend/src/test/java/com/learning/mybatis/AuthIntegrationTest.java)

## Thực hiện

1. Vẽ riêng login và request có Bearer token.
2. Theo hash password/refresh và nơi user active được kiểm.
3. Sau khi chốt thao tác dữ liệu local, kiểm refresh token cũ sau rotation; không ghi token vào bài.

Dùng năm giờ lõi trong [workflow](../00_SETUP_AND_DAILY_WORKFLOW.md); phần hai giờ thêm dành cho biến thể và ôn, không bắt buộc mở chủ đề mới.
Gia sư hỏi từng câu và chờ. Bài sửa file/DB chỉ thực hiện khi phạm vi đã được chốt.

## Bằng chứng để qua bài

Sơ đồ hai luồng và bảng token/expiry/logout khớp source.

Trước khi chạy, viết kết quả mong đợi (Expected). Sau khi chạy, ghi kết quả thực tế (Actual) rồi so sánh. Ghi rõ ai đã kiểm, hỗ trợ đã dùng và phần chưa xác minh. Chỉ đánh dấu đạt khi có bằng chứng làm được.

## Điểm nhớ sau lần tự thử

**Access gọi việc, refresh xin access mới.**

Đóng ví dụ rồi tự trả lời: Một user active logout rồi dùng access token chưa hết hạn gọi API cần đăng nhập; hãy giải thích kết quả có thể xảy ra theo source.

Nếu vừa được gợi ý, dùng tình huống khác sau quãng học để kiểm tự nhớ. Tra [ví dụ và cách ôn](../08_MEMORY_AND_REVIEW.md) khi cần, không đọc cả thư viện trước chẩn đoán.

## Kết thúc buổi

Thống nhất phần đã thể hiện, hỗ trợ đã dùng, chỗ còn yếu và bước tiếp. Khi yêu cầu lưu, cập nhật [STATE](../STATE.md) và nối [nhật ký](../SESSION_LOG.md). Không tự tạo điểm hoặc commit/push từ lệnh “tiếp tục”.

[Danh sách ngày](README.md) · [Kế hoạch](../01_PLAN_30_DAYS.md)

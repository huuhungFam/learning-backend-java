# Ngày 08 Authentication permission và refresh token

## Mục tiêu

Theo được login, gọi API có JWT, refresh rotation, quyền và ownership.

## Tài liệu và source cần mở

- [AuthController](../../02-springboot-mybatis/backend/src/main/java/com/learning/mybatis/auth/AuthController.java)
- [AuthService](../../02-springboot-mybatis/backend/src/main/java/com/learning/mybatis/auth/AuthService.java)
- [JwtFilter](../../02-springboot-mybatis/backend/src/main/java/com/learning/mybatis/security/JwtFilter.java)
- [SecurityConfig](../../02-springboot-mybatis/backend/src/main/java/com/learning/mybatis/config/SecurityConfig.java)
- [AuthIntegrationTest](../../02-springboot-mybatis/backend/src/test/java/com/learning/mybatis/AuthIntegrationTest.java)

Tra [sách MyBatis](../../02-springboot-mybatis/documents/04_JAVA17_MYBATIS_BACKEND_BOOK.md): Chương 11–12; xem JwtService/AuthMapper khi cần theo dữ liệu.

Chỉ mở file được nêu khi cần theo luồng; không cần đọc hết sách trước bài.

## Trình tự bốn giờ lõi

1. Ôn ownership ngày 7 bằng request khác.
2. Tự vẽ riêng login bằng email/password và request có access token; chỉ ra chỗ kiểm password, token và user active.
3. Theo role -> permission -> PreAuthorize và kiểm ownership trong service, phân biệt 401 với 403.
4. Sau khi bàn thao tác local, tạo cặp token và thử refresh; kiểm token cũ sau rotation. Chỉ lưu kết quả, không lưu token.
5. Đọc logout và user active; giải thích giới hạn access token sau logout theo source hiện tại.

Dùng phân bổ thời gian trong [workflow](../00_SETUP_AND_WORKFLOW.md). Gia sư chọn một câu đang kiểm tra và chờ trả lời, không hỏi toàn bộ các bước trong một lượt.

## Bài thực hành

E08: bảng request theo người gọi/quyền và sơ đồ vòng đời token; dùng AuthIntegrationTest làm bằng chứng phụ trợ.

Trước thay đổi, chốt yêu cầu, file/DB được tác động và cách kiểm. Ghi dự đoán trước khi chạy; dùng [mẫu nộp bài](../04_EXERCISES.md). Các hành động mô tả ở đây là bài cần làm trong buổi học, không phải kết quả đã thực hiện khi tạo tài liệu.

## Tình huống cần giải thích hoặc kiểm thử

- Refresh token dùng làm Bearer access token.
- Token refresh cũ sau rotation.
- USER gọi catalog write hoặc đọc tài nguyên khác chủ.

Đây là danh sách kiểm cho buổi; AI chọn biến thể và hỏi từng câu. Đọc đáp án có sẵn trong tài liệu không tính là tự nhớ lại.

## Điều kiện qua bài

- [ ] Tự phân biệt authentication, permission và ownership.
- [ ] Chỉ ra nơi bảo vệ refresh token và khi nào token bị từ chối.
- [ ] Nhận xét về logout/expiry khớp source, không hứa thu hồi access tức thì.

Chỉ đánh dấu khi có bằng chứng. Nếu thiếu, ghi blocker hoặc phần bù; không tự nâng điểm theo số ngày.

## Hai giờ bổ sung nếu còn thời gian

Đọc hash refresh trong mapper/schema và kiểm test thiếu quyền/khóa user. Không tự thiết kế auth khác.

## Ôn và checkpoint

Ôn lỗi HTTP và constructor injection; đầu ngày 10 hỏi lại một tình huống refresh không nhắc trước.

Cuối buổi, bàn điểm đã thể hiện, hỗ trợ đã dùng và việc tiếp theo; người học yêu cầu lưu hoặc đồng ý nội dung rồi cập nhật [STATE](../STATE.md) và nối [SESSION_LOG](../SESSION_LOG.md). Lưu tiến độ không tự bao gồm commit/push.

[Danh sách ngày học](README.md) · [Kế hoạch 14 ngày](../01_PLAN_14_DAYS.md)

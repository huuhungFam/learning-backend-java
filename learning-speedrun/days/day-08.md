# Ngày 08 Authentication permission và refresh token

## Mục tiêu

Theo được bước đăng nhập, dùng access token và đổi refresh token. Phân biệt xác thực danh tính với kiểm quyền và kiểm chủ tài nguyên.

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

Chốt với gia sư phạm vi sửa trước khi làm; ghi dự đoán và kết quả theo [mẫu nộp bài](../04_EXERCISES.md). Đây là yêu cầu thực hành, chưa phải kết quả đã đạt.

## Tình huống cần giải thích hoặc kiểm thử

- Refresh token dùng làm Bearer access token.
- Token refresh cũ sau rotation.
- USER gọi catalog write hoặc đọc tài nguyên khác chủ.

Gia sư chọn một tình huống mỗi lượt. Khi kiểm tra tự nhớ, trả lời trước khi xem lời giải.

## Điều kiện qua bài

- [ ] Tự phân biệt authentication, permission và ownership.
- [ ] Chỉ ra nơi bảo vệ refresh token và khi nào token bị từ chối.
- [ ] Nhận xét về logout/expiry khớp source, không hứa thu hồi access tức thì.

Chỉ đánh dấu khi có bằng chứng. Nếu thiếu, ghi blocker hoặc phần bù; không tự nâng điểm theo số ngày.

## Điểm nhớ sau khi đã tự thử

**Access để gọi việc, refresh để xin access mới.**

Xem [ví dụ của ngày 08](../08_EXAMPLES_AND_MEMORY.md#ngày-08-hai-loại-token-có-hai-cửa-dùng) khi cần một cách giải thích khác. Gặp từ lạ thì tra [bảng từ ngắn](../08_EXAMPLES_AND_MEMORY.md#từ-hay-gặp-trong-bài), không cần học thuộc cả bảng.

**Đóng ví dụ rồi tự trả lời:** Sau khi refresh thành công một lần, dùng lại refresh token cũ có còn hợp lệ không?

Gia sư hỏi câu trên hoặc một biến thể, mỗi lượt một câu. Vừa đọc ví dụ xong chỉ tính là luyện có hỗ trợ; kiểm tra tự nhớ bằng tình huống khác sau quãng học tiếp.

## Hai giờ bổ sung nếu còn thời gian

Đọc hash refresh trong mapper/schema và kiểm test thiếu quyền/khóa user. Không tự thiết kế auth khác.

## Ôn và checkpoint

Ôn lỗi HTTP và constructor injection; đầu ngày 10 hỏi lại một tình huống refresh không nhắc trước.

Cuối buổi, thống nhất kết quả và việc tiếp theo. Khi bạn yêu cầu lưu, cập nhật [STATE](../STATE.md) và [nhật ký](../SESSION_LOG.md); commit/push theo phạm vi đã đồng ý.

[Danh sách ngày học](README.md) · [Kế hoạch 14 ngày](../01_PLAN_14_DAYS.md)

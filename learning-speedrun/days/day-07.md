# Ngày 07 Customer ownership và kiểm tra giữa chặng

## Mục tiêu

Phân biệt tài khoản đăng nhập với hồ sơ khách mua hàng. Giải thích được ai được sửa hồ sơ nào và tự làm một thay đổi nhỏ để kiểm tra giữa chặng.

## Tài liệu và source cần mở

- [CustomerController](../../02-springboot-mybatis/backend/src/main/java/com/learning/mybatis/customer/CustomerController.java)
- [CustomerService](../../02-springboot-mybatis/backend/src/main/java/com/learning/mybatis/customer/CustomerService.java)
- [CurrentUser](../../02-springboot-mybatis/backend/src/main/java/com/learning/mybatis/security/CurrentUser.java)
- [CustomerIntegrationTest](../../02-springboot-mybatis/backend/src/test/java/com/learning/mybatis/CustomerIntegrationTest.java)

Tra [sách MyBatis](../../02-springboot-mybatis/documents/04_JAVA17_MYBATIS_BACKEND_BOOK.md): Chương 10, phần liên quan quyền ở chương 11.

Chỉ mở file được nêu khi cần theo luồng; không cần đọc hết sách trước bài.

## Trình tự bốn giờ lõi

1. Ôn một CRUD với tên tài nguyên khác, không nhìn bản đồ file.
2. Theo GET/PUT customers/me: userId đến từ đâu, hồ sơ được chọn ở đâu?
3. Đọc test để hiểu USER, staff/admin và guest customer khác nhau; không tự đoán quyền từ tên endpoint.
4. Chốt một ticket catalog hẹp khác E05, hoặc biến thể chưa được hướng dẫn. Tự viết contract, code và test trong tối đa khoảng 90 phút.
5. Gia sư đánh giá độc lập JAVA/HTTP/SQL/MYBATIS/TEST, ghi phần còn cần trợ giúp để điều chỉnh tuần hai.

Dùng phân bổ thời gian trong [workflow](../00_SETUP_AND_WORKFLOW.md). Gia sư chọn một câu đang kiểm tra và chờ trả lời, không hỏi toàn bộ các bước trong một lượt.

## Bài thực hành

E07 và checkpoint giữa chặng: chứng minh ownership cùng một ticket nhỏ tự làm, không sao chép ngay bài hôm trước.

Chốt với gia sư phạm vi sửa trước khi làm; ghi dự đoán và kết quả theo [mẫu nộp bài](../04_EXERCISES.md). Đây là yêu cầu thực hành, chưa phải kết quả đã đạt.

## Tình huống cần giải thích hoặc kiểm thử

- USER cố chỉ định danh tính của người khác.
- Hồ sơ customer khác tài khoản dùng login.
- API đọc công khai không suy ra API ghi cũng công khai.

Gia sư chọn một tình huống mỗi lượt. Khi kiểm tra tự nhớ, trả lời trước khi xem lời giải.

## Điều kiện qua bài

- [ ] Tự giải thích được /me lấy danh tính thế nào.
- [ ] Ticket có input/output/lỗi/test và diff đúng phạm vi.
- [ ] Mức kỹ năng có bằng chứng; phần thiếu được ghi để ôn, không đánh dấu tuần đầu xong theo lịch.

Chỉ đánh dấu khi có bằng chứng. Nếu thiếu, ghi blocker hoặc phần bù; không tự nâng điểm theo số ngày.

## Điểm nhớ sau khi đã tự thử

**Hồ sơ đăng nhập khác hồ sơ khách mua hàng.**

Xem [ví dụ của ngày 07](../08_EXAMPLES_AND_MEMORY.md#ngày-07-user-và-customer-là-hai-hồ-sơ-khác-mục-đích) khi cần một cách giải thích khác. Gặp từ lạ thì tra [bảng từ ngắn](../08_EXAMPLES_AND_MEMORY.md#từ-hay-gặp-trong-bài), không cần học thuộc cả bảng.

**Đóng ví dụ rồi tự trả lời:** Biết customerId của người khác có đủ để trở thành chủ hồ sơ đó không?

Gia sư hỏi câu trên hoặc một biến thể, mỗi lượt một câu. Vừa đọc ví dụ xong chỉ tính là luyện có hỗ trợ; kiểm tra tự nhớ bằng tình huống khác sau quãng học tiếp.

## Hai giờ bổ sung nếu còn thời gian

Tự vẽ User -> Customer -> Order theo schema V2; đánh dấu chỗ chưa hiểu để hỏi ngày 8.

## Ôn và checkpoint

Kiểm tự nhớ Java/SQL/HTTP từ ngày 1–6; câu hỏi Customer mới không thay thế mọi kiểm tra cũ.

Cuối buổi, thống nhất kết quả và việc tiếp theo. Khi bạn yêu cầu lưu, cập nhật [STATE](../STATE.md) và [nhật ký](../SESSION_LOG.md); commit/push theo phạm vi đã đồng ý.

[Danh sách ngày học](README.md) · [Kế hoạch 14 ngày](../01_PLAN_14_DAYS.md)

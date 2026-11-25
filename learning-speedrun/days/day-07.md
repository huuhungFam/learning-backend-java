# Ngày 07 Customer ownership và kiểm tra giữa chặng

## Mục tiêu

Phân biệt tài khoản với hồ sơ khách; tự thực hiện một ticket nhỏ bằng kiến thức tuần đầu.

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

Trước thay đổi, chốt yêu cầu, file/DB được tác động và cách kiểm. Ghi dự đoán trước khi chạy; dùng [mẫu nộp bài](../04_EXERCISES.md). Các hành động mô tả ở đây là bài cần làm trong buổi học, không phải kết quả đã thực hiện khi tạo tài liệu.

## Tình huống cần giải thích hoặc kiểm thử

- USER cố chỉ định danh tính của người khác.
- Hồ sơ customer khác tài khoản dùng login.
- API đọc công khai không suy ra API ghi cũng công khai.

Đây là danh sách kiểm cho buổi; AI chọn biến thể và hỏi từng câu. Đọc đáp án có sẵn trong tài liệu không tính là tự nhớ lại.

## Điều kiện qua bài

- [ ] Tự giải thích được /me lấy danh tính thế nào.
- [ ] Ticket có input/output/lỗi/test và diff đúng phạm vi.
- [ ] Mức kỹ năng có bằng chứng; phần thiếu được ghi để ôn, không đánh dấu tuần đầu xong theo lịch.

Chỉ đánh dấu khi có bằng chứng. Nếu thiếu, ghi blocker hoặc phần bù; không tự nâng điểm theo số ngày.

## Hai giờ bổ sung nếu còn thời gian

Tự vẽ User -> Customer -> Order theo schema V2; đánh dấu chỗ chưa hiểu để hỏi ngày 8.

## Ôn và checkpoint

Kiểm tự nhớ Java/SQL/HTTP từ ngày 1–6; câu hỏi Customer mới không thay thế mọi kiểm tra cũ.

Cuối buổi, bàn điểm đã thể hiện, hỗ trợ đã dùng và việc tiếp theo; người học yêu cầu lưu hoặc đồng ý nội dung rồi cập nhật [STATE](../STATE.md) và nối [SESSION_LOG](../SESSION_LOG.md). Lưu tiến độ không tự bao gồm commit/push.

[Danh sách ngày học](README.md) · [Kế hoạch 14 ngày](../01_PLAN_14_DAYS.md)

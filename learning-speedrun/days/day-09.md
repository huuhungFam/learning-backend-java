# Ngày 09 Order transaction rollback và cạnh tranh

## Mục tiêu

Giải thích và kiểm chứng một đơn nhiều mặt hàng có rollback; phân biệt bằng chứng H2 với PostgreSQL.

## Tài liệu và source cần mở

- [OrderService](../../02-springboot-mybatis/backend/src/main/java/com/learning/mybatis/order/OrderService.java)
- [OrderMapper](../../02-springboot-mybatis/backend/src/main/java/com/learning/mybatis/order/OrderMapper.java)
- [Order XML](../../02-springboot-mybatis/backend/src/main/resources/mapper/OrderMapper.xml)
- [Product XML](../../02-springboot-mybatis/backend/src/main/resources/mapper/ProductMapper.xml)
- [OrderIntegrationTest](../../02-springboot-mybatis/backend/src/test/java/com/learning/mybatis/OrderIntegrationTest.java)
- [PostgresSalesIT](../../02-springboot-mybatis/backend/src/test/java/com/learning/mybatis/PostgresSalesIT.java)

Tra [sách MyBatis](../../02-springboot-mybatis/documents/04_JAVA17_MYBATIS_BACKEND_BOOK.md): Chương 13–15.

Chỉ mở file được nêu khi cần theo luồng; không cần đọc hết sách trước bài.

## Trình tự bốn giờ lõi

1. Ôn input validation và ownership trước khi đọc create order.
2. Tự vẽ create theo source: xác định customer, kiểm items trùng, khóa products, rồi với từng item kiểm hàng/kho, trừ kho, dựng detail và cộng tổng; sau vòng lặp mới INSERT order/details. Trước khi tính tiền, kiểm lại List/Map/Set, enum và BigDecimal: các phép add/multiply trả giá trị mới.
3. Dự đoán nếu mặt hàng thứ hai thiếu kho sau khi đã xử lý mặt hàng đầu; đọc test rollback và kiểm trạng thái sau lỗi.
4. Theo thứ tự khóa theo ID và giải thích hai request mua mặt hàng cuối. Nêu tình huống không có khóa sẽ xảy ra.
5. Nếu Docker sẵn sàng và đã chốt chạy DB test tạm, dùng `.\mvnw.cmd verify -Ppostgres-it` trong backend MyBatis/JDK 17. Kết quả PostgreSQL ở target/failsafe-reports; nếu chưa chạy, ghi là chưa xác minh PostgreSQL.

Dùng phân bổ thời gian trong [workflow](../00_SETUP_AND_WORKFLOW.md). Gia sư chọn một câu đang kiểm tra và chờ trả lời, không hỏi toàn bộ các bước trong một lượt.

## Bài thực hành

E09: sơ đồ transaction và bằng chứng rollback nhiều bước, kèm phân tích một cuộc đua tồn kho.

Trước thay đổi, chốt yêu cầu, file/DB được tác động và cách kiểm. Ghi dự đoán trước khi chạy; dùng [mẫu nộp bài](../04_EXERCISES.md). Các hành động mô tả ở đây là bài cần làm trong buổi học, không phải kết quả đã thực hiện khi tạo tài liệu.

## Tình huống cần giải thích hoặc kiểm thử

- Items trùng productId.
- Mặt hàng sau thiếu kho và các bước trước cần rollback.
- Hai request đồng thời mua hàng cuối; snapshot giá không lấy từ client.

Đây là danh sách kiểm cho buổi; AI chọn biến thể và hỏi từng câu. Đọc đáp án có sẵn trong tài liệu không tính là tự nhớ lại.

## Điều kiện qua bài

- [ ] Giải thích @Transactional bảo vệ những thao tác nào trong luồng thực.
- [ ] Có bằng chứng rollback từ test và biết assertion đang kiểm DB nào.
- [ ] Phân biệt lý luận về lock với kết quả PostgreSQL đã chạy thật.

Chỉ đánh dấu khi có bằng chứng. Nếu thiếu, ghi blocker hoặc phần bù; không tự nâng điểm theo số ngày.

## Hai giờ bổ sung nếu còn thời gian

Đọc ba test race trong PostgresSalesIT, dự đoán outcome trước khi chạy. Không diễn giải mọi isolation level ngoài bài.

## Ôn và checkpoint

Ôn SQL bind, affected rows và JAVA collection; cuối buổi hỏi lại transaction qua một ví dụ khác.

Cuối buổi, bàn điểm đã thể hiện, hỗ trợ đã dùng và việc tiếp theo; người học yêu cầu lưu hoặc đồng ý nội dung rồi cập nhật [STATE](../STATE.md) và nối [SESSION_LOG](../SESSION_LOG.md). Lưu tiến độ không tự bao gồm commit/push.

[Danh sách ngày học](README.md) · [Kế hoạch 14 ngày](../01_PLAN_14_DAYS.md)

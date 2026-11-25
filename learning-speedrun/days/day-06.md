# Ngày 06 Validation lỗi HTTP và debug bằng test

## Mục tiêu

Phân loại được lỗi theo pipeline và tự viết test bắt một lỗi thật.

## Tài liệu và source cần mở

- [ApiExceptionHandler](../../02-springboot-mybatis/backend/src/main/java/com/learning/mybatis/common/ApiExceptionHandler.java)
- [SecurityErrorWriter](../../02-springboot-mybatis/backend/src/main/java/com/learning/mybatis/security/SecurityErrorWriter.java)
- [CategoryRequest](../../02-springboot-mybatis/backend/src/main/java/com/learning/mybatis/category/CategoryRequest.java)
- [ProductRequest](../../02-springboot-mybatis/backend/src/main/java/com/learning/mybatis/product/ProductRequest.java)
- [Hướng dẫn API](../../02-springboot-mybatis/documents/05_API_PRACTICE_AND_TESTING.md)

Tra [sách MyBatis](../../02-springboot-mybatis/documents/04_JAVA17_MYBATIS_BACKEND_BOOK.md): Chương 18–19 và 21.

Chỉ mở file được nêu khi cần theo luồng; không cần đọc hết sách trước bài.

## Trình tự bốn giờ lõi

1. Ôn lại filter ngày 5, giải thích một test mà không mở bài giải.
2. Lập ma trận 400/401/403/404/409 với từng request và quyền của người gọi.
3. Đặt breakpoint ở controller/service/handler để thấy nơi request dừng. Chỉ ra vì sao lỗi Filter không tự đi cùng đường với lỗi MVC.
4. Tự viết một test lỗi trong phạm vi đã chốt; đọc failure và sửa đúng nguyên nhân.
5. Nếu thử cố ý làm hỏng logic, bàn đúng dòng và cách khôi phục trước, không commit lỗi cố ý. Chứng minh test phát hiện được thay đổi.

Dùng phân bổ thời gian trong [workflow](../00_SETUP_AND_WORKFLOW.md). Gia sư chọn một câu đang kiểm tra và chờ trả lời, không hỏi toàn bộ các bước trong một lượt.

## Bài thực hành

E06: nộp ma trận lỗi và một test có khả năng bắt lỗi, kèm giải thích tại sao assertion đó đủ liên quan.

Trước thay đổi, chốt yêu cầu, file/DB được tác động và cách kiểm. Ghi dự đoán trước khi chạy; dùng [mẫu nộp bài](../04_EXERCISES.md). Các hành động mô tả ở đây là bài cần làm trong buổi học, không phải kết quả đã thực hiện khi tạo tài liệu.

## Tình huống cần giải thích hoặc kiểm thử

- Request thiếu quyền có thể bị chặn trước validation.
- Validation DTO với ràng buộc database là hai nơi khác nhau.
- Test mock service không chứng minh query/transaction của database.

Đây là danh sách kiểm cho buổi; AI chọn biến thể và hỏi từng câu. Đọc đáp án có sẵn trong tài liệu không tính là tự nhớ lại.

## Điều kiện qua bài

- [ ] Dự đoán đúng lỗi theo quyền và input.
- [ ] Có một test người học tự viết và giải thích.
- [ ] Đọc được nguyên nhân fail thay vì chỉ đổi expected để test xanh.

Chỉ đánh dấu khi có bằng chứng. Nếu thiếu, ghi blocker hoặc phần bù; không tự nâng điểm theo số ngày.

## Hai giờ bổ sung nếu còn thời gian

Dùng request ID nối response với log; bỏ token/secret khỏi bằng chứng.

## Ôn và checkpoint

Ôn HTTP ngày 1, Java exception ngày 2 và SQL ràng buộc ngày 3.

Cuối buổi, bàn điểm đã thể hiện, hỗ trợ đã dùng và việc tiếp theo; người học yêu cầu lưu hoặc đồng ý nội dung rồi cập nhật [STATE](../STATE.md) và nối [SESSION_LOG](../SESSION_LOG.md). Lưu tiến độ không tự bao gồm commit/push.

[Danh sách ngày học](README.md) · [Kế hoạch 14 ngày](../01_PLAN_14_DAYS.md)

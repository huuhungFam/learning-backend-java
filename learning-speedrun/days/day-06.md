# Ngày 06 Validation lỗi HTTP và debug bằng test

## Mục tiêu

Nhìn request, quyền người gọi và response để tìm đúng nhóm lỗi. Tự viết test phát hiện được một lỗi liên quan yêu cầu.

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

Chốt với gia sư phạm vi sửa trước khi làm; ghi dự đoán và kết quả theo [mẫu nộp bài](../04_EXERCISES.md). Đây là yêu cầu thực hành, chưa phải kết quả đã đạt.

## Tình huống cần giải thích hoặc kiểm thử

- Request thiếu quyền có thể bị chặn trước validation.
- Validation DTO với ràng buộc database là hai nơi khác nhau.
- Test mock service không chứng minh query/transaction của database.

Gia sư chọn một tình huống mỗi lượt. Khi kiểm tra tự nhớ, trả lời trước khi xem lời giải.

## Điều kiện qua bài

- [ ] Dự đoán đúng lỗi theo quyền và input.
- [ ] Có một test người học tự viết và giải thích.
- [ ] Đọc được nguyên nhân fail thay vì chỉ đổi expected để test xanh.

Chỉ đánh dấu khi có bằng chứng. Nếu thiếu, ghi blocker hoặc phần bù; không tự nâng điểm theo số ngày.

## Điểm nhớ sau khi đã tự thử

**Phiếu sai, chưa nhận diện, thiếu quyền, không thấy, xung đột.**

Xem [ví dụ của ngày 06](../08_EXAMPLES_AND_MEMORY.md#ngày-06-mã-lỗi-là-biển-chỉ-đường) khi cần một cách giải thích khác. Gặp từ lạ thì tra [bảng từ ngắn](../08_EXAMPLES_AND_MEMORY.md#từ-hay-gặp-trong-bài), không cần học thuộc cả bảng.

**Đóng ví dụ rồi tự trả lời:** USER có access token hợp lệ nhưng thiếu CATALOG_WRITE thì POST Category phải được phép hay bị chặn?

Gia sư hỏi câu trên hoặc một biến thể, mỗi lượt một câu. Vừa đọc ví dụ xong chỉ tính là luyện có hỗ trợ; kiểm tra tự nhớ bằng tình huống khác sau quãng học tiếp.

## Hai giờ bổ sung nếu còn thời gian

Dùng request ID nối response với log; bỏ token/secret khỏi bằng chứng.

## Ôn và checkpoint

Ôn HTTP ngày 1, Java exception ngày 2 và SQL ràng buộc ngày 3.

Cuối buổi, thống nhất kết quả và việc tiếp theo. Khi bạn yêu cầu lưu, cập nhật [STATE](../STATE.md) và [nhật ký](../SESSION_LOG.md); commit/push theo phạm vi đã đồng ý.

[Danh sách ngày học](README.md) · [Kế hoạch 14 ngày](../01_PLAN_14_DAYS.md)

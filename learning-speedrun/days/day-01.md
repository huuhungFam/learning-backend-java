# Ngày 01 Chẩn đoán và lần theo một request

## Mục tiêu

Xác định nền thực tế và chạy được test MyBatis; giải thích một request GET bằng lời của mình.

## Tài liệu và source cần mở

- [Bắt đầu MyBatis](../../02-springboot-mybatis/documents/00_READ_ME_FIRST.md)
- [CategoryController](../../02-springboot-mybatis/backend/src/main/java/com/learning/mybatis/category/CategoryController.java)
- [CategoryService](../../02-springboot-mybatis/backend/src/main/java/com/learning/mybatis/category/CategoryService.java)
- [CategoryMapper interface](../../02-springboot-mybatis/backend/src/main/java/com/learning/mybatis/category/CategoryMapper.java)
- [CategoryMapper XML](../../02-springboot-mybatis/backend/src/main/resources/mapper/CategoryMapper.xml)

Tra [sách MyBatis](../../02-springboot-mybatis/documents/04_JAVA17_MYBATIS_BACKEND_BOOK.md): Chương 1–2 và 6, chỉ đọc sau chẩn đoán.

Chỉ mở file được nêu khi cần theo luồng; không cần đọc hết sách trước bài.

## Trình tự bốn giờ lõi

1. Trước khi đọc đáp án, trả lời 3–5 câu chẩn đoán do gia sư hỏi từng câu về HTTP, Java, SQL và cách theo code.
2. Kiểm git status, chọn JDK 17, chạy Maven --version và test theo hướng dẫn setup. Ghi lỗi thật nếu môi trường chưa chạy được.
3. Mở CategoryController.list rồi lần đến service, mapper và XML. Viết luồng GET categories; tại mỗi đoạn ghi input và output.
4. Dự đoán kết quả page=2, size=2 trên dữ liệu nhỏ. Nếu đã đồng ý chạy app/DB, gửi GET public rồi đối chiếu.
5. Bàn bản đồ ban đầu: đánh giá phần đã kiểm, để trống phần chưa kiểm. Chọn chỗ cần bù cho ngày 2.

Dùng phân bổ thời gian trong [workflow](../00_SETUP_AND_WORKFLOW.md). Gia sư chọn một câu đang kiểm tra và chờ trả lời, không hỏi toàn bộ các bước trong một lượt.

## Bài thực hành

E01: vẽ một request GET categories từ client đến SQL và quay lại JSON. Không cần hiểu toàn bộ Auth hoặc Order trong ngày đầu.

Trước thay đổi, chốt yêu cầu, file/DB được tác động và cách kiểm. Ghi dự đoán trước khi chạy; dùng [mẫu nộp bài](../04_EXERCISES.md). Các hành động mô tả ở đây là bài cần làm trong buổi học, không phải kết quả đã thực hiện khi tạo tài liệu.

## Tình huống cần giải thích hoặc kiểm thử

- Chạy test nhưng chưa chạy server: vì sao GET không kết nối?
- Query page và JSON body có cùng vai trò không?
- Method controller không chứa SQL: dữ liệu đến từ đâu?

Đây là danh sách kiểm cho buổi; AI chọn biến thể và hỏi từng câu. Đọc đáp án có sẵn trong tài liệu không tính là tự nhớ lại.

## Điều kiện qua bài

- [ ] Có Java/Maven version và test chạy thành công. Nếu môi trường bị chặn, ghi blocker rồi học tiếp phần đọc code; chưa đánh dấu phần chạy test đã đạt.
- [ ] Tự nêu đúng vai trò controller, service, mapper và SQL.
- [ ] Gia sư đã có bằng chứng chẩn đoán, chưa gán mức cho phần chưa kiểm.

Chỉ đánh dấu khi có bằng chứng. Nếu thiếu, ghi blocker hoặc phần bù; không tự nâng điểm theo số ngày.

## Hai giờ bổ sung nếu còn thời gian

Đặt breakpoint tại list và quan sát một request. Tự vẽ thêm luồng 404 khi đọc ID không tồn tại.

## Ôn và checkpoint

Đây là buổi đầu; dùng chẩn đoán thay cho câu ôn. Ngày 2 hỏi lại luồng GET với một endpoint khác.

Cuối buổi, bàn điểm đã thể hiện, hỗ trợ đã dùng và việc tiếp theo; người học yêu cầu lưu hoặc đồng ý nội dung rồi cập nhật [STATE](../STATE.md) và nối [SESSION_LOG](../SESSION_LOG.md). Lưu tiến độ không tự bao gồm commit/push.

[Danh sách ngày học](README.md) · [Kế hoạch 14 ngày](../01_PLAN_14_DAYS.md)

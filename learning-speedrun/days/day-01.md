# Ngày 01 Chẩn đoán và lần theo một request

## Mục tiêu

Biết một yêu cầu HTTP đi qua những file nào để lấy dữ liệu và trả JSON. Xác định nền hiện tại và chạy được test MyBatis.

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

Chốt với gia sư phạm vi sửa trước khi làm; ghi dự đoán và kết quả theo [mẫu nộp bài](../04_EXERCISES.md). Đây là yêu cầu thực hành, chưa phải kết quả đã đạt.

## Tình huống cần giải thích hoặc kiểm thử

- Chạy test nhưng chưa chạy server: vì sao GET không kết nối?
- Query page và JSON body có cùng vai trò không?
- Method controller không chứa SQL: dữ liệu đến từ đâu?

Gia sư chọn một tình huống mỗi lượt. Khi kiểm tra tự nhớ, trả lời trước khi xem lời giải.

## Điều kiện qua bài

- [ ] Có Java/Maven version và test chạy thành công. Nếu môi trường bị chặn, ghi blocker rồi học tiếp phần đọc code; chưa đánh dấu phần chạy test đã đạt.
- [ ] Tự nêu đúng vai trò controller, service, mapper và SQL.
- [ ] Gia sư đã có bằng chứng chẩn đoán, chưa gán mức cho phần chưa kiểm.

Chỉ đánh dấu khi có bằng chứng. Nếu thiếu, ghi blocker hoặc phần bù; không tự nâng điểm theo số ngày.

## Điểm nhớ sau khi đã tự thử

**Controller nhận việc, Service quyết việc, Mapper gọi SQL.**

Xem [ví dụ của ngày 01](../08_EXAMPLES_AND_MEMORY.md#ngày-01-một-request-đi-qua-những-ai) khi cần một cách giải thích khác. Gặp từ lạ thì tra [bảng từ ngắn](../08_EXAMPLES_AND_MEMORY.md#từ-hay-gặp-trong-bài), không cần học thuộc cả bảng.

**Đóng ví dụ rồi tự trả lời:** Nếu request bị chặn ở bước xác thực, nó có nhất thiết chạy tới SQL không?

Gia sư hỏi câu trên hoặc một biến thể, mỗi lượt một câu. Vừa đọc ví dụ xong chỉ tính là luyện có hỗ trợ; kiểm tra tự nhớ bằng tình huống khác sau quãng học tiếp.

## Hai giờ bổ sung nếu còn thời gian

Đặt breakpoint tại list và quan sát một request. Tự vẽ thêm luồng 404 khi đọc ID không tồn tại.

## Ôn và checkpoint

Đây là buổi đầu; dùng chẩn đoán thay cho câu ôn. Ngày 2 hỏi lại luồng GET với một endpoint khác.

Cuối buổi, thống nhất kết quả và việc tiếp theo. Khi bạn yêu cầu lưu, cập nhật [STATE](../STATE.md) và [nhật ký](../SESSION_LOG.md); commit/push theo phạm vi đã đồng ý.

[Danh sách ngày học](README.md) · [Kế hoạch 14 ngày](../01_PLAN_14_DAYS.md)

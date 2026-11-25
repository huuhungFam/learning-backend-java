# Ngày 10 Trạng thái đơn hàng report và tổng hợp MyBatis

## Mục tiêu

Hiểu chuyển trạng thái, hủy idempotent, snapshot và ý nghĩa báo cáo hiện tại.

## Tài liệu và source cần mở

- [OrderStatus](../../02-springboot-mybatis/backend/src/main/java/com/learning/mybatis/order/OrderStatus.java)
- [OrderService](../../02-springboot-mybatis/backend/src/main/java/com/learning/mybatis/order/OrderService.java)
- [ReportController](../../02-springboot-mybatis/backend/src/main/java/com/learning/mybatis/report/ReportController.java)
- [Report XML](../../02-springboot-mybatis/backend/src/main/resources/mapper/ReportMapper.xml)
- [Smoke script](../../02-springboot-mybatis/backend/scripts/learning-smoke.ps1)

Tra [sách MyBatis](../../02-springboot-mybatis/documents/04_JAVA17_MYBATIS_BACKEND_BOOK.md): Chương 16–17 và 20; chỉ xem phần cấu hình cần cho chạy local.

Chỉ mở file được nêu khi cần theo luồng; không cần đọc hết sách trước bài.

## Trình tự bốn giờ lõi

1. Ôn token rotation ngày 8 và rollback ngày 9 bằng một câu mỗi lượt.
2. Tự vẽ state machine từ code; dự đoán chuyển sai trạng thái, hủy lặp và restore.
3. Đọc updateStatus: khóa Order và Product bảo vệ điều gì, khi nào hoàn/trừ lại kho?
4. Theo query report: chỉ đơn DELIVERED, nhóm theo ngày tạo created_at UTC. ReportService chuyển ngày cuối inclusive sang đầu ngày kế tiếp exclusive cho SQL. Tổng là giá trị đơn đã giao trong khoảng ngày tạo, chưa phải tiền thanh toán hay doanh thu nhóm theo ngày giao. Tính tay trên dữ liệu nhỏ rồi đối chiếu.
5. Đọc smoke script trước khi chạy. Sau khi đồng ý tạo dữ liệu local, có thể chạy toàn luồng; chọn một bước để giải thích sâu thay vì chỉ thấy script xanh.

Dùng phân bổ thời gian trong [workflow](../00_SETUP_AND_WORKFLOW.md). Gia sư chọn một câu đang kiểm tra và chờ trả lời, không hỏi toàn bộ các bước trong một lượt.

## Bài thực hành

E10: bảng chuyển trạng thái và định nghĩa report; tổng kết chỗ MyBatis còn yếu trước khi chuyển JPA.

Trước thay đổi, chốt yêu cầu, file/DB được tác động và cách kiểm. Ghi dự đoán trước khi chạy; dùng [mẫu nộp bài](../04_EXERCISES.md). Các hành động mô tả ở đây là bài cần làm trong buổi học, không phải kết quả đã thực hiện khi tạo tài liệu.

## Tình huống cần giải thích hoặc kiểm thử

- PENDING -> DELIVERED không đi qua trạng thái hợp lệ.
- Hủy hai lần không được hoàn kho hai lần.
- Ngày tạo đơn khác ngày giao; báo cáo hiện tại đang nhóm theo ngày nào?

Đây là danh sách kiểm cho buổi; AI chọn biến thể và hỏi từng câu. Đọc đáp án có sẵn trong tài liệu không tính là tự nhớ lại.

## Điều kiện qua bài

- [ ] Tự giải thích khóa và idempotency trong luồng trạng thái.
- [ ] Tính được một kết quả report và nói đúng dữ liệu đang đo.
- [ ] Bản đồ MyBatis cập nhật theo bằng chứng, có quyết định nhịp JPA sau khi bàn.

Chỉ đánh dấu khi có bằng chứng. Nếu thiếu, ghi blocker hoặc phần bù; không tự nâng điểm theo số ngày.

## Hai giờ bổ sung nếu còn thời gian

Đọc profile prod và danh sách biến cấu hình, trình cách chạy mà không đưa secret vào Git. Không tự deploy.

## Ôn và checkpoint

Ôn rải rác CRUD, filter COUNT, security và transaction. Nếu lõi chưa vững, bàn giảm bài JPA mở rộng.

Cuối buổi, bàn điểm đã thể hiện, hỗ trợ đã dùng và việc tiếp theo; người học yêu cầu lưu hoặc đồng ý nội dung rồi cập nhật [STATE](../STATE.md) và nối [SESSION_LOG](../SESSION_LOG.md). Lưu tiến độ không tự bao gồm commit/push.

[Danh sách ngày học](README.md) · [Kế hoạch 14 ngày](../01_PLAN_14_DAYS.md)

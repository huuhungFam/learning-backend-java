# Ngày 12 JPA fetch transaction và cách kiểm thử

## Mục tiêu

So sánh fetch plan, transaction và test trên Product/Order trong phạm vi đã học.

## Tài liệu và source cần mở

- [Bài E12 và khác biệt contract](../05_JPA_COMPARISON.md)
- [IntegrationTest JPA](../../01-springboot-jpa/backend/src/test/java/com/learning/IntegrationTest.java)
- [Product entity JPA](../../01-springboot-jpa/backend/src/main/java/com/learning/product/Product.java)
- [ProductRepository JPA](../../01-springboot-jpa/backend/src/main/java/com/learning/product/ProductRepository.java)
- [OrderService JPA](../../01-springboot-jpa/backend/src/main/java/com/learning/order/OrderService.java)
- [ProductServiceTest JPA](../../01-springboot-jpa/backend/src/test/java/com/learning/product/ProductServiceTest.java)
- [OrderServiceTest JPA](../../01-springboot-jpa/backend/src/test/java/com/learning/order/OrderServiceTest.java)
- [application.yml JPA](../../01-springboot-jpa/backend/src/main/resources/application.yml)

Đọc đúng mục tương ứng trong sách JPA khi gặp LAZY, EntityGraph, persistence context và transaction.

Chỉ mở file được nêu khi cần theo luồng; không cần đọc hết sách trước bài.

## Trình tự bốn giờ lõi

1. Ôn điều kiện managed/transaction của ngày 11 bằng ví dụ mới.
2. Theo Product -> Category và query repository. Phân biệt LAZY với fetch plan; đọc nơi có EntityGraph/query thực.
3. Đối chiếu OrderService hai project: ownership, snapshot, thứ tự khóa và rollback.
4. Chọn một test service và một test integration; nói rõ mock chứng minh gì, DB thật mới chứng minh gì.
5. Chốt file rồi tự viết E12: tạo Category, PUT description, GET mới kiểm data.description và field phải giữ nguyên; thêm case name trắng khi đủ quyền. Bài viết test này là đầu ra lõi. Đo query/sửa N+1 là mở rộng; nếu làm, ghi cấu hình và output thật.

Dùng phân bổ thời gian trong [workflow](../00_SETUP_AND_WORKFLOW.md). Gia sư chọn một câu đang kiểm tra và chờ trả lời, không hỏi toàn bộ các bước trong một lượt.

## Bài thực hành

E12: tự viết test round trip Category JPA với case thành công và input sai, rồi giải thích fetch/transaction và hoàn thiện bảng so sánh ngày 11.

Trước thay đổi, chốt yêu cầu, file/DB được tác động và cách kiểm. Ghi dự đoán trước khi chạy; dùng [mẫu nộp bài](../04_EXERCISES.md). Các hành động mô tả ở đây là bài cần làm trong buổi học, không phải kết quả đã thực hiện khi tạo tài liệu.

## Tình huống cần giải thích hoặc kiểm thử

- Gắn LAZY có tự giải quyết N+1 không?
- Test mock không thể chứng minh SQL/lock của PostgreSQL.
- Flush, commit và response thành công không phải cùng một khái niệm.

Đây là danh sách kiểm cho buổi; AI chọn biến thể và hỏi từng câu. Đọc đáp án có sẵn trong tài liệu không tính là tự nhớ lại.

## Điều kiện qua bài

- [ ] Có test E12 do người học viết, chạy thành công và giải thích được các assertion.
- [ ] Tự giải thích quan hệ và cách truy vấn trong file thật.
- [ ] Chỉ ra một điểm tương đồng nghiệp vụ và một khác biệt persistence của Order.
- [ ] Điểm JPA chỉ phản ánh phần đã kiểm, không gán mức cả framework.

Chỉ đánh dấu khi có bằng chứng. Nếu thiếu, ghi blocker hoặc phần bù; không tự nâng điểm theo số ngày.

## Hai giờ bổ sung nếu còn thời gian

Dự đoán query rồi quan sát với cấu hình log local đã bàn. Không commit thay đổi log chứa dữ liệu nhạy cảm.

## Ôn và checkpoint

Ôn Order MyBatis ngày 9–10 và điểm Java/SQL còn yếu trong checkpoint.

Cuối buổi, bàn điểm đã thể hiện, hỗ trợ đã dùng và việc tiếp theo; người học yêu cầu lưu hoặc đồng ý nội dung rồi cập nhật [STATE](../STATE.md) và nối [SESSION_LOG](../SESSION_LOG.md). Lưu tiến độ không tự bao gồm commit/push.

[Danh sách ngày học](README.md) · [Kế hoạch 14 ngày](../01_PLAN_14_DAYS.md)

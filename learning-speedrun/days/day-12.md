# Ngày 12 JPA fetch transaction và cách kiểm thử

## Mục tiêu

Tự viết test ghi rồi đọc lại Category bằng JPA. Giải thích lúc nào dữ liệu liên quan được tải và test đang chứng minh phần nào của hệ thống.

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

Chốt với gia sư phạm vi sửa trước khi làm; ghi dự đoán và kết quả theo [mẫu nộp bài](../04_EXERCISES.md). Đây là yêu cầu thực hành, chưa phải kết quả đã đạt.

## Tình huống cần giải thích hoặc kiểm thử

- Gắn LAZY có tự giải quyết N+1 không?
- Test mock không thể chứng minh SQL/lock của PostgreSQL.
- Flush, commit và response thành công không phải cùng một khái niệm.

Gia sư chọn một tình huống mỗi lượt. Khi kiểm tra tự nhớ, trả lời trước khi xem lời giải.

## Điều kiện qua bài

- [ ] Có test E12 do người học viết, chạy thành công và giải thích được các assertion.
- [ ] Tự giải thích quan hệ và cách truy vấn trong file thật.
- [ ] Chỉ ra một điểm tương đồng nghiệp vụ và một khác biệt persistence của Order.
- [ ] Điểm JPA chỉ phản ánh phần đã kiểm, không gán mức cả framework.

Chỉ đánh dấu khi có bằng chứng. Nếu thiếu, ghi blocker hoặc phần bù; không tự nâng điểm theo số ngày.

## Điểm nhớ sau khi đã tự thử

**Có theo dõi thay đổi không có nghĩa sửa gì cũng tự lưu.**

Xem [ví dụ của ngày 12](../08_EXAMPLES_AND_MEMORY.md#ngày-12-jpa-theo-dõi-object-với-điều-kiện) khi cần một cách giải thích khác. Gặp từ lạ thì tra [bảng từ ngắn](../08_EXAMPLES_AND_MEMORY.md#từ-hay-gặp-trong-bài), không cần học thuộc cả bảng.

**Đóng ví dụ rồi tự trả lời:** Gắn LAZY vào quan hệ có đủ chứng minh danh sách Product chỉ chạy một query không?

Gia sư hỏi câu trên hoặc một biến thể, mỗi lượt một câu. Vừa đọc ví dụ xong chỉ tính là luyện có hỗ trợ; kiểm tra tự nhớ bằng tình huống khác sau quãng học tiếp.

## Hai giờ bổ sung nếu còn thời gian

Dự đoán query rồi quan sát với cấu hình log local đã bàn. Không commit thay đổi log chứa dữ liệu nhạy cảm.

## Ôn và checkpoint

Ôn Order MyBatis ngày 9–10 và điểm Java/SQL còn yếu trong checkpoint.

Cuối buổi, thống nhất kết quả và việc tiếp theo. Khi bạn yêu cầu lưu, cập nhật [STATE](../STATE.md) và [nhật ký](../SESSION_LOG.md); commit/push theo phạm vi đã đồng ý.

[Danh sách ngày học](README.md) · [Kế hoạch 14 ngày](../01_PLAN_14_DAYS.md)

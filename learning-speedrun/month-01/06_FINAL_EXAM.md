# Bài thi cuối kiểm tra mức sẵn sàng ứng tuyển

Đây là **một bài thi nội bộ sáu giờ vào ngày 30**, không phải chuẩn chung của mọi nhà tuyển dụng. Đề mô tả năng lực cần thể hiện; không có lời giải hoặc code mẫu. Contract là đặc tả input/output/lỗi/quyền; fixture là dữ liệu kiểm thử; rubric là bảng tiêu chí chấm. Các từ này giữ cùng nghĩa trong toàn đề.

## Điều kiện mở bài

Đã học các phần lõi và có bằng chứng mốc 7/14/21. Thiếu một phần có thể vẫn làm để chẩn đoán, nhưng không bỏ qua tiêu chí đó khi kết luận.

Trước khi bắt đầu: chốt branch bài thi, commit nền, JDK/DB, file được tác động và thời gian. Không reset/clean, sửa migration cũ hoặc dùng DB chứa dữ liệu cần giữ để làm đề. Dùng fixture/test H2 riêng; phần PostgreSQL chỉ chạy khi môi trường đã sẵn sàng và phạm vi đã chốt.

Nếu người học đã làm đúng feature của đề, chọn biến thể khác nhưng giữ khối lượng/rubric tương đương. Ghi đặc tả cuối cùng trước khi tính giờ; không đổi contract giữa bài. Dữ liệu/số lượng do gia sư chọn mới lúc mở đề và lưu kèm bài nộp.

## Thời lượng sáu giờ đã gồm nghỉ

| Phút | Phần |
| --- | --- |
| 15 | Xác nhận môi trường, commit nền và đặc tả cuối |
| 35 | Java và giải thích độ phức tạp |
| 45 | SQL và thiết kế database |
| 25 | HTTP/mạng và tìm nguyên nhân |
| 150 | API mới và test |
| 30 | Nghỉ chia giữa các phần |
| 40 | Debug, bảo vệ code và so sánh JPA |
| 20 | Đối chiếu bằng chứng, chấm và ghi phần cần bù |

Tổng 360 phút. Ngày thi dùng lịch này thay cho buổi năm giờ; không cộng hai lịch. Nếu phải chia buổi, chốt trước tổng thời gian và ghi việc đã tra giữa hai buổi. Chỉ mở cấu trúc đề không tự chứng minh khả năng.

## Phần A Java 15 điểm

Viết một hàm nhận danh sách dòng đặt hàng gồm productId và quantity; gộp quantity của cùng productId. Gia sư cung cấp input có phần tử trùng, danh sách rỗng và phần tử không hợp lệ.

Contract: productId kiểu Long, quantity kiểu int. Danh sách null hoặc dòng null, productId null/không dương, quantity không dương thì ném IllegalArgumentException; tổng quantity vượt phạm vi int thì ném ArithmeticException, không âm thầm overflow. Kết quả là danh sách các cặp productId/tổng quantity theo lần xuất hiện đầu tiên của ID. Tự chọn class/record và cấu trúc nội bộ, viết test cho ít nhất trường hợp thường, trùng và lỗi.

Giải thích cấu trúc được chọn, không sửa input và độ phức tạp dự kiến. Không cần Spring. Giá trị cụ thể được thay khi mở bài; quy tắc này giữ nguyên trừ khi đã chốt biến thể tương đương trước khi tính giờ.

## Phần B SQL và database 20 điểm

Dùng bản fixture mới do gia sư thay giá trị/quan hệ từ [cấu trúc lab](assets/sql-lab-fixture.sql) khi mở đề. Không dùng nguyên kết quả đã thuộc trong bài luyện. Bản mới phải có customer không có đơn, customer chỉ có đơn không DELIVERED, đơn DELIVERED nhiều item và ít nhất hai ngày tạo đơn. Không xem query mẫu trong lúc làm phần tự nhớ.

1. Giữ mọi customer, trả tổng số đơn mọi trạng thái, số đơn DELIVERED, tổng tiền snapshot của DELIVERED và ngày tạo đơn DELIVERED gần nhất. Người chưa có đơn nào: cả hai count=0, total=0, ngày gần nhất NULL. Người chỉ có đơn chưa DELIVERED: tổng số đơn vẫn được giữ, còn count DELIVERED=0, total=0, ngày gần nhất NULL. Không nhân đôi số đơn khi JOIN items. Đây là biến thể nhiều điều kiện hơn bài luyện đầu tuần.
2. Liệt kê product có product/category active, stock <= ngưỡng; sort stock rồi id, phân trang và query COUNT với cùng điều kiện. Dùng một giá trị ngưỡng khác bài đã học.
3. Thiết kế Publisher là nhà xuất bản: có mã duy nhất, tên bắt buộc, active; mỗi Product có thể chưa có hoặc có một Publisher, mỗi Publisher có nhiều Product. Vẽ PK/FK/UNIQUE/CHECK phù hợp và giải thích chính sách khi ẩn Publisher. Không dùng lại nguyên thiết kế Supplier đã thực hành.
4. Đề xuất một index cho query cụ thể, nêu chi phí và cách dùng EXPLAIN để kiểm chứng. Phân biệt kết quả đo PostgreSQL thật với giả thuyết hoặc H2.

Nộp query, Expected trước khi chạy và Actual. Không chấm “đã chạy” từ câu trả lời viết tay.

## Phần C HTTP và mạng 10 điểm

Gia sư chọn hai tình huống theo [lab mạng](04_NETWORK_LABS.md), đổi URL, cấu hình hoặc headers so với bài đã giải và cung cấp bằng chứng quan sát được:

- Host gọi localhost:8081 bị connection refused.
- Browser gọi lỗi CORS trong khi curl/Postman đọc được.
- App chạy trong Compose không kết nối DB vì dùng địa chỉ của host.
- Có HTTP 401/403/404 hoặc timeout ở proxy.

Với mỗi tình huống: xác định tầng đang có bằng chứng, chọn bước kiểm tiếp và nêu kết quả nào sẽ bác bỏ giả thuyết. Không tự tắt security/CORS/firewall để “sửa nhanh”. Nếu chưa có app/Docker thật, đây là phần phân tích dữ liệu được cấp, không ghi là đã chạy lab đó.

## Phần D API mới và test 45 điểm

### Contract mặc định

Đề xuất feature **GET /api/v1/reports/low-stock**, chưa có trong source bộ học. Chỉ có quyền REPORT_READ mới đọc được. Token thiếu/không hợp lệ bị 401; USER thiếu quyền bị 403; người đủ quyền nhận 200.

| Input | Quy tắc |
| --- | --- |
| threshold | Số nguyên 0–1000, mặc định 5 |
| categoryId | Tùy chọn, nếu có phải dương |
| page | Bắt đầu từ 1, mặc định 1 |
| size | 1–100, mặc định 20 |

Bộ lọc: product active, category active và stock_quantity <= threshold; áp categoryId khi có. Không có kết quả trả content rỗng và totalElements/totalPages bằng 0. categoryId dương nhưng không có dữ liệu phù hợp cũng trả trang rỗng, không tự đổi sang 404.

Trả PageResponse gồm content/page/size/totalElements/totalPages. Mỗi item có id, name, categoryId, categoryName, stockQuantity và price. Sort stockQuantity ASC rồi id ASC để ổn định; COUNT dùng cùng bộ lọc, không LIMIT/OFFSET.

### Phạm vi và đầu ra

- Người học tự viết controller/service/DTO/mapper/XML theo cấu trúc project MyBatis.
- Không cần migration chỉ để thêm endpoint đọc; nếu đề xuất index, bàn lý do và phạm vi trước.
- Không đổi auth hiện có, không mở public write, không phá report sales/daily cũ.
- Viết integration test với fixture độc lập: đủ quyền, thiếu quyền, input sai, threshold biên, active/inactive, sort/page và COUNT.
- Thêm một unit test logic phù hợp nếu service có nhánh đáng kiểm; không dựng test chỉ để đếm đủ số lượng.
- Chạy test mới và vòng hồi quy phù hợp, nộp output thật.

Nếu đã luyện low-stock trước đó, chọn endpoint khác với ít nhất một thay đổi nghiệp vụ thực, không chỉ đổi tên class. Gia sư chốt đặc tả và kết quả mong đợi dùng để kiểm đúng/sai tương ứng trước giờ thi; không dùng rubric mặc định để phạt điều khác contract đã chốt.

## Phần E Debug và bảo vệ 10 điểm

Dựa trên diff thật, giải thích một lựa chọn SQL/DTO/quyền và một test sẽ fail nếu bỏ logic quan trọng. Gia sư đưa một lỗi mới hoặc một bộ output để người học tìm nguyên nhân.

So sánh cách triển khai tương ứng bằng JPA: query/repository, mapping và transaction/fetch. Không yêu cầu viết lại cả feature bằng JPA trong phần này. Chỉ ra file đã sửa, cách chạy và một hạn chế hiện tại.

## Quy tắc hỗ trợ

Trong phần code được tra JavaDoc, tài liệu API và cấu trúc repo. Phải tự chọn logic và tự viết. Gia sư có thể đọc lệnh/log để xác minh nhưng không gợi ý hướng giải trong phần được chấm độc lập.

Nếu người học yêu cầu giải thích/lời giải, có thể chuyển phần đó sang luyện có hỗ trợ và ghi rõ; không từ chối giúp nhưng không ghi là tự làm. Phần A, query B1/B2 và feature D cần bằng chứng độc lập để xét sẵn sàng; nếu đã nhận gợi ý logic hoặc AI viết hộ phần đó, ghi điểm luyện và thi lại phần tương ứng bằng biến thể mới. Tra cú pháp/API hoặc gia sư chỉ thu thập output không tự tính là gợi ý logic. Phần hỏi miệng vẫn hỏi một câu mỗi lượt; không chạy vòng Socratic gợi đáp án trong khi chấm độc lập.

## Bài nộp

Trong [work](work/README.md), lưu đặc tả biến thể, commit nền/diff, code/query/test, lệnh và kết quả đã bỏ secret, thời gian và nguồn đã tra. Gia sư ghi kết quả sau khi xem bằng chứng, không tạo sẵn điểm pass.

Xem [rubric](07_EXAM_RUBRIC.md). Đề và rubric là file có thể đọc được, không giả định bảo mật; nếu đã xem/làm lời giải, dùng biến thể mới để kiểm độc lập.

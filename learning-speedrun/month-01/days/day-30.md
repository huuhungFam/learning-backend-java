# Ngày 30 — Bài thi cuối kiểm tra mức sẵn sàng ứng tuyển

Đây là **một bài thi nội bộ sáu giờ vào ngày 30**, không phải chuẩn chung của mọi nhà tuyển dụng. Đề mô tả năng lực cần thể hiện; không có lời giải hoặc code mẫu. Contract là đặc tả input/output/lỗi/quyền; fixture là dữ liệu kiểm thử; rubric là bảng tiêu chí chấm. Các từ này giữ cùng nghĩa trong toàn đề.

Phiên bản đề: workbook-1. Điền [TXT ngày 30](../answers/day-30.txt); dùng [PROMPT](../PROMPT.md) khi đổi AI. Chưa mở thi thì có thể đọc đề để chuẩn bị nhưng chưa có điểm.

## Điều kiện mở bài

Đã học các phần lõi và có bằng chứng mốc 7/14/21. Thiếu một phần có thể vẫn làm để chẩn đoán, nhưng không bỏ qua tiêu chí đó khi kết luận.

Trước khi bắt đầu: chốt branch bài thi, commit nền, JDK/DB, file được tác động và thời gian. Không reset/clean, sửa migration cũ hoặc dùng DB chứa dữ liệu cần giữ để làm đề. Dùng fixture/test H2 riêng; phần PostgreSQL chỉ chạy khi môi trường đã sẵn sàng và phạm vi đã chốt.

Nếu người học đã làm đúng feature của đề, chọn biến thể khác nhưng giữ khối lượng/rubric tương đương. Ghi đặc tả cuối cùng trước khi tính giờ; không đổi contract giữa bài. Đề có bộ dữ liệu mặc định sẵn; nếu cần biến thể mới thì lưu dữ liệu/đặc tả tương đương trước khi tính giờ.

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

## D30-A — Java 15 điểm

Viết một hàm nhận danh sách dòng đặt hàng gồm productId và quantity; gộp quantity của cùng productId. Dữ liệu mặc định đã có: [(31,2),(42,1),(31,3)], list rỗng, list null, dòng null, (null,1), (0,1), (31,0), (31,-1), và [(31,2147483647),(31,1)] để kiểm tràn số. Nếu dùng biến thể, lưu input thay thế trước giờ thi.

Contract: productId kiểu Long, quantity kiểu int. Danh sách null hoặc dòng null, productId null/không dương, quantity không dương thì ném IllegalArgumentException; tổng quantity vượt phạm vi int thì ném ArithmeticException, không âm thầm overflow. Kết quả là danh sách các cặp productId/tổng quantity theo lần xuất hiện đầu tiên của ID. Tự chọn class/record và cấu trúc nội bộ, viết test cho ít nhất trường hợp thường, trùng và lỗi.

Giải thích cấu trúc được chọn, không sửa input và độ phức tạp dự kiến. Không cần Spring. Giữ input mặc định nếu chưa chốt biến thể tương đương trước khi tính giờ; không cần đợi AI phát thêm dữ liệu để biết yêu cầu bài.

## D30-B — SQL và database 20 điểm

Dùng [fixture đề cuối đã chuẩn bị](../_support/assets/final-exam-fixture.sql), cùng cách mở phiên SQL riêng trong [DB lab](../_support/03_DATABASE_LABS.md). Dữ liệu khác bài luyện, có khách chưa có đơn, khách chỉ có đơn không DELIVERED, đơn nhiều item và nhiều ngày. B2 dùng threshold=6, page=1, size=2 rồi kiểm trang tiếp. Nếu đã học thuộc lời giải của fixture này thì chốt fixture biến thể tương đương trước giờ thi; không xem query mẫu trong phần tự nhớ.

Để nạp đúng dữ liệu đề cuối bằng H2: mở một phiên shell mới theo DB lab, trong khối lệnh đó thay đường dẫn `learning-speedrun/month-01/_support/assets/sql-lab-fixture.sql` bằng `learning-speedrun/month-01/_support/assets/final-exam-fixture.sql`, rồi dán dòng RUNSCRIPT được in ra vào chính shell vừa mở. Không nạp cả hai fixture vào cùng phiên: chúng cùng dùng tên bảng lab_*. Với PostgreSQL, cũng dùng phiên học mới và nạp nội dung đúng file đề cuối.

1. Giữ mọi customer, trả tổng số đơn mọi trạng thái, số đơn DELIVERED, tổng tiền snapshot của DELIVERED và ngày tạo đơn DELIVERED gần nhất. Người chưa có đơn nào: cả hai count=0, total=0, ngày gần nhất NULL. Người chỉ có đơn chưa DELIVERED: tổng số đơn vẫn được giữ, còn count DELIVERED=0, total=0, ngày gần nhất NULL. Không nhân đôi số đơn khi JOIN items. Đây là biến thể nhiều điều kiện hơn bài luyện đầu tuần.
2. Liệt kê product có product/category active, stock <= ngưỡng; sort stock rồi id, phân trang và query COUNT với cùng điều kiện. Dùng một giá trị ngưỡng khác bài đã học.
3. Thiết kế Publisher là nhà xuất bản: có mã duy nhất, tên bắt buộc, active; mỗi Product có thể chưa có hoặc có một Publisher, mỗi Publisher có nhiều Product. Vẽ PK/FK/UNIQUE/CHECK phù hợp và giải thích chính sách khi ẩn Publisher. Không dùng lại nguyên thiết kế Supplier đã thực hành.
4. Đề xuất một index cho query cụ thể, nêu chi phí và cách dùng EXPLAIN để kiểm chứng. Phân biệt kết quả đo PostgreSQL thật với giả thuyết hoặc H2.

Nộp query, Expected trước khi chạy và Actual. Không chấm “đã chạy” từ câu trả lời viết tay.

## D30-C — HTTP và mạng 10 điểm

Dùng hai case mặc định bên dưới theo [lab mạng](../_support/04_NETWORK_LABS.md). Nếu đã giải/luyện đúng case đó, chốt biến thể URL/cấu hình/headers với bằng chứng tương đương trước giờ thi. Những nhóm tình huống có thể dùng:

- Host gọi localhost:8081 bị connection refused.
- Browser gọi lỗi CORS trong khi curl/Postman đọc được.
- App chạy trong Compose không kết nối DB vì dùng địa chỉ của host.
- Có HTTP 401/403/404 hoặc timeout ở proxy.

Hai case mặc định để tự làm mà không cần đợi gia sư phát: (C1) client trên host gọi localhost:8081 nhận connection refused; (C2) browser Origin http://localhost:5173 gọi API nhưng preflight response chỉ có Access-Control-Allow-Origin: http://localhost:3000, trong khi curl gọi API bằng token đủ quyền nhận 200. Đây là dữ liệu giả định để phân tích, không phải đo trên máy người học.

Với mỗi tình huống: xác định tầng đang có bằng chứng, chọn bước kiểm tiếp và nêu kết quả nào sẽ bác bỏ giả thuyết. Không tự tắt security/CORS/firewall để “sửa nhanh”. Nếu chưa có app/Docker thật, đây là phần phân tích dữ liệu được cấp, không ghi là đã chạy lab đó.

## D30-D — API mới và test 45 điểm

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

## D30-E — Debug và bảo vệ 10 điểm

Dựa trên diff thật, giải thích một lựa chọn SQL/DTO/quyền và một test sẽ fail nếu bỏ logic quan trọng. Case debug mặc định (giả định): method mapper dùng @Param("productId") nhưng XML lại bind #{id}; output là Parameter id not found, available parameters [productId,param1]. Hãy tìm nguyên nhân và mô tả cách sửa/kiểm lại trên case đó. Nếu đã giải case này, chốt một lỗi tương đương khác trước khi thi.

So sánh cách triển khai tương ứng bằng JPA: query/repository, mapping và transaction/fetch. Không yêu cầu viết lại cả feature bằng JPA trong phần này. Chỉ ra file đã sửa, cách chạy và một hạn chế hiện tại.

## Quy tắc hỗ trợ

Trong phần code được tra JavaDoc, tài liệu API và cấu trúc repo. Phải tự chọn logic và tự viết. Gia sư có thể đọc lệnh/log để xác minh nhưng không gợi ý hướng giải trong phần được chấm độc lập.

Nếu người học yêu cầu giải thích/lời giải, có thể chuyển phần đó sang luyện có hỗ trợ và ghi rõ; không từ chối giúp nhưng không ghi là tự làm. Phần A, query B1/B2 và feature D cần bằng chứng độc lập để xét sẵn sàng; nếu đã nhận gợi ý logic hoặc AI viết hộ phần đó, ghi điểm luyện và thi lại phần tương ứng bằng biến thể mới. Tra cú pháp/API hoặc gia sư chỉ thu thập output không tự tính là gợi ý logic. Phần hỏi miệng vẫn hỏi một câu mỗi lượt; không chạy vòng Socratic gợi đáp án trong khi chấm độc lập.

## Bài nộp

Điền [answers/day-30.txt](../answers/day-30.txt), lưu code/query/test dưới answers/day-30/ hoặc source backend đã được đồng ý, kèm commit nền/diff, đặc tả cuối, lệnh và kết quả đã bỏ secret, thời gian và nguồn đã tra. Gia sư ghi kết quả sau khi xem bằng chứng, không tạo sẵn điểm pass.

Xem [rubric](../_support/07_EXAM_RUBRIC.md). Đề và rubric là file có thể đọc được, không giả định bảo mật; nếu đã xem/làm lời giải, dùng biến thể mới để kiểm độc lập.

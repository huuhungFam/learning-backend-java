# Ví dụ để hiểu và cách ôn

Dùng cùng cửa hàng bán sách để nối kiến thức Java, SQL và HTTP. Mỗi lần chỉ đổi một điều kiện rồi dự đoán điều xảy ra. Các ID và số tiền bên dưới là minh họa, chưa được ghi vào DB; khi thực hành dùng dữ liệu của bài đã chốt.

## Giải thích một ý mới thế nào

Sau chẩn đoán ban đầu, khi gặp kiến thức mới, gia sư giải thích ngắn nó làm gì và khi nào cần dùng, rồi mở đúng một ví dụ nhỏ. Không bắt người học đoán thuật ngữ chưa được giới thiệu. Với bài kiểm tra tự nhớ hoặc bài thi, hỏi trước khi mở ví dụ/lời giải.

Một lời giải thích nên có: tình huống cụ thể, cơ chế, dữ liệu trước/sau và một điều dễ hiểu nhầm. Ví dụ chỉ minh họa cơ chế; bài người học tự làm dùng dữ liệu hoặc yêu cầu khác. Khi kẹt, gợi ý từng nấc thay vì đưa cả module hoàn chỉnh.

Chốt một câu nhớ, rồi yêu cầu giải thích lại bằng lời của người học. Câu trả lời cần nêu được điều kiện và lý do; nói đúng khẩu quyết chưa chứng minh đã hiểu.

## Tìm ví dụ theo ngày đang học

[Thư viện ví dụ theo chủ đề](references/EXAMPLES_BY_TOPIC.md) thuộc bộ học này. Chỉ mở mục được liên kết dưới đây khi tới chủ đề. Tiến độ xem [lịch 30 ngày](01_PLAN_30_DAYS.md).

| Ngày hiện tại | Ví dụ nên mở |
| --- | --- |
| 1, 8 | [Luồng request](references/EXAMPLES_BY_TOPIC.md#một-request-đi-qua-những-ai) |
| 2 | [Object và dữ liệu trong DB](references/EXAMPLES_BY_TOPIC.md#object-giống-tờ-nháp-trong-ram) |
| 9 | [Mapper, tham số và ID sinh ra](references/EXAMPLES_BY_TOPIC.md#mybatis-có-địa-chỉ-để-tìm-câu-sql) |
| 10 | [Xóa mềm](references/EXAMPLES_BY_TOPIC.md#xóa-mềm-là-cất-khỏi-kệ), [mã HTTP](references/EXAMPLES_BY_TOPIC.md#mã-lỗi-là-biển-chỉ-đường) |
| 11 | [Phân trang](references/EXAMPLES_BY_TOPIC.md#trang-hiện-tại-khác-tổng-kết-quả) |
| 13, 26 | [Test bắt được lỗi](references/EXAMPLES_BY_TOPIC.md#test-phải-đụng-đúng-chỗ-có-thể-sai) |
| 15–16 | [Access và refresh](references/EXAMPLES_BY_TOPIC.md#hai-loại-token-có-hai-cửa-dùng), [User và Customer](references/EXAMPLES_BY_TOPIC.md#user-và-customer-là-hai-hồ-sơ-khác-mục-đích) |
| 17–19 | [Rollback và lock](references/EXAMPLES_BY_TOPIC.md#transaction-giữ-các-bước-ghi-đi-cùng-nhau), [giá snapshot và hủy đơn](references/EXAMPLES_BY_TOPIC.md#đơn-cũ-giữ-giá-cũ) |
| 20–22 | [Khác biệt API](references/EXAMPLES_BY_TOPIC.md#cùng-nghiệp-vụ-nhưng-khác-hợp-đồng-api), [JPA theo dõi entity](references/EXAMPLES_BY_TOPIC.md#jpa-theo-dõi-object-với-điều-kiện) |

## Các cặp cần phân biệt

| Cặp | Câu gợi nhớ | Tình huống tự thử |
| --- | --- | --- |
| Object / DB | Tờ nháp khác sổ kho đã lưu | Chỉ setter có làm MyBatis UPDATE không? |
| Generated key / affected rows | ID mới khác số dòng vừa ghi | Insert một dòng ID 42 trả gì? |
| Validation / constraint | Soát phiếu khác ràng buộc sổ kho | Request hợp lệ nhưng mã trùng xử lý ở đâu? |
| Content / COUNT | Trang đang xem khác cả tập lọc | size=2 có 5 kết quả thì trang 3 thế nào? |
| Transaction / lock | Chốt một lượt ghi khác phối hợp nhiều người ghi | Có transaction đã đủ ngăn bán vượt kho chưa? |
| Access / refresh | Gọi việc khác xin thẻ mới | Token cũ sau rotation dùng ở đâu? |
| User / Customer | Danh tính đăng nhập khác hồ sơ mua hàng | Biết ID có phải là chủ không? |
| TCP / HTTP | Mở được cửa khác làm đúng việc | Port mở nhưng API 404 thì kiểm gì? |
| Host / container localhost | Đứng ở đâu thì localhost ở đó | App trong container dùng localhost:5433 có đúng không? |
| CORS / authorization | Browser đọc response khác quyền nghiệp vụ | Postman được có chứng minh browser được không? |
| H2 / PostgreSQL | Logic nhanh khác bằng chứng DB thật | Test H2 có chứng minh plan PostgreSQL không? |
| JPA managed / detached | Có theo dõi thay đổi phải đúng trạng thái | Setter trên detached entity đã commit chưa? |

Mỗi câu nhớ cần điều kiện trong source. Ví dụ “sổ kho đã lưu” chỉ có nghĩa thay đổi đã commit thành công; có generated key hoặc đã chạy SQL chưa đủ để kết luận đó.

## Ba ví dụ có dữ liệu trước và sau

Gia sư mở đúng ví dụ đang học, sau chẩn đoán; đây không phải lời giải cho ticket hoặc đề thi.

### Java và MyBatis: sửa tờ nháp

Hai biến `a` và `b` cùng trỏ một object Category. Gọi `a.setName("Stationery")`, chưa có lệnh ghi DB nào khác trong ví dụ:

| Nơi quan sát | Trước setter | Sau setter |
| --- | --- | --- |
| `a.getName()` | Books | Stationery |
| `b.getName()` | Books | Stationery |
| Tên trong dòng DB | Books | Books |

Hai biến thấy chung thay đổi vì vẫn là cùng object. Với MyBatis trong repo, cần lời gọi mapper chạy UPDATE và transaction commit thành công để kết luận DB đã lưu tên mới.

**Điểm nhớ: chung object thì thấy chung thay đổi; DB cần đường ghi riêng.** Ví dụ này không áp nguyên sang entity JPA đang được quản lý.

### Phân trang: cùng một tập, xem từng phần

Giả sử sau bộ lọc có đúng năm sản phẩm, ID theo thứ tự đã chốt là 41, 42, 43, 44, 45. Với size=2 và page=3, bỏ qua bốn dòng đầu, content chứa ID 45. totalElements vẫn là 5, totalPages là 3 và offset là 4.

**Điểm nhớ: lật trang chỉ đổi phần đang xem.** COUNT phải đếm toàn bộ tập đã lọc; nếu dữ liệu không đổi, nó không giảm còn 1 chỉ vì trang cuối có một dòng. Thứ tự cần ổn định, có ID để phân xử khi các giá trị sort bằng nhau.

### Giá snapshot: giữ giá lúc đặt

Đặt ba cuốn sổ, giá mỗi cuốn 8.00. Dòng đơn giữ unitPrice=8.00 và thành tiền 24.00. Sau đó Product đổi giá thành 12.00; dòng đơn cũ vẫn có thành tiền 24.00 vì tính từ giá snapshot, không lấy lại giá hiện tại.

**Điểm nhớ: đơn cũ giữ giá lúc mua.** Source dùng BigDecimal để tính tiền; trong Java cần tạo giá trị thập phân phù hợp, không coi phép tính minh họa là lý do dùng double.

## Ví dụ ngắn sau lần tự thử SQL

**Một hóa đơn có hai dòng hàng vẫn chỉ là một đơn.** Ví dụ chỉ có đơn A gồm hai item và đơn B gồm một item: JOIN đơn với item tạo ba dòng, nhưng số đơn là hai. Trước khi COUNT hoặc SUM, nói rõ đang đếm đơn hay dòng hàng; tổng tiền phải cộng đúng quantity × giá snapshot của từng item. COUNT(DISTINCT order_id) không tự sửa mọi lỗi SUM do JOIN sai.

Ví dụ hai dòng hàng của A đều có thành tiền 10.00: tổng phải là 20.00. Dùng SUM(DISTINCT thành_tiền) chỉ còn 10.00 vì nó bỏ giá trị bằng nhau, không phân biệt hai dòng hàng hợp lệ. Không dùng cách đó để che việc JOIN nhân dòng.

Sau ví dụ, đóng tài liệu và thử dữ liệu khác: một customer chưa có đơn và một customer chỉ có đơn PENDING. Tự dự đoán số đơn DELIVERED, tổng tiền DELIVERED và lý do vẫn phải giữ cả hai customer.

## Từ cần tra khi gặp

Chỉ đọc hàng liên quan đến bài đang học; tên kỹ thuật được giữ lại để đối chiếu source.

| Từ | Hiểu trong bộ học này |
| --- | --- |
| Expected / Actual | Kết quả mong đợi viết trước khi chạy / kết quả thực tế quan sát sau khi chạy |
| Contract | Đặc tả đã chốt: input, output, lỗi và quyền của API |
| Fixture | Dữ liệu và bối cảnh chuẩn bị để làm bài hoặc kiểm thử |
| DTO / model | Object chuyển dữ liệu vào/ra / object biểu diễn dữ liệu đang xử lý; không mặc định là bảng DB |
| Dependency injection, DI | Spring cấp object mà một thành phần cần dùng, thường qua constructor trong repo |
| PK / FK | Khóa chính nhận diện dòng / khóa ngoại giữ quan hệ tham chiếu hợp lệ |
| UNIQUE / CHECK | Ràng buộc không trùng / ràng buộc điều kiện trên dữ liệu; cần đọc thêm NOT NULL khi kiểm dữ liệu thiếu |
| Schema / migration | Cấu trúc DB / bước thay đổi cấu trúc có phiên bản, được Flyway theo dõi |
| Index / EXPLAIN | Cấu trúc hỗ trợ tìm dữ liệu / cách xem DB dự định thực hiện query |
| Snapshot / rollback / lock | Dữ liệu chốt ở một thời điểm / hoàn tác thay đổi chưa commit / khóa phối hợp truy cập đồng thời |
| Managed / detached | Entity đang thuộc vùng theo dõi thay đổi của JPA (persistence context) / entity đã rời vùng theo dõi đó |
| Flush / commit | Đồng bộ thay đổi thành lệnh SQL tới DB / chốt transaction thành công; flush chưa bảo đảm đã commit |
| Assertion / round trip | Điều kiện test kiểm đúng sai / ghi rồi đọc lại bằng request mới để đối chiếu |
| Diff / regression / CI | Phần thay đổi / kiểm lại hành vi cũ / quy trình kiểm tự động khi có sự kiện đã cấu hình |
| Ticket / lát cắt | Một yêu cầu cần hoàn thành / một luồng nhỏ chạy xuyên từ HTTP tới DB và có test |

Các từ HTTP và Docker được giải nghĩa ngay trong [lab mạng](04_NETWORK_LABS.md). Khi còn từ chưa rõ, gia sư giải thích bằng một ví dụ rồi quay lại bài đang làm.

## Ôn trong phần thời gian đã có

Nhịp gợi ý cho một ý quan trọng: cuối buổi, buổi kế tiếp, rồi sau khoảng ba và bảy buổi. Ví dụ học phân trang ở ngày 11 có thể ôn lại ở ngày 12, 14 và 18. Đây là cách phân bổ cho bộ học, không phải lịch tối ưu đã được chứng minh riêng cho mọi người học Java.

Trong 20 phút nhớ lại đầu buổi, chọn tối đa 2–3 ý đã học cần ôn, hỏi lần lượt; không ôn lại cả danh sách. Ngày 1 chưa có bài cũ thì dùng thời gian đó cho chẩn đoán. Cuối buổi dùng phần giải thích lại đã có; không cộng thêm giờ.

Mỗi lần ôn: đóng ghi chú, trả lời bằng lời hoặc viết kết quả dự đoán, rồi mới so với source/output. Dùng dữ liệu mới và hỏi lý do thay vì chỉ “có/không”. Gia sư hỏi một câu và chờ; câu ôn trong file ngày là gợi ý, cần đổi tình huống khi kiểm lại.

Nếu quên: cho một gợi ý nhỏ, nói rõ chỗ sai, rồi thử tình huống tương đương sau quãng khác. Ghi là có hỗ trợ nếu đã xem cách làm. Các mốc 7/14/21/30 vẫn dùng bài mới.

Khi yêu cầu lưu, ghi ngắn theo [mẫu bài làm](PRACTICE_FILES.md): ý chính, lỗi dễ nhầm, dự đoán/thực tế, hỗ trợ đã dùng và ý cần ôn tiếp.

Lần vừa đọc ví dụ là có hỗ trợ. Câu nhớ người học tự diễn đạt và lỗi thực tế chỉ được ghi khi có thật; không tự chấm “nhớ lâu” từ việc gật đầu.

## Cơ sở của cách ôn

Nghiên cứu [Roediger và Karpicke (2006)](https://pubmed.ncbi.nlm.nih.gov/16507066/) ghi nhận lợi ích của việc tự nhớ lại với kiểm tra sau một quãng, so với chỉ đọc lại trong thí nghiệm của họ. [Cepeda và cộng sự (2008)](https://pubmed.ncbi.nlm.nih.gov/19076480/) cho thấy hiệu quả khoảng cách ôn còn phụ thuộc khoảng thời gian đến lần kiểm tra. Bộ học áp dụng hai ý này vào câu hỏi và bài thực hành; năng lực Java vẫn phải kiểm bằng code, query và test thật.

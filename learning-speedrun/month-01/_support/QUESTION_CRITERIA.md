# Tiêu chí chấm theo mã câu

Phiên bản workbook-1. Dùng khi chấm sau khi người học nộp. Đây là tiêu chí, không phải lời giải. Mỗi mã phải được nhận xét riêng theo GRADING_GUIDE; không suy ra câu chưa nộp là sai. Ngày 30 dùng rubric 100 điểm riêng.

## D01-Q01

Giải thích tham chiếu và thay đổi cùng object; ghi mức tự nhớ trước khi học.

## D01-Q02

Giữ khách không có đơn, phân biệt dòng JOIN với số đơn, chưa yêu cầu SQL hoàn chỉnh.

## D01-Q03

Phân biệt địa chỉ máy, cổng dịch vụ và đường dẫn HTTP.

## D01-Q04

Phân biệt Maven test/H2/MockMvc với server HTTP đang lắng nghe.

## D01-Q05

Tự diễn đạt cơ chế với điều kiện áp dụng; nếu vừa xem ví dụ ghi là có hỗ trợ.

## D01-LAB01

Đúng JDK/thư mục; có output test hoặc lý do bị chặn; sơ đồ gắn đúng các lớp. Test có sẵn chỉ chứng minh setup, không chứng minh tự viết nghiệp vụ.

## D02-Q01

Phân biệt field, constructor và method; không đòi Spring hay bảng DB.

## D02-Q02

Nhận diện null và blank, mô tả lỗi dereference thay vì coi mọi dữ liệu thiếu giống nhau.

## D02-Q03

Nêu vai trò/biên API và nguy cơ lộ dữ liệu, không đồng nhất DTO với bảng.

## D02-Q04

Theo constructor injection trong source, phân biệt tạo dependency với gọi DB.

## D02-Q05

Tự diễn đạt cơ chế với điều kiện áp dụng; nếu vừa xem ví dụ ghi là có hỗ trợ.

## D02-LAB01

Java chạy độc lập; mô tả đúng tham chiếu; có contract dữ liệu thiếu và kiểm tra tương ứng; không tự gán rằng DB đã đổi.

## D03-Q01

Lựa chọn gắn với yêu cầu, không khẳng định một cấu trúc luôn nhanh nhất.

## D03-Q02

Phân biệt identity với equality và contract hash collection.

## D03-Q03

Nêu thời gian/bộ nhớ theo n và tính trung bình của hash lookup.

## D03-Q04

Chỉ ra method/source, empty khác kết quả hợp lệ và exception đi tiếp ra sao.

## D03-Q05

Tự diễn đạt cơ chế với điều kiện áp dụng; nếu vừa xem ví dụ ghi là có hỗ trợ.

## D03-LAB01

Đúng contract, thứ tự và case lỗi; kiểm có assertion/đối chiếu giá trị; tự giải thích cấu trúc và độ phức tạp.

## D04-Q01

Đối chiếu hai cờ active thay vì chỉ nhìn Product.

## D04-Q02

Hiểu dòng mở rộng NULL và ý nghĩa COUNT, không cần thuộc số của ví dụ.

## D04-Q03

Giải thích giữ hàng bên trái, không yêu cầu một cách viết SQL duy nhất.

## D04-Q04

Phân biệt đơn/dòng hàng và đề xuất cách tổng hợp không nhân bản.

## D04-Q05

Tự diễn đạt cơ chế với điều kiện áp dụng; nếu vừa xem ví dụ ghi là có hỗ trợ.

## D04-LAB01

Có SQL/output thật, giữ nhóm 0, xử lý NULL và đếm đúng; H2 không được ghi thành bằng chứng PostgreSQL.

## D05-Q01

Đọc tính nullable/unique thật trong migration, không đoán từ tên class.

## D05-Q02

Vai trò định danh và quy tắc mã duy nhất, không gộp mọi khóa thành tên.

## D05-Q03

Nêu bất nhất cập nhật và phân biệt dữ liệu lịch sử có chủ đích.

## D05-Q04

Ví dụ phù hợp từng constraint, nhận ra DB không thay toàn bộ validation.

## D05-Q05

Tự diễn đạt cơ chế với điều kiện áp dụng; nếu vừa xem ví dụ ghi là có hỗ trợ.

## D05-LAB01

Thiết kế đủ PK/UNIQUE/NOT NULL; có bằng chứng constraint, giải thích ranh giới transaction và giữ DB ứng dụng nguyên trạng.

## D06-Q01

Phân biệt đường dẫn và query string, không gộp cổng vào path.

## D06-Q02

Nhận biết hosts/cache/loopback và DNS, không khẳng định mọi request đều hỏi DNS.

## D06-Q03

Dựa bằng chứng kết nối/HTTP, không quy tất cả cho Java.

## D06-Q04

Phân biệt an toàn kết nối, tính sẵn sàng cổng và nghiệp vụ.

## D06-Q05

Tự diễn đạt cơ chế với điều kiện áp dụng; nếu vừa xem ví dụ ghi là có hỗ trợ.

## D06-LAB01

Phân biệt các tầng và giới hạn bằng chứng; có output thật hoặc nhãn phân tích tình huống, không tự tắt firewall/security.

## D07-Q01

Giải thích theo contract, không chỉ gọi tên collection.

## D07-Q02

Phân biệt cardinality, số đơn và dòng nối.

## D07-Q03

Nêu đúng tham chiếu và chính sách cần đọc trong schema.

## D07-Q04

Tận dụng bằng chứng HTTP và quyền, không nhầm CORS với tất cả 403.

## D07-Q05

Tự diễn đạt cơ chế với điều kiện áp dụng; nếu vừa xem ví dụ ghi là có hỗ trợ.

## D07-LAB01

Đúng ba contract Java/SQL/mạng; bằng chứng tự làm và chạy thật tách riêng; mốc 7 chưa thay bài thi cuối.

## D08-Q01

Theo constructor thực tế, không dựng connection trong controller.

## D08-Q02

Phân biệt path/query/header/body và @Valid trên DTO.

## D08-Q03

Đọc pipeline security/validation và ngữ cảnh đủ quyền.

## D08-Q04

Chỉ đúng handler/exception và status, không tự tạo contract mới.

## D08-Q05

Tự diễn đạt cơ chế với điều kiện áp dụng; nếu vừa xem ví dụ ghi là có hỗ trợ.

## D08-LAB01

Sơ đồ đúng nguồn, có kiểm chứng thành công/validation hoặc phần bị chặn; hiểu thứ tự và trách nhiệm các lớp.

## D09-Q01

Ghép đúng method–statement–parameter trong source.

## D09-Q02

Nhận diện giá trị bind và identifier, tránh ghép raw input thành SQL.

## D09-Q03

Theo resultMap/alias/config thật, không mặc định tên luôn tự khớp.

## D09-Q04

Phân biệt generated value, object và dữ liệu đã commit.

## D09-Q05

Tự diễn đạt cơ chế với điều kiện áp dụng; nếu vừa xem ví dụ ghi là có hỗ trợ.

## D09-LAB01

Mapping bám source; bind/mapping/affected rows/generated key được phân biệt; có query chạy và không gán commit từ ID.

## D10-Q01

Bám controller, phân biệt public read với quyền ghi.

## D10-Q02

Giải thích round trip và nguy cơ dữ liệu chưa lưu đúng.

## D10-Q03

Phân biệt thao tác xóa thành công với API đọc tài nguyên không hiển thị.

## D10-Q04

Assertion gắn yêu cầu thực, không chỉ đếm số test.

## D10-Q05

Tự diễn đạt cơ chế với điều kiện áp dụng; nếu vừa xem ví dụ ghi là có hỗ trợ.

## D10-LAB01

Round trip và soft delete đúng contract; test có giá trị bắt lỗi; bằng chứng quyền/validation và bảo toàn dữ liệu rõ ràng.

## D11-Q01

Hiểu phân trang 1-based, offset và tổng tập lọc.

## D11-Q02

Giữ đủ ba trạng thái và không tự mặc định lọc hết hàng.

## D11-Q03

Nêu sự lệch content/metadata với fixture cụ thể.

## D11-Q04

Thứ tự ổn định và sort allowlist, không bind identifier tùy ý.

## D11-Q05

Tự diễn đạt cơ chế với điều kiện áp dụng; nếu vừa xem ví dụ ghi là có hỗ trợ.

## D11-LAB01

Đúng đặc tả ba trạng thái, validation, giữ behavior cũ, mapping/count/sort và test có assertion dữ liệu.

## D12-Q01

Gắn WHERE/ORDER BY với index, kiểm index hiện có trước khi thêm.

## D12-Q02

Nhận biết estimated/actual và tác dụng thực thi.

## D12-Q03

Nêu tradeoff đọc/ghi, không đề xuất index mọi cột.

## D12-Q04

Giải thích hình thức tìm kiếm và nhu cầu đo plan/dữ liệu.

## D12-Q05

Tự diễn đạt cơ chế với điều kiện áp dụng; nếu vừa xem ví dụ ghi là có hỗ trợ.

## D12-LAB01

Đề xuất có lý do, đọc đúng estimated/actual, không biến giả thuyết hoặc H2 thành số đo PostgreSQL.

## D13-Q01

Có cả dữ liệu được giữ và bị loại, kiểm content/metadata.

## D13-Q02

Phân biệt service logic với XML/DB/transaction thật.

## D13-Q03

Một trình tự debug dựa bằng chứng, không đổi expected để test xanh.

## D13-Q04

Fixture độc lập/tái hiện và môi trường test được nêu rõ.

## D13-Q05

Tự diễn đạt cơ chế với điều kiện áp dụng; nếu vừa xem ví dụ ghi là có hỗ trợ.

## D13-LAB01

Assertion bắt yêu cầu thật, fixture tái hiện, giải thích failure; không chấm từ số test đơn thuần.

## D14-Q01

Đặc tả kiểm được, không tự mở rộng dữ liệu/quyền.

## D14-Q02

Các case phân biệt được ba trạng thái filter và active.

## D14-Q03

Phạm vi source hợp lý, giữ behavior cũ.

## D14-Q04

Chọn theo ảnh hưởng thay đổi, không mặc định chỉ chạy test mới.

## D14-Q05

Tự diễn đạt cơ chế với điều kiện áp dụng; nếu vừa xem ví dụ ghi là có hỗ trợ.

## D14-LAB01

Tự làm trọn luồng, ba trạng thái và NULL/blank đúng theo dấu cách ASCII U+0020 đã chốt, COUNT/validation/hồi quy có bằng chứng, không lấy chép bài làm kiểm độc lập.

## D15-Q01

Phân biệt xác minh mật khẩu/cấp token với xác thực token.

## D15-Q02

Vai trò hash và dữ liệu nhạy cảm, không nộp token/password.

## D15-Q03

Theo rotation/lock/transaction, không kết luận an toàn chỉ từ code một request.

## D15-Q04

Bám kiểm trạng thái/quyền thực tế thay vì chỉ decode JWT.

## D15-Q05

Tự diễn đạt cơ chế với điều kiện áp dụng; nếu vừa xem ví dụ ghi là có hỗ trợ.

## D15-LAB01

Hai loại token không bị dùng lẫn, rotation/logout đúng source, bằng chứng không chứa secret và không khẳng định concurrency từ một lượt gọi.

## D16-Q01

Không tin userId do client tự khai để quyết ownership.

## D16-Q02

Theo GET /orders/{id} tới OrderService: có quyền ORDER_READ_ALL hoặc kiểm chủ đơn theo danh tính hiện tại. Đọc đúng permission và nhánh kiểm chủ đơn trong source; phân biệt đã đăng nhập với quyền đọc tài nguyên khác chủ.

## D16-Q03

So scheme/host/port, không coi cùng máy là cùng origin.

## D16-Q04

Tách chính sách browser và xác thực/quyền backend.

## D16-Q05

Tự diễn đạt cơ chế với điều kiện áp dụng; nếu vừa xem ví dụ ghi là có hỗ trợ.

## D16-LAB01

Không bỏ ownership, phân biệt lỗi quyền/CORS và bằng chứng browser so với curl; test kiểm tài nguyên khác chủ.

## D17-Q01

Theo source và ranh giới tin cậy giá.

## D17-Q02

Tính theo từng dòng, giữ số thập phân và quantity.

## D17-Q03

Nhận biết sai số nhị phân đầu vào, không coi mọi constructor tương đương.

## D17-Q04

Phân biệt behavior Order hiện có với bài Java gộp dữ liệu độc lập.

## D17-Q05

Tự diễn đạt cơ chế với điều kiện áp dụng; nếu vừa xem ví dụ ghi là có hỗ trợ.

## D17-LAB01

Snapshot không chạy theo giá mới, tính tiền/quantity đúng, đủ bằng chứng đọc mới và không gửi giá client làm nguồn tính.

## D18-Q01

Kho/order/detail rollback cùng ranh giới đã đọc.

## D18-Q02

Phân biệt phạm vi DB transaction với side effect ngoài.

## D18-Q03

Giải thích race, không coi annotation là cơ chế chống mọi tranh chấp.

## D18-Q04

Đúng mức isolation và không áp kết luận từ H2 sang PostgreSQL.

## D18-Q05

Tự diễn đạt cơ chế với điều kiện áp dụng; nếu vừa xem ví dụ ghi là có hỗ trợ.

## D18-LAB01

Rollback và lịch cạnh tranh đúng, phân biệt đã chạy với lý luận, không suy ra PostgreSQL lock từ H2 xanh.

## D19-Q01

Đọc enum/source, không tự cho phép mọi cạnh.

## D19-Q02

Không hoàn lặp, gắn điều kiện trạng thái chứ không chỉ cộng số.

## D19-Q03

Phân biệt status, created_at, UTC và thanh toán.

## D19-Q04

Lọc dòng khác lọc nhóm, ngưỡng áp sau SUM.

## D19-Q05

Tự diễn đạt cơ chế với điều kiện áp dụng; nếu vừa xem ví dụ ghi là có hỗ trợ.

## D19-LAB01

SUM/snapshot/HAVING đúng, không nhầm thời điểm hay thanh toán; invariant kho và lỗi chuyển trạng thái có bằng chứng.

## D20-Q01

Phân biệt mapper XML, repository/entity và MapStruct.

## D20-Q02

Dùng đúng controller, không bê assertion/permission từ backend kia.

## D20-Q03

Bám annotation/source, không coi có ID là commit.

## D20-Q04

Tách cấu hình issuer/key/quyền và backend đích.

## D20-Q05

Tự diễn đạt cơ chế với điều kiện áp dụng; nếu vừa xem ví dụ ghi là có hỗ trợ.

## D20-LAB01

Đúng JDK21 và contract hai project, luồng mapping/persistence rõ; output được phân biệt với phần chỉ đọc.

## D21-Q01

Nêu permission và ownership theo source, không chỉ JWT hợp lệ.

## D21-Q02

Kiểm nhiều bảng và ranh giới commit/rollback.

## D21-Q03

Dựa tầng đã xác minh và chứng cứ token/quyền, không sửa DNS mò.

## D21-Q04

Theo entity/repository/response/quyền thực, không đọc thuộc tên lớp.

## D21-Q05

Tự diễn đạt cơ chế với điều kiện áp dụng; nếu vừa xem ví dụ ghi là có hỗ trợ.

## D21-LAB01

Bằng chứng độc lập từng phần, query giữ 0/NULL, hiểu khác contract JPA, nêu đúng giới hạn môi trường.

## D22-Q01

Trạng thái entity/context và thao tác đưa thay đổi vào transaction.

## D22-Q02

Phân biệt flush và commit, quan sát đúng transaction/connection.

## D22-Q03

Phân tích fetch plan và số query, không tự gán LAZY luôn an toàn.

## D22-Q04

Dẫn repository cụ thể và dữ liệu liên quan, tránh đoán từ tên annotation.

## D22-Q05

Tự diễn đạt cơ chế với điều kiện áp dụng; nếu vừa xem ví dụ ghi là có hỗ trợ.

## D22-LAB01

Test round trip do người học viết bắt lỗi cập nhật thật; auth/fixture độc lập; fetch và giới hạn đo được giải thích đúng.

## D23-Q01

Phân biệt host5433 và service postgres5432 theo cấu hình.

## D23-Q02

Hiểu network namespace và nơi đứng của client.

## D23-Q03

Chẩn đoán dựa quan sát, không coi tăng timeout là chữa nguyên nhân.

## D23-Q04

Phân biệt tầng proxy/app/downstream và bước kiểm có thể bác bỏ.

## D23-Q05

Tự diễn đạt cơ chế với điều kiện áp dụng; nếu vừa xem ví dụ ghi là có hỗ trợ.

## D23-LAB01

Địa chỉ đúng nơi đứng, lỗi phân loại có bằng chứng, không sửa config mò hoặc tuyên bố đo thật từ tình huống giả định.

## D24-Q01

Lịch sử/checksum và migration mới thay sửa file đã áp dụng.

## D24-Q02

Kế hoạch dữ liệu/backfill và ràng buộc theo thứ tự, không mặc định bảng rỗng.

## D24-Q03

Phân biệt clean install với upgrade và giữ dữ liệu.

## D24-Q04

Đọc phạm vi test thật, không tự gán đã kiểm DB khác.

## D24-Q05

Tự diễn đạt cơ chế với điều kiện áp dụng; nếu vừa xem ví dụ ghi là có hỗ trợ.

## D24-LAB01

Kế hoạch upgrade và tạo mới nhất quán, không sửa lịch sử/đụng DB cần giữ; SQL/output/giới hạn được tách rõ.

## D25-Q01

Thiết kế khớp đặc tả, chưa tự thêm quan hệ Product.

## D25-Q02

Contract kiểm được, status/body/ẩn được thống nhất trước code.

## D25-Q03

Không lệch metadata, quy tắc tìm mã/tên và ẩn được làm rõ.

## D25-Q04

Có trình tự thực hiện/test và điểm dừng trong quỹ giờ.

## D25-Q05

Tự diễn đạt cơ chế với điều kiện áp dụng; nếu vừa xem ví dụ ghi là có hỗ trợ.

## D25-LAB01

Contract đủ để tiếp tục bằng agent khác; phạm vi code được ghi, test plan bao phủ và có bằng chứng slice nếu đã triển khai.

## D26-Q01

Chỉ rõ file thật, không tự dựng feature để lấy bằng chứng.

## D26-Q02

Bám đặc tả ngày 25, không thay status theo ý grader.

## D26-Q03

Assertion dữ liệu/tổng chính xác, không chỉ status200.

## D26-Q04

Phân biệt đóng góp, hỗ trợ và phần cần kiểm lại.

## D26-Q05

Tự diễn đạt cơ chế với điều kiện áp dụng; nếu vừa xem ví dụ ghi là có hỗ trợ.

## D26-LAB01

Feature và test theo đúng bản contract, có regression, tự làm được ghi trung thực và thiếu sót có thể tiếp tục.

## D27-Q01

Hướng dẫn đủ tái hiện, token/password được bỏ khỏi bằng chứng.

## D27-Q02

Phân biệt file local/commit/remote và phạm vi stage.

## D27-Q03

Đúng push main/master và pull_request theo file, không tự tuyên bố CI pass.

## D27-Q04

Địa chỉ/cổng/context đúng, không dùng chung localhost mù quáng.

## D27-Q05

Tự diễn đạt cơ chế với điều kiện áp dụng; nếu vừa xem ví dụ ghi là có hỗ trợ.

## D27-LAB01

Người khác chạy lại được; diff đúng phạm vi, bằng chứng test/CI không bị đánh đồng, demo giải thích được quyết định.

## D28-Q01

Bằng chứng gắn đóng góp thực, không tự nhận toàn bộ repo là tự xây.

## D28-Q02

Contract rõ, cấu trúc và độ phức tạp có lý do; chưa yêu cầu một cách tokenize duy nhất.

## D28-Q03

Giữ dòng 0/NULL đúng, không chỉ học thuộc định nghĩa.

## D28-Q04

Nêu điều đã quan sát khác điều suy đoán, không bịa sự cố production.

## D28-Q05

Tự diễn đạt cơ chế với điều kiện áp dụng; nếu vừa xem ví dụ ghi là có hỗ trợ.

## D28-LAB01

JD có nguồn/thời điểm, CV trung thực, khoảng thiếu được nêu và câu trả lời dựa bằng chứng.

## D29-Q01

Tập lọc và nhóm 0 đúng, chuẩn bị cho report mới chứ không low-stock.

## D29-Q02

Hai điều kiện không bị đánh đồng, fixture/expected rõ.

## D29-Q03

Không tắt security, phân biệt đăng nhập với quyền REPORT_READ.

## D29-Q04

Ghi mức hỗ trợ và biến thể kiểm lại, không nâng điểm từ hiểu sau lời giải.

## D29-Q05

Tự diễn đạt cơ chế với điều kiện áp dụng; nếu vừa xem ví dụ ghi là có hỗ trợ.

## D29-LAB01

Task khác Supplier/low-stock, aggregate/NULL/quyền/test đúng, mức hỗ trợ và phần bù rõ, không ghi sẵn sàng từ thi thử.

## Ngày 30

Mã D30-A..D30-E: chấm đúng từng phần theo [rubric100 điểm](07_EXAM_RUBRIC.md). Đề có đủ contract và dữ liệu mặc định ở [ngày 30](../days/day-30.md); không chấm bằng fixture luyện hoặc làm hộ code.

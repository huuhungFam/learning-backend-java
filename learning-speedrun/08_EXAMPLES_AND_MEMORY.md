# Ví dụ xuyên suốt và điểm nhớ

Tài liệu này nối các khái niệm với một cửa hàng bán sách. Mở đúng mục của ngày đang học **sau chẩn đoán hoặc sau lần tự thử đầu tiên**; không cần đọc hết trước buổi đầu. Khi kiểm tra tự nhớ, đóng ví dụ rồi giải thích bằng dữ liệu khác.

Các tên, ID và con số dưới đây là **dữ liệu minh họa, chưa được tạo trong DB**. Khi gọi API, dùng ID thật từ response; không tự chạy thao tác ghi chỉ vì tài liệu có ví dụ.

## Câu chuyện chung

Cửa hàng có danh mục Books, bán Sổ Xanh giá 10.00 và Bút Đen giá 2.50. Khách mua 2 sổ và 3 bút. Đây là đơn vị tiền quy ước để đọc phép tính, không phải field tiền tệ mới của backend.

| Mặt hàng | Kho trước | Mua | Thành tiền | Kho sau nếu đơn thành công |
| --- | --- | --- | --- | --- |
| Sổ Xanh | 5 | 2 | 20.00 | 3 |
| Bút Đen | 10 | 3 | 7.50 | 7 |
| Tổng | | | 27.50 | |

Giữ cùng câu chuyện để tập trung vào cơ chế. Khi kiểm tra độc lập, gia sư đổi mặt hàng, số lượng hoặc điều kiện; thuộc kết quả 27.50 chưa đủ chứng minh hiểu.

## Ngày 01 Một request đi qua những ai

**Điểm nhớ: Controller nhận việc, Service quyết việc, Mapper gọi SQL.**

Hãy tưởng tượng khách đưa phiếu yêu cầu: “Cho tôi danh sách sách còn bán”. Controller đọc dữ liệu HTTP; Service điều phối nghiệp vụ; MyBatis mapper gọi câu SQL đã khai báo; DB trả dòng dữ liệu để dựng JSON phản hồi.

```mermaid
flowchart LR
    A["Client gửi HTTP"] --> B["Filter và xác thực khi áp dụng"]
    B --> C["Controller đọc input"]
    C --> D["Service xử lý use case"]
    D --> E["MyBatis mapper"]
    E --> F["SQL khai báo trong XML"]
    F --> G["Database"]
```

Đây là sơ đồ đọc luồng MyBatis thuận khi request được đi tiếp, không phải mỗi ô là một server. Kiểm quyền/validation có thể chặn request trước khi tới SQL. JSON trả về theo chiều ngược qua các lớp liên quan.

**Tự thử:** GET danh sách và POST tạo danh mục dùng chung những lớp nào, khác việc ở đâu? Khi ôn, gia sư chọn một câu trong đó.

## Ngày 02 Object giống tờ nháp trong RAM

**Điểm nhớ: Tờ nháp đã sửa chưa phải sổ kho đã lưu.**

Model Category đang có name=Books. Gọi `category.setName("Stationery")` đổi object Java. Trong **MyBatis của repo**, phải có lời gọi mapper chạy UPDATE và transaction hoàn tất thành công thì mới kết luận thay đổi đã được lưu.

Phân biệt ba vai trò: **request DTO** là phiếu gửi vào; **model** là dữ liệu Java đang xử lý; **response DTO** là phần thông tin chọn để gửi ra. Không coi ba vai trò là ba bảng database.

Hai biến Java có thể trỏ cùng một object: đổi qua biến này thì đọc qua biến kia thấy giá trị mới, nhưng DB vẫn là câu chuyện riêng. Constructor injection là Spring cấp dependency cho object qua constructor, không phải người học tự tạo DB connection ở từng controller.

**Tự thử:** đổi tên object rồi gọi GET bằng request mới; cần xem đoạn code nào trước khi dự đoán kết quả?

## Ngày 03 MyBatis có địa chỉ để tìm câu SQL

**Điểm nhớ: Namespace tìm interface, statement id tìm method.**

`CategoryMapper.findById(id)` ghép với namespace `com.learning.mybatis.category.CategoryMapper` và statement `id="findById"` trong XML. `@Param("id")` đặt tên để `#{id}` lấy đúng giá trị.

Hình dung câu SQL là mẫu phiếu có ô trống: `#{id}` điền **giá trị tham số**; không biến input thành một đoạn lệnh SQL. Nó không dùng để bind tên cột tùy ý. Những lựa chọn sort vẫn cần backend kiểm soát.

Trong repo, `insert(category)` trả **số dòng ảnh hưởng**; generated key được ghi vào `category.id`. Giá trị trả về 1 không có nghĩa ID vừa sinh là 1. Có ID trên object cũng chưa chứng minh transaction đã commit.

**Tự thử:** INSERT thành công một dòng có ID 42 thì method trả gì, ID 42 nằm ở đâu? Gia sư hỏi từng ý một.

## Ngày 04 Xóa mềm là cất khỏi kệ

**Điểm nhớ: Khỏi kệ chưa phải khỏi kho dữ liệu.**

DELETE Category trong MyBatis đổi `active=false`. Khách gọi lại API catalog không thấy danh mục đó, nhưng dòng DB vẫn tồn tại. Vì dòng còn đó, ràng buộc UNIQUE của tên vẫn có thể chặn việc dùng lại tên.

Với project này, thêm thành công trả **201**, xóa thành công trả **204 không body**. Đây là contract đang đọc; khi sang JPA phải xem lại bảng đối chiếu, không lấy status này áp cho mọi API.

**Tự thử:** danh mục Books đã bị ẩn; tạo lại cùng tên thì cần kiểm ràng buộc nào?

## Ngày 05 Trang hiện tại khác tổng kết quả

**Điểm nhớ: content là giỏ đang xem, COUNT là cả tập đã lọc.**

Có 3 sản phẩm phù hợp, size=2: trang 1 có 2 dòng, trang 2 có 1 dòng; cả hai trang đều báo totalElements=3 và totalPages=2. API này đánh số trang từ 1; offset=(page-1)*size.

Nếu thêm inStock, cả query lấy content và COUNT phải dùng cùng điều kiện. Giống bảng giá ghi “còn 2 mặt hàng” nhưng giỏ lọc lại chứa 3: hai bên đang đếm hai tập khác nhau.

**Tự thử:** có 5 dòng phù hợp, size=2, page=3; tự tính content tối đa, offset và totalPages trước khi chạy.

## Ngày 06 Mã lỗi là biển chỉ đường

**Điểm nhớ: Phiếu sai, chưa nhận diện, thiếu quyền, không thấy, xung đột.**

| Mã | Ví dụ trong MyBatis | Cách nghĩ ban đầu |
| --- | --- | --- |
| 400 | name trắng khi đã đủ quyền | Dữ liệu hoặc cách gửi không hợp lệ |
| 401 | Không có access token khi API yêu cầu | Chưa xác thực hợp lệ |
| 403 | USER tạo Category | Đã bị từ chối quyền thực hiện |
| 404 | Đọc ID Category không có hoặc inactive | API không tìm thấy tài nguyên được phép hiển thị |
| 409 | Tạo Category trùng tên | Yêu cầu xung đột dữ liệu/quy tắc hiện tại |

Ví dụ quyền giống thẻ nhân viên: được nhận diện không có nghĩa được vào mọi khu vực. Nhưng bảng chỉ là điểm xuất phát; trong repo tài khoản bị khóa cũng có thể nhận 403. Đọc body và pipeline để biết nguyên nhân cụ thể.

**Tự thử:** gửi body sai nhưng chưa có token vào API ghi catalog, lỗi nào có thể xuất hiện trước validation?

## Ngày 07 User và Customer là hai hồ sơ khác mục đích

**Điểm nhớ: Hồ sơ đăng nhập khác hồ sơ khách mua hàng.**

User dùng cho danh tính đăng nhập và quyền. Customer chứa thông tin phục vụ nghiệp vụ khách hàng. Repo có customer liên kết user và cả khách guest do staff tạo, nên không đồng nhất ID hai bảng.

`/customers/me` lấy danh tính từ người đang đăng nhập. Giống nhân viên tra đúng hồ sơ theo thẻ đã xác minh, không tin khách tự ghi một userId khác lên phiếu.

**Tự thử:** biết customerId của người khác có tự làm mình thành chủ hồ sơ đó không? Hãy chỉ ra nơi kiểm trong service.

## Ngày 08 Hai loại token có hai cửa dùng

**Điểm nhớ: Access để gọi việc, refresh để xin access mới.**

Access token đi trong header Bearer khi gọi API được bảo vệ. Refresh token đi trong body endpoint refresh. Sau refresh rotation, refresh token cũ bị thu hồi và backend cấp cặp token mới.

Có thể nhớ như thẻ ra vào ngắn hạn và phiếu đổi thẻ. Đây chỉ là ví dụ về vai trò, không có nghĩa hai loại token có cùng định dạng hoặc dùng thay được cho nhau.

Logout hiện thu hồi refresh token; access đã cấp có thể còn dùng đến hết hạn. Backend còn kiểm trạng thái user khi xác thực JWT, nên không kết luận “JWT hợp lệ là luôn được đi tiếp”.

**Tự thử:** hai request cùng dùng một refresh token cũ; kết quả hợp lệ mong muốn là gì và test nào kiểm được?

## Ngày 09 Transaction giữ các bước ghi đi cùng nhau

**Điểm nhớ: Đã trừ sổ mà bút thiếu thì đơn chưa được ghi nửa chừng.**

Đổi tình huống chung: kho sổ=5, kho bút=0. Đặt 2 sổ và 3 bút. Nếu đã trừ sổ rồi bước kiểm bút ném lỗi runtime trong transaction hiện tại, các thay đổi DB thuộc transaction phải rollback: sổ trở lại 5, không có đơn/detail mới của lần đặt lỗi.

Transaction giống một lượt chốt sổ gồm nhiều bước, nhưng không phải nút hoàn tác mọi thứ trên đời: email đã gửi hoặc lệnh tới dịch vụ khác không tự rollback cùng database.

**Khóa dòng là chuyện khác:** nếu chỉ còn 1 cuốn sổ và hai người cùng mua, hai lần đọc độc lập không tự ngăn bán vượt kho. Repo dùng lock trong transaction; cần test PostgreSQL để kiểm hành vi cạnh tranh trên DB đó.

**Tự thử:** cùng có transaction nhưng không có cơ chế phối hợp truy cập kho, đã đủ ngăn cuộc đua chưa?

## Ngày 10 Đơn cũ giữ giá cũ

**Điểm nhớ: Đơn giữ ảnh chụp lúc mua; hủy lặp không hoàn kho lặp.**

Đơn mẫu có unitPrice của sổ=10.00, tổng=27.50. Sau này giá sổ đổi thành 12.00, đơn cũ vẫn giữ giá lúc mua qua snapshot trong detail. Đọc tên/giá hiện tại của Product không thay thế snapshot lịch sử.

Mua 2 sổ làm kho từ 5 xuống 3. Hủy lần đầu hoàn về 5; hủy cùng trạng thái lần hai vẫn là 5. Đó là idempotent của thao tác hủy trong repo, không phải mọi request bất kỳ đều giống nhau.

**Bẫy report:** đơn tạo 2026-12-01, giao 2026-12-03. Query hiện lọc status DELIVERED nhưng nhóm theo **ngày tạo**, nên đơn được tính về ngày 2026-12-01 sau khi đã giao. Đây là giá trị đơn đã giao, chưa phải tiền đã thanh toán.

**Tự thử:** đổi giá Product có làm tổng đơn cũ đổi không? Ở lượt khác, hãy tính kho sau hai lần hủy.

## Ngày 11 Cùng nghiệp vụ nhưng khác hợp đồng API

**Điểm nhớ: Cùng địa chỉ tương đối chưa chắc cùng gói trả về.**

MyBatis POST Category thành công: lấy ID bằng `response.id`. JPA: lấy bằng `response.data.id`. DELETE MyBatis trả 204 không body, JPA trả 200 kèm ApiResponse. Quyền ghi cũng khác: CATALOG_WRITE và CATEGORY_WRITE.

Có thể hình dung cùng món hàng nhưng cách đóng gói khác. Khi đổi backend, đọc contract trước khi tái dùng đoạn client hoặc assertion.

**Tự thử:** giữ nguyên `jsonPath("$.id")` từ bài MyBatis trong test JPA, cần kiểm lại điều gì?

## Ngày 12 JPA theo dõi object với điều kiện

**Điểm nhớ: Có người theo dõi thay đổi không có nghĩa sửa gì cũng tự lưu.**

MyBatis ghi qua mapper SQL tường minh. JPA có persistence context theo dõi **entity được quản lý**; dirty checking có thể đồng bộ thay đổi khi flush trong điều kiện transaction phù hợp. Entity detached hoặc transaction rollback không cho phép kết luận dữ liệu đã commit.

Ví dụ “nhân viên theo dõi tờ nháp” chỉ giúp nhớ vai trò; phải kiểm entity đang ở trạng thái nào, transaction và query thật. Service JPA trong repo vẫn có lời gọi save; đừng xóa save chỉ để chứng minh khẩu quyết.

**Bẫy LAZY:** tải danh sách 10 Product rồi mỗi lần dựng response lại tải thêm Category có thể dẫn tới nhiều query. LAZY nói về việc trì hoãn tải, không tự bảo đảm chỉ có một query hoặc tự giải quyết N+1. Xem repository/fetch plan và đo query.

**Tự thử:** test mock service có chứng minh được SQL fetch hoặc lock thật của PostgreSQL không?

## Ngày 13 Test phải đụng đúng chỗ có thể sai

**Điểm nhớ: Chuông phải kêu khi đúng lỗi xuất hiện.**

Nếu ticket thêm inStock nhưng test chỉ kiểm API trả 200, backend bỏ quên filter vẫn có thể qua test. Dữ liệu gồm cả còn hàng/hết hàng và assertion về ID, content, COUNT mới giúp phát hiện lỗi liên quan yêu cầu.

Phân biệt: **test scenario** là tình huống cần kiểm; **test case** là dữ liệu, thao tác và expected cụ thể. Cả hai cần gắn với contract của ticket.

**Tự thử:** nếu cố ý bỏ điều kiện COUNT mới, assertion nào phải fail? Chỉ thử sửa lỗi có chủ đích sau khi bàn phạm vi và cách khôi phục.

## Ngày 14 Chứng minh bằng một tình huống mới

**Điểm nhớ: Đọc thấy quen chưa phải tự làm được.**

Thấy lại ví dụ tổng 27.50 có thể khiến mình nhận ra lời giải. Đổi giá thành 8.00/3.00, số lượng và trạng thái kho rồi tự giải thích luồng mới sẽ cho bằng chứng khác. Thuộc một ví dụ không thay thế việc hiểu cơ chế.

Bài code có thể tra cú pháp/API nhưng tự chọn logic. Câu kiểm tra nhớ lại cần trả lời trước khi mở lời giải. Ghi riêng các loại hỗ trợ để kết quả phản ánh đúng khả năng.

**Tự thử:** chọn một lỗi mới cho ticket và viết Expected trước khi chạy. Sau đó giải thích vì sao test đủ sức bắt lỗi đó.

## Từ hay gặp trong bài

| Từ | Hiểu ngắn gọn |
| --- | --- |
| Request / response | Dữ liệu gửi tới API / dữ liệu API trả lại |
| DTO | Object được dùng để chuyển dữ liệu vào hoặc ra một lớp/biên API |
| Dependency injection, DI | Spring cấp object phụ thuộc thay vì tự dựng nó tại mỗi nơi dùng |
| Mapping | Chuyển hoặc ghép dữ liệu giữa các biểu diễn |
| MyBatis mapper | Interface/proxy gọi statement SQL; khác MapStruct mapper sinh code chuyển object |
| Contract | Những gì API cam kết: input, output, lỗi và quyền |
| Fixture | Dữ liệu/bối cảnh được chuẩn bị để kiểm thử |
| Round trip | Ghi qua API rồi đọc lại bằng request mới để kiểm |
| Constraint | Ràng buộc dữ liệu của DB, như UNIQUE/FK/CHECK |
| Transaction | Nhóm thao tác DB có ranh giới commit hoặc rollback |
| Rollback | Hoàn tác thay đổi DB chưa commit trong transaction bị hủy |
| Lock | Cơ chế khóa để phối hợp truy cập đồng thời |
| Snapshot | Bản dữ liệu chốt ở một thời điểm, như giá lúc mua |
| Ownership | Quy tắc người dùng được thao tác tài nguyên thuộc ai |
| Idempotent | Lặp cùng thao tác vẫn có hiệu ứng nghiệp vụ như thực hiện một lần trong điều kiện đã định |
| Assertion | Điều kiện mà test kiểm để quyết định đúng/sai |
| Checkpoint | Trạng thái học đã lưu để tiếp tục đúng chỗ |

Khi gặp từ chưa quen, đọc đúng một dòng rồi quay về ví dụ hoặc source. Không cần học thuộc cả bảng trước khi viết code.

## Ôn trong năm phút

1. Đóng ví dụ, tự kể luồng vừa học bằng 2–3 câu.
2. Viết một câu “khác nhau ở đâu” cho cặp dễ nhầm trong ngày.
3. Đổi một con số hoặc điều kiện và dự đoán lại.
4. So với source/kết quả thực tế, ghi chỗ mình đã nghĩ sai.

Gia sư thực hiện từng bước bằng một câu mỗi lượt. Xen ôn vào cuối buổi và đầu buổi sau trong thời gian ôn đã có; không cộng thêm khối lượng hoặc tự tạo lịch nhắc.

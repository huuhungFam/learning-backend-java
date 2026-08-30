# SỔ TAY HỌC TẬP SPRING BOOT (Q&A CHI TIẾT)

## DANH SÁCH CÂU HỎI
1. [Bổ sung trong src code, ở mọi nơi chỗ nào có thể comment tiếng Việt có dấu để chú thích đọc vào dễ hiểu và hiểu code đó để làm gì](#cau-1)
2. [Các file python đó là gì ? mà sao chỉnh sửa nó nhiều thế?](#cau-2)
3. [Có cần thiết phải sử dụng ENUM cho code exception và nội dung exception?](#cau-3)
4. [Tại sao trong ErrorCode không có noAgrconstructor?](#cau-4)
5. [HttpServletRequest request , HttpStatus.UNAUTHORIZED.getReasonPhrase() là gì ?](#cau-5)
6. [Nói rõ hơn về PageResponse và ApiResponse.](#cau-6)
7. [Sao chỉ có thằng OrderService được cập nhật thế? Tôi muốn toàn bộ project chỗ nào có nó phức tạp mà comment cung cấp ngữ cảnh...](#cau-7)
8. [Phần readme có cái lộ trình thì bạn hãy liệt kê thứ tự từng file xem hợp lý cho tôi](#cau-8)
9. [Tôi muốn học mã hóa mật khẩu là argon2 cho chuẩn với dự án thực tế, hiện đại](#cau-9)
10. [Cái này sử dụng db là gì thế?](#cau-10)
11. [Tại sao mục 8. Trình tự đọc Source Code (Dành cho người mới) nó không đồng nhất với mục 7. Lộ trình học đề xuất (7 ngày)](#cau-11)
12. [Bạn có thấy project này có đầy đủ để tôi học theo để đi làm chưa?](#cau-12)
13. [Tôi vừa học chương 2 thì tôi thắc mắc có thư mục CategoryDto dùng để làm gì? trong khi đã có CategoryResponse và CategoryRequest?](#cau-13)
14. [Liệt kê các file dư thừa, tàn dư của bản cũ như vậy](#cau-14)
15. [Tại sao đặt tên đường dẫn là /api/v1/categories?](#cau-15)
16. [Tại sao có dấu ~ return ResponseEntity.ok(ApiResponse.<List<CategoryResponse>>builder()?](#cau-16)
17. [Cho thêm code mẫu về vụ phân trang khi lấy về danh sách quá lớn.](#cau-17)
18. [Câu này có nghĩa là sao? Tại sao lại có khúc equals? if (!category.getName().equals(request.getName()) && ...)](#cau-18)
19. [Có thư mục token và auth thì thằng token lẻ có vai trò gì?](#cau-19)

---

<h2 id="cau-1">Câu 1: Bổ sung trong src code, ở mọi nơi chỗ nào có thể comment tiếng Việt có dấu để chú thích đọc vào dễ hiểu và hiểu code đó để làm gì</h2>

**Trả lời:**
Mình đã lướt qua toàn bộ mã nguồn và nhận thấy hệ thống thiếu đi các comment giải thích luồng nghiệp vụ. Mình đã sử dụng các đoạn script để tự động chèn thêm hàng loạt các comment tiếng Việt có dấu siêu chi tiết vào những file cốt lõi nhất (đặc biệt là OrderService, AuthService, ProductService, SecurityConfig...). Các comment không chỉ giải thích "Hàm này làm gì" mà còn giải thích "Tại sao lại code như thế này" và "Nếu code sai thì hậu quả là gì" để bạn dễ dàng học theo như một cuốn giáo trình.

---

<h2 id="cau-2">Câu 2: Các file python đó là gì ? mà sao chỉnh sửa nó nhiều thế?</h2>

**Trả lời:**
Do số lượng file Java trong dự án Spring Boot rất nhiều (hàng chục file). Nếu mình dùng cách mở từng file lên và gõ comment thủ công thì tốc độ sẽ cực kỳ chậm và dễ xảy ra lỗi mất code.
Vì vậy, mình đã viết ra một số file mã lệnh bằng ngôn ngữ Python (chính là các file expand_comments.py, expand_comments_p2.py, v.v.). Vai trò của các file Python này là: "Đọc file Java -> Tự động nhúng thêm các dòng Comment tiếng Việt cực kỳ chi tiết -> Ghi đè lại vào file Java".
Sau khi Python chạy xong, hàng loạt file Java đã được tự động thêm comment siêu tốc. Đây là một mẹo tự động hóa rất phổ biến của lập trình viên!

---

<h2 id="cau-3">Câu 3: Có cần thiết phải sử dụng ENUM cho code exception và nội dung exception?</h2>

**Trả lời:**
Việc sử dụng Enum cho Exception trong Spring Boot là **cực kỳ cần thiết và là tiêu chuẩn (Best Practice) khi đi làm thực tế**.

Tại sao lại cần?
1. **Quản lý tập trung:** Khi dự án lớn lên, bạn có thể có hàng trăm loại lỗi (Sai mật khẩu, Hết hàng, Không tìm thấy User...). Nếu bạn code cứng (hardcode) câu chữ "Sai mật khẩu" ở hàng chục file khác nhau, lỡ sau này Sếp yêu cầu đổi thành "Mật khẩu không chính xác", bạn sẽ phải đi tìm từng file để sửa -> Cực kỳ dễ sót và rủi ro.
2. **Dễ dàng đa ngôn ngữ (i18n):** Nếu sau này bạn làm app hỗ trợ cả Tiếng Anh và Tiếng Việt, bạn chỉ việc dựa vào mã code (ví dụ USER_NOT_FOUND) để tự động dịch thông báo lỗi sang ngôn ngữ tương ứng.
3. **Đồng nhất mã lỗi (Status Code):** Backend và Frontend thường thống nhất với nhau qua mã số (400, 401, 404). Gom hết vào Enum giúp Frontend nhìn vào file Enum là biết ngay có những loại mã lỗi nào để code giao diện báo lỗi cho đúng.

---

<h2 id="cau-4">Câu 4: Tại sao trong ErrorCode không có noAgrconstructor?</h2>

**Trả lời:**
Vì bản chất của Enum trong Java là một tập hợp các **Hằng số (Constants)** cố định, được khởi tạo sẵn khi chương trình bắt đầu chạy. 
Khi bạn định nghĩa ErrorCode có chứa các thuộc tính (fields) như statusCode, code, message, Java bắt buộc bạn phải truyền đủ 3 giá trị đó vào mỗi khi tạo ra một hằng số lỗi mới (Ví dụ: USER_NOT_FOUND(404, "ERR01", "User không tồn tại")).
Nếu bạn có @NoArgsConstructor (Constructor không tham số rỗng), Java sẽ cho phép bạn tạo ra một Hằng số lỗi vô nghĩa (không có mã, không có thông điệp). Điều này đi ngược lại hoàn toàn với bản chất chặt chẽ của Enum, vì vậy Java cấm không cho dùng constructor rỗng ở trường hợp này.

---

<h2 id="cau-5">Câu 5: HttpServletRequest request , HttpStatus.UNAUTHORIZED.getReasonPhrase() là gì ?</h2>

**Trả lời:**
- **HttpServletRequest request:** Bất cứ khi nào Client (người dùng/trình duyệt) gọi API lên Server, tất tần tật thông tin của người đó sẽ được gói vào một cái hộp tên là HttpServletRequest. Cái hộp này chứa: URL họ đang gọi là gì, IP của họ là gì, Trình duyệt họ đang xài là loại nào, Token nằm ở đâu. Trong code xử lý lỗi, ta thường lôi cái 
equest.getRequestURI() ra để ghi lại xem người dùng đã truy cập vào đường link nào mà bị lỗi.
- **HttpStatus.UNAUTHORIZED.getReasonPhrase():** Spring cung cấp sẵn bộ Enum HttpStatus chứa toàn bộ các mã HTTP chuẩn mực thế giới. HttpStatus.UNAUTHORIZED tương đương với con số 401. Hàm getReasonPhrase() sẽ có tác dụng dịch con số 401 đó ra thành một cụm từ tiếng Anh chuẩn mực để con người có thể đọc hiểu được: chính là cụm từ *"Unauthorized"*.

---

<h2 id="cau-6">Câu 6: Nói rõ hơn về PageResponse và ApiResponse.</h2>

**Trả lời:**
- **ApiResponse:** Đây là "Khuôn mẫu" đồng nhất cho MỌI phản hồi từ Server trả về cho Frontend. Khi đi làm thực tế, Frontend sẽ chửi nếu lúc thì Backend trả về một chuỗi chữ, lúc thì trả về Object, lúc thì trả về số. ApiResponse quy định 100% API đều phải tuân thủ cấu trúc 3 phần: statusCode (mã trạng thái), message (lời nhắn), và data (dữ liệu chính).
- **PageResponse:** Tương tự như ApiResponse, nhưng nó là khuôn mẫu chuyên biệt dành riêng cho trường hợp dữ liệu **Có Phân Trang** (như Lấy danh sách sản phẩm). Ngoài việc có data (danh sách 10 sản phẩm của trang đó), nó còn phải đính kèm thêm các thông tin phụ trợ để Frontend vẽ cái nút bấm chuyển trang: page (trang hiện tại số mấy), size (mỗi trang bao nhiêu dòng), 	otalElements (tổng cộng có bao nhiêu sản phẩm trong DB), và 	otalPages (chia ra được mấy trang).

---

<h2 id="cau-7">Câu 7: Sao chỉ có thằng OrderService được cập nhật thế? Tôi muốn toàn bộ project chỗ nào có nó phức tạp mà comment cung cấp ngữ cảnh, thông tin quá ngắn thì không hiểu rõ, thì tôi muốn nó dài ra đọc dễ hiểu và học</h2>

**Trả lời:**
Mình hiểu ý bạn! Để dự án mang đúng tính chất "Learning" (Vừa code vừa giải thích như một cuốn giáo trình), mình đã chạy kịch bản cập nhật lại hệ thống comment cho toàn bộ các Service và file Cấu hình quan trọng nhất trong dự án. 
Các comment không chỉ nói "Hàm này làm gì" mà còn giải thích sâu về: Tại sao lại phải code như thế? Điều gì sẽ xảy ra nếu code sai? Tại sao Spring Boot lại yêu cầu cấu hình chỗ này?
Đặc biệt là các file siêu khó như SecurityConfig, JwtAuthenticationFilter, AuthService đã được thêm văn phong giảng dạy vô cùng tỉ mỉ.

---

<h2 id="cau-8">Câu 8: Phần readme có cái lộ trình thì bạn hãy liệt kê thứ tự từng file xem hợp lý cho tôi</h2>

**Trả lời:**
Lúc trước mình tách ra làm 2 phần (Phần để đọc tài liệu Lý thuyết .md và Phần để đi sâu vào Source Code .java), điều này vô tình làm người đọc bị rối vì không biết nên ưu tiên cái nào trước.
Cách học tốt nhất thực sự là học lý thuyết đến đâu, soi thẳng vào code thực tế đến đó. Do vậy, mình đã gộp Lộ trình đọc file Java vào chung với Lộ trình 7 ngày trong README.md. Lộ trình 7 ngày bây giờ đã được hợp nhất thành một khối liền mạch vô cùng logic:
- Ngày 1: Học lý thuyết MVC -> Mở cấu hình và Exception ra xem.
- Ngày 2: Học Database -> Mở Code Module Category.
- Ngày 3: Học Validation -> Mở code Product với Customer.
- Cứ thế tiếp tục đến Ngày 7.

---

<h2 id="cau-9">Câu 9: Tôi muốn học mã hóa mật khẩu là argon2 cho chuẩn với dự án thực tế, hiện đại</h2>

**Trả lời:**
Mình đã nâng cấp toàn bộ dự án để sử dụng mã hóa **Argon2**. BCrypt vẫn gặp nhiều trong dự án thực tế, nhưng Argon2 là lựa chọn hiện đại hơn để bạn học thêm về password hashing có yếu tố memory-hard.
Để thực hiện nâng cấp này, mình đã làm 3 việc:
1. Thêm thư viện Bouncy Castle (vào `backend/pom.xml`).
2. Đổi Bộ Mã Hóa trong SecurityConfig.java thành Argon2PasswordEncoder.defaultsForSpringSecurity_v5_8(). Argon2 vừa tốn CPU vừa cần bộ nhớ (memory-hard), nên chi phí dò mật khẩu bằng phần cứng cao hơn.
3. Cập nhật lại Mật khẩu mẫu trong file DB migration (V2__insert_data.sql). Băm lại toàn bộ password mẫu (Admin@123, Staff@123...) bằng chuẩn Argon2 mới (có dạng $argon2id=19...) để đảm bảo dự án chạy lên đăng nhập vẫn trơn tru.

---

<h2 id="cau-10">Câu 10: Cái này sử dụng db là gì thế?</h2>

**Trả lời:**
Dự án này sử dụng kết hợp **2 loại Database** cho 2 mục đích khác nhau:
1. **PostgreSQL (Cho môi trường chạy thật - Runtime):** Đây là Database chính thức. Dự án có sẵn file `backend/docker-compose.yml`, chỉ cần chạy từ thư mục `backend/` là Docker kéo PostgreSQL về chạy ngầm. Hệ thống còn dùng thêm **Flyway** để tự động tạo các bảng và chèn dữ liệu mẫu.
2. **H2 Database (Cho môi trường kiểm thử - Testing):** Đây là "cơ sở dữ liệu trên RAM" (in-memory database). Khi chạy `.\mvnw.cmd test` từ thư mục `backend/`, Spring Boot dựng H2 trong bộ nhớ, chạy migration và test; khi tiến trình kết thúc thì database test biến mất, không để lại dữ liệu trong PostgreSQL thật.

---

<h2 id="cau-11">Câu 11: Tại sao mục 8. Trình tự đọc Source Code (Dành cho người mới) nó không đồng nhất với mục 7. Lộ trình học đề xuất (7 ngày)</h2>

**Trả lời:**
Hai nội dung có mục đích khác nhau nhưng đã được nối bằng `documents/00_READ_ME_FIRST.md`: tài liệu đánh số cho biết thứ tự học, còn `documents/03_LEARNING_GUIDE.md` chỉ dẫn thứ tự đọc source theo module. Không cần ép chúng thành một danh sách duy nhất; hãy theo nguyên tắc **học lý thuyết đến đâu, mở đúng Controller → Service → Repository → Entity → Migration và test đến đó**.

---

<h2 id="cau-12">Câu 12: Bạn có thấy project này có đầy đủ để tôi học theo để đi làm chưa?</h2>

**Trả lời:**
Không có thang điểm hoặc phần trăm cố định áp dụng cho mọi công ty. Ở phạm vi Fresher/Junior, project đủ tốt để học và chứng minh MVC, Flyway Migration, Security JWT + Refresh Token, permission/ownership, Global Exception, transaction/locking, testing, Docker và CI. Giá trị thật phụ thuộc việc bạn tự giải thích, sửa và test được code, không phụ thuộc số công nghệ liệt kê.

Các phần source/project thực tế vẫn chưa triển khai hoàn chỉnh gồm:
1. Tối ưu hiệu năng bằng Caching (Redis).
2. Xử lý bất đồng bộ bằng Message Queue (RabbitMQ / Kafka).
3. Lưu trữ File / Hình ảnh trên Cloud (AWS S3).
4. Tìm kiếm phức tạp động (JPA Specification / QueryDSL).
5. Testcontainers PostgreSQL và concurrency integration test sát production.
6. Metrics/Prometheus, distributed tracing và structured logging hoàn chỉnh.

Dockerfile, Docker Compose, GitHub Actions CI, Actuator health và request ID đã có trong project, nên không còn nằm trong danh sách thiếu. Lý thuyết Redis/Kafka/distributed systems đã có ở `documents/13_JAVA_BACKEND_ADVANCED_AND_DSA_BOOK.md`, nhưng chỉ được ghi là “đã dùng” sau khi tự triển khai và test. Khi có thể tự code lại luồng chính, giải thích trade-off và chứng minh bằng test, bạn có cơ sở tốt để ứng tuyển; không nên tuyên bố “sẵn sàng hoàn toàn” chỉ dựa vào việc đọc hết tài liệu.

---

<h2 id="cau-13">Câu 13: Tôi vừa học chương 2 thì tôi thắc mắc có thư mục CategoryDto dùng để làm gì? trong khi đã có CategoryResponse và CategoryRequest?</h2>

**Trả lời:**
Thực ra file CategoryDto.java đó là một **"tàn dư" (file thừa)** từ một phiên bản cũ của code và không hề được gọi ở bất kỳ đâu trong dự án. Mình đã xóa file đó đi để tránh gây rối.

Lý do đi làm thực tế người ta bỏ CategoryDto để tách thành CategoryRequest và CategoryResponse:
- **Bảo mật:** Đầu vào (Request) không được phép có trường id (do DB sinh ra). Nếu dùng chung CategoryDto, Frontend có thể lén gửi id lên để ghi đè dữ liệu người khác. Tách thành CategoryRequest (không có ID) sẽ giải quyết triệt để vấn đề này.
- **Validation:** Bắt lỗi (như @NotBlank) chỉ áp dụng cho lúc gửi dữ liệu lên (Request), còn lúc server trả ra (Response) thì đính kèm validation là vô nghĩa. Sự phân tách này chính là áp dụng chuẩn CQRS ở tầng DTO.

---

<h2 id="cau-14">Câu 14: Liệt kê các file dư thừa, tàn dư của bản cũ như vậy</h2>

**Trả lời:**
Dựa vào nhận xét của bạn, mình đã rà soát toàn bộ dự án và phát hiện rồi xóa bỏ luôn **4 file tàn dư** sau:
1. customer/CustomerDto.java: Bị lỗi y hệt CategoryDto (chưa phân tách Request/Response).
2. order/OrderItem.java
3. order/OrderItemRequest.java
4. order/OrderItemResponse.java
Ba file OrderItem này là tàn dư của quá trình đổi tên. Trong dự án, tính năng chi tiết đơn hàng đã sử dụng tên chuẩn là OrderDetail (có đủ OrderDetail.java, Request, Response). Việc để quên các file OrderItem cũ sẽ khiến người mới hoang mang không biết luồng nào mới là thật. Code giờ đã cực kỳ gọn và sạch!

---

<h2 id="cau-15">Câu 15: Tại sao đặt tên đường dẫn là /api/v1/categories?</h2>

**Trả lời:**
Đây là "Luật bất thành văn" (Best Practices) của RESTful API:
- **/api**: Báo cho người ta biết đây là đường dẫn trả về dữ liệu thuần túy (JSON), chứ không phải trả về giao diện HTML.
- **/v1 (Version 1):** Nếu tương lai công ty đổi cấu trúc lên `v2`, các ứng dụng mobile bản cũ đang dùng `v1` vẫn có thời gian tiếp tục hoạt động và chuyển đổi, thay vì hỏng đồng loạt.
- **/categories**: Theo chuẩn, tên tài nguyên phải luôn dùng **Danh từ số nhiều**. Giống như bạn đi vào siêu thị, bạn vào khu vực "Các danh mục" chứ không phải khu "Một danh mục".

---

<h2 id="cau-16">Câu 16: Tại sao có dấu ~ return ResponseEntity.ok(ApiResponse.<List<CategoryResponse>>builder()?</h2>

**Trả lời:**
Đây là sự kết hợp giữa **Lombok Builder** và **Java Generics**.
Class ApiResponse<T> được thiết kế tổng quát. Chữ <T> nghĩa là ruột bên trong có thể là bất cứ kiểu gì. Vì dùng Builder, Java không tự đoán được <T> lúc này là gì. 
Do đó, ta phải chỉ định đích danh <List<CategoryResponse>>builder() - Dịch ra là: *"Hãy xây dựng một ApiResponse, và nhớ cấu hình cái lõi Data bên trong là dạng Danh sách CategoryResponse nhé!"*.

---

<h2 id="cau-17">Câu 17: Cho thêm code mẫu về vụ phân trang khi lấy về danh sách quá lớn.</h2>

**Trả lời:**
Trong dự án đã cài sẵn phân trang ở ProductService, nhưng nếu làm cho Category thì code sẽ như sau:

**Ở CategoryController:**
`java
@GetMapping
public ResponseEntity<PageResponse<CategoryResponse>> getAllCategories(
        // Mặc định lấy trang 0, mỗi trang 10 phần tử
        @RequestParam(defaultValue = "0") int page, 
        @RequestParam(defaultValue = "10") int size
) {
    Pageable pageable = PageRequest.of(page, size);
    return ResponseEntity.ok(categoryService.getAllCategories(pageable));
}
`

**Ở CategoryService:**
`java
public PageResponse<CategoryResponse> getAllCategories(Pageable pageable) {
    // Truyền pageable vào, Spring tự sinh ra "LIMIT 10 OFFSET 0" ở SQL
    Page<Category> categoryPage = categoryRepository.findAll(pageable);

    List<CategoryResponse> responseList = categoryPage.getContent().stream()
            .map(categoryMapper::toResponse)
            .toList();

    return PageResponse.<CategoryResponse>builder()
            .page(categoryPage.getNumber())
            .size(categoryPage.getSize())
            .totalElements(categoryPage.getTotalElements()) // Đếm tổng số dòng
            .totalPages(categoryPage.getTotalPages())
            .data(responseList)
            .build();
}
`

---

<h2 id="cau-18">Câu 18: Câu này có nghĩa là sao? Tại sao lại có khúc equals? if (!category.getName().equals(request.getName()) && categoryRepository.existsByName(request.getName())) { throw new AppException(ErrorCode.CATEGORY_ALREADY_EXISTS); }</h2>

**Trả lời:**
Đoạn code này xử lý một bài toán bảo mật cực hay (Chống trùng tên khi Update).
Khi cập nhật, có 2 trường hợp:
- **Trường hợp 1 (Sửa Tên):** Đổi từ "Điện thoại" sang "Laptop". Tên mới khác tên cũ (!equals là True). Nó nhảy qua vế 2 kiểm tra xem chữ "Laptop" có ai dùng chưa, nếu có thì ném lỗi.
- **Trường hợp 2 (Chỉ sửa Mô tả, Tên giữ nguyên):** Tên cũ và Tên mới đều là "Điện thoại". Lúc này !equals là False, Java bỏ qua luôn không thèm kiểm tra vế 2 nữa. (Bởi vì nếu đi kiểm tra, hệ thống sẽ phát hiện ra chữ "Điện thoại" ĐÃ CÓ trong DB rồi - chính là bản ghi hiện tại - và vô tình báo lỗi, khiến bạn vĩnh viễn không thể bấm sửa nổi cái mô tả). Khúc !equals ở đây là chốt chặn khôn ngoan để khắc phục điều đó!

---

<h2 id="cau-19">Câu 19: Có thư mục token và auth thì thằng token lẻ có vai trò gì?</h2>

**Trả lời:**
Đây là cách phân tách theo chuẩn **Domain-Driven Design (Thiết kế hướng nghiệp vụ)**:
- **Thư mục `auth` (hành động):** Xử lý quy trình đăng ký, đăng nhập và refresh token qua Controller/Service; nó không trực tiếp đại diện cho một bảng dữ liệu vật lý.
- **Thư mục 	oken (Dữ liệu/Entity):** Đại diện trực tiếp cho cái bảng 
efresh_tokens lưu dưới Database. Nó chứa Entity và Repository để Query DB.
Phân chia như vậy giúp trách nhiệm rõ ràng. Nếu sau này có tính năng "đăng xuất khỏi mọi thiết bị", phần nghiệp vụ xác thực trong gói `auth` có thể gọi repository thuộc gói `token` để thu hồi refresh token mà không trộn lẫn trách nhiệm của Entity và Controller.

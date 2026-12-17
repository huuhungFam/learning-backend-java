# JPA/Hibernate: đọc cả object lẫn SQL

<a id="entity"></a>
## ORM giải quyết điều gì?

JPA là bộ API/quy ước persistence; Hibernate là implementation; Spring Data JPA hỗ trợ repository trên nền đó. Ba tên này không đồng nghĩa. ORM chuyển giữa mô hình object và dữ liệu quan hệ nhưng không xóa đi nhu cầu hiểu SQL.

Entity có danh tính và vòng đời trong persistence context. Object mới tạo chưa chắc đã được quản lý. Khi managed entity thay đổi, Hibernate có thể phát hiện dirty state để ghi khi flush. Flush gửi thay đổi SQL, không đồng nghĩa transaction đã commit; rollback vẫn có thể bỏ thay đổi trong transaction.

Record DTO và JPA entity có mục tiêu khác nhau. Đừng trả entity trực tiếp để frontend vô tình phụ thuộc vào quan hệ lazy hoặc field nội bộ.

<a id="mapping"></a>
## Quan hệ và phía giữ khóa ngoại

Ticket thuộc một Account; Account có nhiều Ticket. Phía sở hữu mapping thường gắn với nơi quản lý FK, không phải phía bạn thấy “quan trọng hơn” trong nghiệp vụ. Quan hệ hai chiều cần giữ hai phía object nhất quán nếu dùng cả hai.

Cascade quyết định thao tác nào lan sang entity liên quan; không phải nút “sửa lỗi save”. Xóa một Ticket không nên vô tình xóa Account dùng chung. `orphanRemoval` cũng phải phù hợp vòng đời nghiệp vụ. Bắt đầu quan hệ một chiều đủ dùng rồi mới thêm chiều ngược.

<a id="fetch"></a>
## Lazy, N+1 và chọn dữ liệu cần trả

Lazy trì hoãn tải quan hệ. Truy cập quan hệ khi session/context thích hợp không còn có thể lỗi. Đừng sửa mọi trường hợp bằng EAGER: nó có thể tải nhiều dữ liệu không cần và vẫn phát sinh nhiều query.

N+1 thường xuất hiện khi lấy danh sách N entity rồi mỗi row truy cập thêm một quan hệ. Quan sát SQL/log và số query trước khi đổi cách fetch. Fetch join, entity graph hoặc projection là những lựa chọn theo hình dạng dữ liệu. Với pagination và quan hệ nhiều phần tử, phải kiểm cả kết quả và số row; join sai có thể làm trang thiếu/trùng.

DTO/projection giúp chỉ lấy dữ liệu màn hình cần. Query ít hơn chưa đủ: một query quá lớn vẫn có thể chậm và tốn bộ nhớ.

<a id="transaction"></a>
## Ranh giới của một use case

`@Transactional` thường đặt tại phương thức service cho thao tác nghiệp vụ gồm nhiều lần ghi. Spring áp cơ chế proxy; gọi nội bộ từ method này sang method khác của cùng object không tự đi qua proxy như lời gọi bên ngoài. Vì vậy annotation xuất hiện trong code chưa chứng minh transaction đã mở.

Mặc định rollback của Spring phụ thuộc loại exception và cấu hình; không nói “mọi exception đều tự rollback”. Nếu catch lỗi rồi trả bình thường, framework có thể không thấy lỗi để xử lý như bạn dự định. Hãy kiểm database từ ngoài transaction kiểm thử để tránh test giả vờ đúng vì toàn bộ test tự rollback.

Không giữ transaction mở trong lúc chờ người dùng hay gọi dịch vụ ngoài lâu. Database không rollback được email đã gửi; messaging/outbox ở phần sau giải quyết bài toán phối hợp tác dụng khác hệ thống.

<a id="migration"></a>
## Migration là lịch sử schema

Flyway chạy các migration có phiên bản, ví dụ thêm table rồi thêm cột theo từng bước. Không sửa một migration đã dùng chung để làm như lịch sử chưa từng xảy ra. Mỗi thay đổi cần bước mới và dữ liệu chuyển đổi nếu cần.

`ddl-auto=update` tiện trong thử nhanh nhưng không thay kế hoạch migration có thể kiểm soát. Chọn một cơ chế tạo schema, không vừa để Hibernate tự tạo vừa chạy script trùng nhiệm vụ. Test phải dựng được database sạch và kiểm thay đổi schema theo mốc.

<a id="locking"></a>
## Hai người cùng sửa một object

Đọc version 3 rồi ghi dựa trên version đó giúp phát hiện dữ liệu đã đổi. JPA `@Version` hỗ trợ optimistic locking khi nhiều transaction cập nhật cùng entity; nếu tất cả request đều tải bản mới rồi ghi mà bỏ version client mong đợi, bạn vẫn có thể bỏ sót ý định người dùng.

Cần kiểm cả expectedVersion của hợp đồng và cơ chế bảo vệ thao tác DB cạnh tranh. Người thua không ghi đè âm thầm: chỉ nhận409 khi vẫn có quyền đọc; ngoài phạm vi đọc nhận404 theo [contract](../project/API_CONTRACT.md#concurrency). Lab read scope cố định phải được ghi khác với hai AGENT Tickets. Kiểm bằng hai transaction/kết nối thật theo lịch trình xác định, không chỉ gọi lần lượt trên một object rồi kết luận an toàn đồng thời. [Walkthrough S12](../walkthroughs/S12.md) cung cấp lịch chờ/commit/rollback và cách kiểm history.

Nguồn tra: [Hibernate ORM guide](https://docs.jboss.org/hibernate/orm/current/userguide/html_single/Hibernate_User_Guide.html), [Spring transactions](https://docs.spring.io/spring-framework/reference/data-access/transaction.html). Bài đầu chỉ cần entity/query/transaction nhỏ; khóa và fetch phức tạp được tách buổi.
<!-- beginner-expansion-1.1 -->

## Quan sát SQL không đồng nghĩa quan sát commit

Trong transaction, saveAndFlush có thể đã gửi INSERT ra DB. Nếu service sau đó ném lỗi được rollback, connection ngoài vẫn không thấy row đã bỏ. Vì thế “tôi nhìn thấy INSERT trong log” chưa chứng minh ghi bền. Ở chiều ngược, managed entity đổi field có thể được Hibernate flush dù bạn không gọi save lần hai.

Ví dụ read-only object đã detached khác entity đang managed; DTO giúp ranh giới giao tiếp rõ. `@Version` trong mẫu dạy cơ chế, không tự đưa field version vào mọi API ở mốc C. Kỳ vọng404/409 theo scope và contract, không theo một catch optimistic exception chung cho mọi user.

[Walkthrough S07](../walkthroughs/S07.md) dẫn từng file của mẫu JPA/Flyway và cách gọi service local; [S12](../walkthroughs/S12.md) mới kiểm lịch cạnh tranh thật.

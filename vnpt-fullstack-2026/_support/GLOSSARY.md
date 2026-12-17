# Từ điển tra nhanh

Không cần học thuộc bảng trước buổi đầu. Gặp từ nào thì đọc nghĩa và quay lại ví dụ trong bài. Một tên tiếng Anh có thể có nghĩa rộng hơn khi sang ngữ cảnh khác.

| Từ | Nghĩa dùng trong bộ này |
| --- | --- |
| Input / output | Dữ liệu vào / kết quả ra. |
| Source | Văn bản mã nguồn, chưa đồng nghĩa chương trình đang chạy. |
| Compile | Biên dịch và kiểm tra một phần tính hợp lệ của source. |
| Runtime | Môi trường/thời điểm chương trình thực thi. |
| JDK / JVM | Bộ công cụ Java / máy ảo chạy Java. |
| PATH | Danh sách thư mục shell tìm chương trình, không phải mọi file của project. |
| State | Trạng thái hiện tại của object/hệ thống. |
| Reference | Giá trị tham chiếu tới object, không phải bản sao sâu của object. |
| Immutable | Không cho đổi trạng thái theo hợp đồng; final reference không tự bảo đảm điều này. |
| Encapsulation | Gom dữ liệu/hành vi và kiểm soát cách thay đổi state. |
| Interface | Hợp đồng khả năng để các implementation có thể thực hiện. |
| Generic | Tham số kiểu giúp giữ thông tin loại dữ liệu. |
| Exception | Tín hiệu đường xử lý không hoàn thành bình thường. |
| Collection / Map | Trong Java, List và Set là Collection. Map lưu cặp khóa và giá trị, có interface riêng. |
| Seed | Tạo dữ liệu ban đầu để chạy lại một tình huống. |
| Schema | Trong PostgreSQL, không gian đặt tên cho bảng và các đối tượng khác trong một database. |
| Expected / actual | Kết quả mong đợi theo đề / kết quả quan sát được khi chạy. |
| Contract | Quy tắc đã thống nhất về dữ liệu vào, kết quả và lỗi. |
| Gate / cổng | Bài ôn cuối chặng, kết hợp những ý đã học. |
| Big O | Mô tả cách chi phí tăng theo kích thước input. |
| Debug | Tái hiện, quan sát, kiểm giả thuyết và sửa nguyên nhân lỗi. |
| Fixture | Dữ liệu/cấu trúc mẫu để kiểm thử có thể lặp lại. |
| Constraint | Ràng buộc bảo vệ dữ liệu ở database. |
| NULL | Không có giá trị theo mô hình SQL, khác 0/chuỗi rỗng. |
| JOIN | Kết hợp row theo điều kiện quan hệ. |
| Transaction | Nhóm thao tác cần được xác nhận/bỏ theo một đơn vị. |
| Commit / rollback | Xác nhận thay đổi / bỏ thay đổi chưa commit của transaction. |
| Isolation | Quy tắc quan sát/tương tác giữa các transaction đồng thời. |
| Index | Cấu trúc hỗ trợ truy cập, có chi phí ghi/lưu trữ. |
| HTTP | Giao thức trao đổi request/response giữa client/server. |
| Header / body | Metadata / phần nội dung của thông điệp HTTP. |
| JSON | Format trao đổi dữ liệu, không phải object Java tự thân. |
| Origin | Bộ scheme + host + port. |
| Cookie | Dữ liệu browser gửi theo phạm vi/chính sách cookie. |
| Session | Trạng thái phía server liên kết với client theo cơ chế phiên. |
| JDBC | API Java làm việc với database SQL. |
| ORM | Ánh xạ mô hình object và dữ liệu quan hệ. |
| JPA / Hibernate | API/quy ước persistence / một implementation ORM. |
| Bean / DI | Object Spring quản lý / dependency được truyền từ bên ngoài. |
| DTO | Dữ liệu giao tiếp theo hợp đồng, không bắt buộc giống entity. |
| Validation | Kiểm hình dạng/giá trị/quy tắc input ở ranh giới phù hợp. |
| Migration | Bước có lịch sử để đổi schema/dữ liệu. |
| N+1 | Một query danh sách rồi nhiều query quan hệ theo từng row. |
| Promise / Observable | Kết quả bất đồng bộ / nguồn thông báo theo thời gian; có khác biệt vòng đời. |
| Signal | State phản ứng trong Angular, được đọc/cập nhật qua API của nó. |
| AuthN / AuthZ | Xác thực danh tính / kiểm quyền làm việc với tài nguyên. |
| RBAC | Quyền dựa trên vai trò, thường còn cần kiểm quan hệ tài nguyên. |
| XSS | Code không tin cậy bị thực thi trong trang. |
| CSRF | Tấn công lợi dụng browser tự gửi credential của người dùng. |
| CORS | Chính sách browser cho truy cập khác origin, không thay AuthN/AuthZ. |
| JWT | Format token chứa claim; chữ ký không đồng nghĩa mã hóa payload. |
| OAuth2 / OIDC | Khung ủy quyền / lớp danh tính trên OAuth2. |
| PKCE | Cơ chế ràng buộc quá trình đổi authorization code trong luồng phù hợp. |
| Race condition | Kết quả phụ thuộc xen kẽ thao tác đồng thời không được kiểm soát. |
| Optimistic lock | Phát hiện cạnh tranh bằng phiên bản/điều kiện thay vì giữ khóa từ đầu theo cách đó. |
| Idempotency | Lặp thao tác không tạo tác dụng nghiệp vụ ngoài ý định đã định nghĩa. |
| Cache / TTL | Bản dữ liệu lưu để đọc nhanh / thời gian sống theo chính sách. |
| Image / container / volume | Gói môi trường / instance / storage độc lập vòng đời instance. |
| CI | Chuỗi kiểm tra tự động khi có thay đổi theo pipeline đã cấu hình. |
| Runbook | Hướng dẫn chạy, quan sát, dừng và phục hồi có thể làm lại. |
| G / H / T | Đích giải thích / thực hành có hướng dẫn / tự làm có kiểm chứng; chưa phải mức người học đạt. |
| Recall | Thử lại biến thể sau nghỉ để xem khả năng nhớ và áp dụng. |
| Handoff | Gói nội dung thật để AI/người khác tiếp tục, không chỉ đường dẫn máy. |
| Working directory / cwd | Thư mục process/terminal đang dùng làm điểm bắt đầu cho đường dẫn tương đối. |
| Classpath | Những nơi JVM/compiler tìm class/thư viện, khác PATH của shell. |
| Constructor / instance | Hàm thiết lập object / một object cụ thể được tạo từ class. |
| Caller / callee | Nơi gọi hàm / hàm được gọi; giúp chỉ ai nhận và ai xử lý lỗi. |
| Invariant | Quy tắc cần luôn đúng sau mỗi thao tác, như tồn kho không âm. |
| Accumulator | Biến tích lũy kết quả khi duyệt, như total hoặc count. |
| Boundary case | Trường hợp ở ranh giới, như 0, rỗng hoặc đúng giới hạn 120. |
| Overload / override | Cùng tên khác tham số / thay implementation của method theo hợp đồng kế thừa. |
| Dependency / fake | Thành phần được dùng / bản mô phỏng có hành vi đơn giản để kiểm thử. |
| Bean scope / lifetime | Phạm vi dùng chung / thời gian object được giữ sống. |
| Managed / detached | Entity đang được persistence context theo dõi / đã tách khỏi context đó. |
| Flush | Gửi thay đổi persistence xuống SQL, chưa tự đồng nghĩa commit. |
| Dirty checking | ORM nhận biết field của managed entity đã thay đổi. |
| Owning side / FK | Phía mapping cập nhật quan hệ / cột khóa ngoại giữ tham chiếu ở DB. |
| Projection | Chỉ lấy các field cần cho một biểu diễn, thường dùng tạo DTO. |
| Normalize / validate | Đưa input về dạng chuẩn / kiểm giá trị đó thỏa quy tắc. |
| Omitted / null / empty | Field không được gửi / gửi giá trị null / gửi chuỗi hoặc tập rỗng; không luôn cùng nghĩa. |
| No-op | Yêu cầu hợp lệ nhưng không tạo thay đổi thực trong dữ liệu. |
| Allowlist | Danh sách những field/giá trị/đích được cho phép rõ ràng. |
| Narrowing / union | Thu hẹp khả năng kiểu theo nhánh / kiểu gồm nhiều khả năng. |
| Subscription / complete | Sự theo dõi một nguồn Observable / thông báo nguồn đã hoàn tất. |
| Interceptor / proxy | Thành phần xử lý request/response trong client / process chuyển tiếp request tới server khác. |
| Issuer / audience | Bên phát token / bên nhận dự kiến của token, phải kiểm theo policy. |
| Claim / authority | Thông tin trong token / quyền backend dùng để ra quyết định sau xác minh. |
| Realm / client | Miền danh tính Keycloak / ứng dụng đăng ký với nhà cung cấp danh tính. |
| Read scope | Tập tài nguyên người gọi được phép thấy, khác tên scope OAuth trong token. |
| Readiness / liveness | Sẵn sàng phục vụ / process còn sống; hai điều không đồng nghĩa. |
| Outbox / relay | Bảng ý định phát event cùng transaction DB / worker chuyển event sang broker. |
| Ack / duplicate | Xác nhận xử lý message / cùng sự kiện được nhận lại. |
| SQLSTATE | Mã phân loại lỗi DB, giúp phân biệt constraint, deadlock và lỗi khác. |
| Collation | Quy tắc DB so sánh/sắp chữ, có thể ảnh hưởng hoa/thường và dấu. |

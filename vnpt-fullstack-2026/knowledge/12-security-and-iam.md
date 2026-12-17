# Bảo mật: đúng người, đúng việc, đúng dữ liệu

<a id="fundamentals"></a>
## Tài sản và ranh giới tin cậy

Bảo mật bắt đầu bằng câu hỏi: cần giữ bí mật điều gì, dữ liệu nào không được sửa sai, dịch vụ nào cần hoạt động? Đây là confidentiality, integrity, availability. Trust boundary là nơi dữ liệu đi từ vùng ít tin cậy sang vùng mình kiểm soát, như browser gửi JSON tới server.

Authentication xác định danh tính; authorization quyết định danh tính đó được làm gì với tài nguyên nào. Người đã đăng nhập vẫn không mặc nhiên được xem phiếu người khác. Validation kiểm shape/quy tắc input, không thay kiểm quyền.

<a id="passwords"></a>
## Mật khẩu và dữ liệu nhạy cảm

Hash mật khẩu có muối bằng thuật toán chuyên dụng như BCrypt/Argon2 khác với mã hóa có thể giải ngược. Không tự viết thuật toán hoặc dùng SHA-256 đơn giản làm password storage. Demo dùng dữ liệu giả, mật khẩu rõ chỉ nằm ở hướng dẫn seed local có nhãn; không tái sử dụng cho tài khoản thật.

Đừng log mật khẩu, token, cookie phiên hoặc chuỗi kết nối có bí mật. DTO Account công khai không chứa hash. “Chỉ chạy local” không phải lý do đưa bí mật thật vào Git hoặc prompt AI.

<a id="session"></a>
## Session/cookie và đăng nhập

Browser giữ cookie phiên; server liên kết nó với trạng thái xác thực. Phiên có thể tồn tại trước login, nên có cookie chưa chứng minh đã xác thực. Spring Security xử lý xác thực và vòng đời context/session; không tự đặt một thuộc tính user rồi tuyên bố tương đương.

Bản mẫu dùng frontend gọi `/api` qua proxy cùng origin. Đăng nhập form URL-encoded khác request JSON nghiệp vụ. Logout xóa state phía client và vô hiệu phiên theo cấu hình server; chỉ xóa một biến UI không đủ. Luồng đầy đủ và status được đóng băng trong [API contract](../project/API_CONTRACT.md#auth).

<a id="web-threats"></a>
## XSS, CSRF, CORS và SQL injection

XSS là code không tin cậy được thực thi trong trang. Hiển thị text theo cơ chế framework, tránh đưa input trực tiếp vào HTML hoặc bypass sanitizer tùy tiện.

CSRF khai thác việc browser tự gửi credential cho request từ bối cảnh khác. Cookie HttpOnly không tự chống CSRF. Mô hình dùng CSRF token cần client/server phối hợp, gồm token sau login/logout. Thiếu CSRF có thể trả 403 trước bước kiểm tra đăng nhập; đọc đúng nguyên nhân.

CORS kiểm truy cập khác origin của browser, không phải danh sách ai được gọi API. SQL injection xuất hiện khi input bị hiểu như cấu trúc SQL; tham số hóa value, allowlist những phần không bind được như sort field. Không “chống injection” bằng cách thay một dấu nháy rồi nối SQL.

<a id="authorization"></a>
## Quyền theo tài nguyên và test âm

RBAC biểu diễn role, nhưng role USER chưa đủ để biết được xem Ticket 17 không. Cần quan hệ owner/assignee và trạng thái tài nguyên. Không nhận owner từ client rồi tin nó; dùng danh tính server đã xác thực.

Test với hai tài khoản: người A tạo tài nguyên; B đổi ID trong URL/gọi trực tiếp API; kết quả phải theo contract từ chối. Test cả danh sách và lịch sử, không chỉ chi tiết. Với người đã đọc được phiếu nhưng không được thao tác, trả 403; với tài nguyên ngoài phạm vi đọc, bản học dùng 404 để không công bố sự tồn tại.

<a id="tokens"></a>
## JWT, OAuth2 và OIDC

JWT thường chứa claim được ký, không mặc nhiên mã hóa. Decode payload chỉ đọc dữ liệu, không xác minh signature hay quyền. Resource server cần kiểm thuật toán/khóa, issuer, audience, thời hạn và quyền theo cấu hình; không chấp nhận mọi token chỉ vì parse được.

OAuth2 là khung ủy quyền; OIDC thêm lớp danh tính. Access token dùng để gọi resource API theo mục đích, ID token mô tả việc xác thực cho client; không đổi chỗ tùy ý. Public SPA không giữ được client secret; học authorization code với PKCE bằng thư viện phù hợp.

<a id="keycloak"></a>
## Keycloak là một bên phát hành danh tính

Realm tổ chức một miền danh tính; client biểu diễn ứng dụng; role/claim mapping cần thống nhất với backend. SSO là khả năng dùng phiên đăng nhập của nhà cung cấp cho nhiều ứng dụng, không có nghĩa mọi app chia cùng cookie backend.

Lab tầng B: tạo realm/client/tài khoản giả, redirect URI cụ thể, tích hợp OIDC bằng client/Resource Server chuẩn, kiểm token sai/thiếu quyền và logout. Đọc [lab](../lessons/S15-L03.md) theo đúng môi trường được phép. Không nhập token thật vào website giải mã công khai. Session/BFF và SPA token là những lựa chọn có đánh đổi; học token không buộc thay kiến trúc bản nền.

Nguồn: [OWASP authorization](https://cheatsheetseries.owasp.org/cheatsheets/Authorization_Cheat_Sheet.html), [Spring CSRF](https://docs.spring.io/spring-security/reference/servlet/exploits/csrf.html), [Keycloak securing apps](https://www.keycloak.org/securing-apps/overview).
<!-- beginner-expansion-1.1 -->

## Kiểm quyền bằng request trực tiếp

Ẩn nút hoặc route guard chỉ giúp UI. Người dùng có thể gửi HTTP khác, đổi id hoặc owner field. Server cần lấy actor từ identity xác thực và áp scope ở list/detail/history. Sau login vẫn có thể không được xem tài nguyên người khác; với Tickets, ngoài scope404, đọc được nhưng thiếu quyền action403.

Cookie phiên/CSRF cookie không cùng nhiệm vụ. Login/logout có thể đổi token, vì vậy luồng SPA lấy token theo cấu hình, không tắt CSRF chỉ để mutation chạy. Bài IAM tầng B chuyển sang OIDC lab riêng, không ép đổi session của app nền.

[Walkthrough S11](../walkthroughs/S11.md) có chạy sample local bằng DB riêng và đọc Network; [S15](../walkthroughs/S15.md) hướng dẫn realm/client/audience/role, Resource Server và SPA adapter, không còn vòng dẫn chương→bài→chương thiếu thao tác.

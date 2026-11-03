# Hướng dẫn Security từ Authentication đến Permission

File này trả lời bốn câu hỏi khác nhau:

1. Người gọi API là ai? Đây là **Authentication**.
2. Người đó được làm hành động gì? Đây là **Authorization**.
3. Người đó được thao tác trên bản ghi nào? Đây là **Ownership/Data scope**.
4. Token bị lấy cắp hoặc database bị lộ thì giảm thiệt hại thế nào?

## 1. Password hashing bằng Argon2

Token là chuỗi backend cấp sau khi đăng nhập, client gửi lại để gọi API. Password là bí mật người dùng nhập để đăng nhập; token không phải password. Đọc mục 1–2 để hiểu cách bảo vệ hai loại dữ liệu này trước khi học các cơ chế nâng cao.

Backend không lưu mật khẩu dạng rõ. `PasswordEncoder.encode()` tạo hash Argon2 có salt ngẫu nhiên; `matches(raw, hash)` kiểm tra mật khẩu lúc login.

Salt là dữ liệu ngẫu nhiên encoder thêm vào khi tạo hash, không phải mật khẩu thứ hai người dùng phải nhớ.

Hai user dùng cùng mật khẩu vẫn có hash khác nhau vì salt khác nhau. Hash là một chiều, không phải encryption: hệ thống không có thao tác “giải mã mật khẩu cũ”. Khi quên mật khẩu, luồng đúng là reset sang mật khẩu mới.

Project dùng `Argon2PasswordEncoder` và Bouncy Castle. BCrypt vẫn là lựa chọn phổ biến; điều quan trọng là dùng password-hashing algorithm phù hợp và cấu hình cost theo năng lực máy chủ.

## 2. Access token và Refresh token

### 2.1. Access token

Trong project, access token có định dạng JWT (JSON Web Token), sống 15 phút theo cấu hình mặc định. Client gửi nó trong header:

```http
Authorization: Bearer <access-token>
```

JWT gồm `Header.Payload.Signature`. Payload chỉ được ký, không được mã hóa; người cầm token có thể đọc payload. Vì vậy không đưa password, secret hoặc dữ liệu nhạy cảm vào JWT.

Project chỉ lưu `userId` trong subject. Mỗi request, JWT filter kiểm tra chữ ký/hạn dùng rồi tải user cùng role/permission mới nhất từ DB. Cách này tốn thêm query nhưng tài khoản bị khóa hoặc quyền bị đổi sẽ có hiệu lực ngay ở request tiếp theo.

### 2.2. Refresh token

Refresh token sống 7 ngày và dùng để lấy một cặp token mới khi access token hết hạn.

Luồng hiện tại:

```text
login
-> sinh access token 15 phút
-> sinh refresh token ngẫu nhiên 7 ngày
-> chỉ lưu SHA-256 hash của refresh token trong DB
-> trả raw refresh token cho client

refresh
-> hash token client gửi lên
-> tìm userId bằng hash (chỉ đọc ID)
-> khóa dòng User, cùng thứ tự với login/logout
-> khóa và đọc lại RefreshToken
-> kiểm tra revoked, expiry và user.active
-> revoke token cũ
-> sinh access token + refresh token mới
```

Việc đổi refresh token sau mỗi lần sử dụng gọi là **rotation**. Token cũ không thể dùng lại, giảm rủi ro replay attack.

Login thu hồi các refresh token cũ rồi cấp cặp mới; logout thu hồi toàn bộ refresh token của tài khoản. Ba luồng login/logout/refresh cùng khóa User trước token để tránh refresh cấp phiên mới sau khi logout vừa thu hồi xong. Token hết hạn bị từ chối; project chưa có job xóa định kỳ token expired/revoked. Không hiểu `revoke` là xóa bản ghi, hoặc gọi `delete` rồi throw trong transaction là đã dọn được dữ liệu.

### 2.3. Client nên lưu token ở đâu?

- Access token: thường giữ trong memory để giảm thời gian tồn tại sau khi đóng tab.
- Refresh token cho web: thường ưu tiên cookie có `HttpOnly`, `Secure`, `SameSite` phù hợp.
- Không nên mặc định khuyên lưu refresh token trong `LocalStorage`, vì JavaScript chạy trên trang có thể đọc nó khi xảy ra XSS.

Memory là biến trong bộ nhớ trang web; localStorage lưu dữ liệu qua lần tải lại trang; cookie có thể được trình duyệt tự gửi theo domain/path. XSS là lỗi cho phép mã JavaScript không tin cậy chạy trên trang, nên dữ liệu JavaScript đọc được có nguy cơ bị lấy cắp. `HttpOnly` cấm JavaScript đọc cookie, `Secure` yêu cầu gửi qua HTTPS; các thuộc tính này không thay kiểm tra quyền ở backend.

Project học tập hiện trả refresh token trong JSON body để dễ thử bằng Swagger/frontend. Muốn triển khai production, nên chuyển sang cookie và thiết kế CSRF/CORS tương ứng.

## 3. Vì sao API stateless vẫn cần hiểu CSRF?

Stateless ở đây nghĩa là không giữ phiên đăng nhập bằng HTTP session phía server. CSRF là tình huống website khác khiến trình duyệt gửi yêu cầu bằng credential mà trình duyệt tự đính kèm, chẳng hạn cookie. CORS là chính sách server thông báo origin nào được trình duyệt cho phép đọc response; nó không thay xác thực/phân quyền. Phần này đọc kỹ khi chuyển cách lưu token sang cookie.

Project nhận access token qua `Authorization` header. Trình duyệt không tự động gắn header này vào request từ website khác, nên cấu hình hiện tắt CSRF.

Không được học thuộc câu “dùng JWT thì không có CSRF”. Nếu JWT hoặc refresh token chuyển sang cookie, trình duyệt có thể tự gửi cookie; khi đó phải đánh giá `SameSite`, CSRF token và origin.

## 4. Role và Permission khác nhau thế nào?

### 4.1. Role là nhóm trách nhiệm

- `ADMIN`: quản trị toàn hệ thống.
- `STAFF`: vận hành sản phẩm, khách hàng và đơn hàng.
- `USER`: người mua hàng.

Một user có thể có nhiều role vì thực tế có người vừa là `STAFF` vừa có vai trò nghiệp vụ khác. Seed data hiện gán mỗi user một role để dễ học, nhưng schema `users_roles` vẫn hỗ trợ nhiều role.

### 4.2. Permission là hành động cụ thể

| Permission | Ý nghĩa |
|---|---|
| `PRODUCT_READ` | Xem sản phẩm |
| `PRODUCT_WRITE` | Tạo, sửa, vô hiệu hóa sản phẩm |
| `ORDER_CREATE` | Tạo đơn |
| `ORDER_VIEW_OWN` | Xem đơn của chính mình |
| `ORDER_VIEW_ALL` | Xem đơn của mọi khách |
| `ORDER_STATUS_UPDATE` | Cập nhật trạng thái đơn |

Role là “gói permission”. Khi yêu cầu thay đổi, chỉ cần đổi dữ liệu mapping role-permission thay vì sửa hàng loạt điều kiện role trong code.

### 4.3. Bảng roles_permissions

`roles_permissions` là bảng trung gian nhiều-nhiều:

```text
roles              roles_permissions             permissions
ADMIN  <-------->  role_id + permission_id  <->  ORDER_VIEW_ALL
```

Khóa chính kép `(role_id, permission_id)` ngăn gán trùng cùng permission cho một role. Hai foreign key bảo đảm role và permission phải tồn tại.

## 5. Spring Security biến Role/Permission thành Authority

`CustomUserDetails.create(user)` tạo hai loại authority:

- Role `ADMIN` thành `ROLE_ADMIN`.
- Permission `ORDER_VIEW_ALL` giữ nguyên tên.

`hasRole('ADMIN')` thực chất kiểm tra `ROLE_ADMIN`; `hasAuthority('ORDER_STATUS_UPDATE')` kiểm tra permission cụ thể. Project ưu tiên `hasAuthority` ở Controller để minh họa RBAC chi tiết.

## 6. Ownership: có permission vẫn chưa đủ

`ORDER_VIEW_OWN` cho biết USER được xem đơn của mình, nhưng chỉ annotation chưa biết đơn nào là “của mình”. Service phải so sánh:

```text
userId từ JWT == Order.customer.user.id
```

Ví dụ user ID 10 gắn với Customer ID 3: user đó được xem đơn của Customer 3, không phải đơn có ID 10. User ID, Customer ID và Order ID là ba loại định danh khác nhau.

Trong `OrderService`:

- Người có `ORDER_VIEW_ALL` vượt kiểm tra ownership khi đọc/tạo order cho khách hàng bất kỳ; vẫn cần permission của endpoint. Quyền này không tự cấp quyền quản trị Customer.
- USER chỉ được tạo/xem order nếu `customer.user.id` bằng userId trong SecurityContext.
- Khi đăng ký, User và Customer tối thiểu được tạo trong cùng transaction để ownership dùng được ngay.
- USER tạo đơn có thể bỏ `customerId`; service tự tìm Customer bằng userId trong token. Điều này giảm IDOR do client tự chọn ID.
- `GET /api/v1/orders/me` lấy customer liên kết với tài khoản hiện tại, không nhận customerId tùy ý từ client.

Đây là khác biệt giữa **function permission** (được gọi chức năng nào) và **data permission/ownership** (được gọi chức năng trên bản ghi nào).

## 7. 401 và 403

- `401 Unauthorized`: chưa xác thực được, ví dụ thiếu token, token sai hoặc login sai mật khẩu.
- `403 Forbidden`: đã biết người gọi là ai nhưng thiếu permission, tài khoản bị khóa hoặc cố truy cập dữ liệu của user khác.

Project có handler riêng để không biến lỗi xác thực thành `500`.

Contract của project đã tách rõ ba trường hợp:

- Sai email/mật khẩu tại `POST /api/v1/auth/login` → HTTP 401, code `AUTH_1010`.
- Thiếu hoặc access token không hợp lệ khi gọi API protected → HTTP 401, code `AUTH_1008`.
- Access token còn hạn nhưng tài khoản đã bị khóa → HTTP 403, code `AUTH_1011`.

`JwtAuthenticationEntryPoint` chuyển lỗi của API protected thành `AUTH_1008`; riêng `DisabledException` được giữ lại để `GlobalExceptionHandler` trả `AUTH_1011`. Bộ integration test khóa ba nhánh này để tránh vô tình làm lệch contract khi sửa Security.

Như mục 2 đã nêu, filter tải trạng thái User từ DB ở mỗi request. Đây là lý do kiểm tra chữ ký và hạn dùng đúng vẫn chưa đủ nếu tài khoản đã bị khóa; đổi lại là thêm chi phí truy vấn database.

## 8. Logout thực sự làm gì?

Backend không thể xóa access token đã nằm trong trình duyệt. `POST /api/v1/auth/logout` revoke refresh token trong DB; client đồng thời phải xóa token đang giữ.

Access token cũ có thể còn dùng đến lúc hết 15 phút. Muốn thu hồi tức thì cần blacklist/token version hoặc chiến lược khác, đổi lại sẽ mất một phần lợi ích stateless.

## 9. Checklist Security

- Password chỉ lưu hash bằng PasswordEncoder.
- JWT secret lấy từ environment ở môi trường triển khai.
- Access token sống ngắn hơn refresh token.
- Refresh token lưu hash và rotation sau mỗi lần dùng.
- Phân biệt role, permission và ownership.
- Có test login sai, thiếu token, thiếu permission và truy cập dữ liệu người khác.
- Không log password, raw token hoặc thông tin nhạy cảm.
- Nếu dùng cookie, đánh giá lại CSRF và CORS.

# 🛡️ Hướng Dẫn Về Security (Bảo mật)

Đây là tài liệu giải thích các khái niệm cốt lõi về bảo mật trong dự án, giúp bạn trả lời câu hỏi: **"Hệ thống ngăn chặn hacker và kẻ gian lậu như thế nào?"**

---

## 1. Mật khẩu không bao giờ lưu "chay" (Password Hashing)

### 1.1. Vấn đề thực tế
Nếu bạn lưu mật khẩu là 123456 thẳng xuống Database (Plain-text), khi Database bị hacker tấn công, toàn bộ tài khoản của người dùng sẽ bị lộ. Kể cả nhân viên IT (như DBA) cũng có thể lén xem mật khẩu của khách hàng. Điều này vi phạm nghiêm trọng luật bảo mật quốc tế.

### 1.2. Giải pháp: Sử dụng Argon2 (Chuẩn mực hiện đại)
Trong dự án này, chúng ta sử dụng thuật toán băm (Hashing) **Argon2** (thông qua class Argon2PasswordEncoder trong SecurityConfig.java).

- **Tại sao không dùng BCrypt cũ?** BCrypt chỉ làm khó hacker bằng cách bắt chúng tính toán nhiều (Ngốn CPU). Hiện nay hacker dùng Card đồ họa (GPU) để dò pass BCrypt rất dễ.
- **Argon2 mạnh thế nào?** Nó là thuật toán **Memory-hard** (vừa ngốn CPU, vừa đòi hỏi dung lượng RAM rất lớn để tính toán). Card đồ họa có hàng ngàn nhân nhưng dung lượng RAM rất ít, nên Argon2 chống lại các cuộc tấn công bằng phần cứng chuyên dụng cực kỳ hoàn hảo.
- Khi lưu xuống Database, chữ 123456 sẽ biến thành một chuỗi ngoằn ngoèo vô nghĩa có dạng: $argon2id=19=16384,t=2,p=1.... Ngay cả khi có 2 người dùng chung pass 123456, thuật toán cũng tự ngầm cho thêm "muối" (Salt) để tạo ra 2 chuỗi Hash khác biệt nhau hoàn toàn.

---

## 2. JWT (JSON Web Token) - Tấm vé vào cổng

### 2.1. Vấn đề của Session/Cookie cổ điển
Trước đây, sau khi người dùng đăng nhập, Server sinh ra một ID (Session) và lưu ID đó vào bộ nhớ của Server (RAM), đồng thời gửi ID đó cho trình duyệt lưu vào Cookie.
Nhược điểm: Khi hệ thống phình to, công ty chạy 10 con Server cùng lúc. User đăng nhập ở Server 1 (RAM Server 1 nhớ), nhưng lúc ấn "Thêm vào giỏ hàng" thì mạng lại đẩy sang Server 2 xử lý. Server 2 không biết User này là ai vì RAM nó không có Session đó => Bắt user đăng nhập lại. Rất phiền toái!

### 2.2. Giải pháp: JWT (Stateless)
Dự án áp dụng cấu trúc **Stateless (Không lưu trạng thái)** thông qua JWT.
- Khi người dùng đăng nhập thành công (AuthService.login()), Server sẽ đúc ra một "Tấm vé JWT".
- Server **KHÔNG HỀ LƯU TẤM VÉ NÀY VÀO RAM**. Nó đóng một "Con dấu mộc đỏ" (chữ ký jwt.secret) lên vé rồi ném hẳn vé đó cho phía Frontend giữ.
- Những lần sau, Frontend muốn lấy danh sách sản phẩm, phải cầm tấm vé JWT đó chìa ra (Authorization: Bearer <token>). 
- Gặp bất cứ con Server nào, Server đó chỉ việc soi "Con dấu mộc đỏ" xem có đúng là con dấu của hệ thống in ra không. Nếu đúng -> Cho vào. Nếu vé bị hacker sửa chữ -> Dấu mộc sẽ bị sai lệch (Invalid Signature) -> Đuổi ra ngay!

**Cấu trúc 1 JWT gồm 3 phần:** Header.Payload.Signature.
*(Bạn có thể copy token ném lên trang jwt.io để bóc tách xem bên trong lưu cái gì).*

---

## 3. Phân quyền (Role-based Access Control - RBAC)

Hệ thống quy định rõ 3 hạng người:
- ADMIN: Trùm cuối, toàn quyền sinh sát.
- STAFF: Nhân viên, chỉ được thêm sửa xóa sản phẩm, xử lý đơn hàng. Không được đụng vào hệ thống Auth hay cấu hình.
- USER: Khách vãng lai đăng ký tài khoản. Chỉ được tạo đơn hàng, xem đơn hàng CỦA CHÍNH MÌNH.

**Cách dự án chặn cửa bằng Code:**
Chỉ cần thêm 1 dòng Annotation vô cùng thần thánh của Spring Security trước mỗi API ở tầng Controller:
`java
@PreAuthorize("hasAnyRole('ADMIN', 'STAFF')")
@PostMapping("/api/v1/products")
public ResponseEntity<?> createProduct(...) { ... }
`
Nếu một ông USER cầm vé JWT giả danh gọi vào API này, Spring Security sẽ chặn đứng ở ngoài cổng, không cho chạy tới hàm createProduct và quăng thẳng lỗi HTTP 403 Forbidden vào mặt.

# Hướng Dẫn Về Security

## 1. Phân quyền (Role-based)
Hệ thống có 3 Role:
- `ADMIN`: Quản lý toàn quyền.
- `STAFF`: Quản lý danh mục, sản phẩm, khách hàng, đơn hàng.
- `USER`: Quyền cơ bản, đăng nhập ứng dụng.

Cách chặn quyền trong code: Dùng annotation `@PreAuthorize`.
Ví dụ: `@PreAuthorize("hasRole('ADMIN')")`

## 2. JWT (JSON Web Token)
- Nằm trong `JwtTokenProvider.java`.
- Token được ký bằng thuật toán HMAC SHA với `jwt.secret` (ở file application.yml).
- Trong thực tế, KHÔNG BAO GIỜ lưu secret cứng trong code. Phải lấy từ biến môi trường `System.getenv()` hoặc config server.
- Ở project này, `jwt.secret` là chuỗi ngẫu nhiên 256-bit được mã hóa Base64 dùng cho môi trường dev.

## 3. Password Hashing
- Password KHÔNG ĐƯỢC lưu plain-text (chữ trần) dưới database.
- Dùng thuật toán `BCrypt` (qua class `BCryptPasswordEncoder`) để băm mật khẩu. Hàm băm này tự động sinh ra Salt random nên cùng 1 pass "Admin@123" sẽ ra các chuỗi hash khác nhau ở DB, ngăn chặn tấn công Rainbow Table.

# Hướng Dẫn Database & Flyway

## 1. JPA Auditing
- Các Entity thường kế thừa `BaseAuditEntity`.
- Nó có sẵn `@CreatedDate`, `@LastModifiedDate`, `@CreatedBy`, `@LastModifiedBy`.
- `AuditConfig.java` cấu hình Spring lấy ra tên user đang đăng nhập (từ Security Context) để tự động điền vào `@CreatedBy` và `@LastModifiedBy` mỗi khi Insert hoặc Update dữ liệu. Không cần phải tự viết code gán.

## 2. Flyway
- Các file SQL nằm ở `src/main/resources/db/migration`.
- Đặt tên theo format `V<version>__<description>.sql`. (VD: `V1__init.sql`). Hai dấu gạch dưới `__`.
- Lợi ích: Bất cứ máy dev nào kéo code về chạy đều sẽ tự động có đầy đủ bảng và dữ liệu giống nhau.

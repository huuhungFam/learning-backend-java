# Ví dụ JPA/Flyway và Testcontainers

Đây là ví dụ có lời giải của tác giả, không phải bài làm Tickets. Hai lớp test dùng PostgreSQL container riêng, không ghi vào URL DB dev mặc định. Docker server và mạng tải image/dependency lần đầu cần sẵn sàng.

Từ thư mục này, PowerShell:

```powershell
.\mvnw.cmd test
```

Mong đợi 7 test, không fail/error/skipped. `PersistenceTest` kiểm managed change, rollback sau flush, FK/lazy load trong transaction và stale client version và projection giảm query khi đọc quan hệ. `ContainerJdbcTest` cho thấy lifecycle/fixture JDBC tối thiểu. Bản này kiểm một projection/N+1 nhỏ, không kiểm toàn bộ fetch/pagination, HTTP hoặc role Tickets; stale test tuần tự không thay lịch hai transaction S12.

S07 chưa yêu cầu Docker: bạn có thể đọc/chạy app trên PostgreSQL local **lab riêng** bằng biến LAB_JDBC_URL/LAB_DB_USER/LAB_DB_PASSWORD rồi `./mvnw.cmd spring-boot:run`. App không có web server/CommandLineRunner nên khởi động context/migration rồi kết thúc; đọc SQL bằng client DB. Các test tự động trong thư mục này dành cho tác giả/S13 khi có Docker. Không đổi các test sang DB dev để ép chạy.

Trình tự đọc file và cách tạo một caller nhỏ được giải thích ở [walkthrough S07](../../../walkthroughs/S07.md). Giữ mẫu gốc; khi thực hành thay đổi logic, copy sang lab riêng. Bằng chứng thực chạy mới của tác giả nằm ở [báo cáo sửa đổi](../../verification/REVISION_REVIEW.md).

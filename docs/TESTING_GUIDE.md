# 🧪 Hướng Dẫn Về Kiểm Thử (Testing)

Nếu code xong mà không viết Test, khi Sếp yêu cầu bạn "Sửa tính năng giỏ hàng", làm sao bạn dám chắc việc sửa đó không vô tình làm hỏng "Tính năng thanh toán" đã viết cách đây 3 tháng? 
Đó là lý do **Testing** là kỹ năng rất quan trọng nếu bạn muốn viết backend có thể bảo trì khi đi làm.

---

## 1. Triết lý Kiểm thử

Trong dự án này, chúng ta không dùng cách "chạy Server lên, vào web bấm bấm bằng tay để test" (Manual Test).
Chúng ta bắt code tự đi test code (Automated Test). Chạy xong báo xanh (PASS) là yên tâm ngủ ngon, báo đỏ (FAIL) là biết ngay mình vừa phá hỏng chỗ nào.

Dự án áp dụng 2 loại Test kinh điển nhất: **Unit Test** và **Integration Test**.

---

## 2. Unit Test (Kiểm thử mức Đơn vị) - "Kiểm tra từng bánh răng"

Bạn sẽ thấy code unit test nằm trong `src/test/java/com/learning/...`.

- **Mục tiêu:** Chỉ cô lập test riêng đúng cái logic phức tạp trong 1 hàm của `Service` (như hàm `createOrder`).
- **Đặc điểm:** Tốc độ chớp nhoáng (1000 bài test chạy trong 1 giây). Nó KHÔNG bật Spring Boot lên, KHÔNG cắm vào Database thật.
- **Vũ khí bí mật (Mockito):** Vì không có DB thật, làm sao Service tính toán được? Ta dùng phép thuật `@Mock` (Đóng giả). 
  - Ví dụ, ta lệnh cho anh diễn viên đóng thế Mockito: *"Này, tí nữa thằng Service nó có gọi hàm `productRepository.findById(1)`, mày hãy quăng cái túi giả có chứa 1 cái Product ra cho nó xài nhé"*.
  - Từ đó, ta có thể dễ dàng test được các trường hợp cực khó xảy ra ở ngoài đời thực như: Mua hàng nhưng hết kho (`OUT_OF_STOCK`), Khách hàng bị xóa ngang xương...

---

## 3. Integration Test (Kiểm thử Tích hợp) - "Chạy thử nguyên cả chiếc xe"

Bạn sẽ thấy nó trong class `src/test/java/com/learning/IntegrationTest.java`.

- **Mục tiêu:** Kiểm tra xem mọi "bánh răng" (Controller, Service, Repository, Database, Security) ghép lại với nhau chạy có mượt không.
- **Đặc điểm:** Chạy chậm hơn unit test vì nó kích hoạt cả Spring Boot context.
- **Môi trường:** Nó không test trên cái Database PostgreSQL thật của dự án (vì sẽ làm rác DB thật). Thay vào đó, nhờ Annotation `@ActiveProfiles("test")`, Spring Boot sẽ tự lén dựng lên một cái **H2 Database trên RAM**. Test xong, H2 Database bốc hơi hoàn toàn, trả lại sự sạch sẽ tuyệt đối.
- **Cách thức hoạt động hiện tại:** Ta dùng `MockMvc` gọi `POST /api/v1/auth/login` bằng tài khoản seed `admin@example.com / Admin@123`, sau đó kiểm tra response có `accessToken`, `refreshToken`, `tokenType = Bearer`.
- **Giá trị thực tế:** Test này bắt được lỗi mà unit test không thấy, ví dụ Entity đổi tên cột nhưng Flyway migration chưa đổi theo.

## 4. Hướng nâng cấp tiếp theo

H2 giúp test nhanh, nhưng PostgreSQL thật vẫn có khác biệt về SQL dialect và kiểu dữ liệu. Khi muốn sát môi trường đi làm hơn, hãy thêm Testcontainers để integration test chạy với PostgreSQL container thật.

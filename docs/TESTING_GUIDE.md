# 🧪 Hướng Dẫn Về Kiểm Thử (Testing)

Nếu code xong mà không viết Test, khi Sếp yêu cầu bạn "Sửa tính năng giỏ hàng", làm sao bạn dám chắc việc sửa đó không vô tình làm hỏng "Tính năng thanh toán" đã viết cách đây 3 tháng? 
Đó là lý do **Testing** là kỹ năng bắt buộc để phân biệt một Coder nghiệp dư và một Kỹ sư phần mềm.

---

## 1. Triết lý Kiểm thử

Trong dự án này, chúng ta không dùng cách "chạy Server lên, vào web bấm bấm bằng tay để test" (Manual Test).
Chúng ta bắt code tự đi test code (Automated Test). Chạy xong báo xanh (PASS) là yên tâm ngủ ngon, báo đỏ (FAIL) là biết ngay mình vừa phá hỏng chỗ nào.

Dự án áp dụng 2 loại Test kinh điển nhất: **Unit Test** và **Integration Test**.

---

## 2. Unit Test (Kiểm thử mức Đơn vị) - "Kiểm tra từng bánh răng"

Bạn sẽ thấy code Unit Test nằm chủ yếu trong thư mục src/test/java/.../service/.

- **Mục tiêu:** Chỉ cô lập test riêng đúng cái logic phức tạp trong 1 hàm của Service (như hàm createOrder).
- **Đặc điểm:** Tốc độ chớp nhoáng (1000 bài test chạy trong 1 giây). Nó KHÔNG bật Spring Boot lên, KHÔNG cắm vào Database thật.
- **Vũ khí bí mật (Mockito):** Vì không có DB thật, làm sao Service tính toán được? Ta dùng phép thuật @Mock (Đóng giả). 
  - Ví dụ, ta lệnh cho anh diễn viên đóng thế Mockito: *"Này, tí nữa thằng Service nó có gọi hàm productRepository.findById(1), mày hãy quăng cái túi giả có chứa 1 cái Product ra cho nó xài nhé"*.
  - Từ đó, ta có thể dễ dàng test được các trường hợp cực khó xảy ra ở ngoài đời thực như: Mua hàng nhưng hết kho (OUT_OF_STOCK), Khách hàng bị xóa ngang xương...

---

## 3. Integration Test (Kiểm thử Tích hợp) - "Chạy thử nguyên cả chiếc xe"

Bạn sẽ thấy nó trong class ...IntegrationTest.java.

- **Mục tiêu:** Kiểm tra xem mọi "bánh răng" (Controller, Service, Repository, Database, Security) ghép lại với nhau chạy có mượt không.
- **Đặc điểm:** Chạy chậm hơn vì nó sẽ kích hoạt Dậy cả một bộ máy Spring Boot khổng lồ.
- **Môi trường:** Nó không test trên cái Database PostgreSQL thật của dự án (vì sẽ làm rác DB thật). Thay vào đó, nhờ Annotation @ActiveProfiles("test"), Spring Boot sẽ tự lén dựng lên một cái **H2 Database trên RAM**. Test xong, H2 Database bốc hơi hoàn toàn, trả lại sự sạch sẽ tuyệt đối.
- **Cách thức hoạt động:** Ta dùng công cụ MockMvc để gửi hẳn một luồng dữ liệu HTTP y hệt Postman vào đường dẫn /api/v1/orders. Sau đó đo xem cục JSON văng ra có chữ status: 200 hay không, và chọc hẳn xuống DB ảo kiểm tra xem có dòng dữ liệu nào vừa được sinh ra thật hay không.

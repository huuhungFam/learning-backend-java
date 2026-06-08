# Hướng Dẫn Testing

Dự án sử dụng JUnit 5 và Mockito.

## 1. Unit Test
Nằm trong thư mục `src/test/java/...`. Các test cho Service (VD: `OrderServiceTest`).
- Đặc điểm: Chạy rất nhanh, không cần khởi động Spring, không cần Database thật.
- Cách làm: Dùng `@Mock` để giả lập Repository (không gọi DB thật), `@InjectMocks` vào Service. Dùng `when(...).thenReturn(...)` để giả lập kết quả trả về của DB.

## 2. Integration Test
Nằm trong `IntegrationTest.java`.
- Đặc điểm: Chạy chậm hơn vì phải load toàn bộ Spring Boot context (`@SpringBootTest`), kết nối tới Database H2 (`@ActiveProfiles("test")`).
- Cách làm: Gọi thẳng API thông qua `MockMvc`, kiểm tra kết quả JSON trả về hoặc check database xem dữ liệu có bị thay đổi đúng không.

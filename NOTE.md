# Ghi chú Kiến trúc & Best Practices (Spring Boot)

Tài liệu này tổng hợp các khái niệm quan trọng đã thảo luận trong quá trình xây dựng dự án.

## 1. Có sử dụng Thread trong dự án thực tế không?
**Có, nhưng thường là ngầm định (Implicit) hoặc thông qua công cụ bậc cao của Spring.**
- **Web Server Thread Pool:** Tomcat tự động cấp phát 1 Thread cho mỗi HTTP Request. Developer không cần tự `new Thread()`. Lưu ý: Các Bean (Service, Controller) phải là **Stateless** (không lưu trạng thái) để tránh Race Condition.
- **`@Async`:** Dùng cho các tác vụ tốn thời gian nhưng không cần chờ kết quả ngay (gửi email, push notification).
- **`@Scheduled`:** Dùng cho các tác vụ chạy định kỳ ngầm (dọn rác DB lúc nửa đêm).
- **Virtual Threads (Java 21):** Giúp tạo hàng triệu luồng cực nhẹ, tối ưu hiệu năng. Bật bằng config: `spring.threads.virtual.enabled=true`.

## 2. Tổ chức thư mục: Package by Feature vs Package by Layer
Dự án này sử dụng **Package by Feature (Gói theo tính năng)** thay vì **Package by Layer (Gói theo tầng - Controller/Service/Repository...)**.
- **Ưu điểm của Package by Feature:**
  - **Tính đóng gói cao (High Cohesion):** Mọi thứ của một tính năng (VD: Product) nằm chung 1 chỗ. Dễ tìm, dễ sửa.
  - **Bảo mật code (Encapsulation):** Có thể set Access Modifier của Repository là `package-private` để cấm các module khác gọi trực tiếp.
  - **Dễ chuyển đổi sang Microservices:** Cần tách Service? Chỉ việc bốc nguyên thư mục đó sang project mới.
- **Thư mục DTO:** Với module nhỏ, DTO nằm chung với Controller/Service. Nếu module to, có thể tạo thêm package con `dto/request` và `dto/response` bên trong module đó.

## 3. Tại sao Exception Handler dùng chung Wrapper Class với Controller?
Trong `GlobalExceptionHandler`, chúng ta vẫn trả về `ResponseEntity<ApiResponse<Void>>`.
```java
@ExceptionHandler(ResourceNotFoundException.class)
public ResponseEntity<ApiResponse<Void>> handleResourceNotFoundException(...) {
    ApiResponse<Void> response = ApiResponse.<Void>builder()
            .status(404)
            .message(ex.getMessage()) // "Không tìm thấy sản phẩm"
            .build();
    return ResponseEntity.status(404).body(response);
}
```
**Lý do:**
- Thống nhất duy nhất 1 cấu trúc JSON trả về (`status`, `message`, `data`).
- Giúp Frontend cực kỳ nhàn: Họ chỉ cần 1 Model duy nhất để parse JSON. Nếu `status == 200` thì lấy `data`, nếu không thì lấy `message` hiển thị popup lỗi. Không cần viết code if/else để parse các kiểu JSON khác nhau.

## 4. Tại sao bắt buộc phải có Exception Handler bắt `Exception.class` (Lỗi chung)?
Hàm `@ExceptionHandler(Exception.class)` là "chiếc lưới cuối cùng" để tóm gọn mọi lỗi chưa lường trước (VD: `NullPointerException`, lỗi Database...).
```java
@ExceptionHandler(Exception.class)
public ResponseEntity<ApiResponse<Void>> handleGlobalException(Exception ex) {
    log.error("Lỗi hệ thống không lường trước: ", ex); // Báo động cho Dev
    
    // Trả về JSON an toàn cho Client
    return ResponseEntity.status(500).body(ApiResponse.<Void>builder()
            .status(500)
            .message("Lỗi máy chủ nội bộ. Vui lòng thử lại sau.")
            .build());
}
```
**Tác dụng:**
1. **Bảo mật:** Chặn Spring Boot ném Stack Trace (chi tiết code) ra màn hình client, tránh lộ thông tin cho Hacker.
2. **Chống Crash App:** Đảm bảo luôn trả về JSON hợp lệ cho Frontend, tránh ném ra giao diện HTML (Whitelabel Error Page) làm văng App Mobile.
3. **Cảnh báo (Alert):** Dùng logger để ghi chú lại lỗi và gửi cảnh báo về cho team Backend sửa gấp.

## 5. Có bắt buộc dùng `@Slf4j` không?
**Bắt buộc trong dự án thực tế.**
- Không dùng `System.out.println()` vì nó chạy đồng bộ (blocking) gây nghẽn Server và không phân loại được mức độ lỗi.
- Logger chia mức độ: `INFO`, `DEBUG`, `WARN`, `ERROR` giúp dễ dàng lọc log khi tìm bug trên server.
- Lombok `@Slf4j` tự động sinh code tạo Logger, giúp code ngắn gọn:
```java
@Slf4j
@Service
public class OrderService {
    public void createOrder() {
        log.info("Bắt đầu tạo đơn hàng...");
        try {
            // ... logic
        } catch (Exception e) {
            log.error("Lỗi tạo đơn hàng: ", e);
        }
    }
}
```
